/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  net.minecraft.server.v1_10_R1.DataWatcherObject
 *  net.minecraft.server.v1_10_R1.DataWatcherRegistry
 *  net.minecraft.server.v1_10_R1.EntityInsentient
 *  net.minecraft.server.v1_10_R1.EntityLiving
 *  net.minecraft.server.v1_10_R1.EnumParticle
 *  net.minecraft.server.v1_10_R1.IChatBaseComponent
 *  net.minecraft.server.v1_10_R1.IChatBaseComponent$ChatSerializer
 *  net.minecraft.server.v1_10_R1.Packet
 *  net.minecraft.server.v1_10_R1.PacketPlayOutChat
 *  net.minecraft.server.v1_10_R1.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_10_R1.PacketPlayOutTitle
 *  net.minecraft.server.v1_10_R1.PacketPlayOutTitle$EnumTitleAction
 *  net.minecraft.server.v1_10_R1.PacketPlayOutWorldParticles
 *  net.minecraft.server.v1_10_R1.PlayerConnection
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.craftbukkit.v1_10_R1.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_10_R1.entity.CraftPlayer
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
import net.minecraft.server.v1_10_R1.DataWatcherObject;
import net.minecraft.server.v1_10_R1.DataWatcherRegistry;
import net.minecraft.server.v1_10_R1.EntityInsentient;
import net.minecraft.server.v1_10_R1.EntityLiving;
import net.minecraft.server.v1_10_R1.EnumParticle;
import net.minecraft.server.v1_10_R1.IChatBaseComponent;
import net.minecraft.server.v1_10_R1.Packet;
import net.minecraft.server.v1_10_R1.PacketPlayOutChat;
import net.minecraft.server.v1_10_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_10_R1.PacketPlayOutTitle;
import net.minecraft.server.v1_10_R1.PacketPlayOutWorldParticles;
import net.minecraft.server.v1_10_R1.PlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_10_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_10_R1.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class V1_10_R1
implements NMSInterface {
    private /* synthetic */ HSkyWars plugin;
    private /* synthetic */ List<Player> injected;
    private static final /* synthetic */ String[] llIllI;
    private static final /* synthetic */ int[] lllIll;

    static {
        V1_10_R1.lIIIllIl();
        V1_10_R1.lIIIIlll();
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_10_R1.lIIIllll(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lllIll[2]];
        nArray[V1_10_R1.lllIll[0]] = lllIll[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIll[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        location.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles));
    }

    private Object getValue(Object object, String string) {
        Object object2 = null;
        try {
            Field field = object.getClass().getDeclaredField(string);
            field.setAccessible(lllIll[2]);
            object2 = field.get(object);
            field.setAccessible(lllIll[0]);
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if ("   ".length() < "   ".length()) {
            return null;
        }
        return object2;
    }

    private static boolean lIIlIIll(int n, int n2) {
        return n < n2;
    }

    @Override
    public void removePacket(Player player) {
        if (V1_10_R1.lIIIllll(this.injected.contains(player) ? 1 : 0)) {
            return;
        }
        Channel channel = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel;
        channel.eventLoop().submit(() -> channel.pipeline().remove(player.getName()));
        "".length();
    }

    private static boolean lIIIllll(int n) {
        return n == 0;
    }

    @Override
    public void followPlayer(Player player, Entity entity, double d) {
        ((EntityInsentient)((CraftEntity)entity).getHandle()).getNavigation().a(player.getLocation().getX(), player.getLocation().getY(), player.getLocation().getZ(), d);
        "".length();
    }

    @Override
    public void sendTitle(Player player, String string, String string2, int n, int n2, int n3) {
        PacketPlayOutTitle packetPlayOutTitle;
        IChatBaseComponent iChatBaseComponent;
        PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().playerConnection;
        PacketPlayOutTitle packetPlayOutTitle2 = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TIMES, null, n, n2, n3);
        playerConnection.sendPacket((Packet)packetPlayOutTitle2);
        if (V1_10_R1.lIIIlllI(string2)) {
            string2 = ChatColor.translateAlternateColorCodes((char)lllIll[1], (String)string2);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(llIllI[lllIll[3]]).append(string2).append(llIllI[lllIll[4]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
        if (V1_10_R1.lIIIlllI(string)) {
            string = ChatColor.translateAlternateColorCodes((char)lllIll[1], (String)string);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(llIllI[lllIll[5]]).append(string).append(llIllI[lllIll[6]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
    }

    private static String lIIIIlII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean isSound(String string) {
        try {
            Sound sound = Sound.valueOf((String)string.toUpperCase());
            return lllIll[2];
        }
        catch (Exception exception) {
            return lllIll[0];
        }
    }

    private void sendPacket(Player player, Packet<?> packet) {
        int n = Integer.parseInt(this.getValue(packet, llIllI[lllIll[9]]).toString());
        String string = this.getValue(packet, llIllI[lllIll[10]]).toString();
        Iterator<Hologram> iterator = this.plugin.getHologramManager().getHolograms().values().iterator();
        while (V1_10_R1.lIIlIIIl(iterator.hasNext() ? 1 : 0)) {
            Hologram hologram = iterator.next();
            if (V1_10_R1.lIIlIIIl(hologram.getIDS().get(player).contains(n) ? 1 : 0)) {
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
                    HologramClickEvent.Click click;
                    PluginManager pluginManager = this.plugin.getServer().getPluginManager();
                    if (V1_10_R1.lIIlIIIl(string.equals(llIllI[lllIll[11]]) ? 1 : 0)) {
                        click = HologramClickEvent.Click.LEFT;
                        "".length();
                        if (" ".length() >= "   ".length()) {
                            return;
                        }
                    } else {
                        click = HologramClickEvent.Click.RIGHT;
                    }
                    pluginManager.callEvent((Event)new HologramClickEvent(hologram, player, click));
                });
                "".length();
                "".length();
                if (" ".length() != "  ".length()) break;
                return;
            }
            "".length();
            if (null == null) continue;
            return;
        }
    }

    private static boolean lIIIlllI(Object object) {
        return object != null;
    }

    @Override
    public void removeArrows(Player player) {
        ((CraftPlayer)player).getHandle().getDataWatcher().set(new DataWatcherObject(lllIll[7], DataWatcherRegistry.b), (Object)lllIll[0]);
    }

    private static boolean lIIlIIlI(Object object) {
        return object == null;
    }

    @Override
    public void destroyEntity(Entity entity) {
        int[] nArray = new int[lllIll[2]];
        nArray[V1_10_R1.lllIll[0]] = entity.getEntityId();
        PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
        entity.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy));
    }

    @Override
    public void load(HSkyWars hSkyWars) {
        this.injected = new ArrayList<Player>();
        this.plugin = hSkyWars;
    }

    private static void lIIIIlll() {
        llIllI = new String[lllIll[7]];
        V1_10_R1.llIllI[V1_10_R1.lllIll[0]] = V1_10_R1.lIIIIIlI("Y8mX+TnFueaYx6NGbR+rUg==", "JGQQr");
        V1_10_R1.llIllI[V1_10_R1.lllIll[2]] = V1_10_R1.lIIIIIll("QS4=", "cSkgg");
        V1_10_R1.llIllI[V1_10_R1.lllIll[3]] = V1_10_R1.lIIIIlII("sLeM0Hex4obM3W28Lytx1A==", "MgOYk");
        V1_10_R1.llIllI[V1_10_R1.lllIll[4]] = V1_10_R1.lIIIIIll("UTg=", "sEnyL");
        V1_10_R1.llIllI[V1_10_R1.lllIll[5]] = V1_10_R1.lIIIIlII("SruAhgsY6IB2XG4IrRvCXA==", "GxxnX");
        V1_10_R1.llIllI[V1_10_R1.lllIll[6]] = V1_10_R1.lIIIIlII("aPX4uxPFcv4=", "qdTLc");
        V1_10_R1.llIllI[V1_10_R1.lllIll[8]] = V1_10_R1.lIIIIIll("FCwwCBUQEjsCHgAhNhE=", "dMScp");
        V1_10_R1.llIllI[V1_10_R1.lllIll[9]] = V1_10_R1.lIIIIlII("zhR7cERUIvQ=", "oqKNQ");
        V1_10_R1.llIllI[V1_10_R1.lllIll[10]] = V1_10_R1.lIIIIIll("JSoZJDsq", "DImMT");
        V1_10_R1.llIllI[V1_10_R1.lllIll[11]] = V1_10_R1.lIIIIIlI("L8c+C+IGMrU=", "OXpRP");
    }

    @Override
    public void openChest(Location location, boolean bl) {
        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (V1_10_R1.lIIlIIIl(iterator.hasNext() ? 1 : 0)) {
            int n;
            Player player = (Player)iterator.next();
            byte by = lllIll[2];
            if (V1_10_R1.lIIlIIIl(bl ? 1 : 0)) {
                n = lllIll[2];
                "".length();
                if ((0x2F ^ 0x2B) > (0x18 ^ 0x1C)) {
                    return;
                }
            } else {
                n = lllIll[0];
            }
            player.playNote(location, by, (byte)n);
            "".length();
            if ((0x66 ^ 0x62) > ((0x29 ^ 0x4A) & ~(0xF5 ^ 0x96))) continue;
            return;
        }
    }

    @Override
    public void sendActionBar(Player player, String string) {
        IChatBaseComponent iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(llIllI[lllIll[0]]).append(ChatColor.translateAlternateColorCodes((char)lllIll[1], (String)string)).append(llIllI[lllIll[2]])));
        PacketPlayOutChat packetPlayOutChat = new PacketPlayOutChat(iChatBaseComponent, lllIll[3]);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutChat);
    }

    @Override
    public void readPacket(final Player player) {
        ChannelDuplexHandler channelDuplexHandler = new ChannelDuplexHandler(){
            private static final /* synthetic */ String[] llIIIllll;
            private static final /* synthetic */ int[] llIIlIIII;

            private static String lIIlIlIIlll(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(llIIlIIII[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
                if (1.lIIlIlIlIlI(object.getClass().getSimpleName().equals(llIIIllll[llIIlIIII[0]]) ? 1 : 0)) {
                    V1_10_R1.this.sendPacket(player, (Packet)object);
                }
                super.channelRead(channelHandlerContext, object);
            }

            static {
                1.lIIlIlIlIIl();
                1.lIIlIlIlIII();
            }

            private static void lIIlIlIlIIl() {
                llIIlIIII = new int[3];
                1.llIIlIIII[0] = (0x19 ^ 0x2F ^ (0x2C ^ 0x12)) & (0x75 ^ 0x5F ^ (0x2D ^ 0xF) ^ -" ".length());
                1.llIIlIIII[1] = " ".length();
                1.llIIlIIII[2] = "  ".length();
            }

            private static boolean lIIlIlIlIlI(int n) {
                return n != 0;
            }

            private static void lIIlIlIlIII() {
                llIIIllll = new String[llIIlIIII[1]];
                1.llIIIllll[1.llIIlIIII[0]] = 1.lIIlIlIIlll("LWeHW9l01nB6VkgN8Iop4dkLaXcf6eKs", "EjBnl");
            }
        };
        ChannelPipeline channelPipeline = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel.pipeline();
        channelPipeline.addBefore(llIllI[lllIll[8]], player.getName(), (ChannelHandler)channelDuplexHandler);
        "".length();
        this.injected.add(player);
        "".length();
    }

    @Override
    public Entity getEntityName(PlayerDeathEvent playerDeathEvent) {
        CraftEntity craftEntity;
        EntityLiving entityLiving = ((CraftPlayer)playerDeathEvent.getEntity()).getHandle().getLastDamager();
        if (V1_10_R1.lIIlIIlI(entityLiving)) {
            craftEntity = null;
            "".length();
            if (-(6 ^ 2) > 0) {
                return null;
            }
        } else {
            craftEntity = entityLiving.getBukkitEntity();
        }
        return craftEntity;
    }

    private static String lIIIIIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIll[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIll[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n, double d) {
        if (V1_10_R1.lIIIllll(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        Collection collection = location.getWorld().getNearbyEntities(location, d, d, d);
        int[] nArray = new int[lllIll[2]];
        nArray[V1_10_R1.lllIll[0]] = lllIll[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIll[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        collection.forEach(entity -> {
            if (V1_10_R1.lIIlIIIl(entity instanceof Player)) {
                ((CraftPlayer)entity).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
            }
        });
    }

    private static String lIIIIIll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIll[0];
        while (V1_10_R1.lIIlIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x1A ^ 0xA) & ~(0x51 ^ 0x41)) >= 0) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    @Override
    public void displayParticle(Player player, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_10_R1.lIIIllll(player.getLocation().getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lllIll[2]];
        nArray[V1_10_R1.lllIll[0]] = lllIll[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIll[0], (float)player.getLocation().getX(), (float)player.getLocation().getY(), (float)player.getLocation().getZ(), f, f2, f3, f4, n, nArray);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
    }

    @Override
    public boolean isParticle(String string) {
        try {
            EnumParticle enumParticle = EnumParticle.valueOf((String)string.toUpperCase());
            return lllIll[2];
        }
        catch (Exception exception) {
            return lllIll[0];
        }
    }

    private static void lIIIllIl() {
        lllIll = new int[12];
        V1_10_R1.lllIll[0] = (0x25 ^ 0x31 ^ (0x79 ^ 0x77)) & (0x3D ^ 0x2B ^ (0x5D ^ 0x51) ^ -" ".length());
        V1_10_R1.lllIll[1] = 0 ^ 0x15 ^ (0xBF ^ 0x8C);
        V1_10_R1.lllIll[2] = " ".length();
        V1_10_R1.lllIll[3] = "  ".length();
        V1_10_R1.lllIll[4] = "   ".length();
        V1_10_R1.lllIll[5] = 90 + 133 - 213 + 157 ^ 134 + 53 - 182 + 158;
        V1_10_R1.lllIll[6] = 0x33 ^ 0x36;
        V1_10_R1.lllIll[7] = 0x76 ^ 0x4D ^ (0x6C ^ 0x5D);
        V1_10_R1.lllIll[8] = 0xC5 ^ 0xC3;
        V1_10_R1.lllIll[9] = 0xA4 ^ 0x89 ^ (0xAB ^ 0x81);
        V1_10_R1.lllIll[10] = 0xBA ^ 0xB2;
        V1_10_R1.lllIll[11] = 119 + 120 - 181 + 123 ^ 27 + 127 - -28 + 6;
    }

    private static boolean lIIlIIIl(int n) {
        return n != 0;
    }

    @Override
    public void moveDragon(Entity entity, double d, double d2, double d3, float f, float f2) {
        ((CraftEntity)entity).getHandle().setPositionRotation(d, d2, d3, f2, f);
    }
}

