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

public class ActionConnect
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIIIII;

    private static void lIIIIIIIll() {
        llIIIIII = new int[1];
        ActionConnect.llIIIIII[0] = " ".length();
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        this.plugin.getGameManager().connect(player, string);
        return llIIIIII[0];
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    public ActionConnect(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    static {
        ActionConnect.lIIIIIIIll();
    }
}

