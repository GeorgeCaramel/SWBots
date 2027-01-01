package com.example.swbots;

import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityEquipment;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Chest;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Random;

/**
 * A single fake player and its AI state machine.
 *
 * <p>The bot behaves like a competing player: it searches for the nearest
 * unlooted chest, equips the best armor and weapon it finds (leaving worse
 * items in the chest for whoever comes next), picks up blocks for bridging,
 * bridges towards the mid island and attacks any nearby player - including
 * other bots. Bots never share resources; the shared looted-chest memory only
 * prevents two bots from re-looting an emptied chest.</p>
 */
public final class Bot {

    /** LOOT, BRIDGE, COMBAT and IDLE, as required by the SkyWars behaviour. */
    public enum BotState {
        LOOT("开箱"),
        BRIDGE("搭路"),
        COMBAT("战斗"),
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
    private static final double ATTACK_RANGE_SQUARED = 3.4D * 3.4D;
    private static final double CHEST_SCAN_RANGE_SQUARED = 10.0D * 10.0D;
    private static final double CHEST_OPEN_RANGE_SQUARED = 1.6D * 1.6D;
    private static final int ATTACK_INTERVAL = 10;
    private static final int CHEST_SCAN_INTERVAL = 10;
    private static final int BRIDGE_TIMEOUT = 400;
    private static final int IDLE_TIMEOUT = 100;
    private static final int MAX_BRIDGE_BLOCKS = 512;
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
    private Location bridgeGoal;
    private Location wanderGoal;
    private int ticks;
    private int stateTicks;
    private int bridgeTicks;
    private int attackCooldown;
    private int nextChestScan;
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
                    || distanceSquared(current, assignedSpawn) > 4.0D) {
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

        stateTicks++;

        EntityPlayer enemy = findNearestEnemy();
        if (enemy != null && canEngage(enemy)) {
            if (state != BotState.COMBAT) {
                enterState(BotState.COMBAT);
            }
            combatTick(enemy);
            return;
        }

        if (state == BotState.COMBAT) {
            enterState(BotState.IDLE);
        }

        switch (state) {
            case LOOT:
                lootTick();
                break;
            case BRIDGE:
                bridgeTick();
                break;
            case IDLE:
                idleTick();
                break;
            default:
                enterState(BotState.IDLE);
                break;
        }
    }

