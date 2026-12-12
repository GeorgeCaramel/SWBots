/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class KillEffectFinalSmash
implements KillEffect {
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIlIIIIll;
    private static final /* synthetic */ String[] lIIlllIIl;
    private final /* synthetic */ int price;

    static {
        KillEffectFinalSmash.lllIlIIlII();
        KillEffectFinalSmash.llIlllIlll();
    }

    @Override
    public String getType() {
        return lIIlllIIl[lIlIIIIll[1]];
    }

    private static void llIlllIlll() {
        lIIlllIIl = new String[lIlIIIIll[4]];
        KillEffectFinalSmash.lIIlllIIl[KillEffectFinalSmash.lIlIIIIll[1]] = KillEffectFinalSmash.llIlllIlII("BK/dM4Ez4u/n9zLT5igWBg==", "udUNV");
        KillEffectFinalSmash.lIIlllIIl[KillEffectFinalSmash.lIlIIIIll[0]] = KillEffectFinalSmash.llIlllIllI("HzQiJg==", "Quock");
        KillEffectFinalSmash.lIIlllIIl[KillEffectFinalSmash.lIlIIIIll[3]] = KillEffectFinalSmash.llIlllIllI("AyYbLCcKJwMqOAQ5HzIiCjg=", "KuPup");
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static boolean lllIlIIlIl(int n, int n2) {
        return n < n2;
    }

    @Override
    public Object execute(Player player, Player player2) {
        Location location = player.getLocation().clone().add(0.0, 1.0, 0.0);
        location.setYaw(0.0f);
        final ArmorStand armorStand = (ArmorStand)location.getWorld().spawn(location.clone(), ArmorStand.class);
        armorStand.setMarker(lIlIIIIll[0]);
        armorStand.setHelmet(this.plugin.getUtil().getCustomHead(lIIlllIIl[lIlIIIIll[0]], player.getName(), lIlIIIIll[1], (OfflinePlayer)player));
        armorStand.setNoDamageTicks(lIlIIIIll[2]);
        armorStand.setBasePlate(lIlIIIIll[1]);
        armorStand.setCustomNameVisible(lIlIIIIll[1]);
        armorStand.setArms(lIlIIIIll[0]);
        armorStand.setGravity(lIlIIIIll[1]);
        armorStand.setMetadata(lIIlllIIl[lIlIIIIll[3]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        if (KillEffectFinalSmash.lllIlIIlll(player.getInventory().getChestplate())) {
            armorStand.setChestplate(player.getInventory().getChestplate().clone());
        }
        if (KillEffectFinalSmash.lllIlIIlll(player.getInventory().getLeggings())) {
            armorStand.setLeggings(player.getInventory().getLeggings().clone());
        }
        if (KillEffectFinalSmash.lllIlIIlll(player.getInventory().getBoots())) {
            armorStand.setBoots(player.getInventory().getBoots().clone());
        }
        if (KillEffectFinalSmash.lllIlIIlll(player.getItemInHand())) {
            armorStand.setItemInHand(player.getInventory().getItemInHand().clone());
        }
        final Vector vector = player2.getLocation().getDirection().multiply(0.5);
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            final /* synthetic */ int yaw;
            private static final /* synthetic */ int[] lIIIIIII;

            private static void lIlllIIII() {
                lIIIIIII = new int[3];
                1.lIIIIIII[0] = 0xB9 ^ 0x91;
                1.lIIIIIII[1] = 0xFFFFA7FB & 0x596C;
                1.lIIIIIII[2] = " ".length();
            }

            private static boolean lIlllIIIl(int n) {
                return n >= 0;
            }
            {
                this.duration = lIIIIIII[0];
                this.yaw = lIIIIIII[1] / this.duration;
            }

            public void run() {
                if (!1.lIlllIIIl(this.duration) || 1.lIlllIIlI(armorStand.isDead() ? 1 : 0)) {
                    this.cancel();
                    armorStand.remove();
                }
                Location location = new Location(armorStand.getWorld(), armorStand.getLocation().getX(), armorStand.getLocation().getY(), armorStand.getLocation().getZ(), armorStand.getLocation().getYaw() + (float)this.yaw, armorStand.getLocation().getPitch());
                location.add(vector);
                "".length();
                armorStand.teleport(location);
                "".length();
                this.duration -= lIIIIIII[2];
            }

            static {
                1.lIlllIIII();
            }

            private static boolean lIlllIIlI(int n) {
                return n != 0;
            }
        }.runTaskTimer((Plugin)this.plugin, 0L, 0L);
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectFinalSmash.lllIlIIlIl(this.price, lIlIIIIll[0])) {
            bl = lIlIIIIll[0];
            "".length();
            if ("  ".length() >= (0x43 ^ 0x47)) {
                return ((0x18 ^ 0x12) & ~(0x79 ^ 0x73)) != 0;
            }
        } else {
            bl = lIlIIIIll[1];
        }
        return bl;
    }

    private static String llIlllIllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIIIIll[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIIIIll[1];
        while (KillEffectFinalSmash.lllIlIIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > " ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lllIlIIlll(Object object) {
        return object != null;
    }

    private static void lllIlIIlII() {
        lIlIIIIll = new int[6];
        KillEffectFinalSmash.lIlIIIIll[0] = " ".length();
        KillEffectFinalSmash.lIlIIIIll[1] = (0x2C ^ 4) & ~(0x5D ^ 0x75);
        KillEffectFinalSmash.lIlIIIIll[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectFinalSmash.lIlIIIIll[3] = "  ".length();
        KillEffectFinalSmash.lIlIIIIll[4] = "   ".length();
        KillEffectFinalSmash.lIlIIIIll[5] = 0x37 ^ 0x3F;
    }

    private static String llIlllIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIIIIll[5]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIIIIll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public KillEffectFinalSmash(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.permission = bl;
        this.plugin = hSkyWars;
        this.price = n;
        this.name = string;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }
}

