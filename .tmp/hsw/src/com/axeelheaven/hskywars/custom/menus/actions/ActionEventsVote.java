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

public class ActionEventsVote
implements MenuActionInterface {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIlIIll;
    private static final /* synthetic */ String[] lIIIIlIll;

    static {
        ActionEventsVote.llIIIIIIlI();
        ActionEventsVote.lIllllIIll();
    }

    private static void llIIIIIIlI() {
        lIIIlIIll = new int[13];
        ActionEventsVote.lIIIlIIll[0] = (37 + 84 - 80 + 108 ^ 101 + 77 - 92 + 68) & ("   ".length() ^ (0x90 ^ 0x9C) ^ -" ".length());
        ActionEventsVote.lIIIlIIll[1] = " ".length();
        ActionEventsVote.lIIIlIIll[2] = "  ".length();
        ActionEventsVote.lIIIlIIll[3] = "   ".length();
        ActionEventsVote.lIIIlIIll[4] = 0x33 ^ 0x37;
        ActionEventsVote.lIIIlIIll[5] = 0x45 ^ 0x40;
        ActionEventsVote.lIIIlIIll[6] = 0x2B ^ 0x43 ^ (0x22 ^ 0x4C);
        ActionEventsVote.lIIIlIIll[7] = 123 + 95 - 124 + 77 ^ 112 + 3 - 36 + 93;
        ActionEventsVote.lIIIlIIll[8] = 0x56 ^ 0x6F ^ (0x7B ^ 0x4A);
        ActionEventsVote.lIIIlIIll[9] = 44 + 113 - 101 + 116 ^ 39 + 1 - 3 + 128;
        ActionEventsVote.lIIIlIIll[10] = 0x9A ^ 0x90;
        ActionEventsVote.lIIIlIIll[11] = 0xB9 ^ 0xB2;
        ActionEventsVote.lIIIlIIll[12] = 0x29 ^ 0x25 ^ (0x9F ^ 0x80) & ~(0x73 ^ 0x6C);
    }

    private static boolean llIIIIIlIl(Object object) {
        return object != null;
    }

    private static String lIlllIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIIIIlII(int n) {
        return n == 0;
    }

    private static boolean llIIIIIlll(Object object) {
        return object == null;
    }

    private static void lIllllIIll() {
        lIIIIlIll = new String[lIIIlIIll[12]];
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[0]] = ActionEventsVote.lIlllIlIIl("/CglMmKzrULbTyuxu3DuoQ==", "LHGGV");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[1]] = ActionEventsVote.lIlllIlIlI("dm86D2oxOTAHPidvMQYvJ287Bj50Ki0AOSBu", "TOUiJ");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[2]] = ActionEventsVote.lIlllIlIlI("CR4DEB0AHxtHHA4ZDUcPFwgGHRlPRw==", "amhij");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[3]] = ActionEventsVote.lIlllIlIIl("OsP9yfmFwLanu7uufFtLYydlnxzMyMDI", "qjPwu");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[4]] = ActionEventsVote.lIlllIlIIl("qr0IOcvY07+XOknXOwAkt3ag6Fk9XlT7rzs8HekHnO8=", "pOino");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[5]] = ActionEventsVote.lIlllIlIll("jFmjSjsUcudwoTlH+RiLQ1WqmH3YbOPuMmdxwx+Rns0=", "ljmrB");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[6]] = ActionEventsVote.lIlllIlIIl("hw8310hiebx4b0YyW4/ODQ==", "YcQjK");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[7]] = ActionEventsVote.lIlllIlIIl("btkD0EThiWU=", "JLLfd");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[8]] = ActionEventsVote.lIlllIlIIl("lZk4dysRetTHTVPjKrbNOE7Sk0mLug2t", "gEMRB");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[9]] = ActionEventsVote.lIlllIlIlI("TAgVDgFO", "pftcd");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[10]] = ActionEventsVote.lIlllIlIlI("ZT0TBxstK1s=", "YXebu");
        ActionEventsVote.lIIIIlIll[ActionEventsVote.lIIIlIIll[11]] = ActionEventsVote.lIlllIlIlI("DzECJzkFMQJ6PRQxHyArTA==", "bTqTX");
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Object object = arena.getEventVote().getVotes().keySet().iterator();
        while (ActionEventsVote.llIIIIIIll(object.hasNext() ? 1 : 0)) {
            String string2 = object.next();
            if (ActionEventsVote.llIIIIIIll(string.equalsIgnoreCase(string2) ? 1 : 0)) {
                string = string2;
                "".length();
                if ((31 + 88 - -35 + 23 ^ 162 + 5 - 95 + 109) >= -" ".length()) break;
                return ((0x67 ^ 0x5A ^ (0xA ^ 0x28)) & (0x2B ^ 0x36 ^ "  ".length() ^ -" ".length())) != 0;
            }
            "".length();
            if (null == null) continue;
            return ((0xEB ^ 0xA5) & ~(0xC0 ^ 0x8E)) != 0;
        }
        if (ActionEventsVote.llIIIIIlII(arena.getEventVote().getVotes().containsKey(string) ? 1 : 0)) {
            player.sendMessage(String.valueOf(new StringBuilder().append(lIIIIlIll[lIIIlIIll[0]]).append(string).append(lIIIIlIll[lIIIlIIll[1]])));
            return lIIIlIIll[0];
        }
        if (ActionEventsVote.llIIIIIlII(player.hasPermission(lIIIIlIll[lIIIlIIll[2]]) ? 1 : 0) && ActionEventsVote.llIIIIIlII(player.hasPermission(String.valueOf(new StringBuilder().append(lIIIIlIll[lIIIlIIll[3]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIll[lIIIlIIll[4]])));
            return lIIIlIIll[0];
        }
        if (ActionEventsVote.llIIIIIlIl(hData.getObject(DataType.EVENTS_VOTE))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIll[lIIIlIIll[5]])));
            return lIIIlIIll[0];
        }
        arena.getEventVote().vote(string);
        hData.setString(DataType.EVENTS_VOTE, string);
        "".length();
        object = string;
        arena.getCached().forEach(arg_0 -> this.lambda$execute$0(player, (String)object, arg_0));
        return lIIIlIIll[1];
    }

    public ActionEventsVote(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (ActionEventsVote.llIIIIIlll(arena)) {
            return string;
        }
        Iterator<String> iterator = arena.getEventVote().getVotes().keySet().iterator();
        while (ActionEventsVote.llIIIIIIll(iterator.hasNext() ? 1 : 0)) {
            String string3 = iterator.next();
            string = string.replace(String.valueOf(new StringBuilder().append(lIIIIlIll[lIIIlIIll[6]]).append(string3.toLowerCase()).append(lIIIIlIll[lIIIlIIll[7]])), String.valueOf(arena.getEventVote().getVotes().get(string3)));
            "".length();
            if ("  ".length() != 0) continue;
            return null;
        }
        return string;
    }

    private static String lIlllIlIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIlIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIlIIll[0];
        while (ActionEventsVote.llIIIIlIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-"  ".length() < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private /* synthetic */ void lambda$execute$0(Player player, String string, Player player2) {
        HData hData = this.plugin.getGameManager().getData(player2);
        player2.sendMessage(this.plugin.text(player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIIlIll[lIIIlIIll[8]]).replace(lIIIIlIll[lIIIlIIll[9]], player.getName()).replace(lIIIIlIll[lIIIlIIll[10]], this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(lIIIIlIll[lIIIlIIll[11]]).append(string.toUpperCase()))))));
    }

    private static boolean llIIIIlIII(int n, int n2) {
        return n < n2;
    }

    private static boolean llIIIIIIll(int n) {
        return n != 0;
    }

    private static String lIlllIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

