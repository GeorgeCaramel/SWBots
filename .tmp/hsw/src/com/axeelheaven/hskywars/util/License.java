/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.json.simple.JSONObject
 *  org.json.simple.parser.JSONParser
 *  org.json.simple.parser.ParseException
 */
package com.axeelheaven.hskywars.util;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class License {
    private static License instance;
    private boolean request = false;
    private String USER_NAME = "4944";
    private final String USER = "4944";
    private final String RESOURCE = "69029";
    private final String UNIQUEID = "95033743";

    public String getUserName() {
        if (!this.request) {
            try {
                StringBuilder stringBuilder = new StringBuilder().append("http://api.spiget.org/v2/authors/");
                this.getClass();
                URL uRL = new URL(stringBuilder.append("4944").toString());
                URLConnection uRLConnection = uRL.openConnection();
                this.USER_NAME = ((JSONObject)new JSONParser().parse((Reader)new InputStreamReader(uRL.openConnection().getInputStream(), StandardCharsets.UTF_8))).get((Object)"name").toString();
                this.request = !this.request;
            }
            catch (IOException | ParseException throwable) {
                Bukkit.getServer().getLogger().log(Level.WARNING, "It has not been possible to verify the name of the buyer of this plugin!");
            }
        }
        return String.valueOf(this.USER_NAME);
    }

    public static License getInstance() {
        if (instance == null) {
            instance = new License();
        }
        return instance;
    }

    public String getUSER() {
        this.getClass();
        return "4944";
    }

    public String getRESOURCE() {
        this.getClass();
        return "69029";
    }

    public String getUNIQUEID() {
        this.getClass();
        return "95033743";
    }
}

