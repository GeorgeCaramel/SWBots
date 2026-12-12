/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PointsCommand
implements CommandExecutor {
    private static final /* synthetic */ String[] lIllIIIIl;
    private static final /* synthetic */ int[] llIIllllI;
    private final /* synthetic */ HSkyWars plugin;

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (PointsCommand.lIIllIllIlI(commandSender instanceof Player)) {
            Player player = (Player)commandSender;
            HData hData = this.plugin.getGameManager().getData(player);
            if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[0])) {
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[1]]).replace(lIllIIIIl[llIIllllI[0]], String.valueOf(hData.getEconomy().getCoins()))));
                return llIIllllI[0];
            }
            if (PointsCommand.lIIllIlllII(player.hasPermission(lIllIIIIl[llIIllllI[2]]) ? 1 : 0)) {
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[3]])));
                return llIIllllI[0];
            }
            String string2 = stringArray[llIIllllI[1]].toLowerCase();
            int n = llIIllllI[4];
            switch (string2.hashCode()) {
                case 96417: {
                    if (!PointsCommand.lIIllIllIlI(string2.equals(lIllIIIIl[llIIllllI[5]]) ? 1 : 0)) break;
                    n = llIIllllI[1];
                    "".length();
                    if ((0xB8 ^ 0x8A ^ (0xE ^ 0x38)) >= (0x71 ^ 0x24 ^ (0x18 ^ 0x49))) break;
                    return ((0x76 ^ 0x6C ^ (0x83 ^ 0x95)) & (93 + 42 - 65 + 60 ^ 122 + 68 - 116 + 68 ^ -" ".length())) != 0;
                }
                case -934610812: {
                    if (!PointsCommand.lIIllIllIlI(string2.equals(lIllIIIIl[llIIllllI[6]]) ? 1 : 0)) break;
                    n = llIIllllI[0];
                    "".length();
                    if (-"   ".length() < 0) break;
                    return ((0x24 ^ 0x2E) & ~(0x23 ^ 0x29)) != 0;
                }
                case 108404047: {
                    if (!PointsCommand.lIIllIllIlI(string2.equals(lIllIIIIl[llIIllllI[7]]) ? 1 : 0)) break;
                    n = llIIllllI[2];
                }
            }
            switch (n) {
                case 0: {
                    if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[3])) {
                        player.sendMessage(this.c(lIllIIIIl[llIIllllI[8]]));
                        "".length();
                        if (((0xE2 ^ 0xC2 ^ (0xBB ^ 0x92)) & (0xBF ^ 0x8C ^ (0x4E ^ 0x74) ^ -" ".length())) == 0) break;
                        return ((0xBF ^ 0xC4 ^ (0x3C ^ 0xD)) & (0x34 ^ 0x7C ^ "  ".length() ^ -" ".length())) != 0;
                    }
                    Player player2 = Bukkit.getPlayer((String)stringArray[llIIllllI[0]]);
                    if (!PointsCommand.lIIllIlllIl(player2) || PointsCommand.lIIllIlllII(player2.isOnline() ? 1 : 0)) {
                        if (PointsCommand.lIIllIllIlI(hData.getString(DataType.LANG).equalsIgnoreCase(lIllIIIIl[llIIllllI[9]]) ? 1 : 0)) {
                            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[10]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[11]]))));
                            "".length();
                            if (((0xBB ^ 0x8D) & ~(0x85 ^ 0xB3)) == ((0x8F ^ 0x8B) & ~(0xB0 ^ 0xB4))) break;
                            return ((0x69 ^ 0x2B) & ~(0x76 ^ 0x34)) != 0;
                        }
                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[12]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[13]]))));
                        "".length();
                        if (((0x60 ^ 0x6A) & ~(0xCB ^ 0xC1)) >= 0) break;
                        return ((0xF0 ^ 0xC7) & ~(0xB ^ 0x3C)) != 0;
                    }
                    HData hData2 = this.plugin.getGameManager().getData(player2);
                    if (PointsCommand.lIIllIlllII(this.plugin.getUtil().isNumeric(stringArray[llIIllllI[2]]) ? 1 : 0)) {
                        player.sendMessage(this.c(lIllIIIIl[llIIllllI[14]]));
                        "".length();
                        if (-" ".length() < 0) break;
                        return ((0x55 ^ 0x23 ^ (0x28 ^ 0x7F)) & (0x87 ^ 0x8D ^ (0x7A ^ 0x51) ^ -" ".length())) != 0;
                    }
                    hData2.getEconomy().addCoins(Integer.parseInt(stringArray[llIIllllI[2]]));
                    player2.sendMessage(this.plugin.text(player2, this.plugin.getMessages(hData2.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[15]]).replace(lIllIIIIl[llIIllllI[16]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[17]], stringArray[llIIllllI[2]])));
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[18]]).replace(lIllIIIIl[llIIllllI[19]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[20]], stringArray[llIIllllI[2]])));
                    "".length();
                    if (-"   ".length() < 0) break;
                    return ((0x83 ^ 0x91 ^ (0xEC ^ 0xB9)) & (23 + 148 - 44 + 82 ^ 55 + 140 - 116 + 71 ^ -" ".length())) != 0;
                }
                case 1: {
                    if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[3])) {
                        player.sendMessage(this.c(lIllIIIIl[llIIllllI[21]]));
                        "".length();
                        if (((0xD5 ^ 0x9B) & ~(0x4E ^ 0)) == 0) break;
                        return ((0x73 ^ 0x5B) & ~(0x48 ^ 0x60)) != 0;
                    }
                    Player player3 = Bukkit.getPlayer((String)stringArray[llIIllllI[0]]);
                    if (!PointsCommand.lIIllIlllIl(player3) || PointsCommand.lIIllIlllII(player3.isOnline() ? 1 : 0)) {
                        if (PointsCommand.lIIllIllIlI(hData.getString(DataType.LANG).equalsIgnoreCase(lIllIIIIl[llIIllllI[22]]) ? 1 : 0)) {
                            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[23]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[24]]))));
                            "".length();
                            if ("  ".length() >= 0) break;
                            return ((0xD0 ^ 0xA8 ^ (0x7A ^ 0x2F)) & (0x8F ^ 0x94 ^ (0xA1 ^ 0x97) ^ -" ".length())) != 0;
                        }
                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[25]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[26]]))));
                        "".length();
                        if ("   ".length() >= "  ".length()) break;
                        return ((0x14 ^ 5 ^ (0x9A ^ 0xC2)) & ("   ".length() ^ (0xD0 ^ 0x9A) ^ -" ".length())) != 0;
                    }
                    HData hData3 = this.plugin.getGameManager().getData(player3);
                    if (PointsCommand.lIIllIlllII(this.plugin.getUtil().isNumeric(stringArray[llIIllllI[2]]) ? 1 : 0)) {
                        player.sendMessage(this.c(lIllIIIIl[llIIllllI[27]]));
                        "".length();
                        if (null == null) break;
                        return ((86 + 81 - 107 + 67 ^ (0x4C ^ 0x3F)) & (136 + 59 - 194 + 150 ^ 123 + 134 - 128 + 26 ^ -" ".length()) & ((0x88 ^ 0xB8 ^ (0xC0 ^ 0xB1)) & (0xDB ^ 0x94 ^ (0x6C ^ 0x62) ^ -" ".length()) ^ -" ".length())) != 0;
                    }
                    hData3.getEconomy().removeCoins(Integer.parseInt(stringArray[llIIllllI[2]]));
                    player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData3.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[28]]).replace(lIllIIIIl[llIIllllI[29]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[30]], stringArray[llIIllllI[2]])));
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[31]]).replace(lIllIIIIl[llIIllllI[32]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[33]], stringArray[llIIllllI[2]])));
                    "".length();
                    if ((50 + 23 - -36 + 27 ^ 117 + 27 - 59 + 55) == (0x50 ^ 0x6A ^ (0x36 ^ 8))) break;
                    return ((0x20 ^ 0x6C ^ (0x34 ^ 0x4F)) & (0xDF ^ 0xB3 ^ (0xCB ^ 0x90) ^ -" ".length())) != 0;
                }
                case 2: {
                    if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[2])) {
                        player.sendMessage(this.c(lIllIIIIl[llIIllllI[34]]));
                        "".length();
                        if ("   ".length() == "   ".length()) break;
                        return ((0x59 ^ 0x3B) & ~(0 ^ 0x62)) != 0;
                    }
                    Player player4 = Bukkit.getPlayer((String)stringArray[llIIllllI[0]]);
                    if (!PointsCommand.lIIllIlllIl(player4) || PointsCommand.lIIllIlllII(player4.isOnline() ? 1 : 0)) {
                        if (PointsCommand.lIIllIllIlI(hData.getString(DataType.LANG).equalsIgnoreCase(lIllIIIIl[llIIllllI[35]]) ? 1 : 0)) {
                            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[36]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[37]]))));
                            "".length();
                            if ("  ".length() >= 0) break;
                            return ((0x70 ^ 0x66 ^ (0x4A ^ 0xE)) & (133 + 33 - 14 + 72 ^ 132 + 117 - 79 + 8 ^ -" ".length())) != 0;
                        }
                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[38]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[39]]))));
                        "".length();
                        if (null == null) break;
                        return ((0x34 ^ 0x29) & ~(0x15 ^ 8)) != 0;
                    }
                    HData hData4 = this.plugin.getGameManager().getData(player4);
                    hData4.getEconomy().setCoins(0.0);
                    if (PointsCommand.lIIllIllIlI(hData4.getString(DataType.LANG).equalsIgnoreCase(lIllIIIIl[llIIllllI[40]]) ? 1 : 0)) {
                        player4.sendMessage(this.c(lIllIIIIl[llIIllllI[41]]));
                        "".length();
                        if (null != null) {
                            return ((0x89 ^ 0xC0 ^ (0x17 ^ 0x7C)) & (0x8A ^ 0x95 ^ (0x9F ^ 0xA2) ^ -" ".length())) != 0;
                        }
                    } else {
                        player4.sendMessage(this.c(lIllIIIIl[llIIllllI[42]]));
                    }
                    if (PointsCommand.lIIllIllIlI(hData.getString(DataType.LANG).equalsIgnoreCase(lIllIIIIl[llIIllllI[43]]) ? 1 : 0)) {
                        player.sendMessage(this.c(lIllIIIIl[llIIllllI[44]]));
                        "".length();
                        if (" ".length() >= 0) break;
                        return ((0x78 ^ 0x45) & ~(0x7F ^ 0x42)) != 0;
                    }
                    player.sendMessage(this.c(lIllIIIIl[llIIllllI[45]]));
                    "".length();
                    if (-" ".length() <= -" ".length()) break;
                    return ((0x15 ^ 7) & ~(0x17 ^ 5)) != 0;
                }
                default: {
                    player.sendMessage(this.c(lIllIIIIl[llIIllllI[46]]));
                }
            }
            "".length();
            if (-" ".length() == "   ".length()) {
                return ((0xFD ^ 0xB2) & ~(0x63 ^ 0x2C)) != 0;
            }
        } else {
            if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[0])) {
                commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[47]]));
                return llIIllllI[0];
            }
            String string3 = stringArray[llIIllllI[1]].toLowerCase();
            int n = llIIllllI[4];
            switch (string3.hashCode()) {
                case 96417: {
                    if (!PointsCommand.lIIllIllIlI(string3.equals(lIllIIIIl[llIIllllI[48]]) ? 1 : 0)) break;
                    n = llIIllllI[1];
                    "".length();
                    if (-" ".length() < 0) break;
                    return ((66 + 32 - -31 + 18 ^ 157 + 142 - 245 + 131) & (0x5A ^ 0x1B ^ (0x10 ^ 0x7B) ^ -" ".length())) != 0;
                }
                case -934610812: {
                    if (!PointsCommand.lIIllIllIlI(string3.equals(lIllIIIIl[llIIllllI[49]]) ? 1 : 0)) break;
                    n = llIIllllI[0];
                    "".length();
                    if (" ".length() < (0x9C ^ 0x98)) break;
                    return ((8 ^ 0x1D) & ~(0xA6 ^ 0xB3)) != 0;
                }
                case 108404047: {
                    if (!PointsCommand.lIIllIllIlI(string3.equals(lIllIIIIl[llIIllllI[50]]) ? 1 : 0)) break;
                    n = llIIllllI[2];
                }
            }
            switch (n) {
                case 0: {
                    if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[3])) {
                        commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[51]]));
                        "".length();
                        if (" ".length() == " ".length()) break;
                        return ((0xCA ^ 0x8A ^ (0x7C ^ 0x1B)) & (22 + 76 - 38 + 107 ^ 5 + 82 - 28 + 69 ^ -" ".length())) != 0;
                    }
                    Player player = Bukkit.getPlayer((String)stringArray[llIIllllI[0]]);
                    if (!PointsCommand.lIIllIlllIl(player) || PointsCommand.lIIllIlllII(player.isOnline() ? 1 : 0)) {
                        commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[52]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[53]]))));
                        "".length();
                        if ((0x81 ^ 0x85) == (0xB ^ 0xF)) break;
                        return (" ".length() & ~" ".length()) != 0;
                    }
                    HData hData = this.plugin.getGameManager().getData(player);
                    if (PointsCommand.lIIllIlllII(this.plugin.getUtil().isNumeric(stringArray[llIIllllI[2]]) ? 1 : 0)) {
                        commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[54]]));
                        "".length();
                        if ("   ".length() <= (123 + 40 - 88 + 76 ^ 71 + 17 - 76 + 135)) break;
                        return ((0x65 ^ 0x2C ^ (0xAD ^ 0xC1)) & (0x41 ^ 0x27 ^ (0xCA ^ 0x89) ^ -" ".length())) != 0;
                    }
                    hData.getEconomy().addCoins(Integer.parseInt(stringArray[llIIllllI[2]]));
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[55]]).replace(lIllIIIIl[llIIllllI[56]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[57]], stringArray[llIIllllI[2]])));
                    commandSender.sendMessage(this.plugin.text(this.plugin.getMessages(null).getString(lIllIIIIl[llIIllllI[58]]).replace(lIllIIIIl[llIIllllI[59]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[60]], stringArray[llIIllllI[2]])));
                    "".length();
                    if (((0xD ^ 0x48) & ~(0xC7 ^ 0x82)) < (0x22 ^ 0x26)) break;
                    return ((0xCE ^ 0x87) & ~(0xD9 ^ 0x90)) != 0;
                }
                case 1: {
                    if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[3])) {
                        commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[61]]));
                        "".length();
                        if ("   ".length() > "  ".length()) break;
                        return ((0x3C ^ 0x76) & ~(0xC7 ^ 0x8D)) != 0;
                    }
                    Player player = Bukkit.getPlayer((String)stringArray[llIIllllI[0]]);
                    if (!PointsCommand.lIIllIlllIl(player) || PointsCommand.lIIllIlllII(player.isOnline() ? 1 : 0)) {
                        commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[62]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[63]]))));
                        "".length();
                        if ("  ".length() >= "  ".length()) break;
                        return ((177 + 154 - 318 + 172 ^ 30 + 24 - 36 + 154) & (0xC ^ 0x2C ^ (0x2E ^ 0x1B) ^ -" ".length())) != 0;
                    }
                    HData hData = this.plugin.getGameManager().getData(player);
                    if (PointsCommand.lIIllIlllII(this.plugin.getUtil().isNumeric(stringArray[llIIllllI[2]]) ? 1 : 0)) {
                        commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[64]]));
                        "".length();
                        if (" ".length() >= 0) break;
                        return ((0x9F ^ 0x90) & ~(0xBF ^ 0xB0)) != 0;
                    }
                    hData.getEconomy().removeCoins(Integer.parseInt(stringArray[llIIllllI[2]]));
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIIIl[llIIllllI[65]]).replace(lIllIIIIl[llIIllllI[66]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[67]], stringArray[llIIllllI[2]])));
                    commandSender.sendMessage(this.plugin.text(this.plugin.getMessages(null).getString(lIllIIIIl[llIIllllI[68]]).replace(lIllIIIIl[llIIllllI[69]], stringArray[llIIllllI[0]]).replace(lIllIIIIl[llIIllllI[70]], stringArray[llIIllllI[2]])));
                    "".length();
                    if (((0x52 ^ 0x1F ^ (0x75 ^ 0x2D)) & (0x15 ^ 0x4E ^ (1 ^ 0x4F) ^ -" ".length())) == 0) break;
                    return ((0x7F ^ 0x24 ^ " ".length()) & (68 + 108 - -57 + 2 ^ 25 + 87 - 0 + 65 ^ -" ".length())) != 0;
                }
                case 2: {
                    if (PointsCommand.lIIllIllIll(stringArray.length, llIIllllI[2])) {
                        commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[71]]));
                        "".length();
                        if ("   ".length() != 0) break;
                        return ((0x18 ^ 0x4A) & ~(0x3F ^ 0x6D)) != 0;
                    }
                    Player player = Bukkit.getPlayer((String)stringArray[llIIllllI[0]]);
                    if (!PointsCommand.lIIllIlllIl(player) || PointsCommand.lIIllIlllII(player.isOnline() ? 1 : 0)) {
                        commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIllIIIIl[llIIllllI[72]]).append(stringArray[llIIllllI[0]]).append(lIllIIIIl[llIIllllI[73]]))));
                        "".length();
                        if ("  ".length() > 0) break;
                        return ((0x32 ^ 0x1C) & ~(0x67 ^ 0x49)) != 0;
                    }
                    HData hData = this.plugin.getGameManager().getData(player);
                    hData.getEconomy().setCoins(0.0);
                    player.sendMessage(this.c(lIllIIIIl[llIIllllI[74]]));
                    commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[75]]));
                    "".length();
                    if (" ".length() <= "  ".length()) break;
                    return ((32 + 5 - -98 + 6 ^ 85 + 97 - 93 + 41) & (69 + 34 - 88 + 171 ^ 55 + 89 - 58 + 95 ^ -" ".length())) != 0;
                }
                default: {
                    commandSender.sendMessage(this.c(lIllIIIIl[llIIllllI[76]]));
                }
            }
        }
        return llIIllllI[1];
    }

    private static boolean lIIllIllIll(int n, int n2) {
        return n < n2;
    }

    static {
        PointsCommand.lIIllIllIIl();
        PointsCommand.lIIllIIlIII();
    }

    private static String lIIIIlIIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIllllI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIllllI[1];
        while (PointsCommand.lIIllIllIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (null == null) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static String lIIIIIlllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIllllI[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIllllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIllIlllII(int n) {
        return n == 0;
    }

    private static boolean lIIllIlllIl(Object object) {
        return object != null;
    }

    private static String lIIIIIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIllllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIIllIIlIII() {
        lIllIIIIl = new String[llIIllllI[77]];
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[1]] = PointsCommand.lIIIIIlllIl("vPBDtYRRFt6qieWwg9mKloWvqtgVuTPi", "DQMai");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[0]] = PointsCommand.lIIIIIllllI("jnb3RQmEXvVaSfcZjQpbeg==", "nesQW");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[2]] = PointsCommand.lIIIIIllllI("K7qtrXr5JYXho12K447Dt/KJNIeEEPd3", "LiXYK");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[3]] = PointsCommand.lIIIIlIIIIl("Jis5HzAsKzlCIS48JwUiOCclAiJlLSUBPCogLh8=", "KNJlQ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[5]] = PointsCommand.lIIIIIlllIl("uoVmKZx2SeE=", "efhNr");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[6]] = PointsCommand.lIIIIIlllIl("7nU/AqjDPhY=", "QdpVi");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[7]] = PointsCommand.lIIIIlIIIIl("Cj8FNDE=", "xZvQE");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[8]] = PointsCommand.lIIIIIlllIl("/23bztICodXOZTna0IPlHLEmKDRNhYmXrKwfjQl5XqU=", "SofHr");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[9]] = PointsCommand.lIIIIlIIIIl("Nx0=", "rNRDu");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[10]] = PointsCommand.lIIIIIlllIl("76psTSJmm7S+KnXDqyjGcw==", "ighKv");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[11]] = PointsCommand.lIIIIIlllIl("SkfWAnWWSenRhVLe3TddXzoLBWPCBBh3", "QNiga");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[12]] = PointsCommand.lIIIIIllllI("qjTQLwXrnbv10A8qHRSMhw==", "IcLDz");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[13]] = PointsCommand.lIIIIIllllI("UL85Mu8tcNzNHjT249VV/pDE/Ggc6K4u", "JeSxj");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[14]] = PointsCommand.lIIIIlIIIIl("dBF+JwQ7HCUkSzMWNXdXPBM8MlVyTjA6BCccJWk=", "RrQWk");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[15]] = PointsCommand.lIIIIlIIIIl("LiASPhEkIBJjACwsDzkDbSQFKRUn", "CEaMp");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[16]] = PointsCommand.lIIIIlIIIIl("Whs0NDRY", "fuUYQ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[17]] = PointsCommand.lIIIIIllllI("tAjMYFV2y+TIa3KSeaRRUw==", "NpzjP");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[18]] = PointsCommand.lIIIIlIIIIl("DCg1ADIGKDVdIw4kKAcgTywiFw==", "aMFsS");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[19]] = PointsCommand.lIIIIIlllIl("kygyZmRunX4=", "IYpGx");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[20]] = PointsCommand.lIIIIIllllI("orvqhlCNkfvi/JwkulyRcg==", "QgkDL");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[21]] = PointsCommand.lIIIIIllllI("ybppsk76L7zEfjD2z/3VpwnQ3GPX574Isk19d6ieJiU0HVAatAgIxw==", "BfEmZ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[22]] = PointsCommand.lIIIIIlllIl("xleFCKkUf0Y=", "WeXTZ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[23]] = PointsCommand.lIIIIIlllIl("KteESfH+H97B8IGBJ6U7nw==", "ZLXlw");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[24]] = PointsCommand.lIIIIlIIIIl("Z2IDPk8gMRkwTyYtAzQMMSMJPkE=", "EBmQo");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[25]] = PointsCommand.lIIIIIllllI("jmvVSRHXl1AI6A4u4ljfGg==", "pVkPK");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[26]] = PointsCommand.lIIIIIlllIl("5fpFpB0Yqaw/8gz8yGtRaYRJ0/RJixxu", "uhmLC");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[27]] = PointsCommand.lIIIIIlllIl("bQa1OXFHXpeAUSGbIw4dWTxPY7Ut/DX/3322XY4GkP2usakem8UOcQ==", "kEVMp");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[28]] = PointsCommand.lIIIIIllllI("tWD93FIswzg6rK913k1EGqwcZNjUEecP", "snzPD");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[29]] = PointsCommand.lIIIIIlllIl("dlKe+5mXAAg=", "mQsCc");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[30]] = PointsCommand.lIIIIIlllIl("FfqaBe2qnWaQRAh0jK5m2w==", "FTmkI");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[31]] = PointsCommand.lIIIIlIIIIl("IjESFQAoMRJIESA9DxISYSYECw45MQ==", "OTafa");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[32]] = PointsCommand.lIIIIIllllI("7x+KIEZQF+o=", "LQHco");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[33]] = PointsCommand.lIIIIIlllIl("sHV5+fwmJVEFS7of66YCCQ==", "sFbrW");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[34]] = PointsCommand.lIIIIIllllI("yrW1slwlTqw56BLOKnxfPL8e/ttpOKV2", "mNGYE");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[35]] = PointsCommand.lIIIIlIIIIl("NTE=", "pbVLe");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[36]] = PointsCommand.lIIIIIlllIl("WEJpCNmhkQ7C2DmmPMPfSA==", "WEkYb");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[37]] = PointsCommand.lIIIIIlllIl("v05JHgZEskjNtJzzBlYpJh1rbnTEo9YN", "WUaTP");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[38]] = PointsCommand.lIIIIIllllI("bLGuUILf20SywnWZtko8DA==", "rSHlu");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[39]] = PointsCommand.lIIIIIlllIl("ZdXf2GuTcXT0W2gxuXZ2/zyYy1SI3sBV", "RXnOH");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[40]] = PointsCommand.lIIIIlIIIIl("DCA=", "IsYTZ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[41]] = PointsCommand.lIIIIIlllIl("N1kC3vP9Z+ilfJf4dtCmKwR91XnEmxfvcbzOuf72Izg=", "GkYIu");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[42]] = PointsCommand.lIIIIIllllI("4g1fINGzMa2twVcms5Ikz5jWcZrBp8BKNvBRHte/Md0=", "nmrPM");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[43]] = PointsCommand.lIIIIIllllI("xTyT3UjJDEw=", "ohHSJ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[44]] = PointsCommand.lIIIIIlllIl("ruz5qfvWRh9U5BE1WWugRJiQOCOdOXA+E0bXZoOdUtTBEc7igiIwUA==", "BKCZh");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[45]] = PointsCommand.lIIIIlIIIIl("fyIEZSo8MCgxeC0rKGU5OiAiMDYtYy4qKismLjE0IG0=", "YCMEX");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[46]] = PointsCommand.lIIIIIllllI("QgXmkFtWCou9Ecfv/vnNB4trxCfRTAeEyJi1XzqnSCQ=", "FshiZ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[47]] = PointsCommand.lIIIIIlllIl("fLD1u+a/pkDl1UPPnJXM6vR+n28IXOtzMsVOp1OaPEI=", "xlTIR");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[48]] = PointsCommand.lIIIIlIIIIl("DR0K", "lynck");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[49]] = PointsCommand.lIIIIIllllI("mmZkOSs1zEg=", "Rxbyj");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[50]] = PointsCommand.lIIIIlIIIIl("FjEGLyQ=", "dTuJP");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[51]] = PointsCommand.lIIIIIlllIl("9sO0yRGF44eJ7TwrtT+rmsNnf4fgIl7wxWqHsOTDKhs=", "jDbee");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[52]] = PointsCommand.lIIIIIlllIl("qd5v4cKLfC57JQbRiVkEPQ==", "sHQZb");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[53]] = PointsCommand.lIIIIIlllIl("e5LQ2S8zZYGZfdhuSEK7j2YvQMXN9IHu", "aRzwL");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[54]] = PointsCommand.lIIIIIlllIl("s57CuA8WUhEZ0gYqXt8Q7Ek21TW2Vyd3jzcE65sIlDM=", "SOvsw");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[55]] = PointsCommand.lIIIIIlllIl("NjRAVxVyDqGjqGzT0JwvQ4gRHPUjECaZ", "meFIW");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[56]] = PointsCommand.lIIIIIllllI("3rwrlUrPwr8=", "FQGoY");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[57]] = PointsCommand.lIIIIIlllIl("aFcyauptLKwgcFRvhrNJag==", "diIEy");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[58]] = PointsCommand.lIIIIIllllI("Ow2ZomwQ+0OVaLixL2Tmog0xFbXJfw3C", "ClDpS");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[59]] = PointsCommand.lIIIIIllllI("tjJVauDjaA4=", "ydUGw");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[60]] = PointsCommand.lIIIIIllllI("OV6wszVHre5KBuQPSukmzQ==", "KXhZq");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[61]] = PointsCommand.lIIIIlIIIIl("Twh6GD4ABSEbcRsOOAcnDEtpBjAEDmtIbQgGOh0/HVU=", "ikUhQ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[62]] = PointsCommand.lIIIIlIIIIl("fDo6DzAjPBhDcw==", "ZYjcQ");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[63]] = PointsCommand.lIIIIIllllI("2ZJvXg0uJ5Zl9naBfOL46aktJvh+3Xna", "keicW");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[64]] = PointsCommand.lIIIIIlllIl("of7jb8s8igkvczB0fJT6VdXdd9518KWOfQZw3RtMn7rBKSLKXrdeTg==", "ClqIe");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[65]] = PointsCommand.lIIIIlIIIIl("KAAwCSUiADBUNCoMLQ43axcmFyszACc=", "EeCzD");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[66]] = PointsCommand.lIIIIIlllIl("IqaTMxenksg=", "ZQDlV");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[67]] = PointsCommand.lIIIIIlllIl("hHrG00IwfaHsJsS0FBylPA==", "XGVQG");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[68]] = PointsCommand.lIIIIlIIIIl("NAwxEiY+DDFPNzYALBU0dxsnDCgvDA==", "YiBaG");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[69]] = PointsCommand.lIIIIlIIIIl("WC0SCwla", "dCsfl");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[70]] = PointsCommand.lIIIIIllllI("LMdZDdrecd1tkEBBrQXvkA==", "QqGba");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[71]] = PointsCommand.lIIIIIlllIl("5RLfqAmNLaFwkSkW2RH/8xSH9RsJ7SEY", "ujWsS");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[72]] = PointsCommand.lIIIIIllllI("mcTK1sSsdFst4tOgxHxBzw==", "lmzYM");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[73]] = PointsCommand.lIIIIIlllIl("bDB7Xp6Xr4SbTId4fzevXzv2u+qMdXEK", "lboul");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[74]] = PointsCommand.lIIIIIllllI("8Qvb0GqBsvxQO4SIlmjSOsp2QbC4NSiArXjxetf7Pus=", "eRiIj");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[75]] = PointsCommand.lIIIIIlllIl("JwVoGnJm71ZMytP+YbMdGL8g/99aDgBLz7yIIExP2GjSYxZQGn6/9Q==", "hTZpo");
        PointsCommand.lIllIIIIl[PointsCommand.llIIllllI[76]] = PointsCommand.lIIIIIllllI("3oNSAGiGAInDL4qqrbs9ghxKQsk/aTsfvnRQHMOIG+w=", "lQfsJ");
    }

    private static boolean lIIllIllIlI(int n) {
        return n != 0;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)llIIllllI[39], (String)string);
    }

    private static void lIIllIllIIl() {
        llIIllllI = new int[78];
        PointsCommand.llIIllllI[0] = " ".length();
        PointsCommand.llIIllllI[1] = "  ".length() & ("  ".length() ^ -" ".length());
        PointsCommand.llIIllllI[2] = "  ".length();
        PointsCommand.llIIllllI[3] = "   ".length();
        PointsCommand.llIIllllI[4] = -" ".length();
        PointsCommand.llIIllllI[5] = 5 ^ 1;
        PointsCommand.llIIllllI[6] = 40 + 82 - -22 + 44 ^ 133 + 7 - -22 + 23;
        PointsCommand.llIIllllI[7] = 164 + 52 - 189 + 141 ^ 158 + 131 - 254 + 139;
        PointsCommand.llIIllllI[8] = 5 ^ 2;
        PointsCommand.llIIllllI[9] = 0x6E ^ 0x66;
        PointsCommand.llIIllllI[10] = 67 + 19 - 65 + 124 ^ 128 + 150 - 201 + 75;
        PointsCommand.llIIllllI[11] = 8 ^ 0 ^ "  ".length();
        PointsCommand.llIIllllI[12] = 0xA4 ^ 0xAF;
        PointsCommand.llIIllllI[13] = 125 + 182 - 165 + 65 ^ 193 + 46 - 116 + 72;
        PointsCommand.llIIllllI[14] = 2 + 105 - 59 + 88 ^ 0 + 71 - 31 + 93;
        PointsCommand.llIIllllI[15] = 59 + 108 - 32 + 8 ^ 74 + 66 - 17 + 6;
        PointsCommand.llIIllllI[16] = 0x3C ^ 0x33;
        PointsCommand.llIIllllI[17] = 0xA6 ^ 0xB6;
        PointsCommand.llIIllllI[18] = 103 + 121 - 222 + 170 ^ 41 + 137 - 109 + 120;
        PointsCommand.llIIllllI[19] = 0x4F ^ 0x5D;
        PointsCommand.llIIllllI[20] = 38 + 183 - 82 + 71 ^ 157 + 151 - 222 + 107;
        PointsCommand.llIIllllI[21] = 0x7E ^ 0x6A;
        PointsCommand.llIIllllI[22] = 6 ^ 0x5A ^ (0xFA ^ 0xB3);
        PointsCommand.llIIllllI[23] = 28 + 32 - -14 + 115 ^ 7 + 34 - -56 + 74;
        PointsCommand.llIIllllI[24] = 0xFE ^ 0x82 ^ (0x26 ^ 0x4D);
        PointsCommand.llIIllllI[25] = 0x66 ^ 0x7E;
        PointsCommand.llIIllllI[26] = 0x9D ^ 0x84;
        PointsCommand.llIIllllI[27] = 43 + 124 - 166 + 141 ^ 124 + 102 - 122 + 44;
        PointsCommand.llIIllllI[28] = 0x13 ^ 8;
        PointsCommand.llIIllllI[29] = 0x8F ^ 0x93;
        PointsCommand.llIIllllI[30] = 0x84 ^ 0x99;
        PointsCommand.llIIllllI[31] = 39 + 92 - 45 + 54 ^ 117 + 45 - 56 + 40;
        PointsCommand.llIIllllI[32] = 0xB2 ^ 0xAD;
        PointsCommand.llIIllllI[33] = 0xFB ^ 0x8E ^ (0x19 ^ 0x4C);
        PointsCommand.llIIllllI[34] = 0x4B ^ 0x6A;
        PointsCommand.llIIllllI[35] = 0x9C ^ 0xC5 ^ (0x47 ^ 0x3C);
        PointsCommand.llIIllllI[36] = 0x35 ^ 0x16;
        PointsCommand.llIIllllI[37] = 0xC5 ^ 0xAD ^ (0xDF ^ 0x93);
        PointsCommand.llIIllllI[38] = 117 + 105 - 194 + 149 ^ 62 + 5 - -28 + 53;
        PointsCommand.llIIllllI[39] = 0x3D ^ 0x6B ^ (0x35 ^ 0x45);
        PointsCommand.llIIllllI[40] = 1 ^ 0x29 ^ (0x35 ^ 0x3A);
        PointsCommand.llIIllllI[41] = 0x57 ^ 0x7F;
        PointsCommand.llIIllllI[42] = 0x5F ^ 0x76;
        PointsCommand.llIIllllI[43] = 0x27 ^ 0xD;
        PointsCommand.llIIllllI[44] = 0xF5 ^ 0xA0 ^ (0x1C ^ 0x62);
        PointsCommand.llIIllllI[45] = 0x6B ^ 0x47;
        PointsCommand.llIIllllI[46] = 0x19 ^ 0x34;
        PointsCommand.llIIllllI[47] = 0xF ^ 0x41 ^ (0xA2 ^ 0xC2);
        PointsCommand.llIIllllI[48] = 0x2A ^ 0x31 ^ (0x37 ^ 3);
        PointsCommand.llIIllllI[49] = 0xB6 ^ 0x86;
        PointsCommand.llIIllllI[50] = 0x5D ^ 0x6C;
        PointsCommand.llIIllllI[51] = 0x13 ^ 0x21;
        PointsCommand.llIIllllI[52] = 0xAE ^ 0x98 ^ (0x36 ^ 0x33);
        PointsCommand.llIIllllI[53] = 0xAA ^ 0x9E;
        PointsCommand.llIIllllI[54] = 0x1B ^ 0x2E;
        PointsCommand.llIIllllI[55] = 0xE7 ^ 0xB2 ^ (0xF0 ^ 0x93);
        PointsCommand.llIIllllI[56] = 4 ^ 0x3A ^ (0x8A ^ 0x83);
        PointsCommand.llIIllllI[57] = 0x5C ^ 0x64;
        PointsCommand.llIIllllI[58] = 3 ^ 0x71 ^ (5 ^ 0x4E);
        PointsCommand.llIIllllI[59] = 0x29 ^ 0x13;
        PointsCommand.llIIllllI[60] = 0xFD ^ 0xC6;
        PointsCommand.llIIllllI[61] = 0x71 ^ 0x5E ^ (0xB0 ^ 0xA3);
        PointsCommand.llIIllllI[62] = 0xFF ^ 0xC2;
        PointsCommand.llIIllllI[63] = 0x5A ^ 0x64;
        PointsCommand.llIIllllI[64] = 89 + 141 - 161 + 77 ^ 3 + 60 - -49 + 61;
        PointsCommand.llIIllllI[65] = 0x76 ^ 0x3B ^ (0x90 ^ 0x9D);
        PointsCommand.llIIllllI[66] = 0x17 ^ 0x56;
        PointsCommand.llIIllllI[67] = 0xC7 ^ 0x95 ^ (0x5F ^ 0x4F);
        PointsCommand.llIIllllI[68] = 0x83 ^ 0xC0;
        PointsCommand.llIIllllI[69] = 145 + 205 - 212 + 104 ^ 46 + 33 - -83 + 20;
        PointsCommand.llIIllllI[70] = 0xD4 ^ 0x91;
        PointsCommand.llIIllllI[71] = 0xE7 ^ 0xA1;
        PointsCommand.llIIllllI[72] = 0x2F ^ 0x68;
        PointsCommand.llIIllllI[73] = 0x6A ^ 0x22;
        PointsCommand.llIIllllI[74] = 0x78 ^ 8 ^ (0xA5 ^ 0x9C);
        PointsCommand.llIIllllI[75] = 0x12 ^ 0x58;
        PointsCommand.llIIllllI[76] = 0x63 ^ 0x6B ^ (0x41 ^ 2);
        PointsCommand.llIIllllI[77] = 17 + 50 - 17 + 183 ^ 147 + 111 - 217 + 124;
    }

    public PointsCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }
}

