/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.objects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.objects.Reward;
import com.axeelheaven.hskywars.custom.objects.RewardType;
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
import org.bukkit.entity.Player;

public class RewardManager {
    private final /* synthetic */ HashMap<Integer, Reward> levelReward;
    private static final /* synthetic */ int[] lIllllIll;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIllllIII;

    private static String lIIIllIIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIllllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIIlllIIlI(int n) {
        return n != 0;
    }

    public void rewardLevel(Player player) {
        HData hData = this.plugin.getGameManager().getData(player);
        if (RewardManager.lIIIlllIIlI(this.levelReward.containsKey(hData.getInteger(DataType.LEVEL)) ? 1 : 0)) {
            Reward reward = this.levelReward.get(hData.getInteger(DataType.LEVEL));
            if (RewardManager.lIIIlllIIlI(reward.getRewardType().equals((Object)RewardType.POINTS) ? 1 : 0)) {
                hData.getEconomy().addCoins(reward.getReward());
                "".length();
                if (-(0x52 ^ 0x46 ^ (0x18 ^ 8)) > 0) {
                    return;
                }
            } else if (RewardManager.lIIIlllIIlI(reward.getRewardType().equals((Object)RewardType.EXPERIENCE) ? 1 : 0)) {
                hData.addDouble(DataType.EXPERIENCE, reward.getReward());
                "".length();
            }
        }
    }

    private static boolean lIIIlllIIll(int n, int n2) {
        return n < n2;
    }

    public RewardManager(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.levelReward = new HashMap();
        this.reload();
    }

    private static void lIIIlllIIIl() {
        lIllllIll = new int[5];
        RewardManager.lIllllIll[0] = (0xD4 ^ 0xB1 ^ (0x19 ^ 0x59)) & (0x17 ^ 0xC ^ (0xB5 ^ 0x8B) ^ -" ".length());
        RewardManager.lIllllIll[1] = " ".length();
        RewardManager.lIllllIll[2] = "  ".length();
        RewardManager.lIllllIll[3] = "   ".length();
        RewardManager.lIllllIll[4] = 0xA8 ^ 0xA0;
    }

    private static void lIIIllIIllI() {
        lIllllIII = new String[lIllllIll[3]];
        RewardManager.lIllllIII[RewardManager.lIllllIll[0]] = RewardManager.lIIIllIIIIl("7/MzFtUvM000PkDCDyYBhYnTEb6R9mH1", "pLmpi");
        RewardManager.lIllllIII[RewardManager.lIllllIll[1]] = RewardManager.lIIIllIIIlI("PwjYIaAtVDs=", "bxAFe");
        RewardManager.lIllllIII[RewardManager.lIllllIll[2]] = RewardManager.lIIIllIIlIl("eQ==", "BcyDX");
    }

    static {
        RewardManager.lIIIlllIIIl();
        RewardManager.lIIIllIIllI();
    }

    private static String lIIIllIIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIllllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIllllIll[0];
        while (RewardManager.lIIIlllIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() < (0xD3 ^ 0x8D ^ (0x20 ^ 0x7A))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public HashMap<Integer, Reward> getLevelReward() {
        return this.levelReward;
    }

    private static String lIIIllIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIllllIll[4]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIllllIll[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public void reload() {
        Iterator<String> iterator = this.plugin.getSettings().getStringList(lIllllIII[lIllllIll[0]]).iterator();
        while (RewardManager.lIIIlllIIlI(iterator.hasNext() ? 1 : 0)) {
            String string = iterator.next();
            String[] stringArray = string.split(lIllllIII[lIllllIll[1]]);
            String[] stringArray2 = stringArray[lIllllIll[1]].split(lIllllIII[lIllllIll[2]]);
            this.levelReward.put(Integer.parseInt(stringArray[lIllllIll[0]]), new Reward(RewardType.valueOf(stringArray2[lIllllIll[0]].toUpperCase()), Integer.parseInt(stringArray[lIllllIll[0]]), Integer.parseInt(stringArray2[lIllllIll[1]])));
            "".length();
            "".length();
            if (((7 + 102 - -4 + 17 ^ 19 + 20 - -71 + 24) & (0x34 ^ 0x58 ^ (0x3A ^ 0x52) ^ -" ".length())) == 0) continue;
            return;
        }
    }
}

