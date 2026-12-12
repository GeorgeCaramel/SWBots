/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.chat.ClickEvent$Action
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.FancyMessage;
import com.axeelheaven.hskywars.util.xseries.XSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.md_5.bungee.api.chat.ClickEvent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class RoomCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lllIIlIII;
    private static final /* synthetic */ int[] lllIlIllI;

    private static boolean lIllIlllIlI(Object object) {
        return object != null;
    }

    private static boolean lIllIlllIIl(int n) {
        return n != 0;
    }

    private static String lIlIlllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIlIllI[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIlIllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static int lIllIllIllI(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string2, String[] stringArray) {
        if (RoomCommand.lIllIllIlll(commandSender instanceof Player)) {
            if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[0])) {
                commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[1]]));
                commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[0]]));
                return lllIlIllI[0];
            }
            String string3 = stringArray[lllIlIllI[1]].toLowerCase();
            int n = lllIlIllI[2];
            switch (string3.hashCode()) {
                case 96417: {
                    if (!RoomCommand.lIllIlllIIl(string3.equals(lllIIlIII[lllIlIllI[3]]) ? 1 : 0)) break;
                    n = lllIlIllI[1];
                    "".length();
                    if (((0xAC ^ 0x9D) & ~(0xF6 ^ 0xC7)) == 0) break;
                    return ((0xD4 ^ 0x9A) & ~(4 ^ 0x4A)) != 0;
                }
                case -934610812: {
                    if (!RoomCommand.lIllIlllIIl(string3.equals(lllIIlIII[lllIlIllI[4]]) ? 1 : 0)) break;
                    n = lllIlIllI[0];
                }
            }
            switch (n) {
                case 0: {
                    if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[4])) {
                        commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[5]]));
                        "".length();
                        if ("  ".length() > " ".length()) break;
                        return ((0x4D ^ 0x4B) & ~(0x63 ^ 0x65)) != 0;
                    }
                    if (RoomCommand.lIllIllIlll(this.plugin.getUtil().isNumeric(stringArray[lllIlIllI[3]]) ? 1 : 0)) {
                        commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[6]]));
                        "".length();
                        if ((1 + 12 - 6 + 132 ^ 132 + 9 - 42 + 44) == (0x13 ^ 0x7D ^ (0x29 ^ 0x43))) break;
                        return ((0xDE ^ 0xAF ^ (0x88 ^ 0xC4)) & (144 + 54 - 193 + 149 ^ 83 + 161 - 84 + 7 ^ -" ".length())) != 0;
                    }
                    if (RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[7]]) ? 1 : 0)) {
                        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
                        while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                            Player player = (Player)iterator.next();
                            HData hData = this.plugin.getGameManager().getData(player);
                            hData.addInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                            "".length();
                            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[8]]).replace(lllIIlIII[lllIlIllI[9]], stringArray[lllIlIllI[3]])));
                            "".length();
                            if ((0x94 ^ 0x90) > -" ".length()) continue;
                            return ((2 ^ 0x31) & ~(0xA5 ^ 0x96)) != 0;
                        }
                        "".length();
                        if (((0x29 ^ 0x63) & ~(0xEC ^ 0xA6)) != 0) {
                            return ((0x3D ^ 0) & ~(0x42 ^ 0x7F)) != 0;
                        }
                    } else {
                        Player player = Bukkit.getPlayer((String)stringArray[lllIlIllI[0]]);
                        if (!RoomCommand.lIllIlllIlI(player) || RoomCommand.lIllIllIlll(player.isOnline() ? 1 : 0)) {
                            commandSender.sendMessage(this.plugin.text(lllIIlIII[lllIlIllI[10]]));
                            "".length();
                            if (-(6 + 101 - 36 + 64 ^ 48 + 124 - 83 + 42) < 0) break;
                            return ((0x24 ^ 2 ^ (0xE7 ^ 0x9D)) & (0xEA ^ 0xA1 ^ (0x9E ^ 0x89) ^ -" ".length())) != 0;
                        }
                        HData hData = this.plugin.getGameManager().getData(player);
                        hData.addInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                        "".length();
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[11]]).replace(lllIIlIII[lllIlIllI[12]], stringArray[lllIlIllI[3]])));
                    }
                    commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[13]]));
                    "".length();
                    if (((0x34 ^ 0x30) & ~(1 ^ 5)) == 0) break;
                    return ((2 ^ 0x25) & ~(0x91 ^ 0xB6)) != 0;
                }
                case 1: {
                    if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[4])) {
                        commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[14]]));
                        "".length();
                        if ((0xA ^ 0xE) > 0) break;
                        return ((3 ^ 0x4B) & ~(0x5A ^ 0x12)) != 0;
                    }
                    if (RoomCommand.lIllIllIlll(this.plugin.getUtil().isNumeric(stringArray[lllIlIllI[3]]) ? 1 : 0)) {
                        commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[15]]));
                        "".length();
                        if (-"  ".length() < 0) break;
                        return ((0x2D ^ 0x7C ^ (0x6E ^ 0x77)) & (0x52 ^ 0x77 ^ (0x30 ^ 0x5D) ^ -" ".length())) != 0;
                    }
                    if (RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[16]]) ? 1 : 0)) {
                        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
                        while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                            Player player = (Player)iterator.next();
                            HData hData = this.plugin.getGameManager().getData(player);
                            hData.removeInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                            "".length();
                            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[17]]).replace(lllIIlIII[lllIlIllI[18]], stringArray[lllIlIllI[3]])));
                            "".length();
                            if (-"   ".length() < 0) continue;
                            return ((0x58 ^ 0x2F ^ (0x21 ^ 0x7D)) & (0x13 ^ 0x4D ^ (0x7D ^ 8) ^ -" ".length())) != 0;
                        }
                        "".length();
                        if (((0x50 ^ 0x4A) & ~(0xBA ^ 0xA0)) != 0) {
                            return ((0xAD ^ 0x91) & ~(0x9B ^ 0xA7)) != 0;
                        }
                    } else {
                        Player player = Bukkit.getPlayer((String)stringArray[lllIlIllI[0]]);
                        if (!RoomCommand.lIllIlllIlI(player) || RoomCommand.lIllIllIlll(player.isOnline() ? 1 : 0)) {
                            commandSender.sendMessage(this.plugin.text(lllIIlIII[lllIlIllI[19]]));
                            "".length();
                            if ((0x48 ^ 0x4C) > " ".length()) break;
                            return ((0x99 ^ 0xBE) & ~(0xA9 ^ 0x8E)) != 0;
                        }
                        HData hData = this.plugin.getGameManager().getData(player);
                        hData.removeInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                        "".length();
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[20]]).replace(lllIIlIII[lllIlIllI[21]], stringArray[lllIlIllI[3]])));
                    }
                    commandSender.sendMessage(this.c(lllIIlIII[lllIlIllI[22]]));
                }
            }
            return lllIlIllI[0];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[0])) {
            this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(lllIIlIII[lllIlIllI[23]]).forEach(string -> player.sendMessage(this.plugin.text(player, (String)string)));
            return lllIlIllI[0];
        }
        String string4 = stringArray[lllIlIllI[1]].toLowerCase();
        int n = lllIlIllI[2];
        switch (string4.hashCode()) {
            case -852067812: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[24]]) ? 1 : 0)) break;
                n = lllIlIllI[1];
                "".length();
                if (((0x3F ^ 0x31 ^ (0x12 ^ 0x30)) & (0 ^ 0x21 ^ (0x66 ^ 0x6B) ^ -" ".length())) == 0) break;
                return ((0xDB ^ 0xB5 ^ (0x91 ^ 0xC1)) & (0x2D ^ 0x11 ^ "  ".length() ^ -" ".length())) != 0;
            }
            case 111426262: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[25]]) ? 1 : 0)) break;
                n = lllIlIllI[0];
                "".length();
                if (-" ".length() == -" ".length()) break;
                return ((0x36 ^ 0x71) & ~(0x53 ^ 0x14)) != 0;
            }
            case 97295: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[26]]) ? 1 : 0)) break;
                n = lllIlIllI[3];
                "".length();
                if ((0x2E ^ 0x2A) == (0x59 ^ 0x5D)) break;
                return ((0x10 ^ 0x5D) & ~(0x35 ^ 0x78)) != 0;
            }
            case 3267882: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[27]]) ? 1 : 0)) break;
                n = lllIlIllI[4];
                "".length();
                if ("  ".length() >= ((8 ^ 0x21) & ~(0x65 ^ 0x4C))) break;
                return ((0xF3 ^ 0xAF) & ~(0xF0 ^ 0xAC)) != 0;
            }
            case 96417: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[28]]) ? 1 : 0)) break;
                n = lllIlIllI[5];
                "".length();
                if (null == null) break;
                return ((0x8C ^ 0xB2) & ~(0x3A ^ 4)) != 0;
            }
            case -934610812: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[29]]) ? 1 : 0)) break;
                n = lllIlIllI[6];
                "".length();
                if ((0x58 ^ 9 ^ (0x60 ^ 0x35)) >= -" ".length()) break;
                return ((158 + 156 - 267 + 166 ^ 52 + 114 - 148 + 138) & (69 + 85 - 22 + 75 ^ 79 + 112 - 181 + 124 ^ -" ".length())) != 0;
            }
            case -1352294148: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[30]]) ? 1 : 0)) break;
                n = lllIlIllI[7];
                "".length();
                if (-"  ".length() < 0) break;
                return ((174 + 174 - 174 + 6 ^ 64 + 4 - -66 + 19) & (0x1A ^ 0x36 ^ " ".length() ^ -" ".length())) != 0;
            }
            case -1653850041: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[31]]) ? 1 : 0)) break;
                n = lllIlIllI[8];
                "".length();
                if ("   ".length() <= (0xA8 ^ 0xAC)) break;
                return ((0x22 ^ 0x7B) & ~(0x20 ^ 0x79)) != 0;
            }
            case 3797: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[32]]) ? 1 : 0)) break;
                n = lllIlIllI[9];
                "".length();
                if (((0xDD ^ 0x91) & ~(0xE5 ^ 0xA9)) > -" ".length()) break;
                return ((0xFC ^ 0x9C) & ~(0xDE ^ 0xBE)) != 0;
            }
            case -1354792126: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[33]]) ? 1 : 0)) break;
                n = lllIlIllI[10];
                "".length();
                if (null == null) break;
                return ((3 ^ 0x47) & ~(0 ^ 0x44)) != 0;
            }
            case 1434631203: {
                if (!RoomCommand.lIllIlllIIl(string4.equals(lllIIlIII[lllIlIllI[34]]) ? 1 : 0)) break;
                n = lllIlIllI[11];
            }
        }
        switch (n) {
            case 0: {
                if (RoomCommand.lIllIllIlll(this.plugin.getRoomManager().getRooms().containsKey(player) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[35]])));
                    "".length();
                    if ((0xA1 ^ 0xA5) > ("  ".length() & ~"  ".length())) break;
                    return ((0x91 ^ 0x88) & ~(0x54 ^ 0x4D)) != 0;
                }
                Arena arena = this.plugin.getRoomManager().getRooms().get(player);
                if (RoomCommand.lIllIlllIIl(arena.isWhitelist() ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[36]])));
                    "".length();
                    if ("  ".length() >= "  ".length()) break;
                    return ((73 + 65 - -25 + 4 ^ 142 + 75 - 129 + 63) & (0xAB ^ 0xA0 ^ (0x50 ^ 0x6B) ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIIl(this.plugin.getRoomManager().getCooldown().containsKey(player) ? 1 : 0) && RoomCommand.lIllIllllll(RoomCommand.lIllIllIllI(System.currentTimeMillis(), this.plugin.getRoomManager().getCooldown().get(player)))) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[37]]).replace(lllIIlIII[lllIlIllI[38]], this.plugin.getUtil().formatted((int)(this.plugin.getRoomManager().getCooldown().get(player) - System.currentTimeMillis()) / lllIlIllI[39], hData.getString(DataType.LANG))).replace(lllIIlIII[lllIlIllI[40]], this.plugin.getUtil().formatMilisecondsToSeconds(Math.max(this.plugin.getRoomManager().getCooldown().get(player) - System.currentTimeMillis(), 0L)))));
                    "".length();
                    if ((77 + 44 - 120 + 154 ^ 41 + 134 - 132 + 115) != 0) break;
                    return ((0x49 ^ 0x16 ^ (0x35 ^ 0x49)) & (0x78 ^ 0xA ^ (0x3D ^ 0x6C) ^ -" ".length())) != 0;
                }
                this.plugin.getRoomManager().getCooldown().put(player, System.currentTimeMillis() + 60000L);
                "".length();
                this.plugin.getGameManager().getSpawn().getWorld().getPlayers().forEach(player2 -> this.plugin.getMessages(this.plugin.getGameManager().getData((Player)player2).getString(DataType.LANG)).getStringList(lllIIlIII[lllIlIllI[94]]).forEach(string -> new FancyMessage(this.plugin.text((Player)player2, string.replace(lllIIlIII[lllIlIllI[95]], player.getName()))).click(ClickEvent.Action.RUN_COMMAND, String.valueOf(new StringBuilder().append(lllIIlIII[lllIlIllI[96]]).append(player.getName()))).build().send((Player)player2)));
                "".length();
                if (" ".length() >= -" ".length()) break;
                return ((6 ^ 0x50) & ~(0x54 ^ 2)) != 0;
            }
            case 1: 
            case 2: {
                String string5;
                if (RoomCommand.lIllIllIlll(this.plugin.getRoomManager().getRooms().containsKey(player) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[41]])));
                    "".length();
                    if (((0x43 ^ 0x47 ^ (0x26 ^ 5)) & (0xC4 ^ 0xAD ^ (0x19 ^ 0x57) ^ -" ".length())) <= 0) break;
                    return ((190 + 52 - 207 + 209 ^ 94 + 143 - 188 + 113) & (160 + 163 - 176 + 55 ^ 85 + 0 - 28 + 99 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[3])) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[42]]));
                    "".length();
                    if (-"   ".length() < 0) break;
                    return ((0x20 ^ 3) & ~(0x4E ^ 0x6D)) != 0;
                }
                Arena arena = this.plugin.getRoomManager().getRooms().get(player);
                String string6 = null;
                Iterator<String> iterator = arena.getBanned().iterator();
                while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                    string5 = iterator.next();
                    if (RoomCommand.lIllIlllIIl(string5.equalsIgnoreCase(stringArray[lllIlIllI[0]]) ? 1 : 0)) {
                        string6 = string5;
                        "".length();
                        if (null == null) break;
                        return ((0x24 ^ 0x41 ^ (0xC6 ^ 0x99)) & (0x50 ^ 0x66 ^ (0x20 ^ 0x2C) ^ -" ".length())) != 0;
                    }
                    "".length();
                    if (null == null) continue;
                    return ((0xFB ^ 0xAB ^ (0x4D ^ 0x45)) & (181 + 57 - 71 + 71 ^ 31 + 50 - 20 + 121 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIlllIIIIII(string6)) {
                    string6 = stringArray[lllIlIllI[0]];
                }
                if (RoomCommand.lIllIllIlll(arena.getBanned().contains(string6) ? 1 : 0)) {
                    arena.getBanned().add(stringArray[lllIlIllI[0]]);
                    "".length();
                    iterator = arena.getCached().iterator();
                    while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                        string5 = (Player)iterator.next();
                        if (RoomCommand.lIllIlllIIl(string5.getName().equalsIgnoreCase(stringArray[lllIlIllI[0]]) ? 1 : 0)) {
                            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[43]])));
                            arena.removePlayer((Player)string5);
                            "".length();
                            "".length();
                            if (null == null) break;
                            return ((0x5D ^ 0 ^ (0x7B ^ 0x67)) & (106 + 220 - 281 + 200 ^ 43 + 42 - -13 + 82 ^ -" ".length())) != 0;
                        }
                        "".length();
                        if (-"   ".length() < 0) continue;
                        return ((101 + 171 - 185 + 161 ^ 146 + 29 - 89 + 86) & (0x7A ^ 0x4F ^ (0xCE ^ 0xAF) ^ -" ".length())) != 0;
                    }
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[44]]).replace(lllIIlIII[lllIlIllI[45]], string6)));
                    "".length();
                    if ((0x24 ^ 0x21) != 0) break;
                    return (" ".length() & ~" ".length()) != 0;
                }
                arena.getBanned().remove(string6);
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[46]]).replace(lllIIlIII[lllIlIllI[47]], string6)));
                "".length();
                if (" ".length() > -" ".length()) break;
                return ((0xA9 ^ 0xC2 ^ (0x23 ^ 0x54)) & (95 + 94 - 140 + 99 ^ 15 + 53 - 32 + 100 ^ -" ".length())) != 0;
            }
            case 3: {
                String string7;
                Object object;
                if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[3])) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[48]]));
                    "".length();
                    if (null == null) break;
                    return ((0x22 ^ 0x7F) & ~(0x18 ^ 0x45)) != 0;
                }
                Object object2 = null;
                Iterator<Object> iterator = this.plugin.getRoomManager().getRooms().keySet().iterator();
                while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                    object = iterator.next();
                    if (RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(object.getName()) ? 1 : 0)) {
                        object2 = this.plugin.getRoomManager().getRooms().get(object);
                        "".length();
                        if (((0x25 ^ 0x75 ^ (0x10 ^ 0x22)) & (0xD5 ^ 0xAB ^ (0x24 ^ 0x38) ^ -" ".length())) >= 0) break;
                        return ((0xEB ^ 0xB5 ^ (0x53 ^ 5)) & (0x3C ^ 0x7F ^ (0xCB ^ 0x80) ^ -" ".length())) != 0;
                    }
                    "".length();
                    if ("  ".length() >= "  ".length()) continue;
                    return ((150 + 105 - 129 + 98 ^ 115 + 96 - 108 + 25) & (0xFA ^ 0xC3 ^ (0x34 ^ 0x6D) ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIlllIIIIII(object2)) {
                    iterator = this.plugin.getRoomManager().getRooms().values().iterator();
                    while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                        object = (Arena)iterator.next();
                        if (RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(((Arena)object).getName()) ? 1 : 0)) {
                            object2 = object;
                            "".length();
                            if (-"   ".length() < 0) break;
                            return ((122 + 5 - 107 + 191 ^ 42 + 94 - 9 + 13) & (0x6A ^ 0x3F ^ (0x60 ^ 0x6A) ^ -" ".length())) != 0;
                        }
                        "".length();
                        if (" ".length() < "  ".length()) continue;
                        return ((55 + 8 - -35 + 55 ^ 53 + 22 - 19 + 73) & (0xEB ^ 0x98 ^ (0x65 ^ 0xE) ^ -" ".length())) != 0;
                    }
                }
                if (RoomCommand.lIlllIIIIII(object2)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[49]])));
                    "".length();
                    if (null == null) break;
                    return (("  ".length() ^ (0xA8 ^ 0xA2)) & (71 + 154 - 49 + 12 ^ 165 + 25 - 40 + 30 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIIl(((Arena)object2).isWhitelist() ? 1 : 0) && RoomCommand.lIllIllIlll(player.getName().equalsIgnoreCase(((Arena)object2).getOwner().getName()) ? 1 : 0)) {
                    int n2 = lllIlIllI[1];
                    object = ((Arena)object2).getWhitelisted().iterator();
                    while (RoomCommand.lIllIlllIIl(object.hasNext() ? 1 : 0)) {
                        string7 = (String)object.next();
                        if (RoomCommand.lIllIlllIIl(string7.equalsIgnoreCase(player.getName()) ? 1 : 0)) {
                            n2 = lllIlIllI[0];
                            "".length();
                            if (null == null) break;
                            return ((0xCE ^ 0xA9 ^ (0xD ^ 0x3B)) & (0x99 ^ 0xBA ^ (0xC2 ^ 0xB0) ^ -" ".length())) != 0;
                        }
                        "".length();
                        if (-" ".length() != ((160 + 215 - 141 + 16 ^ 106 + 54 - 21 + 41) & (0x31 ^ 0x73 ^ (0x8B ^ 0x87) ^ -" ".length()))) continue;
                        return ((12 + 23 - -35 + 71 ^ 55 + 85 - 91 + 124) & (41 + 158 - 143 + 108 ^ 97 + 104 - 136 + 67 ^ -" ".length())) != 0;
                    }
                    if (RoomCommand.lIllIllIlll(n2)) {
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[50]])));
                        "".length();
                        if ("   ".length() != 0) break;
                        return ((0x77 ^ 0x2F) & ~(0xFE ^ 0xA6)) != 0;
                    }
                }
                int n3 = lllIlIllI[1];
                object = ((Arena)object2).getBanned().iterator();
                while (RoomCommand.lIllIlllIIl(object.hasNext() ? 1 : 0)) {
                    string7 = (String)object.next();
                    if (RoomCommand.lIllIlllIIl(string7.equalsIgnoreCase(player.getName()) ? 1 : 0)) {
                        n3 = lllIlIllI[0];
                        "".length();
                        if ("   ".length() >= 0) break;
                        return ((0x53 ^ 0x17 ^ (0xC1 ^ 0x9E)) & (" ".length() ^ (0xA ^ 0x10) ^ -" ".length())) != 0;
                    }
                    "".length();
                    if ("   ".length() != 0) continue;
                    return ((0x78 ^ 0x25) & ~(0x4B ^ 0x16)) != 0;
                }
                if (RoomCommand.lIllIlllIIl(n3)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[51]])));
                    "".length();
                    if ((0x57 ^ 0x3D ^ (0x27 ^ 0x49)) != 0) break;
                    return ((106 + 92 - 140 + 130 ^ 89 + 31 - -1 + 29) & (0x21 ^ 0x52 ^ (0x7F ^ 0x26) ^ -" ".length())) != 0;
                }
                ((Arena)object2).addPlayer(player);
                "".length();
                "".length();
                if (" ".length() != 0) break;
                return ((115 + 41 - 3 + 85 ^ 129 + 160 - 199 + 83) & (107 + 175 - 84 + 28 ^ 127 + 69 - 176 + 141 ^ -" ".length())) != 0;
            }
            case 4: {
                if (RoomCommand.lIllIllIlll(player.hasPermission(lllIIlIII[lllIlIllI[52]]) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[53]])));
                    "".length();
                    if (" ".length() >= " ".length()) break;
                    return ((0 + 44 - 10 + 93 ^ (0xAB ^ 0xB6)) & (171 + 172 - 263 + 142 ^ 19 + 147 - 35 + 57 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[4])) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[54]]));
                    "".length();
                    if (" ".length() <= (0x95 ^ 0x80 ^ (0xD7 ^ 0xC6))) break;
                    return ((0xDA ^ 0x98 ^ (0xE8 ^ 0xAC)) & (101 + 49 - 116 + 105 ^ 40 + 72 - 55 + 84 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIllIlll(this.plugin.getUtil().isNumeric(stringArray[lllIlIllI[3]]) ? 1 : 0)) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[55]]));
                    "".length();
                    if ("  ".length() < (0x4F ^ 0x4B)) break;
                    return ((0x93 ^ 0xB1) & ~(0x6C ^ 0x4E)) != 0;
                }
                if (RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[56]]) ? 1 : 0)) {
                    Iterator iterator = Bukkit.getOnlinePlayers().iterator();
                    while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                        Player player3 = (Player)iterator.next();
                        HData hData2 = this.plugin.getGameManager().getData(player3);
                        hData2.addInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                        "".length();
                        player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData2.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[57]]).replace(lllIIlIII[lllIlIllI[58]], stringArray[lllIlIllI[3]])));
                        "".length();
                        if ("  ".length() != 0) continue;
                        return ((0x83 ^ 0xB0) & ~(0x40 ^ 0x73)) != 0;
                    }
                    "".length();
                    if (null != null) {
                        return ((72 + 39 - -58 + 61 ^ 82 + 168 - 141 + 79) & (60 + 221 - 129 + 97 ^ 92 + 40 - 78 + 109 ^ -" ".length())) != 0;
                    }
                } else {
                    Player player4 = Bukkit.getPlayer((String)stringArray[lllIlIllI[0]]);
                    if (!RoomCommand.lIllIlllIlI(player4) || RoomCommand.lIllIllIlll(player4.isOnline() ? 1 : 0)) {
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[59]])));
                        "".length();
                        if (((0x95 ^ 0x8E) & ~(0xB7 ^ 0xAC)) <= 0) break;
                        return ((0x78 ^ 0x1B) & ~(0xE0 ^ 0x83)) != 0;
                    }
                    HData hData3 = this.plugin.getGameManager().getData(player4);
                    hData3.addInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                    "".length();
                    player4.sendMessage(this.plugin.text(player4, this.plugin.getMessages(hData3.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[60]]).replace(lllIIlIII[lllIlIllI[61]], stringArray[lllIlIllI[3]])));
                }
                player.playSound(player.getLocation(), XSound.ENTITY_PLAYER_LEVELUP.parseSound(), 1.0f, 1.0f);
                "".length();
                if ("  ".length() < "   ".length()) break;
                return ((0x70 ^ 0x3F) & ~(0x15 ^ 0x5A)) != 0;
            }
            case 5: {
                if (RoomCommand.lIllIllIlll(player.hasPermission(lllIIlIII[lllIlIllI[62]]) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[63]])));
                    "".length();
                    if (-" ".length() <= 0) break;
                    return ((119 + 91 - 15 + 26 ^ 15 + 131 - 109 + 108) & (40 + 209 - 242 + 237 ^ 164 + 84 - 237 + 173 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[4])) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[64]]));
                    "".length();
                    if ("   ".length() < (71 + 28 - -29 + 18 ^ 134 + 0 - 119 + 135)) break;
                    return ((0x82 ^ 0xC0 ^ (0x59 ^ 0x4B)) & (0x22 ^ 0x70 ^ "  ".length() ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIllIlll(this.plugin.getUtil().isNumeric(stringArray[lllIlIllI[3]]) ? 1 : 0)) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[65]]));
                    "".length();
                    if ("   ".length() <= (0x47 ^ 0x43)) break;
                    return ((0xA9 ^ 0x8B) & ~(0x53 ^ 0x71)) != 0;
                }
                if (RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[66]]) ? 1 : 0)) {
                    Iterator iterator = Bukkit.getOnlinePlayers().iterator();
                    while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                        Player player5 = (Player)iterator.next();
                        HData hData4 = this.plugin.getGameManager().getData(player5);
                        hData4.removeInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                        "".length();
                        player5.sendMessage(this.plugin.text(player5, this.plugin.getMessages(hData4.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[67]]).replace(lllIIlIII[lllIlIllI[68]], stringArray[lllIlIllI[3]])));
                        "".length();
                        if ("  ".length() == "  ".length()) continue;
                        return ((0x70 ^ 0x7D) & ~(0x26 ^ 0x2B)) != 0;
                    }
                    "".length();
                    if (" ".length() < -" ".length()) {
                        return ((0x6C ^ 0x54 ^ (4 ^ 0x64)) & (0x1F ^ 0x12 ^ (0xF2 ^ 0xA7) ^ -" ".length())) != 0;
                    }
                } else {
                    Player player6 = Bukkit.getPlayer((String)stringArray[lllIlIllI[0]]);
                    if (!RoomCommand.lIllIlllIlI(player6) || RoomCommand.lIllIllIlll(player6.isOnline() ? 1 : 0)) {
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[69]])));
                        "".length();
                        if (-" ".length() == -" ".length()) break;
                        return ((163 + 215 - 333 + 178 ^ 10 + 58 - -14 + 59) & (0x6E ^ 2 ^ (0x94 ^ 0xAA) ^ -" ".length())) != 0;
                    }
                    HData hData5 = this.plugin.getGameManager().getData(player6);
                    hData5.removeInteger(DataType.PRIVATE_ROOMS, Integer.parseInt(stringArray[lllIlIllI[3]]));
                    "".length();
                    player6.sendMessage(this.plugin.text(player6, this.plugin.getMessages(hData5.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[70]]).replace(lllIIlIII[lllIlIllI[71]], stringArray[lllIlIllI[3]])));
                }
                player.playSound(player.getLocation(), XSound.ENTITY_PLAYER_LEVELUP.parseSound(), 1.0f, 1.0f);
                "".length();
                if ("   ".length() == "   ".length()) break;
                return ((0x9A ^ 0xAC) & ~(0x1F ^ 0x29)) != 0;
            }
            case 6: {
                if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[3])) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[72]]));
                    "".length();
                    if ((0xB7 ^ 0xB3) > "  ".length()) break;
                    return ((0x1D ^ 1) & ~(0x25 ^ 0x39)) != 0;
                }
                if (RoomCommand.lIllIlllIIl(this.plugin.getRoomManager().getRooms().containsKey(player) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[73]])));
                    "".length();
                    if (-" ".length() < 0) break;
                    return ((0x7C ^ 0x15 ^ (0x76 ^ 0x20)) & (0x55 ^ 0x40 ^ (0x2C ^ 6) ^ -" ".length())) != 0;
                }
                Arena arena = this.plugin.getArenaManager().getArena(stringArray[lllIlIllI[0]]);
                if (RoomCommand.lIlllIIIIII(arena)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[74]])));
                    "".length();
                    if ("  ".length() < (102 + 77 - 172 + 126 ^ 35 + 19 - 4 + 79)) break;
                    return ((60 + 23 - 77 + 185 ^ 34 + 120 - 41 + 32) & (117 + 96 - 160 + 103 ^ 131 + 171 - 257 + 133 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIII(hData.getInteger(DataType.PRIVATE_ROOMS), lllIlIllI[0])) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[75]])));
                    "".length();
                    if (((0x7B ^ 0x44) & ~(0x3A ^ 5)) == ((0x28 ^ 0x2C) & ~(0xA0 ^ 0xA4))) break;
                    return ((0xB3 ^ 0x84) & ~(0x67 ^ 0x50)) != 0;
                }
                Arena arena2 = new Arena(this.plugin, player, arena);
                this.plugin.getRoomManager().copyWorld(arena2.getName(), arena.getName());
                this.plugin.getRoomManager().getRooms().put(player, arena2.load());
                "".length();
                hData.removeInteger(DataType.PRIVATE_ROOMS, lllIlIllI[0]);
                "".length();
                new FancyMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[76]]))).click(ClickEvent.Action.RUN_COMMAND, lllIIlIII[lllIlIllI[77]]).build().send(player);
                "".length();
                if (((0x76 ^ 0x4B ^ (0x49 ^ 0x56)) & (110 + 15 - 43 + 48 ^ 60 + 81 - 83 + 102 ^ -" ".length())) >= 0) break;
                return ((0x47 ^ 0x62 ^ (0xD4 ^ 0xA3)) & (202 + 63 - 145 + 106 ^ 63 + 118 - 98 + 93 ^ -" ".length())) != 0;
            }
            case 7: 
            case 8: {
                if (RoomCommand.lIllIllIlll(this.plugin.getRoomManager().getRooms().containsKey(player) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[78]])));
                    "".length();
                    if (" ".length() >= 0) break;
                    return ((48 + 65 - 84 + 105 ^ 51 + 110 - 46 + 21) & (80 + 141 - 158 + 123 ^ 107 + 87 - 102 + 88 ^ -" ".length())) != 0;
                }
                if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[3])) {
                    player.sendMessage(this.c(lllIIlIII[lllIlIllI[79]]));
                    "".length();
                    if (-(0x30 ^ 0x35) < 0) break;
                    return ((0xA4 ^ 0x9E) & ~(0x74 ^ 0x4E)) != 0;
                }
                Arena arena = this.plugin.getRoomManager().getRooms().get(player);
                if (!RoomCommand.lIllIllIlll(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[80]]) ? 1 : 0) || RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[81]]) ? 1 : 0)) {
                    String string8;
                    boolean bl;
                    if (RoomCommand.lIllIllIlll(arena.isWhitelist() ? 1 : 0)) {
                        bl = lllIlIllI[0];
                        "".length();
                        if (((0x17 ^ 0x74 ^ " ".length()) & (0x9C ^ 0x81 ^ 96 + 57 - 65 + 39 ^ -" ".length())) < 0) {
                            return ((164 + 32 - -22 + 34 ^ 156 + 39 - 128 + 116) & (22 + 26 - -37 + 136 ^ 107 + 98 - 187 + 132 ^ -" ".length())) != 0;
                        }
                    } else {
                        bl = lllIlIllI[1];
                    }
                    arena.setWhitelist(bl);
                    HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
                    if (RoomCommand.lIllIlllIIl(arena.isWhitelist() ? 1 : 0)) {
                        string8 = lllIIlIII[lllIlIllI[82]];
                        "".length();
                        if (" ".length() != " ".length()) {
                            return ((0x6F ^ 0xE) & ~(0xF7 ^ 0x96)) != 0;
                        }
                    } else {
                        string8 = lllIIlIII[lllIlIllI[83]];
                    }
                    player.sendMessage(this.plugin.text(player, hConfiguration.getString(string8)));
                    "".length();
                    if ("   ".length() >= "  ".length()) break;
                    return ((0x1A ^ 0x20) & ~(0x24 ^ 0x1E)) != 0;
                }
                if (!RoomCommand.lIllIllIlll(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[84]]) ? 1 : 0) || RoomCommand.lIllIlllIIl(stringArray[lllIlIllI[0]].equalsIgnoreCase(lllIIlIII[lllIlIllI[85]]) ? 1 : 0)) {
                    String string9;
                    if (RoomCommand.lIllIlllIII(stringArray.length, lllIlIllI[4])) {
                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lllIIlIII[lllIlIllI[86]]).append(stringArray[lllIlIllI[0]].toLowerCase()).append(lllIIlIII[lllIlIllI[87]]))));
                        "".length();
                        if (null == null) break;
                        return ((0xAD ^ 0xA4) & ~(0x8C ^ 0x85)) != 0;
                    }
                    String string10 = null;
                    Iterator<String> iterator = arena.getWhitelisted().iterator();
                    while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                        string9 = iterator.next();
                        if (RoomCommand.lIllIlllIIl(string9.equalsIgnoreCase(stringArray[lllIlIllI[3]]) ? 1 : 0)) {
                            string10 = string9;
                            "".length();
                            if (-" ".length() <= "   ".length()) break;
                            return ((0 ^ 0x36) & ~(0x6F ^ 0x59)) != 0;
                        }
                        "".length();
                        if (((23 + 31 - -73 + 21 ^ 100 + 111 - 112 + 42) & (12 + 10 - 3 + 121 ^ 72 + 40 - 0 + 37 ^ -" ".length())) >= -" ".length()) continue;
                        return ((146 + 132 - 272 + 199 ^ 4 + 87 - 80 + 119) & (91 + 93 - 16 + 73 ^ 42 + 17 - -29 + 102 ^ -" ".length())) != 0;
                    }
                    if (RoomCommand.lIllIlllIlI(string10)) {
                        iterator = arena.getCached().iterator();
                        while (RoomCommand.lIllIlllIIl(iterator.hasNext() ? 1 : 0)) {
                            string9 = (Player)iterator.next();
                            if (RoomCommand.lIllIlllIIl(string9.getName().equalsIgnoreCase(string10) ? 1 : 0)) {
                                arena.removePlayer((Player)string9);
                                "".length();
                                "".length();
                                if ("   ".length() > -" ".length()) break;
                                return ((0x67 ^ 0x40) & ~(0x3F ^ 0x18)) != 0;
                            }
                            "".length();
                            if ("  ".length() != 0) continue;
                            return ((0x3D ^ 0x77) & ~(0x4D ^ 7)) != 0;
                        }
                        arena.getWhitelisted().remove(string10);
                        "".length();
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[88]]).replace(lllIIlIII[lllIlIllI[89]], string10)));
                        "".length();
                        if (" ".length() > (0 ^ 4)) {
                            return ((0x19 ^ 0x52) & ~(0xE5 ^ 0xAE)) != 0;
                        }
                    } else {
                        arena.getWhitelisted().add(stringArray[lllIlIllI[3]]);
                        "".length();
                        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIlIII[lllIlIllI[90]]).replace(lllIIlIII[lllIlIllI[91]], stringArray[lllIlIllI[3]])));
                    }
                    "".length();
                    if ("   ".length() != 0) break;
                    return ((0x62 ^ 0x6C ^ (0x6D ^ 0x45)) & (0xC6 ^ 0xAD ^ (0xC5 ^ 0x88) ^ -" ".length())) != 0;
                }
                player.sendMessage(this.c(lllIIlIII[lllIlIllI[92]]));
                "".length();
                if (null == null) break;
                return ((8 ^ 0x5D) & ~(0x70 ^ 0x25)) != 0;
            }
            case 9: 
            case 10: {
                "".length();
                if ((69 + 100 - 118 + 104 ^ 30 + 29 - -29 + 71) >= 0) break;
                return ((1 ^ 0x1B ^ (0x3C ^ 0x1E)) & (0x5C ^ 0x4A ^ (0x5A ^ 0x74) ^ -" ".length())) != 0;
            }
            default: {
                this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(lllIIlIII[lllIlIllI[93]]).forEach(string -> player.sendMessage(this.plugin.text(player, (String)string)));
            }
        }
        return lllIlIllI[1];
    }

    private static String lIlIlllIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIlIllI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIlIllI[1];
        while (RoomCommand.lIllIlllIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-"  ".length() <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIlllIIIIII(Object object) {
        return object == null;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lllIlIllI[40], (String)string);
    }

    private static void lIllIIlllIl() {
        lllIIlIII = new String[lllIlIllI[97]];
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[1]] = RoomCommand.lIlIlllIIII("fWEPM6k5zpN/7a3cTApJAM/qUErWWQ99d4CBsjK8kHzf+WVP+b+jmQ==", "yjDZc");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[0]] = RoomCommand.lIlIlllIIIl("YzJrPBYqPDduCyA8KzgcZW0qLxQgfiUiFXtxeC8UKiQqOkc=", "EQDNy");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[3]] = RoomCommand.lIlIlllIIIl("JiUQ", "GAtaH");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[4]] = RoomCommand.lIlIlllIIII("xNG5NyFuGWU=", "xiGBN");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[5]] = RoomCommand.lIlIlllIIlI("oqsykQtBSUrGwHTSFC9xAjOLlkUfQqc2UzmlqDi24Fb6b5CKnotMFA==", "QHbJK");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[6]] = RoomCommand.lIlIlllIIIl("YAxrKh8pAjd4ESILZGQeJwIhdxEqA3p4TCcCKy0eMlE=", "FoDXp");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[7]] = RoomCommand.lIlIlllIIIl("Mio/", "SFSXD");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[8]] = RoomCommand.lIlIlllIIII("EbW6mxpBa4dk+UArKKNO7RTaMgJV9Bmy", "MIMhr");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[9]] = RoomCommand.lIlIlllIIIl("TysmKwkAZw==", "sYIDd");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[10]] = RoomCommand.lIlIlllIIIl("SCQkKiFONxwjPQs1UCs3TikfNmQNKB4sIQ0zFSZq", "nGpBD");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[11]] = RoomCommand.lIlIlllIIlI("hpiSTkmHpoq1r0aajBFQm9ZTM9q9MeMx", "mCFgF");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[12]] = RoomCommand.lIlIlllIIII("bkG8uMFEnWk=", "HjFSn");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[13]] = RoomCommand.lIlIlllIIII("JWk0e6YuQSI0D+8GmAtacvZofpOZQyAtyj3lCy70922BSf9p+UBF5A==", "rrgVo");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[14]] = RoomCommand.lIlIlllIIlI("AoZgcIVdX8kdtYCh8/6Cs5vQ1wbD7qdQCowFIv+pxnCWknJyz8CJyA==", "eqbUZ");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[15]] = RoomCommand.lIlIlllIIII("SMeA/KURRekX0dIuUOGHrc81HvgJOXNEh5Zpr33CYWY7wbR0Kf6zyg==", "dOhBQ");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[16]] = RoomCommand.lIlIlllIIlI("jMP4/8aiVBc=", "RQSOn");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[17]] = RoomCommand.lIlIlllIIIl("IC0wAi8qLTBfPCInLgJgPy0uHjgo", "MHCqN");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[18]] = RoomCommand.lIlIlllIIlI("v23churc/Bg=", "BsEdA");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[19]] = RoomCommand.lIlIlllIIIl("aDcTABZuJCsJCismZwEAbjooHFMtOykGFi0gIgxd", "NTGhs");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[20]] = RoomCommand.lIlIlllIIlI("H2qpU0h4UaTdO04jZeeWGs6QAvup58OO", "wPxdR");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[21]] = RoomCommand.lIlIlllIIlI("qFhx/kXNENU=", "KQGpf");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[22]] = RoomCommand.lIlIlllIIlI("VdQsbDxJKdIHPPn9CDB6Wbdnn5WP2vavrobBMw8FuY+c8oc4AFcPww==", "yKcZE");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[23]] = RoomCommand.lIlIlllIIIl("FSoLBCUfKgtZNhcgFQRqECoUBw==", "xOxwD");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[24]] = RoomCommand.lIlIlllIIlI("hSblDntA3Pk=", "RohOM");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[25]] = RoomCommand.lIlIlllIIII("EWNu0hlIWgQ=", "xUEAW");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[26]] = RoomCommand.lIlIlllIIIl("NwwE", "UmjAl");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[27]] = RoomCommand.lIlIlllIIIl("AD0zKA==", "jRZFe");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[28]] = RoomCommand.lIlIlllIIIl("FC4Q", "uJtrL");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[29]] = RoomCommand.lIlIlllIIlI("TVZUG0R1Cm4=", "UDxSL");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[30]] = RoomCommand.lIlIlllIIlI("Qdt1wO3qc5w=", "UxKZB");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[31]] = RoomCommand.lIlIlllIIIl("DT4NAiYWPxcC", "zVdvC");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[32]] = RoomCommand.lIlIlllIIIl("OS4=", "NBoig");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[33]] = RoomCommand.lIlIlllIIIl("LygsDBAr", "LGBjy");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[34]] = RoomCommand.lIlIlllIIII("TULxzpR/mQynVnzo0FygLA==", "OtWxR");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[35]] = RoomCommand.lIlIlllIIII("24gZGe+nf3mC15cVyHgaU/s3eEtTVYIhmb2i+l1CIO4=", "ppAIv");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[36]] = RoomCommand.lIlIlllIIIl("GScxKzcTJzF2JBstLyt4FSwsLTgXJx0vOg==", "tBBXV");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[37]] = RoomCommand.lIlIlllIIIl("LhQeOjQkFB5nJyweADp7Ih8DPDsgFDIqOiwdCSYiLQ==", "CqmIU");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[38]] = RoomCommand.lIlIlllIIIl("VxEtLDM0AyszOwoReg==", "keDAV");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[40]] = RoomCommand.lIlIlllIIII("z39JI4E8JBI=", "xAzTe");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[41]] = RoomCommand.lIlIlllIIlI("Fp9KZkVt6KclNWzQqYeEjHaTDv/lGspwg9ZWZZXvhGA=", "nLizH");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[42]] = RoomCommand.lIlIlllIIlI("3LoHOgdrRvPJOUJMcBTpFnmcUnIRBlAQ", "SlpoH");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[43]] = RoomCommand.lIlIlllIIII("cHF804idxtNTZqsXL9O6TqzwksdXUJnRtUUcqVnTnGU=", "emwjX");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[44]] = RoomCommand.lIlIlllIIlI("ycbIbz+4D09KN8rdjldk0W/qrCBy0yDT", "JVToF");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[45]] = RoomCommand.lIlIlllIIlI("sKFFoWCcn+Q=", "gvXjs");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[46]] = RoomCommand.lIlIlllIIII("6tSizKkoq19L2AFUaB6Oqipz3zNFxM76", "UsWpT");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[47]] = RoomCommand.lIlIlllIIII("XEDRnEGy+j4=", "vVLWb");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[48]] = RoomCommand.lIlIlllIIIl("ZyBiNDkuLj5mPC4qI2ZqLyIgI2g=", "ACMFV");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[49]] = RoomCommand.lIlIlllIIlI("KFEKdzaE3NZlmEOclriWRZjzLDZEoATQcSD3/BaJJiY=", "tVKqE");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[50]] = RoomCommand.lIlIlllIIIl("PBwRHTg2HBFAKz4WDx13PxYWMS49", "QybnY");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[51]] = RoomCommand.lIlIlllIIII("gsQuj3D7/4X8lOqKWUsmp+8GjOb5A4d1lzUSo+oU1oI=", "mNsGJ");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[52]] = RoomCommand.lIlIlllIIII("sY324MqR0iwoYTpM6XYhV5E9uqFY6Z0l", "uwyRa");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[53]] = RoomCommand.lIlIlllIIIl("OhAyGSYwEDJENzIHLAM0JBwuBDR5Fi4HKjYbJRk=", "WuAjG");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[54]] = RoomCommand.lIlIlllIIlI("pQseFWJOBuV3QQ4NofJhH1eT2F+DZEikPLFqxXYL+IY+4PaJGQbr4Q==", "KxxuI");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[55]] = RoomCommand.lIlIlllIIlI("q/dqfhKj1GoDsewHKCeoRqF3qCx79zRIYKEt1YgH4I/EjaV8kXD9lw==", "wTvFW");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[56]] = RoomCommand.lIlIlllIIIl("Fg8a", "wcvfw");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[57]] = RoomCommand.lIlIlllIIlI("hCaXw/QTp2rVpsf+BZEDn33ptlFwupQs", "pwVkr");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[58]] = RoomCommand.lIlIlllIIIl("chYOAxU9Wg==", "Ndalx");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[59]] = RoomCommand.lIlIlllIIIl("PwYgGjA1BiBHIz0MPhp/PAwMBj8+Cj0M", "RcSiQ");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[60]] = RoomCommand.lIlIlllIIIl("HScSHiQXJxJDNx8tDB5rESYFCCE=", "pBamE");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[61]] = RoomCommand.lIlIlllIIlI("tSj1Zl34HnY=", "eWLOZ");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[62]] = RoomCommand.lIlIlllIIlI("97+ntYKkU0EwBROPRa+MfrEgW+7wCXK2", "zQKzR");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[63]] = RoomCommand.lIlIlllIIlI("U/OrKbjBIb367qfrVL7YOxeoYlWVtNFWcact6Xv72qs=", "usfWE");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[64]] = RoomCommand.lIlIlllIIII("jFxeCXwpHgt7ztfE3SnJfLiwKlohicOiQ9+G/jYeuzuJPLV+oPie0w==", "ZeIpG");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[65]] = RoomCommand.lIlIlllIIIl("RDFaOiwNPwZoMQc/Gj4mQm4bKS4HfRQkL1xySSkuDScbPH0=", "bRuHC");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[66]] = RoomCommand.lIlIlllIIIl("JjkF", "GUias");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[67]] = RoomCommand.lIlIlllIIlI("Zm1dz6B1ftj9mf6CKy1BfBcQiyK0yNU+", "gbUkU");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[68]] = RoomCommand.lIlIlllIIIl("SzkFBSkEdQ==", "wKjjD");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[69]] = RoomCommand.lIlIlllIIIl("PBcxHRE2FzFAAj4dLx1ePx0dAR49GywL", "QrBnp");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[70]] = RoomCommand.lIlIlllIIIl("PB0UPAM2HRRhED4XCjxMIx0KIBQ0", "QxgOb");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[71]] = RoomCommand.lIlIlllIIIl("SxMOHh8EXw==", "waaqr");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[72]] = RoomCommand.lIlIlllIIII("x/S11RxxNb7l9/6u3k0ZEAWxose8WRS1", "AuMkR");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[73]] = RoomCommand.lIlIlllIIII("lvqjLh3ygjBDTT6tVQq04UJqKE2YfYKZ55BlQdUk5mw=", "MsqUy");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[74]] = RoomCommand.lIlIlllIIII("C7QcKDidLw6o4uBrIc5kUTr+pRmsdNSB", "ibZND");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[75]] = RoomCommand.lIlIlllIIIl("HxQmMQwVFCZsHx0eODFDFh47NjIaECMn", "rqUBm");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[76]] = RoomCommand.lIlIlllIIlI("jFsoZlduOytNIm+5QgkXzoQA7UxLMao0", "dxmFP");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[77]] = RoomCommand.lIlIlllIIII("cBcbEXF9Dp698kFss3fThA==", "fLMMq");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[78]] = RoomCommand.lIlIlllIIII("xKymAqh/5BQWSV2LtVGsaS4kWPh1l1SBoMaLD6rARkY=", "VqzLM");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[79]] = RoomCommand.lIlIlllIIIl("UTleBCcYNwJWPx8zBRMkHikFVnQYNF4ZLhF1EBIsWCgUGycBP08=", "wZqvH");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[80]] = RoomCommand.lIlIlllIIII("1gjJsOnGthY=", "NZuCB");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[81]] = RoomCommand.lIlIlllIIIl("ADwn", "oZARu");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[82]] = RoomCommand.lIlIlllIIIl("AzYiMhUJNiJvBgE8PDJaGT8OLho=", "nSQAt");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[83]] = RoomCommand.lIlIlllIIII("6Cy/ZWgF6bNx2gzO/gifkdTEf/xGYA1Y", "vkBvu");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[84]] = RoomCommand.lIlIlllIIIl("Fik2", "wMRAE");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[85]] = RoomCommand.lIlIlllIIIl("ORQ0LB8u", "KqYCi");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[86]] = RoomCommand.lIlIlllIIII("hbz81CZ0b8j1SP73ZpZY9ahwa3A5fe68", "UNPNU");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[87]] = RoomCommand.lIlIlllIIIl("RHM9JSABcQ==", "dOSDM");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[88]] = RoomCommand.lIlIlllIIIl("JQEHBQovAQdYGScLGQVFPwgrBA4lCwIT", "Hdtvk");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[89]] = RoomCommand.lIlIlllIIII("xST5Cdeyi9Y=", "UXMQn");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[90]] = RoomCommand.lIlIlllIIlI("+0F/GnW1R0iHrziw+ZuvMqcjHEucTgQj", "CNwnT");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[91]] = RoomCommand.lIlIlllIIII("DEmf8PUuqsw=", "ccedV");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[92]] = RoomCommand.lIlIlllIIlI("2zR5fKucd4Hbr931JsM2u86XoawxjToA3ZrxvFDMFioGL4K+M+IyWw==", "RdGDU");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[93]] = RoomCommand.lIlIlllIIlI("i2C4nlnoVlMEFodOvkthzKBxLyAHQnwZ", "OGiAr");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[94]] = RoomCommand.lIlIlllIIIl("KDEkMAQiMSRtFyo7OjBLJDo5NgsmMQ==", "ETWCe");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[95]] = RoomCommand.lIlIlllIIlI("gvIxpUtcD9E=", "Ztqkg");
        RoomCommand.lllIIlIII[RoomCommand.lllIlIllI[96]] = RoomCommand.lIlIlllIIlI("0MbMCj5wTHn7YTJy3+zXHw==", "trfJA");
    }

    static {
        RoomCommand.lIllIllIlII();
        RoomCommand.lIllIIlllIl();
    }

    private static boolean lIllIlllIII(int n, int n2) {
        return n < n2;
    }

    public RoomCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIllIllIlII() {
        lllIlIllI = new int[98];
        RoomCommand.lllIlIllI[0] = " ".length();
        RoomCommand.lllIlIllI[1] = (0x68 ^ 0x48) & ~(0x6D ^ 0x4D);
        RoomCommand.lllIlIllI[2] = -" ".length();
        RoomCommand.lllIlIllI[3] = "  ".length();
        RoomCommand.lllIlIllI[4] = "   ".length();
        RoomCommand.lllIlIllI[5] = 0xE0 ^ 0x80 ^ (0x47 ^ 0x23);
        RoomCommand.lllIlIllI[6] = 0x35 ^ 0x20 ^ (0x90 ^ 0x80);
        RoomCommand.lllIlIllI[7] = 5 ^ 0x47 ^ (0x26 ^ 0x62);
        RoomCommand.lllIlIllI[8] = 0xC3 ^ 0xC4;
        RoomCommand.lllIlIllI[9] = 0x45 ^ 0x37 ^ (0x2C ^ 0x56);
        RoomCommand.lllIlIllI[10] = 79 + 113 - 32 + 25 ^ 138 + 174 - 292 + 156;
        RoomCommand.lllIlIllI[11] = 0x9B ^ 0x91;
        RoomCommand.lllIlIllI[12] = 146 + 10 - 14 + 40 ^ 174 + 63 - 65 + 17;
        RoomCommand.lllIlIllI[13] = 4 + 182 - 127 + 132 ^ 159 + 126 - 222 + 116;
        RoomCommand.lllIlIllI[14] = 7 ^ 0x4A ^ (0x6D ^ 0x2D);
        RoomCommand.lllIlIllI[15] = 0xDE ^ 0x99 ^ (0x4F ^ 6);
        RoomCommand.lllIlIllI[16] = 0xC9 ^ 0xC6;
        RoomCommand.lllIlIllI[17] = 77 + 73 - 1 + 29 ^ 134 + 137 - 150 + 41;
        RoomCommand.lllIlIllI[18] = 0x18 ^ 9;
        RoomCommand.lllIlIllI[19] = 0x56 ^ 0x44;
        RoomCommand.lllIlIllI[20] = 0x9B ^ 0x88;
        RoomCommand.lllIlIllI[21] = 115 + 79 - 113 + 49 ^ 138 + 126 - 176 + 62;
        RoomCommand.lllIlIllI[22] = 48 + 77 - -3 + 8 ^ 8 + 101 - 52 + 100;
        RoomCommand.lllIlIllI[23] = 198 + 58 - 225 + 183 ^ 165 + 110 - 216 + 133;
        RoomCommand.lllIlIllI[24] = 0x15 ^ 0x63 ^ (0x58 ^ 0x39);
        RoomCommand.lllIlIllI[25] = 8 ^ 0x10;
        RoomCommand.lllIlIllI[26] = 0x5E ^ 0x47;
        RoomCommand.lllIlIllI[27] = 0x45 ^ 0x5F;
        RoomCommand.lllIlIllI[28] = 0xCA ^ 0xC1 ^ (0x5F ^ 0x4F);
        RoomCommand.lllIlIllI[29] = 0x5D ^ 0x6F ^ (0x6F ^ 0x41);
        RoomCommand.lllIlIllI[30] = 0x53 ^ 0x4E;
        RoomCommand.lllIlIllI[31] = 137 + 46 - -16 + 22 ^ 174 + 128 - 233 + 126;
        RoomCommand.lllIlIllI[32] = 38 + 77 - -30 + 8 ^ 43 + 74 - -4 + 13;
        RoomCommand.lllIlIllI[33] = 2 + 128 - 22 + 49 ^ 94 + 34 - 49 + 110;
        RoomCommand.lllIlIllI[34] = 0xD2 ^ 0xC5 ^ (0x46 ^ 0x70);
        RoomCommand.lllIlIllI[35] = 0x58 ^ 0x2C ^ (0xCB ^ 0x9D);
        RoomCommand.lllIlIllI[36] = 0x49 ^ 0x6A;
        RoomCommand.lllIlIllI[37] = 0x24 ^ 0x7B ^ (0xC7 ^ 0xBC);
        RoomCommand.lllIlIllI[38] = 73 + 35 - 79 + 109 ^ 8 + 10 - -80 + 77;
        RoomCommand.lllIlIllI[39] = 0xFFFFCFFF & 0x33E8;
        RoomCommand.lllIlIllI[40] = 0x49 ^ 0x6F;
        RoomCommand.lllIlIllI[41] = 0x18 ^ 0x3F;
        RoomCommand.lllIlIllI[42] = 0x37 ^ 0x1F;
        RoomCommand.lllIlIllI[43] = 84 + 62 - 116 + 121 ^ 62 + 55 - 59 + 132;
        RoomCommand.lllIlIllI[44] = 0x1F ^ 0x35;
        RoomCommand.lllIlIllI[45] = 0x1F ^ 0x24 ^ (0x91 ^ 0x81);
        RoomCommand.lllIlIllI[46] = 0xEE ^ 0x9D ^ (0xC7 ^ 0x98);
        RoomCommand.lllIlIllI[47] = 0x55 ^ 0x78;
        RoomCommand.lllIlIllI[48] = 0x59 ^ 0x77;
        RoomCommand.lllIlIllI[49] = 0x96 ^ 0x98 ^ (0xF ^ 0x2E);
        RoomCommand.lllIlIllI[50] = 0x89 ^ 0xB9;
        RoomCommand.lllIlIllI[51] = (0x58 ^ 0x4F) & ~(0x10 ^ 7) ^ (0x67 ^ 0x56);
        RoomCommand.lllIlIllI[52] = 0x63 ^ 0x51;
        RoomCommand.lllIlIllI[53] = 20 + 15 - -2 + 102 ^ 122 + 28 - -19 + 15;
        RoomCommand.lllIlIllI[54] = 0x45 ^ 0x49 ^ (0x4D ^ 0x75);
        RoomCommand.lllIlIllI[55] = 0xBA ^ 0x8F;
        RoomCommand.lllIlIllI[56] = 0xBD ^ 0x9B ^ (0x65 ^ 0x75);
        RoomCommand.lllIlIllI[57] = 0x80 ^ 0xAD ^ (0x89 ^ 0x93);
        RoomCommand.lllIlIllI[58] = 0x38 ^ 0;
        RoomCommand.lllIlIllI[59] = 0x1D ^ 0x1B ^ (0x8B ^ 0xB4);
        RoomCommand.lllIlIllI[60] = 0x1F ^ 0x25;
        RoomCommand.lllIlIllI[61] = 0x1F ^ 0x24;
        RoomCommand.lllIlIllI[62] = 0x1A ^ 8 ^ (0x75 ^ 0x5B);
        RoomCommand.lllIlIllI[63] = 0x1C ^ 0x21;
        RoomCommand.lllIlIllI[64] = 0x30 ^ 0xE;
        RoomCommand.lllIlIllI[65] = 0xBA ^ 0x85;
        RoomCommand.lllIlIllI[66] = 0x96 ^ 0xC7 ^ (0xB8 ^ 0xA9);
        RoomCommand.lllIlIllI[67] = 9 ^ 0x48;
        RoomCommand.lllIlIllI[68] = 0xD0 ^ 0x92;
        RoomCommand.lllIlIllI[69] = 152 + 132 - 140 + 57 ^ 55 + 116 - 115 + 82;
        RoomCommand.lllIlIllI[70] = 0xF3 ^ 0x8D ^ (0x73 ^ 0x49);
        RoomCommand.lllIlIllI[71] = 0x6E ^ 0xA ^ (0x9A ^ 0xBB);
        RoomCommand.lllIlIllI[72] = 0x3F ^ 0x79;
        RoomCommand.lllIlIllI[73] = 3 ^ 0x44;
        RoomCommand.lllIlIllI[74] = 0x37 ^ 0x7F;
        RoomCommand.lllIlIllI[75] = 0x9D ^ 0xA8 ^ (0xD ^ 0x71);
        RoomCommand.lllIlIllI[76] = 219 + 125 - 275 + 157 ^ 114 + 3 - 83 + 134;
        RoomCommand.lllIlIllI[77] = 133 + 38 - 137 + 109 ^ 165 + 138 - 212 + 105;
        RoomCommand.lllIlIllI[78] = 0xEA ^ 0xA6;
        RoomCommand.lllIlIllI[79] = 0xC6 ^ 0x8B;
        RoomCommand.lllIlIllI[80] = 0x78 ^ 0x36;
        RoomCommand.lllIlIllI[81] = 0xE2 ^ 0xB0 ^ (0xAC ^ 0xB1);
        RoomCommand.lllIlIllI[82] = 6 ^ 0x56;
        RoomCommand.lllIlIllI[83] = 0x8A ^ 0x9B ^ (0x30 ^ 0x70);
        RoomCommand.lllIlIllI[84] = 0xF8 ^ 0xAA;
        RoomCommand.lllIlIllI[85] = 0xED ^ 0xBE;
        RoomCommand.lllIlIllI[86] = 84 + 11 - 58 + 160 ^ 72 + 30 - 49 + 92;
        RoomCommand.lllIlIllI[87] = 0x2B ^ 0x7E;
        RoomCommand.lllIlIllI[88] = 156 + 87 - 214 + 185 ^ 9 + 97 - 54 + 76;
        RoomCommand.lllIlIllI[89] = 0xC4 ^ 0xB9 ^ (0x9E ^ 0xB4);
        RoomCommand.lllIlIllI[90] = 64 + 39 - -97 + 24 ^ 162 + 131 - 264 + 155;
        RoomCommand.lllIlIllI[91] = 236 + 193 - 376 + 184 ^ 122 + 54 - 109 + 113;
        RoomCommand.lllIlIllI[92] = 0x7A ^ 0x20;
        RoomCommand.lllIlIllI[93] = 192 + 201 - 386 + 201 ^ 63 + 31 - 69 + 114;
        RoomCommand.lllIlIllI[94] = 0x9E ^ 0xC2;
        RoomCommand.lllIlIllI[95] = 0xDB ^ 0x86;
        RoomCommand.lllIlIllI[96] = 0x67 ^ 0x29 ^ (0x41 ^ 0x51);
        RoomCommand.lllIlIllI[97] = 0x97 ^ 0xBB ^ (0x50 ^ 0x23);
    }

    private static boolean lIllIllllll(int n) {
        return n < 0;
    }

    private static String lIlIlllIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIlIllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIllIllIlll(int n) {
        return n == 0;
    }
}

