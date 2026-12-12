/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.arenas.events;

import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.events.EventType;

public abstract class MatchEvent {
    private final /* synthetic */ EventType eventType;
    private /* synthetic */ int seconds;
    private final /* synthetic */ boolean repeat;

    public int getSeconds() {
        return this.seconds;
    }

    protected MatchEvent(EventType eventType, boolean bl, int n) {
        this.eventType = eventType;
        this.repeat = bl;
        this.seconds = n;
    }

    public void setSeconds(int n) {
        this.seconds = n;
    }

    public abstract void cancel(Arena var1);

    public boolean isRepeat() {
        return this.repeat;
    }

    public abstract int getInitialSeconds();

    public abstract void execute(Arena var1);

    public abstract MatchEvent clone();

    public abstract boolean executed();

    public EventType getEventType() {
        return this.eventType;
    }
}

