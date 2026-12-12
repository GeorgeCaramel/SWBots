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

public class GameJoinEvent
extends Event
implements Cancellable {
    private /* synthetic */ boolean cancelled;
    private static /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Arena arena;
    private static final /* synthetic */ int[] lIlIIIIlI;
    private final /* synthetic */ Player player;

    public GameJoinEvent(Player player, Arena arena) {
        this.player = player;
        this.arena = arena;
        this.cancelled = lIlIIIIlI[0];
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    private static void lllIlIIIll() {
        lIlIIIIlI = new int[1];
        GameJoinEvent.lIlIIIIlI[0] = (0x26 ^ 0x13) & ~(0xBB ^ 0x8E);
    }

    static {
        GameJoinEvent.lllIlIIIll();
        handlers = new HandlerList();
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public Arena getArena() {
        return this.arena;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public Player getPlayer() {
        return this.player;
    }
}

