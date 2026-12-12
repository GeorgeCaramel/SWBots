/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.arenas.chests;

import com.axeelheaven.hskywars.util.ItemBuilder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

public class ChestItem {
    private /* synthetic */ int min;
    private static final /* synthetic */ int[] llIlllIll;
    private /* synthetic */ ItemStack item;
    private /* synthetic */ int max;
    private final /* synthetic */ String chest;
    private final /* synthetic */ String[] path;
    private final /* synthetic */ Random random;
    private /* synthetic */ double chance;
    private static final /* synthetic */ String[] llIlllIII;

    private static String lIlIIlIlIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIlllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIlllIll[0];
        while (ChestItem.lIlIlIIIIIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public String getChest() {
        return this.chest;
    }

    public ItemStack getItem() {
        if (ChestItem.lIlIIllllIl(this.item)) {
            this.item = this.loadItem();
        }
        if (ChestItem.lIlIIllllIl(this.item)) {
            return null;
        }
        int n = Math.abs(this.random.nextInt(this.max - this.min + llIlllIll[1]) + this.min);
        ItemStack itemStack = this.item.clone();
        itemStack.setAmount(n);
        return itemStack;
    }

    public void setMax(int n) {
        this.max = n;
    }

    private static boolean lIlIIllllIl(Object object) {
        return object == null;
    }

    private static String lIlIIlIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIlllIll[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIlllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIlIIlIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIlllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void setChance(double d) {
        this.chance = d;
    }

    private static void lIlIIllIIII() {
        llIlllIII = new String[llIlllIll[13]];
        ChestItem.llIlllIII[ChestItem.llIlllIll[0]] = ChestItem.lIlIIlIIlll("VesP6Mv7qjc=", "vvenB");
        ChestItem.llIlllIII[ChestItem.llIlllIll[1]] = ChestItem.lIlIIlIlIIl("cg==", "HsRce");
        ChestItem.llIlllIII[ChestItem.llIlllIll[2]] = ChestItem.lIlIIlIlIlI("73qw/tUycdS4GZR2RNCr3GHV5uGhf7cG", "Tjzaj");
        ChestItem.llIlllIII[ChestItem.llIlllIll[3]] = ChestItem.lIlIIlIlIIl("aGdmIzlqKC4vJD5rZA==", "JKFJW");
        ChestItem.llIlllIII[ChestItem.llIlllIll[4]] = ChestItem.lIlIIlIlIIl("cg==", "PsSSI");
        ChestItem.llIlllIII[ChestItem.llIlllIll[5]] = ChestItem.lIlIIlIIlll("mOHfV6SLca0=", "zHQfT");
        ChestItem.llIlllIII[ChestItem.llIlllIll[6]] = ChestItem.lIlIIlIIlll("tBv8sqRAM9k=", "NJsFL");
        ChestItem.llIlllIII[ChestItem.llIlllIll[8]] = ChestItem.lIlIIlIlIIl("DQ==", "RENqg");
        ChestItem.llIlllIII[ChestItem.llIlllIll[9]] = ChestItem.lIlIIlIlIlI("p1y3u5dhm+k=", "rHhyQ");
        ChestItem.llIlllIII[ChestItem.llIlllIll[10]] = ChestItem.lIlIIlIlIlI("OHhGaqLeg54=", "YayUJ");
        ChestItem.llIlllIII[ChestItem.llIlllIll[11]] = ChestItem.lIlIIlIIlll("/3vC1vl0K/Y=", "wsAcm");
    }

    private static boolean lIlIlIIIIlI(int n) {
        return n != 0;
    }

    public int getMin() {
        return this.min;
    }

    public int getMax() {
        return this.max;
    }

    private static void lIlIIllllII() {
        llIlllIll = new int[14];
        ChestItem.llIlllIll[0] = (0xF8 ^ 0x8E ^ (0x6B ^ 0x42)) & (147 + 208 - 295 + 182 ^ 122 + 78 - 142 + 115 ^ -" ".length());
        ChestItem.llIlllIll[1] = " ".length();
        ChestItem.llIlllIll[2] = "  ".length();
        ChestItem.llIlllIll[3] = "   ".length();
        ChestItem.llIlllIll[4] = 159 + 38 - 134 + 99 ^ 76 + 1 - -46 + 43;
        ChestItem.llIlllIll[5] = 102 + 48 - 129 + 124 ^ 141 + 10 - 86 + 83;
        ChestItem.llIlllIll[6] = 0x29 ^ 0x2F;
        ChestItem.llIlllIll[7] = 3 ^ 0x25;
        ChestItem.llIlllIll[8] = 0x98 ^ 0x9F;
        ChestItem.llIlllIll[9] = 0x10 ^ 0x18;
        ChestItem.llIlllIll[10] = 0xBA ^ 0xB3;
        ChestItem.llIlllIll[11] = 0x77 ^ 0x71 ^ (0x7B ^ 0x77);
        ChestItem.llIlllIll[12] = -(0xFFFFFDA1 & 0x4AFF) & (0xFFFFFFB4 & 0x6FFB);
        ChestItem.llIlllIll[13] = 0xAB ^ 0xA0;
    }

    public void setMin(int n) {
        this.min = n;
    }

    private static boolean lIlIIllllll(int n, int n2) {
        return n == n2;
    }

    private static boolean lIlIlIIIlII(int n) {
        return n < 0;
    }

    public double getChance() {
        return this.chance;
    }

    public ChestItem(String string, double d, int n, int n2, String string2) {
        this.chest = string;
        this.path = string2.split(llIlllIII[llIlllIll[0]]);
        this.random = new Random();
        this.chance = d;
        this.min = n;
        this.max = n2;
        this.item = this.loadItem();
    }

    private static boolean lIlIlIIIIIl(int n, int n2) {
        return n < n2;
    }

    private static boolean lIlIlIIIIII(int n, int n2) {
        return n >= n2;
    }

    private static int lIlIlIIIIll(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    public boolean hasChance() {
        boolean bl;
        if (ChestItem.lIlIlIIIlII(ChestItem.lIlIlIIIIll(new Random().nextInt(llIlllIll[12]), this.chance * 100.0))) {
            bl = llIlllIll[1];
            "".length();
            if ("   ".length() >= (0x6F ^ 0x6B)) {
                return ((0x4B ^ 0x16) & ~(0x7D ^ 0x20)) != 0;
            }
        } else {
            bl = llIlllIll[0];
        }
        return bl;
    }

    static {
        ChestItem.lIlIIllllII();
        ChestItem.lIlIIllIIII();
    }

    private ItemStack loadItem() {
        ItemStack itemStack;
        String[] stringArray = this.path[llIlllIll[0]].split(llIlllIII[llIlllIll[1]]);
        if (ChestItem.lIlIIllllIl(Material.matchMaterial((String)stringArray[llIlllIll[0]]))) {
            Bukkit.getConsoleSender().sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(llIlllIII[llIlllIll[2]]).append(this.path[llIlllIll[0]]).append(llIlllIII[llIlllIll[3]]).append(this.chest).append(llIlllIII[llIlllIll[4]])));
            return null;
        }
        if (ChestItem.lIlIIllllll(stringArray.length, llIlllIll[2])) {
            itemStack = new ItemStack(Material.matchMaterial((String)stringArray[llIlllIll[0]]), llIlllIll[1], Short.parseShort(stringArray[llIlllIll[1]]));
            "".length();
            if ((0x6D ^ 0x69) == 0) {
                return null;
            }
        } else {
            itemStack = new ItemStack(Material.matchMaterial((String)stringArray[llIlllIll[0]]), llIlllIll[1], llIlllIll[0]);
        }
        ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        if (ChestItem.lIlIlIIIIII(this.path.length, llIlllIll[1])) {
            int n = llIlllIll[1];
            while (ChestItem.lIlIlIIIIIl(n, this.path.length)) {
                String[] stringArray2 = this.path[n].split(llIlllIII[llIlllIll[5]]);
                if (ChestItem.lIlIlIIIIlI(stringArray2[llIlllIll[0]].equalsIgnoreCase(llIlllIII[llIlllIll[6]]) ? 1 : 0)) {
                    itemBuilder.setName(ChatColor.translateAlternateColorCodes((char)llIlllIll[7], (String)stringArray2[llIlllIll[1]].replace(llIlllIII[llIlllIll[8]], llIlllIII[llIlllIll[9]])));
                    "".length();
                }
                if (ChestItem.lIlIlIIIIlI(stringArray2[llIlllIll[0]].equalsIgnoreCase(llIlllIII[llIlllIll[10]]) ? 1 : 0)) {
                    Arrays.asList(stringArray2[llIlllIll[1]].split(llIlllIII[llIlllIll[11]])).forEach(string -> {
                        itemBuilder.addLoreLine((String)string);
                        "".length();
                    });
                }
                Enchantment[] enchantmentArray = Enchantment.values();
                int n2 = enchantmentArray.length;
                int n3 = llIlllIll[0];
                while (ChestItem.lIlIlIIIIIl(n3, n2)) {
                    Enchantment enchantment = enchantmentArray[n3];
                    if (ChestItem.lIlIlIIIIlI(enchantment.getName().equalsIgnoreCase(stringArray2[llIlllIll[0]]) ? 1 : 0)) {
                        itemBuilder.addUnsafeEnchantment(enchantment, Integer.parseInt(stringArray2[llIlllIll[1]]));
                        "".length();
                        "".length();
                        if (((0x11 ^ 0x28) & ~(0 ^ 0x39)) == ((0x40 ^ 0x7A) & ~(0xBD ^ 0x87))) break;
                        return null;
                    }
                    ++n3;
                    "".length();
                    if (null == null) continue;
                    return null;
                }
                ++n;
                "".length();
                if (" ".length() != 0) continue;
                return null;
            }
        }
        return itemBuilder.build();
    }
}

