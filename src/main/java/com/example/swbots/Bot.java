package com.example.swbots;

import com.example.swbots.ai.BotState;
import com.example.swbots.nms.BotBody;
import com.utils.BlockUtils;
import com.utils.ItemUtils;
import com.utils.LocationUtils;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Training-target bot (SkyWarsBots 1.3.1): simple, deterministic main-thread loop
 *   1. On INGAME align once to assigned spawn.
 *   2. Teleport to a verified adjacent spot of the nearest unlooted chest,
 *      right-click so HSkyWars lazy-refills, then equip weapon + armor upgrades.
 *   3. After >=1 chest (up to 3), chase and melee real human players.
 * Writes step-by-step diagnostics to plugins/SkyWarsBots/botdebug.log.
 */
public final class Bot {

    private static final double HUMAN_SEARCH_RANGE_SQ = 64.0D * 64.0D;
    private static final double ATTACK_REACH = 3.25D;
    private static final int ATTACK_INTERVAL_TICKS = 11;
    private static final int MAX_CHEST_TRIES = 3;

    private final SkyWarsBots plugin;
    private final BotManager manager;
    private final BotBody body;
    private final Player bukkitPlayer;
    private final String name;
    private final VanillaActionService actions;
    private final BotDebugLogger debug;

    private Location spawnLocation;
    private HSkyWarsHook hook;
    private Object arena;
    private String arenaName;
    private Location arenaCenter;
    private String arenaState;
    private boolean gameStarted;
    private boolean removed;

    private BotState state = BotState.IDLE;
    private long ticks;
    private ChestLocator chestLocator;

    // Loot state
    private int chestTries;
    private long nextLootTick;
    private final Set<String> skippedChestKeys = new HashSet<String>();
    private int equippedWeaponScore = -1;
    private String lastWeaponLabel = "无";

    // Combat state
    private Player revengeTarget;
    private long revengeUntilTick;
    private long nextAttackTick;
    private int attackCount;
    private String lastLoggedTargetName = "";
    private Player lastTargetSnapshot;
    private long lastNoTargetLogTick = -1000L;
    private long lastChaseBlockedLogTick = -1000L;

    // Simple movement / gravity / knockback state
    private double verticalVelocity = -0.08D;
    private double knockX;
    private double knockZ;
    private int knockTicks;
    private boolean deathCleanupPending;

    Bot(SkyWarsBots plugin, BotManager manager, BotBody body,
        String name, Location spawnLocation) {
        this.plugin = plugin;
        this.manager = manager;
        this.body = body;
        this.bukkitPlayer = body.getPlayer();
        this.name = name;
        this.spawnLocation = spawnLocation.clone();
        this.actions = manager.getActions();
        this.debug = manager.getDebugLogger();
        this.body.getPlayer().setHealth(20.0F);
        debug.log(name, "SPAWN", "创建假人于 " + formatLoc(spawnLocation));
    }

    public void bindArena(HSkyWarsHook hook, Object arena, String arenaName,
                          Location center, Location assignedSpawn) {
        this.hook = hook;
        this.arena = arena;
        this.arenaName = arenaName;
        this.arenaCenter = center == null ? null : center.clone();
        this.arenaState = hook.state(arena);
        this.gameStarted = "INGAME".equals(this.arenaState);
        this.chestLocator = manager.getChestLocator(arenaName, center,
                assignedSpawn != null ? assignedSpawn : getLocation());
        this.chestLocator.refresh(manager.getSchedulerTick(), 0L);
        this.state = BotState.IDLE;
        if (assignedSpawn != null && assignedSpawn.getWorld() != null) {
            Location startPoint = assignedSpawn.clone().add(0.5D, 0.2D, 0.5D);
            this.spawnLocation = assignedSpawn.clone();
            this.body.teleportTo(startPoint);
        }
        debug.log(name, "BIND", "绑定竞技场 " + arenaName + " 状态=" + this.arenaState
                + " 中心=" + formatLoc(center) + " 分配出生点=" + formatLoc(assignedSpawn)
                + " 当前位置=" + formatLoc(getLocation()));
        if (this.gameStarted) {
            startRound(manager.getSchedulerTick());
        }
    }

