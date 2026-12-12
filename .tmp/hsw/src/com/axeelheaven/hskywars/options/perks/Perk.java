/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.perks;

import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.options.perks.PerkLevel;
import com.axeelheaven.hskywars.options.perks.PerkType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Perk {
    private final /* synthetic */ int maxLevel;
    private final /* synthetic */ PerkType perkType;
    private static final /* synthetic */ int[] lIllllIlI;
    private final /* synthetic */ List<ArenaType> arenaTypes;
    private final /* synthetic */ HashMap<Integer, PerkLevel> levels;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;

    public Perk(String string, PerkType perkType, boolean bl, HashMap<Integer, PerkLevel> hashMap, List<ArenaType> list) {
        this.name = string;
        this.perkType = perkType;
        this.permission = bl;
        this.levels = new HashMap<Integer, PerkLevel>(hashMap);
        this.arenaTypes = new ArrayList<ArenaType>(list);
        ArrayList<Integer> arrayList = new ArrayList<Integer>(this.levels.keySet());
        arrayList.sort(Collections.reverseOrder());
        this.maxLevel = (Integer)arrayList.get(lIllllIlI[0]);
    }

    public PerkType getPerkType() {
        return this.perkType;
    }

    public PerkLevel getLevel(int n) {
        if (Perk.lIIIllIlIll(this.levels.containsKey(n) ? 1 : 0)) {
            return this.levels.get(n);
        }
        return null;
    }

    private static void lIIIllIlIlI() {
        lIllllIlI = new int[1];
        Perk.lIllllIlI[0] = (0x54 ^ 0x2E ^ (0x8A ^ 0xA8)) & (0x60 ^ 0x7B ^ (0xC ^ 0x4F) ^ -" ".length());
    }

    public int getMaxLevel() {
        return this.maxLevel;
    }

    private static boolean lIIIllIlIll(int n) {
        return n != 0;
    }

    static {
        Perk.lIIIllIlIlI();
    }

    public List<ArenaType> getArenaTypes() {
        return this.arenaTypes;
    }

    public boolean isPermission() {
        return this.permission;
    }

    public String getName() {
        return this.name;
    }
}

