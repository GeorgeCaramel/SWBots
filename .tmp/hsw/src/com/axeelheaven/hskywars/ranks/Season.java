/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.ranks;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class Season {
    private /* synthetic */ int season;
    private static final /* synthetic */ int[] llIlIlIll;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ long time;
    private static final /* synthetic */ String[] llIlIlIII;
    private /* synthetic */ Hologram hologram;

    public void createHologram(Location location) {
        if (Season.lIIlllllIIl(this.hologram)) {
            this.hologram.delete();
        }
        this.hologram = this.plugin.getHologramManager().createHologram(location);
        Bukkit.getOnlinePlayers().forEach(player -> {
            this.hologram.setLines((Player)player, this.getLines((Player)player)).update((Player)player);
            "".length();
        });
    }

    private static boolean lIIlllllIII(Object object) {
        return object == null;
    }

    private static String lIIlllIllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIlIlIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIlIlIll[0];
        while (Season.lIIllllllII(n3, n2)) {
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

    public void setHologram(Hologram hologram) {
        this.hologram = hologram;
    }

    public Hologram getHologram() {
        return this.hologram;
    }

    static {
        Season.lIIllllIllI();
        Season.lIIllllIIIl();
    }

    private static String lIIllllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIlIlIll[6]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIlIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public long getTime() {
        return this.time;
    }

    public Season(HSkyWars hSkyWars, int n, long l) {
        this.season = n;
        this.time = l;
        this.plugin = hSkyWars;
        if (Season.lIIllllIlll(this.plugin.getSettings().isSet(llIlIlIII[llIlIlIll[0]]) ? 1 : 0)) {
            Location location = this.plugin.getUtil().getLocationFormString(this.plugin.getSettings().getString(llIlIlIII[llIlIlIll[1]]));
            if (Season.lIIlllllIII(location)) {
                return;
            }
            this.createHologram(location);
        }
    }

    public void setTime(long l) {
        this.time = l;
    }

    public HSkyWars getPlugin() {
        return this.plugin;
    }

    public void updateHologram() {
        if (Season.lIIlllllIIl(this.hologram)) {
            Bukkit.getOnlinePlayers().forEach(player -> {
                this.hologram.setLines((Player)player, this.getLines((Player)player)).update((Player)player);
                "".length();
            });
        }
    }

    public void setSeason(int n) {
        this.season = n;
    }

    private static void lIIllllIIIl() {
        llIlIlIII = new String[llIlIlIll[5]];
        Season.llIlIlIII[Season.llIlIlIll[0]] = Season.lIIlllIllII("Ix4tDgUmHiAcXzwULxweIQ==", "OqNoq");
        Season.llIlIlIII[Season.llIlIlIll[1]] = Season.lIIlllIllIl("jYJW9hsmNJbwSV/0dHm2MR805JAaXHJ7", "sqdov");
        Season.llIlIlIII[Season.llIlIlIll[2]] = Season.lIIlllIllII("ADkdAxUaNxwfXBszEB8dBg==", "hVqlr");
        Season.llIlIlIII[Season.llIlIlIll[3]] = Season.lIIllllIIII("/VA+KcRwRCoIBGKKFFm5aA==", "Hjoyg");
        Season.llIlIlIII[Season.llIlIlIll[4]] = Season.lIIlllIllII("RhYtOToVCxcsIBcAFzQsHBF2", "zeHXI");
    }

    private static boolean lIIlllllIIl(Object object) {
        return object != null;
    }

    private static void lIIllllIllI() {
        llIlIlIll = new int[7];
        Season.llIlIlIll[0] = (105 + 82 - 182 + 193 ^ 47 + 70 - 94 + 133) & (0x2D ^ 0x3C ^ (0x8C ^ 0xC7) ^ -" ".length());
        Season.llIlIlIll[1] = " ".length();
        Season.llIlIlIll[2] = "  ".length();
        Season.llIlIlIll[3] = "   ".length();
        Season.llIlIlIll[4] = 2 + 31 - -34 + 70 ^ 113 + 104 - 148 + 72;
        Season.llIlIlIll[5] = 0x2C ^ 0x69 ^ (0xC ^ 0x4C);
        Season.llIlIlIll[6] = 91 + 80 - 92 + 79 ^ 64 + 45 - 3 + 44;
    }

    public int getSeason() {
        return this.season;
    }

    public List<String> getLines(Player player) {
        ArrayList<String> arrayList = new ArrayList<String>();
        HData hData = this.plugin.getGameManager().getData(player);
        Iterator<String> iterator = this.plugin.getMessages(hData.getString(DataType.LANG)).getStringList(llIlIlIII[llIlIlIll[2]]).iterator();
        while (Season.lIIllllIlll(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            arrayList.add(this.plugin.text(string.replace(llIlIlIII[llIlIlIll[3]], String.valueOf(this.season)).replace(llIlIlIII[llIlIlIll[4]], this.plugin.getUtil().formatTime((int)((this.time - System.currentTimeMillis()) / 1000L), hData.getString(DataType.LANG)))));
            "".length();
            "".length();
            if ("   ".length() != "  ".length()) continue;
            return null;
        }
        return arrayList;
    }

    private static boolean lIIllllIlll(int n) {
        return n != 0;
    }

    private static String lIIlllIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIlIlIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIllllllII(int n, int n2) {
        return n < n2;
    }
}

