/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 */
package com.axeelheaven.hskywars.api.events;

import com.axeelheaven.hskywars.arenas.Arena;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GameKillEvent
extends Event
implements Cancellable {
    private final /* synthetic */ Player killer;
    private static /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Arena arena;
    private static final /* synthetic */ int[] lIlIlIlI;
    private /* synthetic */ boolean cancelled;
    private final /* synthetic */ Player player;

    public Player getKiller() {
        return this.killer;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public GameKillEvent(Player player, Player player2, Arena arena) {
        this.arena = arena;
        this.killer = player;
        this.player = player2;
        this.cancelled = lIlIlIlI[0];
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    static {
        GameKillEvent.lllIllIII();
        handlers = new HandlerList();
    }

    private static void lllIllIII() {
        lIlIlIlI = new int[1];
        GameKillEvent.lIlIlIlI[0] = (132 + 141 - 213 + 88 ^ 65 + 33 - 82 + 117) & (179 + 17 - 169 + 153 ^ 72 + 99 - 36 + 30 ^ -" ".length());
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Arena getArena() {
        return this.arena;
    }

    public Player getPlayer() {
        return this.player;
    }
}

