/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.options.perks;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.perks.Perk;
import com.axeelheaven.hskywars.options.perks.PerkLevel;
import com.axeelheaven.hskywars.options.perks.PerkType;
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
import org.bukkit.entity.Player;

public class PerkManager {
    private final /* synthetic */ HashMap<PerkType, Perk> perks;
    private static final /* synthetic */ String[] lIlllIIlI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIlllIllI;

    public PerkManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.perks = new HashMap();
        this.reload();
    }

    private static void lIIIllIIIII() {
        lIlllIIlI = new String[lIlllIllI[40]];
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[0]] = PerkManager.lIIIlIIllII("fC2/WbXdBwQ=", "ZEinL");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[1]] = PerkManager.lIIIlIIllII("7yvNuKE/QHE=", "OVEYZ");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[2]] = PerkManager.lIIIlIIllII("+4X2WViveac=", "Eazbx");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[3]] = PerkManager.lIIIlIIllIl("bRvoQ7iIy2pcA2+mGSCGQg==", "ObrZy");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[4]] = PerkManager.lIIIlIIllII("Pb67FCv9YmA=", "QiJbi");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[5]] = PerkManager.lIIIlIIllIl("WqoLX4PD1dE=", "YZnWl");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[6]] = PerkManager.lIIIlIIlllI("Qjg0GDA=", "lLMhU");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[7]] = PerkManager.lIIIlIIlllI("Q2cDKRYSZwkpB0EiHy8AFWk=", "aGgFs");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[8]] = PerkManager.lIIIlIIllIl("xLKtdR19Uvo=", "aWqJq");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[9]] = PerkManager.lIIIlIIlllI("agowAws=", "DdQnn");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[10]] = PerkManager.lIIIlIIllIl("FllODQipajE=", "CwJei");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[11]] = PerkManager.lIIIlIIllIl("xbiAHcXbQCfh5LmK4uIvIw==", "yWzBN");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[12]] = PerkManager.lIIIlIIlllI("ORUkJTtn", "IpVNH");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[13]] = PerkManager.lIIIlIIlllI("TQ0SHh8=", "cyknz");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[14]] = PerkManager.lIIIlIIllIl("wkanEBAZXlo=", "iWtZX");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[15]] = PerkManager.lIIIlIIllII("bHG6kdLyXyA=", "LKTmT");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[16]] = PerkManager.lIIIlIIllIl("xJsTSVs2I24=", "lYRMG");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[17]] = PerkManager.lIIIlIIlllI("QDsqHiId", "nOSnG");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[18]] = PerkManager.lIIIlIIlllI("NggaDBto", "Fmhgh");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[19]] = PerkManager.lIIIlIIllIl("k+I0MioF+Rw=", "cGOwS");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[20]] = PerkManager.lIIIlIIllIl("ZRz6HVsQueA=", "PTISN");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[21]] = PerkManager.lIIIlIIllII("+v598grDX4WBmLxQb+aQNg==", "lldHU");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[22]] = PerkManager.lIIIlIIlllI("ZBY2OTAm", "JzSOU");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[23]] = PerkManager.lIIIlIIlllI("CigbPBBU", "zMiWc");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[24]] = PerkManager.lIIIlIIllII("Yl6TUHL7kzFp5LCh6T3mOQ==", "bLnSd");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[25]] = PerkManager.lIIIlIIlllI("dBEMAAo/Dx0=", "Zairi");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[26]] = PerkManager.lIIIlIIllII("wfLCENxhf+M=", "FQDSk");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[27]] = PerkManager.lIIIlIIllIl("zv6ZUpgNVvzcx7YUFcqKJQ==", "DTZcw");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[28]] = PerkManager.lIIIlIIllII("ubX8dqB3V3o=", "rycBP");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[29]] = PerkManager.lIIIlIIlllI("PiQWBTdg", "NAdnD");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[30]] = PerkManager.lIIIlIIllII("PYOd2MkdVOUZgos2qmc8vA==", "LEwCD");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[31]] = PerkManager.lIIIlIIllIl("tZfSwQPb3hareCNCVAW0Mg==", "wDJHk");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[32]] = PerkManager.lIIIlIIllIl("jgYWZMzNyUk=", "xFtaa");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[33]] = PerkManager.lIIIlIIlllI("ShgGBAIIB00=", "dtcrg");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[34]] = PerkManager.lIIIlIIllII("fi/17n4QKHOn2psFMXlMcw==", "vwIoJ");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[35]] = PerkManager.lIIIlIIlllI("TRUsIh1LBh04E0tU", "kvxJx");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[36]] = PerkManager.lIIIlIIllIl("0+6ikVSEe9g=", "fRzvQ");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[37]] = PerkManager.lIIIlIIllIl("qLXlWkH+G+k=", "PSuoW");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[38]] = PerkManager.lIIIlIIllII("RZqMuvR6HVA=", "dlzPE");
        PerkManager.lIlllIIlI[PerkManager.lIlllIllI[39]] = PerkManager.lIIIlIIlllI("QW0hJkELLDtyDwxtJDcXBiFm", "cMHRa");
    }

    private boolean isArenaType(String string) {
        try {
            ArenaType.valueOf(string.toUpperCase());
            "".length();
            return lIlllIllI[1];
        }
        catch (Exception exception) {
            return lIlllIllI[0];
        }
    }

    public List<Perk> getPurchasedPerks(HData hData) {
        ArrayList<Perk> arrayList = new ArrayList<Perk>();
        Iterator<Perk> iterator = this.perks.values().iterator();
        while (PerkManager.lIIIllIIlll(iterator.hasNext() ? 1 : 0)) {
            Perk perk = iterator.next();
            if (PerkManager.lIIIllIIlll(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0) && PerkManager.lIIIllIlIII(arrayList.contains(perk) ? 1 : 0)) {
                arrayList.add(perk);
                "".length();
            }
            if (PerkManager.lIIIllIIlll(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0) && PerkManager.lIIIllIlIII(arrayList.contains(perk) ? 1 : 0) && PerkManager.lIIIllIIlll(perk.getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(perk.getPerkType().name()))).isFree() ? 1 : 0)) {
                arrayList.add(perk);
                "".length();
            }
            "".length();
            if (null == null) continue;
            return null;
        }
        return arrayList;
    }

    public Perk getPerk(String string) {
        Iterator<Perk> iterator = this.perks.values().iterator();
        while (PerkManager.lIIIllIIlll(iterator.hasNext() ? 1 : 0)) {
            Perk perk = iterator.next();
            if (PerkManager.lIIIllIIlll(perk.getPerkType().name().equalsIgnoreCase(string) ? 1 : 0)) {
                return perk;
            }
            "".length();
            if ((0x31 ^ 7 ^ (0x5C ^ 0x6E)) >= 0) continue;
            return null;
        }
        return null;
    }

    public HashMap<PerkType, Perk> getPerks() {
        return this.perks;
    }

    public void reload() {
        this.perks.clear();
        HConfiguration hConfiguration = this.plugin.getPerks();
        Iterator iterator = hConfiguration.getConfigurationSection(lIlllIIlI[lIlllIllI[0]]).getKeys(lIlllIllI[0]).iterator();
        while (PerkManager.lIIIllIIlll(iterator.hasNext() ? 1 : 0)) {
            String string2 = (String)iterator.next();
            if (PerkManager.lIIIllIlIII(this.isPerkType(hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[1]]).append(string2).append(lIlllIIlI[lIlllIllI[2]])))) ? 1 : 0)) {
                this.plugin.getUtil().console(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[3]]).append(string2).append(lIlllIIlI[lIlllIllI[4]]).append(hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[5]]).append(string2).append(lIlllIIlI[lIlllIllI[6]])))).append(lIlllIIlI[lIlllIllI[7]])));
                "".length();
                if ((0x84 ^ 0x80) > ((0x63 ^ 0x4A) & ~(0x7D ^ 0x54))) continue;
                return;
            }
            String string3 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[8]]).append(string2).append(lIlllIIlI[lIlllIllI[9]])));
            boolean bl = hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[10]]).append(string2).append(lIlllIIlI[lIlllIllI[11]])));
            PerkType perkType = PerkType.valueOf(hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[12]]).append(string2).append(lIlllIIlI[lIlllIllI[13]]))).toUpperCase());
            HashMap<Integer, PerkLevel> hashMap = new HashMap<Integer, PerkLevel>();
            ArenaType[] arenaTypeArray = new ArenaType[lIlllIllI[3]];
            arenaTypeArray[PerkManager.lIlllIllI[0]] = ArenaType.SOLO;
            arenaTypeArray[PerkManager.lIlllIllI[1]] = ArenaType.RANKED;
            arenaTypeArray[PerkManager.lIlllIllI[2]] = ArenaType.TEAM;
            ArrayList<ArenaType> arrayList = new ArrayList<ArenaType>(Arrays.asList(arenaTypeArray));
            if (PerkManager.lIIIllIIlll(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[14]]).append(string2).append(lIlllIIlI[lIlllIllI[15]]))) ? 1 : 0)) {
                arrayList.clear();
                hConfiguration.getStringList(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[16]]).append(string2).append(lIlllIIlI[lIlllIllI[17]]))).forEach(string -> {
                    if (PerkManager.lIIIllIIlll(this.isArenaType((String)string) ? 1 : 0)) {
                        arrayList.add(ArenaType.valueOf(string.toUpperCase()));
                        "".length();
                    }
                });
            }
            Iterator iterator2 = hConfiguration.getConfigurationSection(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[18]]).append(string2).append(lIlllIIlI[lIlllIllI[19]]))).getKeys(lIlllIllI[0]).iterator();
            while (PerkManager.lIIIllIIlll(iterator2.hasNext() ? 1 : 0)) {
                int n;
                String string4 = (String)iterator2.next();
                int n2 = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[20]]).append(string2).append(lIlllIIlI[lIlllIllI[21]]).append(string4).append(lIlllIIlI[lIlllIllI[22]])));
                double d = hConfiguration.getDouble(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[23]]).append(string2).append(lIlllIIlI[lIlllIllI[24]]).append(string4).append(lIlllIIlI[lIlllIllI[25]])));
                int n3 = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[26]]).append(string2).append(lIlllIIlI[lIlllIllI[27]]).append(string4).append(lIlllIIlI[lIlllIllI[28]])));
                if (PerkManager.lIIIllIIlll(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[29]]).append(string2).append(lIlllIIlI[lIlllIllI[30]]).append(string4).append(lIlllIIlI[lIlllIllI[31]]))) ? 1 : 0)) {
                    n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[32]]).append(string2).append(lIlllIIlI[lIlllIllI[33]]).append(string4).append(lIlllIIlI[lIlllIllI[34]])));
                    "".length();
                    if (-(97 + 48 - 28 + 27 ^ 53 + 37 - -50 + 8) > 0) {
                        return;
                    }
                } else {
                    n = lIlllIllI[0];
                }
                int n4 = n;
                hashMap.put(n2, new PerkLevel(n2, d, n3, n4));
                "".length();
                "".length();
                if ("  ".length() > " ".length()) continue;
                return;
            }
            if (PerkManager.lIIIllIllIl(hashMap.size(), lIlllIllI[1])) {
                this.plugin.getUtil().console(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[35]]).append(string2).append(lIlllIIlI[lIlllIllI[36]]).append(hConfiguration.getString(String.valueOf(new StringBuilder().append(lIlllIIlI[lIlllIllI[37]]).append(string2).append(lIlllIIlI[lIlllIllI[38]])))).append(lIlllIIlI[lIlllIllI[39]])));
                "".length();
                if ("   ".length() != 0) continue;
                return;
            }
            this.perks.put(perkType, new Perk(string3, perkType, bl, hashMap, arrayList));
            "".length();
            "".length();
            if (-" ".length() <= (0xB7 ^ 0xB3)) continue;
            return;
        }
    }

    private static String lIIIlIIlllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlllIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlllIllI[0];
        while (PerkManager.lIIIllIllIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() <= "   ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        PerkManager.lIIIllIIlII();
        PerkManager.lIIIllIIIII();
    }

    private static boolean lIIIllIlIII(int n) {
        return n == 0;
    }

    public boolean hasPerk(Player player) {
        int n;
        String string = this.plugin.getGameManager().getData(player).getString(DataType.PERK);
        if (PerkManager.lIIIllIlllI(string) && PerkManager.lIIIllIIlll(this.isPerkType(string) ? 1 : 0) && PerkManager.lIIIllIIlll(this.perks.containsKey((Object)PerkType.valueOf(string)) ? 1 : 0)) {
            n = lIlllIllI[1];
            "".length();
            if (((0x42 ^ 0x65 ^ (0x13 ^ 0x25)) & (152 + 172 - 296 + 146 ^ 79 + 183 - 256 + 185 ^ -" ".length())) > "  ".length()) {
                return ((0x23 ^ 0x4C ^ (0x66 ^ 0x2F)) & (0x1A ^ 0x55 ^ (0x11 ^ 0x78) ^ -" ".length())) != 0;
            }
        } else {
            n = lIlllIllI[0];
        }
        return n != 0;
    }

    private boolean isPerkType(String string) {
        try {
            PerkType.valueOf(string.toUpperCase());
            "".length();
            return lIlllIllI[1];
        }
        catch (Exception exception) {
            return lIlllIllI[0];
        }
    }

    private static void lIIIllIIlII() {
        lIlllIllI = new int[41];
        PerkManager.lIlllIllI[0] = (0x90 ^ 0xAC ^ (0x39 ^ 0x5A)) & (125 + 165 - 75 + 0 ^ 126 + 91 - 177 + 96 ^ -" ".length());
        PerkManager.lIlllIllI[1] = " ".length();
        PerkManager.lIlllIllI[2] = "  ".length();
        PerkManager.lIlllIllI[3] = "   ".length();
        PerkManager.lIlllIllI[4] = 0x9D ^ 0x99;
        PerkManager.lIlllIllI[5] = 0x15 ^ 8 ^ (0xC ^ 0x14);
        PerkManager.lIlllIllI[6] = 0x90 ^ 0x95 ^ "   ".length();
        PerkManager.lIlllIllI[7] = 0x9A ^ 0x9D;
        PerkManager.lIlllIllI[8] = 71 + 61 - 19 + 90 ^ 170 + 100 - 227 + 152;
        PerkManager.lIlllIllI[9] = 0x2D ^ 0x24;
        PerkManager.lIlllIllI[10] = 0xD ^ 0x5C ^ (0x3B ^ 0x60);
        PerkManager.lIlllIllI[11] = 0x11 ^ 1 ^ (0x92 ^ 0x89);
        PerkManager.lIlllIllI[12] = 66 + 117 - 19 + 16 ^ 137 + 8 - 58 + 97;
        PerkManager.lIlllIllI[13] = 0xD9 ^ 0xAB ^ 25 + 79 - 21 + 44;
        PerkManager.lIlllIllI[14] = 0xA9 ^ 0x89 ^ (0x2D ^ 3);
        PerkManager.lIlllIllI[15] = 0x6E ^ 0x61;
        PerkManager.lIlllIllI[16] = 0x97 ^ 0x87;
        PerkManager.lIlllIllI[17] = 11 + 11 - -129 + 62 ^ 147 + 28 - -5 + 16;
        PerkManager.lIlllIllI[18] = 0x77 ^ 0x3A ^ (0xF3 ^ 0xAC);
        PerkManager.lIlllIllI[19] = 0xE2 ^ 0xC2 ^ (0x40 ^ 0x73);
        PerkManager.lIlllIllI[20] = 0x34 ^ 0x20;
        PerkManager.lIlllIllI[21] = 0x29 ^ 0x3C;
        PerkManager.lIlllIllI[22] = "   ".length() ^ (0x46 ^ 0x53);
        PerkManager.lIlllIllI[23] = 0x1C ^ 0x59 ^ (0xC9 ^ 0x9B);
        PerkManager.lIlllIllI[24] = 0xA ^ 0x12;
        PerkManager.lIlllIllI[25] = 0x66 ^ 0x7F;
        PerkManager.lIlllIllI[26] = 139 + 91 - 185 + 116 ^ 152 + 26 - 79 + 88;
        PerkManager.lIlllIllI[27] = 0xDB ^ 0xA7 ^ (0x78 ^ 0x1F);
        PerkManager.lIlllIllI[28] = 0x6B ^ 0x2B ^ (0xCA ^ 0x96);
        PerkManager.lIlllIllI[29] = 0x3E ^ 0x52 ^ (2 ^ 0x73);
        PerkManager.lIlllIllI[30] = 0x55 ^ 0x1A ^ (0x92 ^ 0xC3);
        PerkManager.lIlllIllI[31] = 0x61 ^ 0x76 ^ (0xA8 ^ 0xA0);
        PerkManager.lIlllIllI[32] = 0x68 ^ 0x41 ^ (0x52 ^ 0x5B);
        PerkManager.lIlllIllI[33] = 5 ^ 0x24;
        PerkManager.lIlllIllI[34] = 0x39 ^ 0x1B;
        PerkManager.lIlllIllI[35] = 0x62 ^ 0x41;
        PerkManager.lIlllIllI[36] = 0x8C ^ 0xA8;
        PerkManager.lIlllIllI[37] = 0xAB ^ 0x8E;
        PerkManager.lIlllIllI[38] = 33 + 148 - 155 + 141 ^ 43 + 55 - 86 + 117;
        PerkManager.lIlllIllI[39] = 0x5D ^ 1 ^ (0x74 ^ 0xF);
        PerkManager.lIlllIllI[40] = 0xA2 ^ 0x8A;
    }

    private static String lIIIlIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlllIllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlllIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIllIIlll(int n) {
        return n != 0;
    }

    private static boolean lIIIllIlllI(Object object) {
        return object != null;
    }

    private static String lIIIlIIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlllIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public boolean hasPerk(Player player, PerkType perkType) {
        int n;
        if (PerkManager.lIIIllIIlll(this.hasPerk(player) ? 1 : 0) && PerkManager.lIIIllIIlll(perkType.name().equalsIgnoreCase(this.plugin.getGameManager().getData(player).getString(DataType.PERK)) ? 1 : 0)) {
            n = lIlllIllI[1];
            "".length();
            if ((170 + 26 - 168 + 148 ^ 4 + 164 - 119 + 131) <= 0) {
                return ((0x36 ^ 0x52 ^ (0x3C ^ 0xF)) & (15 + 4 - 13 + 200 ^ 9 + 28 - -8 + 108 ^ -" ".length())) != 0;
            }
        } else {
            n = lIlllIllI[0];
        }
        return n != 0;
    }

    private static boolean lIIIllIllIl(int n, int n2) {
        return n < n2;
    }
}

