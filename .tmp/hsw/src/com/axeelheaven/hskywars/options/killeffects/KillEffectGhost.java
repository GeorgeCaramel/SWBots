/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Player
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.axeelheaven.hskywars.util.xseries.XSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class KillEffectGhost
implements KillEffect {
    private static final /* synthetic */ int[] lllIIIllI;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ String[] llIllIIIl;
    private final /* synthetic */ int price;
    private final /* synthetic */ String name;

    private static void lIlIllIIIll() {
        lllIIIllI = new int[5];
        KillEffectGhost.lllIIIllI[0] = " ".length();
        KillEffectGhost.lllIIIllI[1] = (0x76 ^ 0x34) & ~(0x34 ^ 0x76);
        KillEffectGhost.lllIIIllI[2] = "  ".length();
        KillEffectGhost.lllIIIllI[3] = "   ".length();
        KillEffectGhost.lllIIIllI[4] = 0x93 ^ 0x9B;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public Object execute(Player player, Player player2) {
        Location location = player.getLocation().clone();
        final ArmorStand armorStand = (ArmorStand)location.getWorld().spawn(location.clone().add(0.0, 1.0, 0.0), ArmorStand.class);
        armorStand.getEquipment().setHelmet(this.plugin.getUtil().getCustomHead(llIllIIIl[lllIIIllI[0]], player.getName(), lllIIIllI[0], (OfflinePlayer)player));
        armorStand.setBasePlate(lllIIIllI[1]);
        armorStand.setCustomNameVisible(lllIIIllI[0]);
        armorStand.setGravity(lllIIIllI[1]);
        armorStand.setCanPickupItems(lllIIIllI[1]);
        armorStand.setCustomName(String.valueOf(new StringBuilder().append(ChatColor.RED).append(player.getName())));
        armorStand.setSmall(lllIIIllI[0]);
        armorStand.setVisible(lllIIIllI[1]);
        armorStand.setMarker(lllIIIllI[0]);
        armorStand.setMetadata(llIllIIIl[lllIIIllI[2]], (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)this));
        new BukkitRunnable(){
            private static final /* synthetic */ int[] llIlIllI;

            private static void lIIIlllIII() {
                llIlIllI = new int[1];
                1.llIlIllI[0] = 111 + 97 - 124 + 92 ^ 85 + 32 - -17 + 52;
            }

            static {
                1.lIIIlllIII();
            }

            public void run() {
                armorStand.getWorld().playEffect(armorStand.getLocation(), Effect.STEP_SOUND, (Object)XMaterial.COAL_BLOCK.parseMaterial());
                armorStand.getWorld().playSound(armorStand.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 1.0f, 1.0f);
                armorStand.getWorld().playEffect(armorStand.getLocation(), Effect.EXPLOSION_LARGE, llIlIllI[0]);
                armorStand.remove();
            }
        }.runTaskLater((Plugin)this.plugin, 100L);
        "".length();
        return player;
    }

    private static void lIlIIIIllII() {
        llIllIIIl = new String[lllIIIllI[3]];
        KillEffectGhost.llIllIIIl[KillEffectGhost.lllIIIllI[1]] = KillEffectGhost.lIlIIIIlIlI("dLfOgK34JjI=", "gHTyc");
        KillEffectGhost.llIllIIIl[KillEffectGhost.lllIIIllI[0]] = KillEffectGhost.lIlIIIIlIlI("qGTXuQ1doyc=", "UNlaI");
        KillEffectGhost.llIllIIIl[KillEffectGhost.lllIIIllI[2]] = KillEffectGhost.lIlIIIIlIll("ecz7QLE4x3jGzM/ElLIwmgEbkr8u6bUj", "vePVB");
    }

    public KillEffectGhost(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.name = string;
    }

    private static String lIlIIIIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIllIIlII(int n, int n2) {
        return n < n2;
    }

    private static String lIlIIIIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIIllI[4]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIIllI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectGhost.lIlIllIIlII(this.price, lllIIIllI[0])) {
            bl = lllIIIllI[0];
            "".length();
            if (null != null) {
                return ((0xDB ^ 0x89) & ~(0x27 ^ 0x75)) != 0;
            }
        } else {
            bl = lllIIIllI[1];
        }
        return bl;
    }

    static {
        KillEffectGhost.lIlIllIIIll();
        KillEffectGhost.lIlIIIIllII();
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public String getType() {
        return llIllIIIl[lllIIIllI[1]];
    }
}

