/*
 * Decompiled with CFR 0.152.
 */
package com.axeelheaven.hskywars.database;

import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.options.tops.Top;
import java.sql.Connection;
import java.util.List;
import java.util.UUID;

public interface Database {
    public boolean connect();

    public void close();

    public void create(UUID var1, String var2);

    public Connection getConnection();

    public boolean exist(UUID var1);

    public void load(HData var1, UUID var2);

    public String type();

    public void createTables();

    public void save(HData var1);

    public List<Top> getTop(String var1);

    public String table();
}

