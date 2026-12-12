/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Sound
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class StartCommand
implements CommandExecutor {
    private static final /* synthetic */ String[] lIIIIIllI;
    private static final /* synthetic */ int[] lIIIIlIIl;
    private final /* synthetic */ Sound startSound;
    private final /* synthetic */ HSkyWars plugin;

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        if (StartCommand.lIllIllllI(commandSender instanceof Player)) {
            return lIIIIlIIl[1];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (StartCommand.lIllIllllI(player.hasPermission(lIIIIIllI[lIIIIlIIl[2]]) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIIllI[lIIIIlIIl[3]])));
            return lIIIIlIIl[1];
        }
        if (StartCommand.lIllIlllll(hData.getObject(DataType.ARENA))) {
            Arena arena = (Arena)hData.getObject(DataType.ARENA);
            if (StartCommand.lIllIlllIl(arena.isPrivateRoom() ? 1 : 0) && StartCommand.lIllIllllI(player.getName().equals(arena.getOwner().getName()) ? 1 : 0)) {
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIIllI[lIIIIlIIl[4]])));
                return lIIIIlIIl[1];
            }
            if (StartCommand.lIllIllllI(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) && StartCommand.lIllIllllI(arena.isArenaState(ArenaState.FULL) ? 1 : 0) && StartCommand.lIllIllllI(arena.isArenaState(ArenaState.STARTING) ? 1 : 0)) {
                return lIIIIlIIl[1];
            }
            if (StartCommand.lIllIlllIl(arena.getArenaTask().isStarted() ? 1 : 0) && StartCommand.lIlllIIIll(arena.getArenaTask().getGeneralTask(), this.plugin.getSettings().getInt(lIIIIIllI[lIIIIlIIl[5]]))) {
                return lIIIIlIIl[1];
            }
            if (StartCommand.lIllIlllIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                if (StartCommand.lIlllIIlIl(arena.getPlayers().size(), arena.getTeamSize() * lIIIIlIIl[2]) && StartCommand.lIlllIIllI(arena.getMinPlayers(), arena.getTeamSize() * lIIIIlIIl[2] - arena.getPlayers().size())) {
                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIIllI[lIIIIlIIl[6]])));
                    return lIIIIlIIl[1];
                }
            } else if (StartCommand.lIlllIIlIl(arena.getPlayers().size(), lIIIIlIIl[2])) {
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIIllI[lIIIIlIIl[7]])));
                return lIIIIlIIl[1];
            }
            if (StartCommand.lIllIlllIl(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0)) {
                arena.setArenaState(ArenaState.STARTING);
            }
            arena.getArenaTask().setGeneralTask(this.plugin.getSettings().getInt(lIIIIIllI[lIIIIlIIl[8]]));
            arena.setStarted(lIIIIlIIl[1]);
            arena.getCached().forEach(player2 -> {
                HData hData = this.plugin.getGameManager().getData((Player)player2);
                player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIIllI[lIIIIlIIl[10]]).replace(lIIIIIllI[lIIIIlIIl[11]], player.getName())));
                if (StartCommand.lIllIlllll(this.startSound)) {
                    player2.playSound(player2.getLocation(), this.startSound, 1.0f, 1.0f);
                }
            });
            if (StartCommand.lIllIllllI(arena.getArenaTask().isStarted() ? 1 : 0)) {
                arena.getArenaTask().start();
            }
        }
        return lIIIIlIIl[0];
    }

    private static boolean lIlllIIllI(int n, int n2) {
        return n > n2;
    }

    private static boolean lIllIlllIl(int n) {
        return n != 0;
    }

    private static String lIllIlIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIlIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIllIllllI(int n) {
        return n == 0;
    }

    private static String lIllIlIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIlIIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIlIIl[0];
        while (StartCommand.lIlllIIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-"   ".length() <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIlllIIIll(int n, int n2) {
        return n <= n2;
    }

    private static String lIllIIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlIIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIlIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public StartCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        if (StartCommand.lIllIlllIl(hSkyWars.getNmsInterface().isSound(hSkyWars.getSettings().getString(lIIIIIllI[lIIIIlIIl[0]])) ? 1 : 0)) {
            this.startSound = Sound.valueOf((String)hSkyWars.getSettings().getString(lIIIIIllI[lIIIIlIIl[1]]).toUpperCase());
            "".length();
            if (((0x3A ^ 6 ^ (0xC1 ^ 0xB6)) & (87 + 237 - 258 + 185 ^ 8 + 133 - 63 + 98 ^ -" ".length())) > "   ".length()) {
                throw null;
            }
        } else {
            this.startSound = null;
        }
    }

    private static boolean lIllIlllll(Object object) {
        return object != null;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lIIIIlIIl[9], (String)string);
    }

    private static boolean lIlllIIlIl(int n, int n2) {
        return n < n2;
    }

    static {
        StartCommand.lIllIlllII();
        StartCommand.lIllIllIlI();
    }

    private static void lIllIlllII() {
        lIIIIlIIl = new int[13];
        StartCommand.lIIIIlIIl[0] = (0xD3 ^ 0x89) & ~(0xF9 ^ 0xA3);
        StartCommand.lIIIIlIIl[1] = " ".length();
        StartCommand.lIIIIlIIl[2] = "  ".length();
        StartCommand.lIIIIlIIl[3] = "   ".length();
        StartCommand.lIIIIlIIl[4] = 117 + 34 - 79 + 79 ^ 65 + 5 - -17 + 60;
        StartCommand.lIIIIlIIl[5] = 0x70 ^ 0x51 ^ (0x56 ^ 0x72);
        StartCommand.lIIIIlIIl[6] = 37 + 18 - -25 + 55 ^ 122 + 18 - 24 + 13;
        StartCommand.lIIIIlIIl[7] = 0x13 ^ 0x54 ^ (0x6F ^ 0x2F);
        StartCommand.lIIIIlIIl[8] = 0x9B ^ 0xC6 ^ (0x70 ^ 0x25);
        StartCommand.lIIIIlIIl[9] = 97 + 25 - 31 + 59 ^ 106 + 47 - 139 + 162;
        StartCommand.lIIIIlIIl[10] = 0x12 ^ 0x4D ^ (0x95 ^ 0xC3);
        StartCommand.lIIIIlIIl[11] = 0x8C ^ 0x86;
        StartCommand.lIIIIlIIl[12] = 0x1E ^ 0x15;
    }

    private static void lIllIllIlI() {
        lIIIIIllI = new String[lIIIIlIIl[12]];
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[0]] = StartCommand.lIllIIllll("BtdAsp7pK4P39k2wbE6HwmDj+Z6UVSqZvZNvCsT1sqs=", "Xhbse");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[1]] = StartCommand.lIllIlIIII("BcB6NYN72NxCNQ1dmZC/QeyNR9Kbz8x+0bmB+9TjQW0=", "kVrxB");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[2]] = StartCommand.lIllIlIIII("+vcc0AYmXPO2ML5s2w/UPldStjsywFcQ", "GfrNJ");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[3]] = StartCommand.lIllIlIIll("NTAmOxs/MCZmCj0nOCEJKzw6Jgl2NjolFzk7MTs=", "XUUHz");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[4]] = StartCommand.lIllIlIIII("pg5LduQQ87XvrrDsL6LEQW25clmt/e3KgW5c7fKRopw=", "ViZRE");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[5]] = StartCommand.lIllIlIIll("GCQ4AAUfID8fMwIiOEUpGCQ5HzMCIhQNLwAp", "lEKkZ");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[6]] = StartCommand.lIllIlIIII("7rXwm7dZ1ewt3MRBWI/pXZ6vGU8HTAfWrUCUARxU/FM=", "FPbBh");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[7]] = StartCommand.lIllIlIIll("FyIpGAodIilFDRU1OQ40CTM7GR8lIigZBAg=", "zGZkk");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[8]] = StartCommand.lIllIIllll("2JXDIYNdzKxFVVhL/Mn7+m3A83O1TTIOWQhkJUHAC2g=", "lgEJj");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[10]] = StartCommand.lIllIlIIII("nehcEk//9UIcn/LniuAXc8PlvQoTedaw", "LwrbD");
        StartCommand.lIIIIIllI[StartCommand.lIIIIlIIl[11]] = StartCommand.lIllIlIIII("jpwsw0/FTT4=", "HDeNT");
    }
}

