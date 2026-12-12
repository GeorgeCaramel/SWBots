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

public class GameLeaveEvent
extends Event
implements Cancellable {
    private final /* synthetic */ Player player;
    private static /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Arena arena;
    private static final /* synthetic */ int[] lIlllllll;
    private /* synthetic */ boolean cancelled;

    static {
        GameLeaveEvent.lIIIlllIlII();
        handlers = new HandlerList();
    }

    public GameLeaveEvent(Player player, Arena arena) {
        this.player = player;
        this.arena = arena;
        this.cancelled = lIlllllll[0];
    }

    private static void lIIIlllIlII() {
        lIlllllll = new int[1];
        GameLeaveEvent.lIlllllll[0] = (0x67 ^ 0 ^ (0xCC ^ 0x87)) & (0xC9 ^ 0xA8 ^ (0xE5 ^ 0xA8) ^ -" ".length());
    }

    public Player getPlayer() {
        return this.player;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Arena getArena() {
        return this.arena;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}

