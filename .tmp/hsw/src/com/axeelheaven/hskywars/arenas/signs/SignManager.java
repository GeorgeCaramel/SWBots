/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.arenas.signs;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.signs.HSign;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;

public class SignManager {
    private final /* synthetic */ HashMap<Location, HSign> data;
    private static final /* synthetic */ int[] lIIlIIIIIl;
    private static final /* synthetic */ String[] lIIIlllIIl;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ Random random;

    private static String llIlIllIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIIIIIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIIIIIl[0];
        while (SignManager.llIllIlIIII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((18 + 105 - 27 + 71 ^ 66 + 84 - 91 + 71) & (0x20 ^ 0x6A ^ (0x6C ^ 3) ^ -" ".length())) >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public Arena getRotateArena(ArenaType arenaType) {
        ArrayList arrayList = new ArrayList();
        this.plugin.getArenaManager().getArenas().values().forEach(arena -> {
            if (SignManager.llIllIIIlIl(this.arenaUsed((Arena)arena) ? 1 : 0) && SignManager.llIllIIIllI(arena.isArenaType(arenaType) ? 1 : 0) && SignManager.llIllIIIllI(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) && SignManager.llIllIlIIII(arena.getPlayers().size(), arena.getMaxPlayers())) {
                arrayList.add(arena);
                "".length();
            }
        });
        if (SignManager.llIllIIIllI(arrayList.isEmpty() ? 1 : 0)) {
            return null;
        }
        Collections.shuffle(arrayList);
        return (Arena)arrayList.get(this.random.nextInt(arrayList.size()));
    }

    public boolean arenaUsed(Arena arena) {
        Iterator<HSign> iterator = this.data.values().iterator();
        while (SignManager.llIllIIIllI(iterator.hasNext() ? 1 : 0)) {
            HSign hSign = iterator.next();
            if (SignManager.llIllIIllIl(hSign.getArena()) && SignManager.llIllIIllIl(arena) && SignManager.llIllIIlllI(hSign.getArena(), arena)) {
                return lIIlIIIIIl[1];
            }
            "".length();
            if (null == null) continue;
            return ((0x24 ^ 0x47) & ~(0x3B ^ 0x58)) != 0;
        }
        return lIIlIIIIIl[0];
    }

    private static String llIlIllIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIIIIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public SignManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.data = new HashMap();
        this.random = new Random();
        this.reload();
        this.start();
    }

