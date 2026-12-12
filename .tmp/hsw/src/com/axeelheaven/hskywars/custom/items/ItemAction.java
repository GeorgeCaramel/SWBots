/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.custom.items;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class ItemAction
extends Enum<ItemAction> {
    public static final /* synthetic */ /* enum */ ItemAction MESSAGE;
    private static final /* synthetic */ String[] lIIIIIIIIl;
    private static final /* synthetic */ ItemAction[] $VALUES;
    public static final /* synthetic */ /* enum */ ItemAction COMMAND;
    public static final /* synthetic */ /* enum */ ItemAction SOUND;
    public static final /* synthetic */ /* enum */ ItemAction OPEN;
    private /* synthetic */ String result;
    public static final /* synthetic */ /* enum */ ItemAction SERVER;
    private static final /* synthetic */ int[] lIIIIIlIII;

    private ItemAction(String string2) {
        this.result = string2;
    }

    public String getResult() {
        return this.result;
    }

    private static void llIIIlllIII() {
        lIIIIIIIIl = new String[lIIIIIlIII[10]];
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[0]] = ItemAction.llIIIllIIII("NaIH7rzxhsE=", "QLDuw");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[1]] = ItemAction.llIIIllIIll("", "HUTIa");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[2]] = ItemAction.llIIIllIIII("poAnogZ6pJA=", "OqLXi");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[3]] = ItemAction.llIIIllIIll("", "oHBnk");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[4]] = ItemAction.llIIIllIIll("MCYdDBI=", "ciHBV");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[5]] = ItemAction.llIIIllIlll("uwSV5TtNGbc=", "KGcoC");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[6]] = ItemAction.llIIIllIIll("NA0aOwc1", "gHHmB");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[7]] = ItemAction.llIIIllIIII("FWLkByjdrd4=", "hzLQt");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[8]] = ItemAction.llIIIllIIII("2hkHRrPS+FA=", "uWxon");
        ItemAction.lIIIIIIIIl[ItemAction.lIIIIIlIII[9]] = ItemAction.llIIIllIlll("eSyRViqXZt0=", "ziSHx");
    }

    private static String llIIIllIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIlIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIIlIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIIlllllI(int n, int n2) {
        return n < n2;
    }

    public void setResult(String string) {
        this.result = string;
    }

    public static ItemAction valueOf(String string) {
        return Enum.valueOf(ItemAction.class, string);
    }

    private static void llIIIllllIl() {
        lIIIIIlIII = new int[11];
        ItemAction.lIIIIIlIII[0] = (0x41 ^ 0x10 ^ (0xB7 ^ 0xBE)) & (0x7D ^ 0x42 ^ (0xDB ^ 0xBC) ^ -" ".length());
        ItemAction.lIIIIIlIII[1] = " ".length();
        ItemAction.lIIIIIlIII[2] = "  ".length();
        ItemAction.lIIIIIlIII[3] = "   ".length();
        ItemAction.lIIIIIlIII[4] = 0x55 ^ 0x71 ^ (0x57 ^ 0x77);
        ItemAction.lIIIIIlIII[5] = 0x64 ^ 0x61;
        ItemAction.lIIIIIlIII[6] = 0xF ^ 9;
        ItemAction.lIIIIIlIII[7] = 0xDE ^ 0x80 ^ (0x32 ^ 0x6B);
        ItemAction.lIIIIIlIII[8] = 0xA3 ^ 0xAB;
        ItemAction.lIIIIIlIII[9] = 0x53 ^ 0x73 ^ (0x20 ^ 9);
        ItemAction.lIIIIIlIII[10] = 46 + 78 - 37 + 76 ^ 66 + 162 - 180 + 121;
    }

    public static ItemAction[] values() {
        return (ItemAction[])$VALUES.clone();
    }

    static {
        ItemAction.llIIIllllIl();
        ItemAction.llIIIlllIII();
        COMMAND = new ItemAction(lIIIIIIIIl[lIIIIIlIII[1]]);
        MESSAGE = new ItemAction(lIIIIIIIIl[lIIIIIlIII[3]]);
        SOUND = new ItemAction(lIIIIIIIIl[lIIIIIlIII[5]]);
        SERVER = new ItemAction(lIIIIIIIIl[lIIIIIlIII[7]]);
        OPEN = new ItemAction(lIIIIIIIIl[lIIIIIlIII[9]]);
        ItemAction[] itemActionArray = new ItemAction[lIIIIIlIII[5]];
        itemActionArray[ItemAction.lIIIIIlIII[0]] = COMMAND;
        itemActionArray[ItemAction.lIIIIIlIII[1]] = MESSAGE;
        itemActionArray[ItemAction.lIIIIIlIII[2]] = SOUND;
        itemActionArray[ItemAction.lIIIIIlIII[3]] = SERVER;
        itemActionArray[ItemAction.lIIIIIlIII[4]] = OPEN;
        $VALUES = itemActionArray;
    }

    private static String llIIIllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIIlIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIIIllIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIIlIII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIIlIII[0];
        while (ItemAction.llIIIlllllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0xC1 ^ 0xC4) != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