    public void tick() {
        tickFrame(manager.getSchedulerTick() + 1L, true);
    }

    public void tickFrame(long nowTick, boolean allowDecision) {
        if (removed || deathCleanupPending) {
            return;
        }
        debug.setTick(nowTick);
        if (!isAlive()) {
            setState(BotState.DEAD_RESPAWN, "生命值<=0或实体dead");
            manager.onBotDeath(this);
            return;
        }
        ticks = nowTick;

        if (arena != null) {
            if (nowTick % 5L == 0L) {
                String previousState = arenaState;
                arenaState = hook.state(arena);
                if (!java.util.Objects.equals(previousState, arenaState)) {
                    debug.log(name, "ARENA_STATE", previousState + " -> " + arenaState
                            + " 是否成员=" + hook.isMember(arena, bukkitPlayer)
                            + " 游戏模式=" + bukkitPlayer.getGameMode()
                            + " 位置=" + formatLoc(getLocation()));
                }
            }
            if (!"INGAME".equals(arenaState)) {
                holdDuringWaiting();
                return;
            }
            if (!gameStarted) {
                startRound(nowTick);
            }
            if (nowTick % 20L == 0L) {
                boolean member = hook.isMember(arena, bukkitPlayer);
                if (!member || bukkitPlayer.getGameMode() == GameMode.SPECTATOR) {
                    debug.log(name, "LEFT_ARENA", "成员检查不通过 member=" + member
                            + " gameMode=" + bukkitPlayer.getGameMode());
                    setState(BotState.DEAD_RESPAWN, "不再是对局成员或被设为观察者");
                    manager.onBotLeftArena(this);
                    return;
                }
            }
        } else if (!gameStarted) {
            startRound(nowTick);
        }

        if (nowTick % 20L == 0L) {
            logHeartbeat(nowTick);
        }

        if (state == BotState.LOOT_ISLAND || state == BotState.SEARCH_CHEST || state == BotState.IDLE) {
            tickLoot(nowTick);
        }
        if (state == BotState.COMBAT) {
            tickCombat(nowTick);
        } else {
            stepPhysics(0.0D, 0.0D);
        }
    }

    private void setState(BotState next, String reason) {
        if (state != next) {
            debug.log(name, "STATE", state + " -> " + next + " 原因: " + reason);
            state = next;
        }
    }

    private void holdDuringWaiting() {
        if ("WAITTING".equals(arenaState) && gameStarted) {
            debug.log(name, "ROUND_RESET", "竞技场回到 WAITTING，重置本局标记");
            gameStarted = false;
        }
        if ("WAITTING".equals(arenaState) && nowTickModulo(ticks) == 0L) {
            manager.onArenaWaiting(arenaName);
        }
        body.setSprinting(false);
        body.clearServerVelocity();
        setState(BotState.IDLE, "等待/开局前保持");
    }

    private static long nowTickModulo(long value) { return value % 20L; }

    private void startRound(long nowTick) {
        gameStarted = true;
        if (bukkitPlayer.getGameMode() != GameMode.SURVIVAL) {
            bukkitPlayer.setGameMode(GameMode.SURVIVAL);
        }
        if (bukkitPlayer.getFoodLevel() < 18) {
            bukkitPlayer.setFoodLevel(20);
        }
        Location assigned = null;
        if (arena != null && hook != null) {
            assigned = hook.getAssignedSpawn(arena, bukkitPlayer);
            if (assigned != null && assigned.getWorld() != null) {
                Location startPoint = assigned.clone().add(0.5D, 0.2D, 0.5D);
                spawnLocation = assigned.clone();
                body.teleportTo(startPoint);
            }
        }
        Location loc = getLocation();
        if (loc.getWorld() != null && loc.getY() > 1.0D) {
            spawnLocation = loc.clone();
        }
        chestLocator = manager.getChestLocator(arenaName, arenaCenter != null ? arenaCenter : loc, spawnLocation);
        chestLocator.forceRefresh(nowTick, 0L);
        chestTries = 0;
        nextLootTick = nowTick + 2L;
        equippedWeaponScore = ItemUtils.bestInventoryWeaponScore(bukkitPlayer.getInventory());
        lastWeaponLabel = ItemUtils.label(ItemUtils.bestInventoryWeaponType(bukkitPlayer.getInventory()));
        skippedChestKeys.clear();
        attackCount = 0;
        verticalVelocity = -0.08D;
        setState(BotState.LOOT_ISLAND, "开局开始搜箱拿装备");
        manager.onArenaGameStarted(this);
        plugin.getLogger().info("[Bot] " + name + " 练习靶子开局，位置 "
                + loc.getBlockX() + "," + loc.getBlockY() + "," + loc.getBlockZ() + "。");
        debug.log(name, "ROUND_START", "assigned=" + formatLoc(assigned)
                + " 对齐后位置=" + formatLoc(loc) + " 初始武器=" + lastWeaponLabel
                + " 初始装备=" + inventoryBrief() + " 缓存箱候选数=" + chestLocator.sortedAvailable(loc).size());
    }

