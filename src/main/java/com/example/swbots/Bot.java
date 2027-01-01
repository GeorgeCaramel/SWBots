package com.example.swbots;

import com.utils.BlockUtils;
import com.utils.LocationUtils;
import net.minecraft.server.v1_8_R3.DamageSource;
import net.minecraft.server.v1_8_R3.EntityEgg;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EntitySnowball;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityHeadRotation;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import net.minecraft.server.v1_8_R3.TileEntity;
import net.minecraft.server.v1_8_R3.TileEntityChest;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Chest;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * A single fake player and its AI state machine.
 *
 * <p>Behaviour profile (fair and natural, no cheats): on game start the bot
 * reacts after a short delay, searches for the nearest unlooted chest, opens
 * it and only then decides what to do. Blocks for bridging come from chests -
 * a bot without looted blocks cannot bridge. With a weapon and at least one
 * armor piece equipped it rolls the configured hunt chance to actively chase
 * nearby players; otherwise it bridges towards the mid island. It eats food
 * when hurt, throws snowballs/eggs for pressure, retreats when nearly dead
 * and fights whatever comes close. Bots compete with everyone, they never
 * share resources.</p>
 */
public final class Bot {

    /** LOOT, BRIDGE, COMBAT, HUNT and IDLE. */
    public enum BotState {
        LOOT("开箱"),
        BRIDGE("搭路"),
        COMBAT("战斗"),
        HUNT("追击"),
        IDLE("游走");

        private final String displayName;

