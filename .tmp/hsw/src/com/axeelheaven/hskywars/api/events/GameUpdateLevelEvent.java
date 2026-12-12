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

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GameUpdateLevelEvent
extends Event
implements Cancellable {
    private static final /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Player player;
    private /* synthetic */ boolean cancelled;
    private static final /* synthetic */ int[] lIIIlIIl;

    public Player getPlayer() {
        return this.player;
    }

    static {
        GameUpdateLevelEvent.llIIIlIII();
        handlers = new HandlerList();
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public GameUpdateLevelEvent(Player player) {
        this.player = player;
        this.cancelled = lIIIlIIl[0];
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    private static void llIIIlIII() {
        lIIIlIIl = new int[1];
        GameUpdateLevelEvent.lIIIlIIl[0] = (0xFE ^ 0xC3) & ~(0xAD ^ 0x90);
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }
}

