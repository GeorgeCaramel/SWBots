/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Squid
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
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Squid;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class KillEffectSquidRocket
implements KillEffect {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ int price;
    private final /* synthetic */ String name;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ String[] lIIIIlllIl;
    private static final /* synthetic */ int[] lIIIlllIll;

    private static void llIlIlllIII() {
        lIIIlllIll = new int[4];
        KillEffectSquidRocket.lIIIlllIll[0] = " ".length();
        KillEffectSquidRocket.lIIIlllIll[1] = (0x49 ^ 0x10) & ~(0x31 ^ 0x68);
        KillEffectSquidRocket.lIIIlllIll[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        KillEffectSquidRocket.lIIIlllIll[3] = "  ".length();
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectSquidRocket.llIlIlllIIl(this.price, lIIIlllIll[0])) {
            bl = lIIIlllIll[0];
            "".length();
            if (" ".length() > (0x88 ^ 0x8C)) {
                return ((0xBB ^ 0xA8) & ~(0x30 ^ 0x23)) != 0;
            }
        } else {
            bl = lIIIlllIll[1];
        }
        return bl;
    }

    private static boolean llIlIlllIIl(int n, int n2) {
        return n < n2;
    }

    public KillEffectSquidRocket(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    private static String llIIllIllll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlllIll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String getType() {
        return lIIIIlllIl[lIIIlllIll[1]];
    }

    static {
        KillEffectSquidRocket.llIlIlllIII();
        KillEffectSquidRocket.llIIlllIIll();
    }

    private static void llIIlllIIll() {
        lIIIIlllIl = new String[lIIIlllIll[3]];
        KillEffectSquidRocket.lIIIIlllIl[KillEffectSquidRocket.lIIIlllIll[1]] = KillEffectSquidRocket.llIIllIllll("DJa+M4xcqqePt8PIg3Dtqw==", "WkjRB");
        KillEffectSquidRocket.lIIIIlllIl[KillEffectSquidRocket.lIIIlllIll[0]] = KillEffectSquidRocket.llIIllIllll("OhcRE7tMBTppUHUllRgYbg==", "NGmyH");
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Object execute(Player player, Player player2) {
        Location location = player.getLocation().clone().add(0.0, 0.0, 0.0);
        final Squid squid = (Squid)location.getWorld().spawn(location, Squid.class);
        squid.setNoDamageTicks(lIIIlllIll[2]);
        squid.setRemoveWhenFarAway(lIIIlllIll[1]);
        squid.setMetadata(lIIIIlllIl[lIIIlllIll[0]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        new BukkitRunnable(){
            private static final /* synthetic */ String[] llIIlllII;
            private static final /* synthetic */ int[] llIlIIlIl;
            /* synthetic */ int amount;

            private static String lIIllIIlIIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(llIlIIlIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }
            {
                this.amount = llIlIIlIl[0];
            }

            private static void lIIlllIIllI() {
                llIlIIlIl = new int[5];
                1.llIlIIlIl[0] = (0x62 ^ 0x28) & ~(0x29 ^ 0x63);
                1.llIlIIlIl[1] = " ".length();
                1.llIlIIlIl[2] = 0x11 ^ 0x40 ^ (0x11 ^ 0x54);
                1.llIlIIlIl[3] = 0x6D ^ 0x73 ^ (0xAA ^ 0xBE);
                1.llIlIIlIl[4] = "  ".length();
            }

            private static void lIIllIIlIlI() {
                llIIlllII = new String[llIlIIlIl[1]];
                1.llIIlllII[1.llIlIIlIl[0]] = 1.lIIllIIlIIl("3oXoO4VhdMM=", "kBhyU");
            }

            static {
                1.lIIlllIIllI();
                1.lIIllIIlIlI();
            }

            public void run() {
                this.amount += llIlIIlIl[1];
                if (1.lIIlllIIlll(this.amount, llIlIIlIl[2])) {
                    this.cancel();
                    squid.getWorld().playEffect(squid.getLocation(), Effect.EXPLOSION_LARGE, llIlIIlIl[3]);
                    squid.getWorld().playSound(squid.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 1.0f, 1.0f);
                    squid.remove();
                }
                Location location = squid.getLocation().clone().add(0.0, 0.1 * (double)this.amount, 0.0);
                squid.teleport(location);
                "".length();
                KillEffectSquidRocket.this.plugin.getNmsInterface().displayParticle(location, llIIlllII[llIlIIlIl[0]], 0.0f, 0.0f, 0.0f, 0.0f, llIlIIlIl[1], 50.0);
            }

            private static boolean lIIlllIIlll(int n, int n2) {
                return n > n2;
            }
        }.runTaskTimer((Plugin)this.plugin, 1L, 1L);
        "".length();
        return player;
    }
}