    public void reload() {
        this.data.clear();
        if (SignManager.llIllIIIlIl(this.plugin.getSigns().isConfigurationSection(lIIIlllIIl[lIIlIIIIIl[0]]) ? 1 : 0)) {
            return;
        }
        Iterator iterator = this.plugin.getSigns().getConfigurationSection(lIIIlllIIl[lIIlIIIIIl[1]]).getKeys(lIIlIIIIIl[0]).iterator();
        while (SignManager.llIllIIIllI(iterator.hasNext() ? 1 : 0)) {
            HSign hSign;
            String string = (String)iterator.next();
            Location location = this.plugin.getUtil().getLocationFormString(this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(lIIIlllIIl[lIIlIIIIIl[2]]).append(string).append(lIIIlllIIl[lIIlIIIIIl[3]]))));
            if (SignManager.llIllIIIlll(location)) {
                "".length();
                if (null == null) continue;
                return;
            }
            if (SignManager.llIllIIIllI(this.plugin.getSigns().isSet(String.valueOf(new StringBuilder().append(lIIIlllIIl[lIIlIIIIIl[4]]).append(string).append(lIIIlllIIl[lIIlIIIIIl[5]]))) ? 1 : 0) && SignManager.llIllIIIllI(this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(lIIIlllIIl[lIIlIIIIIl[6]]).append(string).append(lIIIlllIIl[lIIlIIIIIl[7]]))).equalsIgnoreCase(lIIIlllIIl[lIIlIIIIIl[8]]) ? 1 : 0)) {
                hSign = new HSign(this.plugin, string, location, lIIlIIIIIl[1]);
                "".length();
                if (-" ".length() >= "   ".length()) {
                    return;
                }
            } else if (SignManager.llIllIIIllI(this.plugin.getSigns().getBoolean(String.valueOf(new StringBuilder().append(lIIIlllIIl[lIIlIIIIIl[9]]).append(string).append(lIIIlllIIl[lIIlIIIIIl[10]]))) ? 1 : 0)) {
                hSign = new HSign(this.plugin, string, location, ArenaType.valueOf(this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(lIIIlllIIl[lIIlIIIIIl[11]]).append(string).append(lIIIlllIIl[lIIlIIIIIl[12]]))).toUpperCase()));
                "".length();
                if (" ".length() == 0) {
                    return;
                }
            } else {
                Arena arena = this.plugin.getArenaManager().getArena(this.plugin.getSigns().getString(String.valueOf(new StringBuilder().append(lIIIlllIIl[lIIlIIIIIl[13]]).append(string).append(lIIIlllIIl[lIIlIIIIIl[14]]))));
                if (SignManager.llIllIIIlll(arena)) {
                    "".length();
                    if (null == null) continue;
                    return;
                }
                hSign = new HSign(this.plugin, string, location, arena);
            }
            this.data.put(location, hSign);
            "".length();
            "".length();
            if ("   ".length() <= "   ".length()) continue;
            return;
        }
    }

    private static void llIllIIIlII() {
        lIIlIIIIIl = new int[16];
        SignManager.lIIlIIIIIl[0] = (0x60 ^ 0x30 ^ (0xE3 ^ 0xA2)) & (48 + 62 - 87 + 137 ^ 63 + 8 - 69 + 175 ^ -" ".length());
        SignManager.lIIlIIIIIl[1] = " ".length();
        SignManager.lIIlIIIIIl[2] = "  ".length();
        SignManager.lIIlIIIIIl[3] = "   ".length();
        SignManager.lIIlIIIIIl[4] = 75 + 37 - -20 + 63 ^ 197 + 28 - 127 + 101;
        SignManager.lIIlIIIIIl[5] = 0x82 ^ 0x87;
        SignManager.lIIlIIIIIl[6] = " ".length() ^ (0x48 ^ 0x4F);
        SignManager.lIIlIIIIIl[7] = 0x54 ^ 0x3E ^ (0xF7 ^ 0x9A);
        SignManager.lIIlIIIIIl[8] = 0x21 ^ 0x29;
        SignManager.lIIlIIIIIl[9] = 0x43 ^ 0x4A;
        SignManager.lIIlIIIIIl[10] = 8 ^ 2;
        SignManager.lIIlIIIIIl[11] = 0xD ^ 6;
        SignManager.lIIlIIIIIl[12] = 0xFD ^ 0x8C ^ (0x3D ^ 0x40);
        SignManager.lIIlIIIIIl[13] = 0x47 ^ 0x4A;
        SignManager.lIIlIIIIIl[14] = 0x77 ^ 0x6A ^ (0x9F ^ 0x8C);
        SignManager.lIIlIIIIIl[15] = 0xF6 ^ 0x8A ^ (0x12 ^ 0x61);
    }

    private static boolean llIllIIlllI(Object object, Object object2) {
        return object == object2;
    }

    private static boolean llIllIIllIl(Object object) {
        return object != null;
    }

    private static boolean llIllIIllll(Object object, Object object2) {
        return object != object2;
    }

    static {
        SignManager.llIllIIIlII();
        SignManager.llIlIllIllI();
    }

    private static void llIlIllIllI() {
        lIIIlllIIl = new String[lIIlIIIIIl[15]];
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[0]] = SignManager.llIlIllIIlI("qGOCrN+qpRr80PWjhqk1SQ==", "CSwIT");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[1]] = SignManager.llIlIllIIll("UePEST3TUwMsXwSWcR8V5w==", "AAwmz");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[2]] = SignManager.llIlIllIIlI("e1mPBXEdjuhncR/tBk5tQg==", "tloHb");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[3]] = SignManager.llIlIllIIlI("mkELMpjIsLQjFRyB9lETrg==", "tuTSD");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[4]] = SignManager.llIlIllIlIl("IzcnJDYmNyo2bA==", "OXDEB");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[5]] = SignManager.llIlIllIIlI("aMTAAW3nCaU=", "aOxZo");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[6]] = SignManager.llIlIllIIll("37HDEtaTrOnxHv9c404GbA==", "uJENc");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[7]] = SignManager.llIlIllIIlI("d7my/S5ghq0=", "FzPJn");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[8]] = SignManager.llIlIllIIll("FPWXTXiZWA8=", "IiaqZ");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[9]] = SignManager.llIlIllIIll("SFe+LBP8J7LgZVzeplfq7g==", "UbgwM");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[10]] = SignManager.llIlIllIlIl("bCU+MBA2Mg==", "BWQDq");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[11]] = SignManager.llIlIllIIll("GFHpdZY/sHztTcpA+ktR7A==", "CDtfc");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[12]] = SignManager.llIlIllIIlI("2Rg3IzBxvKQ=", "ilKeE");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[13]] = SignManager.llIlIllIIlI("K8Bv/nA/J1WC+Vx1QrqI/w==", "brAcj");
        SignManager.lIIIlllIIl[SignManager.lIIlIIIIIl[14]] = SignManager.llIlIllIIlI("5RWYE30AvMY=", "hOaNo");
    }

    private static boolean llIllIIIlll(Object object) {
        return object == null;
    }

    private static boolean llIllIlIIII(int n, int n2) {
        return n < n2;
    }

    private static boolean llIllIIIllI(int n) {
        return n != 0;
    }

    private void start() {
        this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, () -> this.data.forEach((location, hSign) -> {
            hSign.update();
            "".length();
        }), 5L, 5L);
        "".length();
    }

    public Arena getRotateArena() {
        ArrayList arrayList = new ArrayList();
        this.plugin.getArenaManager().getArenas().values().forEach(arena -> {
            if (SignManager.llIllIIIlIl(this.arenaUsed((Arena)arena) ? 1 : 0) && SignManager.llIllIIIllI(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0) && SignManager.llIllIlIIII(arena.getPlayers().size(), arena.getMaxPlayers())) {
                arrayList.add(arena);
                "".length();
            }
        });
        if (SignManager.llIllIIIllI(arrayList.isEmpty() ? 1 : 0)) {
            return null;
        }
        Collections.shuffle(arrayList);
        return (Arena)arrayList.get(this.random.nextInt(arrayList.size()));
    }

    private static String llIlIllIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIIIIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIIIIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public boolean arenaUsed(HSign hSign, Arena arena) {
        Iterator<HSign> iterator = this.data.values().iterator();
        while (SignManager.llIllIIIllI(iterator.hasNext() ? 1 : 0)) {
            HSign hSign2 = iterator.next();
            if (SignManager.llIllIIllll(hSign2, hSign) && SignManager.llIllIIllIl(arena) && SignManager.llIllIIllIl(hSign2.getArena()) && SignManager.llIllIIlllI(hSign2.getArena(), arena)) {
                return lIIlIIIIIl[1];
            }
            "".length();
            if (((0x25 ^ 6 ^ (0x11 ^ 0x53)) & (0x2A ^ 0x1E ^ (0x7B ^ 0x2E) ^ -" ".length())) < "   ".length()) continue;
            return ((0x5D ^ 3 ^ (0xD0 ^ 0xB7)) & (86 + 61 - 63 + 63 ^ 123 + 109 - 225 + 163 ^ -" ".length())) != 0;
        }
        return lIIlIIIIIl[0];
    }

    public HashMap<Location, HSign> getData() {
        return this.data;
    }

    private static boolean llIllIIIlIl(int n) {
        return n == 0;
    }
}

