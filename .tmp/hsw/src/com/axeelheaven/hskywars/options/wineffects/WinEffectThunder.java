/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package com.axeelheaven.hskywars.options.wineffects;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.options.wineffects.WinEffect;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class WinEffectThunder
implements WinEffect {
    private static final /* synthetic */ int[] lllIllllI;
    private final /* synthetic */ int price;
    private static final /* synthetic */ String[] lllIlllIl;
    private final /* synthetic */ boolean permission;
    private final /* synthetic */ HSkyWars plugin;

    @Override
    public Object execute(final Player player) {
        final Location location = player.getLocation().clone();
        return new BukkitRunnable(){
            private static final /* synthetic */ String[] lIIIIIIIl;
            /* synthetic */ int duration;
            private static final /* synthetic */ int[] lIIIIIIlI;

            private static boolean lIllIIIlIl(int n, int n2) {
                return n >= n2;
            }

            static {
                1.lIllIIIlII();
                1.lIllIIIIlI();
            }

            private static void lIllIIIIlI() {
                lIIIIIIIl = new String[lIIIIIIlI[2]];
                1.lIIIIIIIl[1.lIIIIIIlI[0]] = 1.lIllIIIIIl("Ig4hLhklCiYxLzgIIWs0MxwmJDQiMD8kNg==", "VoREF");
            }
            {
                this.duration = WinEffectThunder.this.plugin.getSettings().getInt(lIIIIIIIl[lIIIIIIlI[0]]) * lIIIIIIlI[1];
            }

            public void run() {
                if (!1.lIllIIIlIl(this.duration, lIIIIIIlI[2]) || 1.lIllIIIllI(WinEffectThunder.this.check(player, location.getWorld()) ? 1 : 0)) {
                    this.cancel();
                    "".length();
                    if ("   ".length() < " ".length()) {
                        return;
                    }
                } else {
                    location.getWorld().strikeLightningEffect(location);
                    "".length();
                }
                this.duration -= lIIIIIIlI[2];
            }

            private static void lIllIIIlII() {
                lIIIIIIlI = new int[3];
                1.lIIIIIIlI[0] = "  ".length() & ~"  ".length();
                1.lIIIIIIlI[1] = "   ".length();
                1.lIIIIIIlI[2] = " ".length();
            }

            private static boolean lIllIIIlll(int n, int n2) {
                return n < n2;
            }

            private static String lIllIIIIIl(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIIIIIlI[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIIIIIlI[0];
                while (1.lIllIIIlll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((0x51 ^ 0x1F ^ (1 ^ 0x4B)) > 0) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            private static boolean lIllIIIllI(int n) {
                return n == 0;
            }
        }.runTaskTimer((Plugin)this.plugin, 5L, 5L);
    }

    private static boolean lIlllIlIlIl(int n, int n2) {
        return n < n2;
    }

    private static boolean lIlllIlIllI(int n) {
        return n != 0;
    }

    public WinEffectThunder(HSkyWars hSkyWars, int n, boolean bl) {
        this.plugin = hSkyWars;
        this.price = n;
        this.permission = bl;
    }

    static {
        WinEffectThunder.lIlllIlIlII();
        WinEffectThunder.lIlllIlIIlI();
    }

    private static void lIlllIlIlII() {
        lllIllllI = new int[2];
        WinEffectThunder.lllIllllI[0] = " ".length();
        WinEffectThunder.lllIllllI[1] = (29 + 135 - 81 + 64 ^ 12 + 136 - 101 + 105) & (0x60 ^ 0x30 ^ (0x34 ^ 0x6F) ^ -" ".length());
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    private boolean check(Player player, World world) {
        int n;
        if (WinEffectThunder.lIlllIlIllI(player.isOnline() ? 1 : 0) && WinEffectThunder.lIlllIlIlll(player.getWorld(), world)) {
            n = lllIllllI[0];
            "".length();
            if (-"   ".length() > 0) {
                return ((3 ^ 8) & ~(0xA9 ^ 0xA2)) != 0;
            }
        } else {
            n = lllIllllI[1];
        }
        return n != 0;
    }

    @Override
    public boolean isPermission() {
        return this.permission;
    }

    @Override
    public boolean isFree() {
        boolean bl;
        if (WinEffectThunder.lIlllIlIlIl(this.price, lllIllllI[0])) {
            bl = lllIllllI[0];
            "".length();
            if ("   ".length() < " ".length()) {
                return ((0x57 ^ 0x17) & ~(0xF1 ^ 0xB1)) != 0;
            }
        } else {
            bl = lllIllllI[1];
        }
        return bl;
    }

    private static boolean lIlllIlIlll(Object object, Object object2) {
        return object == object2;
    }

    @Override
    public String getName() {
        return lllIlllIl[lllIllllI[1]];
    }

    private static void lIlllIlIIlI() {
        lllIlllIl = new String[lllIllllI[0]];
        WinEffectThunder.lllIlllIl[WinEffectThunder.lllIllllI[1]] = WinEffectThunder.lIlllIlIIIl("BiQEFg83Pg==", "RLqxk");
    }

    private static String lIlllIlIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIllllI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIllllI[1];
        while (WinEffectThunder.lIlllIlIlIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0x62 ^ 0x66) >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }
}

