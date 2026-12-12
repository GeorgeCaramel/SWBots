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

public final class MenuType
extends Enum<MenuType> {
    private static final /* synthetic */ int[] lIIIlllIlI;
    private static final /* synthetic */ String[] lIIIlIIIlI;
    public static final /* synthetic */ /* enum */ MenuType CUSTOM;
    public static final /* synthetic */ /* enum */ MenuType PLAYERS;
    public static final /* synthetic */ /* enum */ MenuType TEAM;
    private static final /* synthetic */ MenuType[] $VALUES;
    public static final /* synthetic */ /* enum */ MenuType ARENAS;

    static {
        MenuType.llIlIllIlll();
        MenuType.llIIllllIIl();
        PLAYERS = new MenuType();
        TEAM = new MenuType();
        ARENAS = new MenuType();
        CUSTOM = new MenuType();
        MenuType[] menuTypeArray = new MenuType[lIIIlllIlI[4]];
        menuTypeArray[MenuType.lIIIlllIlI[0]] = PLAYERS;
        menuTypeArray[MenuType.lIIIlllIlI[1]] = TEAM;
        menuTypeArray[MenuType.lIIIlllIlI[2]] = ARENAS;
        menuTypeArray[MenuType.lIIIlllIlI[3]] = CUSTOM;
        $VALUES = menuTypeArray;
    }

    public static MenuType valueOf(String string) {
        return Enum.valueOf(MenuType.class, string);
    }

    private static void llIIllllIIl() {
        lIIIlIIIlI = new String[lIIIlllIlI[4]];
        MenuType.lIIIlIIIlI[MenuType.lIIIlllIlI[0]] = MenuType.llIIlllIlll("Hvl24swM/g4=", "uIsgw");
        MenuType.lIIIlIIIlI[MenuType.lIIIlllIlI[1]] = MenuType.llIIllllIII("YIai8oxD9JA=", "xMBeQ");
        MenuType.lIIIlIIIlI[MenuType.lIIIlllIlI[2]] = MenuType.llIIlllIlll("0RnchsMbYhM=", "IdfNL");
        MenuType.lIIIlIIIlI[MenuType.lIIIlllIlI[3]] = MenuType.llIIllllIII("z1F/wEHP+LU=", "bWBCL");
    }

    private static String llIIlllIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static MenuType[] values() {
        return (MenuType[])$VALUES.clone();
    }

    private static String llIIllllIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlllIlI[5]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlllIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIlIllIlll() {
        lIIIlllIlI = new int[6];
        MenuType.lIIIlllIlI[0] = (0x1A ^ 0x1E ^ (0x1B ^ 9)) & (0x71 ^ 0x4C ^ (0x5E ^ 0x75) ^ -" ".length());
        MenuType.lIIIlllIlI[1] = " ".length();
        MenuType.lIIIlllIlI[2] = "  ".length();
        MenuType.lIIIlllIlI[3] = "   ".length();
        MenuType.lIIIlllIlI[4] = 0x6F ^ 0x6B;
        MenuType.lIIIlllIlI[5] = 0x77 ^ 0x32 ^ (0x63 ^ 0x2E);
    }
}

