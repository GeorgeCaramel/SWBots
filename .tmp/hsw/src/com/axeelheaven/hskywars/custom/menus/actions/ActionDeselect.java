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
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionDeselect
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIlIlII;
    private static final /* synthetic */ String[] lIllIllII;

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[0]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.KIT)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.KIT).equalsIgnoreCase(lIllIllII[llIIlIlII[1]]) ? 1 : 0)) {
                hData.setString(DataType.KIT, null);
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[2]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[3]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.CAGE)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.CAGE).equalsIgnoreCase(lIllIllII[llIIlIlII[4]]) ? 1 : 0) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.CAGE).equalsIgnoreCase(this.plugin.getCagesManager().getDefaultCage().getName()) ? 1 : 0)) {
                hData.setString(DataType.CAGE, this.plugin.getCagesManager().getDefaultCage().getName());
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[5]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[6]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.BALLOON)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.BALLOON).equalsIgnoreCase(lIllIllII[llIIlIlII[7]]) ? 1 : 0)) {
                hData.setString(DataType.BALLOON, null);
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[8]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[9]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.WINEFFECT)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.WINEFFECT).equalsIgnoreCase(lIllIllII[llIIlIlII[10]]) ? 1 : 0) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.WINEFFECT).equalsIgnoreCase(this.plugin.getWinEffectManager().getDefaultWinEffect()) ? 1 : 0)) {
                hData.setString(DataType.WINEFFECT, this.plugin.getWinEffectManager().getDefaultWinEffect());
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[11]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[12]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.KILLEFFECT)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.KILLEFFECT).equalsIgnoreCase(lIllIllII[llIIlIlII[13]]) ? 1 : 0)) {
                hData.setString(DataType.KILLEFFECT, null);
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[14]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[15]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.TRAIL)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.TRAIL).equalsIgnoreCase(lIllIllII[llIIlIlII[16]]) ? 1 : 0)) {
                hData.setString(DataType.TRAIL, null);
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[17]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[18]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.SOUND)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.SOUND).equalsIgnoreCase(lIllIllII[llIIlIlII[19]]) ? 1 : 0)) {
                hData.setString(DataType.SOUND, null);
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[20]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[21]]) ? 1 : 0)) {
            if (ActionDeselect.lIIlIllIIIl(hData.getString(DataType.TAUNT)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.TAUNT).equalsIgnoreCase(lIllIllII[llIIlIlII[22]]) ? 1 : 0) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.TAUNT).equalsIgnoreCase(this.plugin.getTauntManager().getDefaultTaunt()) ? 1 : 0)) {
                hData.setString(DataType.TAUNT, this.plugin.getTauntManager().getDefaultTaunt());
                "".length();
                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[23]])));
                return llIIlIlII[1];
            }
        } else if (ActionDeselect.lIIlIllIIII(string.equalsIgnoreCase(lIllIllII[llIIlIlII[24]]) ? 1 : 0) && ActionDeselect.lIIlIllIIIl(hData.getString(DataType.PERK)) && ActionDeselect.lIIlIllIIlI(hData.getString(DataType.PERK).equalsIgnoreCase(lIllIllII[llIIlIlII[25]]) ? 1 : 0)) {
            hData.setString(DataType.PERK, null);
            "".length();
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIllII[llIIlIlII[26]])));
            return llIIlIlII[1];
        }
        return llIIlIlII[0];
    }

    static {
        ActionDeselect.lIIlIlIllll();
        ActionDeselect.lIIIIlllIII();
    }

    private static void lIIlIlIllll() {
        llIIlIlII = new int[28];
        ActionDeselect.llIIlIlII[0] = (0xE8 ^ 0x98 ^ (0x1C ^ 0x36)) & (0xAF ^ 0xC0 ^ (0x1A ^ 0x2F) ^ -" ".length());
        ActionDeselect.llIIlIlII[1] = " ".length();
        ActionDeselect.llIIlIlII[2] = "  ".length();
        ActionDeselect.llIIlIlII[3] = "   ".length();
        ActionDeselect.llIIlIlII[4] = 0x4A ^ 0x21 ^ (0xAC ^ 0xC3);
        ActionDeselect.llIIlIlII[5] = 0xA0 ^ 0xA5;
        ActionDeselect.llIIlIlII[6] = 0x69 ^ 0x6F;
        ActionDeselect.llIIlIlII[7] = 0x8B ^ 0x8C;
        ActionDeselect.llIIlIlII[8] = 119 + 80 - 157 + 144 ^ 19 + 49 - -15 + 95;
        ActionDeselect.llIIlIlII[9] = 0x45 ^ 0x4C;
        ActionDeselect.llIIlIlII[10] = 0x46 ^ 0x4C;
        ActionDeselect.llIIlIlII[11] = 0x48 ^ 0x43;
        ActionDeselect.llIIlIlII[12] = 0x3E ^ 0x32;
        ActionDeselect.llIIlIlII[13] = 0x5B ^ 0x7E ^ (0x7D ^ 0x55);
        ActionDeselect.llIIlIlII[14] = 0x5C ^ 0x52;
        ActionDeselect.llIIlIlII[15] = 0x4F ^ 0x40;
        ActionDeselect.llIIlIlII[16] = 0x51 ^ 0xB ^ (0x60 ^ 0x2A);
        ActionDeselect.llIIlIlII[17] = 0 ^ 0x11;
        ActionDeselect.llIIlIlII[18] = 1 ^ 0x44 ^ (0xE2 ^ 0xB5);
        ActionDeselect.llIIlIlII[19] = 0x36 ^ 0x25;
        ActionDeselect.llIIlIlII[20] = 0x68 ^ 0xA ^ (0xD5 ^ 0xA3);
        ActionDeselect.llIIlIlII[21] = 0xA2 ^ 0xB7;
        ActionDeselect.llIIlIlII[22] = 85 + 111 - 142 + 119 ^ 112 + 138 - 146 + 83;
        ActionDeselect.llIIlIlII[23] = 0xF7 ^ 0xBB ^ (0x4A ^ 0x11);
        ActionDeselect.llIIlIlII[24] = 0x1F ^ 0x2F ^ (0xB3 ^ 0x9B);
        ActionDeselect.llIIlIlII[25] = 0x26 ^ 0x22 ^ (0x97 ^ 0x8A);
        ActionDeselect.llIIlIlII[26] = 0xA0 ^ 0xBA;
        ActionDeselect.llIIlIlII[27] = 0x88 ^ 0x93;
    }

    private static String lIIIIlIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIlIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIlIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIlIllIIlI(int n) {
        return n == 0;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    private static boolean lIIlIllIlIl(int n, int n2) {
        return n < n2;
    }

    private static String lIIIIlIllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlIlII[0];
        while (ActionDeselect.lIIlIllIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0xA ^ 0xE) >= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIlIllIIII(int n) {
        return n != 0;
    }

    public ActionDeselect(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIIIIlIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIlIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIlIllIIIl(Object object) {
        return object != null;
    }

    private static void lIIIIlllIII() {
        lIllIllII = new String[llIIlIlII[27]];
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[0]] = ActionDeselect.lIIIIlIlIll("j/+N84f1nMQ=", "fvECc");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[1]] = ActionDeselect.lIIIIlIlllI("HKhCp0iisPM=", "yIXXh");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[2]] = ActionDeselect.lIIIIlIlllI("v1QD0cbkSPfy/lkwRF7YyW7PjV7KwzBz", "XTvmL");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[3]] = ActionDeselect.lIIIIlIllll("JSgsCg==", "FIKoc");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[4]] = ActionDeselect.lIIIIlIlIll("qVGtb43aLXw=", "hPrGZ");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[5]] = ActionDeselect.lIIIIlIlIll("6UbS4YLz8r/7+kGMpluemw+KXl+e5IuK", "COZIa");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[6]] = ActionDeselect.lIIIIlIlllI("bAkNTGON70I=", "BSoYl");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[7]] = ActionDeselect.lIIIIlIlIll("d217VDsDtIo=", "coFYp");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[8]] = ActionDeselect.lIIIIlIllll("OhIkATswEiRcODYbOx01OVkzFykyGzIRLg==", "WwWrZ");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[9]] = ActionDeselect.lIIIIlIlllI("X59H7aG41SDc5p1aQ/bhbw==", "TLzAK");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[10]] = ActionDeselect.lIIIIlIlllI("XUgQpsTVP8I=", "gOUcn");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[11]] = ActionDeselect.lIIIIlIlIll("ZBD2EeiNuPqzZwYN8TygXd71A4yRoxP77nuFpLOYu6U=", "VkADg");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[12]] = ActionDeselect.lIIIIlIlIll("8XT+28/swZ/9kxVAXikYQA==", "aNINg");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[13]] = ActionDeselect.lIIIIlIlllI("q4YcU1p3UJs=", "cHaOh");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[14]] = ActionDeselect.lIIIIlIlIll("13xP0MkZx8xbqQuLStQ3fksPxse/ruG7DqtQzdd+DNk=", "PRedu");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[15]] = ActionDeselect.lIIIIlIlllI("tQ/ZusFV3ts=", "NxQPx");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[16]] = ActionDeselect.lIIIIlIlllI("it5HYKm+M20=", "zuEbf");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[17]] = ActionDeselect.lIIIIlIlIll("iwO1RiQexhtDAe4y9N8STPhjN0lg4roK", "Xnkby");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[18]] = ActionDeselect.lIIIIlIllll("AwozHRI=", "peFsv");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[19]] = ActionDeselect.lIIIIlIlllI("zYN36qOpmco=", "nEqGN");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[20]] = ActionDeselect.lIIIIlIlllI("N+GMBwogFlphI9dR0/14l/jwieZQ1vGJ", "DMyww");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[21]] = ActionDeselect.lIIIIlIllll("OAMdKho=", "LbhDn");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[22]] = ActionDeselect.lIIIIlIlllI("HljkwamvtO0=", "JkpHG");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[23]] = ActionDeselect.lIIIIlIlllI("r8+OCzOziZzvzYA4wTJxgUfKVLRrfztA", "QhFZk");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[24]] = ActionDeselect.lIIIIlIlllI("+aQUrPQEGbg=", "BObaD");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[25]] = ActionDeselect.lIIIIlIllll("ARAmNg==", "oeJZd");
        ActionDeselect.lIllIllII[ActionDeselect.llIIlIlII[26]] = ActionDeselect.lIIIIlIlIll("dr0deeycGaGbkBufmPGRal71DK/F802J", "kLRfW");
    }
}

