/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.scheduler.BukkitTask
 */
package com.axeelheaven.hskywars.arenas.events;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.events.EventType;
import com.axeelheaven.hskywars.arenas.events.MatchEvent;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class ArrowRain
extends MatchEvent
implements Cloneable {
    private final /* synthetic */ int perSecond;
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ int duration;
    private /* synthetic */ boolean executed;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ int initialSeconds;

    @Override
    public int getInitialSeconds() {
        return this.initialSeconds;
    }

    @Override
    public boolean executed() {
        return this.executed;
    }

    @Override
    public ArrowRain clone() {
        return new ArrowRain(this.plugin, this.isRepeat(), this.initialSeconds, this.perSecond, this.duration);
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIllIl;
            private static final /* synthetic */ String[] llIlIlI;

            private static String lIIlIIlIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIllIl[5]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIIIllIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean llIIlIlll(int n) {
                return n == 0;
            }

            public void run() {
                ArrowRain.this.setSeconds(ArrowRain.this.getSeconds() - lIIIllIl[0]);
                if (1.llIIlIllI(ArrowRain.this.getSeconds(), lIIIllIl[0])) {
                    if (1.llIIlIlll(ArrowRain.this.isRepeat() ? 1 : 0)) {
                        ArrowRain.this.cancel(arena);
                        ArrowRain.this.executed = 1.lIIIllIl[0];
                        "".length();
                    }
                    ArrowRain.this.setSeconds(ArrowRain.this.initialSeconds);
                    arena.getCached().forEach(player -> {
                        HData hData = ArrowRain.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = ArrowRain.this.plugin.getMessages(hData.getString(DataType.LANG));
                        ArrowRain.this.plugin.getNmsInterface().sendTitle((Player)player, ArrowRain.this.plugin.text((Player)player, hConfiguration.getString(llIlIlI[lIIIllIl[1]])), hConfiguration.getString(llIlIlI[lIIIllIl[0]]), lIIIllIl[1], lIIIllIl[2], lIIIllIl[3]);
                    });
                    new BukkitRunnable(){
                        /* synthetic */ int task;
                        private static final /* synthetic */ int[] lIIIlllIII;

                        static {
                            1.llIlIlIllll();
                        }
                        {
                            this.task = ArrowRain.this.duration;
                        }

                        private static boolean llIlIllIIII(int n) {
                            return n != 0;
                        }

                        public void run() {
                            if (!1.llIlIllIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) || 1.llIlIllIIIl(this.task, lIIIlllIII[0])) {
                                this.cancel();
                            }
                            Iterator<Player> iterator = arena.getPlayers().iterator();
                            while (1.llIlIllIIII(iterator.hasNext() ? 1 : 0)) {
                                Player player = iterator.next();
                                Location location = player.getLocation().clone();
                                int n = lIIIlllIII[1];
                                while (1.llIlIllIIIl(n, ArrowRain.this.perSecond)) {
                                    location.getWorld().spawnEntity(location.clone().add(ThreadLocalRandom.current().nextDouble(-3.0, 3.0), ThreadLocalRandom.current().nextDouble(10.0, 20.0), ThreadLocalRandom.current().nextDouble(-3.0, 3.0)), EntityType.ARROW);
                                    "".length();
                                    ++n;
                                    "".length();
                                    if ("   ".length() <= "   ".length()) continue;
                                    return;
                                }
                                "".length();
                                if (-(0xF7 ^ 0xBF ^ (0x71 ^ 0x3D)) <= 0) continue;
                                return;
                            }
                            this.task -= lIIIlllIII[0];
                        }

                        private static void llIlIlIllll() {
                            lIIIlllIII = new int[2];
                            1.lIIIlllIII[0] = " ".length();
                            1.lIIIlllIII[1] = (57 + 186 - 112 + 87 ^ 174 + 150 - 293 + 153) & (187 + 200 - 233 + 75 ^ 4 + 10 - -97 + 24 ^ -" ".length());
                        }

                        private static boolean llIlIllIIIl(int n, int n2) {
                            return n < n2;
                        }
                    }.runTaskTimer((Plugin)ArrowRain.this.plugin, 20L, 20L);
                    "".length();
                }
            }

            private static boolean llIIlIllI(int n, int n2) {
                return n < n2;
            }

            private static void lIIlIIllI() {
                llIlIlI = new String[lIIIllIl[4]];
                1.llIlIlI[1.lIIIllIl[1]] = 1.lIIlIIlIl("lOX6/86YtrIb9lXR5DaU3xqN7UvQnGoe", "zIyQw");
                1.llIlIlI[1.lIIIllIl[0]] = 1.lIIlIIlIl("X7gS6qZVvDLFKSp974A0gRcqFu73W7Q3QGd/5qcsWcM=", "zwthD");
            }

            private static void llIIlIlIl() {
                lIIIllIl = new int[6];
                1.lIIIllIl[0] = " ".length();
                1.lIIIllIl[1] = (0x7D ^ 9 ^ (0x9D ^ 0xBF)) & (0x59 ^ 0x2E ^ (0x89 ^ 0xA8) ^ -" ".length());
                1.lIIIllIl[2] = 18 + 121 - 44 + 70 ^ 113 + 17 - 112 + 123;
                1.lIIIllIl[3] = 20 + 96 - 19 + 87 ^ 155 + 83 - 209 + 143;
                1.lIIIllIl[4] = "  ".length();
                1.lIIIllIl[5] = 116 + 45 - 138 + 127 ^ 118 + 102 - 216 + 154;
            }

            static {
                1.llIIlIlIl();
                1.lIIlIIllI();
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
    }

    protected ArrowRain(HSkyWars hSkyWars, boolean bl, int n, int n2, int n3) {
        super(EventType.ARROWRAIN, bl, n);
        this.initialSeconds = n;
        this.perSecond = n2;
        this.duration = n3;
        this.plugin = hSkyWars;
    }

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }
}

