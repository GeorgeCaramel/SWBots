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
import com.axeelheaven.hskywars.options.cages.HCage;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectCage
implements MenuActionInterface {
    private static final /* synthetic */ String[] lIlIIIllI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIlIlIIII;

    private static String lllIllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlIIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<HCage> iterator = this.plugin.getCagesManager().getCages().values().iterator();
        while (ActionSelectCage.llllIlIIII(iterator.hasNext() ? 1 : 0)) {
            String string3;
            HCage hCage = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIlIIIllI[lIlIlIIII[7]]).append(hCage.getName().toLowerCase()).append(lIlIIIllI[lIlIlIIII[8]]));
            if (ActionSelectCage.llllIlIIII(hCage.isPermission() ? 1 : 0) && ActionSelectCage.llllIlIIIl(player.hasPermission(lIlIIIllI[lIlIlIIII[9]]) ? 1 : 0) && ActionSelectCage.llllIlIIIl(player.hasPermission(String.valueOf(new StringBuilder().append(lIlIIIllI[lIlIlIIII[10]]).append(hCage.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lIlIIIllI[lIlIlIIII[11]]);
                "".length();
                if ("   ".length() <= 0) {
                    return null;
                }
            } else if (ActionSelectCage.llllIlIIIl(hCage.isFree() ? 1 : 0) && ActionSelectCage.llllIlIIIl(hData.getList(DataType.PURCHASED_CAGES).contains(hCage.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lIlIIIllI[lIlIlIIII[12]]);
                "".length();
                if (-(71 + 118 - 73 + 22 ^ 31 + 75 - 29 + 65) > 0) {
                    return null;
                }
            } else if (ActionSelectCage.llllIlIIll(hData.getString(DataType.CAGE)) && ActionSelectCage.llllIlIIII(hData.getString(DataType.CAGE).equalsIgnoreCase(hCage.getName()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lIlIIIllI[lIlIlIIII[13]]);
                "".length();
                if (("  ".length() & ("  ".length() ^ -" ".length())) != 0) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(lIlIIIllI[lIlIlIIII[14]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if (" ".length() > 0) continue;
            return null;
        }
        return string;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        HCage hCage = this.plugin.getCagesManager().getCage(string);
        if (ActionSelectCage.llllIlIIII(hCage.isPermission() ? 1 : 0) && ActionSelectCage.llllIlIIIl(player.hasPermission(lIlIIIllI[lIlIlIIII[0]]) ? 1 : 0) && ActionSelectCage.llllIlIIIl(player.hasPermission(String.valueOf(new StringBuilder().append(lIlIIIllI[lIlIlIIII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIIllI[lIlIlIIII[2]])));
            return lIlIlIIII[0];
        }
        if (ActionSelectCage.llllIlIIIl(hCage.isFree() ? 1 : 0) && ActionSelectCage.llllIlIIIl(hData.getList(DataType.PURCHASED_CAGES).contains(hCage.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIIllI[lIlIlIIII[3]])));
            return lIlIlIIII[0];
        }
        if (ActionSelectCage.llllIlIIll(hData.getString(DataType.CAGE)) && ActionSelectCage.llllIlIIII(hData.getString(DataType.CAGE).equalsIgnoreCase(hCage.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIIllI[lIlIlIIII[4]])));
            return lIlIlIIII[0];
        }
        hData.setString(DataType.CAGE, hCage.getName());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIIllI[lIlIlIIII[5]]).replace(lIlIIIllI[lIlIlIIII[6]], hCage.getName())));
        return lIlIlIIII[1];
    }

    private static void lllIlllIll() {
        lIlIIIllI = new String[lIlIlIIII[15]];
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[0]] = ActionSelectCage.lllIlIlIII("ISo9HRUoKyVKASg+MxdMYw==", "IYVdb");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[1]] = ActionSelectCage.lllIlIlIIl("Cpn5pajSQgZ96/2p2D5PiQ==", "gNvaO");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[2]] = ActionSelectCage.lllIlIlIIl("mA068+C99QYuYjYNjIEij6rrI5smjb6z71Sj8PAXB12dGYQqHJWAjg==", "nDpMu");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[3]] = ActionSelectCage.lllIlIlIII("NCopPyw+KiliLjgoP2IjNhAqOT86Jzs/KD0=", "YOZLM");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[4]] = ActionSelectCage.lllIlIlIIl("pLHeWi44cXbfEm4FvyiuWPpWmLmPlfe22wfggDAK9/I=", "TeckY");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[5]] = ActionSelectCage.lllIlIlIII("GBM8KxISEzx2EBQRKnYAEBoqOwcQEg==", "uvOXs");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[6]] = ActionSelectCage.lllIllIIII("IzaHtQ3yNqI=", "TPeMh");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[7]] = ActionSelectCage.lllIlIlIII("XSAAAic+MAQJJwI3Pg==", "aCaeB");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[8]] = ActionSelectCage.lllIlIlIII("HTEyGBAnfA==", "BBFyd");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[9]] = ActionSelectCage.lllIlIlIII("BSk6NQIMKCJiFgw9ND9bRw==", "mZQLu");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[10]] = ActionSelectCage.lllIlIlIII("MDoqFiE5OzJBNTkuJBx4", "XIAoV");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[11]] = ActionSelectCage.lllIlIlIIl("vltXFYGWzvIgcDjRsyGoJkEMWSS44aiP", "oIrxd");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[12]] = ActionSelectCage.lllIllIIII("riyBFTxUmV2xq4gzOqdnVixmzWH6kW4GKkjKqyG4IYM=", "ezoQA");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[13]] = ActionSelectCage.lllIllIIII("PNyR6KiYEbHD6sMYbj+bBjWOy4E1MOsc", "yvVSw");
        ActionSelectCage.lIlIIIllI[ActionSelectCage.lIlIlIIII[14]] = ActionSelectCage.lllIlIlIII("MSAKCQcgIBcACDdrCQAKJiYO", "CEzef");
    }

    private static boolean llllIlIIII(int n) {
        return n != 0;
    }

    static {
        ActionSelectCage.llllIIlllI();
        ActionSelectCage.lllIlllIll();
    }

    private static boolean llllIlIlll(int n, int n2) {
        return n < n2;
    }

    private static void llllIIlllI() {
        lIlIlIIII = new int[16];
        ActionSelectCage.lIlIlIIII[0] = (0xA1 ^ 0x84) & ~(0x78 ^ 0x5D);
        ActionSelectCage.lIlIlIIII[1] = " ".length();
        ActionSelectCage.lIlIlIIII[2] = "  ".length();
        ActionSelectCage.lIlIlIIII[3] = "   ".length();
        ActionSelectCage.lIlIlIIII[4] = 0x7E ^ 0x5A ^ (0xB7 ^ 0x97);
        ActionSelectCage.lIlIlIIII[5] = 129 + 108 - 102 + 36 ^ 22 + 14 - -89 + 49;
        ActionSelectCage.lIlIlIIII[6] = 150 + 27 - 22 + 13 ^ 84 + 29 - -4 + 57;
        ActionSelectCage.lIlIlIIII[7] = 0xC3 ^ 0xC4;
        ActionSelectCage.lIlIlIIII[8] = 0x27 ^ 0xA ^ (0x35 ^ 0x10);
        ActionSelectCage.lIlIlIIII[9] = 0xA0 ^ 0xA9;
        ActionSelectCage.lIlIlIIII[10] = 106 + 87 - 124 + 71 ^ 44 + 47 - 62 + 105;
        ActionSelectCage.lIlIlIIII[11] = 0x6C ^ 0x67;
        ActionSelectCage.lIlIlIIII[12] = 0x5D ^ 0x75 ^ (0x33 ^ 0x17);
        ActionSelectCage.lIlIlIIII[13] = 0xDE ^ 0xBA ^ (0x1C ^ 0x75);
        ActionSelectCage.lIlIlIIII[14] = 0x6C ^ 0x62;
        ActionSelectCage.lIlIlIIII[15] = 0x36 ^ 0x39;
    }

    private static boolean llllIlIIll(Object object) {
        return object != null;
    }

    private static boolean llllIlIIIl(int n) {
        return n == 0;
    }

    private static String lllIlIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lllIlIlIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlIIII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlIIII[0];
        while (ActionSelectCage.llllIlIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x49 ^ 0x4D) == (0x9E ^ 0x9A)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public ActionSelectCage(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }
}

