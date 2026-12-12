/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import com.axeelheaven.hskywars.options.wineffects.WinEffectChickens;
import com.axeelheaven.hskywars.options.wineffects.WinEffectDragon;
import com.axeelheaven.hskywars.options.wineffects.WinEffectFireworks;
import com.axeelheaven.hskywars.options.wineffects.WinEffectFlyCarpet;
import com.axeelheaven.hskywars.options.wineffects.WinEffectHole;
import com.axeelheaven.hskywars.options.wineffects.WinEffectIceWalker;
import com.axeelheaven.hskywars.options.wineffects.WinEffectNotes;
import com.axeelheaven.hskywars.options.wineffects.WinEffectSheeps;
import com.axeelheaven.hskywars.options.wineffects.WinEffectShield;
import com.axeelheaven.hskywars.options.wineffects.WinEffectThunder;
import com.axeelheaven.hskywars.options.wineffects.WinEffectVulcan;
import com.axeelheaven.hskywars.options.wineffects.WinEffectVulcanWool;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class WinEffectManager {
    private /* synthetic */ String defaultWinEffect;
    private static final /* synthetic */ String[] lllllllIl;
    private final /* synthetic */ HashMap<String, WinEffect> winEffects;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIlIIlII;

    private static String llIIIllIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlIIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlIIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        WinEffectManager.llIlIIIIIII();
        WinEffectManager.llIIIlllIIl();
    }

    public HashMap<String, WinEffect> getWinEffects() {
        return this.winEffects;
    }

    private static String llIIIllIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIlIIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIlIIlII[0];
        while (WinEffectManager.llIlIIIIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIIIlllIIl() {
        lllllllIl = new String[lIIIlIIlII[23]];
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[0]] = WinEffectManager.llIIIlIlIIl("Ru0oRPtcksVgXpfj02BkrU8jTVs0C0S/", "SWFhT");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[1]] = WinEffectManager.llIIIlIlIIl("d9WGoUx74fp9i5XIFr96E2dqk8cmFogN", "GOnml");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[2]] = WinEffectManager.llIIIlIlIIl("tFUQu0ZKmz48H49k9Hwfnw==", "wIgiQ");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[3]] = WinEffectManager.llIIIlIlIIl("FSi5LI/03G5HQwJ7h0J3bpNDdbHvXll/", "ZVoxl");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[4]] = WinEffectManager.llIIIllIIIl("ITAULBMwPx8QAiU=", "VYzsv");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[5]] = WinEffectManager.llIIIllIIIl("GSIdHS0ILRYhPB1l", "nKsBH");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[6]] = WinEffectManager.llIIIllIIIl("aBoxEAMvGScLASg=", "FjTbn");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[7]] = WinEffectManager.llIIIllIIIl("GjwrLg4LMyASHx57", "mUEqk");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[8]] = WinEffectManager.llIIIllIIlI("Ses7hsorWw4=", "RXOYe");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[9]] = WinEffectManager.llIIIllIIlI("HNS7YoHq2fTYJ7BQAJLL1g==", "iblZm");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[10]] = WinEffectManager.llIIIllIIlI("eyyCYmmW7p0=", "eicgu");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[11]] = WinEffectManager.llIIIlIlIIl("Qe2Uu74bvcfpKHi1yCgUww==", "xTnWH");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[12]] = WinEffectManager.llIIIlIlIIl("Sy5jFfDOo0A7WqR82KOKPw==", "CcxqC");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[13]] = WinEffectManager.llIIIllIIlI("O1KMxyLd6sE=", "FdUMX");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[14]] = WinEffectManager.llIIIllIIlI("FdXXMZ8TZK0=", "uDFyP");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[15]] = WinEffectManager.llIIIllIIIl("MjA4OiEDKg==", "fXMTE");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[16]] = WinEffectManager.llIIIllIIlI("akZOgbq018k=", "FvfkZ");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[17]] = WinEffectManager.llIIIlIlIIl("plLVINzM3uJSeVsUNRXNdg==", "HJLks");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[18]] = WinEffectManager.llIIIlIlIIl("yH92Ud+aU5w=", "IQXDL");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[19]] = WinEffectManager.llIIIllIIIl("ERkrDQ==", "YvGhH");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[20]] = WinEffectManager.llIIIlIlIIl("vbpltYXvJME=", "EWspG");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[21]] = WinEffectManager.llIIIllIIlI("Mn19UqbRJqA6W5NmwEiPwg==", "hcSgQ");
        WinEffectManager.lllllllIl[WinEffectManager.lIIIlIIlII[22]] = WinEffectManager.llIIIllIIlI("CvOlmqoJwCxoziFu7h7MNQ==", "qbouy");
    }

    private static void llIlIIIIIII() {
        lIIIlIIlII = new int[24];
        WinEffectManager.lIIIlIIlII[0] = (27 + 150 - 100 + 86 ^ 75 + 18 - 84 + 124) & (0xE6 ^ 0xA0 ^ (0x25 ^ 0x45) ^ -" ".length());
        WinEffectManager.lIIIlIIlII[1] = " ".length();
        WinEffectManager.lIIIlIIlII[2] = "  ".length();
        WinEffectManager.lIIIlIIlII[3] = "   ".length();
        WinEffectManager.lIIIlIIlII[4] = 101 + 90 - 150 + 148 ^ 134 + 16 - -5 + 30;
        WinEffectManager.lIIIlIIlII[5] = 0xE0 ^ 0xAF ^ (0xFB ^ 0xB1);
        WinEffectManager.lIIIlIIlII[6] = 0x74 ^ 0x6F ^ (1 ^ 0x1C);
        WinEffectManager.lIIIlIIlII[7] = 0x91 ^ 0x96;
        WinEffectManager.lIIIlIIlII[8] = 0x2C ^ 0x24;
        WinEffectManager.lIIIlIIlII[9] = 0x35 ^ 0x27 ^ (0x1E ^ 5);
        WinEffectManager.lIIIlIIlII[10] = 5 + 112 - 45 + 114 ^ 44 + 82 - -38 + 12;
        WinEffectManager.lIIIlIIlII[11] = 0x9B ^ 0x90;
        WinEffectManager.lIIIlIIlII[12] = 0x67 ^ 0xB ^ (0x28 ^ 0x48);
        WinEffectManager.lIIIlIIlII[13] = 121 + 78 - 84 + 88 ^ 146 + 3 - 129 + 178;
        WinEffectManager.lIIIlIIlII[14] = 0xE ^ 0x44 ^ (0x22 ^ 0x66);
        WinEffectManager.lIIIlIIlII[15] = 0x6C ^ 0x63;
        WinEffectManager.lIIIlIIlII[16] = 79 + 22 - 83 + 172 ^ 66 + 15 - -67 + 26;
        WinEffectManager.lIIIlIIlII[17] = 0x5E ^ 0x4F;
        WinEffectManager.lIIIlIIlII[18] = 0x42 ^ 0x50;
        WinEffectManager.lIIIlIIlII[19] = 0x1E ^ 0x37 ^ (0x5D ^ 0x67);
        WinEffectManager.lIIIlIIlII[20] = 124 + 20 - 115 + 114 ^ 96 + 14 - 56 + 101;
        WinEffectManager.lIIIlIIlII[21] = 0xF3 ^ 0xA5 ^ (0x46 ^ 5);
        WinEffectManager.lIIIlIIlII[22] = 0x37 ^ 0x7D ^ (0xCF ^ 0x93);
        WinEffectManager.lIIIlIIlII[23] = 0x15 ^ 2;
    }

    private static boolean llIlIIIIIlI(int n) {
        return n != 0;
    }

    private static boolean llIlIIIIlII(int n, int n2) {
        return n < n2;
    }

    public WinEffectManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.winEffects = new HashMap();
        this.reload();
    }

    public void reload() {
        if (WinEffectManager.llIlIIIIIIl(this.plugin.getWineffects().isSet(lllllllIl[lIIIlIIlII[0]]) ? 1 : 0)) {
            this.plugin.getWineffects().set(lllllllIl[lIIIlIIlII[1]], lllllllIl[lIIIlIIlII[2]]);
            this.plugin.getWineffects().save().reload();
        }
        this.defaultWinEffect = this.plugin.getWineffects().getString(lllllllIl[lIIIlIIlII[3]]);
        this.winEffects.clear();
        HConfiguration hConfiguration = this.plugin.getWineffects();
        Iterator iterator = hConfiguration.getConfigurationSection(lllllllIl[lIIIlIIlII[4]]).getKeys(lIIIlIIlII[0]).iterator();
        while (WinEffectManager.llIlIIIIIlI(iterator.hasNext() ? 1 : 0)) {
            WinEffect winEffect;
            String string = (String)iterator.next();
            boolean bl = hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lllllllIl[lIIIlIIlII[5]]).append(string).append(lllllllIl[lIIIlIIlII[6]])));
            String string2 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lllllllIl[lIIIlIIlII[7]]).append(string).append(lllllllIl[lIIIlIIlII[8]])));
            int n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lllllllIl[lIIIlIIlII[9]]).append(string).append(lllllllIl[lIIIlIIlII[10]])));
            if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[11]]) ? 1 : 0)) {
                winEffect = new WinEffectFireworks(this.plugin, n, bl);
                "".length();
                if ("  ".length() < " ".length()) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[12]]) ? 1 : 0)) {
                winEffect = new WinEffectChickens(this.plugin, n, bl);
                "".length();
                if ("   ".length() == 0) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[13]]) ? 1 : 0)) {
                winEffect = new WinEffectNotes(this.plugin, n, bl);
                "".length();
                if (-" ".length() > "  ".length()) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[14]]) ? 1 : 0)) {
                winEffect = new WinEffectShield(this.plugin, n, bl);
                "".length();
                if (-" ".length() != -" ".length()) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[15]]) ? 1 : 0)) {
                winEffect = new WinEffectThunder(this.plugin, n, bl);
                "".length();
                if (null != null) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[16]]) ? 1 : 0)) {
                winEffect = new WinEffectVulcan(this.plugin, n, bl);
                "".length();
                if (-"   ".length() > 0) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[17]]) ? 1 : 0)) {
                winEffect = new WinEffectVulcanWool(this.plugin, n, bl);
                "".length();
                if (" ".length() < " ".length()) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[18]]) ? 1 : 0)) {
                winEffect = new WinEffectDragon(this.plugin, n, bl);
                "".length();
                if ("   ".length() == " ".length()) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[19]]) ? 1 : 0)) {
                winEffect = new WinEffectHole(this.plugin, n, bl);
                "".length();
                if ((0x69 ^ 0x41 ^ (0x3A ^ 0x16)) == 0) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[20]]) ? 1 : 0)) {
                winEffect = new WinEffectSheeps(this.plugin, n, bl);
                "".length();
                if (((28 + 51 - -3 + 59 ^ 33 + 100 - 47 + 42) & (0xE1 ^ 0x8F ^ (8 ^ 0x6B) ^ -" ".length())) == " ".length()) {
                    return;
                }
            } else if (WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[21]]) ? 1 : 0)) {
                winEffect = new WinEffectFlyCarpet(this.plugin, n, bl);
                "".length();
                if (-" ".length() >= " ".length()) {
                    return;
                }
            } else {
                if (!WinEffectManager.llIlIIIIIlI(string2.equalsIgnoreCase(lllllllIl[lIIIlIIlII[22]]) ? 1 : 0)) continue;
                winEffect = new WinEffectIceWalker(this.plugin, n, bl);
            }
            this.winEffects.put(winEffect.getName(), winEffect);
            "".length();
            "".length();
            if (-(0x27 ^ 0x14 ^ (7 ^ 0x30)) < 0) continue;
            return;
        }
    }

    public String getDefaultWinEffect() {
        return this.defaultWinEffect;
    }

    public WinEffect getWinEffect(String string) {
        Iterator<WinEffect> iterator = this.winEffects.values().iterator();
        while (WinEffectManager.llIlIIIIIlI(iterator.hasNext() ? 1 : 0)) {
            WinEffect winEffect = iterator.next();
            if (WinEffectManager.llIlIIIIIlI(winEffect.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return winEffect;
            }
            "".length();
            if ("   ".length() > 0) continue;
            return null;
        }
        return this.winEffects.get(this.defaultWinEffect);
    }

    public List<WinEffect> getPurchasedWinEffects(HData hData) {
        ArrayList<WinEffect> arrayList = new ArrayList<WinEffect>();
        Iterator<WinEffect> iterator = this.winEffects.values().iterator();
        while (WinEffectManager.llIlIIIIIlI(iterator.hasNext() ? 1 : 0)) {
            WinEffect winEffect = iterator.next();
            if (WinEffectManager.llIlIIIIIlI(hData.getList(DataType.PURCHASED_WINEFFECTS).contains(winEffect.getName()) ? 1 : 0) && WinEffectManager.llIlIIIIIIl(arrayList.contains(winEffect) ? 1 : 0)) {
                arrayList.add(winEffect);
                "".length();
            }
            if (WinEffectManager.llIlIIIIIlI(winEffect.isFree() ? 1 : 0) && WinEffectManager.llIlIIIIIIl(arrayList.contains(winEffect) ? 1 : 0)) {
                arrayList.add(winEffect);
                "".length();
            }
            "".length();
            if (-" ".length() <= "  ".length()) continue;
            return null;
        }
        return arrayList;
    }

    private static boolean llIlIIIIIIl(int n) {
        return n == 0;
    }

    private static String llIIIlIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlIIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

