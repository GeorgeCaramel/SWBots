/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.arenas.events;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.events.AnvilRain;
import com.axeelheaven.hskywars.arenas.events.ArrowRain;
import com.axeelheaven.hskywars.arenas.events.Border;
import com.axeelheaven.hskywars.arenas.events.ChestRefill;
import com.axeelheaven.hskywars.arenas.events.Dragon;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.arenas.events.MatchEvent;
import com.axeelheaven.hskywars.arenas.events.Tnt;
import com.axeelheaven.hskywars.arenas.events.Wither;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class EventsManager {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lllIIIlIl;
    private static final /* synthetic */ int[] lllIIlIlI;
    private final /* synthetic */ HashMap<EventType, MatchEvent> arenaEvents;

    private static String lIlIllIlIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIlIlI[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIlIlI[0];
        while (EventsManager.lIlIlllllll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() < "   ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lIlIllllllI() {
        lllIIlIlI = new int[24];
        EventsManager.lllIIlIlI[0] = (0x56 ^ 0x5C ^ (0xDC ^ 0xB4)) & (23 + 50 - -143 + 1 ^ 137 + 60 - 128 + 118 ^ -" ".length());
        EventsManager.lllIIlIlI[1] = " ".length();
        EventsManager.lllIIlIlI[2] = "  ".length();
        EventsManager.lllIIlIlI[3] = "   ".length();
        EventsManager.lllIIlIlI[4] = 0x54 ^ 0x6D ^ (0x6D ^ 0x50);
        EventsManager.lllIIlIlI[5] = 5 ^ 0x2C ^ (0x8C ^ 0xA0);
        EventsManager.lllIIlIlI[6] = 0xC2 ^ 0xC4;
        EventsManager.lllIIlIlI[7] = 155 + 92 - 171 + 93 ^ 109 + 79 - 160 + 146;
        EventsManager.lllIIlIlI[8] = 0x3C ^ 0x34;
        EventsManager.lllIIlIlI[9] = 114 + 51 - -16 + 0 ^ 172 + 145 - 212 + 83;
        EventsManager.lllIIlIlI[10] = 1 ^ 0x45 ^ (0x66 ^ 0x28);
        EventsManager.lllIIlIlI[11] = 0x61 ^ 0xA ^ (0xF6 ^ 0x96);
        EventsManager.lllIIlIlI[12] = 0x56 ^ 0x48 ^ (0x76 ^ 0x64);
        EventsManager.lllIIlIlI[13] = 0x40 ^ 0x4D;
        EventsManager.lllIIlIlI[14] = 7 ^ 0x4D ^ (0x14 ^ 0x50);
        EventsManager.lllIIlIlI[15] = 9 ^ 0x23 ^ (0x68 ^ 0x4D);
        EventsManager.lllIIlIlI[16] = 6 ^ 0xC ^ (0x67 ^ 0x7D);
        EventsManager.lllIIlIlI[17] = 0x7B ^ 0x6A;
        EventsManager.lllIIlIlI[18] = 0x6B ^ 0x79;
        EventsManager.lllIIlIlI[19] = 0x7C ^ 0x6F;
        EventsManager.lllIIlIlI[20] = 0x82 ^ 0x96;
        EventsManager.lllIIlIlI[21] = 0x48 ^ 0x5D;
        EventsManager.lllIIlIlI[22] = 0xA2 ^ 0xB4;
        EventsManager.lllIIlIlI[23] = 0xB0 ^ 0xB5 ^ (1 ^ 0x13);
    }

    public EventsManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.arenaEvents = new HashMap();
        this.arenaEvents.put(EventType.REFILL, new ChestRefill(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[0]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[1]])));
        "".length();
        this.arenaEvents.put(EventType.ANVILRAIN, new AnvilRain(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[2]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[3]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[4]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[5]])));
        "".length();
        this.arenaEvents.put(EventType.ARROWRAIN, new ArrowRain(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[6]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[7]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[8]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[9]])));
        "".length();
        this.arenaEvents.put(EventType.DRAGON, new Dragon(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[10]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[11]])));
        "".length();
        this.arenaEvents.put(EventType.WITHER, new Wither(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[12]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[13]])));
        "".length();
        this.arenaEvents.put(EventType.TNT, new Tnt(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[14]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[15]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[16]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[17]])));
        "".length();
        this.arenaEvents.put(EventType.BORDER, new Border(this.plugin, this.plugin.getSettings().getBoolean(lllIIIlIl[lllIIlIlI[18]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[19]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[20]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[21]]), this.plugin.getSettings().getInt(lllIIIlIl[lllIIlIlI[22]])));
        "".length();
    }

    static {
        EventsManager.lIlIllllllI();
        EventsManager.lIlIllllIII();
    }

    private static void lIlIllllIII() {
        lllIIIlIl = new String[lllIIlIlI[23]];
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[0]] = EventsManager.lIlIllIIIIl("AC1z1J7D4Cfboo8f7WTusjX4mXNFRPpE09GtXpmcX3SH4S5rVUSfCdH5rLR25Lzb", "ifzla");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[1]] = EventsManager.lIlIllIIIIl("6qO3at5LDFGpIVQdI5wZc7T1QkANyr5JhgF/2v5pp3KqWwqxhDXk+NHY7TKpT7FS", "mbZhb");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[2]] = EventsManager.lIlIllIIIIl("Ghco+4wo6MVsWYhA3fs6X6GKhoICUhctko9dPq1PFvKBB03BMwUY33rS7D5DXcwy", "ilSAl");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[3]] = EventsManager.lIlIllIIIIl("2CH3gdgKFnVUS0GgWP+sKVF/zfXVxtf1uaGMm5WYp3mxzi4Ch26yvrHSel+Os23v", "TpsPP");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[4]] = EventsManager.lIlIllIIIIl("CwRWHwDAY5GAdg/GLiUOLnZz9yniO0Qcq/V2zUg1cqUMoqbMPrmv1cNkJI4VCBGA7HcxSJKOPsc=", "tyZXf");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[5]] = EventsManager.lIlIllIlIII("HgAlEQQWERwGHg4AMF4UDAAtBC4JADcEGBQCMF4QFBMqHAMbDC1eFQ8XIgQYFQs=", "zeCpq");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[6]] = EventsManager.lIlIllIlIIl("SQq0fJJGiCGSYqUksgn6/KMQ5OClNZjS0n+5Z9QcXE7iy/DlJDk0dLDA2mMemhE/", "yDSNw");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[7]] = EventsManager.lIlIllIlIII("Ih8pDSMqDhAaOTIfPEIzMB8hGAk1HzsYPygdPEI3NAggGyQnEyFCJSMZIAIyNQ==", "FzOlV");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[8]] = EventsManager.lIlIllIlIII("ChcoDgYCBhEZHBoXPUEWGBcgGywdFzobGgAVPUESHAAhGAEPGyBBAwsAERwWDR0gCw==", "nrNos");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[9]] = EventsManager.lIlIllIIIIl("MGEaTCUOhicv1nXeeEyMuZv9ll9YbFv5V0xacu2LIUbl37+vO2cma302OnK2a8Rq", "uwwJs");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[10]] = EventsManager.lIlIllIlIIl("YP5pTRVPGHMyrLtjTbZY6jLkK5pF0rLU1+FI1OuMbuDrNKr4+GymiydrEg0KUEoA", "KapSI");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[11]] = EventsManager.lIlIllIlIIl("SGTNlx4FGvCfkNroToQjygIisK/no9S1HCsbqSiXIPW1S3ks6bApi7zVlBl3c5em", "WZAbS");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[12]] = EventsManager.lIlIllIlIIl("eVDZk5XNcYbKRL6uuNfbfSXuyf2PYgh5MhwG+lvNzsPsPzf9ELE2WLkCJFO5GIHe", "vaLYD");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[13]] = EventsManager.lIlIllIIIIl("pOeNnpYY7eDZ231keigoED32IteIwNHLc5L0nYnpc+YBYhqkfudT97M9XpEbRWNh", "QRYCC");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[14]] = EventsManager.lIlIllIlIII("HQQXEjoVFS4FIA0EAl0qDwQfBxAKBAUHJhcGAl07FxVfASoJBBAH", "yaqsO");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[15]] = EventsManager.lIlIllIIIIl("s1AQoJv0IoyW+LYprntEcLU/2OAlpGcSsWKdhGiTyoxwydP0TWGEN9L8ciokzDz3", "psmBx");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[16]] = EventsManager.lIlIllIlIII("AgoJJTkKGzAyIxIKHGopEAoBMBMVChswJQgIHGo4CBtBNCkUMBwhLwkBCw==", "fooDL");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[17]] = EventsManager.lIlIllIlIII("FxMzNy0fAgogNwcTJng9BRM7IgcAEyEiMR0RJngsHQJ7Mi0BFyE/Nx0=", "svUVX");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[18]] = EventsManager.lIlIllIIIIl("ksHNZm2j0xSXlYAf4D6XTYzCGx/4bfqkgYYjRzesbdaMndi/wbO0RudTdylW21sN", "BVNyr");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[19]] = EventsManager.lIlIllIIIIl("VU1iJwPxMLwmmXY6LZd04pXfGxXrVYPldjH9NtWTTLCXpTGtO2TZzW126RqFYsOq", "yFFVY");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[20]] = EventsManager.lIlIllIlIIl("0QryV/Xmn8hcWTWCpPhGvrFTNFCcyZsn+3OljPn2S5fawopbclj93HZeIHRzGtM9", "iNmae");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[21]] = EventsManager.lIlIllIIIIl("1TbRGJgXPUA6I3lNmRWhqccn/nU2A6iL5hhxzXGSgm/R+ecEjtsHxRtGJ14Tl/dW", "uaeSj");
        EventsManager.lllIIIlIl[EventsManager.lllIIlIlI[22]] = EventsManager.lIlIllIIIIl("C/ApQsrJnrvw66vy7t9Hgp7DsjX4MUXnb+SII/NMXettpsEvfhJ0dRtA66f1ZNpzOVkyWAXxYT8=", "CWPIP");
    }

    private static String lIlIllIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public HashMap<EventType, MatchEvent> getArenaEvents() {
        return this.arenaEvents;
    }

    private static String lIlIllIlIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIlIlI[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIlIlI[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlIlllllll(int n, int n2) {
        return n < n2;
    }
}

