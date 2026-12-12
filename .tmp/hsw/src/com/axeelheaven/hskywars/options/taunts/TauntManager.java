/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 */
package com.axeelheaven.hskywars.options.taunts;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.taunts.Taunt;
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
import org.bukkit.event.entity.EntityDamageEvent;

public class TauntManager {
    private /* synthetic */ String defaultTaunt;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIlllIIII;
    private static final /* synthetic */ int[] lIlllIIll;
    private final /* synthetic */ HashMap<String, Taunt> taunts;

    public HashMap<String, Taunt> getTaunts() {
        return this.taunts;
    }

    public void reload() {
        this.taunts.clear();
        this.defaultTaunt = this.plugin.getTaunts().getString(lIlllIIII[lIlllIIll[0]]);
        HConfiguration hConfiguration = this.plugin.getTaunts();
        Iterator iterator = hConfiguration.getConfigurationSection(lIlllIIII[lIlllIIll[1]]).getKeys(lIlllIIll[0]).iterator();
        while (TauntManager.lIIIlIlIIlI(iterator.hasNext() ? 1 : 0)) {
            String string;
            String string2;
            String string3;
            String string4 = (String)iterator.next();
            String string5 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[2]]).append(string4).append(lIlllIIII[lIlllIIll[3]])));
            boolean bl = hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[4]]).append(string4).append(lIlllIIII[lIlllIIll[5]])));
            int n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[6]]).append(string4).append(lIlllIIII[lIlllIIll[7]])));
            Taunt taunt = new Taunt(this.plugin, string5, bl, n);
            HashMap<String, Object> hashMap = new HashMap<String, Object>();
            HashMap<String, String> hashMap2 = new HashMap<String, String>();
            Object object = hConfiguration.getConfigurationSection(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[8]]).append(string4).append(lIlllIIII[lIlllIIll[9]]))).getKeys(lIlllIIll[0]).iterator();
            while (TauntManager.lIIIlIlIIlI(object.hasNext() ? 1 : 0)) {
                string3 = (String)object.next();
                if (TauntManager.lIIIlIlIIll(string3.equalsIgnoreCase(lIlllIIII[lIlllIIll[10]]) ? 1 : 0) && TauntManager.lIIIlIlIIll(string3.equalsIgnoreCase(lIlllIIII[lIlllIIll[11]]) ? 1 : 0) && TauntManager.lIIIlIlIIll(this.exist(string3) ? 1 : 0)) {
                    this.plugin.getUtil().console(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[12]]).append(string4).append(lIlllIIII[lIlllIIll[13]]).append(string3).append(lIlllIIII[lIlllIIll[14]])));
                    "".length();
                    if ((0x1D ^ 0x19) >= " ".length()) continue;
                    return;
                }
                string2 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[15]]).append(string4).append(lIlllIIII[lIlllIIll[16]]).append(string3).append(lIlllIIII[lIlllIIll[17]])));
                hashMap.put(string3, string2);
                "".length();
                string = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[18]]).append(string4).append(lIlllIIII[lIlllIIll[19]]).append(string3).append(lIlllIIII[lIlllIIll[20]])));
                hashMap2.put(string3, string);
                "".length();
                "".length();
                if (-"  ".length() <= 0) continue;
                return;
            }
            object = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[21]]).append(string4).append(lIlllIIII[lIlllIIll[22]])));
            string3 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[23]]).append(string4).append(lIlllIIII[lIlllIIll[24]])));
            hashMap.put(lIlllIIII[lIlllIIll[25]], object);
            "".length();
            hashMap2.put(lIlllIIII[lIlllIIll[26]], string3);
            "".length();
            string2 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[27]]).append(string4).append(lIlllIIII[lIlllIIll[28]])));
            string = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIII[lIlllIIll[29]]).append(string4).append(lIlllIIII[lIlllIIll[30]])));
            hashMap.put(lIlllIIII[lIlllIIll[31]], string2);
            "".length();
            hashMap2.put(lIlllIIII[lIlllIIll[32]], string);
            "".length();
            taunt.getTaunts().put(lIlllIIII[lIlllIIll[33]], hashMap2);
            "".length();
            taunt.getTaunts().put(lIlllIIII[lIlllIIll[34]], hashMap);
            "".length();
            this.taunts.put(string5, taunt);
            "".length();
            "".length();
            if ("   ".length() != 0) continue;
            return;
        }
    }

    public List<Taunt> getPurchasedTaunts(HData hData) {
        ArrayList<Taunt> arrayList = new ArrayList<Taunt>();
        Iterator<Taunt> iterator = this.taunts.values().iterator();
        while (TauntManager.lIIIlIlIIlI(iterator.hasNext() ? 1 : 0)) {
            Taunt taunt = iterator.next();
            if (TauntManager.lIIIlIlIIlI(hData.getList(DataType.PURCHASED_TAUNTS).contains(taunt.getName()) ? 1 : 0) && TauntManager.lIIIlIlIIll(arrayList.contains(taunt) ? 1 : 0)) {
                arrayList.add(taunt);
                "".length();
            }
            if (TauntManager.lIIIlIlIIlI(taunt.isFree() ? 1 : 0) && TauntManager.lIIIlIlIIll(arrayList.contains(taunt) ? 1 : 0)) {
                arrayList.add(taunt);
                "".length();
            }
            "".length();
            if (-"  ".length() < 0) continue;
            return null;
        }
        return arrayList;
    }

    private static boolean lIIIlIlIIlI(int n) {
        return n != 0;
    }

    private static void lIIIlIlIIIl() {
        lIlllIIll = new int[36];
        TauntManager.lIlllIIll[0] = (0x43 ^ 0x66) & ~(0x39 ^ 0x1C);
        TauntManager.lIlllIIll[1] = " ".length();
        TauntManager.lIlllIIll[2] = "  ".length();
        TauntManager.lIlllIIll[3] = "   ".length();
        TauntManager.lIlllIIll[4] = 0xF ^ 0xB;
        TauntManager.lIlllIIll[5] = 0x73 ^ 0x6A ^ (0x65 ^ 0x79);
        TauntManager.lIlllIIll[6] = 0x2D ^ 0x2B;
        TauntManager.lIlllIIll[7] = 0x67 ^ 0x60;
        TauntManager.lIlllIIll[8] = (0xB7 ^ 0x8A) & ~(0x81 ^ 0xBC) ^ (0x27 ^ 0x2F);
        TauntManager.lIlllIIll[9] = 0x42 ^ 0x4B;
        TauntManager.lIlllIIll[10] = 79 + 15 - 23 + 115 ^ 129 + 152 - 228 + 123;
        TauntManager.lIlllIIll[11] = 0x63 ^ 1 ^ (0x2D ^ 0x44);
        TauntManager.lIlllIIll[12] = 0xDB ^ 0x8E ^ (0xEB ^ 0xB2);
        TauntManager.lIlllIIll[13] = 131 + 56 - 69 + 50 ^ 51 + 95 - 132 + 151;
        TauntManager.lIlllIIll[14] = 0x10 ^ 0x1E;
        TauntManager.lIlllIIll[15] = 0x92 ^ 0x9D;
        TauntManager.lIlllIIll[16] = 54 + 152 - 93 + 41 ^ 96 + 44 - 41 + 39;
        TauntManager.lIlllIIll[17] = 0x14 ^ 5;
        TauntManager.lIlllIIll[18] = 0x7B ^ 0x69;
        TauntManager.lIlllIIll[19] = 0x99 ^ 0x8A;
        TauntManager.lIlllIIll[20] = 0x61 ^ 0x75;
        TauntManager.lIlllIIll[21] = 170 + 116 - 265 + 152 ^ 157 + 179 - 277 + 125;
        TauntManager.lIlllIIll[22] = 59 + 124 - 148 + 135 ^ 47 + 135 - 96 + 102;
        TauntManager.lIlllIIll[23] = 0x19 ^ 0xE;
        TauntManager.lIlllIIll[24] = 0xF ^ 0x79 ^ (0xDE ^ 0xB0);
        TauntManager.lIlllIIll[25] = 0x3E ^ 0x27;
        TauntManager.lIlllIIll[26] = 0xB8 ^ 0xA2;
        TauntManager.lIlllIIll[27] = 149 + 24 - 49 + 43 ^ 44 + 101 - -42 + 1;
        TauntManager.lIlllIIll[28] = 6 ^ 0x1A;
        TauntManager.lIlllIIll[29] = 0xE5 ^ 0xAF ^ (2 ^ 0x55);
        TauntManager.lIlllIIll[30] = 0x65 ^ 0x7B;
        TauntManager.lIlllIIll[31] = 0xA3 ^ 0xBC;
        TauntManager.lIlllIIll[32] = 0xD1 ^ 0xC2 ^ (0x69 ^ 0x5A);
        TauntManager.lIlllIIll[33] = 0x49 ^ 5 ^ (0x3D ^ 0x50);
        TauntManager.lIlllIIll[34] = 0xCE ^ 0xB2 ^ (0xF6 ^ 0xA8);
        TauntManager.lIlllIIll[35] = 0x7F ^ 0x5C;
    }

    private boolean exist(String string) {
        try {
            EntityDamageEvent.DamageCause.valueOf((String)string.toUpperCase());
            "".length();
            return lIlllIIll[1];
        }
        catch (Exception exception) {
            return lIlllIIll[0];
        }
    }

    private static String lIIIlIIlIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlllIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlllIIll[0];
        while (TauntManager.lIIIlIlllll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIIlIlIIll(int n) {
        return n == 0;
    }

    public TauntManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.taunts = new HashMap();
        this.reload();
    }

    private static String lIIIlIIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlllIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlllIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIlIlllll(int n, int n2) {
        return n < n2;
    }

    public String getDefaultTaunt() {
        return this.defaultTaunt;
    }

    private static String lIIIlIIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlllIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        TauntManager.lIIIlIlIIIl();
        TauntManager.lIIIlIIlIll();
    }

    public Taunt getTaunt(String string) {
        Iterator<Taunt> iterator = this.taunts.values().iterator();
        while (TauntManager.lIIIlIlIIlI(iterator.hasNext() ? 1 : 0)) {
            Taunt taunt = iterator.next();
            if (TauntManager.lIIIlIlIIlI(taunt.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return taunt;
            }
            "".length();
            if (-(0x5A ^ 0x5E) < 0) continue;
            return null;
        }
        return this.taunts.get(this.defaultTaunt);
    }

    public List<Taunt> getFreeTaunts() {
        ArrayList<Taunt> arrayList = new ArrayList<Taunt>();
        this.taunts.values().forEach(taunt -> {
            if (TauntManager.lIIIlIlIIlI(taunt.isFree() ? 1 : 0)) {
                arrayList.add((Taunt)taunt);
                "".length();
            }
        });
        return arrayList;
    }

    private static void lIIIlIIlIll() {
        lIlllIIII = new String[lIlllIIll[35]];
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[0]] = TauntManager.lIIIlIIIlII("mr6kSs5ywj43SxXutaDxPg==", "zdGLw");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[1]] = TauntManager.lIIIlIIIlII("LAjzgPvs6jo=", "RgYhL");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[2]] = TauntManager.lIIIlIIIlII("JjVCZH0kTFU=", "oiXpo");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[3]] = TauntManager.lIIIlIIIlII("pPJsjYZYn20=", "posHG");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[4]] = TauntManager.lIIIlIIlIII("MyQ+HzE0aw==", "GEKqE");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[5]] = TauntManager.lIIIlIIlIII("eSkwOTs+KiYiOTk=", "WYUKV");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[6]] = TauntManager.lIIIlIIlIIl("3fsfN9o1HLA=", "wQksR");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[7]] = TauntManager.lIIIlIIIlII("Sc6UXG1JnE0=", "HipOL");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[8]] = TauntManager.lIIIlIIlIIl("EdzTXK0X4OI=", "Dowvg");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[9]] = TauntManager.lIIIlIIlIII("YzczJQUsPTMl", "MZVVv");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[10]] = TauntManager.lIIIlIIlIII("ICQoJxQ5", "KMDKq");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[11]] = TauntManager.lIIIlIIIlII("FBmug1+/5/E=", "QxDmY");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[12]] = TauntManager.lIIIlIIIlII("ybpWndXzb7JOm3U9gZCV6Tg7kutO9sspQN0brIbywA8=", "tKufB");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[13]] = TauntManager.lIIIlIIIlII("v4rJ/BnGNlA=", "jOkYK");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[14]] = TauntManager.lIIIlIIlIII("dGYsGR8lZiYZDnYjMB8JImpoFRIzJSNWEiIyOAVAeWkgAxh4NTgfHTkyJRVUOTQvWRA3MCkSFTU1ZwUKPyEnAlU5NC9ZGCMtIx8OeSM+ExQiaS0YDj8yMVk/ODIhAgMSJyUXHTMDPhMUImgMFxc3IS01GyM1LVgSIisk", "VFHvz");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[15]] = TauntManager.lIIIlIIlIII("AwgkCTAERw==", "wiQgD");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[16]] = TauntManager.lIIIlIIlIII("bwktAzQgAy0DaQ==", "AdHpG");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[17]] = TauntManager.lIIIlIIlIIl("ClywmVnxUsU=", "SNWBb");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[18]] = TauntManager.lIIIlIIIlII("HdU/a2HBEeQ=", "nlVHH");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[19]] = TauntManager.lIIIlIIlIII("bTkLBiMiMwsGfg==", "CTnuP");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[20]] = TauntManager.lIIIlIIIlII("DaRRGimKl7o=", "MYJog");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[21]] = TauntManager.lIIIlIIIlII("EOLpMLx/F/o=", "apijL");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[22]] = TauntManager.lIIIlIIIlII("bIv34vZzDLlEft5S/Jc0neKAAbz3I7aW", "SpCgD");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[23]] = TauntManager.lIIIlIIIlII("+EMcggME5PM=", "KNinQ");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[24]] = TauntManager.lIIIlIIlIII("fzkJATYwMwkBazo9AB4gI3oJAQ==", "QTlrE");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[25]] = TauntManager.lIIIlIIIlII("Ir6n/SHceeE=", "cFHRv");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[26]] = TauntManager.lIIIlIIIlII("lCMMIqLH774=", "RDHiu");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[27]] = TauntManager.lIIIlIIIlII("buF+S6Jaysg=", "Bfbgc");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[28]] = TauntManager.lIIIlIIIlII("XCqE4w0ysM2A1FfEpraw2SxHv1H18bDZ", "wzxJR");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[29]] = TauntManager.lIIIlIIlIIl("EAiOrblX0sE=", "KBfhw");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[30]] = TauntManager.lIIIlIIIlII("FirKvCabOGTkxd9CXM+2l4uleXBslr/6", "YWvqZ");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[31]] = TauntManager.lIIIlIIlIIl("8AUiju4j4sw=", "NQlDk");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[32]] = TauntManager.lIIIlIIlIII("CwohGTMDGw==", "ooGxF");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[33]] = TauntManager.lIIIlIIIlII("SWKzCxuH+Q4=", "dsxWx");
        TauntManager.lIlllIIII[TauntManager.lIlllIIll[34]] = TauntManager.lIIIlIIIlII("oxdESng9lME=", "mrNZf");
    }
}

