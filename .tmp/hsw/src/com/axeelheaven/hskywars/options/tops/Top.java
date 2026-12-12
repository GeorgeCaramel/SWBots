/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.options.tops;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class Top {
    private /* synthetic */ int position;
    private final /* synthetic */ String name;
    private static final /* synthetic */ String[] llIIIIlI;
    private final /* synthetic */ UUID uuid;
    private static final /* synthetic */ int[] llIIIllI;
    private /* synthetic */ int amount;

    public void setPosition(int n) {
        this.position = n;
    }

    private static void lIIIIlIIII() {
        llIIIllI = new int[8];
        Top.llIIIllI[0] = (0x45 ^ 0x1E) & ~(0x6F ^ 0x34);
        Top.llIIIllI[1] = " ".length();
        Top.llIIIllI[2] = 0x8F ^ 0xA8;
        Top.llIIIllI[3] = "  ".length();
        Top.llIIIllI[4] = "   ".length();
        Top.llIIIllI[5] = 0x49 ^ 0x34;
        Top.llIIIllI[6] = 0x1A ^ 0x1E;
        Top.llIIIllI[7] = 0x8A ^ 0x96 ^ (0xC ^ 0x18);
    }

    private static boolean lIIIIlIIlI(int n, int n2) {
        return n < n2;
    }

    private static String lIIIIIlIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIIllI[0];
        while (Top.lIIIIlIIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (null == null) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        return String.valueOf(new StringBuilder().append(llIIIIlI[llIIIllI[0]]).append(this.uuid).append(llIIIIlI[llIIIllI[1]]).append(this.name).append(llIIIllI[2]).append(llIIIIlI[llIIIllI[3]]).append(this.position).append(llIIIIlI[llIIIllI[4]]).append(this.amount).append(llIIIllI[5]));
    }

    static {
        Top.lIIIIlIIII();
        Top.lIIIIIlIIl();
    }

    public Top(UUID uUID, String string, int n, int n2) {
        this.uuid = uUID;
        this.name = string;
        this.position = n;
        this.amount = n2;
    }

    private static String lIIIIIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIllI[7]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIIllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public int getAmount() {
        return this.amount;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public void setAmount(int n) {
        this.amount = n;
    }

    public int getPosition() {
        return this.position;
    }

    private static void lIIIIIlIIl() {
        llIIIIlI = new String[llIIIllI[6]];
        Top.llIIIIlI[Top.llIIIllI[0]] = Top.lIIIIIIlll("tLOL8Pc/ZBJAVhCoqbvp8A==", "TbBIq");
        Top.llIIIIlI[Top.llIIIllI[1]] = Top.lIIIIIIlll("ThN/cEdMu4MdHfgGfwPyPA==", "gGraB");
        Top.llIIIIlI[Top.llIIIllI[3]] = Top.lIIIIIlIII("a2sSPDouPws8J3o=", "GKbSI");
        Top.llIIIIlI[Top.llIIIllI[4]] = Top.lIIIIIlIII("WlQTIQMDGgZx", "vtrLl");
    }
}

