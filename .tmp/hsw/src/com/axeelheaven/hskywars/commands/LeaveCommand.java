/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class LeaveCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lllllllII;

    private static boolean llIIIlIIlII(int n) {
        return n == 0;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lllllllII[2], (String)string);
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (LeaveCommand.llIIIlIIlII(commandSender instanceof Player)) {
            return lllllllII[0];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (LeaveCommand.llIIIlIIlIl(hData.getObject(DataType.ARENA))) {
            ((Arena)hData.getObject(DataType.ARENA)).removePlayer(player);
            "".length();
        }
        return lllllllII[1];
    }

    public LeaveCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    static {
        LeaveCommand.llIIIlIIIll();
    }

    private static void llIIIlIIIll() {
        lllllllII = new int[3];
        LeaveCommand.lllllllII[0] = " ".length();
        LeaveCommand.lllllllII[1] = (123 + 111 - 33 + 37 ^ 6 + 142 - 72 + 88) & (0x6D ^ 0x6A ^ (0x40 ^ 0xD) ^ -" ".length());
        LeaveCommand.lllllllII[2] = 0xAA ^ 0x9F ^ (0x6A ^ 0x79);
    }

    private static boolean llIIIlIIlIl(Object object) {
        return object != null;
    }
}

