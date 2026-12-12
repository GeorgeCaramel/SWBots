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

public class ActionProjectileVote
implements MenuActionInterface {
    private static final /* synthetic */ int[] lIlIlII;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIlIIll;

    private static String lllIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public ActionProjectileVote(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lllIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (ActionProjectileVote.lllIlIIl(arena)) {
            return string;
        }
        Iterator<String> iterator = arena.getProjectileVote().getVotes().keySet().iterator();
        while (ActionProjectileVote.lllIIllI(iterator.hasNext() ? 1 : 0)) {
            String string3 = iterator.next();
            string = string.replace(String.valueOf(new StringBuilder().append(lIlIIll[lIlIlII[6]]).append(string3.toLowerCase()).append(lIlIIll[lIlIlII[7]])), String.valueOf(arena.getProjectileVote().getVotes().get(string3)));
            "".length();
            if ("   ".length() < (115 + 22 - 54 + 62 ^ 55 + 72 - 20 + 42)) continue;
            return null;
        }
        return string;
    }

    private static boolean lllIlIIl(Object object) {
        return object == null;
    }

    private static String lllIIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlII[0];
        while (ActionProjectileVote.lllIlIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x7B ^ 0xB ^ (0x2F ^ 0x5B)) != "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lllIIllI(int n) {
        return n != 0;
    }

    private static void lllIIlII() {
        lIlIIll = new String[lIlIlII[12]];
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[0]] = ActionProjectileVote.lllIIIIl("HiQweh8lODB6Sw==", "JLUZi");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[1]] = ActionProjectileVote.lllIIIIl("RGYEI0oWNAQvDwUyAikPRiIEIBlGKAQxSgM+AjYeRw==", "fFkEj");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[2]] = ActionProjectileVote.lllIIIlI("amvrhpcpMxD/PsD+d0hFM7J9i3ydzHJXy8rqgkQFKdQ=", "itMbX");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[3]] = ActionProjectileVote.lllIIIIl("MRYzNCc4FytjJjYRPWMgKwoyKDMtDDQofg==", "YeXMP");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[4]] = ActionProjectileVote.lllIIIIl("FAg6KxseCDp2ChwfJDEJCgQmNglXGyYsHw==", "ymIXz");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[5]] = ActionProjectileVote.lllIIIlI("i/RlwaYowhG9wsjxz9DUkbuIvGQ5dLjLO6RNkT/KudU=", "thOrg");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[6]] = ActionProjectileVote.lllIIIlI("h/kUba+ZfqZvam85EiPcOvptpnzSt39z", "DGamj");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[7]] = ActionProjectileVote.lllIIIll("+/JRnhJ0oF0=", "cnimh");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[8]] = ActionProjectileVote.lllIIIIl("NwQSJDQ9BBJ5JSgOCzI2LggNMgosDhUy", "ZaaWU");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[9]] = ActionProjectileVote.lllIIIIl("cDg2JgNy", "LVWKf");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[10]] = ActionProjectileVote.lllIIIlI("02GMv65Vx3+M/jXkdGPtiw==", "yoNDi");
        ActionProjectileVote.lIlIIll[ActionProjectileVote.lIlIlII[11]] = ActionProjectileVote.lllIIIll("lNV2XJ0/0UJtlT9INvNxrMkSuwhq5qik", "rVFUH");
    }

    private /* synthetic */ void lambda$execute$0(Player player, String string, Player player2) {
        HData hData = this.plugin.getGameManager().getData(player2);
        player2.sendMessage(this.plugin.text(player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIll[lIlIlII[8]]).replace(lIlIIll[lIlIlII[9]], player.getName()).replace(lIlIIll[lIlIlII[10]], this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(lIlIIll[lIlIlII[11]]).append(string.toUpperCase()))))));
    }

    private static boolean lllIIlll(int n) {
        return n == 0;
    }

    private static void lllIIlIl() {
        lIlIlII = new int[13];
        ActionProjectileVote.lIlIlII[0] = (0xD ^ 0x20 ^ (0xB8 ^ 0xA8)) & (0x2B ^ 0x4B ^ (0x1D ^ 0x40) ^ -" ".length());
        ActionProjectileVote.lIlIlII[1] = " ".length();
        ActionProjectileVote.lIlIlII[2] = "  ".length();
        ActionProjectileVote.lIlIlII[3] = "   ".length();
        ActionProjectileVote.lIlIlII[4] = 0x5C ^ 0x58;
        ActionProjectileVote.lIlIlII[5] = 0x12 ^ 0x18 ^ (0x78 ^ 0x77);
        ActionProjectileVote.lIlIlII[6] = 0x60 ^ 0x66;
        ActionProjectileVote.lIlIlII[7] = 0x20 ^ 0x27;
        ActionProjectileVote.lIlIlII[8] = 0x76 ^ 0x7E;
        ActionProjectileVote.lIlIlII[9] = 0x71 ^ 0x78;
        ActionProjectileVote.lIlIlII[10] = 55 + 37 - 31 + 104 ^ 54 + 15 - 29 + 135;
        ActionProjectileVote.lIlIlII[11] = 0xA7 ^ 0xAC;
        ActionProjectileVote.lIlIlII[12] = 0x18 ^ 0x14;
    }

    private static boolean lllIlIlI(int n, int n2) {
        return n < n2;
    }

    static {
        ActionProjectileVote.lllIIlIl();
        ActionProjectileVote.lllIIlII();
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Object object = arena.getProjectileVote().getVotes().keySet().iterator();
        while (ActionProjectileVote.lllIIllI(object.hasNext() ? 1 : 0)) {
            String string2 = object.next();
            if (ActionProjectileVote.lllIIllI(string.equalsIgnoreCase(string2) ? 1 : 0)) {
                string = string2;
                "".length();
                if ((0xA8 ^ 0xAC) == (0xBA ^ 0xBE)) break;
                return ((0x11 ^ 0x4B) & ~(0xCC ^ 0x96)) != 0;
            }
            "".length();
            if (" ".length() <= "  ".length()) continue;
            return ((0x45 ^ 0x16 ^ (0x6B ^ 4)) & (0x83 ^ 0x8F ^ (0x53 ^ 0x63) ^ -" ".length())) != 0;
        }
        if (ActionProjectileVote.lllIIlll(arena.getProjectileVote().getVotes().containsKey(string) ? 1 : 0)) {
            player.sendMessage(String.valueOf(new StringBuilder().append(lIlIIll[lIlIlII[0]]).append(string).append(lIlIIll[lIlIlII[1]])));
            return lIlIlII[0];
        }
        if (ActionProjectileVote.lllIIlll(player.hasPermission(lIlIIll[lIlIlII[2]]) ? 1 : 0) && ActionProjectileVote.lllIIlll(player.hasPermission(String.valueOf(new StringBuilder().append(lIlIIll[lIlIlII[3]]).append(string.toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIll[lIlIlII[4]])));
            return lIlIlII[0];
        }
        if (ActionProjectileVote.lllIlIII(hData.getObject(DataType.PROJECTILE_VOTE))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIIll[lIlIlII[5]])));
            return lIlIlII[0];
        }
        arena.getProjectileVote().vote(string);
        hData.setString(DataType.PROJECTILE_VOTE, string);
        "".length();
        object = string;
        arena.getCached().forEach(arg_0 -> this.lambda$execute$0(player, (String)object, arg_0));
        return lIlIlII[1];
    }

    private static boolean lllIlIII(Object object) {
        return object != null;
    }
}

