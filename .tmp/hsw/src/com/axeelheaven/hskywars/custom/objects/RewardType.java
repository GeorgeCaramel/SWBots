/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.custom.objects;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public final class RewardType
extends Enum<RewardType> {
    private static final /* synthetic */ RewardType[] $VALUES;
    private static final /* synthetic */ int[] lIlllIll;
    private static final /* synthetic */ String[] lIllIlll;
    public static final /* synthetic */ /* enum */ RewardType POINTS;
    public static final /* synthetic */ /* enum */ RewardType EXPERIENCE;

    static {
        RewardType.lllllIllI();
        RewardType.lllllIlII();
        POINTS = new RewardType();
        EXPERIENCE = new RewardType();
        RewardType[] rewardTypeArray = new RewardType[lIlllIll[2]];
        rewardTypeArray[RewardType.lIlllIll[0]] = POINTS;
        rewardTypeArray[RewardType.lIlllIll[1]] = EXPERIENCE;
        $VALUES = rewardTypeArray;
    }

    private static void lllllIllI() {
        lIlllIll = new int[3];
        RewardType.lIlllIll[0] = (0x7E ^ 0x59 ^ (0x6F ^ 0xD)) & (35 + 199 - 220 + 200 ^ 134 + 69 - 135 + 79 ^ -" ".length());
        RewardType.lIlllIll[1] = " ".length();
        RewardType.lIlllIll[2] = "  ".length();
    }

    public static RewardType[] values() {
        return (RewardType[])$VALUES.clone();
    }

    private static String lllllIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static RewardType valueOf(String string) {
        return Enum.valueOf(RewardType.class, string);
    }

    private static void lllllIlII() {
        lIllIlll = new String[lIlllIll[2]];
        RewardType.lIllIlll[RewardType.lIlllIll[0]] = RewardType.lllllIIIl("0fheJW1pj+0=", "rPnUr");
        RewardType.lIllIlll[RewardType.lIlllIll[1]] = RewardType.lllllIIIl("0oRtbS1Wo4xqHSrLZkK98w==", "RBzlQ");
    }
}

