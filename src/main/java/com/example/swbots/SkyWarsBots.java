package com.example.swbots;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * SkyWarsBots: spawns NMS fake players that loot, bridge and fight on a
 * Paper 1.8.8 SkyWars server.
 */
public final class SkyWarsBots extends JavaPlugin {

    private BotManager botManager;

    @Override
    public void onEnable() {
        this.botManager = new BotManager(this);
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

        getLogger().info("SkyWarsBots enabled. Use /swbots full to fill the server with bots.");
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
