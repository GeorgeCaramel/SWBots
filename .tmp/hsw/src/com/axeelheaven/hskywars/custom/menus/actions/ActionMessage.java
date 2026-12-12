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

public class ActionMessage
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIllIIII;

    private static void llllIIIIl() {
        lIllIIII = new int[1];
        ActionMessage.lIllIIII[0] = " ".length();
    }

    public ActionMessage(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        player.sendMessage(this.plugin.text(player, string));
        return lIllIIII[0];
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    static {
        ActionMessage.llllIIIIl();
    }
}

