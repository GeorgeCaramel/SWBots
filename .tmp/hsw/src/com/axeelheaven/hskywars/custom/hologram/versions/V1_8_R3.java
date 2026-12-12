/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.AxisAlignedBB
 *  net.minecraft.server.v1_8_R3.EntityArmorStand
 *  net.minecraft.server.v1_8_R3.EntityLiving
 *  net.minecraft.server.v1_8_R3.MovingObjectPosition
 *  net.minecraft.server.v1_8_R3.Packet
 *  net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityLiving
 *  net.minecraft.server.v1_8_R3.Vec3D
 *  net.minecraft.server.v1_8_R3.World
 *  net.minecraft.server.v1_8_R3.WorldServer
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.craftbukkit.v1_8_R3.CraftWorld
 *  org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer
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
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.EntityArmorStand;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.MovingObjectPosition;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_8_R3.Vec3D;
import net.minecraft.server.v1_8_R3.World;
import net.minecraft.server.v1_8_R3.WorldServer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_8_R3
implements Hologram {
    private final /* synthetic */ HashMap<Player, List<EntityArmorStand>> render;
    private final /* synthetic */ HashMap<Player, List<String>> lastLines;
    private /* synthetic */ Location location;
    private final /* synthetic */ HashMap<Player, List<Integer>> ids;
    private final /* synthetic */ HashMap<Player, List<String>> lines;
    private static final /* synthetic */ String[] lllIIIIl;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ List<Player> contains;
    private static final /* synthetic */ int[] lllIIIll;
    private final /* synthetic */ HashMap<String, Object> data;

    private static boolean lIIlIllIII(int n) {
        return n > 0;
    }

    @Override
    public void delete() {
        this.plugin.getHologramManager().getHolograms().remove(this.location);
        "".length();
        this.contains.forEach(this::delete);
    }

    @Override
    public Hologram update(Player player) {
        if (!V1_8_R3.lIIlIlIlll(this.contains.contains(player) ? 1 : 0) || V1_8_R3.lIIlIlIllI(this.render.containsKey(player) ? 1 : 0)) {
            return this;
        }
        if (V1_8_R3.lIIlIlIlll(this.lastLines.containsKey(player) ? 1 : 0) && V1_8_R3.lIIlIlIlll(this.lines.containsKey(player) ? 1 : 0) && V1_8_R3.lIIlIlIllI(this.lastLines.get(player).equals(this.lines.get(player)) ? 1 : 0)) {
            if (V1_8_R3.lIIlIlllIl(this.lastLines.get(player).size(), this.lines.get(player).size())) {
                WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
                int n = lllIIIll[0];
                while (V1_8_R3.lIIlIllllI(n, this.lines.get(player).size())) {
                    EntityArmorStand entityArmorStand = this.render.get(player).get(n);
                    String string = this.lines.get(player).get(n);
                    if (V1_8_R3.lIIlIlllll(entityArmorStand)) {
                        if (V1_8_R3.lIIlIlIlll(entityArmorStand.getCustomName().equals(string) ? 1 : 0)) {
                            "".length();
                            if (-"  ".length() >= 0) {
                                return null;
                            }
                        } else {
                            EntityArmorStand entityArmorStand2;
                            int[] nArray = new int[lllIIIll[1]];
                            nArray[V1_8_R3.lllIIIll[0]] = entityArmorStand.getId();
                            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutEntityDestroy(nArray));
                            Location location = this.location.clone();
                            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
                            "".length();
                            if (V1_8_R3.lIIlIllIII(n)) {
                                entityArmorStand2 = this.render.get(player).get(n - lllIIIll[1]);
                                location = new Location((org.bukkit.World)entityArmorStand2.world.getWorld(), entityArmorStand2.locX, entityArmorStand2.locY, entityArmorStand2.locZ);
                            }
                            location.setY(location.getY() - 0.3);
                            entityArmorStand2 = new EntityArmorStand((World)worldServer);
                            entityArmorStand2.setCustomName(this.plugin.text(player, string));
                            entityArmorStand2.setCustomNameVisible(lllIIIll[1]);
                            entityArmorStand2.setInvisible(lllIIIll[1]);
                            entityArmorStand2.setSmall(lllIIIll[1]);
                            entityArmorStand2.setArms(lllIIIll[0]);
                            entityArmorStand2.setGravity(lllIIIll[1]);
                            entityArmorStand2.setBasePlate(lllIIIll[0]);
                            V1_8_R3.setValue(entityArmorStand2);
                            entityArmorStand2.a((AxisAlignedBB)new NullBoundingBox());
                            entityArmorStand2.onGround = lllIIIll[1];
                            entityArmorStand2.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
                            if (V1_8_R3.lIIlIlIllI(string.isEmpty() ? 1 : 0)) {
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
                    if ((0x30 ^ 0x29 ^ (0xAA ^ 0xB7)) == (142 + 72 - 18 + 0 ^ 22 + 112 - -54 + 4)) continue;
                    return null;
                }
                this.lastLines.put(player, new ArrayList(this.lines.get(player)));
                "".length();
                "".length();
                if ("   ".length() == -" ".length()) {
                    return null;
                }
            } else {
                this.delete(player).display(player);
                "".length();
            }
        }
        return this;
    }

    private static boolean lIIlIlllIl(int n, int n2) {
        return n == n2;
    }

    @Override
    public HashMap<Player, List<Integer>> getIDS() {
        return this.ids;
    }

    @Override
    public List<Player> getRender() {
        return this.contains;
    }

    @Override
    public void setLocation(Location location) {
        this.location = location.clone().add(0.0, -2.0, 0.0);
    }

    @Override
    public List<String> getLines(Player player) {
        if (V1_8_R3.lIIlIlIllI(this.lines.containsKey(player) ? 1 : 0)) {
            return null;
        }
        return this.lines.get(player);
    }

    private static boolean lIIlIlIllI(int n) {
        return n == 0;
    }

    private static boolean lIIlIllllI(int n, int n2) {
        return n < n2;
    }

    @Override
    public Hologram display(Player player) {
        if (V1_8_R3.lIIlIlIllI(this.render.containsKey(player) ? 1 : 0)) {
            this.render.put(player, new ArrayList());
            "".length();
        }
        if (V1_8_R3.lIIlIlIllI(this.ids.containsKey(player) ? 1 : 0)) {
            this.ids.put(player, new ArrayList());
            "".length();
        }
        if (V1_8_R3.lIIlIlIllI(this.lines.containsKey(player) ? 1 : 0)) {
            this.contains.remove(player);
            "".length();
            return this;
        }
        int n = lllIIIll[0];
        this.render.get(player).clear();
        this.ids.get(player).clear();
        WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
        Iterator<String> iterator = this.lines.get(player).iterator();
        while (V1_8_R3.lIIlIlIlll(iterator.hasNext() ? 1 : 0)) {
            EntityArmorStand entityArmorStand;
            String string = iterator.next();
            Location location = this.location.clone();
            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
            "".length();
            if (V1_8_R3.lIIlIllIII(n)) {
                entityArmorStand = this.render.get(player).get(n - lllIIIll[1]);
                location = new Location((org.bukkit.World)entityArmorStand.world.getWorld(), entityArmorStand.locX, entityArmorStand.locY, entityArmorStand.locZ);
            }
            location.setY(location.getY() - 0.3);
            entityArmorStand = new EntityArmorStand((World)worldServer);
            entityArmorStand.setCustomName(this.plugin.text(player, string));
            entityArmorStand.setCustomNameVisible(lllIIIll[1]);
            entityArmorStand.setInvisible(lllIIIll[1]);
            entityArmorStand.setSmall(lllIIIll[1]);
            entityArmorStand.setArms(lllIIIll[0]);
            entityArmorStand.setGravity(lllIIIll[1]);
            entityArmorStand.setBasePlate(lllIIIll[0]);
            V1_8_R3.setValue(entityArmorStand);
            entityArmorStand.a((AxisAlignedBB)new NullBoundingBox());
            entityArmorStand.onGround = lllIIIll[1];
            entityArmorStand.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
            if (V1_8_R3.lIIlIlIllI(string.isEmpty() ? 1 : 0)) {
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSpawnEntityLiving((EntityLiving)entityArmorStand));
            }
            this.render.get(player).add(entityArmorStand);
            "".length();
            this.ids.get(player).add(entityArmorStand.getId());
            "".length();
            ++n;
            "".length();
            if (" ".length() != "   ".length()) continue;
            return null;
        }
        this.lastLines.put(player, new ArrayList(this.lines.get(player)));
        "".length();
        return this;
    }

    private static boolean lIIlIlllll(Object object) {
        return object != null;
    }

    static {
        V1_8_R3.lIIlIlIlIl();
        V1_8_R3.lIIlIlIIIl();
    }

    @Override
    public Hologram delete(Player player) {
        if (V1_8_R3.lIIlIlIlll(this.render.containsKey(player) ? 1 : 0)) {
            this.render.get(player).forEach(entityArmorStand -> {
                int[] nArray = new int[lllIIIll[1]];
                nArray[V1_8_R3.lllIIIll[0]] = entityArmorStand.getId();
                PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy);
            });
            this.render.get(player).clear();
        }
        return this;
    }

    @Override
    public HashMap<String, Object> getData() {
        return this.data;
    }

    private static void lIIlIlIIIl() {
        lllIIIIl = new String[lllIIIll[1]];
        V1_8_R3.lllIIIIl[V1_8_R3.lllIIIll[0]] = V1_8_R3.lIIlIlIIII("T2m+iVwjvj4=", "NtrpZ");
    }

    private static void lIIlIlIlIl() {
        lllIIIll = new int[5];
        V1_8_R3.lllIIIll[0] = (108 + 19 - 85 + 95 ^ 158 + 17 - -1 + 5) & (0x2C ^ 0x35 ^ (0xD ^ 0x28) ^ -" ".length());
        V1_8_R3.lllIIIll[1] = " ".length();
        V1_8_R3.lllIIIll[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
        V1_8_R3.lllIIIll[3] = 0xFD ^ 0xB4 ^ (0xD9 ^ 0x98);
        V1_8_R3.lllIIIll[4] = "  ".length();
    }

    public V1_8_R3(HSkyWars hSkyWars, Location location) {
        this.plugin = hSkyWars;
        this.location = location.clone();
        this.render = new HashMap();
        this.lines = new HashMap();
        this.lastLines = new HashMap();
        this.ids = new HashMap();
        this.data = new HashMap();
        this.contains = new ArrayList<Player>();
    }

    @Override
    public Location getLocation() {
        return this.location;
    }

    private static String lIIlIlIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIIll[3]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIIll[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIIlIlIlll(int n) {
        return n != 0;
    }

    private static void setValue(Object object) {
        try {
            Field field = object.getClass().getDeclaredField(lllIIIIl[lllIIIll[0]]);
            field.setAccessible(lllIIIll[1]);
            field.set(object, lllIIIll[2]);
            "".length();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if ("  ".length() == ((0x62 ^ 0x2D) & ~(0x68 ^ 0x27))) {
            return;
        }
    }

    @Override
    public Hologram setLines(Player player, List<String> list) {
        if (V1_8_R3.lIIlIlllll(list)) {
            this.lines.put(player, new ArrayList<String>(list));
            "".length();
        }
        return this;
    }

    static class NullBoundingBox
    extends AxisAlignedBB {
        private static final /* synthetic */ int[] lIIlIlIIIl;

        public AxisAlignedBB shrink(double d, double d2, double d3) {
            return this;
        }

        public double c(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB c(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB a(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB grow(double d, double d2, double d3) {
            return this;
        }

        public double a(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public boolean a(Vec3D vec3D) {
            return lIIlIlIIIl[0];
        }

        public double b(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public double a() {
            return 0.0;
        }

        public boolean b(AxisAlignedBB axisAlignedBB) {
            return lIIlIlIIIl[0];
        }

        public AxisAlignedBB a(AxisAlignedBB axisAlignedBB) {
            return this;
        }

        private static void llIlllIIllI() {
            lIIlIlIIIl = new int[1];
            NullBoundingBox.lIIlIlIIIl[0] = (0x55 ^ 2) & ~(0xE ^ 0x59);
        }

        public MovingObjectPosition a(Vec3D vec3D, Vec3D vec3D2) {
            return super.a(vec3D, vec3D2);
        }

        public NullBoundingBox() {
            super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }

        static {
            NullBoundingBox.llIlllIIllI();
        }
    }
}

