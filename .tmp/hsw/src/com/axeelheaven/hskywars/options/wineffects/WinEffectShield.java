/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class WinEffectShield
implements WinEffect {
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ String[] lllIllIIl;
    private static final /* synthetic */ int[] lllIllIll;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ Color color;
    private final /* synthetic */ int price;

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectShield.lIlllIIIIlI(this.price, lllIllIll[3])) {
            bl = lllIllIll[3];
            "".length();
            if (((0xC9 ^ 0xC3) & ~(0x56 ^ 0x5C)) != 0) {
                return ((0x51 ^ 0x16) & ~(0x57 ^ 0x10)) != 0;
            }
        } else {
            bl = lllIllIll[2];
        }
        return bl;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectShield.lIlllIIIlII(player.isOnline() ? 1 : 0) && WinEffectShield.lIlllIIlIIl(player.getWorld(), world)) {
            n = lllIllIll[3];
            "".length();
            if ("  ".length() != "  ".length()) {
                return ((0x92 ^ 0x8D) & ~(4 ^ 0x1B)) != 0;
            }
        } else {
            n = lllIllIll[2];
        }
        return n != 0;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            private static final /* synthetic */ String[] lllllI;
            private static final /* synthetic */ int[] lIllIII;

            static {
                1.lllllIII();
                1.lIlIIIII();
            }

            private static boolean lllllIIl(int n, int n2) {
                return n >= n2;
            }

            private static boolean lllllIlI(int n) {
                return n == 0;
            }

            private static void lllllIII() {
                lIllIII = new int[4];
                1.lIllIII[0] = (0x63 ^ 0x20 ^ (0x14 ^ 0x7B)) & (0x64 ^ 0x3A ^ (0x46 ^ 0x34) ^ -" ".length());
                1.lIllIII[1] = "   ".length();
                1.lIllIII[2] = " ".length();
                1.lIllIII[3] = "  ".length();
            }

            private static void lIlIIIII() {
                lllllI = new String[lIllIII[2]];
                1.lllllI[1.lIllIII[0]] = 1.lIIlllll("XuhnS1mc0yiGKX+H5wSiB1DsusQJVmwwyE06ilXWewU=", "lfFvd");
            }

            private static String lIIlllll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIllIII[3], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }
            {
                this.duration = WinEffectShield.this.plugin.getSettings().getInt(lllllI[lIllIII[0]]) * lIllIII[1];
            }

            public void run() {
                if (!1.lllllIIl(this.duration, lIllIII[2]) || 1.lllllIlI(WinEffectShield.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    "".length();
                    if (-" ".length() >= "  ".length()) {
                        return;
                    }
                } else {
                    WinEffectShield.this.make(player);
                }
                this.duration -= lIllIII[2];
            }
        }.runTaskTimer((Plugin)this.plugin, 0L, 5L);
    }

    private static boolean lIlllIIIIlI(int n, int n2) {
        return n < n2;
    }

    private static boolean lIlllIIIlII(int n) {
        return n != 0;
    }

    private boolean isSkipEye(Player player, Location location) {
        boolean bl;
        double d = 1.5;
        if (WinEffectShield.lIlllIIIlIl(WinEffectShield.lIlllIIIllI(location.distance(player.getEyeLocation().add(player.getEyeLocation().getDirection().normalize().multiply(d))) / d, 0.8))) {
            bl = lllIllIll[3];
            "".length();
            if (" ".length() == "  ".length()) {
                return ((0xD9 ^ 0x80) & ~(0x4A ^ 0x13)) != 0;
            }
        } else {
            bl = lllIllIll[2];
        }
        return bl;
    }

    private static boolean lIlllIIIlIl(int n) {
        return n < 0;
    }

    private static String lIllIlllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIllIll[5], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private void make(Player player) {
        Iterator<Location> iterator = this.getCircles(player.getLocation()).iterator();
        while (WinEffectShield.lIlllIIIlII(iterator.hasNext() ? 1 : 0)) {
            Location location = iterator.next();
            double d = 0.0;
            while (WinEffectShield.lIlllIIIlIl(WinEffectShield.lIlllIIIIll(d, 2.7))) {
                Location location2 = location.clone().add(0.0, d, 0.0);
                if (WinEffectShield.lIlllIIIlII(this.isSkipEye(player, location2.clone()) ? 1 : 0)) {
                    "".length();
                    if (((0x74 ^ 0x5F) & ~(0x27 ^ 0xC)) != 0) {
                        return;
                    }
                } else {
                    this.plugin.getNmsInterface().displayParticle(location2.clone(), lllIllIIl[lllIllIll[3]], (float)this.color.getRed() / 255.0f, (float)this.color.getGreen() / 255.0f, (float)this.color.getBlue() / 255.0f, 0.0f, lllIllIll[2], 25.0);
                }
                d += 0.15;
                "".length();
                if ((30 + 62 - -15 + 56 ^ 122 + 162 - 128 + 11) != " ".length()) continue;
                return;
            }
            "".length();
            if (((107 + 96 - 147 + 136 ^ 69 + 60 - 104 + 112) & (21 + 3 - -133 + 56 ^ 7 + 98 - 34 + 85 ^ -" ".length())) == 0) continue;
            return;
        }
    }

    public WinEffectShield(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
        this.color = Color.fromBGR((int)lllIllIll[0], (int)lllIllIll[1], (int)lllIllIll[2]);
    }

    private static int lIlllIIIllI(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static int lIlllIIIIll(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    static {
        WinEffectShield.lIlllIIIIIl();
        WinEffectShield.lIllIllllIl();
    }

    private static void lIllIllllIl() {
        lllIllIIl = new String[lllIllIll[5]];
        WinEffectShield.lllIllIIl[WinEffectShield.lllIllIll[2]] = WinEffectShield.lIllIlllIll("WufHwHC8d7s=", "FWsAh");
        WinEffectShield.lllIllIIl[WinEffectShield.lllIllIll[3]] = WinEffectShield.lIllIllllII("NiMlCgErKCQ=", "dfaYU");
    }

    private static boolean lIlllIIlIIl(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private ArrayList<Location> getCircles(Location location) {
        double d = 0.3141592653589793;
        ArrayList<Location> arrayList = new ArrayList<Location>();
        int n = lllIllIll[2];
        while (WinEffectShield.lIlllIIIIlI(n, lllIllIll[4])) {
            double d2 = (double)n * d;
            double d3 = location.getX() + 1.4 * Math.cos(d2);
            double d4 = location.getZ() + 1.4 * Math.sin(d2);
            arrayList.add(new Location(location.getWorld(), d3, location.getY(), d4));
            "".length();
            ++n;
            "".length();
            if ((155 + 171 - 197 + 46 ^ 116 + 46 - 40 + 49) >= (0xA7 ^ 0x8E ^ (0x3E ^ 0x13))) continue;
            return null;
        }
        return arrayList;
    }

    private static void lIlllIIIIIl() {
        lllIllIll = new int[6];
        WinEffectShield.lllIllIll[0] = 74 + 27 - -90 + 2;
        WinEffectShield.lllIllIll[1] = 236 + 212 - 368 + 175;
        WinEffectShield.lllIllIll[2] = (0x56 ^ 0x1E ^ (0xD1 ^ 0x93)) & (0x58 ^ 0x4B ^ (0xA6 ^ 0xBF) ^ -" ".length());
        WinEffectShield.lllIllIll[3] = " ".length();
        WinEffectShield.lllIllIll[4] = 34 + 124 - 56 + 34 ^ 77 + 45 - 0 + 34;
        WinEffectShield.lllIllIll[5] = "  ".length();
    }

    private static String lIllIllllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIllIll[2];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIllIll[2];
        while (WinEffectShield.lIlllIIIIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @Override
    public String getName() {
        return lllIllIIl[lllIllIll[2]];
    }
}

