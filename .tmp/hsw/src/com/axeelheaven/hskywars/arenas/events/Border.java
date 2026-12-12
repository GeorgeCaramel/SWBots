/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.WorldBorder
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
import org.bukkit.Bukkit;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class Border
extends MatchEvent
implements Cloneable {
    public /* synthetic */ int timeToFinish;
    private final /* synthetic */ int minReduce;
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ int size;
    private final /* synthetic */ int initialSeconds;
    private final /* synthetic */ int timeToReduce;
    private /* synthetic */ boolean executed;
    private final /* synthetic */ HSkyWars plugin;

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }

    @Override
    public boolean executed() {
        return this.executed;
    }

    protected Border(HSkyWars hSkyWars, boolean bl, int n, int n2, int n3, int n4) {
        super(EventType.BORDER, bl, n);
        this.initialSeconds = n;
        this.plugin = hSkyWars;
        this.size = n2;
        this.minReduce = n3;
        this.timeToReduce = n4;
    }

    @Override
    public Border clone() {
        return new Border(this.plugin, this.isRepeat(), this.initialSeconds, this.size, this.minReduce, this.timeToReduce);
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ String[] lllIIIIII;
            private static final /* synthetic */ int[] lllIlIIII;

            private static String lIlIlIlIIll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lllIlIIII[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean lIllIIllIll(int n, int n2) {
                return n < n2;
            }

            static {
                1.lIllIIllIlI();
                1.lIlIlIlIlII();
            }

            private static void lIllIIllIlI() {
                lllIlIIII = new int[5];
                1.lllIlIIII[0] = " ".length();
                1.lllIlIIII[1] = (0x17 ^ 0x4E ^ (0x76 ^ 0x6F)) & (0 + 72 - -73 + 83 ^ 12 + 119 - 100 + 133 ^ -" ".length());
                1.lllIlIIII[2] = 0x62 ^ 0x4A;
                1.lllIlIIII[3] = 1 + 6 - -77 + 49 ^ 79 + 93 - 99 + 72;
                1.lllIlIIII[4] = "  ".length();
            }

            private static boolean lIllIIlllII(int n) {
                return n == 0;
            }

            private static void lIlIlIlIlII() {
                lllIIIIII = new String[lllIlIIII[4]];
                1.lllIIIIII[1.lllIlIIII[1]] = 1.lIlIlIlIIll("wLLc2ty5AElb9G3BkJ7z3Bc5MNv1pkCL", "BjFjV");
                1.lllIIIIII[1.lllIlIIII[0]] = 1.lIlIlIlIIll("CSbfwA6V1XFV+wKmlo6weViXkDnJsHRH", "PirkX");
            }

            public void run() {
                Border.this.setSeconds(Border.this.getSeconds() - lllIlIIII[0]);
                if (1.lIllIIllIll(Border.this.getSeconds(), lllIlIIII[0])) {
                    if (1.lIllIIlllII(Border.this.isRepeat() ? 1 : 0)) {
                        Border.this.cancel(arena);
                        Border.this.executed = 1.lllIlIIII[0];
                        "".length();
                    }
                    Border.this.setSeconds(Border.this.initialSeconds);
                    arena.getCached().forEach(player -> {
                        HData hData = Border.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = Border.this.plugin.getMessages(hData.getString(DataType.LANG));
                        Border.this.plugin.getNmsInterface().sendTitle((Player)player, Border.this.plugin.text((Player)player, hConfiguration.getString(lllIIIIII[lllIlIIII[1]])), hConfiguration.getString(lllIIIIII[lllIlIIII[0]]), lllIlIIII[1], lllIlIIII[2], lllIlIIII[3]);
                    });
                    WorldBorder worldBorder = Bukkit.getWorld((String)arena.getName()).getWorldBorder();
                    worldBorder.setSize((double)Border.this.size);
                    worldBorder.setCenter(arena.getSpectator().clone());
                    worldBorder.setDamageAmount(1.0);
                    worldBorder.setWarningDistance(lllIlIIII[1]);
                    worldBorder.setWarningTime(lllIlIIII[1]);
                    worldBorder.setSize((double)Border.this.minReduce, (long)Border.this.timeToReduce);
                }
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
    }

    @Override
    public int getInitialSeconds() {
        return this.initialSeconds;
    }
}

