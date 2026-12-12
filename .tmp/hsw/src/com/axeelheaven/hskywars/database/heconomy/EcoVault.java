/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.OfflinePlayer
 */
package com.axeelheaven.hskywars.database.heconomy;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.database.heconomy.HWEconomy;
import org.bukkit.OfflinePlayer;

public class EcoVault
implements HWEconomy {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HData data;

    public EcoVault(HSkyWars hSkyWars, HData hData) {
        this.plugin = hSkyWars;
        this.data = hData;
    }

    @Override
    public void addCoins(double d) {
        this.plugin.getEconomy().depositPlayer((OfflinePlayer)this.data.getPlayer(), d);
        "".length();
    }

    @Override
    public double getCoins() {
        return this.plugin.getEconomy().getBalance((OfflinePlayer)this.data.getPlayer());
    }

    @Override
    public void removeCoins(double d) {
        this.plugin.getEconomy().withdrawPlayer((OfflinePlayer)this.data.getPlayer(), d);
        "".length();
    }

    @Override
    public void setCoins(double d) {
        this.removeCoins(this.getCoins());
        this.addCoins(d);
    }
}

