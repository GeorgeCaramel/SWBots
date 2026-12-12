/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.ConfigurationSection
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.FileConfigurationOptions
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.axeelheaven.hskywars.custom.config;

import com.axeelheaven.hskywars.HSkyWars;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.FileConfigurationOptions;
import org.bukkit.configuration.file.YamlConfiguration;

public class HConfigurationBuilder
extends HConfiguration {
    private static final /* synthetic */ int[] lllIIIlII;
    private /* synthetic */ FileConfiguration config;

    @Override
    public char getChar(String string) {
        return ((Character)this.config.get(string)).charValue();
    }

    @Override
    public float getFloat(String string) {
        return ((Float)this.config.get(string)).floatValue();
    }

    @Override
    public Object get(String string) {
        return this.config.get(string);
    }

    @Override
    public List<?> getList(String string, List<?> list) {
        return this.config.getList(string, list);
    }

    public HConfigurationBuilder(File file, HSkyWars hSkyWars) {
        super(file, hSkyWars);
    }

    @Override
    public Object getDefault(String string) {
        return this.config.getDefaults().get(string);
    }

    @Override
    public void set(String string, Object object) {
        super.set(string, object);
        this.config.set(string, object);
    }

    public <T> T get(String string, T t) {
        return (T)this.config.get(string, t);
    }

    @Override
    public Collection<String> getKeys() {
        return this.config.getKeys(lllIIIlII[1]);
    }

    @Override
    public List<Boolean> getBooleanList(String string) {
        return this.config.getBooleanList(string);
    }

    @Override
    public int getInt(String string, int n) {
        return this.config.getInt(string, n);
    }

    @Override
    public FileConfigurationOptions options() {
        return this.config.options();
    }

    @Override
    public void addDefault(String string, Object object) {
        this.config.addDefault(string, object);
    }

    @Override
    public short getShort(String string) {
        return (Short)this.config.get(string);
    }

    @Override
    public String getString(String string, String string2) {
        return this.config.getString(string, string2);
    }

    @Override
    public boolean getBoolean(String string, boolean bl) {
        return this.config.getBoolean(string, bl);
    }

    @Override
    public List<Double> getDoubleList(String string) {
        return this.config.getDoubleList(string);
    }

    @Override
    public void load() {
        this.config = YamlConfiguration.loadConfiguration((File)this.file);
        this.config.options().copyDefaults(lllIIIlII[0]);
        "".length();
        super.load();
    }

    @Override
    public boolean isConfigurationSection(String string) {
        return this.config.isConfigurationSection(string);
    }

    @Override
    public boolean isSet(String string) {
        return this.config.isSet(string);
    }

    @Override
    public void addDefault(String string, Object object, String ... stringArray) {
        super.addDefault(string, object, stringArray);
        this.config.addDefault(string, object);
    }

    @Override
    public List<Byte> getByteList(String string) {
        return this.config.getByteList(string);
    }

    @Override
    public double getDouble(String string, double d) {
        return this.config.getDouble(string, d);
    }

    @Override
    public byte getByte(String string) {
        return (Byte)this.config.get(string);
    }

    @Override
    public boolean contains(String string) {
        return this.config.isSet(string);
    }

    @Override
    public short getShort(String string, short s) {
        return (Short)this.config.get(string, (Object)s);
    }

    @Override
    public List<?> getList(String string) {
        return this.config.getList(string);
    }

    @Override
    public int getInt(String string) {
        return this.config.getInt(string);
    }

    @Override
    public double getDouble(String string) {
        return this.config.getDouble(string);
    }

    @Override
    public List<Short> getShortList(String string) {
        return this.config.getShortList(string);
    }

    @Override
    public FileConfiguration getConfig() {
        return this.config;
    }

    @Override
    public List<String> getStringList(String string) {
        return this.config.getStringList(string);
    }

    @Override
    public List<Integer> getIntList(String string) {
        return this.config.getIntegerList(string);
    }

    @Override
    public void set(String string, Object object, String ... stringArray) {
        super.set(string, object, stringArray);
        this.config.set(string, object);
    }

    @Override
    public List<Float> getFloatList(String string) {
        return this.config.getFloatList(string);
    }

    @Override
    public char getChar(String string, char c) {
        return ((Character)this.config.get(string, (Object)Character.valueOf(c))).charValue();
    }

    @Override
    public byte getByte(String string, byte by) {
        return (Byte)this.config.get(string, (Object)by);
    }

    static {
        HConfigurationBuilder.lIlIllIIIII();
    }

    private static void lIlIllIIIII() {
        lllIIIlII = new int[2];
        HConfigurationBuilder.lllIIIlII[0] = " ".length();
        HConfigurationBuilder.lllIIIlII[1] = (0x21 ^ 0x15) & ~(0x51 ^ 0x65);
    }

    @Override
    public boolean getBoolean(String string) {
        return this.config.getBoolean(string);
    }

    @Override
    public List<Character> getCharList(String string) {
        return this.config.getCharacterList(string);
    }

    @Override
    public String getString(String string) {
        return this.config.getString(string);
    }

    @Override
    public List<Long> getLongList(String string) {
        return this.config.getLongList(string);
    }

    @Override
    public long getLong(String string, long l) {
        return this.config.getLong(string, l);
    }

    @Override
    public float getFloat(String string, float f) {
        return ((Float)this.config.get(string, (Object)Float.valueOf(f))).floatValue();
    }

    @Override
    public long getLong(String string) {
        return this.config.getLong(string);
    }

    @Override
    public ConfigurationSection getConfigurationSection(String string) {
        return this.config.getConfigurationSection(string);
    }

    @Override
    public HConfiguration save() {
        try {
            this.config.save(this.file);
            "".length();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        if (" ".length() > " ".length()) {
            return null;
        }
        super.save();
        "".length();
        return this;
    }

    @Override
    public Collection<String> getKeys(boolean bl) {
        return this.config.getKeys(bl);
    }
}

