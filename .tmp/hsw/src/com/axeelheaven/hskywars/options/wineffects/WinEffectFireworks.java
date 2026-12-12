/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.FireworkEffect
 *  org.bukkit.FireworkEffect$Type
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Firework
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.meta.FireworkMeta
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class WinEffectFireworks
implements WinEffect {
    private final /* synthetic */ Random random;
    private static final /* synthetic */ int[] llIIllll;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ int price;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llIIllII;

    static {
        WinEffectFireworks.lIIIllIIII();
        WinEffectFireworks.lIIIlIllIl();
    }

    private static String lIIIlIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIllIIIl(int n, int n2) {
        return n < n2;
    }

    private static void lIIIllIIII() {
        llIIllll = new int[3];
        WinEffectFireworks.llIIllll[0] = " ".length();
        WinEffectFireworks.llIIllll[1] = (0xEF ^ 0xA8 ^ (0xDE ^ 0xA0)) & (112 + 77 - 88 + 59 ^ 25 + 113 - -11 + 4 ^ -" ".length());
        WinEffectFireworks.llIIllll[2] = "  ".length();
    }

    private static boolean lIIIllIIlI(int n) {
        return n != 0;
    }

    private static boolean lIIIllIIll(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public String getName() {
        return llIIllII[llIIllll[1]];
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void lIIIlIllIl() {
        llIIllII = new String[llIIllll[0]];
        WinEffectFireworks.llIIllII[WinEffectFireworks.llIIllll[1]] = WinEffectFireworks.lIIIlIIlll("V9984Vodche0WRu28KZI9g==", "GAFCz");
    }

    public WinEffectFireworks(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.random = new Random();
        this.price = n;
        this.permission = bl;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            private static final /* synthetic */ String[] lllI;
            private static final /* synthetic */ int[] lIIIl;

            static {
                1.lllI();
                1.llII();
            }

            private static void llII() {
                lllI = new String[lIIIl[2]];
                1.lllI[1.lIIIl[0]] = 1.lI("Gel1EH5LBa7L0sp8dKVdUlQtnxkj0cDRsMl9eRFOWhA=", "cEFuB");
            }

            private static String lI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIl[5]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIIIl[6], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lllI() {
                lIIIl = new int[7];
                1.lIIIl[0] = (0xD2 ^ 0xAA ^ (0x38 ^ 0x11)) & (0x21 ^ 0x3D ^ (0xED ^ 0xA0) ^ -" ".length());
                1.lIIIl[1] = "   ".length();
                1.lIIIl[2] = " ".length();
                1.lIIIl[3] = 0xF ^ 0x5B ^ (0xEA ^ 0xBA);
                1.lIIIl[4] = (0xDE ^ 0x97) + (114 + 29 - -35 + 57) - (0xA2 ^ 0xC3) + (0x4B ^ 0x67);
                1.lIIIl[5] = 0x85 ^ 0x8D;
                1.lIIIl[6] = "  ".length();
            }

            private static boolean llll(int n, int n2) {
                return n >= n2;
            }

            private static boolean lIIII(int n) {
                return n == 0;
            }
            {
                this.duration = WinEffectFireworks.this.plugin.getSettings().getInt(lllI[lIIIl[0]]) * lIIIl[1];
            }

            public void run() {
                if (!1.llll(this.duration, lIIIl[2]) || 1.lIIII(WinEffectFireworks.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    "".length();
                    if (((0xE5 ^ 0xA7) & ~(0xEA ^ 0xA8)) != 0) {
                        return;
                    }
                } else {
                    Firework firework = (Firework)location.getWorld().spawn(player.getLocation(), Firework.class);
                    FireworkMeta fireworkMeta = firework.getFireworkMeta();
                    FireworkEffect.Type type = FireworkEffect.Type.values()[WinEffectFireworks.this.random.nextInt(lIIIl[3])];
                    Color color = Color.fromBGR((int)WinEffectFireworks.this.random.nextInt(lIIIl[4]), (int)WinEffectFireworks.this.random.nextInt(lIIIl[4]), (int)WinEffectFireworks.this.random.nextInt(lIIIl[4]));
                    Color color2 = Color.fromBGR((int)WinEffectFireworks.this.random.nextInt(lIIIl[4]), (int)WinEffectFireworks.this.random.nextInt(lIIIl[4]), (int)WinEffectFireworks.this.random.nextInt(lIIIl[4]));
                    FireworkEffect fireworkEffect = FireworkEffect.builder().withColor(color).withFade(color2).with(type).build();
                    fireworkMeta.addEffect(fireworkEffect);
                    fireworkMeta.setPower(lIIIl[0]);
                    firework.setFireworkMeta(fireworkMeta);
                }
                this.duration -= lIIIl[2];
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectFireworks.lIIIllIIlI(player.isOnline() ? 1 : 0) && WinEffectFireworks.lIIIllIIll(player.getWorld(), world)) {
            n = llIIllll[0];
            "".length();
            if (" ".length() >= "   ".length()) {
                return ((0x2B ^ 0x53 ^ (0x70 ^ 0x35)) & (87 + 91 - 127 + 95 ^ 142 + 150 - 278 + 161 ^ -" ".length())) != 0;
            }
        } else {
            n = llIIllll[1];
        }
        return n != 0;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectFireworks.lIIIllIIIl(this.price, llIIllll[0])) {
            bl = llIIllll[0];
            "".length();
            if (((0xD ^ 0x2A) & ~(0x6C ^ 0x4B)) == "  ".length()) {
                return ((0xF9 ^ 0xAC) & ~(0x6F ^ 0x3A)) != 0;
            }
        } else {
            bl = llIIllll[1];
        }
        return bl;
    }
}

