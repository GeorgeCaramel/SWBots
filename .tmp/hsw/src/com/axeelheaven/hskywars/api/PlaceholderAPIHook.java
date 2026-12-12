/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.clip.placeholderapi.expansion.PlaceholderExpansion
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.api;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class PlaceholderAPIHook
extends PlaceholderExpansion {
    private static final /* synthetic */ int[] lIIIIllI;
    private /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llIllll;
    final /* synthetic */ DecimalFormat decimalFormat;

    private static String lIIllIllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIllI[0];
        while (PlaceholderAPIHook.llIIlIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() == -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public PlaceholderAPIHook(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.decimalFormat = new DecimalFormat(llIllll[lIIIIllI[0]]);
    }

    private static boolean llIIIlIlI(Object object) {
        return object == null;
    }

    static {
        PlaceholderAPIHook.llIIIIlIl();
        PlaceholderAPIHook.lIllIlIll();
    }

    private static String lIIllIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public String onPlaceholderRequest(Player player, String string) {
        HData hData = this.plugin.getGameManager().getData(player);
        if (PlaceholderAPIHook.llIIIIllI(string.startsWith(llIllll[lIIIIllI[2]]) ? 1 : 0) && PlaceholderAPIHook.llIIIIllI(string.endsWith(llIllll[lIIIIllI[3]]) ? 1 : 0)) {
            String string2 = string.replace(llIllll[lIIIIllI[4]], llIllll[lIIIIllI[5]]).replace(llIllll[lIIIIllI[6]], llIllll[lIIIIllI[7]]);
            Arena arena = this.plugin.getArenaManager().getArena(string2);
            if (PlaceholderAPIHook.llIIIlIlI(arena)) {
                return llIllll[lIIIIllI[8]];
            }
            return ChatColor.stripColor((String)this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(llIllll[lIIIIllI[9]]).append(arena.getArenaState().name()))));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.startsWith(llIllll[lIIIIllI[10]]) ? 1 : 0) && PlaceholderAPIHook.llIIIIllI(string.endsWith(llIllll[lIIIIllI[11]]) ? 1 : 0)) {
            String string3 = string.replace(llIllll[lIIIIllI[12]], llIllll[lIIIIllI[13]]).replace(llIllll[lIIIIllI[14]], llIllll[lIIIIllI[15]]);
            Arena arena = this.plugin.getArenaManager().getArena(string3);
            if (PlaceholderAPIHook.llIIIlIlI(arena)) {
                return String.valueOf(lIIIIllI[0]);
            }
            return String.valueOf(arena.getPlayers().size());
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[16]]) ? 1 : 0)) {
            return String.valueOf(hData.getInteger(DataType.SOLO_WINS) + hData.getInteger(DataType.TEAM_WINS) + hData.getInteger(DataType.RANKED_WINS));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[17]]) ? 1 : 0)) {
            return String.valueOf(hData.getInteger(DataType.SOLO_DEATHS) + hData.getInteger(DataType.TEAM_DEATHS) + hData.getInteger(DataType.RANKED_DEATHS));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[18]]) ? 1 : 0)) {
            String string4;
            if (PlaceholderAPIHook.llIIIlllI(hData.getObject(DataType.ARENA))) {
                string4 = ((Arena)hData.getObject(DataType.ARENA)).getGameID();
                "".length();
                if ((0x7D ^ 0x79) < "   ".length()) {
                    return null;
                }
            } else {
                string4 = llIllll[lIIIIllI[19]];
            }
            return string4;
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[20]]) ? 1 : 0)) {
            return String.valueOf(hData.getInteger(DataType.SOLO_KILLS) + hData.getInteger(DataType.TEAM_KILLS) + hData.getInteger(DataType.RANKED_KILLS));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[21]]) ? 1 : 0)) {
            return String.valueOf(this.plugin.getArenaManager().getInArena(ArenaType.SOLO));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[22]]) ? 1 : 0)) {
            return String.valueOf(this.plugin.getArenaManager().getInArena(ArenaType.TEAM));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[23]]) ? 1 : 0)) {
            return String.valueOf(this.plugin.getArenaManager().getInArena(ArenaType.RANKED));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[24]]) ? 1 : 0)) {
            String string5;
            if (PlaceholderAPIHook.llIIIlllI(this.plugin.getRankManager().getRank(hData.getString(DataType.ELO_RANK)))) {
                string5 = this.plugin.getRankManager().getRank(hData.getString(DataType.ELO_RANK)).getPrefix();
                "".length();
                if (" ".length() < " ".length()) {
                    return null;
                }
            } else {
                string5 = llIllll[lIIIIllI[25]];
            }
            return string5;
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[26]]) ? 1 : 0)) {
            return this.decimalFormat.format(hData.getXpToNextLevel());
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[27]]) ? 1 : 0)) {
            return String.valueOf((Object)((int)(hData.getDouble(DataType.EXPERIENCE) * 100.0 / hData.getXpToNextLevel())));
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[28]]) ? 1 : 0)) {
            String string6;
            Arena arena = (Arena)hData.getObject(DataType.ARENA);
            if (PlaceholderAPIHook.llIIIlllI(arena)) {
                String string7;
                if (PlaceholderAPIHook.llIIIlllI(arena.getMostWanted())) {
                    string7 = arena.getMostWanted().getName();
                    "".length();
                    if (null != null) {
                        return null;
                    }
                } else {
                    string7 = llIllll[lIIIIllI[29]];
                }
                string6 = String.valueOf(string7);
                "".length();
                if ("   ".length() < 0) {
                    return null;
                }
            } else {
                string6 = llIllll[lIIIIllI[30]];
            }
            return string6;
        }
        if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(llIllll[lIIIIllI[31]]) ? 1 : 0)) {
            return this.plugin.getUtil().getProgressBar(hData.getString(DataType.LANG), hData.getDouble(DataType.EXPERIENCE), hData.getXpToNextLevel(), lIIIIllI[0], lIIIIllI[6]);
        }
        DataType[] dataTypeArray = DataType.values();
        int n = dataTypeArray.length;
        int n2 = lIIIIllI[0];
        while (PlaceholderAPIHook.llIIlIlII(n2, n)) {
            DataType dataType = dataTypeArray[n2];
            if (PlaceholderAPIHook.llIIIIllI(dataType.getType().equalsIgnoreCase(llIllll[lIIIIllI[32]]) ? 1 : 0)) {
                "".length();
                if (null != null) {
                    return null;
                }
            } else if (PlaceholderAPIHook.llIIIIllI(string.equalsIgnoreCase(dataType.getIdentifier()) ? 1 : 0)) {
                return String.valueOf(hData.getObject(dataType));
            }
            ++n2;
            "".length();
            if (((0x65 ^ 0x4A) & ~(0x40 ^ 0x6F)) == 0) continue;
            return null;
        }
        return null;
    }

    private static boolean llIIIIllI(int n) {
        return n != 0;
    }

    private static boolean llIIIlllI(Object object) {
        return object != null;
    }

    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }

    public String getIdentifier() {
        return llIllll[lIIIIllI[1]];
    }

    public String getAuthor() {
        return this.plugin.getDescription().getAuthors().toString();
    }

    private static boolean llIIlIlII(int n, int n2) {
        return n < n2;
    }

    public boolean persist() {
        return lIIIIllI[1];
    }

    private static void lIllIlIll() {
        llIllll = new String[lIIIIllI[33]];
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[0]] = PlaceholderAPIHook.lIIllIllI("S0Vt", "hkNUU");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[1]] = PlaceholderAPIHook.lIIllIlll("E5jvk30/dT0=", "ipnXE");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[2]] = PlaceholderAPIHook.lIIllIllI("PzUeFg==", "RTnIc");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[3]] = PlaceholderAPIHook.lIIlllIlI("92Bq+qwbUIQ=", "saJIY");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[4]] = PlaceholderAPIHook.lIIllIllI("Cg0HLA==", "glwsl");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[5]] = PlaceholderAPIHook.lIIllIllI("", "rhpom");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[6]] = PlaceholderAPIHook.lIIllIllI("PgUlJxkE", "avQFm");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[7]] = PlaceholderAPIHook.lIIlllIlI("Bos5ZvnLSPU=", "wGbcp");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[8]] = PlaceholderAPIHook.lIIllIlll("gzc+exr0EQKpcyzj1SpMUg==", "TMqFF");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[9]] = PlaceholderAPIHook.lIIllIlll("rTm8tx4tVfB6OShAOcdmh7YqkwX3VJ1d", "vcZuP");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[10]] = PlaceholderAPIHook.lIIllIlll("KkEfUBeOaP4=", "AjEhB");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[11]] = PlaceholderAPIHook.lIIlllIlI("P4jRL1al+iccuc24XUbiJQ==", "BBzbe");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[12]] = PlaceholderAPIHook.lIIlllIlI("6aJn3WSjUoM=", "UUjkr");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[13]] = PlaceholderAPIHook.lIIllIlll("VFdrzH5xD4k=", "cLAba");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[14]] = PlaceholderAPIHook.lIIlllIlI("nAROoO+zHvSCVz9oRl2OHQ==", "bGyMd");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[15]] = PlaceholderAPIHook.lIIllIlll("0CRiS+GTSQo=", "FjNLe");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[16]] = PlaceholderAPIHook.lIIlllIlI("NDzjUSDB1cdGs8jGPuyl2w==", "VnXji");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[17]] = PlaceholderAPIHook.lIIllIlll("E4ufkXZbdsfFOhgmeV8KuA==", "rxIbd");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[18]] = PlaceholderAPIHook.lIIllIllI("Ni4BLQw1", "QOlHe");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[19]] = PlaceholderAPIHook.lIIllIlll("D/6wLfFkXJU=", "uQsQG");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[20]] = PlaceholderAPIHook.lIIlllIlI("4x6cgdrnvRCGNeKgEr58gQ==", "QAtDA");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[21]] = PlaceholderAPIHook.lIIlllIlI("OKLy6aC5TW4sodSSb1UrXA==", "voyqy");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[22]] = PlaceholderAPIHook.lIIllIlll("2JOjnLy+mkEnZINxqPKfKg==", "FHxuz");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[23]] = PlaceholderAPIHook.lIIllIllI("OwAlDwY/CyUaBjwFHww=", "Rnzhg");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[24]] = PlaceholderAPIHook.lIIllIllI("Ay0lMggHLyEyChQkLAQC", "fAJmz");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[25]] = PlaceholderAPIHook.lIIllIllI("AhAWGg==", "lezvT");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[26]] = PlaceholderAPIHook.lIIlllIlI("UNSlAgGO+dMUu1l5N6J/CQ==", "qviSL");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[27]] = PlaceholderAPIHook.lIIlllIlI("BlRFN+w2xKZc+VFJNsRlhH/SUPQLXbYi", "nUcjH");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[28]] = PlaceholderAPIHook.lIIllIllI("AB8aGWYaEQcZLgk=", "mpimK");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[29]] = PlaceholderAPIHook.lIIlllIlI("WkKnsjY5Lak=", "jIMig");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[30]] = PlaceholderAPIHook.lIIllIllI("", "NHocc");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[31]] = PlaceholderAPIHook.lIIlllIlI("ApdXT48g8WUsjooUAsgl9w==", "bnSlj");
        PlaceholderAPIHook.llIllll[PlaceholderAPIHook.lIIIIllI[32]] = PlaceholderAPIHook.lIIllIllI("FgMrEQ==", "zjXeT");
    }

    private static String lIIlllIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIIIIlIl() {
        lIIIIllI = new int[34];
        PlaceholderAPIHook.lIIIIllI[0] = (0x6C ^ 0x77 ^ (0xBA ^ 0xB4)) & (0x69 ^ 0x39 ^ (0x4F ^ 0xA) ^ -" ".length());
        PlaceholderAPIHook.lIIIIllI[1] = " ".length();
        PlaceholderAPIHook.lIIIIllI[2] = "  ".length();
        PlaceholderAPIHook.lIIIIllI[3] = "   ".length();
        PlaceholderAPIHook.lIIIIllI[4] = 88 + 36 - 99 + 158 ^ 50 + 19 - -40 + 70;
        PlaceholderAPIHook.lIIIIllI[5] = 81 + 9 - -78 + 11 ^ 179 + 139 - 307 + 171;
        PlaceholderAPIHook.lIIIIllI[6] = 0xBE ^ 0xB8;
        PlaceholderAPIHook.lIIIIllI[7] = 7 ^ 0;
        PlaceholderAPIHook.lIIIIllI[8] = 0x40 ^ 0x48;
        PlaceholderAPIHook.lIIIIllI[9] = 0x5F ^ 0x56;
        PlaceholderAPIHook.lIIIIllI[10] = 0x3B ^ 0x37 ^ (0xB4 ^ 0xB2);
        PlaceholderAPIHook.lIIIIllI[11] = 5 ^ 0xE;
        PlaceholderAPIHook.lIIIIllI[12] = 0x26 ^ 0x2A;
        PlaceholderAPIHook.lIIIIllI[13] = 30 + 71 - 18 + 119 ^ 139 + 190 - 184 + 54;
        PlaceholderAPIHook.lIIIIllI[14] = 0x54 ^ 8 ^ (0x72 ^ 0x20);
        PlaceholderAPIHook.lIIIIllI[15] = 37 + 177 - 128 + 118 ^ 160 + 192 - 260 + 103;
        PlaceholderAPIHook.lIIIIllI[16] = 0xBE ^ 0xAE;
        PlaceholderAPIHook.lIIIIllI[17] = 0x34 ^ 0x25;
        PlaceholderAPIHook.lIIIIllI[18] = 0x46 ^ 0x14 ^ (4 ^ 0x44);
        PlaceholderAPIHook.lIIIIllI[19] = 0x49 ^ 0x5A;
        PlaceholderAPIHook.lIIIIllI[20] = 0x1E ^ 0x69 ^ (0xD6 ^ 0xB5);
        PlaceholderAPIHook.lIIIIllI[21] = 0x94 ^ 0x81;
        PlaceholderAPIHook.lIIIIllI[22] = 0x90 ^ 0x86;
        PlaceholderAPIHook.lIIIIllI[23] = 0x55 ^ 2 ^ (0xE2 ^ 0xA2);
        PlaceholderAPIHook.lIIIIllI[24] = 0x8A ^ 0x92;
        PlaceholderAPIHook.lIIIIllI[25] = 0x55 ^ 0x4C;
        PlaceholderAPIHook.lIIIIllI[26] = 0x39 ^ 0x23;
        PlaceholderAPIHook.lIIIIllI[27] = 0x8D ^ 0x96;
        PlaceholderAPIHook.lIIIIllI[28] = 0x12 ^ 0xE;
        PlaceholderAPIHook.lIIIIllI[29] = "   ".length() ^ (0x69 ^ 0x77);
        PlaceholderAPIHook.lIIIIllI[30] = 147 + 135 - 156 + 23 ^ 22 + 100 - 81 + 98;
        PlaceholderAPIHook.lIIIIllI[31] = 0x1E ^ 3 ^ "  ".length();
        PlaceholderAPIHook.lIIIIllI[32] = 0xBF ^ 0xB2 ^ (0x68 ^ 0x45);
        PlaceholderAPIHook.lIIIIllI[33] = 66 + 26 - -11 + 25 ^ 125 + 46 - 64 + 54;
    }
}

