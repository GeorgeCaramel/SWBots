/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.axeelheaven.hskywars.options.kits;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.kits.Kit;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class KitsManager {
    private final /* synthetic */ HashMap<String, Kit> kits;
    private static final /* synthetic */ String[] lIIIIllll;
    private static final /* synthetic */ int[] lIIIlIlll;

    private static void llIIIIlIll() {
        lIIIlIlll = new int[10];
        KitsManager.lIIIlIlll[0] = (0x58 ^ 0x61) & ~(0x64 ^ 0x5D);
        KitsManager.lIIIlIlll[1] = " ".length();
        KitsManager.lIIIlIlll[2] = "  ".length();
        KitsManager.lIIIlIlll[3] = "   ".length();
        KitsManager.lIIIlIlll[4] = 0xE ^ 0xA;
        KitsManager.lIIIlIlll[5] = 0x6C ^ 0x69;
        KitsManager.lIIIlIlll[6] = 4 ^ 2;
        KitsManager.lIIIlIlll[7] = 0x7C ^ 0x6F ^ (0x7C ^ 0x68);
        KitsManager.lIIIlIlll[8] = 0x90 ^ 0x98;
        KitsManager.lIIIlIlll[9] = 0xD0 ^ 0xB2 ^ (0xFC ^ 0x97);
    }

    private static String lIlllIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIIIllIl(int n) {
        return n == 0;
    }

    public KitsManager(HSkyWars hSkyWars) {
        File file = new File(hSkyWars.getDataFolder(), lIIIIllll[lIIIlIlll[0]]);
        if (KitsManager.llIIIIllIl(file.exists() ? 1 : 0)) {
            file.mkdir();
            "".length();
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[1]], lIIIlIlll[1]);
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[2]], lIIIlIlll[1]);
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[3]], lIIIlIlll[1]);
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[4]], lIIIlIlll[1]);
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[5]], lIIIlIlll[1]);
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[6]], lIIIlIlll[1]);
            hSkyWars.saveResource(lIIIIllll[lIIIlIlll[7]], lIIIlIlll[1]);
        }
        this.kits = new HashMap();
        File[] fileArray = file.listFiles();
        int n = fileArray.length;
        int n2 = lIIIlIlll[0];
        while (KitsManager.llIIIIlllI(n2, n)) {
            File file2 = fileArray[n2];
            if (KitsManager.llIIIIllll(file2.isFile() ? 1 : 0) && KitsManager.llIIIIllll(file2.getName().endsWith(lIIIIllll[lIIIlIlll[8]]) ? 1 : 0)) {
                Kit kit = new Kit(hSkyWars, (FileConfiguration)YamlConfiguration.loadConfiguration((File)file2));
                this.kits.put(kit.getName(), kit);
                "".length();
            }
            ++n2;
            "".length();
            if (null == null) continue;
            throw null;
        }
    }

    public Kit getKit(String string) {
        Iterator<Kit> iterator = this.kits.values().iterator();
        while (KitsManager.llIIIIllll(iterator.hasNext() ? 1 : 0)) {
            Kit kit = iterator.next();
            if (KitsManager.llIIIIllll(string.equalsIgnoreCase(kit.getName()) ? 1 : 0)) {
                return kit;
            }
            "".length();
            if ("   ".length() != -" ".length()) continue;
            return null;
        }
        return null;
    }

    static {
        KitsManager.llIIIIlIll();
        KitsManager.llIIIIIllI();
    }

    private static String lIllllIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIllllIlll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIlIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIlIlll[0];
        while (KitsManager.llIIIIlllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-"   ".length() < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIIIIIllI() {
        lIIIIllll = new String[lIIIlIlll[9]];
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[0]] = KitsManager.lIlllIlllI("lGrZ1dLfCq0=", "rsiOR");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[1]] = KitsManager.lIllllIIlI("bb4jcyIH8FYXGNwrw3RBnLxLPx0Hbq6a", "FoTjP");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[2]] = KitsManager.lIlllIlllI("s34LwviYFVmb4rHEbyj6S5EoDW1g2iN9", "ICtQL");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[3]] = KitsManager.lIllllIlll("PS0aPVYwLR0mHCQpDyBXLykC", "VDnNy");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[4]] = KitsManager.lIlllIlllI("kSdmjswQ5kGmmDPLuvm1jw==", "XFWSm");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[5]] = KitsManager.lIlllIlllI("d9PHozv8yl6mJlWURJdnYg5sMgrdTTe+", "xfoWF");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[6]] = KitsManager.lIllllIIlI("Liw71Qkr3r5ngTid7+3oHLPt30Lt8ODH", "SgupT");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[7]] = KitsManager.lIlllIlllI("6E6IINb9RTOyaeddgyb8/wR5NcAMGMBq", "ERIgv");
        KitsManager.lIIIIllll[KitsManager.lIIIlIlll[8]] = KitsManager.lIllllIIlI("EiWb0zMx2yc=", "ounQQ");
    }

    private static boolean llIIIIllll(int n) {
        return n != 0;
    }

    public HashMap<String, Kit> getKits() {
        return this.kits;
    }

    private static boolean llIIIIlllI(int n, int n2) {
        return n < n2;
    }
}

