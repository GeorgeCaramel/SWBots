package com.utils;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

/**
 * Block state checks shared by bot physics and placement safety checks.
 * Partial-height blocks (slabs, stairs) have isSolid()==true in 1.8, but their
 * collision height is 0.5 blocks; canFitPlayer models them by vertical interval
 * and leaves a 0.52 block step-up allowance so NMS auto-step can climb them.
 */
public final class BlockUtils {

    private BlockUtils() {
    }

    public static boolean isSolid(Block block) {
        Material type = block.getType();
        return type != Material.AIR && type.isSolid();
    }

    public static boolean isStairs(Material type) {
        return type != null && type.name().contains("STAIRS");
    }

    /** True for single half-height slabs (NOT double slabs which are full cubes). */
    public static boolean isSingleSlab(Material type) {
        if (type == null) return false;
        String n = type.name();
        if (n.startsWith("DOUBLE_")) return false;
        return n.equals("STEP") || n.equals("WOOD_STEP") || n.equals("STONE_SLAB2")
                || n.endsWith("_SLAB");
    }

    /** True for stairs or single slabs that require 0.5 step-up instead of a full jump. */
    public static boolean isPartialBlock(Material type) {
        return isStairs(type) || isSingleSlab(type);
    }

    public static boolean isFullCube(Block block) {
        Material t = block.getType();
        return t != Material.AIR && t.isSolid() && !isPartialBlock(t);
    }

    public static boolean isChest(Block block) {
        return block.getType() == Material.CHEST || block.getType() == Material.TRAPPED_CHEST;
    }

    public static boolean canStandAt(World world, double x, double y, double z) {
        int bx = (int) Math.floor(x);
        int by = (int) Math.floor(y);
        int bz = (int) Math.floor(z);
        return !world.getBlockAt(bx, by, bz).getType().isSolid()
                && !world.getBlockAt(bx, by + 1, bz).getType().isSolid();
    }

    public static boolean hasSolidBelow(World world, double x, double y, double z) {
        // floor(y - 0.05) handles fractional feet on slabs/stairs (e.g. y=106.5 -> block 106).
        int supportY = (int) Math.floor(y - 0.05D);
        Material t = world.getBlockAt((int) Math.floor(x), supportY, (int) Math.floor(z)).getType();
        return t.isSolid();
    }

    /**
     * Checks player 0.6x1.8 clearance with slab/stair half-height intervals.
     * Blocks whose top is <= y+0.52 are treated as auto-steppable by NMS move.
     */
    public static boolean canFitPlayer(World world, double x, double y, double z) {
        if (world == null) return false;
        double minX = x - 0.28D, maxX = x + 0.28D;
        double minY = y + 0.52D, maxY = y + 1.80D;
        double minZ = z - 0.28D, maxZ = z + 0.28D;
        for (int bx = (int) Math.floor(minX); bx <= (int) Math.floor(maxX); bx++) {
            for (int bz = (int) Math.floor(minZ); bz <= (int) Math.floor(maxZ); bz++) {
                for (int by = (int) Math.floor(y); by <= (int) Math.floor(maxY); by++) {
                    Block b = world.getBlockAt(bx, by, bz);
                    Material t = b.getType();
                    if (!t.isSolid()) continue;
                    double bBot = by;
                    double bTop = by + 1.0D;
                    if (isSingleSlab(t)) {
                        if ((b.getData() & 0x08) != 0) bBot = by + 0.5D;
                        else bTop = by + 0.5D;
                    } else if (isStairs(t)) {
                        bTop = by + 0.5D;
                    }
                    if (bTop > minY && bBot < maxY) return false;
                }
            }
        }
        return true;
    }

    public static boolean isSafeStandSpot(World world, double x, double y, double z) {
        return hasSolidBelow(world, x, y, z) && canFitPlayer(world, x, y, z);
    }

    public static Location findSafeStandNear(Location origin, int horizontalRadius, int downRange, int upRange) {
        if (origin == null || origin.getWorld() == null) return null;
        World world = origin.getWorld();
        int ox = origin.getBlockX();
        int oz = origin.getBlockZ();
        int oy = (int) Math.floor(origin.getY());
        for (int dy = upRange; dy >= -downRange; dy--) {
            for (int r = 0; r <= horizontalRadius; r++) {
                for (int dx = -r; dx <= r; dx++) {
                    for (int dz = -r; dz <= r; dz++) {
                        if (Math.max(Math.abs(dx), Math.abs(dz)) != r) continue;
                        double px = ox + dx + 0.5D, py = oy + dy, pz = oz + dz + 0.5D;
                        if (isSafeStandSpot(world, px, py, pz)) {
                            return new Location(world, px, py, pz);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static Location findChestStandSpot(Block chest, double maxEyeDistance) {
        if (chest == null) return null;
        World world = chest.getWorld();
        double maxEyeSq = maxEyeDistance * maxEyeDistance;
        for (int radius = 1; radius <= 2; radius++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) != radius) continue;
                    int x = chest.getX() + dx;
                    int z = chest.getZ() + dz;
                    for (int dy = 0; dy <= 1; dy++) {
                        int y = chest.getY() + dy;
                        if (isSafeStandSpot(world, x + 0.5D, y, z + 0.5D)) {
                            Location spot = new Location(world, x + 0.5D, y, z + 0.5D);
                            Location eye = spot.clone().add(0.0D, 1.62D, 0.0D);
                            Location mid = chest.getLocation().add(0.5D, 0.5D, 0.5D);
                            if (eye.distanceSquared(mid) <= maxEyeSq) return spot;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static boolean hasGroundAhead(Location self, double dirX, double dirZ) {
        World world = self.getWorld();
        int bx = (int) Math.floor(self.getX() + dirX * 0.5D);
        int by = (int) Math.floor(self.getY());
        int bz = (int) Math.floor(self.getZ() + dirZ * 0.5D);
        return world.getBlockAt(bx, by - 1, bz).getType().isSolid()
                || (world.getBlockAt(bx, by - 2, bz).getType().isSolid()
                    && !world.getBlockAt(bx, by, bz).getType().isSolid())
                || isPartialBlock(world.getBlockAt(bx, by, bz).getType());
    }
}
