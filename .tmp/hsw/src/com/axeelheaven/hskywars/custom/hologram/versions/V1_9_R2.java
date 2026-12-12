/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_9_R2.AxisAlignedBB
 *  net.minecraft.server.v1_9_R2.EntityArmorStand
 *  net.minecraft.server.v1_9_R2.EntityLiving
 *  net.minecraft.server.v1_9_R2.MovingObjectPosition
 *  net.minecraft.server.v1_9_R2.Packet
 *  net.minecraft.server.v1_9_R2.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_9_R2.PacketPlayOutSpawnEntityLiving
 *  net.minecraft.server.v1_9_R2.Vec3D
 *  net.minecraft.server.v1_9_R2.World
 *  net.minecraft.server.v1_9_R2.WorldServer
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.craftbukkit.v1_9_R2.CraftWorld
 *  org.bukkit.craftbukkit.v1_9_R2.entity.CraftPlayer
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.hologram.versions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.v1_9_R2.AxisAlignedBB;
import net.minecraft.server.v1_9_R2.EntityArmorStand;
import net.minecraft.server.v1_9_R2.EntityLiving;
import net.minecraft.server.v1_9_R2.MovingObjectPosition;
import net.minecraft.server.v1_9_R2.Packet;
import net.minecraft.server.v1_9_R2.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_9_R2.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_9_R2.Vec3D;
import net.minecraft.server.v1_9_R2.World;
import net.minecraft.server.v1_9_R2.WorldServer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_9_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_9_R2.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_9_R2
implements Hologram {
    private /* synthetic */ Location location;
    private final /* synthetic */ HashMap<Player, List<String>> lastLines;
    private final /* synthetic */ HashMap<Player, List<String>> lines;
    private final /* synthetic */ HashMap<Player, List<Integer>> ids;
    private final /* synthetic */ List<Player> contains;
    private static final /* synthetic */ int[] llllllIIl;
    private static final /* synthetic */ String[] llllllIII;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<String, Object> data;
    private final /* synthetic */ HashMap<Player, List<EntityArmorStand>> render;

    private static boolean llIIIIlIlll(int n, int n2) {
        return n < n2;
    }

    @Override
    public Hologram display(Player player) {
        if (V1_9_R2.llIIIIlIIll(this.render.containsKey(player) ? 1 : 0)) {
            this.render.put(player, new ArrayList());
            "".length();
        }
        if (V1_9_R2.llIIIIlIIll(this.ids.containsKey(player) ? 1 : 0)) {
            this.ids.put(player, new ArrayList());
            "".length();
        }
        if (V1_9_R2.llIIIIlIIll(this.lines.containsKey(player) ? 1 : 0)) {
            this.contains.remove(player);
            "".length();
            return this;
        }
        int n = llllllIIl[0];
        this.render.get(player).clear();
        this.ids.get(player).clear();
        WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
        Iterator<String> iterator = this.lines.get(player).iterator();
        while (V1_9_R2.llIIIIlIlII(iterator.hasNext() ? 1 : 0)) {
            EntityArmorStand entityArmorStand;
            String string = iterator.next();
            Location location = this.location.clone();
            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
            "".length();
            if (V1_9_R2.llIIIIlIlIl(n)) {
                entityArmorStand = this.render.get(player).get(n - llllllIIl[1]);
                location = new Location((org.bukkit.World)entityArmorStand.world.getWorld(), entityArmorStand.locX, entityArmorStand.locY, entityArmorStand.locZ);
            }
            location.setY(location.getY() - 0.3);
            entityArmorStand = new EntityArmorStand((World)worldServer);
            entityArmorStand.setCustomName(this.plugin.text(player, string));
            entityArmorStand.setCustomNameVisible(llllllIIl[1]);
            entityArmorStand.setInvisible(llllllIIl[1]);
            entityArmorStand.setSmall(llllllIIl[1]);
            entityArmorStand.setArms(llllllIIl[0]);
            entityArmorStand.setGravity(llllllIIl[1]);
            entityArmorStand.setBasePlate(llllllIIl[0]);
            V1_9_R2.setValue(entityArmorStand);
            entityArmorStand.a((AxisAlignedBB)new NullBoundingBox());
            entityArmorStand.onGround = llllllIIl[1];
            entityArmorStand.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
            if (V1_9_R2.llIIIIlIIll(string.isEmpty() ? 1 : 0)) {
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSpawnEntityLiving((EntityLiving)entityArmorStand));
            }
            this.render.get(player).add(entityArmorStand);
            "".length();
            this.ids.get(player).add(entityArmorStand.getId());
            "".length();
            ++n;
            "".length();
            if ("   ".length() > " ".length()) continue;
            return null;
        }
        this.lastLines.put(player, new ArrayList(this.lines.get(player)));
        "".length();
        return this;
    }

    @Override
    public Hologram update(Player player) {
        if (!V1_9_R2.llIIIIlIlII(this.contains.contains(player) ? 1 : 0) || V1_9_R2.llIIIIlIIll(this.render.containsKey(player) ? 1 : 0)) {
            return this;
        }
        if (V1_9_R2.llIIIIlIlII(this.lastLines.containsKey(player) ? 1 : 0) && V1_9_R2.llIIIIlIlII(this.lines.containsKey(player) ? 1 : 0) && V1_9_R2.llIIIIlIIll(this.lastLines.get(player).equals(this.lines.get(player)) ? 1 : 0)) {
            if (V1_9_R2.llIIIIlIllI(this.lastLines.get(player).size(), this.lines.get(player).size())) {
                WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
                int n = llllllIIl[0];
                while (V1_9_R2.llIIIIlIlll(n, this.lines.get(player).size())) {
                    EntityArmorStand entityArmorStand = this.render.get(player).get(n);
                    String string = this.lines.get(player).get(n);
                    if (V1_9_R2.llIIIIllIII(entityArmorStand)) {
                        if (V1_9_R2.llIIIIlIlII(entityArmorStand.getCustomName().equals(string) ? 1 : 0)) {
                            "".length();
                            if ("  ".length() < ((75 + 125 - 74 + 5 ^ 29 + 113 - 95 + 89) & (62 + 103 - 128 + 142 ^ 160 + 18 - 54 + 60 ^ -" ".length()))) {
                                return null;
                            }
                        } else {
                            EntityArmorStand entityArmorStand2;
                            int[] nArray = new int[llllllIIl[1]];
                            nArray[V1_9_R2.llllllIIl[0]] = entityArmorStand.getId();
                            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutEntityDestroy(nArray));
                            Location location = this.location.clone();
                            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
                            "".length();
                            if (V1_9_R2.llIIIIlIlIl(n)) {
                                entityArmorStand2 = this.render.get(player).get(n - llllllIIl[1]);
                                location = new Location((org.bukkit.World)entityArmorStand2.world.getWorld(), entityArmorStand2.locX, entityArmorStand2.locY, entityArmorStand2.locZ);
                            }
                            location.setY(location.getY() - 0.3);
                            entityArmorStand2 = new EntityArmorStand((World)worldServer);
                            entityArmorStand2.setCustomName(this.plugin.text(player, string));
                            entityArmorStand2.setCustomNameVisible(llllllIIl[1]);
                            entityArmorStand2.setInvisible(llllllIIl[1]);
                            entityArmorStand2.setSmall(llllllIIl[1]);
                            entityArmorStand2.setArms(llllllIIl[0]);
                            entityArmorStand2.setGravity(llllllIIl[1]);
                            entityArmorStand2.setBasePlate(llllllIIl[0]);
                            V1_9_R2.setValue(entityArmorStand2);
                            entityArmorStand2.a((AxisAlignedBB)new NullBoundingBox());
                            entityArmorStand2.onGround = llllllIIl[1];
                            entityArmorStand2.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
                            if (V1_9_R2.llIIIIlIIll(string.isEmpty() ? 1 : 0)) {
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
                    if ((28 + 71 - 74 + 143 ^ 149 + 134 - 110 + 0) != 0) continue;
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
    public void setLocation(Location location) {
        this.location = location.clone().add(0.0, -2.0, 0.0);
    }

    private static boolean llIIIIlIlII(int n) {
        return n != 0;
    }

    private static boolean llIIIIlIlIl(int n) {
        return n > 0;
    }

    @Override
    public Location getLocation() {
        return this.location;
    }

    static {
        V1_9_R2.llIIIIlIIlI();
        V1_9_R2.llIIIIlIIIl();
    }

    private static boolean llIIIIlIIll(int n) {
        return n == 0;
    }

    @Override
    public void delete() {
        this.plugin.getHologramManager().getHolograms().remove(this.location);
        "".length();
        this.contains.forEach(this::delete);
    }

    private static boolean llIIIIllIII(Object object) {
        return object != null;
    }

    @Override
    public List<Player> getRender() {
        return this.contains;
    }

    @Override
    public HashMap<String, Object> getData() {
        return this.data;
    }

    @Override
    public List<String> getLines(Player player) {
        if (V1_9_R2.llIIIIlIIll(this.lines.containsKey(player) ? 1 : 0)) {
            return null;
        }
        return this.lines.get(player);
    }

    public V1_9_R2(HSkyWars hSkyWars, Location location) {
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
    public HashMap<Player, List<Integer>> getIDS() {
        return this.ids;
    }

    private static void llIIIIlIIIl() {
        llllllIII = new String[llllllIIl[1]];
        V1_9_R2.llllllIII[V1_9_R2.llllllIIl[0]] = V1_9_R2.llIIIIlIIII("GzA=", "yYxoI");
    }

    private static void setValue(Object object) {
        try {
            Field field = object.getClass().getDeclaredField(llllllIII[llllllIIl[0]]);
            field.setAccessible(llllllIIl[1]);
            field.set(object, llllllIIl[2]);
            "".length();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if ("  ".length() != "  ".length()) {
            return;
        }
    }

    private static void llIIIIlIIlI() {
        llllllIIl = new int[3];
        V1_9_R2.llllllIIl[0] = " ".length() & ~" ".length();
        V1_9_R2.llllllIIl[1] = " ".length();
        V1_9_R2.llllllIIl[2] = 0xFFFFFFFF & Integer.MAX_VALUE;
    }

    @Override
    public Hologram delete(Player player) {
        if (V1_9_R2.llIIIIlIlII(this.render.containsKey(player) ? 1 : 0)) {
            this.render.get(player).forEach(entityArmorStand -> {
                int[] nArray = new int[llllllIIl[1]];
                nArray[V1_9_R2.llllllIIl[0]] = entityArmorStand.getId();
                PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy);
            });
            this.render.get(player).clear();
        }
        return this;
    }

    @Override
    public Hologram setLines(Player player, List<String> list) {
        if (V1_9_R2.llIIIIllIII(list)) {
            this.lines.put(player, new ArrayList<String>(list));
            "".length();
        }
        return this;
    }

    private static boolean llIIIIlIllI(int n, int n2) {
        return n == n2;
    }

    private static String llIIIIlIIII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llllllIIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llllllIIl[0];
        while (V1_9_R2.llIIIIlIlll(n3, n2)) {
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

    static class NullBoundingBox
    extends AxisAlignedBB {
        private static final /* synthetic */ int[] lllIlII;

        static {
            NullBoundingBox.lIlIIlIII();
        }

        public AxisAlignedBB a(AxisAlignedBB axisAlignedBB) {
            return this;
        }

        public AxisAlignedBB c(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB grow(double d, double d2, double d3) {
            return this;
        }

        public AxisAlignedBB a(double d, double d2, double d3) {
            return this;
        }

        private static void lIlIIlIII() {
            lllIlII = new int[1];
            NullBoundingBox.lllIlII[0] = (142 + 3 - 119 + 122 ^ 45 + 91 - 4 + 63) & (0x6B ^ 0x7A ^ (0xFD ^ 0xBB) ^ -" ".length());
        }

        public double a(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public double b(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public boolean a(Vec3D vec3D) {
            return lllIlII[0];
        }

        public double a() {
            return 0.0;
        }

        public double c(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public boolean b(AxisAlignedBB axisAlignedBB) {
            return lllIlII[0];
        }

        public AxisAlignedBB shrink(double d, double d2, double d3) {
            return this;
        }

        public MovingObjectPosition a(Vec3D vec3D, Vec3D vec3D2) {
            return super.a(vec3D, vec3D2);
        }

        public NullBoundingBox() {
            super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }
    }
}

