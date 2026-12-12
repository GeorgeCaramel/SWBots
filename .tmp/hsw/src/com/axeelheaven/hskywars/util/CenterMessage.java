/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CenterMessage {
    private static final /* synthetic */ int[] lIIIlIIlI;
    private static final /* synthetic */ String[] lIIIlIIII;

    public static String getCenteredMessage(String string) {
        int n = lIIIlIIlI[0];
        int n2 = lIIIlIIlI[0];
        int n3 = lIIIlIIlI[0];
        char[] cArray = string.toCharArray();
        int n4 = cArray.length;
        int n5 = lIIIlIIlI[0];
        while (CenterMessage.lIllllllIl(n5, n4)) {
            char c = cArray[n5];
            if (CenterMessage.lIlllllllI(c, lIIIlIIlI[1])) {
                n2 = lIIIlIIlI[2];
                "".length();
                if (-"  ".length() >= 0) {
                    return null;
                }
            } else if (CenterMessage.lIllllllll(n2)) {
                n2 = lIIIlIIlI[0];
                if (!CenterMessage.llIIIIIIII(c, lIIIlIIlI[3]) || CenterMessage.lIlllllllI(c, lIIIlIIlI[4])) {
                    n3 = lIIIlIIlI[2];
                    "".length();
                    if (((0x4D ^ 0x1C) & ~(0xE4 ^ 0xB5)) > " ".length()) {
                        return null;
                    }
                } else {
                    n3 = lIIIlIIlI[0];
                    "".length();
                    if (((0x13 ^ 0x2B ^ (0x51 ^ 0x56)) & (32 + 76 - 58 + 114 ^ 134 + 19 - 96 + 98 ^ -" ".length())) <= -" ".length()) {
                        return null;
                    }
                }
            } else {
                int n6;
                DefaultFontInfo defaultFontInfo = DefaultFontInfo.getDefaultFontInfo(c);
                if (CenterMessage.lIllllllll(n3)) {
                    n6 = defaultFontInfo.getBoldLength();
                    "".length();
                    if (((0xAA ^ 0xAD) & ~(0x94 ^ 0x93)) != 0) {
                        return null;
                    }
                } else {
                    n6 = defaultFontInfo.getLength();
                }
                n += n6;
                ++n;
            }
            ++n5;
            "".length();
            if (((0x65 ^ 0x46 ^ (0xDC ^ 0xA1)) & (202 + 147 - 241 + 126 ^ 58 + 23 - 29 + 128 ^ -" ".length())) == 0) continue;
            return null;
        }
        int n7 = n / lIIIlIIlI[5];
        n4 = lIIIlIIlI[6] - n7;
        n5 = DefaultFontInfo.SPACE.getLength() + lIIIlIIlI[2];
        StringBuilder stringBuilder = new StringBuilder();
        int n8 = lIIIlIIlI[0];
        while (CenterMessage.lIllllllIl(n8, n4)) {
            stringBuilder.append(lIIIlIIII[lIIIlIIlI[0]]);
            "".length();
            n8 += n5;
            "".length();
            if (((0xED ^ 0xB3) & ~(0x4E ^ 0x10)) != -" ".length()) continue;
            return null;
        }
        return String.valueOf(new StringBuilder().append(((Object)stringBuilder).toString()).append(string));
    }

    public static void sendCenteredMessage(CommandSender commandSender, String string) {
        commandSender.sendMessage(CenterMessage.getCenteredMessage(string));
    }

    private static boolean lIllllllll(int n) {
        return n != 0;
    }

    private static String lIllllIllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIlIIlI[5], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIlllllIII() {
        lIIIlIIII = new String[lIIIlIIlI[2]];
        CenterMessage.lIIIlIIII[CenterMessage.lIIIlIIlI[0]] = CenterMessage.lIllllIllI("6HCKpUKYS7A=", "DGeEz");
    }

    static {
        CenterMessage.lIllllllII();
        CenterMessage.lIlllllIII();
    }

    private static boolean lIllllllIl(int n, int n2) {
        return n < n2;
    }

    private static boolean llIIIIIIII(int n, int n2) {
        return n != n2;
    }

    public static void sendCenteredMessage(Player player, String string) {
        player.sendMessage(CenterMessage.getCenteredMessage(string));
    }

    private static void lIllllllII() {
        lIIIlIIlI = new int[7];
        CenterMessage.lIIIlIIlI[0] = (0x44 ^ 0x76 ^ (0xE9 ^ 0xBB)) & (128 + 209 - 259 + 145 ^ 24 + 26 - -2 + 139 ^ -" ".length());
        CenterMessage.lIIIlIIlI[1] = (0xA4 ^ 0x9C) + (0x26 ^ 0xC) - -(0x2A ^ 0x1F) + (0x80 ^ 0x90);
        CenterMessage.lIIIlIIlI[2] = " ".length();
        CenterMessage.lIIIlIIlI[3] = 0x9C ^ 0xA5 ^ (0x51 ^ 4);
        CenterMessage.lIIIlIIlI[4] = 4 ^ 0x26 ^ (0x10 ^ 0x7E);
        CenterMessage.lIIIlIIlI[5] = "  ".length();
        CenterMessage.lIIIlIIlI[6] = 13 + 126 - 17 + 32;
    }

    private static boolean lIlllllllI(int n, int n2) {
        return n == n2;
    }

    public static final class DefaultFontInfo
    extends Enum<DefaultFontInfo> {
        public static final /* synthetic */ /* enum */ DefaultFontInfo COMMA;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_4;
        public static final /* synthetic */ /* enum */ DefaultFontInfo h;
        public static final /* synthetic */ /* enum */ DefaultFontInfo SLASH;
        public static final /* synthetic */ /* enum */ DefaultFontInfo K;
        public static final /* synthetic */ /* enum */ DefaultFontInfo B;
        public static final /* synthetic */ /* enum */ DefaultFontInfo d;
        private static final /* synthetic */ String[] lIIIlllI;
        public static final /* synthetic */ /* enum */ DefaultFontInfo SINGLE_QUOTE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo A;
        public static final /* synthetic */ /* enum */ DefaultFontInfo DOLLAR_SIGN;
        public static final /* synthetic */ /* enum */ DefaultFontInfo r;
        public static final /* synthetic */ /* enum */ DefaultFontInfo TILDE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo G;
        public static final /* synthetic */ /* enum */ DefaultFontInfo SEMI_COLON;
        public static final /* synthetic */ /* enum */ DefaultFontInfo J;
        public static final /* synthetic */ /* enum */ DefaultFontInfo e;
        public static final /* synthetic */ /* enum */ DefaultFontInfo n;
        public static final /* synthetic */ /* enum */ DefaultFontInfo i;
        public static final /* synthetic */ /* enum */ DefaultFontInfo y;
        public static final /* synthetic */ /* enum */ DefaultFontInfo S;
        public static final /* synthetic */ /* enum */ DefaultFontInfo P;
        public static final /* synthetic */ /* enum */ DefaultFontInfo PLUS_SIGN;
        public static final /* synthetic */ /* enum */ DefaultFontInfo AMPERSAND;
        public static final /* synthetic */ /* enum */ DefaultFontInfo a;
        public static final /* synthetic */ /* enum */ DefaultFontInfo UNDERSCORE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo RIGHT_BRACKET;
        public static final /* synthetic */ /* enum */ DefaultFontInfo b;
        public static final /* synthetic */ /* enum */ DefaultFontInfo QUESTION_MARK;
        public static final /* synthetic */ /* enum */ DefaultFontInfo Q;
        public static final /* synthetic */ /* enum */ DefaultFontInfo LEFT_PARENTHESIS;
        public static final /* synthetic */ /* enum */ DefaultFontInfo RIGHT_PERENTHESIS;
        public static final /* synthetic */ /* enum */ DefaultFontInfo MINUS;
        private /* synthetic */ int length;
        public static final /* synthetic */ /* enum */ DefaultFontInfo L;
        public static final /* synthetic */ /* enum */ DefaultFontInfo C;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_9;
        public static final /* synthetic */ /* enum */ DefaultFontInfo R;
        public static final /* synthetic */ /* enum */ DefaultFontInfo LEFT_BRACKET;
        public static final /* synthetic */ /* enum */ DefaultFontInfo o;
        public static final /* synthetic */ /* enum */ DefaultFontInfo z;
        public static final /* synthetic */ /* enum */ DefaultFontInfo l;
        public static final /* synthetic */ /* enum */ DefaultFontInfo g;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_8;
        public static final /* synthetic */ /* enum */ DefaultFontInfo W;
        public static final /* synthetic */ /* enum */ DefaultFontInfo f;
        public static final /* synthetic */ /* enum */ DefaultFontInfo v;
        public static final /* synthetic */ /* enum */ DefaultFontInfo DEFAULT;
        public static final /* synthetic */ /* enum */ DefaultFontInfo w;
        public static final /* synthetic */ /* enum */ DefaultFontInfo LINE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo u;
        private static final /* synthetic */ int[] lIIIIIIll;
        public static final /* synthetic */ /* enum */ DefaultFontInfo M;
        public static final /* synthetic */ /* enum */ DefaultFontInfo LEFT_ARROW;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_6;
        public static final /* synthetic */ /* enum */ DefaultFontInfo k;
        public static final /* synthetic */ /* enum */ DefaultFontInfo V;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_7;
        public static final /* synthetic */ /* enum */ DefaultFontInfo ASTERISK;
        public static final /* synthetic */ /* enum */ DefaultFontInfo E;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_3;
        public static final /* synthetic */ /* enum */ DefaultFontInfo LEFT_CURL_BRACE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_5;
        public static final /* synthetic */ /* enum */ DefaultFontInfo TICK;
        public static final /* synthetic */ /* enum */ DefaultFontInfo EQUALS_SIGN;
        public static final /* synthetic */ /* enum */ DefaultFontInfo COLON;
        public static final /* synthetic */ /* enum */ DefaultFontInfo SPACE;
        private /* synthetic */ char character;
        private static final /* synthetic */ DefaultFontInfo[] $VALUES;
        public static final /* synthetic */ /* enum */ DefaultFontInfo D;
        public static final /* synthetic */ /* enum */ DefaultFontInfo p;
        public static final /* synthetic */ /* enum */ DefaultFontInfo N;
        public static final /* synthetic */ /* enum */ DefaultFontInfo BACK_SLASH;
        public static final /* synthetic */ /* enum */ DefaultFontInfo PERIOD;
        public static final /* synthetic */ /* enum */ DefaultFontInfo I;
        public static final /* synthetic */ /* enum */ DefaultFontInfo s;
        public static final /* synthetic */ /* enum */ DefaultFontInfo RIGHT_ARROW;
        public static final /* synthetic */ /* enum */ DefaultFontInfo t;
        public static final /* synthetic */ /* enum */ DefaultFontInfo RIGHT_CURL_BRACE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo c;
        public static final /* synthetic */ /* enum */ DefaultFontInfo EXCLAMATION_POINT;
        public static final /* synthetic */ /* enum */ DefaultFontInfo X;
        public static final /* synthetic */ /* enum */ DefaultFontInfo U;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_2;
        public static final /* synthetic */ /* enum */ DefaultFontInfo q;
        public static final /* synthetic */ /* enum */ DefaultFontInfo x;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_SIGN;
        public static final /* synthetic */ /* enum */ DefaultFontInfo UP_ARROW;
        public static final /* synthetic */ /* enum */ DefaultFontInfo F;
        public static final /* synthetic */ /* enum */ DefaultFontInfo Z;
        public static final /* synthetic */ /* enum */ DefaultFontInfo Y;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_0;
        public static final /* synthetic */ /* enum */ DefaultFontInfo T;
        public static final /* synthetic */ /* enum */ DefaultFontInfo H;
        public static final /* synthetic */ /* enum */ DefaultFontInfo O;
        public static final /* synthetic */ /* enum */ DefaultFontInfo j;
        public static final /* synthetic */ /* enum */ DefaultFontInfo AT_SYMBOL;
        public static final /* synthetic */ /* enum */ DefaultFontInfo NUM_1;
        public static final /* synthetic */ /* enum */ DefaultFontInfo DOUBLE_QUOTE;
        public static final /* synthetic */ /* enum */ DefaultFontInfo m;
        public static final /* synthetic */ /* enum */ DefaultFontInfo PERCENT;

        private static String llIIllIIl(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(lIIIIIIll[5], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        public static DefaultFontInfo getDefaultFontInfo(char c) {
            DefaultFontInfo[] defaultFontInfoArray = DefaultFontInfo.values();
            int n = defaultFontInfoArray.length;
            int n2 = lIIIIIIll[0];
            while (DefaultFontInfo.llIIlIllIl(n2, n)) {
                DefaultFontInfo defaultFontInfo = defaultFontInfoArray[n2];
                if (DefaultFontInfo.llIIlIlllI(defaultFontInfo.getCharacter(), c)) {
                    return defaultFontInfo;
                }
                ++n2;
                "".length();
                if (null == null) continue;
                return null;
            }
            return DEFAULT;
        }

        private static void lllllIIlI() {
            lIIIlllI = new String[lIIIIIIll[126]];
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[0]] = DefaultFontInfo.llIIllIII("3N121wcGA1Y=", "ABTck");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[1]] = DefaultFontInfo.llIIllIIl("63h1ZjUcOXU=", "GCITO");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[5]] = DefaultFontInfo.llIIllIlI("Iw==", "agsOm");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[7]] = DefaultFontInfo.llIIllIII("QHqd5UKzDHw=", "rEbwh");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[9]] = DefaultFontInfo.llIIllIII("hh89qCVhYOQ=", "uCrom");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[3]] = DefaultFontInfo.llIIllIlI("Eg==", "qMgLc");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[12]] = DefaultFontInfo.llIIllIlI("Ag==", "FxbhA");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[14]] = DefaultFontInfo.llIIllIIl("gI2PkCfERUo=", "ecvwb");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[16]] = DefaultFontInfo.llIIllIlI("LA==", "iGZOv");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[18]] = DefaultFontInfo.llIIllIII("6kVaaCo7liY=", "bAJgc");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[20]] = DefaultFontInfo.llIIllIII("2pAdgNYxwDw=", "LIbjn");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[22]] = DefaultFontInfo.llIIllIIl("QKy5DnAzDOI=", "XvBdc");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[24]] = DefaultFontInfo.llIIllIIl("0VuCwPRc2c4=", "dQdbr");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[26]] = DefaultFontInfo.llIIllIII("M0WPOPZBziI=", "jSrYM");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[28]] = DefaultFontInfo.llIIllIIl("nKXsx6qvEDc=", "nCoQB");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[30]] = DefaultFontInfo.llIIllIIl("cZh5LeF6U78=", "eqiXA");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[32]] = DefaultFontInfo.llIIllIIl("UMkpbf4KpSY=", "gSdxv");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[34]] = DefaultFontInfo.llIIllIII("HBoSvMqhy84=", "ghDNT");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[36]] = DefaultFontInfo.llIIllIII("PEH8fl7x1Ik=", "XdStU");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[38]] = DefaultFontInfo.llIIllIlI("Bg==", "leSIc");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[40]] = DefaultFontInfo.llIIllIII("AfVcs1fPRks=", "UhAuw");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[42]] = DefaultFontInfo.llIIllIII("8nzRckdIlgg=", "nmUEt");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[44]] = DefaultFontInfo.llIIllIIl("NBdD795iWXQ=", "eXmru");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[46]] = DefaultFontInfo.llIIllIIl("KIe9H7iRlTo=", "gMHPs");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[48]] = DefaultFontInfo.llIIllIIl("QS7LxjcbSjE=", "SRhZE");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[50]] = DefaultFontInfo.llIIllIlI("Hg==", "slxAp");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[52]] = DefaultFontInfo.llIIllIIl("BuMbCYl1YzY=", "EqXXV");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[54]] = DefaultFontInfo.llIIllIII("tgIJiN95U2w=", "fFgzu");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[56]] = DefaultFontInfo.llIIllIlI("LA==", "cmTYQ");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[58]] = DefaultFontInfo.llIIllIlI("Kw==", "DACEj");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[60]] = DefaultFontInfo.llIIllIIl("ACjqGun7xeE=", "eNOhn");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[62]] = DefaultFontInfo.llIIllIIl("C3y7427KmHc=", "YNdlZ");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[64]] = DefaultFontInfo.llIIllIlI("AA==", "QhBio");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[66]] = DefaultFontInfo.llIIllIlI("Ig==", "SNXTi");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[68]] = DefaultFontInfo.llIIllIIl("ti5kLrNWYEg=", "ciLQD");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[70]] = DefaultFontInfo.llIIllIlI("PA==", "NtxJY");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[72]] = DefaultFontInfo.llIIllIII("7Qn5rjtfkY4=", "jeArG");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[74]] = DefaultFontInfo.llIIllIIl("UrrGa3uPx/Y=", "Xkkli");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[76]] = DefaultFontInfo.llIIllIII("TwvuEUtSHhk=", "zFLIK");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[78]] = DefaultFontInfo.llIIllIlI("Og==", "NRhMb");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[80]] = DefaultFontInfo.llIIllIII("n63v0XrBhCI=", "CBUVQ");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[82]] = DefaultFontInfo.llIIllIlI("Jg==", "SOQSr");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[84]] = DefaultFontInfo.llIIllIII("7UIeRaKOS/c=", "QoPmt");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[86]] = DefaultFontInfo.llIIllIlI("Ew==", "epkjI");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[88]] = DefaultFontInfo.llIIllIIl("ShW9vDAYls8=", "MuXbJ");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[90]] = DefaultFontInfo.llIIllIII("RLJL1fqNoBI=", "sZpQy");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[92]] = DefaultFontInfo.llIIllIII("o2fuIjPz6sA=", "gxmTY");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[94]] = DefaultFontInfo.llIIllIlI("Nw==", "OgpTv");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[96]] = DefaultFontInfo.llIIllIII("1XEQ5OraUAE=", "NUXey");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[98]] = DefaultFontInfo.llIIllIlI("Gw==", "bbqsI");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[100]] = DefaultFontInfo.llIIllIIl("unRn5O+aZT4=", "ksCJj");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[102]] = DefaultFontInfo.llIIllIII("9l114FoNGOI=", "PEQwG");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[104]] = DefaultFontInfo.llIIllIII("vNUIRh3k5iQ=", "GsFhK");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[105]] = DefaultFontInfo.llIIllIIl("afG0loEe/vE=", "Onipa");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[106]] = DefaultFontInfo.llIIllIlI("OBIuM0o=", "vGcly");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[107]] = DefaultFontInfo.llIIllIlI("OicFLm4=", "trHqZ");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[108]] = DefaultFontInfo.llIIllIlI("OQQLGFs=", "wQFGn");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[109]] = DefaultFontInfo.llIIllIIl("zHKSqOdLlDg=", "cXFaz");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[110]] = DefaultFontInfo.llIIllIIl("qbKWWEli45M=", "vECCs");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[111]] = DefaultFontInfo.llIIllIlI("AxM8HW4=", "MFqBV");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[112]] = DefaultFontInfo.llIIllIII("WZsQgZS2P7Y=", "Mpdqs");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[113]] = DefaultFontInfo.llIIllIIl("uqisZGWIlbA=", "tVVpr");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[114]] = DefaultFontInfo.llIIllIIl("QCBzv7eE/7AemcWdA/Hvp2nN4SB2WNyp", "syrpW");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[115]] = DefaultFontInfo.llIIllIII("on4XEmZRu5Ib0u63PxZ/cw==", "Nutay");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[116]] = DefaultFontInfo.llIIllIlI("HRofFQEaCBw=", "SORJR");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[2]] = DefaultFontInfo.llIIllIIl("b0q6uL+iHftd61jJ2UfxjQ==", "sHDzI");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[6]] = DefaultFontInfo.llIIllIIl("1W9KgYLas9Y=", "hcsqG");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[10]] = DefaultFontInfo.llIIllIII("52VGDGixjoOCyaTxFTxMGQ==", "rYQwp");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[13]] = DefaultFontInfo.llIIllIlI("JSohKQY3Jj8o", "dgqlT");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[17]] = DefaultFontInfo.llIIllIII("WJNZZF1RViYhuG31/xadXg==", "lHdoz");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[21]] = DefaultFontInfo.llIIllIII("plvlv22JY/xPLYh9dk+J8nsEIgTm+NzI", "muHlV");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[25]] = DefaultFontInfo.llIIllIII("oGjU8jw5nraNSckXrKwwNb4Ce6vMTcIm", "VCtNP");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[29]] = DefaultFontInfo.llIIllIlI("NRkbPxI=", "xPUjA");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[33]] = DefaultFontInfo.llIIllIII("q5lYJnCGG7NgC0CU7gBPig==", "WmDgk");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[37]] = DefaultFontInfo.llIIllIIl("rsVlY24jxS7jBjT9L+zgJA==", "aNdJp");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[41]] = DefaultFontInfo.llIIllIII("V14F+Q5NO3IrjHYSB1AluA==", "fgMRD");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[45]] = DefaultFontInfo.llIIllIII("Hc3CZrky/AjHGcXOcB2V+g==", "LGcFA");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[49]] = DefaultFontInfo.llIIllIII("cR3uNCB1nUTabL1VmWeLqO3SjhoiVGTk", "ALffv");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[53]] = DefaultFontInfo.llIIllIIl("qZ7sNWS8N3//oQ1sx9Mxgg==", "WUbzq");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[57]] = DefaultFontInfo.llIIllIlI("IT4RLREsNQQkBjgyAg==", "swVeE");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[61]] = DefaultFontInfo.llIIllIIl("6ebj3QBh+EU=", "WnhVT");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[65]] = DefaultFontInfo.llIIllIlI("NgwAOwgmBgE9GQ==", "eIMrW");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[69]] = DefaultFontInfo.llIIllIlI("NxkhOC02CSUvLicT", "sVtza");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[73]] = DefaultFontInfo.llIIllIIl("LDg9TwqOooPrJqMwVgCMEQ==", "LMkBA");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[77]] = DefaultFontInfo.llIIllIlI("Dw4tOi0CGTkhJQ==", "CKknr");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[81]] = DefaultFontInfo.llIIllIIl("ME8A5sSp8+UspE6v5wg4JQ==", "ffvdw");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[85]] = DefaultFontInfo.llIIllIIl("npQGCgYtvS8MYreHtgQ7HA==", "xqYgF");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[89]] = DefaultFontInfo.llIIllIII("5mN4QVPDQS0=", "wlFgt");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[93]] = DefaultFontInfo.llIIllIII("TrVoteVVdAkWcIXQWpsWrg==", "TFVWo");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[97]] = DefaultFontInfo.llIIllIIl("5EohvXzuVls=", "aacDW");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[101]] = DefaultFontInfo.llIIllIIl("9tFjDUZt6Jg=", "JAZqz");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[121]] = DefaultFontInfo.llIIllIIl("K22UICoylFc=", "wgCuk");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[123]] = DefaultFontInfo.llIIllIIl("+K6COQ/JuqA=", "rTmHP");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[122]] = DefaultFontInfo.llIIllIII("jDDvV4+prFY=", "zDERP");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[117]] = DefaultFontInfo.llIIllIII("iFcyiECVTPk=", "MbfcL");
            DefaultFontInfo.lIIIlllI[DefaultFontInfo.lIIIIIIll[118]] = DefaultFontInfo.llIIllIIl("tQdmfalkLOw=", "muECO");
        }

        static {
            DefaultFontInfo.llIIlIllII();
            DefaultFontInfo.lllllIIlI();
            A = new DefaultFontInfo(lIIIIIIll[2], lIIIIIIll[3]);
            a = new DefaultFontInfo(lIIIIIIll[4], lIIIIIIll[3]);
            B = new DefaultFontInfo(lIIIIIIll[6], lIIIIIIll[3]);
            b = new DefaultFontInfo(lIIIIIIll[8], lIIIIIIll[3]);
            C = new DefaultFontInfo(lIIIIIIll[10], lIIIIIIll[3]);
            c = new DefaultFontInfo(lIIIIIIll[11], lIIIIIIll[3]);
            D = new DefaultFontInfo(lIIIIIIll[13], lIIIIIIll[3]);
            d = new DefaultFontInfo(lIIIIIIll[15], lIIIIIIll[3]);
            E = new DefaultFontInfo(lIIIIIIll[17], lIIIIIIll[3]);
            e = new DefaultFontInfo(lIIIIIIll[19], lIIIIIIll[3]);
            F = new DefaultFontInfo(lIIIIIIll[21], lIIIIIIll[3]);
            f = new DefaultFontInfo(lIIIIIIll[23], lIIIIIIll[9]);
            G = new DefaultFontInfo(lIIIIIIll[25], lIIIIIIll[3]);
            g = new DefaultFontInfo(lIIIIIIll[27], lIIIIIIll[3]);
            H = new DefaultFontInfo(lIIIIIIll[29], lIIIIIIll[3]);
            h = new DefaultFontInfo(lIIIIIIll[31], lIIIIIIll[3]);
            I = new DefaultFontInfo(lIIIIIIll[33], lIIIIIIll[7]);
            i = new DefaultFontInfo(lIIIIIIll[35], lIIIIIIll[1]);
            J = new DefaultFontInfo(lIIIIIIll[37], lIIIIIIll[3]);
            j = new DefaultFontInfo(lIIIIIIll[39], lIIIIIIll[3]);
            K = new DefaultFontInfo(lIIIIIIll[41], lIIIIIIll[3]);
            k = new DefaultFontInfo(lIIIIIIll[43], lIIIIIIll[9]);
            L = new DefaultFontInfo(lIIIIIIll[45], lIIIIIIll[3]);
            l = new DefaultFontInfo(lIIIIIIll[47], lIIIIIIll[1]);
            M = new DefaultFontInfo(lIIIIIIll[49], lIIIIIIll[3]);
            m = new DefaultFontInfo(lIIIIIIll[51], lIIIIIIll[3]);
            N = new DefaultFontInfo(lIIIIIIll[53], lIIIIIIll[3]);
            n = new DefaultFontInfo(lIIIIIIll[55], lIIIIIIll[3]);
            O = new DefaultFontInfo(lIIIIIIll[57], lIIIIIIll[3]);
            o = new DefaultFontInfo(lIIIIIIll[59], lIIIIIIll[3]);
            P = new DefaultFontInfo(lIIIIIIll[61], lIIIIIIll[3]);
            p = new DefaultFontInfo(lIIIIIIll[63], lIIIIIIll[3]);
            Q = new DefaultFontInfo(lIIIIIIll[65], lIIIIIIll[3]);
            q = new DefaultFontInfo(lIIIIIIll[67], lIIIIIIll[3]);
            R = new DefaultFontInfo(lIIIIIIll[69], lIIIIIIll[3]);
            r = new DefaultFontInfo(lIIIIIIll[71], lIIIIIIll[3]);
            S = new DefaultFontInfo(lIIIIIIll[73], lIIIIIIll[3]);
            s = new DefaultFontInfo(lIIIIIIll[75], lIIIIIIll[3]);
            T = new DefaultFontInfo(lIIIIIIll[77], lIIIIIIll[3]);
            t = new DefaultFontInfo(lIIIIIIll[79], lIIIIIIll[9]);
            U = new DefaultFontInfo(lIIIIIIll[81], lIIIIIIll[3]);
            u = new DefaultFontInfo(lIIIIIIll[83], lIIIIIIll[3]);
            V = new DefaultFontInfo(lIIIIIIll[85], lIIIIIIll[3]);
            v = new DefaultFontInfo(lIIIIIIll[87], lIIIIIIll[3]);
            W = new DefaultFontInfo(lIIIIIIll[89], lIIIIIIll[3]);
            w = new DefaultFontInfo(lIIIIIIll[91], lIIIIIIll[3]);
            X = new DefaultFontInfo(lIIIIIIll[93], lIIIIIIll[3]);
            x = new DefaultFontInfo(lIIIIIIll[95], lIIIIIIll[3]);
            Y = new DefaultFontInfo(lIIIIIIll[97], lIIIIIIll[3]);
            y = new DefaultFontInfo(lIIIIIIll[99], lIIIIIIll[3]);
            Z = new DefaultFontInfo(lIIIIIIll[101], lIIIIIIll[3]);
            z = new DefaultFontInfo(lIIIIIIll[103], lIIIIIIll[3]);
            NUM_1 = new DefaultFontInfo(lIIIIIIll[98], lIIIIIIll[3]);
            NUM_2 = new DefaultFontInfo(lIIIIIIll[100], lIIIIIIll[3]);
            NUM_3 = new DefaultFontInfo(lIIIIIIll[102], lIIIIIIll[3]);
            NUM_4 = new DefaultFontInfo(lIIIIIIll[104], lIIIIIIll[3]);
            NUM_5 = new DefaultFontInfo(lIIIIIIll[105], lIIIIIIll[3]);
            NUM_6 = new DefaultFontInfo(lIIIIIIll[106], lIIIIIIll[3]);
            NUM_7 = new DefaultFontInfo(lIIIIIIll[107], lIIIIIIll[3]);
            NUM_8 = new DefaultFontInfo(lIIIIIIll[108], lIIIIIIll[3]);
            NUM_9 = new DefaultFontInfo(lIIIIIIll[109], lIIIIIIll[3]);
            NUM_0 = new DefaultFontInfo(lIIIIIIll[96], lIIIIIIll[3]);
            EXCLAMATION_POINT = new DefaultFontInfo(lIIIIIIll[66], lIIIIIIll[1]);
            AT_SYMBOL = new DefaultFontInfo(lIIIIIIll[116], lIIIIIIll[12]);
            NUM_SIGN = new DefaultFontInfo(lIIIIIIll[70], lIIIIIIll[3]);
            DOLLAR_SIGN = new DefaultFontInfo(lIIIIIIll[72], lIIIIIIll[3]);
            PERCENT = new DefaultFontInfo(lIIIIIIll[74], lIIIIIIll[3]);
            UP_ARROW = new DefaultFontInfo(lIIIIIIll[117], lIIIIIIll[3]);
            AMPERSAND = new DefaultFontInfo(lIIIIIIll[76], lIIIIIIll[3]);
            ASTERISK = new DefaultFontInfo(lIIIIIIll[84], lIIIIIIll[3]);
            LEFT_PARENTHESIS = new DefaultFontInfo(lIIIIIIll[80], lIIIIIIll[9]);
            RIGHT_PERENTHESIS = new DefaultFontInfo(lIIIIIIll[82], lIIIIIIll[9]);
            MINUS = new DefaultFontInfo(lIIIIIIll[90], lIIIIIIll[3]);
            UNDERSCORE = new DefaultFontInfo(lIIIIIIll[118], lIIIIIIll[3]);
            PLUS_SIGN = new DefaultFontInfo(lIIIIIIll[86], lIIIIIIll[3]);
            EQUALS_SIGN = new DefaultFontInfo(lIIIIIIll[113], lIIIIIIll[3]);
            LEFT_CURL_BRACE = new DefaultFontInfo(lIIIIIIll[119], lIIIIIIll[9]);
            RIGHT_CURL_BRACE = new DefaultFontInfo(lIIIIIIll[120], lIIIIIIll[9]);
            LEFT_BRACKET = new DefaultFontInfo(lIIIIIIll[121], lIIIIIIll[7]);
            RIGHT_BRACKET = new DefaultFontInfo(lIIIIIIll[122], lIIIIIIll[7]);
            COLON = new DefaultFontInfo(lIIIIIIll[110], lIIIIIIll[1]);
            SEMI_COLON = new DefaultFontInfo(lIIIIIIll[111], lIIIIIIll[1]);
            DOUBLE_QUOTE = new DefaultFontInfo(lIIIIIIll[68], lIIIIIIll[7]);
            SINGLE_QUOTE = new DefaultFontInfo(lIIIIIIll[78], lIIIIIIll[1]);
            LEFT_ARROW = new DefaultFontInfo(lIIIIIIll[112], lIIIIIIll[9]);
            RIGHT_ARROW = new DefaultFontInfo(lIIIIIIll[114], lIIIIIIll[9]);
            QUESTION_MARK = new DefaultFontInfo(lIIIIIIll[115], lIIIIIIll[3]);
            SLASH = new DefaultFontInfo(lIIIIIIll[94], lIIIIIIll[3]);
            BACK_SLASH = new DefaultFontInfo(lIIIIIIll[123], lIIIIIIll[3]);
            LINE = new DefaultFontInfo(lIIIIIIll[124], lIIIIIIll[1]);
            TILDE = new DefaultFontInfo(lIIIIIIll[125], lIIIIIIll[3]);
            TICK = new DefaultFontInfo(lIIIIIIll[126], lIIIIIIll[5]);
            PERIOD = new DefaultFontInfo(lIIIIIIll[92], lIIIIIIll[1]);
            COMMA = new DefaultFontInfo(lIIIIIIll[88], lIIIIIIll[1]);
            SPACE = new DefaultFontInfo(lIIIIIIll[64], lIIIIIIll[7]);
            DEFAULT = new DefaultFontInfo(lIIIIIIll[4], lIIIIIIll[9]);
            DefaultFontInfo[] defaultFontInfoArray = new DefaultFontInfo[lIIIIIIll[126]];
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[0]] = A;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[1]] = a;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[5]] = B;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[7]] = b;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[9]] = C;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[3]] = c;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[12]] = D;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[14]] = d;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[16]] = E;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[18]] = e;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[20]] = F;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[22]] = f;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[24]] = G;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[26]] = g;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[28]] = H;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[30]] = h;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[32]] = I;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[34]] = i;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[36]] = J;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[38]] = j;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[40]] = K;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[42]] = k;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[44]] = L;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[46]] = l;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[48]] = M;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[50]] = m;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[52]] = N;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[54]] = n;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[56]] = O;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[58]] = o;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[60]] = P;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[62]] = p;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[64]] = Q;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[66]] = q;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[68]] = R;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[70]] = r;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[72]] = S;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[74]] = s;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[76]] = T;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[78]] = t;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[80]] = U;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[82]] = u;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[84]] = V;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[86]] = v;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[88]] = W;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[90]] = w;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[92]] = X;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[94]] = x;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[96]] = Y;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[98]] = y;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[100]] = Z;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[102]] = z;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[104]] = NUM_1;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[105]] = NUM_2;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[106]] = NUM_3;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[107]] = NUM_4;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[108]] = NUM_5;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[109]] = NUM_6;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[110]] = NUM_7;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[111]] = NUM_8;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[112]] = NUM_9;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[113]] = NUM_0;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[114]] = EXCLAMATION_POINT;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[115]] = AT_SYMBOL;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[116]] = NUM_SIGN;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[2]] = DOLLAR_SIGN;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[6]] = PERCENT;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[10]] = UP_ARROW;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[13]] = AMPERSAND;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[17]] = ASTERISK;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[21]] = LEFT_PARENTHESIS;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[25]] = RIGHT_PERENTHESIS;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[29]] = MINUS;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[33]] = UNDERSCORE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[37]] = PLUS_SIGN;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[41]] = EQUALS_SIGN;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[45]] = LEFT_CURL_BRACE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[49]] = RIGHT_CURL_BRACE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[53]] = LEFT_BRACKET;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[57]] = RIGHT_BRACKET;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[61]] = COLON;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[65]] = SEMI_COLON;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[69]] = DOUBLE_QUOTE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[73]] = SINGLE_QUOTE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[77]] = LEFT_ARROW;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[81]] = RIGHT_ARROW;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[85]] = QUESTION_MARK;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[89]] = SLASH;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[93]] = BACK_SLASH;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[97]] = LINE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[101]] = TILDE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[121]] = TICK;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[123]] = PERIOD;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[122]] = COMMA;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[117]] = SPACE;
            defaultFontInfoArray[DefaultFontInfo.lIIIIIIll[118]] = DEFAULT;
            $VALUES = defaultFontInfoArray;
        }

        public char getCharacter() {
            return this.character;
        }

        private static boolean llIIlIlllI(int n, int n2) {
            return n == n2;
        }

        private DefaultFontInfo(char c, int n2) {
            this.character = c;
            this.length = n2;
        }

        private static void llIIlIllII() {
            lIIIIIIll = new int[127];
            DefaultFontInfo.lIIIIIIll[0] = (7 ^ 0x4D) & ~(0xD1 ^ 0x9B);
            DefaultFontInfo.lIIIIIIll[1] = " ".length();
            DefaultFontInfo.lIIIIIIll[2] = 0x81 ^ 0xC0;
            DefaultFontInfo.lIIIIIIll[3] = 0x6E ^ 0x24 ^ (0xE ^ 0x41);
            DefaultFontInfo.lIIIIIIll[4] = 181 + 63 - 54 + 11 ^ 76 + 64 - 109 + 137;
            DefaultFontInfo.lIIIIIIll[5] = "  ".length();
            DefaultFontInfo.lIIIIIIll[6] = 0x6E ^ 0x79 ^ (0xE6 ^ 0xB3);
            DefaultFontInfo.lIIIIIIll[7] = "   ".length();
            DefaultFontInfo.lIIIIIIll[8] = 1 ^ 0x63;
            DefaultFontInfo.lIIIIIIll[9] = 0xA7 ^ 0xA3;
            DefaultFontInfo.lIIIIIIll[10] = 0x3B ^ 0x78;
            DefaultFontInfo.lIIIIIIll[11] = 0x42 ^ 9 ^ (0x79 ^ 0x51);
            DefaultFontInfo.lIIIIIIll[12] = 0x8C ^ 0x8A;
            DefaultFontInfo.lIIIIIIll[13] = 0x4E ^ 0xA;
            DefaultFontInfo.lIIIIIIll[14] = 106 + 10 - 28 + 110 ^ 90 + 42 - 130 + 191;
            DefaultFontInfo.lIIIIIIll[15] = 0x61 ^ 5;
            DefaultFontInfo.lIIIIIIll[16] = 0x46 ^ 0x4D ^ "   ".length();
            DefaultFontInfo.lIIIIIIll[17] = 0xEB ^ 0xA1 ^ (0x18 ^ 0x17);
            DefaultFontInfo.lIIIIIIll[18] = 0xAE ^ 0xA7;
            DefaultFontInfo.lIIIIIIll[19] = 0x77 ^ 0x12;
            DefaultFontInfo.lIIIIIIll[20] = 0xAB ^ 0xA1;
            DefaultFontInfo.lIIIIIIll[21] = 155 + 189 - 253 + 151 ^ 168 + 177 - 274 + 109;
            DefaultFontInfo.lIIIIIIll[22] = 0x8F ^ 0x84;
            DefaultFontInfo.lIIIIIIll[23] = 0xA4 ^ 0xC2;
            DefaultFontInfo.lIIIIIIll[24] = 0x64 ^ 0x68;
            DefaultFontInfo.lIIIIIIll[25] = 0xC9 ^ 0x8E;
            DefaultFontInfo.lIIIIIIll[26] = 0xB9 ^ 0xB4;
            DefaultFontInfo.lIIIIIIll[27] = 0xE ^ 0x69;
            DefaultFontInfo.lIIIIIIll[28] = 0x1C ^ 0x12;
            DefaultFontInfo.lIIIIIIll[29] = 0x1E ^ 0x56;
            DefaultFontInfo.lIIIIIIll[30] = 18 + 78 - -31 + 73 ^ 15 + 174 - -9 + 1;
            DefaultFontInfo.lIIIIIIll[31] = 0xEF ^ 0x87;
            DefaultFontInfo.lIIIIIIll[32] = 0x22 ^ 0x32;
            DefaultFontInfo.lIIIIIIll[33] = 64 + 103 - 150 + 231 ^ 15 + 82 - -30 + 50;
            DefaultFontInfo.lIIIIIIll[34] = 0xEA ^ 0x99 ^ (0x52 ^ 0x30);
            DefaultFontInfo.lIIIIIIll[35] = 0x35 ^ 0x5C;
            DefaultFontInfo.lIIIIIIll[36] = 0xE0 ^ 0x97 ^ (0x22 ^ 0x47);
            DefaultFontInfo.lIIIIIIll[37] = 0xD6 ^ 0x9C;
            DefaultFontInfo.lIIIIIIll[38] = 0xE1 ^ 0xBB ^ (0xF0 ^ 0xB9);
            DefaultFontInfo.lIIIIIIll[39] = 0x24 ^ 0x4E;
            DefaultFontInfo.lIIIIIIll[40] = 0x19 ^ 0xD;
            DefaultFontInfo.lIIIIIIll[41] = 0x6E ^ 0x25;
            DefaultFontInfo.lIIIIIIll[42] = 0 ^ 0x64 ^ (9 ^ 0x78);
            DefaultFontInfo.lIIIIIIll[43] = 0xD5 ^ 0xBE;
            DefaultFontInfo.lIIIIIIll[44] = 0x77 ^ 0x61;
            DefaultFontInfo.lIIIIIIll[45] = 0xE5 ^ 0xA9;
            DefaultFontInfo.lIIIIIIll[46] = 0x56 ^ 0x26 ^ (0xA3 ^ 0xC4);
            DefaultFontInfo.lIIIIIIll[47] = 0x5C ^ 0x30;
            DefaultFontInfo.lIIIIIIll[48] = 0x37 ^ 0x2F;
            DefaultFontInfo.lIIIIIIll[49] = 0x2D ^ 0x60;
            DefaultFontInfo.lIIIIIIll[50] = 0xD ^ 0x1A ^ (0x26 ^ 0x28);
            DefaultFontInfo.lIIIIIIll[51] = 0xC9 ^ 0xA4;
            DefaultFontInfo.lIIIIIIll[52] = 0x60 ^ 0x7A;
            DefaultFontInfo.lIIIIIIll[53] = 42 + 17 - -57 + 95 ^ 84 + 84 - 79 + 68;
            DefaultFontInfo.lIIIIIIll[54] = 7 ^ 0x1C;
            DefaultFontInfo.lIIIIIIll[55] = 0x65 ^ 0xB;
            DefaultFontInfo.lIIIIIIll[56] = 107 + 26 - 132 + 181 ^ 28 + 27 - -79 + 36;
            DefaultFontInfo.lIIIIIIll[57] = 0x52 ^ 0x1D;
            DefaultFontInfo.lIIIIIIll[58] = 31 + 107 - 39 + 36 ^ 116 + 103 - 134 + 69;
            DefaultFontInfo.lIIIIIIll[59] = 0xDF ^ 0x98 ^ (0xA5 ^ 0x8D);
            DefaultFontInfo.lIIIIIIll[60] = 0x58 ^ 0x46;
            DefaultFontInfo.lIIIIIIll[61] = 0x6E ^ 0x3E;
            DefaultFontInfo.lIIIIIIll[62] = 0x82 ^ 0x9D;
            DefaultFontInfo.lIIIIIIll[63] = 0x72 ^ 0x69 ^ (0x2A ^ 0x41);
            DefaultFontInfo.lIIIIIIll[64] = 71 + 46 - 58 + 86 ^ 153 + 50 - 191 + 165;
            DefaultFontInfo.lIIIIIIll[65] = 116 + 29 - -6 + 99 ^ 22 + 142 - 4 + 11;
            DefaultFontInfo.lIIIIIIll[66] = 0x52 ^ 0x73;
            DefaultFontInfo.lIIIIIIll[67] = 0x5A ^ 0x2B;
            DefaultFontInfo.lIIIIIIll[68] = 42 + 90 - -12 + 0 ^ 29 + 90 - 18 + 77;
            DefaultFontInfo.lIIIIIIll[69] = 174 + 190 - 267 + 97 ^ 99 + 39 - 5 + 11;
            DefaultFontInfo.lIIIIIIll[70] = 0x70 ^ 0x53;
            DefaultFontInfo.lIIIIIIll[71] = 130 + 194 - 314 + 228 ^ 72 + 83 - 126 + 127;
            DefaultFontInfo.lIIIIIIll[72] = 0x26 ^ 2;
            DefaultFontInfo.lIIIIIIll[73] = 2 ^ 0x46 ^ (0x37 ^ 0x20);
            DefaultFontInfo.lIIIIIIll[74] = 0x3C ^ 0x49 ^ (0x4F ^ 0x1F);
            DefaultFontInfo.lIIIIIIll[75] = 50 + 212 - 227 + 184 ^ 47 + 144 - 165 + 142;
            DefaultFontInfo.lIIIIIIll[76] = 0xE4 ^ 0xC2;
            DefaultFontInfo.lIIIIIIll[77] = 0x23 ^ 0x77;
            DefaultFontInfo.lIIIIIIll[78] = 0x6C ^ 0x4B;
            DefaultFontInfo.lIIIIIIll[79] = 0x3C ^ 0x48;
            DefaultFontInfo.lIIIIIIll[80] = 0x7B ^ 0x53;
            DefaultFontInfo.lIIIIIIll[81] = 136 + 100 - 68 + 33 ^ 17 + 56 - -67 + 16;
            DefaultFontInfo.lIIIIIIll[82] = 0xA ^ 0x23;
            DefaultFontInfo.lIIIIIIll[83] = 0x26 ^ 0x53;
            DefaultFontInfo.lIIIIIIll[84] = 0x59 ^ 0x73;
            DefaultFontInfo.lIIIIIIll[85] = 11 + 117 - 94 + 113 ^ 132 + 163 - 221 + 123;
            DefaultFontInfo.lIIIIIIll[86] = 93 + 7 - 48 + 83 ^ 134 + 38 - 53 + 53;
            DefaultFontInfo.lIIIIIIll[87] = 0xC1 ^ 0xB7;
            DefaultFontInfo.lIIIIIIll[88] = 0x1C ^ 0x30;
            DefaultFontInfo.lIIIIIIll[89] = 0xE5 ^ 0xC7 ^ (0x3C ^ 0x49);
            DefaultFontInfo.lIIIIIIll[90] = 0x11 ^ 0x3C;
            DefaultFontInfo.lIIIIIIll[91] = 0x6C ^ 0x74 ^ (0xE8 ^ 0x87);
            DefaultFontInfo.lIIIIIIll[92] = 117 + 107 - 188 + 91 ^ (0x67 ^ 0x36);
            DefaultFontInfo.lIIIIIIll[93] = 0x5A ^ 2;
            DefaultFontInfo.lIIIIIIll[94] = 9 ^ 0x26;
            DefaultFontInfo.lIIIIIIll[95] = 56 + 49 - 53 + 153 ^ 88 + 77 - 93 + 109;
            DefaultFontInfo.lIIIIIIll[96] = 0x39 ^ 9;
            DefaultFontInfo.lIIIIIIll[97] = 0x98 ^ 0xC1;
            DefaultFontInfo.lIIIIIIll[98] = 0xBB ^ 0x8A;
            DefaultFontInfo.lIIIIIIll[99] = 0x6B ^ 0x38 ^ (0xB7 ^ 0x9D);
            DefaultFontInfo.lIIIIIIll[100] = 0x22 ^ 0x10;
            DefaultFontInfo.lIIIIIIll[101] = 173 + 33 - 83 + 74 ^ 36 + 149 - 105 + 79;
            DefaultFontInfo.lIIIIIIll[102] = 0x5D ^ 0x6E;
            DefaultFontInfo.lIIIIIIll[103] = 134 + 121 - 53 + 35 ^ 74 + 11 - 68 + 134;
            DefaultFontInfo.lIIIIIIll[104] = 0xA9 ^ 0x9D;
            DefaultFontInfo.lIIIIIIll[105] = 15 + 102 - -6 + 47 ^ 47 + 110 - 107 + 109;
            DefaultFontInfo.lIIIIIIll[106] = 0xA8 ^ 0x95 ^ (0x78 ^ 0x73);
            DefaultFontInfo.lIIIIIIll[107] = 104 + 86 - 58 + 3 ^ 60 + 34 - 31 + 113;
            DefaultFontInfo.lIIIIIIll[108] = 0x34 ^ 0xC;
            DefaultFontInfo.lIIIIIIll[109] = 0x9F ^ 0xB5 ^ (3 ^ 0x10);
            DefaultFontInfo.lIIIIIIll[110] = 0x6D ^ 0x57;
            DefaultFontInfo.lIIIIIIll[111] = 0x6B ^ 6 ^ (0x4F ^ 0x19);
            DefaultFontInfo.lIIIIIIll[112] = 0x73 ^ 0xB ^ (0xC ^ 0x48);
            DefaultFontInfo.lIIIIIIll[113] = 0x63 ^ 0x5E;
            DefaultFontInfo.lIIIIIIll[114] = 0x9D ^ 0xA3;
            DefaultFontInfo.lIIIIIIll[115] = 5 ^ 0x4A ^ (0x3C ^ 0x4C);
            DefaultFontInfo.lIIIIIIll[116] = 0x7E ^ 0x3E;
            DefaultFontInfo.lIIIIIIll[117] = 0x48 ^ 0x16;
            DefaultFontInfo.lIIIIIIll[118] = 0xD0 ^ 0x8F;
            DefaultFontInfo.lIIIIIIll[119] = 223 + 143 - 298 + 156 ^ 73 + 0 - 9 + 91;
            DefaultFontInfo.lIIIIIIll[120] = 0xB3 ^ 0xBE ^ (0x48 ^ 0x38);
            DefaultFontInfo.lIIIIIIll[121] = 0x6B ^ 0xE ^ (0x42 ^ 0x7C);
            DefaultFontInfo.lIIIIIIll[122] = 0x6A ^ 0x37;
            DefaultFontInfo.lIIIIIIll[123] = 0xCA ^ 0x96;
            DefaultFontInfo.lIIIIIIll[124] = 230 + 210 - 375 + 182 ^ 42 + 4 - -87 + 6;
            DefaultFontInfo.lIIIIIIll[125] = 0xF2 ^ 0x8C;
            DefaultFontInfo.lIIIIIIll[126] = 0xE6 ^ 0x86;
        }

        public static DefaultFontInfo[] values() {
            return (DefaultFontInfo[])$VALUES.clone();
        }

        private static String llIIllIlI(String string, String string2) {
            string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
            StringBuilder stringBuilder = new StringBuilder();
            char[] cArray = string2.toCharArray();
            int n = lIIIIIIll[0];
            char[] cArray2 = string.toCharArray();
            int n2 = cArray2.length;
            int n3 = lIIIIIIll[0];
            while (DefaultFontInfo.llIIlIllIl(n3, n2)) {
                char c = cArray2[n3];
                stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                "".length();
                ++n;
                ++n3;
                "".length();
                if (((0xF0 ^ 0xB8) & ~(0x3D ^ 0x75)) == 0) continue;
                return null;
            }
            return String.valueOf(stringBuilder);
        }

        public int getBoldLength() {
            if (DefaultFontInfo.llIIlIllll((Object)this, (Object)SPACE)) {
                return this.getLength();
            }
            return this.length + lIIIIIIll[1];
        }

        public int getLength() {
            return this.length;
        }

        private static boolean llIIlIllll(Object object, Object object2) {
            return object == object2;
        }

        public static DefaultFontInfo valueOf(String string) {
            return Enum.valueOf(DefaultFontInfo.class, string);
        }

        private static boolean llIIlIllIl(int n, int n2) {
            return n < n2;
        }

        private static String llIIllIII(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIIll[16]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(lIIIIIIll[5], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }
    }
}

