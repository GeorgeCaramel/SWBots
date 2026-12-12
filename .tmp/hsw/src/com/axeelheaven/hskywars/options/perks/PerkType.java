/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.perks;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class PerkType
extends Enum<PerkType> {
    public static final /* synthetic */ /* enum */ PerkType FALL_REDUCTION;
    public static final /* synthetic */ /* enum */ PerkType LUCK_CHARM;
    public static final /* synthetic */ /* enum */ PerkType ROBBERY;
    private static final /* synthetic */ PerkType[] $VALUES;
    public static final /* synthetic */ /* enum */ PerkType INSTANT_SMELTING;
    public static final /* synthetic */ /* enum */ PerkType FIRE_REDUCTION;
    public static final /* synthetic */ /* enum */ PerkType JUGGERNAUT;
    public static final /* synthetic */ /* enum */ PerkType RESISTANCE_BOOST;
    public static final /* synthetic */ /* enum */ PerkType TRIPLE_ARROW;
    public static final /* synthetic */ /* enum */ PerkType BULLDOZER;
    private static final /* synthetic */ String[] lIlIllIII;
    public static final /* synthetic */ /* enum */ PerkType FIRE_ARROW;
    public static final /* synthetic */ /* enum */ PerkType BRIDGER;
    private static final /* synthetic */ int[] llIllllII;
    public static final /* synthetic */ /* enum */ PerkType NOURISHMENT;
    public static final /* synthetic */ /* enum */ PerkType FROST;
    public static final /* synthetic */ /* enum */ PerkType RECOVERY_ARROW;

    static {
        PerkType.lIlIIlllllI();
        PerkType.lIIIIIIIIII();
        FALL_REDUCTION = new PerkType();
        TRIPLE_ARROW = new PerkType();
        JUGGERNAUT = new PerkType();
        LUCK_CHARM = new PerkType();
        FIRE_ARROW = new PerkType();
        RECOVERY_ARROW = new PerkType();
        BULLDOZER = new PerkType();
        NOURISHMENT = new PerkType();
        INSTANT_SMELTING = new PerkType();
        RESISTANCE_BOOST = new PerkType();
        FIRE_REDUCTION = new PerkType();
        FROST = new PerkType();
        BRIDGER = new PerkType();
        ROBBERY = new PerkType();
        PerkType[] perkTypeArray = new PerkType[llIllllII[14]];
        perkTypeArray[PerkType.llIllllII[0]] = FALL_REDUCTION;
        perkTypeArray[PerkType.llIllllII[1]] = TRIPLE_ARROW;
        perkTypeArray[PerkType.llIllllII[2]] = JUGGERNAUT;
        perkTypeArray[PerkType.llIllllII[3]] = LUCK_CHARM;
        perkTypeArray[PerkType.llIllllII[4]] = FIRE_ARROW;
        perkTypeArray[PerkType.llIllllII[5]] = RECOVERY_ARROW;
        perkTypeArray[PerkType.llIllllII[6]] = BULLDOZER;
        perkTypeArray[PerkType.llIllllII[7]] = NOURISHMENT;
        perkTypeArray[PerkType.llIllllII[8]] = INSTANT_SMELTING;
        perkTypeArray[PerkType.llIllllII[9]] = RESISTANCE_BOOST;
        perkTypeArray[PerkType.llIllllII[10]] = FIRE_REDUCTION;
        perkTypeArray[PerkType.llIllllII[11]] = FROST;
        perkTypeArray[PerkType.llIllllII[12]] = BRIDGER;
        perkTypeArray[PerkType.llIllllII[13]] = ROBBERY;
        $VALUES = perkTypeArray;
    }

    private static void lIlIIlllllI() {
        llIllllII = new int[15];
        PerkType.llIllllII[0] = (0x3E ^ 0x24) & ~(0x59 ^ 0x43);
        PerkType.llIllllII[1] = " ".length();
        PerkType.llIllllII[2] = "  ".length();
        PerkType.llIllllII[3] = "   ".length();
        PerkType.llIllllII[4] = 0xC4 ^ 0x83 ^ (0x5D ^ 0x1E);
        PerkType.llIllllII[5] = 0x39 ^ 0x3F ^ "   ".length();
        PerkType.llIllllII[6] = 0x28 ^ 0x2E;
        PerkType.llIllllII[7] = 0xA5 ^ 0xA2;
        PerkType.llIllllII[8] = 0x46 ^ 0 ^ (0x33 ^ 0x7D);
        PerkType.llIllllII[9] = 0xB8 ^ 0xB1;
        PerkType.llIllllII[10] = 0x75 ^ 0x7F;
        PerkType.llIllllII[11] = 0x1E ^ 0x15;
        PerkType.llIllllII[12] = 0x38 ^ 0x4D ^ (0xEA ^ 0x93);
        PerkType.llIllllII[13] = 0x72 ^ 0x7F;
        PerkType.llIllllII[14] = 128 + 85 - 125 + 59 ^ 136 + 21 - 48 + 48;
    }

    private static String llllllIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIllllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llllllIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIllllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIllllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIIIIIIIIII() {
        lIlIllIII = new String[llIllllII[14]];
        PerkType.lIlIllIII[PerkType.llIllllII[0]] = PerkType.llllllIlII("HgIWCjcKBh4TKwwKFQg=", "XCZFh");
        PerkType.lIlIllIII[PerkType.llIllllII[1]] = PerkType.llllllIlII("IRoPIzQwFwchKjof", "uHFsx");
        PerkType.lIlIllIII[PerkType.llIllllII[2]] = PerkType.llllllIlIl("OtvCx4sRSZ/INPrInDt4tw==", "dkSMa");
        PerkType.lIlIllIII[PerkType.llIllllII[3]] = PerkType.llllllIlII("HDMGDjYTLgQXJA==", "PfEEi");
        PerkType.lIlIllIII[PerkType.llIllllII[4]] = PerkType.llllllIlIl("7HB9iIZIAUa5tbrVUCYSXw==", "VoJnL");
        PerkType.lIlIllIII[PerkType.llIllllII[5]] = PerkType.llllllIlIl("+NRB1JLUEPgZfNiwaleBhQ==", "bzDri");
        PerkType.lIlIllIII[PerkType.llIllllII[6]] = PerkType.llllllIlII("IRAbGBIsHxIG", "cEWTV");
        PerkType.lIlIllIII[PerkType.llIllllII[7]] = PerkType.llllllIllI("mW3lXfRyr1T3f9PkynqE9Q==", "BqiEl");
        PerkType.lIlIllIII[PerkType.llIllllII[8]] = PerkType.llllllIllI("5SdOF7IjkSXNFb8mZSvLkLfFFE0//xy0", "xrXAG");
        PerkType.lIlIllIII[PerkType.llIllllII[9]] = PerkType.llllllIlIl("O+WfsG+V7dmIL9YVZSxOXCZq79x6f4PJ", "HmCcP");
        PerkType.lIlIllIII[PerkType.llIllllII[10]] = PerkType.llllllIlII("EycHDzwHKxEfIAEnGgQ=", "UnUJc");
        PerkType.lIlIllIII[PerkType.llIllllII[11]] = PerkType.llllllIllI("LhWPeLDwHCM=", "lkYQS");
        PerkType.lIlIllIII[PerkType.llIllllII[12]] = PerkType.llllllIlII("DAALKAgLAA==", "NRBlO");
        PerkType.lIlIllIII[PerkType.llIllllII[13]] = PerkType.llllllIlII("Kz4HCgErKA==", "yqEHD");
    }

    public static PerkType[] values() {
        return (PerkType[])$VALUES.clone();
    }

    public static PerkType valueOf(String string) {
        return Enum.valueOf(PerkType.class, string);
    }

    private static boolean lIlIlIIIllI(int n, int n2) {
        return n < n2;
    }

    private static String llllllIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIllllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIllllII[0];
        while (PerkType.lIlIlIIIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("  ".length() >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

