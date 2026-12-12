/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 */
package com.axeelheaven.hskywars.options.trails;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.trails.Trail;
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
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;

public class TrailManager {
    private static final /* synthetic */ int[] lllIlIll;
    private final /* synthetic */ HashMap<String, Trail> trails;
    private static final /* synthetic */ String[] lllIIlII;
    private final /* synthetic */ HSkyWars plugin;

    public HashMap<String, Trail> getTrails() {
        return this.trails;
    }

    static {
        TrailManager.lIIllIlllI();
        TrailManager.lIIllIIllI();
    }

    private static boolean lIIllIllll(int n) {
        return n != 0;
    }

    private static void lIIllIlllI() {
        lllIlIll = new int[16];
        TrailManager.lllIlIll[0] = (0x5E ^ 0x4B) & ~(7 ^ 0x12);
        TrailManager.lllIlIll[1] = " ".length();
        TrailManager.lllIlIll[2] = "  ".length();
        TrailManager.lllIlIll[3] = "   ".length();
        TrailManager.lllIlIll[4] = 0x4F ^ 0x6B ^ (0xE5 ^ 0xC5);
        TrailManager.lllIlIll[5] = 0x2A ^ 0x2F;
        TrailManager.lllIlIll[6] = 0x7E ^ 0x28 ^ (0x70 ^ 0x20);
        TrailManager.lllIlIll[7] = 44 + 148 - 90 + 68 ^ 70 + 157 - 121 + 67;
        TrailManager.lllIlIll[8] = 0x23 ^ 0x2B;
        TrailManager.lllIlIll[9] = 0x19 ^ 0x6E ^ (0x2F ^ 0x51);
        TrailManager.lllIlIll[10] = 0x3A ^ 0x30;
        TrailManager.lllIlIll[11] = 0x13 ^ 0x18;
        TrailManager.lllIlIll[12] = 0xFC ^ 0xBF ^ (0xF0 ^ 0xBF);
        TrailManager.lllIlIll[13] = 0x40 ^ 0x3C ^ (0xCF ^ 0xBE);
        TrailManager.lllIlIll[14] = 72 + 11 - -14 + 59 ^ 47 + 43 - -1 + 55;
        TrailManager.lllIlIll[15] = 128 + 53 - 120 + 90 ^ 43 + 113 - 30 + 26;
    }

    private static boolean lIIlllIIII(int n) {
        return n == 0;
    }

    public Trail getTrail(String string) {
        Iterator<Trail> iterator = this.getTrails().values().iterator();
        while (TrailManager.lIIllIllll(iterator.hasNext() ? 1 : 0)) {
            Trail trail = iterator.next();
            if (TrailManager.lIIllIllll(trail.getParticle().equalsIgnoreCase(string) ? 1 : 0)) {
                return trail;
            }
            "".length();
            if (" ".length() != 0) continue;
            return null;
        }
        return null;
    }

    public List<Trail> getPurchasedTrail(HData hData) {
        ArrayList<Trail> arrayList = new ArrayList<Trail>();
        Iterator<Trail> iterator = this.trails.values().iterator();
        while (TrailManager.lIIllIllll(iterator.hasNext() ? 1 : 0)) {
            Trail trail = iterator.next();
            if (TrailManager.lIIllIllll(hData.getList(DataType.PURCHASED_TRAILS).contains(trail.getParticle()) ? 1 : 0) && TrailManager.lIIlllIIII(arrayList.contains(trail) ? 1 : 0)) {
                arrayList.add(trail);
                "".length();
            }
            if (TrailManager.lIIllIllll(trail.isFree() ? 1 : 0) && TrailManager.lIIlllIIII(arrayList.contains(trail) ? 1 : 0)) {
                arrayList.add(trail);
                "".length();
            }
            "".length();
            if (null == null) continue;
            return null;
        }
        return arrayList;
    }

