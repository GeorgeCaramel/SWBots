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
import com.axeelheaven.hskywars.options.taunts.Taunt;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyTaunt
implements MenuActionInterface {
    private static final /* synthetic */ int[] lIIIIllII;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIIIlIII;

    private static void lIlllIlIII() {
        lIIIIlIII = new String[lIIIIllII[18]];
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[0]] = ActionBuyTaunt.lIllIlIlll("41nFx5hI3a8U/g2sOANrNpQY4m/dwcG7", "KryqV");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[1]] = ActionBuyTaunt.lIllIllIII("OCYlHzgxJz1IOzEgIBI8fg==", "PUNfO");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[2]] = ActionBuyTaunt.lIllIllIIl("CxF3tViE+jeTlBmbD282d2Tm2CjYYJjG8AO1izMbCyc=", "mgmLV");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[3]] = ActionBuyTaunt.lIllIllIIl("pQcyX4d9ix+yPTYpaOYFQRl18g3szcdp", "lSrLd");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[4]] = ActionBuyTaunt.lIllIllIII("BBcBKzIOFwF2JwgHHCx9CB4APTINCy0oJhsRGjkgDBY=", "irrXS");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[5]] = ActionBuyTaunt.lIllIlIlll("IbOXaENQjqCcE5Ju7nuaRQbN7D3TiOPk", "YXaZL");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[6]] = ActionBuyTaunt.lIllIlIlll("QF5bCB+dPDM=", "HBrMP");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[7]] = ActionBuyTaunt.lIllIllIIl("n7ak0D94J0FAfIsrvxfz8ESXnlFMKn6H", "eQDOT");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[8]] = ActionBuyTaunt.lIllIlIlll("xE4EB9jQNvo=", "Tfjae");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[9]] = ActionBuyTaunt.lIllIlIlll("oLqXJmiGCqcti6KjBvoI7A==", "xHDFU");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[10]] = ActionBuyTaunt.lIllIlIlll("p67cZDceqI4=", "rpoTR");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[11]] = ActionBuyTaunt.lIllIllIIl("S+kY8Sog4QGRDT8M6QcDJvSfPa+H93k2", "vKrLi");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[12]] = ActionBuyTaunt.lIllIllIII("IgsoACIrCjBXISsNLQ0mZA==", "JxCyU");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[13]] = ActionBuyTaunt.lIllIllIIl("WrpQ7Z4y60EMRLglWZLxaJxLE+4Ru47s", "CeTCm");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[14]] = ActionBuyTaunt.lIllIllIII("BDAmCBcVMDsBGAJ7JhEEFT03FxMS", "vUVdv");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[15]] = ActionBuyTaunt.lIllIllIIl("+ofZyno/DV5ujPOykpiM/i2zNTE089Bx", "htrRe");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[16]] = ActionBuyTaunt.lIllIllIII("fTQoOSs1N3k=", "ADGPE");
        ActionBuyTaunt.lIIIIlIII[ActionBuyTaunt.lIIIIllII[17]] = ActionBuyTaunt.lIllIllIII("Gx8AOS8KHx0wIB1UEiA3", "izpUN");
    }

    private static String lIllIlIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public ActionBuyTaunt(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean lIlllllIlI(int n, int n2) {
        return n < n2;
    }

    private static String lIllIllIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<Taunt> iterator = this.plugin.getTauntManager().getTaunts().values().iterator();
        while (ActionBuyTaunt.lIllllIIII(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Taunt taunt = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIIIIlIII[lIIIIllII[9]]).append(taunt.getName().toLowerCase()).append(lIIIIlIII[lIIIIllII[10]]));
            if (ActionBuyTaunt.lIllllIIII(taunt.isPermission() ? 1 : 0) && ActionBuyTaunt.lIllllIIIl(player.hasPermission(lIIIIlIII[lIIIIllII[11]]) ? 1 : 0) && ActionBuyTaunt.lIllllIIIl(player.hasPermission(String.valueOf(new StringBuilder().append(lIIIIlIII[lIIIIllII[12]]).append(taunt.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIIIlIII[lIIIIllII[13]]);
                "".length();
                if (-"   ".length() > 0) {
                    return null;
                }
            } else if (ActionBuyTaunt.lIllllIIII(hData.getList(DataType.PURCHASED_TAUNTS).contains(taunt.getName()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIIIlIII[lIIIIllII[14]]);
                "".length();
                if ("   ".length() < "   ".length()) {
                    return null;
                }
            } else if (ActionBuyTaunt.lIllllIlII(ActionBuyTaunt.lIllllIlIl(hData.getEconomy().getCoins(), taunt.getPrice()))) {
                string3 = menuInterface.getConfig().getString(lIIIIlIII[lIIIIllII[15]]).replace(lIIIIlIII[lIIIIllII[16]], String.valueOf((double)taunt.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if (" ".length() > " ".length()) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(lIIIIlIII[lIIIIllII[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if (null == null) continue;
            return null;
        }
        return string;
    }

    private static boolean lIllllIIII(int n) {
        return n != 0;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Taunt taunt = this.plugin.getTauntManager().getTaunt(string);
        if (ActionBuyTaunt.lIllllIIII(taunt.isPermission() ? 1 : 0) && ActionBuyTaunt.lIllllIIIl(player.hasPermission(lIIIIlIII[lIIIIllII[0]]) ? 1 : 0) && ActionBuyTaunt.lIllllIIIl(player.hasPermission(String.valueOf(new StringBuilder().append(lIIIIlIII[lIIIIllII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIII[lIIIIllII[2]])));
            return lIIIIllII[0];
        }
        if (ActionBuyTaunt.lIllllIIII(taunt.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIII[lIIIIllII[3]])));
            return lIIIIllII[0];
        }
        if (ActionBuyTaunt.lIllllIIII(hData.getList(DataType.PURCHASED_TAUNTS).contains(taunt.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIII[lIIIIllII[4]])));
            return lIIIIllII[0];
        }
        if (ActionBuyTaunt.lIllllIlII(ActionBuyTaunt.lIlllIllll(hData.getEconomy().getCoins(), taunt.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIII[lIIIIllII[5]]).replace(lIIIIlIII[lIIIIllII[6]], String.valueOf(taunt.getPrice()))));
            return lIIIIllII[0];
        }
        hData.getEconomy().removeCoins(taunt.getPrice());
        hData.getList(DataType.PURCHASED_TAUNTS).add(taunt.getName());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIII[lIIIIllII[7]]).replace(lIIIIlIII[lIIIIllII[8]], taunt.getName())));
        return lIIIIllII[1];
    }

    private static int lIlllIllll(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static String lIllIllIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIllII[0];
        while (ActionBuyTaunt.lIlllllIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lIlllIllIl() {
        lIIIIllII = new int[19];
        ActionBuyTaunt.lIIIIllII[0] = (0x7E ^ 0x5F) & ~(0x82 ^ 0xA3);
        ActionBuyTaunt.lIIIIllII[1] = " ".length();
        ActionBuyTaunt.lIIIIllII[2] = "  ".length();
        ActionBuyTaunt.lIIIIllII[3] = "   ".length();
        ActionBuyTaunt.lIIIIllII[4] = 187 + 10 - 17 + 16 ^ 9 + 5 - -155 + 23;
        ActionBuyTaunt.lIIIIllII[5] = 0xFB ^ 0xBE ^ (0x61 ^ 0x21);
        ActionBuyTaunt.lIIIIllII[6] = 0x88 ^ 0x8E;
        ActionBuyTaunt.lIIIIllII[7] = 0x1B ^ 0x30 ^ (0x7C ^ 0x50);
        ActionBuyTaunt.lIIIIllII[8] = 0x52 ^ 0x28 ^ (0x66 ^ 0x14);
        ActionBuyTaunt.lIIIIllII[9] = 0x6B ^ 0x61 ^ "   ".length();
        ActionBuyTaunt.lIIIIllII[10] = 0x87 ^ 0x8D;
        ActionBuyTaunt.lIIIIllII[11] = 0x6B ^ 0x60;
        ActionBuyTaunt.lIIIIllII[12] = 0x40 ^ 0x4C;
        ActionBuyTaunt.lIIIIllII[13] = 0x2B ^ 0x26;
        ActionBuyTaunt.lIIIIllII[14] = 0xA8 ^ 0x98 ^ (0x8F ^ 0xB1);
        ActionBuyTaunt.lIIIIllII[15] = 0x60 ^ 0x2F ^ (0xE1 ^ 0xA1);
        ActionBuyTaunt.lIIIIllII[16] = 106 + 86 - 141 + 93 ^ 49 + 127 - 49 + 1;
        ActionBuyTaunt.lIIIIllII[17] = 93 + 17 - 16 + 45 ^ 118 + 143 - 109 + 2;
        ActionBuyTaunt.lIIIIllII[18] = 0x34 ^ 0x26;
    }

    private static int lIllllIlIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    static {
        ActionBuyTaunt.lIlllIllIl();
        ActionBuyTaunt.lIlllIlIII();
    }

    private static boolean lIllllIIIl(int n) {
        return n == 0;
    }

    private static boolean lIllllIlII(int n) {
        return n < 0;
    }
}

