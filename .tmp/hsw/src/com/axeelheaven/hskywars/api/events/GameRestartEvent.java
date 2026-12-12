/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 */
package com.axeelheaven.hskywars.api.events;

import com.axeelheaven.hskywars.arenas.Arena;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GameRestartEvent
extends Event
implements Cancellable {
    private static final /* synthetic */ int[] lIIII;
    private final /* synthetic */ Arena arena;
    private /* synthetic */ boolean cancelled;
    private static /* synthetic */ HandlerList handlers;

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    private static void llI() {
        lIIII = new int[1];
        GameRestartEvent.lIIII[0] = (0x51 ^ 0xB) & ~(0xFB ^ 0xA1);
    }

    public GameRestartEvent(Arena arena) {
        this.arena = arena;
        this.cancelled = lIIII[0];
    }

    static {
        GameRestartEvent.llI();
        handlers = new HandlerList();
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Arena getArena() {
        return this.arena;
    }
}

