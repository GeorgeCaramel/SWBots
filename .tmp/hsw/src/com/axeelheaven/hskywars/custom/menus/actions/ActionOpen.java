/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class ActionOpen
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIIlIlI;
    private static final /* synthetic */ int[] lIlIIlll;

    private static boolean lllIlIllI(Object object) {
        return object == null;
    }

    public ActionOpen(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        return string;
    }

    private static boolean lllIlIlll(int n, int n2) {
        return n < n2;
    }

    private static void lllIlIlIl() {
        lIlIIlll = new int[3];
        ActionOpen.lIlIIlll[0] = (0x22 ^ 0x70) & ~(0x58 ^ 0xA);
        ActionOpen.lIlIIlll[1] = " ".length();
        ActionOpen.lIlIIlll[2] = "  ".length();
    }

    static {
        ActionOpen.lllIlIlIl();
        ActionOpen.llIIlIIll();
    }

    private static String llIIlIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        MenuInterface menuInterface2 = this.plugin.getMenuManager().getMenu(player, string);
        if (ActionOpen.lllIlIllI(menuInterface2)) {
            player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIIIlIlI[lIlIIlll[0]]).append(string).append(lIIIlIlI[lIlIIlll[1]])));
            "".length();
            if ((0xA1 ^ 0xA5) < "  ".length()) {
                return ((6 ^ 0x4E) & ~(0x1D ^ 0x55)) != 0;
            }
        } else {
            menuInterface2.open();
            "".length();
        }
        return lIlIIlll[1];
    }

    private static void llIIlIIll() {
        lIIIlIlI = new String[lIlIIlll[2]];
        ActionOpen.lIIIlIlI[ActionOpen.lIlIIlll[0]] = ActionOpen.llIIlIIII("BiESbUM=", "RIwMa");
        ActionOpen.lIIIlIlI[ActionOpen.lIlIIlll[1]] = ActionOpen.llIIlIIIl("NvDQSRa3uqDiNSgSuWVuVJK4Ya7V4wx/", "AtqRj");
    }

    private static String llIIlIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIIlll[0];
        while (ActionOpen.lllIlIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0xEB ^ 0xA4 ^ 28 + 9 - 13 + 103) & (0x65 ^ 1 ^ (3 ^ 0x57) ^ -" ".length())) == 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

