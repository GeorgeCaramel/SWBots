/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.exception.HMenuException;
import com.axeelheaven.hskywars.custom.menus.MenuIcon;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.custom.menus.MenuType;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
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
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.ItemMeta;

public class MenuCustom
implements MenuInterface {
    private final /* synthetic */ MenuType menuType;
    private static final /* synthetic */ String[] lIIIllIIII;
    private static final /* synthetic */ int[] lIIIllIlII;
    private final /* synthetic */ Inventory inventory;
    private final /* synthetic */ FileConfiguration config;
    private final /* synthetic */ HashMap<Integer, MenuIcon> menuIcons;
    private final /* synthetic */ String name;
    private final /* synthetic */ Player player;

    private static boolean llIlIlIlIll(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public MenuInterface update(int n) {
        MenuIcon menuIcon = this.menuIcons.get(n);
        ItemMeta itemMeta = this.inventory.getItem(n).getItemMeta();
        itemMeta.setLore(menuIcon.getLore());
        itemMeta.setDisplayName(menuIcon.getName());
        this.inventory.getItem(menuIcon.getSlot()).setItemMeta(itemMeta);
        "".length();
        return this;
    }

    @Override
    public MenuInterface close() {
        this.player.closeInventory();
        return this;
    }

    private static String llIlIIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIllIlII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public MenuType getType() {
        return this.menuType;
    }

    @Override
    public MenuInterface update() {
        this.menuIcons.values().forEach(menuIcon -> {
            if (MenuCustom.llIlIlIlIIl(this.inventory.getItem(menuIcon.getSlot()))) {
                ItemMeta itemMeta = this.inventory.getItem(menuIcon.getSlot()).getItemMeta();
                itemMeta.setLore(menuIcon.getLore());
                itemMeta.setDisplayName(menuIcon.getName());
                this.inventory.getItem(menuIcon.getSlot()).setItemMeta(itemMeta);
                "".length();
            }
        });
        return this;
    }

    @Override
    public MenuInterface onClose(InventoryCloseEvent inventoryCloseEvent) {
        return this;
    }

    @Override
    public HashMap<Integer, MenuIcon> getIcons() {
        return this.menuIcons;
    }

    @Override
    public FileConfiguration getConfig() {
        return this.config;
    }

    private static boolean llIlIlIlIIl(Object object) {
        return object != null;
    }

    static {
        MenuCustom.llIlIlIIlIl();
        MenuCustom.llIlIlIIIIl();
    }

    private static String llIlIIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIllIlII[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIllIlII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIlIlIIllI(int n) {
        return n != 0;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    public MenuCustom(HSkyWars hSkyWars, Player player, File file, MenuType menuType) {
        block4: {
            this.player = player;
            this.config = YamlConfiguration.loadConfiguration((File)file);
            this.menuIcons = new HashMap();
            this.menuType = menuType;
            this.inventory = Bukkit.createInventory(null, (int)(this.config.getInt(lIIIllIIII[lIIIllIlII[0]]) * lIIIllIlII[1]), (String)hSkyWars.text(player, this.config.getString(lIIIllIIII[lIIIllIlII[2]])));
            this.name = file.getName().replace(lIIIllIIII[lIIIllIlII[3]], lIIIllIIII[lIIIllIlII[4]]);
            if (!MenuCustom.llIlIlIIllI(this.config.isSet(lIIIllIIII[lIIIllIlII[5]]) ? 1 : 0)) break block4;
            Iterator iterator = this.config.getConfigurationSection(lIIIllIIII[lIIIllIlII[6]]).getKeys(lIIIllIlII[0]).iterator();
            while (MenuCustom.llIlIlIIllI(iterator.hasNext() ? 1 : 0)) {
                MenuIcon menuIcon2;
                String string = (String)iterator.next();
                try {
                    menuIcon2 = new MenuIcon(hSkyWars, this.player, string, this);
                    "".length();
                }
                catch (HMenuException hMenuException) {
                    hSkyWars.getUtil().console(String.valueOf(new StringBuilder().append(lIIIllIIII[lIIIllIlII[7]]).append(file.getName()).append(lIIIllIIII[lIIIllIlII[8]]).append(string).append(lIIIllIIII[lIIIllIlII[9]]).append(hMenuException.getMessage())));
                    "".length();
                    if ("   ".length() <= (0x24 ^ 0x20)) continue;
                    throw null;
                }
                if (-" ".length() > " ".length()) {
                    throw null;
                }
                this.menuIcons.put(menuIcon2.getSlot(), menuIcon2);
                "".length();
                "".length();
                if (-(0x8E ^ 0x8A) < 0) continue;
                throw null;
            }
        }
        this.menuIcons.values().forEach(menuIcon -> {
            if (MenuCustom.llIlIlIlIll(menuIcon.getSlot(), this.inventory.getSize())) {
                this.inventory.setItem(menuIcon.getSlot(), menuIcon.onRender());
            }
        });
    }

    @Override
    public MenuInterface onClick(InventoryClickEvent inventoryClickEvent) {
        return this;
    }

    private static void llIlIlIIIIl() {
        lIIIllIIII = new String[lIIIllIlII[1]];
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[0]] = MenuCustom.llIlIIllIll("6eP6qXjz7hEuSMCJCF8xpQ==", "eyqeX");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[2]] = MenuCustom.llIlIIllIll("YBXfvdDeO5CpANLnfSTL2Q==", "Omykj");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[3]] = MenuCustom.llIlIIllIll("mA6diH8p0zg=", "tjudD");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[4]] = MenuCustom.llIlIIllIll("lDR9Y8jXvkg=", "lNNeS");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[5]] = MenuCustom.llIlIIlllIl("DTUCPD4=", "dAgQM");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[6]] = MenuCustom.llIlIIllllI("/SLIRtmjQo4=", "FcZZj");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[7]] = MenuCustom.llIlIIlllIl("fjcnBAo3JkIaFzkwCxgfeCAKE1g1MQwDWHo=", "XTbvx");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[8]] = MenuCustom.llIlIIllllI("iiEwPE93RNeWKB8NzXHjVhUHUjz0Yo9X", "gbUdg");
        MenuCustom.lIIIllIIII[MenuCustom.lIIIllIlII[9]] = MenuCustom.llIlIIllllI("vcWxUMDsLdw=", "OiTlu");
    }

    private static String llIlIIlllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIllIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIllIlII[0];
        while (MenuCustom.llIlIlIlIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x7A ^ 0x7F) > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void llIlIlIIlIl() {
        lIIIllIlII = new int[10];
        MenuCustom.lIIIllIlII[0] = (0x66 ^ 0x3D) & ~(0x53 ^ 8);
        MenuCustom.lIIIllIlII[1] = 0x36 ^ 0x3F;
        MenuCustom.lIIIllIlII[2] = " ".length();
        MenuCustom.lIIIllIlII[3] = "  ".length();
        MenuCustom.lIIIllIlII[4] = "   ".length();
        MenuCustom.lIIIllIlII[5] = 0xBA ^ 0xBE;
        MenuCustom.lIIIllIlII[6] = 0xDC ^ 0xAC ^ (6 ^ 0x73);
        MenuCustom.lIIIllIlII[7] = 0x8D ^ 0x95 ^ (0x91 ^ 0x8F);
        MenuCustom.lIIIllIlII[8] = 0xB8 ^ 0x9A ^ (0x9E ^ 0xBB);
        MenuCustom.lIIIllIlII[9] = 0xBC ^ 0xB4;
    }

    @Override
    public MenuInterface open() {
        this.update();
        "".length();
        this.player.openInventory(this.inventory);
        "".length();
        return this;
    }
}

