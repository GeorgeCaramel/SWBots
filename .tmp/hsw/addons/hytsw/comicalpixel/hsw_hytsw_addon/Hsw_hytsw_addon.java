/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.World
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 */
package comicalpixel.hsw_hytsw_addon;

import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class Hsw_hytsw_addon
extends JavaPlugin
implements Listener {
    public void onEnable() {
        this.getCommand("swvy").setExecutor((CommandExecutor)this);
        this.getCommand("swvy").setPermission("swvy.command");
    }

    public void onDisable() {
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (label.equalsIgnoreCase("swvy")) {
            if (sender instanceof Player) {
                sender.sendMessage("Only console can execute this command!");
                return true;
            }
            if (args.length != 1) {
                sender.sendMessage("Usage: /swvy <PlayerName>");
                return true;
            }
            Player player = Bukkit.getPlayer((String)args[0]);
            if (player == null) {
                sender.sendMessage("Player not found!");
                return true;
            }
            Bukkit.getScheduler().runTaskLater((Plugin)this, () -> {
                player.teleport(((World)Bukkit.getWorlds().get(0)).getSpawnLocation());
                Bukkit.getScheduler().runTaskLater((Plugin)this, () -> player.setGameMode(GameMode.SPECTATOR), 5L);
            }, 20L);
            return true;
        }
        return false;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        int survivalPlayers;
        String worldName;
        if (!event.getEntity().getWorld().getName().equals("World") && !event.getEntity().getWorld().getName().equals("LobbySW")) {
            Bukkit.getScheduler().runTaskLater((Plugin)this, () -> event.getEntity().setGameMode(GameMode.SPECTATOR), 22L);
        }
        if (!(worldName = event.getEntity().getWorld().getName()).equals("World") && !worldName.equals("LobbySW") && (survivalPlayers = Bukkit.getServer().getOnlinePlayers().stream().filter(player -> player.getWorld().getName().equals(worldName) && player.getGameMode() == GameMode.SURVIVAL).collect(Collectors.toList()).size()) == 1) {
            Bukkit.getScheduler().runTaskLater((Plugin)this, () -> {
                for (Player player : Bukkit.getServer().getOnlinePlayers()) {
                    if (!player.getWorld().getName().equals(worldName) || player.getGameMode() != GameMode.SURVIVAL) continue;
                    player.setGameMode(GameMode.SPECTATOR);
                }
            }, 20L);
        }
    }
}

