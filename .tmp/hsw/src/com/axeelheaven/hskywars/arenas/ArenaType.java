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

public final class ArenaType
extends Enum<ArenaType> {
    public static final /* synthetic */ /* enum */ ArenaType SOLO;
    private static final /* synthetic */ ArenaType[] $VALUES;
    private static final /* synthetic */ String[] lIlIIIIl;
    public static final /* synthetic */ /* enum */ ArenaType TEAM;
    private static final /* synthetic */ int[] lIlIlllI;
    public static final /* synthetic */ /* enum */ ArenaType RANKED;

    private static void llllIIIlI() {
        lIlIlllI = new int[5];
        ArenaType.lIlIlllI[0] = (0x76 ^ 0x23 ^ (0x79 ^ 0x1A)) & (0x75 ^ 0x6E ^ (0x97 ^ 0xBA) ^ -" ".length());
        ArenaType.lIlIlllI[1] = " ".length();
        ArenaType.lIlIlllI[2] = "  ".length();
        ArenaType.lIlIlllI[3] = "   ".length();
        ArenaType.lIlIlllI[4] = 0x16 ^ 0x3D ^ (0x29 ^ 0xA);
    }

    private static String lllIIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlllI[4]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        ArenaType.llllIIIlI();
        ArenaType.lllIIlllI();
        SOLO = new ArenaType();
        TEAM = new ArenaType();
        RANKED = new ArenaType();
        ArenaType[] arenaTypeArray = new ArenaType[lIlIlllI[3]];
        arenaTypeArray[ArenaType.lIlIlllI[0]] = SOLO;
        arenaTypeArray[ArenaType.lIlIlllI[1]] = TEAM;
        arenaTypeArray[ArenaType.lIlIlllI[2]] = RANKED;
        $VALUES = arenaTypeArray;
    }

    private static String lllIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static ArenaType[] values() {
        return (ArenaType[])$VALUES.clone();
    }

    private static void lllIIlllI() {
        lIlIIIIl = new String[lIlIlllI[3]];
        ArenaType.lIlIIIIl[ArenaType.lIlIlllI[0]] = ArenaType.lllIIllII("iu0ECE4fAXw=", "qSvJZ");
        ArenaType.lIlIIIIl[ArenaType.lIlIlllI[1]] = ArenaType.lllIIllIl("mrDqz93ngQU=", "hCAvk");
        ArenaType.lIlIIIIl[ArenaType.lIlIlllI[2]] = ArenaType.lllIIllIl("FIccSUbabII=", "BjRsI");
    }

    public static ArenaType valueOf(String string) {
        return Enum.valueOf(ArenaType.class, string);
    }
}

