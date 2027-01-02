package com.example.swbots;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Optional bridge to the HSkyWars plugin used by the server.
 *
 * <p>HSkyWars counts players in its own {@code Arena} objects, not in
 * {@code Bukkit.getOnlinePlayers()}, so fake players must be handed to
 * {@code Arena#addPlayer(Player)} to be "recognised" by the game. That method
 * assigns a cage, teleports the player and starts the countdown once the
 * arena's {@code min_players} is reached.</p>
 *
 * <p>The bridge uses reflection so the plugin still builds without the
 * HSkyWars jar being present in Maven.</p>
 */
final class HSkyWarsHook {

    static final class ArenaInfo {
        final Object arena;
        final String name;
        final String state;
        final String type;
        final int minPlayers;
        final int maxPlayers;
        final int playerCount;
        final List<Player> players;
        final Location center;

        ArenaInfo(Object arena, String name, String state, String type,
                  int minPlayers, int maxPlayers, List<Player> players,
                  Location center) {
            this.arena = arena;
            this.name = name;
            this.state = state;
            this.type = type;
            this.minPlayers = minPlayers;
            this.maxPlayers = maxPlayers;
            this.playerCount = players.size();
            this.players = players;
            this.center = center;
        }

        boolean joinable() {
            return ("WAITTING".equals(state) || "STARTING".equals(state))
                    && playerCount < maxPlayers;
        }
    }

    private final SkyWarsBots plugin;
    private final Object arenaManager;
    private final Method getArenas;
    private final Method getName;
    private final Method getPlayers;
    private final Method getArenaState;
    private final Method getArenaType;
    private final Method getMinPlayers;
    private final Method getMaxPlayers;
    private final Method addPlayer;
    private final Method removePlayer;
    private final Method getSpawnpoints;
    private final Method spawnGetLocation;
    private final Method getArenaChests;
    private final Method getCached;
    private final Method getSpectators;
    private final Method setChestOpened;
    private final Method openChestGameMethod;
    private final Method isChestGameOpenedMethod;
    private final Method resetGame;
    private final Field chestGameInventoryField;
    private final Method getWaitting;
    private final Method getSpectator;
    // Used to read the spawn location HSkyWars assigned to a joined player.
    private final Object gameManager;
    private final Method getData;
    private final Method getObject;
    private final Object arenaSpawnKey;

    static HSkyWarsHook create(SkyWarsBots plugin) {
        Plugin hskywars = Bukkit.getPluginManager().getPlugin("HSkyWars");
        if (hskywars == null || !hskywars.isEnabled()) {
            plugin.getLogger().warning("HSkyWars not found; bots will spawn without arena integration.");
            return null;
        }
        try {
            HSkyWarsHook hook = new HSkyWarsHook(plugin, hskywars);
            plugin.getLogger().info("HSkyWars hook ready; bots can join arenas and cages.");
            return hook;
        } catch (Throwable throwable) {
            // NoClassDefFoundError and friends are Errors, not Exceptions:
            // a missing optional library (e.g. the party API referenced in
            // HSkyWars method signatures) must not kill the whole plugin.
            plugin.getLogger().severe("Could not hook into HSkyWars ("
                    + throwable + "); bots will spawn without arena integration.");
            return null;
        }
    }

    private HSkyWarsHook(SkyWarsBots plugin, Plugin hskywars)
            throws ReflectiveOperationException {
        this.plugin = plugin;
        ClassLoader loader = hskywars.getClass().getClassLoader();
        this.arenaManager = hskywars.getClass().getMethod("getArenaManager").invoke(hskywars);
        this.getArenas = arenaManager.getClass().getMethod("getArenas");

        Class<?> arenaClass = Class.forName(
                "com.axeelheaven.hskywars.arenas.Arena", true, loader);
        Class<?> spawnClass = Class.forName(
                "com.axeelheaven.hskywars.arenas.ArenaSpawn", true, loader);

        this.getName = arenaClass.getMethod("getName");
        this.getPlayers = arenaClass.getMethod("getPlayers");
        this.getArenaState = arenaClass.getMethod("getArenaState");
        this.getArenaType = arenaClass.getMethod("getArenaType");
        this.getMinPlayers = arenaClass.getMethod("getMinPlayers");
        this.getMaxPlayers = arenaClass.getMethod("getMaxPlayers");
        this.addPlayer = arenaClass.getMethod("addPlayer", Player.class);
        this.removePlayer = arenaClass.getMethod("removePlayer", Player.class);
        this.getSpawnpoints = arenaClass.getMethod("getSpawnpoints");
        this.getWaitting = arenaClass.getMethod("getWaitting");
        this.getSpectator = arenaClass.getMethod("getSpectator");
        this.spawnGetLocation = spawnClass.getMethod("getLocation");
        this.getArenaChests = arenaClass.getMethod("getArenaChests");
        this.getCached = arenaClass.getMethod("getCached");
        this.getSpectators = arenaClass.getMethod("getSpectators");

        Class<?> chestGameClass = Class.forName(
                "com.axeelheaven.hskywars.arenas.chests.ChestGame", true, loader);
        this.chestGameInventoryField = chestGameClass.getDeclaredField("inventory");
        this.chestGameInventoryField.setAccessible(true);
        this.setChestOpened = chestGameClass.getMethod("setOpened", boolean.class);
        this.openChestGameMethod = chestGameClass.getMethod("open", boolean.class);
        this.isChestGameOpenedMethod = chestGameClass.getMethod("isOpened");

        // GameManager.getData(Player) -> HData, HData.getObject(DataType).
        // ARENA_SPAWN holds the cage location that addPlayer assigned to the
        // player; fake players cannot rely on CraftPlayer#teleport because no
        // client ever confirms the pending teleport.
        this.gameManager = invoke(hskywars.getClass().getMethod("getGameManager"), hskywars);
        this.getData = gameManager.getClass().getMethod("getData", Player.class);
        Class<?> dataClass = Class.forName(
                "com.axeelheaven.hskywars.database.HData", true, loader);
        Class<?> dataTypeClass = Class.forName(
                "com.axeelheaven.hskywars.database.DataType", true, loader);
        this.getObject = dataClass.getMethod("getObject", dataTypeClass);
        this.resetGame = dataClass.getMethod("resetGame");
        this.arenaSpawnKey = dataTypeClass.getField("ARENA_SPAWN").get(null);
    }

    @SuppressWarnings("unchecked")
    private Map<Object, Object> arenaMap() {
        Object value = invoke(getArenas, arenaManager);
        if (!(value instanceof Map)) {
            return new LinkedHashMap<Object, Object>();
        }
        return (Map<Object, Object>) value;
    }

    List<ArenaInfo> listArenas() {
        List<ArenaInfo> arenas = new ArrayList<ArenaInfo>();
        for (Object arena : arenaMap().values()) {
            try {
                List<Player> players = new ArrayList<Player>();
                Object rawPlayers = invoke(getPlayers, arena);
                if (rawPlayers instanceof List) {
                    for (Object raw : (List<?>) rawPlayers) {
                        if (raw instanceof Player) {
                            players.add((Player) raw);
                        }
                    }
                }
                arenas.add(new ArenaInfo(
                        arena,
                        String.valueOf(invoke(getName, arena)),
                        String.valueOf(invoke(getArenaState, arena)),
                        String.valueOf(invoke(getArenaType, arena)),
                        ((Number) invoke(getMinPlayers, arena)).intValue(),
                        ((Number) invoke(getMaxPlayers, arena)).intValue(),
                        players,
                        arenaCenter(arena)));
            } catch (Exception exception) {
                plugin.getLogger().warning("Failed to read HSkyWars arena: " + exception);
            }
        }
        return arenas;
    }

    ArenaInfo findArena(Player sender) {
        List<ArenaInfo> arenas = listArenas();
        if (sender != null) {
            for (ArenaInfo arena : arenas) {
                if (arena.players.contains(sender)) {
                    return arena;
                }
            }
        }
        // Prefer SOLO arenas; RANKED arenas may reject bots because of level
        // requirements. Both types are fallbacks when no SOLO arena is open.
        ArenaInfo bestSolo = null;
        ArenaInfo bestRanked = null;
        for (ArenaInfo arena : arenas) {
            if (!arena.joinable()) {
                continue;
            }
            if ("SOLO".equals(arena.type)) {
                if (bestSolo == null || arena.playerCount > bestSolo.playerCount) {
                    bestSolo = arena;
                }
            } else if ("RANKED".equals(arena.type)) {
                if (bestRanked == null || arena.playerCount > bestRanked.playerCount) {
                    bestRanked = arena;
                }
            }
        }
        return bestSolo != null ? bestSolo : bestRanked;
    }

    /**
     * Reads the spawn/cage location HSkyWars assigned to a joined player via
     * {@code HData.getObject(DataType.ARENA_SPAWN)}. Returns null when the
     * reflection read fails; callers then keep the bot where it physically is.
     */
    Location getAssignedSpawn(Object arena, Player player) {
        try {
            Object data = invoke(getData, gameManager, player);
            Object value = invoke(getObject, data, arenaSpawnKey);
            return value instanceof Location ? ((Location) value).clone() : null;
        } catch (Exception exception) {
            plugin.getLogger().warning("Could not read assigned spawn for "
                    + player.getName() + ": " + exception);
            return null;
        }
    }

    Location getInitialLocation(Object arena) {
        Location location = readLocation(arena, getWaitting);
        if (isUsable(location)) {
            return location.clone();
        }
        List<Location> spawns = spawnLocations(arena);
        if (!spawns.isEmpty()) {
            return spawns.get(0).clone();
        }
        location = readLocation(arena, getSpectator);
        return isUsable(location) ? location.clone() : null;
    }

    private Location readLocation(Object arena, Method getter) {
        try {
            Object value = invoke(getter, arena);
            return value instanceof Location ? (Location) value : null;
        } catch (Exception exception) {
            return null;
        }
    }

    private boolean isUsable(Location location) {
        return location != null && location.getWorld() != null;
    }

    @SuppressWarnings("unchecked")
    private List<Location> spawnLocations(Object arena) {
        List<Location> locations = new ArrayList<Location>();
        Object raw = invoke(getSpawnpoints, arena);
        if (!(raw instanceof List)) {
            return locations;
        }
        for (Object spawn : (List<?>) raw) {
            Object location = invoke(spawnGetLocation, spawn);
            if (location instanceof Location && ((Location) location).getWorld() != null) {
                locations.add((Location) location);
            }
        }
        return locations;
    }

    Location arenaCenter(Object arena) {
        List<Location> spawns = spawnLocations(arena);
        if (spawns.isEmpty()) {
            Location spectator = readLocation(arena, getSpectator);
            return spectator == null ? null : spectator.clone();
        }
        double x = 0.0D;
        double y = 0.0D;
        double z = 0.0D;
        for (Location location : spawns) {
            x += location.getX();
            y += location.getY();
            z += location.getZ();
        }
        Location center = spawns.get(0).clone();
        center.setX(x / spawns.size());
        center.setY(y / spawns.size());
        center.setZ(z / spawns.size());
        return center;
    }

    String state(Object arena) {
        return String.valueOf(invoke(getArenaState, arena));
    }

    boolean isIngame(Object arena) {
        return "INGAME".equals(state(arena));
    }

    int playerCount(Object arena) {
        Object raw = invoke(getPlayers, arena);
        return raw instanceof List ? ((List<?>) raw).size() : 0;
    }

    /** Raw HSkyWars membership list of an arena, or null when unreadable. */
    List<?> members(Object arena) {
        Object raw = invoke(getPlayers, arena);
        return raw instanceof List ? (List<?>) raw : null;
    }

    boolean isMember(Object arena, Player player) {
        Object raw = invoke(getPlayers, arena);
        return raw instanceof List && ((List<?>) raw).contains(player);
    }

    boolean addPlayer(Object arena, Player player) {
        invoke(addPlayer, arena, player);
        return isMember(arena, player);
    }

    void removePlayer(Object arena, Player player) {
        try {
            invoke(removePlayer, arena, player);
        } catch (Exception exception) {
            plugin.getLogger().warning("HSkyWars removePlayer failed for "
                    + player.getName() + ": " + exception);
        }
    }

    /**
     * After RIGHT_CLICK_BLOCK has run, HSkyWars stores the lazily refilled
     * ChestGame in arena.getArenaChests() (keyed by the clicked block Location).
     * ChestGame has no public getInventory(), so read its inventory field.
     */
    Inventory getRefilledChestInventory(Object arena, Location exactBlockLocation) {
        try {
            Object raw = invoke(getArenaChests, arena);
            if (!(raw instanceof Map)) {
                return null;
            }
            Object chestGame = ((Map<?, ?>) raw).get(exactBlockLocation);
            if (chestGame == null) {
                return null;
            }
            Object value = chestGameInventoryField.get(chestGame);
            return value instanceof Inventory ? (Inventory) value : null;
        } catch (Throwable throwable) {
            plugin.getLogger().warning("读取 HSkyWars ChestGame 库存失败: " + throwable);
            return null;
        }
    }

    /**
     * Fallback refill via HSkyWars' own ChestGame API when the synthetic
     * PlayerInteractEvent was cancelled/ignored and left the chest empty.
     */
    Inventory refillChestDirectly(Object arena, Location blockLocation) {
        try {
            Plugin hswPlugin = Bukkit.getPluginManager().getPlugin("HSkyWars");
            if (hswPlugin == null || arena == null || blockLocation == null) {
                return null;
            }
            ClassLoader loader = hswPlugin.getClass().getClassLoader();
            Class<?> chestGameClass = Class.forName(
                    "com.axeelheaven.hskywars.arenas.chests.ChestGame", true, loader);
            Object chestGame = null;
            for (java.lang.reflect.Constructor<?> ctor : chestGameClass.getConstructors()) {
                Class<?>[] params = ctor.getParameterTypes();
                if (params.length == 3 && params[2] == Location.class
                        && params[1].isAssignableFrom(arena.getClass())
                        && params[0].isAssignableFrom(hswPlugin.getClass())) {
                    chestGame = ctor.newInstance(hswPlugin, arena, blockLocation.clone());
                    break;
                }
            }
            if (chestGame == null) {
                return null;
            }
            Object refilled = chestGameClass.getMethod("refill").invoke(chestGame);
            Object target = refilled != null ? refilled : chestGame;
            Object mapObj = invoke(getArenaChests, arena);
            if (mapObj instanceof Map) {
                ((Map<Object, Object>) mapObj).put(blockLocation, target);
            }
            Object inv = chestGameInventoryField.get(target);
            return inv instanceof Inventory ? (Inventory) inv : null;
        } catch (Throwable throwable) {
            plugin.getLogger().warning("ChestGame 直接补货兜底失败: " + throwable);
            return null;
        }
    }

    /** True when ChestGame is already registered in arena.getArenaChests() (i.e. opened at least once). */
    boolean hasChestGame(Object arena, Location exactBlockLocation) {
        try {
            if (arena == null || exactBlockLocation == null) return false;
            Object raw = invoke(getArenaChests, arena);
            return raw instanceof Map && ((Map<?, ?>) raw).containsKey(exactBlockLocation);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** Reads ChestGame.isOpened() (stays true once HSkyWars open(true) has run). */
    boolean isChestGameOpened(Object arena, Location exactBlockLocation) {
        try {
            Object chestGame = getChestGameObject(arena, exactBlockLocation);
            if (chestGame == null) return false;
            Object value = isChestGameOpenedMethod.invoke(chestGame);
            return Boolean.TRUE.equals(value);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * Calls HSkyWars' own ChestGame.open(true): opens lid via HSkyWars NMS and
     * sets opened=true so the chest visibly remains open like real-player looted chests.
     */
    void keepChestGameOpen(Object arena, Location exactBlockLocation) {
        try {
            Object chestGame = getChestGameObject(arena, exactBlockLocation);
            if (chestGame != null) {
                openChestGameMethod.invoke(chestGame, Boolean.TRUE);
            }
        } catch (Throwable ignored) {
            markChestGameOpened(arena, exactBlockLocation, true);
        }
    }

    private Object getChestGameObject(Object arena, Location exactBlockLocation) {
        if (arena == null || exactBlockLocation == null) return null;
        Object raw = invoke(getArenaChests, arena);
        if (!(raw instanceof Map)) return null;
        return ((Map<?, ?>) raw).get(exactBlockLocation);
    }

    void markChestGameOpened(Object arena, Location exactBlockLocation, boolean opened) {
        try {
            Object raw = invoke(getArenaChests, arena);
            if (raw instanceof Map) {
                Object chestGame = ((Map<?, ?>) raw).get(exactBlockLocation);
                if (chestGame != null) {
                    invoke(setChestOpened, chestGame, Boolean.valueOf(opened));
                }
            }
        } catch (Throwable ignored) {
            // Lid flag is cosmetic/bookkeeping; container transfer still works.
        }
    }

    /**
     * Detaches a fake player from arena/cached/spectator lists and resets its
     * HData WITHOUT calling Arena.removePlayer (which teleports to lobby, fires
     * GameLeaveEvent and runs checkWin on shutdown/clearAll).
     */
    void detachParticipant(Object arena, Player player, boolean resetData) {
        try {
            removeFromList(invoke(getPlayers, arena), player);
            removeFromList(invoke(getCached, arena), player);
            removeFromList(invoke(getSpectators, arena), player);

            Plugin pluginRef = Bukkit.getPluginManager().getPlugin("HSkyWars");
            if (pluginRef != null) {
                ClassLoader loader = pluginRef.getClass().getClassLoader();
                Class<?> spectatorClass = Class.forName(
                        "com.axeelheaven.hskywars.listeners.SpectatorListener", true, loader);
                Object instance = spectatorClass.getMethod("getInstance").invoke(null);
                Object globalList = spectatorClass.getMethod("getSpectator").invoke(instance);
                removeFromList(globalList, player);
            }
            if (resetData) {
                Object data = invoke(getData, gameManager, player);
                if (data != null) {
                    invoke(resetGame, data);
                }
            }
        } catch (Throwable throwable) {
            plugin.getLogger().warning("清理假人 HSkyWars 成员数据失败: " + throwable);
        }
    }

    private static void removeFromList(Object raw, Player player) {
        if (raw instanceof List) {
            // Remove matching references/equality entries safely via snapshot.
            List<Object> copy = new ArrayList<Object>((List<?>) raw);
            for (Object entry : copy) {
                if (player.equals(entry)) {
                    ((List<?>) raw).remove(entry);
                }
            }
        }
    }

    private Object invoke(Method method, Object target, Object... args) {
        try {
            return method.invoke(target, args);
        } catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause() == null
                    ? exception : exception.getCause();
            throw new IllegalStateException(method.getName() + " failed: " + cause, cause);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException(method.getName() + " failed: " + exception, exception);
        }
    }
}
