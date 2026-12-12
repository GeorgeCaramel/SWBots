/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ActionCommand
implements MenuActionInterface {
    private static final /* synthetic */ int[] llIIIlIIl;
    private final /* synthetic */ HSkyWars plugin;

    static {
        ActionCommand.lIIlIIllIII();
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    private static boolean lIIlIIllIIl(int n) {
        return n != 0;
    }

    private static void lIIlIIllIII() {
        llIIIlIIl = new int[2];
        ActionCommand.llIIIlIIl[0] = " ".length();
        ActionCommand.llIIIlIIl[1] = (0x7F ^ 0x18 ^ (0xE7 ^ 0x85)) & (54 + 18 - 13 + 116 ^ 76 + 119 - 89 + 64 ^ -" ".length());
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        if (ActionCommand.lIIlIIllIIl(player.isOp() ? 1 : 0)) {
            this.plugin.getServer().dispatchCommand((CommandSender)player, this.plugin.text(player, string));
            "".length();
            "".length();
            if (((0x69 ^ 0x5F) & ~(0xB5 ^ 0x83)) == -" ".length()) {
                return ((0x79 ^ 0x7F) & ~(0x25 ^ 0x23)) != 0;
            }
        } else {
            player.setOp(llIIIlIIl[0]);
            this.plugin.getServer().dispatchCommand((CommandSender)player, this.plugin.text(player, string));
            "".length();
            player.setOp(llIIIlIIl[1]);
        }
        return llIIIlIIl[0];
    }

    public ActionCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }
}

