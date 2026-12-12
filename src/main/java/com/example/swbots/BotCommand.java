package com.example.swbots;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * /swbots full|clear|list
 */
public final class BotCommand implements CommandExecutor, TabCompleter {

    private static final String PERMISSION = "swbots.admin";
    private static final List<String> SUBCOMMANDS =
            Arrays.asList("full", "clear", "list");

    private final SkyWarsBots plugin;
    private final BotManager manager;

    public BotCommand(SkyWarsBots plugin, BotManager manager) {
        this.plugin = plugin;
        this.manager = manager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command,
                             String label, String[] args) {
        if (!sender.hasPermission(PERMISSION)) {
            sender.sendMessage(ChatColor.RED + "你没有权限使用该指令。");
            return true;
        }
        if (args.length != 1) {
            sender.sendMessage(ChatColor.YELLOW + "用法: /" + label
                    + " <full|clear|list>");
            return true;
        }

        String sub = args[0].toLowerCase(Locale.ROOT);
        if ("full".equals(sub)) {
            Location origin;
            Player player = null;
            if (sender instanceof Player) {
                player = (Player) sender;
                origin = player.getLocation();
            } else {
                origin = Bukkit.getWorlds().get(0).getSpawnLocation();
            }

            BotManager.FillResult result = manager.fill(player, origin);
            if (result.error != null) {
                sender.sendMessage(ChatColor.RED + result.error);
                if (result.arenaName != null) {
                    sender.sendMessage(ChatColor.GRAY + "竞技场: "
                            + result.arenaName + " | 状态: " + result.state
                            + " | 人数: " + result.currentPlayers + "/"
                            + result.maxPlayers + " | 最低开局: "
                            + result.minPlayers);
                }
                return true;
            }

            if (result.arenaName == null) {
                sender.sendMessage(ChatColor.GREEN + "已生成 " + result.spawned
                        + " 个假人（未检测到 HSkyWars，使用普通生成模式）。");
                return true;
            }

            sender.sendMessage(ChatColor.GREEN + "已向竞技场 "
                    + ChatColor.GOLD + result.arenaName + ChatColor.GREEN
                    + " 添加 " + result.spawned + " 个假人。");
            sender.sendMessage(ChatColor.GRAY + "状态: " + result.state
                    + " | 人数: " + result.currentPlayers + "/" + result.maxPlayers
                    + " | 最低开局: " + result.minPlayers
                    + " | 目标: " + result.targetPlayers);
            if (result.currentPlayers >= result.minPlayers) {
                sender.sendMessage(ChatColor.GREEN
                        + "已达到开局人数，HSkyWars 将自动倒计时。");
            } else {
                sender.sendMessage(ChatColor.YELLOW
                        + "人数仍不足，无法开局。");
            }
            return true;
        }

        if ("clear".equals(sub)) {
            int removed = manager.getBots().size();
            manager.clearAll();
            sender.sendMessage(ChatColor.GREEN + "已清除 " + removed + " 个假人。");
            return true;
        }

        if ("list".equals(sub)) {
            List<Bot> bots = manager.getBots();
            if (bots.isEmpty()) {
                sender.sendMessage(ChatColor.YELLOW + "当前没有假人。");
                return true;
            }
            sender.sendMessage(ChatColor.AQUA + "当前假人 (" + bots.size() + "):");
            for (Bot bot : bots) {
                sender.sendMessage(bot.getStatusLine());
            }
            return true;
        }

        sender.sendMessage(ChatColor.YELLOW + "用法: /" + label
                + " <full|clear|list>");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command,
                                      String alias, String[] args) {
        if (!sender.hasPermission(PERMISSION)) {
            return new ArrayList<String>();
        }
        if (args.length == 1) {
            String prefix = args[0].toLowerCase(Locale.ROOT);
            List<String> matches = new ArrayList<String>();
            for (String sub : SUBCOMMANDS) {
                if (sub.startsWith(prefix)) {
                    matches.add(sub);
                }
            }
            return matches;
        }
        return new ArrayList<String>();
    }
}