    // ------------------------------------------------------------------
    // Loot flow with detailed step logging
    // ------------------------------------------------------------------

    private void tickLoot(long nowTick) {
        if ((chestTries >= 1 && hasWeapon()) || chestTries >= MAX_CHEST_TRIES) {
            setState(BotState.COMBAT, "满足结束搜装条件(尝试箱=" + chestTries + ", 有武器=" + hasWeapon() + ")");
            plugin.getLogger().info("[Bot] " + name + " 结束搜装（武器: " + lastWeaponLabel
                    + "，尝试箱子 " + chestTries + " 个），开始追击真人。");
            return;
        }
        if (nowTick < nextLootTick) {
            return;
        }
        nextLootTick = nowTick + 8L;
        if (chestLocator == null) {
            debug.log(name, "CHEST_NONE", "chestLocator 为 null，放弃搜装直接战斗");
            chestTries = MAX_CHEST_TRIES;
            setState(BotState.COMBAT, "无 chestLocator");
            return;
        }

        List<Location> available = chestLocator.sortedAvailable(getLocation());
        Location chosen = null;
        for (Location candidate : available) {
            if (skippedChestKeys.contains(LocationUtils.blockKey(candidate))) continue;
            if (LocationUtils.horizontalDistanceSquared(candidate, spawnLocation) <= 30.0D * 30.0D) {
                chosen = candidate;
                break;
            }
        }
        if (chosen == null) {
            for (Location candidate : available) {
                if (!skippedChestKeys.contains(LocationUtils.blockKey(candidate))) {
                    chosen = candidate;
                    break;
                }
            }
        }
        debug.log(name, "CHEST_PICK", "可选箱数=" + available.size()
                + " 本地已跳过=" + skippedChestKeys.size()
                + " 本岛30格内=" + LocationUtils.horizontalDistanceSquared(chosen == null ? getLocation() : chosen, spawnLocation) + " 选中="
                + formatLoc(chosen) + " 出生点=" + formatLoc(spawnLocation));

        if (chosen == null) {
            chestTries = MAX_CHEST_TRIES;
            setState(BotState.COMBAT, "没有可选箱子");
            plugin.getLogger().warning("[Bot] " + name + " 没有找到可打开的箱子，空手进入战斗。");
            return;
        }

        try {
            Block chestBlock = chosen.getBlock();
            Location standSpot = BlockUtils.findChestStandSpot(chestBlock, 3.6D);
            if (standSpot == null) {
                skippedChestKeys.add(LocationUtils.blockKey(chosen));
                plugin.getLogger().info("[Bot] " + name + " 跳过无安全站位的箱子 "
                        + LocationUtils.blockKey(chosen));
                debug.log(name, "CHEST_SPOT_FAIL", "箱子方块类型=" + chestBlock.getType()
                        + " 区块已加载=" + chestBlock.getChunk().isLoaded() + " 坐标=" + formatLoc(chosen));
                return;
            }

            Location beforeMove = getLocation();
            body.teleportTo(standSpot);
            facePoint(chestBlock.getLocation().add(0.5D, 0.4D, 0.5D));
            verticalVelocity = -0.08D;
            debug.log(name, "CHEST_TELEPORT", formatLoc(beforeMove) + " -> 站位 " + formatLoc(standSpot)
                    + " 眼到箱心距离=" + String.format("%.2f",
                        standSpot.clone().add(0, 1.62, 0).distance(chestBlock.getLocation().add(0.5, 0.5, 0.5))));

            boolean rightClickOk = actions.fireChestRightClick(body, chestBlock);
            debug.log(name, "CHEST_RIGHT_CLICK", "事件通过/未被取消=" + rightClickOk
                    + " 手持=" + ItemUtils.itemBrief(body.getHeldItem())
                    + " 所在竞技场=" + (arenaName != null));

            Inventory chestInventory = null;
            boolean fromChestGame = false;
            boolean fallbackRefill = false;
            if (hook != null && arena != null) {
                chestInventory = hook.getRefilledChestInventory(arena, chestBlock.getLocation());
                fromChestGame = chestInventory != null;
            }
            if (chestInventory == null && chestBlock.getState() instanceof Chest) {
                chestInventory = ((Chest) chestBlock.getState()).getInventory();
            }
            if (chestInventory != null && ItemUtils.countNonAir(chestInventory) == 0
                    && hook != null && arena != null) {
                Inventory refilled = hook.refillChestDirectly(arena, chestBlock.getLocation());
                if (refilled != null) {
                    chestInventory = refilled;
                    fromChestGame = true;
                    fallbackRefill = true;
                }
            }
            if (chestInventory == null) {
                skippedChestKeys.add(LocationUtils.blockKey(chosen));
                debug.log(name, "CHEST_INV_FAIL", "ChestGame与方块库存均拿不到，跳过该箱");
                return;
            }

            int beforeItems = ItemUtils.countNonAir(chestInventory);
            String contentsBefore = ItemUtils.summarizeContents(chestInventory, 10);
            PlayerInventory inv = bukkitPlayer.getInventory();
            int minUpgradeScore = equippedWeaponScore;
            ItemUtils.LootResult loot = ItemUtils.lootWeaponAndArmor(chestInventory, inv, minUpgradeScore);
            if (loot.weaponScore > equippedWeaponScore) {
                equippedWeaponScore = loot.weaponScore;
            }
            lastWeaponLabel = loot.weaponLabel;
            chestTries++;
            chestLocator.markCompleted(chosen);
            body.setChestLid(chestBlock, true);
            body.setChestLid(chestBlock, false);
            body.broadcastEquipment();

            debug.log(name, "LOOT_RESULT", "尝试#=" + chestTries + " 原物品数=" + beforeItems
                    + " ChestGame库存=" + fromChestGame + " 兜底refill=" + fallbackRefill
                    + " 箱内容=[" + contentsBefore + "] 新拿件数=" + loot.taken
                    + " 明细=" + loot.details + " 当前手持=" + ItemUtils.itemBrief(inv.getItemInHand())
                    + " 当前护甲=" + armorBrief(inv) + " 拿完后箱余量=" + ItemUtils.countNonAir(chestInventory));

            plugin.getLogger().info("[Bot] " + name + " 已右键开箱(" + LocationUtils.blockKey(chosen)
                    + "，ChestGame=" + fromChestGame + "，原物品数=" + beforeItems + ")，拿取装备 "
                    + loot.taken + " 件；当前武器=" + lastWeaponLabel + "，护甲=" + armorPieces() + "/4。");

            if (hasWeapon() || chestTries >= MAX_CHEST_TRIES) {
                setState(BotState.COMBAT, "已拿武器=" + hasWeapon() + " 尝试箱=" + chestTries);
                if (hasWeapon()) {
                    plugin.getLogger().info("[Bot] " + name + " 已持 " + lastWeaponLabel + "，转入攻击真人流程。");
                }
            }
        } catch (Throwable throwable) {
            skippedChestKeys.add(LocationUtils.blockKey(chosen));
            debug.error(name, "CHEST_EXCEPTION", throwable);
            plugin.getLogger().warning("[Bot] " + name + " 开箱流程异常，已跳过该箱: " + throwable);
        }
    }

