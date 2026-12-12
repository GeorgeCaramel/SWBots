/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.database;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.GameEloChangeEvent;
import com.axeelheaven.hskywars.api.events.GameUpdateLevelEvent;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.database.DataCache;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.InventoryData;
import com.axeelheaven.hskywars.database.heconomy.EcoSkyWars;
import com.axeelheaven.hskywars.database.heconomy.HWEconomy;
import com.axeelheaven.hskywars.util.Tagged;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.plugin.Plugin;

public class HData {
    private final /* synthetic */ Player player;
    private final /* synthetic */ Tagged tagged;
    private static final /* synthetic */ String[] llIllIlIl;
    private static final /* synthetic */ int[] lllIIIlll;
    private final /* synthetic */ InventoryData inventoryData;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ HWEconomy economy;
    private final /* synthetic */ HashMap<String, DataCache> dataCache;

    public HData setDouble(DataType dataType, double d) {
        this.getCache(dataType).setResult(d);
        return this;
    }

    private static boolean lIlIllllIll(int n, int n2) {
        return n != n2;
    }

    public Tagged getTagged() {
        return this.tagged;
    }

    public HashMap<String, String> getHasMap(DataType dataType) {
        return this.getCache(dataType).getHashMap();
    }

    public void removeCache(DataType dataType) {
        this.dataCache.remove(dataType.getIdentifier());
        "".length();
    }

    public void setEconomy(HWEconomy hWEconomy) {
        this.economy = hWEconomy;
    }

    public HData addCache(String string, Object object, Boolean bl) {
        this.dataCache.put(string, new DataCache(string, object, bl, llIllIlIl[lllIIIlll[4]]));
        "".length();
        return this;
    }

    public int getInteger(DataType dataType) {
        return (Integer)this.getCache(dataType).getResult();
    }

    private static void lIlIllIlIlI() {
        lllIIIlll = new int[47];
        HData.lllIIIlll[0] = (0x7B ^ 0x38 ^ (0x5E ^ 0x39)) & (0x4D ^ 0x35 ^ (0xE6 ^ 0xBA) ^ -" ".length());
        HData.lllIIIlll[1] = " ".length();
        HData.lllIIIlll[2] = "  ".length();
        HData.lllIIIlll[3] = "   ".length();
        HData.lllIIIlll[4] = 55 + 123 - 65 + 44 ^ 8 + 62 - -51 + 32;
        HData.lllIIIlll[5] = 0x2D ^ 0x28;
        HData.lllIIIlll[6] = 0xB2 ^ 0xB4;
        HData.lllIIIlll[7] = 0x93 ^ 0x94;
        HData.lllIIIlll[8] = 57 + 175 - 190 + 141 ^ 20 + 49 - 7 + 129;
        HData.lllIIIlll[9] = 91 + 37 - 65 + 87 ^ 134 + 136 - 139 + 28;
        HData.lllIIIlll[10] = 5 + 135 - 83 + 92 ^ 150 + 48 - 110 + 71;
        HData.lllIIIlll[11] = 0x1D ^ 0x16;
        HData.lllIIIlll[12] = 0x47 ^ 0x4B;
        HData.lllIIIlll[13] = 0xA8 ^ 0xA5;
        HData.lllIIIlll[14] = 0x27 ^ 0x29;
        HData.lllIIIlll[15] = 0xA6 ^ 0xA9;
        HData.lllIIIlll[16] = 0xD9 ^ 0x9C ^ (0x97 ^ 0xC2);
        HData.lllIIIlll[17] = 7 ^ 0x16;
        HData.lllIIIlll[18] = 0x9B ^ 0x89;
        HData.lllIIIlll[19] = 0xF4 ^ 0x9F ^ (0xC8 ^ 0xB0);
        HData.lllIIIlll[20] = 0x92 ^ 0x8B ^ (0x5D ^ 0x50);
        HData.lllIIIlll[21] = -" ".length();
        HData.lllIIIlll[22] = 0xBC ^ 0xA9;
        HData.lllIIIlll[23] = 0x9F ^ 0x89;
        HData.lllIIIlll[24] = 0x45 ^ 0x52;
        HData.lllIIIlll[25] = 38 + 92 - 109 + 111 ^ 117 + 9 - 51 + 81;
        HData.lllIIIlll[26] = 57 + 92 - 114 + 149 ^ 79 + 36 - 86 + 132;
        HData.lllIIIlll[27] = 23 + 176 - 135 + 121 ^ 115 + 139 - 122 + 31;
        HData.lllIIIlll[28] = 0x69 ^ 0x1B ^ (0xE8 ^ 0x81);
        HData.lllIIIlll[29] = 72 + 157 - 172 + 120 ^ 117 + 65 - 100 + 91;
        HData.lllIIIlll[30] = 36 + 128 - 155 + 174 ^ 161 + 81 - 193 + 121;
        HData.lllIIIlll[31] = 0x10 ^ 0xE;
        HData.lllIIIlll[32] = 158 + 89 - 147 + 69 ^ 104 + 77 - 122 + 123;
        HData.lllIIIlll[33] = 0x4E ^ 0x73 ^ (0x4B ^ 0x56);
        HData.lllIIIlll[34] = 0x67 ^ 7 ^ (0x40 ^ 1);
        HData.lllIIIlll[35] = 0x2E ^ 0xC;
        HData.lllIIIlll[36] = 0x5D ^ 0x6C ^ (0x80 ^ 0x92);
        HData.lllIIIlll[37] = 0xB7 ^ 0x93;
        HData.lllIIIlll[38] = 0x79 ^ 0x18 ^ (0xEC ^ 0xA8);
        HData.lllIIIlll[39] = " ".length() ^ (0x3B ^ 0x1C);
        HData.lllIIIlll[40] = 0x82 ^ 0xA5;
        HData.lllIIIlll[41] = 0xF3 ^ 0xC5 ^ (0x27 ^ 0x39);
        HData.lllIIIlll[42] = 0x7D ^ 0x37 ^ (0x38 ^ 0x5B);
        HData.lllIIIlll[43] = 0x1C ^ 0x38 ^ (0x77 ^ 0x79);
        HData.lllIIIlll[44] = 0x44 ^ 0x29 ^ (0x4B ^ 0xD);
        HData.lllIIIlll[45] = 101 + 107 - 135 + 72 ^ 27 + 161 - 7 + 8;
        HData.lllIIIlll[46] = 0x44 ^ 0x38 ^ (4 ^ 0x55);
    }

