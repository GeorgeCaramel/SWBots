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

import com.axeelheaven.hskywars.arenas.team.Team;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GameTeamReviveCancelEvent
extends Event
implements Cancellable {
    private final /* synthetic */ Player down;
    private final /* synthetic */ Player reviving;
    private static final /* synthetic */ int[] llllIIIlI;
    private /* synthetic */ boolean cancelled;
    private static /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Team team;

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Player getDown() {
        return this.down;
    }

    public GameTeamReviveCancelEvent(Player player, Player player2, Team team) {
        this.team = team;
        this.reviving = player;
        this.down = player2;
        this.cancelled = llllIIIlI[0];
    }

    public Player getReviving() {
        return this.reviving;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    static {
        GameTeamReviveCancelEvent.lIlllIllIll();
        handlers = new HandlerList();
    }

    private static void lIlllIllIll() {
        llllIIIlI = new int[1];
        GameTeamReviveCancelEvent.llllIIIlI[0] = (0xE1 ^ 0xB2) & ~(0xCF ^ 0x9C);
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Team getTeam() {
        return this.team;
    }
}