    private String inventoryBrief() {
        PlayerInventory inv = bukkitPlayer.getInventory();
        StringBuilder sb = new StringBuilder("手持:").append(ItemUtils.itemBrief(inv.getItemInHand()));
        for (int i = 0; i < 9; i++) {
            ItemStack item = inv.getItem(i);
            if (item != null && item.getType() != Material.AIR) {
                sb.append(" [").append(i).append("]").append(ItemUtils.itemBrief(item));
            }
        }
        return sb.toString();
    }

    private static String armorBrief(PlayerInventory inv) {
        return "头=" + ItemUtils.itemBrief(inv.getHelmet())
                + " 胸=" + ItemUtils.itemBrief(inv.getChestplate())
                + " 腿=" + ItemUtils.itemBrief(inv.getLeggings())
                + " 脚=" + ItemUtils.itemBrief(inv.getBoots());
    }

    private int armorPieces() {
        return ItemUtils.armorPiecesCount(bukkitPlayer.getInventory());
    }

    private boolean hasWeapon() {
        return ItemUtils.hasWeapon(bukkitPlayer.getInventory());
    }

    // ------------------------------------------------------------------
    // Combat flow with target/damage logging
    // ------------------------------------------------------------------

    private void tickCombat(long nowTick) {
        Player target = findHumanTarget(nowTick);
        String targetKey = target == null ? "<none>" : target.getName();
        if (!targetKey.equals(lastLoggedTargetName)) {
            if (target != null) {
                debug.log(name, "TARGET_SET", "锁定真人 " + target.getName()
                        + " 位置=" + formatLoc(target.getLocation())
                        + " 脚底距离=" + String.format("%.2f",
                                Math.sqrt(getLocation().distanceSquared(target.getLocation())))
                        + " gameMode=" + target.getGameMode());
            } else {
                logWhyNoTarget(nowTick, false);
            }
            lastLoggedTargetName = targetKey;
        }
        lastTargetSnapshot = target;

        if (target == null) {
            logWhyNoTarget(nowTick, true);
            body.setSprinting(false);
            body.setBaseAttackDamage(1.0D);
            stepPhysics(0.0D, 0.0D);
            return;
        }

        ItemStack held = body.getHeldItem();
        if (held == null || !ItemUtils.isWeapon(held.getType())) {
            debug.log(name, "WEAPON_RESELECT", "手持非武器 " + ItemUtils.itemBrief(held) + "，尝试重新选武器");
            equipBestWeaponToHand();
            held = body.getHeldItem();
        }
        Material heldType = held != null ? held.getType() : Material.AIR;
        body.setBaseAttackDamage(ItemUtils.vanillaWeaponDamage(heldType));

        Location self = getLocation();
        Location targetLoc = target.getLocation();
        double dx = targetLoc.getX() - self.getX();
        double dz = targetLoc.getZ() - self.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        facePoint(targetLoc.clone().add(0.0D, 1.35D, 0.0D));

        Location eye = self.clone().add(0.0D, 1.62D, 0.0D);
        Location targetCenter = targetLoc.clone().add(0.0D, 1.05D, 0.0D);
        double distEye = eye.distance(targetCenter);
        boolean los = body.hasLineOfSight(target) || bukkitPlayer.hasLineOfSight(target);

        if (nowTick >= nextAttackTick) {
            if (distEye <= ATTACK_REACH && los) {
                double healthBefore = target.getHealth();
                boolean ok = actions.attack(body, target, ATTACK_REACH + 0.1D);
                double healthAfter = target.getHealth();
                if (ok) {
                    body.swingArm();
                    attackCount++;
                    nextAttackTick = nowTick + ATTACK_INTERVAL_TICKS;
                    debug.log(name, "ATTACK_OK", "第" + attackCount + "次挥击 " + ItemUtils.label(heldType)
                            + " -> " + target.getName() + " 距离=" + String.format("%.2f", distEye)
                            + " 血量变化=" + String.format("%.1f->%.1f", healthBefore, healthAfter)
                            + " 攻击者无敌/生命=" + String.format("%.1f", getHealth()));
                    if (attackCount == 1) {
                        plugin.getLogger().info("[Bot] " + name + " 已用 " + lastWeaponLabel
                                + " 攻击真人 " + target.getName() + "（距离 "
                                + String.format("%.2f", distEye) + " 格）。");
                    }
                } else {
                    debug.log(name, "ATTACK_FAIL", "actions.attack返回false 距离=" + String.format("%.2f", distEye)
                            + " LOS=" + los);
                    nextAttackTick = nowTick + 4L;
                }
            } else if (horizontal < 8.0D) {
                // Close but cannot swing: log throttled so we know the exact gate.
                if (nowTick - lastChaseBlockedLogTick >= 40L) {
                    lastChaseBlockedLogTick = nowTick;
                    debug.log(name, "ATTACK_BLOCKED", "未满足出手条件 眼到胸口距离="
                            + String.format("%.2f", distEye) + " 上限=" + ATTACK_REACH
                            + " LOS=" + los + " 高差=" + String.format("%.2f", self.getY() - targetLoc.getY())
                            + " 冷却剩余=" + (nextAttackTick - nowTick));
                }
            }
        }

        double moveX = 0.0D;
        double moveZ = 0.0D;
        if (horizontal > 1.85D && knockTicks <= 0) {
            double dirX = dx / horizontal;
            double dirZ = dz / horizontal;
            boolean groundAhead = BlockUtils.hasGroundAhead(self, dirX, dirZ);
            if (groundAhead) {
                double speed = 0.23D;
                moveX = dirX * speed;
                moveZ = dirZ * speed;
                int footX = (int) Math.floor(self.getX() + dirX * 0.4D);
                int footY = (int) Math.floor(self.getY());
                int footZ = (int) Math.floor(self.getZ() + dirZ * 0.4D);
                World world = self.getWorld();
                if (body.isOnGround() && world.getBlockAt(footX, footY, footZ).getType().isSolid()
                        && !world.getBlockAt(footX, footY + 1, footZ).getType().isSolid()) {
                    verticalVelocity = 0.42D;
                    debug.log(name, "JUMP", "跨越前方1格障碍 footBlock="
                            + world.getBlockAt(footX, footY, footZ).getType());
                }
            } else if (nowTick - lastChaseBlockedLogTick >= 40L) {
                lastChaseBlockedLogTick = nowTick;
                debug.log(name, "CHASE_EDGE_STOP", "前方无地面停止追击以防跳虚空 target="
                        + target.getName() + " 水平距离=" + String.format("%.2f", horizontal)
                        + " 自身位置=" + formatLoc(self) + " 目标位置=" + formatLoc(targetLoc));
            }
        }
        stepPhysics(moveX, moveZ);
    }

