/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EnderDragon
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.scheduler.BukkitTask
 */
package com.axeelheaven.hskywars.arenas.events;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.arenas.events.MatchEvent;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class Dragon
extends MatchEvent
implements Cloneable {
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ boolean executed;
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ int initialSeconds;

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }

    protected Dragon(HSkyWars hSkyWars, boolean bl, int n) {
        super(EventType.DRAGON, bl, n);
        this.initialSeconds = n;
        this.plugin = hSkyWars;
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ int[] llllllIlI;
            private static final /* synthetic */ String[] llllIllll;

            private static String lIlllllllIl(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = llllllIlI[1];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = llllllIlI[1];
                while (1.llIIIlIIIII(n3, n2)) {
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

            private static boolean llIIIlIIIII(int n, int n2) {
                return n < n2;
            }

            private static void lIllllllllI() {
                llllIllll = new String[llllllIlI[4]];
                1.llllIllll[1.llllllIlI[1]] = 1.lIlllllllII("IOvldapoHznmkkVFYEwJx53wWX9c42iy", "EnMuN");
                1.llllIllll[1.llllllIlI[0]] = 1.lIlllllllIl("NicOGzIxYB4FNiUhFFkkNywOHiMuKw==", "BNzwW");
            }

            static {
                1.llIIIIlllll();
                1.lIllllllllI();
            }

            private static String lIlllllllII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(llllllIlI[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            public void run() {
                Dragon.this.setSeconds(Dragon.this.getSeconds() - llllllIlI[0]);
                if (1.llIIIlIIIII(Dragon.this.getSeconds(), llllllIlI[0])) {
                    if (1.llIIIlIIIIl(Dragon.this.isRepeat() ? 1 : 0)) {
                        Dragon.this.cancel(arena);
                        Dragon.this.executed = 1.llllllIlI[0];
                        "".length();
                    }
                    Dragon.this.setSeconds(Dragon.this.initialSeconds);
                    arena.getCached().forEach(player -> {
                        HData hData = Dragon.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = Dragon.this.plugin.getMessages(hData.getString(DataType.LANG));
                        Dragon.this.plugin.getNmsInterface().sendTitle((Player)player, Dragon.this.plugin.text((Player)player, hConfiguration.getString(llllIllll[llllllIlI[1]])), hConfiguration.getString(llllIllll[llllllIlI[0]]), llllllIlI[1], llllllIlI[2], llllllIlI[3]);
                    });
                    arena.getSpectator().getWorld().spawn(arena.getSpectator(), EnderDragon.class);
                    "".length();
                }
            }

            private static boolean llIIIlIIIIl(int n) {
                return n == 0;
            }

            private static void llIIIIlllll() {
                llllllIlI = new int[5];
                1.llllllIlI[0] = " ".length();
                1.llllllIlI[1] = (0x3E ^ 0x32 ^ (0x71 ^ 0x27)) & (114 + 27 - 137 + 153 ^ 135 + 49 - 24 + 39 ^ -" ".length());
                1.llllllIlI[2] = 29 + 64 - -26 + 40 ^ 174 + 5 - 127 + 131;
                1.llllllIlI[3] = 93 + 146 - 125 + 33 ^ 123 + 0 - 110 + 122;
                1.llllllIlI[4] = "  ".length();
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
    }

    @Override
    public int getInitialSeconds() {
        return this.initialSeconds;
    }

    @Override
    public Dragon clone() {
        return new Dragon(this.plugin, this.isRepeat(), this.initialSeconds);
    }

    @Override
    public boolean executed() {
        return this.executed;
    }
}

