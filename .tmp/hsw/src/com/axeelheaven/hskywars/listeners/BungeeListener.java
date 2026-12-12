/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerLoginEvent
 *  org.bukkit.event.player.PlayerLoginEvent$Result
 *  org.bukkit.plugin.Plugin
 *  org.json.simple.JSONObject
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.plugin.Plugin;
import org.json.simple.JSONObject;

public class BungeeListener
implements Listener {
    private static final /* synthetic */ String[] l;
    private static final /* synthetic */ int[] lIIll;
    private final /* synthetic */ HSkyWars plugin;

    private static boolean llIlI(int n, int n2) {
        return n < n2;
    }

    private static void lIlII() {
        l = new String[lIIll[9]];
        BungeeListener.l[BungeeListener.lIIll[0]] = BungeeListener.ll("AgCRJdyvkfg=", "VzcfQ");
        BungeeListener.l[BungeeListener.lIIll[1]] = BungeeListener.ll("oHDz0MuZkpoRyFYkS1gDqCmosQBverjNccEwxkUS9sI=", "GHdfu");
        BungeeListener.l[BungeeListener.lIIll[2]] = BungeeListener.llIl("E1k0wdrFMhY=", "jhANF");
        BungeeListener.l[BungeeListener.lIIll[3]] = BungeeListener.lIIIl("LQAINVYYGgQoF1kBEmYYFhxBMRkLAwgoEVc=", "yhaFv");
        BungeeListener.l[BungeeListener.lIIll[4]] = BungeeListener.lIIIl("Jg8lPyosDyViISQDOBMqOQ84LRQuGCQjOWUYNyIgLg4JIC49Dzo=", "KjVLK");
        BungeeListener.l[BungeeListener.lIIll[5]] = BungeeListener.llIl("xN+ZIKPp94Y4V9eywyOm8kwWZ9RGRS8WA269Z+xeE786fotUntT2Zg==", "chHgr");
        BungeeListener.l[BungeeListener.lIIll[6]] = BungeeListener.lIIIl("AQo8GTELCjxEOgMGITUxHgohCw8JHT0FIkIGITU3DQIq", "loOjP");
        BungeeListener.l[BungeeListener.lIIll[7]] = BungeeListener.ll("VCDVTx/0KAAgXCz7D7IyIZfLjWGJ3NZUWKjMDsDHjK0YSAm37nkjig==", "xwfDO");
        BungeeListener.l[BungeeListener.lIIll[8]] = BungeeListener.llIl("lS4jBjAPqJipB4jeAnvlDMtSq4CKotBNcwJU6+emOmA=", "OgPHL");
    }

    private static String llIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIII(Object object) {
        return object == null;
    }

    static {
        BungeeListener.lIlll();
        BungeeListener.lIlII();
    }

    private static String ll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIlll() {
        lIIll = new int[10];
        BungeeListener.lIIll[0] = (0x69 ^ 0x2F) & ~(0xF9 ^ 0xBF);
        BungeeListener.lIIll[1] = " ".length();
        BungeeListener.lIIll[2] = "  ".length();
        BungeeListener.lIIll[3] = "   ".length();
        BungeeListener.lIIll[4] = 0x1C ^ 0x24 ^ (0x9A ^ 0xA6);
        BungeeListener.lIIll[5] = 0x7B ^ 0x7E;
        BungeeListener.lIIll[6] = 0x92 ^ 0x9C ^ (0xA ^ 2);
        BungeeListener.lIIll[7] = 0x32 ^ 0x35;
        BungeeListener.lIIll[8] = 0x3E ^ 0x36;
        BungeeListener.lIIll[9] = 0x8D ^ 0xB2 ^ (0x3F ^ 9);
    }

    @EventHandler
    public void onLogin(PlayerLoginEvent playerLoginEvent) {
        Player player = playerLoginEvent.getPlayer();
        JSONObject jSONObject = this.plugin.getSocketManager().receive(String.valueOf(new StringBuilder().append(l[lIIll[0]]).append(player.getName())));
        if (BungeeListener.llIII(jSONObject)) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_OTHER, l[lIIll[1]]);
            return;
        }
        Arena arena = this.plugin.getArenaManager().getArena(jSONObject.get((Object)l[lIIll[2]]).toString());
        if (BungeeListener.llIII(arena)) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_OTHER, l[lIIll[3]]);
            return;
        }
        HData hData = this.plugin.getGameManager().getData(player);
        if (BungeeListener.llIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0) && BungeeListener.llIlI(hData.getInteger(DataType.LEVEL), this.plugin.getRankManager().getLevelRequired())) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_OTHER, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(l[lIIll[4]])));
            return;
        }
        if (BungeeListener.llIIl(arena.isArenaState(ArenaState.LOADING) ? 1 : 0)) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_OTHER, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(l[lIIll[5]])));
            return;
        }
        if (BungeeListener.llIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_OTHER, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(l[lIIll[6]])));
            return;
        }
        if (BungeeListener.llIIl(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_OTHER, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(l[lIIll[7]])));
            return;
        }
        if (BungeeListener.llIIl(arena.isArenaState(ArenaState.FULL) ? 1 : 0)) {
            playerLoginEvent.disallow(PlayerLoginEvent.Result.KICK_FULL, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(l[lIIll[8]])));
            return;
        }
        this.plugin.getServer().getScheduler().runTask((Plugin)this.plugin, () -> {
            arena.addPlayer(player);
            "".length();
        });
        "".length();
    }

    public BungeeListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static String lIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIll[0];
        while (BungeeListener.llIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((72 + 49 - 40 + 74 ^ 72 + 37 - 55 + 105) >= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIl(int n) {
        return n != 0;
    }
}

