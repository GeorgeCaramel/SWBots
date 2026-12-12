/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_10_R1.AxisAlignedBB
 *  net.minecraft.server.v1_10_R1.EntityArmorStand
 *  net.minecraft.server.v1_10_R1.EntityLiving
 *  net.minecraft.server.v1_10_R1.Packet
 *  net.minecraft.server.v1_10_R1.PacketPlayOutEntityDestroy
 *  net.minecraft.server.v1_10_R1.PacketPlayOutSpawnEntityLiving
 *  net.minecraft.server.v1_10_R1.Vec3D
 *  net.minecraft.server.v1_10_R1.World
 *  net.minecraft.server.v1_10_R1.WorldServer
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.craftbukkit.v1_10_R1.CraftWorld
 *  org.bukkit.craftbukkit.v1_10_R1.entity.CraftPlayer
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.hologram.versions;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.hologram.Hologram;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.server.v1_10_R1.AxisAlignedBB;
import net.minecraft.server.v1_10_R1.EntityArmorStand;
import net.minecraft.server.v1_10_R1.EntityLiving;
import net.minecraft.server.v1_10_R1.Packet;
import net.minecraft.server.v1_10_R1.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_10_R1.PacketPlayOutSpawnEntityLiving;
import net.minecraft.server.v1_10_R1.Vec3D;
import net.minecraft.server.v1_10_R1.World;
import net.minecraft.server.v1_10_R1.WorldServer;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_10_R1.CraftWorld;
import org.bukkit.craftbukkit.v1_10_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class V1_10_R1
implements Hologram {
    private final /* synthetic */ HashMap<Player, List<String>> lastLines;
    private static final /* synthetic */ String[] lllllII;
    private static final /* synthetic */ int[] lllllIl;
    private final /* synthetic */ List<Player> contains;
    private final /* synthetic */ HashMap<Player, List<String>> lines;
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ HashMap<Player, List<Integer>> ids;
    private /* synthetic */ Location location;
    private final /* synthetic */ HashMap<Player, List<EntityArmorStand>> render;
    private final /* synthetic */ HashMap<String, Object> data;

    private static boolean lIllIIlll(int n, int n2) {
        return n == n2;
    }

    @Override
    public void setLocation(Location location) {
        this.location = location.clone().add(0.0, -2.0, 0.0);
    }

    private static void lIllIIIIl() {
        lllllIl = new int[4];
        V1_10_R1.lllllIl[0] = (0x53 ^ 0x72) & ~(0x42 ^ 0x63);
        V1_10_R1.lllllIl[1] = " ".length();
        V1_10_R1.lllllIl[2] = -" ".length() & (0xFFFFFFFF & Integer.MAX_VALUE);
        V1_10_R1.lllllIl[3] = "  ".length();
    }

    private static boolean lIllIlIIl(Object object) {
        return object != null;
    }

    @Override
    public Hologram setLines(Player player, List<String> list) {
        if (V1_10_R1.lIllIlIIl(list)) {
            this.lines.put(player, new ArrayList<String>(list));
            "".length();
        }
        return this;
    }

    private static boolean lIllIIlII(int n) {
        return n > 0;
    }

    private static String lIlIllIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllllIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Player> getRender() {
        return this.contains;
    }

    static {
        V1_10_R1.lIllIIIIl();
        V1_10_R1.lIlIlllll();
    }

    @Override
    public HashMap<Player, List<Integer>> getIDS() {
        return this.ids;
    }

    @Override
    public Hologram display(Player player) {
        if (V1_10_R1.lIllIIIlI(this.render.containsKey(player) ? 1 : 0)) {
            this.render.put(player, new ArrayList());
            "".length();
        }
        if (V1_10_R1.lIllIIIlI(this.ids.containsKey(player) ? 1 : 0)) {
            this.ids.put(player, new ArrayList());
            "".length();
        }
        if (V1_10_R1.lIllIIIlI(this.lines.containsKey(player) ? 1 : 0)) {
            this.contains.remove(player);
            "".length();
            return this;
        }
        int n = lllllIl[0];
        this.render.get(player).clear();
        this.ids.get(player).clear();
        WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
        Iterator<String> iterator = this.lines.get(player).iterator();
        while (V1_10_R1.lIllIIIll(iterator.hasNext() ? 1 : 0)) {
            EntityArmorStand entityArmorStand;
            String string = iterator.next();
            Location location = this.location.clone();
            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
            "".length();
            if (V1_10_R1.lIllIIlII(n)) {
                entityArmorStand = this.render.get(player).get(n - lllllIl[1]);
                location = new Location((org.bukkit.World)entityArmorStand.world.getWorld(), entityArmorStand.locX, entityArmorStand.locY, entityArmorStand.locZ);
            }
            location.setY(location.getY() - 0.3);
            entityArmorStand = new EntityArmorStand((World)worldServer);
            entityArmorStand.setCustomName(this.plugin.text(player, string));
            entityArmorStand.setCustomNameVisible(lllllIl[1]);
            entityArmorStand.setInvisible(lllllIl[1]);
            entityArmorStand.setSmall(lllllIl[1]);
            entityArmorStand.setArms(lllllIl[0]);
            entityArmorStand.setNoGravity(lllllIl[1]);
            entityArmorStand.setBasePlate(lllllIl[0]);
            V1_10_R1.setValue(entityArmorStand);
            entityArmorStand.a((AxisAlignedBB)new NullBoundingBox());
            entityArmorStand.onGround = lllllIl[1];
            entityArmorStand.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
            if (V1_10_R1.lIllIIIlI(string.isEmpty() ? 1 : 0)) {
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutSpawnEntityLiving((EntityLiving)entityArmorStand));
            }
            this.render.get(player).add(entityArmorStand);
            "".length();
            this.ids.get(player).add(entityArmorStand.getId());
            "".length();
            ++n;
            "".length();
            if ("  ".length() != -" ".length()) continue;
            return null;
        }
        this.lastLines.put(player, new ArrayList(this.lines.get(player)));
        "".length();
        return this;
    }

    public V1_10_R1(HSkyWars hSkyWars, Location location) {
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
    public HashMap<String, Object> getData() {
        return this.data;
    }

    @Override
    public void delete() {
        this.plugin.getHologramManager().getHolograms().remove(this.location);
        "".length();
        this.contains.forEach(this::delete);
    }

    private static void setValue(Object object) {
        try {
            Field field = object.getClass().getDeclaredField(lllllII[lllllIl[0]]);
            field.setAccessible(lllllIl[1]);
            field.set(object, lllllIl[2]);
            "".length();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if ("   ".length() < "  ".length()) {
            return;
        }
    }

    private static boolean lIllIIIlI(int n) {
        return n == 0;
    }

    @Override
    public List<String> getLines(Player player) {
        if (V1_10_R1.lIllIIIlI(this.lines.containsKey(player) ? 1 : 0)) {
            return null;
        }
        return this.lines.get(player);
    }

    private static boolean lIllIIIll(int n) {
        return n != 0;
    }

    private static boolean lIllIlIII(int n, int n2) {
        return n < n2;
    }

    @Override
    public Hologram update(Player player) {
        if (!V1_10_R1.lIllIIIll(this.contains.contains(player) ? 1 : 0) || V1_10_R1.lIllIIIlI(this.render.containsKey(player) ? 1 : 0)) {
            return this;
        }
        if (V1_10_R1.lIllIIIll(this.lastLines.containsKey(player) ? 1 : 0) && V1_10_R1.lIllIIIll(this.lines.containsKey(player) ? 1 : 0) && V1_10_R1.lIllIIIlI(this.lastLines.get(player).equals(this.lines.get(player)) ? 1 : 0)) {
            if (V1_10_R1.lIllIIlll(this.lastLines.get(player).size(), this.lines.get(player).size())) {
                WorldServer worldServer = ((CraftWorld)this.location.getWorld()).getHandle();
                int n = lllllIl[0];
                while (V1_10_R1.lIllIlIII(n, this.lines.get(player).size())) {
                    EntityArmorStand entityArmorStand = this.render.get(player).get(n);
                    String string = this.lines.get(player).get(n);
                    if (V1_10_R1.lIllIlIIl(entityArmorStand)) {
                        if (V1_10_R1.lIllIIIll(entityArmorStand.getCustomName().equals(string) ? 1 : 0)) {
                            "".length();
                            if ((7 ^ 2) <= 0) {
                                return null;
                            }
                        } else {
                            EntityArmorStand entityArmorStand2;
                            int[] nArray = new int[lllllIl[1]];
                            nArray[V1_10_R1.lllllIl[0]] = entityArmorStand.getId();
                            ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)new PacketPlayOutEntityDestroy(nArray));
                            Location location = this.location.clone();
                            location.add(0.0, 0.3 * (double)this.lines.get(player).size(), 0.0);
                            "".length();
                            if (V1_10_R1.lIllIIlII(n)) {
                                entityArmorStand2 = this.render.get(player).get(n - lllllIl[1]);
                                location = new Location((org.bukkit.World)entityArmorStand2.world.getWorld(), entityArmorStand2.locX, entityArmorStand2.locY, entityArmorStand2.locZ);
                            }
                            location.setY(location.getY() - 0.3);
                            entityArmorStand2 = new EntityArmorStand((World)worldServer);
                            entityArmorStand2.setCustomName(this.plugin.text(player, string));
                            entityArmorStand2.setCustomNameVisible(lllllIl[1]);
                            entityArmorStand2.setInvisible(lllllIl[1]);
                            entityArmorStand2.setSmall(lllllIl[1]);
                            entityArmorStand2.setArms(lllllIl[0]);
                            entityArmorStand2.setNoGravity(lllllIl[1]);
                            entityArmorStand2.setBasePlate(lllllIl[0]);
                            V1_10_R1.setValue(entityArmorStand2);
                            entityArmorStand2.a((AxisAlignedBB)new NullBoundingBox());
                            entityArmorStand2.onGround = lllllIl[1];
                            entityArmorStand2.setLocation(location.getX(), location.getY(), location.getZ(), 0.0f, 0.0f);
                            if (V1_10_R1.lIllIIIlI(string.isEmpty() ? 1 : 0)) {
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
                    if (((0xD4 ^ 0x85) & ~(0xD9 ^ 0x88)) >= ((0x11 ^ 0x17) & ~(0xAD ^ 0xAB))) continue;
                    return null;
                }
                this.lastLines.put(player, new ArrayList(this.lines.get(player)));
                "".length();
                "".length();
                if (((0x3D ^ 0x4C ^ (0x3B ^ 0x46)) & (0xCB ^ 0xAC ^ (0xC8 ^ 0xA3) ^ -" ".length())) >= "   ".length()) {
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
    public Location getLocation() {
        return this.location;
    }

    @Override
    public Hologram delete(Player player) {
        if (V1_10_R1.lIllIIIll(this.render.containsKey(player) ? 1 : 0)) {
            this.render.get(player).forEach(entityArmorStand -> {
                int[] nArray = new int[lllllIl[1]];
                nArray[V1_10_R1.lllllIl[0]] = entityArmorStand.getId();
                PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(nArray);
                ((CraftPlayer)player).getHandle().playerConnection.sendPacket((Packet)packetPlayOutEntityDestroy);
            });
            this.render.get(player).clear();
        }
        return this;
    }

    private static void lIlIlllll() {
        lllllII = new String[lllllIl[1]];
        V1_10_R1.lllllII[V1_10_R1.lllllIl[0]] = V1_10_R1.lIlIllIIl("U2wcBffzVx0=", "hEDlU");
    }

    static class NullBoundingBox
    extends AxisAlignedBB {
        private static final /* synthetic */ int[] lIllIIllI;

        public AxisAlignedBB c(double d, double d2, double d3) {
            return this;
        }

        public double b(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public double c(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public boolean a(Vec3D vec3D) {
            return lIllIIllI[0];
        }

        public AxisAlignedBB grow(double d, double d2, double d3) {
            return this;
        }

        public double a(AxisAlignedBB axisAlignedBB, double d) {
            return 0.0;
        }

        public AxisAlignedBB a(AxisAlignedBB axisAlignedBB) {
            return this;
        }

        public NullBoundingBox() {
            super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
        }

        public AxisAlignedBB a(double d, double d2, double d3) {
            return this;
        }

        public boolean b(AxisAlignedBB axisAlignedBB) {
            return lIllIIllI[0];
        }

        public double a() {
            return 0.0;
        }

        static {
            NullBoundingBox.lIIIIlIIIlI();
        }

        public AxisAlignedBB shrink(double d, double d2, double d3) {
            return this;
        }

        private static void lIIIIlIIIlI() {
            lIllIIllI = new int[1];
            NullBoundingBox.lIllIIllI[0] = (0xCE ^ 0xC0) & ~(0x9C ^ 0x92);
        }
    }
}

