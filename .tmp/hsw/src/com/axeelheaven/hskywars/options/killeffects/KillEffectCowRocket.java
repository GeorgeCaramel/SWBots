/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.Cow
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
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
import org.bukkit.entity.Cow;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class KillEffectCowRocket
implements KillEffect {
    private final /* synthetic */ int price;
    private static final /* synthetic */ int[] lIIllIIl;
    private final /* synthetic */ String name;
    private static final /* synthetic */ String[] lIIlIlIl;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ boolean permission;

    private static String llIlIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIllIIl[4]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIllIIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String getType() {
        return lIIlIlIl[lIIllIIl[1]];
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectCowRocket.llIllIlIl(this.price, lIIllIIl[0])) {
            bl = lIIllIIl[0];
            "".length();
            if ("   ".length() != "   ".length()) {
                return ((0x39 ^ 0xC ^ (0xA6 ^ 0x96)) & (135 + 22 - 148 + 153 ^ 13 + 23 - -8 + 123 ^ -" ".length())) != 0;
            }
        } else {
            bl = lIIllIIl[1];
        }
        return bl;
    }

    private static void llIlIllIl() {
        lIIlIlIl = new String[lIIllIIl[3]];
        KillEffectCowRocket.lIIlIlIl[KillEffectCowRocket.lIIllIIl[1]] = KillEffectCowRocket.llIlIlIll("71kPSP1AWaqwngIoFp5wnA==", "MWOKp");
        KillEffectCowRocket.lIIlIlIl[KillEffectCowRocket.lIIllIIl[0]] = KillEffectCowRocket.llIlIlIll("i/hNLQyiL6ND7QJw8Mq98Q==", "nTIzK");
    }

    static {
        KillEffectCowRocket.llIllIIll();
        KillEffectCowRocket.llIlIllIl();
    }

    private static void llIllIIll() {
        lIIllIIl = new int[5];
        KillEffectCowRocket.lIIllIIl[0] = " ".length();
        KillEffectCowRocket.lIIllIIl[1] = (0x72 ^ 0x46) & ~(0x35 ^ 1);
        KillEffectCowRocket.lIIllIIl[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectCowRocket.lIIllIIl[3] = "  ".length();
        KillEffectCowRocket.lIIllIIl[4] = 0x44 ^ 0x63 ^ (0xB6 ^ 0x99);
    }

    @Override
    public Object execute(Player player, Player player2) {
        Location location = player.getLocation().clone().add(0.0, 0.0, 0.0);
        final Cow cow = (Cow)location.getWorld().spawn(location, Cow.class);
        cow.setNoDamageTicks(lIIllIIl[2]);
        cow.setRemoveWhenFarAway(lIIllIIl[1]);
        cow.setMetadata(lIIlIlIl[lIIllIIl[0]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        new BukkitRunnable(){
            /* synthetic */ int amount;
            private static final /* synthetic */ String[] lIlllI;
            private static final /* synthetic */ int[] llIIII;

            public void run() {
                this.amount += llIIII[1];
                if (1.lllllll(this.amount, llIIII[2])) {
                    this.cancel();
                    cow.getWorld().playEffect(cow.getLocation(), Effect.EXPLOSION_LARGE, llIIII[3]);
                    cow.getWorld().playSound(cow.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 1.0f, 1.0f);
                    cow.remove();
                }
                Location location = cow.getLocation().clone().add(0.0, 0.1 * (double)this.amount, 0.0);
                cow.teleport(location);
                "".length();
                KillEffectCowRocket.this.plugin.getNmsInterface().displayParticle(location, lIlllI[llIIII[0]], 0.0f, 0.0f, 0.0f, 0.0f, llIIII[1], 50.0);
            }

            private static String llllIll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIII[4]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(llIIII[5], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean lllllll(int n, int n2) {
                return n > n2;
            }
            {
                this.amount = llIIII[0];
            }

            private static void llllllI() {
                llIIII = new int[6];
                1.llIIII[0] = (0x43 ^ 0x21) & ~(0x15 ^ 0x77);
                1.llIIII[1] = " ".length();
                1.llIIII[2] = 0x3E ^ 0x2A;
                1.llIIII[3] = 0x28 ^ 0x22;
                1.llIIII[4] = 0x36 ^ 0x3E;
                1.llIIII[5] = "  ".length();
            }

            private static void lllllII() {
                lIlllI = new String[llIIII[1]];
                1.lIlllI[1.llIIII[0]] = 1.llllIll("7u10EAUrpjQ=", "jEnRq");
            }

            static {
                1.llllllI();
                1.lllllII();
            }
        }.runTaskTimer((Plugin)this.plugin, 1L, 1L);
        "".length();
        return player;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static boolean llIllIlIl(int n, int n2) {
        return n < n2;
    }

    @Override
    public String getName() {
        return this.name;
    }

    public KillEffectCowRocket(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    @Override
    public int getPrice() {
        return this.price;
    }
}

