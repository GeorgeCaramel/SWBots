/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Sound
 */
package com.axeelheaven.hskywars.options.killsounds;

import org.bukkit.Location;
import org.bukkit.Sound;

public class HSound {
    private final /* synthetic */ float volume;
    private final /* synthetic */ String name;
    private final /* synthetic */ String playSound;
    private final /* synthetic */ float pitch;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ int price;
    private static final /* synthetic */ int[] lllllllll;

    private static void llIIIlIlIlI() {
        lllllllll = new int[2];
        HSound.lllllllll[0] = " ".length();
        HSound.lllllllll[1] = (0x5A ^ 0x11 ^ (0xC1 ^ 0xB9)) & (0x2C ^ 0x69 ^ (0x7E ^ 8) ^ -" ".length());
    }

    static {
        HSound.llIIIlIlIlI();
    }

    public boolean isFree() {
        boolean bl;
        if (HSound.llIIIlIlIll(this.price, lllllllll[0])) {
            bl = lllllllll[0];
            "".length();
            if ((0x5B ^ 0x7F ^ (0x45 ^ 0x65)) != (46 + 3 - -64 + 76 ^ 99 + 140 - 152 + 98)) {
                return ((0xD0 ^ 0xC0 ^ (0x4F ^ 0x6B)) & (0xBE ^ 0xB0 ^ (0x33 ^ 9) ^ -" ".length())) != 0;
            }
        } else {
            bl = lllllllll[1];
        }
        return bl;
    }

    public String getPlaySound() {
        return this.playSound;
    }

    private static boolean llIIIlIlIll(int n, int n2) {
        return n < n2;
    }

    public String getName() {
        return this.name;
    }

    public float getVolume() {
        return this.volume;
    }

    public HSound(String string, String string2, float f, float f2, boolean bl, int n) {
        this.playSound = string;
        this.name = string2;
        this.volume = f;
        this.pitch = f2;
        this.permission = bl;
        this.price = n;
    }

    public boolean isPermission() {
        return this.permission;
    }

    public float getPitch() {
        return this.pitch;
    }

    public int getPrice() {
        return this.price;
    }

    public void execute(Location location) {
        location.getWorld().playSound(location, Sound.valueOf((String)this.playSound.toUpperCase()), this.volume, this.pitch);
    }
}

