/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.axeelheaven.hskywars.arenas;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.GameRestartEvent;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.arenas.events.MatchEvent;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.balloons.Balloon;
import com.axeelheaven.hskywars.options.balloons.BalloonLocation;
import com.axeelheaven.hskywars.options.cages.HCData;
import com.axeelheaven.hskywars.options.kits.Kit;
import com.axeelheaven.hskywars.options.perks.Perk;
import com.axeelheaven.hskywars.options.perks.PerkLevel;
import com.axeelheaven.hskywars.options.perks.PerkType;
import com.axeelheaven.hskywars.util.CenterMessage;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class ArenaTask {
    private final /* synthetic */ List<Integer> countdown;
    private static final /* synthetic */ String[] lIllI;
    private static final /* synthetic */ int[] lllll;
    private /* synthetic */ boolean started;
    private /* synthetic */ int taskID;
    private /* synthetic */ int gameTask;
    private final /* synthetic */ Sound startSound;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ Arena arena;
    private /* synthetic */ int generalTask;
    private final /* synthetic */ Sound cooldownSound;

    public int getGameTask() {
        return this.gameTask;
    }

    public int getTaskID() {
        return this.taskID;
    }

    private static void lIIllII() {
        lllll = new int[59];
        ArenaTask.lllll[0] = (0x32 ^ 0x4E ^ (0x4B ^ 0x23)) & (0x78 ^ 0x2A ^ (0x85 ^ 0xC3) ^ -" ".length());
        ArenaTask.lllll[1] = " ".length();
        ArenaTask.lllll[2] = "  ".length();
        ArenaTask.lllll[3] = "   ".length();
        ArenaTask.lllll[4] = 0x99 ^ 0x9D;
        ArenaTask.lllll[5] = 0x12 ^ 0x17;
        ArenaTask.lllll[6] = 0x19 ^ 0x5D ^ (0xDE ^ 0x9C);
        ArenaTask.lllll[7] = 27 + 162 - 145 + 150 ^ 86 + 80 - 83 + 114;
        ArenaTask.lllll[8] = 0x23 ^ 0x12 ^ (0x5E ^ 0x67);
        ArenaTask.lllll[9] = 0x6A ^ 0x79 ^ (0x8C ^ 0x96);
        ArenaTask.lllll[10] = 0x4D ^ 0x47;
        ArenaTask.lllll[11] = 0xCB ^ 0xC0;
        ArenaTask.lllll[12] = 0xE ^ 0x3F ^ (0x9E ^ 0xA3);
        ArenaTask.lllll[13] = 1 ^ 8 ^ (0x24 ^ 0x20);
        ArenaTask.lllll[14] = 0x81 ^ 0x8F;
        ArenaTask.lllll[15] = 0x94 ^ 0x9B;
        ArenaTask.lllll[16] = 0xB3 ^ 0xA3;
        ArenaTask.lllll[17] = 157 + 133 - 178 + 46 ^ 85 + 140 - 149 + 67;
        ArenaTask.lllll[18] = 0xA9 ^ 0xB5 ^ (0x89 ^ 0x87);
        ArenaTask.lllll[19] = 0x1B ^ 8;
        ArenaTask.lllll[20] = 0x6E ^ 0x7A;
        ArenaTask.lllll[21] = 0x6A ^ 0x56 ^ (0x59 ^ 0x70);
        ArenaTask.lllll[22] = 169 + 177 - 268 + 103 ^ 140 + 120 - 215 + 118;
        ArenaTask.lllll[23] = 0x97 ^ 0x80;
        ArenaTask.lllll[24] = 0x7D ^ 0x65;
        ArenaTask.lllll[25] = 89 + 1 - 37 + 96 ^ 38 + 106 - 48 + 44;
        ArenaTask.lllll[26] = 0x43 ^ 0x25 ^ (0x5A ^ 0x26);
        ArenaTask.lllll[27] = 0xBA ^ 0xA1;
        ArenaTask.lllll[28] = 0x61 ^ 0x7D;
        ArenaTask.lllll[29] = 0xAE ^ 0xB3;
        ArenaTask.lllll[30] = 0xD7 ^ 0x97 ^ (0x72 ^ 0x2C);
        ArenaTask.lllll[31] = 0x7D ^ 0x78 ^ (0x8F ^ 0x95);
        ArenaTask.lllll[32] = 0x77 ^ 0x51 ^ (0x30 ^ 0x36);
        ArenaTask.lllll[33] = 0xB8 ^ 0x99;
        ArenaTask.lllll[34] = 0xB1 ^ 0x93;
        ArenaTask.lllll[35] = 32 + 7 - -109 + 81 ^ 171 + 98 - 131 + 60;
        ArenaTask.lllll[36] = 0x4F ^ 0x6B;
        ArenaTask.lllll[37] = 0x10 ^ 0x35;
        ArenaTask.lllll[38] = 0x2C ^ 0xA;
        ArenaTask.lllll[39] = 0x21 ^ 7 ^ " ".length();
        ArenaTask.lllll[40] = 89 + 0 - -94 + 49 ^ 17 + 18 - -53 + 104;
        ArenaTask.lllll[41] = 0x4A ^ 0x63;
        ArenaTask.lllll[42] = 0xBF ^ 0x95;
        ArenaTask.lllll[43] = 0xE8 ^ 0xC3;
        ArenaTask.lllll[44] = 0x36 ^ 0x1A;
        ArenaTask.lllll[45] = 87 + 10 - 81 + 131 ^ 102 + 142 - 188 + 134;
        ArenaTask.lllll[46] = 0x52 ^ 0x6A ^ (0xD7 ^ 0xC1);
        ArenaTask.lllll[47] = 0x84 ^ 0xAB;
        ArenaTask.lllll[48] = 0x46 ^ 0x76;
        ArenaTask.lllll[49] = 0x3F ^ 0xE;
        ArenaTask.lllll[50] = 0xB3 ^ 0x81;
        ArenaTask.lllll[51] = 0x4E ^ 0x2F ^ (0xF9 ^ 0xAB);
        ArenaTask.lllll[52] = 0xAA ^ 0xA0 ^ (0x76 ^ 0x48);
        ArenaTask.lllll[53] = 0x85 ^ 0xB0;
        ArenaTask.lllll[54] = 0x18 ^ 0x2E;
        ArenaTask.lllll[55] = 0 ^ 0x37;
        ArenaTask.lllll[56] = 0x11 ^ 0x5A ^ (0x50 ^ 0x23);
        ArenaTask.lllll[57] = 63 + 105 - 69 + 31 ^ 154 + 11 - 124 + 146;
        ArenaTask.lllll[58] = 0x72 ^ 0x15 ^ (0x42 ^ 0x1F);
    }

    public long getTime() {
        String string = this.arena.getTimeVote().get();
        if (ArenaTask.lIIllIl(string.equalsIgnoreCase(lIllI[lllll[11]]) ? 1 : 0)) {
            return 12000L;
        }
        if (ArenaTask.lIIllIl(string.equalsIgnoreCase(lIllI[lllll[12]]) ? 1 : 0)) {
            return 18000L;
        }
        return 6000L;
    }

    private static int lIIlllI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private MatchEvent getMatchEvent() {
        String string = this.arena.getEventVote().get();
        if (ArenaTask.lIIllIl(this.plugin.getEventsManager().getArenaEvents().containsKey((Object)EventType.valueOf(string.toUpperCase())) ? 1 : 0)) {
            return this.plugin.getEventsManager().getArenaEvents().get((Object)EventType.valueOf(string.toUpperCase()));
        }
        return null;
    }

    public int getGeneralTask() {
        return this.generalTask;
    }

    private static String lIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIIlI(Object object) {
        return object == null;
    }

    public void start() {
        this.started = lllll[1];
        this.taskID = this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, () -> {
            if (!ArenaTask.lIIllll(this.arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) || !ArenaTask.lIIllll(this.arena.isArenaState(ArenaState.STARTING) ? 1 : 0) || ArenaTask.lIIllIl(this.arena.isArenaState(ArenaState.FULL) ? 1 : 0)) {
                this.generalTask -= lllll[1];
                if (ArenaTask.lIIllIl(this.arena.isLobby() ? 1 : 0) && ArenaTask.lIlIIII(this.arena.getWaitting())) {
                    if (ArenaTask.lIIllIl(this.countdown.contains(this.generalTask) ? 1 : 0)) {
                        this.arena.getCached().forEach(player -> {
                            HData hData = this.plugin.getGameManager().getData((Player)player);
                            HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
                            player.sendMessage(this.plugin.text((Player)player, hConfiguration.getString(lIllI[lllll[53]]).replace(lIllI[lllll[54]], this.plugin.getUtil().getSeconds(this.generalTask)).replace(lIllI[lllll[55]], this.plugin.getUtil().formatted(this.generalTask, hData.getString(DataType.LANG)))));
                            this.plugin.getNmsInterface().sendTitle((Player)player, this.plugin.text((Player)player, hConfiguration.getString(lIllI[lllll[56]])), this.plugin.text((Player)player, hConfiguration.getString(lIllI[lllll[57]])), lllll[0], lllll[20], lllll[20]);
                            if (ArenaTask.lIlIIII(this.cooldownSound)) {
                                player.playSound(player.getLocation(), this.cooldownSound, 1.0f, 1.0f);
                            }
                        });
                    }
                    this.arena.getPlayers().forEach(player -> player.setLevel(this.generalTask));
                    if (ArenaTask.lIlIIIl(this.generalTask, lllll[1])) {
                        Iterator<Player> iterator = this.arena.getPlayers().iterator();
                        while (ArenaTask.lIIllIl(iterator.hasNext() ? 1 : 0)) {
                            Object object;
                            Location location;
                            Player player2 = iterator.next();
                            HData hData = this.plugin.getGameManager().getData(player2);
                            if (ArenaTask.lIIllll(this.arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                location = this.arena.getUsableSpawn().setUsed(lllll[1]).getLocation();
                                hData.setObject(DataType.ARENA_SPAWN, location);
                                "".length();
                                object = this.plugin.getCagesManager().getCage(hData.getString(DataType.CAGE)).paste(location.clone());
                                this.arena.getCages().put(player2.getUniqueId(), (HCData)object);
                                "".length();
                                if (ArenaTask.lIlIIII(hData.getString(DataType.BALLOON)) && ArenaTask.lIlIIII(this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON)))) {
                                    this.plugin.getBalloonManager().spawn(player2, new BalloonLocation(location.clone()).getLocation(), this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON)));
                                }
                                "".length();
                                if (((0x52 ^ 0x34 ^ (0xEC ^ 0x9A)) & (117 + 116 - 227 + 167 ^ 87 + 187 - 123 + 38 ^ -" ".length())) != 0) {
                                    return;
                                }
                            } else {
                                Object object2;
                                if (ArenaTask.lIlIIlI(hData.getObject(DataType.TEAM))) {
                                    object = this.arena.getRandomTeam();
                                    hData.setObject(DataType.TEAM, object);
                                    "".length();
                                    ((Team)object).getPlayers().add(player2);
                                    "".length();
                                }
                                object = (Team)hData.getObject(DataType.TEAM);
                                ((Team)object).getCached().clear();
                                ((Team)object).getPlayers().forEach(arg_0 -> ArenaTask.lambda$null$2((Team)object, arg_0));
                                location = ((Team)object).getSpawnUsable(player2).clone();
                                if (ArenaTask.lIlIIlI(((Team)object).getBalloon()) && ArenaTask.lIlIIII(hData.getString(DataType.BALLOON)) && ArenaTask.lIlIIII(this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON)))) {
                                    object2 = this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON));
                                    this.plugin.getBalloonManager().spawn(player2, new BalloonLocation(location.clone()).getLocation(), (Balloon)object2);
                                    ((Team)object).setBalloon((Balloon)object2);
                                }
                                hData.setObject(DataType.ARENA_SPAWN, location);
                                "".length();
                                object2 = this.plugin.getCagesManager().getCage(hData.getString(DataType.CAGE)).paste(location.clone());
                                this.arena.getCages().put(player2.getUniqueId(), (HCData)object2);
                                "".length();
                                this.plugin.getItemManager().getDefaultItems().get(lIllI[lllll[14]]).remove(player2);
                            }
                            player2.teleport(location.clone().add(0.5, 0.5, 0.5));
                            "".length();
                            player2.setGameMode(GameMode.ADVENTURE);
                            player2.closeInventory();
                            player2.updateInventory();
                            "".length();
                            if (-(0x78 ^ 0x7C) < 0) continue;
                            return;
                        }
                        this.generalTask = this.plugin.getSettings().getInt(lIllI[lllll[15]]);
                        this.arena.setLobby(lllll[0]);
                        this.plugin.getArenaManager().getArenaLobby().clear(this.arena.getWaitting());
                        "".length();
                        if (null != null) {
                            return;
                        }
                    }
                } else {
                    if (ArenaTask.lIIllIl(this.countdown.contains(this.generalTask) ? 1 : 0)) {
                        this.arena.getCached().forEach(player -> {
                            HData hData = this.plugin.getGameManager().getData((Player)player);
                            HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
                            player.sendMessage(this.plugin.text((Player)player, hConfiguration.getString(lIllI[lllll[44]]).replace(lIllI[lllll[45]], this.plugin.getUtil().getSeconds(this.generalTask)).replace(lIllI[lllll[46]], this.plugin.getUtil().formatted(this.generalTask, hData.getString(DataType.LANG)))));
                            this.plugin.getNmsInterface().sendTitle((Player)player, this.plugin.text((Player)player, hConfiguration.getString(lIllI[lllll[47]]).replace(lIllI[lllll[48]], this.plugin.getUtil().getSeconds(this.generalTask)).replace(lIllI[lllll[49]], this.plugin.getUtil().formatted(this.generalTask, hData.getString(DataType.LANG)))), this.plugin.text((Player)player, hConfiguration.getString(lIllI[lllll[50]]).replace(lIllI[lllll[51]], this.plugin.getUtil().getSeconds(this.generalTask)).replace(lIllI[lllll[52]], this.plugin.getUtil().formatted(this.generalTask, hData.getString(DataType.LANG)))), lllll[0], lllll[20], lllll[20]);
                            if (ArenaTask.lIlIIII(this.cooldownSound)) {
                                player.playSound(player.getLocation(), this.cooldownSound, 1.0f, 1.0f);
                            }
                        });
                    }
                    this.arena.getPlayers().forEach(player -> player.setLevel(this.generalTask));
                    if (ArenaTask.lIlIIIl(this.generalTask, lllll[1])) {
                        this.arena.getHealthVote().set();
                        this.arena.getChestVotes().set();
                        this.arena.getTimeVote().set();
                        this.arena.getProjectileVote().set();
                        this.arena.getEventVote().set();
                        Iterator<Player> iterator = this.arena.getPlayers().iterator();
                        while (ArenaTask.lIIllIl(iterator.hasNext() ? 1 : 0)) {
                            Object object;
                            Object object3;
                            Player player3 = iterator.next();
                            HData hData = this.plugin.getGameManager().getData(player3);
                            Location location = ((Location)hData.getObject(DataType.ARENA_SPAWN)).clone();
                            this.plugin.getCagesManager().getCage(hData.getString(DataType.CAGE)).remove(location.clone(), this.plugin.getCages().getBoolean(lIllI[lllll[16]]), this.arena.getCages().get(player3.getUniqueId()));
                            location.setYaw(player3.getLocation().getYaw());
                            location.setPitch(player3.getLocation().getPitch());
                            if (ArenaTask.lIIllll(this.arena.isPrivateRoom() ? 1 : 0)) {
                                if (ArenaTask.lIIllIl(this.arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                                    hData.addInteger(DataType.TEAM_PLAYED, lllll[1]);
                                    "".length();
                                    "".length();
                                    if (" ".length() <= 0) {
                                        return;
                                    }
                                } else if (ArenaTask.lIIllIl(this.arena.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                                    hData.addInteger(DataType.RANKED_PLAYED, lllll[1]);
                                    "".length();
                                    hData.addInteger(DataType.ELO, this.plugin.getRanks().getInt(lIllI[lllll[17]]));
                                    "".length();
                                    "".length();
                                    if (-" ".length() >= "  ".length()) {
                                        return;
                                    }
                                } else {
                                    hData.addInteger(DataType.SOLO_PLAYED, lllll[1]);
                                    "".length();
                                }
                                hData.getEconomy().addCoins(this.plugin.getSettings().getInt(lIllI[lllll[18]]) * this.plugin.getUtil().getPointsMultiplier(player3));
                                hData.addDouble(DataType.EXPERIENCE, this.plugin.getSettings().getDouble(lIllI[lllll[19]]));
                                "".length();
                            }
                            player3.teleport(location.clone().add(0.5, 0.2, 0.5));
                            "".length();
                            player3.setGameMode(GameMode.SURVIVAL);
                            player3.closeInventory();
                            player3.setMaxHealth(this.getHealth());
                            player3.setHealth(player3.getMaxHealth());
                            player3.setFoodLevel(lllll[20]);
                            player3.setSaturation(0.0f);
                            player3.setAllowFlight(lllll[0]);
                            player3.setFlying(lllll[0]);
                            player3.setExp(0.0f);
                            player3.setFireTicks(lllll[0]);
                            player3.getEnderChest().clear();
                            player3.getInventory().clear();
                            player3.getInventory().setHeldItemSlot(lllll[0]);
                            hData.startTimePlayed();
                            if (ArenaTask.lIlIIII(hData.getString(DataType.KIT)) && ArenaTask.lIIllIl(this.plugin.getKitsManager().getKits().containsKey(hData.getString(DataType.KIT)) ? 1 : 0)) {
                                object3 = this.plugin.getKitsManager().getKit(hData.getString(DataType.KIT));
                                if (ArenaTask.lIIllll(((Kit)object3).getArenaTypes().contains((Object)this.arena.getArenaType()) ? 1 : 0)) {
                                    "".length();
                                    if ((0x55 ^ 0x51) >= "  ".length()) continue;
                                    return;
                                }
                                ((Kit)object3).build(player3);
                            }
                            object3 = this.plugin.getMessages(hData.getString(DataType.LANG));
                            Object object4 = object3.getStringList(lIllI[lllll[20]]).iterator();
                            while (ArenaTask.lIIllIl(object4.hasNext() ? 1 : 0)) {
                                object = object4.next();
                                if (ArenaTask.lIIllIl(((String)object).contains(lIllI[lllll[21]]) ? 1 : 0)) {
                                    int n = lllll[1];
                                    if (!ArenaTask.lIIllIl(this.arena.getChestVotes().get().equalsIgnoreCase(this.arena.getChestVotes().getDefaultVote()) ? 1 : 0) || ArenaTask.lIlIIll(this.arena.getChestVotes().getVotes().get(this.arena.getChestVotes().get()), lllll[1])) {
                                        player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[22]]).replace(lIllI[lllll[23]], this.arena.getChestVotes().get()).replace(lIllI[lllll[24]], String.valueOf(this.arena.getChestVotes().getVotes().get(this.arena.getChestVotes().get()))))));
                                        n = lllll[0];
                                    }
                                    if (!ArenaTask.lIIllIl(this.arena.getTimeVote().get().equalsIgnoreCase(this.arena.getTimeVote().getDefaultVote()) ? 1 : 0) || ArenaTask.lIlIIll(this.arena.getTimeVote().getVotes().get(this.arena.getTimeVote().get()), lllll[1])) {
                                        player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[25]]).replace(lIllI[lllll[26]], object3.getString(String.valueOf(new StringBuilder().append(lIllI[lllll[27]]).append(this.arena.getTimeVote().get().toUpperCase())))).replace(lIllI[lllll[28]], String.valueOf(this.arena.getTimeVote().getVotes().get(this.arena.getTimeVote().get()))))));
                                        n = lllll[0];
                                    }
                                    if (!ArenaTask.lIIllIl(this.arena.getHealthVote().get().equalsIgnoreCase(this.arena.getHealthVote().getDefaultVote()) ? 1 : 0) || ArenaTask.lIlIIll(this.arena.getHealthVote().getVotes().get(this.arena.getHealthVote().get()), lllll[1])) {
                                        player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[29]]).replace(lIllI[lllll[30]], object3.getString(String.valueOf(new StringBuilder().append(lIllI[lllll[31]]).append(this.arena.getHealthVote().get().toUpperCase())))).replace(lIllI[lllll[32]], String.valueOf(this.arena.getHealthVote().getVotes().get(this.arena.getHealthVote().get()))))));
                                        n = lllll[0];
                                    }
                                    if (!ArenaTask.lIIllIl(this.arena.getProjectileVote().get().equalsIgnoreCase(this.arena.getProjectileVote().getDefaultVote()) ? 1 : 0) || ArenaTask.lIlIIll(this.arena.getProjectileVote().getVotes().get(this.arena.getProjectileVote().get()), lllll[1])) {
                                        player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[33]]).replace(lIllI[lllll[34]], object3.getString(String.valueOf(new StringBuilder().append(lIllI[lllll[35]]).append(this.arena.getProjectileVote().get().toUpperCase())))).replace(lIllI[lllll[36]], String.valueOf(this.arena.getProjectileVote().getVotes().get(this.arena.getProjectileVote().get()))))));
                                        n = lllll[0];
                                    }
                                    if (!ArenaTask.lIIllIl(this.arena.getEventVote().get().equalsIgnoreCase(this.arena.getEventVote().getDefaultVote()) ? 1 : 0) || ArenaTask.lIlIIll(this.arena.getEventVote().getVotes().get(this.arena.getEventVote().get()), lllll[1])) {
                                        player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[37]]).replace(lIllI[lllll[38]], object3.getString(String.valueOf(new StringBuilder().append(lIllI[lllll[39]]).append(this.arena.getEventVote().get().toUpperCase())))).replace(lIllI[lllll[40]], String.valueOf(this.arena.getEventVote().getVotes().get(this.arena.getEventVote().get()))))));
                                        n = lllll[0];
                                    }
                                    if (ArenaTask.lIIllIl(n)) {
                                        player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[41]]))));
                                    }
                                    "".length();
                                    if (null != null) {
                                        return;
                                    }
                                } else {
                                    player3.sendMessage(CenterMessage.getCenteredMessage(this.plugin.text(player3, (String)object)));
                                }
                                "".length();
                                if (((0x55 ^ 1) & ~(0xD6 ^ 0x82)) < " ".length()) continue;
                                return;
                            }
                            if (ArenaTask.lIlIIII(this.startSound)) {
                                player3.playSound(player3.getLocation(), this.startSound, 1.0f, 1.0f);
                            }
                            this.arena.setMostWanted(this.plugin.getGameManager().getMostWanted(this.arena));
                            this.plugin.getNmsInterface().sendTitle(player3, this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllI[lllll[42]])), this.getSubtitleStart(hData), lllll[0], lllll[40], lllll[20]);
                            this.plugin.getNmsInterface().sendActionBar(player3, lIllI[lllll[43]]);
                            if (ArenaTask.lIIllIl(this.plugin.getPerkManager().hasPerk(player3, PerkType.RESISTANCE_BOOST) ? 1 : 0) && ArenaTask.lIIllIl(((Perk)(object4 = this.plugin.getPerkManager().getPerk(hData.getString(DataType.PERK)))).getArenaTypes().contains((Object)this.arena.getArenaType()) ? 1 : 0)) {
                                object = ((Perk)object4).getLevel(Integer.parseInt(hData.getHasMap(DataType.PURCHASED_PERKS).get(PerkType.RESISTANCE_BOOST.name())));
                                if (ArenaTask.lIlIlII(ArenaTask.lIIlllI(Math.random() * 100.0, ((PerkLevel)object).getPercent()))) {
                                    player3.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, ((PerkLevel)object).getSeconds() * lllll[20], lllll[1]));
                                    "".length();
                                }
                            }
                            "".length();
                            if ("   ".length() >= 0) continue;
                            return;
                        }
                        this.arena.getCached().forEach(player -> {
                            this.plugin.getNametagAPI().save((Player)player);
                            this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> this.plugin.getNametagAPI().update((Player)player), 5L);
                            "".length();
                        });
                        Bukkit.getWorld((String)this.arena.getName()).setTime(this.getTime());
                        this.arena.setMatchEvent((MatchEvent)this.getMatchEvent().clone());
                        if (ArenaTask.lIlIIII(this.arena.getMatchEvent())) {
                            this.arena.getMatchEvent().execute(this.arena);
                        }
                        this.arena.setArenaState(ArenaState.INGAME);
                        "".length();
                        if ("   ".length() != "   ".length()) {
                            return;
                        }
                    }
                }
            } else if (ArenaTask.lIIllIl(this.arena.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
                this.gameTask += lllll[1];
                "".length();
                if (((0xA7 ^ 0xBE ^ (0x37 ^ 0x11)) & (0x59 ^ 0x2C ^ (0x3A ^ 0x70) ^ -" ".length())) != 0) {
                    return;
                }
            } else if (ArenaTask.lIIllIl(this.arena.isArenaState(ArenaState.END) ? 1 : 0)) {
                this.generalTask -= lllll[1];
                if (ArenaTask.lIlIIIl(this.generalTask, lllll[1])) {
                    this.plugin.getServer().getPluginManager().callEvent((Event)new GameRestartEvent(this.arena));
                }
            }
        }, 20L, 20L);
    }

    private static boolean lIIllIl(int n) {
        return n != 0;
    }

    private static void lIIIIII() {
        lIllI = new String[lllll[58]];
        ArenaTask.lIllI[ArenaTask.lllll[0]] = ArenaTask.lIllIl("GMl/MsLAzQPgRe7TcyAe4IDHE2DAeyJU", "JrllW");
        ArenaTask.lIllI[ArenaTask.lllll[1]] = ArenaTask.lIllIl("ICew7CXb1o6mYgvldpjZkKoQ0HXE5m5vwLawNHHVWqQ=", "RaRQK");
        ArenaTask.lIllI[ArenaTask.lllll[2]] = ArenaTask.lIllIl("iO066PO11EReQGXbt4STXhY0MymczoFOfrOSc6l/NW4=", "vllYk");
        ArenaTask.lIllI[ArenaTask.lllll[3]] = ArenaTask.lIlllI("GQsXCykZOxEAOR4NDAI+RBcWBD8e", "jdbeM");
        ArenaTask.lIllI[ArenaTask.lllll[4]] = ArenaTask.lIllll("r6RGuSxb9hTk5IvcokgTrTj7Ps8+IRCS", "iAXbi");
        ArenaTask.lIllI[ArenaTask.lllll[5]] = ArenaTask.lIlllI("NyYOJgAwPwkNGyU9BzcN", "DSlRi");
        ArenaTask.lIllI[ArenaTask.lllll[6]] = ArenaTask.lIlllI("OTM7PjE+KjwVLC8nNA==", "JFYJX");
        ArenaTask.lIllI[ArenaTask.lllll[7]] = ArenaTask.lIllll("71wQMgLEaRZV36G8puI0BA==", "ukwWs");
        ArenaTask.lIllI[ArenaTask.lllll[8]] = ArenaTask.lIllll("xN/NYZzT69rDPLHTT1ylXA==", "iCDww");
        ArenaTask.lIllI[ArenaTask.lllll[9]] = ArenaTask.lIllIl("ilhLfUB+kuo=", "diKJz");
        ArenaTask.lIllI[ArenaTask.lllll[10]] = ArenaTask.lIllIl("XTIFaqtOnZoyS0GcD2SEPw==", "VLlfF");
        ArenaTask.lIllI[ArenaTask.lllll[11]] = ArenaTask.lIllll("iMLkLxDRM2I=", "UBowJ");
        ArenaTask.lIllI[ArenaTask.lllll[12]] = ArenaTask.lIllll("7ARVq4Y4w7w=", "AiGSw");
        ArenaTask.lIllI[ArenaTask.lllll[13]] = ArenaTask.lIllIl("veZKvCdOuShYOCs6mk9w9GrGVD3pFtY3vDS60hr9d5E=", "pgPNR");
        ArenaTask.lIllI[ArenaTask.lllll[14]] = ArenaTask.lIllll("1HM+/cDshVBlVQXlhVo8lw==", "nTHCv");
        ArenaTask.lIllI[ArenaTask.lllll[15]] = ArenaTask.lIlllI("ISwSABMmKBUfJTsqEkU/ISwTHyU7Kj4NOTkh", "UMakL");
        ArenaTask.lIllI[ArenaTask.lllll[16]] = ArenaTask.lIllIl("2KwTMJKH7qhyaJkDObUxIA==", "DArNj");
        ArenaTask.lIllI[ArenaTask.lllll[17]] = ArenaTask.lIllll("9pDgHJWQtXgggUaXh7BDlPAK77/5bXfO", "oHsNt");
        ArenaTask.lIllI[ArenaTask.lllll[18]] = ArenaTask.lIlllI("Iw0ELAEgPR4nAScLAyUGfRIIMCo0AwAn", "SbmBu");
        ArenaTask.lIllI[ArenaTask.lllll[19]] = ArenaTask.lIllIl("ESdnUKI+/DQl/617FZWUup4E2gWpy7pz", "aGYPs");
        ArenaTask.lIllI[ArenaTask.lllll[20]] = ArenaTask.lIllIl("q2vnxRfdGKpkZ1YIuqoLtg==", "qxKoF");
        ArenaTask.lIllI[ArenaTask.lllll[21]] = ArenaTask.lIlllI("cTQFGAY+HQcJED4jDQkQcw==", "MBjlc");
        ArenaTask.lIllI[ArenaTask.lllll[22]] = ArenaTask.lIllll("011Z/+xswJhdjiUepFAjKqu+snM44jSy", "zMnby");
        ArenaTask.lIllI[ArenaTask.lllll[23]] = ArenaTask.lIllll("+iX2dULsAKM=", "sfAOa");
        ArenaTask.lIllI[ArenaTask.lllll[24]] = ArenaTask.lIlllI("fgc6GwYxTw==", "BqUoc");
        ArenaTask.lIllI[ArenaTask.lllll[25]] = ArenaTask.lIllll("1yJQZDyEeTep4xezEJFsWrToT0kMrKQO", "Cwyku");
        ArenaTask.lIllI[ArenaTask.lllll[26]] = ArenaTask.lIllIl("D+8uxtz6C7s=", "UNvED");
        ArenaTask.lIllI[ArenaTask.lllll[27]] = ArenaTask.lIllIl("x56+MIIQgHsHcjSqP9Zrgg==", "hIqxk");
        ArenaTask.lIllI[ArenaTask.lllll[28]] = ArenaTask.lIlllI("fz45HDAwdg==", "CHVhU");
        ArenaTask.lIllI[ArenaTask.lllll[29]] = ArenaTask.lIllIl("sIfXiGDvhEjfulK4AKp9FGkLQ7Az0Ahe", "LOVWZ");
        ArenaTask.lIllI[ArenaTask.lllll[30]] = ArenaTask.lIlllI("dyQxDwx1", "KJPbi");
        ArenaTask.lIllI[ArenaTask.lllll[31]] = ArenaTask.lIllll("1a33ApZZ9Iw7ldFR9URqAuUUlnWStmmy", "JAAfi");
        ArenaTask.lIllI[ArenaTask.lllll[32]] = ArenaTask.lIllll("7u0MEQIUoF8=", "WxlvM");
        ArenaTask.lIllI[ArenaTask.lllll[33]] = ArenaTask.lIllIl("P3dCeLQY2U/Mb9a1wLkBKMe5CfkV96DhyV4WY1Gp3vM=", "pHPtR");
        ArenaTask.lIllI[ArenaTask.lllll[34]] = ArenaTask.lIlllI("ZCkuNzVm", "XGOZP");
        ArenaTask.lIllI[ArenaTask.lllll[35]] = ArenaTask.lIllll("3E90CixVjDp/tX0m2Nu3istRJZpvX5LH", "RLixk");
        ArenaTask.lIllI[ArenaTask.lllll[36]] = ArenaTask.lIllll("UA9Nlnaom18=", "dOzDk");
        ArenaTask.lIllI[ArenaTask.lllll[37]] = ArenaTask.lIlllI("NQo8Bi4/CjxbOTcbKgZhPRkqGzsr", "XoOuO");
        ArenaTask.lIllI[ArenaTask.lllll[38]] = ArenaTask.lIllll("czbHUkUN9EI=", "kuQNf");
        ArenaTask.lIllI[ArenaTask.lllll[39]] = ArenaTask.lIlllI("CikFJBkAKQV5HREpGCMLSQ==", "gLvWx");
        ArenaTask.lIllI[ArenaTask.lllll[40]] = ArenaTask.lIllll("XVj1lsSs8Os=", "zjdOu");
        ArenaTask.lIllI[ArenaTask.lllll[41]] = ArenaTask.lIllll("E1voG2+4Cc9+EbvbtNAKrsmIdrV2O+vP", "NVrRY");
        ArenaTask.lIllI[ArenaTask.lllll[42]] = ArenaTask.lIllIl("T7sxpTWvFtAZw4AEdnfqwN1LFU/wtIi+", "OJFzx");
        ArenaTask.lIllI[ArenaTask.lllll[43]] = ArenaTask.lIllIl("TlBUVP9YDR0=", "jIbpe");
        ArenaTask.lIllI[ArenaTask.lllll[44]] = ArenaTask.lIllIl("fdf5hP7b2n5hVciErzZTsrVX3Yt1I/7p", "lRkKO");
        ArenaTask.lIllI[ArenaTask.lllll[45]] = ArenaTask.lIllll("UlwERgr4W5vhHPm5FGyp1Q==", "cxfXZ");
        ArenaTask.lIllI[ArenaTask.lllll[46]] = ArenaTask.lIllIl("1cHDdvjm+Q+PZuBrelW4fy6BwntKXD73", "WFIHe");
        ArenaTask.lIllI[ArenaTask.lllll[47]] = ArenaTask.lIlllI("LjMmPispdCEmLyguOzwpdC47JiI/", "ZZRRN");
        ArenaTask.lIllI[ArenaTask.lllll[48]] = ArenaTask.lIllIl("BIxJ5cN2YR2XVqVlqCTvLw==", "XkGXY");
        ArenaTask.lIllI[ArenaTask.lllll[49]] = ArenaTask.lIlllI("cjoVDRY6IA8LOzogDAk7KCYTAQU6dw==", "NIald");
        ArenaTask.lIllI[ArenaTask.lllll[50]] = ArenaTask.lIllll("t6Eq6raLD3kN2Pr/V+OfWTi6pH3iwAHTUhRtSJ6QhRc=", "CoUHp");
        ArenaTask.lIllI[ArenaTask.lllll[51]] = ArenaTask.lIllll("XoDDd1YTJ65CAesDQEG+Lw==", "lMZpr");
        ArenaTask.lIllI[ArenaTask.lllll[52]] = ArenaTask.lIlllI("TCslKyAEMT8tDQQxPC8NFjcjJzMEZg==", "pXQJR");
        ArenaTask.lIllI[ArenaTask.lllll[53]] = ArenaTask.lIllIl("JsfwrMUXUU2m6E2pNfSh/USe2dSjcelKg8LmyqQrE3Y=", "orWdD");
        ArenaTask.lIllI[ArenaTask.lllll[54]] = ArenaTask.lIllll("c8F65A4q2Ceqdfp/oBqWiA==", "zXCwB");
        ArenaTask.lIllI[ArenaTask.lllll[55]] = ArenaTask.lIllll("1hJy992ePnoUMdsOg/AQ6GE6mor1JKEt", "SMxvU");
        ArenaTask.lIllI[ArenaTask.lllll[56]] = ArenaTask.lIlllI("ECwiAQ8XayIIBgE1OR8eDSsxQx4NMToI", "dEVmj");
        ArenaTask.lIllI[ArenaTask.lllll[57]] = ArenaTask.lIlllI("Jx4hDSwgWSEEJTYHOhM9OhkyTzomFSEIPT8S", "SwUaI");
    }

    static {
        ArenaTask.lIIllII();
        ArenaTask.lIIIIII();
    }

    private static boolean lIlIlII(int n) {
        return n < 0;
    }

    private static boolean lIIllll(int n) {
        return n == 0;
    }

    private static boolean lIlIIll(int n, int n2) {
        return n >= n2;
    }

    private double getHealth() {
        String string = this.arena.getHealthVote().get();
        if (ArenaTask.lIIllIl(string.equalsIgnoreCase(lIllI[lllll[9]]) ? 1 : 0)) {
            return 40.0;
        }
        if (ArenaTask.lIIllIl(string.equalsIgnoreCase(lIllI[lllll[10]]) ? 1 : 0)) {
            return 10.0;
        }
        return 20.0;
    }

    public ArenaTask(HSkyWars hSkyWars, Arena arena) {
        this.taskID = lllll[0];
        this.plugin = hSkyWars;
        this.arena = arena;
        this.countdown = hSkyWars.getSettings().getIntList(lIllI[lllll[0]]);
        if (ArenaTask.lIIllIl(this.plugin.getNmsInterface().isSound(this.plugin.getSettings().getString(lIllI[lllll[1]])) ? 1 : 0)) {
            this.cooldownSound = Sound.valueOf((String)this.plugin.getSettings().getString(lIllI[lllll[2]]).toUpperCase());
            "".length();
            if (-" ".length() == ((0x26 ^ 0x7F ^ (2 ^ 0x72)) & (0xFB ^ 0xBB ^ (0x4D ^ 0x24) ^ -" ".length()))) {
                throw null;
            }
        } else {
            this.cooldownSound = null;
        }
        if (ArenaTask.lIIllIl(this.plugin.getNmsInterface().isSound(this.plugin.getSettings().getString(lIllI[lllll[3]])) ? 1 : 0)) {
            this.startSound = Sound.valueOf((String)this.plugin.getSettings().getString(lIllI[lllll[4]]).toUpperCase());
            "".length();
            if ("   ".length() == 0) {
                throw null;
            }
        } else {
            this.startSound = null;
        }
        this.reset();
    }

    public void setTaskID(int n) {
        this.taskID = n;
    }

    private String getSubtitleStart(HData hData) {
        String string;
        switch (1.$SwitchMap$com$axeelheaven$hskywars$arenas$ArenaType[this.arena.getArenaType().ordinal()]) {
            case 1: {
                string = lIllI[lllll[5]];
                "".length();
                if ("  ".length() > 0) break;
                return null;
            }
            case 2: {
                string = lIllI[lllll[6]];
                "".length();
                if (((0x42 ^ 0x7B) & ~(0x9F ^ 0xA6)) == 0) break;
                return null;
            }
            default: {
                string = lIllI[lllll[7]];
            }
        }
        return this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(lIllI[lllll[8]]).append(string)));
    }

    private static String lIlllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllll[0];
        while (ArenaTask.lIlIIIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public void setGeneralTask(int n) {
        this.generalTask = n;
    }

    private static boolean lIlIIII(Object object) {
        return object != null;
    }

    public void reset() {
        this.generalTask = this.plugin.getSettings().getInt(lIllI[lllll[13]]);
        this.gameTask = lllll[0];
        if (ArenaTask.lIIllIl(this.taskID)) {
            this.plugin.getServer().getScheduler().cancelTask(this.taskID);
        }
        this.started = lllll[0];
        this.taskID = lllll[0];
    }

    public boolean isStarted() {
        return this.started;
    }

    private static String lIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIIIl(int n, int n2) {
        return n < n2;
    }

    private static /* synthetic */ void lambda$null$2(Team team, Player player) {
        team.getCached().add(player);
        "".length();
    }
}

