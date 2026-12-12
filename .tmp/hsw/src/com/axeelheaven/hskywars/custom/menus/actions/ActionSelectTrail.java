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
import com.axeelheaven.hskywars.options.trails.Trail;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;

public class ActionSelectTrail
implements MenuActionInterface {
    private static final /* synthetic */ int[] lIIlIllll;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIlIlIll;

    private static String llIIllIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIllll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIllIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIllIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIllll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIllll[0];
        while (ActionSelectTrail.llIlIlllIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((6 ^ 0x14) & ~(0x92 ^ 0x80)) > -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIlIlIlll(int n) {
        return n == 0;
    }

    private static void llIlIlIlIl() {
        lIIlIllll = new int[16];
        ActionSelectTrail.lIIlIllll[0] = (0x33 ^ 0x64 ^ (0xFA ^ 0x99)) & (0xD ^ 5 ^ (0x35 ^ 9) ^ -" ".length());
        ActionSelectTrail.lIIlIllll[1] = " ".length();
        ActionSelectTrail.lIIlIllll[2] = "  ".length();
        ActionSelectTrail.lIIlIllll[3] = "   ".length();
        ActionSelectTrail.lIIlIllll[4] = 9 ^ 0x6D ^ (0xE1 ^ 0x81);
        ActionSelectTrail.lIIlIllll[5] = 0x80 ^ 0x85;
        ActionSelectTrail.lIIlIllll[6] = 3 ^ 5;
        ActionSelectTrail.lIIlIllll[7] = 0x1B ^ 0x1C;
        ActionSelectTrail.lIIlIllll[8] = 0xCF ^ 0xC7;
        ActionSelectTrail.lIIlIllll[9] = 0x38 ^ 0x31;
        ActionSelectTrail.lIIlIllll[10] = 0xA ^ 0;
        ActionSelectTrail.lIIlIllll[11] = 0x2B ^ 0x4C ^ (0x24 ^ 0x48);
        ActionSelectTrail.lIIlIllll[12] = 0xC ^ 0x43 ^ (0x4B ^ 8);
        ActionSelectTrail.lIIlIllll[13] = 0x1A ^ 0x17;
        ActionSelectTrail.lIIlIllll[14] = 0x4E ^ 0x40;
        ActionSelectTrail.lIIlIllll[15] = 166 + 80 - 239 + 200 ^ 150 + 35 - 38 + 45;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        Iterator<Trail> iterator = this.plugin.getTrailManager().getTrails().values().iterator();
        while (ActionSelectTrail.llIlIlIllI(iterator.hasNext() ? 1 : 0)) {
            String string3;
            Trail trail = iterator.next();
            String string4 = String.valueOf(new StringBuilder().append(lIIlIlIll[lIIlIllll[7]]).append(trail.getParticle().toLowerCase()).append(lIIlIlIll[lIIlIllll[8]]));
            if (ActionSelectTrail.llIlIlIllI(trail.isPermission() ? 1 : 0) && ActionSelectTrail.llIlIlIlll(player.hasPermission(lIIlIlIll[lIIlIllll[9]]) ? 1 : 0) && ActionSelectTrail.llIlIlIlll(player.hasPermission(String.valueOf(new StringBuilder().append(lIIlIlIll[lIIlIllll[10]]).append(trail.getParticle().toLowerCase()))) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lIIlIlIll[lIIlIllll[11]]);
                "".length();
                if (((122 + 113 - 165 + 64 ^ 178 + 181 - 218 + 48) & (0xF ^ 0x5A ^ (0x20 ^ 0x4E) ^ -" ".length())) != 0) {
                    return null;
                }
            } else if (ActionSelectTrail.llIlIlIlll(trail.isFree() ? 1 : 0) && ActionSelectTrail.llIlIlIlll(hData.getList(DataType.PURCHASED_TRAILS).contains(trail.getParticle()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lIIlIlIll[lIIlIllll[12]]);
                "".length();
                if ("   ".length() <= " ".length()) {
                    return null;
                }
            } else if (ActionSelectTrail.llIlIllIlI(hData.getString(DataType.TRAIL)) && ActionSelectTrail.llIlIlIllI(hData.getString(DataType.TRAIL).equalsIgnoreCase(trail.getParticle()) ? 1 : 0)) {
                string3 = fileConfiguration.getString(lIIlIlIll[lIIlIllll[13]]);
                "".length();
                if ("  ".length() < -" ".length()) {
                    return null;
                }
            } else {
                string3 = fileConfiguration.getString(lIIlIlIll[lIIlIllll[14]]);
            }
            string = string.replace(string4, string3);
            "".length();
            if (((" ".length() ^ (0xA9 ^ 0x92)) & (115 + 82 - 182 + 112 ^ (0xF4 ^ 0xB1) ^ -" ".length())) <= (12 + 124 - 40 + 65 ^ 120 + 64 - 142 + 123)) continue;
            return null;
        }
        return string;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Trail trail = this.plugin.getTrailManager().getTrail(string);
        if (ActionSelectTrail.llIlIlIllI(trail.isPermission() ? 1 : 0) && ActionSelectTrail.llIlIlIlll(player.hasPermission(lIIlIlIll[lIIlIllll[0]]) ? 1 : 0) && ActionSelectTrail.llIlIlIlll(player.hasPermission(String.valueOf(new StringBuilder().append(lIIlIlIll[lIIlIllll[1]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIlIll[lIIlIllll[2]])));
            return lIIlIllll[0];
        }
        if (ActionSelectTrail.llIlIlIlll(trail.isFree() ? 1 : 0) && ActionSelectTrail.llIlIlIlll(hData.getList(DataType.PURCHASED_TRAILS).contains(trail.getParticle()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIlIll[lIIlIllll[3]])));
            return lIIlIllll[0];
        }
        if (ActionSelectTrail.llIlIllIlI(hData.getString(DataType.TRAIL)) && ActionSelectTrail.llIlIlIllI(hData.getString(DataType.TRAIL).equalsIgnoreCase(trail.getParticle()) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIlIll[lIIlIllll[4]])));
            return lIIlIllll[0];
        }
        hData.setString(DataType.TRAIL, trail.getParticle());
        "".length();
        player.sendMessage(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIlIlIll[lIIlIllll[5]]).replace(lIIlIlIll[lIIlIllll[6]], trail.getName())));
        return lIIlIllll[1];
    }

    public ActionSelectTrail(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    static {
        ActionSelectTrail.llIlIlIlIl();
        ActionSelectTrail.llIlIIlIIl();
    }

    private static void llIlIIlIIl() {
        lIIlIlIll = new String[lIIlIllll[15]];
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[0]] = ActionSelectTrail.llIIllIIll("GzAeCDsSMQZfOAEiHB0/XWk=", "sCuqL");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[1]] = ActionSelectTrail.llIIllIlII("LIEW7eC9tKnd43C23dImkt044yFSFOvQ", "wCYTj");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[2]] = ActionSelectTrail.llIIllIIll("OwIWBSwxAhZYPTMVCB8+JQ4KGD54ExcXJDo4FhMhMwQR", "VgevM");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[3]] = ActionSelectTrail.llIIllIllI("qNZFjrcYlSe3xgthg+UbAVYON4utbN3l3ig4D1sF8ys=", "ExPPI");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[4]] = ActionSelectTrail.llIIllIllI("VpdRW6+XEbTK0AOpXFZL7Q4TKI7JjxZUDN5sx18iXgk=", "PPGBk");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[5]] = ActionSelectTrail.llIIllIlII("o97UqJWhb0pMcHzDeh8utrM/NlrOaNrQ", "RZgDp");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[6]] = ActionSelectTrail.llIIllIlII("/qL6c02Xf0U=", "TpYRy");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[7]] = ActionSelectTrail.llIIllIlII("wWv7PnXRCuguhJ5ea3SNiw==", "MgTja");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[8]] = ActionSelectTrail.llIIllIlII("GMXOfEdhmT8=", "BBlRh");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[9]] = ActionSelectTrail.llIIllIllI("5UPqy2dNQFRePb4Oh2ZSg/2C4ITWyAIu", "tVWJm");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[10]] = ActionSelectTrail.llIIllIllI("ViNjWMSThZpZ9rKFD0cc7knRNjMmfYH6", "DgxNB");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[11]] = ActionSelectTrail.llIIllIllI("QGgeXUoMUL8ida2sIN1TMlp3ouwPKM7R", "VPUiR");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[12]] = ActionSelectTrail.llIIllIlII("7Y5SEPzdhQQw4brPmFi2KPT/aYwl+uKCwDXtKtjuAYI=", "fygiC");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[13]] = ActionSelectTrail.llIIllIIll("ASojDSkQKj4EJgdhIAQkFiwnBCw=", "sOSaH");
        ActionSelectTrail.lIIlIlIll[ActionSelectTrail.lIIlIllll[14]] = ActionSelectTrail.llIIllIllI("Atllf64LlxVaB9hwvmMq938BpdezE2GT", "JwpPi");
    }

    private static boolean llIlIllIlI(Object object) {
        return object != null;
    }

    private static boolean llIlIlIllI(int n) {
        return n != 0;
    }

    private static boolean llIlIlllIl(int n, int n2) {
        return n < n2;
    }
}

