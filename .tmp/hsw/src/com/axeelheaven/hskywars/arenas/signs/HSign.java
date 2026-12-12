/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.Sign
 *  org.bukkit.material.Sign
 */
package com.axeelheaven.hskywars.arenas.signs;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;

public class HSign {
    private static final /* synthetic */ int[] llIIllIlI;
    private /* synthetic */ Arena arena;
    private final /* synthetic */ boolean rotate;
    private /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ Location location;
    private final /* synthetic */ String section;
    private final /* synthetic */ boolean random;
    private static final /* synthetic */ String[] llIIIIIIl;
    private final /* synthetic */ ArenaType arenaType;

    private void searching() {
        Sign sign = (Sign)this.location.getBlock().getState();
        int n = llIIllIlI[1];
        while (HSign.lIIllIIIllI(n, sign.getLines().length)) {
            sign.setLine(n, this.plugin.text(this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(llIIIIIIl[llIIllIlI[12]]).append(n)))));
            ++n;
            "".length();
            if (-" ".length() <= ((0xAF ^ 0x85 ^ (0x49 ^ 0x22)) & (0x78 ^ 0x65 ^ (0x68 ^ 0x34) ^ -" ".length()))) continue;
            return;
        }
        if (HSign.lIIllIIIIIl(this.rotate ? 1 : 0)) {
            this.arena = null;
        }
        sign.update();
        "".length();
    }

    public HSign(HSkyWars hSkyWars, String string, Location location, ArenaType arenaType) {
        this.location = location;
        this.plugin = hSkyWars;
        this.rotate = llIIllIlI[0];
        this.arenaType = arenaType;
        this.section = string;
        this.random = llIIllIlI[1];
    }

    private static boolean lIIllIIIllI(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIllIIIIIl(int n) {
        return n != 0;
    }

    private void updateBlock() {
        String[] stringArray;
        Block block = this.location.getBlock().getRelative(((org.bukkit.material.Sign)this.location.getBlock().getState().getData()).getAttachedFace());
        if (HSign.lIIllIIIIlI(this.arena)) {
            stringArray = this.plugin.getSigns().getString(llIIIIIIl[llIIllIlI[1]]).split(llIIIIIIl[llIIllIlI[0]]);
            "".length();
            if (-"   ".length() > 0) {
                return;
            }
        } else {
            stringArray = this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(llIIIIIIl[llIIllIlI[2]]).append(this.arena.getArenaState().toString().toLowerCase()))).split(llIIIIIIl[llIIllIlI[3]]);
        }
        block.setType(Material.matchMaterial((String)stringArray[llIIllIlI[1]]));
        block.setData(Byte.parseByte(stringArray[llIIllIlI[0]]));
    }

    private static boolean lIIllIIIIlI(Object object) {
        return object == null;
    }

    public boolean isRotate() {
        return this.rotate;
    }

    private static boolean lIIlIllllll(Object object) {
        return object != null;
    }

    public String getSection() {
        return this.section;
    }

    private void normal() {
        Sign sign = (Sign)this.location.getBlock().getState();
        int n = llIIllIlI[1];
        while (HSign.lIIllIIIllI(n, sign.getLines().length)) {
            sign.setLine(n, this.plugin.text(this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(llIIIIIIl[llIIllIlI[4]]).append(n))).replace(llIIIIIIl[llIIllIlI[5]], String.valueOf(this.arena.getMaxPlayers())).replace(llIIIIIIl[llIIllIlI[6]], String.valueOf(this.arena.getPlayers().size())).replace(llIIIIIIl[llIIllIlI[7]], this.plugin.getMessages(null).getString(String.valueOf(new StringBuilder().append(llIIIIIIl[llIIllIlI[8]]).append(this.arena.getArenaType().toString())))).replace(llIIIIIIl[llIIllIlI[9]], this.arena.getName()).replace(llIIIIIIl[llIIllIlI[10]], this.plugin.getMessages(null).getString(String.valueOf(new StringBuilder().append(llIIIIIIl[llIIllIlI[11]]).append(this.arena.getArenaState().toString()))))));
            ++n;
            "".length();
            if (-" ".length() <= "   ".length()) continue;
            return;
        }
        sign.update();
        "".length();
    }

    private static String lIIIllllIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIllIlI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIllIlI[1];
        while (HSign.lIIllIIIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public ArenaType getArenaType() {
        return this.arenaType;
    }

    private static String lIIIllllIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HSkyWars getPlugin() {
        return this.plugin;
    }

    static {
        HSign.lIIlIllllIl();
        HSign.lIIIllllllI();
    }

    public Arena getArena() {
        return this.arena;
    }

    public boolean isRandom() {
        return this.random;
    }

    public HSign(HSkyWars hSkyWars, String string, Location location, Arena arena) {
        this.location = location;
        this.plugin = hSkyWars;
        this.rotate = llIIllIlI[1];
        this.arena = arena;
        this.arenaType = arena.getArenaType();
        this.section = string;
        this.random = llIIllIlI[1];
    }

    public void setPlugin(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
    }

    private static void lIIlIllllIl() {
        llIIllIlI = new int[14];
        HSign.llIIllIlI[0] = " ".length();
        HSign.llIIllIlI[1] = (0x4F ^ 0x17) & ~(0x63 ^ 0x3B);
        HSign.llIIllIlI[2] = "  ".length();
        HSign.llIIllIlI[3] = "   ".length();
        HSign.llIIllIlI[4] = 0x5C ^ 0x6D ^ (0x26 ^ 0x13);
        HSign.llIIllIlI[5] = 0x5F ^ 0x5A;
        HSign.llIIllIlI[6] = 0x35 ^ 0x33;
        HSign.llIIllIlI[7] = 0x87 ^ 0x80;
        HSign.llIIllIlI[8] = 0x58 ^ 0x50;
        HSign.llIIllIlI[9] = 119 + 81 - 191 + 177 ^ 126 + 65 - 59 + 47;
        HSign.llIIllIlI[10] = 96 + 140 - 182 + 151 ^ 41 + 136 - 86 + 108;
        HSign.llIIllIlI[11] = 0x50 ^ 0x5B;
        HSign.llIIllIlI[12] = 0x28 ^ 0x24;
        HSign.llIIllIlI[13] = 67 + 69 - 119 + 121 ^ 43 + 87 - 110 + 115;
    }

    private static void lIIIllllllI() {
        llIIIIIIl = new String[llIIllIlI[13]];
        HSign.llIIIIIIl[HSign.llIIllIlI[1]] = HSign.lIIIlllIllI("KJrH0O7NvYYDXwcRmyPDaLtcBRz5aGOK", "yIJjJ");
        HSign.llIIIIIIl[HSign.llIIllIlI[0]] = HSign.lIIIlllIllI("/Rh8o/bH85U=", "XNzyN");
        HSign.llIIIIIIl[HSign.llIIllIlI[2]] = HSign.lIIIllllIII("IrEToeavKOSCTR5VxzmToV9QpDU5+HMv", "svCzA");
        HSign.llIIIIIIl[HSign.llIIllIlI[3]] = HSign.lIIIlllIllI("9qvuQ9ngCUs=", "XNfHf");
        HSign.llIIIIIIl[HSign.llIIllIlI[4]] = HSign.lIIIllllIII("7Dc6a/Cgc2pMnrX4z7EXUiBp7eIJ0hY8", "oXfdn");
        HSign.llIIIIIIl[HSign.llIIllIlI[5]] = HSign.lIIIllllIlI("cCQtFRA8JS0UKj46cg==", "LILmO");
        HSign.llIIIIIIl[HSign.llIIllIlI[6]] = HSign.lIIIlllIllI("4ECFT+OEJOWt0+c/FQIzOA==", "vHxhf");
        HSign.llIIIIIIl[HSign.llIIllIlI[7]] = HSign.lIIIlllIllI("JiiRmEtar9MXRkjQlKDBEQ==", "wJJba");
        HSign.llIIIIIIl[HSign.llIIllIlI[8]] = HSign.lIIIlllIllI("ZrlgG/rxJoujCjz0frNNNA==", "BTWWi");
        HSign.llIIIIIIl[HSign.llIIllIlI[9]] = HSign.lIIIllllIII("gopf2npNLYQ=", "WJNVY");
        HSign.llIIIIIIl[HSign.llIIllIlI[10]] = HSign.lIIIllllIII("kxaNubiqQ4nmpTd7H+LbYA==", "uoPgN");
        HSign.llIIIIIIl[HSign.llIIllIlI[11]] = HSign.lIIIllllIII("GY1Bl/qwRmLL6+ckFHRCFJbw2FTyhAjX", "TLRhp");
        HSign.llIIIIIIl[HSign.llIIllIlI[12]] = HSign.lIIIllllIlI("EAsxNwENCTZtGwYPNyAACgAibQQKACA=", "cnECh");
    }

    private static boolean lIIllIIIIII(int n) {
        return n == 0;
    }

    private static String lIIIlllIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIllIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HSign update() {
        if (HSign.lIIlIllllll(this.location.getBlock()) && (!HSign.lIIllIIIIII(this.location.getBlock().getType().equals((Object)Material.SIGN) ? 1 : 0) || !HSign.lIIllIIIIII(this.location.getBlock().getType().equals((Object)Material.WALL_SIGN) ? 1 : 0) || HSign.lIIllIIIIIl(this.location.getBlock().getType().equals((Object)Material.SIGN_POST) ? 1 : 0))) {
            if (HSign.lIIllIIIIIl(this.rotate ? 1 : 0)) {
                Arena arena;
                if (HSign.lIIllIIIIII(this.random ? 1 : 0)) {
                    arena = this.plugin.getSignManager().getRotateArena(this.arenaType);
                    "".length();
                    if (-"   ".length() >= 0) {
                        return null;
                    }
                } else {
                    arena = this.plugin.getSignManager().getRotateArena();
                }
                if (HSign.lIIllIIIIII(this.plugin.getSignManager().arenaUsed(this, arena) ? 1 : 0) && HSign.lIIlIllllll(arena) && HSign.lIIllIIIIlI(this.arena)) {
                    this.arena = arena;
                }
            }
            if (HSign.lIIllIIIIlI(this.arena)) {
                this.searching();
                this.updateBlock();
                return this;
            }
            if (HSign.lIIllIIIIIl(this.plugin.getSignManager().arenaUsed(this, this.arena) ? 1 : 0)) {
                this.searching();
                this.updateBlock();
                return this;
            }
            if (HSign.lIIllIIIIIl(this.rotate ? 1 : 0) && HSign.lIIllIIIIII(this.arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) && HSign.lIIllIIIIII(this.arena.isArenaState(ArenaState.STARTING) ? 1 : 0)) {
                this.searching();
                this.updateBlock();
                return this;
            }
            this.normal();
            this.updateBlock();
        }
        return this;
    }

    public void setArena(Arena arena) {
        this.arena = arena;
    }

    public Location getLocation() {
        return this.location;
    }

    public HSign(HSkyWars hSkyWars, String string, Location location, boolean bl) {
        this.location = location;
        this.plugin = hSkyWars;
        this.rotate = llIIllIlI[0];
        this.section = string;
        this.random = bl;
        this.arenaType = null;
    }
}

