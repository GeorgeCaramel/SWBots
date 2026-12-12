/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.custom.hologram;

import java.util.HashMap;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public interface Hologram {
    public void delete();

    public Hologram setLines(Player var1, List<String> var2);

    public Location getLocation();

    public List<String> getLines(Player var1);

    public Hologram display(Player var1);

    public Hologram update(Player var1);

    public HashMap<Player, List<Integer>> getIDS();

    public List<Player> getRender();

    public HashMap<String, Object> getData();

    public Hologram delete(Player var1);

    public void setLocation(Location var1);
}

