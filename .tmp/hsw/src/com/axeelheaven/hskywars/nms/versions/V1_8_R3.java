/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  net.minecraft.server.v1_8_R3.Block
 *  net.minecraft.server.v1_8_R3.BlockPosition
 *  net.minecraft.server.v1_8_R3.EntityInsentient
 *  net.minecraft.server.v1_8_R3.EntityLiving
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  net.minecraft.server.v1_8_R3.IChatBaseComponent
 *  net.minecraft.server.v1_8_R3.IChatBaseComponent$ChatSerializer
 *  net.minecraft.server.v1_8_R3.Packet
 *  net.minecraft.server.v1_8_R3.PacketPlayOutChat
 *  net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_8_R3.PacketPlayOutTitle
 *  net.minecraft.server.v1_8_R3.PacketPlayOutTitle$EnumTitleAction
 *  net.minecraft.server.v1_8_R3.PacketPlayOutWorldParticles
 *  net.minecraft.server.v1_8_R3.PlayerConnection
 *  net.minecraft.server.v1_8_R3.TileEntityChest
 *  net.minecraft.server.v1_8_R3.WorldServer
 *  org.bukkit.ChatColor
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.craftbukkit.v1_8_R3.CraftWorld
 *  org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity
 *  org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer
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
import net.minecraft.server.v1_8_R3.Block;
import net.minecraft.server.v1_8_R3.BlockPosition;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.EnumParticle;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutChat;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutTitle;
import net.minecraft.server.v1_8_R3.PacketPlayOutWorldParticles;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import net.minecraft.server.v1_8_R3.TileEntityChest;
import net.minecraft.server.v1_8_R3.WorldServer;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

