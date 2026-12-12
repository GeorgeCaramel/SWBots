/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.enchantments.EnchantmentTarget
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.enchantments.EnchantmentTarget;
import org.bukkit.inventory.ItemStack;

public class Glow
extends Enchantment {
    private static final /* synthetic */ int[] llIIlIlI;
    private static final /* synthetic */ String[] llIIIIIl;

    public boolean conflictsWith(Enchantment enchantment) {
        return llIIlIlI[0];
    }

    public String getName() {
        return llIIIIIl[llIIlIlI[0]];
    }

    private static void lIIIlIIIll() {
        llIIlIlI = new int[3];
        Glow.llIIlIlI[0] = (0x6E ^ 0x28) & ~(0x58 ^ 0x1E);
        Glow.llIIlIlI[1] = 0xFFFFFFFF & Integer.MAX_VALUE;
        Glow.llIIlIlI[2] = " ".length();
    }

    private static boolean lIIIlIIlII(int n, int n2) {
        return n < n2;
    }

    public EnchantmentTarget getItemTarget() {
        return null;
    }

    private static void lIIIIIIllI() {
        llIIIIIl = new String[llIIlIlI[2]];
        Glow.llIIIIIl[Glow.llIIlIlI[0]] = Glow.lIIIIIIlII("DCkAERAlIg==", "KEofy");
    }

    public boolean canEnchantItem(ItemStack itemStack) {
        return llIIlIlI[0];
    }

    public int getMaxLevel() {
        return llIIlIlI[1];
    }

    public Glow(int n) {
        super(n);
    }

    public int getStartLevel() {
        return llIIlIlI[2];
    }

    private static String lIIIIIIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlIlI[0];
        while (Glow.lIIIlIIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-(0xEA ^ 0xA2 ^ (0x8D ^ 0xC1)) <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        Glow.lIIIlIIIll();
        Glow.lIIIIIIllI();
    }
}

