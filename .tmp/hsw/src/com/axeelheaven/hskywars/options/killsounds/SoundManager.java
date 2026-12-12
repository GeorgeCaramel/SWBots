/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Sound
 */
package com.axeelheaven.hskywars.options.killsounds;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.killsounds.HSound;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Sound;

public class SoundManager {
    private static final /* synthetic */ int[] llllllIl;
    private final /* synthetic */ HashMap<String, HSound> sounds;
    private static final /* synthetic */ String[] lllllIII;
    private final /* synthetic */ HSkyWars plugin;

    private static String lIlIlIIllI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllllIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllllIl[0];
        while (SoundManager.lIllIIIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ("   ".length() > 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    static {
        SoundManager.lIlIllllII();
        SoundManager.lIlIllIIlI();
    }

    private static boolean lIlIllllIl(int n) {
        return n != 0;
    }

    public HashMap<String, HSound> getSounds() {
        return this.sounds;
    }

    private static boolean lIllIIIIll(int n, int n2) {
        return n < n2;
    }

    public boolean isSound(String string) {
        try {
            Sound.valueOf((String)string.toUpperCase());
            "".length();
            return llllllIl[1];
        }
        catch (Exception exception) {
            return llllllIl[0];
        }
    }

    private static boolean lIlIlllllI(int n) {
        return n == 0;
    }

    private static String lIlIlIIlll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(llllllIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public SoundManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.sounds = new HashMap();
        this.reload();
    }

    private static void lIlIllIIlI() {
        lllllIII = new String[llllllIl[19]];
        SoundManager.lllllIII[SoundManager.llllllIl[0]] = SoundManager.lIlIlIIlII("bqyWhsFlTZ8=", "oBhsV");
        SoundManager.lllllIII[SoundManager.llllllIl[1]] = SoundManager.lIlIlIIllI("MD8EHicwfg==", "CPqpC");
        SoundManager.lllllIII[SoundManager.llllllIl[2]] = SoundManager.lIlIlIIlll("7oXi8ou9kvU=", "gfVrx");
        SoundManager.lllllIII[SoundManager.llllllIl[3]] = SoundManager.lIlIlIIllI("ECMuRhkrPiUCSistawIPJT8jRkg=", "DKKfj");
        SoundManager.lllllIII[SoundManager.llllllIl[4]] = SoundManager.lIlIlIIllI("RHEUHQ0VcR4dHEY0CBsbEnBe", "fQprh");
        SoundManager.lllllIII[SoundManager.llllllIl[5]] = SoundManager.lIlIlIIlll("bAbhQJ7cBp4=", "TCJuc");
        SoundManager.lllllIII[SoundManager.llllllIl[6]] = SoundManager.lIlIlIIllI("XAohIQIbCTc6ABw=", "rzDSo");
        SoundManager.lllllIII[SoundManager.llllllIl[7]] = SoundManager.lIlIlIIllI("NjwyOwM2fQ==", "ESGUg");
        SoundManager.lllllIII[SoundManager.llllllIl[8]] = SoundManager.lIlIlIIlll("i+MSMsb10JY=", "tbnJL");
        SoundManager.lllllIII[SoundManager.llllllIl[9]] = SoundManager.lIlIlIIlII("HZdE3dZULiI=", "YpCvl");
        SoundManager.lllllIII[SoundManager.llllllIl[10]] = SoundManager.lIlIlIIllI("TQcOAh8OFA==", "cqanj");
        SoundManager.lllllIII[SoundManager.llllllIl[11]] = SoundManager.lIlIlIIlII("dTn8XGNhvIY=", "cQuSn");
        SoundManager.lllllIII[SoundManager.llllllIl[12]] = SoundManager.lIlIlIIlll("Xlkwd+L0Ayg=", "WxfoH");
        SoundManager.lllllIII[SoundManager.llllllIl[13]] = SoundManager.lIlIlIIllI("CyQXBzELZQ==", "xKbiU");
        SoundManager.lllllIII[SoundManager.llllllIl[14]] = SoundManager.lIlIlIIlII("Hn+NCdSk2K8=", "jvqhx");
        SoundManager.lllllIII[SoundManager.llllllIl[15]] = SoundManager.lIlIlIIllI("BDk5Ji0EeA==", "wVLHI");
        SoundManager.lllllIII[SoundManager.llllllIl[16]] = SoundManager.lIlIlIIllI("SgIFFwA=", "dldze");
        SoundManager.lllllIII[SoundManager.llllllIl[17]] = SoundManager.lIlIlIIllI("ISMEBCohYg==", "RLqjN");
        SoundManager.lllllIII[SoundManager.llllllIl[18]] = SoundManager.lIlIlIIlII("uvYtD2+UW7A=", "nEywh");
    }

    public List<HSound> getPurchasedSounds(HData hData) {
        ArrayList<HSound> arrayList = new ArrayList<HSound>();
        Iterator<HSound> iterator = this.sounds.values().iterator();
        while (SoundManager.lIlIllllIl(iterator.hasNext() ? 1 : 0)) {
            HSound hSound = iterator.next();
            if (SoundManager.lIlIllllIl(hData.getList(DataType.PURCHASED_SOUNDS).contains(hSound.getPlaySound()) ? 1 : 0) && SoundManager.lIlIlllllI(arrayList.contains(hSound) ? 1 : 0)) {
                arrayList.add(hSound);
                "".length();
            }
            if (SoundManager.lIlIllllIl(hSound.isFree() ? 1 : 0) && SoundManager.lIlIlllllI(arrayList.contains(hSound) ? 1 : 0)) {
                arrayList.add(hSound);
                "".length();
            }
            "".length();
            if (((3 ^ 0x5A ^ (0x1F ^ 0x6B)) & (0x6A ^ 0x70 ^ (6 ^ 0x31) ^ -" ".length())) != -" ".length()) continue;
            return null;
        }
        return arrayList;
    }

    private static void lIlIllllII() {
        llllllIl = new int[20];
        SoundManager.llllllIl[0] = (0x1B ^ 0x21) & ~(0x18 ^ 0x22);
        SoundManager.llllllIl[1] = " ".length();
        SoundManager.llllllIl[2] = "  ".length();
        SoundManager.llllllIl[3] = "   ".length();
        SoundManager.llllllIl[4] = 0x55 ^ 0x51;
        SoundManager.llllllIl[5] = 0x82 ^ 0x87;
        SoundManager.llllllIl[6] = 110 + 59 - 143 + 162 ^ 36 + 36 - -7 + 107;
        SoundManager.llllllIl[7] = 0x13 ^ 0x14;
        SoundManager.llllllIl[8] = 0x7D ^ 0x75;
        SoundManager.llllllIl[9] = 0x90 ^ 0x99;
        SoundManager.llllllIl[10] = 0x37 ^ 0x3D;
        SoundManager.llllllIl[11] = 0x58 ^ 4 ^ (2 ^ 0x55);
        SoundManager.llllllIl[12] = 0xC8 ^ 0xC4;
        SoundManager.llllllIl[13] = 0x69 ^ 0x64;
        SoundManager.llllllIl[14] = 0x71 ^ 0x7F;
        SoundManager.llllllIl[15] = 0xD3 ^ 0xB9 ^ (0x58 ^ 0x3D);
        SoundManager.llllllIl[16] = 0x5E ^ 0x4E;
        SoundManager.llllllIl[17] = 0x1E ^ 0x6D ^ (0x5B ^ 0x39);
        SoundManager.llllllIl[18] = 8 + 73 - 1 + 105 ^ 155 + 31 - 85 + 70;
        SoundManager.llllllIl[19] = 69 + 97 - 55 + 54 ^ 18 + 105 - 10 + 69;
    }

    public HSound getSound(String string) {
        Iterator<HSound> iterator = this.sounds.values().iterator();
        while (SoundManager.lIlIllllIl(iterator.hasNext() ? 1 : 0)) {
            HSound hSound = iterator.next();
            if (SoundManager.lIlIllllIl(hSound.getPlaySound().equalsIgnoreCase(string) ? 1 : 0)) {
                return hSound;
            }
            "".length();
            if ("  ".length() >= ((0xB2 ^ 0x93 ^ (0xB5 ^ 0x8E)) & (0xA5 ^ 0x84 ^ (0x7C ^ 0x47) ^ -" ".length()))) continue;
            return null;
        }
        return null;
    }

    public void reload() {
        this.sounds.clear();
        HConfiguration hConfiguration = this.plugin.getKillsounds();
        Iterator iterator = hConfiguration.getConfigurationSection(lllllIII[llllllIl[0]]).getKeys(llllllIl[0]).iterator();
        while (SoundManager.lIlIllllIl(iterator.hasNext() ? 1 : 0)) {
            String string = (String)iterator.next();
            String string2 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[1]]).append(string).append(lllllIII[llllllIl[2]])));
            if (SoundManager.lIlIlllllI(this.isSound(string2) ? 1 : 0)) {
                Bukkit.getConsoleSender().sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lllllIII[llllllIl[3]]).append(string2).append(lllllIII[llllllIl[4]])));
                "".length();
                if (null == null) continue;
                return;
            }
            boolean bl = hConfiguration.getBoolean(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[5]]).append(string).append(lllllIII[llllllIl[6]])));
            int n = hConfiguration.getInt(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[7]]).append(string).append(lllllIII[llllllIl[8]])));
            float f = (float)hConfiguration.getDouble(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[9]]).append(string).append(lllllIII[llllllIl[10]])));
            float f2 = (float)hConfiguration.getDouble(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[11]]).append(string).append(lllllIII[llllllIl[12]])));
            if (SoundManager.lIlIlllllI(hConfiguration.isSet(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[13]]).append(string).append(lllllIII[llllllIl[14]]))) ? 1 : 0)) {
                hConfiguration.set(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[15]]).append(string).append(lllllIII[llllllIl[16]])), string2);
                hConfiguration.save();
                "".length();
            }
            String string3 = hConfiguration.getString(String.valueOf(new StringBuilder().append(lllllIII[llllllIl[17]]).append(string).append(lllllIII[llllllIl[18]])));
            this.sounds.put(string2.toUpperCase(), new HSound(string2, string3, f, f2, bl, n));
            "".length();
            "".length();
            if ("  ".length() > ("   ".length() & ~"   ".length())) continue;
            return;
        }
    }

    private static String lIlIlIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llllllIl[8]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(llllllIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

