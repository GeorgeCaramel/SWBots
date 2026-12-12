/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.GameMode
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.potion.PotionEffect
 */
package com.axeelheaven.hskywars.database;

import java.util.Collection;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

public class InventoryData {
    private /* synthetic */ ItemStack[] enderContents;
    private /* synthetic */ double health;
    private /* synthetic */ float exp;
    private /* synthetic */ ItemStack[] armorContents;
    private /* synthetic */ Collection<PotionEffect> potionEffects;
    private /* synthetic */ boolean allowFlight;
    private /* synthetic */ double maxHealth;
    private /* synthetic */ boolean flight;
    private /* synthetic */ int level;
    private /* synthetic */ int fireTick;
    private /* synthetic */ int heldItemSlot;
    private /* synthetic */ GameMode gameMode;
    private /* synthetic */ int food;
    private /* synthetic */ ItemStack[] inventory;

    public int getHeldItemSlot() {
        return this.heldItemSlot;
    }

    public void save(Player player) {
        this.inventory = (ItemStack[])player.getInventory().getContents().clone();
        this.heldItemSlot = player.getInventory().getHeldItemSlot();
        this.armorContents = (ItemStack[])player.getInventory().getArmorContents().clone();
        this.enderContents = (ItemStack[])player.getEnderChest().getContents().clone();
        this.level = player.getLevel();
        this.exp = player.getExp();
        this.food = player.getFoodLevel();
        this.maxHealth = player.getMaxHealth();
        this.health = player.getHealth();
        this.potionEffects = player.getActivePotionEffects();
        this.allowFlight = player.getAllowFlight();
        this.flight = player.isFlying();
        this.gameMode = player.getGameMode();
        this.fireTick = player.getFireTicks();
    }

    public int getFood() {
        return this.food;
    }

    public ItemStack[] getEnderContents() {
        return this.enderContents;
    }

    public float getExp() {
        return this.exp;
    }

    public void load(Player player) {
        if (InventoryData.llIIlllIllI(this.inventory)) {
            player.getInventory().setContents((ItemStack[])this.inventory.clone());
        }
        player.getInventory().setHeldItemSlot(this.heldItemSlot);
        if (InventoryData.llIIlllIllI(this.armorContents)) {
            player.getInventory().setArmorContents((ItemStack[])this.armorContents.clone());
        }
        if (InventoryData.llIIlllIllI(this.enderContents)) {
            player.getEnderChest().setContents((ItemStack[])this.enderContents.clone());
        }
        player.setLevel(this.level);
        player.setExp(this.exp);
        player.setFoodLevel(this.food);
        player.setMaxHealth(this.maxHealth);
        player.setHealth(this.health);
        if (InventoryData.llIIlllIllI(this.potionEffects)) {
            player.getActivePotionEffects().forEach(potionEffect -> player.removePotionEffect(potionEffect.getType()));
            Player player2 = player;
            player2.getClass();
            "".length();
            this.potionEffects.forEach(arg_0 -> ((Player)player2).addPotionEffect(arg_0));
        }
        player.setAllowFlight(this.allowFlight);
        player.setFlying(this.flight);
        if (InventoryData.llIIlllIllI(this.gameMode)) {
            player.setGameMode(this.gameMode);
        }
        player.setFireTicks(this.fireTick);
        player.updateInventory();
        player.closeInventory();
    }

    public void setArmorContents(ItemStack[] itemStackArray) {
        this.armorContents = itemStackArray;
    }

    public int getLevel() {
        return this.level;
    }

    public boolean isFlight() {
        return this.flight;
    }

    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }

    public ItemStack[] getArmorContents() {
        return this.armorContents;
    }

    public Collection<PotionEffect> getPotionEffects() {
        return this.potionEffects;
    }

    public void setMaxHealth(double d) {
        this.maxHealth = d;
    }

    public void setFlight(boolean bl) {
        this.flight = bl;
    }

    public ItemStack[] getInventory() {
        return this.inventory;
    }

    public int getFireTick() {
        return this.fireTick;
    }

    public boolean isAllowFlight() {
        return this.allowFlight;
    }

    private static boolean llIIlllIllI(Object object) {
        return object != null;
    }

    public void setHealth(double d) {
        this.health = d;
    }

    public void setLevel(int n) {
        this.level = n;
    }

    public void setInventory(ItemStack[] itemStackArray) {
        this.inventory = itemStackArray;
    }

    public void setHeldItemSlot(int n) {
        this.heldItemSlot = n;
    }

    public GameMode getGameMode() {
        return this.gameMode;
    }

    public double getMaxHealth() {
        return this.maxHealth;
    }

    public void setExp(float f) {
        this.exp = f;
    }

    public void setEnderContents(ItemStack[] itemStackArray) {
        this.enderContents = itemStackArray;
    }

    public void setFireTick(int n) {
        this.fireTick = n;
    }

    public void setPotionEffects(Collection<PotionEffect> collection) {
        this.potionEffects = collection;
    }

    public void setAllowFlight(boolean bl) {
        this.allowFlight = bl;
    }

    public void setFood(int n) {
        this.food = n;
    }

    public double getHealth() {
        return this.health;
    }
}

