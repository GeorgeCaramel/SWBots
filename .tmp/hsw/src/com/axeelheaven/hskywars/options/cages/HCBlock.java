/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.axeelheaven.hskywars.options.cages;

import org.bukkit.Material;

public class HCBlock {
    private final /* synthetic */ double z;
    private final /* synthetic */ double x;
    private final /* synthetic */ Material material;
    private final /* synthetic */ byte data;
    private final /* synthetic */ double y;

    public double getY() {
        return this.y;
    }

    public byte getData() {
        return this.data;
    }

    public double getZ() {
        return this.z;
    }

    public double getX() {
        return this.x;
    }

    public HCBlock(Material material, byte by, double d, double d2, double d3) {
        this.material = material;
        this.data = by;
        this.x = d;
        this.y = d2;
        this.z = d3;
    }

    public Material getMaterial() {
        return this.material;
    }
}

