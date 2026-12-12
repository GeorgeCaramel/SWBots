/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.FallingBlock
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import io.netty.util.internal.ThreadLocalRandom;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectVulcan
implements WinEffect {
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] lIlIllII;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIllIIIl;
    private final /* synthetic */ boolean permission;

    private static String lllIlllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllIIIl[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllIIIl[1];
        while (WinEffectVulcan.llllIIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0xE3 ^ 0xAA) & ~(0xD9 ^ 0x90)) == ((0x86 ^ 0x95) & ~(0xA3 ^ 0xB0))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            final /* synthetic */ List<FallingBlock> fallinBlocks;
            private static final /* synthetic */ int[] llIIllIII;
            private static final /* synthetic */ String[] llIIlIlll;

            private static String lIIlIlllIll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIllIII[3]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(llIIllIII[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }
            {
                this.duration = WinEffectVulcan.this.plugin.getSettings().getInt(llIIlIlll[llIIllIII[0]]) * llIIllIII[1];
                this.fallinBlocks = new ArrayList<FallingBlock>();
            }

            private static boolean lIlIIIlIIIl(int n, int n2) {
                return n >= n2;
            }

            public void run() {
                if (!1.lIlIIIlIIIl(this.duration, llIIllIII[2]) || 1.lIlIIIlIIlI(WinEffectVulcan.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    this.fallinBlocks.forEach(fallingBlock -> {
                        if (1.lIlIIIlIIlI(fallingBlock.isDead() ? 1 : 0)) {
                            fallingBlock.remove();
                        }
                        if (1.lIlIIIlIlIl(fallingBlock.isOnGround() ? 1 : 0)) {
                            fallingBlock.getLocation().getBlock().setType(XMaterial.AIR.parseMaterial());
                        }
                    });
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    FallingBlock fallingBlock2 = WinEffectVulcan.this.spawnFire(player.getLocation(), WinEffectVulcan.this.random(-0.5, 0.5), 0.75, WinEffectVulcan.this.random(-0.5, 0.5));
                    fallingBlock2.setDropItem(llIIllIII[0]);
                    fallingBlock2.setHurtEntities(llIIllIII[0]);
                    fallingBlock2.setFireTicks(llIIllIII[0]);
                    this.fallinBlocks.add(fallingBlock2);
                    "".length();
                }
                player.setFireTicks(llIIllIII[0]);
                this.duration -= llIIllIII[2];
            }

            static {
                1.lIlIIIlIIII();
                1.lIIlIllllII();
            }

            private static void lIlIIIlIIII() {
                llIIllIII = new int[5];
                1.llIIllIII[0] = (0x77 ^ 0x6D) & ~(0x7F ^ 0x65);
                1.llIIllIII[1] = 125 + 70 - 118 + 71 ^ 101 + 112 - 161 + 94;
                1.llIIllIII[2] = " ".length();
                1.llIIllIII[3] = 7 + 37 - -89 + 22 ^ 100 + 60 - 107 + 94;
                1.llIIllIII[4] = "  ".length();
            }

            private static void lIIlIllllII() {
                llIIlIlll = new String[llIIllIII[2]];
                1.llIIlIlll[1.llIIllIII[0]] = 1.lIIlIlllIll("wzHE4cHW2/lf90+VIx1ghc9naWTDf7/90/lUprqxkYY=", "kBWyX");
            }

            private static boolean lIlIIIlIlIl(int n) {
                return n != 0;
            }

            private static boolean lIlIIIlIIlI(int n) {
                return n == 0;
            }
        }.runTaskTimer((Plugin)this.plugin, 2L, 2L);
    }

    private double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private static void llllIIlII() {
        lIllIIIl = new int[2];
        WinEffectVulcan.lIllIIIl[0] = " ".length();
        WinEffectVulcan.lIllIIIl[1] = (0x25 ^ 0x7F) & ~(0x17 ^ 0x4D);
    }

    @Override
    public String getName() {
        return lIlIllII[lIllIIIl[1]];
    }

    private static boolean llllIIlIl(int n, int n2) {
        return n < n2;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    public WinEffectVulcan(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
    }

    private static void lllIllllI() {
        lIlIllII = new String[lIllIIIl[0]];
        WinEffectVulcan.lIlIllII[WinEffectVulcan.lIllIIIl[1]] = WinEffectVulcan.lllIlllIl("GCUkFSkg", "NPHvH");
    }

    private FallingBlock spawnFire(Location location, double d, double d2, double d3) {
        FallingBlock fallingBlock = location.getWorld().spawnFallingBlock(location, XMaterial.FIRE.parseMaterial(), lIllIIIl[1]);
        fallingBlock.setVelocity(new Vector(d, d2, d3));
        return fallingBlock;
    }

    private static boolean llllIIlll(Object object, Object object2) {
        return object == object2;
    }

    private static boolean llllIIllI(int n) {
        return n != 0;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectVulcan.llllIIlIl(this.price, lIllIIIl[0])) {
            bl = lIllIIIl[0];
            "".length();
            if (((173 + 191 - 218 + 60 ^ 20 + 88 - -84 + 3) & (165 + 27 - 119 + 116 ^ 139 + 53 - 134 + 118 ^ -" ".length())) >= "  ".length()) {
                return ((162 + 159 - 307 + 163 ^ 63 + 77 - 44 + 37) & (0x22 ^ 0x4E ^ (0xC0 ^ 0x98) ^ -" ".length())) != 0;
            }
        } else {
            bl = lIllIIIl[1];
        }
        return bl;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectVulcan.llllIIllI(player.isOnline() ? 1 : 0) && WinEffectVulcan.llllIIlll(player.getWorld(), world)) {
            n = lIllIIIl[0];
            "".length();
            if (-" ".length() >= "  ".length()) {
                return ((0x71 ^ 0x60) & ~(0x21 ^ 0x30)) != 0;
            }
        } else {
            n = lIllIIIl[1];
        }
        return n != 0;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    static {
        WinEffectVulcan.llllIIlII();
        WinEffectVulcan.lllIllllI();
    }
}

