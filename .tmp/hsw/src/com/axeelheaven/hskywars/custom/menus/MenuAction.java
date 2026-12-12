/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.custom.menus;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class MenuAction
extends Enum<MenuAction> {
    public static final /* synthetic */ /* enum */ MenuAction BUY_CAGE;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_WINEFFECT;
    private static final /* synthetic */ String[] lllIlllll;
    public static final /* synthetic */ /* enum */ MenuAction BUY_KIT;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_CAGE;
    public static final /* synthetic */ /* enum */ MenuAction TIME_VOTE;
    public static final /* synthetic */ /* enum */ MenuAction HEALTH_VOTE;
    public static final /* synthetic */ /* enum */ MenuAction SPECTATOR_OPTION;
    public static final /* synthetic */ /* enum */ MenuAction BUY_PERK;
    public static final /* synthetic */ /* enum */ MenuAction SOUND;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_PERK;
    public static final /* synthetic */ /* enum */ MenuAction OPEN;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_KILLEFFECT;
    public static final /* synthetic */ /* enum */ MenuAction CLOSE;
    private static final /* synthetic */ MenuAction[] $VALUES;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_SOUND;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_KIT;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_TRAIL;
    public static final /* synthetic */ /* enum */ MenuAction BUY_WINEFFECT;
    public static final /* synthetic */ /* enum */ MenuAction BUY_BALLOON;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_BALLOON;
    public static final /* synthetic */ /* enum */ MenuAction DESELECT;
    public static final /* synthetic */ /* enum */ MenuAction SERVER;
    public static final /* synthetic */ /* enum */ MenuAction BUY_TRAIL;
    private static final /* synthetic */ int[] llllIIlll;
    public static final /* synthetic */ /* enum */ MenuAction COMMAND;
    public static final /* synthetic */ /* enum */ MenuAction SELECT_TAUNT;
    public static final /* synthetic */ /* enum */ MenuAction EVENTS_VOTE;
    public static final /* synthetic */ /* enum */ MenuAction BUY_TAUNT;
    public static final /* synthetic */ /* enum */ MenuAction BUY_KILLEFFECT;
    public static final /* synthetic */ /* enum */ MenuAction BUY_SOUND;
    public static final /* synthetic */ /* enum */ MenuAction CHEST_VOTE;
    public static final /* synthetic */ /* enum */ MenuAction PROJECTILE_VOTE;
    public static final /* synthetic */ /* enum */ MenuAction MESSAGE;

    private static String lIlllIllIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllIIlll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllIIlll[0];
        while (MenuAction.lIllllIlIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((38 + 58 - -29 + 4 ^ 121 + 13 - 17 + 16) != "   ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public static MenuAction[] values() {
        return (MenuAction[])$VALUES.clone();
    }

    private static void lIllllIlIII() {
        llllIIlll = new int[32];
        MenuAction.llllIIlll[0] = (144 + 101 - 240 + 224 ^ 14 + 123 - 108 + 137) & (0x23 ^ 0x53 ^ (0xB5 ^ 0x86) ^ -" ".length());
        MenuAction.llllIIlll[1] = " ".length();
        MenuAction.llllIIlll[2] = "  ".length();
        MenuAction.llllIIlll[3] = "   ".length();
        MenuAction.llllIIlll[4] = 78 + 88 - 102 + 90 ^ 65 + 153 - 103 + 43;
        MenuAction.llllIIlll[5] = 0 ^ 0xA ^ (0xB8 ^ 0xB7);
        MenuAction.llllIIlll[6] = 0x4E ^ 0x61 ^ (0x72 ^ 0x5B);
        MenuAction.llllIIlll[7] = 0x95 ^ 0x92;
        MenuAction.llllIIlll[8] = 0xB8 ^ 0xB0;
        MenuAction.llllIIlll[9] = 0x34 ^ 0x3D;
        MenuAction.llllIIlll[10] = 0xE9 ^ 0xAE ^ (0xC9 ^ 0x84);
        MenuAction.llllIIlll[11] = 0x4F ^ 0x44;
        MenuAction.llllIIlll[12] = 9 + 145 - 105 + 112 ^ 75 + 93 - 51 + 56;
        MenuAction.llllIIlll[13] = 0x94 ^ 0x99;
        MenuAction.llllIIlll[14] = 0xB9 ^ 0xB7;
        MenuAction.llllIIlll[15] = 73 + 184 - 172 + 121 ^ 179 + 146 - 263 + 131;
        MenuAction.llllIIlll[16] = 0x18 ^ 0x31 ^ (0x1C ^ 0x25);
        MenuAction.llllIIlll[17] = 0x5E ^ 0x4F;
        MenuAction.llllIIlll[18] = 137 + 141 - 124 + 3 ^ 34 + 39 - -9 + 61;
        MenuAction.llllIIlll[19] = 36 + 45 - 52 + 115 ^ 83 + 69 - 126 + 105;
        MenuAction.llllIIlll[20] = 5 ^ 0x11;
        MenuAction.llllIIlll[21] = 0xB0 ^ 0xC5 ^ (0xDB ^ 0xBB);
        MenuAction.llllIIlll[22] = 0x88 ^ 0x9E;
        MenuAction.llllIIlll[23] = 116 + 181 - 278 + 194 ^ 145 + 39 - 71 + 81;
        MenuAction.llllIIlll[24] = 65 + 49 - 40 + 79 ^ 104 + 44 - 65 + 46;
        MenuAction.llllIIlll[25] = 0xDC ^ 0x87 ^ (0xC4 ^ 0x86);
        MenuAction.llllIIlll[26] = 0x38 ^ 0x22;
        MenuAction.llllIIlll[27] = 0x71 ^ 0x30 ^ (0xEE ^ 0xB4);
        MenuAction.llllIIlll[28] = 72 + 18 - 31 + 105 ^ 71 + 157 - 179 + 135;
        MenuAction.llllIIlll[29] = 31 + 58 - -11 + 37 ^ 134 + 14 - 70 + 70;
        MenuAction.llllIIlll[30] = 0xDE ^ 0xC0;
        MenuAction.llllIIlll[31] = 142 + 73 - 179 + 131 ^ 86 + 95 - 88 + 91;
    }

    private static boolean lIllllIlIlI(int n, int n2) {
        return n < n2;
    }

    private static String lIlllIllIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllIIlll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llllIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIllllIIlIl() {
        lllIlllll = new String[llllIIlll[31]];
        MenuAction.lllIlllll[MenuAction.llllIIlll[0]] = MenuAction.lIlllIllIII("CQgKJxAEAw==", "JGGjQ");
        MenuAction.lllIlllll[MenuAction.llllIIlll[1]] = MenuAction.lIlllIllIIl("9yI1CjMhnsc=", "kikdG");
        MenuAction.lllIlllll[MenuAction.llllIIlll[2]] = MenuAction.lIlllIllIlI("6mzJMOHOwCo=", "GctNx");
        MenuAction.lllIlllll[MenuAction.llllIIlll[3]] = MenuAction.lIlllIllIIl("MCah+spneLo=", "uccLU");
        MenuAction.lllIlllll[MenuAction.llllIIlll[4]] = MenuAction.lIlllIllIIl("vJea3mlfk3Y=", "aQUzv");
        MenuAction.lllIlllll[MenuAction.llllIIlll[5]] = MenuAction.lIlllIllIIl("ehtOSgE1Esk=", "QBPrb");
        MenuAction.lllIlllll[MenuAction.llllIIlll[6]] = MenuAction.lIlllIllIlI("eJ/89kO02icM3DeaKMCyTQ==", "zbkAp");
        MenuAction.lllIlllll[MenuAction.llllIIlll[7]] = MenuAction.lIlllIllIIl("ukp+0Mxggd28yie88q36CQ==", "eSWHp");
        MenuAction.lllIlllll[MenuAction.llllIIlll[8]] = MenuAction.lIlllIllIlI("tpjMreWN2VGh6RZ2QN0j4Q==", "maHgM");
        MenuAction.lllIlllll[MenuAction.llllIIlll[9]] = MenuAction.lIlllIllIlI("m8I/bQAom76Zpkzvbg/7Eg==", "MSPoa");
        MenuAction.lllIlllll[MenuAction.llllIIlll[10]] = MenuAction.lIlllIllIlI("2zx1K0nEsTdS0t5wj2FNaw==", "LJQEg");
        MenuAction.lllIlllll[MenuAction.llllIIlll[11]] = MenuAction.lIlllIllIlI("ZK8mD8XzOBgsBWLhMnJz3jRmn//f6+CR", "NizsB");
        MenuAction.lllIlllll[MenuAction.llllIIlll[12]] = MenuAction.lIlllIllIIl("NHnd/Y+h2TzlqGbM8jCuPg==", "HkDqY");
        MenuAction.lllIlllll[MenuAction.llllIIlll[13]] = MenuAction.lIlllIllIlI("UtVBvKBiKf4oU1v7DWv8pA==", "cYzsm");
        MenuAction.lllIlllll[MenuAction.llllIIlll[14]] = MenuAction.lIlllIllIlI("Z4/CLVTlOvk=", "aXTlI");
        MenuAction.lllIlllll[MenuAction.llllIIlll[15]] = MenuAction.lIlllIllIII("BC8YGDAHPQQ=", "FzAGs");
        MenuAction.lllIlllll[MenuAction.llllIIlll[16]] = MenuAction.lIlllIllIII("KSEaPTcqOA8tOiU=", "ktCbu");
        MenuAction.lllIlllll[MenuAction.llllIIlll[17]] = MenuAction.lIlllIllIlI("Fpfy2hvypn/OK5YLB8N+pQ==", "NIzrV");
        MenuAction.lllIlllll[MenuAction.llllIIlll[18]] = MenuAction.lIlllIllIII("LDk/ECMnICoKLigpJRs=", "nlfOh");
        MenuAction.lllIlllll[MenuAction.llllIIlll[19]] = MenuAction.lIlllIllIIl("uDr4BnosTXsqzqCTyFHtMA==", "NfOGk");
        MenuAction.lllIlllll[MenuAction.llllIIlll[20]] = MenuAction.lIlllIllIlI("tJ9pT4oqq60B+hcama8ArA==", "LdABV");
        MenuAction.lllIlllll[MenuAction.llllIIlll[21]] = MenuAction.lIlllIllIII("NicYDRMxPR8BBA==", "ebTHP");
        MenuAction.lllIlllll[MenuAction.llllIIlll[22]] = MenuAction.lIlllIllIII("Jx0DKRogBwwtHjE=", "tXOlY");
        MenuAction.lllIlllll[MenuAction.llllIIlll[23]] = MenuAction.lIlllIllIII("OgQEESo9HgoVJSUOBxo=", "iAHTi");
        MenuAction.lllIlllll[MenuAction.llllIIlll[24]] = MenuAction.lIlllIllIlI("Lc7IqgmBDOB/3opXlHZvcJkuVYVAT6p0", "fSyeW");
        MenuAction.lllIlllll[MenuAction.llllIIlll[25]] = MenuAction.lIlllIllIII("Pw4lFw04FCIbAiAOLxQLLx8=", "lKiRN");
        MenuAction.lllIlllll[MenuAction.llllIIlll[26]] = MenuAction.lIlllIllIII("JSwnJzoiNj8wOD8l", "vikby");
        MenuAction.lllIlllll[MenuAction.llllIIlll[27]] = MenuAction.lIlllIllIIl("+kXqh6an7wLbVxq3lljT7w==", "XnQvh");
        MenuAction.lllIlllll[MenuAction.llllIIlll[28]] = MenuAction.lIlllIllIII("NgQrDiYxHjMKMCsV", "eAgKe");
        MenuAction.lllIlllll[MenuAction.llllIIlll[29]] = MenuAction.lIlllIllIlI("atS1IJWUy8HZFtmX91dB5A==", "tMjZZ");
        MenuAction.lllIlllll[MenuAction.llllIIlll[30]] = MenuAction.lIlllIllIII("Jw0lIyQmCyI=", "cHvfh");
    }

    public static MenuAction valueOf(String string) {
        return Enum.valueOf(MenuAction.class, string);
    }

    static {
        MenuAction.lIllllIlIII();
        MenuAction.lIllllIIlIl();
        COMMAND = new MenuAction();
        MESSAGE = new MenuAction();
        SOUND = new MenuAction();
        SERVER = new MenuAction();
        OPEN = new MenuAction();
        CLOSE = new MenuAction();
        CHEST_VOTE = new MenuAction();
        HEALTH_VOTE = new MenuAction();
        TIME_VOTE = new MenuAction();
        PROJECTILE_VOTE = new MenuAction();
        EVENTS_VOTE = new MenuAction();
        SPECTATOR_OPTION = new MenuAction();
        BUY_PERK = new MenuAction();
        BUY_TAUNT = new MenuAction();
        BUY_KIT = new MenuAction();
        BUY_CAGE = new MenuAction();
        BUY_BALLOON = new MenuAction();
        BUY_WINEFFECT = new MenuAction();
        BUY_KILLEFFECT = new MenuAction();
        BUY_TRAIL = new MenuAction();
        BUY_SOUND = new MenuAction();
        SELECT_KIT = new MenuAction();
        SELECT_CAGE = new MenuAction();
        SELECT_BALLOON = new MenuAction();
        SELECT_WINEFFECT = new MenuAction();
        SELECT_KILLEFFECT = new MenuAction();
        SELECT_TRAIL = new MenuAction();
        SELECT_SOUND = new MenuAction();
        SELECT_TAUNT = new MenuAction();
        SELECT_PERK = new MenuAction();
        DESELECT = new MenuAction();
        MenuAction[] menuActionArray = new MenuAction[llllIIlll[31]];
        menuActionArray[MenuAction.llllIIlll[0]] = COMMAND;
        menuActionArray[MenuAction.llllIIlll[1]] = MESSAGE;
        menuActionArray[MenuAction.llllIIlll[2]] = SOUND;
        menuActionArray[MenuAction.llllIIlll[3]] = SERVER;
        menuActionArray[MenuAction.llllIIlll[4]] = OPEN;
        menuActionArray[MenuAction.llllIIlll[5]] = CLOSE;
        menuActionArray[MenuAction.llllIIlll[6]] = CHEST_VOTE;
        menuActionArray[MenuAction.llllIIlll[7]] = HEALTH_VOTE;
        menuActionArray[MenuAction.llllIIlll[8]] = TIME_VOTE;
        menuActionArray[MenuAction.llllIIlll[9]] = PROJECTILE_VOTE;
        menuActionArray[MenuAction.llllIIlll[10]] = EVENTS_VOTE;
        menuActionArray[MenuAction.llllIIlll[11]] = SPECTATOR_OPTION;
        menuActionArray[MenuAction.llllIIlll[12]] = BUY_PERK;
        menuActionArray[MenuAction.llllIIlll[13]] = BUY_TAUNT;
        menuActionArray[MenuAction.llllIIlll[14]] = BUY_KIT;
        menuActionArray[MenuAction.llllIIlll[15]] = BUY_CAGE;
        menuActionArray[MenuAction.llllIIlll[16]] = BUY_BALLOON;
        menuActionArray[MenuAction.llllIIlll[17]] = BUY_WINEFFECT;
        menuActionArray[MenuAction.llllIIlll[18]] = BUY_KILLEFFECT;
        menuActionArray[MenuAction.llllIIlll[19]] = BUY_TRAIL;
        menuActionArray[MenuAction.llllIIlll[20]] = BUY_SOUND;
        menuActionArray[MenuAction.llllIIlll[21]] = SELECT_KIT;
        menuActionArray[MenuAction.llllIIlll[22]] = SELECT_CAGE;
        menuActionArray[MenuAction.llllIIlll[23]] = SELECT_BALLOON;
        menuActionArray[MenuAction.llllIIlll[24]] = SELECT_WINEFFECT;
        menuActionArray[MenuAction.llllIIlll[25]] = SELECT_KILLEFFECT;
        menuActionArray[MenuAction.llllIIlll[26]] = SELECT_TRAIL;
        menuActionArray[MenuAction.llllIIlll[27]] = SELECT_SOUND;
        menuActionArray[MenuAction.llllIIlll[28]] = SELECT_TAUNT;
        menuActionArray[MenuAction.llllIIlll[29]] = SELECT_PERK;
        menuActionArray[MenuAction.llllIIlll[30]] = DESELECT;
        $VALUES = menuActionArray;
    }

    private static String lIlllIllIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllIIlll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

