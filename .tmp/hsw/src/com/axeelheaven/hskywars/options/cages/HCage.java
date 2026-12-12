/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockState
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.options.cages;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.exception.HCageException;
import com.axeelheaven.hskywars.options.cages.HCBlock;
import com.axeelheaven.hskywars.options.cages.HCData;
import com.axeelheaven.hskywars.util.Corners;
import com.axeelheaven.hskywars.util.Cuboid;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class HCage {
    private /* synthetic */ int refresh;
    private final /* synthetic */ String name;
    private final /* synthetic */ HashMap<Integer, List<HCBlock>> arrayData;
    private /* synthetic */ boolean permission;
    private /* synthetic */ int spaceBetween;
    private static final /* synthetic */ String[] lIIIIIIII;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ int price;
    private static final /* synthetic */ int[] lIIlIIIIl;

    static {
        HCage.llIIllIlll();
        HCage.llIIIIlIIl();
    }

    private static boolean llIIlllIII(int n) {
        return n == 0;
    }

    public boolean isFree() {
        boolean bl;
        if (HCage.llIIlllllI(this.price, lIIlIIIIl[1])) {
            bl = lIIlIIIIl[1];
            "".length();
            if (-"  ".length() >= 0) {
                return ((0xE1 ^ 0xC6) & ~(0x23 ^ 4)) != 0;
            }
        } else {
            bl = lIIlIIIIl[0];
        }
        return bl;
    }

    public int getAnimations() {
        return this.arrayData.keySet().size();
    }

    private static String lIlIllllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIIIIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIIIIl[0];
        while (HCage.llIIlllllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-"  ".length() < 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static String lIllIIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIIIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIIIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HCage save(int n, boolean bl, int n2, int n3) {
        this.price = n;
        this.permission = bl;
        this.refresh = n2;
        this.spaceBetween = n3;
        this.plugin.getCages().set(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[27]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[28]])), this.permission);
        this.plugin.getCages().set(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[29]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[30]])), this.price);
        this.plugin.getCages().set(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[31]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[32]])), this.spaceBetween);
        if (HCage.llIIllllII(this.refresh, lIIlIIIIl[1])) {
            if (HCage.llIIlllllI(this.refresh, lIIlIIIIl[10])) {
                this.refresh = lIIlIIIIl[10];
            }
            this.plugin.getCages().set(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[33]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[34]])), this.refresh);
        }
        Iterator<Integer> iterator = this.arrayData.keySet().iterator();
        while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
            int n4 = iterator.next();
            ArrayList arrayList = new ArrayList();
            this.arrayData.get(n4).forEach(hCBlock -> {
                arrayList.add(String.valueOf(new StringBuilder().append(hCBlock.getX()).append(lIIIIIIII[lIIlIIIIl[46]]).append(hCBlock.getY()).append(lIIIIIIII[lIIlIIIIl[47]]).append(hCBlock.getZ()).append(lIIIIIIII[lIIlIIIIl[48]]).append(hCBlock.getMaterial().toString()).append(lIIIIIIII[lIIlIIIIl[49]]).append(hCBlock.getData())));
                "".length();
            });
            this.plugin.getCages().set(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[35]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[36]]).append(n4)), String.valueOf(((Object)arrayList).toString()).replace(lIIIIIIII[lIIlIIIIl[37]], lIIIIIIII[lIIlIIIIl[38]]).replace(lIIIIIIII[lIIlIIIIl[39]], lIIIIIIII[lIIlIIIIl[40]]));
            "".length();
            if (((0x52 ^ 0x71) & ~(4 ^ 0x27)) == 0) continue;
            return null;
        }
        this.plugin.getCages().save().reload();
        return this;
    }

    public HCData preview(final Player player, final Location location) {
        HCData hCData = new HCData(this);
        ArrayList arrayList = new ArrayList(this.arrayData.get(lIIlIIIIl[0]));
        Iterator iterator = arrayList.iterator();
        while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
            HCBlock hCBlock = (HCBlock)iterator.next();
            Location location2 = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ());
            player.sendBlockChange(location2, hCBlock.getMaterial(), hCBlock.getData());
            "".length();
            if (-" ".length() < 0) continue;
            return null;
        }
        if (HCage.llIIlllIIl(this.isAnimated() ? 1 : 0)) {
            hCData.setTaskID(this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, new Runnable(){
                private static final /* synthetic */ int[] lIIIlI;
                /* synthetic */ int current;

                private static boolean lIllIII(int n) {
                    return n != 0;
                }
                {
                    this.current = lIIIlI[0];
                }

                private static void lIlIlIl() {
                    lIIIlI = new int[2];
                    2.lIIIlI[0] = " ".length();
                    2.lIIIlI[1] = (70 + 113 - 95 + 69 ^ 39 + 15 - -74 + 71) & (0x81 ^ 0x8B ^ (0x18 ^ 0x48) ^ -" ".length());
                }

                @Override
                public void run() {
                    if (!2.lIlIllI(this.current, HCage.this.arrayData.size()) || 2.lIlIlll(HCage.this.arrayData.containsKey(this.current) ? 1 : 0)) {
                        this.current = lIIIlI[1];
                    }
                    ArrayList arrayList = new ArrayList((Collection)HCage.this.arrayData.get(this.current));
                    Iterator iterator = arrayList.iterator();
                    while (2.lIllIII(iterator.hasNext() ? 1 : 0)) {
                        HCBlock hCBlock = (HCBlock)iterator.next();
                        Location location2 = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ());
                        player.sendBlockChange(location2, hCBlock.getMaterial(), hCBlock.getData());
                        "".length();
                        if (-" ".length() != "   ".length()) continue;
                        return;
                    }
                    this.current += lIIIlI[0];
                }

                private static boolean lIlIlll(int n) {
                    return n == 0;
                }

                static {
                    2.lIlIlIl();
                }

                private static boolean lIlIllI(int n, int n2) {
                    return n <= n2;
                }
            }, 0L, (long)this.refresh));
        }
        return hCData;
    }

    private static boolean llIIlllllI(int n, int n2) {
        return n < n2;
    }

    public HCage createThrow(Corners corners) {
        Object object;
        if (!HCage.llIlIIIIII(corners.getFirst()) || !HCage.llIlIIIIII(corners.getSecond()) || HCage.llIlIIIIIl(corners.getCenter())) {
            throw new HCageException(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[41]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[42]])));
        }
        ArrayList<HCBlock> arrayList = new ArrayList<HCBlock>();
        Cuboid cuboid = new Cuboid(corners.getFirst(), corners.getSecond());
        Object object2 = cuboid.getBlocks().iterator();
        while (HCage.llIIlllIIl(object2.hasNext() ? 1 : 0)) {
            object = object2.next();
            double d = object.getLocation().getBlockX() - corners.getCenter().getBlockX();
            double d2 = object.getLocation().getBlockY() - corners.getCenter().getBlockY();
            double d3 = object.getLocation().getBlockZ() - corners.getCenter().getBlockZ();
            int n = object.getType().equals((Object)Material.AIR);
            if (HCage.llIIlllIIl(this.arrayData.containsKey(this.arrayData.size() - lIIlIIIIl[1]) ? 1 : 0)) {
                // empty if block
            }
            Iterator<Integer> iterator = this.arrayData.keySet().iterator();
            while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
                int n2 = iterator.next();
                Iterator<HCBlock> iterator2 = this.arrayData.get(n2).iterator();
                while (HCage.llIIlllIIl(iterator2.hasNext() ? 1 : 0)) {
                    HCBlock hCBlock = iterator2.next();
                    if (HCage.llIIlllIII(HCage.llIIllllll(hCBlock.getX(), d)) && HCage.llIIlllIII(HCage.llIIllllll(hCBlock.getY(), d2)) && HCage.llIIlllIII(HCage.llIIllllll(hCBlock.getZ(), d3)) && HCage.llIIlllIII(hCBlock.getMaterial().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0) && HCage.llIIlllIIl(object.getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                        n = Boolean.FALSE.booleanValue() ? 1 : 0;
                        "".length();
                        if (-" ".length() < ((0x26 ^ 0x72) & ~(0x36 ^ 0x62))) break;
                        return null;
                    }
                    "".length();
                    if ((0x95 ^ 0x91) >= "  ".length()) continue;
                    return null;
                }
                "".length();
                if (-"   ".length() < 0) continue;
                return null;
            }
            if (HCage.llIIlllIIl(n)) {
                "".length();
                if ("   ".length() > "  ".length()) continue;
                return null;
            }
            arrayList.add(new HCBlock(object.getType(), object.getData(), d, d2, d3));
            "".length();
            "".length();
            if ("   ".length() != " ".length()) continue;
            return null;
        }
        if (HCage.llIIlllIIl(this.arrayData.containsKey(lIIlIIIIl[0]) ? 1 : 0)) {
            object2 = new ArrayList(this.arrayData.get(lIIlIIIIl[0]));
            object = object2.iterator();
            while (HCage.llIIlllIIl(object.hasNext() ? 1 : 0)) {
                HCBlock hCBlock = (HCBlock)object.next();
                arrayList.removeIf(hCBlock2 -> {
                    int n;
                    if (HCage.llIIlllIII(HCage.llIlIIlIII(hCBlock.getX(), hCBlock2.getX())) && HCage.llIIlllIII(HCage.llIlIIlIII(hCBlock.getY(), hCBlock2.getY())) && HCage.llIIlllIII(HCage.llIlIIlIII(hCBlock.getZ(), hCBlock2.getZ())) && HCage.llIIlllIIl(hCBlock.getMaterial().equals((Object)hCBlock2.getMaterial()) ? 1 : 0) && HCage.llIlIIlIlI(hCBlock.getData(), hCBlock2.getData()) && HCage.llIIlllIII(hCBlock2.getMaterial().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                        n = lIIlIIIIl[1];
                        "".length();
                        if ((0x20 ^ 0x6B ^ (0xEE ^ 0xA1)) <= 0) {
                            return ((155 + 34 - 106 + 75 ^ 1 + 141 - 32 + 53) & (0x52 ^ 0x67 ^ (0x11 ^ 0x19) ^ -" ".length())) != 0;
                        }
                    } else {
                        n = lIIlIIIIl[0];
                    }
                    return n != 0;
                });
                "".length();
                "".length();
                if (null == null) continue;
                return null;
            }
        }
        if (!HCage.llIlIIIllI(arrayList.size(), lIIlIIIIl[1]) || HCage.llIIlllIIl(this.arrayData.containsKey(this.arrayData.size() - lIIlIIIIl[1]) ? 1 : 0) && HCage.llIIlllIIl(arrayList.equals(this.arrayData.get(this.arrayData.size() - lIIlIIIIl[1])) ? 1 : 0)) {
            throw new HCageException(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[43]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[44]])));
        }
        this.arrayData.put(this.arrayData.size(), arrayList);
        "".length();
        return this;
    }

    public HCage create(Corners corners) {
        try {
            this.createThrow(corners);
            "".length();
            "".length();
        }
        catch (HCageException hCageException) {
            hCageException.printStackTrace();
        }
        if ((0xB8 ^ 0xBC) <= -" ".length()) {
            return null;
        }
        return this;
    }

    public HCData paste(final Location location) {
        HCData hCData = new HCData(this);
        ArrayList arrayList = new ArrayList(this.arrayData.get(lIIlIIIIl[0]));
        Iterator iterator = arrayList.iterator();
        while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
            HCBlock hCBlock = (HCBlock)iterator.next();
            Block block = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ()).getBlock();
            block.setType(hCBlock.getMaterial());
            BlockState blockState = block.getState();
            blockState.getData().setData(hCBlock.getData());
            blockState.update(lIIlIIIIl[1]);
            "".length();
            "".length();
            if (((0x59 ^ 0x4F ^ (0xD3 ^ 0x90)) & (0x7A ^ 0x70 ^ (0xD2 ^ 0x8D) ^ -" ".length())) <= ((0xC5 ^ 0x83 ^ (4 ^ 0x1E)) & (0x52 ^ 0x4A ^ (0x39 ^ 0x7D) ^ -" ".length()))) continue;
            return null;
        }
        if (HCage.llIIlllIIl(this.isAnimated() ? 1 : 0)) {
            hCData.setTaskID(this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, new Runnable(){
                /* synthetic */ int current;
                private static final /* synthetic */ int[] llllllll;

                private static void lIlIllIlll() {
                    llllllll = new int[2];
                    1.llllllll[0] = " ".length();
                    1.llllllll[1] = (0x50 ^ 0x2B ^ (0x76 ^ 0x2A)) & (0x4C ^ 0x36 ^ (0xCC ^ 0x91) ^ -" ".length());
                }

                private static boolean lIlIlllIlI(int n) {
                    return n != 0;
                }

                @Override
                public void run() {
                    if (!1.lIlIlllIII(this.current, HCage.this.arrayData.size()) || 1.lIlIlllIIl(HCage.this.arrayData.containsKey(this.current) ? 1 : 0)) {
                        this.current = llllllll[1];
                    }
                    ArrayList arrayList = new ArrayList((Collection)HCage.this.arrayData.get(this.current));
                    Iterator iterator = arrayList.iterator();
                    while (1.lIlIlllIlI(iterator.hasNext() ? 1 : 0)) {
                        HCBlock hCBlock = (HCBlock)iterator.next();
                        Block block = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ()).getBlock();
                        if (1.lIlIlllIlI(block.getType().equals((Object)XMaterial.AIR.parseMaterial()) ? 1 : 0)) {
                            "".length();
                            if (" ".length() != (0x2E ^ 0x50 ^ (0x32 ^ 0x48))) continue;
                            return;
                        }
                        if (1.lIlIlllIlI(block.getType().equals((Object)hCBlock.getMaterial()) ? 1 : 0)) {
                            block.setData(hCBlock.getData());
                            "".length();
                            if ("  ".length() != " ".length()) continue;
                            return;
                        }
                        block.setType(hCBlock.getMaterial());
                        BlockState blockState = block.getState();
                        blockState.getData().setData(hCBlock.getData());
                        blockState.update(llllllll[0]);
                        "".length();
                        "".length();
                        if (-" ".length() < "  ".length()) continue;
                        return;
                    }
                    this.current += llllllll[0];
                }

                private static boolean lIlIlllIII(int n, int n2) {
                    return n <= n2;
                }
                {
                    this.current = llllllll[0];
                }

                private static boolean lIlIlllIIl(int n) {
                    return n == 0;
                }

                static {
                    1.lIlIllIlll();
                }
            }, 0L, (long)this.refresh));
        }
        return hCData;
    }

    private static void llIIIIlIIl() {
        lIIIIIIII = new String[lIIlIIIIl[51]];
        HCage.lIIIIIIII[HCage.lIIlIIIIl[0]] = HCage.lIlIlllIll("Onav9vPtti0=", "PEyHL");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[1]] = HCage.lIlIllllll("eT8BARU+PBcaFzk=", "WOdsx");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[2]] = HCage.lIllIIIIII("hhKM4pb6HgY=", "JomsW");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[3]] = HCage.lIlIllllll("dEsgCD0lSyoILHYDJRE9dgoqHngmDjYKMSUYLQg2eA==", "VkDgX");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[4]] = HCage.lIlIlllIll("H3yRovW1j8w=", "wGeJq");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[5]] = HCage.lIllIIIIII("d9o+5ozKdyc=", "lhDsd");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[6]] = HCage.lIlIllllll("MzQqNWJS", "pUMPB");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[7]] = HCage.lIllIIIIII("4tviyIGU5n6n9KFcZUHb+Q==", "bPlbv");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[8]] = HCage.lIlIllllll("MgcsIAV/", "QfKEv");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[9]] = HCage.lIlIllllll("ZSgzLhouKT4=", "KZVHh");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[10]] = HCage.lIllIIIIII("NXvHvUxCioM=", "INzNC");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[11]] = HCage.lIlIllllll("RSc9CgQOJjA=", "kUXlv");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[12]] = HCage.lIllIIIIII("JivrljsjdDw=", "ULjuy");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[13]] = HCage.lIlIlllIll("shJTSrGYaM4=", "BXOBh");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[14]] = HCage.lIllIIIIII("99FFb0aQz94=", "CAzpb");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[15]] = HCage.lIlIlllIll("jSSnLd7r7cevIWZClbcJZA==", "eeDPE");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[16]] = HCage.lIlIlllIll("njxNWeZ4whE=", "HtQgv");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[17]] = HCage.lIlIllllll("SBoqJhADNjgiBxEMPyk=", "fiZGs");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[18]] = HCage.lIlIllllll("LRY1NRxg", "NwRPo");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[19]] = HCage.lIlIlllIll("Ha6sgI/tRDjf5rbsT4UL0g==", "CpDXj");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[20]] = HCage.lIllIIIIII("YpNed8eOSW0=", "RRrfV");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[21]] = HCage.lIllIIIIII("J7bKdCs1+COoKffR0bqfrg==", "iOVPC");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[22]] = HCage.lIllIIIIII("f/f7VSuG4fI=", "Wijbk");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[23]] = HCage.lIlIllllll("TCEUHTA=", "bEuiQ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[24]] = HCage.lIllIIIIII("L3jUIl+8r+I=", "qcuYf");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[25]] = HCage.lIllIIIIII("nhR291qF6i4=", "QsPRP");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[26]] = HCage.lIlIllllll("Tms=", "bKLbS");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[27]] = HCage.lIllIIIIII("boFJYiNd97Y=", "pXFfH");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[28]] = HCage.lIlIlllIll("U7Ub8ve1Mqemfg25ERjNSA==", "LpXqM");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[29]] = HCage.lIlIlllIll("tWohrInSe50=", "JHEnC");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[30]] = HCage.lIlIlllIll("tA/IOrrKols=", "qEDVQ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[31]] = HCage.lIllIIIIII("foKGjsCZSXE=", "RCfvJ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[32]] = HCage.lIlIlllIll("1Oy4CC18NXxHfRpjmn+1QA==", "IRawC");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[33]] = HCage.lIlIllllll("GQk2NCJU", "zhQQQ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[34]] = HCage.lIlIlllIll("psqJE+YriOJ70hX3KrwA3w==", "thaBl");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[35]] = HCage.lIllIIIIII("Jbm2VIjoBXs=", "WKBAJ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[36]] = HCage.lIlIlllIll("prTN4IqnwTw=", "dkRpP");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[37]] = HCage.lIlIlllIll("+vBDBerkKew=", "QDaOZ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[38]] = HCage.lIllIIIIII("TwIryorJpsQ=", "cINYp");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[39]] = HCage.lIlIllllll("Mg==", "opRrN");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[40]] = HCage.lIlIllllll("", "poCwg");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[41]] = HCage.lIlIllllll("JCAOTiEfOwIaOB8mGE4lH2gIHDQRPA5OJRgtSww+CGhJ", "pHknQ");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[42]] = HCage.lIlIllllll("TksOMT1MBQA3eB8ODjc9CEsMLCoeDgw3NBVF", "lkoCX");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[43]] = HCage.lIllIIIIII("kdKXOcv+FbLpAH0R1yEL6g==", "NVlNn");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[44]] = HCage.lIlIlllIll("f53TA6txkCnuNWYO789m1QC5N0PzJYOlBWl/HUNT8jU=", "dQgPu");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[45]] = HCage.lIllIIIIII("j+lnpEUQxtL+T379aSPB3Doz2w1Ub6ImTXhUwBocleCq9ZcIC3Oflg==", "WgDkW");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[46]] = HCage.lIllIIIIII("QcebxdXHbXk=", "unBaq");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[47]] = HCage.lIlIlllIll("NO8HVvekFpo=", "YcQGE");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[48]] = HCage.lIlIllllll("UQ==", "jTadk");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[49]] = HCage.lIlIlllIll("Vr4sMFa5BIM=", "vIpEw");
        HCage.lIIIIIIII[HCage.lIIlIIIIl[50]] = HCage.lIlIllllll("Qg==", "ynZaj");
    }

    private static boolean llIlIIIllI(int n, int n2) {
        return n >= n2;
    }

    private static String lIlIlllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIIIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIIllIlll() {
        lIIlIIIIl = new int[52];
        HCage.lIIlIIIIl[0] = (0x90 ^ 0x9C ^ (5 ^ 0x58)) & (0xCD ^ 0x96 ^ (0x6E ^ 0x64) ^ -" ".length());
        HCage.lIIlIIIIl[1] = " ".length();
        HCage.lIIlIIIIl[2] = "  ".length();
        HCage.lIIlIIIIl[3] = "   ".length();
        HCage.lIIlIIIIl[4] = 0x68 ^ 0x6C;
        HCage.lIIlIIIIl[5] = 0x33 ^ 0x17 ^ (0x6F ^ 0x4E);
        HCage.lIIlIIIIl[6] = 0x1C ^ 0x1A;
        HCage.lIIlIIIIl[7] = 0x32 ^ 0x35;
        HCage.lIIlIIIIl[8] = 0x94 ^ 0x9C;
        HCage.lIIlIIIIl[9] = 0x40 ^ 0x48 ^ " ".length();
        HCage.lIIlIIIIl[10] = 0x3A ^ 0x30;
        HCage.lIIlIIIIl[11] = 4 ^ 0xF;
        HCage.lIIlIIIIl[12] = 0x4F ^ 0x24 ^ (0xD2 ^ 0xB5);
        HCage.lIIlIIIIl[13] = 0x59 ^ 0x2A ^ (0x70 ^ 0xE);
        HCage.lIIlIIIIl[14] = 0x23 ^ 0x57 ^ (0x35 ^ 0x4F);
        HCage.lIIlIIIIl[15] = 0xF7 ^ 0x94 ^ (0xCA ^ 0xA6);
        HCage.lIIlIIIIl[16] = 6 + 85 - -55 + 35 ^ 127 + 57 - 177 + 158;
        HCage.lIIlIIIIl[17] = 2 ^ 0x13;
        HCage.lIIlIIIIl[18] = 0x4A ^ 0x58;
        HCage.lIIlIIIIl[19] = 106 + 31 - 11 + 23 ^ 119 + 123 - 139 + 31;
        HCage.lIIlIIIIl[20] = 0x64 ^ 5 ^ (0x74 ^ 1);
        HCage.lIIlIIIIl[21] = 0xC ^ 0x19;
        HCage.lIIlIIIIl[22] = 0x19 ^ 0x49 ^ (0x1B ^ 0x5D);
        HCage.lIIlIIIIl[23] = 0x5D ^ 0x4A;
        HCage.lIIlIIIIl[24] = 0x44 ^ 0x5C;
        HCage.lIIlIIIIl[25] = 0xB2 ^ 0xAB;
        HCage.lIIlIIIIl[26] = 0x8A ^ 0x90;
        HCage.lIIlIIIIl[27] = 0xB3 ^ 0xA8;
        HCage.lIIlIIIIl[28] = 0x43 ^ 0x5F;
        HCage.lIIlIIIIl[29] = 0x51 ^ 0x23 ^ (0xFD ^ 0x92);
        HCage.lIIlIIIIl[30] = 0x81 ^ 0x9F;
        HCage.lIIlIIIIl[31] = 0xD8 ^ 0xC7;
        HCage.lIIlIIIIl[32] = 0x5D ^ 0x7D;
        HCage.lIIlIIIIl[33] = 0x42 ^ 0x7F ^ (0x21 ^ 0x3D);
        HCage.lIIlIIIIl[34] = 0x56 ^ 0x74;
        HCage.lIIlIIIIl[35] = 0x35 ^ 0x16;
        HCage.lIIlIIIIl[36] = 0x1B ^ 0x3F;
        HCage.lIIlIIIIl[37] = 0x6D ^ 0x48;
        HCage.lIIlIIIIl[38] = 0x87 ^ 0xA1;
        HCage.lIIlIIIIl[39] = 9 ^ 0x37 ^ (0xB5 ^ 0xAC);
        HCage.lIIlIIIIl[40] = 8 ^ 0x42 ^ (3 ^ 0x61);
        HCage.lIIlIIIIl[41] = 0x90 ^ 0xB9;
        HCage.lIIlIIIIl[42] = 0x60 ^ 0x4A;
        HCage.lIIlIIIIl[43] = 0x8B ^ 0xA0;
        HCage.lIIlIIIIl[44] = 0xCA ^ 0x8D ^ (0x39 ^ 0x52);
        HCage.lIIlIIIIl[45] = 0xA2 ^ 0x8F;
        HCage.lIIlIIIIl[46] = 17 + 87 - 32 + 72 ^ 144 + 125 - 204 + 125;
        HCage.lIIlIIIIl[47] = 0x6B ^ 0x44;
        HCage.lIIlIIIIl[48] = 0xF7 ^ 0xC7;
        HCage.lIIlIIIIl[49] = 0xC7 ^ 0xA8 ^ (0xE1 ^ 0xBF);
        HCage.lIIlIIIIl[50] = 0x7D ^ 0x2B ^ (0x72 ^ 0x16);
        HCage.lIIlIIIIl[51] = 0x7B ^ 0xB ^ (0x4A ^ 9);
    }

    private static int llIIllllll(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    public String getName() {
        return this.name;
    }

    public boolean isPermission() {
        return this.permission;
    }

    public boolean isAnimated() {
        boolean bl;
        if (HCage.llIIllllII(this.getAnimations(), lIIlIIIIl[1])) {
            bl = lIIlIIIIl[1];
            "".length();
            if (-" ".length() >= "   ".length()) {
                return ((0x96 ^ 0x83 ^ (0x75 ^ 0x7B)) & (7 + 58 - -60 + 16 ^ 102 + 18 - -19 + 11 ^ -" ".length())) != 0;
            }
        } else {
            bl = lIIlIIIIl[0];
        }
        return bl;
    }

    public int getPrice() {
        return this.price;
    }

    private static boolean llIlIIlIlI(int n, int n2) {
        return n == n2;
    }

    private static int llIlIIlIII(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    public void remove(Location location, boolean bl, HCData hCData) {
        if (HCage.llIlIIIIIl(location)) {
            try {
                throw new HCageException(lIIIIIIII[lIIlIIIIl[45]]);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return;
            }
        }
        if (HCage.llIIlllIIl(bl ? 1 : 0)) {
            if (HCage.llIlIIIIII(hCData) && HCage.llIIlllIIl(hCData.getTaskID())) {
                this.plugin.getServer().getScheduler().cancelTask(hCData.getTaskID());
            }
            if (HCage.llIIlllIIl(this.isAnimated() ? 1 : 0)) {
                Iterator<Integer> iterator = this.arrayData.keySet().iterator();
                while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
                    Block block;
                    HCBlock hCBlock;
                    int n = iterator.next();
                    Iterator<HCBlock> iterator2 = this.arrayData.get(n).iterator();
                    while (HCage.llIIlllIIl(iterator2.hasNext() ? 1 : 0)) {
                        hCBlock = iterator2.next();
                        block = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ()).getBlock();
                        if (HCage.llIIlllIII(block.getType().isSolid() ? 1 : 0)) {
                            block.setType(XMaterial.AIR.parseMaterial());
                            block.getState().update(lIIlIIIIl[1]);
                            "".length();
                        }
                        "".length();
                        if (-"   ".length() < 0) continue;
                        return;
                    }
                    iterator2 = this.arrayData.get(n).iterator();
                    while (HCage.llIIlllIIl(iterator2.hasNext() ? 1 : 0)) {
                        hCBlock = iterator2.next();
                        block = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ()).getBlock();
                        block.setType(XMaterial.AIR.parseMaterial());
                        block.getState().update(lIIlIIIIl[1]);
                        "".length();
                        "".length();
                        if (-"   ".length() <= 0) continue;
                        return;
                    }
                    "".length();
                    if ("  ".length() != 0) continue;
                    return;
                }
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                Block block;
                HCBlock hCBlock;
                Iterator<HCBlock> iterator = this.arrayData.get(lIIlIIIIl[0]).iterator();
                while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
                    hCBlock = iterator.next();
                    block = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ()).getBlock();
                    if (HCage.llIIlllIII(block.getType().isSolid() ? 1 : 0)) {
                        block.setType(XMaterial.AIR.parseMaterial());
                        block.getState().update(lIIlIIIIl[1]);
                        "".length();
                    }
                    "".length();
                    if ((0x19 ^ 0x1D) > "  ".length()) continue;
                    return;
                }
                iterator = this.arrayData.get(lIIlIIIIl[0]).iterator();
                while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
                    hCBlock = iterator.next();
                    block = new Location(location.getWorld(), location.getX() + hCBlock.getX(), location.getY() + hCBlock.getY(), location.getZ() + hCBlock.getZ()).getBlock();
                    block.setType(XMaterial.AIR.parseMaterial());
                    block.getState().update(lIIlIIIIl[1]);
                    "".length();
                    "".length();
                    if ((9 ^ 0xD) > 0) continue;
                    return;
                }
                "".length();
                if ((0x4E ^ 0x62 ^ (0x6D ^ 0x45)) == 0) {
                    return;
                }
            }
        } else {
            int n = location.getBlockY() - lIIlIIIIl[1];
            while (HCage.llIIlllIII(location.getWorld().getBlockAt(location.getBlockX(), n, location.getBlockZ()).getType().isTransparent() ? 1 : 0)) {
                location.getWorld().getBlockAt(location.getBlockX(), n, location.getBlockZ()).setType(XMaterial.AIR.parseMaterial());
                --n;
                "".length();
                if (-" ".length() < (0xDC ^ 0x9A ^ (0x5A ^ 0x18))) continue;
                return;
            }
        }
    }

    public HCage loadThrow() {
        if (HCage.llIIlllIII(this.plugin.getCages().isSet(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[0]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[1]]))) ? 1 : 0)) {
            throw new HCageException(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[2]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[3]])));
        }
        if (HCage.llIIlllIII(this.plugin.getCages().isSet(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[4]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[5]]))) ? 1 : 0)) {
            throw new HCageException(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[6]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[7]])));
        }
        if (HCage.llIIlllIIl(this.plugin.getCages().isSet(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[8]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[9]]))) ? 1 : 0)) {
            this.refresh = this.plugin.getCages().getInt(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[10]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[11]])));
        }
        this.price = this.plugin.getCages().getInt(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[12]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[13]])));
        this.permission = this.plugin.getCages().getBoolean(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[14]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[15]])));
        if (HCage.llIIlllIII(this.plugin.getCages().isSet(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[16]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[17]]))) ? 1 : 0)) {
            this.plugin.getCages().set(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[18]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[19]])), lIIlIIIIl[5]);
            this.plugin.getCages().save();
            "".length();
        }
        this.spaceBetween = this.plugin.getCages().getInt(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[20]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[21]])));
        Iterator iterator = this.plugin.getCages().getConfigurationSection(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[22]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[23]]))).getKeys(lIIlIIIIl[0]).iterator();
        while (HCage.llIIlllIIl(iterator.hasNext() ? 1 : 0)) {
            String string2 = (String)iterator.next();
            ArrayList arrayList = new ArrayList();
            Arrays.asList(this.plugin.getCages().getString(String.valueOf(new StringBuilder().append(lIIIIIIII[lIIlIIIIl[24]]).append(this.name).append(lIIIIIIII[lIIlIIIIl[25]]).append(string2))).split(lIIIIIIII[lIIlIIIIl[26]])).forEach(string -> {
                String[] stringArray = string.split(lIIIIIIII[lIIlIIIIl[50]]);
                arrayList.add(new HCBlock(Material.matchMaterial((String)stringArray[lIIlIIIIl[3]]), (byte)Double.parseDouble(stringArray[lIIlIIIIl[4]]), Double.parseDouble(stringArray[lIIlIIIIl[0]]), Double.parseDouble(stringArray[lIIlIIIIl[1]]), Double.parseDouble(stringArray[lIIlIIIIl[2]])));
                "".length();
            });
            this.arrayData.put(Integer.parseInt(string2), arrayList);
            "".length();
            "".length();
            if (null == null) continue;
            return null;
        }
        return this;
    }

    private static boolean llIlIIIIIl(Object object) {
        return object == null;
    }

    private static boolean llIlIIIIII(Object object) {
        return object != null;
    }

    public int getSpaceBetween() {
        return this.spaceBetween;
    }

    public HashMap<Integer, List<HCBlock>> getArrayData() {
        return this.arrayData;
    }

    public HCage(HSkyWars hSkyWars, String string) {
        this.plugin = hSkyWars;
        this.name = string;
        this.arrayData = new HashMap();
    }

    public int getRefresh() {
        return this.refresh;
    }

    private static boolean llIIlllIIl(int n) {
        return n != 0;
    }

    private static boolean llIIllllII(int n, int n2) {
        return n > n2;
    }

    public HCage load() {
        try {
            this.loadThrow();
            "".length();
            "".length();
        }
        catch (HCageException hCageException) {
            hCageException.printStackTrace();
        }
        if (null != null) {
            return null;
        }
        return this;
    }
}

