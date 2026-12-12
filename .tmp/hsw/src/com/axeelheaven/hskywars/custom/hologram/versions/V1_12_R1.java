/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_12_R1.AxisAlignedBB
 *  net.minecraft.server.v1_12_R1.EntityArmorStand
 *  net.minecraft.server.v1_12_R1.EntityLiving
 *  net.minecraft.server.v1_12_R1.Packet
 *  net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_12_R1.PacketPlayOutSpawnEntityLiving
 *  net.minecraft.server.v1_12_R1.Vec3D
 *  net.minecraft.server.v1_12_R1.World
 *  net.minecraft.server.v1_12_R1.WorldServer
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.craftbukkit.v1_12_R1.CraftWorld
 *  org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer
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
import net.minecraft.server.v1_12_R1.AxisAlignedBB;
import net.minecraft.server.v1_12_R1.EntityArmorStand;
import net.minecraft.server.v1_12_R1.EntityLiving;
import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_12_R1.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_12_R1.Vec3D;
import net.minecraft.server.v1_12_R1.WorldServer;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_12_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_12_R1
implements Hologram {
    private final /* synthetic */ HashMap<Player, List<String>> lastLines;
    private final /* synthetic */ HashMap<Player, List<EntityArmorStand>> render;
    private final /* synthetic */ List<Player> contains;
    private /* synthetic */ Location location;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Player, List<String>> lines;
    private final /* synthetic */ HashMap<Player, List<Integer>> ids;
    private static final /* synthetic */ int[] lIIIlIlIII;
    private static final /* synthetic */ String[] lIIIlIIlll;
    private final /* synthetic */ HashMap<String, Object> data;

    @Override
    public Hologram delete(Player player) {
        if (V1_12_R1.llIlIIIlIIl(this.render.containsKey(player) ? 1 : 0)) {
            this.render.get(player).forEach(entityArmorStand -> {
                int[] nArray = new int[lIIIlIlIII[1]];
                nArray[V1_12_R1.lIIIlIlIII[0]] = entityArmorStand.getId();
                PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy);
            });
            this.render.get(player).clear();
        }
        return this;
    }

    private static boolean llIlIIIlIlI(int n) {
        return n > 0;
    }

    static {
        V1_12_R1.llIlIIIIlll();
        V1_12_R1.llIlIIIIllI();
    }

    @Override
    public HashMap<Player, List<Integer>> getIDS() {
        return this.ids;
    }

    @Override
    public List<String> getLines(Player player) {
        if (V1_12_R1.llIlIIIlIII(this.lines.containsKey(player) ? 1 : 0)) {
            return null;
        }
        return this.lines.get(player);
    }

    private static boolean llIlIIlIIIl(Object object) {
        return object != null;
    }

    private static void llIlIIIIlll() {
        lIIIlIlIII = new int[5];
        V1_12_R1.lIIIlIlIII[0] = (23 + 45 - 0 + 64 ^ 11 + 84 - 22 + 74) & (0x23 ^ 0x19 ^ (5 ^ 0x28) ^ -" ".length());
        V1_12_R1.lIIIlIlIII[1] = " ".length();
        V1_12_R1.lIIIlIlIII[2] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        V1_12_R1.lIIIlIlIII[3] = 0x7E ^ 0x76;
        V1_12_R1.lIIIlIlIII[4] = "  ".length();
    }

    private static boolean llIlIIIlIII(int n) {
        return n == 0;
    }

    @Override
    public Location getLocation() {
        return this.location;
    }

    @Override
    public Hologram update(Player player) {
        if (!V1_12_R1.llIlIIIlIIl(this.contains.contains(player) ? 1 : 0) || V1_12_R1.llIlIIIlIII(this.render.containsKey(player) ? 1 : 0)) {
            return this;
        }
        if (V1_12_R1.llIlIIIlIIl(this.lastLines.containsKey(player) ? 1 : 0) && V1_12_R1.llIlIIIlIIl(this.lines.containsKey(player) ? 1 : 0) && V1_12_R1.llIlIIIlIII(this.lastLines.get(player).equals(this.lines.get(player)) ? 1 : 0)) {
            if (V1_12_R1.llIlIIIllll(this.lastLines.get(player).size(), this.lines.get(player).size())) {
                WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
                int n = lIIIlIlIII[0];
                while (V1_12_R1.llIlIIlIIII(n, this.lines.get(player).size())) {
                    EntityArmorStand entityArmorStand = this.render.get(player).get(n);
                    String string = this.lines.get(player).get(n);
                    if (V1_12_R1.llIlIIlIIIl(entityArmorStand)) {
                        if (V1_12_R1.llIlIIIlIIl(entityArmorStand.getCustomName().equals(string) ? 1 : 0)) {
                            "".length();
                            if (-" ".length() >= "   ".length()) {
                                return null;
                            }
                        } else {
                            EntityArmorStand entityArmorStand2;
                            int[] nArray = new int[lIIIlIlIII[1]];
                            nArray[V1_12_R1.lIIIlIlIII[0]] = entityArmorStand.getId();
                            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutEntityDestroy(nArray));
                            Location location = this.location.clone();
                            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
                            "".length();
                            if (V1_12_R1.llIlIIIlIlI(n)) {
                                entityArmorStand2 = this.render.get(player).get(n - lIIIlIlIII[1]);
                                location = new Location((World)entityArmorStand2.world.getWorld(), entityArmorStand2.locX, entityArmorStand2.locY, entityArmorStand2.locZ);
                            }
                            location.setY(location.getY() - 0.3);
                            entityArmorStand2 = new EntityArmorStand((net.minecraft.server.v1_12_R1.World)worldServer);
                            entityArmorStand2.setCustomName(this.plugin.text(player, string));
                            entityArmorStand2.setCustomNameVisible(lIIIlIlIII[1]);
                            entityArmorStand2.setInvisible(lIIIlIlIII[1]);
                            entityArmorStand2.setSmall(lIIIlIlIII[1]);
                            entityArmorStand2.setArms(lIIIlIlIII[0]);
                            entityArmorStand2.setNoGravity(lIIIlIlIII[1]);
                            entityArmorStand2.setBasePlate(lIIIlIlIII[0]);
                            V1_12_R1.setValue(entityArmorStand2);
                            entityArmorStand2.a((AxisAlignedBB)new NullBoundingBox());
                            entityArmorStand2.onGround = lIIIlIlIII[1];
                            entityArmorStand2.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
                            if (V1_12_R1.llIlIIIlIII(string.isEmpty() ? 1 : 0)) {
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
                    if ((0xC2 ^ 0xC6) > 0) continue;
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

    @Override
    public Hologram display(Player player) {
        if (V1_12_R1.llIlIIIlIII(this.render.containsKey(player) ? 1 : 0)) {
            this.render.put(player, new ArrayList());
            "".length();
        }
        if (V1_12_R1.llIlIIIlIII(this.ids.containsKey(player) ? 1 : 0)) {
            this.ids.put(player, new ArrayList());
            "".length();
        }
        if (V1_12_R1.llIlIIIlIII(this.lines.containsKey(player) ? 1 : 0)) {
            this.contains.remove(player);
            "".length();
            return this;
        }
        int n = lIIIlIlIII[0];
        this.render.get(player).clear();
        this.ids.get(player).clear();
        WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
        Iterator<String> iterator = this.lines.get(player).iterator();
        while (V1_12_R1.llIlIIIlIIl(iterator.hasNext() ? 1 : 0)) {
            EntityArmorStand entityArmorStand;
            String string = iterator.next();
            Location location = this.location.clone();
            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
            "".length();
            if (V1_12_R1.llIlIIIlIlI(n)) {
                entityArmorStand = this.render.get(player).get(n - lIIIlIlIII[1]);
                location = new Location((World)entityArmorStand.world.getWorld(), entityArmorStand.locX, entityArmorStand.locY, entityArmorStand.locZ);
            }
            location.setY(location.getY() - 0.3);
            entityArmorStand = new EntityArmorStand((net.minecraft.server.v1_12_R1.World)worldServer);
            entityArmorStand.setCustomName(this.plugin.text(player, string));
            entityArmorStand.setCustomNameVisible(lIIIlIlIII[1]);
            entityArmorStand.setInvisible(lIIIlIlIII[1]);
            entityArmorStand.setSmall(lIIIlIlIII[1]);
            entityArmorStand.setArms(lIIIlIlIII[0]);
            entityArmorStand.setNoGravity(lIIIlIlIII[1]);
            entityArmorStand.setBasePlate(lIIIlIlIII[0]);
            V1_12_R1.setValue(entityArmorStand);
            entityArmorStand.a((AxisAlignedBB)new NullBoundingBox());
            entityArmorStand.onGround = lIIIlIlIII[1];
            entityArmorStand.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
            if (V1_12_R1.llIlIIIlIII(string.isEmpty() ? 1 : 0)) {
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSpawnEntityLiving((EntityLiving)entityArmorStand));
            }
            this.render.get(player).add(entityArmorStand);
            "".length();
            this.ids.get(player).add(entityArmorStand.getId());
            "".length();
            ++n;
            "".length();
            if (" ".length() > 0) continue;
            return null;
        }
        this.lastLines.put(player, new ArrayList(this.lines.get(player)));
        "".length();
        return this;
    }

    @Override
    public void delete() {
        this.plugin.getHologramManager().getHolograms().remove(this.location);
        "".length();
        this.contains.forEach(this::delete);
    }

    @Override
    public HashMap<String, Object> getData() {
        return this.data;
    }

    private static void llIlIIIIllI() {
        lIIIlIIlll = new String[lIIIlIlIII[1]];
        V1_12_R1.lIIIlIIlll[V1_12_R1.lIIIlIlIII[0]] = V1_12_R1.llIlIIIIlIl("NleYBmNMU/I=", "ZtPDf");
    }

    @Override
    public List<Player> getRender() {
        return this.contains;
    }

    public V1_12_R1(HSkyWars hSkyWars, Location location) {
        this.plugin = hSkyWars;
        this.location = location.clone();
        this.render = new HashMap();
        this.lines = new HashMap();
        this.lastLines = new HashMap();
        this.ids = new HashMap();
        this.data = new HashMap();
        this.contains = new ArrayList<Player>();
    }

    private static boolean llIlIIIlIIl(int n) {
        return n != 0;
    }

    private static void setValue(Object object) {
        try {
            Field field = object.getClass().getDeclaredField(lIIIlIIlll[lIIIlIlIII[0]]);
            field.setAccessible(lIIIlIlIII[1]);
            field.set(object, lIIIlIlIII[2]);
            "".length();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if ("   ".length() < 0) {
            return;
        }
    }

    private static boolean llIlIIlIIII(int n, int n2) {
        return n < n2;
    }

    @Override
    public Hologram setLines(Player player, List<String> list) {
        if (V1_12_R1.llIlIIlIIIl(list)) {
            this.lines.put(player, new ArrayList<String>(list));
            "".length();
        }
        return this;
    }

    @Override
    public void setLocation(Location location) {
        this.location = location.clone().add(0.0, -2.0, 0.0);
    }

    private static String llIlIIIIlIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIlIlIII[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIlIlIII[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llIlIIIllll(int n, int n2) {
        return n == n2;
    }

    static class NullBoundingBox
    extends AxisAlignedBB {
        public AxisAlignedBB shrink(double d, double d2, double d3) {
            return this;
        }

        public double c(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB b(AxisAlignedBB axisAlignedBB) {
            return axisAlignedBB;
        }

        public AxisAlignedBB a(AxisAlignedBB axisAlignedBB) {
            return this;
        }

        public AxisAlignedBB grow(double d, double d2, double d3) {
            return this;
        }

        public double b(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB a(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB c(double d, double d2, double d3) {
            return this;
        }

        public double a(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public NullBoundingBox() {
            super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }

        public double a() {
            return 0.0;
        }

        public AxisAlignedBB a(Vec3D vec3D) {
            return this;
        }
    }
}

