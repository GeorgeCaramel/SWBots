/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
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
import com.axeelheaven.hskywars.util.xseries.XSound;
import io.netty.util.internal.ThreadLocalRandom;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectFlyCarpet
implements WinEffect {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ Random random;
    private static final /* synthetic */ String[] llIIlIl;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ int[] lIIIIlII;

    private static String lIIIllIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlII[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIlII[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        WinEffectFlyCarpet.lIllllIII();
        WinEffectFlyCarpet.lIIIllIIl();
    }

    private static boolean lIllllllI(Object object, Object object2) {
        return object == object2;
    }

    private static void lIIIllIIl() {
        llIIlIl = new String[lIIIIlII[0]];
        WinEffectFlyCarpet.llIIlIl[WinEffectFlyCarpet.lIIIIlII[1]] = WinEffectFlyCarpet.lIIIllIII("UU4eR/ia4+uBZi0Fr4OG5Q==", "egOry");
    }

    @Override
    public String getName() {
        return llIIlIl[lIIIIlII[1]];
    }

    private double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectFlyCarpet.lIllllIlI(this.price, lIIIIlII[0])) {
            bl = lIIIIlII[0];
            "".length();
            if ("   ".length() == 0) {
                return ((0x19 ^ 0x22 ^ (0x54 ^ 0x2E)) & (122 + 119 - 40 + 4 ^ 29 + 97 - 100 + 114 ^ -" ".length())) != 0;
            }
        } else {
            bl = lIIIIlII[1];
        }
        return bl;
    }

    private static boolean lIlllllIl(int n) {
        return n != 0;
    }

    private static boolean lIllllIlI(int n, int n2) {
        return n < n2;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        player.teleport(location.getWorld().getHighestBlockAt(player.getLocation()).getLocation().add(0.5, 5.0, 0.5));
        "".length();
        final ArrayList<FallingBlock> arrayList = new ArrayList<FallingBlock>();
        final FallingBlock fallingBlock = location.getWorld().spawnFallingBlock(player.getLocation(), XMaterial.WHITE_CARPET.parseMaterial(), (byte)this.random(0.0, 15.0));
        fallingBlock.setDropItem(lIIIIlII[1]);
        int n = lIIIIlII[1];
        while (WinEffectFlyCarpet.lIllllIlI(n, lIIIIlII[2])) {
            arrayList.add(location.getWorld().spawnFallingBlock(player.getLocation(), XMaterial.WHITE_CARPET.parseMaterial(), fallingBlock.getBlockData()));
            "".length();
            ++n;
            "".length();
            if ("   ".length() == "   ".length()) continue;
            return null;
        }
        fallingBlock.setPassenger((Entity)player);
        "".length();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            private static final /* synthetic */ String[] llIlIlII;
            private static final /* synthetic */ int[] llIllIIl;

            private static void lIIIllIlll() {
                llIlIlII = new String[llIllIIl[2]];
                1.llIlIlII[1.llIllIIl[0]] = 1.lIIIllIllI("GSIhPgYeJiYhMAMkIXsrCDAmNCsZHD80KQ==", "mCRUY");
            }

            private static boolean lIIIllllll(Object object) {
                return object != null;
            }

            private static boolean lIIIlllIll(int n) {
                return n != 0;
            }

            private static boolean lIIlIIIIll(int n, int n2) {
                return n < n2;
            }

            private static boolean lIIIllllIl(Object object) {
                return object == null;
            }

            private static void lIIIlllIIl() {
                llIllIIl = new int[9];
                1.llIllIIl[0] = (0x8D ^ 0x90) & ~(0x38 ^ 0x25);
                1.llIllIIl[1] = 0x55 ^ 0x41;
                1.llIllIIl[2] = " ".length();
                1.llIllIIl[3] = "  ".length();
                1.llIllIIl[4] = "   ".length();
                1.llIllIIl[5] = 0xA4 ^ 0xA0;
                1.llIllIIl[6] = 59 + 130 - 100 + 84 ^ 130 + 69 - 186 + 155;
                1.llIllIIl[7] = 138 + 7 - 2 + 4 ^ 125 + 119 - 95 + 0;
                1.llIllIIl[8] = 0xA2 ^ 0xA5;
            }

            public void run() {
                if (!1.lIIIlllIlI(this.duration, llIllIIl[2]) || !1.lIIIlllIll(WinEffectFlyCarpet.this.check(player, location.getWorld()) ? 1 : 0) || 1.lIIIlllIll(fallingBlock.isOnGround() ? 1 : 0)) {
                    fallingBlock.remove();
                    arrayList.forEach(fallingBlock -> {
                        if (1.lIIlIIIIlI(fallingBlock.isDead() ? 1 : 0)) {
                            fallingBlock.remove();
                        }
                        if (1.lIIIlllIll(fallingBlock.isOnGround() ? 1 : 0)) {
                            fallingBlock.getLocation().getBlock().setType(XMaterial.AIR.parseMaterial());
                        }
                    });
                    this.cancel();
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    Entity entity;
                    if (1.lIIIllllIl(fallingBlock.getPassenger())) {
                        fallingBlock.setPassenger((Entity)player);
                        "".length();
                    }
                    if (1.lIIIllllll(entity = player.getVehicle()) && 1.lIIIlllIll(entity instanceof FallingBlock)) {
                        Vector vector = player.getLocation().getDirection();
                        ((FallingBlock)arrayList.get(llIllIIl[0])).teleport(fallingBlock.getLocation().add(0.0, 0.0, -1.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[2])).teleport(fallingBlock.getLocation().add(0.0, 0.0, 1.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[3])).teleport(fallingBlock.getLocation().add(-1.0, 0.0, 0.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[4])).teleport(fallingBlock.getLocation().add(-1.0, 0.0, -1.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[5])).teleport(fallingBlock.getLocation().add(-1.0, 0.0, 1.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[6])).teleport(fallingBlock.getLocation().add(-2.0, 0.0, 0.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[7])).teleport(fallingBlock.getLocation().add(-2.0, 0.0, -1.0));
                        "".length();
                        ((FallingBlock)arrayList.get(llIllIIl[8])).teleport(fallingBlock.getLocation().add(-2.0, 0.0, 1.0));
                        "".length();
                        arrayList.forEach(fallingBlock -> fallingBlock.setVelocity(vector));
                        fallingBlock.setVelocity(vector);
                    }
                    if (!1.lIIlIIIIIl(this.duration, llIllIIl[6]) || 1.lIIlIIIIlI(this.duration)) {
                        location.getWorld().playSound(fallingBlock.getLocation(), XSound.BLOCK_WOOL_STEP.parseSound(), 2.0f, 10.0f);
                    }
                }
                this.duration -= llIllIIl[2];
            }

            static {
                1.lIIIlllIIl();
                1.lIIIllIlll();
            }

            private static String lIIIllIllI(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = llIllIIl[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = llIllIIl[0];
                while (1.lIIlIIIIll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((0x9D ^ 0x83 ^ (0x78 ^ 0x62)) != " ".length()) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }
            {
                this.duration = WinEffectFlyCarpet.this.plugin.getSettings().getInt(llIlIlII[llIllIIl[0]]) * llIllIIl[1];
            }

            private static boolean lIIlIIIIlI(int n) {
                return n == 0;
            }

            private static boolean lIIlIIIIIl(int n, int n2) {
                return n != n2;
            }

            private static boolean lIIIlllIlI(int n, int n2) {
                return n >= n2;
            }
        }.runTaskTimer((Plugin)this.plugin, 1L, 1L);
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectFlyCarpet.lIlllllIl(player.isOnline() ? 1 : 0) && WinEffectFlyCarpet.lIllllllI(player.getWorld(), world)) {
            n = lIIIIlII[0];
            "".length();
            if (((0x8E ^ 0x96) & ~(0x8C ^ 0x94)) > (0x26 ^ 0x22)) {
                return ((0xA ^ 0x69) & ~(0xF2 ^ 0x91)) != 0;
            }
        } else {
            n = lIIIIlII[1];
        }
        return n != 0;
    }

    private static void lIllllIII() {
        lIIIIlII = new int[5];
        WinEffectFlyCarpet.lIIIIlII[0] = " ".length();
        WinEffectFlyCarpet.lIIIIlII[1] = (0xF6 ^ 0xA4) & ~(0xEA ^ 0xB8);
        WinEffectFlyCarpet.lIIIIlII[2] = 0x68 ^ 0xC ^ (0x23 ^ 0x4E);
        WinEffectFlyCarpet.lIIIIlII[3] = 0x69 ^ 0x61;
        WinEffectFlyCarpet.lIIIIlII[4] = "  ".length();
    }

    public WinEffectFlyCarpet(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
        this.random = new Random();
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }
}

