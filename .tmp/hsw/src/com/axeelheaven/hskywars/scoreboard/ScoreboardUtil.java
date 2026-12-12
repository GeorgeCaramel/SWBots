/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 *  org.bukkit.scoreboard.Objective
 *  org.bukkit.scoreboard.Scoreboard
 */
package com.axeelheaven.hskywars.scoreboard;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardUtil {
    private /* synthetic */ String name;
    private static final /* synthetic */ String[] llIlllllI;
    private /* synthetic */ Objective objective;
    private final /* synthetic */ Player player;
    private /* synthetic */ Map<Integer, String> lines;
    private /* synthetic */ Objective buffer;
    private /* synthetic */ Scoreboard scoreboard;
    private static final /* synthetic */ int[] lllIIllIl;
    private /* synthetic */ boolean deleted;

    private static String lIlIlIlIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public ScoreboardUtil(Player player, Scoreboard scoreboard, String string) {
        String string2;
        Object object;
        this.lines = new HashMap<Integer, String>();
        this.deleted = lllIIllIl[0];
        this.player = player;
        this.scoreboard = scoreboard;
        if (ScoreboardUtil.lIllIIIllIl(this.scoreboard)) {
            object = player.getScoreboard();
            if (!ScoreboardUtil.lIllIIIlllI(object) || ScoreboardUtil.lIllIIIllll(object, Bukkit.getScoreboardManager().getMainScoreboard())) {
                object = Bukkit.getScoreboardManager().getNewScoreboard();
            }
            this.scoreboard = object;
        }
        this.name = string;
        if (ScoreboardUtil.lIllIIlIIII(player.getName().length(), lllIIllIl[1])) {
            string2 = player.getName();
            "".length();
            if (((0x7E ^ 0x3D) & ~(0x51 ^ 0x12)) > 0) {
                throw null;
            }
        } else {
            string2 = player.getName().substring(lllIIllIl[0], lllIIllIl[1]);
        }
        object = string2;
        this.objective = this.scoreboard.getObjective(String.valueOf(new StringBuilder().append(llIlllllI[lllIIllIl[0]]).append((String)object)));
        this.buffer = this.scoreboard.getObjective(String.valueOf(new StringBuilder().append(llIlllllI[lllIIllIl[2]]).append((String)object)));
        if (ScoreboardUtil.lIllIIIllIl(this.objective)) {
            this.objective = this.scoreboard.registerNewObjective(String.valueOf(new StringBuilder().append(llIlllllI[lllIIllIl[3]]).append((String)object)), llIlllllI[lllIIllIl[4]]);
        }
        if (ScoreboardUtil.lIllIIIllIl(this.buffer)) {
            this.buffer = this.scoreboard.registerNewObjective(String.valueOf(new StringBuilder().append(llIlllllI[lllIIllIl[5]]).append((String)object)), llIlllllI[lllIIllIl[6]]);
        }
        this.objective.setDisplayName(string);
        this.sendObjective(this.objective, ObjectiveMode.CREATE);
        this.sendObjectiveDisplay(this.objective);
        this.buffer.setDisplayName(string);
        this.sendObjective(this.buffer, ObjectiveMode.CREATE);
        this.player.setScoreboard(this.scoreboard);
    }

    public void delete() {
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            return;
        }
        this.sendObjective(this.objective, ObjectiveMode.REMOVE);
        this.sendObjective(this.buffer, ObjectiveMode.REMOVE);
        this.objective.unregister();
        this.objective = null;
        this.buffer.unregister();
        this.buffer = null;
        this.lines = null;
        this.deleted = lllIIllIl[2];
    }

    public String getName() {
        return this.name;
    }

    public Map<Integer, String> getLines() {
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            throw new IllegalStateException(llIlllllI[lllIIllIl[22]]);
        }
        return new HashMap<Integer, String>(this.lines);
    }

    private static boolean lIllIIlIllI(int n) {
        return n > 0;
    }

    private static boolean lIllIIlIlII(int n, int n2) {
        return n > n2;
    }

    static {
        ScoreboardUtil.lIllIIIllII();
        ScoreboardUtil.lIlIlIlIlIl();
    }

    private static void lIllIIIllII() {
        lllIIllIl = new int[25];
        ScoreboardUtil.lllIIllIl[0] = (0x22 ^ 0x78) & ~(0x31 ^ 0x6B);
        ScoreboardUtil.lllIIllIl[1] = 0x6C ^ 0x62;
        ScoreboardUtil.lllIIllIl[2] = " ".length();
        ScoreboardUtil.lllIIllIl[3] = "  ".length();
        ScoreboardUtil.lllIIllIl[4] = "   ".length();
        ScoreboardUtil.lllIIllIl[5] = 0x5B ^ 0x60 ^ (0x39 ^ 6);
        ScoreboardUtil.lllIIllIl[6] = 0xC2 ^ 0xC7;
        ScoreboardUtil.lllIIllIl[7] = 104 + 132 - 111 + 26 ^ 99 + 13 - 83 + 116;
        ScoreboardUtil.lllIIllIl[8] = 0x4F ^ 0x48;
        ScoreboardUtil.lllIIllIl[9] = 0x5D ^ 0x55;
        ScoreboardUtil.lllIIllIl[10] = 0x9C ^ 0xA7 ^ (0x94 ^ 0xA6);
        ScoreboardUtil.lllIIllIl[11] = 0x43 ^ 0x62 ^ (0 ^ 0x2E);
        ScoreboardUtil.lllIIllIl[12] = 0x54 ^ 0x40 ^ (0x4E ^ 0x72);
        ScoreboardUtil.lllIIllIl[13] = 0x8F ^ 0x85;
        ScoreboardUtil.lllIIllIl[14] = 0xB1 ^ 0xBA;
        ScoreboardUtil.lllIIllIl[15] = -" ".length();
        ScoreboardUtil.lllIIllIl[16] = 0x5E ^ 0x52;
        ScoreboardUtil.lllIIllIl[17] = 5 ^ 0x25 ^ (0x5C ^ 0x71);
        ScoreboardUtil.lllIIllIl[18] = 0xA ^ 0x15 ^ (0x53 ^ 0x5C);
        ScoreboardUtil.lllIIllIl[19] = 31 + 40 - -63 + 10 ^ 58 + 98 - 119 + 92;
        ScoreboardUtil.lllIIllIl[20] = 0xA8 ^ 0xBA;
        ScoreboardUtil.lllIIllIl[21] = 0xD7 ^ 0x80 ^ (0xE7 ^ 0xA3);
        ScoreboardUtil.lllIIllIl[22] = 0x60 ^ 0x67 ^ (0x34 ^ 0x27);
        ScoreboardUtil.lllIIllIl[23] = (0xBC ^ 0x82) & ~(0x8D ^ 0xB3) ^ (0x8D ^ 0x98);
        ScoreboardUtil.lllIIllIl[24] = 0x89 ^ 0xBD ^ (0xB6 ^ 0x94);
    }

    private static boolean lIllIIIllll(Object object, Object object2) {
        return object == object2;
    }

    public void clear() {
        new HashSet<Integer>(this.lines.keySet()).forEach(this::remove);
        this.lines.clear();
    }

    private void sendObjective(Objective objective, ObjectiveMode objectiveMode) {
        try {
            Object object = NMS.getHandle(objective);
            Object[] objectArray = new Object[lllIIllIl[3]];
            objectArray[ScoreboardUtil.lllIIllIl[0]] = object;
            objectArray[ScoreboardUtil.lllIIllIl[2]] = objectiveMode.ordinal();
            Object obj = NMS.PACKET_OBJ.newInstance(objectArray);
            Player[] playerArray = new Player[lllIIllIl[2]];
            playerArray[ScoreboardUtil.lllIIllIl[0]] = this.player;
            NMS.sendPacket(obj, playerArray);
            "".length();
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            Bukkit.getServer().getLogger().log(Level.SEVERE, llIlllllI[lllIIllIl[13]], reflectiveOperationException);
        }
        if (((0x10 ^ 0x48 ^ (0xEA ^ 0xA0)) & (0x43 ^ 0x14 ^ (1 ^ 0x44) ^ -" ".length())) != 0) {
            return;
        }
    }

    private static boolean lIllIIllIIl(int n) {
        return n == 0;
    }

    private static boolean lIllIIIllIl(Object object) {
        return object == null;
    }

    public ScoreboardUtil(Player player, String string) {
        this(player, null, string);
    }

    private static void lIlIlIlIlIl() {
        llIlllllI = new String[lllIIllIl[24]];
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[0]] = ScoreboardUtil.lIlIlIlIIII("sqbjy/yGnxc=", "MIMyh");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[2]] = ScoreboardUtil.lIlIlIlIIIl("Dgg=", "lnjyo");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[3]] = ScoreboardUtil.lIlIlIlIIlI("aIs/W/v2xMk=", "uDIik");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[4]] = ScoreboardUtil.lIlIlIlIIIl("Hh4AKzQ=", "zkmFM");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[5]] = ScoreboardUtil.lIlIlIlIIlI("Y5oN4t2BWsU=", "aKkSO");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[6]] = ScoreboardUtil.lIlIlIlIIII("lsxc9ja5XA4=", "vewmW");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[7]] = ScoreboardUtil.lIlIlIlIIlI("m5yBEPY721mwW2iQrJ9IW+Vut0oPG/vggvwZ86qXD3I=", "ieZPo");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[8]] = ScoreboardUtil.lIlIlIlIIIl("HiEyRCAmKC4BAggmNhYUaiAkRBQvJTIQFS5o", "JIWdp");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[9]] = ScoreboardUtil.lIlIlIlIIII("EZzH8NbsB70=", "vycpE");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[10]] = ScoreboardUtil.lIlIlIlIIlI("xGbaa7l+s3M0fUoIbpP3/1SrA6afaILb3HlXUIZr5/4=", "HkxpK");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[13]] = ScoreboardUtil.lIlIlIlIIlI("upcxxQu0ztYAVhaoEE+tV4z31HSJB11NfKTjxjmhgirbyRwcXg56X2QBffqKKeRJzuenhT9AA8GoKP4jEQuPPEdO/4+AN3s7Si/IoKVcZcz0cmvxa4VsyA==", "eHtXu");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[14]] = ScoreboardUtil.lIlIlIlIIlI("vFd3neJeZ/KDXug/uvDf+zJwJDm3yVvmFSqW66KZH8M7K5vbOwRzAn8GTa2gPveQr8TitJBJCq8FOBf6/O8oq6gVGT6R0F08WowhmL3xRMCt3pvDiQjc9A==", "CeYzd");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[16]] = ScoreboardUtil.lIlIlIlIIlI("exhlloNOSqo=", "AOMgn");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[17]] = ScoreboardUtil.lIlIlIlIIII("4vXHtEOkFx0=", "TVkjy");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[1]] = ScoreboardUtil.lIlIlIlIIIl("VHhD", "eVzyo");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[11]] = ScoreboardUtil.lIlIlIlIIlI("qyajtO67EoA=", "vIKJR");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[18]] = ScoreboardUtil.lIlIlIlIIIl("eEJ2eQ==", "IlGHV");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[19]] = ScoreboardUtil.lIlIlIlIIlI("5hYMKcdcZOg=", "eRZQu");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[20]] = ScoreboardUtil.lIlIlIlIIIl("LQIqGQFIBzAfHw1QOwQWCQQxGBRIETYSUxsVNhIaBhd4BBYFHy4TUxgROx0WHF54XiYGAy0GAwcCLBMXSD0xGBYLAjkQB0gGPQQAAR82SVo=", "hpXvs");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[21]] = ScoreboardUtil.lIlIlIlIIII("kgPav7HryT0KUBpC2EoPxUWcXTm4DoMTIs6PtWRLDqw=", "esZzQ");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[22]] = ScoreboardUtil.lIlIlIlIIlI("8EjsCCQP9t2Wp+IU//3qG6GVGwB5J3kC+a7zHy81nSM=", "DhhgQ");
        ScoreboardUtil.llIlllllI[ScoreboardUtil.lllIIllIl[23]] = ScoreboardUtil.lIlIlIlIIIl("MBkDYjEIEB8nEyYeBzAFRBgVYgUBHQM2BABQ", "dqfBa");
    }

    public void remove(Integer n) {
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            throw new IllegalStateException(llIlllllI[lllIIllIl[21]]);
        }
        String string = this.lines.get(n);
        if (ScoreboardUtil.lIllIIIllIl(string)) {
            return;
        }
        this.scoreboard.resetScores(string);
        this.lines.remove(n);
        "".length();
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setAll(List<String> list) {
        Object object;
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            throw new IllegalStateException(llIlllllI[lllIIllIl[10]]);
        }
        while (ScoreboardUtil.lIllIIlIlII(list.size(), lllIIllIl[11])) {
            list.remove(list.size() - lllIIllIl[2]);
            "".length();
            "".length();
            if (-"   ".length() < 0) continue;
            return;
        }
        int n = lllIIllIl[0];
        while (ScoreboardUtil.lIllIIlIlIl(n, list.size())) {
            object = list.get(n);
            if (ScoreboardUtil.lIllIIlIIll(this.lines.containsValue(object) ? 1 : 0)) {
                object = String.valueOf(new StringBuilder().append((String)object).append(ChatColor.values()[n].toString()));
            }
            if (ScoreboardUtil.lIllIIlIlII(((String)object).length(), lllIIllIl[12])) {
                object = ((String)object).substring(lllIIllIl[0], lllIIllIl[12]);
            }
            this.set((String)object, list.size() - n);
            ++n;
            "".length();
            if (((139 + 92 - 142 + 108 ^ 136 + 106 - 152 + 51) & (64 + 104 - 21 + 80 ^ 77 + 142 - 176 + 128 ^ -" ".length())) == 0) continue;
            return;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>(this.lines.keySet());
        object = hashSet.iterator();
        while (ScoreboardUtil.lIllIIlIIll(object.hasNext() ? 1 : 0)) {
            int n2 = (Integer)object.next();
            if (!ScoreboardUtil.lIllIIlIllI(n2) || ScoreboardUtil.lIllIIlIlII(n2, list.size())) {
                this.remove(n2);
            }
            "".length();
            if ("   ".length() >= -" ".length()) continue;
            return;
        }
    }

    public Scoreboard getScoreboard() {
        return this.scoreboard;
    }

    public void set(String string, Integer n) {
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            throw new IllegalStateException(llIlllllI[lllIIllIl[8]]);
        }
        String string2 = this.lines.get(n);
        if (ScoreboardUtil.lIllIIlIIll(string.equals(string2) ? 1 : 0)) {
            return;
        }
        this.lines.entrySet().removeIf(entry -> ((String)entry.getValue()).equals(string));
        "".length();
        if (ScoreboardUtil.lIllIIIlllI(string2)) {
            if (ScoreboardUtil.lIllIIlIIll(NMS.getVersion().getMajor().equals(llIlllllI[lllIIllIl[9]]) ? 1 : 0)) {
                this.sendScore(this.objective, string2, n, lllIIllIl[2]);
                this.sendScore(this.objective, string, n, lllIIllIl[0]);
                "".length();
                if ((0x89 ^ 0x8D) < -" ".length()) {
                    return;
                }
            } else {
                this.sendScore(this.buffer, string2, n, lllIIllIl[2]);
                this.sendScore(this.buffer, string, n, lllIIllIl[0]);
                this.swapBuffers();
                this.sendScore(this.buffer, string2, n, lllIIllIl[2]);
                this.sendScore(this.buffer, string, n, lllIIllIl[0]);
                "".length();
                if (null != null) {
                    return;
                }
            }
        } else {
            this.sendScore(this.objective, string, n, lllIIllIl[0]);
            this.sendScore(this.buffer, string, n, lllIIllIl[0]);
        }
        this.lines.put(n, string);
        "".length();
    }

    private void sendScore(Objective objective, String string, int n, boolean bl) {
        try {
            Object object = NMS.getHandle(this.scoreboard);
            Object object2 = NMS.getHandle(objective);
            Object[] objectArray = new Object[lllIIllIl[4]];
            objectArray[ScoreboardUtil.lllIIllIl[0]] = object;
            objectArray[ScoreboardUtil.lllIIllIl[2]] = object2;
            objectArray[ScoreboardUtil.lllIIllIl[3]] = string;
            Object obj = NMS.SB_SCORE.newInstance(objectArray);
            Object[] objectArray2 = new Object[lllIIllIl[2]];
            objectArray2[ScoreboardUtil.lllIIllIl[0]] = n;
            NMS.SB_SCORE_SET.invoke(obj, objectArray2);
            "".length();
            Map map = (Map)NMS.PLAYER_SCORES.get(object);
            if (ScoreboardUtil.lIllIIlIIll(bl ? 1 : 0)) {
                if (ScoreboardUtil.lIllIIlIIll(map.containsKey(string) ? 1 : 0)) {
                    ((Map)map.get(string)).remove(object2);
                    "".length();
                    "".length();
                    if (((0x50 ^ 0x27 ^ (0xE7 ^ 0xAE)) & (0x24 ^ 0x6C ^ (0xCC ^ 0xBA) ^ -" ".length())) == "  ".length()) {
                        return;
                    }
                }
            } else {
                if (ScoreboardUtil.lIllIIllIIl(map.containsKey(string) ? 1 : 0)) {
                    map.put(string, new HashMap());
                    "".length();
                }
                ((Map)map.get(string)).put(object2, obj);
                "".length();
            }
            String string2 = NMS.getVersion().getMajor();
            int n2 = lllIIllIl[15];
            switch (string2.hashCode()) {
                case 48570: {
                    if (!ScoreboardUtil.lIllIIlIIll(string2.equals(llIlllllI[lllIIllIl[16]]) ? 1 : 0)) break;
                    n2 = lllIIllIl[0];
                    "".length();
                    if (" ".length() >= ((48 + 10 - 45 + 141 ^ 10 + 126 - 44 + 49) & (0xB3 ^ 0x9D ^ (0xAE ^ 0x97) ^ -" ".length()))) break;
                    return;
                }
                case 48571: {
                    if (!ScoreboardUtil.lIllIIlIIll(string2.equals(llIlllllI[lllIIllIl[17]]) ? 1 : 0)) break;
                    n2 = lllIIllIl[2];
                    "".length();
                    if ("  ".length() > " ".length()) break;
                    return;
                }
                case 48572: {
                    if (!ScoreboardUtil.lIllIIlIIll(string2.equals(llIlllllI[lllIIllIl[1]]) ? 1 : 0)) break;
                    n2 = lllIIllIl[3];
                    "".length();
                    if (-"   ".length() < 0) break;
                    return;
                }
                case 1505532: {
                    if (!ScoreboardUtil.lIllIIlIIll(string2.equals(llIlllllI[lllIIllIl[11]]) ? 1 : 0)) break;
                    n2 = lllIIllIl[4];
                    "".length();
                    if (((0x26 ^ 0x2E) & ~(0xC ^ 4)) < (0x9D ^ 0x99)) break;
                    return;
                }
                case 1505533: {
                    if (!ScoreboardUtil.lIllIIlIIll(string2.equals(llIlllllI[lllIIllIl[18]]) ? 1 : 0)) break;
                    n2 = lllIIllIl[5];
                    "".length();
                    if (-" ".length() < "  ".length()) break;
                    return;
                }
                case 1505534: {
                    if (!ScoreboardUtil.lIllIIlIIll(string2.equals(llIlllllI[lllIIllIl[19]]) ? 1 : 0)) break;
                    n2 = lllIIllIl[6];
                }
            }
            switch (n2) {
                case 0: {
                    int n3;
                    Object[] objectArray3 = new Object[lllIIllIl[3]];
                    objectArray3[ScoreboardUtil.lllIIllIl[0]] = obj;
                    int n4 = lllIIllIl[2];
                    if (ScoreboardUtil.lIllIIlIIll(bl ? 1 : 0)) {
                        n3 = lllIIllIl[2];
                        "".length();
                        if (-" ".length() >= (0xC ^ 8)) {
                            return;
                        }
                    } else {
                        n3 = lllIIllIl[0];
                    }
                    objectArray3[n4] = n3;
                    Object obj2 = NMS.PACKET_SCORE.newInstance(objectArray3);
                    Player[] playerArray = new Player[lllIIllIl[2]];
                    playerArray[ScoreboardUtil.lllIIllIl[0]] = this.player;
                    NMS.sendPacket(obj2, playerArray);
                    "".length();
                    if (((61 + 29 - -51 + 17 ^ 53 + 48 - -42 + 29) & (0x15 ^ 0x5E ^ (0xC0 ^ 0xB9) ^ -" ".length())) <= ((0x3F ^ 0x59 ^ (0x7F ^ 6)) & (0x96 ^ 0xAC ^ (0xC ^ 0x29) ^ -" ".length()))) break;
                    return;
                }
                case 1: 
                case 2: 
                case 3: 
                case 4: 
                case 5: {
                    Object obj3;
                    if (ScoreboardUtil.lIllIIlIIll(bl ? 1 : 0)) {
                        Object[] objectArray4 = new Object[lllIIllIl[3]];
                        objectArray4[ScoreboardUtil.lllIIllIl[0]] = string;
                        objectArray4[ScoreboardUtil.lllIIllIl[2]] = object2;
                        obj3 = NMS.PACKET_SCORE_REMOVE.newInstance(objectArray4);
                        "".length();
                        if (-" ".length() > 0) {
                            return;
                        }
                    } else {
                        Object[] objectArray5 = new Object[lllIIllIl[2]];
                        objectArray5[ScoreboardUtil.lllIIllIl[0]] = obj;
                        obj3 = NMS.PACKET_SCORE.newInstance(objectArray5);
                    }
                    Player[] playerArray = new Player[lllIIllIl[2]];
                    playerArray[ScoreboardUtil.lllIIllIl[0]] = this.player;
                    NMS.sendPacket(obj3, playerArray);
                    "".length();
                    if (-" ".length() < " ".length()) break;
                    return;
                }
                default: {
                    Object object3;
                    Object[] objectArray6 = new Object[lllIIllIl[5]];
                    int n5 = lllIIllIl[0];
                    if (ScoreboardUtil.lIllIIlIIll(bl ? 1 : 0)) {
                        object3 = NMS.ENUM_SCORE_ACTION_REMOVE;
                        "".length();
                        if ("  ".length() == 0) {
                            return;
                        }
                    } else {
                        object3 = NMS.ENUM_SCORE_ACTION_CHANGE;
                    }
                    objectArray6[n5] = object3;
                    objectArray6[ScoreboardUtil.lllIIllIl[2]] = objective.getName();
                    objectArray6[ScoreboardUtil.lllIIllIl[3]] = string;
                    objectArray6[ScoreboardUtil.lllIIllIl[4]] = n;
                    Object obj4 = NMS.PACKET_SCORE.newInstance(objectArray6);
                    Player[] playerArray = new Player[lllIIllIl[2]];
                    playerArray[ScoreboardUtil.lllIIllIl[0]] = this.player;
                    NMS.sendPacket(obj4, playerArray);
                    "".length();
                    if (-" ".length() <= -" ".length()) break;
                    return;
                }
            }
            "".length();
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            Bukkit.getServer().getLogger().log(Level.SEVERE, llIlllllI[lllIIllIl[20]], reflectiveOperationException);
        }
        if ("   ".length() <= " ".length()) {
            return;
        }
    }

    private static boolean lIllIIlIIll(int n) {
        return n != 0;
    }

    private static boolean lIllIIlIlIl(int n, int n2) {
        return n < n2;
    }

    public void setTitle(String string) {
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            throw new IllegalStateException(llIlllllI[lllIIllIl[23]]);
        }
        this.name = string;
        this.objective.setDisplayName(string);
        this.buffer.setDisplayName(string);
        this.sendObjective(this.objective, ObjectiveMode.UPDATE);
        this.sendObjective(this.buffer, ObjectiveMode.UPDATE);
    }

    private static boolean lIllIIlIIII(int n, int n2) {
        return n <= n2;
    }

    private static boolean lIllIIIlllI(Object object) {
        return object != null;
    }

    private static String lIlIlIlIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIllIl[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public String get(Integer n) {
        if (ScoreboardUtil.lIllIIlIIll(this.deleted ? 1 : 0)) {
            throw new IllegalStateException(llIlllllI[lllIIllIl[7]]);
        }
        return this.lines.get(n);
    }

    private void swapBuffers() {
        this.sendObjectiveDisplay(this.buffer);
        Objective objective = this.buffer;
        this.buffer = this.objective;
        this.objective = objective;
    }

    private static String lIlIlIlIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIllIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIllIl[0];
        while (ScoreboardUtil.lIllIIlIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() < (0x39 ^ 0x51 ^ (0xD7 ^ 0xBB))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private void sendObjectiveDisplay(Objective objective) {
        try {
            Object object = NMS.getHandle(objective);
            Object[] objectArray = new Object[lllIIllIl[3]];
            objectArray[ScoreboardUtil.lllIIllIl[0]] = lllIIllIl[2];
            objectArray[ScoreboardUtil.lllIIllIl[2]] = object;
            Object obj = NMS.PACKET_DISPLAY.newInstance(objectArray);
            Player[] playerArray = new Player[lllIIllIl[2]];
            playerArray[ScoreboardUtil.lllIIllIl[0]] = this.player;
            NMS.sendPacket(obj, playerArray);
            "".length();
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            Bukkit.getServer().getLogger().log(Level.SEVERE, llIlllllI[lllIIllIl[14]], reflectiveOperationException);
        }
        if ("   ".length() < "   ".length()) {
            return;
        }
    }

    private static final class ObjectiveMode
    extends Enum<ObjectiveMode> {
        private static final /* synthetic */ String[] llIllIlll;
        private static final /* synthetic */ int[] llIlllIIl;
        private static final /* synthetic */ ObjectiveMode[] $VALUES;
        public static final /* synthetic */ /* enum */ ObjectiveMode UPDATE;
        public static final /* synthetic */ /* enum */ ObjectiveMode CREATE;
        public static final /* synthetic */ /* enum */ ObjectiveMode REMOVE;

        private static String lIlIIlIIIll(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIlllIIl[4]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(llIlllIIl[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        public static ObjectiveMode[] values() {
            return (ObjectiveMode[])$VALUES.clone();
        }

        private static String lIlIIlIIIII(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(llIlllIIl[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        public static ObjectiveMode valueOf(String string) {
            return Enum.valueOf(ObjectiveMode.class, string);
        }

        private static void lIlIIlIlIII() {
            llIllIlll = new String[llIlllIIl[3]];
            ObjectiveMode.llIllIlll[ObjectiveMode.llIlllIIl[0]] = ObjectiveMode.lIlIIlIIIII("CJCmPyaAmoo=", "lWhNj");
            ObjectiveMode.llIllIlll[ObjectiveMode.llIlllIIl[1]] = ObjectiveMode.lIlIIlIIIll("exQR3pXID9A=", "fVUNy");
            ObjectiveMode.llIllIlll[ObjectiveMode.llIlllIIl[2]] = ObjectiveMode.lIlIIlIIIII("V5kr7/2owuQ=", "BISvj");
        }

        private static void lIlIIlIlllI() {
            llIlllIIl = new int[5];
            ObjectiveMode.llIlllIIl[0] = (0x97 ^ 0xB6) & ~(0xA4 ^ 0x85);
            ObjectiveMode.llIlllIIl[1] = " ".length();
            ObjectiveMode.llIlllIIl[2] = "  ".length();
            ObjectiveMode.llIlllIIl[3] = "   ".length();
            ObjectiveMode.llIlllIIl[4] = 14 + 140 - 49 + 55 ^ 142 + 18 - 146 + 154;
        }

        static {
            ObjectiveMode.lIlIIlIlllI();
            ObjectiveMode.lIlIIlIlIII();
            CREATE = new ObjectiveMode();
            REMOVE = new ObjectiveMode();
            UPDATE = new ObjectiveMode();
            ObjectiveMode[] objectiveModeArray = new ObjectiveMode[llIlllIIl[3]];
            objectiveModeArray[ObjectiveMode.llIlllIIl[0]] = CREATE;
            objectiveModeArray[ObjectiveMode.llIlllIIl[1]] = REMOVE;
            objectiveModeArray[ObjectiveMode.llIlllIIl[2]] = UPDATE;
            $VALUES = objectiveModeArray;
        }
    }

    static class NMS {
        public static final /* synthetic */ Object ENUM_SCORE_ACTION_CHANGE;
        public static final /* synthetic */ Constructor<?> PACKET_DISPLAY;
        public static final /* synthetic */ Constructor<?> PACKET_SCORE;
        public static final /* synthetic */ Method SB_SCORE_SET;
        public static final /* synthetic */ Constructor<?> PACKET_SCORE_REMOVE;
        public static final /* synthetic */ Constructor<?> PACKET_OBJ;
        private static final /* synthetic */ Map<Class<?>, Method> handles;
        private static final /* synthetic */ Version version;
        private static final /* synthetic */ int[] llllIIl;
        private static final /* synthetic */ String packageName;
        public static final /* synthetic */ Field PLAYER_CONNECTION;
        public static final /* synthetic */ Method SEND_PACKET;
        private static final /* synthetic */ String[] lllIIIl;
        public static final /* synthetic */ Constructor<?> SB_SCORE;
        public static final /* synthetic */ Object ENUM_SCORE_ACTION_REMOVE;
        public static final /* synthetic */ Field PLAYER_SCORES;

        private static String lIlIIIIII(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(llllIIl[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static boolean lIlIllIlI(int n) {
            return n == 0;
        }

        NMS() {
        }

        public static void sendPacket(Object object, Player ... playerArray) {
            Player[] playerArray2 = playerArray;
            int n = playerArray2.length;
            int n2 = llllIIl[0];
            while (NMS.lIlIlllII(n2, n)) {
                Player player = playerArray2[n2];
                try {
                    Object object2 = PLAYER_CONNECTION.get(NMS.getHandle(player));
                    Object[] objectArray = new Object[llllIIl[1]];
                    objectArray[NMS.llllIIl[0]] = object;
                    SEND_PACKET.invoke(object2, objectArray);
                    "".length();
                    "".length();
                }
                catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
                    Bukkit.getServer().getLogger().log(Level.SEVERE, lllIIIl[llllIIl[2]], reflectiveOperationException);
                }
                if ("  ".length() == "   ".length()) {
                    return;
                }
                ++n2;
                "".length();
                if (null == null) continue;
                return;
            }
        }

        public static Class<?> getClass(String string) {
            try {
                return Class.forName(String.valueOf(new StringBuilder().append(packageName).append(lllIIIl[llllIIl[0]]).append(string)));
            }
            catch (ClassNotFoundException classNotFoundException) {
                return null;
            }
        }

        private static void lIlIlIlll() {
            llllIIl = new int[28];
            NMS.llllIIl[0] = (0x20 ^ 0x60 ^ (0x3F ^ 0x7A)) & (0xE3 ^ 0x9E ^ (0xDB ^ 0xA3) ^ -" ".length());
            NMS.llllIIl[1] = " ".length();
            NMS.llllIIl[2] = "  ".length();
            NMS.llllIIl[3] = 0x77 ^ 0x45 ^ (0x20 ^ 0x3C);
            NMS.llllIIl[4] = "   ".length();
            NMS.llllIIl[5] = 0x5D ^ 0x59;
            NMS.llllIIl[6] = 0xAA ^ 0xAF;
            NMS.llllIIl[7] = 0x6C ^ 0x6A;
            NMS.llllIIl[8] = 0x27 ^ 0x35 ^ (0xAF ^ 0xBA);
            NMS.llllIIl[9] = 0x12 ^ 0x47 ^ (0x7B ^ 0x26);
            NMS.llllIIl[10] = 0x92 ^ 0xB3 ^ (0x40 ^ 0x68);
            NMS.llllIIl[11] = 0x8B ^ 0x81;
            NMS.llllIIl[12] = 0x33 ^ 0x38;
            NMS.llllIIl[13] = 0x65 ^ 0x54 ^ (0 ^ 0x3D);
            NMS.llllIIl[14] = 0x4A ^ 0x47;
            NMS.llllIIl[15] = 0x9C ^ 0x92;
            NMS.llllIIl[16] = 110 + 68 - 172 + 121 ^ (0x6C ^ 0x1C);
            NMS.llllIIl[17] = -" ".length();
            NMS.llllIIl[18] = 0x5B ^ 0x4B;
            NMS.llllIIl[19] = 53 + 142 - 125 + 112 ^ 50 + 42 - -74 + 1;
            NMS.llllIIl[20] = 0x37 ^ 0x25;
            NMS.llllIIl[21] = 0x60 ^ 0x16 ^ (0xC6 ^ 0xA3);
            NMS.llllIIl[22] = 0x48 ^ 0x5C;
            NMS.llllIIl[23] = 0x68 ^ 0x7D;
            NMS.llllIIl[24] = 0x2E ^ 9 ^ (0x9D ^ 0xAC);
            NMS.llllIIl[25] = 0x6C ^ 0x7B;
            NMS.llllIIl[26] = 0xA ^ 0x19 ^ (0x4B ^ 0x40);
            NMS.llllIIl[27] = 0x6B ^ 0x6F ^ (0xB8 ^ 0xA5);
        }

        public static Object getHandle(Object object) {
            Class<?> clazz = object.getClass();
            if (NMS.lIlIllIlI(handles.containsKey(clazz) ? 1 : 0)) {
                Method method = clazz.getDeclaredMethod(lllIIIl[llllIIl[1]], new Class[llllIIl[0]]);
                if (NMS.lIlIllIlI(method.isAccessible() ? 1 : 0)) {
                    method.setAccessible(llllIIl[1]);
                }
                handles.put(clazz, method);
                "".length();
            }
            return handles.get(clazz).invoke(object, new Object[llllIIl[0]]);
        }

        static {
            block14: {
                Method method;
                Field field;
                Constructor<?> constructor;
                Constructor<?> constructor2;
                Method method2;
                Constructor<?> constructor3;
                Object var6_6;
                Object var5_5;
                Constructor<?> constructor4;
                Constructor<?> constructor5;
                Field field2;
                block15: {
                    NMS.lIlIlIlll();
                    NMS.lIlIIlllI();
                    String string = Bukkit.getServer().getClass().getPackage().getName();
                    String string2 = string.substring(string.lastIndexOf(llllIIl[3]) + llllIIl[1]);
                    version = new Version(string2);
                    packageName = String.valueOf(new StringBuilder().append(lllIIIl[llllIIl[4]]).append(string2));
                    field2 = null;
                    constructor5 = null;
                    constructor4 = null;
                    var5_5 = null;
                    var6_6 = null;
                    constructor3 = null;
                    method2 = null;
                    constructor2 = null;
                    constructor = null;
                    field = null;
                    method = null;
                    try {
                        Class<?> clazz = NMS.getClass(lllIIIl[llllIIl[5]]);
                        Class<?> clazz2 = NMS.getClass(lllIIIl[llllIIl[6]]);
                        Class<?> clazz3 = NMS.getClass(lllIIIl[llllIIl[7]]);
                        Class<?> clazz4 = NMS.getClass(lllIIIl[llllIIl[8]]);
                        Class<?> clazz5 = NMS.getClass(lllIIIl[llllIIl[9]]);
                        Class<?> clazz6 = NMS.getClass(lllIIIl[llllIIl[10]]);
                        Class<?> clazz7 = NMS.getClass(lllIIIl[llllIIl[11]]);
                        Class<?> clazz8 = NMS.getClass(lllIIIl[llllIIl[12]]);
                        Class<?> clazz9 = NMS.getClass(lllIIIl[llllIIl[13]]);
                        Class<?> clazz10 = NMS.getClass(lllIIIl[llllIIl[14]]);
                        field2 = clazz6.getDeclaredField(lllIIIl[llllIIl[15]]);
                        field2.setAccessible(llllIIl[1]);
                        Class[] classArray = new Class[llllIIl[4]];
                        classArray[NMS.llllIIl[0]] = clazz6;
                        classArray[NMS.llllIIl[1]] = clazz7;
                        classArray[NMS.llllIIl[2]] = String.class;
                        constructor3 = clazz4.getConstructor(classArray);
                        Class[] classArray2 = new Class[llllIIl[1]];
                        classArray2[NMS.llllIIl[0]] = Integer.TYPE;
                        method2 = clazz4.getMethod(lllIIIl[llllIIl[16]], classArray2);
                        Class[] classArray3 = new Class[llllIIl[2]];
                        classArray3[NMS.llllIIl[0]] = clazz7;
                        classArray3[NMS.llllIIl[1]] = Integer.TYPE;
                        constructor2 = clazz3.getConstructor(classArray3);
                        String string3 = version.getMajor();
                        int n = llllIIl[17];
                        switch (string3.hashCode()) {
                            case 48570: {
                                if (!NMS.lIllIIIII(string3.equals(lllIIIl[llllIIl[18]]) ? 1 : 0)) break;
                                n = llllIIl[0];
                                "".length();
                                if (((0x7B ^ 0x23) & ~(0x59 ^ 1)) <= "  ".length()) break;
                                break block14;
                            }
                            case 48571: {
                                if (!NMS.lIllIIIII(string3.equals(lllIIIl[llllIIl[19]]) ? 1 : 0)) break;
                                n = llllIIl[1];
                                "".length();
                                if (" ".length() >= ((1 ^ 0x62) & ~(0xC5 ^ 0xA6))) break;
                                break block14;
                            }
                            case 48572: {
                                if (!NMS.lIllIIIII(string3.equals(lllIIIl[llllIIl[20]]) ? 1 : 0)) break;
                                n = llllIIl[2];
                                "".length();
                                if (null == null) break;
                                break block14;
                            }
                            case 1505532: {
                                if (!NMS.lIllIIIII(string3.equals(lllIIIl[llllIIl[21]]) ? 1 : 0)) break;
                                n = llllIIl[4];
                                "".length();
                                if ((0x69 ^ 0x1A ^ (4 ^ 0x73)) != 0) break;
                                break block14;
                            }
                            case 1505533: {
                                if (!NMS.lIllIIIII(string3.equals(lllIIIl[llllIIl[22]]) ? 1 : 0)) break;
                                n = llllIIl[5];
                                "".length();
                                if (" ".length() > 0) break;
                                break block14;
                            }
                            case 1505534: {
                                if (!NMS.lIllIIIII(string3.equals(lllIIIl[llllIIl[23]]) ? 1 : 0)) break;
                                n = llllIIl[6];
                            }
                        }
                        switch (n) {
                            case 0: {
                                Class[] classArray4 = new Class[llllIIl[2]];
                                classArray4[NMS.llllIIl[0]] = clazz4;
                                classArray4[NMS.llllIIl[1]] = Integer.TYPE;
                                constructor4 = clazz.getConstructor(classArray4);
                                "".length();
                                if ("   ".length() > 0) break;
                                break block14;
                            }
                            case 1: 
                            case 2: 
                            case 3: 
                            case 4: 
                            case 5: {
                                Class[] classArray5 = new Class[llllIIl[1]];
                                classArray5[NMS.llllIIl[0]] = clazz4;
                                constructor4 = clazz.getConstructor(classArray5);
                                Class[] classArray6 = new Class[llllIIl[2]];
                                classArray6[NMS.llllIIl[0]] = String.class;
                                classArray6[NMS.llllIIl[1]] = clazz7;
                                constructor5 = clazz.getConstructor(classArray6);
                                "".length();
                                if ("  ".length() > 0) break;
                                break block14;
                            }
                            default: {
                                Class[] classArray7 = new Class[llllIIl[5]];
                                classArray7[NMS.llllIIl[0]] = clazz5;
                                classArray7[NMS.llllIIl[1]] = String.class;
                                classArray7[NMS.llllIIl[2]] = String.class;
                                classArray7[NMS.llllIIl[4]] = Integer.TYPE;
                                constructor4 = clazz.getConstructor(classArray7);
                                var5_5 = clazz5.getEnumConstants()[llllIIl[0]];
                                var6_6 = clazz5.getEnumConstants()[llllIIl[1]];
                            }
                        }
                        Class[] classArray8 = new Class[llllIIl[2]];
                        classArray8[NMS.llllIIl[0]] = Integer.TYPE;
                        classArray8[NMS.llllIIl[1]] = clazz7;
                        constructor = clazz2.getConstructor(classArray8);
                        field = clazz8.getField(lllIIIl[llllIIl[24]]);
                        Class[] classArray9 = new Class[llllIIl[1]];
                        classArray9[NMS.llllIIl[0]] = clazz10;
                        method = clazz9.getMethod(lllIIIl[llllIIl[25]], classArray9);
                        "".length();
                    }
                    catch (Exception exception) {
                        Bukkit.getServer().getLogger().log(Level.SEVERE, lllIIIl[llllIIl[26]], exception);
                    }
                    if ("  ".length() < (104 + 63 - 80 + 50 ^ 129 + 92 - 99 + 19)) break block15;
                    break block14;
                }
                PLAYER_SCORES = field2;
                PACKET_SCORE_REMOVE = constructor5;
                PACKET_SCORE = constructor4;
                ENUM_SCORE_ACTION_CHANGE = var5_5;
                ENUM_SCORE_ACTION_REMOVE = var6_6;
                SB_SCORE = constructor3;
                SB_SCORE_SET = method2;
                PACKET_OBJ = constructor2;
                PACKET_DISPLAY = constructor;
                PLAYER_CONNECTION = field;
                SEND_PACKET = method;
                handles = new HashMap();
            }
        }

        private static String lIIllllll(String string, String string2) {
            string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
            StringBuilder stringBuilder = new StringBuilder();
            char[] cArray = string2.toCharArray();
            int n = llllIIl[0];
            char[] cArray2 = string.toCharArray();
            int n2 = cArray2.length;
            int n3 = llllIIl[0];
            while (NMS.lIlIlllII(n3, n2)) {
                char c = cArray2[n3];
                stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                "".length();
                ++n;
                ++n3;
                "".length();
                if (-"  ".length() < 0) continue;
                return null;
            }
            return String.valueOf(stringBuilder);
        }

        public static Version getVersion() {
            return version;
        }

        private static String lIlIIIIlI(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllIIl[9]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(llllIIl[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static boolean lIllIIIII(int n) {
            return n != 0;
        }

        private static boolean lIlIlllII(int n, int n2) {
            return n < n2;
        }

        private static void lIlIIlllI() {
            lllIIIl = new String[llllIIl[27]];
            NMS.lllIIIl[NMS.llllIIl[0]] = NMS.lIIllllll("Qg==", "lItlC");
            NMS.lllIIIl[NMS.llllIIl[1]] = NMS.lIlIIIIII("iwNN5mEKKFBNlY4ft3sjWw==", "oxJwj");
            NMS.lllIIIl[NMS.llllIIl[2]] = NMS.lIIllllll("ISU0ATBEIC4HLgF3NQssAD4oCWIUNiUFJxB3MgFiFDsnFycWeWZGFwokMx4yCyUyCyZEGi8AJwclJwg2RCEjHDENOChRaw==", "dWFnB");
            NMS.lllIIIl[NMS.llllIIl[4]] = NMS.lIlIIIIlI("WBorvVzLt6KL8Fg0wKmagFqg7UhdWSsI", "YOyaF");
            NMS.lllIIIl[NMS.llllIIl[5]] = NMS.lIlIIIIlI("JZalOor16YeJWXLJhZE6G2M1uXSl/cd65A++dagzbGU=", "uYEpS");
            NMS.lllIIIl[NMS.llllIIl[6]] = NMS.lIlIIIIlI("Vkxb6/YPethzN9FCd+CjLL2SFngYmSQ1g4ovGvs9yWEC89Y+VR8qAw==", "JIpxK");
            NMS.lllIIIl[NMS.llllIIl[7]] = NMS.lIlIIIIII("eCXgZxTkxDF28kLlZa3QBUBUdIbvBSqy/uq9rGAjuawVxTeK1tUknQ==", "kbnef");
            NMS.lllIIIl[NMS.llllIIl[8]] = NMS.lIIllllll("EjstNSkjNyM1KBI7LTUp", "AXBGL");
            NMS.lllIIIl[NMS.llllIIl[9]] = NMS.lIIllllll("AikIGAkzJQYYCAIvFRwJI24mCRg4JQk=", "QJgjl");
            NMS.lllIIIl[NMS.llllIIl[10]] = NMS.lIlIIIIII("xof3PQwT6vbaCSnTfHuGsQ==", "PHrHZ");
            NMS.lllIIIl[NMS.llllIIl[11]] = NMS.lIlIIIIlI("1PC4tmU/gcyLlS28bunQwtBtEP27aLdh", "cAVLX");
            NMS.lllIIIl[NMS.llllIIl[12]] = NMS.lIIllllll("PBkTHT8AJwsVMhwF", "ywgtK");
            NMS.lllIIIl[NMS.llllIIl[13]] = NMS.lIlIIIIII("mqY5vf+VpSLO1DTKMwOg6XuKUt7Y1wNT", "DVegk");
            NMS.lllIIIl[NMS.llllIIl[14]] = NMS.lIlIIIIlI("7L15lZnpKZY=", "sdYfP");
            NMS.lllIIIl[NMS.llllIIl[15]] = NMS.lIlIIIIlI("Acf2NEEAAfaO/ZupO7qaAQ==", "axYgH");
            NMS.lllIIIl[NMS.llllIIl[16]] = NMS.lIlIIIIII("EoQr2eMzkfB8MVE6Mazbnw==", "xLwhE");
            NMS.lllIIIl[NMS.llllIIl[18]] = NMS.lIIllllll("dmh7", "GFLgt");
            NMS.lllIIIl[NMS.llllIIl[19]] = NMS.lIIllllll("XUR8", "ljDNy");
            NMS.lllIIIl[NMS.llllIIl[20]] = NMS.lIlIIIIlI("VcEHgj3DbH8=", "YApJW");
            NMS.lllIIIl[NMS.llllIIl[21]] = NMS.lIIllllll("eX10dw==", "HSEGs");
            NMS.lllIIIl[NMS.llllIIl[22]] = NMS.lIlIIIIlI("WIZM2y6ahA0=", "VOilO");
            NMS.lllIIIl[NMS.llllIIl[23]] = NMS.lIlIIIIII("UJZCfv4PlUI=", "IQHfA");
            NMS.lllIIIl[NMS.llllIIl[24]] = NMS.lIlIIIIlI("78qfR5zvY7OBEP93pD1P+u79Y4tg9Rym", "tSAFY");
            NMS.lllIIIl[NMS.llllIIl[25]] = NMS.lIlIIIIII("8MdrGWreHWANywyoAaJjpw==", "IKEDH");
            NMS.lllIIIl[NMS.llllIIl[26]] = NMS.lIIllllll("Jx0wCipCGCoMNAdPLgo5BgYsAngsIhFFNQcbKgo8EUFiTQ0MHDcVKA0dNgA8QiIrCz0BHSMDLEIZJxcrCwAsWnE=", "boBeX");
        }

        public static class Version {
            private static final /* synthetic */ int[] lIIlllIlI;
            private final /* synthetic */ String minor;
            private final /* synthetic */ String major;
            private final /* synthetic */ String name;
            private static final /* synthetic */ String[] lIIllIlIl;

            private static String llIllIIlIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIlllIlI[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void llIllllIlI() {
                lIIlllIlI = new int[3];
                Version.lIIlllIlI[0] = (0xC7 ^ 0x87) & ~(8 ^ 0x48);
                Version.lIIlllIlI[1] = " ".length();
                Version.lIIlllIlI[2] = "  ".length();
            }

            static {
                Version.llIllllIlI();
                Version.llIllIIllI();
            }

            private static boolean llIllllIll(int n, int n2) {
                return n < n2;
            }

            public String getMajor() {
                return this.major;
            }

            private static String llIllIIlII(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIlllIlI[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIlllIlI[0];
                while (Version.llIllllIll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((0xAF ^ 0xAB) > 0) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            public String getName() {
                return this.name;
            }

            Version(String string) {
                this.name = string;
                String[] stringArray = string.split(lIIllIlIl[lIIlllIlI[0]]);
                this.major = String.valueOf(new StringBuilder().append(stringArray[lIIlllIlI[0]].substring(lIIlllIlI[1])).append(lIIllIlIl[lIIlllIlI[1]]).append(stringArray[lIIlllIlI[1]]));
                this.minor = stringArray[lIIlllIlI[2]].substring(lIIlllIlI[1]);
            }

            public String getMinor() {
                return this.minor;
            }

            private static void llIllIIllI() {
                lIIllIlIl = new String[lIIlllIlI[2]];
                Version.lIIllIlIl[Version.lIIlllIlI[0]] = Version.llIllIIlII("GA==", "GlCvb");
                Version.lIIllIlIl[Version.lIIlllIlI[1]] = Version.llIllIIlIl("oenQSLObmw8=", "tXkUk");
            }
        }
    }
}

