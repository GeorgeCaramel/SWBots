/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  net.minecraft.server.v1_11_R1.DataWatcherObject
 *  net.minecraft.server.v1_11_R1.DataWatcherRegistry
 *  net.minecraft.server.v1_11_R1.EntityInsentient
 *  net.minecraft.server.v1_11_R1.EntityLiving
 *  net.minecraft.server.v1_11_R1.EnumParticle
 *  net.minecraft.server.v1_11_R1.IChatBaseComponent
 *  net.minecraft.server.v1_11_R1.IChatBaseComponent$ChatSerializer
 *  net.minecraft.server.v1_11_R1.Packet
 *  net.minecraft.server.v1_11_R1.PacketPlayOutChat
 *  net.minecraft.server.v1_11_R1.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_11_R1.PacketPlayOutTitle
 *  net.minecraft.server.v1_11_R1.PacketPlayOutTitle$EnumTitleAction
 *  net.minecraft.server.v1_11_R1.PacketPlayOutWorldParticles
 *  net.minecraft.server.v1_11_R1.PlayerConnection
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.craftbukkit.v1_11_R1.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_11_R1.entity.CraftPlayer
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.entity.PlayerDeathEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginManager
 */
package com.axeelheaven.hskywars.nms.versions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.api.events.HologramClickEvent;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import com.axeelheaven.hskywars.nms.NMSInterface;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.server.v1_11_R1.DataWatcherObject;
import net.minecraft.server.v1_11_R1.DataWatcherRegistry;
import net.minecraft.server.v1_11_R1.EntityInsentient;
import net.minecraft.server.v1_11_R1.EntityLiving;
import net.minecraft.server.v1_11_R1.EnumParticle;
import net.minecraft.server.v1_11_R1.IChatBaseComponent;
import net.minecraft.server.v1_11_R1.Packet;
import net.minecraft.server.v1_11_R1.PacketPlayOutChat;
import net.minecraft.server.v1_11_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_11_R1.PacketPlayOutTitle;
import net.minecraft.server.v1_11_R1.PacketPlayOutWorldParticles;
import net.minecraft.server.v1_11_R1.PlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_11_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_11_R1.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class V1_11_R1
implements NMSInterface {
    private static final /* synthetic */ String[] lllIllIII;
    private /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lllIlllII;
    private /* synthetic */ List<Player> injected;

    @Override
    public void sendTitle(Player player, String string, String string2, int n, int n2, int n3) {
        PacketPlayOutTitle packetPlayOutTitle;
        IChatBaseComponent iChatBaseComponent;
        PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().playerConnection;
        PacketPlayOutTitle packetPlayOutTitle2 = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TIMES, null, n, n2, n3);
        playerConnection.sendPacket((Packet)packetPlayOutTitle2);
        if (V1_11_R1.lIlllIIllII(string2)) {
            string2 = ChatColor.translateAlternateColorCodes((char)lllIlllII[1], (String)string2);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllIllIII[lllIlllII[3]]).append(string2).append(lllIllIII[lllIlllII[4]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
        if (V1_11_R1.lIlllIIllII(string)) {
            string = ChatColor.translateAlternateColorCodes((char)lllIlllII[1], (String)string);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllIllIII[lllIlllII[5]]).append(string).append(lllIllIII[lllIlllII[6]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
    }

    @Override
    public boolean isParticle(String string) {
        try {
            EnumParticle enumParticle = EnumParticle.valueOf((String)string.toUpperCase());
            return lllIlllII[2];
        }
        catch (Exception exception) {
            return lllIlllII[0];
        }
    }

    @Override
    public void destroyEntity(Entity entity) {
        int[] nArray = new int[lllIlllII[2]];
        nArray[V1_11_R1.lllIlllII[0]] = entity.getEntityId();
        PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
        entity.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy));
    }

    private static String lIllIllIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIlllII[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIlllII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIlllIIlllI(int n) {
        return n != 0;
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n, double d) {
        if (V1_11_R1.lIlllIIllIl(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        Collection collection = location.getWorld().getNearbyEntities(location, d, d, d);
        int[] nArray = new int[lllIlllII[2]];
        nArray[V1_11_R1.lllIlllII[0]] = lllIlllII[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIlllII[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        collection.forEach(entity -> {
            if (V1_11_R1.lIlllIIlllI(entity instanceof Player)) {
                ((CraftPlayer)entity).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
            }
        });
    }

    @Override
    public void removeArrows(Player player) {
        ((CraftPlayer)player).getHandle().getDataWatcher().set(new DataWatcherObject(lllIlllII[7], DataWatcherRegistry.b), (Object)lllIlllII[0]);
    }

    private static boolean lIlllIIllll(Object object) {
        return object == null;
    }

    @Override
    public void removePacket(Player player) {
        if (V1_11_R1.lIlllIIllIl(this.injected.contains(player) ? 1 : 0)) {
            return;
        }
        Channel channel = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel;
        channel.eventLoop().submit(() -> channel.pipeline().remove(player.getName()));
        "".length();
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_11_R1.lIlllIIllIl(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lllIlllII[2]];
        nArray[V1_11_R1.lllIlllII[0]] = lllIlllII[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIlllII[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        location.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles));
    }

    @Override
    public void load(HSkyWars hSkyWars) {
        this.injected = new ArrayList<Player>();
        this.plugin = hSkyWars;
    }

    @Override
    public void openChest(Location location, boolean bl) {
        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (V1_11_R1.lIlllIIlllI(iterator.hasNext() ? 1 : 0)) {
            int n;
            Player player = (Player)iterator.next();
            byte by = lllIlllII[2];
            if (V1_11_R1.lIlllIIlllI(bl ? 1 : 0)) {
                n = lllIlllII[2];
                "".length();
                if (-"   ".length() > 0) {
                    return;
                }
            } else {
                n = lllIlllII[0];
            }
            player.playNote(location, by, (byte)n);
            "".length();
            if ("  ".length() < (0x99 ^ 0x9D)) continue;
            return;
        }
    }

    @Override
    public Entity getEntityName(PlayerDeathEvent playerDeathEvent) {
        CraftEntity craftEntity;
        EntityLiving entityLiving = ((CraftPlayer)playerDeathEvent.getEntity()).getHandle().getLastDamager();
        if (V1_11_R1.lIlllIIllll(entityLiving)) {
            craftEntity = null;
            "".length();
            if (-(39 + 91 - 97 + 94 ^ (0x58 ^ 0x23)) > 0) {
                return null;
            }
        } else {
            craftEntity = entityLiving.getBukkitEntity();
        }
        return craftEntity;
    }

    private static void lIllIllIlIl() {
        lllIllIII = new String[lllIlllII[7]];
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[0]] = V1_11_R1.lIllIllIIII("+UW1NLmkbOFV3jsSRUsEEA==", "HNUVH");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[2]] = V1_11_R1.lIllIllIIIl("Syc=", "iZzwr");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[3]] = V1_11_R1.lIllIllIIII("01FOmlFLgIiplrpCkMkaQQ==", "BpXIG");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[4]] = V1_11_R1.lIllIllIIlI("sgL6QyndgPE=", "WPcEv");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[5]] = V1_11_R1.lIllIllIIlI("6zUY5I1Nu6gJEMYTKF+spg==", "mTbla");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[6]] = V1_11_R1.lIllIllIIII("irBnkPjl5r4=", "VRRAQ");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[8]] = V1_11_R1.lIllIllIIIl("Fy8gIg8TESsoBAMiJjs=", "gNCIj");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[9]] = V1_11_R1.lIllIllIIlI("dLqsB1KNzio=", "sYokf");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[10]] = V1_11_R1.lIllIllIIIl("FyA7BwYY", "vCOni");
        V1_11_R1.lllIllIII[V1_11_R1.lllIlllII[11]] = V1_11_R1.lIllIllIIlI("d/D8AmaivZs=", "WhiAR");
    }

    private static boolean lIlllIIllIl(int n) {
        return n == 0;
    }

    private static boolean lIlllIlIIll(int n, int n2) {
        return n < n2;
    }

    private static void lIlllIIlIll() {
        lllIlllII = new int[12];
        V1_11_R1.lllIlllII[0] = (0x7D ^ 0x27) & ~(0xE2 ^ 0xB8);
        V1_11_R1.lllIlllII[1] = 0x50 ^ 0x40 ^ (0x22 ^ 0x14);
        V1_11_R1.lllIlllII[2] = " ".length();
        V1_11_R1.lllIlllII[3] = "  ".length();
        V1_11_R1.lllIlllII[4] = "   ".length();
        V1_11_R1.lllIlllII[5] = 0x27 ^ 0x23;
        V1_11_R1.lllIlllII[6] = 0xE6 ^ 0xB4 ^ (0x6E ^ 0x39);
        V1_11_R1.lllIlllII[7] = 0x74 ^ 0x12 ^ (0x2E ^ 0x42);
        V1_11_R1.lllIlllII[8] = 0x4D ^ 0x31 ^ (0x2B ^ 0x51);
        V1_11_R1.lllIlllII[9] = 0x15 ^ 0x12;
        V1_11_R1.lllIlllII[10] = 0x16 ^ 0x1E;
        V1_11_R1.lllIlllII[11] = 66 + 135 - 117 + 79 ^ 13 + 106 - 24 + 75;
    }

    private void sendPacket(Player player, Packet<?> packet) {
        int n = Integer.parseInt(this.getValue(packet, lllIllIII[lllIlllII[9]]).toString());
        String string = this.getValue(packet, lllIllIII[lllIlllII[10]]).toString();
        Iterator<Hologram> iterator = this.plugin.getHologramManager().getHolograms().values().iterator();
        while (V1_11_R1.lIlllIIlllI(iterator.hasNext() ? 1 : 0)) {
            Hologram hologram = iterator.next();
            if (V1_11_R1.lIlllIIlllI(hologram.getIDS().get(player).contains(n) ? 1 : 0)) {
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
                    HologramClickEvent.Click click;
                    PluginManager pluginManager = this.plugin.getServer().getPluginManager();
                    if (V1_11_R1.lIlllIIlllI(string.equals(lllIllIII[lllIlllII[11]]) ? 1 : 0)) {
                        click = HologramClickEvent.Click.LEFT;
                        "".length();
                        if (((149 + 207 - 257 + 137 ^ 42 + 65 - 3 + 60) & (0xC6 ^ 0xB7 ^ (9 ^ 0x30) ^ -" ".length())) != 0) {
                            return;
                        }
                    } else {
                        click = HologramClickEvent.Click.RIGHT;
                    }
                    pluginManager.callEvent((Event)new HologramClickEvent(hologram, player, click));
                });
                "".length();
                "".length();
                if (((0x51 ^ 0x73) & ~(0x3B ^ 0x19)) >= -" ".length()) break;
                return;
            }
            "".length();
            if ("  ".length() >= "  ".length()) continue;
            return;
        }
    }

    @Override
    public void followPlayer(Player player, Entity entity, double d) {
        ((EntityInsentient)((CraftEntity)entity).getHandle()).getNavigation().a(player.getLocation().getX(), player.getLocation().getY(), player.getLocation().getZ(), d);
        "".length();
    }

    @Override
    public boolean isSound(String string) {
        try {
            Sound sound = Sound.valueOf((String)string.toUpperCase());
            return lllIlllII[2];
        }
        catch (Exception exception) {
            return lllIlllII[0];
        }
    }

    @Override
    public void displayParticle(Player player, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_11_R1.lIlllIIllIl(player.getLocation().getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lllIlllII[2]];
        nArray[V1_11_R1.lllIlllII[0]] = lllIlllII[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIlllII[0], (float)player.getLocation().getX(), (float)player.getLocation().getY(), (float)player.getLocation().getZ(), f, f2, f3, f4, n, nArray);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
    }

    static {
        V1_11_R1.lIlllIIlIll();
        V1_11_R1.lIllIllIlIl();
    }

    private static String lIllIllIIIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIlllII[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIlllII[0];
        while (V1_11_R1.lIlllIlIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() != 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private Object getValue(Object object, String string) {
        Object object2 = null;
        try {
            Field field = object.getClass().getDeclaredField(string);
            field.setAccessible(lllIlllII[2]);
            object2 = field.get(object);
            field.setAccessible(lllIlllII[0]);
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (-" ".length() > -" ".length()) {
            return null;
        }
        return object2;
    }

    @Override
    public void moveDragon(Entity entity, double d, double d2, double d3, float f, float f2) {
        ((CraftEntity)entity).getHandle().setPositionRotation(d, d2, d3, f2, f);
    }

    private static String lIllIllIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIlllII[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public void sendActionBar(Player player, String string) {
        IChatBaseComponent iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllIllIII[lllIlllII[0]]).append(ChatColor.translateAlternateColorCodes((char)lllIlllII[1], (String)string)).append(lllIllIII[lllIlllII[2]])));
        PacketPlayOutChat packetPlayOutChat = new PacketPlayOutChat(iChatBaseComponent, lllIlllII[3]);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutChat);
    }

    @Override
    public void readPacket(final Player player) {
        ChannelDuplexHandler channelDuplexHandler = new ChannelDuplexHandler(){
            private static final /* synthetic */ String[] llIlIIllI;
            private static final /* synthetic */ int[] llIlIIlll;

            public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
                if (1.lIIlllIlIll(object.getClass().getSimpleName().equals(llIlIIllI[llIlIIlll[0]]) ? 1 : 0)) {
                    V1_11_R1.this.sendPacket(player, (Packet)object);
                }
                super.channelRead(channelHandlerContext, object);
            }

            private static String lIIlllIlIII(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), llIlIIlll[2]), "DES");
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(llIlIIlll[3], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static void lIIlllIlIlI() {
                llIlIIlll = new int[4];
                1.llIlIIlll[0] = (0x5A ^ 0x5D) & ~(0xF ^ 8);
                1.llIlIIlll[1] = " ".length();
                1.llIlIIlll[2] = 0x34 ^ 0x3C;
                1.llIlIIlll[3] = "  ".length();
            }

            private static boolean lIIlllIlIll(int n) {
                return n != 0;
            }

            private static void lIIlllIlIIl() {
                llIlIIllI = new String[llIlIIlll[1]];
                1.llIlIIllI[1.llIlIIlll[0]] = 1.lIIlllIlIII("MfeDE9krjkA2TFCGVga+GUAjvSXV2X6X", "lUyhd");
            }

            static {
                1.lIIlllIlIlI();
                1.lIIlllIlIIl();
            }
        };
        ChannelPipeline channelPipeline = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel.pipeline();
        channelPipeline.addBefore(lllIllIII[lllIlllII[8]], player.getName(), (ChannelHandler)channelDuplexHandler);
        "".length();
        this.injected.add(player);
        "".length();
    }

    private static boolean lIlllIIllII(Object object) {
        return object != null;
    }
}

