/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Difficulty
 *  org.bukkit.World
 *  org.bukkit.World$Environment
 *  org.bukkit.WorldCreator
 *  org.bukkit.WorldType
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.arenas.rooms;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Difficulty;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.WorldType;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class RoomManager {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Player, Arena> rooms;
    private static final /* synthetic */ String[] lIIllllll;
    private static final /* synthetic */ int[] lIlIIIIII;
    private final /* synthetic */ HashMap<Player, Long> cooldown;

    private static boolean lllIIllIIl(int n) {
        return n == 0;
    }

    private static String lllIIlIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIIIIII[0], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lllIIllIII(int n) {
        return n != 0;
    }

    private static void lllIIlIIlI() {
        lIIllllll = new String[lIlIIIIII[14]];
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[1]] = RoomManager.lllIIIllII("XFVyLjbGW/o=", "mtJgv");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[2]] = RoomManager.lllIIIllII("HOzm6T2fj7r0n8mPDIO/IQ==", "WLXOw");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[0]] = RoomManager.lllIIIllII("JF+FOwOA0Wg=", "ijQVB");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[3]] = RoomManager.lllIIlIIII("MDcwJAA4MRMtDRchFykc", "TXtEy");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[4]] = RoomManager.lllIIlIIII("CxkJFTE=", "mxefT");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[5]] = RoomManager.lllIIlIIII("LwgTLjorAhcAJiU=", "BgqiH");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[6]] = RoomManager.lllIIIllII("rk2cTBwkUXo=", "eoyyz");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[7]] = RoomManager.lllIIlIIIl("bwbvMedxTaQwM/rgoPPO4bqzfzfWAJpC", "YpSHE");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[8]] = RoomManager.lllIIlIIIl("wLHe/nNCPHc=", "fbhvY");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[9]] = RoomManager.lllIIIllII("hU5qLJnL0Evl9uDPifLhGQ==", "SnoIB");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[10]] = RoomManager.lllIIIllII("UmS6toFmDfc=", "UplyM");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[11]] = RoomManager.lllIIIllII("nFrnfXgfgNyDkiWyT8GWOA==", "ztijF");
        RoomManager.lIIllllll[RoomManager.lIlIIIIII[12]] = RoomManager.lllIIIllII("4ML/VdONJBQ=", "lwblR");
    }

    public HashMap<Player, Arena> getRooms() {
        return this.rooms;
    }

    public RoomManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.cooldown = new HashMap();
        this.rooms = new HashMap();
    }

    public void unload() {
        Iterator<Arena> iterator = this.rooms.values().iterator();
        while (RoomManager.lllIIllIII(iterator.hasNext() ? 1 : 0)) {
            Arena arena = iterator.next();
            this.plugin.getArenaManager().unload(arena.getName());
            this.plugin.getArenaManager().delete(new File(arena.getName()));
            "".length();
            "".length();
            if ("   ".length() > "  ".length()) continue;
            return;
        }
    }

    private static boolean lllIIllIlI(int n, int n2) {
        return n < n2;
    }

    public HashMap<Player, Long> getCooldown() {
        return this.cooldown;
    }

    public void destroy(Player player) {
        if (RoomManager.lllIIllIII(this.rooms.containsKey(player) ? 1 : 0)) {
            Arena arena = this.rooms.get(player);
            if (!RoomManager.lllIIllIIl(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) || RoomManager.lllIIllIlI(arena.getPlayers().size(), lIlIIIIII[0])) {
                List list = Bukkit.getWorld((String)arena.getName()).getPlayers();
                Arena arena2 = arena;
                arena2.getClass();
                "".length();
                list.forEach(arena2::removePlayer);
                this.plugin.getArenaManager().unload(arena.getName());
                this.plugin.getArenaManager().delete(new File(arena.getName()));
                "".length();
            }
            this.rooms.remove(player);
            "".length();
        }
    }

    private static String lllIIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIIIIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIIIIII[0], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void copyWorld(String string, String string2) {
        this.plugin.getArenaManager().unload(string);
        this.plugin.getArenaManager().delete(new File(string));
        "".length();
        this.plugin.getArenaManager().copy(new File(this.plugin.getDataFolder(), String.valueOf(new StringBuilder().append(lIIllllll[lIlIIIIII[1]]).append(File.separator).append(string2))), new File(string));
        WorldCreator worldCreator = new WorldCreator(string);
        worldCreator.generator(this.plugin.getArenaManager().getChunkGenerator());
        "".length();
        worldCreator.generateStructures(lIlIIIIII[1]);
        "".length();
        worldCreator.environment(World.Environment.NORMAL);
        "".length();
        worldCreator.type(WorldType.FLAT);
        "".length();
        World world = worldCreator.createWorld();
        world.setPVP(lIlIIIIII[2]);
        world.setStorm(lIlIIIIII[1]);
        world.setAutoSave(lIlIIIIII[1]);
        world.setThundering(lIlIIIIII[1]);
        world.setGameRuleValue(lIIllllll[lIlIIIIII[2]], lIIllllll[lIlIIIIII[0]]);
        "".length();
        world.setGameRuleValue(lIIllllll[lIlIIIIII[3]], lIIllllll[lIlIIIIII[4]]);
        "".length();
        world.setGameRuleValue(lIIllllll[lIlIIIIII[5]], lIIllllll[lIlIIIIII[6]]);
        "".length();
        world.setGameRuleValue(lIIllllll[lIlIIIIII[7]], lIIllllll[lIlIIIIII[8]]);
        "".length();
        world.setGameRuleValue(lIIllllll[lIlIIIIII[9]], lIIllllll[lIlIIIIII[10]]);
        "".length();
        world.setGameRuleValue(lIIllllll[lIlIIIIII[11]], lIIllllll[lIlIIIIII[12]]);
        "".length();
        world.setDifficulty(Difficulty.EASY);
        world.setTime(6000L);
        world.setSpawnLocation(lIlIIIIII[1], lIlIIIIII[13], lIlIIIIII[1]);
        "".length();
        world.setTicksPerAnimalSpawns(lIlIIIIII[2]);
        world.setTicksPerMonsterSpawns(lIlIIIIII[2]);
        world.getWorldBorder().reset();
        world.getEntities().forEach(Entity::remove);
    }

    private static String lllIIlIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIIIIII[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIIIIII[1];
        while (RoomManager.lllIIllIlI(n3, n2)) {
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

    private static void lllIIlIlll() {
        lIlIIIIII = new int[15];
        RoomManager.lIlIIIIII[0] = "  ".length();
        RoomManager.lIlIIIIII[1] = (0xD2 ^ 0x96) & ~(0xF7 ^ 0xB3);
        RoomManager.lIlIIIIII[2] = " ".length();
        RoomManager.lIlIIIIII[3] = "   ".length();
        RoomManager.lIlIIIIII[4] = 0xE6 ^ 0x88 ^ (0x56 ^ 0x3C);
        RoomManager.lIlIIIIII[5] = 17 + 59 - 7 + 109 ^ 90 + 34 - 81 + 140;
        RoomManager.lIlIIIIII[6] = 0xB ^ 0xD;
        RoomManager.lIlIIIIII[7] = 81 + 123 - 108 + 49 ^ 65 + 90 - 65 + 60;
        RoomManager.lIlIIIIII[8] = 69 + 85 - 107 + 132 ^ 186 + 60 - 135 + 76;
        RoomManager.lIlIIIIII[9] = 0x90 ^ 0x99;
        RoomManager.lIlIIIIII[10] = 0x7B ^ 0x6C ^ (0x12 ^ 0xF);
        RoomManager.lIlIIIIII[11] = 0x2F ^ 0x16 ^ (0x25 ^ 0x17);
        RoomManager.lIlIIIIII[12] = 0x47 ^ 0x4B;
        RoomManager.lIlIIIIII[13] = (0x1A ^ 0x1C) + (0x15 ^ 0x39) - -(0xB9 ^ 0xBC) + (0x51 ^ 0xE);
        RoomManager.lIlIIIIII[14] = 0x92 ^ 0x9F;
    }

    static {
        RoomManager.lllIIlIlll();
        RoomManager.lllIIlIIlI();
    }
}

