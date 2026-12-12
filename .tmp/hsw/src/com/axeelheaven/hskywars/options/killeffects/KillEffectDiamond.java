/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.Item
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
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
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class KillEffectDiamond
implements KillEffect {
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;
    private static final /* synthetic */ int[] lIlIllIll;
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] lIlIllIlI;
    private final /* synthetic */ HSkyWars plugin;

    private static void llllllllIl() {
        lIlIllIlI = new String[lIlIllIll[0]];
        KillEffectDiamond.lIlIllIlI[KillEffectDiamond.lIlIllIll[1]] = KillEffectDiamond.llllllllII("2J28BB73q4o=", "hvkRj");
    }

    private static void lIIIIIIIIIl() {
        lIlIllIll = new int[5];
        KillEffectDiamond.lIlIllIll[0] = " ".length();
        KillEffectDiamond.lIlIllIll[1] = (0x29 ^ 1) & ~(0x79 ^ 0x51);
        KillEffectDiamond.lIlIllIll[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectDiamond.lIlIllIll[3] = 142 + 137 - 225 + 95 ^ 68 + 19 - 21 + 91;
        KillEffectDiamond.lIlIllIll[4] = "  ".length();
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    static {
        KillEffectDiamond.lIIIIIIIIIl();
        KillEffectDiamond.llllllllIl();
    }

    private static String llllllllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIllIll[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIllIll[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public KillEffectDiamond(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    @Override
    public String getType() {
        return lIlIllIlI[lIlIllIll[1]];
    }

    private Item spawn(Location location, double d, double d2) {
        ItemStack itemStack = new ItemStack(XMaterial.DIAMOND.parseMaterial());
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lIlIllIll[2]);
        item.setVelocity(new Vector(d, 0.5, d2));
        return item;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Object execute(Player player, Player player2) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            final /* synthetic */ List<Item> items;
            private static final /* synthetic */ int[] lllIIl;
            /* synthetic */ int duration;

            public void run() {
                if (1.lIIIlIIl(this.duration, lllIIl[1])) {
                    this.cancel();
                    this.items.forEach(item -> {
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.STEP_SOUND, (Object)XMaterial.DIAMOND_BLOCK.parseMaterial());
                        item.getLocation().getWorld().playSound(item.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 1.0f, 1.0f);
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.EXPLOSION_LARGE, lllIIl[0]);
                        item.remove();
                    });
                    "".length();
                    if (-(118 + 81 - 197 + 194 ^ 50 + 148 - 75 + 70) >= 0) {
                        return;
                    }
                } else {
                    Item item2 = KillEffectDiamond.this.spawn(location, KillEffectDiamond.this.random(-0.25, 0.25), KillEffectDiamond.this.random(-0.25, 0.25));
                    this.items.add(item2);
                    "".length();
                }
                this.duration -= lllIIl[1];
            }

            private static void lIIIlIII() {
                lllIIl = new int[2];
                1.lllIIl[0] = 0x2F ^ 0x68 ^ (0x68 ^ 0x25);
                1.lllIIl[1] = " ".length();
            }

            static {
                1.lIIIlIII();
            }
            {
                this.duration = lllIIl[0];
                this.items = new ArrayList<Item>();
            }

            private static boolean lIIIlIIl(int n, int n2) {
                return n < n2;
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectDiamond.lIIIIIIIIll(this.price, lIlIllIll[0])) {
            bl = lIlIllIll[0];
            "".length();
            if (((0x46 ^ 0x4B) & ~(0x3C ^ 0x31)) != 0) {
                return ((0x85 ^ 0x8F) & ~(0xCD ^ 0xC7)) != 0;
            }
        } else {
            bl = lIlIllIll[1];
        }
        return bl;
    }

    private static boolean lIIIIIIIIll(int n, int n2) {
        return n < n2;
    }
}

