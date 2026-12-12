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
import com.axeelheaven.hskywars.options.balloons.Balloon;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyBalloon
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIIllIlI;
    private static final /* synthetic */ String[] lIIIIlIlll;

    private static String llIIlIlIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIlIlIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIllIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIllIIlll(int n, int n2) {
        return n < n2;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Balloon balloon = this.plugin.getBalloonManager().getBalloon(string);
        if (ActionBuyBalloon.llIIllIIIll(balloon.isPermission() ? 1 : 0) && ActionBuyBalloon.llIIllIIlII(player.hasPermission(lIIIIlIlll[lIIIIllIlI[0]]) ? 1 : 0) && ActionBuyBalloon.llIIllIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIIIIlIlll[lIIIIllIlI[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIlll[lIIIIllIlI[2]])));
            return lIIIIllIlI[0];
        }
        if (ActionBuyBalloon.llIIllIIIll(balloon.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIlll[lIIIIllIlI[3]])));
            return lIIIIllIlI[0];
        }
        if (ActionBuyBalloon.llIIllIIIll(hData.getList(DataType.PURCHASED_BALLOONS).contains(balloon.getName()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIlll[lIIIIllIlI[4]])));
            return lIIIIllIlI[0];
        }
        if (ActionBuyBalloon.llIIllIIlIl(ActionBuyBalloon.llIIllIIIlI(hData.getEconomy().getCoins(), balloon.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIlll[lIIIIllIlI[5]]).replace(lIIIIlIlll[lIIIIllIlI[6]], String.valueOf(balloon.getPrice()))));
            return lIIIIllIlI[0];
        }
        hData.getEconomy().removeCoins(balloon.getPrice());
        hData.getList(DataType.PURCHASED_BALLOONS).add(balloon.getName());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIlll[lIIIIllIlI[7]]).replace(lIIIIlIlll[lIIIIllIlI[8]], balloon.getName())));
        return lIIIIllIlI[1];
    }

    public ActionBuyBalloon(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void llIIlIlllII() {
        lIIIIlIlll = new String[lIIIIllIlI[18]];
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[0]] = ActionBuyBalloon.llIIlIlIIll("Axd3jCgXMrjlAOBuKVrXjM8KBJ2s9MxM", "JUGYY");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[1]] = ActionBuyBalloon.llIIlIlIlIl("UctOsEZxtTX77hNaA71RcPPb66j4IFUR", "UMAJR");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[2]] = ActionBuyBalloon.llIIlIlIIll("EsYrc9ajbbt7Dm6xkJ2Znm6u4Bj7S/hyZ5wq3+01gcgb+5kA+Jrizg==", "grzjd");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[3]] = ActionBuyBalloon.llIIlIlIIll("C69LzBFzDZfv1wZ0V2KnUH0aZoG2lJd6x5ZifKP75Fs=", "nhumI");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[4]] = ActionBuyBalloon.llIIlIllIII("NRAKOws/EApmCDkZFScFNlsYJBg9FB0xNSgACysCOQYcLA==", "XuyHj");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[5]] = ActionBuyBalloon.llIIlIllIII("GycFJxIRJwV6ERcuGjscGGwGJhoVJw==", "vBvTs");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[6]] = ActionBuyBalloon.llIIlIlIlIl("IT1jhod6uSA=", "Ecwnq");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[7]] = ActionBuyBalloon.llIIlIllIII("IysmITUpKyZ8Ni8iOT07IGA3Jy0=", "NNURT");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[8]] = ActionBuyBalloon.llIIlIllIII("RgYNLzQVCwJ9", "zdlCX");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[9]] = ActionBuyBalloon.llIIlIlIlIl("yRV8h3A8+3ACUEwbfZOVbg==", "aafOI");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[10]] = ActionBuyBalloon.llIIlIllIII("JTwYKDEfcQ==", "zOlIE");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[11]] = ActionBuyBalloon.llIIlIlIIll("wPPwK3B9FUoptmO7F1ZLB3JZ7VJS+VQu", "RQHXu");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[12]] = ActionBuyBalloon.llIIlIllIII("HQQsPhQUBTRpARQbKygMGwRp", "uwGGc");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[13]] = ActionBuyBalloon.llIIlIlIIll("ifWXGB5D/Own7efnfgss52PdJc6v1Hjd", "abcAz");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[14]] = ActionBuyBalloon.llIIlIlIlIl("h19U1rZJIZ6zkLIbphCTobmvVv617hey", "CMXOK");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[15]] = ActionBuyBalloon.llIIlIlIlIl("Vd7Wxfy8I+vb8ichPB/A6TcWC+7g54HB", "yHVGz");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[16]] = ActionBuyBalloon.llIIlIllIII("ZDsHIR0sOFY=", "XKhHs");
        ActionBuyBalloon.lIIIIlIlll[ActionBuyBalloon.lIIIIllIlI[17]] = ActionBuyBalloon.llIIlIllIII("PiY0CRAvJikAHzhtJhAI", "LCDeq");
    }

    private static boolean llIIllIIlIl(int n) {
        return n < 0;
    }

    private static String llIIlIllIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIllIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIllIlI[0];
        while (ActionBuyBalloon.llIIllIIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-(0xB3 ^ 0xB6) < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIllIIlII(int n) {
        return n == 0;
    }

    private static int llIIllIIllI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static int llIIllIIIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static void llIIllIIIII() {
        lIIIIllIlI = new int[19];
        ActionBuyBalloon.lIIIIllIlI[0] = (0x85 ^ 0x91) & ~(0x6C ^ 0x78);
        ActionBuyBalloon.lIIIIllIlI[1] = " ".length();
        ActionBuyBalloon.lIIIIllIlI[2] = "  ".length();
        ActionBuyBalloon.lIIIIllIlI[3] = "   ".length();
        ActionBuyBalloon.lIIIIllIlI[4] = 4 + 21 - -37 + 102 ^ 131 + 36 - 117 + 110;
        ActionBuyBalloon.lIIIIllIlI[5] = 0xA4 ^ 0xA1;
        ActionBuyBalloon.lIIIIllIlI[6] = 0xF ^ 9;
        ActionBuyBalloon.lIIIIllIlI[7] = 0x36 ^ 0x31;
        ActionBuyBalloon.lIIIIllIlI[8] = 0x1F ^ 0x17;
        ActionBuyBalloon.lIIIIllIlI[9] = 0x4F ^ 0x73 ^ (0x69 ^ 0x5C);
        ActionBuyBalloon.lIIIIllIlI[10] = 0x84 ^ 0x8E;
        ActionBuyBalloon.lIIIIllIlI[11] = 0xBC ^ 0xB7;
        ActionBuyBalloon.lIIIIllIlI[12] = 154 + 123 - 165 + 60 ^ 38 + 16 - -17 + 89;
        ActionBuyBalloon.lIIIIllIlI[13] = 0x57 ^ 0x5B ^ " ".length();
        ActionBuyBalloon.lIIIIllIlI[14] = 0x39 ^ 0x49 ^ (0x75 ^ 0xB);
        ActionBuyBalloon.lIIIIllIlI[15] = 0x8C ^ 0x83;
        ActionBuyBalloon.lIIIIllIlI[16] = 0x64 ^ 0x74;
        ActionBuyBalloon.lIIIIllIlI[17] = 0x12 ^ 3;
        ActionBuyBalloon.lIIIIllIlI[18] = 0x38 ^ 0x56 ^ (0x63 ^ 0x1F);
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<Balloon> iterator = this.plugin.getBalloonManager().getBalloons().values().iterator();
        while (ActionBuyBalloon.llIIllIIIll(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Balloon balloon = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIIIIlIlll[lIIIIllIlI[9]]).append(balloon.getName().toLowerCase()).append(lIIIIlIlll[lIIIIllIlI[10]]));
            if (ActionBuyBalloon.llIIllIIIll(balloon.isPermission() ? 1 : 0) && ActionBuyBalloon.llIIllIIlII(player.hasPermission(lIIIIlIlll[lIIIIllIlI[11]]) ? 1 : 0) && ActionBuyBalloon.llIIllIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIIIIlIlll[lIIIIllIlI[12]]).append(balloon.getName().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIIIlIlll[lIIIIllIlI[13]]);
                "".length();
                if (-" ".length() > ((0x2E ^ 0x66 ^ (0xC8 ^ 0x97)) & (35 + 111 - 47 + 34 ^ 67 + 122 - 82 + 39 ^ -" ".length()))) {
                    return null;
                }
            } else if (ActionBuyBalloon.llIIllIIIll(hData.getList(DataType.PURCHASED_BALLOONS).contains(balloon.getName()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIIIlIlll[lIIIIllIlI[14]]);
                "".length();
                if (" ".length() == "  ".length()) {
                    return null;
                }
            } else if (ActionBuyBalloon.llIIllIIlIl(ActionBuyBalloon.llIIllIIllI(hData.getEconomy().getCoins(), balloon.getPrice()))) {
                string3 = menuInterface.getConfig().getString(lIIIIlIlll[lIIIIllIlI[15]]).replace(lIIIIlIlll[lIIIIllIlI[16]], String.valueOf((double)balloon.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if (" ".length() == 0) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(lIIIIlIlll[lIIIIllIlI[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ((167 + 62 - 155 + 96 ^ 45 + 15 - -48 + 66) > "   ".length()) continue;
            return null;
        }
        return string;
    }

    private static boolean llIIllIIIll(int n) {
        return n != 0;
    }

    static {
        ActionBuyBalloon.llIIllIIIII();
        ActionBuyBalloon.llIIlIlllII();
    }
}

