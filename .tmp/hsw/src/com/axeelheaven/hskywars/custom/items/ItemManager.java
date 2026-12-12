/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.inventory.ItemStack
 */
package com.axeelheaven.hskywars.custom.items;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.custom.items.ItemBuilder;
import com.axeelheaven.hskywars.database.HData;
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
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class ItemManager
implements Listener {
    private final /* synthetic */ HashMap<ItemStack, ItemBuilder> items;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIIlIlII;
    private static final /* synthetic */ int[] lIIlIlllI;
    private final /* synthetic */ HashMap<String, ItemBuilder> defaultItems;

    private static boolean llIlIllIII(int n, int n2) {
        return n < n2;
    }

    public ItemManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.items = new HashMap();
        this.defaultItems = new HashMap();
        this.reload();
    }

    public void reload() {
        this.items.clear();
        this.defaultItems.clear();
        HConfiguration hConfiguration = this.plugin.getItems();
        Iterator iterator = hConfiguration.getConfigurationSection(lIIIlIlII[lIIlIlllI[0]]).getKeys(lIIlIlllI[0]).iterator();
        while (ItemManager.llIlIIlllI(iterator.hasNext() ? 1 : 0)) {
            List<String> list;
            boolean bl;
            ArrayList<String> arrayList;
            ArrayList<String> arrayList2;
            String string;
            int n;
            int n2;
            int n3;
            String string2 = (String)iterator.next();
            Material material = Material.matchMaterial((String)hConfiguration.getString(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[1]]).append(string2).append(lIIIlIlII[lIIlIlllI[2]]))));
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[3]]).append(string2).append(lIIIlIlII[lIIlIlllI[4]]))) ? 1 : 0)) {
                n3 = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[5]]).append(string2).append(lIIIlIlII[lIIlIlllI[6]])));
                "".length();
                if (" ".length() != " ".length()) {
                    return;
                }
            } else {
                n3 = lIIlIlllI[0];
            }
            byte by = (byte)n3;
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[7]]).append(string2).append(lIIIlIlII[lIIlIlllI[8]]))) ? 1 : 0)) {
                n2 = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[9]]).append(string2).append(lIIIlIlII[lIIlIlllI[10]])));
                "".length();
                if (-" ".length() >= " ".length()) {
                    return;
                }
            } else {
                n2 = lIIlIlllI[1];
            }
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[11]]).append(string2).append(lIIIlIlII[lIIlIlllI[12]]))) ? 1 : 0)) {
                n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[13]]).append(string2).append(lIIIlIlII[lIIlIlllI[14]])));
                "".length();
                if ("   ".length() < 0) {
                    return;
                }
            } else {
                n = lIIlIlllI[0];
            }
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[15]]).append(string2).append(lIIIlIlII[lIIlIlllI[16]]))) ? 1 : 0)) {
                string = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[17]]).append(string2).append(lIIIlIlII[lIIlIlllI[18]])));
                "".length();
                if (" ".length() <= ((0xC4 ^ 0x81) & ~(0xD5 ^ 0x90))) {
                    return;
                }
            } else {
                string = lIIIlIlII[lIIlIlllI[19]];
            }
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[20]]).append(string2).append(lIIIlIlII[lIIlIlllI[21]]))) ? 1 : 0)) {
                arrayList2 = hConfiguration.getStringList(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[22]]).append(string2).append(lIIIlIlII[lIIlIlllI[23]])));
                "".length();
                if (((0xE ^ 0x54) & ~(0x26 ^ 0x7C)) != 0) {
                    return;
                }
            } else {
                arrayList2 = new ArrayList();
            }
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[24]]).append(string2).append(lIIIlIlII[lIIlIlllI[25]]))) ? 1 : 0)) {
                arrayList = hConfiguration.getStringList(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[26]]).append(string2).append(lIIIlIlII[lIIlIlllI[27]])));
                "".length();
                if (" ".length() < " ".length()) {
                    return;
                }
            } else {
                arrayList = new ArrayList();
            }
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[28]]).append(string2).append(lIIIlIlII[lIIlIlllI[29]]))) ? 1 : 0) && ItemManager.llIlIIlllI(hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[30]]).append(string2).append(lIIIlIlII[lIIlIlllI[31]]))) ? 1 : 0)) {
                bl = lIIlIlllI[1];
                "".length();
                if (-" ".length() != -" ".length()) {
                    return;
                }
            } else {
                bl = lIIlIlllI[0];
            }
            if (ItemManager.llIlIIlllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[32]]).append(string2).append(lIIIlIlII[lIIlIlllI[33]]))) ? 1 : 0)) {
                list = hConfiguration.getStringList(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[34]]).append(string2).append(lIIIlIlII[lIIlIlllI[35]])));
                "".length();
                if (-(0x96 ^ 0x92) > 0) {
                    return;
                }
            } else {
                list = new ArrayList<String>();
            }
            ItemBuilder itemBuilder = new ItemBuilder(this.plugin, string2, material, by, n2, n, string, arrayList2, arrayList, bl, list);
            this.items.put(itemBuilder.getItem().clone(), itemBuilder);
            "".length();
            Iterator iterator2 = hConfiguration.getConfigurationSection(lIIIlIlII[lIIlIlllI[36]]).getKeys(lIIlIlllI[0]).iterator();
            while (ItemManager.llIlIIlllI(iterator2.hasNext() ? 1 : 0)) {
                String string3 = (String)iterator2.next();
                String string4 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lIIIlIlII[lIIlIlllI[37]]).append(string3)));
                if (ItemManager.llIlIIlllI(string4.equalsIgnoreCase(string2) ? 1 : 0)) {
                    this.defaultItems.put(string4, itemBuilder);
                    "".length();
                    "".length();
                    if ("  ".length() >= 0) break;
                    return;
                }
                "".length();
                if ("  ".length() > -" ".length()) continue;
                return;
            }
            "".length();
            if (-" ".length() <= " ".length()) continue;
            return;
        }
    }

    private static boolean llIlIlIIII(int n) {
        return n == 0;
    }

    private static String llIIIIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @EventHandler
    public void onClick(PlayerInteractEvent playerInteractEvent) {
        Player player = playerInteractEvent.getPlayer();
        if (ItemManager.llIlIIllll(playerInteractEvent.getItem()) && ItemManager.llIlIIlllI(this.items.containsKey(playerInteractEvent.getItem()) ? 1 : 0)) {
            if (!ItemManager.llIlIlIIII(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0) || ItemManager.llIlIIlllI(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_AIR) ? 1 : 0)) {
                this.items.get(playerInteractEvent.getItem()).onInteract(player);
            }
            playerInteractEvent.setCancelled(lIIlIlllI[1]);
        }
    }

    private static boolean llIlIIlllI(int n) {
        return n != 0;
    }

    private static void llIIllllIl() {
        lIIIlIlII = new String[lIIlIlllI[38]];
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[0]] = ItemManager.llIIIIlIlI("E7qQmYDBTkFY4x4+p7LH4w==", "iNcuQ");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[1]] = ItemManager.llIIIIllII("LBUpXzwTWCV20hyIplU75A==", "aswhp");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[2]] = ItemManager.llIIIIllII("JlCAM1SOOwQ=", "Hjuoz");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[3]] = ItemManager.llIIIIlIlI("W+JWbkKaLr9rCvvXrmGvrw==", "rlvLZ");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[4]] = ItemManager.llIIIlIIIl("TyUXAzg=", "aAvwY");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[5]] = ItemManager.llIIIIllII("ny8UZ9sIAaYTrgpvSdtjDg==", "WSwkV");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[6]] = ItemManager.llIIIIlIlI("dz2tx7NTT+E=", "sQqtn");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[7]] = ItemManager.llIIIIllII("nBxhJxzCNClh5xXZZGjuxw==", "OZtXf");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[8]] = ItemManager.llIIIIllII("ZS1+hbKcZKw=", "gypCk");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[9]] = ItemManager.llIIIIlIlI("DhAs9xTVGD5MPZACMvG2Ug==", "iVimc");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[10]] = ItemManager.llIIIlIIIl("WwcLITgbEg==", "uffNM");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[11]] = ItemManager.llIIIIlIlI("6uIqzAL+EKHlTzj97gjYnQ==", "YsiEN");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[12]] = ItemManager.llIIIIlIlI("bFQvlw765A0=", "ewRBl");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[13]] = ItemManager.llIIIlIIIl("JBYKCDUSEQoRMiQMCBZo", "MboeF");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[14]] = ItemManager.llIIIlIIIl("YQonKyE=", "OyKDU");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[15]] = ItemManager.llIIIIllII("PCwC7bsgjo1U/0rq6JHGBg==", "aZTIM");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[16]] = ItemManager.llIIIlIIIl("exoxIDU=", "UtPMP");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[17]] = ItemManager.llIIIIlIlI("7M9Zxl9MJIoKxBbiP4QwJw==", "WnNEM");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[18]] = ItemManager.llIIIIllII("+xEAFU1nG/I=", "pUYiV");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[19]] = ItemManager.llIIIIllII("16fmGFtWQM4=", "WtJlF");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[20]] = ItemManager.llIIIlIIIl("DRkvCDE7Hi8RNg0DLRZs", "dmJeB");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[21]] = ItemManager.llIIIIlIlI("LAzpA7qAvkU=", "DsfEI");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[22]] = ItemManager.llIIIIllII("5ZI2DLH4zn25A6Jznf0gow==", "lIYHC");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[23]] = ItemManager.llIIIIlIlI("XxZPuvLwf7k=", "GyAtz");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[24]] = ItemManager.llIIIIlIlI("AJWGzwGI8inSK/X1Ullhvg==", "iaJeV");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[25]] = ItemManager.llIIIIllII("DauiXQK87vQPfAmvTbf1HA==", "VFGMu");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[26]] = ItemManager.llIIIlIIIl("BDAKCToyNwoQPQQqCBdn", "mDodI");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[27]] = ItemManager.llIIIIllII("bK9+nhgZFOAKoVlWH/Yt2A==", "CbNqt");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[28]] = ItemManager.llIIIIllII("H3B8LNCxToL+GQG9KsU5WA==", "fQYBU");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[29]] = ItemManager.llIIIlIIIl("ST0IJis4NBU2PA43FDYrFA==", "gUaBN");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[30]] = ItemManager.llIIIIlIlI("rSPYXx6H7bZjG/lGtDOzMA==", "lpypE");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[31]] = ItemManager.llIIIIllII("l1eYEuBD8q0Ffiwh0j7qlnvGkKdUarfF", "QGpZc");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[32]] = ItemManager.llIIIIlIlI("63Pda7Wz+5Ss1Z3GYn7ulg==", "NTnnY");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[33]] = ItemManager.llIIIIllII("+KtzE3RILYCYX8D0cPyvdQ==", "TrSew");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[34]] = ItemManager.llIIIlIIIl("DQMCODs7BAIhPA0ZACZm", "dwgUH");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[35]] = ItemManager.llIIIIllII("diCl4YWFp1I8O0gSi+NGPA==", "ROHkK");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[36]] = ItemManager.llIIIIlIlI("QoY7FHK9bycNwHz4YY4G4w==", "LTaRw");
        ItemManager.lIIIlIlII[ItemManager.lIIlIlllI[37]] = ItemManager.llIIIIllII("wSGsCF9oVmwa2dBo0DVf2A==", "AMdqH");
    }

    @EventHandler(ignoreCancelled=true)
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        HData hData = this.plugin.getGameManager().getData(player);
        if (ItemManager.llIlIIllll(inventoryClickEvent.getCurrentItem()) && ItemManager.llIlIIlllI(this.items.containsKey(inventoryClickEvent.getCurrentItem()) ? 1 : 0)) {
            inventoryClickEvent.setCancelled(lIIlIlllI[1]);
        }
    }

    static {
        ItemManager.llIlIIllIl();
        ItemManager.llIIllllIl();
    }

    private static boolean llIlIIllll(Object object) {
        return object != null;
    }

    private static void llIlIIllIl() {
        lIIlIlllI = new int[39];
        ItemManager.lIIlIlllI[0] = (92 + 63 - 70 + 70 ^ 14 + 84 - -72 + 22) & (129 + 75 - 85 + 39 ^ 171 + 4 - 101 + 123 ^ -" ".length());
        ItemManager.lIIlIlllI[1] = " ".length();
        ItemManager.lIIlIlllI[2] = "  ".length();
        ItemManager.lIIlIlllI[3] = "   ".length();
        ItemManager.lIIlIlllI[4] = 0x2D ^ 0x3D ^ (0x13 ^ 7);
        ItemManager.lIIlIlllI[5] = 23 + 85 - 22 + 70 ^ 3 + 14 - -4 + 132;
        ItemManager.lIIlIlllI[6] = 27 + 17 - -10 + 100 ^ 74 + 94 - 71 + 59;
        ItemManager.lIIlIlllI[7] = 0xC4 ^ 0xC3;
        ItemManager.lIIlIlllI[8] = 0x57 ^ 0x5F;
        ItemManager.lIIlIlllI[9] = 0xD6 ^ 0x8C ^ (0x96 ^ 0xC5);
        ItemManager.lIIlIlllI[10] = 0x65 ^ 0x6F;
        ItemManager.lIIlIlllI[11] = 0xA7 ^ 0x88 ^ (0x33 ^ 0x17);
        ItemManager.lIIlIlllI[12] = 0x32 ^ 0x37 ^ (0x88 ^ 0x81);
        ItemManager.lIIlIlllI[13] = " ".length() ^ (0x5F ^ 0x53);
        ItemManager.lIIlIlllI[14] = 0xA ^ 0x6D ^ (0xAF ^ 0xC6);
        ItemManager.lIIlIlllI[15] = 78 + 126 - 188 + 114 ^ 125 + 87 - 157 + 86;
        ItemManager.lIIlIlllI[16] = 0x5A ^ 0x4A;
        ItemManager.lIIlIlllI[17] = 0x95 ^ 0x93 ^ (0x5C ^ 0x4B);
        ItemManager.lIIlIlllI[18] = 0x5E ^ 0x44 ^ (0x8E ^ 0x86);
        ItemManager.lIIlIlllI[19] = 0xC9 ^ 0x88 ^ (0xD2 ^ 0x80);
        ItemManager.lIIlIlllI[20] = 0xF5 ^ 0xC1 ^ (0x5F ^ 0x7F);
        ItemManager.lIIlIlllI[21] = 0x28 ^ 0x3D;
        ItemManager.lIIlIlllI[22] = 0x7B ^ 0x6D;
        ItemManager.lIIlIlllI[23] = 0x2C ^ 0x3B;
        ItemManager.lIIlIlllI[24] = 0xFB ^ 0xBF ^ (0x76 ^ 0x2A);
        ItemManager.lIIlIlllI[25] = 0x5A ^ 0x43;
        ItemManager.lIIlIlllI[26] = 0x7E ^ 0x64;
        ItemManager.lIIlIlllI[27] = 142 + 4 - -14 + 21 ^ 141 + 23 - 13 + 23;
        ItemManager.lIIlIlllI[28] = 0x7F ^ 0x63;
        ItemManager.lIIlIlllI[29] = 0x72 ^ 0x43 ^ (0x5A ^ 0x76);
        ItemManager.lIIlIlllI[30] = 33 + 80 - -23 + 11 ^ 64 + 86 - 57 + 48;
        ItemManager.lIIlIlllI[31] = 0x82 ^ 0x9D;
        ItemManager.lIIlIlllI[32] = 0x18 ^ 0x38;
        ItemManager.lIIlIlllI[33] = 0x79 ^ 0x58;
        ItemManager.lIIlIlllI[34] = 0x77 ^ 0x55;
        ItemManager.lIIlIlllI[35] = 107 + 98 - 139 + 117 ^ 100 + 118 - 128 + 58;
        ItemManager.lIIlIlllI[36] = 0x52 ^ 0x20 ^ (0xEE ^ 0xB8);
        ItemManager.lIIlIlllI[37] = 0x56 ^ 0x53 ^ (0x45 ^ 0x65);
        ItemManager.lIIlIlllI[38] = 10 + 27 - -76 + 51 ^ 1 + 116 - 8 + 21;
    }

    public HashMap<String, ItemBuilder> getDefaultItems() {
        return this.defaultItems;
    }

    private static String llIIIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HashMap<ItemStack, ItemBuilder> getItems() {
        return this.items;
    }

    private static String llIIIlIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlllI[0];
        while (ItemManager.llIlIllIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (null == null) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

