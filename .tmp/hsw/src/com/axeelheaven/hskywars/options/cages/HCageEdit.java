/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.cages;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.cages.HCage;
import com.axeelheaven.hskywars.util.Corners;

public class HCageEdit {
    private final /* synthetic */ HCage cage;
    private final /* synthetic */ Corners corners;
    private /* synthetic */ int price;
    private static final /* synthetic */ int[] lllIIllI;
    private /* synthetic */ int refresh;
    private /* synthetic */ boolean permission;
    private /* synthetic */ int spaceBetween;
    private final /* synthetic */ String name;

    public void setPrice(int n) {
        this.price = n;
    }

    public void setRefresh(int n) {
        this.refresh = n;
    }

    public boolean isPermission() {
        return this.permission;
    }

    public int getRefresh() {
        return this.refresh;
    }

    public HCage getCage() {
        return this.cage;
    }

    public int getSpaceBetween() {
        return this.spaceBetween;
    }

    public void setSpaceBetween(int n) {
        this.spaceBetween = n;
    }

    public int getPrice() {
        return this.price;
    }

    public String getName() {
        return this.name;
    }

    static {
        HCageEdit.lIIllIIIlI();
    }

    private static void lIIllIIIlI() {
        lllIIllI = new int[2];
        HCageEdit.lllIIllI[0] = 0xA4 ^ 0xB3 ^ (0x39 ^ 0x24);
        HCageEdit.lllIIllI[1] = 0x99 ^ 0x9C;
    }

    public void setPermission(boolean bl) {
        this.permission = bl;
    }

    public Corners getCorners() {
        return this.corners;
    }

    public HCageEdit(HSkyWars hSkyWars, String string) {
        this.refresh = lllIIllI[0];
        this.spaceBetween = lllIIllI[1];
        this.name = string;
        this.cage = new HCage(hSkyWars, string);
        this.corners = new Corners(string);
    }
}

