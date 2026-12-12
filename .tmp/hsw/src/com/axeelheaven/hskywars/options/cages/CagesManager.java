/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.cages;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.cages.HCage;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class CagesManager {
    private final /* synthetic */ HashMap<String, HCage> cages;
    private static final /* synthetic */ String[] lIIlIII;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIlIlI;

    public CagesManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.cages = new HashMap();
        if (!CagesManager.llIIlIlI(this.plugin.getCages().isConfigurationSection(lIIlIII[lIIlIlI[0]]) ? 1 : 0) || CagesManager.llIIlIll(this.plugin.getCages().getConfigurationSection(lIIlIII[lIIlIlI[1]]).getKeys(lIIlIlI[0]).size(), lIIlIlI[1])) {
            hSkyWars.getLogger().log(Level.WARNING, lIIlIII[lIIlIlI[2]]);
            "".length();
            if ("  ".length() != "  ".length()) {
                throw null;
            }
        } else {
            this.reload();
        }
    }

    public HashMap<String, HCage> getCages() {
        return this.cages;
    }

    public HCage getDefaultCage() {
        return this.cages.get(this.plugin.getCages().getString(lIIlIII[lIIlIlI[4]]));
    }

    public List<HCage> getPurchasedCages(HData hData) {
        ArrayList<HCage> arrayList = new ArrayList<HCage>();
        Iterator<HCage> iterator = this.cages.values().iterator();
        while (CagesManager.llIIlIlI(iterator.hasNext() ? 1 : 0)) {
            HCage hCage = iterator.next();
            if (CagesManager.llIIlIlI(hData.getList(DataType.PURCHASED_CAGES).contains(hCage.getName()) ? 1 : 0) && CagesManager.llIIllIl(arrayList.contains(hCage) ? 1 : 0)) {
                arrayList.add(hCage);
                "".length();
            }
            if (CagesManager.llIIlIlI(hCage.isFree() ? 1 : 0) && CagesManager.llIIllIl(arrayList.contains(hCage) ? 1 : 0)) {
                arrayList.add(hCage);
                "".length();
            }
            "".length();
            if ((138 + 90 - 126 + 45 ^ 40 + 108 - 27 + 29) > 0) continue;
            return null;
        }
        return arrayList;
    }

    private static String llIIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIlIlI(int n) {
        return n != 0;
    }

    public void reload() {
        this.cages.clear();
        Iterator iterator = this.plugin.getCages().getConfigurationSection(lIIlIII[lIIlIlI[3]]).getKeys(lIIlIlI[0]).iterator();
        while (CagesManager.llIIlIlI(iterator.hasNext() ? 1 : 0)) {
            String string = (String)iterator.next();
            this.cages.put(string, new HCage(this.plugin, string).load());
            "".length();
            "".length();
            if (((0xA9 ^ 0xB1) & ~(0x1D ^ 5)) == 0) continue;
            return;
        }
    }

    private static boolean llIIlIll(int n, int n2) {
        return n < n2;
    }

    static {
        CagesManager.llIIlIIl();
        CagesManager.llIIIlll();
    }

    private static void llIIIlll() {
        lIIlIII = new String[lIIlIlI[5]];
        CagesManager.lIIlIII[CagesManager.lIIlIlI[0]] = CagesManager.llIIIIIl("35GQC40hMSA=", "OaxFY");
        CagesManager.lIIlIII[CagesManager.lIIlIlI[1]] = CagesManager.llIIIIll("JD68HAgHAa8=", "MsSCV");
        CagesManager.lIIlIII[CagesManager.lIIlIlI[2]] = CagesManager.llIIIlIl("Th9XVzgHAgIEeh8fFRJ6BBUGEz8MWw==", "hzgwZ");
        CagesManager.lIIlIII[CagesManager.lIIlIlI[3]] = CagesManager.llIIIIll("7aLRODOcqLQ=", "kyECt");
        CagesManager.lIIlIII[CagesManager.lIIlIlI[4]] = CagesManager.llIIIIIl("jMEAmjNPS5U=", "OUOBw");
    }

    private static String llIIIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlI[0];
        while (CagesManager.llIIlIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() <= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIIlIIl() {
        lIIlIlI = new int[7];
        CagesManager.lIIlIlI[0] = " ".length() & ~" ".length();
        CagesManager.lIIlIlI[1] = " ".length();
        CagesManager.lIIlIlI[2] = "  ".length();
        CagesManager.lIIlIlI[3] = "   ".length();
        CagesManager.lIIlIlI[4] = 0x75 ^ 0x71;
        CagesManager.lIIlIlI[5] = 0x7C ^ 0x79;
        CagesManager.lIIlIlI[6] = 0x56 ^ 0x5E;
    }

    private static boolean llIIllIl(int n) {
        return n == 0;
    }

    public HCage getCage(String string) {
        Iterator<HCage> iterator = this.cages.values().iterator();
        while (CagesManager.llIIlIlI(iterator.hasNext() ? 1 : 0)) {
            HCage hCage = iterator.next();
            if (CagesManager.llIIlIlI(hCage.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return hCage;
            }
            "".length();
            if ("  ".length() > ((0x17 ^ 0x5D) & ~(0x1A ^ 0x50))) continue;
            return null;
        }
        return this.getDefaultCage();
    }

    private static String llIIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlI[6]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

