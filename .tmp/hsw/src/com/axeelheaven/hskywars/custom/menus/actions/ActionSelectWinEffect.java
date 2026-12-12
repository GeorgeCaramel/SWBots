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
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectWinEffect
implements MenuActionInterface {
    private static final /* synthetic */ int[] lIIIIIIIII;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lllllIlII;

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        WinEffect winEffect = this.plugin.getWinEffectManager().getWinEffect(string);
        if (ActionSelectWinEffect.llIIIlIllIl(winEffect.isPermission() ? 1 : 0) && ActionSelectWinEffect.llIIIlIlllI(player.hasPermission(lllllIlII[lIIIIIIIII[0]]) ? 1 : 0) && ActionSelectWinEffect.llIIIlIlllI(player.hasPermission(String.valueOf(new StringBuilder().append(lllllIlII[lIIIIIIIII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIlII[lIIIIIIIII[2]])));
            return lIIIIIIIII[0];
        }
        if (ActionSelectWinEffect.llIIIlIlllI(winEffect.isFree() ? 1 : 0) && ActionSelectWinEffect.llIIIlIlllI(hData.getList(DataType.PURCHASED_WINEFFECTS).contains(winEffect.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIlII[lIIIIIIIII[3]])));
            return lIIIIIIIII[0];
        }
        if (ActionSelectWinEffect.llIIIlIllll(hData.getString(DataType.WINEFFECT)) && ActionSelectWinEffect.llIIIlIllIl(hData.getString(DataType.WINEFFECT).equalsIgnoreCase(winEffect.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIlII[lIIIIIIIII[4]])));
            return lIIIIIIIII[0];
        }
        hData.setString(DataType.WINEFFECT, winEffect.getName());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllllIlII[lIIIIIIIII[5]]).replace(lllllIlII[lIIIIIIIII[6]], winEffect.getName())));
        return lIIIIIIIII[1];
    }

    private static boolean llIIIlIllll(Object object) {
        return object != null;
    }

    private static String llIIIIIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIIIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ActionSelectWinEffect.llIIIlIllII();
        ActionSelectWinEffect.llIIIIIlIll();
    }

    private static boolean llIIIlIlllI(int n) {
        return n == 0;
    }

    private static void llIIIlIllII() {
        lIIIIIIIII = new int[16];
        ActionSelectWinEffect.lIIIIIIIII[0] = (0x42 ^ 0x4C) & ~(0x9A ^ 0x94);
        ActionSelectWinEffect.lIIIIIIIII[1] = " ".length();
        ActionSelectWinEffect.lIIIIIIIII[2] = "  ".length();
        ActionSelectWinEffect.lIIIIIIIII[3] = "   ".length();
        ActionSelectWinEffect.lIIIIIIIII[4] = 0x6A ^ 0x6E;
        ActionSelectWinEffect.lIIIIIIIII[5] = 0x40 ^ 0x45;
        ActionSelectWinEffect.lIIIIIIIII[6] = 0xC2 ^ 0xC4;
        ActionSelectWinEffect.lIIIIIIIII[7] = 0x90 ^ 0x97;
        ActionSelectWinEffect.lIIIIIIIII[8] = 55 + 74 - 45 + 85 ^ 25 + 74 - 40 + 102;
        ActionSelectWinEffect.lIIIIIIIII[9] = 2 ^ 0xB;
        ActionSelectWinEffect.lIIIIIIIII[10] = 0xE ^ 0x26 ^ (0xAD ^ 0x8F);
        ActionSelectWinEffect.lIIIIIIIII[11] = 74 + 80 - 23 + 4 ^ 71 + 94 - 77 + 52;
        ActionSelectWinEffect.lIIIIIIIII[12] = 5 ^ 9;
        ActionSelectWinEffect.lIIIIIIIII[13] = 0x9F ^ 0x92;
        ActionSelectWinEffect.lIIIIIIIII[14] = 124 + 27 - 63 + 45 ^ 81 + 2 - -37 + 19;
        ActionSelectWinEffect.lIIIIIIIII[15] = 0x3D ^ 0x32;
    }

    private static void llIIIIIlIll() {
        lllllIlII = new String[lIIIIIIIII[15]];
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[0]] = ActionSelectWinEffect.llIIIIIIIII("3u2HsjsGDrJolQiatpPK0+fOMYuDNtBE", "xkqxs");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[1]] = ActionSelectWinEffect.llIIIIIIIII("WUW8CLOq1RH26lipqZdgmvYiLGhMVHpb", "fHFJO");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[2]] = ActionSelectWinEffect.llIIIIIIIll("ZIndDsx93AiA7uTvz6H2+HxzVX9f7Tf9JQGiakQNN+pjA1jcsEYuuQ==", "aCxlb");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[3]] = ActionSelectWinEffect.llIIIIIIlII("IiA9Mg0oID1vGyYrKycKKiY6bwIgGj40HiwtLzIJKw==", "OENAl");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[4]] = ActionSelectWinEffect.llIIIIIIIII("KLYlE6P5wMP0Agti2l8bRpR77Lz7eA3c+kVMSpPHzLOIprF+2QlzjQ==", "DVCTX");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[5]] = ActionSelectWinEffect.llIIIIIIIII("Xx7BiFFU3R5/rRi2oJ9MVDMq3AyQDoWOn37wBpjMfPU=", "MlMHs");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[6]] = ActionSelectWinEffect.llIIIIIIIII("mHDhtpDYx1pszFUV9N5cNQ==", "KHfzM");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[7]] = ActionSelectWinEffect.llIIIIIIlII("ahE3Ngg1Fg0tBDgHNDwINRYN", "VbRZm");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[8]] = ActionSelectWinEffect.llIIIIIIIII("lMHXnSSx7j4=", "VDLFc");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[9]] = ActionSelectWinEffect.llIIIIIIIII("g6/WxXS6uZKVAbGChBQ0dKqqjK3qFs2r", "WtiIE");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[10]] = ActionSelectWinEffect.llIIIIIIIll("U0zA/mfqh2wCGPkVfGiNVkp4+zqNpJVK", "lKpsQ");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[11]] = ActionSelectWinEffect.llIIIIIIIII("kQ6iv0y7V96lCtWmRVFqFUEVun/bKLjK", "jajkI");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[12]] = ActionSelectWinEffect.llIIIIIIlII("BhwdBxcXHAAOGABXAwQpBAwfCB4VCggP", "tymkv");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[13]] = ActionSelectWinEffect.llIIIIIIlII("MQIHBDggAhoNNzdJBA01JgQDDT0=", "CgwhY");
        ActionSelectWinEffect.lllllIlII[ActionSelectWinEffect.lIIIIIIIII[14]] = ActionSelectWinEffect.llIIIIIIIll("TYl2mpwe9KM9JlilZQih+WdzrdfQr3YK", "qeYWj");
    }

    public ActionSelectWinEffect(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean llIIIllIlII(int n, int n2) {
        return n < n2;
    }

    private static String llIIIIIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIIIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIIIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIIIIIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIIIIII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIIIIII[0];
        while (ActionSelectWinEffect.llIIIllIlII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() >= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<WinEffect> iterator = this.plugin.getWinEffectManager().getWinEffects().values().iterator();
        while (ActionSelectWinEffect.llIIIlIllIl(iterator.hasNext() ? 1 : 0)) {
            String string3;
            WinEffect winEffect = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lllllIlII[lIIIIIIIII[7]]).append(winEffect.getName().toLowerCase()).append(lllllIlII[lIIIIIIIII[8]]));
            if (ActionSelectWinEffect.llIIIlIllIl(winEffect.isPermission() ? 1 : 0) && ActionSelectWinEffect.llIIIlIlllI(player.hasPermission(lllllIlII[lIIIIIIIII[9]]) ? 1 : 0) && ActionSelectWinEffect.llIIIlIlllI(player.hasPermission(String.valueOf(new StringBuilder().append(lllllIlII[lIIIIIIIII[10]]).append(winEffect.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lllllIlII[lIIIIIIIII[11]]);
                "".length();
                if ("   ".length() == 0) {
                    return null;
                }
            } else if (ActionSelectWinEffect.llIIIlIlllI(winEffect.isFree() ? 1 : 0) && ActionSelectWinEffect.llIIIlIlllI(hData.getList(DataType.PURCHASED_WINEFFECTS).contains(winEffect.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lllllIlII[lIIIIIIIII[12]]);
                "".length();
                if (" ".length() < 0) {
                    return null;
                }
            } else if (ActionSelectWinEffect.llIIIlIllll(hData.getString(DataType.WINEFFECT)) && ActionSelectWinEffect.llIIIlIllIl(hData.getString(DataType.WINEFFECT).equalsIgnoreCase(winEffect.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lllllIlII[lIIIIIIIII[13]]);
                "".length();
                if (" ".length() < ((0x6C ^ 0x54 ^ (0xC8 ^ 0xB8)) & (103 + 24 - 21 + 31 ^ 171 + 73 - 87 + 36 ^ -" ".length()))) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(lllllIlII[lIIIIIIIII[14]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ("  ".length() > ((0x59 ^ 0x79 ^ (0x58 ^ 0x4F)) & (113 + 136 - 100 + 32 ^ 92 + 111 - 82 + 9 ^ -" ".length()))) continue;
            return null;
        }
        return string;
    }

    private static boolean llIIIlIllIl(int n) {
        return n != 0;
    }
}

