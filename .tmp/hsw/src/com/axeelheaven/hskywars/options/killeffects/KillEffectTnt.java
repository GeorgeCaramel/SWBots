/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.TNTPrimed
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.util.xseries.XSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class KillEffectTnt
implements KillEffect {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIllIllI;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ String name;
    private static final /* synthetic */ int[] lIlIlIlII;

    public KillEffectTnt(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void lllllIIllI() {
        lIlIlIlII = new int[5];
        KillEffectTnt.lIlIlIlII[0] = " ".length();
        KillEffectTnt.lIlIlIlII[1] = (0xD2 ^ 0xB2) & ~(0xEE ^ 0x8E);
        KillEffectTnt.lIlIlIlII[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectTnt.lIlIlIlII[3] = 0x76 ^ 0x7E;
        KillEffectTnt.lIlIlIlII[4] = "  ".length();
    }

    private static String llIllIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlIlII[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlIlII[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public Object execute(Player player, Player player2) {
        final Location location = player.getLocation().clone().add(0.0, 0.0, 0.0);
        final TNTPrimed tNTPrimed = (TNTPrimed)location.getWorld().spawn(location, TNTPrimed.class);
        tNTPrimed.setVelocity(new Vector(0.0, 0.7, 0.0));
        tNTPrimed.setFuseTicks(lIlIlIlII[2]);
        new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIlII;

            private static void lIllIIlI() {
                lIIIlII = new int[1];
                1.lIIIlII[0] = 0xBC ^ 0x93 ^ (0x24 ^ 1);
            }

            public void run() {
                location.getWorld().playEffect(location, Effect.EXPLOSION_LARGE, lIIIlII[0]);
                location.getWorld().playSound(location, XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 1.0f, 1.0f);
                tNTPrimed.remove();
            }

            static {
                1.lIllIIlI();
            }
        }.runTaskLater((Plugin)this.plugin, 40L);
        "".length();
        return player;
    }

    static {
        KillEffectTnt.lllllIIllI();
        KillEffectTnt.llIllIllII();
    }

    private static boolean lllllIlIII(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getType() {
        return lIIllIllI[lIlIlIlII[1]];
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectTnt.lllllIlIII(this.price, lIlIlIlII[0])) {
            bl = lIlIlIlII[0];
            "".length();
            if (" ".length() <= 0) {
                return ((0xB8 ^ 0xA0) & ~(0x96 ^ 0x8E)) != 0;
            }
        } else {
            bl = lIlIlIlII[1];
        }
        return bl;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static void llIllIllII() {
        lIIllIllI = new String[lIlIlIlII[0]];
        KillEffectTnt.lIIllIllI[KillEffectTnt.lIlIlIlII[1]] = KillEffectTnt.llIllIlIIl("IeFmzXTtmdU=", "WMSnp");
    }

    @Override
    public String getName() {
        return this.name;
    }
}

