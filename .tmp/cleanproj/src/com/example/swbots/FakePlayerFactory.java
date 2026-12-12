package com.example.swbots;

import com.mojang.authlib.GameProfile;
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

        MinecraftServer server = MinecraftServer.getServer();
        WorldServer world = ((CraftWorld) location.getWorld()).getHandle();
        GameProfile profile = new GameProfile(UUID.randomUUID(), name);
        PlayerInteractManager interactManager = new PlayerInteractManager(world);

        EntityPlayer npc = new EntityPlayer(server, world, profile, interactManager);
        NetworkManager networkManager = new NetworkManager(EnumProtocolDirection.SERVERBOUND);

        // No channel exists, so never let the server try to write to it.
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
        npc.aI = location.getYaw();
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
