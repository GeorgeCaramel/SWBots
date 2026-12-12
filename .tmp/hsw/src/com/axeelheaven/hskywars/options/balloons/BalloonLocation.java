/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 */
package com.axeelheaven.hskywars.options.balloons;

import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;

public class BalloonLocation {
    private final /* synthetic */ Location location;
    private final /* synthetic */ List<Location> locations;
    private final /* synthetic */ Random random;
    private static final /* synthetic */ int[] llIIlII;

    private List<Location> getAvailableLocations() {
        ArrayList<Location> arrayList = new ArrayList<Location>();
        Location location = this.location.clone();
        int n = location.getBlockX() - llIIlII[2];
        while (BalloonLocation.lIIIlIlll(n, location.getBlockX() + llIIlII[2])) {
            int n2 = location.getBlockZ() - llIIlII[2];
            while (BalloonLocation.lIIIlIlll(n2, location.getBlockZ() + llIIlII[2])) {
                int n3 = this.getHighestY(n, n2);
                Block block = location.getWorld().getBlockAt(n, n3 + llIIlII[3], n2);
                Block block2 = location.getWorld().getBlockAt(n, n3, n2);
                if (BalloonLocation.lIIIlIllI(block.getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0) && BalloonLocation.lIIIlIlIl(block2.getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0) && BalloonLocation.lIIIlIlIl(block2.getType().equals((Object)XMaterial.CHEST.parseMaterial()) ? 1 : 0) && BalloonLocation.lIIIlIllI(block2.getType().isSolid() ? 1 : 0) && BalloonLocation.lIIIlIlll(n3, location.getBlockY()) && BalloonLocation.lIIIlIlIl(block2.getType().equals((Object)XMaterial.LADDER.parseMaterial()) ? 1 : 0)) {
                    arrayList.add(block.getLocation().clone());
                    "".length();
                }
                ++n2;
                "".length();
                if (-" ".length() == -" ".length()) continue;
                return null;
            }
            ++n;
            "".length();
            if (null == null) continue;
            return null;
        }
        return arrayList;
    }

    private int getHighestY(int n, int n2) {
        World world = this.location.getWorld();
        int n3 = world.getMaxHeight();
        while (BalloonLocation.lIIIlIllI(world.getBlockAt(n, n3, n2).getType().isTransparent() ? 1 : 0)) {
            if (!BalloonLocation.lIIIlIlll(--n3, llIIlII[3])) continue;
            n3 = world.getHighestBlockYAt(n, n2);
            "".length();
            if (((0x8A ^ 0x92 ^ (0xD3 ^ 0x9D)) & (0xE6 ^ 0xAB ^ (0x9E ^ 0x85) ^ -" ".length())) != (0x3A ^ 0x36 ^ (0x4C ^ 0x44))) break;
            return (1 + 75 - 39 + 102 ^ 93 + 57 - 47 + 87) & (0x98 ^ 0xA7 ^ (0x98 ^ 0x92) ^ -" ".length());
        }
        return n3;
    }

    private static boolean lIIIlIlII(int n, int n2) {
        return n <= n2;
    }

    public Location getLocation() {
        return this.locations.get(this.random.nextInt(this.locations.size()));
    }

    private static void lIIIlIIll() {
        llIIlII = new int[4];
        BalloonLocation.llIIlII[0] = (0x44 ^ 0x79) & ~(0x82 ^ 0xBF);
        BalloonLocation.llIIlII[1] = 0x71 ^ 0x1F ^ (0x2C ^ 0x47);
        BalloonLocation.llIIlII[2] = "  ".length();
        BalloonLocation.llIIlII[3] = " ".length();
    }

    public BalloonLocation(Location location) {
        this.locations = new ArrayList<Location>();
        this.random = new Random();
        this.location = location;
        int n = llIIlII[0];
        while (BalloonLocation.lIIIlIlII(n, llIIlII[1])) {
            if (BalloonLocation.lIIIlIlIl(this.locations.isEmpty() ? 1 : 0)) {
                "".length();
                if (((0x5A ^ 0x30 ^ (0xC2 ^ 0x90)) & (0x45 ^ 0x23 ^ (0x21 ^ 0x7F) ^ -" ".length())) <= " ".length()) break;
                throw null;
            }
            this.locations.addAll(this.getAvailableLocations());
            "".length();
            ++n;
            "".length();
            if (((0xCD ^ 0xBA ^ (0x77 ^ 0x1C)) & (0x15 ^ 0x36 ^ (0x2A ^ 0x15) ^ -" ".length())) < "  ".length()) continue;
            throw null;
        }
        if (BalloonLocation.lIIIlIllI(this.locations.isEmpty() ? 1 : 0)) {
            this.locations.add(this.location.clone());
            "".length();
        }
    }

    private static boolean lIIIlIllI(int n) {
        return n != 0;
    }

    private static boolean lIIIlIlIl(int n) {
        return n == 0;
    }

    private static boolean lIIIlIlll(int n, int n2) {
        return n < n2;
    }

    static {
        BalloonLocation.lIIIlIIll();
    }
}

