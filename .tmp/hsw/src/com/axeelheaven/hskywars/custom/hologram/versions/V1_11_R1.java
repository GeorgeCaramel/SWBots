/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_11_R1.AxisAlignedBB
 *  net.minecraft.server.v1_11_R1.EntityArmorStand
 *  net.minecraft.server.v1_11_R1.EntityLiving
 *  net.minecraft.server.v1_11_R1.Packet
 *  net.minecraft.server.v1_11_R1.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_11_R1.PacketPlayOutSpawnEntityLiving
 *  net.minecraft.server.v1_11_R1.Vec3D
 *  net.minecraft.server.v1_11_R1.World
 *  net.minecraft.server.v1_11_R1.WorldServer
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.craftbukkit.v1_11_R1.CraftWorld
 *  org.bukkit.craftbukkit.v1_11_R1.entity.CraftPlayer
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.hologram.versions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.server.v1_11_R1.AxisAlignedBB;
import net.minecraft.server.v1_11_R1.EntityArmorStand;
import net.minecraft.server.v1_11_R1.EntityLiving;
import net.minecraft.server.v1_11_R1.Packet;
import net.minecraft.server.v1_11_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_11_R1.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_11_R1.Vec3D;
import net.minecraft.server.v1_11_R1.World;
import net.minecraft.server.v1_11_R1.WorldServer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_11_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_11_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_11_R1
implements Hologram {
    private static final /* synthetic */ int[] lIIllllI;
    private final /* synthetic */ HashMap<Player, List<Integer>> ids;
    private final /* synthetic */ HashMap<Player, List<String>> lines;
    private /* synthetic */ Location location;
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ String[] lIIllIlI;
    private final /* synthetic */ List<Player> contains;
    private final /* synthetic */ HashMap<Player, List<String>> lastLines;
    private final /* synthetic */ HashMap<String, Object> data;
    private final /* synthetic */ HashMap<Player, List<EntityArmorStand>> render;

    @Override
    public Location getLocation() {
        return this.location;
    }

    private static String llIlllIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIllllI[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIllllI[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lllIIIIlI(int n) {
        return n != 0;
    }

    private static void llIlllIIl() {
        lIIllIlI = new String[lIIllllI[1]];
        V1_11_R1.lIIllIlI[V1_11_R1.lIIllllI[0]] = V1_11_R1.llIlllIII("LidABnBXY0c=", "zLNOe");
    }

    @Override
    public HashMap<Player, List<Integer>> getIDS() {
        return this.ids;
    }

    private static void setValue(Object object) {
        try {
            Field field = object.getClass().getDeclaredField(lIIllIlI[lIIllllI[0]]);
            field.setAccessible(lIIllllI[1]);
            field.set(object, lIIllllI[2]);
            "".length();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (((0xD1 ^ 0xC0) & ~(0x81 ^ 0x90)) != 0) {
            return;
        }
    }

    @Override
    public void setLocation(Location location) {
        this.location = location.clone().add(0.0, -2.0, 0.0);
    }

    private static boolean lllIIlIlI(int n, int n2) {
        return n < n2;
    }

    @Override
    public HashMap<String, Object> getData() {
        return this.data;
    }

    @Override
    public Hologram delete(Player player) {
        if (V1_11_R1.lllIIIIlI(this.render.containsKey(player) ? 1 : 0)) {
            this.render.get(player).forEach(entityArmorStand -> {
                int[] nArray = new int[lIIllllI[1]];
                nArray[V1_11_R1.lIIllllI[0]] = entityArmorStand.getId();
                PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy);
            });
            this.render.get(player).clear();
        }
        return this;
    }

    public V1_11_R1(HSkyWars hSkyWars, Location location) {
        this.plugin = hSkyWars;
        this.location = location.clone();
        this.render = new HashMap();
        this.lines = new HashMap();
        this.lastLines = new HashMap();
        this.ids = new HashMap();
        this.data = new HashMap();
        this.contains = new ArrayList<Player>();
    }

    private static boolean lllIIlIIl(int n, int n2) {
        return n == n2;
    }

    @Override
    public Hologram update(Player player) {
        if (!V1_11_R1.lllIIIIlI(this.contains.contains(player) ? 1 : 0) || V1_11_R1.llIllllll(this.render.containsKey(player) ? 1 : 0)) {
            return this;
        }
        if (V1_11_R1.lllIIIIlI(this.lastLines.containsKey(player) ? 1 : 0) && V1_11_R1.lllIIIIlI(this.lines.containsKey(player) ? 1 : 0) && V1_11_R1.llIllllll(this.lastLines.get(player).equals(this.lines.get(player)) ? 1 : 0)) {
            if (V1_11_R1.lllIIlIIl(this.lastLines.get(player).size(), this.lines.get(player).size())) {
                WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
                int n = lIIllllI[0];
                while (V1_11_R1.lllIIlIlI(n, this.lines.get(player).size())) {
                    EntityArmorStand entityArmorStand = this.render.get(player).get(n);
                    String string = this.lines.get(player).get(n);
                    if (V1_11_R1.lllIIlIll(entityArmorStand)) {
                        if (V1_11_R1.lllIIIIlI(entityArmorStand.getCustomName().equals(string) ? 1 : 0)) {
                            "".length();
                            if ("   ".length() <= 0) {
                                return null;
                            }
                        } else {
                            EntityArmorStand entityArmorStand2;
                            int[] nArray = new int[lIIllllI[1]];
                            nArray[V1_11_R1.lIIllllI[0]] = entityArmorStand.getId();
                            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutEntityDestroy(nArray));
                            Location location = this.location.clone();
                            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
                            "".length();
                            if (V1_11_R1.lllIIIllI(n)) {
                                entityArmorStand2 = this.render.get(player).get(n - lIIllllI[1]);
                                location = new Location((org.bukkit.World)entityArmorStand2.world.getWorld(), entityArmorStand2.locX, entityArmorStand2.locY, entityArmorStand2.locZ);
                            }
                            location.setY(location.getY() - 0.3);
                            entityArmorStand2 = new EntityArmorStand((World)worldServer);
                            entityArmorStand2.setCustomName(this.plugin.text(player, string));
                            entityArmorStand2.setCustomNameVisible(lIIllllI[1]);
                            entityArmorStand2.setInvisible(lIIllllI[1]);
                            entityArmorStand2.setSmall(lIIllllI[1]);
                            entityArmorStand2.setArms(lIIllllI[0]);
                            entityArmorStand2.setNoGravity(lIIllllI[1]);
                            entityArmorStand2.setBasePlate(lIIllllI[0]);
                            V1_11_R1.setValue(entityArmorStand2);
                            entityArmorStand2.a((AxisAlignedBB)new NullBoundingBox());
                            entityArmorStand2.onGround = lIIllllI[1];
                            entityArmorStand2.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
                            if (V1_11_R1.llIllllll(string.isEmpty() ? 1 : 0)) {
                                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSpawnEntityLiving((EntityLiving)entityArmorStand2));
                            }
                            this.render.get(player).set(n, entityArmorStand2);
                            "".length();
                            this.ids.get(player).set(n, entityArmorStand2.getId());
                            "".length();
                        }
                    }
                    ++n;
                    "".length();
                    if ("  ".length() > 0) continue;
                    return null;
                }
                this.lastLines.put(player, new ArrayList(this.lines.get(player)));
                "".length();
                "".length();
                if (null != null) {
                    return null;
                }
            } else {
                this.delete(player).display(player);
                "".length();
            }
        }
        return this;
    }

    private static boolean lllIIlIll(Object object) {
        return object != null;
    }

    private static boolean lllIIIllI(int n) {
        return n > 0;
    }

    @Override
    public List<String> getLines(Player player) {
        if (V1_11_R1.llIllllll(this.lines.containsKey(player) ? 1 : 0)) {
            return null;
        }
        return this.lines.get(player);
    }

    @Override
    public void delete() {
        this.plugin.getHologramManager().getHolograms().remove(this.location);
        "".length();
        this.contains.forEach(this::delete);
    }

    @Override
    public Hologram setLines(Player player, List<String> list) {
        if (V1_11_R1.lllIIlIll(list)) {
            this.lines.put(player, new ArrayList<String>(list));
            "".length();
        }
        return this;
    }

    static {
        V1_11_R1.llIllllIl();
        V1_11_R1.llIlllIIl();
    }

    @Override
    public List<Player> getRender() {
        return this.contains;
    }

    @Override
    public Hologram display(Player player) {
        if (V1_11_R1.llIllllll(this.render.containsKey(player) ? 1 : 0)) {
            this.render.put(player, new ArrayList());
            "".length();
        }
        if (V1_11_R1.llIllllll(this.ids.containsKey(player) ? 1 : 0)) {
            this.ids.put(player, new ArrayList());
            "".length();
        }
        if (V1_11_R1.llIllllll(this.lines.containsKey(player) ? 1 : 0)) {
            this.contains.remove(player);
            "".length();
            return this;
        }
        int n = lIIllllI[0];
        this.render.get(player).clear();
        this.ids.get(player).clear();
        WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
        Iterator<String> iterator = this.lines.get(player).iterator();
        while (V1_11_R1.lllIIIIlI(iterator.hasNext() ? 1 : 0)) {
            EntityArmorStand entityArmorStand;
            String string = iterator.next();
            Location location = this.location.clone();
            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
            "".length();
            if (V1_11_R1.lllIIIllI(n)) {
                entityArmorStand = this.render.get(player).get(n - lIIllllI[1]);
                location = new Location((org.bukkit.World)entityArmorStand.world.getWorld(), entityArmorStand.locX, entityArmorStand.locY, entityArmorStand.locZ);
            }
            location.setY(location.getY() - 0.3);
            entityArmorStand = new EntityArmorStand((World)worldServer);
            entityArmorStand.setCustomName(this.plugin.text(player, string));
            entityArmorStand.setCustomNameVisible(lIIllllI[1]);
            entityArmorStand.setInvisible(lIIllllI[1]);
            entityArmorStand.setSmall(lIIllllI[1]);
            entityArmorStand.setArms(lIIllllI[0]);
            entityArmorStand.setNoGravity(lIIllllI[1]);
            entityArmorStand.setBasePlate(lIIllllI[0]);
            V1_11_R1.setValue(entityArmorStand);
            entityArmorStand.a((AxisAlignedBB)new NullBoundingBox());
            entityArmorStand.onGround = lIIllllI[1];
            entityArmorStand.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
            if (V1_11_R1.llIllllll(string.isEmpty() ? 1 : 0)) {
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSpawnEntityLiving((EntityLiving)entityArmorStand));
            }
            this.render.get(player).add(entityArmorStand);
            "".length();
            this.ids.get(player).add(entityArmorStand.getId());
            "".length();
            ++n;
            "".length();
            if (" ".length() <= "  ".length()) continue;
            return null;
        }
        this.lastLines.put(player, new ArrayList(this.lines.get(player)));
        "".length();
        return this;
    }

    private static boolean llIllllll(int n) {
        return n == 0;
    }

    private static void llIllllIl() {
        lIIllllI = new int[5];
        V1_11_R1.lIIllllI[0] = (0xD7 ^ 0x93) & ~(0x12 ^ 0x56);
        V1_11_R1.lIIllllI[1] = " ".length();
        V1_11_R1.lIIllllI[2] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        V1_11_R1.lIIllllI[3] = 0x4D ^ 0x45;
        V1_11_R1.lIIllllI[4] = "  ".length();
    }

    static class NullBoundingBox
    extends AxisAlignedBB {
        public AxisAlignedBB a(Vec3D vec3D) {
            return this;
        }

        public AxisAlignedBB grow(double d, double d2, double d3) {
            return this;
        }

        public double a() {
            return 0.0;
        }

        public double c(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB shrink(double d, double d2, double d3) {
            return this;
        }

        public double a(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB b(AxisAlignedBB axisAlignedBB) {
            return axisAlignedBB;
        }

        public NullBoundingBox() {
            super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }

        public double b(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB c(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB a(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB a(AxisAlignedBB axisAlignedBB) {
            return this;
        }
    }
}

