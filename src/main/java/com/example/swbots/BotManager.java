package com.example.swbots;

import com.example.swbots.nms.NmsActionGateway;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import com.utils.BlockUtils;
import com.utils.LocationUtils;
import com.utils.StringUtils;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.entity.Projectile;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.logging.Level;

/**
 * Owns every bot, the shared looted-chest memory, HSkyWars arena integration
 * and the per-tick scheduler.
 *
 * <p>Player accounting: HSkyWars arena membership is the single source of
 * truth for the total participant count. {@link #countArenaBots} identifies
 * which members are bots managed by this plugin, and the rest are real
 * players. The two lists never overlap, so the counts cannot double count
 * and the fill loop never pushes an arena past the configured cap.</p>
 */
public final class BotManager implements Listener {

    private static final String[] BOT_NAMES = {
            "SkyBot_Alpha",
            "SkyBot_Beta",
            "SkyBot_Gamma",
            "SkyBot_Delta",
            "SkyBot_Epsilon",
            "SkyBot_Zeta",
            "SkyBot_Eta",
            "SkyBot_Theta",
            "SkyBot_Iota",
            "SkyBot_Kappa",
            "SkyBot_Lambda",
            "SkyBot_Mu",
            "SkyBot_Nu",
            "SkyBot_Xi",
            "SkyBot_Omicron",
            "SkyBot_Pi"
    };

    /** Result of a /swbots full attempt, for readable command feedback. */
    public static final class FillResult {
        public int spawned;
        /** Bots that were needed but could not be added; rerun /swbots full. */
        public int failed;
        /** Arena members that are real players (bots excluded). */
        public int realPlayers;
        /** Arena members that are bots managed by this plugin. */
        public int botPlayers;
        public int currentPlayers;
        public int targetPlayers;
        public int minPlayers;
        public int maxPlayers;
        public String arenaName;
        public String state;
        /** Hard failure that prevented any bot from joining. */
        public String error;
        /** Informational outcome (already full / already enough players). */
        public String notice;
        /** One entry per failure reason, for logs and command feedback. */
        public final List<String> failures = new ArrayList<String>();
    }

    private final SkyWarsBots plugin;
    private final Settings settings;
    private final List<Bot> bots = new ArrayList<Bot>();
    private final Set<Location> lootedChests = new HashSet<Location>();
    private final Set<String> reservedNames = new HashSet<String>();
    /** Arenas armed by /swbots full, eligible for auto refill on quit. */
    private final Set<String> filledArenas = new HashSet<String>();
    /** Arenas whose current game already had its chest memory reset. */
    private final Set<String> startedGames = new HashSet<String>();
    /** Opening-rush slots isolated by arena name. */
    private final Map<String, Integer> earlyAttackersByArena =
            new java.util.HashMap<String, Integer>();
    private final List<BukkitTask> respawnTasks = new ArrayList<BukkitTask>();
    private final Random random = new Random();

    private final VanillaActionService actions;
    private final PathPlanner pathPlanner;
    private final Map<String, ChestLocator> chestLocators = new java.util.HashMap<String, ChestLocator>();
    private final List<ExplosionMark> explosionMarks = new ArrayList<ExplosionMark>();

    private static final class ExplosionMark {
        final Location location;
        final long expiresAt;
        ExplosionMark(Location location, long expiresAt) {
            this.location = location;
            this.expiresAt = expiresAt;
        }
    }

    private final BotDebugLogger debugLogger;
    private HSkyWarsHook hook;
    private Scheduler scheduler;
    private long schedulerTick;
    private boolean shuttingDown;

    public BotManager(SkyWarsBots plugin, Settings settings) {
        this.plugin = plugin;
        this.settings = settings;
        this.actions = new VanillaActionService(new NmsActionGateway(), settings.ai);
        this.pathPlanner = new PathPlanner(settings.ai.path, settings.ai.update.asyncWorkers);
        this.debugLogger = new BotDebugLogger(plugin);
    }

    public BotDebugLogger getDebugLogger() { return debugLogger; }

    public Settings settings() {
        return settings;
    }

    public void start() {
        this.hook = HSkyWarsHook.create(plugin);
        debugLogger.log("MANAGER", "START", "BotManager.start HSkyWarsHook=" + (hook != null ? "已接入" : "未检测到HSkyWars")
                + " 插件数据目录=" + plugin.getDataFolder().getAbsolutePath());
        Bukkit.getPluginManager().registerEvents(this, plugin);
        this.scheduler = new Scheduler(plugin, this, settings.ai);
        this.scheduler.start();
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (shuttingDown) {
            return;
        }
        final Player player = event.getPlayer();
        // The tab-list entry must exist before the entity tracker sends the
        // named spawn packet. Re-send equipment once the client has the entity.
        for (Bot bot : new ArrayList<Bot>(bots)) {
            bot.sendSpawnDataTo(player);
        }
        Bukkit.getScheduler().runTaskLater(plugin, new Runnable() {
            @Override
            public void run() {
                if (shuttingDown) {
                    return;
                }
                for (Bot bot : new ArrayList<Bot>(bots)) {
                    bot.sendSpawnDataTo(player);
                }
            }
        }, 20L);
    }

