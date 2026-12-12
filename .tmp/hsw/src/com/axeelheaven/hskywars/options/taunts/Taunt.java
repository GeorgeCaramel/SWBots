/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.entity.PlayerDeathEvent
 */
package com.axeelheaven.hskywars.options.taunts;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.PlayerDeathEvent;

public class Taunt {
    private static final /* synthetic */ int[] llIIllIIl;
    private final /* synthetic */ int price;
    private final /* synthetic */ boolean permission;
    private static final /* synthetic */ String[] llIIIllIl;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<String, HashMap<String, String>> taunts;
    private final /* synthetic */ String name;

    private String getEntityName(Entity entity) {
        switch (1.$SwitchMap$org$bukkit$entity$EntityType[entity.getType().ordinal()]) {
            case 1: {
                return llIIIllIl[llIIllIIl[14]];
            }
            case 2: {
                return llIIIllIl[llIIllIIl[15]];
            }
            case 3: {
                return llIIIllIl[llIIllIIl[16]];
            }
            case 4: {
                return llIIIllIl[llIIllIIl[17]];
            }
            case 5: {
                return llIIIllIl[llIIllIIl[18]];
            }
            case 6: {
                return llIIIllIl[llIIllIIl[19]];
            }
            case 7: {
                return llIIIllIl[llIIllIIl[20]];
            }
            case 8: {
                return llIIIllIl[llIIllIIl[21]];
            }
            case 9: {
                return llIIIllIl[llIIllIIl[22]];
            }
            case 10: {
                return llIIIllIl[llIIllIIl[23]];
            }
            case 11: {
                return llIIIllIl[llIIllIIl[24]];
            }
            case 12: {
                return llIIIllIl[llIIllIIl[25]];
            }
            case 13: {
                return llIIIllIl[llIIllIIl[26]];
            }
            case 14: {
                return llIIIllIl[llIIllIIl[27]];
            }
            case 15: {
                return llIIIllIl[llIIllIIl[28]];
            }
            case 16: {
                return llIIIllIl[llIIllIIl[29]];
            }
        }
        return llIIIllIl[llIIllIIl[30]];
    }

    public HashMap<String, HashMap<String, String>> getTaunts() {
        return this.taunts;
    }

    private static boolean lIIllIlIIIl(int n) {
        return n != 0;
    }

    public boolean isFree() {
        boolean bl;
        if (Taunt.lIIllIlIlIl(this.price, llIIllIIl[1])) {
            bl = llIIllIIl[1];
            "".length();
            if (" ".length() <= 0) {
                return ((90 + 45 - 29 + 29 ^ 78 + 98 - 141 + 116) & (1 ^ 0x61 ^ (0xDE ^ 0xAE) ^ -" ".length())) != 0;
            }
        } else {
            bl = llIIllIIl[0];
        }
        return bl;
    }

