/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.WorldBorder
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerKickEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.scoreboard;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.arenas.events.MatchEvent;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.scoreboard.ScoreboardUtil;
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
import org.bukkit.Bukkit;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class ScoreboardManager
implements Listener {
    private /* synthetic */ String animation;
    private final /* synthetic */ List<String> titleFrames;
    /* synthetic */ int currentFrame;
    private static final /* synthetic */ int[] lIlIIIlI;
    private /* synthetic */ String title;
    private final /* synthetic */ HashMap<Player, ScoreboardUtil> scoreboards;
    private /* synthetic */ boolean animatedTitle;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lllIIII;

    private static String lIlIIIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIIIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIIIlI[0];
        while (ScoreboardManager.llllllllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x6B ^ 0x6F) > "   ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        Player player = playerQuitEvent.getPlayer();
        this.scoreboards.remove(player);
        "".length();
    }

    private String getMatchState(Arena arena, HConfiguration hConfiguration) {
        MatchEvent matchEvent = arena.getMatchEvent();
        if (ScoreboardManager.llllllIlI(matchEvent.getEventType().equals((Object)EventType.BORDER) ? 1 : 0) && ScoreboardManager.llllllIlI(matchEvent.executed() ? 1 : 0)) {
            int n = this.plugin.getSettings().getInt(lllIIII[lIlIIIlI[4]]) - (arena.getArenaTask().getGameTask() - arena.getMatchEvent().getInitialSeconds());
            if (ScoreboardManager.llllllllI(n, lIlIIIlI[1])) {
                return hConfiguration.getString(lllIIII[lIlIIIlI[5]]);
            }
            WorldBorder worldBorder = Bukkit.getWorld((String)arena.getName()).getWorldBorder();
            return hConfiguration.getString(lllIIII[lIlIIIlI[6]]).replace(lllIIII[lIlIIIlI[7]], this.plugin.getUtil().getFormatSeconds(n)).replace(lllIIII[lIlIIIlI[8]], String.valueOf((int)worldBorder.getSize()));
        }
        if (!ScoreboardManager.lIIIIIIIII(matchEvent.getSeconds(), lIlIIIlI[1]) || ScoreboardManager.llllllIlI(matchEvent.executed() ? 1 : 0)) {
            return hConfiguration.getString(lllIIII[lIlIIIlI[9]]);
        }
        return hConfiguration.getString(lllIIII[lIlIIIlI[10]]).replace(lllIIII[lIlIIIlI[11]], this.plugin.getUtil().getSeconds(matchEvent.getSeconds(), lIlIIIlI[0]));
    }

    public void setAnimatedTitle(boolean bl) {
        this.animatedTitle = bl;
    }

    public HashMap<Player, ScoreboardUtil> getScoreboards() {
        return this.scoreboards;
    }

    private static boolean llllllIll(int n) {
        return n == 0;
    }

    public void setTitle(String string) {
        this.title = string;
    }

    static {
        ScoreboardManager.lllllIlll();
        ScoreboardManager.lIllIllII();
    }

    private static boolean llllllllI(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIIIIIIlI(Object object) {
        return object == null;
    }

    public String getTitle() {
        return this.title;
    }

    private static boolean lIIIIIIIII(int n, int n2) {
        return n >= n2;
    }

    public boolean isAnimatedTitle() {
        return this.animatedTitle;
    }

    private void start() {
        this.plugin.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this.plugin, () -> {
            HashMap<Player, ScoreboardUtil> hashMap = new HashMap<Player, ScoreboardUtil>(this.scoreboards);
            hashMap.forEach((player, scoreboardUtil) -> {
                ArrayList<String> arrayList = new ArrayList<String>();
                HData hData = this.plugin.getGameManager().getData((Player)player);
                HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
                if (ScoreboardManager.lIIIIIIIlI(hData.getObject(DataType.ARENA))) {
                    Iterator<String> iterator = hConfiguration.getStringList(lllIIII[lIlIIIlI[14]]).iterator();
                    while (ScoreboardManager.llllllIlI(iterator.hasNext() ? 1 : 0)) {
                        String string = iterator.next();
                        arrayList.add(this.plugin.text((Player)player, string));
                        "".length();
                        "".length();
                        if (null == null) continue;
                        return;
                    }
                    "".length();
                    if (-" ".length() == (0x54 ^ 0x50)) {
                        return;
                    }
                } else {
                    Arena arena = (Arena)hData.getObject(DataType.ARENA);
                    if (!ScoreboardManager.llllllIll(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) || !ScoreboardManager.llllllIll(arena.isArenaState(ArenaState.FULL) ? 1 : 0) || ScoreboardManager.llllllIlI(arena.isArenaState(ArenaState.STARTING) ? 1 : 0)) {
                        Iterator<String> iterator = hConfiguration.getStringList(lllIIII[lIlIIIlI[15]]).iterator();
                        while (ScoreboardManager.llllllIlI(iterator.hasNext() ? 1 : 0)) {
                            String string = iterator.next();
                            if (ScoreboardManager.llllllIlI(string.contains(lllIIII[lIlIIIlI[16]]) ? 1 : 0)) {
                                if (ScoreboardManager.llllllIlI(arena.isPrivateRoom() ? 1 : 0)) {
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[17]]).replace(lllIIII[lIlIIIlI[18]], arena.getOwner().getName()).replace(lllIIII[lIlIIIlI[19]], this.getAnimation()).replace(lllIIII[lIlIIIlI[20]], String.valueOf(arena.getMinPlayers() - arena.getPlayers().size()))));
                                    "".length();
                                    "".length();
                                    if ((148 + 54 - 57 + 19 ^ 7 + 40 - -28 + 85) < 0) {
                                        return;
                                    }
                                }
                            } else if (ScoreboardManager.llllllIlI(string.contains(lllIIII[lIlIIIlI[21]]) ? 1 : 0)) {
                                if (ScoreboardManager.llllllllI(arena.getPlayers().size(), arena.getMinPlayers()) && ScoreboardManager.llllllIll(arena.isArenaState(ArenaState.STARTING) ? 1 : 0)) {
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[22]]).replace(lllIIII[lIlIIIlI[23]], this.getAnimation()).replace(lllIIII[lIlIIIlI[24]], String.valueOf(arena.getMinPlayers() - arena.getPlayers().size()))));
                                    "".length();
                                    "".length();
                                    if (((0x77 ^ 0x65) & ~(0x97 ^ 0x85)) <= -" ".length()) {
                                        return;
                                    }
                                } else if (ScoreboardManager.llllllIlI(arena.isLobby() ? 1 : 0) && ScoreboardManager.lIIIIIIIIl(arena.getWaitting())) {
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[25]]).replace(lllIIII[lIlIIIlI[26]], this.getAnimation()).replace(lllIIII[lIlIIIlI[27]], String.valueOf(arena.getMinPlayers() - arena.getPlayers().size()))));
                                    "".length();
                                    "".length();
                                    if (" ".length() == "   ".length()) {
                                        return;
                                    }
                                } else {
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[28]]).replace(lllIIII[lIlIIIlI[29]], this.getAnimation()).replace(lllIIII[lIlIIIlI[30]], String.valueOf(arena.getMinPlayers() - arena.getPlayers().size()))));
                                    "".length();
                                    "".length();
                                    if (" ".length() == ((0x4E ^ 0x58) & ~(0x5E ^ 0x48))) {
                                        return;
                                    }
                                }
                            } else {
                                arrayList.add(this.plugin.text((Player)player, string));
                                "".length();
                            }
                            "".length();
                            if ((0x62 ^ 0x6F ^ (0x9F ^ 0x97)) != 0) continue;
                            return;
                        }
                        "".length();
                        if (((0xD5 ^ 0x9C) & ~(0xB ^ 0x42)) > 0) {
                            return;
                        }
                    } else {
                        Iterator<String> iterator = hConfiguration.getStringList(lllIIII[lIlIIIlI[31]]).iterator();
                        while (ScoreboardManager.llllllIlI(iterator.hasNext() ? 1 : 0)) {
                            String string = iterator.next();
                            if (ScoreboardManager.llllllIlI(string.contains(lllIIII[lIlIIIlI[32]]) ? 1 : 0)) {
                                if (ScoreboardManager.llllllIlI(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[33]]).replace(lllIIII[lIlIIIlI[34]], this.getAnimation())));
                                    "".length();
                                    "".length();
                                    if ((5 ^ 0) <= 0) {
                                        return;
                                    }
                                } else if (ScoreboardManager.lIIIIIIIIl(arena.getMatchEvent())) {
                                    MatchEvent matchEvent = arena.getMatchEvent();
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[35]]).replace(lllIIII[lIlIIIlI[36]], this.getAnimation()).replace(lllIIII[lIlIIIlI[37]], hConfiguration.getString(String.valueOf(new StringBuilder().append(lllIIII[lIlIIIlI[38]]).append(matchEvent.getEventType().toString())))).replace(lllIIII[lIlIIIlI[39]], this.getMatchState(arena, hConfiguration))));
                                    "".length();
                                    "".length();
                                    if (" ".length() < -" ".length()) {
                                        return;
                                    }
                                }
                            } else if (ScoreboardManager.llllllIlI(string.contains(lllIIII[lIlIIIlI[40]]) ? 1 : 0)) {
                                if (ScoreboardManager.llllllIlI(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                    int n = lIlIIIlI[0];
                                    if (ScoreboardManager.lIIIIIIIIl(hData.getObject(DataType.TEAM))) {
                                        n = ((Team)hData.getObject(DataType.TEAM)).getTeamKills();
                                    }
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[41]]).replace(lllIIII[lIlIIIlI[42]], this.getAnimation()).replace(lllIIII[lIlIIIlI[43]], String.valueOf(n))));
                                    "".length();
                                    "".length();
                                    if (-" ".length() > 0) {
                                        return;
                                    }
                                }
                            } else if (ScoreboardManager.llllllIlI(string.contains(lllIIII[lIlIIIlI[44]]) ? 1 : 0)) {
                                if (ScoreboardManager.llllllIlI(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                    arrayList.add(this.plugin.text((Player)player, hConfiguration.getString(lllIIII[lIlIIIlI[45]]).replace(lllIIII[lIlIIIlI[46]], this.getAnimation()).replace(lllIIII[lIlIIIlI[47]], String.valueOf(arena.getAliveTeams().size()))));
                                    "".length();
                                    "".length();
                                    if (((5 + 62 - -33 + 85 ^ 19 + 92 - 81 + 117) & (111 + 129 - 184 + 101 ^ 104 + 111 - 151 + 119 ^ -" ".length())) >= " ".length()) {
                                        return;
                                    }
                                }
                            } else {
                                arrayList.add(this.plugin.text((Player)player, string));
                                "".length();
                            }
                            "".length();
                            if ("   ".length() > ((0xE9 ^ 0xB5) & ~(0x18 ^ 0x44))) continue;
                            return;
                        }
                    }
                }
                scoreboardUtil.setAll(arrayList);
            });
            this.updateTitle();
        }, 3L, 3L);
        "".length();
    }

    private static void lllllIlll() {
        lIlIIIlI = new int[49];
        ScoreboardManager.lIlIIIlI[0] = (0x8D ^ 0xA4) & ~(0x92 ^ 0xBB);
        ScoreboardManager.lIlIIIlI[1] = " ".length();
        ScoreboardManager.lIlIIIlI[2] = "  ".length();
        ScoreboardManager.lIlIIIlI[3] = "   ".length();
        ScoreboardManager.lIlIIIlI[4] = 75 + 174 - 107 + 48 ^ 112 + 68 - 10 + 16;
        ScoreboardManager.lIlIIIlI[5] = 0xBF ^ 0xBA;
        ScoreboardManager.lIlIIIlI[6] = 0x8D ^ 0x8B;
        ScoreboardManager.lIlIIIlI[7] = 138 + 101 - 221 + 174 ^ 175 + 135 - 285 + 174;
        ScoreboardManager.lIlIIIlI[8] = 7 ^ 0xF;
        ScoreboardManager.lIlIIIlI[9] = 0x31 ^ 0x70 ^ (0x3C ^ 0x74);
        ScoreboardManager.lIlIIIlI[10] = 0x62 ^ 0x68;
        ScoreboardManager.lIlIIIlI[11] = 0x1C ^ 0x5C ^ (0x6F ^ 0x24);
        ScoreboardManager.lIlIIIlI[12] = 0x8C ^ 0x80;
        ScoreboardManager.lIlIIIlI[13] = 0xCE ^ 0xC3;
        ScoreboardManager.lIlIIIlI[14] = 50 + 77 - 86 + 107 ^ 34 + 37 - -37 + 46;
        ScoreboardManager.lIlIIIlI[15] = 0xC5 ^ 0xBF ^ (0x65 ^ 0x10);
        ScoreboardManager.lIlIIIlI[16] = 0xF0 ^ 0xAF ^ (0x13 ^ 0x5C);
        ScoreboardManager.lIlIIIlI[17] = 0x8F ^ 0x9E;
        ScoreboardManager.lIlIIIlI[18] = 71 + 24 - 15 + 78 ^ 104 + 81 - 155 + 110;
        ScoreboardManager.lIlIIIlI[19] = 0xEA ^ 0xBA ^ (0x5C ^ 0x1F);
        ScoreboardManager.lIlIIIlI[20] = 0x7B ^ 0x36 ^ (0x98 ^ 0xC1);
        ScoreboardManager.lIlIIIlI[21] = 0xCF ^ 0xB5 ^ (0x21 ^ 0x4E);
        ScoreboardManager.lIlIIIlI[22] = 0x69 ^ 0x7F;
        ScoreboardManager.lIlIIIlI[23] = 0xCA ^ 0xA7 ^ (0xC5 ^ 0xBF);
        ScoreboardManager.lIlIIIlI[24] = 0x1D ^ 5;
        ScoreboardManager.lIlIIIlI[25] = 0x22 ^ 6 ^ (0x24 ^ 0x19);
        ScoreboardManager.lIlIIIlI[26] = 0xD6 ^ 0xC5 ^ (0xCA ^ 0xC3);
        ScoreboardManager.lIlIIIlI[27] = 0x84 ^ 0x9F;
        ScoreboardManager.lIlIIIlI[28] = 0xAA ^ 0xC5 ^ (0xE4 ^ 0x97);
        ScoreboardManager.lIlIIIlI[29] = 0x6A ^ 0x2E ^ (0xF2 ^ 0xAB);
        ScoreboardManager.lIlIIIlI[30] = 0x38 ^ 0x18 ^ (0x73 ^ 0x4D);
        ScoreboardManager.lIlIIIlI[31] = 0x76 ^ 0x4D ^ (0x86 ^ 0xA2);
        ScoreboardManager.lIlIIIlI[32] = 84 + 52 - 45 + 56 ^ 126 + 13 - -11 + 29;
        ScoreboardManager.lIlIIIlI[33] = 0xD ^ 0x12 ^ (5 ^ 0x3B);
        ScoreboardManager.lIlIIIlI[34] = 0x9B ^ 0xB9;
        ScoreboardManager.lIlIIIlI[35] = 0xB5 ^ 0x8C ^ (0xB8 ^ 0xA2);
        ScoreboardManager.lIlIIIlI[36] = 6 + 10 - -103 + 35 ^ 106 + 123 - 111 + 72;
        ScoreboardManager.lIlIIIlI[37] = 0x45 ^ 0x60;
        ScoreboardManager.lIlIIIlI[38] = 110 + 97 - 120 + 47 ^ 52 + 79 - 76 + 105;
        ScoreboardManager.lIlIIIlI[39] = 0x94 ^ 0xA3 ^ (0x97 ^ 0x87);
        ScoreboardManager.lIlIIIlI[40] = 0x9C ^ 0xC3 ^ (0x59 ^ 0x2E);
        ScoreboardManager.lIlIIIlI[41] = 0x6F ^ 0x46;
        ScoreboardManager.lIlIIIlI[42] = 36 + 170 - 80 + 51 ^ 70 + 39 - -1 + 45;
        ScoreboardManager.lIlIIIlI[43] = 0x28 ^ 3;
        ScoreboardManager.lIlIIIlI[44] = 0x85 ^ 0xA9;
        ScoreboardManager.lIlIIIlI[45] = 0x8E ^ 0xA3;
        ScoreboardManager.lIlIIIlI[46] = "  ".length() ^ (0xA0 ^ 0x8C);
        ScoreboardManager.lIlIIIlI[47] = 226 + 126 - 142 + 24 ^ 26 + 90 - 1 + 82;
        ScoreboardManager.lIlIIIlI[48] = 0x35 ^ 0xA ^ (0x8B ^ 0x84);
    }

    private void updateTitle() {
        if (ScoreboardManager.llllllIlI(this.animatedTitle ? 1 : 0)) {
            new HashMap<Player, ScoreboardUtil>(this.scoreboards).forEach((player, scoreboardUtil) -> scoreboardUtil.setTitle(this.plugin.text((Player)player, this.titleFrames.get(this.currentFrame))));
            if (ScoreboardManager.lllllllIl(this.currentFrame, this.titleFrames.size() - lIlIIIlI[1])) {
                this.currentFrame = lIlIIIlI[0];
                "".length();
                if (((0x42 ^ 0x62 ^ (0xD7 ^ 0xB5)) & (0 ^ 0x5A ^ (0x32 ^ 0x2A) ^ -" ".length())) != 0) {
                    return;
                }
            } else {
                this.currentFrame += lIlIIIlI[1];
            }
        }
    }

    private static String lIlIIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public String getAnimation() {
        return this.animation;
    }

    private static String lIIlllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIIIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llllllIlI(int n) {
        return n != 0;
    }

    @EventHandler
    public void onKick(PlayerKickEvent playerKickEvent) {
        Player player = playerKickEvent.getPlayer();
        this.scoreboards.remove(player);
        "".length();
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        Player player = playerJoinEvent.getPlayer();
        ScoreboardUtil scoreboardUtil = new ScoreboardUtil(player, lllIIII[lIlIIIlI[12]]);
        if (ScoreboardManager.llllllIll(this.animatedTitle ? 1 : 0)) {
            if (ScoreboardManager.lIIIIIIIIl(this.title)) {
                scoreboardUtil.setTitle(this.plugin.text(player, this.title));
                "".length();
                if ("   ".length() < 0) {
                    return;
                }
            } else {
                scoreboardUtil.setTitle(this.plugin.text(player, this.plugin.getMessages(this.plugin.getGameManager().getData(player).getString(DataType.LANG)).getString(lllIIII[lIlIIIlI[13]])));
            }
        }
        this.scoreboards.put(player, scoreboardUtil);
        "".length();
    }

    private static boolean lIIIIIIIIl(Object object) {
        return object != null;
    }

    private void startAnimation() {
        new BukkitRunnable(){
            private static final /* synthetic */ String[] lIIlllIII;
            private static final /* synthetic */ int[] lIlIIlIIl;

            private static void llIlllIIll() {
                lIIlllIII = new String[lIlIIlIIl[3]];
                1.lIIlllIII[1.lIlIIlIIl[1]] = 1.llIllIllll("vpUw04trgh0=", "mLTli");
                1.lIIlllIII[1.lIlIIlIIl[2]] = 1.llIlllIIlI("ew==", "UYlEz");
            }

            private static boolean lllIllIIll(int n, int n2) {
                return n < n2;
            }

            private static void lllIlIlllI() {
                lIlIIlIIl = new int[4];
                1.lIlIIlIIl[0] = "   ".length();
                1.lIlIIlIIl[1] = (0xB1 ^ 0xA3) & ~(0x9E ^ 0x8C);
                1.lIlIIlIIl[2] = " ".length();
                1.lIlIIlIIl[3] = "  ".length();
            }

            static {
                1.lllIlIlllI();
                1.llIlllIIll();
            }

            private static String llIlllIIlI(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIlIIlIIl[1];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIlIIlIIl[1];
                while (1.lllIllIIll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((0x89 ^ 0x8D) >= " ".length()) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            public void run() {
                if (1.lllIllIIIl(ScoreboardManager.this.animation.length(), lIlIIlIIl[0])) {
                    ScoreboardManager.this.animation = 1.lIIlllIII[1.lIlIIlIIl[1]];
                    "".length();
                }
                ScoreboardManager.this.animation = String.valueOf(new StringBuilder().append(ScoreboardManager.this.animation).append(1.lIIlllIII[1.lIlIIlIIl[2]]));
                "".length();
            }

            private static boolean lllIllIIIl(int n, int n2) {
                return n >= n2;
            }

            private static String llIllIllll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIlIIlIIl[3], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }
        }.runTaskTimer((Plugin)this.plugin, 10L, 10L);
        "".length();
    }

    public ScoreboardManager(HSkyWars hSkyWars) {
        this.animation = lllIIII[lIlIIIlI[0]];
        this.currentFrame = lIlIIIlI[0];
        this.plugin = hSkyWars;
        this.scoreboards = new HashMap();
        this.titleFrames = new ArrayList<String>();
        this.animatedTitle = this.plugin.getSettings().getBoolean(lllIIII[lIlIIIlI[1]]);
        if (ScoreboardManager.llllllIlI(this.animatedTitle ? 1 : 0) && ScoreboardManager.llllllIll(this.plugin.getSettings().getStringList(lllIIII[lIlIIIlI[2]]).isEmpty() ? 1 : 0)) {
            this.titleFrames.addAll(this.plugin.getSettings().getStringList(lllIIII[lIlIIIlI[3]]));
            "".length();
        }
        this.startAnimation();
        this.start();
    }

    private static void lIllIllII() {
        lllIIII = new String[lIlIIIlI[48]];
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[0]] = ScoreboardManager.lIIlllllI("lscyJbFz/b0=", "DyqdW");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[1]] = ScoreboardManager.lIIlllllI("bfeWtizAByx7+a3Px3LzudFzjVUcs8juD3lTlwSqTFFl2bJt1KOE4A==", "AZXTa");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[2]] = ScoreboardManager.lIlIIIIIl("Nw4BIQYmAg8hBxseCycXLQMJIE0wBBo/BgIfDz4GNw==", "DmnSc");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[3]] = ScoreboardManager.lIlIIIIIl("GjAKJRQLPAQlFTYgACMFAD0CJF8dOhE7FC8hBDoUGg==", "iSeWq");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[4]] = ScoreboardManager.lIlIIIlII("hhxvY9PBT5BADtnxY0OSElVCIzEcxK9Q6oVNe3z3FsfX1QWJIC5cyczV+UT8nT8MFMtkHQTxMek=", "auCdJ");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[5]] = ScoreboardManager.lIlIIIIIl("KzcjMBE6Oy0wEHYxOicaLAs/NhUsMRMhASomKSwA", "XTLBt");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[6]] = ScoreboardManager.lIlIIIlII("zTJaVCi97mkpZCPvzfqg6G93fCyK/0iT66XpA+fmnNo=", "HQEEk");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[7]] = ScoreboardManager.lIIlllllI("FdKsc/PMp7FNHvKPGn0g7A==", "Xaahi");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[8]] = ScoreboardManager.lIIlllllI("eAAy7hMN2Rs+yFoYNYEI+A==", "slzrt");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[9]] = ScoreboardManager.lIlIIIlII("Uy8heM8fPg9rNFhKbHtf3PNEsDWob3OL4oljtY1dsy8=", "nVani");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[10]] = ScoreboardManager.lIIlllllI("blcv9nle9fKllmZvrApiWVuBfYoIyxRLNbnD54V3K/Q=", "qlrvE");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[11]] = ScoreboardManager.lIlIIIIIl("byQ3Fic9MyFL", "SWRuH");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[12]] = ScoreboardManager.lIlIIIIIl("", "hRUSU");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[13]] = ScoreboardManager.lIlIIIIIl("NyUjNwQmKS03BWoyJTENIQ==", "DFLEa");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[14]] = ScoreboardManager.lIIlllllI("HQEMfd7r2FDLrc6kDDhPX1ZVXk6ginWJ", "Mgdgi");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[15]] = ScoreboardManager.lIIlllllI("luFd6joRfVJyMRqbk+FtBqyJPqFIkPdgQ8HfMuRV3Xg=", "JIgHE");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[16]] = ScoreboardManager.lIlIIIlII("SBLu0NCnBKaj7NoPMiYNNg==", "qPOCk");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[17]] = ScoreboardManager.lIlIIIlII("Lblf6PaN6N4gZI1g0H4/Rw==", "kgscj");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[18]] = ScoreboardManager.lIlIIIlII("5WcOwceeUmQ=", "dsNkm");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[19]] = ScoreboardManager.lIIlllllI("W3DAIlooq5U=", "KRoQk");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[20]] = ScoreboardManager.lIIlllllI("An0FdqJo/l9itEkawV6SF6eyYRdedFBp", "TewxR");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[21]] = ScoreboardManager.lIlIIIIIl("WgUPMx4SGwA9NRUGDy4fFUw=", "frnZj");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[22]] = ScoreboardManager.lIIlllllI("6oh1/oJR9OnNJquzwU11Ldflr5ZTbd41LKFs9Iz2VnU=", "tqwcR");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[23]] = ScoreboardManager.lIlIIIIIl("XkRNYl8=", "bjcLa");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[24]] = ScoreboardManager.lIlIIIIIl("Si4QIg0fNxYUCRo4CC4LBWc=", "vYqKy");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[25]] = ScoreboardManager.lIlIIIlII("lljiHH2Sajt++f0GiggU6jdkmyQmEL/qRy0e2VAvupk=", "ZIyNP");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[26]] = ScoreboardManager.lIlIIIlII("d93TCMwexPA=", "Pixjh");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[27]] = ScoreboardManager.lIlIIIIIl("bzwxDiU6JTc4IT8qKQIjIHU=", "SKPgQ");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[28]] = ScoreboardManager.lIlIIIIIl("JgcoCwg3CyYLCXsXMxgfIQ0pHjI8Cg==", "UdGym");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[29]] = ScoreboardManager.lIlIIIIIl("cU9aVlM=", "Matxm");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[30]] = ScoreboardManager.lIlIIIIIl("cTQKHBUkLQwqESEiEhATPn0=", "MCkua");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[31]] = ScoreboardManager.lIlIIIlII("w/4Av/dINtuIYabrgV+uJ/xRJw+O3fQI", "quSVY");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[32]] = ScoreboardManager.lIlIIIIIl("ezUvIxYiOC4OAyY7Pw4BMTM0JVo=", "GVZQd");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[33]] = ScoreboardManager.lIlIIIlII("7dHCsTaFRfbNuW8h/ZdrRP2kyOcWrdWPR39p9D88p3o=", "tkyNR");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[34]] = ScoreboardManager.lIlIIIIIl("bEV6fWc=", "PkTSY");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[35]] = ScoreboardManager.lIIlllllI("WBAJPTA4I0QnSSsx2MuUT5mH1tJU1+xS", "NAckD");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[36]] = ScoreboardManager.lIIlllllI("w8GyroQa8Sk=", "scZIq");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[37]] = ScoreboardManager.lIIlllllI("cHk5tQZQuZfTIOdNXhQKYw==", "sQigH");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[38]] = ScoreboardManager.lIlIIIlII("+LQIjDUmm9NYp1dM4t7vqXna09q47t3l", "kgbPn");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[39]] = ScoreboardManager.lIIlllllI("bOE8lk3LRB65x560NRvb7g==", "ncdIW");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[40]] = ScoreboardManager.lIIlllllI("WBm+X8pbS07zQ+RUcjHcRg==", "SOtvC");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[41]] = ScoreboardManager.lIlIIIlII("b/kSvca11ZcYWDlLVILKfu61F42TILwd", "dCzsg");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[42]] = ScoreboardManager.lIlIIIlII("Zn0zCBw10Ww=", "PpfKa");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[43]] = ScoreboardManager.lIlIIIlII("n+8TO+Sq6FcUq+HRTEyz7w==", "otkVi");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[44]] = ScoreboardManager.lIIlllllI("Fajf3MuBO5nzc9Tzz17oZw==", "ZRegz");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[45]] = ScoreboardManager.lIlIIIIIl("HjY4JA0POjYkDEMhMjcFHgo7Mw4Z", "mUWVh");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[46]] = ScoreboardManager.lIlIIIlII("AwlP22l7ujw=", "HBIgm");
        ScoreboardManager.lllIIII[ScoreboardManager.lIlIIIlI[47]] = ScoreboardManager.lIlIIIIIl("ZSIVFR0qCRwRFi1o", "YVptp");
    }

    private static boolean lllllllIl(int n, int n2) {
        return n == n2;
    }
}

