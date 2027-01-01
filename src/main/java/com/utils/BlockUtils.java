package com.utils;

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
}
