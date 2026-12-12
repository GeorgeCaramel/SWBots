/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 *  org.bukkit.event.entity.EntityTargetEvent
 *  org.bukkit.event.entity.FoodLevelChangeEvent
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.player.PlayerDropItemEvent
 *  org.bukkit.event.player.PlayerInteractAtEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerPickupItemEvent
 *  org.bukkit.event.player.PlayerToggleSneakEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.custom.items.ItemBuilder;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class SpectatorListener
implements Listener {
    private static /* synthetic */ SpectatorListener instance;
    private final /* synthetic */ List<Player> spectator;
    private static final /* synthetic */ String[] lIlIllIIl;
    private static final /* synthetic */ int[] llIIIIllI;
    private final /* synthetic */ HSkyWars plugin;

    private static boolean lIIlIIlIIlI(Object object) {
        return object != null;
    }

    @EventHandler
    public void onFood(FoodLevelChangeEvent foodLevelChangeEvent) {
        if (SpectatorListener.lIIlIIlIIIl(foodLevelChangeEvent.getEntity() instanceof Player)) {
            return;
        }
        Player player = (Player)foodLevelChangeEvent.getEntity();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            foodLevelChangeEvent.setCancelled(llIIIIllI[1]);
        }
    }

    public List<Player> getSpectator() {
        return this.spectator;
    }

    private static String lllllllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIIllI[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIIllI[5], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent blockBreakEvent) {
        Player player = blockBreakEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            blockBreakEvent.setCancelled(llIIIIllI[1]);
        }
    }

    @EventHandler
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            inventoryClickEvent.setCancelled(llIIIIllI[1]);
        }
    }

    public static SpectatorListener getInstance() {
        return instance;
    }

    @EventHandler
    public void onToggleSneak(PlayerToggleSneakEvent playerToggleSneakEvent) {
        Player player = playerToggleSneakEvent.getPlayer();
        if (SpectatorListener.lIIlIIIllll(this.spectator.contains(player) ? 1 : 0)) {
            this.spectator.remove(player);
            "".length();
            player.setGameMode(GameMode.ADVENTURE);
            this.updateSpectator(player);
            player.teleport(player.getLocation().clone().add(0.0, 2.0, 0.0));
            "".length();
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent playerDropItemEvent) {
        Player player = playerDropItemEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(playerDropItemEvent.getPlayer()) ? 1 : 0)) {
            playerDropItemEvent.setCancelled(llIIIIllI[1]);
        }
    }

    public void addSpectator(Player player, Arena arena) {
        ItemBuilder[] itemBuilderArray;
        Location location;
        HData hData = this.plugin.getGameManager().getData(player);
        if (SpectatorListener.lIIlIIIllll(arena.getPlayers().contains(player) ? 1 : 0)) {
            arena.getPlayers().remove(player);
            "".length();
            arena.checkWin(player);
        }
        if (SpectatorListener.lIIlIIlIIIl(arena.getCached().contains(player) ? 1 : 0)) {
            if (SpectatorListener.lIIlIIIllll(player.getWorld().equals(this.plugin.getGameManager().getSpawn().getWorld()) ? 1 : 0)) {
                hData.getInventoryData().save(player);
            }
            arena.getCached().add(player);
            "".length();
            hData.setObject(DataType.ARENA, arena);
            "".length();
            if (SpectatorListener.lIIlIIIllll(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                location = arena.getArenaTeams().values().iterator();
                while (SpectatorListener.lIIlIIIllll(location.hasNext() ? 1 : 0)) {
                    itemBuilderArray = location.next();
                    if (SpectatorListener.lIIlIIIllll(itemBuilderArray.getCached().contains(player) ? 1 : 0)) {
                        hData.setObject(DataType.TEAM, itemBuilderArray);
                        "".length();
                        "".length();
                        if ((0x2B ^ 0xB ^ (0x54 ^ 0x71)) > 0) break;
                        return;
                    }
                    "".length();
                    if ((0xA2 ^ 0xA6) != 0) continue;
                    return;
                }
            }
            this.plugin.getNametagAPI().save(player);
        }
        if (SpectatorListener.lIIlIIlIIIl(arena.getSpectators().contains(player) ? 1 : 0)) {
            arena.getSpectators().add(player);
            "".length();
        }
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
        player.setGameMode(GameMode.ADVENTURE);
        player.setAllowFlight(hData.getBoolean(DataType.SPECTATOR_FLY));
        player.setFlying(player.getAllowFlight());
        player.setFoodLevel(llIIIIllI[3]);
        player.setMaxHealth(20.0);
        player.setHealth(player.getMaxHealth());
        this.plugin.getNmsInterface().removeArrows(player);
        player.spigot().setCollidesWithEntities(llIIIIllI[0]);
        player.setCanPickupItems(llIIIIllI[0]);
        if (SpectatorListener.lIIlIIIllll(hData.getTagged().containsTagged() ? 1 : 0) && SpectatorListener.lIIlIIIllll(hData.getTagged().getLast().isOnline() ? 1 : 0) && SpectatorListener.lIIlIIIllll(arena.getPlayers().contains(hData.getTagged().getLast()) ? 1 : 0) && SpectatorListener.lIIlIIlIlII(SpectatorListener.lIIlIIlIIll(hData.getTagged().getLast().getLocation().getY(), 20.0))) {
            location = hData.getTagged().getLast().getLocation().clone();
            "".length();
            if (null != null) {
                return;
            }
        } else {
            location = arena.getSpectator().clone();
        }
        player.teleport(location);
        "".length();
        this.updateSpectator(player);
        ItemBuilder[] itemBuilderArray2 = new ItemBuilder[llIIIIllI[4]];
        itemBuilderArray2[SpectatorListener.llIIIIllI[0]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(lIlIllIIl[llIIIIllI[5]]));
        itemBuilderArray2[SpectatorListener.llIIIIllI[1]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(lIlIllIIl[llIIIIllI[6]]));
        itemBuilderArray2[SpectatorListener.llIIIIllI[5]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(lIlIllIIl[llIIIIllI[4]]));
        itemBuilderArray2[SpectatorListener.llIIIIllI[6]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(lIlIllIIl[llIIIIllI[7]]));
        ItemBuilder[] itemBuilderArray3 = itemBuilderArray = itemBuilderArray2;
        int n = itemBuilderArray3.length;
        int n2 = llIIIIllI[0];
        while (SpectatorListener.lIIlIIlIlIl(n2, n)) {
            ItemBuilder itemBuilder = itemBuilderArray3[n2];
            player.getInventory().setItem(itemBuilder.getSlot(), itemBuilder.getItem());
            ++n2;
            "".length();
            if (null == null) continue;
            return;
        }
        this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> arena.getCached().forEach(player -> this.plugin.getNametagAPI().update((Player)player)), 5L);
        "".length();
    }

    @EventHandler
    public void onTarget(EntityTargetEvent entityTargetEvent) {
        if (SpectatorListener.lIIlIIlIIIl(entityTargetEvent.getTarget() instanceof Player)) {
            return;
        }
        Player player = (Player)entityTargetEvent.getTarget();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            entityTargetEvent.setTarget(null);
            entityTargetEvent.setCancelled(llIIIIllI[1]);
        }
    }

    private static boolean lIIlIIIllll(int n) {
        return n != 0;
    }

    @EventHandler
    public void PlayerInteract(PlayerInteractEvent playerInteractEvent) {
        Player player = playerInteractEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            playerInteractEvent.setCancelled(llIIIIllI[1]);
        }
    }

    private static String lllllllIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIIllI[0];
        while (SpectatorListener.lIIlIIlIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() == " ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static String lllllllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIIIllI[5], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIIlIIIlllI() {
        llIIIIllI = new int[11];
        SpectatorListener.llIIIIllI[0] = (0x96 ^ 0xB0) & ~(0xB0 ^ 0x96);
        SpectatorListener.llIIIIllI[1] = " ".length();
        SpectatorListener.llIIIIllI[2] = 0x3E ^ 0x20;
        SpectatorListener.llIIIIllI[3] = 155 + 56 - 180 + 136 ^ 77 + 123 - 74 + 53;
        SpectatorListener.llIIIIllI[4] = 0xB ^ 0x7E ^ (9 ^ 0x78);
        SpectatorListener.llIIIIllI[5] = "  ".length();
        SpectatorListener.llIIIIllI[6] = "   ".length();
        SpectatorListener.llIIIIllI[7] = 3 ^ 0x69 ^ (0xFF ^ 0x90);
        SpectatorListener.llIIIIllI[8] = 0xFFFFFFFF & Integer.MAX_VALUE;
        SpectatorListener.llIIIIllI[9] = 0xF ^ 0x43 ^ (0xD7 ^ 0x9D);
        SpectatorListener.llIIIIllI[10] = 0x59 ^ 0x1A ^ (0x29 ^ 0x62);
    }

    @EventHandler
    public void onInteract(PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        if (SpectatorListener.lIIlIIIllll(playerInteractAtEntityEvent.getRightClicked() instanceof Player)) {
            Player player = playerInteractAtEntityEvent.getPlayer();
            HData hData = this.plugin.getGameManager().getData(player);
            Player player2 = (Player)playerInteractAtEntityEvent.getRightClicked();
            if (SpectatorListener.lIIlIIlIIIl(this.spectator.contains(player) ? 1 : 0) && SpectatorListener.lIIlIIlIIlI(hData.getObject(DataType.ARENA)) && SpectatorListener.lIIlIIIllll(hData.getBoolean(DataType.SPECTATOR_FIRSTPERSON) ? 1 : 0) && SpectatorListener.lIIlIIIllll(((Arena)hData.getObject(DataType.ARENA)).getSpectators().contains(player) ? 1 : 0) && SpectatorListener.lIIlIIIllll(((Arena)hData.getObject(DataType.ARENA)).getPlayers().contains(player2) ? 1 : 0)) {
                player.setGameMode(GameMode.SPECTATOR);
                player.setSpectatorTarget((Entity)player2);
                this.spectator.add(player);
                "".length();
                this.plugin.getNmsInterface().sendTitle(player, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIllIIl[llIIIIllI[0]])), this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlIllIIl[llIIIIllI[1]])), llIIIIllI[0], llIIIIllI[2], llIIIIllI[3]);
            }
        }
    }

    private static void lIIIIIIIIlI() {
        lIlIllIIl = new String[llIIIIllI[9]];
        SpectatorListener.lIlIllIIl[SpectatorListener.llIIIIllI[0]] = SpectatorListener.lllllllIlI("DBkOHyELXhwaNgsEJQMhCgMVHWoMGQ4fIQ==", "xpzsD");
        SpectatorListener.lIlIllIIl[SpectatorListener.llIIIIllI[1]] = SpectatorListener.lllllllIll("VYXBWS6ca1Ev8eaj5CcMIW/0vDMzLYVSYGKt2wTIiPQ=", "UBEHh");
        SpectatorListener.lIlIllIIl[SpectatorListener.llIIIIllI[5]] = SpectatorListener.lllllllIll("dHeb8VY7PaBmVP10xiPCA/aeNt6GRzvwanQ7Ci46zW4=", "ntpqE");
        SpectatorListener.lIlIllIIl[SpectatorListener.llIIIIllI[6]] = SpectatorListener.lllllllllI("RXvZ2/y+srSEggFXVYHAdthBc9mNVJNo102XgppTC0Y=", "JuPgc");
        SpectatorListener.lIlIllIIl[SpectatorListener.llIIIIllI[4]] = SpectatorListener.lllllllIll("4yJasSK0L48GjWZBn0hEhdxVHKrjpsFaRtzzqNRet/k=", "YkDsz");
        SpectatorListener.lIlIllIIl[SpectatorListener.llIIIIllI[7]] = SpectatorListener.lllllllIlI("OC4fHzIOPh8UICQ2DlwtNDsMFw==", "QZzrA");
    }

    private static boolean lIIlIIlIlII(int n) {
        return n > 0;
    }

    public void updateSpectator(Player player) {
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Iterator<Player> iterator = arena.getCached().iterator();
        while (SpectatorListener.lIIlIIIllll(iterator.hasNext() ? 1 : 0)) {
            Player player3 = iterator.next();
            HData hData2 = this.plugin.getGameManager().getData(player3);
            if (SpectatorListener.lIIlIIIllll(hData2.getBoolean(DataType.SPECTATOR_VIEW) ? 1 : 0)) {
                player3.showPlayer(player);
                "".length();
                if (-" ".length() != -" ".length()) {
                    return;
                }
            } else {
                player3.hidePlayer(player);
            }
            if (SpectatorListener.lIIlIIIllll(hData.getBoolean(DataType.SPECTATOR_VIEW) ? 1 : 0)) {
                player.showPlayer(player3);
                "".length();
                if ((0x17 ^ 0x75 ^ (0xDF ^ 0xB8)) <= 0) {
                    return;
                }
            } else {
                player.hidePlayer(player3);
            }
            "".length();
            if ((0x44 ^ 0x1C ^ (0x6A ^ 0x36)) >= -" ".length()) continue;
            return;
        }
        player.getActivePotionEffects().forEach(potionEffect -> player.removePotionEffect(potionEffect.getType()));
        arena.getPlayers().forEach(player2 -> {
            player.showPlayer(player2);
            player2.hidePlayer(player);
        });
        if (SpectatorListener.lIIlIIlIlIl(hData.getInteger(DataType.SPECTATOR_SPEED), llIIIIllI[1])) {
            player.removePotionEffect(PotionEffectType.SPEED);
            "".length();
            if (((131 + 23 - 79 + 59 ^ 100 + 51 - 1 + 32) & (0x56 ^ 0x24 ^ (0x43 ^ 1) ^ -" ".length())) > (0xF0 ^ 0xBF ^ (0x30 ^ 0x7B))) {
                return;
            }
        } else {
            player.removePotionEffect(PotionEffectType.SPEED);
            player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, llIIIIllI[8], hData.getInteger(DataType.SPECTATOR_SPEED) - llIIIIllI[1]));
            "".length();
        }
        player.setAllowFlight(hData.getBoolean(DataType.SPECTATOR_FLY));
        player.setFlying(player.getAllowFlight());
    }

    public SpectatorListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.spectator = new ArrayList<Player>();
        instance = this;
    }

    private static int lIIlIIlIIll(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    @EventHandler
    public void onPickup(PlayerPickupItemEvent playerPickupItemEvent) {
        Player player = playerPickupItemEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && (!SpectatorListener.lIIlIIlIIIl(arena.getSpectators().contains(player) ? 1 : 0) || SpectatorListener.lIIlIIIllll(arena.isArenaState(ArenaState.END) ? 1 : 0))) {
            playerPickupItemEvent.setCancelled(llIIIIllI[1]);
        }
    }

    static {
        SpectatorListener.lIIlIIIlllI();
        SpectatorListener.lIIIIIIIIlI();
    }

    @EventHandler
    public void onDamageEntity(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (SpectatorListener.lIIlIIlIIIl(entityDamageByEntityEvent.getDamager() instanceof Player)) {
            return;
        }
        Player player = (Player)entityDamageByEntityEvent.getDamager();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            entityDamageByEntityEvent.setCancelled(llIIIIllI[1]);
        }
    }

    private static boolean lIIlIIlIIIl(int n) {
        return n == 0;
    }

    @EventHandler
    public void onDamage(EntityDamageEvent entityDamageEvent) {
        if (SpectatorListener.lIIlIIlIIIl(entityDamageEvent.getEntity() instanceof Player)) {
            return;
        }
        Player player = (Player)entityDamageEvent.getEntity();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            if (!SpectatorListener.lIIlIIlIIIl(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.FIRE) ? 1 : 0) || SpectatorListener.lIIlIIIllll(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.FIRE_TICK) ? 1 : 0)) {
                player.setFireTicks(llIIIIllI[0]);
            }
            entityDamageEvent.setCancelled(llIIIIllI[1]);
        }
    }

    @EventHandler
    public void onBreak(BlockPlaceEvent blockPlaceEvent) {
        Player player = blockPlaceEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (SpectatorListener.lIIlIIlIIlI(arena) && SpectatorListener.lIIlIIIllll(arena.getSpectators().contains(player) ? 1 : 0)) {
            blockPlaceEvent.setCancelled(llIIIIllI[1]);
        }
    }

    private static boolean lIIlIIlIlIl(int n, int n2) {
        return n < n2;
    }
}

