package com.example.swbots;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * SkyWarsBots: spawns NMS fake players that loot, bridge and fight on a
 * Paper 1.8.8 SkyWars server.
 *
 * <p>{@code /swbots full} reads the arena's current player count and the
 * amount of players required to start, then fills the difference with real
 * NMS entities that join the HSkyWars arena as genuine participants.</p>
 */
public final class SkyWarsBots extends JavaPlugin {

    private BotManager botManager;

    @Override
    public void onEnable() {
        Settings settings = Settings.load(this);
        this.botManager = new BotManager(this, settings);
        this.botManager.start();

        BotCommand executor = new BotCommand(this, botManager);
        PluginCommand command = getCommand("swbots");
        if (command == null) {
            getLogger().severe("plugin.yml is missing the swbots command; disabling plugin.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        command.setExecutor(executor);
        command.setTabCompleter(executor);

        getLogger().info("SkyWarsBots enabled. 人数上限 " + settings.maxTotalPlayers
                + "（含服主与真实玩家），补位目标 " + settings.targetPlayers
                + "。使用 /swbots full 补齐 Bot。");
    }

    @Override
    public void onDisable() {
        if (botManager != null) {
            botManager.shutdown();
            botManager = null;
        }
        getLogger().info("SkyWarsBots disabled, all bots removed.");
    }

    public BotManager getBotManager() {
        return botManager;
    }
}
