/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.util;

import java.util.Comparator;
import java.util.Map;

public class ValueComparator
implements Comparator<String> {
    private /* synthetic */ Map<String, Integer> base;
    private static final /* synthetic */ int[] lIllIlIlI;

    @Override
    public int compare(String string, String string2) {
        if (ValueComparator.lIIIIlIlIIl(this.base.get(string), this.base.get(string2))) {
            return lIllIlIlI[0];
        }
        return lIllIlIlI[1];
    }

    static {
        ValueComparator.lIIIIlIIlll();
    }

    private static boolean lIIIIlIlIIl(int n, int n2) {
        return n >= n2;
    }

    private static void lIIIIlIIlll() {
        lIllIlIlI = new int[2];
        ValueComparator.lIllIlIlI[0] = -" ".length();
        ValueComparator.lIllIlIlI[1] = " ".length();
    }

    public ValueComparator(Map<String, Integer> map) {
        this.base = map;
    }
}

