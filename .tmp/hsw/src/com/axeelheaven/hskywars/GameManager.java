/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.cages.HCageEdit;
import com.axeelheaven.hskywars.util.Corners;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class GameManager {
    private final /* synthetic */ List<Player> editing;
    private final /* synthetic */ HashMap<Player, ArenaType> arenasMenu;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Player, HData> data;
    private final /* synthetic */ boolean teamBalancer;
    private static final /* synthetic */ String[] llIllIl;
    private final /* synthetic */ HashMap<Player, HCageEdit> cages;
    private /* synthetic */ Location spawn;
    private /* synthetic */ Location previewLocation;
    private /* synthetic */ Location cosmeticLocation;
    private final /* synthetic */ HashMap<Player, Object> inPreview;
    private final /* synthetic */ HashMap<Player, Corners> editWaitting;
    private static final /* synthetic */ int[] lllIIlI;
    private final /* synthetic */ boolean bungeemode;
    private final /* synthetic */ HashMap<Player, Arena> setup;
    private final /* synthetic */ List<Player> hologramsRemove;

    private static boolean lIlIIIlIl(int n) {
        return n == 0;
    }

    public boolean isTeamBalancer() {
        return this.teamBalancer;
    }

    private static boolean lIlIIIllI(int n, int n2) {
        return n < n2;
    }

    private static void lIlIIIIll() {
        lllIIlI = new int[10];
        GameManager.lllIIlI[0] = (0xE7 ^ 0x8D ^ (0x3A ^ 9)) & (0x6B ^ 0x3A ^ (0x33 ^ 0x3B) ^ -" ".length());
        GameManager.lllIIlI[1] = " ".length();
        GameManager.lllIIlI[2] = "  ".length();
        GameManager.lllIIlI[3] = "   ".length();
        GameManager.lllIIlI[4] = 98 + 159 - 236 + 147 ^ 119 + 125 - 146 + 74;
        GameManager.lllIIlI[5] = 0xB2 ^ 0xB7;
        GameManager.lllIIlI[6] = 0x9A ^ 0x9C;
        GameManager.lllIIlI[7] = 0x6B ^ 0x6C;
        GameManager.lllIIlI[8] = 0x3F ^ 0x37;
        GameManager.lllIIlI[9] = 0x7C ^ 0x1D ^ (0x57 ^ 0x3F);
    }

    private static void lIIllllIl() {
        llIllIl = new String[lllIIlI[9]];
        GameManager.llIllIl[GameManager.lllIIlI[0]] = GameManager.lIIlIllll("n7PBB/mTWkPD/Z/g3mQeWmr/DNpKNl3g", "UDkcd");
        GameManager.llIllIl[GameManager.lllIIlI[1]] = GameManager.lIIllIIII("RfRSs/g6R0Si1UHW1ZxWpx8Y6Nb7pH+l", "yCgdM");
        GameManager.llIllIl[GameManager.lllIIlI[2]] = GameManager.lIIllIIII("nASU9O4u5NsBmpbk6XVVMdJCzt8t4FCWZYyA787RTQA=", "xsZgj");
        GameManager.llIllIl[GameManager.lllIIlI[3]] = GameManager.lIIllIIII("PklTGoGg/Mu42GpK6CVUd3BTvkNNqBEHGe3aJQcYDpo=", "IdFFY");
        GameManager.llIllIl[GameManager.lllIIlI[4]] = GameManager.lIIlIllll("KA+R60b840b8wsl4Or5jGaJcnzYRHI5q", "WmDCV");
        GameManager.llIllIl[GameManager.lllIIlI[5]] = GameManager.lIIllIIII("O+dncLFKYmg=", "ZSmuq");
        GameManager.llIllIl[GameManager.lllIIlI[6]] = GameManager.lIIlIllll("WooxWsF5zBMOoCLLLyeisQ==", "sZybT");
        GameManager.llIllIl[GameManager.lllIIlI[7]] = GameManager.lIIlIllll("iAVhtSwmTffz0lF52ZyiBhO7sBvWx6o13XB4HARrCew74kP/JIvtsw==", "uwiAS");
        GameManager.llIllIl[GameManager.lllIIlI[8]] = GameManager.lIIllllII("TmhZ", "lDyhU");
    }

    public Player getMostWanted(Arena arena) {
        if (!GameManager.lIlIIIlIl(arena.getPlayers().isEmpty() ? 1 : 0) || GameManager.lIlIIIllI(arena.getPlayers().size(), lllIIlI[2])) {
            return null;
        }
        ArrayList<Player> arrayList = new ArrayList<Player>(arena.getPlayers());
        Collections.shuffle(arrayList);
        Player player = (Player)arrayList.get(new Random().nextInt(arrayList.size()));
        if (GameManager.lIlIIIlll(arena.getSpectators().contains(player) ? 1 : 0) && GameManager.lIlIIIlIl(arena.getPlayers().contains(player) ? 1 : 0)) {
            return this.getMostWanted(arena);
        }
        return player;
    }

    public HData getData(Player player) {
        if (GameManager.lIlIIIlIl(this.data.containsKey(player) ? 1 : 0)) {
            this.data.put(player, new HData(this.plugin, player));
            "".length();
            this.plugin.getDatabaseInterface().load(this.plugin.getGameManager().getData(player), player.getUniqueId());
        }
        return this.data.get(player);
    }

    public HashMap<Player, Corners> getEditWaitting() {
        return this.editWaitting;
    }

    private static String lIIllllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIlI[0];
        while (GameManager.lIlIIIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public List<Player> getHologramsRemove() {
        return this.hologramsRemove;
    }

    static {
        GameManager.lIlIIIIll();
        GameManager.lIIllllIl();
    }

    private static boolean lIlIIIlll(int n) {
        return n != 0;
    }

    public Location getSpawn() {
        return this.spawn;
    }

    public void connect(Player player, String string) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(llIllIl[lllIIlI[5]]);
            dataOutputStream.writeUTF(string);
            player.sendPluginMessage((Plugin)this.plugin, llIllIl[lllIIlI[6]], byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.close();
            dataOutputStream.close();
            "".length();
        }
        catch (IOException iOException) {
            player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(llIllIl[lllIIlI[7]]).append(string).append(llIllIl[lllIIlI[8]]).append(iOException.getMessage())));
        }
        if (((79 + 50 - 62 + 107 ^ 121 + 70 - 127 + 86) & (0xD0 ^ 0xC1 ^ (1 ^ 0x28) ^ -" ".length())) < 0) {
            return;
        }
    }

    public Location getCosmeticLocation() {
        return this.cosmeticLocation;
    }

    public HashMap<Player, ArenaType> getArenasMenu() {
        return this.arenasMenu;
    }

    public void setSpawn(Location location) {
        this.spawn = location;
    }

    public HashMap<Player, HData> getData() {
        return this.data;
    }

    public void setCosmeticLocation(Location location) {
        this.cosmeticLocation = location;
    }

    public void setPreviewLocation(Location location) {
        this.previewLocation = location;
    }

    public Location getPreviewLocation() {
        return this.previewLocation;
    }

    public HashMap<Player, Object> getInPreview() {
        return this.inPreview;
    }

    public HashMap<Player, Arena> getSetup() {
        return this.setup;
    }

    private static String lIIllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HashMap<Player, HCageEdit> getCages() {
        return this.cages;
    }

    private static String lIIlIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public GameManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.setup = new HashMap();
        this.data = new HashMap();
        this.arenasMenu = new HashMap();
        this.editWaitting = new HashMap();
        this.inPreview = new HashMap();
        this.editing = new ArrayList<Player>();
        this.hologramsRemove = new ArrayList<Player>();
        this.cages = new HashMap();
        this.bungeemode = hSkyWars.getSettings().getBoolean(llIllIl[lllIIlI[0]]);
        this.spawn = hSkyWars.getUtil().getLocationFormString(hSkyWars.getConfig().getString(llIllIl[lllIIlI[1]]));
        this.previewLocation = hSkyWars.getUtil().getLocationFormString(hSkyWars.getConfig().getString(llIllIl[lllIIlI[2]]));
        this.cosmeticLocation = hSkyWars.getUtil().getLocationFormString(hSkyWars.getConfig().getString(llIllIl[lllIIlI[3]]));
        this.teamBalancer = hSkyWars.getSettings().getBoolean(llIllIl[lllIIlI[4]]);
    }

    public boolean isBungeemode() {
        return this.bungeemode;
    }

    public List<Player> getEditing() {
        return this.editing;
    }
}

