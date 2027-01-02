package com.example.swbots;

import com.utils.MathUtils;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Immutable plugin settings loaded from config.yml.
 *
 * <p>The player cap counts every participant of an arena: real players
 * (including the server owner) plus bots. Bots are tracked separately from
 * real players, so the two counts never overlap.</p>
 */
public final class Settings {

    /** Hard cap of participants per arena (real players + bots, owner included). */
    public final int maxTotalPlayers;
    /** /swbots full fills an arena up to this many players. */
    public final int targetPlayers;
    /** Refill a filled arena with bots when a real player quits during waiting. */
    public final boolean autoRefillOnQuit;
    /** Delay in ticks before the auto refill check runs after a quit. */
    public final int refillDelayTicks;
    /** true: bots bridge with an endless block supply. false: they consume looted blocks. */
    public final boolean infiniteBridgeBlocks;
    /** Chance for a geared bot to actively hunt a player at each decision point. */
    public final double huntChance;
    /** Structured AI, scheduling and legality settings. */
    public final Config ai;

    private Settings(int maxTotalPlayers, int targetPlayers, boolean autoRefillOnQuit,
                     int refillDelayTicks, boolean infiniteBridgeBlocks, double huntChance,
                     JavaPlugin plugin) {
        this.maxTotalPlayers = maxTotalPlayers;
        this.targetPlayers = targetPlayers;
        this.autoRefillOnQuit = autoRefillOnQuit;
        this.refillDelayTicks = refillDelayTicks;
        this.infiniteBridgeBlocks = infiniteBridgeBlocks;
        this.huntChance = huntChance;
        this.ai = Config.load(plugin.getConfig());
    }

    public static Settings load(JavaPlugin plugin) {
        plugin.saveDefaultConfig();
        FileConfiguration config = plugin.getConfig();
        int maxTotal = clamp(config.getInt("max-total-players", 16), 2, 1000);
        int target = clamp(config.getInt("target-players", 16), 2, maxTotal);
        boolean autoRefill = config.getBoolean("auto-refill-on-quit", true);
        int delay = clamp(config.getInt("refill-delay-ticks", 60), 1, 400);
        boolean infiniteBlocks = config.getBoolean("infinite-bridge-blocks", false);
        double huntChance = clamp(config.getDouble("hunt-chance", 0.10D), 0.0D, 1.0D);
        return new Settings(maxTotal, target, autoRefill, delay, infiniteBlocks, huntChance, plugin);
    }

    private static int clamp(int value, int min, int max) {
        return MathUtils.clamp(value, min, max);
    }

    private static double clamp(double value, double min, double max) {
        return MathUtils.clamp(value, min, max);
    }
}
