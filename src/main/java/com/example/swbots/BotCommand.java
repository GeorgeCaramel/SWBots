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
            reportFillResult(sender, result);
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
                sender.sendMessage(ChatColor.YELLOW + "当前没有假人。用 /"
                        + label + " full 补位。");
                return true;
            }
            int arenaBots = 0;
            for (Bot bot : bots) {
                if (bot.isArenaBot()) {
                    arenaBots++;
                }
            }
            sender.sendMessage(ChatColor.AQUA + "当前假人 (" + bots.size()
                    + "，其中 " + arenaBots + " 个在对局中) | 人数上限 "
                    + manager.settings().maxTotalPlayers + "（含服主）:");
            for (Bot bot : bots) {
                sender.sendMessage(bot.getStatusLine());
            }
            return true;
        }

        sender.sendMessage(ChatColor.YELLOW + "用法: /" + label
                + " <full|clear|list>");
        return true;
    }

    private void reportFillResult(CommandSender sender, BotManager.FillResult result) {
        if (result.error != null) {
            sender.sendMessage(ChatColor.RED + result.error);
        } else if (result.notice != null) {
            sender.sendMessage(ChatColor.GOLD + result.notice);
        } else {
            sender.sendMessage(ChatColor.GREEN + "已向竞技场 "
                    + ChatColor.GOLD + result.arenaName + ChatColor.GREEN
                    + " 补充 " + result.spawned + " 个 Bot"
                    + (result.failed > 0 ? (ChatColor.RED + "（失败 "
                    + result.failed + " 个）") : "") + ChatColor.GREEN + "。");
        }

        if (result.arenaName != null) {
            sender.sendMessage(ChatColor.GRAY + "统计: 真实玩家 "
                    + ChatColor.WHITE + result.realPlayers + ChatColor.GRAY
                    + " | Bot " + ChatColor.WHITE + result.botPlayers
                    + ChatColor.GRAY + " | 总人数 " + ChatColor.WHITE
                    + result.currentPlayers + "/" + result.maxPlayers
                    + ChatColor.GRAY + " | 开局所需 " + result.minPlayers
                    + " | 状态 " + result.state);
            if (result.error == null && result.notice == null
                    && result.currentPlayers >= result.minPlayers) {
                sender.sendMessage(ChatColor.GREEN
                        + "已达到开局人数，HSkyWars 将自动倒计时开局。");
            }
        }

        if (result.failed > 0) {
            sender.sendMessage(ChatColor.YELLOW + "有 " + result.failed
                    + " 个 Bot 未能加入，已加入的 Bot 保持不变。"
                    + "可重新执行 /" + "swbots" + " full 继续补位。");
            for (String failure : result.failures) {
                sender.sendMessage(ChatColor.GRAY + "- " + failure);
            }
        }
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
