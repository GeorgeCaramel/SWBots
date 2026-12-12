/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang.Validate
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.WorldCreator
 *  org.bukkit.block.Block
 *  org.bukkit.configuration.serialization.ConfigurationSerializable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.block.Block;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.bukkit.util.Vector;

public class Cuboid
implements Iterable<Block>,
ConfigurationSerializable {
    private /* synthetic */ int y1;
    private /* synthetic */ int x1;
    private final /* synthetic */ List<Block> blocks;
    private static final /* synthetic */ String[] lllIlIIl;
    private /* synthetic */ int y2;
    private /* synthetic */ int z2;
    private /* synthetic */ int x2;
    private /* synthetic */ int z1;
    private /* synthetic */ String worldName;
    private static final /* synthetic */ int[] llllIIII;

    private static int lIlIIlllIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static boolean lIlIIIIllI(int n) {
        return n == 0;
    }

    private static boolean lIlIIllIll(int n) {
        return n > 0;
    }

    private static boolean lIlIIllIIl(int n) {
        return n < 0;
    }

    private static boolean lIlIIllIlI(int n) {
        return n <= 0;
    }

    private Cuboid(Map<String, Object> map) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        String string;
        this.worldName = lllIlIIl[llllIIII[2]];
        this.x1 = llllIIII[0];
        this.y1 = llllIIII[0];
        this.z1 = llllIIII[0];
        this.x2 = llllIIII[0];
        this.y2 = llllIIII[0];
        this.z2 = llllIIII[0];
        this.blocks = new ArrayList<Block>();
        Validate.notNull(map);
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[3]]) ? 1 : 0)) {
            string = (String)map.get(lllIlIIl[llllIIII[4]]);
            "".length();
            if (null != null) {
                throw null;
            }
        } else {
            string = this.worldName = lllIlIIl[llllIIII[5]];
        }
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[6]]) ? 1 : 0)) {
            n6 = (Integer)map.get(lllIlIIl[llllIIII[7]]);
            "".length();
            if (-"   ".length() > 0) {
                throw null;
            }
        } else {
            n6 = this.x1 = llllIIII[0];
        }
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[8]]) ? 1 : 0)) {
            n5 = (Integer)map.get(lllIlIIl[llllIIII[9]]);
            "".length();
            if ("   ".length() < -" ".length()) {
                throw null;
            }
        } else {
            n5 = this.y1 = llllIIII[0];
        }
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[10]]) ? 1 : 0)) {
            n4 = (Integer)map.get(lllIlIIl[llllIIII[11]]);
            "".length();
            if (((0xEC ^ 0xAF) & ~(0x4E ^ 0xD)) != 0) {
                throw null;
            }
        } else {
            n4 = this.z1 = llllIIII[0];
        }
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[12]]) ? 1 : 0)) {
            n3 = (Integer)map.get(lllIlIIl[llllIIII[13]]);
            "".length();
            if ((131 + 73 - 143 + 98 ^ 58 + 153 - 68 + 12) <= 0) {
                throw null;
            }
        } else {
            n3 = this.x2 = llllIIII[0];
        }
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[14]]) ? 1 : 0)) {
            n2 = (Integer)map.get(lllIlIIl[llllIIII[15]]);
            "".length();
            if (" ".length() >= (9 ^ 0xD)) {
                throw null;
            }
        } else {
            n2 = this.y2 = llllIIII[0];
        }
        if (Cuboid.lIlIIIIlll(map.containsKey(lllIlIIl[llllIIII[16]]) ? 1 : 0)) {
            n = (Integer)map.get(lllIlIIl[llllIIII[17]]);
            "".length();
            if (((0xF7 ^ 0xAD) & ~(0xE8 ^ 0xB2)) != 0) {
                throw null;
            }
        } else {
            n = llllIIII[0];
        }
        this.z2 = n;
    }

    private static int lIlIIlIlIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static int lIlIIlIllI(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    private static String lIIllIllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllIIII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllIIII[0];
        while (Cuboid.lIlIlIIIIl(n3, n2)) {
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

    public Cuboid(Location location, Location location2) {
        this.worldName = lllIlIIl[llllIIII[0]];
        this.x1 = llllIIII[0];
        this.y1 = llllIIII[0];
        this.z1 = llllIIII[0];
        this.x2 = llllIIII[0];
        this.y2 = llllIIII[0];
        this.z2 = llllIIII[0];
        this.blocks = new ArrayList<Block>();
        Validate.notNull((Object)location);
        Validate.notNull((Object)location2);
        if (Cuboid.lIlIIIIllI(location.getWorld().getUID().equals(location2.getWorld().getUID()) ? 1 : 0)) {
            throw new IllegalArgumentException(lllIlIIl[llllIIII[1]]);
        }
        this.worldName = location.getWorld().getName();
        this.x1 = Math.min((int)location.getX(), (int)location2.getX());
        this.y1 = Math.min((int)location.getY(), (int)location2.getY());
        this.z1 = Math.min((int)location.getZ(), (int)location2.getZ());
        this.x2 = Math.max((int)location.getX(), (int)location2.getX());
        this.y2 = Math.max((int)location.getY(), (int)location2.getY());
        this.z2 = Math.max((int)location.getZ(), (int)location2.getZ());
    }

    private static String lIIllIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public int getVolume() {
        return (this.x2 - this.x1 + llllIIII[1]) * (this.y2 - this.y1 + llllIIII[1]) * (this.z2 - this.z1 + llllIIII[1]);
    }

    public static Cuboid deserialize(Map<String, Object> map) {
        return new Cuboid(map);
    }

    public List<Block> getBlocks() {
        this.blocks.clear();
        World world = this.getWorld();
        int n = this.x1;
        while (Cuboid.lIlIIIlIII(n, this.x2)) {
            int n2 = this.y1;
            while (Cuboid.lIlIIIlIII(n2, this.y2)) {
                int n3 = this.z1;
                while (Cuboid.lIlIIIlIII(n3, this.z2)) {
                    this.blocks.add(world.getBlockAt(n, n2, n3));
                    "".length();
                    ++n3;
                    "".length();
                    if ("  ".length() > " ".length()) continue;
                    return null;
                }
                ++n2;
                "".length();
                if (((0x2F ^ 0x78) & ~(0xF4 ^ 0xA3)) <= 0) continue;
                return null;
            }
            ++n;
            "".length();
            if (((135 + 20 - 98 + 115 ^ 147 + 105 - 243 + 146) & (0xA8 ^ 0xBE ^ (0xBD ^ 0x9C) ^ -" ".length())) >= ((109 + 189 - 264 + 203 ^ 112 + 61 - 107 + 132) & (60 + 18 - 43 + 101 ^ 79 + 6 - -39 + 39 ^ -" ".length()))) continue;
            return null;
        }
        return this.blocks;
    }

    private static boolean lIlIIlIIII(Object object) {
        return object == null;
    }

    public Map<String, Object> serialize() {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        hashMap.put(lllIlIIl[llllIIII[18]], this.worldName);
        "".length();
        hashMap.put(lllIlIIl[llllIIII[19]], this.x1);
        "".length();
        hashMap.put(lllIlIIl[llllIIII[20]], this.y1);
        "".length();
        hashMap.put(lllIlIIl[llllIIII[21]], this.z1);
        "".length();
        hashMap.put(lllIlIIl[llllIIII[22]], this.x2);
        "".length();
        hashMap.put(lllIlIIl[llllIIII[23]], this.y2);
        "".length();
        hashMap.put(lllIlIIl[llllIIII[24]], this.z2);
        "".length();
        return hashMap;
    }

    private static void lIlIIIIlIl() {
        llllIIII = new int[28];
        Cuboid.llllIIII[0] = (127 + 120 - 86 + 3 ^ 147 + 66 - 57 + 1) & (45 + 66 - 104 + 180 ^ 77 + 9 - 74 + 118 ^ -" ".length());
        Cuboid.llllIIII[1] = " ".length();
        Cuboid.llllIIII[2] = "  ".length();
        Cuboid.llllIIII[3] = "   ".length();
        Cuboid.llllIIII[4] = 10 + 99 - -28 + 23 ^ 54 + 151 - 155 + 114;
        Cuboid.llllIIII[5] = 0x75 ^ 0x70;
        Cuboid.llllIIII[6] = 0x82 ^ 0xC7 ^ (0x7F ^ 0x3C);
        Cuboid.llllIIII[7] = 0x78 ^ 0x7F;
        Cuboid.llllIIII[8] = 0x8A ^ 0xBC ^ (0x39 ^ 7);
        Cuboid.llllIIII[9] = 90 + 40 - 62 + 64 ^ 45 + 77 - 85 + 104;
        Cuboid.llllIIII[10] = " ".length() ^ (0x30 ^ 0x3B);
        Cuboid.llllIIII[11] = 0xA4 ^ 0xAF;
        Cuboid.llllIIII[12] = 0xD ^ 0x15 ^ (0x76 ^ 0x62);
        Cuboid.llllIIII[13] = 6 + 70 - -73 + 41 ^ 146 + 113 - 231 + 151;
        Cuboid.llllIIII[14] = 0x18 ^ 0xE ^ (0x70 ^ 0x68);
        Cuboid.llllIIII[15] = 0xB6 ^ 0xB9;
        Cuboid.llllIIII[16] = 0x6E ^ 0x7E;
        Cuboid.llllIIII[17] = 0x7A ^ 0x6B;
        Cuboid.llllIIII[18] = 0xF9 ^ 0x81 ^ (1 ^ 0x6B);
        Cuboid.llllIIII[19] = 0x5B ^ 0x48;
        Cuboid.llllIIII[20] = 29 + 59 - 41 + 132 ^ 39 + 146 - 158 + 140;
        Cuboid.llllIIII[21] = 0xD7 ^ 0xBB ^ (0x29 ^ 0x50);
        Cuboid.llllIIII[22] = 5 + 150 - 35 + 63 ^ 53 + 122 - 67 + 53;
        Cuboid.llllIIII[23] = 0xD ^ 0x16 ^ (5 ^ 9);
        Cuboid.llllIIII[24] = 0x33 ^ 0x2B;
        Cuboid.llllIIII[25] = 161 + 169 - 194 + 80 ^ 184 + 82 - 159 + 86;
        Cuboid.llllIIII[26] = -" ".length();
        Cuboid.llllIIII[27] = 0x57 ^ 0x4D;
    }

    public List<Vector> getEdge() {
        return this.getEdge(llllIIII[26], llllIIII[26], llllIIII[26], llllIIII[26]);
    }

    private static boolean lIlIIIlIII(int n, int n2) {
        return n <= n2;
    }

    static {
        Cuboid.lIlIIIIlIl();
        Cuboid.lIlIIIIIlI();
    }

    public Location getMaximumPoint() {
        return new Location(this.getWorld(), (double)Math.max(this.x1, this.x2), (double)Math.max(this.y1, this.y2), (double)Math.max(this.z1, this.z2));
    }

    private static boolean lIlIIIIlll(int n) {
        return n != 0;
    }

    private static int lIlIIllllI(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    public Location getMinimumPoint() {
        return new Location(this.getWorld(), (double)Math.min(this.x1, this.x2), (double)Math.min(this.y1, this.y2), (double)Math.min(this.z1, this.z2));
    }

    public static Cuboid createFromLocationRadius(Location location, double d) {
        return Cuboid.createFromLocationRadius(location, d, d, d);
    }

    public World getWorld() {
        World world = Bukkit.getServer().getWorld(this.worldName);
        if (Cuboid.lIlIIlIIII(world)) {
            world = Bukkit.getServer().createWorld(WorldCreator.name((String)this.worldName));
        }
        return world;
    }

    private static boolean lIlIIlIlll(int n) {
        return n >= 0;
    }

    public static Cuboid createFromLocationRadius(Location location, double d, double d2, double d3) {
        Cuboid cuboid;
        Validate.notNull((Object)location);
        if (!Cuboid.lIlIIlIlll(Cuboid.lIlIIlIlIl(d, 0.0)) || !Cuboid.lIlIIlIlll(Cuboid.lIlIIlIlIl(d2, 0.0)) || Cuboid.lIlIIllIIl(Cuboid.lIlIIlIlIl(d3, 0.0))) {
            throw new IllegalArgumentException(lllIlIIl[llllIIII[25]]);
        }
        if (!Cuboid.lIlIIllIlI(Cuboid.lIlIIlIllI(d, 0.0)) || !Cuboid.lIlIIllIlI(Cuboid.lIlIIlIllI(d2, 0.0)) || Cuboid.lIlIIllIll(Cuboid.lIlIIlIllI(d3, 0.0))) {
            cuboid = new Cuboid(location.clone().subtract(d, d2, d3), location.clone().add(d, d2, d3));
            "".length();
            if (null != null) {
                return null;
            }
        } else {
            cuboid = new Cuboid(location);
        }
        return cuboid;
    }

    public Cuboid(Location location) {
        this(location, location);
    }

    public List<Vector> getEdge(int n, int n2, int n3, int n4) {
        Location location = this.getMinimumPoint();
        Location location2 = this.getMaximumPoint();
        int n5 = location.getBlockX();
        int n6 = location2.getBlockX();
        int n7 = location.getBlockZ();
        int n8 = location2.getBlockZ();
        int n9 = (n6 - n5) * llllIIII[4] + (n8 - n7) * llllIIII[4];
        ArrayList<Vector> arrayList = new ArrayList<Vector>(n9 += 4);
        if (Cuboid.lIlIIllIlI(n9)) {
            return arrayList;
        }
        int n10 = location.getBlockY();
        int n11 = location.getBlockY();
        int n12 = n5;
        while (Cuboid.lIlIIIlIII(n12, n6)) {
            arrayList.add(new Vector(n12, n10, n7));
            "".length();
            arrayList.add(new Vector(n12, n10, n8));
            "".length();
            arrayList.add(new Vector(n12, n11, n7));
            "".length();
            arrayList.add(new Vector(n12, n11, n8));
            "".length();
            ++n12;
            "".length();
            if (((0x7A ^ 0x2B ^ (0x80 ^ 0x8F)) & (0xE2 ^ 0xB3 ^ (0x74 ^ 0x7B) ^ -" ".length())) <= "  ".length()) continue;
            return null;
        }
        n12 = n7;
        while (Cuboid.lIlIIIlIII(n12, n8)) {
            arrayList.add(new Vector(n5, n10, n12));
            "".length();
            arrayList.add(new Vector(n5, n11, n12));
            "".length();
            arrayList.add(new Vector(n6, n10, n12));
            "".length();
            arrayList.add(new Vector(n6, n11, n12));
            "".length();
            ++n12;
            "".length();
            if (" ".length() <= (31 + 101 - 34 + 46 ^ 9 + 34 - 14 + 119)) continue;
            return null;
        }
        return arrayList;
    }

    private static String lIIllIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllIIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llllIIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIlIIIIl(int n, int n2) {
        return n < n2;
    }

    public boolean isInRegion(Location location) {
        int n;
        if (Cuboid.lIlIIIlIII(location.getBlockX(), this.x1) && Cuboid.lIlIIlllll(location.getBlockX(), this.x2) && Cuboid.lIlIIllIlI(Cuboid.lIlIIlllIl(location.getY(), this.y1)) && Cuboid.lIlIIlIlll(Cuboid.lIlIIllllI(location.getY(), this.y2)) && Cuboid.lIlIIIlIII(location.getBlockZ(), this.z1) && Cuboid.lIlIIlllll(location.getBlockZ(), this.z2)) {
            n = llllIIII[1];
            "".length();
            if (null != null) {
                return ((0xB0 ^ 0x8B ^ (0x24 ^ 0x18)) & (96 + 105 - 71 + 33 ^ 88 + 157 - 236 + 155 ^ -" ".length())) != 0;
            }
        } else {
            n = llllIIII[0];
        }
        return n != 0;
    }

    private static void lIlIIIIIlI() {
        lllIlIIl = new String[llllIIII[27]];
        Cuboid.lllIlIIl[Cuboid.llllIIII[0]] = Cuboid.lIIllIIlII("IscYOLFd/xw=", "JijxR");
        Cuboid.lllIlIIl[Cuboid.llllIIII[1]] = Cuboid.lIIllIIlII("SFbzB96eH5iUeZuQrS/RggIFSEWri06PH2PG+HSjhZuU9WLBHM/yYUhW8wfenh+YIP28GVLF1ho=", "omCBT");
        Cuboid.lllIlIIl[Cuboid.llllIIII[2]] = Cuboid.lIIllIlIIl("ve50vYNr0Yk=", "PTAPR");
        Cuboid.lllIlIIl[Cuboid.llllIIII[3]] = Cuboid.lIIllIlIIl("q6d2A+/ud0c=", "JDRZN");
        Cuboid.lllIlIIl[Cuboid.llllIIII[4]] = Cuboid.lIIllIIlII("4hhlg/S2FHs=", "BIhEm");
        Cuboid.lllIlIIl[Cuboid.llllIIII[5]] = Cuboid.lIIllIlIIl("amZTPVz2nlQ=", "gzsQO");
        Cuboid.lllIlIIl[Cuboid.llllIIII[6]] = Cuboid.lIIllIIlII("F2E+7Z6lTgw=", "RHoKN");
        Cuboid.lllIlIIl[Cuboid.llllIIII[7]] = Cuboid.lIIllIllIl("Dn8=", "VNatZ");
        Cuboid.lllIlIIl[Cuboid.llllIIII[8]] = Cuboid.lIIllIllIl("Ems=", "KZvYO");
        Cuboid.lllIlIIl[Cuboid.llllIIII[9]] = Cuboid.lIIllIllIl("CV8=", "Pncsj");
        Cuboid.lllIlIIl[Cuboid.llllIIII[10]] = Cuboid.lIIllIlIIl("uimbFHo/OBU=", "tJJkU");
        Cuboid.lllIlIIl[Cuboid.llllIIII[11]] = Cuboid.lIIllIIlII("yc1YhUy/g7I=", "DlmDx");
        Cuboid.lllIlIIl[Cuboid.llllIIII[12]] = Cuboid.lIIllIIlII("4DaF4zvKBYw=", "aKkMO");
        Cuboid.lllIlIIl[Cuboid.llllIIII[13]] = Cuboid.lIIllIllIl("MVM=", "iaCCV");
        Cuboid.lllIlIIl[Cuboid.llllIIII[14]] = Cuboid.lIIllIIlII("cLgwjaOqSnI=", "AJmOR");
        Cuboid.lllIlIIl[Cuboid.llllIIII[15]] = Cuboid.lIIllIlIIl("WxzCfn+MxWk=", "fXcFO");
        Cuboid.lllIlIIl[Cuboid.llllIIII[16]] = Cuboid.lIIllIlIIl("f5EvyQJVIUU=", "BxXop");
        Cuboid.lllIlIIl[Cuboid.llllIIII[17]] = Cuboid.lIIllIIlII("lg+Ybvu7aek=", "ZzypK");
        Cuboid.lllIlIIl[Cuboid.llllIIII[18]] = Cuboid.lIIllIlIIl("9oFGM3YIizM=", "CDjgl");
        Cuboid.lllIlIIl[Cuboid.llllIIII[19]] = Cuboid.lIIllIIlII("zQV4Hef3F/E=", "bWbQs");
        Cuboid.lllIlIIl[Cuboid.llllIIII[20]] = Cuboid.lIIllIIlII("D05majosKSs=", "cGEfu");
        Cuboid.lllIlIIl[Cuboid.llllIIII[21]] = Cuboid.lIIllIllIl("H3M=", "EBwVf");
        Cuboid.lllIlIIl[Cuboid.llllIIII[22]] = Cuboid.lIIllIlIIl("WrzdovkB4lY=", "SbJFX");
        Cuboid.lllIlIIl[Cuboid.llllIIII[23]] = Cuboid.lIIllIlIIl("9AKR0JYyu/0=", "wTXyS");
        Cuboid.lllIlIIl[Cuboid.llllIIII[24]] = Cuboid.lIIllIllIl("LHM=", "vAgLP");
        Cuboid.lllIlIIl[Cuboid.llllIIII[25]] = Cuboid.lIIllIlIIl("ma3g1Gs0bDEz/nYe4uYSdqKBQgrdX6QKJq0sqvGRoTo=", "cpWon");
    }

    private static boolean lIlIIlllll(int n, int n2) {
        return n >= n2;
    }

    @Override
    public ListIterator<Block> iterator() {
        return this.getBlocks().listIterator();
    }
}

