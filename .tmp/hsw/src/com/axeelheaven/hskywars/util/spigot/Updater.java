/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.json.simple.JSONObject
 *  org.json.simple.parser.JSONParser
 *  org.json.simple.parser.ParseException
 */
package com.axeelheaven.hskywars.util.spigot;

import com.axeelheaven.hskywars.HSkyWars;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Updater {
    private /* synthetic */ String lasted_version;
    private /* synthetic */ Long lastUpdate;
    private static final /* synthetic */ int[] llIIIII;
    private final /* synthetic */ String current_version;
    private final /* synthetic */ HSkyWars plugin;
    private static /* synthetic */ Updater instance;
    private static final /* synthetic */ String[] lIlIIl;

    private static boolean lIIIIllII(int n, int n2) {
        return n < n2;
    }

    private static int lIIIIlIlI(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    public static Updater getInstance() {
        return instance;
    }

    public boolean isUpdate() {
        int n;
        if (Updater.lIIIIlIII(this.lasted_version) && Updater.lIIIIlIII(this.current_version) && Updater.lIIIIlIIl(this.current_version.equals(this.getLastedVersion()) ? 1 : 0)) {
            n = llIIIII[0];
            "".length();
            if (" ".length() < ((4 ^ 0x36) & ~(0x9B ^ 0xA9))) {
                return ((0x1E ^ 0x5D) & ~(0xC7 ^ 0x84)) != 0;
            }
        } else {
            n = llIIIII[1];
        }
        return n != 0;
    }

    public String getLastedVersion() {
        if (!Updater.lIIIIlIII(this.lasted_version) || Updater.lIIIIlIll(Updater.lIIIIlIlI(this.lastUpdate, System.currentTimeMillis()))) {
            try {
                URL uRL = new URL(String.valueOf(new StringBuilder().append(lIlIIl[llIIIII[1]]).append(System.currentTimeMillis())));
                URLConnection uRLConnection = uRL.openConnection();
                uRLConnection.setConnectTimeout(llIIIII[2]);
                this.lasted_version = ((JSONObject)new JSONParser().parse((Reader)new InputStreamReader(uRLConnection.getInputStream(), StandardCharsets.UTF_8))).get((Object)lIlIIl[llIIIII[0]]).toString();
                this.lastUpdate = System.currentTimeMillis() + 300000L;
                "".length();
            }
            catch (IOException | ParseException throwable) {
                this.plugin.getLogger().log(Level.WARNING, lIlIIl[llIIIII[3]]);
            }
            if (-" ".length() >= 0) {
                return null;
            }
        }
        return this.lasted_version;
    }

    private static boolean lIIIIlIll(int n) {
        return n < 0;
    }

    private static void llIlIIl() {
        lIlIIl = new String[llIIIII[4]];
        Updater.lIlIIl[Updater.llIIIII[1]] = Updater.llIIllI("BUjN+G7z27EfFCmBAHYpI/YaUS/xNIe57IIOCbqVjDaC0v5MASLYInUSUnWV5x0f33ENwHZ8cB74ZoJNuWa62w==", "dFwbp");
        Updater.lIlIIl[Updater.llIIIII[0]] = Updater.llIIlll("PRYCLg==", "SwoKP");
        Updater.lIlIIl[Updater.llIIIII[3]] = Updater.llIlIII("mECk2AdEdAGTCrYMGqWMi0qRZGxSIz3APvV6BmTKLIjKD5Hw9GDyzG4M9ebTfw4ywTfOzLfRKUkeWtU7CHQaahrZMD4rW9aU", "vlQBE");
    }

    private static void lIIIIIlll() {
        llIIIII = new int[6];
        Updater.llIIIII[0] = " ".length();
        Updater.llIIIII[1] = (0x3C ^ 0x53 ^ (0x52 ^ 0xD)) & (0xFE ^ 0xA2 ^ (0x64 ^ 8) ^ -" ".length());
        Updater.llIIIII[2] = 0x1D ^ 0x17;
        Updater.llIIIII[3] = "  ".length();
        Updater.llIIIII[4] = "   ".length();
        Updater.llIIIII[5] = 28 + 61 - 48 + 103 ^ 53 + 120 - 141 + 120;
    }

    static {
        Updater.lIIIIIlll();
        Updater.llIlIIl();
    }

    private static boolean lIIIIlIII(Object object) {
        return object != null;
    }

    private static String llIlIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIII[5]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIIlIIl(int n) {
        return n == 0;
    }

    public Updater(HSkyWars hSkyWars) {
        this.lasted_version = null;
        this.current_version = hSkyWars.getDescription().getVersion();
        this.plugin = hSkyWars;
        instance = this;
        this.getLastedVersion();
        "".length();
    }

    private static String llIIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIIII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIlll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIII[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIII[1];
        while (Updater.lIIIIllII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

