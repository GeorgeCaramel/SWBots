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

public class WinEffectVulcanWool
implements WinEffect {
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] lIIlIIII;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ int[] lIIlIlII;
    private final /* synthetic */ HSkyWars plugin;

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectVulcanWool.llIlIlIII(player.isOnline() ? 1 : 0) && WinEffectVulcanWool.llIlIlIIl(player.getWorld(), world)) {
            n = lIIlIlII[0];
            "".length();
            if ("  ".length() >= "   ".length()) {
                return ((186 + 89 - 214 + 160 ^ 34 + 99 - 100 + 113) & (3 ^ 0x22 ^ (0x78 ^ 0x16) ^ -" ".length())) != 0;
            }
        } else {
            n = lIIlIlII[1];
        }
        return n != 0;
    }

    private static void llIIllllI() {
        lIIlIIII = new String[lIIlIlII[0]];
        WinEffectVulcanWool.lIIlIIII[WinEffectVulcanWool.lIIlIlII[1]] = WinEffectVulcanWool.llIIlllIl("PyIhMi8HACI+Ig==", "iWMQN");
    }

    private static String llIIlllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlII[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlII[1];
        while (WinEffectVulcanWool.llIlIIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static boolean llIlIlIIl(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            private static final /* synthetic */ int[] lllIlIlII;
            final /* synthetic */ List<FallingBlock> fallinBlocks;
            private static final /* synthetic */ String[] lllIlIIll;
            /* synthetic */ int duration;

            static {
                1.lIllIlIIIll();
                1.lIllIIlllll();
            }

            private static String lIllIIllllI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lllIlIlII[3], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lIllIIlllll() {
                lllIlIIll = new String[lllIlIlII[2]];
                1.lllIlIIll[1.lllIlIlII[0]] = 1.lIllIIllllI("AolIJLfdeJpQwA1fkmdap8G23iRAwUsKMANIsd9qV0Q=", "mqqwW");
            }

            public void run() {
                if (!1.lIllIlIIlII(this.duration, lllIlIlII[2]) || 1.lIllIlIIlIl(WinEffectVulcanWool.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    this.fallinBlocks.forEach(fallingBlock -> {
                        if (1.lIllIlIIlIl(fallingBlock.isDead() ? 1 : 0)) {
                            fallingBlock.remove();
                        }
                        if (1.lIllIlIIllI(fallingBlock.isOnGround() ? 1 : 0)) {
                            fallingBlock.getLocation().getBlock().setType(XMaterial.AIR.parseMaterial());
                        }
                    });
                    "".length();
                    if (-(6 ^ 2) > 0) {
                        return;
                    }
                } else {
                    FallingBlock fallingBlock2 = WinEffectVulcanWool.this.spawnWool(player.getLocation(), WinEffectVulcanWool.this.random(-0.5, 0.5), 0.75, WinEffectVulcanWool.this.random(-0.5, 0.5));
                    fallingBlock2.setDropItem(lllIlIlII[0]);
                    fallingBlock2.setHurtEntities(lllIlIlII[0]);
                    this.fallinBlocks.add(fallingBlock2);
                    "".length();
                }
                this.duration -= lllIlIlII[2];
            }

            private static void lIllIlIIIll() {
                lllIlIlII = new int[4];
                1.lllIlIlII[0] = "   ".length() & ~"   ".length();
                1.lllIlIlII[1] = 0x84 ^ 0xB9 ^ (0x11 ^ 0x2A);
                1.lllIlIlII[2] = " ".length();
                1.lllIlIlII[3] = "  ".length();
            }

            private static boolean lIllIlIIlIl(int n) {
                return n == 0;
            }
            {
                this.duration = WinEffectVulcanWool.this.plugin.getSettings().getInt(lllIlIIll[lllIlIlII[0]]) * lllIlIlII[1];
                this.fallinBlocks = new ArrayList<FallingBlock>();
            }

            private static boolean lIllIlIIllI(int n) {
                return n != 0;
            }

            private static boolean lIllIlIIlII(int n, int n2) {
                return n >= n2;
            }
        }.runTaskTimer((Plugin)this.plugin, 2L, 2L);
    }

    public WinEffectVulcanWool(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private FallingBlock spawnWool(Location location, double d, double d2, double d3) {
        FallingBlock fallingBlock = location.getWorld().spawnFallingBlock(location, XMaterial.WHITE_WOOL.parseMaterial(), (byte)ThreadLocalRandom.current().nextInt(lIIlIlII[2]));
        fallingBlock.setVelocity(new Vector(d, d2, d3));
        return fallingBlock;
    }

    static {
        WinEffectVulcanWool.llIlIIllI();
        WinEffectVulcanWool.llIIllllI();
    }

    private static void llIlIIllI() {
        lIIlIlII = new int[3];
        WinEffectVulcanWool.lIIlIlII[0] = " ".length();
        WinEffectVulcanWool.lIIlIlII[1] = (0xD7 ^ 0xA0 ^ (0x65 ^ 0x48)) & (0xF8 ^ 0xA6 ^ (0x84 ^ 0x80) ^ -" ".length());
        WinEffectVulcanWool.lIIlIlII[2] = 0xAD ^ 0x8D ^ (0xB7 ^ 0x98);
    }

    private double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private static boolean llIlIlIII(int n) {
        return n != 0;
    }

    private static boolean llIlIIlll(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getName() {
        return lIIlIIII[lIIlIlII[1]];
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectVulcanWool.llIlIIlll(this.price, lIIlIlII[0])) {
            bl = lIIlIlII[0];
            "".length();
            if ((0x4D ^ 0x48) <= 0) {
                return ("  ".length() & ~"  ".length()) != 0;
            }
        } else {
            bl = lIIlIlII[1];
        }
        return bl;
    }
}

