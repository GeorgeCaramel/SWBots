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

public class GameTeamReviveEvent
extends Event
implements Cancellable {
    private static final /* synthetic */ int[] lIIIlIIllI;
    private /* synthetic */ boolean cancelled;
    private final /* synthetic */ Player reviving;
    private static /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Player down;
    private final /* synthetic */ Team team;

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public Player getDown() {
        return this.down;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Player getReviving() {
        return this.reviving;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    private static void llIlIIIIIll() {
        lIIIlIIllI = new int[1];
        GameTeamReviveEvent.lIIIlIIllI[0] = (0x2C ^ 0x69 ^ (0x13 ^ 0x78)) & (0xA8 ^ 0x91 ^ (0x9C ^ 0x8B) ^ -" ".length());
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    static {
        GameTeamReviveEvent.llIlIIIIIll();
        handlers = new HandlerList();
    }

    public GameTeamReviveEvent(Player player, Player player2, Team team) {
        this.team = team;
        this.reviving = player;
        this.down = player2;
        this.cancelled = lIIIlIIllI[0];
    }

    public Team getTeam() {
        return this.team;
    }
}

