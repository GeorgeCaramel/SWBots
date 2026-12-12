/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Chicken
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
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
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectChickens
implements WinEffect {
    private final /* synthetic */ int price;
    private final /* synthetic */ Random random;
    private static final /* synthetic */ String[] llIIIlll;
    private static final /* synthetic */ int[] lllllIlI;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ HSkyWars plugin;

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void lIIIIllIll() {
        llIIIlll = new String[lllllIlI[0]];
        WinEffectChickens.llIIIlll[WinEffectChickens.lllllIlI[1]] = WinEffectChickens.lIIIIllIIl("5IfxzM98vEVcIOlo3YnaMg==", "KWQny");
    }

    private static boolean lIlIlIllIl(int n, int n2) {
        return n < n2;
    }

    static {
        WinEffectChickens.lIlIlIllII();
        WinEffectChickens.lIIIIllIll();
    }

    private static void lIlIlIllII() {
        lllllIlI = new int[4];
        WinEffectChickens.lllllIlI[0] = " ".length();
        WinEffectChickens.lllllIlI[1] = (0x5D ^ 0x58) & ~(0x7F ^ 0x7A);
        WinEffectChickens.lllllIlI[2] = 137 + 35 - 111 + 101 ^ 94 + 109 - 114 + 81;
        WinEffectChickens.lllllIlI[3] = "  ".length();
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static boolean lIlIlIlllI(int n) {
        return n != 0;
    }

    private static String lIIIIllIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllllIlI[2]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllllIlI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectChickens.lIlIlIllIl(this.price, lllllIlI[0])) {
            bl = lllllIlI[0];
            "".length();
            if (((0xD2 ^ 0x95 ^ (0x7F ^ 0x59)) & (174 + 170 - 117 + 19 ^ 48 + 6 - 36 + 133 ^ -" ".length())) <= -" ".length()) {
                return ((0x27 ^ 0x75 ^ (0x58 ^ 0x2F)) & (0xF1 ^ 0x99 ^ (0xD1 ^ 0x9C) ^ -" ".length())) != 0;
            }
        } else {
            bl = lllllIlI[1];
        }
        return bl;
    }

    private static boolean lIlIlIllll(Object object, Object object2) {
        return object == object2;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectChickens.lIlIlIlllI(player.isOnline() ? 1 : 0) && WinEffectChickens.lIlIlIllll(player.getWorld(), world)) {
            n = lllllIlI[0];
            "".length();
            if ("  ".length() > "   ".length()) {
                return ((181 + 53 - 232 + 182 ^ 27 + 130 - 39 + 42) & (0x2A ^ 0x20 ^ (0x43 ^ 0x51) ^ -" ".length())) != 0;
            }
        } else {
            n = lllllIlI[1];
        }
        return n != 0;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIlIlIIl;
            final /* synthetic */ List<Entity> entities;
            private static final /* synthetic */ String[] lIIIIlIIlI;
            /* synthetic */ int duration;

            public void run() {
                if (!1.llIlIIIllII(this.duration, lIIIlIlIIl[2]) || 1.llIlIIIllIl(WinEffectChickens.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    this.entities.forEach(entity -> entity.remove());
                    "".length();
                    if ("  ".length() != "  ".length()) {
                        return;
                    }
                } else {
                    Chicken chicken = (Chicken)player.getLocation().getWorld().spawn(player.getLocation(), Chicken.class);
                    chicken.setMaxHealth(500.0);
                    chicken.setHealth(chicken.getMaxHealth());
                    chicken.setVelocity(new Vector(WinEffectChickens.this.random(-0.5, 0.5), 1.5, WinEffectChickens.this.random(-0.5, 0.5)));
                    location.getWorld().playSound(chicken.getLocation(), XSound.ENTITY_FIREWORK_ROCKET_BLAST_FAR.parseSound(), 1.0f, 1.0f);
                    this.entities.add((Entity)chicken);
                    "".length();
                    this.entities.forEach(entity -> {
                        if (1.llIlIIIllIl(entity.isDead() ? 1 : 0)) {
                            WinEffectChickens.this.plugin.getNmsInterface().displayParticle(entity.getLocation(), lIIIIlIIlI[lIIIlIlIIl[2]], 0.0f, 0.0f, 0.0f, 1000.0f, lIIIlIlIIl[3], 25.0);
                            if (1.llIlIIlIIlI(entity.isOnGround() ? 1 : 0)) {
                                Object[] objectArray = new Object[lIIIlIlIIl[2]];
                                objectArray[1.lIIIlIlIIl[0]] = lIIIIlIIlI[lIIIlIlIIl[4]];
                                NBTEditor.set(entity, lIIIlIlIIl[2], objectArray);
                                "".length();
                            }
                        }
                    });
                }
                this.duration -= lIIIlIlIIl[2];
            }

            private static boolean llIlIIlIIll(int n, int n2) {
                return n < n2;
            }

            private static String llIIlIIlIIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIIlIlIIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean llIlIIIllII(int n, int n2) {
                return n >= n2;
            }

            private static boolean llIlIIIllIl(int n) {
                return n == 0;
            }

            static {
                1.llIlIIIlIll();
                1.llIIlIlIIII();
            }

            private static void llIlIIIlIll() {
                lIIIlIlIIl = new int[5];
                1.lIIIlIlIIl[0] = (0xA6 ^ 0xA9) & ~(0x46 ^ 0x49);
                1.lIIIlIlIIl[1] = "   ".length();
                1.lIIIlIlIIl[2] = " ".length();
                1.lIIIlIlIIl[3] = 0x90 ^ 0x9A;
                1.lIIIlIlIIl[4] = "  ".length();
            }

            private static void llIIlIlIIII() {
                lIIIIlIIlI = new String[lIIIlIlIIl[1]];
                1.lIIIIlIIlI[1.lIIIlIlIIl[0]] = 1.llIIlIIlIII("Oyw3Bjk8KDAZDyEqN0MUKj4wDBQ7EikMFg==", "OMDmf");
                1.lIIIIlIIlI[1.lIIIlIlIIl[2]] = 1.llIIlIIlIIl("1OMr8KLeu4Jd2dtHkAABPg==", "NfMvy");
                1.lIIIIlIIlI[1.lIIIlIlIIl[4]] = 1.llIIlIIlIIl("X3u2lPvbckI=", "IEBNp");
            }

            private static String llIIlIIlIII(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIIlIlIIl[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIIlIlIIl[0];
                while (1.llIlIIlIIll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ("   ".length() >= -" ".length()) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            private static boolean llIlIIlIIlI(int n) {
                return n != 0;
            }
            {
                this.duration = WinEffectChickens.this.plugin.getSettings().getInt(lIIIIlIIlI[lIIIlIlIIl[0]]) * lIIIlIlIIl[1];
                this.entities = new ArrayList<Entity>();
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    @Override
    public String getName() {
        return llIIIlll[lllllIlI[1]];
    }

    public WinEffectChickens(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.random = new Random();
        this.price = n;
        this.permission = bl;
    }
}

