/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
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
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.custom.menus.MenuIcon;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.custom.menus.MenuType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.ItemBuilder;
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
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class MenuTeam
implements MenuInterface,
Listener {
    private final /* synthetic */ Player player;
    private static final /* synthetic */ int[] lIIlIlll;
    private final /* synthetic */ FileConfiguration config;
    private final /* synthetic */ MenuType menuType;
    private /* synthetic */ Inventory inventory;
    private final /* synthetic */ String name;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llIlIll;

    private static boolean llIllllII(int n, int n2) {
        return n < n2;
    }

    @Override
    public MenuInterface onClick(InventoryClickEvent inventoryClickEvent) {
        HData hData = this.plugin.getGameManager().getData(this.player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (MenuTeam.llIllIllI(arena)) {
            return this;
        }
        Team team = arena.getArenaTeams().get(inventoryClickEvent.getSlot());
        if (MenuTeam.llIllIlll(team)) {
            if (MenuTeam.llIllIIlI(team.getPlayers().contains(this.player) ? 1 : 0)) {
                this.player.sendMessage(this.plugin.text(this.player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIll[lIIlIlll[20]])));
                return this;
            }
            if (MenuTeam.llIllIIlI(team.isFull() ? 1 : 0)) {
                this.player.sendMessage(this.plugin.text(this.player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIll[lIIlIlll[21]])));
                return this;
            }
            if (MenuTeam.llIllIlll(hData.getObject(DataType.TEAM))) {
                Team team2 = (Team)hData.getObject(DataType.TEAM);
                team2.getPlayers().remove(this.player);
                "".length();
                hData.setObject(DataType.TEAM, null);
                "".length();
                team2.getPlayers().forEach(player -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player);
                    player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIll[lIIlIlll[41]]).replace(llIlIll[lIIlIlll[42]], this.player.getName())));
                });
                this.updateItem(arena, team2.getIdentifier());
            }
            team.getPlayers().add(this.player);
            "".length();
            hData.setObject(DataType.TEAM, team);
            "".length();
            team.getPlayers().forEach(player -> {
                HData hData = this.plugin.getGameManager().getData((Player)player);
                player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIll[lIIlIlll[39]]).replace(llIlIll[lIIlIlll[40]], this.player.getName())));
            });
            this.updateItem(arena, team.getIdentifier());
        }
        return this;
    }

    @Override
    public MenuInterface close() {
        this.player.closeInventory();
        return this;
    }

    public MenuTeam(HSkyWars hSkyWars, Player player, File file, MenuType menuType) {
        this.plugin = hSkyWars;
        this.player = player;
        this.menuType = menuType;
        this.config = YamlConfiguration.loadConfiguration((File)file);
        this.name = file.getName().replace(llIlIll[lIIlIlll[0]], llIlIll[lIIlIlll[1]]);
    }

    private static String lIIlIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public MenuInterface onClose(InventoryCloseEvent inventoryCloseEvent) {
        return this;
    }

    private static boolean llIllIIlI(int n) {
        return n != 0;
    }

    private static String lIIlIlIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    private void updateItem(Arena arena, int n) {
        Team team = arena.getArenaTeams().get(n);
        if (MenuTeam.llIllIllI(team)) {
            return;
        }
        Iterator<Player> iterator = arena.getCached().iterator();
        while (MenuTeam.llIllIIlI(iterator.hasNext() ? 1 : 0)) {
            Player player = iterator.next();
            MenuInterface menuInterface = this.plugin.getMenuManager().getOpenedMenu(player);
            if (MenuTeam.llIllIllI(menuInterface)) {
                "".length();
                if (-(9 ^ 0xD) < 0) continue;
                return;
            }
            Inventory inventory = menuInterface.getInventory();
            if (MenuTeam.llIllIlll(inventory) && MenuTeam.llIllIIlI(inventory.getTitle().equals(this.inventory.getTitle()) ? 1 : 0)) {
                ItemStack itemStack;
                if (MenuTeam.llIllIIlI(team.getPlayers().isEmpty() ? 1 : 0)) {
                    itemStack = new ItemStack(Material.matchMaterial((String)this.config.getString(llIlIll[lIIlIlll[22]])), lIIlIlll[1], (short)((byte)this.config.getInt(llIlIll[lIIlIlll[23]])));
                    "".length();
                    if (" ".length() <= 0) {
                        return;
                    }
                } else if (MenuTeam.llIllIIlI(team.isFull() ? 1 : 0)) {
                    itemStack = new ItemStack(Material.matchMaterial((String)this.config.getString(llIlIll[lIIlIlll[24]])), lIIlIlll[1], (short)((byte)this.config.getInt(llIlIll[lIIlIlll[25]])));
                    "".length();
                    if ("  ".length() >= (65 + 142 - 116 + 59 ^ 118 + 143 - 122 + 7)) {
                        return;
                    }
                } else {
                    itemStack = new ItemStack(Material.matchMaterial((String)this.config.getString(llIlIll[lIIlIlll[26]])), lIIlIlll[1], (short)((byte)this.config.getInt(llIlIll[lIIlIlll[27]])));
                }
                ItemBuilder itemBuilder = new ItemBuilder(itemStack);
                itemBuilder.setAmount(team.getPlayers().size());
                "".length();
                itemBuilder.setName(this.plugin.text(player, this.config.getString(llIlIll[lIIlIlll[28]]).replace(llIlIll[lIIlIlll[29]], team.getName())));
                "".length();
                Iterator iterator2 = this.config.getStringList(llIlIll[lIIlIlll[30]]).iterator();
                while (MenuTeam.llIllIIlI(iterator2.hasNext() ? 1 : 0)) {
                    String string = (String)iterator2.next();
                    if (MenuTeam.llIllIIlI(string.contains(llIlIll[lIIlIlll[31]]) ? 1 : 0)) {
                        if (MenuTeam.llIllIIlI(team.getPlayers().isEmpty() ? 1 : 0)) {
                            itemBuilder.addLoreLine(this.plugin.text(player, this.config.getString(llIlIll[lIIlIlll[32]])));
                            "".length();
                            "".length();
                            if (((0x28 ^ 0x65 ^ (8 ^ 0xC)) & (0x58 ^ 0x6A ^ (0xE5 ^ 0x9E) ^ -" ".length())) < ((36 + 98 - -53 + 5 ^ 144 + 48 - 184 + 141) & (0xE0 ^ 0x97 ^ (0x71 ^ 0x53) ^ -" ".length()))) {
                                return;
                            }
                        } else {
                            int n2 = lIIlIlll[0];
                            Iterator<Player> iterator3 = team.getPlayers().iterator();
                            while (MenuTeam.llIllIIlI(iterator3.hasNext() ? 1 : 0)) {
                                Player player2 = iterator3.next();
                                if (MenuTeam.llIllIlII(n2, lIIlIlll[5])) {
                                    "".length();
                                    if ((0x9C ^ 0x98) > "   ".length()) break;
                                    return;
                                }
                                itemBuilder.addLoreLine(this.plugin.text(player, this.config.getString(llIlIll[lIIlIlll[33]]).replace(llIlIll[lIIlIlll[34]], player2.getName())));
                                "".length();
                                ++n2;
                                "".length();
                                if ((0x8E ^ 0x8A) > " ".length()) continue;
                                return;
                            }
                            "".length();
                            if ((0x9B ^ 0x8B ^ (0x53 ^ 0x47)) != (68 + 24 - 53 + 111 ^ 128 + 136 - 176 + 58)) {
                                return;
                            }
                        }
                    } else if (MenuTeam.llIllIIlI(string.contains(llIlIll[lIIlIlll[35]]) ? 1 : 0)) {
                        if (MenuTeam.llIllIIlI(team.getPlayers().contains(player) ? 1 : 0)) {
                            itemBuilder.addLoreLine(this.plugin.text(player, this.config.getString(llIlIll[lIIlIlll[36]])));
                            "".length();
                            "".length();
                            if (" ".length() != " ".length()) {
                                return;
                            }
                        } else if (MenuTeam.llIllIIlI(team.isFull() ? 1 : 0)) {
                            itemBuilder.addLoreLine(this.plugin.text(player, this.config.getString(llIlIll[lIIlIlll[37]])));
                            "".length();
                            "".length();
                            if ("  ".length() != "  ".length()) {
                                return;
                            }
                        } else {
                            itemBuilder.addLoreLine(this.plugin.text(player, this.config.getString(llIlIll[lIIlIlll[38]])));
                            "".length();
                            "".length();
                            if (null != null) {
                                return;
                            }
                        }
                    } else {
                        itemBuilder.addLoreLine(this.plugin.text(player, string));
                        "".length();
                    }
                    "".length();
                    if (((0x29 ^ 0x50 ^ (0xD5 ^ 0x82)) & (41 + 68 - 21 + 89 ^ 90 + 72 - 130 + 127 ^ -" ".length())) <= ((0x7C ^ 0x65 ^ (0x48 ^ 0x7D)) & (120 + 21 - 107 + 126 ^ 71 + 67 - 30 + 32 ^ -" ".length()))) continue;
                    return;
                }
                inventory.setItem(n, itemBuilder.build());
            }
            "".length();
            if (((44 + 2 - 20 + 104 ^ 106 + 101 - 132 + 81) & (0xAD ^ 0x9F ^ (0x6C ^ 0x40) ^ -" ".length())) == 0) continue;
            return;
        }
    }

    @Override
    public String getName() {
        return this.name;
    }

    private static void llIllIIIl() {
        lIIlIlll = new int[44];
        MenuTeam.lIIlIlll[0] = (0x8B ^ 0xBE) & ~(0x3A ^ 0xF);
        MenuTeam.lIIlIlll[1] = " ".length();
        MenuTeam.lIIlIlll[2] = "  ".length();
        MenuTeam.lIIlIlll[3] = "   ".length();
        MenuTeam.lIIlIlll[4] = 104 + 134 - 161 + 91 ^ 109 + 134 - 87 + 16;
        MenuTeam.lIIlIlll[5] = 0xCA ^ 0xA5 ^ (0x3B ^ 0x51);
        MenuTeam.lIIlIlll[6] = 0x49 ^ 0x4F;
        MenuTeam.lIIlIlll[7] = 0x73 ^ 0x74;
        MenuTeam.lIIlIlll[8] = 0xBC ^ 0xB4;
        MenuTeam.lIIlIlll[9] = 0xFF ^ 0x91 ^ (0x5A ^ 0x3D);
        MenuTeam.lIIlIlll[10] = 0x9D ^ 0xB5 ^ (0x3F ^ 0x1D);
        MenuTeam.lIIlIlll[11] = 0x48 ^ 0x43;
        MenuTeam.lIIlIlll[12] = 0xB ^ 7;
        MenuTeam.lIIlIlll[13] = 0xAA ^ 0xA7;
        MenuTeam.lIIlIlll[14] = 0x73 ^ 0x7D;
        MenuTeam.lIIlIlll[15] = 4 ^ 0xB;
        MenuTeam.lIIlIlll[16] = 0x80 ^ 0xBE ^ (0xB7 ^ 0x99);
        MenuTeam.lIIlIlll[17] = 0x88 ^ 0x99;
        MenuTeam.lIIlIlll[18] = 0x27 ^ 0x35;
        MenuTeam.lIIlIlll[19] = 0xD3 ^ 0xC0;
        MenuTeam.lIIlIlll[20] = 0xA3 ^ 0x98 ^ (0x86 ^ 0xA9);
        MenuTeam.lIIlIlll[21] = 82 + 144 - 121 + 69 ^ 171 + 68 - 233 + 181;
        MenuTeam.lIIlIlll[22] = 150 + 48 - 38 + 9 ^ 150 + 171 - 203 + 73;
        MenuTeam.lIIlIlll[23] = 0x70 ^ 0x67;
        MenuTeam.lIIlIlll[24] = 72 + 123 - 67 + 11 ^ 102 + 130 - 188 + 103;
        MenuTeam.lIIlIlll[25] = 0x3A ^ 0x23;
        MenuTeam.lIIlIlll[26] = 0x33 ^ 7 ^ (0x88 ^ 0xA6);
        MenuTeam.lIIlIlll[27] = 42 + 73 - 56 + 80 ^ 42 + 96 - 111 + 117;
        MenuTeam.lIIlIlll[28] = 1 ^ 0x1D;
        MenuTeam.lIIlIlll[29] = 0xD8 ^ 0xC5;
        MenuTeam.lIIlIlll[30] = 0x51 ^ 0x19 ^ (0x1F ^ 0x49);
        MenuTeam.lIIlIlll[31] = 0xB0 ^ 0xC1 ^ (0xA ^ 0x64);
        MenuTeam.lIIlIlll[32] = 0xF ^ 0x2F;
        MenuTeam.lIIlIlll[33] = 0x2F ^ 0x38 ^ (0x27 ^ 0x11);
        MenuTeam.lIIlIlll[34] = 0x68 ^ 0x4A;
        MenuTeam.lIIlIlll[35] = 0x16 ^ 0x35;
        MenuTeam.lIIlIlll[36] = 0x46 ^ 0x62;
        MenuTeam.lIIlIlll[37] = 0x5C ^ 0x79;
        MenuTeam.lIIlIlll[38] = 0xA4 ^ 0x83 ^ " ".length();
        MenuTeam.lIIlIlll[39] = 0x31 ^ 0x16;
        MenuTeam.lIIlIlll[40] = 7 + 102 - 106 + 170 ^ 50 + 123 - 168 + 128;
        MenuTeam.lIIlIlll[41] = 0x2D ^ 0x6B ^ (0xD6 ^ 0xB9);
        MenuTeam.lIIlIlll[42] = 0x3B ^ 0x75 ^ (0x54 ^ 0x30);
        MenuTeam.lIIlIlll[43] = 0xC ^ 0x27;
    }

    @Override
    public FileConfiguration getConfig() {
        return this.config;
    }

    private static boolean llIllIlll(Object object) {
        return object != null;
    }

    private static void llIlIlIlI() {
        llIlIll = new String[lIIlIlll[43]];
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[0]] = MenuTeam.lIIlIIlll("+IXrfGn9Doc=", "ZMXAU");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[1]] = MenuTeam.lIIlIlIII("TzDdFx8G7l0=", "gyOSu");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[2]] = MenuTeam.lIIlIIlll("EVqYxGM56hH7sms4dB+2iQ==", "AfFbD");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[3]] = MenuTeam.lIIlIlIII("VihkGmHawGyYGxSl8mkJlMYdSYnL3Pw4z/wU6ZwECROVo8AUQXgE9w==", "xcQlB");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[4]] = MenuTeam.lIIlIIlll("A/Vb5wEyFuDnKOsyr1JCqg9+2gKZqUtPqP98NYAMpV0=", "dDfrv");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[5]] = MenuTeam.lIIlIlIII("6jRFTyMQQBhyZ7SLnlVTP1pJJ0e70n8iG1O/Kr4w9u4=", "YyelS");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[6]] = MenuTeam.lIIlllIIl("CwUwOisRFCEjHQwWJnkSFx05eRADBTQ=", "bqUWt");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[7]] = MenuTeam.lIIlllIIl("Bh4VPxQcDwQmIgENA3whAAMeMykDD14/KhsPAjsqAw==", "ojpRK");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[8]] = MenuTeam.lIIlIIlll("GEphIpYJTCd/wlvTCYKHjinRI0x9dE+y2bWdj5f5xD4=", "FIWON");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[9]] = MenuTeam.lIIlIIlll("6oAI6tfwsz1Xa/OUnWiNUHHCUPeBRa6t", "jYfof");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[10]] = MenuTeam.lIIlllIIl("XwU0ECA8GDVP", "cqQqM");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[11]] = MenuTeam.lIIlIlIII("8ESM4W0QUkgeyrP285cviy6RrrVMuNVt", "CPpeh");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[12]] = MenuTeam.lIIlIlIII("GI5kVjnef2Cc6P3QBVlNDx3OvQxE3sGm", "IDLJZ");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[13]] = MenuTeam.lIIlIlIII("ohBUc5k2dffn0z2UmJ2qlGZQ1h/KxZdR", "SZCUe");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[14]] = MenuTeam.lIIlIIlll("10eDv/8rHk+6EeUSje5ZepE/5tDBMF1a", "FtLxq");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[15]] = MenuTeam.lIIlIlIII("5m79DJOA9Es=", "yKbdX");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[16]] = MenuTeam.lIIlllIIl("bTMNKjQONBwqLTR5", "QGhKY");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[17]] = MenuTeam.lIIlIlIII("ORQC7Sc+HEvCAb93y9DkevT00TQumIbG", "uhxpz");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[18]] = MenuTeam.lIIlIlIII("yU+pFP6fxomjQOSvwJWaTwystUAOyhfK", "CpQCK");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[19]] = MenuTeam.lIIlllIIl("IxQZCAIyFAQBDSVfAwsKPxALCAY=", "Qqidc");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[20]] = MenuTeam.lIIlIlIII("rfiQ/mIBcSKSL4JW6Jxl6f64LWY3QFKP", "LxQSi");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[21]] = MenuTeam.lIIlIIlll("wPcp9PAmoE/C4ms6SK2U/JvJmu5G8S8F", "JzeLG");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[22]] = MenuTeam.lIIlIlIII("XtVy8hiXStujM37V8ptITcIVLx1TFL9DG2PEVjDD5A6/3AcVePeCSg==", "NvaRt");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[23]] = MenuTeam.lIIlIIlll("TdhpVP59qg/z+KLLcgQ5uZNCQec3jP3f+fiLXXBzMzI=", "sYMhl");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[24]] = MenuTeam.lIIlIlIII("rIuNc2PRxzIoTJX3Z3MTbEUD5Df0vtcLQ8eelyCuw54=", "VUFXs");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[25]] = MenuTeam.lIIlllIIl("IRYLJwk7Bxo+PyYFHWQwPQ4CZDIpFg8=", "HbnJV");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[26]] = MenuTeam.lIIlllIIl("DiU8OR4UNC0gKAk2KnorCDg3NSMLNHc5IBM0Kz0gCw==", "gQYTA");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[27]] = MenuTeam.lIIlllIIl("LywiKQ81PTMwOSg/NGo6KTEpJTIqPWkgMTI5", "FXGDP");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[28]] = MenuTeam.lIIlIlIII("/r9YkrQqP5KyPwTMvNyATao51htkXqj0", "RYOFh");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[29]] = MenuTeam.lIIlIlIII("Lbdxq8RviMCYFF43MTC/oQ==", "vfaxY");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[30]] = MenuTeam.lIIlIIlll("2A0SAg9BY+7moy5TIMBbQn7QNHC9s4zS", "odPGw");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[31]] = MenuTeam.lIIlIlIII("HcyQZ1+j7r/zOWD9emfM2OxOsqw4BNBR", "DJroj");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[32]] = MenuTeam.lIIlIlIII("Faq1H1HMHYdCmqAKb7wv8sDJJA4dzHfO", "PBnfn");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[33]] = MenuTeam.lIIlllIIl("CjMUDwcbMwkGCAx4EAYHFTsFFwML", "xVdcf");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[34]] = MenuTeam.lIIlllIIl("eBg2CiF6", "DvWgD");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[35]] = MenuTeam.lIIlllIIl("XScsMAw+ID0wFQRt", "aSIQa");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[36]] = MenuTeam.lIIlIlIII("/JemkO7VMlq6t/sfhfOYRlfYW5T7U6+9", "eZhlc");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[37]] = MenuTeam.lIIlllIIl("ARE2PycQESs2KAdaICYqHw==", "stFSF");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[38]] = MenuTeam.lIIlIlIII("OVmh0CuivjLtccIEFfczY5yZtdyR+Ppp", "wriLf");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[39]] = MenuTeam.lIIlIlIII("mBvqc/hZDJoFyWGhWlhNj/wcSIy9Sd4W", "OKjOz");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[40]] = MenuTeam.lIIlIIlll("0gAqRf+Myeo=", "TnYva");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[41]] = MenuTeam.lIIlIlIII("nNXX/QCD8tm3lZowf4tJlaiI6CSto2wa", "VcHhA");
        MenuTeam.llIlIll[MenuTeam.lIIlIlll[42]] = MenuTeam.lIIlIIlll("yky6S2vkscE=", "bkXQK");
    }

    @Override
    public MenuInterface update() {
        return this;
    }

    @Override
    public MenuInterface open() {
        HData hData = this.plugin.getGameManager().getData(this.player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        this.inventory = Bukkit.createInventory(null, (int)this.plugin.getUtil().getInventorySize(arena.getArenaTeams().size()), (String)this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[2]])));
        Iterator<Integer> iterator = arena.getArenaTeams().keySet().iterator();
        while (MenuTeam.llIllIIlI(iterator.hasNext() ? 1 : 0)) {
            ItemStack itemStack;
            int n = iterator.next();
            Team team = arena.getArenaTeams().get(n);
            if (MenuTeam.llIllIIlI(team.getPlayers().isEmpty() ? 1 : 0)) {
                itemStack = new ItemStack(Material.matchMaterial((String)this.config.getString(llIlIll[lIIlIlll[3]])), lIIlIlll[1], (short)((byte)this.config.getInt(llIlIll[lIIlIlll[4]])));
                "".length();
                if ((0x3E ^ 0x33 ^ (0xA2 ^ 0xAB)) <= 0) {
                    return null;
                }
            } else if (MenuTeam.llIllIIlI(team.isFull() ? 1 : 0)) {
                itemStack = new ItemStack(Material.matchMaterial((String)this.config.getString(llIlIll[lIIlIlll[5]])), lIIlIlll[1], (short)((byte)this.config.getInt(llIlIll[lIIlIlll[6]])));
                "".length();
                if (-" ".length() >= "  ".length()) {
                    return null;
                }
            } else {
                itemStack = new ItemStack(Material.matchMaterial((String)this.config.getString(llIlIll[lIIlIlll[7]])), lIIlIlll[1], (short)((byte)this.config.getInt(llIlIll[lIIlIlll[8]])));
            }
            ItemBuilder itemBuilder = new ItemBuilder(itemStack);
            itemBuilder.setAmount(team.getPlayers().size());
            "".length();
            itemBuilder.setName(this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[9]]).replace(llIlIll[lIIlIlll[10]], team.getName())));
            "".length();
            Iterator iterator2 = this.config.getStringList(llIlIll[lIIlIlll[11]]).iterator();
            while (MenuTeam.llIllIIlI(iterator2.hasNext() ? 1 : 0)) {
                String string = (String)iterator2.next();
                if (MenuTeam.llIllIIlI(string.contains(llIlIll[lIIlIlll[12]]) ? 1 : 0)) {
                    if (MenuTeam.llIllIIlI(team.getPlayers().isEmpty() ? 1 : 0)) {
                        itemBuilder.addLoreLine(this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[13]])));
                        "".length();
                        "".length();
                        if ("   ".length() < 0) {
                            return null;
                        }
                    } else {
                        int n2 = lIIlIlll[0];
                        Iterator<Player> iterator3 = team.getPlayers().iterator();
                        while (MenuTeam.llIllIIlI(iterator3.hasNext() ? 1 : 0)) {
                            Player player = iterator3.next();
                            if (MenuTeam.llIllIlII(n2, lIIlIlll[5])) {
                                "".length();
                                if (-(0x7D ^ 0x79) < 0) break;
                                return null;
                            }
                            itemBuilder.addLoreLine(this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[14]]).replace(llIlIll[lIIlIlll[15]], player.getName())));
                            "".length();
                            ++n2;
                            "".length();
                            if (-"  ".length() <= 0) continue;
                            return null;
                        }
                        "".length();
                        if ("   ".length() <= " ".length()) {
                            return null;
                        }
                    }
                } else if (MenuTeam.llIllIIlI(string.contains(llIlIll[lIIlIlll[16]]) ? 1 : 0)) {
                    if (MenuTeam.llIllIIlI(team.getPlayers().contains(this.player) ? 1 : 0)) {
                        itemBuilder.addLoreLine(this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[17]])));
                        "".length();
                        "".length();
                        if (" ".length() < -" ".length()) {
                            return null;
                        }
                    } else if (MenuTeam.llIllIIlI(team.isFull() ? 1 : 0)) {
                        itemBuilder.addLoreLine(this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[18]])));
                        "".length();
                        "".length();
                        if (-"  ".length() > 0) {
                            return null;
                        }
                    } else {
                        itemBuilder.addLoreLine(this.plugin.text(this.player, this.config.getString(llIlIll[lIIlIlll[19]])));
                        "".length();
                        "".length();
                        if ("  ".length() <= -" ".length()) {
                            return null;
                        }
                    }
                } else {
                    itemBuilder.addLoreLine(this.plugin.text(this.player, string));
                    "".length();
                }
                "".length();
                if (null == null) continue;
                return null;
            }
            this.inventory.setItem(n, itemBuilder.build());
            "".length();
            if ("  ".length() < "   ".length()) continue;
            return null;
        }
        this.player.openInventory(this.inventory);
        "".length();
        return this;
    }

    @Override
    public MenuInterface update(int n) {
        return this;
    }

    static {
        MenuTeam.llIllIIIl();
        MenuTeam.llIlIlIlI();
    }

    private static boolean llIllIlII(int n, int n2) {
        return n >= n2;
    }

    private static boolean llIllIllI(Object object) {
        return object == null;
    }

    @Override
    public HashMap<Integer, MenuIcon> getIcons() {
        return null;
    }

    @Override
    public MenuType getType() {
        return this.menuType;
    }

    private static String lIIlllIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlll[0];
        while (MenuTeam.llIllllII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() == "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

