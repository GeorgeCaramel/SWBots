/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonPrimitive
 *  org.bukkit.Bukkit
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.RegisteredServiceProvider
 *  org.bukkit.plugin.ServicePriority
 */
package com.axeelheaven.hskywars.util.spigot;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.ServicePriority;

public class Metrics {
    private final /* synthetic */ ThreadFactory threadFactory;
    public static final /* synthetic */ int B_STATS_VERSION;
    private /* synthetic */ boolean enabled;
    private final /* synthetic */ int pluginId;
    private static final /* synthetic */ String[] lIllIIl;
    private static /* synthetic */ boolean logSentData;
    private final /* synthetic */ ScheduledExecutorService scheduler;
    private static /* synthetic */ boolean logResponseStatusText;
    private final /* synthetic */ List<CustomChart> charts;
    private final /* synthetic */ Plugin plugin;
    private static final /* synthetic */ String URL;
    private static /* synthetic */ boolean logFailedRequests;
    private static /* synthetic */ String serverUUID;
    private static final /* synthetic */ int[] lIllllII;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void submitData() {
        JsonObject jsonObject = this.getServerData();
        JsonArray jsonArray = new JsonArray();
        Iterator iterator = Bukkit.getServicesManager().getKnownServices().iterator();
        while (true) {
            block16: {
                if (!Metrics.lIIIIllIlI(iterator.hasNext() ? 1 : 0)) {
                    jsonObject.add(lIllIIl[lIllllII[42]], (JsonElement)jsonArray);
                    new Thread(() -> {
                        block3: {
                            try {
                                Metrics.sendData(this.plugin, jsonObject);
                                "".length();
                            }
                            catch (Exception exception) {
                                if (!Metrics.lIIIIllIlI(logFailedRequests ? 1 : 0)) break block3;
                                this.plugin.getLogger().log(Level.WARNING, String.valueOf(new StringBuilder().append(lIllIIl[lIllllII[60]]).append(this.plugin.getName())), exception);
                            }
                            if (" ".length() != " ".length()) {
                                return;
                            }
                        }
                    }).start();
                    return;
                }
                Class clazz = (Class)iterator.next();
                try {
                    clazz.getField(lIllIIl[lIllllII[37]]);
                    "".length();
                    Iterator iterator2 = Bukkit.getServicesManager().getRegistrations(clazz).iterator();
                    while (Metrics.lIIIIllIlI(iterator2.hasNext() ? 1 : 0)) {
                        block15: {
                            block14: {
                                RegisteredServiceProvider registeredServiceProvider = (RegisteredServiceProvider)iterator2.next();
                                try {
                                    Object object = registeredServiceProvider.getService().getMethod(lIllIIl[lIllllII[38]], new Class[lIllllII[1]]).invoke(registeredServiceProvider.getProvider(), new Object[lIllllII[1]]);
                                    if (Metrics.lIIIIllIlI(object instanceof JsonObject)) {
                                        jsonArray.add((JsonElement)((JsonObject)object));
                                        "".length();
                                        break block14;
                                    }
                                    try {
                                        Class<?> clazz2 = Class.forName(lIllIIl[lIllllII[39]]);
                                        if (Metrics.lIIIIllIlI(object.getClass().isAssignableFrom(clazz2) ? 1 : 0)) {
                                            Method method = clazz2.getDeclaredMethod(lIllIIl[lIllllII[40]], new Class[lIllllII[1]]);
                                            method.setAccessible(lIllllII[0]);
                                            String string = (String)method.invoke(object, new Object[lIllllII[1]]);
                                            JsonObject jsonObject2 = new JsonParser().parse(string).getAsJsonObject();
                                            jsonArray.add((JsonElement)jsonObject2);
                                        }
                                        "".length();
                                    }
                                    catch (ClassNotFoundException classNotFoundException) {
                                        if (!Metrics.lIIIIllIlI(logFailedRequests ? 1 : 0)) break block14;
                                        this.plugin.getLogger().log(Level.SEVERE, lIllIIl[lIllllII[41]], classNotFoundException);
                                        break block14;
                                    }
                                    if (-"  ".length() > 0) {
                                        return;
                                    }
                                }
                                catch (IllegalAccessException | NoSuchMethodException | NullPointerException | InvocationTargetException exception) {
                                    // empty catch block
                                    break block15;
                                }
                            }
                            "".length();
                            if (((7 + 116 - -41 + 0 ^ 67 + 52 - -58 + 5) & (48 + 148 - 184 + 146 ^ 100 + 95 - 61 + 6 ^ -" ".length()) & ((8 ^ 0x45 ^ "  ".length()) & (0x57 ^ 0x63 ^ (0x61 ^ 0x1A) ^ -" ".length()) ^ -" ".length())) > 0) {
                                return;
                            }
                        }
                        "".length();
                        if (-" ".length() <= 0) continue;
                        return;
                    }
                    "".length();
                }
                catch (NoSuchFieldException noSuchFieldException) {
                    // empty catch block
                    break block16;
                }
                if ("  ".length() >= "   ".length()) {
                    return;
                }
            }
            "".length();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static byte[] compress(String string) {
        if (Metrics.lIIIIlIlll(string)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        Throwable throwable = null;
        try {
            gZIPOutputStream.write(string.getBytes(StandardCharsets.UTF_8));
        }
        catch (Throwable throwable3) {
            try {
                throwable = throwable3;
                throw throwable3;
            }
            catch (Throwable throwable4) {
                if (!Metrics.lIIIIllllI(gZIPOutputStream)) throw throwable4;
                if (Metrics.lIIIIllllI(throwable)) {
                    try {
                        gZIPOutputStream.close();
                        "".length();
                    }
                    catch (Throwable throwable5) {
                        throwable.addSuppressed(throwable5);
                        "".length();
                        if (((0xCE ^ 0xC2) & ~(0x5C ^ 0x50)) == ((0x44 ^ 0x5F) & ~(0x2D ^ 0x36))) throw throwable4;
                        return null;
                    }
                    if ((4 + 116 - -27 + 13 ^ 24 + 121 - 47 + 66) > -" ".length()) throw throwable4;
                    return null;
                }
                gZIPOutputStream.close();
                throw throwable4;
            }
        }
        if (!Metrics.lIIIIllllI(gZIPOutputStream)) return byteArrayOutputStream.toByteArray();
        if (Metrics.lIIIIllllI(throwable)) {
            try {
                gZIPOutputStream.close();
                "".length();
            }
            catch (Throwable throwable2) {
                throwable.addSuppressed(throwable2);
                "".length();
                if ("   ".length() >= 0) return byteArrayOutputStream.toByteArray();
                return null;
            }
            if ((0xAE ^ 0xAB) > 0) return byteArrayOutputStream.toByteArray();
            return null;
        }
        gZIPOutputStream.close();
        "".length();
        if ((4 ^ 0) >= -" ".length()) return byteArrayOutputStream.toByteArray();
        return null;
    }

    private void startSubmitting() {
        Runnable runnable = () -> {
            if (Metrics.lIIIIllIII(this.plugin.isEnabled() ? 1 : 0)) {
                this.scheduler.shutdown();
                return;
            }
            Bukkit.getScheduler().runTask(this.plugin, this::submitData);
            "".length();
        };
        long l = (long)(60000.0 * (3.0 + Math.random() * 3.0));
        long l2 = (long)(60000.0 * (Math.random() * 30.0));
        this.scheduler.schedule(runnable, l, TimeUnit.MILLISECONDS);
        "".length();
        this.scheduler.scheduleAtFixedRate(runnable, l + l2, 1800000L, TimeUnit.MILLISECONDS);
        "".length();
    }

    private JsonObject getServerData() {
        int n;
        int n2;
        try {
            int n3;
            Method method = Class.forName(lIllIIl[lIllllII[21]]).getMethod(lIllIIl[lIllllII[22]], new Class[lIllllII[1]]);
            if (Metrics.lIIIIllIlI(method.getReturnType().equals(Collection.class) ? 1 : 0)) {
                n3 = ((Collection)method.invoke(Bukkit.getServer(), new Object[lIllllII[1]])).size();
                "".length();
                if ("  ".length() != "  ".length()) {
                    return null;
                }
            } else {
                n3 = ((Player[])method.invoke(Bukkit.getServer(), new Object[lIllllII[1]])).length;
            }
            n2 = n3;
            "".length();
        }
        catch (Exception exception) {
            n2 = Bukkit.getOnlinePlayers().size();
        }
        if ("   ".length() < ((16 + 22 - -64 + 61 ^ 39 + 21 - 37 + 158) & (90 + 16 - -11 + 53 ^ 78 + 21 - -62 + 27 ^ -" ".length()))) {
            return null;
        }
        if (Metrics.lIIIIllIlI(Bukkit.getOnlineMode() ? 1 : 0)) {
            n = lIllllII[0];
            "".length();
            if (-" ".length() >= 0) {
                return null;
            }
        } else {
            n = lIllllII[1];
        }
        int n4 = n;
        String string = Bukkit.getVersion();
        String string2 = Bukkit.getName();
        String string3 = System.getProperty(lIllIIl[lIllllII[23]]);
        String string4 = System.getProperty(lIllIIl[lIllllII[24]]);
        String string5 = System.getProperty(lIllIIl[lIllllII[25]]);
        String string6 = System.getProperty(lIllIIl[lIllllII[26]]);
        int n5 = Runtime.getRuntime().availableProcessors();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(lIllIIl[lIllllII[27]], serverUUID);
        jsonObject.addProperty(lIllIIl[lIllllII[28]], (Number)n2);
        jsonObject.addProperty(lIllIIl[lIllllII[29]], (Number)n4);
        jsonObject.addProperty(lIllIIl[lIllllII[30]], string);
        jsonObject.addProperty(lIllIIl[lIllllII[31]], string2);
        jsonObject.addProperty(lIllIIl[lIllllII[32]], string3);
        jsonObject.addProperty(lIllIIl[lIllllII[33]], string4);
        jsonObject.addProperty(lIllIIl[lIllllII[34]], string5);
        jsonObject.addProperty(lIllIIl[lIllllII[35]], string6);
        jsonObject.addProperty(lIllIIl[lIllllII[36]], (Number)n5);
        return jsonObject;
    }

    /*
     * Loose catch block
     */
    private static void sendData(Plugin plugin, JsonObject jsonObject) {
        Object object;
        block33: {
            Throwable throwable;
            Object object2;
            block37: {
                String string;
                HttpsURLConnection httpsURLConnection;
                block31: {
                    block35: {
                        if (Metrics.lIIIIlIlll(jsonObject)) {
                            throw new IllegalArgumentException(lIllIIl[lIllllII[43]]);
                        }
                        if (Metrics.lIIIIllIlI(Bukkit.isPrimaryThread() ? 1 : 0)) {
                            throw new IllegalAccessException(lIllIIl[lIllllII[44]]);
                        }
                        if (Metrics.lIIIIllIlI(logSentData ? 1 : 0)) {
                            plugin.getLogger().info(String.valueOf(new StringBuilder().append(lIllIIl[lIllllII[45]]).append(jsonObject)));
                        }
                        httpsURLConnection = (HttpsURLConnection)new URL(lIllIIl[lIllllII[46]]).openConnection();
                        byte[] byArray = Metrics.compress(jsonObject.toString());
                        httpsURLConnection.setRequestMethod(lIllIIl[lIllllII[47]]);
                        httpsURLConnection.addRequestProperty(lIllIIl[lIllllII[48]], lIllIIl[lIllllII[49]]);
                        httpsURLConnection.addRequestProperty(lIllIIl[lIllllII[50]], lIllIIl[lIllllII[51]]);
                        httpsURLConnection.addRequestProperty(lIllIIl[lIllllII[52]], lIllIIl[lIllllII[53]]);
                        httpsURLConnection.addRequestProperty(lIllIIl[lIllllII[54]], String.valueOf(byArray.length));
                        httpsURLConnection.setRequestProperty(lIllIIl[lIllllII[55]], lIllIIl[lIllllII[56]]);
                        httpsURLConnection.setRequestProperty(lIllIIl[lIllllII[57]], lIllIIl[lIllllII[58]]);
                        httpsURLConnection.setDoOutput(lIllllII[0]);
                        object = new DataOutputStream(httpsURLConnection.getOutputStream());
                        object2 = null;
                        ((FilterOutputStream)object).write(byArray);
                        if (!Metrics.lIIIIllllI(object)) break block31;
                        if (!Metrics.lIIIIllllI(object2)) break block35;
                        try {
                            ((FilterOutputStream)object).close();
                            "".length();
                        }
                        catch (Throwable throwable2) {
                            ((Throwable)object2).addSuppressed(throwable2);
                            "".length();
                            if (null != null) {
                                return;
                            }
                            break block31;
                        }
                        if (-" ".length() > 0) {
                            return;
                        }
                        break block31;
                    }
                    ((FilterOutputStream)object).close();
                    "".length();
                    if (-(0x41 ^ 0x44) >= 0) {
                        return;
                    }
                    break block31;
                    catch (Throwable throwable3) {
                        try {
                            object2 = throwable3;
                            throw throwable3;
                        }
                        catch (Throwable throwable4) {
                            block32: {
                                block36: {
                                    if (!Metrics.lIIIIllllI(object)) break block32;
                                    if (!Metrics.lIIIIllllI(object2)) break block36;
                                    try {
                                        ((FilterOutputStream)object).close();
                                        "".length();
                                    }
                                    catch (Throwable throwable5) {
                                        ((Throwable)object2).addSuppressed(throwable5);
                                        "".length();
                                        if ((170 + 28 - 68 + 63 ^ 192 + 177 - 358 + 186) < 0) {
                                            return;
                                        }
                                        break block32;
                                    }
                                    if (" ".length() > "   ".length()) {
                                        return;
                                    }
                                    break block32;
                                }
                                ((FilterOutputStream)object).close();
                            }
                            throw throwable4;
                        }
                    }
                }
                object = new StringBuilder();
                object2 = new BufferedReader(new InputStreamReader(httpsURLConnection.getInputStream()));
                throwable = null;
                while (Metrics.lIIIIllllI(string = ((BufferedReader)object2).readLine())) {
                    ((StringBuilder)object).append(string);
                    "".length();
                    "".length();
                    if (((29 + 150 - 121 + 99 ^ 55 + 89 - 125 + 113) & (0x2C ^ 0x5C ^ (0x41 ^ 0x28) ^ -" ".length())) < (0x70 ^ 0x6F ^ (0x3E ^ 0x25))) continue;
                    return;
                }
                if (!Metrics.lIIIIllllI(object2)) break block33;
                if (!Metrics.lIIIIllllI(throwable)) break block37;
                try {
                    ((BufferedReader)object2).close();
                    "".length();
                }
                catch (Throwable throwable6) {
                    throwable.addSuppressed(throwable6);
                    "".length();
                    if ("  ".length() < " ".length()) {
                        return;
                    }
                    break block33;
                }
                if ((0xD7 ^ 0xA3 ^ (0x1F ^ 0x6F)) < 0) {
                    return;
                }
                break block33;
            }
            ((BufferedReader)object2).close();
            "".length();
            if (((0xC8 ^ 0xB9 ^ (0 ^ 0x32)) & (0xF5 ^ 0x91 ^ (9 ^ 0x2E) ^ -" ".length())) >= "  ".length()) {
                return;
            }
            break block33;
            catch (Throwable throwable7) {
                try {
                    throwable = throwable7;
                    throw throwable7;
                }
                catch (Throwable throwable8) {
                    block34: {
                        block38: {
                            if (!Metrics.lIIIIllllI(object2)) break block34;
                            if (!Metrics.lIIIIllllI(throwable)) break block38;
                            try {
                                ((BufferedReader)object2).close();
                                "".length();
                            }
                            catch (Throwable throwable9) {
                                throwable.addSuppressed(throwable9);
                                "".length();
                                if ("   ".length() == 0) {
                                    return;
                                }
                                break block34;
                            }
                            if (((0x40 ^ 0x72) & ~(0xBD ^ 0x8F)) > 0) {
                                return;
                            }
                            break block34;
                        }
                        ((BufferedReader)object2).close();
                    }
                    throw throwable8;
                }
            }
        }
        if (Metrics.lIIIIllIlI(logResponseStatusText ? 1 : 0)) {
            plugin.getLogger().info(String.valueOf(new StringBuilder().append(lIllIIl[lIllllII[59]]).append(object)));
        }
    }

    private static boolean lIIIIllIII(int n) {
        return n == 0;
    }

    private static boolean lIIIlIIlIl(int n, int n2) {
        return n < n2;
    }

    private static void lIIIIlIllI() {
        lIllllII = new int[82];
        Metrics.lIllllII[0] = " ".length();
        Metrics.lIllllII[1] = "  ".length() & ("  ".length() ^ -" ".length());
        Metrics.lIllllII[2] = "  ".length();
        Metrics.lIllllII[3] = "   ".length();
        Metrics.lIllllII[4] = 0x43 ^ 0x6C ^ (0x8C ^ 0xA7);
        Metrics.lIllllII[5] = 0xA8 ^ 0xAD;
        Metrics.lIllllII[6] = 9 ^ 0x48 ^ (0x5C ^ 0x1B);
        Metrics.lIllllII[7] = 0x3C ^ 0x6E ^ (0x79 ^ 0x2C);
        Metrics.lIllllII[8] = 0x6A ^ 0x62;
        Metrics.lIllllII[9] = 0x55 ^ 0x5C;
        Metrics.lIllllII[10] = 0x8C ^ 0x86;
        Metrics.lIllllII[11] = 0x5E ^ 0x55;
        Metrics.lIllllII[12] = 0x19 ^ 0x15;
        Metrics.lIllllII[13] = 0x59 ^ 0x6E ^ (0x42 ^ 0x78);
        Metrics.lIllllII[14] = 0xC9 ^ 0xC7;
        Metrics.lIllllII[15] = 0xF ^ 0x3F ^ (0x2B ^ 0x14);
        Metrics.lIllllII[16] = 0xC ^ 0x1C;
        Metrics.lIllllII[17] = 0x81 ^ 0x90;
        Metrics.lIllllII[18] = 0x15 ^ 0x74 ^ (0x49 ^ 0x3A);
        Metrics.lIllllII[19] = 0x29 ^ 0x67 ^ (0x36 ^ 0x6B);
        Metrics.lIllllII[20] = 0xF5 ^ 0x8D ^ (0xD4 ^ 0xB8);
        Metrics.lIllllII[21] = 0x94 ^ 0x81;
        Metrics.lIllllII[22] = 0x75 ^ 0x63;
        Metrics.lIllllII[23] = 0x58 ^ 0x46 ^ (0x69 ^ 0x60);
        Metrics.lIllllII[24] = 0x9E ^ 0x86;
        Metrics.lIllllII[25] = 0x1C ^ 5;
        Metrics.lIllllII[26] = 0x6B ^ 0x71;
        Metrics.lIllllII[27] = 0x10 ^ 0xB;
        Metrics.lIllllII[28] = 0x79 ^ 0x65;
        Metrics.lIllllII[29] = 0x41 ^ 0x66 ^ (0xAA ^ 0x90);
        Metrics.lIllllII[30] = 0x3A ^ 0x75 ^ (0x72 ^ 0x23);
        Metrics.lIllllII[31] = 0xDD ^ 0xC2;
        Metrics.lIllllII[32] = 79 + 163 - 92 + 34 ^ 26 + 57 - 28 + 97;
        Metrics.lIllllII[33] = 0x19 ^ 0x70 ^ (0xCF ^ 0x87);
        Metrics.lIllllII[34] = 0x30 ^ 0x7E ^ (0xE9 ^ 0x85);
        Metrics.lIllllII[35] = 0x6C ^ 0x3F ^ (0x2C ^ 0x5C);
        Metrics.lIllllII[36] = 0xE4 ^ 0xC0;
        Metrics.lIllllII[37] = 0x70 ^ 0x55;
        Metrics.lIllllII[38] = 0xC ^ 0x2A;
        Metrics.lIllllII[39] = 0xE ^ 0x29;
        Metrics.lIllllII[40] = 0x2C ^ 0x36 ^ (0x21 ^ 0x13);
        Metrics.lIllllII[41] = 177 + 21 - 144 + 181 ^ 69 + 176 - 208 + 157;
        Metrics.lIllllII[42] = 0x2E ^ 0xB ^ (0xC ^ 3);
        Metrics.lIllllII[43] = 0x55 ^ 0x7E;
        Metrics.lIllllII[44] = 0xA5 ^ 0x89;
        Metrics.lIllllII[45] = 115 + 86 - 79 + 56 ^ 135 + 118 - 121 + 27;
        Metrics.lIllllII[46] = 0x70 ^ 0x5E;
        Metrics.lIllllII[47] = 72 + 49 - -79 + 39 ^ 12 + 25 - -84 + 71;
        Metrics.lIllllII[48] = 0x20 ^ 0x10;
        Metrics.lIllllII[49] = 0x83 ^ 0xB2;
        Metrics.lIllllII[50] = 0x3E ^ 0x79 ^ (0xB5 ^ 0xC0);
        Metrics.lIllllII[51] = 0x14 ^ 0x27;
        Metrics.lIllllII[52] = 0x9B ^ 0xAF;
        Metrics.lIllllII[53] = 75 + 112 - 58 + 49 ^ 132 + 83 - 98 + 18;
        Metrics.lIllllII[54] = 32 + 3 - -53 + 92 ^ 6 + 125 - 107 + 106;
        Metrics.lIllllII[55] = 9 ^ 0x19 ^ (0x75 ^ 0x52);
        Metrics.lIllllII[56] = 116 + 166 - 128 + 32 ^ 48 + 59 - 101 + 124;
        Metrics.lIllllII[57] = 93 + 42 - 75 + 194 ^ 26 + 148 - 86 + 111;
        Metrics.lIllllII[58] = 0x8D ^ 0xB7;
        Metrics.lIllllII[59] = 77 + 128 - 96 + 50 ^ 125 + 71 - 34 + 2;
        Metrics.lIllllII[60] = 7 ^ 0x3B;
        Metrics.lIllllII[61] = 0x27 ^ 0x1A;
        Metrics.lIllllII[62] = 0x19 ^ 0x27;
        Metrics.lIllllII[63] = 41 + 45 - 46 + 139 ^ 76 + 109 - 63 + 18;
        Metrics.lIllllII[64] = 0xC0 ^ 0x80;
        Metrics.lIllllII[65] = 0x73 ^ 0x32;
        Metrics.lIllllII[66] = 0x22 ^ 0x4D;
        Metrics.lIllllII[67] = 0xF4 ^ 0x86;
        Metrics.lIllllII[68] = 0x1E ^ 0x2C ^ (0x2F ^ 0x7A);
        Metrics.lIllllII[69] = 0x15 ^ 0x77;
        Metrics.lIllllII[70] = 138 + 101 - 62 + 25 ^ 26 + 26 - 44 + 177;
        Metrics.lIllllII[71] = 0xCB ^ 0xC4 ^ (0x3A ^ 0x41);
        Metrics.lIllllII[72] = 0xF6 ^ 0xBB ^ (0xB6 ^ 0x9A);
        Metrics.lIllllII[73] = 0xC7 ^ 0xB2;
        Metrics.lIllllII[74] = 0x66 ^ 0xD;
        Metrics.lIllllII[75] = 0x51 ^ 0xA ^ (0x2F ^ 0x1D);
        Metrics.lIllllII[76] = 0xE ^ 0x11 ^ (0x6C ^ 0xA);
        Metrics.lIllllII[77] = 0x6D ^ 0x1D;
        Metrics.lIllllII[78] = 85 + 149 - 93 + 54 ^ 38 + 36 - -48 + 38;
        Metrics.lIllllII[79] = 47 + 149 - 189 + 194 ^ 61 + 29 - 53 + 135;
        Metrics.lIllllII[80] = 0xE ^ 0x4C;
        Metrics.lIllllII[81] = "  ".length() ^ (0x78 ^ 0x39);
    }

    private static String lllllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIllllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lllllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIllllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public Metrics(Plugin plugin, int n) {
        this.threadFactory = runnable -> new Thread(runnable, lIllIIl[lIllllII[61]]);
        this.scheduler = Executors.newScheduledThreadPool(lIllllII[0], this.threadFactory);
        this.charts = new ArrayList<CustomChart>();
        if (Metrics.lIIIIlIlll(plugin)) {
            throw new IllegalArgumentException(lIllIIl[lIllllII[1]]);
        }
        this.plugin = plugin;
        this.pluginId = n;
        File file = new File(plugin.getDataFolder().getParentFile(), lIllIIl[lIllllII[0]]);
        File file2 = new File(file, lIllIIl[lIllllII[2]]);
        YamlConfiguration yamlConfiguration = YamlConfiguration.loadConfiguration((File)file2);
        if (Metrics.lIIIIllIII(yamlConfiguration.isSet(lIllIIl[lIllllII[3]]) ? 1 : 0)) {
            yamlConfiguration.addDefault(lIllIIl[lIllllII[4]], (Object)lIllllII[0]);
            yamlConfiguration.addDefault(lIllIIl[lIllllII[5]], (Object)UUID.randomUUID().toString());
            yamlConfiguration.addDefault(lIllIIl[lIllllII[6]], (Object)lIllllII[1]);
            yamlConfiguration.addDefault(lIllIIl[lIllllII[7]], (Object)lIllllII[1]);
            yamlConfiguration.addDefault(lIllIIl[lIllllII[8]], (Object)lIllllII[1]);
            yamlConfiguration.options().header(lIllIIl[lIllllII[9]]).copyDefaults(lIllllII[0]);
            "".length();
            try {
                yamlConfiguration.save(file2);
                "".length();
            }
            catch (IOException iOException) {
                // empty catch block
            }
            if (((0x2A ^ 0x6D) & ~(0x54 ^ 0x13)) >= "   ".length()) {
                throw null;
            }
        }
        this.enabled = yamlConfiguration.getBoolean(lIllIIl[lIllllII[10]], lIllllII[0]);
        serverUUID = yamlConfiguration.getString(lIllIIl[lIllllII[11]]);
        logFailedRequests = yamlConfiguration.getBoolean(lIllIIl[lIllllII[12]], lIllllII[1]);
        logSentData = yamlConfiguration.getBoolean(lIllIIl[lIllllII[13]], lIllllII[1]);
        logResponseStatusText = yamlConfiguration.getBoolean(lIllIIl[lIllllII[14]], lIllllII[1]);
        if (Metrics.lIIIIllIlI(this.enabled ? 1 : 0)) {
            int n2 = lIllllII[1];
            Iterator iterator = Bukkit.getServicesManager().getKnownServices().iterator();
            while (Metrics.lIIIIllIlI(iterator.hasNext() ? 1 : 0)) {
                Class clazz = (Class)iterator.next();
                try {
                    clazz.getField(lIllIIl[lIllllII[15]]);
                    "".length();
                    n2 = lIllllII[0];
                    "".length();
                }
                catch (NoSuchFieldException noSuchFieldException) {
                    "".length();
                    if (null == null) continue;
                    throw null;
                }
                if (-(0x84 ^ 0x80) < 0) break;
                throw null;
            }
            Bukkit.getServicesManager().register(Metrics.class, (Object)this, plugin, ServicePriority.Normal);
            if (Metrics.lIIIIllIII(n2)) {
                this.startSubmitting();
            }
        }
    }

    private static boolean lIIIIllllI(Object object) {
        return object != null;
    }

    public void addCustomChart(CustomChart customChart) {
        if (Metrics.lIIIIlIlll(customChart)) {
            throw new IllegalArgumentException(lIllIIl[lIllllII[16]]);
        }
        this.charts.add(customChart);
        "".length();
    }

    private static void lIllIlIlI() {
        lIllIIl = new String[lIllllII[81]];
        Metrics.lIllIIl[Metrics.lIllllII[1]] = Metrics.lllllIll("kZ1pd3y82R6l+0UspwtahXKj6VpD+xqI", "zRFgm");
        Metrics.lIllIIl[Metrics.lIllllII[0]] = Metrics.lllllIll("2NpcCY3mvxQ=", "RKhQw");
        Metrics.lIllIIl[Metrics.lIllllII[2]] = Metrics.llllllII("BjYCLR4CdxUmGw==", "eYlKw");
        Metrics.lIllIIl[Metrics.lIllllII[3]] = Metrics.lllllIll("k7/zSHPUYU5UdSKdvimgng==", "cCqCF");
        Metrics.lIllIIl[Metrics.lIllllII[4]] = Metrics.llllllII("HQEKNQ0dCw==", "xokWa");
        Metrics.lIllIIl[Metrics.lIllllII[5]] = Metrics.lllllllI("AB0Lwe5kraqSYZtzXM46nA==", "PcRrV");
        Metrics.lIllIIl[Metrics.lIllllII[6]] = Metrics.llllllII("ByweFBACLxw2Iw4yDDcCHzA=", "kCyRq");
        Metrics.lIllIIl[Metrics.lIllllII[7]] = Metrics.llllllII("HRYeHh8fDT0sDhA=", "qyyMz");
        Metrics.lIllIIl[Metrics.lIllllII[8]] = Metrics.lllllIll("zJQKt55fbPx750d1zJzWroTq+X6+uSbb", "JjMyM");
        Metrics.lIllIIl[Metrics.lIllllII[9]] = Metrics.lllllllI("CghMRNb/RWfUVLNtW9mFmgyO6w74h5fOMKjfuyy557sRbnENfXAYTOmifgdXQbLGnYIi8R04OuVl7YBjuWMl0VUk3CU0mwGnMgKmdPZ3mAPw0RdnYWKupv4Yf/hVGfesvmWMNA4ETN9O+VInhpbKL3pmog+3eTwBEBSulD8pn01Q8zoFMcxUD/TVFbZac5Chx7qQTKp8PPbmjXFi+0hgDLYMMt9nMwfElF4oFUVHw6NuoWqeRBsWS8RPimT7Q7hsQNLLJN437CjgGouhZI3FSE/k42hvi2+ihuDTR5sS8kHE5EakMAs/HrnLopeb01uH", "qhRRp");
        Metrics.lIllIIl[Metrics.lIllllII[10]] = Metrics.lllllllI("e0ObYeqbSm0=", "NjeKN");
        Metrics.lIllIIl[Metrics.lIllllII[11]] = Metrics.lllllIll("Dc05XzicwzA6B7cLIT4KPA==", "SkdMm");
        Metrics.lIllIIl[Metrics.lIllllII[12]] = Metrics.llllllII("PDwpChk5PysoKjUiOykLJCA=", "PSNLx");
        Metrics.lIllIIl[Metrics.lIllllII[13]] = Metrics.llllllII("FQIvMRMXGQwDAhg=", "ymHbv");
        Metrics.lIllIIl[Metrics.lIllllII[14]] = Metrics.lllllIll("x0pmu0ZxgwVm9eAfIyhR6txm8VDwBqIO", "VyFwU");
        Metrics.lIllIIl[Metrics.lIllllII[15]] = Metrics.lllllIll("fHefFR/lMjjVm5DymhiM9w==", "sgons");
        Metrics.lIllIIl[Metrics.lIllllII[16]] = Metrics.lllllIll("7YmsaVu154u43aazoRPo/RqM6OE9I9sS", "vUKim");
        Metrics.lIllIIl[Metrics.lIllllII[17]] = Metrics.lllllIll("IL2XDUqvyab+Sj7xdcvNLw==", "vALYW");
        Metrics.lIllIIl[Metrics.lIllllII[18]] = Metrics.lllllIll("xcqbxauMEDM=", "ExEdb");
        Metrics.lIllIIl[Metrics.lIllllII[19]] = Metrics.lllllIll("+YzuPF2TOYCM07LUuLD/sA==", "yCXfC");
        Metrics.lIllIIl[Metrics.lIllllII[20]] = Metrics.lllllllI("kBwBFP9YzlHvvZjPx20W1Q==", "bNIRz");
        Metrics.lIllIIl[Metrics.lIllllII[21]] = Metrics.lllllllI("5bj+tXnF9nBkuqcNTg5DBPcuJVUcmuSS", "iIXfM");
        Metrics.lIllIIl[Metrics.lIllllII[22]] = Metrics.lllllIll("Pza+TIXGXqM2No4b5qb7x+m65bCvM1QA", "EWAbF");
        Metrics.lIllIIl[Metrics.lIllllII[23]] = Metrics.lllllllI("fvUI2SYUbfAv11X5+ZP0hQ==", "ykTNZ");
        Metrics.lIllIIl[Metrics.lIllllII[24]] = Metrics.lllllIll("5RPmbtaKJvA=", "QZtiG");
        Metrics.lIllIIl[Metrics.lIllllII[25]] = Metrics.lllllIll("YCTQbFzM9dk=", "HokkY");
        Metrics.lIllIIl[Metrics.lIllllII[26]] = Metrics.lllllllI("UcpuqgCx9mifZcQ9l7fI5Q==", "bGjCe");
        Metrics.lIllIIl[Metrics.lIllllII[27]] = Metrics.lllllIll("9kn13jcU7cD+WBa0162U8A==", "iBRtc");
        Metrics.lIllIIl[Metrics.lIllllII[28]] = Metrics.lllllIll("hkBKoeBit3FKsnGAPFqz6A==", "kYnSt");
        Metrics.lIllIIl[Metrics.lIllllII[29]] = Metrics.lllllllI("6giogG+JyC7pM1+64N6YDA==", "WEbyd");
        Metrics.lIllIIl[Metrics.lIllllII[30]] = Metrics.llllllII("AR8MMzgXPAIqIgoFCQ==", "cjgXQ");
        Metrics.lIllIIl[Metrics.lIllllII[31]] = Metrics.llllllII("LjMTPh04CBk4EQ==", "LFxUt");
        Metrics.lIllIIl[Metrics.lIllllII[32]] = Metrics.llllllII("JCgvAxUrOyoLLCA=", "NIYbC");
        Metrics.lIllIIl[Metrics.lIllllII[33]] = Metrics.lllllIll("o/dhhmvIRug=", "ptuPP");
        Metrics.lIllIIl[Metrics.lIllllII[34]] = Metrics.lllllllI("UQ9MM2JPwVc=", "HfuVc");
        Metrics.lIllIIl[Metrics.lIllllII[35]] = Metrics.lllllllI("XY84BpUf+NZqfbYB960uYA==", "hAVcP");
        Metrics.lIllIIl[Metrics.lIllllII[36]] = Metrics.lllllllI("/yQWQiOAao0XzpHPBM+07A==", "xfmRV");
        Metrics.lIllIIl[Metrics.lIllllII[37]] = Metrics.lllllIll("+9m+3ghl7mDrgYPKcrQH0w==", "kaDVp");
        Metrics.lIllIIl[Metrics.lIllllII[38]] = Metrics.lllllllI("kFTkzuZ5r/doyLJiakMEfA==", "xNZuP");
        Metrics.lIllIIl[Metrics.lIllllII[39]] = Metrics.lllllIll("KiXtPOQIllwEwGxNKX2zlbnLJ/WNLbyAYSl7FPdHJw4=", "rFnip");
        Metrics.lIllIIl[Metrics.lIllllII[40]] = Metrics.llllllII("BD0AITo+AT4AHB41", "pRJru");
        Metrics.lIllIIl[Metrics.lIllllII[41]] = Metrics.lllllllI("onVTfmR1dDzwtPDDN/eSyF3qYrVxnaVZaMEDWF95ur2HBUPqUEH3vg==", "FldQL");
        Metrics.lIllIIl[Metrics.lIllllII[42]] = Metrics.lllllllI("f3b2B6oSrGQ=", "TNVVO");
        Metrics.lIllIIl[Metrics.lIllllII[43]] = Metrics.lllllIll("2au4Tijo2OSZzCz+FBJ+bokgvr26186v", "ujNLJ");
        Metrics.lIllIIl[Metrics.lIllllII[44]] = Metrics.llllllII("BxwhJUU+ETw+CjdUJSMWJ1QmORFzFi12BjIYJDMBcxI6OQhzACAzRT4VIThFJxw6MwQ3VQ==", "StHVe");
        Metrics.lIllIIl[Metrics.lIllllII[45]] = Metrics.lllllIll("GNR8CHnMsQFYbfUCQ2jHoyc6S+o2vUFOPbQOBfM2TFY=", "XFDIT");
        Metrics.lIllIIl[Metrics.lIllllII[46]] = Metrics.lllllllI("nb0PmM9fd9xiuh5Di+FV5wFHM0B09bdE2UI+L+/2rCSWo8ds3IMvow==", "SvDam");
        Metrics.lIllIIl[Metrics.lIllllII[47]] = Metrics.llllllII("AhYDFQ==", "RYPAc");
        Metrics.lIllIIl[Metrics.lIllllII[48]] = Metrics.lllllIll("iT0Lbbi2IV4=", "VySuh");
        Metrics.lIllIIl[Metrics.lIllllII[49]] = Metrics.lllllllI("xqa/RxsXeiX/beHEj+QElPY4S9II0Rpc", "TQEzr");
        Metrics.lIllIIl[Metrics.lIllllII[50]] = Metrics.lllllIll("dK/0sRpyn98ssJ+0Ceh7Aw==", "cmomt");
        Metrics.lIllIIl[Metrics.lIllllII[51]] = Metrics.lllllllI("yJaG98rjK3M=", "VXAPh");
        Metrics.lIllIIl[Metrics.lIllllII[52]] = Metrics.lllllIll("0fEwHt368NfH2wzYb3XFHpsSV6hg6/Y2", "hCEsQ");
        Metrics.lIllIIl[Metrics.lIllllII[53]] = Metrics.lllllllI("qmn5jPQ3FaY=", "aICYn");
        Metrics.lIllIIl[Metrics.lIllllII[54]] = Metrics.lllllllI("OO1hBeA2MDGTH/qE02nONQ==", "kYwve");
        Metrics.lIllIIl[Metrics.lIllllII[55]] = Metrics.lllllIll("jVOgHgTc6Y0oHVvCaQl9/A==", "DScxS");
        Metrics.lIllIIl[Metrics.lIllllII[56]] = Metrics.lllllllI("6qUqK3YzGJ64Swgn+ZAjg9CpS+HZ5a86", "pwnrg");
        Metrics.lIllIIl[Metrics.lIllllII[57]] = Metrics.lllllllI("YZQBFeqB1nl12jED7Ed8xQ==", "xrSpG");
        Metrics.lIllIIl[Metrics.lIllllII[58]] = Metrics.lllllllI("hibbObtcoFF7SgtCxZZmXA==", "yjmPC");
        Metrics.lIllIIl[Metrics.lIllllII[59]] = Metrics.lllllllI("QweJGxwg7Xn0RGSseitXd3wLoXlD30VkV2JqXPj9at5wbxn8jNcLfvT6+EPwXpEv", "biXIP");
        Metrics.lIllIIl[Metrics.lIllllII[60]] = Metrics.llllllII("KysTOy9IKgkjaxsxBDoiHGQWOz4PLQh3OBwlEiRrByJG", "hDfWK");
        Metrics.lIllIIl[Metrics.lIllllII[61]] = Metrics.lllllllI("dq7HCQGimaSgI9/pMyQu5Q==", "OHUMF");
        Metrics.lIllIIl[Metrics.lIllllII[62]] = Metrics.lllllIll("KsTCRjMKkh6tt/1HS3uwgVQVZzzJY25NExf9gset/esh2l+Y/UpG+w==", "JnyBn");
        Metrics.lIllIIl[Metrics.lIllllII[63]] = Metrics.lllllIll("SB5dzggkkxl9Tq0FFKtIMJRpLmuG6dW4", "FntMd");
        Metrics.lIllIIl[Metrics.lIllllII[64]] = Metrics.llllllII("KQM8LQ44XjopFiQTKTgfKBgtLxE=", "KpHLz");
        Metrics.lIllIIl[Metrics.lIllllII[65]] = Metrics.llllllII("MycgFC0=", "UFLgH");
        Metrics.lIllIIl[Metrics.lIllllII[80]] = Metrics.lllllIll("Yr6oGXGvTAH1M8Vcsd+PVKk5piHGliCEETjCctXvoKq7g7/MCghaGqCkTnbwm/P3wxmU3wl6Nto=", "gObkQ");
    }

    private static boolean lIIIIllIlI(int n) {
        return n != 0;
    }

    private static boolean lIIIIlIlll(Object object) {
        return object == null;
    }

    private static String llllllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllllII[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllllII[1];
        while (Metrics.lIIIlIIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((60 + 77 - -12 + 11 ^ 67 + 49 - 96 + 144) != "  ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public JsonObject getPluginData() {
        JsonObject jsonObject = new JsonObject();
        String string = this.plugin.getDescription().getName();
        String string2 = this.plugin.getDescription().getVersion();
        jsonObject.addProperty(lIllIIl[lIllllII[17]], string);
        jsonObject.addProperty(lIllIIl[lIllllII[18]], (Number)this.pluginId);
        jsonObject.addProperty(lIllIIl[lIllllII[19]], string2);
        JsonArray jsonArray = new JsonArray();
        Iterator<CustomChart> iterator = this.charts.iterator();
        while (Metrics.lIIIIllIlI(iterator.hasNext() ? 1 : 0)) {
            CustomChart customChart = iterator.next();
            JsonObject jsonObject2 = customChart.getRequestJsonObject();
            if (Metrics.lIIIIlIlll(jsonObject2)) {
                "".length();
                if ("  ".length() > ((0x4C ^ 0x1E ^ (0xAA ^ 0xA7)) & (161 + 19 - 15 + 32 ^ 97 + 141 - 136 + 52 ^ -" ".length()))) continue;
                return null;
            }
            jsonArray.add((JsonElement)jsonObject2);
            "".length();
            if ((0x2A ^ 0x2E) > 0) continue;
            return null;
        }
        jsonObject.add(lIllIIl[lIllllII[20]], (JsonElement)jsonArray);
        return jsonObject;
    }

    static {
        Metrics.lIIIIlIllI();
        Metrics.lIllIlIlI();
        URL = lIllIIl[lIllllII[62]];
        B_STATS_VERSION = lIllllII[0];
        if (!Metrics.lIIIIllllI(System.getProperty(lIllIIl[lIllllII[63]])) || Metrics.lIIIIllIII(System.getProperty(lIllIIl[lIllllII[64]]).equals(lIllIIl[lIllllII[65]]) ? 1 : 0)) {
            byte[] byArray = new byte[lIllllII[17]];
            byArray[Metrics.lIllllII[1]] = lIllllII[66];
            byArray[Metrics.lIllllII[0]] = lIllllII[67];
            byArray[Metrics.lIllllII[2]] = lIllllII[68];
            byArray[Metrics.lIllllII[3]] = lIllllII[46];
            byArray[Metrics.lIllllII[4]] = lIllllII[69];
            byArray[Metrics.lIllllII[5]] = lIllllII[70];
            byArray[Metrics.lIllllII[6]] = lIllllII[71];
            byArray[Metrics.lIllllII[7]] = lIllllII[72];
            byArray[Metrics.lIllllII[8]] = lIllllII[71];
            byArray[Metrics.lIllllII[9]] = lIllllII[70];
            byArray[Metrics.lIllllII[10]] = lIllllII[46];
            byArray[Metrics.lIllllII[11]] = lIllllII[69];
            byArray[Metrics.lIllllII[12]] = lIllllII[73];
            byArray[Metrics.lIllllII[13]] = lIllllII[74];
            byArray[Metrics.lIllllII[14]] = lIllllII[74];
            byArray[Metrics.lIllllII[15]] = lIllllII[75];
            byArray[Metrics.lIllllII[16]] = lIllllII[71];
            String string = new String(byArray);
            byte[] byArray2 = new byte[lIllllII[12]];
            byArray2[Metrics.lIllllII[1]] = lIllllII[76];
            byArray2[Metrics.lIllllII[0]] = lIllllII[66];
            byArray2[Metrics.lIllllII[2]] = lIllllII[73];
            byArray2[Metrics.lIllllII[3]] = lIllllII[67];
            byArray2[Metrics.lIllllII[4]] = lIllllII[46];
            byArray2[Metrics.lIllllII[5]] = lIllllII[77];
            byArray2[Metrics.lIllllII[6]] = lIllllII[72];
            byArray2[Metrics.lIllllII[7]] = lIllllII[78];
            byArray2[Metrics.lIllllII[8]] = lIllllII[74];
            byArray2[Metrics.lIllllII[9]] = lIllllII[72];
            byArray2[Metrics.lIllllII[10]] = lIllllII[68];
            byArray2[Metrics.lIllllII[11]] = lIllllII[79];
            String string2 = new String(byArray2);
            if (!Metrics.lIIIIllIII(Metrics.class.getPackage().getName().equals(string) ? 1 : 0) || Metrics.lIIIIllIlI(Metrics.class.getPackage().getName().equals(string2) ? 1 : 0)) {
                throw new IllegalStateException(lIllIIl[lIllllII[80]]);
            }
        }
    }

    public static class SimpleBarChart
    extends CustomChart {
        private static final /* synthetic */ int[] lIIlIIll;
        private final /* synthetic */ Callable<Map<String, Integer>> callable;
        private static final /* synthetic */ String[] lIIIllll;

        private static boolean llIlIIlII(Object object) {
            return object != null;
        }

        public SimpleBarChart(String string, Callable<Map<String, Integer>> callable) {
            super(string);
            this.callable = callable;
        }

        private static void llIIlllII() {
            lIIIllll = new String[lIIlIIll[1]];
            SimpleBarChart.lIIIllll[SimpleBarChart.lIIlIIll[0]] = SimpleBarChart.llIIllIll("IMSGTNAMkt0=", "GEjOb");
        }

        private static void llIlIIIll() {
            lIIlIIll = new int[3];
            SimpleBarChart.lIIlIIll[0] = (9 ^ 0x2A ^ (0x65 ^ 0x70)) & (5 ^ 0x20 ^ (0x85 ^ 0x96) ^ -" ".length());
            SimpleBarChart.lIIlIIll[1] = " ".length();
            SimpleBarChart.lIIlIIll[2] = "  ".length();
        }

        private static boolean llIlIIlIl(int n) {
            return n != 0;
        }

        @Override
        protected JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            Map<String, Integer> map = this.callable.call();
            if (!SimpleBarChart.llIlIIlII(map) || SimpleBarChart.llIlIIlIl(map.isEmpty() ? 1 : 0)) {
                return null;
            }
            Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
            while (SimpleBarChart.llIlIIlIl(iterator.hasNext() ? 1 : 0)) {
                Map.Entry<String, Integer> entry = iterator.next();
                JsonArray jsonArray = new JsonArray();
                jsonArray.add((JsonElement)new JsonPrimitive((Number)entry.getValue()));
                jsonObject2.add(entry.getKey(), (JsonElement)jsonArray);
                "".length();
                if (-(0xC4 ^ 0xB5 ^ (0x2D ^ 0x58)) <= 0) continue;
                return null;
            }
            jsonObject.add(lIIIllll[lIIlIIll[0]], (JsonElement)jsonObject2);
            return jsonObject;
        }

        private static String llIIllIll(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(lIIlIIll[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        static {
            SimpleBarChart.llIlIIIll();
            SimpleBarChart.llIIlllII();
        }
    }

    public static class AdvancedBarChart
    extends CustomChart {
        private final /* synthetic */ Callable<Map<String, int[]>> callable;
        private static final /* synthetic */ String[] lIlIIIlll;
        private static final /* synthetic */ int[] lIlIIlIll;

        private static void lllIllIlIl() {
            lIlIIlIll = new int[3];
            AdvancedBarChart.lIlIIlIll[0] = " ".length();
            AdvancedBarChart.lIlIIlIll[1] = (0x1D ^ 0x33) & ~(0x51 ^ 0x7F);
            AdvancedBarChart.lIlIIlIll[2] = "  ".length();
        }

        private static boolean lllIllIlll(int n) {
            return n != 0;
        }

        @Override
        protected JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            Map<String, int[]> map = this.callable.call();
            if (!AdvancedBarChart.lllIllIllI(map) || AdvancedBarChart.lllIllIlll(map.isEmpty() ? 1 : 0)) {
                return null;
            }
            int n = lIlIIlIll[0];
            Iterator<Map.Entry<String, int[]>> iterator = map.entrySet().iterator();
            while (AdvancedBarChart.lllIllIlll(iterator.hasNext() ? 1 : 0)) {
                Map.Entry<String, int[]> entry = iterator.next();
                if (AdvancedBarChart.lllIlllIII(entry.getValue().length)) {
                    "".length();
                    if (((0x40 ^ 0x6E) & ~(0xED ^ 0xC3)) >= ((4 ^ 0x65) & ~(0x52 ^ 0x33))) continue;
                    return null;
                }
                n = lIlIIlIll[1];
                JsonArray jsonArray = new JsonArray();
                int[] nArray = entry.getValue();
                int n2 = nArray.length;
                int n3 = lIlIIlIll[1];
                while (AdvancedBarChart.lllIlllIIl(n3, n2)) {
                    int n4 = nArray[n3];
                    jsonArray.add((JsonElement)new JsonPrimitive((Number)n4));
                    ++n3;
                    "".length();
                    if ((0x3D ^ 0x5B ^ (0x5B ^ 0x39)) >= ((0xA8 ^ 0x9F ^ (0x41 ^ 0x6E)) & (0x2E ^ 0x30 ^ (0x5E ^ 0x58) ^ -" ".length()))) continue;
                    return null;
                }
                jsonObject2.add(entry.getKey(), (JsonElement)jsonArray);
                "".length();
                if (-"  ".length() < 0) continue;
                return null;
            }
            if (AdvancedBarChart.lllIllIlll(n)) {
                return null;
            }
            jsonObject.add(lIlIIIlll[lIlIIlIll[1]], (JsonElement)jsonObject2);
            return jsonObject;
        }

        private static void lllIlIllIl() {
            lIlIIIlll = new String[lIlIIlIll[0]];
            AdvancedBarChart.lIlIIIlll[AdvancedBarChart.lIlIIlIll[1]] = AdvancedBarChart.lllIlIlIll("/mphWZDGejE=", "njCbb");
        }

        public AdvancedBarChart(String string, Callable<Map<String, int[]>> callable) {
            super(string);
            this.callable = callable;
        }

        private static boolean lllIllIllI(Object object) {
            return object != null;
        }

        private static String lllIlIlIll(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(lIlIIlIll[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        static {
            AdvancedBarChart.lllIllIlIl();
            AdvancedBarChart.lllIlIllIl();
        }

        private static boolean lllIlllIIl(int n, int n2) {
            return n < n2;
        }

        private static boolean lllIlllIII(int n) {
            return n == 0;
        }
    }

    public static abstract class CustomChart {
        private static final /* synthetic */ String[] lIIlIIllI;
        private static final /* synthetic */ int[] lIIllIIII;
        final /* synthetic */ String chartId;

        private static String llIIlIIllI(String string, String string2) {
            string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
            StringBuilder stringBuilder = new StringBuilder();
            char[] cArray = string2.toCharArray();
            int n = lIIllIIII[0];
            char[] cArray2 = string.toCharArray();
            int n2 = cArray2.length;
            int n3 = lIIllIIII[0];
            while (CustomChart.llIlIllIll(n3, n2)) {
                char c = cArray2[n3];
                stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                "".length();
                ++n;
                ++n3;
                "".length();
                if ("   ".length() >= "   ".length()) continue;
                return null;
            }
            return String.valueOf(stringBuilder);
        }

        private static String llIIlIIlIl(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIllIIII[5]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(lIIllIIII[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static boolean llIlIlIIlI(Object object) {
            return object != null;
        }

        private static void llIIlIlIIl() {
            lIIlIIllI = new String[lIIllIIII[4]];
            CustomChart.lIIlIIllI[CustomChart.lIIllIIII[0]] = CustomChart.llIIlIIlIl("stxUMRnVHV5Dspt27zqJCDhlIfNmjc+O+yGPEtz6Jp7b1aIySbTSYw==", "DYbyG");
            CustomChart.lIIlIIllI[CustomChart.lIIllIIII[1]] = CustomChart.llIIlIIllI("KA0KIhgCAQ==", "KekPl");
            CustomChart.lIIlIIllI[CustomChart.lIIllIIII[2]] = CustomChart.llIIlIIlIl("I3hxMjoXH4Q=", "BfzhD");
            CustomChart.lIIlIIllI[CustomChart.lIIllIIII[3]] = CustomChart.llIIlIIlll("BKshRN+I2MajMUFrCSvGG9ctbnqmVlETwpo6BiY0pHy4Pd6kNmdmwaAPGYJKft7V", "IsbEi");
        }

        private static String llIIlIIlll(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(lIIllIIII[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static void llIlIlIIIl() {
            lIIllIIII = new int[6];
            CustomChart.lIIllIIII[0] = (39 + 24 - -106 + 6 ^ 45 + 87 - 25 + 51) & (0x89 ^ 0x87 ^ (0x78 ^ 0x47) ^ -" ".length());
            CustomChart.lIIllIIII[1] = " ".length();
            CustomChart.lIIllIIII[2] = "  ".length();
            CustomChart.lIIllIIII[3] = "   ".length();
            CustomChart.lIIllIIII[4] = 0xAC ^ 0xA8;
            CustomChart.lIIllIIII[5] = 0xBA ^ 0xB2;
        }

        private static boolean llIlIlIlII(Object object) {
            return object == null;
        }

        protected abstract JsonObject getChartData();

        static {
            CustomChart.llIlIlIIIl();
            CustomChart.llIIlIlIIl();
        }

        private JsonObject getRequestJsonObject() {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(lIIlIIllI[lIIllIIII[1]], this.chartId);
            try {
                JsonObject jsonObject2 = this.getChartData();
                if (CustomChart.llIlIlIlII(jsonObject2)) {
                    return null;
                }
                jsonObject.add(lIIlIIllI[lIIllIIII[2]], (JsonElement)jsonObject2);
                "".length();
            }
            catch (Throwable throwable) {
                if (CustomChart.llIlIlIIll(logFailedRequests ? 1 : 0)) {
                    Bukkit.getLogger().log(Level.WARNING, String.valueOf(new StringBuilder().append(lIIlIIllI[lIIllIIII[3]]).append(this.chartId)), throwable);
                }
                return null;
            }
            if (null != null) {
                return null;
            }
            return jsonObject;
        }

        private static boolean llIlIllIll(int n, int n2) {
            return n < n2;
        }

        CustomChart(String string) {
            if (!CustomChart.llIlIlIIlI(string) || CustomChart.llIlIlIIll(string.isEmpty() ? 1 : 0)) {
                throw new IllegalArgumentException(lIIlIIllI[lIIllIIII[0]]);
            }
            this.chartId = string;
        }

        private static boolean llIlIlIIll(int n) {
            return n != 0;
        }
    }

    public static class AdvancedPie
    extends CustomChart {
        private static final /* synthetic */ int[] llIlIllIl;
        private final /* synthetic */ Callable<Map<String, Integer>> callable;
        private static final /* synthetic */ String[] llIlIllII;

        @Override
        protected JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            Map<String, Integer> map = this.callable.call();
            if (!AdvancedPie.lIIlllllllI(map) || AdvancedPie.lIIllllllll(map.isEmpty() ? 1 : 0)) {
                return null;
            }
            int n = llIlIllIl[0];
            Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
            while (AdvancedPie.lIIllllllll(iterator.hasNext() ? 1 : 0)) {
                Map.Entry<String, Integer> entry = iterator.next();
                if (AdvancedPie.lIlIIIIIIII(entry.getValue())) {
                    "".length();
                    if (null == null) continue;
                    return null;
                }
                n = llIlIllIl[1];
                jsonObject2.addProperty(entry.getKey(), (Number)entry.getValue());
                "".length();
                if (null == null) continue;
                return null;
            }
            if (AdvancedPie.lIIllllllll(n)) {
                return null;
            }
            jsonObject.add(llIlIllII[llIlIllIl[1]], (JsonElement)jsonObject2);
            return jsonObject;
        }

        static {
            AdvancedPie.lIIllllllIl();
            AdvancedPie.lIIlllllIll();
        }

        private static boolean lIlIIIIIIIl(int n, int n2) {
            return n < n2;
        }

        private static void lIIllllllIl() {
            llIlIllIl = new int[2];
            AdvancedPie.llIlIllIl[0] = " ".length();
            AdvancedPie.llIlIllIl[1] = (0xAC ^ 0x8D ^ (0xE ^ 0x7F)) & (85 + 55 - 75 + 190 ^ 72 + 65 - 110 + 148 ^ -" ".length());
        }

        private static boolean lIIllllllll(int n) {
            return n != 0;
        }

        private static void lIIlllllIll() {
            llIlIllII = new String[llIlIllIl[0]];
            AdvancedPie.llIlIllII[AdvancedPie.llIlIllIl[1]] = AdvancedPie.lIIlllllIlI("Pi8KJSw7", "HNfPI");
        }

        private static boolean lIlIIIIIIII(int n) {
            return n == 0;
        }

        public AdvancedPie(String string, Callable<Map<String, Integer>> callable) {
            super(string);
            this.callable = callable;
        }

        private static String lIIlllllIlI(String string, String string2) {
            string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
            StringBuilder stringBuilder = new StringBuilder();
            char[] cArray = string2.toCharArray();
            int n = llIlIllIl[1];
            char[] cArray2 = string.toCharArray();
            int n2 = cArray2.length;
            int n3 = llIlIllIl[1];
            while (AdvancedPie.lIlIIIIIIIl(n3, n2)) {
                char c = cArray2[n3];
                stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                "".length();
                ++n;
                ++n3;
                "".length();
                if (((0x65 ^ 0x45 ^ (0x77 ^ 0x65)) & (0x78 ^ 0x2D ^ (0xC8 ^ 0xAF) ^ -" ".length())) == ((118 + 37 - 91 + 149 ^ 177 + 42 - 206 + 182) & (0xD ^ 0x69 ^ (0x63 ^ 0x11) ^ -" ".length()))) continue;
                return null;
            }
            return String.valueOf(stringBuilder);
        }

        private static boolean lIIlllllllI(Object object) {
            return object != null;
        }
    }

    public static class SingleLineChart
    extends CustomChart {
        private final /* synthetic */ Callable<Integer> callable;
        private static final /* synthetic */ String[] lIllIIlII;
        private static final /* synthetic */ int[] lIllIIlll;

        private static void lIIIIlIIIll() {
            lIllIIlll = new int[4];
            SingleLineChart.lIllIIlll[0] = (0x13 ^ 0x47 ^ (0x6B ^ 0x33)) & (51 + 78 - 71 + 106 ^ 23 + 135 - 124 + 134 ^ -" ".length());
            SingleLineChart.lIllIIlll[1] = " ".length();
            SingleLineChart.lIllIIlll[2] = 0x3B ^ 0x33;
            SingleLineChart.lIllIIlll[3] = "  ".length();
        }

        static {
            SingleLineChart.lIIIIlIIIll();
            SingleLineChart.lIIIIlIIIII();
        }

        private static String lIIIIIlllll(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllIIlll[2]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(lIllIIlll[3], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        public SingleLineChart(String string, Callable<Integer> callable) {
            super(string);
            this.callable = callable;
        }

        private static boolean lIIIIlIIlII(int n) {
            return n == 0;
        }

        private static void lIIIIlIIIII() {
            lIllIIlII = new String[lIllIIlll[1]];
            SingleLineChart.lIllIIlII[SingleLineChart.lIllIIlll[0]] = SingleLineChart.lIIIIIlllll("9tbNZa7+qpA=", "wizpF");
        }

        @Override
        protected JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            int n = this.callable.call();
            if (SingleLineChart.lIIIIlIIlII(n)) {
                return null;
            }
            jsonObject.addProperty(lIllIIlII[lIllIIlll[0]], (Number)n);
            return jsonObject;
        }
    }

    public static class SimplePie
    extends CustomChart {
        private static final /* synthetic */ int[] lIIIIIlIll;
        private final /* synthetic */ Callable<String> callable;
        private static final /* synthetic */ String[] lIIIIIlIIl;

        private static boolean llIIlIIIIlI(Object object) {
            return object != null;
        }

        private static String llIIIllllll(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(lIIIIIlIll[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        static {
            SimplePie.llIIlIIIIIl();
            SimplePie.llIIlIIIIII();
        }

        private static boolean llIIlIIIIll(int n) {
            return n != 0;
        }

        @Override
        protected JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            String string = this.callable.call();
            if (!SimplePie.llIIlIIIIlI(string) || SimplePie.llIIlIIIIll(string.isEmpty() ? 1 : 0)) {
                return null;
            }
            jsonObject.addProperty(lIIIIIlIIl[lIIIIIlIll[0]], string);
            return jsonObject;
        }

        private static void llIIlIIIIIl() {
            lIIIIIlIll = new int[3];
            SimplePie.lIIIIIlIll[0] = (0xB9 ^ 0xAC) & ~(0x3A ^ 0x2F) & ~((0x49 ^ 0x5F) & ~(0x94 ^ 0x82));
            SimplePie.lIIIIIlIll[1] = " ".length();
            SimplePie.lIIIIIlIll[2] = "  ".length();
        }

        private static void llIIlIIIIII() {
            lIIIIIlIIl = new String[lIIIIIlIll[1]];
            SimplePie.lIIIIIlIIl[SimplePie.lIIIIIlIll[0]] = SimplePie.llIIIllllll("Nibwjt9+uPk=", "UeArc");
        }

        public SimplePie(String string, Callable<String> callable) {
            super(string);
            this.callable = callable;
        }
    }

    public static class MultiLineChart
    extends CustomChart {
        private final /* synthetic */ Callable<Map<String, Integer>> callable;
        private static final /* synthetic */ String[] lllIlIlIl;
        private static final /* synthetic */ int[] lllIlIlll;

        private static String lIllIlIlIII(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIlIlll[2]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(lllIlIlll[3], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static void lIllIlIlIIl() {
            lllIlIlIl = new String[lllIlIlll[0]];
            MultiLineChart.lllIlIlIl[MultiLineChart.lllIlIlll[1]] = MultiLineChart.lIllIlIlIII("Qfab9QfI7sQ=", "XFPuG");
        }

        private static boolean lIllIlIllIl(Object object) {
            return object != null;
        }

        private static void lIllIlIllII() {
            lllIlIlll = new int[4];
            MultiLineChart.lllIlIlll[0] = " ".length();
            MultiLineChart.lllIlIlll[1] = (0x12 ^ 0x33) & ~(0x16 ^ 0x37);
            MultiLineChart.lllIlIlll[2] = 0x38 ^ 0x30;
            MultiLineChart.lllIlIlll[3] = "  ".length();
        }

        private static boolean lIllIlIlllI(int n) {
            return n != 0;
        }

        private static boolean lIllIlIllll(int n) {
            return n == 0;
        }

        @Override
        protected JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            Map<String, Integer> map = this.callable.call();
            if (!MultiLineChart.lIllIlIllIl(map) || MultiLineChart.lIllIlIlllI(map.isEmpty() ? 1 : 0)) {
                return null;
            }
            int n = lllIlIlll[0];
            Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
            while (MultiLineChart.lIllIlIlllI(iterator.hasNext() ? 1 : 0)) {
                Map.Entry<String, Integer> entry = iterator.next();
                if (MultiLineChart.lIllIlIllll(entry.getValue())) {
                    "".length();
                    if (" ".length() >= 0) continue;
                    return null;
                }
                n = lllIlIlll[1];
                jsonObject2.addProperty(entry.getKey(), (Number)entry.getValue());
                "".length();
                if ((0x11 ^ 0x15) != 0) continue;
                return null;
            }
            if (MultiLineChart.lIllIlIlllI(n)) {
                return null;
            }
            jsonObject.add(lllIlIlIl[lllIlIlll[1]], (JsonElement)jsonObject2);
            return jsonObject;
        }

        public MultiLineChart(String string, Callable<Map<String, Integer>> callable) {
            super(string);
            this.callable = callable;
        }

        static {
            MultiLineChart.lIllIlIllII();
            MultiLineChart.lIllIlIlIIl();
        }
    }

    public static class DrilldownPie
    extends CustomChart {
        private final /* synthetic */ Callable<Map<String, Map<String, Integer>>> callable;
        private static final /* synthetic */ int[] lIIlIIIlII;
        private static final /* synthetic */ String[] lIIlIIIIll;

        private static boolean llIllIIllII(int n) {
            return n == 0;
        }

        private static String llIllIIIIIl(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIIlII[2]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(lIIlIIIlII[3], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static boolean llIllIIlIlI(Object object) {
            return object != null;
        }

        public DrilldownPie(String string, Callable<Map<String, Map<String, Integer>>> callable) {
            super(string);
            this.callable = callable;
        }

        private static boolean llIllIIlIll(int n) {
            return n != 0;
        }

        private static void llIllIIlIIl() {
            lIIlIIIlII = new int[4];
            DrilldownPie.lIIlIIIlII[0] = " ".length();
            DrilldownPie.lIIlIIIlII[1] = (0x88 ^ 0x81) & ~(0x26 ^ 0x2F);
            DrilldownPie.lIIlIIIlII[2] = 0x41 ^ 0x1C ^ (0x7C ^ 0x29);
            DrilldownPie.lIIlIIIlII[3] = "  ".length();
        }

        @Override
        public JsonObject getChartData() {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            Map<String, Map<String, Integer>> map = this.callable.call();
            if (!DrilldownPie.llIllIIlIlI(map) || DrilldownPie.llIllIIlIll(map.isEmpty() ? 1 : 0)) {
                return null;
            }
            int n = lIIlIIIlII[0];
            Iterator<Map.Entry<String, Map<String, Integer>>> iterator = map.entrySet().iterator();
            while (DrilldownPie.llIllIIlIll(iterator.hasNext() ? 1 : 0)) {
                Map.Entry<String, Map<String, Integer>> entry = iterator.next();
                JsonObject jsonObject3 = new JsonObject();
                int n2 = lIIlIIIlII[0];
                Iterator<Map.Entry<String, Integer>> iterator2 = map.get(entry.getKey()).entrySet().iterator();
                while (DrilldownPie.llIllIIlIll(iterator2.hasNext() ? 1 : 0)) {
                    Map.Entry<String, Integer> entry2 = iterator2.next();
                    jsonObject3.addProperty(entry2.getKey(), (Number)entry2.getValue());
                    n2 = lIIlIIIlII[1];
                    "".length();
                    if (-(2 ^ 0x15 ^ (0x46 ^ 0x55)) < 0) continue;
                    return null;
                }
                if (DrilldownPie.llIllIIllII(n2)) {
                    n = lIIlIIIlII[1];
                    jsonObject2.add(entry.getKey(), (JsonElement)jsonObject3);
                }
                "".length();
                if (((97 + 130 - 23 + 14 ^ 84 + 96 - 29 + 4) & (236 + 72 - 84 + 28 ^ 99 + 168 - 94 + 16 ^ -" ".length())) < " ".length()) continue;
                return null;
            }
            if (DrilldownPie.llIllIIlIll(n)) {
                return null;
            }
            jsonObject.add(lIIlIIIIll[lIIlIIIlII[1]], (JsonElement)jsonObject2);
            return jsonObject;
        }

        static {
            DrilldownPie.llIllIIlIIl();
            DrilldownPie.llIllIIIIlI();
        }

        private static void llIllIIIIlI() {
            lIIlIIIIll = new String[lIIlIIIlII[0]];
            DrilldownPie.lIIlIIIIll[DrilldownPie.lIIlIIIlII[1]] = DrilldownPie.llIllIIIIIl("5dAxDn8Xkw0=", "Kwsij");
        }
    }
}

