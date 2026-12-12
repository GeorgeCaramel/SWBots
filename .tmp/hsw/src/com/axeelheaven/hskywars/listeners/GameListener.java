/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.DyeColor
 *  org.bukkit.FireworkEffect
 *  org.bukkit.FireworkEffect$Type
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.AnimalTamer
 *  org.bukkit.entity.Arrow
 *  org.bukkit.entity.Egg
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Monster
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Projectile
 *  org.bukkit.entity.Snowball
 *  org.bukkit.entity.TNTPrimed
 *  org.bukkit.entity.Wolf
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockExplodeEvent
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.enchantment.EnchantItemEvent
 *  org.bukkit.event.entity.CreatureSpawnEvent
 *  org.bukkit.event.entity.CreatureSpawnEvent$SpawnReason
 *  org.bukkit.event.entity.EntityCombustByBlockEvent
 *  org.bukkit.event.entity.EntityCombustByEntityEvent
 *  org.bukkit.event.entity.EntityCombustEvent
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityDamageEvent$DamageCause
 *  org.bukkit.event.entity.EntityDeathEvent
 *  org.bukkit.event.entity.EntityExplodeEvent
 *  org.bukkit.event.entity.EntityShootBowEvent
 *  org.bukkit.event.entity.EntityTargetEvent
 *  org.bukkit.event.entity.FoodLevelChangeEvent
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.event.entity.ProjectileHitEvent
 *  org.bukkit.event.hanging.HangingBreakEvent
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.inventory.InventoryOpenEvent
 *  org.bukkit.event.inventory.InventoryType
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerChangedWorldEvent
 *  org.bukkit.event.player.PlayerCommandPreprocessEvent
 *  org.bukkit.event.player.PlayerDropItemEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerMoveEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.EnchantingInventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.material.Dye
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.scheduler.BukkitScheduler
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.GameEloChangeEvent;
import com.axeelheaven.hskywars.api.events.GameKillEvent;
import com.axeelheaven.hskywars.api.events.GameRankUpdateEvent;
import com.axeelheaven.hskywars.api.events.GameRestartEvent;
import com.axeelheaven.hskywars.api.events.GameSoloWinEvent;
import com.axeelheaven.hskywars.api.events.GameTeamWinEvent;
import com.axeelheaven.hskywars.api.events.GameUpdateLevelEvent;
import com.axeelheaven.hskywars.api.events.SeasonUpdateEvent;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.chests.ChestGame;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.arenas.team.TeamRevive;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.listeners.SpectatorListener;
import com.axeelheaven.hskywars.nms.NMSInterface;
import com.axeelheaven.hskywars.options.balloons.BalloonData;
import com.axeelheaven.hskywars.options.killsounds.HSound;
import com.axeelheaven.hskywars.options.perks.Perk;
import com.axeelheaven.hskywars.options.perks.PerkLevel;
import com.axeelheaven.hskywars.options.perks.PerkType;
import com.axeelheaven.hskywars.options.tops.Top;
import com.axeelheaven.hskywars.ranks.Rank;
import com.axeelheaven.hskywars.util.CenterMessage;
import com.axeelheaven.hskywars.util.ItemBuilder;
import com.axeelheaven.hskywars.util.ValueComparator;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.axeelheaven.hskywars.util.xseries.XSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Monster;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.entity.Wolf;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.enchantment.EnchantItemEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityCombustByBlockEvent;
import org.bukkit.event.entity.EntityCombustByEntityEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.EnchantingInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.Dye;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.util.Vector;

