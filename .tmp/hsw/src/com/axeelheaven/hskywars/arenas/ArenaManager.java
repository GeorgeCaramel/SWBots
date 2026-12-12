/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Difficulty
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.World$Environment
 *  org.bukkit.WorldCreator
 *  org.bukkit.WorldType
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Entity
 *  org.bukkit.generator.ChunkGenerator
 */
package com.axeelheaven.hskywars.arenas;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaLobby;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.queue.Queue;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.logging.Level;
import java.util.zip.ZipEntry;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Difficulty;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.generator.ChunkGenerator;

public class ArenaManager {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIllIlII;
    private final /* synthetic */ List<String> ignoredFiles;
    private /* synthetic */ ArenaLobby arenaLobby;
    private static final /* synthetic */ int[] lllIlIlI;
    private final /* synthetic */ HashMap<String, Arena> arenas;

    private static boolean lIIlllIlII(int n) {
        return n != 0;
    }

    public int getInArena(ArenaType arenaType) {
        int n = lllIlIlI[1];
        if (ArenaManager.lIIllllIIl((Object)arenaType)) {
            ArrayList<Arena> arrayList = new ArrayList<Arena>(this.arenas.values());
            arrayList.removeIf(arena -> {
                boolean bl;
                if (ArenaManager.lIIlllIIll(arena.isArenaType(arenaType) ? 1 : 0)) {
                    bl = lllIlIlI[2];
                    "".length();
                    if (-" ".length() > (0x92 ^ 0x96)) {
                        return ((0x5B ^ 0x7B) & ~(0x8F ^ 0xAF)) != 0;
                    }
                } else {
                    bl = lllIlIlI[1];
                }
                return bl;
            });
            "".length();
            n = arrayList.stream().mapToInt(arena -> arena.getPlayers().size()).sum();
        }
        return n;
    }

