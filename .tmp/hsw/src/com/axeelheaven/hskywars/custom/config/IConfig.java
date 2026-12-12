/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.FileConfigurationOptions
 */
package com.axeelheaven.hskywars.custom.config;

import java.util.Collection;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.FileConfigurationOptions;

public interface IConfig {
    public boolean isSet(String var1);

    public short getShort(String var1);

    public List<?> getList(String var1, List<?> var2);

    public char getChar(String var1);

    public List<Byte> getByteList(String var1);

    public Object getDefault(String var1);

    public Object get(String var1);

    public FileConfiguration getConfig();

    public List<?> getList(String var1);

    public List<String> getComments(String var1);

    public FileConfigurationOptions options();

    public float getFloat(String var1);

    public String getString(String var1, String var2);

    public int getInt(String var1, int var2);

    public float getFloat(String var1, float var2);

    public List<Integer> getIntList(String var1);

    public void set(String var1, Object var2);

    public boolean getBoolean(String var1, boolean var2);

    public double getDouble(String var1);

    public void addDefault(String var1, Object var2, String ... var3);

    public List<Long> getLongList(String var1);

    public short getShort(String var1, short var2);

    public List<Short> getShortList(String var1);

    public boolean isConfigurationSection(String var1);

    public void addDefault(String var1, Object var2);

    public double getDouble(String var1, double var2);

    public byte getByte(String var1, byte var2);

    public Collection<String> getKeys();

    public List<Character> getCharList(String var1);

    public List<Double> getDoubleList(String var1);

    public void set(String var1, Object var2, String ... var3);

    public List<Float> getFloatList(String var1);

    public int getInt(String var1);

    public ConfigurationSection getConfigurationSection(String var1);

    public <T> Object get(String var1, T var2);

    public long getLong(String var1, long var2);

    public char getChar(String var1, char var2);

    public boolean getBoolean(String var1);

    public List<String> getStringList(String var1);

    public byte getByte(String var1);

    public List<Boolean> getBooleanList(String var1);

    public String getString(String var1);

    public boolean contains(String var1);

    public long getLong(String var1);

    public Collection<String> getKeys(boolean var1);
}

