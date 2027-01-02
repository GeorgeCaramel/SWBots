package com.utils;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;

/**
 * Block state checks shared by bot physics (collision, edge support) and
 * bot spawning (finding a free spot).
 *
 * <p>The 1x2 column test was previously duplicated between {@code Bot}
 * (movement collision) and {@code BotManager} (spawn placement), with
 * identical semantics.</p>
 */
public final class BlockUtils {

    private BlockUtils() {
    }

    /** True when the block is not air and has a solid collision box. */
    public static boolean isSolid(Block block) {
        Material type = block.getType();
        return type != Material.AIR && type.isSolid();
    }

    /** True for a regular chest or a trapped chest. */
    public static boolean isChest(Block block) {
        return block.getType() == Material.CHEST
                || block.getType() == Material.TRAPPED_CHEST;
    }

    /**
     * A 1.8 player body fits in a 1x2 column: both the feet block and the
     * head block must be non-solid to stand/move there. This is what stops
     * bots from walking through walls.
     */
    public static boolean canStandAt(World world, double x, double y, double z) {
        int bx = (int) Math.floor(x);
        int by = (int) Math.floor(y);
        int bz = (int) Math.floor(z);
        return !world.getBlockAt(bx, by, bz).getType().isSolid()
                && !world.getBlockAt(bx, by + 1, bz).getType().isSolid();
    }

    /** True when the block right below {@code (x, y, z)} is solid. */
    public static boolean hasSolidBelow(World world, double x, double y, double z) {
        int supportY = (int) Math.floor(y) - 1;
        return world.getBlockAt((int) Math.floor(x), supportY, (int) Math.floor(z))
                .getType().isSolid();
    }

    /**
     * Finds a verified open 1x2 standing spot within 1-2 blocks horizontally of
     * a chest, whose eye position is within {@code maxEyeDistance} of chest center.
     */
    public static Location findChestStandSpot(Block chest, double maxEyeDistance) {
        if (chest == null) {
            return null;
        }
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
                        if (world.getBlockAt(x, y - 1, z).getType().isSolid()
                                && world.getBlockAt(x, y, z).getType() == Material.AIR
                                && world.getBlockAt(x, y + 1, z).getType() == Material.AIR) {
                            Location spot = new Location(world, x + 0.5D, y, z + 0.5D);
                            Location eye = spot.clone().add(0.0D, 1.62D, 0.0D);
                            Location mid = chest.getLocation().add(0.5D, 0.5D, 0.5D);
                            if (eye.distanceSquared(mid) <= maxEyeSq) {
                                return spot;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /** True when there is solid floor directly below or 1 block below the next step. */
    public static boolean hasGroundAhead(org.bukkit.Location self, double dirX, double dirZ) {
        World world = self.getWorld();
        int bx = (int) Math.floor(self.getX() + dirX * 0.5D);
        int by = (int) Math.floor(self.getY());
        int bz = (int) Math.floor(self.getZ() + dirZ * 0.5D);
        return world.getBlockAt(bx, by - 1, bz).getType().isSolid()
                || (world.getBlockAt(bx, by - 2, bz).getType().isSolid()
                    && !world.getBlockAt(bx, by, bz).getType().isSolid());
    }
}
