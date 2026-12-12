/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.arenas;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.GameJoinEvent;
import com.axeelheaven.hskywars.api.events.GameLeaveEvent;
import com.axeelheaven.hskywars.api.events.GameSoloWinEvent;
import com.axeelheaven.hskywars.api.events.GameTeamWinEvent;
import com.axeelheaven.hskywars.arenas.ArenaSpawn;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaTask;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.ArenaVote;
import com.axeelheaven.hskywars.arenas.chests.ChestGame;
import com.axeelheaven.hskywars.arenas.events.MatchEvent;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.listeners.SpectatorListener;
import com.axeelheaven.hskywars.options.balloons.Balloon;
import com.axeelheaven.hskywars.options.balloons.BalloonLocation;
import com.axeelheaven.hskywars.options.cages.HCData;
import com.axeelheaven.hskywars.options.kits.Kit;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class Arena {
    private /* synthetic */ Sound cancelStartSound;
    private /* synthetic */ List<ArenaSpawn> spawnpoints;
    private /* synthetic */ Random random;
    private /* synthetic */ boolean whitelist;
    private /* synthetic */ ArenaTask arenaTask;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ FileConfiguration config;
    private /* synthetic */ List<Location> placedChest;
    private /* synthetic */ HashMap<Player, Long> invulnerable;
    private final /* synthetic */ String gameID;
    private /* synthetic */ List<String> whitelisted;
    private /* synthetic */ ArenaVote eventVote;
    private /* synthetic */ ArenaVote timeVote;
    private /* synthetic */ MatchEvent matchEvent;
    private /* synthetic */ int maxPlayers;
    private /* synthetic */ Location spectator;
    private /* synthetic */ boolean lobby;
    private /* synthetic */ int teamSize;
    private /* synthetic */ List<Player> players;
    private /* synthetic */ int minPlayers;
    private /* synthetic */ boolean started;
    private /* synthetic */ Sound joinSound;
    private /* synthetic */ boolean votes;
    private /* synthetic */ List<String> banned;
    private /* synthetic */ ArenaVote chestVotes;
    private /* synthetic */ Player mostWanted;
    private static final /* synthetic */ int[] lllIIIIIl;
    private /* synthetic */ int waitingTask;
    private /* synthetic */ List<Player> cached;
    private /* synthetic */ List<Player> spectators;
    private /* synthetic */ HashMap<Player, HashMap<String, ItemStack[]>> lastInventory;
    private /* synthetic */ ArenaState arenaState;
    private final /* synthetic */ String name;
    private /* synthetic */ HashMap<Integer, Team> arenaTeams;
    private /* synthetic */ boolean kits;
    private /* synthetic */ HashMap<Player, List<Entity>> mobFriends;
    private /* synthetic */ Player owner;
    private /* synthetic */ ArenaVote projectileVote;
    private /* synthetic */ Sound quitSound;
    private /* synthetic */ HashMap<UUID, HCData> cages;
    private static final /* synthetic */ String[] llIlIIIll;
    private /* synthetic */ Location waitting;
    private /* synthetic */ ArenaType arenaType;
    private /* synthetic */ HashMap<Location, ChestGame> arenaChests;
    private /* synthetic */ ArenaVote healthVote;

    private void clearLocs() {
        this.spawnpoints.forEach(arenaSpawn -> {
            Location location = arenaSpawn.getLocation().clone().add(0.0, -1.0, 0.0);
            if (Arena.lIlIllIIIlI(location.getBlock().getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                location.getBlock().setType(XMaterial.AIR.parseMaterial());
            }
        });
    }

    private static void lIlIIlIIIIl() {
        llIlIIIll = new String[lllIIIIIl[123]];
        Arena.llIlIIIll[Arena.lllIIIIIl[2]] = Arena.lIIlllIIIII("FyZ+", "DqSqW");
        Arena.llIlIIIll[Arena.lllIIIIIl[3]] = Arena.lIIlllIIIIl("pXJUSUP2qFk=", "aBpzb");
        Arena.llIlIIIll[Arena.lllIIIIIl[1]] = Arena.lIIlllIIIII("", "NhyXt");
        Arena.llIlIIIll[Arena.lllIIIIIl[5]] = Arena.lIIlllIIIll("TJnxngDV3hjHpM6KBgWwMtcK3XFle/zv", "uzxfR");
        Arena.llIlIIIll[Arena.lllIIIIIl[6]] = Arena.lIIlllIIIII("eFIHMgp6EAo2F3oRHTYYLhcLfQ==", "ZroSy");
        Arena.llIlIIIll[Arena.lllIIIIIl[7]] = Arena.lIIlllIIIII("JT0WIl4=", "wrYos");
        Arena.llIlIIIll[Arena.lllIIIIIl[8]] = Arena.lIIlllIIIIl("tzLY/Nzza+E=", "VAyxE");
        Arena.llIlIIIll[Arena.lllIIIIIl[9]] = Arena.lIIlllIIIll("mSe4pRNB/yk=", "kWKAu");
        Arena.llIlIIIll[Arena.lllIIIIIl[0]] = Arena.lIIlllIIIII("FAQiCxU=", "WLgXA");
        Arena.llIlIIIll[Arena.lllIIIIIl[10]] = Arena.lIIlllIIIII("PCEaMA==", "hhWuu");
        Arena.llIlIIIll[Arena.lllIIIIIl[4]] = Arena.lIIlllIIIIl("Aoi7Z+khh5w5IB9Ts0eG2Y0FuzoALGf/", "GrmwC");
        Arena.llIlIIIll[Arena.lllIIIIIl[11]] = Arena.lIIlllIIIll("P3WL2kLCqFs=", "XgPmO");
        Arena.llIlIIIll[Arena.lllIIIIIl[12]] = Arena.lIIlllIIIIl("lYVXMkoTivRBXuoccIDG/U+2MpdNlzNh", "pikkf");
        Arena.llIlIIIll[Arena.lllIIIIIl[13]] = Arena.lIIlllIIIII("FDg4KCoHPj4uKg==", "Djwbo");
        Arena.llIlIIIll[Arena.lllIIIIIl[14]] = Arena.lIIlllIIIII("EgAHBTwaET4SJgIAEko5BAoLASoCDA0B", "veadI");
        Arena.llIlIIIll[Arena.lllIIIIIl[15]] = Arena.lIIlllIIIll("t4lRcZhTuXQ=", "oFxYN");
        Arena.llIlIIIll[Arena.lllIIIIIl[16]] = Arena.lIIlllIIIII("CScyCjwBNgsdJhknJ0UsGyc6Hw==", "mBTkI");
        Arena.llIlIIIll[Arena.lllIIIIIl[17]] = Arena.lIIlllIIIII("ARtC", "RLovK");
        Arena.llIlIIIll[Arena.lllIIIIIl[18]] = Arena.lIIlllIIIII("Xg==", "nFoMv");
        Arena.llIlIIIll[Arena.lllIIIIIl[19]] = Arena.lIIlllIIIIl("MvuPTxSwfDA=", "PQixj");
        Arena.llIlIIIll[Arena.lllIIIIIl[20]] = Arena.lIIlllIIIll("hpRm9LgC/UQzkUpdpaCAM9S+WDFNR+yP", "ZMGPg");
        Arena.llIlIIIll[Arena.lllIIIIIl[21]] = Arena.lIIlllIIIIl("t5mVnRMK8owk+7T0YMoLxQXGWYmbI7x/", "JdvQp");
        Arena.llIlIIIll[Arena.lllIIIIIl[22]] = Arena.lIIlllIIIII("NBkUNi40KRI9PjMfDz85aRwOMSQ=", "GvaXJ");
        Arena.llIlIIIll[Arena.lllIIIIIl[23]] = Arena.lIIlllIIIII("KxYlNAsrJiM/GywQPj0cdhM/MwE=", "XyPZo");
        Arena.llIlIIIll[Arena.lllIIIIIl[24]] = Arena.lIIlllIIIIl("ZvMYKxMbzHPoHnpXPa1bbkFBqcxuPCpku3G6LrZ9UJY=", "VYEPs");
        Arena.llIlIIIll[Arena.lllIIIIIl[25]] = Arena.lIIlllIIIII("HwE7LRYfMT0mBhgHICQBQg0vLREJAhEwBg0cOg==", "lnNCr");
        Arena.llIlIIIll[Arena.lllIIIIIl[26]] = Arena.lIIlllIIIIl("Vse2NNjWu3TyOMoRsRI75baFoRe2UkXW", "hvitm");
        Arena.llIlIIIll[Arena.lllIIIIIl[27]] = Arena.lIIlllIIIII("dg==", "VNgId");
        Arena.llIlIIIll[Arena.lllIIIIIl[28]] = Arena.lIIlllIIIIl("eSLIuA708yqzqNPGZETmdt/pHlgMPEF1", "nVPLF");
        Arena.llIlIIIll[Arena.lllIIIIIl[29]] = Arena.lIIlllIIIII("JgAYNg47Ah9sCzoHDjs=", "UelBg");
        Arena.llIlIIIll[Arena.lllIIIIIl[30]] = Arena.lIIlllIIIIl("wzUjDnAZEwRuzXZpXlXj1Qccr13dNYTZ", "cAVCm");
        Arena.llIlIIIll[Arena.lllIIIIIl[31]] = Arena.lIIlllIIIIl("12SLRBjdMTbwVVWm3xCGaAUH3klAQgIc", "pwoCM");
        Arena.llIlIIIll[Arena.lllIIIIIl[32]] = Arena.lIIlllIIIIl("31/R+wOUDrF6DveBLyKrjQ==", "pTcbU");
        Arena.llIlIIIll[Arena.lllIIIIIl[33]] = Arena.lIIlllIIIII("JgYSGiA7BBVAIjwXFQ==", "UcfnI");
        Arena.llIlIIIll[Arena.lllIIIIIl[34]] = Arena.lIIlllIIIIl("o5tXXI+O8VjojjmX250rjA9imAPLxC+0", "FEmCG");
        Arena.llIlIIIll[Arena.lllIIIIIl[35]] = Arena.lIIlllIIIII("FzU1Gz8KNzJBNxY1Lw4JECkxCg==", "dPAoV");
        Arena.llIlIIIll[Arena.lllIIIIIl[36]] = Arena.lIIlllIIIIl("8YhEoKuBtS70uonGy2Jf68LU+swwFC3y", "aIwbe");
        Arena.llIlIIIll[Arena.lllIIIIIl[37]] = Arena.lIIlllIIIII("CiIpOiw=", "Ijlix");
        Arena.llIlIIIll[Arena.lllIIIIIl[38]] = Arena.lIIlllIIIIl("MLvNQHuAVKTGc39pWMiDv+rRGj2XA+vC", "JpfWs");
        Arena.llIlIIIll[Arena.lllIIIIIl[39]] = Arena.lIIlllIIIII("EhkLHA==", "FPFYf");
        Arena.llIlIIIll[Arena.lllIIIIIl[40]] = Arena.lIIlllIIIIl("pfeMUMc5Ycw9La2Eso7amQiSLrKGcFEI", "NShdC");
        Arena.llIlIIIll[Arena.lllIIIIIl[41]] = Arena.lIIlllIIIIl("ACWBLnGVIss=", "LDhao");
        Arena.llIlIIIll[Arena.lllIIIIIl[42]] = Arena.lIIlllIIIII("ByMy", "CBKtG");
        Arena.llIlIIIll[Arena.lllIIIIIl[43]] = Arena.lIIlllIIIII("Pg0oHwU=", "pdOwq");
        Arena.llIlIIIll[Arena.lllIIIIIl[44]] = Arena.lIIlllIIIIl("BFS/E1nIKtE=", "TtLgi");
        Arena.llIlIIIll[Arena.lllIIIIIl[45]] = Arena.lIIlllIIIII("DSsVLwIFOiw4GB0rAGAfDC8fOh8=", "iNsNw");
        Arena.llIlIIIll[Arena.lllIIIIIl[46]] = Arena.lIIlllIIIIl("98MoNhiyRXyb9lAd9MFGtA==", "rYigt");
        Arena.llIlIIIll[Arena.lllIIIIIl[47]] = Arena.lIIlllIIIII("GDUACgk6", "VZrgh");
        Arena.llIlIIIll[Arena.lllIIIIIl[48]] = Arena.lIIlllIIIII("AgUTDScj", "FjfoK");
        Arena.llIlIIIll[Arena.lllIIIIIl[49]] = Arena.lIIlllIIIII("NyMYIhQkJR4kFA==", "gqWhQ");
        Arena.llIlIIIll[Arena.lllIIIIIl[50]] = Arena.lIIlllIIIll("V2g1nnEJXKFB/rw0zIgZT6uUcER2R3gQPxsIUj9fVhE=", "fqWYn");
        Arena.llIlIIIll[Arena.lllIIIIIl[51]] = Arena.lIIlllIIIIl("uWVIF+Ogeog=", "XZnow");
        Arena.llIlIIIll[Arena.lllIIIIIl[52]] = Arena.lIIlllIIIII("HxwINSw7FjszKj0W", "QsXGC");
        Arena.llIlIIIll[Arena.lllIIIIIl[53]] = Arena.lIIlllIIIII("MCI8Cg4GMzoD", "uZLfa");
        Arena.llIlIIIll[Arena.lllIIIIIl[54]] = Arena.lIIlllIIIll("0/3I4/sfVwmuu6IxuRmzww==", "PYayL");
        Arena.llIlIIIll[Arena.lllIIIIIl[55]] = Arena.lIIlllIIIII("HBgCARIK", "YNGOF");
        Arena.llIlIIIll[Arena.lllIIIIIl[56]] = Arena.lIIlllIIIII("IScHKA0pNj4/FzEnEmcdMycPPQ==", "EBaIx");
        Arena.llIlIIIll[Arena.lllIIIIIl[57]] = Arena.lIIlllIIIll("GRPrapc0Yww=", "kWVBd");
        Arena.llIlIIIll[Arena.lllIIIIIl[58]] = Arena.lIIlllIIIII("IxYFOCIwGRo/", "bxsQN");
        Arena.llIlIIIll[Arena.lllIIIIIl[59]] = Arena.lIIlllIIIII("JDUnLC83Jjwt", "eGUCX");
        Arena.llIlIIIll[Arena.lllIIIIIl[60]] = Arena.lIIlllIIIIl("/+90oZ/zA30=", "nibrb");
        Arena.llIlIIIll[Arena.lllIIIIIl[61]] = Arena.lIIlllIIIII("BzgZMQ8i", "PQmYj");
        Arena.llIlIIIll[Arena.lllIIIIIl[62]] = Arena.lIIlllIIIII("NwUj", "ckWyp");
        Arena.llIlIIIll[Arena.lllIIIIIl[63]] = Arena.lIIlllIIIll("dM2J0wgAxVU=", "CsRrr");
        Arena.llIlIIIll[Arena.lllIIIIIl[64]] = Arena.lIIlllIIIll("7GzUY0uWQ20p/otZK6vj5m7Npx/xbkQE", "bMKuT");
        Arena.llIlIIIll[Arena.lllIIIIIl[65]] = Arena.lIIlllIIIll("ZILD0x3EaXragt7jm5sQRhxvP7mLVNua5oBWe54ENQN4mfgI+9QXBQ==", "LlNAF");
        Arena.llIlIIIll[Arena.lllIIIIIl[66]] = Arena.lIIlllIIIll("iZgJR105ItAwk95I/sNMFRdnKitVf4EtWQu7A/A6c4uBMaPIIWXvtA==", "hrEzH");
        Arena.llIlIIIll[Arena.lllIIIIIl[67]] = Arena.lIIlllIIIIl("KfLYNXdOWQcVGaj6+APZkZuj6cxJGYSf5ZWq1aYNfHvw0rmPLNcfjA==", "ieyni");
        Arena.llIlIIIll[Arena.lllIIIIIl[68]] = Arena.lIIlllIIIll("j7gjAcv5xAfL8rjAHOTSM8yqtAiomOssu18aQs22U2Capz8SsHLH8A==", "oQObq");
        Arena.llIlIIIll[Arena.lllIIIIIl[69]] = Arena.lIIlllIIIll("XIwvEOD/uEszBkVDAbdH1LD+cmbYcukdT/exUHRiB/I=", "gFPpH");
        Arena.llIlIIIll[Arena.lllIIIIIl[70]] = Arena.lIIlllIIIIl("l273rpe1O28/vsfdOCcZOhZ8WrmxtRkCXOHmwzpHSF0=", "mbDWW");
        Arena.llIlIIIll[Arena.lllIIIIIl[71]] = Arena.lIIlllIIIII("Bg0QEBgICAEsHwIW", "mddOk");
        Arena.llIlIIIll[Arena.lllIIIIIl[72]] = Arena.lIIlllIIIIl("tPmFkQtnc2SzvhrzTlWSsQ==", "oXdvD");
        Arena.llIlIIIll[Arena.lllIIIIIl[73]] = Arena.lIIlllIIIll("kFdW+m4rE3LCVpSNfJEVgw==", "nlrEQ");
        Arena.llIlIIIll[Arena.lllIIIIIl[74]] = Arena.lIIlllIIIll("RkUDjnHyceU=", "HceNo");
        Arena.llIlIIIll[Arena.lllIIIIIl[75]] = Arena.lIIlllIIIII("Ni88Az4xKzscCCwpPEYSNi89HAgsKRAOFC4i", "BNOha");
        Arena.llIlIIIll[Arena.lllIIIIIl[76]] = Arena.lIIlllIIIll("+Ayx3fkue+6XEWV1Luic99D84LEfeCorsVyVbD6SwmA=", "PfkjM");
        Arena.llIlIIIll[Arena.lllIIIIIl[77]] = Arena.lIIlllIIIll("fUwQ+euM0N8=", "peAHE");
        Arena.llIlIIIll[Arena.lllIIIIIl[78]] = Arena.lIIlllIIIll("gqiEjLv9aphsvm+KyKvfGaenaBsR9crP", "cDrHE");
        Arena.llIlIIIll[Arena.lllIIIIIl[79]] = Arena.lIIlllIIIll("XvniOzXOnZlIfzVb9ll2dQ==", "jfAry");
        Arena.llIlIIIll[Arena.lllIIIIIl[80]] = Arena.lIIlllIIIIl("X/gihN8yuHBdYyXW09uP3w==", "TglId");
        Arena.llIlIIIll[Arena.lllIIIIIl[81]] = Arena.lIIlllIIIIl("TNlp7jz7kB0=", "gqJDE");
        Arena.llIlIIIll[Arena.lllIIIIIl[82]] = Arena.lIIlllIIIIl("E+Er82edeYY=", "haLgj");
        Arena.llIlIIIll[Arena.lllIIIIIl[83]] = Arena.lIIlllIIIIl("aO3WROToplb2kCizxTPnrJlmsG/TGqfK", "tGqAn");
        Arena.llIlIIIll[Arena.lllIIIIIl[84]] = Arena.lIIlllIIIIl("mpfGGN7/bQNAkhZlPprg0jE8UPDM5VkM", "VzCpX");
        Arena.llIlIIIll[Arena.lllIIIIIl[85]] = Arena.lIIlllIIIll("jhgdOetGq+oIIyo5PbwRXs1mRLj0zitX", "Ucpup");
        Arena.llIlIIIll[Arena.lllIIIIIl[86]] = Arena.lIIlllIIIll("S8NEy2tsjPRu7P0t8q0SZpPD8VqGoylN", "pUmlP");
        Arena.llIlIIIll[Arena.lllIIIIIl[87]] = Arena.lIIlllIIIIl("LXITa2+8/yV8fqkY3xzOdw==", "kjhAI");
        Arena.llIlIIIll[Arena.lllIIIIIl[88]] = Arena.lIIlllIIIII("CwwaOAgWDh1iFxcdCz8=", "xinLa");
        Arena.llIlIIIll[Arena.lllIIIIIl[89]] = Arena.lIIlllIIIII("JyYSMiE6JBVoIz03FQ==", "TCfFH");
        Arena.llIlIIIll[Arena.lllIIIIIl[90]] = Arena.lIIlllIIIIl("W4iADo/0WKuTTTm7WaOVmgQ3sKH6Cjri", "hCUlI");
        Arena.llIlIIIll[Arena.lllIIIIIl[91]] = Arena.lIIlllIIIIl("Z3H7U3e6668u4OgCyvDbLtpqXe9XwIcc", "buRBS");
        Arena.llIlIIIll[Arena.lllIIIIIl[92]] = Arena.lIIlllIIIIl("4foYJ0OLrVQ86Wz4Z4c8v7DJF2MPpd+z", "toZXB");
        Arena.llIlIIIll[Arena.lllIIIIIl[93]] = Arena.lIIlllIIIIl("LrSZNaSv8Ke1giFQnYdtUXJfoECyCczl", "eBkqd");
        Arena.llIlIIIll[Arena.lllIIIIIl[94]] = Arena.lIIlllIIIll("pmFP0pRtQ/jEpAAOcf+ny1Iy3M/xNa8G", "BlNXZ");
        Arena.llIlIIIll[Arena.lllIIIIIl[95]] = Arena.lIIlllIIIIl("jGWxa6FhIfaMDBXMgmjYBKUk4fFh9xn+", "KwhsU");
        Arena.llIlIIIll[Arena.lllIIIIIl[96]] = Arena.lIIlllIIIll("pqrN5Ey7LHKQChGgWRFSpIrRAkKhskeUZUIeJnauSaU=", "jrkFB");
        Arena.llIlIIIll[Arena.lllIIIIIl[97]] = Arena.lIIlllIIIll("h2k8sorX4tw7QBJell+1WW1wHUDppd5i", "tmvqY");
        Arena.llIlIIIll[Arena.lllIIIIIl[98]] = Arena.lIIlllIIIll("xEYWLVCPKBA=", "IZPti");
        Arena.llIlIIIll[Arena.lllIIIIIl[99]] = Arena.lIIlllIIIll("ZqpVlnt91kU=", "OuRbC");
        Arena.llIlIIIll[Arena.lllIIIIIl[100]] = Arena.lIIlllIIIIl("A7HGVjwnT/Q=", "PeiaU");
        Arena.llIlIIIll[Arena.lllIIIIIl[101]] = Arena.lIIlllIIIll("1Ze5VbV+R7ydAA3M3Qz46Q==", "zgQWn");
        Arena.llIlIIIll[Arena.lllIIIIIl[102]] = Arena.lIIlllIIIll("hVAYcLha8s0=", "HUyrh");
        Arena.llIlIIIll[Arena.lllIIIIIl[103]] = Arena.lIIlllIIIIl("z5oJvkCyjowdkSyZVMMi5h14nOr2UFm6", "FjcPn");
        Arena.llIlIIIll[Arena.lllIIIIIl[104]] = Arena.lIIlllIIIII("cBYKPx0lFgoqNzwIDjcNPhdR", "LdoNh");
        Arena.llIlIIIll[Arena.lllIIIIIl[105]] = Arena.lIIlllIIIII("JgYRBzYsBhFaNCoNARE7FBAWFSU/", "KcbtW");
        Arena.llIlIIIll[Arena.lllIIIIIl[106]] = Arena.lIIlllIIIII("ZTYtNhgwNi0jMikoKT4IKzd2", "YDHGm");
        Arena.llIlIIIll[Arena.lllIIIIIl[107]] = Arena.lIIlllIIIIl("4zYfxGIO8sND+zi0zQKtbPvFhZoHmaxL", "eDfwI");
        Arena.llIlIIIll[Arena.lllIIIIIl[108]] = Arena.lIIlllIIIll("gu2Sf+iREHbgxGeLN4VZYg==", "ozUdE");
        Arena.llIlIIIll[Arena.lllIIIIIl[109]] = Arena.lIIlllIIIIl("+k+AEzfqjWjmpBo/+8bvjCgNEbzWAjKE", "ZbeoI");
        Arena.llIlIIIll[Arena.lllIIIIIl[110]] = Arena.lIIlllIIIII("BRYGNxQPFgZqBhwSBzAqBhwqIgAEHw==", "hsuDu");
        Arena.llIlIIIll[Arena.lllIIIIIl[111]] = Arena.lIIlllIIIIl("JZYURIXWldiLDN0NdKowzQ==", "IvChE");
        Arena.llIlIIIll[Arena.lllIIIIIl[112]] = Arena.lIIlllIIIIl("9ljyI8fMsre3RbANDzJ13SxJijVVlfAD", "nAlKU");
        Arena.llIlIIIll[Arena.lllIIIIIl[113]] = Arena.lIIlllIIIIl("Uhnc0zV7dPUfHhMrh3kYVQ==", "dQrrH");
        Arena.llIlIIIll[Arena.lllIIIIIl[114]] = Arena.lIIlllIIIII("WxwLGARZ", "grjua");
        Arena.llIlIIIll[Arena.lllIIIIIl[115]] = Arena.lIIlllIIIIl("d1zSzJp4J/A=", "LgVPD");
        Arena.llIlIIIll[Arena.lllIIIIIl[116]] = Arena.lIIlllIIIIl("QmHrReOV+4QVYCMHDqmdZXJkL8po+uvw", "vXEAX");
        Arena.llIlIIIll[Arena.lllIIIIIl[117]] = Arena.lIIlllIIIll("P7Syj8ky5iFrq5AGKySalP9ZM1Lg1qFU", "dluel");
        Arena.llIlIIIll[Arena.lllIIIIIl[118]] = Arena.lIIlllIIIII("Xy0lIA1d", "cCDMh");
        Arena.llIlIIIll[Arena.lllIIIIIl[119]] = Arena.lIIlllIIIll("R3q0/+XJLi4nKZCxvDwK2h05zIimIomt5Npw2UAL3pA=", "PbuyY");
        Arena.llIlIIIll[Arena.lllIIIIIl[120]] = Arena.lIIlllIIIIl("6lKowbZZyCs=", "idEIj");
        Arena.llIlIIIll[Arena.lllIIIIIl[121]] = Arena.lIIlllIIIII("BTQDGQYPNANEEw0wHUQNBzge", "hQpjg");
        Arena.llIlIIIll[Arena.lllIIIIIl[122]] = Arena.lIIlllIIIll("tz1EeNuzf7c=", "MFzVm");
    }

    public void checkWin(Player player) {
        if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
            if (Arena.lIlIllIllIl(this.getAliveTeams().size(), lllIIIIIl[3])) {
                HData hData;
                this.setArenaState(ArenaState.END);
                if (Arena.lIlIllIlllI(this.getAliveTeams().size())) {
                    hData = this.plugin.getGameManager().getData(player);
                    this.plugin.getServer().getPluginManager().callEvent((Event)new GameTeamWinEvent((Team)hData.getObject(DataType.TEAM), this));
                }
                if (Arena.lIlIlIllllI(this.getAliveTeams().isEmpty() ? 1 : 0)) {
                    hData = this.plugin.getGameManager().getData(player);
                    this.plugin.getServer().getPluginManager().callEvent((Event)new GameTeamWinEvent((Team)hData.getObject(DataType.TEAM), this));
                    "".length();
                    if (((0x3B ^ 0x71) & ~(0x58 ^ 0x12)) < 0) {
                        return;
                    }
                } else {
                    this.plugin.getServer().getPluginManager().callEvent((Event)new GameTeamWinEvent(this.getAliveTeams().get(lllIIIIIl[2]), this));
                    "".length();
                    if ("   ".length() <= 0) {
                        return;
                    }
                }
            }
        } else if (Arena.lIlIllIllIl(this.players.size(), lllIIIIIl[3])) {
            this.setArenaState(ArenaState.END);
            if (Arena.lIlIllIlllI(this.players.size())) {
                this.plugin.getServer().getPluginManager().callEvent((Event)new GameSoloWinEvent(player, this));
            }
            if (Arena.lIlIlIllllI(this.players.isEmpty() ? 1 : 0)) {
                this.plugin.getServer().getPluginManager().callEvent((Event)new GameSoloWinEvent(player, this));
                "".length();
                if ("   ".length() <= 0) {
                    return;
                }
            } else {
                this.plugin.getServer().getPluginManager().callEvent((Event)new GameSoloWinEvent(this.players.get(lllIIIIIl[2]), this));
            }
        }
    }

    private static boolean lIlIllIIlIl(int n, int n2) {
        return n >= n2;
    }

    public Location getSpectator() {
        return this.spectator;
    }

    public ArenaVote getEventVote() {
        return this.eventVote;
    }

    public Player getMostWanted() {
        return this.mostWanted;
    }

    public Arena(HSkyWars hSkyWars, Player player, Arena arena) {
        String string;
        this.minPlayers = lllIIIIIl[0];
        this.arenaType = ArenaType.SOLO;
        this.teamSize = lllIIIIIl[1];
        this.lobby = lllIIIIIl[2];
        this.votes = lllIIIIIl[3];
        this.kits = lllIIIIIl[3];
        this.whitelist = lllIIIIIl[3];
        this.plugin = hSkyWars;
        this.config = arena.getConfig();
        this.owner = player;
        this.name = String.valueOf(new StringBuilder().append(arena.getName()).append(hSkyWars.getRoomManager().getRooms().size()));
        hSkyWars.getUtil().console(String.valueOf(new StringBuilder().append(llIlIIIll[lllIIIIIl[5]]).append(this.name).append(llIlIIIll[lllIIIIIl[6]])));
        StringBuilder stringBuilder = new StringBuilder().append(llIlIIIll[lllIIIIIl[7]]);
        if (Arena.lIlIlIlllIl(hSkyWars.getRoomManager().getRooms().size(), lllIIIIIl[4])) {
            string = llIlIIIll[lllIIIIIl[8]];
            "".length();
            if (" ".length() == 0) {
                throw null;
            }
        } else {
            string = llIlIIIll[lllIIIIIl[9]];
        }
        this.gameID = String.valueOf(stringBuilder.append(string).append(hSkyWars.getRoomManager().getRooms().size()));
        this.loadSounds();
    }

    public void setWhitelist(boolean bl) {
        this.whitelist = bl;
    }

    public List<String> getBanned() {
        return this.banned;
    }

    public boolean isArenaState(ArenaState arenaState) {
        return this.arenaState.equals((Object)arenaState);
    }

    private static boolean lIlIlIlllIl(int n, int n2) {
        return n < n2;
    }

    private static boolean lIlIllIlllI(int n) {
        return n <= 0;
    }

    public void setKits(boolean bl) {
        this.kits = bl;
    }

    private static boolean lIlIlIlllll(Object object) {
        return object != null;
    }

    public ArenaVote getTimeVote() {
        return this.timeVote;
    }

    public void setTeamSize(int n) {
        this.teamSize = n;
    }

    public List<String> getWhitelisted() {
        return this.whitelisted;
    }

    public FileConfiguration getConfig() {
        return this.config;
    }

    public Location getWaitting() {
        return this.waitting;
    }

    public Arena(HSkyWars hSkyWars, String string) {
        String string2;
        this.minPlayers = lllIIIIIl[0];
        this.arenaType = ArenaType.SOLO;
        this.teamSize = lllIIIIIl[1];
        this.lobby = lllIIIIIl[2];
        this.votes = lllIIIIIl[3];
        this.kits = lllIIIIIl[3];
        this.whitelist = lllIIIIIl[3];
        this.name = string;
        this.plugin = hSkyWars;
        this.spawnpoints = new ArrayList<ArenaSpawn>();
        this.players = new ArrayList<Player>();
        this.arenaState = ArenaState.LOADING;
        this.chestVotes = new ArenaVote(this, llIlIIIll[lllIIIIIl[0]], this.plugin.getChestManager().getDefaultChest().getName());
        this.timeVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[10]], this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[4]]));
        this.healthVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[11]], this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[12]]));
        this.projectileVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[13]], this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[14]]));
        this.eventVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[15]], this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[16]]));
        StringBuilder stringBuilder = new StringBuilder().append(llIlIIIll[lllIIIIIl[17]]);
        if (Arena.lIlIlIlllIl(hSkyWars.getArenaManager().getArenas().size(), lllIIIIIl[4])) {
            string2 = llIlIIIll[lllIIIIIl[18]];
            "".length();
            if ((0x22 ^ 0x7A ^ (0x2E ^ 0x72)) <= 0) {
                throw null;
            }
        } else {
            string2 = llIlIIIll[lllIIIIIl[19]];
        }
        this.gameID = String.valueOf(stringBuilder.append(string2).append(hSkyWars.getArenaManager().getArenas().size()));
        this.loadSounds();
    }

    public void setArenaType(ArenaType arenaType) {
        this.arenaType = arenaType;
    }

    public List<Team> getAliveTeams() {
        ArrayList<Team> arrayList = new ArrayList<Team>();
        Iterator<Team> iterator = this.arenaTeams.values().iterator();
        while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
            Team team = iterator.next();
            if (Arena.lIlIlllIlIl(team.getPlayers().size())) {
                arrayList.add(team);
                "".length();
            }
            "".length();
            if ("  ".length() == "  ".length()) continue;
            return null;
        }
        return arrayList;
    }

    public List<Player> getSpectators() {
        return this.spectators;
    }

    public Arena(HSkyWars hSkyWars, String string, FileConfiguration fileConfiguration) {
        String string2;
        this.minPlayers = lllIIIIIl[0];
        this.arenaType = ArenaType.SOLO;
        this.teamSize = lllIIIIIl[1];
        this.lobby = lllIIIIIl[2];
        this.votes = lllIIIIIl[3];
        this.kits = lllIIIIIl[3];
        this.whitelist = lllIIIIIl[3];
        this.name = string;
        this.plugin = hSkyWars;
        this.config = fileConfiguration;
        StringBuilder stringBuilder = new StringBuilder().append(llIlIIIll[lllIIIIIl[2]]);
        if (Arena.lIlIlIlllIl(hSkyWars.getArenaManager().getArenas().size() + lllIIIIIl[3], lllIIIIIl[4])) {
            string2 = llIlIIIll[lllIIIIIl[3]];
            "".length();
            if ("   ".length() <= -" ".length()) {
                throw null;
            }
        } else {
            string2 = llIlIIIll[lllIIIIIl[1]];
        }
        this.gameID = String.valueOf(stringBuilder.append(string2).append(hSkyWars.getArenaManager().getArenas().size() + lllIIIIIl[3]));
        this.loadSounds();
    }

    public void setArenaState(ArenaState arenaState) {
        this.arenaState = arenaState;
    }

    public List<Player> getCached() {
        return this.cached;
    }

    public void setVotes(boolean bl) {
        this.votes = bl;
    }

    public HashMap<Player, HashMap<String, ItemStack[]>> getLastInventory() {
        return this.lastInventory;
    }

    public boolean isPrivateRoom() {
        boolean bl;
        if (Arena.lIlIlIlllll(this.owner)) {
            bl = lllIIIIIl[3];
            "".length();
            if (null != null) {
                return ((0x3E ^ 0x72 ^ (0x63 ^ 0x12)) & (0xA ^ 2 ^ (0x5B ^ 0x6E) ^ -" ".length())) != 0;
            }
        } else {
            bl = lllIIIIIl[2];
        }
        return bl;
    }

    public int getTeamSize() {
        return this.teamSize;
    }

    public HashMap<Integer, Team> getArenaTeams() {
        return this.arenaTeams;
    }

    public void setMatchEvent(MatchEvent matchEvent) {
        this.matchEvent = matchEvent;
    }

    private static boolean lIlIllIIlll(int n, int n2) {
        return n > n2;
    }

    public ArenaTask getArenaTask() {
        return this.arenaTask;
    }

    public Team getRandomTeam() {
        if (Arena.lIlIlIllllI(this.plugin.getGameManager().isTeamBalancer() ? 1 : 0)) {
            Team team;
            int n = Math.abs(this.players.size() / this.arenaTeams.size());
            if (Arena.lIlIlIlllIl(n, lllIIIIIl[3])) {
                n = lllIIIIIl[3];
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Team> iterator = this.arenaTeams.values().iterator();
            while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
                team = iterator.next();
                if (Arena.lIlIlIlllIl(team.getPlayers().size(), n)) {
                    return team;
                }
                "".length();
                if (" ".length() >= " ".length()) continue;
                return null;
            }
            if (Arena.lIlIlIllllI(arrayList.isEmpty() ? 1 : 0)) {
                iterator = this.arenaTeams.values().iterator();
                while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
                    team = iterator.next();
                    if (Arena.lIlIllIIIlI(team.isFull() ? 1 : 0)) {
                        return team;
                    }
                    "".length();
                    if (((0x9C ^ 0x85) & ~(0x44 ^ 0x5D)) == 0) continue;
                    return null;
                }
            }
            return (Team)arrayList.get(this.random.nextInt(arrayList.size()));
        }
        Iterator<Team> iterator = this.arenaTeams.values().iterator();
        while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
            Team team = iterator.next();
            if (Arena.lIlIlIlllIl(team.getPlayers().size(), this.teamSize)) {
                return team;
            }
            "".length();
            if (((0x2C ^ 0x26 ^ (0x28 ^ 0x34)) & (0x68 ^ 0x62 ^ (0x13 ^ 0xF) ^ -" ".length())) == ((0xC2 ^ 0xC6 ^ (0x13 ^ 0x36)) & (0x17 ^ 0xC ^ (0x7A ^ 0x40) ^ -" ".length()))) continue;
            return null;
        }
        return null;
    }

    public Arena save() {
        Serializable serializable;
        if (Arena.lIlIllIIllI(this.config)) {
            serializable = new File(this.plugin.getDataFolder(), String.valueOf(new StringBuilder().append(llIlIIIll[lllIIIIIl[81]]).append(File.separator).append(this.name).append(llIlIIIll[lllIIIIIl[82]])));
            if (Arena.lIlIllIIIlI(serializable.exists() ? 1 : 0)) {
                try {
                    serializable.createNewFile();
                    "".length();
                    "".length();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
                if (" ".length() == 0) {
                    return null;
                }
            }
            this.config = YamlConfiguration.loadConfiguration((File)serializable);
        }
        this.config.set(llIlIIIll[lllIIIIIl[83]], (Object)this.minPlayers);
        this.config.set(llIlIIIll[lllIIIIIl[84]], (Object)this.arenaType.toString());
        if (Arena.lIlIlIllllI(this.arenaType.equals((Object)ArenaType.TEAM) ? 1 : 0)) {
            if (Arena.lIlIlIlllIl(this.teamSize, lllIIIIIl[1])) {
                this.config.set(llIlIIIll[lllIIIIIl[85]], (Object)ArenaType.SOLO.toString());
                "".length();
                if (((0x61 ^ 0x78 ^ (0x4F ^ 0x70)) & (0x35 ^ 0x6F ^ (0xF5 ^ 0x89) ^ -" ".length())) <= -" ".length()) {
                    return null;
                }
            } else {
                this.config.set(llIlIIIll[lllIIIIIl[86]], (Object)this.teamSize);
            }
        }
        this.config.set(llIlIIIll[lllIIIIIl[87]], (Object)this.lobby);
        this.config.set(llIlIIIll[lllIIIIIl[88]], (Object)this.votes);
        this.config.set(llIlIIIll[lllIIIIIl[89]], (Object)this.kits);
        this.config.set(llIlIIIll[lllIIIIIl[90]], (Object)this.plugin.getUtil().getStringFormLocation(this.spectator));
        if (Arena.lIlIlIlllll(this.waitting)) {
            this.config.set(llIlIIIll[lllIIIIIl[91]], (Object)this.plugin.getUtil().getStringFormLocation(this.waitting));
        }
        serializable = new ArrayList();
        this.spawnpoints.forEach(arg_0 -> this.lambda$save$17((List)((Object)serializable), arg_0));
        this.config.set(llIlIIIll[lllIIIIIl[92]], (Object)serializable);
        this.config.set(llIlIIIll[lllIIIIIl[93]], (Object)this.chestVotes.getDefaultVote());
        this.config.set(llIlIIIll[lllIIIIIl[94]], (Object)this.timeVote.getDefaultVote());
        this.config.set(llIlIIIll[lllIIIIIl[95]], (Object)this.healthVote.getDefaultVote());
        this.config.set(llIlIIIll[lllIIIIIl[96]], (Object)this.projectileVote.getDefaultVote());
        this.config.set(llIlIIIll[lllIIIIIl[97]], (Object)this.eventVote.getDefaultVote());
        try {
            this.config.save(new File(this.plugin.getDataFolder(), String.valueOf(new StringBuilder().append(llIlIIIll[lllIIIIIl[98]]).append(File.separator).append(this.name).append(llIlIIIll[lllIIIIIl[99]]))));
            "".length();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        if (null != null) {
            return null;
        }
        return this;
    }

    public String getGameID() {
        return this.gameID;
    }

    private static String lIIlllIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIIIIl[0]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIIIIl[1], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void setMaxPlayers(int n) {
        this.maxPlayers = n;
    }

    private static boolean lIlIllIllIl(int n, int n2) {
        return n <= n2;
    }

    public boolean isKits() {
        return this.kits;
    }

    public boolean isArenaType(ArenaType arenaType) {
        return this.arenaType.equals((Object)arenaType);
    }

    public ArenaVote getProjectileVote() {
        return this.projectileVote;
    }

    private static boolean lIlIlllIlIl(int n) {
        return n > 0;
    }

    private static boolean lIlIllIllll(int n, int n2) {
        return n == n2;
    }

    public void setMostWanted(Player player) {
        this.mostWanted = player;
    }

    public ArenaSpawn getUsingSpawn(Location location) {
        Iterator<ArenaSpawn> iterator = this.spawnpoints.iterator();
        while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
            ArenaSpawn arenaSpawn = iterator.next();
            if (Arena.lIlIlIllllI(location.equals((Object)arenaSpawn.getLocation()) ? 1 : 0)) {
                return arenaSpawn;
            }
            "".length();
            if (((0x28 ^ 0x13) & ~(0xA9 ^ 0x92)) <= 0) continue;
            return null;
        }
        return null;
    }

    public List<Location> getPlacedChest() {
        return this.placedChest;
    }

    public void setWaitting(Location location) {
        this.waitting = location;
    }

    public Arena load() {
        Object object;
        this.arenaState = ArenaState.LOADING;
        this.spawnpoints = new ArrayList<ArenaSpawn>();
        Iterator<Object> iterator = this.config.getStringList(llIlIIIll[lllIIIIIl[26]]).iterator();
        while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
            object = (String)iterator.next();
            String[] stringArray = ((String)object).split(llIlIIIll[lllIIIIIl[27]]);
            ArenaSpawn arenaSpawn = new ArenaSpawn(this.plugin.getUtil().getLocationFormString(stringArray[lllIIIIIl[3]], this.name), Integer.parseInt(stringArray[lllIIIIIl[2]]), lllIIIIIl[2]);
            this.spawnpoints.add(arenaSpawn);
            "".length();
            "".length();
            if (null == null) continue;
            return null;
        }
        this.invulnerable = new HashMap();
        this.mobFriends = new HashMap();
        this.arenaChests = new HashMap();
        this.placedChest = new ArrayList<Location>();
        this.whitelisted = new ArrayList<String>();
        this.banned = new ArrayList<String>();
        this.arenaTeams = new HashMap();
        this.players = new ArrayList<Player>();
        this.cached = new ArrayList<Player>();
        this.spectators = new ArrayList<Player>();
        this.cages = new HashMap();
        this.spectator = this.plugin.getUtil().getLocationFormString(this.config.getString(llIlIIIll[lllIIIIIl[28]]), this.name).clone().add(0.5, 0.5, 0.5);
        this.lobby = this.config.getBoolean(llIlIIIll[lllIIIIIl[29]]);
        if (Arena.lIlIlIllllI(this.lobby ? 1 : 0) && Arena.lIlIlIllllI(this.config.isSet(llIlIIIll[lllIIIIIl[30]]) ? 1 : 0) && Arena.lIlIlIlllll(this.plugin.getArenaManager().getArenaLobby())) {
            this.waitting = this.plugin.getUtil().getLocationFormString(this.config.getString(llIlIIIll[lllIIIIIl[31]]), this.name);
            this.plugin.getArenaManager().getArenaLobby().paste(this.waitting);
        }
        this.votes = this.config.getBoolean(llIlIIIll[lllIIIIIl[32]]);
        this.kits = this.config.getBoolean(llIlIIIll[lllIIIIIl[33]]);
        this.maxPlayers = this.spawnpoints.size();
        this.minPlayers = this.config.getInt(llIlIIIll[lllIIIIIl[34]]);
        this.arenaType = ArenaType.valueOf(this.config.getString(llIlIIIll[lllIIIIIl[35]]));
        if (Arena.lIlIlIllllI(this.arenaType.equals((Object)ArenaType.RANKED) ? 1 : 0) && Arena.lIlIlIllllI(this.isPrivateRoom() ? 1 : 0)) {
            this.arenaType = ArenaType.SOLO;
        }
        if (Arena.lIlIlIllllI(this.arenaType.equals((Object)ArenaType.TEAM) ? 1 : 0)) {
            this.teamSize = this.config.getInt(llIlIIIll[lllIIIIIl[36]]);
            this.maxPlayers = this.spawnpoints.size() * this.teamSize;
            iterator = this.spawnpoints.iterator();
            while (Arena.lIlIlIllllI(iterator.hasNext() ? 1 : 0)) {
                object = (ArenaSpawn)iterator.next();
                this.arenaTeams.put(((ArenaSpawn)object).getPosition(), new Team(this.plugin, ((ArenaSpawn)object).getLocation(), this, ((ArenaSpawn)object).getPosition()));
                "".length();
                "".length();
                if (-(62 + 129 - 11 + 4 ^ 128 + 157 - 130 + 34) < 0) continue;
                return null;
            }
        }
        this.clearLocs();
        this.random = new Random();
        this.arenaTask = new ArenaTask(this.plugin, this);
        this.chestVotes = new ArenaVote(this, llIlIIIll[lllIIIIIl[37]], this.config.getString(llIlIIIll[lllIIIIIl[38]]));
        this.plugin.getChestManager().getChests().forEach((string, hChest) -> this.chestVotes.add(hChest.getName()));
        this.timeVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[39]], this.config.getString(llIlIIIll[lllIIIIIl[40]]));
        this.timeVote.add(llIlIIIll[lllIIIIIl[41]]);
        this.timeVote.add(llIlIIIll[lllIIIIIl[42]]);
        this.timeVote.add(llIlIIIll[lllIIIIIl[43]]);
        this.healthVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[44]], this.config.getString(llIlIIIll[lllIIIIIl[45]]));
        this.healthVote.add(llIlIIIll[lllIIIIIl[46]]);
        this.healthVote.add(llIlIIIll[lllIIIIIl[47]]);
        this.healthVote.add(llIlIIIll[lllIIIIIl[48]]);
        this.projectileVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[49]], this.config.getString(llIlIIIll[lllIIIIIl[50]]));
        this.projectileVote.add(llIlIIIll[lllIIIIIl[51]]);
        this.projectileVote.add(llIlIIIll[lllIIIIIl[52]]);
        this.projectileVote.add(llIlIIIll[lllIIIIIl[53]]);
        this.projectileVote.add(llIlIIIll[lllIIIIIl[54]]);
        this.eventVote = new ArenaVote(this, llIlIIIll[lllIIIIIl[55]], this.config.getString(llIlIIIll[lllIIIIIl[56]]));
        this.eventVote.add(llIlIIIll[lllIIIIIl[57]]);
        this.eventVote.add(llIlIIIll[lllIIIIIl[58]]);
        this.eventVote.add(llIlIIIll[lllIIIIIl[59]]);
        this.eventVote.add(llIlIIIll[lllIIIIIl[60]]);
        this.eventVote.add(llIlIIIll[lllIIIIIl[61]]);
        this.eventVote.add(llIlIIIll[lllIIIIIl[62]]);
        this.eventVote.add(llIlIIIll[lllIIIIIl[63]]);
        this.arenaState = ArenaState.WAITTING;
        this.lastInventory = new HashMap();
        return this;
    }

    public HashMap<UUID, HCData> getCages() {
        return this.cages;
    }

    public ArenaType getArenaType() {
        return this.arenaType;
    }

    public boolean isStarted() {
        return this.started;
    }

    private static boolean lIlIllIIIlI(int n) {
        return n == 0;
    }

    public boolean isVotes() {
        return this.votes;
    }

    public boolean isLobby() {
        return this.lobby;
    }

    public Arena restart() {
        Bukkit.getWorld((String)this.name).getPlayers().forEach(player -> {
            player.teleport(this.plugin.getGameManager().getSpawn());
            "".length();
        });
        if (Arena.lIlIlIllllI(this.isPrivateRoom() ? 1 : 0)) {
            this.plugin.getArenaManager().unload(this.name);
            this.plugin.getArenaManager().delete(new File(this.name));
            "".length();
            this.plugin.getRoomManager().getRooms().remove(this.owner);
            "".length();
            return this;
        }
        this.cages.values().forEach(hCData -> {
            if (Arena.lIlIlIllllI(hCData.getTaskID())) {
                this.plugin.getServer().getScheduler().cancelTask(hCData.getTaskID());
            }
        });
        this.plugin.getArenaManager().copyWorld(this.name);
        this.spawnpoints.forEach(arenaSpawn -> arenaSpawn.setUsed(lllIIIIIl[2]).getLocation().setWorld(Bukkit.getWorld((String)this.name)));
        this.started = lllIIIIIl[2];
        this.placedChest.clear();
        this.arenaChests.clear();
        this.matchEvent = null;
        this.players.clear();
        this.cached.clear();
        this.arenaTask.reset();
        this.spectators.clear();
        this.cages.clear();
        this.lastInventory.clear();
        this.waitingTask = lllIIIIIl[2];
        this.mostWanted = null;
        if (Arena.lIlIlIllllI(this.config.isSet(llIlIIIll[lllIIIIIl[79]]) ? 1 : 0)) {
            this.lobby = this.config.getBoolean(llIlIIIll[lllIIIIIl[80]]);
        }
        if (Arena.lIlIlIllllI(this.lobby ? 1 : 0) && Arena.lIlIlIlllll(this.waitting) && Arena.lIlIlIlllll(this.plugin.getArenaManager().getArenaLobby())) {
            this.waitting.setWorld(Bukkit.getWorld((String)this.name));
            this.plugin.getArenaManager().getArenaLobby().paste(this.waitting);
        }
        this.spectator.setWorld(Bukkit.getWorld((String)this.name));
        if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
            this.arenaTeams.values().forEach(team -> team.reset(this.getSpawnpoints().get(team.getIdentifier()).getLocation()));
        }
        this.clearLocs();
        this.chestVotes.reset();
        this.timeVote.reset();
        this.eventVote.reset();
        this.healthVote.reset();
        this.projectileVote.reset();
        this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> this.setArenaState(ArenaState.WAITTING), 20L);
        "".length();
        return this;
    }

    public List<ArenaSpawn> getSpawnpoints() {
        return this.spawnpoints;
    }

    public void setSpectator(Location location) {
        this.spectator = location;
    }

    private static boolean lIlIllIIllI(Object object) {
        return object == null;
    }

    public void setWaitingTask(int n) {
        this.waitingTask = n;
    }

    public int getMinPlayers() {
        return this.minPlayers;
    }

    private static String lIIlllIIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIIIIl[2];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIIIIl[2];
        while (Arena.lIlIlIlllIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() <= "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public Arena addPlayer(Player player3) {
        Arena arena;
        HData hData = this.plugin.getGameManager().getData(player3);
        if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.RANKED) ? 1 : 0) && Arena.lIlIlIlllIl(hData.getInteger(DataType.LEVEL), this.plugin.getRankManager().getLevelRequired()) && Arena.lIlIllIIIlI(player3.hasPermission(llIlIIIll[lllIIIIIl[64]]) ? 1 : 0)) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[65]])));
            return this;
        }
        if (Arena.lIlIlIllllI(this.isArenaState(ArenaState.LOADING) ? 1 : 0)) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[66]])));
            return this;
        }
        if (Arena.lIlIlIllllI(this.isArenaState(ArenaState.INGAME) ? 1 : 0)) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[67]])));
            return this;
        }
        if (Arena.lIlIlIllllI(this.isArenaState(ArenaState.END) ? 1 : 0)) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[68]])));
            return this;
        }
        if (!Arena.lIlIllIIIlI(this.isArenaState(ArenaState.FULL) ? 1 : 0) || Arena.lIlIllIIlIl(this.players.size(), this.maxPlayers)) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[69]])));
            return this;
        }
        if (Arena.lIlIlIlllll(hData.getObject(DataType.ARENA))) {
            arena = (Arena)hData.getObject(DataType.ARENA);
            if (Arena.lIlIlIllllI(arena.getName().equals(this.name) ? 1 : 0)) {
                return this;
            }
            arena.removePlayer(player3);
            "".length();
        }
        if (Arena.lIlIlIllllI(this.plugin.isGlobalParty() ? 1 : 0) && Arena.lIlIlIllllI(this.plugin.getPartyAPI().isInParty(player3.getName()) ? 1 : 0) && (!Arena.lIlIlIlllll(Bukkit.getPlayer((String)(arena = this.plugin.getPartyAPI().getParty(player3.getName())).getLeader())) || Arena.lIlIllIIIlI(arena.isLeader(player3.getName()) ? 1 : 0) && Arena.lIlIllIIIlI(this.players.contains(Bukkit.getPlayer((String)arena.getLeader())) ? 1 : 0))) {
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[70]])));
            return this;
        }
        hData.getInventoryData().save(player3);
        if (Arena.lIlIllIIIlI(this.players.contains(player3) ? 1 : 0)) {
            this.players.add(player3);
            "".length();
        }
        if (Arena.lIlIllIIIlI(this.cached.contains(player3) ? 1 : 0)) {
            this.cached.add(player3);
            "".length();
        }
        hData.setObject(DataType.ARENA, this);
        "".length();
        if (Arena.lIlIlIllllI(this.lobby ? 1 : 0) && Arena.lIlIlIlllll(this.waitting)) {
            arena = this.waitting;
            "".length();
            if ("  ".length() > "   ".length()) {
                return null;
            }
        } else if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0) && Arena.lIlIllIIIlI(this.lobby ? 1 : 0)) {
            Object object;
            Team team;
            if (Arena.lIlIllIIllI(hData.getObject(DataType.TEAM))) {
                team = this.getRandomTeam();
                hData.setObject(DataType.TEAM, team);
                "".length();
                team.getPlayers().add(player3);
                "".length();
                team.getCached().add(player3);
                "".length();
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                team = (Team)hData.getObject(DataType.TEAM);
            }
            arena = team.getSpawnUsable(player3).clone();
            if (Arena.lIlIllIIllI(team.getBalloon()) && Arena.lIlIlIlllll(hData.getString(DataType.BALLOON)) && Arena.lIlIlIlllll(this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON)))) {
                object = this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON));
                this.plugin.getBalloonManager().spawn(player3, new BalloonLocation(arena.clone()).getLocation(), (Balloon)object);
                team.setBalloon((Balloon)object);
            }
            hData.setObject(DataType.ARENA_SPAWN, arena);
            "".length();
            object = this.plugin.getCagesManager().getCage(hData.getString(DataType.CAGE)).paste(arena.clone());
            this.cages.put(player3.getUniqueId(), (HCData)object);
            "".length();
            team.getCached().forEach(player2 -> {
                HData hData = this.plugin.getGameManager().getData((Player)player2);
                player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[121]]).replace(llIlIIIll[lllIIIIIl[122]], player3.getName())));
            });
            "".length();
            if (" ".length() == (0x95 ^ 0xC2 ^ (0x53 ^ 0))) {
                return null;
            }
        } else {
            arena = this.getUsableSpawn().setUsed(lllIIIIIl[3]).getLocation().clone();
            hData.setObject(DataType.ARENA_SPAWN, arena);
            "".length();
            HCData hCData = this.plugin.getCagesManager().getCage(hData.getString(DataType.CAGE)).paste(arena.clone());
            this.cages.put(player3.getUniqueId(), hCData);
            "".length();
            if (Arena.lIlIlIlllll(hData.getString(DataType.BALLOON)) && Arena.lIlIlIlllll(this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON)))) {
                this.plugin.getBalloonManager().spawn(player3, new BalloonLocation(arena.clone()).getLocation(), this.plugin.getBalloonManager().getBalloon(hData.getString(DataType.BALLOON)));
            }
        }
        if (Arena.lIlIlIllllI(this.waitingTask) && Arena.lIlIlIlllIl(this.cached.size(), lllIIIIIl[1])) {
            this.waitingTask = this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, () -> {
                if (!Arena.lIlIllIIIlI(this.cached.isEmpty() ? 1 : 0) || !Arena.lIlIllIIIlI(this.isArenaState(ArenaState.INGAME) ? 1 : 0) || !Arena.lIlIllIIIlI(this.isArenaState(ArenaState.END) ? 1 : 0) || Arena.lIlIlIllllI(this.isArenaState(ArenaState.LOADING) ? 1 : 0)) {
                    this.waitingTask = lllIIIIIl[2];
                    this.plugin.getServer().getScheduler().cancelTask(this.waitingTask);
                    return;
                }
                this.cached.forEach(player -> {
                    String string;
                    HData hData = this.plugin.getGameManager().getData((Player)player);
                    HConfiguration hConfiguration = this.plugin.getMessages(hData.getString(DataType.LANG));
                    if (!Arena.lIlIlIlllll(hData.getString(DataType.KIT)) || !Arena.lIlIllIIIlI(hData.getString(DataType.KIT).equalsIgnoreCase(llIlIIIll[lllIIIIIl[115]]) ? 1 : 0) || Arena.lIlIllIIIlI(this.plugin.getKitsManager().getKits().containsKey(hData.getString(DataType.KIT)) ? 1 : 0)) {
                        string = hConfiguration.getString(llIlIIIll[lllIIIIIl[116]]);
                        "".length();
                        if (-"   ".length() >= 0) {
                            return;
                        }
                    } else {
                        Kit kit = this.plugin.getKitsManager().getKit(hData.getString(DataType.KIT));
                        if (Arena.lIlIlIllllI(kit.getArenaTypes().contains((Object)this.arenaType) ? 1 : 0)) {
                            string = hConfiguration.getString(llIlIIIll[lllIIIIIl[117]]).replace(llIlIIIll[lllIIIIIl[118]], kit.getName());
                            "".length();
                            if ("  ".length() >= (2 ^ 6)) {
                                return;
                            }
                        } else {
                            string = hConfiguration.getString(llIlIIIll[lllIIIIIl[119]]).replace(llIlIIIll[lllIIIIIl[120]], kit.getName());
                        }
                    }
                    this.plugin.getNmsInterface().sendActionBar((Player)player, this.plugin.text((Player)player, string));
                });
            }, 0L, 10L);
        }
        player3.setGameMode(GameMode.ADVENTURE);
        player3.setFlying(lllIIIIIl[2]);
        player3.setAllowFlight(lllIIIIIl[2]);
        player3.setFoodLevel(lllIIIIIl[20]);
        player3.setLevel(lllIIIIIl[2]);
        player3.setExp(0.0f);
        player3.setFireTicks(lllIIIIIl[2]);
        player3.getEnderChest().clear();
        player3.getInventory().clear();
        player3.getInventory().setHeldItemSlot(lllIIIIIl[2]);
        player3.getInventory().setArmorContents(null);
        player3.spigot().setCollidesWithEntities(lllIIIIIl[3]);
        this.plugin.getNmsInterface().removeArrows(player3);
        player3.setCanPickupItems(lllIIIIIl[3]);
        player3.setMaxHealth(20.0);
        player3.setHealth(20.0);
        player3.setSaturation(0.0f);
        player3.closeInventory();
        player3.teleport(arena.clone().add(0.5, 0.5, 0.5));
        "".length();
        this.cached.forEach(player2 -> {
            player3.showPlayer(player2);
            player2.showPlayer(player3);
        });
        if (Arena.lIlIlIllllI(this.kits ? 1 : 0)) {
            this.plugin.getItemManager().getDefaultItems().get(llIlIIIll[lllIIIIIl[71]]).setItem(player3);
        }
        if (Arena.lIlIlIllllI(this.votes ? 1 : 0) && Arena.lIlIllIIIlI(this.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
            this.plugin.getItemManager().getDefaultItems().get(llIlIIIll[lllIIIIIl[72]]).setItem(player3);
        }
        if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0) && Arena.lIlIlIllllI(this.isLobby() ? 1 : 0) && Arena.lIlIlIlllll(this.waitting)) {
            this.plugin.getItemManager().getDefaultItems().get(llIlIIIll[lllIIIIIl[73]]).setItem(player3);
        }
        this.plugin.getItemManager().getDefaultItems().get(llIlIIIll[lllIIIIIl[74]]).setItem(player3);
        this.cached.forEach(player2 -> {
            HData hData = this.plugin.getGameManager().getData((Player)player2);
            player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[113]]).replace(llIlIIIll[lllIIIIIl[114]], player3.getName())));
            if (Arena.lIlIlIlllll(this.joinSound)) {
                player2.playSound(player2.getLocation(), this.joinSound, 1.0f, 1.0f);
            }
        });
        if (Arena.lIlIllIIIlI(this.started ? 1 : 0)) {
            if (Arena.lIlIllIIlIl(this.players.size(), this.minPlayers) && Arena.lIlIllIIIlI(this.isArenaState(ArenaState.STARTING) ? 1 : 0)) {
                this.setArenaState(ArenaState.STARTING);
                this.cached.forEach(player -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player);
                    player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[110]]).replace(llIlIIIll[lllIIIIIl[111]], this.plugin.getUtil().getSeconds(this.arenaTask.getGeneralTask())).replace(llIlIIIll[lllIIIIIl[112]], this.plugin.getUtil().formatted(this.arenaTask.getGeneralTask(), hData.getString(DataType.LANG)))));
                });
                this.arenaTask.start();
            }
            if (Arena.lIlIllIIlIl(this.players.size(), this.maxPlayers) && Arena.lIlIllIIlll(this.arenaTask.getGeneralTask(), this.plugin.getSettings().getInt(llIlIIIll[lllIIIIIl[75]]))) {
                this.setArenaState(ArenaState.FULL);
                this.arenaTask.setGeneralTask(this.plugin.getSettings().getInt(llIlIIIll[lllIIIIIl[76]]));
                this.cached.forEach(player -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player);
                    player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[107]]).replace(llIlIIIll[lllIIIIIl[108]], this.plugin.getUtil().getSeconds(this.arenaTask.getGeneralTask())).replace(llIlIIIll[lllIIIIIl[109]], this.plugin.getUtil().formatted(this.arenaTask.getGeneralTask(), hData.getString(DataType.LANG)))));
                });
            }
        }
        this.plugin.getServer().getPluginManager().callEvent((Event)new GameJoinEvent(player3, this));
        return this;
    }

    public void setLobby(boolean bl) {
        this.lobby = bl;
    }

    public HashMap<Player, Long> getInvulnerable() {
        return this.invulnerable;
    }

    public Player getOwner() {
        return this.owner;
    }

    public ArenaVote getChestVotes() {
        return this.chestVotes;
    }

    public HashMap<Player, List<Entity>> getMobFriends() {
        return this.mobFriends;
    }

    private static boolean lIlIlIllllI(int n) {
        return n != 0;
    }

    private void loadSounds() {
        if (Arena.lIlIlIllllI(this.plugin.getNmsInterface().isSound(this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[20]])) ? 1 : 0)) {
            this.quitSound = Sound.valueOf((String)this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[21]]).toUpperCase());
            "".length();
            if ((0x69 ^ 0x45 ^ (0x1B ^ 0x33)) <= "  ".length()) {
                return;
            }
        } else {
            this.quitSound = null;
        }
        if (Arena.lIlIlIllllI(this.plugin.getNmsInterface().isSound(this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[22]])) ? 1 : 0)) {
            this.joinSound = Sound.valueOf((String)this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[23]]).toUpperCase());
            "".length();
            if (-(152 + 148 - 183 + 74 ^ 65 + 94 - -1 + 27) >= 0) {
                return;
            }
        } else {
            this.joinSound = null;
        }
        if (Arena.lIlIlIllllI(this.plugin.getNmsInterface().isSound(this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[24]])) ? 1 : 0)) {
            this.cancelStartSound = Sound.valueOf((String)this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[25]]).toUpperCase());
            "".length();
            if (((0x92 ^ 0xBE) & ~(0x3B ^ 0x17)) > (0x77 ^ 0x73)) {
                return;
            }
        } else {
            this.cancelStartSound = null;
        }
    }

    private static void lIlIlIlllII() {
        lllIIIIIl = new int[124];
        Arena.lllIIIIIl[0] = 0xAB ^ 0xA3;
        Arena.lllIIIIIl[1] = "  ".length();
        Arena.lllIIIIIl[2] = (54 + 41 - 62 + 107 ^ 88 + 20 - -54 + 11) & (133 + 89 - 186 + 110 ^ 154 + 150 - 298 + 173 ^ -" ".length());
        Arena.lllIIIIIl[3] = " ".length();
        Arena.lllIIIIIl[4] = 0x48 ^ 0x42;
        Arena.lllIIIIIl[5] = "   ".length();
        Arena.lllIIIIIl[6] = 0x1B ^ 0x1F;
        Arena.lllIIIIIl[7] = 51 + 36 - -3 + 73 ^ 100 + 160 - 191 + 97;
        Arena.lllIIIIIl[8] = 0xB ^ 0xD;
        Arena.lllIIIIIl[9] = 0x50 ^ 0x57;
        Arena.lllIIIIIl[10] = 0x1A ^ 0x13;
        Arena.lllIIIIIl[11] = 0x9D ^ 0x96;
        Arena.lllIIIIIl[12] = 0x3E ^ 0x20 ^ (0x19 ^ 0xB);
        Arena.lllIIIIIl[13] = 128 + 89 - 63 + 27 ^ 9 + 65 - -101 + 9;
        Arena.lllIIIIIl[14] = 0x9C ^ 0x92;
        Arena.lllIIIIIl[15] = 0x41 ^ 0x4E;
        Arena.lllIIIIIl[16] = 138 + 50 - 108 + 103 ^ 120 + 155 - 201 + 93;
        Arena.lllIIIIIl[17] = 0x5E ^ 0x4F;
        Arena.lllIIIIIl[18] = 0x4A ^ 0x58;
        Arena.lllIIIIIl[19] = 77 + 69 - 0 + 20 ^ 103 + 77 - 168 + 169;
        Arena.lllIIIIIl[20] = 0x57 ^ 0x68 ^ (0xED ^ 0xC6);
        Arena.lllIIIIIl[21] = 0xF1 ^ 0xA1 ^ (0xC1 ^ 0x84);
        Arena.lllIIIIIl[22] = 0x13 ^ 5 ^ (0xA3 ^ 0x81) & ~(0x9D ^ 0xBF);
        Arena.lllIIIIIl[23] = 35 + 52 - 19 + 73 ^ 49 + 126 - 148 + 127;
        Arena.lllIIIIIl[24] = 0x26 ^ 0x3E;
        Arena.lllIIIIIl[25] = 0x6B ^ 0xD ^ 114 + 117 - 192 + 88;
        Arena.lllIIIIIl[26] = 0x7F ^ 0x65;
        Arena.lllIIIIIl[27] = 0x9D ^ 0x86;
        Arena.lllIIIIIl[28] = 0xA5 ^ 0xB9;
        Arena.lllIIIIIl[29] = 0x17 ^ 0xA;
        Arena.lllIIIIIl[30] = 0x50 ^ 0x4E;
        Arena.lllIIIIIl[31] = 0x52 ^ 0x7B ^ (0x5D ^ 0x6B);
        Arena.lllIIIIIl[32] = 0x32 ^ 0xD ^ (0x54 ^ 0x4B);
        Arena.lllIIIIIl[33] = 0x12 ^ 0x2C ^ (0xD8 ^ 0xC7);
        Arena.lllIIIIIl[34] = 0x40 ^ 0x78 ^ (0x14 ^ 0xE);
        Arena.lllIIIIIl[35] = 0x80 ^ 0xA3;
        Arena.lllIIIIIl[36] = 0xB3 ^ 0xA4 ^ (0x77 ^ 0x44);
        Arena.lllIIIIIl[37] = 112 + 151 - 236 + 134 ^ 71 + 112 - 138 + 87;
        Arena.lllIIIIIl[38] = 0x1B ^ 0x3D;
        Arena.lllIIIIIl[39] = 0x38 ^ 0x55 ^ (0xDD ^ 0x97);
        Arena.lllIIIIIl[40] = 0x42 ^ 0x6F ^ (0x24 ^ 0x21);
        Arena.lllIIIIIl[41] = 0x2B ^ 2;
        Arena.lllIIIIIl[42] = 0x61 ^ 0x4B;
        Arena.lllIIIIIl[43] = 0xA6 ^ 0x8E ^ "   ".length();
        Arena.lllIIIIIl[44] = 0xB6 ^ 0x97 ^ (0xAB ^ 0xA6);
        Arena.lllIIIIIl[45] = 0x9F ^ 0x87 ^ (0x35 ^ 0);
        Arena.lllIIIIIl[46] = 14 + 98 - 54 + 76 ^ 141 + 85 - 127 + 69;
        Arena.lllIIIIIl[47] = 0x2B ^ 0x46 ^ (0x72 ^ 0x30);
        Arena.lllIIIIIl[48] = 0x28 ^ 0x18;
        Arena.lllIIIIIl[49] = 0x31 ^ 0;
        Arena.lllIIIIIl[50] = 0x63 ^ 6 ^ (0xF5 ^ 0xA2);
        Arena.lllIIIIIl[51] = 0xB5 ^ 0x86;
        Arena.lllIIIIIl[52] = 0x4C ^ 0x78;
        Arena.lllIIIIIl[53] = 169 + 13 - 43 + 51 ^ 42 + 122 - 49 + 24;
        Arena.lllIIIIIl[54] = 0x76 ^ 0x1F ^ (0x42 ^ 0x1D);
        Arena.lllIIIIIl[55] = 0x5B ^ 0x6C;
        Arena.lllIIIIIl[56] = 0xC ^ 0x34;
        Arena.lllIIIIIl[57] = 4 ^ 0x3D;
        Arena.lllIIIIIl[58] = 0x15 ^ 0x2F;
        Arena.lllIIIIIl[59] = 0x9C ^ 0xA7;
        Arena.lllIIIIIl[60] = 100 + 95 - 114 + 56 ^ 173 + 39 - 68 + 37;
        Arena.lllIIIIIl[61] = 7 ^ 0x50 ^ (0xC5 ^ 0xAF);
        Arena.lllIIIIIl[62] = 0x20 ^ 0x5C ^ (0x38 ^ 0x7A);
        Arena.lllIIIIIl[63] = 0x22 ^ 0x1D;
        Arena.lllIIIIIl[64] = 0x38 ^ 0x71 ^ (0x11 ^ 0x18);
        Arena.lllIIIIIl[65] = 0x43 ^ 0x73 ^ (7 ^ 0x76);
        Arena.lllIIIIIl[66] = 0xF8 ^ 0xBA ^ (0x68 ^ 0x47) & ~(0xE ^ 0x21);
        Arena.lllIIIIIl[67] = 75 + 165 - 139 + 126 ^ 46 + 28 - -82 + 4;
        Arena.lllIIIIIl[68] = 0x5C ^ 0x18;
        Arena.lllIIIIIl[69] = 0x73 ^ 0x36;
        Arena.lllIIIIIl[70] = 0xF ^ 0x49;
        Arena.lllIIIIIl[71] = 75 + 5 - 44 + 198 ^ 121 + 114 - 163 + 101;
        Arena.lllIIIIIl[72] = 0x41 ^ 0x7E ^ (0x1A ^ 0x6D);
        Arena.lllIIIIIl[73] = 0x46 ^ 0xF;
        Arena.lllIIIIIl[74] = 0x29 ^ 0x63;
        Arena.lllIIIIIl[75] = 0x39 ^ 0x72;
        Arena.lllIIIIIl[76] = 0x3A ^ 0x76;
        Arena.lllIIIIIl[77] = 0xFD ^ 0x98 ^ (0x51 ^ 0x79);
        Arena.lllIIIIIl[78] = 101 + 54 - 103 + 141 ^ 70 + 46 - 76 + 103;
        Arena.lllIIIIIl[79] = 0x33 ^ 0x7C ^ (0x4B ^ 0x1D) & ~(0xE9 ^ 0xBF);
        Arena.lllIIIIIl[80] = 0x12 ^ 0x42;
        Arena.lllIIIIIl[81] = 0xEA ^ 0xBB;
        Arena.lllIIIIIl[82] = 0xCC ^ 0x9E;
        Arena.lllIIIIIl[83] = 175 + 171 - 180 + 62 ^ 65 + 69 - 39 + 88;
        Arena.lllIIIIIl[84] = 12 + 68 - -68 + 94 ^ 51 + 139 - 158 + 134;
        Arena.lllIIIIIl[85] = 0xDF ^ 0x8A;
        Arena.lllIIIIIl[86] = 0x7F ^ 0x76 ^ (0xF6 ^ 0xA9);
        Arena.lllIIIIIl[87] = 0x61 ^ 0x28 ^ (5 ^ 0x1B);
        Arena.lllIIIIIl[88] = 0x17 ^ 0x4F;
        Arena.lllIIIIIl[89] = 0x83 ^ 0x93 ^ (0xDC ^ 0x95);
        Arena.lllIIIIIl[90] = 0x50 ^ 0xA;
        Arena.lllIIIIIl[91] = 0x4B ^ 0x10;
        Arena.lllIIIIIl[92] = 0x6B ^ 0x1F ^ (0x4A ^ 0x62);
        Arena.lllIIIIIl[93] = 0xF9 ^ 0xA4;
        Arena.lllIIIIIl[94] = 0x47 ^ 0x19;
        Arena.lllIIIIIl[95] = 0x9B ^ 0xA3 ^ (0x5E ^ 0x39);
        Arena.lllIIIIIl[96] = 147 + 140 - 236 + 116 ^ 175 + 48 - 108 + 84;
        Arena.lllIIIIIl[97] = 0xD3 ^ 0xB2;
        Arena.lllIIIIIl[98] = 0xDB ^ 0xB9;
        Arena.lllIIIIIl[99] = 0x77 ^ 0x14;
        Arena.lllIIIIIl[100] = 0x33 ^ 0x57;
        Arena.lllIIIIIl[101] = 0x13 ^ 0x76;
        Arena.lllIIIIIl[102] = 34 + 39 - -55 + 103 ^ 21 + 109 - 1 + 0;
        Arena.lllIIIIIl[103] = 28 + 13 - -5 + 81 ^ (0x77 ^ 0x6F);
        Arena.lllIIIIIl[104] = 218 + 42 - 246 + 224 ^ 66 + 55 - 99 + 112;
        Arena.lllIIIIIl[105] = 0x36 ^ 0x5F;
        Arena.lllIIIIIl[106] = 198 + 132 - 293 + 206 ^ 63 + 24 - -44 + 22;
        Arena.lllIIIIIl[107] = 0x4C ^ 0x27;
        Arena.lllIIIIIl[108] = 0x5C ^ 0x30;
        Arena.lllIIIIIl[109] = 0xAE ^ 0xC3;
        Arena.lllIIIIIl[110] = 0x7B ^ 0x15;
        Arena.lllIIIIIl[111] = 0xD7 ^ 0xB8;
        Arena.lllIIIIIl[112] = 0x46 ^ 0x36;
        Arena.lllIIIIIl[113] = 0x7D ^ 0xC;
        Arena.lllIIIIIl[114] = 0x6E ^ 0x1C;
        Arena.lllIIIIIl[115] = 231 + 178 - 396 + 224 ^ 155 + 82 - 148 + 69;
        Arena.lllIIIIIl[116] = 207 + 136 - 285 + 167 ^ 122 + 27 - 101 + 101;
        Arena.lllIIIIIl[117] = 177 + 39 - 154 + 154 ^ 28 + 116 - 70 + 99;
        Arena.lllIIIIIl[118] = 65 + 55 - 80 + 179 ^ 72 + 101 - 11 + 11;
        Arena.lllIIIIIl[119] = 0xE3 ^ 0x8C ^ (9 ^ 0x11);
        Arena.lllIIIIIl[120] = 0xBE ^ 0xC6;
        Arena.lllIIIIIl[121] = 0xBF ^ 0x9F ^ (0x10 ^ 0x49);
        Arena.lllIIIIIl[122] = 0x3A ^ 0x40;
        Arena.lllIIIIIl[123] = 0x3E ^ 0x45;
    }

    public HashMap<Location, ChestGame> getArenaChests() {
        return this.arenaChests;
    }

    private /* synthetic */ void lambda$save$17(List list, ArenaSpawn arenaSpawn) {
        list.add(String.valueOf(new StringBuilder().append(arenaSpawn.getPosition()).append(llIlIIIll[lllIIIIIl[100]]).append(this.plugin.getUtil().getStringFormLocation(arenaSpawn.getLocation()))));
        "".length();
    }

    public ArenaSpawn getUsableSpawn() {
        int n = lllIIIIIl[2];
        while (Arena.lIlIlIlllIl(n, this.spawnpoints.size())) {
            ArenaSpawn arenaSpawn = this.spawnpoints.get(n);
            if (Arena.lIlIllIllll(arenaSpawn.getPosition(), n) && Arena.lIlIllIIIlI(arenaSpawn.isUsed() ? 1 : 0)) {
                return arenaSpawn;
            }
            ++n;
            "".length();
            if ("   ".length() == "   ".length()) continue;
            return null;
        }
        return null;
    }

    public ArenaVote getHealthVote() {
        return this.healthVote;
    }

    static {
        Arena.lIlIlIlllII();
        Arena.lIlIIlIIIIl();
    }

    public List<Player> getPlayers() {
        return this.players;
    }

    public ArenaState getArenaState() {
        return this.arenaState;
    }

    public boolean isWhitelist() {
        return this.whitelist;
    }

    private static String lIIlllIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIIIIl[1], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public MatchEvent getMatchEvent() {
        return this.matchEvent;
    }

    public String getName() {
        return this.name;
    }

    public int getWaitingTask() {
        return this.waitingTask;
    }

    public Arena removePlayer(Player player3) {
        Team team;
        HData hData = this.plugin.getGameManager().getData(player3);
        this.cached.remove(player3);
        "".length();
        if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0) && Arena.lIlIlIlllll(hData.getObject(DataType.TEAM))) {
            Team team2 = (Team)hData.getObject(DataType.TEAM);
            team2.getPlayers().remove(player3);
            "".length();
            team2.getCached().remove(player3);
            "".length();
        }
        int n = this.players.contains(player3);
        this.players.remove(player3);
        "".length();
        if (Arena.lIlIlIllllI(this.isArenaState(ArenaState.INGAME) ? 1 : 0) && Arena.lIlIlIllllI(n)) {
            team = (Team)hData.getObject(DataType.TEAM);
            if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                hData.addInteger(DataType.TEAM_DEATHS, lllIIIIIl[3]);
                "".length();
                if (Arena.lIlIlIllllI(team.getTeamRevived().containsKey(player3.getUniqueId()) ? 1 : 0)) {
                    team.getTeamRevived().get(player3.getUniqueId()).destroy(llIlIIIll[lllIIIIIl[77]]);
                    "".length();
                    if (-" ".length() >= "  ".length()) {
                        return null;
                    }
                }
            } else if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.RANKED) ? 1 : 0)) {
                hData.addInteger(DataType.RANKED_DEATHS, lllIIIIIl[3]);
                "".length();
                "".length();
                if ("   ".length() <= 0) {
                    return null;
                }
            } else {
                hData.addInteger(DataType.SOLO_DEATHS, lllIIIIIl[3]);
                "".length();
            }
            if (Arena.lIlIlIllllI(this.getMobFriends().containsKey(player3) ? 1 : 0)) {
                this.mobFriends.get(player3).forEach(Entity::remove);
                this.getMobFriends().remove(player3);
                "".length();
            }
            if (Arena.lIlIlIllllI(this.mostWanted.equals(player3) ? 1 : 0)) {
                this.mostWanted = this.plugin.getGameManager().getMostWanted(this);
            }
            this.plugin.getTauntManager().getTaunt(hData.getString(DataType.TAUNT)).execute(player3, null);
            hData.stopTimePlayed(this.getArenaType());
            this.checkWin(player3);
        }
        if (!Arena.lIlIllIIIlI(this.isArenaState(ArenaState.WAITTING) ? 1 : 0) || !Arena.lIlIllIIIlI(this.isArenaState(ArenaState.FULL) ? 1 : 0) || Arena.lIlIlIllllI(this.isArenaState(ArenaState.STARTING) ? 1 : 0)) {
            if (Arena.lIlIlIllllI(this.started ? 1 : 0) && Arena.lIlIlIlllIl(this.players.size(), lllIIIIIl[1])) {
                this.arenaTask.reset();
                this.cached.forEach(player -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player);
                    player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[105]]).replace(llIlIIIll[lllIIIIIl[106]], String.valueOf(this.minPlayers - this.players.size()))));
                    if (Arena.lIlIlIlllll(this.cancelStartSound)) {
                        player.playSound(player.getLocation(), this.cancelStartSound, 1.0f, 1.0f);
                    }
                });
                this.setArenaState(ArenaState.WAITTING);
            }
            if (Arena.lIlIlIlllIl(this.players.size(), this.minPlayers) && Arena.lIlIlIllllI(this.arenaTask.getTaskID()) && Arena.lIlIllIIIlI(this.started ? 1 : 0)) {
                this.arenaTask.reset();
                this.cached.forEach(player -> {
                    HData hData = this.plugin.getGameManager().getData((Player)player);
                    player.sendMessage(this.plugin.text((Player)player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[103]]).replace(llIlIIIll[lllIIIIIl[104]], String.valueOf(this.minPlayers - this.players.size()))));
                    if (Arena.lIlIlIlllll(this.cancelStartSound)) {
                        player.playSound(player.getLocation(), this.cancelStartSound, 1.0f, 1.0f);
                    }
                });
                this.setArenaState(ArenaState.WAITTING);
            }
            if (Arena.lIlIlIlllll(hData.getObject(DataType.ARENA_SPAWN)) && (!Arena.lIlIlIllllI(this.lobby ? 1 : 0) || Arena.lIlIllIIllI(this.waitting))) {
                team = (Location)hData.getObject(DataType.ARENA_SPAWN);
                if (Arena.lIlIlIllllI(this.isArenaType(ArenaType.TEAM) ? 1 : 0) && Arena.lIlIlIlllll(hData.getObject(DataType.TEAM))) {
                    Team team3 = (Team)hData.getObject(DataType.TEAM);
                    team3.getSpawns().remove(team);
                    "".length();
                    "".length();
                    if ("  ".length() <= 0) {
                        return null;
                    }
                } else {
                    this.getUsingSpawn((Location)team).setUsed(lllIIIIIl[2]);
                    "".length();
                }
                this.plugin.getCagesManager().getCage(hData.getString(DataType.CAGE)).remove(team.clone(), lllIIIIIl[3], this.cages.get(player3.getUniqueId()));
            }
            this.cached.forEach(player2 -> {
                HData hData = this.plugin.getGameManager().getData((Player)player2);
                player2.sendMessage(this.plugin.text((Player)player2, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(llIlIIIll[lllIIIIIl[101]]).replace(llIlIIIll[lllIIIIIl[102]], player3.getName())));
                if (Arena.lIlIlIlllll(this.quitSound)) {
                    player2.playSound(player2.getLocation(), this.quitSound, 1.0f, 1.0f);
                }
            });
        }
        SpectatorListener.getInstance().getSpectator().remove(player3);
        "".length();
        this.spectators.remove(player3);
        "".length();
        hData.resetGame();
        if (Arena.lIlIlIllllI(this.plugin.getGameManager().isBungeemode() ? 1 : 0)) {
            this.plugin.getGameManager().connect(player3, this.plugin.getSettings().getString(llIlIIIll[lllIIIIIl[78]]));
            "".length();
            if (" ".length() <= 0) {
                return null;
            }
        } else {
            player3.teleport(this.plugin.getGameManager().getSpawn());
            "".length();
        }
        hData.getInventoryData().load(player3);
        this.plugin.getBalloonManager().remove(player3);
        this.plugin.getServer().getPluginManager().callEvent((Event)new GameLeaveEvent(player3, this));
        return this;
    }

    public int getMaxPlayers() {
        return this.maxPlayers;
    }

    public void setStarted(boolean bl) {
        this.started = bl;
    }

    public void setMinPlayers(int n) {
        this.minPlayers = n;
    }
}

