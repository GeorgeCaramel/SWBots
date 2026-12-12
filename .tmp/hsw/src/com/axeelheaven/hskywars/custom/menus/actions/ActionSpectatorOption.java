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
import com.axeelheaven.hskywars.listeners.SpectatorListener;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionSpectatorOption
implements MenuActionInterface {
    private /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIIIlII;
    private static final /* synthetic */ String[] lllIIIII;

    private static boolean lIllIIlIlI(int n) {
        return n != 0;
    }

    private static boolean lIllIIllIl(int n) {
        return n == 0;
    }

    public ActionSpectatorOption(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        String string3;
        String string4;
        String string5;
        Object object;
        HData hData = this.plugin.getGameManager().getData(player);
        String string6 = lllIIIII[lIIIIIlII[2]];
        if (ActionSpectatorOption.lIllIIlllI(hData.getInteger(DataType.SPECTATOR_SPEED), lIIIIIlII[1])) {
            object = lllIIIII[lIIIIIlII[5]];
            "".length();
            if (" ".length() == 0) {
                return null;
            }
        } else {
            object = hData.getInteger(DataType.SPECTATOR_SPEED);
        }
        String string7 = string.replace(string6, String.valueOf(object));
        String string8 = lllIIIII[lIIIIIlII[6]];
        if (ActionSpectatorOption.lIllIIlIlI(hData.getBoolean(DataType.SPECTATOR_FLY) ? 1 : 0)) {
            string5 = menuInterface.getConfig().getString(lllIIIII[lIIIIIlII[7]]);
            "".length();
            if ("  ".length() != "  ".length()) {
                return null;
            }
        } else {
            string5 = menuInterface.getConfig().getString(lllIIIII[lIIIIIlII[8]]);
        }
        String string9 = string7.replace(string8, string5);
        String string10 = lllIIIII[lIIIIIlII[9]];
        if (ActionSpectatorOption.lIllIIlIlI(hData.getBoolean(DataType.SPECTATOR_VIEW) ? 1 : 0)) {
            string4 = menuInterface.getConfig().getString(lllIIIII[lIIIIIlII[10]]);
            "".length();
            if (" ".length() < 0) {
                return null;
            }
        } else {
            string4 = menuInterface.getConfig().getString(lllIIIII[lIIIIIlII[11]]);
        }
        String string11 = string9.replace(string10, string4);
        String string12 = lllIIIII[lIIIIIlII[12]];
        if (ActionSpectatorOption.lIllIIlIlI(hData.getBoolean(DataType.SPECTATOR_FIRSTPERSON) ? 1 : 0)) {
            string3 = menuInterface.getConfig().getString(lllIIIII[lIIIIIlII[13]]);
            "".length();
            if (" ".length() > " ".length()) {
                return null;
            }
        } else {
            string3 = menuInterface.getConfig().getString(lllIIIII[lIIIIIlII[14]]);
        }
        return string11.replace(string12, string3);
    }

    private static void lIllIIlIIl() {
        lIIIIIlII = new int[16];
        ActionSpectatorOption.lIIIIIlII[0] = (0xDF ^ 0x9D ^ (0x45 ^ 0x3C)) & (0xEA ^ 0xC1 ^ (0x8E ^ 0x9E) ^ -" ".length());
        ActionSpectatorOption.lIIIIIlII[1] = " ".length();
        ActionSpectatorOption.lIIIIIlII[2] = 0x1C ^ 0x18;
        ActionSpectatorOption.lIIIIIlII[3] = "  ".length();
        ActionSpectatorOption.lIIIIIlII[4] = "   ".length();
        ActionSpectatorOption.lIIIIIlII[5] = 151 + 92 - 108 + 31 ^ 159 + 124 - 158 + 38;
        ActionSpectatorOption.lIIIIIlII[6] = 11 + 107 - -7 + 31 ^ 73 + 141 - 119 + 59;
        ActionSpectatorOption.lIIIIIlII[7] = 0x27 ^ 0x42 ^ (0xD8 ^ 0xBA);
        ActionSpectatorOption.lIIIIIlII[8] = 107 + 22 - 55 + 81 ^ 73 + 42 - 65 + 97;
        ActionSpectatorOption.lIIIIIlII[9] = 19 + 25 - -6 + 114 ^ 162 + 63 - 197 + 145;
        ActionSpectatorOption.lIIIIIlII[10] = 0xB4 ^ 0xBE;
        ActionSpectatorOption.lIIIIIlII[11] = 0x8E ^ 0x85;
        ActionSpectatorOption.lIIIIIlII[12] = 0xAC ^ 0xA0;
        ActionSpectatorOption.lIIIIIlII[13] = 0x72 ^ 0x7F;
        ActionSpectatorOption.lIIIIIlII[14] = 0x48 ^ 0x7F ^ (0x2A ^ 0x13);
        ActionSpectatorOption.lIIIIIlII[15] = 0x6E ^ 0x61;
    }

    private static void lIIlIllIIl() {
        lllIIIII = new String[lIIIIIlII[15]];
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[0]] = ActionSpectatorOption.lIIlIIlIlI("tdWg5vTVn6Q=", "pjbJr");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[1]] = ActionSpectatorOption.lIIlIIllII("Pxoy", "YvKjI");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[3]] = ActionSpectatorOption.lIIlIIllII("JissIh0jMiw2Ng==", "PBIUB");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[4]] = ActionSpectatorOption.lIIlIIlIlI("Wk0j18U71sVIEyGtDbBC3g==", "FISlW");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[2]] = ActionSpectatorOption.lIIlIIlllI("XA/4FQN1uvWfdMjbD6QC+Ysf6xO/WIyR", "wKIhc");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[5]] = ActionSpectatorOption.lIIlIIllII("CQMMODIhEg==", "MfjYG");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[6]] = ActionSpectatorOption.lIIlIIlllI("Tx+ZifUVymt6XsONVk7xsg==", "nzqSJ");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[7]] = ActionSpectatorOption.lIIlIIlllI("uuyjRD2qpmYBU9ubbe5S6YXQPIlkgPnn", "SgpnX");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[8]] = ActionSpectatorOption.lIIlIIllII("HicRAwsPJwwKBBhsBwMTMyYIHAsOLgQL", "lBaoj");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[9]] = ActionSpectatorOption.lIIlIIlllI("1pRein3ByJ5A4k3bD5BG+sssakmbsCdpzXSC3LaJc+M=", "lXCcV");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[10]] = ActionSpectatorOption.lIIlIIllII("Cx0FHigaHRgXJw1WAhM9GhAqATkcGwEtLBcZFx4sHQ==", "yxurI");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[11]] = ActionSpectatorOption.lIIlIIlIlI("QwFKwdITWS9dFCDz7Z5K3/0Bxo/a/vMm7X/me7S8t9sEz+L7MTltRQ==", "uibvW");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[12]] = ActionSpectatorOption.lIIlIIlllI("0c8WiJfN9DwK7/1ggm5w9XyzVXucLnJd", "dabFn");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[13]] = ActionSpectatorOption.lIIlIIllII("KiA0CCs7ICkBJCxrIg04KzEbFC8qNisKFT0rJQYmPSE=", "XEDdJ");
        ActionSpectatorOption.lllIIIII[ActionSpectatorOption.lIIIIIlII[14]] = ActionSpectatorOption.lIIlIIlllI("IJc2ntmc9zKxU8KWJPrTUtP3YK/lT+tty87dcrjgZ2+/QBmK1eSctQ==", "YnRFO");
    }

    private static boolean lIllIIlIll(int n, int n2) {
        return n > n2;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        if (ActionSpectatorOption.lIllIIlIlI(string.equalsIgnoreCase(lllIIIII[lIIIIIlII[0]]) ? 1 : 0)) {
            hData.addInteger(DataType.SPECTATOR_SPEED, lIIIIIlII[1]);
            "".length();
            if (ActionSpectatorOption.lIllIIlIll(hData.getInteger(DataType.SPECTATOR_SPEED), lIIIIIlII[2])) {
                hData.setInteger(DataType.SPECTATOR_SPEED, lIIIIIlII[0]);
                "".length();
            }
            SpectatorListener.getInstance().updateSpectator(player);
            "".length();
            if ("  ".length() != "  ".length()) {
                return ((0xEF ^ 0xB1 ^ (0x5A ^ 0x32)) & (18 + 32 - 26 + 104 ^ 10 + 141 - -17 + 14 ^ -" ".length())) != 0;
            }
        } else if (ActionSpectatorOption.lIllIIlIlI(string.equalsIgnoreCase(lllIIIII[lIIIIIlII[1]]) ? 1 : 0)) {
            boolean bl;
            if (ActionSpectatorOption.lIllIIllIl(hData.getBoolean(DataType.SPECTATOR_FLY) ? 1 : 0)) {
                bl = lIIIIIlII[1];
                "".length();
                if (((0x9C ^ 0xAE) & ~(0x85 ^ 0xB7)) != 0) {
                    return ((0x15 ^ 0x1F) & ~(0xAA ^ 0xA0)) != 0;
                }
            } else {
                bl = lIIIIIlII[0];
            }
            hData.setBoolean(DataType.SPECTATOR_FLY, bl);
            "".length();
            SpectatorListener.getInstance().updateSpectator(player);
            "".length();
            if ("   ".length() == 0) {
                return ((0xEA ^ 0x8B) & ~(0xDC ^ 0xBD)) != 0;
            }
        } else if (ActionSpectatorOption.lIllIIlIlI(string.equalsIgnoreCase(lllIIIII[lIIIIIlII[3]]) ? 1 : 0)) {
            boolean bl;
            if (ActionSpectatorOption.lIllIIllIl(hData.getBoolean(DataType.SPECTATOR_VIEW) ? 1 : 0)) {
                bl = lIIIIIlII[1];
                "".length();
                if (((0xD0 ^ 0x82 ^ (9 ^ 0x4A)) & (120 + 22 - 109 + 97 ^ 28 + 128 - 69 + 60 ^ -" ".length())) > (0x63 ^ 0x5D ^ (0x30 ^ 0xA))) {
                    return ((0x1B ^ 0x7E ^ (0x48 ^ 0x30)) & (0x9B ^ 0xBE ^ (0x22 ^ 0x1A) ^ -" ".length())) != 0;
                }
            } else {
                bl = lIIIIIlII[0];
            }
            hData.setBoolean(DataType.SPECTATOR_VIEW, bl);
            "".length();
            SpectatorListener.getInstance().updateSpectator(player);
            "".length();
            if ("  ".length() > (0x1E ^ 0x6F ^ (0x50 ^ 0x25))) {
                return ((102 + 40 - 88 + 175 ^ 15 + 18 - -101 + 53) & (0x5A ^ 7 ^ "   ".length() ^ -" ".length())) != 0;
            }
        } else if (ActionSpectatorOption.lIllIIlIlI(string.equalsIgnoreCase(lllIIIII[lIIIIIlII[4]]) ? 1 : 0)) {
            boolean bl;
            if (ActionSpectatorOption.lIllIIllIl(hData.getBoolean(DataType.SPECTATOR_FIRSTPERSON) ? 1 : 0)) {
                bl = lIIIIIlII[1];
                "".length();
                if (null != null) {
                    return ((0x9C ^ 0x8B) & ~(0x72 ^ 0x65)) != 0;
                }
            } else {
                bl = lIIIIIlII[0];
            }
            hData.setBoolean(DataType.SPECTATOR_FIRSTPERSON, bl);
            "".length();
            SpectatorListener.getInstance().updateSpectator(player);
        }
        return lIIIIIlII[1];
    }

    private static String lIIlIIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIIlII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlIIllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIIlII[0];
        while (ActionSpectatorOption.lIllIIlllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x1A ^ 0x79 ^ (0x14 ^ 0x28)) & (31 + 109 - -57 + 10 ^ 136 + 80 - 212 + 140 ^ -" ".length())) <= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIllIIlllI(int n, int n2) {
        return n < n2;
    }

    static {
        ActionSpectatorOption.lIllIIlIIl();
        ActionSpectatorOption.lIIlIllIIl();
    }

    private static String lIIlIIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIIlII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