    private void logWhyNoTarget(long nowTick, boolean throttled) {
        if (throttled && nowTick - lastNoTargetLogTick < 60L) {
            return;
        }
        lastNoTargetLogTick = nowTick;
        int total = 0;
        int managed = 0;
        int notSurvival = 0;
        int notMember = 0;
        int tooFar = 0;
        Location self = getLocation();
        for (Player player : self.getWorld().getPlayers()) {
            total++;
            if (player == null || player.getName().equals(name) || manager.isManagedBot(player)) {
                managed++;
                continue;
            }
            if (player.isDead() || player.getGameMode() != GameMode.SURVIVAL) {
                notSurvival++;
                continue;
            }
            if (hook != null && arena != null && !hook.isMember(arena, player)) {
                notMember++;
                continue;
            }
            if (self.distanceSquared(player.getLocation()) > HUMAN_SEARCH_RANGE_SQ) {
                tooFar++;
            }
        }
        debug.log(name, "TARGET_NONE", "同世界玩家总数=" + total + " 排除(自身/假人)=" + managed
                + " 排除(死亡/非生存)=" + notSurvival + " 排除(非本局成员)=" + notMember
                + " 超出64格=" + tooFar + " 自身位置=" + formatLoc(self)
                + " arenaState=" + arenaState + " gameAge标记gameStarted=" + gameStarted);
    }

