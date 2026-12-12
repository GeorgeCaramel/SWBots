/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import org.bukkit.entity.Player;

public class ActionClose
implements MenuActionInterface {
    private static final /* synthetic */ int[] lIIl;

    static {
        ActionClose.lIl();
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        player.closeInventory();
        return lIIl[0];
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    public ActionClose(HSkyWars hSkyWars) {
    }

    private static void lIl() {
        lIIl = new int[1];
        ActionClose.lIIl[0] = " ".length();
    }
}

