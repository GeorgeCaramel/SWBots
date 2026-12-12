/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.ClickEvent
 *  net.md_5.bungee.api.chat.ClickEvent$Action
 *  net.md_5.bungee.api.chat.ComponentBuilder
 *  net.md_5.bungee.api.chat.HoverEvent
 *  net.md_5.bungee.api.chat.HoverEvent$Action
 *  net.md_5.bungee.api.chat.TextComponent
 *  org.bukkit.ChatColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Player
 */
package com.axeelheaven.hskywars.util;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class FancyMessage {
    private /* synthetic */ TextComponent currentComponent;
    private static final /* synthetic */ int[] llIlI;
    private final /* synthetic */ ArrayList<TextComponent> textComponents;
    private static final /* synthetic */ String[] llIIl;

    public void send(CommandSender commandSender) {
        if (FancyMessage.lllIlI(commandSender instanceof Player)) {
            this.send((Player)commandSender);
        }
    }

    public void send(Player player) {
        Iterator<TextComponent> iterator = this.textComponents.iterator();
        while (FancyMessage.lllIlI(iterator.hasNext() ? 1 : 0)) {
            TextComponent textComponent = iterator.next();
            player.spigot().sendMessage((BaseComponent)textComponent);
            "".length();
            if (" ".length() > -" ".length()) continue;
            return;
        }
    }

    private static boolean lllIlI(int n) {
        return n != 0;
    }

    public FancyMessage blod(boolean bl) {
        this.currentComponent.setBold(Boolean.valueOf(bl));
        return this;
    }

    public FancyMessage color(net.md_5.bungee.api.ChatColor chatColor) {
        this.currentComponent.setColor(chatColor);
        return this;
    }

    private static void llIllI() {
        llIlI = new int[3];
        FancyMessage.llIlI[0] = 84 + 66 - 2 + 36 ^ 99 + 130 - 109 + 38;
        FancyMessage.llIlI[1] = (0x11 ^ 0x45 ^ (0xA5 ^ 0xC4)) & (0x39 ^ 0x6C ^ (0x64 ^ 4) ^ -" ".length());
        FancyMessage.llIlI[2] = " ".length();
    }

    private static boolean lllIIl(Object object) {
        return object == null;
    }

    public FancyMessage click(ClickEvent.Action action, String string) {
        this.currentComponent.setClickEvent(new ClickEvent(action, string));
        return this;
    }

    public FancyMessage build() {
        if (FancyMessage.llIlll(this.textComponents.contains(this.currentComponent) ? 1 : 0)) {
            this.textComponents.add(this.currentComponent);
            "".length();
        }
        return this;
    }

    public FancyMessage hover(String ... stringArray) {
        String string = null;
        String[] stringArray2 = stringArray;
        int n = stringArray2.length;
        int n2 = llIlI[1];
        while (FancyMessage.lllIII(n2, n)) {
            String string2 = stringArray2[n2];
            if (FancyMessage.lllIIl(string2)) {
                "".length();
                if ("   ".length() >= (0x20 ^ 2 ^ (0x5F ^ 0x79))) {
                    return null;
                }
            } else if (FancyMessage.lllIIl(string)) {
                string = ChatColor.translateAlternateColorCodes((char)llIlI[0], (String)string2);
                "".length();
                if (((0x4F ^ 0x70 ^ (0x51 ^ 0x77)) & (0xEC ^ 0x91 ^ (0x5A ^ 0x3E) ^ -" ".length())) != 0) {
                    return null;
                }
            } else {
                string = String.valueOf(new StringBuilder().append(string).append(llIIl[llIlI[1]]).append(ChatColor.translateAlternateColorCodes((char)llIlI[0], (String)string2)));
            }
            ++n2;
            "".length();
            if (-" ".length() != (0xC7 ^ 0xC3)) continue;
            return null;
        }
        if (FancyMessage.lllIIl(string)) {
            return this;
        }
        this.currentComponent.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder(string).create()));
        return this;
    }

    static {
        FancyMessage.llIllI();
        FancyMessage.llIlIl();
    }

    private static boolean llIlll(int n) {
        return n == 0;
    }

    private static String llIlII(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = llIlI[1];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = llIlI[1];
        while (FancyMessage.lllIII(n3, n2)) {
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

    public FancyMessage(String string) {
        this.textComponents = new ArrayList();
        this.currentComponent = new TextComponent(net.md_5.bungee.api.ChatColor.translateAlternateColorCodes((char)llIlI[0], (String)string));
    }

    private static boolean lllIII(int n, int n2) {
        return n < n2;
    }

    private static void llIlIl() {
        llIIl = new String[llIlI[2]];
        FancyMessage.llIIl[FancyMessage.llIlI[1]] = FancyMessage.llIlII("Yw==", "iPuGa");
    }
}

