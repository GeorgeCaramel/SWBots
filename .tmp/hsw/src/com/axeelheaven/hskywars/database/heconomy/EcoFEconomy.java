/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.francobm.fconomy.API.CoinAPI
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.database.heconomy;

import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.database.heconomy.HWEconomy;
import com.francobm.fconomy.API.CoinAPI;
import org.bukkit.entity.Player;

public class EcoFEconomy
implements HWEconomy {
    private final /* synthetic */ HData data;

    @Override
    public void setCoins(double d) {
        CoinAPI.setCoins((Player)this.data.getPlayer(), (int)((int)d));
    }

    @Override
    public void addCoins(double d) {
        CoinAPI.addCoins((Player)this.data.getPlayer(), (int)((int)d));
    }

    @Override
    public double getCoins() {
        return CoinAPI.getCoins((Player)this.data.getPlayer());
    }

    public EcoFEconomy(HData hData) {
        this.data = hData;
    }

    @Override
    public void removeCoins(double d) {
        CoinAPI.removeCoins((Player)this.data.getPlayer(), (int)((int)d));
    }
}

