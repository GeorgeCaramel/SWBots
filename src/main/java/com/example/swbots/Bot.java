package com.example.swbots;

import com.example.swbots.ai.BotState;
import com.example.swbots.nms.BotBody;
import com.utils.ItemUtils;
import com.utils.LocationUtils;
import com.utils.BlockUtils;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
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
 * SkyWarsBots 1.4.0 training-target loop:
 *   1. LOOT_ISLAND / SEARCH_CHEST: walk (local grid A*) to nearest unlooted home
 *      island chest, take weapon + armor + bridge blocks. Repeat nearest chests
 *      until enough bridge blocks, then bridge to mid island.
 *   2. BRIDGE_TO_MID: SimpleBridge toward resolved mid-island surface point,
 *      walking over existing ground/bridges where present.
 *   3. COMBAT: chase and melee real humans using walkable paths (partial paths
 *      still move the bot to the closest reachable ground instead of freezing).
 */
public final class Bot {

    private static final int MIN_BRIDGE_BLOCKS = 6;
    private static final int TARGET_CARRY_BLOCKS = 128;
    private static final double HUMAN_SEARCH_RANGE_SQ = 64.0D * 64.0D;
    private static final double ATTACK_REACH = 3.0D;
    private static final int ATTACK_INTERVAL_TICKS = 11;

    private final SkyWarsBots plugin;
    private final BotManager manager;
    private final BotBody body;
    private final Player bukkitPlayer;
    private final String name;
    private final VanillaActionService actions;
    private final BotDebugLogger debug;
    private Config aiConfig;

    private Location spawnLocation;
    private Location midGoal;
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

    // Home loot / path walking state
    private int chestTries;
    private long nextLootTick;
    private long targetSetTick;
    private Location targetChest;
    private Location targetStandSpot;
    private final Set<String> visitedChestKeys = new HashSet<String>();
    private final Set<String> skippedChestKeys = new HashSet<String>();
    private int equippedWeaponScore = -1;
    private String lastWeaponLabel = "无";

    private List<Location> walkPath;
    private int walkIndex;
    private long lastPathComputeTick = -1000L;
    private double lastWalkPathY;
    private Location lastProgressLoc;
    private long lastProgressTick;
    private int chestOpenAttempts;
    private long repositionUntilTick;
    private double repositionDirX, repositionDirZ;
    private int stuckCount;

    // Bridge to mid state
    private SimpleBridge simpleBridge;

    // Combat state
    private Player revengeTarget;
    private long revengeUntilTick;
    private long nextAttackTick;
    private int attackCount;
    private String lastLoggedTargetName = "";
    private Player lastTargetSnapshot;
    private long lastChaseLogTick = -1000L;
    private List<Location> combatPath;
    private int combatPathIndex;
    private long nextCombatPathTick;
    private Location lastCombatPathGoal;

    // Physics state
    private double verticalVelocity = -0.08D;
    private double knockX;
    private double knockZ;
    private boolean deathCleanupPending;

    // Autonomy / personality / pickup / detour state
    private final java.util.Random random = new java.util.Random();
    private final double aggression;
    private final double lootGreed;
    private long lastPickupScanTick;
    private final Set<java.util.UUID> ignoredGroundItems = new HashSet<java.util.UUID>();
    private long lastJumpTick;
    private long detourUntilTick;
    private double detourDirX, detourDirZ;
    private long lastProgressProbeTick;
    private Location lastProgressProbePos;
    private boolean wasIntendingMove;
    private String cachedTargetName;
    private long targetDecisionTick;

    // Behavior mood: 0 = infight bots, 1 = hunt humans, 2 = goofy (free wander / idle)
    private static final int MOOD_INFIGHT = 0, MOOD_HUMAN = 1, MOOD_GOOFY = 2;
    private int mood = MOOD_HUMAN;
    private long moodUntilTick;
    private long nextGoofyWanderTick;
    private double goofyDirX, goofyDirZ;
    private long lastGoofyLogTick;

    // Vanilla eating (1.8 food & golden apple take 32 ticks) and ranged snowballs/eggs
    private long eatingUntilTick;
    private int eatingSlot = -1;
    private Material eatingMaterial;
    private long nextEatAllowedTick;
    private long nextThrowTick;