    /**
     * A real player quit. HSkyWars removes the player from its arena itself;
     * a short delay later we top up any armed waiting arena that dropped below
     * the target, so the auto start flow stays stable.
     */
    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        if (shuttingDown || hook == null || !settings.autoRefillOnQuit
                || filledArenas.isEmpty()) {
            return;
        }
        Bukkit.getScheduler().runTaskLater(plugin, new Runnable() {
            @Override
            public void run() {
                refillArmedArenas();
            }
        }, settings.refillDelayTicks);
    }

    private void refillArmedArenas() {
        if (shuttingDown || hook == null) {
            return;
        }
        for (HSkyWarsHook.ArenaInfo arena : hook.listArenas()) {
            if (!filledArenas.contains(arena.name)) {
                continue;
            }
            if (!"WAITTING".equals(arena.state) && !"STARTING".equals(arena.state)) {
                continue;
            }
            int botCount = countArenaBots(arena);
            int realCount = arena.playerCount - botCount;
            // Without a real player left in the arena there is nothing to
            // start; do not fill an empty arena on our own.
            if (realCount <= 0) {
                continue;
            }
            int cap = Math.min(arena.maxPlayers, settings.maxTotalPlayers);
            int target = Math.min(cap, Math.max(settings.targetPlayers, arena.minPlayers));
            if (target < arena.playerCount) {
                target = arena.playerCount;
            }
            int needed = target - arena.playerCount;
            if (needed <= 0) {
                continue;
            }
            List<String> failures = new ArrayList<String>();
            int spawned = spawnAndJoin(arena, needed, failures);
            if (spawned > 0) {
                plugin.getLogger().info("[自动补位] 竞技场 " + arena.name
                        + ": 真实玩家 " + realCount + " 退出后人数不足，已补 "
                        + spawned + " 个 Bot，当前总人数 "
                        + hook.playerCount(arena.arena) + "/" + cap + "。");
            }
            if (spawned < needed) {
                plugin.getLogger().warning("[自动补位] 竞技场 " + arena.name
                        + " 仍有 " + (needed - spawned) + " 个 Bot 未补上"
                        + (failures.isEmpty() ? "" : ("，原因: " + failures.get(0)))
                        + "。可重新执行 /swbots full。");
            }
        }
    }

    /**
     * Something damaged a bot: apply vanilla-style knockback. NMS knockback
     * for player entities only reaches real clients through a velocity
     * packet, which fake players do not have - without this, bots would
     * never visibly take knockback.
     */
    @EventHandler(ignoreCancelled = true)
    public void onBotDamaged(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        Bot bot = findBot(((Player) event.getEntity()).getName());
        if (bot == null || !bot.isAlive()) {
            return;
        }
        // Vanilla NMS damageEntity computes knockback and writes entity.motX/motY/motZ.
        debugLogger.log(bot.getName(), "DAMAGED", "受到 " + event.getDamager().getType()
                + (event.getDamager() instanceof Player ? "(" + event.getDamager().getName() + ")" : "")
                + " 伤害，基础伤害=" + String.format("%.2f", event.getDamage())
                + " 最终伤害=" + String.format("%.2f", event.getFinalDamage())
                + " 当前生命=" + String.format("%.2f", bot.getHealth())
                + " 位置=" + bot.getLocation().getBlockX() + "," + bot.getLocation().getBlockY()
                + "," + bot.getLocation().getBlockZ());
        // Explicit server-side knockback: PlayerVelocityEvent arrives with (0,0,0) for melee on this server.
        if (event.getDamager() instanceof Player || event.getDamager() instanceof Projectile) {
            org.bukkit.Location from = event.getDamager().getLocation();
            org.bukkit.Location to = bot.getLocation();
            double dx = to.getX() - from.getX();
            double dz = to.getZ() - from.getZ();
            double len = Math.hypot(dx, dz);
            if (len < 0.001D) {
                double yawRad = Math.toRadians(bot.getLocation().getYaw());
                dx = -Math.sin(yawRad); dz = Math.cos(yawRad);
            } else {
                dx /= len; dz /= len;
            }
            bot.applyDirectKnockback(dx * 0.42D, 0.40D, dz * 0.42D);
        }
        if (event.getDamager() instanceof Player) {
            bot.noteAttacker((Player) event.getDamager());
        } else if (event.getDamager() instanceof Projectile
                && ((Projectile) event.getDamager()).getShooter() instanceof Player) {
            bot.noteAttacker((Player) ((Projectile) event.getDamager()).getShooter());
        }
    }

    /**
     * Vanilla EntityHuman.attack / knockback computes a velocity vector, fires
     * PlayerVelocityEvent, sends PacketPlayOutEntityVelocity to the client and
     * restores server motX/Y/Z. Fake players swallow that packet, so we apply
     * the exact vanilla vector server-side in Bot physics.
     */
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBotVelocityEvent(org.bukkit.event.player.PlayerVelocityEvent event) {
        Bot bot = findBotByPlayer(event.getPlayer());
        if (bot != null && bot.isAlive()) {
            bot.applyVanillaKnockback(event.getVelocity().clone());
        }
    }

    private void tickAll() {
        if (shuttingDown) {
            return;
        }
        for (Bot bot : new ArrayList<Bot>(bots)) {
            if (!bots.contains(bot)) {
                continue;
            }
            try {
                bot.tick();
            } catch (Exception exception) {
                plugin.getLogger().log(Level.WARNING,
                        "Bot " + bot.getName() + " failed to tick", exception);
            }
        }
    }

    /**
     * Adds bots to the HSkyWars arena the sender is in (or the best waiting
     * solo arena). The arena is topped up to the configured target, never
     * past the arena's own capacity or the global participant cap.
     */
    public FillResult fill(Player sender, Location fallbackOrigin) {
        FillResult result = new FillResult();
        if (hook == null) {
            fillLegacy(fallbackOrigin, result);
            return result;
        }

        HSkyWarsHook.ArenaInfo arena = hook.findArena(sender);
        if (arena == null) {
            result.error = "没有找到可加入的 SkyWars 竞技场（需要等待中或倒计时中且有空位）。";
            plugin.getLogger().warning("[补位] 失败: " + result.error);
            return result;
        }

        result.arenaName = arena.name;
        result.state = arena.state;
        result.minPlayers = arena.minPlayers;
        result.maxPlayers = arena.maxPlayers;
        result.currentPlayers = arena.playerCount;

        if (!"WAITTING".equals(arena.state) && !"STARTING".equals(arena.state)
                && !"FULL".equals(arena.state)) {
            result.error = "竞技场 " + arena.name + " 当前状态为 " + arena.state
                    + "，不能补位（可能已经开局或正在重置）。";
            plugin.getLogger().warning("[补位] " + result.error);
            return result;
        }

        if ("FULL".equals(arena.state) || arena.playerCount >= arena.maxPlayers) {
            result.notice = "竞技场 " + arena.name + " 人数已满（"
                    + arena.playerCount + "/" + arena.maxPlayers + "），无需补位。";
            plugin.getLogger().info("[补位] " + result.notice);
            return result;
        }

        int botCount = countArenaBots(arena);
        int realCount = arena.playerCount - botCount;
        result.botPlayers = botCount;
        result.realPlayers = realCount;

        int cap = Math.min(arena.maxPlayers, settings.maxTotalPlayers);
        int target = Math.min(cap, Math.max(settings.targetPlayers, arena.minPlayers));
        if (target < arena.playerCount) {
            target = arena.playerCount;
        }
        result.targetPlayers = target;

        int needed = target - arena.playerCount;
        if (needed <= 0) {
            if (arena.playerCount >= cap) {
                result.notice = "人数已满（" + arena.playerCount + "/" + cap
                        + "，上限包含服主本人），无需补位。";
            } else {
                result.notice = "人数已达标（" + arena.playerCount + "/" + cap + "，开局所需 "
                        + arena.minPlayers + "）"
                        + ("STARTING".equals(arena.state) ? "，倒计时进行中。" : "，达到开局人数后将自动倒计时。");
            }
            plugin.getLogger().info("[补位] 竞技场 " + arena.name + ": " + result.notice);
            return result;
        }

        plugin.getLogger().info("[补位] 竞技场 " + arena.name + "（" + arena.state
                + "）: 真实玩家 " + realCount + "，Bot " + botCount
                + "，总人数 " + arena.playerCount + "，目标 " + target
                + "（开局所需 " + arena.minPlayers + "），需补 " + needed + " 个 Bot。");

        int spawned = spawnAndJoin(arena, needed, result.failures);

        result.spawned = spawned;
        result.failed = needed - spawned;
        result.currentPlayers = hook.playerCount(arena.arena);
        result.state = hook.state(arena.arena);
        result.botPlayers = countArenaBotsByName(arena.arena);
        result.realPlayers = result.currentPlayers - result.botPlayers;

        if (spawned > 0) {
            filledArenas.add(arena.name);
        }

        StringBuilder summary = new StringBuilder("[补位] 完成: 新增 ")
                .append(spawned).append(" 个 Bot");
        if (result.failed > 0) {
            summary.append("，失败 ").append(result.failed).append(" 个");
        }
        summary.append("。当前: 真实玩家 ").append(result.realPlayers)
                .append("，Bot ").append(result.botPlayers)
                .append("，总人数 ").append(result.currentPlayers).append('/').append(cap)
                .append("，状态 ").append(result.state).append("。");
        if (result.failed > 0) {
            plugin.getLogger().warning(summary.toString()
                    + " 已加入的 Bot 保持不变，可重新执行 /swbots full 继续补位。");
            if (!result.failures.isEmpty()) {
                plugin.getLogger().warning("[补位] 失败原因: " + result.failures.get(0));
            }
        } else {
            plugin.getLogger().info(summary.toString());
        }

        if (spawned == 0 && result.failed > 0) {
            result.error = "补位失败：" + (result.failures.isEmpty()
                    ? "未知原因" : result.failures.get(0));
        }
        return result;
    }

    private void fillLegacy(Location origin, FillResult result) {
        if (origin == null || origin.getWorld() == null) {
            result.error = "无法确定生成位置。";
            plugin.getLogger().warning("[补位] 失败: " + result.error);
            return;
        }
        int realPlayers = Bukkit.getOnlinePlayers().size();
        int total = realPlayers + bots.size();
        int cap = settings.maxTotalPlayers;
        int target = Math.min(settings.targetPlayers, cap);
        if (target < total) {
            target = total;
        }
        int wanted = target - total;
        int room = cap - total;
        int amount = Math.min(wanted, room);
        result.minPlayers = 2;
        result.maxPlayers = cap;
        result.targetPlayers = target;
        result.realPlayers = realPlayers;
        result.botPlayers = bots.size();
        result.currentPlayers = total;

        if (amount <= 0) {
            result.notice = total >= cap ? "人数已满（" + total + "/" + cap + "）。"
                    : "人数已达标（" + total + "/" + cap + "）。";
            plugin.getLogger().info("[补位] " + result.notice);
            return;
        }

        int spawned = 0;
        for (int i = 0; i < amount; i++) {
            String name = findAvailableName();
            if (name == null) {
                result.failures.add("没有可用的 Bot 名称。");
                plugin.getLogger().severe("[Bot] 生成失败: 没有可用的 Bot 名称。");
                break;
            }
            Location spawn = findSpawnLocation(origin);
            Bot bot = spawnBot(name, spawn);
            if (bot == null) {
                result.failures.add("Bot 实体创建失败。");
                plugin.getLogger().severe("[Bot] " + name + " 生成失败（实体创建失败）。");
                break;
            }
            spawned++;
        }
        result.spawned = spawned;
        result.failed = amount - spawned;
        result.botPlayers = bots.size();
        result.realPlayers = Bukkit.getOnlinePlayers().size();
        result.currentPlayers = result.realPlayers + result.botPlayers;
        result.state = "FALLBACK";
        if (result.failed > 0) {
            plugin.getLogger().warning("[补位] 完成: 新增 " + spawned + "，失败 "
                    + result.failed + "。可重新执行 /swbots full 继续。");
        } else {
            plugin.getLogger().info("[补位] 完成: 新增 " + spawned + " 个 Bot，当前总人数 "
                    + result.currentPlayers + "/" + cap + "。");
        }
    }

    /**
     * Spawns up to {@code amount} bots and joins them to the arena. Every
     * attempt re-checks the arena state and head count so a countdown that
     * started mid-loop is not overfilled. Returns the number of bots that
     * actually joined; every failure reason is appended to {@code failures}.
     */
    private int spawnAndJoin(HSkyWarsHook.ArenaInfo arena, int amount, List<String> failures) {
        int spawned = 0;
        for (int i = 0; i < amount; i++) {
            // The state can change after each join (countdown cancelled, arena
            // filled by someone else); bail out instead of overfilling.
            String state = hook.state(arena.arena);
            if (!"WAITTING".equals(state) && !"STARTING".equals(state)
                    && !"FULL".equals(state)) {
                failures.add("竞技场状态已变为 " + state + "，停止补位。");
                plugin.getLogger().warning("[补位] " + failures.get(failures.size() - 1));
                break;
            }
            int headroom = Math.min(arena.maxPlayers, settings.maxTotalPlayers)
                    - hook.playerCount(arena.arena);
            if (headroom <= 0) {
                failures.add("竞技场人数已满（含服主上限 "
                        + Math.min(arena.maxPlayers, settings.maxTotalPlayers) + "），停止补位。");
                plugin.getLogger().warning("[补位] " + failures.get(failures.size() - 1));
                break;
            }

            String name = findAvailableName();
            if (name == null) {
                failures.add("没有可用的 Bot 名称。");
                plugin.getLogger().severe("[Bot] 生成失败: 没有可用的 Bot 名称。");
                break;
            }

            Location spawnLocation = hook.getInitialLocation(arena.arena);
            if (spawnLocation == null) {
                spawnLocation = senderLocation();
            }
            if (spawnLocation == null) {
                failures.add("无法确定 Bot 生成位置（竞技场没有等待点/出生点）。");
                plugin.getLogger().severe("[补位] " + failures.get(failures.size() - 1));
                break;
            }

            Bot bot = spawnBot(name, spawnLocation);
            if (bot == null) {
                failures.add("Bot 实体创建失败（NMS 生成失败）。");
                plugin.getLogger().severe("[Bot] " + name + " 生成失败（实体创建失败），停止补位。");
                break;
            }

            boolean added = false;
            try {
                added = hook.addPlayer(arena.arena, bot.getCraftPlayer());
            } catch (Exception exception) {
                plugin.getLogger().warning("[Bot] HSkyWars 拒绝 " + name
                        + " 加入竞技场 " + arena.name + ": " + StringUtils.rootMessage(exception));
                failures.add("HSkyWars 拒绝 " + name + " 加入: " + StringUtils.rootMessage(exception));
            }
            if (!added) {
                // The join may have partially applied (membership set, then the
                // cage paste failed); clean the membership up before despawning.
                cleanupRejectedBot(arena, bot);
                if (failures.isEmpty()) {
                    failures.add("HSkyWars 没有接受 " + name + "（无可用出生点或状态已变化）。");
                    plugin.getLogger().warning("[补位] " + failures.get(0));
                }
                break;
            }

            bot.bindArena(hook, arena.arena, arena.name, hook.arenaCenter(arena.arena),
                    hook.getAssignedSpawn(arena.arena, bot.getCraftPlayer()));
            spawned++;
            plugin.getLogger().info("[Bot] " + name + " 已加入竞技场 " + arena.name
                    + "（第 " + spawned + "/" + amount + " 个）。");
        }
        return spawned;
    }

    private Location senderLocation() {
        List<Player> online = new ArrayList<Player>(Bukkit.getOnlinePlayers());
        return online.isEmpty() ? null : online.get(0).getLocation();
    }

    /** Removes a bot that HSkyWars rejected, including any partial membership. */
    private void cleanupRejectedBot(HSkyWarsHook.ArenaInfo arena, Bot bot) {
        try {
            if (hook.isMember(arena.arena, bot.getCraftPlayer())) {
                hook.removePlayer(arena.arena, bot.getCraftPlayer());
            }
        } catch (Exception exception) {
            plugin.getLogger().warning("[Bot] 清理被拒 Bot " + bot.getName()
                    + " 的竞技场成员资格失败: " + StringUtils.rootMessage(exception));
        }
        discardBot(bot);
    }

    /** Counts how many of the arena's members are bots managed by this plugin. */
    private int countArenaBots(HSkyWarsHook.ArenaInfo arena) {
        int count = 0;
        for (Player member : arena.players) {
            if (findBot(member.getName()) != null) {
                count++;
            }
        }
        return count;
    }

    /** Same as {@link #countArenaBots} but re-reads the arena by object. */
    private int countArenaBotsByName(Object arena) {
        Object raw = null;
        try {
            raw = hook.members(arena);
        } catch (Exception exception) {
            return 0;
        }
        if (!(raw instanceof List)) {
            return 0;
        }
        int count = 0;
        for (Object member : (List<?>) raw) {
            if (member instanceof Player && findBot(((Player) member).getName()) != null) {
                count++;
            }
        }
        return count;
    }

    private Bot findBot(String name) {
        for (Bot bot : bots) {
            if (bot.getName().equals(name)) {
                return bot;
            }
        }
        return null;
    }

    public Bot spawnBot(String name, Location location) {
        if (name == null || location == null || reservedNames.contains(name)) {
            return null;
        }
        return createBot(name, location);
    }

    private Bot createBot(String name, Location location) {
        EntityPlayer npc = FakePlayerFactory.create(location, name);
        if (npc == null) {
            return null;
        }
        reservedNames.add(name);
        Bot bot = new Bot(plugin, this, com.example.swbots.nms.BotBody.wrap(npc), name, location.clone());
        bots.add(bot);
        return bot;
    }

    private void discardBot(Bot bot) {
        bots.remove(bot);
        reservedNames.remove(bot.getName());
        bot.despawn();
    }

    private String findAvailableName() {
        for (String candidate : BOT_NAMES) {
            if (!reservedNames.contains(candidate)) {
                return candidate;
            }
        }
        for (int i = 1; i < 1000; i++) {
            String candidate = "SkyBot_" + i;
            if (!reservedNames.contains(candidate)) {
                return candidate;
            }
        }
        return null;
    }

    private Location findSpawnLocation(Location origin) {
        World world = origin.getWorld();
        double angle = random.nextDouble() * Math.PI * 2.0D;
        double radius = 2.0D + random.nextDouble() * 4.0D;
        int x = (int) Math.floor(origin.getX() + Math.cos(angle) * radius);
        int z = (int) Math.floor(origin.getZ() + Math.sin(angle) * radius);

        int highest = world.getHighestBlockYAt(x, z);
        if (highest <= 1) {
            x = origin.getBlockX();
            z = origin.getBlockZ();
            highest = world.getHighestBlockYAt(x, z);
        }
        if (highest <= 1) {
            highest = origin.getBlockY();
        }

        int y = highest + 1;
        while (y < world.getMaxHeight() - 1
                && (BlockUtils.isSolid(world.getBlockAt(x, y, z))
                || BlockUtils.isSolid(world.getBlockAt(x, y + 1, z)))) {
            y++;
        }

        return new Location(world, x + 0.5D, y, z + 0.5D,
                random.nextFloat() * 360.0F, 0.0F);
    }

    /**
     * A bot died. The entity is removed; if it was still an arena member the
     * membership is dropped through HSkyWars so its checkWin can end the game
     * correctly (bots and real players both count towards the win check).
     */
    public void onBotDeath(Bot bot) {
        if (!bots.remove(bot)) {
            return;
        }
        reservedNames.remove(bot.getName());
        if (bot.isEarlyAttacker()) {
            releaseEarlyAttacker(bot.getArenaName());
        }
        bot.despawn();

        if (bot.isArenaBot()) {
            plugin.getLogger().info("[Bot] " + bot.getName() + " 在竞技场 "
                    + bot.getArenaName() + " 中死亡并退出对局，剩余 Bot "
                    + bots.size() + " 个。");
            removeFromArenaQuietly(bot);
            return;
        }

        if (shuttingDown || !plugin.isEnabled()) {
            return;
        }
        // Non-arena bots (no HSkyWars installed) respawn at their island.
        final String name = bot.getName();
        final Location spawn = bot.getSpawnLocation();
        BukkitTask task = Bukkit.getScheduler().runTaskLater(plugin, new Runnable() {
            @Override
            public void run() {
                if (shuttingDown || !plugin.isEnabled()) {
                    return;
                }
                int total = Bukkit.getOnlinePlayers().size() + bots.size();
                if (total < settings.maxTotalPlayers) {
                    createBot(name, spawn);
                } else {
                    reservedNames.remove(name);
                }
            }
        }, 60L);
        respawnTasks.add(task);
    }

    private void removeFromArenaQuietly(Bot bot) {
        if (hook == null || bot.getArena() == null) {
            return;
        }
        try {
            // Administrative cleanup must NOT call Arena.removePlayer/checkWin:
            // doing that for every bot on /swbots clear or server shutdown caused
            // false solo-win events and lobby teleports (seen in server logs).
            hook.detachParticipant(bot.getArena(), bot.getCraftPlayer(), true);
        } catch (Exception exception) {
            plugin.getLogger().warning("[Bot] 清理 " + bot.getName() + " 的 HSkyWars 数据失败: "
                    + StringUtils.rootMessage(exception));
        }
    }

    /** Called by a bot that HSkyWars removed from its arena mid-game. */
    public void onBotLeftArena(Bot bot) {
        if (!bots.remove(bot)) {
            return;
        }
        if (bot.isEarlyAttacker()) {
            releaseEarlyAttacker(bot.getArenaName());
        }
        removeFromArenaQuietly(bot);
        bot.despawn();
        reservedNames.remove(bot.getName());
        plugin.getLogger().info("[Bot] " + bot.getName() + " 已被移出竞技场 "
                + (bot.getArenaName() == null ? "?" : bot.getArenaName())
                + "，剩余 Bot " + bots.size() + " 个。");
    }

    /** First bot of an arena to observe the game starting resets chest memory. */
    public void onArenaGameStarted(Bot bot) {
        if (startedGames.add(bot.getArenaName())) {
            lootedChests.clear();
            earlyAttackersByArena.put(bot.getArenaName(), Integer.valueOf(0));
            ChestLocator locator = chestLocators.get(bot.getArenaName());
            if (locator != null) {
                locator.markRefilled();
            }
            plugin.getLogger().info("[Bot] 竞技场 " + bot.getArenaName()
                    + " 已开局，Bot 开始行动（当前共 " + bots.size() + " 个 Bot）。");
        }
    }

    public synchronized boolean claimEarlyAttacker() {
        return claimEarlyAttacker(null);
    }

    public synchronized boolean claimEarlyAttacker(String arenaName) {
        String key = arenaName == null ? "" : arenaName;
        Integer count = earlyAttackersByArena.get(key);
        int value = count == null ? 0 : count.intValue();
        if (value >= 2) {
            return false;
        }
        earlyAttackersByArena.put(key, Integer.valueOf(value + 1));
        return true;
    }

    /** Frees an opening-rush slot (bot died or left the arena). */
    public synchronized void releaseEarlyAttacker() {
        releaseEarlyAttacker(null);
    }

    public synchronized void releaseEarlyAttacker(String arenaName) {
        String key = arenaName == null ? "" : arenaName;
        Integer count = earlyAttackersByArena.get(key);
        int value = count == null ? 0 : count.intValue();
        earlyAttackersByArena.put(key, Integer.valueOf(Math.max(0, value - 1)));
    }

    /** Arena went back to waiting; the next game start may reset chests again. */
    public void onArenaWaiting(String arenaName) {
        if (arenaName != null) {
            startedGames.remove(arenaName);
            ChestLocator locator = chestLocators.get(arenaName);
            if (locator != null) locator.markRefilled();
        }
    }

    public VanillaActionService getActions() { return actions; }

    /** Identity check for managed fake players (not used to distinguish via packets). */
    public boolean isManagedBot(Player player) {
        return findBotByPlayer(player) != null;
    }

    private Bot findBotByPlayer(Player player) {
        if (player == null) return null;
        for (Bot bot : bots) {
            if (bot.getCraftPlayer() == player
                    || bot.getCraftPlayer().getUniqueId().equals(player.getUniqueId())) {
                return bot;
            }
        }
        return null;
    }

    /**
     * Keep HSkyWars' normal PlayerDeathEvent processing (kill credit, checkWin),
     * then remove the fake NPC after HSkyWars' 1-tick respawn/spectator task has
     * run, so it cannot respawn as a ghost or remain in cached/spectator lists.
     */
    @EventHandler(priority = EventPriority.MONITOR)
    public void onBotPlayerDeath(final PlayerDeathEvent event) {
        final Player deadPlayer = event.getEntity();
        final Bot bot = findBotByPlayer(deadPlayer);
        if (bot == null || bot.isDeathCleanupPending()) {
            return;
        }
        bot.markDeathCleanupPending();
        debugLogger.log(bot.getName(), "DEATH_EVENT", "触发 PlayerDeathEvent，最后伤害来源="
                + (event.getEntity().getLastDamageCause() != null
                    ? event.getEntity().getLastDamageCause().getCause() : "?")
                + " 死亡位置=" + deadPlayer.getLocation().getBlockX() + ","
                + deadPlayer.getLocation().getBlockY() + "," + deadPlayer.getLocation().getBlockZ());
        // Drop all collected equipment/blocks on death. Manually spawn from
        // getDrops() (fallback to inventory if keepInventory emptied the list)
        // so neither gamerules nor later inventory cleanup can swallow the loot.
        event.setKeepInventory(false);
        event.setKeepLevel(false);
        List<org.bukkit.inventory.ItemStack> deathLoot =
                new ArrayList<org.bukkit.inventory.ItemStack>();
        for (org.bukkit.inventory.ItemStack item : event.getDrops()) {
            if (item != null && item.getType() != org.bukkit.Material.AIR && item.getAmount() > 0) {
                deathLoot.add(item.clone());
            }
        }
        if (deathLoot.isEmpty()) {
            for (org.bukkit.inventory.ItemStack item : deadPlayer.getInventory().getContents()) {
                if (item != null && item.getType() != org.bukkit.Material.AIR && item.getAmount() > 0) {
                    deathLoot.add(item.clone());
                }
            }
            for (org.bukkit.inventory.ItemStack item : deadPlayer.getInventory().getArmorContents()) {
                if (item != null && item.getType() != org.bukkit.Material.AIR && item.getAmount() > 0) {
                    deathLoot.add(item.clone());
                }
            }
        }
        event.getDrops().clear();
        event.setDroppedExp(0);
        event.setDeathMessage(null);
        deadPlayer.getInventory().clear();
        int droppedStacks = 0;
        // Drop at the real death location: items from void deaths fall straight
        // into the void instead of being teleported back to an island.
        org.bukkit.Location dropLoc = deadPlayer.getLocation();
        for (org.bukkit.inventory.ItemStack loot : deathLoot) {
            try {
                deadPlayer.getWorld().dropItemNaturally(dropLoc, loot);
                droppedStacks++;
            } catch (Throwable ignored) {
                // Keep dropping remaining stacks even if one fails.
            }
        }
        debugLogger.log(bot.getName(), "DEATH_DROPS", "死亡掉落物品堆数=" + droppedStacks
                + " 撒落位置=" + dropLoc.getBlockX() + "," + dropLoc.getBlockY() + "," + dropLoc.getBlockZ()
                + (event.getEntity().getLastDamageCause() != null
                    && event.getEntity().getLastDamageCause().getCause()
                        == org.bukkit.event.entity.EntityDamageEvent.DamageCause.VOID
                    ? "(虚空死亡,掉落物随虚空吞噬)" : ""));

        final Object arenaObj = bot.getArena();
        final List<Player> survivalByOnlineList = new ArrayList<Player>();
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (!isManagedBot(online) && online.isOnline() && !online.isDead()
                    && online.getGameMode() == org.bukkit.GameMode.SURVIVAL
                    && online.getWorld() != null && online.getWorld().equals(deadPlayer.getWorld())) {
                survivalByOnlineList.add(online);
            }
        }

        BukkitTask cleanupTask = Bukkit.getScheduler().runTaskLater(plugin, new Runnable() {
            @Override public void run() {
                if (bot.isRemoved()) return;
                bots.remove(bot);
                reservedNames.remove(bot.getName());
                if (bot.isEarlyAttacker()) releaseEarlyAttacker(bot.getArenaName());
                if (hook != null && arenaObj != null) {
                    // Remove residual entries added by HSkyWars SpectatorListener
                    // and reset HData without invoking checkWin or GameLeaveEvent.
                    hook.detachParticipant(arenaObj, deadPlayer, true);
                }
                bot.despawn();
                plugin.getLogger().info("[Bot] " + bot.getName()
                        + " 已在死亡结算后移除假人实体（保留击杀统计/胜负判定）。");
            }
        }, 2L);
        respawnTasks.add(cleanupTask);

        // hsw_hytsw_addon counts Bukkit.getOnlinePlayers() survival players on
        // ANY PlayerDeathEvent. When only 1 real player is in the world, bot death
        // can make that addon turn the surviving human into SPECTATOR at +20 ticks.
        if (!survivalByOnlineList.isEmpty()) {
            BukkitTask guardTask = Bukkit.getScheduler().runTaskLater(plugin, new Runnable() {
                @Override public void run() {
                    if (hook == null || arenaObj == null || shuttingDown) return;
                    for (Player p : survivalByOnlineList) {
                        if (p.isOnline() && !p.isDead()
                                && p.getGameMode() == org.bukkit.GameMode.SPECTATOR
                                && "INGAME".equals(hook.state(arenaObj))
                                && hook.isMember(arenaObj, p)) {
                            p.setGameMode(org.bukkit.GameMode.SURVIVAL);
                            plugin.getLogger().info("[兼容] 外部 hsw 插件因假人死亡把真人 "
                                    + p.getName() + " 误设为观察者，已恢复其生存模式。");
                        }
                    }
                }
            }, 23L);
            respawnTasks.add(guardTask);
        }
    }
    public PathPlanner getPathPlanner() { return pathPlanner; }

    public void onServerTick(long tick) {
        this.schedulerTick = tick;
        if (tick % 20L == 0L) {
            for (int i = explosionMarks.size() - 1; i >= 0; i--) {
                if (explosionMarks.get(i).expiresAt < tick) explosionMarks.remove(i);
            }
        }
    }

    public long getSchedulerTick() { return schedulerTick; }

    /** Returns an arena-local locator (never shares loot memory across rooms). */
    public ChestLocator getChestLocator(String arenaName, Location center, Location fallback) {
        String key = arenaName == null ? "legacy" : arenaName;
        Location anchor = center != null && center.getWorld() != null ? center : fallback;
        ChestLocator locator = chestLocators.get(key);
        if (locator == null || !locator.getAnchorWorldName().equals(anchor.getWorld().getName())) {
            locator = new ChestLocator(key, anchor, settings.ai);
            locator.forceRefresh(schedulerTick, 0L);
            chestLocators.put(key, locator);
        }
        return locator;
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityExplode(EntityExplodeEvent event) {
        recordExplosion(event.getLocation());
    }

    @EventHandler(ignoreCancelled = true)
    public void onBlockExplode(BlockExplodeEvent event) {
        recordExplosion(event.getBlock().getLocation());
    }

    private void recordExplosion(Location location) {
        explosionMarks.add(new ExplosionMark(location.clone(), schedulerTick + 200L));
        if (explosionMarks.size() > 200) explosionMarks.remove(0);
    }

    /** Main-thread snapshot of active explosion locations for async A*. */
    public List<Location> getExplosionLocations() {
        List<Location> result = new ArrayList<Location>();
        for (ExplosionMark mark : explosionMarks) {
            if (mark.expiresAt >= schedulerTick) result.add(mark.location.clone());
        }
        return result;
    }

    public boolean isLooted(Location chestLocation) {
        return lootedChests.contains(LocationUtils.toBlockLocation(chestLocation));
    }

    public void markLooted(Location chestLocation) {
        lootedChests.add(LocationUtils.toBlockLocation(chestLocation));
    }

    public List<Bot> getBots() {
        return Collections.unmodifiableList(new ArrayList<Bot>(bots));
    }

    public HSkyWarsHook getHook() {
        return hook;
    }

    public Set<String> getFilledArenas() {
        return Collections.unmodifiableSet(new HashSet<String>(filledArenas));
    }

    public void clearAll() {
        for (BukkitTask task : respawnTasks) {
            task.cancel();
        }
        respawnTasks.clear();
        for (Bot bot : new ArrayList<Bot>(bots)) {
            if (bot.isArenaBot()) {
                removeFromArenaQuietly(bot);
            }
            bot.despawn();
        }
        bots.clear();
        reservedNames.clear();
        lootedChests.clear();
        filledArenas.clear();
        startedGames.clear();
        earlyAttackersByArena.clear();
        chestLocators.clear();
        explosionMarks.clear();
    }

    public void shutdown() {
        shuttingDown = true;
        if (scheduler != null) {
            scheduler.stop();
            scheduler = null;
        }
        pathPlanner.shutdown();
        clearAll();
        debugLogger.log("MANAGER", "SHUTDOWN", "BotManager 关闭，所有 Bot 已清理");
        debugLogger.close();
    }
}
