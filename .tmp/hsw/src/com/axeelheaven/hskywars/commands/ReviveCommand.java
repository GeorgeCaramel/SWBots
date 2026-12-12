/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.command.Command
 *  org.bukkit.command.CommandExecutor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 */
package com.axeelheaven.hskywars.commands;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaState;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.HData;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;

public class ReviveCommand
implements CommandExecutor {
    private final /* synthetic */ HSkyWars plugin;
    private static final /* synthetic */ int[] lIlIlIl;
    private final /* synthetic */ HashMap<Player, Long> time;
    private static final /* synthetic */ String[] lIlll;

    private double getHealth(Arena arena) {
        String string = arena.getHealthVote().get();
        if (ReviveCommand.llllIIII(string.equalsIgnoreCase(lIlll[lIlIlIl[14]]) ? 1 : 0)) {
            return 40.0;
        }
        if (ReviveCommand.llllIIII(string.equalsIgnoreCase(lIlll[lIlIlIl[15]]) ? 1 : 0)) {
            return 10.0;
        }
        return 20.0;
    }

    private static int lllIllII(long l, long l2) {
        return l == l2 ? 0 : (l < l2 ? -1 : 1);
    }

    private static boolean lllIlllI(int n, int n2) {
        return n < n2;
    }

    private static boolean llllIIIl(int n) {
        return n < 0;
    }

    private static boolean llllIIll(Object object) {
        return object != null;
    }

    private static boolean lllIllll(Object object) {
        return object == null;
    }

    static {
        ReviveCommand.lllIlIll();
        ReviveCommand.lllIllI();
    }

    public boolean onCommand(CommandSender commandSender, Command command, String string, String[] stringArray) {
        Object object;
        if (ReviveCommand.lllIllIl(commandSender instanceof Player)) {
            return lIlIlIl[0];
        }
        Player player = (Player)commandSender;
        HData hData = this.plugin.getGameManager().getData(player);
        if (ReviveCommand.lllIllIl(player.hasPermission(lIlll[lIlIlIl[1]]) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlll[lIlIlIl[0]])));
            return lIlIlIl[0];
        }
        if (ReviveCommand.lllIlllI(stringArray.length, lIlIlIl[0])) {
            player.sendMessage(String.valueOf(new StringBuilder().append(ChatColor.RED).append(lIlll[lIlIlIl[2]])));
            return lIlIlIl[0];
        }
        Arena arena = (Arena)hData.getObject(DataType.ARENA);
        if (ReviveCommand.lllIllll(arena)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlll[lIlIlIl[3]])));
            return lIlIlIl[0];
        }
        Player player3 = null;
        Object object2 = arena.getCached().iterator();
        while (ReviveCommand.llllIIII(object2.hasNext() ? 1 : 0)) {
            object = object2.next();
            if (ReviveCommand.llllIIII(object.getName().equalsIgnoreCase(stringArray[lIlIlIl[1]]) ? 1 : 0)) {
                player3 = object;
                "".length();
                if ("  ".length() >= 0) break;
                return ((94 + 165 - 135 + 46 ^ 63 + 71 - -51 + 1) & (106 + 87 - 95 + 67 ^ 67 + 14 - -89 + 11 ^ -" ".length())) != 0;
            }
            "".length();
            if (((0x15 ^ 1) & ~(0x57 ^ 0x43)) == 0) continue;
            return ((0x27 ^ 0x2F) & ~(0x20 ^ 0x28)) != 0;
        }
        if (ReviveCommand.lllIllll(player3)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlll[lIlIlIl[4]])));
            return lIlIlIl[0];
        }
        if (ReviveCommand.llllIIII(arena.getPlayers().contains(player3) ? 1 : 0)) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlll[lIlIlIl[5]])));
            return lIlIlIl[0];
        }
        if (ReviveCommand.llllIIII(this.time.containsKey(player) ? 1 : 0) && ReviveCommand.llllIIIl(ReviveCommand.lllIllII(System.currentTimeMillis(), this.time.get(player)))) {
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlll[lIlIlIl[6]]).replace(lIlll[lIlIlIl[7]], this.plugin.getUtil().formatMilisecondsToSeconds(this.time.get(player) - System.currentTimeMillis()))));
            return lIlIlIl[0];
        }
        if (ReviveCommand.llllIIII(arena.isArenaType(ArenaType.TEAM) ? 1 : 0) && ReviveCommand.lllIlllI(arena.getAliveTeams().size(), lIlIlIl[2])) {
            return lIlIlIl[0];
        }
        if (ReviveCommand.llllIIII(arena.isArenaState(ArenaState.INGAME) ? 1 : 0) && ReviveCommand.llllIIlI(arena.getPlayers().size(), lIlIlIl[2])) {
            Location location;
            object2 = this.plugin.getGameManager().getData(player3);
            if (ReviveCommand.llllIIII(arena.isArenaType(ArenaType.TEAM) ? 1 : 0)) {
                if (ReviveCommand.lllIllll(((HData)object2).getObject(DataType.TEAM))) {
                    return lIlIlIl[0];
                }
                object = (Team)((HData)object2).getObject(DataType.TEAM);
                ((Team)object).getPlayers().add(player3);
                "".length();
            }
            arena.getSpectators().remove(player3);
            "".length();
            arena.getPlayers().add(player3);
            "".length();
            object = null;
            if (ReviveCommand.llllIIll(((HData)object2).getObject(DataType.ARENA_SPAWN)) && ReviveCommand.llllIIII((location = (Location)((HData)object2).getObject(DataType.ARENA_SPAWN)).getWorld().getName().equals(arena.getName()) ? 1 : 0)) {
                object = location.clone();
            }
            if (ReviveCommand.lllIllll(object)) {
                object = arena.getSpectator().clone();
                object.setY((double)this.getHighestY((int)object.getX(), (int)object.getZ(), object.getWorld()));
            }
            location = player3;
            player3.getActivePotionEffects().forEach(arg_0 -> ReviveCommand.lambda$onCommand$0((Player)location, arg_0));
            player3.getInventory().clear();
            player3.setCanPickupItems(lIlIlIl[0]);
            player3.spigot().setCollidesWithEntities(lIlIlIl[0]);
            player3.getInventory().setArmorContents(null);
            player3.teleport(object.clone().add(0.5, 2.0, 0.5));
            "".length();
            player3.setMaxHealth(this.getHealth(arena));
            player3.setHealth(player3.getMaxHealth());
            player3.setFireTicks(lIlIlIl[1]);
            player3.setSaturation(0.0f);
            player3.setFoodLevel(lIlIlIl[8]);
            player3.setAllowFlight(lIlIlIl[1]);
            player3.setFlying(player3.getAllowFlight());
            player3.setGameMode(GameMode.SURVIVAL);
            arena.getInvulnerable().put(player3, System.currentTimeMillis() + 10000L);
            "".length();
            if (ReviveCommand.llllIIII(arena.getLastInventory().containsKey(player) ? 1 : 0)) {
                player3.getInventory().setArmorContents(arena.getLastInventory().get(player).get(lIlll[lIlIlIl[9]]));
                player3.getInventory().setContents(arena.getLastInventory().get(player).get(lIlll[lIlIlIl[10]]));
            }
            Player player4 = player3;
            arena.getCached().forEach(player2 -> {
                player2.showPlayer(player4);
                player4.hidePlayer(player2);
            });
            List<Player> list = arena.getPlayers();
            Player player5 = player4;
            player5.getClass();
            "".length();
            list.forEach(arg_0 -> ((Player)player5).showPlayer(arg_0));
            this.time.put(player, System.currentTimeMillis() + 60000L);
            "".length();
            this.plugin.getServer().getScheduler().runTaskLater((Plugin)this.plugin, () -> arena.getCached().forEach(player -> this.plugin.getNametagAPI().update((Player)player)), 5L);
            "".length();
            player3.sendMessage(this.plugin.text(player3, this.plugin.getMessages(((HData)object2).getString(DataType.LANG)).getString(lIlll[lIlIlIl[11]])));
            player.sendMessage(this.plugin.text(player, this.plugin.getMessages(hData.getString(DataType.LANG)).getString(lIlll[lIlIlIl[12]]).replace(lIlll[lIlIlIl[13]], player3.getName())));
        }
        return lIlIlIl[1];
    }

    private int getHighestY(int n, int n2, World world) {
        int n3 = world.getMaxHeight();
        while (ReviveCommand.llllIIII(world.getBlockAt(n, n3, n2).getType().isTransparent() ? 1 : 0)) {
            if (!ReviveCommand.lllIlllI(--n3, lIlIlIl[0])) continue;
            n3 = world.getHighestBlockYAt(n, n2);
            "".length();
            if (-(0xD7 ^ 0x85 ^ (0x2D ^ 0x7B)) < 0) break;
            return (0x68 ^ 5 ^ (0x70 ^ 0x1B)) & (2 ^ 0x18 ^ (0x93 ^ 0x8F) ^ -" ".length());
        }
        return n3;
    }

    public ReviveCommand(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.time = new HashMap();
    }

    private static String lllIIll(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIlIlIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean llllIIlI(int n, int n2) {
        return n >= n2;
    }

    private static void lllIllI() {
        lIlll = new String[lIlIlIl[16]];
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[1]] = ReviveCommand.llIIII("mYnFaansBsRIkg2a9PXpDO8WiOQu0xXE", "FEBQv");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[0]] = ReviveCommand.llIIII("XdEIOdYllVvbPDnpDDFUprTncw1D/yZVM/iF1wfXgtc=", "sXfjq");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[2]] = ReviveCommand.lllIIlI("fxoNEQUmDUhbAjEFDVk=", "Phhgl");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[3]] = ReviveCommand.lllIIll("aegD+3dJA9fy3DNTRdACzoPEz6edIkJX3FnablkANyY=", "TldWi");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[4]] = ReviveCommand.lllIIll("zjj1FZf1u+k59zAbOihk+7sEBfZ6cf2icWTgRGQniBWfd7Z0Q/iZpQ==", "TYrmy");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[5]] = ReviveCommand.lllIIlI("Bw83NxsNDzdqCA8cLTIfRBooJQMPGBstCTULKC0MDw==", "jjDDz");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[6]] = ReviveCommand.lllIIlI("JTwVHxYvPBVCBS0vDxoSZjoJAxssNhEC", "HYflw");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[7]] = ReviveCommand.llIIII("Dio1u8UtmiQ=", "wyJKf");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[9]] = ReviveCommand.lllIIll("y0CnZYXUWPA=", "vRiNG");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[10]] = ReviveCommand.lllIIll("eO16PCIzPd+cbQs2voLWtg==", "yNJgu");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[11]] = ReviveCommand.llIIII("X1baD3CzPleC93Xr3Jry0ixN51gCuKuw", "qAncz");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[12]] = ReviveCommand.lllIIll("voOhrXbeiaTrO67qG8Yud/9nVQDmk3xxHQXk0f//9CE=", "UBfTF");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[13]] = ReviveCommand.lllIIll("UnPyxQieBZA=", "VEczY");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[14]] = ReviveCommand.lllIIll("lbhb0/AJECE=", "JDNPb");
        ReviveCommand.lIlll[ReviveCommand.lIlIlIl[15]] = ReviveCommand.llIIII("buQjvlvzlgoyKvE3nYk2QA==", "TbnhC");
    }

    private static String lllIIlI(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIlIlIl[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIlIlIl[1];
        while (ReviveCommand.lllIlllI(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (" ".length() >= -" ".length()) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    private static /* synthetic */ void lambda$onCommand$0(Player player, PotionEffect potionEffect) {
        player.removePotionEffect(potionEffect.getType());
    }

    private static String llIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIlIlIl[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIlIlIl[2], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static void lllIlIll() {
        lIlIlIl = new int[17];
        ReviveCommand.lIlIlIl[0] = " ".length();
        ReviveCommand.lIlIlIl[1] = (0x4E ^ 0x16) & ~(0x47 ^ 0x1F);
        ReviveCommand.lIlIlIl[2] = "  ".length();
        ReviveCommand.lIlIlIl[3] = "   ".length();
        ReviveCommand.lIlIlIl[4] = 116 + 60 - 39 + 36 ^ 144 + 34 - 64 + 55;
        ReviveCommand.lIlIlIl[5] = 0x66 ^ 0x70 ^ (0xB7 ^ 0xA4);
        ReviveCommand.lIlIlIl[6] = 50 + 135 - 161 + 157 ^ 1 + 104 - 4 + 78;
        ReviveCommand.lIlIlIl[7] = 0x37 ^ 0x30;
        ReviveCommand.lIlIlIl[8] = 0xAF ^ 0xBB;
        ReviveCommand.lIlIlIl[9] = 0x57 ^ 0x2B ^ (0x54 ^ 0x20);
        ReviveCommand.lIlIlIl[10] = 0x3F ^ 0x36;
        ReviveCommand.lIlIlIl[11] = 0x72 ^ 0 ^ (0xD3 ^ 0xAB);
        ReviveCommand.lIlIlIl[12] = 0x8B ^ 0x80;
        ReviveCommand.lIlIlIl[13] = 0x8B ^ 0x87;
        ReviveCommand.lIlIlIl[14] = 0x2B ^ 0x26;
        ReviveCommand.lIlIlIl[15] = 0x80 ^ 0x8E;
        ReviveCommand.lIlIlIl[16] = 0xFE ^ 0x88 ^ (0xF ^ 0x76);
    }

    private static boolean llllIIII(int n) {
        return n != 0;
    }

    private static boolean lllIllIl(int n) {
        return n == 0;
    }
}

