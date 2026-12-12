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

public class LangCommand
implements CommandExecutor {
    private static final /* synthetic */ String[] lIlllIl;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIllI;

    private static String lIIIIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)llIIllI[6], (String)string);
    }

    private static void lIIIIIlII() {
        lIlllIl = new String[llIIllI[7]];
        LangCommand.lIlllIl[LangCommand.llIIllI[1]] = LangCommand.llllllIl("1ClKklJwXwwpSqF1Zx+aPmx5mYqUVD1u", "sgBIu");
        LangCommand.lIlllIl[LangCommand.llIIllI[0]] = LangCommand.llllllIl("NsobzMN1GvkPIfXERxUjys4Uc9u7TVKESNKA3ELko3I=", "pwzhr");
        LangCommand.lIlllIl[LangCommand.llIIllI[2]] = LangCommand.lIIIIIIlI("82jknNVF8oA=", "jzBUt");
        LangCommand.lIlllIl[LangCommand.llIIllI[3]] = LangCommand.lIIIIIIll("Cwo=", "NDygr");
        LangCommand.lIlllIl[LangCommand.llIIllI[4]] = LangCommand.lIIIIIIlI("HMun9/stC0Y=", "kUGFG");
        LangCommand.lIlllIl[LangCommand.llIIllI[5]] = LangCommand.lIIIIIIlI("Optf4xBnqnVEkU6xegBLB/TUizh6w0V/", "TaesU");
    }

    public LangCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String llllllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIIIIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIllI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIllI[1];
        while (LangCommand.lIIIlllll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0xA8 ^ 0xAC) > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIIlllll(int n, int n2) {
        return n < n2;
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (LangCommand.lIIIlllII(commandSender instanceof Player)) {
            return llIIllI[0];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (LangCommand.lIIIlllII(player.hasPermission(lIlllIl[llIIllI[1]]) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlllIl[llIIllI[0]])));
            return llIIllI[0];
        }
        if (LangCommand.lIIIlllIl(hData.getString(DataType.LANG).equalsIgnoreCase(lIlllIl[llIIllI[2]]) ? 1 : 0)) {
            hData.setString(DataType.LANG, lIlllIl[llIIllI[3]]);
            "".length();
            "".length();
            if (null != null) {
                return ((3 ^ 0x57 ^ (0x36 ^ 0x3C)) & (0x91 ^ 0xA6 ^ (0x40 ^ 0x29) ^ -" ".length())) != 0;
            }
        } else {
            hData.setString(DataType.LANG, lIlllIl[llIIllI[4]]);
            "".length();
        }
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlllIl[llIIllI[5]])));
        return llIIllI[1];
    }

    private static boolean lIIIlllIl(int n) {
        return n != 0;
    }

    private static boolean lIIIlllII(int n) {
        return n == 0;
    }

    private static void lIIIllIlI() {
        llIIllI = new int[9];
        LangCommand.llIIllI[0] = " ".length();
        LangCommand.llIIllI[1] = (0x68 ^ 0x57) & ~(0x8E ^ 0xB1);
        LangCommand.llIIllI[2] = "  ".length();
        LangCommand.llIIllI[3] = "   ".length();
        LangCommand.llIIllI[4] = 139 + 53 - 75 + 47 ^ 0 + 127 - 7 + 40;
        LangCommand.llIIllI[5] = 86 + 25 - -55 + 26 ^ 173 + 31 - 180 + 173;
        LangCommand.llIIllI[6] = 0x54 ^ 0x7A ^ (0x24 ^ 0x2C);
        LangCommand.llIIllI[7] = 0x68 ^ 0x6E;
        LangCommand.llIIllI[8] = 0x6F ^ 0x67;
    }

    static {
        LangCommand.lIIIllIlI();
        LangCommand.lIIIIIlII();
    }
}

