/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.menus.actions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.chests.HChest;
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

public class ActionChestVote
implements MenuActionInterface {
    private static final /* synthetic */ String[] llllIIllI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIIlIIIll;

    private static boolean llIIlllllIl(Object object) {
        return object != null;
    }

    @Override
    public boolean execute(Player player, String string, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        HChest hChest = this.plugin.getChestManager().getChest(string);
        if (ActionChestVote.llIIllllIll(hChest)) {
            player.sendMessage(String.valueOf(new StringBuilder().append(llllIIllI[lIIIlIIIll[0]]).append(string).append(llllIIllI[lIIIlIIIll[1]])));
            return lIIIlIIIll[0];
        }
        if (ActionChestVote.llIIlllllII(player.hasPermission(llllIIllI[lIIIlIIIll[2]]) ? 1 : 0) && ActionChestVote.llIIlllllII(player.hasPermission(String.valueOf(new StringBuilder().append(llllIIllI[lIIIlIIIll[3]]).append(hChest.getName().toLowerCase()))) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIllI[lIIIlIIIll[4]])));
            return lIIIlIIIll[0];
        }
        if (ActionChestVote.llIIlllllIl(hData.getObject(DataType.CHEST_VOTE))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIllI[lIIIlIIIll[5]])));
            return lIIIlIIIll[0];
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        arena.getChestVotes().vote(hChest.getName());
        hData.setString(DataType.CHEST_VOTE, string);
        "".length();
        arena.getCached().forEach(player2 -> {
            HData hData = this.plugin.getGameManager().getData((Player)player2);
            player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llllIIllI[lIIIlIIIll[8]]).replace(llllIIllI[lIIIlIIIll[9]], player.getName()).replace(llllIIllI[lIIIlIIIll[10]], hChest.getName())));
        });
        return lIIIlIIIll[1];
    }

    private static boolean llIIllllIll(Object object) {
        return object == null;
    }

    private static boolean llIIlllllII(int n) {
        return n == 0;
    }

    private static String lIllllIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlIIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlIIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ActionChestVote.llIIllllIlI();
        ActionChestVote.lIllllllIll();
    }

    public ActionChestVote(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIllllllIll() {
        llllIIllI = new String[lIIIlIIIll[11]];
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[0]] = ActionChestVote.lIllllIIlII("6vZlSFrYkAlUjKijqRbDbA==", "OHDoM");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[1]] = ActionChestVote.lIllllIIllI("RmssLxwXP28jFgE4bykWEGsqPxAXP24=", "dKOGy");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[2]] = ActionChestVote.lIllllIIlll("8noeyx74xdmyq01MNTKwCI2RzCgvXb4o", "QIxhh");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[3]] = ActionChestVote.lIllllIIlll("Ub/wZ70o2+xb5X8xk7tDGchhMI7RBhks", "TkHuF");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[4]] = ActionChestVote.lIllllIIlll("YTyYwSQyPZWP9HMDiAbCumEGBDQ37Z/TReFF4VonjWo=", "xBWGs");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[5]] = ActionChestVote.lIllllIIlII("kA0TyOs9gRaULM4S7o5dJpusUSWT/EXzlFPs0jnNzLI=", "LFzoY");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[6]] = ActionChestVote.lIllllIIlII("4cWkiuLBFyEeTXTtwczduw==", "mpyCP");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[7]] = ActionChestVote.lIllllIIlll("0akp8+fX0zo=", "KpDDl");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[8]] = ActionChestVote.lIllllIIlll("XEDY6NUs0tQdTm7FJKvauDthXpdG2zCy", "iiIQk");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[9]] = ActionChestVote.lIllllIIllI("Uik7Py9Q", "nGZRJ");
        ActionChestVote.llllIIllI[ActionChestVote.lIIIlIIIll[10]] = ActionChestVote.lIllllIIlII("8OG6W3nnv4s=", "iXouG");
    }

    private static String lIllllIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlIIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIlllllll(int n, int n2) {
        return n < n2;
    }

    @Override
    public String replacement(Player player, String string, String string2, MenuInterface menuInterface) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (ActionChestVote.llIIllllIll(arena)) {
            return string;
        }
        Iterator<String> iterator = arena.getChestVotes().getVotes().keySet().iterator();
        while (ActionChestVote.llIIllllllI(iterator.hasNext() ? 1 : 0)) {
            String string3 = iterator.next();
            string = string.replace(String.valueOf(new StringBuilder().append(llllIIllI[lIIIlIIIll[6]]).append(string3.toLowerCase()).append(llllIIllI[lIIIlIIIll[7]])), String.valueOf(arena.getChestVotes().getVotes().get(string3)));
            "".length();
            if (-"  ".length() < 0) continue;
            return null;
        }
        return string;
    }

    private static void llIIllllIlI() {
        lIIIlIIIll = new int[12];
        ActionChestVote.lIIIlIIIll[0] = (0xE8 ^ 0xC5) & ~(0x67 ^ 0x4A);
        ActionChestVote.lIIIlIIIll[1] = " ".length();
        ActionChestVote.lIIIlIIIll[2] = "  ".length();
        ActionChestVote.lIIIlIIIll[3] = "   ".length();
        ActionChestVote.lIIIlIIIll[4] = 0x5B ^ 0x5F;
        ActionChestVote.lIIIlIIIll[5] = 0x82 ^ 0xB1 ^ (0x76 ^ 0x40);
        ActionChestVote.lIIIlIIIll[6] = 36 + 189 - 205 + 174 ^ 133 + 64 - 45 + 44;
        ActionChestVote.lIIIlIIIll[7] = 0x72 ^ 0x10 ^ (5 ^ 0x60);
        ActionChestVote.lIIIlIIIll[8] = 72 + 117 - 157 + 99 ^ 122 + 56 - 177 + 138;
        ActionChestVote.lIIIlIIIll[9] = 21 + 156 - 144 + 125 ^ 147 + 59 - 194 + 139;
        ActionChestVote.lIIIlIIIll[10] = 0x8F ^ 0x85;
        ActionChestVote.lIIIlIIIll[11] = 0x7B ^ 0x6A ^ (0x83 ^ 0x99);
    }

    private static boolean llIIllllllI(int n) {
        return n != 0;
    }

    private static String lIllllIIllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIlIIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIlIIIll[0];
        while (ActionChestVote.llIIlllllll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

