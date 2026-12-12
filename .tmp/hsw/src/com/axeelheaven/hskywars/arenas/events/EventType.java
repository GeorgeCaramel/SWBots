/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.arenas.events;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class EventType
extends Enum<EventType> {
    public static final /* synthetic */ /* enum */ EventType REFILL;
    public static final /* synthetic */ /* enum */ EventType TNT;
    public static final /* synthetic */ /* enum */ EventType BORDER;
    public static final /* synthetic */ /* enum */ EventType WITHER;
    public static final /* synthetic */ /* enum */ EventType ANVILRAIN;
    private static final /* synthetic */ int[] lIIIIIll;
    private static final /* synthetic */ String[] lllIlIl;
    private static final /* synthetic */ EventType[] $VALUES;
    public static final /* synthetic */ /* enum */ EventType DRAGON;
    public static final /* synthetic */ /* enum */ EventType ARROWRAIN;

    private static String lIlIIlIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIIll[0];
        while (EventType.lIlllllII(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x7C ^ 1 ^ (0x75 ^ 0x47)) & (0xA6 ^ 0xC3 ^ (0x8B ^ 0xA1) ^ -" ".length())) == 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        EventType.lIlllIlIl();
        EventType.lIlIIllll();
        REFILL = new EventType();
        ANVILRAIN = new EventType();
        ARROWRAIN = new EventType();
        DRAGON = new EventType();
        WITHER = new EventType();
        TNT = new EventType();
        BORDER = new EventType();
        EventType[] eventTypeArray = new EventType[lIIIIIll[7]];
        eventTypeArray[EventType.lIIIIIll[0]] = REFILL;
        eventTypeArray[EventType.lIIIIIll[1]] = ANVILRAIN;
        eventTypeArray[EventType.lIIIIIll[2]] = ARROWRAIN;
        eventTypeArray[EventType.lIIIIIll[3]] = DRAGON;
        eventTypeArray[EventType.lIIIIIll[4]] = WITHER;
        eventTypeArray[EventType.lIIIIIll[5]] = TNT;
        eventTypeArray[EventType.lIIIIIll[6]] = BORDER;
        $VALUES = eventTypeArray;
    }

    private static void lIlllIlIl() {
        lIIIIIll = new int[9];
        EventType.lIIIIIll[0] = (0x64 ^ 0x1D ^ (0xBF ^ 0x8A)) & (0xB7 ^ 0x92 ^ (7 ^ 0x6E) ^ -" ".length());
        EventType.lIIIIIll[1] = " ".length();
        EventType.lIIIIIll[2] = "  ".length();
        EventType.lIIIIIll[3] = "   ".length();
        EventType.lIIIIIll[4] = 0x64 ^ 0x60;
        EventType.lIIIIIll[5] = 0x8A ^ 0xA1 ^ (0xA1 ^ 0x8F);
        EventType.lIIIIIll[6] = 98 + 17 - 86 + 155 ^ 172 + 55 - 176 + 139;
        EventType.lIIIIIll[7] = 169 + 30 - 26 + 21 ^ 47 + 40 - 28 + 138;
        EventType.lIIIIIll[8] = 0x87 ^ 0x8F;
    }

    public static EventType[] values() {
        return (EventType[])$VALUES.clone();
    }

    private static String lIlIIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static EventType valueOf(String string) {
        return Enum.valueOf(EventType.class, string);
    }

    private static String lIlIIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIlIIllll() {
        lllIlIl = new String[lIIIIIll[7]];
        EventType.lllIlIl[EventType.lIIIIIll[0]] = EventType.lIlIIlIIl("Hd0+G6JP3Dw=", "FCNGo");
        EventType.lllIlIl[EventType.lIIIIIll[1]] = EventType.lIlIIlIll("NwQSKAMkCw0v", "vJDaO");
        EventType.lllIlIl[EventType.lIIIIIll[2]] = EventType.lIlIIllII("/eFGNTpre9Bi2/kMYDsMYA==", "uLpJv");
        EventType.lllIlIl[EventType.lIIIIIll[3]] = EventType.lIlIIllII("le0EA8demk8=", "hKPRS");
        EventType.lllIlIl[EventType.lIIIIIll[4]] = EventType.lIlIIllII("G4YncMQ59Zs=", "aucYj");
        EventType.lllIlIl[EventType.lIIIIIll[5]] = EventType.lIlIIlIll("IgYR", "vHEQX");
        EventType.lllIlIl[EventType.lIIIIIll[6]] = EventType.lIlIIlIIl("4V8RUzV7hNI=", "ZSVwU");
    }

    private static boolean lIlllllII(int n, int n2) {
        return n < n2;
    }
}

