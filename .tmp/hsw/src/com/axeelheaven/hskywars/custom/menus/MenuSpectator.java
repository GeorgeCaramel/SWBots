/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.custom.menus.MenuIcon;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.custom.menus.MenuType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.ItemBuilder;
import com.axeelheaven.hskywars.util.NBTEditor;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class MenuSpectator
implements MenuInterface,
Listener {
    private final /* synthetic */ String name;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ MenuType menuType;
    private static final /* synthetic */ String[] lIIIIllIIl;
    private static final /* synthetic */ int[] lIIIIllIll;
    private /* synthetic */ Inventory inventory;
    private final /* synthetic */ FileConfiguration config;
    private final /* synthetic */ Player player;

    @Override
    public MenuInterface update(int n) {
        return this;
    }

    @Override
    public HashMap<Integer, MenuIcon> getIcons() {
        return null;
    }

    @Override
    public MenuInterface update() {
        return this;
    }

    @Override
    public MenuInterface onClose(InventoryCloseEvent inventoryCloseEvent) {
        return this;
    }

    private static boolean llIIllIlIlI(Object object) {
        return object != null;
    }

    @Override
    public FileConfiguration getConfig() {
        return this.config;
    }

    private static String llIIlIlllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIllIll[0];
        while (MenuSpectator.llIIllIllIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @Override
    public MenuType getType() {
        return this.menuType;
    }

    private static String llIIlIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIIllIIIIl() {
        lIIIIllIIl = new String[lIIIIllIll[12]];
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[0]] = MenuSpectator.llIIlIlllIl("Ywo+CQ==", "MsSeq");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[1]] = MenuSpectator.llIIlIlllIl("", "geLIv");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[2]] = MenuSpectator.llIIlIlllIl("AQMvMj4cAisuDxwELTs1", "hmYWP");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[3]] = MenuSpectator.llIIlIllllI("LvBU4SXyMHzKBHRx++u7EwXynxCGS9yL", "LVkmd");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[4]] = MenuSpectator.llIIlIllllI("KdMIwNjFl70=", "KShCs");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[5]] = MenuSpectator.llIIlIlllll("aGA+KerxJRuWG+G/qMtmMWRG7rJB9ZRF", "HeewB");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[6]] = MenuSpectator.llIIlIlllll("yFI4PoKprULZ+VqB7UHUzQ==", "JpgRr");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[7]] = MenuSpectator.llIIlIllllI("NMjOK8qPoQvwhulmgmpLGQ==", "EeGiy");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[8]] = MenuSpectator.llIIlIllllI("+61AfJ8rDUE=", "bScLJ");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[9]] = MenuSpectator.llIIlIllllI("9tsCRKscRAY=", "XorDn");
        MenuSpectator.lIIIIllIIl[MenuSpectator.lIIIIllIll[11]] = MenuSpectator.llIIlIlllIl("WTIdNRwRMkY=", "eZxTp");
    }

    @Override
    public MenuInterface open() {
        HData hData = this.plugin.getGameManager().getData(this.player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        this.inventory = Bukkit.createInventory(null, (int)this.plugin.getUtil().getInventorySize(arena.getPlayers().size()), (String)this.plugin.text(this.player, this.config.getString(lIIIIllIIl[lIIIIllIll[2]])));
        ArrayList<String> arrayList = new ArrayList<String>();
        arena.getPlayers().forEach(player -> {
            arrayList.add(player.getName());
            "".length();
        });
        Iterator<String> iterator = this.plugin.getUtil().orderAtoZ(arrayList).iterator();
        while (MenuSpectator.llIIllIlIIl(iterator.hasNext() ? 1 : 0)) {
            String string2 = iterator.next();
            Player player2 = Bukkit.getPlayer((String)string2);
            HData hData2 = this.plugin.getGameManager().getData(player2);
            ItemBuilder itemBuilder = new ItemBuilder(XMaterial.PLAYER_HEAD, lIIIIllIll[1], XMaterial.PLAYER_HEAD.getData());
            itemBuilder.setName(this.config.getString(lIIIIllIIl[lIIIIllIll[3]]).replace(lIIIIllIIl[lIIIIllIll[4]], string2));
            "".length();
            itemBuilder.setSkullOwner(string2);
            "".length();
            this.config.getStringList(lIIIIllIIl[lIIIIllIll[5]]).forEach(string -> {
                itemBuilder.addLoreLine(this.plugin.text(this.player, string.replace(lIIIIllIIl[lIIIIllIll[8]], String.valueOf(hData2.getInteger(DataType.GAME_KILLS))).replace(lIIIIllIIl[lIIIIllIll[9]], this.plugin.getUtil().getDecimalFormat().format((double)(player2.getFoodLevel() / lIIIIllIll[10]) * 100.0)).replace(lIIIIllIIl[lIIIIllIll[11]], this.plugin.getUtil().getDecimalFormat().format(player2.getHealth() / player2.getMaxHealth() * 100.0))));
                "".length();
            });
            ItemStack[] itemStackArray = new ItemStack[lIIIIllIll[1]];
            Object[] objectArray = new Object[lIIIIllIll[1]];
            objectArray[MenuSpectator.lIIIIllIll[0]] = lIIIIllIIl[lIIIIllIll[6]];
            itemStackArray[MenuSpectator.lIIIIllIll[0]] = NBTEditor.setItemTag(itemBuilder.build(), string2, objectArray);
            this.inventory.addItem(itemStackArray);
            "".length();
            "".length();
            if (((0x60 ^ 0x5C) & ~(0x81 ^ 0xBD)) >= ((0x24 ^ 0xB) & ~(0x8D ^ 0xA2))) continue;
            return null;
        }
        this.player.openInventory(this.inventory);
        "".length();
        return this;
    }

    public MenuSpectator(HSkyWars hSkyWars, Player player, File file, MenuType menuType) {
        this.plugin = hSkyWars;
        this.menuType = menuType;
        this.player = player;
        this.config = YamlConfiguration.loadConfiguration((File)file);
        this.name = file.getName().replace(lIIIIllIIl[lIIIIllIll[0]], lIIIIllIIl[lIIIIllIll[1]]);
    }

    @Override
    public MenuInterface close() {
        this.player.closeInventory();
        return this;
    }

    @Override
    public MenuInterface onClick(InventoryClickEvent inventoryClickEvent) {
        if (MenuSpectator.llIIllIlIIl(inventoryClickEvent.getInventory().equals(this.inventory) ? 1 : 0)) {
            Player player = (Player)inventoryClickEvent.getWhoClicked();
            if (MenuSpectator.llIIllIlIlI(inventoryClickEvent.getCurrentItem()) && MenuSpectator.llIIllIlIIl(inventoryClickEvent.getCurrentItem().getType().equals((Object)XMaterial.PLAYER_HEAD.parseMaterial()) ? 1 : 0)) {
                Object[] objectArray = new Object[lIIIIllIll[1]];
                objectArray[MenuSpectator.lIIIIllIll[0]] = lIIIIllIIl[lIIIIllIll[7]];
                String string = NBTEditor.getString(inventoryClickEvent.getCurrentItem(), objectArray);
                player.teleport(Bukkit.getPlayer((String)string).getLocation());
                "".length();
            }
        }
        return this;
    }

    private static void llIIllIlIII() {
        lIIIIllIll = new int[13];
        MenuSpectator.lIIIIllIll[0] = (0x96 ^ 0xAF ^ (0x52 ^ 0x30)) & (0x9B ^ 0xAA ^ (0xD7 ^ 0xBD) ^ -" ".length());
        MenuSpectator.lIIIIllIll[1] = " ".length();
        MenuSpectator.lIIIIllIll[2] = "  ".length();
        MenuSpectator.lIIIIllIll[3] = "   ".length();
        MenuSpectator.lIIIIllIll[4] = 0x66 ^ 0xE ^ (0x6E ^ 2);
        MenuSpectator.lIIIIllIll[5] = 0x3D ^ 0x38;
        MenuSpectator.lIIIIllIll[6] = 0x6C ^ 0x6A;
        MenuSpectator.lIIIIllIll[7] = 120 + 79 - 117 + 98 ^ 128 + 136 - 166 + 81;
        MenuSpectator.lIIIIllIll[8] = 0x12 ^ 0x1A;
        MenuSpectator.lIIIIllIll[9] = 39 + 167 - 152 + 129 ^ 149 + 82 - 118 + 77;
        MenuSpectator.lIIIIllIll[10] = 199 + 105 - 266 + 173 ^ 104 + 174 - 160 + 81;
        MenuSpectator.lIIIIllIll[11] = 0xD8 ^ 0x92 ^ (0x22 ^ 0x62);
        MenuSpectator.lIIIIllIll[12] = 9 ^ 0x69 ^ (0x2E ^ 0x45);
    }

    static {
        MenuSpectator.llIIllIlIII();
        MenuSpectator.llIIllIIIIl();
    }

    @Override
    public String getName() {
        return this.name;
    }

    private static boolean llIIllIlIIl(int n) {
        return n != 0;
    }

    private static String llIIlIlllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIllIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIllIllIl(int n, int n2) {
        return n < n2;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }
}

