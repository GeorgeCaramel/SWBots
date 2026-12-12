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

public class ActionSelectPerk
implements MenuActionInterface {
    private static final /* synthetic */ int[] llllII;
    private static final /* synthetic */ String[] llIlll;
    private final /* synthetic */ HSkyWars plugin;

    private static String lIIIIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIlIlll(Object object) {
        return object != null;
    }

    private static boolean lIIllIII(int n, int n2) {
        return n > n2;
    }

    private static boolean lIIlIlIl(int n) {
        return n != 0;
    }

    private static void lIIlIlII() {
        llllII = new int[18];
        ActionSelectPerk.llllII[0] = (65 + 54 - -6 + 21 ^ 30 + 135 - 81 + 69) & (0x84 ^ 0xB4 ^ (0x6F ^ 0x54) ^ -" ".length());
        ActionSelectPerk.llllII[1] = " ".length();
        ActionSelectPerk.llllII[2] = "  ".length();
        ActionSelectPerk.llllII[3] = "   ".length();
        ActionSelectPerk.llllII[4] = 118 + 3 - 91 + 111 ^ 68 + 102 - 65 + 32;
        ActionSelectPerk.llllII[5] = 0x80 ^ 0x85;
        ActionSelectPerk.llllII[6] = 0x11 ^ 0x17;
        ActionSelectPerk.llllII[7] = 0x44 ^ 0x70 ^ (0x74 ^ 0x47);
        ActionSelectPerk.llllII[8] = 142 + 122 - 172 + 68 ^ 4 + 99 - 10 + 75;
        ActionSelectPerk.llllII[9] = 51 + 76 - 64 + 68 ^ 90 + 37 - -6 + 5;
        ActionSelectPerk.llllII[10] = 0x82 ^ 0x88;
        ActionSelectPerk.llllII[11] = 0xE ^ 5;
        ActionSelectPerk.llllII[12] = 0x71 ^ 0x64 ^ (0x96 ^ 0x8F);
        ActionSelectPerk.llllII[13] = 0xB0 ^ 0x83 ^ (0x32 ^ 0xC);
        ActionSelectPerk.llllII[14] = 0x9B ^ 0xB7 ^ (0xE3 ^ 0xC1);
        ActionSelectPerk.llllII[15] = 0x32 ^ 0x3D;
        ActionSelectPerk.llllII[16] = 0xB4 ^ 0xA4;
        ActionSelectPerk.llllII[17] = 0x72 ^ 0x63;
    }

    private static void lIIlIIII() {
        llIlll = new String[llllII[17]];
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[0]] = ActionSelectPerk.lIIIIlIl("LTwRPRkkPQlqHiA9ETdAbw==", "EOzDn");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[1]] = ActionSelectPerk.lIIIIllI("skUHR1PSBGLGFxQHtfhSmw==", "YzMXJ");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[2]] = ActionSelectPerk.lIIIIllI("EJdwqoMk84i0PDOULrTvzmELyNdLikrQC/cmq62kYOs=", "OkaMk");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[3]] = ActionSelectPerk.lIIIIlIl("PQ4ACys3DgBWOjUZGFYkPzQDDTgzAxILLzQ=", "PksxJ");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[4]] = ActionSelectPerk.lIIIIllI("n5wz4rosJKpq7hHMlxUX3xsjls+Wxh2cMC66+7muH98=", "SHZbF");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[5]] = ActionSelectPerk.lIIIlIlI("XVLnl6dD2OrJtiL2VYSuRqFEDlhGMnmk", "wouvZ");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[6]] = ActionSelectPerk.lIIIIlIl("VTssHh5X", "iKIlu");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[7]] = ActionSelectPerk.lIIIIllI("8XOwF6tsapo=", "mPRgE");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[8]] = ActionSelectPerk.lIIIlIlI("iRck2zL8CzU=", "CJZge");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[9]] = ActionSelectPerk.lIIIIllI("/VESfxsGYRHLThb66V23rg==", "YoQwg");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[10]] = ActionSelectPerk.lIIIlIlI("ZV3cfF5q/LOximGtfTMcXg==", "yXenl");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[11]] = ActionSelectPerk.lIIIIlIl("DzYDCAQGNxtfAwI3AwJdTQ==", "gEhqs");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[12]] = ActionSelectPerk.lIIIIlIl("HisDHwEXKhtIBhMqAxVY", "vXhfv");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[13]] = ActionSelectPerk.lIIIIllI("mac92Ot6tZYeqscwwA+3lK4tY6xgVTyd", "wTCUA");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[14]] = ActionSelectPerk.lIIIIllI("J8emjjDtIR+TSySFdheyI7fTD2dyun4yRlFMGY5IsUM=", "JzbGH");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[15]] = ActionSelectPerk.lIIIlIlI("z1wMgVQltRStEPR0Ajn+Myvv0EzacTGX", "oRINA");
        ActionSelectPerk.llIlll[ActionSelectPerk.llllII[16]] = ActionSelectPerk.lIIIIllI("1p9Kan3qALGSnFME6NSJDO3aLtruUdcw", "AOMVZ");
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Perk perk = this.plugin.getPerkManager().getPerk(string);
        if (ActionSelectPerk.lIIlIlIl(perk.isPermission() ? 1 : 0) && ActionSelectPerk.lIIlIllI(player.hasPermission(llIlll[llllII[0]]) ? 1 : 0) && ActionSelectPerk.lIIlIllI(player.hasPermission(String.valueOf(new StringBuilder().append(llIlll[llllII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlll[llllII[2]])));
            return llllII[0];
        }
        if (ActionSelectPerk.lIIlIllI(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlll[llllII[3]])));
            return llllII[0];
        }
        if (ActionSelectPerk.lIIlIlll(hData.getString(DataType.PERK)) && ActionSelectPerk.lIIlIlIl(hData.getString(DataType.PERK).equalsIgnoreCase(string) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlll[llllII[4]])));
            return llllII[0];
        }
        hData.setString(DataType.PERK, perk.getPerkType().name());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlll[llllII[5]]).replace(llIlll[llllII[6]], perk.getName())));
        return llllII[1];
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        String string3;
        int n;
        int n2;
        HData hData = this.plugin.getGameManager().getData(player);
        Perk perk = this.plugin.getPerkManager().getPerk(string2);
        if (ActionSelectPerk.lIIlIlIl(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0)) {
            n2 = Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(perk.getPerkType().name()));
            "".length();
            if ((0x23 ^ 0x32 ^ (0x25 ^ 0x31)) <= 0) {
                return null;
            }
        } else {
            n2 = llllII[1];
        }
        if (ActionSelectPerk.lIIllIII(n = n2, perk.getMaxLevel())) {
            n = perk.getMaxLevel();
        }
        PerkLevel perkLevel = perk.getLevel(n);
        String string4 = string.replace(llIlll[llllII[7]], String.valueOf(perkLevel.getSeconds())).replace(llIlll[llllII[8]], String.valueOf(perkLevel)).replace(llIlll[llllII[9]], this.plugin.getUtil().getDecimalFormat().format(perkLevel.getPercent()));
        String string5 = llIlll[llllII[10]];
        if (ActionSelectPerk.lIIlIlIl(perk.isPermission() ? 1 : 0) && ActionSelectPerk.lIIlIllI(player.hasPermission(llIlll[llllII[11]]) ? 1 : 0) && ActionSelectPerk.lIIlIllI(player.hasPermission(String.valueOf(new StringBuilder().append(llIlll[llllII[12]]).append(string2.toLowerCase()))) ? 1 : 0)) {
            string3 = menuInterface.getConfig().getString(llIlll[llllII[13]]);
            "".length();
            if (((0x23 ^ 0x14) & ~(0x38 ^ 0xF)) != 0) {
                return null;
            }
        } else if (ActionSelectPerk.lIIlIllI(hData.getHasMap(DataType.PURCHASED_PERKS).containsKey(perk.getPerkType().name()) ? 1 : 0)) {
            string3 = menuInterface.getConfig().getString(llIlll[llllII[14]]);
            "".length();
            if (null != null) {
                return null;
            }
        } else if (ActionSelectPerk.lIIlIlll(hData.getString(DataType.PERK)) && ActionSelectPerk.lIIlIlIl(hData.getString(DataType.PERK).equalsIgnoreCase(string2) ? 1 : 0)) {
            string3 = menuInterface.getConfig().getString(llIlll[llllII[15]]);
            "".length();
            if (-(0x7F ^ 0x7B) >= 0) {
                return null;
            }
        } else {
            string3 = menuInterface.getConfig().getString(llIlll[llllII[16]]);
        }
        return string4.replace(string5, string3);
    }

    private static String lIIIIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllII[0];
        while (ActionSelectPerk.lIIllIIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIllIIl(int n, int n2) {
        return n < n2;
    }

    static {
        ActionSelectPerk.lIIlIlII();
        ActionSelectPerk.lIIlIIII();
    }

    public ActionSelectPerk(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIIIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIlIllI(int n) {
        return n == 0;
    }
}

