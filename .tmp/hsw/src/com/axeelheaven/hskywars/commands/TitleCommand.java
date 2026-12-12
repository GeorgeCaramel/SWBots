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

public class TitleCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIlIIllII;
    private static final /* synthetic */ int[] lIlIlIIll;

    private static boolean lllllIIlIl(int n) {
        return n != 0;
    }

    private static boolean lllllIIlII(int n, int n2) {
        return n < n2;
    }

    private static String llllIIIIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlIIll[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlIIll[1];
        while (TitleCommand.lllllIIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() != ((8 ^ 0x23) & ~(0xA ^ 0x21))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lllllIIIlI() {
        lIlIlIIll = new int[12];
        TitleCommand.lIlIlIIll[0] = " ".length();
        TitleCommand.lIlIlIIll[1] = (0x20 ^ 0x18 ^ (0x82 ^ 0x9E)) & ("   ".length() ^ (0x1C ^ 0x3B) ^ -" ".length());
        TitleCommand.lIlIlIIll[2] = "  ".length();
        TitleCommand.lIlIlIIll[3] = "   ".length();
        TitleCommand.lIlIlIIll[4] = 0xB7 ^ 0xB3;
        TitleCommand.lIlIlIIll[5] = 0x2C ^ 0x36 ^ (0xBD ^ 0xA2);
        TitleCommand.lIlIlIIll[6] = 67 + 100 - 72 + 71 ^ 31 + 124 - 106 + 111;
        TitleCommand.lIlIlIIll[7] = 0x80 ^ 0x87;
        TitleCommand.lIlIlIIll[8] = 126 + 45 - 86 + 52 ^ 0 + 40 - 18 + 107;
        TitleCommand.lIlIlIIll[9] = 0x61 ^ 0x47;
        TitleCommand.lIlIlIIll[10] = 0x21 ^ 0x28;
        TitleCommand.lIlIlIIll[11] = 0x40 ^ 0x4A;
    }

    private static void llllIllIII() {
        lIlIIllII = new String[lIlIlIIll[11]];
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[1]] = TitleCommand.llllIIIIIl("tCCJ2f+PwhxPyIe/+/XvamVN8/JihMq9", "xhouw");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[0]] = TitleCommand.llllIIIIlI("AxYBESgJFgFMOQsBHws6HRodDDpAEB0PJA8dFhE=", "nsrbI");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[2]] = TitleCommand.llllIIIIll("3N4yWjGEdIk=", "uYKKa");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[3]] = TitleCommand.llllIIIIlI("Ug5MGBkAAQZMVhYOFh8EGwBDShQABBcAFQ==", "tmclp");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[4]] = TitleCommand.llllIIIIll("3LQvluTb4S0tOTKCCIyfwyeaL0+VySemj7NwyvEQ4qkFIelza8dNjg==", "JXdbi");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[5]] = TitleCommand.llllIIIIIl("QbJow9tNJwXoC0FGpVsxB8uPf1LJixOaumeTZ4yoVkj9iMMXQETQRQ==", "mrWbW");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[6]] = TitleCommand.llllIIIIll("0q0Ax0h55JLI8vXCpgclyXrqtEFmtYUR", "PUpFt");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[7]] = TitleCommand.llllIIIIIl("721v8suxT6Y=", "kxLWF");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[8]] = TitleCommand.llllIIIIIl("EIWPgjfOWrvOay/QQZ+OqA==", "BGhoy");
        TitleCommand.lIlIIllII[TitleCommand.lIlIlIIll[10]] = TitleCommand.llllIIIIll("iytzeJrv7iRAecTZ7HvKVgZrpeqfodIG", "sLshr");
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lIlIlIIll[9], (String)string);
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (TitleCommand.lllllIIIll(commandSender instanceof Player)) {
            return lIlIlIIll[0];
        }
        Player player3 = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player3);
        if (TitleCommand.lllllIIIll(player3.hasPermission(lIlIIllII[lIlIlIIll[1]]) ? 1 : 0)) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIllII[lIlIlIIll[0]])));
            return lIlIlIIll[0];
        }
        if (TitleCommand.lllllIIlII(stringArray.length, lIlIlIIll[0])) {
            if (TitleCommand.lllllIIlIl(hData.getString(DataType.LANG).equalsIgnoreCase(lIlIIllII[lIlIlIIll[2]]) ? 1 : 0)) {
                player3.sendMessage(this.c(lIlIIllII[lIlIlIIll[3]]));
                "".length();
                if (-"   ".length() >= 0) {
                    return ((0x6B ^ 0x22 ^ (0x27 ^ 0x73)) & (0x61 ^ 0x6B ^ (0x2C ^ 0x3B) ^ -" ".length())) != 0;
                }
            } else {
                player3.sendMessage(this.c(lIlIIllII[lIlIlIIll[4]]));
            }
            if (TitleCommand.lllllIIlIl(this.plugin.getSettings().getBoolean(lIlIIllII[lIlIlIIll[5]]) ? 1 : 0)) {
                if (TitleCommand.lllllIIIll(this.plugin.getScoreboardManager().isAnimatedTitle() ? 1 : 0)) {
                    this.plugin.getScoreboardManager().setAnimatedTitle(lIlIlIIll[0]);
                    this.plugin.getScoreboardManager().setTitle(null);
                    System.out.println(lIlIIllII[lIlIlIIll[6]]);
                    "".length();
                    if ("   ".length() < " ".length()) {
                        return ((159 + 169 - 160 + 7 ^ 125 + 126 - 225 + 106) & (4 + 64 - -36 + 35 ^ 111 + 46 - 35 + 38 ^ -" ".length())) != 0;
                    }
                }
            } else {
                this.plugin.getScoreboardManager().getScoreboards().forEach((player2, scoreboardUtil) -> scoreboardUtil.setTitle(this.plugin.text(player3, this.plugin.getMessages(this.plugin.getGameManager().getData(player3).getString(DataType.LANG)).getString(lIlIIllII[lIlIlIIll[10]]))));
            }
            return lIlIlIIll[0];
        }
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        int n2 = lIlIlIIll[1];
        while (TitleCommand.lllllIIlII(n2, n)) {
            String string2 = stringArray2[n2];
            stringBuilder.append(string2).append(lIlIIllII[lIlIlIIll[7]]);
            "".length();
            ++n2;
            "".length();
            if (null == null) continue;
            return ((122 + 43 - 159 + 158 ^ 113 + 55 - 70 + 38) & (0xE3 ^ 0xAD ^ (0x39 ^ 0x5B) ^ -" ".length())) != 0;
        }
        this.plugin.getScoreboardManager().setAnimatedTitle(lIlIlIIll[1]);
        this.plugin.getScoreboardManager().getScoreboards().forEach((player, scoreboardUtil) -> scoreboardUtil.setTitle(this.plugin.text((Player)player, String.valueOf(stringBuilder))));
        this.plugin.getScoreboardManager().setTitle(String.valueOf(stringBuilder));
        player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIllII[lIlIlIIll[8]])));
        return lIlIlIIll[1];
    }

    static {
        TitleCommand.lllllIIIlI();
        TitleCommand.llllIllIII();
    }

    private static boolean lllllIIIll(int n) {
        return n == 0;
    }

    private static String llllIIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llllIIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public TitleCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }
}

