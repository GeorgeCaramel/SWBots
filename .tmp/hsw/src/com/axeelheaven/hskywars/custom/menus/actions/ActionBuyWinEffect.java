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
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyWinEffect
implements MenuActionInterface {
    private static final /* synthetic */ String[] lIlIIlIII;
    private static final /* synthetic */ int[] lIlIlllII;
    private final /* synthetic */ HSkyWars plugin;

    private static String lllIlIllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlllII[0];
        while (ActionBuyWinEffect.lIIIIIlIIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() >= -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static int lIIIIIIIlIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static String lllIlIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ActionBuyWinEffect.lIIIIIIIlII();
        ActionBuyWinEffect.llllIlIlII();
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        WinEffect winEffect = this.plugin.getWinEffectManager().getWinEffect(string);
        if (ActionBuyWinEffect.lIIIIIIIllI(winEffect.isPermission() ? 1 : 0) && ActionBuyWinEffect.lIIIIIIIlll(player.hasPermission(lIlIIlIII[lIlIlllII[0]]) ? 1 : 0) && ActionBuyWinEffect.lIIIIIIIlll(player.hasPermission(String.valueOf(new StringBuilder().append(lIlIIlIII[lIlIlllII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIlIII[lIlIlllII[2]])));
            return lIlIlllII[0];
        }
        if (ActionBuyWinEffect.lIIIIIIIllI(winEffect.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIlIII[lIlIlllII[3]])));
            return lIlIlllII[0];
        }
        if (ActionBuyWinEffect.lIIIIIIIllI(hData.getList(DataType.PURCHASED_WINEFFECTS).contains(winEffect.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIlIII[lIlIlllII[4]])));
            return lIlIlllII[0];
        }
        if (ActionBuyWinEffect.lIIIIIIlIII(ActionBuyWinEffect.lIIIIIIIlIl(hData.getEconomy().getCoins(), winEffect.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIlIII[lIlIlllII[5]]).replace(lIlIIlIII[lIlIlllII[6]], String.valueOf(winEffect.getPrice()))));
            return lIlIlllII[0];
        }
        hData.getEconomy().removeCoins(winEffect.getPrice());
        hData.getList(DataType.PURCHASED_WINEFFECTS).add(winEffect.getName());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIlIII[lIlIlllII[7]]).replace(lIlIIlIII[lIlIlllII[8]], winEffect.getName())));
        return lIlIlllII[1];
    }

    private static int lIIIIIIlIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lIIIIIIIlll(int n) {
        return n == 0;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<WinEffect> iterator = this.plugin.getWinEffectManager().getWinEffects().values().iterator();
        while (ActionBuyWinEffect.lIIIIIIIllI(iterator.hasNext() ? 1 : 0)) {
            String string3;
            WinEffect winEffect = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIlIIlIII[lIlIlllII[9]]).append(winEffect.getName().toLowerCase()).append(lIlIIlIII[lIlIlllII[10]]));
            if (ActionBuyWinEffect.lIIIIIIIllI(winEffect.isPermission() ? 1 : 0) && ActionBuyWinEffect.lIIIIIIIlll(player.hasPermission(lIlIIlIII[lIlIlllII[11]]) ? 1 : 0) && ActionBuyWinEffect.lIIIIIIIlll(player.hasPermission(String.valueOf(new StringBuilder().append(lIlIIlIII[lIlIlllII[12]]).append(winEffect.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIlIIlIII[lIlIlllII[13]]);
                "".length();
                if ((56 + 19 - 70 + 185 ^ 164 + 89 - 173 + 106) <= -" ".length()) {
                    return null;
                }
            } else if (ActionBuyWinEffect.lIIIIIIIllI(hData.getList(DataType.PURCHASED_WINEFFECTS).contains(winEffect.getName()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIlIIlIII[lIlIlllII[14]]);
                "".length();
                if ("   ".length() <= ((0xF5 ^ 0xB1 ^ (0x20 ^ 0x42)) & (9 + 21 - -23 + 137 ^ 23 + 134 - 70 + 65 ^ -" ".length()))) {
                    return null;
                }
            } else if (ActionBuyWinEffect.lIIIIIIlIII(ActionBuyWinEffect.lIIIIIIlIlI(hData.getEconomy().getCoins(), winEffect.getPrice()))) {
                string3 = menuInterface.getConfig().getString(lIlIIlIII[lIlIlllII[15]]).replace(lIlIIlIII[lIlIlllII[16]], String.valueOf((double)winEffect.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if ("   ".length() != "   ".length()) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(lIlIIlIII[lIlIlllII[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ("   ".length() == "   ".length()) continue;
            return null;
        }
        return string;
    }

    private static String lllIllIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIIIlIIlI(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIIIIIlIII(int n) {
        return n < 0;
    }

    private static boolean lIIIIIIIllI(int n) {
        return n != 0;
    }

    public ActionBuyWinEffect(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIIIIIIIlII() {
        lIlIlllII = new int[19];
        ActionBuyWinEffect.lIlIlllII[0] = (0x2C ^ 0x1F) & ~(0xAC ^ 0x9F);
        ActionBuyWinEffect.lIlIlllII[1] = " ".length();
        ActionBuyWinEffect.lIlIlllII[2] = "  ".length();
        ActionBuyWinEffect.lIlIlllII[3] = "   ".length();
        ActionBuyWinEffect.lIlIlllII[4] = 0x21 ^ 0x25;
        ActionBuyWinEffect.lIlIlllII[5] = 0x7F ^ 0x43 ^ (0xFD ^ 0xC4);
        ActionBuyWinEffect.lIlIlllII[6] = 0x7F ^ 0x79;
        ActionBuyWinEffect.lIlIlllII[7] = 0xEC ^ 0xB6 ^ (0x24 ^ 0x79);
        ActionBuyWinEffect.lIlIlllII[8] = 0x92 ^ 0x9A;
        ActionBuyWinEffect.lIlIlllII[9] = 0xCE ^ 0xA2 ^ (0x3A ^ 0x5F);
        ActionBuyWinEffect.lIlIlllII[10] = 0x95 ^ 0x9F;
        ActionBuyWinEffect.lIlIlllII[11] = 0xA8 ^ 0xA3;
        ActionBuyWinEffect.lIlIlllII[12] = 0x2F ^ 0x68 ^ (0x38 ^ 0x73);
        ActionBuyWinEffect.lIlIlllII[13] = 0x81 ^ 0x8C;
        ActionBuyWinEffect.lIlIlllII[14] = 0x3B ^ 0x35;
        ActionBuyWinEffect.lIlIlllII[15] = 0x9F ^ 0x90;
        ActionBuyWinEffect.lIlIlllII[16] = 0x9E ^ 0x8E;
        ActionBuyWinEffect.lIlIlllII[17] = 0x4E ^ 0x61 ^ (0x36 ^ 8);
        ActionBuyWinEffect.lIlIlllII[18] = 0x1D ^ 0xF;
    }

    private static void llllIlIlII() {
        lIlIIlIII = new String[lIlIlllII[18]];
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[0]] = ActionBuyWinEffect.lllIlIllII("avzvcVRAdyK/GZewyEvXCyaE4yuDEHH7", "aZfjd");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[1]] = ActionBuyWinEffect.lllIlIllII("qQwN1LCtyHMdt1PeoNRmI09VSmQKp3Yy", "nyXrI");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[2]] = ActionBuyWinEffect.lllIlIllll("HAg+JREWCD54ABQfID8DAgQiOANfGiQ4FRcLKDUELg84Lw==", "qmMVp");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[3]] = ActionBuyWinEffect.lllIlIllll("Bz0gOScNPSBkMQM2NiwgDzsnZC8ZBzU4Iw8=", "jXSJF");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[4]] = ActionBuyWinEffect.lllIlIllII("QzZXzK9EzZZAWsLol77EoI+skj8ibqA9kLDOCtm4UWMC5vB+Zjzo6A==", "PITeQ");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[5]] = ActionBuyWinEffect.lllIllIIlI("1m+dz8QMQEfSmCoF2uZ8JZOI7JCr4pfEAnA2L9dielg=", "eDXqw");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[6]] = ActionBuyWinEffect.lllIllIIlI("p9VLSprniLE=", "nRgfX");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[7]] = ActionBuyWinEffect.lllIlIllII("DauGgAnJpct+Qkm++ah0qjxcA4I3Gcru", "FMyrl");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[8]] = ActionBuyWinEffect.lllIlIllII("Pam7eYP0Yb++DvP+Cr7RZA==", "RJmBE");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[9]] = ActionBuyWinEffect.lllIlIllll("WQoEEjISAR8OCwMNEh8y", "ehqkm");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[10]] = ActionBuyWinEffect.lllIlIllll("OQMbIwYDTg==", "fpoBr");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[11]] = ActionBuyWinEffect.lllIllIIlI("suw3HdhYHmI+DS0Q62OiFqjkVNJ7UZQH", "fiRIz");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[12]] = ActionBuyWinEffect.lllIllIIlI("B5QrNPMiNHvh/VMbdFmGGv1PaDccKQVr", "ImUCt");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[13]] = ActionBuyWinEffect.lllIlIllll("PiMzOzgvIy4yNzhoMzIrIS8wJDAjKA==", "LFCWY");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[14]] = ActionBuyWinEffect.lllIlIllll("OiwFLQorLBgkBTxnBTQZKyEUMg4s", "HIuAk");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[15]] = ActionBuyWinEffect.lllIllIIlI("f92ziyMT9PDzAGGSnllfadGMGgQd2se4", "LzFdA");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[16]] = ActionBuyWinEffect.lllIllIIlI("l7h4wLIc/e0vdszuSmfIXg==", "gKvOu");
        ActionBuyWinEffect.lIlIIlIII[ActionBuyWinEffect.lIlIlllII[17]] = ActionBuyWinEffect.lllIllIIlI("6nd8JpGTBvwhmxxjnwoFFA==", "Fmpsx");
    }
}

