/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class ActionSound
implements MenuActionInterface {
    private static final /* synthetic */ String[] lIIlIIlllI;
    private static final /* synthetic */ int[] lIIlIIllll;
    private /* synthetic */ HSkyWars plugin;

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    static {
        ActionSound.llIlllIIIlI();
        ActionSound.llIllIllllI();
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        if (ActionSound.llIlllIIlIl(this.plugin.getNmsInterface().isSound(string) ? 1 : 0)) {
            Bukkit.getConsoleSender().sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIIlIIlllI[lIIlIIllll[0]]).append(string).append(lIIlIIlllI[lIIlIIllll[1]])));
            "".length();
            if ("  ".length() < " ".length()) {
                return ((0xFC ^ 0x8E ^ (0xC ^ 0x78)) & (0x81 ^ 0x9E ^ (0xBF ^ 0xA6) ^ -" ".length())) != 0;
            }
        } else {
            player.playSound(player.getLocation(), Sound.valueOf((String)string.toUpperCase()), 1.0f, 1.0f);
        }
        return lIIlIIllll[1];
    }

    private static boolean llIlllIlIII(int n, int n2) {
        return n < n2;
    }

    private static void llIlllIIIlI() {
        lIIlIIllll = new int[4];
        ActionSound.lIIlIIllll[0] = (0x85 ^ 0xB1) & ~(0x2A ^ 0x1E);
        ActionSound.lIIlIIllll[1] = " ".length();
        ActionSound.lIIlIIllll[2] = "  ".length();
        ActionSound.lIIlIIllll[3] = 0x6C ^ 0x64;
    }

    private static boolean llIlllIIlIl(int n) {
        return n == 0;
    }

    public ActionSound(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void llIllIllllI() {
        lIIlIIlllI = new String[lIIlIIllll[2]];
        ActionSound.lIIlIIlllI[ActionSound.lIIlIIllll[0]] = ActionSound.llIllIllIlI("MAEmak8=", "diCJm");
        ActionSound.lIIlIIlllI[ActionSound.lIIlIIllll[1]] = ActionSound.llIllIllIll("yUU6ctbL8kwPIPf5J6wSta0Ypix6KWxS", "EjfUy");
    }

    private static String llIllIllIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIIllll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIIllll[0];
        while (ActionSound.llIlllIlIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((111 + 72 - 51 + 7 ^ 73 + 70 - 48 + 48) >= ((0x72 ^ 0x18 ^ (0x69 ^ 0x5E)) & (0x4C ^ 0x5D ^ (0x1B ^ 0x57) ^ -" ".length()))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static String llIllIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIllll[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIIllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

