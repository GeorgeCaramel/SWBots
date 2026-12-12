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

public class GameRankUpdateEvent
extends Event
implements Cancellable {
    private final /* synthetic */ Player player;
    private static final /* synthetic */ HandlerList handlers;
    private static final /* synthetic */ int[] llIlIIIl;
    private /* synthetic */ boolean cancelled;

    public HandlerList getHandlers() {
        return handlers;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public GameRankUpdateEvent(Player player) {
        this.player = player;
        this.cancelled = llIlIIIl[0];
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Player getPlayer() {
        return this.player;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    static {
        GameRankUpdateEvent.lIIIllIlII();
        handlers = new HandlerList();
    }

    private static void lIIIllIlII() {
        llIlIIIl = new int[1];
        GameRankUpdateEvent.llIlIIIl[0] = " ".length() & (" ".length() ^ -" ".length());
    }
}

