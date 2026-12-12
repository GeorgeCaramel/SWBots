/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockState
 */
package com.axeelheaven.hskywars.arenas;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.exception.HArenaException;
import com.axeelheaven.hskywars.util.Cuboid;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;

public class ArenaLobby {
    private static final /* synthetic */ int[] lIIlIllII;
    private /* synthetic */ List<String> array;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIIllIll;

    private static boolean llIlIIIIll(Object object) {
        return object != null;
    }

    private static String llIIIllIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIllII[0];
        while (ArenaLobby.llIlIIIlll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() == "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private void save(Location location, Location location2, Location location3) {
        if (!ArenaLobby.llIlIIIIll(location) || !ArenaLobby.llIlIIIIll(location2) || ArenaLobby.llIlIIIlII(location3)) {
            throw new HArenaException(lIIIllIll[lIIlIllII[0]]);
        }
        Cuboid cuboid = new Cuboid(location.clone(), location2.clone());
        Iterator<Block> iterator = cuboid.getBlocks().iterator();
        while (ArenaLobby.llIlIIIlIl(iterator.hasNext() ? 1 : 0)) {
            Block block = iterator.next();
            if (ArenaLobby.llIlIIIlIl(block.getType().equals((Object)Material.AIR) ? 1 : 0)) {
                "".length();
                if ("  ".length() == "  ".length()) continue;
                return;
            }
            double d = block.getLocation().getBlockX() - location3.getBlockX();
            double d2 = block.getLocation().getBlockY() - location3.getBlockY();
            double d3 = block.getLocation().getBlockZ() - location3.getBlockZ();
            this.array.add(String.valueOf(new StringBuilder().append(d).append(lIIIllIll[lIIlIllII[1]]).append(d2).append(lIIIllIll[lIIlIllII[2]]).append(d3).append(lIIIllIll[lIIlIllII[3]]).append(block.getType().toString()).append(lIIIllIll[lIIlIllII[4]]).append(block.getData())));
            "".length();
            "".length();
            if ((0x76 ^ 0x2D ^ (0xCB ^ 0x94)) != 0) continue;
            return;
        }
        if (ArenaLobby.llIlIIIlIl(this.array.isEmpty() ? 1 : 0)) {
            throw new HArenaException(lIIIllIll[lIIlIllII[5]]);
        }
        this.plugin.getSettings().set(lIIIllIll[lIIlIllII[6]], String.valueOf(this.array.toString()).replace(lIIIllIll[lIIlIllII[7]], lIIIllIll[lIIlIllII[8]]).replace(lIIIllIll[lIIlIllII[9]], lIIIllIll[lIIlIllII[10]]));
        this.plugin.getSettings().save();
        "".length();
    }

    public ArenaLobby(HSkyWars hSkyWars, Location location, Location location2, Location location3) {
        this.plugin = hSkyWars;
        this.array = new ArrayList<String>();
        try {
            this.save(location.clone(), location2.clone(), location3.clone());
            "".length();
        }
        catch (HArenaException hArenaException) {
            hArenaException.printStackTrace();
        }
        if (((168 + 152 - 254 + 111 ^ 37 + 6 - 27 + 124) & (0x26 ^ 0x4F ^ (0xEC ^ 0xB8) ^ -" ".length())) == "  ".length()) {
            throw null;
        }
    }

    private static void llIlIIIIlI() {
        lIIlIllII = new int[24];
        ArenaLobby.lIIlIllII[0] = (0x46 ^ 0x12) & ~(0x1E ^ 0x4A);
        ArenaLobby.lIIlIllII[1] = " ".length();
        ArenaLobby.lIIlIllII[2] = "  ".length();
        ArenaLobby.lIIlIllII[3] = "   ".length();
        ArenaLobby.lIIlIllII[4] = 0xB7 ^ 0xB3;
        ArenaLobby.lIIlIllII[5] = 145 + 122 - 149 + 46 ^ 82 + 24 - 6 + 61;
        ArenaLobby.lIIlIllII[6] = 0xF8 ^ 0x93 ^ (2 ^ 0x6F);
        ArenaLobby.lIIlIllII[7] = 0x79 ^ 0x7E;
        ArenaLobby.lIIlIllII[8] = 83 + 4 - -13 + 38 ^ 94 + 67 - 37 + 6;
        ArenaLobby.lIIlIllII[9] = 0x8F ^ 0x86;
        ArenaLobby.lIIlIllII[10] = 7 ^ 0xD;
        ArenaLobby.lIIlIllII[11] = 0x9B ^ 0x90;
        ArenaLobby.lIIlIllII[12] = 6 ^ 0x47 ^ (0xD8 ^ 0x95);
        ArenaLobby.lIIlIllII[13] = 0xB9 ^ 0xB4;
        ArenaLobby.lIIlIllII[14] = 0xAE ^ 0xA0;
        ArenaLobby.lIIlIllII[15] = 7 ^ 8;
        ArenaLobby.lIIlIllII[16] = 3 ^ 0x2B ^ (0x5B ^ 0x63);
        ArenaLobby.lIIlIllII[17] = 0xBD ^ 0xAC;
        ArenaLobby.lIIlIllII[18] = "   ".length() ^ (6 ^ 0x17);
        ArenaLobby.lIIlIllII[19] = 0x85 ^ 0x96;
        ArenaLobby.lIIlIllII[20] = 0x86 ^ 0x92;
        ArenaLobby.lIIlIllII[21] = 58 + 81 - 19 + 15 ^ 13 + 91 - 79 + 121;
        ArenaLobby.lIIlIllII[22] = 0x64 ^ 0x3A ^ (0x2B ^ 0x63);
        ArenaLobby.lIIlIllII[23] = 58 + 14 - 53 + 150 ^ 154 + 174 - 194 + 56;
    }

