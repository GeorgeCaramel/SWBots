/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 */
package com.axeelheaven.hskywars.ranks;

import org.bukkit.ChatColor;

public class Rank {
    private final /* synthetic */ String name;
    private final /* synthetic */ int position;
    private final /* synthetic */ int eloNeed;
    private final /* synthetic */ String prefix;

    public Rank(String string, int n, String string2, int n2) {
        this.name = string;
        this.position = n;
        this.prefix = String.valueOf(new StringBuilder().append(string2).append(ChatColor.RESET));
        this.eloNeed = n2;
    }

    public String getName() {
        return this.name;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public int getEloNeed() {
        return this.eloNeed;
    }

    public int getPosition() {
        return this.position;
    }
}

