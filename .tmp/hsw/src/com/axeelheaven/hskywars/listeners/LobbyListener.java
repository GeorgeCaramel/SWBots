/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.ClickEvent
 *  net.md_5.bungee.api.chat.ClickEvent$Action
 *  net.md_5.bungee.api.chat.TextComponent
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.GameMode
 *  org.bukkit.World
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.FoodLevelChangeEvent
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.player.PlayerDropItemEvent
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerMoveEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.weather.WeatherChangeEvent
 */
package com.axeelheaven.hskywars.listeners;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.util.CenterMessage;
import com.axeelheaven.hskywars.util.spigot.Updater;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.weather.WeatherChangeEvent;

public class LobbyListener
implements Listener {
    private final /* synthetic */ HSkyWars plugin;
    private final /* synthetic */ boolean protect;
    private static final /* synthetic */ String[] lllIIlIIl;
    private static final /* synthetic */ int[] lllIIlIll;

    @EventHandler
    public void onClick(InventoryClickEvent inventoryClickEvent) {
        Player player = (Player)inventoryClickEvent.getWhoClicked();
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(player.getWorld()) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getEditing().contains(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getCages().containsKey(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getEditWaitting().containsKey(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getSetup().containsKey(player) ? 1 : 0)) {
            inventoryClickEvent.setCancelled(lllIIlIll[2]);
        }
    }

    private static boolean lIllIIIIlll(int n) {
        return n == 0;
    }

    private static boolean lIllIIIIlII(Object object) {
        return object == null;
    }

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(entityDamageByEntityEvent.getDamager().getWorld()) ? 1 : 0)) {
            entityDamageByEntityEvent.setCancelled(lllIIlIll[2]);
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent playerQuitEvent) {
        playerQuitEvent.setQuitMessage(null);
        this.plugin.getRoomManager().destroy(playerQuitEvent.getPlayer());
        this.plugin.getNmsInterface().removePacket(playerQuitEvent.getPlayer());
    }

    @EventHandler
    public void onFood(FoodLevelChangeEvent foodLevelChangeEvent) {
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(foodLevelChangeEvent.getEntity().getWorld()) ? 1 : 0)) {
            foodLevelChangeEvent.setCancelled(lllIIlIll[2]);
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent playerJoinEvent) {
        Player player = playerJoinEvent.getPlayer();
        HData hData = this.plugin.getGameManager().getData(player);
        if (LobbyListener.lIllIIIIlII(this.plugin.getGameManager().getSpawn())) {
            player.sendMessage(ChatColor.translateAlternateColorCodes((char)lllIIlIll[1], (String)lllIIlIIl[lllIIlIll[2]]));
            player.teleport(((World)Bukkit.getWorlds().get(lllIIlIll[0])).getSpawnLocation().clone());
            "".length();
            "".length();
            if ((0xA3 ^ 0xBF ^ (0xF ^ 0x17)) <= " ".length()) {
                return;
            }
        } else {
            player.teleport(this.plugin.getGameManager().getSpawn().clone().add(0.0, 0.5, 0.0));
            "".length();
            player.setMaxHealth(20.0);
            player.setHealth(20.0);
            player.setFoodLevel(lllIIlIll[3]);
            player.setSaturation(0.0f);
            player.setFireTicks(lllIIlIll[0]);
            player.setGameMode(GameMode.ADVENTURE);
            player.getInventory().clear();
            player.getInventory().setArmorContents(null);
            this.plugin.getNmsInterface().readPacket(player);
            this.plugin.getNmsInterface().removeArrows(player);
            this.plugin.getItemManager().getItems().values().forEach(itemBuilder -> {
                if (LobbyListener.lIllIIIIlll(this.plugin.getItemManager().getDefaultItems().containsKey(itemBuilder.getSection()) ? 1 : 0)) {
                    player.getInventory().setItem(itemBuilder.getSlot(), itemBuilder.getItem());
                }
            });
        }
        if (LobbyListener.lIllIIIIlIl(player.isOp() ? 1 : 0) && LobbyListener.lIllIIIIlIl(Updater.getInstance().isUpdate() ? 1 : 0)) {
            player.sendMessage(this.plugin.text(lllIIlIIl[lllIIlIll[4]]));
            player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(lllIIlIIl[lllIIlIll[5]])));
            player.sendMessage(this.plugin.text(lllIIlIIl[lllIIlIll[6]]));
            String string = this.plugin.getDescription().getVersion();
            if (LobbyListener.lIllIIIIlIl(string.contains(lllIIlIIl[lllIIlIll[7]]) ? 1 : 0)) {
                String[] stringArray = string.split(lllIIlIIl[lllIIlIll[8]]);
                player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(String.valueOf(new StringBuilder().append(lllIIlIIl[lllIIlIll[9]]).append(stringArray[lllIIlIll[2]]).append(lllIIlIIl[lllIIlIll[10]])))));
                player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(lllIIlIIl[lllIIlIll[11]])));
                player.sendMessage(this.plugin.text(lllIIlIIl[lllIIlIll[12]]));
                TextComponent textComponent = new TextComponent(this.plugin.text(CenterMessage.getCenteredMessage(lllIIlIIl[lllIIlIll[13]])));
                textComponent.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, lllIIlIIl[lllIIlIll[14]]));
                player.spigot().sendMessage((BaseComponent)textComponent);
                "".length();
                if (null != null) {
                    return;
                }
            } else {
                player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(lllIIlIIl[lllIIlIll[15]])));
                player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(String.valueOf(new StringBuilder().append(lllIIlIIl[lllIIlIll[16]]).append(Updater.getInstance().getLastedVersion())))));
                player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(String.valueOf(new StringBuilder().append(lllIIlIIl[lllIIlIll[17]]).append(string)))));
                player.sendMessage(this.plugin.text(lllIIlIIl[lllIIlIll[18]]));
                TextComponent textComponent = new TextComponent(this.plugin.text(CenterMessage.getCenteredMessage(lllIIlIIl[lllIIlIll[19]])));
                textComponent.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, lllIIlIIl[lllIIlIll[20]]));
                player.spigot().sendMessage((BaseComponent)textComponent);
            }
            player.sendMessage(this.plugin.text(CenterMessage.getCenteredMessage(lllIIlIIl[lllIIlIll[21]])));
            player.sendMessage(this.plugin.text(lllIIlIIl[lllIIlIll[3]]));
        }
        playerJoinEvent.setJoinMessage(null);
    }

    private static void lIllIIIIIIl() {
        lllIIlIll = new int[23];
        LobbyListener.lllIIlIll[0] = (0x6E ^ 0x2E) & ~(0xEA ^ 0xAA);
        LobbyListener.lllIIlIll[1] = 0x8D ^ 0xAB;
        LobbyListener.lllIIlIll[2] = " ".length();
        LobbyListener.lllIIlIll[3] = 0x7F ^ 0x3C ^ (0x71 ^ 0x26);
        LobbyListener.lllIIlIll[4] = "  ".length();
        LobbyListener.lllIIlIll[5] = "   ".length();
        LobbyListener.lllIIlIll[6] = 0xA4 ^ 0xA0;
        LobbyListener.lllIIlIll[7] = 0x70 ^ 0x57 ^ (0xE2 ^ 0xC0);
        LobbyListener.lllIIlIll[8] = 0x77 ^ 0x71;
        LobbyListener.lllIIlIll[9] = 0x2C ^ 0x2B;
        LobbyListener.lllIIlIll[10] = 0xB9 ^ 0x9D ^ (0xAA ^ 0x86);
        LobbyListener.lllIIlIll[11] = 74 + 47 - -35 + 48 ^ 92 + 81 - 11 + 35;
        LobbyListener.lllIIlIll[12] = 0x1F ^ 0x15;
        LobbyListener.lllIIlIll[13] = 0x99 ^ 0x81 ^ (0x80 ^ 0x93);
        LobbyListener.lllIIlIll[14] = 0x8E ^ 0x82;
        LobbyListener.lllIIlIll[15] = 127 + 129 - 219 + 115 ^ 67 + 138 - 73 + 17;
        LobbyListener.lllIIlIll[16] = 185 + 51 - 219 + 184 ^ 193 + 123 - 264 + 147;
        LobbyListener.lllIIlIll[17] = 0x25 ^ 0x7F ^ (0x72 ^ 0x27);
        LobbyListener.lllIIlIll[18] = 0x25 ^ 0x46 ^ (0xC8 ^ 0xBB);
        LobbyListener.lllIIlIll[19] = 0xBA ^ 0xAB;
        LobbyListener.lllIIlIll[20] = 63 + 11 - -25 + 67 ^ 117 + 27 - 105 + 141;
        LobbyListener.lllIIlIll[21] = 0xB1 ^ 0xA2;
        LobbyListener.lllIIlIll[22] = 0x76 ^ 0x21 ^ (0xE3 ^ 0xA1);
    }

    private static int lIllIIIlIII(double d, double d2) {
        return d == d2 ? 0 : (d < d2 ? -1 : 1);
    }

    private static void lIllIIIIIII() {
        lllIIlIIl = new String[lllIIlIll[22]];
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[0]] = LobbyListener.lIlIllllIIl("OmjZebeJsN01nw++hHLsSLcPpusdBUiA", "GzOyF");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[2]] = LobbyListener.lIlIllllIIl("s+pcye7n6dkC9yi5eGUMGREcsnVGeDadiNktb0+nlld4tvKBSIkqYGU3NCBhagYwwgnwIzz/GZLdXqTKx7m1kA==", "IiHXW");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[4]] = LobbyListener.lIlIllllIlI("V5OOwp4Ev+c=", "VFwxs");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[5]] = LobbyListener.lIlIlllllII("SmNEP29BeU9/b0F5T39vQXlPf29BeU9/b0F5T39vQXlPf29BeU9/b0F5T38=", "lTbRB");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[6]] = LobbyListener.lIlIlllllII("", "RncLY");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[7]] = LobbyListener.lIlIllllIIl("bfMaUshh+RE=", "Qhhfh");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[8]] = LobbyListener.lIlIllllIlI("qOmJdTdetrY=", "rSxZL");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[9]] = LobbyListener.lIlIllllIlI("uxnjAlc3XsMNhuE9eQQG8J1TWHfUgq4K7EmtmFCqIFM=", "NwlWe");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[10]] = LobbyListener.lIlIlllllII("XCxtaRwc", "zJAIu");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[11]] = LobbyListener.lIlIllllIIl("RrFrpYRCbIB0HGeXtYw4LXcvoLg7UzggadnbrVFwuSKVu08bw7oH+w==", "mquDP");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[12]] = LobbyListener.lIlIlllllII("", "rNWKg");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[13]] = LobbyListener.lIlIllllIlI("+KJCIqvXto7KVufewevXTawNbf0b9kPM3yIfJwx/6y0=", "kByPC");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[14]] = LobbyListener.lIlIllllIIl("7HC4HlzUjyycNTCyCKG+TLKKmDM4f4t8XCGKSfrT2+hGf5T8kSZZYA==", "kxhWw");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[15]] = LobbyListener.lIlIllllIIl("CtGX3lT8kwkf+hKw1o7jarcKJsy/lF/RVbUr2tZatwK82Rc2dCfnzg==", "dQovS");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[16]] = LobbyListener.lIlIlllllII("LRcUZywGABAuNQ1IQ2E7", "crcGZ");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[17]] = LobbyListener.lIlIlllllII("OhoERRgREFEXDA0bGAseWVVXBA==", "cuqey");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[18]] = LobbyListener.lIlIllllIlI("cPdYYSW2+4M=", "nRQZn");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[19]] = LobbyListener.lIlIlllllII("YRhIDzsrEA0IWC8cHAZYMxZOBxcwFwIMGSNX", "Gyncx");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[20]] = LobbyListener.lIlIllllIIl("EkiRgDh80/TVVggrqYXwyL/u2XHvDZ9Euio65jgdUrLGZ1HnY4SMVWXYsg4ui+2Y", "vPucP");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[21]] = LobbyListener.lIlIllllIIl("dPnreD4Pde/CcbWN6DcXgMJxtY3oNxeAwnG1jeg3F4DCcbWN6DcXgHl+TNAV2qMl", "ECXYD");
        LobbyListener.lllIIlIIl[LobbyListener.lllIIlIll[3]] = LobbyListener.lIlIllllIlI("DOLo6oY8NpI=", "FisAw");
    }

    private static boolean lIllIIIIlIl(int n) {
        return n != 0;
    }

    private static boolean lIllIIIlIll(int n, int n2) {
        return n < n2;
    }

    public LobbyListener(HSkyWars hSkyWars) {
        this.plugin = hSkyWars;
        this.protect = hSkyWars.getSettings().getBoolean(lllIIlIIl[lllIIlIll[0]]);
    }

    @EventHandler
    public void onBreak(BlockBreakEvent blockBreakEvent) {
        Player player = blockBreakEvent.getPlayer();
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(player.getWorld()) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getEditing().contains(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getCages().containsKey(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getEditWaitting().containsKey(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getSetup().containsKey(player) ? 1 : 0)) {
            blockBreakEvent.setCancelled(lllIIlIll[2]);
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent playerDropItemEvent) {
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(playerDropItemEvent.getPlayer().getWorld()) ? 1 : 0)) {
            playerDropItemEvent.setCancelled(lllIIlIll[2]);
        }
    }

    private static String lIlIlllllII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lllIIlIll[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lllIIlIll[0];
        while (LobbyListener.lIllIIIlIll(n3, n2)) {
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

    @EventHandler
    public void onPlace(BlockPlaceEvent blockPlaceEvent) {
        Player player = blockPlaceEvent.getPlayer();
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(player.getWorld()) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getEditing().contains(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getCages().containsKey(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getEditWaitting().containsKey(player) ? 1 : 0) && LobbyListener.lIllIIIIlll(this.plugin.getGameManager().getSetup().containsKey(player) ? 1 : 0)) {
            blockPlaceEvent.setCancelled(lllIIlIll[2]);
        }
    }

    @EventHandler
    public void WeatherChange(WeatherChangeEvent weatherChangeEvent) {
        if (LobbyListener.lIllIIIIlll(weatherChangeEvent.isCancelled() ? 1 : 0)) {
            weatherChangeEvent.setCancelled(weatherChangeEvent.toWeatherState());
        }
        if (LobbyListener.lIllIIIIlIl(weatherChangeEvent.getWorld().hasStorm() ? 1 : 0)) {
            weatherChangeEvent.getWorld().setWeatherDuration(lllIIlIll[0]);
        }
    }

    private static String lIlIllllIlI(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lllIIlIll[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private static boolean lIllIIIlIIl(int n) {
        return n < 0;
    }

    private static boolean lIllIIIIllI(Object object) {
        return object != null;
    }

    @EventHandler
    public void onDamage(EntityDamageEvent entityDamageEvent) {
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(entityDamageEvent.getEntity().getWorld()) ? 1 : 0)) {
            entityDamageEvent.setCancelled(lllIIlIll[2]);
        }
    }

    @EventHandler
    public void onMove(PlayerMoveEvent playerMoveEvent) {
        if (LobbyListener.lIllIIIIlIl(this.protect ? 1 : 0) && LobbyListener.lIllIIIIllI(this.plugin.getGameManager().getSpawn()) && LobbyListener.lIllIIIIlIl(this.plugin.getGameManager().getSpawn().getWorld().equals(playerMoveEvent.getPlayer().getWorld()) ? 1 : 0) && LobbyListener.lIllIIIlIIl(LobbyListener.lIllIIIlIII(playerMoveEvent.getFrom().getY(), 0.0))) {
            playerMoveEvent.getPlayer().teleport(this.plugin.getGameManager().getSpawn().clone());
            "".length();
        }
    }

    static {
        LobbyListener.lIllIIIIIIl();
        LobbyListener.lIllIIIIIII();
    }

    private static String lIlIllllIIl(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lllIIlIll[10]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lllIIlIll[4], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }
}

