/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.perks;

public class PerkLevel {
    private final /* synthetic */ int price;
    private static final /* synthetic */ int[] lIIlII;
    private final /* synthetic */ int level;
    private final /* synthetic */ double percent;
    private final /* synthetic */ int seconds;

    public int getLevel() {
        return this.level;
    }

    private static void lIllIIl() {
        lIIlII = new int[2];
        PerkLevel.lIIlII[0] = " ".length();
        PerkLevel.lIIlII[1] = (0xBA ^ 0x82) & ~(0x37 ^ 0xF);
    }

    public double getPercent() {
        return this.percent;
    }

    private static boolean lIllIlI(int n, int n2) {
        return n < n2;
    }

    public int getSeconds() {
        return this.seconds;
    }

    static {
        PerkLevel.lIllIIl();
    }

    public int getPrice() {
        return this.price;
    }

    public boolean isFree() {
        boolean bl;
        if (PerkLevel.lIllIlI(this.price, lIIlII[0])) {
            bl = lIIlII[0];
            "".length();
            if (" ".length() == "  ".length()) {
                return ((0xFC ^ 0x9F ^ (0x7B ^ 0x52)) & (104 + 151 - 234 + 181 ^ 96 + 53 - 50 + 29 ^ -" ".length())) != 0;
            }
        } else {
            bl = lIIlII[1];
        }
        return bl;
    }

    public PerkLevel(int n, double d, int n2, int n3) {
        this.level = n;
        this.percent = d;
        this.price = n2;
        this.seconds = n3;
    }
}

