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
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuyKillEffect
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIIIlII;
    private static final /* synthetic */ String[] lIllIlIII;

    private static String lIIIIlIIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIlIIIIlIl(int n) {
        return n < 0;
    }

    private static int lIIlIIIIIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    public ActionBuyKillEffect(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIIlIIIIIII() {
        lIllIlIII = new String[llIIIIlII[18]];
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[0]] = ActionBuyKillEffect.lIIIIlIIlIl("LTQKKBQkNRJ/CCwrDTQFIyICJRBrbQ==", "EGaQc");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[1]] = ActionBuyKillEffect.lIIIIlIIllI("ORRiOGe9fOq41CpifR/EnKyYeaJCkixa", "wNmRt");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[2]] = ActionBuyKillEffect.lIIIIlIlIII("+BLzDC5KkIGvwQ/7K4QOGser2qBJbGRmCW621f0cFfM/84iS/x5zOw==", "EwbTK");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[3]] = ActionBuyKillEffect.lIIIIlIlIII("hivAdNmILylpJ8+rxYNM4PVKpczUvPf8w+UjrW9Ic9Y=", "FmkOh");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[4]] = ActionBuyKillEffect.lIIIIlIlIII("kM+kxI5wtydcnY3zQq7iBW2Ez+nZbAXYvPsQec3Db6x5zCzVQadhDg==", "tIRyV");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[5]] = ActionBuyKillEffect.lIIIIlIIlIl("LjU1ACwkNTVdJio8KhYrJTUlB2MzIi8QKA==", "CPFsM");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[6]] = ActionBuyKillEffect.lIIIIlIIllI("a8ZXjO4eDUc=", "VKWZX");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[7]] = ActionBuyKillEffect.lIIIIlIIllI("UrTNHZgmAjinaZKgjooefkw9pedxO20d", "xMARg");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[8]] = ActionBuyKillEffect.lIIIIlIIlIl("Zg8hIw0/Ai4qAi5a", "ZdHOa");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[9]] = ActionBuyKillEffect.lIIIIlIlIII("GjTHjocmABVSq1kN51lPe5gbZbRtedQN", "lozEr");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[10]] = ActionBuyKillEffect.lIIIIlIIllI("JWgPNkYB/l4=", "DxNoL");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[11]] = ActionBuyKillEffect.lIIIIlIIllI("XKYinKiSSvhZTCuzet+IU3jwENBht0y6", "jFmpu");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[12]] = ActionBuyKillEffect.lIIIIlIIllI("KRZ5w8zj757AV19JCEGuZQtO+yt7kygF", "iIfss");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[13]] = ActionBuyKillEffect.lIIIIlIIllI("gD7EQyGgxCp+8Vh+c/VmGaQu+BUiMJom", "wlBEI");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[14]] = ActionBuyKillEffect.lIIIIlIlIII("E6R5JlLSG2dS6J6xZgARIwGH4sP6gZWS", "QptJP");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[15]] = ActionBuyKillEffect.lIIIIlIIlIl("GDw1LjUJPCgnOh53KycxDg==", "jYEBT");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[16]] = ActionBuyKillEffect.lIIIIlIlIII("Bwh4LxWWlvPSY9K2bPzYJA==", "szPug");
        ActionBuyKillEffect.lIllIlIII[ActionBuyKillEffect.llIIIIlII[17]] = ActionBuyKillEffect.lIIIIlIIlIl("IR0mLjMwHTsnPCdWNDcr", "SxVBR");
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<KillEffect> iterator = this.plugin.getKillEffectManager().getKillEffects().values().iterator();
        while (ActionBuyKillEffect.lIIlIIIIIll(iterator.hasNext() ? 1 : 0)) {
            String string3;
            KillEffect killEffect = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIllIlIII[llIIIIlII[9]]).append(killEffect.getType().toLowerCase()).append(lIllIlIII[llIIIIlII[10]]));
            if (ActionBuyKillEffect.lIIlIIIIIll(killEffect.isPermission() ? 1 : 0) && ActionBuyKillEffect.lIIlIIIIlII(player.hasPermission(lIllIlIII[llIIIIlII[11]]) ? 1 : 0) && ActionBuyKillEffect.lIIlIIIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIllIlIII[llIIIIlII[12]]).append(killEffect.getType().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIllIlIII[llIIIIlII[13]]);
                "".length();
                if ("   ".length() == 0) {
                    return null;
                }
            } else if (ActionBuyKillEffect.lIIlIIIIIll(hData.getList(DataType.PURCHASED_KILLEFFECTS).contains(killEffect.getType()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIllIlIII[llIIIIlII[14]]);
                "".length();
                if (" ".length() >= "  ".length()) {
                    return null;
                }
            } else if (ActionBuyKillEffect.lIIlIIIIlIl(ActionBuyKillEffect.lIIlIIIIllI(hData.getEconomy().getCoins(), killEffect.getPrice()))) {
                string3 = menuInterface.getConfig().getString(lIllIlIII[llIIIIlII[15]]).replace(lIllIlIII[llIIIIlII[16]], String.valueOf((double)killEffect.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(lIllIlIII[llIIIIlII[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ("   ".length() == "   ".length()) continue;
            return null;
        }
        return string;
    }

    private static String lIIIIlIlIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIIIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static int lIIlIIIIllI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static String lIIIIlIIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIIlII[0];
        while (ActionBuyKillEffect.lIIlIIIIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIlIIIIlll(int n, int n2) {
        return n < n2;
    }

    private static void lIIlIIIIIIl() {
        llIIIIlII = new int[19];
        ActionBuyKillEffect.llIIIIlII[0] = (0x36 ^ 0x10) & ~(0x21 ^ 7);
        ActionBuyKillEffect.llIIIIlII[1] = " ".length();
        ActionBuyKillEffect.llIIIIlII[2] = "  ".length();
        ActionBuyKillEffect.llIIIIlII[3] = "   ".length();
        ActionBuyKillEffect.llIIIIlII[4] = 0xB2 ^ 0x9B ^ (0x47 ^ 0x6A);
        ActionBuyKillEffect.llIIIIlII[5] = 0x52 ^ 0x2A ^ (0x14 ^ 0x69);
        ActionBuyKillEffect.llIIIIlII[6] = 50 + 124 - 91 + 80 ^ 89 + 57 - 0 + 19;
        ActionBuyKillEffect.llIIIIlII[7] = 0x3A ^ 0x3D;
        ActionBuyKillEffect.llIIIIlII[8] = 143 + 93 - 103 + 26 ^ 62 + 83 - 7 + 13;
        ActionBuyKillEffect.llIIIIlII[9] = 75 + 111 - 73 + 34 ^ 134 + 77 - 128 + 71;
        ActionBuyKillEffect.llIIIIlII[10] = 122 + 101 - 105 + 16 ^ 56 + 116 - 114 + 82;
        ActionBuyKillEffect.llIIIIlII[11] = 0x15 ^ 0x35 ^ (0x2F ^ 4);
        ActionBuyKillEffect.llIIIIlII[12] = 0xAA ^ 0x97 ^ (0x5A ^ 0x6B);
        ActionBuyKillEffect.llIIIIlII[13] = 0xB1 ^ 0xBC;
        ActionBuyKillEffect.llIIIIlII[14] = 0xA7 ^ 0xA9;
        ActionBuyKillEffect.llIIIIlII[15] = 0 + 76 - 64 + 136 ^ 33 + 87 - 81 + 116;
        ActionBuyKillEffect.llIIIIlII[16] = 0x46 ^ 6 ^ (0x60 ^ 0x30);
        ActionBuyKillEffect.llIIIIlII[17] = 0xAA ^ 0x91 ^ (0 ^ 0x2A);
        ActionBuyKillEffect.llIIIIlII[18] = 0xA3 ^ 0xB1;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        KillEffect killEffect = this.plugin.getKillEffectManager().getKillEffect(string);
        if (ActionBuyKillEffect.lIIlIIIIIll(killEffect.isPermission() ? 1 : 0) && ActionBuyKillEffect.lIIlIIIIlII(player.hasPermission(lIllIlIII[llIIIIlII[0]]) ? 1 : 0) && ActionBuyKillEffect.lIIlIIIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIllIlIII[llIIIIlII[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIII[llIIIIlII[2]])));
            return llIIIIlII[0];
        }
        if (ActionBuyKillEffect.lIIlIIIIIll(killEffect.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIII[llIIIIlII[3]])));
            return llIIIIlII[0];
        }
        if (ActionBuyKillEffect.lIIlIIIIIll(hData.getList(DataType.PURCHASED_KILLEFFECTS).contains(killEffect.getType()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIII[llIIIIlII[4]])));
            return llIIIIlII[0];
        }
        if (ActionBuyKillEffect.lIIlIIIIlIl(ActionBuyKillEffect.lIIlIIIIIlI(hData.getEconomy().getCoins(), killEffect.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIII[llIIIIlII[5]]).replace(lIllIlIII[llIIIIlII[6]], String.valueOf(killEffect.getPrice()))));
            return llIIIIlII[0];
        }
        hData.getEconomy().removeCoins(killEffect.getPrice());
        hData.getList(DataType.PURCHASED_KILLEFFECTS).add(killEffect.getType());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIII[llIIIIlII[7]]).replace(lIllIlIII[llIIIIlII[8]], killEffect.getName())));
        return llIIIIlII[1];
    }

    private static boolean lIIlIIIIlII(int n) {
        return n == 0;
    }

    private static boolean lIIlIIIIIll(int n) {
        return n != 0;
    }

    static {
        ActionBuyKillEffect.lIIlIIIIIIl();
        ActionBuyKillEffect.lIIlIIIIIII();
    }
}

