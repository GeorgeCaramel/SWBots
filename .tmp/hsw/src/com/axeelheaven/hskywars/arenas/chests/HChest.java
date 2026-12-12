/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.arenas.chests;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.chests.ChestItem;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class HChest {
    private static final /* synthetic */ int[] lIIlIlIlII;
    private final /* synthetic */ int minItems;
    private final /* synthetic */ String name;
    private static final /* synthetic */ String[] lIIlIIlIII;
    private final /* synthetic */ List<ChestItem> islandItems;
    private final /* synthetic */ int maxItems;
    private final /* synthetic */ Random random;
    private final /* synthetic */ List<ChestItem> centerItems;

    private static void llIllllIIIl() {
        lIIlIlIlII = new int[30];
        HChest.lIIlIlIlII[0] = " ".length() & ~" ".length();
        HChest.lIIlIlIlII[1] = " ".length();
        HChest.lIIlIlIlII[2] = "  ".length();
        HChest.lIIlIlIlII[3] = "   ".length();
        HChest.lIIlIlIlII[4] = 0xE3 ^ 0xA6 ^ (0x1A ^ 0x5B);
        HChest.lIIlIlIlII[5] = 0x49 ^ 0x4C ^ (0x68 ^ 0x36) & ~(0xD ^ 0x53);
        HChest.lIIlIlIlII[6] = 72 + 48 - 66 + 75 ^ 107 + 46 - 76 + 58;
        HChest.lIIlIlIlII[7] = 151 + 146 - 206 + 68 ^ 111 + 29 - 124 + 136;
        HChest.lIIlIlIlII[8] = 87 + 118 - 77 + 2 ^ 19 + 74 - 64 + 109;
        HChest.lIIlIlIlII[9] = 0x21 ^ 0x28;
        HChest.lIIlIlIlII[10] = 0xFD ^ 0x9B ^ (2 ^ 0x6E);
        HChest.lIIlIlIlII[11] = 0x62 ^ 0x69;
        HChest.lIIlIlIlII[12] = -(0xFFFFAE83 & 0x797F) & (0xFFFFFFFF & 0x29F6);
        HChest.lIIlIlIlII[13] = 0xA3 ^ 0xAF;
        HChest.lIIlIlIlII[14] = 91 + 44 - 111 + 132 ^ 5 + 130 - 20 + 30;
        HChest.lIIlIlIlII[15] = 0x38 ^ 0x36;
        HChest.lIIlIlIlII[16] = 0x22 ^ 0x2D;
        HChest.lIIlIlIlII[17] = 0x8A ^ 0x9A;
        HChest.lIIlIlIlII[18] = 0xD5 ^ 0xC4;
        HChest.lIIlIlIlII[19] = 25 + 53 - -70 + 19 ^ 177 + 85 - 190 + 109;
        HChest.lIIlIlIlII[20] = 0x48 ^ 0x5B;
        HChest.lIIlIlIlII[21] = 0x8F ^ 0x9B;
        HChest.lIIlIlIlII[22] = 46 + 123 - 57 + 19 ^ 103 + 1 - 65 + 111;
        HChest.lIIlIlIlII[23] = 0x47 ^ 0x39 ^ (0xEB ^ 0x83);
        HChest.lIIlIlIlII[24] = 0x41 ^ 0x74 ^ (0xA3 ^ 0x81);
        HChest.lIIlIlIlII[25] = 0x5B ^ 0x43;
        HChest.lIIlIlIlII[26] = 0x2C ^ 0x35;
        HChest.lIIlIlIlII[27] = 0xB3 ^ 0xA9;
        HChest.lIIlIlIlII[28] = 0xDA ^ 0x9A ^ (0x12 ^ 0x49);
        HChest.lIIlIlIlII[29] = 0xA9 ^ 0xB5;
    }

    private static boolean llIllllIllI(Object object) {
        return object != null;
    }

    private boolean siContieneItem(Inventory inventory, ItemStack itemStack) {
        int n = lIIlIlIlII[0];
        while (HChest.llIllllIlII(n, inventory.getSize())) {
            if (HChest.llIllllIllI(inventory.getItem(n))) {
                if (HChest.llIllllIIll(inventory.getItem(n).getType().equals((Object)Material.AIR) ? 1 : 0)) {
                    "".length();
                    if ((0xB7 ^ 0xBC ^ (0x51 ^ 0x5E)) < (37 + 100 - 40 + 67 ^ 18 + 89 - 32 + 85)) {
                        return ((3 ^ 0x5E ^ " ".length() & ~" ".length()) & (56 + 125 - 156 + 184 ^ 81 + 38 - 113 + 134 ^ -" ".length())) != 0;
                    }
                } else {
                    String[] stringArray = itemStack.getType().toString().split(lIIlIIlIII[lIIlIlIlII[13]]);
                    String[] stringArray2 = inventory.getItem(n).getType().toString().split(lIIlIIlIII[lIIlIlIlII[14]]);
                    if (HChest.llIllllIlIl(stringArray.length, lIIlIlIlII[1]) && HChest.llIllllIlIl(stringArray2.length, lIIlIlIlII[1]) && HChest.llIllllIIll(stringArray[lIIlIlIlII[1]].equals(stringArray2[lIIlIlIlII[1]]) ? 1 : 0)) {
                        return lIIlIlIlII[1];
                    }
                    if (HChest.llIllllIIll(inventory.getItem(n).equals((Object)itemStack) ? 1 : 0)) {
                        return lIIlIlIlII[1];
                    }
                    if (HChest.llIllllIIll(inventory.getItem(n).getType().equals((Object)itemStack.getType()) ? 1 : 0)) {
                        return lIIlIlIlII[1];
                    }
                }
            }
            ++n;
            "".length();
            if ("  ".length() != (0xA8 ^ 0x8A ^ (0x37 ^ 0x11))) continue;
            return ((4 + 39 - -86 + 32 ^ 61 + 139 - 131 + 79) & (80 + 3 - 3 + 104 ^ 107 + 129 - 137 + 42 ^ -" ".length())) != 0;
        }
        return lIIlIlIlII[0];
    }

    public List<ChestItem> getCenterItems() {
        return this.centerItems;
    }

    private static boolean llIlllllIII(Object object) {
        return object == null;
    }

    private static boolean llIllllIlll(Object object, Object object2) {
        return object != object2;
    }

    private int getAvailableSlot(Inventory inventory) {
        int n = this.random.nextInt(inventory.getSize());
        if (HChest.llIllllIllI(inventory.getItem(n))) {
            return this.getAvailableSlot(inventory);
        }
        return n;
    }

    private static boolean llIllllIlII(int n, int n2) {
        return n < n2;
    }

    static {
        HChest.llIllllIIIl();
        HChest.llIllllIIII();
    }

    private static void llIllllIIII() {
        lIIlIIlIII = new String[lIIlIlIlII[29]];
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[0]] = HChest.llIllIlIIll("JRIWHz04EBFFOT8ZPQIgMxoR", "VwbkT");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[1]] = HChest.llIllIlIIll("IDUTHCI9NxRGJjIoOAE/Nj0U", "SPghK");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[2]] = HChest.llIllIlIIll("FwMQMCgKARdqLwULAQ==", "dfdDA");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[3]] = HChest.llIllIlIlII("O87HGuyzqB0=", "nUtdG");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[4]] = HChest.llIllIlIlIl("VEzupCqoNRg=", "hoMHj");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[5]] = HChest.llIllIlIlIl("piVel6gFW4M=", "ajvno");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[6]] = HChest.llIllIlIIll("CyAjAwAa", "hEMwe");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[7]] = HChest.llIllIlIlIl("tGabANMFujg=", "mNzsV");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[8]] = HChest.llIllIlIlIl("oFHUNPnlpDc=", "Uiwba");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[9]] = HChest.llIllIlIIll("KiAQAjc=", "CTuoD");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[10]] = HChest.llIllIlIlII("L6OeQCXQQqU=", "OfVcE");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[11]] = HChest.llIllIlIlII("O61Gq32nImY=", "LTBHB");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[13]] = HChest.llIllIlIlII("Yrbt/6ODA8M=", "sxoPC");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[14]] = HChest.llIllIlIlIl("qJnq1syHgQs=", "YsRjR");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[15]] = HChest.llIllIlIIll("bA==", "LOaFO");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[16]] = HChest.llIllIlIIll("XA==", "sKUEY");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[17]] = HChest.llIllIlIlII("5/RUI7MDJUU=", "OyZNT");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[18]] = HChest.llIllIlIlIl("WRsKBReMy18=", "xnmND");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[19]] = HChest.llIllIlIlII("0SoqHbo8cgFhQ9TeRMx0TaOCLt51x301", "UIdJs");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[20]] = HChest.llIllIlIIll("d2c7Cnk2LzcXLXVl", "UGRdY");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[21]] = HChest.llIllIlIIll("bFY=", "NxSbN");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[22]] = HChest.llIllIlIIll("ag==", "JQsUq");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[23]] = HChest.llIllIlIIll("VQ==", "ztipP");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[24]] = HChest.llIllIlIIll("UQ==", "tBANd");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[25]] = HChest.llIllIlIlII("7TAW6wXv0KI=", "IGtGk");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[26]] = HChest.llIllIlIlIl("A0QaIGOv9qbSLqJWDxzcxJHKxF2ZktvG", "iYhoI");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[27]] = HChest.llIllIlIlIl("79ufdF6z96Ka1QcJ3fxfTg==", "DbysV");
        HChest.lIIlIIlIII[HChest.lIIlIlIlII[28]] = HChest.llIllIlIIll("bU8=", "OaVVI");
    }

    public String getName() {
        return this.name;
    }

    private static String llIllIlIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIlIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIllllIIlI(int n) {
        return n == 0;
    }

    private int itemsPerChest() {
        return Math.abs(this.random.nextInt(this.maxItems - this.minItems + lIIlIlIlII[1]) + this.minItems);
    }

    private static boolean llIllllIIll(int n) {
        return n != 0;
    }

    private static String llIllIlIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIlIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIllIlIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlIlII[0];
        while (HChest.llIllllIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((4 ^ 0) >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private int countItems(Inventory inventory) {
        int n = lIIlIlIlII[0];
        ItemStack[] itemStackArray = inventory.getContents();
        int n2 = itemStackArray.length;
        int n3 = lIIlIlIlII[0];
        while (HChest.llIllllIlII(n3, n2)) {
            ItemStack itemStack = itemStackArray[n3];
            if (HChest.llIllllIllI(itemStack) && HChest.llIllllIlll(itemStack.getType(), Material.AIR)) {
                ++n;
            }
            ++n3;
            "".length();
            if (null == null) continue;
            return (0xC7 ^ 0x9D) & ~(0xEE ^ 0xB4);
        }
        return n;
    }

    private static boolean llIllllIlIl(int n, int n2) {
        return n > n2;
    }

    public void refill(Inventory inventory, boolean bl, boolean bl2) {
        int n;
        inventory.clear();
        if (HChest.llIllllIIlI(bl ? 1 : 0)) {
            n = this.itemsPerChest();
            "".length();
            if (-(0x94 ^ 0xBE ^ (0x12 ^ 0x3D)) >= 0) {
                return;
            }
        } else {
            int n2;
            int n3 = this.itemsPerChest() + this.itemsPerChest() / lIIlIlIlII[2];
            if (HChest.llIllllIIll(bl2 ? 1 : 0)) {
                n2 = lIIlIlIlII[2];
                "".length();
                if (" ".length() >= "  ".length()) {
                    return;
                }
            } else {
                n2 = lIIlIlIlII[0];
            }
            n = n3 - n2;
        }
        int n4 = n;
        int n5 = lIIlIlIlII[0];
        while (HChest.llIllllIlII(this.countItems(inventory), n4)) {
            ChestItem chestItem;
            ChestItem chestItem2;
            if (HChest.llIllllIlIl(n5, lIIlIlIlII[12])) {
                "".length();
                if ("  ".length() == "  ".length()) break;
                return;
            }
            if (HChest.llIllllIIll(bl2 ? 1 : 0)) {
                chestItem2 = this.centerItems.get(this.random.nextInt(this.centerItems.size()));
                "".length();
                if ("   ".length() != "   ".length()) {
                    return;
                }
            } else {
                chestItem2 = this.islandItems.get(this.random.nextInt(this.islandItems.size()));
            }
            if (HChest.llIllllIIll((chestItem = chestItem2).hasChance() ? 1 : 0) && HChest.llIllllIIlI(this.siContieneItem(inventory, chestItem.getItem()) ? 1 : 0)) {
                inventory.setItem(this.getAvailableSlot(inventory), chestItem.getItem());
            }
            ++n5;
            "".length();
            if ((0xCB ^ 0x8E ^ (0x48 ^ 9)) > 0) continue;
            return;
        }
    }

    public HChest(HSkyWars hSkyWars, FileConfiguration fileConfiguration, File file) {
        this.random = new Random();
        this.minItems = fileConfiguration.getInt(lIIlIIlIII[lIIlIlIlII[0]]);
        this.maxItems = fileConfiguration.getInt(lIIlIIlIII[lIIlIlIlII[1]]);
        this.name = fileConfiguration.getString(lIIlIIlIII[lIIlIlIlII[2]]);
        this.islandItems = new ArrayList<ChestItem>();
        this.centerItems = new ArrayList<ChestItem>();
        if (HChest.llIllllIIlI(fileConfiguration.isSet(lIIlIIlIII[lIIlIlIlII[3]]) ? 1 : 0)) {
            fileConfiguration.set(lIIlIIlIII[lIIlIlIlII[4]], (Object)fileConfiguration.getStringList(lIIlIIlIII[lIIlIlIlII[5]]));
            fileConfiguration.set(lIIlIIlIII[lIIlIlIlII[6]], fileConfiguration.getStringList(lIIlIIlIII[lIIlIlIlII[7]]).subList(lIIlIlIlII[0], fileConfiguration.getStringList(lIIlIIlIII[lIIlIlIlII[8]]).size() / lIIlIlIlII[2]));
            fileConfiguration.set(lIIlIIlIII[lIIlIlIlII[9]], null);
            try {
                fileConfiguration.save(file);
                "".length();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            if (((1 ^ 0x5E) & ~(0x39 ^ 0x66)) != 0) {
                throw null;
            }
        }
        fileConfiguration.getStringList(lIIlIIlIII[lIIlIlIlII[10]]).forEach(string -> {
            String[] stringArray = string.split(lIIlIIlIII[lIIlIlIlII[22]]);
            String[] stringArray2 = stringArray[lIIlIlIlII[1]].split(lIIlIIlIII[lIIlIlIlII[23]]);
            ChestItem chestItem = new ChestItem(this.name, Double.parseDouble(stringArray[lIIlIlIlII[0]].replace(lIIlIIlIII[lIIlIlIlII[24]], lIIlIIlIII[lIIlIlIlII[25]])), Integer.parseInt(stringArray2[lIIlIlIlII[0]]), Integer.parseInt(stringArray2[lIIlIlIlII[1]]), stringArray[lIIlIlIlII[2]]);
            if (HChest.llIlllllIII(chestItem.getItem())) {
                hSkyWars.getUtil().console(String.valueOf(new StringBuilder().append(lIIlIIlIII[lIIlIlIlII[26]]).append((String)string).append(lIIlIIlIII[lIIlIlIlII[27]]).append(this.name).append(lIIlIIlIII[lIIlIlIlII[28]])));
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                this.islandItems.add(chestItem);
                "".length();
            }
        });
        fileConfiguration.getStringList(lIIlIIlIII[lIIlIlIlII[11]]).forEach(string -> {
            String[] stringArray = string.split(lIIlIIlIII[lIIlIlIlII[15]]);
            String[] stringArray2 = stringArray[lIIlIlIlII[1]].split(lIIlIIlIII[lIIlIlIlII[16]]);
            ChestItem chestItem = new ChestItem(this.name, Double.parseDouble(stringArray[lIIlIlIlII[0]].replace(lIIlIIlIII[lIIlIlIlII[17]], lIIlIIlIII[lIIlIlIlII[18]])), Integer.parseInt(stringArray2[lIIlIlIlII[0]]), Integer.parseInt(stringArray2[lIIlIlIlII[1]]), stringArray[lIIlIlIlII[2]]);
            if (HChest.llIlllllIII(chestItem.getItem())) {
                hSkyWars.getUtil().console(String.valueOf(new StringBuilder().append(lIIlIIlIII[lIIlIlIlII[19]]).append((String)string).append(lIIlIIlIII[lIIlIlIlII[20]]).append(this.name).append(lIIlIIlIII[lIIlIlIlII[21]])));
                "".length();
                if (" ".length() >= (0x17 ^ 0x13)) {
                    return;
                }
            } else {
                this.centerItems.add(chestItem);
                "".length();
            }
        });
    }

    public List<ChestItem> getIslandItems() {
        return this.islandItems;
    }
}

