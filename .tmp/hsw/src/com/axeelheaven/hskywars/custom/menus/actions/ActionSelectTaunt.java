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
import com.axeelheaven.hskywars.options.taunts.Taunt;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectTaunt
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIIlllI;
    private static final /* synthetic */ String[] llIIIlIlI;

    private static boolean lIIlIlIIlII(Object object) {
        return object != null;
    }

    private static String lIIlIIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIlllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIIlIIlllIl() {
        llIIIlIlI = new String[llIIIlllI[15]];
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[0]] = ActionSelectTaunt.lIIlIIllIlI("OyI6FBUyIyJDFjIkPxkRfXs=", "SQQmb");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[1]] = ActionSelectTaunt.lIIlIIllIll("6jWi8UhMvdokU8kka96kp8drFxQNRcDw", "oQvLN");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[2]] = ActionSelectTaunt.lIIlIIlllII("ca2rIgclgzVUNkpeCwBp7/WuFF/tgzljqrHSZJJqdVYto995qRalMw==", "EUqMv");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[3]] = ActionSelectTaunt.lIIlIIlllII("2rbPx1IwWpr6LwepV51J7hpUcBAiDZLTFvV5cFyyOZs=", "qiMfg");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[4]] = ActionSelectTaunt.lIIlIIllIll("+vuMutuVZNwSIlqQrLmsqS5NJcNHlqWMO0tISbtilDs=", "lbFzc");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[5]] = ActionSelectTaunt.lIIlIIllIlI("AC8+ORkKLz5kDAw/Iz5WHi8hLxsZLyk=", "mJMJx");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[6]] = ActionSelectTaunt.lIIlIIllIll("12XVEk4077g=", "ijhaG");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[7]] = ActionSelectTaunt.lIIlIIllIlI("Tz8SNT8QOCgtOwYiAwY=", "sLwYZ");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[8]] = ActionSelectTaunt.lIIlIIllIlI("Jj8wNxAccg==", "yLDVd");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[9]] = ActionSelectTaunt.lIIlIIllIll("CexGB/rKHtDT+2k9ynbLQTMELD32ESY9", "BKJSo");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[10]] = ActionSelectTaunt.lIIlIIllIlI("PQsIHzM0ChBIMDQNDRI3ew==", "UxcfD");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[11]] = ActionSelectTaunt.lIIlIIlllII("pHEbBussRZu23wi7TTolM+O7jADBW3vD", "dOmPf");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[12]] = ActionSelectTaunt.lIIlIIlllII("1bO45FqQRft/MF/zVZWN5dCNZk7o6l4T+iv5zJBfDWg=", "jQrJd");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[13]] = ActionSelectTaunt.lIIlIIlllII("SEh3NLTUDGAQFHRh1ODjxEZ95hS1HwSv", "NMdCJ");
        ActionSelectTaunt.llIIIlIlI[ActionSelectTaunt.llIIIlllI[14]] = ActionSelectTaunt.lIIlIIllIlI("PCA2OQgtICswBzprNTAFKyYy", "NEFUi");
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<Taunt> iterator = this.plugin.getTauntManager().getTaunts().values().iterator();
        while (ActionSelectTaunt.lIIlIlIIIlI(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Taunt taunt = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(llIIIlIlI[llIIIlllI[7]]).append(taunt.getName().toLowerCase()).append(llIIIlIlI[llIIIlllI[8]]));
            if (ActionSelectTaunt.lIIlIlIIIlI(taunt.isPermission() ? 1 : 0) && ActionSelectTaunt.lIIlIlIIIll(player.hasPermission(llIIIlIlI[llIIIlllI[9]]) ? 1 : 0) && ActionSelectTaunt.lIIlIlIIIll(player.hasPermission(String.valueOf(new StringBuilder().append(llIIIlIlI[llIIIlllI[10]]).append(taunt.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llIIIlIlI[llIIIlllI[11]]);
                "".length();
                if ("  ".length() < 0) {
                    return null;
                }
            } else if (ActionSelectTaunt.lIIlIlIIIll(taunt.isFree() ? 1 : 0) && ActionSelectTaunt.lIIlIlIIIll(hData.getList(DataType.PURCHASED_TAUNTS).contains(taunt.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llIIIlIlI[llIIIlllI[12]]);
                "".length();
                if (((0xD0 ^ 0x97 ^ (0x31 ^ 0x6E)) & (0x2F ^ 0x55 ^ (0xF1 ^ 0x93) ^ -" ".length())) != 0) {
                    return null;
                }
            } else if (ActionSelectTaunt.lIIlIlIIlII(hData.getString(DataType.TAUNT)) && ActionSelectTaunt.lIIlIlIIIlI(hData.getString(DataType.TAUNT).equalsIgnoreCase(taunt.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llIIIlIlI[llIIIlllI[13]]);
                "".length();
                if (" ".length() != " ".length()) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(llIIIlIlI[llIIIlllI[14]]);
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
        Taunt taunt = this.plugin.getTauntManager().getTaunt(string);
        if (ActionSelectTaunt.lIIlIlIIIlI(taunt.isPermission() ? 1 : 0) && ActionSelectTaunt.lIIlIlIIIll(player.hasPermission(llIIIlIlI[llIIIlllI[0]]) ? 1 : 0) && ActionSelectTaunt.lIIlIlIIIll(player.hasPermission(String.valueOf(new StringBuilder().append(llIIIlIlI[llIIIlllI[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIlI[llIIIlllI[2]])));
            return llIIIlllI[0];
        }
        if (ActionSelectTaunt.lIIlIlIIIll(taunt.isFree() ? 1 : 0) && ActionSelectTaunt.lIIlIlIIIll(hData.getList(DataType.PURCHASED_TAUNTS).contains(taunt.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIlI[llIIIlllI[3]])));
            return llIIIlllI[0];
        }
        if (ActionSelectTaunt.lIIlIlIIlII(hData.getString(DataType.TAUNT)) && ActionSelectTaunt.lIIlIlIIIlI(hData.getString(DataType.TAUNT).equalsIgnoreCase(taunt.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIlI[llIIIlllI[4]])));
            return llIIIlllI[0];
        }
        hData.setString(DataType.TAUNT, taunt.getName());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIlI[llIIIlllI[5]]).replace(llIIIlIlI[llIIIlllI[6]], taunt.getName())));
        return llIIIlllI[1];
    }

    static {
        ActionSelectTaunt.lIIlIlIIIIl();
        ActionSelectTaunt.lIIlIIlllIl();
    }

    public ActionSelectTaunt(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIIlIIllIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIlllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIlllI[0];
        while (ActionSelectTaunt.lIIlIlIIlIl(n3, n2)) {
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

    private static boolean lIIlIlIIIlI(int n) {
        return n != 0;
    }

    private static void lIIlIlIIIIl() {
        llIIIlllI = new int[16];
        ActionSelectTaunt.llIIIlllI[0] = (132 + 84 - 142 + 81 ^ 120 + 41 - 142 + 155) & (0xE6 ^ 0x82 ^ (0xE1 ^ 0xB0) ^ -" ".length());
        ActionSelectTaunt.llIIIlllI[1] = " ".length();
        ActionSelectTaunt.llIIIlllI[2] = "  ".length();
        ActionSelectTaunt.llIIIlllI[3] = "   ".length();
        ActionSelectTaunt.llIIIlllI[4] = 0x4D ^ 0x50 ^ (0x91 ^ 0x88);
        ActionSelectTaunt.llIIIlllI[5] = 0x79 ^ 4 ^ (0x6D ^ 0x15);
        ActionSelectTaunt.llIIIlllI[6] = 123 + 175 - 209 + 98 ^ 42 + 74 - -48 + 25;
        ActionSelectTaunt.llIIIlllI[7] = 160 + 146 - 197 + 58 ^ 37 + 25 - 29 + 127;
        ActionSelectTaunt.llIIIlllI[8] = 0x37 ^ 0x3F;
        ActionSelectTaunt.llIIIlllI[9] = 0x41 ^ 0x48;
        ActionSelectTaunt.llIIIlllI[10] = 0xA1 ^ 0x8B ^ (0x54 ^ 0x74);
        ActionSelectTaunt.llIIIlllI[11] = 0x70 ^ 0x7E ^ (0x27 ^ 0x22);
        ActionSelectTaunt.llIIIlllI[12] = 0x11 ^ 0x1D;
        ActionSelectTaunt.llIIIlllI[13] = 0x92 ^ 0x9F;
        ActionSelectTaunt.llIIIlllI[14] = 0x81 ^ 0x84 ^ (0xB0 ^ 0xBB);
        ActionSelectTaunt.llIIIlllI[15] = 0x3F ^ 0x7F ^ (7 ^ 0x48);
    }

    private static boolean lIIlIlIIlIl(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIlIlIIIll(int n) {
        return n == 0;
    }

    private static String lIIlIIlllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