    private void onGameStarted() {
        gameStarted = true;
        state = BotState.LOOT;
        stateTicks = 0;
        targetChest = null;
        bridgeGoal = null;
        wanderGoal = null;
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

    /** Bots only fight with a looted weapon, or when an enemy is right next to them. */
    private boolean canEngage(EntityPlayer enemy) {
        if (hasWeapon() || state == BotState.COMBAT) {
            return true;
        }
        return distanceSquared(getLocation(), getBukkitLocation(enemy)) <= 16.0D;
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

    private void enterState(BotState newState) {
        state = newState;
        stateTicks = 0;
        if (newState != BotState.BRIDGE) {
            bridgeGoal = null;
            bridgeTicks = 0;
            npc.setSneaking(false);
        }
        if (newState == BotState.IDLE) {
            targetChest = null;
        }
    }

    // ------------------------------------------------------------------
    // LOOT
    // ------------------------------------------------------------------

    private void lootTick() {
        npc.setSneaking(false);

        if (targetChest == null
                || targetChest.getBlock().getType() != Material.CHEST
                || manager.isLooted(targetChest)) {
            targetChest = null;
            if (ticks >= nextChestScan) {
                nextChestScan = ticks + CHEST_SCAN_INTERVAL;
                targetChest = findNearestChest();
            }
            if (targetChest == null) {
                enterState(BotState.BRIDGE);
                return;
            }
        }

        Location chestCenter = targetChest.clone().add(0.5D, 0.5D, 0.5D);
        Location self = getLocation();
        boolean inReach = horizontalDistanceSquared(self, chestCenter)
                <= CHEST_OPEN_RANGE_SQUARED
                && Math.abs(self.getY() - targetChest.getY()) <= 2.5D;
        if (inReach) {
            lootChest();
            return;
        }

        moveTowards(chestCenter, WALK_SPEED);
    }

    private Location findNearestChest() {
        World world = npc.getWorld().getWorld();
        Location self = getLocation();
        int centerX = self.getBlockX();
        int centerY = self.getBlockY();
        int centerZ = self.getBlockZ();

        Location best = null;
        double bestDistance = CHEST_SCAN_RANGE_SQUARED;
        int range = 10;

        for (int dx = -range; dx <= range; dx++) {
            for (int dz = -range; dz <= range; dz++) {
                for (int dy = -4; dy <= 4; dy++) {
                    Block block = world.getBlockAt(centerX + dx, centerY + dy, centerZ + dz);
                    if (block.getType() != Material.CHEST) {
                        continue;
                    }
                    Location chestLocation = block.getLocation();
                    if (manager.isLooted(chestLocation)) {
                        continue;
                    }
                    double distance = distanceSquared(self,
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

    /**
     * Takes everything useful from the target chest: better armor/weapon is
     * equipped (the replaced piece stays in the chest), blocks go into the
     * bot's supply for bridging. Everything else is left for other players -
     * bots compete, they do not waste resources.
     */
    private void lootChest() {
        if (targetChest == null) {
            enterState(BotState.IDLE);
            return;
        }
        Block block = targetChest.getBlock();
        if (block.getType() == Material.CHEST && block.getState() instanceof Chest) {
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
                    ItemStack replaced = getEquippedItem(slotId);
                    setEquipped(slotId, CraftItemStack.asNMSCopy(item));
                    broadcastEquipment(slotId);
                    // Keep the replaced piece in the chest for the next looter.
                    if (replaced != null && replaced.getType() != Material.AIR) {
                        inventory.setItem(slot, replaced);
                    } else {
                        inventory.setItem(slot, null);
                    }
                } else if (isBridgeBlock(type)) {
                    bridgeBlocks = Math.min(bridgeBlocks + item.getAmount(),
                            MAX_BRIDGE_BLOCKS);
                    inventory.setItem(slot, null);
                }
                // Anything else stays in the chest.
            }
        }
        manager.markLooted(targetChest);
        targetChest = null;
        enterState(BotState.IDLE);
    }

    private static boolean isBridgeBlock(Material type) {
        if (!type.isBlock()) {
            return false;
        }
        String name = type.name();
        return !name.contains("CHEST") && !name.contains("SIGN");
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
        if (horizontalDistanceSquared(self, bridgeGoal) < 2.25D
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

        double centerDistanceSquared = horizontalDistanceSquared(self, center);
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
    }

    private void sneakBridge() {
        Location self = getLocation();
        double dx = bridgeGoal.getX() - self.getX();
        double dz = bridgeGoal.getZ() - self.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        if (horizontal < 0.001D) {
            return;
        }

        float yaw = yawTowards(dx, dz);
        setRotation(yaw, 60.0F);
        npc.setSneaking(true);

        int footY = (int) Math.floor(self.getY()) - 1;
        placeBridgeBlock((int) Math.floor(self.getX()), footY,
                (int) Math.floor(self.getZ()));

        double nextX = self.getX() + dx / horizontal * BRIDGE_SPEED;
        double nextZ = self.getZ() + dz / horizontal * BRIDGE_SPEED;
        placeBridgeBlock((int) Math.floor(nextX), footY,
                (int) Math.floor(nextZ));

        double nextY = self.getY();
        Block targetFeet = npc.getWorld().getWorld().getBlockAt(
                (int) Math.floor(nextX), (int) Math.floor(nextY),
                (int) Math.floor(nextZ));
        if (targetFeet.getType().isSolid()) {
            nextY = Math.floor(nextY) + 1.0D;
        }
        setPosition(nextX, nextY, nextZ);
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
        lookAt(enemyLocation);

        if (distanceSquared(getLocation(), enemyLocation) > ATTACK_RANGE_SQUARED) {
            moveTowards(enemyLocation, WALK_SPEED);
        } else if (attackCooldown <= 0) {
            npc.attack(enemy);
            broadcast(new PacketPlayOutAnimation(npc, 0));
            attackCooldown = ATTACK_INTERVAL;
        }
    }

    /**
     * In SOLO arenas every other player - including other bots - is an enemy.
     * Spectators, dead players and players in other worlds are ignored.
     */
    private EntityPlayer findNearestEnemy() {
        Location self = getLocation();
        EntityPlayer nearest = null;
        double bestDistance = ENEMY_RANGE_SQUARED;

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
            double distance = distanceSquared(self, playerLocation);
            if (distance <= bestDistance) {
                bestDistance = distance;
                nearest = ((CraftPlayer) player).getHandle();
            }
        }
        return nearest;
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
            if (horizontalDistanceSquared(getLocation(), wanderGoal) < 2.25D) {
                wanderGoal = null;
            }
        }
        if (stateTicks > IDLE_TIMEOUT) {
            selectNextState();
        }
    }

    private void selectNextState() {
        if (ticks >= nextChestScan) {
            nextChestScan = ticks + CHEST_SCAN_INTERVAL;
            Location chest = findNearestChest();
            if (chest != null) {
                targetChest = chest;
                enterState(BotState.LOOT);
                return;
            }
        }
        if (canBridge()) {
            enterState(BotState.BRIDGE);
            return;
        }
        // Nothing to loot and no blocks: wander around the island looking
        // for opportunities, like a real player would.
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
        Location self = getLocation();
        double dx = target.getX() - self.getX();
        double dz = target.getZ() - self.getZ();
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        if (horizontal < 0.001D) {
            return;
        }

        setRotation(yawTowards(dx, dz), 0.0F);
        double step = Math.min(speed, horizontal);
        double nextX = self.getX() + dx / horizontal * step;
        double nextZ = self.getZ() + dz / horizontal * step;
        double nextY = resolveGroundY(nextX, self.getY(), nextZ);
        setPosition(nextX, nextY, nextZ);
    }

    private double resolveGroundY(double x, double currentY, double z) {
        World world = npc.getWorld().getWorld();
        int blockX = (int) Math.floor(x);
        int blockZ = (int) Math.floor(z);
        int topY = (int) Math.floor(currentY + 0.5D);

        for (int y = topY + 1; y >= topY - 3; y--) {
            if (y < 0) {
                break;
            }
            Block block = world.getBlockAt(blockX, y, blockZ);
            if (block.getType().isSolid()) {
                double ground = y + 1.0D;
                if (ground - currentY <= 1.01D) {
                    return ground;
                }
                return currentY;
            }
        }
        return currentY - 0.08D;
    }

    private void lookAt(Location target) {
        double dx = target.getX() - npc.locX;
        double dz = target.getZ() - npc.locZ;
        double dy = (target.getY() + 1.6D) - (npc.locY + 1.62D);
        double horizontal = Math.sqrt(dx * dx + dz * dz);
        float yaw = yawTowards(dx, dz);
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
        if (y < 0.5D && spawnLocation.getY() > 0.5D) {
            // Fell into the void: put the bot back on its island.
            npc.setPosition(spawnLocation.getX(), spawnLocation.getY(),
                    spawnLocation.getZ());
            return;
        }
        npc.setPosition(x, y, z);
    }

    private static float yawTowards(double dx, double dz) {
        return (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
    }

    private static double distanceSquared(Location a, Location b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        double dz = a.getZ() - b.getZ();
        return dx * dx + dy * dy + dz * dz;
    }

    private static double horizontalDistanceSquared(Location a, Location b) {
        double dx = a.getX() - b.getX();
        double dz = a.getZ() - b.getZ();
        return dx * dx + dz * dz;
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
        FakePlayerFactory.remove(npc);
    }
}
