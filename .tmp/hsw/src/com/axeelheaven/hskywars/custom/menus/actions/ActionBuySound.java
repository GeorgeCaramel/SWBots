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
import com.axeelheaven.hskywars.options.killsounds.HSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionBuySound
implements MenuActionInterface {
    private static final /* synthetic */ String[] lIIllllIl;
    private static final /* synthetic */ int[] lIllIllIl;
    private final /* synthetic */ HSkyWars plugin;

    static {
        ActionBuySound.lIIIIllIIII();
        ActionBuySound.lllIIlllII();
    }

    private static String llIlllllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllIllIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIllIllIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lllIIIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIllIllIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public ActionBuySound(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<HSound> iterator = this.plugin.getSoundManager().getSounds().values().iterator();
        while (ActionBuySound.lIIIIllIIlI(iterator.hasNext() ? 1 : 0)) {
            String string3;
            HSound hSound = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIIllllIl[lIllIllIl[9]]).append(hSound.getPlaySound().toLowerCase()).append(lIIllllIl[lIllIllIl[10]]));
            if (ActionBuySound.lIIIIllIIlI(hSound.isPermission() ? 1 : 0) && ActionBuySound.lIIIIllIIll(player.hasPermission(lIIllllIl[lIllIllIl[11]]) ? 1 : 0) && ActionBuySound.lIIIIllIIll(player.hasPermission(String.valueOf(new StringBuilder().append(lIIllllIl[lIllIllIl[12]]).append(hSound.getPlaySound().toLowerCase()))) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIllllIl[lIllIllIl[13]]);
                "".length();
                if (" ".length() != " ".length()) {
                    return null;
                }
            } else if (ActionBuySound.lIIIIllIIlI(hData.getList(DataType.PURCHASED_SOUNDS).contains(hSound.getPlaySound()) ? 1 : 0)) {
                string3 = menuInterface.getConfig().getString(lIIllllIl[lIllIllIl[14]]);
                "".length();
                if (" ".length() >= "   ".length()) {
                    return null;
                }
            } else if (ActionBuySound.lIIIIllIlII(ActionBuySound.lIIIIllIlIl(hData.getEconomy().getCoins(), hSound.getPrice()))) {
                string3 = menuInterface.getConfig().getString(lIIllllIl[lIllIllIl[15]]).replace(lIIllllIl[lIllIllIl[16]], String.valueOf((double)hSound.getPrice() - hData.getEconomy().getCoins()));
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                string3 = menuInterface.getConfig().getString(lIIllllIl[lIllIllIl[17]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if ((0x60 ^ 0x64) != 0) continue;
            return null;
        }
        return string;
    }

    private static boolean lIIIIllIlII(int n) {
        return n < 0;
    }

    private static void lIIIIllIIII() {
        lIllIllIl = new int[19];
        ActionBuySound.lIllIllIl[0] = (0x76 ^ 0x60) & ~(0x84 ^ 0x92);
        ActionBuySound.lIllIllIl[1] = " ".length();
        ActionBuySound.lIllIllIl[2] = "  ".length();
        ActionBuySound.lIllIllIl[3] = "   ".length();
        ActionBuySound.lIllIllIl[4] = 0xAE ^ 0xAA;
        ActionBuySound.lIllIllIl[5] = 0x12 ^ 5 ^ (0x9F ^ 0x8D);
        ActionBuySound.lIllIllIl[6] = 0xD9 ^ 0x9E ^ (0xEE ^ 0xAF);
        ActionBuySound.lIllIllIl[7] = 0x41 ^ 0x51 ^ (0xE ^ 0x19);
        ActionBuySound.lIllIllIl[8] = 0x13 ^ 0x1B;
        ActionBuySound.lIllIllIl[9] = 0x14 ^ 0x1D;
        ActionBuySound.lIllIllIl[10] = 78 + 57 - 81 + 79 ^ 68 + 142 - 103 + 36;
        ActionBuySound.lIllIllIl[11] = 0x21 ^ 0x2A;
        ActionBuySound.lIllIllIl[12] = 0x54 ^ 0x58;
        ActionBuySound.lIllIllIl[13] = 0x21 ^ 0x2C;
        ActionBuySound.lIllIllIl[14] = 85 + 98 - 159 + 125 ^ 117 + 74 - 176 + 140;
        ActionBuySound.lIllIllIl[15] = 0x1B ^ 0x14;
        ActionBuySound.lIllIllIl[16] = 0x34 ^ 0x24;
        ActionBuySound.lIllIllIl[17] = 0x77 ^ 0x66;
        ActionBuySound.lIllIllIl[18] = 0xAF ^ 0xBD;
    }

    private static boolean lIIIIllIllI(int n, int n2) {
        return n < n2;
    }

    private static int lIIIIllIIIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static void lllIIlllII() {
        lIIllllIl = new String[lIllIllIl[18]];
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[0]] = ActionBuySound.llIlllllII("QMtoMluizO8FbnS/TIQjCJV9bHMYZsQh", "gAIoH");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[1]] = ActionBuySound.llIlllllII("5mMU9uHKft8rNXiN7egtz2cU+hK/V2+O", "MImWI");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[2]] = ActionBuySound.llIlllllll("AQExKg4LATF3HwkWLzAcHw0tNxxCFy0sAQg7ICwW", "ldBYo");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[3]] = ActionBuySound.llIlllllII("OwO/BUi1ktQf1ROHLHCBsDEeHhtLwaZu", "zxQEv");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[4]] = ActionBuySound.lllIIIIIll("P/L8g6xONFX+P90HCbY8CApR+umTriQpf2VzoNlJ2SGJr3COTTiVRA==", "RYiwp");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[5]] = ActionBuySound.llIlllllII("iT3r570sbjxnIx3i69evGYpeFqNgDhKP", "pMuBd");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[6]] = ActionBuySound.llIlllllll("UxgfPDoKVg==", "ohmUY");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[7]] = ActionBuySound.llIlllllll("JRcwOCYvFzBlNCcHLS9pKgc6", "HrCKG");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[8]] = ActionBuySound.llIlllllll("eBQJHgEgWQ==", "Dgfko");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[9]] = ActionBuySound.llIlllllll("UhozIxodFzM0ITE=", "nxFZE");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[10]] = ActionBuySound.llIlllllII("5f60T5ZHzeE=", "ejhLd");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[11]] = ActionBuySound.lllIIIIIll("Wd+vd8X05yYqhXSONI9jjBAuLGvnbAii", "dYSPU");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[12]] = ActionBuySound.llIlllllll("CyQfLwcCJQd4AwwiGjIDTQ==", "cWtVp");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[13]] = ActionBuySound.lllIIIIIll("gpNYOeW+eL0flYJQBnKFniZuin3SIv9j", "ghSNZ");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[14]] = ActionBuySound.lllIIIIIll("9iOZjQx/oLmXu3R/VoXMxYytVIjlXFsM", "rdkov");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[15]] = ActionBuySound.llIlllllII("2Mj9zt4TWmynWsFLQuMEzYhVC6cDzORq", "lTJsI");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[16]] = ActionBuySound.lllIIIIIll("DcCMMQFN6Ku/R3PCWnVNOA==", "QnvGr");
        ActionBuySound.lIIllllIl[ActionBuySound.lIllIllIl[17]] = ActionBuySound.llIlllllII("ovqEep7+Bxo6GTNxplipFg==", "UOPYR");
    }

    private static int lIIIIllIlIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lIIIIllIIll(int n) {
        return n == 0;
    }

    private static String llIlllllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllIllIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllIllIl[0];
        while (ActionBuySound.lIIIIllIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x68 ^ 0x6C) > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIIIllIIlI(int n) {
        return n != 0;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        HSound hSound = this.plugin.getSoundManager().getSound(string);
        if (ActionBuySound.lIIIIllIIlI(hSound.isPermission() ? 1 : 0) && ActionBuySound.lIIIIllIIll(player.hasPermission(lIIllllIl[lIllIllIl[0]]) ? 1 : 0) && ActionBuySound.lIIIIllIIll(player.hasPermission(String.valueOf(new StringBuilder().append(lIIllllIl[lIllIllIl[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllllIl[lIllIllIl[2]])));
            return lIllIllIl[0];
        }
        if (ActionBuySound.lIIIIllIIlI(hSound.isFree() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllllIl[lIllIllIl[3]])));
            return lIllIllIl[0];
        }
        if (ActionBuySound.lIIIIllIIlI(hData.getList(DataType.PURCHASED_SOUNDS).contains(hSound.getPlaySound()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllllIl[lIllIllIl[4]])));
            return lIllIllIl[0];
        }
        if (ActionBuySound.lIIIIllIlII(ActionBuySound.lIIIIllIIIl(hData.getEconomy().getCoins(), hSound.getPrice()))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllllIl[lIllIllIl[5]]).replace(lIIllllIl[lIllIllIl[6]], String.valueOf(hSound.getPrice()))));
            return lIllIllIl[0];
        }
        hData.getEconomy().removeCoins(hSound.getPrice());
        hData.getList(DataType.PURCHASED_SOUNDS).add(hSound.getPlaySound());
        "".length();
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIllllIl[lIllIllIl[7]]).replace(lIIllllIl[lIllIllIl[8]], hSound.getName())));
        return lIllIllIl[1];
    }
}

