/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.api;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import org.bukkit.entity.Player;

public class HSkyWarsAPI {
    private final /* synthetic */ HSkyWars plugin;
    private static /* synthetic */ HSkyWarsAPI instance;
    private static final /* synthetic */ int[] lIlIIII;

    public boolean isArena(Player player) {
        boolean bl;
        if (HSkyWarsAPI.llIllIII(this.getData(player).getObject(DataType.ARENA))) {
            bl = lIlIIII[0];
            "".length();
            if (null != null) {
                return ("  ".length() & ~"  ".length()) != 0;
            }
        } else {
            bl = lIlIIII[1];
        }
        return bl;
    }

    public HSkyWarsAPI(HSkyWars hSkyWars) {
        instance = this;
        this.plugin = hSkyWars;
    }

    public static HSkyWarsAPI getInstance() {
        return instance;
    }

    private static boolean llIllIII(Object object) {
        return object != null;
    }

    public Arena getArena(Player player) {
        if (HSkyWarsAPI.llIllIIl(this.isArena(player) ? 1 : 0)) {
            return (Arena)this.getData(player).getObject(DataType.ARENA);
        }
        return null;
    }

    private static void llIlIlll() {
        lIlIIII = new int[2];
        HSkyWarsAPI.lIlIIII[0] = " ".length();
        HSkyWarsAPI.lIlIIII[1] = (0x64 ^ 0x79) & ~(0x96 ^ 0x8B);
    }

    public String replace(String string) {
        return this.plugin.text(string);
    }

    private static boolean llIllIIl(int n) {
        return n != 0;
    }

    public HData getData(Player player) {
        return this.plugin.getGameManager().getData(player);
    }

    static {
        HSkyWarsAPI.llIlIlll();
        instance = null;
    }

    public String replace(Player player, String string) {
        return this.plugin.text(player, string);
    }
}

