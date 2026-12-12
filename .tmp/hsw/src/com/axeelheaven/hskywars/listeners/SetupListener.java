/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.inventory.ClickType
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.player.PlayerDropItemEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaSpawn;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.chests.HChest;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.cages.HCageEdit;
import com.axeelheaven.hskywars.util.Cuboid;
import com.axeelheaven.hskywars.util.ItemBuilder;
import com.axeelheaven.hskywars.util.NBTEditor;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.axeelheaven.hskywars.util.xseries.XSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class SetupListener
implements Listener {
    private final /* synthetic */ ItemStack[] itemsCages;
    private static /* synthetic */ SetupListener instance;
    private static final /* synthetic */ String[] lIlIlIlIl;
    private static final /* synthetic */ int[] lllllIlll;
    private final /* synthetic */ ItemStack[] itemsSetup;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Player, Long> edit;
    private final /* synthetic */ ItemStack itemStickCage;
    private final /* synthetic */ ItemStack[] itemsWaitting;

    static {
        SetupListener.llIIIIllIIl();
        SetupListener.llIIIIIIlIl();
    }

    private static boolean llIIIIlllII(Object object) {
        return object != null;
    }

    private static String llllllIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllllIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllllIlll[0];
        while (SetupListener.llIIIlIIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x94 ^ 0x90) > "   ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent playerDropItemEvent) {
        if (SetupListener.llIIIIlllII(playerDropItemEvent.getItemDrop().getItemStack()) && SetupListener.llIIIIlllIl(this.plugin.getGameManager().getSetup().containsKey(playerDropItemEvent.getPlayer()) ? 1 : 0)) {
            playerDropItemEvent.setCancelled(lllllIlll[1]);
        }
    }

    private static boolean llIIIIllllI(int n) {
        return n == 0;
    }

    private static boolean llIIIllIllI(int n, int n2) {
        return n >= n2;
    }

    private void removeSpawnMenu(Player player) {
        Arena arena = this.plugin.getGameManager().getSetup().get(player);
        Inventory inventory = Bukkit.createInventory(null, (int)this.plugin.getUtil().getInventorySize(arena.getSpawnpoints().size()), (String)lIlIlIlIl[lllllIlll[141]]);
        int n = lllllIlll[0];
        Iterator<ArenaSpawn> iterator = arena.getSpawnpoints().iterator();
        while (SetupListener.llIIIIlllIl(iterator.hasNext() ? 1 : 0)) {
            ArenaSpawn arenaSpawn = iterator.next();
            Object[] objectArray = new Object[lllllIlll[1]];
            objectArray[SetupListener.lllllIlll[0]] = lIlIlIlIl[lllllIlll[145]];
            ItemStack itemStack = NBTEditor.set(new ItemBuilder(XMaterial.ITEM_FRAME).setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[142]]).append(arenaSpawn.getPosition()))).addLoreLine(lIlIlIlIl[lllllIlll[143]]).addLoreLine(lIlIlIlIl[lllllIlll[144]]).applyAttributes().build(), this.plugin.getUtil().getStringFormLocation(arenaSpawn.getLocation()), objectArray);
            inventory.setItem(n, itemStack);
            ++n;
            "".length();
            if (-"   ".length() < 0) continue;
            return;
        }
        player.openInventory(inventory);
        "".length();
    }

    private String c(String string) {
        return ChatColor.translateAlternateColorCodes((char)lllllIlll[38], (String)string);
    }

    private void defaultVotesMenu(Player player) {
        Inventory inventory = Bukkit.createInventory(null, (int)lllllIlll[36], (String)lIlIlIlIl[lllllIlll[146]]);
        Arena arena = this.plugin.getGameManager().getSetup().get(player);
        inventory.setItem(lllllIlll[10], new ItemBuilder(XMaterial.CHEST).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[147]]).append(arena.getChestVotes().getDefaultVote()))).build());
        inventory.setItem(lllllIlll[12], new ItemBuilder(XMaterial.CLOCK).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[148]]).append(arena.getTimeVote().getDefaultVote()))).build());
        inventory.setItem(lllllIlll[14], new ItemBuilder(XMaterial.GOLDEN_APPLE).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[149]]).append(arena.getHealthVote().getDefaultVote()))).build());
        inventory.setItem(lllllIlll[16], new ItemBuilder(XMaterial.SNOWBALL).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[150]]).append(arena.getProjectileVote().getDefaultVote()))).build());
        inventory.setItem(lllllIlll[20], new ItemBuilder(XMaterial.DRAGON_EGG).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[151]]).append(arena.getEventVote().getDefaultVote()))).build());
        inventory.setItem(lllllIlll[22], new ItemBuilder(XMaterial.BEDROCK).applyAttributes().setName(lIlIlIlIl[lllllIlll[152]]).build());
        inventory.setItem(lllllIlll[24], new ItemBuilder(XMaterial.BEDROCK).applyAttributes().setName(lIlIlIlIl[lllllIlll[153]]).build());
        inventory.setItem(lllllIlll[27], new ItemBuilder(XMaterial.ARROW).applyAttributes().setName(lIlIlIlIl[lllllIlll[154]]).build());
        player.openInventory(inventory);
        "".length();
    }

    public void setItemsCages(Player player) {
        this.plugin.getGameManager().getData(player).getInventoryData().save(player);
        player.getInventory().clear();
        player.getInventory().setHeldItemSlot(lllllIlll[0]);
        Arrays.stream((Object[])this.itemsCages.clone()).forEach(itemStack -> {
            ItemStack[] itemStackArray = new ItemStack[lllllIlll[1]];
            itemStackArray[SetupListener.lllllIlll[0]] = itemStack.clone();
            player.getInventory().addItem(itemStackArray);
            "".length();
        });
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent playerInteractEvent) {
        Object object;
        Player player = playerInteractEvent.getPlayer();
        ItemStack itemStack = playerInteractEvent.getItem();
        if (SetupListener.llIIIIlllII(itemStack) && SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemsWaitting[lllllIlll[0]]) ? 1 : 0) && SetupListener.llIIIIlllIl(this.plugin.getGameManager().getEditWaitting().containsKey(player) ? 1 : 0) && (!SetupListener.llIIIIllllI(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0) || SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0))) {
            object = playerInteractEvent.getClickedBlock().getLocation();
            if (SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0)) {
                this.plugin.getGameManager().getEditWaitting().get(player).setFirst((Location)object);
                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[19]]));
                "".length();
                if ("  ".length() >= (110 + 84 - 4 + 8 ^ 133 + 165 - 139 + 35)) {
                    return;
                }
            } else if (SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0)) {
                this.plugin.getGameManager().getEditWaitting().get(player).setSecond((Location)object);
                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[20]]));
            }
            playerInteractEvent.setCancelled(lllllIlll[1]);
        }
        if (SetupListener.llIIIIlllII(itemStack) && SetupListener.llIIIIlllIl(this.plugin.getGameManager().getCages().containsKey(player) ? 1 : 0)) {
            if (SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemsCages[lllllIlll[0]]) ? 1 : 0) && (!SetupListener.llIIIIllllI(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0) || SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_AIR) ? 1 : 0))) {
                this.openCagesMenu(player);
                playerInteractEvent.setCancelled(lllllIlll[1]);
                "".length();
                if ((0x63 ^ 0x42 ^ (0xB ^ 0x2F)) == 0) {
                    return;
                }
            } else if (SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemStickCage) ? 1 : 0) && (!SetupListener.llIIIIllllI(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0) || SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0))) {
                object = this.plugin.getGameManager().getCages().get(player);
                if (SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0)) {
                    ((HCageEdit)object).getCorners().setFirst(playerInteractEvent.getClickedBlock().getLocation().clone());
                    player.sendMessage(this.c(lIlIlIlIl[lllllIlll[21]]));
                    "".length();
                    if (((38 + 10 - -66 + 28 ^ 94 + 73 - 54 + 21) & (45 + 60 - -38 + 2 ^ 138 + 66 - 183 + 132 ^ -" ".length())) != 0) {
                        return;
                    }
                } else {
                    ((HCageEdit)object).getCorners().setSecond(playerInteractEvent.getClickedBlock().getLocation().clone());
                    player.sendMessage(this.c(lIlIlIlIl[lllllIlll[22]]));
                }
                if (SetupListener.llIIIIlllII(((HCageEdit)object).getCorners().getFirst()) && SetupListener.llIIIIlllII(((HCageEdit)object).getCorners().getSecond())) {
                    ItemStack[] itemStackArray = new ItemStack[lllllIlll[1]];
                    itemStackArray[SetupListener.lllllIlll[0]] = this.itemStickCage.clone();
                    player.getInventory().removeItem(itemStackArray);
                    "".length();
                }
                player.playSound(player.getLocation(), XSound.BLOCK_GLASS_BREAK.parseSound(), 1.0f, 1.0f);
                playerInteractEvent.setCancelled(lllllIlll[1]);
            }
        }
        if (SetupListener.llIIIIlllII(itemStack) && SetupListener.llIIIIlllIl(this.plugin.getGameManager().getSetup().containsKey(playerInteractEvent.getPlayer()) ? 1 : 0)) {
            object = this.plugin.getGameManager().getSetup().get(player);
            if (SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemsSetup[lllllIlll[0]]) ? 1 : 0)) {
                Location location = player.getLocation().clone().add(0.0, 0.0, 0.0).getBlock().getLocation();
                location.setPitch(player.getLocation().getPitch());
                location.setYaw(player.getLocation().getYaw());
                if (!SetupListener.llIIIIllllI(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0) || SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_AIR) ? 1 : 0)) {
                    if (SetupListener.llIIIIlllIl(this.edit.containsKey(player) ? 1 : 0) && SetupListener.llIIIlIIIlI(SetupListener.llIIIIllIlI(System.currentTimeMillis(), this.edit.get(player)))) {
                        Long l = Math.max(this.edit.get(player) - System.currentTimeMillis(), 0L);
                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[23]]).append(this.plugin.getUtil().formatMilisecondsToSeconds(l)).append(lIlIlIlIl[lllllIlll[24]]))));
                        playerInteractEvent.setCancelled(lllllIlll[1]);
                        return;
                    }
                    ((Arena)object).getSpawnpoints().add(new ArenaSpawn(location, ((Arena)object).getSpawnpoints().size(), lllllIlll[0]));
                    "".length();
                    this.plugin.getCagesManager().getDefaultCage().paste(location.clone());
                    "".length();
                    player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[25]]).append(((Arena)object).getSpawnpoints().size()))));
                    this.edit.put(player, System.currentTimeMillis() + 2000L);
                    "".length();
                    "".length();
                    if (-" ".length() == (0x82 ^ 0x86)) {
                        return;
                    }
                } else if (!SetupListener.llIIIIllllI(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0) || SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_AIR) ? 1 : 0)) {
                    this.removeSpawnMenu(player);
                }
                playerInteractEvent.setCancelled(lllllIlll[1]);
                "".length();
                if (null != null) {
                    return;
                }
            } else if (SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemsSetup[lllllIlll[1]]) ? 1 : 0) && SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0)) {
                Location location = playerInteractEvent.getClickedBlock().getLocation().clone().add(0.0, 1.0, 0.0);
                ((Arena)object).setSpectator(location);
                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[26]]));
                playerInteractEvent.setCancelled(lllllIlll[1]);
                "".length();
                if (-" ".length() >= (0x9C ^ 0x98)) {
                    return;
                }
            } else if (SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemsSetup[lllllIlll[2]]) ? 1 : 0) && SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) ? 1 : 0)) {
                Location location = playerInteractEvent.getClickedBlock().getLocation().clone().add(0.0, 1.0, 0.0);
                ((Arena)object).setWaitting(location);
                ((Arena)object).setLobby(lllllIlll[1]);
                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[27]]));
                playerInteractEvent.setCancelled(lllllIlll[1]);
                "".length();
                if (" ".length() > "   ".length()) {
                    return;
                }
            } else if (SetupListener.llIIIIlllIl(itemStack.equals((Object)this.itemsSetup[lllllIlll[3]]) ? 1 : 0) && (!SetupListener.llIIIIllllI(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_AIR) ? 1 : 0) || SetupListener.llIIIIlllIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0))) {
                this.gameOptionsMenu(player);
                playerInteractEvent.setCancelled(lllllIlll[1]);
            }
        }
    }

    public void setItemsWaitting(Player player) {
        this.plugin.getGameManager().getData(player).getInventoryData().save(player);
        player.getInventory().clear();
        player.getInventory().setHeldItemSlot(lllllIlll[0]);
        Arrays.stream((Object[])this.itemsWaitting.clone()).forEach(itemStack -> {
            ItemStack[] itemStackArray = new ItemStack[lllllIlll[1]];
            itemStackArray[SetupListener.lllllIlll[0]] = itemStack.clone();
            player.getInventory().addItem(itemStackArray);
            "".length();
        });
    }

    private static boolean llIIIlIIllI(int n, int n2) {
        return n == n2;
    }

    private static void llIIIIIIlIl() {
        lIlIlIlIl = new String[lllllIlll[184]];
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[0]] = SetupListener.lllllIllIl("Em2H244K2F+UMO0/0/B2ehOxKQfQaxLM7+kT6Zkdrm5CVZcephehtg==", "FCefl");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[1]] = SetupListener.llllllIIII("YgE7CDAnDFgIPCITWBA2ZBQdEHkwDx1EPy0VCxB5NAgLDS0tCBZIeScLEQcy", "DgxdY");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[2]] = SetupListener.llllllIIIl("WRpxoPJDMZELbLNLOTA72gfWp7lKwGoFeE6eb9DxhimJsudNyZUlOA==", "mBDkI");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[3]] = SetupListener.lllllIllIl("F3ZUtiLR/s9QRLAOADrJpQ==", "Trusm");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[4]] = SetupListener.llllllIIIl("nBwJuU9fHQoWfZxxp50EMnvwQkRFp6LOorepabhw6AgTuv0DlHbImFg4oAU+Y+U6", "lkPSv");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[5]] = SetupListener.lllllIllIl("TkuSBF8DdOFZsyvHH2CvNjHZuJpWq1Hm2B0RHP79FRgtgLrXbbtDnw==", "iqMvA");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[6]] = SetupListener.lllllIllIl("wHsnFjFLr2a9vklaq15mrsc1X9gjFFGt/7xsh/W397CISiDc3c+kPmc65OlYYKVr", "dBQMt");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[7]] = SetupListener.lllllIllIl("S5FwQIFVNlnm3TbxRA9d6T8zgrbS6YlRhpE5mKQj2O3ULLJ7b5Oo1RHVXMHWxYBT", "dyqIO");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[8]] = SetupListener.llllllIIIl("3GoBequOdiY=", "WQyhS");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[9]] = SetupListener.llllllIIII("cQA4PgZ3REI+BiMTHW0UNg8ZJA0wRh4sFTJETTkMdxUMOwZ3Dxk=", "WfmMc");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[10]] = SetupListener.llllllIIII("ahgpFypsChgSOSJZTkRmABwOB24PFQEQJWU=", "LyhsN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[11]] = SetupListener.llllllIIII("UiccKA4AYTMhARcqcDkHVCA0KUgVYSM9CQMvcD0HHS8k", "tAPMh");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[12]] = SetupListener.llllllIIII("UAIwJT4eEEIvNR8HCWwtGUQQKTQZEgdsKgYFFSJ5BgsLIi1Y", "vdbLY");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[13]] = SetupListener.llllllIIII("SiMYDwNMMTsPFBgjPwUFTGR8QjsJJD9KNAArKAFe", "lBKjw");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[14]] = SetupListener.llllllIIII("ZyoeMCw1bDE5IyInciElYT83IWoyPDc2PiA4PSdqLSMxND4oIzw=", "ALRUJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[15]] = SetupListener.llllllIIII("QCYRFARGKy0TEh9nZEZYKiIkBVAlKysSG08=", "fGBqp");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[16]] = SetupListener.llllllIIIl("meHfC9tekXZ0v0upw5QNe9Ld7HwAqMZ5mp1vlfMJRtFXA/UCjLnYow==", "JWuqR");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[17]] = SetupListener.llllllIIIl("Wopvi+XsWyI6WCsGNoTcUbKoVyFQmrNF+evJP6OUQ0U=", "vchTC");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[18]] = SetupListener.lllllIllIl("gsmTBubBfgla4Bn0MRq/E8NSOXG+qyBtCLnlMPI97AcJUbQtNZIuUA==", "LySMD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[19]] = SetupListener.llllllIIII("XgAHBg5YBzocGAxBPwEIGRU6AQVYCTIdSxoENgBLCwQ/CwgMBDdOCBcTIQsIDA0qQA==", "xaSnk");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[20]] = SetupListener.llllllIIIl("RTPnGDhThLZUbNjWXW19V+Tll9G+AxojpIrnsDkVVjKC7MaoLsLPV/VPCS9iKRh169oeN7P7EK4=", "fZQlE");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[21]] = SetupListener.llllllIIII("f0JqK8OfaFFqITsxFGwhBisCOGcDNhItMwY2H2wvDipRLiIKN1E/IgM8EjgiC3c=", "YqLGo");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[22]] = SetupListener.llllllIIII("R2dNL8OYU3RNJTwJMUswDQI7BSdIDTsIIhwIOwVjAAAnSyENBDpLMA0NMQg3DQV6", "aTkCh");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[23]] = SetupListener.lllllIllIl("f6hul6DCM1U=", "xgLdZ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[24]] = SetupListener.lllllIllIl("HYUs3qY24lizig+J6puT7g==", "SNwCq");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[25]] = SetupListener.llllllIIIl("eUy4Bmb3/V+shYDi2qzGQjfyYXPnjLQEtoyP7aIAvY3R3TgesaIJ3KKcfERCAgNR", "ILiGI");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[26]] = SetupListener.llllllIIII("QRY+KSRHBwUoLxNXBSdhBgcaJCAVFgQiJEcYDGE1DxJKMjECFB4gNQgFGWEpBgRKIyQCGUoyJAsSCTUkA1k=", "gwjAA");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[27]] = SetupListener.llllllIIIl("dI0A7vqWUnXBIBtWgLGi143SP0n2ocQJhQhud/ETegBPUk7gBryqXJUv8aJckn9id4n9TfZvrv4kxLGtbkeirg==", "ExGgU");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[28]] = SetupListener.llllllIIIl("CL2bDNOvCuX9UcQFut0rNw==", "vmvsu");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[29]] = SetupListener.lllllIllIl("LNj+bSfZxaWmSJC8ZYV3SK+l7AvUtt7+", "RqySb");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[30]] = SetupListener.llllllIIIl("ci04TM36rM8=", "tNPIW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[31]] = SetupListener.llllllIIII("VH0MGy4Bai8aKx5qOhZnBiI9UzQCKzsWZxAvLAQiFyR4FiYRIngQJhUvdg==", "rJXsG");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[32]] = SetupListener.llllllIIII("YHAtBCoyZwINJSUsQRUjZiMEAj4jJhIEbCk1QRMlIS8VQS8qLgIKbDIoQQgiJTUEAD8jaQ==", "FGaaL");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[33]] = SetupListener.lllllIllIl("jwlGiQPJ6QXWf+ASd6Tj4Q==", "EsJxH");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[34]] = SetupListener.llllllIIII("dnYqJDEkYQUtPjMqRjU4cCUDIiU1IBUkdz8zRjM+NykSYTQ8KAUqdyQuRig5MzMDICQ1bw==", "PAfAW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[35]] = SetupListener.lllllIllIl("TqrafTLmfx0MOw4con6vjOTSYXxLxNQjgx9H6sqsjG9djS9dU40OEaXaCYBtkgu7kK8uSIepZlY=", "PDmEQ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[36]] = SetupListener.llllllIIII("ZA8pLW4jBAEuLzYDBy1uNQsbYy8mDg0nbiEFGjErIR4EOmJi", "BjhCN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[37]] = SetupListener.lllllIllIl("+l1q6ujoWBzy9xDj3eyTeQ==", "XIVKn");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[38]] = SetupListener.llllllIIIl("/Kc4s4YEXdviBfBV1tyu6PkAl6nl5qi+hfYVFV4np5jXTd1fLzDVkw==", "gObRr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[39]] = SetupListener.llllllIIIl("7SwECYANwwy2GdZ5SGKVdg==", "kNUZp");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[40]] = SetupListener.lllllIllIl("3Zd7BDcixdO9LtiMW9xm+UKjQJjDc3Kpy1BjAtTVTzV24bOgp9H03u4AIgp+8FW/BFCVyXq3OHw=", "ESpsn");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[41]] = SetupListener.lllllIllIl("1B6A18QAPtLEvrODosWMOg==", "qeNfb");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[42]] = SetupListener.llllllIIII("WlM6OSBYED89MgwWKXggDRAuPSALFTg0PwFd", "xsMXS");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[43]] = SetupListener.lllllIllIl("Tn1vc+xlJcZq955fcei1ESKFgaCZFzYVBK5ozOlzicK4vIBp57cK9qykJwRjBTWF9D1wNIpJ0Cw0iPmYTiwNeA==", "aernJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[44]] = SetupListener.llllllIIIl("FHOVNJHhU/K1CA49blDYx4ABc+mlSmthgeYxHX8oehf1LZCOrYPy6w==", "zSyZk");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[45]] = SetupListener.llllllIIII("KC8XMSQZahUqIgo+ECov", "kJyEA");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[46]] = SetupListener.lllllIllIl("Noy+qSrNeDJrHDxTUwgjr3lFnwM7FtyZVlVgj6zaqM0=", "BmyQF");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[47]] = SetupListener.llllllIIIl("n/bXGO3+y3c6R6rV2KmdE/xDgqsWwz2Vc5OMJP1s5M94JLoWAPhVFeXCpzKXE1JI", "qQPOO");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[48]] = SetupListener.lllllIllIl("BJQ2uoSEm3dvalrjr67h7U7p6likbl+4zE005rStYFmLqb7E8di3rw==", "VYjgA");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[49]] = SetupListener.lllllIllIl("ZZpQtMKOqN9GSd3hLxqGUw==", "JssTt");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[50]] = SetupListener.llllllIIIl("18tNTs4KQ9CGWm/O79hSU5LMz52zi/wZ", "mwbPS");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[51]] = SetupListener.lllllIllIl("GHmygIPF/L8OjjpJQ7jiv15WD8EoBN2P6x1Gpke1pjUepOb2iigSv59fHngKeVvZ", "PpTgg");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[52]] = SetupListener.llllllIIIl("/KGxEt70cuMbA0nW6SaTUYhFYVupTETszn7y4GVA0j7Q0xNgTjKnECggErFPx+ew", "lcAEW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[53]] = SetupListener.llllllIIII("dgkeESA9Bj0HOz8BdFR0MQ==", "PoNtR");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[54]] = SetupListener.llllllIIIl("tE9qFsHDbwfnV1z5nDILYLmkWawsSbB0JWeXE0p5oPLMgfyq8rKyDA==", "lCEhF");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[55]] = SetupListener.llllllIIII("YXYyIAMkKlE4BWcgEjgDMSAFKUozKRRsGiIzHCUZNCgeIg==", "GAqLj");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[56]] = SetupListener.llllllIIII("LggbBGkmGQIIJgca", "iivaI");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[57]] = SetupListener.llllllIIIl("GBgD3C79MMlMJiYEuGlz+Q==", "fTRIe");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[58]] = SetupListener.llllllIIIl("w9bDhAA9rOXL6mwNCQ1tnD4hdKqske5YhqjPJEygPyQ=", "NQhWB");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[59]] = SetupListener.lllllIllIl("klh81UTDjLqPmlG0r2A+KUBKDZ4go+QwmyplcdowY+Y=", "bOLRW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[60]] = SetupListener.llllllIIII("SxA1Az4IBllMbAs=", "muclJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[61]] = SetupListener.llllllIIII("QlAxOSEHDFIhJ0QDFzQrEA4ENDwBRwY9LUQRHSEtFw==", "dgrUH");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[62]] = SetupListener.llllllIIII("RFAgAAABDEMYBkIGABgAFAYXCUkWDwZMHw0TBh8=", "bgcli");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[63]] = SetupListener.llllllIIII("IAM=", "ePtkq");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[64]] = SetupListener.lllllIllIl("GThmGuD991GxiQWNnuGNOQ2buj4YBNpO96iVaVZ2d3O5EmZG/yYMr67o1Lzzs8dp", "lpkib");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[65]] = SetupListener.llllllIIII("bzIkLS07NFArLSw1A2U8JnESIGgoJVApLSgiBGU8Pj5QNjgoJh5lOCY4HjE7aA==", "IQpEH");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[66]] = SetupListener.llllllIIII("Njo=", "siFXq");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[67]] = SetupListener.llllllIIII("Vy80EScUPxMAJQJsCREwFC0IVCgQbBYbJxAvE8KHKlEoHxhkFD8KEScFLR4bNlA=", "qLztD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[68]] = SetupListener.llllllIIII("dDkyPjtyNA40KnIuBHE9Ny5LJSY3egc+LTMuAj4gcjUNcTo6P0siPjc5HzA6PShK", "RZkQN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[69]] = SetupListener.llllllIIIl("TWjzulXkfAZJ3nATMsdNmg==", "ZvvBZ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[70]] = SetupListener.llllllIIII("RWI6Gx1HIDcfAEcxMwwLA2IhDw0EJyEJCBIuPgNA", "gBRzn");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[71]] = SetupListener.llllllIIIl("T8B40ds2Pjk=", "Xtetc");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[72]] = SetupListener.lllllIllIl("e18gCNOh5b1ArLWQWUBuuVM2KXRKwuLXObm3Q/Q1ug1/asBC5MkDPThIGyr0x+Lf", "FFhFr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[73]] = SetupListener.llllllIIII("cAoGCg4kDHIMDjMNIUIfOUkwB0s3HXIODjcaJkIfIQZyERs3HjxCGzkAPBYYdw==", "ViRbk");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[74]] = SetupListener.llllllIIII("ahQBHSxsISAVOykDP05iahc=", "LqLtB");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[75]] = SetupListener.lllllIllIl("P0WGu06qNfTIjoZuUTHlvviMa8ff5Q48PuhukB+wqV4=", "YHxvN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[76]] = SetupListener.llllllIIIl("t/DxwW3dt/Gic+4dO5L1jNo0C2cxmzJ1ed+j+9KX/tY=", "pbaxe");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[77]] = SetupListener.lllllIllIl("88BiNRqldfpE/iu5xxxNHg==", "FZivy");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[78]] = SetupListener.llllllIIIl("Y6FiOgQ58AxUi/c1syrdO6EleiNNrLEi90fggPIT6yo=", "ewUwj");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[79]] = SetupListener.llllllIIIl("fzG4lb089jJxMIhS8eMxYpe7MAIz1zFmQLIQOIgtZd4=", "OIfkv");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[80]] = SetupListener.lllllIllIl("ha1mTyLIVFPtjwrXB/bsRQ==", "FENgx");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[81]] = SetupListener.lllllIllIl("QYa+ZfuxplA54C7MvpaxcvPTtAvjxUg6/J2mDtblSQk=", "hhJMS");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[82]] = SetupListener.llllllIIIl("7yVuqQZvqYGUtM61B0qFrA==", "gNTSG");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[83]] = SetupListener.lllllIllIl("lXKEcnfrIcmBUUtxiNe7fiZdKKkEsfJivxtWTKbgIAU=", "IPemu");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[84]] = SetupListener.llllllIIII("VQ4HMgMeTwA+GBZVc3EE", "soSWb");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[85]] = SetupListener.lllllIllIl("dkGNvnIREOme+UNdgFPTBr6buFegOCKsU03xpRDARcU=", "uEikb");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[86]] = SetupListener.llllllIIIl("MiWzxePGtlgYdUmUcohUKd2QDDjQjoQP7Cr2v72xEpY=", "qazhM");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[87]] = SetupListener.lllllIllIl("ZYTg2JilmczjrhXuarK2oSPjge5KYw8p", "pLhBZ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[88]] = SetupListener.lllllIllIl("oOSkHttmQyRO2CL1eJBApOyUS8WsSRFlwk/nVfiVb3t78gnfNyTFKQ==", "xipdD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[89]] = SetupListener.lllllIllIl("TXA1rst5OZCLQyf80PDaxYAO1oTlLWo9bdVOnuzeQVGj6i+qlFQp6Q==", "VoIUX");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[90]] = SetupListener.lllllIllIl("a0L/r7SaYNkdUd3+fmwCqi5Dl9Z1Iwieysi48ydTVIu/vFl7QJodRQ==", "tNSqN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[91]] = SetupListener.llllllIIII("MwI8KzQbE3ocLgMCKQ==", "wgZJA");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[92]] = SetupListener.llllllIIII("bTckHRU4Jl1VVi0=", "KRgup");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[93]] = SetupListener.llllllIIII("bSYUPBclN2tqVC0=", "KCQJr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[94]] = SetupListener.llllllIIIl("t1ATO43tYGE=", "RSBwj");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[95]] = SetupListener.lllllIllIl("6shSGAoEW92fy7WXrufZ0g==", "YEKnM");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[96]] = SetupListener.lllllIllIl("wn3EsTzqkMwA0jwZpzzGrg==", "CWWKD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[97]] = SetupListener.llllllIIIl("GjgWRWbw3qtQciJRYtLtkQ==", "UWtFI");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[98]] = SetupListener.llllllIIII("DzcbKSA5Jh0g", "JOkEO");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[99]] = SetupListener.llllllIIIl("MGKcU6P0vQ6YP53kPPDqCA==", "LOhlH");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[100]] = SetupListener.llllllIIII("PiI0PyAc", "pMFRA");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[101]] = SetupListener.lllllIllIl("GVT+EAb/ah20RomzyQU29OsJqJfdMUkS", "EdsuN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[102]] = SetupListener.llllllIIII("HRg1IAE6CyI=", "UyGDb");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[103]] = SetupListener.llllllIIII("FCoVIA42", "ZEgMo");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[104]] = SetupListener.llllllIIII("DT8bFCkv", "CPiyH");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[105]] = SetupListener.lllllIllIl("PIyQlWgvZqg=", "NxqoG");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[106]] = SetupListener.lllllIllIl("u51/769BHG/XghoMI01mhA==", "PwmYz");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[107]] = SetupListener.lllllIllIl("E4lZXd6lvLSpqWtXtglKbA==", "kRdIM");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[108]] = SetupListener.lllllIllIl("UDsKlmDpsnE=", "SUEhr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[109]] = SetupListener.llllllIIII("MCUp", "tDPiN");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[110]] = SetupListener.llllllIIIl("RGdWeUq4gX0=", "zbLvK");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[111]] = SetupListener.lllllIllIl("7ewEzQ/Ybm0=", "yQlOn");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[112]] = SetupListener.llllllIIII("ADgtAygn", "SMCpM");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[113]] = SetupListener.lllllIllIl("u3YcJqmjDkHLmYuM8vpIdg==", "xYMgW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[114]] = SetupListener.lllllIllIl("boMHB13Qmd3Ul1P9y4NwuQ==", "jGHGW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[115]] = SetupListener.llllllIIII("Hh4KFj0O", "MLUZr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[116]] = SetupListener.llllllIIIl("XtRFDxKiIuw=", "hydtr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[117]] = SetupListener.lllllIllIl("ozdpJhMoLf5h1bcl8qy6uHbkXPDSiGZVn006SHul9rgJW9yAcPdr1A==", "olqcR");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[118]] = SetupListener.llllllIIII("NC4nIVU8Pz4tGh08", "sOJDu");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[119]] = SetupListener.llllllIIII("UBYiMCQTUyg+LRNJRXcv", "vseQI");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[120]] = SetupListener.llllllIIIl("DaK7Ci4HLwbH+MCGiAyja3TyHPFAVFgJMJXlQ4qhxUo=", "XNGTe");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[121]] = SetupListener.lllllIllIl("mm2z98SFgA/OEkM+ALD6cyhB2ZN4H282", "IfPjJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[122]] = SetupListener.llllllIIIl("ed6S16tUh+lgyLvzwsgmJPXSS5897Jeh6N+RpVdwiPTuD7RzDmQXgQ==", "hKzLu");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[123]] = SetupListener.lllllIllIl("KkzpSZe89tycZp2dRs/WF0eF/nlgd6wzr383/t7EBo0cno/jegn7jA==", "gZVzx");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[124]] = SetupListener.llllllIIIl("aHC6gol4BXf2x/sTMTi65qMoFrK65YvELG5MKEwWGCYhEYHKP+xZGg==", "BafRr");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[125]] = SetupListener.llllllIIII("SCskLylOHgUnPgs8GnxnSCg=", "nNiFG");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[126]] = SetupListener.llllllIIII("RHE9IT4WZhIoMQEtUTA3QiIUJyoHJwIh", "bFqDX");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[127]] = SetupListener.llllllIIIl("3jfnCYEV2rx2x3myoeSD39c7V1VvPLfH7DZX6UlV8I4=", "SAxlm");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[128]] = SetupListener.lllllIllIl("CKgV29XVJocDAEiEE4/Kgw==", "yBnTJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[129]] = SetupListener.llllllIIII("VXsXCyMQJ3QTJVMjJAIkUzg8AmoeKToS", "sLTgJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[130]] = SetupListener.llllllIIII("RCIDCg0RfWhFHw==", "bGHcy");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[131]] = SetupListener.llllllIIII("fmMiDzE7P0EXN3gwBAI7LD0XAiw9dBULPXg/CBcr", "XTacX");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[132]] = SetupListener.lllllIllIl("/gS9OZ93HeylYZ5PBUYyZSfVykL7sqfR2y759xtlyS4=", "ChcYX");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[133]] = SetupListener.lllllIllIl("+Jr1VZ478gjOkdXmLQuQVQ==", "uRjgm");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[134]] = SetupListener.llllllIIII("dnEvADEzLUwYN3AiCQ07JC8aDSw1ZhgEPXAwAxg9Iw==", "PFllX");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[135]] = SetupListener.llllllIIIl("v1YaU0EIL7AiPBymu8fMbyrD+EnnVS0QSv1Z/6YISX8=", "fDsKo");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[136]] = SetupListener.llllllIIII("TDEkLw0HcCMjFg9qUGwK", "jPpJl");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[137]] = SetupListener.llllllIIII("X3k7ARUNbhQIGholVxAcWSoSBwEcLwQB", "yNwds");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[138]] = SetupListener.llllllIIII("QXkeHQ8POmwXBA4tJ1QcCG4lGgsVKy0HDQ==", "gNLth");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[139]] = SetupListener.llllllIIIl("QwMXH79EdmA=", "BpnHf");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[140]] = SetupListener.llllllIIIl("QHwLD2h+ICqfbrFHlOx/z7YDMU2Mkn/g5LMQ1IxCdBaCOaQAGkxylQ==", "sjCLO");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[141]] = SetupListener.llllllIIII("CzIgERt4ECQLGi4n", "XBAfu");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[142]] = SetupListener.llllllIIII("aj0BBiU7NnJV", "LXRvD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[143]] = SetupListener.llllllIIII("YWkwOwQhJUN4TQs0BSdNJD0KMAZnJQxzCCs4DjoDJiUGcx43MBQ9TTc+Cj0Z", "GQcSm");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[144]] = SetupListener.llllllIIII("fmotJxcscgIuGDs5QTYeeCYELhQoPRM2USsiADUfeCIOKx8s", "XRaBq");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[145]] = SetupListener.llllllIIIl("6bvX2JJ0Xt8=", "PQDaC");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[146]] = SetupListener.lllllIllIl("28/b1Tkf9higNPd6zXC3tw==", "sdICd");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[147]] = SetupListener.lllllIllIl("t4pOumouwMT3qJHS2E0BQA==", "KkplD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[148]] = SetupListener.lllllIllIl("+YOH+Ljdx3f65V3TfX4rdQ==", "guXTU");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[149]] = SetupListener.llllllIIII("SQkDLAgDGCNzSUkK", "olKIi");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[150]] = SetupListener.llllllIIII("QywaNDoPLCkyPAksOXx1Qy8=", "eIJFU");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[151]] = SetupListener.llllllIIIl("jls5lEN1UdGGf0v2BefaUQ==", "NdXEJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[152]] = SetupListener.llllllIIII("Uwh0Oh0JFy4tHQkXLi0=", "ukRQa");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[153]] = SetupListener.llllllIIII("SyZMIBgRORY3GBE5Fjc=", "mEjKd");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[154]] = SetupListener.lllllIllIl("GL2zauB8cJU8+3duk3b27A==", "sNazk");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[155]] = SetupListener.llllllIIII("GSkvCSN6Gy0YJSo=", "ZHHlP");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[156]] = SetupListener.llllllIIII("fh8fKQ07HGwbCSwOKTwCYllqOA==", "XyLYl");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[157]] = SetupListener.llllllIIII("ZiE1JCctMA==", "FCYKD");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[158]] = SetupListener.lllllIllIl("UGta+z3ufdCsr0Piq1KP5IP9+NFSSHMm4/VRrafMUkJX3ZCgpZcxjWq0zfGSudfu", "qLWPJ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[159]] = SetupListener.llllllIIIl("5z7BnBtKnUP6bPtwCGXijZ5DoAU4YEHpuuMOftGc83kAFDIhJow1VduxNEvK/k/rzwy9+k4vhqo=", "ZVBiQ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[160]] = SetupListener.llllllIIII("QBMJNgoHBi9kTQ==", "frJDo");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[161]] = SetupListener.llllllIIII("Vk8SOwoR", "toqZm");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[162]] = SetupListener.llllllIIIl("3UwOIbBx0UG35Z8X13mgH8ZomPyhmFthFq8oeK/qUCzegN4eEYq2BQ==", "wleiT");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[163]] = SetupListener.llllllIIIl("8VXWeCV/CRJmopuaALO3DSnpxfd1DlsWkhDm1X+DeNuUCgnO2r3Eww==", "FsVFc");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[164]] = SetupListener.llllllIIII("XjQ8FDYKNx0Zalh0Dw==", "xRnqP");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[165]] = SetupListener.llllllIIIl("3531KyQy20rd45MuZ7NceGQAl35+BCfNcp25HyTOZmvIqnOVEzCc3zGe5Rkk7N+ncWSUDHflXOw=", "wxvSx");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[166]] = SetupListener.llllllIIIl("P8lslj7ysU0fHqFgbuEupw==", "IQJcH");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[167]] = SetupListener.lllllIllIl("J9xiTW9efpCUP8IB2gZWWjsc0DwwRbeh", "kxTwP");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[168]] = SetupListener.llllllIIIl("eNSZFyDFDBoUmkc3T5RbWqK5SiuMFf3o21/u2BgxlmoaJLE77/U0gWj/H2i1zqTG", "jNygM");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[169]] = SetupListener.llllllIIII("YHQVKyEuN2chKi8gLGIyKWMuLCU0JiYxI2Y3LydmNjEuISNqYzQqLyA3Z2lmd3M=", "FCGBF");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[170]] = SetupListener.llllllIIII("RyIeDCMMLT0aOA4qdEl3AA==", "aDNiQ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[171]] = SetupListener.llllllIIIl("PB4m6rRdZpSIJO1XBaZEWP0sC97OHQicVVUlyyLo6zGwCrIpYPzq+Q==", "xKpny");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[172]] = SetupListener.lllllIllIl("Zk9hv64GdYm+lvodhIfD0/NdX1w8PpAAk3bHBlkziNO/h3ytS9snwQ==", "xCLAO");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[173]] = SetupListener.lllllIllIl("5ICo2gZ4xcp/Di0i3acN9g==", "TXomI");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[174]] = SetupListener.lllllIllIl("jpW02jyrj7oHtsqia2C/+g==", "RKJKC");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[175]] = SetupListener.llllllIIII("QyAqDRAMMRMNDRY=", "eEzbc");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[176]] = SetupListener.lllllIllIl("bl7JHW3gSxxLZhsSfRtWwBkvQ+08Ntl2MhKVeX/q4FBsUh2qNVQRT/oqvAA5KHIv", "iokzw");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[177]] = SetupListener.lllllIllIl("gjATjpIsF1E0vF/L+xeuqcvOrXQr3O5xcA1gn7RJQ+V7TJWyfDpRgg==", "VAuWg");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[178]] = SetupListener.lllllIllIl("M2Ec7T9m//k=", "wShiW");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[179]] = SetupListener.lllllIllIl("hJOluiQiXkh9MtdQTBwQ96qDvOjqtR67+vb0GeGJIzuhOM+6ER6yU1ExChhjVVoJ", "ltLms");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[180]] = SetupListener.llllllIIIl("9Q0VAvqlDuwMyzKSPxMhzGf9gG9fqqRYwreKBlbwPHs=", "POgsQ");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[181]] = SetupListener.lllllIllIl("vwSv+hKYyXV8R2slGbXSfg==", "DpHVR");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[182]] = SetupListener.llllllIIIl("J4GROb20WmW9f1eqmbVQKf/wRQWxs/cfSuex0vPL8ZsDXMVhl4R9icYEia1pBjzN", "phSyB");
        SetupListener.lIlIlIlIl[SetupListener.lllllIlll[183]] = SetupListener.llllllIIIl("Ga4BMc6etVjyfGDQu8oh4ogNfG+AaEmCIyxTkf1BC81uZXbWYuZpgA==", "TdzJF");
    }

    public SetupListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        instance = this;
        this.edit = new HashMap();
        ItemBuilder itemBuilder = new ItemBuilder(XMaterial.STICK);
        itemBuilder.setName(lIlIlIlIl[lllllIlll[0]]).addLoreLine(lIlIlIlIl[lllllIlll[1]]).addLoreLine(lIlIlIlIl[lllllIlll[2]]).applyAttributes();
        "".length();
        this.itemStickCage = itemBuilder.build();
        ItemBuilder itemBuilder2 = new ItemBuilder(XMaterial.NETHER_STAR);
        itemBuilder2.setName(lIlIlIlIl[lllllIlll[3]]).addLoreLine(lIlIlIlIl[lllllIlll[4]]).applyAttributes();
        "".length();
        ItemStack[] itemStackArray = new ItemStack[lllllIlll[1]];
        itemStackArray[SetupListener.lllllIlll[0]] = itemBuilder2.build();
        this.itemsCages = itemStackArray;
        ItemBuilder itemBuilder3 = new ItemBuilder(XMaterial.STICK);
        itemBuilder3.setName(lIlIlIlIl[lllllIlll[5]]).addLoreLine(lIlIlIlIl[lllllIlll[6]]).addLoreLine(lIlIlIlIl[lllllIlll[7]]).addLoreLine(lIlIlIlIl[lllllIlll[8]]).addLoreLine(lIlIlIlIl[lllllIlll[9]]).applyAttributes();
        "".length();
        ItemStack[] itemStackArray2 = new ItemStack[lllllIlll[1]];
        itemStackArray2[SetupListener.lllllIlll[0]] = itemBuilder3.build();
        this.itemsWaitting = itemStackArray2;
        ItemBuilder itemBuilder4 = new ItemBuilder(XMaterial.STICK);
        itemBuilder4.setName(lIlIlIlIl[lllllIlll[10]]).addLoreLine(lIlIlIlIl[lllllIlll[11]]).addLoreLine(lIlIlIlIl[lllllIlll[12]]).applyAttributes();
        "".length();
        ItemBuilder itemBuilder5 = new ItemBuilder(XMaterial.BEACON);
        itemBuilder5.setName(lIlIlIlIl[lllllIlll[13]]).addLoreLine(lIlIlIlIl[lllllIlll[14]]).applyAttributes();
        "".length();
        ItemBuilder itemBuilder6 = new ItemBuilder(XMaterial.FEATHER);
        itemBuilder6.setName(lIlIlIlIl[lllllIlll[15]]).addLoreLine(lIlIlIlIl[lllllIlll[16]]).applyAttributes();
        "".length();
        ItemBuilder itemBuilder7 = new ItemBuilder(XMaterial.DIAMOND);
        itemBuilder7.setName(lIlIlIlIl[lllllIlll[17]]).addLoreLine(lIlIlIlIl[lllllIlll[18]]).applyAttributes();
        "".length();
        ItemStack[] itemStackArray3 = new ItemStack[lllllIlll[4]];
        itemStackArray3[SetupListener.lllllIlll[0]] = itemBuilder4.build();
        itemStackArray3[SetupListener.lllllIlll[1]] = itemBuilder5.build();
        itemStackArray3[SetupListener.lllllIlll[2]] = itemBuilder6.build();
        itemStackArray3[SetupListener.lllllIlll[3]] = itemBuilder7.build();
        this.itemsSetup = itemStackArray3;
    }

    private static String lllllIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllllIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllllIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llllllIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllllIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIIlIIIlI(int n) {
        return n < 0;
    }

    private void openCagesMenu(Player player) {
        ChatColor chatColor;
        ItemBuilder itemBuilder;
        String string;
        Inventory inventory = Bukkit.createInventory(null, (int)lllllIlll[45], (String)lIlIlIlIl[lllllIlll[155]]);
        HCageEdit hCageEdit = this.plugin.getGameManager().getCages().get(player);
        inventory.setItem(lllllIlll[11], new ItemBuilder(XMaterial.STONE_SLAB).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[156]]).append(hCageEdit.getSpaceBetween()).append(lIlIlIlIl[lllllIlll[157]]))).addLoreLine(lIlIlIlIl[lllllIlll[158]]).addLoreLine(lIlIlIlIl[lllllIlll[159]]).build());
        inventory.setItem(lllllIlll[13], new ItemBuilder(XMaterial.DIAMOND).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[160]]).append(hCageEdit.getName()).append(lIlIlIlIl[lllllIlll[161]]))).addLoreLine(lIlIlIlIl[lllllIlll[162]]).addLoreLine(lIlIlIlIl[lllllIlll[163]]).build());
        if (SetupListener.llIIIIlllIl(hCageEdit.getCage().isAnimated() ? 1 : 0)) {
            inventory.setItem(lllllIlll[15], new ItemBuilder(XMaterial.RED_TULIP).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[164]]).append(hCageEdit.getRefresh()))).addLoreLine(lIlIlIlIl[lllllIlll[165]]).build());
        }
        ItemBuilder itemBuilder2 = new ItemBuilder(XMaterial.GOLD_INGOT).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[166]]).append(hCageEdit.getPrice())));
        if (SetupListener.llIIIlIIlll(hCageEdit.getPrice(), lllllIlll[1])) {
            itemBuilder2.addLoreLine(lIlIlIlIl[lllllIlll[167]]);
            "".length();
        }
        inventory.setItem(lllllIlll[28], itemBuilder2.addLoreLine(lIlIlIlIl[lllllIlll[168]]).addLoreLine(lIlIlIlIl[lllllIlll[169]]).build());
        int n = lllllIlll[30];
        ItemBuilder itemBuilder3 = new ItemBuilder(XMaterial.CRAFTING_TABLE).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[170]]).append(hCageEdit.isPermission())));
        if (SetupListener.llIIIIlllIl(hCageEdit.isPermission() ? 1 : 0)) {
            string = lIlIlIlIl[lllllIlll[171]];
            "".length();
            if (((54 + 130 - 47 + 13 ^ 43 + 153 - 182 + 170) & (116 + 139 - 211 + 117 ^ 57 + 45 - -5 + 36 ^ -" ".length())) != 0) {
                return;
            }
        } else {
            string = lIlIlIlIl[lllllIlll[172]];
        }
        inventory.setItem(n, itemBuilder3.addLoreLine(string).build());
        ItemBuilder itemBuilder4 = new ItemBuilder(XMaterial.STICK).applyAttributes();
        if (SetupListener.llIIIlIlIII(hCageEdit.getCorners().getFirst()) && SetupListener.llIIIlIlIII(hCageEdit.getCorners().getSecond())) {
            itemBuilder4.setName(lIlIlIlIl[lllllIlll[173]]);
            "".length();
            "".length();
            if ("  ".length() == 0) {
                return;
            }
        } else if (SetupListener.llIIIIlllII(hCageEdit.getCorners().getFirst()) && SetupListener.llIIIIlllII(hCageEdit.getCorners().getSecond())) {
            itemBuilder4.setName(lIlIlIlIl[lllllIlll[174]]);
            "".length();
            "".length();
            if (((0xB9 ^ 0x97) & ~(0x6A ^ 0x44)) != 0) {
                return;
            }
        } else {
            itemBuilder4.setName(lIlIlIlIl[lllllIlll[175]]);
            "".length();
        }
        inventory.setItem(lllllIlll[32], itemBuilder4.addLoreLine(lIlIlIlIl[lllllIlll[176]]).addLoreLine(lIlIlIlIl[lllllIlll[177]]).addLoreLine(lIlIlIlIl[lllllIlll[178]]).addLoreLine(lIlIlIlIl[lllllIlll[179]]).build());
        if (SetupListener.llIIIIlllII(hCageEdit.getCorners().getCenter())) {
            itemBuilder = new ItemBuilder(XMaterial.GREEN_DYE);
            itemBuilder.addLoreLine(lIlIlIlIl[lllllIlll[180]]);
            "".length();
            "".length();
            if (" ".length() == "   ".length()) {
                return;
            }
        } else {
            itemBuilder = new ItemBuilder(XMaterial.RED_DYE);
        }
        int n2 = lllllIlll[34];
        ItemBuilder itemBuilder5 = itemBuilder.applyAttributes();
        StringBuilder stringBuilder = new StringBuilder();
        if (SetupListener.llIIIIlllII(hCageEdit.getCorners().getCenter())) {
            chatColor = ChatColor.GREEN;
            "".length();
            if (-" ".length() > 0) {
                return;
            }
        } else {
            chatColor = ChatColor.RED;
        }
        inventory.setItem(n2, itemBuilder5.setName(String.valueOf(stringBuilder.append(chatColor).append(lIlIlIlIl[lllllIlll[181]]))).addLoreLine(lIlIlIlIl[lllllIlll[182]]).addLoreLine(lIlIlIlIl[lllllIlll[183]]).build());
        player.openInventory(inventory);
        "".length();
    }

    private static void llIIIIllIIl() {
        lllllIlll = new int[185];
        SetupListener.lllllIlll[0] = (0x1E ^ 0x2E ^ (0xF2 ^ 0x9B)) & (0x48 ^ 0x7A ^ (0xD5 ^ 0xBE) ^ -" ".length());
        SetupListener.lllllIlll[1] = " ".length();
        SetupListener.lllllIlll[2] = "  ".length();
        SetupListener.lllllIlll[3] = "   ".length();
        SetupListener.lllllIlll[4] = 0xF0 ^ 0x86 ^ (0x7E ^ 0xC);
        SetupListener.lllllIlll[5] = 0xC6 ^ 0xC3;
        SetupListener.lllllIlll[6] = 0xA8 ^ 0xAE;
        SetupListener.lllllIlll[7] = 0x75 ^ 0x72;
        SetupListener.lllllIlll[8] = 0 + 12 - -64 + 54 ^ 98 + 26 - 47 + 61;
        SetupListener.lllllIlll[9] = 0xF3 ^ 0xA3 ^ (9 ^ 0x50);
        SetupListener.lllllIlll[10] = 0x53 ^ 0x59;
        SetupListener.lllllIlll[11] = 42 + 5 - -68 + 33 ^ 9 + 55 - -36 + 59;
        SetupListener.lllllIlll[12] = 0x17 ^ 0x55 ^ (8 ^ 0x46);
        SetupListener.lllllIlll[13] = 0x41 ^ 0x79 ^ (0x39 ^ 0xC);
        SetupListener.lllllIlll[14] = 0x6F ^ 0x25 ^ (0x87 ^ 0xC3);
        SetupListener.lllllIlll[15] = 10 + 121 - 79 + 93 ^ 42 + 155 - 190 + 151;
        SetupListener.lllllIlll[16] = 0x30 ^ 0x20;
        SetupListener.lllllIlll[17] = 106 + 78 - 83 + 61 ^ 75 + 129 - 161 + 136;
        SetupListener.lllllIlll[18] = 0xF9 ^ 0xC2 ^ (0x39 ^ 0x10);
        SetupListener.lllllIlll[19] = 0x9F ^ 0xC2 ^ (0x16 ^ 0x58);
        SetupListener.lllllIlll[20] = 33 + 93 - 70 + 91 ^ 39 + 27 - -65 + 4;
        SetupListener.lllllIlll[21] = 0x62 ^ 0x77;
        SetupListener.lllllIlll[22] = 0x9E ^ 0x88;
        SetupListener.lllllIlll[23] = 0x90 ^ 0xAA ^ (0x46 ^ 0x6B);
        SetupListener.lllllIlll[24] = 0xC ^ 0x14;
        SetupListener.lllllIlll[25] = 0x60 ^ 0x46 ^ (0x18 ^ 0x27);
        SetupListener.lllllIlll[26] = 0x37 ^ 0xE ^ (0x60 ^ 0x43);
        SetupListener.lllllIlll[27] = 0x5F ^ 0x44;
        SetupListener.lllllIlll[28] = 0x14 ^ 0x68 ^ (0xDF ^ 0xBF);
        SetupListener.lllllIlll[29] = 0x56 ^ 0x4B;
        SetupListener.lllllIlll[30] = 0xA8 ^ 0xB6;
        SetupListener.lllllIlll[31] = 0xC8 ^ 0x9C ^ (0x3D ^ 0x76);
        SetupListener.lllllIlll[32] = 163 + 95 - 201 + 109 ^ 124 + 56 - 118 + 72;
        SetupListener.lllllIlll[33] = 0xA9 ^ 0x88;
        SetupListener.lllllIlll[34] = 0x65 ^ 0x47;
        SetupListener.lllllIlll[35] = 74 + 5 - -51 + 19 ^ 172 + 131 - 267 + 146;
        SetupListener.lllllIlll[36] = 0x5D ^ 0x79;
        SetupListener.lllllIlll[37] = 19 + 88 - 61 + 103 ^ 70 + 106 - 131 + 131;
        SetupListener.lllllIlll[38] = "  ".length() ^ (0x28 ^ 0xC);
        SetupListener.lllllIlll[39] = 0x6E ^ 0x49;
        SetupListener.lllllIlll[40] = 0x4A ^ 0x34 ^ (0xEC ^ 0xBA);
        SetupListener.lllllIlll[41] = 0x40 ^ 0x69;
        SetupListener.lllllIlll[42] = 0x52 ^ 0x78;
        SetupListener.lllllIlll[43] = 139 + 137 - 129 + 29 ^ 100 + 58 - 151 + 148;
        SetupListener.lllllIlll[44] = 0x59 ^ 0x1C ^ (0x74 ^ 0x1D);
        SetupListener.lllllIlll[45] = 0xF0 ^ 0xB6 ^ (0x48 ^ 0x23);
        SetupListener.lllllIlll[46] = 223 + 8 - 176 + 182 ^ 115 + 89 - 198 + 189;
        SetupListener.lllllIlll[47] = 77 + 20 - 16 + 93 ^ 95 + 1 - 87 + 120;
        SetupListener.lllllIlll[48] = 0xB0 ^ 0x80;
        SetupListener.lllllIlll[49] = 0x63 ^ 0x52;
        SetupListener.lllllIlll[50] = 0x6E ^ 0x5C;
        SetupListener.lllllIlll[51] = 0xB5 ^ 0x86;
        SetupListener.lllllIlll[52] = 18 + 123 - 85 + 191 ^ 147 + 68 - 131 + 111;
        SetupListener.lllllIlll[53] = 0x60 ^ 0x55;
        SetupListener.lllllIlll[54] = 0x56 ^ 0x60;
        SetupListener.lllllIlll[55] = 0x36 ^ 1;
        SetupListener.lllllIlll[56] = 0x75 ^ 0x4D;
        SetupListener.lllllIlll[57] = 0xE ^ 0x63 ^ (0x37 ^ 0x63);
        SetupListener.lllllIlll[58] = 0x2B ^ 0x11;
        SetupListener.lllllIlll[59] = 0x53 ^ 0x5D ^ (0x7A ^ 0x4F);
        SetupListener.lllllIlll[60] = 0xB9 ^ 0xAD ^ (9 ^ 0x21);
        SetupListener.lllllIlll[61] = 5 ^ 0x12 ^ (0x52 ^ 0x78);
        SetupListener.lllllIlll[62] = 73 + 2 - -52 + 22 ^ 155 + 40 - 129 + 105;
        SetupListener.lllllIlll[63] = 0x4D ^ 0x41 ^ (0x5B ^ 0x68);
        SetupListener.lllllIlll[64] = 85 + 180 - 149 + 79 ^ 69 + 49 - 100 + 113;
        SetupListener.lllllIlll[65] = 0xE0 ^ 0x89 ^ (0x55 ^ 0x7D);
        SetupListener.lllllIlll[66] = 91 + 66 - 33 + 86 ^ 59 + 36 - -28 + 21;
        SetupListener.lllllIlll[67] = 0x50 ^ 0x7F ^ (0xE3 ^ 0x8F);
        SetupListener.lllllIlll[68] = 0x15 ^ 0x51;
        SetupListener.lllllIlll[69] = 0x44 ^ 1;
        SetupListener.lllllIlll[70] = 0x11 ^ 0x2E ^ (0x49 ^ 0x30);
        SetupListener.lllllIlll[71] = 0xD0 ^ 0xC6 ^ (0xF7 ^ 0xA6);
        SetupListener.lllllIlll[72] = 0x25 ^ 0x6D;
        SetupListener.lllllIlll[73] = 0xF7 ^ 0xBE;
        SetupListener.lllllIlll[74] = 0x65 ^ 0x3B ^ (0x30 ^ 0x24);
        SetupListener.lllllIlll[75] = 0x6E ^ 0x25;
        SetupListener.lllllIlll[76] = 0xCE ^ 0x82;
        SetupListener.lllllIlll[77] = 0xCB ^ 0x86;
        SetupListener.lllllIlll[78] = 58 + 215 - 197 + 174 ^ 149 + 122 - 182 + 91;
        SetupListener.lllllIlll[79] = 43 + 54 - 42 + 149 ^ 93 + 74 - 45 + 9;
        SetupListener.lllllIlll[80] = 18 + 157 - 164 + 218 ^ 86 + 56 - 121 + 160;
        SetupListener.lllllIlll[81] = 0xE8 ^ 0xB9;
        SetupListener.lllllIlll[82] = 0x59 ^ 0xB;
        SetupListener.lllllIlll[83] = 0x20 ^ 0x4D ^ (0x28 ^ 0x16);
        SetupListener.lllllIlll[84] = 0x67 ^ 0x33;
        SetupListener.lllllIlll[85] = 106 + 54 - 72 + 113 ^ 135 + 144 - 276 + 153;
        SetupListener.lllllIlll[86] = 0xF1 ^ 0xA9 ^ (0x1C ^ 0x12);
        SetupListener.lllllIlll[87] = 0xE4 ^ 0xB3;
        SetupListener.lllllIlll[88] = 0x64 ^ 0x3C;
        SetupListener.lllllIlll[89] = 40 + 74 - 22 + 116 ^ 76 + 53 - -8 + 0;
        SetupListener.lllllIlll[90] = 94 + 50 - 124 + 193 ^ 109 + 133 - 216 + 117;
        SetupListener.lllllIlll[91] = 0x7F ^ 0x24;
        SetupListener.lllllIlll[92] = 0xA4 ^ 0xC3 ^ (0x8C ^ 0xB7);
        SetupListener.lllllIlll[93] = 0x80 ^ 0xBE ^ (0x1D ^ 0x7E);
        SetupListener.lllllIlll[94] = 0x6D ^ 0x33;
        SetupListener.lllllIlll[95] = 179 + 76 - 130 + 82 ^ 101 + 6 - 14 + 51;
        SetupListener.lllllIlll[96] = 0x4A ^ 0x27 ^ (0x9B ^ 0x96);
        SetupListener.lllllIlll[97] = 92 + 103 - 151 + 169 ^ 101 + 125 - 107 + 61;
        SetupListener.lllllIlll[98] = 0xFC ^ 0x9E;
        SetupListener.lllllIlll[99] = 7 ^ 0x64;
        SetupListener.lllllIlll[100] = 0x52 ^ 0x2F ^ (0xB8 ^ 0xA1);
        SetupListener.lllllIlll[101] = 7 ^ 0xB ^ (0x74 ^ 0x1D);
        SetupListener.lllllIlll[102] = 0x6B ^ 0xD;
        SetupListener.lllllIlll[103] = 0xC ^ 0x65 ^ (0x50 ^ 0x5E);
        SetupListener.lllllIlll[104] = 0x36 ^ 2 ^ (8 ^ 0x54);
        SetupListener.lllllIlll[105] = 0x7D ^ 0xA ^ (0x50 ^ 0x4E);
        SetupListener.lllllIlll[106] = 0x40 ^ 0x2A;
        SetupListener.lllllIlll[107] = 0x58 ^ 0x33;
        SetupListener.lllllIlll[108] = 0x35 ^ 0x59;
        SetupListener.lllllIlll[109] = 0xDB ^ 0xB6;
        SetupListener.lllllIlll[110] = 0x46 ^ 0x28;
        SetupListener.lllllIlll[111] = 0x38 ^ 0x57;
        SetupListener.lllllIlll[112] = 0x60 ^ 0x73 ^ (0x20 ^ 0x43);
        SetupListener.lllllIlll[113] = 0xD5 ^ 0xA4;
        SetupListener.lllllIlll[114] = 0x93 ^ 0xB4 ^ (0x34 ^ 0x61);
        SetupListener.lllllIlll[115] = 5 ^ 0x40 ^ (0xA ^ 0x3C);
        SetupListener.lllllIlll[116] = 4 + 23 - -101 + 76 ^ 17 + 144 - 57 + 80;
        SetupListener.lllllIlll[117] = 0x11 ^ 0x2F ^ (0x50 ^ 0x1B);
        SetupListener.lllllIlll[118] = 139 + 130 - 113 + 74 ^ 10 + 131 - 122 + 125;
        SetupListener.lllllIlll[119] = 0xFE ^ 0x89;
        SetupListener.lllllIlll[120] = 0xCF ^ 0x9C ^ (0xB6 ^ 0x9D);
        SetupListener.lllllIlll[121] = 0x57 ^ 0x4B ^ (0x2E ^ 0x4B);
        SetupListener.lllllIlll[122] = 126 + 187 - 162 + 39 ^ 135 + 90 - 111 + 82;
        SetupListener.lllllIlll[123] = 0xD2 ^ 0xA9;
        SetupListener.lllllIlll[124] = 237 + 88 - 190 + 114 ^ 26 + 124 - 49 + 32;
        SetupListener.lllllIlll[125] = 0x4C ^ 0x31;
        SetupListener.lllllIlll[126] = 0xF5 ^ 0x8B;
        SetupListener.lllllIlll[127] = 24 + 49 - 64 + 118;
        SetupListener.lllllIlll[128] = (0xD9 ^ 0xA3) + (4 ^ 8) - (0xB4 ^ 0x8B) + (0x22 ^ 0x1B);
        SetupListener.lllllIlll[129] = (0xEF ^ 0x8A) + (0x5E ^ 0x74) - (0xC9 ^ 0xA6) + (0xD1 ^ 0xB0);
        SetupListener.lllllIlll[130] = (0xC ^ 0x14) + (0x70 ^ 0xB) - (4 ^ 0x45) + (0x61 ^ 0x51);
        SetupListener.lllllIlll[131] = (0x33 ^ 5) + (0xDF ^ 0xA6) - (0xE6 ^ 0x9B) + (0x52 ^ 3);
        SetupListener.lllllIlll[132] = 53 + 23 - 67 + 123;
        SetupListener.lllllIlll[133] = 106 + 127 - 171 + 71;
        SetupListener.lllllIlll[134] = (0x8F ^ 0xC0) + (0xDB ^ 0xA3) - (0xFC ^ 0x93) + (0xC ^ 0x22);
        SetupListener.lllllIlll[135] = (0x4A ^ 0x44) + (14 + 73 - 25 + 66) - (0x4E ^ 0x32) + (0x1A ^ 0x6F);
        SetupListener.lllllIlll[136] = 35 + 13 - 37 + 125;
        SetupListener.lllllIlll[137] = 116 + 91 - 183 + 113;
        SetupListener.lllllIlll[138] = (0x20 ^ 0x2A) + (0xF6 ^ 0x98) - (0x48 ^ 0x18) + (0xD2 ^ 0xB0);
        SetupListener.lllllIlll[139] = (0x7F ^ 0x4B) + (0xFE ^ 0xC3) - (0xBE ^ 0xA3) + (3 ^ 0x34);
        SetupListener.lllllIlll[140] = 124 + 114 - 150 + 52;
        SetupListener.lllllIlll[141] = 105 + 39 - 122 + 119;
        SetupListener.lllllIlll[142] = (0x35 ^ 0x38) + (0xA0 ^ 0x8C) - (0x36 ^ 0x19) + (108 + 125 - 127 + 26);
        SetupListener.lllllIlll[143] = 135 + 116 - 118 + 7 + (0x5B ^ 0x7D) - (0xDC ^ 0x8B) + (0x95 ^ 0xA1);
        SetupListener.lllllIlll[144] = (0x57 ^ 0x3A) + (0x12 ^ 0x66) - (81 + 200 - 168 + 109) + (60 + 24 - 21 + 78);
        SetupListener.lllllIlll[145] = 134 + 0 - 92 + 103;
        SetupListener.lllllIlll[146] = (0x54 ^ 0x40) + (0x42 ^ 0x4A) - -(0x52 ^ 0x6F) + (0x29 ^ 0x10);
        SetupListener.lllllIlll[147] = (0xE2 ^ 0xB9) + (0xC7 ^ 0xAB) - (24 + 62 - 51 + 134) + (0x52 ^ 0x27);
        SetupListener.lllllIlll[148] = 44 + 87 - 38 + 55;
        SetupListener.lllllIlll[149] = 107 + 145 - 209 + 106;
        SetupListener.lllllIlll[150] = 48 + 104 - 61 + 59;
        SetupListener.lllllIlll[151] = 22 + 57 - 46 + 118;
        SetupListener.lllllIlll[152] = (0x7B ^ 0x41) + (0xF ^ 0xB) - -(0xDB ^ 0x81) + ((0x51 ^ 0x4B) & ~(0x88 ^ 0x92));
        SetupListener.lllllIlll[153] = 2 + 90 - 30 + 91;
        SetupListener.lllllIlll[154] = 101 + 16 - 87 + 124;
        SetupListener.lllllIlll[155] = 111 + 33 - 4 + 15;
        SetupListener.lllllIlll[156] = (0xE8 ^ 0xB3) + (0xED ^ 0xC4) - (0xCE ^ 0xAE) + (0x7B ^ 3);
        SetupListener.lllllIlll[157] = (0x7C ^ 0x4B) + (27 + 7 - -32 + 66) - (96 + 7 - 88 + 119) + (0xAD ^ 0xC5);
        SetupListener.lllllIlll[158] = (2 ^ 0x79) + (0x22 ^ 0x4E) - (156 + 58 - 41 + 19) + (0xC9 ^ 0xBE);
        SetupListener.lllllIlll[159] = 15 + 68 - 33 + 109;
        SetupListener.lllllIlll[160] = 30 + 96 - 12 + 46;
        SetupListener.lllllIlll[161] = 103 + 150 - 217 + 117 + (96 + 133 - 82 + 4) - (52 + 13 - -49 + 71) + (0xBA ^ 0x90);
        SetupListener.lllllIlll[162] = (0x16 ^ 0) + (0x4D ^ 0x1B) - (0x7B ^ 0x4C) + (0x1F ^ 0x72);
        SetupListener.lllllIlll[163] = (0x72 ^ 0x57) + (0x24 ^ 0xB) - (0x11 ^ 0x21) + (34 + 48 - -11 + 34);
        SetupListener.lllllIlll[164] = 13 + 6 - -112 + 23 + (0x81 ^ 0x90) - (0x3C ^ 0x31) + (0x13 ^ 0x15);
        SetupListener.lllllIlll[165] = (0xAF ^ 0x96) + (120 + 127 - 167 + 58) - (90 + 102 - 76 + 60) + (32 + 45 - -52 + 17);
        SetupListener.lllllIlll[166] = (0xA8 ^ 0xC3) + " ".length() - (0xE6 ^ 0xC7) + (0x30 ^ 0x6B);
        SetupListener.lllllIlll[167] = 108 + 94 - 89 + 22 + (0x79 ^ 0x13) - (0x61 ^ 0x32) + (0x95 ^ 0x9C);
        SetupListener.lllllIlll[168] = (0xFE ^ 0xA8) + (0xEB ^ 0x9A) - (118 + 102 - 151 + 87) + (0xF1 ^ 0x8C);
        SetupListener.lllllIlll[169] = (0x39 ^ 0x11) + (0xC8 ^ 0xB2) - (0x56 ^ 0x50) + (0x73 ^ 0x7E);
        SetupListener.lllllIlll[170] = 39 + 163 - 61 + 29;
        SetupListener.lllllIlll[171] = 43 + 31 - -49 + 48;
        SetupListener.lllllIlll[172] = (0x5C ^ 0x71) + (68 + 127 - 178 + 129) - (0x35 ^ 0x1B) + (0x86 ^ 0x9D);
        SetupListener.lllllIlll[173] = (0xEE ^ 0x8E) + (0x2A ^ 0x1A) - (0xDB ^ 0xA9) + (97 + 67 - 38 + 17);
        SetupListener.lllllIlll[174] = 8 + 164 - 67 + 69;
        SetupListener.lllllIlll[175] = 153 + 37 - 163 + 148;
        SetupListener.lllllIlll[176] = 107 + 107 - 207 + 169;
        SetupListener.lllllIlll[177] = (0x69 ^ 0x11) + (151 + 46 - 122 + 98) - (201 + 143 - 280 + 191) + (133 + 30 - 118 + 94);
        SetupListener.lllllIlll[178] = (0xE8 ^ 0x93) + (0x16 ^ 0x24) - (0xA2 ^ 0x92) + (0x7D ^ 0x48);
        SetupListener.lllllIlll[179] = (0x78 ^ 0x72) + (0xBB ^ 0x9B) - -(0x10 ^ 6) + (0xC2 ^ 0xB1);
        SetupListener.lllllIlll[180] = 121 + 31 - 18 + 46;
        SetupListener.lllllIlll[181] = 60 + 161 - 155 + 115;
        SetupListener.lllllIlll[182] = 71 + 99 - 149 + 161;
        SetupListener.lllllIlll[183] = 50 + 174 - 103 + 62;
        SetupListener.lllllIlll[184] = (0 ^ 0x20) + (0x64 ^ 0x42) - " ".length() + (8 ^ 0x7B);
    }

    private static boolean llIIIllIlIl(int n, int n2) {
        return n > n2;
    }

    private void gameOptionsMenu(Player player) {
        String string;
        String string2;
        String string3;
        Inventory inventory = Bukkit.createInventory(null, (int)lllllIlll[45], (String)lIlIlIlIl[lllllIlll[118]]);
        Arena arena = this.plugin.getGameManager().getSetup().get(player);
        inventory.setItem(lllllIlll[10], new ItemBuilder(XMaterial.DIAMOND).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[119]]).append(arena.getArenaType().toString()))).addLoreLine(lIlIlIlIl[lllllIlll[120]]).build());
        int n = lllllIlll[12];
        ItemBuilder itemBuilder = new ItemBuilder(XMaterial.FEATHER).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[121]]).append(arena.isLobby())));
        if (SetupListener.llIIIlIlIII(arena.getWaitting())) {
            string3 = lIlIlIlIl[lllllIlll[122]];
            "".length();
            if (null != null) {
                return;
            }
        } else if (SetupListener.llIIIIlllIl(arena.isLobby() ? 1 : 0)) {
            string3 = lIlIlIlIl[lllllIlll[123]];
            "".length();
            if (-"   ".length() > 0) {
                return;
            }
        } else {
            string3 = lIlIlIlIl[lllllIlll[124]];
        }
        inventory.setItem(n, itemBuilder.addLoreLine(string3).build());
        inventory.setItem(lllllIlll[14], new ItemBuilder(XMaterial.GOLD_INGOT).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[125]]).append(arena.getMinPlayers()))).addLoreLine(lIlIlIlIl[lllllIlll[126]]).addLoreLine(lIlIlIlIl[lllllIlll[127]]).build());
        inventory.setItem(lllllIlll[16], new ItemBuilder(XMaterial.CHEST).applyAttributes().setName(lIlIlIlIl[lllllIlll[128]]).addLoreLine(lIlIlIlIl[lllllIlll[129]]).build());
        int n2 = lllllIlll[20];
        ItemBuilder itemBuilder2 = new ItemBuilder(XMaterial.BOW).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[130]]).append(arena.isKits())));
        if (SetupListener.llIIIIlllIl(arena.isKits() ? 1 : 0)) {
            string2 = lIlIlIlIl[lllllIlll[131]];
            "".length();
            if (-" ".length() >= "  ".length()) {
                return;
            }
        } else {
            string2 = lIlIlIlIl[lllllIlll[132]];
        }
        inventory.setItem(n2, itemBuilder2.addLoreLine(string2).build());
        int n3 = lllllIlll[22];
        ItemBuilder itemBuilder3 = new ItemBuilder(XMaterial.PAPER).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[133]]).append(arena.isVotes())));
        if (SetupListener.llIIIIlllIl(arena.isVotes() ? 1 : 0)) {
            string = lIlIlIlIl[lllllIlll[134]];
            "".length();
            if (null != null) {
                return;
            }
        } else {
            string = lIlIlIlIl[lllllIlll[135]];
        }
        inventory.setItem(n3, itemBuilder3.addLoreLine(string).build());
        if (SetupListener.llIIIIlllIl(arena.getArenaType().equals((Object)ArenaType.TEAM) ? 1 : 0)) {
            inventory.setItem(lllllIlll[24], new ItemBuilder(XMaterial.IRON_INGOT, arena.getTeamSize()).setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[136]]).append(arena.getTeamSize()))).addLoreLine(lIlIlIlIl[lllllIlll[137]]).addLoreLine(lIlIlIlIl[lllllIlll[138]]).applyAttributes().build());
        }
        inventory.setItem(lllllIlll[40], new ItemBuilder(XMaterial.NETHER_STAR).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[139]]).append(arena.getName()))).addLoreLine(lIlIlIlIl[lllllIlll[140]]).build());
        player.openInventory(inventory);
        "".length();
    }

    private static boolean llIIIlIIlll(int n, int n2) {
        return n < n2;
    }

    @EventHandler
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Object object;
        int n;
        Object object2;
        block222: {
            Object object3;
            Player player;
            block211: {
                block221: {
                    block212: {
                        block214: {
                            block216: {
                                block219: {
                                    block218: {
                                        block217: {
                                            block215: {
                                                block213: {
                                                    if (!SetupListener.llIIIIlllII(inventoryClickEvent.getCurrentItem()) || !SetupListener.llIIIIlllIl(this.plugin.getGameManager().getCages().containsKey((Player)inventoryClickEvent.getWhoClicked()) ? 1 : 0)) break block211;
                                                    player = (Player)inventoryClickEvent.getWhoClicked();
                                                    object2 = this.plugin.getGameManager().getCages().get(player);
                                                    object3 = inventoryClickEvent.getInventory();
                                                    n = lllllIlll[0];
                                                    if (!SetupListener.llIIIIlllIl(inventoryClickEvent.getInventory().getTitle().equalsIgnoreCase(lIlIlIlIl[lllllIlll[28]]) ? 1 : 0)) break block212;
                                                    if (!SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[11])) break block213;
                                                    if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().isLeftClick() ? 1 : 0)) {
                                                        ((HCageEdit)object2).setSpaceBetween(((HCageEdit)object2).getSpaceBetween() - lllllIlll[1]);
                                                        if (SetupListener.llIIIlIIlll(((HCageEdit)object2).getSpaceBetween(), lllllIlll[5])) {
                                                            ((HCageEdit)object2).setSpaceBetween(lllllIlll[5]);
                                                            player.playSound(player.getLocation(), XSound.ENTITY_VILLAGER_NO.parseSound(), 1.0f, 1.0f);
                                                            "".length();
                                                            if (-"   ".length() > 0) {
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        ((HCageEdit)object2).setSpaceBetween(((HCageEdit)object2).getSpaceBetween() + lllllIlll[1]);
                                                    }
                                                    object3.setItem(lllllIlll[11], new ItemBuilder(XMaterial.STONE_SLAB).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[29]]).append(((HCageEdit)object2).getSpaceBetween()).append(lIlIlIlIl[lllllIlll[30]]))).addLoreLine(lIlIlIlIl[lllllIlll[31]]).addLoreLine(lIlIlIlIl[lllllIlll[32]]).build());
                                                    "".length();
                                                    if ((0x1D ^ 0x2C ^ (0xB1 ^ 0x84)) != (0xF6 ^ 0x86 ^ (0x30 ^ 0x44))) {
                                                        return;
                                                    }
                                                    break block214;
                                                }
                                                if (!SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[15]) || !SetupListener.llIIIIlllIl(((HCageEdit)object2).getCage().isAnimated() ? 1 : 0)) break block215;
                                                if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().isLeftClick() ? 1 : 0)) {
                                                    ((HCageEdit)object2).setRefresh(((HCageEdit)object2).getRefresh() - lllllIlll[1]);
                                                    if (SetupListener.llIIIlIIlll(((HCageEdit)object2).getRefresh(), lllllIlll[10])) {
                                                        ((HCageEdit)object2).setRefresh(lllllIlll[10]);
                                                        player.playSound(player.getLocation(), XSound.BLOCK_GLASS_BREAK.parseSound(), 1.0f, 1.0f);
                                                        "".length();
                                                        if (-"  ".length() > 0) {
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    ((HCageEdit)object2).setRefresh(((HCageEdit)object2).getRefresh() + lllllIlll[1]);
                                                }
                                                object3.setItem(lllllIlll[15], new ItemBuilder(XMaterial.RED_TULIP).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[33]]).append(((HCageEdit)object2).getRefresh()))).addLoreLine(lIlIlIlIl[lllllIlll[34]]).build());
                                                "".length();
                                                if ("  ".length() <= 0) {
                                                    return;
                                                }
                                                break block214;
                                            }
                                            if (!SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[13])) break block216;
                                            if (!SetupListener.llIIIIllllI(inventoryClickEvent.isShiftClick() ? 1 : 0)) break block217;
                                            player.playSound(player.getLocation(), XSound.ENTITY_VILLAGER_NO.parseSound(), 1.0f, 1.0f);
                                            "".length();
                                            if (null != null) {
                                                return;
                                            }
                                            break block214;
                                        }
                                        if (SetupListener.llIIIIlllII(((HCageEdit)object2).getCorners().getFirst()) && SetupListener.llIIIIlllII(((HCageEdit)object2).getCorners().getSecond()) && !SetupListener.llIIIlIlIII(((HCageEdit)object2).getCorners().getCenter())) break block218;
                                        player.sendMessage(this.c(lIlIlIlIl[lllllIlll[35]]));
                                        player.playSound(player.getLocation(), XSound.ENTITY_VILLAGER_NO.parseSound(), 1.0f, 1.0f);
                                        "".length();
                                        if (((0xA3 ^ 0xB1) & ~(0x66 ^ 0x74)) != 0) {
                                            return;
                                        }
                                        break block214;
                                    }
                                    if (!SetupListener.llIIIIlllIl(inventoryClickEvent.isLeftClick() ? 1 : 0)) break block219;
                                    try {
                                        ((HCageEdit)object2).getCage().createThrow(((HCageEdit)object2).getCorners());
                                        "".length();
                                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[36]]).append(((HCageEdit)object2).getCage().getAnimations()).append(lIlIlIlIl[lllllIlll[37]]))));
                                        "".length();
                                    }
                                    catch (Exception exception) {
                                        player.playSound(player.getLocation(), XSound.ENTITY_VILLAGER_NO.parseSound(), 1.0f, 1.0f);
                                        player.sendMessage(this.c(lIlIlIlIl[lllllIlll[38]]));
                                    }
                                    if ((0xBE ^ 0xBA) < -" ".length()) {
                                        return;
                                    }
                                    if (SetupListener.llIIIIlllIl(((HCageEdit)object2).getCage().isAnimated() ? 1 : 0)) {
                                        object3.setItem(lllllIlll[15], new ItemBuilder(XMaterial.RED_TULIP).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[39]]).append(((HCageEdit)object2).getRefresh()))).addLoreLine(lIlIlIlIl[lllllIlll[40]]).build());
                                        "".length();
                                        if (((0x8C ^ 0xC4) & ~(0xEF ^ 0xA7)) < -" ".length()) {
                                            return;
                                        }
                                    }
                                    break block214;
                                }
                                if (SetupListener.llIIIlIIlll(((HCageEdit)object2).getCage().getArrayData().size(), lllllIlll[1])) {
                                    ((HCageEdit)object2).getCage().create(((HCageEdit)object2).getCorners());
                                    "".length();
                                }
                                ((HCageEdit)object2).getCage().save(((HCageEdit)object2).getPrice(), ((HCageEdit)object2).isPermission(), ((HCageEdit)object2).getRefresh(), ((HCageEdit)object2).getSpaceBetween());
                                "".length();
                                this.plugin.getGameManager().getCages().remove(player);
                                "".length();
                                this.cleartItems(player);
                                player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[41]]).append(((HCageEdit)object2).getName()).append(lIlIlIlIl[lllllIlll[42]]))));
                                "".length();
                                if (-"   ".length() > 0) {
                                    return;
                                }
                                break block214;
                            }
                            if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[32])) {
                                if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().isShiftClick() ? 1 : 0)) {
                                    if (!SetupListener.llIIIIlllII(((HCageEdit)object2).getCorners().getFirst()) || SetupListener.llIIIlIlIII(((HCageEdit)object2).getCorners().getSecond())) {
                                        player.sendMessage(this.c(lIlIlIlIl[lllllIlll[43]]));
                                        "".length();
                                        if ("   ".length() == 0) {
                                            return;
                                        }
                                    } else {
                                        new BukkitRunnable((HCageEdit)object2, player){
                                            private static final /* synthetic */ int[] llIllllI;
                                            /* synthetic */ int amount;
                                            final /* synthetic */ Player val$player;
                                            final /* synthetic */ HCageEdit val$cage;
                                            private static final /* synthetic */ String[] llIllIlI;
                                            final /* synthetic */ Cuboid cuboid;

                                            private static boolean lIIlIIIlll(int n, int n2) {
                                                return n < n2;
                                            }

                                            private static String lIIIllllII(String string, String string2) {
                                                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                                                StringBuilder stringBuilder = new StringBuilder();
                                                char[] cArray = string2.toCharArray();
                                                int n = llIllllI[2];
                                                char[] cArray2 = string.toCharArray();
                                                int n2 = cArray2.length;
                                                int n3 = llIllllI[2];
                                                while (1.lIIlIIIlll(n3, n2)) {
                                                    char c = cArray2[n3];
                                                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                                                    "".length();
                                                    ++n;
                                                    ++n3;
                                                    "".length();
                                                    if (-"   ".length() <= 0) continue;
                                                    return null;
                                                }
                                                return String.valueOf(stringBuilder);
                                            }

                                            private static void lIIlIIIlIl() {
                                                llIllllI = new int[3];
                                                1.llIllllI[0] = 0x9B ^ 0x92 ^ (0xA3 ^ 0x96);
                                                1.llIllllI[1] = " ".length();
                                                1.llIllllI[2] = (0x38 ^ 0x6B ^ (0x30 ^ 0x38)) & (0xA ^ 0x61 ^ (0x7C ^ 0x4C) ^ -" ".length());
                                            }

                                            public void run() {
                                                if (1.lIIlIIIlll(this.amount, llIllllI[1])) {
                                                    this.cancel();
                                                }
                                                Iterator<Block> iterator = this.cuboid.getBlocks().iterator();
                                                while (1.lIIlIIlIII(iterator.hasNext() ? 1 : 0)) {
                                                    Block block = iterator.next();
                                                    Location location = new Location(this.val$player.getWorld(), (double)block.getX(), (double)block.getY(), (double)block.getZ());
                                                    SetupListener.this.plugin.getNmsInterface().displayParticle(location, llIllIlI[llIllllI[2]], 0.0f, 0.0f, 0.0f, 0.0f, llIllllI[1], 10.0);
                                                    "".length();
                                                    if ((0x5D ^ 0x59) > ((0x11 ^ 0x43) & ~(0x2B ^ 0x79))) continue;
                                                    return;
                                                }
                                                this.amount -= llIllllI[1];
                                            }

                                            private static boolean lIIlIIlIII(int n) {
                                                return n != 0;
                                            }

                                            static {
                                                1.lIIlIIIlIl();
                                                1.lIIIlllllI();
                                            }

                                            private static void lIIIlllllI() {
                                                llIllIlI = new String[llIllllI[1]];
                                                1.llIllIlI[1.llIllllI[2]] = 1.lIIIllllII("HywIPBwCJwk=", "MiLoH");
                                            }
                                            {
                                                this.val$cage = hCageEdit;
                                                this.val$player = player;
                                                this.cuboid = new Cuboid(this.val$cage.getCorners().getFirst().clone().add(1.0, 1.0, 0.0), this.val$cage.getCorners().getSecond().clone().add(0.0, 0.0, 1.0));
                                                this.amount = llIllllI[0];
                                            }
                                        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
                                        "".length();
                                        "".length();
                                        if (null != null) {
                                            return;
                                        }
                                    }
                                } else {
                                    player.getInventory().setItem(lllllIlll[1], this.itemStickCage.clone());
                                }
                                player.playSound(player.getLocation(), XSound.ENTITY_PLAYER_LEVELUP.parseSound(), 1.0f, 1.0f);
                                player.closeInventory();
                                "".length();
                                if (-" ".length() != -" ".length()) {
                                    return;
                                }
                            } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[34])) {
                                if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().isShiftClick() ? 1 : 0) && SetupListener.llIIIIlllII(((HCageEdit)object2).getCorners().getCenter())) {
                                    player.teleport(((HCageEdit)object2).getCorners().getCenter().clone());
                                    "".length();
                                    player.playSound(player.getLocation(), XSound.ENTITY_ENDERMAN_TELEPORT.parseSound(), 1.0f, 1.0f);
                                    "".length();
                                    if ("   ".length() < 0) {
                                        return;
                                    }
                                } else {
                                    ChatColor chatColor;
                                    ((HCageEdit)object2).getCorners().setCenter(player.getLocation().clone());
                                    player.sendMessage(this.c(lIlIlIlIl[lllllIlll[44]]));
                                    ItemBuilder itemBuilder = new ItemBuilder(XMaterial.GREEN_DYE).applyAttributes();
                                    StringBuilder stringBuilder = new StringBuilder();
                                    if (SetupListener.llIIIIlllII(((HCageEdit)object2).getCorners().getCenter())) {
                                        chatColor = ChatColor.GREEN;
                                        "".length();
                                        if ((9 ^ 0x28 ^ (0x31 ^ 0x15)) <= 0) {
                                            return;
                                        }
                                    } else {
                                        chatColor = ChatColor.RED;
                                    }
                                    object = itemBuilder.setName(String.valueOf(stringBuilder.append(chatColor).append(lIlIlIlIl[lllllIlll[45]])));
                                    object3.setItem(lllllIlll[34], ((ItemBuilder)object).addLoreLine(lIlIlIlIl[lllllIlll[46]]).addLoreLine(lIlIlIlIl[lllllIlll[47]]).addLoreLine(lIlIlIlIl[lllllIlll[48]]).build());
                                    "".length();
                                    if (null != null) {
                                        return;
                                    }
                                }
                            } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[28])) {
                                if (!SetupListener.llIIIIllllI(inventoryClickEvent.getClick().equals((Object)ClickType.LEFT) ? 1 : 0) || SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.SHIFT_LEFT) ? 1 : 0)) {
                                    int n2;
                                    int n3 = ((HCageEdit)object2).getPrice();
                                    if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().isShiftClick() ? 1 : 0)) {
                                        n2 = lllllIlll[10];
                                        "".length();
                                        if (" ".length() < 0) {
                                            return;
                                        }
                                    } else {
                                        n2 = lllllIlll[1];
                                    }
                                    ((HCageEdit)object2).setPrice(n3 - n2);
                                    if (SetupListener.llIIIlIIlll(((HCageEdit)object2).getPrice(), lllllIlll[1])) {
                                        ((HCageEdit)object2).setPrice(lllllIlll[0]);
                                        player.playSound(player.getLocation(), XSound.BLOCK_GLASS_BREAK.parseSound(), 1.0f, 1.0f);
                                        "".length();
                                        if ((0xC ^ 9) == 0) {
                                            return;
                                        }
                                    }
                                } else {
                                    int n4;
                                    int n5 = ((HCageEdit)object2).getPrice();
                                    if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().isShiftClick() ? 1 : 0)) {
                                        n4 = lllllIlll[10];
                                        "".length();
                                        if (((160 + 98 - 250 + 165 ^ 113 + 87 - 96 + 79) & (0x2C ^ 0x48 ^ (0x40 ^ 0x3E) ^ -" ".length())) < 0) {
                                            return;
                                        }
                                    } else {
                                        n4 = lllllIlll[1];
                                    }
                                    ((HCageEdit)object2).setPrice(n5 + n4);
                                }
                                object = new ItemBuilder(XMaterial.GOLD_INGOT).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[49]]).append(((HCageEdit)object2).getPrice())));
                                if (SetupListener.llIIIlIIlll(((HCageEdit)object2).getPrice(), lllllIlll[1])) {
                                    ((ItemBuilder)object).addLoreLine(lIlIlIlIl[lllllIlll[50]]);
                                    "".length();
                                }
                                object3.setItem(lllllIlll[28], ((ItemBuilder)object).addLoreLine(lIlIlIlIl[lllllIlll[51]]).addLoreLine(lIlIlIlIl[lllllIlll[52]]).build());
                                "".length();
                                if ((0xA0 ^ 0xA4) == 0) {
                                    return;
                                }
                            } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[30])) {
                                String string;
                                boolean bl;
                                if (SetupListener.llIIIIllllI(((HCageEdit)object2).isPermission() ? 1 : 0)) {
                                    bl = lllllIlll[1];
                                    "".length();
                                    if (-" ".length() > 0) {
                                        return;
                                    }
                                } else {
                                    bl = lllllIlll[0];
                                }
                                ((HCageEdit)object2).setPermission(bl);
                                int n6 = lllllIlll[30];
                                ItemBuilder itemBuilder = new ItemBuilder(XMaterial.CRAFTING_TABLE).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[53]]).append(((HCageEdit)object2).isPermission())));
                                if (SetupListener.llIIIIlllIl(((HCageEdit)object2).isPermission() ? 1 : 0)) {
                                    string = lIlIlIlIl[lllllIlll[54]];
                                    "".length();
                                    if (((0xE ^ 0x1B ^ (0xEA ^ 0xA6)) & (0xC0 ^ 0x96 ^ (0x69 ^ 0x66) ^ -" ".length())) > 0) {
                                        return;
                                    }
                                } else {
                                    string = lIlIlIlIl[lllllIlll[55]];
                                }
                                object3.setItem(n6, itemBuilder.addLoreLine(string).build());
                            }
                        }
                        n = lllllIlll[1];
                        "".length();
                        if ("   ".length() < "   ".length()) {
                            return;
                        }
                        break block221;
                    }
                    object = this.itemsCages;
                    int n7 = ((ItemStack[])object).length;
                    int n8 = lllllIlll[0];
                    while (SetupListener.llIIIlIIlll(n8, n7)) {
                        ItemStack itemStack = object[n8];
                        if (SetupListener.llIIIIlllIl(inventoryClickEvent.getCurrentItem().equals((Object)itemStack) ? 1 : 0)) {
                            n = lllllIlll[1];
                            "".length();
                            if ((0x38 ^ 6 ^ (0x34 ^ 0xE)) >= " ".length()) break;
                            return;
                        }
                        ++n8;
                        "".length();
                        if (" ".length() < "  ".length()) continue;
                        return;
                    }
                    if (SetupListener.llIIIIlllIl(inventoryClickEvent.getCurrentItem().equals((Object)this.itemStickCage) ? 1 : 0)) {
                        n = lllllIlll[1];
                    }
                }
                inventoryClickEvent.setCancelled(n != 0);
                "".length();
                if (" ".length() == 0) {
                    return;
                }
                break block222;
            }
            if (SetupListener.llIIIIlllII(inventoryClickEvent.getCurrentItem()) && SetupListener.llIIIIlllIl(this.plugin.getGameManager().getSetup().containsKey((Player)inventoryClickEvent.getWhoClicked()) ? 1 : 0)) {
                Enum enum_;
                player = (Player)inventoryClickEvent.getWhoClicked();
                object2 = this.plugin.getGameManager().getSetup().get(player);
                object3 = this.plugin.getGameManager().getData(player);
                n = lllllIlll[0];
                object = inventoryClickEvent.getInventory();
                if (SetupListener.llIIIIlllIl(inventoryClickEvent.getInventory().getTitle().equalsIgnoreCase(lIlIlIlIl[lllllIlll[56]]) ? 1 : 0)) {
                    if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[20])) {
                        String string;
                        boolean bl;
                        if (SetupListener.llIIIIllllI(((Arena)object2).isKits() ? 1 : 0)) {
                            bl = lllllIlll[1];
                            "".length();
                            if (-" ".length() >= ((0x39 ^ 0x25) & ~(0x63 ^ 0x7F))) {
                                return;
                            }
                        } else {
                            bl = lllllIlll[0];
                        }
                        ((Arena)object2).setKits(bl);
                        int n9 = lllllIlll[20];
                        ItemBuilder itemBuilder = new ItemBuilder(XMaterial.BOW).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[57]]).append(((Arena)object2).isKits())));
                        if (SetupListener.llIIIIlllIl(((Arena)object2).isKits() ? 1 : 0)) {
                            string = lIlIlIlIl[lllllIlll[58]];
                            "".length();
                            if ("  ".length() <= 0) {
                                return;
                            }
                        } else {
                            string = lIlIlIlIl[lllllIlll[59]];
                        }
                        object.setItem(n9, itemBuilder.addLoreLine(string).build());
                        "".length();
                        if (-"   ".length() > 0) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[22])) {
                        String string;
                        boolean bl;
                        if (SetupListener.llIIIIllllI(((Arena)object2).isVotes() ? 1 : 0)) {
                            bl = lllllIlll[1];
                            "".length();
                            if (null != null) {
                                return;
                            }
                        } else {
                            bl = lllllIlll[0];
                        }
                        ((Arena)object2).setVotes(bl);
                        int n10 = lllllIlll[22];
                        ItemBuilder itemBuilder = new ItemBuilder(XMaterial.PAPER).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[60]]).append(((Arena)object2).isVotes())));
                        if (SetupListener.llIIIIlllIl(((Arena)object2).isVotes() ? 1 : 0)) {
                            string = lIlIlIlIl[lllllIlll[61]];
                            "".length();
                            if ("  ".length() == 0) {
                                return;
                            }
                        } else {
                            string = lIlIlIlIl[lllllIlll[62]];
                        }
                        object.setItem(n10, itemBuilder.addLoreLine(string).build());
                        "".length();
                        if ((0x82 ^ 0xB0 ^ (0x29 ^ 0x1F)) != (0x20 ^ 0x51 ^ (0x12 ^ 0x67))) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[40]) && SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.SHIFT_LEFT) ? 1 : 0)) {
                        if (SetupListener.llIIIlIIlll(((Arena)object2).getSpawnpoints().size(), lllllIlll[2])) {
                            if (SetupListener.llIIIIlllIl(((HData)object3).getString(DataType.LANG).equalsIgnoreCase(lIlIlIlIl[lllllIlll[63]]) ? 1 : 0)) {
                                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[64]]));
                                "".length();
                                if ("  ".length() <= " ".length()) {
                                    return;
                                }
                            } else {
                                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[65]]));
                            }
                            player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                            player.closeInventory();
                            return;
                        }
                        if (SetupListener.llIIIlIlIII(((Arena)object2).getSpectator())) {
                            if (SetupListener.llIIIIlllIl(((HData)object3).getString(DataType.LANG).equalsIgnoreCase(lIlIlIlIl[lllllIlll[66]]) ? 1 : 0)) {
                                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[67]]));
                                "".length();
                                if (null != null) {
                                    return;
                                }
                            } else {
                                player.sendMessage(this.c(lIlIlIlIl[lllllIlll[68]]));
                            }
                            player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                            player.closeInventory();
                            return;
                        }
                        this.plugin.getArenaManager().copyWorld(((Arena)object2).getName());
                        this.plugin.getArenaManager().getArenas().put(((Arena)object2).getName(), ((Arena)object2).save().load());
                        "".length();
                        this.plugin.getGameManager().getSetup().remove(player);
                        "".length();
                        SetupListener.getInstance().cleartItems(player);
                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[69]]).append(((Arena)object2).getName()).append(lIlIlIlIl[lllllIlll[70]]))));
                        "".length();
                        if (((0x16 ^ 0x59) & ~(0x10 ^ 0x5F)) != 0) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[14])) {
                        if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.LEFT) ? 1 : 0)) {
                            ((Arena)object2).setMinPlayers(((Arena)object2).getMinPlayers() - lllllIlll[1]);
                            if (SetupListener.llIIIIlllIl(((Arena)object2).isArenaType(ArenaType.TEAM) ? 1 : 0) && SetupListener.llIIIlIIlll(((Arena)object2).getMinPlayers(), ((Arena)object2).getTeamSize() * lllllIlll[2])) {
                                ((Arena)object2).setMinPlayers(((Arena)object2).getTeamSize() * lllllIlll[2]);
                                player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                                "".length();
                                if ("  ".length() < 0) {
                                    return;
                                }
                            } else if (SetupListener.llIIIlIIlll(((Arena)object2).getMinPlayers(), lllllIlll[2])) {
                                ((Arena)object2).setMinPlayers(lllllIlll[2]);
                                player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                                "".length();
                                if (null != null) {
                                    return;
                                }
                            }
                        } else if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.RIGHT) ? 1 : 0)) {
                            ((Arena)object2).setMinPlayers(((Arena)object2).getMinPlayers() + lllllIlll[1]);
                            if (SetupListener.llIIIlIIlll(((Arena)object2).getSpawnpoints().size(), lllllIlll[2])) {
                                player.closeInventory();
                                ((Arena)object2).setMinPlayers(lllllIlll[2]);
                                if (SetupListener.llIIIIlllIl(((HData)object3).getString(DataType.LANG).equalsIgnoreCase(lIlIlIlIl[lllllIlll[71]]) ? 1 : 0)) {
                                    player.sendMessage(this.c(lIlIlIlIl[lllllIlll[72]]));
                                    "".length();
                                    if (-"  ".length() >= 0) {
                                        return;
                                    }
                                } else {
                                    player.sendMessage(this.c(lIlIlIlIl[lllllIlll[73]]));
                                }
                                player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                                "".length();
                                if (((0xFA ^ 0xA4) & ~(0xC ^ 0x52)) == (0xBA ^ 0xBE)) {
                                    return;
                                }
                            } else {
                                int n11;
                                int n12 = ((Arena)object2).getMinPlayers();
                                if (SetupListener.llIIIIlllIl(((Arena)object2).isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                    n11 = ((Arena)object2).getSpawnpoints().size() * ((Arena)object2).getTeamSize();
                                    "".length();
                                    if ("  ".length() == 0) {
                                        return;
                                    }
                                } else {
                                    n11 = ((Arena)object2).getSpawnpoints().size();
                                }
                                if (SetupListener.llIIIllIlIl(n12, n11)) {
                                    int n13;
                                    if (SetupListener.llIIIIlllIl(((Arena)object2).isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                        n13 = ((Arena)object2).getSpawnpoints().size() * ((Arena)object2).getTeamSize();
                                        "".length();
                                        if (((0x67 ^ 0x7F) & ~(0x79 ^ 0x61)) != 0) {
                                            return;
                                        }
                                    } else {
                                        n13 = ((Arena)object2).getSpawnpoints().size();
                                    }
                                    ((Arena)object2).setMinPlayers(n13);
                                    player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                                }
                            }
                        }
                        object.setItem(lllllIlll[14], new ItemBuilder(XMaterial.GOLD_INGOT).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[74]]).append(((Arena)object2).getMinPlayers()))).addLoreLine(lIlIlIlIl[lllllIlll[75]]).addLoreLine(lIlIlIlIl[lllllIlll[76]]).build());
                        "".length();
                        if ((0xAF ^ 0xAB) <= "  ".length()) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[10])) {
                        int n14 = lllllIlll[0];
                        ArenaType[] arenaTypeArray = ArenaType.values();
                        int n15 = arenaTypeArray.length;
                        int n16 = lllllIlll[0];
                        while (SetupListener.llIIIlIIlll(n16, n15)) {
                            enum_ = arenaTypeArray[n16];
                            ++n14;
                            if (SetupListener.llIIIIlllIl(enum_.equals((Object)((Arena)object2).getArenaType()) ? 1 : 0)) {
                                "".length();
                                if (" ".length() >= 0) break;
                                return;
                            }
                            ++n16;
                            "".length();
                            if ("   ".length() != (0xC2 ^ 0x9F ^ (0xD8 ^ 0x81))) continue;
                            return;
                        }
                        if (SetupListener.llIIIllIllI(n14, ArenaType.values().length)) {
                            n14 = lllllIlll[0];
                        }
                        ((Arena)object2).setArenaType(ArenaType.values()[n14]);
                        if (SetupListener.llIIIIlllIl(((Arena)object2).getArenaType().equals((Object)ArenaType.TEAM) ? 1 : 0)) {
                            object.setItem(lllllIlll[24], new ItemBuilder(XMaterial.IRON_INGOT, ((Arena)object2).getTeamSize()).setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[77]]).append(((Arena)object2).getTeamSize()))).addLoreLine(lIlIlIlIl[lllllIlll[78]]).addLoreLine(lIlIlIlIl[lllllIlll[79]]).applyAttributes().build());
                            "".length();
                            if ("   ".length() < ((0x45 ^ 0x68 ^ 23 + 41 - -21 + 42) & (0x3F ^ 0x79 ^ (0x18 ^ 0xC) ^ -" ".length()))) {
                                return;
                            }
                        } else {
                            object.setItem(lllllIlll[24], null);
                        }
                        object.setItem(lllllIlll[10], new ItemBuilder(XMaterial.DIAMOND).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[80]]).append(((Arena)object2).getArenaType().toString()))).addLoreLine(lIlIlIlIl[lllllIlll[81]]).build());
                        "".length();
                        if (" ".length() < 0) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[24]) && SetupListener.llIIIIlllII(inventoryClickEvent.getCurrentItem()) && SetupListener.llIIIIlllIl(inventoryClickEvent.getCurrentItem().getType().equals((Object)Material.IRON_INGOT) ? 1 : 0)) {
                        if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.LEFT) ? 1 : 0)) {
                            ((Arena)object2).setTeamSize(((Arena)object2).getTeamSize() - lllllIlll[1]);
                            if (SetupListener.llIIIlIIlll(((Arena)object2).getTeamSize(), lllllIlll[2])) {
                                player.playSound(player.getLocation(), XSound.BLOCK_ANVIL_BREAK.parseSound(), 1.0f, 1.0f);
                                ((Arena)object2).setTeamSize(lllllIlll[2]);
                                ((Arena)object2).setArenaType(ArenaType.RANKED);
                                object.setItem(lllllIlll[24], null);
                                object.setItem(lllllIlll[10], new ItemBuilder(XMaterial.DIAMOND).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[82]]).append(((Arena)object2).getArenaType().toString()))).addLoreLine(lIlIlIlIl[lllllIlll[83]]).build());
                                return;
                            }
                        } else if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.RIGHT) ? 1 : 0)) {
                            ((Arena)object2).setTeamSize(((Arena)object2).getTeamSize() + lllllIlll[1]);
                        }
                        object.setItem(lllllIlll[24], new ItemBuilder(XMaterial.IRON_INGOT, ((Arena)object2).getTeamSize()).setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[84]]).append(((Arena)object2).getTeamSize()))).addLoreLine(lIlIlIlIl[lllllIlll[85]]).addLoreLine(lIlIlIlIl[lllllIlll[86]]).applyAttributes().build());
                        "".length();
                        if ("   ".length() < ("   ".length() & ~"   ".length())) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[12])) {
                        if (SetupListener.llIIIIlllII(((Arena)object2).getWaitting())) {
                            String string;
                            boolean bl;
                            if (SetupListener.llIIIIllllI(((Arena)object2).isLobby() ? 1 : 0)) {
                                bl = lllllIlll[1];
                                "".length();
                                if (null != null) {
                                    return;
                                }
                            } else {
                                bl = lllllIlll[0];
                            }
                            ((Arena)object2).setLobby(bl);
                            int n17 = lllllIlll[12];
                            ItemBuilder itemBuilder = new ItemBuilder(XMaterial.FEATHER).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[87]]).append(((Arena)object2).isLobby())));
                            if (SetupListener.llIIIlIlIII(((Arena)object2).getWaitting())) {
                                string = lIlIlIlIl[lllllIlll[88]];
                                "".length();
                                if (((0x80 ^ 0xBB) & ~(0x30 ^ 0xB)) == -" ".length()) {
                                    return;
                                }
                            } else if (SetupListener.llIIIIlllIl(((Arena)object2).isLobby() ? 1 : 0)) {
                                string = lIlIlIlIl[lllllIlll[89]];
                                "".length();
                                if ((0x67 ^ 0x10 ^ (0xE1 ^ 0x92)) < 0) {
                                    return;
                                }
                            } else {
                                string = lIlIlIlIl[lllllIlll[90]];
                            }
                            object.setItem(n17, itemBuilder.addLoreLine(string).build());
                            "".length();
                            if ("  ".length() == 0) {
                                return;
                            }
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[16])) {
                        this.defaultVotesMenu(player);
                    }
                    n = lllllIlll[1];
                    "".length();
                    if (((0xBC ^ 0xA0 ^ (2 ^ 0x21)) & (0xE5 ^ 0x9C ^ (0x83 ^ 0xC5) ^ -" ".length())) != 0) {
                        return;
                    }
                } else if (SetupListener.llIIIIlllIl(inventoryClickEvent.getInventory().getTitle().equalsIgnoreCase(lIlIlIlIl[lllllIlll[91]]) ? 1 : 0)) {
                    EventType[] eventTypeArray;
                    if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[10])) {
                        HChest hChest = this.plugin.getChestManager().getDefaultChest();
                        eventTypeArray = this.plugin.getChestManager().getChests().values().iterator();
                        while (SetupListener.llIIIIlllIl(eventTypeArray.hasNext() ? 1 : 0)) {
                            HChest hChest2 = (HChest)eventTypeArray.next();
                            if (SetupListener.llIIIIlllIl(hChest2.getName().equalsIgnoreCase(((Arena)object2).getChestVotes().getDefaultVote()) ? 1 : 0)) {
                                "".length();
                                if ("   ".length() >= "   ".length()) break;
                                return;
                            }
                            hChest = hChest2;
                            "".length();
                            if (" ".length() < "  ".length()) continue;
                            return;
                        }
                        ((Arena)object2).getChestVotes().setDefaultVote(hChest.getName());
                        object.setItem(lllllIlll[10], new ItemBuilder(XMaterial.CHEST).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[92]]).append(((Arena)object2).getChestVotes().getDefaultVote()))).build());
                        "".length();
                        if (-" ".length() > 0) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[20])) {
                        int n18 = lllllIlll[0];
                        eventTypeArray = EventType.values();
                        int n19 = eventTypeArray.length;
                        int n20 = lllllIlll[0];
                        while (SetupListener.llIIIlIIlll(n20, n19)) {
                            enum_ = eventTypeArray[n20];
                            ++n18;
                            if (SetupListener.llIIIIlllIl(enum_.toString().equalsIgnoreCase(((Arena)object2).getEventVote().getDefaultVote()) ? 1 : 0)) {
                                "".length();
                                if (-"   ".length() < 0) break;
                                return;
                            }
                            ++n20;
                            "".length();
                            if ("  ".length() <= "  ".length()) continue;
                            return;
                        }
                        if (SetupListener.llIIIllIllI(n18, EventType.values().length)) {
                            n18 = lllllIlll[0];
                        }
                        ((Arena)object2).getEventVote().setDefaultVote(String.valueOf(String.valueOf(new StringBuilder().append(EventType.values()[n18].toString().charAt(lllllIlll[0])).append(EventType.values()[n18].toString().substring(lllllIlll[1]).toLowerCase()))));
                        object.setItem(lllllIlll[20], new ItemBuilder(XMaterial.DRAGON_EGG).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[93]]).append(((Arena)object2).getEventVote().getDefaultVote()))).build());
                        "".length();
                        if ((0x63 ^ 0x67) <= 0) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[16])) {
                        if (SetupListener.llIIIIlllIl(((Arena)object2).getProjectileVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[94]]) ? 1 : 0)) {
                            ((Arena)object2).getProjectileVote().setDefaultVote(lIlIlIlIl[lllllIlll[95]]);
                            "".length();
                            if ((0x3F ^ 0x3B) == -" ".length()) {
                                return;
                            }
                        } else if (SetupListener.llIIIIlllIl(((Arena)object2).getProjectileVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[96]]) ? 1 : 0)) {
                            ((Arena)object2).getProjectileVote().setDefaultVote(lIlIlIlIl[lllllIlll[97]]);
                            "".length();
                            if ("  ".length() == 0) {
                                return;
                            }
                        } else if (SetupListener.llIIIIlllIl(((Arena)object2).getProjectileVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[98]]) ? 1 : 0)) {
                            ((Arena)object2).getProjectileVote().setDefaultVote(lIlIlIlIl[lllllIlll[99]]);
                            "".length();
                            if (((0xAE ^ 0x9C) & ~(0x8F ^ 0xBD)) > " ".length()) {
                                return;
                            }
                        } else {
                            ((Arena)object2).getProjectileVote().setDefaultVote(lIlIlIlIl[lllllIlll[100]]);
                        }
                        object.setItem(lllllIlll[16], new ItemBuilder(XMaterial.SNOWBALL).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[101]]).append(((Arena)object2).getProjectileVote().getDefaultVote()))).build());
                        "".length();
                        if ((0x53 ^ 6 ^ (0xC8 ^ 0x99)) == "   ".length()) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[14])) {
                        if (SetupListener.llIIIIlllIl(((Arena)object2).getHealthVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[102]]) ? 1 : 0)) {
                            ((Arena)object2).getHealthVote().setDefaultVote(lIlIlIlIl[lllllIlll[103]]);
                            "".length();
                            if ("   ".length() <= "  ".length()) {
                                return;
                            }
                        } else if (SetupListener.llIIIIlllIl(((Arena)object2).getHealthVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[104]]) ? 1 : 0)) {
                            ((Arena)object2).getHealthVote().setDefaultVote(lIlIlIlIl[lllllIlll[105]]);
                            "".length();
                            if (null != null) {
                                return;
                            }
                        } else {
                            ((Arena)object2).getHealthVote().setDefaultVote(lIlIlIlIl[lllllIlll[106]]);
                        }
                        object.setItem(lllllIlll[14], new ItemBuilder(XMaterial.GOLDEN_APPLE).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[107]]).append(((Arena)object2).getHealthVote().getDefaultVote()))).build());
                        "".length();
                        if (" ".length() <= ((0xDC ^ 0xC5) & ~(0x74 ^ 0x6D))) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[12])) {
                        if (SetupListener.llIIIIlllIl(((Arena)object2).getTimeVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[108]]) ? 1 : 0)) {
                            ((Arena)object2).getTimeVote().setDefaultVote(lIlIlIlIl[lllllIlll[109]]);
                            "".length();
                            if (((0xF7 ^ 0x96 ^ (0x1A ^ 0x54)) & (0x77 ^ 0x7A ^ (0x38 ^ 0x1A) ^ -" ".length())) < 0) {
                                return;
                            }
                        } else if (SetupListener.llIIIIlllIl(((Arena)object2).getTimeVote().getDefaultVote().equalsIgnoreCase(lIlIlIlIl[lllllIlll[110]]) ? 1 : 0)) {
                            ((Arena)object2).getTimeVote().setDefaultVote(lIlIlIlIl[lllllIlll[111]]);
                            "".length();
                            if ("   ".length() < "   ".length()) {
                                return;
                            }
                        } else {
                            ((Arena)object2).getTimeVote().setDefaultVote(lIlIlIlIl[lllllIlll[112]]);
                        }
                        object.setItem(lllllIlll[12], new ItemBuilder(XMaterial.CLOCK).applyAttributes().setName(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[113]]).append(((Arena)object2).getTimeVote().getDefaultVote()))).build());
                        "".length();
                        if ("   ".length() <= 0) {
                            return;
                        }
                    } else if (SetupListener.llIIIlIIllI(inventoryClickEvent.getSlot(), lllllIlll[27])) {
                        this.gameOptionsMenu(player);
                    }
                    n = lllllIlll[1];
                    "".length();
                    if (-" ".length() >= "   ".length()) {
                        return;
                    }
                } else if (SetupListener.llIIIIlllIl(inventoryClickEvent.getInventory().getTitle().equalsIgnoreCase(lIlIlIlIl[lllllIlll[114]]) ? 1 : 0)) {
                    if (SetupListener.llIIIIlllIl(inventoryClickEvent.getCurrentItem().getType().equals((Object)XMaterial.ITEM_FRAME.parseMaterial()) ? 1 : 0)) {
                        Object[] objectArray = new Object[lllllIlll[1]];
                        objectArray[SetupListener.lllllIlll[0]] = lIlIlIlIl[lllllIlll[115]];
                        if (SetupListener.llIIIIlllIl(NBTEditor.contains(inventoryClickEvent.getCurrentItem(), objectArray) ? 1 : 0)) {
                            Object[] objectArray2 = new Object[lllllIlll[1]];
                            objectArray2[SetupListener.lllllIlll[0]] = lIlIlIlIl[lllllIlll[116]];
                            Location location = this.plugin.getUtil().getLocationFormString(NBTEditor.getString(inventoryClickEvent.getCurrentItem(), objectArray2));
                            if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.SHIFT_LEFT) ? 1 : 0)) {
                                Iterator<ArenaSpawn> iterator = ((Arena)object2).getSpawnpoints().iterator();
                                while (SetupListener.llIIIIlllIl(iterator.hasNext() ? 1 : 0)) {
                                    ArenaSpawn arenaSpawn = iterator.next();
                                    if (SetupListener.llIIIIlllIl(arenaSpawn.getLocation().equals((Object)location) ? 1 : 0)) {
                                        ((Arena)object2).getSpawnpoints().remove(arenaSpawn);
                                        "".length();
                                        this.plugin.getCagesManager().getDefaultCage().remove(location, lllllIlll[1], null);
                                        player.sendMessage(this.c(String.valueOf(new StringBuilder().append(lIlIlIlIl[lllllIlll[117]]).append(((Arena)object2).getSpawnpoints().size()))));
                                        player.closeInventory();
                                        "".length();
                                        if (null == null) break;
                                        return;
                                    }
                                    "".length();
                                    if (-" ".length() <= " ".length()) continue;
                                    return;
                                }
                                "".length();
                                if (null != null) {
                                    return;
                                }
                            } else if (SetupListener.llIIIIlllIl(inventoryClickEvent.getClick().equals((Object)ClickType.LEFT) ? 1 : 0)) {
                                player.teleport(location.add(0.5, 0.2, 0.5));
                                "".length();
                                player.closeInventory();
                            }
                        }
                    }
                    n = lllllIlll[1];
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    ItemStack[] itemStackArray = this.itemsSetup;
                    int n21 = itemStackArray.length;
                    int n22 = lllllIlll[0];
                    while (SetupListener.llIIIlIIlll(n22, n21)) {
                        ItemStack itemStack = itemStackArray[n22];
                        if (SetupListener.llIIIIlllIl(inventoryClickEvent.getCurrentItem().equals((Object)itemStack) ? 1 : 0)) {
                            n = lllllIlll[1];
                            "".length();
                            if (-"  ".length() < 0) break;
                            return;
                        }
                        ++n22;
                        "".length();
                        if (((0x22 ^ 0xD) & ~(0x6A ^ 0x45)) == 0) continue;
                        return;
                    }
                }
                inventoryClickEvent.setCancelled(n != 0);
            }
        }
        if (SetupListener.llIIIIlllII(inventoryClickEvent.getCurrentItem()) && SetupListener.llIIIIlllIl(this.plugin.getGameManager().getEditWaitting().containsKey((Player)inventoryClickEvent.getWhoClicked()) ? 1 : 0)) {
            int n23 = lllllIlll[0];
            object2 = this.itemsSetup;
            int n24 = ((ItemStack[])object2).length;
            n = lllllIlll[0];
            while (SetupListener.llIIIlIIlll(n, n24)) {
                object = object2[n];
                if (SetupListener.llIIIIlllIl(inventoryClickEvent.getCurrentItem().equals(object) ? 1 : 0)) {
                    n23 = lllllIlll[1];
                    "".length();
                    if (((0x3F ^ 0x38 ^ (0 ^ 0x5C)) & (6 + 123 - -16 + 49 ^ 43 + 106 - 133 + 137 ^ -" ".length())) == 0) break;
                    return;
                }
                ++n;
                "".length();
                if ("  ".length() != 0) continue;
                return;
            }
            inventoryClickEvent.setCancelled(n23 != 0);
        }
    }

    private static boolean llIIIlIlIII(Object object) {
        return object == null;
    }

    private static int llIIIIllIlI(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    public static SetupListener getInstance() {
        return instance;
    }

    private static boolean llIIIIlllIl(int n) {
        return n != 0;
    }

    public void setItemsSetup(Player player) {
        this.plugin.getGameManager().getData(player).getInventoryData().save(player);
        player.getInventory().clear();
        player.getInventory().setHeldItemSlot(lllllIlll[0]);
        Arrays.stream((Object[])this.itemsSetup.clone()).forEach(itemStack -> {
            ItemStack[] itemStackArray = new ItemStack[lllllIlll[1]];
            itemStackArray[SetupListener.lllllIlll[0]] = itemStack.clone();
            player.getInventory().addItem(itemStackArray);
            "".length();
        });
    }

    public void cleartItems(Player player) {
        this.plugin.getGameManager().getData(player).getInventoryData().load(player);
    }
}

