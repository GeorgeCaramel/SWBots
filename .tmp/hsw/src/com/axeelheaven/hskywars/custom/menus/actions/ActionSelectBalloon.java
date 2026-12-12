/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.balloons.Balloon;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectBalloon
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIIlIllI;
    private static final /* synthetic */ String[] lllllIIll;

    static {
        ActionSelectBalloon.llIIlIlIIIl();
        ActionSelectBalloon.llIIIIIIllI();
    }

    private static String lIlllllllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIlIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIIlIlIIIl() {
        lIIIIlIllI = new int[16];
        ActionSelectBalloon.lIIIIlIllI[0] = (0x33 ^ 7) & ~(0x91 ^ 0xA5);
        ActionSelectBalloon.lIIIIlIllI[1] = " ".length();
        ActionSelectBalloon.lIIIIlIllI[2] = "  ".length();
        ActionSelectBalloon.lIIIIlIllI[3] = "   ".length();
        ActionSelectBalloon.lIIIIlIllI[4] = 108 + 121 - 208 + 106 ^ (0x34 ^ 0x4F);
        ActionSelectBalloon.lIIIIlIllI[5] = 0x22 ^ 4 ^ (0x7A ^ 0x59);
        ActionSelectBalloon.lIIIIlIllI[6] = 88 + 132 - 190 + 131 ^ 46 + 74 - 110 + 157;
        ActionSelectBalloon.lIIIIlIllI[7] = 139 + 107 - 146 + 43 ^ 76 + 6 - 65 + 119;
        ActionSelectBalloon.lIIIIlIllI[8] = " ".length() ^ (0x21 ^ 0x28);
        ActionSelectBalloon.lIIIIlIllI[9] = 0xDD ^ 0xC3 ^ (8 ^ 0x1F);
        ActionSelectBalloon.lIIIIlIllI[10] = 0x54 ^ 0x15 ^ (0x2A ^ 0x61);
        ActionSelectBalloon.lIIIIlIllI[11] = 125 + 136 - 186 + 107 ^ 185 + 79 - 83 + 8;
        ActionSelectBalloon.lIIIIlIllI[12] = 0x4B ^ 0x47;
        ActionSelectBalloon.lIIIIlIllI[13] = 0x44 ^ 0x49;
        ActionSelectBalloon.lIIIIlIllI[14] = 0x72 ^ 0x7C;
        ActionSelectBalloon.lIIIIlIllI[15] = 0xBD ^ 0xB2;
    }

    private static String llIIIIIIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIlIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIlIllI[0];
        while (ActionSelectBalloon.llIIlIllIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIlIlIIlI(int n) {
        return n != 0;
    }

    private static boolean llIIlIlIlII(int n) {
        return n == 0;
    }

    private static void llIIIIIIllI() {
        lllllIIll = new String[lIIIIlIllI[15]];
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[0]] = ActionSelectBalloon.lIlllllllll("RRObgEG4AgWpMB78TcFR+Ft9d1ohGssi", "rjUNx");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[1]] = ActionSelectBalloon.llIIIIIIIIl("HTsGFDEUOh5DJBQkAQIpGztD", "uHmmF");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[2]] = ActionSelectBalloon.llIIIIIIIlI("eJc/DjDeoRSOpO5LtfZRAwtrgGbaCocvXW28xpzURLIjzlV+jBLLxg==", "zYyPb");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[3]] = ActionSelectBalloon.llIIIIIIIIl("PAMgNhs2AyBrGDAKPyoVP0g9KiUhEyEmEjAVNiE=", "QfSEz");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[4]] = ActionSelectBalloon.lIlllllllll("WgnY4/+RlyAYNMZnOzuZ6zXXxv1BSm7cjuFcAlvg4pH2/8u8qaOuig==", "NDEey");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[5]] = ActionSelectBalloon.lIlllllllll("Qt494j4D2hsKX4T1GGnC0jc4lSdkMhpNnCABrW43hHs=", "NBBVL");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[6]] = ActionSelectBalloon.llIIIIIIIIl("XxsvBzsMFiBV", "cyNkW");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[7]] = ActionSelectBalloon.llIIIIIIIIl("WzsGIC0EPDwuKQskDCMmOA==", "gHcLH");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[8]] = ActionSelectBalloon.llIIIIIIIlI("mgvJjMF4tXU=", "BftvJ");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[9]] = ActionSelectBalloon.llIIIIIIIlI("LIr0wDOHDyZFE14l1YQA9uKH0VTJEU00", "rIXFq");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[10]] = ActionSelectBalloon.llIIIIIIIIl("OD8qKDIxPjJ/JzEgLT4qPj9v", "PLAQE");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[11]] = ActionSelectBalloon.lIlllllllll("JrVwyE8U8rpYFamw6qFRjb6jtxn2+Uz1", "hOwPJ");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[12]] = ActionSelectBalloon.lIlllllllll("c1UXMBy//uqE0hNMVkne5PH1WHD0sn9lw2kujpA6VL4=", "NgUQH");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[13]] = ActionSelectBalloon.llIIIIIIIlI("aIOrVrYTlBjOmr0xzTI13TfWZfRzfs8C", "nvaPz");
        ActionSelectBalloon.lllllIIll[ActionSelectBalloon.lIIIIlIllI[14]] = ActionSelectBalloon.llIIIIIIIIl("FSIWBxMEIgsOHBNpFQ4eAiQS", "gGfkr");
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Balloon balloon = this.plugin.getBalloonManager().getBalloon(string);
        if (ActionSelectBalloon.llIIlIlIIlI(balloon.isPermission() ? 1 : 0) && ActionSelectBalloon.llIIlIlIlII(player.hasPermission(lllllIIll[lIIIIlIllI[0]]) ? 1 : 0) && ActionSelectBalloon.llIIlIlIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lllllIIll[lIIIIlIllI[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIIll[lIIIIlIllI[2]])));
            return lIIIIlIllI[0];
        }
        if (ActionSelectBalloon.llIIlIlIlII(balloon.isFree() ? 1 : 0) && ActionSelectBalloon.llIIlIlIlII(hData.getList(DataType.PURCHASED_BALLOONS).contains(balloon.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIIll[lIIIIlIllI[3]])));
            return lIIIIlIllI[0];
        }
        if (ActionSelectBalloon.llIIlIlIllI(hData.getString(DataType.BALLOON)) && ActionSelectBalloon.llIIlIlIIlI(hData.getString(DataType.BALLOON).equalsIgnoreCase(balloon.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIIll[lIIIIlIllI[4]])));
            return lIIIIlIllI[0];
        }
        hData.setString(DataType.BALLOON, balloon.getName());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIIll[lIIIIlIllI[5]]).replace(lllllIIll[lIIIIlIllI[6]], balloon.getName())));
        return lIIIIlIllI[1];
    }

    private static boolean llIIlIllIlI(int n, int n2) {
        return n < n2;
    }

    public ActionSelectBalloon(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String llIIIIIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlIllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIlIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIlIlIllI(Object object) {
        return object != null;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<Balloon> iterator = this.plugin.getBalloonManager().getBalloons().values().iterator();
        while (ActionSelectBalloon.llIIlIlIIlI(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Balloon balloon = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lllllIIll[lIIIIlIllI[7]]).append(balloon.getName().toLowerCase()).append(lllllIIll[lIIIIlIllI[8]]));
            if (ActionSelectBalloon.llIIlIlIIlI(balloon.isPermission() ? 1 : 0) && ActionSelectBalloon.llIIlIlIlII(player.hasPermission(lllllIIll[lIIIIlIllI[9]]) ? 1 : 0) && ActionSelectBalloon.llIIlIlIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lllllIIll[lIIIIlIllI[10]]).append(balloon.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lllllIIll[lIIIIlIllI[11]]);
                "".length();
                if (" ".length() < " ".length()) {
                    return null;
                }
            } else if (ActionSelectBalloon.llIIlIlIlII(balloon.isFree() ? 1 : 0) && ActionSelectBalloon.llIIlIlIlII(hData.getList(DataType.PURCHASED_BALLOONS).contains(balloon.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lllllIIll[lIIIIlIllI[12]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else if (ActionSelectBalloon.llIIlIlIllI(hData.getString(DataType.BALLOON)) && ActionSelectBalloon.llIIlIlIIlI(hData.getString(DataType.BALLOON).equalsIgnoreCase(balloon.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lllllIIll[lIIIIlIllI[13]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(lllllIIll[lIIIIlIllI[14]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if (" ".length() > ((0x61 ^ 0x54) & ~(0 ^ 0x35))) continue;
            return null;
        }
        return string;
    }
}

