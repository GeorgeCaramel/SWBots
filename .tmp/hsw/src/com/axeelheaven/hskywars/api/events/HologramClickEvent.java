/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.HandlerList
 */
package com.axeelheaven.hskywars.api.events;

import com.axeelheaven.hskywars.custom.hologram.Hologram;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class HologramClickEvent
extends Event
implements Cancellable {
    private final /* synthetic */ Click click;
    private static final /* synthetic */ int[] llIIIl;
    private /* synthetic */ boolean cancelled;
    private final /* synthetic */ Player player;
    private final /* synthetic */ Hologram hologramInterface;
    private static final /* synthetic */ HandlerList handlers;

    public HologramClickEvent(Hologram hologram, Player player, Click click) {
        this.cancelled = llIIIl[0];
        this.player = player;
        this.hologramInterface = hologram;
        this.click = click;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Player getPlayer() {
        return this.player;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    static {
        HologramClickEvent.lllllIl();
        handlers = new HandlerList();
    }

    private static void lllllIl() {
        llIIIl = new int[1];
        HologramClickEvent.llIIIl[0] = (0x65 ^ 0x57 ^ (0xDA ^ 0xA0)) & (140 + 16 - 130 + 116 ^ 159 + 70 - 160 + 129 ^ -" ".length());
    }

    public Hologram getHologramInterface() {
        return this.hologramInterface;
    }

    public Click getClick() {
        return this.click;
    }

    public static final class Click
    extends Enum<Click> {
        public static final /* synthetic */ /* enum */ Click LEFT;
        public static final /* synthetic */ /* enum */ Click RIGHT;
        private static final /* synthetic */ int[] lIIlIlIIl;
        private static final /* synthetic */ Click[] $VALUES;
        private static final /* synthetic */ String[] lIIlIIlll;

        public static Click[] values() {
            return (Click[])$VALUES.clone();
        }

        private static void llIIllIIIl() {
            lIIlIlIIl = new int[4];
            Click.lIIlIlIIl[0] = (0xFB ^ 0x91 ^ (0xD5 ^ 0x8C)) & (111 + 51 - 22 + 18 ^ 150 + 161 - 298 + 160 ^ -" ".length());
            Click.lIIlIlIIl[1] = " ".length();
            Click.lIIlIlIIl[2] = "  ".length();
            Click.lIIlIlIIl[3] = 0x24 ^ 0x2C;
        }

        static {
            Click.llIIllIIIl();
            Click.llIIlIlIlI();
            RIGHT = new Click();
            LEFT = new Click();
            Click[] clickArray = new Click[lIIlIlIIl[2]];
            clickArray[Click.lIIlIlIIl[0]] = RIGHT;
            clickArray[Click.lIIlIlIIl[1]] = LEFT;
            $VALUES = clickArray;
        }

        private static String llIIlIlIII(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIlIlIIl[3]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(lIIlIlIIl[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static void llIIlIlIlI() {
            lIIlIIlll = new String[lIIlIlIIl[2]];
            Click.lIIlIIlll[Click.lIIlIlIIl[0]] = Click.llIIlIlIII("lR7cKX/7+Js=", "pKZqv");
            Click.lIIlIIlll[Click.lIIlIlIIl[1]] = Click.llIIlIlIII("k464Tmw7HjE=", "qOSGE");
        }

        public static Click valueOf(String string) {
            return Enum.valueOf(Click.class, string);
        }
    }
}

