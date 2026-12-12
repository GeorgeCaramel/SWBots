/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaLobby;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.listeners.SetupListener;
import com.axeelheaven.hskywars.options.cages.HCageEdit;
import com.axeelheaven.hskywars.util.Corners;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class SetupCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIlIIIl;
    private static final /* synthetic */ String[] lIlIlIIIl;

    private static String llllIlIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIlIIIl[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIlIIIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        SetupCommand.lIIlIlllllI();
        SetupCommand.lIIIlllllll();
    }

    private static void lIIlIlllllI() {
        llIIlIIIl = new int[110];
        SetupCommand.llIIlIIIl[0] = " ".length();
        SetupCommand.llIIlIIIl[1] = (0xAD ^ 0xB1) & ~(0x79 ^ 0x65);
        SetupCommand.llIIlIIIl[2] = -" ".length();
        SetupCommand.llIIlIIIl[3] = "  ".length();
        SetupCommand.llIIlIIIl[4] = "   ".length();
        SetupCommand.llIIlIIIl[5] = 0x5A ^ 0x57 ^ (1 ^ 8);
        SetupCommand.llIIlIIIl[6] = 108 + 76 - 54 + 7 ^ 46 + 69 - 47 + 72;
        SetupCommand.llIIlIIIl[7] = 0x65 ^ 0x63;
        SetupCommand.llIIlIIIl[8] = 0x7A ^ 0x69 ^ (0xAB ^ 0xBF);
        SetupCommand.llIIlIIIl[9] = 0x5E ^ 0x56;
        SetupCommand.llIIlIIIl[10] = 0x46 ^ 0x4F;
        SetupCommand.llIIlIIIl[11] = 0x91 ^ 0x9B;
        SetupCommand.llIIlIIIl[12] = 0xAF ^ 0xA4;
        SetupCommand.llIIlIIIl[13] = 134 + 161 - 280 + 157 ^ 147 + 6 - 15 + 22;
        SetupCommand.llIIlIIIl[14] = 0x7B ^ 1 ^ (0xC9 ^ 0xBE);
        SetupCommand.llIIlIIIl[15] = 0x84 ^ 0x8F ^ (0x6E ^ 0x6B);
        SetupCommand.llIIlIIIl[16] = 0x20 ^ 0x52 ^ (7 ^ 0x7A);
        SetupCommand.llIIlIIIl[17] = 0x88 ^ 0xA4 ^ (0x2C ^ 0x10);
        SetupCommand.llIIlIIIl[18] = 0x58 ^ 0x4E ^ (0x8C ^ 0x8B);
        SetupCommand.llIIlIIIl[19] = 0xD4 ^ 0xC6;
        SetupCommand.llIIlIIIl[20] = 0x56 ^ 0x45;
        SetupCommand.llIIlIIIl[21] = 26 + 139 - 150 + 193 ^ 55 + 20 - -92 + 29;
        SetupCommand.llIIlIIIl[22] = 0x3B ^ 0x7A ^ (0xA ^ 0x5E);
        SetupCommand.llIIlIIIl[23] = 0x1A ^ 0xC;
        SetupCommand.llIIlIIIl[24] = 0x8A ^ 0x97 ^ (0x88 ^ 0x82);
        SetupCommand.llIIlIIIl[25] = 0x57 ^ 0x4F;
        SetupCommand.llIIlIIIl[26] = 0xC ^ 0x15;
        SetupCommand.llIIlIIIl[27] = 0xAE ^ 0xB4;
        SetupCommand.llIIlIIIl[28] = 0x89 ^ 0x92;
        SetupCommand.llIIlIIIl[29] = 0xB3 ^ 0xAF;
        SetupCommand.llIIlIIIl[30] = 0x8F ^ 0xA8 ^ (0xA1 ^ 0x9B);
        SetupCommand.llIIlIIIl[31] = 0x45 ^ 0x71 ^ (0x3C ^ 0x16);
        SetupCommand.llIIlIIIl[32] = 0x52 ^ 0x4D;
        SetupCommand.llIIlIIIl[33] = 0x60 ^ 0x40;
        SetupCommand.llIIlIIIl[34] = 0x1D ^ 0x3C;
        SetupCommand.llIIlIIIl[35] = 0xB0 ^ 0xC5 ^ (0x51 ^ 6);
        SetupCommand.llIIlIIIl[36] = "   ".length() ^ (0xE3 ^ 0xC3);
        SetupCommand.llIIlIIIl[37] = 0x50 ^ 0x74;
        SetupCommand.llIIlIIIl[38] = 77 + 73 - 32 + 23 ^ 103 + 9 - -49 + 7;
        SetupCommand.llIIlIIIl[39] = 0x6C ^ 0x4A;
        SetupCommand.llIIlIIIl[40] = 5 ^ 0x22;
        SetupCommand.llIIlIIIl[41] = 0x9B ^ 0xB3;
        SetupCommand.llIIlIIIl[42] = 2 ^ 0x2B;
        SetupCommand.llIIlIIIl[43] = 15 + 140 - 47 + 41 ^ 6 + 180 - 102 + 107;
        SetupCommand.llIIlIIIl[44] = 0xB1 ^ 0x9F ^ (0x16 ^ 0x13);
        SetupCommand.llIIlIIIl[45] = 0xBB ^ 0x97;
        SetupCommand.llIIlIIIl[46] = 0x7A ^ 0x57;
        SetupCommand.llIIlIIIl[47] = 0xA5 ^ 0x8B;
        SetupCommand.llIIlIIIl[48] = 0x39 ^ 0x16;
        SetupCommand.llIIlIIIl[49] = 0xA8 ^ 0x98;
        SetupCommand.llIIlIIIl[50] = 0x59 ^ 0x68;
        SetupCommand.llIIlIIIl[51] = 0x8E ^ 0xBC;
        SetupCommand.llIIlIIIl[52] = 0x9F ^ 0xAC;
        SetupCommand.llIIlIIIl[53] = 33 + 29 - 55 + 140 ^ 14 + 109 - 21 + 65;
        SetupCommand.llIIlIIIl[54] = 0x62 ^ 0x57;
        SetupCommand.llIIlIIIl[55] = 0x71 ^ 0x57 ^ (0x77 ^ 0x67);
        SetupCommand.llIIlIIIl[56] = 0xB6 ^ 0x81;
        SetupCommand.llIIlIIIl[57] = 73 + 12 - -24 + 20 ^ 58 + 161 - 118 + 84;
        SetupCommand.llIIlIIIl[58] = 158 + 86 - 209 + 136 ^ 70 + 82 - 7 + 1;
        SetupCommand.llIIlIIIl[59] = 0x1E ^ 0x56 ^ (0x6D ^ 0x1F);
        SetupCommand.llIIlIIIl[60] = 0x22 ^ 0x19;
        SetupCommand.llIIlIIIl[61] = 0x2B ^ 0x17;
        SetupCommand.llIIlIIIl[62] = 184 + 93 - 163 + 74 ^ 5 + 30 - -7 + 87;
        SetupCommand.llIIlIIIl[63] = 102 + 72 - 134 + 109 ^ 13 + 7 - -83 + 68;
        SetupCommand.llIIlIIIl[64] = 0x25 ^ 0x61 ^ (0x3B ^ 0x40);
        SetupCommand.llIIlIIIl[65] = 0xE9 ^ 0xA9;
        SetupCommand.llIIlIIIl[66] = 0x6E ^ 0x25 ^ (0x92 ^ 0x98);
        SetupCommand.llIIlIIIl[67] = 0x10 ^ 0 ^ (0xD6 ^ 0x84);
        SetupCommand.llIIlIIIl[68] = 195 + 68 - 201 + 150 ^ 112 + 21 - 118 + 136;
        SetupCommand.llIIlIIIl[69] = 0xF0 ^ 0xB4;
        SetupCommand.llIIlIIIl[70] = 4 ^ 0x41;
        SetupCommand.llIIlIIIl[71] = 0xD3 ^ 0x95;
        SetupCommand.llIIlIIIl[72] = 0x5F ^ 0x18;
        SetupCommand.llIIlIIIl[73] = 4 + 50 - -51 + 31 ^ 156 + 76 - 218 + 178;
        SetupCommand.llIIlIIIl[74] = 0x35 ^ 0x7C;
        SetupCommand.llIIlIIIl[75] = 0x6E ^ 0x15 ^ (0xB ^ 0x3A);
        SetupCommand.llIIlIIIl[76] = 6 ^ 0x4D;
        SetupCommand.llIIlIIIl[77] = 0x55 ^ 0x18 ^ " ".length();
        SetupCommand.llIIlIIIl[78] = "  ".length() ^ (0x7B ^ 0x34);
        SetupCommand.llIIlIIIl[79] = 0x59 ^ 0x17;
        SetupCommand.llIIlIIIl[80] = 0x53 ^ 0x1C;
        SetupCommand.llIIlIIIl[81] = 40 + 36 - 12 + 168 ^ 131 + 90 - 134 + 97;
        SetupCommand.llIIlIIIl[82] = 0xE4 ^ 0xB5;
        SetupCommand.llIIlIIIl[83] = 0x65 ^ 0x37;
        SetupCommand.llIIlIIIl[84] = 0x34 ^ 0x69 ^ (0xAE ^ 0xA0);
        SetupCommand.llIIlIIIl[85] = 0xEF ^ 0xBB;
        SetupCommand.llIIlIIIl[86] = 23 + 34 - -91 + 51 ^ 26 + 71 - 33 + 82;
        SetupCommand.llIIlIIIl[87] = 0xE9 ^ 0xC7 ^ (0xE8 ^ 0x90);
        SetupCommand.llIIlIIIl[88] = 0x4A ^ 0x52 ^ (0x1B ^ 0x54);
        SetupCommand.llIIlIIIl[89] = 0x23 ^ 0x7B;
        SetupCommand.llIIlIIIl[90] = 0x56 ^ 0xF;
        SetupCommand.llIIlIIIl[91] = 0xD7 ^ 0x8D;
        SetupCommand.llIIlIIIl[92] = 121 + 14 - 113 + 171 ^ 85 + 119 - 73 + 23;
        SetupCommand.llIIlIIIl[93] = 0xB0 ^ 0xC2 ^ (0x5B ^ 0x75);
        SetupCommand.llIIlIIIl[94] = 0x2E ^ 0x2B ^ (0xD5 ^ 0x8D);
        SetupCommand.llIIlIIIl[95] = 0x81 ^ 0x94 ^ (0x10 ^ 0x5B);
        SetupCommand.llIIlIIIl[96] = 0x51 ^ 0xE;
        SetupCommand.llIIlIIIl[97] = 106 + 113 - 177 + 159 ^ 42 + 19 - 58 + 166;
        SetupCommand.llIIlIIIl[98] = 0xA ^ 0x56 ^ (0x64 ^ 0x59);
        SetupCommand.llIIlIIIl[99] = 0x56 ^ 0x34;
        SetupCommand.llIIlIIIl[100] = 25 + 249 - 246 + 223 ^ 119 + 52 - 60 + 41;
        SetupCommand.llIIlIIIl[101] = 205 + 42 - 73 + 44 ^ 129 + 81 - 129 + 109;
        SetupCommand.llIIlIIIl[102] = 104 + 25 - -8 + 85 ^ 170 + 17 - 155 + 155;
        SetupCommand.llIIlIIIl[103] = 161 + 11 - 75 + 100 ^ 13 + 101 - -1 + 48;
        SetupCommand.llIIlIIIl[104] = 0x1F ^ 0x78;
        SetupCommand.llIIlIIIl[105] = 0xF6 ^ 0xB7 ^ (0x39 ^ 0x10);
        SetupCommand.llIIlIIIl[106] = 0x41 ^ 0x39 ^ (0x87 ^ 0x96);
        SetupCommand.llIIlIIIl[107] = 0x8E ^ 0xB6 ^ (0x2F ^ 0x7D);
        SetupCommand.llIIlIIIl[108] = 0 ^ 0x5C ^ (0xF2 ^ 0xC5);
        SetupCommand.llIIlIIIl[109] = 0x79 ^ 0x1F ^ (0x47 ^ 0x4D);
    }

    public SetupCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean lIlIlIIlIII(int n, int n2) {
        return n < n2;
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, final String[] stringArray) {
        if (SetupCommand.lIlIlIIIlll(commandSender instanceof Player)) {
            return llIIlIIIl[0];
        }
        final Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (SetupCommand.lIlIlIIIlll(player.hasPermission(lIlIlIIIl[llIIlIIIl[1]]) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIlIIIl[llIIlIIIl[0]])));
            return llIIlIIIl[0];
        }
        if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[0])) {
            this.sendHelp(player, string);
            return llIIlIIIl[0];
        }
        String string2 = stringArray[llIIlIIIl[1]].toLowerCase();
        int n = llIIlIIIl[2];
        switch (string2.hashCode()) {
            case -318184504: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[3]]) ? 1 : 0)) break;
                n = llIIlIIIl[1];
                "".length();
                if (" ".length() != 0) break;
                return ((0x63 ^ 0x75) & ~(0xA6 ^ 0xB0)) != 0;
            }
            case 3108362: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[4]]) ? 1 : 0)) break;
                n = llIIlIIIl[0];
                "".length();
                if ((0x9D ^ 0x99) > "  ".length()) break;
                return ((0x91 ^ 0x98) & ~(0x1A ^ 0x13)) != 0;
            }
            case -505017823: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[5]]) ? 1 : 0)) break;
                n = llIIlIIIl[3];
                "".length();
                if ("  ".length() != 0) break;
                return ((69 + 163 - 194 + 157 ^ 108 + 129 - 106 + 67) & (1 ^ 0x3B ^ (0x8E ^ 0xB1) ^ -" ".length())) != 0;
            }
            case 94420535: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[6]]) ? 1 : 0)) break;
                n = llIIlIIIl[4];
                "".length();
                if ("   ".length() > -" ".length()) break;
                return ((0xBC ^ 0x97 ^ (0x93 ^ 0x9E)) & (0x8A ^ 0x84 ^ (0x17 ^ 0x3F) ^ -" ".length())) != 0;
            }
            case 246292963: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[7]]) ? 1 : 0)) break;
                n = llIIlIIIl[5];
                "".length();
                if (((0x69 ^ 0x10 ^ (0xA6 ^ 0xC6)) & (30 + 111 - 73 + 97 ^ 66 + 42 - 91 + 171 ^ -" ".length())) != "   ".length()) break;
                return ((162 + 34 - 82 + 105 ^ 13 + 29 - 21 + 118) & (0x54 ^ 0x27 ^ (0x72 ^ 0x51) ^ -" ".length())) != 0;
            }
            case 3739: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[8]]) ? 1 : 0)) break;
                n = llIIlIIIl[6];
                "".length();
                if ((87 + 16 - -27 + 65 ^ 94 + 115 - 194 + 184) == (0xB ^ 0x22 ^ (0x40 ^ 0x6D))) break;
                return ((0x36 ^ 0x7C ^ (0xE1 ^ 0xB7)) & (0x6C ^ 0x76 ^ (0x74 ^ 0x72) ^ -" ".length())) != 0;
            }
            case -1352294148: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[9]]) ? 1 : 0)) break;
                n = llIIlIIIl[7];
                "".length();
                if (null == null) break;
                return ((0x81 ^ 0xC5) & ~(0x59 ^ 0x1D)) != 0;
            }
            case 1348032245: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[10]]) ? 1 : 0)) break;
                n = llIIlIIIl[8];
                "".length();
                if (null == null) break;
                return ((0xAD ^ 0xC2 ^ (0x38 ^ 7)) & (175 + 201 - 158 + 9 ^ 51 + 115 - 64 + 77 ^ -" ".length()) & ((47 + 74 - 114 + 134 ^ 31 + 55 - -23 + 26) & (128 + 104 - 221 + 177 ^ 157 + 20 - 164 + 169 ^ -" ".length()) ^ -" ".length())) != 0;
            }
            case 3708: {
                if (!SetupCommand.lIlIlIIlIIl(string2.equals(lIlIlIIIl[llIIlIIIl[11]]) ? 1 : 0)) break;
                n = llIIlIIIl[9];
            }
        }
        switch (n) {
            case 0: {
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[3])) {
                    player.sendMessage(lIlIlIIIl[llIIlIIIl[12]]);
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[13]]));
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[14]]));
                    player.sendMessage(lIlIlIIIl[llIIlIIIl[15]]);
                    "".length();
                    if ((0x44 ^ 0x77 ^ (0x39 ^ 0xE)) > ((0x12 ^ 0xC ^ (0x2E ^ 0x77)) & (0x6C ^ 0x45 ^ (0x53 ^ 0x3D) ^ -" ".length()))) break;
                    return ((0x5A ^ 0x63 ^ "   ".length()) & (0x7B ^ 0x52 ^ (0x68 ^ 0x7B) ^ -" ".length())) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[16]]) ? 1 : 0)) {
                    this.plugin.getGameManager().setPreviewLocation(player.getLocation().clone());
                    this.plugin.getSettings().set(lIlIlIIIl[llIIlIIIl[17]], this.plugin.getUtil().getStringFormLocation(player.getLocation().clone()));
                    this.plugin.getSettings().save();
                    "".length();
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[18]]));
                    "".length();
                    if ((0x55 ^ 0x51) <= (0x3E ^ 0x3A)) break;
                    return ((0xAC ^ 0x88) & ~(0x21 ^ 5)) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[19]]) ? 1 : 0)) {
                    this.plugin.getGameManager().setCosmeticLocation(player.getLocation().clone());
                    this.plugin.getSettings().set(lIlIlIIIl[llIIlIIIl[20]], this.plugin.getUtil().getStringFormLocation(player.getLocation().clone()));
                    this.plugin.getSettings().save();
                    "".length();
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[21]]));
                    "".length();
                    if (((0x37 ^ 0x62) & ~(0x52 ^ 7)) <= ((0x6A ^ 0x75) & ~(0x96 ^ 0x89))) break;
                    return ((0xEE ^ 0xC7) & ~(0x86 ^ 0xAF)) != 0;
                }
                player.sendMessage(lIlIlIIIl[llIIlIIIl[22]]);
                player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[23]]));
                player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[24]]));
                player.sendMessage(lIlIlIIIl[llIIlIIIl[25]]);
                "".length();
                if (((20 + 94 - 37 + 75 ^ 126 + 80 - 136 + 62) & (6 + 92 - 68 + 129 ^ 122 + 57 - 49 + 1 ^ -" ".length())) == 0) break;
                return ((88 + 210 - 90 + 23 ^ 136 + 17 - -5 + 34) & (0x84 ^ 0x8E ^ (0xAD ^ 0x80) ^ -" ".length())) != 0;
            }
            case 1: {
                if (SetupCommand.lIlIlIIlIIl(this.plugin.getGameManager().getEditing().contains(player) ? 1 : 0)) {
                    this.plugin.getGameManager().getEditing().remove(player);
                    "".length();
                    if (SetupCommand.lIlIlIIlIIl(hData.getString(DataType.LANG).equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[26]]) ? 1 : 0)) {
                        player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIlIlIIIl[llIIlIIIl[27]])));
                        "".length();
                        if (" ".length() >= " ".length()) break;
                        return ((0x8F ^ 0xBF) & ~(0xF ^ 0x3F)) != 0;
                    }
                    player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIlIlIIIl[llIIlIIIl[28]])));
                    "".length();
                    if (((0xB0 ^ 0x98) & ~(0x88 ^ 0xA0)) == 0) break;
                    return ((0xFA ^ 0xBE) & ~(0xF9 ^ 0xBD)) != 0;
                }
                this.plugin.getGameManager().getEditing().add(player);
                "".length();
                if (SetupCommand.lIlIlIIlIIl(hData.getString(DataType.LANG).equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[29]]) ? 1 : 0)) {
                    player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.GREEN).append(lIlIlIIIl[llIIlIIIl[30]])));
                    "".length();
                    if ("  ".length() >= 0) break;
                    return ((0xD0 ^ 0x8E) & ~(0xE1 ^ 0xBF)) != 0;
                }
                player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.GREEN).append(lIlIlIIIl[llIIlIIIl[31]])));
                "".length();
                if (((0x78 ^ 0x67) & ~(0x27 ^ 0x38)) < "   ".length()) break;
                return ((0xFD ^ 0xBE) & ~(2 ^ 0x41)) != 0;
            }
            case 2: {
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[3])) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[32]]));
                    "".length();
                    if ("   ".length() < (67 + 135 - 59 + 13 ^ 9 + 12 - -111 + 20)) break;
                    return ((0xCA ^ 0x8F ^ (0xE4 ^ 0xB2)) & (0x5C ^ 0x49 ^ (0xB4 ^ 0xB2) ^ -" ".length())) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[33]]) ? 1 : 0)) {
                    if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[4])) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[34]]));
                        "".length();
                        if ("   ".length() >= 0) break;
                        return ((0xE4 ^ 0xB4 ^ (0xF2 ^ 0xA9)) & (0x33 ^ 0x3B ^ "   ".length() ^ -" ".length())) != 0;
                    }
                    if (SetupCommand.lIlIlIIIlll(stringArray[llIIlIIIl[3]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[35]]) ? 1 : 0) && SetupCommand.lIlIlIIIlll(stringArray[llIIlIIIl[3]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[36]]) ? 1 : 0) && SetupCommand.lIlIlIIIlll(stringArray[llIIlIIIl[3]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[37]]) ? 1 : 0)) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[38]]));
                        "".length();
                        if ("   ".length() == "   ".length()) break;
                        return ((0xB2 ^ 0xA1) & ~(0x43 ^ 0x50)) != 0;
                    }
                    stringArray[SetupCommand.llIIlIIIl[3]] = stringArray[llIIlIIIl[3]].toLowerCase();
                    List<String> list = this.plugin.getSettings().getStringList(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[39]]).append(stringArray[llIIlIIIl[3]])));
                    list.add(this.plugin.getUtil().getStringFormLocation(player.getLocation()));
                    "".length();
                    this.plugin.getSettings().set(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[40]]).append(stringArray[llIIlIIIl[3]])), list);
                    this.plugin.getSettings().save().reload();
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[41]]).append(stringArray[llIIlIIIl[3]]).append(lIlIlIIIl[llIIlIIIl[42]]))));
                    "".length();
                    if (-" ".length() == -" ".length()) break;
                    return ((0x3B ^ 0x42 ^ (0x7C ^ 0x2B)) & (0xCA ^ 0xB2 ^ (0xC5 ^ 0x93) ^ -" ".length()) & ((0x5A ^ 0x6A ^ (0x99 ^ 0xB4)) & (0xA2 ^ 0xA8 ^ (0x83 ^ 0x94) ^ -" ".length()) ^ -" ".length())) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[43]]) ? 1 : 0)) {
                    this.plugin.getRankManager().getSeason().createHologram(player.getLocation());
                    this.plugin.getSettings().set(lIlIlIIIl[llIIlIIIl[44]], this.plugin.getUtil().getStringFormLocation(player.getLocation().clone().add(0.0, 1.0, 0.0)));
                    this.plugin.getSettings().save().reload();
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[45]]));
                    "".length();
                    if (-(0x40 ^ 0x1D ^ (0xEF ^ 0xB6)) < 0) break;
                    return ((139 + 147 - 135 + 12 ^ 52 + 77 - 48 + 68) & (141 + 138 - 173 + 37 ^ 0 + 118 - 64 + 131 ^ -" ".length())) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[46]]) ? 1 : 0)) {
                    List<String> list = this.plugin.getSettings().getStringList(lIlIlIIIl[llIIlIIIl[47]]);
                    list.add(this.plugin.getUtil().getStringFormLocation(player.getLocation()));
                    "".length();
                    this.plugin.getSettings().set(lIlIlIIIl[llIIlIIIl[48]], list);
                    this.plugin.getSettings().save().reload();
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[49]]));
                    "".length();
                    if (-"  ".length() <= 0) break;
                    return ((0xF7 ^ 0x8A ^ (0x41 ^ 0x78)) & (94 + 64 - 8 + 72 ^ 111 + 95 - 202 + 150 ^ -" ".length())) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[50]]) ? 1 : 0)) {
                    if (SetupCommand.lIlIlIIlIIl(this.plugin.getGameManager().getHologramsRemove().contains(player) ? 1 : 0)) {
                        this.plugin.getGameManager().getHologramsRemove().remove(player);
                        "".length();
                        if (SetupCommand.lIlIlIIlIIl(hData.getString(DataType.LANG).equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[51]]) ? 1 : 0)) {
                            player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[52]]));
                            "".length();
                            if (" ".length() != "   ".length()) break;
                            return ((0x63 ^ 0x42 ^ "   ".length()) & (0xC7 ^ 0x84 ^ (0x77 ^ 0x16) ^ -" ".length())) != 0;
                        }
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[53]]));
                        "".length();
                        if (" ".length() > 0) break;
                        return ((0x85 ^ 0x83 ^ (0x8D ^ 0x99)) & (0x40 ^ 0x77 ^ (0x74 ^ 0x51) ^ -" ".length())) != 0;
                    }
                    this.plugin.getGameManager().getHologramsRemove().add(player);
                    "".length();
                    if (SetupCommand.lIlIlIIlIIl(hData.getString(DataType.LANG).equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[54]]) ? 1 : 0)) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[55]]));
                        "".length();
                        if (null == null) break;
                        return ((0x1A ^ 0x5C) & ~(0xF5 ^ 0xB3)) != 0;
                    }
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[56]]));
                    "".length();
                    if ("  ".length() == "  ".length()) break;
                    return ((0x93 ^ 0xAE) & ~(0x11 ^ 0x2C)) != 0;
                }
                player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[57]]));
                "".length();
                if (((0x22 ^ 0x1D) & ~(0x4A ^ 0x75)) >= 0) break;
                return ((0x58 ^ 0x6A) & ~(0x60 ^ 0x52)) != 0;
            }
            case 3: {
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[4])) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[58]]));
                    "".length();
                    if (((0xD0 ^ 0x9F) & ~(0x76 ^ 0x39)) == 0) break;
                    return ((0xA3 ^ 0x83) & ~(0x1A ^ 0x3A)) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[59]]) ? 1 : 0)) {
                    if (SetupCommand.lIlIlIIllII(this.plugin.getCagesManager().getCage(stringArray[llIIlIIIl[3]])) && SetupCommand.lIlIlIIIlll(this.plugin.getCagesManager().getCage(stringArray[llIIlIIIl[3]]).equals(this.plugin.getCagesManager().getDefaultCage()) ? 1 : 0)) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[60]]));
                        "".length();
                        if (" ".length() >= " ".length()) break;
                        return ((206 + 114 - 207 + 100 ^ 51 + 70 - 112 + 148) & (52 + 103 - 25 + 82 ^ 57 + 59 - -18 + 22 ^ -" ".length())) != 0;
                    }
                    SetupListener.getInstance().setItemsCages(player);
                    this.plugin.getGameManager().getCages().put(player, new HCageEdit(this.plugin, stringArray[llIIlIIIl[3]]));
                    "".length();
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[61]]));
                    "".length();
                    if ("   ".length() != 0) break;
                    return ((0x73 ^ 0x23) & ~(0x34 ^ 0x64)) != 0;
                }
                player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[62]]));
                "".length();
                if (-" ".length() <= "  ".length()) break;
                return ((198 + 16 - -15 + 5 ^ 68 + 3 - -77 + 32) & (77 + 51 - -10 + 21 ^ 41 + 92 - -38 + 22 ^ -" ".length())) != 0;
            }
            case 4: {
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[3])) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[63]]));
                    "".length();
                    if (-" ".length() == -" ".length()) break;
                    return ((0x56 ^ 0x37) & ~(2 ^ 0x63)) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[64]]) ? 1 : 0)) {
                    if (SetupCommand.lIlIlIIlIIl(this.plugin.getGameManager().getEditWaitting().containsKey(player) ? 1 : 0)) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[65]]));
                        "".length();
                        if (null == null) break;
                        return ((0x94 ^ 0x84) & ~(0x81 ^ 0x91)) != 0;
                    }
                    SetupListener.getInstance().setItemsWaitting(player);
                    this.plugin.getGameManager().getEditWaitting().put(player, new Corners());
                    "".length();
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[66]]));
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[67]]));
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[68]]));
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[69]]));
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[70]]));
                    "".length();
                    if (-" ".length() <= -" ".length()) break;
                    return ((0x20 ^ 0x7C) & ~(0x1A ^ 0x46)) != 0;
                }
                if (SetupCommand.lIlIlIIlIIl(stringArray[llIIlIIIl[0]].equalsIgnoreCase(lIlIlIIIl[llIIlIIIl[71]]) ? 1 : 0)) {
                    if (SetupCommand.lIlIlIIIlll(this.plugin.getGameManager().getEditWaitting().containsKey(player) ? 1 : 0)) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[72]]));
                        "".length();
                        if ((0x9D ^ 0x99) != " ".length()) break;
                        return ((0x93 ^ 0x88) & ~(0x14 ^ 0xF)) != 0;
                    }
                    Corners corners = this.plugin.getGameManager().getEditWaitting().get(player);
                    if (!SetupCommand.lIlIlIIllII(corners.getFirst()) || SetupCommand.lIlIlIIllIl(corners.getSecond())) {
                        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[73]]));
                        "".length();
                        if (((0x42 ^ 0x6F) & ~(0x4B ^ 0x66)) == 0) break;
                        return ((0x33 ^ 0x71) & ~(0xE4 ^ 0xA6)) != 0;
                    }
                    this.plugin.getArenaManager().setArenaLobby(new ArenaLobby(this.plugin, corners.getFirst(), corners.getSecond(), player.getLocation()));
                    this.plugin.getGameManager().getEditWaitting().remove(player);
                    "".length();
                    SetupListener.getInstance().cleartItems(player);
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[74]]));
                    "".length();
                    if (" ".length() > 0) break;
                    return ((0xA ^ 0x33) & ~(0x8D ^ 0xB4)) != 0;
                }
                player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[75]]));
                SetupListener.getInstance().cleartItems(player);
                "".length();
                if (null == null) break;
                return ((0xDF ^ 0xAD ^ (0x5A ^ 9)) & (111 + 100 - 160 + 121 ^ 47 + 120 - 38 + 12 ^ -" ".length())) != 0;
            }
            case 5: {
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[3])) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[76]]));
                    "".length();
                    if (-(0x16 ^ 0x13) < 0) break;
                    return ((0x43 ^ 0x72) & ~(0x44 ^ 0x75)) != 0;
                }
                if (SetupCommand.lIlIlIIIlll(this.plugin.getUtil().isNumeric(stringArray[llIIlIIIl[0]]) ? 1 : 0)) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[77]]));
                    "".length();
                    if ((0xC0 ^ 0xC4) >= 0) break;
                    return ((0x48 ^ 0x61) & ~(0x9D ^ 0xB4)) != 0;
                }
                Location location = player.getLocation().clone().add(0.0, (double)Integer.parseInt(stringArray[llIIlIIIl[0]]), 0.0);
                location.getBlock().setType(XMaterial.GLASS.parseMaterial());
                Location location2 = location.getBlock().getLocation().add(0.5, 1.0, 0.5);
                location2.setYaw(player.getLocation().getYaw());
                location2.setPitch(player.getLocation().getPitch());
                player.teleport(location2);
                "".length();
                "".length();
                if (((6 ^ 0x71 ^ (0x56 ^ 0x43)) & (143 + 26 - -73 + 4 ^ 101 + 138 - 193 + 102 ^ -" ".length())) == ((0x90 ^ 0x8A ^ (0xEA ^ 0xA2)) & (0x26 ^ 0x74 ^ (0x9D ^ 0xA7) & ~(0x34 ^ 0xE) ^ -" ".length()))) break;
                return ((160 + 35 - 152 + 184 ^ 8 + 66 - -43 + 68) & (0x1F ^ 0x5D ^ (0x51 ^ 0x49) ^ -" ".length())) != 0;
            }
            case 6: {
                if (!SetupCommand.lIlIlIIIlll(this.plugin.getGameManager().getSetup().containsKey(player) ? 1 : 0)) break;
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[3])) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[78]]));
                    "".length();
                    if (null == null) break;
                    return ((0xFE ^ 0xC1) & ~(0xFC ^ 0xC3)) != 0;
                }
                if (SetupCommand.lIlIlIIllII(this.plugin.getArenaManager().getArena(stringArray[llIIlIIIl[0]]))) {
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[79]]).append(stringArray[llIIlIIIl[0]]).append(lIlIlIIIl[llIIlIIIl[80]]))));
                    "".length();
                    if (" ".length() > 0) break;
                    return ((0x8F ^ 0x84 ^ (0x50 ^ 0x60)) & (0x4D ^ 0x43 ^ (0xAE ^ 0x9B) ^ -" ".length())) != 0;
                }
                File file = null;
                File[] fileArray = new File(this.plugin.getDataFolder(), lIlIlIIIl[llIIlIIIl[81]]).listFiles();
                int n2 = fileArray.length;
                int n3 = llIIlIIIl[1];
                while (SetupCommand.lIlIlIIlIII(n3, n2)) {
                    File file2 = fileArray[n3];
                    if (SetupCommand.lIlIlIIlIIl(file2.getName().equalsIgnoreCase(stringArray[llIIlIIIl[0]]) ? 1 : 0)) {
                        file = file2;
                        "".length();
                        if (null == null) break;
                        return ((1 + 126 - 125 + 133 ^ 128 + 152 - 269 + 168) & (8 + 46 - 41 + 161 ^ 70 + 110 - 26 + 0 ^ -" ".length())) != 0;
                    }
                    ++n3;
                    "".length();
                    if ("   ".length() > " ".length()) continue;
                    return ((0x1C ^ 0x17) & ~(0x55 ^ 0x5E)) != 0;
                }
                if (!SetupCommand.lIlIlIIllII(file) || SetupCommand.lIlIlIIIlll(file.exists() ? 1 : 0)) {
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[82]]).append(stringArray[llIIlIIIl[0]]).append(lIlIlIIIl[llIIlIIIl[83]]))));
                    "".length();
                    if (" ".length() > 0) break;
                    return ((0xC8 ^ 0x93 ^ (0x98 ^ 0x80) & ~(0x10 ^ 8)) & (86 + 167 - 178 + 120 ^ 95 + 25 - 87 + 119 ^ -" ".length())) != 0;
                }
                this.plugin.getArenaManager().copyWorld(file.getName());
                this.plugin.getGameManager().getSetup().put(player, new Arena(this.plugin, file.getName()));
                "".length();
                new BukkitRunnable(){
                    private static final /* synthetic */ String[] lllIllI;
                    private static final /* synthetic */ int[] llllIII;

                    private static String lIlIIllIl(String string, String string2) {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllIII[3]), "DES");
                            Cipher cipher = Cipher.getInstance("DES");
                            cipher.init(llllIII[2], secretKeySpec);
                            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return null;
                        }
                    }

                    static {
                        1.lIlIlIIlI();
                        1.lIlIlIIII();
                    }

                    private static String lIlIIlIlI(String string, String string2) {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                            Cipher cipher = Cipher.getInstance("Blowfish");
                            cipher.init(llllIII[2], secretKeySpec);
                            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return null;
                        }
                    }

                    private static void lIlIlIIII() {
                        lllIllI = new String[llllIII[2]];
                        1.lllIllI[1.llllIII[0]] = 1.lIlIIlIlI("ia3gS90ETytjXukPPda+dA==", "pzEZk");
                        1.lllIllI[1.llllIII[1]] = 1.lIlIIllIl("5YztX02CwkkuD+yfxS2B8UurpPUuaNPeYd6e0paixS3yOT/WtpYObwbEXaSsmDTFfvLdWf7DPW/mbtXbhGYAbw==", "qIakC");
                    }

                    public void run() {
                        player.setGameMode(GameMode.CREATIVE);
                        player.performCommand(String.valueOf(new StringBuilder().append(lllIllI[llllIII[0]]).append(stringArray[llllIII[1]])));
                        "".length();
                        SetupListener.getInstance().setItemsSetup(player);
                        player.sendMessage(SetupCommand.this.c(1.lllIllI[1.llllIII[1]]));
                    }

                    private static void lIlIlIIlI() {
                        llllIII = new int[4];
                        1.llllIII[0] = (0x61 ^ 0x3D ^ (0xD6 ^ 0xB9)) & (141 + 25 - 156 + 144 ^ 125 + 13 - 123 + 154 ^ -" ".length());
                        1.llllIII[1] = " ".length();
                        1.llllIII[2] = "  ".length();
                        1.llllIII[3] = 38 + 69 - 6 + 29 ^ 78 + 125 - 123 + 58;
                    }
                }.runTaskLater((Plugin)this.plugin, 20L);
                "".length();
                "".length();
                if ("   ".length() != 0) break;
                return ((0xCD ^ 0xC6) & ~(0x34 ^ 0x3F)) != 0;
            }
            case 7: {
                this.plugin.getGameManager().setSpawn(player.getLocation());
                this.plugin.getSettings().set(lIlIlIIIl[llIIlIIIl[84]], this.plugin.getUtil().getStringFormLocation(this.plugin.getGameManager().getSpawn()));
                this.plugin.getSettings().save().reload();
                player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[85]]));
                "".length();
                if (null == null) break;
                return ((0x42 ^ 0x1D ^ "  ".length()) & (0x49 ^ 9 ^ (0x25 ^ 0x38) ^ -" ".length())) != 0;
            }
            case 8: {
                if (SetupCommand.lIlIlIIlIII(stringArray.length, llIIlIIIl[3])) {
                    player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[86]]));
                    "".length();
                    if ((41 + 39 - 39 + 128 ^ 108 + 69 - 109 + 105) != 0) break;
                    return ((88 + 176 - 86 + 19 ^ 81 + 23 - 83 + 127) & (88 + 221 - 214 + 153 ^ 0 + 101 - -52 + 16 ^ -" ".length())) != 0;
                }
                World world = null;
                Iterator iterator = Bukkit.getWorlds().iterator();
                while (SetupCommand.lIlIlIIlIIl(iterator.hasNext() ? 1 : 0)) {
                    World world2 = (World)iterator.next();
                    if (SetupCommand.lIlIlIIlIIl(world2.getName().equalsIgnoreCase(stringArray[llIIlIIIl[0]]) ? 1 : 0)) {
                        world = world2;
                        "".length();
                        if (" ".length() > 0) break;
                        return ((125 + 50 - 144 + 118 ^ 128 + 154 - 205 + 107) & (0x1F ^ 0x1A ^ (0x67 ^ 0x4F) ^ -" ".length())) != 0;
                    }
                    "".length();
                    if ("   ".length() != 0) continue;
                    return ((48 + 75 - -107 + 4 ^ 31 + 140 - 13 + 9) & (192 + 79 - 40 + 0 ^ 60 + 66 - -5 + 39 ^ -" ".length())) != 0;
                }
                if (SetupCommand.lIlIlIIllIl(world)) {
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[87]]).append(stringArray[llIIlIIIl[0]]).append(lIlIlIIIl[llIIlIIIl[88]]))));
                    "".length();
                    if ((0x9A ^ 0x9E) > -" ".length()) break;
                    return ((0x88 ^ 0xB0) & ~(0x90 ^ 0xA8)) != 0;
                }
                player.teleport(new Location(world, 0.0, 100.0, 0.0, 0.0f, 0.0f));
                "".length();
                player.setAllowFlight(llIIlIIIl[0]);
                player.setFlying(llIIlIIIl[0]);
                "".length();
                if (-"  ".length() <= 0) break;
                return ((0xEC ^ 0x89 ^ (0x57 ^ 0x29)) & (131 + 20 - 2 + 8 ^ 33 + 132 - 84 + 53 ^ -" ".length())) != 0;
            }
            default: {
                this.sendHelp(player, string);
            }
        }
        return llIIlIIIl[1];
    }

    private static void lIIIlllllll() {
        lIlIlIIIl = new String[llIIlIIIl[109]];
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[1]] = SetupCommand.llllIlIIlI("Z+1CR5QzfSEuzWefQShwJaDqeQuNxUz4", "NRflJ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[0]] = SetupCommand.llllIlIlIl("IxI2NikpEjZrOCsFKCw7PR4qKztgFCooJS8ZITY=", "NwEEH");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[3]] = SetupCommand.llllIlIlIl("MjsWLh8nPg==", "BIsXv");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[4]] = SetupCommand.llllIlIllI("oDEyj+8pX8M=", "EkvKG");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[5]] = SetupCommand.llllIlIlIl("LggNHR40Bgw=", "Fgary");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[6]] = SetupCommand.llllIlIlIl("Dg40Ah4=", "moSgm");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[7]] = SetupCommand.llllIlIlIl("IzkIAyY9NgY=", "TXawR");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[8]] = SetupCommand.llllIlIllI("wtDNAvPrYjc=", "bkZkq");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[9]] = SetupCommand.llllIlIlIl("KisIID0s", "IYmAI");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[10]] = SetupCommand.llllIlIlIl("Nj4ENSc1IQwsPQ==", "ENeBI");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[11]] = SetupCommand.llllIlIIlI("8N044juwUfQ=", "SMkEo");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[12]] = SetupCommand.llllIlIIlI("aQ2BQXoPHY8=", "gcmUN");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[13]] = SetupCommand.llllIlIIlI("pANfw1mwAgQYrXqDUfzvlxiteoNR/O+XhqPRQDTzde71gX/UNQjAAXfy/5KQNX4FgypkQdksdjIac0sRK3dZKg==", "rhoyZ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[14]] = SetupCommand.llllIlIllI("370/tOhUpyuOMWM+1k9Z6FYQXruLo5AutXL9ddJgNwopM2tDDttiRo7WQPX57PY+o7PWC7eJRhtWEF67i6OQLv9hBFpAo3eG", "VWgtv");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[15]] = SetupCommand.llllIlIllI("OMiW+Jfr+To=", "bEcbc");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[16]] = SetupCommand.llllIlIlIl("FCEtFTkBJA==", "dSHcP");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[17]] = SetupCommand.llllIlIllI("dLfh269GvXAGnzxU2YJUR5j2aZEMSH5wl8NVHNIu9T4=", "RwsuC");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[18]] = SetupCommand.llllIlIllI("OuvlWKLkBwONX5+pjbXoo35W+ySOPC1HtJQrEyGt+Ir5mx+AnH3c/nGRXB1HulQQOhznQHGe0Hd7e8SIkiNFbv8IsOqbKiR7", "GZvzG");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[19]] = SetupCommand.llllIlIlIl("JQMcIgIyBQw=", "FloOg");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[20]] = SetupCommand.llllIlIIlI("+7Xql7WetZAXXzNN3pYsPwsB8USLIAy1CYi/wAXrsGk=", "DmTYN");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[21]] = SetupCommand.llllIlIlIl("djMvCj1wOhcTLXAhExFoJDoTRSQ/MRcRIT88VhIgNSATRTw4N1YGJyM/ExEhM3IXFTg1MwQWaCQ9VgctcCETACZ+", "PRveH");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[22]] = SetupCommand.llllIlIlIl("", "IKeSP");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[23]] = SetupCommand.llllIlIlIl("UCxbGC0COgRLOAQqAgItAW8EGS0AJhEcaFB4CEsuBCAZSz8eKgYOaAInEUs9BSoGSz8fIxhLOxMqVAI8WA==", "vOtkH");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[24]] = SetupCommand.llllIlIllI("h2ZO+GprkWwM3SWkco/Uh46qzHMXdHvkrphI5rTVESeOt/7XhKqBIRHPhWHuSLOqeMR+fI8Y9p2OqsxzF3R75KUQj8x3/OtF", "sPfdD");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[25]] = SetupCommand.llllIlIllI("CVIhpob8SAk=", "QLljL");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[26]] = SetupCommand.llllIlIlIl("JhY=", "cEIyl");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[27]] = SetupCommand.llllIlIIlI("fq7hUKP/owKd++4R4xurIKB6AQfoGkA5mS2vscI+3Gg=", "HITSr");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[28]] = SetupCommand.llllIlIllI("+s4w0Ic/D0Esx2eITreKMbOAm2a2li+jXNPPvx9SbYHBNXcjQOfCLw==", "cBaTO");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[29]] = SetupCommand.llllIlIlIl("IRU=", "dFhgy");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[30]] = SetupCommand.llllIlIllI("O51+g3GN7PSC134pYfeUR0vt2GQcXsq6n495NGq3lUE=", "Hbdel");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[31]] = SetupCommand.llllIlIllI("LGoO270T35UQAdRaNnndexMxVNAUhVczkctPOKqwy8E=", "OxAKG");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[32]] = SetupCommand.llllIlIIlI("it55Uk9WrXZT8wyDjuhxefvPahNA/PYS+TGi2zqF506EEBaDYZjoS7Wjiospt4hH", "YlcfD");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[33]] = SetupCommand.llllIlIlIl("HiAkIgo=", "mTEVy");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[34]] = SetupCommand.llllIlIlIl("TApJAy4eHBZQIwUFCRc5CwRGAz8LHRVQdxkGCh9kGAgIGy4ORhIVKgdX", "jifpK");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[35]] = SetupCommand.llllIlIIlI("BK0h/6Xs9TY=", "lJEkZ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[36]] = SetupCommand.llllIlIIlI("hl6og6RE2L0=", "emmyR");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[37]] = SetupCommand.llllIlIllI("dYiQTBvzsQQ=", "tbHIL");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[38]] = SetupCommand.llllIlIlIl("XDZEKh8OIBt5EhU5BD4IGzhLKg4bIRh5Rgk6BzZVCDQFMh8eeh88Gxdr", "zUkYz");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[39]] = SetupCommand.llllIlIllI("umGQKpdonvdYI4cFsB7qjA==", "UGPtt");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[40]] = SetupCommand.llllIlIIlI("Vu4fZ2VaXSsjmd1YrhoZlw==", "imrWX");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[41]] = SetupCommand.llllIlIllI("cUH1nVNqIQFEKfzaw5zV9W8nKnk5uwoIEhKD12+wEmdO2TBRlHPdyQ==", "pLwhF");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[42]] = SetupCommand.llllIlIllI("CrAyOgKK7owWmn3H7P67+g==", "Fsrqy");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[43]] = SetupCommand.llllIlIIlI("0XkyEpMpe3Y=", "zXQVb");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[44]] = SetupCommand.llllIlIllI("dm5PKzfQpDZDt52X9yE4ECNroJXmUx7Y", "ZLPeg");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[45]] = SetupCommand.llllIlIllI("UB/muTG39PArc+yxEOMPY5b/jFQ2FFLCMicT2txF6EWLBefikpOJ9xfhU6WiAmh3", "UNGxK");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[46]] = SetupCommand.llllIlIIlI("GLfT0h5+les=", "dAQBJ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[47]] = SetupCommand.llllIlIllI("PXewDVV/60k7X2W8MODxog==", "arGLB");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[48]] = SetupCommand.llllIlIllI("uDeA8URXaYqpCqDC8TCkZA==", "Gfwlm");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[49]] = SetupCommand.llllIlIllI("Uwq/6XMm8XunnESbLXriY327tRvZl8eJQ7IO5zSwcSN52XTqdSpLNQ==", "vSBNA");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[50]] = SetupCommand.llllIlIllI("KD/4rx0TJ5I=", "ekdfT");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[51]] = SetupCommand.llllIlIllI("9kYFtk49a9w=", "dmwhl");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[52]] = SetupCommand.llllIlIllI("OFhYnCXVclHQAEvaClnWKZglspWA5yBi9EjTLsVaSp5gdt8Bw/MFo5S2x6ZtWuoG", "FTHcj");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[53]] = SetupCommand.llllIlIIlI("XDQ3OJmeHkQyMXGupMdNAIVO8r8vGhNWtwlLhkqkiQy+bp6vgDhb06s5INPm7kv8", "FIUDo");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[54]] = SetupCommand.llllIlIllI("hEXT+Noeljo=", "fSKmK");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[55]] = SetupCommand.llllIlIlIl("UCgdJCYXaSgpPRsgIyQmVjwjZTwZJSIiJhckLGUwEysoNnQSKD8pMVYqISw3HWkpICYTKiUqdA9pICQ6AiwjICZWOT8gJx8mIyQwGWk+LT0QPWM=", "vIMET");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[56]] = SetupCommand.llllIlIIlI("XC4UN2E2ODDE+XRcRRAebYj11zLhW3DRu4cCvZ7jRcl2B3ScZ+unWXgF9ptOYhGHo2ioOe1/tgsOQBtshDUWEyo+2/dwjV6Z", "khutO");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[57]] = SetupCommand.llllIlIIlI("kmiEnHkgMNU+Xb0dsfwv2fMLWvOjIpckLcYAvzsixtGOpIycJcN6ix2ACertth1u", "anxaJ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[58]] = SetupCommand.llllIlIlIl("bDp3OA8+LChrCSs+PThKKSs9Kh4veWQlCyc8Zg==", "JYXKj");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[59]] = SetupCommand.llllIlIllI("XwfUUDvbXjM=", "tkvLm");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[60]] = SetupCommand.llllIlIlIl("aQs9HhM8SAsZAm8JBQQfLgwQVh83ARoCCW4=", "Ohivz");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[61]] = SetupCommand.llllIlIllI("2MTz3yaO0mXgbq/yYs90hlUd8101EjqqcktCBb5SmYmKKPk4auMp0Toe8GPev+7y", "FzQPg");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[62]] = SetupCommand.llllIlIllI("1rxgwAVD+MQ6KvT0SLwhMDvOafHZ1RBDyI8Y7HoQ4eY=", "ZaOQJ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[63]] = SetupCommand.llllIlIIlI("n3P5rueK9yUCZ4lq7x1jbQLntpVesgMZd3M7wXfXs7c=", "djxgD");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[64]] = SetupCommand.llllIlIllI("idppF6c1IjI=", "cxbeb");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[65]] = SetupCommand.llllIlIllI("fYi58IYvStVEHgLuF97+eblatd8njWpdbkYuf23V2aUBnn1BxpMZT6En41Qex2HgFlpCF6Fff1k=", "ylwSb");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[66]] = SetupCommand.llllIlIlIl("", "rlpWc");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[67]] = SetupCommand.llllIlIlIl("fgpNFFbDqEhNHjAxHANYCz0OH1gENAEIE0crDQcdBCxIHxACeA4CChQsSBsXDjYcRQ==", "Xhkxg");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[68]] = SetupCommand.llllIlIIlI("kifBrWjPgwU6Ny+rrxXn8CNm51wb7MBt4+prmD+boGnQxo5apQ9xaMVgI64j8j5rM4cMhd1F/IA=", "uMjeY");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[69]] = SetupCommand.llllIlIllI("mlTajWxxGVOl6w0LsKDCy8zYpIceYWb6uoLOqeoXwsY2z4oIQuG0z3hbkQzzx8FE01kjuNmD/geL4CllsO88w1c4jSX36yHlM6dtvz7cXl6zkxjC3dkiF6fjGAxdi81u", "ULVBx");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[70]] = SetupCommand.llllIlIlIl("", "OdRev");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[71]] = SetupCommand.llllIlIIlI("4k7HXw1RC58=", "jwXRP");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[72]] = SetupCommand.llllIlIIlI("rKopi96Q7n5NY3J+Wf/TYTHEzOyaQ+ztP1CuKBvFtklTcypDl/6IdEMwUp0LYNVR", "eoaNQ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[73]] = SetupCommand.llllIlIllI("EPFGHYHw9g10Ih4OzmXUt2xYsgzDduhWqj1WROxJVsQmmffdROgYjXl8GRhUyPxHFgmhVzsoizM=", "jCCxb");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[74]] = SetupCommand.llllIlIlIl("QjssCh1EOwoHFgV6FA0aBiNYFRkXegsXGwc/CxEeETYUG1gXOw4HHEo=", "dZxbx");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[75]] = SetupCommand.llllIlIIlI("mN2n50PP8vku+xs5CtRhV32AkRpPlOqRipJEPlG1TKg=", "ztHyr");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[76]] = SetupCommand.llllIlIlIl("ZAVhPSI2Ez5uMjJGci8qLRMgOnk=", "BfNNG");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[77]] = SetupCommand.llllIlIIlI("OyEC7R8j/KmQsjUOoiFv0g/mQigEgC8C", "cRAWo");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[78]] = SetupCommand.llllIlIlIl("bxpGCQw9DBlaCjscCA4MaUUeFRslHVc=", "Iyizi");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[79]] = SetupCommand.llllIlIIlI("uP7aQZEU6KA=", "oTOxD");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[80]] = SetupCommand.llllIlIIlI("P2inyMRvV+KuW0IOp1EGEAN1sbPdhbAn", "dETqk");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[81]] = SetupCommand.llllIlIllI("0u25keTTymE=", "KfBOP");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[82]] = SetupCommand.llllIlIlIl("UDQ3GCsEMkMZPVY5DFBs", "vWcpN");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[83]] = SetupCommand.llllIlIllI("bbSSg4rE1qOMm0eRWTjT8FrAHOTF1vQ0zYOyCjDrY+ykWqzx223mdg==", "gruzX");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[84]] = SetupCommand.llllIlIllI("1MIXNuSFonDORv5dtLoBvMmxpkanujzA", "moXRg");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[85]] = SetupCommand.llllIlIlIl("aAIiMik5DVEuJy0CBSsnIEMZIztuARQnJm4QFC4tLRcUJmY=", "NcqBH");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[86]] = SetupCommand.llllIlIIlI("s+ZGxM3J1tiAtfefPo65jF+TGYMgO6Vv", "qgamR");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[87]] = SetupCommand.llllIlIIlI("59s6Jr5xfPz5TI6aLj8iPXe1z+e5gyNt", "kVOxv");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[88]] = SetupCommand.llllIlIIlI("z4S5X7XDKMY=", "euiVH");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[89]] = SetupCommand.llllIlIlIl("", "mMHsV");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[90]] = SetupCommand.llllIlIllI("Y3ehx+b/pqXyHjQxIuDhGw==", "XeJiv");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[91]] = SetupCommand.llllIlIllI("MwyepcLxB535t22xv/TJcrrCIIkKUj9mi9NyCq6S1fw=", "YWWqt");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[92]] = SetupCommand.llllIlIIlI("0oJ/sNAOYpdLyxFLzXRWfw==", "cvXah");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[93]] = SetupCommand.llllIlIllI("eXKK3jTadjANlrYufCpF8JgOXiilG27I", "kYbxg");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[94]] = SetupCommand.llllIlIIlI("ZxmjRM2ZbzvwSFLBycjMIw==", "AFnfv");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[95]] = SetupCommand.llllIlIllI("SxUHF5Xca8Cz4lhkIURJymVuEfPx9mPDZT+bFeFv7BZeuMvQqcpg3Q==", "LQyby");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[96]] = SetupCommand.llllIlIlIl("dR4EPDVzXjRtfw==", "SxQOP");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[97]] = SetupCommand.llllIlIlIl("VhAWDgwRChgPQVZeHxYMVhsLBwICHVkKDBoXHhACG1Y=", "vxybc");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[98]] = SetupCommand.llllIlIlIl("fi4mJQt4bhZ0QQ==", "XHsVn");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[99]] = SetupCommand.llllIlIIlI("hjVEh1fDegt/xwRryWTMdEq+yO8Vu1VbGHQdKo7dOqE=", "FUppo");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[100]] = SetupCommand.llllIlIllI("c0rGorzGzmvYVeTSi4GChA==", "wQzvy");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[101]] = SetupCommand.llllIlIllI("MPBXGg7EPZ5dyUbW+U3J3gtyR4x8ZuppZc6pb/lCsGgRP/m6jJYTOQ==", "FuJLI");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[102]] = SetupCommand.llllIlIIlI("Qa3uXkEv1MIDNsDUe9x2Fw==", "Jjuur");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[103]] = SetupCommand.llllIlIlIl("WRUnID8KVGZhPA0ZZiQoHBcyInoYGGYkOx4TaA==", "yvFGZ");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[104]] = SetupCommand.llllIlIlIl("UwsNJSxVSz10Zg==", "umXVI");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[105]] = SetupCommand.llllIlIIlI("y6WXGQmL7gS37H62Knk3018aeFTYPWp1", "WDmeF");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[106]] = SetupCommand.llllIlIlIl("YzMgGhNlcxBLWQ==", "EUuiv");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[107]] = SetupCommand.llllIlIIlI("Lv1caaLDeap4Dt/nJkGLXmgh+dVYFGK5BUl8IcxE60E=", "ATVcm");
        SetupCommand.lIlIlIIIl[SetupCommand.llIIlIIIl[108]] = SetupCommand.llllIlIIlI("oNsteiuR9TM=", "vISaL");
    }

    private static String llllIlIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlIIIl[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlIIIl[1];
        while (SetupCommand.lIlIlIIlIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIlIlIIllIl(Object object) {
        return object == null;
    }

    private static String llllIlIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIlIIIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIlIIIlll(int n) {
        return n == 0;
    }

    private static boolean lIlIlIIlIIl(int n) {
        return n != 0;
    }

    private static boolean lIlIlIIllII(Object object) {
        return object != null;
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)llIIlIIIl[39], (String)string);
    }

    private void sendHelp(Player player, String string) {
        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[89]]));
        if (SetupCommand.lIlIlIIlIIl(this.plugin.getGameManager().getSetup().containsKey(player) ? 1 : 0)) {
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[90]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[91]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[92]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[93]]))));
            "".length();
            if (-" ".length() > " ".length()) {
                return;
            }
        } else {
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[94]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[95]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[96]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[97]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[98]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[99]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[100]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[101]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[102]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[103]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[104]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[105]]))));
            player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIIIl[llIIlIIIl[106]]).append(string.toLowerCase()).append(lIlIlIIIl[llIIlIIIl[107]]))));
        }
        player.sendMessage(this.c(lIlIlIIIl[llIIlIIIl[108]]));
    }
}