    private void equipBestWeaponToHand() {
        PlayerInventory inv = bukkitPlayer.getInventory();
        Material bestType = ItemUtils.bestInventoryWeaponType(inv);
        if (bestType == null) {
            lastWeaponLabel = "无";
            return;
        }
        for (int i = 0; i < 36; i++) {
            ItemStack item = inv.getItem(i);
            if (item != null && item.getType() == bestType) {
                ItemStack best = item.clone();
                ItemStack old = inv.getItem(0);
                inv.setItem(0, best);
                inv.setItem(i, old);
                inv.setHeldItemSlot(0);
                lastWeaponLabel = ItemUtils.label(bestType);
                body.broadcastEquipment();
                debug.log(name, "WEAPON_EQUIP", "从背包槽#" + i + " 换到主手0号槽: " + ItemUtils.itemBrief(best));
                return;
            }
        }
    }

    private Player findHumanTarget(long nowTick) {
        Location self = getLocation();
        World world = self.getWorld();
        Player best = null;
        double bestDistSq = HUMAN_SEARCH_RANGE_SQ;
        for (Player player : world.getPlayers()) {
            if (player == null || player.getName().equals(name) || manager.isManagedBot(player)
                    || player.isDead() || player.getGameMode() != GameMode.SURVIVAL) {
                continue;
            }
            if (hook != null && arena != null && !hook.isMember(arena, player)) {
                continue;
            }
            double dSq = self.distanceSquared(player.getLocation());
            if (dSq <= bestDistSq) {
                bestDistSq = dSq;
                best = player;
            }
        }
        if (isValidHuman(revengeTarget) && nowTick <= revengeUntilTick
                && self.distanceSquared(revengeTarget.getLocation()) <= 48.0D * 48.0D) {
            return revengeTarget;
        }
        return best;
    }

