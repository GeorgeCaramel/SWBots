/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.options.wineffects;

import org.bukkit.entity.Player;

public interface WinEffect {
    public int getPrice();

    public Object execute(Player var1);

    public String getName();

    public boolean isPermission();

    public boolean isFree();
}

