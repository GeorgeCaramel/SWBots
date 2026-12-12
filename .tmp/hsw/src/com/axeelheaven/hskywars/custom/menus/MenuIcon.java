/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.Sound
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Player
 *  org.bukkit.event.inventory.ClickType
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.exception.HMenuException;
import com.axeelheaven.hskywars.custom.menus.MenuAction;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.options.cages.HCBlock;
import com.axeelheaven.hskywars.options.cages.HCData;
import com.axeelheaven.hskywars.options.killsounds.HSound;
import com.axeelheaven.hskywars.options.kits.Kit;
import com.axeelheaven.hskywars.util.ItemBuilder;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class MenuIcon {
    private static final /* synthetic */ int[] lIIlllllI;
    private final /* synthetic */ List<String> menuActions;
    private /* synthetic */ List<String> defaultLore;
    private final /* synthetic */ MenuInterface menuInterface;
    private final /* synthetic */ String section;
    private final /* synthetic */ ItemStack baseStack;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ int slot;
    private static final /* synthetic */ String[] llllIlII;
    private /* synthetic */ String defaultName;
    private final /* synthetic */ Player player;

    private static String lIlIlIIIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlllllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlllllI[0];
        while (MenuIcon.lllIIlIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x27 ^ 0x78 ^ (0xE8 ^ 0x94)) & ("  ".length() ^ (0x93 ^ 0xB2) ^ -" ".length())) <= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public void onClick(ClickType clickType) {
        Iterator<String> iterator = this.menuActions.iterator();
        while (MenuIcon.lllIIlIlII(iterator.hasNext() ? 1 : 0)) {
            String string;
            String string2 = iterator.next();
            String[] stringArray = string2.split(llllIlII[lIIlllllI[49]]);
            if (MenuIcon.lllIIlIlIl(stringArray.length, lIIlllllI[2])) {
                string = llllIlII[lIIlllllI[50]];
                "".length();
                if ((85 + 126 - 87 + 3 ^ (0x20 ^ 0x5B)) <= "   ".length()) {
                    return;
                }
            } else {
                string = stringArray[lIIlllllI[1]];
            }
            MenuAction menuAction = MenuAction.valueOf(stringArray[lIIlllllI[0]].toUpperCase());
            if (MenuIcon.lllIIlIllI(this.plugin.getMenuManager().getMenuActions().containsKey((Object)menuAction) ? 1 : 0)) {
                this.player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(llllIlII[lIIlllllI[51]]).append(menuAction.toString()).append(llllIlII[lIIlllllI[52]])));
                "".length();
                if (" ".length() <= "   ".length()) continue;
                return;
            }
            if ((!MenuIcon.lllIIlIllI(menuAction.equals((Object)MenuAction.SELECT_KIT) ? 1 : 0) || MenuIcon.lllIIlIlII(menuAction.equals((Object)MenuAction.BUY_KIT) ? 1 : 0)) && MenuIcon.lllIIlIlII(clickType.isShiftClick() ? 1 : 0) && MenuIcon.lllIIlIlII(this.plugin.getKitsManager().getKits().containsKey(string) ? 1 : 0)) {
                Kit kit = this.plugin.getKitsManager().getKit(string);
                final Inventory inventory = Bukkit.createInventory(null, (int)this.plugin.getUtil().getInventorySize(kit.getContents().size()), (String)String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[53]]).append(string)));
                List<ItemStack> list = kit.getContents();
                Inventory inventory2 = inventory;
                inventory2.getClass();
                "".length();
                list.forEach(itemStack -> {
                    ItemStack[] itemStackArray = new ItemStack[lIIlllllI[1]];
                    itemStackArray[MenuIcon.lIIlllllI[0]] = itemStack;
                    inventory2.addItem(itemStackArray);
                    "".length();
                });
                new BukkitRunnable(){

                    public void run() {
                        MenuIcon.this.player.openInventory(inventory);
                        "".length();
                    }
                }.runTask((Plugin)this.plugin);
                "".length();
                "".length();
                if ("  ".length() > 0) break;
                return;
            }
            if ((!MenuIcon.lllIIlIllI(menuAction.equals((Object)MenuAction.SELECT_SOUND) ? 1 : 0) || MenuIcon.lllIIlIlII(menuAction.equals((Object)MenuAction.BUY_SOUND) ? 1 : 0)) && MenuIcon.lllIIlIlII(clickType.isShiftClick() ? 1 : 0) && MenuIcon.lllIIllIll(this.plugin.getSoundManager().getSound(string))) {
                HSound hSound = this.plugin.getSoundManager().getSound(string);
                this.player.playSound(this.player.getLocation(), Sound.valueOf((String)hSound.getPlaySound().toUpperCase()), hSound.getVolume(), hSound.getPitch());
                "".length();
                if ("  ".length() > ((0xF7 ^ 0x92 ^ (0xB0 ^ 0x81)) & (86 + 37 - 55 + 76 ^ 127 + 30 - 118 + 157 ^ -" ".length()))) break;
                return;
            }
            if ((!MenuIcon.lllIIlIllI(menuAction.equals((Object)MenuAction.BUY_CAGE) ? 1 : 0) || MenuIcon.lllIIlIlII(menuAction.equals((Object)MenuAction.SELECT_CAGE) ? 1 : 0)) && MenuIcon.lllIIlIlII(clickType.isShiftClick() ? 1 : 0) && MenuIcon.lllIIllIll(this.plugin.getCagesManager().getCage(string)) && MenuIcon.lllIIllIll(this.plugin.getGameManager().getPreviewLocation()) && MenuIcon.lllIIllIll(this.plugin.getGameManager().getCosmeticLocation())) {
                HCData hCData;
                final Location location = this.plugin.getGameManager().getCosmeticLocation().clone();
                if (MenuIcon.lllIIlIlII(this.plugin.getGameManager().getInPreview().containsKey(this.player) ? 1 : 0)) {
                    hCData = (HCData)this.plugin.getGameManager().getInPreview().get(this.player);
                    this.plugin.getServer().getScheduler().cancelTask(hCData.getTaskID());
                    Iterator<List<HCBlock>> iterator2 = hCData.getCage().getArrayData().values().iterator();
                    while (MenuIcon.lllIIlIlII(iterator2.hasNext() ? 1 : 0)) {
                        List<HCBlock> list = iterator2.next();
                        list.forEach(hCBlock -> {
                            Location location2 = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ());
                            this.player.sendBlockChange(location2, location2.getBlock().getType(), location2.getBlock().getData());
                        });
                        this.plugin.getGameManager().getInPreview().remove(this.player);
                        "".length();
                        "".length();
                        if (((0x6F ^ 0x5D ^ (0xA3 ^ 0x81)) & (0x92 ^ 0x8E ^ (0x8F ^ 0x83) ^ -" ".length())) != " ".length()) continue;
                        return;
                    }
                }
                this.player.teleport(this.plugin.getGameManager().getPreviewLocation().clone());
                "".length();
                hCData = this.plugin.getCagesManager().getCage(string).preview(this.player, location.clone());
                this.plugin.getGameManager().getInPreview().put(this.player, hCData);
                "".length();
                new BukkitRunnable(){

                    private static boolean llIIlllIIlI(int n) {
                        return n != 0;
                    }

                    public void run() {
                        if (2.llIIlllIIlI(MenuIcon.this.plugin.getGameManager().getInPreview().containsKey(MenuIcon.this.player) ? 1 : 0)) {
                            MenuIcon.this.plugin.getServer().getScheduler().cancelTask(hCData.getTaskID());
                            Iterator<List<HCBlock>> iterator = hCData.getCage().getArrayData().values().iterator();
                            while (2.llIIlllIIlI(iterator.hasNext() ? 1 : 0)) {
                                List<HCBlock> list = iterator.next();
                                list.forEach(hCBlock -> {
                                    Location location2 = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ());
                                    MenuIcon.this.player.sendBlockChange(location2, location2.getBlock().getType(), location2.getBlock().getData());
                                });
                                MenuIcon.this.plugin.getGameManager().getInPreview().remove(MenuIcon.this.player);
                                "".length();
                                "".length();
                                if (" ".length() <= "   ".length()) continue;
                                return;
                            }
                            MenuIcon.this.player.teleport(MenuIcon.this.plugin.getGameManager().getSpawn().clone());
                            "".length();
                        }
                        this.cancel();
                    }
                }.runTaskLater((Plugin)this.plugin, 500L);
                "".length();
                "".length();
                if (((27 + 15 - 38 + 132 ^ 165 + 30 - 32 + 8) & (95 + 117 - 146 + 74 ^ 29 + 174 - 176 + 148 ^ -" ".length())) >= 0) break;
                return;
            }
            if (MenuIcon.lllIIlIllI(this.plugin.getMenuManager().getMenuActions().get((Object)menuAction).execute(this.player, string, this.menuInterface) ? 1 : 0)) {
                "".length();
                if (null == null) break;
                return;
            }
            "".length();
            if ("  ".length() > 0) continue;
            return;
        }
        this.menuInterface.update(this.slot);
        "".length();
    }

    private static void llIllllIIl() {
        llllIlII = new String[lIIlllllI[54]];
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[0]] = MenuIcon.lIlIIIlIll("GPo5VhA56C0=", "lXhWs");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[1]] = MenuIcon.lIlIIIlIll("S6K9tCGApFicZHZl/zcJzg==", "rfexd");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[2]] = MenuIcon.lIlIIIlIll("EAab0SB+uZ8IzGSXxjrkneRT9PBnAlk9", "pxEWl");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[3]] = MenuIcon.lIlIIIlIll("ExsbySZiCo8=", "sBWcN");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[4]] = MenuIcon.lIlIlIIIII("GgcM9jD49PMr3xKdfaMboA==", "jlgcf");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[5]] = MenuIcon.lIlIlIIIlI("eFZTNzo/GRh0JjIfUzk3NA9Tdg==", "ZzsTR");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[6]] = MenuIcon.lIlIlIIIII("j/FRUtuJkfqZX9YX+DdEWQ==", "IZvAT");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[7]] = MenuIcon.lIlIlIIIlI("cw==", "QEEhJ");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[8]] = MenuIcon.lIlIlIIIII("gxJCDvuyq24=", "ibfvM");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[9]] = MenuIcon.lIlIIIlIll("K7Wd88ouOmU=", "FqoLS");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[10]] = MenuIcon.lIlIlIIIlI("DSMcKhVK", "dWyGf");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[11]] = MenuIcon.lIlIlIIIII("KU814PwxgQ1+GVC919kmEg==", "QSnoC");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[12]] = MenuIcon.lIlIlIIIlI("EBksHwBX", "ymIrs");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[13]] = MenuIcon.lIlIIIlIll("5JecMqaQCrw=", "nRrXe");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[14]] = MenuIcon.lIlIlIIIlI("AzAdBTpE", "jDxhI");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[15]] = MenuIcon.lIlIlIIIlI("ZQYnMi45Aicq", "KkFFK");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[16]] = MenuIcon.lIlIlIIIII("J365UmcdXEM=", "sDLNf");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[17]] = MenuIcon.lIlIIIlIll("zDWZdR6eh9E=", "YXiTr");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[18]] = MenuIcon.lIlIIIlIll("/KQ6mjVsHzI=", "PABBo");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[19]] = MenuIcon.lIlIlIIIlI("fD44AjU+", "RMSwY");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[20]] = MenuIcon.lIlIlIIIlI("bQ==", "VUYAM");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[21]] = MenuIcon.lIlIIIlIll("VV8+m7H+hhLNnNpQCERHwQ==", "ZQeRt");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[22]] = MenuIcon.lIlIlIIIII("gNvzz5pHew8=", "fsZCS");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[23]] = MenuIcon.lIlIlIIIlI("QyoOIiA=", "mMbMW");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[24]] = MenuIcon.lIlIlIIIII("erA6Jfa40YY=", "RPKoH");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[25]] = MenuIcon.lIlIlIIIII("gmnpABKwfEU=", "pvORg");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[26]] = MenuIcon.lIlIlIIIlI("CxMHJjlM", "bgbKJ");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[27]] = MenuIcon.lIlIIIlIll("Qf63VaEzJT4=", "RwftI");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[28]] = MenuIcon.lIlIlIIIlI("CiwGASlN", "cXclZ");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[29]] = MenuIcon.lIlIIIlIll("86cMKG25uGQ=", "iSMtb");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[30]] = MenuIcon.lIlIlIIIII("7Q5JOdvVz3M=", "SPcJR");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[31]] = MenuIcon.lIlIlIIIlI("Xx44BBQ=", "qpYiq");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[32]] = MenuIcon.lIlIIIlIll("OUERG4bBJyA=", "TCClf");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[33]] = MenuIcon.lIlIlIIIII("mxOvSRXb2no=", "ncJEq");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[34]] = MenuIcon.lIlIIIlIll("86kXIGES4PA=", "NunaI");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[35]] = MenuIcon.lIlIlIIIII("LwVj4Nfh1dU=", "xMQEO");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[36]] = MenuIcon.lIlIlIIIII("ohsDE5NT4tk=", "uMpVY");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[37]] = MenuIcon.lIlIlIIIlI("YzoDNyM=", "MIoXW");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[38]] = MenuIcon.lIlIlIIIII("j3sSlhW0Q3c=", "CEVrt");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[39]] = MenuIcon.lIlIlIIIII("kEPNDnaOgfIo/1bQZtYWaQ==", "RXjqR");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[40]] = MenuIcon.lIlIIIlIll("SuC+7fg1M48=", "RPjVU");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[41]] = MenuIcon.lIlIlIIIII("lKerWNJAnskMhizATUs2xA==", "cTqGS");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[42]] = MenuIcon.lIlIlIIIII("slvARFsPvV4=", "wyrID");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[43]] = MenuIcon.lIlIlIIIlI("GCsVRTkvNxkKNmxh", "LCpeX");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[44]] = MenuIcon.lIlIlIIIlI("Q0sLDTwSSwENLUEOFwsqFUdPATEECARCLQkOTw88Dx5PQA==", "akobY");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[45]] = MenuIcon.lIlIlIIIlI("UkslAkQEAylMDQQOIUxG", "pkLld");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[46]] = MenuIcon.lIlIIIlIll("TqpClFQ7YgM=", "CqRPj");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[47]] = MenuIcon.lIlIlIIIlI("Ug==", "igtFp");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[48]] = MenuIcon.lIlIlIIIlI("ITIoAQ==", "OGDmD");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[49]] = MenuIcon.lIlIlIIIlI("Uw==", "hkbhf");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[50]] = MenuIcon.lIlIlIIIII("j4oZiruNpIQ=", "pTUkl");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[51]] = MenuIcon.lIlIlIIIlI("FysAAiFjKhZQKixjBBMwKiwLUGY=", "CCepD");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[52]] = MenuIcon.lIlIlIIIlI("Yw==", "Amzba");
        MenuIcon.llllIlII[MenuIcon.lIIlllllI[53]] = MenuIcon.lIlIlIIIlI("AjAhYG4=", "IYUZN");
    }

    public MenuIcon(HSkyWars hSkyWars, Player player, String string, MenuInterface menuInterface) {
        Object object;
        ItemStack itemStack;
        this.menuActions = new ArrayList<String>();
        this.player = player;
        this.plugin = hSkyWars;
        this.section = string;
        this.menuInterface = menuInterface;
        FileConfiguration fileConfiguration = menuInterface.getConfig();
        try {
            Material.matchMaterial((String)fileConfiguration.getString(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[0]]).append(string).append(llllIlII[lIIlllllI[1]]))));
            "".length();
            "".length();
        }
        catch (Exception exception) {
            throw new HMenuException(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[2]]).append(fileConfiguration.getString(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[3]]).append(string).append(llllIlII[lIIlllllI[4]])))).append(llllIlII[lIIlllllI[5]]).append(menuInterface.getName()).append(llllIlII[lIIlllllI[6]]).append(this.section).append(llllIlII[lIIlllllI[7]])), exception);
        }
        if ("   ".length() < 0) {
            throw null;
        }
        if (MenuIcon.lllIIlIlII(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[8]]).append(string).append(llllIlII[lIIlllllI[9]]))) ? 1 : 0)) {
            itemStack = new ItemStack(Material.matchMaterial((String)fileConfiguration.getString(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[10]]).append(string).append(llllIlII[lIIlllllI[11]])))), lIIlllllI[1], (short)((byte)fileConfiguration.getInt(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[12]]).append(string).append(llllIlII[lIIlllllI[13]])))));
            "".length();
            if (null != null) {
                throw null;
            }
        } else {
            itemStack = new ItemStack(Material.matchMaterial((String)fileConfiguration.getString(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[14]]).append(string).append(llllIlII[lIIlllllI[15]])))));
        }
        if (MenuIcon.lllIIlIlII(itemStack.getType().equals((Object)XMaterial.PLAYER_HEAD.parseMaterial()) ? 1 : 0) && MenuIcon.lllIIlIlII(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[16]]).append(string).append(llllIlII[lIIlllllI[17]]))) ? 1 : 0)) {
            object = fileConfiguration.getString(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[18]]).append(string).append(llllIlII[lIIlllllI[19]]))).split(llllIlII[lIIlllllI[20]]);
            itemStack = hSkyWars.getUtil().getCustomHead(object[lIIlllllI[0]], object[lIIlllllI[1]].replace(llllIlII[lIIlllllI[21]], this.player.getName()), lIIlllllI[1], (OfflinePlayer)player);
        }
        if (MenuIcon.lllIIlIlII(fileConfiguration.getBoolean(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[22]]).append(string).append(llllIlII[lIIlllllI[23]]))) ? 1 : 0)) {
            itemStack.addUnsafeEnchantment((Enchantment)hSkyWars.getUtil().getGlowEnchantment(), lIIlllllI[1]);
        }
        if (MenuIcon.lllIIlIlII(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[24]]).append(string).append(llllIlII[lIIlllllI[25]]))) ? 1 : 0)) {
            itemStack.setAmount(fileConfiguration.getInt(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[26]]).append(string).append(llllIlII[lIIlllllI[27]]))));
        }
        if (MenuIcon.lllIIlIlII(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[28]]).append(string).append(llllIlII[lIIlllllI[29]]))) ? 1 : 0)) {
            this.defaultName = fileConfiguration.getString(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[30]]).append(string).append(llllIlII[lIIlllllI[31]])));
        }
        if (MenuIcon.lllIIlIlII(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[32]]).append(string).append(llllIlII[lIIlllllI[33]]))) ? 1 : 0)) {
            this.defaultLore = fileConfiguration.getStringList(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[34]]).append(string).append(llllIlII[lIIlllllI[35]])));
        }
        this.baseStack = new ItemBuilder(itemStack).setLore(this.defaultLore).applyAttributes().build();
        this.slot = fileConfiguration.getInt(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[36]]).append(string).append(llllIlII[lIIlllllI[37]])));
        if (MenuIcon.lllIIlIlII(fileConfiguration.isSet(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[38]]).append(string).append(llllIlII[lIIlllllI[39]]))) ? 1 : 0)) {
            object = fileConfiguration.getStringList(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[40]]).append(string).append(llllIlII[lIIlllllI[41]]))).iterator();
            while (MenuIcon.lllIIlIlII(object.hasNext() ? 1 : 0)) {
                String string2 = (String)object.next();
                String[] stringArray = string2.split(llllIlII[lIIlllllI[42]]);
                int n = lIIlllllI[0];
                MenuAction[] menuActionArray = MenuAction.values();
                int n2 = menuActionArray.length;
                int n3 = lIIlllllI[0];
                while (MenuIcon.lllIIlIlIl(n3, n2)) {
                    MenuAction menuAction = menuActionArray[n3];
                    if (MenuIcon.lllIIlIlII(stringArray[lIIlllllI[0]].equalsIgnoreCase(menuAction.toString()) ? 1 : 0)) {
                        n = lIIlllllI[1];
                        "".length();
                        if (((0x1D ^ 0x4C) & ~(0x15 ^ 0x44)) == 0) break;
                        throw null;
                    }
                    ++n3;
                    "".length();
                    if ((0xA8 ^ 0xAC) > 0) continue;
                    throw null;
                }
                if (MenuIcon.lllIIlIllI(n)) {
                    throw new HMenuException(String.valueOf(new StringBuilder().append(llllIlII[lIIlllllI[43]]).append(stringArray[lIIlllllI[0]]).append(llllIlII[lIIlllllI[44]]).append(menuInterface.getName()).append(llllIlII[lIIlllllI[45]]).append(this.section).append(llllIlII[lIIlllllI[46]])));
                }
                this.menuActions.add(string2);
                "".length();
                "".length();
                if (((0xBB ^ 0xA3) & ~(0x76 ^ 0x6E)) >= -" ".length()) continue;
                throw null;
            }
        }
    }

    private static boolean lllIIlIlIl(int n, int n2) {
        return n < n2;
    }

    private static String lIlIIIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlllllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lllIIllIll(Object object) {
        return object != null;
    }

    public Player getPlayer() {
        return this.player;
    }

    private static boolean lllIIlIlII(int n) {
        return n != 0;
    }

    private static boolean lllIIlIllI(int n) {
        return n == 0;
    }

    public int getSlot() {
        return this.slot;
    }

    public String getName() {
        return this.plugin.text(this.player, this.defaultName);
    }

    private static void lllIIlIIll() {
        lIIlllllI = new int[55];
        MenuIcon.lIIlllllI[0] = (0x18 ^ 0x5F) & ~(4 ^ 0x43);
        MenuIcon.lIIlllllI[1] = " ".length();
        MenuIcon.lIIlllllI[2] = "  ".length();
        MenuIcon.lIIlllllI[3] = "   ".length();
        MenuIcon.lIIlllllI[4] = 0x79 ^ 0x7D;
        MenuIcon.lIIlllllI[5] = 0x7C ^ 0x26 ^ (0xDD ^ 0x82);
        MenuIcon.lIIlllllI[6] = 0x68 ^ 0x6E;
        MenuIcon.lIIlllllI[7] = 0x71 ^ 0x76;
        MenuIcon.lIIlllllI[8] = 0x9F ^ 0x97;
        MenuIcon.lIIlllllI[9] = 0xA7 ^ 0xAE;
        MenuIcon.lIIlllllI[10] = 0xB2 ^ 0x8C ^ (0x79 ^ 0x4D);
        MenuIcon.lIIlllllI[11] = 3 ^ 8;
        MenuIcon.lIIlllllI[12] = 0xFB ^ 0xB9 ^ (0x3A ^ 0x74);
        MenuIcon.lIIlllllI[13] = 0x9A ^ 0x97;
        MenuIcon.lIIlllllI[14] = 4 ^ 0xA;
        MenuIcon.lIIlllllI[15] = 0x63 ^ 0x30 ^ (0xF1 ^ 0xAD);
        MenuIcon.lIIlllllI[16] = 0x8D ^ 0x9D;
        MenuIcon.lIIlllllI[17] = 0x32 ^ 0x23;
        MenuIcon.lIIlllllI[18] = 0x71 ^ 0x65 ^ (0x17 ^ 0x11);
        MenuIcon.lIIlllllI[19] = 0x78 ^ 0x12 ^ (0x10 ^ 0x69);
        MenuIcon.lIIlllllI[20] = 0xD5 ^ 0xC1;
        MenuIcon.lIIlllllI[21] = 0x41 ^ 0x5E ^ (7 ^ 0xD);
        MenuIcon.lIIlllllI[22] = 77 + 38 - 6 + 37 ^ 39 + 32 - -4 + 57;
        MenuIcon.lIIlllllI[23] = 193 + 100 - 207 + 122 ^ 198 + 63 - 198 + 136;
        MenuIcon.lIIlllllI[24] = 0xB6 ^ 0xAE;
        MenuIcon.lIIlllllI[25] = 0x9E ^ 0xAC ^ (0x82 ^ 0xA9);
        MenuIcon.lIIlllllI[26] = 0x37 ^ 0x32 ^ (8 ^ 0x17);
        MenuIcon.lIIlllllI[27] = 0x28 ^ 0x33;
        MenuIcon.lIIlllllI[28] = 0x47 ^ 0x5B;
        MenuIcon.lIIlllllI[29] = 0x22 ^ 0x3F;
        MenuIcon.lIIlllllI[30] = 46 + 7 - 20 + 124 ^ 25 + 43 - 20 + 83;
        MenuIcon.lIIlllllI[31] = 0xAC ^ 0xB3;
        MenuIcon.lIIlllllI[32] = 136 + 8 - 56 + 76 ^ 66 + 37 - 16 + 45;
        MenuIcon.lIIlllllI[33] = 0x8F ^ 0xAB ^ (6 ^ 3);
        MenuIcon.lIIlllllI[34] = 0x1C ^ 0x3E;
        MenuIcon.lIIlllllI[35] = 0xAD ^ 0xC0 ^ (0x29 ^ 0x67);
        MenuIcon.lIIlllllI[36] = 0x87 ^ 0xA3;
        MenuIcon.lIIlllllI[37] = 143 + 2 - 94 + 104 ^ 58 + 153 - 132 + 111;
        MenuIcon.lIIlllllI[38] = 0x62 ^ 0x44;
        MenuIcon.lIIlllllI[39] = 0x76 ^ 0x48 ^ (0x20 ^ 0x39);
        MenuIcon.lIIlllllI[40] = 0x9B ^ 0xB3;
        MenuIcon.lIIlllllI[41] = 0x1E ^ 0x37;
        MenuIcon.lIIlllllI[42] = 130 + 109 - 197 + 103 ^ 183 + 116 - 263 + 151;
        MenuIcon.lIIlllllI[43] = 0x32 ^ 0x19;
        MenuIcon.lIIlllllI[44] = 0x7E ^ 0x52;
        MenuIcon.lIIlllllI[45] = 0x63 ^ 0x4E;
        MenuIcon.lIIlllllI[46] = 0x6C ^ 0x45 ^ (0xC3 ^ 0xC4);
        MenuIcon.lIIlllllI[47] = 22 + 34 - -66 + 11 ^ 113 + 141 - 226 + 142;
        MenuIcon.lIIlllllI[48] = 0x9F ^ 0xAF;
        MenuIcon.lIIlllllI[49] = 0x26 ^ 0x17;
        MenuIcon.lIIlllllI[50] = 0x95 ^ 0xC4 ^ (0xFF ^ 0x9C);
        MenuIcon.lIIlllllI[51] = 0x98 ^ 0xAB;
        MenuIcon.lIIlllllI[52] = 0x34 ^ 0x3E ^ (0x63 ^ 0x5D);
        MenuIcon.lIIlllllI[53] = 0xB9 ^ 0x8C;
        MenuIcon.lIIlllllI[54] = 0x6F ^ 0x36 ^ (0x17 ^ 0x78);
    }

    static {
        MenuIcon.lllIIlIIll();
        MenuIcon.llIllllIIl();
    }

    public String getSection() {
        return this.section;
    }

    public ItemStack onRender() {
        ItemBuilder itemBuilder = new ItemBuilder(this.baseStack.clone());
        itemBuilder.setName(this.getName());
        "".length();
        itemBuilder.setLore(this.getLore());
        "".length();
        return itemBuilder.build();
    }

    private String replace(String string) {
        Iterator<String> iterator = this.menuActions.iterator();
        while (MenuIcon.lllIIlIlII(iterator.hasNext() ? 1 : 0)) {
            String string2;
            String string3 = iterator.next();
            String[] stringArray = string3.split(llllIlII[lIIlllllI[47]]);
            if (MenuIcon.lllIIlIlIl(stringArray.length, lIIlllllI[2])) {
                string2 = llllIlII[lIIlllllI[48]];
                "".length();
                if ("  ".length() != "  ".length()) {
                    return null;
                }
            } else {
                string2 = stringArray[lIIlllllI[1]];
            }
            MenuAction menuAction = MenuAction.valueOf(stringArray[lIIlllllI[0]].toUpperCase());
            if (MenuIcon.lllIIlIlII(this.plugin.getMenuManager().getMenuActions().containsKey((Object)menuAction) ? 1 : 0)) {
                return this.plugin.getMenuManager().getMenuActions().get((Object)menuAction).replacement(this.player, string, string2, this.menuInterface);
            }
            "".length();
            if ((0xD ^ 8) != 0) continue;
            return null;
        }
        return string;
    }

    public List<String> getLore() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (MenuIcon.lllIIllIll(this.defaultLore) && MenuIcon.lllIIlIllI(this.defaultLore.isEmpty() ? 1 : 0)) {
            Iterator<String> iterator = this.defaultLore.iterator();
            while (MenuIcon.lllIIlIlII(iterator.hasNext() ? 1 : 0)) {
                String string = iterator.next();
                arrayList.add(String.valueOf(new StringBuilder().append(ChatColor.WHITE).append(this.plugin.text(this.player, this.replace(string)))));
                "".length();
                "".length();
                if (" ".length() < "  ".length()) continue;
                return null;
            }
        }
        return arrayList;
    }

    private static String lIlIlIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlllllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlllllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

