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

public class GameEloChangeEvent
extends Event
implements Cancellable {
    private /* synthetic */ boolean cancelled;
    private final /* synthetic */ Player player;
    private static final /* synthetic */ HandlerList handlers;
    private static final /* synthetic */ int[] lIIlIIIIII;

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    private static void llIlIllllll() {
        lIIlIIIIII = new int[1];
        GameEloChangeEvent.lIIlIIIIII[0] = (0xAF ^ 0xA3) & ~(0x55 ^ 0x59);
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public GameEloChangeEvent(Player player) {
        this.player = player;
        this.cancelled = lIIlIIIIII[0];
    }

    public Player getPlayer() {
        return this.player;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    static {
        GameEloChangeEvent.llIlIllllll();
        handlers = new HandlerList();
    }
}

