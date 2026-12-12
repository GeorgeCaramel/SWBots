/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class ActionTimeVote
implements MenuActionInterface {
    private static final /* synthetic */ String[] llIIIlIl;
    private static final /* synthetic */ int[] llIIlIll;
    private final /* synthetic */ HSkyWars plugin;

    public ActionTimeVote(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean lIIIlIlIIl(int n) {
        return n == 0;
    }

    private static void lIIIIlIlIl() {
        llIIIlIl = new String[llIIlIll[12]];
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[0]] = ActionTimeVote.lIIIIIllII("YlwzwTliEKy/shINsoOxHw==", "DOYug");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[1]] = ActionTimeVote.lIIIIIllII("97XIAh1oyCAgYIkkvyUzK6QjwTBfg7qe2AIo4DQZLEo=", "DihRB");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[2]] = ActionTimeVote.lIIIIlIIIl("mUZN/CkFnCWibvMg78eov0NGlIco+Tud", "mosvF");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[3]] = ActionTimeVote.lIIIIlIlII("HTc5HDYUNiFLNxowN0s1HCk3Sw==", "uDReA");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[4]] = ActionTimeVote.lIIIIlIlII("PiQQNSU0JBBoNDYzDi83ICgMKDd9NwwyIQ==", "SAcFD");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[5]] = ActionTimeVote.lIIIIlIlII("BhApOhkMEClnAQQABSgUGRA7LQE0AzU9HQ8=", "kuZIx");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[6]] = ActionTimeVote.lIIIIlIlII("WhUMIgo5Fwo7ChU+", "faeOo");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[7]] = ActionTimeVote.lIIIIlIlII("eg==", "DsTZW");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[8]] = ActionTimeVote.lIIIIIllII("/5erUBvQh/WoRZ+5GVKqPwRhjZ6EoV/H", "csTwY");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[9]] = ActionTimeVote.lIIIIlIIIl("dvvO/qnvk3k=", "EFNaY");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[10]] = ActionTimeVote.lIIIIlIlII("bz0KASht", "SIclM");
        ActionTimeVote.llIIIlIl[ActionTimeVote.llIIlIll[11]] = ActionTimeVote.lIIIIIllII("83ZrIT+HacQ7X7okX9XppQ==", "rOGkn");
    }

    private /* synthetic */ void lambda$execute$0(Player player, String string, Player player2) {
        HData hData = this.plugin.getGameManager().getData(player2);
        player2.sendMessage(this.plugin.text(player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIl[llIIlIll[8]]).replace(llIIIlIl[llIIlIll[9]], player.getName()).replace(llIIIlIl[llIIlIll[10]], this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(llIIIlIl[llIIlIll[11]]).append(string.toUpperCase()))))));
    }

    private static String lIIIIlIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ActionTimeVote.lIIIlIIllI();
        ActionTimeVote.lIIIIlIlIl();
    }

    private static void lIIIlIIllI() {
        llIIlIll = new int[13];
        ActionTimeVote.llIIlIll[0] = (0x6F ^ 0x47) & ~(0xAD ^ 0x85);
        ActionTimeVote.llIIlIll[1] = " ".length();
        ActionTimeVote.llIIlIll[2] = "  ".length();
        ActionTimeVote.llIIlIll[3] = "   ".length();
        ActionTimeVote.llIIlIll[4] = 0xA3 ^ 0xA7;
        ActionTimeVote.llIIlIll[5] = 0xB5 ^ 0xB0;
        ActionTimeVote.llIIlIll[6] = 0x42 ^ 0x6B ^ (0x95 ^ 0xBA);
        ActionTimeVote.llIIlIll[7] = 0 ^ 0x48 ^ (0x5E ^ 0x11);
        ActionTimeVote.llIIlIll[8] = 70 + 99 - 133 + 103 ^ 78 + 50 - 84 + 87;
        ActionTimeVote.llIIlIll[9] = 0x50 ^ 0x59;
        ActionTimeVote.llIIlIll[10] = 0x2D ^ 0x27;
        ActionTimeVote.llIIlIll[11] = 8 + 107 - 11 + 96 ^ 64 + 125 - 41 + 47;
        ActionTimeVote.llIIlIll[12] = 0xE ^ 2;
    }

    private static boolean lIIIlIlIlI(Object object) {
        return object != null;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Object object = arena.getTimeVote().getVotes().keySet().iterator();
        while (ActionTimeVote.lIIIlIlIII(object.hasNext() ? 1 : 0)) {
            String string2 = object.next();
            if (ActionTimeVote.lIIIlIlIII(string.equalsIgnoreCase(string2) ? 1 : 0)) {
                string = string2;
                "".length();
                if ("   ".length() < (0x2B ^ 0x2F)) break;
                return ((0xE2 ^ 0xBA) & ~(0x63 ^ 0x3B)) != 0;
            }
            "".length();
            if ("   ".length() >= 0) continue;
            return ((6 ^ 0x66 ^ (0xCE ^ 0x85)) & (0x55 ^ 0x3D ^ (0x4D ^ 0xE) ^ -" ".length())) != 0;
        }
        if (ActionTimeVote.lIIIlIlIIl(arena.getTimeVote().getVotes().containsKey(string) ? 1 : 0)) {
            player.sendMessage(String.valueOf(new StringBuilder().append(llIIIlIl[llIIlIll[0]]).append(string).append(llIIIlIl[llIIlIll[1]])));
            return llIIlIll[0];
        }
        if (ActionTimeVote.lIIIlIlIIl(player.hasPermission(llIIIlIl[llIIlIll[2]]) ? 1 : 0) && ActionTimeVote.lIIIlIlIIl(player.hasPermission(String.valueOf(new StringBuilder().append(llIIIlIl[llIIlIll[3]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIl[llIIlIll[4]])));
            return llIIlIll[0];
        }
        if (ActionTimeVote.lIIIlIlIlI(hData.getObject(DataType.TIME_VOTE))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIlIl[llIIlIll[5]])));
            return llIIlIll[0];
        }
        arena.getTimeVote().vote(string);
        hData.setString(DataType.TIME_VOTE, string);
        "".length();
        object = string;
        arena.getCached().forEach(arg_0 -> this.lambda$execute$0(player, (String)object, arg_0));
        return llIIlIll[1];
    }

    private static boolean lIIIlIlIII(int n) {
        return n != 0;
    }

    private static String lIIIIlIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlIll[0];
        while (ActionTimeVote.lIIIlIllll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x15 ^ 0 ^ (0x62 ^ 0x73)) == (138 + 11 - 54 + 101 ^ 103 + 63 - 32 + 58)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIIlIllll(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIIlIlIll(Object object) {
        return object == null;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (ActionTimeVote.lIIIlIlIll(arena)) {
            return string;
        }
        Iterator<String> iterator = arena.getTimeVote().getVotes().keySet().iterator();
        while (ActionTimeVote.lIIIlIlIII(iterator.hasNext() ? 1 : 0)) {
            String string3 = iterator.next();
            string = string.replace(String.valueOf(new StringBuilder().append(llIIIlIl[llIIlIll[6]]).append(string3.toLowerCase()).append(llIIIlIl[llIIlIll[7]])), String.valueOf(arena.getTimeVote().getVotes().get(string3)));
            "".length();
            if (null == null) continue;
            return null;
        }
        return string;
    }

    private static String lIIIIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIlIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

