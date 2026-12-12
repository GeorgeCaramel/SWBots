/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.options.killeffects.KillEffectBlood;
import com.axeelheaven.hskywars.options.killeffects.KillEffectCookie;
import com.axeelheaven.hskywars.options.killeffects.KillEffectCowRocket;
import com.axeelheaven.hskywars.options.killeffects.KillEffectCreeper;
import com.axeelheaven.hskywars.options.killeffects.KillEffectDiamond;
import com.axeelheaven.hskywars.options.killeffects.KillEffectDyes;
import com.axeelheaven.hskywars.options.killeffects.KillEffectEgg;
import com.axeelheaven.hskywars.options.killeffects.KillEffectFinalSmash;
import com.axeelheaven.hskywars.options.killeffects.KillEffectFlowers;
import com.axeelheaven.hskywars.options.killeffects.KillEffectGhost;
import com.axeelheaven.hskywars.options.killeffects.KillEffectLove;
import com.axeelheaven.hskywars.options.killeffects.KillEffectRain;
import com.axeelheaven.hskywars.options.killeffects.KillEffectSquidRocket;
import com.axeelheaven.hskywars.options.killeffects.KillEffectTnt;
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

public class KillEffectManager {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llllllII;
    private static final /* synthetic */ int[] lIIIIIlll;
    private final /* synthetic */ HashMap<String, KillEffect> killEffects;

    private static String lIlIllIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HashMap<String, KillEffect> getKillEffects() {
        return this.killEffects;
    }

    public List<KillEffect> getPurchasedKillEffects(HData hData) {
        ArrayList<KillEffect> arrayList = new ArrayList<KillEffect>();
        Iterator<KillEffect> iterator = this.killEffects.values().iterator();
        while (KillEffectManager.lIllIlIlIl(iterator.hasNext() ? 1 : 0)) {
            KillEffect killEffect = iterator.next();
            if (KillEffectManager.lIllIlIlIl(hData.getList(DataType.PURCHASED_KILLEFFECTS).contains(killEffect.getType()) ? 1 : 0) && KillEffectManager.lIllIlIllI(arrayList.contains(killEffect) ? 1 : 0)) {
                arrayList.add(killEffect);
                "".length();
            }
            if (KillEffectManager.lIllIlIlIl(killEffect.isFree() ? 1 : 0) && KillEffectManager.lIllIlIllI(arrayList.contains(killEffect) ? 1 : 0)) {
                arrayList.add(killEffect);
                "".length();
            }
            "".length();
            if ((0x1F ^ 0x1B) >= -" ".length()) continue;
            return null;
        }
        return arrayList;
    }

    private static boolean lIllIlIlIl(int n) {
        return n != 0;
    }

    static {
        KillEffectManager.lIllIlIlII();
        KillEffectManager.lIllIlIIIl();
    }

