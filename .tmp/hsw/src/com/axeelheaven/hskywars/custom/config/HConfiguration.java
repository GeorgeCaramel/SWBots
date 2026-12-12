/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.custom.config;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.IConfig;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public abstract class HConfiguration
implements IConfig {
    private /* synthetic */ boolean newLinePerKey;
    private static final /* synthetic */ String[] lIIlIl;
    protected /* synthetic */ Map<String, List<String>> comments;
    protected /* synthetic */ File file;
    private static final /* synthetic */ int[] lIIIIIl;

    private static boolean lIllIlIl(int n) {
        return n > 0;
    }

    private static boolean lIlllIIl(int n, int n2) {
        return n != n2;
    }

    private String getPathToKey(List<String> list, int n, String string) {
        if (HConfiguration.lIlIllll(list) && HConfiguration.lIlllIII(n) && HConfiguration.lIlIllIl(n, list.size()) && HConfiguration.lIlIllll(string) && HConfiguration.lIlIllII(string.startsWith(lIIlIl[lIIIIIl[38]]) ? 1 : 0) && HConfiguration.lIlIlllI(string.contains(lIIlIl[lIIIIIl[39]]) ? 1 : 0)) {
            int n2 = this.getPrefixSpaceCount(string);
            String string2 = this.trimPrefixSpaces(string.substring(lIIIIIl[1], string.indexOf(lIIIIIl[40])));
            if (HConfiguration.lIllIlIl(n2)) {
                int n3 = n;
                int n4 = lIIIIIl[41];
                int n5 = lIIIIIl[1];
                while (HConfiguration.lIllIlIl(n3)) {
                    String string3 = list.get(--n3);
                    int n6 = this.getPrefixSpaceCount(string3);
                    if (HConfiguration.lIlIlllI(this.trim(string3).isEmpty() ? 1 : 0)) {
                        "".length();
                        if (((0x13 ^ 0x4D ^ (0x2A ^ 0x41)) & (0xB ^ 0x7C ^ (0x86 ^ 0xC4) ^ -" ".length())) <= 0) break;
                        return null;
                    }
                    if (HConfiguration.lIlIllII(this.trim(string3).startsWith(lIIlIl[lIIIIIl[42]]) ? 1 : 0) && HConfiguration.lIlIllIl(n6, n2) && HConfiguration.lIlIlllI(string3.contains(lIIlIl[lIIIIIl[43]]) ? 1 : 0)) {
                        if (HConfiguration.lIllIIll(n6) && !HConfiguration.lIlIllII(n5)) break;
                        if (HConfiguration.lIlIllII(n6)) {
                            n5 = lIIIIIl[0];
                        }
                        if (!HConfiguration.lIlllIIl(n4, lIIIIIl[41]) || HConfiguration.lIlIllIl(n6, n4)) {
                            n4 = n6;
                            string2 = String.valueOf(new StringBuilder().append(this.trimPrefixSpaces(string3.substring(lIIIIIl[1], string3.indexOf(lIIlIl[lIIIIIl[44]])))).append(lIIlIl[lIIIIIl[45]]).append(string2));
                        }
                    }
                    "".length();
                    if (-"  ".length() < 0) continue;
                    return null;
                }
            }
            return string2;
        }
        return null;
    }

    private static void lllIlII() {
        lIIlIl = new String[lIIIIIl[50]];
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[1]] = HConfiguration.lIllIll("", "VhYSn");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[0]] = HConfiguration.lIllIll("Vw==", "tPbPL");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[2]] = HConfiguration.lIllIll("fA==", "FSUyV");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[3]] = HConfiguration.lIlllIl("mUDvLFZT66U=", "UjmVe");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[4]] = HConfiguration.lIllllI("pesQSvdx04g=", "VztMh");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[5]] = HConfiguration.lIlllIl("tbGO7XbuTtk=", "YeWQv");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[6]] = HConfiguration.lIllllI("5QN4wqBWw48=", "zvsNY");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[7]] = HConfiguration.lIllllI("p4dPaF2tvH4=", "NjhpW");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[8]] = HConfiguration.lIlllIl("rEeYOiPGwnM=", "IPPyk");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[9]] = HConfiguration.lIllIll("Zw==", "DDjZk");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[10]] = HConfiguration.lIllllI("CGrdPAdeSwc=", "UPrLW");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[11]] = HConfiguration.lIlllIl("BmYpWCufRbg=", "STHjm");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[12]] = HConfiguration.lIllIll("Yg==", "OokMY");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[13]] = HConfiguration.lIllllI("OZs+Wv1jyfU=", "ekQkZ");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[14]] = HConfiguration.lIlllIl("fMQDxXSp1Cs=", "TRSHB");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[15]] = HConfiguration.lIllIll("aA==", "ETpoe");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[16]] = HConfiguration.lIllIll("Wg==", "xwbDO");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[17]] = HConfiguration.lIlllIl("PwzBEZT8Oys=", "qrLYn");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[18]] = HConfiguration.lIllIll("bw==", "Baozm");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[19]] = HConfiguration.lIllIll("Vg==", "llFDe");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[20]] = HConfiguration.lIlllIl("6RzrgtXwmZk=", "tuQKh");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[21]] = HConfiguration.lIlllIl("nOArtzJCWSg=", "cJABY");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[22]] = HConfiguration.lIlllIl("FDTWtoMdOm8=", "WjOMa");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[23]] = HConfiguration.lIllIll("RQ==", "bmugL");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[24]] = HConfiguration.lIllllI("KJ5hjoAJJQY=", "ukmqq");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[25]] = HConfiguration.lIlllIl("TB/5aWLKEos=", "ifNLn");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[26]] = HConfiguration.lIllllI("Cof5mqyQTxc=", "FAhWq");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[27]] = HConfiguration.lIllIll("Sg==", "jEqst");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[28]] = HConfiguration.lIllllI("uUEbm+qmlPM=", "SrCNl");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[29]] = HConfiguration.lIllIll("", "IDyFF");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[30]] = HConfiguration.lIllllI("Bb8qlR1bW1M=", "bFhTQ");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[31]] = HConfiguration.lIlllIl("U66a6DeNhFrw/E0j2DY7HHqvi7Vn2Y0orN50/JF+wY0=", "SLknU");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[32]] = HConfiguration.lIllIll("Rw==", "dodRZ");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[33]] = HConfiguration.lIllIll("Z0I=", "DblkC");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[34]] = HConfiguration.lIllllI("kdDgniFTC4Y=", "qIrLY");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[35]] = HConfiguration.lIllIll("RA==", "gmUcq");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[36]] = HConfiguration.lIlllIl("vnr96D17rJU=", "GwkwL");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[37]] = HConfiguration.lIllllI("J9N60vokxVY=", "onSCy");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[38]] = HConfiguration.lIllllI("W2JZV+qDLvY=", "QpmZN");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[39]] = HConfiguration.lIllllI("PeXJfr34PE8=", "spfJG");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[42]] = HConfiguration.lIlllIl("5YaFYjdwwEo=", "orPdE");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[43]] = HConfiguration.lIlllIl("siLbp1WXi90=", "RFtSn");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[44]] = HConfiguration.lIlllIl("RPisyhhkx9g=", "hLZdI");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[45]] = HConfiguration.lIlllIl("XuwIoO1R5BE=", "vpjgT");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[46]] = HConfiguration.lIlllIl("J9r5OJ98t/c=", "jclFA");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[47]] = HConfiguration.lIllllI("YoAblKdBVc0=", "nGMBv");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[48]] = HConfiguration.lIllIll("", "CRbZB");
        HConfiguration.lIIlIl[HConfiguration.lIIIIIl[49]] = HConfiguration.lIllIll("VA==", "tNYHx");
    }

    private static String lIllIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIIl[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIIl[1];
        while (HConfiguration.lIlIllIl(n3, n2)) {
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

    private String trimPrefixSpaces(String string) {
        if (HConfiguration.lIlIllll(string)) {
            while (HConfiguration.lIlIlllI(string.startsWith(lIIlIl[lIIIIIl[49]]) ? 1 : 0)) {
                string = string.substring(lIIIIIl[0]);
                "".length();
                if ("  ".length() > 0) continue;
                return null;
            }
        }
        return string;
    }

    private int getPrefixSpaceCount(String string) {
        int n = lIIIIIl[1];
        if (HConfiguration.lIlIllll(string) && HConfiguration.lIlIlllI(string.contains(lIIlIl[lIIIIIl[46]]) ? 1 : 0)) {
            char c;
            char[] cArray = string.toCharArray();
            int n2 = cArray.length;
            int n3 = lIIIIIl[1];
            while (HConfiguration.lIlIllIl(n3, n2) && HConfiguration.lIlllIlI(c = cArray[n3], lIIIIIl[32])) {
                ++n;
                ++n3;
                "".length();
                if ("   ".length() >= " ".length()) continue;
                return (0x15 ^ 0x53 ^ (0x24 ^ 0x51)) & (0x6F ^ 0x75 ^ (0x79 ^ 0x50) ^ -" ".length());
            }
        }
        return n;
    }

    private static boolean lIllIIll(int n) {
        return n <= 0;
    }

    private static boolean lIlIlllI(int n) {
        return n != 0;
    }

    private String replaceComillas(String string) {
        StringBuilder stringBuilder;
        block17: {
            int n;
            block16: {
                if (HConfiguration.lIlIllIl(string.length(), lIIIIIl[0])) {
                    return string;
                }
                stringBuilder = new StringBuilder(string);
                int n2 = lIIIIIl[1];
                n = lIIIIIl[1];
                while (HConfiguration.lIlIllIl(n, stringBuilder.length())) {
                    if (HConfiguration.lIlIlllI(Character.toString(stringBuilder.charAt(n)).equalsIgnoreCase(lIIlIl[lIIIIIl[13]]) ? 1 : 0)) {
                        if (HConfiguration.lIlIllII(Character.toString(stringBuilder.charAt(n - lIIIIIl[2])).equalsIgnoreCase(lIIlIl[lIIIIIl[14]]) ? 1 : 0) && !HConfiguration.lIlIlllI(Character.toString(stringBuilder.charAt(n - lIIIIIl[2])).equalsIgnoreCase(lIIlIl[lIIIIIl[15]]) ? 1 : 0)) break;
                        n2 = lIIIIIl[0];
                        "".length();
                        if ((109 + 87 - 123 + 119 ^ 185 + 0 - 170 + 181) != 0) break;
                        return null;
                    }
                    ++n;
                    "".length();
                    if (null == null) continue;
                    return null;
                }
                if (!HConfiguration.lIlIllII(n2)) break block16;
                String[] stringArray = new String[lIIIIIl[2]];
                stringArray[HConfiguration.lIIIIIl[1]] = lIIlIl[lIIIIIl[16]];
                stringArray[HConfiguration.lIIIIIl[0]] = lIIlIl[lIIIIIl[17]];
                if (!HConfiguration.lIlIlllI(Arrays.asList(stringArray).contains(Character.toString(stringBuilder.charAt(stringBuilder.length() - lIIIIIl[0]))) ? 1 : 0)) break block17;
            }
            if (HConfiguration.lIlIlllI(this.isStringListFirst(string) ? 1 : 0)) {
                n = lIIIIIl[1];
                while (HConfiguration.lIlIllIl(n, stringBuilder.length())) {
                    if (HConfiguration.lIlIlllI(Character.toString(stringBuilder.charAt(n)).equalsIgnoreCase(lIIlIl[lIIIIIl[18]]) ? 1 : 0)) {
                        "".length();
                        if ("   ".length() != 0) break;
                        return null;
                    }
                    ++n;
                    "".length();
                    if ((0x80 ^ 0x96 ^ (0x55 ^ 0x47)) >= 0) continue;
                    return null;
                }
                n += 2;
                "".length();
                if (((0x22 ^ 0x41 ^ (0x20 ^ 0x5B)) & (0x13 ^ 0x32 ^ (0xA1 ^ 0x98) ^ -" ".length())) > " ".length()) {
                    return null;
                }
            } else if (HConfiguration.lIlIlllI(string.contains(lIIlIl[lIIIIIl[19]]) ? 1 : 0) && HConfiguration.lIlIllII(this.isStringListFirst(string) ? 1 : 0)) {
                n = lIIIIIl[1];
                while (HConfiguration.lIlIllIl(n, stringBuilder.length())) {
                    if (HConfiguration.lIlIlllI(Character.toString(stringBuilder.charAt(n)).equalsIgnoreCase(lIIlIl[lIIIIIl[20]]) ? 1 : 0)) {
                        "".length();
                        if (null == null) break;
                        return null;
                    }
                    ++n;
                    "".length();
                    if ((0x20 ^ 0x24 ^ "  ".length() & ~"  ".length()) > ((96 + 5 - -44 + 25 ^ 127 + 18 - 94 + 127) & (0x53 ^ 6 ^ (0x29 ^ 0x64) ^ -" ".length()))) continue;
                    return null;
                }
                n += 2;
            }
            if (HConfiguration.lIllIIII(stringBuilder.length(), n) && HConfiguration.lIlIlllI(Character.toString(stringBuilder.charAt(n)).equalsIgnoreCase(lIIlIl[lIIIIIl[21]]) ? 1 : 0)) {
                stringBuilder.deleteCharAt(n);
                "".length();
                stringBuilder.insert(n, lIIlIl[lIIIIIl[22]]);
                "".length();
            }
            if (HConfiguration.lIlIlllI(Character.toString(stringBuilder.charAt(stringBuilder.length() - lIIIIIl[0])).equalsIgnoreCase(lIIlIl[lIIIIIl[23]]) ? 1 : 0)) {
                stringBuilder.deleteCharAt(stringBuilder.length() - lIIIIIl[0]);
                "".length();
                stringBuilder.insert(stringBuilder.length(), lIIlIl[lIIIIIl[24]]);
                "".length();
            }
        }
        return String.valueOf(stringBuilder).replace(lIIlIl[lIIIIIl[25]], lIIlIl[lIIIIIl[26]]);
    }

    private static boolean lIllllll(Object object, Object object2) {
        return object != object2;
    }

    @Override
    public List<String> getComments(String string) {
        ArrayList arrayList;
        if (HConfiguration.lIlIlllI(this.comments.containsKey(string) ? 1 : 0)) {
            arrayList = new ArrayList(this.comments.get(string));
            "".length();
            if (-" ".length() >= "  ".length()) {
                return null;
            }
        } else {
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    public HConfiguration save() {
        List<String> list = this.getConfigContent();
        try {
            block27: {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.file));
                Throwable throwable = null;
                try {
                    bufferedWriter.write(lIIlIl[lIIIIIl[1]]);
                    int n = lIIIIIl[1];
                    while (HConfiguration.lIlIllIl(n, list.size())) {
                        CharSequence charSequence;
                        int n2;
                        String string = this.replaceComillas(list.get(n));
                        String string2 = null;
                        if (HConfiguration.lIlIllII(string.startsWith(lIIlIl[lIIIIIl[0]]) ? 1 : 0) && HConfiguration.lIlIlllI(string.contains(lIIlIl[lIIIIIl[2]]) ? 1 : 0) && HConfiguration.lIlIllII(this.isStringListFirst(string) ? 1 : 0)) {
                            string2 = this.getPathToKey(list, n, string).replaceAll(lIIlIl[lIIIIIl[3]], lIIlIl[lIIIIIl[4]]);
                        }
                        if (HConfiguration.lIlIllll(string2) && HConfiguration.lIlIlllI(this.comments.containsKey(string2) ? 1 : 0)) {
                            n2 = this.getPrefixSpaceCount(string);
                            charSequence = new StringBuilder();
                            int n3 = lIIIIIl[1];
                            while (HConfiguration.lIlIllIl(n3, n2)) {
                                ((StringBuilder)charSequence).append(lIIlIl[lIIIIIl[5]]);
                                "".length();
                                ++n3;
                                "".length();
                                if (null == null) continue;
                                return null;
                            }
                            List<String> list2 = this.comments.get(string2);
                            if (HConfiguration.lIlIllll(list2)) {
                                Iterator<String> iterator = list2.iterator();
                                while (HConfiguration.lIlIlllI(iterator.hasNext() ? 1 : 0)) {
                                    String string3 = iterator.next();
                                    bufferedWriter.append(String.valueOf(charSequence)).append(lIIlIl[lIIIIIl[6]]).append(string3);
                                    "".length();
                                    bufferedWriter.newLine();
                                    "".length();
                                    if ("   ".length() > 0) continue;
                                    return null;
                                }
                            }
                        }
                        if (HConfiguration.lIlIllII(string.startsWith(lIIlIl[lIIIIIl[7]]) ? 1 : 0)) {
                            if (HConfiguration.lIlIlllI(this.isStringListFirst(string) ? 1 : 0)) {
                                bufferedWriter.append(lIIlIl[lIIIIIl[8]]).append(string);
                                "".length();
                                "".length();
                                if ("   ".length() < 0) {
                                    return null;
                                }
                            } else {
                                bufferedWriter.append(string);
                                "".length();
                            }
                            bufferedWriter.newLine();
                        }
                        n2 = string.startsWith(lIIlIl[lIIIIIl[9]]) ? 1 : 0;
                        if (HConfiguration.lIlIlllI(this.newLinePerKey ? 1 : 0) && HConfiguration.lIlIllIl(n, list.size() - lIIIIIl[0]) && HConfiguration.lIlIllII(n2) && HConfiguration.lIlIllll(charSequence = list.get(n + lIIIIIl[0])) && HConfiguration.lIlIllII(((String)charSequence).startsWith(lIIlIl[lIIIIIl[10]]) ? 1 : 0) && HConfiguration.lIlIllII(((String)charSequence).startsWith(lIIlIl[lIIIIIl[11]]) ? 1 : 0) && HConfiguration.lIlIllII(((String)charSequence).startsWith(lIIlIl[lIIIIIl[12]]) ? 1 : 0)) {
                            bufferedWriter.newLine();
                        }
                        ++n;
                        "".length();
                        if (-"   ".length() <= 0) continue;
                        return null;
                    }
                    "".length();
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (!HConfiguration.lIlIllll(bufferedWriter)) break block27;
                    if (HConfiguration.lIlIllll(throwable)) {
                        try {
                            bufferedWriter.close();
                            "".length();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                            "".length();
                            if (((41 + 119 - 12 + 28 ^ 41 + 20 - -41 + 80) & (0xB4 ^ 0x89 ^ (0xF8 ^ 0xC3) ^ -" ".length())) != 0) {
                                return null;
                            }
                            break block27;
                        }
                        if ((0x6B ^ 0x6F) < 0) {
                            return null;
                        }
                        break block27;
                    }
                    bufferedWriter.close();
                }
                if (-" ".length() != -" ".length()) {
                    return null;
                }
            }
            "".length();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        if (((173 + 32 - 123 + 124 ^ 63 + 73 - 89 + 85) & (0x64 ^ 0x58 ^ (0xB1 ^ 0xC7) ^ -" ".length())) != 0) {
            return null;
        }
        return this;
    }

    private static void lIlIlIll() {
        lIIIIIl = new int[51];
        HConfiguration.lIIIIIl[0] = " ".length();
        HConfiguration.lIIIIIl[1] = (0x14 ^ 0x39) & ~(0x61 ^ 0x4C);
        HConfiguration.lIIIIIl[2] = "  ".length();
        HConfiguration.lIIIIIl[3] = "   ".length();
        HConfiguration.lIIIIIl[4] = 0xCA ^ 0xA5 ^ (0x56 ^ 0x3D);
        HConfiguration.lIIIIIl[5] = 0x1F ^ 0x1A;
        HConfiguration.lIIIIIl[6] = 0x7B ^ 0x7D;
        HConfiguration.lIIIIIl[7] = 0x80 ^ 0xB5 ^ (0x9C ^ 0xAE);
        HConfiguration.lIIIIIl[8] = 0xBE ^ 0xB6;
        HConfiguration.lIIIIIl[9] = 0x7F ^ 0x76;
        HConfiguration.lIIIIIl[10] = 0x92 ^ 0x98;
        HConfiguration.lIIIIIl[11] = 67 + 11 - -1 + 122 ^ 122 + 74 - 117 + 115;
        HConfiguration.lIIIIIl[12] = 0x4C ^ 0x40;
        HConfiguration.lIIIIIl[13] = 8 + 122 - 70 + 90 ^ 111 + 25 - 111 + 130;
        HConfiguration.lIIIIIl[14] = 29 + 183 - 211 + 201 ^ 160 + 6 - 12 + 42;
        HConfiguration.lIIIIIl[15] = 8 + 121 - 89 + 124 ^ 91 + 24 - -35 + 21;
        HConfiguration.lIIIIIl[16] = 0x43 ^ 0x53;
        HConfiguration.lIIIIIl[17] = 0x98 ^ 0x89;
        HConfiguration.lIIIIIl[18] = 0x29 ^ 0x3B;
        HConfiguration.lIIIIIl[19] = 0x54 ^ 0x6C ^ (0x8F ^ 0xA4);
        HConfiguration.lIIIIIl[20] = 0x26 ^ 0x32;
        HConfiguration.lIIIIIl[21] = 0xB3 ^ 0xA6;
        HConfiguration.lIIIIIl[22] = 0x6F ^ 0x79;
        HConfiguration.lIIIIIl[23] = 109 + 38 - 29 + 35 ^ 41 + 40 - 1 + 62;
        HConfiguration.lIIIIIl[24] = 0x96 ^ 0x8E;
        HConfiguration.lIIIIIl[25] = 0x79 ^ 0x2F ^ (0xF ^ 0x40);
        HConfiguration.lIIIIIl[26] = 19 + 49 - -56 + 92 ^ 17 + 102 - -67 + 8;
        HConfiguration.lIIIIIl[27] = 0xE ^ 4 ^ (0x87 ^ 0x96);
        HConfiguration.lIIIIIl[28] = 109 + 82 - 68 + 21 ^ 61 + 31 - 10 + 58;
        HConfiguration.lIIIIIl[29] = 0x72 ^ 0x5E ^ (0x65 ^ 0x54);
        HConfiguration.lIIIIIl[30] = 0x82 ^ 0x9C;
        HConfiguration.lIIIIIl[31] = 0x44 ^ 0x5B;
        HConfiguration.lIIIIIl[32] = 86 + 49 - 94 + 131 ^ 70 + 16 - -21 + 33;
        HConfiguration.lIIIIIl[33] = 0xF5 ^ 0x89 ^ (0x53 ^ 0xE);
        HConfiguration.lIIIIIl[34] = 0x48 ^ 0x2B ^ (0xFF ^ 0xBE);
        HConfiguration.lIIIIIl[35] = 52 + 25 - 66 + 157 ^ 108 + 105 - 176 + 102;
        HConfiguration.lIIIIIl[36] = 149 + 92 - 218 + 135 ^ 19 + 122 - 124 + 169;
        HConfiguration.lIIIIIl[37] = 0xBB ^ 0x9E;
        HConfiguration.lIIIIIl[38] = 0x69 ^ 0x58 ^ (0x48 ^ 0x5F);
        HConfiguration.lIIIIIl[39] = 148 + 37 - 1 + 45 ^ 5 + 66 - -8 + 115;
        HConfiguration.lIIIIIl[40] = 0xAD ^ 0x97;
        HConfiguration.lIIIIIl[41] = -" ".length();
        HConfiguration.lIIIIIl[42] = 0x8A ^ 0xB6 ^ (0x87 ^ 0x93);
        HConfiguration.lIIIIIl[43] = 0xA3 ^ 0x8A;
        HConfiguration.lIIIIIl[44] = 0xBD ^ 0x97;
        HConfiguration.lIIIIIl[45] = 0x3D ^ 0x16;
        HConfiguration.lIIIIIl[46] = 0x57 ^ 0x7B;
        HConfiguration.lIIIIIl[47] = 0x10 ^ 0x3D;
        HConfiguration.lIIIIIl[48] = 0x74 ^ 0x5A;
        HConfiguration.lIIIIIl[49] = 126 + 155 - 134 + 90 ^ 149 + 19 - 63 + 89;
        HConfiguration.lIIIIIl[50] = 0x3F ^ 0x64 ^ (0x29 ^ 0x42);
    }

    @Override
    public void addDefault(String string, Object object, String ... stringArray) {
        if (HConfiguration.lIlIllll(object) && HConfiguration.lIlIllll(stringArray) && HConfiguration.lIllIlIl(stringArray.length) && HConfiguration.lIlIllII(this.comments.containsKey(string) ? 1 : 0)) {
            this.putComments(string, stringArray);
        }
    }

    static {
        HConfiguration.lIlIlIll();
        HConfiguration.lllIlII();
    }

    private static boolean lIlIllII(int n) {
        return n == 0;
    }

    private static boolean lIlIllIl(int n, int n2) {
        return n < n2;
    }

    private boolean isStringListFirst(String string) {
        while (HConfiguration.lIlIlllI(string.startsWith(lIIlIl[lIIIIIl[27]]) ? 1 : 0)) {
            string = string.replace(lIIlIl[lIIIIIl[28]], lIIlIl[lIIIIIl[29]]);
            "".length();
            if (-(0xB5 ^ 0xB1) <= 0) continue;
            return ((0x45 ^ 0x73) & ~(0x73 ^ 0x45)) != 0;
        }
        return string.startsWith(lIIlIl[lIIIIIl[30]]);
    }

    private List<String> getConfigContent() {
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            block17: {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(this.file));
                Throwable throwable = null;
                try {
                    String string;
                    while (HConfiguration.lIlIllll(string = bufferedReader.readLine())) {
                        arrayList.add(this.replaceComillas(string));
                        "".length();
                        "".length();
                        if (((112 + 110 - 98 + 117 ^ 124 + 101 - 75 + 33) & (117 + 37 - 143 + 214 ^ 56 + 23 - -72 + 16 ^ -" ".length())) == 0) continue;
                        return null;
                    }
                    "".length();
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (!HConfiguration.lIlIllll(bufferedReader)) break block17;
                    if (HConfiguration.lIlIllll(throwable)) {
                        try {
                            bufferedReader.close();
                            "".length();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                            "".length();
                            if ("  ".length() >= (0x76 ^ 0x72)) {
                                return null;
                            }
                            break block17;
                        }
                        if (((0x56 ^ 0x7C ^ (0xE3 ^ 0x9D)) & (0x95 ^ 0xBA ^ (0xA ^ 0x71) ^ -" ".length())) == -" ".length()) {
                            return null;
                        }
                        break block17;
                    }
                    bufferedReader.close();
                }
                if (null != null) {
                    return null;
                }
            }
            "".length();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        if (" ".length() < " ".length()) {
            return null;
        }
        return arrayList;
    }

    private String trim(String string) {
        String string2;
        if (HConfiguration.lIlIllll(string)) {
            string2 = string.trim().replace(System.lineSeparator(), lIIlIl[lIIIIIl[47]]);
            "".length();
            if (((0x12 ^ 0x35 ^ (0xA1 ^ 0xA7)) & (0xC5 ^ 0x8D ^ (0xC6 ^ 0xAF) ^ -" ".length())) != 0) {
                return null;
            }
        } else {
            string2 = lIIlIl[lIIIIIl[48]];
        }
        return string2;
    }

    private String getPathToComment(List<String> list, int n, String string) {
        String string2;
        if (HConfiguration.lIlIllll(list) && HConfiguration.lIlllIII(n) && HConfiguration.lIlIllIl(n, list.size() - lIIIIIl[0]) && HConfiguration.lIlIllll(string) && HConfiguration.lIlIlllI((string2 = this.trimPrefixSpaces(string)).startsWith(lIIlIl[lIIIIIl[35]]) ? 1 : 0)) {
            int n2 = n;
            while (HConfiguration.lIlIllIl(n2, list.size() - lIIIIIl[0])) {
                String string3;
                String string4;
                if (HConfiguration.lIlIllII((string4 = this.trimPrefixSpaces(string3 = list.get(++n2))).startsWith(lIIlIl[lIIIIIl[36]]) ? 1 : 0)) {
                    if (!HConfiguration.lIlIlllI(string4.contains(lIIlIl[lIIIIIl[37]]) ? 1 : 0)) break;
                    return this.getPathToKey(list, n2, string3);
                }
                "".length();
                if (null == null) continue;
                return null;
            }
        }
        return null;
    }

    private static boolean lIlIllll(Object object) {
        return object != null;
    }

    @Override
    public void set(String string, Object object, String ... stringArray) {
        if (HConfiguration.lIlIllll(object)) {
            if (HConfiguration.lIlIllll(stringArray)) {
                if (HConfiguration.lIllIlIl(stringArray.length)) {
                    this.putComments(string, stringArray);
                    "".length();
                    if (((0x6D ^ 0x4A ^ "  ".length()) & (0x23 ^ 0x61 ^ (0x60 ^ 7) ^ -" ".length())) != 0) {
                        return;
                    }
                } else {
                    this.comments.remove(string);
                    "".length();
                    "".length();
                    if (" ".length() == 0) {
                        return;
                    }
                }
            }
        } else {
            this.comments.remove(string);
            "".length();
        }
    }

    private static String lIllllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public int hashCode() {
        int n;
        if (HConfiguration.lIlIllll(this.file)) {
            n = this.file.hashCode();
            "".length();
            if ("   ".length() <= -" ".length()) {
                return (0x44 ^ 0x79 ^ (0xE4 ^ 0x9D)) & (0x54 ^ 0x70 ^ (0x79 ^ 0x19) ^ -" ".length());
            }
        } else {
            n = lIIIIIl[1];
        }
        return n;
    }

    HConfiguration(File file, HSkyWars hSkyWars) {
        this.comments = new LinkedHashMap<String, List<String>>();
        this.newLinePerKey = lIIIIIl[0];
        if (HConfiguration.lIlIllII(file.exists() ? 1 : 0)) {
            hSkyWars.saveResource(file.getName(), lIIIIIl[0]);
        }
        this.file = file;
        this.reload();
    }

    private static String lIlllIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public void set(String string, Object object) {
        if (HConfiguration.lIlIllll(object)) {
            if (HConfiguration.lIllIlIl(this.getComments(string).size())) {
                this.comments.put(string, this.getComments(string));
                "".length();
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                this.comments.remove(string);
                "".length();
                "".length();
                if (null != null) {
                    return;
                }
            }
        } else {
            this.comments.remove(string);
            "".length();
        }
    }

    private static boolean lIlllIII(int n) {
        return n >= 0;
    }

    private static boolean lIllIlII(Object object) {
        return object == null;
    }

    public boolean equals(Object object) {
        if (HConfiguration.lIllllIl(this, object)) {
            return lIIIIIl[0];
        }
        if (!HConfiguration.lIlIllll(object) || HConfiguration.lIllllll(this.getClass(), object.getClass())) {
            return lIIIIIl[1];
        }
        HConfiguration hConfiguration = (HConfiguration)object;
        return Objects.equals(this.file, hConfiguration.file);
    }

    private static boolean lIllIIII(int n, int n2) {
        return n > n2;
    }

    public void reload() {
        this.load();
    }

    private static boolean lIlllIlI(int n, int n2) {
        return n == n2;
    }

    public void setNewLinePerKey(boolean bl) {
        this.newLinePerKey = bl;
    }

    private static boolean lIllllIl(Object object, Object object2) {
        return object == object2;
    }

    public void load() {
        int n;
        List<String> list = this.getConfigContent();
        if (HConfiguration.lIlIlllI(list.isEmpty() ? 1 : 0)) {
            System.out.println(String.valueOf(new StringBuilder().append(this.file.getName()).append(lIIlIl[lIIIIIl[31]])));
            return;
        }
        this.getConfig().options().copyHeader(lIIIIIl[1]);
        "".length();
        if (HConfiguration.lIlIllII(this.trim(list.get(lIIIIIl[1])).isEmpty() ? 1 : 0)) {
            n = lIIIIIl[0];
            "".length();
            if (((0x3C ^ 0x2B) & ~(0x8C ^ 0x9B)) != 0) {
                return;
            }
        } else {
            n = lIIIIIl[1];
        }
        int n2 = n;
        LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<String, ArrayList<String>>();
        int n3 = lIIIIIl[1];
        while (HConfiguration.lIlIllIl(n3, list.size())) {
            String string;
            String string2 = list.get(n3);
            String string3 = this.trimPrefixSpaces(string2);
            if (HConfiguration.lIlIlllI(string3.startsWith(lIIlIl[lIIIIIl[32]]) ? 1 : 0) && (!HConfiguration.lIllIIll(n3) || HConfiguration.lIlIllII(n2)) && HConfiguration.lIlIllll(string = this.getPathToComment(list, n3, string2))) {
                int n4;
                ArrayList<String> arrayList = (ArrayList<String>)linkedHashMap.get(string);
                if (HConfiguration.lIllIlII(arrayList)) {
                    arrayList = new ArrayList<String>();
                }
                if (HConfiguration.lIlIlllI(string3.startsWith(lIIlIl[lIIIIIl[33]]) ? 1 : 0)) {
                    n4 = lIIIIIl[2];
                    "".length();
                    if ("  ".length() <= -" ".length()) {
                        return;
                    }
                } else {
                    n4 = lIIIIIl[0];
                }
                arrayList.add(string3.substring(n4));
                "".length();
                linkedHashMap.put(string, arrayList);
                "".length();
            }
            ++n3;
            "".length();
            if (-" ".length() <= "   ".length()) continue;
            return;
        }
        this.comments.putAll(linkedHashMap);
    }

    public void putComments(String string, String ... stringArray) {
        ArrayList<String> arrayList = new ArrayList<String>();
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        int n2 = lIIIIIl[1];
        while (HConfiguration.lIlIllIl(n2, n)) {
            String string2 = stringArray2[n2];
            if (HConfiguration.lIlIllll(string2)) {
                arrayList.add(string2);
                "".length();
                "".length();
                if (((0x7B ^ 0x42) & ~(0x92 ^ 0xAB)) != 0) {
                    return;
                }
            } else {
                arrayList.add(lIIlIl[lIIIIIl[34]]);
                "".length();
            }
            ++n2;
            "".length();
            if (((0x1A ^ 0x7D ^ (0x85 ^ 0xAD)) & (31 + 157 - 109 + 127 ^ 112 + 23 - 63 + 57 ^ -" ".length())) == 0) continue;
            return;
        }
        this.comments.put(string, arrayList);
        "".length();
    }
}

