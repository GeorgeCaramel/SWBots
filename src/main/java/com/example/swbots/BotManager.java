package com.example.swbots;

import net.minecraft.server.v1_8_R3.EntityPlayer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.logging.Level;

/**
 * Owns every bot, the shared looted-chest memory, HSkyWars arena integration
 * and the per-tick scheduler.
 */
public final class BotManager implements Listener {

    public static final int TARGET_PLAYER_COUNT = 8;
    public static final int MAX_BOTS = TARGET_PLAYER_COUNT - 1;

    private static final String[] BOT_NAMES = {
            "SkyBot_Alpha",
            "SkyBot_Beta",
            "SkyBot_Gamma",
            "SkyBot_Delta",
            "SkyBot_Epsilon",
            "SkyBot_Zeta",
            "SkyBot_Eta"
    };

    /** Result of a /swbots full attempt, for readable command feedback. */
    public static final class FillResult {
        public int spawned;
        public int currentPlayers;
        public int targetPlayers;
        public int minPlayers;
        public int maxPlayers;
        public String arenaName;
        public String state;
        public String error;
    }

    private final SkyWarsBots plugin;
    private final List<Bot> bots = new ArrayList<Bot>();
    private final Set<Location> lootedChests = new HashSet<Location>();
    private final Set<String> reservedNames = new HashSet<String>();
    private final List<BukkitTask> respawnTasks = new ArrayList<BukkitTask>();
    private final Random random = new Random();

    private HSkyWarsHook hook;
    private BukkitTask tickTask;
    private boolean shuttingDown;

    public BotManager(SkyWarsBots plugin) {
        this.plugin = plugin;
    }

    public void start() {
        this.hook = HSkyWarsHook.create(plugin);
        Bukkit.getPluginManager().registerEvents(this, plugin);
        tickTask = Bukkit.getScheduler().runTaskTimer(plugin, new Runnable() {
            @Override
            public void run() {
                tickAll();
            }
        }, 1L, 1L);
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
     * solo arena). Bot count is raised to the arena's minimum, up to a total
     * of eight players or the arena's spawn capacity.
     */
    public FillResult fill(Player sender, Location fallbackOrigin) {
        FillResult result = new FillResult();
        if (hook == null) {
            fillLegacy(fallbackOrigin, result);
            return result;
        }

        HSkyWarsHook.ArenaInfo arena = hook.findArena(sender);
        if (arena == null) {
            result.error = "没有找到可加入的 SkyWars 竞技场（需要等待中或倒计时中且有空格）。";
            return result;
        }

        result.arenaName = arena.name;
        result.state = arena.state;
        result.minPlayers = arena.minPlayers;
        result.maxPlayers = arena.maxPlayers;
        result.currentPlayers = arena.playerCount;

        if (!"WAITTING".equals(arena.state) && !"STARTING".equals(arena.state)) {
            result.error = "竞技场 " + arena.name + " 当前状态为 " + arena.state
                    + "，不能加入（可能已经开局或正在重置）。";
            return result;
        }

        int target = Math.min(arena.maxPlayers,
                Math.max(arena.minPlayers, TARGET_PLAYER_COUNT));
        if (target < arena.playerCount) {
            target = arena.playerCount;
        }
        result.targetPlayers = target;

        int amount = target - arena.playerCount;
        if (amount <= 0) {
            result.error = "竞技场 " + arena.name + " 人数已达标（"
                    + arena.playerCount + "/" + arena.maxPlayers + "）。";
            return result;
        }

        Location spawnLocation = hook.getInitialLocation(arena.arena);
        if (spawnLocation == null) {
            spawnLocation = fallbackOrigin;
        }

        int spawned = 0;
        for (int i = 0; i < amount; i++) {
            String name = findAvailableName();
            if (name == null) {
                break;
            }
            Bot bot = spawnBot(name, spawnLocation);
            if (bot == null) {
                break;
            }
            boolean added = false;
            try {
                added = hook.addPlayer(arena.arena, bot.getCraftPlayer());
            } catch (Exception exception) {
                plugin.getLogger().log(Level.WARNING,
                        "HSkyWars rejected bot " + name, exception);
            }
            if (!added) {
                discardBot(bot);
                break;
            }
            bot.bindArena(hook, arena.arena, arena.name, arena.center,
                    bot.getLocation());
            spawned++;
        }

        result.spawned = spawned;
        result.currentPlayers = hook.playerCount(arena.arena);
        result.state = hook.state(arena.arena);
        if (spawned == 0) {
            result.error = "HSkyWars 没有接受假人加入竞技场 " + arena.name
                    + "（没有可用出生点或状态已变化）。";
        }
        return result;
    }