        BotState(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    private static final double ENEMY_RANGE_SQUARED = 20.0D * 20.0D;
    private static final double HUNT_RANGE_SQUARED = 30.0D * 30.0D;
    private static final double ATTACK_RANGE_SQUARED = 3.4D * 3.4D;
    private static final double PROJECTILE_MIN_RANGE_SQUARED = 4.5D * 4.5D;
    private static final double PROJECTILE_MAX_RANGE_SQUARED = 14.0D * 14.0D;
    private static final double CHEST_SCAN_RANGE_SQUARED = 7.0D * 7.0D;
    private static final double CHEST_OPEN_RANGE_SQUARED = 1.6D * 1.6D;
    private static final int ATTACK_INTERVAL = 10;
    /** Portion of melee swings that deliberately miss (fair, human-like). */
    private static final double MISS_CHANCE = 0.30D;
    /** Reaction delay before the first attack on a newly acquired target. */
    private static final int REACTION_TICKS_MIN = 8;
    private static final int REACTION_TICKS_EXTRA = 8;
    private static final int PROJECTILE_INTERVAL = 30;
    private static final int CHEST_SCAN_INTERVAL = 10;
    /** Block radius of the chest scan around the bot. */
    private static final int CHEST_SCAN_RANGE = 7;
    /** Within ~4 blocks a bot prefers its sword; farther it keeps it away. */
    private static final double SWORD_ENGAGE_RANGE_SQUARED = 4.0D * 4.0D;
    /** Opening stage: at most this many bots may rush a nearby player. */
    private static final int EARLY_AGGRO_MAX_BOTS = 2;
    private static final double EARLY_AGGRO_CHANCE = 0.10D;
    private static final int EARLY_AGGRO_WINDOW_TICKS = 600;
    private static final double EARLY_AGGRO_RANGE_SQUARED = 6.0D * 6.0D;
    /** Blocks needed before the bot commits to bridging to the mid island. */
    private static final int MIN_BRIDGE_BLOCKS = 16;
    /** Ticks a chest stays ignored after the bot fails to reach it twice. */
    private static final int CHEST_IGNORE_TICKS = 1200;
    // Visible chest interaction: face -> open lid -> take -> close lid.
    private static final int PHASE_FACE_TICKS = 8;
    private static final int PHASE_OPEN_TICKS = 8;
    private static final int PHASE_TAKE_TICKS = 12;
    private static final int PHASE_CLOSE_TICKS = 6;
    private static final int STUCK_JUMP_TICKS = 25;
    private static final int BRIDGE_TIMEOUT = 400;
    private static final int HUNT_TIMEOUT = 300;
    private static final int HUNT_COOLDOWN = 600;
    private static final int EAT_TICKS = 20;
    private static final float EAT_HEALTH_BELOW = 12.0F;
    private static final float RETREAT_HEALTH_BELOW = 6.0F;
    private static final double KNOCKBACK_MIN_SPEED = 0.08D;
    private static final int KNOCKBACK_MIN_TICKS = 8;
    private static final double WALK_SPEED = 0.28D;
    private static final double BRIDGE_SPEED = 0.11D;
    private static final Material BRIDGE_MATERIAL = Material.SANDSTONE;

    private final SkyWarsBots plugin;
    private final BotManager manager;
    private final EntityPlayer npc;
    private final String name;
    private Location spawnLocation;
    private final Player bukkitPlayer;
    private final Random random;

    private HSkyWarsHook hook;
    private Object arena;
    private String arenaName;
    private Location arenaCenter;
    private String arenaState;
    private boolean gameStarted;

    private BotState state = BotState.IDLE;
    private Location targetChest;
    // Loot sequence phases: 0 approach, 1 face, 2 open, 3 take, 4 close.
    private int lootPhase;
    private int phaseTicks;
    private double lastProgressX;
    private double lastProgressZ;
    private int stuckTicks;
    private int lootStuckCount;
    /** Chests the bot temporarily gave up on (key "x,y,z" -> tick until). */
    private final Map<String, Integer> ignoredChests = new HashMap<String, Integer>();
    private String combatTargetName;
    private int reactionTicks;
    // Staged, randomized loot actions: {slot, kind} (0 equip, 1 block, 2 projectile, 3 food).
    private java.util.List<int[]> takePlan;
    private int takePlanIndex;
    private int takeActionDelay;
    private int takeCount;
    private InventoryView openChestView;
    private Location bridgeGoal;
    private Location wanderGoal;
    /** Perpendicular waypoint used to walk around obstacles en route. */
    private Location detourGoal;
    private int detourTicks;
    /** null = not rolled yet; TRUE = claimed an opening-rush slot; FALSE = denied. */
    private Boolean earlyAggression;
    private String huntTargetName;
    private net.minecraft.server.v1_8_R3.ItemStack heldSword;
    private Material bridgeBlockMaterial = BRIDGE_MATERIAL;
    private int ticks;
    private int stateTicks;
    private int bridgeTicks;
    private int huntTicks;
    private int idleDeadline = 100;
    private int attackCooldown;
    private int projectileCooldown;
    private int nextChestScan;
    private int eatTicks;
    private int huntCooldown;
    // Simplified but faithful Minecraft physics state. Fake players are not
    // ticked by the world, so gravity, collision and knockback are integrated
    // here: velY follows vanilla gravity (0.08 per tick, 0.98 drag, -3.92
    // terminal), horizontal movement is collision-checked (no wall clipping),
    // and knockback arrives via the damage event handler.
    private double velX;
    private double velY;
    private double velZ;
    private int kbTicks;
    private boolean onGround;
    private boolean wantSneak;
    private int foodCount;
    private int projectileCount;
    private int bridgeBlocks;
    private boolean removed;

    Bot(SkyWarsBots plugin, BotManager manager, EntityPlayer npc,
        String name, Location spawnLocation) {
        this.plugin = plugin;
        this.manager = manager;
        this.npc = npc;
        this.name = name;
        this.spawnLocation = spawnLocation.clone();
        this.bukkitPlayer = (Player) npc.getBukkitEntity();
        this.random = new Random();

        npc.setHealth(20.0F);
    }

    /**
     * Marks this bot as a participant of an HSkyWars arena. Before the arena
     * reaches INGAME the bot stays still inside its glass cage.
     *
     * @param assignedSpawn the cage/spawn location HSkyWars assigned to this
     *                      bot ({@code HData ARENA_SPAWN}); the bot is placed
     *                      there directly because it has no client to confirm
     *                      a normal teleport.
     */
    public void bindArena(HSkyWarsHook hook, Object arena, String arenaName,
                          Location center, Location assignedSpawn) {
        this.hook = hook;
        this.arena = arena;
        this.arenaName = arenaName;
        this.arenaCenter = center == null ? null : center.clone();
        this.arenaState = hook.state(arena);
        this.gameStarted = "INGAME".equals(this.arenaState);
        this.state = BotState.IDLE;
        this.stateTicks = 0;
        this.targetChest = null;
        this.bridgeGoal = null;
        this.wanderGoal = null;
        if (assignedSpawn != null && assignedSpawn.getWorld() != null) {
            this.spawnLocation = assignedSpawn.clone();
            Location current = getLocation();
            if (!assignedSpawn.getWorld().equals(current.getWorld())
                    || LocationUtils.distanceSquared(current, assignedSpawn) > 4.0D) {
                FakePlayerFactory.teleport(npc, assignedSpawn);
            }
        }
    }

    /** Called once per server tick by {@link BotManager}. */
    public void tick() {
        if (!isAlive()) {
            manager.onBotDeath(this);
            return;
        }

        ticks++;
        if (attackCooldown > 0) {
            attackCooldown--;
        }
        if (projectileCooldown > 0) {
            projectileCooldown--;
        }
        if (huntCooldown > 0) {
            huntCooldown--;
        }

        if (arena != null) {
            if (ticks % 5 == 0) {
                arenaState = hook.state(arena);
            }
            if (!"INGAME".equals(arenaState)) {
                // Waiting for the countdown: stay in the cage and do nothing.
                npc.setSneaking(false);
                if ("WAITTING".equals(arenaState)) {
                    manager.onArenaWaiting(arenaName);
                }
                return;
            }
            if (!gameStarted) {
                onGameStarted();
            }
            if (ticks % 20 == 0 && !hook.isMember(arena, bukkitPlayer)) {
                manager.onBotLeftArena(this);
                return;
            }
        }

        // ---- Physics (fake players are not ticked by the world) ----
        // Adopt any velocity the damage system wrote directly onto the entity
        // (belt and braces in addition to the damage-event knockback).
        if (kbTicks <= 0) {
            double motX = npc.motX;
            double motY = npc.motY;
            double motZ = npc.motZ;
            if (Math.abs(motY) > 0.05D
                    || Math.sqrt(motX * motX + motZ * motZ) > KNOCKBACK_MIN_SPEED) {
                velX = motX;
                velY = motY;
                velZ = motZ;
                kbTicks = KNOCKBACK_MIN_TICKS;
                npc.setSneaking(false);
            }
        }
        npc.motX = 0.0D;
        npc.motY = 0.0D;
        npc.motZ = 0.0D;

        if (kbTicks > 0) {
            integrateKnockback();
            if (!isAlive()) {
                manager.onBotDeath(this);
            }
            return;
        }
        applyGravityAndVoid();
        if (!isAlive()) {
            manager.onBotDeath(this);
            return;
        }

        eatTick();
        if (eatTicks > 0) {
            return;
        }

        stateTicks++;

        EntityPlayer enemy = findNearestEnemy(ENEMY_RANGE_SQUARED);
        if (enemy != null && canEngage(enemy)) {
            maybeStartEating(enemy);
            if (eatTicks > 0) {
                return;
            }
            if (state != BotState.COMBAT) {
                enterState(BotState.COMBAT);
            }
            combatTick(enemy);
            return;
        }

        if (state == BotState.COMBAT) {
            enterState(BotState.IDLE);
        }

        // Self-preservation: without a weapon (and without an opening-rush
        // slot) a bot close to an enemy runs for its island instead of
        // standing there as a free kill.
        if (gameStarted && enemy != null && !ownsWeapon() && !hasWeapon()
                && LocationUtils.distanceSquared(getLocation(), getBukkitLocation(enemy)) < 36.0D) {
            retreatFrom(getBukkitLocation(enemy));
            return;
        }

        switch (state) {
            case LOOT:
                lootTick();
                break;
            case BRIDGE:
                bridgeTick();
                break;
            case HUNT:
                huntTick();
                break;
            case IDLE:
                idleTick();
                break;
            default:
                enterState(BotState.IDLE);
                break;
        }

        // Stuck rescue: when the AI wants to move but the bot has not made
        // progress for a while (blocked by a step, chest corner, ...), hop
        // like a player would to get over the obstacle.
        boolean wantsMovement = (state == BotState.LOOT && lootPhase == 0)
                || state == BotState.HUNT || state == BotState.COMBAT;
        Location current = getLocation();
        if (wantsMovement
                && Math.abs(current.getX() - lastProgressX) < 0.05D
                && Math.abs(current.getZ() - lastProgressZ) < 0.05D) {
            stuckTicks++;
            if (stuckTicks >= STUCK_JUMP_TICKS && onGround) {
                velY = 0.42D;
                onGround = false;
                stuckTicks = 0;
                if (state == BotState.LOOT && lootPhase == 0) {
                    lootStuckCount++;
                    if (lootStuckCount == 1) {
                        // First blockage: plan a perpendicular detour around
                        // the obstacle instead of giving up right away.
                        startDetour(chestTargetCenter());
                    } else if (lootStuckCount >= 2) {
                        // Still unreachable after the detour: give up on
                        // this chest for a while and pick another.
                        ignoreCurrentChest();
                        return;
                    }
                }
            }
        } else {
            stuckTicks = 0;
        }
        lastProgressX = current.getX();
        lastProgressZ = current.getZ();
    }

    private void onGameStarted() {
        gameStarted = true;
        enterState(BotState.IDLE);
        // Short reaction delay before the first chest scan keeps the opening
        // natural instead of frame-perfect.
        idleDeadline = 15 + random.nextInt(35);
        targetChest = null;
        bridgeGoal = null;
        wanderGoal = null;
        detourGoal = null;
        detourTicks = 0;
        earlyAggression = null;
        nextChestScan = 0;
        attackCooldown = 0;
        manager.onArenaGameStarted(this);
        // HSkyWars teleports everyone to their island spawn at game start; a
        // fake player has no client to apply that teleport, so re-sync here.
        if (hook != null) {
            Location assigned = hook.getAssignedSpawn(arena, bukkitPlayer);
            if (assigned != null && assigned.getWorld() != null) {
                this.spawnLocation = assigned.clone();
                FakePlayerFactory.teleport(npc, assigned);
            }
        }
        Location location = getLocation();
        if (location.getWorld() != null && location.getY() > 0.5D) {
            this.spawnLocation = location.clone();
        }
    }

    // ------------------------------------------------------------------
    // Physics: gravity, collision, knockback, void death
    // ------------------------------------------------------------------

    /**
     * Called by {@link BotManager} when something damages this bot. Applies
     * vanilla-style knockback (direction away from the attacker, ~0.45
     * horizontal, 0.4 up) to the bot's own physics velocity. NMS knockback
     * only reaches real clients through a velocity packet, so without this
     * fake players would never visibly take knockback.
     */
    public void applyKnockback(double dirX, double dirY, double dirZ) {
        velX = dirX;
        velZ = dirZ;
        velY = Math.min(0.4D, Math.max(velY, 0.0D) + Math.max(dirY, 0.0D));
        if (velY < 0.4D) {
            velY = 0.4D;
        }
        kbTicks = KNOCKBACK_MIN_TICKS;
        wantSneak = false;
        eatTicks = 0;
        npc.setSneaking(false);
    }

    /** Vanilla gravity: 0.08/tick with 0.98 drag, -3.92 terminal velocity. */
    private void applyGravityAndVoid() {
        escapeIfInsideBlock();
        velY = (velY - 0.08D) * 0.98D;
        if (velY < -3.92D) {
            velY = -3.92D;
        }
        double nextY = npc.locY + velY;
        World world = npc.getWorld().getWorld();
        int bx = (int) Math.floor(npc.locX);
        int bz = (int) Math.floor(npc.locZ);

        if (velY <= 0.0D) {
            int floorY = (int) Math.floor(nextY);
            Block feet = world.getBlockAt(bx, floorY, bz);
            if (feet.getType().isSolid() && nextY < floorY + 1.0D) {
                // Land on top of the block.
                nextY = floorY + 1.0D;
                velY = 0.0D;
                onGround = true;
            } else {
                onGround = false;
            }
        } else {
            // Rising (auto-jump/knockback): stop at the ceiling.
            int headY = (int) Math.floor(nextY + 1.8D);
            Block head = world.getBlockAt(bx, headY, bz);
            if (head.getType().isSolid()) {
                velY = 0.0D;
                nextY = npc.locY;
            }
            onGround = false;
        }
        npc.setPosition(npc.locX, nextY, npc.locZ);
        if (nextY < 0.0D) {
            // Vanilla void: die instead of hovering below the islands.
            voidKill();
        }
    }

    /**
     * De-stuck: if the body somehow ends up inside solid blocks (rare push
     * into geometry), hop until the head clears, like a player suffocating
     * free - bots never stay buried in walls.
     */
    private void escapeIfInsideBlock() {
        if (!BlockUtils.canStandAt(npc.getWorld().getWorld(),
                npc.locX, npc.locY, npc.locZ) && onGround) {
            velY = 0.42D;
            onGround = false;
        }
    }

    /**
     * Integrates hit knockback: push with collision, gravity and landing.
     * The AI is paused while the bot is being knocked around, like a player
     * being comboed.
     */
    private void integrateKnockback() {
        kbTicks--;
        velY = (velY - 0.08D) * 0.98D;
        if (velY < -3.92D) {
            velY = -3.92D;
        }
        double nextX = npc.locX + velX;
        double nextY = npc.locY + velY;
        double nextZ = npc.locZ + velZ;

        if (!BlockUtils.canStandAt(npc.getWorld().getWorld(), nextX, npc.locY, nextZ)) {
            // Knocked into a wall: keep the vertical part only.
            velX = 0.0D;
            velZ = 0.0D;
            nextX = npc.locX;
            nextZ = npc.locZ;
        }
        if (velY > 0.0D) {
            // Knocked upwards: stop at the ceiling, never clip into blocks.
            int headY = (int) Math.floor(nextY + 1.8D);
            Block head = npc.getWorld().getWorld().getBlockAt(
                    (int) Math.floor(nextX), headY, (int) Math.floor(nextZ));
            if (head.getType().isSolid()) {
                velY = 0.0D;
                nextY = npc.locY;
            }
        }
        if (velY < 0.0D) {
            int floorY = (int) Math.floor(nextY);
            Block feet = npc.getWorld().getWorld().getBlockAt(
                    (int) Math.floor(nextX), floorY, (int) Math.floor(nextZ));
            if (feet.getType().isSolid() && nextY < floorY + 1.0D) {
                nextY = floorY + 1.0D;
                velY = 0.0D;
                velX *= 0.5D;
                velZ *= 0.5D;
            }
        }
        npc.setPosition(nextX, nextY, nextZ);
        velX *= 0.91D;
        velZ *= 0.91D;
        if (kbTicks <= 0 && velY <= 0.0D
                && Math.abs(velX) + Math.abs(velZ) < 0.05D) {
            kbTicks = 0;
            velX = 0.0D;
            velZ = 0.0D;
        }
        if (nextY < 0.0D) {
            voidKill();
        }
    }

    /** Normal void death: damage the entity so HSkyWars handles the kill. */
    private void voidKill() {
        if (npc.dead) {
            return;
        }
        try {
            npc.damageEntity(DamageSource.OUT_OF_WORLD, 1000.0F);
        } catch (Throwable throwable) {
            // Fall back to removing the bot through the manager cleanup path.
            npc.setHealth(0.0F);
            npc.dead = true;
        }
    }

    /** Eats looted food when hurt and no enemy is within melee range. */
    private void maybeStartEating(EntityPlayer enemy) {
        if (eatTicks > 0 || kbTicks > 0 || foodCount <= 0) {
            return;
        }
        if (getHealth() > EAT_HEALTH_BELOW) {
            return;
        }
        if (enemy != null
                && LocationUtils.distanceSquared(getLocation(), getBukkitLocation(enemy))
                <= ATTACK_RANGE_SQUARED) {
            return; // never stand still inside a melee trade
        }
        eatTicks = EAT_TICKS;
        npc.setSneaking(false);
    }

    private void eatTick() {
        if (eatTicks <= 0) {
            return;
        }
        eatTicks--;
        if (eatTicks == 0) {
            if (foodCount > 0 && getHealth() < 20.0F) {
                foodCount--;
                npc.setHealth(Math.min(20.0F, getHealth() + 4.0F));
            }
        }
    }

    // ------------------------------------------------------------------
    // State helpers
    // ------------------------------------------------------------------

    /** Basic gear = a weapon plus at least one armor piece. */
    private boolean hasBasicGear() {
        if (!hasWeapon()) {
            return false;
        }
        for (int slot = 1; slot <= 4; slot++) {
            if (getEquippedNms(slot) != null) {
                return true;
            }
        }
        return false;
    }

    private boolean hasWeapon() {
        net.minecraft.server.v1_8_R3.ItemStack held = npc.getEquipment(0);
        if (held == null) {
            return false;
        }
        ItemStack bukkitItem = CraftItemStack.asBukkitCopy(held);
        if (bukkitItem == null) {
            return false;
        }
        String material = bukkitItem.getType().name();
        return material.endsWith("_SWORD") || material.endsWith("_AXE");
    }

    /** The bot looted a weapon at some point (it may currently be put away). */
    private boolean ownsWeapon() {
        return heldSword != null;
    }

    /**
     * Armed bots always engage. Unarmed bots only fight during the opening
     * stage, and only after claiming one of the two opening-rush slots with a
     * 10% roll - the rest keep looting or run instead.
     */
    private boolean canEngage(EntityPlayer enemy) {
        if (ownsWeapon() || hasWeapon() || state == BotState.COMBAT) {
            return true;
        }
        return rollEarlyAggression(enemy);
    }

    /**
     * Opening stage rush: when an unarmed bot gets close to a player during
     * the first seconds of a game, it rolls once for a 10% chance to attack.
     * At most {@value #EARLY_AGGRO_MAX_BOTS} bots per game may claim a slot.
     */
    private boolean rollEarlyAggression(EntityPlayer enemy) {
        if (earlyAggression != null) {
            return earlyAggression.booleanValue();
        }
        if (!gameStarted || ticks > EARLY_AGGRO_WINDOW_TICKS) {
            earlyAggression = Boolean.FALSE;
            return false;
        }
        if (LocationUtils.distanceSquared(getLocation(), getBukkitLocation(enemy))
                > EARLY_AGGRO_RANGE_SQUARED) {
            return false; // not close yet; roll once it actually is
        }
        earlyAggression = Boolean.FALSE;
        if (random.nextDouble() >= EARLY_AGGRO_CHANCE) {
            return false;
        }
        if (manager.claimEarlyAttacker()) {
            earlyAggression = Boolean.TRUE;
            plugin.getLogger().info("[Bot] " + name + " 获得开局突袭名额（10% 概率触发），主动攻击附近玩家。");
            return true;
        }
        return false;
    }

    boolean isEarlyAttacker() {
        return earlyAggression == Boolean.TRUE;
    }

    /**
     * Rolls the hunt chance once at a decision point. A geared bot that rolls
     * the configured probability starts chasing the nearest player within
     * hunt range; the cooldown prevents repeated rolls every tick.
     */
    private boolean rollHunt() {
        if (huntCooldown > 0 || !hasBasicGear()) {
            return false;
        }
        if (random.nextDouble() >= manager.settings().huntChance) {
            return false;
        }
        EntityPlayer enemy = findNearestEnemy(HUNT_RANGE_SQUARED);
        if (enemy == null) {
            return false;
        }
        huntTargetName = enemy.getName();
        huntTicks = 0;
        huntCooldown = HUNT_COOLDOWN;
        enterState(BotState.HUNT);
        return true;
    }

    private void enterState(BotState newState) {
        boolean leavingBridge = state == BotState.BRIDGE && newState != BotState.BRIDGE;
        state = newState;
        stateTicks = 0;
        if (newState != BotState.BRIDGE) {
            bridgeGoal = null;
            bridgeTicks = 0;
            wantSneak = false;
            npc.setSneaking(false);
        }
        if (newState == BotState.IDLE) {
            targetChest = null;
            lootPhase = 0;
            phaseTicks = 0;
            idleDeadline = 60;
            detourGoal = null;
            detourTicks = 0;
            lootStuckCount = 0;
            // Coming out of a fight: weapon back in hand.
            if (heldSword != null && !isSwordNms(getEquippedNms(0))) {
                npc.inventory.setItem(0, heldSword);
                broadcastEquipment(0);
            }
        }
        if (leavingBridge) {
            // Put the sword back in hand (or nothing at all).
            npc.inventory.setItem(0, heldSword);
            broadcastEquipment(0);
        }
    }

    // ------------------------------------------------------------------
    // LOOT
    // ------------------------------------------------------------------

    private void lootTick() {
        npc.setSneaking(false);
        if (targetChest == null || !BlockUtils.isChest(targetChest.getBlock())
                || manager.isLooted(targetChest)) {
            abortLootSequence();
            return;
        }

        Location chestCenter = targetChest.clone().add(0.5D, 0.5D, 0.5D);
        Location self = getLocation();
        switch (lootPhase) {
            case 0: // approach: walk to the chest (detour first if blocked)
                boolean inReach = LocationUtils.horizontalDistanceSquared(self, chestCenter) <= 2.56D
                        && Math.abs(self.getY() - targetChest.getY()) <= 2.5D;
                if (inReach) {
                    detourGoal = null;
                    lootPhase = 1;
                    phaseTicks = 6 + random.nextInt(6);
                } else if (detourGoal != null) {
                    // Route planning: walk around the obstacle that blocked
                    // the direct path, then head back to the chest.
                    moveTowards(detourGoal, WALK_SPEED);
                    detourTicks--;
                    if (detourTicks <= 0
                            || LocationUtils.horizontalDistanceSquared(self, detourGoal) < 1.0D) {
                        detourGoal = null;
                    }
                } else {
                    moveTowards(chestCenter, WALK_SPEED);
                }
                break;
            case 1: // face the chest (head turn + pitch), then open it
                faceChest(chestCenter);
                phaseTicks--;
                if (phaseTicks <= 0) {
                    lootPhase = 2;
                    phaseTicks = 6 + random.nextInt(6);
                    openChestForLoot(targetChest.getBlock());
                    broadcast(new PacketPlayOutAnimation(npc, 0));
                }
                break;
            case 2: // lid opening / chest just opened, eyes on the contents
                faceChest(chestCenter);
                phaseTicks--;
                if (phaseTicks <= 0) {
                    lootPhase = 3;
                    phaseTicks = 14 + random.nextInt(14);
                    buildTakePlan();
                }
                break;
            case 3: // stage the loot one action at a time with random pacing
                faceChest(chestCenter);
                phaseTicks--;
                if (takePlan != null && takePlanIndex < takePlan.size()) {
                    if (takeActionDelay <= 0) {
                        executeTakeAction(takePlan.get(takePlanIndex++));
                        takeActionDelay = 1 + random.nextInt(3);
                    } else {
                        takeActionDelay--;
                    }
                    return;
                }
                if (phaseTicks <= 0) {
                    flushTakePlan();
                    manager.markLooted(targetChest);
                    lootPhase = 4;
                    phaseTicks = 4 + random.nextInt(6);
                }
                break;
            case 4: // close the lid / GUI, then decide what to do next
                faceChest(chestCenter);
                phaseTicks--;
                if (phaseTicks <= 0) {
                    closeChestAfterLoot();
                    plugin.getLogger().info("[Bot] " + name + " 关闭箱子 ("
                            + LocationUtils.blockKey(targetChest) + ")，共取得 " + takeCount + " 件物品。");
                    finishLoot();
                }
                break;
            default:
                lootPhase = 0;
                phaseTicks = 0;
                break;
        }
    }

    private void faceChest(Location chestCenter) {
        setRotation(LocationUtils.yawTowards(chestCenter.getX() - npc.locX,
                chestCenter.getZ() - npc.locZ), 0.0F);
        lookAt(chestCenter);
        broadcastHeadRotation();
    }

    /**
     * Mimics a real player's right-click on the chest. HSkyWars fills chests
     * lazily inside its PlayerInteractEvent handler (ChestGame.refill), so
     * without this event the bot would always see an empty chest - and mark
     * it looted, leaving it empty for everyone.
     */
    private void openChestForLoot(Block block) {
        takePlan = null;
        takePlanIndex = 0;
        takeCount = 0;
        try {
            // 1) Let HSkyWars roll and fill this chest like for a real player.
            Bukkit.getPluginManager().callEvent(new PlayerInteractEvent(
                    bukkitPlayer, Action.RIGHT_CLICK_BLOCK,
                    new ItemStack(Material.AIR), block, BlockFace.UP));
            // 2) Real chest lid animation.
            startChestLid(block, true);
            // 3) Open the actual container view (fires InventoryOpenEvent).
            if (block.getState() instanceof Chest) {
                openChestView = bukkitPlayer.openInventory(
                        ((Chest) block.getState()).getInventory());
            }
        } catch (Throwable throwable) {
            plugin.getLogger().warning("[Bot] " + name + " 开箱交互异常: " + throwable);
        }
    }

    private void startChestLid(Block block, boolean open) {
        try {
            TileEntity tile = ((CraftWorld) block.getWorld())
                    .getTileEntityAt(block.getX(), block.getY(), block.getZ());
            if (tile instanceof TileEntityChest) {
                if (open) {
                    ((TileEntityChest) tile).startOpen(npc);
                } else {
                    ((TileEntityChest) tile).closeContainer(npc);
                }
            }
        } catch (Throwable throwable) {
            // The lid animation is cosmetic; never break the loot flow.
        }
    }

    private void closeChestAfterLoot() {
        try {
            if (openChestView != null) {
                bukkitPlayer.closeInventory();
                openChestView = null;
            }
        } catch (Throwable throwable) {
            openChestView = null;
        }
        if (targetChest != null) {
            startChestLid(targetChest.getBlock(), false);
        }
    }

    /** Builds the staged loot actions: weapon first, then armor, then items. */
    private void buildTakePlan() {
        takePlan = new java.util.ArrayList<int[]>();
        takePlanIndex = 0;
        takeActionDelay = 0;
        Block block = targetChest.getBlock();
        if (!BlockUtils.isChest(block) || !(block.getState() instanceof Chest)) {
            return;
        }
        Chest chest = (Chest) block.getState();
        Inventory inventory = chest.getInventory();
        for (int slot = 0; slot < inventory.getSize(); slot++) {
            ItemStack item = inventory.getItem(slot);
            if (item == null) {
                continue;
            }
            Material type = item.getType();
            int slotId = equipmentSlot(type);
            if (slotId >= 0 && isBetter(type, slotId)) {
                takePlan.add(new int[]{slot, 0});
            } else if (isBridgeBlock(type)) {
                takePlan.add(new int[]{slot, 1});
            } else if (isProjectile(type)) {
                takePlan.add(new int[]{slot, 2});
            } else if (isFood(type)) {
                takePlan.add(new int[]{slot, 3});
            }
            // Everything else (pearls, potions, bows, ...) stays in the chest.
        }
        // Sort: equipped gear first (held weapon, then armor), then items.
        java.util.Collections.sort(takePlan, new java.util.Comparator<int[]>() {
            @Override
            public int compare(int[] a, int[] b) {
                if (a[1] != b[1]) {
                    return a[1] - b[1];
                }
                return a[0] - b[0];
            }
        });
    }

    /** Executes one staged loot action against the current chest contents. */
    private void executeTakeAction(int[] action) {
        Block block = targetChest.getBlock();
        if (!BlockUtils.isChest(block) || !(block.getState() instanceof Chest)) {
            return;
        }
        Chest chest = (Chest) block.getState();
        Inventory inventory = chest.getInventory();
        int slot = action[0];
        ItemStack item = inventory.getItem(slot);
        if (item == null) {
            return;
        }
        Material type = item.getType();
        switch (action[1]) {
            case 0: // equip if still better than what we wear
                int targetSlot = equipmentSlot(type);
                if (isBetter(type, targetSlot)) {
                    ItemStack replaced = getEquippedItem(targetSlot);
                    net.minecraft.server.v1_8_R3.ItemStack nmsCopy =
                            CraftItemStack.asNMSCopy(item);
                    setEquipped(targetSlot, nmsCopy);
                    if (targetSlot == 0) {
                        heldSword = nmsCopy;
                    }
                    broadcastEquipment(targetSlot);
                    if (replaced != null && replaced.getType() != Material.AIR) {
                        inventory.setItem(slot, replaced);
                    } else {
                        inventory.setItem(slot, null);
                    }
                    takeCount++;
                }
                break;
            case 1:
                bridgeBlocks = Math.min(bridgeBlocks + item.getAmount(), 512);
                bridgeBlockMaterial = type;
                takeCount += item.getAmount();
                inventory.setItem(slot, null);
                break;
            case 2:
                projectileCount += item.getAmount();
                takeCount += item.getAmount();
                inventory.setItem(slot, null);
                break;
            default:
                foodCount += item.getAmount();
                takeCount += item.getAmount();
                inventory.setItem(slot, null);
                break;
        }
    }

    /** Transfers anything left in the plan (guarantees the chest is emptied). */
    private void flushTakePlan() {
        if (takePlan == null) {
            return;
        }
        while (takePlanIndex < takePlan.size()) {
            executeTakeAction(takePlan.get(takePlanIndex++));
        }
        takePlan = null;
    }

    private void abortLootSequence() {
        closeChestAfterLoot();
        takePlan = null;
        targetChest = null;
        lootPhase = 0;
        phaseTicks = 0;
        detourGoal = null;
        detourTicks = 0;
        lootStuckCount = 0;
        if (rollHunt()) {
            return;
        }
        enterState(canBridge() && bridgeBlocks >= MIN_BRIDGE_BLOCKS
                ? BotState.BRIDGE : BotState.IDLE);
    }

    private void finishLoot() {
        targetChest = null;
        lootPhase = 0;
        phaseTicks = 0;
        takePlan = null;
        detourGoal = null;
        detourTicks = 0;
        enterState(BotState.IDLE);
        // Decide the next move (next chest / bridge / hunt) promptly.
        idleDeadline = 10;
    }

    private Location findNearestChest() {
        World world = npc.getWorld().getWorld();
        Location self = getLocation();
        int centerX = self.getBlockX();
        int centerY = self.getBlockY();
        int centerZ = self.getBlockZ();

        Location best = null;
        double bestDistance = CHEST_SCAN_RANGE_SQUARED;
        int range = CHEST_SCAN_RANGE;

        for (int dx = -range; dx <= range; dx++) {
            for (int dz = -range; dz <= range; dz++) {
                for (int dy = -6; dy <= 6; dy++) {
                    Block block = world.getBlockAt(centerX + dx, centerY + dy, centerZ + dz);
                    if (!BlockUtils.isChest(block)) {
                        continue;
                    }
                    Location chestLocation = block.getLocation();
                    if (manager.isLooted(chestLocation)) {
                        continue;
                    }
                    Integer ignoredUntil = ignoredChests.get(LocationUtils.blockKey(chestLocation));
                    if (ignoredUntil != null) {
                        if (ticks < ignoredUntil) {
                            continue;
                        }
                        ignoredChests.remove(LocationUtils.blockKey(chestLocation));
                    }
                    double distance = LocationUtils.distanceSquared(self,
                            chestLocation.clone().add(0.5D, 0.5D, 0.5D));
                    if (distance <= bestDistance) {
                        bestDistance = distance;
                        best = chestLocation;
                    }
                }
            }
        }
        return best;
    }

    /** Gives up on the current chest for a while (unreachable terrain). */
    private void ignoreCurrentChest() {
        if (targetChest != null) {
            ignoredChests.put(LocationUtils.blockKey(targetChest), ticks + CHEST_IGNORE_TICKS);
            if (ignoredChests.size() > 64) {
                ignoredChests.clear();
            }
            plugin.getLogger().info("[Bot] " + name + " 暂时放弃无法到达的箱子 ("
                    + LocationUtils.blockKey(targetChest) + ")。");
        }
        targetChest = null;
        lootPhase = 0;
        phaseTicks = 0;
        lootStuckCount = 0;
        detourGoal = null;
        detourTicks = 0;
        enterState(BotState.IDLE);
    }

    private Location chestTargetCenter() {
        return targetChest == null ? getLocation()
                : targetChest.clone().add(0.5D, 0.5D, 0.5D);
    }

    /**
     * Route planning around an obstacle: step sideways perpendicular to the
     * chest direction for a few blocks, then walk back to the chest.
     */
    private void startDetour(Location chestCenter) {
        Location self = getLocation();
        double dx = chestCenter.getX() - self.getX();
        double dz = chestCenter.getZ() - self.getZ();
        double length = Math.sqrt(dx * dx + dz * dz);
        if (length < 0.001D) {
            return;
        }
        double side = random.nextBoolean() ? 1.0D : -1.0D;
        detourGoal = new Location(self.getWorld(),
                self.getX() + (-dz / length) * 4.0D * side,
                self.getY(),
                self.getZ() + (dx / length) * 4.0D * side);
        detourTicks = 40;
    }

    /**
     * Takes useful loot while the lid is open: better armor/weapon is equipped
     * (replaced piece stays), blocks feed the bridging supply, projectiles and
     * food go into the personal stock. Everything else is left for others.
     */
    private void lootChestContents() {
        if (targetChest == null) {
            return;
        }
        boolean nearMid = isNearMidIsland(targetChest);
        int takenCount = 0;
        Block block = targetChest.getBlock();
        if (BlockUtils.isChest(block) && block.getState() instanceof Chest) {
            Chest chest = (Chest) block.getState();
            Inventory inventory = chest.getInventory();
            for (int slot = 0; slot < inventory.getSize(); slot++) {
                ItemStack item = inventory.getItem(slot);
                if (item == null) {
                    continue;
                }
                Material type = item.getType();
                int slotId = equipmentSlot(type);
                if (slotId >= 0) {
                    if (isBetter(type, slotId)) {
                        takenCount++;
                        ItemStack replaced = getEquippedItem(slotId);
                        net.minecraft.server.v1_8_R3.ItemStack nmsCopy =
                                CraftItemStack.asNMSCopy(item);
                        setEquipped(slotId, nmsCopy);
                        if (slotId == 0) {
                            heldSword = nmsCopy;
                        }
                        broadcastEquipment(slotId);
                        if (replaced != null && replaced.getType() != Material.AIR) {
                            inventory.setItem(slot, replaced);
                        } else {
                            inventory.setItem(slot, null);
                        }
                    }
                } else if (isBridgeBlock(type)) {
                    bridgeBlocks = Math.min(bridgeBlocks + item.getAmount(), 512);
                    bridgeBlockMaterial = type;
                    takenCount += item.getAmount();
                    inventory.setItem(slot, null);
                } else if (isProjectile(type)) {
                    projectileCount += item.getAmount();
                    takenCount += item.getAmount();
                    inventory.setItem(slot, null);
                } else if (isFood(type)) {
                    foodCount += item.getAmount();
                    takenCount += item.getAmount();
                    inventory.setItem(slot, null);
                }
                // Anything else (pearls, potions, bows, ...) stays in the chest.
            }
        }
        plugin.getLogger().info("[Bot] " + name + " 已打开箱子 ("
                + LocationUtils.blockKey(targetChest) + ") 并取得 " + takenCount + " 件物品。");
        if (nearMid) {
            // Just took mid-island gear: worth another aggression roll.
            rollHunt();
        }
    }

    private boolean isNearMidIsland(Location chest) {
        Location center = arenaCenter;
        if (center == null || center.getWorld() == null
                || !center.getWorld().equals(chest.getWorld())) {
            return false;
        }
        return LocationUtils.horizontalDistanceSquared(chest, center) <= 24.0D * 24.0D;
    }

    private static boolean isBridgeBlock(Material type) {
        if (!type.isBlock()) {
            return false;
        }
        String name = type.name();
        return !name.contains("CHEST") && !name.contains("SIGN");
    }

    private static boolean isProjectile(Material type) {
        return type == Material.SNOW_BALL || type == Material.EGG;
    }

    private static boolean isFood(Material type) {
        String name = type.name();
        if (name.endsWith("_FISH")) {
            return true;
        }
        return name.equals("COOKED_BEEF") || name.equals("PORK") || name.equals("GRILLED_PORK")
                || name.equals("COOKED_CHICKEN") || name.equals("RAW_CHICKEN")
                || name.equals("BREAD") || name.equals("APPLE") || name.equals("GOLDEN_APPLE")
                || name.equals("CARROT_ITEM") || name.equals("POTATO_ITEM")
                || name.equals("BAKED_POTATO") || name.equals("MELON") || name.equals("COOKIE")
                || name.equals("ROTTEN_FLESH");
    }

    private static int equipmentSlot(Material material) {
        String name = material.name();
        if (name.endsWith("_HELMET")) {
            return 4;
        }
        if (name.endsWith("_CHESTPLATE")) {
            return 3;
        }
        if (name.endsWith("_LEGGINGS")) {
            return 2;
        }
        if (name.endsWith("_BOOTS")) {
            return 1;
        }
        if (name.endsWith("_SWORD")) {
            return 0;
        }
        return -1;
    }

    private static int tier(Material material) {
        String name = material.name();
        if (name.startsWith("DIAMOND_")) {
            return 4;
        }
        if (name.startsWith("IRON_")) {
            return 3;
        }
        if (name.startsWith("CHAINMAIL_")) {
            return 2;
        }
        if (name.startsWith("GOLD_") || name.startsWith("STONE_")) {
            return 1;
        }
        if (name.startsWith("LEATHER_") || name.startsWith("WOOD_")) {
            return 0;
        }
        return -1;
    }

    private boolean isBetter(Material candidate, int clientSlot) {
        int candidateTier = tier(candidate);
        if (candidateTier < 0) {
            return false;
        }
        net.minecraft.server.v1_8_R3.ItemStack current = getEquippedNms(clientSlot);
        int currentTier = -1;
        if (current != null) {
            ItemStack bukkitItem = CraftItemStack.asBukkitCopy(current);
            if (bukkitItem != null) {
                currentTier = tier(bukkitItem.getType());
            }
        }
        return candidateTier > currentTier;
    }

    /**
     * Client-facing slot ids (0 = held item, 1 = boots, 2 = leggings,
     * 3 = chestplate, 4 = helmet) mapped onto the NMS array indexes used by
     * {@code EntityPlayer#getEquipment}/{@code #setEquipment}.
     */
    private static int nmsEquipmentSlot(int clientSlot) {
        return clientSlot <= 0 ? 0 : clientSlot - 1;
    }

    private net.minecraft.server.v1_8_R3.ItemStack getEquippedNms(int clientSlot) {
        return npc.getEquipment(nmsEquipmentSlot(clientSlot));
    }

    private ItemStack getEquippedItem(int clientSlot) {
        net.minecraft.server.v1_8_R3.ItemStack current = getEquippedNms(clientSlot);
        return current == null ? null : CraftItemStack.asBukkitCopy(current);
    }

    private void setEquipped(int clientSlot, net.minecraft.server.v1_8_R3.ItemStack item) {
        if (clientSlot == 0) {
            npc.inventory.setItem(0, item);
        } else {
            npc.setEquipment(clientSlot - 1, item);
        }
    }

    // ------------------------------------------------------------------
    // BRIDGE
    // ------------------------------------------------------------------

    private boolean canBridge() {
        return manager.settings().infiniteBridgeBlocks || bridgeBlocks > 0;
    }

    private void bridgeTick() {
        if (!canBridge()) {
            // No blocks looted: keep looking for chests instead of bridging.
            enterState(BotState.IDLE);
            return;
        }
        if (bridgeGoal == null) {
            chooseBridgeGoal();
        }
        bridgeTicks++;
        Location self = getLocation();
        if (LocationUtils.horizontalDistanceSquared(self, bridgeGoal) < 2.25D
                || bridgeTicks > BRIDGE_TIMEOUT) {
            enterState(BotState.IDLE);
            return;
        }
        sneakBridge();
    }

    private void chooseBridgeGoal() {
        Location self = getLocation();
        Location center = arenaCenter;
        if (center == null || center.getWorld() == null) {
            center = new Location(self.getWorld(), 0.0D, self.getY(), 0.0D);
        }

        double centerDistanceSquared = LocationUtils.horizontalDistanceSquared(self, center);
        if (centerDistanceSquared > 64.0D) {
            // Head for the mid island to compete for its resources.
            bridgeGoal = new Location(center.getWorld(), center.getX(),
                    self.getY(), center.getZ());
        } else {
            double angle = random.nextDouble() * Math.PI * 2.0D;
            bridgeGoal = new Location(self.getWorld(),
                    self.getX() + Math.cos(angle) * 20.0D,
                    self.getY(),
                    self.getZ() + Math.sin(angle) * 20.0D);
        }
        bridgeTicks = 0;
        // Show the block stack in hand while bridging, like a real player.
        if (bridgeBlocks > 0) {
            int count = Math.min(64, bridgeBlocks);
            npc.inventory.setItem(0, CraftItemStack.asNMSCopy(
                    new ItemStack(bridgeBlockMaterial, count)));
            broadcastEquipment(0);
        }
    }

    private void sneakBridge() {
        Location self = getLocation();
        double dx = bridgeGoal.getX() - self.getX();
        double dz = bridgeGoal.getZ() - self.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        if (horizontal < 0.001D) {
            return;
        }

        setRotation(LocationUtils.yawTowards(dx, dz), 60.0F);
        npc.setSneaking(true);
        wantSneak = true;

        // Place the blocks ahead first; stepMove then walks over them with
        // collision and sneak edge protection (no void falls while bridging).
        int footY = (int) Math.floor(self.getY()) - 1;
        placeBridgeBlock((int) Math.floor(self.getX()), footY,
                (int) Math.floor(self.getZ()));
        double nextX = self.getX() + dx / horizontal * BRIDGE_SPEED;
        double nextZ = self.getZ() + dz / horizontal * BRIDGE_SPEED;
        placeBridgeBlock((int) Math.floor(nextX), footY,
                (int) Math.floor(nextZ));

        stepMove(dx / horizontal, dz / horizontal, BRIDGE_SPEED);
    }

    private void placeBridgeBlock(int x, int y, int z) {
        if (y <= 0) {
            return;
        }
        Block block = npc.getWorld().getWorld().getBlockAt(x, y, z);
        Material type = block.getType();
        if (type == Material.AIR || type == Material.WATER || type == Material.LAVA) {
            if (!manager.settings().infiniteBridgeBlocks) {
                if (bridgeBlocks <= 0) {
                    return;
                }
                bridgeBlocks--;
            }
            block.setType(BRIDGE_MATERIAL, false);
        }
    }

    // ------------------------------------------------------------------
    // COMBAT
    // ------------------------------------------------------------------

    private void combatTick(EntityPlayer enemy) {
        npc.setSneaking(false);
        Location enemyLocation = getBukkitLocation(enemy);
        double distanceSquared = LocationUtils.distanceSquared(getLocation(), enemyLocation);

        // Swords are for melee: draw the weapon inside ~4 blocks, put it
        // away again when the fight stretches out (block or bare hand).
        updateHeldWeaponForDistance(distanceSquared);

        // Track the target and give it a human-like reaction delay before the
        // first swing.
        String enemyName = enemy.getName();
        if (!enemyName.equals(combatTargetName)) {
            combatTargetName = enemyName;
            reactionTicks = REACTION_TICKS_MIN + random.nextInt(REACTION_TICKS_EXTRA);
        }

        // Wall occlusion: without a clear line of sight between eyes the bot
        // may not attack - it walks towards the enemy (movement is collision
        // checked, so it will path around the wall like a player).
        if (!npc.hasLineOfSight(enemy)) {
            lookAt(enemyLocation);
            broadcastHeadRotation();
            if (distanceSquared > ATTACK_RANGE_SQUARED) {
                moveTowards(enemyLocation, WALK_SPEED);
            }
            return;
        }

        // Nearly dead: break off and run for the home island.
        if (getHealth() <= RETREAT_HEALTH_BELOW
                && distanceSquared > ATTACK_RANGE_SQUARED) {
            retreatFrom(enemyLocation);
            return;
        }

        // Head (and body) face the enemy at all times while fighting.
        lookAt(enemyLocation);
        broadcastHeadRotation();

        // Ranged pressure: throw snowballs/eggs at a distant enemy, like
        // players do while chasing.
        if (projectileCount > 0
                && projectileCooldown <= 0
                && distanceSquared > PROJECTILE_MIN_RANGE_SQUARED
                && distanceSquared < PROJECTILE_MAX_RANGE_SQUARED
                && random.nextInt(100) < 35) {
            throwProjectileAt(enemyLocation);
            return;
        }

        if (distanceSquared > ATTACK_RANGE_SQUARED) {
            moveTowards(enemyLocation, WALK_SPEED);
        } else if (attackCooldown <= 0) {
            // Reaction delay on a fresh target.
            if (reactionTicks > 0) {
                reactionTicks--;
                return;
            }
            // Always swing visibly; some swings deliberately miss (空刀).
            broadcast(new PacketPlayOutAnimation(npc, 0));
            attackCooldown = ATTACK_INTERVAL + random.nextInt(5);
            if (random.nextDouble() < MISS_CHANCE) {
                return;
            }
            npc.attack(enemy);
        }
    }

    /**
     * Sends the head rotation packet directly so nearby clients see the head
     * turn immediately (the entity tracker follows next tick as well).
     */
    private void broadcastHeadRotation() {
        broadcast(new PacketPlayOutEntityHeadRotation(npc,
                (byte) (int) (npc.aI * 256.0F / 360.0F)));
    }

    /**
     * Sword discipline: the weapon comes out only when the enemy is within
     * about four blocks; farther away the hand holds a looted block (or
     * nothing), the way players walk around with blocks instead of a sword.
     */
    private void updateHeldWeaponForDistance(double distanceSquared) {
        net.minecraft.server.v1_8_R3.ItemStack held = getEquippedNms(0);
        if (distanceSquared <= SWORD_ENGAGE_RANGE_SQUARED) {
            if (heldSword != null && !isSwordNms(held)) {
                npc.inventory.setItem(0, heldSword);
                broadcastEquipment(0);
            }
            return;
        }
        if (heldSword != null && isSwordNms(held)) {
            net.minecraft.server.v1_8_R3.ItemStack away = null;
            if (bridgeBlocks > 0 && bridgeBlockMaterial != null) {
                away = CraftItemStack.asNMSCopy(new ItemStack(bridgeBlockMaterial, 1));
            }
            npc.inventory.setItem(0, away);
            broadcastEquipment(0);
        }
    }

    private static boolean isSwordNms(net.minecraft.server.v1_8_R3.ItemStack item) {
        if (item == null) {
            return false;
        }
        ItemStack bukkitItem = CraftItemStack.asBukkitCopy(item);
        if (bukkitItem == null) {
            return false;
        }
        return bukkitItem.getType().name().endsWith("_SWORD");
    }

    private void retreatFrom(Location enemyLocation) {
        Location self = getLocation();
        Location safe = spawnLocation;
        if (safe.getWorld() == null || !safe.getWorld().equals(self.getWorld())) {
            safe = self.clone().add(self.getX() - enemyLocation.getX(), 0.0D,
                    self.getZ() - enemyLocation.getZ());
        }
        moveTowards(safe, WALK_SPEED);
    }

    private void throwProjectileAt(Location enemyLocation) {
        if (npc.dead) {
            return;
        }
        try {
            // Lead the aim slightly upward so the arc lands near the target.
            double distance = Math.sqrt(LocationUtils.distanceSquared(getLocation(), enemyLocation));
            lookAt(enemyLocation.clone().add(0.0D, distance * 0.06D, 0.0D));
            if (random.nextBoolean()) {
                npc.world.addEntity(new EntitySnowball(npc.world, npc));
            } else {
                npc.world.addEntity(new EntityEgg(npc.world, npc));
            }
            projectileCount--;
            projectileCooldown = PROJECTILE_INTERVAL;
            broadcast(new PacketPlayOutAnimation(npc, 0));
        } catch (Throwable throwable) {
            // Projectile throwing is an extra; never break the AI over it.
            projectileCount = 0;
        }
    }

    /**
     * In SOLO arenas every other player - including other bots - is an enemy.
     * Spectators, dead players and players in other worlds are ignored.
     */
    private EntityPlayer findNearestEnemy(double rangeSquared) {
        Location self = getLocation();
        EntityPlayer nearest = null;
        double bestDistance = rangeSquared;

        for (Player player : npc.getWorld().getWorld().getPlayers()) {
            if (player.getName().equals(name) || player.isDead()) {
                continue;
            }
            if (player.getGameMode() == GameMode.SPECTATOR) {
                continue;
            }
            Location playerLocation = player.getLocation();
            if (playerLocation.getWorld() == null
                    || !playerLocation.getWorld().equals(self.getWorld())) {
                continue;
            }
            double distance = LocationUtils.distanceSquared(self, playerLocation);
            if (distance <= bestDistance) {
                bestDistance = distance;
                nearest = ((CraftPlayer) player).getHandle();
            }
        }
        return nearest;
    }

    // ------------------------------------------------------------------
    // HUNT
    // ------------------------------------------------------------------

    private void huntTick() {
        huntTicks++;
        Player target = null;
        for (Player player : npc.getWorld().getWorld().getPlayers()) {
            if (player.getName().equals(huntTargetName) && !player.isDead()
                    && player.getGameMode() != GameMode.SPECTATOR) {
                target = player;
                break;
            }
        }
        if (target == null || huntTicks > HUNT_TIMEOUT) {
            enterState(BotState.IDLE);
            return;
        }

        Location targetLocation = target.getLocation();
        Location self = getLocation();
        double horizontal = LocationUtils.horizontalDistanceSquared(self, targetLocation);
        if (horizontal > 36.0D && canBridge()) {
            // Bridge towards the target when they are on another island.
            if (bridgeGoal == null
                    || LocationUtils.horizontalDistanceSquared(bridgeGoal, targetLocation) > 4.0D) {
                bridgeGoal = targetLocation.clone();
                bridgeTicks = 0;
            }
            sneakBridge();
        } else {
            moveTowards(targetLocation, WALK_SPEED);
        }
    }

    // ------------------------------------------------------------------
    // IDLE
    // ------------------------------------------------------------------

    private void idleTick() {
        npc.setSneaking(false);
        if (stateTicks % 25 == 0) {
            setRotation(random.nextFloat() * 360.0F, 0.0F);
        }
        if (wanderGoal != null) {
            moveTowards(wanderGoal, WALK_SPEED * 0.8D);
            if (LocationUtils.horizontalDistanceSquared(getLocation(), wanderGoal) < 2.25D) {
                wanderGoal = null;
            }
        }
        if (stateTicks > idleDeadline) {
            selectNextState();
        }
    }

    /**
     * Decision point after a short idle: hunt roll first, then loot the
     * nearest chest within 7 blocks (chaining chest after chest as long as
     * it is safe), bridge to the mid island once enough blocks are stocked,
     * otherwise wander and defend the island while looking for supplies.
     */
    private void selectNextState() {
        if (rollHunt()) {
            return;
        }
        if (ticks >= nextChestScan) {
            nextChestScan = ticks + CHEST_SCAN_INTERVAL;
            Location chest = findNearestChest();
            if (chest != null) {
                targetChest = chest;
                lootPhase = 0;
                phaseTicks = 0;
                lootStuckCount = 0;
                detourGoal = null;
                detourTicks = 0;
                enterState(BotState.LOOT);
                return;
            }
        }
        // Enough looted blocks: push for the mid island and its better loot
        // instead of hovering around the home island.
        if (canBridge() && bridgeBlocks >= MIN_BRIDGE_BLOCKS) {
            enterState(BotState.BRIDGE);
            return;
        }
        // Nothing to loot and not enough blocks: wander around the island
        // defending it (and re-scanning for chests) like a player waiting
        // for an opening.
        Location self = getLocation();
        double angle = random.nextDouble() * Math.PI * 2.0D;
        double radius = 3.0D + random.nextDouble() * 5.0D;
        wanderGoal = new Location(self.getWorld(),
                self.getX() + Math.cos(angle) * radius,
                self.getY(),
                self.getZ() + Math.sin(angle) * radius);
        stateTicks = 0;
    }

    // ------------------------------------------------------------------
    // Movement / orientation helpers
    // ------------------------------------------------------------------

    private void moveTowards(Location target, double speed) {
        double dx = target.getX() - npc.locX;
        double dz = target.getZ() - npc.locZ;
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        if (horizontal < 0.001D) {
            return;
        }

        setRotation(LocationUtils.yawTowards(dx, dz), 0.0F);
        wantSneak = false;
        stepMove(dx / horizontal, dz / horizontal, speed);
    }

    /**
     * Collision-aware horizontal movement: never walk into solid blocks (no
     * wall clipping), hop up 1-block steps like a player, and when sneaking
     * never step off an edge without support underneath.
     */
    private void stepMove(double dirX, double dirZ, double speed) {
        double dx = dirX * speed;
        double dz = dirZ * speed;
        double nextX = npc.locX + dx;
        double nextZ = npc.locZ + dz;

        if (wantSneak && !BlockUtils.hasSolidBelow(
                npc.getWorld().getWorld(), nextX, npc.locY, nextZ)) {
            // Sneaking at the edge: stay put (the bridge blocks were already
            // placed ahead by sneakBridge, so normal bridging still moves).
            return;
        }
        if (BlockUtils.canStandAt(npc.getWorld().getWorld(), nextX, npc.locY, nextZ)) {
            npc.setPosition(nextX, npc.locY, nextZ);
            return;
        }
        if (onGround && BlockUtils.canStandAt(npc.getWorld().getWorld(),
                nextX, npc.locY + 1.0D, nextZ)) {
            // One-block step: hop up instead of clipping through.
            velY = 0.42D;
            onGround = false;
        }
        // Otherwise blocked by a wall - stand still.
    }

    private void lookAt(Location target) {
        double dx = target.getX() - npc.locX;
        double dz = target.getZ() - npc.locZ;
        double dy = (target.getY() + 1.6D) - (npc.locY + 1.62D);
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        float yaw = LocationUtils.yawTowards(dx, dz);
        float pitch = (float) -Math.toDegrees(Math.atan2(dy, horizontal));
        if (pitch > 90.0F) {
            pitch = 90.0F;
        } else if (pitch < -90.0F) {
            pitch = -90.0F;
        }
        setRotation(yaw, pitch);
    }

    private void setRotation(float yaw, float pitch) {
        npc.yaw = yaw;
        npc.pitch = pitch;
        npc.aI = yaw;
    }

    private void setPosition(double x, double y, double z) {
        npc.setPosition(x, y, z);
    }

    // ------------------------------------------------------------------
    // Packet helpers for animations and equipment
    // ------------------------------------------------------------------

    private void broadcastEquipment(int slot) {
        broadcast(new PacketPlayOutEntityEquipment(npc.getId(), slot,
                getEquippedNms(slot)));
    }

    /** Sends this bot's tab-list profile and equipment to one late-joining player. */
    public void sendSpawnDataTo(Player player) {
        if (removed || player == null) {
            return;
        }
        PlayerConnection connection = ((CraftPlayer) player).getHandle().playerConnection;
        connection.sendPacket(new PacketPlayOutPlayerInfo(
                PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER, npc));
        for (int slot = 0; slot <= 4; slot++) {
            connection.sendPacket(new PacketPlayOutEntityEquipment(npc.getId(), slot,
                    getEquippedNms(slot)));
        }
    }

    private void broadcast(Packet packet) {
        World world = npc.getWorld().getWorld();
        for (Player player : world.getPlayers()) {
            if (player.getName().equals(name)) {
                continue;
            }
            Location location = player.getLocation();
            double dx = location.getX() - npc.locX;
            double dy = location.getY() - npc.locY;
            double dz = location.getZ() - npc.locZ;
            if (dx * dx + dy * dy + dz * dz > 48.0D * 48.0D) {
                continue;
            }
            ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet);
        }
    }

