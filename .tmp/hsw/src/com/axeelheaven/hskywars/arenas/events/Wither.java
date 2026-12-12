/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.EntityType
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
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class Wither
extends MatchEvent
implements Cloneable {
    private /* synthetic */ BukkitTask bukkitTask;
    private /* synthetic */ boolean executed;
    private final /* synthetic */ int initialSeconds;
    private final /* synthetic */ HSkyWars plugin;

    @Override
    public Wither clone() {
        return new Wither(this.plugin, this.isRepeat(), this.initialSeconds);
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ int[] lIllIl;
            private static final /* synthetic */ String[] lIllII;

            private static String lllIlIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lIllIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            public void run() {
                Wither.this.setSeconds(Wither.this.getSeconds() - lIllIl[0]);
                if (1.llllIIl(Wither.this.getSeconds(), lIllIl[0])) {
                    if (1.llllIlI(Wither.this.isRepeat() ? 1 : 0)) {
                        Wither.this.cancel(arena);
                        Wither.this.executed = 1.lIllIl[0];
                        "".length();
                    }
                    Wither.this.setSeconds(Wither.this.initialSeconds);
                    arena.getCached().forEach(player -> {
                        HData hData = Wither.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = Wither.this.plugin.getMessages(hData.getString(DataType.LANG));
                        Wither.this.plugin.getNmsInterface().sendTitle((Player)player, Wither.this.plugin.text((Player)player, hConfiguration.getString(lIllII[lIllIl[1]])), hConfiguration.getString(lIllII[lIllIl[0]]), lIllIl[1], lIllIl[2], lIllIl[3]);
                    });
                    arena.getSpectator().getWorld().spawnEntity(arena.getSpectator(), EntityType.WITHER);
                    "".length();
                }
            }

            private static void llllIII() {
                lIllIl = new int[5];
                1.lIllIl[0] = " ".length();
                1.lIllIl[1] = (0xF9 ^ 0xC4) & ~(0x5F ^ 0x62);
                1.lIllIl[2] = 0x5F ^ 0x77;
                1.lIllIl[3] = 0x45 ^ 0x3C ^ (0x56 ^ 0x3B);
                1.lIllIl[4] = "  ".length();
            }

            private static boolean llllIIl(int n, int n2) {
                return n < n2;
            }

            private static boolean llllIlI(int n) {
                return n == 0;
            }

            static {
                1.llllIII();
                1.lllIlll();
            }

            private static void lllIlll() {
                lIllII = new String[lIllIl[4]];
                1.lIllII[1.lIllIl[1]] = 1.lllIlIl("mGG85kugJAADq4/Iv7mjwpyLBB0vrbLP", "pbncc");
                1.lIllII[1.lIllIl[0]] = 1.lllIlIl("uc75NugEyJ9WZhWpkbP3kf2cONF2a2Jz", "PtQVf");
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
    }

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }

    protected Wither(HSkyWars hSkyWars, boolean bl, int n) {
        super(EventType.WITHER, bl, n);
        this.initialSeconds = n;
        this.plugin = hSkyWars;
    }

    @Override
    public int getInitialSeconds() {
        return this.initialSeconds;
    }

    @Override
    public boolean executed() {
        return this.executed;
    }
}

