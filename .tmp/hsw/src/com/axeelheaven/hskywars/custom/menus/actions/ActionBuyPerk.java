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
import com.axeelheaven.hskywars.options.perks.Perk;
import com.axeelheaven.hskywars.options.perks.PerkLevel;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyPerk
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIlIIlIll;
    private static final /* synthetic */ String[] lIIlIIIIlI;

    public ActionBuyPerk(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean llIlllIIIll(int n) {
        return n != 0;
    }

    private static boolean llIlllIllII(int n, int n2) {
        return n < n2;
    }

    private static String llIllIIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIllIIlIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIlIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIlllIlIll(int n, int n2) {
        return n >= n2;
    }

    static {
        ActionBuyPerk.llIlllIIIII();
        ActionBuyPerk.llIllIlIIlI();
    }

    private static int llIlllIlIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        int n;
        int n2;
        HData hData = this.plugin.getGameManager().getData(player);
        Perk perk = this.plugin.getPerkManager().getPerk(string);
        if (ActionBuyPerk.llIlllIIIll(perk.isPermission() ? 1 : 0) && ActionBuyPerk.llIlllIIlII(player.hasPermission(lIIlIIIIlI[lIIlIIlIll[0]]) ? 1 : 0) && ActionBuyPerk.llIlllIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIIlIIIIlI[lIIlIIlIll[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIIIIlI[lIIlIIlIll[2]])));
            return lIIlIIlIll[0];
        }
        if (ActionBuyPerk.llIlllIIIll(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0)) {
            n2 = Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(perk.getPerkType().name())) + lIIlIIlIll[1];
            "".length();
            if ("  ".length() < 0) {
                return ((0x61 ^ 0x1A ^ (0xEE ^ 0xB5)) & (0xC ^ 0x6C ^ (0x4F ^ 0xF) ^ -" ".length())) != 0;
            }
        } else {
            n2 = lIIlIIlIll[1];
        }
        if (ActionBuyPerk.llIlllIIlll(n = n2, perk.getMaxLevel())) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIIIIlI[lIIlIIlIll[3]])));
            return lIIlIIlIll[0];
        }
        PerkLevel perkLevel = perk.getLevel(n);
        if (ActionBuyPerk.llIlllIIIll(perkLevel.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIIIIlI[lIIlIIlIll[4]])));
            return lIIlIIlIll[0];
        }
        if (ActionBuyPerk.llIlllIlIIl(ActionBuyPerk.llIlllIIIIl(hData.getEconomy().getCoins(), perkLevel.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIIIIlI[lIIlIIlIll[5]]).replace(lIIlIIIIlI[lIIlIIlIll[6]], String.valueOf(perkLevel.getPrice()))));
            return lIIlIIlIll[0];
        }
        hData.getEconomy().removeCoins(perkLevel.getPrice());
        hData.getHasMap(DataType.PURCHASED_PERKS).put(perk.getPerkType().name(), String.valueOf(perkLevel.getLevel()));
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIIIIlI[lIIlIIlIll[7]]).replace(lIIlIIIIlI[lIIlIIlIll[8]], String.valueOf(perkLevel.getLevel())).replace(lIIlIIIIlI[lIIlIIlIll[9]], perk.getName())));
        return lIIlIIlIll[1];
    }

    private static boolean llIlllIlIIl(int n) {
        return n < 0;
    }

    private static int llIlllIIIIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean llIlllIIlII(int n) {
        return n == 0;
    }

    private static void llIllIlIIlI() {
        lIIlIIIIlI = new String[lIIlIIlIll[21]];
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[0]] = ActionBuyPerk.llIllIIIIII("wer4QQzP34PmS88e5OdswNCj9tfkLr1g", "hhESW");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[1]] = ActionBuyPerk.llIllIIIIll("OTQ6OBMwNSJvFDQ1OjJK", "QGQAd");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[2]] = ActionBuyPerk.llIllIIIIII("4MHJ3Uo+GZVk6G01m4axi3i9x+yq2zizSi2QEHz15RQ=", "gIDtV");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[3]] = ActionBuyPerk.llIllIIIIII("NxyIoYJJWKl1WRRpllKGdyCucH8FbrxH", "ZjLSg");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[4]] = ActionBuyPerk.llIllIIlIII("PvcpJIyx4TTMHzpmaQkCB2CXal2xQ659", "PAcSD");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[5]] = ActionBuyPerk.llIllIIlIII("mGcvLt0Ew1AayBmCTBUFsQO4Kl2GxEQi", "mdnnj");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[6]] = ActionBuyPerk.llIllIIlIII("yDcw31MqMig=", "PPlww");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[7]] = ActionBuyPerk.llIllIIIIII("ag89/DqPXRtRdc9pOnWWaxgKbp5HlKZF", "dikzV");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[8]] = ActionBuyPerk.llIllIIlIII("WtBREssPX9A=", "yfQvM");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[9]] = ActionBuyPerk.llIllIIlIII("nsiozgchGiY=", "iummj");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[10]] = ActionBuyPerk.llIllIIlIII("nbjvreipo60=", "gMzbc");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[11]] = ActionBuyPerk.llIllIIIIll("UyYrMDcKODp8", "oVNBT");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[12]] = ActionBuyPerk.llIllIIIIII("OPpKbfMicVM=", "rVRHx");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[13]] = ActionBuyPerk.llIllIIlIII("pUjjyjkZhConBsNIPcQO/g==", "iSNYY");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[14]] = ActionBuyPerk.llIllIIIIII("SKhhhLa6nMvCbPVYddIvbIHnE5ebYcFJ", "ZaISz");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[15]] = ActionBuyPerk.llIllIIIIII("m9S/IIEnyzQDNXe6IgvzvQ==", "DkGmo");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[16]] = ActionBuyPerk.llIllIIlIII("CjuCZ45zQMdIRGDle4AFj/Udm+27TJ1o", "nebIl");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[17]] = ActionBuyPerk.llIllIIlIII("qUwl/3v6CNsJ9HLRve74zwlL5tHjbP6b", "iOtNr");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[18]] = ActionBuyPerk.llIllIIIIll("OBUXIRYpFQooGT5eCSgSLg==", "JpgMw");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[19]] = ActionBuyPerk.llIllIIIIII("AFHQ+b95SAC9xCxcnu7Grw==", "BCcFD");
        ActionBuyPerk.lIIlIIIIlI[ActionBuyPerk.lIIlIIlIll[20]] = ActionBuyPerk.llIllIIIIII("G2rt9eJNBKin14Ng+ho4gyVsS0KzSlrF", "Bwmla");
    }

    private static String llIllIIIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIIlIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIIlIll[0];
        while (ActionBuyPerk.llIlllIllII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() != (0xF0 ^ 0xBF ^ (0x10 ^ 0x5B))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIlllIIIII() {
        lIIlIIlIll = new int[22];
        ActionBuyPerk.lIIlIIlIll[0] = (0x10 ^ 0x54) & ~(0x70 ^ 0x34);
        ActionBuyPerk.lIIlIIlIll[1] = " ".length();
        ActionBuyPerk.lIIlIIlIll[2] = "  ".length();
        ActionBuyPerk.lIIlIIlIll[3] = "   ".length();
        ActionBuyPerk.lIIlIIlIll[4] = 0xD0 ^ 0xA4 ^ (0x37 ^ 0x47);
        ActionBuyPerk.lIIlIIlIll[5] = 148 + 151 - 250 + 129 ^ 129 + 138 - 86 + 2;
        ActionBuyPerk.lIIlIIlIll[6] = 0x91 ^ 0x97;
        ActionBuyPerk.lIIlIIlIll[7] = 1 ^ 6;
        ActionBuyPerk.lIIlIIlIll[8] = 0xBE ^ 0xB6;
        ActionBuyPerk.lIIlIIlIll[9] = 177 + 14 - 130 + 144 ^ 68 + 190 - 125 + 63;
        ActionBuyPerk.lIIlIIlIll[10] = 0x55 ^ 0x5F;
        ActionBuyPerk.lIIlIIlIll[11] = 54 + 127 - 126 + 84 ^ 43 + 81 - 82 + 86;
        ActionBuyPerk.lIIlIIlIll[12] = 1 + 78 - -42 + 19 ^ 42 + 106 - 35 + 15;
        ActionBuyPerk.lIIlIIlIll[13] = 0x5A ^ 0xC ^ (0xD5 ^ 0x8E);
        ActionBuyPerk.lIIlIIlIll[14] = 0x66 ^ 0 ^ (0 ^ 0x68);
        ActionBuyPerk.lIIlIIlIll[15] = 0x71 ^ 0x7E;
        ActionBuyPerk.lIIlIIlIll[16] = 0x40 ^ 0x50;
        ActionBuyPerk.lIIlIIlIll[17] = 135 + 116 - 158 + 51 ^ 37 + 18 - 29 + 103;
        ActionBuyPerk.lIIlIIlIll[18] = 0x13 ^ 0x61 ^ (0x75 ^ 0x15);
        ActionBuyPerk.lIIlIIlIll[19] = 0x5A ^ 0x49;
        ActionBuyPerk.lIIlIIlIll[20] = 0x62 ^ 8 ^ (0xF5 ^ 0x8B);
        ActionBuyPerk.lIIlIIlIll[21] = 103 + 27 - -15 + 10 ^ 52 + 54 - 9 + 45;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        String string3;
        int n;
        int n2;
        HData hData = this.plugin.getGameManager().getData(player);
        Perk perk = this.plugin.getPerkManager().getPerk(string2);
        if (ActionBuyPerk.llIlllIIIll(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0)) {
            n2 = Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(perk.getPerkType().name())) + lIIlIIlIll[1];
            "".length();
            if ("  ".length() == (" ".length() & ~" ".length())) {
                return null;
            }
        } else {
            n2 = lIIlIIlIll[1];
        }
        if (ActionBuyPerk.llIlllIIlll(n = n2, perk.getMaxLevel())) {
            n = perk.getMaxLevel();
        }
        PerkLevel perkLevel = perk.getLevel(n);
        String string4 = string.replace(lIIlIIIIlI[lIIlIIlIll[10]], String.valueOf(perkLevel)).replace(lIIlIIIIlI[lIIlIIlIll[11]], this.plugin.getUtil().getDecimalFormat().format(perk.getLevel(n).getPercent())).replace(lIIlIIIIlI[lIIlIIlIll[12]], String.valueOf(perkLevel.getSeconds()));
        String string5 = lIIlIIIIlI[lIIlIIlIll[13]];
        if (ActionBuyPerk.llIlllIIIll(perk.isPermission() ? 1 : 0) && ActionBuyPerk.llIlllIIlII(player.hasPermission(lIIlIIIIlI[lIIlIIlIll[14]]) ? 1 : 0) && ActionBuyPerk.llIlllIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIIlIIIIlI[lIIlIIlIll[15]]).append(string2.toLowerCase()))) ? 1 : 0)) {
            string3 = menuInterface.getConfig().getString(lIIlIIIIlI[lIIlIIlIll[16]]);
            "".length();
            if ((0x89 ^ 0x8D) < -" ".length()) {
                return null;
            }
        } else if (ActionBuyPerk.llIlllIIIll(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0) && ActionBuyPerk.llIlllIlIll(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(perk.getPerkType().name())), perk.getMaxLevel())) {
            string3 = menuInterface.getConfig().getString(lIIlIIIIlI[lIIlIIlIll[17]]);
            "".length();
            if (null != null) {
                return null;
            }
        } else if (ActionBuyPerk.llIlllIlIIl(ActionBuyPerk.llIlllIlIlI(hData.getEconomy().getCoins(), perkLevel.getPrice()))) {
            string3 = menuInterface.getConfig().getString(lIIlIIIIlI[lIIlIIlIll[18]]).replace(lIIlIIIIlI[lIIlIIlIll[19]], String.valueOf((double)perkLevel.getPrice() - hData.getEconomy().getCoins()));
            "".length();
            if ("   ".length() <= -" ".length()) {
                return null;
            }
        } else {
            string3 = menuInterface.getConfig().getString(lIIlIIIIlI[lIIlIIlIll[20]]);
        }
        return string4.replace(string5, string3);
    }

    private static boolean llIlllIIlll(int n, int n2) {
        return n > n2;
    }
}

