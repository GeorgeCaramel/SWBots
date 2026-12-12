/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.SignChangeEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.material.Sign
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.signs.HSign;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.material.Sign;

public class SignListener
implements Listener {
    private static final /* synthetic */ String[] lIIllIIIl;
    private static final /* synthetic */ int[] lIlIlllIl;
    private /* synthetic */ HSkyWars plugin;

    @EventHandler
    public void onSign(SignChangeEvent signChangeEvent) {
        Player player = signChangeEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (SignListener.lIIIIIIlllI(player.hasPermission(lIIllIIIl[lIlIlllIl[0]]) ? 1 : 0) && SignListener.lIIIIIIlllI(signChangeEvent.getLine(lIlIlllIl[0]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[1]]) ? 1 : 0)) {
            Location location = signChangeEvent.getBlock().getLocation();
            if (!SignListener.lIIIIIIllll(signChangeEvent.getLine(lIlIlllIl[1])) || SignListener.lIIIIIlIIII(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[2]]) ? 1 : 0) && SignListener.lIIIIIlIIII(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[3]]) ? 1 : 0) && SignListener.lIIIIIlIIII(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[4]]) ? 1 : 0) && SignListener.lIIIIIlIIII(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[5]]) ? 1 : 0) && SignListener.lIIIIIlIlII(this.plugin.getArenaManager().getArena(signChangeEvent.getLine(lIlIlllIl[1])))) {
                signChangeEvent.getBlock().breakNaturally();
                "".length();
                if (SignListener.lIIIIIIlllI(hData.getString(DataType.LANG).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[6]]) ? 1 : 0)) {
                    player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIIllIIIl[lIlIlllIl[7]])));
                    "".length();
                    if ("   ".length() != "   ".length()) {
                        return;
                    }
                } else {
                    player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIIllIIIl[lIlIlllIl[8]])));
                    "".length();
                    if (-(0x1D ^ 0x75 ^ (0x44 ^ 0x29)) >= 0) {
                        return;
                    }
                }
            } else {
                String string = this.plugin.getUtil().randomString(lIlIlllIl[5]);
                if (SignListener.lIIIIIIlllI(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[9]]) ? 1 : 0)) {
                    this.plugin.getSignManager().getData().put(location, new HSign(this.plugin, string, location, lIlIlllIl[1]));
                    "".length();
                    this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[10]]).append(string).append(lIIllIIIl[lIlIlllIl[11]])), lIlIlllIl[0]);
                    this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[12]]).append(string).append(lIIllIIIl[lIlIlllIl[13]])), lIIllIIIl[lIlIlllIl[14]]);
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else if (!SignListener.lIIIIIlIIII(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[15]]) ? 1 : 0) || !SignListener.lIIIIIlIIII(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[16]]) ? 1 : 0) || SignListener.lIIIIIIlllI(signChangeEvent.getLine(lIlIlllIl[1]).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[17]]) ? 1 : 0)) {
                    this.plugin.getSignManager().getData().put(location, new HSign(this.plugin, string, location, ArenaType.valueOf(signChangeEvent.getLine(lIlIlllIl[1]).toUpperCase())));
                    "".length();
                    this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[18]]).append(string).append(lIIllIIIl[lIlIlllIl[19]])), lIlIlllIl[1]);
                    this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[20]]).append(string).append(lIIllIIIl[lIlIlllIl[21]])), signChangeEvent.getLine(lIlIlllIl[1]).toUpperCase());
                    "".length();
                    if (-"   ".length() >= 0) {
                        return;
                    }
                } else {
                    this.plugin.getSignManager().getData().put(location, new HSign(this.plugin, string, location, this.plugin.getArenaManager().getArena(signChangeEvent.getLine(lIlIlllIl[1]))));
                    "".length();
                    this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[22]]).append(string).append(lIIllIIIl[lIlIlllIl[23]])), lIlIlllIl[0]);
                    this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[24]]).append(string).append(lIIllIIIl[lIlIlllIl[25]])), this.plugin.getArenaManager().getArena(signChangeEvent.getLine(lIlIlllIl[1])).getName());
                }
                this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[26]]).append(string).append(lIIllIIIl[lIlIlllIl[27]])), this.plugin.getUtil().getStringFormLocation(location));
                this.plugin.getSigns().save().reload();
                if (SignListener.lIIIIIIlllI(hData.getString(DataType.LANG).equalsIgnoreCase(lIIllIIIl[lIlIlllIl[28]]) ? 1 : 0)) {
                    player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.GREEN).append(lIIllIIIl[lIlIlllIl[29]])));
                    "".length();
                    if (((0xA7 ^ 0xA8) & ~(0x33 ^ 0x3C)) > ((0x1A ^ 0x44) & ~(0x15 ^ 0x4B))) {
                        return;
                    }
                } else {
                    player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.GREEN).append(lIIllIIIl[lIlIlllIl[30]])));
                }
            }
        }
    }

    private static String llIlIlllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlllIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlllIl[0];
        while (SignListener.lIIIIIlllII(n3, n2)) {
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

    private static boolean lIIIIIIlllI(int n) {
        return n != 0;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent blockBreakEvent) {
        Player player = blockBreakEvent.getPlayer();
        Block block = blockBreakEvent.getBlock();
        HSign hSign = this.plugin.getSignManager().getData().get(block.getLocation());
        if (SignListener.lIIIIIlIlII(hSign)) {
            return;
        }
        if (SignListener.lIIIIIIlllI(player.getGameMode().equals((Object)GameMode.CREATIVE) ? 1 : 0) && SignListener.lIIIIIIlllI(player.isSneaking() ? 1 : 0) && SignListener.lIIIIIIlllI(player.hasPermission(lIIllIIIl[lIlIlllIl[31]]) ? 1 : 0)) {
            this.plugin.getSigns().set(String.valueOf(new StringBuilder().append(lIIllIIIl[lIlIlllIl[32]]).append(hSign.getSection())), null);
            this.plugin.getSigns().save().reload();
            this.plugin.getSignManager().getData().remove(block.getLocation());
            "".length();
            Block block2 = block.getRelative(((Sign)block.getState().getData()).getAttachedFace());
            block2.setType(XMaterial.RED_STAINED_GLASS.parseMaterial());
            block2.setData(XMaterial.RED_STAINED_GLASS.getData());
            block.setType(XMaterial.AIR.parseMaterial());
            player.sendMessage(this.plugin.text(lIIllIIIl[lIlIlllIl[33]]));
            "".length();
            if (((0x88 ^ 0xC5) & ~(0x78 ^ 0x35)) >= "  ".length()) {
                return;
            }
        } else {
            blockBreakEvent.setCancelled(lIlIlllIl[1]);
        }
    }

    private static String llIlIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlllIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIllllIII() {
        lIIllIIIl = new String[lIlIlllIl[34]];
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[0]] = SignListener.llIlIllIIl("XBwqvBZcGTgoTK26ipJiyw==", "WIoqR");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[1]] = SignListener.llIlIlllII("NioWEg8=", "mbEER");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[2]] = SignListener.llIlIllIIl("Rdp6aRzqiuU=", "KFdSB");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[3]] = SignListener.llIlIllIIl("w1lZ5oAzQzE=", "RSLBJ");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[4]] = SignListener.llIlIllIIl("fvj6kX4k9aY=", "YvFme");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[5]] = SignListener.llIlIlllII("HAoUJRYK", "NKZnS");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[6]] = SignListener.llIlIlllII("Mjc=", "wdXwH");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[7]] = SignListener.llIlIllIIl("5MQdh4QDx+xbTkEpQ7Vm5pzGNsb3ORssBfo5DzBcDJjzqQBAAsu9muH0W4q90QllbMQfWbj0TBPEJPIgZ5zZKnHaY/6IkFCSf/BFFHWyyQU+4mrgZQNEos/aQvENzgV2", "cvxFl");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[8]] = SignListener.llIlIlllII("MhpEISEDFBAncwdVFys0CFUdLSZGGwEnN0YBC2IjEwFENjsDVQojPgNVCyRzEh0BYjIUEAojcwkHRDY7A1UDIz4DVQktNwNPRBEcKjpLFhYnOEsQEig+IQY=", "fudBS");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[9]] = SignListener.llIlIlllII("BSgpLSEa", "Wigin");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[10]] = SignListener.llIlIlllII("NgEbChAzARYYSg==", "Znxkd");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[11]] = SignListener.llIlIlllII("TBkfLiUWDg==", "bkpZD");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[12]] = SignListener.llIlIllllI("uRwKWRpj0d7wfljG/op1Vg==", "lYDvr");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[13]] = SignListener.llIlIlllII("VCUsMQ8=", "zQUAj");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[14]] = SignListener.llIlIllllI("s3cGIeVnDA4=", "qJElt");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[15]] = SignListener.llIlIllllI("F1sz5CgqtYQ=", "eWAPz");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[16]] = SignListener.llIlIlllII("ETMGHg==", "EvGSJ");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[17]] = SignListener.llIlIlllII("CxE0BQsd", "YPzNN");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[18]] = SignListener.llIlIlllII("KyssDjUuKyEcbw==", "GDOoA");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[19]] = SignListener.llIlIlllII("eiccGQogMA==", "TUsmk");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[20]] = SignListener.llIlIllIIl("QAoSCE7HioB8fj7ubHiKIg==", "AFjkP");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[21]] = SignListener.llIlIllIIl("39UfMkRlYvg=", "ChyXl");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[22]] = SignListener.llIlIllllI("1qczAumX0cfM3tbj8RBryA==", "wfIEQ");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[23]] = SignListener.llIlIllIIl("4bgPMjeJTfI=", "reRHa");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[24]] = SignListener.llIlIllIIl("72+1SFJyZ9yy+dkLKH0eyQ==", "mHVWd");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[25]] = SignListener.llIlIllllI("cK+qvN+xxZ4=", "tTdyt");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[26]] = SignListener.llIlIllllI("4v5VbqRRU7MnGYqTZMlpHw==", "ORKlK");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[27]] = SignListener.llIlIllllI("6r9sW+jPFg00SoIt9QyUaA==", "KxosC");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[28]] = SignListener.llIlIllllI("dcfZfX2nFR4=", "yoNDh");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[29]] = SignListener.llIlIllIIl("iLbjEraq6smrg1oqH863s+HL8tjK7HQ+k04RR+0tYRs=", "ZLHcO");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[30]] = SignListener.llIlIllllI("Jzr6PsXmULxCMXYEMBQPqsz7V4woC2gq", "QVHhe");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[31]] = SignListener.llIlIllllI("FNfWzu7XKMokaAett3VHXw==", "oUUuH");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[32]] = SignListener.llIlIllIIl("D/Fe9Q37XxrLw2Jm8wGpPg==", "AQvhv");
        SignListener.lIIllIIIl[SignListener.lIlIlllIl[33]] = SignListener.llIlIllIIl("jyXUUouLw53f5XoQp10D0vXogsywnPM4553JztmaqpE=", "lZHBn");
    }

    private static boolean lIIIIIlIIII(int n) {
        return n == 0;
    }

    private static void lIIIIIIllIl() {
        lIlIlllIl = new int[35];
        SignListener.lIlIlllIl[0] = (0xEE ^ 0x80 ^ (0x22 ^ 0x14)) & (109 + 144 - 20 + 3 ^ 127 + 122 - 172 + 103 ^ -" ".length());
        SignListener.lIlIlllIl[1] = " ".length();
        SignListener.lIlIlllIl[2] = "  ".length();
        SignListener.lIlIlllIl[3] = "   ".length();
        SignListener.lIlIlllIl[4] = 0xA2 ^ 0xA6;
        SignListener.lIlIlllIl[5] = 0x1E ^ 0x79 ^ (0xD4 ^ 0xB6);
        SignListener.lIlIlllIl[6] = 0x1E ^ 0x18;
        SignListener.lIlIlllIl[7] = 0x47 ^ 0x40;
        SignListener.lIlIlllIl[8] = 0x38 ^ 0xF ^ (0xBB ^ 0x84);
        SignListener.lIlIlllIl[9] = 0xC8 ^ 0xC1;
        SignListener.lIlIlllIl[10] = 0x71 ^ 0x5E ^ (0x32 ^ 0x17);
        SignListener.lIlIlllIl[11] = 0x3C ^ 0x1F ^ (0x9C ^ 0xB4);
        SignListener.lIlIlllIl[12] = 165 + 45 - 94 + 89 ^ 101 + 26 - 22 + 88;
        SignListener.lIlIlllIl[13] = 0xB7 ^ 0xBA;
        SignListener.lIlIlllIl[14] = 0xCB ^ 0xC5;
        SignListener.lIlIlllIl[15] = 0x4C ^ 0x43;
        SignListener.lIlIlllIl[16] = 123 + 112 - 168 + 85 ^ 63 + 48 - 73 + 98;
        SignListener.lIlIlllIl[17] = 0x34 ^ 0x25;
        SignListener.lIlIlllIl[18] = 0x8E ^ 0x87 ^ (0xDD ^ 0xC6);
        SignListener.lIlIlllIl[19] = 0x1F ^ 0xC;
        SignListener.lIlIlllIl[20] = 0x7C ^ 0x6D ^ (0x45 ^ 0x40);
        SignListener.lIlIlllIl[21] = 0x17 ^ 2;
        SignListener.lIlIlllIl[22] = 136 + 55 - 100 + 77 ^ 186 + 81 - 190 + 113;
        SignListener.lIlIlllIl[23] = 0xD1 ^ 0xC6;
        SignListener.lIlIlllIl[24] = 0x44 ^ 0x5C;
        SignListener.lIlIlllIl[25] = 0xC0 ^ 0x87 ^ (0x31 ^ 0x6F);
        SignListener.lIlIlllIl[26] = 0x8C ^ 0x96;
        SignListener.lIlIlllIl[27] = 0xA7 ^ 0x83 ^ (0x26 ^ 0x19);
        SignListener.lIlIlllIl[28] = 0x7A ^ 0xE ^ (0x5F ^ 0x37);
        SignListener.lIlIlllIl[29] = 0x50 ^ 0x4D;
        SignListener.lIlIlllIl[30] = 0x31 ^ 0x2F;
        SignListener.lIlIlllIl[31] = 0xB7 ^ 0xA8;
        SignListener.lIlIlllIl[32] = 0x4F ^ 0x6F;
        SignListener.lIlIlllIl[33] = 0x8F ^ 0xAE;
        SignListener.lIlIlllIl[34] = 63 + 26 - 21 + 80 ^ 81 + 36 - 100 + 165;
    }

    static {
        SignListener.lIIIIIIllIl();
        SignListener.llIllllIII();
    }

    private static boolean lIIIIIIllll(Object object) {
        return object != null;
    }

    private static String llIlIllIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlllIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlllIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public SignListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean lIIIIIlllII(int n, int n2) {
        return n < n2;
    }

    @EventHandler
    public void PlayerInteract(PlayerInteractEvent playerInteractEvent) {
        HSign hSign;
        Block block;
        Player player = playerInteractEvent.getPlayer();
        if (SignListener.lIIIIIIlllI(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0) && SignListener.lIIIIIIllll(block = playerInteractEvent.getClickedBlock()) && SignListener.lIIIIIIlllI(block.getType().equals((Object)Material.WALL_SIGN) ? 1 : 0) && SignListener.lIIIIIIllll(hSign = this.plugin.getSignManager().getData().get(block.getLocation())) && SignListener.lIIIIIIllll(hSign.getArena())) {
            hSign.getArena().addPlayer(player);
            "".length();
        }
    }

    private static boolean lIIIIIlIlII(Object object) {
        return object == null;
    }
}

