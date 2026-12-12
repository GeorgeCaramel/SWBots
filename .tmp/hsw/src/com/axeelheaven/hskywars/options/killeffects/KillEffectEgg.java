/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.bukkit.Effect
 *  org.bukkit.Location
 *  org.bukkit.entity.Chicken
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Item
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package com.axeelheaven.hskywars.options.killeffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.killeffects.KillEffect;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.axeelheaven.hskywars.util.xseries.XSound;
import io.netty.util.internal.ThreadLocalRandom;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class KillEffectEgg
implements KillEffect {
    private static final /* synthetic */ int[] llIllIIll;
    private /* synthetic */ int currentHead;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] llIllIIII;
    private final /* synthetic */ List<ItemStack> items;
    private final /* synthetic */ String name;
    private final /* synthetic */ boolean permission;

    @Override
    public int getPrice() {
        return this.price;
    }

    private static void lIlIIIIlllI() {
        llIllIIII = new String[llIllIIll[20]];
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[0]] = KillEffectEgg.lIlIIIIIllI("ZI0c81a9kTs=", "TfqCe");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[1]] = KillEffectEgg.lIlIIIIlIIl("Jh0XPXhhRhcoOjocESgxYAQKIyctGwIrNmAHBjltOgwbOTc8DEx7d3gPVCtxKFpWfnR7WVV7cHgNVitxewtXeCZ5DwcrcCpRAiwgfF9TfXp6XFV7d3cMBSggd1gGeSF9CFoudw==", "NicMB");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[2]] = KillEffectEgg.lIlIIIIlIIl("LyYE", "ZThep");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[3]] = KillEffectEgg.lIlIIIIlIIl("GxA7KnRcSzs/NgcRPT89XQkmNCsQFi48Ol0KKi5hBwE3LjsBAWBvdhFdKmh3EgZ+O3lKUSpoLEtceDwvFVUtay9AVX9oexZTLDl9Q1N8aX1DBSk/LUBTeml3QAZ7bygSV3xvKkI=", "sdOZN");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[4]] = KillEffectEgg.lIlIIIIlIIl("Fj0q", "cOFyX");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[5]] = KillEffectEgg.lIlIIIIIllI("EmMj0yWjWXsK5VBRpLaq0o5Piaky+qg3Ft5/xeTGEVszpsLNptaPh3xYbgt8WFnUawU3qBZ1ud2CZFM32y90V6ew1E418q4gSDhNIrMSjYMzLx18QbiJiW96NJUtG9C2", "iZawF");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[6]] = KillEffectEgg.lIlIIIIIllI("nMK06yCANvM=", "sBZHg");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[7]] = KillEffectEgg.lIlIIIIIllI("YNmhoSVRibKvqBppZIM+H5BGM3bkNY7K8kCpLi1CRC7803e6fqCKDNAEj5eVt+7zCF0tj3r0otJjSwsJF7xJfJzDhrQd93fwrzvL9Gdfyti82TYPz9oZq49XpDB2orEwJq2ycfiTJgk=", "FlzWo");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[8]] = KillEffectEgg.lIlIIIIIllI("1kILYhgBLmI=", "bTChH");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[9]] = KillEffectEgg.lIlIIIIlIIl("ISQWHkhmfxYLCj0lEAsBZz0LABcqIgMIBmc+BxpdPTUaGgc7NU0MQS1mWwxAejEHW0t7M1RaRSwyWgoRLDJbChMoMwdaRnhjWwhFfWgHWUF9NAFWRnBmUFhDejNRWEQoYFoM", "IPbnr");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[10]] = KillEffectEgg.lIlIIIIlIIl("IiMr", "WQGNs");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[11]] = KillEffectEgg.lIlIIIIlIIl("Bh0XCnNBRhcfMRocER86QAQKFCwNGwIcPUAHBg5mGgwbDjwcDExOLAxcAhgrX1tQT3tZCFQbeAhcAEN8VlBUS3xXX1cYfFcPVExxXF1aSH8KWgFDcVwPAkJ9X1gHTn9eXwBNcA==", "niczI");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[12]] = KillEffectEgg.lIlIIIIIllI("2yWDyNeNOCo=", "DUvLK");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[13]] = KillEffectEgg.lIlIIIIlIIl("OAMXKXN/WBc8MSQCETw6fhoKNywzBQI/PX4ZBi1mJBIbLTwiEkw7ezMTVj0vaRNUP3g2FltqfWERADosYhFQOnhhTwZrL2VGVDx9NEUHYHA0EVE6fGETVWgtaUQGPX42T1A8eGM=", "PwcYI");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[14]] = KillEffectEgg.lIlIIIIIllI("nwRV13IsTUc=", "JevSS");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[15]] = KillEffectEgg.lIlIIIIllIl("4fnHCogH6LUQykTARXCoR2++NUwzVPCu8Lo9oL1INsjxJZbaNJAjzHL9gdogVj1YrXXivxBw9MfRb6NtsEFvi879qWpdcJ5FADvBvQLhnYdqSjxn3TQPAzTwMnbzvYm389zRAJsVQec=", "ppokp");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[16]] = KillEffectEgg.lIlIIIIllIl("zoxqPpnqDwE=", "BnYgU");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[17]] = KillEffectEgg.lIlIIIIlIIl("AwEfNX5EWh8gPB8AGSA3RRgCKyEIBwojMEUbDjFrHxATMTEZEEQjcVtMWHImWURefCJbFg4gIV8TCiYgD0EKJyJYQFN2JQhAXiF2X01fJiBZQFhxc11HWnB3XkEPdiBcEw5xcQ==", "kukED");
        KillEffectEgg.llIllIIII[KillEffectEgg.llIllIIll[18]] = KillEffectEgg.lIlIIIIllIl("lTLJnXZeJ00=", "xGVmI");
    }

    private static void lIlIIIlIlll() {
        llIllIIll = new int[21];
        KillEffectEgg.llIllIIll[0] = (94 + 11 - 6 + 39 ^ 167 + 127 - 274 + 154) & (0x93 ^ 0x8F ^ (0x95 ^ 0xAD) ^ -" ".length());
        KillEffectEgg.llIllIIll[1] = " ".length();
        KillEffectEgg.llIllIIll[2] = "  ".length();
        KillEffectEgg.llIllIIll[3] = "   ".length();
        KillEffectEgg.llIllIIll[4] = 0x76 ^ 0x3F ^ (0x1D ^ 0x50);
        KillEffectEgg.llIllIIll[5] = 0x5D ^ 0x58;
        KillEffectEgg.llIllIIll[6] = 0x58 ^ 0x5E;
        KillEffectEgg.llIllIIll[7] = 0x6F ^ 0x68;
        KillEffectEgg.llIllIIll[8] = 0xCB ^ 0xC7 ^ (0xAE ^ 0xAA);
        KillEffectEgg.llIllIIll[9] = 0x52 ^ 0x5B;
        KillEffectEgg.llIllIIll[10] = 4 + 60 - -24 + 64 ^ 75 + 94 - 88 + 65;
        KillEffectEgg.llIllIIll[11] = 0x42 ^ 0x32 ^ (0x47 ^ 0x3C);
        KillEffectEgg.llIllIIll[12] = 0x8A ^ 0x86;
        KillEffectEgg.llIllIIll[13] = 0x51 ^ 0x5C;
        KillEffectEgg.llIllIIll[14] = 0xBA ^ 0x9A ^ (0x15 ^ 0x3B);
        KillEffectEgg.llIllIIll[15] = 0x62 ^ 0x49 ^ (0x90 ^ 0xB4);
        KillEffectEgg.llIllIIll[16] = 77 + 91 - 136 + 101 ^ 25 + 39 - 53 + 138;
        KillEffectEgg.llIllIIll[17] = 0x47 ^ 0x76 ^ (0x5F ^ 0x7F);
        KillEffectEgg.llIllIIll[18] = 0x63 ^ 0x71;
        KillEffectEgg.llIllIIll[19] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        KillEffectEgg.llIllIIll[20] = 0xAC ^ 0xBF;
    }

    @Override
    public Object execute(Player player, Player player2) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            /* synthetic */ int duration;
            private static final /* synthetic */ String[] lIIIlllII;
            private static final /* synthetic */ int[] lIIIlllIl;
            final /* synthetic */ List<Item> items;

            private static void llIIIlllIl() {
                lIIIlllIl = new int[3];
                1.lIIIlllIl[0] = 0xB9 ^ 0xB3;
                1.lIIIlllIl[1] = " ".length();
                1.lIIIlllIl[2] = (20 + 90 - 107 + 141 ^ 100 + 0 - -17 + 15) & (0x45 ^ 0x2E ^ 1 + 6 - -100 + 20 ^ -" ".length());
            }

            private static void llIIIlIllI() {
                lIIIlllII = new String[lIIIlllIl[1]];
                1.lIIIlllII[1.lIIIlllIl[2]] = 1.llIIIlIlIl("EBkZPBUZGAE6ABkGHioM", "XJReB");
            }

            static {
                1.llIIIlllIl();
                1.llIIIlIllI();
            }
            {
                this.duration = lIIIlllIl[0];
                this.items = new ArrayList<Item>();
            }

            private static boolean llIIIllllI(int n, int n2) {
                return n < n2;
            }

            public void run() {
                if (1.llIIIllllI(this.duration, lIIIlllIl[1])) {
                    this.cancel();
                    final ArrayList arrayList = new ArrayList();
                    this.items.forEach(item -> {
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.STEP_SOUND, (Object)XMaterial.QUARTZ_BLOCK.parseMaterial());
                        item.getLocation().getWorld().playSound(item.getLocation(), XSound.ENTITY_GENERIC_EXPLODE.parseSound(), 1.0f, 1.0f);
                        item.getLocation().getWorld().playEffect(item.getLocation(), Effect.EXPLOSION_LARGE, lIIIlllIl[0]);
                        Chicken chicken = (Chicken)item.getLocation().getWorld().spawn(item.getLocation(), Chicken.class);
                        chicken.setMaxHealth(2.147483647E9);
                        chicken.setHealth(chicken.getMaxHealth());
                        chicken.setMetadata(lIIIlllII[lIIIlllIl[2]], (MetadataValue)new FixedMetadataValue((Plugin)KillEffectEgg.this.plugin, (Object)this));
                        chicken.setBaby();
                        chicken.setAgeLock(lIIIlllIl[1]);
                        chicken.setRemoveWhenFarAway(lIIIlllIl[2]);
                        arrayList.add(chicken);
                        "".length();
                        item.remove();
                    });
                    new BukkitRunnable(){

                        public void run() {
                            arrayList.forEach(Entity::remove);
                        }
                    }.runTaskLater((Plugin)KillEffectEgg.this.plugin, 100L);
                    "".length();
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    this.items.add(KillEffectEgg.this.spawn(location, KillEffectEgg.this.random(-0.25, 0.25), KillEffectEgg.this.random(-0.25, 0.25)));
                    "".length();
                }
                this.duration -= lIIIlllIl[1];
            }

            private static String llIIIlIlIl(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIIlllIl[2];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIIlllIl[2];
                while (1.llIIIllllI(n3, n2)) {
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
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    @Override
    public String getName() {
        return this.name;
    }

    private static String lIlIIIIllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIllIIll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIllIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (KillEffectEgg.lIlIIIllIII(this.price, llIllIIll[1])) {
            bl = llIllIIll[1];
            "".length();
            if ("  ".length() < -" ".length()) {
                return ((0x1D ^ 0x3E ^ 62 + 33 - -7 + 25) & (0x18 ^ 0xD ^ (0x1C ^ 0x55) ^ -" ".length())) != 0;
            }
        } else {
            bl = llIllIIll[0];
        }
        return bl;
    }

    private static String lIlIIIIIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIllIIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        KillEffectEgg.lIlIIIlIlll();
        KillEffectEgg.lIlIIIIlllI();
    }

    @Override
    public String getType() {
        return llIllIIII[llIllIIll[18]];
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    protected double random(double d, double d2) {
        return d + ThreadLocalRandom.current().nextDouble() * (d2 - d);
    }

    private ItemStack getItem() {
        this.currentHead += llIllIIll[1];
        if (KillEffectEgg.lIlIIIllIIl(this.currentHead, this.items.size())) {
            this.currentHead = llIllIIll[0];
        }
        return this.items.get(this.currentHead).clone();
    }

    private static String lIlIIIIlIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIllIIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIllIIll[0];
        while (KillEffectEgg.lIlIIIllIII(n3, n2)) {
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

    public KillEffectEgg(HSkyWars hSkyWars, boolean bl, int n, String string) {
        this.currentHead = llIllIIll[0];
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.items = new ArrayList<ItemStack>();
        this.name = string;
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[0]], llIllIIII[llIllIIll[1]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[2]], llIllIIII[llIllIIll[3]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[4]], llIllIIII[llIllIIll[5]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[6]], llIllIIII[llIllIIll[7]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[8]], llIllIIII[llIllIIll[9]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[10]], llIllIIII[llIllIIll[11]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[12]], llIllIIII[llIllIIll[13]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[14]], llIllIIII[llIllIIll[15]], llIllIIll[1], null));
        "".length();
        this.items.add(this.plugin.getUtil().getCustomHead(llIllIIII[llIllIIll[16]], llIllIIII[llIllIIll[17]], llIllIIll[1], null));
        "".length();
    }

    private static boolean lIlIIIllIIl(int n, int n2) {
        return n >= n2;
    }

    private Item spawn(Location location, double d, double d2) {
        Item item = location.getWorld().dropItem(location, this.getItem());
        item.setPickupDelay(llIllIIll[19]);
        item.setVelocity(new Vector(d, 0.5, d2));
        return item;
    }

    private static boolean lIlIIIllIII(int n, int n2) {
        return n < n2;
    }
}

