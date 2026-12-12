/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.options.killeffects;

import org.bukkit.entity.Player;

public interface KillEffect {
    public String getName();

    public boolean isPermission();

    public int getPrice();

    public boolean isFree();

    public String getType();

    public Object execute(Player var1, Player var2);
}

