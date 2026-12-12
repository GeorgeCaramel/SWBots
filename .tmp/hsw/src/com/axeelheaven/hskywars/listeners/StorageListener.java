/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.AsyncPlayerPreLoginEvent
 *  org.bukkit.event.player.AsyncPlayerPreLoginEvent$Result
 *  org.bukkit.event.player.PlayerLoginEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class StorageListener
implements Listener {
    private static final /* synthetic */ String[] llIIIIIlI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIllIll;

    private static void lIIIlllllII() {
        llIIIIIlI = new String[llIIllIll[1]];
        StorageListener.llIIIIIlI[StorageListener.llIIllIll[0]] = StorageListener.lIIIllllIll("BTwyRT80JiEAPnE9JEUuND05Amw9OzYBKTV4dxItOCB5", "QTWeL");
    }

    private static void lIIllIIIIll() {
        llIIllIll = new int[2];
        StorageListener.llIIllIll[0] = (0x86 ^ 0x9D) & ~(0x9D ^ 0x86);
        StorageListener.llIIllIll[1] = " ".length();
    }

    private static boolean lIIllIIIlII(int n) {
        return n == 0;
    }

    private static boolean lIIllIIIlll(int n, int n2) {
        return n < n2;
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void PlayerJoin(PlayerLoginEvent playerLoginEvent) {
        Player player = playerLoginEvent.getPlayer();
        if (StorageListener.lIIllIIIlII(this.plugin.getGameManager().getData().containsKey(player) ? 1 : 0)) {
            HData hData = new HData(this.plugin, player);
            this.plugin.getDatabaseInterface().load(hData, player.getUniqueId());
            this.plugin.getGameManager().getData().put(player, hData);
            "".length();
        }
    }

    public StorageListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    static {
        StorageListener.lIIllIIIIll();
        StorageListener.lIIIlllllII();
    }

    private static String lIIIllllIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIllIll[0];
        while (StorageListener.lIIllIIIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-(0x44 ^ 0x40) < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIllIIIlIl(int n) {
        return n != 0;
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void PlayerLogin(AsyncPlayerPreLoginEvent asyncPlayerPreLoginEvent) {
        if (StorageListener.lIIllIIIlII(this.plugin.isLoader() ? 1 : 0)) {
            asyncPlayerPreLoginEvent.disallow(AsyncPlayerPreLoginEvent.Result.KICK_OTHER, String.valueOf(new StringBuilder().append(ChatColor.RED).append(llIIIIIlI[llIIllIll[0]])));
            return;
        }
        if (StorageListener.lIIllIIIlII(this.plugin.getDatabaseInterface().exist(asyncPlayerPreLoginEvent.getUniqueId()) ? 1 : 0)) {
            this.plugin.getDatabaseInterface().create(asyncPlayerPreLoginEvent.getUniqueId(), asyncPlayerPreLoginEvent.getName());
        }
    }

    @EventHandler(priority=EventPriority.HIGHEST, ignoreCancelled=true)
    public void PlayerQuit(PlayerQuitEvent playerQuitEvent) {
        Player player = playerQuitEvent.getPlayer();
        if (StorageListener.lIIllIIIlIl(this.plugin.getGameManager().getData().containsKey(player) ? 1 : 0)) {
            this.plugin.getDatabaseInterface().save(this.plugin.getGameManager().getData(player));
            this.plugin.getGameManager().getData().remove(player);
            "".length();
        }
        this.plugin.getGameManager().getEditing().remove(player);
        "".length();
    }
}