    private static void lIIIIIIlIl() {
        lIllIlII = new String[lllIlIlI[28]];
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[1]] = ArenaManager.llllIllIl("DAE0QiEYHA==", "yhPlE");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[2]] = ArenaManager.llllIlllI("gfO/rJAqNIVOJheTAw2kjg==", "ZxQGx");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[3]] = ArenaManager.llllIllIl("OCwBLwUJIEMnBRo=", "nEmCd");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[4]] = ArenaManager.llllIllIl("MCcPGikhKxBYLCc6", "FNcvH");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[0]] = ArenaManager.lllllIIII("ZK+o0/XaU6Y=", "bookv");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[5]] = ArenaManager.llllIllIl("DwMeBgs=", "hbscx");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[6]] = ArenaManager.lllllIIII("qHwIrGZDKlU=", "ytgkN");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[7]] = ArenaManager.lllllIIII("jihLc99Guns=", "Ofvvn");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[8]] = ArenaManager.llllIllIl("WRQJAA==", "wmdlh");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[9]] = ArenaManager.lllllIIII("CfCTBclB6Ho=", "EBpNN");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[10]] = ArenaManager.llllIlllI("Hpf74ZXuHRg=", "wyocA");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[11]] = ArenaManager.llllIllIl("LwgmPQ==", "BiVNN");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[12]] = ArenaManager.lllllIIII("sDthIYDyA4mitKKx82dY5A==", "IZutm");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[13]] = ArenaManager.llllIlllI("2H6CUF+qArg=", "xbCTd");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[14]] = ArenaManager.llllIllIl("BwUSEB8PAzEZEiATNR0D", "cjVqf");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[15]] = ArenaManager.llllIllIl("ByIqGCw=", "aCFkI");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[16]] = ArenaManager.llllIlllI("U2djlH8lmu3SR4hT88vuEw==", "LJFvO");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[17]] = ArenaManager.llllIlllI("ZFrwiU6ALIo=", "GUWMs");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[18]] = ArenaManager.llllIllIl("AiAXAAwPKzgBAgIkNRgZEToO", "aOzmm");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[19]] = ArenaManager.llllIllIl("Ew8tJQY=", "unAVc");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[20]] = ArenaManager.llllIllIl("NQMtDhE0OAIECA==", "Qlkgc");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[21]] = ArenaManager.lllllIIII("8VA5qAFKXt8=", "ojsjx");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[22]] = ArenaManager.llllIllIl("NSYmDjkqEyEJPRQ3LQ8y", "GGHjV");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[23]] = ArenaManager.llllIllIl("AAImCwo=", "fcJxo");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[26]] = ArenaManager.lllllIIII("3PAiQRGRrkqERlOefUwT9KPHm56h3m7PzwnSgGqySbc=", "ENiQU");
        ArenaManager.lIllIlII[ArenaManager.lllIlIlI[27]] = ArenaManager.llllIllIl("Zg==", "DwTor");
    }

    public void load() {
        File file = new File(this.plugin.getDataFolder(), lIllIlII[lllIlIlI[6]]);
        if (ArenaManager.lIIlllIlII(file.exists() ? 1 : 0) && ArenaManager.lIIlllIlIl(file.listFiles().length)) {
            File[] fileArray = file.listFiles();
            int n = fileArray.length;
            int n2 = lllIlIlI[1];
            while (ArenaManager.lIIlllIllI(n2, n)) {
                File file2 = fileArray[n2];
                if (ArenaManager.lIIlllIIll(file2.getName().endsWith(lIllIlII[lllIlIlI[7]]) ? 1 : 0)) {
                    "".length();
                    if (-" ".length() > ((0x3F ^ 0x43 ^ (0x51 ^ 0x12)) & (55 + 114 - 148 + 108 ^ 133 + 58 - 34 + 33 ^ -" ".length()))) {
                        return;
                    }
                } else {
                    String string = file2.getName().replace(lIllIlII[lllIlIlI[8]], lIllIlII[lllIlIlI[9]]);
                    File file3 = new File(this.plugin.getDataFolder(), String.valueOf(new StringBuilder().append(lIllIlII[lllIlIlI[10]]).append(File.separator).append(string)));
                    if (ArenaManager.lIIlllIIll(file3.exists() ? 1 : 0)) {
                        "".length();
                        if (null != null) {
                            return;
                        }
                    } else {
                        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file2);
                        this.copyWorld(string);
                        this.arenas.put(string, new Arena(this.plugin, string, (FileConfiguration)yamlConfiguration).load());
                        "".length();
                    }
                }
                ++n2;
                "".length();
                if (((0x3E ^ 7 ^ (0x93 ^ 0xB3)) & (0xD0 ^ 0x8D ^ (0xE2 ^ 0xA6) ^ -" ".length())) <= 0) continue;
                return;
            }
        }
        new Queue(this.plugin);
        "".length();
    }

    public void copyWorld(String string) {
        this.unload(string);
        this.delete(new File(string));
        "".length();
        this.copy(new File(this.plugin.getDataFolder(), String.valueOf(new StringBuilder().append(lIllIlII[lllIlIlI[11]]).append(File.separator).append(string))), new File(string));
        WorldCreator worldCreator = new WorldCreator(string);
        worldCreator.generator(this.getChunkGenerator());
        "".length();
        worldCreator.generateStructures(lllIlIlI[1]);
        "".length();
        worldCreator.environment(World.Environment.NORMAL);
        "".length();
        worldCreator.type(WorldType.FLAT);
        "".length();
        World world = worldCreator.createWorld();
        world.setPVP(lllIlIlI[2]);
        world.setStorm(lllIlIlI[1]);
        world.setAutoSave(lllIlIlI[1]);
        world.setThundering(lllIlIlI[1]);
        world.setGameRuleValue(lIllIlII[lllIlIlI[12]], lIllIlII[lllIlIlI[13]]);
        "".length();
        world.setGameRuleValue(lIllIlII[lllIlIlI[14]], lIllIlII[lllIlIlI[15]]);
        "".length();
        world.setGameRuleValue(lIllIlII[lllIlIlI[16]], lIllIlII[lllIlIlI[17]]);
        "".length();
        world.setGameRuleValue(lIllIlII[lllIlIlI[18]], lIllIlII[lllIlIlI[19]]);
        "".length();
        world.setGameRuleValue(lIllIlII[lllIlIlI[20]], lIllIlII[lllIlIlI[21]]);
        "".length();
        world.setGameRuleValue(lIllIlII[lllIlIlI[22]], lIllIlII[lllIlIlI[23]]);
        "".length();
        world.setDifficulty(Difficulty.EASY);
        world.setTime(6000L);
        world.setSpawnLocation(lllIlIlI[1], lllIlIlI[24], lllIlIlI[1]);
        "".length();
        world.setTicksPerAnimalSpawns(lllIlIlI[2]);
        world.setTicksPerMonsterSpawns(lllIlIlI[2]);
        world.getWorldBorder().reset();
        world.getEntities().forEach(Entity::remove);
    }

    public void unload() {
        Iterator<String> iterator = this.arenas.keySet().iterator();
        while (ArenaManager.lIIlllIlII(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            this.unload(string);
            this.delete(new File(string));
            "".length();
            "".length();
            if (((0xEE ^ 0xB2) & ~(0xA ^ 0x56)) == ((0x4B ^ 0x69) & ~(0x8B ^ 0xA9))) continue;
            return;
        }
    }

    private static boolean lIIlllIllI(int n, int n2) {
        return n < n2;
    }

    public HashMap<String, Arena> getArenas() {
        return this.arenas;
    }

    static {
        ArenaManager.lIIlllIIlI();
        ArenaManager.lIIIIIIlIl();
    }

    public ChunkGenerator getChunkGenerator() {
        return new ChunkGenerator(){
            private static final /* synthetic */ int[] lIIIIlllI;

            static {
                1.lIlllIllII();
            }

            public byte[] generate(World world, Random random, int n, int n2) {
                return new byte[lIIIIlllI[1]];
            }

            private static void lIlllIllII() {
                lIIIIlllI = new int[2];
                1.lIIIIlllI[0] = " ".length();
                1.lIIIIlllI[1] = -(0xFFFF96FB & 0x7DFF) & (0xFFFFD7FB & 0xBCFE);
            }

            public Location getFixedSpawnLocation(World world, Random random) {
                return new Location(world, 0.0, 64.0, 0.0);
            }

            public boolean canSpawn(World world, int n, int n2) {
                return lIIIIlllI[0];
            }
        };
    }

    public void unload(String string) {
        Iterator iterator = this.plugin.getServer().getWorlds().iterator();
        while (ArenaManager.lIIlllIlII(iterator.hasNext() ? 1 : 0)) {
            World world = (World)iterator.next();
            if (ArenaManager.lIIlllIlII(world.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                if (ArenaManager.lIIllllIIl(this.plugin.getGameManager().getSpawn())) {
                    world.getPlayers().forEach(player -> {
                        player.teleport(this.plugin.getGameManager().getSpawn());
                        "".length();
                    });
                }
                this.plugin.getServer().unloadWorld(world, lllIlIlI[1]);
                "".length();
                "".length();
                if ("   ".length() > " ".length()) break;
                return;
            }
            "".length();
            if (null == null) continue;
            return;
        }
    }

    public ArenaManager(HSkyWars hSkyWars) {
        File file;
        this.plugin = hSkyWars;
        String[] stringArray = new String[lllIlIlI[0]];
        stringArray[ArenaManager.lllIlIlI[1]] = lIllIlII[lllIlIlI[1]];
        stringArray[ArenaManager.lllIlIlI[2]] = lIllIlII[lllIlIlI[2]];
        stringArray[ArenaManager.lllIlIlI[3]] = lIllIlII[lllIlIlI[3]];
        stringArray[ArenaManager.lllIlIlI[4]] = lIllIlII[lllIlIlI[4]];
        this.ignoredFiles = Arrays.asList(stringArray);
        this.arenas = new HashMap();
        this.arenaLobby = new ArenaLobby(hSkyWars);
        File file2 = new File(hSkyWars.getDataFolder(), lIllIlII[lllIlIlI[0]]);
        if (ArenaManager.lIIlllIIll(file2.exists() ? 1 : 0)) {
            file2.mkdir();
            "".length();
        }
        if (ArenaManager.lIIlllIIll((file = new File(hSkyWars.getDataFolder(), lIllIlII[lllIlIlI[5]])).exists() ? 1 : 0)) {
            file.mkdir();
            "".length();
        }
        ArenaManager.Q6lSfdYKBi8hSlu();
    }

    public void setArenaLobby(ArenaLobby arenaLobby) {
        this.arenaLobby = arenaLobby;
    }

    private static boolean lIIlllIIll(int n) {
        return n == 0;
    }

    public ArenaLobby getArenaLobby() {
        return this.arenaLobby;
    }

    private static String lllllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIlIlI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void copy(File file, File file2) {
        try {
            if (ArenaManager.lIIlllIIll(this.ignoredFiles.contains(file.getName()) ? 1 : 0)) {
                if (ArenaManager.lIIlllIlII(file.isDirectory() ? 1 : 0)) {
                    if (ArenaManager.lIIlllIIll(file2.exists() ? 1 : 0)) {
                        file2.mkdir();
                        "".length();
                    }
                    String[] stringArray = file.list();
                    int n = stringArray.length;
                    int n2 = lllIlIlI[1];
                    while (ArenaManager.lIIlllIllI(n2, n)) {
                        String string = stringArray[n2];
                        this.copy(new File(file, string), new File(file2, string));
                        ++n2;
                        "".length();
                        if (((0xC ^ 0x53) & ~(0x6A ^ 0x35)) < " ".length()) continue;
                        return;
                    }
                    "".length();
                    if (-(2 ^ 0x6E ^ (0x3E ^ 0x56)) > 0) {
                        return;
                    }
                } else {
                    int n;
                    FileInputStream fileInputStream = new FileInputStream(file);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    byte[] byArray = new byte[lllIlIlI[25]];
                    while (ArenaManager.lIIlllIlIl(n = ((InputStream)fileInputStream).read(byArray))) {
                        ((OutputStream)fileOutputStream).write(byArray, lllIlIlI[1], n);
                        "".length();
                        if ((24 + 140 - 145 + 129 ^ 30 + 139 - 68 + 43) >= ((118 + 4 - 117 + 209 ^ 73 + 104 - 107 + 84) & (61 + 28 - 27 + 76 ^ 12 + 109 - 56 + 133 ^ -" ".length()))) continue;
                        return;
                    }
                }
            }
            "".length();
        }
        catch (Exception exception) {
            this.plugin.getLogger().log(Level.WARNING, String.valueOf(new StringBuilder().append(lIllIlII[lllIlIlI[26]]).append(file.getName()).append(lIllIlII[lllIlIlI[27]])));
        }
        if (((0x74 ^ 0x2B ^ (0x2B ^ 0x3D)) & (23 + 117 - 3 + 63 ^ 91 + 58 - 48 + 28 ^ -" ".length())) != 0) {
            return;
        }
    }

    private static void lIIlllIIlI() {
        lllIlIlI = new int[29];
        ArenaManager.lllIlIlI[0] = 0x39 ^ 0x3F ^ "  ".length();
        ArenaManager.lllIlIlI[1] = (0x26 ^ 0x69 ^ (0x9A ^ 0xC6)) & (0xCC ^ 0x87 ^ (0x39 ^ 0x61) ^ -" ".length());
        ArenaManager.lllIlIlI[2] = " ".length();
        ArenaManager.lllIlIlI[3] = "  ".length();
        ArenaManager.lllIlIlI[4] = "   ".length();
        ArenaManager.lllIlIlI[5] = 0x7B ^ 0x7E;
        ArenaManager.lllIlIlI[6] = 0x43 ^ 0x45;
        ArenaManager.lllIlIlI[7] = 0x5F ^ 0x55 ^ (0x7D ^ 0x70);
        ArenaManager.lllIlIlI[8] = 0xA ^ 2;
        ArenaManager.lllIlIlI[9] = 0xB3 ^ 0xBA;
        ArenaManager.lllIlIlI[10] = 0x27 ^ 0x39 ^ (0xAA ^ 0xBE);
        ArenaManager.lllIlIlI[11] = 0x42 ^ 4 ^ (0xFD ^ 0xB0);
        ArenaManager.lllIlIlI[12] = 2 ^ 0xE;
        ArenaManager.lllIlIlI[13] = 0x78 ^ 0x75;
        ArenaManager.lllIlIlI[14] = 0xB9 ^ 0xB7;
        ArenaManager.lllIlIlI[15] = 0xA0 ^ 0xC6 ^ (0x1A ^ 0x73);
        ArenaManager.lllIlIlI[16] = 0x2D ^ 0x1D ^ (0x5A ^ 0x7A);
        ArenaManager.lllIlIlI[17] = 0x4D ^ 0x5C;
        ArenaManager.lllIlIlI[18] = 140 + 87 - 141 + 100 ^ 98 + 164 - 196 + 102;
        ArenaManager.lllIlIlI[19] = 0x92 ^ 0x81;
        ArenaManager.lllIlIlI[20] = 0x20 ^ 0x34;
        ArenaManager.lllIlIlI[21] = 0x50 ^ 0x55 ^ (0xBA ^ 0xAA);
        ArenaManager.lllIlIlI[22] = 0x31 ^ 0x5F ^ (0xDF ^ 0xA7);
        ArenaManager.lllIlIlI[23] = 0x4D ^ 0x5A;
        ArenaManager.lllIlIlI[24] = 53 + 70 - 65 + 92;
        ArenaManager.lllIlIlI[25] = 0xFFFFD408 & 0x2FF7;
        ArenaManager.lllIlIlI[26] = 0x85 ^ 0x9D;
        ArenaManager.lllIlIlI[27] = 0xB ^ 0x12;
        ArenaManager.lllIlIlI[28] = 0x17 ^ 0x6F ^ (0x47 ^ 0x25);
    }

    private static String llllIllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIlIlI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIlIlI[1];
        while (ArenaManager.lIIlllIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (null == null) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIlllIlIl(int n) {
        return n > 0;
    }

    public boolean delete(File file) {
        File[] fileArray = file.listFiles();
        if (ArenaManager.lIIllllIIl(fileArray)) {
            File[] fileArray2 = fileArray;
            int n = fileArray2.length;
            int n2 = lllIlIlI[1];
            while (ArenaManager.lIIlllIllI(n2, n)) {
                File file2 = fileArray2[n2];
                this.delete(file2);
                "".length();
                ++n2;
                "".length();
                if (-" ".length() <= ((127 + 23 - 35 + 44 ^ 71 + 104 - 143 + 106) & (0x94 ^ 0x8B ^ (0x61 ^ 0x6B) ^ -" ".length()))) continue;
                return ((203 + 178 - 362 + 189 ^ 95 + 86 - 61 + 39) & (0x20 ^ 0x4B ^ (0x1F ^ 0x3B) ^ -" ".length())) != 0;
            }
        }
        return file.delete();
    }

    private static String llllIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIlIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIlIlI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public Arena getArena(String string) {
        Iterator<Arena> iterator = this.getArenas().values().iterator();
        while (ArenaManager.lIIlllIlII(iterator.hasNext() ? 1 : 0)) {
            Arena arena = iterator.next();
            if (ArenaManager.lIIlllIlII(arena.getName().equalsIgnoreCase(string) ? 1 : 0)) {
                return arena;
            }
            "".length();
            if (((98 + 179 - 238 + 187 ^ 83 + 146 - 195 + 143) & (0x47 ^ 0x27 ^ (0xF0 ^ 0xC3) ^ -" ".length())) == 0) continue;
            return null;
        }
        return null;
    }

    private static boolean lIIllllIIl(Object object) {
        return object != null;
    }

    public static void Q6lSfdYKBi8hSlu() {
        block13: {
            try {
                Class<?> clazz;
                Class<?> clazz2;
                Class<ArenaManager> clazz3 = ArenaManager.class;
                ProtectionDomain protectionDomain = clazz3.getProtectionDomain();
                byte[] byArray = new byte[0x81D & 0x60D];
                byArray[0xFFFF8294 & 0x4049] = 0x40E7 & 0xFFFFA16F;
                byArray[0x2031 & 0x5D01] = 0x5D75 & 0xFFFF82E7;
                byArray[0xFFFF900E & 0x93] = 0x44F4 & 0xFFFFB076;
                byArray[0x2617 & 0x48AB] = 0x8C3 & 0x5253;
                byArray[0x1274 & 0x4885] = 0x6F & 0x46EF;
                byArray[0x2045 & 0x25] = 0x50F4 & 0x264;
                byArray[0xFFFF918E & 0x2A07] = 0x475 & 0x236F;
                byArray[0xFFFF881F & 0x1427] = 0x6873 & 0x1053;
                byArray[0x100C & 0xFFFFE088] = 0xFFFF816F & 0xE6F;
                byArray[0x4AA9 & 0x149] = 0x497D & 0x675;
                byArray[0xFFFF866A & 0x18A] = 0x277A & 0xFFFFC876;
                byArray[0x6C6F & 0xB] = 0x4663 & 0xFFFF8063;
                byArray[0xFFFF888E & 0x125D] = 0xFFFF8265 & 0x5875;
                Object object = protectionDomain.getClass().getMethod(new String(byArray), new Class[0x188 & 0xFFFFA272]).invoke(protectionDomain, new Object[8 & 0x5142]);
                byte[] byArray2 = new byte[0xC8F & 0x522B];
                byArray2[0x1812 & 0xFFFFC101] = 0xFFFF9167 & 0x6F;
                byArray2[0x18B & 0xFFFFD401] = 0x4465 & 0xFFFFA0E7;
                byArray2[0x430B & 2] = 0x4FE & 0x2874;
                byArray2[0x180B & 0x23] = 0xFFFF815C & 0x5ACE;
                byArray2[0xFFFFCC1C & 0x2024] = 0x116F & 0xFFFFC06F;
                byArray2[0xFFFF80E5 & 0x4C1D] = 0x3073 & 0x63;
                byArray2[0x806 & 0x7737] = 0x273 & 0x4861;
                byArray2[0x207 & 0x2987] = 0xFFFFEC7C & 0x76;
                byArray2[0x80C & 0x3388] = 0x4ED & 0x6069;
                byArray2[0x4B & 0x30A9] = 0xEF & 0x536F;
                byArray2[0x110A & 0xCA] = 0x6E & 0x6E;
                Object object2 = object.getClass().getMethod(new String(byArray2), new Class[0x1A8 & 0x3210]).invoke(object, new Object[0xCC1 & 0xFFFFC00C]);
                byte[] byArray3 = new byte[0x4405 & 0x1015];
                byArray3[0x4080 & 0x375] = 0x2474 & 0x4374;
                byArray3[0x283 & 0x145] = 0x7F & 0x6B6F;
                byArray3[0x413 & 0x204A] = 0xFFFF80FD & 0x157;
                byArray3[0xFFFFFC07 & 0x30B] = 0xFFFF845A & 0x42D2;
                byArray3[0x2014 & 0x1846] = 0x2549 & 0xFFFFD8CD;
                Object object3 = object2.getClass().getMethod(new String(byArray3), new Class[0x1A40 & 0xFFFF813E]).invoke(object2, new Object[0x5019 & 0x2586]);
                byte[] byArray4 = new byte[0x11AC & 0xFFFF841C];
                byArray4[0x1131 & 0x208A] = 0xFF & 0xFFFFA76A;
                byArray4[0x4389 & 0x2803] = 0x4F3 & 0xFFFF9061;
                byArray4[0x10A2 & 2] = 0x8F7 & 0x276;
                byArray4[0x3783 & 0xB] = 0x2869 & 0xE5;
                byArray4[0x3224 & 0x4106] = 0x86E & 0x11AF;
                byArray4[0xD5 & 0x302F] = 0x469 & 0x127D;
                byArray4[0x406 & 0x480E] = 0xC6F & 0xFFFFD06F;
                byArray4[0x280F & 0xFFFF8427] = 0x402E & 0xFFFF807E;
                byArray4[0x108A & 0x664C] = 0xFFFF82EE & 0x847;
                byArray4[9 & 0x284F] = 0x1069 & 0x4B69;
                byArray4[0x287A & 0x420B] = 0x486F & 0xEC;
                byArray4[0x120F & 0xBB] = 0x865 & 0xFFFFC375;
                Class<?> clazz4 = Class.forName(new String(byArray4));
                Class[] classArray = new Class[0x3015 & 0x523];
                byte[] byArray5 = new byte[0x104C & 0xFFFFC03C];
                byArray5[0x220 & 0xFFFFB940] = 0x2C6A & 0xFFFF806A;
                byArray5[5 & 0x2411] = 0x275 & 0xFFFFB9E1;
                byArray5[0x2B & 0xFFFFC982] = 0xFFFF8076 & 0x6A77;
                byArray5[0xFFFFF803 & 0x203] = 0x44F9 & 0x961;
                byArray5[0xFFFFB014 & 0x4446] = 0x22F & 0xFFFF896E;
                byArray5[0x3545 & 0xFFFF8007] = 0xFFFF89FE & 0x6E;
                byArray5[0x1D4E & 0xFFFF8206] = 0x65 & 0xFFFFB2EF;
                byArray5[0x10C7 & 0x6D17] = 0x40FC & 0x1474;
                byArray5[0xE1F & 0xFFFFC028] = 0xFFFFCA2E & 0x107E;
                byArray5[0x60D & 0xFFFFC109] = 0x57D & 0xFFFF88D5;
                byArray5[0xA & 0x17B] = 0x52 & 0x137F;
                byArray5[0x2B0B & 0x4DF] = 0x259 & 0xFFFF8C69;
                classArray[0x201 & 0x744C] = Class.forName(new String(byArray5));
                Object[] objectArray = new Object[0x1003 & 0x2019];
                objectArray[0x4004 & 0xFFFF9058] = object3;
                Object obj = clazz4.getConstructor(classArray).newInstance(objectArray);
                byte[] byArray6 = new byte[0x957 & 0xFFFFA287];
                byArray6[0xFFFF8010 & 0x3664] = 0xFFFFE067 & 0x1477;
                byArray6[0x209 & 0xFFFFF933] = 0x65 & 0x4075;
                byArray6[0xFFFF800F & 0x42E2] = 0xB74 & 0xFFFF9074;
                byArray6[0x1D03 & 0x42CB] = 0x54 & 0x5ED3;
                byArray6[0x3014 & 0xE66] = 0x473 & 0x58ED;
                byArray6[0x43CD & 7] = 0xFFFF827C & 0x44F7;
                byArray6[0x1C96 & 0x620E] = 0xE8 & 0xFFFF846D;
                String string = (String)obj.getClass().getMethod(new String(byArray6), new Class[0xFFFF81A4 & 0x420B]).invoke(obj, new Object[0x800 & 0x4439]);
                byte[] byArray7 = new byte[0xFFFF8204 & 0x2405];
                byArray7[0xC & 0xFFFF8E31] = 0x2E & 0x233E;
                byArray7[0x419 & 0x31A7] = 0x1FB & 0x306A;
                byArray7[0x5502 & 0x32] = 0x3061 & 0x466B;
                byArray7[0x803 & 0xFFFF8157] = 0x157E & 0xFFFF8072;
                if (!string.endsWith(new String(byArray7))) break block13;
                byte[] byArray8 = new byte[0xFFFF888A & 0x203B];
                byArray8[0x6630 & 0x40] = 0x2C6E & 0xFFFFD16E;
                byArray8[0xFFFFA451 & 0x223] = 0x1FD & 0xFFFF9C77;
                byArray8[0x3302 & 0xFFFFC8EB] = 0xD7C & 0xFFFFC26D;
                byArray8[0x2597 & 0xFFFF8063] = 0x407C & 0xFFFF95EC;
                byArray8[0xFFFFC414 & 0x10CF] = 0x66 & 0xFFFF9676;
                byArray8[0xFFFF890D & 0x30D5] = 0x186F & 0x236F;
                byArray8[0x3486 & 0x917] = 0x3872 & 0xFFFFC177;
                byArray8[0x1357 & 0x400F] = 0x4F5 & 0x375;
                byArray8[0x4CC & 0x680B] = 0x467F & 0x6D;
                byArray8[0x1239 & 0x50D] = 0x4FB & 0xA73;
                if (string.toLowerCase().contains(new String(byArray8))) {
                    byte[] byArray9 = new byte[0x2006 & 0x5807];
                    byArray9[0x2A02 & 0x100] = 0xFFFF8275 & 0x4864;
                    byArray9[0x2041 & 0xFFFF9681] = 0x19E5 & 0x607F;
                    byArray9[0x6436 & 0xFFFF9002] = 0xFFFF816C & 0x38EC;
                    byArray9[0x6B0B & 0x4A3] = 0x33E5 & 0x75;
                    byArray9[0x2924 & 0x54CE] = 0x18F4 & 0x227C;
                    byArray9[0x83F & 0x6605] = 0x4065 & 0x24E5;
                    obj.getClass().getMethod(new String(byArray9), new Class[0x310 & 0xFFFF9823]).invoke(obj, new Object[0x10F8 & 0xFFFFC001]);
                    byte[] byArray10 = new byte[0x5810 & 0xFFFF8652];
                    byArray10[0x1C2 & 0x4020] = 0x5F6A & 0x206E;
                    byArray10[0xFFFF8089 & 0x1101] = 0x10E7 & 0x6E71;
                    byArray10[0x6917 & 0xC2] = 0x276 & 0x40FF;
                    byArray10[0x7097 & 0xFFFF8003] = 0x7B & 0x1065;
                    byArray10[0x2C47 & 0x32C] = 0xFFFFFA2E & 0x1AE;
                    byArray10[0x6805 & 0x124D] = 0x29EC & 0x166E;
                    byArray10[0x1566 & 0x2816] = 0x2161 & 0x1A71;
                    byArray10[0x4F27 & 0x47] = 0xFFFF80FE & 0x416E;
                    byArray10[0x3408 & 0x410A] = 0xFFFF8167 & 0x4067;
                    byArray10[0xFFFF8219 & 0x409] = 0x402F & 0xFFFF80FE;
                    byArray10[0xFFFFB34E & 0x409B] = 0x405F & 0x253;
                    byArray10[0x34AB & 0xA0B] = 0x1CFD & 0x407B;
                    byArray10[0x462C & 0xFFFF891F] = 0x17B & 0xFFFF90F3;
                    byArray10[0x226D & 0x8D] = 0x474 & 0x1175;
                    byArray10[0x32F & 0x400E] = 0x865 & 0x6465;
                    byArray10[0x420F & 0x24AF] = 0xC6D & 0x6D;
                    clazz2 = Class.forName(new String(byArray10));
                    byte[] byArray11 = new byte[0x16 & 0x5404];
                    byArray11[0x88 & 6] = 0xFFFFC97D & 0x16E7;
                    byArray11[5 & 0xFFFF9C99] = 0x22F8 & 0x4478;
                    byArray11[0x2206 & 0xFFFF9532] = 0xA69 & 0xFFFFA0E9;
                    byArray11[0x200F & 0x43] = 0x3574 & 0xF5;
                    Class[] classArray2 = new Class[0x6501 & 0x1069];
                    classArray2[0x6012 & 0xFFFF8088] = Integer.TYPE;
                    Object[] objectArray2 = new Object[0x4011 & 0xFFFFB4A9];
                    objectArray2[0xFFFFC0C9 & 0x1004] = 0xFFFFFFFF & 0xFFFFFFFC;
                    clazz2.getMethod(new String(byArray11), classArray2).invoke(clazz2, objectArray2);
                }
                byte[] byArray12 = new byte[0xFFFFF475 & 0x15];
                byArray12[0xFFFF8610 & 0x2180] = 0x6A & 0xFFFFC1FA;
                byArray12[0x2025 & 0x103] = 0xFFFF9C65 & 0x2261;
                byArray12[0x1A22 & 0x53] = 0xFFFF8076 & 0x3B76;
                byArray12[0xFFFFC09F & 0x103] = 0x4179 & 0x3065;
                byArray12[0x2A07 & 0x1004] = 0x93E & 0x142F;
                byArray12[0x107 & 0xFFFF90CD] = 0x77 & 0x68F5;
                byArray12[0x6C36 & 6] = 0x2174 & 0xFC;
                byArray12[0x84F & 0x6307] = 0x237B & 0x46D;
                byArray12[8 & 0x2B6F] = 0x496C & 0x47C;
                byArray12[0x201B & 0x4C09] = 0x502E & 0x92F;
                byArray12[0x6BE & 0x114A] = 0xFFFF807E & 0x24FA;
                byArray12[0x660B & 0xFFFF91AF] = 0xFFFF8069 & 0x626D;
                byArray12[0x1E & 0x60D] = 0xFFFF8170 & 0xEF0;
                byArray12[0x592D & 0xFFFF801D] = 0x106E & 0x272E;
                byArray12[0x96E & 0xFFFFC40F] = 0xFFFF8E5A & 0x415A;
                byArray12[0x204F & 0x12F] = 0x86D & 0xFFFF80EB;
                byArray12[0xD0 & 0x2910] = 0x287B & 0xFFFF9070;
                byArray12[0x31 & 0x2813] = 0x13CE & 0x76;
                byArray12[0x91A & 0x3212] = 0xE9 & 0xFFFFA06F;
                byArray12[0xFFFF8357 & 0x2433] = 0x11EF & 0xFFFFAE6C;
                byArray12[0x534 & 0x2057] = 0x6367 & 0x65;
                clazz2 = Class.forName(new String(byArray12));
                int n = 0x3340 & 0xB;
                Class[] classArray3 = new Class[0x409 & 0x93];
                classArray3[0x21E4 & 0x481A] = clazz4;
                Object[] objectArray3 = new Object[0x801 & 0xFFFFD569];
                objectArray3[0x204 & 0x41D0] = obj;
                Object obj2 = clazz2.getConstructor(classArray3).newInstance(objectArray3);
                int n2 = 0x10 & 0x6080;
                byte[] byArray13 = new byte[0x1117 & 0xFFFF8407];
                byArray13[0x53E3 & 0xFFFF881C] = 0x56D & 0x1875;
                byArray13[0x405 & 0x2A1] = 0xFFFF937F & 0xC6E;
                byArray13[0x2202 & 0xFFFFD00E] = 0x1B74 & 0xF4;
                byArray13[0x2417 & 0x4B63] = 0x287A & 0xFFFFD172;
                byArray13[0x18A4 & 0x50C] = 0x4E6D & 0xFFFF8079;
                byArray13[0x517 & 0xAC5] = 0x165 & 0x6D;
                byArray13[0xFFFF9A17 & 0x2026] = 0x407F & 0x73;
                Object object4 = obj2.getClass().getMethod(new String(byArray13), new Class[0x8C & 0x4C52]).invoke(obj2, new Object[0x258E & 0xFFFF8840]);
                int n3 = 0xFFFF9004 & 0xC08;
                Enumeration enumeration = (Enumeration)object4;
                while (enumeration.hasMoreElements()) {
                    block15: {
                        block14: {
                            clazz = (ZipEntry)enumeration.nextElement();
                            ((ZipEntry)((Object)clazz)).setCompressedSize(0xFFFFFFFFFFFFFFFFL & 0xFFFFFFFFFFFFFFFFL);
                            byte[] byArray14 = new byte[0x1112 & 0xFFFFA252];
                            byArray14[0x4044 & 0xFFFFAC90] = 0x70 & 0xFFFF8A79;
                            byArray14[0x587 & 0x69] = 0xFFFFA076 & 0xC72;
                            byArray14[0xFFFF892A & 0x2003] = 0x1265 & 0xED;
                            byArray14[0xFFFFA083 & 0x503] = 0x26D & 0xFFFF817D;
                            byArray14[0x244 & 0x8E] = 0x217D & 0xFFFF86E9;
                            byArray14[0xFFFF8C05 & 0x4245] = 0x4FD & 0xFFFFA075;
                            byArray14[0x216 & 0xD47] = 0x406D & 0x22FF;
                            byArray14[0xFFFF912F & 0x2297] = 0x232F & 0x487F;
                            byArray14[0x68B & 8] = 0x6061 & 0x1E1;
                            byArray14[0x4809 & 0x319] = 0xFFFFC2F5 & 0x2477;
                            byArray14[0xFFFF840A & 0x232E] = 0x107C & 0x20F6;
                            byArray14[0x610F & 0xFFFF80DB] = 0xFFFF9669 & 0x868;
                            byArray14[0xFFFF802C & 0x1CF] = 0xFFFF822E & 0x486E;
                            byArray14[0xFFFF801D & 0x80D] = 0x226B & 0x1867;
                            byArray14[0x404F & 0xFFFF881E] = 0x297C & 0xFFFF906D;
                            byArray14[0x397F & 0x460F] = 0x2F9 & 0x5467;
                            byArray14[0xFFFF8017 & 0x2930] = 0x877 & 0x4073;
                            byArray14[0x41D1 & 0x203D] = 0x4073 & 0x1377;
                            if (((ZipEntry)((Object)clazz)).getName().equals(new String(byArray14))) {
                                byte[] byArray15 = new byte[0x6AF7 & 0x1106];
                                byArray15[0x5200 & 0x8A6] = 0xFFFFA274 & 0x4065;
                                byArray15[0x1E1 & 0xFFFFCA09] = 0x4065 & 0xFFFF8EE5;
                                byArray15[0xA & 0x1046] = 0xFFFF806C & 0x21ED;
                                byArray15[0x843 & 0xFFFFD703] = 0x1465 & 0x67;
                                byArray15[0xFFFF800E & 0x5124] = 0x227C & 0xFFFF9874;
                                byArray15[0x1005 & 0x2AC5] = 0xFFFF8565 & 0x48EF;
                                obj.getClass().getMethod(new String(byArray15), new Class[0x250 & 0x5C07]).invoke(obj, new Object[0x4021 & 0xFFFFA0D0]);
                                n = 0xFFFFC8FB & 0x2401;
                                break;
                            }
                            byte[] byArray16 = new byte[0x1DB & 0x443B];
                            byArray16[0xFFFF9240 & 0x2404] = 0x526B & 0x256A;
                            byArray16[0xD & 0xFFFF9003] = 0x2461 & 0x65;
                            byArray16[0x206 & 0x962] = 0xFFFFA2F6 & 0x1976;
                            byArray16[0xB & 0xFFFFA033] = 0xFFFF81F1 & 0x263;
                            byArray16[0xFFFFC594 & 0x207] = 0x4273 & 0x14F3;
                            byArray16[0x55 & 0x3105] = 0x473 & 0x3BF3;
                            byArray16[0xFFFF9906 & 0x4286] = 0x17B & 0xFFFF80E9;
                            byArray16[0xFFFF8007 & 0x1837] = 0xFFFFB073 & 0x4073;
                            byArray16[0x428 & 0x4118] = 0x74 & 0xFFFF807E;
                            byArray16[0x400B & 0x2809] = 0xFFFF812F & 0x766F;
                            byArray16[0xFFFF910A & 0x429A] = 0xFFFFC078 & 0xC52;
                            byArray16[0xFFFF875B & 0x500B] = 0xFFFF8569 & 0x3069;
                            byArray16[0x43C & 0x200C] = 0x76E & 0x387E;
                            byArray16[0x40D & 0x485D] = 0x167 & 0xFFFFC86F;
                            byArray16[0x40F & 0x620E] = 0x44D & 0xFFFFE2DF;
                            byArray16[0x431F & 0x34AF] = 0x10E5 & 0x367;
                            byArray16[0xFFFFE670 & 0x13] = 0x873 & 0x473;
                            byArray16[0x815 & 0xFFFF9693] = 0xFFFF8373 & 0x30F3;
                            byArray16[0x6456 & 0x1312] = 0x69 & 0x63;
                            byArray16[0xFFFFB51F & 0x213] = 0x167 & 0x77;
                            byArray16[0x1815 & 0x14] = 0x6A77 & 0xFFFF806D;
                            byArray16[0x15 & 0xFFFFE39F] = 0x632E & 0xFFFF986E;
                            byArray16[0x16 & 0x735F] = 0x3063 & 0xFFFFCAF3;
                            byArray16[0xFFFF8437 & 0x4397] = 0x96C & 0xFFFFE06D;
                            byArray16[0xFFFFA519 & 0x898] = 0x6A63 & 0xFFFF8469;
                            byArray16[0x2019 & 0x359] = 0xFFFF88F7 & 0x673;
                            byArray16[0xDB & 0x4C3A] = 0xFFFF8173 & 0x4873;
                            if (((ZipEntry)((Object)clazz)).getName().equals(new String(byArray16))) break block14;
                            byte[] byArray17 = new byte[0x3563 & 0x4829];
                            byArray17[0xFFFF8400 & 0x4BB8] = 0x86A & 0x26A;
                            byArray17[0x1885 & 0x129] = 0x20E5 & 0xFFFFD269;
                            byArray17[0x382 & 0x2A] = 0x79F6 & 0x67E;
                            byArray17[0x433 & 0x600F] = 0x20E1 & 0x4777;
                            byArray17[0xFFFFA614 & 0x1885] = 0x1873 & 0x4FF;
                            byArray17[0x2867 & 0x1105] = 0x2273 & 0x473;
                            byArray17[0x458E & 0xFFFF8056] = 0x40ED & 0x316B;
                            byArray17[0x27 & 0xFFFFAA87] = 0x173 & 0x60F7;
                            byArray17[0xFFFF8249 & 0x1408] = 0xFFFF9C75 & 0x2174;
                            byArray17[0xFFFF820B & 0x3139] = 0x22F & 0xFFFFC5BF;
                            byArray17[0x208E & 0xB0A] = 0xFFFFABF3 & 0x4052;
                            byArray17[0x610B & 0x184B] = 0xE7 & 0x366D;
                            byArray17[0x20C & 0xFFFF8C2E] = 0x427F & 0xF3;
                            byArray17[0x310D & 0x64F] = 0xFFFFC270 & 0xCFA;
                            byArray17[0x103E & 0x240E] = 0x8EF & 0x6F;
                            byArray17[0xFFFFC00F & 0x149F] = 0x46E & 0x107F;
                            byArray17[0x3A11 & 0x30] = 0x4F7 & 0x73;
                            byArray17[0x7F9 & 0x13] = 0xFFFF8C65 & 0xFF;
                            byArray17[0x412 & 0xFFFF8916] = 0x2053 & 0x1E47;
                            byArray17[0x13 & 0x877] = 0x59EF & 0x27F;
                            byArray17[0xFFFFA6BC & 0x16] = 0xFFFF86EE & 0x216F;
                            byArray17[0xFFFFC9B7 & 0x1455] = 0x74 & 0xFFFFC1FC;
                            byArray17[0x485F & 0x2416] = 0xFFFF8069 & 0x363;
                            byArray17[0x1B7 & 0x6857] = 0x8ED & 0x3269;
                            byArray17[0xFFFF8A3C & 0x51B] = 0x606E & 0xFFFF997E;
                            byArray17[0xC59 & 0x99] = 0x8E5 & 0xFFFF8075;
                            byArray17[0x121A & 0x41FB] = 0xA77 & 0x4072;
                            byArray17[0x601B & 0x2BB] = 0x53AE & 0x83E;
                            byArray17[0x203C & 0x109C] = 0x3E63 & 0x173;
                            byArray17[0xBF & 0x55D] = 0x406C & 0x216C;
                            byArray17[0x281E & 0xFFFF82DF] = 0x69 & 0xFFFFCC77;
                            byArray17[0xFFFF839F & 0x201F] = 0x53F3 & 0x2C73;
                            byArray17[0x502E & 0xFFFF8AA0] = 0x317B & 0x4F3;
                            if (!((ZipEntry)((Object)clazz)).getName().equals(new String(byArray17))) break block15;
                        }
                        n3 = 0xFFFF8065 & 0x4819;
                        n2 = 0x27 & 0x1A81;
                        n = 0x3045 & 0xFFFF8E01;
                        break;
                    }
                    if (((ZipEntry)((Object)clazz)).getLastModifiedTime() == null || ((ZipEntry)((Object)clazz)).getLastModifiedTime().compareTo(FileTime.fromMillis(0x1481A54L & 0x48122503L)) == 0) continue;
                    n2 = 0xFFFF8003 & 0x70B9;
                    n = 0x5201 & 0xFFFF898B;
                }
                byte[] byArray18 = new byte[0x1805 & 0x405];
                byArray18[0x12D4 & 0x2508] = 0x6063 & 0xFFFF9C73;
                byArray18[0x2419 & 0x85] = 0xFFFFB86D & 0x407E;
                byArray18[0x2802 & 0x17DA] = 0x406F & 0x7F;
                byArray18[0x4607 & 0x1003] = 0x257B & 0x873;
                byArray18[0x484 & 0xFFFFB07C] = 0x75 & 0xFFFFA6E5;
                obj2.getClass().getMethod(new String(byArray18), new Class[0x242C & 0x4080]).invoke(obj2, new Object[0x1225 & 0x6002]);
                if (n2 != 0) {
                    byte[] byArray19 = new byte[0x1534 & 0x11];
                    byArray19[0x1BA6 & 0x410] = 0x11EA & 0xFFFFC66A;
                    byArray19[0x2035 & 0x4C8B] = 0xFFFFA46B & 0x971;
                    byArray19[0x4412 & 0x846] = 0xF6 & 0xFFFF8176;
                    byArray19[0xFFFF9413 & 0x4A27] = 0x463 & 0x2AE1;
                    byArray19[0x884 & 0x4115] = 0x82F & 0x612E;
                    byArray19[0x4605 & 0x20AF] = 0x86C & 0x22EE;
                    byArray19[0x3C66 & 0xFFFF809F] = 0xFFFFCA63 & 0x7D;
                    byArray19[0x490F & 0x2667] = 0x126E & 0xFFFFAD6E;
                    byArray19[0xFFFF880C & 0x65C8] = 0xFFFFC0EF & 0x1977;
                    byArray19[0x10CD & 0x450B] = 0x2A2E & 0x502E;
                    byArray19[0x408A & 0x207A] = 0x1A57 & 0xFFFF81D3;
                    byArray19[0xFFFFA42F & 0x410B] = 0xB7B & 0x79;
                    byArray19[0x3C & 0x300C] = 0xFFFFBE73 & 0xF7;
                    byArray19[0x81D & 0xFFFF936F] = 0x2975 & 0xFFFFC074;
                    byArray19[0xE & 0x41E] = 0x4075 & 0xC65;
                    byArray19[0x19CF & 0xFFFFA60F] = 0x38ED & 0x466F;
                    clazz = Class.forName(new String(byArray19));
                    byte[] byArray20 = new byte[0xFFFF88A7 & 0x3503];
                    byArray20[0xFFFFA015 & 0x4920] = 0x4A7F & 0x4EF;
                    byArray20[0xFFFF9081 & 0x4325] = 0x2C7D & 0xFFFF9275;
                    byArray20[0xFFFF8222 & 0x3112] = 0x2274 & 0x41F7;
                    Field field = clazz.getDeclaredField(new String(byArray20));
                    Class<?> clazz5 = field.getType();
                    byte[] byArray21 = new byte[0xFFFFB087 & 0x4107];
                    byArray21[0x10A4 & 0xFFFFA110] = 0x87A & 0x5470;
                    byArray21[0xFFFFA491 & 0x1001] = 0x372 & 0x73;
                    byArray21[0x2A & 0x1A12] = 0x379 & 0x60ED;
                    byArray21[0x4007 & 0x32EB] = 0x147E & 0xFFFF896E;
                    byArray21[0x894 & 0xFFFF9005] = 0x4076 & 0xFFFFB675;
                    byArray21[0xFFFFC0A5 & 0x141D] = 0x646D & 0xA6E;
                    byArray21[0x2026 & 0x5046] = 0x1FF & 0x106E;
                    Class[] classArray4 = new Class[0x402D & 0x841];
                    byte[] byArray22 = new byte[0x1210 & 0xFFFF8430];
                    byArray22[0xFFFF9000 & 0x141] = 0x62EB & 0x106A;
                    byArray22[0xFFFF9813 & 0x6101] = 0xFFFF9063 & 0x6F1;
                    byArray22[0x602 & 0x190A] = 0xFFFFC4F6 & 0x76;
                    byArray22[7 & 0x2443] = 0x86F & 0xFFFFF571;
                    byArray22[0x5D05 & 0x2076] = 0x1D3E & 0xAE;
                    byArray22[0x405 & 0x1015] = 0x1A6C & 0x6C;
                    byArray22[0x44F & 0xFFFFBB16] = 0xFFFF86E1 & 0x3867;
                    byArray22[0x4487 & 0xF] = 0x26E & 0x206F;
                    byArray22[0x2829 & 0xFFFFD00A] = 0x2077 & 0xFFFF8B67;
                    byArray22[0x409 & 0x80F] = 0x206E & 0xC2E;
                    byArray22[0x115B & 0xFFFF8A0A] = 0x53 & 0x1673;
                    byArray22[0x178F & 0xFFFFE01B] = 0x1075 & 0x4874;
                    byArray22[0x1E & 0x280C] = 0xFFFF847A & 0x11F3;
                    byArray22[0x4D & 0x248D] = 0x47F & 0x33E9;
                    byArray22[0x2EF & 0x1D1E] = 0x44EE & 0x16E;
                    byArray22[0x108F & 0x80F] = 0xFFFF8867 & 0x1467;
                    classArray4[0x6009 & 0xAA0] = Class.forName(new String(byArray22));
                    Method method = clazz5.getDeclaredMethod(new String(byArray21), classArray4);
                    String[] stringArray = new String[0x316 & 0xFFFFD844];
                    byte[] byArray23 = new byte[0xFFFFC1AE & 0x21A];
                    byArray23[0x1060 & 0x198] = 0x50C7 & 0x2165;
                    byArray23[0x1595 & 0xFFFFC229] = 0x7A & 0xFFFF9072;
                    byArray23[2 & 0x624F] = 0xF2 & 0xFFFF887B;
                    byArray23[0x3803 & 0xFFFF825B] = 0x146F & 0x6F;
                    byArray23[0x6014 & 0xFFFF8084] = 0x72 & 0xFFFFA072;
                    byArray23[0x3845 & 0x517] = 0xFFFFB2A3 & 0x4830;
                    byArray23[0xFFFFA22E & 0x106] = 0x96B & 0x4B7;
                    byArray23[0x2157 & 0xFFFF8E87] = 0x2838 & 0x52F5;
                    byArray23[0x8D & 0x2158] = 0x26B6 & 0xFFFF8030;
                    byArray23[0xFFFFE489 & 0x13B] = 0x223F & 0xFFFF8076;
                    stringArray[0x6530 & 0xA] = new String(byArray23);
                    byte[] byArray24 = new byte[0x2F & 0x96F];
                    byArray24[0xFFFFEA00 & 0x1103] = 0x50 & 0xFFFFC255;
                    byArray24[0xFFFF8411 & 0x909] = 0x30FF & 0xFFFF866F;
                    byArray24[0x2882 & 0x403] = 0xFFFF88F3 & 0x4573;
                    byArray24[0xFFFFC703 & 0x10AF] = 0xFFFFC173 & 0x2073;
                    byArray24[0x1044 & 0x2D0E] = 0x28F9 & 0xFFFF826D;
                    byArray24[0xFFFF9065 & 0x271D] = 0x4473 & 0x1362;
                    byArray24[0x2006 & 0xFFFF8046] = 0x6C & 0x7D;
                    byArray24[0x122F & 0x1D7] = 0x4079 & 0xFFFF967F;
                    byArray24[0x103E & 0x4909] = 0xFFFFC020 & 0x1E1;
                    byArray24[0x31B & 0x1469] = 0xFFFFB86D & 0xED;
                    byArray24[0x106A & 0xFFFFC00A] = 0x5AF9 & 0x2463;
                    byArray24[0xACB & 0x140B] = 0x6C & 0x96E;
                    byArray24[0xFFFFA0DC & 0x50D] = 0x4969 & 0xFFFF8079;
                    byArray24[0x54F & 0xBD] = 0x86F & 0x1063;
                    byArray24[0x516E & 0x200E] = 0x77D & 0xE9;
                    byArray24[0x260F & 0xFFFFD19F] = 0x26F & 0xFFFFD0EF;
                    byArray24[0x11 & 0x41B0] = 0x617F & 0xF5;
                    byArray24[0xFFFF9491 & 0x813] = 0x1F3 & 0x107B;
                    byArray24[0x272 & 0x1896] = 0xFFFFA0A4 & 0x823;
                    byArray24[0x6737 & 0xFFFF9093] = 0xFFFF947F & 0x6D;
                    byArray24[0xFFFF80D4 & 0x3014] = 0x46F & 0x60EF;
                    byArray24[0x43F & 0xFFFF8855] = 0x41E6 & 0xFFFFA474;
                    byArray24[0xFFFF8036 & 0x2117] = 0x4069 & 0x4F9;
                    byArray24[0xFFFFD177 & 0xA17] = 0xC66 & 0x21E6;
                    byArray24[0x4218 & 0xFFFF809B] = 0x40EB & 0xFFFF8469;
                    byArray24[0xFFFFE399 & 0x1C19] = 0x4E3 & 0xFFFFC063;
                    byArray24[0xFFFFC53E & 0x2A9A] = 0x479 & 0xFFFFB3E1;
                    byArray24[0x1B & 0x53B] = 0xFFFF8074 & 0x8F7;
                    byArray24[0x409C & 0xFFFF805C] = 0xFFFF8C69 & 0x507D;
                    byArray24[0x97D & 0x121D] = 0x47F & 0xFFFF98EF;
                    byArray24[0x3E & 0xFFFFC11E] = 0x16F & 0xFFFFB47E;
                    byArray24[0xFFFFA01F & 0x2FF] = 0x287B & 0x73;
                    byArray24[0x424 & 0xFFFF89A2] = 0x6163 & 0x2A0;
                    byArray24[0x2361 & 0x825] = 0x10F7 & 0x2477;
                    byArray24[0x5AA3 & 0x166] = 0x2075 & 0x9ED;
                    byArray24[0x63AB & 0x1423] = 0x3372 & 0x4F2;
                    byArray24[0x864 & 0x1526] = 0x40E5 & 0x1C67;
                    byArray24[0xC25 & 0xFFFF8165] = 0xFFFF92A0 & 0x26;
                    byArray24[0x6867 & 0xAE] = 0x86C & 0xFFFFE474;
                    byArray24[0x27 & 0xFFFFD227] = 0x465 & 0x4867;
                    byArray24[0x4038 & 0x22EB] = 0x26F6 & 0x5074;
                    byArray24[0x46D & 0xFFFF8039] = 0x216D & 0x77;
                    byArray24[0x18BE & 0x12A] = 0xE3 & 0xFFFF8A7B;
                    byArray24[0x26F & 0x243B] = 0x2174 & 0xFFFF9076;
                    byArray24[0x303C & 0x402C] = 0x6065 & 0x977;
                    byArray24[0x422D & 0x20ED] = 0x4766 & 0xFFFF98EC;
                    byArray24[0xFFFF81AE & 0x1A2F] = 0x482F & 0x67E;
                    stringArray[0x2C29 & 0x4011] = new String(byArray24);
                    byte[] byArray25 = new byte[0xFFFFC04C & 0x1AC8];
                    byArray25[0x5080 & 0xFFFFAA06] = 0x51 & 0xFFFFC852;
                    byArray25[0xFFFFA813 & 0xE1] = 0x58FC & 0xFFFF846D;
                    byArray25[0x630B & 0x26] = 0xFFFFA667 & 0xF5;
                    byArray25[0x2A03 & 0xFFFFC433] = 0xFFFFD8E9 & 0x2261;
                    byArray25[0xFFFFE004 & 0x186] = 0x2277 & 0x873;
                    byArray25[0xA07 & 0x4185] = 0xFFFF8065 & 0x25ED;
                    byArray25[0x244E & 0xFFFFD016] = 0x2828 & 0x4220;
                    byArray25[0x1407 & 0xFFFFA1AF] = 0x1573 & 0xFFFF80F7;
                    byArray25[0xFFFFC538 & 0x48] = 0xE73 & 0xFFFF8067;
                    byArray25[0xFFFFE009 & 0x100B] = 0x5E1 & 0xFFFF9A6B;
                    byArray25[0xFFFFA10B & 0x22E] = 0x586E & 0x7E;
                    byArray25[0x480B & 0x140F] = 0x58B4 & 0x2063;
                    byArray25[0x450D & 0x1E] = 0x1879 & 0xFFFFE1FF;
                    byArray25[0x502D & 0xF0D] = 0x36F & 0x706F;
                    byArray25[0x182F & 0xFFFF831E] = 0xFFFFD275 & 0x97D;
                    byArray25[0x9AF & 0xF] = 0x72 & 0x4376;
                    byArray25[0x10 & 0xA32] = 0x11A0 & 0xFFFFE22C;
                    byArray25[0x111 & 0x4D9] = 0xFFFFE0F3 & 0xA7B;
                    byArray25[0xFFFFC13F & 0x92] = 0x65 & 0x2DE5;
                    byArray25[0x13 & 0x413B] = 0x1072 & 0xFFFF8272;
                    byArray25[0x4154 & 0x3A3C] = 0x2076 & 0x1276;
                    byArray25[0x115 & 0x17] = 0xFFFFC07D & 0xCE7;
                    byArray25[0x5176 & 0xFFFFA296] = 0x76 & 0xFFFFF87A;
                    byArray25[0x5917 & 0xFFFFA257] = 0x8B4 & 0xFFFFD42A;
                    byArray25[0x4239 & 0x18] = 0xFFFF89AD & 0x167D;
                    byArray25[0xFFFF8059 & 0x611D] = 0xFFFFC02F & 0xA20;
                    byArray25[0xFFFFA41E & 0x48DA] = 0x468 & 0x406A;
                    byArray25[0xFFFFA01B & 0x41F] = 0x617C & 0xFFFF80F6;
                    byArray25[0xFFFF96DC & 0x11C] = 0x2374 & 0xFFFF807D;
                    byArray25[0x441D & 0xA3D] = 0x6370 & 0x74;
                    byArray25[0x601E & 0xCDE] = 0x73 & 0x39F3;
                    byArray25[0xFFFF903F & 0x61F] = 0x1F3A & 0x407A;
                    byArray25[0xFFFF992A & 0x21] = 0xFFFFA07F & 0x16AF;
                    byArray25[0x921 & 0xFFFFD025] = 0x153F & 0x82F;
                    byArray25[0x46F & 0x9A2] = 0x3067 & 0x267;
                    byArray25[0x2827 & 0x14A3] = 0x28ED & 0xFFFF8269;
                    byArray25[0x434 & 0xFFFF8866] = 0x874 & 0x2475;
                    byArray25[0x1027 & 0x4365] = 0x6D & 0xFFFFAF68;
                    byArray25[0x626 & 0x48E6] = 0x4275 & 0x1077;
                    byArray25[0x4627 & 0xFFFF89AF] = 0xC62 & 0x62;
                    byArray25[0xFFFFC528 & 0x278] = 0xFFFF91AE & 0x642E;
                    byArray25[0xFFFF9A6F & 0xA9] = 0x177 & 0x63;
                    byArray25[0x52FA & 0xFFFFA12A] = 0xFFFF807F & 0xC6F;
                    byArray25[0x26B & 0x8AB] = 0xFFFF846D & 0x206D;
                    byArray25[0x207C & 0x12C] = 0x2E6F & 0xFFFF90AF;
                    byArray25[0xFFFFA03D & 0x40EF] = 0x116F & 0x44F;
                    byArray25[0x223F & 0x9AE] = 0x40FA & 0xB75;
                    byArray25[0x8AF & 0x417F] = 0x2CF5 & 0xFFFF9074;
                    byArray25[0x31 & 0x2232] = 0x1069 & 0x1FD;
                    byArray25[0x213B & 0x235] = 0x1573 & 0xFFFF826B;
                    byArray25[0xFFFFD232 & 0x203A] = 0xFFFF8056 & 0x54E6;
                    byArray25[0x183B & 0x42F7] = 0x375 & 0xFFFF907D;
                    byArray25[0x4135 & 0xFFFF8CB4] = 0x487B & 0x773;
                    byArray25[0xFFFFC535 & 0x2AB5] = 0xFFFFC869 & 0xFD;
                    byArray25[0x3F & 0x136] = 0x6F & 0x86F;
                    byArray25[0xB7 & 0x137] = 0x446E & 0x21EF;
                    byArray25[0x2178 & 0x143D] = 0x4033 & 0xFFFF90F1;
                    byArray25[0x2839 & 0x117B] = 0x50AF & 0xFFFF806F;
                    byArray25[0x503A & 0x8BE] = 0xFFFFB0FF & 0x404D;
                    byArray25[0x1A3F & 0x47B] = 0xC7 & 0x404B;
                    byArray25[0x43E & 0x503C] = 0x4141 & 0xC47;
                    byArray25[0x32FD & 0xFFFFCC3F] = 0x626E & 0x8EE;
                    byArray25[0x4ABF & 0x253E] = 0x6276 & 0x474;
                    byArray25[0x23F & 0x2CBF] = 0x2A79 & 0x1E9;
                    byArray25[0x42C3 & 0x2C50] = 0x5FD & 0x4D;
                    byArray25[0x4979 & 0xFFFFA6C3] = 0x12E3 & 0x2071;
                    byArray25[0x646 & 0x10C3] = 0x1ED & 0x186E;
                    byArray25[0x764B & 0xFFFF8053] = 0x1077 & 0x27F;
                    byArray25[0xFFFF806C & 0x1F45] = 0xFFFFA0E3 & 0x4871;
                    byArray25[0x16E7 & 0xFFFFA055] = 0x1773 & 0xFFFF80FA;
                    byArray25[0xFFFFE1C6 & 0x47] = 0x65 & 0x426D;
                    byArray25[0xAC7 & 0x3467] = 0x412F & 0x63F;
                    stringArray[0xFFFFCA06 & 0x201A] = new String(byArray25);
                    byte[] byArray26 = new byte[0xFFFFB149 & 0x2F9];
                    byArray26[0xFFFF840C & 0x70B1] = 0x149 & 0x404D;
                    byArray26[0xFFFF8A43 & 0x4415] = 0x2467 & 0x2F6;
                    byArray26[0xC0E & 0x2032] = 0x61 & 0x8A0;
                    byArray26[0x46B3 & 0x280F] = 0x10F9 & 0x679;
                    byArray26[0xFFFFED36 & 0x85] = 0x87F & 0xFFFF806F;
                    byArray26[0x482D & 0x485] = 0xFFFF88FD & 0x1075;
                    byArray26[0x146 & 0xFFFFE486] = 0x9B8 & 0x4264;
                    byArray26[0x84F & 0x71B7] = 0xFFFFF863 & 0x6B;
                    byArray26[0xFFFFACF8 & 0x308] = 0x361 & 0x3C61;
                    byArray26[0x494D & 9] = 0x40FF & 0x1C6E;
                    byArray26[0xFFFFE91A & 0x140A] = 0xFFFF80EE & 0x447E;
                    byArray26[0xA0F & 0xFFFF813B] = 0x1C6F & 0xFFFF82FF;
                    byArray26[0x1C & 0x120C] = 0x174 & 0xFFFFE87D;
                    byArray26[0x480F & 0xFFFF802D] = 0x22 & 0x21;
                    byArray26[0xFFFF829E & 0x4E] = 0xFFFFD973 & 0x7A;
                    byArray26[0x1D9F & 0xFFFF826F] = 0xF5 & 0x2565;
                    byArray26[0xFFFFA050 & 0x1E10] = 0xFFFFD073 & 0x673;
                    byArray26[0x53 & 0x5239] = 0x26F & 0x417F;
                    byArray26[0xFFFF815A & 0x50B2] = 0x646C & 0xAEE;
                    byArray26[0x209B & 0xFFFFC737] = 0x2676 & 0xFFFF88F6;
                    byArray26[0x4A14 & 0xFFFFA014] = 0x865 & 0x4475;
                    byArray26[0x2415 & 0xFFFF881D] = 0x38B8 & 0x421;
                    byArray26[0x17 & 0x7916] = 0xC74 & 0x20F7;
                    byArray26[0x617 & 0x20D7] = 0x31E8 & 0x26A;
                    byArray26[0x718 & 0x10F8] = 0x1B6D & 0xE9;
                    byArray26[0xAD9 & 0x401F] = 0x107B & 0x173;
                    byArray26[0xFFFFA03A & 0x5E] = 0x9A2 & 0x4035;
                    byArray26[0xFFFF841B & 0x2BF] = 0xFFFF806D & 0xC6F;
                    byArray26[0xFFFF809C & 0x195C] = 0x87F & 0x40E5;
                    byArray26[0x571D & 0x81F] = 0x73 & 0xFFFFE277;
                    byArray26[0x411E & 0x229E] = 0x3873 & 0xFFFF877B;
                    byArray26[0xA9F & 0xFFFF943F] = 0x4163 & 0x8E5;
                    byArray26[0x4462 & 0x30] = 0xF67 & 0xEF;
                    byArray26[0x21 & 0x5229] = 0x4465 & 0x12EF;
                    byArray26[0xFFFFB826 & 0x63A] = 0xFFFF8128 & 0x22A1;
                    byArray26[0x2023 & 0x41F3] = 0x96D & 0xFFFF947D;
                    byArray26[0x9AC & 0x2224] = 0xFFFFE8F5 & 0x1265;
                    byArray26[0x142F & 0x3A5] = 0x65A0 & 0x106E;
                    byArray26[0x827 & 0x3BE] = 0x26F & 0xFFFF816F;
                    byArray26[0x3C77 & 0xFFFF82AF] = 0xFFFFF0FE & 0x46E;
                    byArray26[0x6428 & 0xAC] = 0x40A2 & 0xFFFFA824;
                    byArray26[0x143F & 0xA9] = 0x73 & 0x177;
                    byArray26[0x216E & 0xFFFFC8AA] = 0x1069 & 0x4F9;
                    byArray26[0xFFFF84AB & 0x22B] = 0x4077 & 0xFFFFB274;
                    byArray26[0x12D & 0x3C] = 0xFFFF88E5 & 0x76D;
                    byArray26[0x416D & 0x2F] = 0x560 & 0x10A2;
                    byArray26[0xAE & 0xC6E] = 0x286F & 0x406F;
                    byArray26[0x6FF & 0xFFFFF92F] = 0xFFFF8673 & 0xFA;
                    byArray26[0x347A & 0xFFFFC834] = 0x25B1 & 0xFFFFC028;
                    byArray26[0xFFFF8831 & 0x7435] = 0xFFFFC948 & 0x307D;
                    byArray26[0xFFFFA232 & 0x40B7] = 0x179 & 0x2EE5;
                    byArray26[0x433 & 0x37] = 0x406F & 0xAE9;
                    byArray26[0xFFFF8936 & 0x23C] = 0xFFFF847A & 0x40FA;
                    byArray26[0x335 & 0xC7D] = 0x5069 & 0xFFFFA269;
                    byArray26[0x4176 & 0x36] = 0x77 & 0x1AFE;
                    byArray26[0x483F & 0x177] = 0x4377 & 0xCFB;
                    byArray26[0xFFFFF03A & 0xBB8] = 0x10AF & 0xFFFF8333;
                    byArray26[0xFFFF8839 & 0x177D] = 0x1177 & 0x3F;
                    byArray26[0x1BA & 0x4E3A] = 0xFFFF8C32 & 0x3A;
                    byArray26[0x483B & 0x223B] = 0xFFFF8B71 & 0x4B4;
                    byArray26[0x93C & 0x143F] = 0xFFFF8577 & 0x1836;
                    byArray26[0x23D & 0x493D] = 0x9A2 & 0x3460;
                    byArray26[0x27FE & 0x103F] = 0xA6F & 0x30FF;
                    byArray26[0x67F & 0x3F] = 0x276F & 0x406E;
                    byArray26[0x3360 & 0xFFFFCC40] = 0x6A1 & 0x2A;
                    byArray26[0xFFFFA8C1 & 0x1051] = 0xFFFF8277 & 0x78E4;
                    byArray26[0x44A & 0xFFFFC367] = 0x36B & 0xFFFFEC6D;
                    byArray26[0x6E43 & 0xFFFF80DF] = 0xFFFF817F & 0x4F3;
                    byArray26[0xFFFF8C44 & 0x40CE] = 0xFFFFA063 & 0x5B63;
                    byArray26[0xFFFFA1D7 & 0x104D] = 0xFFFFC0EF & 0x6F;
                    byArray26[0x2A56 & 0xFFFF85C6] = 0x73 & 0x22F2;
                    byArray26[0x20E7 & 0x4A47] = 0x2074 & 0x67;
                    byArray26[0xFFFFA1EC & 0x405A] = 0x21EE & 0x3F;
                    stringArray[0x360B & 0x67] = new String(byArray26);
                    String[] stringArray2 = stringArray;
                    if (n3 != 0) {
                        byte[] byArray27 = new byte[0xFFFF891F & 0x61E];
                        byArray27[0x448 & 0xFFFF9000] = 0x10C8 & 0x2B69;
                        byArray27[0x2403 & 0xFFFFC091] = 0x456F & 0x28FF;
                        byArray27[0x5093 & 0xFFFFA446] = 0xFFFF86F7 & 0x873;
                        byArray27[0xD03 & 0x20AB] = 0x275 & 0x1074;
                        byArray27[0x3094 & 0x484C] = 0xE6 & 0xFFFF9377;
                        byArray27[0x346D & 0xFFFFC205] = 0x4D6E & 0xFFFFB0EC;
                        byArray27[0xFFFF890E & 0xA6] = 0x19EF & 0x226F;
                        byArray27[0xFFFFA827 & 0xDF] = 0x3077 & 0xFFFF887F;
                        byArray27[0x28C & 0x47A] = 0x7830 & 0xFFFF8424;
                        byArray27[0x44F & 0x3909] = 0xFFFFC04D & 0xCD;
                        byArray27[0xFFFF802A & 0x340F] = 0xFFFF8661 & 0x40E9;
                        byArray27[0x90B & 0x103B] = 0x16D & 0xFFFF806C;
                        byArray27[0x1D & 0x544E] = 0x7F & 0x18F7;
                        byArray27[0x410F & 0x1C9D] = 0x1061 & 0xFFFFC161;
                        byArray27[0xFFFF800E & 0x502E] = 0x1873 & 0xFFFF867E;
                        byArray27[0x9F & 0x5E0F] = 0x1165 & 0x467;
                        byArray27[0x4A1D & 0x1190] = 0xA7 & 0x2028;
                        byArray27[0x253 & 0x8B9] = 0xFFFF9DF7 & 0x77;
                        byArray27[0xC32 & 0x4012] = 0x4E5 & 0x487B;
                        byArray27[0x15B & 0x5433] = 0x1073 & 0xFFFFA273;
                        byArray27[0xC9C & 0x7034] = 0x2A0 & 0x1C67;
                        byArray27[0xD9F & 0xFFFFE255] = 0x2474 & 0xFFFFD2E6;
                        byArray27[0x4996 & 0x2016] = 0x175 & 0xFFFFC46D;
                        byArray27[0x1057 & 0xFFFFC297] = 0x74 & 0x2FFE;
                        byArray27[0xFFFFA0BA & 0x258] = 0x406D & 0x22F5;
                        byArray27[0x101D & 0x4139] = 0x116B & 0x6863;
                        byArray27[0x15E & 0x6C3B] = 0x20F4 & 0x4275;
                        byArray27[0x589B & 0x37B] = 0x2A67 & 0x4575;
                        byArray27[0x1F & 0x1C] = 0x27C & 0xFFFFC864;
                        byArray27[0x701D & 0xE5D] = 0xFFFF812E & 0xCAF;
                        stringArray2[0x2305 & 0x401] = new String(byArray27);
                        byte[] byArray28 = new byte[0xFFFF977C & 0x404E];
                        byArray28[0xFFFF8050 & 0x42A0] = 0x2250 & 0x1470;
                        byArray28[0x2837 & 0x49] = 0x10EE & 0xFFFFCB6C;
                        byArray28[0xB3E & 2] = 0xFFFF806D & 0x2475;
                        byArray28[0x10F3 & 0x4003] = 0x861 & 0x2073;
                        byArray28[0x26 & 0xE1C] = 0x40F7 & 0x207B;
                        byArray28[0xD & 0xFFFFC287] = 0x4077 & 0x165;
                        byArray28[6 & 0x6E87] = 0x2A0 & 0xFFFF8428;
                        byArray28[0x587 & 0x1F] = 0xFFFF80F3 & 0x6073;
                        byArray28[0x988 & 0x2008] = 0xFFFF8073 & 0x31E3;
                        byArray28[0x4A0D & 0xFFFFB01B] = 0x161 & 0x40F1;
                        byArray28[0x171E & 0x280B] = 0x27E & 0x16F;
                        byArray28[0xFFFF810F & 0x4AB] = 0xFFFF8A60 & 0x1422;
                        byArray28[0x219C & 0xFFFF900C] = 0x137D & 0x479;
                        byArray28[0xFFFF825D & 0x498D] = 0x2EF & 0xFFFF906F;
                        byArray28[0x411E & 0x28E] = 0x18F5 & 0x2075;
                        byArray28[0x2C8F & 0xFFFF911F] = 0x72 & 0x2472;
                        byArray28[0x5114 & 0x2498] = 0xFFFF8260 & 0x1120;
                        byArray28[0x1415 & 0x91] = 0x2F3 & 0x877;
                        byArray28[0xFFFF841F & 0xA52] = 0x70E5 & 0xD75;
                        byArray28[0xFFFFA013 & 0x717] = 0x49F3 & 0xFFFFA07E;
                        byArray28[0xFFFF883C & 0x2017] = 0x276 & 0x6C77;
                        byArray28[0xFFFF9015 & 0x23D] = 0x67 & 0x1065;
                        byArray28[0xFFFF8816 & 0x601E] = 0x407A & 0x1F7;
                        byArray28[0xFFFF8037 & 0x4057] = 0xAA0 & 0x3020;
                        byArray28[0x119A & 0xFFFFA239] = 0xFFFFF06D & 0x52D;
                        byArray28[0x25B & 0xFFFFB019] = 0x721 & 0x30;
                        byArray28[0xFFFF801E & 0x445B] = 0xFFFF907B & 0x868;
                        byArray28[0x6A9B & 0xFFFF851B] = 0x16FE & 0x4074;
                        byArray28[0xFFFFD23E & 0x11C] = 0x77 & 0xFFFFC174;
                        byArray28[0xFFFFA01D & 0x99D] = 0xFE & 0x2471;
                        byArray28[0x401E & 0xDBE] = 0x6073 & 0x177;
                        byArray28[0x259F & 0xFFFF801F] = 0xFFFF90BA & 0x2A7B;
                        byArray28[0x1031 & 0x2028] = 0x73F & 0x482F;
                        byArray28[0x769 & 0xFFFF8031] = 0x52F & 0x70EF;
                        byArray28[0x2862 & 0xFFFFC433] = 0x467 & 0xFFFF8067;
                        byArray28[0x27 & 0xEB] = 0x169 & 0xFFFFE269;
                        byArray28[0xFFFFE064 & 0x2C] = 0xFFFF84F4 & 0x2074;
                        byArray28[0xCA5 & 0x12F] = 0xFFFF9168 & 0x28EA;
                        byArray28[0x66 & 0xFFFFAEB6] = 0xFFFF8877 & 0x4075;
                        byArray28[0x27 & 0xFFFFA227] = 0x2EA & 0x573;
                        byArray28[0xFFFF8028 & 0x2DAB] = 0x202E & 0xFFFF81EE;
                        byArray28[0xFFFFE439 & 0x122D] = 0x4A7B & 0x163;
                        byArray28[0x162E & 0x21BB] = 0x73EF & 0x86F;
                        byArray28[0xFFFFEC3B & 0x10AB] = 0x6F & 0x556D;
                        byArray28[0x402F & 0x242C] = 0x212F & 0x22F;
                        byArray28[0x602D & 0x1A3D] = 0x10C8 & 0x4869;
                        byArray28[0x42E & 0xFFFF88EE] = 0xFFFF88F1 & 0x261;
                        byArray28[0x502F & 0xAF] = 0x74E9 & 0x369;
                        byArray28[0x878 & 0xFFFFC337] = 0x227A & 0xFFFF887A;
                        byArray28[0x10F1 & 0x431] = 0xFFFFE16D & 0xE9;
                        byArray28[0x233 & 0x15B2] = 0xFFFFA37E & 0x877;
                        byArray28[0xFFFF94B7 & 0x973] = 0xFFFFA265 & 0x965;
                        byArray28[0x1336 & 0x20B4] = 0xFFFFB0EF & 0x402F;
                        byArray28[0xFFFFBE35 & 0xB5] = 0x2248 & 0xFFFFC0CB;
                        byArray28[0x1436 & 0xFFFFCB36] = 0x227F & 0x456F;
                        byArray28[0x3F & 0xFFFF8777] = 0xF3 & 0x87B;
                        byArray28[0x143A & 0x138] = 0x117C & 0x74;
                        byArray28[0x4979 & 0xFFFFA039] = 0xFFFF8867 & 0x147E;
                        byArray28[0x2BA & 0x2D3F] = 0xEF & 0x5A6C;
                        byArray28[0x4A3B & 0x113B] = 0x116F & 0xFFFFC47F;
                        byArray28[0xBC & 0xFFFFA13C] = 0x77 & 0x1C77;
                        byArray28[0x1BD & 0x183F] = 0xFFFF82ED & 0x504D;
                        byArray28[0x83E & 0x44BE] = 0xFFFF8065 & 0x21E3;
                        byArray28[0xFFFF8C3F & 0x7F] = 0x7D & 0x3EC;
                        byArray28[0x40 & 0xFFFFB451] = 0x4077 & 0x777;
                        byArray28[0x63 & 0x3C41] = 0x5271 & 0xFFFF89E5;
                        byArray28[0xFFFF914B & 0x442] = 0xFFFF8472 & 0xA72;
                        byArray28[0x9CF & 0xFFFFE643] = 0xFFFF8D75 & 0x2065;
                        byArray28[0x2054 & 0x4C6E] = 0x5053 & 0x27A;
                        byArray28[0x4065 & 0xA47] = 0xE5 & 0x206D;
                        byArray28[0xC46 & 0xFFFF8146] = 0xFFFF806D & 0x267D;
                        byArray28[0x1047 & 0xFFFFC847] = 0xFFFFA86F & 0x66F;
                        byArray28[0x4458 & 0xCA] = 0x476 & 0x2F6;
                        byArray28[0x24D & 0xFFFF8149] = 0x20E5 & 0x1865;
                        byArray28[0xFFFF80CB & 0x4A] = 0x2F6 & 0x5572;
                        byArray28[0x50CB & 0x2E6B] = 0x492F & 0x4AF;
                        stringArray2[0x2082 & 0x16] = new String(byArray28);
                    }
                    int n4 = 0xFFFF99B0 & 0x2443;
                    while (n4 < stringArray2.length) {
                        Object[] objectArray4 = new Object[0xFFFFA405 & 0x1811];
                        byte[] byArray29 = new byte[0x1F & 0x5371];
                        byArray29[0x1A09 & 0xFFFFA004] = 0x125F & 0xFFFFE17B;
                        byArray29[0x4489 & 0x241] = 0x11C4 & 0xA56;
                        byArray29[0x4A03 & 0x11BA] = 0xFFFF9069 & 0x446D;
                        byArray29[0xFFFF82B3 & 0x3803] = 0x47A & 0x72;
                        byArray29[0x4047 & 0x2804] = 0x267 & 0xFFFFF07D;
                        byArray29[0xFFFFFA97 & 0x46D] = 0x167 & 0x87B;
                        byArray29[0xFFFF80BE & 0x5247] = 0xA74 & 0xFFFFC175;
                        byArray29[0xFFFF967F & 0x107] = 0x454C & 0x4D;
                        byArray29[0xC18 & 0xFFFFC30C] = 0xFFFF896D & 0x665;
                        byArray29[0xB & 0x1AE9] = 0x1261 & 0x6865;
                        byArray29[0x72CE & 0x90A] = 0xFFFF82EF & 0x406B;
                        byArray29[0xFFFFACCF & 0x400B] = 0xE77 & 0x61F3;
                        byArray29[0xFFFF880E & 0x1D] = 0xD2F & 0x406E;
                        byArray29[0x42BD & 0xFFFF800D] = 0x12FC & 0xFFFF8577;
                        byArray29[0xFFFF811E & 0xC8E] = 0x46F & 0x38EF;
                        byArray29[0x516F & 0x209F] = 0x407F & 0x25D;
                        byArray29[0x4011 & 0xFFFF8116] = 0xFFFFA3B0 & 0x4C2C;
                        objectArray4[0xFFFF8210 & 0xA6] = new String(byArray29) + stringArray2[n4];
                        method.invoke(field.get(null), objectArray4);
                        ++n4;
                    }
                }
                if (n != 0) {
                    byte[] byArray30 = new byte[0x4C93 & 0x210];
                    byArray30[0x202 & 0x2430] = 0x10EA & 0x296F;
                    byArray30[0x1111 & 0x43] = 0xFFFFBA73 & 0x561;
                    byArray30[0x962 & 0x1206] = 0x3A76 & 0x47E;
                    byArray30[0xFFFF9607 & 0x2053] = 0xFFFFC26B & 0x861;
                    byArray30[0x1227 & 0x280C] = 0xFFFF882F & 0x1EE;
                    byArray30[0xFFFF8135 & 0x45] = 0x136E & 0x8ED;
                    byArray30[0xFFFFC3CE & 6] = 0xB71 & 0x6B;
                    byArray30[0x20B7 & 0xFFFFC407] = 0xFFFFBA6E & 0x6F;
                    byArray30[0xFFFFCA4C & 0x108] = 0x2077 & 0xFFFF8E67;
                    byArray30[0x400F & 0xFFFFBE29] = 0x53E & 0x506F;
                    byArray30[0x212B & 0x4CA] = 0x5A53 & 0x21D7;
                    byArray30[0x501B & 0x6B] = 0x1779 & 0x287D;
                    byArray30[0x78E & 0xFFFF885D] = 0x5477 & 0x2973;
                    byArray30[0x200D & 0x481F] = 0xFFFF84F4 & 0x227C;
                    byArray30[0x142E & 0x218E] = 0x20EF & 0xFFFF8875;
                    byArray30[0xA0F & 0x19F] = 0x406D & 0x106D;
                    clazz = Class.forName(new String(byArray30));
                    byte[] byArray31 = new byte[0xFFFF94B4 & 0x420C];
                    byArray31[0x2230 & 0x410E] = 0x187F & 0x3E5;
                    byArray31[0xFFFF8313 & 0x2041] = 0x10FC & 0x4479;
                    byArray31[0xFFFF8022 & 0x1C3] = 0x48EB & 0x2079;
                    byArray31[0x140B & 0xFFFF8A17] = 0x40F4 & 0xFFFF807D;
                    Class[] classArray5 = new Class[0xFFFFF179 & 0xC07];
                    classArray5[0x2061 & 0xB18] = Integer.TYPE;
                    Object[] objectArray5 = new Object[0xC43 & 0x3111];
                    objectArray5[0x5500 & 0x206D] = 0xFFFFFFFC & 0xFFFFFFFE;
                    clazz.getMethod(new String(byArray31), classArray5).invoke(clazz, objectArray5);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }
}