    public boolean getBoolean(DataType dataType) {
        return (Boolean)this.getCache(dataType).getResult();
    }

    public HashMap<String, DataCache> getCache() {
        return this.dataCache;
    }

    private DataCache getCache(DataType dataType) {
        if (HData.lIlIlllIllI((Object)dataType)) {
            this.plugin.getLogger().log(Level.WARNING, String.valueOf(new StringBuilder().append(llIllIlIl[lllIIIlll[2]]).append(dataType.toString()).append(llIllIlIl[lllIIIlll[3]])));
        }
        if (HData.lIlIlllIlll(this.dataCache.containsKey(dataType.getIdentifier()) ? 1 : 0)) {
            return this.addCache(dataType).getCache(dataType);
        }
        return this.dataCache.get(dataType.getIdentifier());
    }

    static {
        HData.lIlIllIlIlI();
        HData.lIlIlIIIlIl();
    }

    public String serialize() {
        String string = null;
        Iterator<DataCache> iterator = this.dataCache.values().iterator();
        while (HData.lIlIllIllII(iterator.hasNext() ? 1 : 0)) {
            String string2;
            Iterator<String> iterator2;
            Object object;
            DataCache dataCache = iterator.next();
            if (HData.lIlIlllIlll(dataCache.isSave() ? 1 : 0)) {
                "".length();
                if (null == null) continue;
                return null;
            }
            Object object2 = dataCache.getResult();
            if (HData.lIlIllIllII(dataCache.getType().equalsIgnoreCase(llIllIlIl[lllIIIlll[7]]) ? 1 : 0)) {
                if (HData.lIlIllIllII(dataCache.getList().isEmpty() ? 1 : 0)) {
                    object2 = llIllIlIl[lllIIIlll[8]];
                    "".length();
                    if (-(28 + 14 - -61 + 24 ^ (0x46 ^ 0x3C)) >= 0) {
                        return null;
                    }
                } else {
                    object = new ArrayList();
                    iterator2 = dataCache.getList().iterator();
                    while (HData.lIlIllIllII(iterator2.hasNext() ? 1 : 0)) {
                        string2 = iterator2.next();
                        if (HData.lIlIlllIlll(object.contains(String.valueOf(string2)) ? 1 : 0)) {
                            object.add(String.valueOf(string2));
                            "".length();
                        }
                        "".length();
                        if ((0x19 ^ 0xD ^ (0x54 ^ 0x45)) != 0) continue;
                        return null;
                    }
                    object2 = object;
                    "".length();
                    if ("   ".length() < "   ".length()) {
                        return null;
                    }
                }
            } else if (HData.lIlIllIllII(dataCache.getType().equalsIgnoreCase(llIllIlIl[lllIIIlll[9]]) ? 1 : 0)) {
                object = null;
                if (HData.lIlIllIllII(dataCache.getHashMap().isEmpty() ? 1 : 0)) {
                    object = llIllIlIl[lllIIIlll[10]];
                    "".length();
                    if (-"   ".length() >= 0) {
                        return null;
                    }
                } else {
                    iterator2 = dataCache.getHashMap().keySet().iterator();
                    while (HData.lIlIllIllII(iterator2.hasNext() ? 1 : 0)) {
                        string2 = iterator2.next();
                        if (HData.lIlIlllIllI(object)) {
                            object = String.valueOf(new StringBuilder().append(string2).append(llIllIlIl[lllIIIlll[11]]).append(dataCache.getHashMap().get(string2)));
                            "".length();
                            if (null != null) {
                                return null;
                            }
                        } else {
                            object = String.valueOf(new StringBuilder().append((String)object).append(llIllIlIl[lllIIIlll[12]]).append(string2).append(llIllIlIl[lllIIIlll[13]]).append(dataCache.getHashMap().get(string2)));
                        }
                        "".length();
                        if (((0x74 ^ 0x49 ^ (0xB7 ^ 0x9D)) & (0xFF ^ 0x9A ^ (0xD1 ^ 0xA3) ^ -" ".length())) < "   ".length()) continue;
                        return null;
                    }
                }
                object2 = object;
            }
            if (HData.lIlIlllIllI(string)) {
                string = String.valueOf(new StringBuilder().append(dataCache.getIdentifier()).append(llIllIlIl[lllIIIlll[14]]).append(object2).append(llIllIlIl[lllIIIlll[15]]).append(dataCache.getType()));
                "".length();
                if (-(0xB9 ^ 0xBD) > 0) {
                    return null;
                }
            } else {
                string = String.valueOf(new StringBuilder().append(string).append(llIllIlIl[lllIIIlll[16]]).append(dataCache.getIdentifier()).append(llIllIlIl[lllIIIlll[17]]).append(object2).append(llIllIlIl[lllIIIlll[18]]).append(dataCache.getType()));
            }
            "".length();
            if ("  ".length() > ((0xA7 ^ 0x90) & ~(0x94 ^ 0xA3))) continue;
            return null;
        }
        return string;
    }

