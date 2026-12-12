/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Item
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class KillEffectRain
implements KillEffect {
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ String[] lIlIllI;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIlIlll;
    private final /* synthetic */ String name;
    private final /* synthetic */ int price;

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void llllIllI() {
        lIlIlll = new int[3];
        KillEffectRain.lIlIlll[0] = " ".length();
        KillEffectRain.lIlIlll[1] = (0x3E ^ 0x10 ^ (0x33 ^ 0x23)) & (7 ^ 0x68 ^ (0x69 ^ 0x38) ^ -" ".length());
        KillEffectRain.lIlIlll[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
    }

    private static boolean llllIlll(int n, int n2) {
        return n < n2;
    }

    private Item spawn(Location location) {
        ItemStack itemStack = new ItemStack(XMaterial.GHAST_TEAR.parseMaterial());
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lIlIlll[2]);
        return item;
    }

    static {
        KillEffectRain.llllIllI();
        KillEffectRain.llllIlIl();
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectRain.llllIlll(this.price, lIlIlll[0])) {
            bl = lIlIlll[0];
            "".length();
            if (null != null) {
                return ((0x5F ^ 0x7A) & ~(0x71 ^ 0x54)) != 0;
            }
        } else {
            bl = lIlIlll[1];
        }
        return bl;
    }

    private static String llllIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlll[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlll[1];
        while (KillEffectRain.llllIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() > ((9 ^ 0x26) & ~(0x22 ^ 0xD))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public KillEffectRain(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    @Override
    public String getName() {
        return this.name;
    }

    private Location getLocation(Location location) {
        return location.clone().add(ThreadLocalRandom.current().nextDouble(-3.0, 3.0), ThreadLocalRandom.current().nextDouble(5.0, 10.0), ThreadLocalRandom.current().nextDouble(-3.0, 3.0));
    }

    private static void llllIlIl() {
        lIlIllI = new String[lIlIlll[0]];
        KillEffectRain.lIlIllI[KillEffectRain.lIlIlll[1]] = KillEffectRain.llllIlII("FTEGCQ==", "GPogw");
    }

    @Override
    public String getType() {
        return lIlIllI[lIlIlll[1]];
    }

    @Override
    public Object execute(final Player player, Player player2) {
        return new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIlIlIIlI;
            final /* synthetic */ List<Item> items;
            final /* synthetic */ Location location;
            /* synthetic */ int time;
            private static final /* synthetic */ String[] lIIIllllII;

            private static boolean llIlllIllll(int n) {
                return n == 0;
            }

            static {
                1.llIlllIllIl();
                1.llIlIlllllI();
            }

            private static void llIlllIllIl() {
                lIIlIlIIlI = new int[5];
                1.lIIlIlIIlI[0] = 0xB2 ^ 0xA2;
                1.lIIlIlIIlI[1] = " ".length();
                1.lIIlIlIIlI[2] = (0xA4 ^ 0xBB ^ (0x30 ^ 3)) & (0xBD ^ 0x98 ^ (0xA7 ^ 0xAE) ^ -" ".length());
                1.lIIlIlIIlI[3] = 0x31 ^ 0x35;
                1.lIIlIlIIlI[4] = "  ".length();
            }
            {
                this.location = player.getLocation().clone();
                this.time = lIIlIlIIlI[0];
                this.items = new ArrayList<Item>();
            }

            private static String llIlIlllIlI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIlIlIIlI[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void llIlIlllllI() {
                lIIIllllII = new String[lIIlIlIIlI[1]];
                1.lIIIllllII[1.lIIlIlIIlI[2]] = 1.llIlIlllIlI("jDW6+1n9Cys=", "ZzxSA");
            }

            private static boolean llIlllIlllI(int n, int n2) {
                return n < n2;
            }

            public void run() {
                if (1.llIlllIlllI(this.time, lIIlIlIIlI[1])) {
                    this.items.forEach(Entity::remove);
                    this.cancel();
                    "".length();
                    if (-" ".length() == "   ".length()) {
                        return;
                    }
                } else {
                    int n = lIIlIlIIlI[2];
                    while (1.llIlllIlllI(n, lIIlIlIIlI[3])) {
                        this.items.add(KillEffectRain.this.spawn(KillEffectRain.this.getLocation(this.location)));
                        "".length();
                        ++n;
                        "".length();
                        if (null == null) continue;
                        return;
                    }
                    this.items.forEach(item -> {
                        if (1.llIlllIllll(item.isDead() ? 1 : 0) && 1.llIlllIllll(item.isOnGround() ? 1 : 0)) {
                            KillEffectRain.this.plugin.getNmsInterface().displayParticle(item.getLocation(), lIIIllllII[lIIlIlIIlI[2]], 0.0f, 0.0f, 0.0f, 0.0f, lIIlIlIIlI[1], 10.0);
                        }
                    });
                }
                this.time -= lIIlIlIIlI[1];
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }
}

