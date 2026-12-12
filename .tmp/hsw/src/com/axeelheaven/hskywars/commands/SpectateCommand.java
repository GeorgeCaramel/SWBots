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
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.listeners.SpectatorListener;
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

public class SpectateCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lllIIIIlI;
    private static final /* synthetic */ String[] llIlllIlI;

    private static String lIlIIllIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIIIlI[6]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIlIIlllIII() {
        llIlllIlI = new String[lllIIIIlI[5]];
        SpectateCommand.llIlllIlI[SpectateCommand.lllIIIIlI[1]] = SpectateCommand.lIlIIllIIll("IxAuNRkqETZiDSQOKC0AL002PAsoFyQ4Cw==", "KcELn");
        SpectateCommand.llIlllIlI[SpectateCommand.lllIIIIlI[0]] = SpectateCommand.lIlIIllIlII("LAo1uqfZeJTL0cMS+GEFfSP+XBlVgYx/ZiX7fBtkJPM=", "ENPlf");
        SpectateCommand.llIlllIlI[SpectateCommand.lllIIIIlI[2]] = SpectateCommand.lIlIIllIllI("U2kmgZLMzKE8WjgcYv0hWF7iWw8nLIMh", "HHUrX");
        SpectateCommand.llIlllIlI[SpectateCommand.lllIIIIlI[3]] = SpectateCommand.lIlIIllIlII("2pqPZsh07Pab9VSytHHDiuPpXA1kRB5m", "zPxzY");
    }

    private static void lIlIlIlIllI() {
        lllIIIIlI = new int[7];
        SpectateCommand.lllIIIIlI[0] = " ".length();
        SpectateCommand.lllIIIIlI[1] = (0x14 ^ 0x2B) & ~(0x8B ^ 0xB4);
        SpectateCommand.lllIIIIlI[2] = "  ".length();
        SpectateCommand.lllIIIIlI[3] = "   ".length();
        SpectateCommand.lllIIIIlI[4] = 0x1C ^ 0x3A;
        SpectateCommand.lllIIIIlI[5] = 0x14 ^ 0x10;
        SpectateCommand.lllIIIIlI[6] = 0x4C ^ 0x42 ^ (0xA9 ^ 0xAF);
    }

    private static boolean lIlIlIlIlll(int n) {
        return n == 0;
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (SpectateCommand.lIlIlIlIlll(commandSender instanceof Player)) {
            return lllIIIIlI[0];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (SpectateCommand.lIlIlIlIlll(player.hasPermission(llIlllIlI[lllIIIIlI[1]]) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllIlI[lllIIIIlI[0]])));
            return lllIIIIlI[0];
        }
        if (SpectateCommand.lIlIlIllIII(stringArray.length, lllIIIIlI[0])) {
            player.sendMessage(this.c(llIlllIlI[lllIIIIlI[2]]));
            return lllIIIIlI[0];
        }
        Arena arena = this.plugin.getArenaManager().getArena(stringArray[lllIIIIlI[1]]);
        if (SpectateCommand.lIlIlIllIIl(arena)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllIlI[lllIIIIlI[3]])));
            return lllIIIIlI[0];
        }
        if (SpectateCommand.lIlIlIllIlI(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
            if (SpectateCommand.lIlIlIllIll(hData.getObject(DataType.ARENA))) {
                ((Arena)hData.getObject(DataType.ARENA)).removePlayer(player);
                "".length();
            }
            SpectatorListener.getInstance().addSpectator(player, arena);
        }
        return lllIIIIlI[1];
    }

    static {
        SpectateCommand.lIlIlIlIllI();
        SpectateCommand.lIlIIlllIII();
    }

    private static String lIlIIllIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIIIlI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIIIlI[1];
        while (SpectateCommand.lIlIlIllIII(n3, n2)) {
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

    private static boolean lIlIlIllIlI(int n) {
        return n != 0;
    }

    private static boolean lIlIlIllIll(Object object) {
        return object != null;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lllIIIIlI[4], (String)string);
    }

    private static String lIlIIllIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIlIllIII(int n, int n2) {
        return n < n2;
    }

    private static boolean lIlIlIllIIl(Object object) {
        return object == null;
    }

    public SpectateCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }
}

