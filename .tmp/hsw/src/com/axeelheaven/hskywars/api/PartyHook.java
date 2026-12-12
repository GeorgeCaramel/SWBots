/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.axeelheaven.spigot.api.PartyAPI
 *  com.axeelheaven.spigot.party.Party
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.api;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.GameJoinEvent;
import com.axeelheaven.hskywars.api.events.GameLeaveEvent;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.spigot.api.PartyAPI;
import com.axeelheaven.spigot.party.Party;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Iterator;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class PartyHook
implements Listener {
    private static final /* synthetic */ String[] lIIIIIIl;
    private final /* synthetic */ PartyAPI partyAPI;
    private static final /* synthetic */ int[] lIlIIlII;
    private final /* synthetic */ HSkyWars plugin;

    @EventHandler
    public void onQuit(GameLeaveEvent gameLeaveEvent) {
        Party party;
        Player player = gameLeaveEvent.getPlayer();
        Arena arena = gameLeaveEvent.getArena();
        if (PartyHook.lllIlIIII(this.partyAPI.isInParty(player.getName()) ? 1 : 0) && PartyHook.lllIlIIII((party = this.partyAPI.getParty(player.getName())).isLeader(player.getName()) ? 1 : 0)) {
            Iterator iterator = party.getMembers().iterator();
            while (PartyHook.lllIlIIII(iterator.hasNext() ? 1 : 0)) {
                String string = (String)iterator.next();
                Player player2 = Bukkit.getPlayer((String)string);
                if (PartyHook.lllIlIIlI(player2) && PartyHook.lllIlIIII(player2.isOnline() ? 1 : 0)) {
                    arena.removePlayer(player2);
                    "".length();
                }
                "".length();
                if (null == null) continue;
                return;
            }
        }
    }

    static {
        PartyHook.lllIIllll();
        PartyHook.lIlllIlII();
    }

    private static boolean lllIlIIII(int n) {
        return n != 0;
    }

    private static boolean lllIlIIll(int n, int n2) {
        return n < n2;
    }

    @EventHandler
    public void onJoin(GameJoinEvent gameJoinEvent) {
        Player player = gameJoinEvent.getPlayer();
        Arena arena = gameJoinEvent.getArena();
        if (PartyHook.lllIlIIII(this.partyAPI.isInParty(player.getName()) ? 1 : 0)) {
            Party party = this.partyAPI.getParty(player.getName());
            if (PartyHook.lllIlIIIl(party.isLeader(player.getName()) ? 1 : 0)) {
                player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIIIIIIl[lIlIIlII[0]])));
                return;
            }
            Iterator iterator = party.getMembers().iterator();
            while (PartyHook.lllIlIIII(iterator.hasNext() ? 1 : 0)) {
                String string = (String)iterator.next();
                if (PartyHook.lllIlIIII(string.equalsIgnoreCase(player.getName()) ? 1 : 0)) {
                    "".length();
                    if (-" ".length() != "   ".length()) continue;
                    return;
                }
                party.sendToServerLeader(player, lIIIIIIl[lIlIIlII[1]]);
                this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> {
                    Player player2 = Bukkit.getPlayer((String)string);
                    if (!PartyHook.lllIlIIlI(player2) || PartyHook.lllIlIIIl(player2.isOnline() ? 1 : 0)) {
                        arena.addPlayer(player);
                        "".length();
                    }
                }, 5L);
                "".length();
                "".length();
                if ((0x9A ^ 0x9F) != 0) continue;
                return;
            }
        }
    }

    private static void lIlllIlII() {
        lIIIIIIl = new String[lIlIIlII[2]];
        PartyHook.lIIIIIIl[PartyHook.lIlIIlII[0]] = PartyHook.lIlllIIll("IRgpC2gaHiBSOA8EMQtoAhMkFi0cViYTJk4cKhsmTgItF2gJFygXO0A=", "nvErH");
        PartyHook.lIIIIIIl[PartyHook.lIlIIlII[1]] = PartyHook.lIlllIIll("NxouOSU2Anp/", "DqWND");
    }

    private static void lllIIllll() {
        lIlIIlII = new int[3];
        PartyHook.lIlIIlII[0] = (0x6B ^ 0x21) & ~(0x1E ^ 0x54);
        PartyHook.lIlIIlII[1] = " ".length();
        PartyHook.lIlIIlII[2] = "  ".length();
    }

    private static boolean lllIlIIIl(int n) {
        return n == 0;
    }

    private static boolean lllIlIIlI(Object object) {
        return object != null;
    }

    public PartyHook(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.partyAPI = PartyAPI.getInstance();
    }

    private static String lIlllIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIIlII[0];
        while (PartyHook.lllIlIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

