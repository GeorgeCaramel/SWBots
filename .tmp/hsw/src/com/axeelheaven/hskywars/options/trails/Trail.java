/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Projectile
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.trails;

import com.axeelheaven.hskywars.HSkyWars;
import org.bukkit.entity.Projectile;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class Trail {
    private static final /* synthetic */ int[] llIIlllI;
    public final /* synthetic */ int price;
    private final /* synthetic */ String name;
    private final /* synthetic */ HSkyWars plugin;
    public final /* synthetic */ String particle;
    private final /* synthetic */ boolean permission;

    private static boolean lIIIlIlllI(int n, int n2) {
        return n < n2;
    }

    public void execute(final Projectile projectile) {
        new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIIIllll;

            static {
                1.llIIlIIIlII();
            }

            public void run() {
                if (!1.llIIlIIIlIl(projectile.isOnGround() ? 1 : 0) || 1.llIIlIIIllI(projectile.isDead() ? 1 : 0)) {
                    this.cancel();
                }
                Trail.this.plugin.getNmsInterface().displayParticle(projectile.getLocation(), Trail.this.particle, 0.0f, 0.0f, 0.0f, 0.0f, lIIIIIllll[0], 100.0);
            }

            private static boolean llIIlIIIlIl(int n) {
                return n == 0;
            }

            private static boolean llIIlIIIllI(int n) {
                return n != 0;
            }

            private static void llIIlIIIlII() {
                lIIIIIllll = new int[1];
                1.lIIIIIllll[0] = " ".length();
            }
        }.runTaskTimerAsynchronously((Plugin)this.plugin, 1L, 1L);
        "".length();
    }

    public boolean isFree() {
        boolean bl;
        if (Trail.lIIIlIlllI(this.price, llIIlllI[0])) {
            bl = llIIlllI[0];
            "".length();
            if (((0xBB ^ 0xC2 ^ (0x4A ^ 0x3F)) & (106 + 4 - -3 + 48 ^ 119 + 32 - 149 + 171 ^ -" ".length())) != ((0x5E ^ 0x24 ^ (0x25 ^ 8)) & (97 + 1 - 18 + 66 ^ 76 + 119 - 67 + 69 ^ -" ".length()))) {
                return ((9 ^ 0x48 ^ (0xAB ^ 0xA7)) & (0xCA ^ 0x96 ^ (0x31 ^ 0x20) ^ -" ".length())) != 0;
            }
        } else {
            bl = llIIlllI[1];
        }
        return bl;
    }

    public Trail(HSkyWars hSkyWars, String string, boolean bl, int n, String string2) {
        this.plugin = hSkyWars;
        this.particle = string;
        this.permission = bl;
        this.price = n;
        this.name = string2;
    }

    private static void lIIIlIllII() {
        llIIlllI = new int[2];
        Trail.llIIlllI[0] = " ".length();
        Trail.llIIlllI[1] = (0xB4 ^ 0x99) & ~(0x3A ^ 0x17);
    }

    public boolean isPermission() {
        return this.permission;
    }

    static {
        Trail.lIIIlIllII();
    }

    public String getName() {
        return this.name;
    }

    public String getParticle() {
        return this.particle;
    }

    public int getPrice() {
        return this.price;
    }
}

