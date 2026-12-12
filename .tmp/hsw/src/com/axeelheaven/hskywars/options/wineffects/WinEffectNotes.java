/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.Material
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
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectNotes
implements WinEffect {
    private final /* synthetic */ Random random;
    private static final /* synthetic */ String[] lIIlIllI;
    private /* synthetic */ Material[] discs;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ int[] lIlIlIII;

    private static boolean lllIllIll(int n) {
        return n != 0;
    }

    static {
        WinEffectNotes.lllIllIIl();
        WinEffectNotes.llIlIlllI();
    }

    private static boolean lllIllIlI(int n, int n2) {
        return n < n2;
    }

    private static void lllIllIIl() {
        lIlIlIII = new int[14];
        WinEffectNotes.lIlIlIII[0] = 99 + 74 - 95 + 100 ^ 60 + 65 - 61 + 126;
        WinEffectNotes.lIlIlIII[1] = (0x14 ^ 0x25) & ~(0x32 ^ 3);
        WinEffectNotes.lIlIlIII[2] = " ".length();
        WinEffectNotes.lIlIlIII[3] = "  ".length();
        WinEffectNotes.lIlIlIII[4] = "   ".length();
        WinEffectNotes.lIlIlIII[5] = 0xE ^ 0xA;
        WinEffectNotes.lIlIlIII[6] = 9 ^ 0xC;
        WinEffectNotes.lIlIlIII[7] = 0x7D ^ 0x7B;
        WinEffectNotes.lIlIlIII[8] = 0x70 ^ 0x77;
        WinEffectNotes.lIlIlIII[9] = 0xD6 ^ 0xA1 ^ 42 + 96 - 24 + 13;
        WinEffectNotes.lIlIlIII[10] = 0x2B ^ 0x4D ^ (0x3B ^ 0x54);
        WinEffectNotes.lIlIlIII[11] = 40 + 39 - -24 + 53 ^ 95 + 66 - 127 + 116;
        WinEffectNotes.lIlIlIII[12] = 129 + 114 - 105 + 33 ^ 69 + 2 - 16 + 105;
        WinEffectNotes.lIlIlIII[13] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
    }

    private static void llIlIlllI() {
        lIIlIllI = new String[lIlIlIII[2]];
        WinEffectNotes.lIIlIllI[WinEffectNotes.lIlIlIII[1]] = WinEffectNotes.llIlIllII("RR8Ogx9r8XM=", "IgVYh");
    }

    private static boolean lllIlllII(Object object, Object object2) {
        return object == object2;
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            final /* synthetic */ List<Item> entities;
            private static final /* synthetic */ String[] llllIllII;
            /* synthetic */ int duration;
            private static final /* synthetic */ int[] lllllIlIl;

            private static void llIIIIIIlll() {
                lllllIlIl = new int[5];
                1.lllllIlIl[0] = (0xF ^ 0x4A) & ~(0x56 ^ 0x13);
                1.lllllIlIl[1] = "   ".length();
                1.lllllIlIl[2] = " ".length();
                1.lllllIlIl[3] = 0xAF ^ 0xAA;
                1.lllllIlIl[4] = "  ".length();
            }

            private static String lIlllllIlIl(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lllllIlIl[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lllllIlIl[0];
                while (1.llIIIIIlIlI(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if (-"   ".length() <= 0) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            static {
                1.llIIIIIIlll();
                1.lIlllllIlll();
            }

            private static boolean llIIIIIlIII(int n, int n2) {
                return n >= n2;
            }
            {
                this.duration = WinEffectNotes.this.plugin.getSettings().getInt(llllIllII[lllllIlIl[0]]) * lllllIlIl[1];
                this.entities = new ArrayList<Item>();
            }

            private static void lIlllllIlll() {
                llllIllII = new String[lllllIlIl[4]];
                1.llllIllII[1.lllllIlIl[0]] = 1.lIlllllIlIl("BC0QMRoDKRcuLB4rEHQ3FT8XOzcEEw47NQ==", "pLcZE");
                1.llllIllII[1.lllllIlIl[2]] = 1.lIlllllIlIl("DQwcHQ==", "CCHXp");
            }

            private static boolean llIIIIIlIIl(int n) {
                return n == 0;
            }

            private static boolean llIIIIIlIlI(int n, int n2) {
                return n < n2;
            }

            public void run() {
                if (!1.llIIIIIlIII(this.duration, lllllIlIl[2]) || 1.llIIIIIlIIl(WinEffectNotes.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    this.entities.forEach(item -> item.remove());
                    "".length();
                    if (((0x21 ^ 0x14 ^ (0xFE ^ 0xC6)) & (1 + 89 - 22 + 62 ^ 98 + 85 - 177 + 137 ^ -" ".length())) <= -" ".length()) {
                        return;
                    }
                } else {
                    Item item2 = WinEffectNotes.this.spawnDisc(player.getLocation(), WinEffectNotes.this.random(-0.25, 0.25), 0.5, WinEffectNotes.this.random(-0.25, 0.25));
                    location.getWorld().playSound(item2.getLocation(), XSound.ENTITY_FIREWORK_ROCKET_LAUNCH.parseSound(), 1.0f, 1.0f);
                    this.entities.forEach(item -> WinEffectNotes.this.plugin.getNmsInterface().displayParticle(item.getLocation(), llllIllII[lllllIlIl[2]], 0.25f, 0.25f, 0.25f, 0.0f, lllllIlIl[3], 25.0));
                    this.entities.add(item2);
                    "".length();
                }
                this.duration -= lllllIlIl[2];
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    public WinEffectNotes(HSkyWars hSkyWars, int n, boolean bl) {
        Material[] materialArray = new Material[lIlIlIII[0]];
        materialArray[WinEffectNotes.lIlIlIII[1]] = XMaterial.MUSIC_DISC_11.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[2]] = XMaterial.MUSIC_DISC_13.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[3]] = XMaterial.MUSIC_DISC_BLOCKS.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[4]] = XMaterial.MUSIC_DISC_CAT.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[5]] = XMaterial.MUSIC_DISC_CHIRP.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[6]] = XMaterial.MUSIC_DISC_FAR.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[7]] = XMaterial.MUSIC_DISC_MALL.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[8]] = XMaterial.MUSIC_DISC_MELLOHI.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[9]] = XMaterial.MUSIC_DISC_STAL.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[10]] = XMaterial.MUSIC_DISC_STRAD.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[11]] = XMaterial.MUSIC_DISC_WAIT.parseMaterial();
        materialArray[WinEffectNotes.lIlIlIII[12]] = XMaterial.MUSIC_DISC_WARD.parseMaterial();
        this.discs = materialArray;
        this.plugin = hSkyWars;
        this.random = new Random();
        this.price = n;
        this.permission = bl;
    }

    private static String llIlIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlIII[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlIII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectNotes.lllIllIlI(this.price, lIlIlIII[2])) {
            bl = lIlIlIII[2];
            "".length();
            if ("   ".length() != "   ".length()) {
                return ((0x76 ^ 0x16) & ~(0x45 ^ 0x25)) != 0;
            }
        } else {
            bl = lIlIlIII[1];
        }
        return bl;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectNotes.lllIllIll(player.isOnline() ? 1 : 0) && WinEffectNotes.lllIlllII(player.getWorld(), world)) {
            n = lIlIlIII[2];
            "".length();
            if (-"  ".length() >= 0) {
                return ((0x75 ^ 0x7C) & ~(2 ^ 0xB)) != 0;
            }
        } else {
            n = lIlIlIII[1];
        }
        return n != 0;
    }

    @Override
    public String getName() {
        return lIIlIllI[lIlIlIII[1]];
    }

    private Item spawnDisc(Location location, double d, double d2, double d3) {
        ItemStack itemStack = new ItemStack(this.discs[this.random.nextInt(this.discs.length)]);
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lIlIlIII[13]);
        item.setVelocity(new Vector(d, d2, d3));
        return item;
    }
}

