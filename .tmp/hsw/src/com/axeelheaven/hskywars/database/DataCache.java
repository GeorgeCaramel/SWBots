/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.database;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class DataCache {
    private static final /* synthetic */ int[] llllIlllI;
    private static final /* synthetic */ String[] llllIlIll;
    private /* synthetic */ HashMap<String, String> hashMap;
    private final /* synthetic */ String type;
    private final /* synthetic */ String identifier;
    private final /* synthetic */ List<String> list;
    private final /* synthetic */ boolean save;
    private /* synthetic */ Object result;

    public List<String> getList() {
        return this.list;
    }

    static {
        DataCache.lIllllllIIl();
        DataCache.lIlllllIIll();
    }

    public Object getResult() {
        return this.result;
    }

    public String getType() {
        return this.type;
    }

    public void setResult(Object object) {
        this.result = object;
    }

    public String toString() {
        return String.valueOf(new StringBuilder().append(llllIlIll[llllIlllI[0]]).append(this.identifier).append(llllIlllI[1]).append(llllIlIll[llllIlllI[2]]).append(this.result).append(llllIlIll[llllIlllI[3]]).append(this.save).append(llllIlllI[4]));
    }

    private static void lIlllllIIll() {
        llllIlIll = new String[llllIlllI[5]];
        DataCache.llllIlIll[DataCache.llllIlllI[0]] = DataCache.lIllllIllIl("Ci4fJBIvLAMgKicrDislJykCICNzaA==", "NOkEQ");
        DataCache.llllIlIll[DataCache.llllIlllI[2]] = DataCache.lIllllIlllI("lAZOIHmn4S9+5F7/WKO0eQ==", "SKoUc");
        DataCache.llllIlIll[DataCache.llllIlllI[3]] = DataCache.lIllllIlllI("hw5drPMgS2I=", "HBOpB");
    }

    public HashMap<String, String> getHashMap() {
        return this.hashMap;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    private static String lIllllIllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllIlllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllIlllI[0];
        while (DataCache.lIllllllIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() >= "   ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lIllllllIIl() {
        llllIlllI = new int[6];
        DataCache.llllIlllI[0] = (0x35 ^ 0x1A ^ (0x38 ^ 0x5E)) & (0x58 ^ 0x15 ^ (1 ^ 5) ^ -" ".length());
        DataCache.llllIlllI[1] = 69 + 99 - 151 + 148 ^ 76 + 72 - 80 + 62;
        DataCache.llllIlllI[2] = " ".length();
        DataCache.llllIlllI[3] = "  ".length();
        DataCache.llllIlllI[4] = 8 ^ 0x75;
        DataCache.llllIlllI[5] = "   ".length();
    }

    private static String lIllllIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllIlllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public DataCache(String string, Object object, boolean bl, String string2) {
        this.list = new ArrayList<String>();
        this.hashMap = new HashMap();
        this.identifier = string;
        this.result = object;
        this.save = bl;
        this.type = string2;
    }

    public void setHashMap(HashMap<String, String> hashMap) {
        this.hashMap = hashMap;
    }

    public boolean isSave() {
        return this.save;
    }

    private static boolean lIllllllIlI(int n, int n2) {
        return n < n2;
    }
}

