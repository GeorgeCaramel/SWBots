/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.block.Block
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.scheduler.BukkitTask
 *  org.bukkit.util.EulerAngle
 */
package com.axeelheaven.hskywars.arenas.team;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.GameTeamReviveDeathEvent;
import com.axeelheaven.hskywars.api.events.GameTeamReviveEvent;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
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
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.Block;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.EulerAngle;

public class TeamRevive {
    private final /* synthetic */ Player killer;
    private final /* synthetic */ ItemStack[] armor;
    private /* synthetic */ Hologram hologram;
    private /* synthetic */ Player target;
    private /* synthetic */ ArmorStand armorStand;
    private final /* synthetic */ ItemStack[] inventory;
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ Arena arena;
    private /* synthetic */ Long reviveTime;
    private static final /* synthetic */ int[] llIIlllIl;
    private /* synthetic */ ArmorStand armorStandPassenger;
    private static final /* synthetic */ String[] llIIIIIII;
    private final /* synthetic */ HData data;
    private /* synthetic */ Long timeLong;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ Player player;
    private final /* synthetic */ Location location;

    private static boolean lIIllIlIlll(int n) {
        return n == 0;
    }

    @Deprecated
    public TeamRevive spawn() {
        if (TeamRevive.lIIllIlIIII(TeamRevive.lIIllIIllIl(this.location.getY(), 1.0))) {
            this.destroy(llIIIIIII[llIIlllIl[0]]);
            return this;
        }
        final Team team = (Team)this.data.getObject(DataType.TEAM);
        this.armorStand = (ArmorStand)this.location.getWorld().spawn(this.location.clone().add(0.0, 0.25, 0.0), ArmorStand.class);
        this.armorStand.setMarker(llIIlllIl[1]);
        this.armorStand.setArms(llIIlllIl[1]);
        this.armorStand.setBasePlate(llIIlllIl[0]);
        this.armorStand.setGravity(llIIlllIl[1]);
        this.armorStandPassenger = (ArmorStand)this.location.getWorld().spawn(this.location.clone().add(0.0, 1.0, 0.0), ArmorStand.class);
        this.armorStandPassenger.setMarker(llIIlllIl[1]);
        this.armorStandPassenger.setVisible(llIIlllIl[0]);
        this.armorStandPassenger.setGravity(llIIlllIl[0]);
        EulerAngle eulerAngle = this.armorStand.getHeadPose().add((double)0.49f, (double)0.22f, (double)0.9f);
        EulerAngle eulerAngle2 = this.armorStand.getBodyPose().add((double)1.3f, (double)0.16f, 0.0);
        EulerAngle eulerAngle3 = this.armorStand.getLeftArmPose().add((double)4.86f, 0.0, 0.0);
        EulerAngle eulerAngle4 = this.armorStand.getRightArmPose().add((double)4.86f, (double)0.2f, 0.0);
        this.armorStand.setHeadPose(eulerAngle);
        this.armorStand.setBodyPose(eulerAngle2);
        this.armorStand.setLeftArmPose(eulerAngle3);
        this.armorStand.setRightArmPose(eulerAngle4);
        this.armorStand.setVisible(llIIlllIl[1]);
        this.armorStand.setHelmet(this.plugin.getUtil().getCustomHead(llIIIIIII[llIIlllIl[1]], this.player.getName(), llIIlllIl[1], (OfflinePlayer)this.player));
        if (TeamRevive.lIIllIlIIll(this.player.getItemInHand())) {
            this.armorStand.setItemInHand(this.player.getItemInHand().clone());
        }
        if (TeamRevive.lIIllIlIIll(this.player.getInventory().getChestplate())) {
            this.armorStand.setChestplate(this.player.getInventory().getChestplate().clone());
        }
        this.hologram = this.plugin.getHologramManager().createHologram(this.location.clone().add(0.0, 2.5, 0.0));
        Bukkit.getWorld((String)this.arena.getName()).getPlayers().forEach(player -> {
            this.hologram.setLines((Player)player, this.getLines((Player)player)).update((Player)player);
            "".length();
        });
        this.player.setCanPickupItems(llIIlllIl[0]);
        this.player.spigot().setCollidesWithEntities(llIIlllIl[0]);
        this.armorStandPassenger.setPassenger((Entity)this.player);
        "".length();
        this.location.getWorld().getPlayers().forEach(player -> player.hidePlayer(this.player));
        this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, llIIlllIl[2], llIIlllIl[1]));
        "".length();
        this.player.getInventory().clear();
        this.player.getInventory().setArmorContents(null);
        this.player.setHealth(this.player.getMaxHealth());
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ String[] I;
            private static final /* synthetic */ int[] lIlIl;

            private static boolean lIIlIl(Object object) {
                return object != null;
            }

            private static String lIlI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIl[10]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIlIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lIIIlI() {
                lIlIl = new int[13];
                1.lIlIl[0] = (0xA5 ^ 0xA1) & ~(0x41 ^ 0x45);
                1.lIlIl[1] = " ".length();
                1.lIlIl[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
                1.lIlIl[3] = 0 + 163 - 32 + 42 ^ 29 + 33 - -70 + 35;
                1.lIlIl[4] = "  ".length();
                1.lIlIl[5] = "   ".length();
                1.lIlIl[6] = 0x68 ^ 0x4C ^ (0x8E ^ 0xAE);
                1.lIlIl[7] = 0x77 ^ 0x1B ^ (0x3D ^ 0x54);
                1.lIlIl[8] = 0xE2 ^ 0x83 ^ (0x3F ^ 0x58);
                1.lIlIl[9] = 0xA8 ^ 0xAF;
                1.lIlIl[10] = 0xAA ^ 0xC7 ^ (0xDD ^ 0xB8);
                1.lIlIl[11] = 0x63 ^ 0x74 ^ (0x7D ^ 0x63);
                1.lIlIl[12] = 0x46 ^ 0x6F ^ (0x9C ^ 0xBE);
            }

            private static String lll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIlIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            static {
                1.lIIIlI();
                1.lllII();
            }

            public void run() {
                if (1.lIIlIl(TeamRevive.this.target) && 1.lIIllI(TeamRevive.this.target.isOnline() ? 1 : 0)) {
                    HData hData = TeamRevive.this.plugin.getGameManager().getData(TeamRevive.this.target);
                    if (1.lIIllI(TeamRevive.this.target.isSneaking() ? 1 : 0)) {
                        if (1.lIIlll(1.lIIlII(TeamRevive.this.reviveTime, System.currentTimeMillis()))) {
                            TeamRevive.this.target.removePotionEffect(PotionEffectType.SLOW);
                            TeamRevive.this.destroy(I[lIlIl[0]]);
                            hData.addInteger(DataType.TEAM_REVIVED, lIlIl[1]);
                            "".length();
                            return;
                        }
                        TeamRevive.this.target.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, lIlIl[2], lIlIl[3]));
                        "".length();
                        TeamRevive.this.plugin.getNmsInterface().sendActionBar(TeamRevive.this.player, TeamRevive.this.plugin.text(TeamRevive.this.player, TeamRevive.this.plugin.getMessages(TeamRevive.this.data.getString(DataType.LANG)).getString(I[lIlIl[1]])));
                        TeamRevive.this.plugin.getNmsInterface().sendActionBar(TeamRevive.this.target, TeamRevive.this.plugin.text(TeamRevive.this.target, TeamRevive.this.plugin.getMessages(hData.getString(DataType.LANG)).getString(I[lIlIl[4]]).replace(I[lIlIl[5]], TeamRevive.this.player.getName()).replace(I[lIlIl[6]], TeamRevive.this.plugin.getUtil().formatMilisecondsToSeconds(Math.max(TeamRevive.this.reviveTime - System.currentTimeMillis(), 0L)))));
                        TeamRevive.this.timeLong = TeamRevive.this.timeLong + 100L;
                        "".length();
                        "".length();
                        if (-" ".length() > " ".length()) {
                            return;
                        }
                    } else {
                        TeamRevive.this.target.removePotionEffect(PotionEffectType.SLOW);
                        TeamRevive.this.plugin.getNmsInterface().sendActionBar(TeamRevive.this.player, I[lIlIl[7]]);
                        TeamRevive.this.plugin.getNmsInterface().sendActionBar(TeamRevive.this.target, I[lIlIl[8]]);
                        TeamRevive.this.target.sendMessage(TeamRevive.this.plugin.text(TeamRevive.this.target, TeamRevive.this.plugin.getMessages(hData.getString(DataType.LANG)).getString(I[lIlIl[9]]).replace(I[lIlIl[10]], TeamRevive.this.player.getName())));
                        TeamRevive.this.reviveTime = null;
                        "".length();
                        Bukkit.getServer().getPluginManager().callEvent((Event)new GameTeamReviveEvent(TeamRevive.this.target, TeamRevive.this.player, team));
                        TeamRevive.this.target = null;
                        "".length();
                    }
                    "".length();
                    if (-" ".length() >= 0) {
                        return;
                    }
                } else {
                    if (1.lIIlIl(TeamRevive.this.target)) {
                        TeamRevive.this.target = null;
                        "".length();
                    }
                    Iterator iterator = TeamRevive.this.location.getWorld().getNearbyEntities(TeamRevive.this.location.clone(), 1.5, 2.0, 1.5).iterator();
                    while (1.lIIllI(iterator.hasNext() ? 1 : 0)) {
                        Entity entity = (Entity)iterator.next();
                        if (1.lIIllI(entity instanceof Player)) {
                            Player player2 = (Player)entity;
                            if (1.lIIllI(TeamRevive.this.arena.getPlayers().contains(player2) ? 1 : 0) && 1.lIIllI(team.getCached().contains(player2) ? 1 : 0) && 1.lIlIII(TeamRevive.this.player, player2) && 1.lIIllI(player2.isSneaking() ? 1 : 0)) {
                                TeamRevive.this.reviveTime = System.currentTimeMillis() + 4000L;
                                "".length();
                                TeamRevive.this.target = player2;
                                "".length();
                                Bukkit.getServer().getPluginManager().callEvent((Event)new GameTeamReviveEvent(player2, TeamRevive.this.player, team));
                            }
                        }
                        "".length();
                        if (((0xB9 ^ 0xB6) & ~(0xBF ^ 0xB0)) >= 0) continue;
                        return;
                    }
                }
                if (1.lIlIIl(team.getPlayers().size(), team.getTeamRevived().values().size())) {
                    TeamRevive.this.destroy(I[lIlIl[11]]);
                    return;
                }
                if (!1.lIlIlI(1.lIIlII(TeamRevive.this.timeLong, System.currentTimeMillis())) || 1.lIlIll(team.getPlayers().size(), lIlIl[4])) {
                    TeamRevive.this.destroy(I[lIlIl[3]]);
                    return;
                }
                Bukkit.getWorld((String)TeamRevive.this.arena.getName()).getPlayers().forEach(player -> {
                    TeamRevive.this.hologram.setLines((Player)player, TeamRevive.this.getLines(player)).update((Player)player);
                    "".length();
                });
                if (1.lIllII(TeamRevive.this.armorStandPassenger.getPassenger())) {
                    TeamRevive.this.armorStandPassenger.setPassenger((Entity)TeamRevive.this.player);
                    "".length();
                }
            }

            private static boolean lIllII(Object object) {
                return object == null;
            }

            private static int lIIlII(long l, long l2) {
                return l == l2 ? 0 : (l < l2 ? -1 : 1);
            }

            private static boolean lIlIII(Object object, Object object2) {
                return object != object2;
            }

            private static boolean lIlIll(int n, int n2) {
                return n < n2;
            }

            private static boolean lIlIIl(int n, int n2) {
                return n == n2;
            }

            private static void lllII() {
                I = new String[lIlIl[12]];
                1.I[1.lIlIl[0]] = 1.lII("CykUGC4c", "YlBQx");
                1.I[1.lIlIl[1]] = 1.lll("gtlVisrKmASX5oIkNd3FdPYnv/PfLO7J", "atatw");
                1.I[1.lIlIl[4]] = 1.lIlI("3h65o6Skzze373U18VV3FIgAMwIbkB+5YhwQqL74UJo=", "SAUcg");
                1.I[1.lIlIl[5]] = 1.lIlI("Yz2ufd+Tni4=", "oxvGA");
                1.I[1.lIlIl[6]] = 1.lIlI("/U3Lbq8ehEY=", "pXrSw");
                1.I[1.lIlIl[7]] = 1.lIlI("oCOlH/PsFk4=", "wSRvt");
                1.I[1.lIlIl[8]] = 1.lll("e2/tvgb2SA0=", "weuxT");
                1.I[1.lIlIl[9]] = 1.lll("GT3cyzgFuUUzVG1FJfdqurrnjxf9KeG/k7CH/CHFVpg=", "FPtBH");
                1.I[1.lIlIl[10]] = 1.lIlI("hf4m0OEC7ro=", "ZjZBL");
                1.I[1.lIlIl[11]] = 1.lll("j/eh9OZNjTA=", "ZcaTB");
                1.I[1.lIlIl[3]] = 1.lII("JgcHMg==", "rNJwV");
            }

            private static boolean lIIlll(int n) {
                return n < 0;
            }

            private static boolean lIIllI(int n) {
                return n != 0;
            }

            private static boolean lIlIlI(int n) {
                return n >= 0;
            }

            private static String lII(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIlIl[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIlIl[0];
                while (1.lIlIll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if (" ".length() <= "  ".length()) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }
        }.runTaskTimer((Plugin)this.plugin, 2L, 2L);
        return this;
    }

    private static String lIIIlllIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIlllIl[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIlllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIllIlIllI(int n, int n2) {
        return n < n2;
    }

    public void destroy(String string) {
        Object object;
        if (!TeamRevive.lIIllIlIIll(this.player) || TeamRevive.lIIllIlIlII(this.player.isDead() ? 1 : 0)) {
            return;
        }
        if (TeamRevive.lIIllIlIlII(string.equalsIgnoreCase(llIIIIIII[llIIlllIl[3]]) ? 1 : 0)) {
            if (TeamRevive.lIIllIlIIll(this.killer) && TeamRevive.lIIllIlIlII(this.killer.isOnline() ? 1 : 0)) {
                this.data.getTagged().addPlayer(this.killer);
            }
            this.player.setHealth(0.0);
            return;
        }
        if (TeamRevive.lIIllIlIlII(string.equalsIgnoreCase(llIIIIIII[llIIlllIl[4]]) ? 1 : 0)) {
            this.player.setCanPickupItems(llIIlllIl[1]);
            this.player.spigot().setCollidesWithEntities(llIIlllIl[1]);
            this.player.setHealth(this.player.getMaxHealth());
            this.player.getInventory().setArmorContents(this.armor);
            this.player.getInventory().setContents(this.inventory);
            this.location.getWorld().getPlayers().forEach(player -> player.showPlayer(this.player));
            this.player.teleport(this.location.clone().add(0.0, 1.5, 0.0));
            "".length();
            this.player.setHealth(this.player.getMaxHealth() / 4.0);
            this.arena.getSpectators().remove(this.player);
            "".length();
            ((Team)this.data.getObject(DataType.TEAM)).getPlayers().forEach(player -> {
                HData hData = this.plugin.getGameManager().getData((Player)player);
                player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIIIIIII[llIIlllIl[7]]).replace(llIIIIIII[llIIlllIl[12]], this.player.getName())));
            });
            "".length();
            if (" ".length() >= "   ".length()) {
                return;
            }
        } else {
            ItemStack itemStack;
            if (TeamRevive.lIIllIlIIll(this.killer) && TeamRevive.lIIllIlIlII(this.killer.isOnline() ? 1 : 0)) {
                this.data.getTagged().addPlayer(this.killer);
            }
            object = this.armor;
            int n = ((ItemStack[])object).length;
            int n2 = llIIlllIl[0];
            while (TeamRevive.lIIllIlIllI(n2, n)) {
                itemStack = object[n2];
                if (TeamRevive.lIIllIlIIll(itemStack)) {
                    if (TeamRevive.lIIllIlIlII(itemStack.getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                        "".length();
                        if ((0xEE ^ 0x98 ^ (1 ^ 0x73)) == -" ".length()) {
                            return;
                        }
                    } else {
                        this.location.getWorld().dropItem(this.location, itemStack);
                        "".length();
                    }
                }
                ++n2;
                "".length();
                if ((0x60 ^ 0x64) == (0x2D ^ 0x29)) continue;
                return;
            }
            object = this.inventory;
            n = ((ItemStack[])object).length;
            n2 = llIIlllIl[0];
            while (TeamRevive.lIIllIlIllI(n2, n)) {
                itemStack = object[n2];
                if (TeamRevive.lIIllIlIIll(itemStack)) {
                    if (TeamRevive.lIIllIlIlII(itemStack.getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                        "".length();
                        if ("   ".length() <= -" ".length()) {
                            return;
                        }
                    } else {
                        this.location.getWorld().dropItem(this.location, itemStack);
                        "".length();
                    }
                }
                ++n2;
                "".length();
                if (-" ".length() <= -" ".length()) continue;
                return;
            }
            this.player.setHealth(0.0);
            if (TeamRevive.lIIllIlIIll(this.target) && TeamRevive.lIIllIlIlII(this.target.isOnline() ? 1 : 0)) {
                object = this.plugin.getGameManager().getData(this.target);
                this.target.sendMessage(this.plugin.text(this.target, this.plugin.getMessages(((HData)object).getString(DataType.LANG)).getString(llIIIIIII[llIIlllIl[5]]).replace(llIIIIIII[llIIlllIl[6]], this.player.getName())));
            }
            this.armorStand.getWorld().playEffect(this.armorStand.getLocation(), Effect.EXPLOSION_LARGE, llIIlllIl[7]);
        }
        if (TeamRevive.lIIllIlIIll(this.target) && TeamRevive.lIIllIlIlII(this.target.isOnline() ? 1 : 0)) {
            this.target.removePotionEffect(PotionEffectType.SLOW);
            this.plugin.getNmsInterface().sendActionBar(this.player, llIIIIIII[llIIlllIl[8]]);
            this.plugin.getNmsInterface().sendActionBar(this.target, llIIIIIII[llIIlllIl[9]]);
        }
        this.arena.getSpectators().remove(this.player);
        "".length();
        object = (Team)this.data.getObject(DataType.TEAM);
        this.player.removePotionEffect(PotionEffectType.INVISIBILITY);
        this.bukkitTask.cancel();
        this.armorStand.remove();
        this.armorStandPassenger.remove();
        this.hologram.delete();
        ((Team)this.data.getObject(DataType.TEAM)).getTeamRevived().remove(this.player.getUniqueId());
        "".length();
        Bukkit.getServer().getPluginManager().callEvent((Event)new GameTeamReviveDeathEvent(this.player, (Team)object, GameTeamReviveDeathEvent.Type.valueOf(string.toUpperCase())));
    }

    public TeamRevive(HSkyWars hSkyWars, Player player, Player player2) {
        this.location = this.getLocation(player.getLocation().clone());
        this.plugin = hSkyWars;
        this.player = player;
        this.killer = player2;
        this.timeLong = System.currentTimeMillis() + 15000L;
        this.data = this.plugin.getGameManager().getData(player);
        this.inventory = (ItemStack[])player.getInventory().getContents().clone();
        this.armor = (ItemStack[])player.getInventory().getArmorContents().clone();
        this.arena = (Arena)this.data.getObject(DataType.ARENA);
        this.arena.getSpectators().add(player);
        "".length();
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
    }

    private static String lIIIlllIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIlllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private Location getLocation(Location location) {
        Block block = location.getBlock();
        if (TeamRevive.lIIllIlIlll(block.getType().isSolid() ? 1 : 0)) {
            while (TeamRevive.lIIllIlIlll(block.getType().isSolid() ? 1 : 0) && TeamRevive.lIIllIllIII(location.getBlockY())) {
                block = location.add(0.0, -1.0, 0.0).getBlock();
                "".length();
                if (-"   ".length() <= 0) continue;
                return null;
            }
        }
        return location;
    }

    private static boolean lIIllIllIII(int n) {
        return n > 0;
    }

    public TeamRevive(HSkyWars hSkyWars, Player player) {
        this.location = this.getLocation(player.getLocation().clone());
        this.plugin = hSkyWars;
        this.player = player;
        this.killer = null;
        this.timeLong = System.currentTimeMillis() + 15000L;
        this.data = this.plugin.getGameManager().getData(player);
        this.inventory = (ItemStack[])player.getInventory().getContents().clone();
        this.armor = (ItemStack[])player.getInventory().getArmorContents().clone();
        this.arena = (Arena)this.data.getObject(DataType.ARENA);
        this.arena.getSpectators().add(player);
        "".length();
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
    }

    private static boolean lIIllIlIlII(int n) {
        return n != 0;
    }

    static {
        TeamRevive.lIIllIIlIll();
        TeamRevive.lIIIlllllIl();
    }

    private static String lIIIllllIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlllIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlllIl[0];
        while (TeamRevive.lIIllIlIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0xB7 ^ 0x80) & ~(0x34 ^ 3)) == 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private List<String> getLines(Player player) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HData hData = this.plugin.getGameManager().getData(player);
        this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(llIIIIIII[llIIlllIl[10]]).forEach(string -> {
            arrayList.add(this.plugin.text(player, string.replace(llIIIIIII[llIIlllIl[11]], this.plugin.getUtil().formatMilisecondsToSeconds(Math.max(this.timeLong - System.currentTimeMillis(), 0L)))));
            "".length();
        });
        return arrayList;
    }

    private static boolean lIIllIlIIll(Object object) {
        return object != null;
    }

    private static boolean lIIllIlIIII(int n) {
        return n < 0;
    }

    private static int lIIllIIllIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static void lIIIlllllIl() {
        llIIIIIII = new String[llIIlllIl[13]];
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[0]] = TeamRevive.lIIIlllIlIl("NsNYkiTgJPdqpDrwtzZOjg==", "RjloN");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[1]] = TeamRevive.lIIIlllIlIl("a1NJSJ8nPqc=", "FZGPT");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[3]] = TeamRevive.lIIIlllIlll("vR+udeTM+dB9AG0n5NOk3A==", "nbHEP");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[4]] = TeamRevive.lIIIlllIlll("bLyYZzw2nLM=", "ggpix");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[5]] = TeamRevive.lIIIlllIlll("bNUPlt1mfGJve5iayQ+K0fCZvwD1zrevOqM6bDNfuIU=", "VJiND");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[6]] = TeamRevive.lIIIlllIlll("UyWrMZ/4O1s=", "UlMKV");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[8]] = TeamRevive.lIIIllllIIl("ZA==", "DgRlU");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[9]] = TeamRevive.lIIIlllIlIl("+khjzTBq1Cg=", "AkvLJ");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[10]] = TeamRevive.lIIIlllIlll("S6/seoNI0SeX6PE/xqvwdl3WlFE/0W+pdXReDi5ey3s=", "KMjyk");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[11]] = TeamRevive.lIIIllllIIl("TRwnHStP", "qhNpN");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[7]] = TeamRevive.lIIIlllIlIl("Q8A/UQhaXqJSOmxKdiKmnGqzCtvyl3s/", "LtvrC");
        TeamRevive.llIIIIIII[TeamRevive.llIIlllIl[12]] = TeamRevive.lIIIlllIlll("+W01HNrq2EA=", "XSdFu");
    }

    private static void lIIllIIlIll() {
        llIIlllIl = new int[14];
        TeamRevive.llIIlllIl[0] = "   ".length() & ~"   ".length();
        TeamRevive.llIIlllIl[1] = " ".length();
        TeamRevive.llIIlllIl[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        TeamRevive.llIIlllIl[3] = "  ".length();
        TeamRevive.llIIlllIl[4] = "   ".length();
        TeamRevive.llIIlllIl[5] = 0x67 ^ 0x63;
        TeamRevive.llIIlllIl[6] = 0x54 ^ 0x48 ^ (0x71 ^ 0x68);
        TeamRevive.llIIlllIl[7] = 0x3D ^ 0x37;
        TeamRevive.llIIlllIl[8] = 0x8C ^ 0xA1 ^ (0x64 ^ 0x4F);
        TeamRevive.llIIlllIl[9] = 0x74 ^ 0x27 ^ (0xD6 ^ 0x82);
        TeamRevive.llIIlllIl[10] = 0x42 ^ 0x4A;
        TeamRevive.llIIlllIl[11] = 0x43 ^ 0x4C ^ (0x72 ^ 0x74);
        TeamRevive.llIIlllIl[12] = 0x58 ^ 0x53;
        TeamRevive.llIIlllIl[13] = 0x17 ^ 0x29 ^ (0x89 ^ 0xBB);
    }
}

