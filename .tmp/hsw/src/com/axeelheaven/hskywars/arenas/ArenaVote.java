/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.arenas;

import com.axeelheaven.hskywars.arenas.Arena;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class ArenaVote {
    private static final /* synthetic */ int[] lIlIlIlll;
    private /* synthetic */ String selected;
    private /* synthetic */ String defaultVote;
    private final /* synthetic */ Arena arena;
    private /* synthetic */ boolean isSelected;
    private final /* synthetic */ HashMap<String, Integer> votes;
    private final /* synthetic */ String name;

    static {
        ArenaVote.lllllIlIlI();
    }

    public void setDefaultVote(String string) {
        this.defaultVote = string;
    }

    private static boolean lllllIlllI(int n) {
        return n != 0;
    }

    public Arena getArena() {
        return this.arena;
    }

    private static boolean llllllIIll(int n, int n2) {
        return n == n2;
    }

    public String getName() {
        return this.name;
    }

    public void reset() {
        this.votes.forEach((string, n) -> {
            this.votes.replace((String)string, lIlIlIlll[0]);
            "".length();
        });
        this.selected = null;
        this.isSelected = lIlIlIlll[0];
    }

    public HashMap<String, Integer> getVotes() {
        return this.votes;
    }

    private static boolean lllllIllll(Object object) {
        return object != null;
    }

    public String getDefaultVote() {
        return this.defaultVote;
    }

    public String get() {
        if (ArenaVote.lllllIlllI(this.isSelected ? 1 : 0) && ArenaVote.lllllIllll(this.selected)) {
            return this.selected;
        }
        int n = Collections.max(this.votes.values());
        if (ArenaVote.llllllIIlI(n, lIlIlIlll[1])) {
            Iterator<Map.Entry<String, Integer>> iterator = this.votes.entrySet().iterator();
            while (ArenaVote.lllllIlllI(iterator.hasNext() ? 1 : 0)) {
                Map.Entry<String, Integer> entry = iterator.next();
                if (ArenaVote.llllllIIll(entry.getValue(), n)) {
                    return entry.getKey();
                }
                "".length();
                if (-(0x14 ^ 0x7F ^ (0xEB ^ 0x85)) < 0) continue;
                return null;
            }
        }
        return this.defaultVote;
    }

    public void add(String string) {
        if (ArenaVote.lllllIlIll(this.votes.containsKey(string) ? 1 : 0)) {
            this.votes.put(string, lIlIlIlll[0]);
            "".length();
        }
    }

    public ArenaVote(Arena arena, String string, String string2) {
        this.name = string;
        this.arena = arena;
        this.defaultVote = string2;
        this.votes = new HashMap();
    }

    private static boolean lllllIlIll(int n) {
        return n == 0;
    }

    private static boolean llllllIIlI(int n, int n2) {
        return n >= n2;
    }

    private static void lllllIlIlI() {
        lIlIlIlll = new int[2];
        ArenaVote.lIlIlIlll[0] = (0xE6 ^ 0x9A ^ (0x56 ^ 0x77)) & (0xE ^ 0x6D ^ (0xBA ^ 0x84) ^ -" ".length());
        ArenaVote.lIlIlIlll[1] = " ".length();
    }

    public void set() {
        this.isSelected = lIlIlIlll[1];
        this.selected = this.get();
    }

    public void vote(String string) {
        if (ArenaVote.lllllIlllI(this.votes.containsKey(string) ? 1 : 0)) {
            this.votes.put(string, this.votes.get(string) + lIlIlIlll[1]);
            "".length();
        }
    }
}

