package com.utils;

import org.bukkit.Location;

/**
 * Location geometry and block-coordinate helpers.
 *
 * <p>These were previously private statics duplicated between {@code Bot}
 * (distance/yaw/keys) and {@code BotManager} (block-normalized chest keys).</p>
 */
public final class LocationUtils {

    private LocationUtils() {
    }

    /** Full 3D squared distance between two locations (world-agnostic). */
    public static double distanceSquared(Location a, Location b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        double dz = a.getZ() - b.getZ();
        return dx * dx + dy * dy + dz * dz;
    }

    /** Horizontal (x/z) squared distance, ignoring the y axis. */
    public static double horizontalDistanceSquared(Location a, Location b) {
        double dx = a.getX() - b.getX();
        double dz = a.getZ() - b.getZ();
        return dx * dx + dz * dz;
    }

    /**
     * Minecraft body yaw (degrees) that faces the direction {@code (dx, dz)}.
     */
    public static float yawTowards(double dx, double dz) {
        return (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0D);
    }

    /** Stable "x,y,z" key for a block coordinate (ignores yaw/pitch). */
    public static String blockKey(Location location) {
        return location.getBlockX() + "," + location.getBlockY() + ","
                + location.getBlockZ();
    }

    /**
     * Projects a location onto its containing block: keeps the world,
     * truncates to block coordinates and zeroes rotation. Used to remember
     * chests (and similar block positions) in sets and maps.
     */
    public static Location toBlockLocation(Location location) {
        return new Location(location.getWorld(),
                location.getBlockX(), location.getBlockY(), location.getBlockZ(),
                0.0F, 0.0F);
    }
}
