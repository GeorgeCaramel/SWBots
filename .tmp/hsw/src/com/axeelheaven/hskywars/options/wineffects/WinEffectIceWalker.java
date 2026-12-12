/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockState
 *  org.bukkit.entity.Item
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.material.MaterialData
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.axeelheaven.hskywars.util.xseries.XSound;
import io.netty.util.internal.ThreadLocalRandom;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.MaterialData;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WinEffectIceWalker
implements WinEffect {
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] lllIl;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ int[] lIIIII;
    private final /* synthetic */ HSkyWars plugin;

    private static String lIIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIII[4]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIII[5], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            final /* synthetic */ List<Item> items;
            final /* synthetic */ HashMap<Location, BlockCache> blocksCache;
            /* synthetic */ int duration;
            private static final /* synthetic */ int[] lIlIIllIl;
            private static final /* synthetic */ String[] lIlIIlIlI;

            private static boolean llllIIlIII(int n) {
                return n != 0;
            }

            private static boolean llllIIIllI(int n, int n2) {
                return n >= n2;
            }

            static {
                1.llllIIIlIl();
                1.lllIllllII();
            }

            private static String lllIllIlII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIlIIllIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void llllIIIlIl() {
                lIlIIllIl = new int[5];
                1.lIlIIllIl[0] = (0x26 ^ 0xB) & ~(0xA0 ^ 0x8D);
                1.lIlIIllIl[1] = 0x79 ^ 0x7D;
                1.lIlIIllIl[2] = " ".length();
                1.lIlIIllIl[3] = 0xCA ^ 0x80 ^ (0xE ^ 0x41);
                1.lIlIIllIl[4] = "  ".length();
            }
            {
                this.duration = WinEffectIceWalker.this.plugin.getSettings().getInt(lIlIIlIlI[lIlIIllIl[0]]) * lIlIIllIl[1];
                this.blocksCache = new HashMap();
                this.items = new ArrayList<Item>();
            }

            private static boolean llllIIIlll(int n) {
                return n == 0;
            }

            public void run() {
                if (!1.llllIIIllI(this.duration, lIlIIllIl[2]) || 1.llllIIIlll(WinEffectIceWalker.this.check(player, location.getWorld()) ? 1 : 0)) {
                    Iterator<Location> iterator = this.blocksCache.keySet().iterator();
                    while (1.llllIIlIII(iterator.hasNext() ? 1 : 0)) {
                        Location location2 = iterator.next();
                        BlockCache blockCache = this.blocksCache.get(location2);
                        location2.getBlock().setType(blockCache.getMaterial());
                        location2.getBlock().setData(blockCache.getData());
                        location2.getBlock().getState().setData(blockCache.getMaterialData());
                        "".length();
                        if (" ".length() > 0) continue;
                        return;
                    }
                    this.items.forEach(item -> item.remove());
                    this.cancel();
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    Item item2 = WinEffectIceWalker.this.getNearbyBlocks(player.getLocation()).iterator();
                    while (1.llllIIlIII(item2.hasNext() ? 1 : 0)) {
                        Block block = (Block)item2.next();
                        if (1.llllIIIlll(block.getType().equals((Object)Material.ICE) ? 1 : 0) && 1.llllIIIlll(this.blocksCache.containsKey(block.getLocation()) ? 1 : 0)) {
                            this.blocksCache.put(block.getLocation(), new BlockCache(block.getType(), block.getState(), block.getData(), block.getState().getData()));
                            "".length();
                        }
                        block.setType(Material.ICE);
                        "".length();
                        if ((0x5C ^ 0x59) > 0) continue;
                        return;
                    }
                    player.getLocation().getWorld().playSound(player.getLocation(), XSound.ENTITY_PLAYER_ATTACK_STRONG.parseSound(), 1.0f, 1.0f);
                    this.items.forEach(item -> WinEffectIceWalker.this.plugin.getNmsInterface().displayParticle(item.getLocation(), lIlIIlIlI[lIlIIllIl[2]], 1.0f, 1.0f, 1.0f, 0.0f, lIlIIllIl[3], 25.0));
                    item2 = WinEffectIceWalker.this.spawnIces(player.getLocation(), WinEffectIceWalker.this.random(-0.25, 0.25), 0.5, WinEffectIceWalker.this.random(-0.25, 0.25));
                    this.items.add(item2);
                    "".length();
                }
                this.duration -= lIlIIllIl[2];
            }

            private static void lllIllllII() {
                lIlIIlIlI = new String[lIlIIllIl[4]];
                1.lIlIIlIlI[1.lIlIIllIl[0]] = 1.lllIllIlII("jTFB1EGuIFNLU9PMiA1GRnrlnUgjd5qoV+ogM4B59BU=", "cdArM");
                1.lIlIIlIlI[1.lIlIIllIl[2]] = 1.lllIllIlII("GseOR61AxlhJXNpKMzY2mQ==", "yNeic");
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    private static void lIIIllI() {
        lIIIII = new int[6];
        WinEffectIceWalker.lIIIII[0] = " ".length();
        WinEffectIceWalker.lIIIII[1] = (0x5A ^ 0x57) & ~(0xCB ^ 0xC6);
        WinEffectIceWalker.lIIIII[2] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        WinEffectIceWalker.lIIIII[3] = "   ".length();
        WinEffectIceWalker.lIIIII[4] = 0x2F ^ 0xF ^ (0x1B ^ 0x33);
        WinEffectIceWalker.lIIIII[5] = "  ".length();
    }

    static {
        WinEffectIceWalker.lIIIllI();
        WinEffectIceWalker.lIIIIlI();
    }

    private static boolean lIIlIlI(int n, int n2) {
        return n <= n2;
    }

    public WinEffectIceWalker(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectIceWalker.lIIlIII(player.isOnline() ? 1 : 0) && WinEffectIceWalker.lIIlIIl(player.getWorld(), world)) {
            n = lIIIII[0];
            "".length();
            if ((0x79 ^ 0x7C) <= 0) {
                return ((0xF3 ^ 0xB1) & ~(0x59 ^ 0x1B)) != 0;
            }
        } else {
            n = lIIIII[1];
        }
        return n != 0;
    }

    private static void lIIIIlI() {
        lllIl = new String[lIIIII[0]];
        WinEffectIceWalker.lllIl[WinEffectIceWalker.lIIIII[1]] = WinEffectIceWalker.lIIIIIl("420/sbd2I9wrTYhMBC9/6w==", "axVWw");
    }

    private List<Block> getNearbyBlocks(Location location) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        int n = location.getBlockX() - lIIIII[3];
        while (WinEffectIceWalker.lIIlIlI(n, location.getBlockX() + lIIIII[3])) {
            int n2 = location.getBlockY() - lIIIII[3];
            while (WinEffectIceWalker.lIIlIlI(n2, location.getBlockY() + lIIIII[3])) {
                int n3 = location.getBlockZ() - lIIIII[3];
                while (WinEffectIceWalker.lIIlIlI(n3, location.getBlockZ() + lIIIII[3])) {
                    Block block = location.getWorld().getBlockAt(n, n2, n3);
                    if (WinEffectIceWalker.lIIlIll(block.getType(), Material.AIR) && WinEffectIceWalker.lIIlIll(block.getType(), Material.ICE) && WinEffectIceWalker.lIIlIll(block.getType(), Material.PACKED_ICE)) {
                        arrayList.add(block);
                        "".length();
                    }
                    ++n3;
                    "".length();
                    if ((0x20 ^ 0x25) > 0) continue;
                    return null;
                }
                ++n2;
                "".length();
                if (" ".length() >= 0) continue;
                return null;
            }
            ++n;
            "".length();
            if ("   ".length() >= "  ".length()) continue;
            return null;
        }
        return arrayList;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    private static boolean lIIIlll(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIlIIl(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public String getName() {
        return lllIl[lIIIII[1]];
    }

    private double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private Item spawnIces(Location location, double d, double d2, double d3) {
        ItemStack itemStack = new ItemStack(XMaterial.ICE.parseMaterial());
        Item item = location.getWorld().dropItem(location, itemStack);
        item.setPickupDelay(lIIIII[2]);
        item.setVelocity(new Vector(d, d2, d3));
        return item;
    }

    private static boolean lIIlIll(Object object, Object object2) {
        return object != object2;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectIceWalker.lIIIlll(this.price, lIIIII[0])) {
            bl = lIIIII[0];
            "".length();
            if (null != null) {
                return ((0x91 ^ 0xBD) & ~(0x42 ^ 0x6E)) != 0;
            }
        } else {
            bl = lIIIII[1];
        }
        return bl;
    }

    private static boolean lIIlIII(int n) {
        return n != 0;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    class BlockCache {
        private final /* synthetic */ byte data;
        private final /* synthetic */ MaterialData materialData;
        private final /* synthetic */ BlockState blockState;
        private final /* synthetic */ Material material;

        public BlockState getBlockState() {
            return this.blockState;
        }

        public BlockCache(Material material, BlockState blockState, byte by, MaterialData materialData) {
            this.material = material;
            this.blockState = blockState;
            this.data = by;
            this.materialData = materialData;
        }

        public byte getData() {
            return this.data;
        }

        public Material getMaterial() {
            return this.material;
        }

        public MaterialData getMaterialData() {
            return this.materialData;
        }
    }
}