    private void fillLegacy(Location origin, FillResult result) {
        if (origin == null || origin.getWorld() == null) {
            result.error = "无法确定生成位置。";
            return;
        }
        int online = Bukkit.getOnlinePlayers().size() + bots.size();
        int wanted = TARGET_PLAYER_COUNT - online;
        int room = MAX_BOTS - bots.size();
        int amount = Math.min(wanted, room);
        result.minPlayers = 2;
        result.maxPlayers = TARGET_PLAYER_COUNT;
        result.targetPlayers = TARGET_PLAYER_COUNT;

        int spawned = 0;
        for (int i = 0; i < amount; i++) {
            String name = findAvailableName();
            if (name == null) {
                break;
            }
            Location spawn = findSpawnLocation(origin);
            Bot bot = spawnBot(name, spawn);
            if (bot == null) {
                break;
            }
            spawned++;
        }
        result.spawned = spawned;
        result.currentPlayers = Bukkit.getOnlinePlayers().size() + bots.size();
        result.state = "FALLBACK";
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
        Bot bot = new Bot(plugin, this, npc, name, location.clone());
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
                && (isSolid(world.getBlockAt(x, y, z))
                || isSolid(world.getBlockAt(x, y + 1, z)))) {
            y++;
        }

        return new Location(world, x + 0.5D, y, z + 0.5D,
                random.nextFloat() * 360.0F, 0.0F);
    }

    private boolean isSolid(Block block) {
        Material type = block.getType();
        return type != Material.AIR && type.isSolid();
    }

    public void onBotDeath(Bot bot) {
        if (!bots.remove(bot)) {
            return;
        }
        bot.despawn();

        // HSkyWars removes the dead player from its arena and handles
        // checkWin/respawn itself. Do not create a replacement entity that is
        // not part of that arena; the next /swbots full can refill.
        if (bot.isArenaBot() || shuttingDown) {
            reservedNames.remove(bot.getName());
            return;
        }

        final String name = bot.getName();
        final Location spawn = bot.getSpawnLocation();
        BukkitTask task = Bukkit.getScheduler().runTaskLater(plugin, new Runnable() {
            @Override
            public void run() {
                if (shuttingDown || !plugin.isEnabled()) {
                    return;
                }
                if (bots.size() < MAX_BOTS) {
                    createBot(name, spawn);
                } else {
                    reservedNames.remove(name);
                }
            }
        }, 60L);
        respawnTasks.add(task);
    }

    /** Called by a bot that was revived/removed from its arena mid-game. */
    public void onBotLeftArena(Bot bot) {
        if (!bots.remove(bot)) {
            return;
        }
        bot.despawn();
        reservedNames.remove(bot.getName());
    }

    public boolean isLooted(Location chestLocation) {
        return lootedChests.contains(normalizeChest(chestLocation));
    }

    public void markLooted(Location chestLocation) {
        lootedChests.add(normalizeChest(chestLocation));
    }

    private Location normalizeChest(Location location) {
        return new Location(location.getWorld(),
                location.getBlockX(), location.getBlockY(), location.getBlockZ(),
                0.0F, 0.0F);
    }

    public List<Bot> getBots() {
        return Collections.unmodifiableList(new ArrayList<Bot>(bots));
    }

    public HSkyWarsHook getHook() {
        return hook;
    }

    public void clearAll() {
        for (BukkitTask task : respawnTasks) {
            task.cancel();
        }
        respawnTasks.clear();
        for (Bot bot : new ArrayList<Bot>(bots)) {
            if (bot.isArenaBot() && hook != null) {
                try {
                    hook.removePlayer(bot.getArena(), bot.getCraftPlayer());
                } catch (Exception exception) {
                    plugin.getLogger().log(Level.WARNING,
                            "Failed to remove " + bot.getName() + " from HSkyWars",
                            exception);
                }
            }
            bot.despawn();
        }
        bots.clear();
        reservedNames.clear();
        lootedChests.clear();
    }

    public void shutdown() {
        shuttingDown = true;
        if (tickTask != null) {
            tickTask.cancel();
            tickTask = null;
        }
        clearAll();
    }
}
