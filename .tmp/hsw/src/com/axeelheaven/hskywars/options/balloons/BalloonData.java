/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.scheduler.BukkitTask
 */
package com.axeelheaven.hskywars.options.balloons;

import com.axeelheaven.hskywars.options.balloons.Balloon;
import java.util.List;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

public class BalloonData {
    private final /* synthetic */ Balloon balloon;
    private final /* synthetic */ List<Block> blocks;
    private final /* synthetic */ List<Entity> entities;
    private final /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ Player player;

    public Player getPlayer() {
        return this.player;
    }

    public List<Entity> getEntities() {
        return this.entities;
    }

    public Balloon getBalloon() {
        return this.balloon;
    }

    public BukkitTask getBukkitTask() {
        return this.bukkitTask;
    }

    public List<Block> getBlocks() {
        return this.blocks;
    }

    public BalloonData(Player player, Balloon balloon, List<Entity> list, BukkitTask bukkitTask, List<Block> list2) {
        this.player = player;
        this.balloon = balloon;
        this.entities = list;
        this.bukkitTask = bukkitTask;
        this.blocks = list2;
    }
}