    private boolean isValidHuman(Player player) {
        if (player == null || player.isDead() || manager.isManagedBot(player)
                || player.getGameMode() != GameMode.SURVIVAL
                || player.getWorld() == null || !player.getWorld().equals(getLocation().getWorld())) {
            return false;
        }
        return hook == null || arena == null || hook.isMember(arena, player);
    }

    private void stepPhysics(double moveX, double moveZ) {
        double dx = moveX;
        double dz = moveZ;
        if (knockTicks > 0) {
            dx = knockX;
            dz = knockZ;
            knockX *= 0.88D;
            knockZ *= 0.88D;
            knockTicks--;
        }
        if (body.isOnGround() && verticalVelocity < 0.0D) {
            verticalVelocity = -0.08D;
        } else {
            verticalVelocity = Math.max(-3.5D, (verticalVelocity - 0.08D) * 0.98D);
        }
        Location before = getLocation();
        boolean moved = actions.tryMove(body, dx, verticalVelocity, dz, 0.5D);
        Location after = getLocation();
        if (after.getY() < 0.0D) {
            debug.log(name, "VOID_FALL", "Y低于0触发虚空伤害，位置=" + formatLoc(after));
            body.damageFromVoid();
        }
        if (nowTickHeartbeatCheck() && (dx != 0.0D || dz != 0.0D)
                && before.distanceSquared(after) < 0.0004D) {
            debug.log(name, "MOVE_BLOCKED", "本tick移动量接近0 dx=" + String.format("%.3f", dx)
                    + " dz=" + String.format("%.3f", dz) + " movedOk=" + moved
                    + " 位置=" + formatLoc(after) + " onGround=" + body.isOnGround());
        }
    }

    private boolean nowTickHeartbeatCheck() {
        return ticks % 20L == 0L;
    }

    private void logHeartbeat(long nowTick) {
        String targetInfo = lastTargetSnapshot != null
                ? lastTargetSnapshot.getName() + "@"
                    + String.format("%.1f", Math.sqrt(getLocation().distanceSquared(lastTargetSnapshot.getLocation())))
                : "无";
        debug.log(name, "HEARTBEAT", "状态=" + state + " 位置=" + formatLoc(getLocation())
                + " onGround=" + body.isOnGround() + " yaw/pitch="
                + String.format("%.1f/%.1f", body.getYaw(), body.getPitch())
                + " 生命=" + String.format("%.1f", getHealth())
                + " 手持=" + ItemUtils.itemBrief(body.getHeldItem())
                + " 武器=" + lastWeaponLabel + " 护甲件数=" + armorPieces()
                + " 搜箱尝试=" + chestTries + " 挥击成功=" + attackCount
                + " 当前目标=" + targetInfo);
    }

