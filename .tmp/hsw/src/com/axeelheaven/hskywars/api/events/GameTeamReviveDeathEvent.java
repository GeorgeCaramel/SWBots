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

import com.axeelheaven.hskywars.arenas.team.Team;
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

public class GameTeamReviveDeathEvent
extends Event
implements Cancellable {
    private static final /* synthetic */ HandlerList handlers;
    private final /* synthetic */ Team team;
    private final /* synthetic */ Type type;
    private final /* synthetic */ Player player;
    private /* synthetic */ boolean cancelled;
    private static final /* synthetic */ int[] lIlIIllI;

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public Player getPlayer() {
        return this.player;
    }

    public GameTeamReviveDeathEvent(Player player, Team team, Type type) {
        this.team = team;
        this.player = player;
        this.type = type;
        this.cancelled = lIlIIllI[0];
    }

    static {
        GameTeamReviveDeathEvent.lllIlIlII();
        handlers = new HandlerList();
    }

    private static void lllIlIlII() {
        lIlIIllI = new int[1];
        GameTeamReviveDeathEvent.lIlIIllI[0] = (29 + 15 - -21 + 112 ^ 61 + 99 - 138 + 116) & (0x28 ^ 0x51 ^ (8 ^ 0x4A) ^ -" ".length());
    }

    public Team getTeam() {
        return this.team;
    }

    public void setCancelled(boolean bl) {
        this.cancelled = bl;
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public Type getType() {
        return this.type;
    }

    public static final class Type
    extends Enum<Type> {
        public static final /* synthetic */ /* enum */ Type REVIVE;
        private static final /* synthetic */ Type[] $VALUES;
        private static final /* synthetic */ String[] llIIIIlIl;
        public static final /* synthetic */ /* enum */ Type TIME;
        private static final /* synthetic */ int[] llIIIIlll;
        public static final /* synthetic */ /* enum */ Type LOCATION;

        private static void lIIlIIlIIII() {
            llIIIIlIl = new String[llIIIIlll[3]];
            Type.llIIIIlIl[Type.llIIIIlll[0]] = Type.lIIlIIIlIIl("GwcBChseBww=", "WHBKO");
            Type.llIIIIlIl[Type.llIIIIlll[1]] = Type.lIIlIIIlIlI("g6znlOAdg+w=", "MFfKQ");
            Type.llIIIIlIl[Type.llIIIIlll[2]] = Type.lIIlIIIllII("PyS1Ht7FBxk=", "zehDT");
        }

        public static Type[] values() {
            return (Type[])$VALUES.clone();
        }

        static {
            Type.lIIlIIlIllI();
            Type.lIIlIIlIIII();
            LOCATION = new Type();
            REVIVE = new Type();
            TIME = new Type();
            Type[] typeArray = new Type[llIIIIlll[3]];
            typeArray[Type.llIIIIlll[0]] = LOCATION;
            typeArray[Type.llIIIIlll[1]] = REVIVE;
            typeArray[Type.llIIIIlll[2]] = TIME;
            $VALUES = typeArray;
        }

        private static void lIIlIIlIllI() {
            llIIIIlll = new int[5];
            Type.llIIIIlll[0] = (83 + 65 - 46 + 36 ^ 6 + 45 - 15 + 123) & (0xFF ^ 0x8D ^ (0xFE ^ 0x99) ^ -" ".length());
            Type.llIIIIlll[1] = " ".length();
            Type.llIIIIlll[2] = "  ".length();
            Type.llIIIIlll[3] = "   ".length();
            Type.llIIIIlll[4] = 0xE5 ^ 0x83 ^ (0xAB ^ 0xC5);
        }

        private static String lIIlIIIllII(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                Cipher cipher = Cipher.getInstance("Blowfish");
                cipher.init(llIIIIlll[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }

        private static String lIIlIIIlIIl(String string, String string2) {
            string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
            StringBuilder stringBuilder = new StringBuilder();
            char[] cArray = string2.toCharArray();
            int n = llIIIIlll[0];
            char[] cArray2 = string.toCharArray();
            int n2 = cArray2.length;
            int n3 = llIIIIlll[0];
            while (Type.lIIlIIlIlll(n3, n2)) {
                char c = cArray2[n3];
                stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                "".length();
                ++n;
                ++n3;
                "".length();
                if (-" ".length() <= 0) continue;
                return null;
            }
            return String.valueOf(stringBuilder);
        }

        private static boolean lIIlIIlIlll(int n, int n2) {
            return n < n2;
        }

        public static Type valueOf(String string) {
            return Enum.valueOf(Type.class, string);
        }

        private static String lIIlIIIlIlI(String string, String string2) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIIIIlll[4]), "DES");
                Cipher cipher = Cipher.getInstance("DES");
                cipher.init(llIIIIlll[2], secretKeySpec);
                return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return null;
            }
        }
    }
}

