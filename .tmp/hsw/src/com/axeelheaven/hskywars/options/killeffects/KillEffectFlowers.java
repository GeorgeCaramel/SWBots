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

public class KillEffectFlowers
implements KillEffect {
    private final /* synthetic */ String name;
    private static final /* synthetic */ String[] lllIIlllI;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ int[] lllIIllll;
    private final /* synthetic */ List<ItemStack> items;
    private final /* synthetic */ HSkyWars plugin;
    final /* synthetic */ Random random;

    @Override
    public Object execute(Player player, Player player2) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIIIIlll;
            final /* synthetic */ List<Item> items;
            /* synthetic */ int duration;

            private static boolean llIIIllllII(int n, int n2) {
                return n < n2;
            }

            private static void llIIIlllIll() {
                lIIIIIIlll = new int[2];
                1.lIIIIIIlll[0] = 0x63 ^ 0x5D ^ (0x70 ^ 0x44);
                1.lIIIIIIlll[1] = " ".length();
            }
            {
                this.duration = lIIIIIIlll[0];
                this.items = new ArrayList<Item>();
            }

            static {
                1.llIIIlllIll();
            }

            public void run() {
                if (1.llIIIllllII(this.duration, lIIIIIIlll[1])) {
                    this.cancel();
                    this.items.forEach(item -> {
                        item.getLocation().getWorld().playSound(item.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 0.1f, 0.1f);
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.EXPLOSION_LARGE, lIIIIIIlll[1]);
                        item.remove();
                    });
                    "".length();
                    if (((0x59 ^ 9) & ~(0x5A ^ 0xA)) >= " ".length()) {
                        return;
                    }
                } else {
                    this.items.add(KillEffectFlowers.this.spawn(location, KillEffectFlowers.this.random(-0.25, 0.25), KillEffectFlowers.this.random(-0.25, 0.25)));
                    "".length();
                }
                this.duration -= lIIIIIIlll[1];
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    static {
        KillEffectFlowers.lIllIIlIlll();
        KillEffectFlowers.lIllIIlIIlI();
    }

    private Item spawn(Location location, double d, double d2) {
        ItemStack itemStack = new ItemStack(this.items.get(this.random.nextInt(this.items.size())));
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lllIIllll[7]);
        item.setVelocity(new Vector(d, 0.5, d2));
        return item;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectFlowers.lIllIIllIII(this.price, lllIIllll[2])) {
            bl = lllIIllll[2];
            "".length();
            if ("  ".length() == 0) {
                return ((215 + 67 - 142 + 101 ^ 23 + 142 - 41 + 51) & (0xAA ^ 0x9A ^ (0x57 ^ 0x39) ^ -" ".length())) != 0;
            }
        } else {
            bl = lllIIllll[1];
        }
        return bl;
    }

    private static void lIllIIlIlll() {
        lllIIllll = new int[9];
        KillEffectFlowers.lllIIllll[0] = 0x4B ^ 0x4D;
        KillEffectFlowers.lllIIllll[1] = (0x38 ^ 0x2D) & ~(0x1F ^ 0xA);
        KillEffectFlowers.lllIIllll[2] = " ".length();
        KillEffectFlowers.lllIIllll[3] = "  ".length();
        KillEffectFlowers.lllIIllll[4] = "   ".length();
        KillEffectFlowers.lllIIllll[5] = 0x8D ^ 0x89;
        KillEffectFlowers.lllIIllll[6] = 60 + 135 - 94 + 69 ^ 100 + 6 - -32 + 37;
        KillEffectFlowers.lllIIllll[7] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        KillEffectFlowers.lllIIllll[8] = 0xAB ^ 0xA3;
    }

    @Override
    public String getName() {
        return this.name;
    }

    private static boolean lIllIIllIII(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getType() {
        return lllIIlllI[lllIIllll[1]];
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static void lIllIIlIIlI() {
        lllIIlllI = new String[lllIIllll[2]];
        KillEffectFlowers.lllIIlllI[KillEffectFlowers.lllIIllll[1]] = KillEffectFlowers.lIllIIlIIIl("KTaai7bb+sM=", "kYxut");
    }

    public KillEffectFlowers(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.random = new Random();
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
        ItemStack[] itemStackArray = new ItemStack[lllIIllll[0]];
        itemStackArray[KillEffectFlowers.lllIIllll[1]] = XMaterial.ORANGE_TULIP.parseItem();
        itemStackArray[KillEffectFlowers.lllIIllll[2]] = XMaterial.ORANGE_TULIP.parseItem();
        itemStackArray[KillEffectFlowers.lllIIllll[3]] = XMaterial.SUNFLOWER.parseItem();
        itemStackArray[KillEffectFlowers.lllIIllll[4]] = XMaterial.RED_TULIP.parseItem();
        itemStackArray[KillEffectFlowers.lllIIllll[5]] = XMaterial.WHITE_TULIP.parseItem();
        itemStackArray[KillEffectFlowers.lllIIllll[6]] = XMaterial.PINK_TULIP.parseItem();
        this.items = Arrays.asList(itemStackArray);
    }

    private static String lIllIIlIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIllll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIllll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    @Override
    public int getPrice() {
        return this.price;
    }
}

