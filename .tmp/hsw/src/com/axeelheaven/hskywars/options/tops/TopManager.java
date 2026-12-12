/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.options.tops;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.tops.Top;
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
import org.bukkit.plugin.Plugin;

public class TopManager {
    private static final /* synthetic */ int[] llIIlIllI;
    private final /* synthetic */ HashMap<String, List<Top>> tops;
    private static final /* synthetic */ String[] llIIlIlIl;
    private final /* synthetic */ HSkyWars plugin;

    private static String lIIlIlIlllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlIllI[0];
        while (TopManager.lIIlIlllIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0xC ^ 0xA) & ~(0x83 ^ 0x85)) >= -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public TopManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.tops = new HashMap();
        this.reload(llIIlIlIl[llIIlIllI[0]]);
        this.reload(llIIlIlIl[llIIlIllI[1]]);
        this.reload(llIIlIlIl[llIIlIllI[2]]);
        this.reload(llIIlIlIl[llIIlIllI[3]]);
        this.reload(llIIlIlIl[llIIlIllI[4]]);
        this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, this::reload, (long)hSkyWars.getSettings().getInt(llIIlIlIl[llIIlIllI[5]]) * 20L, (long)hSkyWars.getSettings().getInt(llIIlIlIl[llIIlIllI[6]]) * 20L);
        "".length();
    }

    public Top getTop(String string, int n) {
        Iterator<Top> iterator = this.tops.get(string).iterator();
        while (TopManager.lIIlIllIlll(iterator.hasNext() ? 1 : 0)) {
            Top top = iterator.next();
            if (TopManager.lIIlIlllIII(top.getPosition(), n)) {
                return top;
            }
            "".length();
            if ((0x43 ^ 0x47) == (0xA1 ^ 0xA5)) continue;
            return null;
        }
        return null;
    }

    private static void lIIlIllIlII() {
        llIIlIlIl = new String[llIIlIllI[12]];
        TopManager.llIIlIlIl[TopManager.llIIlIllI[0]] = TopManager.lIIlIlIllIl("IhQadf3xyak=", "JnGLv");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[1]] = TopManager.lIIlIlIlllI("OAUbKg==", "OluYe");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[2]] = TopManager.lIIlIlIllIl("Vgh+z7Rk6jw=", "bXuHJ");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[3]] = TopManager.lIIlIlIllIl("/+0J57WvIo38gpdusf+COg==", "XOfxD");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[4]] = TopManager.lIIlIlIlllI("NQ0GJAgjOwEhHg==", "GlhOm");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[5]] = TopManager.lIIlIllIIll("iU6/JmaeesGSdyWAi/z9IhWnIkzIBwnrCdmcwp1PqkI=", "lGsUk");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[6]] = TopManager.lIIlIlIlllI("GAIbCjgfBhwVDgIEG08TAxMbPhIcBwkVAg==", "lchag");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[7]] = TopManager.lIIlIlIlllI("ISQACRI=", "JMlea");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[8]] = TopManager.lIIlIlIlllI("Ezo/Fw==", "dSQdL");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[9]] = TopManager.lIIlIlIlllI("AzwnADIU", "gYFtZ");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[10]] = TopManager.lIIlIlIlllI("HikAHwwIAwcYBR8=", "lHnti");
        TopManager.llIIlIlIl[TopManager.llIIlIllI[11]] = TopManager.lIIlIlIllIl("XNcMS86b/5MjkaJv/lYbFw==", "VXmua");
    }

    private static boolean lIIlIlllIlI(int n, int n2) {
        return n < n2;
    }

    private static void lIIlIllIllI() {
        llIIlIllI = new int[13];
        TopManager.llIIlIllI[0] = (0xE5 ^ 0xA9) & ~(0x62 ^ 0x2E);
        TopManager.llIIlIllI[1] = " ".length();
        TopManager.llIIlIllI[2] = "  ".length();
        TopManager.llIIlIllI[3] = "   ".length();
        TopManager.llIIlIllI[4] = 0xBF ^ 0xBB;
        TopManager.llIIlIllI[5] = 0x88 ^ 0x8D;
        TopManager.llIIlIllI[6] = 0xB ^ 0x2C ^ (0x2F ^ 0xE);
        TopManager.llIIlIllI[7] = 0x6B ^ 0x3F ^ (0xB ^ 0x58);
        TopManager.llIIlIllI[8] = 0x56 ^ 0x2C ^ (0x28 ^ 0x5A);
        TopManager.llIIlIllI[9] = 0xAA ^ 0xA3;
        TopManager.llIIlIllI[10] = 0x7E ^ 0x74;
        TopManager.llIIlIllI[11] = 0x1B ^ 0x10;
        TopManager.llIIlIllI[12] = 127 + 102 - 151 + 78 ^ 14 + 34 - 32 + 128;
    }

    public void reload(String string) {
        if (TopManager.lIIlIlllIIl(this.tops.containsKey(string) ? 1 : 0)) {
            this.tops.put(string, new ArrayList());
            "".length();
            "".length();
            if (((0xB0 ^ 0xA8) & ~(0x95 ^ 0x8D)) != 0) {
                return;
            }
        } else {
            this.tops.get(string).clear();
        }
        this.tops.get(string).addAll(this.plugin.getDatabaseInterface().getTop(string));
        "".length();
    }

    static {
        TopManager.lIIlIllIllI();
        TopManager.lIIlIllIlII();
    }

    private static boolean lIIlIllIlll(int n) {
        return n != 0;
    }

    private static boolean lIIlIlllIII(int n, int n2) {
        return n == n2;
    }

    private static boolean lIIlIlllIIl(int n) {
        return n == 0;
    }

    private static String lIIlIlIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIlIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlIllIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIlIllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIlIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HashMap<String, List<Top>> getTops() {
        return this.tops;
    }

    public void reload() {
        this.reload(llIIlIlIl[llIIlIllI[7]]);
        this.reload(llIIlIlIl[llIIlIllI[8]]);
        this.reload(llIIlIlIl[llIIlIllI[9]]);
        this.reload(llIIlIlIl[llIIlIllI[10]]);
        this.reload(llIIlIlIl[llIIlIllI[11]]);
    }
}

