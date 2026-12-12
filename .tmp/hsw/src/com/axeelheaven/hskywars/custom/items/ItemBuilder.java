/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.command.CommandSender
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.axeelheaven.hskywars.custom.items;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.items.ItemAction;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemBuilder {
    private final /* synthetic */ int slot;
    private final /* synthetic */ byte data;
    private final /* synthetic */ Material material;
    private final /* synthetic */ boolean itemsFlags;
    private final /* synthetic */ String actions;
    private final /* synthetic */ List<String> lore;
    private final /* synthetic */ ItemStack item;
    private final /* synthetic */ String section;
    private final /* synthetic */ String name;
    private final /* synthetic */ List<String> enchantments;
    private static final /* synthetic */ int[] lIIllIll;
    private static final /* synthetic */ String[] llllIll;
    private final /* synthetic */ int amount;
    private final /* synthetic */ HSkyWars plugin;

    private static void llIIlIIlI() {
        llllIll = new String[lIIllIll[18]];
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[0]] = ItemBuilder.lIlIlIllI("2TjW65W/Q5I=", "RCjLW");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[1]] = ItemBuilder.lIlIlIllI("NDPb0ZPmwYU=", "Wjrss");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[2]] = ItemBuilder.lIlIlIllI("dJqjz7f1yPg=", "xgAPK");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[3]] = ItemBuilder.lIlIlllIl("", "ElvIi");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[4]] = ItemBuilder.lIlIllllI("4kS38b3xGsE=", "vQybj");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[5]] = ItemBuilder.lIlIlllIl("aRkHNiQHcA==", "SJWzm");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[6]] = ItemBuilder.lIlIllllI("au3ydTNTmWios8q9ffBWAw==", "iHgRF");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[7]] = ItemBuilder.lIlIlIllI("QTCr0sstWBc=", "QeIIA");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[8]] = ItemBuilder.lIlIllllI("in2ldnyv4G0+j4/Ivz/OUw==", "mkXGo");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[9]] = ItemBuilder.lIlIlllIl("RTcnMTYH", "kDLDZ");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[10]] = ItemBuilder.lIlIlllIl("Xg==", "epPEf");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[11]] = ItemBuilder.lIlIllllI("AxXW2CfrFoE=", "OJugq");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[12]] = ItemBuilder.lIlIlIllI("OWi74ugSUq8=", "AuSRQ");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[13]] = ItemBuilder.lIlIllllI("SHe/hwmBCeM=", "TyGkC");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[14]] = ItemBuilder.lIlIlllIl("REseHAwTSxcWBxVLHRYWRg4LEBESSg==", "fksyb");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[15]] = ItemBuilder.lIlIlIllI("fItPK5qYNQs=", "junhm");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[16]] = ItemBuilder.lIlIlllIl("UVUKNwUdEVk8HxYGWTYfB1UcIBkAAVc=", "suyXp");
        ItemBuilder.llllIll[ItemBuilder.lIIllIll[17]] = ItemBuilder.lIlIllllI("U1RwQw09kRo=", "OSPhz");
    }

    public void setItem(Player player) {
        player.getInventory().setItem(this.slot, this.item.clone());
    }

    public ItemBuilder(HSkyWars hSkyWars, String string, Material material, byte by, int n, int n2, String string2, List<String> list, List<String> list2, boolean bl, List<String> list3) {
        this.plugin = hSkyWars;
        this.section = string;
        this.material = material;
        this.data = by;
        this.amount = n;
        this.slot = n2;
        this.name = string2;
        this.lore = list;
        this.enchantments = list2;
        this.itemsFlags = bl;
        if (ItemBuilder.llIlllIll(list3.isEmpty() ? 1 : 0)) {
            this.actions = null;
            "".length();
            if (((133 + 40 - 165 + 183 ^ 102 + 151 - 99 + 6) & (0xEC ^ 0x88 ^ (0xFA ^ 0x81) ^ -" ".length())) != 0) {
                throw null;
            }
        } else {
            this.actions = String.valueOf(list3).replace(llllIll[lIIllIll[0]], llllIll[lIIllIll[1]]).replace(llllIll[lIIllIll[2]], llllIll[lIIllIll[3]]).replace(llllIll[lIIllIll[4]], llllIll[lIIllIll[5]]);
        }
        this.item = this.build().clone();
    }

    private static boolean lllIIIlll(Object object) {
        return object == null;
    }

    static {
        ItemBuilder.llIlllIlI();
        ItemBuilder.llIIlIIlI();
    }

    private static boolean llIlllIll(int n) {
        return n != 0;
    }

    private static boolean lllIIIIIl(Object object) {
        return object != null;
    }

    private ItemStack build() {
        ItemStack itemStack;
        String[] stringArray;
        if (ItemBuilder.llIlllIll(this.material.equals((Object)XMaterial.PLAYER_HEAD.parseMaterial()) ? 1 : 0) && ItemBuilder.llIlllIll(this.plugin.getItems().isSet(String.valueOf(new StringBuilder().append(llllIll[lIIllIll[6]]).append(this.section).append(llllIll[lIIllIll[7]]))) ? 1 : 0)) {
            stringArray = this.plugin.getItems().getString(String.valueOf(new StringBuilder().append(llllIll[lIIllIll[8]]).append(this.section).append(llllIll[lIIllIll[9]]))).split(llllIll[lIIllIll[10]]);
            itemStack = this.plugin.getUtil().getCustomHead(stringArray[lIIllIll[0]], stringArray[lIIllIll[1]], lIIllIll[1], null);
            "".length();
            if ("   ".length() > "   ".length()) {
                return null;
            }
        } else {
            itemStack = new ItemStack(this.material, this.amount, (short)this.data);
        }
        stringArray = itemStack.getItemMeta();
        stringArray.setDisplayName(this.plugin.text(this.name));
        ArrayList arrayList = new ArrayList();
        this.lore.forEach(string -> {
            arrayList.add(this.plugin.text((String)string));
            "".length();
        });
        stringArray.setLore(arrayList);
        if (ItemBuilder.llIlllIll(this.itemsFlags ? 1 : 0)) {
            ItemFlag[] itemFlagArray = new ItemFlag[lIIllIll[6]];
            itemFlagArray[ItemBuilder.lIIllIll[0]] = ItemFlag.HIDE_ATTRIBUTES;
            itemFlagArray[ItemBuilder.lIIllIll[1]] = ItemFlag.HIDE_DESTROYS;
            itemFlagArray[ItemBuilder.lIIllIll[2]] = ItemFlag.HIDE_ENCHANTS;
            itemFlagArray[ItemBuilder.lIIllIll[3]] = ItemFlag.HIDE_PLACED_ON;
            itemFlagArray[ItemBuilder.lIIllIll[4]] = ItemFlag.HIDE_POTION_EFFECTS;
            itemFlagArray[ItemBuilder.lIIllIll[5]] = ItemFlag.HIDE_UNBREAKABLE;
            stringArray.addItemFlags(itemFlagArray);
        }
        itemStack.setItemMeta((ItemMeta)stringArray);
        "".length();
        this.enchantments.forEach(string -> {
            String[] stringArray = string.split(llllIll[lIIllIll[17]]);
            itemStack.addUnsafeEnchantment(Enchantment.getByName((String)stringArray[lIIllIll[0]].toUpperCase()), Integer.parseInt(stringArray[lIIllIll[1]]));
        });
        return itemStack;
    }

    public void remove(Player player) {
        ItemStack[] itemStackArray = new ItemStack[lIIllIll[1]];
        itemStackArray[ItemBuilder.lIIllIll[0]] = this.item;
        player.getInventory().removeItem(itemStackArray);
        "".length();
    }

    public String getSection() {
        return this.section;
    }

    private static boolean lllIIIlIl(int n, int n2) {
        return n < n2;
    }

    private static boolean lllIIlIII(int n) {
        return n == 0;
    }

    private static String lIlIlIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIllIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIlIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public int getSlot() {
        return this.slot;
    }

    public ItemStack getItem() {
        return this.item;
    }

    /*
     * Unable to fully structure code
     */
    public void onInteract(Player var1_1) {
        if (!ItemBuilder.lllIIIIIl(this.actions) || ItemBuilder.llIlllIll((int)this.actions.isEmpty())) {
            return;
        }
        var3_3 = var2_2 = this.actions.split(ItemBuilder.llllIll[ItemBuilder.lIIllIll[11]]);
        var4_4 = var3_3.length;
        var5_5 = ItemBuilder.lIIllIll[0];
        while (ItemBuilder.lllIIIlIl(var5_5, var4_4)) {
            block17: {
                block16: {
                    var6_6 = var3_3[var5_5];
                    var7_7 = var6_6.split(ItemBuilder.llllIll[ItemBuilder.lIIllIll[12]]);
                    if (!ItemBuilder.lllIIIlIl(var7_7.length, ItemBuilder.lIIllIll[2])) break block16;
                    "".length();
                    if (((90 + 78 - 126 + 96 ^ 87 + 60 - 138 + 187) & (96 + 4 - 91 + 200 ^ 50 + 99 - 92 + 102 ^ -" ".length())) != 0) {
                        return;
                    }
                    break block17;
                }
                var8_8 = ItemAction.valueOf(var7_7[ItemBuilder.lIIllIll[0]].toUpperCase());
                var9_9 = this.plugin.text(var1_1, var7_7[ItemBuilder.lIIllIll[1]]);
                if (ItemBuilder.llIlllIll((int)var8_8.equals((Object)ItemAction.COMMAND))) {
                    if (ItemBuilder.llIlllIll((int)var1_1.isOp())) {
                        this.plugin.getServer().dispatchCommand((CommandSender)var1_1, this.plugin.text(var1_1, var9_9));
                        "".length();
                        "".length();
                        if ((72 ^ 76) <= 0) {
                            return;
                        }
                    } else {
                        var1_1.setOp(ItemBuilder.lIIllIll[1]);
                        this.plugin.getServer().dispatchCommand((CommandSender)var1_1, this.plugin.text(var1_1, var9_9));
                        "".length();
                        var1_1.setOp(ItemBuilder.lIIllIll[0]);
                    }
                }
                if (ItemBuilder.llIlllIll((int)var8_8.equals((Object)ItemAction.MESSAGE))) {
                    var1_1.sendMessage(this.plugin.text(var1_1, var9_9));
                }
                if (!ItemBuilder.llIlllIll((int)var8_8.equals((Object)ItemAction.OPEN))) ** GOTO lbl50
                var10_10 = this.plugin.getMenuManager().getMenu(var1_1, var9_9);
                if (ItemBuilder.lllIIIlll(var10_10)) {
                    var1_1.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(ItemBuilder.llllIll[ItemBuilder.lIIllIll[13]]).append(var9_9).append(ItemBuilder.llllIll[ItemBuilder.lIIllIll[14]])));
                    "".length();
                    if (" ".length() >= "  ".length()) {
                        return;
                    }
                } else {
                    var10_10.open();
                    "".length();
lbl50:
                    // 2 sources

                    if (ItemBuilder.llIlllIll((int)var8_8.equals((Object)ItemAction.SERVER))) {
                        this.plugin.getGameManager().connect(var1_1, var9_9);
                    }
                    if (ItemBuilder.llIlllIll((int)var8_8.equals((Object)ItemAction.SOUND))) {
                        if (ItemBuilder.lllIIlIII((int)this.plugin.getNmsInterface().isSound(var9_9))) {
                            Bukkit.getConsoleSender().sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(ItemBuilder.llllIll[ItemBuilder.lIIllIll[15]]).append(var9_9).append(ItemBuilder.llllIll[ItemBuilder.lIIllIll[16]])));
                            "".length();
                            if (null != null) {
                                return;
                            }
                        } else {
                            var1_1.playSound(var1_1.getLocation(), Sound.valueOf((String)var9_9.toUpperCase()), 1.0f, 1.0f);
                        }
                    }
                }
            }
            ++var5_5;
            "".length();
            if (" ".length() >= -" ".length()) continue;
            return;
        }
    }

    private static String lIlIlllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIllIll[0];
        while (ItemBuilder.lllIIIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIlllIlI() {
        lIIllIll = new int[19];
        ItemBuilder.lIIllIll[0] = (18 + 18 - -97 + 21 ^ 53 + 163 - 51 + 7) & (0xDD ^ 0x96 ^ (0xE5 ^ 0x98) ^ -" ".length());
        ItemBuilder.lIIllIll[1] = " ".length();
        ItemBuilder.lIIllIll[2] = "  ".length();
        ItemBuilder.lIIllIll[3] = "   ".length();
        ItemBuilder.lIIllIll[4] = 0x89 ^ 0x8D;
        ItemBuilder.lIIllIll[5] = 6 + 86 - -7 + 45 ^ 98 + 75 - 54 + 30;
        ItemBuilder.lIIllIll[6] = 0x33 ^ 0x35;
        ItemBuilder.lIIllIll[7] = 0x53 ^ 8 ^ (0x3A ^ 0x66);
        ItemBuilder.lIIllIll[8] = 0xD ^ 0x15 ^ (0xB1 ^ 0xA1);
        ItemBuilder.lIIllIll[9] = 0x18 ^ 0x11;
        ItemBuilder.lIIllIll[10] = 0x69 ^ 0x7F ^ (0xDE ^ 0xC2);
        ItemBuilder.lIIllIll[11] = 0x4B ^ 0x40;
        ItemBuilder.lIIllIll[12] = 0x71 ^ 0x78 ^ (0x96 ^ 0x93);
        ItemBuilder.lIIllIll[13] = 35 + 134 - 79 + 59 ^ 115 + 120 - 122 + 39;
        ItemBuilder.lIIllIll[14] = 0x90 ^ 0x9E;
        ItemBuilder.lIIllIll[15] = 0xE8 ^ 0x8F ^ (0x50 ^ 0x38);
        ItemBuilder.lIIllIll[16] = 0x58 ^ 0x48;
        ItemBuilder.lIIllIll[17] = 81 + 54 - 88 + 137 ^ 42 + 166 - 152 + 113;
        ItemBuilder.lIIllIll[18] = 0xC9 ^ 0xA1 ^ (0x16 ^ 0x6C);
    }
}

