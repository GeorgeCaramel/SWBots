/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.event.player.PlayerChangedWorldEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerTeleportEvent
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.custom.hologram;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.HologramClickEvent;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.tops.Top;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.plugin.Plugin;

public class HologramManager
implements Listener {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIllIlllI;
    private final /* synthetic */ HashMap<Location, Hologram> holograms;
    private final /* synthetic */ List<Hologram> tops;
    private final /* synthetic */ List<Hologram> team;
    private final /* synthetic */ HashMap<Player, Long> cooldown;
    private static final /* synthetic */ String[] lIllIlIll;
    private /* synthetic */ Class<?> hologramClass;
    private final /* synthetic */ List<Hologram> solo;
    private final /* synthetic */ List<Hologram> ranked;
    private final /* synthetic */ Sound clickSound;

    private void check(Player player) {
        this.holograms.forEach((location, hologram) -> {
            if (HologramManager.lIIIIllllIl(player.isOnline() ? 1 : 0) && HologramManager.lIIIIlllIlI(hologram.getRender().contains(player) ? 1 : 0)) {
                hologram.getRender().remove(player);
                "".length();
                "".length();
                if (-(0x76 ^ 0x7C ^ (0xCA ^ 0xC5)) >= 0) {
                    return;
                }
            } else if (HologramManager.lIIIIllllIl(player.getWorld().equals(hologram.getLocation().getWorld()) ? 1 : 0)) {
                if (HologramManager.lIIIIlllIlI(hologram.getRender().contains(player) ? 1 : 0)) {
                    hologram.delete(player).getRender().remove(player);
                    "".length();
                    "".length();
                    if (" ".length() == 0) {
                        return;
                    }
                }
            } else if (HologramManager.lIIIIllllll(HologramManager.lIIIlIIIIII(player.getLocation().distance(hologram.getLocation()), 60.0)) && HologramManager.lIIIIllllIl(hologram.getRender().contains(player) ? 1 : 0)) {
                hologram.display(player).getRender().add(player);
                "".length();
                "".length();
                if (((" ".length() ^ (0x76 ^ 0x58)) & (0xBF ^ 0xC3 ^ (0x57 ^ 4) ^ -" ".length())) != 0) {
                    return;
                }
            } else if (HologramManager.lIIIlIIIIlI(HologramManager.lIIIlIIIIIl(player.getLocation().distance(hologram.getLocation()), 60.0)) && HologramManager.lIIIIlllIlI(hologram.getRender().contains(player) ? 1 : 0)) {
                hologram.delete(player).getRender().remove(player);
                "".length();
            }
        });
    }

    private static boolean lIIIlIIIIlI(int n) {
        return n > 0;
    }

    private static String lIIIIlIllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllIlllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllIlllI[0];
        while (HologramManager.lIIIlIIIIll(n3, n2)) {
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

    private static int lIIIIlllllI(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    private static boolean lIIIlIIIIll(int n, int n2) {
        return n < n2;
    }

    public HologramManager(HSkyWars hSkyWars) {
        Location location;
        String string;
        this.plugin = hSkyWars;
        this.holograms = new HashMap();
        try {
            this.hologramClass = Class.forName(String.valueOf(new StringBuilder().append(lIllIlIll[lIllIlllI[0]]).append(hSkyWars.getMinecraftVersion())));
            "".length();
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.plugin.getLogger().log(Level.SEVERE, classNotFoundException.getMessage());
        }
        if ((0x3F ^ 0x6C ^ (0x39 ^ 0x6E)) < 0) {
            throw null;
        }
        this.cooldown = new HashMap();
        if (HologramManager.lIIIIlllIlI(hSkyWars.getNmsInterface().isSound(hSkyWars.getSettings().getString(lIllIlIll[lIllIlllI[1]])) ? 1 : 0)) {
            this.clickSound = Sound.valueOf((String)hSkyWars.getSettings().getString(lIllIlIll[lIllIlllI[2]]).toUpperCase());
            "".length();
            if (-"  ".length() >= 0) {
                throw null;
            }
        } else {
            this.clickSound = null;
        }
        this.solo = new ArrayList<Hologram>();
        Iterator<String> iterator = hSkyWars.getSettings().getStringList(lIllIlIll[lIllIlllI[3]]).iterator();
        while (HologramManager.lIIIIlllIlI(iterator.hasNext() ? 1 : 0)) {
            string = iterator.next();
            location = hSkyWars.getUtil().getLocationFormString(string);
            if (HologramManager.lIIIIlllIll(location)) {
                "".length();
                if (-" ".length() == -" ".length()) continue;
                throw null;
            }
            this.solo.add(this.createHologram(location));
            "".length();
            "".length();
            if (" ".length() != 0) continue;
            throw null;
        }
        this.team = new ArrayList<Hologram>();
        iterator = hSkyWars.getSettings().getStringList(lIllIlIll[lIllIlllI[4]]).iterator();
        while (HologramManager.lIIIIlllIlI(iterator.hasNext() ? 1 : 0)) {
            string = iterator.next();
            location = hSkyWars.getUtil().getLocationFormString(string);
            if (HologramManager.lIIIIlllIll(location)) {
                "".length();
                if (-(0x77 ^ 0x73) < 0) continue;
                throw null;
            }
            this.team.add(this.createHologram(location));
            "".length();
            "".length();
            if ((0x67 ^ 0x5B ^ (0x28 ^ 0x10)) <= (186 + 98 - 169 + 72 ^ 47 + 46 - -75 + 23)) continue;
            throw null;
        }
        this.ranked = new ArrayList<Hologram>();
        iterator = hSkyWars.getSettings().getStringList(lIllIlIll[lIllIlllI[5]]).iterator();
        while (HologramManager.lIIIIlllIlI(iterator.hasNext() ? 1 : 0)) {
            string = iterator.next();
            location = hSkyWars.getUtil().getLocationFormString(string);
            if (HologramManager.lIIIIlllIll(location)) {
                "".length();
                if (-(0xFA ^ 0x93 ^ (0x21 ^ 0x4C)) <= 0) continue;
                throw null;
            }
            this.ranked.add(this.createHologram(location));
            "".length();
            "".length();
            if (-" ".length() <= 0) continue;
            throw null;
        }
        this.tops = new ArrayList<Hologram>();
        iterator = hSkyWars.getSettings().getStringList(lIllIlIll[lIllIlllI[6]]).iterator();
        while (HologramManager.lIIIIlllIlI(iterator.hasNext() ? 1 : 0)) {
            string = iterator.next();
            location = hSkyWars.getUtil().getLocationFormString(string);
            if (HologramManager.lIIIIlllIll(location)) {
                "".length();
                if (null == null) continue;
                throw null;
            }
            Hologram hologram = this.createHologram(location);
            hologram.getData().put(lIllIlIll[lIllIlllI[7]], new HashMap());
            "".length();
            this.tops.add(hologram);
            "".length();
            "".length();
            if ((96 + 112 - 159 + 108 ^ 123 + 94 - 96 + 32) > "   ".length()) continue;
            throw null;
        }
        hSkyWars.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)hSkyWars, () -> Bukkit.getOnlinePlayers().forEach(this::check), 20L, 20L);
        "".length();
    }

    private static boolean lIIIIlllIlI(int n) {
        return n != 0;
    }

    private List<String> getStatsLines(Player player, String string2) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HData hData = this.plugin.getGameManager().getData(player);
        this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(String.valueOf(new StringBuilder().append(lIllIlIll[lIllIlllI[19]]).append(string2))).forEach(string -> {
            arrayList.add(this.plugin.text(player, (String)string));
            "".length();
        });
        return arrayList;
    }

    private static boolean lIIIIllllII(Object object) {
        return object != null;
    }

    private static String lIIIIlIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllIlllI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIllIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIIllllIl(int n) {
        return n == 0;
    }

    @EventHandler(ignoreCancelled=true)
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        Player player = playerJoinEvent.getPlayer();
        if (HologramManager.lIIIIllllII(this.plugin.getRankManager().getSeason().getHologram())) {
            this.plugin.getRankManager().getSeason().getHologram().setLines(player, this.plugin.getRankManager().getSeason().getLines(player));
            "".length();
        }
        if (HologramManager.lIIIIllllIl(this.solo.isEmpty() ? 1 : 0)) {
            this.solo.forEach(hologram -> {
                hologram.setLines(player, this.getStatsLines(player, lIllIlIll[lIllIlllI[33]]));
                "".length();
            });
        }
        if (HologramManager.lIIIIllllIl(this.team.isEmpty() ? 1 : 0)) {
            this.team.forEach(hologram -> {
                hologram.setLines(player, this.getStatsLines(player, lIllIlIll[lIllIlllI[32]]));
                "".length();
            });
        }
        if (HologramManager.lIIIIllllIl(this.ranked.isEmpty() ? 1 : 0)) {
            this.ranked.forEach(hologram -> {
                hologram.setLines(player, this.getStatsLines(player, lIllIlIll[lIllIlllI[31]]));
                "".length();
            });
        }
        if (HologramManager.lIIIIllllIl(this.tops.isEmpty() ? 1 : 0)) {
            this.tops.forEach(hologram -> {
                hologram.setLines(player, this.getTopLines(player, lIllIlIll[lIllIlllI[27]]));
                "".length();
                if (HologramManager.lIIIIllllIl(((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[28]])).containsKey(player) ? 1 : 0)) {
                    ((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[29]])).put(player, lIllIlIll[lIllIlllI[30]]);
                    "".length();
                }
            });
        }
        this.check(player);
    }

    public HashMap<Location, Hologram> getHolograms() {
        return this.holograms;
    }

    private static boolean lIIIIlllIll(Object object) {
        return object == null;
    }

    static {
        HologramManager.lIIIIlllIIl();
        HologramManager.lIIIIllIlll();
    }

    private List<String> getTopLines(Player player, String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HData hData = this.plugin.getGameManager().getData(player);
        this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(String.valueOf(new StringBuilder().append(lIllIlIll[lIllIlllI[20]]).append(string))).forEach(string2 -> {
            if (HologramManager.lIIIIlllIlI(string2.contains(lIllIlIll[lIllIlllI[21]]) ? 1 : 0)) {
                List<Top> list2 = this.plugin.getTopManager().getTops().get(string);
                if (HologramManager.lIIIIlllIlI(list2.isEmpty() ? 1 : 0)) {
                    arrayList.add(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIll[lIllIlllI[22]])));
                    "".length();
                    "".length();
                    if ("   ".length() != "   ".length()) {
                        return;
                    }
                } else {
                    Iterator<Top> iterator = list2.iterator();
                    while (HologramManager.lIIIIlllIlI(iterator.hasNext() ? 1 : 0)) {
                        Top top = iterator.next();
                        arrayList.add(this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIllIlIll[lIllIlllI[23]]).replace(lIllIlIll[lIllIlllI[24]], String.valueOf(top.getAmount())).replace(lIllIlIll[lIllIlllI[25]], top.getName()).replace(lIllIlIll[lIllIlllI[26]], String.valueOf(top.getPosition()))));
                        "".length();
                        "".length();
                        if ((0x4D ^ 0x49) > 0) continue;
                        return;
                    }
                }
                "".length();
                if ("   ".length() == 0) {
                    return;
                }
            } else {
                arrayList.add(this.plugin.text(player, (String)string2));
                "".length();
            }
        });
        return arrayList;
    }

    @EventHandler
    public void changeWorld(PlayerChangedWorldEvent playerChangedWorldEvent) {
        this.check(playerChangedWorldEvent.getPlayer());
    }

    private static int lIIIlIIIIIl(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    private static boolean lIIIIllllll(int n) {
        return n < 0;
    }

    public Hologram createHologram(Location location) {
        Hologram hologram = null;
        try {
            Class[] classArray = new Class[lIllIlllI[2]];
            classArray[HologramManager.lIllIlllI[0]] = HSkyWars.class;
            classArray[HologramManager.lIllIlllI[1]] = Location.class;
            Object[] objectArray = new Object[lIllIlllI[2]];
            objectArray[HologramManager.lIllIlllI[0]] = this.plugin;
            objectArray[HologramManager.lIllIlllI[1]] = location.clone();
            hologram = (Hologram)this.hologramClass.getConstructor(classArray).newInstance(objectArray);
            "".length();
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
        }
        if (-" ".length() >= "  ".length()) {
            return null;
        }
        if (HologramManager.lIIIIllllII(hologram)) {
            this.holograms.put(hologram.getLocation(), hologram);
            "".length();
        }
        return hologram;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent playerDeathEvent) {
        this.check(playerDeathEvent.getEntity());
    }

    private static void lIIIIllIlll() {
        lIllIlIll = new String[lIllIlllI[34]];
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[0]] = HologramManager.lIIIIlIlIlI("+kVWOLa0qghFbFT3PpOrE5YpotP4lRUax13fxckE3Hkjuw/KMMUv3TJEGIH6Btfp1WIJ89ucOaE=", "NAUoX");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[1]] = HologramManager.lIIIIlIllII("BQc0CzMFNzIAIwIBLwIkWAAuCTgRGiAICBUEKAY8", "vhAeW");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[2]] = HologramManager.lIIIIlIllII("FgM4BgwWMz4NHBEFIw8bSwQiBAcCHiwFNwYAJAsD", "elMhh");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[3]] = HologramManager.lIIIIlIlIlI("IvnlMoYT5dMaV2Qxkq/9eg==", "kyelU");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[4]] = HologramManager.lIIIIlIllIl("sqw0kqIvMpo+/zzOfFO8AA==", "ovOKu");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[5]] = HologramManager.lIIIIlIlIlI("Sd4K5RN8RZB+BMvlkZXONK4BJhMuqfR5", "qvWiq");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[6]] = HologramManager.lIIIIlIllII("BR0PAhwAHQIQRh0dHBA=", "irlch");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[7]] = HologramManager.lIIIIlIllII("JiMRCRIkPA==", "VOppw");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[8]] = HologramManager.lIIIIlIlIlI("/CvHRz/hh3g=", "VBfTF");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[9]] = HologramManager.lIIIIlIllIl("1hGEDri39lU=", "JhXUd");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[10]] = HologramManager.lIIIIlIlIlI("d1uE/vbbaDA=", "WmtOQ");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[11]] = HologramManager.lIIIIlIllIl("HnDyzdQr250=", "aWzEl");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[12]] = HologramManager.lIIIIlIllIl("VRa/JhjK7xM=", "OfjAM");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[13]] = HologramManager.lIIIIlIlIlI("dnno9M7Xu+w=", "MhzHI");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[14]] = HologramManager.lIIIIlIllII("KiMYDyMoPA==", "ZOyvF");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[15]] = HologramManager.lIIIIlIlIlI("gL4em70PvKM=", "lerWa");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[16]] = HologramManager.lIIIIlIlIlI("YW5wo0nGeX4=", "YAoWl");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[17]] = HologramManager.lIIIIlIlIlI("ixxdchqiuVc=", "RRcNo");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[18]] = HologramManager.lIIIIlIllII("GgkzMSQYFg==", "jeRHA");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[19]] = HologramManager.lIIIIlIlIlI("EFeQbKi8SaA5adK76uL2vA==", "zgNrS");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[20]] = HologramManager.lIIIIlIlIlI("zj/9Fm3jfzznJMZacT01rA==", "Omhfj");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[21]] = HologramManager.lIIIIlIllII("byIPORI2PAg3FyEqVA==", "SNjXv");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[22]] = HologramManager.lIIIIlIllII("Jw0VBSYtDRVYKy8JAhM1KAcHBCM5RhIZNxUNCwYzMw==", "JhfvG");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[23]] = HologramManager.lIIIIlIllII("Jis8FQIsKzxIDy4vKwMRKSEuFAc4YDsJExQiJggG", "KNOfc");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[24]] = HologramManager.lIIIIlIlIlI("wZZOs6wGug/rieqmLJuVbw==", "OMBdR");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[25]] = HologramManager.lIIIIlIlIlI("u6UUZR2tqqo=", "ZIRCV");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[26]] = HologramManager.lIIIIlIlIlI("UJBwr7QQR6i7rsiE9XpuMw==", "VdCxE");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[27]] = HologramManager.lIIIIlIlIlI("06MN5zhJkLU=", "CPWOz");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[28]] = HologramManager.lIIIIlIllIl("siroFJZ4/as=", "nuEYh");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[29]] = HologramManager.lIIIIlIllIl("lM6yZVRcB+Y=", "DIaPW");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[30]] = HologramManager.lIIIIlIllII("BiIFGRo=", "mKiui");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[31]] = HologramManager.lIIIIlIllIl("GDQfnQQJxns=", "eaQFi");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[32]] = HologramManager.lIIIIlIllII("HzcYBw==", "kRyjz");
        HologramManager.lIllIlIll[HologramManager.lIllIlllI[33]] = HologramManager.lIIIIlIlIlI("QsBqjtDcliY=", "JANPv");
    }

    private static void lIIIIlllIIl() {
        lIllIlllI = new int[35];
        HologramManager.lIllIlllI[0] = (0x28 ^ 0x12 ^ (0x4E ^ 0x42)) & (0x6D ^ 0x30 ^ (0xD8 ^ 0xB3) ^ -" ".length());
        HologramManager.lIllIlllI[1] = " ".length();
        HologramManager.lIllIlllI[2] = "  ".length();
        HologramManager.lIllIlllI[3] = "   ".length();
        HologramManager.lIllIlllI[4] = 156 + 170 - 243 + 88 ^ 23 + 114 - 58 + 96;
        HologramManager.lIllIlllI[5] = 0xD7 ^ 0xA7 ^ (0x33 ^ 0x46);
        HologramManager.lIllIlllI[6] = 0xE ^ 0x41 ^ (0xD8 ^ 0x91);
        HologramManager.lIllIlllI[7] = 0x73 ^ 0x74;
        HologramManager.lIllIlllI[8] = 0x59 ^ 0x51;
        HologramManager.lIllIlllI[9] = 0xB5 ^ 0xBC;
        HologramManager.lIllIlllI[10] = 4 ^ 0xE;
        HologramManager.lIllIlllI[11] = 0x3A ^ 0x31;
        HologramManager.lIllIlllI[12] = 164 + 92 - 224 + 143 ^ 122 + 19 - 14 + 36;
        HologramManager.lIllIlllI[13] = 0xC9 ^ 0xC4;
        HologramManager.lIllIlllI[14] = 0xB3 ^ 0xBD;
        HologramManager.lIllIlllI[15] = 0xF9 ^ 0xA5 ^ (0x5C ^ 0xF);
        HologramManager.lIllIlllI[16] = 66 + 34 - -62 + 0 ^ 166 + 17 - 139 + 134;
        HologramManager.lIllIlllI[17] = 0x4B ^ 0x71 ^ (0x3F ^ 0x14);
        HologramManager.lIllIlllI[18] = 0x9E ^ 0x8C;
        HologramManager.lIllIlllI[19] = 0x71 ^ 0x62;
        HologramManager.lIllIlllI[20] = 88 + 96 - 77 + 48 ^ 109 + 129 - 223 + 128;
        HologramManager.lIllIlllI[21] = 0xB ^ 0x1E ^ (0x54 ^ 0x37) & ~(0x39 ^ 0x5A);
        HologramManager.lIllIlllI[22] = 0x5F ^ 0x65 ^ (0xEE ^ 0xC2);
        HologramManager.lIllIlllI[23] = 0x47 ^ 0x50;
        HologramManager.lIllIlllI[24] = 0x39 ^ 0x21;
        HologramManager.lIllIlllI[25] = 0x1D ^ 4;
        HologramManager.lIllIlllI[26] = 0x47 ^ 0x5D;
        HologramManager.lIllIlllI[27] = 0x15 ^ 0xE;
        HologramManager.lIllIlllI[28] = 0x64 ^ 0x50 ^ (0x89 ^ 0xA1);
        HologramManager.lIllIlllI[29] = 0xF1 ^ 0x9C ^ (0xB2 ^ 0xC2);
        HologramManager.lIllIlllI[30] = 59 + 78 - 24 + 15 ^ 29 + 155 - 160 + 134;
        HologramManager.lIllIlllI[31] = 0x36 ^ 0x29;
        HologramManager.lIllIlllI[32] = 0x18 ^ 0x38;
        HologramManager.lIllIlllI[33] = 0x63 ^ 0x42;
        HologramManager.lIllIlllI[34] = 0x10 ^ 0x2B ^ (0x45 ^ 0x5C);
    }

    @EventHandler
    public void onClick(HologramClickEvent hologramClickEvent) {
        Player player = hologramClickEvent.getPlayer();
        Hologram hologram = hologramClickEvent.getHologramInterface();
        if (HologramManager.lIIIIlllIlI(this.tops.contains(hologram) ? 1 : 0)) {
            if (HologramManager.lIIIIlllIlI(this.cooldown.containsKey(player) ? 1 : 0) && HologramManager.lIIIIllllll(HologramManager.lIIIIlllllI(System.currentTimeMillis(), this.cooldown.get(player)))) {
                return;
            }
            if (HologramManager.lIIIIlllIlI(hologram.getData().containsKey(lIllIlIll[lIllIlllI[8]]) ? 1 : 0)) {
                String string = (String)((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[9]])).get(player);
                if (HologramManager.lIIIIlllIlI(string.equalsIgnoreCase(lIllIlIll[lIllIlllI[10]]) ? 1 : 0)) {
                    ((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[11]])).put(player, lIllIlIll[lIllIlllI[12]]);
                    "".length();
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else if (HologramManager.lIIIIlllIlI(string.equalsIgnoreCase(lIllIlIll[lIllIlllI[13]]) ? 1 : 0)) {
                    ((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[14]])).put(player, lIllIlIll[lIllIlllI[15]]);
                    "".length();
                    "".length();
                    if ("  ".length() < 0) {
                        return;
                    }
                } else {
                    ((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[16]])).put(player, lIllIlIll[lIllIlllI[17]]);
                    "".length();
                }
                hologram.setLines(player, this.getTopLines(player, (String)((HashMap)hologram.getData().get(lIllIlIll[lIllIlllI[18]])).get(player))).update(player);
                "".length();
                if (HologramManager.lIIIIllllII(this.clickSound)) {
                    player.playSound(player.getLocation(), this.clickSound, 1.0f, 1.0f);
                }
                this.cooldown.put(player, System.currentTimeMillis() + 500L);
                "".length();
            }
        }
    }

    @EventHandler
    public void onTeleport(PlayerTeleportEvent playerTeleportEvent) {
        this.check(playerTeleportEvent.getPlayer());
    }

    private static String lIIIIlIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIllIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static int lIIIlIIIIII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }
}

