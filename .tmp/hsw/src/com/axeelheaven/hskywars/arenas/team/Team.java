/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.arenas.team;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.team.TeamRevive;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.options.balloons.Balloon;
import com.axeelheaven.hskywars.options.cages.HCage;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class Team {
    private final /* synthetic */ HashMap<Location, HCage> spawns;
    private final /* synthetic */ List<Player> players;
    private static final /* synthetic */ String[] lIlllIlII;
    private final /* synthetic */ String name;
    private final /* synthetic */ HashMap<UUID, TeamRevive> teamRevived;
    private final /* synthetic */ Arena arena;
    private final /* synthetic */ int identifier;
    private /* synthetic */ int teamKills;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ Balloon balloon;
    private static final /* synthetic */ int[] lIlllIlIl;
    private final /* synthetic */ List<Player> cached;
    private /* synthetic */ Location base;

    private static boolean lIIIlIllIlI(int n, int n2) {
        return n == n2;
    }

    static {
        Team.lIIIlIlIlII();
        Team.lIIIlIlIIII();
    }

    public Location getSpawnUsable(Player player) {
        Location location;
        HCage hCage = this.plugin.getCagesManager().getCage(this.plugin.getGameManager().getData(player).getString(DataType.CAGE));
        if (Team.lIIIlIlIlIl(this.spawns.isEmpty() ? 1 : 0)) {
            location = this.loadSpawn(hCage, hCage.getSpaceBetween());
            "".length();
            if (((65 + 144 - 94 + 44 ^ 92 + 86 - 18 + 23) & (0xC5 ^ 0x81 ^ (0xED ^ 0x81) ^ -" ".length())) == -" ".length()) {
                return null;
            }
        } else {
            HCage hCage2 = (HCage)Arrays.asList(this.spawns.values().toArray()).get(this.spawns.values().size() - lIlllIlIl[1]);
            int n = hCage.getSpaceBetween();
            if (Team.lIIIlIlIllI(n, hCage2.getSpaceBetween())) {
                n = hCage2.getSpaceBetween();
            }
            location = this.loadSpawn(hCage2, n);
        }
        return location;
    }

    public Arena getArena() {
        return this.arena;
    }

    private static boolean lIIIlIlllIl(int n) {
        return n < 0;
    }

    private static boolean lIIIlIlIlIl(int n) {
        return n != 0;
    }

    private static boolean lIIIlIllIII(int n, int n2) {
        return n <= n2;
    }

    public List<Player> getPlayers() {
        return this.players;
    }

    public HashMap<Location, HCage> getSpawns() {
        return this.spawns;
    }

    public void reset(Location location) {
        this.players.clear();
        this.cached.clear();
        this.teamKills = lIlllIlIl[0];
        this.spawns.clear();
        this.base = location.clone();
        this.balloon = null;
    }

    public List<Player> getCached() {
        return this.cached;
    }

    public int getTeamKills() {
        return this.teamKills;
    }

    private static void lIIIlIlIlII() {
        lIlllIlIl = new int[10];
        Team.lIlllIlIl[0] = (0xD0 ^ 0xC4) & ~(0xB7 ^ 0xA3);
        Team.lIlllIlIl[1] = " ".length();
        Team.lIlllIlIl[2] = "  ".length();
        Team.lIlllIlIl[3] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        Team.lIlllIlIl[4] = 0xB6 ^ 0xA3 ^ (0x32 ^ 0x22);
        Team.lIlllIlIl[5] = "   ".length();
        Team.lIlllIlIl[6] = -" ".length();
        Team.lIlllIlIl[7] = 40 + 0 - -40 + 48 ^ 61 + 58 - 44 + 57;
        Team.lIlllIlIl[8] = 0x6C ^ 7 ^ (0x36 ^ 0x5B);
        Team.lIlllIlIl[9] = 0x71 ^ 0x79;
    }

    private static boolean lIIIlIlIlll(int n, int n2) {
        return n >= n2;
    }

    public String getName() {
        return this.name;
    }

    private static String lIIIlIIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlllIlIl[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlllIlIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public boolean isFull() {
        boolean bl;
        if (Team.lIIIlIlIlll(this.getPlayers().size(), this.arena.getTeamSize())) {
            bl = lIlllIlIl[1];
            "".length();
            if ("  ".length() <= -" ".length()) {
                return ((3 ^ 0x10 ^ (0x60 ^ 0x34)) & (0xFF ^ 0x83 ^ (0xB0 ^ 0x8B) ^ -" ".length())) != 0;
            }
        } else {
            bl = lIlllIlIl[0];
        }
        return bl;
    }

    public Balloon getBalloon() {
        return this.balloon;
    }

    private static void lIIIlIlIIII() {
        lIlllIlII = new String[lIlllIlIl[1]];
        Team.lIlllIlII[Team.lIlllIlIl[0]] = Team.lIIIlIIllll("XhYTzx9TCVk=", "AaWZd");
    }

    private Location loadSpawn(HCage hCage, int n) {
        int[] nArray = this.factors(this.arena.getTeamSize());
        int n2 = nArray[lIlllIlIl[0]];
        int n3 = nArray[lIlllIlIl[1]];
        if (Team.lIIIlIllIlI(this.arena.getTeamSize(), lIlllIlIl[4])) {
            n2 = lIlllIlIl[5];
            n3 = lIlllIlIl[5];
        }
        int n4 = lIlllIlIl[0];
        int n5 = lIlllIlIl[0];
        int n6 = lIlllIlIl[0];
        int n7 = lIlllIlIl[6];
        int n8 = Math.max(n2, n3);
        int n9 = n8 * n8;
        int n10 = lIlllIlIl[0];
        while (Team.lIIIlIlIllI(n10, n9)) {
            if (Team.lIIIlIllIII(-n2 / lIlllIlIl[2], n4) && Team.lIIIlIllIII(n4, n2 / lIlllIlIl[2]) && Team.lIIIlIllIII(-n3 / lIlllIlIl[2], n5) && Team.lIIIlIllIII(n5, n3 / lIlllIlIl[2])) {
                Location location;
                int n11 = lIlllIlIl[1];
                if (!(!Team.lIIIlIllIlI(this.arena.getTeamSize(), lIlllIlIl[4]) || Team.lIIIlIlllII(n10, lIlllIlIl[2]) && Team.lIIIlIlllII(n10, lIlllIlIl[7]) && Team.lIIIlIlllII(n10, lIlllIlIl[8]) && !Team.lIIIlIllIlI(n10, lIlllIlIl[9]))) {
                    n11 = lIlllIlIl[0];
                }
                if (Team.lIIIlIlIlIl(n11) && Team.lIIIlIllIIl(this.spawns.containsKey(location = this.base.clone().add((double)(n4 * n), 0.0, (double)(n5 * n))) ? 1 : 0)) {
                    this.spawns.put(location, hCage);
                    "".length();
                    return location;
                }
            }
            if (!Team.lIIIlIlllII(n4, n5) || Team.lIIIlIlllIl(n4) && !Team.lIIIlIlllII(n4, -n5) || Team.lIIIlIllllI(n4) && Team.lIIIlIllIlI(n4, lIlllIlIl[1] - n5)) {
                n8 = n6;
                n6 = (byte)(-n7);
                n7 = n8;
            }
            n4 += n6;
            n5 += n7;
            n10 = (byte)(n10 + lIlllIlIl[1]);
            "".length();
            if ("  ".length() > " ".length()) continue;
            return null;
        }
        return null;
    }

    public void setBalloon(Balloon balloon) {
        this.balloon = balloon;
    }

    private static boolean lIIIlIlllII(int n, int n2) {
        return n != n2;
    }

    public void setTeamKills(int n) {
        this.teamKills = n;
    }

    public int getIdentifier() {
        return this.identifier;
    }

    private static boolean lIIIlIllllI(int n) {
        return n > 0;
    }

    public Team(HSkyWars hSkyWars, Location location, Arena arena, int n) {
        this.plugin = hSkyWars;
        this.base = location;
        this.arena = arena;
        this.players = new ArrayList<Player>();
        this.cached = new ArrayList<Player>();
        this.teamKills = lIlllIlIl[0];
        this.identifier = n;
        this.name = String.valueOf(new StringBuilder().append(lIlllIlII[lIlllIlIl[0]]).append(n + lIlllIlIl[1]));
        this.spawns = new HashMap();
        this.teamRevived = new HashMap();
    }

    public Location getBase() {
        return this.base;
    }

    private static boolean lIIIlIlIllI(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIIlIllIIl(int n) {
        return n == 0;
    }

    public HashMap<UUID, TeamRevive> getTeamRevived() {
        return this.teamRevived;
    }

    private int[] factors(int n) {
        int[] nArray = new int[lIlllIlIl[2]];
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int n2 = lIlllIlIl[1];
        while (Team.lIIIlIllIII(n2, n)) {
            if (Team.lIIIlIllIIl(n % n2)) {
                arrayList.add(n2);
                "".length();
            }
            n2 = (byte)(n2 + lIlllIlIl[1]);
            "".length();
            if (" ".length() > 0) continue;
            return null;
        }
        if (Team.lIIIlIllIlI(arrayList.size(), lIlllIlIl[1])) {
            nArray[Team.lIlllIlIl[0]] = (Integer)arrayList.get(lIlllIlIl[0]);
            nArray[Team.lIlllIlIl[1]] = lIlllIlIl[1];
            "".length();
            if (-" ".length() > 0) {
                return null;
            }
        } else if (Team.lIIIlIllIlI(arrayList.size(), lIlllIlIl[2])) {
            nArray[Team.lIlllIlIl[0]] = (Integer)arrayList.get(lIlllIlIl[1]);
            nArray[Team.lIlllIlIl[1]] = (Integer)arrayList.get(lIlllIlIl[0]);
            "".length();
            if (null != null) {
                return null;
            }
        } else {
            Map.Entry entry;
            HashMap<Integer, Integer[]> hashMap = new HashMap<Integer, Integer[]>();
            int n3 = lIlllIlIl[0];
            while (Team.lIIIlIlIllI(n3, arrayList.size())) {
                int n4 = (Integer)arrayList.get(n3);
                entry = arrayList.iterator();
                while (Team.lIIIlIlIlIl(entry.hasNext() ? 1 : 0)) {
                    int n5 = (Integer)entry.next();
                    if (Team.lIIIlIllIlI(n4 * n5, n)) {
                        Integer[] integerArray = new Integer[lIlllIlIl[2]];
                        integerArray[Team.lIlllIlIl[0]] = n4;
                        integerArray[Team.lIlllIlIl[1]] = n5;
                        Integer[] integerArray2 = integerArray;
                        hashMap.put(n4 - n5, integerArray2);
                        "".length();
                    }
                    "".length();
                    if ("  ".length() != 0) continue;
                    return null;
                }
                ++n3;
                "".length();
                if (((0xAE ^ 0xA9) & ~(0xC0 ^ 0xC7)) == 0) continue;
                return null;
            }
            n3 = lIlllIlIl[3];
            Iterator iterator = hashMap.entrySet().iterator();
            while (Team.lIIIlIlIlIl(iterator.hasNext() ? 1 : 0)) {
                entry = iterator.next();
                if (Team.lIIIlIllIll((Integer)entry.getKey()) && Team.lIIIlIlIllI((Integer)entry.getKey(), n3)) {
                    n3 = (Integer)entry.getKey();
                }
                "".length();
                if (" ".length() != 0) continue;
                return null;
            }
            nArray[Team.lIlllIlIl[0]] = ((Integer[])hashMap.get(n3))[lIlllIlIl[0]];
            nArray[Team.lIlllIlIl[1]] = ((Integer[])hashMap.get(n3))[lIlllIlIl[1]];
        }
        return nArray;
    }

    private static boolean lIIIlIllIll(int n) {
        return n >= 0;
    }
}

