/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Item
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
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
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectHole
implements WinEffect {
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] llIlIlIIl;
    private static final /* synthetic */ int[] llIlIlIlI;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ Random random;
    private final /* synthetic */ HSkyWars plugin;

    private static boolean lIIllllIlII(int n) {
        return n != 0;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static boolean lIIllllIIll(int n, int n2) {
        return n < n2;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIllllI;
            /* synthetic */ int duration;
            private static final /* synthetic */ String[] lIIIllIlI;
            final /* synthetic */ List<Item> entities;

            private static boolean llIIlIIIII(int n, int n2) {
                return n >= n2;
            }

            private static void llIIIllIIl() {
                lIIIllIlI = new String[lIIIllllI[3]];
                1.lIIIllIlI[1.lIIIllllI[0]] = 1.llIIIlIIII("+GYgyXh0GOn87wlrfJafzkpgJGLf47YyPYEdocT86Yo=", "rxOgp");
                1.lIIIllIlI[1.lIIIllllI[2]] = 1.llIIIlIIII("FTwlV25myaoCpzdKc/rFLg==", "xLWJl");
            }
            {
                this.duration = WinEffectHole.this.plugin.getSettings().getInt(lIIIllIlI[lIIIllllI[0]]) * lIIIllllI[1];
                this.entities = new ArrayList<Item>();
            }

            static {
                1.llIIIlllll();
                1.llIIIllIIl();
            }

            private static boolean llIIlIIIIl(int n) {
                return n == 0;
            }

            public void run() {
                if (!1.llIIlIIIII(this.duration, lIIIllllI[2]) || 1.llIIlIIIIl(WinEffectHole.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    this.entities.forEach(item -> item.remove());
                    "".length();
                    if ("  ".length() == (0x36 ^ 0x32)) {
                        return;
                    }
                } else {
                    Item item2 = WinEffectHole.this.spawnObsi(player.getLocation(), WinEffectHole.this.random(-0.25, 0.25), 0.5, WinEffectHole.this.random(-0.25, 0.25));
                    location.getWorld().playSound(item2.getLocation(), XSound.ENTITY_FIREWORK_ROCKET_BLAST_FAR.parseSound(), 1.0f, 1.0f);
                    this.entities.forEach(item -> WinEffectHole.this.plugin.getNmsInterface().displayParticle(item.getLocation(), lIIIllIlI[lIIIllllI[2]], 0.25f, 0.25f, 0.25f, 0.0f, lIIIllllI[2], 25.0));
                    this.entities.add(item2);
                    "".length();
                }
                this.duration -= lIIIllllI[2];
            }

            private static String llIIIlIIII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIIllllI[3], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void llIIIlllll() {
                lIIIllllI = new int[4];
                1.lIIIllllI[0] = (0x12 ^ 0x3D ^ (0xE1 ^ 0x86)) & (0xAF ^ 0x9D ^ (0xE0 ^ 0x9A) ^ -" ".length());
                1.lIIIllllI[1] = "   ".length();
                1.lIIIllllI[2] = " ".length();
                1.lIIIllllI[3] = "  ".length();
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    public WinEffectHole(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.random = new Random();
        this.price = n;
        this.permission = bl;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectHole.lIIllllIIll(this.price, llIlIlIlI[0])) {
            bl = llIlIlIlI[0];
            "".length();
            if (((0xAD ^ 0x86 ^ (0x51 ^ 0x6E)) & (0x20 ^ 0x3B ^ (0x25 ^ 0x2A) ^ -" ".length())) <= -" ".length()) {
                return ((0xB5 ^ 0xA0 ^ (0x17 ^ 0x24)) & (109 + 40 - 139 + 118 ^ 98 + 27 - 63 + 104 ^ -" ".length())) != 0;
            }
        } else {
            bl = llIlIlIlI[1];
        }
        return bl;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectHole.lIIllllIlII(player.isOnline() ? 1 : 0) && WinEffectHole.lIIllllIlIl(player.getWorld(), world)) {
            n = llIlIlIlI[0];
            "".length();
            if ("  ".length() < 0) {
                return ((0xF ^ 1) & ~(0x38 ^ 0x36)) != 0;
            }
        } else {
            n = llIlIlIlI[1];
        }
        return n != 0;
    }

    private static boolean lIIllllIlIl(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public String getName() {
        return llIlIlIIl[llIlIlIlI[1]];
    }

    private Item spawnObsi(Location location, double d, double d2, double d3) {
        ItemStack itemStack = new ItemStack(XMaterial.OBSIDIAN.parseMaterial());
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(llIlIlIlI[2]);
        item.setVelocity(new Vector(d, d2, d3));
        return item;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static void lIIlllIllll() {
        llIlIlIIl = new String[llIlIlIlI[0]];
        WinEffectHole.llIlIlIIl[WinEffectHole.llIlIlIlI[1]] = WinEffectHole.lIIlllIlllI("KysUAg==", "cDxgZ");
    }

    private static String lIIlllIlllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIlIlIlI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIlIlIlI[1];
        while (WinEffectHole.lIIllllIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x46 ^ 0x42) != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        WinEffectHole.lIIllllIIlI();
        WinEffectHole.lIIlllIllll();
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private static void lIIllllIIlI() {
        llIlIlIlI = new int[3];
        WinEffectHole.llIlIlIlI[0] = " ".length();
        WinEffectHole.llIlIlIlI[1] = (0x2F ^ 0x6F) & ~(0x33 ^ 0x73);
        WinEffectHole.llIlIlIlI[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
    }
}

