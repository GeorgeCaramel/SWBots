/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import org.bukkit.entity.Player;

public interface MenuActionInterface {
    public boolean execute(Player var1, String var2, MenuInterface var3);

    public String replacement(Player var1, String var2, String var3, MenuInterface var4);
}

