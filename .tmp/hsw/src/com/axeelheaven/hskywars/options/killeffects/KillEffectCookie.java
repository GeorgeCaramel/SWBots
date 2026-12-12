/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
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
import io.netty.util.internal.ThreadLocalRandom;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class KillEffectCookie
implements KillEffect {
    final /* synthetic */ Random random;
    private static final /* synthetic */ int[] llIlIII;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;
    private static final /* synthetic */ String[] llIIlll;
    private final /* synthetic */ HSkyWars plugin;

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectCookie.lIIlIIIIl(this.price, llIlIII[0])) {
            bl = llIlIII[0];
            "".length();
            if ((0x11 ^ 0x35 ^ (0xB4 ^ 0x94)) < (0x68 ^ 0x4C ^ (0xB ^ 0x2B))) {
                return ((0x5B ^ 0x6D ^ (0x56 ^ 0x2C)) & (141 + 100 - 189 + 173 ^ 2 + 58 - -103 + 10 ^ -" ".length())) != 0;
            }
        } else {
            bl = llIlIII[1];
        }
        return bl;
    }

    private static boolean lIIlIIIIl(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getType() {
        return llIIlll[llIlIII[1]];
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void lIIIllllI() {
        llIIlll = new String[llIlIII[0]];
        KillEffectCookie.llIIlll[KillEffectCookie.llIlIII[1]] = KillEffectCookie.lIIIllIll("PWZDogHrCVo=", "iBBmX");
    }

    static {
        KillEffectCookie.lIIlIIIII();
        KillEffectCookie.lIIIllllI();
    }

    public KillEffectCookie(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.random = new Random();
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private static void lIIlIIIII() {
        llIlIII = new int[4];
        KillEffectCookie.llIlIII[0] = " ".length();
        KillEffectCookie.llIlIII[1] = (190 + 97 - 274 + 194 ^ 153 + 0 - 19 + 40) & (0x15 ^ 0x4F ^ (4 ^ 0x3F) ^ -" ".length());
        KillEffectCookie.llIlIII[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectCookie.llIlIII[3] = "  ".length();
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private Item spawn(Location location, double d, double d2) {
        ItemStack itemStack = XMaterial.COOKIE.parseItem();
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(llIlIII[2]);
        item.setVelocity(new Vector(d, 0.5, d2));
        return item;
    }

    private static String lIIIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIlIII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public Object execute(Player player, Player player2) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            final /* synthetic */ List<Item> items;
            private static final /* synthetic */ int[] llIlIl;
            /* synthetic */ int duration;
            {
                this.duration = llIlIl[0];
                this.items = new ArrayList<Item>();
            }

            private static void lIIIIIII() {
                llIlIl = new int[2];
                1.llIlIl[0] = 0x6C ^ 2 ^ (0x4C ^ 0x28);
                1.llIlIl[1] = " ".length();
            }

            static {
                1.lIIIIIII();
            }

            private static boolean lIIIIIIl(int n, int n2) {
                return n < n2;
            }

            public void run() {
                if (1.lIIIIIIl(this.duration, llIlIl[1])) {
                    this.cancel();
                    this.items.forEach(Entity::remove);
                    "".length();
                    if (((0x18 ^ 0x7C ^ (0xAF ^ 0x82)) & (162 + 54 - 112 + 132 ^ 35 + 145 - 45 + 30 ^ -" ".length())) != 0) {
                        return;
                    }
                } else {
                    this.items.add(KillEffectCookie.this.spawn(location, KillEffectCookie.this.random(-0.25, 0.25), KillEffectCookie.this.random(-0.25, 0.25)));
                    "".length();
                }
                this.duration -= llIlIl[1];
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    @Override
    public String getName() {
        return this.name;
    }
}

