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

public class ActionHealthVote
implements MenuActionInterface {
    private static final /* synthetic */ String[] lIllIIll;
    private static final /* synthetic */ int[] llIIIlII;
    private final /* synthetic */ HSkyWars plugin;

    private static boolean lIIIIlIIll(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIIIIllll(Object object) {
        return object == null;
    }

    private static void lllllIIll() {
        lIllIIll = new String[llIIIlII[12]];
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[0]] = ActionHealthVote.llllIlIlI("tqUxDf6PdRyDVPQ5Wz0N+Q==", "xAuGi");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[1]] = ActionHealthVote.llllIlIlI("rigXJ8+1RgGByY4nwedzBcU8GJ0bCHWGKJAZzeFn+pQ=", "AELhf");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[2]] = ActionHealthVote.llllIllII("KyEoOzIiIDBsMywmJmwtJjMvNi1teA==", "CRCBE");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[3]] = ActionHealthVote.llllIlIlI("SgTrq5g3Aa7Wa8tN78u55oH6d5ChCl3o", "UcUUU");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[4]] = ActionHealthVote.llllIllll("Nlf5yUATBl2J6xctu2rXPdcOAtJLz10YmTnC6Jx9N7w=", "ChyGA");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[5]] = ActionHealthVote.llllIllll("xE2/zTKR6+SXi4iVUIhUbXHFKu4Sjt8pAv2o9CEgdQg=", "dJfrn");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[6]] = ActionHealthVote.llllIlIlI("BSEHsKeYv6a6kuTng/KGyA==", "XMali");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[7]] = ActionHealthVote.llllIllll("iuIJxL8nfMU=", "PzSEL");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[8]] = ActionHealthVote.llllIllII("DDwFNgAGPAVrCQQ4GjEJPi8ZMQQ=", "aYvEa");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[9]] = ActionHealthVote.llllIlIlI("9bulwfRDlK4=", "MtTkx");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[10]] = ActionHealthVote.llllIlIlI("sm46L7O474GJNyG/ZUu4Rg==", "yMoqQ");
        ActionHealthVote.lIllIIll[ActionHealthVote.llIIIlII[11]] = ActionHealthVote.llllIllII("PRU+FyU3FT5KLDURIRAsfg==", "PpMdD");
    }

    private static void lIIIIIlIlI() {
        llIIIlII = new int[13];
        ActionHealthVote.llIIIlII[0] = (5 ^ 0x4C) & ~(0x23 ^ 0x6A);
        ActionHealthVote.llIIIlII[1] = " ".length();
        ActionHealthVote.llIIIlII[2] = "  ".length();
        ActionHealthVote.llIIIlII[3] = "   ".length();
        ActionHealthVote.llIIIlII[4] = 0x34 ^ 0x30;
        ActionHealthVote.llIIIlII[5] = 0xBE ^ 0xBB;
        ActionHealthVote.llIIIlII[6] = 82 + 80 - 45 + 34 ^ 61 + 111 - 125 + 98;
        ActionHealthVote.llIIIlII[7] = 0x76 ^ 0x33 ^ (0x37 ^ 0x75);
        ActionHealthVote.llIIIlII[8] = 0x83 ^ 0x8B;
        ActionHealthVote.llIIIlII[9] = 0x4D ^ 0x44;
        ActionHealthVote.llIIIlII[10] = 22 + 134 - 7 + 27 ^ 43 + 58 - -50 + 35;
        ActionHealthVote.llIIIlII[11] = 0x76 ^ 0x7D;
        ActionHealthVote.llIIIlII[12] = "   ".length() ^ (0x15 ^ 0x1A);
    }

    private static String llllIllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIlII[0];
        while (ActionHealthVote.lIIIIlIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() <= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        ActionHealthVote.lIIIIIlIlI();
        ActionHealthVote.lllllIIll();
    }

    private static String llllIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIIlII[2], secretKeySpec);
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
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Object object = arena.getHealthVote().getVotes().keySet().iterator();
        while (ActionHealthVote.lIIIIIlIll(object.hasNext() ? 1 : 0)) {
            String string2 = object.next();
            if (ActionHealthVote.lIIIIIlIll(string.equalsIgnoreCase(string2) ? 1 : 0)) {
                string = string2;
                "".length();
                if ("  ".length() <= "   ".length()) break;
                return ((0x17 ^ 0x54) & ~(0xC1 ^ 0x82)) != 0;
            }
            "".length();
            if ("   ".length() != " ".length()) continue;
            return ((0x46 ^ 0x1C) & ~(0x32 ^ 0x68)) != 0;
        }
        if (ActionHealthVote.lIIIIIllIl(arena.getHealthVote().getVotes().containsKey(string) ? 1 : 0)) {
            player.sendMessage(String.valueOf(new StringBuilder().append(lIllIIll[llIIIlII[0]]).append(string).append(lIllIIll[llIIIlII[1]])));
            return llIIIlII[0];
        }
        if (ActionHealthVote.lIIIIIllIl(player.hasPermission(lIllIIll[llIIIlII[2]]) ? 1 : 0) && ActionHealthVote.lIIIIIllIl(player.hasPermission(String.valueOf(new StringBuilder().append(lIllIIll[llIIIlII[3]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIll[llIIIlII[4]])));
            return llIIIlII[0];
        }
        if (ActionHealthVote.lIIIIIlllI(hData.getObject(DataType.HEALTH_VOTE))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIll[llIIIlII[5]])));
            return llIIIlII[0];
        }
        arena.getHealthVote().vote(string);
        hData.setString(DataType.HEALTH_VOTE, string);
        "".length();
        object = string;
        arena.getCached().forEach(arg_0 -> this.lambda$execute$0(player, (String)object, arg_0));
        return llIIIlII[1];
    }

    private static String llllIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public ActionHealthVote(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static boolean lIIIIIlIll(int n) {
        return n != 0;
    }

    private static boolean lIIIIIlllI(Object object) {
        return object != null;
    }

    private static boolean lIIIIIllIl(int n) {
        return n == 0;
    }

    private /* synthetic */ void lambda$execute$0(Player player, String string, Player player2) {
        HData hData = this.plugin.getGameManager().getData(player2);
        player2.sendMessage(this.plugin.text(player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIIll[llIIIlII[8]]).replace(lIllIIll[llIIIlII[9]], player.getName()).replace(lIllIIll[llIIIlII[10]], this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(lIllIIll[llIIIlII[11]]).append(string.toUpperCase()))))));
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (ActionHealthVote.lIIIIIllll(arena)) {
            return string;
        }
        Iterator<String> iterator = arena.getHealthVote().getVotes().keySet().iterator();
        while (ActionHealthVote.lIIIIIlIll(iterator.hasNext() ? 1 : 0)) {
            String string3 = iterator.next();
            string = string.replace(String.valueOf(new StringBuilder().append(lIllIIll[llIIIlII[6]]).append(string3.toLowerCase()).append(lIllIIll[llIIIlII[7]])), String.valueOf(arena.getHealthVote().getVotes().get(string3)));
            "".length();
            if (((0x5B ^ 0) & ~(0xC2 ^ 0x99)) == 0) continue;
            return null;
        }
        return string;
    }
}