    public void reload() {
        this.killEffects.clear();
        HConfiguration hConfiguration = this.plugin.getKilleffects();
        Iterator iterator = hConfiguration.getConfigurationSection(llllllII[lIIIIIlll[0]]).getKeys(lIIIIIlll[0]).iterator();
        while (KillEffectManager.lIllIlIlIl(iterator.hasNext() ? 1 : 0)) {
            KillEffect killEffect;
            String string = (String)iterator.next();
            boolean bl = hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(llllllII[lIIIIIlll[1]]).append(string).append(llllllII[lIIIIIlll[2]])));
            String string2 = hConfiguration.getString(String.valueOf(new StringBuilder().append(llllllII[lIIIIIlll[3]]).append(string).append(llllllII[lIIIIIlll[4]])));
            int n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(llllllII[lIIIIIlll[5]]).append(string).append(llllllII[lIIIIIlll[6]])));
            if (KillEffectManager.lIllIlIllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(llllllII[lIIIIIlll[7]]).append(string).append(llllllII[lIIIIIlll[8]]))) ? 1 : 0)) {
                hConfiguration.set(String.valueOf(new StringBuilder().append(llllllII[lIIIIIlll[9]]).append(string).append(llllllII[lIIIIIlll[10]])), string2);
                hConfiguration.save();
                "".length();
            }
            String string3 = hConfiguration.getString(String.valueOf(new StringBuilder().append(llllllII[lIIIIIlll[11]]).append(string).append(llllllII[lIIIIIlll[12]])));
            if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[13]]) ? 1 : 0)) {
                killEffect = new KillEffectBlood(this.plugin, bl, n, string3);
                "".length();
                if ("  ".length() < " ".length()) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[14]]) ? 1 : 0)) {
                killEffect = new KillEffectTnt(this.plugin, bl, n, string3);
                "".length();
                if (-" ".length() > 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[15]]) ? 1 : 0)) {
                killEffect = new KillEffectLove(this.plugin, bl, n, string3);
                "".length();
                if (((0x60 ^ 0x29 ^ (0xF8 ^ 0xAF)) & (0xC5 ^ 0xBB ^ (0xA4 ^ 0xC4) ^ -" ".length()) & ((57 + 102 - 118 + 97 ^ 141 + 73 - 130 + 72) & (0x23 ^ 0x6D ^ (0xEE ^ 0xB6) ^ -" ".length()) ^ -" ".length())) != 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[16]]) ? 1 : 0)) {
                killEffect = new KillEffectGhost(this.plugin, bl, n, string3);
                "".length();
                if ((0x66 ^ 0x30 ^ (0x53 ^ 1)) < " ".length()) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[17]]) ? 1 : 0)) {
                killEffect = new KillEffectDiamond(this.plugin, bl, n, string3);
                "".length();
                if (-(75 + 86 - 148 + 166 ^ 89 + 21 - 9 + 81) >= 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[18]]) ? 1 : 0)) {
                killEffect = new KillEffectEgg(this.plugin, bl, n, string3);
                "".length();
                if (" ".length() <= 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[19]]) ? 1 : 0)) {
                killEffect = new KillEffectRain(this.plugin, bl, n, string3);
                "".length();
                if (((0xB7 ^ 0x82 ^ (0x5E ^ 0x7D)) & (0x85 ^ 0xBD ^ (0x3D ^ 0x13) ^ -" ".length())) != 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[20]]) ? 1 : 0)) {
                killEffect = new KillEffectSquidRocket(this.plugin, bl, n, string3);
                "".length();
                if (((0x98 ^ 0x85) & ~(0x93 ^ 0x8E)) == -" ".length()) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[21]]) ? 1 : 0)) {
                killEffect = new KillEffectFlowers(this.plugin, bl, n, string3);
                "".length();
                if (-"   ".length() >= 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[22]]) ? 1 : 0)) {
                killEffect = new KillEffectDyes(this.plugin, bl, n, string3);
                "".length();
                if (((0x72 ^ 0x13) & ~(6 ^ 0x67)) >= (0x4C ^ 0x48)) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[23]]) ? 1 : 0)) {
                killEffect = new KillEffectCreeper(this.plugin, bl, n, string3);
                "".length();
                if (-(45 + 58 - 75 + 115 ^ 35 + 38 - -66 + 0) > 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[24]]) ? 1 : 0)) {
                killEffect = new KillEffectCookie(this.plugin, bl, n, string3);
                "".length();
                if (((9 ^ 0x38) & ~(0x83 ^ 0xB2)) < 0) {
                    return;
                }
            } else if (KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[25]]) ? 1 : 0)) {
                killEffect = new KillEffectCowRocket(this.plugin, bl, n, string3);
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                if (!KillEffectManager.lIllIlIlIl(string2.equalsIgnoreCase(llllllII[lIIIIIlll[26]]) ? 1 : 0)) continue;
                killEffect = new KillEffectFinalSmash(this.plugin, bl, n, string3);
            }
            this.killEffects.put(killEffect.getType(), killEffect);
            "".length();
            "".length();
            if ("   ".length() > ((0x93 ^ 0x85) & ~(0x39 ^ 0x2F))) continue;
            return;
        }
    }

    private static String lIlIllIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIIlll[0];
        while (KillEffectManager.lIllIllIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() < (0xA2 ^ 0xA6)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public KillEffectManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.killEffects = new HashMap();
        this.reload();
    }

    private static void lIllIlIIIl() {
        llllllII = new String[lIIIIIlll[27]];
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[0]] = KillEffectManager.lIlIllIlII("HTs9CDoTNDcBBgIh", "vRQde");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[1]] = KillEffectManager.lIlIllIlIl("ujn4KuZbdYCdHLAGzZxRGg==", "vFmId");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[2]] = KillEffectManager.lIlIllIllI("SnTXLIeapzkLxw1jePKiDA==", "fbfSB");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[3]] = KillEffectManager.lIlIllIlII("KDgaBzsmNxAOBzciWA==", "CQvkd");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[4]] = KillEffectManager.lIlIllIlII("ahwgAQI=", "DhYqg");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[5]] = KillEffectManager.lIlIllIlII("LCYFDzQiKQ8GCDM8Rw==", "GOick");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[6]] = KillEffectManager.lIlIllIlII("fAAeHAE3", "Rplub");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[7]] = KillEffectManager.lIlIllIlII("LDM4JS0iPDIsETMpeg==", "GZTIr");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[8]] = KillEffectManager.lIlIllIllI("riywjWyIUX8=", "lGmeD");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[9]] = KillEffectManager.lIlIllIlII("AwQlHS4NCy8UEhweZw==", "hmIqq");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[10]] = KillEffectManager.lIlIllIlIl("aJa7+sTtSBo=", "PrTqb");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[11]] = KillEffectManager.lIlIllIllI("31qm/uN6TwiqxFQY292Ivg==", "laiUD");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[12]] = KillEffectManager.lIlIllIllI("pxogGphrADg=", "NKIly");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[13]] = KillEffectManager.lIlIllIllI("Qb2lj1itnTY=", "sKnNb");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[14]] = KillEffectManager.lIlIllIlII("MRk9", "eWitF");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[15]] = KillEffectManager.lIlIllIllI("Wpj2UuyLUNM=", "dvnoY");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[16]] = KillEffectManager.lIlIllIlIl("25JEx3/3q/U=", "yaMtS");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[17]] = KillEffectManager.lIlIllIlII("EQc2JTs7Cg==", "UnWHT");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[18]] = KillEffectManager.lIlIllIllI("7lgalPb1+wg=", "Ssvqe");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[19]] = KillEffectManager.lIlIllIlII("HC85CA==", "NNPfj");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[20]] = KillEffectManager.lIlIllIlII("ADwCOxYBIhQ5Fyc=", "SMwRr");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[21]] = KillEffectManager.lIlIllIllI("uBBYqioPKMo=", "fzexq");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[22]] = KillEffectManager.lIlIllIlII("JSENHw==", "aXhlQ");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[23]] = KillEffectManager.lIlIllIlII("Jj8zMz0APw==", "eMVVM");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[24]] = KillEffectManager.lIlIllIlIl("SixP9hpOVw4=", "XCIKy");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[25]] = KillEffectManager.lIlIllIlII("FwYDBhs3AhEg", "TitTt");
        KillEffectManager.llllllII[KillEffectManager.lIIIIIlll[26]] = KillEffectManager.lIlIllIlIl("m5lOt9G+8cd7kAO4C1Yozg==", "ZiHGJ");
    }

    public KillEffect getKillEffect(String string) {
        Iterator<KillEffect> iterator = this.killEffects.values().iterator();
        while (KillEffectManager.lIllIlIlIl(iterator.hasNext() ? 1 : 0)) {
            KillEffect killEffect = iterator.next();
            if (KillEffectManager.lIllIlIlIl(killEffect.getType().equalsIgnoreCase(string) ? 1 : 0)) {
                return killEffect;
            }
            "".length();
            if ((99 + 128 - 224 + 147 ^ 78 + 107 - 63 + 24) > -" ".length()) continue;
            return null;
        }
        return null;
    }

    private static boolean lIllIllIll(int n, int n2) {
        return n < n2;
    }

    private static boolean lIllIlIllI(int n) {
        return n == 0;
    }

    private static void lIllIlIlII() {
        lIIIIIlll = new int[28];
        KillEffectManager.lIIIIIlll[0] = (0xC6 ^ 0x9B ^ (0xDB ^ 0xB8)) & (0xBB ^ 0x87 ^ "  ".length() ^ -" ".length());
        KillEffectManager.lIIIIIlll[1] = " ".length();
        KillEffectManager.lIIIIIlll[2] = "  ".length();
        KillEffectManager.lIIIIIlll[3] = "   ".length();
        KillEffectManager.lIIIIIlll[4] = 0x60 ^ 0x64;
        KillEffectManager.lIIIIIlll[5] = 0xA8 ^ 0xAD;
        KillEffectManager.lIIIIIlll[6] = 10 + 160 - 8 + 36 ^ 103 + 20 - -2 + 67;
        KillEffectManager.lIIIIIlll[7] = 0xBE ^ 0xB9;
        KillEffectManager.lIIIIIlll[8] = 0x5E ^ 0x1B ^ (0x3F ^ 0x72);
        KillEffectManager.lIIIIIlll[9] = 0x2A ^ 0x23;
        KillEffectManager.lIIIIIlll[10] = 0xEC ^ 0xA4 ^ (0x19 ^ 0x5B);
        KillEffectManager.lIIIIIlll[11] = 0xF5 ^ 0x92 ^ (0xAF ^ 0xC3);
        KillEffectManager.lIIIIIlll[12] = 0x25 ^ 0x29;
        KillEffectManager.lIIIIIlll[13] = 0xF ^ 0x74 ^ (0xE ^ 0x78);
        KillEffectManager.lIIIIIlll[14] = 0x79 ^ 0x67 ^ (0xA5 ^ 0xB5);
        KillEffectManager.lIIIIIlll[15] = 0x88 ^ 0x87;
        KillEffectManager.lIIIIIlll[16] = 0xB3 ^ 0xA3;
        KillEffectManager.lIIIIIlll[17] = 71 + 117 - 112 + 59 ^ 26 + 33 - 22 + 113;
        KillEffectManager.lIIIIIlll[18] = 60 + 135 - 87 + 53 ^ 138 + 113 - 129 + 57;
        KillEffectManager.lIIIIIlll[19] = 0x41 ^ 0x52;
        KillEffectManager.lIIIIIlll[20] = 52 + 128 - 150 + 99 ^ 143 + 103 - 231 + 134;
        KillEffectManager.lIIIIIlll[21] = 0x19 ^ 0x62 ^ (0x2F ^ 0x41);
        KillEffectManager.lIIIIIlll[22] = 0x4C ^ 0x5A;
        KillEffectManager.lIIIIIlll[23] = 46 + 118 - 141 + 146 ^ 128 + 60 - 16 + 18;
        KillEffectManager.lIIIIIlll[24] = 0x3F ^ 0x27;
        KillEffectManager.lIIIIIlll[25] = 0xA9 ^ 0x9A ^ (0x3F ^ 0x15);
        KillEffectManager.lIIIIIlll[26] = 0x54 ^ 0x36 ^ (0x68 ^ 0x10);
        KillEffectManager.lIIIIIlll[27] = 0xBD ^ 0xA6;
    }

    private static String lIlIllIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

