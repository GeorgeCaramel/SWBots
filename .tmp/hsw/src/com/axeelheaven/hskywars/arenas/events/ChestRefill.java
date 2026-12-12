/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.scheduler.BukkitTask
 */
package com.axeelheaven.hskywars.arenas.events;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.chests.ChestGame;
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
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class ChestRefill
extends MatchEvent
implements Cloneable {
    private /* synthetic */ BukkitTask bukkitTask;
    private final /* synthetic */ HSkyWars plugin;
    private /* synthetic */ boolean executed;
    private final /* synthetic */ int initialSeconds;

    @Override
    public ChestRefill clone() {
        return new ChestRefill(this.plugin, this.isRepeat(), this.initialSeconds);
    }

    protected ChestRefill(HSkyWars hSkyWars, boolean bl, int n) {
        super(EventType.REFILL, bl, n);
        this.initialSeconds = n;
        this.plugin = hSkyWars;
    }

    @Override
    public void cancel(Arena arena) {
        this.bukkitTask.cancel();
    }

    @Override
    public void execute(final Arena arena) {
        this.bukkitTask = new BukkitRunnable(){
            private static final /* synthetic */ String[] llIllIIlI;
            private static final /* synthetic */ int[] llIllIlII;

            private static void lIlIIIllIlI() {
                llIllIlII = new int[5];
                1.llIllIlII[0] = " ".length();
                1.llIllIlII[1] = (0x8E ^ 0x89) & ~(0x41 ^ 0x46);
                1.llIllIlII[2] = 0x7E ^ 0x56;
                1.llIllIlII[3] = 0x70 ^ 0x64;
                1.llIllIlII[4] = "  ".length();
            }

            static {
                1.lIlIIIllIlI();
                1.lIlIIIlIllI();
            }

            private static boolean lIlIIIllIll(int n, int n2) {
                return n < n2;
            }

            private static String lIlIIIlIlII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(llIllIlII[4], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lIlIIIlIllI() {
                llIllIIlI = new String[llIllIlII[4]];
                1.llIllIIlI[1.llIllIlII[1]] = 1.lIlIIIlIIll("ET4nAywWeSEKLww7P0E9DCM/Cg==", "eWSoI");
                1.llIllIIlI[1.llIllIlII[0]] = 1.lIlIIIlIlII("NYsQkayw34k5MzcgEc1U49px5yPDYPiH", "WPTXh");
            }

            private static boolean lIlIIIlllII(int n) {
                return n == 0;
            }

            private static String lIlIIIlIIll(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = llIllIlII[1];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = llIllIlII[1];
                while (1.lIlIIIllIll(n3, n2)) {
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

            public void run() {
                ChestRefill.this.setSeconds(ChestRefill.this.getSeconds() - llIllIlII[0]);
                arena.getArenaChests().values().forEach(ChestGame::update);
                if (1.lIlIIIllIll(ChestRefill.this.getSeconds(), llIllIlII[0])) {
                    if (1.lIlIIIlllII(ChestRefill.this.isRepeat() ? 1 : 0)) {
                        ChestRefill.this.cancel(arena);
                        ChestRefill.this.executed = 1.llIllIlII[0];
                        "".length();
                    }
                    ChestRefill.this.setSeconds(ChestRefill.this.initialSeconds);
                    arena.getArenaChests().values().forEach(chestGame -> {
                        chestGame.refill().update().open(llIllIlII[1]);
                        "".length();
                    });
                    arena.getCached().forEach(player -> {
                        HData hData = ChestRefill.this.plugin.getGameManager().getData((Player)player);
                        HConfiguration hConfiguration = ChestRefill.this.plugin.getMessages(hData.getString(DataType.LANG));
                        ChestRefill.this.plugin.getNmsInterface().sendTitle((Player)player, ChestRefill.this.plugin.text((Player)player, hConfiguration.getString(llIllIIlI[llIllIlII[1]])), hConfiguration.getString(llIllIIlI[llIllIlII[0]]), llIllIlII[1], llIllIlII[2], llIllIlII[3]);
                    });
                }
            }
        }.runTaskTimer((Plugin)this.plugin, 20L, 20L);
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

