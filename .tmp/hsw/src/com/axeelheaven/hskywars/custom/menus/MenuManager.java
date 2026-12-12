/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.Inventory
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.exception.HMenuException;
import com.axeelheaven.hskywars.custom.menus.MenuAction;
import com.axeelheaven.hskywars.custom.menus.MenuActionInterface;
import com.axeelheaven.hskywars.custom.menus.MenuArenas;
import com.axeelheaven.hskywars.custom.menus.MenuCustom;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.custom.menus.MenuSpectator;
import com.axeelheaven.hskywars.custom.menus.MenuTeam;
import com.axeelheaven.hskywars.custom.menus.MenuType;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyBalloon;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyCage;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyKillEffect;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyKit;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyPerk;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuySound;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyTaunt;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyTrail;
import com.axeelheaven.hskywars.custom.menus.actions.ActionBuyWinEffect;
import com.axeelheaven.hskywars.custom.menus.actions.ActionChestVote;
import com.axeelheaven.hskywars.custom.menus.actions.ActionClose;
import com.axeelheaven.hskywars.custom.menus.actions.ActionCommand;
import com.axeelheaven.hskywars.custom.menus.actions.ActionConnect;
import com.axeelheaven.hskywars.custom.menus.actions.ActionDeselect;
import com.axeelheaven.hskywars.custom.menus.actions.ActionEventsVote;
import com.axeelheaven.hskywars.custom.menus.actions.ActionHealthVote;
import com.axeelheaven.hskywars.custom.menus.actions.ActionMessage;
import com.axeelheaven.hskywars.custom.menus.actions.ActionOpen;
import com.axeelheaven.hskywars.custom.menus.actions.ActionProjectileVote;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectBalloon;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectCage;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectKillEffect;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectKit;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectPerk;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectSound;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectTaunt;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectTrail;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSelectWinEffect;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSound;
import com.axeelheaven.hskywars.custom.menus.actions.ActionSpectatorOption;
import com.axeelheaven.hskywars.custom.menus.actions.ActionTimeVote;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;