    public void reload() {
        this.trails.clear();
        HConfiguration hConfiguration = this.plugin.getTrails();
        Iterator iterator = hConfiguration.getConfigurationSection(lllIIlII[lllIlIll[0]]).getKeys(lllIlIll[0]).iterator();
        while (TrailManager.lIIllIllll(iterator.hasNext() ? 1 : 0)) {
            String string = (String)iterator.next();
            String string2 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lllIIlII[lllIlIll[1]]).append(string).append(lllIIlII[lllIlIll[2]])));
            if (TrailManager.lIIlllIIII(this.plugin.getNmsInterface().isParticle(string2) ? 1 : 0)) {
                Bukkit.getConsoleSender().sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lllIIlII[lllIlIll[3]]).append(string2).append(lllIIlII[lllIlIll[4]])));
                "".length();
                if (-" ".length() <= (0xBC ^ 0xB8)) continue;
                return;
            }
            boolean bl = hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lllIIlII[lllIlIll[5]]).append(string).append(lllIIlII[lllIlIll[6]])));
            int n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lllIIlII[lllIlIll[7]]).append(string).append(lllIIlII[lllIlIll[8]])));
            if (TrailManager.lIIlllIIII(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lllIIlII[lllIlIll[9]]).append(string).append(lllIIlII[lllIlIll[10]]))) ? 1 : 0)) {
                hConfiguration.set(String.valueOf(new StringBuilder().append(lllIIlII[lllIlIll[11]]).append(string).append(lllIIlII[lllIlIll[12]])), string2);
                hConfiguration.save();
                "".length();
            }
            String string3 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lllIIlII[lllIlIll[13]]).append(string).append(lllIIlII[lllIlIll[14]])));
            this.trails.put(string2.toUpperCase(), new Trail(this.plugin, string2, bl, n, string3));
            "".length();
            "".length();
            if (-" ".length() <= 0) continue;
            return;
        }
    }

    private static boolean lIIlllIlll(int n, int n2) {
        return n < n2;
    }

    private static void lIIllIIllI() {
        lllIIlII = new String[lllIlIll[15]];
        TrailManager.lllIIlII[TrailManager.lllIlIll[0]] = TrailManager.lIIlIllIll("OFDrx2h0iog=", "bXulz");
        TrailManager.lllIIlII[TrailManager.lllIlIll[1]] = TrailManager.lIIlIllIll("DHrsgRH0ToQ=", "qMSBr");
        TrailManager.lllIIlII[TrailManager.lllIlIll[2]] = TrailManager.lIIllIIIII("TToBNS8=", "cNxEJ");
        TrailManager.lllIIlII[TrailManager.lllIlIll[3]] = TrailManager.lIIllIIIII("JSQTbxEDIxwqAgUlGipBFCoQKgIFbFQ=", "qLvOa");
        TrailManager.lllIIlII[TrailManager.lllIlIll[4]] = TrailManager.lIIllIIIIl("IaXQQUl388i0tmDKQiUcD8smBisOWSgu", "PAzlO");
        TrailManager.lllIIlII[TrailManager.lllIlIll[5]] = TrailManager.lIIllIIIII("Jh0qDwEhQQ==", "RoKfm");
        TrailManager.lllIIlII[TrailManager.lllIlIll[6]] = TrailManager.lIIlIllIll("2f0UshjlDg/p2z6Zsdt19A==", "MlqOG");
        TrailManager.lllIIlII[TrailManager.lllIlIll[7]] = TrailManager.lIIllIIIIl("XwKW87euhDI=", "qSHap");
        TrailManager.lllIIlII[TrailManager.lllIlIll[8]] = TrailManager.lIIllIIIII("eykmIhow", "UYTKy");
        TrailManager.lllIIlII[TrailManager.lllIlIll[9]] = TrailManager.lIIllIIIII("HxgECgEYRA==", "kjecm");
        TrailManager.lllIIlII[TrailManager.lllIlIll[10]] = TrailManager.lIIllIIIIl("YBh5TXWdBEE=", "LmLHB");
        TrailManager.lllIIlII[TrailManager.lllIlIll[11]] = TrailManager.lIIllIIIIl("oUSdrZxBU/0=", "muBTm");
        TrailManager.lllIIlII[TrailManager.lllIlIll[12]] = TrailManager.lIIllIIIII("ewIkNAg=", "UlEYm");
        TrailManager.lllIIlII[TrailManager.lllIlIll[13]] = TrailManager.lIIllIIIIl("qx4t9NfTv68=", "sEQoG");
        TrailManager.lllIIlII[TrailManager.lllIlIll[14]] = TrailManager.lIIlIllIll("zJuaaA3wjaE=", "jwqgT");
    }

    private static String lIIllIIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIlIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIlIll[0];
        while (TrailManager.lIIlllIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() <= (159 + 98 - 219 + 141 ^ 57 + 65 - 115 + 176)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public TrailManager(HSkyWars hSkyWars) {
        this.trails = new HashMap();
        this.plugin = hSkyWars;
        this.reload();
    }

    private static String lIIllIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIlIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

