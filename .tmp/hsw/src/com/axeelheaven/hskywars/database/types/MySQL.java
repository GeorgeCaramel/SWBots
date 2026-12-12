/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.database.types;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.Database;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.database.heconomy.EcoFEconomy;
import com.axeelheaven.hskywars.database.heconomy.EcoSkyWars;
import com.axeelheaven.hskywars.database.heconomy.EcoVault;
import com.axeelheaven.hskywars.options.tops.Top;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class MySQL
implements Database {
    private final /* synthetic */ String password;
    private final /* synthetic */ String database;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ Connection connection;
    private static final /* synthetic */ int[] lIllIllll;
    private final /* synthetic */ String host;
    private /* synthetic */ int lostConnection;
    private static final /* synthetic */ String[] lIlIlIIlI;
    private final /* synthetic */ String table;
    private final /* synthetic */ String port;
    private final /* synthetic */ String username;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public boolean exist(UUID uUID) {
        block40: {
            ResultSet resultSet;
            Statement statement;
            block36: {
                statement = null;
                resultSet = null;
                statement = this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(lIlIlIIlI[lIllIllll[12]]).append(this.table).append(lIlIlIIlI[lIllIllll[13]])));
                statement.setString(lIllIllll[1], uUID.toString());
                resultSet = statement.executeQuery();
                if (!MySQL.lIIIlIIIlll(resultSet.next() ? 1 : 0)) break block36;
                boolean bl = lIllIllll[1];
                if (MySQL.lIIIlIIIllI(statement)) {
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        // empty catch block
                    }
                    if (((0xCF ^ 0xB1 ^ (0x59 ^ 0x72)) & (0xEC ^ 0xAC ^ (0x52 ^ 0x47) ^ -" ".length())) > 0) {
                        return ((0xE6 ^ 0x8D ^ (0x8D ^ 0xA6)) & (129 + 131 - 146 + 82 ^ 14 + 85 - 38 + 71 ^ -" ".length())) != 0;
                    }
                }
                if (MySQL.lIIIlIIIllI(resultSet)) {
                    try {
                        resultSet.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        // empty catch block
                    }
                    if ("   ".length() != "   ".length()) {
                        return ((0x51 ^ 0x54) & ~(0x13 ^ 0x16)) != 0;
                    }
                }
                return bl;
            }
            if (MySQL.lIIIlIIIllI(statement)) {
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException) {
                    // empty catch block
                }
                if (null != null) {
                    return ((0x63 ^ 0x5C ^ (0x98 ^ 0x89)) & (122 + 159 - 271 + 157 ^ 48 + 81 - 122 + 130 ^ -" ".length())) != 0;
                }
            }
            if (!MySQL.lIIIlIIIllI(resultSet)) break block40;
            try {
                resultSet.close();
                "".length();
            }
            catch (SQLException sQLException) {
                "".length();
                if (((4 ^ 8) & ~(0xB0 ^ 0xBC)) != 0) {
                    return ((0x79 ^ 0x57) & ~(0x64 ^ 0x4A)) != 0;
                }
                break block40;
            }
            if (null != null) {
                return ((0x76 ^ 0x11 ^ (0xB1 ^ 0x9B)) & (64 + 188 - 190 + 146 ^ 67 + 72 - 123 + 141 ^ -" ".length())) != 0;
            }
            break block40;
            catch (SQLException sQLException) {
                try {
                    sQLException.printStackTrace();
                }
                catch (Throwable throwable) {
                    if (MySQL.lIIIlIIIllI(statement)) {
                        try {
                            statement.close();
                            "".length();
                        }
                        catch (SQLException sQLException2) {
                            // empty catch block
                        }
                        if ("   ".length() <= "  ".length()) {
                            return ((109 + 98 - 134 + 98 ^ 87 + 132 - 176 + 129) & (33 + 48 - -90 + 17 ^ 169 + 137 - 188 + 69 ^ -" ".length())) != 0;
                        }
                    }
                    if (MySQL.lIIIlIIIllI(resultSet)) {
                        try {
                            resultSet.close();
                            "".length();
                        }
                        catch (SQLException sQLException3) {
                            // empty catch block
                        }
                        if (" ".length() <= 0) {
                            return ((0x3E ^ 0x79 ^ (7 ^ 0x46)) & (54 + 82 - 50 + 46 ^ 9 + 51 - -14 + 56 ^ -" ".length())) != 0;
                        }
                    }
                    throw throwable;
                }
                if (MySQL.lIIIlIIIllI(statement)) {
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException4) {
                        // empty catch block
                    }
                    if (((0x6C ^ 0x68 ^ (0x1F ^ 0x27)) & (41 + 68 - 40 + 96 ^ 32 + 29 - 54 + 146 ^ -" ".length())) != 0) {
                        return ((33 + 148 - 23 + 82 ^ 44 + 91 - -40 + 21) & (0x7A ^ 0x76 ^ (0x60 ^ 0x58) ^ -" ".length())) != 0;
                    }
                }
                if (!MySQL.lIIIlIIIllI(resultSet)) break block40;
                try {
                    resultSet.close();
                    "".length();
                }
                catch (SQLException sQLException5) {
                    "".length();
                    if (null != null) {
                        return ((0x73 ^ 0x3E) & ~(7 ^ 0x4A)) != 0;
                    }
                    break block40;
                }
                if ((0xAA ^ 0xAE) <= -" ".length()) {
                    return ((8 ^ 0x51) & ~(0xD8 ^ 0x81)) != 0;
                }
            }
        }
        return lIllIllll[0];
    }

    @Override
    public String type() {
        return lIlIlIIlI[lIllIllll[25]];
    }

    /*
     * Loose catch block
     */
    @Override
    public void createTables() {
        block15: {
            Statement statement = null;
            statement = this.getConnection().createStatement();
            statement.executeUpdate(String.valueOf(new StringBuilder().append(lIlIlIIlI[lIllIllll[14]]).append(this.table).append(lIlIlIIlI[lIllIllll[15]])));
            "".length();
            if (!MySQL.lIIIlIIIllI(statement)) break block15;
            try {
                statement.close();
                "".length();
            }
            catch (SQLException sQLException) {
                "".length();
                if (null != null) {
                    return;
                }
                break block15;
            }
            if ("  ".length() != "  ".length()) {
                return;
            }
            break block15;
            catch (SQLException sQLException) {
                sQLException.printStackTrace();
                this.plugin.getServer().getPluginManager().disablePlugins();
                {
                    "".length();
                }
                {
                    if ("  ".length() > "   ".length()) {
                        return;
                    }
                    break block15;
                }
            }
            finally {
                if (!MySQL.lIIIlIIIllI(statement)) break block15;
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException3) {}
                if (null != null) {
                    return;
                }
            }
        }
    }

    private static void llllllllll() {
        lIlIlIIlI = new String[lIllIllll[26]];
        MySQL.lIlIlIIlI[MySQL.lIllIllll[0]] = MySQL.llllIllIll("ymeAaWCaE9zLo4wtL7Y/jJeuKhsqQsVx", "BEHBN");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[1]] = MySQL.llllIlllII("GzwmGwtYNjAeEx8rMhlJHiomHg==", "vEUjg");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[2]] = MySQL.llllIlllII("HA80NClfBSIxMRgYIDZrARk1MQ==", "qvGEE");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[3]] = MySQL.llllIllIll("ABPydHgfDWNRrL9llyukb1Zketd1hnxN", "xCozm");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[4]] = MySQL.lllllIIIII("kUb/2x08Xongk8w8SIpx/0oyRpFPhhI0", "ShLYR");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[5]] = MySQL.llllIllIll("dQAiMFj54gtt9R6G9323owJ0CPhXS9Vy", "bQRzY");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[6]] = MySQL.llllIllIll("EbjV7g73MAuQAlCybHKVJw==", "sgEHp");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[7]] = MySQL.llllIlllII("TA==", "veWsZ");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[8]] = MySQL.lllllIIIII("QfU0+KTTdOs=", "YhGcb");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[9]] = MySQL.llllIlllII("VAEqLSNW", "ktYHQ");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[10]] = MySQL.lllllIIIII("fFSln3Fq8rSapPKVErMMuQ==", "hkIKb");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[11]] = MySQL.lllllIIIII("hrr1KxJbBAs4nzle2IC9JgPulmLc2VZVyQRg/ri3McFK7OmWGGNTU+dKJ4+a0VOwRhaGUmWp+U27uAqT9wi1K86JubHmSGyS", "CWIco");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[12]] = MySQL.lllllIIIII("IxOjkbW+t9jCPmoL5QP1+2OHwh41rOyW", "qrBcK");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[13]] = MySQL.llllIllIll("1Pr2hV8x7t+z1PYThaHLfCTEqUxKRwRg", "rrSTK");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[14]] = MySQL.lllllIIIII("NZtFNT2Y+phpZs7Y4SqUIn3+CrH6ExLGCOHhc2ww4Wc=", "IjecP");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[15]] = MySQL.llllIlllII("EFdREgwFHh0SWSQyISZVUBcXExQVF1kmPCgjVVIZFBYNExlQOzY8PiQyISZVUBcSGxUcBBlSMD4jVVIZBx4XARlQPjcmVVAXHRcYBB8KElk5OS1eWRAFGBwSFRMyGxUcBBlSMD4jVVIZAhYXGRwUIBAcChBXMDwtWQ==", "pwyry");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[16]] = MySQL.llllIlllII("MyIlFjgjUgE=", "fraWl");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[17]] = MySQL.lllllIIIII("uIXEp8NxjnyIqWj6SRYsYy2u5acXEzdLuq7pZ5it4UJZfvPWy1mCjpcoc4gh2OIaxbob77GVQ4Z6jrbVFvZcTWcXHpyrpNhXYFc06J1CHWIwoT8a5gy5PrCnSFLdC2BhqbJbsz5nfd8=", "Hecor");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[18]] = MySQL.llllIlllII("GxAYECEcdX51JBoaGXUC", "HUTUb");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[19]] = MySQL.llllIllIll("0Gn9ucH8IKeMPPSBWSYeRQ==", "wNLVg");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[20]] = MySQL.llllIlllII("MEEeKxsTQRYnBRk1el94aw==", "PaZnH");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[21]] = MySQL.lllllIIIII("d2z08283Iiw=", "LyQUh");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[22]] = MySQL.llllIllIll("Okb+sbqVs5Q=", "cRhTZ");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[23]] = MySQL.lllllIIIII("pqNETwuuCDBtC3VEScZQeZcserlvSj2A", "WtNOH");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[24]] = MySQL.lllllIIIII("ZsyQeN0H0L/biuyndAoIn+za8rHU2OUH", "XRttt");
        MySQL.lIlIlIIlI[MySQL.lIllIllll[25]] = MySQL.llllIlllII("FBE6FyA=", "YHiFl");
    }

    private static void lIIIlIIIlIl() {
        lIllIllll = new int[27];
        MySQL.lIllIllll[0] = (0x29 ^ 0xB) & ~(0x60 ^ 0x42);
        MySQL.lIllIllll[1] = " ".length();
        MySQL.lIllIllll[2] = "  ".length();
        MySQL.lIllIllll[3] = "   ".length();
        MySQL.lIllIllll[4] = 57 + 32 - 26 + 102 ^ 136 + 134 - 192 + 83;
        MySQL.lIllIllll[5] = 0x49 ^ 0x4C;
        MySQL.lIllIllll[6] = 0x4F ^ 0x49;
        MySQL.lIllIllll[7] = 0 ^ 0x1B ^ (0x4A ^ 0x56);
        MySQL.lIllIllll[8] = 0x58 ^ 0x6F ^ (0x1F ^ 0x20);
        MySQL.lIllIllll[9] = 0x3F ^ 0x36;
        MySQL.lIllIllll[10] = 102 + 139 - 127 + 63 ^ 74 + 11 - 9 + 111;
        MySQL.lIllIllll[11] = 78 + 96 - 142 + 108 ^ 83 + 38 - -9 + 5;
        MySQL.lIllIllll[12] = 0xC9 ^ 0xC5;
        MySQL.lIllIllll[13] = 0x4D ^ 0x40;
        MySQL.lIllIllll[14] = 6 ^ 0x47 ^ (0xFA ^ 0xB5);
        MySQL.lIllIllll[15] = 6 ^ 9;
        MySQL.lIllIllll[16] = 0x72 ^ 0x62;
        MySQL.lIllIllll[17] = 147 + 43 - 101 + 79 ^ 86 + 58 - 85 + 126;
        MySQL.lIllIllll[18] = 130 + 70 - 148 + 105 ^ 26 + 63 - -39 + 15;
        MySQL.lIllIllll[19] = 0x7F ^ 0x6C;
        MySQL.lIllIllll[20] = 126 + 71 - 153 + 91 ^ 133 + 135 - 233 + 112;
        MySQL.lIllIllll[21] = 24 + 14 - 23 + 176 ^ 131 + 4 - 86 + 121;
        MySQL.lIllIllll[22] = 0xE0 ^ 0xB2 ^ (0x52 ^ 0x16);
        MySQL.lIllIllll[23] = 0x70 ^ 0x67;
        MySQL.lIllIllll[24] = 0x1D ^ 0x7D ^ (0xB8 ^ 0xC0);
        MySQL.lIllIllll[25] = 0xB5 ^ 0xAC;
        MySQL.lIllIllll[26] = 0xA1 ^ 0x8B ^ (0xB9 ^ 0x89);
    }

    private static boolean lIIIlIIIllI(Object object) {
        return object != null;
    }

    @Override
    public String table() {
        return this.table;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean connect() {
        try {
            MySQL mySQL = this;
            synchronized (mySQL) {
                this.connection = DriverManager.getConnection(String.valueOf(new StringBuilder().append(lIlIlIIlI[lIllIllll[6]]).append(this.host).append(lIlIlIIlI[lIllIllll[7]]).append(this.port).append(lIlIlIIlI[lIllIllll[8]]).append(this.database).append(lIlIlIIlI[lIllIllll[9]]).append(this.username).append(lIlIlIIlI[lIllIllll[10]]).append(this.password).append(lIlIlIIlI[lIllIllll[11]])));
                return lIllIllll[1];
            }
        }
        catch (SQLException sQLException) {
            sQLException.printStackTrace();
            return lIllIllll[0];
        }
    }

    @Override
    public synchronized void load(final HData hData, final UUID uUID) {
        new BukkitRunnable(){
            private static final /* synthetic */ String[] llIllIll;
            private static final /* synthetic */ int[] lllIIlll;

            private static boolean lIIllIllII(int n, int n2) {
                return n < n2;
            }

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             */
            public void run() {
                String string;
                ResultSet resultSet;
                Statement statement;
                block48: {
                    statement = null;
                    resultSet = null;
                    try {
                        statement = MySQL.this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(llIllIll[lllIIlll[0]]).append(MySQL.this.table).append(llIllIll[lllIIlll[1]])));
                        statement.setString(lllIIlll[1], uUID.toString());
                        resultSet = statement.executeQuery();
                        if (!2.lIIllIIlll(resultSet.next() ? 1 : 0)) break block48;
                        hData.deserialize(resultSet.getString(llIllIll[lllIIlll[2]]));
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        String string2;
                        try {
                            sQLException.printStackTrace();
                        }
                        catch (Throwable throwable) {
                            String string3;
                            if (2.lIIllIlIII(statement)) {
                                try {
                                    statement.close();
                                    "".length();
                                }
                                catch (SQLException sQLException2) {
                                    // empty catch block
                                }
                                if ("  ".length() < 0) {
                                    return;
                                }
                            }
                            if (2.lIIllIlIII(resultSet)) {
                                try {
                                    resultSet.close();
                                    "".length();
                                }
                                catch (SQLException sQLException3) {
                                    // empty catch block
                                }
                                if (" ".length() <= 0) {
                                    return;
                                }
                            }
                            if (2.lIIllIIlll((string3 = MySQL.this.plugin.getSettings().getString(llIllIll[lllIIlll[11]], llIllIll[lllIIlll[12]])).equalsIgnoreCase(llIllIll[lllIIlll[13]]) ? 1 : 0)) {
                                hData.setEconomy(new EcoVault(MySQL.this.plugin, hData));
                                "".length();
                                if (((0x21 ^ 0x1B ^ (0x1B ^ 0x3E)) & (0x21 ^ 0x3B ^ (0x99 ^ 0x9C) ^ -" ".length())) != 0) {
                                    return;
                                }
                            } else if (2.lIIllIIlll(string3.equalsIgnoreCase(llIllIll[lllIIlll[14]]) ? 1 : 0)) {
                                hData.setEconomy(new EcoFEconomy(hData));
                                "".length();
                                if ("  ".length() >= (146 + 36 - 171 + 144 ^ 29 + 158 - 163 + 135)) {
                                    return;
                                }
                            } else {
                                hData.setEconomy(new EcoSkyWars(hData));
                            }
                            throw throwable;
                        }
                        if (2.lIIllIlIII(statement)) {
                            try {
                                statement.close();
                                "".length();
                            }
                            catch (SQLException sQLException4) {
                                // empty catch block
                            }
                            if (-" ".length() > ((0x2B ^ 0x70) & ~(0x5F ^ 4))) {
                                return;
                            }
                        }
                        if (2.lIIllIlIII(resultSet)) {
                            try {
                                resultSet.close();
                                "".length();
                            }
                            catch (SQLException sQLException5) {
                                // empty catch block
                            }
                            if ("  ".length() < ((103 + 31 - 72 + 79 ^ 171 + 27 - 38 + 25) & (0xB0 ^ 0xA0 ^ (0xAA ^ 0x8E) ^ -" ".length()))) {
                                return;
                            }
                        }
                        if (2.lIIllIIlll((string2 = MySQL.this.plugin.getSettings().getString(llIllIll[lllIIlll[7]], llIllIll[lllIIlll[8]])).equalsIgnoreCase(llIllIll[lllIIlll[9]]) ? 1 : 0)) {
                            hData.setEconomy(new EcoVault(MySQL.this.plugin, hData));
                            "".length();
                            if ((0x46 ^ 0x43) <= 0) {
                                return;
                            }
                        } else if (2.lIIllIIlll(string2.equalsIgnoreCase(llIllIll[lllIIlll[10]]) ? 1 : 0)) {
                            hData.setEconomy(new EcoFEconomy(hData));
                            "".length();
                            if (-"  ".length() >= 0) {
                                return;
                            }
                        } else {
                            hData.setEconomy(new EcoSkyWars(hData));
                        }
                        "".length();
                        if ((0x56 ^ 0x53) == 0) {
                            return;
                        }
                    }
                }
                if (2.lIIllIlIII(statement)) {
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        // empty catch block
                    }
                    if (((0x89 ^ 0xA3 ^ (0x3E ^ 2)) & (0x59 ^ 0x13 ^ (0xDB ^ 0x87) ^ -" ".length())) != 0) {
                        return;
                    }
                }
                if (2.lIIllIlIII(resultSet)) {
                    try {
                        resultSet.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        // empty catch block
                    }
                    if ("   ".length() != "   ".length()) {
                        return;
                    }
                }
                if (2.lIIllIIlll((string = MySQL.this.plugin.getSettings().getString(llIllIll[lllIIlll[3]], llIllIll[lllIIlll[4]])).equalsIgnoreCase(llIllIll[lllIIlll[5]]) ? 1 : 0)) {
                    hData.setEconomy(new EcoVault(MySQL.this.plugin, hData));
                    "".length();
                    if ("  ".length() <= ((0x43 ^ 0x14) & ~(0x19 ^ 0x4E))) {
                        return;
                    }
                } else if (2.lIIllIIlll(string.equalsIgnoreCase(llIllIll[lllIIlll[6]]) ? 1 : 0)) {
                    hData.setEconomy(new EcoFEconomy(hData));
                    "".length();
                    if (((0x41 ^ 0x52 ^ (0x75 ^ 0x3F)) & (181 + 24 - 128 + 128 ^ 89 + 74 - 35 + 20 ^ -" ".length())) == " ".length()) {
                        return;
                    }
                } else {
                    hData.setEconomy(new EcoSkyWars(hData));
                }
                "".length();
                if ("  ".length() >= (0x3C ^ 0x38)) {
                    return;
                }
            }

            private static void lIIllIIlIl() {
                lllIIlll = new int[16];
                2.lllIIlll[0] = (0xF1 ^ 0xBC) & ~(0xE0 ^ 0xAD);
                2.lllIIlll[1] = " ".length();
                2.lllIIlll[2] = "  ".length();
                2.lllIIlll[3] = "   ".length();
                2.lllIIlll[4] = 0x40 ^ 0x71 ^ (0xAA ^ 0x9F);
                2.lllIIlll[5] = 0x5E ^ 0x5B;
                2.lllIIlll[6] = 0x41 ^ 0x47;
                2.lllIIlll[7] = 153 + 41 - 24 + 20 ^ 10 + 21 - -113 + 41;
                2.lllIIlll[8] = 112 + 106 - 151 + 67 ^ 88 + 57 - 13 + 10;
                2.lllIIlll[9] = 0x6A ^ 0x21 ^ (0xF ^ 0x4D);
                2.lllIIlll[10] = 0x64 ^ 0x6E;
                2.lllIIlll[11] = 0x4F ^ 0x44;
                2.lllIIlll[12] = 0x11 ^ 0x78 ^ (0x1C ^ 0x79);
                2.lllIIlll[13] = 0x7B ^ 0x76;
                2.lllIIlll[14] = 0x5F ^ 0x51;
                2.lllIIlll[15] = 4 ^ 0xB;
            }

            private static void lIIlIlIIll() {
                llIllIll = new String[lllIIlll[15]];
                2.llIllIll[2.lllIIlll[0]] = 2.lIIlIIIIII("67UHEbMbTGNV2AoqYSnr5Q==", "Iwyyc");
                2.llIllIll[2.lllIIlll[1]] = 2.lIIlIIIIII("QytoPXXQVUqGVNlTLRvbZcTAC1Qj4iei", "jmtpn");
                2.llIllIll[2.lllIIlll[2]] = 2.lIIlIIIllI("0qqGVzscwxc=", "bfwKT");
                2.llIllIll[2.lllIIlll[3]] = 2.lIIlIIIIII("HHVRFe3QiB9ek2JUOfkQFOGa2iecdb1W", "iRmGE");
                2.llIllIll[2.lllIIlll[4]] = 2.lIIlIIlIIl("BiA+PDUHOA==", "uKGKT");
                2.llIllIll[2.lllIIlll[5]] = 2.lIIlIIIIII("QP0Assn0lOY=", "rFBsn");
                2.llIllIll[2.lllIIlll[6]] = 2.lIIlIIIIII("SZ2LufuFkAk=", "jMgYj");
                2.llIllIll[2.lllIIlll[7]] = 2.lIIlIIlIIl("NSsbMwIoKRxpDiUhASgGPw==", "FNoGk");
                2.llIllIll[2.lllIIlll[8]] = 2.lIIlIIIllI("Pi2coupoRzE=", "cXPpD");
                2.llIllIll[2.lllIIlll[9]] = 2.lIIlIIIllI("yhH2djjjjiY=", "lhYPB");
                2.llIllIll[2.lllIIlll[10]] = 2.lIIlIIIllI("bjpdiVzZGIo=", "cDrrC");
                2.llIllIll[2.lllIIlll[11]] = 2.lIIlIIIIII("MD6wCYkv6R926UvQ7IQOaGlDCpFttEFc", "NKYco");
                2.llIllIll[2.lllIIlll[12]] = 2.lIIlIIlIIl("MQYBBCMwHg==", "BmxsB");
                2.llIllIll[2.lllIIlll[13]] = 2.lIIlIIIllI("itRaG8fD9Cg=", "SjFUp");
                2.llIllIll[2.lllIIlll[14]] = 2.lIIlIIIllI("YvYa2mngD7o=", "ZMhvX");
            }

            private static String lIIlIIIllI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIlll[8]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lllIIlll[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static String lIIlIIIIII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lllIIlll[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            static {
                2.lIIllIIlIl();
                2.lIIlIlIIll();
            }

            private static boolean lIIllIlIII(Object object) {
                return object != null;
            }

            private static boolean lIIllIIlll(int n) {
                return n != 0;
            }

            private static String lIIlIIlIIl(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lllIIlll[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lllIIlll[0];
                while (2.lIIllIllII(n3, n2)) {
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
        }.runTaskAsynchronously((Plugin)this.plugin);
        "".length();
    }

    private static String llllIlllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllIllll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllIllll[0];
        while (MySQL.lIIIlIIlIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0xF9 ^ 0x9A) & ~(0x1D ^ 0x7E)) == 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        MySQL.lIIIlIIIlIl();
        MySQL.llllllllll();
    }

    @Override
    public synchronized Connection getConnection() {
        try {
            if (!MySQL.lIIIlIIIllI(this.connection) || MySQL.lIIIlIIIlll(this.connection.isClosed() ? 1 : 0)) {
                this.connect();
                "".length();
                this.lostConnection += lIllIllll[1];
                this.plugin.getLogger().warning(String.valueOf(new StringBuilder().append(lIlIlIIlI[lIllIllll[23]]).append(this.lostConnection).append(lIlIlIIlI[lIllIllll[24]])));
            }
            "".length();
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        if (null != null) {
            return null;
        }
        return this.connection;
    }

    @Override
    public void close() {
        if (MySQL.lIIIlIIIllI(this.connection)) {
            try {
                this.connection.close();
                "".length();
            }
            catch (SQLException sQLException) {
                // empty catch block
            }
            if (((0x1A ^ 0x5C ^ (0xDE ^ 0x8E)) & (0x63 ^ 0x15 ^ (0x3A ^ 0x5A) ^ -" ".length())) != 0) {
                return;
            }
        }
    }

    @Override
    public synchronized void create(final UUID uUID, final String string) {
        new BukkitRunnable(){
            private static final /* synthetic */ String[] lllIIIlI;
            private static final /* synthetic */ int[] lIIIlIIIl;

            private static String lIIlIlIlII(String string3, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIIlIIIl[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string3.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static String lIIlIllIlI(String string3, String string2) {
                string3 = new String(Base64.getDecoder().decode(string3.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIIlIIIl[0];
                char[] cArray2 = string3.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIIlIIIl[0];
                while (1.llIIIIIIIl(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((67 + 51 - 11 + 24 ^ 63 + 99 - 67 + 40) == (0x11 ^ 2 ^ (0x4A ^ 0x5D))) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            /*
             * Loose catch block
             */
            public void run() {
                block15: {
                    Statement statement = null;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(lllIIIlI[lIIIlIIIl[0]]).append(MySQL.this.table).append(lllIIIlI[lIIIlIIIl[1]]);
                    "".length();
                    stringBuilder.append(lllIIIlI[lIIIlIIIl[2]]);
                    "".length();
                    stringBuilder.append(lllIIIlI[lIIIlIIIl[3]]);
                    "".length();
                    statement = MySQL.this.getConnection().prepareStatement(String.valueOf(stringBuilder));
                    statement.setString(lIIIlIIIl[1], uUID.toString());
                    statement.setString(lIIIlIIIl[2], string);
                    statement.setString(lIIIlIIIl[3], lllIIIlI[lIIIlIIIl[4]]);
                    statement.setInt(lIIIlIIIl[4], lIIIlIIIl[0]);
                    statement.setInt(lIIIlIIIl[5], lIIIlIIIl[0]);
                    statement.setInt(lIIIlIIIl[6], lIIIlIIIl[0]);
                    statement.setInt(lIIIlIIIl[7], lIIIlIIIl[0]);
                    statement.setInt(lIIIlIIIl[8], lIIIlIIIl[0]);
                    statement.execute();
                    "".length();
                    if (!1.lIlllllIll(statement)) break block15;
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        "".length();
                        if (null != null) {
                            return;
                        }
                        break block15;
                    }
                    if (" ".length() >= "   ".length()) {
                        return;
                    }
                    break block15;
                    catch (SQLException sQLException) {
                        sQLException.printStackTrace();
                        {
                            "".length();
                        }
                        {
                            if (((3 + 245 - 239 + 237 ^ 71 + 71 - 48 + 57) & (121 + 191 - 281 + 212 ^ 23 + 136 - 119 + 106 ^ -" ".length())) > "  ".length()) {
                                return;
                            }
                            break block15;
                        }
                    }
                    finally {
                        if (!1.lIlllllIll(statement)) break block15;
                        try {
                            statement.close();
                            "".length();
                        }
                        catch (SQLException sQLException) {}
                        if ("  ".length() > (0x15 ^ 0x11)) {
                            return;
                        }
                    }
                }
            }

            private static boolean lIlllllIll(Object object) {
                return object != null;
            }

            private static String lIIlIlIIlI(String string3, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlIIIl[8]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIIIlIIIl[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string3.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean llIIIIIIIl(int n, int n2) {
                return n < n2;
            }

            private static void lIlllllIIl() {
                lIIIlIIIl = new int[9];
                1.lIIIlIIIl[0] = (0x40 ^ 0x1B) & ~(0xD5 ^ 0x8E);
                1.lIIIlIIIl[1] = " ".length();
                1.lIIIlIIIl[2] = "  ".length();
                1.lIIIlIIIl[3] = "   ".length();
                1.lIIIlIIIl[4] = 0x71 ^ 5 ^ (0xD6 ^ 0xA6);
                1.lIIIlIIIl[5] = 146 + 67 - 128 + 104 ^ 77 + 157 - 194 + 144;
                1.lIIIlIIIl[6] = 0x66 ^ 0x60;
                1.lIIIlIIIl[7] = 0x42 ^ 0x45;
                1.lIIIlIIIl[8] = 0x87 ^ 0x8F;
            }

            private static void lIIlIlllII() {
                lllIIIlI = new String[lIIIlIIIl[5]];
                1.lllIIIlI[1.lIIIlIIIl[0]] = 1.lIIlIlIIlI("uXmwUOmHMDG4zB5USh2gFA==", "USGWb");
                1.lllIIIlI[1.lIIIlIIIl[1]] = 1.lIIlIlIlII("1+Q0u5537Ik=", "pQEia");
                1.lllIIIlI[1.lIIIlIIIl[2]] = 1.lIIlIlIlII("vmSyMXPYu51cVSV/RzjN85yi6333h/C3QemZf6nyjbVeDFOaKg4A2skD7PmYMuPHQ3Y9j+sC8Ve20zGJ8jJan1FkusyN3RnQ2Gr/Q6oDwac=", "XveOl");
                1.lllIIIlI[1.lIIIlIIIl[3]] = 1.lIIlIlIlII("Zk2ncmRAwz7/ARbh/VuYoG+9KylZO6Q19o8i/WMfhCI=", "IbCCA");
                1.lllIIIlI[1.lIIIlIIIl[4]] = 1.lIIlIllIlI("Nx8BGg==", "Yjmvx");
            }

            static {
                1.lIlllllIIl();
                1.lIIlIlllII();
            }
        }.runTaskAsynchronously((Plugin)this.plugin);
        "".length();
    }

    public MySQL(HSkyWars hSkyWars) {
        this.lostConnection = lIllIllll[0];
        this.plugin = hSkyWars;
        this.table = hSkyWars.getSettings().getString(lIlIlIIlI[lIllIllll[0]]);
        this.host = hSkyWars.getSettings().getString(lIlIlIIlI[lIllIllll[1]]);
        this.port = hSkyWars.getSettings().getString(lIlIlIIlI[lIllIllll[2]]);
        this.database = hSkyWars.getSettings().getString(lIlIlIIlI[lIllIllll[3]]);
        this.username = hSkyWars.getSettings().getString(lIlIlIIlI[lIllIllll[4]]);
        this.password = hSkyWars.getSettings().getString(lIlIlIIlI[lIllIllll[5]]);
    }

    private static String lllllIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllIllll[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIllIllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIlIIIlll(int n) {
        return n != 0;
    }

    private static String llllIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIllIllll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public synchronized List<Top> getTop(String string) {
        ArrayList<Top> arrayList;
        block13: {
            arrayList = new ArrayList<Top>();
            Statement statement = null;
            ResultSet resultSet = null;
            try {
                statement = this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(lIlIlIIlI[lIllIllll[18]]).append(this.table).append(lIlIlIIlI[lIllIllll[19]]).append(string).append(lIlIlIIlI[lIllIllll[20]])));
                resultSet = statement.executeQuery();
                int n = lIllIllll[1];
                while (MySQL.lIIIlIIIlll(resultSet.next() ? 1 : 0)) {
                    int n2 = resultSet.getInt(string);
                    if (MySQL.lIIIlIIlIlI(n2, lIllIllll[1])) {
                        "".length();
                        if (-" ".length() < 0) continue;
                        return null;
                    }
                    arrayList.add(new Top(UUID.fromString(resultSet.getString(lIlIlIIlI[lIllIllll[21]])), resultSet.getString(lIlIlIIlI[lIllIllll[22]]), n, n2));
                    "".length();
                    ++n;
                    "".length();
                    if (" ".length() != -" ".length()) continue;
                    return null;
                }
                "".length();
            }
            catch (SQLException sQLException) {
                if (MySQL.lIIIlIIIllI(resultSet)) {
                    try {
                        resultSet.close();
                        "".length();
                    }
                    catch (SQLException sQLException2) {
                        // empty catch block
                    }
                    if (null != null) {
                        return null;
                    }
                }
                if (!MySQL.lIIIlIIIllI(statement)) break block13;
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException3) {
                    // empty catch block
                }
                if (null != null) {
                    return null;
                }
            }
            if (-"  ".length() >= 0) {
                return null;
            }
        }
        return arrayList;
    }

    private static boolean lIIIlIIlIlI(int n, int n2) {
        return n < n2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public synchronized void save(HData hData) {
        block15: {
            Statement statement = null;
            statement = this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(lIlIlIIlI[lIllIllll[16]]).append(this.table).append(lIlIlIIlI[lIllIllll[17]])));
            statement.setString(lIllIllll[1], hData.serialize());
            statement.setInt(lIllIllll[2], hData.getInteger(DataType.RANKED_KILLS) + hData.getInteger(DataType.SOLO_KILLS) + hData.getInteger(DataType.TEAM_KILLS));
            statement.setInt(lIllIllll[3], hData.getInteger(DataType.RANKED_WINS) + hData.getInteger(DataType.SOLO_WINS) + hData.getInteger(DataType.TEAM_WINS));
            statement.setInt(lIllIllll[4], hData.getInteger(DataType.RANKED_DEATHS) + hData.getInteger(DataType.SOLO_DEATHS) + hData.getInteger(DataType.TEAM_DEATHS));
            statement.setInt(lIllIllll[5], hData.getInteger(DataType.RANKED_KILLS));
            statement.setInt(lIllIllll[6], hData.getInteger(DataType.RANKED_WINS));
            statement.setString(lIllIllll[7], hData.getPlayer().getUniqueId().toString());
            statement.executeUpdate();
            "".length();
            if (!MySQL.lIIIlIIIllI(statement)) break block15;
            try {
                statement.close();
                "".length();
            }
            catch (SQLException sQLException) {
                "".length();
                if (null != null) {
                    return;
                }
                break block15;
            }
            if ((0x29 ^ 0x67 ^ (0xEE ^ 0xA4)) < "  ".length()) {
                return;
            }
            break block15;
            catch (SQLException sQLException) {
                sQLException.printStackTrace();
                {
                    "".length();
                }
                {
                    if (" ".length() != " ".length()) {
                        return;
                    }
                    break block15;
                }
            }
            finally {
                if (!MySQL.lIIIlIIIllI(statement)) break block15;
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException3) {}
                if ((0x93 ^ 0x97) < "   ".length()) {
                    return;
                }
            }
        }
    }
}

