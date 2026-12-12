/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  net.md_5.bungee.api.ChatMessageType
 *  net.md_5.bungee.api.chat.ComponentBuilder
 *  net.minecraft.server.v1_12_R1.DataWatcherObject
 *  net.minecraft.server.v1_12_R1.DataWatcherRegistry
 *  net.minecraft.server.v1_12_R1.EntityInsentient
 *  net.minecraft.server.v1_12_R1.EntityLiving
 *  net.minecraft.server.v1_12_R1.EnumParticle
 *  net.minecraft.server.v1_12_R1.IChatBaseComponent
 *  net.minecraft.server.v1_12_R1.IChatBaseComponent$ChatSerializer
 *  net.minecraft.server.v1_12_R1.Packet
 *  net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_12_R1.PacketPlayOutTitle
 *  net.minecraft.server.v1_12_R1.PacketPlayOutTitle$EnumTitleAction
 *  net.minecraft.server.v1_12_R1.PacketPlayOutWorldParticles
 *  net.minecraft.server.v1_12_R1.PlayerConnection
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer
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
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.minecraft.server.v1_12_R1.DataWatcherObject;
import net.minecraft.server.v1_12_R1.DataWatcherRegistry;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.EnumParticle;
import net.minecraft.server.v1_12_R1.IChatBaseComponent;
import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_12_R1.PacketPlayOutTitle;
import net.minecraft.server.v1_12_R1.PacketPlayOutWorldParticles;
import net.minecraft.server.v1_12_R1.PlayerConnection;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class V1_12_R1
implements NMSInterface {
    private /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lllllIll;
    private static final /* synthetic */ int[] lIIIllIIl;
    private /* synthetic */ List<Player> injected;

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n, double d) {
        if (V1_12_R1.llIIIlIlll(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        Collection collection = location.getWorld().getNearbyEntities(location, d, d, d);
        int[] nArray = new int[lIIIllIIl[2]];
        nArray[V1_12_R1.lIIIllIIl[1]] = lIIIllIIl[1];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lIIIllIIl[1], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        collection.forEach(entity -> {
            if (V1_12_R1.llIIIllIlI(entity instanceof Player)) {
                ((CraftPlayer)entity).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
            }
        });
    }

    @Override
    public Entity getEntityName(PlayerDeathEvent playerDeathEvent) {
        CraftEntity craftEntity;
        EntityLiving entityLiving = ((CraftPlayer)playerDeathEvent.getEntity()).getHandle().getLastDamager();
        if (V1_12_R1.llIIIlllII(entityLiving)) {
            craftEntity = null;
            "".length();
            if (((0x96 ^ 0x9B) & ~(0x8E ^ 0x83)) != 0) {
                return null;
            }
        } else {
            craftEntity = entityLiving.getBukkitEntity();
        }
        return craftEntity;
    }

    private void sendPacket(Player player, Packet<?> packet) {
        int n = Integer.parseInt(this.getValue(packet, lllllIll[lIIIllIIl[7]]).toString());
        String string = this.getValue(packet, lllllIll[lIIIllIIl[8]]).toString();
        Iterator<Hologram> iterator = this.plugin.getHologramManager().getHolograms().values().iterator();
        while (V1_12_R1.llIIIllIlI(iterator.hasNext() ? 1 : 0)) {
            Hologram hologram = iterator.next();
            if (V1_12_R1.llIIIllIlI(hologram.getIDS().get(player).contains(n) ? 1 : 0)) {
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
                    HologramClickEvent.Click click;
                    PluginManager pluginManager = this.plugin.getServer().getPluginManager();
                    if (V1_12_R1.llIIIllIlI(string.equals(lllllIll[lIIIllIIl[9]]) ? 1 : 0)) {
                        click = HologramClickEvent.Click.LEFT;
                        "".length();
                        if ((0x94 ^ 0x87 ^ (0x92 ^ 0x84)) <= 0) {
                            return;
                        }
                    } else {
                        click = HologramClickEvent.Click.RIGHT;
                    }
                    pluginManager.callEvent((Event)new HologramClickEvent(hologram, player, click));
                });
                "".length();
                "".length();
                if (" ".length() >= -" ".length()) break;
                return;
            }
            "".length();
            if (-"   ".length() < 0) continue;
            return;
        }
    }

    private static String lIlIllIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIllIIl[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIllIIl[1];
        while (V1_12_R1.llIIlIIIlI(n3, n2)) {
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

    private static String lIlIllIIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIllIIl[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIllIIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public void openChest(Location location, boolean bl) {
        Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (V1_12_R1.llIIIllIlI(iterator.hasNext() ? 1 : 0)) {
            int n;
            Player player = (Player)iterator.next();
            byte by = lIIIllIIl[2];
            if (V1_12_R1.llIIIllIlI(bl ? 1 : 0)) {
                n = lIIIllIIl[2];
                "".length();
                if (-"   ".length() >= 0) {
                    return;
                }
            } else {
                n = lIIIllIIl[1];
            }
            player.playNote(location, by, (byte)n);
            "".length();
            if (((130 + 136 - 169 + 40 ^ 64 + 104 - 159 + 144) & (0xEC ^ 0x80 ^ (0x20 ^ 0x5C) ^ -" ".length())) == 0) continue;
            return;
        }
    }

    @Override
    public void sendTitle(Player player, String string, String string2, int n, int n2, int n3) {
        PacketPlayOutTitle packetPlayOutTitle;
        IChatBaseComponent iChatBaseComponent;
        PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().playerConnection;
        PacketPlayOutTitle packetPlayOutTitle2 = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TIMES, null, n, n2, n3);
        playerConnection.sendPacket((Packet)packetPlayOutTitle2);
        if (V1_12_R1.llIIIlIlII(string2)) {
            string2 = ChatColor.translateAlternateColorCodes((char)lIIIllIIl[0], (String)string2);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllllIll[lIIIllIIl[1]]).append(string2).append(lllllIll[lIIIllIIl[2]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
        if (V1_12_R1.llIIIlIlII(string)) {
            string = ChatColor.translateAlternateColorCodes((char)lIIIllIIl[0], (String)string);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(lllllIll[lIIIllIIl[3]]).append(string).append(lllllIll[lIIIllIIl[4]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
    }

    private Object getValue(Object object, String string) {
        Object object2 = null;
        try {
            Field field = object.getClass().getDeclaredField(string);
            field.setAccessible(lIIIllIIl[2]);
            object2 = field.get(object);
            field.setAccessible(lIIIllIIl[1]);
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (-"  ".length() > 0) {
            return null;
        }
        return object2;
    }

    @Override
    public void moveDragon(Entity entity, double d, double d2, double d3, float f, float f2) {
        ((CraftEntity)entity).getHandle().setPositionRotation(d, d2, d3, f2, f);
    }

    private static void llIIIlIIlI() {
        lIIIllIIl = new int[11];
        V1_12_R1.lIIIllIIl[0] = 0x31 ^ 0x17;
        V1_12_R1.lIIIllIIl[1] = (0x54 ^ 0x4C) & ~(0xA0 ^ 0xB8);
        V1_12_R1.lIIIllIIl[2] = " ".length();
        V1_12_R1.lIIIllIIl[3] = "  ".length();
        V1_12_R1.lIIIllIIl[4] = "   ".length();
        V1_12_R1.lIIIllIIl[5] = 0x14 ^ 0x2D ^ (0x22 ^ 0x11);
        V1_12_R1.lIIIllIIl[6] = 0xA8 ^ 0xAC;
        V1_12_R1.lIIIllIIl[7] = 0x76 ^ 0x73;
        V1_12_R1.lIIIllIIl[8] = 0x6E ^ 0x68;
        V1_12_R1.lIIIllIIl[9] = 0x59 ^ 0x5E;
        V1_12_R1.lIIIllIIl[10] = 0x37 ^ 0x3F;
    }

    @Override
    public boolean isSound(String string) {
        try {
            Sound sound = Sound.valueOf((String)string.toUpperCase());
            return lIIIllIIl[2];
        }
        catch (Exception exception) {
            return lIIIllIIl[1];
        }
    }

    private static boolean llIIIlIlII(Object object) {
        return object != null;
    }

    @Override
    public void followPlayer(Player player, Entity entity, double d) {
        ((EntityInsentient)((CraftEntity)entity).getHandle()).getNavigation().a(player.getLocation().getX(), player.getLocation().getY(), player.getLocation().getZ(), d);
        "".length();
    }

    private static boolean llIIIlllII(Object object) {
        return object == null;
    }

    @Override
    public boolean isParticle(String string) {
        try {
            EnumParticle enumParticle = EnumParticle.valueOf((String)string.toUpperCase());
            return lIIIllIIl[2];
        }
        catch (Exception exception) {
            return lIIIllIIl[1];
        }
    }

    @Override
    public void sendActionBar(Player player, String string) {
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new ComponentBuilder(string).create());
    }

    @Override
    public void readPacket(final Player player) {
        ChannelDuplexHandler channelDuplexHandler = new ChannelDuplexHandler(){
            private static final /* synthetic */ int[] llIllllll;
            private static final /* synthetic */ String[] llIllllIl;

            public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
                if (1.lIlIlIIllll(object.getClass().getSimpleName().equals(llIllllIl[llIllllll[0]]) ? 1 : 0)) {
                    V1_12_R1.this.sendPacket(player, (Packet)object);
                }
                super.channelRead(channelHandlerContext, object);
            }

            private static void lIlIlIIlIll() {
                llIllllIl = new String[llIllllll[1]];
                1.llIllllIl[1.llIllllll[0]] = 1.lIlIlIIlIlI("DnwfTtwngwGnLZ/XjY/wnevuzETgycwd", "vXlYw");
            }

            private static void lIlIlIIlllI() {
                llIllllll = new int[3];
                1.llIllllll[0] = (0xC2 ^ 0xA3) & ~(0x48 ^ 0x29);
                1.llIllllll[1] = " ".length();
                1.llIllllll[2] = "  ".length();
            }

            static {
                1.lIlIlIIlllI();
                1.lIlIlIIlIll();
            }

            private static String lIlIlIIlIlI(String string, String string2) {
                try {
                    SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
                    Cipher cipher = Cipher.getInstance("Blowfish");
                    cipher.init(llIllllll[2], secretKeySpec);
                    return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
            }

            private static boolean lIlIlIIllll(int n) {
                return n != 0;
            }
        };
        ChannelPipeline channelPipeline = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel.pipeline();
        channelPipeline.addBefore(lllllIll[lIIIllIIl[6]], player.getName(), (ChannelHandler)channelDuplexHandler);
        "".length();
        this.injected.add(player);
        "".length();
    }

    @Override
    public void destroyEntity(Entity entity) {
        int[] nArray = new int[lIIIllIIl[2]];
        nArray[V1_12_R1.lIIIllIIl[1]] = entity.getEntityId();
        PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
        entity.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy));
    }

    private static void lIlIllIIll() {
        lllllIll = new String[lIIIllIIl[10]];
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[1]] = V1_12_R1.lIlIllIIII("Cm4DBCAFbk1Beg==", "qLwaX");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[2]] = V1_12_R1.lIlIllIIII("aAU=", "Jxume");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[3]] = V1_12_R1.lIlIllIIIl("2CNlacELgW/u2e3htAJt3Q==", "iPmUD");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[4]] = V1_12_R1.lIlIllIIII("dxs=", "UfEYi");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[6]] = V1_12_R1.lIlIllIIII("CCQQJy4MGhstJRwpFj4=", "xEsLK");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[7]] = V1_12_R1.lIlIllIIII("JA==", "ERlXF");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[8]] = V1_12_R1.lIlIllIIII("CS4xHw4G", "hMEva");
        V1_12_R1.lllllIll[V1_12_R1.lIIIllIIl[9]] = V1_12_R1.lIlIllIIIl("+ZbSAOEncOA=", "egROV");
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_12_R1.llIIIlIlll(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lIIIllIIl[2]];
        nArray[V1_12_R1.lIIIllIIl[1]] = lIIIllIIl[1];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lIIIllIIl[1], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        location.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles));
    }

    private static boolean llIIIlIlll(int n) {
        return n == 0;
    }

    private static boolean llIIlIIIlI(int n, int n2) {
        return n < n2;
    }

    @Override
    public void removeArrows(Player player) {
        ((CraftPlayer)player).getHandle().getDataWatcher().set(new DataWatcherObject(lIIIllIIl[5], DataWatcherRegistry.b), (Object)lIIIllIIl[1]);
    }

    @Override
    public void removePacket(Player player) {
        if (V1_12_R1.llIIIlIlll(this.injected.contains(player) ? 1 : 0)) {
            return;
        }
        Channel channel = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel;
        channel.eventLoop().submit(() -> channel.pipeline().remove(player.getName()));
        "".length();
    }

    @Override
    public void load(HSkyWars hSkyWars) {
        this.injected = new ArrayList<Player>();
        this.plugin = hSkyWars;
    }

    private static boolean llIIIllIlI(int n) {
        return n != 0;
    }

    @Override
    public void displayParticle(Player player, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_12_R1.llIIIlIlll(player.getLocation().getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lIIIllIIl[2]];
        nArray[V1_12_R1.lIIIllIIl[1]] = lIIIllIIl[1];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lIIIllIIl[1], (float)player.getLocation().getX(), (float)player.getLocation().getY(), (float)player.getLocation().getZ(), f, f2, f3, f4, n, nArray);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
    }

    static {
        V1_12_R1.llIIIlIIlI();
        V1_12_R1.lIlIllIIll();
    }
}

