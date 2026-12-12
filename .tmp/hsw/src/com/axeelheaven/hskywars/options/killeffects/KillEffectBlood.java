/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Effect
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Effect;
import org.bukkit.entity.Player;

public class KillEffectBlood
implements KillEffect {
    private static final /* synthetic */ String[] lIIllI;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ int[] lIlIII;
    private final /* synthetic */ String name;

    @Override
    public Object execute(Player player, Player player2) {
        player.getWorld().playEffect(player.getLocation().clone().add(0.0, 1.2, 0.0), Effect.STEP_SOUND, (Object)XMaterial.REDSTONE_BLOCK.parseMaterial());
        player.getWorld().playEffect(player.getLocation().clone().add(0.0, 0.9, 0.0), Effect.STEP_SOUND, (Object)XMaterial.REDSTONE_BLOCK.parseMaterial());
        player.getWorld().playEffect(player.getLocation().clone().add(0.0, 0.5, 0.0), Effect.STEP_SOUND, (Object)XMaterial.REDSTONE_BLOCK.parseMaterial());
        player.getWorld().playEffect(player.getLocation().clone().add(0.0, 0.1, 0.0), Effect.STEP_SOUND, (Object)XMaterial.REDSTONE_BLOCK.parseMaterial());
        return player;
    }

    static {
        KillEffectBlood.llIIlII();
        KillEffectBlood.llIIIlI();
    }

    private static void llIIIlI() {
        lIIllI = new String[lIlIII[0]];
        KillEffectBlood.lIIllI[KillEffectBlood.lIlIII[1]] = KillEffectBlood.lIlllII("xIrokteTF5g=", "NevMl");
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectBlood.llIIlIl(this.price, lIlIII[0])) {
            bl = lIlIII[0];
            "".length();
            if ("  ".length() == 0) {
                return ((0xA2 ^ 0xBF) & ~(0x97 ^ 0x8A)) != 0;
            }
        } else {
            bl = lIlIII[1];
        }
        return bl;
    }

    @Override
    public String getType() {
        return lIIllI[lIlIII[1]];
    }

    private static void llIIlII() {
        lIlIII = new int[3];
        KillEffectBlood.lIlIII[0] = " ".length();
        KillEffectBlood.lIlIII[1] = (0x43 ^ 0x10) & ~(0x22 ^ 0x71);
        KillEffectBlood.lIlIII[2] = "  ".length();
    }

    public KillEffectBlood(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static String lIlllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIIlIl(int n, int n2) {
        return n < n2;
    }
}