    // ------------------------------------------------------------------
    // Accessors
    // ------------------------------------------------------------------

    public Location getLocation() {
        World world = npc.getWorld().getWorld();
        return new Location(world, npc.locX, npc.locY, npc.locZ, npc.yaw, npc.pitch);
    }

    private Location getBukkitLocation(EntityPlayer entity) {
        return new Location(entity.getWorld().getWorld(),
                entity.locX, entity.locY, entity.locZ);
    }

    public String getName() {
        return name;
    }

    public Player getCraftPlayer() {
        return bukkitPlayer;
    }

    public BotState getState() {
        return state;
    }

    public String getStateName() {
        return state.getDisplayName();
    }

    public float getHealth() {
        return npc.getHealth();
    }

    public Location getSpawnLocation() {
        return spawnLocation.clone();
    }

    public boolean isAlive() {
        return !removed && !npc.dead && npc.getHealth() > 0.0F;
    }

    public boolean isArenaBot() {
        return arena != null;
    }

    public Object getArena() {
        return arena;
    }

    public String getArenaName() {
        return arenaName;
    }

    public String getArenaState() {
        return arenaState;
    }

    public int getBridgeBlocks() {
        return bridgeBlocks;
    }

    public String getStatusLine() {
        Location location = getLocation();
        StringBuilder line = new StringBuilder();
        line.append(ChatColor.GRAY).append(name).append(ChatColor.WHITE)
                .append(" | 状态: ").append(ChatColor.YELLOW).append(state.getDisplayName())
                .append(ChatColor.WHITE).append(" | 生命: ").append(ChatColor.RED)
                .append(Math.round(getHealth()))
                .append(ChatColor.WHITE).append(" | 方块: ").append(ChatColor.GREEN)
                .append(manager.settings().infiniteBridgeBlocks ? "∞" : bridgeBlocks)
                .append(ChatColor.WHITE).append(" | 食物/弹射物: ").append(ChatColor.AQUA)
                .append(foodCount).append('/').append(projectileCount)
                .append(ChatColor.WHITE).append(" | 坐标: ").append(ChatColor.AQUA)
                .append(String.format("%.0f, %.0f, %.0f", location.getX(),
                        location.getY(), location.getZ()));
        if (arenaName != null) {
            line.append(ChatColor.WHITE).append(" | 竞技场: ").append(ChatColor.GOLD)
                    .append(arenaName).append(ChatColor.GRAY).append(" (")
                    .append(arenaState == null ? "?" : arenaState).append(")");
        }
        return line.toString();
    }

    public void despawn() {
        if (removed) {
            return;
        }
        removed = true;
        try {
            if (openChestView != null) {
                bukkitPlayer.closeInventory();
                openChestView = null;
            }
        } catch (Throwable throwable) {
            openChestView = null;
        }
        FakePlayerFactory.remove(npc);
    }
}