public class V1_8_R3
implements NMSInterface {
    private static final /* synthetic */ String[] llllIlI;
    private /* synthetic */ List<Player> injected;
    private static final /* synthetic */ int[] lIIIIlIl;
    private /* synthetic */ HSkyWars plugin;

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n, double d) {
        if (V1_8_R3.llIIIIIlI(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        Collection collection = location.getWorld().getNearbyEntities(location, d, d, d);
        int[] nArray = new int[lIIIIlIl[2]];
        nArray[V1_8_R3.lIIIIlIl[0]] = lIIIIlIl[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lIIIIlIl[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        collection.forEach(entity -> {
            if (V1_8_R3.llIIIIIll(entity instanceof Player)) {
                ((CraftPlayer)entity).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
            }
        });
    }

    @Override
    public void openChest(Location location, boolean bl) {
        int n;
        WorldServer worldServer = ((CraftWorld)location.getWorld()).getHandle();
        BlockPosition blockPosition = new BlockPosition(location.getX(), location.getY(), location.getZ());
        TileEntityChest tileEntityChest = (TileEntityChest)worldServer.getTileEntity(blockPosition);
        Block block = tileEntityChest.w();
        int n2 = lIIIIlIl[2];
        if (V1_8_R3.llIIIIIll(bl ? 1 : 0)) {
            n = lIIIIlIl[2];
            "".length();
            if ("  ".length() <= " ".length()) {
                return;
            }
        } else {
            n = lIIIIlIl[0];
        }
        worldServer.playBlockAction(blockPosition, block, n2, n);
    }

    @Override
    public void displayParticle(Player player, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_8_R3.llIIIIIlI(player.getLocation().getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lIIIIlIl[2]];
        nArray[V1_8_R3.lIIIIlIl[0]] = lIIIIlIl[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lIIIIlIl[0], (float)player.getLocation().getX(), (float)player.getLocation().getY(), (float)player.getLocation().getZ(), f, f2, f3, f4, n, nArray);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles);
    }

    private Object getValue(Object object, String string) {
        Object object2 = null;
        try {
            Field field = object.getClass().getDeclaredField(string);
            field.setAccessible(lIIIIlIl[2]);
            object2 = field.get(object);
            field.setAccessible(lIIIIlIl[0]);
            "".length();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (null != null) {
            return null;
        }
        return object2;
    }

    private static String lIllIIlIl(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIlIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIlIl[0];
        while (V1_8_R3.llIIIllIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (((0x65 ^ 0x27 ^ (0x19 ^ 0x71)) & (157 + 133 - 199 + 73 ^ 139 + 41 - 71 + 33 ^ -" ".length())) != -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static boolean llIIIIIlI(int n) {
        return n == 0;
    }

    private static String lIlIllIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlIl[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIlIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public void removeArrows(Player player) {
        ((CraftPlayer)player).getHandle().getDataWatcher().watch(lIIIIlIl[7], (Object)lIIIIlIl[0]);
    }

    private static String lIlIlIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIlIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lIllIIllI() {
        llllIlI = new String[lIIIIlIl[11]];
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[0]] = V1_8_R3.lIlIlIlIl("exf5U/dRaiwTYYDH0VnRoA==", "jxCLj");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[2]] = V1_8_R3.lIlIlIlIl("NWOmFGFaGgE=", "CabLO");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[3]] = V1_8_R3.lIlIllIll("rE0IjZFEEU0l7OJ6F+tNCg==", "OXjeM");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[4]] = V1_8_R3.lIlIllIll("2oqaw5jSOfc=", "cLKCO");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[5]] = V1_8_R3.lIlIllIll("8sa8+KwIzp1ty7DZ+4sWSA==", "ftypL");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[6]] = V1_8_R3.lIlIlIlIl("nEEE4WmpzRs=", "LvSyr");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[8]] = V1_8_R3.lIlIlIlIl("i4YEFeFYZ+2CuZ3b0k3VgQ==", "bQEMl");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[9]] = V1_8_R3.lIllIIlIl("JQ==", "DrqCo");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[10]] = V1_8_R3.lIlIllIll("SqXCwJSPXJU=", "rUiUs");
        V1_8_R3.llllIlI[V1_8_R3.lIIIIlIl[7]] = V1_8_R3.lIllIIlIl("ESA7LwEb", "PtonB");
    }

    @Override
    public void followPlayer(Player player, Entity entity, double d) {
        ((EntityInsentient)((CraftEntity)entity).getHandle()).getNavigation().a(player.getLocation().getX(), player.getLocation().getY(), player.getLocation().getZ(), d);
        "".length();
    }

    private static void llIIIIIII() {
        lIIIIlIl = new int[12];
        V1_8_R3.lIIIIlIl[0] = (0x96 ^ 0x9D ^ (0x48 ^ 0x64)) & (0xF8 ^ 0x9D ^ (0x77 ^ 0x35) ^ -" ".length());
        V1_8_R3.lIIIIlIl[1] = 0xD ^ 0x2B;
        V1_8_R3.lIIIIlIl[2] = " ".length();
        V1_8_R3.lIIIIlIl[3] = "  ".length();
        V1_8_R3.lIIIIlIl[4] = "   ".length();
        V1_8_R3.lIIIIlIl[5] = 17 + 25 - -67 + 77 ^ 135 + 108 - 200 + 147;
        V1_8_R3.lIIIIlIl[6] = 0x3C ^ 0x39;
        V1_8_R3.lIIIIlIl[7] = 48 + 90 - 23 + 59 ^ 27 + 64 - 87 + 163;
        V1_8_R3.lIIIIlIl[8] = 0xE4 ^ 0x87 ^ (0xF3 ^ 0x96);
        V1_8_R3.lIIIIlIl[9] = 113 + 178 - 186 + 90 ^ 173 + 78 - 123 + 68;
        V1_8_R3.lIIIIlIl[10] = 144 + 138 - 179 + 43 ^ 11 + 17 - -43 + 83;
        V1_8_R3.lIIIIlIl[11] = 0x57 ^ 0x5D;
    }

    @Override
    public void load(HSkyWars hSkyWars) {
        this.injected = new ArrayList<Player>();
        this.plugin = hSkyWars;
    }

    @Override
    public void readPacket(final Player player) {
        ChannelDuplexHandler channelDuplexHandler = new ChannelDuplexHandler(){
            private static final /* synthetic */ int[] lllII;
            private static final /* synthetic */ String[] llIll;

            private static boolean llllll(int n, int n2) {
                return n < n2;
            }

            private static String lllIll(String string, String string2) {
                string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
                StringBuilder stringBuilder = new StringBuilder();
                char[] cArray = string2.toCharArray();
                int n = lllII[0];
                char[] cArray2 = string.toCharArray();
                int n2 = cArray2.length;
                int n3 = lllII[0];
                while (1.llllll(n3, n2)) {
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

            public void channelRead(ChannelHandlerContext channelHandlerContext, Object object) {
                if (1.lllllI(object.getClass().getSimpleName().equals(llIll[lllII[0]]) ? 1 : 0)) {
                    V1_8_R3.this.sendPacket(player, (Packet)object);
                }
                super.channelRead(channelHandlerContext, object);
            }

            private static boolean lllllI(int n) {
                return n != 0;
            }

            static {
                1.llllIl();
                1.llllII();
            }

            private static void llllIl() {
                lllII = new int[2];
                1.lllII[0] = (0x60 ^ 0x4D) & ~(0xBC ^ 0x91);
                1.lllII[1] = " ".length();
            }

            private static void llllII() {
                llIll = new String[lllII[1]];
                1.llIll[1.lllII[0]] = 1.lllIll("AwkZJRMnOBYvDxoGLz0TFgYOJwIq", "ShzNv");
            }
        };
        ChannelPipeline channelPipeline = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel.pipeline();
        channelPipeline.addBefore(llllIlI[lIIIIlIl[8]], player.getName(), (ChannelHandler)channelDuplexHandler);
        "".length();
        this.injected.add(player);
        "".length();
    }

    private void sendPacket(Player player, Packet<?> packet) {
        int n = Integer.parseInt(this.getValue(packet, llllIlI[lIIIIlIl[9]]).toString());
        String string = this.getValue(packet, llllIlI[lIIIIlIl[10]]).toString();
        Iterator<Hologram> iterator = this.plugin.getHologramManager().getHolograms().values().iterator();
        while (V1_8_R3.llIIIIIll(iterator.hasNext() ? 1 : 0)) {
            Hologram hologram = iterator.next();
            if (V1_8_R3.llIIIIIll(hologram.getIDS().containsKey(player) ? 1 : 0) && V1_8_R3.llIIIIIll(hologram.getIDS().get(player).contains(n) ? 1 : 0)) {
                this.plugin.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
                    HologramClickEvent.Click click;
                    PluginManager pluginManager = this.plugin.getServer().getPluginManager();
                    if (V1_8_R3.llIIIIIll(string.equals(llllIlI[lIIIIlIl[7]]) ? 1 : 0)) {
                        click = HologramClickEvent.Click.LEFT;
                        "".length();
                        if (((0x37 ^ 0x4B ^ (0xDD ^ 0x9A)) & (0xC2 ^ 0x90 ^ (0xF5 ^ 0x9C) ^ -" ".length())) < -" ".length()) {
                            return;
                        }
                    } else {
                        click = HologramClickEvent.Click.RIGHT;
                    }
                    pluginManager.callEvent((Event)new HologramClickEvent(hologram, player, click));
                });
                "".length();
                "".length();
                if (null == null) break;
                return;
            }
            "".length();
            if (" ".length() > ((0x78 ^ 0x1D ^ (9 ^ 0xD)) & (0x24 ^ 0x29 ^ (0x1D ^ 0x71) ^ -" ".length()))) continue;
            return;
        }
    }

    @Override
    public Entity getEntityName(PlayerDeathEvent playerDeathEvent) {
        CraftEntity craftEntity;
        EntityLiving entityLiving = ((CraftPlayer)playerDeathEvent.getEntity()).getHandle().getLastDamager();
        if (V1_8_R3.llIIIIlII(entityLiving)) {
            craftEntity = null;
            "".length();
            if (null != null) {
                return null;
            }
        } else {
            craftEntity = entityLiving.getBukkitEntity();
        }
        return craftEntity;
    }

    @Override
    public void moveDragon(Entity entity, double d, double d2, double d3, float f, float f2) {
        ((CraftEntity)entity).getHandle().setPositionRotation(d, d2, d3, f2, f);
    }

    static {
        V1_8_R3.llIIIIIII();
        V1_8_R3.lIllIIllI();
    }

    @Override
    public void displayParticle(Location location, String string, float f, float f2, float f3, float f4, int n) {
        if (V1_8_R3.llIIIIIlI(location.getChunk().isLoaded() ? 1 : 0)) {
            return;
        }
        int[] nArray = new int[lIIIIlIl[2]];
        nArray[V1_8_R3.lIIIIlIl[0]] = lIIIIlIl[0];
        PacketPlayOutWorldParticles packetPlayOutWorldParticles = new PacketPlayOutWorldParticles(EnumParticle.valueOf((String)string.toUpperCase()), lIIIIlIl[0], (float)location.getX(), (float)location.getY(), (float)location.getZ(), f, f2, f3, f4, n, nArray);
        location.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutWorldParticles));
    }

    private static boolean llIIIIIIl(Object object) {
        return object != null;
    }

    private static boolean llIIIIlII(Object object) {
        return object == null;
    }

    @Override
    public boolean isSound(String string) {
        try {
            Sound.valueOf((String)string.toUpperCase());
            "".length();
            return lIIIIlIl[2];
        }
        catch (Exception exception) {
            return lIIIIlIl[0];
        }
    }

    private static boolean llIIIIIll(int n) {
        return n != 0;
    }

    @Override
    public void removePacket(Player player) {
        if (V1_8_R3.llIIIIIlI(this.injected.contains(player) ? 1 : 0)) {
            return;
        }
        Channel channel = ((CraftPlayer)player).getHandle().playerConnection.networkManager.channel;
        channel.eventLoop().submit(() -> channel.pipeline().remove(player.getName()));
        "".length();
    }

    @Override
    public void sendTitle(Player player, String string, String string2, int n, int n2, int n3) {
        PacketPlayOutTitle packetPlayOutTitle;
        IChatBaseComponent iChatBaseComponent;
        PlayerConnection playerConnection = ((CraftPlayer)player).getHandle().playerConnection;
        PacketPlayOutTitle packetPlayOutTitle2 = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TIMES, null, n, n2, n3);
        playerConnection.sendPacket((Packet)packetPlayOutTitle2);
        if (V1_8_R3.llIIIIIIl(string2)) {
            string2 = ChatColor.translateAlternateColorCodes((char)lIIIIlIl[1], (String)string2);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(llllIlI[lIIIIlIl[3]]).append(string2).append(llllIlI[lIIIIlIl[4]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.SUBTITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
        if (V1_8_R3.llIIIIIIl(string)) {
            string = ChatColor.translateAlternateColorCodes((char)lIIIIlIl[1], (String)string);
            iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(llllIlI[lIIIIlIl[5]]).append(string).append(llllIlI[lIIIIlIl[6]])));
            packetPlayOutTitle = new PacketPlayOutTitle(PacketPlayOutTitle.EnumTitleAction.TITLE, iChatBaseComponent);
            playerConnection.sendPacket((Packet)packetPlayOutTitle);
        }
    }

    @Override
    public void destroyEntity(Entity entity) {
        int[] nArray = new int[lIIIIlIl[2]];
        nArray[V1_8_R3.lIIIIlIl[0]] = entity.getEntityId();
        PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
        entity.getWorld().getPlayers().forEach(player -> ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy));
    }

    @Override
    public void sendActionBar(Player player, String string) {
        IChatBaseComponent iChatBaseComponent = IChatBaseComponent.ChatSerializer.a((String)String.valueOf(new StringBuilder().append(llllIlI[lIIIIlIl[0]]).append(ChatColor.translateAlternateColorCodes((char)lIIIIlIl[1], (String)string)).append(llllIlI[lIIIIlIl[2]])));
        PacketPlayOutChat packetPlayOutChat = new PacketPlayOutChat(iChatBaseComponent, lIIIIlIl[3]);
        ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutChat);
    }

    private static boolean llIIIllIl(int n, int n2) {
        return n < n2;
    }

    @Override
    public boolean isParticle(String string) {
        try {
            EnumParticle.valueOf((String)string.toUpperCase());
            "".length();
            return lIIIIlIl[2];
        }
        catch (Exception exception) {
            return lIIIIlIl[0];
        }
    }
}

