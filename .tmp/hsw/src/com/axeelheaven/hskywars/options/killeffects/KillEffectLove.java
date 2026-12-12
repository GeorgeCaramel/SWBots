/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;

public class KillEffectLove
implements KillEffect {
    private static final /* synthetic */ int[] lIllIIIII;
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] lIlIllllI;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;
    private final /* synthetic */ HSkyWars plugin;

    private static String lIIIIIIlIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllIIIII[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllIIIII[1];
        while (KillEffectLove.lIIIIIllIlI(n3, n2)) {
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

    private static String lIIIIIIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllIIIII[5]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIllIIIII[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIIIllIlI(int n, int n2) {
        return n < n2;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    static {
        KillEffectLove.lIIIIIllIIl();
        KillEffectLove.lIIIIIIllII();
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getType() {
        return lIlIllllI[lIllIIIII[1]];
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectLove.lIIIIIllIlI(this.price, lIllIIIII[0])) {
            bl = lIllIIIII[0];
            "".length();
            if ("   ".length() < "  ".length()) {
                return ((0x26 ^ 0x28 ^ (0x78 ^ 0x57)) & (0x1F ^ 0x3A ^ (0x5C ^ 0x58) ^ -" ".length())) != 0;
            }
        } else {
            bl = lIllIIIII[1];
        }
        return bl;
    }

    @Override
    public Object execute(Player player, Player player2) {
        int n = lIllIIIII[1];
        while (KillEffectLove.lIIIIIllIlI(n, lIllIIIII[2])) {
            this.plugin.getNmsInterface().displayParticle(player.getLocation(), lIlIllllI[lIllIIIII[0]], (float)(0.0 + (double)n), (float)(0.0 + (double)n), (float)(0.0 + (double)n), 10.0f, lIllIIIII[3], 10.0);
            ++n;
            "".length();
            if ("   ".length() != "  ".length()) continue;
            return null;
        }
        return player;
    }

    private static void lIIIIIllIIl() {
        lIllIIIII = new int[6];
        KillEffectLove.lIllIIIII[0] = " ".length();
        KillEffectLove.lIllIIIII[1] = (0xD2 ^ 0xA3 ^ (0x13 ^ 0x33)) & (0x6C ^ 0x2A ^ (0x86 ^ 0x91) ^ -" ".length());
        KillEffectLove.lIllIIIII[2] = 59 + 0 - 16 + 114 ^ 11 + 62 - 54 + 132;
        KillEffectLove.lIllIIIII[3] = 136 + 119 - 84 + 4 ^ 99 + 58 - 106 + 119;
        KillEffectLove.lIllIIIII[4] = "  ".length();
        KillEffectLove.lIllIIIII[5] = 0x33 ^ 0x6E ^ (0xC1 ^ 0x94);
    }

    private static void lIIIIIIllII() {
        lIlIllllI = new String[lIllIIIII[4]];
        KillEffectLove.lIlIllllI[KillEffectLove.lIllIIIII[1]] = KillEffectLove.lIIIIIIlIIl("TkqkzREVcfc=", "DdjjB");
        KillEffectLove.lIlIllllI[KillEffectLove.lIllIIIII[0]] = KillEffectLove.lIIIIIIlIll("ODEKJx0=", "ptKuI");
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    public KillEffectLove(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }
}

