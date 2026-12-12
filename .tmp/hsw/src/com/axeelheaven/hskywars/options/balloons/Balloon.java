/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.options.balloons;

import com.axeelheaven.hskywars.HSkyWars;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public class Balloon {
    private final /* synthetic */ int price;
    private /* synthetic */ int animation;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIlIIlI;
    private final /* synthetic */ String name;
    private final /* synthetic */ List<ItemStack> heads;
    private final /* synthetic */ boolean permission;

    public List<ItemStack> getHeads() {
        return this.heads;
    }

    public boolean isPermission() {
        return this.permission;
    }

    public String getName() {
        return this.name;
    }

    private static boolean llIlIIIIl(int n, int n2) {
        return n > n2;
    }

    public Balloon(HSkyWars hSkyWars, String string, boolean bl, int n, List<ItemStack> list) {
        this.animation = lIIlIIlI[0];
        this.plugin = hSkyWars;
        this.name = string;
        this.permission = bl;
        this.price = n;
        this.heads = list;
    }

    public boolean isAnimated() {
        boolean bl;
        if (Balloon.llIlIIIIl(this.heads.size(), lIIlIIlI[1])) {
            bl = lIIlIIlI[1];
            "".length();
            if (-" ".length() >= 0) {
                return ((14 + 42 - -27 + 65 ^ 44 + 95 - 107 + 160) & (125 + 159 - 253 + 188 ^ 1 + 62 - -78 + 2 ^ -" ".length())) != 0;
            }
        } else {
            bl = lIIlIIlI[0];
        }
        return bl;
    }

    private static boolean llIlIIIII(int n, int n2) {
        return n < n2;
    }

    private static void llIIlllll() {
        lIIlIIlI = new int[2];
        Balloon.lIIlIIlI[0] = (0x92 ^ 0xAC ^ (0x27 ^ 0x13)) & (0xF5 ^ 0xC1 ^ (0x9A ^ 0xA4) ^ -" ".length());
        Balloon.lIIlIIlI[1] = " ".length();
    }

    public int getPrice() {
        return this.price;
    }

    private static boolean llIlIIIlI(int n, int n2) {
        return n >= n2;
    }

    public boolean isFree() {
        boolean bl;
        if (Balloon.llIlIIIII(this.price, lIIlIIlI[1])) {
            bl = lIIlIIlI[1];
            "".length();
            if ((0x9D ^ 0x98) == 0) {
                return ((0x49 ^ 0x58) & ~(0x57 ^ 0x46)) != 0;
            }
        } else {
            bl = lIIlIIlI[0];
        }
        return bl;
    }

    public ItemStack getHead() {
        if (Balloon.llIlIIIIl(this.heads.size(), lIIlIIlI[1])) {
            this.animation += lIIlIIlI[1];
            if (Balloon.llIlIIIlI(this.animation, this.heads.size())) {
                this.animation = lIIlIIlI[0];
            }
        }
        return this.heads.get(this.animation);
    }

    static {
        Balloon.llIIlllll();
    }
}

