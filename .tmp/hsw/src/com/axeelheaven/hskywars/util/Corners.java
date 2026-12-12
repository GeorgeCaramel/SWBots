/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.axeelheaven.hskywars.util;

import org.bukkit.Location;

public class Corners {
    private /* synthetic */ String name;
    private /* synthetic */ Location center;
    private /* synthetic */ Location first;
    private /* synthetic */ Location second;

    public Corners(String string) {
        this.name = string;
    }

    public Corners(Location location, Location location2, Location location3) {
        this.first = location;
        this.second = location2;
        this.center = location3;
    }

    public void setName(String string) {
        this.name = string;
    }

    public void setCenter(Location location) {
        this.center = location;
    }

    public Location getFirst() {
        return this.first;
    }

    public String getName() {
        return this.name;
    }

    public void setFirst(Location location) {
        this.first = location;
    }

    public Corners(Location location, Location location2) {
        this.first = location;
        this.second = location2;
    }

    public void setSecond(Location location) {
        this.second = location;
    }

    public Location getSecond() {
        return this.second;
    }

    public Location getCenter() {
        return this.center;
    }

    public Corners() {
    }

    public Corners(Location location, Location location2, String string) {
        this.first = location;
        this.second = location2;
        this.name = string;
    }

    public Corners(Location location, Location location2, Location location3, String string) {
        this.first = location;
        this.second = location2;
        this.center = location3;
        this.name = string;
    }
}

