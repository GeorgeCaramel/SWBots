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
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectKillEffect
implements MenuActionInterface {
    private static final /* synthetic */ String[] llIIIIl;
    private static final /* synthetic */ int[] llIllII;
    private final /* synthetic */ HSkyWars plugin;

    private static boolean lIIlIllII(int n) {
        return n == 0;
    }

    private static boolean lIIlIllIl(Object object) {
        return object != null;
    }

    public ActionSelectKillEffect(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIIlIlIlI() {
        llIllII = new int[16];
        ActionSelectKillEffect.llIllII[0] = (0x8D ^ 0xBD) & ~(0x2C ^ 0x1C);
        ActionSelectKillEffect.llIllII[1] = " ".length();
        ActionSelectKillEffect.llIllII[2] = "  ".length();
        ActionSelectKillEffect.llIllII[3] = "   ".length();
        ActionSelectKillEffect.llIllII[4] = 0x53 ^ 0x57;
        ActionSelectKillEffect.llIllII[5] = 83 + 29 - -42 + 16 ^ 159 + 83 - 83 + 16;
        ActionSelectKillEffect.llIllII[6] = 117 + 12 - 44 + 59 ^ 24 + 141 - 48 + 33;
        ActionSelectKillEffect.llIllII[7] = 0x73 ^ 0x74;
        ActionSelectKillEffect.llIllII[8] = 0x1D ^ 0x15;
        ActionSelectKillEffect.llIllII[9] = 0x4F ^ 0x4A ^ (0x52 ^ 0x5E);
        ActionSelectKillEffect.llIllII[10] = 0x3E ^ 0x34;
        ActionSelectKillEffect.llIllII[11] = 0x35 ^ 0x3E;
        ActionSelectKillEffect.llIllII[12] = 0xBA ^ 0xB6;
        ActionSelectKillEffect.llIllII[13] = 9 + 101 - 48 + 118 ^ 163 + 150 - 218 + 90;
        ActionSelectKillEffect.llIllII[14] = 0x21 ^ 0x2F;
        ActionSelectKillEffect.llIllII[15] = 0x89 ^ 0x86;
    }

    private static boolean lIIlIlIll(int n) {
        return n != 0;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        KillEffect killEffect = this.plugin.getKillEffectManager().getKillEffect(string);
        if (ActionSelectKillEffect.lIIlIlIll(killEffect.isPermission() ? 1 : 0) && ActionSelectKillEffect.lIIlIllII(player.hasPermission(llIIIIl[llIllII[0]]) ? 1 : 0) && ActionSelectKillEffect.lIIlIllII(player.hasPermission(String.valueOf(new StringBuilder().append(llIIIIl[llIllII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIIl[llIllII[2]])));
            return llIllII[0];
        }
        if (ActionSelectKillEffect.lIIlIllII(killEffect.isFree() ? 1 : 0) && ActionSelectKillEffect.lIIlIllII(hData.getList(DataType.PURCHASED_KILLEFFECTS).contains(killEffect.getType()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIIl[llIllII[3]])));
            return llIllII[0];
        }
        if (ActionSelectKillEffect.lIIlIllIl(hData.getString(DataType.KILLEFFECT)) && ActionSelectKillEffect.lIIlIlIll(hData.getString(DataType.KILLEFFECT).equalsIgnoreCase(killEffect.getType()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIIl[llIllII[4]])));
            return llIllII[0];
        }
        hData.setString(DataType.KILLEFFECT, killEffect.getType());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIIl[llIllII[5]]).replace(llIIIIl[llIllII[6]], killEffect.getName())));
        return llIllII[1];
    }

    private static String lIIIIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIIIllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIllII[0];
        while (ActionSelectKillEffect.lIIlIlllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (null == null) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lIIIlIIlI() {
        llIIIIl = new String[llIllII[15]];
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[0]] = ActionSelectKillEffect.lIIIIllIl("ETwEMBwYPRxnABAjAywNHyoMPRhXZQ==", "yOoIk");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[1]] = ActionSelectKillEffect.lIIIIllIl("GwEsODYSADRvKhoeKyQnFRckNTJd", "srGAA");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[2]] = ActionSelectKillEffect.lIIIIlllI("15Agw6+kcZY92UuTFZ7GeScPPzejZaJsmSjFHHO8k00kl0c74HCy8A==", "IxDOw");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[3]] = ActionSelectKillEffect.lIIIIllIl("CiskPi0AKyRjJw4iOygqASs0OWIJIQg9ORUtPyw/Aio=", "gNWML");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[4]] = ActionSelectKillEffect.lIIIIllIl("Lh0GFQMkHQZICSoUGQMEJR0WEkwiFAcDAycBKhUHLx0WEgcn", "Cxufb");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[5]] = ActionSelectKillEffect.lIIIIllIl("Hi8DOSgULwNkIhomHC8vFS8TPmcALxwvKgcvFA==", "sJpJI");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[6]] = ActionSelectKillEffect.lIIIIllll("t+ON1Fcbna55x5NUvs8B0A==", "WJjHI");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[7]] = ActionSelectKillEffect.lIIIIllll("v97ntwhIyfy9mUAUowWRvCgNNnLGAvod", "ukDce");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[8]] = ActionSelectKillEffect.lIIIIlllI("l/EP0P29DKs=", "xtfvt");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[9]] = ActionSelectKillEffect.lIIIIllIl("HzQIGzMWNRBMLx4rDwciESIAFjdZbQ==", "wGcbD");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[10]] = ActionSelectKillEffect.lIIIIllIl("JDs9LyAtOiV4PCUkOjMxKi01IiRi", "LHVVW");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[11]] = ActionSelectKillEffect.lIIIIllll("IEh6IX5FG6vmI++muYfMo0SyIi7j/Kdu", "ZGMzp");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[12]] = ActionSelectKillEffect.lIIIIllIl("OTYTBAMoNg4NDD99DQc9OyYRCwoqIAYM", "KSchb");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[13]] = ActionSelectKillEffect.lIIIIlllI("YVHGI+nOy0UMWZ//WfjTvWXcKRvWEkgl", "homAd");
        ActionSelectKillEffect.llIIIIl[ActionSelectKillEffect.llIllII[14]] = ActionSelectKillEffect.lIIIIlllI("JVEbswGuY12IvNFVpKWBLVcLuNW1gX2s", "SSyFT");
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<KillEffect> iterator = this.plugin.getKillEffectManager().getKillEffects().values().iterator();
        while (ActionSelectKillEffect.lIIlIlIll(iterator.hasNext() ? 1 : 0)) {
            String string3;
            KillEffect killEffect = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(llIIIIl[llIllII[7]]).append(killEffect.getType().toLowerCase()).append(llIIIIl[llIllII[8]]));
            if (ActionSelectKillEffect.lIIlIlIll(killEffect.isPermission() ? 1 : 0) && ActionSelectKillEffect.lIIlIllII(player.hasPermission(llIIIIl[llIllII[9]]) ? 1 : 0) && ActionSelectKillEffect.lIIlIllII(player.hasPermission(String.valueOf(new StringBuilder().append(llIIIIl[llIllII[10]]).append(killEffect.getType().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llIIIIl[llIllII[11]]);
                "".length();
                if ("  ".length() < 0) {
                    return null;
                }
            } else if (ActionSelectKillEffect.lIIlIllII(killEffect.isFree() ? 1 : 0) && ActionSelectKillEffect.lIIlIllII(hData.getList(DataType.PURCHASED_KILLEFFECTS).contains(killEffect.getType()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llIIIIl[llIllII[12]]);
                "".length();
                if ((0x27 ^ 0x1E ^ (0x20 ^ 0x1D)) <= " ".length()) {
                    return null;
                }
            } else if (ActionSelectKillEffect.lIIlIllIl(hData.getString(DataType.KILLEFFECT)) && ActionSelectKillEffect.lIIlIlIll(hData.getString(DataType.KILLEFFECT).equalsIgnoreCase(killEffect.getType()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llIIIIl[llIllII[13]]);
                "".length();
                if ("  ".length() != "  ".length()) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(llIIIIl[llIllII[14]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ("  ".length() != 0) continue;
            return null;
        }
        return string;
    }

    private static boolean lIIlIlllI(int n, int n2) {
        return n < n2;
    }

    private static String lIIIIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ActionSelectKillEffect.lIIlIlIlI();
        ActionSelectKillEffect.lIIIlIIlI();
    }
}

