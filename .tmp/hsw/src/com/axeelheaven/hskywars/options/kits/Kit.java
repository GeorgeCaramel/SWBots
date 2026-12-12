/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.Material
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.options.kits;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.util.ItemBuilder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class Kit {
    private final /* synthetic */ List<ArenaType> arenaTypes;
    private final /* synthetic */ int price;
    private static final /* synthetic */ int[] lIIIIII;
    private final /* synthetic */ String name;
    private final /* synthetic */ List<ItemStack> contents;
    private static final /* synthetic */ String[] llIII;
    private final /* synthetic */ boolean permission;

    public void build(Player player) {
        this.contents.forEach(itemStack -> {
            if (Kit.lIlIIlIl(itemStack.getType().name().endsWith(llIII[lIIIIII[44]]) ? 1 : 0)) {
                player.getInventory().setHelmet(itemStack.clone());
                "".length();
                if (((0x8B ^ 0xB8 ^ (0x3A ^ 0x2C)) & (138 + 57 - 105 + 67 ^ 106 + 113 - 152 + 117 ^ -" ".length())) != 0) {
                    return;
                }
            } else if (Kit.lIlIIlIl(itemStack.getType().name().endsWith(llIII[lIIIIII[45]]) ? 1 : 0)) {
                player.getInventory().setChestplate(itemStack.clone());
                "".length();
                if ((0x40 ^ 0x45) <= 0) {
                    return;
                }
            } else if (Kit.lIlIIlIl(itemStack.getType().name().endsWith(llIII[lIIIIII[46]]) ? 1 : 0)) {
                player.getInventory().setLeggings(itemStack.clone());
                "".length();
                if ("  ".length() <= 0) {
                    return;
                }
            } else if (Kit.lIlIIlIl(itemStack.getType().name().endsWith(llIII[lIIIIII[47]]) ? 1 : 0)) {
                player.getInventory().setBoots(itemStack.clone());
                "".length();
                if (-" ".length() > " ".length()) {
                    return;
                }
            } else {
                ItemStack[] itemStackArray = new ItemStack[lIIIIII[1]];
                itemStackArray[Kit.lIIIIII[0]] = itemStack.clone();
                player.getInventory().addItem(itemStackArray);
                "".length();
            }
        });
    }

    private static boolean lIlIlIII(int n, int n2) {
        return n < n2;
    }

    public List<ArenaType> getArenaTypes() {
        return this.arenaTypes;
    }

    public Kit(HSkyWars hSkyWars, FileConfiguration fileConfiguration) {
        this.price = fileConfiguration.getInt(llIII[lIIIIII[0]]);
        this.permission = fileConfiguration.getBoolean(llIII[lIIIIII[1]]);
        this.name = fileConfiguration.getString(llIII[lIIIIII[2]]);
        this.contents = new ArrayList<ItemStack>();
        ArenaType[] arenaTypeArray = new ArenaType[lIIIIII[3]];
        arenaTypeArray[Kit.lIIIIII[0]] = ArenaType.RANKED;
        arenaTypeArray[Kit.lIIIIII[1]] = ArenaType.SOLO;
        arenaTypeArray[Kit.lIIIIII[2]] = ArenaType.TEAM;
        this.arenaTypes = new ArrayList<ArenaType>(Arrays.asList(arenaTypeArray));
        if (Kit.lIlIIlIl(fileConfiguration.isSet(llIII[lIIIIII[3]]) ? 1 : 0)) {
            this.arenaTypes.clear();
            fileConfiguration.getStringList(llIII[lIIIIII[4]]).forEach(string -> {
                if (Kit.lIlIIlIl(this.isArenaType((String)string) ? 1 : 0)) {
                    this.arenaTypes.add(ArenaType.valueOf(string.toUpperCase()));
                    "".length();
                }
            });
        }
        Iterator iterator = fileConfiguration.getConfigurationSection(llIII[lIIIIII[5]]).getKeys(lIIIIII[0]).iterator();
        while (Kit.lIlIIlIl(iterator.hasNext() ? 1 : 0)) {
            Object object;
            ItemBuilder itemBuilder;
            String string2 = (String)iterator.next();
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[6]]).append(string2).append(llIII[lIIIIII[7]]))) ? 1 : 0)) {
                itemBuilder = new ItemBuilder(new ItemStack(Material.matchMaterial((String)fileConfiguration.getString(String.valueOf(new StringBuilder().append(llIII[lIIIIII[8]]).append(string2).append(llIII[lIIIIII[9]])))), lIIIIII[1], Short.parseShort(fileConfiguration.getString(String.valueOf(new StringBuilder().append(llIII[lIIIIII[10]]).append(string2).append(llIII[lIIIIII[11]]))))));
                "".length();
                if (null != null) {
                    throw null;
                }
            } else {
                itemBuilder = new ItemBuilder(new ItemStack(Material.matchMaterial((String)fileConfiguration.getString(String.valueOf(new StringBuilder().append(llIII[lIIIIII[12]]).append(string2).append(llIII[lIIIIII[13]]))))));
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[14]]).append(string2).append(llIII[lIIIIII[15]]))) ? 1 : 0)) {
                itemBuilder.setAmount(fileConfiguration.getInt(String.valueOf(new StringBuilder().append(llIII[lIIIIII[16]]).append(string2).append(llIII[lIIIIII[17]]))));
                "".length();
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[18]]).append(string2).append(llIII[lIIIIII[19]]))) ? 1 : 0)) {
                itemBuilder.setLeatherArmorColor(hSkyWars.getUtil().stringToColor(fileConfiguration.getString(String.valueOf(new StringBuilder().append(llIII[lIIIIII[20]]).append(string2).append(llIII[lIIIIII[21]])))));
                "".length();
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[22]]).append(string2).append(llIII[lIIIIII[23]]))) ? 1 : 0)) {
                object = fileConfiguration.getString(String.valueOf(new StringBuilder().append(llIII[lIIIIII[24]]).append(string2).append(llIII[lIIIIII[25]]))).split(llIII[lIIIIII[26]]);
                int n = lIIIIII[0];
                int n2 = lIIIIII[0];
                int n3 = lIIIIII[0];
                if (Kit.lIlIIllI(((String[])object).length, lIIIIII[3])) {
                    if (Kit.lIlIIlIl(hSkyWars.getUtil().isNumeric(object[lIIIIII[0]]) ? 1 : 0)) {
                        n = Integer.parseInt(object[lIIIIII[0]]);
                    }
                    if (Kit.lIlIIlIl(hSkyWars.getUtil().isNumeric(object[lIIIIII[1]]) ? 1 : 0)) {
                        n2 = Integer.parseInt(object[lIIIIII[1]]);
                    }
                    if (Kit.lIlIIlIl(hSkyWars.getUtil().isNumeric(object[lIIIIII[2]]) ? 1 : 0)) {
                        n3 = Integer.parseInt(object[lIIIIII[2]]);
                    }
                }
                itemBuilder.setLeatherArmorColor(Color.fromRGB((int)n, (int)n2, (int)n3));
                "".length();
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[27]]).append(string2).append(llIII[lIIIIII[28]]))) ? 1 : 0)) {
                itemBuilder.setName(hSkyWars.text(fileConfiguration.getString(String.valueOf(new StringBuilder().append(llIII[lIIIIII[29]]).append(string2).append(llIII[lIIIIII[30]])))));
                "".length();
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[31]]).append(string2).append(llIII[lIIIIII[32]]))) ? 1 : 0)) {
                itemBuilder.setDurability((short)fileConfiguration.getInt(String.valueOf(new StringBuilder().append(llIII[lIIIIII[33]]).append(string2).append(llIII[lIIIIII[34]]))));
                "".length();
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[35]]).append(string2).append(llIII[lIIIIII[36]]))) ? 1 : 0)) {
                fileConfiguration.getStringList(String.valueOf(new StringBuilder().append(llIII[lIIIIII[37]]).append(string2).append(llIII[lIIIIII[38]]))).forEach(string -> {
                    itemBuilder.addLoreLine(hSkyWars.text((String)string));
                    "".length();
                });
            }
            if (Kit.lIlIIlIl(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llIII[lIIIIII[39]]).append(string2).append(llIII[lIIIIII[40]]))) ? 1 : 0)) {
                object = fileConfiguration.getStringList(String.valueOf(new StringBuilder().append(llIII[lIIIIII[41]]).append(string2).append(llIII[lIIIIII[42]]))).iterator();
                while (Kit.lIlIIlIl(object.hasNext() ? 1 : 0)) {
                    String string3 = (String)object.next();
                    String[] stringArray = string3.split(llIII[lIIIIII[43]]);
                    if (Kit.lIlIlIII(stringArray.length, lIIIIII[2])) {
                        "".length();
                        if (" ".length() < "   ".length()) continue;
                        throw null;
                    }
                    Enchantment[] enchantmentArray = Enchantment.values();
                    int n = enchantmentArray.length;
                    int n4 = lIIIIII[0];
                    while (Kit.lIlIlIII(n4, n)) {
                        Enchantment enchantment = enchantmentArray[n4];
                        if (Kit.lIlIIlIl(enchantment.getName().equalsIgnoreCase(stringArray[lIIIIII[0]]) ? 1 : 0)) {
                            itemBuilder.addUnsafeEnchantment(enchantment, Integer.parseInt(stringArray[lIIIIII[1]]));
                            "".length();
                            "".length();
                            if ((0x1D ^ 0x16 ^ (0x7B ^ 0x74)) <= (9 + 10 - -42 + 84 ^ 105 + 17 - -27 + 0)) break;
                            throw null;
                        }
                        ++n4;
                        "".length();
                        if ((0xBB ^ 0xBF) >= 0) continue;
                        throw null;
                    }
                    "".length();
                    if (-" ".length() < " ".length()) continue;
                    throw null;
                }
            }
            this.contents.add(itemBuilder.build());
            "".length();
            "".length();
            if ("  ".length() != (0x4F ^ 0x4B)) continue;
            throw null;
        }
    }

    private static String llIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public boolean isFree() {
        boolean bl;
        if (Kit.lIlIlIII(this.price, lIIIIII[1])) {
            bl = lIIIIII[1];
            "".length();
            if ("   ".length() == 0) {
                return (" ".length() & ~" ".length()) != 0;
            }
        } else {
            bl = lIIIIII[0];
        }
        return bl;
    }

    public String getName() {
        return this.name;
    }

    private static boolean lIlIIlIl(int n) {
        return n != 0;
    }

    private static void lIlIIlII() {
        lIIIIII = new int[49];
        Kit.lIIIIII[0] = (0xE0 ^ 0xB6 ^ (0x10 ^ 8)) & (137 + 65 - 193 + 213 ^ 100 + 19 - 87 + 112 ^ -" ".length());
        Kit.lIIIIII[1] = " ".length();
        Kit.lIIIIII[2] = "  ".length();
        Kit.lIIIIII[3] = "   ".length();
        Kit.lIIIIII[4] = 0x26 ^ 0x22;
        Kit.lIIIIII[5] = 130 + 145 - 154 + 45 ^ 84 + 23 - 9 + 65;
        Kit.lIIIIII[6] = 0xBD ^ 0xBB;
        Kit.lIIIIII[7] = 0x92 ^ 0xC3 ^ (0x77 ^ 0x21);
        Kit.lIIIIII[8] = 0x4A ^ 0x42;
        Kit.lIIIIII[9] = 77 + 88 - 93 + 80 ^ 114 + 45 - 74 + 60;
        Kit.lIIIIII[10] = 0x71 ^ 0x7B;
        Kit.lIIIIII[11] = 92 + 60 - 68 + 64 ^ 16 + 120 - -13 + 10;
        Kit.lIIIIII[12] = 44 + 157 - 197 + 155 ^ 110 + 114 - 142 + 65;
        Kit.lIIIIII[13] = 0x88 ^ 0x85;
        Kit.lIIIIII[14] = 0xD7 ^ 0xBD ^ (0x18 ^ 0x7C);
        Kit.lIIIIII[15] = 0xCF ^ 0xC0;
        Kit.lIIIIII[16] = 0x71 ^ 0xB ^ (0x55 ^ 0x3F);
        Kit.lIIIIII[17] = 0x66 ^ 0x77;
        Kit.lIIIIII[18] = 8 ^ 0x1A;
        Kit.lIIIIII[19] = 0xD ^ 0x1E;
        Kit.lIIIIII[20] = 0x2A ^ 0x3E;
        Kit.lIIIIII[21] = 0x5B ^ 0x4E;
        Kit.lIIIIII[22] = 0xA4 ^ 0xB2;
        Kit.lIIIIII[23] = 5 ^ 0x12;
        Kit.lIIIIII[24] = 0x89 ^ 0x91;
        Kit.lIIIIII[25] = 0x81 ^ 0x98;
        Kit.lIIIIII[26] = 0xCA ^ 0xC3 ^ (0x84 ^ 0x97);
        Kit.lIIIIII[27] = 0x42 ^ 0x27 ^ (0x2F ^ 0x51);
        Kit.lIIIIII[28] = 0x5A ^ 0x2C ^ (0x1A ^ 0x70);
        Kit.lIIIIII[29] = 0xAC ^ 0xB1;
        Kit.lIIIIII[30] = 0x83 ^ 0x90 ^ (0xB8 ^ 0xB5);
        Kit.lIIIIII[31] = 0x5A ^ 0x56 ^ (0x5F ^ 0x4C);
        Kit.lIIIIII[32] = 0x82 ^ 0xA2;
        Kit.lIIIIII[33] = 0x36 ^ 0x17;
        Kit.lIIIIII[34] = 0x92 ^ 0xB0;
        Kit.lIIIIII[35] = 59 + 10 - 52 + 130 ^ 129 + 23 - 128 + 152;
        Kit.lIIIIII[36] = 0xAC ^ 0x8A ^ "  ".length();
        Kit.lIIIIII[37] = 24 + 120 - -15 + 8 ^ 28 + 117 - 50 + 35;
        Kit.lIIIIII[38] = 0xDE ^ 0x80 ^ (0x2C ^ 0x54);
        Kit.lIIIIII[39] = 0x18 ^ 0x27 ^ (0x28 ^ 0x30);
        Kit.lIIIIII[40] = 0x20 ^ 8;
        Kit.lIIIIII[41] = 0x54 ^ 0x38 ^ (0xD2 ^ 0x97);
        Kit.lIIIIII[42] = 182 + 188 - 250 + 71 ^ 137 + 109 - 162 + 65;
        Kit.lIIIIII[43] = 0x72 ^ 0x59;
        Kit.lIIIIII[44] = 0xBF ^ 0x93;
        Kit.lIIIIII[45] = 0x74 ^ 0x59 ^ (0x36 ^ 0x7B) & ~(0x34 ^ 0x79);
        Kit.lIIIIII[46] = 0x7C ^ 0x27 ^ (0x71 ^ 4);
        Kit.lIIIIII[47] = 0x53 ^ 0x1A ^ (0x6B ^ 0xD);
        Kit.lIIIIII[48] = 0x74 ^ 0x44;
    }

    private static boolean lIlIIllI(int n, int n2) {
        return n == n2;
    }

    public boolean isPermission() {
        return this.permission;
    }

    private boolean isArenaType(String string) {
        try {
            ArenaType.valueOf(string.toUpperCase());
            "".length();
            return lIIIIII[1];
        }
        catch (Exception exception) {
            return lIIIIII[0];
        }
    }

    public int getPrice() {
        return this.price;
    }

    public List<ItemStack> getContents() {
        return this.contents;
    }

    private static String llIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIII[0];
        while (Kit.lIlIlIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() <= (20 + 87 - 59 + 91 ^ 72 + 128 - 108 + 51)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static String llIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        Kit.lIlIIlII();
        Kit.lIIllIlI();
    }

    private static void lIIllIlI() {
        llIII = new String[lIIIIII[48]];
        Kit.llIII[Kit.lIIIIII[0]] = Kit.llIIIl("MAY6My8tBD1pNjEKLSI=", "CcNGF");
        Kit.llIII[Kit.lIIIIII[1]] = Kit.llIIIl("CzwFHg8WPgJEFh0rHAMVCzAeBA==", "xYqjf");
        Kit.llIII[Kit.lIIIIII[2]] = Kit.llIIlI("9DgJ6xgyrReeXYjnltQDXA==", "DNriC");
        Kit.llIII[Kit.lIIIIII[3]] = Kit.llIIIl("OQAEPzgkAgNlJTMVFTg=", "JepKQ");
        Kit.llIII[Kit.lIIIIII[4]] = Kit.llIIll("USXETSaN2Bs6gRDomLQFgA==", "NMfzz");
        Kit.llIII[Kit.lIIIIII[5]] = Kit.llIIll("vi/p5xTuQss=", "ycfRd");
        Kit.llIII[Kit.lIIIIII[6]] = Kit.llIIll("x71r7WYg/xg=", "xcRLG");
        Kit.llIII[Kit.lIIIIII[7]] = Kit.llIIlI("9ZAPRqkAkIc=", "dldEE");
        Kit.llIII[Kit.lIIIIII[8]] = Kit.llIIIl("BQIUOCdC", "lvqUT");
        Kit.llIII[Kit.lIIIIII[9]] = Kit.llIIlI("8rc9CHZXocEbWI/CBjRMNw==", "DkknZ");
        Kit.llIII[Kit.lIIIIII[10]] = Kit.llIIll("1fUxYPB0CXM=", "bbBvo");
        Kit.llIII[Kit.lIIIIII[11]] = Kit.llIIIl("XgspBBc=", "poHpv");
        Kit.llIII[Kit.lIIIIII[12]] = Kit.llIIlI("mZrDg0FwORw=", "JZVhM");
        Kit.llIII[Kit.lIIIIII[13]] = Kit.llIIIl("VCMFHTUIJwUF", "zNdiP");
        Kit.llIII[Kit.lIIIIII[14]] = Kit.llIIIl("ExMsABRU", "zgImg");
        Kit.llIII[Kit.lIIIIII[15]] = Kit.llIIIl("WQYEAwEZEw==", "wgilt");
        Kit.llIII[Kit.lIIIIII[16]] = Kit.llIIIl("ICYxGyVn", "IRTvV");
        Kit.llIII[Kit.lIIIIII[17]] = Kit.llIIlI("0tVaBzP5HS4=", "rUNzt");
        Kit.llIII[Kit.lIIIIII[18]] = Kit.llIIIl("CAQAJSFP", "apeHR");
        Kit.llIII[Kit.lIIIIII[19]] = Kit.llIIlI("h0gOj94MFYpxKkI322HC0A==", "DGSUE");
        Kit.llIII[Kit.lIIIIII[20]] = Kit.llIIIl("OD0rHBl/", "QINqj");
        Kit.llIII[Kit.lIIIIII[21]] = Kit.llIIll("USeiw2NoOQvjP/cDqaiDcw==", "Ovyxy");
        Kit.llIII[Kit.lIIIIII[22]] = Kit.llIIIl("MBAnAgN3", "YdBop");
        Kit.llIII[Kit.lIIIIII[23]] = Kit.llIIlI("jSFNaM/t2zcNqksE6lskHSxK+8N2msr7", "AIEvF");
        Kit.llIII[Kit.lIIIIII[24]] = Kit.llIIlI("2g0huErK1K4=", "HSGdz");
        Kit.llIII[Kit.lIIIIII[25]] = Kit.llIIlI("xToB2tbMl2Qn7m3wHBtsm1CVfO96TE63", "ughaX");
        Kit.llIII[Kit.lIIIIII[26]] = Kit.llIIlI("GmeIFxd/orA=", "JOYaM");
        Kit.llIII[Kit.lIIIIII[27]] = Kit.llIIll("tz29MzbQMcE=", "bSPfT");
        Kit.llIII[Kit.lIIIIII[28]] = Kit.llIIIl("XAMiDwg=", "rmCbm");
        Kit.llIII[Kit.lIIIIII[29]] = Kit.llIIIl("DSUjJytK", "dQFJX");
        Kit.llIII[Kit.lIIIIII[30]] = Kit.llIIll("lsxj7X9Qwmk=", "hUrmV");
        Kit.llIII[Kit.lIIIIII[31]] = Kit.llIIll("T/8ZVXMyLqE=", "kzCxG");
        Kit.llIII[Kit.lIIIIII[32]] = Kit.llIIIl("Xi4gHgQSIzkFEQk=", "pJUle");
        Kit.llIII[Kit.lIIIIII[33]] = Kit.llIIIl("KBASHjpv", "AdwsI");
        Kit.llIII[Kit.lIIIIII[34]] = Kit.llIIll("fvImuNAnO9uK6whnXQbv/w==", "ssBrv");
        Kit.llIII[Kit.lIIIIII[35]] = Kit.llIIll("Yc43mnQkROI=", "XqBDf");
        Kit.llIII[Kit.lIIIIII[36]] = Kit.llIIlI("vYc1ts+vu2Y=", "QOMZd");
        Kit.llIII[Kit.lIIIIII[37]] = Kit.llIIlI("zALVbjAqS/Q=", "qJIII");
        Kit.llIII[Kit.lIIIIII[38]] = Kit.llIIIl("Xx06PCM=", "qqUNF");
        Kit.llIII[Kit.lIIIIII[39]] = Kit.llIIll("N4FVhdOMHRg=", "nbdzV");
        Kit.llIII[Kit.lIIIIII[40]] = Kit.llIIll("Qjg+S2xukL4W1zvoQ+wCug==", "AQQRK");
        Kit.llIII[Kit.lIIIIII[41]] = Kit.llIIIl("ACIfAjBH", "iVzoC");
        Kit.llIII[Kit.lIIIIII[42]] = Kit.llIIll("ZT+t8hDg7s6+rnhSwxhK1Q==", "GuHpN");
        Kit.llIII[Kit.lIIIIII[43]] = Kit.llIIIl("aw==", "PznDX");
        Kit.llIII[Kit.lIIIIII[44]] = Kit.llIIll("+hHv2+HZRpg=", "evKQu");
        Kit.llIII[Kit.lIIIIII[45]] = Kit.llIIIl("Gws/IDQQGDskMwE=", "DHweg");
        Kit.llIII[Kit.lIIIIII[46]] = Kit.llIIlI("Fylk9X/OCpl6rBU1BkI3Ew==", "daJTY");
        Kit.llIII[Kit.lIIIIII[47]] = Kit.llIIll("jX1dR+Y14Tk=", "brScA");
    }
}