    public Object getObject(DataType dataType) {
        return this.getCache(dataType).getResult();
    }

    private static int lIlIlllIIll(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    private static void lIlIlIIIlIl() {
        llIllIlIl = new String[lllIIIlll[46]];
        HData.llIllIlIl[HData.lllIIIlll[0]] = HData.lIlIIIlllIl("5RdnsuJUh2ItFivE9Us57s4+pcWXcB8F", "gerUY");
        HData.llIllIlIl[HData.lllIIIlll[1]] = HData.lIlIIIllllI("JxQtIy0vBQ==", "CqKBX");
        HData.llIllIlIl[HData.lllIIIlll[2]] = HData.lIlIIIlllIl("t0P8d0H3XqPFlE//5fLSv+WJ6RotUzxE", "YwpoT");
        HData.llIllIlIl[HData.lllIIIlll[3]] = HData.lIlIIIlllll("YRF31grLcCE=", "cxneS");
        HData.llIllIlIl[HData.lllIIIlll[4]] = HData.lIlIIIlllll("herEtiNSYjk=", "dgBDA");
        HData.llIllIlIl[HData.lllIIIlll[5]] = HData.lIlIIIllllI("Ly8eAhocOQ0TAiokDxRYNjoPFRcnLw==", "CJhgv");
        HData.llIllIlIl[HData.lllIIIlll[6]] = HData.lIlIIIlllll("D0yyXzyMFCYS4fghx5lubPaibcEBAr/q3I2H7RjR7mrwMQoG9U3Ylq5yPVwG/5SD", "NzwYE");
        HData.llIllIlIl[HData.lllIIIlll[7]] = HData.lIlIIIllllI("KCAcNg==", "DIoBl");
        HData.llIllIlIl[HData.lllIIIlll[8]] = HData.lIlIIIllllI("GwYvLg==", "usCBS");
        HData.llIllIlIl[HData.lllIIIlll[9]] = HData.lIlIIIllllI("OCYcMiwxNw==", "PGoZA");
        HData.llIllIlIl[HData.lllIIIlll[10]] = HData.lIlIIIllllI("KSQoIg==", "GQDNV");
        HData.llIllIlIl[HData.lllIIIlll[11]] = HData.lIlIIIllllI("XQ==", "qHSBO");
        HData.llIllIlIl[HData.lllIIIlll[12]] = HData.lIlIIIlllIl("xncbsKx1bmw=", "ILCyB");
        HData.llIllIlIl[HData.lllIIIlll[13]] = HData.lIlIIIlllIl("6UfaIH2uto8=", "DHAHc");
        HData.llIllIlIl[HData.lllIIIlll[14]] = HData.lIlIIIlllll("K7vQsq2dAoI=", "DaFJQ");
        HData.llIllIlIl[HData.lllIIIlll[15]] = HData.lIlIIIlllIl("99UcC0vLaU8=", "luDAg");
        HData.llIllIlIl[HData.lllIIIlll[16]] = HData.lIlIIIlllll("mAp5zNvAcpI=", "LKnJA");
        HData.llIllIlIl[HData.lllIIIlll[17]] = HData.lIlIIIllllI("Qw==", "xlFZJ");
        HData.llIllIlIl[HData.lllIIIlll[18]] = HData.lIlIIIlllll("hBZQrUORXC4=", "BNejQ");
        HData.llIllIlIl[HData.lllIIIlll[19]] = HData.lIlIIIlllIl("bOz8dZtdHR4=", "kDeVP");
        HData.llIllIlIl[HData.lllIIIlll[20]] = HData.lIlIIIlllIl("RmNKQVcdseY=", "dSMDY");
        HData.llIllIlIl[HData.lllIIIlll[22]] = HData.lIlIIIlllIl("zbF8P5A4l1M=", "iAUdf");
        HData.llIllIlIl[HData.lllIIIlll[23]] = HData.lIlIIIlllll("9XQWNBS3ptU=", "vtISN");
        HData.llIllIlIl[HData.lllIIIlll[24]] = HData.lIlIIIlllIl("7NqNOh+kbWc=", "AfERc");
        HData.llIllIlIl[HData.lllIIIlll[25]] = HData.lIlIIIlllIl("HUlSfwa+Hp8=", "xAtpb");
        HData.llIllIlIl[HData.lllIIIlll[26]] = HData.lIlIIIlllIl("3RCpTBMKW4U=", "lgJEI");
        HData.llIllIlIl[HData.lllIIIlll[27]] = HData.lIlIIIlllIl("iWWLgh2oUl0=", "JmElD");
        HData.llIllIlIl[HData.lllIIIlll[28]] = HData.lIlIIIlllIl("zdbdsnouL4s=", "QhhNv");
        HData.llIllIlIl[HData.lllIIIlll[29]] = HData.lIlIIIlllll("ebISup0ol4w=", "cKnKH");
        HData.llIllIlIl[HData.lllIIIlll[30]] = HData.lIlIIIlllIl("29u6xLnGGZM=", "vqMpn");
        HData.llIllIlIl[HData.lllIIIlll[31]] = HData.lIlIIIlllIl("0qv4suIzNtw=", "oSXxj");
        HData.llIllIlIl[HData.lllIIIlll[32]] = HData.lIlIIIlllll("WgH+GNQZUO4=", "QeaZR");
        HData.llIllIlIl[HData.lllIIIlll[33]] = HData.lIlIIIllllI("MQ==", "laSdi");
        HData.llIllIlIl[HData.lllIIIlll[34]] = HData.lIlIIIlllIl("s2bfLru63iA=", "EmKkq");
        HData.llIllIlIl[HData.lllIIIlll[35]] = HData.lIlIIIlllIl("3EM0P14/tzE=", "djhWj");
        HData.llIllIlIl[HData.lllIIIlll[36]] = HData.lIlIIIlllIl("TYKw6YqnCZQ=", "ItNTz");
        HData.llIllIlIl[HData.lllIIIlll[37]] = HData.lIlIIIlllll("R8GEs2iZSW9RRMsuJuxgeORXwnrNni7P", "eUcLh");
        HData.llIllIlIl[HData.lllIIIlll[38]] = HData.lIlIIIllllI("DSEBPg==", "cTmRy");
        HData.llIllIlIl[HData.lllIIIlll[39]] = HData.lIlIIIllllI("JQAiHA==", "KuNpd");
        HData.llIllIlIl[HData.lllIIIlll[40]] = HData.lIlIIIllllI("SmI=", "pXmgC");
        HData.llIllIlIl[HData.lllIIIlll[41]] = HData.lIlIIIlllIl("sM1OyJ/z7zM=", "yMYVX");
        HData.llIllIlIl[HData.lllIIIlll[42]] = HData.lIlIIIlllll("bUqR2+pdKn8=", "DMkYW");
        HData.llIllIlIl[HData.lllIIIlll[43]] = HData.lIlIIIlllIl("hfB8endVMvM=", "NCFPx");
        HData.llIllIlIl[HData.lllIIIlll[44]] = HData.lIlIIIllllI("Zw==", "GrnKg");
        HData.llIllIlIl[HData.lllIIIlll[45]] = HData.lIlIIIlllll("nJc41Syor/JG3vC1thAiOA==", "zuqAC");
    }

    public double getDouble(DataType dataType) {
        return (Double)this.getCache(dataType).getResult();
    }

    private static boolean lIlIlllIlII(int n) {
        return n >= 0;
    }

    public void resetGame() {
        this.setObject(DataType.ARENA_SPAWN, null);
        "".length();
        this.setObject(DataType.ARENA, null);
        "".length();
        this.setObject(DataType.TEAM, null);
        "".length();
        this.setInteger(DataType.GAME_KILLS, lllIIIlll[0]);
        "".length();
        this.getList(DataType.CHALLENGES).clear();
        this.setString(DataType.CHEST_VOTE, null);
        "".length();
        this.setString(DataType.PROJECTILE_VOTE, null);
        "".length();
        this.setString(DataType.HEALTH_VOTE, null);
        "".length();
        this.setString(DataType.TIME_VOTE, null);
        "".length();
        this.setString(DataType.EVENTS_VOTE, null);
        "".length();
        this.plugin.getBalloonManager().remove(this.player);
        this.player.setCanPickupItems(lllIIIlll[1]);
        this.player.spigot().setCollidesWithEntities(lllIIIlll[1]);
        this.plugin.getNametagAPI().update(this.player);
        this.plugin.getNmsInterface().removeArrows(this.player);
        this.plugin.getNmsInterface().sendActionBar(this.player, llIllIlIl[lllIIIlll[42]]);
        this.plugin.getNmsInterface().sendTitle(this.player, llIllIlIl[lllIIIlll[43]], llIllIlIl[lllIIIlll[44]], lllIIIlll[20], lllIIIlll[20], lllIIIlll[20]);
    }

    public HData setString(DataType dataType, String string) {
        this.getCache(dataType).setResult(string);
        return this;
    }

    private static boolean lIlIllIllII(int n) {
        return n != 0;
    }

    private static boolean lIlIllIlIll(int n, int n2) {
        return n < n2;
    }

    public InventoryData getInventoryData() {
        return this.inventoryData;
    }

    public HData(HSkyWars hSkyWars, Player player) {
        this.plugin = hSkyWars;
        this.player = player;
        this.dataCache = new HashMap();
        this.tagged = new Tagged();
        DataType[] dataTypeArray = DataType.values();
        int n = dataTypeArray.length;
        int n2 = lllIIIlll[0];
        while (HData.lIlIllIlIll(n2, n)) {
            DataType dataType = dataTypeArray[n2];
            DataCache dataCache = new DataCache(dataType.getIdentifier(), dataType.getDefault(), dataType.isSave(), dataType.getType());
            if (HData.lIlIllIllII(dataType.equals((Object)DataType.LANG) ? 1 : 0)) {
                dataCache.setResult(hSkyWars.getSettings().getString(llIllIlIl[lllIIIlll[0]]));
            }
            if (HData.lIlIllIllII(dataType.equals((Object)DataType.CAGE) ? 1 : 0)) {
                dataCache.setResult(hSkyWars.getCages().getString(llIllIlIl[lllIIIlll[1]]));
            }
            if (HData.lIlIllIllII(dataType.equals((Object)DataType.ELO_RANK) ? 1 : 0)) {
                dataCache.setResult(hSkyWars.getRankManager().getDefaultRank().getName());
            }
            if (HData.lIlIllIllII(dataType.equals((Object)DataType.TAUNT) ? 1 : 0)) {
                dataCache.setResult(hSkyWars.getTauntManager().getDefaultTaunt());
            }
            this.dataCache.put(dataType.getIdentifier(), dataCache);
            "".length();
            ++n2;
            "".length();
            if (null == null) continue;
            throw null;
        }
        this.inventoryData = new InventoryData();
        this.economy = new EcoSkyWars(this);
    }

    public HData removeInteger(DataType dataType, int n) {
        int n2 = this.getInteger(dataType) - n;
        if (HData.lIlIllIlIll(n2, lllIIIlll[1])) {
            n2 = lllIIIlll[0];
        }
        this.setInteger(dataType, n2);
        "".length();
        if (HData.lIlIllIllII(dataType.equals((Object)DataType.ELO) ? 1 : 0)) {
            this.plugin.getServer().getPluginManager().callEvent((Event)new GameEloChangeEvent(this.player));
        }
        return this;
    }

    public HWEconomy getEconomy() {
        return this.economy;
    }

    public void stopTimePlayed(ArenaType arenaType) {
        if (HData.lIlIlllllIl(this.getObject(DataType.TIME_DATE))) {
            long l = new Date().getTime() - ((Date)this.getObject(DataType.TIME_DATE)).getTime();
            int n = (int)(l / 1000L);
            if (HData.lIlIllIllII(arenaType.equals((Object)ArenaType.TEAM) ? 1 : 0)) {
                this.addInteger(DataType.TEAM_TIME_PLAYED, n);
                "".length();
                "".length();
                if (null != null) {
                    return;
                }
            } else if (HData.lIlIllIllII(arenaType.equals((Object)ArenaType.RANKED) ? 1 : 0)) {
                this.addInteger(DataType.RANKED_TIME_PLAYED, n);
                "".length();
                "".length();
                if ("  ".length() < 0) {
                    return;
                }
            } else {
                this.addInteger(DataType.SOLO_TIME_PLAYED, n);
                "".length();
            }
            this.setObject(DataType.TIME_DATE, null);
            "".length();
        }
    }

    private static boolean lIlIlllllIl(Object object) {
        return object != null;
    }

    public HData addInteger(DataType dataType, int n) {
        this.getCache(dataType).setResult(this.getInteger(dataType) + n);
        if (HData.lIlIllIllII(dataType.equals((Object)DataType.ELO) ? 1 : 0)) {
            this.plugin.getServer().getPluginManager().callEvent((Event)new GameEloChangeEvent(this.player));
        }
        return this;
    }

    public HData addDouble(DataType dataType, double d) {
        double d2 = this.getDouble(dataType) + d;
        if (HData.lIlIllIllII(dataType.equals((Object)DataType.EXPERIENCE) ? 1 : 0) && HData.lIlIlllIlII(HData.lIlIlllIIll(d2, this.getXpToNextLevel()))) {
            d2 = 0.0;
            this.addInteger(DataType.LEVEL, lllIIIlll[1]);
            "".length();
            this.plugin.getServer().getPluginManager().callEvent((Event)new GameUpdateLevelEvent(this.player));
        }
        this.getCache(dataType).setResult(d2);
        return this;
    }

    public List<String> getList(DataType dataType) {
        return this.getCache(dataType).getList();
    }

    private static boolean lIlIlllIllI(Object object) {
        return object == null;
    }

    private static String lIlIIIlllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HData deserialize(String string) {
        String[] stringArray = string.split(llIllIlIl[lllIIIlll[19]]);
        int n = lllIIIlll[0];
        while (HData.lIlIllIlIll(n, stringArray.length)) {
            String[] stringArray2 = stringArray[n].split(llIllIlIl[lllIIIlll[20]]);
            if (HData.lIlIllIlIll(stringArray2.length, lllIIIlll[3])) {
                "".length();
                if (-(3 ^ 6) >= 0) {
                    return null;
                }
            } else {
                DataType dataType = DataType.valueOf(stringArray2[lllIIIlll[0]].toUpperCase());
                if (HData.lIlIlllIllI((Object)dataType)) {
                    "".length();
                    if (((0x34 ^ 0x3C) & ~(6 ^ 0xE) & ~((2 ^ 0x5C) & ~(0x43 ^ 0x1D))) > 0) {
                        return null;
                    }
                } else {
                    String string2 = stringArray2[lllIIIlll[2]].toLowerCase();
                    int n2 = lllIIIlll[21];
                    switch (string2.hashCode()) {
                        case 64711720: {
                            if (!HData.lIlIllIllII(string2.equals(llIllIlIl[lllIIIlll[22]]) ? 1 : 0)) break;
                            n2 = lllIIIlll[0];
                            "".length();
                            if (null == null) break;
                            return null;
                        }
                        case 104431: {
                            if (!HData.lIlIllIllII(string2.equals(llIllIlIl[lllIIIlll[23]]) ? 1 : 0)) break;
                            n2 = lllIIIlll[1];
                            "".length();
                            if ("  ".length() == "  ".length()) break;
                            return null;
                        }
                        case 3322014: {
                            if (!HData.lIlIllIllII(string2.equals(llIllIlIl[lllIIIlll[24]]) ? 1 : 0)) break;
                            n2 = lllIIIlll[2];
                            "".length();
                            if ("  ".length() != ((0x98 ^ 0xA1) & ~(0xBA ^ 0x83))) break;
                            return null;
                        }
                        case -1325958191: {
                            if (!HData.lIlIllIllII(string2.equals(llIllIlIl[lllIIIlll[25]]) ? 1 : 0)) break;
                            n2 = lllIIIlll[3];
                            "".length();
                            if (-"  ".length() <= 0) break;
                            return null;
                        }
                        case -891985903: {
                            if (!HData.lIlIllIllII(string2.equals(llIllIlIl[lllIIIlll[26]]) ? 1 : 0)) break;
                            n2 = lllIIIlll[4];
                            "".length();
                            if (((0x5E ^ 0xE) & ~(0x62 ^ 0x32)) != "   ".length()) break;
                            return null;
                        }
                        case 697541006: {
                            if (!HData.lIlIllIllII(string2.equals(llIllIlIl[lllIIIlll[27]]) ? 1 : 0)) break;
                            n2 = lllIIIlll[5];
                        }
                    }
                    switch (n2) {
                        case 0: {
                            this.setBoolean(dataType, Boolean.parseBoolean(stringArray2[lllIIIlll[1]]));
                            "".length();
                            "".length();
                            if (-" ".length() != "   ".length()) break;
                            return null;
                        }
                        case 1: {
                            if (HData.lIlIllIllII(dataType.equals((Object)DataType.ELO) ? 1 : 0)) {
                                this.setString(DataType.ELO_RANK, this.plugin.getRankManager().getRank(Integer.parseInt(stringArray2[lllIIIlll[1]])).getName());
                                "".length();
                            }
                            this.setInteger(dataType, Integer.parseInt(stringArray2[lllIIIlll[1]]));
                            "".length();
                            "".length();
                            if ("  ".length() != " ".length()) break;
                            return null;
                        }
                        case 2: {
                            if (HData.lIlIllIllII(stringArray2[lllIIIlll[1]].equalsIgnoreCase(llIllIlIl[lllIIIlll[28]]) ? 1 : 0)) {
                                "".length();
                                if (-" ".length() != (0x2D ^ 0x13 ^ (0x8C ^ 0xB6))) break;
                                return null;
                            }
                            String string3 = stringArray2[lllIIIlll[1]].replace(llIllIlIl[lllIIIlll[29]], llIllIlIl[lllIIIlll[30]]).replace(llIllIlIl[lllIIIlll[31]], llIllIlIl[lllIIIlll[32]]).replace(llIllIlIl[lllIIIlll[33]], llIllIlIl[lllIIIlll[34]]);
                            this.getList(dataType).addAll(Arrays.asList(string3.split(llIllIlIl[lllIIIlll[35]])));
                            "".length();
                            "".length();
                            if (null == null) break;
                            return null;
                        }
                        case 3: {
                            this.setDouble(dataType, Double.parseDouble(stringArray2[lllIIIlll[1]]));
                            "".length();
                            "".length();
                            if ((0xD3 ^ 0x8D ^ (0xD3 ^ 0x89)) >= 0) break;
                            return null;
                        }
                        case 4: {
                            if (HData.lIlIllIllII(dataType.equals((Object)DataType.LANG) ? 1 : 0) && HData.lIlIllIllII(stringArray2[lllIIIlll[1]].equalsIgnoreCase(llIllIlIl[lllIIIlll[36]]) ? 1 : 0)) {
                                stringArray2[HData.lllIIIlll[1]] = this.plugin.getSettings().getString(llIllIlIl[lllIIIlll[37]]);
                            }
                            if (HData.lIlIllIllII(dataType.equals((Object)DataType.TAUNT) ? 1 : 0) && HData.lIlIllIllII(stringArray2[lllIIIlll[1]].equalsIgnoreCase(llIllIlIl[lllIIIlll[38]]) ? 1 : 0)) {
                                stringArray2[HData.lllIIIlll[1]] = this.plugin.getTauntManager().getDefaultTaunt();
                            }
                            if (HData.lIlIllIllII(dataType.equals((Object)DataType.ELO_RANK) ? 1 : 0)) {
                                "".length();
                                if (-"   ".length() <= 0) break;
                                return null;
                            }
                            this.setString(dataType, String.valueOf(stringArray2[lllIIIlll[1]]));
                            "".length();
                            "".length();
                            if (-(0x6F ^ 0x24 ^ (0x4C ^ 3)) < 0) break;
                            return null;
                        }
                        case 5: {
                            String[] stringArray3;
                            if (HData.lIlIllIllII(stringArray2[lllIIIlll[1]].equalsIgnoreCase(llIllIlIl[lllIIIlll[39]]) ? 1 : 0)) {
                                "".length();
                                if (-(0xBC ^ 0xB8) <= 0) break;
                                return null;
                            }
                            HashMap<String, String> hashMap = new HashMap<String, String>();
                            String[] stringArray4 = stringArray3 = stringArray2[lllIIIlll[1]].split(llIllIlIl[lllIIIlll[40]]);
                            int n3 = stringArray4.length;
                            int n4 = lllIIIlll[0];
                            while (HData.lIlIllIlIll(n4, n3)) {
                                String string4 = stringArray4[n4];
                                String[] stringArray5 = string4.split(llIllIlIl[lllIIIlll[41]]);
                                hashMap.put(stringArray5[lllIIIlll[0]], stringArray5[lllIIIlll[1]]);
                                "".length();
                                ++n4;
                                "".length();
                                if (null == null) continue;
                                return null;
                            }
                            this.setHashMap(dataType, hashMap);
                            "".length();
                            "".length();
                            if (((0x27 ^ 0x4F ^ (0x2B ^ 0x7E)) & (37 + 32 - -60 + 37 ^ 147 + 75 - 129 + 62 ^ -" ".length())) == 0) break;
                            return null;
                        }
                        default: {
                            this.setObject(dataType, stringArray2[lllIIIlll[1]]);
                            "".length();
                        }
                    }
                }
            }
            ++n;
            "".length();
            if (null == null) continue;
            return null;
        }
        if (HData.lIlIllllIll(this.getInteger(DataType.SEASON), this.plugin.getRankManager().getSeason().getSeason())) {
            DataType[] dataTypeArray = new DataType[lllIIIlll[11]];
            dataTypeArray[HData.lllIIIlll[0]] = DataType.RANKED_KILLS;
            dataTypeArray[HData.lllIIIlll[1]] = DataType.RANKED_DEATHS;
            dataTypeArray[HData.lllIIIlll[2]] = DataType.RANKED_WINS;
            dataTypeArray[HData.lllIIIlll[3]] = DataType.RANKED_SHOTS;
            dataTypeArray[HData.lllIIIlll[4]] = DataType.RANKED_HITS;
            dataTypeArray[HData.lllIIIlll[5]] = DataType.RANKED_PLAYED;
            dataTypeArray[HData.lllIIIlll[6]] = DataType.RANKED_BLOCKS_BROKEN;
            dataTypeArray[HData.lllIIIlll[7]] = DataType.RANKED_BLOCKS_PLACED;
            dataTypeArray[HData.lllIIIlll[8]] = DataType.RANKED_WALKED;
            dataTypeArray[HData.lllIIIlll[9]] = DataType.RANKED_TIME_PLAYED;
            dataTypeArray[HData.lllIIIlll[10]] = DataType.ELO;
            List<DataType> list = Arrays.asList(dataTypeArray);
            this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> {
                HData hData = this.plugin.getGameManager().getData(this.player);
                list.forEach(dataType -> {
                    hData.setInteger((DataType)((Object)((Object)dataType)), lllIIIlll[0]);
                    "".length();
                });
                hData.setInteger(DataType.SEASON, this.plugin.getRankManager().getSeason().getSeason());
                "".length();
                this.setString(DataType.ELO_RANK, this.plugin.getRankManager().getDefaultRank().getName());
                "".length();
                System.out.println(String.valueOf(new StringBuilder().append(llIllIlIl[lllIIIlll[45]]).append(this.player.getName())));
            }, 20L);
            "".length();
        }
        return this;
    }

