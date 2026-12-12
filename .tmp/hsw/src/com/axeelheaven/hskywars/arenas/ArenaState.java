/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.arenas;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class ArenaState
extends Enum<ArenaState> {
    public static final /* synthetic */ /* enum */ ArenaState LOADING;
    private static final /* synthetic */ String[] lIIlIll;
    public static final /* synthetic */ /* enum */ ArenaState WAITTING;
    public static final /* synthetic */ /* enum */ ArenaState STARTING;
    private static final /* synthetic */ int[] llIIIlI;
    public static final /* synthetic */ /* enum */ ArenaState INGAME;
    public static final /* synthetic */ /* enum */ ArenaState END;
    public static final /* synthetic */ /* enum */ ArenaState FULL;
    private static final /* synthetic */ ArenaState[] $VALUES;

    private static String llIlIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIlI[7]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static ArenaState valueOf(String string) {
        return Enum.valueOf(ArenaState.class, string);
    }

    private static void lIIIlIIII() {
        llIIIlI = new int[8];
        ArenaState.llIIIlI[0] = (0xD4 ^ 0x82) & ~(9 ^ 0x5F);
        ArenaState.llIIIlI[1] = " ".length();
        ArenaState.llIIIlI[2] = "  ".length();
        ArenaState.llIIIlI[3] = "   ".length();
        ArenaState.llIIIlI[4] = 150 + 45 - 6 + 4 ^ 26 + 193 - 183 + 161;
        ArenaState.llIIIlI[5] = 0x61 ^ 0x64;
        ArenaState.llIIIlI[6] = 0xA8 ^ 0xAE;
        ArenaState.llIIIlI[7] = 0x10 ^ 0x18;
    }

    static {
        ArenaState.lIIIlIIII();
        ArenaState.llIlIlIl();
        WAITTING = new ArenaState();
        FULL = new ArenaState();
        STARTING = new ArenaState();
        INGAME = new ArenaState();
        END = new ArenaState();
        LOADING = new ArenaState();
        ArenaState[] arenaStateArray = new ArenaState[llIIIlI[6]];
        arenaStateArray[ArenaState.llIIIlI[0]] = WAITTING;
        arenaStateArray[ArenaState.llIIIlI[1]] = FULL;
        arenaStateArray[ArenaState.llIIIlI[2]] = STARTING;
        arenaStateArray[ArenaState.llIIIlI[3]] = INGAME;
        arenaStateArray[ArenaState.llIIIlI[4]] = END;
        arenaStateArray[ArenaState.llIIIlI[5]] = LOADING;
        $VALUES = arenaStateArray;
    }

    private static String llIlIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIlIIIl(int n, int n2) {
        return n < n2;
    }

    private static void llIlIlIl() {
        lIIlIll = new String[llIIIlI[6]];
        ArenaState.lIIlIll[ArenaState.llIIIlI[0]] = ArenaState.llIlIIlI("WJ0jAYmKnpILmhk6XpyF2g==", "tdJjl");
        ArenaState.lIIlIll[ArenaState.llIIIlI[1]] = ArenaState.llIlIIll("DZ+nmMxKra8=", "dJpeH");
        ArenaState.lIIlIll[ArenaState.llIIIlI[2]] = ArenaState.llIlIlII("BBgAKyIeAgY=", "WLAyv");
        ArenaState.lIIlIll[ArenaState.llIIIlI[3]] = ArenaState.llIlIIlI("a224jxOz3Z4=", "XwihZ");
        ArenaState.lIIlIll[ArenaState.llIIIlI[4]] = ArenaState.llIlIIll("1Zq2RQvf3pM=", "GnlRZ");
        ArenaState.lIIlIll[ArenaState.llIIIlI[5]] = ArenaState.llIlIlII("KyIZIgEpKg==", "gmXfH");
    }

    public static ArenaState[] values() {
        return (ArenaState[])$VALUES.clone();
    }

    private static String llIlIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIlI[0];
        while (ArenaState.lIIIlIIIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0xB0 ^ 0xB4) >= " ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

