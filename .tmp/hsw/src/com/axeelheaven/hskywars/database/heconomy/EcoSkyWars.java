/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.database.heconomy;

import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.database.heconomy.HWEconomy;

public class EcoSkyWars
implements HWEconomy {
    private final /* synthetic */ HData data;

    @Override
    public void removeCoins(double d) {
        this.data.removeInteger(DataType.POINTS, (int)d);
        "".length();
    }

    @Override
    public void addCoins(double d) {
        this.data.addInteger(DataType.POINTS, (int)d);
        "".length();
    }

    public EcoSkyWars(HData hData) {
        this.data = hData;
    }

    @Override
    public double getCoins() {
        return this.data.getInteger(DataType.POINTS);
    }

    @Override
    public void setCoins(double d) {
        this.data.setInteger(DataType.POINTS, (int)d);
        "".length();
    }
}