    public HData addCache(String string, Object object, Boolean bl, String string2) {
        this.dataCache.put(string, new DataCache(string, object, bl, string2));
        "".length();
        return this;
    }

    public HData addCache(DataType dataType) {
        this.dataCache.put(dataType.getIdentifier(), new DataCache(dataType.getIdentifier(), dataType.getDefault(), dataType.isSave(), dataType.getType()));
        "".length();
        return this;
    }

    public HData setObject(DataType dataType, Object object) {
        this.getCache(dataType).setResult(object);
        return this;
    }

    public HData setBoolean(DataType dataType, Boolean bl) {
        this.getCache(dataType).setResult(bl);
        return this;
    }

    private static boolean lIlIlllIlll(int n) {
        return n == 0;
    }

    public boolean isCache(DataType dataType) {
        return this.dataCache.containsKey(dataType.getIdentifier());
    }

    private static String lIlIIIllllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIIlll[0];
        while (HData.lIlIllIlIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() >= -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public double getXpToNextLevel() {
        double d = this.plugin.getSettings().getDouble(llIllIlIl[lllIIIlll[5]]);
        if (HData.lIlIllIllII(this.plugin.getSettings().getBoolean(llIllIlIl[lllIIIlll[6]]) ? 1 : 0)) {
            d *= (double)this.getInteger(DataType.LEVEL);
        }
        return d;
    }

    public String getString(DataType dataType) {
        return (String)this.getCache(dataType).getResult();
    }

    public Player getPlayer() {
        return this.player;
    }

    public HData setInteger(DataType dataType, int n) {
        this.getCache(dataType).setResult(n);
        return this;
    }

    public HData setHashMap(DataType dataType, HashMap hashMap) {
        this.getCache(dataType).setHashMap(hashMap);
        return this;
    }

    private static String lIlIIIlllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void startTimePlayed() {
        this.setObject(DataType.TIME_DATE, new Date());
        "".length();
    }
}

