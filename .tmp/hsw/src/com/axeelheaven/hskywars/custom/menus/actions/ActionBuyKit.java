/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.kits.Kit;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyKit
implements MenuActionInterface {
    private static final /* synthetic */ String[] lIIllIlll;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIlIlllll;

    static {
        ActionBuyKit.lIIIIIlIIIl();
        ActionBuyKit.lllIIIIIIl();
    }

    private static int lIIIIIlIIll(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<Kit> iterator = this.plugin.getKitsManager().getKits().values().iterator();
        while (ActionBuyKit.lIIIIIlIlIl(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Kit kit = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIIllIlll[lIlIlllll[9]]).append(kit.getName().toLowerCase()).append(lIIllIlll[lIlIlllll[10]]));
            if (ActionBuyKit.lIIIIIlIlIl(kit.isPermission() ? 1 : 0) && ActionBuyKit.lIIIIIlIllI(player.hasPermission(lIIllIlll[lIlIlllll[11]]) ? 1 : 0) && ActionBuyKit.lIIIIIlIllI(player.hasPermission(String.valueOf(new StringBuilder().append(lIIllIlll[lIlIlllll[12]]).append(kit.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIllIlll[lIlIlllll[13]]);
                "".length();
                if (((0x7D ^ 0x54) & ~(0x2C ^ 5)) < 0) {
                    return null;
                }
            } else if (ActionBuyKit.lIIIIIlIlIl(hData.getList(DataType.PURCHASED_KITS).contains(kit.getName()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIllIlll[lIlIlllll[14]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else if (ActionBuyKit.lIIIIIlIlll(ActionBuyKit.lIIIIIllIII(hData.getEconomy().getCoins(), kit.getPrice()))) {
                string3 = menuInterface.getConfig().getString(lIIllIlll[lIlIlllll[15]]).replace(lIIllIlll[lIlIlllll[16]], String.valueOf((double)kit.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if ("   ".length() == 0) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(lIIllIlll[lIlIlllll[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ((4 ^ 0x35 ^ (0xF2 ^ 0xC7)) == (75 + 78 - 14 + 30 ^ 69 + 19 - -19 + 66)) continue;
            return null;
        }
        return string;
    }

    private static boolean lIIIIIlIlIl(int n) {
        return n != 0;
    }

    private static boolean lIIIIIlIlll(int n) {
        return n < 0;
    }

    private static boolean lIIIIIllIll(int n, int n2) {
        return n < n2;
    }

    private static String llIllIlIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlllll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlllll[0];
        while (ActionBuyKit.lIIIIIllIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x81 ^ 0xC2 ^ (0x36 ^ 0x67)) & (0xDE ^ 0xA0 ^ (0x35 ^ 0x59) ^ -" ".length())) < (113 + 48 - 52 + 32 ^ 103 + 104 - 193 + 123)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static String llIllIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlllll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lllIIIIIIl() {
        lIIllIlll = new String[lIlIlllll[18]];
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[0]] = ActionBuyKit.llIllIlIlI("HSoZEyQUKwFEOBwtAUR5", "uYrjS");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[1]] = ActionBuyKit.llIllIlIlI("AQkkFy4ICDxAMgAOPEA=", "izOnY");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[2]] = ActionBuyKit.llIllIlIll("sPd/fYZ/GeLHBsyXMBzgaypWT6LvrB1JHKFhHC4paGQ=", "AzAYl");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[3]] = ActionBuyKit.llIllIlllI("GwRH4ejq87HW+xMjn9sKJJE2eGqx7hsr", "unwOC");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[4]] = ActionBuyKit.llIllIlIll("U2qfAYnZqeJJZVo22z6VpaMbLPnwW2UeZ9tqHBtQhrc=", "CMcrq");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[5]] = ActionBuyKit.llIllIlllI("TjDxe5xD5S9jtp0WAHm3rYkDccztLKa2", "kLram");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[6]] = ActionBuyKit.llIllIlIll("pNKkLCqdO0M=", "kMnDU");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[7]] = ActionBuyKit.llIllIlIll("3wbdE+FNiRmapP6rorBJYC8Byr+4h2Cx", "DJkIm");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[8]] = ActionBuyKit.llIllIlllI("QrgbNCJ9x1Q=", "YMMYB");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[9]] = ActionBuyKit.llIllIlllI("3ejxswOdG3Ef7diJOJV1XA==", "Ekady");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[10]] = ActionBuyKit.llIllIlIlI("MDcGADAKeg==", "oDraD");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[11]] = ActionBuyKit.llIllIlIlI("JDIlMDUtMz1nKSU1PWdo", "LANIB");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[12]] = ActionBuyKit.llIllIlIlI("DzEBExYGMBlECg42GUQ=", "gBjja");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[13]] = ActionBuyKit.llIllIlllI("ouB4BpcUoxhffO7m7UaYlX5+YOmv6m/w", "oybVO");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[14]] = ActionBuyKit.llIllIlllI("T35ReqxGeNVa0xS+8NGiOrZkz8g1StN0", "pmwSU");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[15]] = ActionBuyKit.llIllIlllI("iMt/OOHxv6BOhqdD3+wfABcW506QPxxJ", "tQDKs");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[16]] = ActionBuyKit.llIllIlllI("uGs/sxj1tqedWdjL7E6poQ==", "zRVnZ");
        ActionBuyKit.lIIllIlll[ActionBuyKit.lIlIlllll[17]] = ActionBuyKit.llIllIlllI("yxLuz+l5k0HIf0qNHbjVBA==", "iJYSH");
    }

    private static String llIllIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Kit kit = this.plugin.getKitsManager().getKit(string);
        if (ActionBuyKit.lIIIIIlIlIl(kit.isPermission() ? 1 : 0) && ActionBuyKit.lIIIIIlIllI(player.hasPermission(lIIllIlll[lIlIlllll[0]]) ? 1 : 0) && ActionBuyKit.lIIIIIlIllI(player.hasPermission(String.valueOf(new StringBuilder().append(lIIllIlll[lIlIlllll[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllIlll[lIlIlllll[2]])));
            return lIlIlllll[0];
        }
        if (ActionBuyKit.lIIIIIlIlIl(kit.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllIlll[lIlIlllll[3]])));
            return lIlIlllll[0];
        }
        if (ActionBuyKit.lIIIIIlIlIl(hData.getList(DataType.PURCHASED_KITS).contains(kit.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllIlll[lIlIlllll[4]])));
            return lIlIlllll[0];
        }
        if (ActionBuyKit.lIIIIIlIlll(ActionBuyKit.lIIIIIlIIll(hData.getEconomy().getCoins(), kit.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllIlll[lIlIlllll[5]]).replace(lIIllIlll[lIlIlllll[6]], String.valueOf(kit.getPrice()))));
            return lIlIlllll[0];
        }
        hData.getEconomy().removeCoins(kit.getPrice());
        hData.getList(DataType.PURCHASED_KITS).add(kit.getName());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllIlll[lIlIlllll[7]]).replace(lIIllIlll[lIlIlllll[8]], kit.getName())));
        return lIlIlllll[1];
    }

    private static boolean lIIIIIlIllI(int n) {
        return n == 0;
    }

    private static void lIIIIIlIIIl() {
        lIlIlllll = new int[19];
        ActionBuyKit.lIlIlllll[0] = (0xA9 ^ 0x8E) & ~(0x82 ^ 0xA5);
        ActionBuyKit.lIlIlllll[1] = " ".length();
        ActionBuyKit.lIlIlllll[2] = "  ".length();
        ActionBuyKit.lIlIlllll[3] = "   ".length();
        ActionBuyKit.lIlIlllll[4] = 123 + 152 - 259 + 161 ^ 175 + 46 - 173 + 133;
        ActionBuyKit.lIlIlllll[5] = 0x42 ^ 0x47;
        ActionBuyKit.lIlIlllll[6] = 0x32 ^ 0x34;
        ActionBuyKit.lIlIlllll[7] = 0x8F ^ 0x88;
        ActionBuyKit.lIlIlllll[8] = 0x91 ^ 0x99;
        ActionBuyKit.lIlIlllll[9] = 0x1F ^ 0x16;
        ActionBuyKit.lIlIlllll[10] = 0xB3 ^ 0xB9;
        ActionBuyKit.lIlIlllll[11] = 0x2C ^ 0x15 ^ (0x5A ^ 0x68);
        ActionBuyKit.lIlIlllll[12] = 0x37 ^ 0x3B;
        ActionBuyKit.lIlIlllll[13] = 7 ^ 0x35 ^ (0xBE ^ 0x81);
        ActionBuyKit.lIlIlllll[14] = 51 + 169 - 150 + 103 ^ 86 + 91 - 26 + 12;
        ActionBuyKit.lIlIlllll[15] = 0x9A ^ 0xC2 ^ (0xD4 ^ 0x83);
        ActionBuyKit.lIlIlllll[16] = 0xB9 ^ 0xA9;
        ActionBuyKit.lIlIlllll[17] = 163 + 42 - 159 + 133 ^ 118 + 118 - 168 + 94;
        ActionBuyKit.lIlIlllll[18] = 0x34 ^ 0x59 ^ 22 + 92 - -13 + 0;
    }

    private static int lIIIIIllIII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    public ActionBuyKit(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }
}

