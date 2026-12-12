/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.nametagedit.plugin.NametagEdit
 *  com.nametagedit.plugin.api.INametagApi
 *  me.neznamy.tab.api.TABAPI
 *  me.neznamy.tab.api.TabPlayer
 *  org.bukkit.ChatColor
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.Player
 *  org.bukkit.scoreboard.Scoreboard
 *  org.bukkit.scoreboard.Team
 */
package com.axeelheaven.hskywars.api;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.nametagedit.plugin.NametagEdit;
import com.nametagedit.plugin.api.INametagApi;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import me.neznamy.tab.api.TABAPI;
import me.neznamy.tab.api.TabPlayer;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class NametagAPI {
    private final /* synthetic */ ChatColor SPECTATOR;
    private final /* synthetic */ HashMap<Player, HashMap<String, String>> data;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ ChatColor FRIEND;
    private final /* synthetic */ boolean tabAPI;
    private /* synthetic */ INametagApi nameTagEdit;
    private final /* synthetic */ ChatColor ENEMY;
    private static final /* synthetic */ String[] lllIllII;
    private final /* synthetic */ boolean enabled;
    private static final /* synthetic */ int[] llllIIll;

    private static boolean lIlIIlIlII(Object object) {
        return object != null;
    }

    private static String lIIllllIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllIIll[0];
        while (NametagAPI.lIlIIllIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (null == null) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIlIIlllII(Object object) {
        return object == null;
    }

    static {
        NametagAPI.lIlIIIlIIl();
        NametagAPI.lIlIIIIlII();
    }

    private static boolean lIlIIIllII(int n) {
        return n != 0;
    }

    private static String lIIllllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIIlIIll(int n) {
        return n == 0;
    }

    private static String lIIllllIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llllIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIIllIII(int n, int n2) {
        return n < n2;
    }

    private Team getTeam(String string, Scoreboard scoreboard, ChatColor chatColor) {
        if (NametagAPI.lIlIIlllII(scoreboard.getTeam(string))) {
            scoreboard.registerNewTeam(string);
            "".length();
            scoreboard.getTeam(string).setPrefix(chatColor.toString());
            return scoreboard.getTeam(string);
        }
        return scoreboard.getTeam(string);
    }

    public void save(Player player) {
        TabPlayer tabPlayer;
        if (NametagAPI.lIlIIlIIll(this.enabled ? 1 : 0)) {
            return;
        }
        if (NametagAPI.lIlIIlIIll(this.data.containsKey(player) ? 1 : 0)) {
            this.data.put(player, new HashMap());
            "".length();
        }
        if (NametagAPI.lIlIIlIlII(this.nameTagEdit)) {
            this.data.get(player).put(lllIllII[llllIIll[8]], this.nameTagEdit.getNametag(player).getPrefix());
            "".length();
            this.data.get(player).put(lllIllII[llllIIll[9]], this.nameTagEdit.getNametag(player).getSuffix());
            "".length();
            this.nameTagEdit.clearNametag(player);
            "".length();
            if ("   ".length() >= (0x81 ^ 0x85)) {
                return;
            }
        } else if (NametagAPI.lIlIIIllII(this.tabAPI ? 1 : 0) && NametagAPI.lIlIIlIlII(tabPlayer = TABAPI.getPlayer((UUID)player.getUniqueId()))) {
            tabPlayer.pauseTeamHandling();
        }
    }

    public void update(Player player) {
        if (NametagAPI.lIlIIlIIll(this.enabled ? 1 : 0)) {
            return;
        }
        Team[] teamArray = new Team[llllIIll[3]];
        teamArray[NametagAPI.llllIIll[0]] = this.getTeam(lllIllII[llllIIll[10]], player.getScoreboard(), this.ENEMY);
        teamArray[NametagAPI.llllIIll[1]] = this.getTeam(lllIllII[llllIIll[11]], player.getScoreboard(), this.FRIEND);
        teamArray[NametagAPI.llllIIll[2]] = this.getTeam(lllIllII[llllIIll[12]], player.getScoreboard(), this.SPECTATOR);
        Team[] teamArray2 = teamArray;
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (NametagAPI.lIlIIlIlII(arena)) {
            Object object = teamArray2;
            int n = ((Team[])object).length;
            int n2 = llllIIll[0];
            while (NametagAPI.lIlIIllIII(n2, n)) {
                Team team = object[n2];
                Set set = team.getPlayers();
                Team team2 = team;
                team2.getClass();
                "".length();
                set.forEach(arg_0 -> ((Team)team2).removePlayer(arg_0));
                ++n2;
                "".length();
                if (" ".length() != 0) continue;
                return;
            }
            object = arena.getCached().iterator();
            while (NametagAPI.lIlIIIllII(object.hasNext() ? 1 : 0)) {
                Player player2 = (Player)object.next();
                if (NametagAPI.lIlIIIllII(arena.getSpectators().contains(player2) ? 1 : 0)) {
                    teamArray2[llllIIll[2]].addPlayer((OfflinePlayer)player2);
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else if (NametagAPI.lIlIIIllII(arena.isArenaType(ArenaType.TEAM) ? 1 : 0) && NametagAPI.lIlIIlIlII(hData.getObject(DataType.TEAM)) && NametagAPI.lIlIIIllII(((com.axeelheaven.hskywars.arenas.team.Team)hData.getObject(DataType.TEAM)).getCached().contains(player2) ? 1 : 0)) {
                    teamArray2[llllIIll[1]].addPlayer((OfflinePlayer)player2);
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else if (NametagAPI.lIlIIIllII(player2.equals(player) ? 1 : 0)) {
                    teamArray2[llllIIll[1]].addPlayer((OfflinePlayer)player2);
                    "".length();
                    if (-"  ".length() > 0) {
                        return;
                    }
                } else {
                    teamArray2[llllIIll[0]].addPlayer((OfflinePlayer)player2);
                }
                "".length();
                if (((49 + 70 - 9 + 31 ^ 59 + 49 - -2 + 34) & (87 + 13 - 51 + 78 ^ (0xE9 ^ 0x8B) ^ -" ".length())) >= ((0x4E ^ 0x18 ^ (0x25 ^ 0x4F)) & (0x1E ^ 0x26 ^ (0xC1 ^ 0xC5) ^ -" ".length()))) continue;
                return;
            }
            "".length();
            if (((0x62 ^ 0x14 ^ (0xDB ^ 0xB0)) & (0x88 ^ 0xC0 ^ (0x37 ^ 0x62) ^ -" ".length())) != 0) {
                return;
            }
        } else {
            Team[] teamArray3 = teamArray2;
            int n = teamArray3.length;
            int n3 = llllIIll[0];
            while (NametagAPI.lIlIIllIII(n3, n)) {
                Team team = teamArray3[n3];
                Set set = team.getPlayers();
                Team team3 = team;
                team3.getClass();
                "".length();
                set.forEach(arg_0 -> ((Team)team3).removePlayer(arg_0));
                ++n3;
                "".length();
                if ((0xEA ^ 0xAC ^ (0x20 ^ 0x63)) != 0) continue;
                return;
            }
            if (NametagAPI.lIlIIlIlII(this.nameTagEdit) && NametagAPI.lIlIIIllII(this.data.containsKey(player) ? 1 : 0)) {
                this.nameTagEdit.setNametag(player, this.data.get(player).get(lllIllII[llllIIll[13]]), this.data.get(player).get(lllIllII[llllIIll[14]]));
                this.nameTagEdit.reloadNametag(player);
                "".length();
                if (((0 + 70 - -64 + 3 ^ 44 + 44 - -42 + 24) & (3 ^ 0x61 ^ (0x3D ^ 0x4C) ^ -" ".length())) == "   ".length()) {
                    return;
                }
            } else if (NametagAPI.lIlIIIllII(this.tabAPI ? 1 : 0) && NametagAPI.lIlIIIllII(TABAPI.getPlayer((UUID)player.getUniqueId()).hasTeamHandlingPaused() ? 1 : 0)) {
                TABAPI.getPlayer((UUID)player.getUniqueId()).resumeTeamHandling();
            }
        }
    }

    public HashMap<Player, HashMap<String, String>> getData() {
        return this.data;
    }

    private static void lIlIIIIlII() {
        lllIllII = new String[llllIIll[15]];
        NametagAPI.lllIllII[NametagAPI.llllIIll[0]] = NametagAPI.lIIllllIII("v5e/4KvECH/7w/gH8UOoqw==", "iBIty");
        NametagAPI.lllIllII[NametagAPI.llllIIll[1]] = NametagAPI.lIIllllIII("0gCVY8bWG9lk6sQpq+GhAifcKLu2+3Mj", "CRLAN");
        NametagAPI.lllIllII[NametagAPI.llllIIll[2]] = NametagAPI.lIIllllIlI("Aik2", "Vhtkn");
        NametagAPI.lllIllII[NametagAPI.llllIIll[3]] = NametagAPI.lIIllllIlI("FywlcQkiHkc5DiwGAjU=", "CmgQa");
        NametagAPI.lllIllII[NametagAPI.llllIIll[4]] = NametagAPI.lIIllllIII("1+EuJ8IlKz3N3+mw/jQ9VxL+OOdFc1zl", "ZQiEf");
        NametagAPI.lllIllII[NametagAPI.llllIIll[5]] = NametagAPI.lIIllllIll("wJMeR3Z7Ysh8h7WXjcUeL8bYtf6TrKLW", "nDFAN");
        NametagAPI.lllIllII[NametagAPI.llllIIll[6]] = NametagAPI.lIIllllIll("xnVts1z1NMQrnYEjNT0wzGBFOCFdcOea", "vrirl");
        NametagAPI.lllIllII[NametagAPI.llllIIll[7]] = NametagAPI.lIIllllIII("sC/g36LHoczKREe8In4G0SgOSDQry6xK", "yjTHP");
        NametagAPI.lllIllII[NametagAPI.llllIIll[8]] = NametagAPI.lIIllllIll("KEPw6XTWdPE=", "bbeOL");
        NametagAPI.lllIllII[NametagAPI.llllIIll[9]] = NametagAPI.lIIllllIII("8EYLVKQjWDw=", "gXtoV");
        NametagAPI.lllIllII[NametagAPI.llllIIll[10]] = NametagAPI.lIIllllIll("wThwwMoP2LwZNuMtxfX36Q==", "fmVat");
        NametagAPI.lllIllII[NametagAPI.llllIIll[11]] = NametagAPI.lIIllllIll("V9+9PRahPzVZxhmtIG73HA==", "UibuL");
        NametagAPI.lllIllII[NametagAPI.llllIIll[12]] = NametagAPI.lIIllllIll("IZovZHq3KLamasPxaqBEnA==", "wPMQc");
        NametagAPI.lllIllII[NametagAPI.llllIIll[13]] = NametagAPI.lIIllllIll("tL7IfrRoBm0=", "zNeRl");
        NametagAPI.lllIllII[NametagAPI.llllIIll[14]] = NametagAPI.lIIllllIII("VXRhnBlXy6k=", "izSPt");
    }

    public NametagAPI(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.data = new HashMap();
        if (NametagAPI.lIlIIIllII(hSkyWars.getServer().getPluginManager().isPluginEnabled(lllIllII[llllIIll[0]]) ? 1 : 0)) {
            this.nameTagEdit = NametagEdit.getApi();
            hSkyWars.getUtil().console(lllIllII[llllIIll[1]]);
        }
        this.tabAPI = hSkyWars.getServer().getPluginManager().isPluginEnabled(lllIllII[llllIIll[2]]);
        if (NametagAPI.lIlIIIllII(this.tabAPI ? 1 : 0)) {
            hSkyWars.getUtil().console(lllIllII[llllIIll[3]]);
        }
        this.enabled = this.plugin.getSettings().getBoolean(lllIllII[llllIIll[4]]);
        this.ENEMY = ChatColor.valueOf((String)hSkyWars.getSettings().getString(lllIllII[llllIIll[5]]).toUpperCase());
        this.FRIEND = ChatColor.valueOf((String)hSkyWars.getSettings().getString(lllIllII[llllIIll[6]]).toUpperCase());
        this.SPECTATOR = ChatColor.valueOf((String)hSkyWars.getSettings().getString(lllIllII[llllIIll[7]]).toUpperCase());
    }

    private static void lIlIIIlIIl() {
        llllIIll = new int[16];
        NametagAPI.llllIIll[0] = (0xEC ^ 0xA6 ^ (0x4F ^ 0x57)) & (0x2D ^ 0x3F ^ (0 ^ 0x40) ^ -" ".length());
        NametagAPI.llllIIll[1] = " ".length();
        NametagAPI.llllIIll[2] = "  ".length();
        NametagAPI.llllIIll[3] = "   ".length();
        NametagAPI.llllIIll[4] = 0x96 ^ 0x92;
        NametagAPI.llllIIll[5] = 0x3C ^ 0x39;
        NametagAPI.llllIIll[6] = 0x78 ^ 0x7E;
        NametagAPI.llllIIll[7] = 0x69 ^ 0x6E;
        NametagAPI.llllIIll[8] = 0x5E ^ 0x50 ^ (0x50 ^ 0x56);
        NametagAPI.llllIIll[9] = 82 + 86 - 135 + 119 ^ 108 + 68 - 34 + 3;
        NametagAPI.llllIIll[10] = 0x1D ^ 0x34 ^ (0x1A ^ 0x39);
        NametagAPI.llllIIll[11] = 86 + 101 - 102 + 54 ^ 35 + 98 - 37 + 32;
        NametagAPI.llllIIll[12] = 2 ^ 0x47 ^ (7 ^ 0x4E);
        NametagAPI.llllIIll[13] = 0x1D ^ 0x53 ^ (0x16 ^ 0x55);
        NametagAPI.llllIIll[14] = 0x9B ^ 0x95;
        NametagAPI.llllIIll[15] = 0xAE ^ 0xA1;
    }
}

