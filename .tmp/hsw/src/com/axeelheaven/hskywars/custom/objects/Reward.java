/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.custom.objects;

import com.axeelheaven.hskywars.custom.objects.RewardType;

public class Reward {
    private final /* synthetic */ int levelRequired;
    private final /* synthetic */ double reward;
    private final /* synthetic */ RewardType rewardType;

    public RewardType getRewardType() {
        return this.rewardType;
    }

    public Reward(RewardType rewardType, int n, double d) {
        this.rewardType = rewardType;
        this.levelRequired = n;
        this.reward = d;
    }

    public int getLevelRequired() {
        return this.levelRequired;
    }

    public double getReward() {
        return this.reward;
    }
}

