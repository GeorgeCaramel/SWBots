/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.Creeper
 *  org.bukkit.entity.Item
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.util.NBTEditor;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.axeelheaven.hskywars.util.xseries.XSound;
import io.netty.util.internal.ThreadLocalRandom;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class KillEffectCreeper
implements KillEffect {
    private final /* synthetic */ String name;
    private static final /* synthetic */ String[] lIlIll;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ int price;
    private static final /* synthetic */ int[] lllIlI;

    @Override
    public String getType() {
        return lIlIll[lllIlI[1]];
    }

    private Item spawn(Location location, double d, double d2) {
        ItemStack itemStack = XMaterial.GUNPOWDER.parseItem();
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lllIlI[2]);
        item.setVelocity(new Vector(d, 0.5, d2));
        return item;
    }

    static {
        KillEffectCreeper.lIIIlIll();
        KillEffectCreeper.lllIIIl();
    }

    private static String lllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIlI[5]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIlI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static void lIIIlIll() {
        lllIlI = new int[6];
        KillEffectCreeper.lllIlI[0] = " ".length();
        KillEffectCreeper.lllIlI[1] = (0xA9 ^ 0x85 ^ (0x27 ^ 0x48)) & (0x19 ^ 8 ^ (0xFB ^ 0xA9) ^ -" ".length());
        KillEffectCreeper.lllIlI[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectCreeper.lllIlI[3] = "  ".length();
        KillEffectCreeper.lllIlI[4] = "   ".length();
        KillEffectCreeper.lllIlI[5] = 0x69 ^ 0x61;
    }

    private static String llIllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIlI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIlI[1];
        while (KillEffectCreeper.lIIIllII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() > ((0x56 ^ 0x73) & ~(0xBB ^ 0x9E))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lllIIIl() {
        lIlIll = new String[lllIlI[4]];
        KillEffectCreeper.lIlIll[KillEffectCreeper.lllIlI[1]] = KillEffectCreeper.llIllll("MT0KFxQXPQ==", "rOord");
        KillEffectCreeper.lIlIll[KillEffectCreeper.lllIlI[0]] = KillEffectCreeper.llIllll("EQsDDwEYChsJFBgUBBkY", "YXHVV");
        KillEffectCreeper.lIlIll[KillEffectCreeper.lllIlI[3]] = KillEffectCreeper.lllIIII("W9iCQscm2w4=", "olllz");
    }

    public KillEffectCreeper(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    @Override
    public Object execute(Player player, Player player2) {
        final Location location = player.getLocation().clone();
        location.setPitch(0.0f);
        final Creeper creeper = (Creeper)location.getWorld().spawn(location.clone(), Creeper.class);
        creeper.setPowered(lllIlI[0]);
        creeper.setNoDamageTicks(lllIlI[2]);
        creeper.setRemoveWhenFarAway(lllIlI[1]);
        creeper.setMetadata(lIlIll[lllIlI[0]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        Object[] objectArray = new Object[lllIlI[0]];
        objectArray[KillEffectCreeper.lllIlI[1]] = lIlIll[lllIlI[3]];
        NBTEditor.set(creeper, lllIlI[0], objectArray);
        "".length();
        return new BukkitRunnable(){
            final /* synthetic */ List<Item> items;
            private static final /* synthetic */ int[] llllIIlII;
            /* synthetic */ int duration;
            {
                this.duration = llllIIlII[0];
                this.items = new ArrayList<Item>();
            }

            private static void lIlllIlllIl() {
                llllIIlII = new int[2];
                1.llllIIlII[0] = 0x48 ^ 0x42;
                1.llllIIlII[1] = " ".length();
            }

            private static boolean lIlllIllllI(int n, int n2) {
                return n < n2;
            }

            public void run() {
                if (1.lIlllIllllI(this.duration, llllIIlII[1])) {
                    this.cancel();
                    this.items.forEach(item -> {
                        item.getLocation().getWorld().playSound(item.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 0.1f, 0.1f);
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.EXPLOSION_LARGE, llllIIlII[1]);
                        item.remove();
                    });
                    creeper.remove();
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    Item item2 = KillEffectCreeper.this.spawn(location, KillEffectCreeper.this.random(-0.25, 0.25), KillEffectCreeper.this.random(-0.25, 0.25));
                    this.items.add(item2);
                    "".length();
                }
                this.duration -= llllIIlII[1];
            }

            static {
                1.lIlllIlllIl();
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private static boolean lIIIllII(int n, int n2) {
        return n < n2;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectCreeper.lIIIllII(this.price, lllIlI[0])) {
            bl = lllIlI[0];
            "".length();
            if (((102 + 98 - 193 + 165 ^ 31 + 95 - 43 + 63) & (0x6F ^ 0xF ^ (0x3D ^ 0x63) ^ -" ".length())) != 0) {
                return ((0xE ^ 3 ^ (0x20 ^ 0x4E)) & (14 + 50 - -41 + 22 ^ (0x84 ^ 0x98) ^ -" ".length())) != 0;
            }
        } else {
            bl = lllIlI[1];
        }
        return bl;
    }
}

