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
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.queue.Queue;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class JoinCommand
implements CommandExecutor {
    private static final /* synthetic */ int[] lIIIlll;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIIIlI;

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (JoinCommand.lIllllII(commandSender instanceof Player)) {
            return lIIIlll[0];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (JoinCommand.lIlllllI(stringArray.length, lIIIlll[0])) {
            player.sendMessage(this.c(lIIIIlI[lIIIlll[1]]));
            return lIIIlll[0];
        }
        String string2 = stringArray[lIIIlll[1]].toLowerCase();
        int n = lIIIlll[2];
        switch (string2.hashCode()) {
            case 3347807: {
                if (!JoinCommand.llIIIIII(string2.equals(lIIIIlI[lIIIlll[0]]) ? 1 : 0)) break;
                n = lIIIlll[1];
                "".length();
                if ("   ".length() > 0) break;
                return ((124 + 96 - 219 + 142 ^ 28 + 11 - -66 + 44) & (6 ^ 0x75 ^ (0xAB ^ 0xC2) ^ -" ".length())) != 0;
            }
            case -938285885: {
                if (!JoinCommand.llIIIIII(string2.equals(lIIIIlI[lIIIlll[3]]) ? 1 : 0)) break;
                n = lIIIlll[0];
            }
        }
        switch (n) {
            case 0: {
                if (JoinCommand.lIlllllI(stringArray.length, lIIIlll[3])) {
                    player.sendMessage(this.c(lIIIIlI[lIIIlll[4]]));
                    "".length();
                    if (null == null) break;
                    return (" ".length() & ~" ".length()) != 0;
                }
                if (JoinCommand.llIIIIII(stringArray[lIIIlll[0]].equalsIgnoreCase(lIIIIlI[lIIIlll[5]]) ? 1 : 0)) {
                    MenuInterface menuInterface = this.plugin.getMenuManager().getArenasMenu(player);
                    if (JoinCommand.llIIIIlI(menuInterface)) {
                        "".length();
                        if (-(0xC9 ^ 0xA1 ^ (0x5A ^ 0x36)) < 0) break;
                        return ((86 + 25 - -25 + 54 ^ 46 + 94 - 1 + 15) & (0x3E ^ 0x39 ^ (0x6C ^ 0x4F) ^ -" ".length())) != 0;
                    }
                    this.plugin.getGameManager().getArenasMenu().put(player, ArenaType.SOLO);
                    "".length();
                    menuInterface.open();
                    "".length();
                    "".length();
                    if ("   ".length() >= " ".length()) break;
                    return ((6 ^ 0x2E) & ~(0x81 ^ 0xA9)) != 0;
                }
                if (JoinCommand.llIIIIII(stringArray[lIIIlll[0]].equalsIgnoreCase(lIIIIlI[lIIIlll[6]]) ? 1 : 0)) {
                    MenuInterface menuInterface = this.plugin.getMenuManager().getArenasMenu(player);
                    if (JoinCommand.llIIIIlI(menuInterface)) {
                        "".length();
                        if (null == null) break;
                        return ((0xFD ^ 0xC0 ^ (0x42 ^ 0x79)) & (107 + 130 - 122 + 56 ^ 29 + 99 - -28 + 17 ^ -" ".length())) != 0;
                    }
                    this.plugin.getGameManager().getArenasMenu().put(player, ArenaType.RANKED);
                    "".length();
                    menuInterface.open();
                    "".length();
                    "".length();
                    if (-(0x9D ^ 0x99) <= 0) break;
                    return ((0x5D ^ 0x7F) & ~(0x6D ^ 0x4F)) != 0;
                }
                if (JoinCommand.llIIIIII(stringArray[lIIIlll[0]].equalsIgnoreCase(lIIIIlI[lIIIlll[7]]) ? 1 : 0)) {
                    MenuInterface menuInterface = this.plugin.getMenuManager().getArenasMenu(player);
                    if (JoinCommand.llIIIIlI(menuInterface)) {
                        "".length();
                        if (-"   ".length() <= 0) break;
                        return (" ".length() & ~" ".length()) != 0;
                    }
                    this.plugin.getGameManager().getArenasMenu().put(player, ArenaType.TEAM);
                    "".length();
                    menuInterface.open();
                    "".length();
                    "".length();
                    if ((0x76 ^ 0x72) >= -" ".length()) break;
                    return ((0xAE ^ 0x9C) & ~(0x52 ^ 0x60)) != 0;
                }
                player.sendMessage(this.c(lIIIIlI[lIIIlll[8]]));
                "".length();
                if ("   ".length() >= -" ".length()) break;
                return ((0xCA ^ 0x9E ^ "   ".length()) & (0x93 ^ 0xB6 ^ (0x53 ^ 0x21) ^ -" ".length())) != 0;
            }
            case 1: {
                if (JoinCommand.llIIIlII(hData.getObject(DataType.ARENA))) {
                    "".length();
                    if (((0x1F ^ 0x28 ^ (0xB5 ^ 0xAF)) & (57 + 62 - -61 + 53 ^ 65 + 167 - 217 + 181 ^ -" ".length())) == 0) break;
                    return ((0xE8 ^ 0xC5 ^ (0x1C ^ 6)) & (154 + 44 - 72 + 29 ^ 130 + 134 - 224 + 132 ^ -" ".length())) != 0;
                }
                if (JoinCommand.llIIIllI(stringArray.length, lIIIlll[3])) {
                    if (JoinCommand.llIIIIII(stringArray[lIIIlll[0]].equalsIgnoreCase(lIIIIlI[lIIIlll[9]]) ? 1 : 0)) {
                        Arena arena = Queue.getInstance().getArena(ArenaType.SOLO);
                        if (JoinCommand.llIIIIlI(arena)) {
                            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlI[lIIIlll[10]])));
                            "".length();
                            if ("   ".length() != " ".length()) break;
                            return ((49 + 182 - 150 + 163 ^ 26 + 156 - 86 + 73) & (182 + 123 - 91 + 25 ^ 51 + 127 - 24 + 24 ^ -" ".length())) != 0;
                        }
                        arena.addPlayer(player);
                        "".length();
                        "".length();
                        if ("  ".length() != 0) break;
                        return ((151 + 102 - 89 + 45 ^ 27 + 45 - 41 + 123) & (77 + 126 - 166 + 99 ^ 47 + 135 - 103 + 116 ^ -" ".length())) != 0;
                    }
                    if (JoinCommand.llIIIIII(stringArray[lIIIlll[0]].equalsIgnoreCase(lIIIIlI[lIIIlll[11]]) ? 1 : 0)) {
                        Arena arena = Queue.getInstance().getArena(ArenaType.TEAM);
                        if (JoinCommand.llIIIIlI(arena)) {
                            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlI[lIIIlll[12]])));
                            "".length();
                            if ((35 + 44 - 64 + 117 ^ 43 + 4 - -8 + 73) >= 0) break;
                            return ((46 + 37 - -23 + 29 ^ 42 + 134 - 44 + 47) & (0x30 ^ 0x2C ^ (0xAE ^ 0x86) ^ -" ".length())) != 0;
                        }
                        arena.addPlayer(player);
                        "".length();
                        "".length();
                        if (" ".length() <= (0x7E ^ 0x4B ^ (0x5F ^ 0x6E))) break;
                        return ((0xC1 ^ 0x89 ^ (0x59 ^ 0x19)) & (0x30 ^ 0x2F ^ (0x32 ^ 0x25) ^ -" ".length())) != 0;
                    }
                    if (JoinCommand.llIIIIII(stringArray[lIIIlll[0]].equalsIgnoreCase(lIIIIlI[lIIIlll[13]]) ? 1 : 0)) {
                        Arena arena = Queue.getInstance().getArena(ArenaType.RANKED);
                        if (JoinCommand.llIIIIlI(arena)) {
                            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlI[lIIIlll[14]])));
                            "".length();
                            if ("  ".length() > 0) break;
                            return ((0x56 ^ 0x63) & ~(0x77 ^ 0x42)) != 0;
                        }
                        arena.addPlayer(player);
                        "".length();
                        "".length();
                        if (null == null) break;
                        return ((27 + 205 - 202 + 218 ^ 77 + 127 - 84 + 55) & (0x19 ^ 0x74 ^ (0x54 ^ 0x6E) ^ -" ".length())) != 0;
                    }
                    commandSender.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIIIIlI[lIIIlll[15]])));
                    "".length();
                    if (((0xBC ^ 0xA9) & ~(0x90 ^ 0x85)) == 0) break;
                    return ((0x96 ^ 0xA6) & ~(0x50 ^ 0x60)) != 0;
                }
                Arena arena = Queue.getInstance().getArena();
                if (JoinCommand.llIIIIlI(arena)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlI[lIIIlll[16]])));
                    "".length();
                    if ((80 + 91 - 89 + 61 ^ 120 + 39 - 25 + 4) > 0) break;
                    return ((157 + 113 - 202 + 158 ^ 25 + 193 - 106 + 87) & (0xFB ^ 0xB1 ^ (0xD9 ^ 0xB6) ^ -" ".length())) != 0;
                }
                arena.addPlayer(player);
                "".length();
                "".length();
                if ("   ".length() == "   ".length()) break;
                return ((0xB7 ^ 0x8E) & ~(0x55 ^ 0x6C)) != 0;
            }
            default: {
                Arena arena = this.plugin.getArenaManager().getArena(stringArray[lIIIlll[1]]);
                if (JoinCommand.llIIIIlI(arena)) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlI[lIIIlll[17]])));
                    "".length();
                    if (((0x1F ^ 0x2D) & ~(0x13 ^ 0x21)) >= 0) break;
                    return ((0x47 ^ 0x71) & ~(0x80 ^ 0xB6)) != 0;
                }
                arena.addPlayer(player);
                "".length();
            }
        }
        return lIIIlll[1];
    }

    public JoinCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIlIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlll[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        JoinCommand.lIlllIll();
        JoinCommand.lIllIIIl();
    }

    private static void lIllIIIl() {
        lIIIIlI = new String[lIIIlll[19]];
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[1]] = JoinCommand.lIlIIlll("azd76XBySQ/JxrzcbIQ9kPnm/EYqfdI3ypVKuqgqMDY=", "stdwe");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[0]] = JoinCommand.lIlIlIIl("Q4DC1BYDJ20=", "RpBFH");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[3]] = JoinCommand.lIlIlIlI("ASQXPice", "sEyZH");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[4]] = JoinCommand.lIlIlIIl("EgATYEO9YrVebChau54AE43BX/IiI52pTVDL+SCGFM8=", "QLvVm");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[5]] = JoinCommand.lIlIIlll("ETDeg1XuAsI=", "zgTOm");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[6]] = JoinCommand.lIlIIlll("cnvBpgMCriU=", "OLdLM");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[7]] = JoinCommand.lIlIIlll("D2EyH6VoHvg=", "zdafM");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[8]] = JoinCommand.lIlIIlll("Ng95yRPSrWd6FnxGkWvS398hKcfj3XBMNk58BYFPOnc=", "FQRoo");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[9]] = JoinCommand.lIlIIlll("zvK4F4PSR+I=", "IUVFn");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[10]] = JoinCommand.lIlIlIIl("4/tpEnYGpMTIPQQxVW1igsi0+7JWbvI3", "pxSxs");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[11]] = JoinCommand.lIlIIlll("mHLfKIrThK4=", "loUmY");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[12]] = JoinCommand.lIlIlIlI("FxUdNSQdFR1oKxUvDzQgFBE=", "zpnFE");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[13]] = JoinCommand.lIlIlIIl("y/UhH5+DCgc=", "FaVoV");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[14]] = JoinCommand.lIlIIlll("8em2Y+2kOtjrXxN1r2QXOr2Fgs8iQsrt", "AmnQe");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[15]] = JoinCommand.lIlIlIIl("qwVIxsghvsxIIjCHDM9l2F6v4UguFcjJJ68j/m8fkCM=", "ECYCe");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[16]] = JoinCommand.lIlIlIlI("Oy8eIDkxLx59NjkVDCE9OCs=", "VJmSX");
        JoinCommand.lIIIIlI[JoinCommand.lIIIlll[17]] = JoinCommand.lIlIlIIl("76Ja5LMuc6/Ztt+9HzVjJZwnFieSCH0K", "fMFEf");
    }

    private static boolean lIllllII(int n) {
        return n == 0;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lIIIlll[18], (String)string);
    }

    private static void lIlllIll() {
        lIIIlll = new int[20];
        JoinCommand.lIIIlll[0] = " ".length();
        JoinCommand.lIIIlll[1] = (0xD ^ 0x2C ^ (0xA7 ^ 0xBD)) & (157 + 137 - 276 + 159 ^ 84 + 34 - 79 + 99 ^ -" ".length());
        JoinCommand.lIIIlll[2] = -" ".length();
        JoinCommand.lIIIlll[3] = "  ".length();
        JoinCommand.lIIIlll[4] = "   ".length();
        JoinCommand.lIIIlll[5] = 0x7D ^ 0x79;
        JoinCommand.lIIIlll[6] = 0x5C ^ 0x59;
        JoinCommand.lIIIlll[7] = 0x52 ^ 0x56 ^ "  ".length();
        JoinCommand.lIIIlll[8] = 0x1F ^ 0xF ^ (0x76 ^ 0x61);
        JoinCommand.lIIIlll[9] = 0x52 ^ 0x5A;
        JoinCommand.lIIIlll[10] = 115 + 4 - 11 + 56 ^ 60 + 136 - 64 + 41;
        JoinCommand.lIIIlll[11] = 0x15 ^ 0x1F;
        JoinCommand.lIIIlll[12] = 0x90 ^ 0x9B;
        JoinCommand.lIIIlll[13] = 0x55 ^ 0x59;
        JoinCommand.lIIIlll[14] = 0xB3 ^ 0xBE ^ (0x5B ^ 4) & ~(0x65 ^ 0x3A);
        JoinCommand.lIIIlll[15] = 0xA8 ^ 0xA6;
        JoinCommand.lIIIlll[16] = 0x67 ^ 0x68;
        JoinCommand.lIIIlll[17] = 2 ^ 0x12;
        JoinCommand.lIIIlll[18] = 0x31 ^ 0x61 ^ (0x3F ^ 0x49);
        JoinCommand.lIIIlll[19] = 0xC7 ^ 0x90 ^ (0x36 ^ 0x70);
    }

    private static String lIlIlIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIlll[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIlll[1];
        while (JoinCommand.lIlllllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() == -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIIIlI(Object object) {
        return object == null;
    }

    private static String lIlIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIIlII(Object object) {
        return object != null;
    }

    private static boolean lIlllllI(int n, int n2) {
        return n < n2;
    }

    private static boolean llIIIllI(int n, int n2) {
        return n == n2;
    }

    private static boolean llIIIIII(int n) {
        return n != 0;
    }
}