public class GameListener
implements Listener {
    private static final /* synthetic */ String[] llIlllll;
    private final /* synthetic */ HashMap<Player, Long> perkCooldown;
    private static final /* synthetic */ int[] lIIlIlIlI;
    private final /* synthetic */ HashMap<Player, ChestGame> openedChest;
    private final /* synthetic */ Random random;
    private final /* synthetic */ HSkyWars plugin;

    @EventHandler
    public void onExplode(BlockExplodeEvent blockExplodeEvent) {
        Iterator iterator = blockExplodeEvent.blockList().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            Block block = (Block)iterator.next();
            if (!GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) || GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()) ? 1 : 0)) {
                Arena arena = this.plugin.getArenaManager().getArena(block.getLocation().getWorld().getName());
                if (GameListener.lllIIlllll(arena)) {
                    "".length();
                    if ("   ".length() == "   ".length()) break;
                    return;
                }
                Location location = block.getLocation();
                if (GameListener.lllIlIIIII(arena.getArenaChests().containsKey(location) ? 1 : 0)) {
                    arena.getArenaChests().put(location, new ChestGame(this.plugin, arena, location).refill());
                    "".length();
                }
                arena.getArenaChests().get(location).delete();
                "".length();
            }
            if (GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.DARK_OAK_FENCE.parseMaterial()) ? 1 : 0)) {
                blockExplodeEvent.setCancelled(lIIlIlIlI[1]);
            }
            "".length();
            if (-(0x1A ^ 0x1E) <= 0) continue;
            return;
        }
    }

    private static int llllllIlll(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lllIlllllI(Object object, Object object2) {
        return object == object2;
    }

    @EventHandler
    public void onShoot(EntityShootBowEvent entityShootBowEvent) {
        Projectile projectile = (Projectile)entityShootBowEvent.getProjectile();
        if ((!GameListener.lllIlIIIII(projectile instanceof Snowball) || !GameListener.lllIlIIIII(projectile instanceof Egg) || GameListener.lllIlIIIIl(projectile instanceof Arrow)) && GameListener.lllIlIIIIl(projectile.getShooter() instanceof Player)) {
            Player player = (Player)projectile.getShooter();
            HData hData = this.plugin.getGameManager().getData(player);
            if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
                return;
            }
            Arena arena = (Arena)hData.getObject(DataType.ARENA);
            if (GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
                PerkLevel perkLevel;
                Perk perk;
                if (GameListener.lllIlIIIIl(arena.getProjectileVote().get().equalsIgnoreCase(llIlllll[lIIlIlIlI[79]]) ? 1 : 0)) {
                    projectile.remove();
                    return;
                }
                if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                    hData.addInteger(DataType.RANKED_SHOTS, lIIlIlIlI[1]);
                    "".length();
                    "".length();
                    if (" ".length() == 0) {
                        return;
                    }
                } else if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                    hData.addInteger(DataType.TEAM_SHOTS, lIIlIlIlI[1]);
                    "".length();
                    "".length();
                    if (" ".length() >= "   ".length()) {
                        return;
                    }
                } else {
                    hData.addInteger(DataType.SOLO_SHOTS, lIIlIlIlI[1]);
                    "".length();
                }
                if (GameListener.lllIlIIIlI(hData.getString(DataType.TRAIL)) && GameListener.lllIlIIIlI(this.plugin.getTrailManager().getTrail(hData.getString(DataType.TRAIL)))) {
                    this.plugin.getTrailManager().getTrail(hData.getString(DataType.TRAIL)).execute(projectile);
                }
                if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.RECOVERY_ARROW) ? 1 : 0) && GameListener.lllIlIIIIl(projectile instanceof Arrow) && GameListener.lllIlIIIIl((perk = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                    perkLevel = perk.getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.RECOVERY_ARROW.name())));
                    if (GameListener.lllIlIIllI(GameListener.llllllIlll(Math.random() * 100.0, perkLevel.getPercent()))) {
                        ItemStack[] itemStackArray = new ItemStack[lIIlIlIlI[1]];
                        itemStackArray[GameListener.lIIlIlIlI[0]] = XMaterial.ARROW.parseItem();
                        player.getInventory().addItem(itemStackArray);
                        "".length();
                    }
                }
                if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.FIRE_ARROW) ? 1 : 0) && GameListener.lllIlIIIIl(projectile instanceof Arrow) && GameListener.lllIlIIIIl((perk = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                    perkLevel = perk.getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.FIRE_ARROW.name())));
                    if (GameListener.lllIlIIllI(GameListener.llllllIlll(Math.random() * 100.0, perkLevel.getPercent()))) {
                        projectile.setFireTicks(lIIlIlIlI[80]);
                    }
                }
                if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.TRIPLE_ARROW) ? 1 : 0) && GameListener.lllIlIIIIl(projectile instanceof Arrow) && GameListener.lllIlIIIII(projectile.hasMetadata(llIlllll[lIIlIlIlI[81]]) ? 1 : 0)) {
                    if (GameListener.lllIlIIIIl(this.perkCooldown.containsKey(player) ? 1 : 0) && GameListener.lllIlIIllI(GameListener.lllllllIII(System.currentTimeMillis(), this.perkCooldown.get(player)))) {
                        return;
                    }
                    perk = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK));
                    if (GameListener.lllIlIIIIl(perk.getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                        perkLevel = perk.getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.TRIPLE_ARROW.name())));
                        double d = Math.random() * 100.0;
                        if (GameListener.lllIlIIllI(GameListener.llllllIlll(d, perkLevel.getPercent()))) {
                            Arrow arrow = (Arrow)player.launchProjectile(Arrow.class);
                            arrow.setMetadata(llIlllll[lIIlIlIlI[82]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)player.getName()));
                            Arrow arrow2 = (Arrow)player.launchProjectile(Arrow.class);
                            arrow2.setMetadata(llIlllll[lIIlIlIlI[83]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)player.getName()));
                            projectile.setMetadata(llIlllll[lIIlIlIlI[84]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)player.getName()));
                            arrow.setCritical(((Arrow)projectile).isCritical());
                            arrow.setFireTicks(projectile.getFireTicks());
                            arrow2.setCritical(((Arrow)projectile).isCritical());
                            arrow2.setFireTicks(projectile.getFireTicks());
                            float f = Math.round(player.getLocation().clone().getYaw() / 90.0f);
                            if (!GameListener.lllIlIIIIl(GameListener.lllllllIIl(f, -1.0f)) || !GameListener.lllIlIIIIl(GameListener.lllllllIIl(f, 3.0f)) || !GameListener.lllIlIIIIl(GameListener.lllllllIIl(f, -3.0f)) || GameListener.lllIlIIIII(GameListener.lllllllIIl(f, 1.0f))) {
                                arrow.setVelocity(projectile.getVelocity().add(new Vector(0.0, 0.0, -0.2)));
                                arrow2.setVelocity(projectile.getVelocity().add(new Vector(0.0, 0.0, 0.2)));
                                "".length();
                                if (" ".length() == 0) {
                                    return;
                                }
                            } else {
                                arrow.setVelocity(projectile.getVelocity().add(new Vector(-0.2, 0.0, 0.0)));
                                arrow2.setVelocity(projectile.getVelocity().add(new Vector(0.2, 0.0, 0.0)));
                            }
                            this.perkCooldown.put(player, System.currentTimeMillis() + 10000L);
                            "".length();
                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void onSpawn(CreatureSpawnEvent creatureSpawnEvent) {
        if (GameListener.lllIIlllll(this.plugin.getArenaManager().getArena(creatureSpawnEvent.getEntity().getLocation().getWorld().getName()))) {
            return;
        }
        boolean bl = lIIlIlIlI[1];
        if (GameListener.lllIlIIIIl(creatureSpawnEvent.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.EGG) ? 1 : 0)) {
            bl = lIIlIlIlI[0];
        }
        if (!(GameListener.lllIlIIIII(creatureSpawnEvent.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.CUSTOM) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.PRIMED_TNT) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.CHICKEN) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.GUARDIAN) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.SHEEP) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.PLAYER) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.ARROW) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.ARMOR_STAND) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.WITHER) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.GHAST) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.GIANT) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.ENDER_DRAGON) ? 1 : 0) && GameListener.lllIlIIIII(creatureSpawnEvent.getEntityType().equals((Object)EntityType.BAT) ? 1 : 0) && !GameListener.lllIlIIIIl(creatureSpawnEvent.getSpawnReason().equals((Object)CreatureSpawnEvent.SpawnReason.SPAWNER_EGG) ? 1 : 0))) {
            bl = lIIlIlIlI[0];
        }
        creatureSpawnEvent.setCancelled(bl);
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent playerDropItemEvent) {
        Player player = playerDropItemEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (GameListener.lllIlIIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) && GameListener.lllIlIIIII(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
            playerDropItemEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    private static int llllIlllIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static int llllIllIIl(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    public GameListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.random = new Random();
        this.perkCooldown = new HashMap();
        this.openedChest = new HashMap();
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent playerDeathEvent) {
        Object object;
        HData hData;
        Object object2;
        Object object3;
        Player player = playerDeathEvent.getEntity();
        HData hData2 = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData2.getObject(DataType.ARENA);
        if (GameListener.lllIIlllll(arena)) {
            return;
        }
        if (GameListener.lllIlIIIII(arena.getLastInventory().containsKey(player) ? 1 : 0)) {
            arena.getLastInventory().put(player, new HashMap());
            "".length();
        }
        arena.getLastInventory().get(player).put(llIlllll[lIIlIlIlI[0]], player.getInventory().getContents());
        "".length();
        arena.getLastInventory().get(player).put(llIlllll[lIIlIlIlI[1]], player.getInventory().getArmorContents());
        "".length();
        arena.getPlayers().remove(player);
        "".length();
        this.plugin.getServer().getScheduler().runTask((Plugin)this.plugin, () -> {
            player.spigot().respawn();
            player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, lIIlIlIlI[80], lIIlIlIlI[1]));
            "".length();
            SpectatorListener.getInstance().addSpectator(player, arena);
        });
        "".length();
        if (GameListener.lllIlIIIII(arena.isPrivateRoom() ? 1 : 0)) {
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                hData2.addInteger(DataType.RANKED_DEATHS, lIIlIlIlI[1]);
                "".length();
                hData2.addInteger(DataType.ELO, this.plugin.getRanks().getInt(llIlllll[lIIlIlIlI[2]]));
                "".length();
                "".length();
                if (" ".length() > "  ".length()) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                hData2.addInteger(DataType.TEAM_DEATHS, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (-"  ".length() > 0) {
                    return;
                }
            } else {
                hData2.addInteger(DataType.SOLO_DEATHS, lIIlIlIlI[1]);
                "".length();
            }
            hData2.stopTimePlayed(arena.getArenaType());
            this.plugin.getUtil().executeCommands(player, llIlllll[lIIlIlIlI[3]]);
            hData2.getEconomy().addCoins(this.plugin.getSettings().getInt(llIlllll[lIIlIlIlI[4]]) * this.plugin.getUtil().getPointsMultiplier(player));
        }
        if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
            ((Team)hData2.getObject(DataType.TEAM)).getPlayers().remove(player);
            "".length();
        }
        if (GameListener.lllIlIIIlI(hData2.getString(DataType.SOUND)) && GameListener.lllIlIIIlI(object3 = this.plugin.getSoundManager().getSound(hData2.getString(DataType.SOUND)))) {
            ((HSound)object3).execute(player.getLocation());
        }
        if (GameListener.lllIlIIIIl(arena.getMobFriends().containsKey(player) ? 1 : 0)) {
            arena.getMobFriends().get(player).forEach(Entity::remove);
            arena.getMobFriends().remove(player);
            "".length();
        }
        object3 = hData2.getString(DataType.TAUNT);
        if (GameListener.lllIlIIIIl(hData2.getTagged().containsTagged() ? 1 : 0)) {
            PerkLevel perkLevel;
            object2 = hData2.getTagged().getLast();
            hData = this.plugin.getGameManager().getData((Player)object2);
            if (GameListener.lllIlIIIII(arena.isPrivateRoom() ? 1 : 0)) {
                hData.addDouble(DataType.EXPERIENCE, this.plugin.getSettings().getDouble(llIlllll[lIIlIlIlI[5]]));
                "".length();
                if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                    hData.addInteger(DataType.RANKED_KILLS, lIIlIlIlI[1]);
                    "".length();
                    hData.addInteger(DataType.ELO, this.plugin.getRanks().getInt(llIlllll[lIIlIlIlI[6]]));
                    "".length();
                    "".length();
                    if (-(98 + 147 - 123 + 64 ^ 74 + 63 - -7 + 46) > 0) {
                        return;
                    }
                } else if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                    hData.addInteger(DataType.TEAM_KILLS, lIIlIlIlI[1]);
                    "".length();
                    "".length();
                    if (-" ".length() > "  ".length()) {
                        return;
                    }
                } else {
                    hData.addInteger(DataType.SOLO_KILLS, lIIlIlIlI[1]);
                    "".length();
                }
                this.plugin.getUtil().executeCommands((Player)object2, llIlllll[lIIlIlIlI[7]]);
                hData.getEconomy().addCoins(this.plugin.getSettings().getInt(llIlllll[lIIlIlIlI[8]]) * this.plugin.getUtil().getPointsMultiplier(player));
            }
            hData.addInteger(DataType.GAME_KILLS, lIIlIlIlI[1]);
            "".length();
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                object = (Team)hData.getObject(DataType.TEAM);
                ((Team)object).setTeamKills(((Team)object).getTeamKills() + lIIlIlIlI[1]);
            }
            if (GameListener.lllIlIIIlI(hData.getString(DataType.KILLEFFECT)) && GameListener.lllIlIIIlI(object = this.plugin.getKillEffectManager().getKillEffect(hData.getString(DataType.KILLEFFECT)))) {
                object.execute(player, (Player)object2);
                "".length();
            }
            object3 = hData.getString(DataType.TAUNT);
            this.plugin.getMessages(hData2.getString(DataType.LANG)).getStringList(llIlllll[lIIlIlIlI[9]]).forEach(arg_0 -> this.lambda$onDeath$1(player, (Player)object2, arg_0));
            if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.JUGGERNAUT) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object = this.plugin.getPerkManager().getPerk(hData2.getString(DataType.PERK)))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                perkLevel = ((Perk)object).getLevel(Integer.parseInt(hData2.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.JUGGERNAUT.name())));
                if (GameListener.lllIlIIllI(GameListener.lllIIllllI(Math.random() * 100.0, perkLevel.getPercent()))) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, perkLevel.getSeconds() * lIIlIlIlI[10], lIIlIlIlI[1]));
                    "".length();
                }
            }
            if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.LUCK_CHARM) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object = this.plugin.getPerkManager().getPerk(hData2.getString(DataType.PERK)))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                perkLevel = ((Perk)object).getLevel(Integer.parseInt(hData2.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.LUCK_CHARM.name())));
                if (GameListener.lllIlIIllI(GameListener.lllIIllllI(Math.random() * 100.0, perkLevel.getPercent()))) {
                    playerDeathEvent.getDrops().add(XMaterial.GOLDEN_APPLE.parseItem());
                    "".length();
                }
            }
            if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.BULLDOZER) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object = this.plugin.getPerkManager().getPerk(hData2.getString(DataType.PERK)))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                perkLevel = ((Perk)object).getLevel(Integer.parseInt(hData2.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.BULLDOZER.name())));
                if (GameListener.lllIlIIllI(GameListener.lllIIllllI(Math.random() * 100.0, perkLevel.getPercent()))) {
                    player.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, perkLevel.getSeconds() * lIIlIlIlI[10], lIIlIlIlI[1]));
                    "".length();
                }
            }
            if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.NOURISHMENT) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object = this.plugin.getPerkManager().getPerk(hData2.getString(DataType.PERK)))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                perkLevel = ((Perk)object).getLevel(Integer.parseInt(hData2.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.NOURISHMENT.name())));
                if (GameListener.lllIlIIllI(GameListener.lllIIllllI(Math.random() * 100.0, perkLevel.getPercent()))) {
                    object2.setFoodLevel(lIIlIlIlI[10]);
                    object2.setSaturation(0.0f);
                }
            }
            if (GameListener.lllIlIIIIl(arena.getMostWanted().equals(player) ? 1 : 0)) {
                arena.setMostWanted((Player)object2);
            }
            Bukkit.getServer().getPluginManager().callEvent((Event)new GameKillEvent((Player)object2, player, arena));
        }
        if (GameListener.lllIlIIIIl(arena.getMostWanted().equals(player) ? 1 : 0)) {
            arena.setMostWanted(this.plugin.getGameManager().getMostWanted(arena));
        }
        if (GameListener.lllIlIIIlI(this.plugin.getTauntManager().getTaunt((String)object3))) {
            this.plugin.getTauntManager().getTaunt((String)object3).execute(player, playerDeathEvent);
        }
        object2 = arena.getCached().iterator();
        while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
            hData = (Player)object2.next();
            object = this.plugin.getGameManager().getData((Player)hData);
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIlIlI(((Team)hData2.getObject(DataType.TEAM)).getPlayers().size(), lIIlIlIlI[1])) {
                hData.sendMessage(this.plugin.text((Player)hData, this.plugin.getMessages(((HData)object).getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[11]]).replace(llIlllll[lIIlIlIlI[12]], String.valueOf(arena.getAliveTeams().size())).replace(llIlllll[lIIlIlIlI[13]], String.valueOf(((Team)hData2.getObject(DataType.TEAM)).getName()))));
            }
            "".length();
            if (null == null) continue;
            return;
        }
        playerDeathEvent.setDeathMessage(null);
        arena.checkWin(player);
        if (GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
            this.plugin.getNmsInterface().sendTitle(player, this.plugin.text(player, this.plugin.getMessages(hData2.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[14]])), this.plugin.text(player, this.plugin.getMessages(hData2.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[15]])), lIIlIlIlI[10], lIIlIlIlI[16], lIIlIlIlI[10]);
            this.plugin.getNmsInterface().sendActionBar(player, this.plugin.text(player, this.plugin.getMessages(hData2.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[17]])));
        }
    }

    private static String lIIlIIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static int lllllllIIl(float f, float f2) {
        return f == f2 ? 0 : (f > f2 ? 1 : -1);
    }

    @EventHandler
    public void onExplode(EntityExplodeEvent entityExplodeEvent) {
        Iterator iterator = entityExplodeEvent.blockList().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            Block block = (Block)iterator.next();
            if (!GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) || GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()) ? 1 : 0)) {
                Arena arena = this.plugin.getArenaManager().getArena(block.getLocation().getWorld().getName());
                if (GameListener.lllIIlllll(arena)) {
                    "".length();
                    if (-" ".length() <= 0) break;
                    return;
                }
                Location location = block.getLocation();
                if (GameListener.lllIlIIIII(arena.getArenaChests().containsKey(location) ? 1 : 0)) {
                    arena.getArenaChests().put(location, new ChestGame(this.plugin, arena, location).refill());
                    "".length();
                }
                arena.getArenaChests().get(location).delete();
                "".length();
            }
            if (GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.DARK_OAK_FENCE.parseMaterial()) ? 1 : 0)) {
                entityExplodeEvent.setCancelled(lIIlIlIlI[1]);
            }
            "".length();
            if (" ".length() > 0) continue;
            return;
        }
    }

    private static boolean lllIlIIIIl(int n) {
        return n != 0;
    }

    private static boolean lllIlIIIII(int n) {
        return n == 0;
    }

    private static boolean lllIlIIllI(int n) {
        return n < 0;
    }

    private static int lllIIllllI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    @EventHandler
    public void onHit(ProjectileHitEvent projectileHitEvent) {
        Projectile projectile = projectileHitEvent.getEntity();
        if ((!GameListener.lllIlIIIII(projectile instanceof Snowball) || !GameListener.lllIlIIIII(projectile instanceof Egg) || GameListener.lllIlIIIIl(projectile instanceof Arrow)) && GameListener.lllIlIIIIl(projectile.getShooter() instanceof Player)) {
            Player player = (Player)projectile.getShooter();
            HData hData = this.plugin.getGameManager().getData(player);
            if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
                return;
            }
            Arena arena = (Arena)hData.getObject(DataType.ARENA);
            if (GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) && GameListener.lllIlIIIlI(arena.getProjectileVote())) {
                if (GameListener.lllIlIIIIl(arena.getProjectileVote().get().equalsIgnoreCase(llIlllll[lIIlIlIlI[85]]) ? 1 : 0)) {
                    projectileHitEvent.getEntity().getLocation().getWorld().createExplosion(projectileHitEvent.getEntity().getLocation(), 1.5f);
                    "".length();
                    "".length();
                    if (-(0x3F ^ 0x22 ^ (0x6F ^ 0x76)) >= 0) {
                        return;
                    }
                } else if (GameListener.lllIlIIIIl(arena.getProjectileVote().get().equalsIgnoreCase(llIlllll[lIIlIlIlI[86]]) ? 1 : 0)) {
                    Iterator<Block> iterator = this.plugin.getUtil().getNearbyBlocks(projectile.getLocation(), lIIlIlIlI[1]).iterator();
                    while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
                        Block block = iterator.next();
                        if (!GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.DARK_OAK_FENCE.parseMaterial()) ? 1 : 0) || !GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0)) continue;
                        if (GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()) ? 1 : 0)) {
                            "".length();
                            if (-"  ".length() < 0) continue;
                            return;
                        }
                        block.breakNaturally();
                        "".length();
                        "".length();
                        if (" ".length() > -" ".length()) continue;
                        return;
                    }
                }
            }
        }
    }

    @EventHandler
    public void SeasonUpdate(SeasonUpdateEvent seasonUpdateEvent) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Top top;
        Top top2 = this.plugin.getTopManager().getTop(llIlllll[lIIlIlIlI[95]], lIIlIlIlI[1]);
        if (GameListener.lllIlIIIlI(top2) && GameListener.lllIlIIIlI(Bukkit.getPlayer((String)top2.getName())) && GameListener.lllIlIIIIl(Bukkit.getPlayer((String)top2.getName()).isOnline() ? 1 : 0) && GameListener.lllIlIIIIl((top = Bukkit.getPlayer((String)top2.getName())).isOnline() ? 1 : 0)) {
            object4 = this.plugin.getGameManager().getData((Player)top);
            object3 = this.plugin.getRanks().getStringList(llIlllll[lIIlIlIlI[96]]).iterator();
            while (GameListener.lllIlIIIIl(object3.hasNext() ? 1 : 0)) {
                object2 = (String)object3.next();
                object = ((String)object2).split(llIlllll[lIIlIlIlI[97]]);
                if (GameListener.lllIlIIIIl(object[lIIlIlIlI[0]].equalsIgnoreCase(llIlllll[lIIlIlIlI[98]]) ? 1 : 0)) {
                    ((HData)object4).getEconomy().addCoins(Integer.parseInt((String)object[lIIlIlIlI[1]]));
                    "".length();
                    if (-(0x6A ^ 0x6E) > 0) {
                        return;
                    }
                } else if (GameListener.lllIlIIIIl(((String)object[lIIlIlIlI[0]]).equalsIgnoreCase(llIlllll[lIIlIlIlI[99]]) ? 1 : 0)) {
                    top.performCommand(((String)object[lIIlIlIlI[1]]).replace(llIlllll[lIIlIlIlI[100]], top.getName()));
                    "".length();
                }
                "".length();
                if ("   ".length() > "  ".length()) continue;
                return;
            }
            if (GameListener.lllIlIIIlI(((HData)object4).getString(DataType.WINEFFECT))) {
                this.plugin.getWinEffectManager().getWinEffect(((HData)object4).getString(DataType.WINEFFECT)).execute((Player)top);
                "".length();
            }
            top.playSound(top.getLocation(), XSound.ENTITY_PLAYER_LEVELUP.parseSound(), 5.0f, 5.0f);
        }
        if (GameListener.lllIlIIIlI(top = this.plugin.getTopManager().getTop(llIlllll[lIIlIlIlI[101]], lIIlIlIlI[1])) && GameListener.lllIlIIIlI(Bukkit.getPlayer((String)top.getName())) && GameListener.lllIlIIIIl(Bukkit.getPlayer((String)top.getName()).isOnline() ? 1 : 0)) {
            object4 = Bukkit.getPlayer((String)top.getName());
            object3 = this.plugin.getGameManager().getData((Player)object4);
            object2 = this.plugin.getRanks().getStringList(llIlllll[lIIlIlIlI[102]]).iterator();
            while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                object = object2.next();
                String[] stringArray = ((String)object).split(llIlllll[lIIlIlIlI[103]]);
                if (GameListener.lllIlIIIIl(stringArray[lIIlIlIlI[0]].equalsIgnoreCase(llIlllll[lIIlIlIlI[104]]) ? 1 : 0)) {
                    ((HData)object3).getEconomy().addCoins(Integer.parseInt(stringArray[lIIlIlIlI[1]]));
                    "".length();
                    if ((0x55 ^ 0x51) <= 0) {
                        return;
                    }
                } else if (GameListener.lllIlIIIIl(stringArray[lIIlIlIlI[0]].equalsIgnoreCase(llIlllll[lIIlIlIlI[105]]) ? 1 : 0)) {
                    object4.performCommand(stringArray[lIIlIlIlI[1]].replace(llIlllll[lIIlIlIlI[106]], object4.getName()));
                    "".length();
                }
                "".length();
                if (((169 + 116 - 124 + 12 ^ 109 + 71 - 135 + 92) & (0x41 ^ 0x56 ^ (0x39 ^ 0xA) ^ -" ".length())) == 0) continue;
                return;
            }
            if (GameListener.lllIlIIIlI(((HData)object3).getString(DataType.WINEFFECT)) && GameListener.lllIlIIIII(top.getName().equalsIgnoreCase(top2.getName()) ? 1 : 0)) {
                this.plugin.getWinEffectManager().getWinEffect(((HData)object3).getString(DataType.WINEFFECT)).execute((Player)object4);
                "".length();
            }
            object4.playSound(object4.getLocation(), XSound.ENTITY_PLAYER_LEVELUP.parseSound(), 5.0f, 5.0f);
        }
        object4 = Bukkit.getOnlinePlayers().iterator();
        while (GameListener.lllIlIIIIl(object4.hasNext() ? 1 : 0)) {
            object3 = (Player)object4.next();
            object2 = this.plugin.getGameManager().getData((Player)object3);
            this.plugin.getMessages(((HData)object2).getString(DataType.LANG)).getStringList(llIlllll[lIIlIlIlI[107]]).forEach(arg_0 -> this.lambda$SeasonUpdate$7((Player)object3, top2, top, arg_0));
            "".length();
            if (-" ".length() < ((0x24 ^ 0x75) & ~(0x40 ^ 0x11))) continue;
            return;
        }
    }

    private /* synthetic */ void lambda$onDeath$1(Player player, Player player2, String string) {
        player.sendMessage(this.plugin.text(player, string.replace(llIlllll[lIIlIlIlI[155]], this.plugin.getRankManager().getRank(player2).getPrefix()).replace(llIlllll[lIIlIlIlI[156]], String.valueOf((int)player2.getHealth()))));
    }

    @EventHandler
    public void onClick(PlayerInteractEvent playerInteractEvent) {
        Player player = playerInteractEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (!GameListener.lllIlIIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) || GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
            if (GameListener.lllIlIIIlI(player.getItemInHand()) && GameListener.lllIlIIIIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0) && GameListener.lllIlIIIII(player.getItemInHand().getType().name().contains(llIlllll[lIIlIlIlI[62]]) ? 1 : 0) && GameListener.lllIlIIIIl(XMaterial.matchXMaterial(player.getItemInHand()).name().endsWith(llIlllll[lIIlIlIlI[63]]) ? 1 : 0)) {
                String string = XMaterial.matchXMaterial(player.getItemInHand()).name().replaceAll(llIlllll[lIIlIlIlI[64]], llIlllll[lIIlIlIlI[65]]);
                if (GameListener.lllIlIIIIl(string.equals(llIlllll[lIIlIlIlI[66]]) ? 1 : 0)) {
                    string = llIlllll[lIIlIlIlI[67]];
                }
                Location location = playerInteractEvent.getClickedBlock().getRelative(playerInteractEvent.getBlockFace()).getLocation().add(0.5, 0.0, 0.5);
                Entity entity = player.getWorld().spawnEntity(location, EntityType.valueOf((String)string.toUpperCase()));
                if (GameListener.lllIlIIIIl(entity instanceof Wolf)) {
                    Wolf wolf = (Wolf)entity;
                    wolf.setOwner((AnimalTamer)player);
                }
                entity.setCustomNameVisible(lIIlIlIlI[1]);
                entity.setCustomName(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[68]]).replace(llIlllll[lIIlIlIlI[69]], player.getName())));
                entity.setMetadata(llIlllll[lIIlIlIlI[70]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)player.getName()));
                if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                    entity.setMetadata(llIlllll[lIIlIlIlI[71]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)((Team)hData.getObject(DataType.TEAM)).getIdentifier()));
                }
                if (GameListener.lllIlIIIII(arena.getMobFriends().containsKey(player) ? 1 : 0)) {
                    arena.getMobFriends().put(player, new ArrayList());
                    "".length();
                }
                if (GameListener.lllIlIIIIl(arena.getMobFriends().containsKey(player) ? 1 : 0)) {
                    arena.getMobFriends().get(player).forEach(Entity::remove);
                }
                arena.getMobFriends().get(player).add(entity);
                "".length();
                this.plugin.getUtil().removeItemInHand(player);
                playerInteractEvent.setCancelled(lIIlIlIlI[1]);
                "".length();
                if ((0xB ^ 0x30 ^ (0x4B ^ 0x74)) == 0) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(arena.getPlayers().contains(player) ? 1 : 0) && GameListener.lllIlIIIIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0)) {
                Block block = playerInteractEvent.getClickedBlock();
                if (!GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) || GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()) ? 1 : 0)) {
                    if (GameListener.lllIlIIIII(arena.getArenaChests().containsKey(block.getLocation()) ? 1 : 0)) {
                        arena.getArenaChests().put(block.getLocation(), new ChestGame(this.plugin, arena, block.getLocation()).refill().hologram());
                        "".length();
                    }
                    this.openedChest.put(player, arena.getArenaChests().get(block.getLocation()));
                    "".length();
                }
                "".length();
                if ("   ".length() <= 0) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(arena.getPlayers().contains(player) ? 1 : 0) && GameListener.lllIlIIIlI(playerInteractEvent.getItem()) && GameListener.lllIlIIIIl(playerInteractEvent.getItem().getType().equals((Object)XMaterial.COMPASS.parseMaterial()) ? 1 : 0) && (!GameListener.lllIlIIIII(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK) ? 1 : 0) || GameListener.lllIlIIIIl(playerInteractEvent.getAction().equals((Object)Action.RIGHT_CLICK_AIR) ? 1 : 0))) {
                Player player2 = null;
                Object object = arena.getPlayers().iterator();
                while (GameListener.lllIlIIIIl(object.hasNext() ? 1 : 0)) {
                    Player player3 = object.next();
                    if (!GameListener.lllllIIlll(player, player3)) continue;
                    if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIIl(((Team)hData.getObject(DataType.TEAM)).getPlayers().contains(player3) ? 1 : 0)) {
                        "".length();
                        if ("  ".length() < "   ".length()) continue;
                        return;
                    }
                    if (!GameListener.lllIlIIIlI(player2) || GameListener.lllIlIIllI(GameListener.lllllIIIIl(player.getLocation().distance(player3.getLocation()), player2.getLocation().distance(player.getLocation())))) {
                        player2 = player3;
                    }
                    "".length();
                    if (((0x23 ^ 0x69) & ~(0xC0 ^ 0x8A)) <= ((0xA6 ^ 0x94) & ~(0x23 ^ 0x11))) continue;
                    return;
                }
                if (GameListener.lllIlIIIlI(player2)) {
                    object = this.plugin.getUtil().getDecimalFormat().format(player.getLocation().distance(player2.getLocation()));
                    this.plugin.getNmsInterface().sendActionBar(player, this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[72]]).replace(llIlllll[lIIlIlIlI[73]], (CharSequence)object).replace(llIlllll[lIIlIlIlI[74]], player2.getName())));
                    player.setCompassTarget(player2.getLocation());
                    playerInteractEvent.setCancelled(lIIlIlIlI[1]);
                }
            }
        }
    }

    private static boolean llllIllllI(int n, int n2) {
        return n == n2;
    }

    @EventHandler
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (GameListener.lllIlIIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) && GameListener.lllIlIIIII(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
            inventoryClickEvent.setCancelled(lIIlIlIlI[1]);
        }
        if (GameListener.lllIlIIIIl(inventoryClickEvent.getClickedInventory() instanceof EnchantingInventory) && GameListener.llllIllllI(inventoryClickEvent.getSlot(), lIIlIlIlI[1])) {
            inventoryClickEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    private static boolean lllllIIlll(Object object, Object object2) {
        return object != object2;
    }

    private static String lIIlIIlIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlIlI[0];
        while (GameListener.lllIlIlIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @EventHandler
    public void PlayerInteractEntity(PlayerInteractEntityEvent playerInteractEntityEvent) {
        if (GameListener.lllIlIIIIl(playerInteractEntityEvent.getRightClicked().hasMetadata(llIlllll[lIIlIlIlI[93]]) ? 1 : 0)) {
            playerInteractEntityEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    private /* synthetic */ void lambda$onWin$3(StringBuilder stringBuilder, List list, Team team, Player player) {
        HData hData = this.plugin.getGameManager().getData(player);
        HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
        Iterator<String> iterator = hConfiguration.getStringList(llIlllll[lIIlIlIlI[137]]).iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            player.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player, string.replace(llIlllll[lIIlIlIlI[138]], String.valueOf(stringBuilder)).replace(llIlllll[lIIlIlIlI[139]], ((String)list.get(lIIlIlIlI[0])).split(llIlllll[lIIlIlIlI[140]])[lIIlIlIlI[0]]).replace(llIlllll[lIIlIlIlI[141]], ((String)list.get(lIIlIlIlI[0])).split(llIlllll[lIIlIlIlI[142]])[lIIlIlIlI[1]]).replace(llIlllll[lIIlIlIlI[143]], ((String)list.get(lIIlIlIlI[1])).split(llIlllll[lIIlIlIlI[144]])[lIIlIlIlI[0]]).replace(llIlllll[lIIlIlIlI[145]], ((String)list.get(lIIlIlIlI[1])).split(llIlllll[lIIlIlIlI[146]])[lIIlIlIlI[1]]).replace(llIlllll[lIIlIlIlI[147]], ((String)list.get(lIIlIlIlI[2])).split(llIlllll[lIIlIlIlI[148]])[lIIlIlIlI[0]]).replace(llIlllll[lIIlIlIlI[149]], ((String)list.get(lIIlIlIlI[2])).split(llIlllll[lIIlIlIlI[150]])[lIIlIlIlI[1]]))));
            "".length();
            if (((0x92 ^ 0x9F ^ (0x2E ^ 0x12)) & (0x7F ^ 0x5F ^ (0x44 ^ 0x55) ^ -" ".length())) <= ((0x2C ^ 0x25 ^ (0x39 ^ 4)) & (12 + 55 - -20 + 45 ^ 94 + 78 - 78 + 82 ^ -" ".length()))) continue;
            return;
        }
        if (GameListener.lllIlIIIII(team.getCached().contains(player) ? 1 : 0)) {
            this.plugin.getNmsInterface().sendTitle(player, hConfiguration.getString(llIlllll[lIIlIlIlI[151]]).replace(llIlllll[lIIlIlIlI[152]], String.valueOf(stringBuilder)), hConfiguration.getString(llIlllll[lIIlIlIlI[153]]).replace(llIlllll[lIIlIlIlI[154]], String.valueOf(stringBuilder)), lIIlIlIlI[5], lIIlIlIlI[27], lIIlIlIlI[10]);
        }
    }

    @EventHandler
    public void onEnchant(EnchantItemEvent enchantItemEvent) {
        Dye dye = new Dye();
        dye.setColor(DyeColor.BLUE);
        ItemBuilder itemBuilder = new ItemBuilder(dye.toItemStack());
        itemBuilder.setAmount(lIIlIlIlI[3]);
        "".length();
        enchantItemEvent.getInventory().setItem(lIIlIlIlI[1], itemBuilder.build());
    }

    @EventHandler(ignoreCancelled=true)
    public void onChat(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        Player player = asyncPlayerChatEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIlIIIlI(hData.getObject(DataType.ARENA)) && GameListener.lllIlIIIII(player.hasPermission(llIlllll[lIIlIlIlI[77]]) ? 1 : 0) && (!GameListener.lllIlIIIII(((Arena)hData.getObject(DataType.ARENA)).isArenaState(ArenaState.WAITTING) ? 1 : 0) || GameListener.lllIlIIIIl(((Arena)hData.getObject(DataType.ARENA)).isArenaState(ArenaState.STARTING) ? 1 : 0))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[78]])));
            asyncPlayerChatEvent.setCancelled(lIIlIlIlI[1]);
        }
        Iterator iterator = Bukkit.getServer().getOnlinePlayers().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            Player player2 = (Player)iterator.next();
            if (GameListener.lllllIIlll(player2.getWorld(), player.getWorld()) && GameListener.lllIlIIIIl(asyncPlayerChatEvent.getRecipients().contains(player2) ? 1 : 0)) {
                asyncPlayerChatEvent.getRecipients().remove(player2);
                "".length();
            }
            "".length();
            if ((0x24 ^ 0x20) >= "   ".length()) continue;
            return;
        }
    }

    static {
        GameListener.lllIIlllIl();
        GameListener.lIlllIIlll();
    }

    private static String lIIlIIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lllIIlllIl() {
        lIIlIlIlI = new int[158];
        GameListener.lIIlIlIlI[0] = (0x97 ^ 0xC7) & ~(0xF2 ^ 0xA2);
        GameListener.lIIlIlIlI[1] = " ".length();
        GameListener.lIIlIlIlI[2] = "  ".length();
        GameListener.lIIlIlIlI[3] = "   ".length();
        GameListener.lIIlIlIlI[4] = 4 ^ 0x4B ^ (0x6A ^ 0x21);
        GameListener.lIIlIlIlI[5] = 0x7D ^ 0x78;
        GameListener.lIIlIlIlI[6] = 0x1A ^ 0x28 ^ (0x37 ^ 3);
        GameListener.lIIlIlIlI[7] = 0x24 ^ 0x10 ^ (0x18 ^ 0x2B);
        GameListener.lIIlIlIlI[8] = 4 + 41 - -104 + 17 ^ 79 + 74 - 17 + 38;
        GameListener.lIIlIlIlI[9] = 9 ^ 0;
        GameListener.lIIlIlIlI[10] = 0x42 ^ 0x56;
        GameListener.lIIlIlIlI[11] = 0x83 ^ 0x89;
        GameListener.lIIlIlIlI[12] = 0x35 ^ 0x3E;
        GameListener.lIIlIlIlI[13] = 0x32 ^ 0x3E;
        GameListener.lIIlIlIlI[14] = 0x23 ^ 0x6C ^ (0x10 ^ 0x52);
        GameListener.lIIlIlIlI[15] = 0x5F ^ 0x43 ^ (0x61 ^ 0x73);
        GameListener.lIIlIlIlI[16] = 48 + 0 - -110 + 31 ^ 31 + 93 - 96 + 130;
        GameListener.lIIlIlIlI[17] = 0x7C ^ 0x73;
        GameListener.lIIlIlIlI[18] = 0x9C ^ 0x8C;
        GameListener.lIIlIlIlI[19] = 28 + 29 - -56 + 51 ^ 60 + 120 - 8 + 9;
        GameListener.lIIlIlIlI[20] = 0xA0 ^ 0xB2;
        GameListener.lIIlIlIlI[21] = 139 + 119 - 161 + 70 ^ 156 + 106 - 116 + 34;
        GameListener.lIIlIlIlI[22] = 0x5B ^ 0x4E;
        GameListener.lIIlIlIlI[23] = 3 ^ 0x53 ^ (0xC0 ^ 0x86);
        GameListener.lIIlIlIlI[24] = 0x2D ^ 0x46 ^ (0x58 ^ 0x24);
        GameListener.lIIlIlIlI[25] = 0x68 ^ 0x70;
        GameListener.lIIlIlIlI[26] = 56 + 66 - 108 + 130 ^ 24 + 75 - -38 + 0;
        GameListener.lIIlIlIlI[27] = 36 + 7 - -65 + 66 ^ 86 + 37 - 107 + 130;
        GameListener.lIIlIlIlI[28] = 0x3F ^ 0x25;
        GameListener.lIIlIlIlI[29] = 11 + 120 - 8 + 19 ^ 103 + 37 - 121 + 130;
        GameListener.lIIlIlIlI[30] = 0x6D ^ 0x71;
        GameListener.lIIlIlIlI[31] = 0x79 ^ 0x64;
        GameListener.lIIlIlIlI[32] = 0x10 ^ 0xE;
        GameListener.lIIlIlIlI[33] = 0x57 ^ 0x48;
        GameListener.lIIlIlIlI[34] = 140 + 15 - 88 + 74 ^ 61 + 104 - -8 + 0;
        GameListener.lIIlIlIlI[35] = 0x14 ^ 0x35;
        GameListener.lIIlIlIlI[36] = 13 + 137 - 110 + 126 ^ 31 + 105 - 76 + 72;
        GameListener.lIIlIlIlI[37] = 0xE ^ 0x2A;
        GameListener.lIIlIlIlI[38] = 0x5D ^ 0x78;
        GameListener.lIIlIlIlI[39] = 0x36 ^ 0x3E ^ (0x10 ^ 0x3E);
        GameListener.lIIlIlIlI[40] = 25 + 21 - -58 + 23 ^ (0x1E ^ 0x46);
        GameListener.lIIlIlIlI[41] = 0x69 ^ 0x41;
        GameListener.lIIlIlIlI[42] = 0 ^ 0x29;
        GameListener.lIIlIlIlI[43] = 0xC7 ^ 0xA0 ^ (0xC5 ^ 0x88);
        GameListener.lIIlIlIlI[44] = 0xBF ^ 0x94;
        GameListener.lIIlIlIlI[45] = -(0xFFFF87FF & 0x7A71) & (0xFFFFFEFE & 0x3F7B);
        GameListener.lIIlIlIlI[46] = 33 + 82 - -12 + 30 ^ 144 + 59 - 127 + 101;
        GameListener.lIIlIlIlI[47] = 5 ^ 0x25 ^ (0x15 ^ 0x18);
        GameListener.lIIlIlIlI[48] = 0x99 ^ 0xB7;
        GameListener.lIIlIlIlI[49] = 110 + 118 - 169 + 96 ^ 70 + 56 - 37 + 91;
        GameListener.lIIlIlIlI[50] = 0x72 ^ 0x42;
        GameListener.lIIlIlIlI[51] = 0x30 ^ 0x12 ^ (0x2E ^ 0x3D);
        GameListener.lIIlIlIlI[52] = 0xBA ^ 0x88;
        GameListener.lIIlIlIlI[53] = 0x6B ^ 0x58;
        GameListener.lIIlIlIlI[54] = 97 + 10 - -43 + 17 ^ 8 + 25 - -54 + 60;
        GameListener.lIIlIlIlI[55] = 44 + 85 - 113 + 156 ^ 70 + 121 - 69 + 31;
        GameListener.lIIlIlIlI[56] = 0x1D ^ 0x2B;
        GameListener.lIIlIlIlI[57] = 0x7C ^ 0x4B;
        GameListener.lIIlIlIlI[58] = 136 + 65 - 34 + 21 ^ 73 + 81 - 50 + 28;
        GameListener.lIIlIlIlI[59] = 0x1F ^ 0x26;
        GameListener.lIIlIlIlI[60] = 0x21 ^ 0x1B;
        GameListener.lIIlIlIlI[61] = 0x24 ^ 0x1F;
        GameListener.lIIlIlIlI[62] = 0xF8 ^ 0xC5;
        GameListener.lIIlIlIlI[63] = 9 ^ 0x69 ^ (7 ^ 0x59);
        GameListener.lIIlIlIlI[64] = 0x3D ^ 0x28 ^ (0xB9 ^ 0x93);
        GameListener.lIIlIlIlI[65] = 0x7F ^ 0x5D ^ (0xF5 ^ 0x97);
        GameListener.lIIlIlIlI[66] = 0x4F ^ 0xE ^ (0x53 ^ 0xB) & ~(0xEE ^ 0xB6) & ~((0xDE ^ 0x8D) & ~(0xDE ^ 0x8D));
        GameListener.lIIlIlIlI[67] = 197 + 177 - 203 + 46 ^ 46 + 42 - 6 + 73;
        GameListener.lIIlIlIlI[68] = 0x20 ^ 0x63;
        GameListener.lIIlIlIlI[69] = 0x18 ^ 0x5C;
        GameListener.lIIlIlIlI[70] = 0x24 ^ 0x56 ^ (0x61 ^ 0x56);
        GameListener.lIIlIlIlI[71] = 0x9F ^ 0x91 ^ (0x8D ^ 0xC5);
        GameListener.lIIlIlIlI[72] = 111 + 69 - -41 + 1 ^ 1 + 56 - -15 + 81;
        GameListener.lIIlIlIlI[73] = 0xF5 ^ 0xBD;
        GameListener.lIIlIlIlI[74] = 0x51 ^ 0x6B ^ (0x1F ^ 0x6C);
        GameListener.lIIlIlIlI[75] = 0x32 ^ 0x78;
        GameListener.lIIlIlIlI[76] = 1 + 135 - 72 + 144 ^ 36 + 62 - -18 + 39;
        GameListener.lIIlIlIlI[77] = 0x8E ^ 0xC2;
        GameListener.lIIlIlIlI[78] = 0x4F ^ 2;
        GameListener.lIIlIlIlI[79] = 0xC9 ^ 0x9D ^ (0xA8 ^ 0xB2);
        GameListener.lIIlIlIlI[80] = 0xFFFFFFFF & Integer.MAX_VALUE;
        GameListener.lIIlIlIlI[81] = 0x58 ^ 0x17;
        GameListener.lIIlIlIlI[82] = 0x59 ^ 0x62 ^ (0x1C ^ 0x77);
        GameListener.lIIlIlIlI[83] = 0x16 ^ 0x47;
        GameListener.lIIlIlIlI[84] = 8 ^ 0x5A;
        GameListener.lIIlIlIlI[85] = 0x30 ^ 0x63;
        GameListener.lIIlIlIlI[86] = 0 ^ 0x55 ^ " ".length();
        GameListener.lIIlIlIlI[87] = 0xD9 ^ 0x8C;
        GameListener.lIIlIlIlI[88] = 75 + 213 - 64 + 28 ^ 129 + 85 - 90 + 46;
        GameListener.lIIlIlIlI[89] = 0x45 ^ 0x12;
        GameListener.lIIlIlIlI[90] = 49 + 9 - -53 + 143 ^ 164 + 102 - 185 + 85;
        GameListener.lIIlIlIlI[91] = 0x5B ^ 2;
        GameListener.lIIlIlIlI[92] = 0x15 ^ 4 ^ (0x4B ^ 0);
        GameListener.lIIlIlIlI[93] = 0x31 ^ 0x6A;
        GameListener.lIIlIlIlI[94] = 0xF4 ^ 0xA8;
        GameListener.lIIlIlIlI[95] = 0x63 ^ 0x3E;
        GameListener.lIIlIlIlI[96] = 0x3F ^ 0x52 ^ (0x6D ^ 0x5E);
        GameListener.lIIlIlIlI[97] = 137 + 78 - 198 + 141 ^ 57 + 68 - 74 + 142;
        GameListener.lIIlIlIlI[98] = 16 + 106 - -73 + 30 ^ 99 + 82 - 70 + 18;
        GameListener.lIIlIlIlI[99] = 0x36 ^ 0x29 ^ (0x76 ^ 8);
        GameListener.lIIlIlIlI[100] = 0xCF ^ 0x9B ^ (0x91 ^ 0xA7);
        GameListener.lIIlIlIlI[101] = 0xEC ^ 0x8F;
        GameListener.lIIlIlIlI[102] = 0xEC ^ 0x88;
        GameListener.lIIlIlIlI[103] = 0x18 ^ 0x7D;
        GameListener.lIIlIlIlI[104] = 0x70 ^ 0x3B ^ (0x7B ^ 0x56);
        GameListener.lIIlIlIlI[105] = 0xD ^ 0x7F ^ (0xD2 ^ 0xC7);
        GameListener.lIIlIlIlI[106] = 0x21 ^ 0x49;
        GameListener.lIIlIlIlI[107] = 14 + 138 - 133 + 155 ^ 71 + 65 - 14 + 77;
        GameListener.lIIlIlIlI[108] = 0xC1 ^ 0xAB;
        GameListener.lIIlIlIlI[109] = 0x78 ^ 0x55 ^ (0x6E ^ 0x28);
        GameListener.lIIlIlIlI[110] = 0x41 ^ 0x4A ^ (0x70 ^ 0x17);
        GameListener.lIIlIlIlI[111] = 0x62 ^ 0x17 ^ (0xAE ^ 0xB6);
        GameListener.lIIlIlIlI[112] = 5 + 137 - -10 + 49 ^ 93 + 5 - -22 + 47;
        GameListener.lIIlIlIlI[113] = 139 + 107 - 82 + 29 ^ 106 + 61 - 157 + 164;
        GameListener.lIIlIlIlI[114] = 0xC ^ 0x65 ^ (0x3B ^ 0x22);
        GameListener.lIIlIlIlI[115] = 0xE1 ^ 0x90;
        GameListener.lIIlIlIlI[116] = 0x7C ^ 0xE;
        GameListener.lIIlIlIlI[117] = 0x1D ^ 0x6E;
        GameListener.lIIlIlIlI[118] = 0xB4 ^ 0xAA ^ (0xCB ^ 0xA1);
        GameListener.lIIlIlIlI[119] = 0x7D ^ 8;
        GameListener.lIIlIlIlI[120] = 87 + 160 - 35 + 20 ^ 80 + 104 - 74 + 48;
        GameListener.lIIlIlIlI[121] = 0x73 ^ 4;
        GameListener.lIIlIlIlI[122] = 148 + 105 - 74 + 7 ^ 36 + 175 - 137 + 120;
        GameListener.lIIlIlIlI[123] = 0xCB ^ 0xB2;
        GameListener.lIIlIlIlI[124] = 95 + 131 - 98 + 62 ^ 179 + 29 - 170 + 158;
        GameListener.lIIlIlIlI[125] = 234 + 93 - 279 + 204 ^ 126 + 48 - 57 + 18;
        GameListener.lIIlIlIlI[126] = 0 ^ 0x7C;
        GameListener.lIIlIlIlI[127] = 0xEC ^ 0x91;
        GameListener.lIIlIlIlI[128] = 0xA ^ 0x74;
        GameListener.lIIlIlIlI[129] = (0xDC ^ 0x8F) + (0xA2 ^ 0x92) - (3 ^ 0x69) + (0x1B ^ 0x7D);
        GameListener.lIIlIlIlI[130] = 26 + 74 - -2 + 25 + (0x8F ^ 0x92) - (0xB ^ 0x70) + (0x48 ^ 0x17);
        GameListener.lIIlIlIlI[131] = (0x44 ^ 0x4A) + (0xE5 ^ 0x99) - (0x1B ^ 0x75) + (0xA1 ^ 0xC4);
        GameListener.lIIlIlIlI[132] = 104 + 24 - 123 + 125;
        GameListener.lIIlIlIlI[133] = 7 + 39 - 11 + 96;
        GameListener.lIIlIlIlI[134] = (0xC6 ^ 0x90) + (9 + 60 - -29 + 29) - (24 + 100 - 35 + 117) + (0x28 ^ 0x55);
        GameListener.lIIlIlIlI[135] = 44 + 81 - 61 + 69;
        GameListener.lIIlIlIlI[136] = 50 + 76 - 123 + 131;
        GameListener.lIIlIlIlI[137] = (0x7D ^ 0x77) + (0x52 ^ 0x28) - (0x2D ^ 0x41) + (0xD1 ^ 0xBE);
        GameListener.lIIlIlIlI[138] = 14 + 10 - -6 + 106;
        GameListener.lIIlIlIlI[139] = (0x75 ^ 0x50) + (0x52 ^ 0x70) - (0xA ^ 4) + (0xDE ^ 0x8E);
        GameListener.lIIlIlIlI[140] = 5 + 47 - -76 + 10;
        GameListener.lIIlIlIlI[141] = (0xEB ^ 0xC4) + (0x25 ^ 0) - (0x5F ^ 0x61) + (0xE ^ 0x7B);
        GameListener.lIIlIlIlI[142] = 133 + 16 - 89 + 80;
        GameListener.lIIlIlIlI[143] = (0x70 ^ 3) + (0xAC ^ 0x88) - (0x12 ^ 0x26) + (0x58 ^ 0x72);
        GameListener.lIIlIlIlI[144] = 76 + 116 - 63 + 13;
        GameListener.lIIlIlIlI[145] = 116 + 44 - 51 + 34;
        GameListener.lIIlIlIlI[146] = (0xC0 ^ 0xA8) + (0xE0 ^ 0xBF) - (0x34 ^ 0xD) + "  ".length();
        GameListener.lIIlIlIlI[147] = 17 + 54 - -29 + 45;
        GameListener.lIIlIlIlI[148] = 119 + 51 - 51 + 9 + (0xDC ^ 0xAB) - (58 + 98 - -22 + 49) + (0xFF ^ 0x81);
        GameListener.lIIlIlIlI[149] = 124 + 62 - 54 + 15;
        GameListener.lIIlIlIlI[150] = (0x90 ^ 0x88) + (104 + 7 - 19 + 48) - (0xC8 ^ 0xA9) + (0x37 ^ 0x66);
        GameListener.lIIlIlIlI[151] = 136 + 27 - 82 + 68;
        GameListener.lIIlIlIlI[152] = 2 + 146 - 30 + 32;
        GameListener.lIIlIlIlI[153] = (0x62 ^ 0x3B) + (0x29 ^ 0x32) - (0xD5 ^ 0x96) + (0x13 ^ 0x75);
        GameListener.lIIlIlIlI[154] = 118 + 6 - 22 + 50;
        GameListener.lIIlIlIlI[155] = (0xF0 ^ 0xC5) + (0x75 ^ 9) - (0xE ^ 0x7B) + (0x51 ^ 0xC);
        GameListener.lIIlIlIlI[156] = (0xC0 ^ 0x9C) + (0x79 ^ 0x5C) - (0x6E ^ 0xE) + (0xD ^ 0x74);
        GameListener.lIIlIlIlI[157] = (0x30 ^ 9) + (0x16 ^ 0x65) - (0x2B ^ 0x6C) + (0x15 ^ 0x23);
    }

    private static int lllllIIIIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean llllIlllll(int n, int n2) {
        return n != n2;
    }

    @EventHandler
    public void HangingBreak(HangingBreakEvent hangingBreakEvent) {
        if (GameListener.lllIlIIIIl(hangingBreakEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[94]]) ? 1 : 0)) {
            hangingBreakEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onClose(InventoryCloseEvent inventoryCloseEvent) {
        Player player = (Player)inventoryCloseEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (GameListener.lllIlIIIIl(inventoryCloseEvent.getInventory() instanceof EnchantingInventory)) {
            inventoryCloseEvent.getInventory().setItem(lIIlIlIlI[1], null);
            "".length();
            if ("  ".length() > "  ".length()) {
                return;
            }
        } else if (GameListener.lllIlIIIIl(inventoryCloseEvent.getInventory().getType().equals((Object)InventoryType.CHEST) ? 1 : 0)) {
            if (GameListener.lllIlIIIII(this.openedChest.containsKey(player) ? 1 : 0)) {
                return;
            }
            ChestGame chestGame = this.openedChest.get(player);
            if (GameListener.lllIlIIIII(arena.getArenaChests().containsKey(chestGame.getLocation()) ? 1 : 0)) {
                return;
            }
            chestGame.update().open(lIIlIlIlI[1]);
            "".length();
        }
    }

    @EventHandler
    public void entityDeath(EntityDeathEvent entityDeathEvent) {
        if (GameListener.lllIlIIIIl(entityDeathEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[50]]) ? 1 : 0)) {
            Player player = Bukkit.getPlayer((String)((MetadataValue)entityDeathEvent.getEntity().getMetadata(llIlllll[lIIlIlIlI[51]]).get(lIIlIlIlI[0])).asString());
            HData hData = this.plugin.getGameManager().getData(player);
            ((Arena)hData.getObject(DataType.ARENA)).getMobFriends().remove(player);
            "".length();
            entityDeathEvent.getEntity().remove();
        }
    }

    private /* synthetic */ void lambda$onWin$4(Player player, List list, Arena arena, Player player2) {
        HData hData = this.plugin.getGameManager().getData(player2);
        Iterator<String> iterator = this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(llIlllll[lIIlIlIlI[118]]).iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            player2.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player2, string.replace(llIlllll[lIIlIlIlI[119]], player.getName()).replace(llIlllll[lIIlIlIlI[120]], ((String)list.get(lIIlIlIlI[0])).split(llIlllll[lIIlIlIlI[121]])[lIIlIlIlI[0]]).replace(llIlllll[lIIlIlIlI[122]], ((String)list.get(lIIlIlIlI[0])).split(llIlllll[lIIlIlIlI[123]])[lIIlIlIlI[1]]).replace(llIlllll[lIIlIlIlI[124]], ((String)list.get(lIIlIlIlI[1])).split(llIlllll[lIIlIlIlI[125]])[lIIlIlIlI[0]]).replace(llIlllll[lIIlIlIlI[126]], ((String)list.get(lIIlIlIlI[1])).split(llIlllll[lIIlIlIlI[127]])[lIIlIlIlI[1]]).replace(llIlllll[lIIlIlIlI[128]], ((String)list.get(lIIlIlIlI[2])).split(llIlllll[lIIlIlIlI[129]])[lIIlIlIlI[0]]).replace(llIlllll[lIIlIlIlI[130]], ((String)list.get(lIIlIlIlI[2])).split(llIlllll[lIIlIlIlI[131]])[lIIlIlIlI[1]]))));
            "".length();
            if (" ".length() >= 0) continue;
            return;
        }
        if (GameListener.lllIlIIIII(player2.equals(player) ? 1 : 0)) {
            String string;
            NMSInterface nMSInterface = this.plugin.getNmsInterface();
            String string2 = this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[132]]).replace(llIlllll[lIIlIlIlI[133]], player.getName());
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.SOLO) ? 1 : 0)) {
                string = this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[134]]);
                "".length();
                if (-"   ".length() >= 0) {
                    return;
                }
            } else {
                string = this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[135]]);
            }
            nMSInterface.sendTitle(player2, string2, string.replace(llIlllll[lIIlIlIlI[136]], player.getName()), lIIlIlIlI[5], lIIlIlIlI[27], lIIlIlIlI[10]);
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent entityDamageEvent) {
        if (GameListener.lllIlIIIIl(entityDamageEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[56]]) ? 1 : 0)) {
            entityDamageEvent.setCancelled(lIIlIlIlI[1]);
            return;
        }
        if (GameListener.lllIlIIIIl(entityDamageEvent.getEntity() instanceof Player)) {
            Player player = (Player)entityDamageEvent.getEntity();
            HData hData = this.plugin.getGameManager().getData(player);
            if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
                return;
            }
            Arena arena = (Arena)hData.getObject(DataType.ARENA);
            if (GameListener.lllIlIIIII(arena.getPlayers().contains(player) ? 1 : 0)) {
                return;
            }
            if (GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
                double d;
                Object object;
                if (GameListener.lllIlIlIlI(arena.getArenaTask().getGameTask(), lIIlIlIlI[11]) && GameListener.lllIlIIIIl(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.FALL) ? 1 : 0)) {
                    entityDamageEvent.setCancelled(lIIlIlIlI[1]);
                }
                if (GameListener.lllIlIIIIl(arena.getInvulnerable().containsKey(player) ? 1 : 0) && GameListener.lllIlIIllI(GameListener.llllIllIIl(System.currentTimeMillis(), arena.getInvulnerable().get(player)))) {
                    entityDamageEvent.setCancelled(lIIlIlIlI[1]);
                }
                if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(hData.getObject(DataType.TEAM)) && GameListener.llllIIIlII(GameListener.llllIllIlI(player.getHealth(), entityDamageEvent.getFinalDamage())) && GameListener.lllIlIIIII(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.ENTITY_ATTACK) ? 1 : 0) && GameListener.lllIllllIl(((Team)(object = (Team)hData.getObject(DataType.TEAM))).getPlayers().size(), lIIlIlIlI[1])) {
                    if (GameListener.lllIlIIIIl(hData.getTagged().containsTagged() ? 1 : 0)) {
                        ((Team)object).getTeamRevived().put(player.getUniqueId(), new TeamRevive(this.plugin, player, hData.getTagged().getLast()).spawn());
                        "".length();
                        "".length();
                        if ((0x98 ^ 0x9D) == 0) {
                            return;
                        }
                    } else {
                        ((Team)object).getTeamRevived().put(player.getUniqueId(), new TeamRevive(this.plugin, player).spawn());
                        "".length();
                    }
                    entityDamageEvent.setCancelled(lIIlIlIlI[1]);
                }
                if (GameListener.lllIlIIIIl(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.FALL) ? 1 : 0) && GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.FALL_REDUCTION) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK)))).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                    d = ((Perk)object).getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.FALL_REDUCTION.name()))).getPercent() / 100.0 * entityDamageEvent.getFinalDamage();
                    entityDamageEvent.setDamage(entityDamageEvent.getFinalDamage() - d);
                }
                if ((!GameListener.lllIlIIIII(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.LAVA) ? 1 : 0) || !GameListener.lllIlIIIII(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.FIRE) ? 1 : 0) || GameListener.lllIlIIIIl(entityDamageEvent.getCause().equals((Object)EntityDamageEvent.DamageCause.FIRE_TICK) ? 1 : 0)) && GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.FIRE_REDUCTION) ? 1 : 0)) {
                    object = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK));
                    if (GameListener.lllIlIIIIl(((Perk)object).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                        d = ((Perk)object).getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.FIRE_REDUCTION.name()))).getPercent() / 100.0 * entityDamageEvent.getFinalDamage();
                        entityDamageEvent.setDamage(entityDamageEvent.getFinalDamage() - d);
                    }
                    "".length();
                    if (-"   ".length() >= 0) {
                        return;
                    }
                }
            } else {
                entityDamageEvent.setCancelled(lIIlIlIlI[1]);
            }
        }
    }

    private static int lllIllllll(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent blockPlaceEvent) {
        Player player = blockPlaceEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Block block = blockPlaceEvent.getBlock();
        if (!GameListener.lllIlIIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) || GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
            Object object;
            if (!GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) || GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()) ? 1 : 0)) {
                arena.getPlacedChest().add(block.getLocation());
                "".length();
                "".length();
                if (" ".length() >= "  ".length()) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TNT.parseMaterial()) ? 1 : 0)) {
                block.setType(XMaterial.AIR.parseMaterial());
                object = (TNTPrimed)block.getLocation().getWorld().spawn(block.getLocation(), TNTPrimed.class);
                object.setFuseTicks(Math.abs(this.random.nextInt(lIIlIlIlI[32]) + lIIlIlIlI[11]));
            }
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                hData.addInteger(DataType.RANKED_BLOCKS_PLACED, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (-" ".length() >= 0) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                hData.addInteger(DataType.TEAM_BLOCKS_PLACED, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (((150 + 29 - 31 + 12 ^ 18 + 32 - 26 + 125) & (40 + 65 - 24 + 76 ^ 162 + 151 - 172 + 27 ^ -" ".length())) > " ".length()) {
                    return;
                }
            } else {
                hData.addInteger(DataType.SOLO_BLOCKS_PLACED, lIIlIlIlI[1]);
                "".length();
            }
            if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.BRIDGER) ? 1 : 0)) {
                object = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK));
                if (GameListener.lllIlIIIIl(((Perk)object).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                    PerkLevel perkLevel = ((Perk)object).getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.BRIDGER.name())));
                    if (GameListener.lllIlIIllI(GameListener.lllllIllII(Math.random() * 100.0, perkLevel.getPercent()))) {
                        ItemStack itemStack = player.getItemInHand().clone();
                        itemStack.setAmount(lIIlIlIlI[1]);
                        ItemStack[] itemStackArray = new ItemStack[lIIlIlIlI[1]];
                        itemStackArray[GameListener.lIIlIlIlI[0]] = itemStack;
                        player.getInventory().addItem(itemStackArray);
                        "".length();
                    }
                }
                "".length();
                if (((97 + 115 - -16 + 21 ^ 83 + 74 - 106 + 136) & (0x5F ^ 0x74 ^ (0x5E ^ 0x37) ^ -" ".length())) != 0) {
                    return;
                }
            }
        } else {
            blockPlaceEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    private static boolean lllIlllIlI(int n) {
        return n > 0;
    }

    private static boolean lllIlIIIlI(Object object) {
        return object != null;
    }

    private static boolean lllIlIlIlI(int n, int n2) {
        return n < n2;
    }

    private static int llllIIIIII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lllIllllIl(int n, int n2) {
        return n > n2;
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.HIGHEST)
    public void onWin(GameTeamWinEvent gameTeamWinEvent) {
        Arena arena = gameTeamWinEvent.getArena();
        Team team = gameTeamWinEvent.getArenaTeam();
        StringBuilder stringBuilder = new StringBuilder();
        if (GameListener.lllIlIIIlI(arena.getMatchEvent())) {
            arena.getMatchEvent().cancel(arena);
        }
        Object object = team.getCached().iterator();
        while (GameListener.lllIlIIIIl(object.hasNext() ? 1 : 0)) {
            com.axeelheaven.hskywars.custom.items.ItemBuilder[] itemBuilderArray;
            String string;
            Player player = object.next();
            HData hData = this.plugin.getGameManager().getData(player);
            if (GameListener.lllIlIIIII(arena.isPrivateRoom() ? 1 : 0)) {
                hData.addInteger(DataType.TEAM_WINS, lIIlIlIlI[1]);
                "".length();
                hData.getEconomy().addCoins(this.plugin.getSettings().getInt(llIlllll[lIIlIlIlI[18]]) * this.plugin.getUtil().getPointsMultiplier(player));
                hData.stopTimePlayed(ArenaType.TEAM);
                hData.addDouble(DataType.EXPERIENCE, this.plugin.getSettings().getDouble(llIlllll[lIIlIlIlI[19]]));
                "".length();
                this.plugin.getUtil().executeCommands(player, llIlllll[lIIlIlIlI[20]]);
            }
            Bukkit.getWorld((String)arena.getName()).getPlayers().forEach(player2 -> player2.showPlayer(player));
            if (GameListener.lllIlIlIlI(stringBuilder.length(), lIIlIlIlI[1])) {
                stringBuilder.append(player.getName());
                "".length();
                "".length();
                if ("  ".length() < 0) {
                    return;
                }
            } else {
                stringBuilder.append(llIlllll[lIIlIlIlI[21]]).append(player.getName());
                "".length();
            }
            if (GameListener.lllIlIIIlI(hData.getString(DataType.WINEFFECT))) {
                this.plugin.getWinEffectManager().getWinEffect(hData.getString(DataType.WINEFFECT)).execute(player);
                "".length();
            }
            this.plugin.getNmsInterface().removeArrows(player);
            HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
            NMSInterface nMSInterface = this.plugin.getNmsInterface();
            String string2 = hConfiguration.getString(llIlllll[lIIlIlIlI[10]]);
            String string3 = llIlllll[lIIlIlIlI[22]];
            if (GameListener.lllIlIlIlI(team.getCached().size(), lIIlIlIlI[3])) {
                string = String.valueOf(stringBuilder);
                "".length();
                if ((" ".length() & ~" ".length()) != 0) {
                    return;
                }
            } else {
                string = String.valueOf(new StringBuilder().append(hConfiguration.getString(llIlllll[lIIlIlIlI[23]])).append(llIlllll[lIIlIlIlI[24]]).append(team.getName()));
            }
            nMSInterface.sendTitle(player, string2.replace(string3, string), hConfiguration.getString(llIlllll[lIIlIlIlI[25]]).replace(llIlllll[lIIlIlIlI[26]], String.valueOf(stringBuilder)), lIIlIlIlI[5], lIIlIlIlI[27], lIIlIlIlI[10]);
            player.getInventory().clear();
            com.axeelheaven.hskywars.custom.items.ItemBuilder[] itemBuilderArray2 = new com.axeelheaven.hskywars.custom.items.ItemBuilder[lIIlIlIlI[2]];
            itemBuilderArray2[GameListener.lIIlIlIlI[0]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(llIlllll[lIIlIlIlI[28]]));
            itemBuilderArray2[GameListener.lIIlIlIlI[1]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(llIlllll[lIIlIlIlI[29]]));
            com.axeelheaven.hskywars.custom.items.ItemBuilder[] itemBuilderArray3 = itemBuilderArray = itemBuilderArray2;
            int n = itemBuilderArray3.length;
            int n2 = lIIlIlIlI[0];
            while (GameListener.lllIlIlIlI(n2, n)) {
                com.axeelheaven.hskywars.custom.items.ItemBuilder itemBuilder = itemBuilderArray3[n2];
                player.getInventory().setItem(itemBuilder.getSlot(), itemBuilder.getItem());
                ++n2;
                "".length();
                if ("  ".length() < "   ".length()) continue;
                return;
            }
            "".length();
            if (((0x7C ^ 0x19 ^ (0xD9 ^ 0x80)) & (101 + 45 - 129 + 147 ^ 131 + 81 - 157 + 97 ^ -" ".length())) <= "   ".length()) continue;
            return;
        }
        arena.getArenaTask().setGeneralTask(this.plugin.getSettings().getInt(llIlllll[lIIlIlIlI[30]]));
        object = this.getTops(arena);
        arena.getCached().forEach(arg_0 -> this.lambda$onWin$3(stringBuilder, (List)object, team, arg_0));
    }

    @EventHandler(ignoreCancelled=true)
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        if (GameListener.lllIlIIIII(this.plugin.getSettings().getBoolean(llIlllll[lIIlIlIlI[75]]) ? 1 : 0)) {
            return;
        }
        Player player = playerJoinEvent.getPlayer();
        World world = player.getWorld();
        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            Player player2 = (Player)iterator.next();
            if (GameListener.lllIlllllI(player2.getWorld(), world)) {
                player2.showPlayer(player);
                player.showPlayer(player2);
                "".length();
                if (((0x32 ^ 0xF ^ (0x35 ^ 0x2D)) & (66 + 100 - 108 + 169 ^ 74 + 183 - 163 + 104 ^ -" ".length())) >= "  ".length()) {
                    return;
                }
            } else {
                player2.hidePlayer(player);
                player.hidePlayer(player2);
            }
            "".length();
            if (" ".length() == " ".length()) continue;
            return;
        }
    }

    @EventHandler
    public void onFood(FoodLevelChangeEvent foodLevelChangeEvent) {
        if (GameListener.lllIlIIIII(foodLevelChangeEvent.getEntity() instanceof Player)) {
            return;
        }
        Player player = (Player)foodLevelChangeEvent.getEntity();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (GameListener.lllIlIIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
            foodLevelChangeEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        Player player = playerQuitEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIlIIIlI(hData.getObject(DataType.ARENA))) {
            ((Arena)hData.getObject(DataType.ARENA)).removePlayer(player);
            "".length();
        }
    }

    @EventHandler
    public void onDamage(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        HData hData;
        Entity entity;
        if (!GameListener.lllIlIIIII(entityDamageByEntityEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[54]]) ? 1 : 0) || GameListener.lllIlIIIIl(entityDamageByEntityEvent.getDamager().hasMetadata(llIlllll[lIIlIlIlI[55]]) ? 1 : 0)) {
            entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
            return;
        }
        if (GameListener.lllIlIIIIl(entityDamageByEntityEvent.getDamager() instanceof Player)) {
            entity = (Player)entityDamageByEntityEvent.getDamager();
            hData = this.plugin.getGameManager().getData((Player)entity);
            object5 = (Arena)hData.getObject(DataType.ARENA);
            if (GameListener.lllIlIIIlI(hData.getObject(DataType.ARENA))) {
                Object object6;
                if (GameListener.lllIlIIIIl(entityDamageByEntityEvent.getEntity() instanceof Player)) {
                    object4 = (Player)entityDamageByEntityEvent.getEntity();
                    object6 = this.plugin.getGameManager().getData((Player)object4);
                    if (GameListener.lllIlIIIIl(entity.equals(object4) ? 1 : 0)) {
                        entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                        return;
                    }
                    ((Arena)object5).getInvulnerable().remove(entity);
                    "".length();
                    if (GameListener.lllIlIIIIl(((Arena)object5).getInvulnerable().containsKey(object4) ? 1 : 0) && GameListener.lllIlIIllI(GameListener.lllIllllll(System.currentTimeMillis(), ((Arena)object5).getInvulnerable().get(object4)))) {
                        entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                        return;
                    }
                    if (GameListener.lllIlIIIIl(((Arena)object5).getPlayers().contains(entity) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object5).getPlayers().contains(object4) ? 1 : 0)) {
                        if (GameListener.lllIlIIIIl(((Arena)object5).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(hData.getObject(DataType.TEAM)) && GameListener.lllIlIIIIl(((Team)(object3 = (Team)hData.getObject(DataType.TEAM))).getPlayers().contains(object4) ? 1 : 0)) {
                            entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                            return;
                        }
                        if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(entity) ? 1 : 0)) {
                            object3 = ((Arena)object5).getMobFriends().get(entity).iterator();
                            while (GameListener.lllIlIIIIl(object3.hasNext() ? 1 : 0)) {
                                object2 = object3.next();
                                if (GameListener.lllIlIIIIl(object2 instanceof Monster)) {
                                    ((Monster)object2).setTarget((LivingEntity)object4);
                                }
                                "".length();
                                if ((0xAF ^ 0xB1 ^ (0x4B ^ 0x50)) > 0) continue;
                                return;
                            }
                        }
                        if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(object4) ? 1 : 0)) {
                            object3 = ((Arena)object5).getMobFriends().get(object4).iterator();
                            while (GameListener.lllIlIIIIl(object3.hasNext() ? 1 : 0)) {
                                object2 = object3.next();
                                if (GameListener.lllIlIIIIl(object2 instanceof Monster)) {
                                    ((Monster)object2).setTarget((LivingEntity)entity);
                                }
                                "".length();
                                if (((6 ^ 0x2E) & ~(0x47 ^ 0x6F)) == 0) continue;
                                return;
                            }
                        }
                        ((HData)object6).getTagged().addPlayer((Player)entity);
                        hData.getTagged().addPlayer((Player)object4);
                        if (GameListener.lllIlIIIIl(((Arena)object5).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object6).getObject(DataType.TEAM)) && GameListener.llllIIIlII(GameListener.llllIIIIII(object4.getHealth(), entityDamageByEntityEvent.getFinalDamage())) && GameListener.lllIllllIl(((Team)(object3 = (Team)((HData)object6).getObject(DataType.TEAM))).getPlayers().size(), lIIlIlIlI[1]) && GameListener.lllIlIIIII(((Team)object3).getPlayers().contains(entity) ? 1 : 0)) {
                            ((Team)object3).getTeamRevived().put(object4.getUniqueId(), new TeamRevive(this.plugin, (Player)object4, (Player)entity).spawn());
                            "".length();
                            entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                        }
                        if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk((Player)entity, PerkType.ROBBERY) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object3 = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK)))).getArenaTypes().contains((Object)((Arena)object5).getArenaType()) ? 1 : 0)) {
                            object2 = ((Perk)object3).getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.ROBBERY.name())));
                            if (GameListener.lllIlIIllI(GameListener.llllIIIIII(Math.random() * 100.0, ((PerkLevel)object2).getPercent())) && GameListener.lllIlIIIlI(object4.getItemInHand()) && GameListener.lllIlIIIII(object4.getItemInHand().getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                                object4.getWorld().dropItem(object4.getLocation(), object4.getInventory().getItemInHand());
                                "".length();
                                object4.getInventory().setItem(object4.getInventory().getHeldItemSlot(), null);
                            }
                        }
                    }
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    int n = lIIlIlIlI[0];
                    if (GameListener.lllIlIIIIl(((Arena)object5).isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                        object6 = (Team)hData.getObject(DataType.TEAM);
                        object3 = ((Team)object6).getPlayers().iterator();
                        while (GameListener.lllIlIIIIl(object3.hasNext() ? 1 : 0)) {
                            object2 = object3.next();
                            if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(object2) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().get(object2).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                                n = lIIlIlIlI[1];
                                "".length();
                                if (((0x35 ^ 0x55) & ~(0x75 ^ 0x15)) == 0) break;
                                return;
                            }
                            "".length();
                            if (((0 ^ 0x12 ^ (0xB2 ^ 0x82)) & (94 + 7 - 73 + 116 ^ 50 + 171 - 85 + 42 ^ -" ".length())) > -" ".length()) continue;
                            return;
                        }
                    }
                    if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(entity) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().get(entity).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                        n = lIIlIlIlI[1];
                    }
                    entityDamageByEntityEvent.setCancelled(n != 0);
                }
            }
            "".length();
            if (-" ".length() >= (0xC0 ^ 0x9F ^ (0xD3 ^ 0x88))) {
                return;
            }
        } else {
            entity = entityDamageByEntityEvent.getDamager();
            hData = null;
            object5 = this.plugin.getArenaManager().getArena(entity.getWorld().getName());
            if (GameListener.lllIlIIIlI(object5)) {
                Player player;
                object4 = ((Arena)object5).getMobFriends().keySet().iterator();
                while (GameListener.lllIlIIIIl(object4.hasNext() ? 1 : 0)) {
                    player = object4.next();
                    if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().get(player).contains(entity) ? 1 : 0)) {
                        hData = player;
                        "".length();
                        if (((0xA ^ 0x20) & ~(0xEB ^ 0xC1)) == 0) break;
                        return;
                    }
                    "".length();
                    if ((0x81 ^ 0x85) > 0) continue;
                    return;
                }
                if (GameListener.lllIlIIIlI(hData)) {
                    object4 = this.plugin.getGameManager().getData((Player)hData);
                    if (GameListener.lllIlIIIIl(entityDamageByEntityEvent.getEntity() instanceof Player)) {
                        player = (Player)entityDamageByEntityEvent.getEntity();
                        object3 = this.plugin.getGameManager().getData(player);
                        if (GameListener.lllIlIIIIl(hData.equals(player) ? 1 : 0)) {
                            entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                            return;
                        }
                        if (GameListener.lllIlIIIIl(((Arena)object5).getPlayers().contains(hData) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object5).getPlayers().contains(player) ? 1 : 0)) {
                            if (GameListener.lllIlIIIIl(((Arena)object5).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object4).getObject(DataType.TEAM)) && GameListener.lllIlIIIIl(((Team)(object2 = (Team)((HData)object4).getObject(DataType.TEAM))).getPlayers().contains(player) ? 1 : 0)) {
                                entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                                return;
                            }
                            if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(hData) ? 1 : 0)) {
                                object2 = ((Arena)object5).getMobFriends().get(hData).iterator();
                                while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                                    object = (Entity)object2.next();
                                    if (GameListener.lllIlIIIIl(object instanceof Monster)) {
                                        ((Monster)object).setTarget((LivingEntity)player);
                                    }
                                    "".length();
                                    if (((0xB2 ^ 0x98) & ~(0xB7 ^ 0x9D) ^ (0x47 ^ 0x43)) == (0xCF ^ 0x87 ^ (0x6E ^ 0x22))) continue;
                                    return;
                                }
                            }
                            if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(player) ? 1 : 0)) {
                                object2 = ((Arena)object5).getMobFriends().get(player).iterator();
                                while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                                    object = (Entity)object2.next();
                                    if (GameListener.lllIlIIIIl(object instanceof Monster)) {
                                        ((Monster)object).setTarget((LivingEntity)hData);
                                    }
                                    "".length();
                                    if ("  ".length() > 0) continue;
                                    return;
                                }
                            }
                            ((HData)object3).getTagged().addPlayer((Player)hData);
                            ((HData)object4).getTagged().addPlayer(player);
                            if (GameListener.lllIlIIIIl(((Arena)object5).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object3).getObject(DataType.TEAM)) && GameListener.llllIIIlII(GameListener.llllIIIIII(player.getHealth(), entityDamageByEntityEvent.getFinalDamage())) && GameListener.lllIllllIl(((Team)(object2 = (Team)((HData)object3).getObject(DataType.TEAM))).getPlayers().size(), lIIlIlIlI[1]) && GameListener.lllIlIIIII(((Team)object2).getPlayers().contains(hData) ? 1 : 0)) {
                                ((Team)object2).getTeamRevived().put(player.getUniqueId(), new TeamRevive(this.plugin, player, (Player)hData).spawn());
                                "".length();
                                if (GameListener.lllIlIIIIl(entity instanceof Monster)) {
                                    ((Monster)entity).setTarget(null);
                                }
                                entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                            }
                        }
                        "".length();
                        if (null != null) {
                            return;
                        }
                    } else {
                        int n = lIIlIlIlI[0];
                        if (GameListener.lllIlIIIIl(((Arena)object5).isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                            object3 = (Team)((HData)object4).getObject(DataType.TEAM);
                            object2 = ((Team)object3).getPlayers().iterator();
                            while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                                object = (Player)object2.next();
                                if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(object) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().get(object).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                                    n = lIIlIlIlI[1];
                                    "".length();
                                    if (" ".length() != 0) break;
                                    return;
                                }
                                "".length();
                                if (" ".length() > -" ".length()) continue;
                                return;
                            }
                        }
                        if (GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().containsKey(hData) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object5).getMobFriends().get(hData).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                            n = lIIlIlIlI[1];
                        }
                        entityDamageByEntityEvent.setCancelled(n != 0);
                    }
                }
            }
        }
        if (GameListener.lllIlIIIIl(entityDamageByEntityEvent.getDamager() instanceof Projectile)) {
            entity = (Projectile)entityDamageByEntityEvent.getDamager();
            if (GameListener.lllIlIIIIl(entity.getShooter() instanceof Player)) {
                hData = (Player)entity.getShooter();
                object5 = this.plugin.getGameManager().getData((Player)hData);
                object4 = (Arena)((HData)object5).getObject(DataType.ARENA);
                if (GameListener.lllIlIIIlI(((HData)object5).getObject(DataType.ARENA))) {
                    if (GameListener.lllIlIIIIl(entityDamageByEntityEvent.getEntity() instanceof Player)) {
                        Player player = (Player)entityDamageByEntityEvent.getEntity();
                        object3 = this.plugin.getGameManager().getData(player);
                        if (GameListener.lllIlIIIIl(hData.equals(player) ? 1 : 0)) {
                            entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                            return;
                        }
                        ((Arena)object4).getInvulnerable().remove(hData);
                        "".length();
                        if (GameListener.lllIlIIIIl(((Arena)object4).getInvulnerable().containsKey(player) ? 1 : 0) && GameListener.lllIlIIllI(GameListener.lllIllllll(System.currentTimeMillis(), ((Arena)object4).getInvulnerable().get(player)))) {
                            entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                            return;
                        }
                        if (GameListener.lllIlIIIIl(((Arena)object4).getPlayers().contains(hData) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object4).getPlayers().contains(player) ? 1 : 0)) {
                            if (GameListener.lllIlIIIIl(((Arena)object4).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object5).getObject(DataType.TEAM)) && GameListener.lllIlIIIIl(((Team)(object2 = (Team)((HData)object5).getObject(DataType.TEAM))).getPlayers().contains(player) ? 1 : 0)) {
                                entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                                return;
                            }
                            if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(hData) ? 1 : 0)) {
                                object2 = ((Arena)object4).getMobFriends().get(hData).iterator();
                                while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                                    object = (Entity)object2.next();
                                    if (GameListener.lllIlIIIIl(object instanceof Monster)) {
                                        ((Monster)object).setTarget((LivingEntity)player);
                                    }
                                    "".length();
                                    if (null == null) continue;
                                    return;
                                }
                            }
                            if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(player) ? 1 : 0)) {
                                object2 = ((Arena)object4).getMobFriends().get(player).iterator();
                                while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                                    object = (Entity)object2.next();
                                    if (GameListener.lllIlIIIIl(object instanceof Monster)) {
                                        ((Monster)object).setTarget((LivingEntity)hData);
                                    }
                                    "".length();
                                    if (-" ".length() < "   ".length()) continue;
                                    return;
                                }
                            }
                            ((HData)object3).getTagged().addPlayer((Player)hData);
                            ((HData)object5).getTagged().addPlayer(player);
                            if (GameListener.lllIlIIIIl(((Arena)object4).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object3).getObject(DataType.TEAM)) && GameListener.llllIIIlII(GameListener.llllIIIIII(player.getHealth(), entityDamageByEntityEvent.getFinalDamage())) && GameListener.lllIllllIl(((Team)(object2 = (Team)((HData)object3).getObject(DataType.TEAM))).getPlayers().size(), lIIlIlIlI[1]) && GameListener.lllIlIIIII(((Team)object2).getPlayers().contains(hData) ? 1 : 0)) {
                                ((Team)object2).getTeamRevived().put(player.getUniqueId(), new TeamRevive(this.plugin, player, (Player)hData).spawn());
                                "".length();
                                entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                            }
                        }
                        if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk((Player)hData, PerkType.FROST) ? 1 : 0) && GameListener.lllIlIIIIl(((Perk)(object2 = this.plugin.getPerkManager().getPerk(((HData)object5).getString(DataType.PERK)))).getArenaTypes().contains((Object)((Arena)object4).getArenaType()) ? 1 : 0)) {
                            object = ((Perk)object2).getLevel(Integer.parseInt(((HData)object5).getHasMap(DataType.PURCHASED_PERKS).get(PerkType.FROST.name())));
                            if (GameListener.lllIlIIllI(GameListener.llllIIIIII(Math.random() * 100.0, ((PerkLevel)object).getPercent()))) {
                                player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, ((PerkLevel)object).getSeconds() * lIIlIlIlI[10], lIIlIlIlI[1]));
                                "".length();
                            }
                        }
                        "".length();
                        if (" ".length() >= "  ".length()) {
                            return;
                        }
                    } else {
                        int n = lIIlIlIlI[0];
                        if (GameListener.lllIlIIIIl(((Arena)object4).isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                            object3 = (Team)((HData)object5).getObject(DataType.TEAM);
                            object2 = ((Team)object3).getPlayers().iterator();
                            while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                                object = (Player)object2.next();
                                if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(object) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().get(object).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                                    n = lIIlIlIlI[1];
                                    "".length();
                                    if (" ".length() == " ".length()) break;
                                    return;
                                }
                                "".length();
                                if (((0x41 ^ 0x1C) & ~(0x77 ^ 0x2A)) >= 0) continue;
                                return;
                            }
                        }
                        if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(hData) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().get(hData).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                            n = lIIlIlIlI[1];
                        }
                        entityDamageByEntityEvent.setCancelled(n != 0);
                    }
                }
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                hData = (Entity)entity.getShooter();
                object5 = null;
                object4 = this.plugin.getArenaManager().getArena(hData.getWorld().getName());
                if (GameListener.lllIlIIIlI(object4)) {
                    Object object7 = ((Arena)object4).getMobFriends().keySet().iterator();
                    while (GameListener.lllIlIIIIl(object7.hasNext() ? 1 : 0)) {
                        object3 = object7.next();
                        if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().get(object3).contains(hData) ? 1 : 0)) {
                            object5 = object3;
                            "".length();
                            if ("  ".length() != 0) break;
                            return;
                        }
                        "".length();
                        if (null == null) continue;
                        return;
                    }
                    if (GameListener.lllIlIIIlI(object5)) {
                        object7 = this.plugin.getGameManager().getData((Player)object5);
                        if (GameListener.lllIlIIIIl(entityDamageByEntityEvent.getEntity() instanceof Player)) {
                            object3 = (Player)entityDamageByEntityEvent.getEntity();
                            object2 = this.plugin.getGameManager().getData((Player)object3);
                            if (GameListener.lllIlIIIIl(object5.equals(object3) ? 1 : 0)) {
                                entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                                return;
                            }
                            if (GameListener.lllIlIIIIl(((Arena)object4).getPlayers().contains(object5) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object4).getPlayers().contains(object3) ? 1 : 0)) {
                                Entity entity2;
                                if (GameListener.lllIlIIIIl(((Arena)object4).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object7).getObject(DataType.TEAM)) && GameListener.lllIlIIIIl(((Team)(object = (Team)((HData)object7).getObject(DataType.TEAM))).getPlayers().contains(object3) ? 1 : 0)) {
                                    entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                                    return;
                                }
                                if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(object5) ? 1 : 0)) {
                                    object = ((Arena)object4).getMobFriends().get(object5).iterator();
                                    while (GameListener.lllIlIIIIl(object.hasNext() ? 1 : 0)) {
                                        entity2 = (Entity)object.next();
                                        if (GameListener.lllIlIIIIl(entity2 instanceof Monster)) {
                                            ((Monster)entity2).setTarget((LivingEntity)object3);
                                        }
                                        "".length();
                                        if (-"  ".length() <= 0) continue;
                                        return;
                                    }
                                }
                                if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(object3) ? 1 : 0)) {
                                    object = ((Arena)object4).getMobFriends().get(object3).iterator();
                                    while (GameListener.lllIlIIIIl(object.hasNext() ? 1 : 0)) {
                                        entity2 = (Entity)object.next();
                                        if (GameListener.lllIlIIIIl(entity2 instanceof Monster)) {
                                            ((Monster)entity2).setTarget((LivingEntity)object5);
                                        }
                                        "".length();
                                        if ("   ".length() > -" ".length()) continue;
                                        return;
                                    }
                                }
                                ((HData)object2).getTagged().addPlayer((Player)object5);
                                ((HData)object7).getTagged().addPlayer((Player)object3);
                                if (GameListener.lllIlIIIIl(((Arena)object4).isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIlI(((HData)object2).getObject(DataType.TEAM)) && GameListener.llllIIIlII(GameListener.llllIIIIII(object3.getHealth(), entityDamageByEntityEvent.getFinalDamage())) && GameListener.lllIllllIl(((Team)(object = (Team)((HData)object2).getObject(DataType.TEAM))).getPlayers().size(), lIIlIlIlI[1]) && GameListener.lllIlIIIII(((Team)object).getPlayers().contains(object5) ? 1 : 0)) {
                                    ((Team)object).getTeamRevived().put(object3.getUniqueId(), new TeamRevive(this.plugin, (Player)object3, (Player)object5).spawn());
                                    "".length();
                                    if (GameListener.lllIlIIIIl(hData instanceof Monster)) {
                                        ((Monster)hData).setTarget(null);
                                    }
                                    entityDamageByEntityEvent.setCancelled(lIIlIlIlI[1]);
                                }
                            }
                            "".length();
                            if (" ".length() > "   ".length()) {
                                return;
                            }
                        } else {
                            int n = lIIlIlIlI[0];
                            if (GameListener.lllIlIIIIl(((Arena)object4).isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                object2 = (Team)((HData)object7).getObject(DataType.TEAM);
                                object = ((Team)object2).getPlayers().iterator();
                                while (GameListener.lllIlIIIIl(object.hasNext() ? 1 : 0)) {
                                    Player player = (Player)object.next();
                                    if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(player) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().get(player).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                                        n = lIIlIlIlI[1];
                                        "".length();
                                        if (((142 + 41 - 125 + 184 ^ 35 + 138 - 139 + 132) & ((0x7E ^ 0x69) & ~(0x4C ^ 0x5B) ^ (0xED ^ 0xB9) ^ -" ".length())) == 0) break;
                                        return;
                                    }
                                    "".length();
                                    if (((0x7E ^ 0x62) & ~(0x6B ^ 0x77)) < (0x67 ^ 0x63)) continue;
                                    return;
                                }
                            }
                            if (GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().containsKey(object5) ? 1 : 0) && GameListener.lllIlIIIIl(((Arena)object4).getMobFriends().get(object5).contains(entityDamageByEntityEvent.getEntity()) ? 1 : 0)) {
                                n = lIIlIlIlI[1];
                            }
                            entityDamageByEntityEvent.setCancelled(n != 0);
                        }
                    }
                }
            }
        }
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.HIGHEST)
    public void onRestart(GameRestartEvent gameRestartEvent) {
        Arena arena = gameRestartEvent.getArena();
        arena.setArenaState(ArenaState.LOADING);
        Iterator iterator = Bukkit.getWorld((String)arena.getName()).getPlayers().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            Player player = (Player)iterator.next();
            HData hData = this.plugin.getGameManager().getData(player);
            hData.resetGame();
            if (GameListener.lllIlIIIIl(this.plugin.getGameManager().isBungeemode() ? 1 : 0)) {
                this.plugin.getGameManager().connect(player, this.plugin.getSettings().getString(llIlllll[lIIlIlIlI[42]]));
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                player.teleport(this.plugin.getGameManager().getSpawn().clone());
                "".length();
            }
            hData.getInventoryData().load(player);
            "".length();
            if ("  ".length() == "  ".length()) continue;
            return;
        }
        BukkitScheduler bukkitScheduler = this.plugin.getServer().getScheduler();
        Arena arena2 = arena;
        arena2.getClass();
        "".length();
        bukkitScheduler.runTaskLater((Plugin)this.plugin, arena2::restart, 20L);
        "".length();
    }

    @EventHandler
    public void onTarget(EntityTargetEvent entityTargetEvent) {
        if (GameListener.lllIlIIIIl(entityTargetEvent.getTarget() instanceof Player) && GameListener.lllIlIIIIl(entityTargetEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[52]]) ? 1 : 0)) {
            Player player = Bukkit.getPlayer((String)((MetadataValue)entityTargetEvent.getEntity().getMetadata(llIlllll[lIIlIlIlI[53]]).get(lIIlIlIlI[0])).asString());
            HData hData = this.plugin.getGameManager().getData(player);
            Player player2 = (Player)entityTargetEvent.getTarget();
            Arena arena = (Arena)hData.getObject(DataType.ARENA);
            if (GameListener.lllIlIIIIl(arena.getSpectators().contains(player2) ? 1 : 0)) {
                entityTargetEvent.setCancelled(lIIlIlIlI[1]);
                entityTargetEvent.setTarget(null);
                return;
            }
            if (GameListener.lllIlllllI(player, player2)) {
                entityTargetEvent.setCancelled(lIIlIlIlI[1]);
                return;
            }
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0) && GameListener.lllIlIIIIl(((Team)hData.getObject(DataType.TEAM)).getPlayers().contains(player2) ? 1 : 0)) {
                entityTargetEvent.setCancelled(lIIlIlIlI[1]);
            }
        }
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
        Player player = playerCommandPreprocessEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (!GameListener.lllIlIIIlI(hData.getObject(DataType.ARENA)) || GameListener.lllIlIIIIl(player.getName().equals(llIlllll[lIIlIlIlI[57]]) ? 1 : 0)) {
            return;
        }
        String[] stringArray = playerCommandPreprocessEvent.getMessage().split(llIlllll[lIIlIlIlI[58]]);
        stringArray[GameListener.lIIlIlIlI[0]] = stringArray[lIIlIlIlI[0]].replace(llIlllll[lIIlIlIlI[59]], llIlllll[lIIlIlIlI[60]]);
        if (GameListener.lllIlIIIIl(this.plugin.getSettings().getStringList(llIlllll[lIIlIlIlI[61]]).contains(stringArray[lIIlIlIlI[0]]) ? 1 : 0)) {
            if (GameListener.lllIlIIIIl(playerCommandPreprocessEvent.isCancelled() ? 1 : 0)) {
                return;
            }
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[27]])));
            playerCommandPreprocessEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    private static int llllIllIlI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lllIIlllll(Object object) {
        return object == null;
    }

    @EventHandler
    public void EntityCombustByEntity(EntityCombustByEntityEvent entityCombustByEntityEvent) {
        if (GameListener.lllIlIIIIl(entityCombustByEntityEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[91]]) ? 1 : 0)) {
            entityCombustByEntityEvent.setCancelled(lIIlIlIlI[1]);
        }
        if (GameListener.lllIlIIIIl(entityCombustByEntityEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[92]]) ? 1 : 0)) {
            entityCombustByEntityEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    @EventHandler
    public void EntityCombust(EntityCombustEvent entityCombustEvent) {
        if (GameListener.lllIlIIIIl(entityCombustEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[87]]) ? 1 : 0)) {
            entityCombustEvent.setCancelled(lIIlIlIlI[1]);
        }
        if (GameListener.lllIlIIIIl(entityCombustEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[88]]) ? 1 : 0)) {
            entityCombustEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.HIGHEST)
    public void onWin(GameSoloWinEvent gameSoloWinEvent) {
        String string;
        com.axeelheaven.hskywars.custom.items.ItemBuilder[] itemBuilderArray;
        Player player = gameSoloWinEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = gameSoloWinEvent.getArena();
        if (GameListener.lllIlIIIlI(arena.getMatchEvent())) {
            arena.getMatchEvent().cancel(arena);
        }
        if (GameListener.lllIlIIIII(arena.isPrivateRoom() ? 1 : 0)) {
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                hData.addInteger(DataType.RANKED_WINS, lIIlIlIlI[1]);
                "".length();
                hData.addInteger(DataType.ELO, this.plugin.getRanks().getInt(llIlllll[lIIlIlIlI[31]]));
                "".length();
                "".length();
                if ("   ".length() > (61 + 19 - 75 + 160 ^ 57 + 136 - 85 + 53)) {
                    return;
                }
            } else {
                hData.addInteger(DataType.SOLO_WINS, lIIlIlIlI[1]);
                "".length();
            }
            hData.addDouble(DataType.EXPERIENCE, this.plugin.getSettings().getDouble(llIlllll[lIIlIlIlI[32]]));
            "".length();
            this.plugin.getUtil().executeCommands(player, llIlllll[lIIlIlIlI[33]]);
            hData.getEconomy().addCoins(this.plugin.getSettings().getInt(llIlllll[lIIlIlIlI[34]]) * this.plugin.getUtil().getPointsMultiplier(player));
            hData.stopTimePlayed(arena.getArenaType());
        }
        if (GameListener.lllIlIIIlI(hData.getString(DataType.WINEFFECT))) {
            this.plugin.getWinEffectManager().getWinEffect(hData.getString(DataType.WINEFFECT)).execute(player);
            "".length();
        }
        this.plugin.getNmsInterface().removeArrows(player);
        player.getInventory().clear();
        com.axeelheaven.hskywars.custom.items.ItemBuilder[] itemBuilderArray2 = new com.axeelheaven.hskywars.custom.items.ItemBuilder[lIIlIlIlI[2]];
        itemBuilderArray2[GameListener.lIIlIlIlI[0]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(llIlllll[lIIlIlIlI[35]]));
        itemBuilderArray2[GameListener.lIIlIlIlI[1]] = this.plugin.getItemManager().getDefaultItems().get(this.plugin.getItems().getString(llIlllll[lIIlIlIlI[36]]));
        Object object = itemBuilderArray = itemBuilderArray2;
        int n = ((com.axeelheaven.hskywars.custom.items.ItemBuilder[])object).length;
        int n2 = lIIlIlIlI[0];
        while (GameListener.lllIlIlIlI(n2, n)) {
            com.axeelheaven.hskywars.custom.items.ItemBuilder itemBuilder = object[n2];
            player.getInventory().setItem(itemBuilder.getSlot(), itemBuilder.getItem());
            ++n2;
            "".length();
            if ("   ".length() >= 0) continue;
            return;
        }
        arena.getArenaTask().setGeneralTask(this.plugin.getSettings().getInt(llIlllll[lIIlIlIlI[16]]));
        NMSInterface nMSInterface = this.plugin.getNmsInterface();
        String string2 = this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[37]]).replace(llIlllll[lIIlIlIlI[38]], player.getName());
        if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.SOLO) ? 1 : 0)) {
            string = this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[39]]);
            "".length();
            if (((0x65 ^ 0x58 ^ (0x27 ^ 0x38)) & (106 + 149 - 135 + 33 ^ 183 + 170 - 211 + 45 ^ -" ".length())) > "   ".length()) {
                return;
            }
        } else {
            string = this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[40]]);
        }
        nMSInterface.sendTitle(player, string2, string.replace(llIlllll[lIIlIlIlI[41]], player.getName()), lIIlIlIlI[5], lIIlIlIlI[27], lIIlIlIlI[10]);
        object = this.getTops(arena);
        arena.getCached().forEach(arg_0 -> this.lambda$onWin$4(player, (List)object, arena, arg_0));
    }

    @EventHandler
    public void onOpen(InventoryOpenEvent inventoryOpenEvent) {
        Player player = (Player)inventoryOpenEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (GameListener.lllIlIIIIl(inventoryOpenEvent.getInventory() instanceof EnchantingInventory)) {
            Dye dye = new Dye();
            dye.setColor(DyeColor.BLUE);
            ItemBuilder itemBuilder = new ItemBuilder(dye.toItemStack());
            itemBuilder.setAmount(lIIlIlIlI[3]);
            "".length();
            inventoryOpenEvent.getInventory().setItem(lIIlIlIlI[1], itemBuilder.build());
        }
    }

    private static boolean llllIIIlII(int n) {
        return n <= 0;
    }

    private List<String> getTops(Arena arena) {
        Object object;
        Object object2;
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        ValueComparator valueComparator = new ValueComparator(hashMap);
        TreeMap<String, Integer> treeMap = new TreeMap<String, Integer>(valueComparator);
        Iterator<Player> iterator = arena.getCached().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            object2 = iterator.next();
            if (GameListener.lllIIlllll(object2)) {
                "".length();
                if (-" ".length() < 0) continue;
                return null;
            }
            object = this.plugin.getGameManager().getData((Player)object2);
            if (GameListener.lllIlllIlI(((HData)object).getInteger(DataType.GAME_KILLS))) {
                hashMap.put(object2.getName(), ((HData)object).getInteger(DataType.GAME_KILLS));
                "".length();
            }
            "".length();
            if (-"   ".length() < 0) continue;
            return null;
        }
        treeMap.putAll(hashMap);
        int n = lIIlIlIlI[0];
        String[] stringArray = new String[lIIlIlIlI[3]];
        stringArray[GameListener.lIIlIlIlI[0]] = llIlllll[lIIlIlIlI[46]];
        stringArray[GameListener.lIIlIlIlI[1]] = llIlllll[lIIlIlIlI[47]];
        stringArray[GameListener.lIIlIlIlI[2]] = llIlllll[lIIlIlIlI[48]];
        object2 = Arrays.asList(stringArray);
        object = treeMap.keySet().iterator();
        while (GameListener.lllIlIIIIl(object.hasNext() ? 1 : 0)) {
            String string = (String)object.next();
            if (GameListener.lllIllllIl(n, lIIlIlIlI[2])) {
                "".length();
                if (" ".length() > 0) break;
                return null;
            }
            object2.set(n, String.valueOf(new StringBuilder().append(string).append(llIlllll[lIIlIlIlI[49]]).append(treeMap.ceilingEntry(string).getValue())));
            "".length();
            ++n;
            "".length();
            if ("  ".length() >= "  ".length()) continue;
            return null;
        }
        return object2;
    }

    private static int lllllIlIIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    @EventHandler(ignoreCancelled=true)
    public void onWorldChange(PlayerChangedWorldEvent playerChangedWorldEvent) {
        Player player;
        if (GameListener.lllIlIIIII(this.plugin.getSettings().getBoolean(llIlllll[lIIlIlIlI[76]]) ? 1 : 0)) {
            return;
        }
        Player player2 = playerChangedWorldEvent.getPlayer();
        World world = player2.getWorld();
        World world2 = playerChangedWorldEvent.getFrom();
        Iterator iterator = world.getPlayers().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            player = (Player)iterator.next();
            player.showPlayer(player2);
            player2.showPlayer(player);
            "".length();
            if (((0x17 ^ 2) & ~(0x63 ^ 0x76)) < "   ".length()) continue;
            return;
        }
        iterator = world2.getPlayers().iterator();
        while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
            player = (Player)iterator.next();
            player.hidePlayer(player2);
            player2.hidePlayer(player);
            "".length();
            if (" ".length() == " ".length()) continue;
            return;
        }
    }

    private static void lIlllIIlll() {
        llIlllll = new String[lIIlIlIlI[157]];
        GameListener.llIlllll[GameListener.lIIlIlIlI[0]] = GameListener.lIIlIIlIll("JCguEwU5KSoP", "mfxVK");
        GameListener.llIlllll[GameListener.lIIlIlIlI[1]] = GameListener.lIIlIIllIl("7ftaYoubrXg=", "ZFOfJ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[2]] = GameListener.lIIlIIlIll("MBwRHCgtHhZGJC8WSxgkMSYBDSA3EQ==", "CyehA");
        GameListener.llIlllll[GameListener.lIIlIlIlI[3]] = GameListener.lIIlIIlIll("MjUrCw==", "VPJog");
        GameListener.llIlllll[GameListener.lIIlIlIlI[4]] = GameListener.lIIlIIlIll("IjkxAywhCSsILCY/NgorfCY9Hwc2MzkZMA==", "RVXmX");
        GameListener.llIlllll[GameListener.lIIlIlIlI[5]] = GameListener.lIIlIIllll("MIOB1xlv+AhvDkwDPLRXrCDZC/ERcJS3", "oaoqm");
        GameListener.llIlllll[GameListener.lIIlIlIlI[6]] = GameListener.lIIlIIllIl("yk3R7LI9wa3bzJS5jqf2uV4BDLYmdwCR", "VNQOd");
        GameListener.llIlllll[GameListener.lIIlIlIlI[7]] = GameListener.lIIlIIllll("Cjfv/BE06oQ=", "AexrJ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[8]] = GameListener.lIIlIIllIl("TFcHxxtWkzqol6WWFngMw/t4AQsbIAmKyuHs1b4JCAk=", "fLkKW");
        GameListener.llIlllll[GameListener.lIIlIlIlI[9]] = GameListener.lIIlIIllIl("1vt2pYFGK6uYCof9gTj+oWvQSI+mBlaQ", "HKfAS");
        GameListener.llIlllll[GameListener.lIIlIlIlI[11]] = GameListener.lIIlIIllIl("HK0HQfoqn050AY0OKEGZSYBukrsUzkwNnNZOjFbC2bM=", "AyNfl");
        GameListener.llIlllll[GameListener.lIIlIlIlI[12]] = GameListener.lIIlIIllll("fL55k85E7Vyp9Xa1FMCipDAZaMeGswsg", "kIIos");
        GameListener.llIlllll[GameListener.lIIlIlIlI[13]] = GameListener.lIIlIIlIll("VB8kMR83Di05HwEFICQXDFU=", "hkAPr");
        GameListener.llIlllll[GameListener.lIIlIlIlI[14]] = GameListener.lIIlIIllll("g7EgHf2XJwUIAtJj5MtiQ3boCX8xkzmG", "zhkwt");
        GameListener.llIlllll[GameListener.lIIlIlIlI[15]] = GameListener.lIIlIIlIll("PxoCAh04XRIHHWUAAwwMIgcaCw==", "Ksvnx");
        GameListener.llIlllll[GameListener.lIIlIlIlI[17]] = GameListener.lIIlIIllll("Q3Gbs9K3dcVgckhnxyqJqA==", "FgKYd");
        GameListener.llIlllll[GameListener.lIIlIlIlI[18]] = GameListener.lIIlIIlIll("Ex8bCxYQLwEAFhcZHAIRTQAXFz0UGRw=", "cpreb");
        GameListener.llIlllll[GameListener.lIIlIlIlI[19]] = GameListener.lIIlIIllIl("JuJrXKGqkhLOsmwR2GHGZsBz7Q8eOd0D", "prLfK");
        GameListener.llIlllll[GameListener.lIIlIlIlI[20]] = GameListener.lIIlIIllll("j+mJMvS60Wg=", "Pwggj");
        GameListener.llIlllll[GameListener.lIIlIlIlI[21]] = GameListener.lIIlIIllll("2iFjYX7NqdE=", "SvrkT");
        GameListener.llIlllll[GameListener.lIIlIlIlI[10]] = GameListener.lIIlIIlIll("GwsBHAocTAIZAUEWHAQDCj0CGQEBBwc=", "obupo");
        GameListener.llIlllll[GameListener.lIIlIlIlI[22]] = GameListener.lIIlIIlIll("ZAIdOB09B0o=", "XutVs");
        GameListener.llIlllll[GameListener.lIIlIlIlI[23]] = GameListener.lIIlIIllIl("XdxGeyBMtTaShu2RkTxT6xrhnbq65aia", "ZEcnj");
        GameListener.llIlllll[GameListener.lIIlIlIlI[24]] = GameListener.lIIlIIllll("8DFvlTGchek=", "epNhX");
        GameListener.llIlllll[GameListener.lIIlIlIlI[25]] = GameListener.lIIlIIllll("GW4stVyIaacjX0hvULJSCo4x5lYrpPsNHxiqsLrOvY4=", "dfxvH");
        GameListener.llIlllll[GameListener.lIIlIlIlI[26]] = GameListener.lIIlIIllIl("ZTB32wXz/ujYNzVzdOMtHA==", "ulptZ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[28]] = GameListener.lIIlIIllll("mn+E+xNzn21ljKVsHyjwnDCJTpTJNLMMd9LnxI0bFdE=", "OHGQm");
        GameListener.llIlllll[GameListener.lIIlIlIlI[29]] = GameListener.lIIlIIlIll("ABINAzU2Ag0IJxwKHEAqDAceCw==", "ifhnF");
        GameListener.llIlllll[GameListener.lIIlIlIlI[30]] = GameListener.lIIlIIllll("pvYdAJKJBEuF4+pi234EqdITGb6I4DyHHIxwL7PghGA=", "pdtyI");
        GameListener.llIlllll[GameListener.lIIlIlIlI[31]] = GameListener.lIIlIIlIll("HA45Ax0BDD5ZEQMEYwcRHTQ6Hho=", "okMwt");
        GameListener.llIlllll[GameListener.lIIlIlIlI[32]] = GameListener.lIIlIIllll("IZ9zBzxgNZUDjeNaCBZqCrMzMZjCjHue", "fFlBU");
        GameListener.llIlllll[GameListener.lIIlIlIlI[33]] = GameListener.lIIlIIllIl("xZVGSMaHMx8=", "gXMBr");
        GameListener.llIlllll[GameListener.lIIlIlIlI[34]] = GameListener.lIIlIIlIll("CSsgBA0KGzoPDQ0tJw0KVzQsGCYOLSc=", "yDIjy");
        GameListener.llIlllll[GameListener.lIIlIlIlI[35]] = GameListener.lIIlIIllIl("HFntjMDyXa9/Mh4yB7MBtBisDRSQCdzOHBuGkJH0Sxs=", "ygKJu");
        GameListener.llIlllll[GameListener.lIIlIlIlI[36]] = GameListener.lIIlIIlIll("CDsiBCQ+KyIPNhQjM0c7BC4xDA==", "aOGiW");
        GameListener.llIlllll[GameListener.lIIlIlIlI[16]] = GameListener.lIIlIIllll("Z9FBPSOBiMhpJQ9v/mh6Giu1ofVmgFcFTgWChEGbC0c=", "jAQBx");
        GameListener.llIlllll[GameListener.lIIlIlIlI[37]] = GameListener.lIIlIIllIl("gbUy8Qh/k7x97ZdAeVzjHu7b3DtqSIZb", "HrKjL");
        GameListener.llIlllll[GameListener.lIIlIlIlI[38]] = GameListener.lIIlIIllIl("rLDjeT6YbXkJkpYsOGMJ7A==", "cSbQx");
        GameListener.llIlllll[GameListener.lIIlIlIlI[39]] = GameListener.lIIlIIllIl("jIQEuqRA/KS94sio8lEITMRDCBfL+DigdgzK4VdavYs=", "tOoMx");
        GameListener.llIlllll[GameListener.lIIlIlIlI[40]] = GameListener.lIIlIIllIl("x6WMl0Zij65E5swib1hE3/RG0ti4GX9F1TdUxhkxBIg=", "KLehI");
        GameListener.llIlllll[GameListener.lIIlIlIlI[41]] = GameListener.lIIlIIllIl("N0FWlU1tk05wtE/8ABf3Bg==", "eMMAh");
        GameListener.llIlllll[GameListener.lIIlIlIlI[42]] = GameListener.lIIlIIlIll("ExEKEBwUCQsTHF8ICxUbCA==", "qddwy");
        GameListener.llIlllll[GameListener.lIIlIlIlI[43]] = GameListener.lIIlIIllll("Sj0Ax9Vgq351VSmaFvekQN9TWWsjdLAh", "VLHQg");
        GameListener.llIlllll[GameListener.lIIlIlIlI[44]] = GameListener.lIIlIIllIl("x3YCGALA7sEXk4cw4FZmLQ==", "VCIrw");
        GameListener.llIlllll[GameListener.lIIlIlIlI[46]] = GameListener.lIIlIIllIl("RasiKcT83N0=", "IgWlG");
        GameListener.llIlllll[GameListener.lIIlIlIlI[47]] = GameListener.lIIlIIlIll("PjkvC1Jg", "PVAnh");
        GameListener.llIlllll[GameListener.lIIlIlIlI[48]] = GameListener.lIIlIIllIl("mnH2q5NXb10=", "CDGag");
        GameListener.llIlllll[GameListener.lIIlIlIlI[49]] = GameListener.lIIlIIlIll("Xw==", "eTaMh");
        GameListener.llIlllll[GameListener.lIIlIlIlI[50]] = GameListener.lIIlIIlIll("KhUHPA0w", "bZPrH");
        GameListener.llIlllll[GameListener.lIIlIlIlI[51]] = GameListener.lIIlIIllll("sWkj+oLCnEo=", "dvImq");
        GameListener.llIlllll[GameListener.lIIlIlIlI[52]] = GameListener.lIIlIIllll("SI3JjvNQ0Xc=", "GpYiB");
        GameListener.llIlllll[GameListener.lIIlIlIlI[53]] = GameListener.lIIlIIllIl("lhJeobQJyfI=", "EeAiz");
        GameListener.llIlllll[GameListener.lIIlIlIlI[54]] = GameListener.lIIlIIlIll("GhE9PhsTECU4DhMOOigC", "RBvgL");
        GameListener.llIlllll[GameListener.lIIlIlIlI[55]] = GameListener.lIIlIIllll("P3WY3KKjYCvUGvh7WtN1Mg==", "FIebT");
        GameListener.llIlllll[GameListener.lIIlIlIlI[56]] = GameListener.lIIlIIlIll("HDY4HSMVNyAbNhUpPws6", "TesDt");
        GameListener.llIlllll[GameListener.lIIlIlIlI[57]] = GameListener.lIIlIIllIl("gtFsjxRADgc9vyCDoicvEA==", "wRFPi");
        GameListener.llIlllll[GameListener.lIIlIlIlI[58]] = GameListener.lIIlIIllll("AKUZVP6omgc=", "HnsCr");
        GameListener.llIlllll[GameListener.lIIlIlIlI[59]] = GameListener.lIIlIIllll("Cp5Iq0WHAkM=", "JnwfF");
        GameListener.llIlllll[GameListener.lIIlIlIlI[60]] = GameListener.lIIlIIlIll("", "TypFW");
        GameListener.llIlllll[GameListener.lIIlIlIlI[61]] = GameListener.lIIlIIllll("sjVkJkzTbN4NUWcaP33PKN1WaTorXhLmn6QFloUHXss=", "mCqbI");
        GameListener.llIlllll[GameListener.lIIlIlIlI[27]] = GameListener.lIIlIIllIl("+qXFa/85uaQfanoS+IgzbtE0ucpuol7kcrzNOf46mzY=", "BIGEL");
        GameListener.llIlllll[GameListener.lIIlIlIlI[62]] = GameListener.lIIlIIlIll("MhkiAxUs", "bVvJZ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[63]] = GameListener.lIIlIIlIll("Oh4GGTo2CwAJ", "iNGNt");
        GameListener.llIlllll[GameListener.lIIlIlIlI[64]] = GameListener.lIIlIIllIl("2p8U4v0tUCAUSU4nNE9a9Q==", "PdmfU");
        GameListener.llIlllll[GameListener.lIIlIlIlI[65]] = GameListener.lIIlIIllIl("LFq6S0cDmiY=", "Bwreq");
        GameListener.llIlllll[GameListener.lIIlIlIlI[66]] = GameListener.lIIlIIllll("h5I0vQRYKLPB4e3gjTjO+g==", "litjU");
        GameListener.llIlllll[GameListener.lIIlIlIlI[67]] = GameListener.lIIlIIlIll("FhkEORUJHQEvCg==", "FPCfO");
        GameListener.llIlllll[GameListener.lIIlIlIlI[68]] = GameListener.lIIlIIllll("QCPa9fvO0YFDI6mSWnjCMb0C0Ip03ynC", "KNqfs");
        GameListener.llIlllll[GameListener.lIIlIlIlI[69]] = GameListener.lIIlIIllll("trpnioLsuN0=", "gCPfZ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[70]] = GameListener.lIIlIIlIll("GwMFAhUB", "SLRLP");
        GameListener.llIlllll[GameListener.lIIlIlIlI[71]] = GameListener.lIIlIIllIl("obfuTT9VFXo=", "vHseG");
        GameListener.llIlllll[GameListener.lIIlIlIlI[72]] = GameListener.lIIlIIlIll("IDUCMCovCRQ4N281GTQ1ICUFBjEzNxUyIDM=", "AVvYE");
        GameListener.llIlllll[GameListener.lIIlIlIlI[73]] = GameListener.lIIlIIllll("9BZsH29I0WOqu3Os96+CIQ==", "wOUDk");
        GameListener.llIlllll[GameListener.lIIlIlIlI[74]] = GameListener.lIIlIIlIll("fQUXNyN/", "AkvZF");
        GameListener.llIlllll[GameListener.lIIlIlIlI[75]] = GameListener.lIIlIIlIll("ADUTLAMdNxR2GhYiOC8FATwDBx4SMg==", "sPgXj");
        GameListener.llIlllll[GameListener.lIIlIlIlI[76]] = GameListener.lIIlIIllIl("nwvMU8itmFVVNxuDKPSmNJX9iYkEjTrA", "orqcv");
        GameListener.llIlllll[GameListener.lIIlIlIlI[77]] = GameListener.lIIlIIllll("GqRYFQybQ/oAIRjJWiUSqW9D6SvSxU67", "xrbJk");
        GameListener.llIlllll[GameListener.lIIlIlIlI[78]] = GameListener.lIIlIIlIll("ATcUCzsLNxRWKgkgChEpHzsIFilCJgYUMQ==", "lRgxZ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[79]] = GameListener.lIIlIIlIll("JRwXHzgBFiQZPgcW", "ksGmW");
        GameListener.llIlllll[GameListener.lIIlIlIlI[81]] = GameListener.lIIlIIllIl("GqlLNX86GZjTbvrfrJDTOw==", "LBCuk");
        GameListener.llIlllll[GameListener.lIIlIlIlI[82]] = GameListener.lIIlIIllll("JpluwT7xqtDFTIEym3rWag==", "VuGem");
        GameListener.llIlllll[GameListener.lIIlIlIlI[83]] = GameListener.lIIlIIlIll("LwkCETM1CBoZ", "gZUNr");
        GameListener.llIlllll[GameListener.lIIlIlIlI[84]] = GameListener.lIIlIIllll("05HnNR0juBWYDSYQXvwZZA==", "AAkIK");
        GameListener.llIlllll[GameListener.lIIlIlIlI[85]] = GameListener.lIIlIIllll("yxYnT0rz+DtyCTGCH4+QDQ==", "mGoyd");
        GameListener.llIlllll[GameListener.lIIlIlIlI[86]] = GameListener.lIIlIIllll("pI/26uCOJdwDRf8/+H6RAw==", "gVEhw");
        GameListener.llIlllll[GameListener.lIIlIlIlI[87]] = GameListener.lIIlIIlIll("PRQpCgI0FTEMFzQLLhwb", "uGbSU");
        GameListener.llIlllll[GameListener.lIIlIlIlI[88]] = GameListener.lIIlIIllll("oemrjAwzNBk=", "jEIuD");
        GameListener.llIlllll[GameListener.lIIlIlIlI[89]] = GameListener.lIIlIIllll("mpS33i9u0fn9gMTUMfYdqQ==", "kVtgv");
        GameListener.llIlllll[GameListener.lIIlIlIlI[90]] = GameListener.lIIlIIlIll("MR0EOQ0r", "yRSwH");
        GameListener.llIlllll[GameListener.lIIlIlIlI[91]] = GameListener.lIIlIIlIll("ByolKQEOKz0vFA41Ij8Y", "OynpV");
        GameListener.llIlllll[GameListener.lIIlIlIlI[92]] = GameListener.lIIlIIlIll("HhkhDSAE", "VVvCe");
        GameListener.llIlllll[GameListener.lIIlIlIlI[93]] = GameListener.lIIlIIllIl("Wm8rfsapEIJKJK7hJRIOdg==", "TxLhn");
        GameListener.llIlllll[GameListener.lIIlIlIlI[94]] = GameListener.lIIlIIllll("2PUtg2yPWTTrKWuYIOamKw==", "lKeUX");
        GameListener.llIlllll[GameListener.lIIlIlIlI[95]] = GameListener.lIIlIIlIll("FysFIxIBHQImBA==", "eJkHw");
        GameListener.llIlllll[GameListener.lIIlIlIlI[96]] = GameListener.lIIlIIllll("1jrFkxKFAAYSyDermOhz4JvTfPRLJB3h", "MEMer");
        GameListener.llIlllll[GameListener.lIIlIlIlI[97]] = GameListener.lIIlIIllll("CBECC30reZQ=", "hZnrm");
        GameListener.llIlllll[GameListener.lIIlIlIlI[98]] = GameListener.lIIlIIllIl("IOrsZ4ak9LA=", "nQOuu");
        GameListener.llIlllll[GameListener.lIIlIlIlI[99]] = GameListener.lIIlIIlIll("MwoBPjQ+AQ==", "pELsu");
        GameListener.llIlllll[GameListener.lIIlIlIlI[100]] = GameListener.lIIlIIllll("Q8dDWjYVqto=", "MOrcK");
        GameListener.llIlllll[GameListener.lIIlIlIlI[101]] = GameListener.lIIlIIlIll("GzklBygNEyIAIRo=", "iXKlM");
        GameListener.llIlllll[GameListener.lIIlIlIlI[102]] = GameListener.lIIlIIlIll("GjYhPy8HNCZlNAwkNDkiGn0+IioFIA==", "iSUKF");
        GameListener.llIlllll[GameListener.lIIlIlIlI[103]] = GameListener.lIIlIIllIl("cS1WpIrpBc0=", "lGAbJ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[104]] = GameListener.lIIlIIllll("Ydz2LE1iGI0=", "wQILo");
        GameListener.llIlllll[GameListener.lIIlIlIlI[105]] = GameListener.lIIlIIllIl("iC9kf/tIB5g=", "qHiEP");
        GameListener.llIlllll[GameListener.lIIlIlIlI[106]] = GameListener.lIIlIIlIll("Vh4NCzBU", "jplfU");
        GameListener.llIlllll[GameListener.lIIlIlIlI[107]] = GameListener.lIIlIIllll("fjrboFREHEImU7ek/ZTyZUZ6a9VZQt8Y", "oauaV");
        GameListener.llIlllll[GameListener.lIIlIlIlI[108]] = GameListener.lIIlIIlIll("cCQbETgnORgNAj5u", "LPtag");
        GameListener.llIlllll[GameListener.lIIlIlIlI[109]] = GameListener.lIIlIIlIll("HQ0qDA==", "sbDiF");
        GameListener.llIlllll[GameListener.lIIlIlIlI[110]] = GameListener.lIIlIIllll("w3BVWwVHYbN01Tek+O3Hkw==", "SWXBc");
        GameListener.llIlllll[GameListener.lIIlIlIlI[111]] = GameListener.lIIlIIllll("WyJF5tJ6Trc=", "iCjjv");
        GameListener.llIlllll[GameListener.lIIlIlIlI[112]] = GameListener.lIIlIIllll("sM0mhFDrnM6s4e+olmB7A0g8BeJn1dus", "PNAKh");
        GameListener.llIlllll[GameListener.lIIlIlIlI[113]] = GameListener.lIIlIIllIl("W4jEvgh68ng=", "XOHVu");
        GameListener.llIlllll[GameListener.lIIlIlIlI[114]] = GameListener.lIIlIIllIl("Fu4Y1snsck4=", "ChtlB");
        GameListener.llIlllll[GameListener.lIIlIlIlI[115]] = GameListener.lIIlIIllll("7bJdYiYodrG/aN0aIuTwxGu8ezaWXGl1", "RTwtH");
        GameListener.llIlllll[GameListener.lIIlIlIlI[116]] = GameListener.lIIlIIllll("7yr+TCe1bzs=", "oxcUa");
        GameListener.llIlllll[GameListener.lIIlIlIlI[117]] = GameListener.lIIlIIllIl("N1RB97vAsxE=", "ujPhj");
        GameListener.llIlllll[GameListener.lIIlIlIlI[118]] = GameListener.lIIlIIlIll("CTQ/JQwDND94Gg0/", "dQLVm");
        GameListener.llIlllll[GameListener.lIIlIlIlI[119]] = GameListener.lIIlIIlIll("VT4/AT0MO2g=", "iIVoS");
        GameListener.llIlllll[GameListener.lIIlIlIlI[120]] = GameListener.lIIlIIllll("8JumV6hRfmM=", "kiphq");
        GameListener.llIlllll[GameListener.lIIlIlIlI[121]] = GameListener.lIIlIIllll("rBhx+D0Fy60=", "byebZ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[122]] = GameListener.lIIlIIlIll("XyUcKw4GOVh4", "cKiFl");
        GameListener.llIlllll[GameListener.lIIlIlIlI[123]] = GameListener.lIIlIIlIll("XA==", "fBMWP");
        GameListener.llIlllll[GameListener.lIIlIlIlI[124]] = GameListener.lIIlIIllIl("kGVJphgZFWo=", "fGvUR");
        GameListener.llIlllll[GameListener.lIIlIlIlI[125]] = GameListener.lIIlIIllll("x5GSv8ZnSRY=", "rIWpU");
        GameListener.llIlllll[GameListener.lIIlIlIlI[126]] = GameListener.lIIlIIlIll("aBk8ChcxBXtZ", "TwIgu");
        GameListener.llIlllll[GameListener.lIIlIlIlI[127]] = GameListener.lIIlIIllll("AGn75fMOuWA=", "LmSZz");
        GameListener.llIlllll[GameListener.lIIlIlIlI[128]] = GameListener.lIIlIIllIl("Aq6vS/yfLUU=", "xpcvm");
        GameListener.llIlllll[GameListener.lIIlIlIlI[129]] = GameListener.lIIlIIllIl("xGb3ep0MgV8=", "IJLsQ");
        GameListener.llIlllll[GameListener.lIIlIlIlI[130]] = GameListener.lIIlIIlIll("ZAEhBiw9HWdV", "XoTkN");
        GameListener.llIlllll[GameListener.lIIlIlIlI[131]] = GameListener.lIIlIIlIll("fg==", "DlGXl");
        GameListener.llIlllll[GameListener.lIIlIlIlI[132]] = GameListener.lIIlIIlIll("MDwEBC43ewcBJWohGRwnIQoVHi42LB8GLg==", "DUphK");
        GameListener.llIlllll[GameListener.lIIlIlIlI[133]] = GameListener.lIIlIIllIl("q3qtSxH2m3NFByZMVMH4VQ==", "PwhGk");
        GameListener.llIlllll[GameListener.lIIlIlIlI[134]] = GameListener.lIIlIIlIll("NiwWCiMxaxUPKGw2FwQyKzEOAxkxKg4J", "BEbfF");
        GameListener.llIlllll[GameListener.lIIlIlIlI[135]] = GameListener.lIIlIIllll("qUiBzYXz+8KPqCBflaiGgqde6WGIh62q5zfi2F2qVv4=", "yBuER");
        GameListener.llIlllll[GameListener.lIIlIlIlI[136]] = GameListener.lIIlIIllIl("3wxfBnOil1UgFVrckhihLg==", "BzmRf");
        GameListener.llIlllll[GameListener.lIIlIlIlI[137]] = GameListener.lIIlIIlIll("FCwxGTIeLDFEJBAn", "yIBjS");
        GameListener.llIlllll[GameListener.lIIlIlIlI[138]] = GameListener.lIIlIIllIl("uCyzYVZaS5fHc33apMACsA==", "crRTS");
        GameListener.llIlllll[GameListener.lIIlIlIlI[139]] = GameListener.lIIlIIlIll("USQcKn9T", "mPsZN");
        GameListener.llIlllll[GameListener.lIIlIlIlI[140]] = GameListener.lIIlIIllll("RyNpty2Gzzo=", "HemLY");
        GameListener.llIlllll[GameListener.lIIlIlIlI[141]] = GameListener.lIIlIIllIl("LsWfB6fPIe3B0JEX2i23hg==", "zflTi");
        GameListener.llIlllll[GameListener.lIIlIlIlI[142]] = GameListener.lIIlIIllIl("eD2trcCiKXY=", "ddBzt");
        GameListener.llIlllll[GameListener.lIIlIlIlI[143]] = GameListener.lIIlIIllll("ZkFVf6uR8DM=", "JniZk");
        GameListener.llIlllll[GameListener.lIIlIlIlI[144]] = GameListener.lIIlIIllll("bb+2PJxtkh0=", "HWozS");
        GameListener.llIlllll[GameListener.lIIlIlIlI[145]] = GameListener.lIIlIIlIll("VDoCCicNJkVZ", "hTwgE");
        GameListener.llIlllll[GameListener.lIIlIlIlI[146]] = GameListener.lIIlIIllIl("W0j6Lg3Fdkw=", "smZLn");
        GameListener.llIlllll[GameListener.lIIlIlIlI[147]] = GameListener.lIIlIIlIll("fhU4AXx8", "BaWqO");
        GameListener.llIlllll[GameListener.lIIlIlIlI[148]] = GameListener.lIIlIIllIl("ErgKf0BOu4w=", "nzLeC");
        GameListener.llIlllll[GameListener.lIIlIlIlI[149]] = GameListener.lIIlIIllll("qFoXIJsPRHozEG8SalT13A==", "rNYUv");
        GameListener.llIlllll[GameListener.lIIlIlIlI[150]] = GameListener.lIIlIIllIl("Gkfg5W/PbQM=", "yUTRE");
        GameListener.llIlllll[GameListener.lIIlIlIlI[151]] = GameListener.lIIlIIllIl("FuE04bLLDvsLpGiJHCPMCgcGN3Zmpq5FO/dEUJ2y/2M=", "xMQFp");
        GameListener.llIlllll[GameListener.lIIlIlIlI[152]] = GameListener.lIIlIIllIl("HKFEic7yCvBE+fUEhZ3ffQ==", "auxNI");
        GameListener.llIlllll[GameListener.lIIlIlIlI[153]] = GameListener.lIIlIIlIll("JAgROQAjTxI8C34SEDcRORUJMDokBAQ4", "PaeUe");
        GameListener.llIlllll[GameListener.lIIlIlIlI[154]] = GameListener.lIIlIIllIl("Mc8mGPD52IB9az5UB+V3Zg==", "ORiKD");
        GameListener.llIlllll[GameListener.lIIlIlIlI[155]] = GameListener.lIIlIIllIl("W/IQE7Jl0GE=", "RPBNC");
        GameListener.llIlllll[GameListener.lIIlIlIlI[156]] = GameListener.lIIlIIllIl("qvQWiCcxKrPWB2jUK7aIGg==", "GZCWl");
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.HIGHEST)
    public void GameUpdateLevel(GameUpdateLevelEvent gameUpdateLevelEvent) {
        Player player = gameUpdateLevelEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        this.plugin.getRewardManager().rewardLevel(player);
        player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[43]]).replace(llIlllll[lIIlIlIlI[44]], String.valueOf(hData.getInteger(DataType.LEVEL)))));
        this.plugin.getUtil().instantFirework(FireworkEffect.builder().with(FireworkEffect.Type.BURST).withColor(Color.fromRGB((int)lIIlIlIlI[45])).withFade(Color.BLACK).build(), player.getLocation());
    }

    @EventHandler(ignoreCancelled=true, priority=EventPriority.HIGHEST)
    public void GameAddElo(GameEloChangeEvent gameEloChangeEvent) {
        Player player = gameEloChangeEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        Rank rank = this.plugin.getRankManager().getRank(player);
        Rank rank2 = this.plugin.getRankManager().getRank(hData.getString(DataType.ELO_RANK));
        if (GameListener.lllIIlllll(rank2)) {
            rank2 = this.plugin.getRankManager().getDefaultRank();
            hData.setString(DataType.ELO_RANK, rank2.getName());
            "".length();
        }
        if (GameListener.lllIlIIIII(rank2.getName().equalsIgnoreCase(rank.getName()) ? 1 : 0)) {
            hData.setString(DataType.ELO_RANK, rank.getName());
            "".length();
            if (GameListener.lllIlIlIlI(rank.getPosition(), rank2.getPosition())) {
                player.getWorld().getPlayers().forEach(player2 -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player2);
                    player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[115]]).replace(llIlllll[lIIlIlIlI[116]], rank.getPrefix()).replace(llIlllll[lIIlIlIlI[117]], player.getName())));
                });
                "".length();
                if (" ".length() >= "  ".length()) {
                    return;
                }
            } else {
                player.getWorld().getPlayers().forEach(player2 -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player2);
                    player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlllll[lIIlIlIlI[112]]).replace(llIlllll[lIIlIlIlI[113]], rank.getPrefix()).replace(llIlllll[lIIlIlIlI[114]], player.getName())));
                });
            }
            this.plugin.getUtil().instantFirework(FireworkEffect.builder().with(FireworkEffect.Type.BURST).withColor(Color.fromRGB((int)lIIlIlIlI[45])).withFade(Color.BLACK).build(), player.getLocation());
            this.plugin.getServer().getPluginManager().callEvent((Event)new GameRankUpdateEvent(player));
        }
    }

    @EventHandler
    public void EntityCombustByBlock(EntityCombustByBlockEvent entityCombustByBlockEvent) {
        if (GameListener.lllIlIIIIl(entityCombustByBlockEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[89]]) ? 1 : 0)) {
            entityCombustByBlockEvent.setCancelled(lIIlIlIlI[1]);
        }
        if (GameListener.lllIlIIIIl(entityCombustByBlockEvent.getEntity().hasMetadata(llIlllll[lIIlIlIlI[90]]) ? 1 : 0)) {
            entityCombustByBlockEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent blockBreakEvent) {
        Player player = blockBreakEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        Block block = blockBreakEvent.getBlock();
        if (!GameListener.lllIlIIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) || GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.END) ? 1 : 0)) {
            Object object;
            Object object2 = this.plugin.getBalloonManager().getData().values().iterator();
            while (GameListener.lllIlIIIIl(object2.hasNext() ? 1 : 0)) {
                object = object2.next();
                if (GameListener.lllIlIIIIl(((BalloonData)object).getBlocks().contains(block) ? 1 : 0)) {
                    blockBreakEvent.setCancelled(lIIlIlIlI[1]);
                    "".length();
                    if (-" ".length() <= 0) break;
                    return;
                }
                "".length();
                if (null == null) continue;
                return;
            }
            if ((!GameListener.lllIlIIIII(block.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) || GameListener.lllIlIIIIl(block.getType().equals((Object)XMaterial.TRAPPED_CHEST.parseMaterial()) ? 1 : 0)) && GameListener.lllIlIIIII(arena.getPlacedChest().contains(block.getLocation()) ? 1 : 0)) {
                object2 = block.getLocation();
                if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                    if (GameListener.lllIlIIIIl(arena.getArenaChests().containsKey(object2) ? 1 : 0) && GameListener.lllIlIIIIl(((ChestGame)(object = arena.getArenaChests().get(object2))).isOpened() ? 1 : 0)) {
                        ((ChestGame)object).open(lIIlIlIlI[1]);
                        "".length();
                    }
                    blockBreakEvent.setCancelled(lIIlIlIlI[1]);
                    "".length();
                    if ("  ".length() <= " ".length()) {
                        return;
                    }
                } else if (GameListener.lllIlIIIII(arena.getArenaChests().containsKey(object2) ? 1 : 0)) {
                    arena.getArenaChests().put((Location)object2, new ChestGame(this.plugin, arena, (Location)object2).refill().delete());
                    "".length();
                    "".length();
                    if (" ".length() < 0) {
                        return;
                    }
                } else {
                    arena.getArenaChests().get(object2).delete();
                    "".length();
                }
            }
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                hData.addInteger(DataType.RANKED_BLOCKS_BROKEN, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (" ".length() < 0) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                hData.addInteger(DataType.TEAM_BLOCKS_BROKEN, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (-" ".length() == " ".length()) {
                    return;
                }
            } else {
                hData.addInteger(DataType.SOLO_BLOCKS_BROKEN, lIIlIlIlI[1]);
                "".length();
            }
            if (GameListener.lllIlIIIIl(this.plugin.getPerkManager().hasPerk(player, PerkType.INSTANT_SMELTING) ? 1 : 0)) {
                object2 = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK));
                if (GameListener.lllIlIIIIl(((Perk)object2).getArenaTypes().contains((Object)arena.getArenaType()) ? 1 : 0)) {
                    object = ((Perk)object2).getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.INSTANT_SMELTING.name())));
                    if (GameListener.lllIlIIllI(GameListener.lllllIlIIl(Math.random() * 100.0, ((PerkLevel)object).getPercent()))) {
                        switch (1.$SwitchMap$org$bukkit$Material[block.getType().ordinal()]) {
                            case 1: {
                                block.getLocation().getWorld().dropItem(block.getLocation(), XMaterial.IRON_INGOT.parseItem());
                                "".length();
                                block.setType(XMaterial.AIR.parseMaterial());
                                "".length();
                                if (-"  ".length() <= 0) break;
                                return;
                            }
                            case 2: {
                                block.getLocation().getWorld().dropItem(block.getLocation(), XMaterial.GOLD_INGOT.parseItem());
                                "".length();
                                block.setType(XMaterial.AIR.parseMaterial());
                                "".length();
                                if ("   ".length() > ((0x11 ^ 0x74 ^ (2 ^ 0x43)) & (168 + 175 - 207 + 41 ^ 15 + 107 - 94 + 121 ^ -" ".length()))) break;
                                return;
                            }
                        }
                    }
                }
                "".length();
                if (((0 ^ 0x16 ^ (0x42 ^ 0xB)) & (141 + 123 - 64 + 10 ^ 7 + 28 - -55 + 51 ^ -" ".length())) > (0xB2 ^ 0x9C ^ (0x75 ^ 0x5F))) {
                    return;
                }
            }
        } else {
            blockBreakEvent.setCancelled(lIIlIlIlI[1]);
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent playerMoveEvent) {
        Player player = playerMoveEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (GameListener.lllIIlllll(hData.getObject(DataType.ARENA))) {
            return;
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (GameListener.lllIlIIllI(GameListener.llllIlllIl(playerMoveEvent.getFrom().getY(), 0.0))) {
            if (GameListener.lllIlIIIIl(arena.getPlayers().contains(player) ? 1 : 0) && GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
                player.setLastDamageCause(new EntityDamageEvent((Entity)player, EntityDamageEvent.DamageCause.VOID, player.getHealth()));
                player.setHealth(0.0);
                "".length();
                if ("   ".length() == "  ".length()) {
                    return;
                }
            } else {
                player.teleport(arena.getSpectator());
                "".length();
            }
        }
        if (GameListener.lllIlIIIIl(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) && GameListener.lllIlIIIIl(arena.getPlayers().contains(player) ? 1 : 0) && (!GameListener.llllIllllI(playerMoveEvent.getFrom().getBlockX(), playerMoveEvent.getTo().getBlockX()) || GameListener.llllIlllll(playerMoveEvent.getFrom().getBlockZ(), playerMoveEvent.getTo().getBlockZ()))) {
            if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                hData.addInteger(DataType.RANKED_WALKED, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (" ".length() == ((0xA ^ 0x18) & ~(0x36 ^ 0x24))) {
                    return;
                }
            } else if (GameListener.lllIlIIIIl(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                hData.addInteger(DataType.TEAM_WALKED, lIIlIlIlI[1]);
                "".length();
                "".length();
                if (" ".length() > " ".length()) {
                    return;
                }
            } else {
                hData.addInteger(DataType.SOLO_WALKED, lIIlIlIlI[1]);
                "".length();
            }
            if (GameListener.lllIlIIIIl(arena.getMobFriends().containsKey(player) ? 1 : 0) && GameListener.lllIlIIIII(hData.getTagged().containsTagged() ? 1 : 0) && GameListener.lllIlIIIII(player.isFlying() ? 1 : 0)) {
                Iterator<Entity> iterator = arena.getMobFriends().get(player).iterator();
                while (GameListener.lllIlIIIIl(iterator.hasNext() ? 1 : 0)) {
                    Entity entity = iterator.next();
                    if (GameListener.lllIlIIIII(entity.getWorld().equals(playerMoveEvent.getFrom().getWorld()) ? 1 : 0)) {
                        entity.remove();
                        arena.getMobFriends().get(player).remove(entity);
                        "".length();
                        "".length();
                        if (-" ".length() > 0) {
                            return;
                        }
                    } else if (GameListener.lllIlIIllI(GameListener.llllIlllIl(entity.getLocation().distance(player.getLocation()), 10.0))) {
                        this.plugin.getNmsInterface().followPlayer(player, entity, 1.8);
                        "".length();
                        if ((0x43 ^ 0x47) != (0x95 ^ 0x91)) {
                            return;
                        }
                    } else {
                        entity.teleport((Entity)player);
                        "".length();
                        ((LivingEntity)entity).setNoDamageTicks(lIIlIlIlI[10]);
                    }
                    "".length();
                    if ((0x40 ^ 0x44) >= "   ".length()) continue;
                    return;
                }
            }
        }
    }

    private static int lllllIllII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private /* synthetic */ void lambda$SeasonUpdate$7(Player player, Top top, Top top2, String string) {
        String string2;
        String string3;
        String string4 = llIlllll[lIIlIlIlI[108]];
        if (GameListener.lllIlIIIlI(top)) {
            string3 = top.getName();
            "".length();
            if (null != null) {
                return;
            }
        } else {
            string3 = llIlllll[lIIlIlIlI[109]];
        }
        String string5 = string.replace(string4, string3);
        String string6 = llIlllll[lIIlIlIlI[110]];
        if (GameListener.lllIlIIIlI(top2)) {
            string2 = top2.getName();
            "".length();
            if (null != null) {
                return;
            }
        } else {
            string2 = llIlllll[lIIlIlIlI[111]];
        }
        player.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player, string5.replace(string6, string2))));
    }

    private static int lllllllIII(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }
}