public class MenuManager
implements Listener {
    private static final /* synthetic */ String[] llllll;
    private static final /* synthetic */ int[] lIIlIIl;
    private final /* synthetic */ HashMap<MenuAction, MenuActionInterface> menuActions;
    private final /* synthetic */ List<File> files;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Player, HashMap<String, MenuInterface>> menus;

    public MenuInterface getMenuException(Player player, String string) {
        if (!MenuManager.llIIllll(this.menus.containsKey(player) ? 1 : 0) || MenuManager.llIIllII(this.menus.get(player).containsKey(string) ? 1 : 0)) {
            throw new HMenuException(String.valueOf(new StringBuilder().append(llllll[lIIlIIl[34]]).append(string).append(llllll[lIIlIIl[35]])));
        }
        return this.menus.get(player).get(string);
    }

    private static void llIIlIII() {
        lIIlIIl = new int[46];
        MenuManager.lIIlIIl[0] = (35 + 67 - 53 + 144 ^ 63 + 15 - -1 + 80) & (0x5F ^ 0x28 ^ (0x38 ^ 0x11) ^ -" ".length());
        MenuManager.lIIlIIl[1] = " ".length();
        MenuManager.lIIlIIl[2] = "  ".length();
        MenuManager.lIIlIIl[3] = "   ".length();
        MenuManager.lIIlIIl[4] = 69 + 1 - 4 + 118 ^ 55 + 55 - 74 + 152;
        MenuManager.lIIlIIl[5] = 0x74 ^ 0x4C ^ (0x81 ^ 0xBC);
        MenuManager.lIIlIIl[6] = 6 ^ 0;
        MenuManager.lIIlIIl[7] = 0xC4 ^ 0xC3;
        MenuManager.lIIlIIl[8] = 0x64 ^ 0x13 ^ 17 + 63 - -9 + 38;
        MenuManager.lIIlIIl[9] = 0x55 ^ 0x75 ^ (0x6E ^ 0x47);
        MenuManager.lIIlIIl[10] = 0xB7 ^ 0xBD;
        MenuManager.lIIlIIl[11] = 108 + 180 - 234 + 149 ^ 4 + 91 - -36 + 61;
        MenuManager.lIIlIIl[12] = 0x53 ^ 0x5F;
        MenuManager.lIIlIIl[13] = 0xE1 ^ 0x9F ^ (3 ^ 0x70);
        MenuManager.lIIlIIl[14] = 0xC6 ^ 0xAC ^ (0xE ^ 0x6A);
        MenuManager.lIIlIIl[15] = 0x77 ^ 0x78;
        MenuManager.lIIlIIl[16] = 0xBE ^ 0xAE;
        MenuManager.lIIlIIl[17] = 0xB8 ^ 0xA9;
        MenuManager.lIIlIIl[18] = 27 + 47 - -31 + 27 ^ 6 + 123 - 69 + 90;
        MenuManager.lIIlIIl[19] = 0x8A ^ 0x99;
        MenuManager.lIIlIIl[20] = 0x4E ^ 0x5A;
        MenuManager.lIIlIIl[21] = 0xFD ^ 0xC2 ^ (0x29 ^ 3);
        MenuManager.lIIlIIl[22] = 167 + 64 - 94 + 34 ^ 156 + 187 - 173 + 19;
        MenuManager.lIIlIIl[23] = 0x54 ^ 0x43;
        MenuManager.lIIlIIl[24] = 0x5B ^ 0x43;
        MenuManager.lIIlIIl[25] = 0xE3 ^ 0x9F ^ (0xE0 ^ 0x85);
        MenuManager.lIIlIIl[26] = 0xDB ^ 0xC1;
        MenuManager.lIIlIIl[27] = 29 + 59 - 68 + 146 ^ 126 + 60 - 140 + 143;
        MenuManager.lIIlIIl[28] = 0x97 ^ 0x8B;
        MenuManager.lIIlIIl[29] = 0x36 ^ 0x2B;
        MenuManager.lIIlIIl[30] = 0x84 ^ 0xAC ^ (0x58 ^ 0x6E);
        MenuManager.lIIlIIl[31] = 0xF5 ^ 0xB2 ^ (0xE ^ 0x56);
        MenuManager.lIIlIIl[32] = 77 + 160 - 110 + 41 ^ 17 + 96 - 49 + 72;
        MenuManager.lIIlIIl[33] = 0xB9 ^ 0x98;
        MenuManager.lIIlIIl[34] = 68 + 80 - 132 + 122 ^ 119 + 134 - 122 + 37;
        MenuManager.lIIlIIl[35] = 90 + 90 - -50 + 0 ^ 26 + 145 - 107 + 133;
        MenuManager.lIIlIIl[36] = 0x61 ^ 0x45;
        MenuManager.lIIlIIl[37] = 0x14 ^ 0x31;
        MenuManager.lIIlIIl[38] = 0x18 ^ 0x6C ^ (0xFE ^ 0xAC);
        MenuManager.lIIlIIl[39] = 0x3A ^ 0x1D;
        MenuManager.lIIlIIl[40] = 0x66 ^ 0x38 ^ (5 ^ 0x73);
        MenuManager.lIIlIIl[41] = 0x1E ^ 0x69 ^ (0xF7 ^ 0xA9);
        MenuManager.lIIlIIl[42] = 0x2D ^ 7;
        MenuManager.lIIlIIl[43] = 0xA0 ^ 0x8B;
        MenuManager.lIIlIIl[44] = 0x9F ^ 0xB3;
        MenuManager.lIIlIIl[45] = 0xBB ^ 0x96;
    }

    @EventHandler
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        if (MenuManager.llIIllII(this.menus.containsKey(player) ? 1 : 0)) {
            return;
        }
        MenuInterface menuInterface = this.getOpenedMenu(player);
        if (!MenuManager.llIlIIII(menuInterface) || MenuManager.llIlIIIl(menuInterface.getInventory())) {
            return;
        }
        if (MenuManager.llIIllll(menuInterface.getInventory().equals(inventoryClickEvent.getInventory()) ? 1 : 0)) {
            menuInterface.onClick(inventoryClickEvent);
            "".length();
            if (MenuManager.llIlIIII(menuInterface.getIcons()) && MenuManager.llIIllll(menuInterface.getInventory().contains(inventoryClickEvent.getCurrentItem()) ? 1 : 0) && MenuManager.llIIllll(menuInterface.getIcons().containsKey(inventoryClickEvent.getSlot()) ? 1 : 0)) {
                menuInterface.getIcons().get(inventoryClickEvent.getSlot()).onClick(inventoryClickEvent.getClick());
            }
            inventoryClickEvent.setCancelled(lIIlIIl[1]);
        }
    }

    private static boolean llIIllll(int n) {
        return n != 0;
    }

    private static void lIllIllI() {
        llllll = new String[lIIlIIl[45]];
        MenuManager.llllll[MenuManager.lIIlIIl[0]] = MenuManager.lIlIIIIl("Uky6UpZE4Ds=", "vYCxA");
        MenuManager.llllll[MenuManager.lIIlIIl[1]] = MenuManager.lIlIIIlI("zrL2tKjf+CoWjrI/l3CrY1J7UHLnWWW4", "QNGXX");
        MenuManager.llllll[MenuManager.lIIlIIl[2]] = MenuManager.lIlIIIlI("RfauARaeigD9oUTKbPhIQQYUJQWZODP8", "cEXaA");
        MenuManager.llllll[MenuManager.lIIlIIl[3]] = MenuManager.lIlIIIIl("m57R4lIimp2kqlinM0Lj/ZoZYU1AIcd/pmxeqf1HprU=", "PmsFI");
        MenuManager.llllll[MenuManager.lIIlIIl[4]] = MenuManager.lIlIIIlI("VuvngWb/vUPAQDJNNWmfOS1Uof6s1OHQ29dyXGtE388=", "KKblT");
        MenuManager.llllll[MenuManager.lIIlIIl[5]] = MenuManager.lIlIIIll("BSwCEQBHPwMQFjc9BQkWNyQJCgZGMAEI", "hIlds");
        MenuManager.llllll[MenuManager.lIIlIIl[6]] = MenuManager.lIlIIIIl("k+IftPr1+nRAJL8z+ePtX/74GwD5XYojVd9pd4KVjZU=", "fXeIW");
        MenuManager.llllll[MenuManager.lIIlIIl[7]] = MenuManager.lIlIIIlI("3zVcsp5yinySTlJl8PdNucBdf+q/KxxXv7rxOQeygds=", "JEiSg");
        MenuManager.llllll[MenuManager.lIIlIIl[8]] = MenuManager.lIlIIIll("AQo0LSZDBDMsJjMCPzYgQhY3NA==", "loZXU");
        MenuManager.llllll[MenuManager.lIIlIIl[9]] = MenuManager.lIlIIIIl("V8Ma5E/0Ejdf9rINCjDLorgy+lU7pe/s25c4aYn+n7I=", "cRmpW");
        MenuManager.llllll[MenuManager.lIIlIIl[10]] = MenuManager.lIlIIIll("ICYYHSFiLAYcOyItBTchPSYVHDM5LAQ3PygtA0YrIC8=", "MCvhR");
        MenuManager.llllll[MenuManager.lIIlIIl[11]] = MenuManager.lIlIIIlI("HF6RClCIgvc37bpeTpv93K4ybkqRhRSz", "iNixF");
        MenuManager.llllll[MenuManager.lIIlIIl[12]] = MenuManager.lIlIIIIl("aqhj3lS1TVTqABv35OaP1XRbVslVukE5nFtj/hlWaVE=", "TRvzV");
        MenuManager.llllll[MenuManager.lIIlIIl[13]] = MenuManager.lIlIIIIl("7lD1t75Q3pw6qxj6BPR/fy5QtlDZKRPDPVPeQTZjPh0=", "VRxmL");
        MenuManager.llllll[MenuManager.lIIlIIl[14]] = MenuManager.lIlIIIIl("mUN1XZGfGrG90+Ow7gESxNOIgMVZlAbI+xb4XbCLXsc=", "DOYnn");
        MenuManager.llllll[MenuManager.lIIlIIl[15]] = MenuManager.lIlIIIlI("vUE8+XDAiZT6HWQuH5BX3rT2367eot5bXRGi5nEXVtY=", "IYPMU");
        MenuManager.llllll[MenuManager.lIIlIIl[16]] = MenuManager.lIlIIIIl("Iij/UGSRdhBsOHh7CRd6iI986Bh8LEvZQYLwSA2n4Qw=", "vANKa");
        MenuManager.llllll[MenuManager.lIIlIIl[17]] = MenuManager.lIlIIIlI("XiWLJ73ZIb7uSDALLXgC84vWFGFAnMcYTFqmqLajTSs=", "XSAvE");
        MenuManager.llllll[MenuManager.lIIlIIl[18]] = MenuManager.lIlIIIIl("sx3BbOOrjG+IP37hCapItcdL8cE11S4OYzu1Ifz5EsQ=", "gHAzS");
        MenuManager.llllll[MenuManager.lIIlIIl[19]] = MenuManager.lIlIIIIl("1gqtWpEUQQhEVj1cXNkz9GjiDpw3YA+GuGuUrmVFEqo=", "khpet");
        MenuManager.llllll[MenuManager.lIIlIIl[20]] = MenuManager.lIlIIIIl("rWiMRuMaPKm5qObjhokmdGt3OYVuFPZa", "kWCaz");
        MenuManager.llllll[MenuManager.lIIlIIl[21]] = MenuManager.lIlIIIll("BxQmMAZFHjgxHAUfOxoWCxYtNioHFCYwWxMcJA==", "jqHEu");
        MenuManager.llllll[MenuManager.lIIlIIl[22]] = MenuManager.lIlIIIlI("X6YLuNjnXXdtOR/B4H69tpqcweQlSgHMyiWY4ER7eI4=", "okWlM");
        MenuManager.llllll[MenuManager.lIIlIIl[23]] = MenuManager.lIlIIIll("IBUkHwtiHzoeESIeOTUIKAIhNRUoHj9EASAc", "MpJjx");
        MenuManager.llllll[MenuManager.lIIlIIl[24]] = MenuManager.lIlIIIIl("A0FRGXV0Vy5mNO3xW+h1pqhBfYPn9wwd+UWsqJKkDMO2u4zQBCdYpg==", "UgkNN");
        MenuManager.llllll[MenuManager.lIIlIIl[25]] = MenuManager.lIlIIIll("BQ4+GQRHBCAYHgcFIzMcAQc8CREODjMYBDcGNQICRhI9AA==", "hkPlw");
        MenuManager.llllll[MenuManager.lIIlIIl[26]] = MenuManager.lIlIIIIl("zQCoUfh/qkp+GthrtWyxX9DZbrnlyM191ECT5zothks=", "HIGQe");
        MenuManager.llllll[MenuManager.lIIlIIl[27]] = MenuManager.lIlIIIll("BhwPBBZEFhEFDAQXEi4WBAwPFRY0FAQfEEUADB0=", "kyaqe");
        MenuManager.llllll[MenuManager.lIIlIIl[28]] = MenuManager.lIlIIIIl("QuZ1IGPVepEWwmbbmcMe0bCiVbI2Nssi72TYA71sc80=", "GlhLd");
        MenuManager.llllll[MenuManager.lIIlIIl[29]] = MenuManager.lIlIIIll("GBw4OQRaGCQpGRQKCSESGwx4NRoZ", "uyVLw");
        MenuManager.llllll[MenuManager.lIIlIIl[30]] = MenuManager.lIlIIIIl("86yAO7/caUJlt5hx8mkb42lZe3CBxQKA8cS7uvkzvFs=", "IpGuO");
        MenuManager.llllll[MenuManager.lIIlIIl[31]] = MenuManager.lIlIIIll("HSQWJwVfLggmHx8vCw0CETQWJikdJBYnWAksFA==", "pAxRv");
        MenuManager.llllll[MenuManager.lIIlIIl[32]] = MenuManager.lIlIIIll("Jy4WPCdlOAwoIDkUFSw6P2UBJDg=", "JKxIT");
        MenuManager.llllll[MenuManager.lIIlIIl[33]] = MenuManager.lIlIIIll("RTcEFg==", "kNizE");
        MenuManager.llllll[MenuManager.lIIlIIl[34]] = MenuManager.lIlIIIlI("R5DYC2Iw8Kvj7PwVGiDNNg==", "PRirH");
        MenuManager.llllll[MenuManager.lIIlIIl[35]] = MenuManager.lIlIIIlI("dkS5LOH1xIlXZXXpNhyr/H1QWgqNts0x", "iKknO");
        MenuManager.llllll[MenuManager.lIIlIIl[36]] = MenuManager.lIlIIIIl("PvCCy71hfGs=", "fGDly");
        MenuManager.llllll[MenuManager.lIIlIIl[37]] = MenuManager.lIlIIIIl("T2Nx1wnIELw=", "eLtIJ");
        MenuManager.llllll[MenuManager.lIIlIIl[38]] = MenuManager.lIlIIIlI("5Y/VBKuHn14=", "bmzil");
        MenuManager.llllll[MenuManager.lIIlIIl[39]] = MenuManager.lIlIIIIl("mw6w5yLP13g=", "LimlG");
        MenuManager.llllll[MenuManager.lIIlIIl[40]] = MenuManager.lIlIIIIl("vkZ4qLOFiQE=", "FYUyK");
        MenuManager.llllll[MenuManager.lIIlIIl[41]] = MenuManager.lIlIIIlI("pzERsPeCvr8=", "KzfPT");
        MenuManager.llllll[MenuManager.lIIlIIl[42]] = MenuManager.lIlIIIIl("dn+x8O3osOE=", "ZrfOy");
        MenuManager.llllll[MenuManager.lIIlIIl[43]] = MenuManager.lIlIIIlI("KMdBsQ2ZXMU=", "OPndb");
        MenuManager.llllll[MenuManager.lIIlIIl[44]] = MenuManager.lIlIIIlI("VnHKiFd79tA=", "AEYKo");
    }

    private static boolean llIIlllI(int n, int n2) {
        return n < n2;
    }

    public MenuInterface getArenasMenu(Player player) {
        if (MenuManager.llIIllll(this.getMenus().containsKey(player) ? 1 : 0)) {
            Iterator<MenuInterface> iterator = this.getMenus().get(player).values().iterator();
            while (MenuManager.llIIllll(iterator.hasNext() ? 1 : 0)) {
                MenuInterface menuInterface = iterator.next();
                if (MenuManager.llIIllll(menuInterface.getType().equals((Object)MenuType.ARENAS) ? 1 : 0)) {
                    return menuInterface;
                }
                "".length();
                if (" ".length() >= 0) continue;
                return null;
            }
        }
        return null;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        this.menus.remove(playerQuitEvent.getPlayer());
        "".length();
    }

    static {
        MenuManager.llIIlIII();
        MenuManager.lIllIllI();
    }

    public MenuInterface getOpenedMenu(Player player) {
        if (MenuManager.llIIllII(this.menus.containsKey(player) ? 1 : 0)) {
            return null;
        }
        Iterator<MenuInterface> iterator = this.menus.get(player).values().iterator();
        while (MenuManager.llIIllll(iterator.hasNext() ? 1 : 0)) {
            MenuInterface menuInterface = iterator.next();
            Inventory inventory = player.getOpenInventory().getTopInventory();
            if (MenuManager.llIIllll(inventory.equals(menuInterface.getInventory()) ? 1 : 0) && MenuManager.llIIllll(Arrays.equals(inventory.getContents(), menuInterface.getInventory().getContents()) ? 1 : 0)) {
                return menuInterface;
            }
            "".length();
            if ("   ".length() > " ".length()) continue;
            return null;
        }
        return null;
    }

    private static String lIlIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HashMap<MenuAction, MenuActionInterface> getMenuActions() {
        return this.menuActions;
    }

    private static String lIlIIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIIl[0];
        while (MenuManager.llIIlllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0xD8 ^ 0x9C) & ~(0xF ^ 0x4B)) == 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIllII(int n) {
        return n == 0;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        this.load(playerJoinEvent.getPlayer());
    }

    public HashMap<Player, HashMap<String, MenuInterface>> getMenus() {
        return this.menus;
    }

    private static boolean llIlIIIl(Object object) {
        return object == null;
    }

    public void reload() {
        this.menuActions.clear();
        this.menuActions.put(MenuAction.CLOSE, new ActionClose(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.COMMAND, new ActionCommand(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SERVER, new ActionConnect(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.MESSAGE, new ActionMessage(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.OPEN, new ActionOpen(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SOUND, new ActionSound(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.CHEST_VOTE, new ActionChestVote(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.HEALTH_VOTE, new ActionHealthVote(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.PROJECTILE_VOTE, new ActionProjectileVote(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.EVENTS_VOTE, new ActionEventsVote(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.TIME_VOTE, new ActionTimeVote(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_KIT, new ActionSelectKit(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SPECTATOR_OPTION, new ActionSpectatorOption(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_PERK, new ActionBuyPerk(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_KIT, new ActionBuyKit(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_CAGE, new ActionBuyCage(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_BALLOON, new ActionBuyBalloon(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_WINEFFECT, new ActionBuyWinEffect(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_KILLEFFECT, new ActionBuyKillEffect(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_TRAIL, new ActionBuyTrail(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_SOUND, new ActionBuySound(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.BUY_TAUNT, new ActionBuyTaunt(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_CAGE, new ActionSelectCage(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_BALLOON, new ActionSelectBalloon(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_WINEFFECT, new ActionSelectWinEffect(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_KILLEFFECT, new ActionSelectKillEffect(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_TRAIL, new ActionSelectTrail(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_SOUND, new ActionSelectSound(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_TAUNT, new ActionSelectTaunt(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.SELECT_PERK, new ActionSelectPerk(this.plugin));
        "".length();
        this.menuActions.put(MenuAction.DESELECT, new ActionDeselect(this.plugin));
        "".length();
        this.files.clear();
        File file = new File(this.plugin.getDataFolder(), llllll[lIIlIIl[0]]);
        if (MenuManager.llIIllII(file.exists() ? 1 : 0)) {
            file.mkdir();
            "".length();
            this.plugin.saveResource(llllll[lIIlIIl[1]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[2]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[3]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[4]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[5]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[6]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[7]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[8]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[9]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[10]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[11]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[12]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[13]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[14]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[15]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[16]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[17]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[18]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[19]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[20]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[21]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[22]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[23]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[24]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[25]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[26]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[27]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[28]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[29]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[30]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[31]], lIIlIIl[1]);
            this.plugin.saveResource(llllll[lIIlIIl[32]], lIIlIIl[1]);
        }
        File[] fileArray = file.listFiles();
        int n = fileArray.length;
        int n2 = lIIlIIl[0];
        while (MenuManager.llIIlllI(n2, n)) {
            File file2 = fileArray[n2];
            if (MenuManager.llIIllll(file2.getName().endsWith(llllll[lIIlIIl[33]]) ? 1 : 0)) {
                this.files.add(file2);
                "".length();
            }
            ++n2;
            "".length();
            if ((60 + 61 - 82 + 101 ^ 108 + 98 - 113 + 43) >= 0) continue;
            return;
        }
        this.menus.clear();
        Bukkit.getOnlinePlayers().forEach(this::load);
    }

    public MenuManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.menus = new HashMap();
        this.files = new ArrayList<File>();
        this.menuActions = new HashMap();
        this.reload();
    }

    public MenuInterface getMenu(Player player, String string) {
        try {
            return this.getMenuException(player, string);
        }
        catch (HMenuException hMenuException) {
            hMenuException.printStackTrace();
            return null;
        }
    }

    private void load(Player player) {
        if (MenuManager.llIIllII(this.menus.containsKey(player) ? 1 : 0)) {
            HashMap<String, MenuCustom> hashMap = new HashMap<String, MenuCustom>();
            Iterator<File> iterator = this.files.iterator();
            while (MenuManager.llIIllll(iterator.hasNext() ? 1 : 0)) {
                MenuInterface menuInterface;
                File file = iterator.next();
                YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file);
                MenuType menuType = MenuType.CUSTOM;
                if (MenuManager.llIIllll(yamlConfiguration.isSet(llllll[lIIlIIl[36]]) ? 1 : 0)) {
                    if (MenuManager.llIIllll(yamlConfiguration.getString(llllll[lIIlIIl[37]]).equalsIgnoreCase(llllll[lIIlIIl[38]]) ? 1 : 0)) {
                        menuInterface = new MenuSpectator(this.plugin, player, file, MenuType.PLAYERS);
                        "".length();
                        if (null != null) {
                            return;
                        }
                    } else if (MenuManager.llIIllll(yamlConfiguration.getString(llllll[lIIlIIl[39]]).equalsIgnoreCase(llllll[lIIlIIl[40]]) ? 1 : 0)) {
                        menuInterface = new MenuTeam(this.plugin, player, file, MenuType.TEAM);
                        "".length();
                        if (null != null) {
                            return;
                        }
                    } else if (MenuManager.llIIllll(yamlConfiguration.getString(llllll[lIIlIIl[41]]).equalsIgnoreCase(llllll[lIIlIIl[42]]) ? 1 : 0)) {
                        menuInterface = new MenuArenas(this.plugin, player, file, MenuType.ARENAS);
                        "".length();
                        if (((0xB ^ 0x2F ^ (0x95 ^ 0xA3)) & (0x2D ^ 0x4F ^ (0xFF ^ 0x8F) ^ -" ".length())) < ((0x29 ^ 0x34 ^ (0x46 ^ 0x6F)) & (0xF4 ^ 0xA6 ^ (0x3D ^ 0x5B) ^ -" ".length()))) {
                            return;
                        }
                    } else {
                        menuInterface = null;
                        "".length();
                        if (-"  ".length() >= 0) {
                            return;
                        }
                    }
                } else {
                    menuInterface = new MenuCustom(this.plugin, player, file, menuType);
                }
                if (MenuManager.llIlIIIl(menuInterface)) {
                    return;
                }
                hashMap.put(file.getName().replace(llllll[lIIlIIl[43]], llllll[lIIlIIl[44]]), (MenuCustom)menuInterface);
                "".length();
                "".length();
                if (((0xF6 ^ 0xAF) & ~(0xEC ^ 0xB5)) == 0) continue;
                return;
            }
            this.menus.put(player, hashMap);
            "".length();
        }
    }

    private static String lIlIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIlIIII(Object object) {
        return object != null;
    }

    @EventHandler
    public void onClose(InventoryCloseEvent inventoryCloseEvent) {
        Player player = (Player)inventoryCloseEvent.getPlayer();
        if (MenuManager.llIIllII(this.menus.containsKey(player) ? 1 : 0)) {
            return;
        }
        MenuInterface menuInterface = this.getOpenedMenu(player);
        if (!MenuManager.llIlIIII(menuInterface) || MenuManager.llIlIIIl(menuInterface.getInventory())) {
            return;
        }
        if (MenuManager.llIIllll(menuInterface.getInventory().equals(inventoryCloseEvent.getInventory()) ? 1 : 0)) {
            menuInterface.onClose(inventoryCloseEvent);
            "".length();
        }
    }
}