    private void paste(Location location, boolean bl) {
        if (!ArenaLobby.llIlIIIIll(this.array) || ArenaLobby.llIlIIIlIl(this.array.isEmpty() ? 1 : 0)) {
            throw new HArenaException(lIIIllIll[lIIlIllII[15]]);
        }
        if (ArenaLobby.llIlIIIlII(location)) {
            throw new HArenaException(lIIIllIll[lIIlIllII[16]]);
        }
        Iterator<String> iterator = this.array.iterator();
        while (ArenaLobby.llIlIIIlIl(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            if (ArenaLobby.llIlIIIlIl(string instanceof String)) {
                String[] stringArray = string.split(lIIIllIll[lIIlIllII[17]]);
                if (ArenaLobby.llIlIIIlll(stringArray.length, lIIlIllII[5])) {
                    "".length();
                    if (((0x8D ^ 0x91) & ~(0x6E ^ 0x72)) < "  ".length()) continue;
                    return;
                }
                double d = Double.parseDouble(stringArray[lIIlIllII[0]]);
                double d2 = Double.parseDouble(stringArray[lIIlIllII[1]]);
                double d3 = Double.parseDouble(stringArray[lIIlIllII[2]]);
                Material material = Material.matchMaterial((String)stringArray[lIIlIllII[3]]);
                byte by = Byte.parseByte(stringArray[lIIlIllII[4]].replace(lIIIllIll[lIIlIllII[18]], lIIIllIll[lIIlIllII[19]]));
                Block block = location.clone().add(d, d2, d3).getBlock();
                block.setType(material);
                BlockState blockState = block.getState();
                blockState.getData().setData(by);
                blockState.update(lIIlIllII[1]);
                "".length();
            }
            "".length();
            if (((0x7A ^ 0x38) & ~(0xFD ^ 0xBF)) != "   ".length()) continue;
            return;
        }
    }

    private static boolean llIlIIIlll(int n, int n2) {
        return n < n2;
    }

    private void clear(Location location, boolean bl) {
        if (!ArenaLobby.llIlIIIIll(this.array) || ArenaLobby.llIlIIIlIl(this.array.isEmpty() ? 1 : 0)) {
            throw new HArenaException(lIIIllIll[lIIlIllII[20]]);
        }
        if (ArenaLobby.llIlIIIlII(location)) {
            throw new HArenaException(lIIIllIll[lIIlIllII[21]]);
        }
        Iterator<String> iterator = this.array.iterator();
        while (ArenaLobby.llIlIIIlIl(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            if (ArenaLobby.llIlIIIlIl(string instanceof String)) {
                String[] stringArray = string.split(lIIIllIll[lIIlIllII[22]]);
                double d = Double.parseDouble(stringArray[lIIlIllII[0]]);
                double d2 = Double.parseDouble(stringArray[lIIlIllII[1]]);
                double d3 = Double.parseDouble(stringArray[lIIlIllII[2]]);
                Block block = location.clone().add(d, d2, d3).getBlock();
                block.setType(Material.AIR);
                BlockState blockState = block.getState();
                blockState.update(lIIlIllII[1]);
                "".length();
            }
            "".length();
            if (((0x49 ^ 8 ^ (9 ^ 0x2A)) & (32 + 31 - -28 + 36 ^ (0x44 ^ 0x59) ^ -" ".length())) == 0) continue;
            return;
        }
    }

    private static boolean llIlIIIlII(Object object) {
        return object == null;
    }

    private static boolean llIlIIIlIl(int n) {
        return n != 0;
    }

    private void load() {
        if (ArenaLobby.llIlIIIlII(this.plugin.getSettings().getString(lIIIllIll[lIIlIllII[11]]))) {
            throw new HArenaException(lIIIllIll[lIIlIllII[12]]);
        }
        this.array = Arrays.asList(this.plugin.getSettings().getString(lIIIllIll[lIIlIllII[13]]).split(lIIIllIll[lIIlIllII[14]]));
    }

    private static void llIIllIIlI() {
        lIIIllIll = new String[lIIlIllII[23]];
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[0]] = ArenaLobby.llIIIlIIll("Mn+z+hBjsXtfrOizuHy9TxRl7JxiUvQ5/CJPpR+3NRr+XWGLi/cM2mobyKfF1mnLrPh3v04/LZ21a8s4hFzub2XTCJj5vJCh", "xcefb");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[1]] = ArenaLobby.llIIIllIII("1n3ydvG4IPQ=", "vgQBa");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[2]] = ArenaLobby.llIIIllIll("VA==", "oSFsn");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[3]] = ArenaLobby.llIIIllIII("bOXEDjV7tkA=", "YstQe");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[4]] = ArenaLobby.llIIIlIIll("910oFXfHA64=", "ROQnk");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[5]] = ArenaLobby.llIIIlIIll("hN1QzrdWeCfwX9HvXQX/96vk7x/Fnx8m/05TSeU7RT3B1Ph1YjuRxhWRTkqmAhTL", "rLtbi");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[6]] = ArenaLobby.llIIIllIII("pKc0b/KbwB/pE8swyy+QSrvJNPXk7GLd", "GAOPu");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[7]] = ArenaLobby.llIIIlIIll("2Cn/6oKpv20=", "jkUzo");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[8]] = ArenaLobby.llIIIllIll("", "jjvFr");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[9]] = ArenaLobby.llIIIllIll("Eg==", "OXhea");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[10]] = ArenaLobby.llIIIlIIll("UYaaZyM8GZs=", "UhHlZ");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[11]] = ArenaLobby.llIIIllIll("Ag8qBxAcACQsCBoMIQpKEQ83Eg==", "unCsd");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[12]] = ArenaLobby.llIIIllIll("PxEuFjVLEDhEPgRZLwUkClktCyJLDSMBcBwYIhAkAhcsRDwEGykdfg==", "kyKdP");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[13]] = ArenaLobby.llIIIlIIll("8QOrqnHpSQYZO+C/ZEOHIi5kU/tUt99X", "VArDR");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[14]] = ArenaLobby.llIIIllIII("CvZKqJd7jpw=", "FJejZ");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[15]] = ArenaLobby.llIIIllIII("G9a+3rs5gCCVh6UJdHeP1p+uB2m6bTHulzVYuJC0q5Z0GIQJXqAVII7n2TFw33jA", "UVxzl");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[16]] = ArenaLobby.llIIIllIll("MCo1OgxEKyNoBwtiPCcKBTY5JwdENj9oGRE2cDwBAWInKQAQNjkmDkQuPyoLHWw=", "dBPHi");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[17]] = ArenaLobby.llIIIlIIll("K87q2QGD5x0=", "HjbRm");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[18]] = ArenaLobby.llIIIlIIll("ALBAn31tlX0=", "IqrQP");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[19]] = ArenaLobby.llIIIllIII("G0x9VpPVe3Y=", "CtGkz");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[20]] = ArenaLobby.llIIIllIll("ICA9UDIVISwELBoveBwqFiohUCEbLStQKxs8eBgkAi14ESsNaDocKhcjK14=", "tHXpE");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[21]] = ArenaLobby.llIIIlIIll("hpPXEd0Mu2jAHjX0EV6tqw0Xn4YhVk6B4FmghG9Q83A39fRnwwD0xse3LjC3M8BI", "GTzuP");
        ArenaLobby.lIIIllIll[ArenaLobby.lIIlIllII[22]] = ArenaLobby.llIIIlIIll("kSb43pgMgwI=", "MebpP");
    }

    public void clear(Location location) {
        try {
            this.clear(location.clone(), lIIlIllII[0]);
            "".length();
        }
        catch (HArenaException hArenaException) {
            hArenaException.printStackTrace();
        }
        if ("  ".length() < 0) {
            return;
        }
    }

    private static String llIIIllIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void paste(Location location) {
        try {
            this.paste(location.clone(), lIIlIllII[0]);
            "".length();
        }
        catch (HArenaException hArenaException) {
            hArenaException.printStackTrace();
        }
        if (((0x27 ^ 0x14) & ~(0xA ^ 0x39)) != ((0xB2 ^ 0xAF) & ~(0x1A ^ 7))) {
            return;
        }
    }

    public ArenaLobby(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        try {
            this.load();
            "".length();
        }
        catch (HArenaException hArenaException) {
            hArenaException.printStackTrace();
        }
        if (null != null) {
            throw null;
        }
    }

    private static String llIIIlIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ArenaLobby.llIlIIIIlI();
        ArenaLobby.llIIllIIlI();
    }
}

