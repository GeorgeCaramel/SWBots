/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Color
 *  org.bukkit.DyeColor
 *  org.bukkit.FireworkEffect
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.FireworkEffectMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.LeatherArmorMeta
 *  org.bukkit.inventory.meta.SkullMeta
 */
package com.axeelheaven.hskywars.util;

import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.FireworkEffect;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkEffectMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;

public class ItemBuilder {
    private static final /* synthetic */ int[] lIlIIllll;
    private /* synthetic */ ItemStack item;

    public ItemBuilder setInfinityDurability() {
        this.item.setDurability(lIlIIllll[2]);
        return this;
    }

    public ItemBuilder addEnchant(Enchantment enchantment, int n) {
        if (ItemBuilder.llllIIlIlI(n, lIlIIllll[0])) {
            return this;
        }
        ItemMeta itemMeta = this.item.getItemMeta();
        itemMeta.addEnchant(enchantment, n, lIlIIllll[0]);
        "".length();
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder setDurability(short s) {
        this.item.setDurability(s);
        return this;
    }

    public ItemBuilder removeLoreLine(int n) {
        ItemMeta itemMeta = this.item.getItemMeta();
        ArrayList arrayList = new ArrayList(itemMeta.getLore());
        if (!ItemBuilder.llllIIllII(n) || ItemBuilder.llllIIllIl(n, arrayList.size())) {
            return this;
        }
        arrayList.remove(n);
        "".length();
        itemMeta.setLore(arrayList);
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder setLoreLine(String string, int n) {
        ItemMeta itemMeta = this.item.getItemMeta();
        ArrayList<String> arrayList = new ArrayList<String>(itemMeta.getLore());
        arrayList.set(n, string);
        "".length();
        itemMeta.setLore(arrayList);
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder addEnchantments(Map<Enchantment, Integer> map) {
        this.item.addEnchantments(map);
        return this;
    }

    public ItemBuilder setName(String string) {
        ItemMeta itemMeta = this.item.getItemMeta();
        itemMeta.setDisplayName(ChatColor.translateAlternateColorCodes((char)lIlIIllll[1], (String)string));
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    private static void llllIIlIIl() {
        lIlIIllll = new int[9];
        ItemBuilder.lIlIIllll[0] = " ".length();
        ItemBuilder.lIlIIllll[1] = 0xE ^ 0x28;
        ItemBuilder.lIlIIllll[2] = 0xFFFFFFFF & Short.MAX_VALUE;
        ItemBuilder.lIlIIllll[3] = 44 + 3 - -3 + 116 ^ 100 + 123 - 140 + 77;
        ItemBuilder.lIlIIllll[4] = (0x52 ^ 0x33) & ~(0x5F ^ 0x3E);
        ItemBuilder.lIlIIllll[5] = "  ".length();
        ItemBuilder.lIlIIllll[6] = "   ".length();
        ItemBuilder.lIlIIllll[7] = 0xC6 ^ 0xC2;
        ItemBuilder.lIlIIllll[8] = 0xB8 ^ 0xBD;
    }

    public ItemBuilder clone() {
        return new ItemBuilder(this.item);
    }

    public ItemBuilder setMaterial(XMaterial xMaterial, byte by) {
        this.item.setType(xMaterial.parseMaterial());
        this.item.setDurability((short)by);
        return this;
    }

    public ItemBuilder addUnsafeEnchantment(Enchantment enchantment, int n) {
        if (ItemBuilder.llllIIlIlI(n, lIlIIllll[0])) {
            return this;
        }
        this.item.addUnsafeEnchantment(enchantment, n);
        return this;
    }

    public ItemBuilder setDyeColor(DyeColor dyeColor) {
        this.item.setDurability((short)dyeColor.getDyeData());
        return this;
    }

    private static boolean llllIIlIll(int n) {
        return n == 0;
    }

    public List<String> getLore() {
        return this.item.getItemMeta().getLore();
    }

    @Deprecated
    public ItemBuilder setWoolColor(DyeColor dyeColor) {
        if (ItemBuilder.llllIIlIll(this.item.getType().equals((Object)XMaterial.WHITE_WOOL.parseMaterial()) ? 1 : 0)) {
            return this;
        }
        this.item.setDurability((short)dyeColor.getDyeData());
        return this;
    }

    public ItemBuilder removeLoreLine(String string) {
        ItemMeta itemMeta = this.item.getItemMeta();
        ArrayList arrayList = new ArrayList(itemMeta.getLore());
        if (ItemBuilder.llllIIlIll(arrayList.contains(string) ? 1 : 0)) {
            return this;
        }
        arrayList.remove(string);
        "".length();
        itemMeta.setLore(arrayList);
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder removeEnchantment(Enchantment enchantment) {
        this.item.removeEnchantment(enchantment);
        "".length();
        return this;
    }

    public ItemBuilder addLoreLine(String string) {
        ItemMeta itemMeta = this.item.getItemMeta();
        ArrayList<String> arrayList = new ArrayList<String>();
        if (ItemBuilder.llllIIllll(itemMeta.hasLore() ? 1 : 0)) {
            arrayList = new ArrayList(itemMeta.getLore());
        }
        arrayList.add(ChatColor.translateAlternateColorCodes((char)lIlIIllll[1], (String)string));
        "".length();
        itemMeta.setLore(arrayList);
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder(XMaterial xMaterial, int n) {
        this.item = new ItemStack(xMaterial.parseMaterial(), n, (short)xMaterial.getData());
    }

    public ItemBuilder setSkullOwner(String string) {
        try {
            SkullMeta skullMeta = (SkullMeta)this.item.getItemMeta();
            skullMeta.setOwner(string);
            "".length();
            this.item.setItemMeta((ItemMeta)skullMeta);
            "".length();
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        "".length();
        if ((0x88 ^ 0x8C) <= ((0xEA ^ 0xC5) & ~(0x5F ^ 0x70))) {
            return null;
        }
        return this;
    }

    private static boolean llllIIlIlI(int n, int n2) {
        return n < n2;
    }

    public ItemBuilder(XMaterial xMaterial, int n, byte by) {
        this.item = new ItemStack(xMaterial.parseMaterial(), n, (short)by);
    }

    public ItemBuilder setFireworkCharge(Color color) {
        try {
            ItemMeta itemMeta = this.item.clone().getItemMeta();
            FireworkEffectMeta fireworkEffectMeta = (FireworkEffectMeta)itemMeta;
            FireworkEffect fireworkEffect = FireworkEffect.builder().withColor(color).build();
            fireworkEffectMeta.setEffect(fireworkEffect);
            this.item.setItemMeta((ItemMeta)fireworkEffectMeta);
            "".length();
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        "".length();
        if (null != null) {
            return null;
        }
        return this;
    }

    public ItemBuilder(XMaterial xMaterial) {
        this(xMaterial, lIlIIllll[0], xMaterial.getData());
    }

    public ItemStack build() {
        return this.item;
    }

    public ItemBuilder setLore(String ... stringArray) {
        ItemMeta itemMeta = this.item.getItemMeta();
        itemMeta.setLore(Arrays.asList(stringArray));
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder setItemStack(ItemStack itemStack) {
        this.item = itemStack.clone();
        return this;
    }

    public XMaterial getMaterial() {
        return XMaterial.matchXMaterial(this.item.getType());
    }

    private static boolean llllIIllll(int n) {
        return n != 0;
    }

    static {
        ItemBuilder.llllIIlIIl();
    }

    public ItemBuilder setLeatherArmorColor(Color color) {
        try {
            LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta)this.item.getItemMeta();
            leatherArmorMeta.setColor(color);
            this.item.setItemMeta((ItemMeta)leatherArmorMeta);
            "".length();
        }
        catch (ClassCastException classCastException) {
            // empty catch block
        }
        "".length();
        if ("   ".length() < 0) {
            return null;
        }
        return this;
    }

    public ItemBuilder setMaterial(XMaterial xMaterial) {
        this.item.setType(xMaterial.parseMaterial());
        return this;
    }

    public ItemBuilder(ItemStack itemStack) {
        this.item = itemStack;
    }

    private static boolean llllIIllIl(int n, int n2) {
        return n > n2;
    }

    private static boolean llllIIllII(int n) {
        return n >= 0;
    }

    public ItemBuilder setLore(List<String> list) {
        ItemMeta itemMeta = this.item.getItemMeta();
        itemMeta.setLore(list);
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder applyAttributes() {
        ItemMeta itemMeta = this.item.getItemMeta();
        ItemFlag[] itemFlagArray = new ItemFlag[lIlIIllll[3]];
        itemFlagArray[ItemBuilder.lIlIIllll[4]] = ItemFlag.HIDE_ATTRIBUTES;
        itemFlagArray[ItemBuilder.lIlIIllll[0]] = ItemFlag.HIDE_DESTROYS;
        itemFlagArray[ItemBuilder.lIlIIllll[5]] = ItemFlag.HIDE_ENCHANTS;
        itemFlagArray[ItemBuilder.lIlIIllll[6]] = ItemFlag.HIDE_PLACED_ON;
        itemFlagArray[ItemBuilder.lIlIIllll[7]] = ItemFlag.HIDE_POTION_EFFECTS;
        itemFlagArray[ItemBuilder.lIlIIllll[8]] = ItemFlag.HIDE_UNBREAKABLE;
        itemMeta.addItemFlags(itemFlagArray);
        this.item.setItemMeta(itemMeta);
        "".length();
        return this;
    }

    public ItemBuilder setAmount(int n) {
        this.item.setAmount(n);
        return this;
    }
}

