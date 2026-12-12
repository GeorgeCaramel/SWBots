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
import com.axeelheaven.hskywars.options.trails.Trail;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyTrail
implements MenuActionInterface {
    private static final /* synthetic */ int[] llllIlIlI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llllIIlIl;

    static {
        ActionBuyTrail.lIllllIlIll();
        ActionBuyTrail.lIllllIlIIl();
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Trail trail = this.plugin.getTrailManager().getTrail(string);
        if (ActionBuyTrail.lIllllIllll(trail.isPermission() ? 1 : 0) && ActionBuyTrail.lIlllllIIII(player.hasPermission(llllIIlIl[llllIlIlI[0]]) ? 1 : 0) && ActionBuyTrail.lIlllllIIII(player.hasPermission(String.valueOf(new StringBuilder().append(llllIIlIl[llllIlIlI[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIlIl[llllIlIlI[2]])));
            return llllIlIlI[0];
        }
        if (ActionBuyTrail.lIllllIllll(trail.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIlIl[llllIlIlI[3]])));
            return llllIlIlI[0];
        }
        if (ActionBuyTrail.lIllllIllll(hData.getList(DataType.PURCHASED_TRAILS).contains(trail.getParticle()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIlIl[llllIlIlI[4]])));
            return llllIlIlI[0];
        }
        if (ActionBuyTrail.lIlllllIIIl(ActionBuyTrail.lIllllIllII(hData.getEconomy().getCoins(), trail.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIlIl[llllIlIlI[5]]).replace(llllIIlIl[llllIlIlI[6]], String.valueOf(trail.getPrice()))));
            return llllIlIlI[0];
        }
        hData.getEconomy().removeCoins(trail.getPrice());
        hData.getList(DataType.PURCHASED_TRAILS).add(trail.getParticle());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIlIl[llllIlIlI[7]]).replace(llllIIlIl[llllIlIlI[8]], trail.getName())));
        return llllIlIlI[1];
    }

    private static String lIllllIIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllIlIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllIlIlI[0];
        while (ActionBuyTrail.lIlllllIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIllllIllll(int n) {
        return n != 0;
    }

    private static String lIllllIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllIlIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llllIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIllllIlIll() {
        llllIlIlI = new int[19];
        ActionBuyTrail.llllIlIlI[0] = (0x27 ^ 0x50 ^ (0x72 ^ 0x35)) & (155 + 37 - 137 + 111 ^ 1 + 126 - 43 + 66 ^ -" ".length());
        ActionBuyTrail.llllIlIlI[1] = " ".length();
        ActionBuyTrail.llllIlIlI[2] = "  ".length();
        ActionBuyTrail.llllIlIlI[3] = "   ".length();
        ActionBuyTrail.llllIlIlI[4] = 0x6C ^ 0x1D ^ (0x17 ^ 0x62);
        ActionBuyTrail.llllIlIlI[5] = 106 + 82 - 13 + 13 ^ 123 + 147 - 208 + 123;
        ActionBuyTrail.llllIlIlI[6] = 0x33 ^ 0x58 ^ (0x5A ^ 0x37);
        ActionBuyTrail.llllIlIlI[7] = 0x54 ^ 2 ^ (0xEF ^ 0xBE);
        ActionBuyTrail.llllIlIlI[8] = 0x78 ^ 0x70;
        ActionBuyTrail.llllIlIlI[9] = 145 + 87 - 175 + 111 ^ 92 + 85 - 81 + 65;
        ActionBuyTrail.llllIlIlI[10] = 35 + 86 - 112 + 133 ^ 99 + 3 - 74 + 104;
        ActionBuyTrail.llllIlIlI[11] = 0x68 ^ 0x63;
        ActionBuyTrail.llllIlIlI[12] = 0xE4 ^ 0xC0 ^ (0xA3 ^ 0x8B);
        ActionBuyTrail.llllIlIlI[13] = 0x7D ^ 0x2C ^ (0xA ^ 0x56);
        ActionBuyTrail.llllIlIlI[14] = 142 + 160 - 214 + 93 ^ 50 + 79 - -43 + 15;
        ActionBuyTrail.llllIlIlI[15] = 0x55 ^ 0x5A;
        ActionBuyTrail.llllIlIlI[16] = 0x8F ^ 0x9F;
        ActionBuyTrail.llllIlIlI[17] = 0x73 ^ 0x11 ^ (0x47 ^ 0x34);
        ActionBuyTrail.llllIlIlI[18] = 0x7C ^ 0x2F ^ (0x1C ^ 0x5D);
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<Trail> iterator = this.plugin.getTrailManager().getTrails().values().iterator();
        while (ActionBuyTrail.lIllllIllll(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Trail trail = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(llllIIlIl[llllIlIlI[9]]).append(trail.getParticle().toLowerCase()).append(llllIIlIl[llllIlIlI[10]]));
            if (ActionBuyTrail.lIllllIllll(trail.isPermission() ? 1 : 0) && ActionBuyTrail.lIlllllIIII(player.hasPermission(llllIIlIl[llllIlIlI[11]]) ? 1 : 0) && ActionBuyTrail.lIlllllIIII(player.hasPermission(String.valueOf(new StringBuilder().append(llllIIlIl[llllIlIlI[12]]).append(trail.getParticle().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(llllIIlIl[llllIlIlI[13]]);
                "".length();
                if (-" ".length() >= "   ".length()) {
                    return null;
                }
            } else if (ActionBuyTrail.lIllllIllll(hData.getList(DataType.PURCHASED_TRAILS).contains(trail.getParticle()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(llllIIlIl[llllIlIlI[14]]);
                "".length();
                if (-"   ".length() >= 0) {
                    return null;
                }
            } else if (ActionBuyTrail.lIlllllIIIl(ActionBuyTrail.lIlllllIIlI(hData.getEconomy().getCoins(), trail.getPrice()))) {
                string3 = menuInterface.getConfig().getString(llllIIlIl[llllIlIlI[15]]).replace(llllIIlIl[llllIlIlI[16]], String.valueOf((double)trail.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if (((0xD1 ^ 0xA5 ^ (0xB0 ^ 0x93)) & (48 + 175 - 23 + 48 ^ 111 + 111 - 51 + 4 ^ -" ".length())) > " ".length()) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(llllIIlIl[llllIlIlI[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ("  ".length() < "   ".length()) continue;
            return null;
        }
        return string;
    }

    public ActionBuyTrail(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static int lIllllIllII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static String lIllllIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static int lIlllllIIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static void lIllllIlIIl() {
        llllIIlIl = new String[llllIlIlI[18]];
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[0]] = ActionBuyTrail.lIllllIIIIl("w9TOiFLeYZ5uIqzstnJ9yo4EbVn5Yqw2", "pPuAw");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[1]] = ActionBuyTrail.lIllllIIIlI("0tTZGrSAIEWdltdl78AYJiKjOOaif2Ym", "nfwhZ");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[2]] = ActionBuyTrail.lIllllIIIlI("PLvDHCF4Xv708vXrh7KY6Nz6nJ6Orz8BkP52v5XJ04g=", "hHADL");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[3]] = ActionBuyTrail.lIllllIIIlI("ZWoDW/ogY/F6RSLTyD15nV2auKuWwxwj", "xpMwr");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[4]] = ActionBuyTrail.lIllllIIIll("KxUxBAYhFTFZEzQRKxtJJxwwEgYiCR0HEjQTKhYUIxQ=", "FpBwg");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[5]] = ActionBuyTrail.lIllllIIIIl("rRxLIslT2JxUSwA5maHtAQ+Q6cVlj6yb", "Lqrph");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[6]] = ActionBuyTrail.lIllllIIIIl("TjaQM7plV2Q=", "VKGih");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[7]] = ActionBuyTrail.lIllllIIIIl("EA/iqq/FeeVNf1dedpYy6g8xf826IetZ", "Qdmhf");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[8]] = ActionBuyTrail.lIllllIIIIl("yKuJxXS4FZ8=", "tSWBz");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[9]] = ActionBuyTrail.lIllllIIIIl("HchBCFO9HVa6YSAOIfxQaA==", "qdvEu");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[10]] = ActionBuyTrail.lIllllIIIlI("0ZVtg61cB74=", "TMvfN");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[11]] = ActionBuyTrail.lIllllIIIll("IAUNGxIpBBVMEToXDw4WZlw=", "Hvfbe");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[12]] = ActionBuyTrail.lIllllIIIIl("Wqyag4iWGIKAB3d2g/2HZEaQKPh82WoL", "rBkDw");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[13]] = ActionBuyTrail.lIllllIIIlI("svm7ry7xhJhZoL65dzswb1atElvy8mwU", "aBOkp");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[14]] = ActionBuyTrail.lIllllIIIIl("waT1SxfZ4FT82l1AtCro+wK6WK3CZO79", "UAwZz");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[15]] = ActionBuyTrail.lIllllIIIIl("FtiFvizwxXze9k2HJS8kgmKrxQ31vVcO", "zoFnp");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[16]] = ActionBuyTrail.lIllllIIIlI("uGuZ8FEx1RnzCGB5LO2OLw==", "vvzay");
        ActionBuyTrail.llllIIlIl[ActionBuyTrail.llllIlIlI[17]] = ActionBuyTrail.lIllllIIIll("CA8BPg8ZDxw3AA5EEycX", "zjqRn");
    }

    private static boolean lIlllllIlII(int n, int n2) {
        return n < n2;
    }

    private static boolean lIlllllIIII(int n) {
        return n == 0;
    }

    private static boolean lIlllllIIIl(int n) {
        return n < 0;
    }
}