    // Bridge destination / new island looting / edge-stare bridging state
    private Location lootAnchor;
    private boolean lootingIslandAway;
    private Location activeBridgeGoal;
    private boolean bridgeForCombat;
    private int edgeStareTicks;
    private int stareThreshold = 15;
    private long dropChaseUntilTick;
    private long dropChaseStartTick;
    private long lastMoveCancelLog = -100L;
    private long lastKbLogTick = -100L;
    private double chaseBestDist = Double.MAX_VALUE;
    private long lastChaseImproveTick;
    private long lastChaseCheckTick;
    private final java.util.Map<String, Long> tempIgnoredTargets = new java.util.HashMap<String, Long>();
    private int overlapTicks;
    private long lastDetourFlipTick = -100L;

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
        this.aggression = 0.35D + random.nextDouble() * 0.65D;
        this.lootGreed = 0.5D + random.nextDouble() * 0.8D;
        this.aiConfig = manager.settings().ai;
        this.body.getPlayer().setHealth(20.0F);
        debug.log(name, "SPAWN", "创建假人于 " + fmt(spawnLocation));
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
                + " 出生点=" + fmt(assignedSpawn) + " 中岛中心估算=" + fmt(arenaCenter));
        if (this.gameStarted) {
            startRound(manager.getSchedulerTick());
        }
    }

    public void tick() { tickFrame(manager.getSchedulerTick() + 1L, true); }

    public void tickFrame(long nowTick, boolean allowDecision) {
        if (removed || deathCleanupPending) return;
        debug.setTick(nowTick);
        if (!isAlive()) {
            setState(BotState.DEAD_RESPAWN, "生命归零或实体dead");
            manager.onBotDeath(this);
            return;
        }
        ticks = nowTick;

        if (arena != null) {
            if (nowTick % 5L == 0L) {
                String prev = arenaState;
                arenaState = hook.state(arena);
                if (!java.util.Objects.equals(prev, arenaState)) {
                    debug.log(name, "ARENA_STATE", prev + " -> " + arenaState
                            + " member=" + hook.isMember(arena, bukkitPlayer)
                            + " gm=" + bukkitPlayer.getGameMode() + " pos=" + fmt(getLocation()));
                }
            }
            if (!"INGAME".equals(arenaState)) {
                holdDuringWaiting();
                return;
            }
            if (!gameStarted) startRound(nowTick);
            if (nowTick % 20L == 0L && (!hook.isMember(arena, bukkitPlayer)
                    || bukkitPlayer.getGameMode() == GameMode.SPECTATOR)) {
                setState(BotState.DEAD_RESPAWN, "不再是成员或转为观察者");
                manager.onBotLeftArena(this);
                return;
            }
        } else if (!gameStarted) {
            startRound(nowTick);
        }

        if (mood != MOOD_GOOFY && state != BotState.COMBAT && state != BotState.BRIDGE_TO_MID && eatingUntilTick <= nowTick
                && isValidCombatTarget(revengeTarget) && nowTick <= revengeUntilTick
                && revengeTarget.getWorld() != null
                && revengeTarget.getWorld().equals(getLocation().getWorld())
                && getLocation().distanceSquared(revengeTarget.getLocation()) <= 14.0D * 14.0D) {
            actions.setSneaking(body, false);
            body.setSneaking(false);
            cachedTargetName = null;
            targetDecisionTick = 0L;
            setState(BotState.COMBAT, "遭到 " + revengeTarget.getName() + " 攻击，转火反击");
        }

        // Re-roll behavior mood every 60s regardless of current state (so goofy bots don't stay goofy forever).
        updateMood(nowTick);

        if (nowTick % 20L == 0L) logHeartbeat();
        if (nowTick - lastPickupScanTick >= 5L) {
            lastPickupScanTick = nowTick;
            try {
                pickupNearbyItems(nowTick);
            } catch (Throwable pickupError) {
                debug.error(name, "PICKUP_ERROR", pickupError);
            }
        }

        try {
            switch (state) {
                case LOOT_ISLAND:
                case SEARCH_CHEST:
                case IDLE:
                    tickHomeLoot(nowTick);
                    break;
                case BRIDGE_TO_MID:
                    tickBridgeToMid(nowTick);
                    break;
                case COMBAT:
                    tickCombat(nowTick);
                    break;
                default:
                    stepPhysics(0.0D, 0.0D);
                    break;
            }
        } catch (Throwable throwable) {
            // Never let an AI/planner error freeze physics mid-air.
            debug.error(name, "AI_STEP_ERROR", throwable);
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
            gameStarted = false;
            debug.log(name, "ROUND_RESET", "回到 WAITTING，重置开局标记");
        }
        if ("WAITTING".equals(arenaState) && nowTickModulo(ticks) == 0L) {
            manager.onArenaWaiting(arenaName);
        }
        body.setSprinting(false);
        body.clearServerVelocity();
        actions.setSneaking(body, false);
        setState(BotState.IDLE, "等待/开局前保持");
    }

    private static long nowTickModulo(long v) { return v % 20L; }

    private void startRound(long nowTick) {
        gameStarted = true;
        bukkitPlayer.setGameMode(GameMode.SURVIVAL); // restores abilities.mayBuild too
        body.ensureMayBuild();
        if (bukkitPlayer.getFoodLevel() < 18) bukkitPlayer.setFoodLevel(20);

        Location assigned = null;
        if (arena != null && hook != null) {
            assigned = hook.getAssignedSpawn(arena, bukkitPlayer);
        }
        Location locBefore = getLocation();
        Location chestAnchor = assigned != null && assigned.getWorld() != null ? assigned : locBefore;
        chestLocator = manager.getChestLocator(arenaName, arenaCenter != null ? arenaCenter : chestAnchor, chestAnchor);
        chestLocator.forceRefresh(nowTick, 0L);

        // Chest block sits on island floor -> chest block Y equals standing feet Y beside it.
        int homeFeetY = (int) Math.floor(chestAnchor.getY());
        double sumChestY = 0.0D;
        int chestNearCount = 0;
        for (Location cl : chestLocator.allChestLocations()) {
            double dx = cl.getX() - chestAnchor.getX(), dz = cl.getZ() - chestAnchor.getZ();
            if (dx * dx + dz * dz <= 25.0D * 25.0D) { sumChestY += cl.getY(); chestNearCount++; }
        }
        if (chestNearCount > 0) homeFeetY = (int) Math.round(sumChestY / chestNearCount);

        // Never keep Bot standing on a high glass cage roof; land on verified island floor.
        if (chestAnchor.getWorld() != null) {
            Location groundSpawn = findStandNearHeight(chestAnchor, homeFeetY, 6, 5);
            if (groundSpawn != null) {
                spawnLocation = groundSpawn.clone();
                body.teleportTo(groundSpawn);
            } else {
                spawnLocation = chestAnchor.clone();
            }
        }
        Location loc = getLocation();
        if (loc.getWorld() != null) spawnLocation = loc.clone();

        Location approxMid = arenaCenter != null && arenaCenter.getWorld() != null
                ? arenaCenter : loc;
        Location approxCenter = new Location(loc.getWorld(), approxMid.getX(), loc.getY(), approxMid.getZ());
        Location resolvedMid = findStandNearHeight(approxCenter, homeFeetY, 10, 8);
        midGoal = resolvedMid != null ? resolvedMid : LocalNavigator.findSurfaceNear(approxCenter, 10, 20);
        debug.log(name, "MAP_UNDERSTAND", "出生岛中心参考=" + fmt(spawnLocation)
                + " 估算中岛中心=" + fmt(approxCenter) + " 解析中岛地面点=" + fmt(midGoal));

        chestTries = 0;
        nextLootTick = nowTick + 2L;
        equippedWeaponScore = ItemUtils.bestInventoryWeaponScore(bukkitPlayer.getInventory());
        lastWeaponLabel = ItemUtils.label(ItemUtils.bestInventoryWeaponType(bukkitPlayer.getInventory()));
        visitedChestKeys.clear();
        skippedChestKeys.clear();
        targetChest = null;
        targetStandSpot = null;
        walkPath = null;
        combatPath = null;
        simpleBridge = null;
        attackCount = 0;
        verticalVelocity = -0.08D;
        lastProgressLoc = loc.clone();
        lastProgressTick = nowTick;
        stuckCount = 0;
        moodUntilTick = 0L;
        eatingUntilTick = 0L;
        lootAnchor = spawnLocation.clone();
        lootingIslandAway = false;
        activeBridgeGoal = null;
        bridgeForCombat = false;
        edgeStareTicks = 0;
        stareThreshold = 15 + random.nextInt(15);
        chaseBestDist = Double.MAX_VALUE;
        lastChaseImproveTick = nowTick;
        lastChaseCheckTick = nowTick;
        tempIgnoredTargets.clear();
        setState(BotState.LOOT_ISLAND, "开局搜本岛箱子拿装备与桥块");
        manager.onArenaGameStarted(this);
        plugin.getLogger().info("[Bot] " + name + " 练习靶子开局，先搜本岛箱子拿方块再搭路去中岛。中岛参考="
                + midGoal.getBlockX() + "," + midGoal.getBlockY() + "," + midGoal.getBlockZ() + "。");
    }

    /** Finds a verified 2-block-clear standing spot closest to (center XZ, targetFeetY). */
    private Location findStandNearHeight(Location center, int targetFeetY, int radius, int yRadius) {
        org.bukkit.World world = center.getWorld();
        if (world == null) return null;
        int cx = center.getBlockX(), cz = center.getBlockZ();
        Location best = null;
        double bestScore = Double.MAX_VALUE;
        for (int dy = -yRadius; dy <= yRadius; dy++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    int x = cx + dx, z = cz + dz, y = targetFeetY + dy;
                    if (!BlockUtils.isSafeStandSpot(world, x + 0.5D, y, z + 0.5D)) continue;
                    double score = Math.hypot(dx, dz) + Math.abs(dy) * 2.5D;
                    if (score < bestScore) {
                        bestScore = score;
                        best = new Location(world, x + 0.5D, y, z + 0.5D);
                    }
                }
            }
        }
        return best;
    }

    // ------------------------------------------------------------------
    // Phase 1: home-island nearest chests, route planning, loot blocks
    // ------------------------------------------------------------------

    private void tickHomeLoot(long nowTick) {
        int bridgeBlocks = bridgeBlockCount();
        if (lootingIslandAway && chestTries >= 4) {
            setState(BotState.COMBAT, "目标岛装备已补充(已开" + chestTries + "箱)，开始作战");
            return;
        }
        // Short sideways reposition between chest re-open attempts.
        if (nowTick < repositionUntilTick) {
            facePoint(targetChest != null ? targetChest.getBlock().getLocation().add(0.5D, 0.4D, 0.5D) : getLocation().add(0, 1, 0));
            stepPhysics(repositionDirX * 0.22D, repositionDirZ * 0.22D);
            return;
        }
        if (nowTick < nextLootTick) {
            stepPhysics(0.0D, 0.0D);
            return;
        }

        if (targetChest == null || visitedChestKeys.contains(LocationUtils.blockKey(targetChest))
                || chestLocator.isCompleted(targetChest)
                || (chestOpenAttempts == 0 && hook != null && arena != null && hook.hasChestGame(arena, targetChest))
                || !BlockUtils.isChest(targetChest.getBlock()) || targetStandSpot == null) {
            if (targetChest != null && chestOpenAttempts == 0 && hook != null && arena != null
                    && hook.hasChestGame(arena, targetChest)) {
                debug.log(name, "CHEST_ALREADY_OPENED", "路上目标箱已被开启过(跳过不重复右键) "
                        + LocationUtils.blockKey(targetChest) + " isOpened="
                        + hook.isChestGameOpened(arena, targetChest));
                skippedChestKeys.add(LocationUtils.blockKey(targetChest));
                targetChest = null;
                targetStandSpot = null;
                walkPath = null;
            }
            if (!pickNextHomeChest(nowTick)) {
                if (lootingIslandAway) {
                    lootingIslandAway = false;
                    setState(BotState.COMBAT, "该岛未开箱子已搜完，转入战斗");
                } else if (bridgeBlocks >= 2) {
                    enterBridgeToMid(nowTick, "本岛箱子已搜完，用剩余桥块(" + bridgeBlocks + ")尝试去中岛");
                } else {
                    debug.log(name, "LOOT_EXHAUSTED_NO_BLOCKS", "无更多可选箱且桥块不足(" + bridgeBlocks + ")，转入作战");
                    setState(BotState.COMBAT, "无方块可拿，开始追击真人");
                }
                return;
            }
        }

        Location self = getLocation();
        Block chestBlock = targetChest.getBlock();
        Location chestCenter = chestBlock.getLocation().add(0.5D, 0.5D, 0.5D);
        Location eye = self.clone().add(0.0D, 1.62D, 0.0D);
        boolean withinReach = eye.distanceSquared(chestCenter) <= 3.3D * 3.3D
                && Math.abs(self.getY() - chestBlock.getY()) <= 2.2D;
        if (withinReach) {
            body.clearServerVelocity();
            openAndLoot(chestBlock, nowTick);
            return;
        }

        // Moving to a chest is capped at 10 seconds (200 ticks).
        if (nowTick - targetSetTick > 200L) {
            skippedChestKeys.add(LocationUtils.blockKey(targetChest));
            debug.log(name, "CHEST_MOVE_TIMEOUT", "走向目标箱超过10秒仍未到达(移动时间上限10秒)，换下一个箱子 箱="
                    + LocationUtils.blockKey(targetChest) + " 位置=" + fmt(self));
            targetChest = null;
            targetStandSpot = null;
            walkPath = null;
            chestOpenAttempts = 0;
            nextLootTick = nowTick + 2L;
            return;
        }
        setState(BotState.SEARCH_CHEST, "沿规划路线前往箱子 " + LocationUtils.blockKey(targetChest));
        if (walkPath == null || nowTick - lastPathComputeTick >= 50L
                || Math.abs(self.getY() - lastWalkPathY) > 1.5D) {
            LocalNavigator.PathResult pr = LocalNavigator.findPath(self, targetStandSpot, 22, 1200);
            walkPath = pr.nodes;
            lastWalkPathY = self.getY();
            walkIndex = 0;
            lastPathComputeTick = nowTick;
            debug.log(name, "WALK_PATH", "目标箱=" + LocationUtils.blockKey(targetChest)
                    + " 站位=" + fmt(targetStandSpot) + " 路径节点=" + walkPath.size()
                    + " 完整到达=" + pr.reachedGoal + " 终点=" + fmt(pr.resolvedGoal)
                    + " 当前位置=" + fmt(self) + " 背包桥块=" + bridgeBlockCount());
        }

        int currentIndex = advanceIndex(walkPath, walkIndex, 0.24D);
        double[] move = nextPathStep(walkPath, currentIndex, 0.21D);
        walkIndex = currentIndex;
        double hToSpot = Math.hypot(targetStandSpot.getX() - self.getX(), targetStandSpot.getZ() - self.getZ());
        if (hToSpot < 4.0D && hToSpot > 0.05D && Math.abs(self.getY() - targetStandSpot.getY()) <= 2.0D) {
            double sx = (targetStandSpot.getX() - self.getX()) / hToSpot;
            double sz = (targetStandSpot.getZ() - self.getZ()) / hToSpot;
            if (BlockUtils.hasGroundAhead(self, sx, sz)) {
                move = new double[]{sx * 0.21D, sz * 0.21D};
            }
        }

        if (nowTick - lastProgressTick >= 40L) {
            double moved = lastProgressLoc == null ? 99.0D : Math.sqrt(self.distanceSquared(lastProgressLoc));
            if (moved < 0.35D) {
                stuckCount++;
                walkPath = null;
                debug.log(name, "WALK_STUCK", "40tick位移仅 " + String.format("%.2f", moved)
                        + " 卡住次数=" + stuckCount + " 位置=" + fmt(self) + " 站位=" + fmt(targetStandSpot));
                double vGap = Math.abs(self.getY() - targetChest.getY());
                int maxStuckForThisChest = vGap > 4.0D ? 1 : 3;
                if (stuckCount >= maxStuckForThisChest || nowTick - targetSetTick > 180L) {
                    // NEVER teleport to a chest. Skip this chest and CONTINUE trying
                    // other home chests (only pickNextHomeChest==false triggers bridging).
                    skippedChestKeys.add(LocationUtils.blockKey(targetChest));
                    debug.log(name, "CHEST_UNREACHABLE", "暂时放弃不可达箱子继续尝试其它本岛箱(不传送) "
                            + LocationUtils.blockKey(targetChest) + " 高差=" + String.format("%.1f", vGap)
                            + " 当前位置=" + fmt(self));
                    targetChest = null;
                    targetStandSpot = null;
                    walkPath = null;
                    nextLootTick = nowTick + 2L;
                    lastProgressLoc = getLocation();
                    lastProgressTick = nowTick;
                    stuckCount = 0;
                    return;
                }
            } else {
                stuckCount = 0;
            }
            lastProgressLoc = self.clone();
            lastProgressTick = nowTick;
        }
        double[] routed = applyDetour(nowTick, move, targetStandSpot);
        double[] safeRouted = guardEdgeMove(self, routed);
        stepPhysics(safeRouted[0], safeRouted[1]);
    }

    private boolean pickNextHomeChest(long nowTick) {
        if (chestLocator == null) return false;
        chestLocator.refresh(nowTick, 0L);
        List<Location> all = chestLocator.sortedAvailable(getLocation());
        Location best = findNearestChestFrom(all, true);
        if (best == null) {
            debug.log(name, "CHEST_PICK_NONE", "无未访问候选箱 all=" + all.size()
                    + " visited=" + visitedChestKeys.size() + " skipped=" + skippedChestKeys.size());
            return false;
        }
        Location spot = BlockUtils.findChestStandSpot(best.getBlock(), 3.6D);
        for (int attempt = 0; attempt < all.size() && spot == null; attempt++) {
            skippedChestKeys.add(LocationUtils.blockKey(best));
            debug.log(name, "CHEST_SPOT_FAIL", "跳过无站位箱子 " + LocationUtils.blockKey(best));
            best = findNearestChestFrom(all, true);
            if (best != null) spot = BlockUtils.findChestStandSpot(best.getBlock(), 3.6D);
        }
        if (best == null || spot == null) return false;

        targetChest = best;
        targetStandSpot = spot;
        chestOpenAttempts = 0;
        repositionUntilTick = 0L;
        walkPath = null;
        walkIndex = 0;
        targetSetTick = nowTick;
        nextLootTick = nowTick;
        lastProgressLoc = getLocation();
        lastProgressTick = nowTick;
        setState(BotState.SEARCH_CHEST, "定位最近箱子");
        debug.log(name, "CHEST_TARGET", "选定箱子=" + LocationUtils.blockKey(best)
                + " 站位=" + fmt(spot) + " 距我=" + String.format("%.1f",
                        Math.sqrt(getLocation().distanceSquared(best)))
                + " 距出生点水平=" + String.format("%.1f",
                        Math.sqrt(LocationUtils.horizontalDistanceSquared(best, spawnLocation)))
                + " 当前桥块=" + bridgeBlockCount() + " 已开箱数=" + chestTries);
        return true;
    }

    private Location findNearestChestFrom(List<Location> all, boolean homeOnly) {
        Location best = null;
        double bestDist = Double.MAX_VALUE;
        Location centerRef = lootAnchor != null ? lootAnchor : spawnLocation;
        for (Location candidate : all) {
            String key = LocationUtils.blockKey(candidate);
            if (visitedChestKeys.contains(key) || skippedChestKeys.contains(key)
                    || chestLocator.isCompleted(candidate)) continue;
            // ChestGame only enters arena.getArenaChests() on first right-click and
            // arenaChests.clear() runs per game reset -> reliable opened-before marker.
            if (hook != null && arena != null && hook.hasChestGame(arena, candidate)) {
                continue;
            }
            if (homeOnly) {
                double dx = candidate.getX() - centerRef.getX();
                double dz = candidate.getZ() - centerRef.getZ();
                if (dx * dx + dz * dz > 24.0D * 24.0D) continue;
            }
            // During initial home loot avoid mid chests; when looting a bridged
            // island (which may BE mid) allow its chests freely.
            if (!lootingIslandAway && midGoal != null) {
                double mdx = candidate.getX() - midGoal.getX();
                double mdz = candidate.getZ() - midGoal.getZ();
                if (mdx * mdx + mdz * mdz < 16.0D * 16.0D) continue;
            }
            double cdx = candidate.getX() - getLocation().getX();
            double cdz = candidate.getZ() - getLocation().getZ();
            double vGap = Math.abs(candidate.getY() - getLocation().getY());
            // Pit chests far below cost much more than same-level chests a few blocks away.
            double vPenalty = vGap > 2.5D ? (vGap - 2.5D) * (vGap - 2.5D) * 18.0D : 0.0D;
            double d = (cdx * cdx + cdz * cdz + vPenalty) * (0.9D + random.nextDouble() * 0.2D);
            if (d < bestDist) {
                bestDist = d;
                best = candidate;
            }
        }
        return best;
    }

    private void openAndLoot(Block chestBlock, long nowTick) {
        chestOpenAttempts++;
        nextLootTick = nowTick + 10L;
        facePoint(chestBlock.getLocation().add(0.5D, 0.4D, 0.5D));
        Location chosen = chestBlock.getLocation();
        if (chestLocator != null && chestLocator.isCompleted(chosen)) {
            targetChest = null;
            targetStandSpot = null;
            walkPath = null;
            return;
        }
        final boolean chestAlreadyExisted = hook != null && arena != null
                && hook.hasChestGame(arena, chosen);
        try {
            boolean rightClickOk = actions.fireChestRightClick(body, chestBlock);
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
            // Only create+refill when NO ChestGame exists at all (synthetic right-click
            // failed/was cancelled). NEVER re-refill an empty or already-opened chest.
            if (chestInventory == null && !chestAlreadyExisted
                    && hook != null && arena != null) {
                Inventory refilled = hook.refillChestDirectly(arena, chestBlock.getLocation());
                if (refilled != null) {
                    chestInventory = refilled;
                    fromChestGame = true;
                    fallbackRefill = true;
                }
            }
            if (chestInventory == null) {
                if (scheduleChestReopenRetry(chosen, nowTick, "库存为null")) {
                    return;
                }
                skippedChestKeys.add(LocationUtils.blockKey(chosen));
                debug.log(name, "CHEST_INV_FAIL", "重试5次后库存仍为null，跳过 " + LocationUtils.blockKey(chosen));
                targetChest = null;
                chestOpenAttempts = 0;
                return;
            }

            int beforeItems = ItemUtils.countNonAir(chestInventory);
            String contentsBefore = ItemUtils.summarizeContents(chestInventory, 8);
            PlayerInventory inv = bukkitPlayer.getInventory();
            int minUpgradeScore = Math.max(0, equippedWeaponScore);
            ItemUtils.LootResult gearLoot = ItemUtils.lootWeaponAndArmor(chestInventory, inv, minUpgradeScore);
            if (gearLoot.weaponScore > equippedWeaponScore) equippedWeaponScore = gearLoot.weaponScore;
            lastWeaponLabel = gearLoot.weaponLabel;
            int blocksTaken = ItemUtils.lootBridgeBlocks(chestInventory, inv, TARGET_CARRY_BLOCKS);
            String extrasTaken = ItemUtils.lootExtras(chestInventory, inv);
            int totalBridgeBlocks = ItemUtils.countBridgeBlocks(inv);

            // If no equipment was obtained, move slightly and retry opening (up to 5 times) before giving up on chest.
            if (gearLoot.taken <= 0 && chestOpenAttempts < 5) {
                body.setChestLid(chestBlock, true);
                scheduleChestReopenRetry(chosen, nowTick, "未获得装备(原物品=" + beforeItems
                        + " 右键通过=" + rightClickOk + " 桥块+" + blocksTaken + ")");
                return;
            }
            chestTries++;
            chestOpenAttempts = 0;
            visitedChestKeys.add(LocationUtils.blockKey(chosen));
            chestLocator.markCompleted(chosen);
            targetChest = null;
            targetStandSpot = null;
            walkPath = null;
            // Keep chest lid OPEN (matching HSkyWars GameListener.onClose -> open(true)),
            // so isOpened/open-lid stays a persistent "already looted" marker.
            body.setChestLid(chestBlock, true);
            if (hook != null && arena != null) {
                hook.keepChestGameOpen(arena, chosen);
            }
            body.broadcastEquipment();

            debug.log(name, "LOOT_RESULT", "第" + chestTries + "箱 原物品数=" + beforeItems
                    + " 拿后剩余物品=" + ItemUtils.countNonAir(chestInventory)
                    + " 已存在ChestGame=" + chestAlreadyExisted + " 箱盖保持开启=true"
                    + " ChestGame=" + fromChestGame + " 兜底refill=" + fallbackRefill
                    + " 右键通过=" + rightClickOk + " 箱内容=[" + contentsBefore + "]"
                    + " 装备拿取=" + gearLoot.taken + gearLoot.details + " 拿入桥块=" + blocksTaken + " 花活补给=[" + extrasTaken.trim() + "]"
                    + " 现桥块总数=" + totalBridgeBlocks + "(阈值" + MIN_BRIDGE_BLOCKS + ")"
                    + " 武器=" + lastWeaponLabel + " 护甲件=" + ItemUtils.armorPiecesCount(inv));
            plugin.getLogger().info("[Bot] " + name + " 开箱拿到装备" + gearLoot.taken + "件、桥块+" + blocksTaken
                    + "（背包桥块共" + totalBridgeBlocks + "）");

            // Home chest priority: keep looting remaining home chests first before deciding bridge-to-mid or combat.
        } catch (Throwable throwable) {
            skippedChestKeys.add(LocationUtils.blockKey(chosen));
            targetChest = null;
            debug.error(name, "CHEST_EXCEPTION", throwable);
        }
    }

    /** Moves a short sideways step beside the chest, then re-opens it (up to 5 attempts total). */
    private boolean scheduleChestReopenRetry(Location chosen, long nowTick, String reason) {
        if (chestOpenAttempts >= 5) return false;
        double cx = chosen.getX() + 0.5D - getLocation().getX();
        double cz = chosen.getZ() + 0.5D - getLocation().getZ();
        double len = Math.max(0.001D, Math.hypot(cx, cz));
        double side = (chestOpenAttempts % 2 == 0) ? 1.0D : -1.0D;
        repositionDirX = (-cz / len) * side;
        repositionDirZ = (cx / len) * side;
        repositionUntilTick = nowTick + 12L + random.nextInt(8);
        nextLootTick = repositionUntilTick + 1L;
        debug.log(name, "CHEST_RETRY_MOVE", "开箱未达预期(" + reason + ")，第 " + chestOpenAttempts
                + "/5 次后小幅移动位置再重开 位置=" + fmt(getLocation()));
        return true;
    }

    // ------------------------------------------------------------------
    // Phase 2: bridge to mid island
    // ------------------------------------------------------------------

    private Location chooseIslandBridgeGoal(long nowTick) {
        Location fallback = midGoal != null ? midGoal.clone() : getLocation();
        if (chestLocator == null) return fallback;
        chestLocator.refresh(nowTick, 0L);
        Location self = getLocation();
        List<Location> all = chestLocator.allChestLocations();
        List<Location> candidates = new java.util.ArrayList<Location>();
        for (Location loc : all) {
            if (loc == null || loc.getWorld() == null || !loc.getWorld().equals(self.getWorld())) continue;
            if (chestLocator.isCompleted(loc)) continue;
            if (hook != null && arena != null && hook.hasChestGame(arena, loc)) continue;
            double dx = loc.getX() - self.getX(), dz = loc.getZ() - self.getZ();
            double sd = loc.getX() - spawnLocation.getX(), sz = loc.getZ() - spawnLocation.getZ();
            if (dx * dx + dz * dz > 85.0D * 85.0D || sd * sd + sz * sz < 12.0D * 12.0D) continue;
            if (loc.getBlock() != null && BlockUtils.isChest(loc.getBlock())) candidates.add(loc);
        }
        Location bestCenter = null;
        int bestCount = 0;
        double bestScore = Double.NEGATIVE_INFINITY;
        for (Location seed : candidates) {
            int count = 0;
            double sx = 0.0D, sz = 0.0D;
            for (Location other : candidates) {
                double ox = other.getX() - seed.getX(), oz = other.getZ() - seed.getZ();
                if (ox * ox + oz * oz <= 16.0D * 16.0D) {
                    count++;
                    sx += other.getX();
                    sz += other.getZ();
                }
            }
            double cx = sx / count, cz = sz / count;
            double dist = Math.hypot(cx - self.getX(), cz - self.getZ());
            double score = count * 12.0D - dist * 0.35D;
            if (count > bestCount || (count == bestCount && score > bestScore)) {
                if (count >= 2) { bestCount = count; bestScore = score; bestCenter = new Location(self.getWorld(), cx, self.getY(), cz); }
            }
        }
        if (bestCenter != null) {
            Location surface = LocalNavigator.findSurfaceNear(bestCenter, 10, 24);
            debug.log(name, "BRIDGE_GOAL_PICK", "未开箱子密集方向搭桥：目标中心=" + fmt(bestCenter)
                    + " 解析地面=" + fmt(surface) + " 簇内未开箱数=" + bestCount
                    + " (原固定中点=" + fmt(fallback) + ")");
            return surface != null ? surface : bestCenter;
        }
        debug.log(name, "BRIDGE_GOAL_PICK", "未发现未开箱密集(>=2)的其它岛方向，回退中岛目标 " + fmt(fallback));
        return fallback;
    }

    private int countUnopenedNear(Location center, double radius) {
        if (center == null || chestLocator == null) return 0;
        int n = 0;
        for (Location loc : chestLocator.allChestLocations()) {
            if (loc == null || loc.getWorld() == null || !loc.getWorld().equals(center.getWorld())) continue;
            if (chestLocator.isCompleted(loc) || visitedChestKeys.contains(LocationUtils.blockKey(loc))) continue;
            if (hook != null && arena != null && hook.hasChestGame(arena, loc)) continue;
            if (LocationUtils.horizontalDistanceSquared(loc, center) <= radius * radius) n++;
        }
        return n;
    }

    private void enterBridgeToMid(long nowTick, String reason) {
        if (!body.isOnGround()) {
            debug.log(name, "BRIDGE_DEFER_AIRBORNE", "当前不在地面(空中/下落中)，暂不进入搭桥状态 pos=" + fmt(getLocation()));
            return;
        }
        targetChest = null;
        walkPath = null;
        lootingIslandAway = false;
        bridgeForCombat = false;
        activeBridgeGoal = midGoal != null ? midGoal.clone() : chooseIslandBridgeGoal(nowTick);
        simpleBridge = new SimpleBridge(body, actions, debug, name, activeBridgeGoal);
        setState(BotState.BRIDGE_TO_MID, reason);
        Location shownGoal = activeBridgeGoal != null ? activeBridgeGoal : midGoal;
        plugin.getLogger().info("[Bot] " + name + " 背包有桥块 " + bridgeBlockCount()
                + "，搭桥前往目标岛 " + shownGoal.getBlockX() + "," + shownGoal.getBlockY() + "," + shownGoal.getBlockZ() + "（" + reason + "）。");
    }

    private void tickBridgeToMid(long nowTick) {
        Location goal = activeBridgeGoal != null ? activeBridgeGoal : midGoal;
        if (simpleBridge == null) {
            simpleBridge = new SimpleBridge(body, actions, debug, name, goal);
        }
        SimpleBridge.Status status = simpleBridge.tick(nowTick);
        // Single unified physics step per tick; consume jump-bridge hop requests first.
        if (simpleBridge.consumeJumpRequest()) {
            actions.setSneaking(body, false);
            body.setSneaking(false);
            if (body.isOnGround() && ticks - lastJumpTick >= 6L) {
                verticalVelocity = 0.42D;
                lastJumpTick = ticks;
            }
        }
        stepPhysics(simpleBridge.getMoveX(), simpleBridge.getMoveZ());
        if (status != SimpleBridge.Status.CONTINUING) {
            if (chestLocator != null) chestLocator.refresh(nowTick, 0L);
            actions.setSneaking(body, false);
            body.setSneaking(false);
            equipBestWeaponToHand();
            body.setBaseAttackDamage(ItemUtils.vanillaWeaponDamage(
                    body.getHeldItem() != null ? body.getHeldItem().getType() : Material.AIR));
            combatPath = null;
            nextCombatPathTick = nowTick;
            // Reached a resource island that still has unopened chests: loot it for better gear.
            if (status == SimpleBridge.Status.ARRIVED && !bridgeForCombat
                    && countUnopenedNear(activeBridgeGoal, 24.0D) > 0) {
                lootingIslandAway = true;
                lootAnchor = activeBridgeGoal != null ? activeBridgeGoal.clone() : getLocation();
                chestTries = 0;
                targetChest = null;
                targetStandSpot = null;
                walkPath = null;
                skippedChestKeys.clear();
                bridgeForCombat = false;
                debug.log(name, "ISLAND_LOOT_ENTER", "抵达目标岛(未开箱子充足)，就地开箱升级装备 islandCenter="
                        + fmt(lootAnchor) + " 附近未开箱≈" + countUnopenedNear(activeBridgeGoal, 24.0D));
                setState(BotState.LOOT_ISLAND, "抵达有未开箱子的目标岛，开箱获取更好装备");
                return;
            }
            bridgeForCombat = false;
            String why;
            if (status == SimpleBridge.Status.ARRIVED) {
                why = "已沿桥/地面抵达中岛区域(新放方块" + simpleBridge.getPlacedCount() + "块)";
            } else if (status == SimpleBridge.Status.BLOCKED) {
                why = "搭桥遇到阻挡或停滞，结束搭路转入围敌追击(新放方块" + simpleBridge.getPlacedCount() + "块)";
            } else {
                why = "桥块耗尽，结束搭路转入战斗(新放方块" + simpleBridge.getPlacedCount() + "块)";
            }
            plugin.getLogger().info("[Bot] " + name + " " + why + "，当前位置 " + fmt(getLocation()));
            debug.log(name, "GO_MID_END", why + " pos=" + fmt(getLocation()) + " 手持="
                    + ItemUtils.itemBrief(body.getHeldItem()));
            setState(BotState.COMBAT, why);
        }
    }

    // ------------------------------------------------------------------
    // Phase 3: combat on mid (non-freezing walkable-path pursuit)
    // ------------------------------------------------------------------

    private double preferredMeleeRange = 1.4D;
    private long nextRangeRollTick;
    private String rangeTargetName = "";
    private int strafeDir = 1;
    private long nextStrafeFlipTick;

    private void updateMood(long nowTick) {
        if (nowTick < moodUntilTick) return;
        int infight = aiConfig != null ? aiConfig.infightPercent : 75;
        int human = aiConfig != null ? aiConfig.humanPercent : 5;
        int roll = random.nextInt(100);
        int next = roll < infight ? MOOD_INFIGHT
                : (roll < infight + human ? MOOD_HUMAN : MOOD_GOOFY);
        mood = next;
        moodUntilTick = nowTick + 1200L; // 60 seconds
        cachedTargetName = null;
        targetDecisionTick = 0L;
        lastLoggedTargetName = "";
        String label = mood == MOOD_INFIGHT ? "内斗打其他假人" : (mood == MOOD_HUMAN ? "优先攻击真人" : "当傻子(闲逛发呆)");
        debug.log(name, "MOOD", "本轮作战倾向=" + label + " 持续60秒至tick=" + moodUntilTick
                + " (权重 内斗" + infight + "% / 真人" + human + "% / 傻子" + (100 - infight - human) + "%)");
    }

    private void tickGoofy(long nowTick) {
        if (nowTick - lastGoofyLogTick >= 100L) {
            lastGoofyLogTick = nowTick;
            debug.log(name, "GOOFY_IDLE", "本轮当傻子：不主动追人，附近闲逛/看风景 pos=" + fmt(getLocation()));
        }
        if (nowTick >= nextGoofyWanderTick) {
            nextGoofyWanderTick = nowTick + 30L + random.nextInt(50);
            if (random.nextBoolean()) {
                double angle = random.nextDouble() * Math.PI * 2.0D;
                double dx = Math.cos(angle), dz = Math.sin(angle);
                if (BlockUtils.hasGroundAhead(getLocation(), dx, dz)) {
                    goofyDirX = dx;
                    goofyDirZ = dz;
                } else {
                    goofyDirX = 0.0D;
                    goofyDirZ = 0.0D;
                }
            } else {
                goofyDirX = 0.0D;
                goofyDirZ = 0.0D;
            }
        }
        float desiredYaw = goofyDirX != 0.0D || goofyDirZ != 0.0D
                ? LocationUtils.yawTowards(goofyDirX, goofyDirZ)
                : body.getYaw() + (random.nextFloat() - 0.5F) * 18.0F;
        float ny = approachAngle(body.getYaw(), desiredYaw, 10.0F + random.nextFloat() * 8.0F);
        body.setRotation(ny, approachAnglePitch(body.getPitch(), 0.0F, 6.0F));
        if (goofyDirX == 0.0D && goofyDirZ == 0.0D) {
            stepPhysics(0.0D, 0.0D);
        } else if (BlockUtils.hasGroundAhead(getLocation(), goofyDirX, goofyDirZ)) {
            stepPhysics(goofyDirX * 0.12D, goofyDirZ * 0.12D);
        } else {
            stepPhysics(0.0D, 0.0D);
        }
    }

    private void tickCombat(long nowTick) {
        if (mood == MOOD_GOOFY) {
            lastTargetSnapshot = null;
            tickGoofy(nowTick);
            return;
        }

        Player target = findCombatTarget(nowTick);
        if (target != null && (target.getWorld() == null
                || !target.getWorld().equals(getLocation().getWorld()))) {
            target = null;
        }
        String targetKey = target == null ? "<none>" : target.getName();
        if (!targetKey.equals(rangeTargetName)) {
            // Target switched: reset progress baseline for the new opponent.
            chaseBestDist = Double.MAX_VALUE;
            lastChaseImproveTick = nowTick;
            lastChaseCheckTick = nowTick;
            edgeStareTicks = 0;
        }
        if (!targetKey.equals(lastLoggedTargetName)) {
            if (target != null) {
                debug.log(name, "TARGET_SET", "锁定对手 " + target.getName()
                        + (manager.isManagedBot(target) ? "(假人)" : "(真人)")
                        + " 倾向=" + (mood == MOOD_INFIGHT ? "内斗" : "打真人")
                        + " 位置=" + fmt(target.getLocation()) + " 距我="
                        + String.format("%.1f", Math.sqrt(getLocation().distanceSquared(target.getLocation()))));
            } else {
                debug.log(name, "TARGET_NONE", "当前倾向下暂无可攻击目标，位置=" + fmt(getLocation()));
            }
            lastLoggedTargetName = targetKey;
        }
        lastTargetSnapshot = target;

        if (target == null) {
            if (nowTick >= nextCombatPathTick) {
                nextCombatPathTick = nowTick + 25L;
                LocalNavigator.PathResult pr = LocalNavigator.findPath(getLocation(), midGoal, 20, 800);
                combatPath = pr.nodes;
                combatPathIndex = 0;
            }
            int idx = advanceIndex(combatPath, combatPathIndex, 0.25D);
            double[] idleMove = nextPathStep(combatPath, idx, 0.15D);
            combatPathIndex = idx;
            body.setBaseAttackDamage(1.0D);
            double[] routedIdle = applyDetour(nowTick, idleMove, midGoal);
            stepPhysics(routedIdle[0], routedIdle[1]);
            return;
        }

        ItemStack held = body.getHeldItem();
        if (held == null || !ItemUtils.isWeapon(held.getType())) {
            equipBestWeaponToHand();
            held = body.getHeldItem();
        }
        Material heldType = held != null ? held.getType() : Material.AIR;
        body.setBaseAttackDamage(ItemUtils.vanillaWeaponDamage(heldType));

        Location self = getLocation();
        Location targetLoc = target.getLocation();
        turnTowardSmooth(targetLoc.clone().add(0.0D, 1.35D, 0.0D), 16.0F + random.nextFloat() * 12.0F);

        double distBody = meleeDistance(target);
        boolean los = body.hasLineOfSight(target) || bukkitPlayer.hasLineOfSight(target);

        if (eatingUntilTick > 0L) {
            if (nowTick >= eatingUntilTick) {
                finishEating(nowTick);
            } else {
                stepPhysics(0.0D, 0.0D);
                return;
            }
        }

        if (distBody <= ATTACK_REACH && los && nowTick >= nextAttackTick) {
            double hpBefore = target.getHealth();
            if (actions.attack(body, target, ATTACK_REACH)) {
                body.swingArm();
                attackCount++;
                nextAttackTick = nowTick + 10L + random.nextInt(5);
                debug.log(name, "ATTACK_OK", "第" + attackCount + "次 武器=" + ItemUtils.label(heldType)
                        + " 目标=" + target.getName() + " 距离=" + String.format("%.2f", distBody)
                        + " 血量=" + String.format("%.1f->%.1f", hpBefore, target.getHealth()));
            }
        }

        double dy = self.getY() - targetLoc.getY();
        double horiz = Math.sqrt(Math.max(0.0D, self.distanceSquared(targetLoc) - dy * dy));

        if (horiz >= 4.5D && horiz <= 13.0D && los && nowTick >= nextThrowTick) {
            Location aim = targetLoc.clone().add(0.0D, 1.45D + horiz * 0.045D, 0.0D);
            if (actions.throwProjectile(body, aim)) {
                nextThrowTick = nowTick + 20L + random.nextInt(20);
                debug.log(name, "THROW", "朝 " + target.getName() + " 投掷雪球/鸡蛋，距离="
                        + String.format("%.1f", horiz) + " 当前生命=" + String.format("%.1f", getHealth()));
            } else {
                nextThrowTick = nowTick + 20L;
            }
        }

        if (getHealth() < 12.0F && nowTick >= nextEatAllowedTick && (horiz > 3.6D || getHealth() < 7.0F)) {
            PlayerInventory inv = bukkitPlayer.getInventory();
            int foodSlot = ItemUtils.findFoodSlot(inv);
            if (foodSlot >= 0 && startEating(foodSlot, nowTick)) {
                stepPhysics(0.0D, 0.0D);
                return;
            }
        }

        if (!targetKey.equals(rangeTargetName) || nowTick >= nextRangeRollTick) {
            double minR = aiConfig != null ? aiConfig.minReach : 1.5D;
            double maxR = aiConfig != null ? aiConfig.maxReach : 3.0D;
            preferredMeleeRange = Math.min(2.95D, minR + random.nextDouble() * Math.max(0.0D, maxR - minR));
            nextRangeRollTick = nowTick + 50L + random.nextInt(50);
            rangeTargetName = targetKey;
            debug.log(name, "COMBAT_RANGE", "本轮偏好交战距离=" + String.format("%.2f", preferredMeleeRange)
                    + " 目标=" + target.getName() + " 当前碰撞箱距离=" + String.format("%.2f", distBody));
        }
        if (nowTick >= nextStrafeFlipTick) {
            strafeDir = random.nextBoolean() ? 1 : -1;
            nextStrafeFlipTick = nowTick + 25L + random.nextInt(25);
        }

        // Track whether chase is actually closing the distance to target.
        double centerDist = Math.sqrt(self.distanceSquared(targetLoc));
        if (nowTick - lastChaseCheckTick >= 15L) {
            if (chaseBestDist == Double.MAX_VALUE || centerDist < chaseBestDist - 1.2D) {
                chaseBestDist = centerDist;
                lastChaseImproveTick = nowTick;
            }
            lastChaseCheckTick = nowTick;
        }
        boolean chaseStalled = distBody > 4.5D && (nowTick - lastChaseImproveTick >= 35L);

        double dirX = targetLoc.getX() - self.getX();
        double dirZ = targetLoc.getZ() - self.getZ();
        double dirLen = Math.max(0.001D, Math.hypot(dirX, dirZ));
        double ux = dirX / dirLen, uz = dirZ / dirLen;

        // Falling into the void: do NOT steer horizontally mid-air or start new bridges, fall straight and clean.
        if (!body.isOnGround() && verticalVelocity < -0.6D) {
            dropChaseUntilTick = 0L;
            stepPhysics(0.0D, 0.0D);
            return;
        }
        // Aggressive drop-down chase: ONLY short local drop onto a verified landing pad directly below/ahead of Bot.
        if (nowTick < dropChaseUntilTick) {
            if (nowTick - dropChaseStartTick > 8L && body.isOnGround()) {
                dropChaseUntilTick = 0L;
            } else if (nowTick - dropChaseStartTick > 22L) {
                dropChaseUntilTick = 0L;
            } else {
                double push = nowTick - dropChaseStartTick <= 5L ? 0.16D : 0.0D;
                stepPhysics(ux * push, uz * push);
                return;
            }
        }
        if (body.isOnGround() && dy > 2.0D && dy <= 6.0D && horiz <= 6.0D
                && hasSolidLandingBelowDrop(self, targetLoc, ux, uz)) {
            dropChaseStartTick = nowTick;
            dropChaseUntilTick = nowTick + 24L;
            debug.log(name, "COMBAT_DROP_DOWN", "目标近处下方(" + String.format("%.1f", dy)
                    + "格)且起跳点前下方已确认有落脚点，小步走下 pos=" + fmt(self) + " target=" + fmt(targetLoc));
            stepPhysics(ux * 0.16D, uz * 0.16D);
            return;
        }

        double[] move = {0.0D, 0.0D};
        if (distBody > preferredMeleeRange || horiz > preferredMeleeRange + 0.35D) {
            if (nowTick >= nextCombatPathTick || combatPath == null
                    || lastCombatPathGoal == null
                    || !lastCombatPathGoal.getWorld().equals(targetLoc.getWorld())
                    || lastCombatPathGoal.distanceSquared(targetLoc) > 9.0D) {
                nextCombatPathTick = nowTick + 20L + (Math.abs(name.hashCode()) % 5);
                LocalNavigator.PathResult pr = LocalNavigator.findPath(self, targetLoc, 22, 1000);
                // Only follow COMPLETE paths to the target. Partial paths end at a
                // random reachable spot inside our island and cause endless patrolling.
                combatPath = pr.reachedGoal ? pr.nodes : new java.util.ArrayList<Location>();
                combatPathIndex = 0;
                lastCombatPathGoal = targetLoc.clone();
                if (nowTick - lastChaseLogTick >= 60L) {
                    lastChaseLogTick = nowTick;
                    debug.log(name, "CHASE_PATH", "追击路径节点=" + combatPath.size()
                            + " 完整连通=" + pr.reachedGoal + " 偏好贴近距离="
                            + String.format("%.2f", preferredMeleeRange) + " 碰撞箱距离="
                            + String.format("%.2f", distBody) + " 位置=" + fmt(self) + " 目标=" + fmt(targetLoc));
                }
            }
            int idx = advanceIndex(combatPath, combatPathIndex, 0.26D);
            move = nextPathStep(combatPath, idx, 0.26D);
            combatPathIndex = idx;

            if (Math.hypot(move[0], move[1]) < 0.05D && BlockUtils.hasGroundAhead(self, ux, uz)) {
                move = new double[]{ux * 0.25D, uz * 0.25D};
            }
        } else {
            double strafeX = -uz * strafeDir * 0.10D;
            double strafeZ = ux * strafeDir * 0.10D;
            if (BlockUtils.hasGroundAhead(self, strafeX, strafeZ)) {
                move = new double[]{strafeX, strafeZ};
            }
        }
        // Anti-staring-contest: if enemy is across a void gap and we barely move
        // toward them, bridge straight over to their island after a short delay.
        boolean blockedByVoid = body.isOnGround() && distBody > 4.0D && (!BlockUtils.hasGroundAhead(self, ux, uz) || chaseStalled);
        if (blockedByVoid) {
            edgeStareTicks++;
            if (edgeStareTicks >= (chaseStalled ? Math.min(stareThreshold, 45) : stareThreshold)) {
                edgeStareTicks = 0;
                stareThreshold = 15 + random.nextInt(15);
                if (bridgeBlockCount() >= 2 || manager.settings().infiniteBridgeBlocks) {
                    lootingIslandAway = false;
                    bridgeForCombat = true;
                    activeBridgeGoal = targetLoc.clone();
                    actions.setSneaking(body, false);
                    body.setSneaking(false);
                    simpleBridge = new SimpleBridge(body, actions, debug, name, activeBridgeGoal);
                    setState(BotState.BRIDGE_TO_MID, "与目标隔着虚空互瞪，主动搭桥过去攻击 "
                            + target.getName());
                    plugin.getLogger().info("[Bot] " + name + " 与目标隔虚空对峙，主动搭路前往 "
                            + target.getName() + " 所在位置 " + fmt(activeBridgeGoal) + "。");
                    debug.log(name, "COMBAT_BRIDGE_START", "盯人搭桥启动：目标=" + target.getName()
                            + " 桥目标点=" + fmt(activeBridgeGoal) + " 背包桥块=" + bridgeBlockCount()
                            + " 当前位置=" + fmt(self));
                    stepPhysics(0.0D, 0.0D);
                    return;
                } else {
                    debug.log(name, "COMBAT_EDGE_WALK", "桥块不足(" + bridgeBlockCount() + ")或跨越受阻无法搭桥，沿边缘侧移找通路"
                            + (chaseStalled ? "(追击无进展)" : ""));
                    // If trapped in a cross-void stalemate for long without blocks,
                    // briefly ignore this unreachable opponent and look for another target.
                    Long already = tempIgnoredTargets.get(target.getName());
                    if (already == null || already < nowTick - 100L) {
                        tempIgnoredTargets.put(target.getName(), nowTick + 140L);
                        cachedTargetName = null;
                        targetDecisionTick = 0L;
                        debug.log(name, "TARGET_COOLDOWN", "跨虚空追不到且桥块不足，暂时搁置目标 "
                                + target.getName() + " 140tick 改换其它目标");
                    }
                    lastChaseImproveTick = nowTick; // restart grace window for next target
                }
            }
            // While counting down to bridge (or too poor to bridge), slide along the
            // island edge instead of standing frozen staring across the void.
            double slideX = -uz * strafeDir * 0.18D;
            double slideZ = ux * strafeDir * 0.18D;
            if (BlockUtils.hasGroundAhead(self, slideX, slideZ)) {
                move = new double[]{slideX, slideZ};
            } else {
                move = new double[]{0.0D, 0.0D};
            }
        } else {
            edgeStareTicks = Math.max(0, edgeStareTicks - 2);
        }
        double[] movedT = applyDetour(nowTick, move, targetLoc);
        double[] guardedMove = guardEdgeMove(self, movedT);
        stepPhysics(guardedMove[0], guardedMove[1]);
    }

    private double meleeDistance(Player target) {
        Location eye = getLocation().clone().add(0.0D, 1.62D, 0.0D);
        Location t = target.getLocation();
        double dx = Math.max(Math.abs(eye.getX() - t.getX()) - 0.3D, 0.0D);
        double dz = Math.max(Math.abs(eye.getZ() - t.getZ()) - 0.3D, 0.0D);
        double closestY = Math.max(t.getY(), Math.min(eye.getY(), t.getY() + 1.8D));
        double dy = eye.getY() - closestY;
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    private boolean startEating(int slot, long nowTick) {
        PlayerInventory inv = bukkitPlayer.getInventory();
        ItemStack stack = inv.getItem(slot);
        if (stack == null || !ItemUtils.isFood(stack.getType())) return false;
        eatingSlot = slot;
        eatingMaterial = stack.getType();
        eatingUntilTick = nowTick + 32L;
        actions.setSneaking(body, false);
        body.swingArm();
        debug.log(name, "EAT_START", "开始进食 " + eatingMaterial + " 槽位=" + slot
                + " 当前生命=" + String.format("%.1f", getHealth()) + " 持续32tick");
        return true;
    }

    private void finishEating(long nowTick) {
        eatingUntilTick = 0L;
        nextEatAllowedTick = nowTick + 70L;
        PlayerInventory inv = bukkitPlayer.getInventory();
        int slot = eatingSlot;
        ItemStack stack = slot >= 0 ? inv.getItem(slot) : null;
        if (stack == null || stack.getType() != eatingMaterial) {
            slot = -1;
            for (int i = 0; i < 36; i++) {
                ItemStack it = inv.getItem(i);
                if (it != null && it.getType() == eatingMaterial && it.getAmount() > 0) { slot = i; stack = it; break; }
            }
        }
        if (slot < 0 || stack == null) return;
        ItemStack one = stack.clone();
        one.setAmount(1);
        org.bukkit.event.player.PlayerItemConsumeEvent event =
                new org.bukkit.event.player.PlayerItemConsumeEvent(bukkitPlayer, one);
        org.bukkit.Bukkit.getPluginManager().callEvent(event);
        if (event.isCancelled()) {
            debug.log(name, "EAT_CANCELLED", eatingMaterial + " 食用事件被取消");
            return;
        }
        if (stack.getAmount() <= 1) inv.setItem(slot, null);
        else { stack.setAmount(stack.getAmount() - 1); inv.setItem(slot, stack); }

        Material type = eatingMaterial;
        if (type == Material.GOLDEN_APPLE) {
            bukkitPlayer.setFoodLevel(Math.min(20, bukkitPlayer.getFoodLevel() + 4));
            bukkitPlayer.addPotionEffect(new org.bukkit.potion.PotionEffect(
                    org.bukkit.potion.PotionEffectType.REGENERATION, 100, 1), true);
            bukkitPlayer.addPotionEffect(new org.bukkit.potion.PotionEffect(
                    org.bukkit.potion.PotionEffectType.ABSORPTION, 2400, 0), true);
            bukkitPlayer.setHealth(Math.min(20.0F, bukkitPlayer.getHealth() + 4.0F));
        } else {
            bukkitPlayer.setFoodLevel(Math.min(20, bukkitPlayer.getFoodLevel() + 4));
            bukkitPlayer.setSaturation(Math.min(20.0F, bukkitPlayer.getSaturation() + 4.0F));
            if (bukkitPlayer.getHealth() < 20.0F) {
                bukkitPlayer.setHealth(Math.min(20.0F, bukkitPlayer.getHealth() + 2.0F));
            }
        }
        debug.log(name, "EAT_DONE", "吃完 " + type + " 当前生命=" + String.format("%.1f", getHealth()));
        eatingMaterial = null;
        eatingSlot = -1;
    }

    private void turnTowardSmooth(Location point, float maxYawStep) {
        Location self = getLocation();
        double dx = point.getX() - self.getX();
        double dz = point.getZ() - self.getZ();
        double dy = point.getY() - (self.getY() + 1.62D);
        float desiredYaw = LocationUtils.yawTowards(dx, dz);
        double horiz = Math.sqrt(dx * dx + dz * dz);
        float desiredPitch = (float) Math.max(-75.0D, Math.min(75.0D,
                -Math.toDegrees(Math.atan2(dy, Math.max(0.001D, horiz)))));
        float ny = approachAngle(body.getYaw(), desiredYaw, maxYawStep);
        float np = approachAnglePitch(body.getPitch(), desiredPitch, maxYawStep * 0.7F);
        body.setRotation(ny, np);
    }

    private static float wrapDegrees(float deg) {
        float d = deg % 360.0F;
        if (d >= 180.0F) d -= 360.0F;
        if (d < -180.0F) d += 360.0F;
        return d;
    }

    private static float approachAngle(float current, float target, float maxStep) {
        float diff = wrapDegrees(target - current);
        if (diff > maxStep) diff = maxStep;
        if (diff < -maxStep) diff = -maxStep;
        return wrapDegrees(current + diff);
    }

    private static float approachAnglePitch(float current, float target, float maxStep) {
        return approachAngle(current, target, maxStep);
    }

    // ------------------------------------------------------------------
    // Shared movement / utilities
    // ------------------------------------------------------------------

    private double[] nextPathStep(List<Location> path, int index, double speed) {
        if (path == null || index >= path.size()) return new double[]{0.0D, 0.0D};
        Location self = getLocation();
        Location node = path.get(index);
        double dx = node.getX() - self.getX();
        double dz = node.getZ() - self.getZ();
        double len = Math.sqrt(dx * dx + dz * dz);
        if (len < 0.05D) return new double[]{0.0D, 0.0D};
        double step = Math.min(speed, len);
        boolean snapshotSameWorld = lastTargetSnapshot != null
                && lastTargetSnapshot.getWorld() != null
                && lastTargetSnapshot.getWorld().equals(self.getWorld());
        if (state != BotState.COMBAT || !snapshotSameWorld
                || getLocation().distanceSquared(lastTargetSnapshot.getLocation()) > 25.0D) {
            body.setRotation(LocationUtils.yawTowards(dx, dz), 0.0F);
        }
        if (node.getY() > self.getY() + 0.25D && body.isOnGround()
                && ticks - lastJumpTick >= 10L) {
            verticalVelocity = 0.42D; // vanilla 1.8.8 jump initial velocity
            lastJumpTick = ticks;
        }
        return new double[]{dx / len * step, dz / len * step};
    }

    /**
     * Horizontal detour when Bot wants to move but barely advances (wall/pillar/
     * torii obstacle that jumping cannot clear). Picks a sideways tangent with
     * ground ahead for 1-2 seconds, then resumes fresh pathing.
     */
    private double[] applyDetour(long nowTick, double[] move, Location goalPos) {
        if (isKnockActive()) return move;
        double intentLen = Math.hypot(move[0], move[1]);

        if (nowTick < detourUntilTick) {
            Location self = getLocation();
            if (!BlockUtils.hasGroundAhead(self, detourDirX, detourDirZ)) {
                if (nowTick - lastDetourFlipTick >= 15L) {
                    detourDirX = -detourDirX;
                    detourDirZ = -detourDirZ;
                    lastDetourFlipTick = nowTick;
                    debug.log(name, "DETOUR_FLIP", "侧绕前方无地面，反向侧绕(15tick冷却) pos=" + fmt(self));
                } else {
                    // Both sides are ledges/blocked: stop sidestepping, do not jitter.
                    detourUntilTick = 0L;
                    return new double[]{0.0D, 0.0D};
                }
            }
            if (BlockUtils.hasGroundAhead(self, detourDirX, detourDirZ)) {
                wasIntendingMove = true;
                return new double[]{detourDirX * 0.23D, detourDirZ * 0.23D};
            }
            detourUntilTick = 0L;
        }

        Location self = getLocation();
        if (lastProgressProbeTick == 0L || lastProgressProbePos == null) {
            lastProgressProbeTick = nowTick;
            lastProgressProbePos = self.clone();
            wasIntendingMove = intentLen > 0.06D;
            return move;
        }
        if (nowTick - lastProgressProbeTick >= 14L) {
            double moved = Math.hypot(self.getX() - lastProgressProbePos.getX(),
                    self.getZ() - lastProgressProbePos.getZ());
            if (wasIntendingMove && moved < 0.18D) {
                double len = intentLen > 0.001D ? intentLen : 1.0D;
                // Reference direction: desired move or straight line toward goal.
                double ux = intentLen > 0.001D ? move[0] / len
                        : (goalPos != null ? goalPos.getX() - self.getX() : 1.0D);
                double uz = intentLen > 0.001D ? move[1] / len
                        : (goalPos != null ? goalPos.getZ() - self.getZ() : 0.0D);
                double ulen = Math.max(0.001D, Math.hypot(ux, uz));
                ux /= ulen;
                uz /= ulen;
                double sideA_X = -uz, sideA_Z = ux;
                double sideB_X = uz, sideB_Z = -ux;
                boolean groundA = BlockUtils.hasGroundAhead(self, sideA_X, sideA_Z);
                boolean groundB = BlockUtils.hasGroundAhead(self, sideB_X, sideB_Z);
                double sign;
                if (groundA && !groundB) sign = 1.0D;
                else if (groundB && !groundA) sign = -1.0D;
                else sign = random.nextBoolean() ? 1.0D : -1.0D;
                detourDirX = sideA_X * sign;
                detourDirZ = sideA_Z * sign;
                detourUntilTick = nowTick + 22L + random.nextInt(18);
                walkPath = null; // replan from new detoured position after side-step
                combatPath = null;
                debug.log(name, "DETOUR_START", "前进受阻(14tick仅移动"
                        + String.format("%.2f", moved) + "格)，侧向绕路 "
                        + String.format("%.2f,%.2f", detourDirX, detourDirZ)
                        + " 持续tick=" + (detourUntilTick - nowTick) + " pos=" + fmt(self));
            }
            lastProgressProbeTick = nowTick;
            lastProgressProbePos = self.clone();
            wasIntendingMove = intentLen > 0.06D;
        }
        wasIntendingMove = intentLen > 0.06D || wasIntendingMove && intentLen > 0.0D;
        return move;
    }

    private int advanceIndex(List<Location> path, int index, double threshold) {
        if (path == null) return 0;
        Location self = getLocation();
        while (index < path.size()) {
            Location n = path.get(index);
            double dx = n.getX() - self.getX();
            double dz = n.getZ() - self.getZ();
            if (dx * dx + dz * dz <= threshold * threshold) index++;
            else break;
        }
        return index;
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
                return;
            }
        }
    }

    /**
     * Autonomous target selection with gear awareness and personality:
     * - Compares own weapon+armor strength against candidates; confident Bot
     *   actively hunts weaker humans OR weaker fellow bots in the arena.
     * - Poorly geared Bot is cautious about rushing much stronger opponents
     *   (prefers distance/loot unless very close or taking revenge).
     * - Decision is cached ~30 ticks with target stickiness (no per-tick flip-flop).
     */
    private Player findCombatTarget(long nowTick) {
        if (mood != MOOD_GOOFY && isValidCombatTarget(revengeTarget) && nowTick <= revengeUntilTick
                && revengeTarget.getWorld().equals(getLocation().getWorld())
                && getLocation().distanceSquared(revengeTarget.getLocation()) <= 40.0D * 40.0D) {
            return revengeTarget;
        }
        if (nowTick - targetDecisionTick < 30L && cachedTargetName != null) {
            for (Player p : getLocation().getWorld().getPlayers()) {
                if (p.getName().equals(cachedTargetName) && isValidCombatTarget(p)
                        && !isTempIgnored(p, nowTick)
                        && candidateMatchesMood(p)
                        && getLocation().distanceSquared(p.getLocation()) <= HUMAN_SEARCH_RANGE_SQ) {
                    return p;
                }
            }
        }

        Location self = getLocation();
        int myPower = playerGearPower(bukkitPlayer);
        Player best = null;
        double bestScore = 0.0D;
        for (Player player : self.getWorld().getPlayers()) {
            if (!isValidCombatTarget(player) || !candidateMatchesMood(player)
                    || isTempIgnored(player, nowTick)) continue;
            boolean otherBot = manager.isManagedBot(player);
            double dSq = self.distanceSquared(player.getLocation());
            if (otherBot) {
                if (dSq > 48.0D * 48.0D) continue; // infight range
            } else if (dSq > HUMAN_SEARCH_RANGE_SQ) {
                continue;
            }
            double horizDist = Math.sqrt(dSq);
            int candPower = playerGearPower(player);
            int diff = myPower - candPower;
            double gearConfidence;
            if (diff >= 0) {
                gearConfidence = 1.15D + Math.min(0.8D, diff / 120.0D);
            } else {
                gearConfidence = Math.max(0.3D, 0.85D + diff / 140.0D);
            }
            double randomRoll = 0.8D + random.nextDouble() * 0.4D;
            double score = gearConfidence * randomRoll * (160.0D / (10.0D + horizDist));
            if (score > bestScore) {
                bestScore = score;
                best = player;
            }
        }
        targetDecisionTick = nowTick;
        cachedTargetName = best != null ? best.getName() : null;
        return best;
    }

    private boolean isTempIgnored(Player player, long nowTick) {
        Long until = tempIgnoredTargets.get(player.getName());
        return until != null && until > nowTick;
    }

    private boolean candidateMatchesMood(Player player) {
        if (mood == MOOD_GOOFY) return false;
        boolean otherBot = manager.isManagedBot(player);
        if (mood == MOOD_INFIGHT) return otherBot;      // infight: only fellow bots
        return !otherBot;                                // human mode: only real players
    }

    private int playerGearPower(Player player) {
        PlayerInventory inv = player.getInventory();
        ItemStack hand = inv.getItemInHand();
        int power = hand != null ? ItemUtils.weaponScore(hand.getType()) : 0;
        for (ItemStack armor : inv.getArmorContents()) {
            if (armor != null) power += ItemUtils.armorTier(armor.getType()) * 6;
        }
        return power;
    }

    private boolean isValidCombatTarget(Player player) {
        if (player == null || player.getName().equals(name) || player.isDead()
                || player.getGameMode() != GameMode.SURVIVAL
                || player.getWorld() == null || !player.getWorld().equals(getLocation().getWorld())) {
            return false;
        }
        return hook == null || arena == null || hook.isMember(arena, player);
    }

    /**
     * Ground loot pickup (every ~5 ticks): scans nearby dropped Item entities.
     * Picks only STRICTLY better weapons/armor (compared against currently worn
     * equipment, so replaced old gear lying at our feet is never re-picked),
     * plus bridge blocks when below cap. Fires PlayerPickupItemEvent first.
     */
    private void pickupNearbyItems(long nowTick) {
        Location self = getLocation();
        if (self.getWorld() == null) return;
        PlayerInventory inv = bukkitPlayer.getInventory();
        int pickedCount = 0;
        StringBuilder summary = new StringBuilder();

        for (org.bukkit.entity.Item ground : self.getWorld()
                .getEntitiesByClass(org.bukkit.entity.Item.class)) {
            if (ground == null || ground.isDead()) continue;
            if (ignoredGroundItems.contains(ground.getUniqueId())) continue;
            if (ground.getPickupDelay() > 0) continue;
            Location loc = ground.getLocation();
            if (Math.abs(loc.getY() - self.getY()) > 1.8D
                    || loc.distanceSquared(self) > 2.3D * 2.3D) {
                continue;
            }

            ItemStack stack = ground.getItemStack();
            if (stack == null || stack.getType() == Material.AIR || stack.getAmount() <= 0) continue;
            Material type = stack.getType();
            int wScore = ItemUtils.weaponScore(type);
            int aKind = ItemUtils.armorKind(type);
            boolean handled = false;

            if (wScore > 0) {
                int currentBest = ItemUtils.bestInventoryWeaponScore(inv);
                if (wScore > currentBest) {
                    org.bukkit.event.player.PlayerPickupItemEvent event =
                            new org.bukkit.event.player.PlayerPickupItemEvent(bukkitPlayer, ground, 0);
                    org.bukkit.Bukkit.getPluginManager().callEvent(event);
                    if (event.isCancelled()) continue;
                    ItemStack newWeapon = stack.clone();
                    newWeapon.setAmount(1);
                    ItemStack oldInSlot = inv.getItem(0);
                    inv.setItem(0, null); // clear first, never overwrite
                    inv.setItem(0, newWeapon);
                    inv.setHeldItemSlot(0);
                    consumeOneFromGround(ground);
                    if (oldInSlot != null) {
                        if (!ItemUtils.isWeapon(oldInSlot.getType())
                                && ItemUtils.storeInNonZeroSlot(inv, oldInSlot)) {
                            // stashed safely into slots 1..35
                        } else {
                            dropOldItem(oldInSlot);
                        }
                    }
                    summary.append("武器").append(type.name()).append("(替换评分")
                            .append(currentBest).append(") ");
                    handled = true;
                }
            } else if (aKind > 0) {
                ItemStack current = ItemUtils.getArmor(inv, aKind);
                int oldTier = current != null ? ItemUtils.armorTier(current.getType()) : 0;
                if (ItemUtils.armorTier(type) > oldTier) {
                    org.bukkit.event.player.PlayerPickupItemEvent event =
                            new org.bukkit.event.player.PlayerPickupItemEvent(bukkitPlayer, ground, 0);
                    org.bukkit.Bukkit.getPluginManager().callEvent(event);
                    if (event.isCancelled()) continue;
                    ItemStack newArmor = stack.clone();
                    newArmor.setAmount(1);
                    ItemUtils.setArmor(inv, aKind, newArmor);
                    consumeOneFromGround(ground);
                    if (current != null) {
                        dropOldItem(current);
                    }
                    summary.append("护甲").append(type.name())
                            .append(oldTier > 0 ? "(替换旧护甲)" : "(新穿)").append(' ');
                    handled = true;
                }
            } else if ((ItemUtils.isFood(type) && ItemUtils.countFood(inv) < 10)
                    || (type == Material.SNOW_BALL && ItemUtils.countMaterial(inv, type) < 24)
                    || (type == Material.EGG && ItemUtils.countMaterial(inv, type) < 12)) {
                org.bukkit.event.player.PlayerPickupItemEvent event =
                        new org.bukkit.event.player.PlayerPickupItemEvent(bukkitPlayer, ground, 0);
                org.bukkit.Bukkit.getPluginManager().callEvent(event);
                if (event.isCancelled()) continue;
                int beforeAmt = stack.getAmount();
                java.util.Map<Integer, ItemStack> leftMap = inv.addItem(stack.clone());
                int leftAmt = 0;
                for (ItemStack l : leftMap.values()) if (l != null) leftAmt += l.getAmount();
                if (leftAmt <= 0) ground.remove();
                else { ItemStack up = stack.clone(); up.setAmount(leftAmt); ground.setItemStack(up); }
                if (beforeAmt - leftAmt > 0) {
                    summary.append(type == Material.GOLDEN_APPLE ? "金苹果" : "补给").append('x').append(beforeAmt - leftAmt).append(' ');
                    handled = true;
                }
            } else if (ItemUtils.isBridgeBlock(type) && ItemUtils.countBridgeBlocks(inv) < 128) {
                int remainingBefore = stack.getAmount();
                org.bukkit.event.player.PlayerPickupItemEvent event =
                        new org.bukkit.event.player.PlayerPickupItemEvent(bukkitPlayer, ground, 0);
                org.bukkit.Bukkit.getPluginManager().callEvent(event);
                if (event.isCancelled()) continue;
                java.util.Map<Integer, ItemStack> leftovers = inv.addItem(stack.clone());
                int remainingAfter = 0;
                for (ItemStack left : leftovers.values()) remainingAfter += left.getAmount();
                if (remainingAfter <= 0) {
                    ground.remove();
                } else {
                    ItemStack updated = stack.clone();
                    updated.setAmount(remainingAfter);
                    ground.setItemStack(updated);
                }
                int taken = remainingBefore - remainingAfter;
                if (taken > 0) {
                    summary.append("方块").append(type.name()).append('x').append(taken).append(' ');
                    handled = true;
                }
            }

            if (handled) {
                pickedCount++;
                if (pickedCount >= 3) break; // bounded per scan
            }
        }

        if (pickedCount > 0 || summary.length() > 0) {
            equipBestWeaponToHand();
            body.setBaseAttackDamage(ItemUtils.vanillaWeaponDamage(
                    body.getHeldItem() != null ? body.getHeldItem().getType() : Material.AIR));
            body.broadcastEquipment();
            debug.log(name, "ITEM_PICKUP", "拾取地面掉落物: " + summary
                    + " 当前武器=" + lastWeaponLabel + " 已穿护甲=" + ItemUtils.armorPiecesCount(inv) + "/4");
        }
    }

    private void consumeOneFromGround(org.bukkit.entity.Item ground) {
        ItemStack now = ground.getItemStack();
        if (now == null || now.getAmount() <= 1) {
            ground.remove();
        } else {
            now.setAmount(now.getAmount() - 1);
            ground.setItemStack(now);
        }
    }

    private void dropOldItem(ItemStack old) {
        try {
            org.bukkit.entity.Item dropped = getLocation().getWorld()
                    .dropItem(getLocation().add(0.0D, 0.2D, 0.0D), old.clone());
            dropped.setPickupDelay(20);
            ignoredGroundItems.add(dropped.getUniqueId()); // never re-pick our own downgrade
        } catch (Throwable ignored) {
        }
    }

    private long lastUnstuckTick;

    private void stepPhysics(double moveX, double moveZ) {
        Location pos = getLocation();
        // Self-recovery ONLY for persistent overlap (>=1s). Brief grazing against a
        // wall mid-jump (y=124.75 etc.) must NOT trigger a teleport that looks like warping.
        if (!com.utils.BlockUtils.canFitPlayer(pos.getWorld(), pos.getX(), pos.getY(), pos.getZ())) {
            overlapTicks++;
        } else {
            overlapTicks = 0;
        }
        if (overlapTicks >= 20 && ticks - lastUnstuckTick >= 60L) {
            lastUnstuckTick = ticks;
            overlapTicks = 0;
            Location safe = com.utils.BlockUtils.findSafeStandNear(pos, 2, 3, 2);
            if (safe != null) {
                debug.log(name, "UNSTUCK_EMBED", "持续重叠卡墙(>=20tick)，安全脱离 " + fmt(pos)
                        + " -> " + fmt(safe));
                body.teleportTo(safe);
                verticalVelocity = -0.08D;
            }
        }
        // Vanilla NMS damage writes knockback into entity.motX/motY/motZ. Consume it
        // server-side (also clearing velocityChanged so clients never double-launch
        // from a velocity packet and get pulled back) and integrate with vanilla drag.
        double[] sv = body.consumeServerVelocity();
        if (Math.hypot(sv[0], sv[2]) > 0.02D || sv[1] > 0.05D) {
            knockX = sv[0];
            knockZ = sv[2];
            verticalVelocity = Math.max(verticalVelocity, sv[1]);
            actions.setSneaking(body, false);
            body.setSneaking(false);
            if (ticks - lastKbLogTick >= 20L) {
                lastKbLogTick = ticks;
                debug.log(name, "VANILLA_KB", "原版伤害速度接管物理 motX=" + String.format("%.2f", sv[0])
                        + " motY=" + String.format("%.2f", sv[1]) + " motZ=" + String.format("%.2f", sv[2]));
            }
        }
        double kbDrag = body.isOnGround() ? 0.55D : 0.91D;
        // While knocked into the air, suppress self-propelled movement so the bot flies a clean ballistic arc.
        boolean airborneKnock = !body.isOnGround() && isKnockActive();
        double selfMoveScale = airborneKnock ? 0.0D : 1.0D;
        double dx = moveX * selfMoveScale + knockX;
        double dz = moveZ * selfMoveScale + knockZ;
        knockX *= kbDrag;
        knockZ *= kbDrag;
        if (Math.hypot(knockX, knockZ) < 0.02D) { knockX = 0.0D; knockZ = 0.0D; }

        if (!isKnockActive() && body.isOnGround() && ticks - lastJumpTick >= 10L
                && hasClimbableObstacleAhead(moveX, moveZ)) {
            verticalVelocity = 0.42D;
            lastJumpTick = ticks;
            debug.log(name, "JUMP_OBSTACLE", "前方1格台阶障碍，起跳 y=" + String.format("%.2f", getLocation().getY()));
        }
        // Vanilla 1.8.8 order: move using CURRENT velocity first, THEN apply gravity & drag.
        boolean moveAccepted = actions.tryMove(body, dx, verticalVelocity, dz, 0.5D);
        if (!moveAccepted && (isKnockActive() || dx != 0.0D || dz != 0.0D)
                && ticks - lastMoveCancelLog >= 40L) {
            lastMoveCancelLog = ticks;
            debug.log(name, "MOVE_CANCELLED", "PlayerMoveEvent被取消导致回滚位移(可能造成拉回) kbActive="
                    + isKnockActive() + " pos=" + fmt(getLocation()));
        }
        if (body.isOnGround() && verticalVelocity < 0.0D) {
            verticalVelocity = -0.08D;
        } else {
            verticalVelocity = (verticalVelocity - 0.08D) * 0.98D;
        }
        if (getLocation().getY() < 0.0D) {
            debug.log(name, "VOID_FALL", "Y<0触发虚空伤害，位置=" + fmt(getLocation()));
            body.damageFromVoid();
        }
    }

    private boolean hasClimbableObstacleAhead(double moveX, double moveZ) {
        double len = Math.hypot(moveX, moveZ);
        if (len < 0.04D) return false;
        Location self = getLocation();
        org.bukkit.World world = self.getWorld();
        double ux = moveX / len, uz = moveZ / len;
        int footY = (int) Math.floor(self.getY());
        double[] probes = {0.48D, 0.66D};
        for (double probe : probes) {
            double px = self.getX() + ux * probe;
            double pz = self.getZ() + uz * probe;
            if (BlockUtils.isFullCube(world.getBlockAt((int) Math.floor(px), footY, (int) Math.floor(pz)))
                    && BlockUtils.canFitPlayer(world, px, footY + 1.0D, pz)) {
                return true;
            }
        }
        return false;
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

    private void logHeartbeat() {
        String targetInfo = lastTargetSnapshot != null
                ? lastTargetSnapshot.getName() + (lastTargetSnapshot.getWorld() != null
                    && lastTargetSnapshot.getWorld().equals(getLocation().getWorld())
                    ? "@" + String.format("%.1f",
                        Math.sqrt(getLocation().distanceSquared(lastTargetSnapshot.getLocation())))
                    : "@异世界")
                : "无";
        String bridgeInfo = "";
        if (state == BotState.BRIDGE_TO_MID && simpleBridge != null) {
            Block sup = simpleBridge.getSupport();
            bridgeInfo = " 已放桥块=" + simpleBridge.getPlacedCount()
                    + " 支撑块=" + (sup != null ? sup.getX() + "," + sup.getY() + "," + sup.getZ() : "?");
        }
        debug.log(name, "HEARTBEAT", "状态=" + state + " 位置=" + fmt(getLocation())
                + " 生命=" + String.format("%.1f", getHealth())
                + " 桥块=" + bridgeBlockCount() + " 潜行=" + body.isSneaking()
                + " 手持=" + ItemUtils.itemBrief(body.getHeldItem()) + " 武器=" + lastWeaponLabel
                + " 已开箱=" + chestTries + " 目标箱=" + (targetChest != null ? LocationUtils.blockKey(targetChest) : "无")
                + " 路径剩余=" + (walkPath != null ? walkPath.size() - walkIndex : 0)
                + " 挥击=" + attackCount + " 目标=" + targetInfo + bridgeInfo);
    }

    private static String fmt(Location loc) {
        if (loc == null) return "null";
        String w = loc.getWorld() == null ? "?" : loc.getWorld().getName();
        return w + "(" + String.format("%.2f,%.2f,%.2f", loc.getX(), loc.getY(), loc.getZ()) + ")";
    }

    public void noteAttacker(Player attacker) {
        if (attacker != null && attacker != bukkitPlayer) {
            revengeTarget = attacker;
            revengeUntilTick = ticks + 90L;
            if (state == BotState.COMBAT) nextAttackTick = Math.min(nextAttackTick, ticks + 3L);
        }
    }

    private boolean isKnockActive() { return Math.hypot(knockX, knockZ) > 0.04D; }

    /** Prevents ground movement from stepping straight off a ledge into void; slides along safe axis if available. */
    private double[] guardEdgeMove(Location self, double[] m) {
        if (!body.isOnGround() || (m[0] == 0.0D && m[1] == 0.0D)) return m;
        double len = Math.hypot(m[0], m[1]);
        if (len < 1e-4D) return m;
        if (BlockUtils.hasGroundAhead(self, m[0] / len, m[1] / len)) return m;
        if (Math.abs(m[0]) > 0.01D && BlockUtils.hasGroundAhead(self, Math.signum(m[0]), 0.0D)) {
            return new double[]{m[0], 0.0D};
        }
        if (Math.abs(m[1]) > 0.01D && BlockUtils.hasGroundAhead(self, 0.0D, Math.signum(m[1]))) {
            return new double[]{0.0D, m[1]};
        }
        if (ticks - lastEdgeStopLog >= 40L) {
            lastEdgeStopLog = ticks;
            debug.log(name, "VOID_EDGE_STOP", "前方落脚点无支撑方块，停步/沿安全轴向防滑下虚空 pos=" + fmt(self));
        }
        return new double[]{0.0D, 0.0D};
    }
    private long lastEdgeStopLog;

    /** Returns true ONLY if ground directly beneath/ahead of Bot (within 1.8m) has a solid landing tier near the drop bottom. */
    private boolean hasSolidLandingBelowDrop(Location self, Location targetLoc, double ux, double uz) {
        org.bukkit.World world = self.getWorld();
        if (world == null) return false;
        int minScanY = Math.max(1, (int) Math.floor(targetLoc.getY()) - 2);
        int startY = (int) Math.floor(self.getY()) - 2;
        double[] probes = {0.8D, 1.5D};
        for (double probe : probes) {
            int bx = (int) Math.floor(self.getX() + ux * probe);
            int bz = (int) Math.floor(self.getZ() + uz * probe);
            for (int by = startY; by >= minScanY; by--) {
                if (world.getBlockAt(bx, by, bz).getType().isSolid()
                        && BlockUtils.canFitPlayer(world, bx + 0.5D, by + 1.0D, bz + 0.5D)) {
                    return true; // real landing surface directly below our drop path
                }
            }
        }
        return false;
    }

    /** Receives the exact vanilla knockback vector from PlayerVelocityEvent and simulates it server-side. */
    public void applyVanillaKnockback(org.bukkit.util.Vector v) {
        if (v == null || Math.hypot(v.getX(), v.getZ()) < 0.05D) return; // never let zero vectors wipe direct knockback
        knockX = v.getX();
        knockZ = v.getZ();
        if (v.getY() > 0.0D) verticalVelocity = Math.max(verticalVelocity, v.getY());
        actions.setSneaking(body, false);
        body.setSneaking(false);
        debug.log(name, "KB_VELOCITY", "应用原版击退向量 vx=" + String.format("%.2f", v.getX())
                + " vy=" + String.format("%.2f", v.getY()) + " vz=" + String.format("%.2f", v.getZ())
                + " pos=" + fmt(getLocation()));
    }

    /** Directly writes horizontal/vertical knockback velocity into Bot physics. */
    public void applyDirectKnockback(double vx, double vy, double vz) {
        knockX = vx;
        knockZ = vz;
        verticalVelocity = Math.max(verticalVelocity, vy);
        actions.setSneaking(body, false);
        body.setSneaking(false);
        debug.log(name, "DIRECT_KB", "直接写入击退 vx=" + String.format("%.2f", vx)
                + " vy=" + String.format("%.2f", vy) + " vz=" + String.format("%.2f", vz)
                + " pos=" + fmt(getLocation()));
    }

    public void sendSpawnDataTo(Player viewer) { if (!removed && viewer != null) body.sendSpawnDataTo(viewer); }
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
    public int getBridgeBlocks() { return bridgeBlockCount(); }
    private int bridgeBlockCount() { return ItemUtils.countBridgeBlocks(bukkitPlayer.getInventory()); }
    boolean isEarlyAttacker() { return false; }
    public void markDeathCleanupPending() { deathCleanupPending = true; }
    public boolean isDeathCleanupPending() { return deathCleanupPending; }

    public void despawn() {
        if (removed) return;
        removed = true;
        debug.log(name, "DESPAWN", "移除假人，位置=" + fmt(getLocation()));
        body.setSneaking(false);
        body.setSprinting(false);
        body.setBaseAttackDamage(1.0D);
        body.removeFromWorld();
    }

    public String getStatusLine() {
        Location loc = getLocation();
        return ChatColor.GRAY + name + ChatColor.WHITE + " | 状态: " + ChatColor.YELLOW + state.getDisplayName()
                + ChatColor.WHITE + " | 生命: " + ChatColor.RED + Math.round(getHealth())
                + ChatColor.WHITE + " | 桥块: " + ChatColor.GREEN + bridgeBlockCount()
                + ChatColor.WHITE + " | 武器: " + ChatColor.AQUA + lastWeaponLabel
                + ChatColor.WHITE + " | 挥击: " + attackCount + " | 位置: "
                + loc.getBlockX() + "," + loc.getBlockY() + "," + loc.getBlockZ();
    }
}
