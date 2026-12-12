/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.entity.PlayerDeathEvent
 */
package com.axeelheaven.hskywars.nms;

import com.axeelheaven.hskywars.HSkyWars;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.PlayerDeathEvent;

public interface NMSInterface {
    public void displayParticle(Location var1, String var2, float var3, float var4, float var5, float var6, int var7, double var8);

    public boolean isParticle(String var1);

    public void load(HSkyWars var1);

    public void readPacket(Player var1);

    public void followPlayer(Player var1, Entity var2, double var3);

    public void openChest(Location var1, boolean var2);

    public void moveDragon(Entity var1, double var2, double var4, double var6, float var8, float var9);

    public void sendActionBar(Player var1, String var2);

    public void removePacket(Player var1);

    public void destroyEntity(Entity var1);

    public void displayParticle(Location var1, String var2, float var3, float var4, float var5, float var6, int var7);

    public void removeArrows(Player var1);

    public Entity getEntityName(PlayerDeathEvent var1);

    public void displayParticle(Player var1, String var2, float var3, float var4, float var5, float var6, int var7);

    public void sendTitle(Player var1, String var2, String var3, int var4, int var5, int var6);

    public boolean isSound(String var1);
}

