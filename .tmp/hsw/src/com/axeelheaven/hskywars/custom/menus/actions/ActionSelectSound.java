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
import com.axeelheaven.hskywars.options.killsounds.HSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectSound
implements MenuActionInterface {
    private static final /* synthetic */ String[] llllllI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIIlll;

    private static boolean llIIIlIIl(int n) {
        return n != 0;
    }

    private static String lIllIllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIlll[0];
        while (ActionSelectSound.llIIIllll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x99 ^ 0x9D) == (0x59 ^ 0x5D)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIIlIll(int n) {
        return n == 0;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<HSound> iterator = this.plugin.getSoundManager().getSounds().values().iterator();
        while (ActionSelectSound.llIIIlIIl(iterator.hasNext() ? 1 : 0)) {
            String string3;
            HSound hSound = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(llllllI[lIIIIlll[7]]).append(hSound.getPlaySound().toLowerCase()).append(llllllI[lIIIIlll[8]]));
            if (ActionSelectSound.llIIIlIIl(hSound.isPermission() ? 1 : 0) && ActionSelectSound.llIIIlIll(player.hasPermission(llllllI[lIIIIlll[9]]) ? 1 : 0) && ActionSelectSound.llIIIlIll(player.hasPermission(String.valueOf(new StringBuilder().append(llllllI[lIIIIlll[10]]).append(hSound.getPlaySound().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llllllI[lIIIIlll[11]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else if (ActionSelectSound.llIIIlIll(hSound.isFree() ? 1 : 0) && ActionSelectSound.llIIIlIll(hData.getList(DataType.PURCHASED_SOUNDS).contains(hSound.getPlaySound()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llllllI[lIIIIlll[12]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else if (ActionSelectSound.llIIIllII(hData.getString(DataType.SOUND)) && ActionSelectSound.llIIIlIIl(hData.getString(DataType.SOUND).equalsIgnoreCase(hSound.getPlaySound()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(llllllI[lIIIIlll[13]]);
                "".length();
                if (-" ".length() >= " ".length()) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(llllllI[lIIIIlll[14]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if (-"   ".length() <= 0) continue;
            return null;
        }
        return string;
    }

    private static void lIlllIlll() {
        llllllI = new String[lIIIIlll[15]];
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[0]] = ActionSelectSound.lIllIllIl("JQobCjEsCwNdNSIMHhc1Y1M=", "MypsF");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[1]] = ActionSelectSound.lIllIlllI("TPDVn2vG1iLpWwQtFyJPaT/ZyevO1WnQ", "rUBJW");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[2]] = ActionSelectSound.lIllIllIl("NQseNgk/Cx5rGD0cACwbKwcCKxt2HQIwBjwxHiAEPQ0Z", "XnmEh");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[3]] = ActionSelectSound.lIllIlllI("fW5URg6ckrheZ3vVDkkOqQPeBKylisG+tVg/I7bVhsY=", "YFqvD");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[4]] = ActionSelectSound.lIllIllll("LuqnSEqCARF4i60s5steIkbF6bBE8q+9BlHjxCA/U0M=", "LYTWD");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[5]] = ActionSelectSound.lIllIllIl("KRAlNSsjECVoOSsAOCJkNxA6IykwEDI=", "DuVFJ");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[6]] = ActionSelectSound.lIllIllll("FJdNi3TpfBw=", "YeUds");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[7]] = ActionSelectSound.lIllIllIl("bisRIzcxLCs8PSc2EBA=", "RXtOR");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[8]] = ActionSelectSound.lIllIllll("XBL9P1zHYDU=", "HBYgW");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[9]] = ActionSelectSound.lIllIlllI("sOv/J0tw/VBRTQKZrTSbmABTcBthBBoi", "CALyI");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[10]] = ActionSelectSound.lIllIllll("WMCYB/YW0G7i7l4SAwFXoOcMk+fhd6gi", "Rcuiw");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[11]] = ActionSelectSound.lIllIllll("O7jX7AkuzzC/EPQIqxsxz0LGY1IMQN9z", "EGlAb");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[12]] = ActionSelectSound.lIllIllll("BFMH2RxIyD0EAn77q2Z2YCuEIDLkjg+KigUPqVCNpKE=", "cwDdc");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[13]] = ActionSelectSound.lIllIllll("zXmF2bPQOVUmclyZ0NUN/VGPXgl786e8", "xunrz");
        ActionSelectSound.llllllI[ActionSelectSound.lIIIIlll[14]] = ActionSelectSound.lIllIllIl("HjAqLzkPMDcmNhh7KSY0CTYu", "lUZCX");
    }

    public ActionSelectSound(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIllIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIIIIlll() {
        lIIIIlll = new int[16];
        ActionSelectSound.lIIIIlll[0] = (123 + 123 - 165 + 64 ^ 39 + 1 - -150 + 3) & (0x16 ^ 0x74 ^ (0x6F ^ 0x5D) ^ -" ".length());
        ActionSelectSound.lIIIIlll[1] = " ".length();
        ActionSelectSound.lIIIIlll[2] = "  ".length();
        ActionSelectSound.lIIIIlll[3] = "   ".length();
        ActionSelectSound.lIIIIlll[4] = 6 ^ 0x40 ^ (0xD9 ^ 0x9B);
        ActionSelectSound.lIIIIlll[5] = 95 + 12 - 66 + 137 ^ 93 + 22 - 83 + 151;
        ActionSelectSound.lIIIIlll[6] = 0xB5 ^ 0x91 ^ (0xD ^ 0x2F);
        ActionSelectSound.lIIIIlll[7] = 0x77 ^ 3 ^ (0xB6 ^ 0xC5);
        ActionSelectSound.lIIIIlll[8] = 0xEC ^ 0xC6 ^ (0x76 ^ 0x54);
        ActionSelectSound.lIIIIlll[9] = 0x2E ^ 0x27;
        ActionSelectSound.lIIIIlll[10] = 0x17 ^ 0x28 ^ (0x60 ^ 0x55);
        ActionSelectSound.lIIIIlll[11] = 0x82 ^ 0x89;
        ActionSelectSound.lIIIIlll[12] = 0x48 ^ 0x44;
        ActionSelectSound.lIIIIlll[13] = 0x66 ^ 0x6B;
        ActionSelectSound.lIIIIlll[14] = 76 + 83 - 54 + 44 ^ 32 + 3 - -23 + 97;
        ActionSelectSound.lIIIIlll[15] = 0xBC ^ 0xB3;
    }

    private static boolean llIIIllll(int n, int n2) {
        return n < n2;
    }

    private static boolean llIIIllII(Object object) {
        return object != null;
    }

    static {
        ActionSelectSound.llIIIIlll();
        ActionSelectSound.lIlllIlll();
    }

    private static String lIllIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        HSound hSound = this.plugin.getSoundManager().getSound(string);
        if (ActionSelectSound.llIIIlIIl(hSound.isPermission() ? 1 : 0) && ActionSelectSound.llIIIlIll(player.hasPermission(llllllI[lIIIIlll[0]]) ? 1 : 0) && ActionSelectSound.llIIIlIll(player.hasPermission(String.valueOf(new StringBuilder().append(llllllI[lIIIIlll[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllllI[lIIIIlll[2]])));
            return lIIIIlll[0];
        }
        if (ActionSelectSound.llIIIlIll(hSound.isFree() ? 1 : 0) && ActionSelectSound.llIIIlIll(hData.getList(DataType.PURCHASED_SOUNDS).contains(hSound.getPlaySound()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllllI[lIIIIlll[3]])));
            return lIIIIlll[0];
        }
        if (ActionSelectSound.llIIIllII(hData.getString(DataType.SOUND)) && ActionSelectSound.llIIIlIIl(hData.getString(DataType.SOUND).equalsIgnoreCase(hSound.getPlaySound()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllllI[lIIIIlll[4]])));
            return lIIIIlll[0];
        }
        hData.setString(DataType.SOUND, hSound.getPlaySound());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllllI[lIIIIlll[5]]).replace(llllllI[lIIIIlll[6]], hSound.getName())));
        return lIIIIlll[1];
    }
}

