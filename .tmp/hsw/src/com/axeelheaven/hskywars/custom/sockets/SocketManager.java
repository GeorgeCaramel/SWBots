/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.plugin.Plugin
 *  org.json.simple.JSONObject
 *  org.json.simple.parser.JSONParser
 *  org.json.simple.parser.ParseException
 */
package com.axeelheaven.hskywars.custom.sockets;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class SocketManager {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ String host;
    private /* synthetic */ Socket socket;
    private final /* synthetic */ String server;
    private final /* synthetic */ HashMap<String, String> lastMessages;
    private static final /* synthetic */ String[] ll;
    private final /* synthetic */ int port;
    private static final /* synthetic */ int[] lIlII;

    public synchronized JSONObject getData(Arena arena) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put((Object)ll[lIlII[8]], (Object)arena.getName());
        "".length();
        jSONObject.put((Object)ll[lIlII[9]], (Object)arena.getMaxPlayers());
        "".length();
        jSONObject.put((Object)ll[lIlII[10]], (Object)arena.getMinPlayers());
        "".length();
        jSONObject.put((Object)ll[lIlII[11]], (Object)arena.getPlayers().size());
        "".length();
        jSONObject.put((Object)ll[lIlII[12]], (Object)arena.getArenaState().toString());
        "".length();
        jSONObject.put((Object)ll[lIlII[13]], (Object)arena.getArenaType().toString());
        "".length();
        jSONObject.put((Object)ll[lIlII[14]], (Object)this.server);
        "".length();
        return jSONObject;
    }

    static {
        SocketManager.lllIl();
        SocketManager.llIll();
    }

    public synchronized boolean update(String string) {
        try {
            Socket socket = this.getSocket();
            if (SocketManager.lllll(socket)) {
                this.plugin.getArenaManager().getArenas().values().forEach(arena -> {
                    this.lastMessages.put(arena.getName(), ll[lIlII[20]]);
                    "".length();
                });
                return lIlII[0];
            }
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            objectOutputStream.writeObject(String.valueOf(new StringBuilder().append(ll[lIlII[6]]).append(string)));
            objectOutputStream.close();
            this.log(string);
            return lIlII[1];
        }
        catch (IOException iOException) {
            this.log(String.valueOf(new StringBuilder().append(ll[lIlII[7]]).append(iOException.getMessage())));
            return lIlII[0];
        }
    }

    public SocketManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.lastMessages = new HashMap();
        this.port = hSkyWars.getSettings().getInt(ll[lIlII[0]]);
        this.host = hSkyWars.getSettings().getString(ll[lIlII[1]]);
        this.server = hSkyWars.getSettings().getString(ll[lIlII[2]], ll[lIlII[3]]);
        if (SocketManager.llllI(hSkyWars.getGameManager().isBungeemode() ? 1 : 0)) {
            return;
        }
        hSkyWars.getArenaManager().getArenas().values().forEach(arena -> {
            this.lastMessages.put(arena.getName(), ll[lIlII[22]]);
            "".length();
        });
        this.start();
    }

    private static boolean lllll(Object object) {
        return object == null;
    }

    private static String I(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void llIll() {
        ll = new String[lIlII[23]];
        SocketManager.ll[SocketManager.lIlII[0]] = SocketManager.I("KwIndZDlEDlmJXWh5ZM8uA==", "LRLdF");
        SocketManager.ll[SocketManager.lIlII[1]] = SocketManager.I("kpJGzZlRnm9IR7cGkQJr1Q==", "pXJLr");
        SocketManager.ll[SocketManager.lIlII[2]] = SocketManager.I("Xfws3qtlyr0LirmR3vbSOGo4iandNeP8", "iiuAC");
        SocketManager.ll[SocketManager.lIlII[3]] = SocketManager.lIll("rGQ+RM5LcqM=", "cFVfp");
        SocketManager.ll[SocketManager.lIlII[4]] = SocketManager.I("t0/hetCzzCRpQdxLWnfntg==", "liryq");
        SocketManager.ll[SocketManager.lIlII[5]] = SocketManager.lIIlI("BA0dYRIxERlhFT8QFCVWPgoMYRQ1RQskGCRfWA==", "PexAv");
        SocketManager.ll[SocketManager.lIlII[6]] = SocketManager.I("9W+PryGpy5QwFTU4kX47Fw==", "BhsKw");
        SocketManager.ll[SocketManager.lIlII[7]] = SocketManager.lIll("mcI4mS8Sdgx5UYfPylOiUaYFLfCg5HUZFYdIlAfxuck=", "BSScO");
        SocketManager.ll[SocketManager.lIlII[8]] = SocketManager.lIIlI("PjE+Hw==", "PPSzS");
        SocketManager.ll[SocketManager.lIlII[9]] = SocketManager.I("UhBOJpFYBrY+QWtEGcmo+g==", "dEdQZ");
        SocketManager.ll[SocketManager.lIlII[10]] = SocketManager.lIIlI("AD82JQoMLz0HFQ==", "mVXuf");
        SocketManager.ll[SocketManager.lIlII[11]] = SocketManager.I("ldsZ6hUcvZk=", "XohBN");
        SocketManager.ll[SocketManager.lIlII[12]] = SocketManager.I("3Rl98md8m5U=", "TctiA");
        SocketManager.ll[SocketManager.lIlII[13]] = SocketManager.lIll("f3tLPohZZ3zxgk+FLcKAoQ==", "msebH");
        SocketManager.ll[SocketManager.lIlII[14]] = SocketManager.lIIlI("PggXETU/", "MmegP");
        SocketManager.ll[SocketManager.lIlII[15]] = SocketManager.I("oQdXfXRFAAdG2nDfpBedA5JDWIwLbpSeIlCg9U3KGazuulAyE/LOHQ==", "ASDGq");
        SocketManager.ll[SocketManager.lIlII[16]] = SocketManager.lIll("iusI9Mg5/TUZ6cIISkVi4Q==", "lvyKx");
        SocketManager.ll[SocketManager.lIlII[18]] = SocketManager.lIll("1KxIKYOx+7BvMaZ7U+BN2w==", "ipnkV");
        SocketManager.ll[SocketManager.lIlII[19]] = SocketManager.I("L9WPzkOyr1Q=", "Pzjur");
        SocketManager.ll[SocketManager.lIlII[20]] = SocketManager.lIIlI("CygDLDEE", "EgGme");
        SocketManager.ll[SocketManager.lIlII[21]] = SocketManager.I("Ud+1IPTEI+M=", "wxwuf");
        SocketManager.ll[SocketManager.lIlII[22]] = SocketManager.lIll("rwxdDCyB3Jg=", "QFhZI");
    }

    public String getValue(String string, String string2) {
        return (String)this.parse(string2).get((Object)string);
    }

    public Socket getSocket() {
        if (!SocketManager.lIIIII(this.socket) || SocketManager.lIIIIl(this.socket.isClosed() ? 1 : 0)) {
            try {
                this.socket = new Socket(this.host, this.port);
                this.socket.setSoTimeout(lIlII[10]);
                "".length();
            }
            catch (IOException iOException) {
                this.log(String.valueOf(new StringBuilder().append(ll[lIlII[15]]).append(iOException.getMessage())));
                this.plugin.getArenaManager().getArenas().values().forEach(arena -> {
                    this.lastMessages.put(arena.getName(), ll[lIlII[19]]);
                    "".length();
                });
                return null;
            }
            if ((0xA6 ^ 0xA2) <= " ".length()) {
                return null;
            }
        }
        return this.socket;
    }

    private static String lIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlII[0];
        while (SocketManager.lIIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x86 ^ 0x94 ^ (0xD4 ^ 0xC2)) > -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean lIIIII(Object object) {
        return object != null;
    }

    private static boolean lIIIll(int n, int n2) {
        return n < n2;
    }

    private JSONObject parse(String string) {
        if (SocketManager.lIIIII(string) && SocketManager.llllI(string.isEmpty() ? 1 : 0)) {
            try {
                return (JSONObject)new JSONParser().parse(string);
            }
            catch (ParseException parseException) {
                parseException.printStackTrace();
            }
        }
        return null;
    }

    private static void lllIl() {
        lIlII = new int[24];
        SocketManager.lIlII[0] = (0xC ^ 0x4D) & ~(8 ^ 0x49);
        SocketManager.lIlII[1] = " ".length();
        SocketManager.lIlII[2] = "  ".length();
        SocketManager.lIlII[3] = "   ".length();
        SocketManager.lIlII[4] = 130 + 76 - 74 + 53 ^ 58 + 172 - 150 + 109;
        SocketManager.lIlII[5] = 0x3B ^ 0x3E;
        SocketManager.lIlII[6] = 0x1E ^ 0x18;
        SocketManager.lIlII[7] = 6 ^ 1;
        SocketManager.lIlII[8] = 0x4F ^ 0x46 ^ " ".length();
        SocketManager.lIlII[9] = 120 + 68 - 134 + 119 ^ 26 + 140 - 84 + 82;
        SocketManager.lIlII[10] = 0x2D ^ 0x27;
        SocketManager.lIlII[11] = 0x35 ^ 0x3E;
        SocketManager.lIlII[12] = 0xEB ^ 0x85 ^ (0xC4 ^ 0xA6);
        SocketManager.lIlII[13] = 0x64 ^ 0x26 ^ (0x4E ^ 1);
        SocketManager.lIlII[14] = 3 ^ 0xD;
        SocketManager.lIlII[15] = 0xBA ^ 0xB5;
        SocketManager.lIlII[16] = 36 + 137 - 19 + 6 ^ 150 + 18 - -5 + 3;
        SocketManager.lIlII[17] = 94 + 3 - 26 + 78 ^ 34 + 26 - 17 + 136;
        SocketManager.lIlII[18] = 0x48 ^ 0x21 ^ (0x21 ^ 0x59);
        SocketManager.lIlII[19] = 0x51 ^ 0x43;
        SocketManager.lIlII[20] = 175 + 52 - 221 + 176 ^ 66 + 68 - 25 + 56;
        SocketManager.lIlII[21] = 0x49 ^ 0x5D;
        SocketManager.lIlII[22] = 0xD1 ^ 0xC4;
        SocketManager.lIlII[23] = 0x3E ^ 0x28;
    }

    private void start() {
        this.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)this.plugin, () -> {
            Iterator<Arena> iterator = this.plugin.getArenaManager().getArenas().values().iterator();
            while (SocketManager.lIIIIl(iterator.hasNext() ? 1 : 0)) {
                Arena arena = iterator.next();
                String string = this.getData(arena).toJSONString();
                if (SocketManager.llllI(this.lastMessages.get(arena.getName()).equals(string) ? 1 : 0)) {
                    this.update(string);
                    "".length();
                    this.lastMessages.put(arena.getName(), string);
                    "".length();
                    "".length();
                    if (-(0x29 ^ 0 ^ (0x35 ^ 0x18)) <= 0) break;
                    return;
                }
                "".length();
                if ("  ".length() != 0) continue;
                return;
            }
        }, 20L, 10L);
        "".length();
    }

    private static boolean llllI(int n) {
        return n == 0;
    }

    public void log(String string) {
        if (SocketManager.lIIIIl(this.plugin.getGameManager().isBungeemode() ? 1 : 0)) {
            Bukkit.getConsoleSender().sendMessage(ChatColor.translateAlternateColorCodes((char)lIlII[17], (String)String.valueOf(new StringBuilder().append(ll[lIlII[18]]).append(string))));
        }
    }

    private static boolean lIIIIl(int n) {
        return n != 0;
    }

    public synchronized void close() {
        if (SocketManager.lIIIII(this.socket)) {
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(this.getSocket().getOutputStream());
                objectOutputStream.writeObject(String.valueOf(new StringBuilder().append(ll[lIlII[16]]).append(this.server)));
                objectOutputStream.close();
                this.socket.close();
                "".length();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            if ("  ".length() < ((0x1A ^ 0x47) & ~(0x78 ^ 0x25))) {
                return;
            }
        }
    }

    public synchronized JSONObject receive(String string) {
        String string2 = null;
        try {
            Socket socket = this.getSocket();
            if (SocketManager.lllll(socket)) {
                this.plugin.getArenaManager().getArenas().values().forEach(arena -> {
                    this.lastMessages.put(arena.getName(), ll[lIlII[21]]);
                    "".length();
                });
                return null;
            }
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream());
            objectOutputStream.writeObject(String.valueOf(new StringBuilder().append(ll[lIlII[4]]).append(string)));
            ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
            string2 = (String)objectInputStream.readObject();
            objectOutputStream.close();
            objectInputStream.close();
            this.log(string);
            "".length();
        }
        catch (IOException | ClassNotFoundException exception) {
            this.log(String.valueOf(new StringBuilder().append(ll[lIlII[5]]).append(exception.getMessage())));
        }
        if (-"  ".length() >= 0) {
            return null;
        }
        return this.parse(string2);
    }
}