    private static String lIIlIIlllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIIllIIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIIllIIl[0];
        while (Taunt.lIIllIlIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() == -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static void lIIllIIllII() {
        llIIllIIl = new int[32];
        Taunt.llIIllIIl[0] = (0x41 ^ 0xA) & ~(0x44 ^ 0xF);
        Taunt.llIIllIIl[1] = " ".length();
        Taunt.llIIllIIl[2] = "  ".length();
        Taunt.llIIllIIl[3] = "   ".length();
        Taunt.llIIllIIl[4] = 0x66 ^ 0x2D ^ (0x54 ^ 0x1B);
        Taunt.llIIllIIl[5] = 154 + 120 - 164 + 52 ^ 142 + 30 - 119 + 114;
        Taunt.llIIllIIl[6] = 0xE ^ 8;
        Taunt.llIIllIIl[7] = 0xD ^ 0xA;
        Taunt.llIIllIIl[8] = 0x87 ^ 0x8F;
        Taunt.llIIllIIl[9] = 36 + 133 - 141 + 126 ^ 107 + 24 - 77 + 93;
        Taunt.llIIllIIl[10] = 42 + 139 - 146 + 167 ^ 132 + 66 - 26 + 20;
        Taunt.llIIllIIl[11] = 161 + 83 - 98 + 30 ^ 154 + 13 - 22 + 42;
        Taunt.llIIllIIl[12] = 0x2B ^ 0x27;
        Taunt.llIIllIIl[13] = 0x6F ^ 0x62;
        Taunt.llIIllIIl[14] = 0xAA ^ 0xA4;
        Taunt.llIIllIIl[15] = 0x85 ^ 0x8A;
        Taunt.llIIllIIl[16] = 0x72 ^ 0x5E ^ (0x59 ^ 0x65);
        Taunt.llIIllIIl[17] = 134 + 163 - 211 + 87 ^ 174 + 91 - 195 + 118;
        Taunt.llIIllIIl[18] = 0x9E ^ 0x80 ^ (0x46 ^ 0x4A);
        Taunt.llIIllIIl[19] = 0x93 ^ 0x80;
        Taunt.llIIllIIl[20] = 0xA0 ^ 0xB4;
        Taunt.llIIllIIl[21] = 0x16 ^ 3;
        Taunt.llIIllIIl[22] = 0xA9 ^ 0xBF;
        Taunt.llIIllIIl[23] = 0x29 ^ 0x3E;
        Taunt.llIIllIIl[24] = 37 + 188 - 119 + 116 ^ 91 + 63 - 36 + 80;
        Taunt.llIIllIIl[25] = 0x67 ^ 0x7E;
        Taunt.llIIllIIl[26] = 0x4C ^ 0x56;
        Taunt.llIIllIIl[27] = 0xA6 ^ 0xA8 ^ (0x37 ^ 0x22);
        Taunt.llIIllIIl[28] = 0x27 ^ 0x76 ^ (0x45 ^ 8);
        Taunt.llIIllIIl[29] = 0xDB ^ 0xC6;
        Taunt.llIIllIIl[30] = 0x76 ^ 0x68;
        Taunt.llIIllIIl[31] = 0x7D ^ 0x4E ^ (0xBB ^ 0x97);
    }

    private static void lIIlIlIIllI() {
        llIIIllIl = new String[llIIllIIl[31]];
        Taunt.llIIIllIl[Taunt.llIIllIIl[0]] = Taunt.lIIlIIllllI("XNafGc4asLw=", "xtTWt");
        Taunt.llIIIllIl[Taunt.llIIllIIl[1]] = Taunt.lIIlIIlllll("FBISFwUcAw==", "pwtvp");
        Taunt.llIIIllIl[Taunt.llIIllIIl[2]] = Taunt.lIIlIIlllll("dA4KDRs7Ww==", "Hecaw");
        Taunt.llIIIllIl[Taunt.llIIllIIl[3]] = Taunt.lIIlIIllllI("5cwipoVBWUY=", "hMLiK");
        Taunt.llIIIllIl[Taunt.llIIllIIl[4]] = Taunt.lIIlIlIIIII("wZSOmArOTDM=", "VlAUx");
        Taunt.llIIIllIl[Taunt.llIIllIIl[5]] = Taunt.lIIlIlIIIII("929+5mGDPAY=", "jsxof");
        Taunt.llIIIllIl[Taunt.llIIllIIl[6]] = Taunt.lIIlIIllllI("AZe7uy+ob8k=", "mPPlH");
        Taunt.llIIIllIl[Taunt.llIIllIIl[7]] = Taunt.lIIlIIlllll("MRkHLBoTGQ==", "dwlBu");
        Taunt.llIIIllIl[Taunt.llIIllIIl[8]] = Taunt.lIIlIlIIIII("aHfzq7pwDUU=", "GrIZS");
        Taunt.llIIIllIl[Taunt.llIIllIIl[9]] = Taunt.lIIlIIllllI("66XqjwUEd/M=", "mBmRT");
        Taunt.llIIIllIl[Taunt.llIIllIIl[10]] = Taunt.lIIlIIlllll("UT0tOypT", "mSLVO");
        Taunt.llIIIllIl[Taunt.llIIllIIl[11]] = Taunt.lIIlIlIIIII("KLRbagkbAZc=", "DilKy");
        Taunt.llIIIllIl[Taunt.llIIllIIl[12]] = Taunt.lIIlIIllllI("5Dhj0TWFUiY=", "iyFdl");
        Taunt.llIIIllIl[Taunt.llIIllIIl[13]] = Taunt.lIIlIlIIIII("Crdaz1Kh7pg=", "MhPLj");
        Taunt.llIIIllIl[Taunt.llIIllIIl[14]] = Taunt.lIIlIIlllll("Ny0+DQwGISA=", "aDRam");
        Taunt.llIIIllIl[Taunt.llIIllIIl[15]] = Taunt.lIIlIIlllll("AA8YEhUhAB0XGA==", "Sftdp");
        Taunt.llIIIllIl[Taunt.llIIllIIl[16]] = Taunt.lIIlIIllllI("S4DwX2N4m8s=", "YIztP");
        Taunt.llIIIllIl[Taunt.llIIllIIl[17]] = Taunt.lIIlIlIIIII("Tp+lSC1pX6bj71g/bzscEQ==", "SDcpK");
        Taunt.llIIIllIl[Taunt.llIIllIIl[18]] = Taunt.lIIlIIlllll("NQgkPggQ", "baPVm");
        Taunt.llIIIllIl[Taunt.llIIllIIl[19]] = Taunt.lIIlIlIIIII("kmpmVTO0mbs=", "BVhaG");
        Taunt.llIIIllIl[Taunt.llIIllIIl[20]] = Taunt.lIIlIIlllll("OAUyAiIfATk=", "knWnG");
        Taunt.llIIIllIl[Taunt.llIIllIIl[21]] = Taunt.lIIlIIlllll("GhALUTclFA4YCA==", "Jylqm");
        Taunt.llIIIllIl[Taunt.llIIllIIl[22]] = Taunt.lIIlIIlllll("Gj48KkIUIz8hDw==", "SLSDb");
        Taunt.llIIIllIl[Taunt.llIIllIIl[23]] = Taunt.lIIlIlIIIII("ueLLNpeUAlk=", "uyjfT");
        Taunt.llIIIllIl[Taunt.llIIllIIl[24]] = Taunt.lIIlIIlllll("LSMAI3Y9Mh8iMxw=", "nBvFV");
        Taunt.llIIIllIl[Taunt.llIIllIIl[25]] = Taunt.lIIlIIllllI("Tw1kmSo0yBw=", "vwmCG");
        Taunt.llIIIllIl[Taunt.llIIllIIl[26]] = Taunt.lIIlIlIIIII("R5U8x0noNP4=", "wijaP");
        Taunt.llIIIllIl[Taunt.llIIllIIl[27]] = Taunt.lIIlIIllllI("iOXVkvgWAiM=", "SxZdE");
        Taunt.llIIIllIl[Taunt.llIIllIIl[28]] = Taunt.lIIlIIlllll("JScuCCxIBTwHKA==", "hFIeM");
        Taunt.llIIIllIl[Taunt.llIIllIIl[29]] = Taunt.lIIlIIllllI("w73vR8d4nk0=", "czRKv");
        Taunt.llIIIllIl[Taunt.llIIllIIl[30]] = Taunt.lIIlIIlllll("JRccNx0HFw==", "pywYr");
    }

    public void execute(Player player, PlayerDeathEvent playerDeathEvent) {
        Player player2;
        String string;
        if (!Taunt.lIIllIIlllI(player.getLastDamageCause()) || Taunt.lIIllIIllll(player.getLastDamageCause().getCause())) {
            string = llIIIllIl[llIIllIIl[0]];
            "".length();
            if (null != null) {
                return;
            }
        } else {
            string = player.getLastDamageCause().getCause().toString().toLowerCase();
        }
        Entity entity = null;
        if (Taunt.lIIllIIlllI(playerDeathEvent)) {
            entity = this.plugin.getNmsInterface().getEntityName(playerDeathEvent);
        }
        HData hData = this.plugin.getGameManager().getData(player);
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (Taunt.lIIllIlIIIl(hData.getTagged().containsTagged() ? 1 : 0)) {
            player2 = hData.getTagged().getLast();
            "".length();
            if ((0xF7 ^ 0xBD ^ (0xC5 ^ 0x8B)) != (0x12 ^ 0xA ^ (0x32 ^ 0x2E))) {
                return;
            }
        } else {
            player2 = null;
        }
        Iterator<Player> iterator = arena.getCached().iterator();
        while (Taunt.lIIllIlIIIl(iterator.hasNext() ? 1 : 0)) {
            Player player3 = iterator.next();
            HData hData2 = this.plugin.getGameManager().getData(player3);
            StringBuilder stringBuilder = new StringBuilder(this.getCauses(hData2.getString(DataType.LANG)).getOrDefault(string, this.getCauses(hData2.getString(DataType.LANG)).get(llIIIllIl[llIIllIIl[1]])).replace(llIIIllIl[llIIllIIl[2]], String.valueOf(hData.getInteger(DataType.GAME_KILLS))).replace(llIIIllIl[llIIllIIl[3]], player.getName()));
            if (Taunt.lIIllIIlllI(player2)) {
                int n = llIIllIIl[0];
                if (Taunt.lIIllIlIIIl(player2.isOnline() ? 1 : 0)) {
                    n = this.plugin.getGameManager().getData(player2).getInteger(DataType.GAME_KILLS);
                }
                stringBuilder.append(this.getCauses(hData2.getString(DataType.LANG)).get(llIIIllIl[llIIllIIl[4]]).replace(llIIIllIl[llIIllIIl[5]], String.valueOf(n)).replace(llIIIllIl[llIIllIIl[6]], player2.getName()));
                "".length();
                "".length();
                if (-" ".length() > ((0x9E ^ 0xC1) & ~(0x51 ^ 0xE))) {
                    return;
                }
            } else if (Taunt.lIIllIIlllI(entity) && Taunt.lIIllIlIIlI(this.getEntityName(entity).equalsIgnoreCase(llIIIllIl[llIIllIIl[7]]) ? 1 : 0)) {
                stringBuilder.append(this.getCauses(hData2.getString(DataType.LANG)).get(llIIIllIl[llIIllIIl[8]]).replace(llIIIllIl[llIIllIIl[9]], String.valueOf(llIIllIIl[0])).replace(llIIIllIl[llIIllIIl[10]], this.getEntityName(entity)));
                "".length();
            }
            player3.sendMessage(this.plugin.text(player3, String.valueOf(stringBuilder)));
            "".length();
            if (" ".length() >= 0) continue;
            return;
        }
    }

    public int getPrice() {
        return this.price;
    }

    private static boolean lIIllIlIIlI(int n) {
        return n == 0;
    }

    public Taunt(HSkyWars hSkyWars, String string, boolean bl, int n) {
        this.name = string;
        this.plugin = hSkyWars;
        this.permission = bl;
        this.price = n;
        this.taunts = new HashMap();
    }

    private HashMap<String, String> getCauses(String string) {
        if (Taunt.lIIllIIlllI(string) && Taunt.lIIllIlIIIl(string.equalsIgnoreCase(llIIIllIl[llIIllIIl[11]]) ? 1 : 0)) {
            return this.taunts.get(llIIIllIl[llIIllIIl[12]]);
        }
        return this.taunts.get(llIIIllIl[llIIllIIl[13]]);
    }

    private static boolean lIIllIIllll(Object object) {
        return object == null;
    }

    static {
        Taunt.lIIllIIllII();
        Taunt.lIIlIlIIllI();
    }

    public String getName() {
        return this.name;
    }

    public boolean isPermission() {
        return this.permission;
    }

    private static boolean lIIllIlIlIl(int n, int n2) {
        return n < n2;
    }

    private static boolean lIIllIIlllI(Object object) {
        return object != null;
    }

    private static String lIIlIIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llIIllIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIlIlIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIllIIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llIIllIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

