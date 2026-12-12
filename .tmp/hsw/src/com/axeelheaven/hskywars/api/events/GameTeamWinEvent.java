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
import com.axeelheaven.hskywars.arenas.team.Team;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class GameTeamWinEvent
extends Event
implements Cancellable {
    private final /* synthetic */ Arena arena;
    private /* synthetic */ boolean cancelled;
    private static /* synthetic */ HandlerList handlers;
    private static final /* synthetic */ int[] lllIllll;
    private final /* synthetic */ Team arenaTeam;

    public Team getArenaTeam() {
        return this.arenaTeam;
    }

    public GameTeamWinEvent(Team team, Arena arena) {
        this.arenaTeam = team;
        this.arena = arena;
        this.cancelled = lllIllll[0];
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Arena getArena() {
        return this.arena;
    }

    private static void lIlIIIIIIl() {
        lllIllll = new int[1];
        GameTeamWinEvent.lllIllll[0] = (0xD ^ 0x44 ^ (9 ^ 0x16)) & (0xF6 ^ 0xB4 ^ (0xA6 ^ 0xB2) ^ -" ".length());
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    static {
        GameTeamWinEvent.lIlIIIIIIl();
        handlers = new HandlerList();
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }
}

