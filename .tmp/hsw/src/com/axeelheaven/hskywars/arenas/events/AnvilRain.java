/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.FallingBlock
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
import com.axeelheaven.hskywars.util.xseries.XMaterial;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.concurrent.ThreadLocalRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.Location;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class AnvilRain
extends MatchEvent
implements Cloneable {
    private /* synthetic */ boolean executed;
    private final /* synthetic */ int duration;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ int initialSeconds;
    private final /* synthetic */ int perSecond;

    protected AnvilRain(HSkyWars hSkyWars, boolean bl, int n, int n2, int n3) {
        super(EventType.ANVILRAIN, bl, n);
        this.initialSeconds = n;
        this.perSecond = n2;
        this.duration = n3;
        this.plugin = hSkyWars;
    }

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ int[] lllllIIl;
            private static final /* synthetic */ String[] llllIlll;

            private static String lIlIlIIIll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(lllllIIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lIlIlIlIII() {
                llllIlll = new String[lllllIIl[4]];
                1.llllIlll[1.lllllIIl[1]] = 1.lIlIlIIIll("v6ftGlg98K5AaeTX4m2NBgidJDh/Qxlu", "moTMl");
                1.llllIlll[1.lllllIIl[0]] = 1.lIlIlIIlIl("oL2NGf6jjwxbUrzeRKjHTYUwcGVZe0GFP8z3OKMdIvQ=", "GERnW");
            }

            private static void lIlIlIlIIl() {
                lllllIIl = new int[6];
                1.lllllIIl[0] = " ".length();
                1.lllllIIl[1] = (0x6F ^ 0x63) & ~(0x5A ^ 0x56);
                1.lllllIIl[2] = 0xA7 ^ 0x8F;
                1.lllllIIl[3] = 99 + 139 - 154 + 73 ^ 35 + 23 - -60 + 19;
                1.lllllIIl[4] = "  ".length();
                1.lllllIIl[5] = 0x99 ^ 0x91;
            }

            static {
                1.lIlIlIlIIl();
                1.lIlIlIlIII();
            }

            private static boolean lIlIlIlIlI(int n, int n2) {
                return n < n2;
            }

            public void run() {
                AnvilRain.this.setSeconds(AnvilRain.this.getSeconds() - lllllIIl[0]);
                if (1.lIlIlIlIlI(AnvilRain.this.getSeconds(), lllllIIl[0])) {
                    if (1.lIlIlIlIll(AnvilRain.this.isRepeat() ? 1 : 0)) {
                        AnvilRain.this.cancel(arena);
                        AnvilRain.this.executed = 1.lllllIIl[0];
                        "".length();
                    }
                    AnvilRain.this.setSeconds(AnvilRain.this.initialSeconds);
                    arena.getCached().forEach(player -> {
                        HData hData = AnvilRain.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = AnvilRain.this.plugin.getMessages(hData.getString(DataType.LANG));
                        AnvilRain.this.plugin.getNmsInterface().sendTitle((Player)player, AnvilRain.this.plugin.text((Player)player, hConfiguration.getString(llllIlll[lllllIIl[1]])), hConfiguration.getString(llllIlll[lllllIIl[0]]), lllllIIl[1], lllllIIl[2], lllllIIl[3]);
                    });
                    new BukkitRunnable(){
                        /* synthetic */ int task;
                        private static final /* synthetic */ int[] lIIIlllllI;

                        public void run() {
                            if (!1.llIlIllllII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) || 1.llIlIllllIl(this.task, lIIIlllllI[0])) {
                                this.cancel();
                            }
                            Iterator<Player> iterator = arena.getPlayers().iterator();
                            while (1.llIlIllllII(iterator.hasNext() ? 1 : 0)) {
                                Player player = iterator.next();
                                Location location = player.getLocation().clone();
                                int n = lIIIlllllI[1];
                                while (1.llIlIllllIl(n, AnvilRain.this.perSecond)) {
                                    FallingBlock fallingBlock = location.getWorld().spawnFallingBlock(location.clone().add(ThreadLocalRandom.current().nextDouble(-3.0, 3.0), ThreadLocalRandom.current().nextDouble(10.0, 20.0), ThreadLocalRandom.current().nextDouble(-3.0, 3.0)), XMaterial.ANVIL.parseMaterial(), lIIIlllllI[1]);
                                    fallingBlock.setDropItem(lIIIlllllI[1]);
                                    ++n;
                                    "".length();
                                    if (-" ".length() == -" ".length()) continue;
                                    return;
                                }
                                "".length();
                                if (-(0x62 ^ 0x66) < 0) continue;
                                return;
                            }
                            this.task -= lIIIlllllI[0];
                        }

                        private static void llIlIlllIll() {
                            lIIIlllllI = new int[2];
                            1.lIIIlllllI[0] = " ".length();
                            1.lIIIlllllI[1] = " ".length() & ~" ".length();
                        }
                        {
                            this.task = AnvilRain.this.duration;
                        }

                        private static boolean llIlIllllIl(int n, int n2) {
                            return n < n2;
                        }

                        private static boolean llIlIllllII(int n) {
                            return n != 0;
                        }

                        static {
                            1.llIlIlllIll();
                        }
                    }.runTaskTimer((Plugin)AnvilRain.this.plugin, 20L, 20L);
                    "".length();
                }
            }

            private static String lIlIlIIlIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllllIIl[5]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lllllIIl[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean lIlIlIlIll(int n) {
                return n == 0;
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
    }

    @Override
    public int getInitialSeconds() {
        return this.initialSeconds;
    }

    @Override
    public AnvilRain clone() {
        return new AnvilRain(this.plugin, this.isRepeat(), this.initialSeconds, this.perSecond, this.duration);
    }

    @Override
    public boolean executed() {
        return this.executed;
    }
}

