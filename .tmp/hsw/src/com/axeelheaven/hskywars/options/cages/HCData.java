/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.cages;

import com.axeelheaven.hskywars.options.cages.HCage;

public class HCData {
    private /* synthetic */ int taskID;
    private /* synthetic */ HCage cage;

    public void setTaskID(int n) {
        this.taskID = n;
    }

    public HCData(HCage hCage, int n) {
        this.cage = hCage;
        this.taskID = n;
    }

    public HCData(HCage hCage) {
        this.cage = hCage;
    }

    public int getTaskID() {
        return this.taskID;
    }

    public HCData(int n) {
        this.taskID = n;
    }

    public HCage getCage() {
        return this.cage;
    }

    public void setCage(HCage hCage) {
        this.cage = hCage;
    }
}

