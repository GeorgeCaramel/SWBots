/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Chest
 *  org.bukkit.block.DoubleChest
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.arenas.chests;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.chests.HChest;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Chest;
import org.bukkit.block.DoubleChest;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.plugin.Plugin;

public class ChestGame {
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ Hologram hologram;
    private final /* synthetic */ DoubleChest doubleChest;
    private final /* synthetic */ Inventory inventory;
    private final /* synthetic */ Location location;
    private final /* synthetic */ Arena arena;
    private static final /* synthetic */ String[] lIIlIllIl;
    private static final /* synthetic */ int[] lIIllllII;
    private /* synthetic */ boolean opened;

    private static boolean llIllllllI(int n) {
        return n == 0;
    }

    private static boolean lllIIIIlll(int n, int n2) {
        return n >= n2;
    }

    private static void llIlIIllII() {
        lIIlIllIl = new String[lIIllllII[11]];
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[0]] = ChestGame.llIIlllIlI("DyktADAVJywceQQuJBwj", "gFAoW");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[1]] = ChestGame.llIIlllIll("1um+hzulh1XGbSZHkRWqHZGgZnmynKGz", "Oqqxl");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[2]] = ChestGame.llIIlllIll("tW5/iXY4zMz3hvx7yAOb0ndiBjk0PtP0", "WZmYM");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[3]] = ChestGame.llIIlllIll("4Jv5E2eJHgY=", "QJjkw");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[4]] = ChestGame.llIIlllIlI("XzkPOBRd", "cMfUq");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[5]] = ChestGame.llIIlllIlI("EjUKIikIOws+YBkyAz46JT8LPToD", "zZfMN");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[6]] = ChestGame.llIIlllIll("DUZbVtwiuYE=", "aZfzg");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[7]] = ChestGame.llIIlllIll("NROjlNYGsAQ=", "iSUOc");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[8]] = ChestGame.llIIlllIll("xTpHKVQ+oRQeXjAc5kCHdCqw5WdNIP0R", "DGPIw");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[9]] = ChestGame.llIIlllIlI("GSEeFS8DLx8JZhImFwk8LjwXHCEdIg==", "qNrzH");
        ChestGame.lIIlIllIl[ChestGame.lIIllllII[10]] = ChestGame.llIIlllIll("mph2qsXCZq0=", "Xyayl");
    }

    public boolean isOpened() {
        return this.opened;
    }

    public ChestGame delete() {
        if (ChestGame.lllIIIIIlI(this.hologram)) {
            this.hologram.delete();
        }
        if (ChestGame.lllIIIIIlI(this.doubleChest)) {
            Location location = ((Chest)this.doubleChest.getRightSide()).getLocation();
            location.getBlock().breakNaturally();
            "".length();
            Location location2 = ((Chest)this.doubleChest.getLeftSide()).getLocation();
            location2.getBlock().breakNaturally();
            "".length();
            this.arena.getArenaChests().remove(location);
            "".length();
            this.arena.getArenaChests().remove(location2);
            "".length();
            "".length();
            if (null != null) {
                return null;
            }
        } else {
            this.arena.getArenaChests().remove(this.location);
            "".length();
        }
        return this;
    }

    private static boolean lllIIIIlII(Object object) {
        return object == null;
    }

    private static String llIIlllIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIllllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIllllII[0];
        while (ChestGame.lllIIIlIlI(n3, n2)) {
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

    public ChestGame open(boolean bl) {
        try {
            if (ChestGame.lllIIIIIII(this.location.getBlock().getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) && ChestGame.lllIIIIIII(this.location.getChunk().isLoaded() ? 1 : 0)) {
                this.plugin.getServer().getScheduler().runTask((Plugin)this.plugin, () -> {
                    if (ChestGame.lllIIIIIlI(this.doubleChest)) {
                        this.plugin.getNmsInterface().openChest(((Chest)this.doubleChest.getRightSide()).getLocation(), bl);
                        this.plugin.getNmsInterface().openChest(((Chest)this.doubleChest.getLeftSide()).getLocation(), bl);
                        "".length();
                        if ((0xB6 ^ 0xA5 ^ (0xBF ^ 0xA8)) <= -" ".length()) {
                            return;
                        }
                    } else {
                        this.plugin.getNmsInterface().openChest(this.location.clone(), bl);
                    }
                });
                "".length();
            }
            this.opened = bl;
            "".length();
        }
        catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
        if ((0xB3 ^ 0xB6) <= 0) {
            return null;
        }
        return this;
    }

    private static boolean lllIIIIIII(int n) {
        return n != 0;
    }

    public DoubleChest getDoubleChest() {
        return this.doubleChest;
    }

    private static void llIlllllIl() {
        lIIllllII = new int[12];
        ChestGame.lIIllllII[0] = (39 + 4 - -59 + 32 ^ 9 + 39 - 13 + 106) & (0xF7 ^ 0xB6 ^ (0xED ^ 0xA7) ^ -" ".length());
        ChestGame.lIIllllII[1] = " ".length();
        ChestGame.lIIllllII[2] = "  ".length();
        ChestGame.lIIllllII[3] = "   ".length();
        ChestGame.lIIllllII[4] = 0x18 ^ 0x1C;
        ChestGame.lIIllllII[5] = 0xA5 ^ 0xA0;
        ChestGame.lIIllllII[6] = 0x3A ^ 0x24 ^ (0x69 ^ 0x71);
        ChestGame.lIIllllII[7] = 0xA7 ^ 0xA0;
        ChestGame.lIIllllII[8] = 0x58 ^ 0x43 ^ (0x73 ^ 0x60);
        ChestGame.lIIllllII[9] = 0x7D ^ 0x20 ^ (0x39 ^ 0x6D);
        ChestGame.lIIllllII[10] = 0x94 ^ 0x9E;
        ChestGame.lIIllllII[11] = 0xD6 ^ 0x8D ^ (0xFF ^ 0xAF);
    }

    public Location getLocation() {
        return this.location;
    }

    public void setOpened(boolean bl) {
        this.opened = bl;
    }

    public ChestGame hologram() {
        if (ChestGame.lllIIIIlII(this.hologram)) {
            Location location;
            if (ChestGame.lllIIIIIlI(this.doubleChest)) {
                location = this.doubleChest.getLocation().clone().add(0.5, 0.0, 0.5);
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                location = this.location.clone().add(0.5, 0.0, 0.5);
            }
            this.hologram = this.plugin.getHologramManager().createHologram(location);
            Bukkit.getWorld((String)this.arena.getName()).getPlayers().forEach(player -> {
                this.hologram.setLines((Player)player, this.getHologramLines((Player)player)).update((Player)player);
                "".length();
            });
        }
        return this;
    }

    private static boolean lllIIIIIlI(Object object) {
        return object != null;
    }

    private static String llIIlllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIllllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public ChestGame(HSkyWars hSkyWars, Arena arena, Location location) {
        Chest chest;
        InventoryHolder inventoryHolder;
        this.location = location;
        this.plugin = hSkyWars;
        this.arena = arena;
        if (ChestGame.llIllllllI(location.getBlock().getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0)) {
            this.delete();
            "".length();
        }
        if (ChestGame.lllIIIIIII((inventoryHolder = (chest = (Chest)location.getBlock().getState()).getInventory().getHolder()) instanceof DoubleChest)) {
            DoubleChest doubleChest = (DoubleChest)inventoryHolder;
            Location location2 = ((Chest)doubleChest.getRightSide()).getLocation();
            if (ChestGame.llIllllllI(this.arena.getArenaChests().containsKey(location2) ? 1 : 0)) {
                this.arena.getArenaChests().put(location2, this);
                "".length();
            }
            Location location3 = ((Chest)doubleChest.getLeftSide()).getLocation();
            if (ChestGame.llIllllllI(this.arena.getArenaChests().containsKey(location3) ? 1 : 0)) {
                this.arena.getArenaChests().put(location3, this);
                "".length();
            }
            this.doubleChest = doubleChest;
            this.inventory = doubleChest.getInventory();
            "".length();
            if (null != null) {
                throw null;
            }
        } else {
            this.doubleChest = null;
            this.inventory = chest.getInventory();
        }
    }

    private List<String> getHologramLines(Player player) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HData hData = this.plugin.getGameManager().getData(player);
        HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
        Iterator<String> iterator = hConfiguration.getStringList(lIIlIllIl[lIIllllII[0]]).iterator();
        while (ChestGame.lllIIIIIII(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            if (ChestGame.lllIIIIIII(string.equalsIgnoreCase(lIIlIllIl[lIIllllII[1]]) ? 1 : 0)) {
                int n = this.countItems();
                if (ChestGame.lllIIIIlll(n, lIIllllII[1])) {
                    arrayList.add(this.plugin.text(hConfiguration.getString(lIIlIllIl[lIIllllII[2]]).replace(lIIlIllIl[lIIllllII[3]], String.valueOf(n)).replace(lIIlIllIl[lIIllllII[4]], this.plugin.getUtil().getSeconds(this.arena.getMatchEvent().getSeconds(), lIIllllII[0]))));
                    "".length();
                    "".length();
                    if (" ".length() == 0) {
                        return null;
                    }
                } else {
                    arrayList.add(this.plugin.text(hConfiguration.getString(lIIlIllIl[lIIllllII[5]]).replace(lIIlIllIl[lIIllllII[6]], String.valueOf(n)).replace(lIIlIllIl[lIIllllII[7]], this.plugin.getUtil().getSeconds(this.arena.getMatchEvent().getSeconds(), lIIllllII[0]))));
                    "".length();
                }
                "".length();
                if (-" ".length() >= 0) {
                    return null;
                }
            } else if (ChestGame.lllIIIIIII(string.equalsIgnoreCase(lIIlIllIl[lIIllllII[8]]) ? 1 : 0)) {
                if (ChestGame.lllIIIIIlI(this.arena.getMatchEvent()) && ChestGame.lllIIIIIII(this.arena.getMatchEvent().getEventType().equals((Object)EventType.REFILL) ? 1 : 0) && ChestGame.llIllllllI(this.arena.getMatchEvent().executed() ? 1 : 0)) {
                    arrayList.add(this.plugin.text(hConfiguration.getString(lIIlIllIl[lIIllllII[9]]).replace(lIIlIllIl[lIIllllII[10]], this.plugin.getUtil().getSeconds(this.arena.getMatchEvent().getSeconds(), lIIllllII[0]))));
                    "".length();
                    "".length();
                    if (-" ".length() != -" ".length()) {
                        return null;
                    }
                }
            } else {
                arrayList.add(this.plugin.text(string));
                "".length();
            }
            "".length();
            if (((0xB5 ^ 0xBA ^ (0x6D ^ 2)) & (45 + 88 - 45 + 166 ^ 0 + 81 - -20 + 57 ^ -" ".length())) < "   ".length()) continue;
            return null;
        }
        return arrayList;
    }

    public ChestGame refill() {
        boolean bl;
        this.opened = lIIllllII[0];
        HChest hChest = this.plugin.getChestManager().getChest(this.arena.getChestVotes().get());
        if (ChestGame.lllIIIIIlI(this.doubleChest)) {
            bl = lIIllllII[1];
            "".length();
            if ((0x7B ^ 0x7F) <= 0) {
                return null;
            }
        } else {
            bl = lIIllllII[0];
        }
        hChest.refill(this.inventory, bl, this.location.getBlock().getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()));
        return this;
    }

    private static boolean lllIIIlIlI(int n, int n2) {
        return n < n2;
    }

    private int countItems() {
        int n = lIIllllII[0];
        Inventory inventory = this.inventory;
        int n2 = lIIllllII[0];
        while (ChestGame.lllIIIlIlI(n2, inventory.getSize())) {
            if (ChestGame.lllIIIIIlI(inventory.getItem(n2)) && ChestGame.llIllllllI(inventory.getItem(n2).getType().equals((Object)Material.AIR) ? 1 : 0)) {
                ++n;
            }
            ++n2;
            "".length();
            if ("   ".length() == "   ".length()) continue;
            return (1 + 124 - 56 + 77 ^ 121 + 65 - 103 + 84) & (39 + 14 - -17 + 99 ^ 8 + 128 - 44 + 64 ^ -" ".length());
        }
        return n;
    }

    public ChestGame update() {
        if (ChestGame.lllIIIIIlI(this.hologram)) {
            Bukkit.getWorld((String)this.arena.getName()).getPlayers().forEach(player -> {
                this.hologram.setLines((Player)player, this.getHologramLines((Player)player)).update((Player)player);
                "".length();
            });
        }
        return this;
    }

    static {
        ChestGame.llIlllllIl();
        ChestGame.llIlIIllII();
    }
}

