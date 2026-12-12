/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.FireworkEffect
 *  org.bukkit.Location
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.entity.Firework
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.FireworkMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.SkullMeta
 *  org.bukkit.util.io.BukkitObjectInputStream
 *  org.bukkit.util.io.BukkitObjectOutputStream
 *  org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder
 */
package com.axeelheaven.hskywars.util;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.util.Glow;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

public class Util {
    private final /* synthetic */ Glow glowEnchantment;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] llIlIIlII;
    private static final /* synthetic */ int[] llIllIllI;
    private final /* synthetic */ SimpleDateFormat simpleDateFormat;
    private final /* synthetic */ DecimalFormat decimalFormat;
    private final /* synthetic */ ConsoleCommandSender commandSender;

    public void console(String string) {
        this.commandSender.sendMessage(this.plugin.text(string));
    }

    private static String lIIlllIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIllIllI[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIllIllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public String getStringFormInventory(ItemStack[] itemStackArray) {
        String string;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            BukkitObjectOutputStream bukkitObjectOutputStream = new BukkitObjectOutputStream((OutputStream)byteArrayOutputStream);
            bukkitObjectOutputStream.writeInt(itemStackArray.length);
            ItemStack[] itemStackArray2 = itemStackArray;
            int n = itemStackArray2.length;
            int n2 = llIllIllI[0];
            while (Util.lIlIIlIIllI(n2, n)) {
                ItemStack itemStack = itemStackArray2[n2];
                bukkitObjectOutputStream.writeObject((Object)itemStack);
                ++n2;
                "".length();
                if ("  ".length() != -" ".length()) continue;
                return null;
            }
            bukkitObjectOutputStream.close();
            string = Base64Coder.encodeLines((byte[])byteArrayOutputStream.toByteArray());
            "".length();
        }
        catch (Exception exception) {
            return null;
        }
        if ((0x66 ^ 0x63 ^ " ".length()) <= ((102 + 114 - 65 + 27 ^ 22 + 38 - -53 + 16) & (0xD6 ^ 0xA7 ^ (0xD7 ^ 0x95) ^ -" ".length()))) {
            return null;
        }
        return string;
    }

    public int getEXPMultiplier(Player player) {
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[48]]) ? 1 : 0)) {
            return llIllIllI[6];
        }
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[49]]) ? 1 : 0)) {
            return llIllIllI[5];
        }
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[50]]) ? 1 : 0)) {
            return llIllIllI[3];
        }
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[51]]) ? 1 : 0)) {
            return llIllIllI[3];
        }
        return llIllIllI[2];
    }

    public List<String> orderAtoZ(List<String> list) {
        return list.stream().sorted().collect(Collectors.toList());
    }

    private static boolean lIlIIlllIll(int n) {
        return n <= 0;
    }

    private static boolean lIlIIlllIlI(int n) {
        return n < 0;
    }

    public void instantFirework(FireworkEffect fireworkEffect, Location location) {
        Firework firework = (Firework)location.getWorld().spawn(location.clone(), Firework.class);
        FireworkMeta fireworkMeta = firework.getFireworkMeta();
        fireworkMeta.addEffect(fireworkEffect);
        firework.setFireworkMeta(fireworkMeta);
        try {
            Object object = firework.getClass().getMethod(llIlIIlII[llIllIllI[64]], new Class[llIllIllI[0]]).invoke(firework, new Object[llIllIllI[0]]);
            Field field = object.getClass().getDeclaredField(llIlIIlII[llIllIllI[18]]);
            field.setAccessible(llIllIllI[2]);
            field.set(object, llIllIllI[2]);
            "".length();
        }
        catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
        if (" ".length() < " ".length()) {
            return;
        }
    }

    private static int lIlIIlIllll(double d, double d2) {
        return d == d2 ? 0 : (d > d2 ? 1 : -1);
    }

    public void removeItemInHand(Player player) {
        if (Util.lIlIIllIlll(player.getItemInHand())) {
            ItemStack itemStack = player.getItemInHand();
            if (Util.lIlIIlIllIl(itemStack.getAmount(), llIllIllI[2])) {
                itemStack.setAmount(itemStack.getAmount() - llIllIllI[2]);
                "".length();
                if (((0x39 ^ 0x47 ^ (0x6F ^ 0x45)) & (0x68 ^ 0x58 ^ (0x7D ^ 0x19) ^ -" ".length())) != 0) {
                    return;
                }
            } else {
                player.setItemInHand(null);
            }
        }
    }

    private static boolean lIlIIlIIlIl(int n) {
        return n == 0;
    }

    public void executeCommands(Player player, String string2) {
        if (Util.lIlIIlIIlIl(this.plugin.getSettings().isSet(String.valueOf(new StringBuilder().append(llIlIIlII[llIllIllI[97]]).append(string2))) ? 1 : 0)) {
            return;
        }
        this.plugin.getSettings().getStringList(String.valueOf(new StringBuilder().append(llIlIIlII[llIllIllI[98]]).append(string2))).forEach(string -> {
            Bukkit.dispatchCommand((CommandSender)this.commandSender, (String)string.replace(llIlIIlII[llIllIllI[99]], player.getName()));
            "".length();
        });
    }

    public Glow getGlowEnchantment() {
        return this.glowEnchantment;
    }

    public String getStringFormLocation(Location location) {
        return String.valueOf(new StringBuilder().append(location.getWorld().getName()).append(llIlIIlII[llIllIllI[10]]).append(location.getX()).append(llIlIIlII[llIllIllI[11]]).append(location.getY()).append(llIlIIlII[llIllIllI[12]]).append(location.getZ()).append(llIlIIlII[llIllIllI[13]]).append(location.getPitch()).append(llIlIIlII[llIllIllI[14]]).append(location.getYaw()));
    }

    public String getSeconds(int n, boolean bl) {
        int n2 = n / llIllIllI[17];
        int n3 = (n -= n2 * llIllIllI[17]) / llIllIllI[18];
        n -= n3 * llIllIllI[18];
        StringBuilder stringBuilder = new StringBuilder();
        if (Util.lIlIIlIlIll(n2)) {
            if (Util.lIlIIlIIllI(n2, llIllIllI[11])) {
                stringBuilder.append(llIllIllI[19]);
                "".length();
            }
            stringBuilder.append(n2);
            "".length();
            stringBuilder.append(llIllIllI[20]);
            "".length();
            "".length();
            if ((0xC6 ^ 0xC2) <= -" ".length()) {
                return null;
            }
        } else if (Util.lIlIIlIIlII(bl ? 1 : 0)) {
            stringBuilder.append(llIlIIlII[llIllIllI[21]]);
            "".length();
        }
        if (Util.lIlIIlIIllI(n3, llIllIllI[11]) && Util.lIlIIlIllII(n2, llIllIllI[22])) {
            stringBuilder.append(llIllIllI[19]);
            "".length();
        }
        stringBuilder.append(n3);
        "".length();
        stringBuilder.append(llIllIllI[20]);
        "".length();
        if (Util.lIlIIlIIllI(n, llIllIllI[11])) {
            stringBuilder.append(llIllIllI[19]);
            "".length();
        }
        stringBuilder.append(n);
        "".length();
        return String.valueOf(stringBuilder);
    }

    public String formatMilisecondsToSeconds(Long l) {
        float f = ((float)l.longValue() + 0.0f) / 1000.0f;
        Object[] objectArray = new Object[llIllIllI[2]];
        objectArray[Util.llIllIllI[0]] = Float.valueOf(f);
        return String.format(llIlIIlII[llIllIllI[52]], objectArray);
    }

    public String getSeconds(int n) {
        if (Util.lIlIIlIIllI(n, llIllIllI[18])) {
            return String.valueOf(n);
        }
        int n2 = n / llIllIllI[18];
        if (Util.lIlIIlIIllI(n2, llIllIllI[18])) {
            return String.valueOf(n2);
        }
        int n3 = n2 / llIllIllI[18];
        return String.valueOf(n3);
    }

    private static boolean lIlIIllIlIl(Object object) {
        return object == null;
    }

    static {
        Util.lIlIIlIIIlI();
        Util.lIlIIIIllll();
    }

    private static boolean lIlIIlIllII(int n, int n2) {
        return n != n2;
    }

    public Util(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.decimalFormat = new DecimalFormat(llIlIIlII[llIllIllI[0]]);
        this.commandSender = Bukkit.getConsoleSender();
        this.glowEnchantment = new Glow(llIllIllI[1]);
        if (!Util.lIlIIlIIlII(hSkyWars.getSettings().isSet(llIlIIlII[llIllIllI[2]]) ? 1 : 0) || Util.lIlIIlIIlIl(hSkyWars.getSettings().isSet(llIlIIlII[llIllIllI[3]]) ? 1 : 0)) {
            hSkyWars.getSettings().set(llIlIIlII[llIllIllI[4]], llIlIIlII[llIllIllI[5]]);
            hSkyWars.getSettings().set(llIlIIlII[llIllIllI[6]], llIlIIlII[llIllIllI[7]]);
            hSkyWars.getSettings().save();
            "".length();
        }
        this.simpleDateFormat = new SimpleDateFormat(hSkyWars.getSettings().getString(llIlIIlII[llIllIllI[8]]));
        this.simpleDateFormat.setTimeZone(TimeZone.getTimeZone(hSkyWars.getSettings().getString(llIlIIlII[llIllIllI[9]])));
    }

    private static boolean lIlIIllIlll(Object object) {
        return object != null;
    }

    private static String lIIlllIIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIllIllI[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public String formatted(int n, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        HConfiguration hConfiguration = this.plugin.getMessages(string);
        if (Util.lIlIIlIIllI(n, llIllIllI[18])) {
            if (Util.lIlIIlIllIl(n, llIllIllI[2])) {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[23]]));
                "".length();
                "".length();
                if (-" ".length() != -" ".length()) {
                    return null;
                }
            } else {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[24]]));
                "".length();
                "".length();
                if ((72 + 76 - 50 + 34 ^ 70 + 54 - 117 + 121) == -" ".length()) {
                    return null;
                }
            }
        } else {
            int n2 = n / llIllIllI[18];
            if (Util.lIlIIlIllIl(n2, llIllIllI[2])) {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[25]]));
                "".length();
                "".length();
                if (((0x16 ^ 0x12 ^ (0xCD ^ 0xA9)) & (147 + 30 - 165 + 150 ^ 116 + 34 - -11 + 33 ^ -" ".length())) < 0) {
                    return null;
                }
            } else {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[26]]));
                "".length();
            }
        }
        return String.valueOf(stringBuilder);
    }

    public Color stringToColor(String string) {
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[80]]) ? 1 : 0)) {
            return Color.AQUA;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[81]]) ? 1 : 0)) {
            return Color.BLACK;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[82]]) ? 1 : 0)) {
            return Color.BLUE;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[83]]) ? 1 : 0)) {
            return Color.FUCHSIA;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[84]]) ? 1 : 0)) {
            return Color.GRAY;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[85]]) ? 1 : 0)) {
            return Color.GREEN;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[86]]) ? 1 : 0)) {
            return Color.LIME;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[87]]) ? 1 : 0)) {
            return Color.MAROON;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[88]]) ? 1 : 0)) {
            return Color.NAVY;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[89]]) ? 1 : 0)) {
            return Color.OLIVE;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[90]]) ? 1 : 0)) {
            return Color.ORANGE;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[91]]) ? 1 : 0)) {
            return Color.PURPLE;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[92]]) ? 1 : 0)) {
            return Color.RED;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[93]]) ? 1 : 0)) {
            return Color.SILVER;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[94]]) ? 1 : 0)) {
            return Color.TEAL;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[95]]) ? 1 : 0)) {
            return Color.WHITE;
        }
        if (Util.lIlIIlIIlII(string.equalsIgnoreCase(llIlIIlII[llIllIllI[96]]) ? 1 : 0)) {
            return Color.YELLOW;
        }
        return Color.TEAL;
    }

    public ItemStack[] getInventoryFromString(String string) {
        ItemStack[] itemStackArray;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64Coder.decodeLines((String)string));
            BukkitObjectInputStream bukkitObjectInputStream = new BukkitObjectInputStream((InputStream)byteArrayInputStream);
            ItemStack[] itemStackArray2 = new ItemStack[bukkitObjectInputStream.readInt()];
            int n = llIllIllI[0];
            while (Util.lIlIIlIIllI(n, itemStackArray2.length)) {
                itemStackArray2[n] = (ItemStack)bukkitObjectInputStream.readObject();
                ++n;
                "".length();
                if ((4 ^ 0) > "  ".length()) continue;
                return null;
            }
            bukkitObjectInputStream.close();
            itemStackArray = (ItemStack[])itemStackArray2.clone();
            "".length();
        }
        catch (Exception exception) {
            return null;
        }
        if ("   ".length() < ((0x46 ^ 0x6B) & ~(0x3F ^ 0x12))) {
            return null;
        }
        return itemStackArray;
    }

    private static int lIlIIlllIIl(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    public String formatTime(int n, String string) {
        int n2 = (int)((long)n / 86400L);
        int n3 = (int)((long)(n -= llIllIllI[27] * n2) / 3600L);
        int n4 = (int)((long)(n -= llIllIllI[17] * n3) / 60L);
        int n5 = n -= llIllIllI[18] * n4;
        StringBuilder stringBuilder = new StringBuilder();
        HConfiguration hConfiguration = this.plugin.getMessages(string);
        if (Util.lIlIIlIIlII(n2)) {
            stringBuilder.append(n2).append(llIlIIlII[llIllIllI[28]]);
            "".length();
            if (Util.lIlIIlIllIl(n2, llIllIllI[2])) {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[29]]));
                "".length();
                "".length();
                if (((49 + 84 - 99 + 105 ^ 54 + 24 - -59 + 4) & (47 + 18 - 36 + 113 ^ 19 + 31 - 44 + 130 ^ -" ".length())) > 0) {
                    return null;
                }
            } else {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[30]]));
                "".length();
            }
            stringBuilder.append(llIlIIlII[llIllIllI[31]]);
            "".length();
        }
        if (Util.lIlIIlIIlII(n3)) {
            stringBuilder.append(n3).append(llIlIIlII[llIllIllI[32]]);
            "".length();
            if (Util.lIlIIlIllIl(n3, llIllIllI[2])) {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[33]]));
                "".length();
                "".length();
                if ("  ".length() > (0x16 ^ 0x79 ^ (0x4F ^ 0x24))) {
                    return null;
                }
            } else {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[34]]));
                "".length();
            }
            stringBuilder.append(llIlIIlII[llIllIllI[35]]);
            "".length();
        }
        if (Util.lIlIIlIIlII(n4)) {
            stringBuilder.append(n4).append(llIlIIlII[llIllIllI[36]]);
            "".length();
            if (Util.lIlIIlIllIl(n4, llIllIllI[2])) {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[37]]));
                "".length();
                "".length();
                if (-" ".length() > ((0xD3 ^ 0xAD ^ (0xE3 ^ 0x8F)) & (0x7A ^ 0x27 ^ (0xA ^ 0x45) ^ -" ".length()))) {
                    return null;
                }
            } else {
                stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[38]]));
                "".length();
            }
            stringBuilder.append(llIlIIlII[llIllIllI[39]]);
            "".length();
        }
        stringBuilder.append(n5).append(llIlIIlII[llIllIllI[40]]);
        "".length();
        if (Util.lIlIIlIllIl(n5, llIllIllI[2])) {
            stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[41]]));
            "".length();
            "".length();
            if (null != null) {
                return null;
            }
        } else {
            stringBuilder.append(hConfiguration.getString(llIlIIlII[llIllIllI[42]]));
            "".length();
        }
        stringBuilder.append(llIlIIlII[llIllIllI[43]]);
        "".length();
        return String.valueOf(stringBuilder);
    }

    public String intToK(int n) {
        if (Util.lIlIIllIIlI(n, llIllIllI[74]) && Util.lIlIIlIIllI(n, llIllIllI[75])) {
            return String.valueOf(new StringBuilder().append(String.valueOf(n / llIllIllI[74])).append(llIlIIlII[llIllIllI[76]]));
        }
        if (Util.lIlIIllIIlI(n, llIllIllI[75]) && Util.lIlIIlIIllI(n, llIllIllI[77])) {
            return String.valueOf(new StringBuilder().append(String.valueOf(n / llIllIllI[75])).append(llIlIIlII[llIllIllI[78]]));
        }
        if (Util.lIlIIllIIlI(n, llIllIllI[77])) {
            return String.valueOf(new StringBuilder().append(String.valueOf(n / llIllIllI[77])).append(llIlIIlII[llIllIllI[79]]));
        }
        return String.valueOf(n);
    }

    private static String lIIlllIIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIllIllI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIllIllI[0];
        while (Util.lIlIIlIIllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x1B ^ 2) & ~(0x10 ^ 9)) != -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIlIIllIIIl(int n, int n2) {
        return n <= n2;
    }

    public Location getLocationFormString(String string, String string2) {
        try {
            String[] stringArray = string.split(llIlIIlII[llIllIllI[16]]);
            return new Location(Bukkit.getWorld((String)string2), Double.parseDouble(stringArray[llIllIllI[2]]), Double.parseDouble(stringArray[llIllIllI[3]]), Double.parseDouble(stringArray[llIllIllI[4]]), Float.parseFloat(stringArray[llIllIllI[6]]), Float.parseFloat(stringArray[llIllIllI[5]]));
        }
        catch (Exception exception) {
            return null;
        }
    }

    public int getPointsMultiplier(Player player) {
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[44]]) ? 1 : 0)) {
            return llIllIllI[6];
        }
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[45]]) ? 1 : 0)) {
            return llIllIllI[5];
        }
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[46]]) ? 1 : 0)) {
            return llIllIllI[4];
        }
        if (Util.lIlIIlIIlII(player.hasPermission(llIlIIlII[llIllIllI[47]]) ? 1 : 0)) {
            return llIllIllI[3];
        }
        return llIllIllI[2];
    }

    private static void lIlIIlIIIlI() {
        llIllIllI = new int[101];
        Util.llIllIllI[0] = (143 + 120 - 241 + 129 ^ 109 + 40 - -25 + 6) & (101 + 168 - 53 + 11 ^ 172 + 104 - 234 + 150 ^ -" ".length());
        Util.llIllIllI[1] = 0xC3 ^ 0x9E ^ (0x66 ^ 0x43);
        Util.llIllIllI[2] = " ".length();
        Util.llIllIllI[3] = "  ".length();
        Util.llIllIllI[4] = "   ".length();
        Util.llIllIllI[5] = 7 ^ 3;
        Util.llIllIllI[6] = 0x67 ^ 0x62;
        Util.llIllIllI[7] = 0xB9 ^ 0xBF;
        Util.llIllIllI[8] = 46 + 106 - 53 + 33 ^ 18 + 120 - 36 + 29;
        Util.llIllIllI[9] = 57 + 9 - -83 + 27 ^ 101 + 17 - 33 + 99;
        Util.llIllIllI[10] = 0x34 ^ 0x3D;
        Util.llIllIllI[11] = 0x63 ^ 0x69;
        Util.llIllIllI[12] = 0xCA ^ 0xC1;
        Util.llIllIllI[13] = 0x4B ^ 0x47;
        Util.llIllIllI[14] = 4 + 97 - 13 + 84 ^ 75 + 15 - -48 + 23;
        Util.llIllIllI[15] = 0xB1 ^ 0xBF;
        Util.llIllIllI[16] = 0xE0 ^ 0xB2 ^ (0xFF ^ 0xA2);
        Util.llIllIllI[17] = 0xFFFFFF3C & 0xED3;
        Util.llIllIllI[18] = 0x5C ^ 0x7A ^ (0x5E ^ 0x44);
        Util.llIllIllI[19] = 0x50 ^ 0x60;
        Util.llIllIllI[20] = 0xFB ^ 0xC1;
        Util.llIllIllI[21] = 142 + 140 - 256 + 135 ^ 22 + 173 - 167 + 149;
        Util.llIllIllI[22] = -" ".length();
        Util.llIllIllI[23] = 0xDB ^ 0xBC ^ (0x57 ^ 0x21);
        Util.llIllIllI[24] = 0x16 ^ 0x7B ^ 61 + 25 - 31 + 72;
        Util.llIllIllI[25] = 7 ^ 0x70 ^ (0xA1 ^ 0xC5);
        Util.llIllIllI[26] = 0x7B ^ 0x6F;
        Util.llIllIllI[27] = 0xFFFFDF9C & 0x171E3;
        Util.llIllIllI[28] = 107 + 90 - 183 + 131 ^ 49 + 64 - -17 + 2;
        Util.llIllIllI[29] = 0x21 ^ 0x35 ^ "  ".length();
        Util.llIllIllI[30] = 0x50 ^ 0x13 ^ (0xDE ^ 0x8A);
        Util.llIllIllI[31] = 122 + 159 - 171 + 78 ^ 43 + 95 - -20 + 6;
        Util.llIllIllI[32] = 0x8D ^ 0x94;
        Util.llIllIllI[33] = 0x75 ^ 0x6F;
        Util.llIllIllI[34] = 0xC ^ 0x17;
        Util.llIllIllI[35] = 0xE6 ^ 0x9A ^ (0xD6 ^ 0xB6);
        Util.llIllIllI[36] = 0x5B ^ 0x46;
        Util.llIllIllI[37] = 164 + 143 - 153 + 20 ^ 81 + 77 - 125 + 143;
        Util.llIllIllI[38] = 0x7E ^ 0x61;
        Util.llIllIllI[39] = 0x11 ^ 0x31;
        Util.llIllIllI[40] = 0x25 ^ 0x6E ^ (0x18 ^ 0x72);
        Util.llIllIllI[41] = 0xEA ^ 0x98 ^ (0x6A ^ 0x3A);
        Util.llIllIllI[42] = 0x27 ^ 0x67 ^ (0x5F ^ 0x3C);
        Util.llIllIllI[43] = 0x7B ^ 0x5F;
        Util.llIllIllI[44] = 0x90 ^ 0xB5;
        Util.llIllIllI[45] = 0x1B ^ 0x3D;
        Util.llIllIllI[46] = 0x36 ^ 0x11;
        Util.llIllIllI[47] = 0xCD ^ 0xBF ^ (0x1A ^ 0x40);
        Util.llIllIllI[48] = 0x26 ^ 0x12 ^ (0x5D ^ 0x40);
        Util.llIllIllI[49] = 0x94 ^ 0xBE;
        Util.llIllIllI[50] = 0x35 ^ 0x42 ^ (0xE6 ^ 0xBA);
        Util.llIllIllI[51] = 0x3B ^ 0x6C ^ (0xC0 ^ 0xBB);
        Util.llIllIllI[52] = 0x49 ^ 7 ^ (0x67 ^ 4);
        Util.llIllIllI[53] = 0x2D ^ 3;
        Util.llIllIllI[54] = 0x3A ^ 0x7E ^ (0xD3 ^ 0xB8);
        Util.llIllIllI[55] = 0x4E ^ 0x7F;
        Util.llIllIllI[56] = 0x65 ^ 0x57;
        Util.llIllIllI[57] = 0xAB ^ 0x98;
        Util.llIllIllI[58] = 102 + 53 - 125 + 136 ^ 96 + 58 - 105 + 97;
        Util.llIllIllI[59] = 0x75 ^ 0x40;
        Util.llIllIllI[60] = 0x51 ^ 0x67;
        Util.llIllIllI[61] = 0x50 ^ 0x67;
        Util.llIllIllI[62] = 0x75 ^ 0x4D;
        Util.llIllIllI[63] = 0x14 ^ 0x2D;
        Util.llIllIllI[64] = 0x56 ^ 0x6D;
        Util.llIllIllI[65] = 0xD ^ 0x30;
        Util.llIllIllI[66] = 36 + 29 - -77 + 37 ^ 57 + 49 - 55 + 90;
        Util.llIllIllI[67] = 0x39 ^ 6;
        Util.llIllIllI[68] = 0xD0 ^ 0xB6 ^ (0x90 ^ 0xB6);
        Util.llIllIllI[69] = 134 + 0 - 82 + 182 ^ 3 + 89 - -51 + 28;
        Util.llIllIllI[70] = 20 + 95 - -66 + 26 ^ 82 + 41 - 98 + 116;
        Util.llIllIllI[71] = 5 ^ 0x46;
        Util.llIllIllI[72] = 0x37 ^ 0x73;
        Util.llIllIllI[73] = 0x7C ^ 0x39;
        Util.llIllIllI[74] = -(0x31 ^ 0x37) & (0xFFFFA7EF & 0x5BFD);
        Util.llIllIllI[75] = 0xFFFFF7C6 & 0xF4A79;
        Util.llIllIllI[76] = 0xC ^ 0x4A;
        Util.llIllIllI[77] = -(0xFFFFDB75 & 0x34FF) & (0xFFFFFA7C & 0x3B9ADFF7);
        Util.llIllIllI[78] = 0x42 ^ 5;
        Util.llIllIllI[79] = 0x20 ^ 0x68;
        Util.llIllIllI[80] = 0xC3 ^ 0x8A;
        Util.llIllIllI[81] = 0x2E ^ 0x44 ^ (0xA2 ^ 0x82);
        Util.llIllIllI[82] = 0x2D ^ 0x66;
        Util.llIllIllI[83] = 0x96 ^ 0x9B ^ (0x1A ^ 0x5B);
        Util.llIllIllI[84] = 0x24 ^ 6 ^ (0x51 ^ 0x3E);
        Util.llIllIllI[85] = 0x17 ^ 0x73 ^ (0x60 ^ 0x4A);
        Util.llIllIllI[86] = 0x10 ^ 0x35 ^ (0xDB ^ 0xB1);
        Util.llIllIllI[87] = 0x3A ^ 0x6A;
        Util.llIllIllI[88] = 13 + 57 - -29 + 130 ^ 100 + 115 - 207 + 172;
        Util.llIllIllI[89] = 0x59 ^ 0xB;
        Util.llIllIllI[90] = 0xDB ^ 0x95 ^ (0x59 ^ 0x44);
        Util.llIllIllI[91] = 132 + 9 - 76 + 127 ^ 139 + 57 - 107 + 59;
        Util.llIllIllI[92] = 0xCF ^ 0x9A;
        Util.llIllIllI[93] = 0x25 ^ 0x73;
        Util.llIllIllI[94] = 15 + 70 - 62 + 128 ^ 108 + 171 - 224 + 137;
        Util.llIllIllI[95] = 0x35 ^ 0x6D;
        Util.llIllIllI[96] = 0x2B ^ 0x73 ^ " ".length();
        Util.llIllIllI[97] = 0x9A ^ 0xC0;
        Util.llIllIllI[98] = 120 + 213 - 175 + 67 ^ 43 + 145 - 99 + 97;
        Util.llIllIllI[99] = 0xC3 ^ 0x9F;
        Util.llIllIllI[100] = 0x24 ^ 0x79;
    }

    public Location getLocationFormString(String string) {
        try {
            String[] stringArray = string.split(llIlIIlII[llIllIllI[15]]);
            return new Location(Bukkit.getWorld((String)stringArray[llIllIllI[0]]), Double.parseDouble(stringArray[llIllIllI[2]]), Double.parseDouble(stringArray[llIllIllI[3]]), Double.parseDouble(stringArray[llIllIllI[4]]), Float.parseFloat(stringArray[llIllIllI[6]]), Float.parseFloat(stringArray[llIllIllI[5]]));
        }
        catch (Exception exception) {
            return null;
        }
    }

    private static void lIlIIIIllll() {
        llIlIIlII = new String[llIllIllI[100]];
        Util.llIlIIlII[Util.llIllIllI[0]] = Util.lIIlllIIIlI("/hk+IeXh34M=", "HNPPw");
        Util.llIlIIlII[Util.llIllIllI[2]] = Util.lIIlllIIIlI("NNqva0ntecJiCcP0GeurZxrif/AfO0ry", "vzhAn");
        Util.llIlIIlII[Util.llIllIllI[3]] = Util.lIIlllIIlII("NxQOJzAqFgl9PSUFHww/KwMXMi0=", "DqzSY");
        Util.llIlIIlII[Util.llIllIllI[4]] = Util.lIIlllIIlII("JSEYJwM4Ix99Hj8pCQwQOSoJ", "VDlSj");
        Util.llIlIIlII[Util.llIllIllI[5]] = Util.lIIlllIIIlI("eo5rfOSHf29Q9AOfbiaVSzh+78KvORov", "MtPBQ");
        Util.llIlIIlII[Util.llIllIllI[6]] = Util.lIIlllIIlIl("pbFFXly+y5jAMqtFkTJNRNHNbFmgEKZc", "lEqwe");
        Util.llIlIIlII[Util.llIllIllI[7]] = Util.lIIlllIIlIl("sP/zaHLqKumj4KXBMGQk6vllpO3YdntM", "fXaky");
        Util.llIlIIlII[Util.llIllIllI[8]] = Util.lIIlllIIIlI("Xe86KTWhgEgsChMM0Q0W9ntL7ap5tU2l", "DoPYX");
        Util.llIlIIlII[Util.llIllIllI[9]] = Util.lIIlllIIIlI("jo5bnClQ5saRKRb+KgfY+ssr9K7YZ9AB", "nCnyQ");
        Util.llIlIIlII[Util.llIllIllI[10]] = Util.lIIlllIIlIl("AOPrIEV+p9c=", "qgUDA");
        Util.llIlIIlII[Util.llIllIllI[11]] = Util.lIIlllIIIlI("vrliOpUaKWo=", "xsRwI");
        Util.llIlIIlII[Util.llIllIllI[12]] = Util.lIIlllIIIlI("n9qmG+AwH+g=", "uHzJf");
        Util.llIlIIlII[Util.llIllIllI[13]] = Util.lIIlllIIlIl("8g3ePGHt30U=", "YfiNm");
        Util.llIlIIlII[Util.llIllIllI[14]] = Util.lIIlllIIlIl("mnz/gexBob4=", "toqqv");
        Util.llIlIIlII[Util.llIllIllI[15]] = Util.lIIlllIIlIl("NIwXcpeTGzk=", "CpbNU");
        Util.llIlIIlII[Util.llIllIllI[16]] = Util.lIIlllIIlII("cQ==", "JPypH");
        Util.llIlIIlII[Util.llIllIllI[21]] = Util.lIIlllIIlII("Rl5Y", "vnbQE");
        Util.llIlIIlII[Util.llIllIllI[23]] = Util.lIIlllIIIlI("gLEwmoFivP+80i492qJ3/xeveEChHk0S", "ShYTy");
        Util.llIlIIlII[Util.llIllIllI[24]] = Util.lIIlllIIIlI("H4JGvbH4PIh/HyHONdfTqVsoHii3jy6l", "bhQkM");
        Util.llIlIIlII[Util.llIllIllI[25]] = Util.lIIlllIIIlI("yegXC6LI7cnB1kfC4JHA3Z1bBNFAS0C4", "pZoze");
        Util.llIlIIlII[Util.llIllIllI[26]] = Util.lIIlllIIIlI("tgptF7RHBJjzTSApt2OVEf2QLrOeAd0+", "xPNow");
        Util.llIlIIlII[Util.llIllIllI[28]] = Util.lIIlllIIlIl("Ao8yyQN/gjk=", "ddJTs");
        Util.llIlIIlII[Util.llIllIllI[29]] = Util.lIIlllIIIlI("i+vmkSWzf/5VgQJh2kQ/XAYoORM0ZCLS", "QEuAN");
        Util.llIlIIlII[Util.llIllIllI[30]] = Util.lIIlllIIlII("LCA8LQ0+JiMlMyxnNSkr", "XIQHR");
        Util.llIlIIlII[Util.llIllIllI[31]] = Util.lIIlllIIlIl("xGyLG/3P8jE=", "dbyaQ");
        Util.llIlIIlII[Util.llIllIllI[32]] = Util.lIIlllIIlIl("cJU9ZmUxs6k=", "OKXrj");
        Util.llIlIIlII[Util.llIllIllI[33]] = Util.lIIlllIIlII("GTo/DDoLPCAEBBl9OgYQHyA=", "mSRie");
        Util.llIlIIlII[Util.llIllIllI[34]] = Util.lIIlllIIlII("Pic9EzUsISIbCz5gOBkfOA==", "JNPvj");
        Util.llIlIIlII[Util.llIllIllI[35]] = Util.lIIlllIIIlI("b++Q+2NX/64=", "ruCrf");
        Util.llIlIIlII[Util.llIllIllI[36]] = Util.lIIlllIIIlI("FicdQZJLXFM=", "zzGYs");
        Util.llIlIIlII[Util.llIllIllI[37]] = Util.lIIlllIIlIl("U4eoiJMludBc20PxbZqdyo5vTXCiElTo", "lVbMC");
        Util.llIlIIlII[Util.llIllIllI[38]] = Util.lIIlllIIlII("BjMUDjsUNQsGBQZ0FAIKBy4c", "rZykd");
        Util.llIlIIlII[Util.llIllIllI[39]] = Util.lIIlllIIlII("REw=", "hlVbu");
        Util.llIlIIlII[Util.llIllIllI[40]] = Util.lIIlllIIlIl("vnQQwxbQpto=", "nTqmi");
        Util.llIlIIlII[Util.llIllIllI[41]] = Util.lIIlllIIlII("Nh4rPCskGDQ0FTZZNTwXLRkiKg==", "BwFYt");
        Util.llIlIIlII[Util.llIllIllI[42]] = Util.lIIlllIIIlI("5xTQAo89bxat/z3MLMHupdtAJRH+zmVI", "Hiyvg");
        Util.llIlIIlII[Util.llIllIllI[43]] = Util.lIIlllIIIlI("KVDdHw+MNZc=", "ghDoD");
        Util.llIlIIlII[Util.llIllIllI[44]] = Util.lIIlllIIlIl("WSyn+ad8FNZoIpmH5K/NidLjiv46hAwb", "HEBie");
        Util.llIlIIlII[Util.llIllIllI[45]] = Util.lIIlllIIlII("IQs5ExMoCiFEFCYRPB4XZwBm", "IxRjd");
        Util.llIlIIlII[Util.llIllIllI[46]] = Util.lIIlllIIIlI("v9LdOXerfv2Vldw6T4n/ulTz8LLkhUyr", "EWUnY");
        Util.llIlIIlII[Util.llIllIllI[47]] = Util.lIIlllIIlII("DTgvDjMEOTdZNAoiKgM3SzN2", "eKDwD");
        Util.llIlIIlII[Util.llIllIllI[48]] = Util.lIIlllIIlII("IwoCEhEqCxpFAzMJDBkPLhcKAgNlAVw=", "Kyikf");
        Util.llIlIIlII[Util.llIllIllI[49]] = Util.lIIlllIIlII("JRA+PRksESZqCzUTMDYHKA02LQtjG2E=", "McUDn");
        Util.llIlIIlII[Util.llIllIllI[50]] = Util.lIIlllIIlII("BToNGzAMOxVMIhU5AxAuCCcFCyJDMVU=", "mIfbG");
        Util.llIlIIlII[Util.llIllIllI[51]] = Util.lIIlllIIIlI("Hmk3p0KS04Bh+wxa28zGukbwX/VDbnzk", "SxKJg");
        Util.llIlIIlII[Util.llIllIllI[52]] = Util.lIIlllIIIlI("5l7joVFEQ4g=", "PGkYM");
        Util.llIlIIlII[Util.llIllIllI[53]] = Util.lIIlllIIIlI("lcsgSscmQTzIoL+7G38qsMKe1aHe3QaW9b15A03tX9M=", "rLboF");
        Util.llIlIIlII[Util.llIllIllI[54]] = Util.lIIlllIIlII("XhMUJjEQBhU6aA==", "bcfIV");
        Util.llIlIIlII[Util.llIllIllI[19]] = Util.lIIlllIIIlI("0yoO+RSreg2I12A4yembnqyG0M9Beq7k253FalLmTIs=", "zFQsB");
        Util.llIlIIlII[Util.llIllIllI[55]] = Util.lIIlllIIIlI("bubiIpjzu/7BeV/irwrU3pIZiwL6tDqcWRE8mrXzpgg=", "YZFPh");
        Util.llIlIIlII[Util.llIllIllI[56]] = Util.lIIlllIIIlI("q7bsnxAnBP2QLhyAHgf0a4C8n5P/kE6po3FFAAcKeTk=", "qdpaQ");
        Util.llIlIIlII[Util.llIllIllI[57]] = Util.lIIlllIIIlI("NeXG9kKehc/JJyehrSQ8SdmSuzQqrWBQuwhiZT5V9I2IWA/qCo29Nw==", "rhreb");
        Util.llIlIIlII[Util.llIllIllI[58]] = Util.lIIlllIIlII("Oy0nBCYxLSdZNyQnMwUiJTsLFSYkZjgSISIXNxgrOTo=", "VHTwG");
        Util.llIlIIlII[Util.llIllIllI[59]] = Util.lIIlllIIlII("HCY+FjEWJj5LIAMsKhc1AjASBzEDbSsMPhgwJQ==", "qCMeP");
        Util.llIlIIlII[Util.llIllIllI[60]] = Util.lIIlllIIIlI("EnlSGi6328sQPxKSLZGXrg==", "QaGnC");
        Util.llIlIIlII[Util.llIllIllI[61]] = Util.lIIlllIIlII("Aw==", "kESWD");
        Util.llIlIIlII[Util.llIllIllI[62]] = Util.lIIlllIIlIl("tV3iWdQw9Zo=", "yiTTK");
        Util.llIlIIlII[Util.llIllIllI[63]] = Util.lIIlllIIIlI("zQI+jH2ZUss=", "LYBlg");
        Util.llIlIIlII[Util.llIllIllI[20]] = Util.lIIlllIIIlI("p7/NYcNZSxwWu45txVSPaqJxCbSwQ5N4NLmDV7gkzbsh/gb3JNoZQjweqM3xPo+hHJATenVXCia4VDPutmBxjQ==", "PLbvm");
        Util.llIlIIlII[Util.llIllIllI[64]] = Util.lIIlllIIIlI("v9oLTBNcKffi1VyB48WKDA==", "hxyJu");
        Util.llIlIIlII[Util.llIllIllI[18]] = Util.lIIlllIIIlI("+GnKQAKY4iAveGvlxEyJPaUG6LEJYn9K", "jQeOw");
        Util.llIlIIlII[Util.llIllIllI[65]] = Util.lIIlllIIlIl("b2Wk46dj9JU=", "gacqd");
        Util.llIlIIlII[Util.llIllIllI[66]] = Util.lIIlllIIlIl("Mf3uin9egrc=", "bdzAe");
        Util.llIlIIlII[Util.llIllIllI[67]] = Util.lIIlllIIIlI("H/gjKaF2gx4=", "iruIZ");
        Util.llIlIIlII[Util.llIllIllI[68]] = Util.lIIlllIIlII("PDg2CiUyPjYBazwfGDsffTcmAD19bnYBczoxLg==", "GLSrQ");
        Util.llIlIIlII[Util.llIllIllI[69]] = Util.lIIlllIIlII("OB0QBzQ+HRs=", "LxhsA");
        Util.llIlIIlII[Util.llIllIllI[70]] = Util.lIIlllIIlII("Lgc0Bg0oBz8=", "ZbLrx");
        Util.llIlIIlII[Util.llIllIllI[71]] = Util.lIIlllIIlII("Jjg8Pjw6Lw==", "VJSXU");
        Util.llIlIIlII[Util.llIllIllI[72]] = Util.lIIlllIIIlI("Kxk0QlrRCjuosq8tc6ub1A==", "YaTqv");
        Util.llIlIIlII[Util.llIllIllI[73]] = Util.lIIlllIIIlI("vPDcb/nEZ0A=", "kVKdO");
        Util.llIlIIlII[Util.llIllIllI[76]] = Util.lIIlllIIIlI("Qfmjc+58s4Q=", "WXDAV");
        Util.llIlIIlII[Util.llIllIllI[78]] = Util.lIIlllIIlII("AA==", "mDCHg");
        Util.llIlIIlII[Util.llIllIllI[79]] = Util.lIIlllIIlII("Dw==", "myDNW");
        Util.llIlIIlII[Util.llIllIllI[80]] = Util.lIIlllIIlII("DyA7Lw==", "Nqnnv");
        Util.llIlIIlII[Util.llIllIllI[81]] = Util.lIIlllIIIlI("BMzb0sBAVUw=", "sveHd");
        Util.llIlIIlII[Util.llIllIllI[82]] = Util.lIIlllIIlIl("tW5UpC9gsnM=", "UXjvl");
        Util.llIlIIlII[Util.llIllIllI[83]] = Util.lIIlllIIlIl("5IXcJ+xe0FA=", "oqPES");
        Util.llIlIIlII[Util.llIllIllI[84]] = Util.lIIlllIIIlI("1Cisszq7pz0=", "JEbsq");
        Util.llIlIIlII[Util.llIllIllI[85]] = Util.lIIlllIIIlI("KXB+AHkABxo=", "deMVx");
        Util.llIlIIlII[Util.llIllIllI[86]] = Util.lIIlllIIlII("FS0dKQ==", "YdPla");
        Util.llIlIIlII[Util.llIllIllI[87]] = Util.lIIlllIIlII("OgMmGD45", "wBtWq");
        Util.llIlIIlII[Util.llIllIllI[88]] = Util.lIIlllIIIlI("DmKHn7H8C+U=", "sMClF");
        Util.llIlIIlII[Util.llIllIllI[89]] = Util.lIIlllIIlIl("n9991iuhj28=", "XnlMY");
        Util.llIlIIlII[Util.llIllIllI[90]] = Util.lIIlllIIIlI("bWqMIqbEgUQ=", "yFGSX");
        Util.llIlIIlII[Util.llIllIllI[91]] = Util.lIIlllIIlII("GA86Oi0N", "HZhja");
        Util.llIlIIlII[Util.llIllIllI[92]] = Util.lIIlllIIIlI("s47mWleOL/4=", "ArjQa");
        Util.llIlIIlII[Util.llIllIllI[93]] = Util.lIIlllIIlII("NA8+ICA1", "gFrve");
        Util.llIlIIlII[Util.llIllIllI[94]] = Util.lIIlllIIlIl("Ndwd2SHbpF8=", "tdonn");
        Util.llIlIIlII[Util.llIllIllI[95]] = Util.lIIlllIIlIl("SNTopfD+LIc=", "jCCox");
        Util.llIlIIlII[Util.llIllIllI[96]] = Util.lIIlllIIlII("AwA6FSwN", "ZEvYc");
        Util.llIlIIlII[Util.llIllIllI[97]] = Util.lIIlllIIlII("ACQMPDINLxIOIAY/FTg9BDhP", "cKaQS");
        Util.llIlIIlII[Util.llIllIllI[98]] = Util.lIIlllIIlIl("DNo+oOUhMHeplWQL/G0MpaAVIJtC0bJg", "FHPgW");
        Util.llIlIIlII[Util.llIllIllI[99]] = Util.lIIlllIIlII("cTwtDA9z", "MRLaj");
    }

    public List<Block> getNearbyBlocks(Location location, int n) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        int n2 = location.getBlockX() - n;
        while (Util.lIlIIllIIIl(n2, location.getBlockX() + n)) {
            int n3 = location.getBlockY() - n;
            while (Util.lIlIIllIIIl(n3, location.getBlockY() + n)) {
                int n4 = location.getBlockZ() - n;
                while (Util.lIlIIllIIIl(n4, location.getBlockZ() + n)) {
                    arrayList.add(location.getWorld().getBlockAt(n2, n3, n4));
                    "".length();
                    ++n4;
                    "".length();
                    if (" ".length() > -" ".length()) continue;
                    return null;
                }
                ++n3;
                "".length();
                if (-(171 + 117 - 244 + 154 ^ 119 + 72 - 64 + 68) < 0) continue;
                return null;
            }
            ++n2;
            "".length();
            if ((0x83 ^ 0x87) >= " ".length()) continue;
            return null;
        }
        return arrayList;
    }

    private static boolean lIlIIllIIlI(int n, int n2) {
        return n >= n2;
    }

    public String getFormatSeconds(int n) {
        int n2 = n / llIllIllI[17];
        int n3 = n / llIllIllI[18];
        String string = null;
        if (Util.lIlIIllIIlI(n, llIllIllI[17])) {
            string = String.valueOf(new StringBuilder().append(n2).append(llIlIIlII[llIllIllI[61]]));
        }
        if (Util.lIlIIlIIllI(n, llIllIllI[17]) && Util.lIlIIllIIlI(n, llIllIllI[18])) {
            string = String.valueOf(new StringBuilder().append(++n3).append(llIlIIlII[llIllIllI[62]]));
        }
        if (Util.lIlIIlIIllI(n, llIllIllI[18])) {
            string = String.valueOf(new StringBuilder().append(n).append(llIlIIlII[llIllIllI[63]]));
        }
        return string;
    }

    public String randomString(int n) {
        String string = llIlIIlII[llIllIllI[20]];
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder stringBuilder = new StringBuilder(n);
        int n2 = llIllIllI[0];
        while (Util.lIlIIlIIllI(n2, n)) {
            stringBuilder.append(string.charAt(secureRandom.nextInt(string.length())));
            "".length();
            ++n2;
            "".length();
            if ("  ".length() != (0x7F ^ 0x7B)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public int getInventorySize(int n) {
        if (Util.lIlIIlIllIl(n, llIllIllI[52])) {
            return llIllIllI[60];
        }
        if (Util.lIlIIlIllIl(n, llIllIllI[43])) {
            return llIllIllI[52];
        }
        if (Util.lIlIIlIllIl(n, llIllIllI[34])) {
            return llIllIllI[43];
        }
        if (Util.lIlIIlIllIl(n, llIllIllI[24])) {
            return llIllIllI[34];
        }
        if (Util.lIlIIlIllIl(n, llIllIllI[10])) {
            return llIllIllI[24];
        }
        return llIllIllI[10];
    }

    private static boolean lIlIIlIlIll(int n) {
        return n > 0;
    }

    public String getProgressBar(String string, double d, double d2, boolean bl, int n) {
        int n2;
        if (Util.lIlIIlIIlII(bl ? 1 : 0)) {
            return this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[53]]).replaceAll(llIlIIlII[llIllIllI[54]], this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[19]]));
        }
        float f = (float)(d / d2);
        if (Util.lIlIIlIlIll(Util.lIlIIlIllll(d, d2))) {
            n2 = n;
            "".length();
            if ("  ".length() == ((0x3F ^ 0x26) & ~(0xE ^ 0x17))) {
                return null;
            }
        } else {
            n2 = (int)((float)n * f);
        }
        int n3 = n - n2;
        StringBuilder stringBuilder = new StringBuilder();
        StringBuilder stringBuilder2 = new StringBuilder();
        StringBuilder stringBuilder3 = new StringBuilder();
        int n4 = llIllIllI[0];
        while (Util.lIlIIlIIllI(n4, n2)) {
            stringBuilder2.append(this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[55]]));
            "".length();
            ++n4;
            "".length();
            if ("  ".length() >= 0) continue;
            return null;
        }
        n4 = llIllIllI[0];
        while (Util.lIlIIlIIllI(n4, n3)) {
            stringBuilder3.append(this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[56]]));
            "".length();
            ++n4;
            "".length();
            if (null == null) continue;
            return null;
        }
        stringBuilder.append(this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[57]]));
        "".length();
        stringBuilder.append(String.valueOf(stringBuilder2));
        "".length();
        stringBuilder.append(this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[58]]));
        "".length();
        stringBuilder.append(String.valueOf(stringBuilder3));
        "".length();
        return this.plugin.getMessages(string).getString(llIlIIlII[llIllIllI[59]]).replace(llIlIIlII[llIllIllI[60]], String.valueOf(stringBuilder));
    }

    public DecimalFormat getDecimalFormat() {
        return this.decimalFormat;
    }

    public boolean isNumeric(String string) {
        try {
            Integer.parseInt(string);
            "".length();
            return llIllIllI[2];
        }
        catch (Exception exception) {
            return llIllIllI[0];
        }
    }

    private static boolean lIlIIlIIllI(int n, int n2) {
        return n < n2;
    }

    public ItemStack getCustomHead(String string, String string2, int n, OfflinePlayer offlinePlayer) {
        ItemStack itemStack = new ItemStack(XMaterial.PLAYER_HEAD.parseMaterial(), n, (short)XMaterial.PLAYER_HEAD.getData());
        String string3 = string.toUpperCase();
        int n2 = llIllIllI[22];
        switch (string3.hashCode()) {
            case 84303: {
                if (!Util.lIlIIlIIlII(string3.equals(llIlIIlII[llIllIllI[65]]) ? 1 : 0)) break;
                n2 = llIllIllI[0];
                "".length();
                if ("  ".length() > 0) break;
                return null;
            }
            case 2388619: {
                if (!Util.lIlIIlIIlII(string3.equals(llIlIIlII[llIllIllI[66]]) ? 1 : 0)) break;
                n2 = llIllIllI[2];
                "".length();
                if (((0x27 ^ 0x16) & ~(4 ^ 0x35)) >= 0) break;
                return null;
            }
            case 2331: {
                if (!Util.lIlIIlIIlII(string3.equals(llIlIIlII[llIllIllI[67]]) ? 1 : 0)) break;
                n2 = llIllIllI[3];
            }
        }
        switch (n2) {
            case 0: {
                itemStack = new ItemStack(XMaterial.PLAYER_HEAD.parseMaterial(), n, llIllIllI[4]);
                SkullMeta skullMeta = (SkullMeta)itemStack.getItemMeta();
                GameProfile gameProfile = new GameProfile(UUID.randomUUID(), null);
                Object[] objectArray = new Object[llIllIllI[2]];
                objectArray[Util.llIllIllI[0]] = string2;
                byte[] byArray = Base64.getEncoder().encode(String.format(llIlIIlII[llIllIllI[68]], objectArray).getBytes());
                gameProfile.getProperties().put((Object)llIlIIlII[llIllIllI[69]], (Object)new Property(llIlIIlII[llIllIllI[70]], new String(byArray)));
                "".length();
                try {
                    Field field = skullMeta.getClass().getDeclaredField(llIlIIlII[llIllIllI[71]]);
                    field.setAccessible(llIllIllI[2]);
                    field.set(skullMeta, gameProfile);
                }
                catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException exception) {
                    exception.printStackTrace();
                }
                "".length();
                if ((0xBB ^ 0xBF) < 0) {
                    return null;
                }
                itemStack.setItemMeta((ItemMeta)skullMeta);
                "".length();
                "".length();
                if (-" ".length() <= 0) break;
                return null;
            }
            case 1: {
                String string4;
                itemStack = new ItemStack(XMaterial.PLAYER_HEAD.parseMaterial(), n, llIllIllI[4]);
                SkullMeta skullMeta = (SkullMeta)itemStack.getItemMeta();
                String string5 = llIlIIlII[llIllIllI[72]];
                if (Util.lIlIIllIlIl(offlinePlayer)) {
                    string4 = llIlIIlII[llIllIllI[73]];
                    "".length();
                    if (((0xC ^ 0x43) & ~(0xDB ^ 0x94)) < -" ".length()) {
                        return null;
                    }
                } else {
                    string4 = offlinePlayer.getName();
                }
                skullMeta.setOwner(string2.replace(string5, string4));
                "".length();
                itemStack.setItemMeta((ItemMeta)skullMeta);
                "".length();
                "".length();
                if (((45 + 109 - -91 + 3 ^ 57 + 150 - 131 + 102) & (0xB4 ^ 0xA9 ^ (0x60 ^ 0x37) ^ -" ".length())) < "   ".length()) break;
                return null;
            }
            case 2: {
                itemStack = new ItemStack(XMaterial.PLAYER_HEAD.parseMaterial(), n, Short.parseShort(string2));
                "".length();
                if (-(0xD7 ^ 0x8F ^ (0x5C ^ 0)) < 0) break;
                return null;
            }
        }
        return itemStack;
    }

    private static boolean lIlIIlIllIl(int n, int n2) {
        return n > n2;
    }

    public String getDate() {
        return this.simpleDateFormat.format(Calendar.getInstance().getTime());
    }

    public BlockFace getCardinalDirection(Location location) {
        double d = location.getYaw() - 180.0f;
        if (Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 0.0))) {
            d += 360.0;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(0.0, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 22.5))) {
            return BlockFace.NORTH;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(22.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 67.5))) {
            return BlockFace.NORTH_EAST;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(67.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 112.5))) {
            return BlockFace.EAST;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(112.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 157.5))) {
            return BlockFace.SOUTH_EAST;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(157.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 202.5))) {
            return BlockFace.SOUTH;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(202.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 247.5))) {
            return BlockFace.SOUTH_WEST;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(247.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 292.5))) {
            return BlockFace.WEST;
        }
        if (Util.lIlIIlllIll(Util.lIlIIlllIIl(292.5, d)) && Util.lIlIIlllIlI(Util.lIlIIlllIIl(d, 337.5))) {
            return BlockFace.NORTH_WEST;
        }
        return BlockFace.NORTH;
    }

    private static boolean lIlIIlIIlII(int n) {
        return n != 0;
    }
}

