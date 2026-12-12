/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.EnderDragon
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import com.axeelheaven.hskywars.util.xseries.XSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class WinEffectDragon
implements WinEffect {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] llIIlIIl;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] llIIlIII;

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        location.getWorld().playSound(player.getLocation(), XSound.ENTITY_ENDER_DRAGON_GROWL.parseSound(), 1.0f, 1.0f);
        final EnderDragon enderDragon = (EnderDragon)player.getWorld().spawn(player.getLocation(), EnderDragon.class);
        enderDragon.setPassenger((Entity)player);
        "".length();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            private static final /* synthetic */ String[] llllIllIl;
            private static final /* synthetic */ int[] lllllIllI;

            private static String lIlllllIllI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllllIllI[3]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lllllIllI[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }
            {
                this.duration = WinEffectDragon.this.plugin.getSettings().getInt(llllIllIl[lllllIllI[0]]) * lllllIllI[1];
            }

            private static boolean llIIIIIllIl(int n, int n2) {
                return n >= n2;
            }

            private static boolean llIIIIIllll(Object object) {
                return object == null;
            }

            static {
                1.llIIIIIllII();
                1.lIllllllIII();
            }

            private static void lIllllllIII() {
                llllIllIl = new String[lllllIllI[2]];
                1.llllIllIl[1.lllllIllI[0]] = 1.lIlllllIllI("SZ3ZMUiTs69Do62aXbcBPyL5K1GsyCqpmYqRK8y8Yok=", "eImvv");
            }

            private static void llIIIIIllII() {
                lllllIllI = new int[5];
                1.lllllIllI[0] = (0xA ^ 0x4D) & ~(0x42 ^ 5);
                1.lllllIllI[1] = 0x17 ^ 4;
                1.lllllIllI[2] = " ".length();
                1.lllllIllI[3] = 0xC1 ^ 0x89 ^ (0x36 ^ 0x76);
                1.lllllIllI[4] = "  ".length();
            }

            private static boolean llIIIIIlllI(int n) {
                return n != 0;
            }

            public void run() {
                if (!1.llIIIIIllIl(this.duration, lllllIllI[2]) || !1.llIIIIIlllI(WinEffectDragon.this.check(player, location.getWorld()) ? 1 : 0) || 1.llIIIIIlllI(enderDragon.isDead() ? 1 : 0)) {
                    enderDragon.remove();
                    this.cancel();
                    "".length();
                    if (((145 + 149 - 229 + 151 ^ 63 + 42 - 2 + 27) & (93 + 136 - 12 + 31 ^ 77 + 124 - 124 + 85 ^ -" ".length())) < 0) {
                        return;
                    }
                } else {
                    if (1.llIIIIIllll(enderDragon.getPassenger())) {
                        enderDragon.setPassenger((Entity)player);
                        "".length();
                    }
                    enderDragon.setVelocity(player.getLocation().getDirection().multiply(0.5));
                    WinEffectDragon.this.plugin.getNmsInterface().moveDragon((Entity)enderDragon, enderDragon.getLocation().getX(), enderDragon.getLocation().getY(), enderDragon.getLocation().getZ(), player.getLocation().getYaw() - 180.0f, player.getLocation().getPitch());
                }
                this.duration -= lllllIllI[2];
            }
        }.runTaskTimer((Plugin)this.plugin, 1L, 1L);
    }

    private static void lIIIIlllIl() {
        llIIlIII = new String[llIIlIIl[0]];
        WinEffectDragon.llIIlIII[WinEffectDragon.llIIlIIl[1]] = WinEffectDragon.lIIIIlllII("IRcKNBYL", "eekSy");
    }

    private static void lIIIIlllll() {
        llIIlIIl = new int[2];
        WinEffectDragon.llIIlIIl[0] = " ".length();
        WinEffectDragon.llIIlIIl[1] = (0x47 ^ 0x26 ^ (0x9D ^ 0xC2)) & (0x4A ^ 0xD ^ (0xCF ^ 0xB6) ^ -" ".length());
    }

    private static boolean lIIIlIIIII(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getName() {
        return llIIlIII[llIIlIIl[1]];
    }

    private static boolean lIIIlIIIIl(int n) {
        return n != 0;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectDragon.lIIIlIIIIl(player.isOnline() ? 1 : 0) && WinEffectDragon.lIIIlIIIlI(player.getWorld(), world)) {
            n = llIIlIIl[0];
            "".length();
            if ((0x9A ^ 0x9E) <= ((0x5A ^ 0x1D) & ~(0x62 ^ 0x25))) {
                return ((0x66 ^ 0x70) & ~(0x1B ^ 0xD)) != 0;
            }
        } else {
            n = llIIlIIl[1];
        }
        return n != 0;
    }

    private static String lIIIIlllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIlIIl[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIlIIl[1];
        while (WinEffectDragon.lIIIlIIIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() >= -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public WinEffectDragon(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    static {
        WinEffectDragon.lIIIIlllll();
        WinEffectDragon.lIIIIlllIl();
    }

    private static boolean lIIIlIIIlI(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectDragon.lIIIlIIIII(this.price, llIIlIIl[0])) {
            bl = llIIlIIl[0];
            "".length();
            if (-" ".length() >= 0) {
                return ((0x63 ^ 0x1F ^ (0x7B ^ 0x19)) & (97 + 80 - 153 + 146 ^ 142 + 101 - 181 + 118 ^ -" ".length())) != 0;
            }
        } else {
            bl = llIIlIIl[1];
        }
        return bl;
    }

    @Override
    public int getPrice() {
        return this.price;
    }
}

