/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.axeelheaven.hskywars.arenas.chests;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.chests.HChest;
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

public class ChestManager {
    private static final /* synthetic */ int[] lIlIlI;
    private final /* synthetic */ HashMap<String, HChest> chest;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIlll;

    private static void llIlIlI() {
        lIlIlI = new int[8];
        ChestManager.lIlIlI[0] = (0xA ^ 0x6E ^ (0xD8 ^ 0xAA)) & (5 + 176 - 60 + 59 ^ 31 + 142 - 68 + 57 ^ -" ".length());
        ChestManager.lIlIlI[1] = " ".length();
        ChestManager.lIlIlI[2] = "  ".length();
        ChestManager.lIlIlI[3] = "   ".length();
        ChestManager.lIlIlI[4] = 109 + 149 - 251 + 146 ^ 81 + 65 - 139 + 150;
        ChestManager.lIlIlI[5] = 163 + 17 - 155 + 147 ^ 25 + 15 - 3 + 132;
        ChestManager.lIlIlI[6] = 0xD2 ^ 0x8D ^ (0x61 ^ 0x38);
        ChestManager.lIlIlI[7] = 0x87 ^ 0x8F;
    }

    private static boolean llIllII(int n) {
        return n != 0;
    }

    public void reload() {
        File file = new File(this.plugin.getDataFolder(), lIIlll[lIlIlI[0]]);
        if (ChestManager.llIlIll(file.exists() ? 1 : 0)) {
            file.mkdir();
            "".length();
            this.plugin.saveResource(lIIlll[lIlIlI[1]], lIlIlI[0]);
            this.plugin.saveResource(lIIlll[lIlIlI[2]], lIlIlI[0]);
            this.plugin.saveResource(lIIlll[lIlIlI[3]], lIlIlI[0]);
        }
        if (ChestManager.llIllII(file.exists() ? 1 : 0) && ChestManager.llIllII(file.isDirectory() ? 1 : 0)) {
            File[] fileArray = file.listFiles();
            int n = fileArray.length;
            int n2 = lIlIlI[0];
            while (ChestManager.llIllIl(n2, n)) {
                File file2 = fileArray[n2];
                if (ChestManager.llIllII(file2.getName().toLowerCase().endsWith(lIIlll[lIlIlI[4]]) ? 1 : 0)) {
                    HChest hChest = new HChest(this.plugin, (FileConfiguration)YamlConfiguration.loadConfiguration((File)file2), file2);
                    this.chest.put(hChest.getName(), hChest);
                    "".length();
                }
                ++n2;
                "".length();
                if ("  ".length() != 0) continue;
                return;
            }
        }
    }

    static {
        ChestManager.llIlIlI();
        ChestManager.llIIIll();
    }

    public ChestManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.chest = new HashMap();
        this.reload();
    }

    public HashMap<String, HChest> getChests() {
        return this.chest;
    }

    public HChest getChest(String string) {
        Iterator<HChest> iterator = this.chest.values().iterator();
        while (ChestManager.llIllII(iterator.hasNext() ? 1 : 0)) {
            HChest hChest = iterator.next();
            if (ChestManager.llIllII(hChest.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return hChest;
            }
            "".length();
            if (((0x9A ^ 0xA7) & ~(0xA8 ^ 0x95)) == 0) continue;
            return null;
        }
        return this.getDefaultChest();
    }

    public HChest getDefaultChest() {
        return this.getChests().get(this.plugin.getSettings().getString(lIIlll[lIlIlI[5]]));
    }

    private static String lIlllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlI[0];
        while (ChestManager.llIllIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() >= -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIIIll() {
        lIIlll = new String[lIlIlI[6]];
        ChestManager.lIIlll[ChestManager.lIlIlI[0]] = ChestManager.lIlllll("DC8IIzc=", "oGmPC");
        ChestManager.lIIlll[ChestManager.lIlIlI[1]] = ChestManager.llIIIII("5dXUUNlBfUcQUlPKpyh7Bg==", "ypgdu");
        ChestManager.lIIlll[ChestManager.lIlIlI[2]] = ChestManager.lIlllll("Fj8HNAdaGQ01HhQ7TD4eGQ==", "uWbGs");
        ChestManager.lIIlll[ChestManager.lIlIlI[3]] = ChestManager.lIlllll("OSMiGS11BBdEIDcn", "ZKGjY");
        ChestManager.lIIlll[ChestManager.lIlIlI[4]] = ChestManager.llIIIIl("LPD1IKHEt6E=", "oOKMf");
        ChestManager.lIIlll[ChestManager.lIlIlI[5]] = ChestManager.llIIIII("0Bo+E7TVU39g9gp5nZN75ig4tKkopNCf", "UKKEx");
    }

    private static boolean llIllIl(int n, int n2) {
        return n < n2;
    }

    private static boolean llIlIll(int n) {
        return n == 0;
    }

    private static String llIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlI[7]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

