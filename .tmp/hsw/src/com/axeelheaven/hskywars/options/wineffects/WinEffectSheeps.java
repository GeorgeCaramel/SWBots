/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.DyeColor
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Sheep
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import com.axeelheaven.hskywars.util.NBTEditor;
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
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sheep;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectSheeps
implements WinEffect {
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ String[] lIIllIII;
    private final /* synthetic */ int price;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIIlllll;
    private final /* synthetic */ Random random;

    @Override
    public String getName() {
        return lIIllIII[lIIlllll[1]];
    }

    private static boolean lllIIIlII(Object object, Object object2) {
        return object == object2;
    }

    private double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private static boolean lllIIIIll(int n) {
        return n != 0;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectSheeps.lllIIIIII(this.price, lIIlllll[0])) {
            bl = lIIlllll[0];
            "".length();
            if (null != null) {
                return ((0x20 ^ 0x1E) & ~(0x1D ^ 0x23)) != 0;
            }
        } else {
            bl = lIIlllll[1];
        }
        return bl;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            private static final /* synthetic */ int[] lIlllIlI;
            private static final /* synthetic */ String[] lIlIllIl;
            final /* synthetic */ List<Entity> entities;

            private static String llllIIIII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlllIlI[5]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIlllIlI[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lllllIlIl() {
                lIlllIlI = new int[6];
                1.lIlllIlI[0] = "   ".length() & ("   ".length() ^ -" ".length());
                1.lIlllIlI[1] = "   ".length();
                1.lIlllIlI[2] = " ".length();
                1.lIlllIlI[3] = 0x9C ^ 0xB4 ^ (0x36 ^ 0x66);
                1.lIlllIlI[4] = "  ".length();
                1.lIlllIlI[5] = 0x3F ^ 0x72 ^ (0x72 ^ 0x37);
            }

            private static void llllIIIll() {
                lIlIllIl = new String[lIlllIlI[4]];
                1.lIlIllIl[1.lIlllIlI[0]] = 1.lllIlllll("PRslJjQ6HyI5AicdJWMZLAkiLBk9JTssGw==", "IzVMk");
                1.lIlIllIl[1.lIlllIlI[2]] = 1.llllIIIII("0Mow3AOXbGI=", "FafLX");
            }

            private static boolean lllllllll(int n, int n2) {
                return n < n2;
            }

            private static boolean llllllIII(int n, int n2) {
                return n >= n2;
            }

            private static String lllIlllll(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIlllIlI[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIlllIlI[0];
                while (1.lllllllll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ("   ".length() == "   ".length()) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }
            {
                this.duration = WinEffectSheeps.this.plugin.getSettings().getInt(lIlIllIl[lIlllIlI[0]]) * lIlllIlI[1];
                this.entities = new ArrayList<Entity>();
            }

            static {
                1.lllllIlIl();
                1.llllIIIll();
            }

            private static boolean llllllIIl(int n) {
                return n == 0;
            }

            private static boolean lllllllII(int n) {
                return n != 0;
            }

            public void run() {
                if (!1.llllllIII(this.duration, lIlllIlI[2]) || 1.llllllIIl(WinEffectSheeps.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    this.entities.forEach(entity -> entity.remove());
                    "".length();
                    if (((0xF2 ^ 0xAD ^ (0xDD ^ 0xBF)) & (0x2F ^ 0x74 ^ (0xF7 ^ 0x91) ^ -" ".length())) != 0) {
                        return;
                    }
                } else {
                    Sheep sheep = (Sheep)location.getWorld().spawn(player.getLocation(), Sheep.class);
                    sheep.setColor(DyeColor.values()[ThreadLocalRandom.current().nextInt(DyeColor.values().length - lIlllIlI[2])]);
                    sheep.setVelocity(new Vector(WinEffectSheeps.this.random(-0.5, 0.5), 1.5, WinEffectSheeps.this.random(-0.5, 0.5)));
                    if (1.lllllllII(WinEffectSheeps.this.random.nextBoolean() ? 1 : 0)) {
                        sheep.setBaby();
                        "".length();
                        if (null != null) {
                            return;
                        }
                    } else {
                        sheep.setAdult();
                    }
                    sheep.setAgeLock(lIlllIlI[2]);
                    sheep.setNoDamageTicks(lIlllIlI[3]);
                    sheep.setMaxHealth(100.0);
                    sheep.setHealth(sheep.getMaxHealth());
                    location.getWorld().playSound(player.getLocation(), XSound.ENTITY_CHICKEN_EGG.parseSound(), 2.0f, 2.0f);
                    this.entities.add((Entity)sheep);
                    "".length();
                    this.entities.forEach(entity -> {
                        if (1.lllllllII(entity.isOnGround() ? 1 : 0) && 1.llllllIIl(entity.isDead() ? 1 : 0)) {
                            Object[] objectArray = new Object[lIlllIlI[2]];
                            objectArray[1.lIlllIlI[0]] = lIlIllIl[lIlllIlI[2]];
                            NBTEditor.set(entity, lIlllIlI[2], objectArray);
                            "".length();
                        }
                    });
                }
                this.duration -= lIlllIlI[2];
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    public WinEffectSheeps(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
        this.random = new Random();
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static void llIllIIII() {
        lIIllIII = new String[lIIlllll[0]];
        WinEffectSheeps.lIIllIII[WinEffectSheeps.lIIlllll[1]] = WinEffectSheeps.llIlIllll("TvZzpBYytrQ=", "noxLJ");
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectSheeps.lllIIIIll(player.isOnline() ? 1 : 0) && WinEffectSheeps.lllIIIlII(player.getWorld(), world)) {
            n = lIIlllll[0];
            "".length();
            if (-"   ".length() > 0) {
                return ((0x5C ^ 0x61) & ~(0xAB ^ 0x96)) != 0;
            }
        } else {
            n = lIIlllll[1];
        }
        return n != 0;
    }

    private static String llIlIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lllIIIIII(int n, int n2) {
        return n < n2;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void llIlllllI() {
        lIIlllll = new int[3];
        WinEffectSheeps.lIIlllll[0] = " ".length();
        WinEffectSheeps.lIIlllll[1] = (0xC4 ^ 0xA9 ^ (0x19 ^ 0x7A)) & (0x2B ^ 0x1D ^ (0x34 ^ 0xC) ^ -" ".length());
        WinEffectSheeps.lIIlllll[2] = "  ".length();
    }

    static {
        WinEffectSheeps.llIlllllI();
        WinEffectSheeps.llIllIIII();
    }
}

