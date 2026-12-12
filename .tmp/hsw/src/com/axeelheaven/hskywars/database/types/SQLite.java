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
import java.io.File;
import java.io.IOException;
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

public class SQLite
implements Database {
    private /* synthetic */ int lostConnection;
    private /* synthetic */ Connection connection;
    private static final /* synthetic */ String[] llllIl;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ String table;
    private static final /* synthetic */ int[] lIlllII;

    private static void lIIllllI() {
        llllIl = new String[lIlllII[18]];
        SQLite.llllIl[SQLite.lIlllII[0]] = SQLite.lIIllIll("78nPy0pNBy9k4R5VIeFW0YGGRrtT+IeI", "gKmmD");
        SQLite.llllIl[SQLite.lIlllII[1]] = SQLite.lIIlllII("2hIWiFPQM+FABfkaYskXoQ==", "FdHQx");
        SQLite.llllIl[SQLite.lIlllII[2]] = SQLite.lIIlllIl("FyswRBoJNT4eDFYTEygq", "xYWji");
        SQLite.llllIl[SQLite.lIlllII[3]] = SQLite.lIIlllIl("KDI2EHcxJzgaOSds", "BVTsM");
        SQLite.llllIl[SQLite.lIlllII[4]] = SQLite.lIIllIll("DLT/YSqIA469A70diN3xJNp64ox2ROx0", "vlsSf");
        SQLite.llllIl[SQLite.lIlllII[5]] = SQLite.lIIlllIl("DE0SJiI+KGUOEhkEIQ5aU1Y=", "lmEng");
        SQLite.llllIl[SQLite.lIlllII[6]] = SQLite.lIIlllIl("GR0OKzgfbx8rLhYKayMqegEEPkwfFwI5OAlvKw==", "ZOKjl");
        SQLite.llllIl[SQLite.lIlllII[7]] = SQLite.lIIlllII("74ijZqnHqs/UC6KqxYMrWwQX5Erx0g8fKYptCM11F5edyQSifZJD24KZzo3iIfBNs9iFScCy6f4IegHM0k2Tf3elKT9k/gYLuvVrqz7imEM1X1VCmRednGxcsxcxII2mBWbvOOyafadvPVKQeuQe6h1sqj+aVWYUZi8bv9LizJ0=", "HzVkU");
        SQLite.llllIl[SQLite.lIlllII[8]] = SQLite.lIIllIll("8g8lc3P006cE9xyzrhXyAw==", "bEpvz");
        SQLite.llllIl[SQLite.lIlllII[9]] = SQLite.lIIlllIl("DEQkFRZMBBMxNg0EV219QEQXOysACAQwYlFbW3AiGw0ZIyJMWUh8YgwAEjE2BBcXcH9TSFcwMA0KHDUmJw0bPDEMREpvbkwEBTEsBwETBysCFxdwf1NEIBgHPiFXMDcZDRMwYlFbTA==", "ldwPB");
        SQLite.llllIl[SQLite.lIlllII[10]] = SQLite.lIIlllII("LgDi8zQdL9OVwxwJvE6pMA==", "rfzto");
        SQLite.llllIl[SQLite.lIlllII[11]] = SQLite.lIIlllIl("EHoAJT01CG81IFA6", "pZOwy");
        SQLite.llllIl[SQLite.lIlllII[12]] = SQLite.lIIlllII("/58umyZPIhhvSexh2ntbm5U/GGaqkV4h", "CaYQm");
        SQLite.llllIl[SQLite.lIlllII[13]] = SQLite.lIIllIll("bnJte6Hiqms=", "uFlDB");
        SQLite.llllIl[SQLite.lIlllII[14]] = SQLite.lIIlllIl("NA8MPA==", "ZnaYq");
        SQLite.llllIl[SQLite.lIlllII[15]] = SQLite.lIIlllIl("KzIEIDoCExx5CQIVDjsMEARPMQwQQQ==", "caoYm");
        SQLite.llllIl[SQLite.lIlllII[16]] = SQLite.lIIlllIl("RQQlPAIABD47AwsUajQNDAsvNh9E", "egJRl");
        SQLite.llllIl[SQLite.lIlllII[17]] = SQLite.lIIlllII("dT70OQ8/d5Q=", "WYMJF");
    }

    private static void llllllll() {
        lIlllII = new int[19];
        SQLite.lIlllII[0] = (0xB8 ^ 0x96) & ~(0x1F ^ 0x31);
        SQLite.lIlllII[1] = " ".length();
        SQLite.lIlllII[2] = "  ".length();
        SQLite.lIlllII[3] = "   ".length();
        SQLite.lIlllII[4] = 0x85 ^ 0x81;
        SQLite.lIlllII[5] = 21 + 147 - 85 + 107 ^ 178 + 85 - 141 + 65;
        SQLite.lIlllII[6] = 0x4D ^ 0x4B;
        SQLite.lIlllII[7] = 0x8F ^ 0x88;
        SQLite.lIlllII[8] = 0x92 ^ 0x9A;
        SQLite.lIlllII[9] = 108 + 119 - 217 + 119 ^ 82 + 108 - 132 + 78;
        SQLite.lIlllII[10] = 0x2F ^ 0x25;
        SQLite.lIlllII[11] = 54 + 142 - 45 + 29 ^ 40 + 175 - 108 + 84;
        SQLite.lIlllII[12] = 22 + 119 - 134 + 133 ^ 8 + 19 - -38 + 63;
        SQLite.lIlllII[13] = 0x96 ^ 0x9B;
        SQLite.lIlllII[14] = 123 + 10 - 12 + 32 ^ 60 + 7 - 6 + 90;
        SQLite.lIlllII[15] = 0xD8 ^ 0x98 ^ (0x7F ^ 0x30);
        SQLite.lIlllII[16] = 0x5E ^ 0x4E;
        SQLite.lIlllII[17] = 0x7E ^ 0x6F;
        SQLite.lIlllII[18] = 33 + 52 - 53 + 159 ^ 62 + 67 - 118 + 162;
    }

    @Override
    public synchronized void create(final UUID uUID, final String string) {
        new BukkitRunnable(){
            private static final /* synthetic */ String[] lIIIlIllIl;
            private static final /* synthetic */ int[] lIIIllIIIl;

            /*
             * Loose catch block
             */
            public void run() {
                block15: {
                    Statement statement = null;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(lIIIlIllIl[lIIIllIIIl[0]]).append(SQLite.this.table).append(lIIIlIllIl[lIIIllIIIl[1]]);
                    "".length();
                    stringBuilder.append(lIIIlIllIl[lIIIllIIIl[2]]);
                    "".length();
                    stringBuilder.append(lIIIlIllIl[lIIIllIIIl[3]]);
                    "".length();
                    statement = SQLite.this.getConnection().prepareStatement(String.valueOf(stringBuilder));
                    statement.setString(lIIIllIIIl[1], uUID.toString());
                    statement.setString(lIIIllIIIl[2], string);
                    statement.setString(lIIIllIIIl[3], lIIIlIllIl[lIIIllIIIl[4]]);
                    statement.setInt(lIIIllIIIl[4], lIIIllIIIl[0]);
                    statement.setInt(lIIIllIIIl[5], lIIIllIIIl[0]);
                    statement.setInt(lIIIllIIIl[6], lIIIllIIIl[0]);
                    statement.setInt(lIIIllIIIl[7], lIIIllIIIl[0]);
                    statement.setInt(lIIIllIIIl[8], lIIIllIIIl[0]);
                    statement.execute();
                    "".length();
                    if (!1.llIlIlIIIII(statement)) break block15;
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        "".length();
                        if ((0x5A ^ 5 ^ (0xD1 ^ 0x8A)) < " ".length()) {
                            return;
                        }
                        break block15;
                    }
                    if (-" ".length() == (124 + 73 - 180 + 122 ^ 69 + 107 - 60 + 27)) {
                        return;
                    }
                    break block15;
                    catch (SQLException sQLException) {
                        sQLException.printStackTrace();
                        {
                            "".length();
                        }
                        {
                            if (-"  ".length() >= 0) {
                                return;
                            }
                            break block15;
                        }
                    }
                    finally {
                        if (!1.llIlIlIIIII(statement)) break block15;
                        try {
                            statement.close();
                            "".length();
                        }
                        catch (SQLException sQLException3) {}
                        if ("  ".length() < 0) {
                            return;
                        }
                    }
                }
            }

            private static String llIlIIllIII(String string3, String string2) {
                string3 = new String(Base64.getDecoder().decode(string3.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIIllIIIl[0];
                char[] cArray2 = string3.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIIllIIIl[0];
                while (1.llIlIlIIIlI(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if (((0x85 ^ 0xA9) & ~(0x24 ^ 8)) == 0) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            static {
                1.llIlIIlllll();
                1.llIlIIllIlI();
            }

            private static boolean llIlIlIIIII(Object object) {
                return object != null;
            }

            private static String llIlIIllIIl(String string3, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIIllIIIl[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string3.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean llIlIlIIIlI(int n, int n2) {
                return n < n2;
            }

            private static void llIlIIllIlI() {
                lIIIlIllIl = new String[lIIIllIIIl[5]];
                1.lIIIlIllIl[1.lIIIllIIIl[0]] = 1.llIlIIllIII("PR8xKDAgcSsjNjtxAg==", "tQbmb");
                1.lIIIlIllIl[1.lIIIllIIIl[1]] = 1.llIlIIllIII("JUE=", "EayVb");
                1.lIIIlIllIl[1.lIIIllIIIl[2]] = 1.llIlIIllIII("TTs8CDdJbicAPgBiaQUyES9lQTgMIiUSf0U5IA8gSW4tBDIRJjpNcxcvJwo2AQUgDT8WYmkTMgslLAUEDCA6SHMzDwU0FjZu", "eNIaS");
                1.lIIIlIllIl[1.lIIIllIIIl[3]] = 1.llIlIIllIIl("Hw8+JT6WJTYa4cz8dcnQRa+h7hZtft2faVr9bngZYUg=", "aXbLb");
                1.lIIIlIllIl[1.lIIIllIIIl[4]] = 1.llIlIIllIII("IAAGKQ==", "NujEv");
            }

            private static void llIlIIlllll() {
                lIIIllIIIl = new int[9];
                1.lIIIllIIIl[0] = (0x1B ^ 0xC) & ~(0x8F ^ 0x98);
                1.lIIIllIIIl[1] = " ".length();
                1.lIIIllIIIl[2] = "  ".length();
                1.lIIIllIIIl[3] = "   ".length();
                1.lIIIllIIIl[4] = 0xE ^ 0x32 ^ (0x72 ^ 0x4A);
                1.lIIIllIIIl[5] = 0xC8 ^ 0xAF ^ (0xCE ^ 0xAC);
                1.lIIIllIIIl[6] = 0xF ^ 9;
                1.lIIIllIIIl[7] = 0xBA ^ 0xBD;
                1.lIIIllIIIl[8] = 0x4E ^ 0x46;
            }
        }.runTaskAsynchronously((Plugin)this.plugin);
        "".length();
    }

    @Override
    public synchronized List<Top> getTop(String string) {
        ArrayList<Top> arrayList;
        block13: {
            arrayList = new ArrayList<Top>();
            Statement statement = null;
            ResultSet resultSet = null;
            try {
                statement = this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(llllIl[lIlllII[10]]).append(this.table).append(llllIl[lIlllII[11]]).append(string).append(llllIl[lIlllII[12]])));
                resultSet = statement.executeQuery();
                int n = lIlllII[1];
                while (SQLite.lIIIIIlIl(resultSet.next() ? 1 : 0)) {
                    int n2 = resultSet.getInt(string);
                    if (SQLite.lIIIIIllI(n2, lIlllII[1])) {
                        "".length();
                        if (-(0x81 ^ 0x84) < 0) continue;
                        return null;
                    }
                    arrayList.add(new Top(UUID.fromString(resultSet.getString(llllIl[lIlllII[13]])), resultSet.getString(llllIl[lIlllII[14]]), n, n2));
                    "".length();
                    ++n;
                    "".length();
                    if ("  ".length() >= "  ".length()) continue;
                    return null;
                }
                "".length();
            }
            catch (SQLException sQLException) {
                if (SQLite.lIIIIIIIl(resultSet)) {
                    try {
                        resultSet.close();
                        "".length();
                    }
                    catch (SQLException sQLException2) {
                        // empty catch block
                    }
                    if ((0x5A ^ 0x5E) <= 0) {
                        return null;
                    }
                }
                if (!SQLite.lIIIIIIIl(statement)) break block13;
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException3) {
                    // empty catch block
                }
                if (" ".length() != " ".length()) {
                    return null;
                }
            }
            if ("   ".length() == 0) {
                return null;
            }
        }
        return arrayList;
    }

    static {
        SQLite.llllllll();
        SQLite.lIIllllI();
    }

    public SQLite(HSkyWars hSkyWars) {
        this.lostConnection = lIlllII[0];
        this.plugin = hSkyWars;
        this.table = hSkyWars.getSettings().getString(llllIl[lIlllII[0]]);
    }

    @Override
    public synchronized Connection getConnection() {
        try {
            if (!SQLite.lIIIIIIIl(this.connection) || SQLite.lIIIIIlIl(this.connection.isClosed() ? 1 : 0)) {
                this.connect();
                "".length();
                this.lostConnection += lIlllII[1];
                this.plugin.getLogger().warning(String.valueOf(new StringBuilder().append(llllIl[lIlllII[15]]).append(this.lostConnection).append(llllIl[lIlllII[16]])));
            }
            "".length();
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        if (" ".length() != " ".length()) {
            return null;
        }
        return this.connection;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     * WARNING - bad return control flow
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean exist(UUID uUID) {
        Statement statement = null;
        ResultSet resultSet = null;
        statement = this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(llllIl[lIlllII[4]]).append(this.table).append(llllIl[lIlllII[5]])));
        statement.setString(lIlllII[1], uUID.toString());
        resultSet = statement.executeQuery();
        boolean bl = resultSet.next();
        if (SQLite.lIIIIIIIl(statement)) {
            try {
                statement.close();
                "".length();
            }
            catch (SQLException sQLException) {
                // empty catch block
            }
            if (" ".length() >= "   ".length()) {
                return ((0x58 ^ 0x46 ^ (4 ^ 0x25)) & (0x54 ^ 0x3A ^ (0xB ^ 0x5A) ^ -" ".length())) != 0;
            }
        }
        if (!SQLite.lIIIIIIIl(resultSet)) return bl;
        try {
            resultSet.close();
            "".length();
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        if (" ".length() != "  ".length()) return bl;
        return ((9 ^ 6 ^ " ".length()) & (0x17 ^ 5 ^ (0x1D ^ 1) ^ -" ".length())) != 0;
        return bl;
        catch (SQLException sQLException) {
            try {
                sQLException.printStackTrace();
            }
            catch (Throwable throwable) {
                if (SQLite.lIIIIIIIl(statement)) {
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException2) {
                        // empty catch block
                    }
                    if (-"   ".length() > 0) {
                        return ((0xE5 ^ 0xBA) & ~(0xFD ^ 0xA2)) != 0;
                    }
                }
                if (!SQLite.lIIIIIIIl(resultSet)) throw throwable;
                try {
                    resultSet.close();
                    "".length();
                }
                catch (SQLException sQLException3) {
                    // empty catch block
                }
                if ("   ".length() > 0) throw throwable;
                return ((0x41 ^ 0x1D) & ~(0xDF ^ 0x83)) != 0;
                throw throwable;
            }
            if (SQLite.lIIIIIIIl(statement)) {
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException4) {
                    // empty catch block
                }
                if ("   ".length() == "  ".length()) {
                    return ((2 ^ 0x19 ^ (0x47 ^ 0x43)) & (0xED ^ 0xA3 ^ (0x20 ^ 0x71) ^ -" ".length()) & ((0x80 ^ 0xC3 ^ (0x79 ^ 0x7C)) & (91 + 110 - 82 + 75 ^ 85 + 22 - 32 + 57 ^ -" ".length()) ^ -" ".length())) != 0;
                }
            }
            if (!SQLite.lIIIIIIIl(resultSet)) return lIlllII[0];
            try {
                resultSet.close();
                "".length();
            }
            catch (SQLException sQLException5) {
                "".length();
                if (-" ".length() < "  ".length()) return lIlllII[0];
                return ((0x53 ^ 0x65 ^ (0x7E ^ 0xA)) & (0x68 ^ 0x13 ^ (0x7D ^ 0x44) ^ -" ".length())) != 0;
            }
            if ("   ".length() > 0) return lIlllII[0];
            return ((0x2F ^ 0x1D ^ (0x20 ^ 0x1F)) & (0x69 ^ 0x2C ^ (0x70 ^ 0x38) ^ -" ".length())) != 0;
        }
    }

    private static boolean lIIIIIIII(int n) {
        return n == 0;
    }

    private static String lIIlllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlllII[0];
        while (SQLite.lIIIIIllI(n3, n2)) {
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

    @Override
    public String table() {
        return this.table;
    }

    @Override
    public void createTables() {
        try {
            block16: {
                Statement statement = this.getConnection().createStatement();
                Throwable throwable = null;
                try {
                    statement.executeUpdate(String.valueOf(new StringBuilder().append(llllIl[lIlllII[6]]).append(this.table).append(llllIl[lIlllII[7]])));
                    "".length();
                    "".length();
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (!SQLite.lIIIIIIIl(statement)) break block16;
                    if (SQLite.lIIIIIIIl(throwable)) {
                        try {
                            statement.close();
                            "".length();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                            "".length();
                            if (null != null) {
                                return;
                            }
                            break block16;
                        }
                        if (-" ".length() > 0) {
                            return;
                        }
                        break block16;
                    }
                    statement.close();
                }
                if (null != null) {
                    return;
                }
            }
            "".length();
        }
        catch (SQLException sQLException) {
            sQLException.printStackTrace();
            this.plugin.getServer().getPluginManager().disablePlugins();
        }
        if (" ".length() == 0) {
            return;
        }
    }

    @Override
    public synchronized void load(final HData hData, final UUID uUID) {
        new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIlIIIlll;
            private static final /* synthetic */ String[] lIIIllIllI;

            private static void llIlIllIlII() {
                lIIIllIllI = new String[lIIlIIIlll[15]];
                2.lIIIllIllI[2.lIIlIIIlll[0]] = 2.llIlIlIIlll("xnJPJBAQbG0pqPdyIilYDg==", "kuzfY");
                2.lIIIllIllI[2.lIIlIIIlll[1]] = 2.llIlIlIIlll("TQntaNC3d0AE5+Wz0UPDRp1TylO0H8Zo", "UlNFQ");
                2.lIIIllIllI[2.lIIlIIIlll[2]] = 2.llIlIlIIlll("Nj54nhOFhpo=", "YyhAJ");
                2.lIIIllIllI[2.lIIlIIIlll[3]] = 2.llIlIlIlIII("FQQhIRkIBiZ7FQUOOzodHw==", "faUUp");
                2.lIIIllIllI[2.lIIlIIIlll[4]] = 2.llIlIlIlIII("MBkvMjExAQ==", "CrVEP");
                2.lIIIllIllI[2.lIIlIIIlll[5]] = 2.llIlIlIlIII("JgQhKx0=", "peTGi");
                2.lIIIllIllI[2.lIIlIIIlll[6]] = 2.llIlIlIIlll("zaYSFMeyyh8=", "IbgDp");
                2.lIIIllIllI[2.lIIlIIIlll[7]] = 2.llIlIlIIlll("+7jSDOi2fLqfu+mip7n16UufcUuBAS+Q", "SsIHY");
                2.lIIIllIllI[2.lIIlIIIlll[8]] = 2.llIlIlIllII("uubUER2ARsA=", "nDPGj");
                2.lIIIllIllI[2.lIIlIIIlll[9]] = 2.llIlIlIIlll("EWWUsG1pKog=", "CrGPn");
                2.lIIIllIllI[2.lIIlIIIlll[10]] = 2.llIlIlIllII("7qvQk08ce80=", "MisRk");
                2.lIIIllIllI[2.lIIlIIIlll[11]] = 2.llIlIlIlIII("OSEtFjEkIypMPSkrNw01Mw==", "JDYbX");
                2.lIIIllIllI[2.lIIlIIIlll[12]] = 2.llIlIlIllII("PoZQVdJ2WUo=", "XQmVB");
                2.lIIIllIllI[2.lIIlIIIlll[13]] = 2.llIlIlIIlll("cutPzrD22EQ=", "CXyYc");
                2.lIIIllIllI[2.lIIlIIIlll[14]] = 2.llIlIlIllII("SanSxFEBSEY=", "EosXZ");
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
                        statement = SQLite.this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(lIIIllIllI[lIIlIIIlll[0]]).append(SQLite.this.table).append(lIIIllIllI[lIIlIIIlll[1]])));
                        statement.setString(lIIlIIIlll[1], uUID.toString());
                        resultSet = statement.executeQuery();
                        if (!2.llIllIlIlll(resultSet.next() ? 1 : 0)) break block48;
                        hData.deserialize(resultSet.getString(lIIIllIllI[lIIlIIIlll[2]]));
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        String string2;
                        try {
                            sQLException.printStackTrace();
                        }
                        catch (Throwable throwable) {
                            String string3;
                            if (2.llIllIllIII(statement)) {
                                try {
                                    statement.close();
                                    "".length();
                                }
                                catch (SQLException sQLException2) {
                                    // empty catch block
                                }
                                if (((0x68 ^ 0x3D ^ 20 + 82 - -14 + 11) & (0x16 ^ 0xC ^ (0xB2 ^ 0x82) ^ -" ".length())) > 0) {
                                    return;
                                }
                            }
                            if (2.llIllIllIII(resultSet)) {
                                try {
                                    resultSet.close();
                                    "".length();
                                }
                                catch (SQLException sQLException3) {
                                    // empty catch block
                                }
                                if (-" ".length() >= "  ".length()) {
                                    return;
                                }
                            }
                            if (2.llIllIlIlll((string3 = SQLite.this.plugin.getSettings().getString(lIIIllIllI[lIIlIIIlll[11]], lIIIllIllI[lIIlIIIlll[12]])).equalsIgnoreCase(lIIIllIllI[lIIlIIIlll[13]]) ? 1 : 0)) {
                                hData.setEconomy(new EcoVault(SQLite.this.plugin, hData));
                                "".length();
                                if ((0x5C ^ 0x59) <= 0) {
                                    return;
                                }
                            } else if (2.llIllIlIlll(string3.equalsIgnoreCase(lIIIllIllI[lIIlIIIlll[14]]) ? 1 : 0)) {
                                hData.setEconomy(new EcoFEconomy(hData));
                                "".length();
                                if ("  ".length() == -" ".length()) {
                                    return;
                                }
                            } else {
                                hData.setEconomy(new EcoSkyWars(hData));
                            }
                            throw throwable;
                        }
                        if (2.llIllIllIII(statement)) {
                            try {
                                statement.close();
                                "".length();
                            }
                            catch (SQLException sQLException4) {
                                // empty catch block
                            }
                            if (-" ".length() >= 0) {
                                return;
                            }
                        }
                        if (2.llIllIllIII(resultSet)) {
                            try {
                                resultSet.close();
                                "".length();
                            }
                            catch (SQLException sQLException5) {
                                // empty catch block
                            }
                            if (" ".length() <= 0) {
                                return;
                            }
                        }
                        if (2.llIllIlIlll((string2 = SQLite.this.plugin.getSettings().getString(lIIIllIllI[lIIlIIIlll[7]], lIIIllIllI[lIIlIIIlll[8]])).equalsIgnoreCase(lIIIllIllI[lIIlIIIlll[9]]) ? 1 : 0)) {
                            hData.setEconomy(new EcoVault(SQLite.this.plugin, hData));
                            "".length();
                            if (-" ".length() > 0) {
                                return;
                            }
                        } else if (2.llIllIlIlll(string2.equalsIgnoreCase(lIIIllIllI[lIIlIIIlll[10]]) ? 1 : 0)) {
                            hData.setEconomy(new EcoFEconomy(hData));
                            "".length();
                            if (" ".length() == 0) {
                                return;
                            }
                        } else {
                            hData.setEconomy(new EcoSkyWars(hData));
                        }
                        "".length();
                        if ((161 + 118 - 140 + 59 ^ 154 + 148 - 249 + 141) == 0) {
                            return;
                        }
                    }
                }
                if (2.llIllIllIII(statement)) {
                    try {
                        statement.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        // empty catch block
                    }
                    if (" ".length() != " ".length()) {
                        return;
                    }
                }
                if (2.llIllIllIII(resultSet)) {
                    try {
                        resultSet.close();
                        "".length();
                    }
                    catch (SQLException sQLException) {
                        // empty catch block
                    }
                    if ("   ".length() <= 0) {
                        return;
                    }
                }
                if (2.llIllIlIlll((string = SQLite.this.plugin.getSettings().getString(lIIIllIllI[lIIlIIIlll[3]], lIIIllIllI[lIIlIIIlll[4]])).equalsIgnoreCase(lIIIllIllI[lIIlIIIlll[5]]) ? 1 : 0)) {
                    hData.setEconomy(new EcoVault(SQLite.this.plugin, hData));
                    "".length();
                    if (-(0x45 ^ 0x40) >= 0) {
                        return;
                    }
                } else if (2.llIllIlIlll(string.equalsIgnoreCase(lIIIllIllI[lIIlIIIlll[6]]) ? 1 : 0)) {
                    hData.setEconomy(new EcoFEconomy(hData));
                    "".length();
                    if (null != null) {
                        return;
                    }
                } else {
                    hData.setEconomy(new EcoSkyWars(hData));
                }
                "".length();
                if (((0x79 ^ 0x7E) & ~(0x35 ^ 0x32)) > " ".length()) {
                    return;
                }
            }

            private static String llIlIlIlIII(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIlIIIlll[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIlIIIlll[0];
                while (2.llIllIlllll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((0x6B ^ 0x6F) >= ((0xA4 ^ 0x8A) & ~(0x10 ^ 0x3E))) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            private static boolean llIllIllIII(Object object) {
                return object != null;
            }

            private static boolean llIllIlllll(int n, int n2) {
                return n < n2;
            }

            private static boolean llIllIlIlll(int n) {
                return n != 0;
            }

            private static String llIlIlIIlll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIIIlll[8]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIIlIIIlll[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            static {
                2.llIllIlIllI();
                2.llIlIllIlII();
            }

            private static String llIlIlIllII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIIlIIIlll[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void llIllIlIllI() {
                lIIlIIIlll = new int[16];
                2.lIIlIIIlll[0] = (0x15 ^ 0x3B) & ~(0xC ^ 0x22);
                2.lIIlIIIlll[1] = " ".length();
                2.lIIlIIIlll[2] = "  ".length();
                2.lIIlIIIlll[3] = "   ".length();
                2.lIIlIIIlll[4] = 0x24 ^ 0x2B ^ (0x73 ^ 0x78);
                2.lIIlIIIlll[5] = 0x1E ^ 0x1B;
                2.lIIlIIIlll[6] = 30 + 34 - 6 + 137 ^ 141 + 195 - 186 + 47;
                2.lIIlIIIlll[7] = 69 + 100 - 20 + 1 ^ 119 + 90 - 145 + 81;
                2.lIIlIIIlll[8] = 105 + 70 - 131 + 83 ^ (0x21 ^ 0x56);
                2.lIIlIIIlll[9] = 0x66 ^ 0x6F;
                2.lIIlIIIlll[10] = 0x2A ^ 0x20;
                2.lIIlIIIlll[11] = 0xA8 ^ 0xBC ^ (0x41 ^ 0x5E);
                2.lIIlIIIlll[12] = 0xE2 ^ 0x95 ^ (0x62 ^ 0x19);
                2.lIIlIIIlll[13] = 0xCB ^ 0xC6;
                2.lIIlIIIlll[14] = 0x5C ^ 0x52;
                2.lIIlIIIlll[15] = 0x88 ^ 0xAA ^ (0x82 ^ 0xAF);
            }
        }.runTaskAsynchronously((Plugin)this.plugin);
        "".length();
    }

    private static boolean lIIIIIIIl(Object object) {
        return object != null;
    }

    private static boolean lIIIIIllI(int n, int n2) {
        return n < n2;
    }

    @Override
    public String type() {
        return llllIl[lIlllII[17]];
    }

    @Override
    public void close() {
        if (SQLite.lIIIIIIIl(this.connection)) {
            try {
                this.connection.close();
                "".length();
            }
            catch (SQLException sQLException) {
                // empty catch block
            }
            if (-" ".length() > 0) {
                return;
            }
        }
    }

    @Override
    public boolean connect() {
        File file = new File(this.plugin.getDataFolder(), llllIl[lIlllII[1]]);
        if (SQLite.lIIIIIIII(file.exists() ? 1 : 0)) {
            try {
                file.createNewFile();
                "".length();
                "".length();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            if ("   ".length() <= " ".length()) {
                return ((0x64 ^ 0x48 ^ (6 ^ 0x27)) & (0x90 ^ 0xC6 ^ (0x54 ^ 0xF) ^ -" ".length())) != 0;
            }
        }
        try {
            Class.forName(llllIl[lIlllII[2]]);
            "".length();
            this.connection = DriverManager.getConnection(String.valueOf(new StringBuilder().append(llllIl[lIlllII[3]]).append(file)));
            return lIlllII[1];
        }
        catch (ClassNotFoundException | SQLException exception) {
            exception.printStackTrace();
            return lIlllII[0];
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public synchronized void save(HData hData) {
        block15: {
            Statement statement = null;
            statement = this.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(llllIl[lIlllII[8]]).append(this.table).append(llllIl[lIlllII[9]])));
            statement.setString(lIlllII[1], hData.serialize());
            statement.setInt(lIlllII[2], hData.getInteger(DataType.RANKED_KILLS) + hData.getInteger(DataType.SOLO_KILLS) + hData.getInteger(DataType.TEAM_KILLS));
            statement.setInt(lIlllII[3], hData.getInteger(DataType.RANKED_WINS) + hData.getInteger(DataType.SOLO_WINS) + hData.getInteger(DataType.TEAM_WINS));
            statement.setInt(lIlllII[4], hData.getInteger(DataType.RANKED_DEATHS) + hData.getInteger(DataType.SOLO_DEATHS) + hData.getInteger(DataType.TEAM_DEATHS));
            statement.setInt(lIlllII[5], hData.getInteger(DataType.RANKED_KILLS));
            statement.setInt(lIlllII[6], hData.getInteger(DataType.RANKED_WINS));
            statement.setString(lIlllII[7], hData.getPlayer().getUniqueId().toString());
            statement.executeUpdate();
            "".length();
            if (!SQLite.lIIIIIIIl(statement)) break block15;
            try {
                statement.close();
                "".length();
            }
            catch (SQLException sQLException) {
                "".length();
                if (-(18 + 112 - 37 + 80 ^ 38 + 119 - 87 + 99) >= 0) {
                    return;
                }
                break block15;
            }
            if (-(27 + 28 - -68 + 18 ^ 99 + 64 - 122 + 95) >= 0) {
                return;
            }
            break block15;
            catch (SQLException sQLException) {
                sQLException.printStackTrace();
                {
                    "".length();
                }
                {
                    if ((91 + 48 - 69 + 116 ^ 138 + 175 - 295 + 172) == 0) {
                        return;
                    }
                    break block15;
                }
            }
            finally {
                if (!SQLite.lIIIIIIIl(statement)) break block15;
                try {
                    statement.close();
                    "".length();
                }
                catch (SQLException sQLException3) {}
                if (((0xFD ^ 0xA5 ^ (0xD6 ^ 0xBF)) & (136 + 133 - 194 + 76 ^ 142 + 42 - 66 + 48 ^ -" ".length())) < 0) {
                    return;
                }
            }
        }
    }

    private static String lIIlllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlllII[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlllII[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIIIlIl(int n) {
        return n != 0;
    }
}

