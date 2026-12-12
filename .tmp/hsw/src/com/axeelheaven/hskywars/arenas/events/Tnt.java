/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.TNTPrimed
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
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class Tnt
extends MatchEvent
implements Cloneable {
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ int duration;
    private final /* synthetic */ int perSecond;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ boolean executed;
    private final /* synthetic */ int initialSeconds;

    @Override
    public Tnt clone() {
        return new Tnt(this.plugin, this.isRepeat(), this.initialSeconds, this.perSecond, this.duration);
    }

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }

    protected Tnt(HSkyWars hSkyWars, boolean bl, int n, int n2, int n3) {
        super(EventType.TNT, bl, n);
        this.initialSeconds = n;
        this.perSecond = n2;
        this.duration = n3;
        this.plugin = hSkyWars;
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ int[] lIIIIlIlI;
            private static final /* synthetic */ String[] lIllIIlI;

            private static void lIlllIIIIl() {
                lIIIIlIlI = new int[6];
                1.lIIIIlIlI[0] = " ".length();
                1.lIIIIlIlI[1] = (0x46 ^ 9) & ~(0x6B ^ 0x24);
                1.lIIIIlIlI[2] = 3 ^ 0x2B;
                1.lIIIIlIlI[3] = 0xE ^ 0x6F ^ (0x3D ^ 0x48);
                1.lIIIIlIlI[4] = "  ".length();
                1.lIIIIlIlI[5] = 0x42 ^ 6 ^ (0xC2 ^ 0x8E);
            }

            static {
                1.lIlllIIIIl();
                1.llllIlIll();
            }

            private static void llllIlIll() {
                lIllIIlI = new String[lIIIIlIlI[4]];
                1.lIllIIlI[1.lIIIIlIlI[1]] = 1.llllIlIII("HjAYJw0ZdxglHEQtBT8EDw==", "jYlKh");
                1.lIllIIlI[1.lIIIIlIlI[0]] = 1.llllIlIIl("Kzyee2bAlqaUa3UsPmHwG6l5igkv8Aaz", "wevjN");
            }

            private static boolean lIlllIIIlI(int n, int n2) {
                return n < n2;
            }

            private static String llllIlIIl(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlIlI[5]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(lIIIIlIlI[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static String llllIlIII(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIIIlIlI[1];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIIIlIlI[1];
                while (1.lIlllIIIlI(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if ((0x91 ^ 0xBC ^ (0x24 ^ 0xC)) != 0) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }

            public void run() {
                Tnt.this.setSeconds(Tnt.this.getSeconds() - lIIIIlIlI[0]);
                if (1.lIlllIIIlI(Tnt.this.getSeconds(), lIIIIlIlI[0])) {
                    if (1.lIlllIIlII(Tnt.this.isRepeat() ? 1 : 0)) {
                        Tnt.this.cancel(arena);
                        Tnt.this.executed = 1.lIIIIlIlI[0];
                        "".length();
                    }
                    Tnt.this.setSeconds(Tnt.this.initialSeconds);
                    arena.getCached().forEach(player -> {
                        HData hData = Tnt.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = Tnt.this.plugin.getMessages(hData.getString(DataType.LANG));
                        Tnt.this.plugin.getNmsInterface().sendTitle((Player)player, Tnt.this.plugin.text((Player)player, hConfiguration.getString(lIllIIlI[lIIIIlIlI[1]])), hConfiguration.getString(lIllIIlI[lIIIIlIlI[0]]), lIIIIlIlI[1], lIIIIlIlI[2], lIIIIlIlI[3]);
                    });
                    new BukkitRunnable(){
                        private static final /* synthetic */ int[] lIIlIIllIl;
                        /* synthetic */ int task;

                        public void run() {
                            if (!1.llIllIlllII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) || 1.llIllIlllIl(this.task, lIIlIIllIl[0])) {
                                this.cancel();
                            }
                            Iterator<Player> iterator = arena.getPlayers().iterator();
                            while (1.llIllIlllII(iterator.hasNext() ? 1 : 0)) {
                                Player player = iterator.next();
                                Location location = player.getLocation().clone();
                                int n = lIIlIIllIl[1];
                                while (1.llIllIlllIl(n, Tnt.this.perSecond)) {
                                    TNTPrimed tNTPrimed = (TNTPrimed)location.getWorld().spawn(location.clone().add(ThreadLocalRandom.current().nextDouble(-2.0, 2.0), ThreadLocalRandom.current().nextDouble(10.0, 20.0), ThreadLocalRandom.current().nextDouble(-2.0, 2.0)), TNTPrimed.class);
                                    tNTPrimed.setFuseTicks(lIIlIIllIl[2]);
                                    ++n;
                                    "".length();
                                    if (-"   ".length() < 0) continue;
                                    return;
                                }
                                "".length();
                                if (null == null) continue;
                                return;
                            }
                            this.task -= lIIlIIllIl[0];
                        }

                        private static boolean llIllIlllII(int n) {
                            return n != 0;
                        }

                        private static boolean llIllIlllIl(int n, int n2) {
                            return n < n2;
                        }

                        private static void llIllIllIIl() {
                            lIIlIIllIl = new int[3];
                            1.lIIlIIllIl[0] = " ".length();
                            1.lIIlIIllIl[1] = (0x17 ^ 0x26 ^ (0x14 ^ 0x23)) & (0x10 ^ 0x62 ^ (0xC ^ 0x78) ^ -" ".length());
                            1.lIIlIIllIl[2] = 0x99 ^ 0xAB;
                        }
                        {
                            this.task = Tnt.this.duration;
                        }

                        static {
                            1.llIllIllIIl();
                        }
                    }.runTaskTimer((Plugin)Tnt.this.plugin, 20L, 20L);
                    "".length();
                }
            }

            private static boolean lIlllIIlII(int n) {
                return n == 0;
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
    }

    @Override
    public boolean executed() {
        return this.executed;
    }

    @Override
    public int getInitialSeconds() {
        return this.initialSeconds;
    }
}

