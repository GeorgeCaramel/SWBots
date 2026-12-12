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
import java.util.Base64;
import java.util.List;
import java.util.Random;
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

public class KillEffectDyes
implements KillEffect {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] llIl;
    final /* synthetic */ Random random;
    private static final /* synthetic */ int[] lIIlI;
    private final /* synthetic */ List<ItemStack> items;

    private static boolean lIllI(int n, int n2) {
        return n < n2;
    }

    static {
        KillEffectDyes.lIlIl();
        KillEffectDyes.lIIll();
    }

    public KillEffectDyes(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.random = new Random();
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
        this.items = new ArrayList<ItemStack>();
        short s = lIIlI[0];
        while (KillEffectDyes.lIllI(s, lIIlI[1])) {
            this.items.add(new ItemStack(XMaterial.INK_SAC.parseMaterial(), lIIlI[2], s));
            "".length();
            s = (short)(s + lIIlI[2]);
            "".length();
            if (null == null) continue;
            throw null;
        }
    }

    private static void lIIll() {
        llIl = new String[lIIlI[2]];
        KillEffectDyes.llIl[KillEffectDyes.lIIlI[0]] = KillEffectDyes.l("WDNz3uIUeMo=", "DVgAq");
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    @Override
    public String getType() {
        return llIl[lIIlI[0]];
    }

    private Item spawn(Location location, double d, double d2) {
        ItemStack itemStack = new ItemStack(this.items.get(this.random.nextInt(this.items.size())));
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lIIlI[3]);
        item.setVelocity(new Vector(d, 0.5, d2));
        return item;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectDyes.lIllI(this.price, lIIlI[2])) {
            bl = lIIlI[2];
            "".length();
            if ("  ".length() != "  ".length()) {
                return ((0x4B ^ 0x72) & ~(0x35 ^ 0xC)) != 0;
            }
        } else {
            bl = lIIlI[0];
        }
        return bl;
    }

    @Override
    public String getName() {
        return this.name;
    }

    private static void lIlIl() {
        lIIlI = new int[5];
        KillEffectDyes.lIIlI[0] = (10 + 26 - 29 + 122 ^ 129 + 29 - 46 + 21) & (0x5A ^ 0x68 ^ (0xF0 ^ 0xC6) ^ -" ".length());
        KillEffectDyes.lIIlI[1] = 0x55 ^ 0x5A;
        KillEffectDyes.lIIlI[2] = " ".length();
        KillEffectDyes.lIIlI[3] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectDyes.lIIlI[4] = "  ".length();
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static String l(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlI[4], secretKeySpec);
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
            private static final /* synthetic */ int[] lIlllllIl;
            /* synthetic */ int duration;
            final /* synthetic */ List<Item> items;

            public void run() {
                if (1.lIIIlllIIII(this.duration, lIlllllIl[1])) {
                    this.cancel();
                    this.items.forEach(item -> {
                        item.getLocation().getWorld().playSound(item.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 0.1f, 0.1f);
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.EXPLOSION_LARGE, lIlllllIl[1]);
                        item.remove();
                    });
                    "".length();
                    if ((111 + 7 - 62 + 116 ^ 72 + 165 - 138 + 70) == 0) {
                        return;
                    }
                } else {
                    this.items.add(KillEffectDyes.this.spawn(location, KillEffectDyes.this.random(-0.25, 0.25), KillEffectDyes.this.random(-0.25, 0.25)));
                    "".length();
                }
                this.duration -= lIlllllIl[1];
            }

            private static void lIIIllIllll() {
                lIlllllIl = new int[2];
                1.lIlllllIl[0] = 0xE ^ 0x57 ^ (0x51 ^ 2);
                1.lIlllllIl[1] = " ".length();
            }

            private static boolean lIIIlllIIII(int n, int n2) {
                return n < n2;
            }

            static {
                1.lIIIllIllll();
            }
            {
                this.duration = lIlllllIl[0];
                this.items = new ArrayList<Item>();
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }
}

