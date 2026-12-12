/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package com.axeelheaven.hskywars.custom.menus;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.queue.Queue;
import com.axeelheaven.hskywars.custom.menus.MenuIcon;
import com.axeelheaven.hskywars.custom.menus.MenuInterface;
import com.axeelheaven.hskywars.custom.menus.MenuType;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.ItemBuilder;
import com.axeelheaven.hskywars.util.NBTEditor;
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class MenuArenas
implements Listener,
MenuInterface {
    private final /* synthetic */ String name;
    private /* synthetic */ int page;
    private /* synthetic */ Inventory inventory;
    private final /* synthetic */ Random random;
    private final /* synthetic */ FileConfiguration config;
    private static final /* synthetic */ String[] lIIIllIlIl;
    private static final /* synthetic */ int[] lIIlIlIIll;
    private final /* synthetic */ MenuType menuType;
    private final /* synthetic */ Player player;
    private final /* synthetic */ HSkyWars plugin;

    @Override
    public MenuInterface update(int n) {
        return this;
    }

    private static String llIlIlIlIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlIIll[6]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIlIlIIll[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String llIlIlIlllI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIlIlIIll[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private /* synthetic */ void lambda$open$4(ItemBuilder itemBuilder, String string) {
        itemBuilder.addLoreLine(this.plugin.text(this.player, string.replace(lIIIllIlIl[lIIlIlIIll[61]], String.valueOf(this.page - lIIlIlIIll[0]))));
        "".length();
    }

    private static void llIllIlIIIl() {
        lIIIllIlIl = new String[lIIlIlIIll[72]];
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[1]] = MenuArenas.llIlIlIlIlI("Xo6FvwNiwpQ=", "rUcOg");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[0]] = MenuArenas.llIlIlIllIl("", "cKuag");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[4]] = MenuArenas.llIlIlIlllI("PsoGm7Zxd1K6e5T8uNemPA==", "UqIkf");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[9]] = MenuArenas.llIlIlIllIl("OzgBGwp8", "RLdvy");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[10]] = MenuArenas.llIlIlIllIl("aCAGLhA0JAY2", "FMgZu");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[11]] = MenuArenas.llIlIlIllIl("IzwOGhZkLgoBCjghHxJLKScHGBc=", "JHkwe");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[12]] = MenuArenas.llIlIlIllIl("IjwIPzJlLgwkLjkhGTdvKCcBPTM=", "KHmRA");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[13]] = MenuArenas.llIlIlIlllI("iLwDwY/EI+E=", "afEoh");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[6]] = MenuArenas.llIlIlIlIlI("E8OsCFbPDNk=", "QhbyW");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[14]] = MenuArenas.llIlIlIlIlI("VWWjXwUKzKY=", "Indya");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[5]] = MenuArenas.llIlIlIlllI("BISsbN0zkn4=", "KtxUZ");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[15]] = MenuArenas.llIlIlIlIlI("o+KcukowvHF0M/0qGi3VPh158ywVfil3", "ARGGD");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[16]] = MenuArenas.llIlIlIllIl("BxsIDDFACQwXLRwGGQRsHQQYDS4=", "nomaB");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[17]] = MenuArenas.llIlIlIlllI("HiLtXjQYH/0=", "GCHLO");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[18]] = MenuArenas.llIlIlIlIlI("TmP5Fsxoo8pBwupqG1UCug==", "vxTax");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[7]] = MenuArenas.llIlIlIlIlI("I9/zuifQDhs=", "azoCF");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[19]] = MenuArenas.llIlIlIlllI("fc/TozAW+U4=", "wNlWi");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[20]] = MenuArenas.llIlIlIlIlI("N0ZZ8mYMkoY=", "tJtcL");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[21]] = MenuArenas.llIlIlIlllI("w2/wtQSfRpo=", "zbEVD");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[22]] = MenuArenas.llIlIlIllIl("Sw==", "pflTe");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[23]] = MenuArenas.llIlIlIllIl("chE5Ai0rE2s=", "NaUcT");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[2]] = MenuArenas.llIlIlIlIlI("rlmoEXZeonxtT3ywSOaGeQ==", "gVXcM");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[8]] = MenuArenas.llIlIlIlllI("ndOraxEshkU=", "wFfao");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[24]] = MenuArenas.llIlIlIlIlI("QMQF+36II92y49kqlF9Tbg==", "fYzHn");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[25]] = MenuArenas.llIlIlIlllI("x2D8daJb0YI=", "UaSEa");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[26]] = MenuArenas.llIlIlIllIl("DS4ANTATKh8kQQ4qDCQdCioU", "cKxAo");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[27]] = MenuArenas.llIlIlIllIl("ABI1HQ0eFioMfAAWIAw=", "nwMiR");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[28]] = MenuArenas.llIlIlIlllI("G/cWEByKWtM=", "ThZoZ");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[29]] = MenuArenas.llIlIlIlIlI("3tzbuCAC/kPDt80DzpKJ5A==", "TZEoN");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[30]] = MenuArenas.llIlIlIllIl("DQ43PxITCiguYxAHID8=", "ckOKM");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[31]] = MenuArenas.llIlIlIllIl("CSQVPw0=", "AtTxH");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[32]] = MenuArenas.llIlIlIllIl("FCM5HggIIy0PeRUjPg8lESMm", "xBJjW");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[33]] = MenuArenas.llIlIlIlIlI("kTNzq+9kpHWgoFt31BIQZQ==", "vfXNq");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[34]] = MenuArenas.llIlIlIlllI("TzYW2X1F/oI=", "Fkrag");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[35]] = MenuArenas.llIlIlIllIl("GRs+FhcFGyoHZhkVPwc=", "uzMbH");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[36]] = MenuArenas.llIlIlIlllI("JzG0fNm33ChVQfkVdwV+IA==", "VrsVY");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[37]] = MenuArenas.llIlIlIlllI("6qpSDgDEXUw=", "VDUbU");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[38]] = MenuArenas.llIlIlIlllI("j0+n3LzQnFOttJa0OmTZ8WgA298WIzmJUmZa8jsBqGw=", "TlLnt");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[39]] = MenuArenas.llIlIlIlllI("CLS3XzRBSFwe0/sEoKMv1I/8Of/wHYc8", "frnHf");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[40]] = MenuArenas.llIlIlIlIlI("AD9SQsQPUjUn2yuAfdz9dubYCTbpOxWo", "jekwm");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[41]] = MenuArenas.llIlIlIlllI("rdzJKz0meB4i7bjEprpRlAm2dllIs8SJ", "hqrrE");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[42]] = MenuArenas.llIlIlIlIlI("/WXh7g0VbBE=", "YfThO");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[43]] = MenuArenas.llIlIlIlllI("KLrovhVqGzonNLtCj+LypA==", "CqdGH");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[44]] = MenuArenas.llIlIlIlllI("aWCpCP3ebr2QkIIVk9f2P0XZJvEzJBzT", "RweKV");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[45]] = MenuArenas.llIlIlIlllI("dxPq+/8K+iOaiOnHREbQvojINmznn3Vf", "CpOFf");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[46]] = MenuArenas.llIlIlIlllI("zP15iTpJ+aEOqA9SqkoTUPeReQB/vyAr", "SpwaV");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[47]] = MenuArenas.llIlIlIlllI("fSzCbMgI4tr2I3e1ExzSOnMxn7NESFtG", "EBeCI");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[48]] = MenuArenas.llIlIlIlIlI("lJmUu0sUh3U=", "JhJLZ");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[49]] = MenuArenas.llIlIlIlIlI("b4vWQ72nJuk=", "SuRBu");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[50]] = MenuArenas.llIlIlIlllI("NkNSVcf5aWM=", "bJsXs");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[51]] = MenuArenas.llIlIlIllIl("IDUIIxE=", "heIdT");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[52]] = MenuArenas.llIlIlIlllI("UwbMcBxiwt8=", "pXASb");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[53]] = MenuArenas.llIlIlIllIl("CRIbPBwA", "ASIyR");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[54]] = MenuArenas.llIlIlIlIlI("bT+xTPINOUg=", "JBHVP");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[3]] = MenuArenas.llIlIlIlIlI("1Z6bvp89KBk=", "DrphN");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[55]] = MenuArenas.llIlIlIlllI("E4r2oOD1bvs=", "Yygtn");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[56]] = MenuArenas.llIlIlIlllI("lT+RPx+kkz1/CsqCvWxXtTC/7hQUiFlD", "dOSga");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[57]] = MenuArenas.llIlIlIlllI("Od1JXhkLoqy2N5hG6LO/tA==", "TrrEd");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[58]] = MenuArenas.llIlIlIlllI("PxNbkvaEycvj2ELHKBdRlw==", "TVhPd");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[59]] = MenuArenas.llIlIlIlIlI("nXibZR+bnyo=", "BVfUn");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[60]] = MenuArenas.llIlIlIlIlI("8ckljnX2hUNE7JszArvK8nV8l6uilBnT", "mTZIX");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[61]] = MenuArenas.llIlIlIllIl("XiAxDQFc", "bPPjd");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[62]] = MenuArenas.llIlIlIllIl("aAk1Ii5q", "TyTEK");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[63]] = MenuArenas.llIlIlIlIlI("UtUj5/ycC36vco/vEipflpz2UP3vhl9+", "jIWTC");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[64]] = MenuArenas.llIlIlIlllI("bIVPBgKqHE/3oZOv/8MLd/DVN5KyeR5rxooKUYWeZCw=", "aWJEL");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[65]] = MenuArenas.llIlIlIllIl("KDA9Ijg5MCArNy57Pys0NSMoET87IyI8MC4w", "ZUMNY");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[66]] = MenuArenas.llIlIlIlIlI("fRy/M5x2hyc4CkqB5cu1aA==", "vtvYP");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[67]] = MenuArenas.llIlIlIllIl("ajIwERIjMno=", "VADpf");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[68]] = MenuArenas.llIlIlIlllI("B96qGk66pe8ivJazskOE0CydV4e10hNO", "YtMEW");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[69]] = MenuArenas.llIlIlIlIlI("pEocSA7CsG3qufkTsdaV3g==", "haoDI");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[70]] = MenuArenas.llIlIlIlllI("Mv0CLl2qZu36M2/Sx9x41g==", "HtmCD");
        MenuArenas.lIIIllIlIl[MenuArenas.lIIlIlIIll[71]] = MenuArenas.llIlIlIlIlI("UaQxeRADmyLU5P5Dl/SsGQ==", "BHirU");
    }

    @Override
    public FileConfiguration getConfig() {
        return this.config;
    }

    private static String llIlIlIllIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIlIlIIll[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIlIlIIll[1];
        while (MenuArenas.llIlllllIlI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() != ((0x58 ^ 0x1D) & ~(0xFA ^ 0xBF))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private /* synthetic */ void lambda$open$2(ItemBuilder itemBuilder, HData hData, Arena arena, String string) {
        String string2;
        String string3 = lIIIllIlIl[lIIlIlIIll[63]];
        if (MenuArenas.lllIIIIIIIl(hData.getList(DataType.FAVORITE_ARENAS).contains(arena.getName()) ? 1 : 0)) {
            string2 = this.config.getString(lIIIllIlIl[lIIlIlIIll[64]]);
            "".length();
            if (((0x74 ^ 0x10 ^ (0x41 ^ 0x6F)) & (0xDC ^ 0x93 ^ (0x4E ^ 0x4B) ^ -" ".length())) < 0) {
                return;
            }
        } else {
            string2 = this.config.getString(lIIIllIlIl[lIIlIlIIll[65]]);
        }
        itemBuilder.addLoreLine(this.plugin.text(this.player, string.replace(string3, string2).replace(lIIIllIlIl[lIIlIlIIll[66]], String.valueOf(arena.getMaxPlayers())).replace(lIIIllIlIl[lIIlIlIIll[67]], ChatColor.stripColor((String)this.plugin.text(this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[68]]).append(arena.getArenaState().toString())))))).replace(lIIIllIlIl[lIIlIlIIll[69]], String.valueOf(arena.getPlayers().size())).replace(lIIIllIlIl[lIIlIlIIll[70]], this.plugin.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[71]]).append(arena.getArenaType().toString()))))));
        "".length();
    }

    private static void llIlllllIIl() {
        lIIlIlIIll = new int[73];
        MenuArenas.lIIlIlIIll[0] = " ".length();
        MenuArenas.lIIlIlIIll[1] = (0xD ^ 0x21) & ~(0xA9 ^ 0x85);
        MenuArenas.lIIlIlIIll[2] = 0x51 ^ 0x44;
        MenuArenas.lIIlIlIIll[3] = 8 ^ 0x3E;
        MenuArenas.lIIlIlIIll[4] = "  ".length();
        MenuArenas.lIIlIlIIll[5] = 0x60 ^ 0x6A;
        MenuArenas.lIIlIlIIll[6] = 0xDC ^ 0xC6 ^ (0xF ^ 0x1D);
        MenuArenas.lIIlIlIIll[7] = 0xEC ^ 0xB9 ^ (0x55 ^ 0xF);
        MenuArenas.lIIlIlIIll[8] = 0xE2 ^ 0xB9 ^ (7 ^ 0x4A);
        MenuArenas.lIIlIlIIll[9] = "   ".length();
        MenuArenas.lIIlIlIIll[10] = 0x77 ^ 0x73;
        MenuArenas.lIIlIlIIll[11] = 0x49 ^ 0x4C;
        MenuArenas.lIIlIlIIll[12] = 0x4D ^ 0xA ^ (0xC5 ^ 0x84);
        MenuArenas.lIIlIlIIll[13] = 0xD ^ 8 ^ "  ".length();
        MenuArenas.lIIlIlIIll[14] = "   ".length() ^ (0x53 ^ 0x59);
        MenuArenas.lIIlIlIIll[15] = 138 + 13 - 92 + 81 ^ 75 + 86 - 103 + 77;
        MenuArenas.lIIlIlIIll[16] = 59 + 122 - 174 + 137 ^ 49 + 36 - -68 + 3;
        MenuArenas.lIIlIlIIll[17] = 0x59 ^ 0x3B ^ (0xB ^ 0x64);
        MenuArenas.lIIlIlIIll[18] = 0x4C ^ 0x42;
        MenuArenas.lIIlIlIIll[19] = 0xF3 ^ 0xAC ^ (0x4E ^ 1);
        MenuArenas.lIIlIlIIll[20] = 0x56 ^ 0x47;
        MenuArenas.lIIlIlIIll[21] = 0x3F ^ 0x63 ^ (0x1A ^ 0x54);
        MenuArenas.lIIlIlIIll[22] = 35 + 93 - -47 + 2 ^ 140 + 134 - 120 + 8;
        MenuArenas.lIIlIlIIll[23] = 0xD2 ^ 0xC6;
        MenuArenas.lIIlIlIIll[24] = 0xD6 ^ 0xC1;
        MenuArenas.lIIlIlIIll[25] = 0x55 ^ 0x4D;
        MenuArenas.lIIlIlIIll[26] = 0x5B ^ 0x56 ^ (0xA7 ^ 0xB3);
        MenuArenas.lIIlIlIIll[27] = 138 + 114 - 119 + 29 ^ 51 + 50 - 68 + 151;
        MenuArenas.lIIlIlIIll[28] = 123 + 10 - 63 + 153 ^ 97 + 62 - 122 + 159;
        MenuArenas.lIIlIlIIll[29] = 0xAB ^ 0xB2 ^ (0x18 ^ 0x1D);
        MenuArenas.lIIlIlIIll[30] = 0x90 ^ 0x8D;
        MenuArenas.lIIlIlIIll[31] = 168 + 148 - 303 + 157 ^ 178 + 49 - 64 + 17;
        MenuArenas.lIIlIlIIll[32] = 0x36 ^ 0x47 ^ (0x2C ^ 0x42);
        MenuArenas.lIIlIlIIll[33] = 0x3F ^ 0x1F ^ (0x30 ^ 0x6F) & ~(0xD6 ^ 0x89);
        MenuArenas.lIIlIlIIll[34] = 0x9D ^ 0xBC;
        MenuArenas.lIIlIlIIll[35] = 0x77 ^ 0x55;
        MenuArenas.lIIlIlIIll[36] = 0xE9 ^ 0x81 ^ (0x2D ^ 0x66);
        MenuArenas.lIIlIlIIll[37] = 0x6A ^ 0x4E;
        MenuArenas.lIIlIlIIll[38] = 0x1B ^ 0x3E;
        MenuArenas.lIIlIlIIll[39] = 0x43 ^ 0x65;
        MenuArenas.lIIlIlIIll[40] = 0x16 ^ 0x31;
        MenuArenas.lIIlIlIIll[41] = 0x6D ^ 0x45;
        MenuArenas.lIIlIlIIll[42] = 0xBD ^ 0xA8 ^ (0xA ^ 0x36);
        MenuArenas.lIIlIlIIll[43] = 0x14 ^ 0x3E;
        MenuArenas.lIIlIlIIll[44] = 178 + 192 - 256 + 123 ^ 171 + 97 - 81 + 11;
        MenuArenas.lIIlIlIIll[45] = 0x4E ^ 0x62;
        MenuArenas.lIIlIlIIll[46] = 0xF ^ 0x22;
        MenuArenas.lIIlIlIIll[47] = 0xDD ^ 0x84 ^ (0x58 ^ 0x2F);
        MenuArenas.lIIlIlIIll[48] = 0x47 ^ 0x73 ^ (0x2F ^ 0x34);
        MenuArenas.lIIlIlIIll[49] = 0x6A ^ 0x11 ^ (0xD3 ^ 0x98);
        MenuArenas.lIIlIlIIll[50] = 0x37 ^ 0x6D ^ (0x63 ^ 8);
        MenuArenas.lIIlIlIIll[51] = 0x44 ^ 0x76;
        MenuArenas.lIIlIlIIll[52] = 13 + 45 - -10 + 66 ^ 151 + 60 - 146 + 116;
        MenuArenas.lIIlIlIIll[53] = 0x21 ^ 0x15;
        MenuArenas.lIIlIlIIll[54] = 9 ^ 0x58 ^ (0x66 ^ 2);
        MenuArenas.lIIlIlIIll[55] = 0xAF ^ 0xB0 ^ (0x8A ^ 0xA2);
        MenuArenas.lIIlIlIIll[56] = 0x3F ^ 7;
        MenuArenas.lIIlIlIIll[57] = 11 + 112 - 97 + 121 ^ 68 + 14 - -10 + 78;
        MenuArenas.lIIlIlIIll[58] = 0x93 ^ 0xA9;
        MenuArenas.lIIlIlIIll[59] = 0x61 ^ 0x44 ^ (0x46 ^ 0x58);
        MenuArenas.lIIlIlIIll[60] = 0x63 ^ 0x32 ^ (0x6F ^ 2);
        MenuArenas.lIIlIlIIll[61] = 0xE8 ^ 0x8B ^ (0xC0 ^ 0x9E);
        MenuArenas.lIIlIlIIll[62] = 0x53 ^ 0x6D;
        MenuArenas.lIIlIlIIll[63] = 0x8E ^ 0xB1;
        MenuArenas.lIIlIlIIll[64] = 100 + 31 - 84 + 85 ^ 32 + 89 - 13 + 88;
        MenuArenas.lIIlIlIIll[65] = 0x34 ^ 0x51 ^ (0xAC ^ 0x88);
        MenuArenas.lIIlIlIIll[66] = 8 ^ 0x4A;
        MenuArenas.lIIlIlIIll[67] = 0x5F ^ 0x1C;
        MenuArenas.lIIlIlIIll[68] = 0x85 ^ 0xC1;
        MenuArenas.lIIlIlIIll[69] = 81 + 52 - 44 + 45 ^ 182 + 128 - 186 + 71;
        MenuArenas.lIIlIlIIll[70] = 0x23 ^ 0x65;
        MenuArenas.lIIlIlIIll[71] = 0xB8 ^ 0xBD ^ (0x4E ^ 0xC);
        MenuArenas.lIIlIlIIll[72] = 152 + 201 - 322 + 181 ^ 94 + 99 - 132 + 95;
    }

    private static boolean lllIIIIIIIl(int n) {
        return n == 0;
    }

    @Override
    public MenuInterface close() {
        this.player.closeInventory();
        return this;
    }

    private static boolean llIllllllll(int n, int n2) {
        return n == n2;
    }

    @Override
    public Inventory getInventory() {
        return this.inventory;
    }

    public MenuArenas(HSkyWars hSkyWars, Player player, File file, MenuType menuType) {
        this.page = lIIlIlIIll[0];
        this.plugin = hSkyWars;
        this.random = new Random();
        this.menuType = menuType;
        this.player = player;
        this.config = YamlConfiguration.loadConfiguration((File)file);
        this.name = file.getName().replace(lIIIllIlIl[lIIlIlIIll[1]], lIIIllIlIl[lIIlIlIIll[0]]);
        this.plugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)this.plugin);
    }

    @Override
    public HashMap<Integer, MenuIcon> getIcons() {
        return null;
    }

    private static boolean llIlllllIll(int n) {
        return n != 0;
    }

    @Override
    public MenuInterface onClose(InventoryCloseEvent inventoryCloseEvent) {
        this.plugin.getGameManager().getArenasMenu().remove(this.player);
        "".length();
        return this;
    }

    private static boolean llIllllllIl(int n, int n2) {
        return n > n2;
    }

    @Override
    public MenuInterface update() {
        return this;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public MenuInterface open() {
        String string;
        String string2;
        Object object;
        if (MenuArenas.llIlllllIlI(this.page, lIIlIlIIll[0])) {
            this.page = lIIlIlIIll[0];
        }
        ArrayList<Arena> arrayList = new ArrayList<Arena>(this.plugin.getArenaManager().getArenas().values());
        HData hData = this.plugin.getGameManager().getData(this.player);
        ArenaType arenaType = null;
        if (MenuArenas.llIlllllIll(this.plugin.getGameManager().getArenasMenu().containsKey(this.player) ? 1 : 0)) {
            arenaType = this.plugin.getGameManager().getArenasMenu().get(this.player);
            arrayList.removeIf(arena -> {
                boolean bl;
                if (MenuArenas.lllIIIIIIIl(arena.isArenaType(this.plugin.getGameManager().getArenasMenu().get(this.player)) ? 1 : 0)) {
                    bl = lIIlIlIIll[0];
                    "".length();
                    if ("  ".length() < 0) {
                        return ((0x3B ^ 0x23) & ~(0xAB ^ 0xB3)) != 0;
                    }
                } else {
                    bl = lIIlIlIIll[1];
                }
                return bl;
            });
            "".length();
            "".length();
            if ("   ".length() <= 0) {
                return null;
            }
        } else if (MenuArenas.llIllllllII(hData.getObject(DataType.ARENA))) {
            Arena arena3 = (Arena)hData.getObject(DataType.ARENA);
            arenaType = arena3.getArenaType();
            arrayList.removeIf(arena2 -> {
                boolean bl;
                if (MenuArenas.lllIIIIIIIl(arena2.isArenaType(arena3.getArenaType()) ? 1 : 0)) {
                    bl = lIIlIlIIll[0];
                    "".length();
                    if (null != null) {
                        return ((0x7B ^ 0x49) & ~(0x57 ^ 0x65)) != 0;
                    }
                } else {
                    bl = lIIlIlIIll[1];
                }
                return bl;
            });
            "".length();
        }
        int n = lIIlIlIIll[2];
        int n2 = (this.page - lIIlIlIIll[0]) * lIIlIlIIll[2];
        int n3 = n2 + lIIlIlIIll[2];
        if (MenuArenas.llIllllllIl(n3, arrayList.size())) {
            n3 = arrayList.size();
        }
        ArrayList arrayList2 = new ArrayList(arrayList.subList(n2, n3));
        this.inventory = Bukkit.createInventory(null, (int)lIIlIlIIll[3], (String)this.plugin.text(this.player, this.config.getString(lIIIllIlIl[lIIlIlIIll[4]])));
        int n4 = lIIlIlIIll[5];
        int n5 = lIIlIlIIll[0];
        Object object2 = arrayList2.iterator();
        while (MenuArenas.llIlllllIll(object2.hasNext() ? 1 : 0)) {
            ItemBuilder itemBuilder;
            object = (Arena)object2.next();
            if (MenuArenas.llIllllllIl(n5, lIIlIlIIll[2])) {
                "".length();
                if (-" ".length() < (0xE ^ 0xA)) break;
                return null;
            }
            if (!MenuArenas.llIlllllllI(n5, lIIlIlIIll[6]) || !MenuArenas.llIlllllllI(n5, lIIlIlIIll[7]) || MenuArenas.llIllllllll(n5, lIIlIlIIll[8])) {
                n4 += lIIlIlIIll[4];
            }
            if (MenuArenas.llIlllllIll((itemBuilder = new ItemBuilder(XMaterial.matchXMaterial(this.config.getString(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[9]]).append(((Arena)object).getArenaState().toString().toLowerCase()).append(lIIIllIlIl[lIIlIlIIll[10]])))).get())).getMaterial().equals((Object)XMaterial.FIREWORK_STAR) ? 1 : 0)) {
                if (MenuArenas.llIlllllIll(hData.getList(DataType.FAVORITE_ARENAS).contains(((Arena)object).getName()) ? 1 : 0) && MenuArenas.llIlllllIll(this.config.isSet(lIIIllIlIl[lIIlIlIIll[11]]) ? 1 : 0)) {
                    itemBuilder.setFireworkCharge(this.plugin.getUtil().stringToColor(this.config.getString(lIIIllIlIl[lIIlIlIIll[12]])));
                    "".length();
                    "".length();
                    if (" ".length() > "   ".length()) {
                        return null;
                    }
                } else if (MenuArenas.llIlllllIll(this.config.isSet(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[13]]).append(((Arena)object).getArenaState().toString().toLowerCase()).append(lIIIllIlIl[lIIlIlIIll[6]]))) ? 1 : 0)) {
                    itemBuilder.setFireworkCharge(this.plugin.getUtil().stringToColor(this.config.getString(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[14]]).append(((Arena)object).getArenaState().toString().toLowerCase()).append(lIIIllIlIl[lIIlIlIIll[5]])))));
                    "".length();
                }
            }
            if (MenuArenas.llIlllllIll(itemBuilder.getMaterial().parseMaterial().equals((Object)XMaterial.PLAYER_HEAD.parseMaterial()) ? 1 : 0)) {
                String[] stringArray;
                if (MenuArenas.llIlllllIll(hData.getList(DataType.FAVORITE_ARENAS).contains(((Arena)object).getName()) ? 1 : 0) && MenuArenas.llIlllllIll(this.config.isSet(lIIIllIlIl[lIIlIlIIll[15]]) ? 1 : 0)) {
                    stringArray = this.config.getString(lIIIllIlIl[lIIlIlIIll[16]]).split(lIIIllIlIl[lIIlIlIIll[17]]);
                    itemBuilder.setItemStack(this.plugin.getUtil().getCustomHead(stringArray[lIIlIlIIll[1]], stringArray[lIIlIlIIll[0]].replace(lIIIllIlIl[lIIlIlIIll[18]], this.player.getName()), lIIlIlIIll[0], (OfflinePlayer)this.player));
                    "".length();
                    "".length();
                    if (null != null) {
                        return null;
                    }
                } else if (MenuArenas.llIlllllIll(this.config.isSet(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[7]]).append(((Arena)object).getArenaState().toString().toLowerCase()).append(lIIIllIlIl[lIIlIlIIll[19]]))) ? 1 : 0)) {
                    stringArray = this.config.getString(String.valueOf(new StringBuilder().append(lIIIllIlIl[lIIlIlIIll[20]]).append(((Arena)object).getArenaState().toString().toLowerCase()).append(lIIIllIlIl[lIIlIlIIll[21]]))).split(lIIIllIlIl[lIIlIlIIll[22]]);
                    itemBuilder.setItemStack(this.plugin.getUtil().getCustomHead(stringArray[lIIlIlIIll[1]], stringArray[lIIlIlIIll[0]].replace(lIIIllIlIl[lIIlIlIIll[23]], this.player.getName()), lIIlIlIIll[0], (OfflinePlayer)this.player));
                    "".length();
                }
            }
            itemBuilder.applyAttributes().setName(this.plugin.text(this.player, this.config.getString(lIIIllIlIl[lIIlIlIIll[2]]).replace(lIIIllIlIl[lIIlIlIIll[8]], ((Arena)object).getName())));
            "".length();
            this.config.getStringList(lIIIllIlIl[lIIlIlIIll[24]]).forEach(arg_0 -> this.lambda$open$2(itemBuilder, hData, (Arena)object, arg_0));
            itemBuilder.setAmount(((Arena)object).getPlayers().size());
            "".length();
            Object[] objectArray = new Object[lIIlIlIIll[0]];
            objectArray[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[25]];
            this.inventory.setItem(n4, NBTEditor.setItemTag(itemBuilder.build(), ((Arena)object).getName(), objectArray));
            ++n4;
            ++n5;
            "".length();
            if (-"  ".length() < 0) continue;
            return null;
        }
        if (MenuArenas.llIllllllIl(arrayList.size(), lIIlIlIIll[2] * this.page)) {
            object2 = new ItemBuilder(XMaterial.matchXMaterial(this.config.getString(lIIIllIlIl[lIIlIlIIll[26]])).get());
            ((ItemBuilder)object2).setName(this.plugin.text(this.player, this.config.getString(lIIIllIlIl[lIIlIlIIll[27]]).replace(lIIIllIlIl[lIIlIlIIll[28]], String.valueOf(this.page + lIIlIlIIll[0]))));
            "".length();
            this.config.getStringList(lIIIllIlIl[lIIlIlIIll[29]]).forEach(arg_0 -> this.lambda$open$3((ItemBuilder)object2, arg_0));
            Object[] objectArray = new Object[lIIlIlIIll[0]];
            objectArray[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[31]];
            this.inventory.setItem(this.config.getInt(lIIIllIlIl[lIIlIlIIll[30]]), NBTEditor.setItemTag(((ItemBuilder)object2).build(), this.page + lIIlIlIIll[0], objectArray));
        }
        if (MenuArenas.llIllllllIl(this.page, lIIlIlIIll[0])) {
            object2 = new ItemBuilder(XMaterial.matchXMaterial(this.config.getString(lIIIllIlIl[lIIlIlIIll[32]])).get());
            ((ItemBuilder)object2).setName(this.plugin.text(this.player, this.config.getString(lIIIllIlIl[lIIlIlIIll[33]]).replace(lIIIllIlIl[lIIlIlIIll[34]], String.valueOf(this.page - lIIlIlIIll[0]))));
            "".length();
            this.config.getStringList(lIIIllIlIl[lIIlIlIIll[35]]).forEach(arg_0 -> this.lambda$open$4((ItemBuilder)object2, arg_0));
            Object[] objectArray = new Object[lIIlIlIIll[0]];
            objectArray[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[37]];
            this.inventory.setItem(this.config.getInt(lIIIllIlIl[lIIlIlIIll[36]]), NBTEditor.setItemTag(((ItemBuilder)object2).build(), this.page - lIIlIlIIll[0], objectArray));
        }
        object2 = new ItemBuilder(XMaterial.matchXMaterial(this.config.getString(lIIIllIlIl[lIIlIlIIll[38]])).get());
        ((ItemBuilder)object2).setName(this.plugin.text(this.player, this.config.getString(lIIIllIlIl[lIIlIlIIll[39]])));
        "".length();
        this.config.getStringList(lIIIllIlIl[lIIlIlIIll[40]]).forEach(arg_0 -> this.lambda$open$5((ItemBuilder)object2, arg_0));
        int n6 = this.config.getInt(lIIIllIlIl[lIIlIlIIll[41]]);
        ItemStack itemStack = ((ItemBuilder)object2).build();
        if (MenuArenas.llIllllllII((Object)arenaType)) {
            string2 = arenaType.toString();
            "".length();
            if ("   ".length() == 0) {
                return null;
            }
        } else {
            string2 = lIIIllIlIl[lIIlIlIIll[42]];
        }
        Object[] objectArray = new Object[lIIlIlIIll[0]];
        objectArray[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[43]];
        this.inventory.setItem(n6, NBTEditor.setItemTag(itemStack, string2, objectArray));
        object = new ItemBuilder(XMaterial.matchXMaterial(this.config.getString(lIIIllIlIl[lIIlIlIIll[44]])).get());
        ((ItemBuilder)object).setName(this.plugin.text(this.player, this.config.getString(lIIIllIlIl[lIIlIlIIll[45]])));
        "".length();
        this.config.getStringList(lIIIllIlIl[lIIlIlIIll[46]]).forEach(arg_0 -> this.lambda$open$6((ItemBuilder)object, arg_0));
        int n7 = this.config.getInt(lIIIllIlIl[lIIlIlIIll[47]]);
        ItemStack itemStack2 = ((ItemBuilder)object).build();
        if (MenuArenas.llIllllllII((Object)arenaType)) {
            string = arenaType.toString();
            "".length();
            if (((0x4E ^ 0x2D) & ~(0x73 ^ 0x10)) == " ".length()) {
                return null;
            }
        } else {
            string = lIIIllIlIl[lIIlIlIIll[48]];
        }
        Object[] objectArray2 = new Object[lIIlIlIIll[0]];
        objectArray2[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[49]];
        this.inventory.setItem(n7, NBTEditor.setItemTag(itemStack2, string, objectArray2));
        this.player.openInventory(this.inventory);
        "".length();
        return this;
    }

    private static boolean llIlllllllI(int n, int n2) {
        return n != n2;
    }

    private static boolean llIllllllII(Object object) {
        return object != null;
    }

    private static boolean lllIIIIIIII(Object object) {
        return object == null;
    }

    static {
        MenuArenas.llIlllllIIl();
        MenuArenas.llIllIlIIIl();
    }

    @Override
    public MenuInterface onClick(InventoryClickEvent inventoryClickEvent) {
        if (MenuArenas.llIlllllIll(inventoryClickEvent.getInventory().equals(this.inventory) ? 1 : 0)) {
            Player player = (Player)inventoryClickEvent.getWhoClicked();
            HData hData = this.plugin.getGameManager().getData(this.player);
            if (MenuArenas.llIllllllII(inventoryClickEvent.getCurrentItem()) && MenuArenas.llIlllllIll(this.inventory.contains(inventoryClickEvent.getCurrentItem()) ? 1 : 0)) {
                inventoryClickEvent.setCancelled(lIIlIlIIll[0]);
                ItemStack itemStack = inventoryClickEvent.getCurrentItem();
                Object[] objectArray = new Object[lIIlIlIIll[0]];
                objectArray[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[50]];
                if (MenuArenas.llIlllllIll(NBTEditor.contains(itemStack, objectArray) ? 1 : 0)) {
                    Object[] objectArray2 = new Object[lIIlIlIIll[0]];
                    objectArray2[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[51]];
                    this.page = NBTEditor.getInt(itemStack, objectArray2);
                    this.open();
                    "".length();
                    "".length();
                    if ("  ".length() <= 0) {
                        return null;
                    }
                } else {
                    Object[] objectArray3 = new Object[lIIlIlIIll[0]];
                    objectArray3[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[52]];
                    if (MenuArenas.llIlllllIll(NBTEditor.contains(itemStack, objectArray3) ? 1 : 0)) {
                        Object[] objectArray4 = new Object[lIIlIlIIll[0]];
                        objectArray4[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[53]];
                        Arena arena2 = this.plugin.getArenaManager().getArena(NBTEditor.getString(itemStack, objectArray4));
                        if (MenuArenas.llIllllllII(arena2)) {
                            if (MenuArenas.llIlllllIll(inventoryClickEvent.isRightClick() ? 1 : 0)) {
                                if (MenuArenas.llIlllllIll(hData.getList(DataType.FAVORITE_ARENAS).contains(arena2.getName()) ? 1 : 0)) {
                                    hData.getList(DataType.FAVORITE_ARENAS).remove(arena2.getName());
                                    "".length();
                                    "".length();
                                    if (((0xC ^ 0x24 ^ (0xC ^ 0x47)) & (0x78 ^ 0x6C ^ (0xE9 ^ 0x9E) ^ -" ".length())) != 0) {
                                        return null;
                                    }
                                } else {
                                    hData.getList(DataType.FAVORITE_ARENAS).add(arena2.getName());
                                    "".length();
                                }
                                this.open();
                                "".length();
                                "".length();
                                if ("  ".length() != "  ".length()) {
                                    return null;
                                }
                            } else {
                                arena2.addPlayer(player);
                                "".length();
                            }
                        }
                        "".length();
                        if ("   ".length() <= "  ".length()) {
                            return null;
                        }
                    } else {
                        Object[] objectArray5 = new Object[lIIlIlIIll[0]];
                        objectArray5[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[54]];
                        if (MenuArenas.llIlllllIll(NBTEditor.contains(itemStack, objectArray5) ? 1 : 0)) {
                            Arena arena3;
                            Object[] objectArray6 = new Object[lIIlIlIIll[0]];
                            objectArray6[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[3]];
                            String string = NBTEditor.getString(itemStack, objectArray6);
                            if (MenuArenas.llIlllllIll(string.equalsIgnoreCase(lIIIllIlIl[lIIlIlIIll[55]]) ? 1 : 0)) {
                                arena3 = Queue.getInstance().getArena();
                                "".length();
                                if ("  ".length() > (0x1B ^ 0x55 ^ (0xDF ^ 0x95))) {
                                    return null;
                                }
                            } else {
                                arena3 = Queue.getInstance().getArena(ArenaType.valueOf(string));
                            }
                            if (MenuArenas.lllIIIIIIII(arena3)) {
                                player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIllIlIl[lIIlIlIIll[56]])));
                                "".length();
                                if ("   ".length() <= ((0x11 ^ 0x1D) & ~(0x55 ^ 0x59))) {
                                    return null;
                                }
                            } else {
                                arena3.addPlayer(player);
                                "".length();
                            }
                            "".length();
                            if ("   ".length() < 0) {
                                return null;
                            }
                        } else {
                            Object[] objectArray7 = new Object[lIIlIlIIll[0]];
                            objectArray7[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[57]];
                            if (MenuArenas.llIlllllIll(NBTEditor.contains(itemStack, objectArray7) ? 1 : 0)) {
                                Object[] objectArray8 = new Object[lIIlIlIIll[0]];
                                objectArray8[MenuArenas.lIIlIlIIll[1]] = lIIIllIlIl[lIIlIlIIll[58]];
                                String string = NBTEditor.getString(itemStack, objectArray8);
                                ArrayList<Arena> arrayList = new ArrayList<Arena>();
                                this.plugin.getArenaManager().getArenas().values().forEach(arena -> {
                                    if (MenuArenas.llIlllllIll(hData.getList(DataType.FAVORITE_ARENAS).contains(arena.getName()) ? 1 : 0)) {
                                        arrayList.add((Arena)arena);
                                        "".length();
                                    }
                                });
                                if (MenuArenas.lllIIIIIIIl(string.equalsIgnoreCase(lIIIllIlIl[lIIlIlIIll[59]]) ? 1 : 0)) {
                                    arrayList.removeIf(arena -> {
                                        boolean bl;
                                        if (MenuArenas.lllIIIIIIIl(arena.isArenaType(ArenaType.valueOf(string.toUpperCase())) ? 1 : 0)) {
                                            bl = lIIlIlIIll[0];
                                            "".length();
                                            if ((0xE8 ^ 0x9D ^ (0xD6 ^ 0xA7)) < 0) {
                                                return ((0x64 ^ 0x75 ^ (0x32 ^ 0x6E)) & (0x26 ^ 0x3D ^ (0x61 ^ 0x37) ^ -" ".length())) != 0;
                                            }
                                        } else {
                                            bl = lIIlIlIIll[1];
                                        }
                                        return bl;
                                    });
                                    "".length();
                                }
                                arrayList.removeIf(arena -> {
                                    int n;
                                    if (MenuArenas.lllIIIIIIIl(arena.isArenaState(ArenaState.STARTING) ? 1 : 0) && MenuArenas.lllIIIIIIIl(arena.isArenaState(ArenaState.WAITTING) ? 1 : 0)) {
                                        n = lIIlIlIIll[0];
                                        "".length();
                                        if (-" ".length() != -" ".length()) {
                                            return ((0x28 ^ 0x2C) & ~(0x90 ^ 0x94)) != 0;
                                        }
                                    } else {
                                        n = lIIlIlIIll[1];
                                    }
                                    return n != 0;
                                });
                                "".length();
                                if (MenuArenas.llIlllllIll(arrayList.isEmpty() ? 1 : 0)) {
                                    player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIIIllIlIl[lIIlIlIIll[60]])));
                                    "".length();
                                    if (" ".length() == -" ".length()) {
                                        return null;
                                    }
                                } else {
                                    Collections.shuffle(arrayList);
                                    ((Arena)arrayList.get(this.random.nextInt(arrayList.size()))).addPlayer(player);
                                    "".length();
                                }
                            }
                        }
                    }
                }
            }
            inventoryClickEvent.setCancelled(lIIlIlIIll[0]);
        }
        return this;
    }

    private /* synthetic */ void lambda$open$5(ItemBuilder itemBuilder, String string) {
        itemBuilder.addLoreLine(this.plugin.text(this.player, string));
        "".length();
    }

    private /* synthetic */ void lambda$open$6(ItemBuilder itemBuilder, String string) {
        itemBuilder.addLoreLine(this.plugin.text(this.player, string));
        "".length();
    }

    @Override
    public MenuType getType() {
        return this.menuType;
    }

    private static boolean llIlllllIlI(int n, int n2) {
        return n < n2;
    }

    public static void update(Arena arena) {
    }

    private /* synthetic */ void lambda$open$3(ItemBuilder itemBuilder, String string) {
        itemBuilder.addLoreLine(this.plugin.text(this.player, string.replace(lIIIllIlIl[lIIlIlIIll[62]], String.valueOf(this.page + lIIlIlIIll[0]))));
        "".length();
    }
}

