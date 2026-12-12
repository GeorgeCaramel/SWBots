/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.ranks;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.SeasonUpdateEvent;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.tops.Top;
import com.axeelheaven.hskywars.ranks.Rank;
import com.axeelheaven.hskywars.ranks.Season;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.plugin.Plugin;

public class RankManager {
    private /* synthetic */ Rank defaultRank;
    private static final /* synthetic */ String[] lIIlIlIII;
    private final /* synthetic */ int levelRequired;
    private final /* synthetic */ Season season;
    private static final /* synthetic */ int[] lIIlllIll;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Integer, Rank> ranks;

    private static String llIIllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlllIll[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIlIIlIll() {
        lIIlIlIII = new String[lIIlllIll[28]];
        RankManager.lIIlIlIII[RankManager.lIIlllIll[0]] = RankManager.llIIlIlIll("joLjVQx3A6sEe8hgfzQqYeFlEGqF3+tO", "EPUsz");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[1]] = RankManager.llIIllIIII("qNT3Tw/s9hvC46ywD0dHuzWaXNtw7c1B", "Xudlk");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[2]] = RankManager.llIIlIlIll("101D9X5fILZ1SL0zI086fYh8THXZdUyI", "XYlRG");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[3]] = RankManager.llIIllIIII("zubjQo3BHupozmQM8kIIwcF5ujlmp/zn", "lSmwj");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[4]] = RankManager.llIIllIlIl("FRAsES4IEitLJBMHKgApEiosDCoD", "fuXeG");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[5]] = RankManager.llIIllIIII("uySIuVgD6OU=", "ziZpT");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[6]] = RankManager.llIIllIlIl("HwwmIDwCDiF6JwkaNyAKHx0zICY=", "liRTU");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[7]] = RankManager.llIIllIlIl("FjYwJD0LNDd+MBAhJSQ9Cj0=", "eSDPT");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[9]] = RankManager.llIIllIIII("we/yD+sI5ILS4nCWtLM2pX918C5chrU0", "VopDE");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[10]] = RankManager.llIIllIIII("ZMj9ZPpKPHgZTm0blI7k09FgkYEG2f5d", "qUPhE");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[11]] = RankManager.llIIllIIII("mKy6w6EegRw=", "fMZeV");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[13]] = RankManager.llIIllIlIl("NDQ9BjFo", "FUSmB");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[14]] = RankManager.llIIllIlIl("bBI6Fi4rGg==", "BbHsH");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[15]] = RankManager.llIIlIlIll("A5vbQmbUMjA=", "RWsgv");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[16]] = RankManager.llIIllIIII("pHiidmdX48w=", "vxaJn");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[17]] = RankManager.llIIlIlIll("RVSLmeBXFsxZRcwlOVQNYA==", "YeSQb");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[18]] = RankManager.llIIlIlIll("FyznKN16XFo=", "sqseV");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[19]] = RankManager.llIIllIlIl("Wjo8OyU=", "tMUUV");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[20]] = RankManager.llIIllIlIl("ASArCw==", "oOEny");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[21]] = RankManager.llIIllIIII("f1po791MlLy0qZ5XnK0TYw==", "sAoDh");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[22]] = RankManager.llIIllIlIl("MDMWNGE=", "TRbUO");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[23]] = RankManager.llIIlIlIll("o1DtQSUNJxQ=", "GZYjg");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[24]] = RankManager.llIIlIlIll("g6XAgyyvoEI=", "aBksZ");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[25]] = RankManager.llIIllIIII("nHQjta1ta0J6n2WjVQZW93HpM3AmNbXt", "KXvxu");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[26]] = RankManager.llIIllIIII("5bnDhPobgnfZvHM+ZtlJXSmTxX+cVCar", "jlTUn");
        RankManager.lIIlIlIII[RankManager.lIIlllIll[27]] = RankManager.llIIlIlIll("AnLRG7cj1MzzbTgHxjRP30aZWVPqq16j", "igOLV");
    }

    public Rank getRank(Player player) {
        HData hData = this.plugin.getGameManager().getData(player);
        int n = hData.getInteger(DataType.ELO);
        Iterator<Integer> iterator = this.ranks.keySet().iterator();
        while (RankManager.lllIIIIllI(iterator.hasNext() ? 1 : 0)) {
            int n2 = iterator.next();
            if (RankManager.lllIIIIllI(this.ranks.containsKey(n2 + lIIlllIll[1]) ? 1 : 0) && RankManager.lllIIIlIIl(n, this.ranks.get(n2 + lIIlllIll[1]).getEloNeed())) {
                return this.ranks.get(n2);
            }
            "".length();
            if ((58 + 34 - -37 + 19 ^ 42 + 113 - 148 + 137) > "  ".length()) continue;
            return null;
        }
        if (RankManager.lllIIIlIll(n, this.ranks.get(this.ranks.size() - lIIlllIll[1]).getEloNeed())) {
            return this.ranks.get(this.ranks.size() - lIIlllIll[1]);
        }
        return this.defaultRank;
    }

    public int getLevelRequired() {
        return this.levelRequired;
    }

    private static boolean lllIIIIllI(int n) {
        return n != 0;
    }

    private static void lllIIIIlIl() {
        lIIlllIll = new int[29];
        RankManager.lIIlllIll[0] = (0x45 ^ 0x42 ^ (0x68 ^ 0x28)) & (0xC7 ^ 0x95 ^ (0x88 ^ 0x9D) ^ -" ".length());
        RankManager.lIIlllIll[1] = " ".length();
        RankManager.lIIlllIll[2] = "  ".length();
        RankManager.lIIlllIll[3] = "   ".length();
        RankManager.lIIlllIll[4] = 0xB7 ^ 0xA9 ^ (0x30 ^ 0x2A);
        RankManager.lIIlllIll[5] = 0x63 ^ 0x66;
        RankManager.lIIlllIll[6] = 0x37 ^ 0x5B ^ (0x2E ^ 0x44);
        RankManager.lIIlllIll[7] = 0x46 ^ 0x41;
        RankManager.lIIlllIll[8] = -(0xFFFFEFCF & 0x3C3E) & (0xFFFFFDDF & 0x17FAD);
        RankManager.lIIlllIll[9] = 0x3C ^ 0x34;
        RankManager.lIIlllIll[10] = 0xB9 ^ 0xC7 ^ (0xD2 ^ 0xA5);
        RankManager.lIIlllIll[11] = 0x9F ^ 0x95;
        RankManager.lIIlllIll[12] = 0x35 ^ 0x13;
        RankManager.lIIlllIll[13] = 0x53 ^ 0x69 ^ (0x3D ^ 0xC);
        RankManager.lIIlllIll[14] = 76 + 128 - 154 + 81 ^ 123 + 72 - 57 + 5;
        RankManager.lIIlllIll[15] = 0x2A ^ 0x27;
        RankManager.lIIlllIll[16] = 60 + 18 - 0 + 106 ^ 61 + 77 - -40 + 4;
        RankManager.lIIlllIll[17] = 0xB1 ^ 0xBE;
        RankManager.lIIlllIll[18] = 0x2D ^ 0x1A ^ (0x14 ^ 0x33);
        RankManager.lIIlllIll[19] = 0x25 ^ 0x34;
        RankManager.lIIlllIll[20] = 120 + 41 - 140 + 165 ^ 115 + 129 - 234 + 158;
        RankManager.lIIlllIll[21] = 0x73 ^ 0x77 ^ (0xB ^ 0x1C);
        RankManager.lIIlllIll[22] = 94 + 94 - 121 + 92 ^ 57 + 51 - 86 + 117;
        RankManager.lIIlllIll[23] = 0xAC ^ 0xC3 ^ (0x5D ^ 0x27);
        RankManager.lIIlllIll[24] = 0x40 ^ 0x56;
        RankManager.lIIlllIll[25] = 0x33 ^ 0x24;
        RankManager.lIIlllIll[26] = 0x28 ^ 0x7D ^ (0xF5 ^ 0xB8);
        RankManager.lIIlllIll[27] = 0x14 ^ 0xD;
        RankManager.lIIlllIll[28] = 0x71 ^ 0x6B;
    }

    public Season getSeason() {
        return this.season;
    }

    private static boolean lllIIIlllI(Object object) {
        return object != null;
    }

    private static boolean lllIIIllll(int n) {
        return n < 0;
    }

    public void reduce() {
        if (RankManager.lllIIIlllI(this.season.getHologram())) {
            this.season.updateHologram();
        }
        if (RankManager.lllIIIllll(RankManager.lllIIIllIl(this.season.getTime() - System.currentTimeMillis(), 1L))) {
            String string;
            String string2;
            Top top = this.plugin.getTopManager().getTop(lIIlIlIII[lIIlllIll[17]], lIIlllIll[1]);
            HConfiguration hConfiguration = this.plugin.getRanks();
            String string3 = String.valueOf(new StringBuilder().append(lIIlIlIII[lIIlllIll[18]]).append(this.season.getSeason()).append(lIIlIlIII[lIIlllIll[19]]));
            if (RankManager.lllIIIlllI(top)) {
                string2 = top.getName();
                "".length();
                if (" ".length() == 0) {
                    return;
                }
            } else {
                string2 = lIIlIlIII[lIIlllIll[20]];
            }
            hConfiguration.set(string3, string2);
            Top top2 = this.plugin.getTopManager().getTop(lIIlIlIII[lIIlllIll[21]], lIIlllIll[1]);
            HConfiguration hConfiguration2 = this.plugin.getRanks();
            String string4 = String.valueOf(new StringBuilder().append(lIIlIlIII[lIIlllIll[22]]).append(this.season.getSeason()).append(lIIlIlIII[lIIlllIll[23]]));
            if (RankManager.lllIIIlllI(top2)) {
                string = top2.getName();
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                string = lIIlIlIII[lIIlllIll[24]];
            }
            hConfiguration2.set(string4, string);
            this.season.setTime(System.currentTimeMillis() + (long)(this.plugin.getRanks().getInt(lIIlIlIII[lIIlllIll[25]]) * lIIlllIll[8]) * 1000L);
            this.season.setSeason(this.season.getSeason() + lIIlllIll[1]);
            this.save();
            DataType[] dataTypeArray = new DataType[lIIlllIll[13]];
            dataTypeArray[RankManager.lIIlllIll[0]] = DataType.RANKED_KILLS;
            dataTypeArray[RankManager.lIIlllIll[1]] = DataType.RANKED_DEATHS;
            dataTypeArray[RankManager.lIIlllIll[2]] = DataType.RANKED_WINS;
            dataTypeArray[RankManager.lIIlllIll[3]] = DataType.RANKED_SHOTS;
            dataTypeArray[RankManager.lIIlllIll[4]] = DataType.RANKED_HITS;
            dataTypeArray[RankManager.lIIlllIll[5]] = DataType.RANKED_PLAYED;
            dataTypeArray[RankManager.lIIlllIll[6]] = DataType.RANKED_BLOCKS_BROKEN;
            dataTypeArray[RankManager.lIIlllIll[7]] = DataType.RANKED_BLOCKS_PLACED;
            dataTypeArray[RankManager.lIIlllIll[9]] = DataType.RANKED_WALKED;
            dataTypeArray[RankManager.lIIlllIll[10]] = DataType.RANKED_TIME_PLAYED;
            dataTypeArray[RankManager.lIIlllIll[11]] = DataType.ELO;
            List<DataType> list = Arrays.asList(dataTypeArray);
            this.plugin.getServer().getOnlinePlayers().forEach(player -> {
                HData hData = this.plugin.getGameManager().getData((Player)player);
                list.forEach(dataType -> {
                    hData.setInteger((DataType)((Object)((Object)dataType)), lIIlllIll[0]);
                    "".length();
                });
                hData.setInteger(DataType.SEASON, this.season.getSeason());
                "".length();
                hData.setString(DataType.ELO_RANK, this.defaultRank.getName());
                "".length();
            });
            this.plugin.getServer().getPluginManager().callEvent((Event)new SeasonUpdateEvent(this.season));
        }
    }

    private static String llIIllIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlllIll[0];
        while (RankManager.lllIIIlIIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public Rank getNextRank(Player player) {
        HData hData = this.plugin.getGameManager().getData(player);
        int n = hData.getInteger(DataType.ELO);
        Iterator<Integer> iterator = this.ranks.keySet().iterator();
        while (RankManager.lllIIIIllI(iterator.hasNext() ? 1 : 0)) {
            int n2 = iterator.next();
            if (RankManager.lllIIIIllI(this.ranks.containsKey(n2 + lIIlllIll[1]) ? 1 : 0) && RankManager.lllIIIlIIl(n, this.ranks.get(n2 + lIIlllIll[1]).getEloNeed())) {
                return this.ranks.get(n2 + lIIlllIll[1]);
            }
            "".length();
            if (-"   ".length() < 0) continue;
            return null;
        }
        if (RankManager.lllIIIlIll(n, this.ranks.get(this.ranks.size() - lIIlllIll[1]).getEloNeed())) {
            return this.ranks.get(this.ranks.size() - lIIlllIll[1]);
        }
        return this.defaultRank;
    }

    public HashMap<Integer, Rank> getRanks() {
        return this.ranks;
    }

    public void save() {
        this.plugin.getRanks().set(lIIlIlIII[lIIlllIll[26]], this.season.getSeason());
        this.plugin.getRanks().set(lIIlIlIII[lIIlllIll[27]], this.season.getTime());
        this.plugin.getRanks().save().reload();
    }

    private static int lllIIIllIl(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    private static boolean lllIIIlIll(int n, int n2) {
        return n >= n2;
    }

    public Rank getRank(Integer n) {
        Iterator<Integer> iterator = this.ranks.keySet().iterator();
        while (RankManager.lllIIIIllI(iterator.hasNext() ? 1 : 0)) {
            int n2 = iterator.next();
            if (RankManager.lllIIIIllI(this.ranks.containsKey(n2 + lIIlllIll[1]) ? 1 : 0) && RankManager.lllIIIlIIl(n, this.ranks.get(n2 + lIIlllIll[1]).getEloNeed())) {
                return this.ranks.get(n2);
            }
            "".length();
            if (" ".length() >= -" ".length()) continue;
            return null;
        }
        if (RankManager.lllIIIlIll(n, this.ranks.get(this.ranks.size() - lIIlllIll[1]).getEloNeed())) {
            return this.ranks.get(this.ranks.size() - lIIlllIll[1]);
        }
        return this.defaultRank;
    }

    private static String llIIlIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public Rank getRank(String string) {
        Iterator<Rank> iterator = this.ranks.values().iterator();
        while (RankManager.lllIIIIllI(iterator.hasNext() ? 1 : 0)) {
            Rank rank = iterator.next();
            if (RankManager.lllIIIIllI(rank.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return rank;
            }
            "".length();
            if ("   ".length() > " ".length()) continue;
            return null;
        }
        return null;
    }

    private static boolean lllIIIlIII(int n) {
        return n == 0;
    }

    public Rank getDefaultRank() {
        return this.defaultRank;
    }

    public long getDaysLeft() {
        return TimeUnit.MILLISECONDS.toDays(this.season.getTime());
    }

    static {
        RankManager.lllIIIIlIl();
        RankManager.llIlIIlIll();
    }

    private static boolean lllIIIlIIl(int n, int n2) {
        return n < n2;
    }

    public RankManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.ranks = new HashMap();
        this.levelRequired = hSkyWars.getRanks().getInt(lIIlIlIII[lIIlllIll[0]]);
        this.reload();
        Iterator<Rank> iterator = this.ranks.values().iterator();
        while (RankManager.lllIIIIllI(iterator.hasNext() ? 1 : 0)) {
            Rank rank = iterator.next();
            if (RankManager.lllIIIIllI(hSkyWars.getRanks().getString(lIIlIlIII[lIIlllIll[1]]).equalsIgnoreCase(rank.getName()) ? 1 : 0)) {
                this.defaultRank = rank;
                "".length();
                if (null == null) break;
                throw null;
            }
            "".length();
            if ("  ".length() > 0) continue;
            throw null;
        }
        this.season = new Season(hSkyWars, hSkyWars.getRanks().getInt(lIIlIlIII[lIIlllIll[2]]), hSkyWars.getRanks().getLong(lIIlIlIII[lIIlllIll[3]]));
        if (!RankManager.lllIIIlIII(hSkyWars.getRanks().getString(lIIlIlIII[lIIlllIll[4]]).equalsIgnoreCase(lIIlIlIII[lIIlllIll[5]]) ? 1 : 0) || RankManager.lllIIIIllI(hSkyWars.getRanks().isSet(lIIlIlIII[lIIlllIll[6]]) ? 1 : 0)) {
            this.season.setTime(System.currentTimeMillis() + (long)(hSkyWars.getRanks().getInt(lIIlIlIII[lIIlllIll[7]]) * lIIlllIll[8]) * 1000L);
            this.season.setSeason(this.season.getSeason() + lIIlllIll[1]);
            this.save();
            hSkyWars.getServer().getPluginManager().callEvent((Event)new SeasonUpdateEvent(this.season));
            if (RankManager.lllIIIIllI(hSkyWars.getRanks().isSet(lIIlIlIII[lIIlllIll[9]]) ? 1 : 0)) {
                this.plugin.getRanks().set(lIIlIlIII[lIIlllIll[10]], null);
                hSkyWars.getRanks().save().reload();
            }
        }
        this.plugin.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, this::reduce, 20L, 20L);
        "".length();
    }

    public void reload() {
        int n = lIIlllIll[0];
        this.ranks.clear();
        Iterator iterator = this.plugin.getRanks().getConfigurationSection(lIIlIlIII[lIIlllIll[11]]).getKeys(lIIlllIll[0]).iterator();
        while (RankManager.lllIIIIllI(iterator.hasNext() ? 1 : 0)) {
            String string = (String)iterator.next();
            String string2 = ChatColor.translateAlternateColorCodes((char)lIIlllIll[12], (String)this.plugin.getRanks().getString(String.valueOf(new StringBuilder().append(lIIlIlIII[lIIlllIll[13]]).append(string).append(lIIlIlIII[lIIlllIll[14]]))));
            int n2 = this.plugin.getRanks().getInt(String.valueOf(new StringBuilder().append(lIIlIlIII[lIIlllIll[15]]).append(string).append(lIIlIlIII[lIIlllIll[16]])));
            this.ranks.put(n, new Rank(string, n, string2, n2));
            "".length();
            ++n;
            "".length();
            if (((0x21 ^ 0x14) & ~(0xA2 ^ 0x97)) == ((0x7A ^ 0x4D) & ~(0x36 ^ 1))) continue;
            return;
        }
    }
}

