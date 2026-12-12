/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 */
package com.axeelheaven.hskywars.api.events;

import com.axeelheaven.hskywars.ranks.Season;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class SeasonUpdateEvent
extends Event
implements Cancellable {
    private static /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Season season;
    private /* synthetic */ boolean cancelled;
    private static final /* synthetic */ int[] lIIIIlIIIl;

    public SeasonUpdateEvent(Season season) {
        this.season = season;
        this.cancelled = lIIIIlIIIl[0];
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Season getSeason() {
        return this.season;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    private static void llIIlIIIlll() {
        lIIIIlIIIl = new int[1];
        SeasonUpdateEvent.lIIIIlIIIl[0] = (0x20 ^ 0x4D ^ (0x56 ^ 0xF)) & (0 + 56 - -92 + 35 ^ 93 + 104 - 146 + 80 ^ -" ".length());
    }

    static {
        SeasonUpdateEvent.llIIlIIIlll();
        handlers = new HandlerList();
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}