    private void facePoint(Location point) {
        Location self = getLocation();
        double dx = point.getX() - self.getX();
        double dz = point.getZ() - self.getZ();
        double dy = point.getY() - (self.getY() + 1.62D);
        float yaw = LocationUtils.yawTowards(dx, dz);
        double horiz = Math.sqrt(dx * dx + dz * dz);
        float pitch = (float) Math.max(-75.0D, Math.min(75.0D,
                -Math.toDegrees(Math.atan2(dy, Math.max(0.001D, horiz)))));
        body.setRotation(yaw, pitch);
    }

    private static String formatLoc(Location loc) {
        if (loc == null) return "null";
        String world = loc.getWorld() == null ? "?" : loc.getWorld().getName();
        return world + "(" + String.format("%.2f,%.2f,%.2f", loc.getX(), loc.getY(), loc.getZ()) + ")";
    }

    // ------------------------------------------------------------------
    // Callbacks and getters used by BotManager / commands
    // ------------------------------------------------------------------

    public void noteAttacker(Player attacker) {
        if (attacker != null && !manager.isManagedBot(attacker)) {
            revengeTarget = attacker;
            revengeUntilTick = ticks + 200L;
            debug.log(name, "PROVOKED", "受到真人 " + attacker.getName() + " 攻击，记录反击目标");
            if (state == BotState.COMBAT) nextAttackTick = Math.min(nextAttackTick, ticks + 3L);
        }
    }

    public void applyKnockback(double dirX, double dirY, double dirZ) {
        knockX = dirX;
        knockZ = dirZ;
        verticalVelocity = Math.max(verticalVelocity, dirY);
        knockTicks = 6;
    }

    public void sendSpawnDataTo(Player viewer) {
        if (!removed && viewer != null) body.sendSpawnDataTo(viewer);
    }

    public Location getLocation() { return body.getLocation(); }
    public String getName() { return name; }
    public Player getCraftPlayer() { return bukkitPlayer; }
    public BotState getState() { return state; }
    public String getStateName() { return state.getDisplayName(); }
    public float getHealth() { return body.getHealth(); }
    public Location getSpawnLocation() { return spawnLocation.clone(); }
    public boolean isAlive() { return !removed && !body.isEntityDead() && body.getHealth() > 0.0F; }
    public boolean isRemoved() { return removed; }
    public boolean isArenaBot() { return arena != null; }
    public Object getArena() { return arena; }
    public String getArenaName() { return arenaName; }
    public String getArenaState() { return arenaState; }
    public int getBridgeBlocks() { return ItemUtils.countBridgeBlocks(bukkitPlayer.getInventory()); }
    boolean isEarlyAttacker() { return false; }

    public void markDeathCleanupPending() { deathCleanupPending = true; }
    public boolean isDeathCleanupPending() { return deathCleanupPending; }

    public void despawn() {
        if (removed) return;
        removed = true;
        debug.log(name, "DESPAWN", "移除假人实体，最后位置=" + formatLoc(getLocation()));
        body.setSneaking(false);
        body.setSprinting(false);
        body.setBaseAttackDamage(1.0D);
        body.removeFromWorld();
    }

    public String getStatusLine() {
        Location loc = getLocation();
        StringBuilder line = new StringBuilder();
        line.append(ChatColor.GRAY).append(name).append(ChatColor.WHITE)
                .append(" | 状态: ").append(ChatColor.YELLOW).append(state.getDisplayName())
                .append(ChatColor.WHITE).append(" | 生命: ").append(ChatColor.RED).append(Math.round(getHealth()))
                .append(ChatColor.WHITE).append(" | 武器: ").append(ChatColor.AQUA).append(lastWeaponLabel)
                .append(ChatColor.WHITE).append(" | 护甲: ").append(armorPieces()).append("/4")
                .append(ChatColor.WHITE).append(" | 挥击: ").append(attackCount)
                .append(" | 位置: ").append(loc.getBlockX()).append(",")
                .append(loc.getBlockY()).append(",").append(loc.getBlockZ());
        return line.toString();
    }
}
