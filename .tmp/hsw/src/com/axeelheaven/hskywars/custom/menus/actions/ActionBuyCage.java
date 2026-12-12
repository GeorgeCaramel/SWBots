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
import com.axeelheaven.hskywars.options.cages.HCage;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyCage
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llIlIIl;
    private static final /* synthetic */ int[] llIlllI;

    private static String lIIlIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIlllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlIIIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIlllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIlllI[0];
        while (ActionBuyCage.lIIlllIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-"  ".length() <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lIIllIIIl() {
        llIlllI = new int[19];
        ActionBuyCage.llIlllI[0] = (0x14 ^ 0x5F) & ~(4 ^ 0x4F);
        ActionBuyCage.llIlllI[1] = " ".length();
        ActionBuyCage.llIlllI[2] = "  ".length();
        ActionBuyCage.llIlllI[3] = "   ".length();
        ActionBuyCage.llIlllI[4] = 0xBE ^ 0xBA;
        ActionBuyCage.llIlllI[5] = 0x33 ^ 0x36;
        ActionBuyCage.llIlllI[6] = 0x9F ^ 0x99;
        ActionBuyCage.llIlllI[7] = 95 + 146 - 158 + 94 ^ 90 + 140 - 121 + 73;
        ActionBuyCage.llIlllI[8] = 0x73 ^ 0x5E ^ (0x64 ^ 0x41);
        ActionBuyCage.llIlllI[9] = 0x4C ^ 0x45;
        ActionBuyCage.llIlllI[10] = 0x7F ^ 0x75;
        ActionBuyCage.llIlllI[11] = 0x3B ^ 0x30;
        ActionBuyCage.llIlllI[12] = 0x11 ^ 0x1D;
        ActionBuyCage.llIlllI[13] = 2 ^ 0xF;
        ActionBuyCage.llIlllI[14] = 0x9C ^ 0x92;
        ActionBuyCage.llIlllI[15] = 0x89 ^ 0x86;
        ActionBuyCage.llIlllI[16] = 59 + 112 - 58 + 29 ^ 113 + 43 - 91 + 93;
        ActionBuyCage.llIlllI[17] = 0x76 ^ 0x67;
        ActionBuyCage.llIlllI[18] = 0x4C ^ 0x5E;
    }

    private static int lIIllIIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lIIllIlII(int n) {
        return n == 0;
    }

    private static boolean lIIllIIll(int n) {
        return n != 0;
    }

    static {
        ActionBuyCage.lIIllIIIl();
        ActionBuyCage.lIIlIlIIl();
    }

    private static void lIIlIlIIl() {
        llIlIIl = new String[llIlllI[18]];
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[0]] = ActionBuyCage.lIIlIIIlI("LyIdHj0mIwVJKSY2ExRkbQ==", "GQvgJ");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[1]] = ActionBuyCage.lIIlIIIll("GAz2SlVgtIXtnE2ZvwWIVQ==", "COOcl");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[2]] = ActionBuyCage.lIIlIIIlI("KzEwODIhMTBlIyMmLiIgNT0sJSBoNyIsNhk2NjI=", "FTCKS");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[3]] = ActionBuyCage.lIIlIIlII("nByGSpvpOOkBSrvhrJIidrVQ5HN8OZ/l", "imJNr");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[4]] = ActionBuyCage.lIIlIIIll("vAsCJhURX3s2+u2VNIMVk4hxuTwJbJdK1W/15AEh2zw=", "TaFHC");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[5]] = ActionBuyCage.lIIlIIIlI("Oxc0KwgxFzR2CjcVInYZJBskPQ==", "VrGXi");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[6]] = ActionBuyCage.lIIlIIIll("qka8F27b+8k=", "uceMz");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[7]] = ActionBuyCage.lIIlIIIll("ZXxsb5kcTvye+2KcGOSQRF6haZ6vM8zh", "apmIi");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[8]] = ActionBuyCage.lIIlIIlII("gliQ/fh5XB8=", "MuAqM");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[9]] = ActionBuyCage.lIIlIIIlI("USo3MjIyOj46JzI=", "mIVUW");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[10]] = ActionBuyCage.lIIlIIlII("/Yl/7JtoICA=", "BPqIn");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[11]] = ActionBuyCage.lIIlIIlII("Fe54RjXT+xJ5EVzScZW2VPRvrEzik7sn", "uHVZD");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[12]] = ActionBuyCage.lIIlIIIlI("GiUCFRYTJBpCAhMxDB9P", "rVila");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[13]] = ActionBuyCage.lIIlIIlII("MMp01dAnCdlEJQOHs3OJMPyu5e02dZaO", "RDojV");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[14]] = ActionBuyCage.lIIlIIlII("PjaIURTcSdtBXmltk7LUMtAfYzeTVPAe", "bJlkn");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[15]] = ActionBuyCage.lIIlIIIll("jW3nrIaHmd4ovquNaJIQHi/K6cdDEP06", "WbILv");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[16]] = ActionBuyCage.lIIlIIIlI("diIjGSo+IXI=", "JRLpD");
        ActionBuyCage.llIlIIl[ActionBuyCage.llIlllI[17]] = ActionBuyCage.lIIlIIIlI("AgcZJAoTBwQtBQRMCz0S", "pbiHk");
    }

    public ActionBuyCage(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<HCage> iterator = this.plugin.getCagesManager().getCages().values().iterator();
        while (ActionBuyCage.lIIllIIll(iterator.hasNext() ? 1 : 0)) {
            String string3;
            HCage hCage = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(llIlIIl[llIlllI[9]]).append(hCage.getName().toLowerCase()).append(llIlIIl[llIlllI[10]]));
            if (ActionBuyCage.lIIllIIll(hCage.isPermission() ? 1 : 0) && ActionBuyCage.lIIllIlII(player.hasPermission(llIlIIl[llIlllI[11]]) ? 1 : 0) && ActionBuyCage.lIIllIlII(player.hasPermission(String.valueOf(new StringBuilder().append(llIlIIl[llIlllI[12]]).append(hCage.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(llIlIIl[llIlllI[13]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else if (ActionBuyCage.lIIllIIll(hData.getList(DataType.PURCHASED_CAGES).contains(hCage.getName()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(llIlIIl[llIlllI[14]]);
                "".length();
                if (((0x59 ^ 0x44) & ~(0x7D ^ 0x60)) != 0) {
                    return null;
                }
            } else if (ActionBuyCage.lIIllIlIl(ActionBuyCage.lIIlllIII(hData.getEconomy().getCoins(), hCage.getPrice()))) {
                string3 = menuInterface.getConfig().getString(llIlIIl[llIlllI[15]]).replace(llIlIIl[llIlllI[16]], String.valueOf((double)hCage.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if (-(52 + 128 - 101 + 113 ^ 2 + 166 - -23 + 6) >= 0) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(llIlIIl[llIlllI[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if (null == null) continue;
            return null;
        }
        return string;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        HCage hCage = this.plugin.getCagesManager().getCage(string);
        if (ActionBuyCage.lIIllIIll(hCage.isPermission() ? 1 : 0) && ActionBuyCage.lIIllIlII(player.hasPermission(llIlIIl[llIlllI[0]]) ? 1 : 0) && ActionBuyCage.lIIllIlII(player.hasPermission(String.valueOf(new StringBuilder().append(llIlIIl[llIlllI[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIl[llIlllI[2]])));
            return llIlllI[0];
        }
        if (ActionBuyCage.lIIllIIll(hCage.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIl[llIlllI[3]])));
            return llIlllI[0];
        }
        if (ActionBuyCage.lIIllIIll(hData.getList(DataType.PURCHASED_CAGES).contains(hCage.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIl[llIlllI[4]])));
            return llIlllI[0];
        }
        if (ActionBuyCage.lIIllIlIl(ActionBuyCage.lIIllIIlI(hData.getEconomy().getCoins(), hCage.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIl[llIlllI[5]]).replace(llIlIIl[llIlllI[6]], String.valueOf(hCage.getPrice()))));
            return llIlllI[0];
        }
        hData.getEconomy().removeCoins(hCage.getPrice());
        hData.getList(DataType.PURCHASED_CAGES).add(hCage.getName());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIl[llIlllI[7]]).replace(llIlIIl[llIlllI[8]], hCage.getName())));
        return llIlllI[1];
    }

    private static boolean lIIllIlIl(int n) {
        return n < 0;
    }

    private static boolean lIIlllIll(int n, int n2) {
        return n < n2;
    }

    private static int lIIlllIII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }
}

