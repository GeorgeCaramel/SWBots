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

public class GameSoloWinEvent
extends Event
implements Cancellable {
    private static /* synthetic */ HandlerList handlers;
    private /* synthetic */ boolean cancelled;
    private final /* synthetic */ Arena arena;
    private static final /* synthetic */ int[] llIlllIl;
    private final /* synthetic */ Player player;

    public boolean isCancelled() {
        return this.cancelled;
    }

    static {
        GameSoloWinEvent.lIIlIIIlII();
        handlers = new HandlerList();
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Player getPlayer() {
        return this.player;
    }

    public GameSoloWinEvent(Player player, Arena arena) {
        this.player = player;
        this.arena = arena;
        this.cancelled = llIlllIl[0];
    }

    private static void lIIlIIIlII() {
        llIlllIl = new int[1];
        GameSoloWinEvent.llIlllIl[0] = (0x78 ^ 0x2F) & ~(0x4F ^ 0x18);
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Arena getArena() {
        return this.arena;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}

