/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  net.minecraft.server.v1_9_R2.DataWatcherObject
 *  net.minecraft.server.v1_9_R2.DataWatcherRegistry
 *  net.minecraft.server.v1_9_R2.EntityInsentient
 *  net.minecraft.server.v1_9_R2.EntityLiving
 *  net.minecraft.server.v1_9_R2.EnumParticle
 *  net.minecraft.server.v1_9_R2.IChatBaseComponent
 *  net.minecraft.server.v1_9_R2.IChatBaseComponent$ChatSerializer
 *  net.minecraft.server.v1_9_R2.Packet
 *  net.minecraft.server.v1_9_R2.PacketPlayOutChat
 *  net.minecraft.server.v1_9_R2.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_9_R2.PacketPlayOutTitle
 *  net.minecraft.server.v1_9_R2.PacketPlayOutTitle$EnumTitleAction
 *  net.minecraft.server.v1_9_R2.PacketPlayOutWorldParticles
 *  net.minecraft.server.v1_9_R2.PlayerConnection
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.craftbukkit.v1_9_R2.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_9_R2.entity.CraftPlayer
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
import net.minecraft.server.v1_9_R2.DataWatcherObject;
import net.minecraft.server.v1_9_R2.DataWatcherRegistry;
import net.minecraft.server.v1_9_R2.EntityInsentient;
import net.minecraft.server.v1_9_R2.EntityLiving;
import net.minecraft.server.v1_9_R2.EnumParticle;
import net.minecraft.server.v1_9_R2.IChatBaseComponent;
import net.minecraft.server.v1_9_R2.Packet;
import net.minecraft.server.v1_9_R2.PacketPlayOutChat;
import net.minecraft.server.v1_9_R2.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_9_R2.PacketPlayOutTitle;
import net.minecraft.server.v1_9_R2.PacketPlayOutWorldParticles;
import net.minecraft.server.v1_9_R2.PlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_9_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_9_R2.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class V1_9_R2
implements NMSInterface {
    private /* synthetic */ List<Player> injected;
    private /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lllIlIII;
    private static final /* synthetic */ int[] lllIllIl;

    @Override
    public void removeArrows(Player player) {
        ((CraftPlayer)player).getHandle().getDataWatcher().set(new DataWatcherObject(lllIllIl[7], DataWatcherRegistry.b), (Object)lllIllIl[0]);
    }

    private static void lIIlllllII() {
        lllIllIl = new int[12];
        V1_9_R2.lllIllIl[0] = (0xCB ^ 0x9C) & ~(0xD0 ^ 0x87);
        V1_9_R2.lllIllIl[1] = 0x78 ^ 0x5E;
        V1_9_R2.lllIllIl[2] = " ".length();
        V1_9_R2.lllIllIl[3] = "  ".length();
        V1_9_R2.lllIllIl[4] = "   ".length();
        V1_9_R2.lllIllIl[5] = 0x2B ^ 0x2F;
        V1_9_R2.lllIllIl[6] = 0x49 ^ 0x2C ^ (0xE5 ^ 0x85);
        V1_9_R2.lllIllIl[7] = 3 ^ 0x47 ^ (0xF3 ^ 0xBD);
        V1_9_R2.lllIllIl[8] = 71 + 36 - 63 + 83 ^ (0x3B ^ 0x42);
        V1_9_R2.lllIllIl[9] = 0x74 ^ 0x73;
        V1_9_R2.lllIllIl[10] = 0x58 ^ 0x19 ^ (0xF4 ^ 0xBD);
        V1_9_R2.lllIllIl[11] = 0x69 ^ 0x60;
    }

    @Override
    public void moveDragon(Entity entity, double d, double d2, double d3, float f, float f2) {
        ((CraftEntity)entity).getHandle().setPositionRotation(d, d2, d3, f2, f);
    }

    private static String lIIllIlIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIllIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIllIl[0];
        while (V1_9_R2.lIlIIIIIll(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if ((0xB6 ^ 0xB2) == (0xAA ^ 0xAE)) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private Object getValue(Object object, String string) {
        Object object2 = null;
        try {
            Field field = object.getClass().getDeclaredField(string);
            field.setAccessible(lllIllIl[2]);
            object2 = field.get(object);
            field.setAccessible(lllIllIl[0]);
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (" ".length() != " ".length()) {
            return null;
        }
        return object2;
    }

    @Override
    public void load(HSkyWars hSkyWars) {
        this.injected = new ArrayList<Player>();
        this.plugin = hSkyWars;
    }

    @Override
    public void sendActionBar(Player player, String string) {
        IChatBaseComponent iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllIlIII[lllIllIl[0]]).append(ChatColor.translateAlternateColorCodes((char)lllIllIl[1], (String)string)).append(lllIlIII[lllIllIl[2]])));
        PacketPlayOutChat packetPlayOutChat = new PacketPlayOutChat(iChatBaseComponent, lllIllIl[3]);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutChat);
    }

    @Override
    public void followPlayer(Player player, Entity entity, double d) {
        ((EntityInsentient)((CraftEntity)entity).getHandle()).getNavigation().a(player.getLocation().getX(), player.getLocation().getY(), player.getLocation().getZ(), d);
        "".length();
    }

    @Override
    public void openChest(Location location, boolean bl) {
        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (V1_9_R2.lIIlllllll(iterator.hasNext() ? 1 : 0)) {
            int n;
            Player player = (Player)iterator.next();
            byte by = lllIllIl[2];
            if (V1_9_R2.lIIlllllll(bl ? 1 : 0)) {
                n = lllIllIl[2];
                "".length();
                if (" ".length() > " ".length()) {
                    return;
                }
            } else {
                n = lllIllIl[0];
            }
            player.playNote(location, by, (byte)n);
            "".length();
            if ("  ".length() != 0) continue;
            return;
        }
    }

    @Override
    public boolean isParticle(String string) {
        try {
            EnumParticle enumParticle = EnumParticle.valueOf((String)string.toUpperCase());
            return lllIllIl[2];
        }
        catch (Exception exception) {
            return lllIllIl[0];
        }
    }

    private static boolean lIlIIIIIII(Object object) {
        return object == null;
    }

    private static void lIIlllIIIl() {
        lllIlIII = new String[lllIllIl[7]];
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[0]] = V1_9_R2.lIIllIIIll("wTqit8lDQEapKL/XYTJtUA==", "ynbNa");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[2]] = V1_9_R2.lIIllIIIll("Ibttv0ahAWk=", "JiOKi");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[3]] = V1_9_R2.lIIllIIIll("TBGFGuAyKRspMySjbmGyOQ==", "QZeUc");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[4]] = V1_9_R2.lIIllIlIlI("UiU=", "pXEKr");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[5]] = V1_9_R2.lIIllIlIll("dglfcZY1+n9BPwxAOA7y2Q==", "HuTiQ");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[6]] = V1_9_R2.lIIllIIIll("ZZ2Mf+AUgoE=", "vwWEq");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[8]] = V1_9_R2.lIIllIIIll("4GFrk0Q39tO7wu0OENue8g==", "TTxBi");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[9]] = V1_9_R2.lIIllIIIll("r1h0pNX53ZM=", "kntyM");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[10]] = V1_9_R2.lIIllIlIll("OAei606u+tw=", "jJAgH");
        V1_9_R2.lllIlIII[V1_9_R2.lllIllIl[11]] = V1_9_R2.lIIllIlIll("zoY6gcnnWEw=", "mdzIO");
    }

    @Override
    public boolean isSound(String string) {
        try {
            Sound sound = Sound.valueOf((String)string.toUpperCase());
            return lllIllIl[2];
        }
        catch (Exception exception) {
            return lllIllIl[0];
        }
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_9_R2.lIIllllllI(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lllIllIl[2]];
        nArray[V1_9_R2.lllIllIl[0]] = lllIllIl[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIllIl[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        location.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles));
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n, double d) {
        if (V1_9_R2.lIIllllllI(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        Collection collection = location.getWorld().getNearbyEntities(location, d, d, d);
        int[] nArray = new int[lllIllIl[2]];
        nArray[V1_9_R2.lllIllIl[0]] = lllIllIl[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIllIl[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        collection.forEach(entity -> {
            if (V1_9_R2.lIIlllllll(entity instanceof Player)) {
                ((CraftPlayer)entity).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
            }
        });
    }

    @Override
    public void removePacket(Player player) {
        if (V1_9_R2.lIIllllllI(this.injected.contains(player) ? 1 : 0)) {
            return;
        }
        Channel channel = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel;
        channel.eventLoop().submit(() -> channel.pipeline().remove(player.getName()));
        "".length();
    }

    @Override
    public void destroyEntity(Entity entity) {
        int[] nArray = new int[lllIllIl[2]];
        nArray[V1_9_R2.lllIllIl[0]] = entity.getEntityId();
        PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
        entity.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy));
    }

    private static boolean lIIlllllIl(Object object) {
        return object != null;
    }

    private static boolean lIlIIIIIll(int n, int n2) {
        return n < n2;
    }

    @Override
    public void displayParticle(Player player, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_9_R2.lIIllllllI(player.getLocation().getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lllIllIl[2]];
        nArray[V1_9_R2.lllIllIl[0]] = lllIllIl[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lllIllIl[0], (float)player.getLocation().getX(), (float)player.getLocation().getY(), (float)player.getLocation().getZ(), f, f2, f3, f4, n, nArray);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
    }

    @Override
    public void sendTitle(Player player, String string, String string2, int n, int n2, int n3) {
        PacketPlayOutTitle packetPlayOutTitle;
        IChatBaseComponent iChatBaseComponent;
        PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().playerConnection;
        PacketPlayOutTitle packetPlayOutTitle2 = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TIMES, null, n, n2, n3);
        playerConnection.sendPacket((Packet)packetPlayOutTitle2);
        if (V1_9_R2.lIIlllllIl(string2)) {
            string2 = ChatColor.translateAlternateColorCodes((char)lllIllIl[1], (String)string2);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllIlIII[lllIllIl[3]]).append(string2).append(lllIlIII[lllIllIl[4]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
        if (V1_9_R2.lIIlllllIl(string)) {
            string = ChatColor.translateAlternateColorCodes((char)lllIllIl[1], (String)string);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllIlIII[lllIllIl[5]]).append(string).append(lllIlIII[lllIllIl[6]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
    }

    private void sendPacket(Player player, Packet<?> packet) {
        int n = Integer.parseInt(this.getValue(packet, lllIlIII[lllIllIl[9]]).toString());
        String string = this.getValue(packet, lllIlIII[lllIllIl[10]]).toString();
        Iterator<Hologram> iterator = this.plugin.getHologramManager().getHolograms().values().iterator();
        while (V1_9_R2.lIIlllllll(iterator.hasNext() ? 1 : 0)) {
            Hologram hologram = iterator.next();
            if (V1_9_R2.lIIlllllll(hologram.getIDS().get(player).contains(n) ? 1 : 0)) {
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
                    HologramClickEvent.Click click;
                    PluginManager pluginManager = this.plugin.getServer().getPluginManager();
                    if (V1_9_R2.lIIlllllll(string.equals(lllIlIII[lllIllIl[11]]) ? 1 : 0)) {
                        click = HologramClickEvent.Click.LEFT;
                        "".length();
                        if ((8 ^ 0x69 ^ (0xD2 ^ 0xB6)) <= 0) {
                            return;
                        }
                    } else {
                        click = HologramClickEvent.Click.RIGHT;
                    }
                    pluginManager.callEvent((Event)new HologramClickEvent(hologram, player, click));
                });
                "".length();
                "".length();
                if (-(139 + 166 - 239 + 103 ^ 71 + 26 - 46 + 121) < 0) break;
                return;
            }
            "".length();
            if (-" ".length() != "   ".length()) continue;
            return;
        }
    }

    static {
        V1_9_R2.lIIlllllII();
        V1_9_R2.lIIlllIIIl();
    }

    private static String lIIllIIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIllIl[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static String lIIllIlIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIllllllI(int n) {
        return n == 0;
    }

    @Override
    public Entity getEntityName(PlayerDeathEvent playerDeathEvent) {
        CraftEntity craftEntity;
        EntityLiving entityLiving = ((CraftPlayer)playerDeathEvent.getEntity()).getHandle().getLastDamager();
        if (V1_9_R2.lIlIIIIIII(entityLiving)) {
            craftEntity = null;
            "".length();
            if (((0x47 ^ 0x1B ^ (0x81 ^ 0x98)) & (0x74 ^ 0x34 ^ (2 ^ 7) ^ -" ".length())) != 0) {
                return null;
            }
        } else {
            craftEntity = entityLiving.getBukkitEntity();
        }
        return craftEntity;
    }

    @Override
    public void readPacket(final Player player) {
        ChannelDuplexHandler channelDuplexHandler = new ChannelDuplexHandler(){
            private static final /* synthetic */ int[] lIIllIIll;
            private static final /* synthetic */ String[] lIIllIIlI;

            static {
                1.llIllIIIIl();
                1.llIllIIIII();
            }

            private static boolean llIllIIIlI(int n) {
                return n != 0;
            }

            public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
                if (1.llIllIIIlI(object.getClass().getSimpleName().equals(lIIllIIlI[lIIllIIll[0]]) ? 1 : 0)) {
                    V1_9_R2.this.sendPacket(player, (Packet)object);
                }
                super.channelRead(channelHandlerContext, object);
            }

            private static boolean llIllIIIll(int n, int n2) {
                return n < n2;
            }

            private static void llIllIIIIl() {
                lIIllIIll = new int[2];
                1.lIIllIIll[0] = (0x76 ^ 0x7C ^ (0x67 ^ 0x56)) & (91 + 79 - 68 + 79 ^ 7 + 124 - 113 + 124 ^ -" ".length());
                1.lIIllIIll[1] = " ".length();
            }

            private static void llIllIIIII() {
                lIIllIIlI = new String[lIIllIIll[1]];
                1.lIIllIIlI[1.lIIllIIll[0]] = 1.llIlIlllll("BSo5GDchGzYSKxwlDwA3ECUuGiYs", "UKZsR");
            }

            private static String llIlIlllll(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lIIllIIll[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lIIllIIll[0];
                while (1.llIllIIIll(n3, n2)) {
                    char c = cArray2[n3];
                    stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
                    "".length();
                    ++n;
                    ++n3;
                    "".length();
                    if (null == null) continue;
                    return null;
                }
                return String.valueOf(stringBuilder);
            }
        };
        ChannelPipeline channelPipeline = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel.pipeline();
        channelPipeline.addBefore(lllIlIII[lllIllIl[8]], player.getName(), (ChannelHandler)channelDuplexHandler);
        "".length();
        this.injected.add(player);
        "".length();
    }

    private static boolean lIIlllllll(int n) {
        return n != 0;
    }
}

