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
import com.axeelheaven.hskywars.options.kits.Kit;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectKit
implements MenuActionInterface {
    private static final /* synthetic */ int[] lllIllIlI;
    private static final /* synthetic */ String[] lllIIllII;
    private final /* synthetic */ HSkyWars plugin;

    private static boolean lIlllIIIlll(int n) {
        return n != 0;
    }

    private static boolean lIlllIIlIlI(Object object) {
        return object != null;
    }

    public ActionSelectKit(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIllIlllllI() {
        lllIllIlI = new int[39];
        ActionSelectKit.lllIllIlI[0] = (0xE6 ^ 0x86) & ~(0xF0 ^ 0x90);
        ActionSelectKit.lllIllIlI[1] = " ".length();
        ActionSelectKit.lllIllIlI[2] = "  ".length();
        ActionSelectKit.lllIllIlI[3] = "   ".length();
        ActionSelectKit.lllIllIlI[4] = 0x72 ^ 0x76;
        ActionSelectKit.lllIllIlI[5] = 0xBA ^ 0xBF;
        ActionSelectKit.lllIllIlI[6] = 0x17 ^ 0xB ^ (0x58 ^ 0x42);
        ActionSelectKit.lllIllIlI[7] = 0x18 ^ 0x3B ^ (0x55 ^ 0x71);
        ActionSelectKit.lllIllIlI[8] = 120 + 109 - 160 + 96 ^ 157 + 168 - 162 + 10;
        ActionSelectKit.lllIllIlI[9] = 0x56 ^ 0x5F;
        ActionSelectKit.lllIllIlI[10] = 0x4F ^ 0x2E ^ (0x2C ^ 0x47);
        ActionSelectKit.lllIllIlI[11] = 0x72 ^ 0x24 ^ (0x50 ^ 0xD);
        ActionSelectKit.lllIllIlI[12] = 0x34 ^ 0x38;
        ActionSelectKit.lllIllIlI[13] = 0xC8 ^ 0x92 ^ (7 ^ 0x50);
        ActionSelectKit.lllIllIlI[14] = 0x57 ^ 0x59;
        ActionSelectKit.lllIllIlI[15] = 0x65 ^ 0x6A;
        ActionSelectKit.lllIllIlI[16] = 0x6A ^ 0x7A;
        ActionSelectKit.lllIllIlI[17] = 0x5C ^ 0x4D;
        ActionSelectKit.lllIllIlI[18] = 0x58 ^ 0x13 ^ (0x5D ^ 4);
        ActionSelectKit.lllIllIlI[19] = 0x26 ^ 0x35;
        ActionSelectKit.lllIllIlI[20] = 0x40 ^ 0x7D ^ (0x30 ^ 0x19);
        ActionSelectKit.lllIllIlI[21] = 0x27 ^ 0x49 ^ (0x35 ^ 0x4E);
        ActionSelectKit.lllIllIlI[22] = 0xE ^ 0x18;
        ActionSelectKit.lllIllIlI[23] = 0x64 ^ 0x73;
        ActionSelectKit.lllIllIlI[24] = 0 + 170 - 50 + 62 ^ 108 + 136 - 128 + 58;
        ActionSelectKit.lllIllIlI[25] = 0x74 ^ 0x6D;
        ActionSelectKit.lllIllIlI[26] = 0x5F ^ 0x45;
        ActionSelectKit.lllIllIlI[27] = 0xF ^ 0x14;
        ActionSelectKit.lllIllIlI[28] = 61 + 42 - -36 + 36 ^ 92 + 32 - 52 + 107;
        ActionSelectKit.lllIllIlI[29] = 0x63 ^ 0x32 ^ (0x2A ^ 0x66);
        ActionSelectKit.lllIllIlI[30] = 0x21 ^ 0x3F;
        ActionSelectKit.lllIllIlI[31] = 0xDD ^ 0xC2;
        ActionSelectKit.lllIllIlI[32] = 0xA2 ^ 0x82;
        ActionSelectKit.lllIllIlI[33] = 0x23 ^ 2;
        ActionSelectKit.lllIllIlI[34] = 0x2E ^ 0xC;
        ActionSelectKit.lllIllIlI[35] = 0x68 ^ 0x2C ^ (0x6E ^ 9);
        ActionSelectKit.lllIllIlI[36] = 0x4B ^ 0x6F;
        ActionSelectKit.lllIllIlI[37] = 88 + 18 - -38 + 10 ^ 4 + 163 - 153 + 177;
        ActionSelectKit.lllIllIlI[38] = 0xA9 ^ 0x8F;
    }

    private static boolean lIlllIlIIII(int n, int n2) {
        return n < n2;
    }

    private static void lIllIllIIll() {
        lllIIllII = new String[lllIllIlI[38]];
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[0]] = ActionSelectKit.lIllIIIIIlI("LyIhDyUmIzlYOS4lOVh4", "GQJvR");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[1]] = ActionSelectKit.lIllIIIIIlI("ODE7Hx0xMCNIATk2I0g=", "PBPfj");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[2]] = ActionSelectKit.lIllIIIIIll("vgfGDyizwJ/VAgNcHh2Ain3NcZChBicBzHlh2XkjS3w=", "GfoIR");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[3]] = ActionSelectKit.lIllIIIIIll("nUvUrWx3V6DT/lBAr8PYvMZN0fQohX6wHiNRjIiX5yg=", "COjvy");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[4]] = ActionSelectKit.lIllIIIIIll("Ridbzh2hkvF5bWZEgQPiUHyURS2LNJ5I+umkkX0qPMk=", "XnIRM");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[5]] = ActionSelectKit.lIllIIIlIlI("H1NvGpLrPKSu7US3ZQOJxkKqSwZv5K9l", "WZPxf");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[6]] = ActionSelectKit.lIllIIIlIlI("A96KV5N/0P0=", "VaruB");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[7]] = ActionSelectKit.lIllIIIIIlI("BzIFGBAWMhgRHwEk", "uWutq");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[8]] = ActionSelectKit.lIllIIIIIll("KK03kLcTf/9yjOwfonywGRvWNzj/TMao", "SOkfi");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[9]] = ActionSelectKit.lIllIIIlIlI("croexzoqWIA=", "bTjEk");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[10]] = ActionSelectKit.lIllIIIIIll("/jWADhMLS2Y8O4oBDcCRl29a79hpiSkf", "OiUnc");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[11]] = ActionSelectKit.lIllIIIIIlI("Dh8OPDkHHhZrJQ8YFmtk", "fleEN");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[12]] = ActionSelectKit.lIllIIIIIll("f2UVcc12zlRun2lRXPtQPg==", "pEOdV");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[13]] = ActionSelectKit.lIllIIIIIlI("ZAECOiE7Bjg9LSwtFCIlLBdWCQ==", "XrgVD");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[14]] = ActionSelectKit.lIllIIIlIlI("EtRcTnOs49E=", "KcWbm");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[15]] = ActionSelectKit.lIllIIIIIlI("OzAHDRIqMBoEHT0mWQ8cFiUSEx4gJgQIHCc=", "IUwas");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[16]] = ActionSelectKit.lIllIIIlIlI("3sLpDVVXnmWGLiCQCBvhNozfKIMi04BY", "rnHhA");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[17]] = ActionSelectKit.lIllIIIIIlI("fw==", "Apoml");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[18]] = ActionSelectKit.lIllIIIIIll("45DZHdfuw9ipUGQwSQnzANpVEHohfxAh14QfDOk/LWM=", "hbroq");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[19]] = ActionSelectKit.lIllIIIlIlI("O+oaODh6RG9RtE7CINBc+pDDMGLq7Jdw", "mnMAH");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[20]] = ActionSelectKit.lIllIIIIIll("We3XNjI3qoU=", "LwPsf");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[21]] = ActionSelectKit.lIllIIIIIll("U2SFWh2nd07wuSottqp/MxTG3Mmnwp3y", "xHEAX");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[22]] = ActionSelectKit.lIllIIIlIlI("dEZBXIMLksL2f0Zp84lT6QKkOIKYiwaS", "erhgR");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[23]] = ActionSelectKit.lIllIIIlIlI("9RofLagDgTc=", "lYiOX");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[24]] = ActionSelectKit.lIllIIIIIll("Bdv4xccvnuzWG0/9CNn7qOpo/OCDYV+t", "cpeOZ");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[25]] = ActionSelectKit.lIllIIIIIll("Vyd51kpiQHZa8WPLEjH5hktb1AYN1Mw7", "mcevD");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[26]] = ActionSelectKit.lIllIIIIIlI("SA==", "vyQJe");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[27]] = ActionSelectKit.lIllIIIIIlI("AxABOTESEBwwPgUGXzclCBAV", "quqUP");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[28]] = ActionSelectKit.lIllIIIlIlI("cdDxAsyQuP/28YcH+/6vuAA+l9eG6RtK", "KgXyp");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[29]] = ActionSelectKit.lIllIIIIIlI("aA==", "VisgP");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[30]] = ActionSelectKit.lIllIIIIIlI("PzI0ISAuMikoLzkkaj4kITInOQ==", "MWDMA");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[31]] = ActionSelectKit.lIllIIIIIll("EhSn9stjAgBgszTKeyPPzNLPEOy2IBJp", "buuHH");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[32]] = ActionSelectKit.lIllIIIIIll("f6ahDGNq1+A=", "YGAvS");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[33]] = ActionSelectKit.lIllIIIlIlI("jYDuPiQN6GACnB82AcWePrfUs6YCxyga", "kIovF");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[34]] = ActionSelectKit.lIllIIIIIll("az+oH1/VdKc=", "UHfgP");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[35]] = ActionSelectKit.lIllIIIlIlI("G5CrYxmAjnGYbmims1WpY5RCtjIIrwG9", "sZTGM");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[36]] = ActionSelectKit.lIllIIIIIlI("Rw==", "yFwWn");
        ActionSelectKit.lllIIllII[ActionSelectKit.lllIllIlI[37]] = ActionSelectKit.lIllIIIIIll("F+wd8B7uZKkWaxEg9/rN6g7NEFX8F2Dc", "Ocxrn");
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        if (ActionSelectKit.lIlllIIIlll(fileConfiguration.isConfigurationSection(lllIIllII[lllIllIlI[7]]) ? 1 : 0)) {
            Iterator<Kit> iterator = this.plugin.getKitsManager().getKits().values().iterator();
            while (ActionSelectKit.lIlllIIIlll(iterator.hasNext() ? 1 : 0)) {
                Kit kit = iterator.next();
                if (ActionSelectKit.lIlllIIlIlI(hData.getString(DataType.KIT)) && ActionSelectKit.lIlllIIIlll(hData.getString(DataType.KIT).equalsIgnoreCase(kit.getName()) ? 1 : 0)) {
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[8]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[9]])), fileConfiguration.getString(lllIIllII[lllIllIlI[10]]));
                }
                if (ActionSelectKit.lIlllIIIlll(kit.isPermission() ? 1 : 0) && ActionSelectKit.lIlllIIlIII(player.hasPermission(lllIIllII[lllIllIlI[11]]) ? 1 : 0) && ActionSelectKit.lIlllIIlIII(player.hasPermission(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[12]]).append(kit.getName().toLowerCase()))) ? 1 : 0)) {
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[13]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[14]])), fileConfiguration.getString(lllIIllII[lllIllIlI[15]]));
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[16]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[17]])), fileConfiguration.getString(lllIIllII[lllIllIlI[18]]));
                    "".length();
                    if (-" ".length() <= ((0x3B ^ 0x33) & ~(0x26 ^ 0x2E))) continue;
                    return null;
                }
                if (ActionSelectKit.lIlllIIIlll(kit.isFree() ? 1 : 0)) {
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[19]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[20]])), fileConfiguration.getString(lllIIllII[lllIllIlI[21]]));
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[22]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[23]])), fileConfiguration.getString(lllIIllII[lllIllIlI[24]]));
                    "".length();
                    if (-" ".length() == (0x3A ^ 0x3E)) {
                        return null;
                    }
                } else if (ActionSelectKit.lIlllIIIlll(hData.getList(DataType.PURCHASED_KITS).contains(kit.getName()) ? 1 : 0)) {
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[25]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[26]])), fileConfiguration.getString(lllIIllII[lllIllIlI[27]]));
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[28]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[29]])), fileConfiguration.getString(lllIIllII[lllIllIlI[30]]));
                    "".length();
                    if ("   ".length() < 0) {
                        return null;
                    }
                } else {
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[31]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[32]])), fileConfiguration.getString(lllIIllII[lllIllIlI[33]]).replace(lllIIllII[lllIllIlI[34]], String.valueOf(kit.getPrice())));
                    string = string.replace(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[35]]).append(kit.getName().toLowerCase()).append(lllIIllII[lllIllIlI[36]])), fileConfiguration.getString(lllIIllII[lllIllIlI[37]]));
                }
                "".length();
                if (((0x3D ^ 0x36 ^ (0xB9 ^ 0x82)) & (0xC3 ^ 0x90 ^ (0xDF ^ 0xBC) ^ -" ".length())) <= 0) continue;
                return null;
            }
        }
        return string;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Kit kit = this.plugin.getKitsManager().getKit(string);
        if (ActionSelectKit.lIlllIIIlll(kit.isPermission() ? 1 : 0) && ActionSelectKit.lIlllIIlIII(player.hasPermission(lllIIllII[lllIllIlI[0]]) ? 1 : 0) && ActionSelectKit.lIlllIIlIII(player.hasPermission(String.valueOf(new StringBuilder().append(lllIIllII[lllIllIlI[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIllII[lllIllIlI[2]])));
            return lllIllIlI[0];
        }
        if (ActionSelectKit.lIlllIIlIII(kit.isFree() ? 1 : 0) && ActionSelectKit.lIlllIIlIII(hData.getList(DataType.PURCHASED_KITS).contains(kit.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIllII[lllIllIlI[3]])));
            return lllIllIlI[0];
        }
        if (ActionSelectKit.lIlllIIlIlI(hData.getString(DataType.KIT)) && ActionSelectKit.lIlllIIIlll(hData.getString(DataType.KIT).equalsIgnoreCase(kit.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIllII[lllIllIlI[4]])));
            return lllIllIlI[0];
        }
        hData.setString(DataType.KIT, kit.getName());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lllIIllII[lllIllIlI[5]]).replace(lllIIllII[lllIllIlI[6]], kit.getName())));
        return lllIllIlI[1];
    }

    private static boolean lIlllIIlIII(int n) {
        return n == 0;
    }

    private static String lIllIIIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIllIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ActionSelectKit.lIllIlllllI();
        ActionSelectKit.lIllIllIIll();
    }

    private static String lIllIIIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIllIIIIIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIllIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIllIlI[0];
        while (ActionSelectKit.lIlllIlIIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

