package com.example.swbots;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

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
    private final Method getWaitting;
    private final Method getSpectator;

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
        } catch (Exception exception) {
            plugin.getLogger().warning("Could not hook into HSkyWars: " + exception);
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
        ArenaInfo best = null;
        for (ArenaInfo arena : arenas) {
            if (!"SOLO".equals(arena.type) && !"RANKED".equals(arena.type)) {
                continue;
            }
            if (!arena.joinable()) {
                continue;
            }
            if (best == null || arena.playerCount > best.playerCount) {
                best = arena;
            }
        }
        return best;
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
