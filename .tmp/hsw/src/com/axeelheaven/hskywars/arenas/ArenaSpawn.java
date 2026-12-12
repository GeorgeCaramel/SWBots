/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.axeelheaven.hskywars.arenas;

import org.bukkit.Location;

public class ArenaSpawn {
    private /* synthetic */ boolean used;
    private /* synthetic */ int position;
    private /* synthetic */ Location location;

    public ArenaSpawn(Location location, int n, boolean bl) {
        this.location = location;
        this.used = bl;
        this.position = n;
    }

    public Location getLocation() {
        return this.location;
    }

    public int getPosition() {
        return this.position;
    }

    public ArenaSpawn setUsed(boolean bl) {
        this.used = bl;
        return this;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public boolean isUsed() {
        return this.used;
    }
}

