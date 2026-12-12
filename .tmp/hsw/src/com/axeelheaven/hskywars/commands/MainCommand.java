/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.chat.ClickEvent$Action
 *  org.bukkit.ChatColor
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.exception.HMenuException;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.CenterMessage;
import com.axeelheaven.hskywars.util.FancyMessage;
import com.axeelheaven.hskywars.util.License;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.md_5.bungee.api.chat.ClickEvent;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MainCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llllI;
    private static final /* synthetic */ int[] lIIlllI;

    private static String lIIIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIlllII(int n) {
        return n != 0;
    }

    private static boolean llIllIll(int n, int n2) {
        return n < n2;
    }

    private static boolean llIllllI(int n) {
        return n == 0;
    }

    public MainCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIIIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlllI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlllI[1];
        while (MainCommand.llIllIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((65 + 65 - 124 + 183 ^ 115 + 117 - 121 + 74) > " ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lIIlllI[39], (String)string);
    }

    private static void llIllIlI() {
        lIIlllI = new int[56];
        MainCommand.lIIlllI[0] = " ".length();
        MainCommand.lIIlllI[1] = (0x18 ^ 0x7B ^ (0xA ^ 0x2C)) & (0x20 ^ 0x1A ^ 90 + 78 - 83 + 42 ^ -" ".length());
        MainCommand.lIIlllI[2] = -" ".length();
        MainCommand.lIIlllI[3] = "  ".length();
        MainCommand.lIIlllI[4] = "   ".length();
        MainCommand.lIIlllI[5] = 44 + 8 - 38 + 164 ^ 164 + 25 - 25 + 18;
        MainCommand.lIIlllI[6] = 0x25 ^ 0x20;
        MainCommand.lIIlllI[7] = 0x7A ^ 0x7C;
        MainCommand.lIIlllI[8] = 173 + 113 - 134 + 30 ^ 48 + 173 - 118 + 74;
        MainCommand.lIIlllI[9] = 0x4D ^ 0x45;
        MainCommand.lIIlllI[10] = 0xCF ^ 0xC6;
        MainCommand.lIIlllI[11] = 0x6A ^ 0x60;
        MainCommand.lIIlllI[12] = 98 + 39 - 26 + 39 ^ 58 + 98 - 103 + 104;
        MainCommand.lIIlllI[13] = 0x25 ^ 0x29;
        MainCommand.lIIlllI[14] = 0xB2 ^ 0xBF;
        MainCommand.lIIlllI[15] = 0x16 ^ 0x18;
        MainCommand.lIIlllI[16] = 0x1F ^ 0x10;
        MainCommand.lIIlllI[17] = 0x45 ^ 0x68 ^ (0x30 ^ 0xD);
        MainCommand.lIIlllI[18] = 0x55 ^ 0x44;
        MainCommand.lIIlllI[19] = 0xC ^ 0x1E;
        MainCommand.lIIlllI[20] = 0x91 ^ 0x82;
        MainCommand.lIIlllI[21] = 0x10 ^ 4;
        MainCommand.lIIlllI[22] = 0x4C ^ 0x40 ^ (0xA6 ^ 0xBF);
        MainCommand.lIIlllI[23] = 0x4C ^ 0x12 ^ (0xED ^ 0xA5);
        MainCommand.lIIlllI[24] = 0xC7 ^ 0xAD ^ (0xD1 ^ 0xAC);
        MainCommand.lIIlllI[25] = 0xA ^ 0x12;
        MainCommand.lIIlllI[26] = 64 + 41 - 101 + 153 ^ 28 + 59 - 69 + 114;
        MainCommand.lIIlllI[27] = 73 + 122 - 11 + 5 ^ 155 + 137 - 169 + 44;
        MainCommand.lIIlllI[28] = 0x55 ^ 0x4E;
        MainCommand.lIIlllI[29] = 0xAA ^ 0xB6;
        MainCommand.lIIlllI[30] = 0x58 ^ 0x45;
        MainCommand.lIIlllI[31] = 61 + 50 - 17 + 124 ^ 49 + 25 - -113 + 9;
        MainCommand.lIIlllI[32] = 0x65 ^ 0x78 ^ "  ".length();
        MainCommand.lIIlllI[33] = 0x30 ^ 0x10;
        MainCommand.lIIlllI[34] = 25 + 130 - 92 + 98 ^ 80 + 23 - 5 + 30;
        MainCommand.lIIlllI[35] = 0x56 ^ 0x74;
        MainCommand.lIIlllI[36] = 0x2E ^ 0xD;
        MainCommand.lIIlllI[37] = 0xBC ^ 0x98;
        MainCommand.lIIlllI[38] = 0xFA ^ 0xC3 ^ (0xD ^ 0x11);
        MainCommand.lIIlllI[39] = 18 + 127 - -31 + 3 ^ 17 + 72 - -28 + 32;
        MainCommand.lIIlllI[40] = 141 + 136 - 217 + 131 ^ 30 + 105 - 4 + 21;
        MainCommand.lIIlllI[41] = 0x9D ^ 0xB5;
        MainCommand.lIIlllI[42] = 0xE0 ^ 0x9E ^ (0x56 ^ 1);
        MainCommand.lIIlllI[43] = 0xE9 ^ 0xC3;
        MainCommand.lIIlllI[44] = 0xA ^ 0x21;
        MainCommand.lIIlllI[45] = (0xA0 ^ 0xAB) & ~(0x2F ^ 0x24) ^ (0x10 ^ 0x3C);
        MainCommand.lIIlllI[46] = 0xC0 ^ 0x9B ^ (0x16 ^ 0x60);
        MainCommand.lIIlllI[47] = 0x55 ^ 0x7B;
        MainCommand.lIIlllI[48] = 0x24 ^ 0xB;
        MainCommand.lIIlllI[49] = 0xBD ^ 0x8D;
        MainCommand.lIIlllI[50] = 0x52 ^ 0x63;
        MainCommand.lIIlllI[51] = 0x6D ^ 0x5F;
        MainCommand.lIIlllI[52] = 0x13 ^ 0x20;
        MainCommand.lIIlllI[53] = 0x48 ^ 1 ^ (0xED ^ 0x90);
        MainCommand.lIIlllI[54] = 0x6F ^ 0x5A;
        MainCommand.lIIlllI[55] = 0x74 ^ 0x45 ^ (0xC7 ^ 0xC0);
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string2, String[] stringArray) {
        if (MainCommand.llIllIll(stringArray.length, lIIlllI[0])) {
            this.plugin.getMessages(null).getStringList(llllI[lIIlllI[1]]).forEach(string -> commandSender.sendMessage(this.plugin.text((String)string)));
            return lIIlllI[0];
        }
        String string3 = stringArray[lIIlllI[1]].toLowerCase();
        int n = lIIlllI[2];
        switch (string3.hashCode()) {
            case -906335517: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[0]]) ? 1 : 0)) break;
                n = lIIlllI[1];
                "".length();
                if (" ".length() > -" ".length()) break;
                return ((0x7B ^ 0x7F ^ (0 ^ 0x64)) & (23 + 172 - 75 + 94 ^ 31 + 175 - 31 + 7 ^ -" ".length())) != 0;
            }
            case 3347807: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[3]]) ? 1 : 0)) break;
                n = lIIlllI[0];
                "".length();
                if (null == null) break;
                return ((0x6D ^ 0x46) & ~(0xA3 ^ 0x88)) != 0;
            }
            case 103782132: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[4]]) ? 1 : 0)) break;
                n = lIIlllI[3];
                "".length();
                if (((0xCB ^ 0x98) & ~(0xE7 ^ 0xB4)) <= ((0x3F ^ 6) & ~(0x57 ^ 0x6E))) break;
                return ((0xA5 ^ 0x9B) & ~(0x9E ^ 0xA0)) != 0;
            }
            case -1406328437: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[5]]) ? 1 : 0)) break;
                n = lIIlllI[4];
                "".length();
                if (((0xC0 ^ 0x92) & ~(0x3C ^ 0x6E)) == 0) break;
                return ((0x73 ^ 0x22) & ~(0x64 ^ 0x35)) != 0;
            }
            case -819951495: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[6]]) ? 1 : 0)) break;
                n = lIIlllI[5];
                "".length();
                if (null == null) break;
                return ((0x9F ^ 0x8D) & ~(0x45 ^ 0x57)) != 0;
            }
            case 94627080: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[7]]) ? 1 : 0)) break;
                n = lIIlllI[6];
                "".length();
                if ("  ".length() <= "   ".length()) break;
                return ((0x50 ^ 0x5A) & ~(0xE ^ 4)) != 0;
            }
            case -934641255: {
                if (!MainCommand.llIlllII(string3.equals(llllI[lIIlllI[8]]) ? 1 : 0)) break;
                n = lIIlllI[7];
            }
        }
        switch (n) {
            case 0: {
                Player player = (Player)commandSender;
                HData hData = this.plugin.getGameManager().getData(player);
                if (MainCommand.llIllllI(commandSender.isOp() ? 1 : 0)) {
                    commandSender.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllI[lIIlllI[9]])));
                    "".length();
                    if (((0x72 ^ 0x25) & ~(0xCD ^ 0x9A)) == 0) break;
                    return ((0x76 ^ 0x21) & ~(0xF2 ^ 0xA5)) != 0;
                }
                if (MainCommand.llIllIll(stringArray.length, lIIlllI[3])) {
                    player.sendMessage(this.c(llllI[lIIlllI[10]]));
                    player.sendMessage(this.c(CenterMessage.getCenteredMessage(String.valueOf(new StringBuilder().append(llllI[lIIlllI[11]]).append(this.plugin.getRankManager().getSeason().getSeason())))));
                    player.sendMessage(this.c(llllI[lIIlllI[12]]));
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(llllI[lIIlllI[13]]).append(this.plugin.getUtil().formatTime((int)((this.plugin.getRankManager().getSeason().getTime() - System.currentTimeMillis()) / 1000L), hData.getString(DataType.LANG))))));
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(llllI[lIIlllI[14]]).append(this.plugin.getRankManager().getSeason().getSeason()))));
                    player.sendMessage(this.c(llllI[lIIlllI[15]]));
                    "".length();
                    if (-" ".length() != ((0x32 ^ 0x60 ^ (0xF4 ^ 0xB8)) & (0x4C ^ 0x16 ^ (0x7B ^ 0x3F) ^ -" ".length()))) break;
                    return ((0x29 ^ 0x72 ^ (0xE2 ^ 0x9C)) & (104 + 26 - -19 + 4 ^ 130 + 162 - 145 + 41 ^ -" ".length())) != 0;
                }
                if (MainCommand.llIlllII(stringArray[lIIlllI[0]].equalsIgnoreCase(llllI[lIIlllI[16]]) ? 1 : 0)) {
                    if (MainCommand.llIllllI(this.plugin.getUtil().isNumeric(stringArray[lIIlllI[3]]) ? 1 : 0)) {
                        player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(llllI[lIIlllI[17]])));
                        "".length();
                        if ((0x76 ^ 0x54 ^ (0x65 ^ 0x43)) > 0) break;
                        return ((0xC0 ^ 0xB2 ^ (0xD3 ^ 0xBA)) & (0x3B ^ 0x12 ^ (0x78 ^ 0x4A) ^ -" ".length())) != 0;
                    }
                    int n2 = Integer.parseInt(stringArray[lIIlllI[3]]);
                    if (MainCommand.lllIIIII(n2, (int)((this.plugin.getRankManager().getSeason().getTime() - System.currentTimeMillis()) / 1000L))) {
                        player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(llllI[lIIlllI[18]])));
                        "".length();
                        if (-" ".length() <= (0xEB ^ 0xA7 ^ (0xA ^ 0x42))) break;
                        return ((0x44 ^ 0x15 ^ (0x18 ^ 0x2B)) & (0xC6 ^ 0x94 ^ (0x4D ^ 0x7D) ^ -" ".length())) != 0;
                    }
                    long l = (long)n2 * 1000L;
                    this.plugin.getRankManager().getSeason().setTime(this.plugin.getRankManager().getSeason().getTime() - l);
                    "".length();
                    if (null == null) break;
                    return ("  ".length() & ~"  ".length()) != 0;
                }
                player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(llllI[lIIlllI[19]]).append(string2).append(llllI[lIIlllI[20]])));
                "".length();
                if (null == null) break;
                return ((0xEE ^ 0xC6) & ~(0x26 ^ 0xE)) != 0;
            }
            case 1: 
            case 2: {
                Player player = (Player)commandSender;
                HData hData = this.plugin.getGameManager().getData(player);
                if (MainCommand.llIllllI(commandSender.hasPermission(llllI[lIIlllI[21]]) ? 1 : 0)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllI[lIIlllI[22]])));
                    return lIIlllI[0];
                }
                if (MainCommand.llIllIll(stringArray.length, lIIlllI[3])) {
                    player.sendMessage(this.c(llllI[lIIlllI[23]]));
                    "".length();
                    if ((0xC4 ^ 0xC0) >= " ".length()) break;
                    return ((0xFB ^ 0x98) & ~(0x6A ^ 9)) != 0;
                }
                try {
                    this.plugin.getMenuManager().getMenuException(player, stringArray[lIIlllI[0]]).open();
                    "".length();
                    "".length();
                }
                catch (HMenuException hMenuException) {
                    player.sendMessage(this.c(llllI[lIIlllI[24]]));
                    "".length();
                    if (-"   ".length() < 0) break;
                    return ((76 + 127 - -4 + 36 ^ 158 + 168 - 297 + 146) & (0x2C ^ 0x54 ^ (0x8B ^ 0xAF) ^ -" ".length())) != 0;
                }
                if (((64 + 66 - -48 + 21 ^ 27 + 102 - 46 + 57) & (0x16 ^ 0x58 ^ (0x8E ^ 0x8B) ^ -" ".length())) == 0) break;
                return ((69 + 67 - 65 + 75 ^ 38 + 19 - -20 + 56) & (43 + 69 - 98 + 151 ^ 73 + 122 - 112 + 95 ^ -" ".length())) != 0;
            }
            case 3: {
                String[] stringArray2 = new String[lIIlllI[0]];
                stringArray2[MainCommand.lIIlllI[1]] = llllI[lIIlllI[26]];
                new FancyMessage(llllI[lIIlllI[25]]).hover(stringArray2).click(ClickEvent.Action.OPEN_URL, llllI[lIIlllI[27]]).build().send(commandSender);
                "".length();
                if (-" ".length() == -" ".length()) break;
                return ((0x7C ^ 0x50) & ~(0xD ^ 0x21)) != 0;
            }
            case 4: {
                String string4;
                if (MainCommand.llIllllI(commandSender.getName().equals(llllI[lIIlllI[28]]) ? 1 : 0)) {
                    commandSender.sendMessage(this.c(llllI[lIIlllI[29]]));
                    "".length();
                    if ("   ".length() > 0) break;
                    return ((98 + 31 - 88 + 106 ^ 112 + 51 - 78 + 57) & (96 + 104 - 122 + 49 ^ (0x24 ^ 0x46) ^ -" ".length())) != 0;
                }
                License license = License.getInstance();
                commandSender.sendMessage(this.c(llllI[lIIlllI[30]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[31]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[32]]));
                commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(llllI[lIIlllI[33]]).append(this.plugin.getDescription().getVersion()))));
                commandSender.sendMessage(this.c(llllI[lIIlllI[34]]));
                StringBuilder stringBuilder = new StringBuilder().append(llllI[lIIlllI[35]]);
                if (MainCommand.llIlllII(license.getUserName().equals(license.getUSER()) ? 1 : 0)) {
                    string4 = llllI[lIIlllI[36]];
                    "".length();
                    if (((0xE ^ 0x35) & ~(0x59 ^ 0x62)) <= -" ".length()) {
                        return ((0x3E ^ 0x6A) & ~(0x27 ^ 0x73)) != 0;
                    }
                } else {
                    string4 = license.getUserName();
                }
                commandSender.sendMessage(this.c(String.valueOf(stringBuilder.append(string4).append(llllI[lIIlllI[37]]).append(license.getUSER()))));
                commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(llllI[lIIlllI[38]]).append(license.getUNIQUEID()))));
                commandSender.sendMessage(this.c(llllI[lIIlllI[39]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[40]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[41]]));
                "".length();
                if (-" ".length() == -" ".length()) break;
                return ((0xD9 ^ 0x8F ^ (0x6A ^ 0x2A)) & (113 + 107 - 208 + 133 ^ 97 + 23 - 63 + 78 ^ -" ".length())) != 0;
            }
            case 5: {
                if (MainCommand.llIllllI(commandSender.getName().equals(llllI[lIIlllI[42]]) ? 1 : 0)) {
                    commandSender.sendMessage(this.c(llllI[lIIlllI[43]]));
                    "".length();
                    if (-" ".length() <= (0x7E ^ 0x7A)) break;
                    return ((0xC4 ^ 0x8E) & ~(0x75 ^ 0x3F)) != 0;
                }
                commandSender.sendMessage(this.c(llllI[lIIlllI[44]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[45]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[46]]));
                commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(llllI[lIIlllI[47]]).append(this.plugin.getArenaManager().getArenas().size()))));
                int n3 = lIIlllI[1];
                Iterator<Arena> iterator = this.plugin.getArenaManager().getArenas().values().iterator();
                while (MainCommand.llIlllII(iterator.hasNext() ? 1 : 0)) {
                    Arena arena = iterator.next();
                    n3 += arena.getMaxPlayers();
                    "".length();
                    if ((0x29 ^ 0x2D) >= -" ".length()) continue;
                    return ((0x26 ^ 0x35) & ~(0x71 ^ 0x62) & ~((0xBB ^ 0x95) & ~(0xB8 ^ 0x96))) != 0;
                }
                commandSender.sendMessage(this.c(String.valueOf(new StringBuilder().append(llllI[lIIlllI[48]]).append(n3))));
                commandSender.sendMessage(this.c(llllI[lIIlllI[49]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[50]]));
                commandSender.sendMessage(this.c(llllI[lIIlllI[51]]));
                "".length();
                if (null == null) break;
                return ((0xDE ^ 0x9A) & ~(0xD9 ^ 0x9D)) != 0;
            }
            case 6: {
                if (MainCommand.llIllllI(commandSender.hasPermission(llllI[lIIlllI[52]]) ? 1 : 0) && MainCommand.llIlllII(commandSender instanceof Player)) {
                    Player player = (Player)commandSender;
                    HData hData = this.plugin.getGameManager().getData(player);
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllI[lIIlllI[53]])));
                    return lIIlllI[0];
                }
                this.plugin.getSettings().reload();
                this.plugin.getCages().reload();
                this.plugin.getCagesManager().reload();
                this.plugin.getWineffects().reload();
                this.plugin.getWinEffectManager().reload();
                this.plugin.reloadMessages();
                this.plugin.getItemManager().reload();
                this.plugin.getRankManager().save();
                this.plugin.getRanks().reload();
                this.plugin.getRankManager().reload();
                this.plugin.getSigns().reload();
                this.plugin.getSignManager().reload();
                this.plugin.getBalloons().reload();
                this.plugin.getBalloonManager().reload();
                this.plugin.getTrails().reload();
                this.plugin.getTrailManager().reload();
                this.plugin.getKillsounds().reload();
                this.plugin.getSoundManager().reload();
                this.plugin.getKilleffects().reload();
                this.plugin.getKillEffectManager().reload();
                this.plugin.getRewardManager().reload();
                this.plugin.getTaunts().reload();
                this.plugin.getTauntManager().reload();
                this.plugin.getMenuManager().reload();
                this.plugin.getTopManager().reload();
                this.plugin.getPerks().reload();
                this.plugin.getPerkManager().reload();
                this.plugin.getChestManager().reload();
                commandSender.sendMessage(this.c(llllI[lIIlllI[54]]));
            }
        }
        return lIIlllI[1];
    }

    private static boolean lllIIIII(int n, int n2) {
        return n > n2;
    }

    private static void llIlllI() {
        llllI = new String[lIIlllI[55]];
        MainCommand.llllI[MainCommand.lIIlllI[1]] = MainCommand.lIIIIll("NRU8OCI/FTxlMC8vJy4vKA==", "XpOKC");
        MainCommand.llllI[MainCommand.lIIlllI[0]] = MainCommand.lIIIIll("GyQTIT0G", "hArRR");
        MainCommand.llllI[MainCommand.lIIlllI[3]] = MainCommand.lIIIlII("3FUcQk2v0q4=", "sZflE");
        MainCommand.llllI[MainCommand.lIIlllI[4]] = MainCommand.lIIIlIl("AyMVkbjeWsE=", "EsRZs");
        MainCommand.llllI[MainCommand.lIIlllI[5]] = MainCommand.lIIIlIl("tEG51g/jLEw=", "dDduS");
        MainCommand.llllI[MainCommand.lIIlllI[6]] = MainCommand.lIIIlIl("OiQl/y7LjgQ=", "nrUrD");
        MainCommand.llllI[MainCommand.lIIlllI[7]] = MainCommand.lIIIlII("Y94aHmV894o=", "eIWbf");
        MainCommand.llllI[MainCommand.lIIlllI[8]] = MainCommand.lIIIlII("W7eSzSqsiqQ=", "eFnHu");
        MainCommand.llllI[MainCommand.lIIlllI[9]] = MainCommand.lIIIlIl("EIdEVqcXPICHzBPJaNMb/61ha3fAZwAFQ01wpmYC02k=", "nIqxU");
        MainCommand.llllI[MainCommand.lIIlllI[10]] = MainCommand.lIIIlIl("J0Z/rzueNwA=", "RTlau");
        MainCommand.llllI[MainCommand.lIIlllI[11]] = MainCommand.lIIIlIl("v5rXI1xBTl8k7amv2WLP/g==", "Mjgwk");
        MainCommand.llllI[MainCommand.lIIlllI[12]] = MainCommand.lIIIlIl("U2LkYLVWWP4=", "mypcy");
        MainCommand.llllI[MainCommand.lIIlllI[13]] = MainCommand.lIIIlII("I43yvCuJ7GBTlevD7k0HTd5jBzQD4R2hc8SvGAoCIag=", "vnoes");
        MainCommand.llllI[MainCommand.lIIlllI[14]] = MainCommand.lIIIIll("ZXR5aC3igadyaCgCMCA8Ky8xch0rIDY9IHRhYzM=", "ERNNA");
        MainCommand.llllI[MainCommand.lIIlllI[15]] = MainCommand.lIIIlIl("XPFZjDvjAzQ=", "kXSSA");
        MainCommand.llllI[MainCommand.lIIlllI[16]] = MainCommand.lIIIIll("FCQuFw4D", "fACxx");
        MainCommand.llllI[MainCommand.lIIlllI[17]] = MainCommand.lIIIIll("MCIzdwwMKCJ3FgZtIzkWDD9mNkIfLCo+BkksKzgXBzlo", "iMFWb");
        MainCommand.llllI[MainCommand.lIIlllI[18]] = MainCommand.lIIIlII("dRnx4NXAzNV9ZFozJyzurn6pWmCUr25za9oOe7QBDYJ6krDVjz6dk7fHGz/fiQO+pDZalnCuTbQ=", "iENFo");
        MainCommand.llllI[MainCommand.lIIlllI[19]] = MainCommand.lIIIlII("QZPqxqoMU+E=", "ppElj");
        MainCommand.llllI[MainCommand.lIIlllI[20]] = MainCommand.lIIIlIl("2rYVJy5d5g6P1n7IEGPJZhj58M8Wm3jZZQqALDKssbg=", "peXup");
        MainCommand.llllI[MainCommand.lIIlllI[21]] = MainCommand.lIIIlII("GnF6wGS+0vDw7kQBJdVl7/xto5YafaCw", "zAgCG");
        MainCommand.llllI[MainCommand.lIIlllI[22]] = MainCommand.lIIIlII("kLDW0y8cDUibmrChTQXkCA7B4eGZcq9uvCq7CyqFSNo=", "jgxfu");
        MainCommand.llllI[MainCommand.lIIlllI[23]] = MainCommand.lIIIIll("SypJEjtNJAMPOU11CAAhCHc=", "mIfaL");
        MainCommand.llllI[MainCommand.lIIlllI[24]] = MainCommand.lIIIIll("XjQWHytYOicZO1gzLRI9WDktA24dLysEOlY=", "xWBwN");
        MainCommand.llllI[MainCommand.lIIlllI[25]] = MainCommand.lIIIlII("dR76ad30AFpU/4xPfyIK7w1AZS36JZvaqgduoCfb2oAlZxvjgziVsA==", "HRkGX");
        MainCommand.llllI[MainCommand.lIIlllI[26]] = MainCommand.lIIIlIl("z4pN4wuC065u7m6Ny0tSsQ==", "FoODp");
        MainCommand.llllI[MainCommand.lIIlllI[27]] = MainCommand.lIIIlIl("BRi+ieeX3v2asv0QL02cwcVaR+vBHGs6Aq11mLak/zlsEQegIvTLuvH8DCRvUkxY", "HvEPa");
        MainCommand.llllI[MainCommand.lIIlllI[28]] = MainCommand.lIIIlIl("YxbZ2hvz7nKTFqo2lQyAVg==", "fzdoF");
        MainCommand.llllI[MainCommand.lIIlllI[29]] = MainCommand.lIIIIll("ZAk7GSJiCQMYOS0eQhc0IQ8RBXc2AgsFdysEBBklLwsWHzgsRA==", "BjbvW");
        MainCommand.llllI[MainCommand.lIIlllI[30]] = MainCommand.lIIIlIl("L7vjsu7r3z8=", "gkbBS");
        MainCommand.llllI[MainCommand.lIIlllI[31]] = MainCommand.lIIIlII("4Yd9vxGKW1lKENfs8MvxwUoQ1+zwy/HBShDX7PDL8cELj3Axcz3UFA==", "RBnnW");
        MainCommand.llllI[MainCommand.lIIlllI[32]] = MainCommand.lIIIlII("8gykUaGL9/0=", "mafOk");
        MainCommand.llllI[MainCommand.lIIlllI[33]] = MainCommand.lIIIlIl("SeGXg3AtfeByb9I4VO+SDYvByY4zOv732OiB1g8UXnVpza+KxKozlQ==", "fnouI");
        MainCommand.llllI[MainCommand.lIIlllI[34]] = MainCommand.lIIIlII("p/qZhv7cTLQ=", "osjBJ");
        MainCommand.llllI[MainCommand.lIIlllI[35]] = MainCommand.lIIIlII("UNkJnxNBI+FR9EMGxfCJOQ==", "CdPhP");
        MainCommand.llllI[MainCommand.lIIlllI[36]] = MainCommand.lIIIlII("96d1549e88M=", "GoNnH");
        MainCommand.llllI[MainCommand.lIIlllI[37]] = MainCommand.lIIIlII("qhP5NML/arc=", "uarvD");
        MainCommand.llllI[MainCommand.lIIlllI[38]] = MainCommand.lIIIIll("MwQ1GgoYCiZUQBY=", "wkBtf");
        MainCommand.llllI[MainCommand.lIIlllI[39]] = MainCommand.lIIIlII("QKlw2Cl30EA=", "VibAI");
        MainCommand.llllI[MainCommand.lIIlllI[40]] = MainCommand.lIIIlIl("L93ycEhI4cqdX1rVNw74Zp1fWtU3DvhmnV9a1TcO+GZJVC6XAto8MQ==", "QqAya");
        MainCommand.llllI[MainCommand.lIIlllI[41]] = MainCommand.lIIIIll("", "mfRUw");
        MainCommand.llllI[MainCommand.lIIlllI[42]] = MainCommand.lIIIlIl("XEcm3nmi+YThjuKrb7/0cQ==", "PEQGz");
        MainCommand.llllI[MainCommand.lIIlllI[43]] = MainCommand.lIIIlII("Z0c9geI3EeHEscLQ4uTSC21RBhBY/VIJ39hXqT/1dj6if9I3MZZSnA==", "cWGFJ");
        MainCommand.llllI[MainCommand.lIIlllI[44]] = MainCommand.lIIIlII("2MhL3ihG8lE=", "vVJOB");
        MainCommand.llllI[MainCommand.lIIlllI[45]] = MainCommand.lIIIlII("hXPMCu4IhFQdaA88Egkw7R1oDzwSCTDtHWgPPBIJMO3ussTFn42y9A==", "UzljD");
        MainCommand.llllI[MainCommand.lIIlllI[46]] = MainCommand.lIIIlII("8TfG1rLBH6A=", "LOfXA");
        MainCommand.llllI[MainCommand.lIIlllI[47]] = MainCommand.lIIIIll("NDMkBUhfMw==", "yRTvh");
        MainCommand.llllI[MainCommand.lIIlllI[48]] = MainCommand.lIIIIll("GiQlKhQ4aAkyATloYjI=", "JHDSq");
        MainCommand.llllI[MainCommand.lIIlllI[49]] = MainCommand.lIIIlII("aT3Aw5DEs8Q=", "hRrsm");
        MainCommand.llllI[MainCommand.lIIlllI[50]] = MainCommand.lIIIIll("blZxBVllTHpFWWVMekVZZUx6RVllTHpFWWVMekVZZUx6RQ==", "HaWht");
        MainCommand.llllI[MainCommand.lIIlllI[51]] = MainCommand.lIIIIll("", "ENlxk");
        MainCommand.llllI[MainCommand.lIIlllI[52]] = MainCommand.lIIIlIl("5ffVGDgCt2jOoeYj5JAnQkRQ3BgQggnY", "AeyRQ");
        MainCommand.llllI[MainCommand.lIIlllI[53]] = MainCommand.lIIIlIl("rWGrZfGu4uItEPGtGDXLuOvZwbFCYtk+kYKC6HYWd6g=", "GJoPd");
        MainCommand.llllI[MainCommand.lIIlllI[54]] = MainCommand.lIIIlII("N/lEikKjReFbn32S6MpMUpkFvHjnVSZ1AO1xvYN9o+zhs0FY1eEEtu4wvlg9Fp9A8Lqdob5HmAAemGfjbFDQG/SY/cpf1i1cQSMlqR1Zs+eTS1GbSmzTpg==", "eahFE");
    }

    static {
        MainCommand.llIllIlI();
        MainCommand.llIlllI();
    }

    private static String lIIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlllI[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

