/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.arenas.queue;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Queue {
    private static final /* synthetic */ int[] llIlIllll;
    private final /* synthetic */ HSkyWars plugin;
    private static /* synthetic */ Queue instance;

    private static boolean lIlIIIIIlII(int n, int n2) {
        return n > n2;
    }

    public Arena getArena() {
        Arena arena;
        ArrayList<Arena> arrayList = new ArrayList<Arena>(this.plugin.getArenaManager().getArenas().values());
        Arena arena2 = null;
        Collections.shuffle(arrayList);
        int n = llIlIllll[0];
        Iterator iterator = arrayList.iterator();
        while (Queue.lIlIIIIIIll(iterator.hasNext() ? 1 : 0)) {
            arena = (Arena)iterator.next();
            if (Queue.lIlIIIIIIll(this.isAvailable(arena) ? 1 : 0) && Queue.lIlIIIIIlII(arena.getPlayers().size(), n)) {
                n = arena.getPlayers().size();
                arena2 = arena;
            }
            "".length();
            if (" ".length() != 0) continue;
            return null;
        }
        if (Queue.lIlIIIIIlIl(arena2)) {
            iterator = arrayList.iterator();
            while (Queue.lIlIIIIIIll(iterator.hasNext() ? 1 : 0)) {
                arena = (Arena)iterator.next();
                if (Queue.lIlIIIIIIll(this.isAvailable(arena) ? 1 : 0)) {
                    arena2 = arena;
                    "".length();
                    if (" ".length() >= 0) break;
                    return null;
                }
                "".length();
                if (-(0x31 ^ 0x35) <= 0) continue;
                return null;
            }
        }
        return arena2;
    }

    private static boolean lIlIIIIIlll(int n) {
        return n == 0;
    }

    private static boolean lIlIIIIlIII(int n, int n2) {
        return n < n2;
    }

    public static Queue getInstance() {
        return instance;
    }

    static {
        Queue.lIlIIIIIIlI();
    }

    private static boolean lIlIIIIIlIl(Object object) {
        return object == null;
    }

    private boolean isAvailable(Arena arena) {
        int n;
        if ((!Queue.lIlIIIIIlll(arena.isArenaState(ArenaState.STARTING) ? 1 : 0) || Queue.lIlIIIIIIll(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0)) && Queue.lIlIIIIlIII(arena.getPlayers().size(), arena.getMaxPlayers())) {
            n = llIlIllll[1];
            "".length();
            if (-" ".length() >= ((0x27 ^ 0x14 ^ (0x69 ^ 0x74)) & (55 + 79 - 87 + 91 ^ 45 + 74 - 18 + 63 ^ -" ".length()))) {
                return ((0xF5 ^ 0xC6 ^ (0xE7 ^ 0x94)) & (82 + 185 - 140 + 103 ^ 79 + 7 - -30 + 50 ^ -" ".length())) != 0;
            }
        } else {
            n = llIlIllll[0];
        }
        return n != 0;
    }

    private static void lIlIIIIIIlI() {
        llIlIllll = new int[2];
        Queue.llIlIllll[0] = (0x81 ^ 0xC7) & ~(0xF8 ^ 0xBE);
        Queue.llIlIllll[1] = " ".length();
    }

    public Queue(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        instance = this;
    }

    public Arena getArena(ArenaType arenaType) {
        Arena arena2;
        ArrayList<Arena> arrayList = new ArrayList<Arena>(this.plugin.getArenaManager().getArenas().values());
        arrayList.removeIf(arena -> {
            boolean bl;
            if (Queue.lIlIIIIIlll(arena.isArenaType(arenaType) ? 1 : 0)) {
                bl = llIlIllll[1];
                "".length();
                if (null != null) {
                    return ((0x19 ^ 0x15) & ~(0xB7 ^ 0xBB)) != 0;
                }
            } else {
                bl = llIlIllll[0];
            }
            return bl;
        });
        "".length();
        Arena arena3 = null;
        Collections.shuffle(arrayList);
        int n = llIlIllll[0];
        Iterator iterator = arrayList.iterator();
        while (Queue.lIlIIIIIIll(iterator.hasNext() ? 1 : 0)) {
            arena2 = (Arena)iterator.next();
            if (Queue.lIlIIIIIIll(this.isAvailable(arena2) ? 1 : 0) && Queue.lIlIIIIIlII(arena2.getPlayers().size(), n)) {
                n = arena2.getPlayers().size();
                arena3 = arena2;
            }
            "".length();
            if (null == null) continue;
            return null;
        }
        if (Queue.lIlIIIIIlIl(arena3)) {
            iterator = arrayList.iterator();
            while (Queue.lIlIIIIIIll(iterator.hasNext() ? 1 : 0)) {
                arena2 = (Arena)iterator.next();
                if (Queue.lIlIIIIIIll(this.isAvailable(arena2) ? 1 : 0)) {
                    arena3 = arena2;
                    "".length();
                    if ((0x8B ^ 0x8F) > 0) break;
                    return null;
                }
                "".length();
                if ("   ".length() > 0) continue;
                return null;
            }
        }
        return arena3;
    }

    private static boolean lIlIIIIIIll(int n) {
        return n != 0;
    }
}

