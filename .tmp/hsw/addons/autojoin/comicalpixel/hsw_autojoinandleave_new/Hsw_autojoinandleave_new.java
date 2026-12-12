/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerTeleportEvent
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.java.JavaPlugin
 */
package comicalpixel.hsw_autojoinandleave_new;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public final class Hsw_autojoinandleave_new
extends JavaPlugin
implements Listener {
    public void onEnable() {
        this.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this);
    }

    public void onDisable() {
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        PlayerInventory inventory = event.getPlayer().getInventory();
        Bukkit.getScheduler().runTaskLater((Plugin)this, () -> {
            event.getPlayer().getInventory().clear();
            ItemStack main = new ItemStack(Material.DIAMOND_HELMET);
            ItemMeta ironDoorMeta = main.getItemMeta();
            ironDoorMeta.setDisplayName("\u00a7b\u7a7a\u5c9b\u6218\u4e89\u83dc\u5355");
            event.getPlayer().getInventory().setItem(0, main);
        }, 5L);
        Bukkit.getScheduler().runTaskLater((Plugin)this, () -> {
            event.getPlayer().performCommand("/join random solo");
            event.getPlayer().performCommand("join random solo");
        }, 16L);
    }

    private void kickPlayers(String worldName) {
        for (Player player : Bukkit.getServer().getWorld(worldName).getPlayers()) {
            player.kickPlayer(" \n.");
        }
    }

    @EventHandler
    public void onPlayerTeleport(PlayerTeleportEvent event) {
        if (event.getTo().getWorld().getName().equals("LobbySW")) {
            final Player player = event.getPlayer();
            Bukkit.getScheduler().runTaskLater((Plugin)this, new Runnable(){

                @Override
                public void run() {
                    if (player.getWorld().getName().equals("LobbySW")) {
                        if (player.getGameMode() == GameMode.SURVIVAL) {
                            player.kickPlayer(" \n .");
                        }
                        if (player.getGameMode() == GameMode.ADVENTURE) {
                            player.kickPlayer(" \n .");
                        }
                    }
                }
            }, 20L);
        }
    }
}

