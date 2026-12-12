/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.util;

import java.util.HashMap;
import org.bukkit.entity.Player;

public class Tagged {
    private /* synthetic */ Player player;
    private final /* synthetic */ HashMap<Player, Long> players;
    private static final /* synthetic */ int[] lIIIIlIlII;

    private static int llIIlIIllIl(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    public void addPlayer(Player player) {
        this.players.put(player, System.currentTimeMillis() + 8000L);
        "".length();
        this.player = player;
    }

    static {
        Tagged.llIIlIIlIlI();
    }

    public HashMap<Player, Long> getPlayers() {
        return this.players;
    }

    private static boolean llIIlIIlllI(Object object) {
        return object != null;
    }

    public Long getTime(Player player) {
        if (Tagged.llIIlIIlIll(this.players.containsKey(player) ? 1 : 0)) {
            return this.players.get(player);
        }
        return 0L;
    }

    private static boolean llIIlIIllll(int n) {
        return n < 0;
    }

    private static boolean llIIlIIlIll(int n) {
        return n != 0;
    }

    private static void llIIlIIlIlI() {
        lIIIIlIlII = new int[2];
        Tagged.lIIIIlIlII[0] = " ".length();
        Tagged.lIIIIlIlII[1] = (0x29 ^ 0x1C) & ~(7 ^ 0x32);
    }

    public boolean containsTagged() {
        int n;
        if (Tagged.llIIlIIlllI(this.player) && Tagged.llIIlIIlIll(this.player.isOnline() ? 1 : 0) && Tagged.llIIlIIllll(Tagged.llIIlIIllIl(System.currentTimeMillis(), this.getTime(this.player)))) {
            n = lIIIIlIlII[0];
            "".length();
            if (-" ".length() >= 0) {
                return ((0x73 ^ 0x33) & ~(0x76 ^ 0x36)) != 0;
            }
        } else {
            n = lIIIIlIlII[1];
        }
        return n != 0;
    }

    public Tagged() {
        this.players = new HashMap();
    }

    public Player getLast() {
        return this.player;
    }
}

