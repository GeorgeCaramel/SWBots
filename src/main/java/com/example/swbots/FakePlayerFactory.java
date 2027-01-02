package com.example.swbots;

import com.mojang.authlib.GameProfile;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EnumProtocolDirection;
import net.minecraft.server.v1_8_R3.MinecraftServer;
import net.minecraft.server.v1_8_R3.NetworkManager;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_8_R3.PlayerConnection;
import net.minecraft.server.v1_8_R3.PlayerInteractManager;
import net.minecraft.server.v1_8_R3.WorldServer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

import java.util.UUID;

/**
 * Creates and removes v1_8_R3 fake players.
 *
 * <p>The fake player is a real {@link EntityPlayer} registered in the NMS
 * world, so the normal entity tracker sends spawn/move/equipment packets to
 * nearby players. It has no netty channel; a PlayerConnection is attached
 * with packet sending disabled so server code that talks to the bot cannot
 * queue packets or hit a null channel.</p>
 */
public final class FakePlayerFactory {

    private FakePlayerFactory() {
    }

    public static EntityPlayer create(Location location, String name) {
        if (location == null || location.getWorld() == null || name == null) {
            return null;
        }
        try {
            return create0(location, name);
        } catch (Throwable throwable) {
            // Any failure here (missing NMS internals, netty quirks, ...) is
            // reported as a recoverable spawn failure by BotManager instead of
            // crashing the calling command.
            Bukkit.getLogger().warning("[SkyWarsBots] Failed to create bot " + name
                    + ": " + throwable);
            return null;
        }
    }

    private static EntityPlayer create0(Location location, String name) {
        MinecraftServer server = MinecraftServer.getServer();
        WorldServer world = ((CraftWorld) location.getWorld()).getHandle();
        GameProfile profile = new GameProfile(UUID.randomUUID(), name);
        PlayerInteractManager interactManager = new PlayerInteractManager(world);

        EntityPlayer npc = new EntityPlayer(server, world, profile, interactManager);
        NetworkManager networkManager = new NetworkManager(EnumProtocolDirection.SERVERBOUND);

        // A fake player has no socket, but CraftPlayer#teleport ->
        // PlayerConnection#isDisconnected dereferences networkManager.channel:
        // with a null channel every teleport attempt (HSkyWars start task,
        // lobby/void handling, game end) throws NPE and aborts the calling
        // loop, leaving cages in place and players stuck. An open
        // EmbeddedChannel passes those checks; no IO flows through it because
        // sendPacket below is overridden. A no-op handler is required because
        // EmbeddedChannel rejects an empty handler list.
        networkManager.channel = new EmbeddedChannel(new ChannelInboundHandlerAdapter());

        // No channel writes happen, so never let the server queue packets.
        npc.playerConnection = new PlayerConnection(server, networkManager, npc) {
            @Override
            public void sendPacket(Packet packet) {
                // Intentionally ignored: a fake player has no client.
            }

            @Override
            public void disconnect(String reason) {
                // Intentionally ignored.
            }
        };

        npc.setLocation(location.getX(), location.getY(), location.getZ(),
                location.getYaw(), location.getPitch());
        npc.yaw = location.getYaw();
        npc.pitch = location.getPitch();
        npc.aK = location.getYaw();
        npc.setHealth(20.0F);
        npc.setSneaking(false);

        // The client needs a tab-list entry to resolve the name and skin.
        // Send it before the tracker emits the named entity spawn packet.
        broadcastPlayerInfo(npc, PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER);

        // Adding to the world registers the entity with the tracker so nearby
        // real players receive the player spawn packet.
        world.addEntity(npc);
        npc.setPosition(location.getX(), location.getY(), location.getZ());
        return npc;
    }

    /**
     * Teleports a fake player to a location, including across worlds.
     *
     * <p>A fake player has no network connection, so the pending teleport of
     * {@code CraftPlayer#teleport} is never confirmed by a client movement
     * packet and the entity would never move. This method updates the entity
     * position directly and re-registers it with the target world's tracker.</p>
     */
    public static void teleport(EntityPlayer npc, Location to) {
        if (npc == null || npc.dead || to == null || to.getWorld() == null) {
            return;
        }
        WorldServer target = ((CraftWorld) to.getWorld()).getHandle();
        if (npc.world != target) {
            npc.world.removeEntity(npc);
            npc.world = target;
            npc.playerInteractManager.world = target;
            target.addEntity(npc);
        }
        npc.setPositionRotation(to.getX(), to.getY(), to.getZ(),
                to.getYaw(), to.getPitch());
        npc.aK = to.getYaw();
    }

    public static void remove(EntityPlayer npc) {
        if (npc == null) {
            return;
        }
        broadcastPlayerInfo(npc, PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER);
        npc.dead = true;
        if (npc.world != null) {
            npc.world.removeEntity(npc);
        }
    }

    private static void broadcastPlayerInfo(EntityPlayer npc,
                                            PacketPlayOutPlayerInfo.EnumPlayerInfoAction action) {
        PacketPlayOutPlayerInfo packet = new PacketPlayOutPlayerInfo(action, npc);
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.getName().equals(npc.getName())) {
                continue;
            }
            ((CraftPlayer) player).getHandle().playerConnection.sendPacket(packet);
        }
    }
}
