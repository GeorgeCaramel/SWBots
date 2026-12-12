/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LeashHitch
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.scheduler.BukkitTask
 */
package com.axeelheaven.hskywars.options.balloons;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.balloons.Balloon;
import com.axeelheaven.hskywars.options.balloons.BalloonData;
import com.axeelheaven.hskywars.util.NBTEditor;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LeashHitch;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class BalloonManager {
    private final /* synthetic */ HashMap<UUID, BalloonData> data;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIllIlII;
    private final /* synthetic */ HashMap<String, Balloon> balloons;
    private static final /* synthetic */ String[] lIIIIIlIl;

    private static String lIllIIlIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIllIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIllIlII[0];
        while (BalloonManager.llIlllIlIl(n3, n2)) {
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

    public Balloon getBalloon(String string) {
        Iterator<Balloon> iterator = this.balloons.values().iterator();
        while (BalloonManager.llIllIlIII(iterator.hasNext() ? 1 : 0)) {
            Balloon balloon = iterator.next();
            if (BalloonManager.llIllIlIII(balloon.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return balloon;
            }
            "".length();
            if ((0x1C ^ 0x2F ^ (0xB2 ^ 0x85)) > 0) continue;
            return null;
        }
        return null;
    }

    public HashMap<String, Balloon> getBalloons() {
        return this.balloons;
    }

    private static boolean llIllIllIl(Object object) {
        return object == null;
    }

    public HashMap<UUID, BalloonData> getData() {
        return this.data;
    }

    private static boolean llIlllIIII(int n) {
        return n == 0;
    }

    private static void lIlllIIIII() {
        lIIIIIlIl = new String[lIIllIlII[26]];
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[0]] = BalloonManager.lIllIIlIII("AQ0eGzgMAgE=", "clrwW");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[1]] = BalloonManager.lIllIIlIII("EBMYGBgdHAda", "rrttw");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[2]] = BalloonManager.lIllIIllII("Qdnr3+vi9b8=", "RlaiM");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[3]] = BalloonManager.lIllIIllII("Kugp7j/8G3RgCvU9HPshGw==", "qHoIl");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[4]] = BalloonManager.lIllIIlIII("VxsrDzIK", "ysNnV");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[5]] = BalloonManager.lIllIlIIlI("BcFnKbEKBqQcGRkfJkWEBw==", "OebWt");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[6]] = BalloonManager.lIllIlIIlI("eh7xB3oR03xUs9eRjuasaR9iyOsdKaoXBJq4eAxzIWp4RCjTVS+26Q==", "RDhLS");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[7]] = BalloonManager.lIllIIllII("7E+XPp4009NCuws3CgBsEw==", "tnUru");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[8]] = BalloonManager.lIllIIlIII("WR8XNAkE", "wwrUm");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[9]] = BalloonManager.lIllIIlIII("FAkZAwQZBgZB", "vhuok");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[10]] = BalloonManager.lIllIIllII("9iT5PLEwcRA=", "OwaPr");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[11]] = BalloonManager.lIllIIllII("XqXRD6RHJ5oNTETS3nY9kw==", "vkjCU");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[12]] = BalloonManager.lIllIIlIII("ayo0HhssKSIFGSs=", "EZQlv");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[13]] = BalloonManager.lIllIlIIlI("nLt93fd3tQrCR91eQ1iUBQ==", "kHLNo");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[14]] = BalloonManager.lIllIIllII("5zogCFgXA6k=", "rZdCW");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[15]] = BalloonManager.lIllIIllII("enI2/TQvE4hRzj/zbSxQzYOGMIZjMnfD", "zfPuS");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[18]] = BalloonManager.lIllIIlIII("LDcRHgElNgkYFCUoFggY", "ddZGV");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[19]] = BalloonManager.lIllIlIIlI("KNshFhXYbmc=", "awswk");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[20]] = BalloonManager.lIllIIlIII("HDYbMzoVNwM1LxUpHCUj", "TePjm");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[21]] = BalloonManager.lIllIlIIlI("smfKE/fjxV0=", "hPCTn");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[22]] = BalloonManager.lIllIIllII("Frefmmpv6VPIYf5HDc6tpA==", "ChjFq");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[23]] = BalloonManager.lIllIlIIlI("8zSBZViIHosjOuX2q+RIjEPHwvPDOtmXZI99MChlF2R48QiPZjVnkEQ4/KzNDiDc", "IoZHv");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[24]] = BalloonManager.lIllIIlIII("Sg==", "qDnCB");
        BalloonManager.lIIIIIlIl[BalloonManager.lIIllIlII[25]] = BalloonManager.lIllIlIIlI("4GEt/L8SyVs=", "VWChB");
    }

    public void reload() {
        HConfiguration hConfiguration = this.plugin.getBalloons();
        this.balloons.clear();
        Iterator iterator = hConfiguration.getConfigurationSection(lIIIIIlIl[lIIllIlII[0]]).getKeys(lIIllIlII[0]).iterator();
        while (BalloonManager.llIllIlIII(iterator.hasNext() ? 1 : 0)) {
            String string2 = (String)iterator.next();
            ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>();
            if (!BalloonManager.llIllIlIII(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[1]]).append(string2).append(lIIIIIlIl[lIIllIlII[2]]))) ? 1 : 0) || BalloonManager.llIllIlIII(hConfiguration.getStringList(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[3]]).append(string2).append(lIIIIIlIl[lIIllIlII[4]]))).isEmpty() ? 1 : 0)) {
                System.out.println(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[5]]).append(string2).append(lIIIIIlIl[lIIllIlII[6]])));
                "".length();
                if (((0xB7 ^ 0x92) & ~(0x69 ^ 0x4C)) <= 0) continue;
                return;
            }
            hConfiguration.getStringList(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[7]]).append(string2).append(lIIIIIlIl[lIIllIlII[8]]))).forEach(string -> {
                arrayList.add(this.plugin.getUtil().getCustomHead(string.split(lIIIIIlIl[lIIllIlII[24]])[lIIllIlII[0]], string.split(lIIIIIlIl[lIIllIlII[25]])[lIIllIlII[1]], lIIllIlII[1], null));
                "".length();
            });
            Balloon balloon = new Balloon(this.plugin, hConfiguration.getString(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[9]]).append(string2).append(lIIIIIlIl[lIIllIlII[10]]))), hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[11]]).append(string2).append(lIIIIIlIl[lIIllIlII[12]]))), hConfiguration.getInt(String.valueOf(new StringBuilder().append(lIIIIIlIl[lIIllIlII[13]]).append(string2).append(lIIIIIlIl[lIIllIlII[14]]))), arrayList);
            this.balloons.put(balloon.getName(), balloon);
            "".length();
            "".length();
            if (-"   ".length() < 0) continue;
            return;
        }
    }

    private static boolean llIllIlIII(int n) {
        return n != 0;
    }

    private static String lIllIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIllIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void spawn(final Player player, Location location, final Balloon balloon) {
        if (BalloonManager.llIllIllIl(location)) {
            System.out.println(lIIIIIlIl[lIIllIlII[15]]);
            return;
        }
        ArrayList<Entity> arrayList = new ArrayList<Entity>();
        World world = location.getWorld();
        ArrayList<Block> arrayList2 = new ArrayList<Block>();
        Block block = world.getBlockAt((int)location.getX(), (int)location.getY(), location.getBlockZ());
        block.setType(XMaterial.DARK_OAK_FENCE.parseMaterial());
        arrayList2.add(block);
        "".length();
        Block block2 = world.getBlockAt((int)location.getX() + lIIllIlII[1], (int)location.getY(), location.getBlockZ());
        block2.setType(XMaterial.DARK_OAK_FENCE.parseMaterial());
        Entity entity = world.spawnEntity(new Location(world, (double)((int)location.getX()), (double)((int)location.clone().add(0.0, 8.0, 0.0).getY()), (double)location.getBlockZ(), 0.0f, 0.0f), EntityType.GIANT);
        final LivingEntity livingEntity = (LivingEntity)entity;
        livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, lIIllIlII[16], lIIllIlII[17]));
        "".length();
        livingEntity.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, lIIllIlII[16], lIIllIlII[17]));
        "".length();
        livingEntity.setCustomNameVisible(lIIllIlII[0]);
        livingEntity.setRemoveWhenFarAway(lIIllIlII[0]);
        livingEntity.getEquipment().setItemInHand(balloon.getHead());
        BukkitTask bukkitTask = null;
        if (BalloonManager.llIllIlIII(balloon.isAnimated() ? 1 : 0)) {
            bukkitTask = new BukkitRunnable(){

                public void run() {
                    if (1.llIIlIIIll(livingEntity.isDead() ? 1 : 0)) {
                        BalloonManager.this.remove(player);
                        return;
                    }
                    livingEntity.getEquipment().setItemInHand(balloon.getHead());
                }

                private static boolean llIIlIIIll(int n) {
                    return n != 0;
                }
            }.runTaskTimer((Plugin)this.plugin, 50L, 50L);
        }
        entity.setMetadata(lIIIIIlIl[lIIllIlII[18]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        Object[] objectArray = new Object[lIIllIlII[1]];
        objectArray[BalloonManager.lIIllIlII[0]] = lIIIIIlIl[lIIllIlII[19]];
        NBTEditor.set(entity, lIIllIlII[1], objectArray);
        "".length();
        arrayList.add(entity);
        "".length();
        double d = Math.toRadians(-1.0f * livingEntity.getEyeLocation().getYaw() - 45.0f);
        int n = (int)(0.5 * Math.sin(d) + livingEntity.getLocation().getX() - 2.0);
        int n2 = (int)livingEntity.getLocation().getY() + lIIllIlII[9];
        int n3 = (int)(0.0 * Math.cos(d) + livingEntity.getLocation().getZ() + 4.0);
        Entity entity2 = livingEntity.getWorld().spawnEntity(new Location(livingEntity.getWorld(), (double)n, (double)n2, (double)n3, 0.0f, 0.0f), EntityType.BAT);
        LivingEntity livingEntity2 = (LivingEntity)entity2;
        livingEntity2.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, lIIllIlII[16], lIIllIlII[17]));
        "".length();
        livingEntity2.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, lIIllIlII[16], lIIllIlII[17]));
        "".length();
        livingEntity2.setRemoveWhenFarAway(lIIllIlII[0]);
        entity2.setMetadata(lIIIIIlIl[lIIllIlII[20]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        Object[] objectArray2 = new Object[lIIllIlII[1]];
        objectArray2[BalloonManager.lIIllIlII[0]] = lIIIIIlIl[lIIllIlII[21]];
        NBTEditor.set(entity2, lIIllIlII[1], objectArray2);
        "".length();
        arrayList.add(entity2);
        "".length();
        try {
            LeashHitch leashHitch = (LeashHitch)world.spawnEntity(location, EntityType.LEASH_HITCH);
            leashHitch.setMetadata(lIIIIIlIl[lIIllIlII[22]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
            livingEntity2.setLeashHolder((Entity)leashHitch);
            "".length();
            arrayList.add((Entity)leashHitch);
            "".length();
            "".length();
        }
        catch (Exception exception) {
            System.out.println(lIIIIIlIl[lIIllIlII[23]]);
        }
        if (((0xCE ^ 0x91) & ~(0xE4 ^ 0xBB)) != 0) {
            return;
        }
        block2.setType(XMaterial.AIR.parseMaterial());
        this.data.put(player.getUniqueId(), new BalloonData(player, balloon, arrayList, bukkitTask, arrayList2));
        "".length();
    }

    public void remove(Player player) {
        if (BalloonManager.llIlllIIII(this.data.containsKey(player.getUniqueId()) ? 1 : 0)) {
            return;
        }
        BalloonData balloonData = this.data.get(player.getUniqueId());
        if (BalloonManager.llIlllIIIl(balloonData.getBukkitTask())) {
            balloonData.getBukkitTask().cancel();
        }
        balloonData.getBlocks().forEach(block -> block.setType(XMaterial.AIR.parseMaterial()));
        balloonData.getEntities().forEach(entity -> {
            if (BalloonManager.llIlllIIII(entity.isDead() ? 1 : 0)) {
                entity.remove();
            }
        });
        this.data.remove(player.getUniqueId());
        "".length();
    }

    static {
        BalloonManager.llIllIIlll();
        BalloonManager.lIlllIIIII();
    }

    public BalloonManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.balloons = new HashMap();
        this.data = new HashMap();
        this.reload();
    }

    private static boolean llIlllIlIl(int n, int n2) {
        return n < n2;
    }

    private static String lIllIlIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIllIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIllIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIlllIIIl(Object object) {
        return object != null;
    }

    private static void llIllIIlll() {
        lIIllIlII = new int[27];
        BalloonManager.lIIllIlII[0] = (0x16 ^ 0x2D) & ~(0x7F ^ 0x44);
        BalloonManager.lIIllIlII[1] = " ".length();
        BalloonManager.lIIllIlII[2] = "  ".length();
        BalloonManager.lIIllIlII[3] = "   ".length();
        BalloonManager.lIIllIlII[4] = 0x77 ^ 0x73;
        BalloonManager.lIIllIlII[5] = 0xA1 ^ 0x8D ^ (0x42 ^ 0x6B);
        BalloonManager.lIIllIlII[6] = 0x55 ^ 0x16 ^ (0x49 ^ 0xC);
        BalloonManager.lIIllIlII[7] = 0x36 ^ 0x31;
        BalloonManager.lIIllIlII[8] = 0xB6 ^ 0xBE;
        BalloonManager.lIIllIlII[9] = 170 + 154 - 189 + 42 ^ 113 + 137 - 108 + 42;
        BalloonManager.lIIllIlII[10] = 0x2D ^ 0x27;
        BalloonManager.lIIllIlII[11] = 0x53 ^ 0x4C ^ (0x62 ^ 0x76);
        BalloonManager.lIIllIlII[12] = 0x4F ^ 0x43;
        BalloonManager.lIIllIlII[13] = 0xBC ^ 0xB1;
        BalloonManager.lIIllIlII[14] = 0xAA ^ 0xA4;
        BalloonManager.lIIllIlII[15] = 0x36 ^ 0x39;
        BalloonManager.lIIllIlII[16] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        BalloonManager.lIIllIlII[17] = 0xFFFF83FF & 0x7FE7;
        BalloonManager.lIIllIlII[18] = 0xDF ^ 0x8C ^ (0x36 ^ 0x75);
        BalloonManager.lIIllIlII[19] = 6 + 107 - 107 + 130 ^ 139 + 96 - 139 + 57;
        BalloonManager.lIIllIlII[20] = 0x96 ^ 0xC1 ^ (0x35 ^ 0x70);
        BalloonManager.lIIllIlII[21] = 0x1E ^ 0xD;
        BalloonManager.lIIllIlII[22] = 0x7E ^ 0x6A;
        BalloonManager.lIIllIlII[23] = 0x3F ^ 0x2A;
        BalloonManager.lIIllIlII[24] = 0x36 ^ 0x20;
        BalloonManager.lIIllIlII[25] = 0x40 ^ 0x57;
        BalloonManager.lIIllIlII[26] = 0x3D ^ 0x25;
    }

    public List<Balloon> getPurchasedBalloons(HData hData) {
        ArrayList<Balloon> arrayList = new ArrayList<Balloon>();
        Iterator<Balloon> iterator = this.balloons.values().iterator();
        while (BalloonManager.llIllIlIII(iterator.hasNext() ? 1 : 0)) {
            Balloon balloon = iterator.next();
            if (BalloonManager.llIllIlIII(hData.getList(DataType.PURCHASED_BALLOONS).contains(balloon.getName()) ? 1 : 0) && BalloonManager.llIlllIIII(arrayList.contains(balloon) ? 1 : 0)) {
                arrayList.add(balloon);
                "".length();
            }
            if (BalloonManager.llIllIlIII(balloon.isFree() ? 1 : 0) && BalloonManager.llIlllIIII(arrayList.contains(balloon) ? 1 : 0)) {
                arrayList.add(balloon);
                "".length();
            }
            "".length();
            if ("   ".length() < (0x40 ^ 0x44)) continue;
            return null;
        }
        return arrayList;
    }
}

