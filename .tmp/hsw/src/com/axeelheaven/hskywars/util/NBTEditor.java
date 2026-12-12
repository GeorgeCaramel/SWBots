/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.properties.Property
 *  javax.annotation.Nonnull
 *  org.apache.commons.codec.binary.Base64
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.axeelheaven.hskywars.util;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public final class NBTEditor {
    private static /* synthetic */ Field NBTCompoundMap;
    private static /* synthetic */ Field NBTListData;
    private static final /* synthetic */ String[] lIlllIlll;
    private static final /* synthetic */ Map<Class<?>, Field> NBTTagFieldCache;
    private static final /* synthetic */ int[] lIIIIllIII;
    private static final /* synthetic */ Map<Class<?>, Constructor<?>> constructorCache;
    private static final /* synthetic */ Map<String, Class<?>> classCache;
    private static final /* synthetic */ String VERSION;
    private static final /* synthetic */ Map<Class<?>, Class<?>> NBTClasses;
    private static final /* synthetic */ Map<String, Method> methodCache;

    private static String lIIIllIllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIllIII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIllIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final void setEntityTag(Entity entity, Object object, Object ... objectArray) {
        if (NBTEditor.llIlIIlIllI(entity)) {
            return;
        }
        try {
            Object object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[39]]).invoke(entity, new Object[lIIIIllIII[0]]);
            Object obj = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[40]]).newInstance();
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = obj;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[41]]).invoke(object2, objectArray2);
            "".length();
            NBTEditor.setTag(obj, object, objectArray);
            Object[] objectArray3 = new Object[lIIIIllIII[1]];
            objectArray3[NBTEditor.lIIIIllIII[0]] = obj;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[42]]).invoke(object2, objectArray3);
            "".length();
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (null != null) {
            return;
        }
    }

    public static final ItemStack setItemTag(ItemStack itemStack, Object object, Object ... objectArray) {
        if (NBTEditor.llIlIIlIllI(itemStack)) {
            return null;
        }
        try {
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = itemStack;
            Object object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[24]]).invoke(null, objectArray2);
            Object object3 = null;
            if (NBTEditor.llIlIIlIlIl(NBTEditor.getMethod(lIlllIlll[lIIIIllIII[25]]).invoke(object2, new Object[lIIIIllIII[0]]).equals(lIIIIllIII[1]) ? 1 : 0)) {
                object3 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[26]]).invoke(object2, new Object[lIIIIllIII[0]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                object3 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[27]]).newInstance();
            }
            NBTEditor.setTag(object3, object, objectArray);
            Object[] objectArray3 = new Object[lIIIIllIII[1]];
            objectArray3[NBTEditor.lIIIIllIII[0]] = object3;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[28]]).invoke(object2, objectArray3);
            "".length();
            Object[] objectArray4 = new Object[lIIIIllIII[1]];
            objectArray4[NBTEditor.lIIIIllIII[0]] = object2;
            return (ItemStack)NBTEditor.getMethod(lIlllIlll[lIIIIllIII[29]]).invoke(null, objectArray4);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String getMatch(String string, String string2) {
        Pattern pattern = Pattern.compile(string2);
        Matcher matcher = pattern.matcher(string);
        if (NBTEditor.llIlIIlIlIl(matcher.find() ? 1 : 0)) {
            return matcher.group(lIIIIllIII[1]);
        }
        return null;
    }

    public static final Object getBlockTag(Block block, Object ... objectArray) {
        try {
            if (!NBTEditor.llIlIIlIlll(block) || NBTEditor.llIlIIlllII(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[43]]).isInstance(block.getState()) ? 1 : 0)) {
                return null;
            }
            Location location = block.getLocation();
            Object[] objectArray2 = new Object[lIIIIllIII[3]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = location.getBlockX();
            objectArray2[NBTEditor.lIIIIllIII[1]] = location.getBlockY();
            objectArray2[NBTEditor.lIIIIllIII[2]] = location.getBlockZ();
            Object obj = NBTEditor.getConstructor(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[44]])).newInstance(objectArray2);
            Object object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[45]]).invoke(location.getWorld(), new Object[lIIIIllIII[0]]);
            Object[] objectArray3 = new Object[lIIIIllIII[1]];
            objectArray3[NBTEditor.lIIIIllIII[0]] = obj;
            Object object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[46]]).invoke(object, objectArray3);
            Object obj2 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[47]]).newInstance();
            Object[] objectArray4 = new Object[lIIIIllIII[1]];
            objectArray4[NBTEditor.lIIIIllIII[0]] = obj2;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[48]]).invoke(object2, objectArray4);
            "".length();
            return NBTEditor.getTag(obj2, objectArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final String getTexture(ItemStack itemStack) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        Field field = null;
        try {
            field = itemMeta.getClass().getDeclaredField(lIlllIlll[lIIIIllIII[8]]);
        }
        catch (NoSuchFieldException | SecurityException exception) {
            exception.printStackTrace();
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[9]]);
        }
        "".length();
        if (-" ".length() >= 0) {
            return null;
        }
        field.setAccessible(lIIIIllIII[1]);
        try {
            GameProfile gameProfile = (GameProfile)field.get(itemMeta);
            if (NBTEditor.llIlIIlIllI(gameProfile)) {
                return null;
            }
            Iterator iterator = gameProfile.getProperties().values().iterator();
            while (NBTEditor.llIlIIlIlIl(iterator.hasNext() ? 1 : 0)) {
                Property property = (Property)iterator.next();
                if (NBTEditor.llIlIIlIlIl(property.getName().equals(lIlllIlll[lIIIIllIII[10]]) ? 1 : 0)) {
                    String string = new String(org.apache.commons.codec.binary.Base64.decodeBase64((String)property.getValue()));
                    return NBTEditor.getMatch(string, lIlllIlll[lIIIIllIII[11]]);
                }
                "".length();
                if ("   ".length() > -" ".length()) continue;
                return null;
            }
            return null;
        }
        catch (IllegalAccessException | IllegalArgumentException | SecurityException exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static Class<?> getNMSClass(String string) {
        if (NBTEditor.llIlIIlIlIl(classCache.containsKey(string) ? 1 : 0)) {
            return classCache.get(string);
        }
        try {
            return Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[0]]).append(VERSION).append(lIlllIlll[lIIIIllIII[1]]).append(string)));
        }
        catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
            return null;
        }
    }

    private static NBTCompound getNBTTag(Object object, Object ... objectArray) {
        Object object2 = object;
        Object[] objectArray2 = objectArray;
        int n = objectArray2.length;
        int n2 = lIIIIllIII[0];
        while (NBTEditor.llIlIlIIIll(n2, n)) {
            Object object3 = objectArray2[n2];
            if (NBTEditor.llIlIIlIllI(object2)) {
                return null;
            }
            if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[96]]).isInstance(object2) ? 1 : 0)) {
                Object[] objectArray3 = new Object[lIIIIllIII[1]];
                objectArray3[NBTEditor.lIIIIllIII[0]] = (String)object3;
                object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[97]]).invoke(object2, objectArray3);
                "".length();
                if (((0x3B ^ 0x1C) & ~(0x80 ^ 0xA7)) != 0) {
                    return null;
                }
            } else if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[98]]).isInstance(object2) ? 1 : 0)) {
                object2 = ((List)NBTListData.get(object2)).get((Integer)object3);
            }
            ++n2;
            "".length();
            if ((0x90 ^ 0x94) == (0xB9 ^ 0xBD)) continue;
            return null;
        }
        return new NBTCompound(object2);
    }

    public static final Object getBlockNBTTag(Block block, Object ... objectArray) {
        try {
            if (!NBTEditor.llIlIIlIlll(block) || NBTEditor.llIlIIlllII(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[49]]).isInstance(block.getState()) ? 1 : 0)) {
                return null;
            }
            Location location = block.getLocation();
            Object[] objectArray2 = new Object[lIIIIllIII[3]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = location.getBlockX();
            objectArray2[NBTEditor.lIIIIllIII[1]] = location.getBlockY();
            objectArray2[NBTEditor.lIIIIllIII[2]] = location.getBlockZ();
            Object obj = NBTEditor.getConstructor(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[50]])).newInstance(objectArray2);
            Object object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[51]]).invoke(location.getWorld(), new Object[lIIIIllIII[0]]);
            Object[] objectArray3 = new Object[lIIIIllIII[1]];
            objectArray3[NBTEditor.lIIIIllIII[0]] = obj;
            Object object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[52]]).invoke(object, objectArray3);
            Object obj2 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[53]]).newInstance();
            Object[] objectArray4 = new Object[lIIIIllIII[1]];
            objectArray4[NBTEditor.lIIIIllIII[0]] = obj2;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[54]]).invoke(object2, objectArray4);
            "".length();
            return NBTEditor.getNBTTag(obj2, objectArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final int getInt(Object object, Object ... objectArray) {
        int n;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if (((0x77 ^ 0x69) & ~(0x6C ^ 0x72)) <= -" ".length()) {
                return (0x58 ^ 0x11) & ~(0xC3 ^ 0x8A);
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if ("  ".length() > "   ".length()) {
                return (63 + 122 - 95 + 71 ^ 84 + 63 - 141 + 186) & (211 + 172 - 299 + 156 ^ 16 + 21 - -45 + 63 ^ -" ".length());
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if (((0x5F ^ 0x7B ^ (0x43 ^ 0x27)) & (187 + 193 - 239 + 77 ^ 59 + 95 - 81 + 81 ^ -" ".length())) >= "  ".length()) {
                return (0xA1 ^ 0x8A ^ (0x44 ^ 0x2E)) & (0xC7 ^ 0xBD ^ (1 ^ 0x3A) ^ -" ".length());
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[70]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof Integer)) {
            n = (Integer)object2;
            "".length();
            if (-" ".length() > ((0x5A ^ 0xB ^ (0x1D ^ 0x44)) & (162 + 161 - 212 + 54 ^ 74 + 72 - -27 + 0 ^ -" ".length()))) {
                return (16 + 98 - 13 + 35 ^ 60 + 20 - -85 + 1) & (0x1D ^ 0x4B ^ (0xC8 ^ 0xB0) ^ -" ".length());
            }
        } else {
            n = lIIIIllIII[0];
        }
        return n;
    }

    private static void setTag(Object object, Object object2, Object ... objectArray) {
        Object object3;
        if (NBTEditor.llIlIIlIlll(object2)) {
            if (!NBTEditor.llIlIIlllII(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[79]]).isInstance(object2) ? 1 : 0) || NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[80]]).isInstance(object2) ? 1 : 0)) {
                object3 = object2;
                "".length();
                if (-" ".length() > 0) {
                    return;
                }
            } else {
                Object[] objectArray2 = new Object[lIIIIllIII[1]];
                objectArray2[NBTEditor.lIIIIllIII[0]] = object2;
                object3 = NBTEditor.getConstructor(NBTEditor.getNBTTag(object2.getClass())).newInstance(objectArray2);
                "".length();
                if (" ".length() != " ".length()) {
                    return;
                }
            }
        } else {
            object3 = null;
        }
        Object object4 = object;
        int n = lIIIIllIII[0];
        while (NBTEditor.llIlIlIIIll(n, objectArray.length)) {
            Object object5 = objectArray[n];
            if (NBTEditor.llIlIlIIlII(n + lIIIIllIII[1], objectArray.length)) {
                if (NBTEditor.llIlIIlIllI(object5)) {
                    if (NBTEditor.llIlIIlIlIl(VERSION.contains(lIlllIlll[lIIIIllIII[81]]) ? 1 : 0)) {
                        int n2 = (Integer)NBTEditor.getMethod(lIlllIlll[lIIIIllIII[82]]).invoke(object3, new Object[lIIIIllIII[0]]);
                        Object[] objectArray3 = new Object[lIIIIllIII[2]];
                        objectArray3[NBTEditor.lIIIIllIII[0]] = n2;
                        objectArray3[NBTEditor.lIIIIllIII[1]] = object3;
                        NBTEditor.getMethod(lIlllIlll[lIIIIllIII[83]]).invoke(object4, objectArray3);
                        "".length();
                        "".length();
                        if (-(0xBF ^ 0xBA) < 0) break;
                        return;
                    }
                    Object[] objectArray4 = new Object[lIIIIllIII[1]];
                    objectArray4[NBTEditor.lIIIIllIII[0]] = object3;
                    NBTEditor.getMethod(lIlllIlll[lIIIIllIII[84]]).invoke(object4, objectArray4);
                    "".length();
                    "".length();
                    if (((0xB1 ^ 0x80 ^ (0x76 ^ 0xC)) & (0x71 ^ 0x1F ^ (0xE2 ^ 0xC7) ^ -" ".length())) <= " ".length()) break;
                    return;
                }
                if (NBTEditor.llIlIIlIlIl(object5 instanceof Integer)) {
                    if (NBTEditor.llIlIIlIllI(object3)) {
                        Object[] objectArray5 = new Object[lIIIIllIII[1]];
                        objectArray5[NBTEditor.lIIIIllIII[0]] = (int)((Integer)object5);
                        NBTEditor.getMethod(lIlllIlll[lIIIIllIII[85]]).invoke(object4, objectArray5);
                        "".length();
                        "".length();
                        if (null == null) break;
                        return;
                    }
                    Object[] objectArray6 = new Object[lIIIIllIII[2]];
                    objectArray6[NBTEditor.lIIIIllIII[0]] = (int)((Integer)object5);
                    objectArray6[NBTEditor.lIIIIllIII[1]] = object3;
                    NBTEditor.getMethod(lIlllIlll[lIIIIllIII[86]]).invoke(object4, objectArray6);
                    "".length();
                    "".length();
                    if ((0x67 ^ 0x63) >= "   ".length()) break;
                    return;
                }
                if (NBTEditor.llIlIIlIllI(object3)) {
                    Object[] objectArray7 = new Object[lIIIIllIII[1]];
                    objectArray7[NBTEditor.lIIIIllIII[0]] = (String)object5;
                    NBTEditor.getMethod(lIlllIlll[lIIIIllIII[87]]).invoke(object4, objectArray7);
                    "".length();
                    "".length();
                    if (((68 + 136 - 41 + 22 ^ 67 + 115 - 131 + 130) & (3 ^ 0x59 ^ (0xFA ^ 0xAC) ^ -" ".length())) >= 0) break;
                    return;
                }
                Object[] objectArray8 = new Object[lIIIIllIII[2]];
                objectArray8[NBTEditor.lIIIIllIII[0]] = (String)object5;
                objectArray8[NBTEditor.lIIIIllIII[1]] = object3;
                NBTEditor.getMethod(lIlllIlll[lIIIIllIII[88]]).invoke(object4, objectArray8);
                "".length();
                "".length();
                if (((0x5B ^ 0xD) & ~(0x6C ^ 0x3A)) <= (0x84 ^ 0x80)) break;
                return;
            }
            Object object6 = object4;
            if (NBTEditor.llIlIIlIlIl(object5 instanceof Integer)) {
                object4 = ((List)NBTListData.get(object4)).get((Integer)object5);
                "".length();
                if (-" ".length() >= "   ".length()) {
                    return;
                }
            } else if (NBTEditor.llIlIIlIlll(object5)) {
                Object[] objectArray9 = new Object[lIIIIllIII[1]];
                objectArray9[NBTEditor.lIIIIllIII[0]] = (String)object5;
                object4 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[89]]).invoke(object4, objectArray9);
            }
            if (!NBTEditor.llIlIIlIlll(object4) || NBTEditor.llIlIIlIllI(object5)) {
                if (!NBTEditor.llIlIIlIlll(objectArray[n + lIIIIllIII[1]]) || NBTEditor.llIlIIlIlIl(objectArray[n + lIIIIllIII[1]] instanceof Integer)) {
                    object4 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[90]]).newInstance();
                    "".length();
                    if ("   ".length() <= 0) {
                        return;
                    }
                } else {
                    object4 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[91]]).newInstance();
                }
                if (NBTEditor.llIlIIlIlIl(object6.getClass().getSimpleName().equals(lIlllIlll[lIIIIllIII[92]]) ? 1 : 0)) {
                    Object[] objectArray10 = new Object[lIIIIllIII[1]];
                    objectArray10[NBTEditor.lIIIIllIII[0]] = object4;
                    NBTEditor.getMethod(lIlllIlll[lIIIIllIII[93]]).invoke(object6, objectArray10);
                    "".length();
                    "".length();
                    if ("  ".length() < 0) {
                        return;
                    }
                } else if (NBTEditor.llIlIIlIllI(object3)) {
                    Object[] objectArray11 = new Object[lIIIIllIII[1]];
                    objectArray11[NBTEditor.lIIIIllIII[0]] = (String)object5;
                    NBTEditor.getMethod(lIlllIlll[lIIIIllIII[94]]).invoke(object6, objectArray11);
                    "".length();
                    "".length();
                    if ((86 + 146 - 86 + 13 ^ 15 + 4 - 0 + 136) != (0x2E ^ 0x23 ^ (0x13 ^ 0x1A))) {
                        return;
                    }
                } else {
                    Object[] objectArray12 = new Object[lIIIIllIII[2]];
                    objectArray12[NBTEditor.lIIIIllIII[0]] = (String)object5;
                    objectArray12[NBTEditor.lIIIIllIII[1]] = object4;
                    NBTEditor.getMethod(lIlllIlll[lIIIIllIII[95]]).invoke(object6, objectArray12);
                    "".length();
                }
            }
            ++n;
            "".length();
            if (-" ".length() == -" ".length()) continue;
            return;
        }
    }

    private static Object getTag(Object object, Object ... objectArray) {
        if (NBTEditor.llIlIIlllII(objectArray.length)) {
            return NBTEditor.getTags(object);
        }
        Object object2 = object;
        Object[] objectArray2 = objectArray;
        int n = objectArray2.length;
        int n2 = lIIIIllIII[0];
        while (NBTEditor.llIlIlIIIll(n2, n)) {
            Object object3 = objectArray2[n2];
            if (NBTEditor.llIlIIlIllI(object2)) {
                return null;
            }
            if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[99]]).isInstance(object2) ? 1 : 0)) {
                Object[] objectArray3 = new Object[lIIIIllIII[1]];
                objectArray3[NBTEditor.lIIIIllIII[0]] = (String)object3;
                object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[100]]).invoke(object2, objectArray3);
                "".length();
                if (" ".length() > "   ".length()) {
                    return null;
                }
            } else if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[101]]).isInstance(object2) ? 1 : 0)) {
                object2 = ((List)NBTListData.get(object2)).get((Integer)object3);
                "".length();
                if (-" ".length() == "  ".length()) {
                    return null;
                }
            } else {
                return NBTEditor.getNBTVar(object2);
            }
            ++n2;
            "".length();
            if (null == null) continue;
            return null;
        }
        if (NBTEditor.llIlIIlIllI(object2)) {
            return null;
        }
        if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[102]]).isInstance(object2) ? 1 : 0)) {
            return NBTEditor.getTags(object2);
        }
        if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[103]]).isInstance(object2) ? 1 : 0)) {
            return NBTEditor.getTags(object2);
        }
        return NBTEditor.getNBTVar(object2);
    }

    private static boolean llIlIIlIllI(Object object) {
        return object == null;
    }

    private static Constructor<?> getConstructor(Class<?> clazz) {
        Constructor<?> constructor;
        if (NBTEditor.llIlIIlIlIl(constructorCache.containsKey(clazz) ? 1 : 0)) {
            constructor = constructorCache.get(clazz);
            "".length();
            if (-(0x42 ^ 0x46) > 0) {
                return null;
            }
        } else {
            constructor = null;
        }
        return constructor;
    }

    public static final <T> T set(T t, Object object, Object ... objectArray) {
        if (NBTEditor.llIlIIlIlIl(t instanceof ItemStack)) {
            return (T)NBTEditor.setItemTag((ItemStack)t, object, objectArray);
        }
        if (NBTEditor.llIlIIlIlIl(t instanceof Entity)) {
            NBTEditor.setEntityTag((Entity)t, object, objectArray);
            "".length();
            if ("  ".length() < 0) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(t instanceof Block)) {
            NBTEditor.setBlockTag((Block)t, object, objectArray);
            "".length();
            if ("  ".length() < 0) {
                return null;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[78]]);
        }
        return t;
    }

    private static String lIIIllIlIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIllIII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIllIII[0];
        while (NBTEditor.llIlIlIIIll(n3, n2)) {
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

    public static final float getFloat(Object object, Object ... objectArray) {
        float f;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if (-(0x27 ^ 0x23) >= 0) {
                return 0.0f;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if (-"  ".length() > 0) {
                return 0.0f;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if (((0x3C ^ 0x73) & ~(0x6A ^ 0x25)) < ((0x71 ^ 0x51) & ~(0x29 ^ 9))) {
                return 0.0f;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[72]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof Float)) {
            f = ((Float)object2).floatValue();
            "".length();
            if ("  ".length() == (0x87 ^ 0xC3 ^ (0x34 ^ 0x74))) {
                return 0.0f;
            }
        } else {
            f = 0.0f;
        }
        return f;
    }

    private static boolean llIlIIlllII(int n) {
        return n == 0;
    }

    private static void llIIIIllIll() {
        lIlllIlll = new String[lIIIIllIII[280]];
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[0]] = NBTEditor.lIIIllIIIll("1U0vSrxauKluf0wBRGDBQAtXYrAUqiBp", "kqBwe");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[1]] = NBTEditor.lIIIllIlIIl("VA==", "zqsaf");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[2]] = NBTEditor.lIIIllIIIll("Dlkslaj7hKW+X8J4i27n5w==", "LLveI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[3]] = NBTEditor.lIIIllIllII("aETwz1oWpLWsT5vvIilbrw==", "KoNey");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[4]] = NBTEditor.lIIIllIIIll("WHjhIARx/GhNAjU1wARF26uQWx/c4depM2i5m7YqiAI=", "yYdvK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[5]] = NBTEditor.lIIIllIllII("MLNQeeJwuEflifA+z0VdDA==", "enzuc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[6]] = NBTEditor.lIIIllIllII("LQGtdpvvF++KFS2dZrTbog==", "kKpxS");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[7]] = NBTEditor.lIIIllIlIIl("GSobAjkFPQ==", "iXtdP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[8]] = NBTEditor.lIIIllIlIIl("GSo7NwEFPQ==", "iXTQh");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[9]] = NBTEditor.lIIIllIllII("I9+MvKTYR+wuqbTCjHrn6mcLU+M3h4J8QjzfCrlFN1Y=", "UNETG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[10]] = NBTEditor.lIIIllIllII("Gsg6SosJU+MOFwdpzm4+WA==", "Jxtuc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[11]] = NBTEditor.lIIIllIIIll("xfoi4+7C1iwnbHv5PaYrefaLmHNXaIQb", "tWOSo");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[12]] = NBTEditor.lIIIllIllII("5zfAbdKVh8+2xU7TijqRYQ==", "IsOBX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[13]] = NBTEditor.lIIIllIlIIl("JjgZLQUp", "NYjyd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[14]] = NBTEditor.lIIIllIllII("pZXk1qDvzhY=", "ZjmIB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[15]] = NBTEditor.lIIIllIllII("hT6o2DdOgqMnjFoCcf0whA==", "tTYst");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[16]] = NBTEditor.lIIIllIllII("8vuK9VZZ4APmNIJA2tLbrA==", "eaLNh");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[17]] = NBTEditor.lIIIllIlIIl("GA4mHAQX", "poUHe");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[18]] = NBTEditor.lIIIllIIIll("oh5EVtk+qDU=", "diQiJ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[19]] = NBTEditor.lIIIllIlIIl("OBMWDRgREi00CRkkLD0=", "vQBYy");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[20]] = NBTEditor.lIIIllIllII("VSZrfS1Hd0s=", "EzwYd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[21]] = NBTEditor.lIIIllIllII("X79iFyC5BgE=", "GSVyM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[22]] = NBTEditor.lIIIllIlIIl("ADUB", "sPujK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[23]] = NBTEditor.lIIIllIllII("lS6BuQCKug4=", "UaQbn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[24]] = NBTEditor.lIIIllIllII("ugwKaKikU2Re+6woV09blQ==", "VIVhN");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[25]] = NBTEditor.lIIIllIllII("lcIE2fOMS+g=", "dpVMk");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[26]] = NBTEditor.lIIIllIlIIl("MSwuEiwx", "VIZFM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[27]] = NBTEditor.lIIIllIllII("9nTofZmrJ4njsJyKAhG3wQ==", "IkqWq");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[28]] = NBTEditor.lIIIllIlIIl("BQ4HARMR", "vksUr");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[29]] = NBTEditor.lIIIllIIIll("ihYx0+l8xkv6YalmKBje3w==", "zEKFV");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[30]] = NBTEditor.lIIIllIlIIl("AjwMNjk=", "ASyXM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[31]] = NBTEditor.lIIIllIllII("XEElPRU5m60=", "PLwGA");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[32]] = NBTEditor.lIIIllIllII("AR1acExMSw0=", "dZfoG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[33]] = NBTEditor.lIIIllIllII("66pBPFVL+373UaipCF3e/A==", "kOtLB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[34]] = NBTEditor.lIIIllIlIIl("DQkELCgkCD8VOSw+Phw=", "CKPxI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[35]] = NBTEditor.lIIIllIlIIl("BQYyEjkWCjIuAwME", "bcFWW");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[36]] = NBTEditor.lIIIllIIIll("gHBkt3MtP5WUf1oG5LA0ww==", "PRiLp");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[37]] = NBTEditor.lIIIllIIIll("VdQ7D+tm5hdMrhlLVshIAQ==", "wktlr");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[38]] = NBTEditor.lIIIllIlIIl("Fj0OFwoFMQ4rMBA/", "qXzRd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[39]] = NBTEditor.lIIIllIllII("ELCAJQ+hgGhaXqr0dZ1O+A==", "AkPIB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[40]] = NBTEditor.lIIIllIllII("DZueh8b4VkU7XToBbI3JRg==", "UsDRI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[41]] = NBTEditor.lIIIllIIIll("HPn2Iopb4hTguKwl0wnY7w==", "nzTxE");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[42]] = NBTEditor.lIIIllIIIll("tBe7L2oFnB6/x4g0d75ygA==", "yEbLP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[43]] = NBTEditor.lIIIllIllII("H3TXM7tBX0+EIz24oCAO5w==", "IiRUv");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[44]] = NBTEditor.lIIIllIIIll("3+wSs8Hmzw+ahKU0c9TDBA==", "OddXq");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[45]] = NBTEditor.lIIIllIllII("HBdvvY11037nhCdgEO6+/Q==", "eQHvu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[46]] = NBTEditor.lIIIllIIIll("8HOZdE3X+gSuO16zlTKi7A==", "asoCd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[47]] = NBTEditor.lIIIllIlIIl("PDYDOQoVNzgAGx0BOQk=", "rtWmk");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[48]] = NBTEditor.lIIIllIllII("elYAm0W71IRhI3pLuK6Gqw==", "rcVmG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[49]] = NBTEditor.lIIIllIIIll("nFeqMsKBGwCL3rwc7OPxWA==", "waxzu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[50]] = NBTEditor.lIIIllIlIIl("FSYMEToHJRAbJT4lDQ==", "WJcrQ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[51]] = NBTEditor.lIIIllIIIll("4qxlQKRsagiLCsoL5VGIFA==", "bydcq");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[52]] = NBTEditor.lIIIllIlIIl("MCQkOTo7JBUDJz41KQ==", "WAPmS");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[53]] = NBTEditor.lIIIllIIIll("Vl45poYntOiph5VBEo1hTQ==", "QOGIX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[54]] = NBTEditor.lIIIllIIIll("9Qw6Vi3wowJuVeAL3ULKcQ==", "WsxHd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[55]] = NBTEditor.lIIIllIlIIl("IAITFzghHB0SJzAEEwUp", "cprqL");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[56]] = NBTEditor.lIIIllIllII("Y+NxktTaaXEp6obRNucJ6g==", "qtLXH");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[57]] = NBTEditor.lIIIllIllII("7yPVf0jdLne5Tr0d9oZ72Q==", "MoCuY");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[58]] = NBTEditor.lIIIllIllII("j3Mqae8dP+txY9kXqrS4xg==", "tmgjh");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[59]] = NBTEditor.lIIIllIlIIl("DxI3ADkmEww5KC4lDTA=", "APcTX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[60]] = NBTEditor.lIIIllIlIIl("NTAEOxk+MCQOFw==", "RUpop");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[61]] = NBTEditor.lIIIllIIIll("k10RajhmsXNt6Bw8d1iLPw==", "lglMX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[62]] = NBTEditor.lIIIllIllII("zINec/d5h9E8v3snmTrR4A==", "yqWEj");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[63]] = NBTEditor.lIIIllIIIll("GPKa+6l2X97D9hL7ZZROwQ==", "weceR");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[64]] = NBTEditor.lIIIllIllII("WEJVbibkRWqlUHATCZsQ5L0m1MEVqGArvV3tIsDXAHM=", "UoDme");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[65]] = NBTEditor.lIIIllIllII("ODRelIJVw1iMa9E/likZ8g==", "gvEMN");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[66]] = NBTEditor.lIIIllIlIIl("KjIRJhw/OwE5EiMzCRQ=", "MWeqs");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[67]] = NBTEditor.lIIIllIllII("0dlXOp/OU4Nm7DgeMjFXrQ==", "cazlJ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[68]] = NBTEditor.lIIIllIIIll("KqiQ3p3VAHWD6VhyEM8gJA==", "DrLjI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[69]] = NBTEditor.lIIIllIllII("93W9ZxezavpKaKKvirj4XF8HcX1U/tKwaYX8X5/bwIYjJ2H1OVjBuUGMhbv2Dp294LBoRvhNKFm0/DBbZvODTQ==", "ztjGc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[70]] = NBTEditor.lIIIllIIIll("Yww68ECU8f9/oPeaiiczmPXAPXktLsTQk3pmW5wyg5+8Sqn6Ag/N0ZxYepH85P07HAm27LAtn5I57mFSjhcQpA==", "BIeGg");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[71]] = NBTEditor.lIIIllIllII("0ZScVH98Y1Nu3IDWExdy0GPjSGwCJGBtz0vp61//7z8EqeI1Nb5SfjwFn1n++ED09mIYJLIuwMEvTQKXEh44cA==", "OPjnY");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[72]] = NBTEditor.lIIIllIlIIl("JwwpIS8cTjM2Ix4HJyEoSAM2NzhIDCZkIw5ONz08DU4KMCkFPTclLwNCYwEiHAc3PWBIATFkDgQBIC9t", "hnCDL");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[73]] = NBTEditor.lIIIllIlIIl("LhsHLikVWR05JRcQCS4uQRQYOD5BGwhrJQdZGTI6BFkkPy8MKhkqKQpVTQ4kFRAZMmZBFh9rCA0WDiBr", "aymKJ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[74]] = NBTEditor.lIIIllIIIll("uOfEaSqaH9u0CaiYP51DGZ+orAJ86t/PlJsq2wajMPAUoO6+All+bxddvnO8xWKa/49EdGeaERxYJq01ouiwzQ==", "ACLCs");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[75]] = NBTEditor.lIIIllIllII("apzFRG5NSy3tjCawmiYWF3JS+liwINu/qCL8TE/cM0Z4jZkn9MLLe/QISMB0/2jEnqAFAEguoIKJGODVXDHr3Q==", "vtqTa");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[76]] = NBTEditor.lIIIllIllII("hAJkcE3YHA1YvZC5V2wCL7C6U4obaH6N2IXmYzx149YXuZlxMNtzSeh8hNYrfO/Fk+bD1e3425R6VuGumhJIPw==", "BVLPR");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[77]] = NBTEditor.lIIIllIIIll("AYisdadxxyNU1lO/rYXOgethOUQxouD3yfSyRfB6NlviEoMCFmMb5dK8pGsrv+3aoo4Iz+gdHb2HtLS1utwIXg==", "MWCro");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[78]] = NBTEditor.lIIIllIlIIl("KSA/Hy0SYiUIIRArMR8qRi8gCTpGIDBaIQBiIQM+A2IcDisLESEbLQ1udT8gEishA2JGLSdaDAotNhFv", "fBUzN");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[79]] = NBTEditor.lIIIllIIIll("sI1DbLJF//g44WuEDE4xrQ==", "RDJku");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[80]] = NBTEditor.lIIIllIIIll("6PiYlWU9NQJH9B7uY5pp5w==", "MJiCb");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[81]] = NBTEditor.lIIIllIllII("wpZLeNMFPB0=", "hfyqh");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[82]] = NBTEditor.lIIIllIIIll("pSfPRFDEBec6KNprZYkQ9Q==", "tUgWD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[83]] = NBTEditor.lIIIllIIIll("NyrTLgW5Jnk=", "pLMZz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[84]] = NBTEditor.lIIIllIllII("L780ZhfokaI=", "RCRjD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[85]] = NBTEditor.lIIIllIIIll("7RemepBFo+4fuf3D/S4ecQ==", "utInS");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[86]] = NBTEditor.lIIIllIIIll("UeRGPmekSsbLwCoZG1+Q9Q==", "YoAuA");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[87]] = NBTEditor.lIIIllIIIll("E2S1QccfitE=", "KIOHZ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[88]] = NBTEditor.lIIIllIIIll("RHVLr+r54G4=", "ORzMl");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[89]] = NBTEditor.lIIIllIIIll("bUoZ/wrD7rI=", "bfWsX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[90]] = NBTEditor.lIIIllIlIIl("BQ43AQgsAAomHQ==", "KLcUi");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[91]] = NBTEditor.lIIIllIllII("a73FtbxrKnNPLh4Zbt1QkA==", "OcaOC");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[92]] = NBTEditor.lIIIllIllII("zInCvaYRSefNdaX3v7Z4Eg==", "SZomt");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[93]] = NBTEditor.lIIIllIlIIl("CTEH", "hUcip");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[94]] = NBTEditor.lIIIllIllII("yAobgL3bVtc=", "MxnUB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[95]] = NBTEditor.lIIIllIIIll("VCRNl2oeck8=", "opJcf");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[96]] = NBTEditor.lIIIllIlIIl("PSQTHQwUJSgkHRwTKS0=", "sfGIm");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[97]] = NBTEditor.lIIIllIIIll("tkh2VVvTpSM=", "WUgGR");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[98]] = NBTEditor.lIIIllIllII("N9wHv9c/3IUSfSru7ePUoQ==", "NMnBP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[99]] = NBTEditor.lIIIllIllII("mlVtcnKGDvzUD6cZpUPz9w==", "joIBi");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[100]] = NBTEditor.lIIIllIlIIl("DDYt", "kSYyC");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[101]] = NBTEditor.lIIIllIlIIl("LQoXFSoEBCoyPw==", "cHCAK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[102]] = NBTEditor.lIIIllIIIll("n3yNiO833AHLVxAjWWJR8g==", "OHBwv");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[103]] = NBTEditor.lIIIllIllII("5kVd2qTtDP+0FR4l6+MmqQ==", "oeyQT");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[104]] = NBTEditor.lIIIllIllII("7sAp0JnPOYWDqliNIPm/+w==", "FZqdo");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[105]] = NBTEditor.lIIIllIIIll("ZJTSthoOINZJGS2etQ/RTw==", "lVDSK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[106]] = NBTEditor.lIIIllIlIIl("LyoOGBIGJDM/Bw==", "ahZLs");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[107]] = NBTEditor.lIIIllIlIIl("GwotEyUyDRcj", "UHyGD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[108]] = NBTEditor.lIIIllIlIIl("DkQ=", "Rjupj");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[109]] = NBTEditor.lIIIllIlIIl("JxEHOzgaNg==", "iSSyY");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[110]] = NBTEditor.lIIIllIIIll("SB1D+FgtbABH9GaM/+nrNVV3UgnD9QqW", "RHbqh");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[111]] = NBTEditor.lIIIllIlIIl("XyovIhUQFwg=", "qdmvW");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[112]] = NBTEditor.lIIIllIlIIl("OgMaIRUTAiEYBBs0IBE=", "tANut");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[113]] = NBTEditor.lIIIllIllII("bcs62aTsUCaQtLHXcsV+UT14gOKHJPgB", "HqAff");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[114]] = NBTEditor.lIIIllIlIIl("Vi0QNh8ZBBENJggMJwwv", "xcRbK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[115]] = NBTEditor.lIIIllIIIll("m0qIq3ovzlfbGEzSX4LLYQ==", "TIGmU");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[116]] = NBTEditor.lIIIllIlIIl("LBYVWzkrHQQWJiMVFVsnJwEXECZs", "BsauT");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[117]] = NBTEditor.lIIIllIIIll("zF1WXsBlH6RuSjOPdVRkqg==", "OSxmx");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[118]] = NBTEditor.lIIIllIlIIl("ACY2Nic9AQ==", "NdbtF");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[119]] = NBTEditor.lIIIllIIIll("pkUMNeIhLGsVrdbE5rnPKH37qzU4fEJs", "nXNzX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[120]] = NBTEditor.lIIIllIlIIl("Xx06DRIQIB0=", "qSxYP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[121]] = NBTEditor.lIIIllIlIIl("PScKOhQAMgw8", "tSoWG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[122]] = NBTEditor.lIIIllIlIIl("PTw3fik6NyYzNjI/N343Nis1NTZ9", "SYCPD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[123]] = NBTEditor.lIIIllIllII("Xnn9gFmUduIlWS35Y3wpqg==", "olGpp");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[124]] = NBTEditor.lIIIllIllII("ybbcEnRJbNmxKyXC3fX2Cw==", "zxbIA");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[125]] = NBTEditor.lIIIllIlIIl("BhMlQjscCikFLUcCMA0/HQM3BzIAFWw=", "iaBlY");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[126]] = NBTEditor.lIIIllIlIIl("QBAgBRIADSEBDkA6PBIRGjA6Fho9DS8QHA==", "nyNsw");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[127]] = NBTEditor.lIIIllIIIll("ZrGf9GDLEKw=", "Wbdmi");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[128]] = NBTEditor.lIIIllIlIIl("JC4+ahojJS8nBSstPmoELzk8IQVk", "JKJDw");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[129]] = NBTEditor.lIIIllIlIIl("ZxIdMBg9Lg==", "IWsDq");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[130]] = NBTEditor.lIIIllIIIll("aRUDVpuAuMM28s1xwwxP3w==", "Spupz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[131]] = NBTEditor.lIIIllIllII("T3JYjhr9uu4FvLtxai3fNr5FgjbmqTQ+", "BtUIu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[132]] = NBTEditor.lIIIllIllII("qBANCOq2RJUJwXaQgyYSMB767RpDnAqi", "lgEDD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[133]] = NBTEditor.lIIIllIIIll("RcVAybDU8efogA0HpzIqwQ==", "ZAwnM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[134]] = NBTEditor.lIIIllIlIIl("FjUkXDURPjURKhk2JFwrHSImFypW", "xPPrX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[135]] = NBTEditor.lIIIllIllII("1ZICLb0bdvvWbMZKuJqKwg==", "kIyRw");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[136]] = NBTEditor.lIIIllIllII("zmjXNdnCYMXTlvPY97fO9A==", "WOrxi");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[137]] = NBTEditor.lIIIllIIIll("dlrtj4XYcAzselrPZQ+AGOqQLKTjf3WX", "DtkWr");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[138]] = NBTEditor.lIIIllIllII("Xd217ClqlhCwvNQ3/tbqRg==", "adITn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[139]] = NBTEditor.lIIIllIIIll("JfsTHKVYou19YRm6+LlcDA==", "SYrBB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[140]] = NBTEditor.lIIIllIIIll("AOVt9k98nU88i28buGIGGiX+SXlm6tBE", "uPjJj");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[141]] = NBTEditor.lIIIllIlIIl("ZQ0nChYgQQgXFC0bCQkaKAQYERQ/Cg==", "KoKeu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[142]] = NBTEditor.lIIIllIIIll("jTWxecLIMJY2HposRE7fXg==", "Ezrtt");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[143]] = NBTEditor.lIIIllIlIIl("CSccTDsOLA0BJAYkHEwlAjAeByRJ", "gBhbV");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[144]] = NBTEditor.lIIIllIllII("lJVtBex8QLytRhozCZZyUQ==", "pLTcO");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[145]] = NBTEditor.lIIIllIllII("Y99ZIOF7o1Y2w0Gj4jmK1A==", "ocEcK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[146]] = NBTEditor.lIIIllIllII("baZ2l2OXzU160NdhGC9D9iAhXn+1RKmd", "IKgHP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[147]] = NBTEditor.lIIIllIlIIl("RiUBGx8tHxweDhE=", "hqhwz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[148]] = NBTEditor.lIIIllIIIll("usm4G30sWYw=", "iTMTx");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[149]] = NBTEditor.lIIIllIlIIl("HhEsdywZGj06MxESLHcyFQYuPDNe", "ptXYA");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[150]] = NBTEditor.lIIIllIllII("xgomHJwom68=", "HYBXI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[151]] = NBTEditor.lIIIllIllII("dPNItOsfm3AAyTWT0vznXg==", "rhuzs");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[152]] = NBTEditor.lIIIllIllII("ztX3+oPCrw0+fGmGkRzwMD67Jaa/GRI3", "nIQuw");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[153]] = NBTEditor.lIIIllIIIll("QN4C4ABb8wo0FzXcSIbLKHcZ8ArkjiR2", "gjnIp");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[154]] = NBTEditor.lIIIllIIIll("oLwmRm1amdeRMV7ulFHHBv7+ThdxgSOV", "XagHs");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[155]] = NBTEditor.lIIIllIllII("Tn2CASj5V+3lk2tym4FnBg==", "DTjVX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[156]] = NBTEditor.lIIIllIlIIl("Ni82dx4xJCc6ATksNncAPTg0PAF2", "XJBYs");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[157]] = NBTEditor.lIIIllIIIll("hdi+rz5cCLhWOdUP2KaMIA==", "trwyc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[158]] = NBTEditor.lIIIllIIIll("d+pLoPUL5G/RCcgOlXHvSBd1HXRjf0Va", "EUdVA");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[159]] = NBTEditor.lIIIllIlIIl("Tzk7HDwAED0nHQMbHA==", "awyHh");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[160]] = NBTEditor.lIIIllIIIll("OitknwQkk/xc/BHqj1+500woyYs8ll2G", "IbgrF");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[161]] = NBTEditor.lIIIllIIIll("p9LRFdLRPecqsfNGxoQG4g==", "fsikl");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[162]] = NBTEditor.lIIIllIIIll("hcZNh+1CTx+TzeFuIXG489MaDmrNu122", "KtHcz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[163]] = NBTEditor.lIIIllIllII("mUZ0p70NAWUjtwCx/l1/0w==", "ABngS");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[164]] = NBTEditor.lIIIllIllII("eu/lFlLg1joZ7l/jAitf5dnWy/GA1/J1", "KUjYx");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[165]] = NBTEditor.lIIIllIIIll("Vu+8JC2B0gqDsAVGC++ZCA==", "mqZTi");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[166]] = NBTEditor.lIIIllIllII("ieKsdcQjjlysGtsLOtVkQl8s5v+H++iW", "dYfsn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[167]] = NBTEditor.lIIIllIllII("HL/SCdmVpIEzf4ny5aZBDg==", "bVVOC");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[168]] = NBTEditor.lIIIllIllII("8V68Qya9sBQ=", "ReGmk");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[169]] = NBTEditor.lIIIllIllII("weOdHYc4WGTYXID4MJXQfPoIYvxzLFvH", "yIUIW");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[170]] = NBTEditor.lIIIllIlIIl("YTgyAxMuETIuMyo3AiUmNg==", "OvpWG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[171]] = NBTEditor.lIIIllIIIll("jA8pkN0iobc=", "ECnxd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[172]] = NBTEditor.lIIIllIlIIl("PyoTehQ4IQI3CzApE3oKND0RMQt/", "QOgTy");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[173]] = NBTEditor.lIIIllIllII("BYlGm11xaCzdeczYNJZNiw==", "OqdJZ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[174]] = NBTEditor.lIIIllIlIIl("LDAD", "KUwJX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[175]] = NBTEditor.lIIIllIlIIl("OTUSPg8QNCkHHhgCKA4=", "wwFjn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[176]] = NBTEditor.lIIIllIlIIl("PTc5", "ZRMFD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[177]] = NBTEditor.lIIIllIllII("ih7T+iE/FHQ=", "XiPHM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[178]] = NBTEditor.lIIIllIIIll("jeYJJbh8D5PPfdQ3tlCGNQ==", "LKQYC");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[179]] = NBTEditor.lIIIllIIIll("dnnXf2831BM=", "rUuLu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[180]] = NBTEditor.lIIIllIllII("kD/++Cl4HBM=", "CKxNF");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[181]] = NBTEditor.lIIIllIIIll("PcilSpcbPaI=", "vIuLc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[182]] = NBTEditor.lIIIllIIIll("PDf0Vp2sZd3E+z25REU6qw==", "AiqaC");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[183]] = NBTEditor.lIIIllIlIIl("CzcqODQa", "cVYsQ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[184]] = NBTEditor.lIIIllIllII("N/QjR0RZ11fhf3osqaUIKA==", "rcBhb");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[185]] = NBTEditor.lIIIllIlIIl("FyUfHCQ+KyI7MQ==", "YgKHE");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[186]] = NBTEditor.lIIIllIllII("I0hJ9J082oo=", "gbxYj");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[187]] = NBTEditor.lIIIllIlIIl("Fi0NLg0rCg==", "XoYll");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[188]] = NBTEditor.lIIIllIIIll("PEDZtz22xAc=", "eGlSn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[189]] = NBTEditor.lIIIllIlIIl("NhInHBUhEhos", "QwSHl");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[190]] = NBTEditor.lIIIllIIIll("BPt2IBHyg0U=", "iZBea");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[191]] = NBTEditor.lIIIllIIIll("tRQW6GZ7gI/dyQXgtM1g8Q==", "bDDyu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[192]] = NBTEditor.lIIIllIIIll("JgNntyhlsbo=", "EXWCb");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[193]] = NBTEditor.lIIIllIllII("nUm7/+/LjOTV7KMRcfOGKA==", "dFOON");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[194]] = NBTEditor.lIIIllIllII("O44AaswYP/o=", "ArKQx");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[195]] = NBTEditor.lIIIllIllII("to7Ba3uU5Y0=", "JDZNS");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[196]] = NBTEditor.lIIIllIIIll("4T0ySWHC694=", "ebzwu");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[197]] = NBTEditor.lIIIllIlIIl("ACwCOAwpIj8fGQ==", "NnVlm");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[198]] = NBTEditor.lIIIllIIIll("DUttM0TeHSo=", "CGFrr");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[199]] = NBTEditor.lIIIllIlIIl("PQAuFyoAJw==", "sBzUK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[200]] = NBTEditor.lIIIllIlIIl("YBlv", "QFWSM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[201]] = NBTEditor.lIIIllIIIll("TdaZN+TCrxhzlPyfvEQZug==", "uPYtG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[202]] = NBTEditor.lIIIllIlIIl("OyggGBsSJh0/Dg==", "ujtLz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[203]] = NBTEditor.lIIIllIllII("GPR7gcm5jPU=", "FVWJd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[204]] = NBTEditor.lIIIllIlIIl("FCI5NwIdJiU1NQ==", "xKJCP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[205]] = NBTEditor.lIIIllIIIll("YYJ0VrCHXWnb6u+677OTnA==", "tKHwT");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[206]] = NBTEditor.lIIIllIIIll("ZM6R1x8ECtg=", "rvwwL");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[207]] = NBTEditor.lIIIllIlIIl("HSgKJj0K", "oMgIK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[208]] = NBTEditor.lIIIllIlIIl("IQUaNTcIBCEMJgAyIAU=", "oGNaV");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[209]] = NBTEditor.lIIIllIIIll("PLTiWXBaY2Q=", "SNmkD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[210]] = NBTEditor.lIIIllIIIll("S2z4Vp3VHF4=", "oukoX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[211]] = NBTEditor.lIIIllIllII("skZozlMqLup6obMWP0GHSA==", "VwLFH");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[212]] = NBTEditor.lIIIllIIIll("/S+hP0AW00Q=", "ZzNFI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[213]] = NBTEditor.lIIIllIllII("5BrGfyiRYg4=", "AjBZi");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[214]] = NBTEditor.lIIIllIlIIl("DScfHjgwMhkY", "DSzsk");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[215]] = NBTEditor.lIIIllIllII("FW6apDVp5q4=", "LMjfB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[216]] = NBTEditor.lIIIllIlIIl("PTIMGAop", "NWxLk");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[217]] = NBTEditor.lIIIllIIIll("DX2k/ohl1aX4+RuzCtn3YA==", "LSAFT");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[218]] = NBTEditor.lIIIllIllII("OJecfCjPTD4=", "jLVQn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[219]] = NBTEditor.lIIIllIlIIl("OCwGHS4RLT0kPxkbPC0=", "vnRIO");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[220]] = NBTEditor.lIIIllIlIIl("IiIgIQEAPh4V", "CQnlR");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[221]] = NBTEditor.lIIIllIIIll("wC2ODxmdoADoIb1dz7+hbg==", "hpTwH");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[222]] = NBTEditor.lIIIllIllII("s4Y3LWn1v+Up8l7M+ESbKA==", "IhDCU");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[223]] = NBTEditor.lIIIllIlIIl("LzQjBRMlLhUzFz4+", "NGapx");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[224]] = NBTEditor.lIIIllIlIIl("OSgoERozLiwaPQ47Khw=", "zZIwn");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[225]] = NBTEditor.lIIIllIIIll("IbpjBbgiLehKbnk2YGBmzA==", "TFboB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[226]] = NBTEditor.lIIIllIllII("kKryG0JFHWnXxwzlOLpgHw==", "XrDRq");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[227]] = NBTEditor.lIIIllIlIIl("LSQSLQw+KBIRKisvAgQH", "JAfhb");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[228]] = NBTEditor.lIIIllIllII("2FxuDo9pT+vsfQVbj7l39Q==", "EXlgz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[229]] = NBTEditor.lIIIllIIIll("tX+4JIvmw6atcO5t/w+6Sw==", "RDBmz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[230]] = NBTEditor.lIIIllIIIll("W2gzCjO1ZikefJ95bvvrPA==", "hzVyz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[231]] = NBTEditor.lIIIllIlIIl("MgYMJSAO", "whxLT");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[232]] = NBTEditor.lIIIllIIIll("kkGmbcISFxg=", "sahjR");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[233]] = NBTEditor.lIIIllIlIIl("FzszDjE+Ogg3IDYMCT4=", "YygZP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[234]] = NBTEditor.lIIIllIlIIl("GyYeFBYcKh4oLAkk", "hCjQx");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[235]] = NBTEditor.lIIIllIIIll("PvM1b5kee+4=", "GVNvU");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[236]] = NBTEditor.lIIIllIIIll("Sp/D5afcjak=", "DKAoV");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[237]] = NBTEditor.lIIIllIllII("Syc3USqXOtfbblBolbvf9g==", "xFioZ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[238]] = NBTEditor.lIIIllIllII("y84HOwLGTWg=", "bYMGg");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[239]] = NBTEditor.lIIIllIlIIl("cBlhfw==", "AFPLd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[240]] = NBTEditor.lIIIllIIIll("vgtK0xzytfg=", "sjzGe");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[241]] = NBTEditor.lIIIllIlIIl("ADEbNx8fMTsCEQ==", "sTocv");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[242]] = NBTEditor.lIIIllIIIll("rt3awkqAe8//KgFEyz9G5A==", "WWFsz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[243]] = NBTEditor.lIIIllIllII("QVo8wVifHtY=", "Lurpq");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[244]] = NBTEditor.lIIIllIIIll("LMrjADLtIDuLpI2zivLzVw==", "kcXHk");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[245]] = NBTEditor.lIIIllIllII("hHcil8AvsDBZTIYB/cLMOw==", "mImfL");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[246]] = NBTEditor.lIIIllIlIIl("Fwg0MSYtFTEgGg==", "CaXTc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[247]] = NBTEditor.lIIIllIllII("vBiu0EZzTs8=", "fjySp");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[248]] = NBTEditor.lIIIllIIIll("BMxk3/rDSdgrWPA7Ph08lw==", "kjlwD");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[249]] = NBTEditor.lIIIllIIIll("NJgmr9flahjMeprNCnU0Og==", "CkSYw");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[250]] = NBTEditor.lIIIllIllII("QJGqFN6Q518=", "uUnJo");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[251]] = NBTEditor.lIIIllIlIIl("AjU2NyIJNQcNPwwkOw==", "ePBcK");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[252]] = NBTEditor.lIIIllIllII("VYcynnqmGS8E439NXkAiUA==", "kNrFU");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[253]] = NBTEditor.lIIIllIIIll("BRVPGSbE2SJVZF9JLwjKSw==", "wpUSa");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[254]] = NBTEditor.lIIIllIlIIl("JDklNxIwJDY9Ag==", "gKDQf");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[255]] = NBTEditor.lIIIllIIIll("hM8/UtP5g7hi5QN6Q7HN1w==", "hwlRI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[256]] = NBTEditor.lIIIllIllII("S6oeWylOQxHys/g5rcR2bQ==", "kjuTX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[257]] = NBTEditor.lIIIllIIIll("p+69fmjy5TysJbOirrKx7Q==", "fdKlP");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[258]] = NBTEditor.lIIIllIlIIl("AzA2HgwdMBIrAhY8Ljw=", "pUBYm");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[259]] = NBTEditor.lIIIllIlIIl("ETIDFjgaMiMjNg==", "vWwBQ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[260]] = NBTEditor.lIIIllIIIll("LjzIFMGpH2pgeHf30Sl3Mw==", "hMGSG");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[261]] = NBTEditor.lIIIllIllII("NULRNKv+vL8=", "ewbTS");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[262]] = NBTEditor.lIIIllIllII("mgg1mqDTG0iQYmLRIFJU/A==", "lYKWQ");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[263]] = NBTEditor.lIIIllIllII("P/LmH8p9mkzK8tEDAzLByA==", "pUNYj");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[264]] = NBTEditor.lIIIllIIIll("nE5MzF8cgIKgMyAub0wMHA==", "OczQI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[265]] = NBTEditor.lIIIllIllII("/VKxopiuVu4=", "lEapH");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[266]] = NBTEditor.lIIIllIllII("iGTlarBggRurJ/Ow3yhMpg==", "DzYdd");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[267]] = NBTEditor.lIIIllIIIll("az1lw4JA33k=", "wgMxp");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[268]] = NBTEditor.lIIIllIllII("5+X6qyFgqFA=", "QlpMM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[269]] = NBTEditor.lIIIllIllII("sRi7lkGn2kE=", "rqvPz");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[270]] = NBTEditor.lIIIllIlIIl("PQ4=", "fGvoI");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[271]] = NBTEditor.lIIIllIlIIl("Ohg=", "aQyjO");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[272]] = NBTEditor.lIIIllIIIll("gZ8xgBzHHSU=", "XzOKR");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[273]] = NBTEditor.lIIIllIlIIl("GAY9LikKBSEkNjMFPA==", "ZjRMB");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[274]] = NBTEditor.lIIIllIllII("Wh/yrz7lRqSB6fI//Qc7bQ==", "TRIjT");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[275]] = NBTEditor.lIIIllIIIll("+fdDjrlH22w=", "kqjAM");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[276]] = NBTEditor.lIIIllIIIll("33VdNAxLr5wSA/Th0tXpDg==", "Soekc");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[277]] = NBTEditor.lIIIllIlIIl("BDwaEg==", "hUifX");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[278]] = NBTEditor.lIIIllIIIll("b7IXX2xd1UuNKJInHnfL7Q==", "fLBoe");
        NBTEditor.lIlllIlll[NBTEditor.lIIIIllIII[279]] = NBTEditor.lIIIllIIIll("tKwAiL/g6ls=", "MmccT");
    }

    public static final String getVersion() {
        return VERSION;
    }

    private static String lIIIllIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIllIII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final ItemStack getItemFromTag(NBTCompound nBTCompound) {
        if (NBTEditor.llIlIIlIllI(nBTCompound)) {
            return null;
        }
        try {
            Object object = nBTCompound.tag;
            Object[] objectArray = new Object[lIIIIllIII[1]];
            objectArray[NBTEditor.lIIIIllIII[0]] = lIlllIlll[lIIIIllIII[30]];
            Object object2 = NBTEditor.getTag(object, objectArray);
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = lIlllIlll[lIIIIllIII[31]];
            Object object3 = NBTEditor.getTag(object, objectArray2);
            if (!NBTEditor.llIlIIlIlll(object2) || NBTEditor.llIlIIlIllI(object3)) {
                return null;
            }
            if (NBTEditor.llIlIIlIlIl(object2 instanceof Byte) && NBTEditor.llIlIIlIlIl(object3 instanceof String)) {
                byte by = (Byte)object2;
                String string = (String)object3;
                Material material = Material.valueOf((String)string.substring(string.indexOf(lIlllIlll[lIIIIllIII[32]]) + lIIIIllIII[1]).toUpperCase());
                return NBTEditor.setItemTag(new ItemStack(material, (int)by), object, new Object[lIIIIllIII[0]]);
            }
            return null;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIlIIlIlII() {
        lIIIIllIII = new int[281];
        NBTEditor.lIIIIllIII[0] = (0x68 ^ 0x31) & ~(0xDF ^ 0x86);
        NBTEditor.lIIIIllIII[1] = " ".length();
        NBTEditor.lIIIIllIII[2] = "  ".length();
        NBTEditor.lIIIIllIII[3] = "   ".length();
        NBTEditor.lIIIIllIII[4] = 0x38 ^ 0x3C;
        NBTEditor.lIIIIllIII[5] = 0xBC ^ 0xB9;
        NBTEditor.lIIIIllIII[6] = 0x12 ^ 0x14;
        NBTEditor.lIIIIllIII[7] = 0xD0 ^ 0xC3 ^ (0xD7 ^ 0xC3);
        NBTEditor.lIIIIllIII[8] = 0xE4 ^ 0xAC ^ (0xC2 ^ 0x82);
        NBTEditor.lIIIIllIII[9] = 0x6A ^ 0x7F ^ (0x15 ^ 9);
        NBTEditor.lIIIIllIII[10] = 0x8D ^ 0x87;
        NBTEditor.lIIIIllIII[11] = 80 + 55 - 7 + 5 ^ 114 + 129 - 131 + 30;
        NBTEditor.lIIIIllIII[12] = 0x74 ^ 0x78;
        NBTEditor.lIIIIllIII[13] = 0x84 ^ 0x89;
        NBTEditor.lIIIIllIII[14] = 0x6D ^ 0x63;
        NBTEditor.lIIIIllIII[15] = 0x50 ^ 0x5F;
        NBTEditor.lIIIIllIII[16] = 0x2B ^ 0x3B;
        NBTEditor.lIIIIllIII[17] = 0xA0 ^ 0x81 ^ (0x93 ^ 0xA3);
        NBTEditor.lIIIIllIII[18] = 0x5F ^ 0x4D;
        NBTEditor.lIIIIllIII[19] = 23 + 14 - -52 + 40 ^ 97 + 14 - 96 + 131;
        NBTEditor.lIIIIllIII[20] = 0xA4 ^ 0x9C ^ (0xBE ^ 0x92);
        NBTEditor.lIIIIllIII[21] = 0x97 ^ 0xBA ^ (0xF8 ^ 0xC0);
        NBTEditor.lIIIIllIII[22] = 0x5F ^ 0x49;
        NBTEditor.lIIIIllIII[23] = 0x6B ^ 0x7C;
        NBTEditor.lIIIIllIII[24] = 0xB3 ^ 0x8E ^ (0x1A ^ 0x3F);
        NBTEditor.lIIIIllIII[25] = 0x3D ^ 0x24;
        NBTEditor.lIIIIllIII[26] = 0x22 ^ 0x5A ^ (0x36 ^ 0x54);
        NBTEditor.lIIIIllIII[27] = 0x49 ^ 0x52;
        NBTEditor.lIIIIllIII[28] = 0xFF ^ 0xB3 ^ (0xE0 ^ 0xB0);
        NBTEditor.lIIIIllIII[29] = 0xDE ^ 0xC3;
        NBTEditor.lIIIIllIII[30] = 0xC9 ^ 0x93 ^ (0x11 ^ 0x55);
        NBTEditor.lIIIIllIII[31] = 0x82 ^ 0x9D;
        NBTEditor.lIIIIllIII[32] = 0x1F ^ 0x7E ^ (0x41 ^ 0);
        NBTEditor.lIIIIllIII[33] = 0x52 ^ 0x73;
        NBTEditor.lIIIIllIII[34] = 0xE1 ^ 0xC3;
        NBTEditor.lIIIIllIII[35] = 0xB3 ^ 0x90;
        NBTEditor.lIIIIllIII[36] = " ".length() ^ (0x80 ^ 0xA5);
        NBTEditor.lIIIIllIII[37] = 110 + 60 - 53 + 13 ^ 42 + 97 - 123 + 151;
        NBTEditor.lIIIIllIII[38] = 76 + 156 - 134 + 62 ^ 16 + 106 - -9 + 3;
        NBTEditor.lIIIIllIII[39] = 0xA8 ^ 0x8F;
        NBTEditor.lIIIIllIII[40] = 0x95 ^ 0xBD;
        NBTEditor.lIIIIllIII[41] = 0x63 ^ 0x4A;
        NBTEditor.lIIIIllIII[42] = 0x72 ^ 0x58;
        NBTEditor.lIIIIllIII[43] = 0xD ^ 0x62 ^ (0x49 ^ 0xD);
        NBTEditor.lIIIIllIII[44] = 0xDA ^ 0xBD ^ (0x6D ^ 0x26);
        NBTEditor.lIIIIllIII[45] = 0x7C ^ 0x73 ^ (0x85 ^ 0xA7);
        NBTEditor.lIIIIllIII[46] = 0xDE ^ 0x81 ^ (0x45 ^ 0x34);
        NBTEditor.lIIIIllIII[47] = 0x58 ^ 0x77;
        NBTEditor.lIIIIllIII[48] = 0x87 ^ 0xB7;
        NBTEditor.lIIIIllIII[49] = 129 + 92 - 115 + 64 ^ 138 + 55 - 51 + 13;
        NBTEditor.lIIIIllIII[50] = 0x62 ^ 0x1B ^ (0x3B ^ 0x70);
        NBTEditor.lIIIIllIII[51] = 120 + 107 - 140 + 53 ^ 110 + 33 - -18 + 30;
        NBTEditor.lIIIIllIII[52] = 0x14 ^ 0x20;
        NBTEditor.lIIIIllIII[53] = 27 + 54 - -3 + 59 ^ 180 + 183 - 239 + 62;
        NBTEditor.lIIIIllIII[54] = 0x24 ^ 0x12;
        NBTEditor.lIIIIllIII[55] = 0x31 ^ 0x62 ^ (0xCD ^ 0xA9);
        NBTEditor.lIIIIllIII[56] = 0x33 ^ 0xB;
        NBTEditor.lIIIIllIII[57] = 0x94 ^ 0xAD;
        NBTEditor.lIIIIllIII[58] = 43 + 70 - 56 + 70 ^ (0x23 ^ 0x66);
        NBTEditor.lIIIIllIII[59] = 0x38 ^ 0x4F ^ (0xFA ^ 0xB6);
        NBTEditor.lIIIIllIII[60] = 0x17 ^ 0x2B;
        NBTEditor.lIIIIllIII[61] = 0x9E ^ 0xA3;
        NBTEditor.lIIIIllIII[62] = 0x67 ^ 0x59;
        NBTEditor.lIIIIllIII[63] = 0xF5 ^ 0x8C ^ (0x37 ^ 0x71);
        NBTEditor.lIIIIllIII[64] = 171 + 138 - 132 + 63 ^ 146 + 55 - 81 + 56;
        NBTEditor.lIIIIllIII[65] = 33 + 36 - -124 + 1 ^ 62 + 110 - 135 + 94;
        NBTEditor.lIIIIllIII[66] = 0x82 ^ 0xC0;
        NBTEditor.lIIIIllIII[67] = 0x79 ^ 0x42 ^ (0x3F ^ 0x47);
        NBTEditor.lIIIIllIII[68] = 3 ^ 0x39 ^ (0xD7 ^ 0xA9);
        NBTEditor.lIIIIllIII[69] = 0xEC ^ 0xC1 ^ (0x30 ^ 0x58);
        NBTEditor.lIIIIllIII[70] = 0x2F ^ 0x69;
        NBTEditor.lIIIIllIII[71] = 0x48 ^ 0xF;
        NBTEditor.lIIIIllIII[72] = 0x7B ^ 9 ^ (0xBD ^ 0x87);
        NBTEditor.lIIIIllIII[73] = 4 ^ 0x75 ^ (0x10 ^ 0x28);
        NBTEditor.lIIIIllIII[74] = 0xB2 ^ 0x94 ^ (0xD7 ^ 0xBB);
        NBTEditor.lIIIIllIII[75] = 0xE ^ 0x5E ^ (0x15 ^ 0xE);
        NBTEditor.lIIIIllIII[76] = 0xE2 ^ 0xAE;
        NBTEditor.lIIIIllIII[77] = 0xEC ^ 0xA1;
        NBTEditor.lIIIIllIII[78] = 0xC2 ^ 0x8C;
        NBTEditor.lIIIIllIII[79] = 0xC9 ^ 0x86;
        NBTEditor.lIIIIllIII[80] = 0x3B ^ 0x6B;
        NBTEditor.lIIIIllIII[81] = 0x2B ^ 4 ^ (0x63 ^ 0x1D);
        NBTEditor.lIIIIllIII[82] = 177 + 169 - 139 + 8 ^ 45 + 105 - 46 + 29;
        NBTEditor.lIIIIllIII[83] = 0x43 ^ 0x2D ^ (0xA4 ^ 0x99);
        NBTEditor.lIIIIllIII[84] = 31 + 178 - 170 + 180 ^ 23 + 0 - 0 + 120;
        NBTEditor.lIIIIllIII[85] = 0xEC ^ 0xB9;
        NBTEditor.lIIIIllIII[86] = 65 + 136 - 195 + 209 ^ 120 + 52 - 78 + 35;
        NBTEditor.lIIIIllIII[87] = 204 + 49 - 206 + 199 ^ 45 + 35 - -52 + 29;
        NBTEditor.lIIIIllIII[88] = 0x6B ^ 0x33;
        NBTEditor.lIIIIllIII[89] = 0x2F ^ 0x76;
        NBTEditor.lIIIIllIII[90] = 87 + 81 - 122 + 180 ^ 93 + 73 - 48 + 66;
        NBTEditor.lIIIIllIII[91] = 2 ^ 0x59;
        NBTEditor.lIIIIllIII[92] = 222 + 126 - 201 + 76 ^ 114 + 42 - 49 + 24;
        NBTEditor.lIIIIllIII[93] = 0xE4 ^ 0xB9;
        NBTEditor.lIIIIllIII[94] = 122 + 64 - 115 + 133 ^ 80 + 38 - 116 + 144;
        NBTEditor.lIIIIllIII[95] = 0xCA ^ 0xB3 ^ (0x59 ^ 0x7F);
        NBTEditor.lIIIIllIII[96] = 21 + 138 - -14 + 56 ^ 0 + 95 - 41 + 79;
        NBTEditor.lIIIIllIII[97] = 0x3C ^ 0x22 ^ 38 + 113 - 85 + 61;
        NBTEditor.lIIIIllIII[98] = 0x4E ^ 0x54 ^ (0x67 ^ 0x1F);
        NBTEditor.lIIIIllIII[99] = 0xEC ^ 0xC1 ^ (0x5C ^ 0x12);
        NBTEditor.lIIIIllIII[100] = 0x11 ^ 0x75;
        NBTEditor.lIIIIllIII[101] = 0xDD ^ 0xB8;
        NBTEditor.lIIIIllIII[102] = 120 + 72 - 134 + 140 ^ 109 + 90 - 162 + 123;
        NBTEditor.lIIIIllIII[103] = 0xDE ^ 0xB9;
        NBTEditor.lIIIIllIII[104] = 0xD7 ^ 0xBF;
        NBTEditor.lIIIIllIII[105] = 0xAD ^ 0xC4;
        NBTEditor.lIIIIllIII[106] = 5 ^ 0x6F;
        NBTEditor.lIIIIllIII[107] = 15 + 223 - 230 + 223 ^ 90 + 136 - 129 + 43;
        NBTEditor.lIIIIllIII[108] = 0x49 ^ 0x2A ^ (0x71 ^ 0x7E);
        NBTEditor.lIIIIllIII[109] = 0x55 ^ 0x38;
        NBTEditor.lIIIIllIII[110] = 3 ^ 0x1A ^ (0xC7 ^ 0xB0);
        NBTEditor.lIIIIllIII[111] = 0x2E ^ 0x6A ^ (0x68 ^ 0x43);
        NBTEditor.lIIIIllIII[112] = 236 + 17 - 40 + 26 ^ 131 + 100 - 139 + 67;
        NBTEditor.lIIIIllIII[113] = 0x3F ^ 0x4E;
        NBTEditor.lIIIIllIII[114] = 0x21 ^ 0x53;
        NBTEditor.lIIIIllIII[115] = 0x5F ^ 0x6F ^ (0x25 ^ 0x66);
        NBTEditor.lIIIIllIII[116] = 0x3B ^ 0x4F;
        NBTEditor.lIIIIllIII[117] = 6 ^ 0x2D ^ (0x35 ^ 0x6B);
        NBTEditor.lIIIIllIII[118] = 223 + 78 - 78 + 2 ^ 54 + 72 - 27 + 52;
        NBTEditor.lIIIIllIII[119] = 0xF9 ^ 0x8E;
        NBTEditor.lIIIIllIII[120] = 0x7C ^ 4;
        NBTEditor.lIIIIllIII[121] = 0xE8 ^ 0x91;
        NBTEditor.lIIIIllIII[122] = 0xEA ^ 0x90;
        NBTEditor.lIIIIllIII[123] = 0x19 ^ 0x39 ^ (0x34 ^ 0x6F);
        NBTEditor.lIIIIllIII[124] = 0xAE ^ 0xA6 ^ (0x5B ^ 0x2F);
        NBTEditor.lIIIIllIII[125] = 0x51 ^ 0x2C;
        NBTEditor.lIIIIllIII[126] = 0xB0 ^ 0xA4 ^ (0x32 ^ 0x58);
        NBTEditor.lIIIIllIII[127] = 18 + 105 - 65 + 69;
        NBTEditor.lIIIIllIII[128] = (0x6D ^ 0x5E) + (29 + 120 - 127 + 105) - (0xC1 ^ 0x9B) + (0x1F ^ 0x37);
        NBTEditor.lIIIIllIII[129] = (2 ^ 0x39) + (0xFF ^ 0xBE) - "  ".length() + (0x2B ^ 0x2C);
        NBTEditor.lIIIIllIII[130] = 126 + 45 - 105 + 64;
        NBTEditor.lIIIIllIII[131] = (0x2F ^ 0x6D) + (0x91 ^ 0x85) - (0x98 ^ 0x91) + (0x6B ^ 0x5D);
        NBTEditor.lIIIIllIII[132] = 51 + 71 - 115 + 125;
        NBTEditor.lIIIIllIII[133] = (0x3B ^ 0x1C) + (0x23 ^ 0x42) - (0xEC ^ 0x97) + (0xF9 ^ 0x81);
        NBTEditor.lIIIIllIII[134] = 129 + 115 - 145 + 35;
        NBTEditor.lIIIIllIII[135] = 54 + 78 - 46 + 49;
        NBTEditor.lIIIIllIII[136] = (0x36 ^ 0x30) + (0xA4 ^ 0xB8) - (0x90 ^ 0x9A) + (0x4E ^ 0x3E);
        NBTEditor.lIIIIllIII[137] = (0xC4 ^ 0x80) + (0x64 ^ 0x42) - (0xC ^ 0x58) + (0xF8 ^ 0x8B);
        NBTEditor.lIIIIllIII[138] = (0x4F ^ 0x71) + (0x5B ^ 0x5E) - -(0x29 ^ 0x1E) + (0x9D ^ 0x8D);
        NBTEditor.lIIIIllIII[139] = 16 + 130 - 29 + 22;
        NBTEditor.lIIIIllIII[140] = 11 + 33 - -11 + 85;
        NBTEditor.lIIIIllIII[141] = (0x5A ^ 0x65) + (4 ^ 0x25) - (0xE5 ^ 0xAB) + (0x56 ^ 0x2D);
        NBTEditor.lIIIIllIII[142] = (0x5E ^ 0x15) + (0xF3 ^ 0x90) - (0xE ^ 0x44) + (0xA1 ^ 0x8B);
        NBTEditor.lIIIIllIII[143] = (0x26 ^ 0x17) + (0xB ^ 0x4A) - -(0x3D ^ 0x3A) + (0x8A ^ 0x9C);
        NBTEditor.lIIIIllIII[144] = 137 + 137 - 240 + 110;
        NBTEditor.lIIIIllIII[145] = (0xED ^ 0xB5) + (0xDB ^ 0x8C) - (4 ^ 0x1A) + ((0x1E ^ 0x35) & ~(0x8E ^ 0xA5));
        NBTEditor.lIIIIllIII[146] = (0x8D ^ 0xA4) + (0x33 ^ 0x19) - "   ".length() + (0x7F ^ 0x3D);
        NBTEditor.lIIIIllIII[147] = 136 + 107 - 130 + 34;
        NBTEditor.lIIIIllIII[148] = 138 + 21 - 38 + 27;
        NBTEditor.lIIIIllIII[149] = 18 + 49 - -36 + 46;
        NBTEditor.lIIIIllIII[150] = 41 + 106 - 49 + 52;
        NBTEditor.lIIIIllIII[151] = 38 + 26 - 57 + 144;
        NBTEditor.lIIIIllIII[152] = ((0x3B ^ 0x14) & ~(0xA9 ^ 0x86)) + (0x51 ^ 0x75) - -(0x38 ^ 0x60) + (4 ^ 0x18);
        NBTEditor.lIIIIllIII[153] = (0x49 ^ 0x23) + (29 + 130 - 58 + 40) - (81 + 183 - 115 + 51) + (0x64 ^ 0xE);
        NBTEditor.lIIIIllIII[154] = 119 + 35 - 76 + 76;
        NBTEditor.lIIIIllIII[155] = 49 + 151 - 57 + 12;
        NBTEditor.lIIIIllIII[156] = 7 + 111 - -38 + 0;
        NBTEditor.lIIIIllIII[157] = 130 + 31 - 104 + 100;
        NBTEditor.lIIIIllIII[158] = (0x1C ^ 0x15) + (0xA1 ^ 0x8B) - -(0x84 ^ 0xA6) + (0xF2 ^ 0xBB);
        NBTEditor.lIIIIllIII[159] = 16 + 88 - 84 + 112 + (0xB8 ^ 0x96) - (24 + 50 - 44 + 125) + (96 + 24 - 31 + 47);
        NBTEditor.lIIIIllIII[160] = 117 + 50 - 93 + 86;
        NBTEditor.lIIIIllIII[161] = 55 + 95 - -4 + 7;
        NBTEditor.lIIIIllIII[162] = (0xC ^ 0x10) + (0x7E ^ 0xD) - (0x4A ^ 0x31) + (95 + 66 - 60 + 41);
        NBTEditor.lIIIIllIII[163] = 62 + 92 - 16 + 25;
        NBTEditor.lIIIIllIII[164] = (0x2D ^ 0x5B) + (85 + 134 - 198 + 128) - (120 + 153 - 248 + 181) + (0xE5 ^ 0x82);
        NBTEditor.lIIIIllIII[165] = 128 + 164 - 165 + 38;
        NBTEditor.lIIIIllIII[166] = (0x75 ^ 0x67) + (0xF1 ^ 0xAD) - -(0x49 ^ 0x5B) + (0x6B ^ 0x4D);
        NBTEditor.lIIIIllIII[167] = 155 + 100 - 136 + 39 + (58 + 108 - 147 + 122) - (69 + 157 - 219 + 152) + (0x77 ^ 0x6C);
        NBTEditor.lIIIIllIII[168] = (0x1A ^ 0x7B) + (0x6A ^ 0x77) - (0x68 ^ 0x3F) + (12 + 48 - -66 + 3);
        NBTEditor.lIIIIllIII[169] = (0xA6 ^ 0xAE) + (0x6E ^ 0x7D) - -(0x23 ^ 0xA) + (0xD1 ^ 0xB4);
        NBTEditor.lIIIIllIII[170] = (0x18 ^ 0x77) + (0x49 ^ 0x66) - (0x37 ^ 0) + (0xFB ^ 0xB8);
        NBTEditor.lIIIIllIII[171] = (0x3D ^ 0x5E) + (0xC9 ^ 0x8C) - (0x1A ^ 0x74) + (0xD4 ^ 0xA5);
        NBTEditor.lIIIIllIII[172] = 47 + 19 - -76 + 30;
        NBTEditor.lIIIIllIII[173] = 63 + 15 - -19 + 76;
        NBTEditor.lIIIIllIII[174] = (0x70 ^ 2) + (0x8A ^ 0xA7) - (15 + 38 - -13 + 82) + (148 + 130 - 147 + 32);
        NBTEditor.lIIIIllIII[175] = 99 + 157 - 154 + 73;
        NBTEditor.lIIIIllIII[176] = (0xA8 ^ 0xC0) + (0x32 ^ 0x12) - (0xAB ^ 0xA1) + (0x74 ^ 0x46);
        NBTEditor.lIIIIllIII[177] = (0x50 ^ 0x32) + (0x55 ^ 0x43) - (0x2B ^ 0x5A) + (17 + 91 - -19 + 43);
        NBTEditor.lIIIIllIII[178] = (0x77 ^ 0x79) + (0x3C ^ 0x4F) - (0xBC ^ 0xB3) + (0x4A ^ 0xA);
        NBTEditor.lIIIIllIII[179] = 102 + 105 - 147 + 119;
        NBTEditor.lIIIIllIII[180] = (0x6A ^ 0x28) + (0x7B ^ 0x58) - -(0x65 ^ 0x44) + (0x2C ^ 2);
        NBTEditor.lIIIIllIII[181] = (0x74 ^ 0x1E) + (0x3F ^ 0x20) - -(0x8D ^ 0xA5) + (0x9F ^ 0x9B);
        NBTEditor.lIIIIllIII[182] = 51 + 26 - 65 + 170;
        NBTEditor.lIIIIllIII[183] = 57 + 54 - -4 + 68;
        NBTEditor.lIIIIllIII[184] = 106 + 140 - 65 + 3;
        NBTEditor.lIIIIllIII[185] = 44 + 129 - 94 + 106;
        NBTEditor.lIIIIllIII[186] = (0x74 ^ 0x7B) + (0xF7 ^ 0xAE) - (0xA4 ^ 0x9F) + (93 + 34 - 61 + 75);
        NBTEditor.lIIIIllIII[187] = 52 + 17 - 56 + 147 + (0x27 ^ 0x40) - (0xC0 ^ 0xBE) + (0x81 ^ 0xB3);
        NBTEditor.lIIIIllIII[188] = 89 + 38 - 20 + 81;
        NBTEditor.lIIIIllIII[189] = 116 + 141 - 154 + 86;
        NBTEditor.lIIIIllIII[190] = 33 + 41 - 27 + 143;
        NBTEditor.lIIIIllIII[191] = 160 + 141 - 145 + 29 + (98 + 15 - 43 + 91) - (44 + 65 - 32 + 143) + (0xFB ^ 0xBA);
        NBTEditor.lIIIIllIII[192] = (0xC0 ^ 0xA2) + (46 + 134 - 23 + 19) - (0xD0 ^ 0x88) + (0x50 ^ 0x56);
        NBTEditor.lIIIIllIII[193] = 21 + 11 - 21 + 182;
        NBTEditor.lIIIIllIII[194] = 113 + 15 - 122 + 188;
        NBTEditor.lIIIIllIII[195] = 182 + 51 - 223 + 185;
        NBTEditor.lIIIIllIII[196] = 131 + 161 - 250 + 154;
        NBTEditor.lIIIIllIII[197] = 18 + 72 - 66 + 173;
        NBTEditor.lIIIIllIII[198] = 16 + 115 - 3 + 30 + (0x77 ^ 0x4F) - (7 ^ 0x50) + (0x80 ^ 0xC7);
        NBTEditor.lIIIIllIII[199] = 25 + 197 - 36 + 13;
        NBTEditor.lIIIIllIII[200] = (0x18 ^ 0x4E) + (94 + 13 - 91 + 121) - (29 + 58 - -95 + 13) + (146 + 156 - 273 + 143);
        NBTEditor.lIIIIllIII[201] = 151 + 176 - 154 + 28;
        NBTEditor.lIIIIllIII[202] = 112 + 17 - 22 + 43 + (92 + 124 - 186 + 114) - (3 + 33 - 34 + 231) + (80 + 140 - 206 + 127);
        NBTEditor.lIIIIllIII[203] = (0xB9 ^ 0xAF) + (0xD9 ^ 0xC3) - -" ".length() + (124 + 52 - 168 + 146);
        NBTEditor.lIIIIllIII[204] = 79 + 151 - 98 + 38 + (28 + 182 - 78 + 55) - (71 + 32 - 33 + 94) + (0xA0 ^ 0xAB);
        NBTEditor.lIIIIllIII[205] = (0x1B ^ 0x36) + (0x37 ^ 0x72) - -(0x33 ^ 0x21) + (0x2C ^ 0x65);
        NBTEditor.lIIIIllIII[206] = 13 + 39 - -24 + 130;
        NBTEditor.lIIIIllIII[207] = 32 + 9 - -83 + 30 + (0x10 ^ 0x4E) - (15 + 116 - 85 + 106) + (0x1D ^ 0x72);
        NBTEditor.lIIIIllIII[208] = 198 + 191 - 190 + 9;
        NBTEditor.lIIIIllIII[209] = (0x29 ^ 0x5E) + (98 + 88 - 28 + 8) - (133 + 90 - 24 + 9) + (4 + 1 - -61 + 66);
        NBTEditor.lIIIIllIII[210] = 31 + 40 - -1 + 112 + (187 + 55 - 142 + 97) - (0xFFFFEB77 & 0x15BC) + (126 + 15 - 105 + 101);
        NBTEditor.lIIIIllIII[211] = "   ".length() + (0xBD ^ 0x8F) - -(26 + 14 - 6 + 94) + (0x62 ^ 0x7C);
        NBTEditor.lIIIIllIII[212] = (0xAC ^ 0x8F) + (0x2A ^ 0x40) - (0x8E ^ 0xA6) + (0x3D ^ 0x52);
        NBTEditor.lIIIIllIII[213] = 210 + 212 - 403 + 194;
        NBTEditor.lIIIIllIII[214] = 82 + 64 - 140 + 208;
        NBTEditor.lIIIIllIII[215] = 129 + 50 - 112 + 72 + (132 + 198 - 268 + 147) - (123 + 129 - 172 + 53) + ((0x9B ^ 0xB8) & ~(0x1F ^ 0x3C));
        NBTEditor.lIIIIllIII[216] = 136 + 27 - 125 + 109 + (99 + 58 - 31 + 26) - (0xFFFF8BBC & 0x755B) + (29 + 149 - 85 + 104);
        NBTEditor.lIIIIllIII[217] = 61 + 113 - 121 + 128 + (0xB5 ^ 0xBD) - (0x16 ^ 0x39) + (0x89 ^ 0xC2);
        NBTEditor.lIIIIllIII[218] = 130 + 52 - 167 + 203;
        NBTEditor.lIIIIllIII[219] = 3 + 9 - -101 + 47 + (0x57 ^ 0x3F) - (145 + 130 - 174 + 89) + (111 + 36 - 37 + 35);
        NBTEditor.lIIIIllIII[220] = 149 + 92 - 117 + 33 + (128 + 134 - 147 + 92) - (0xFFFFBF3D & 0x41FE) + (58 + 103 - -2 + 9);
        NBTEditor.lIIIIllIII[221] = 47 + 189 - 157 + 142;
        NBTEditor.lIIIIllIII[222] = 131 + 44 - 102 + 149;
        NBTEditor.lIIIIllIII[223] = 118 + 191 - 185 + 99;
        NBTEditor.lIIIIllIII[224] = 6 + 49 - -72 + 97;
        NBTEditor.lIIIIllIII[225] = 152 + 181 - 277 + 169;
        NBTEditor.lIIIIllIII[226] = 180 + 177 - 148 + 17;
        NBTEditor.lIIIIllIII[227] = (0xB4 ^ 0x95) + (0x7C ^ 0x24) - -(0x6E ^ 0x56) + (0x97 ^ 0xA5);
        NBTEditor.lIIIIllIII[228] = 130 + 7 - -20 + 3 + (0x15 ^ 0x71) - (25 + 99 - 90 + 215) + (127 + 61 - 121 + 150);
        NBTEditor.lIIIIllIII[229] = 90 + 168 - 50 + 21;
        NBTEditor.lIIIIllIII[230] = 34 + 36 - -83 + 30 + (0xA8 ^ 0xBB) - -(0x90 ^ 0x9F) + (0x91 ^ 0x9C);
        NBTEditor.lIIIIllIII[231] = (0xAF ^ 0xB9) + (0x67 ^ 0x15) - (0x22 ^ 0x27) + (0x47 ^ 0x23);
        NBTEditor.lIIIIllIII[232] = 67 + 81 - -47 + 37;
        NBTEditor.lIIIIllIII[233] = 103 + 212 - 246 + 164;
        NBTEditor.lIIIIllIII[234] = 128 + 189 - 140 + 17 + (90 + 120 - 181 + 131) - (154 + 94 - 111 + 30) + (0x7B ^ 0x54);
        NBTEditor.lIIIIllIII[235] = (0xAD ^ 0xA7) + (189 + 166 - 322 + 176) - (18 + 88 - 11 + 65) + (84 + 133 - 106 + 65);
        NBTEditor.lIIIIllIII[236] = 82 + 170 - 102 + 21 + (0xF ^ 9) - (0x17 ^ 0x29) + (0x4A ^ 0x33);
        NBTEditor.lIIIIllIII[237] = 169 + 45 - 156 + 179;
        NBTEditor.lIIIIllIII[238] = (0x17 ^ 0xF) + (90 + 19 - 47 + 73) - (0x4D ^ 0x5E) + (0xC9 ^ 0xAB);
        NBTEditor.lIIIIllIII[239] = 14 + 69 - 10 + 166;
        NBTEditor.lIIIIllIII[240] = 184 + 67 - 147 + 136;
        NBTEditor.lIIIIllIII[241] = 195 + 67 - 191 + 170;
        NBTEditor.lIIIIllIII[242] = 140 + 146 - 204 + 160;
        NBTEditor.lIIIIllIII[243] = "   ".length() + (115 + 10 - 21 + 40) - -(0x22 ^ 0x3A) + (0x14 ^ 0x5C);
        NBTEditor.lIIIIllIII[244] = 228 + 107 - 247 + 156;
        NBTEditor.lIIIIllIII[245] = 71 + 14 - -74 + 37 + (61 + 69 - 41 + 49) - (0x2E ^ 0x46) + (0x83 ^ 0x8C);
        NBTEditor.lIIIIllIII[246] = 159 + 147 - 279 + 219;
        NBTEditor.lIIIIllIII[247] = (0x2C ^ 0x25) + (0xDD ^ 0xB0) - -(0x26 ^ 0x1F) + (0x8A ^ 0xC2);
        NBTEditor.lIIIIllIII[248] = 246 + 241 - 401 + 162;
        NBTEditor.lIIIIllIII[249] = 235 + 94 - 172 + 79 + (0x67 ^ 0x5C) - (1 ^ 0x65) + (0x46 ^ 0x70);
        NBTEditor.lIIIIllIII[250] = 36 + 22 - -93 + 99;
        NBTEditor.lIIIIllIII[251] = 169 + 34 - 131 + 179;
        NBTEditor.lIIIIllIII[252] = 160 + 208 - 227 + 111;
        NBTEditor.lIIIIllIII[253] = (0x4A ^ 2) + (0x68 ^ 0x2E) - -(0x96 ^ 0xB1) + (0x31 ^ 0x79);
        NBTEditor.lIIIIllIII[254] = 33 + 27 - -34 + 78 + (0x59 ^ 0x18) - (0x39 ^ 0x50) + (0xE4 ^ 0x9E);
        NBTEditor.lIIIIllIII[255] = (2 ^ 0x64) + (111 + 110 - 205 + 111) - (0x46 ^ 0x5A) + (0xA9 ^ 0x9F);
        NBTEditor.lIIIIllIII[256] = -(0xFFFFF6FA & 0x6DFF) & (0xFFFFF7FF & 0x6DF9);
        NBTEditor.lIIIIllIII[257] = -(0xFFFFD9FF & 0x66BD) & (0xFFFFEDFF & 0x53BD);
        NBTEditor.lIIIIllIII[258] = 0xFFFFA752 & 0x59AF;
        NBTEditor.lIIIIllIII[259] = 0xFFFFB377 & 0x4D8B;
        NBTEditor.lIIIIllIII[260] = -(0xFFFFFEFF & 0xF63) & (0xFFFFAF67 & 0x5FFE);
        NBTEditor.lIIIIllIII[261] = -(0xFFFF9E33 & 0x6FFF) & (0xFFFF9F7F & 0x6FB7);
        NBTEditor.lIIIIllIII[262] = -(0xFFFFF67A & 0x6BA7) & (0xFFFFE3BF & 0x7F67);
        NBTEditor.lIIIIllIII[263] = -(0xFFFFFF79 & 0x7EFF) & (0xFFFFFF7F & Short.MAX_VALUE);
        NBTEditor.lIIIIllIII[264] = 0xFFFFC93B & 0x37CC;
        NBTEditor.lIIIIllIII[265] = -(0xFFFFEFA7 & 0x56FD) & (0xFFFFDFEF & 0x67BD);
        NBTEditor.lIIIIllIII[266] = -(0xFFFFBF42 & 0x76FF) & (0xFFFFBFCB & 0x777F);
        NBTEditor.lIIIIllIII[267] = -(0xFFFFFBE5 & 0x4CBF) & (0xFFFFE9BF & 0x5FEF);
        NBTEditor.lIIIIllIII[268] = -(0xFFFFF7DF & 0x2C71) & (0xFFFFAFFC & 0x755F);
        NBTEditor.lIIIIllIII[269] = 0xFFFFBD2F & 0x43DD;
        NBTEditor.lIIIIllIII[270] = -(0xFFFFDFF7 & 0x64D9) & (0xFFFFE7DE & 0x5DFF);
        NBTEditor.lIIIIllIII[271] = 0xFFFF8B0F & 0x75FF;
        NBTEditor.lIIIIllIII[272] = 0xFFFFA170 & 0x5F9F;
        NBTEditor.lIIIIllIII[273] = 0xFFFFED57 & 0x13B9;
        NBTEditor.lIIIIllIII[274] = -(0xFFFFFE29 & 0x53D7) & (0xFFFFD7BF & 0x7B52);
        NBTEditor.lIIIIllIII[275] = -(0xFFFFD88D & 0x6FFF) & (0xFFFFEFFF & 0x599F);
        NBTEditor.lIIIIllIII[276] = -(0xFFFFDFEF & 0x62F3) & (0xFFFFDBF7 & 0x67FE);
        NBTEditor.lIIIIllIII[277] = 0xFFFFED5D & 0x13B7;
        NBTEditor.lIIIIllIII[278] = -(0xFFFFFEA6 & 0x737B) & (0xFFFFFB3F & 0x77F7);
        NBTEditor.lIIIIllIII[279] = -(0xFFFFBCEB & 0x5FFD) & (0xFFFFFFFF & 0x1DFF);
        NBTEditor.lIIIIllIII[280] = -(0xFFFFEEB2 & 0x7FEF) & (0xFFFFEFF9 & 0x7FBF);
    }

    private static Object getTags(Object object) {
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        try {
            if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[104]]).isInstance(object) ? 1 : 0)) {
                Map map = (Map)NBTCompoundMap.get(object);
                Iterator iterator = map.keySet().iterator();
                while (NBTEditor.llIlIIlIlIl(iterator.hasNext() ? 1 : 0)) {
                    String string = (String)iterator.next();
                    Object v = map.get(string);
                    if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[105]]).isInstance(v) ? 1 : 0)) {
                        "".length();
                        if ((0x71 ^ 0x75) == (0x3E ^ 0x3A)) continue;
                        return null;
                    }
                    hashMap.put(string, NBTEditor.getTag(v, new Object[lIIIIllIII[0]]));
                    "".length();
                    "".length();
                    if ("  ".length() != 0) continue;
                    return null;
                }
                "".length();
                if ((0x55 ^ 0x50) <= 0) {
                    return null;
                }
            } else if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[106]]).isInstance(object) ? 1 : 0)) {
                List list = (List)NBTListData.get(object);
                int n = lIIIIllIII[0];
                while (NBTEditor.llIlIlIIIll(n, list.size())) {
                    Object e = list.get(n);
                    if (NBTEditor.llIlIIlIlIl(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[107]]).isInstance(e) ? 1 : 0)) {
                        "".length();
                        if ("   ".length() != "   ".length()) {
                            return null;
                        }
                    } else {
                        hashMap.put(n, NBTEditor.getTag(e, new Object[lIIIIllIII[0]]));
                        "".length();
                    }
                    ++n;
                    "".length();
                    if (((107 + 104 - 107 + 28 ^ 138 + 23 - 100 + 113) & (149 + 166 - 204 + 58 ^ 84 + 80 - 93 + 60 ^ -" ".length())) <= ((0x1D ^ 0x25 ^ (3 ^ 0x7E)) & (0x7A ^ 0x2E ^ (0x85 ^ 0x94) ^ -" ".length()))) continue;
                    return null;
                }
                "".length();
                if (((0x89 ^ 0xB5 ^ (0x63 ^ 0x17)) & (0x7E ^ 0x5E ^ (0x54 ^ 0x3C) ^ -" ".length())) != 0) {
                    return null;
                }
            } else {
                return NBTEditor.getNBTVar(object);
            }
            return hashMap;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return hashMap;
        }
    }

    public static final byte getByte(Object object, Object ... objectArray) {
        byte by;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if ("   ".length() > "   ".length()) {
                return (byte)((0x45 ^ 0x6A) & ~(0xE9 ^ 0xC6));
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if ("   ".length() >= (0xA6 ^ 0xB9 ^ (0xB9 ^ 0xA2))) {
                return (byte)((131 + 58 - 105 + 57 ^ 140 + 81 - 93 + 27) & (116 + 5 - 91 + 101 ^ 76 + 39 - 64 + 98 ^ -" ".length()));
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if (-(0x98 ^ 0x9C) > 0) {
                return (byte)((9 ^ 0x20) & ~(0x46 ^ 0x6F));
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[74]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof Byte)) {
            by = (Byte)object2;
            "".length();
            if ((0x8A ^ 0x8E) <= "   ".length()) {
                return (byte)((0xF4 ^ 0xA1) & ~(0x96 ^ 0xC3));
            }
        } else {
            by = lIIIIllIII[0];
        }
        return by;
    }

    public static final int[] getIntArray(Object object, Object ... objectArray) {
        int[] nArray;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if ((0x10 ^ 0x14) < " ".length()) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if (" ".length() < -" ".length()) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if ("   ".length() >= (4 ^ 0x6B ^ (0x3C ^ 0x57))) {
                return null;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[76]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof int[])) {
            nArray = (int[])object2;
            "".length();
            if ((0xEC ^ 0x94 ^ (0x7C ^ 1)) <= 0) {
                return null;
            }
        } else {
            nArray = null;
        }
        return nArray;
    }

    public static final Object getItemTag(ItemStack itemStack, Object ... objectArray) {
        if (NBTEditor.llIlIIlIllI(itemStack)) {
            return null;
        }
        try {
            Object object = null;
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = itemStack;
            object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[12]]).invoke(null, objectArray2);
            Object object2 = null;
            if (NBTEditor.llIlIIlIlIl(NBTEditor.getMethod(lIlllIlll[lIIIIllIII[13]]).invoke(object, new Object[lIIIIllIII[0]]).equals(lIIIIllIII[1]) ? 1 : 0)) {
                object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[14]]).invoke(object, new Object[lIIIIllIII[0]]);
                "".length();
                if (((0x5C ^ 0x47 ^ (0xA4 ^ 0xA8)) & (0x60 ^ 0x71 ^ (0xC6 ^ 0xC0) ^ -" ".length())) != 0) {
                    return null;
                }
            } else {
                object2 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[15]]).newInstance();
            }
            return NBTEditor.getTag(object2, objectArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final ItemStack getHead(String string) {
        Material material = Material.getMaterial((String)lIlllIlll[lIIIIllIII[2]]);
        if (NBTEditor.llIlIIlIllI(material)) {
            material = Material.getMaterial((String)lIlllIlll[lIIIIllIII[3]]);
        }
        ItemStack itemStack = new ItemStack(material, lIIIIllIII[1], lIIIIllIII[3]);
        if (!NBTEditor.llIlIIlIlll(string) || NBTEditor.llIlIIlIlIl(string.isEmpty() ? 1 : 0)) {
            return itemStack;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        GameProfile gameProfile = new GameProfile(UUID.randomUUID(), null);
        Object[] objectArray = new Object[lIIIIllIII[1]];
        objectArray[NBTEditor.lIIIIllIII[0]] = string;
        byte[] byArray = org.apache.commons.codec.binary.Base64.encodeBase64((byte[])String.format(lIlllIlll[lIIIIllIII[4]], objectArray).getBytes());
        gameProfile.getProperties().put((Object)lIlllIlll[lIIIIllIII[5]], (Object)new Property(lIlllIlll[lIIIIllIII[6]], new String(byArray)));
        "".length();
        Field field = null;
        try {
            field = itemMeta.getClass().getDeclaredField(lIlllIlll[lIIIIllIII[7]]);
        }
        catch (NoSuchFieldException | SecurityException exception) {
            exception.printStackTrace();
        }
        "".length();
        if (((89 + 113 - 80 + 75 ^ 76 + 102 - 136 + 153) & (96 + 42 - 67 + 97 ^ 147 + 46 - 55 + 36 ^ -" ".length())) != 0) {
            return null;
        }
        field.setAccessible(lIIIIllIII[1]);
        try {
            field.set(itemMeta, gameProfile);
        }
        catch (IllegalAccessException | IllegalArgumentException exception) {
            exception.printStackTrace();
        }
        "".length();
        if (((0x92 ^ 0xC0) & ~(0x57 ^ 5)) >= (0xBF ^ 0xBB)) {
            return null;
        }
        itemStack.setItemMeta(itemMeta);
        "".length();
        return itemStack;
    }

    public static final NBTCompound getItemNBTTag(ItemStack itemStack, Object ... objectArray) {
        if (NBTEditor.llIlIIlIllI(itemStack)) {
            return null;
        }
        try {
            Object object = null;
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = itemStack;
            object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[16]]).invoke(null, objectArray2);
            Object object2 = null;
            if (NBTEditor.llIlIIlIlIl(NBTEditor.getMethod(lIlllIlll[lIIIIllIII[17]]).invoke(object, new Object[lIIIIllIII[0]]).equals(lIIIIllIII[1]) ? 1 : 0)) {
                object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[18]]).invoke(object, new Object[lIIIIllIII[0]]);
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                object2 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[19]]).newInstance();
                Object[] objectArray3 = new Object[lIIIIllIII[1]];
                objectArray3[NBTEditor.lIIIIllIII[0]] = itemStack.getAmount();
                Object obj = NBTEditor.getConstructor(NBTEditor.getNBTTag(Integer.class)).newInstance(objectArray3);
                Object[] objectArray4 = new Object[lIIIIllIII[2]];
                objectArray4[NBTEditor.lIIIIllIII[0]] = lIlllIlll[lIIIIllIII[21]];
                objectArray4[NBTEditor.lIIIIllIII[1]] = obj;
                NBTEditor.getMethod(lIlllIlll[lIIIIllIII[20]]).invoke(object2, objectArray4);
                "".length();
                Object[] objectArray5 = new Object[lIIIIllIII[1]];
                objectArray5[NBTEditor.lIIIIllIII[0]] = itemStack.getType().name().toLowerCase();
                Object obj2 = NBTEditor.getConstructor(NBTEditor.getNBTTag(String.class)).newInstance(objectArray5);
                Object[] objectArray6 = new Object[lIIIIllIII[2]];
                objectArray6[NBTEditor.lIIIIllIII[0]] = lIlllIlll[lIIIIllIII[23]];
                objectArray6[NBTEditor.lIIIIllIII[1]] = obj2;
                NBTEditor.getMethod(lIlllIlll[lIIIIllIII[22]]).invoke(object2, objectArray6);
                "".length();
            }
            return NBTEditor.getNBTTag(object2, objectArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static Object getNBTVar(Object object) {
        if (NBTEditor.llIlIIlIllI(object)) {
            return null;
        }
        Class<?> clazz = object.getClass();
        try {
            if (NBTEditor.llIlIIlIlIl(NBTTagFieldCache.containsKey(clazz) ? 1 : 0)) {
                return NBTTagFieldCache.get(clazz).get(object);
            }
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if ("  ".length() == 0) {
            return null;
        }
        return null;
    }

    public static final void setSkullTexture(Block block, String string) {
        GameProfile gameProfile = new GameProfile(UUID.randomUUID(), null);
        Object[] objectArray = new Object[lIIIIllIII[1]];
        objectArray[NBTEditor.lIIIIllIII[0]] = string;
        gameProfile.getProperties().put((Object)lIlllIlll[lIIIIllIII[62]], (Object)new Property(lIlllIlll[lIIIIllIII[63]], new String(org.apache.commons.codec.binary.Base64.encodeBase64((byte[])String.format(lIlllIlll[lIIIIllIII[64]], objectArray).getBytes()))));
        "".length();
        try {
            Location location = block.getLocation();
            Object[] objectArray2 = new Object[lIIIIllIII[3]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = location.getBlockX();
            objectArray2[NBTEditor.lIIIIllIII[1]] = location.getBlockY();
            objectArray2[NBTEditor.lIIIIllIII[2]] = location.getBlockZ();
            Object obj = NBTEditor.getConstructor(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[65]])).newInstance(objectArray2);
            Object object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[66]]).invoke(location.getWorld(), new Object[lIIIIllIII[0]]);
            Object[] objectArray3 = new Object[lIIIIllIII[1]];
            objectArray3[NBTEditor.lIIIIllIII[0]] = obj;
            Object object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[67]]).invoke(object, objectArray3);
            Object[] objectArray4 = new Object[lIIIIllIII[1]];
            objectArray4[NBTEditor.lIIIIllIII[0]] = gameProfile;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[68]]).invoke(object2, objectArray4);
            "".length();
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (-(0x44 ^ 6 ^ (0xE0 ^ 0xA7)) >= 0) {
            return;
        }
    }

    static {
        block29: {
            block36: {
                block35: {
                    block30: {
                        block33: {
                            block32: {
                                block31: {
                                    NBTEditor.llIlIIlIlII();
                                    NBTEditor.llIIIIllIll();
                                    VERSION = Bukkit.getServer().getClass().getPackage().getName().split(lIlllIlll[lIIIIllIII[108]])[lIIIIllIII[3]];
                                    classCache = new HashMap();
                                    try {
                                        classCache.put(lIlllIlll[lIIIIllIII[109]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[110]]).append(VERSION).append(lIlllIlll[lIIIIllIII[111]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[112]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[113]]).append(VERSION).append(lIlllIlll[lIIIIllIII[114]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[115]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[116]]).append(VERSION).append(lIlllIlll[lIIIIllIII[117]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[118]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[119]]).append(VERSION).append(lIlllIlll[lIIIIllIII[120]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[121]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[122]]).append(VERSION).append(lIlllIlll[lIIIIllIII[123]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[124]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[125]]).append(VERSION).append(lIlllIlll[lIIIIllIII[126]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[127]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[128]]).append(VERSION).append(lIlllIlll[lIIIIllIII[129]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[130]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[131]]).append(VERSION).append(lIlllIlll[lIIIIllIII[132]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[133]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[134]]).append(VERSION).append(lIlllIlll[lIIIIllIII[135]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[136]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[137]]).append(VERSION).append(lIlllIlll[lIIIIllIII[138]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[139]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[140]]).append(VERSION).append(lIlllIlll[lIIIIllIII[141]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[142]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[143]]).append(VERSION).append(lIlllIlll[lIIIIllIII[144]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[145]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[146]]).append(VERSION).append(lIlllIlll[lIIIIllIII[147]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[148]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[149]]).append(VERSION).append(lIlllIlll[lIIIIllIII[150]]))));
                                        "".length();
                                        classCache.put(lIlllIlll[lIIIIllIII[151]], Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[152]]).append(VERSION).append(lIlllIlll[lIIIIllIII[153]]))));
                                        "".length();
                                        "".length();
                                    }
                                    catch (ClassNotFoundException classNotFoundException) {
                                        classNotFoundException.printStackTrace();
                                    }
                                    if (" ".length() < "   ".length()) break block31;
                                    break block29;
                                }
                                NBTClasses = new HashMap();
                                try {
                                    NBTClasses.put(Byte.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[154]]).append(VERSION).append(lIlllIlll[lIIIIllIII[155]]))));
                                    "".length();
                                    NBTClasses.put(String.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[156]]).append(VERSION).append(lIlllIlll[lIIIIllIII[157]]))));
                                    "".length();
                                    NBTClasses.put(Double.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[158]]).append(VERSION).append(lIlllIlll[lIIIIllIII[159]]))));
                                    "".length();
                                    NBTClasses.put(Integer.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[160]]).append(VERSION).append(lIlllIlll[lIIIIllIII[161]]))));
                                    "".length();
                                    NBTClasses.put(Long.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[162]]).append(VERSION).append(lIlllIlll[lIIIIllIII[163]]))));
                                    "".length();
                                    NBTClasses.put(Short.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[164]]).append(VERSION).append(lIlllIlll[lIIIIllIII[165]]))));
                                    "".length();
                                    NBTClasses.put(Float.class, Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[166]]).append(VERSION).append(lIlllIlll[lIIIIllIII[167]]))));
                                    "".length();
                                    NBTClasses.put(Class.forName(lIlllIlll[lIIIIllIII[168]]), Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[169]]).append(VERSION).append(lIlllIlll[lIIIIllIII[170]]))));
                                    "".length();
                                    NBTClasses.put(Class.forName(lIlllIlll[lIIIIllIII[171]]), Class.forName(String.valueOf(new StringBuilder().append(lIlllIlll[lIIIIllIII[172]]).append(VERSION).append(lIlllIlll[lIIIIllIII[173]]))));
                                    "".length();
                                    "".length();
                                }
                                catch (ClassNotFoundException classNotFoundException) {
                                    classNotFoundException.printStackTrace();
                                }
                                if (null == null) break block32;
                                break block29;
                            }
                            methodCache = new HashMap<String, Method>();
                            try {
                                Class[] classArray = new Class[lIIIIllIII[1]];
                                classArray[NBTEditor.lIIIIllIII[0]] = String.class;
                                methodCache.put(lIlllIlll[lIIIIllIII[174]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[175]]).getMethod(lIlllIlll[lIIIIllIII[176]], classArray));
                                "".length();
                                Class[] classArray2 = new Class[lIIIIllIII[2]];
                                classArray2[NBTEditor.lIIIIllIII[0]] = String.class;
                                classArray2[NBTEditor.lIIIIllIII[1]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[180]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[177]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[178]]).getMethod(lIlllIlll[lIIIIllIII[179]], classArray2));
                                "".length();
                                Class[] classArray3 = new Class[lIIIIllIII[1]];
                                classArray3[NBTEditor.lIIIIllIII[0]] = String.class;
                                methodCache.put(lIlllIlll[lIIIIllIII[181]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[182]]).getMethod(lIlllIlll[lIIIIllIII[183]], classArray3));
                                "".length();
                                Class[] classArray4 = new Class[lIIIIllIII[2]];
                                classArray4[NBTEditor.lIIIIllIII[0]] = Integer.TYPE;
                                classArray4[NBTEditor.lIIIIllIII[1]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[187]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[184]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[185]]).getMethod(lIlllIlll[lIIIIllIII[186]], classArray4));
                                "".length();
                                if (NBTEditor.llIlIIlIlIl(VERSION.contains(lIlllIlll[lIIIIllIII[188]]) ? 1 : 0)) {
                                    methodCache.put(lIlllIlll[lIIIIllIII[189]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[190]]).getMethod(lIlllIlll[lIIIIllIII[191]], new Class[lIIIIllIII[0]]));
                                    "".length();
                                    Class[] classArray5 = new Class[lIIIIllIII[2]];
                                    classArray5[NBTEditor.lIIIIllIII[0]] = Integer.TYPE;
                                    classArray5[NBTEditor.lIIIIllIII[1]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[195]]);
                                    methodCache.put(lIlllIlll[lIIIIllIII[192]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[193]]).getMethod(lIlllIlll[lIIIIllIII[194]], classArray5));
                                    "".length();
                                    "".length();
                                    if (-"   ".length() >= 0) {
                                        break block29;
                                    }
                                } else {
                                    Class[] classArray6 = new Class[lIIIIllIII[1]];
                                    classArray6[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[199]]);
                                    methodCache.put(lIlllIlll[lIIIIllIII[196]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[197]]).getMethod(lIlllIlll[lIIIIllIII[198]], classArray6));
                                    "".length();
                                }
                                if (NBTEditor.llIlIIlIlIl(VERSION.contains(lIlllIlll[lIIIIllIII[200]]) ? 1 : 0)) {
                                    Class[] classArray7 = new Class[lIIIIllIII[1]];
                                    classArray7[NBTEditor.lIIIIllIII[0]] = Integer.TYPE;
                                    methodCache.put(lIlllIlll[lIIIIllIII[201]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[202]]).getMethod(lIlllIlll[lIIIIllIII[203]], classArray7));
                                    "".length();
                                    "".length();
                                    if (null != null) {
                                        break block29;
                                    }
                                } else {
                                    Class[] classArray8 = new Class[lIIIIllIII[1]];
                                    classArray8[NBTEditor.lIIIIllIII[0]] = Integer.TYPE;
                                    methodCache.put(lIlllIlll[lIIIIllIII[204]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[205]]).getMethod(lIlllIlll[lIIIIllIII[206]], classArray8));
                                    "".length();
                                }
                                Class[] classArray9 = new Class[lIIIIllIII[1]];
                                classArray9[NBTEditor.lIIIIllIII[0]] = String.class;
                                methodCache.put(lIlllIlll[lIIIIllIII[207]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[208]]).getMethod(lIlllIlll[lIIIIllIII[209]], classArray9));
                                "".length();
                                methodCache.put(lIlllIlll[lIIIIllIII[210]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[211]]).getMethod(lIlllIlll[lIIIIllIII[212]], new Class[lIIIIllIII[0]]));
                                "".length();
                                methodCache.put(lIlllIlll[lIIIIllIII[213]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[214]]).getMethod(lIlllIlll[lIIIIllIII[215]], new Class[lIIIIllIII[0]]));
                                "".length();
                                Class[] classArray10 = new Class[lIIIIllIII[1]];
                                classArray10[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[219]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[216]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[217]]).getMethod(lIlllIlll[lIIIIllIII[218]], classArray10));
                                "".length();
                                Class[] classArray11 = new Class[lIIIIllIII[1]];
                                classArray11[NBTEditor.lIIIIllIII[0]] = ItemStack.class;
                                methodCache.put(lIlllIlll[lIIIIllIII[220]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[221]]).getMethod(lIlllIlll[lIIIIllIII[222]], classArray11));
                                "".length();
                                Class[] classArray12 = new Class[lIIIIllIII[1]];
                                classArray12[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[226]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[223]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[224]]).getMethod(lIlllIlll[lIIIIllIII[225]], classArray12));
                                "".length();
                                methodCache.put(lIlllIlll[lIIIIllIII[227]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[228]]).getMethod(lIlllIlll[lIIIIllIII[229]], new Class[lIIIIllIII[0]]));
                                "".length();
                                Class[] classArray13 = new Class[lIIIIllIII[1]];
                                classArray13[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[233]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[230]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[231]]).getMethod(lIlllIlll[lIIIIllIII[232]], classArray13));
                                "".length();
                                Class[] classArray14 = new Class[lIIIIllIII[1]];
                                classArray14[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[237]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[234]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[235]]).getMethod(lIlllIlll[lIIIIllIII[236]], classArray14));
                                "".length();
                                if (!NBTEditor.llIlIIlllII(VERSION.contains(lIlllIlll[lIIIIllIII[238]]) ? 1 : 0) || !NBTEditor.llIlIIlllII(VERSION.contains(lIlllIlll[lIIIIllIII[239]]) ? 1 : 0) || NBTEditor.llIlIIlIlIl(VERSION.contains(lIlllIlll[lIIIIllIII[240]]) ? 1 : 0)) {
                                    Class[] classArray15 = new Class[lIIIIllIII[1]];
                                    classArray15[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[244]]);
                                    methodCache.put(lIlllIlll[lIIIIllIII[241]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[242]]).getMethod(lIlllIlll[lIIIIllIII[243]], classArray15));
                                    "".length();
                                    "".length();
                                    if ("   ".length() < -" ".length()) {
                                        break block29;
                                    }
                                } else {
                                    Class[] classArray16 = new Class[lIIIIllIII[1]];
                                    classArray16[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[248]]);
                                    methodCache.put(lIlllIlll[lIIIIllIII[245]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[246]]).getMethod(lIlllIlll[lIIIIllIII[247]], classArray16));
                                    "".length();
                                }
                                Class[] classArray17 = new Class[lIIIIllIII[1]];
                                classArray17[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[252]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[249]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[250]]).getMethod(lIlllIlll[lIIIIllIII[251]], classArray17));
                                "".length();
                                methodCache.put(lIlllIlll[lIIIIllIII[253]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[254]]).getMethod(lIlllIlll[lIIIIllIII[255]], new Class[lIIIIllIII[0]]));
                                "".length();
                                Class[] classArray18 = new Class[lIIIIllIII[1]];
                                classArray18[NBTEditor.lIIIIllIII[0]] = GameProfile.class;
                                methodCache.put(lIlllIlll[lIIIIllIII[256]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[257]]).getMethod(lIlllIlll[lIIIIllIII[258]], classArray18));
                                "".length();
                                "".length();
                            }
                            catch (Exception exception) {
                                exception.printStackTrace();
                            }
                            if ("   ".length() > "  ".length()) break block33;
                            break block29;
                        }
                        try {
                            Class[] classArray = new Class[lIIIIllIII[1]];
                            classArray[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[262]]);
                            methodCache.put(lIlllIlll[lIIIIllIII[259]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[260]]).getMethod(lIlllIlll[lIIIIllIII[261]], classArray));
                            "".length();
                            "".length();
                        }
                        catch (NoSuchMethodException noSuchMethodException) {
                            try {
                                Class[] classArray = new Class[lIIIIllIII[1]];
                                classArray[NBTEditor.lIIIIllIII[0]] = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[266]]);
                                methodCache.put(lIlllIlll[lIIIIllIII[263]], NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[264]]).getMethod(lIlllIlll[lIIIIllIII[265]], classArray));
                                "".length();
                                "".length();
                            }
                            catch (Exception exception) {
                                exception.printStackTrace();
                            }
                            if (((0x5A ^ 5) & ~(0xC3 ^ 0x9C)) > 0) {
                                break block29;
                            }
                            "".length();
                            if ("  ".length() != 0) break block30;
                            break block29;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                        }
                        if ("   ".length() >= 0) break block30;
                        break block29;
                    }
                    constructorCache = new HashMap();
                    try {
                        Class[] classArray = new Class[lIIIIllIII[1]];
                        classArray[NBTEditor.lIIIIllIII[0]] = Byte.TYPE;
                        constructorCache.put(NBTEditor.getNBTTag(Byte.class), NBTEditor.getNBTTag(Byte.class).getConstructor(classArray));
                        "".length();
                        Class[] classArray19 = new Class[lIIIIllIII[1]];
                        classArray19[NBTEditor.lIIIIllIII[0]] = String.class;
                        constructorCache.put(NBTEditor.getNBTTag(String.class), NBTEditor.getNBTTag(String.class).getConstructor(classArray19));
                        "".length();
                        Class[] classArray20 = new Class[lIIIIllIII[1]];
                        classArray20[NBTEditor.lIIIIllIII[0]] = Double.TYPE;
                        constructorCache.put(NBTEditor.getNBTTag(Double.class), NBTEditor.getNBTTag(Double.class).getConstructor(classArray20));
                        "".length();
                        Class[] classArray21 = new Class[lIIIIllIII[1]];
                        classArray21[NBTEditor.lIIIIllIII[0]] = Integer.TYPE;
                        constructorCache.put(NBTEditor.getNBTTag(Integer.class), NBTEditor.getNBTTag(Integer.class).getConstructor(classArray21));
                        "".length();
                        Class[] classArray22 = new Class[lIIIIllIII[1]];
                        classArray22[NBTEditor.lIIIIllIII[0]] = Long.TYPE;
                        constructorCache.put(NBTEditor.getNBTTag(Long.class), NBTEditor.getNBTTag(Long.class).getConstructor(classArray22));
                        "".length();
                        Class[] classArray23 = new Class[lIIIIllIII[1]];
                        classArray23[NBTEditor.lIIIIllIII[0]] = Float.TYPE;
                        constructorCache.put(NBTEditor.getNBTTag(Float.class), NBTEditor.getNBTTag(Float.class).getConstructor(classArray23));
                        "".length();
                        Class[] classArray24 = new Class[lIIIIllIII[1]];
                        classArray24[NBTEditor.lIIIIllIII[0]] = Short.TYPE;
                        constructorCache.put(NBTEditor.getNBTTag(Short.class), NBTEditor.getNBTTag(Short.class).getConstructor(classArray24));
                        "".length();
                        Class[] classArray25 = new Class[lIIIIllIII[1]];
                        classArray25[NBTEditor.lIIIIllIII[0]] = Class.forName(lIlllIlll[lIIIIllIII[269]]);
                        constructorCache.put(NBTEditor.getNBTTag(Class.forName(lIlllIlll[lIIIIllIII[267]])), NBTEditor.getNBTTag(Class.forName(lIlllIlll[lIIIIllIII[268]])).getConstructor(classArray25));
                        "".length();
                        Class[] classArray26 = new Class[lIIIIllIII[1]];
                        classArray26[NBTEditor.lIIIIllIII[0]] = Class.forName(lIlllIlll[lIIIIllIII[272]]);
                        constructorCache.put(NBTEditor.getNBTTag(Class.forName(lIlllIlll[lIIIIllIII[270]])), NBTEditor.getNBTTag(Class.forName(lIlllIlll[lIIIIllIII[271]])).getConstructor(classArray26));
                        "".length();
                        Class[] classArray27 = new Class[lIIIIllIII[3]];
                        classArray27[NBTEditor.lIIIIllIII[0]] = Integer.TYPE;
                        classArray27[NBTEditor.lIIIIllIII[1]] = Integer.TYPE;
                        classArray27[NBTEditor.lIIIIllIII[2]] = Integer.TYPE;
                        constructorCache.put(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[273]]), NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[274]]).getConstructor(classArray27));
                        "".length();
                        "".length();
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    if ("  ".length() < "   ".length()) break block35;
                    break block29;
                }
                NBTTagFieldCache = new HashMap();
                try {
                    Iterator<Class<?>> iterator = NBTClasses.values().iterator();
                    while (NBTEditor.llIlIIlIlIl(iterator.hasNext() ? 1 : 0)) {
                        Class<?> clazz = iterator.next();
                        Field field = clazz.getDeclaredField(lIlllIlll[lIIIIllIII[275]]);
                        field.setAccessible(lIIIIllIII[1]);
                        NBTTagFieldCache.put(clazz, field);
                        "".length();
                        "".length();
                        if (-"   ".length() <= 0) continue;
                        break block29;
                    }
                    "".length();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                if (-"   ".length() < 0) break block36;
                break block29;
            }
            try {
                NBTListData = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[276]]).getDeclaredField(lIlllIlll[lIIIIllIII[277]]);
                NBTListData.setAccessible(lIIIIllIII[1]);
                NBTCompoundMap = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[278]]).getDeclaredField(lIlllIlll[lIIIIllIII[279]]);
                NBTCompoundMap.setAccessible(lIIIIllIII[1]);
                "".length();
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            if ((0x45 ^ 0x41) > (0x36 ^ 0x32)) {
                // empty if block
            }
        }
    }

    private static Method getMethod(String string) {
        Method method;
        if (NBTEditor.llIlIIlIlIl(methodCache.containsKey(string) ? 1 : 0)) {
            method = methodCache.get(string);
            "".length();
            if (("   ".length() & ("   ".length() ^ -" ".length())) != 0) {
                return null;
            }
        } else {
            method = null;
        }
        return method;
    }

    private static boolean llIlIIlIlIl(int n) {
        return n != 0;
    }

    public static final boolean contains(Object object, Object ... objectArray) {
        boolean bl;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if (" ".length() == 0) {
                return ((0x1B ^ 0x11 ^ (0xEF ^ 0x86)) & (0xFB ^ 0xA4 ^ (0x84 ^ 0xB8) ^ -" ".length())) != 0;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if (((0xB0 ^ 0xAF) & ~(0x1A ^ 5)) != 0) {
                return ((0xD4 ^ 0xC7) & ~(0x73 ^ 0x60)) != 0;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if (" ".length() >= "   ".length()) {
                return ((0x61 ^ 0x7D) & ~(0x59 ^ 0x45)) != 0;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[77]]);
        }
        if (NBTEditor.llIlIIlIlll(object2)) {
            bl = lIIIIllIII[1];
            "".length();
            if ((38 + 149 - 153 + 141 ^ 5 + 96 - 50 + 119) == 0) {
                return ((32 + 114 - 129 + 164 ^ 31 + 81 - -33 + 4) & (0xCB ^ 0xB0 ^ (0x7C ^ 0x27) ^ -" ".length())) != 0;
            }
        } else {
            bl = lIIIIllIII[0];
        }
        return bl;
    }

    private static boolean llIlIlIIIll(int n, int n2) {
        return n < n2;
    }

    private static boolean llIlIlIIlII(int n, int n2) {
        return n == n2;
    }

    private static Class<?> getNBTTag(Class<?> clazz) {
        if (NBTEditor.llIlIIlIlIl(NBTClasses.containsKey(clazz) ? 1 : 0)) {
            return NBTClasses.get(clazz);
        }
        return clazz;
    }

    public static final NBTCompound getEntityNBTTag(Entity entity, Object ... objectArray) {
        if (NBTEditor.llIlIIlIllI(entity)) {
            return null;
        }
        try {
            Object object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[36]]).invoke(entity, new Object[lIIIIllIII[0]]);
            Object obj = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[37]]).newInstance();
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = obj;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[38]]).invoke(object, objectArray2);
            "".length();
            return NBTEditor.getNBTTag(obj, objectArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final Object getEntityTag(Entity entity, Object ... objectArray) {
        if (NBTEditor.llIlIIlIllI(entity)) {
            return entity;
        }
        try {
            Object object = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[33]]).invoke(entity, new Object[lIIIIllIII[0]]);
            Object obj = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[34]]).newInstance();
            Object[] objectArray2 = new Object[lIIIIllIII[1]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = obj;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[35]]).invoke(object, objectArray2);
            "".length();
            return NBTEditor.getTag(obj, objectArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static final byte[] getByteArray(Object object, Object ... objectArray) {
        byte[] byArray;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if (-" ".length() != -" ".length()) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if (-"   ".length() >= 0) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if ("   ".length() <= " ".length()) {
                return null;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[75]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof byte[])) {
            byArray = (byte[])object2;
            "".length();
            if (((0xA0 ^ 0xBD) & ~(0x64 ^ 0x79)) < ((0x64 ^ 0x51) & ~(6 ^ 0x33))) {
                return null;
            }
        } else {
            byArray = null;
        }
        return byArray;
    }

    public static final short getShort(Object object, Object ... objectArray) {
        short s;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if (-"   ".length() > 0) {
                return (short)((0x1C ^ 0x13) & ~(0x5F ^ 0x50));
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if (-(0x11 ^ 0x66 ^ (0xDB ^ 0xA9)) >= 0) {
                return (short)((0x4F ^ 0x11 ^ (0xEB ^ 0xA7)) & (47 + 115 - 97 + 88 ^ 35 + 44 - 0 + 60 ^ -" ".length()));
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if ("  ".length() >= "   ".length()) {
                return (short)((0xB7 ^ 0x94) & ~(0x3C ^ 0x1F));
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[73]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof Short)) {
            s = (Short)object2;
            "".length();
            if ("  ".length() != "  ".length()) {
                return (short)((0x5A ^ 0x47) & ~(0x14 ^ 9));
            }
        } else {
            s = lIIIIllIII[0];
        }
        return s;
    }

    public static final long getLong(Object object, Object ... objectArray) {
        long l;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if ("   ".length() > "   ".length()) {
                return 0L;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if ("  ".length() < -" ".length()) {
                return 0L;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if (((0xAA ^ 0x85) & ~(0x48 ^ 0x67)) == -" ".length()) {
                return 0L;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[71]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof Long)) {
            l = (Long)object2;
            "".length();
            if (null != null) {
                return 0L;
            }
        } else {
            l = 0L;
        }
        return l;
    }

    public static final void setBlockTag(Block block, Object object, Object ... objectArray) {
        try {
            if (!NBTEditor.llIlIIlIlll(block) || NBTEditor.llIlIIlllII(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[55]]).isInstance(block.getState()) ? 1 : 0)) {
                return;
            }
            Location location = block.getLocation();
            Object[] objectArray2 = new Object[lIIIIllIII[3]];
            objectArray2[NBTEditor.lIIIIllIII[0]] = location.getBlockX();
            objectArray2[NBTEditor.lIIIIllIII[1]] = location.getBlockY();
            objectArray2[NBTEditor.lIIIIllIII[2]] = location.getBlockZ();
            Object obj = NBTEditor.getConstructor(NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[56]])).newInstance(objectArray2);
            Object object2 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[57]]).invoke(location.getWorld(), new Object[lIIIIllIII[0]]);
            Object[] objectArray3 = new Object[lIIIIllIII[1]];
            objectArray3[NBTEditor.lIIIIllIII[0]] = obj;
            Object object3 = NBTEditor.getMethod(lIlllIlll[lIIIIllIII[58]]).invoke(object2, objectArray3);
            Object obj2 = NBTEditor.getNMSClass(lIlllIlll[lIIIIllIII[59]]).newInstance();
            Object[] objectArray4 = new Object[lIIIIllIII[1]];
            objectArray4[NBTEditor.lIIIIllIII[0]] = obj2;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[60]]).invoke(object3, objectArray4);
            "".length();
            NBTEditor.setTag(obj2, object, objectArray);
            Object[] objectArray5 = new Object[lIIIIllIII[1]];
            objectArray5[NBTEditor.lIIIIllIII[0]] = obj2;
            NBTEditor.getMethod(lIlllIlll[lIIIIllIII[61]]).invoke(object3, objectArray5);
            "".length();
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (((57 + 89 - 58 + 83 ^ 78 + 11 - 0 + 71) & (129 + 59 - 58 + 24 ^ 48 + 100 - 4 + 1 ^ -" ".length())) != 0) {
            return;
        }
    }

    public static final String getString(Object object, Object ... objectArray) {
        String string;
        Object object2;
        if (NBTEditor.llIlIIlIlIl(object instanceof ItemStack)) {
            object2 = NBTEditor.getItemTag((ItemStack)object, objectArray);
            "".length();
            if (" ".length() < ((121 + 59 - 114 + 99 ^ 120 + 109 - 225 + 168) & (0x8B ^ 0xC1 ^ (0x3B ^ 0x78) ^ -" ".length()))) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Entity)) {
            object2 = NBTEditor.getEntityTag((Entity)object, objectArray);
            "".length();
            if ("  ".length() == (0x28 ^ 0x2C)) {
                return null;
            }
        } else if (NBTEditor.llIlIIlIlIl(object instanceof Block)) {
            object2 = NBTEditor.getBlockTag((Block)object, objectArray);
            "".length();
            if (null != null) {
                return null;
            }
        } else {
            throw new IllegalArgumentException(lIlllIlll[lIIIIllIII[69]]);
        }
        if (NBTEditor.llIlIIlIlIl(object2 instanceof String)) {
            string = (String)object2;
            "".length();
            if (" ".length() == 0) {
                return null;
            }
        } else {
            string = null;
        }
        return string;
    }

    private static boolean llIlIIlIlll(Object object) {
        return object != null;
    }

    public static final class NBTCompound {
        protected final /* synthetic */ Object tag;
        private static final /* synthetic */ int[] llllIllI;

        public boolean equals(Object object) {
            if (NBTCompound.lIlIIIllIl(this, object)) {
                return llllIllI[0];
            }
            if (NBTCompound.lIlIIIlllI(object)) {
                return llllIllI[1];
            }
            if (NBTCompound.lIlIIIllll(this.getClass(), object.getClass())) {
                return llllIllI[1];
            }
            NBTCompound nBTCompound = (NBTCompound)object;
            if (NBTCompound.lIlIIIlllI(this.tag) ? NBTCompound.lIlIIlIIIl(nBTCompound.tag) : NBTCompound.lIlIIlIIlI(this.tag.equals(nBTCompound.tag) ? 1 : 0)) {
                return llllIllI[1];
            }
            return llllIllI[0];
        }

        private static boolean lIlIIlIIIl(Object object) {
            return object != null;
        }

        private static void lIlIIIlIlI() {
            llllIllI = new int[2];
            NBTCompound.llllIllI[0] = " ".length();
            NBTCompound.llllIllI[1] = (0xB5 ^ 0x80) & ~(0x1A ^ 0x2F) & ~((0x41 ^ 0x16) & ~(0x3D ^ 0x6A));
        }

        public String toString() {
            return this.tag.toString();
        }

        private static boolean lIlIIIllIl(Object object, Object object2) {
            return object == object2;
        }

        private static boolean lIlIIlIIlI(int n) {
            return n == 0;
        }

        private static boolean lIlIIIlllI(Object object) {
            return object == null;
        }

        public int hashCode() {
            return this.tag.hashCode();
        }

        private static boolean lIlIIIllll(Object object, Object object2) {
            return object != object2;
        }

        protected NBTCompound(@Nonnull Object object) {
            this.tag = object;
        }

        static {
            NBTCompound.lIlIIIlIlI();
        }
    }
}

