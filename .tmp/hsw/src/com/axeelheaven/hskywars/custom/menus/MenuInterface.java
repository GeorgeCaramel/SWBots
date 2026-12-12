/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.inventory.Inventory
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.custom.menus.MenuIcon;
import com.axeelheaven.hskywars.custom.menus.MenuType;
import java.util.HashMap;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;

public interface MenuInterface {
    public MenuInterface open();

    public String getName();

    public Inventory getInventory();

    public FileConfiguration getConfig();

    public MenuInterface onClose(InventoryCloseEvent var1);

    public HashMap<Integer, MenuIcon> getIcons();

    public MenuInterface onClick(InventoryClickEvent var1);

    public MenuInterface update();

    public MenuInterface update(int var1);

    public MenuType getType();

    public MenuInterface close();
}

