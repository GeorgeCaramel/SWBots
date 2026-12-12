/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.axeelheaven.spigot.api.PartyAPI
 *  me.clip.placeholderapi.PlaceholderAPI
 *  net.milkbowl.vault.economy.Economy
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.plugin.PluginManager
 *  org.bukkit.plugin.RegisteredServiceProvider
 *  org.bukkit.plugin.java.JavaPlugin
 */
package com.axeelheaven.hskywars;

import com.axeelheaven.hskywars.GameManager;
import com.axeelheaven.hskywars.api.HSkyWarsAPI;
import com.axeelheaven.hskywars.api.NametagAPI;
import com.axeelheaven.hskywars.api.PlaceholderAPIHook;
import com.axeelheaven.hskywars.arenas.Arena;
import com.axeelheaven.hskywars.arenas.ArenaManager;
import com.axeelheaven.hskywars.arenas.ArenaType;
import com.axeelheaven.hskywars.arenas.chests.ChestManager;
import com.axeelheaven.hskywars.arenas.events.EventsManager;
import com.axeelheaven.hskywars.arenas.rooms.RoomManager;
import com.axeelheaven.hskywars.arenas.signs.SignManager;
import com.axeelheaven.hskywars.arenas.team.Team;
import com.axeelheaven.hskywars.commands.JoinCommand;
import com.axeelheaven.hskywars.commands.LangCommand;
import com.axeelheaven.hskywars.commands.LeaveCommand;
import com.axeelheaven.hskywars.commands.MainCommand;
import com.axeelheaven.hskywars.commands.PointsCommand;
import com.axeelheaven.hskywars.commands.ReviveCommand;
import com.axeelheaven.hskywars.commands.RoomCommand;
import com.axeelheaven.hskywars.commands.SetupCommand;
import com.axeelheaven.hskywars.commands.SpectateCommand;
import com.axeelheaven.hskywars.commands.StartCommand;
import com.axeelheaven.hskywars.commands.TitleCommand;
import com.axeelheaven.hskywars.custom.config.ConfigurationManager;
import com.axeelheaven.hskywars.custom.config.HConfiguration;
import com.axeelheaven.hskywars.custom.config.HConfigurationBuilder;
import com.axeelheaven.hskywars.custom.hologram.HologramManager;
import com.axeelheaven.hskywars.custom.items.ItemManager;
import com.axeelheaven.hskywars.custom.menus.MenuManager;
import com.axeelheaven.hskywars.custom.objects.RewardManager;
import com.axeelheaven.hskywars.custom.sockets.SocketManager;
import com.axeelheaven.hskywars.database.DataType;
import com.axeelheaven.hskywars.database.Database;
import com.axeelheaven.hskywars.database.HData;
import com.axeelheaven.hskywars.database.types.MySQL;
import com.axeelheaven.hskywars.database.types.SQLite;
import com.axeelheaven.hskywars.listeners.BungeeListener;
import com.axeelheaven.hskywars.listeners.GameListener;
import com.axeelheaven.hskywars.listeners.LobbyListener;
import com.axeelheaven.hskywars.listeners.SetupListener;
import com.axeelheaven.hskywars.listeners.SignListener;
import com.axeelheaven.hskywars.listeners.SpectatorListener;
import com.axeelheaven.hskywars.listeners.StorageListener;
import com.axeelheaven.hskywars.nms.NMSInterface;
import com.axeelheaven.hskywars.options.balloons.BalloonManager;
import com.axeelheaven.hskywars.options.cages.CagesManager;
import com.axeelheaven.hskywars.options.killeffects.KillEffectManager;
import com.axeelheaven.hskywars.options.killsounds.SoundManager;
import com.axeelheaven.hskywars.options.kits.KitsManager;
import com.axeelheaven.hskywars.options.perks.PerkManager;
import com.axeelheaven.hskywars.options.taunts.TauntManager;
import com.axeelheaven.hskywars.options.tops.TopManager;
import com.axeelheaven.hskywars.options.trails.TrailManager;
import com.axeelheaven.hskywars.options.wineffects.WinEffectManager;
import com.axeelheaven.hskywars.ranks.RankManager;
import com.axeelheaven.hskywars.scoreboard.ScoreboardManager;
import com.axeelheaven.hskywars.util.Util;
import com.axeelheaven.hskywars.util.spigot.Metrics;
import com.axeelheaven.hskywars.util.spigot.Updater;
import com.axeelheaven.spigot.api.PartyAPI;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import me.clip.placeholderapi.PlaceholderAPI;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class HSkyWars
extends JavaPlugin {
    private /* synthetic */ boolean placeholderapi;
    private /* synthetic */ boolean globalParty;
    private /* synthetic */ HConfiguration taunts;
    private /* synthetic */ HConfiguration ranks;
    private /* synthetic */ ArenaManager arenaManager;
    private /* synthetic */ NametagAPI nametagAPI;
    private /* synthetic */ PartyAPI partyAPI;
    private /* synthetic */ HConfiguration messagesEs;
    private /* synthetic */ HConfiguration killsounds;
    private /* synthetic */ HConfiguration cages;
    private /* synthetic */ WinEffectManager winEffectManager;
    private /* synthetic */ RoomManager roomManager;
    private /* synthetic */ RankManager rankManager;
    private /* synthetic */ HConfiguration trails;
    private /* synthetic */ ItemManager itemManager;
    private /* synthetic */ HConfiguration items;
    private /* synthetic */ HConfiguration wineffects;
    private /* synthetic */ String minecraftVersion;
    private /* synthetic */ KitsManager kitsManager;
    private /* synthetic */ TrailManager trailManager;
    private /* synthetic */ SoundManager soundManager;
    private /* synthetic */ HConfiguration messagesEn;
    private static final /* synthetic */ int[] lIIIIlIlIl;
    private /* synthetic */ Util util;
    private /* synthetic */ EventsManager eventsManager;
    private /* synthetic */ NMSInterface nmsInterface;
    private /* synthetic */ ChestManager chestManager;
    final /* synthetic */ DecimalFormat decimalFormat;
    private /* synthetic */ TauntManager tauntManager;
    private /* synthetic */ RewardManager rewardManager;
    private /* synthetic */ Economy economy;
    private /* synthetic */ HConfiguration perks;
    private /* synthetic */ HConfiguration balloons;
    private /* synthetic */ SignManager signManager;
    private /* synthetic */ BalloonManager balloonManager;
    private /* synthetic */ ScoreboardManager scoreboardManager;
    private /* synthetic */ SocketManager socketManager;
    private /* synthetic */ GameManager gameManager;
    private /* synthetic */ TopManager topManager;
    private /* synthetic */ KillEffectManager killEffectManager;
    private /* synthetic */ HConfiguration killeffects;
    private /* synthetic */ boolean isLoader;
    private /* synthetic */ HConfiguration signs;
    private static final /* synthetic */ String[] llllIIIII;
    private /* synthetic */ HologramManager hologramManager;
    private /* synthetic */ Database databaseInterface;
    private /* synthetic */ CagesManager cagesManager;
    private /* synthetic */ MenuManager menuManager;
    private /* synthetic */ PerkManager perkManager;
    public int 6a449f6e032f408e = 103186432;
    private /* synthetic */ HConfiguration settings;

    private static /* bridge */ /* synthetic */ void loadConfig0() {
    }

    private static boolean llIIlllIIII(Object object) {
        return object == null;
    }

    public ChestManager getChestManager() {
        return this.chestManager;
    }

    public HConfiguration getTaunts() {
        return this.taunts;
    }

    public static void 331f079797834() throws RuntimeException {
        block16: {
            Object object;
            Object object2;
            block15: {
                try {
                    object2 = (HttpURLConnection)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"_TE\u0007H[PA\u001d`g*", "ZEV\b%Z[[VVA\u000fZW", "\u001d\u001c\u007f\f\u0007CT\u001a]PAI`k*v\\W[PV\u0012\\\t[]", "5f3ff95961a14408905d3e19", 8907749967903006798L, new URL((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"P\\\u000f\u0017\u0005KVV\u000e[V\u0005EP\n\u001d\nFXJBXGJ\u001d,1XJ6RG\u0011", "Q\u000b[\rRP\u0002\u0005S\u0005R\\\u0007\u0006RVZT\u0003", "\u001b\u007f\bX\u0012R\u001c_\u0003]TK`A\u0016Z\fR\bz\u001cu_XE\u0005M_R\u000fT\u001a1GG\\]T\u0002", "3ab9d5555bfe4099a95fa", 1760665390797127129L, "\u02f5\u390a\ua2ac\u6410\u02ee\u3944\ua2f7\u644f\u02f0\u391b\ua2ac\u6412\u02f4\u391d\ua2ab\u644e\u02f9\u3917\ua2aa\u6405\u02fe\u390a\ua2b4\u6405\u02fc\u3915\ua2ab\u644e\u02e9\u3911\ua2f7\u6401\u02ed\u3917\ua2f7\u6413\u02e8\u391c\ua2b5\u6409\u02e9\u3951", 783680157)));
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[P\u0010TO_TEHyE\u0015A33}%\t__UVD\\^\u000f", "BT\u0012g\u0004@DT\u0015Ea\u0013^\u0016\u0004C\u0012\u001f", "\u0019}\fT\u0017P\u001e]\u0007_VNb\u0012\u0013X\b\u0001\n}ZTFT\u001e\r\u0007_VLbM\u0014X^\u0001\n\u0018c", "1cf5af0901df4d8f9e7", 2875696002557091886L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r\fO\u0004\u001a\u0007\u0007\r\n\u0007\u0004\u0014\u0004\u000bL\t\u0012\t\u001b\u0015\u0000\u0010\u0012L-2\t\u001bd\u0003G\u0012", "\u0000ZXUS\u0001STPT\u0003]VRS\u0007Y\u0000R", "J.\u000b\u0000\u0013\u0003M\u000e\u0000\f\u0005J1\u0015\u0017\u000b\u000f\u0006Y+K-\b\u0000\u0014\u0004N\u000e\u0003]\u0005\u001a2\u0016\u0010\b\f\u0005Z", "b3aaeab59a89", 911871931588869767L, "\u5e50\u390d\ua2bd\u6412\u5e28\u393f\ua2bf\u6405\u5e6b\u390a", -1806148091), (Object)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TXZ\u0019YORR[_RYA]V\u0019_K\\NAVDD\u0019pd\\NeV\u0017D", "U\u000f\u000e\u0003\u000eT\u0006\u0001\u0006\u0001V\u0000\u0003\u000b\u000eR\u000fY\u0007", "\u001f{]VNV\u0018[VYP\u0017dLJ^Y_\f~\u001f{\\VAY\u0018[V\\PJdCDQYP\f", "7277886e604f", 2682914673539565799L, "\u03fd\u3917\ua2aa\u6405\u03da\u390a\ua294\u6405\u03d8\u3915\ua2ab\u644d\u03f4\u391b\ua2ac\u6412\u03d0\u391d\ua2ab\u6440\u0388\u3950\ua2e8\u644f\u03d5\u3907\ua2b0\u6407\u03cc\u394d", 957154233));
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"YR\u0012\u0003\u001a]VGJ{G@C0f\u007f'\n]]\u0004\u0001\u0015\u000b\\Z", "@V\u00100QBFV\u0017GcF\\\u0015QA\u0010\u001c", "\u001b\u007f\u000e\u0003BR\u001c_\u0005]T\u001b`\u0011FZ\n\u0002\b\u007f\u000b\u0003\u0017\u0003\u001cX\u0005]TN`\u0011\u0016Z\u000f\u0002\b\u001a4", "3adb4eaeb2aa", 3193509934303741907L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"Q]\u000e\u0017RJWW\u000fZWRD\u0004]\u001c\u000b\u0012YK@XEJ\u001c{0YKbSC\u0010", "P\nZ\r\u0005Q\u0003\u0004R\u0004S\u000b\u0006R\u0005W[\u0000\u0002", "\u001a~\tXES\u001d^\u0002\\U\u001ca\u0015A[\r\u0006\t{\u001eu]XDRL^S[U\u001e0FE\b\\U\u0002", "25c93a71b30e48a", 325873518274578466L, "\u9838\u3932\ua2f5\u6435\u982f\u393b\ua28a", -1159292804), (Object)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n^\u0017S\u001d\u0000\u0000_\r\u0000S\u0013\\\\K[J\u000e\u001cGXBJKz`\u000e\u001cg\u0004D@", "\u0007]\n\r\u0004\u0006TS\u0002S\u0004\nQ\n\u0004\u0000\u000bXU", "M)YXD\u0004J\tR\u000b\u0002\u001d6M@\f]^^,\u0019uZX\u0013S\u001c\t\u0004^\u0002\u0019`\u0011BP\u000b\u0002\u0002", "e0392906f4c64", 1951576824165227138L, "\ud157\u394f\ua2ea\u6453\ud15c", 1302385006));
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\t\u0002E\u0007\u001f\r\u0006\u0017\u001d+\u0017E\u00130c/p\n\r\rU\u0005D\u000f\f_", "\u0010\u0006G%^\r\r\u0006P\u00177X\u000e\u0000^\u0016G", "K*\u001a0", "ce3f1e0824a54", 1391603453246386124L, object2, 0xFFFF9F70 & 0x1772);
                    HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000e\u0005DW\u001f\n\u0001\u0010\u001c,\u0010E\u00141c(q\u000b\n\n]UL_\u000b_", "\u0017\u0001FdT\u0015\u0011\u0001A\u00104C\u000b\u0014T\u0016F\u001d", "L(XWG\u0005K\bS\n\u0003\u001e7\u0010C\r\\\u0003_(RWNWK]S\n\u0003N7E@\rV\u0003_M`", "da261d81f2d84d80a9efaa", 3079163203527023246L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0005\t]LX\u001e\u0003\u0003\\\u000e\u0003X\u0010WWHXA\r\u001fD\u0003A\u0011Hqc\r\u001f5\u0007\u0011C", "\u0004^\tV\u000f\u0005WP\u0001P\u0007\u0001R\u0001\u000f\u0003\bSV", "N*Z\u0003O\u0007I\nQ\b\u0001\u00165FK\u000f^U]/\u001a.Y\u0003\u0010X\u001f\n\u0007\f\u0001Lc\u0012A[\b\u0001Y", "fb0b923c3cf54b92be20c", 6976732404514806541L, "\u175d\u3932\ua2f5\u6428\u1758\u392d\ua290", -1149495527), (Object)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZV_M\u0000A\\\\^Q\\\u0000OT\u000f\u0017ZBR@\u0014\u0002\u0011\u0010\u0017)aR@1X\u0017A", "[\u0001\u000bWWZ\b\u000f\u0003\u000fXY\r\u0002W\\\nP\t", "\u0011uX\u0002\u0017X\u0016USW^NjE\u0013P\\V\u0002pJ/\t\u0002O\u0000\u001dUX\b^JaM\u0011XW^X", "9f2ca1ce5ace48", 7403469575638361413L, "\ufdef\u391d\ua2e0\u6457\ufde9\u394b\ua2ee\u6452\ufdbc\u391b\ua2be\u6454\ufdea\u391b\ua2b9\u6451\ufdbf\u391b\ua2ed\u6405\ufdbb\u3948\ua2ea\u6401\ufdbc\u394e\ua2e1\u6457\ufdeb\u3947\ua2bc\u6454\ufdbd\u391c\ua2ed\u6453\ufdea\u391c\ua2be\u6450\ufdbd\u3947\ua2e0\u6457\ufdea\u3949\ua2e1\u6452\ufde7\u394c\ua2e0\u6403\ufdb8\u3948\ua2ba\u6450\ufde6\u3949\ua2ef\u6405\ufdeb\u391a\ua2bc\u6452", 994442718));
                    HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004CW\u001a\u000b\u0000\u0011\u001b-\u0011@\u00156f)v\f\u000b\u000b\u0007U\u0016_\nZ", "\u0016\u0000AdQ\u0004\u00011\\\b\u0000[\u0010\u0017", "M,\u001c`", "e8564cb185064", 5767348004763191110L, object2, 0x3773 & 0xFFFF9778);
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007OU\u001e\b\u0003\u0012\u0017.\u0012D\u0016fb*z\\\b\bVWG]\t^", "\u0015\u0003MfU\u0017\u0013\u0003J\u00126B\tCU\u0014MJ", "N*SUF\u0007I\nX\b\u0001\u001f5GB\u000fWT]*YUEUI\\X\b\u0001N5\u0016K\u000f]T]Ob", "fa94033bd28044529c", 3250397990553684612L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n\u000e\u001d\u0004\u001d\u0000\u0000\u000f\r\u0000\u0004\u0013\u0006\u000bK\u000b\u0010\u000e\u001cNRK@K-0\u000e\u001cg\u0004D\u0010", "\u0007]Z\u0007S\u0006TSRS\u0004]QPS\u0000[\u0002U", "M)\tR\u0013\u0004J\t\u0002\u000b\u0002J6\u0017\u0017\f\r\u0004^,\u0010\u007fSR\u0013\u0004L\t\u0004^\u0002\u00190\u0011K\n\u000b\u0002\b", "e0c3ec96792d45dfa5273af1", 2180495296993640051L, "\u6aa0\u3932\ua2f5\u6432\u6aa1\u392d\ua297\u6435\u6ab6\u393d\ua29d", -1113101596), (Object)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"S_\\H\u0002HUU]XU\u0002F\u0000\r\u001eY\u0016[IF\u0007C\u0015\u001e+b[I3QBB", "R\b\bRUS\u0001\u0006\u0000\u0006Q[\u0004VUU\t\u0004\u0000", "\u0018|[\u0007\u0015Q\u001f\\P^WLc\u0011\u0011Y_\u0002\u000by\u0018*[\u0007F\u0002\u001e\\Q\nW\u001fbDC\f^W]", "0d1fce10da3f4b47", 924623974574696272L, "\u7549\u394d\ua2ec\u6451", 858748285));
                    HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002@Y\u0018\r\u0006\u0017\u0018+\u0017B\u0013md/uW\r\r][LQ\fX", "\u0010\u0006BqX\u0010\u0017\u0002X\u0000\u0006p\fTZ\fAj\u0006\u0007QJ][\u0017E", "K9\u001fn", "c468688730044", 6326865197796567185L, object2, (0xB03 & 0x24D9) != 0);
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XSOS\u0017\\WF\u0017zFMB3k~z\t\\\\VQG[]W", "Q]W\\\\QF", "\u001a\u001bo", "21929f3bbd8b4c93937b8df", 2306158917879341293L, object2);
                    object = new BufferedReader(new InputStreamReader((InputStream)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[P\u0012\u0003L_TEJyE\u0016Al0}'V__\u0001\u0001\u0010\u000b^\f", "VT\u0010+\fADE7EC\u0007PT", "\u0019\u0018(\b\u0003GP\u001e\r^\u001e+_I\u0017E7MCT\u0005\u000f_", "11dbb9dc29334ecb964", 3560230639757178241L, object2)));
                    if (HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"^U\u0017Y\u001cZQ@O|@FD1`x\"\u000bZZU[DQ[\\", "SQ\u0015jWGD[\u000fGQq[\u0000W", "\u001c\u001d(", "4ea82d04a3fc4379bf34", 3136823056317459420L, object2) == (0xCA & 0xFFFF91C9) && HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYGXLTYVV\u0016k\u0016J\\\f_", "]IDX\u000eK", "\u0010t[X\u0014Y\u0017TPV_MwW\b]RA\u0003\u0011l", "8819b56341c74449aa367", 3139466872262879782L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TX\u000b\u001fSORR\n_RSA\u0006\\\u0019\u000e\u0010\\NOPJB\u0019z5\\NaV\u0016\u0015", "U\u000f_\u0005\u0004T\u0006\u0001W\u0001V\n\u0003P\u0004R^\u0002\u0007", "\u001f{\fPDV\u0018[\u0007YP\u001dd\u0017@^\b\u0004\f~\u0011}RPASI[VXPK5CJ\nYP\n", "76f12c8de09c45abad133", 6951241724331706603L, "\uf932\u392b\ua29b\u6423\uf924\u392d\ua28b", 1818491233), HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002\u0014RM\u000f\u0002\r\u0005M0\u0017\u0011^\r\u0004", "\u0017\u0011\u000b^", "KJ.Y\u0002\u0015\u0002L\u000e\u0002\r\u0004Ld\u0017\u0011\u000bY\u0004X", "ccb3c7a6250b4b28b4931", 5333866963698435111L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQ@S\u001aY_\u001etEVRUJQTd]QT\u0001@", "BUWVxY^U", "\u0018\u0019zXUFQ\u001fZQ^S\u001fk@B_VW\u000b", "026248da4dc849618410e4f9", 8381136775129398898L, object))) == false) {
                        try {
                            File file;
                            Object object3 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"YRNS\u0018]VG\u0016fa\u007f", "TVLbWG[", "\u001b\u001atXWER\u001cTR]Q\u001c`BAQ]T\b", "3f826373112a45cdab81138f", 8759773667518433944L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002\u0010\u0007\u001d\r\u0006\u0017H61\u007f", "\u0017\f34z", "KJ*\fR\u0015\u0002L\b\u0006\u0017\u001c6`zX", "c2ff3270a0e54d", 2289176307925319927L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004\u0010PO\u0016\u0000\u0006\u0013\u0017\f\u0015\u001c\u0017\"\n\u0002\\6\nACWT", "\u0002\u0000\u0012}\u000e\u0006\u0004\u0011\u000f\n\u000b", "ML*[\u0000\u0013\u0004J\b\u0000\u0011N0k-^", "ebf1a94be50e46", 3038824385195166178L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000e\u0005FY\u001a\u0017\u0001\u0007E\u0016\r@\u001d\u0019d\u0016_C\u0001\u0007\u0016Q\rV []\u0005\r]", "\u0003\u0001D{[\u0000\u00017_\u0011\u0016W\u0001", "LM|RU\u0012\u0005KC\u0001\u0007A\u0016^@\u001d\u001ft\u000b\u0000\u0007k\rM\u0016WU_", "d30847b2b569493b", 4456690743957161666L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"]VN\u0000\u001e[VY_\u0019t\\V\u0015C", "PRL1BXCR[C^_Y\"_ZY\u000fY", "\u001f\u001et\u000bQAV\u0018KRTEE\u000fDN\u00176EX\u0016\u0004\u0001\u0015^_VsX]V\nV\f", "708a0fbc2a43", 2216819547199966982L, HSkyWars.class)))));
                            if (HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SXN\u0007\u001cUXW_\u0017jFK\f\\^", "\\W\\\u0015ePMQ", "\u0011uR\u0007DX\u0016UYW^\u001dj\u0011@PV\u0002\u0002\u0010o", "938f2e58f08a4cd28", 5494871551528807086L, object3, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n\u000b\u001cP\u001d\u0000\u0000\n\r\u0000P\u0013P_K\u000eF\u000e\u001c\u0013S\u0016AKy5\u000e\u001cg\u0004E\u0015", "\u0007]_\u0006\u0007\u0006TSWS\u0004\tQ\u0006\u0007\u0000^TU", "M)\fSG\u0004J\t\u0007\u000b\u0002\u001e6AC\f\bR^,M~\u000eS\u0013PI\t\u0004^\u0002\u00185\u0011\u0016\\\u000b\u0002\t", "e0f215d7acea4376", 1563134951605080699L, "\u6c86\u3914\ua2b9\u6412", -1171755864)) != false && HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SXEY\u0018PV\u0017uPUS", "]\\_]B\\", "\u0011\u0010i", "9238699e722f4", 6651039786679936002L, file = new File((String)object3)) == false) {
                                HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"^U\u0010\u0000\u001a][\u001a ]XQ", "PQ\n\u0004@Q{Z#L]@", "\u001c\u001d0", "4cfa451d9999", 3957866247762838793L, file);
                            }
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        throw new RuntimeException((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TXXH\u0005ORRY_R\u0005A\\\n\u0019]J\\NG\u0007B\u0015\u0019,f\\NbV\u0014F", "U\u000f\fRRT\u0006\u0001\u0004\u0001V\\\u0003\nRR\rX\u0007", "\u001f{_\u0007\u0012V\u0018[TYPKdM\u0016^[^\f~\u0019*Z\u0007A\u0005\u001a[V[PIfCBPYP]", "755fd90f6b8c", 2079504503783356381L, "\u0abd\u391f\ua2b1\u640c\u0a9e\u391a\ua2f8\u6414\u0a94\u395e\ua2b4\u640f\u0a9a\u391a\ua2f8\u644f\u0adb\u393a\ua2b7\u6417\u0a95\u3912\ua2b7\u6401\u0a9f\u395e\ua2b1\u6414\u0adb\u391f\ua2bf\u6401\u0a92\u3910\ua2f8\u6406\u0a89\u3911\ua2b5\u6440\u0a93\u390a\ua2ac\u6410\u0a88\u3944\ua2f7\u644f\u0a9f\u3917\ua2aa\u6405\u0a98\u390a\ua2b4\u6405\u0a9a\u3915\ua2ab\u644e\u0a8f\u3911\ua2f7\u6412\u0a9e\u390d\ua2b7\u6415\u0a89\u391d\ua2bd\u6413\u0ad4\u394a\ua2eb\u6454\u0aca", 410782459));
                    }
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SXDS\u001bPV\u0017pL_S\\EP]`RX]\u0000@", "ZU]AP", "\u0011\u0010d", "902257e9e1724", 313559440722016441L, object);
                }
                catch (IOException iOException) {
                    if (!(iOException instanceof MalformedURLException)) break block15;
                    throw new RuntimeException((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"P\\\\L\u0007KVV][V\u0007ES\b\u001dYEXJE\u0003@\u0011\u001d.bXJnREB", "Q\u000b\bVPP\u0002\u0005\u0000\u0005R^\u0007\u0005PV\tW\u0003", "\u001b\u007f[\u0003\u0010R\u001c_P]TI`B\u0014Z_Q\bz\u001b.X\u0003E\u0007\u001e_RWT\u0018bG@_]TY", "391bf627c9e844", 4677349041459745242L, "\u5f8d\u3911\ua2bc\u6409\u5fa6\u3917\ua2bd\u6404\u5fe0\u3914\ua2b9\u6412", 1454202816));
                }
            }
            try {
                object2 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZQGU\u001a\\Q^V\u001ecMCGQ]", "WUEdF_@UCDI", "\u0018|[UBQ\u001f\\P^W\u001bcGFY_T\u000b\u0019z^WBQ\u001b]Q^\u0004\u001f5EB_]W\u000b", "0c14436faf1b4a419627b8", 1013789574684633473L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0000\fZ\u0018\u0004\u001b\u0006\u0006[\u000b\u0006\u0004\u0015V\u000bM_@\b\u001aFWCEM-d\b\u001a4\u0002DD", "\u0001[\u000e\u0002S\u0000RU\u0006U\u0002]W\u0000S\u0006\u000fRS", "K/]W\u0013\u0002L\u000fV\r\u0004J0G\u0017\nYTX*\u0018z[W\u0015\u0004\u0018\u000f\u0002\r\u0004\u0019d\u0017CZ\r\u0004\r", "cc76e316aba84c408ac799f", 5754966512073416402L, "\u9c53\u3949\ua2bc\u6459\u9c54\u394d\ua2ba\u6402\u9c4d\u391b\ua2be\u6402\u9c53\u3953\ua2ec\u6458\u9c50\u3949\ua2f5\u6458\u9c51\u391b\ua2e8\u644d\u9c05\u391a\ua2ef\u6454\u9c55\u391a\ua2ed\u6404\u9c55\u394e\ua2ef\u6405", -346973088));
                if (object2 != null) {
                    if (HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000e\u0005\u0013SH\b\u0005\n\u0002J7\u0012\u0016\\\b\u0003", "\u0001\u0015\u0010S\n\u0017", "L(\u000fS\u0010\u0005K\b\u0004\n\u0003I+W\f\u0001\u0006A_M9", "dfe2f5c72829454faa", 701871933422144016L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZV\u000f\u001b\u0003A\\\\\u000eQ\\\u0003OV\f\u0017\n@R@BTGF\u0017*1R@cXG\u0011", "[\u0001[\u0001TZ\b\u000fS\u000fXZ\r\u0000T\\ZR\t", "\u0011u\bT\u0014X\u0016U\u0003W^MjG\u0010P\fT\u0002p\u001cy_TO\u0003MUXZ^\u001a1MGZW^\u000e", "94b5b355965e", 6217574250210540755L, "\u3e5e\u394f\ua2ea\u6453\u3e55", -311214489)) == false) {
                        throw new RuntimeException((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TX]\u0019YORR\\_RYA\u0000V\u0019X\u0016\\N\u0011V\u0014D\u0019pc\\NdV@C", "U\u000f\t\u0003\u000eT\u0006\u0001\u0001\u0001V\u0000\u0003V\u000eR\b\u0004\u0007", "\u001f{ZVNV\u0018[QYP\u0017d\u0011J^^\u0002\f~O{\fVAY\u001f[V]P\u001dcC\u0014\fYP\f", "73078ef250ca47678d4ec58", 8878721722200839253L, "\u58ab\u3910\ua2bb\u6412\u5897\u390e\ua2ac\u6409\u5881\u3910\ua2f8\u640b\u588b\u3907\ua2f8\u640d\u5887\u390d\ua2b5\u6401\u589a\u391d\ua2b0\u644e\u58ce\u393a\ua2b7\u6417\u5880\u3912\ua2b7\u6401\u588a\u395e\ua2b1\u6414\u58ce\u391f\ua2bf\u6401\u5887\u3910\ua2f8\u6406\u589c\u3911\ua2b5\u6440\u5886\u390a\ua2ac\u6410\u589d\u3944\ua2f7\u644f\u588a\u3917\ua2aa\u6405\u588d\u390a\ua2b4\u6405\u588f\u3915\ua2ab\u644e\u589a\u3911\ua2f7\u6412\u588b\u390d\ua2b7\u6415\u589c\u391d\ua2bd\u6413\u58c1\u394a\ua2eb\u6454\u58df", -814393106));
                    }
                } else {
                    HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\\W\u0014\u0007OZWX\u0005\u0018e\u0018E@\u0004[", "ES\u00166\u0013YFS\u0010BO", "\u001ez\b\u0007\u0017W\u0019Z\u0003XQNe@\u0013_\fS\rzS\u0007O\u0007\u0019\r\u0003XQ\u001de\u0012\u0010_WS\r\u001f*\fWDW\u001d\u000eWXS\u0019aBD\u000fZQ\r", "62bfa49fee77405", 319528316859103031L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[U\u001e\u0003LQQT\\Q\u0003B\u0000\f\u001aP\u0016_M\u0016Q\u0013C\u001a*k_M1U\u0016K", "V\f\u0001\u0004TW\u0005\u0002\t\u0002UZ\u0000VTQ\u0000\u0004\u0004", "\u001cxRQ\u0014U\u001bXYZSMg\u0011\u0010]V\u0002\u000f}H|\u000bQB\u0003\u0017XU\bSKk@\u0013\fZS\u000b", "4f80bead3c6648a", 8256943397480226707L, "\u07f3\u3949\ua2bc\u6459\u07f4\u394d\ua2ba\u6402\u07ed\u391b\ua2be\u6402\u07f3\u3953\ua2ec\u6458\u07f0\u3949\ua2f5\u6458\u07f1\u391b\ua2e8\u644d\u07a5\u391a\ua2ef\u6454\u07f5\u391a\ua2ed\u6404\u07f5\u394e\ua2ef\u6405", -648280128), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TXXOQORRY_RQAW^\u0019]A\\N\u0014\u0000\u0011\u0012\u0019xf\\N`VGF", "U\u000f\fU\u0006T\u0006\u0001\u0004\u0001V\b\u0003\u0001\u0006R\rS\u0007", "\u001f{_\u0000FV\u0018[TYP\u001fdFB^[U\f~J-\t\u0000AQ\u001a[VYP\u001afC\u0011[YPZ", "775a02c5136e", 5759815689101306315L, "\u034a\u394f\ua2ea\u6453\u0341", -1552350349));
                }
            }
            catch (Exception exception) {
                if (exception instanceof SecurityException) {
                    return;
                }
                if (!(exception instanceof RuntimeException)) break block16;
                try {
                    File file;
                    object = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"]VF\u0007\u0017YRC\u001ebep", "PRD6XC_", "\u001f\u001e|\fXAV\u0018\\VY^\u0018jMEYWP\f", "7a0f997b47fb4", 8789730828595309025L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007NY\u001c\b\u0003\u0012\u001634~", "\u0012\tmj{", "NOtRS\u0010\u0007IV\u0003\u0012\u001d3a{]", "ff8823fbb1144f9d86", 330213213367674057L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"]V\u0013T\u0017DRT\u0010E^MN\u0016zX\u0001]dX\u0013G\u0005P", "PR\u0011yVTVC\fXY", "\u001f\u001e)_XAV\u0018\u000bRC\u0016bju\f", "76e598f906af4", 5600651897178238243L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"RYERHK][FJQ\u0012A\u001d6J\\G][GZ\\]|\t^YQ\b", "_]Gp\t\\]k\\MJ\u0005]", "\u0010\u0011\u007fY\u0007NY\u0017@][\u0013JZ\u0012A\u001cpW\\V`\\FJ\u0005V\u0003", "8f33f33f82464992852e", 6425187172016933783L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"^U\u0013Q\u001cXUZ\u0002\u001aw^U\u0017A", "SQ\u0011`@[@Q\u0006@]]Z ]Y\u0004\rZ", "\u001c\u001d)ZSBU\u001b\u0016QWGF\rFMJ4F[\u0015U\u0002D]]\u000bp[ZU\b\u000b\u000f", "47e02daa87044cb4b6d042dc", 2321755191989397165L, HSkyWars.class)))));
                    if (HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SXOP\u001dUXW^\u0017jGKZ]^", "\\W]BdPMQ", "\u0011uSPEX\u0016UXW^\u001cjGAPWT\u0002\u0010i", "9891333b458447", 1218197111678883038L, object, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"R^T\u001c\u0005ITTUYT\u0005GQ\n\u001fQGZHBSGA\u001f,jZH3PJJ", "S\t\u0000\u0006RR\u0000\u0007\b\u0007P\\\u0005\u0007RT\u0001U\u0001", "\u0019}SS\u0012P\u001e]X_VKb@\u0016XWS\nx\u001c~_SG\u0005\u0016]P\nV\u0017jEG]_V\t", "1d92d4582e5843", 2677155336505705318L, "\u69cb\u3914\ua2b9\u6412", 587164133)) != false && HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"YR\u0012P\u001bZ\\\u001d\"Z_P", "WV\bTAV", "\u001b\u001a>", "33d155dd736f46a09", 4184612773124011761L, file = new File((String)object)) == false) {
                        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\WEUL_Y\u0018u_Z\u0007", "RS_Q\u0016SyXvN_\u0016", "\u001e\u001fe", "6134b59c317c4f", 2899708308413728309L, file);
                    }
                }
                catch (Exception exception2) {
                    // empty catch block
                }
                throw new RuntimeException((String)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SX\u0013Y\u001eUXW\u0002\u0017|HZP@M\fZW", "^\\\u0011uUJJX\u0002\\", "\u0011\u0010)RQOX\u0016\tXWW\u0016fDK\f[^\u0002", "93e8055a237e40eabd", 2910852430366375687L, exception));
            }
        }
    }

    public RewardManager getRewardManager() {
        return this.rewardManager;
    }

    public HConfiguration getKilleffects() {
        return this.killeffects;
    }

    public HSkyWars() {
        this.placeholderapi = lIIIIlIlIl[0];
        this.isLoader = lIIIIlIlIl[0];
        this.globalParty = lIIIIlIlIl[0];
        this.decimalFormat = new DecimalFormat(llllIIIII[lIIIIlIlIl[0]]);
    }

    private static String lIlllIlllll(String string, String string2) {
        string = new String(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8)), StandardCharsets.UTF_8);
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = string2.toCharArray();
        int n = lIIIIlIlIl[0];
        char[] cArray2 = string.toCharArray();
        int n2 = cArray2.length;
        int n3 = lIIIIlIlIl[0];
        while (HSkyWars.llIIlllIIIl(n3, n2)) {
            char c = cArray2[n3];
            stringBuilder.append((char)(c ^ cArray[n % cArray.length]));
            "".length();
            ++n;
            ++n3;
            "".length();
            if (-" ".length() < ((0xFE ^ 0x9F ^ (0xB0 ^ 0x8B)) & (5 ^ 0x5B ^ (0xC6 ^ 0xC2) ^ -" ".length()))) continue;
            return null;
        }
        return String.valueOf(stringBuilder);
    }

    public PartyAPI getPartyAPI() {
        return this.partyAPI;
    }

    public String text(String string) {
        return ChatColor.translateAlternateColorCodes((char)lIIIIlIlIl[39], (String)string);
    }

    public HConfiguration getMessagesEn() {
        return this.messagesEn;
    }

    static {
        HSkyWars.llIIllIlIll();
        HSkyWars.llIIIlllIlI();
    }

    public HConfiguration getRanks() {
        return this.ranks;
    }

    public Economy getEconomy() {
        return this.economy;
    }

    public MenuManager getMenuManager() {
        return this.menuManager;
    }

    public HologramManager getHologramManager() {
        return this.hologramManager;
    }

    public HConfiguration getBalloons() {
        return this.balloons;
    }

    private static void llIIIlllIlI() {
        llllIIIII = new String[lIIIIlIlIl[157]];
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[0]] = HSkyWars.lIlllIlllII("erZsnwM3KgU=", "NMfxr");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[2]] = HSkyWars.lIlllIlllII("1sobwY9N6z8YAhEmd7ZhJRp6hizMWreQ1mfGvEzJCRQSOPJUT+ujYA==", "ugxLT");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[3]] = HSkyWars.lIlllIlllII("e+YbFVaFrdM=", "DjTsz");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[4]] = HSkyWars.lIlllIlllll("w6wOJRcoMjoMNjBxTT4rMTkUTTArIh5NMiY5HgQrLWsCC2Q6JBgfZDMnGAotLWsEHmQtJBlNNiYoAgApJiUJCCBi", "KmmDC");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[5]] = HSkyWars.lIllllIIIII("IfzYlmPOaL4=", "UrgSI");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[6]] = HSkyWars.lIlllIlllII("4dAvWDvqWCaQzod7a8AdxA==", "KrxVt");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[7]] = HSkyWars.lIlllIlllII("TepRccPVudi+zv35K9y42g==", "DPGdC");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[8]] = HSkyWars.lIlllIlllll("AA0xPAZNFTs1", "clVYu");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[9]] = HSkyWars.lIllllIIIII("k3NEGH1Hmc83aX6J/OlTTg==", "hZYSd");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[10]] = HSkyWars.lIllllIIIII("eGndscs1Kib6LqAn9LbQ3w==", "iejzJ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[11]] = HSkyWars.lIlllIlllll("PBMxOjc2EzEWMz9YOyQ6", "QvBIV");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[12]] = HSkyWars.lIlllIlllll("IhcKKjRlGgIr", "KcoGG");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[13]] = HSkyWars.lIlllIlllII("iR3UYDEYoRpiDhO2zBoZqw==", "QWNzl");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[14]] = HSkyWars.lIlllIlllII("FAEzFoivVhtCXUEeMuBWEQ==", "XHtYV");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[15]] = HSkyWars.lIlllIlllII("6aSmk/q6sJZElHrVDmqNfQ==", "NMwtM");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[16]] = HSkyWars.lIllllIIIII("WsuqAY8lj7dTzOTaw3L4lA==", "kNWSr");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[17]] = HSkyWars.lIlllIlllll("ABgXCCkHRA8MKQ==", "tjvaE");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[18]] = HSkyWars.lIlllIlllll("OC8dIRw8Mx8pHH0/HCE=", "SFqMo");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[19]] = HSkyWars.lIlllIlllII("ijPWQ8uQ2GmkxeznzrlroQ==", "VUEov");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[20]] = HSkyWars.lIlllIlllII("c3YiPeEqjQK13lGiMV7zSw==", "NINLs");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[21]] = HSkyWars.lIlllIlllII("rMoToDkZ9eM=", "bSENG");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[22]] = HSkyWars.lIlllIlllll("f0MqJRIdLyErAW4=", "ScnjE");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[23]] = HSkyWars.lIllllIIIII("baUkZ91ZHjyzTYYMyMHYyw==", "obuNC");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[24]] = HSkyWars.lIllllIIIII("zixoahWiW1k=", "VRSxs");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[25]] = HSkyWars.lIllllIIIII("QzAL0u0QNZQ47LIfJV3zN1ScfpLXTD0oMFjrRBlLTs8M9Kf8n6ePdEhPr3tMJnSK9XPa59pRbTY=", "tgGmD");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[26]] = HSkyWars.lIlllIlllll("w48RIB4bESUJPwNSUhghFQkBDW0TABcLJlARHR0/UAwTHCwSCQENbRMHHAYoExwbByNe", "hrhMp");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[27]] = HSkyWars.lIlllIlllll("", "PXsfJ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[28]] = HSkyWars.lIlllIlllll("", "ZajhV");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[29]] = HSkyWars.lIllllIIIII("Z+CnyQi1TuUl8u1rcewpLaUbGNepmi7LfXQTtY9l07Hcu0eExoV1lrAPLShhLz/9DE27NzQGZzY=", "YGzjx");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[30]] = HSkyWars.lIlllIlllll("w7UOOCkSKzoRCApoTQAWHDMeFVoaOggTEVkrAgUIWTYMBBsbMx4VWho9Ax4fGiYEHxRX", "Rmpzy");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[31]] = HSkyWars.lIlllIlllll("", "AuTWH");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[32]] = HSkyWars.lIlllIlllll("IRcGFBliGwUBFDgLKggMPx8Z", "Lnueu");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[33]] = HSkyWars.lIlllIlllll("PHoHYRM4eA==", "jKXYL");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[34]] = HSkyWars.lIllllIIIII("49B3kHvxyaZVmXa5D8z0CPY7euEm4TwxP44YUpM8kiFr5jeEvV3M/sTpErD+GRrQ3bUVCA3bC7bLSglQiUPpLIxiNTtnLoajd1/3vlcAwAVG3coI6wqtHiUh1IJvtwHZN18b3Xdk+mFiizZnCrf3BiwoN4WaVydInDL3nHaFNc/VdyOHaqyEE0UXwuQcPxQtCnKe2DRfatQ=", "NDjTx");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[35]] = HSkyWars.lIlllIlllll("", "FVZZi");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[36]] = HSkyWars.lIlllIlllII("OezSosfQQJI=", "AzVuc");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[37]] = HSkyWars.lIlllIlllll("JwUPCQ==", "Mjfgs");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[38]] = HSkyWars.lIlllIlllll("GQ0TFRE=", "uhrct");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[39]] = HSkyWars.lIlllIlllll("ByYBHw==", "kGoxF");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[40]] = HSkyWars.lIllllIIIII("g3RIDiRvstc=", "zJSuo");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[41]] = HSkyWars.lIllllIIIII("Uxet+TVEkI0=", "KGdjx");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[42]] = HSkyWars.lIlllIlllII("eA145qQjTm4=", "Ronsq");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[43]] = HSkyWars.lIlllIlllll("AwQNATERAA0=", "pthbE");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[44]] = HSkyWars.lIllllIIIII("1wZCg3DAqys=", "KoqyB");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[45]] = HSkyWars.lIlllIlllII("J7/4Pq7sMZU=", "QCULK");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[46]] = HSkyWars.lIlllIlllII("7gMb7s6gsGY=", "RmWuZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[1]] = HSkyWars.lIllllIIIII("JTEPPoLrXkng0Z6QaU0znEHv+tIuJg2/", "zFjyH");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[47]] = HSkyWars.lIlllIlllll("DhsYARlNBwURFw8HDw==", "cbkpu");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[48]] = HSkyWars.lIllllIIIII("rdYmb7Qgcks=", "YQawm");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[49]] = HSkyWars.lIlllIlllll("PyQHIzIp", "luKjf");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[50]] = HSkyWars.lIllllIIIII("tWcBz2aP5jrgftrK2vKcXjD3iWLi4JeGtv0LHvZNI7I=", "tFOzX");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[51]] = HSkyWars.lIlllIlllll("", "iMihk");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[52]] = HSkyWars.lIlllIlllll("w5BDOREADiIQMBhNVcOWJD8fEFEyBwISGCxLBAEQMB8SEVEhBAUHFCEfGwxdYh0SBwIrBBlV", "wuqBk");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[53]] = HSkyWars.lIllllIIIII("ejkxnClAcCy9tp63y7bg6ZXoSUIGd+lV8RYKlA49ige+/Bd5igL4thqy/cdzPGuEFtUMT7qybnzVaeZH4W7XbLpusiMLCRV6", "vnAlw");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[54]] = HSkyWars.lIllllIIIII("AqbeMar2IkE=", "SAEuH");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[55]] = HSkyWars.lIlllIlllll("", "pOPwj");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[56]] = HSkyWars.lIlllIlllII("3uXt0lCLlcwp7Sz0KKE+2RNd0PdM9Q0AN4uBwRxtWrZbvgn3ZB3y5u1Sz4g8hxbDeCYjSJUHwhU=", "Tmfcf");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[57]] = HSkyWars.lIlllIlllll("Y3ZKPR4zNAY2ECB6Ay1RKjUdeA==", "DZjYq");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[58]] = HSkyWars.lIllllIIIII("Vz01MjebHFU=", "sslIo");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[59]] = HSkyWars.lIlllIlllll("IAoOAggYCQMFCAInPyg=", "pfoam");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[61]] = HSkyWars.lIlllIlllll("Ay0KJCQENQsnJA==", "aXdCA");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[62]] = HSkyWars.lIlllIlllll("NSQ7HgMoJjxEAS8iJDUZIzM5Dxg=", "FAOjj");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[63]] = HSkyWars.lIlllIlllII("4qugYtEubC4=", "WyqBS");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[64]] = HSkyWars.lIlllIlllII("iiAGDZvoe54=", "PCmxB");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[65]] = HSkyWars.lIllllIIIII("z5JqBK90xRSo/gBsNEe9PAWqhq2jNKYR", "tLZRh");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[66]] = HSkyWars.lIlllIlllII("PaKqJ1qyRb3rI21koDY/0iemmogBABWf", "VaJkP");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[67]] = HSkyWars.lIlllIlllll("DSkLDyUNJQcHJQkgCxsfHQ==", "yLjbz");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[68]] = HSkyWars.lIllllIIIII("Oc510uK9GDw=", "oxrzN");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[69]] = HSkyWars.lIlllIlllII("ZdbVlBN2GMA=", "hpzsD");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[70]] = HSkyWars.lIlllIlllll("Ii0WHDguMAgaLw==", "GUfyJ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[71]] = HSkyWars.lIlllIlllII("BH/BA/6A4xk=", "MwfXW");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[72]] = HSkyWars.lIllllIIIII("sBRn+2y2F9M=", "SwRdD");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[73]] = HSkyWars.lIlllIlllll("CDk8FgkJ", "lVIte");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[74]] = HSkyWars.lIllllIIIII("NNFtb6NhvEU=", "oQxNj");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[75]] = HSkyWars.lIlllIlllll("ag==", "TAZgk");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[76]] = HSkyWars.lIlllIlllll("djobAF4=", "JRhws");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[77]] = HSkyWars.lIlllIlllll("Sg==", "tJZaq");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[78]] = HSkyWars.lIllllIIIII("4j8OljgaF1RT4Stxpy03vA==", "OHnRI");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[79]] = HSkyWars.lIlllIlllll("RB8BDlcMEhMUExxJ", "xwryz");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[80]] = HSkyWars.lIllllIIIII("yX+LEQwG7qk=", "FSTNZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[81]] = HSkyWars.lIllllIIIII("msPwSq88gC/44aO9KbsEyLWZciK7gmAR", "twiEN");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[82]] = HSkyWars.lIllllIIIII("NICMFXMoeWA=", "NwUEF");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[83]] = HSkyWars.lIlllIlllII("4OxjJWbCCvRE+ggoQcxJfQ==", "ZocmS");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[84]] = HSkyWars.lIllllIIIII("LwQMe60/94MYKevgYbFXDA==", "nEBHc");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[85]] = HSkyWars.lIlllIlllll("SzE3ICYQOCkyJho2IDImAyA0Mkc=", "wYDWy");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[86]] = HSkyWars.lIllllIIIII("KZ1jEBJIE+Js73Dnmwo6opvk+9gD/s6i", "QQHga");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[87]] = HSkyWars.lIlllIlllII("EbmXGUtx8ihdgbaWOSYPnQ==", "yzuPG");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[88]] = HSkyWars.lIllllIIIII("Qk1Fg5zjU+1kKKGh4TFrDw==", "WCnWb");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[89]] = HSkyWars.lIlllIlllll("bwcnIV00DjkzLz4OLCYcMhYxJANt", "SoTVp");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[90]] = HSkyWars.lIlllIlllII("uzM5zLkZRFOqQ+3XJ/NNb6sNR10bPgIQ", "UuzpJ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[91]] = HSkyWars.lIlllIlllII("Cb5uMDCJZAbVZu0mCp08KuIZvEVicHZN", "FyLwG");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[92]] = HSkyWars.lIllllIIIII("7st7XV3bUwj3RP6qhoIrbA==", "innvn");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[93]] = HSkyWars.lIlllIlllII("ybaUqZ7l2UXps5yr8FmOgw==", "edMae");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[94]] = HSkyWars.lIllllIIIII("RyLOUnSXJkrW/F8UT2edrA==", "BZfLV");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[95]] = HSkyWars.lIlllIlllll("VCEsGAEAMCoPBjczOAYOBz43GVw=", "hQYjb");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[96]] = HSkyWars.lIllllIIIII("QOqI2DEVvxR6d8JftPBc3zuiuEeDGSWk", "jyjzS");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[97]] = HSkyWars.lIlllIlllII("SJbGfVPG7rv0WXK5OoHDm0ld5MTg2/Im", "ToJac");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[98]] = HSkyWars.lIllllIIIII("wHIrgTJ83Ao=", "pdyjJ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[99]] = HSkyWars.lIlllIlllII("2qvVuo9kTjM4DVACWsKggQ==", "NTbMW");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[100]] = HSkyWars.lIlllIlllII("a0Bg59z8PhtZxDIO263DCUvyZcb/K4vR", "LsYmc");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[101]] = HSkyWars.lIllllIIIII("g+DUiIMP/+onLTjsTVlZ3eRYuEPri8/e", "QbBaZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[102]] = HSkyWars.lIlllIlllll("SCYsKwkRKyMiBgA+GiUEBnM=", "tMEGe");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[103]] = HSkyWars.lIlllIlllll("UQ8ZKigIAhgHMQQAAD08CwkPLGQ=", "mllXZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[104]] = HSkyWars.lIlllIlllll("IwcaNw==", "MhtRb");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[105]] = HSkyWars.lIlllIlllII("NCXksUMQfyIOICtYFYrdmG2+OMQl7bpD", "CrtaD");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[106]] = HSkyWars.lIlllIlllll("WToVDBIJEQkXBgsqCUY=", "eNzxs");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[107]] = HSkyWars.lIlllIlllII("zkX6mOQi4u4B8YhBImxs+w==", "zkoks");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[108]] = HSkyWars.lIlllIlllll("TCA+AScVLT8sJh82JRdr", "pCKsU");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[109]] = HSkyWars.lIlllIlllII("udtJFiCNCsc=", "FFHfe");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[110]] = HSkyWars.lIlllIlllII("hRB98Mp+Xe6SuQ4lamUYlWGP6sL6xryF", "RGuEq");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[111]] = HSkyWars.lIlllIlllII("gL5zHEYXK5k/GoxANgiHKw==", "MshJN");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[112]] = HSkyWars.lIlllIlllII("VYICYNORKeDNSPcTSp6vTw==", "eTPpM");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[113]] = HSkyWars.lIlllIlllll("aCAnEDMxLSY9MTExOVw=", "TCRbA");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[114]] = HSkyWars.lIllllIIIII("b7fqYhZqiv4=", "ZDJGs");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[115]] = HSkyWars.lIllllIIIII("MYTXD8N6BEVJcNwcNE0dcznkVgjv2oiC", "awAAZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[116]] = HSkyWars.lIlllIlllll("RgIgFy8WKTsCOxQCPF0=", "zvOcN");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[117]] = HSkyWars.lIlllIlllII("2WExX56Jk0k+SQz3vsnNMA==", "emnew");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[118]] = HSkyWars.lIllllIIIII("gc2Y8a3/YsBfjn3paoT6AA==", "pXmPu");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[119]] = HSkyWars.lIlllIlllll("FiQNHA==", "xKcyE");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[120]] = HSkyWars.lIlllIlllII("fMldTxN5C01X5xR9tMHxRA18k9vM0Ou1", "oNIKR");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[121]] = HSkyWars.lIlllIlllll("ZiUlNzs2Dj4xOzM9OX0=", "ZQJCZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[122]] = HSkyWars.lIlllIlllII("psypWSZw5t+nCVsuHLB0zA==", "FMZBq");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[123]] = HSkyWars.lIlllIlllll("XQIjFDQEDyI5MhMAPwp4", "aaVfF");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[124]] = HSkyWars.lIllllIIIII("XYquaqbSwXc=", "uBWcu");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[125]] = HSkyWars.lIllllIIIII("eccFsTheaEeqiIGntuVmzTbT4HbtPaZT", "QzIzw");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[126]] = HSkyWars.lIllllIIIII("LlEVWqgQ4ZvbGirNRFD4tCITHKtGCeni", "Mwjif");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[127]] = HSkyWars.lIlllIlllll("XhgoHj8ECSQTLhEwIxEoXA==", "boApZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[128]] = HSkyWars.lIlllIlllII("2XoOL4Esd3HwsQF9GLv+ILaeXOYmXcPL", "DnhzB");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[129]] = HSkyWars.lIllllIIIII("FQIir4ssRi7YyKHXSdmUWyD2kWUkmxjy", "dUAUl");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[130]] = HSkyWars.lIlllIlllII("RsvUpdHuiQXFSIjBI/SfUfAvS9KNOPOI", "joJBI");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[131]] = HSkyWars.lIlllIlllII("JTp4qUCO0xv0DqfqFD4XSbHJUGgMzGRl", "mZqXv");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[132]] = HSkyWars.lIlllIlllII("+YtRFbRxhoyuLPRQrwfB+PpE5Sv8u2u9LlX+3/uw8yM=", "IBPRP");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[133]] = HSkyWars.lIlllIlllII("tyAE0EylKxFjpc9fputKfl0l8xyBct4U", "ruCBm");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[134]] = HSkyWars.lIllllIIIII("Rvcite3QR4VNEnqKhd2gA0DlY5X7x01Atr4NwG1eI0Y=", "AZGDD");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[135]] = HSkyWars.lIlllIlllII("VBh48auPXBVyfvhSzsH5/4D5Snp4Nq9W", "edttd");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[136]] = HSkyWars.lIlllIlllII("P0jWP6L3SYbEF8S7N5UNU1/3J2jiCctK", "SEVvH");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[137]] = HSkyWars.lIlllIlllll("", "rSTAP");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[138]] = HSkyWars.lIlllIlllll("DQwmBg==", "cyJjf");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[139]] = HSkyWars.lIllllIIIII("juyFaHuTUvJ/9B4lM7TT+hKJ+zTru2b0HZ77WNdPy20=", "kTiNf");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[140]] = HSkyWars.lIlllIlllll("XSU3HmcEISs2JAQoIDYkBDUwNjgAIy9X", "aMDiJ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[141]] = HSkyWars.lIlllIlllII("6uewe7+q/gWH/h6Dkvw0Gg==", "AcMXZ");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[142]] = HSkyWars.lIllllIIIII("GeiBvOeXjO/PD/PPWjFFVA==", "eiinA");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[143]] = HSkyWars.lIllllIIIII("cHNS0FDeZfn5qfhlByVtV7uUFHjXfWkx", "ocdwf");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[144]] = HSkyWars.lIllllIIIII("/9JSvUKXJ0s=", "nrRfj");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[145]] = HSkyWars.lIlllIlllll("JioKLichT3dLIicgC0sE", "uoFkd");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[146]] = HSkyWars.lIllllIIIII("gpb2gfFJBPE=", "PbDic");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[147]] = HSkyWars.lIlllIlllII("HL5tjtgMmPM=", "IRpIV");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[148]] = HSkyWars.lIllllIIIII("dEeADAxnrto=", "wlbAW");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[149]] = HSkyWars.lIlllIlllll("KgowBDo3CDdeODAMLy8gPB0yFSE=", "YoDpS");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[150]] = HSkyWars.lIlllIlllII("buCe5nyDA2U=", "OonvG");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[151]] = HSkyWars.lIlllIlllll("PyEFBTcO", "wqdwC");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[152]] = HSkyWars.lIlllIlllll("LSUVNh5FHRU3Sg0aGy8PAVQ=", "eutDj");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[153]] = HSkyWars.lIlllIlllll("LhcRDT8=", "xvdaK");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[154]] = HSkyWars.lIlllIlllII("ILM4/rDd3ql5TR9UML1epxeZlIGO9PKI", "VZfGd");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[155]] = HSkyWars.lIlllIlllII("ikdX6vw1w20pxwK3Emd/8Q==", "tBVLc");
        HSkyWars.llllIIIII[HSkyWars.lIIIIlIlIl[156]] = HSkyWars.lIllllIIIII("26hsyWocDNWakilF7xvHWA==", "sxfdT");
    }

    public BalloonManager getBalloonManager() {
        return this.balloonManager;
    }

    public NametagAPI getNametagAPI() {
        return this.nametagAPI;
    }

    public TopManager getTopManager() {
        return this.topManager;
    }

    private static String lIlllIlllII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), "Blowfish");
            Cipher cipher = Cipher.getInstance("Blowfish");
            cipher.init(lIIIIlIlIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public static void 5296477204af453() throws RuntimeException {
        Object object;
        Object object2;
        int n;
        block9: {
            n = 0x639D & 0x1821;
            try {
                object2 = (HttpURLConnection)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"YRE\u0007O]VG\u001dfa-", "\\CV\b\"\\]]VPG\b\\[", "\u001b\u001a\u007f\f\u0000ER\u001c]VGNfg-p\\[]VT\u0012^\t]Z", "333fa5723abc4e83af7870", 7554866835109262574L, new URL((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TX[\u001cUORRZ_RUAQZ\u0019^G\\N\u0011S\u0014A\u0019|e\\NnV@E", "U\u000f\u000f\u0006\u0002T\u0006\u0001\u0007\u0001V\f\u0003\u0007\u0002R\u000eU\u0007", "\u001f{\\SBV\u0018[WYP\u001bd@F^XS\f~O~\fSAU\u0019[VWP\u001deC\u0014]YP\t", "796244f2eeb0446985cddc0c", 413109650145767816L, "\u88fa\u390a\ua2ac\u6410\u88e1\u3944\ua2f7\u644f\u88f3\u390e\ua2b1\u644e\u88f6\u3917\ua2aa\u6405\u88f1\u390a\ua2b4\u6405\u88f3\u3915\ua2ab\u644e\u88e6\u3911\ua2f7\u6416\u88fb\u390e\ua2f7\u640d\u88f7\u3913\ua2ba\u6405\u88e0\u390d\ua2b0\u6409\u88e2\u3950\ua2a8\u6408\u88e2\u3941\ua2ad\u6413\u88f7\u390c\ua287\u6409\u88f6\u3943\ua2e1\u6451\u88a0\u394d\ua2ea", 690456722)));
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000f\u0004CX\u001a\u000b\u0000\u0011\u001b-\u0011@\u0015mf)vW\u000b\u000b\\ZMP\nZ", "\u0016\u0000AkQ\u0014\u0010\u0000F\u00115F\nHQ\u0017AA", "M)_XB\u0004J\tT\u000b\u0002\u001b6LF\f[_^)SXOXJXT\u000b\u0002\u001c6LG\fW_^Lo", "e3594898e5cb", 7274708019673887838L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[U\u001cVLQQT\\QVBPY\u001aPF_M@SEA\u001a\u007fk_MnU\u0017K", "V\f\u0001\u0006\u0001W\u0005\u0002\t\u0002U\u000f\u0000\u0006\u0001Q\u0000T\u0004", "\u001cxRSAU\u001bXYZS\u0018gAE]VR\u000f}\u001e~]SBV\u0017XUWSJk@E\\ZS\t", "4982757ef8a34d", 8608682124754010168L, "\ue175\u390d\ua2bd\u6412\ue10d\u393f\ua2bf\u6405\ue14e\u390a", -1324359392), (Object)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYCT\u0019TYVR\u0016kCJYY_wEQT\\PJ", "LWfAEQV_", "\u0010\u0011y_VNY\u0017YYVP\u0017cCJ\\^_\u0003", "895570836ba5480f8fdc5", 470931108332005285L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\f\u0007\u0017W\u001e\n\u0007\b\u0006H5D\u0014\n^\u0001#\u0016\u000f\nVS@", "\u0007\u0016\u0011S^\u0002", "N*\u000bWF\u0007I\n\u0000\b\u0001\u001f5\u0017B\u000f\u000f\u0004]O~\\S@\u0007\u001f\r\u0007\bQI7\u0015\u0014[\r\u0001$C_\nR\u0003DZ", "f6a60c2d8afc", 691557335265770147L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SXNU\u001cUXW_\u0017jFK\n\\^z\u0016PU\u0001Q\u0017", "XIHQ\\]", "\u0011uRUDX\u0016UYW^\u001dj\u0017@PV\u0004\u0002\u0010)^\u0004BX\u001dTXWR\u0016cLK\f\r^{A]UQ\\G\u0003", "95842ce0aae14f19", 9142230158761316674L, new StringBuilder((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"_TFW\u001dYT[W\u001bfGGY]R", "CT\\CVzS", "\u001dyZWET\u001aYQ[R\u001czRYPSD\u000e\u001cx\\U@T\u001c\\T[_\u001aeDG]^R\u000e", "5806304616114", 596896585411054608L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[PEY\u001a]P_T\u001fbMB\u0012Q\\", "VTGhF^ATAEH", "\u0019}YYBP\u001e]R_V\u001bb\u0012FX]\u0001\n\u0018-R\u0000NP\u001b_P_\u0005\u001e6GC\b\bV\n", "1b384fae578247", 8937461720331455864L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0000\fU\u001cU\u001b\u0006\u0006T\u000b\u0006U\u0015\u0006ZMP\u0010\b\u001a\u0012S\u0017AM|k\b\u001af\u0002DK", "\u0001[\u0001\u0006\u0002\u0000RU\tU\u0002\fWP\u0002\u0006\u0000\u0002S", "K/RSB\u0002L\u000fY\r\u0004\u001b0\u0017F\nV\u0004X*L~\u000fS\u0015U\u0017\u000f\u0002_\u0004\u0019k\u0017\u0017\n\r\u0004\t", "c1824ce6b04942cc86ef20e9", 2873524266809036436L, "\u3eab\u391f\ua2ae\u6401\u3eef\u3908\ua2b5\u644e\u3eaf\u391f\ua2b5\u6405", -1962000703)))), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W\u000fL\u0000@]]\u000eP]\u0000NU\u000f\u0016\nCSA\u0016\u0003\u0013\u0011\u0016)1SA4YK\u0011", "Z\u0000[VW[\t\u000eS\u000eYY\f\u0003W]ZQ\b", "\u0010t\b\u0003\u0017Y\u0017T\u0003V_NkD\u0013Q\fW\u0003qH.\u000b\u0003N\u0000MTY\r_\u00161L\u0013YV_Y", "8cbba0a91c324dd4ab0c8", 1390416119460153509L, "\u6f3e", -1208455394)), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\\W\u0017WLZWX\u0006\u0018e\u001bE\u0012\u0007[", "QS\u0015f\u0010YFS\u0013BO", "\u001ez\u000bW\u0014W\u0019Z\u0000XQMe\u0012\u0010_\u000f\u0001\r\u001f}\\P@WM\rWX^\u00192\u0015DX\bQ\r", "69a6bf1aaa604fa79c8", 640473098861773601L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZV[KXA\\\\ZQ\\XOPW\u0017^FR@\u0011\u0004\u0014\u0016\u0017qeR@1XJE", "[\u0001\u000fQ\u000fZ\b\u000f\u0007\u000fX\u0001\r\u0006\u000f\\\u000eT\t", "\u0011u\\\u0004OX\u0016UWW^\u0016jAKPXR\u0002pO)\f\u0004OX\u0019UX\b^\u0017eM\u0014\\W^^", "9f6e95f8f7624718ac67fc", 6487070000773378073L, "\u7bb0\u391f\ua2ae\u6401\u7bf4\u3908\ua2bd\u6412\u7ba9\u3917\ua2b7\u640e", -1796375590)))));
                HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"_TF\u0002K[PA\u001e}A\u0011E17ys\u000b[[U\u0000D\nZ\u000b", "FPD \n[[PSAa\fX\u0001\n@D", "\u001d|\u00195", "520ced06de324d", 4549614229842871065L, object2, 0xFFFF9772 & 0x1F70);
                HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQ\u0017\u0003\u001b^UDOxDA@bg|\"X^^T\u0001E\u000b_[", "CU\u00150PQTd\b]UZEC", "\u0018yH4", "0aab5714ea9445f2a00118a6", 5372038417082800296L, object2, 0x37F0 & 0x177B);
                n = 0xFFFFE80B & 0x1191;
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYEW\u0017V]L\u001dpLMHbktpXVV\u0000U\u0011_WW", "K]G\u007fWKLY][]\u007fW[UWDe]\\\fD\u0000ULJ", "\u0010b\u001a`", "863697ed41df47a980b", 3622683981995649351L, object2, (0x2191 & 0xFFFF8E6B) != 0);
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000e\u0005CW\u001e\n\u0001\u0010\u001b,\u0010D\u0014cb(vY\n\nVUG_\u000b^", "\u0007\u000b[XU\u0007\u0010", "LMc", "db560639ddd44cf7", 8153192981428549775L, object2);
                object = new BufferedReader(new InputStreamReader((InputStream)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000e\u0005NPH\n\u0001\u0010\u0016,\u0010\u0012\u001414({\u000b\n\n\\RMX\u000b\b", "\u0003\u0001Lx\b\u0014\u0011\u0010k\u0010\u0016\u0003\u0005\t", "LMt[\u0007\u0012\u0005KQ\u000bK/\n\u0014\u0013\u0010k\u0010\u0016\u0001X\\\u0002", "d681fd9c5cf94", 9046215257840502161L, object2)));
                if (HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYCU\u0017V]L\u001bpLMH1ktv\u000bVV\u0001W\u0010]WW", "_]Af\\KHW[K]zW\u0000\\", "\u0010\u0011|", "86549ddb001249f2a585a", 3157987173526247078L, object2) == (0xCD & 0x7AC8) && HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[PO\u0007\u001d]P_^\u001fbGCQ]V", "T@L\u0007_B", "\u0019}S\u0007EP\u001e]X_V\u001c~ZYTZL\n\u0018<", "199f38f481bb", 1870235432841775534L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[POV\u0016]P_^\u001fbLC\u000bVV", "E^uXOTCrXBT", "\u0019\u0018u]YGP\u001eUP__\u001e1LCP\fV\n", "15978bf14d8f42a", 1343069254670216157L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"RYFP\u001dTYVW\u0016kGJ]]_", "LJY\\", "\u0010\u0011|[RNY\u0017\\YVT\u0017gGJYZ_\u0003", "860134d7a3d14c67bbeea", 4188632783096654791L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\\WDW\u001e_Y\u0018pCPVSDUR`SWR\u0004D", "DSSR|_XS", "\u001e\u001f~\\Q@W\u0019^WXW\u0019eDD[XQ\r", "632606ac90cd40c2b38e4", 3740253926770755522L, object))), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"S_^\u001cTHUU_XUTF\u0003[\u001e[\u0015[IBSGA\u001e}`[I1Q\u0014@", "R\b\n\u0006\u0003S\u0001\u0006\u0002\u0006Q\r\u0004U\u0003U\u000b\u0007\u0000", "\u0018|YSCQ\u001f\\R^W\u001ac\u0012GY]\u0001\u000by\u001c~_SFT\u001c\\Q\bWI`DG\u000f^W\t", "0f325f5f45dd4e128883304", 5748255208672079364L, "\u3dfe\u390c\ua2ad\u6405", -1143652982)) != false) {
                    n = 0x64C5 & 0xFFFF9122;
                }
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"^UGTH][\u001asAR\u0000Q\u0014\u0003Pc\u0003UP\u0000G", "WX^F\u0003", "\u001c\u001dg", "4715ffef729e4a28a03c", 1488000558683716528L, object);
            }
            catch (Exception exception) {
                if (!(exception instanceof MalformedURLException)) break block9;
                throw new RuntimeException((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W\f\u001f\u0000@]]\rP]\u0000NT\u000f\u0016\tBSAAPDB\u0016)2SA1Y\u0011\u0012", "Z\u0000X\u0005W[\t\u000eP\u000eYY\f\u0002W]YP\b", "\u0010t\u000bP\u0017Y\u0017T\u0000V_NkE\u0013Q\u000fV\u0003q\u001f}\\PN\u0000NTY\b_L2LDXV_\n", "8fa1a16c23024a9bb6a30e1", 5983282116758907876L, "\ue77b\u3911\ua2bc\u6409\ue750\u3917\ua2bd\u6404\ue716\u3914\ua2b9\u6412", 1898964790));
            }
        }
        try {
            object2 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"_T\u0012\u0007\u001aYT[\u0003\u001bfMF\u0011QX", "RP\u00106FZEP\u0016AL", "\u001dy\u000e\u0007BT\u001aY\u0005[R\u001bf\u0011F\\\n\u0002\u000e\u001c}\fP\u0010T\u001b\bT[S\u001ab\u0010GX\u000bR\u000e", "54df4e11fa344e0", 386619804440023644L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r\u000f\u001eX\u001a\u0007\u0007\u000e\n\u0007X\u0014\u0001WL\n\u0017\t\u001b\u0014Q\u0011CLq1\t\u001b3\u0003@\u0011", "\u0000Z[\u0004\u000f\u0001STST\u0003\u0001VW\u000f\u0007Z\u0005R", "J.\bQO\u0003M\u000e\u0003\f\u0005\u00161\u0010K\u000b\f\u0003Y+J|\tQ\u0014XM\u000e\u0003\n\u0005\u001d1\u0016\u0011\r\f\u0005\u000b", "bdb09dc2634e4786ac116b0", 3717696120191120729L, "\ud999\u3932\ua29c\u6409\ud9ae\u391f\ua2ba\u640c\ud9b8\u3933\ua2bd\u6413\ud9ae\u391f\ua2bf\u6405", 590600669));
            if (object2 != null) {
                n = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\WCXHZWXR\u0018e\u0012DX\bQ", "SG@X\nE", "\u001ez_X\u0010W\u0019ZTXQIyS\fSVE\r\u001fk", "6a59f11b330c484a8e1f", 828592444573130880L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0007\u000b\f\u0018\u0004\u001c\u0001\u0001\r\f\u0001\u0004\u0012P\u000bJ\tF\u000f\u001dOWJEJ-2\u000f\u001de\u0005\u0011\u0012", "\u0006\\X\u0002S\u0007URPR\u0005]P\u0006S\u0001YTT", "L(\u000bW\u0013\u0005K\b\u0000\n\u0003J7A\u0017\r\u000fR_-\u0011zRW\u0012\u0004N\b\u0005\\\u0003L2\u0010J\\\n\u0003\r", "d2a6e58c171a4f", 2568823864600226857L, "\u5ef1\u394d\ua2ec\u6459\u5ef7\u3949\ua2e0\u6454\u5ef4\u394d\ua2e9\u6456\u5ef4\u394c\ua2ec\u6452\u5ef2\u394f\ua2e0\u6456\u5ef7\u394d\ua2ee\u6457\u5ef6\u394d\ua2e9\u6457\u5ef4\u3948\ua2ee\u6455\u5ef7\u394a\ua2ee\u6453\u5ef1\u394a\ua2ec\u6452\u5ef7\u3949\ua2ef\u6453\u5ef9\u394c", 269901504)) != false ? 0x2820 & 0xFFFF9402 : 0xC89 & 0xFFFF9101;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQDR\u001a\\Q^U\u001er[_UQQ\\", "R_]_QQ^fS\\EQ", "\u0018\u0019h", "022349699a444608a", 8489790142451381330L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"^UE\u0002LXUZT\u001av\r[Y\u0007U]", "BU_\u0016\u0007{R", "\u001cn\u001a/\bUBU\u001cXU\fS\u001a [\\YQU\rX", "463cb5c472bf4abba2acdfd", 5138831215661233838L, (0x230B & 0xA1) != 0)) != false && n != 0) {
                object2 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u000e\u0005\u0015RJ\b\u0005\n\u0004J'\b\u0005A\u0017", "\u0002\u000b\u0011}\u0005\t\u0001", "L(\tR\u0012\u0005K\b\u0002\n\u0003K7F\u0016\r\rU_M{YVE\u0005K\u000f\u0005\n^Kz\u000f\u0005DA_", "d9c3d27970704378", 1539836127845422737L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n\\\u0016\u0002\u001d\u0000\u0000]\r\u0000\u0002\u0013Q\rKYG\u000e\u001c\u0013Y\u0016KK+b\u000e\u001c3\u0004JB", "\u0007]\b\fU\u0006TS\u0000S\u0004[Q\u0007U\u0000\tUU", "M)[Y\u0015\u0004J\tP\u000b\u0002L6@\u0011\f_S^,Mt\u000eY\u0013\u0002\u001e\t\u0004\n\u0002\u0017b\u0011\u0016]\u000b\u0002\u0003", "ed18c4d815fd49c5a4ca5d6", 1655261785340500307L, "\uc4ff\u391f\ua2ae\u6401\uc4bb\u3912\ua2b9\u640e\uc4f2\u3950\ua28b\u6419\uc4e6\u390a\ua2bd\u640d", -1046428523));
                object = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[PNXM]P__\u001fr\u000fP\u0010\u0010", "VTL}\u0006R]PJTU%X\u0006\u000fU", "\u0019}RX\u0015P\u001e]Y_VLb\u0017\u0011XV\u0004\n\u0018}SPOPLTP_R\u001eB]W]\u0006RE\u0016\u007fXP]Q\u0003", "1589cc107c93", 7939255932305341638L, object2, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"R^ZK\u0002ITT[YT\u0002GR\r\u001f_DZHO\u0004J\u0016\u001f+dZHoP\u0010D", "S\t\u000eQUR\u0000\u0007\u0006\u0007P[\u0005\u0004UT\u000fV\u0001", "\u0019}]\u0004\u0015P\u001e]V_VLbC\u0011XYP\nx\u0011)R\u0004G\u0002\u0018]PVVMdEJ^_V^", "187ec78b940d44078409e", 4250174897642545508L, "\u27ac\u390b\ua2ac", -370858045));
                Object object3 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SX\u0015\u0005LUXW\u0004\u0017K\u0007_Y\u0007Z\u0017\u001b\u007fP\u0001\b\u0000", "^\\\u00170\u001bI\\", "\u0011\u0010/\u000e\u0003OX\u0016\u000fXW\u0005\u0016v\u000eX\u0010F\u0002", "90cdb5dace0a416ba9dd5", 1742995553480080288L, object);
                Class[] classArray = new Class[0x20B & 0x1541];
                classArray[0x480 & 0x111A] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"YRGY\u001b_R]V\u001dpYRBF", "U\\CvT^V", "\u001b\u007f[YCR\u001c_P]T\u001a`EGZ_V\b\u001a-R\u0000NR\u001a]R]\u0005\u001c']R\u0012B\b", "3b1851ad66a7", 5894121487310688284L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"Q]ZM\u0003JWW[ZW\u0003D\u0003\f\u001c_\u0015YKG\u0002B\u0010\u001c*dYK4SAD", "P\n\u000eWTQ\u0003\u0004\u0006\u0004SZ\u0006UTW\u000f\u0007\u0002", "\u001a~]\u0002\u0014S\u001d^V\\UMa\u0012\u0010[Y\u0001\t{\u0019/Z\u0002D\u0003\u0018^S\rU\u001cdFB\u000f\\UX", "2c7cbf038de6434ea2f93d", 4931079926817783523L, "\u2117\u391f\ua2ae\u6401\u2153\u3912\ua2b9\u640e\u211a\u3950\ua28b\u6414\u210f\u3917\ua2b6\u6407", -1902960259));
                Object object4 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SX\u0014\u0004HUXW\u0005\u0017z\nXC\u0015", "^\\\u0016!\u0003ZUX\u0010\\]+\\D\u000eV\u0006", "\u0011u\b\u0004\u0010X\u0016U\u0003W^IjD\u0014P\fW\u0002bx\u000fU\u0013XI\u000eXWT\u0016p\u000eXGC\u0002\u0010)\u000fXEX\u001c\u000eXWW\u0016A\\_\tUZM\u0016(\u0007\u0012Q_\u0006\u0002", "93bef04382ab4f", 6407984146788004255L, object3, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VZU\u0016RMPPT]PRCW]\u001bPA^LOYJK\u001b{k^LcT\u0011K", "W\r\u0001\f\u0005V\u0004\u0003\t\u0003T\u000b\u0001\u0001\u0005P\u0000S\u0005", "\u001dyRYET\u001aYY[R\u001cfFA\\VU\u000e|\u0011tRYCR\u0017YTZRLkAJ[[R\u0003", "5488328cad95", 5305378493266222173L, "\u5c93\u390c\ua2b1\u640e\u5c97\u3912\ua2b6", 1204313315), (Class[])classArray);
                Object[] objectArray = new Object[0x4579 & 0x807];
                objectArray[0xFFFFC632 & 0x2008] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r\tJY\u001a\u0007\u0007\b\n\u0007Y\u0014\u0006VL\f\u0010\t\u001b\u0013\u0005\u0016\u0017Lp7\t\u001bg\u0003\u0010\u0017", "\u0000Z]P\u000e\u0001STUT\u0003\u0000VP\u000e\u0007\\\u0002R", "J.\u000e\u0005N\u0003M\u000e\u0005\f\u0005\u00171\u0017J\u000b\n\u0004Y+M(\u000e\u0005\u0014YK\u000e\u0003^\u0005M7\u0016\u0016\n\f\u0005_", "b0dd8cdb7560463ca1", 8445780048439268595L, "\u983d\u3925\ua2eb\u6455\u981d\u394f\ua2b5\u6440\u9862\u3911\ua2af\u640e\u984a\u3911\ua2b9\u6404\u9843\u391a\ua2f8\u6406\u9854\u3911\ua2b5\u6440\u984e\u390a\ua2ac\u6410\u9855\u3944\ua2f7\u644f\u9842\u3917\ua2aa\u6405\u9845\u390a\ua2b4\u6405\u9847\u3915\ua2ab\u644e\u9852\u3911\ua2f8\u647b\u987d\u394e\ua2b5", -1818912730);
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"]V\u0015Q\u0019[VY\u0004\u0019ERQ_RT\u0017\u001dzR\u0010X\u000bT", "^Y\u0015_\\R", "\u001f{\tQAV\u0018[\u0002YP\u0018xQ]R\u0000G\fl(Z\u0005FV\u0018\u000fVY\u0005\u0018-\u0001]\u0001PC\f\u0019|]\u0003A\u0003L[V]PMxUZVTC\f", "7bc073dbb38941999", 9133309986483614365L, object4, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQC\u0004J\\Q^R\u001eB\u0001VY\u0001SA\u001bvY\u0003\t\u0002", "WUA", "\u0018|_\u0004\u0012Q\u001f\\T^WK\u007fW\u000eUVA\u000b\u0019*\u000f\u0007\u0013QKYQ^\u0005\u001f-WZ\u0003VD\u000b", "0b5ed5fbcd784ca3b5a", 5030452500320159353L, object, null), (Object[])objectArray);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public String getMinecraftVersion() {
        return this.minecraftVersion;
    }

    public ArenaManager getArenaManager() {
        return this.arenaManager;
    }

    public NMSInterface getNmsInterface() {
        return this.nmsInterface;
    }

    public HConfiguration getCages() {
        return this.cages;
    }

    public HConfiguration getSettings() {
        return this.settings;
    }

    public HConfiguration getKillsounds() {
        return this.killsounds;
    }

    public void onEnable() {
        String string;
        Object object;
        block24: {
            block23: {
                if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"Q][\u001bUJWWZZWUD\u0003Z\u001c^\u0015YK@TEF\u001c|eYK`SJE", "\u000b\u0006R\u0006\u0006T\u0004T\u0007\u000bT\u0005\u0006^\u0002\u0002T", "\u001a\u001bl", "27654f7846b6", 5307406979063552418L) != false) {
                    return;
                }
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"P\\XKPKVVY[VPEW_\u001d]AXJ\u0012\u0004\u0017\u0016\u001dyfXJ5R\u0016F", "\u0000\u0000\u0004\u0003\u0001\u0004\n\u0004\f\u0004\u000b\u0002\u0007", "\u001b\u001ac", "3b5e12ed089a", 3340234981106451376L);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0005\t^\u001eY\u001e\u0003\u0003_\u000e\u0003Y\u0010\\VH[J\r\u001f@QECHp`\r\u001f3\u0007\u0014@", "ST\n\u0006\fQQT\u0003R\u0007^R\f\u000b", "NOe", "fd30897fabe24eff851f7bb", 4536044421065029091L);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0000\f\u000f\u0017P\u001b\u0006\u0006\u000e\u000b\u0006P\u0015P_M\nF\b\u001a\u0013X\u0016JMy1\b\u001a5\u0002\u0011\u0011", "\u000f\f\u0003]r\f\r\u0005\u000b\u0004S", "KJ4", "cbb915dca2714a64a67a3c", 4526096312435207945L);
                try {
                    object = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\\W\u0013Q\u0019ZWX\u0002\u0018u[WKD", "PY\u0017~V[S", "\u001ez\u000fQAW\u0019Z\u0004XQ\u0018eLE_\u000b_\r\u001f\u007fZRFW\u0018\tWX^\u0019&\tW@K\r", "69e0783e06744", 7719957796793559293L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"]V\u0017QO[VY\u0006\u0019d\u0015E_\u000fP", "AV\rE\u0004xQ", "\u001f{\u000bQ\u0017V\u0018[\u0000YPNxT\u000bR\u0002B\f\u001etZYFVN\rVY\u0005\u0018a\u0015EQXP\f", "7ba0a682d5b6", 3858047954220264157L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYC\u0000\u001bTYVR\u0016kAJ\u000f[_w\u0013QT\u0002\u0004\u0014", "YHE\u0004[\\", "\u0010t_\u0000CY\u0017TTV_\u001ak\u0012GQ[\u0001\u0003\u0011*\u000b\u0007\u0017Y\u001aYYVQ\u0017dAJ\u000f\b_z\u0014\bTR]D\u000e", "865a5ff7584d4212", 243448469200574239L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007\u0012\u0000M\n\u0007\b\u0003H5\u0017\u0014_\r\u0001&C\u000f\nQ\u0004G", "\u0007\u0016\u0014\u0004\r\u0002", "N*\u000e\u0000\u0015\u0007I\n\u0005\b\u0001L5B\u0011\u000f\nQ]Oy\u000bT\u0017\u0007L\b\u0007\b\u0003If\u0010\u0014\\X\u0001$\u0014\b\n\u0000\u0003\u0016_", "fddac6557c5a", 4451325758195855045L, new StringBuilder(), llllIIIII[lIIIIlIlIl[2]]), this.minecraftVersion)));
                    if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0005\t]LT\u001e\u0003\u0003\\\u000e\u0003T\u0010\u0006[HX\u0010\r\u001f\u0014\u0003\u0011\u0011H}c\r\u001f6\u0007\u0016C", "\n\ny+Y\n/\n\\//", "N/\u00198", "fa0b5ccdc959", 4178501789263565151L, (int)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007\u0014\u0005J\n\u0007\b\u0005H%\b\u0007\u0016\u0017", "\u000f\u0015#\u0017\u0017\u000f\u0001\b\u0003\u0004\n\u0001 \u0017\u000b\u000b", "N*\b\u0005\u0012\u0007I\n\u0003\b\u0001K%\t\u0005\u0015\u0011^O<", "fbbdded109224f63b33e", 6537742629655121193L, NMSInterface.class, object)) == false) break block23;
                    this.nmsInterface = (NMSInterface)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004C\u0007\u001b\t\u0004\u000bRK\u0017P\u0003]P\u0006A\u001f&\n_\u0015E\u0014\u0010VA\n\u0017", "\u000b\u0000B/[\u0016\u0011\u0004[\u0006\u0000", "M>y\fT\u0013\u0004JY\u0004\u000bRJ~W\u000fPR\u0011^\u0018*[\u0007\u0013T\u001a\t\u0004\n\u0002\u0018z\u0007[T\u0006\u0011]", "ed5f5117a4f44493a6daaa", 6190775403114375724L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000b\u0000\u0015\u0000\u0019\r\u0000\u000f\u0004O\"[\u0000GD", "\u0006\u0004\u0017\"X\u000f\u0012\u0015\u0011\u0014\u0002C\u000eF", "I:/\u000bV\u0017\u0000N\u000f\u0000\u000fPNw[\u0000\u0010GZHu\u000bX\u0017\u0000\u0018\u000f\u0000\u000fPNC\u0006\u0007UQ\u0002\u0015N\"\u000eY\u0012C\u0011\u0014\u0002@\u000eEZ", "a7ca74911ceb4424b411", 3316078699790054670L, object, new Class[lIIIIlIlIl[0]]), new Object[lIIIIlIlIl[0]]);
                    this.nmsInterface.load(this);
                }
                catch (Exception exception) {
                    HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u000e\u0013\u0005\u001f\u0006\u0014\n\n\u000b\u0015O&\u0014\u000e\u000f\b\u0016", "\u0006\u0004\u0016r\u000b\u000f\u0012\u000e\u000e\u00042\u0001\u000f\u0001\u0001\u0013", "IH.^\u0016\u0006N\u0003\u0017\n\n\r\u0015J\u0007\u000e\u000f\b\u0000\u000f\u0005\u001e\"^\u000f\u0017\r\r\u0004t\u000eU\u000f\u0000\u000f\u00012\u0004_U\u0004EZ", "a7b1dea8babf46deb", 2554600987585390235L).sendMessage(llllIIIII[lIIIIlIlIl[3]]);
                    HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"]@QO\u0007GYY_F\u001c'G^\u000e[B", "UWB\"\n\\A]ZWa\u0000\\Q\u0000@", "\u001a\u001bz\u000e\u0017U\u001dPCYY\fF\u001a\u0006][XS\\QNv\u000e\\\u0016Y^W ]][S[QaW\u000f\u0005W\u0011\t", "2c6ae5500d064ca7962e55", 448955532624753195L).sendMessage(llllIIIII[lIIIIlIlIl[4]]);
                    HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[F\u0002O\u0003A__\f@\u001a#A_\n]\u0011", "SQ\u0011\"\u000eZG[\tQg\u0004ZP\u0004F", "\u001c\u001d)\u000e\u0013S\u001bV\u0010__\b@\u001b\u0002[\bYUZ\u0006N!\u000eZ\u0012\nXQq[\\\bU\fPgQ\u000f\u0005Q@\u000f", "42eaa4b1385340d580f790fe", 3587052666844555137L).sendMessage(llllIIIII[lIIIIlIlIl[5]]);
                    HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\\ARK\u0007FXX\\G\u001d'F\u000e\u000eZA", "TVA6\u0000AEVG", "\u001b\u001ay\n\u0017T\u001cQ@XX\fGJ6VG\u0013VAY", "385eeebcf7d049899a5ad", 5430371573692404732L).getPluginManager().disablePlugins();
                    return;
                }
            }
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SX\u0017\u0000MUXW\u0006\u0017j\u0017K\\\r^", "U\\\u000f\u0006\u0017Q", "\u0011\u0010(", "9aaac5719bf84", 3587712811804453889L, "");
            if (-(0x82 ^ 0x86) >= 0) {
                return;
            }
            this.settings = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0002\u000eX\u0019\u0002\u0019\u0004\u0004Y\t\u0004\u0002\u0017\u0007\rO]\u0011\n\u0018FVCDO+f\n\u0018c\u0000GF", "\u0006\u0004As\u0002\u0015\u0000'Z\r\u0005\u0006\u0013", "IHy]\u0002\u0017\u0000N\\\u000eN%\b\u000e\u0006Z", "a457cb15bd03497ebc5", 6271760480298200816L, (Object)this), llllIIIII[lIIIIlIlIl[6]]), this);
            this.util = new Util(this);
            object = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n\\\u001cU\u001d\u0000\u0000]\r\u0000U\u0013\u0000ZKY\u0016\u000e\u001cFSCAKAE\f\t\u001a)YR\u0000_\u0016\u0000", "\u0002\u0000E{Z\u0016\u0011\u0004_\u0006\u0000", "ML}Q[\bJ\u0004I\u0000\u0000X\r\u0000U\u0013T\u000bJ\rBYHE\u0004FBJ\u0010@\f\\\u001e)X\u0006\u0000\u000bAW^", "e4124e10569a4661a825c9", 4213597990224324311L);
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0007\u000bZMV\u001c\u0001\u0001[\f\u0001V\u0012QYJ_G\u000f\u001d@\u0002E\u0010J\u007fd\u000f\u001d5\u0005AD", "\u0003\u0001C0R\u0016\u0012\u0001E", "LM{\fE\u0003K\u0006B\u000f\u000f^\u0010\u001bd\u0001EB\u0001\u0016\f", "db7c74738b8c4c48b6ed45d", 4638849421970137625L, (Object)this).getMessenger().registerOutgoingPluginChannel((Plugin)this, llllIIIII[lIIIIlIlIl[7]]);
            this.cages = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"UY\u000e\u001aVNSS\u000f^SV@\u0000Y\u0018\u000b\u0016]OBUGG\u0018\u007f0]OeW\u0010\u0010", "QS\u0017pVBWp\fZRRD", "\u001e\u001f/^V@W\u0019\nY\u0019q_\tR\r", "62c47e5ba8054d538", 3320329818761069895L, (Object)this), llllIIIII[lIIIIlIlIl[8]]), this);
            this.wineffects = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0007\u000b\\KY\u001c\u0001\u0001]\f\u0001Y\u0012\u0003VJY\u0015\u000f\u001d@\u0004E\u0016Jpb\u000f\u001d5\u0005\u0010B", "\u0003\u0001E!Y\u0010\u0005\"^\b\u0000]\u0016", "LM}\u000fY\u0012\u0005KX\u000bK~\r\n]_", "db1e8f7b4afb4694a7", 2671203487756635626L, (Object)this), llllIIIII[lIIIIlIlIl[9]]), this);
            this.messagesEs = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"TXX\u0019\u0003ORRY_R\u0003A\u0003\f\u0019]\u0015\\NBVGD\u0019*f\\NgVAF", "PRAs\u0003CVqZ[S\u0007E", "\u001f\u001ey]\u0003AV\u0018\\X\u0018$^\n\u0007\f", "7057bf538c1b4586a07", 2520539378476351285L, (Object)this), llllIIIII[lIIIIlIlIl[10]]), this);
            this.messagesEn = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0002\u000e\b\u001dP\u0019\u0004\u0004\t\t\u0004P\u0017V_O\r@\n\u0018DRA@Oy6\n\u0018e\u0000@\u0016", "\u0006\u0004\u0011wP\u0015\u0000'\n\r\u0005T\u0013", "IH)YP\u0017\u0000N\f\u000eNw\b_TZ", "a2e3133237a04dd39a6dd22b", 1513120505842589550L, (Object)this), llllIIIII[lIIIIlIlIl[11]]), this);
            this.items = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"R^Z\u001bPITT[YTPGU_\u001f_CZHET@F\u001fydZHoP\u0011D", "VTCqPEPwX]UTC", "\u0019\u0018{_PGP\u001e^^\u001ewX\\T\n", "1875102cf20d4e6884d", 2122110316676493744L, (Object)this), llllIIIII[lIIIIlIlIl[12]]), this);
            this.ranks = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0002\u000eX\u0018U\u0019\u0004\u0004Y\t\u0004U\u0017QZO]G\n\u0018\u0012W\u0017EO|f\n\u0018g\u0000\u0016F", "\u0006\u0004ArU\u0015\u0000'Z\r\u0005Q\u0013", "IHy\\U\u0017\u0000N\\\u000eNr\bXQZ", "a05644ed603f429fa", 4310203943706078702L, (Object)this), llllIIIII[lIIIIlIlIl[13]]), this);
            this.signs = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"VZ_\u0016RMPP^]PRC\u0007]\u001bZ\u0011^L\u0013Y\u0016K\u001b{a^LgT\u0011A", "RPF|RATs]YQVG", "\u001d\u001c~RRCT\u001a[Z\u001au\\\u000eV\u000e", "50283bdc81f04dbca1", 9218189520909604675L, (Object)this), llllIIIII[lIIIIlIlIl[14]]), this);
            this.balloons = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[WU\u001d\u0002@]]TP]\u0002NU\r\u0016PCSANRK@\u0016+kSAgYJK", "_]Lw\u0002LY~WT\\\u0006J", "\u0010\u0011tY\u0002NY\u0017QW\u0017%Q\\\u0006\u0003", "8083c098ce284059bdc1732", 1917635682746927946L, (Object)this), llllIIIII[lIIIIlIlIl[15]]), this);
            this.killeffects = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[WZH\u0002@]][P]\u0002N]\r\u0016_KSAE\u0007@\u0015\u0016+dSAnY\u0017D", "_]C\"\u0002LY~XT\\\u0006J", "\u0010\u0011{\f\u0002NY\u0017^W\u0017%QT\u0006\u0003", "897fc82e65314334b1", 2816955899175167041L, (Object)this), llllIIIII[lIIIIlIlIl[16]]), this);
            this.trails = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0000\f\u000fM\u0002\u001b\u0006\u0006\u000e\u000b\u0006\u0002\u0015S\rM\nE\b\u001aC\u0002F\u0010M+1\b\u001a6\u0002K\u0011", "\u0004\u0006\u0016'\u0002\u0017\u0002%\r\u000f\u0007\u0006\u0011", "KJ.\t\u0002\u0015\u0002L\u000b\fL%\nZ\u0006X", "cabcc6490d284ae7b428b215", 7967646655740433963L, (Object)this), llllIIIII[lIIIIlIlIl[17]]), this);
            this.killsounds = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZV^\u0017XA\\\\_Q\\XO]W\u0017[KR@\u0015X\u0010J\u0017q`R@oX\u0011@", "^\\G}XMX\u007f\\U]\\K", "\u0011\u0010\u007fSXOX\u0016ZV\u0016\u007fPT\\\u0002", "983998bc2e3e4c9496282a4", 2749174550179956257L, (Object)this), llllIIIII[lIIIIlIlIl[18]]), this);
            this.taunts = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"R^\fH\u0002ITT\rYT\u0002GQ\r\u001f\tGZHD\u0007A\u0015\u001f+2ZH3PB\u0012", "VT\u0015\"\u0002EPw\u000e]U\u0006C", "\u0019\u0018-\f\u0002GP\u001e\b^\u001e%XX\u0006\n", "1dafc43020bf42cc9d196bd", 6783289080122226554L, (Object)this), llllIIIII[lIIIIlIlIl[19]]), this);
            this.perks = new HConfigurationBuilder(new File((File)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZVU\u0018\u0007A\\\\TQ\\\u0007OQ\b\u0017PGR@BWGE\u0017.kR@4X\u0016K", "^\\Lr\u0007MX\u007fWU]\u0003K", "\u0011\u0010t\\\u0007OX\u0016QV\u0016 PX\u0003\u0002", "9c86f45d9456426cb6", 8689722248399423917L, (Object)this), llllIIIII[lIIIIlIlIl[20]]), this);
            new ConfigurationManager(this);
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\\WGWKZWXV\u0018e\u0011D\u000f\u000bQ", "ZS_Q\u0011^", "\u001e\u001fx", "6316ef18a7674a62b2dc467", 7534064702219567635L, "");
            this.hologramManager = new HologramManager(this);
            this.arenaManager = new ArenaManager(this);
            this.gameManager = new GameManager(this);
            this.cagesManager = new CagesManager(this);
            this.chestManager = new ChestManager(this);
            this.eventsManager = new EventsManager(this);
            this.rankManager = new RankManager(this);
            this.kitsManager = new KitsManager(this);
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[W\u000fMW@]]\u000eP]WN\u0006X\u0016\n\u0010SAG\u0002B\u0010\u0016W\u0010]VXKH#JU\rYu\u0002\rY^]K", "TW\u0003\u0007", "\u0010\u00114", "89bc6c0f838141668ae8ad32", 6425830331395244403L, this.arenaManager);
            this.signManager = new SignManager(this);
            this.balloonManager = new BalloonManager(this);
            this.winEffectManager = new WinEffectManager(this);
            this.killEffectManager = new KillEffectManager(this);
            this.trailManager = new TrailManager(this);
            this.soundManager = new SoundManager(this);
            this.rewardManager = new RewardManager(this);
            this.socketManager = new SocketManager(this);
            this.tauntManager = new TauntManager(this);
            this.roomManager = new RoomManager(this);
            this.nametagAPI = new NametagAPI(this);
            this.perkManager = new PerkManager(this);
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"Q]\u000e\u001f\u0002JWW\u000fZW\u0002D\u0007\r\u001c\u000b\u0011YKCPFB\u001c\u0016\u0017[^\u0016gD\n^", "Q]\rB\f^W", "\u001a~\tP\u0015S\u001d^\u0002\\ULa\u0016\u0011[\r\u0005\t\u001bb", "28c1cb40ce9d", 8831685071600649863L, this.util, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"XS\u0010W\u001d^S\\\u0001\u001caG@X]U", "DS\nCV}T", "\u001a~\fWES\u001d^\u0007\\U\u001c}SYW\u0005E\t\u001bx\\U@S\u001c\nS\\S\u001dk\u0012@]_U\t", "24f631481c1d4f51bc5e84", 568635571978519824L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYG\u0003JTYVV\u0016k\u0010J\u000b\n_s\u0017QTP\u0007F", "YHA\u0007\n\\", "\u0010t[\u0003\u0012Y\u0017TPV_Kk\u0016\u0016Q_\u0005\u0003\u0011x\bU\u0014YK]YV_\u00170EJ]\f_z\u0017\u000bT\\]J\n", "881bdb4cc10e4cd8a4428091", 6474907025210810402L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQC\u0004\u001a\\Q^R\u001ec@BZZWwFY\\P\u0000F", "Q@E\u0000ZT", "\u0018|_\u0004BQ\u001f\\T^W\u001bcGFY[T\u000b\u0019x\u000fU\u0013Q\u001bYQ^^\u001f1AB]]Wr\u0010\f\\]UK\u000e", "095e434b11c946b78e", 6581480539383737555L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"_TCX\u001fYT[R\u001bfEG\r_Rw\u0011\\YS\\E", "TEE\\_Q", "\u001dy_XGT\u001aYT[R\u001ef\u0010C\\[\u0003\u000e\u001c{SVOT\u001eYT[T\u001agAG^\nRwLPYWPA\u000e", "53591d749878", 2802865433904687685L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\b\u0003AVJ\u000e\u0003\fPL1\u0010\u0010_\n\u0005uC\u000b\u000eTRB", "\u0003\u0012GR\n\u0006", "J.]V\u0012\u0003M\u000eV\f\u0005K1B\u0016\u000bYQYK|]QA\u0003K[\u0003\f_MgC\u0010YX\u0005 B^\u000e\\\u0007J\f", "b877d6049fe54e91b2e", 1708864393238519486L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004\u0017\u0004\u001a\t\u0004\u000b\u0006K6@\u0017\fZ\u0002#\u0010\f\t\u0005\u0000\u0013", "\u0004\u0015\u0011\u0000Z\u0001", "M)\u000b\u0004B\u0004J\t\u0000\u000b\u0002\u001b*\u0007^\u0000\u0002\u0011^L-\u000f\u0000\u0013\u0004\u001b\r\u0004\u000bPJa\u0015\u0017\b\u000b\u0002'\u0010\f\tS\u0000EZ", "e7ae4ea254c2469e86", 2056692412127164384L, new StringBuilder(), ChatColor.GREEN), llllIIIII[lIIIIlIlIl[21]]), HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0000\f\u000e\u0016Y\u001b\u0006\u0006\u000f\u000b\u0006Y\u0015WVM\u000bA\b\u001a\u0015Y\u0010KMM\u0017\n\u000f\u0017/[\u0000\u0006\fA\u0006", "\u0004\u0006\u0017mk&1", "KJ/RY\u0015\u0002L\u000f\u0002\r_LaL\u0011\n\\\u0004X", "c9c882b2e5a54e78a1126ba4", 9024475681528298984L, object)), llllIIIII[lIIIIlIlIl[22]]), HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZVYM\u0005A\\\\XQ\\\u0005OV\n\u0017\\@R@G\u0002B\u0010\u0017\u0011@PU\u001cuQW\\^@\\", "^\\@6*phlqp}", "\u0011\u0010x\t\u0005OX\u0016XXW\u0003\u0016`\u0010K]]^\u0002", "924cd3081d9d4fe0b", 5531143572727808157L, object))));
            if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0005\t^\u001eX\u001e\u0003\u0003_\u000e\u0003X\u0010QWH[G\r\u001fCQFCHq`\r\u001f1\u0007D@", "\n\nzyU\n/\n_//", "N/\u001aj", "ff309446fe054b54879546", 42230279380262486L, (int)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0007\u000b\u000b\u001d\u0004\u001c\u0001\u0001\n\f\u0001\u0004\u0012S\u000bJ\u000eE\u000f\u001d\u0012R\u0017@J\u0006\u0013\u0017\u0010_\t\u001b\u0005\u000b\u000bP\r\u0003\u001d{'_\nV\u000f\u0003\u0011D\u0005D\r\u000b]", "\u0003\u0001\u0012q\n\u000b\b\u0001\u0007\n", "L(\fR\u0013\u0005K\b\u0007\n\u0003J7B\u0017\r\bQ_M?", "d0f3e6e5238e4dc88892", 7001725188284362287L, this.settings, llllIIIII[lIIIIlIlIl[23]])) != false) {
                this.databaseInterface = new MySQL(this);
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000e\u0005F\u0005\u001a\b\u0005\nWJ7@\u0016\rZ\u0003", "\b\u0001^\u0003@\f", "LMy", "df0d4d1458584993a0", 2957613675752470090L, "");
                if (HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"^UFVJXUZW\u001ag\u0010F\f\nS", "XQ^P\u0010\\", "\u001c\u001dy", "4b07de26320341a59", 2989985031218410095L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"S_^K\u0003HUU_XU\u0003FV\f\u001e[@[IB\u0004G\u0016\u001e*`[I2QE@", "R\b\nQTS\u0001\u0006\u0002\u0006QZ\u0004\u0000TU\u000bR\u0000", "\u0018|Y\u0004\u0014Q\u001f\\R^WMcG\u0010Y]T\u000by\u001c)_\u0004F\u0003\u001c\\Q\u000bW\u0018`DGZ^W^", "0e3eb35782fb4d9295f92e64", 8857914237621977925L, "\u9f66", 387817286)) == -HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004ET\u0017\t\u0004\u000bTK6M\u0017_W\u0002", "\t\u0000]RM\r", "MLz", "e53596d506ad4941a20b3f18", 5052453809796381699L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r\\\u001aX\u001a\u0007\u0007]\n\u0007X\u0014VWLY@\t\u001b\u0016U\u0013GLqb\t\u001bf\u0003AB", "\u0000Z\b\u0000\u000f\u0001ST\u0000T\u0003\u0001V\u0000\u000f\u0007\tRR", "J.[UO\u0003M\u000eP\f\u0005\u00161GK\u000b_TY+Hx\u000bU\u0014X\u001e\u000e\u0003_\u0005\u001cb\u0016\u0013Z\f\u0005\u000f", "b11493a33dd54b", 1964943509337849206L, "\ue680", -1443961184))) {
                    return;
                }
            } else {
                this.databaseInterface = new SQLite(this);
            }
            try {
                if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[UO\u0002LQQT\\Q\u0002B\\\r\u001aPJ_MA\u0000D\u0012\u001a+k_McU\u0017K", "XXq(\u000fX}XTX}", "\u001c}\u0011;", "448ac96e2b6f42a", 2226326219480314892L, this.databaseInterface.connect() ? 1 : 0) == false) break block24;
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZGT\u001c\u0001@^^ZA\u001b!@\\\b\\G", "RPGq\f[FZ_Pf\u0006[S\u0006G", "\u001d\u001c\u007f]\u0011R\u001aWF^^\nA\u0018\u0000Z^ZT[\u0001\u001d&][\u0010\\YP&Z\\^T\u000bSfP\\VP\u0017\u000e", "5e32c7e193f74", 2738934790394926300L).sendMessage(llllIIIII[lIIIIlIlIl[24]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"_BTJWE[[ZD\u001ewES^YG", "WUG'Z^C__UcP^\\PB", "\u0018\u0019\u007f\u000bGW\u001fRF[[\\D\u0017V_^UQ^\u0007K \u000b^F\\\\Ur_U^Q\r\\cU\n\u0000UC\u000b", "013d58c8562a4dfbabf7", 6991856562264736727L).sendMessage(llllIIIII[lIIIIlIlIl[25]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"_BU\u001bQE[[[D\u001eqE\u000fXYF", "WUFv\\^C_^UcV^\u0000VB", "\u0018\u0019~ZAW\u001fRG[[ZDKP__\tQ^\\\u001a{Z^@]\\Ut_\\_QV\u0000cU[QUE\u000b", "07253d811c6a42c68780007", 4813664790480405457L).sendMessage(llllIIIII[lIIIIlIlIl[26]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"YDP\u001a\u0007C]]^B\u0018'C]\u000e_C", "QSCw\nXEY[Se\u0000XR\u0000D", "\u001e\u001f{[\u0017Q\u0019TB]]\fB\u0019\u0006YZ[WX\u0002\u001b%[X\u0016XZS{Y_ZW\bReSZPSJ\r", "6874e6f232d24e68962e61d", 3825076583859451707L).sendMessage(llllIIIII[lIIIIlIlIl[27]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\f\u0011\u0001\u0018[\u0016\b\b\u000f\u0017M{\u0016[R\n\u0012", "\u0004\u0006\u0012e\\\u0011\u0015\u0006\u0014", "KJ*YK\u0004L\u0001\u0013\b\bP\u0017\u001fj\u0006\u0014F\u0006\u0011\u000b", "cbf6900baad245", 5169524027484199675L).getPluginManager().disablePlugins();
                return;
            }
            catch (Exception exception) {
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\t\u0014PKU\u0013\r\r^\u0012Hu\u0013Z\\\u000fC", "\u0001\u0003C&X\b\u0015\t[\u00035R\bUR\u0014", "NO{\nE\u0001I\u0004B\r\r^\u0012\u001eT\tZ\\\u0007\b\u0007J \n\bDX\n\u0003z\t\bZ\u0007\rU5\u0003\u000b\u0001\u0003K]", "f97e71ce5e4545a58", 7207105795271443930L).sendMessage(llllIIIII[lIIIIlIlIl[28]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\n\u0017\u0004M\u0001\u0010\u000e\u000e\n\u0011K!\u0010^\b\f\u0017", "\u0002\u0000\u0017 \f\u000b\u0016\n\u000f\u00006\u0006\u000bQ\u0006\u0017", "ML/\f\u0011\u0002J\u0007\u0016\u000e\u000e\n\u0011\u001a\u0000\n\u000eX\u0004\u000b\u0006L!\f\u000b\u0010\f\t\u0000{\n\u000e\u000e\u0004\fQ6\u0000\r\u0007\u0000J^", "e8ccc5bc6a8a4120a6a", 477131283373801454L).sendMessage(llllIIIII[lIIIIlIlIl[29]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\\A\u0003\u001eWFXX\rG\u001dwF[^Z\u0010", "TV\u0010sZ]@\\\bV`P]TPA", "\u001b\u001a(_GT\u001cQ\u0011XX\\G\u001fV\\\t]R]\u0001\u001f&_]F\u000b_Vr\\\u000e\tR\u000bT`V^TVC\b", "31d050ec7a2c4841852c", 4557168480394188607L).sendMessage(llllIIIII[lIIIIlIlIl[30]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZG_K\u0001@^^QA\u001b!@\\\b\\L", "RPL&\f[FZTPf\u0006[S\u0006G", "\u001d\u001ct\n\u0011R\u001aWM^^\nA\u0018\u0000ZUZT[VJq\n[\u0010WYP Z\u000bUT\\SfP\u000b\u0001P\u0011\u000e", "5c8ec72f9f9347d8a36792", 6257150025068609512L).sendMessage(llllIIIII[lIIIIlIlIl[31]]);
                HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VK\u0006\u0019RLRR\bM\u0017rL\b[P\u0015", "^\\\u0015dUKO\\\u0013", "\u0011\u0010-XB^\u0016[\u0014RRYMLc\\\u0013\u0015\\K\n", "99a70c1cbacb43a", 8757724181929406461L).getPluginManager().disablePlugins();
                return;
            }
        }
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004B\u0005\u0016\t\u0004\u000bSK6L\u0017[V\u0002", "\t\u0000Z\u0003L\r", "ML}", "ea4d822307a74d16", 7747855116643146944L, "");
        if (null != null) {
            return;
        }
        this.databaseInterface.createTables();
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[WY\u0017\u0002@]]XP]\u0002N\\\r\u0016\\JSACXFJ\u0016+gSAoY\u0013G", "TT}p\u000fTqTXqq", "\u0010q\u001dc", "8849c94ad3d84", 6397109350060545751L, (int)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0011RMV\u0016\b\b\\\u0017MW\f[R\nR@\u0011\u0002\u0010\n\u000b\rMR\\\u000f\u0006\u001e%\rY\u0006'Z\r\u0005\n\u0004\u0016B\u0002D\\\f\r", "\u0004\u0006A![\f\u000f\u0006T\r", "K/_\u0002B\u0002L\u000fT\r\u0004\u001b0AF\n[RXJ>", "c05c45ddd37d41", 1561694458537380370L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"S_[\u0019PHUUZXUPFR_\u001e^D[IEV@D\u001eye[IbQDE", "WUBt^^VYQ", "\u0018\u0019zXCW\u001fRC[[XD\u0018R_XQYWGESCY^X\u001fV\\\\S\u0019v[[UsXYV\\W@DQD^_[\u000b", "05671726b2bd4d049be2", 2595093163502628573L, (Object)this), llllIIIII[lIIIIlIlIl[32]])) != false) {
            this.updateConnection();
        }
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0000\f_HT\u001b\u0006\u0006^\u000b\u0006T\u0015\u0007[MZ\u0011\b\u001a\u0011\u0007\u0014\u0015M}a\b\u001ac\u0002GA", "\u000f\u000f{/Y\u000f*\u000f^\u000f*", "K*\u001b<", "c42f5bf5314e", 7257445248125039587L, (int)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SXCQ\u001eUXWR\u0017jDK^^^", "\\H@Q\\Jp^[VKUzVC\\", "\u0011u_QFX\u0016UTW^\u001fjCBP[P\u0002\u0010>", "965007daf1c74e60b4", 8999961926943225961L, this.minecraftVersion, llllIIIII[lIIIIlIlIl[33]])) != false) {
            HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\r\u0010T\u001bR\u0017\t\tZ\u0016Lr\u0017R[\u000bG", "\u0005\u0007Gv_\f\u0011\r_\u00071U\f]U\u0010", "JK\u007fZB\u0005M\u0000F\t\tY\u0016\u0016S\r^T\u0003\f\u0002\u001a%Z\fC\\\u000e\u0007'\r]^\u0003\b]1\u0007[Q\u0007\u0016Y", "bd3509f0e3aa4015b570", 1947093655964435157L).sendMessage((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"]V@\u0004\u001c[VYQ\u0019dFEQ\\P", "AVZ\u0010WxQ", "\u001f{\\\u0004DV\u0018[WYP\u001dxZXRUL\f\u001e-\u000f\u0000\u0013V\u001dZVYV\u0018fBE\bVP\f", "716e28a5ed0244c599", 574615338471488354L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQ\u0013\u0007\u0017\\Q^\u0002\u001ecMBXWW'DY\\V\u0003@", "Q@\u0015\u0003WT", "\u0018|\u000f\u0007OQ\u001f\\\u0004^W\u0016cEKY\u000bV\u000b\u0019~\fS\u0010Q\u0016\tQ^P\u001fa\u0011B[_Wr\u0013\u000f\\SUE^", "07ef912216cb4f04b9", 3904684577116827771L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\b\u0003APH\u000e\u0003\fPL1\u0012\u0010^\b\u0005uB\u000b\u000e\u0002T\u0014", "\u0003\u0012GT\b\u0006", "J.]P\u0010\u0003M\u000eV\f\u0005I-U\f\u0007TCYK*[\u0007G\u0003I[\u0003\f\u0006McC\u0010\u000fY\u0005 DX\u000e\u0005\u0007\u0013\f", "ba71f7f03aa842ae8155c74", 4915099168839067428L, new StringBuilder(), ChatColor.YELLOW), llllIIIII[lIIIIlIlIl[34]])));
        }
        HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\n\u0017Q\u001bV\u0010\u000e\u000e_\u0011Kv\u0010\b_\fB", "\u0002\u0000Bv[\u000b\u0016\nZ\u00006Q\u000b\u0007Q\u0017", "MLzZF\u0002J\u0007C\u000e\u000e]\u0011LW\n[\u000e\u0004\u000b\u0000\u001a'Z\u000bGY\t\u0000v\n\u000e[\u0004\n\u00076\u0000[Q\u0000G^", "e5654cdcad2241cd99", 4046376052793850210L).sendMessage(llllIIIII[lIIIIlIlIl[35]]);
        this.topManager = new TopManager(this);
        PluginManager pluginManager = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[WXLY@]]YP]YN\\V\u0016]JSAE\u0003@\u0011\u0016pfSAoY\u0016F", "_]A1]JN]G", "\u0010\u0011y\rJ_\u0017Z@SSQL\u0016k]GO]J\t", "885b892dc783408f9a", 9206116852608859464L, (Object)this).getPluginManager();
        this.scoreboardManager = new ScoreboardManager(this);
        pluginManager.registerEvents((Listener)this.scoreboardManager, (Plugin)this);
        this.menuManager = new MenuManager(this);
        pluginManager.registerEvents((Listener)this.menuManager, (Plugin)this);
        this.itemManager = new ItemManager(this);
        pluginManager.registerEvents((Listener)this.itemManager, (Plugin)this);
        pluginManager.registerEvents((Listener)new GameListener(this), (Plugin)this);
        pluginManager.registerEvents((Listener)new SpectatorListener(this), (Plugin)this);
        pluginManager.registerEvents((Listener)new StorageListener(this), (Plugin)this);
        pluginManager.registerEvents((Listener)this.hologramManager, (Plugin)this);
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VZ^\u001eVMPP_]PVC\\Y\u001b[J^L\u0011Q\u0014C\u001b\u007f`^LoT\u0017@", "YYzy[Y|Y_||", "\u001d|\u001aj", "583079fe426f4a08899757", 3197847967589805337L, (int)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0006\n_\u0017Y\u001d\u0000\u0000^\r\u0000Y\u0013]VKZK\u000e\u001cEX@JK\u007fS\b\u0000}\u0004\\S\u0002WJ", "\f\u0016pLV\u0002\u0000\u0000_\n\u0001]", "MLh", "e0298822f30c46fa904", 1139640290138302249L, this.gameManager)) != false) {
            pluginManager.registerEvents((Listener)new BungeeListener(this), (Plugin)this);
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SX\u0012\u0007\u0019UXW\u0003\u0017jCK\nY^", "U\\\n\u0001CQ", "\u0011\u0010-", "98df7c432dd040a2b", 7167183705579129330L, "");
            if ((0x9A ^ 0x9E) <= -HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[PO\u0007\u0019]P_^\u001fbCC\fYV", "]TW\u0001CY", "\u0019\u0018p", "1e9f7e47873647968f140", 2574005110617397520L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZV[\u001e\u0000A\\\\ZQ\\\u0000O\\\u000f\u0017^JR@CQFC\u0017)eR@4X\u0014E", "[\u0001\u000f\u0004WZ\b\u000f\u0007\u000fXY\r\nW\\\u000eX\t", "\u0011u\\Q\u0017X\u0016UWW^NjM\u0013PX^\u0002p\u001d|^QO\u0000\u0019UX\r^IeMFPW^\u000b", "9c60a94f2f8f460", 6329176289578141711L, "\u2402", -816962526))) {
                return;
            }
        } else {
            pluginManager.registerEvents((Listener)new SetupListener(this), (Plugin)this);
            pluginManager.registerEvents((Listener)new SignListener(this), (Plugin)this);
            pluginManager.registerEvents((Listener)new LobbyListener(this), (Plugin)this);
        }
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"VK\u0006JWLRR\bM\u0017VVTXX\u000f]\u0017iU\u0011^\rWv\u000eTTTWP", "J\\\u0015!M\\ZL\u0015VK", "\u0011u\u000e\u0016R\u0016[L\nRPA\u0016ZZT\fXW]\u0016'V\tTT\u000f]|M\\W\u0014MVK\u0002\u00102", "95ad5994bf054", 6029120828277032903L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0000\fT\u001bP\u001b\u0006\u0006U\u000b\u0006P\u0015\u0003_MQ\u0015\b\u001aDTAFMyj\b\u001a1\u0002\u0013J", "\u0004\u0006Mv^\u000e\u000e\u0002W\u0007", "K/STG\u0002L\u000fX\r\u0004\u001e0\u0012C\nW\u0001XJ\u007fZARLSL\b\b\u000f\u0017NZ\f^\u000b\u0002\rQ\u001a3\n\u0016\u0001P\r \t\u000e\u000b\u0002\rQ]", "cf951f3a70e24f", 2692084208529323021L, (Object)this, llllIIIII[lIIIIlIlIl[36]]), new SetupCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"WJ^\u001dWMSSPL\u0016VWUXYW\\\u0016hZFQZVvVUURVV", "K]MvM][MMWJ", "\u0010tVAR\u0017ZMRSQA\u0017[ZUTYV\\\u0019pY^UTW\\}K]QLLYJ\u0003\u0011e", "8393586263164e89b", 443066898158933018L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0007\u000b]\u001d\u0003\u001c\u0001\u0001\\\f\u0001\u0003\u0012U\fJXC\u000f\u001d@RE@J*c\u000f\u001d4\u0005GC", "\u0003\u0001Dp\r\t\t\u0005^\u0000", "L(ZR\u0014\u0005K\bQ\n\u0003M7D\u0010\r^W_M{\\ETK\u0000E\u000f\u000f\n\u0010\u001aS\u000bZ]\u0005\nW\u001c4\u000f\u0011\u0004Y\n'_\t\u000e\u0005\nW\u000b", "dc03b075c18e456b", 1992531801573743606L, (Object)this, llllIIIII[lIIIIlIlIl[37]]), new JoinCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[FUH\u0003A__[@\u001a\u0002[\f\fU\\\u0005\u001adZ\u0013Q\u000fZ\"]YYVZ\u0002", "GQF#\u0019QWAF[F", "\u001cx]\u0014\u0006\u001bVAY_]\u0015\u001b\u0002\u000eY_\u0000ZP\u0019%Y\u000bY\u0000\\PqOQ\u0005G@Y\u0013\u000f\u001d0", "472faa6fce76471fb5483", 8886012937581357921L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"UYU\u0017\u0000NSST^S\u0000@\u0006\u000f\u0018P\u0010]OEX@J\u0018)k]OaW\u0016K", "QSLz\u000e[[WVR", "\u001ezRX\u0017W\u0019ZYXQNe\u0017\u0013_V\u0004\r\u001f~V@^\u0019\u0003M]]_BK[Y_\u000eWX]\u0016fZCQQXu\f[[WX]X", "6689ac2d5f5b4003aed", 4994363231505762919L, (Object)this, llllIIIII[lIIIIlIlIl[38]]), new LeaveCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"WJTOSMSSZL\u0016RW\\\\Y]U\u0016h\r\u0014\u0006\bVr\\UU\u0002VP", "K]G$I][MGWJ", "\u0010t\\\u0013V\u0017ZMXSQE\u0017R^U^PV\\N\"\u000e\fUP]\\}\u001b]WFL\u000eC\u0003\u00117", "8c3a11a41be3422f95f5ff", 4654819458404140176L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"S_\f\u001dVHUU\rXUVF\u0007Y\u001e\t\u0011[IFRC@\u001e\u007f2[IoQ\u0014\u0012", "WU\u0015pX]]Q\u000fT", "\u0018|\u000bRAQ\u001f\\\u0000^W\u0018c\u0016EY\u000f\u0005\u000b\u0019}\\CT\u001fU\u0014[[QDI\u0002_\\\u000fQ^W\u001c`TE_\b^s\r]UQ^WY", "08a37b1f8bfe43e29893a6aa", 4799927118318812919L, (Object)this, llllIIIII[lIIIIlIlIl[39]]), new LangCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"VK\u0002OQLRR\fM\u0017PV\f^X\u000b\u0005\u0017i\n\u0014\u0001\bWp\nTT\u0004W\\", "J\\\u0011$K\\ZL\u0011VK", "\u0011u\n\u0013T\u0016[L\u000eRPG\u0016\u0002\\T\b\u0000W]I\"\t\fTR\u000b]|\u001d\\[\u0010M\t\u0013\u0002\u00107", "9eea3af8d71144e892", 5981066055493760700L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0000\f]\u001c\u0004\u001b\u0006\u0006\\\u000b\u0006\u0004\u0015\u0004\u000bMX\u0012\b\u001aBSGAM-c\b\u001a1\u0002\u0013C", "\u0004\u0006Dq\n\u000e\u000e\u0002^\u0007", "K/ZS\u0013\u0002L\u000fQ\r\u0004J0\u0015\u0017\n^\u0006XJy]GUL\u0007E\b\b\u000f\u0017NS\fX\f\u0002\rV\u001d3\n\u0016\u0001Y\r \u000e\u000e\u000b\u0002\rVZ", "cf02ea5a25a0", 6830541001348570666L, (Object)this, llllIIIII[lIIIIlIlIl[40]]), new TitleCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XE\u0006LPB\\\\\bC\u0019QX\t_V\u000f\u0000\u0019g\\\u0017W\u000bYq\u000eZZSY\u0001", "DR\u0015'JRTB\u0015XE", "\u001f{\u000e\u0010U\u0018UB\n\\^F\u0018\u0007]Z\f\u0005YS\u001f!_\u000fZS\u000fSrJR\u0006\u0014C_\u0016\f\u001e4", "72ab2d0ea6244c81ba77e2", 2500412045503931290L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZVXHWA\\\\YQ\\WO\u0001X\u0017]\u0017R@\u0015\u0007\u0010\u0015\u0017~fR@gXFF", "^\\A%YTTX[]", "\u0011u_\u0007@X\u0016UTW^\u0019j\u0010DP[\u0003\u0002\u0010.\t\u0010\u0001\u0016T@RRYM\u001bVV\u000f\tXW\u0002Ii\\LW\\Wz\u000bT]XW\u0002_", "905f6db4e3504a0786", 8457938886732524940L, (Object)this, llllIIIII[lIIIIlIlIl[41]]), new StartCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"WJ\u0004\u0019ZMSS\nL\u0016[W[UY\rR\u0016hYBR^V{\fUUPVV", "K]\u0017r@][M\u0017WJ", "\u0010t\fE_\u0017ZM\bSQL\u0017UWU\u000eWV\\\u001atZZUY\r\\}I]Q\u0016LZD\u0003\u0011a", "81c786527767495dad4", 7730303130339218827L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[W\u000fLW@]]\u000eP]WNPX\u0016\nFSAC\u0003F\u0011\u0016~1SAoYG\u0011", "_]\u0016!YUUY\f\\", "\u0010t\b\u0003@Y\u0017T\u0003V_\u0019kADQ\fR\u0003\u0011x\rF\u0005\u0017T\u0017SSQL\u001a\u0001WYXYV\u0006MhTM_\u000bV{ZUUYV\u0006\u000e", "88bb654565b440", 5483524865571767583L, (Object)this, llllIIIII[lIIIIlIlIl[42]]), new MainCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"]@\u0003\u001aRGYY\rF\u001cS]\t]S\n\u0000\u001cb]AV]\\s\u000b__W\\\u0005", "AW\u0010qHWQG\u0010]@", "\u001a~\u000bFW\u001dPG\u000fY[D\u001d\u0007__\t\u0005\\V\u001ew^Y_Q\nVwNW\u0002\u0011F^\u0016\t\u001bb", "26d40d1a34454cd49", 662093383089183570L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"P\\\t\u001fUKVV\b[VUEPZ\u001d\fFXJ\u0016P\u0013B\u001d|7XJnRA\u0017", "TV\u0010r[^^R\nW", "\u001b\u007f\u000ePBR\u001c_\u0005]T\u001b`AFZ\nR\b\u001a-^\u0013V\u001cV\u0011XXPG\u001c\u0007\\\fXR]U\u001ecUF^\r]pZ^TR]U\u000e", "39d145a3c1d7423", 5947561876935335663L, (Object)this, llllIIIII[lIIIIlIlIl[43]]), new SpectateCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\r\u0010V\u0018U\u0017\t\tX\u0016LT\r[Z\u0003_RL2\\CW_\ft^\u000f\u000fR\fT", "\u0011\u0007EsO\u0007\u0001\u0017E\r\u0010", "J.^DPM\u0000\u0017Z\t\u000bCMUX\u000f\\W\f\u0006\u001fu_[\u000fV_\u0006'K\u0007SD\u0016_DYK`", "b316760010f44f1aade", 7205966797740567717L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"UY_HWNSS^^SW@\u0007X\u0018Z\u0011]OD\u0007A\u0015\u0018~a]O4WGA", "QSF%Y[[W\\R", "\u001ezX\u0007@W\u0019ZSXQ\u0019e\u0016D_\\\u0005\r\u001f\u007f\tA\u0001\u0019TG]]\nB\u001aQY^\u000fWX\u0002If\u000fC\u0004[Xu\r[\u000eWX\u0002Y", "6c2f6b3562c1401abd84e", 7601975156160267698L, (Object)this, llllIIIII[lIIIIlIlIl[44]]), new PointsCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\r\u0010TO\u0001\u0017\t\tZ\u0016L\u0000\r[\u000e\u0003]RL2^\u0014U\b\f \\\u000f\u000fR\fR", "\u0011\u0007G$\u001b\u0007\u0001\u0017G\r\u0010", "J.\\\u0013\u0004M\u0000\u0017X\t\u000b\u0017MU\f\u000f^W\f\u0006\u001d\"]\f\u000f\u0002]\u0006'K\u0007UF\u0016]DYK7", "b33ac62681b24", 5019823924433814386L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0001\r^OU\u001a\u0007\u0007_\n\u0007U\u0014RZL[D\t\u001b\u0013\u0000\u0016\u0012L|`\t\u001b3\u0003\u0010@", "\u0005\u0007G\"[\u000f\u000f\u0003]\u0006", "J.Y\u0000B\u0003M\u000eR\f\u0005\u001b1CF\u000b]PYK(\u000e\u0016\u0006MVF\t\t\r\u0016MP\r\tZ\u0003\f\u0005N2\b\u0017\u0003Z\f!X\u000f\t\u0003\f\u0005\f", "bd3a47db3f7746c0", 3581567239633163628L, (Object)this, llllIIIII[lIIIIlIlIl[45]]), new RoomCommand(this));
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"YD\u0003\u0016ZC]]\rB\u0018[Y\tUW\n\u0000\u0018f\\MWQX{\u000b[[SX\u0001", "ES\u0010}@SUC\u0010YD", "\u001ez\u000bJ_\u0019TC\u000f]_L\u0019\u0007W[\t\u0005XR\u001f{_U[Y\nRsJS\u0006\u0011B_\u0016\r\u001fn", "62d88d0ef9ef4d12b0d701b", 1734704081298094406L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0006\n\bH\u0002\u001d\u0000\u0000\t\r\u0000\u0002\u0013T\rK\rB\u000e\u001cO\u0007J\u0015K+6\u000e\u001c`\u0004\u0014\u0016", "\u0002\u0000\u0011%\f\b\b\u0004\u000b\u0001", "M)\u000f\u0007\u0015\u0004J\t\u0004\u000b\u0002L6E\u0011\f\u000bV^Lt\tJ\u0001J\u0001\u0010\u000e\u000e^\u0011I\u0006\nU\\\u0004\u000b\u0002I5[\u0010P\f\u000b&^\bZ\u0004\u000b\u0002\n", "e7efc18f0ab14b87b42c7a76", 4203184124048853883L, (Object)this, llllIIIII[lIIIIlIlIl[46]]), new ReviveCommand(this));
        new HSkyWarsAPI(this);
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYO\u0005OTYV^\u0016k\u0015JZ\u000f_", "T]W\u0003\u0015P", "\u0010\u0011p", "899da3b7919541978500d4f", 6305206735502954885L, "");
        new Updater(this);
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"RYD\u0003\u001cTYVU\u0016kFJ\u000b\\_", "T]\\\u0005FP", "\u0010\u0011{", "852b2baaecd94", 839720916387325554L, "");
        Object object2 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u000e\u0013\u0004\u0016U\u0014\n\n\n\u0015Ou\u0014Z\\\b\u0017", "\u0006\u0004\u0017{X\u000f\u0012\u000e\u000f\u00042R\u000fUR\u0013", "IH/WE\u0006N\u0003\u0016\n\n^\u0015\u001eT\u000e\u000e\\\u0000\u000fS\u0017tW\u000fD\f\r\u0004p\u000e\\\u000e\u0000YU2\u0004V\\\u0004AZ", "a3c871714d18", 6625899594754009278L);
        Object object3 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\b\u0003\u0014\u0000\u001b\u000e\u0003\f\u0005L1A\u0010\f[\u0005 \u0010\u000b\u000e\u0005\u0004\u0013", "\u0003\u0012\u0012\u0004[\u0006", "J.\b\u0000C\u0003M\u000e\u0003\f\u0005\u001a1\u0011G\u000b\f\u0002YK-\u000b\u0000\u0017\u0003\u001a\u000e\u0003\f_Mf\u0016\u0010\b\u000b\u0005 \u0014\b\u000e\\\u0007JY", "b8ba5ea59f264de", 5774928572429332139L, new StringBuilder(), llllIIIII[lIIIIlIlIl[1]]);
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VZZ\u001b\u0003MPP[]P\u0003C\u0001\f\u001b_\u0017^L\u0016T\u0013F\u001b*d^LoT\u0010D", "YY~|\u000eY|Y[||", "\u001d|\u001eo", "5875bdab262b469", 2104826730318458816L, (int)HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"WJ\u0006\u001e\u0004MSS\bL\u0016\u0005W\u000f\u0000Q\u0006\u0014JY\u0010Y\u000b^\u0016\u0000\bT]\u001f~\r\r]'\u000eV^YWMCYE\bWV", "_]\u0015r\tWT]\u0000V", "\u0010t\u000bQ\u0010Y\u0017T\u0000V_Ik\u0015\u0014Q\u000f\u0006\u0003\u0011>", "81a0fadd0baf42e09ed45c", 6107312005822082056L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0005\tZ\u001dW\u001e\u0003\u0003[\u000e\u0003W\u0010RXH_D\r\u001fFRC@H~d\r\u001f3\u0007KD", "\u0001\u0003CpY\b\u0000\u000fP", "NO{\\D\u0001I\u0004B\r\r_\u0012\u0018U\tYQ\u000f\u0001DAPG\u000fYYI\u0000\r\n\\\u0018 X[\u0003%\\]\u0000\r\u0001\u0011E\u0007\u0012^\t\n]", "fd736719063247e6b2a0f", 5866733982658813328L, (Object)this), llllIIIII[lIIIIlIlIl[47]])) != false) {
            string = llllIIIII[lIIIIlIlIl[48]];
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000b\u0000CR\u0017\r\u0000\u000fRO2M\u0013\bW\u0006", "\r\u0004[TM\t", "IH|", "aa539a8efa9f4f818", 1818301447429987701L, "");
            if (((26 + 156 - 151 + 140 ^ 66 + 4 - -55 + 18) & (24 + 68 - 52 + 98 ^ 90 + 26 - -57 + 1 ^ -HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"XS\u0013V\u001a^S\\\u0002\u001ca@@\rZU", "^W\u000bP@Z", "\u001a\u001b,", "25e74d964aff472", 1730269280401344292L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"P\\U\u001bXKVVT[VXE\u0003W\u001dP\u0015XJNTKF\u001dqkXJcR\u0017K", "Q\u000b\u0001\u0001\u000fP\u0002\u0005\t\u0005R\u0001\u0007U\u000fV\u0000\u0007\u0003", "\u001b\u007fRTOR\u001c_Y]T\u0016`\u0012KZV\u0001\bz\u0010ySTEX\u0017_RZTJkGK\u000f]T\u000e", "34859f9ec490", 1806603074537037901L, "\u3a30", 1373911568)))) > 0) {
                return;
            }
        } else {
            string = llllIIIII[lIIIIlIlIl[49]];
        }
        object2.sendMessage((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"XSAU\u0018^S\\P\u001caB@\u000fXU", "DS[AS}T", "\u001a~]U@S\u001d^V\\U\u0019}\u0004\\WT\u0012\t\u001bt^YBS\u0019[S\\\u0006\u001dcC@Q\bU\t", "2a746f80eafd4e7e99bf1", 8191690056842474058L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000e\u0005D\u0002H\b\u0005\nUJ7\u0012\u0016\r\b\u0003p\u0011\r\b\\\u0006J", "\u0005\u0014B\u0006\b\u0000", "L(X\u0002\u0010\u0005K\bS\n\u0003I7\u0010\u0014\r\\\u0003_Mt\tY\u0015\u0005I^\u0005\n\u0001KkF\u0016Q\n\u0003&\u0016\n\b\u0002\u0001\u0014\t", "df2cfd88ba70438a9b314ba", 820067647740844702L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQBQ\u001a\\Q^S\u001ec@BXZWvDY\\SUE", "Q@DUZT", "\u0018|^QBQ\u001f\\U^W\u001bcEFYZV\u000b\u0019{ZVFQ\u001bXQ^_\u001f`@B^_WrEY\\\\UJ\u000f", "08404173e83e40", 1350213532748530117L, object3, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[PBUO]P_S\u001fb\u0015C\b\u000fV", "E^aD\u0011TCrUBT", "\u0019\u0018x^\u0000GP\u001eXP_\u0006\u001e2\u0015C]\u000fV\n", "1e44aad87fcc4ff", 7540065369106669572L, string)), llllIIIII[lIIIIlIlIl[50]])));
        HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u000e\u0013UHU\u0014\n\n[\u0015Ou\u0014_\\\bF", "\u0006\u0004F%X\u000f\u0012\u000e^\u00042R\u000fPR\u0013", "IH~\tE\u0006N\u0003G\n\n^\u0015\u001bT\u000e_Y\u0000\u000fUIr\t\u000fD]\r\u0004p\u000e__\u0000_P2\u0004\b\u0002\u0004AZ", "a32f741208dc47eebfc6d", 7885907495696947767L).sendMessage(llllIIIII[lIIIIlIlIl[51]]);
        HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"WJ\u0002J\u0007MSS\fL\u0016'M[\u000eQ\u0011", "_]\u0011'\nVKW\t]k\u0000VT\u0000J", "\u0010\u0011)\u000b\u0017_\u0017Z\u0010SS\fL\u001f\u0006W\b]YVSKt\u000bV\u0016\nT]sW\b\bYYTk]\n\u0000]B\u0003", "80ede07ee4604", 5199050555437587680L).sendMessage((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"^U@\u0005\u0017XUZQ\u001agMF^WS", "BUZ\u0011\\{R", "\u001cx\\\u0005OU\u001bXWZS\u0016{USQUC\u000f\u001d|\u000eQ\u0012U\u0016ZUZT\u001b1BFYYS\u000f", "436d970bdfde4aff90f187d", 2169866554781876775L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\b\u0003CP\u001a\u000e\u0003\fRL1@\u0010^Z\u0005wB\u000b\u000e\u0000T\u0016", "\u0003\u0012ETZ\u0006", "J._PB\u0003M\u000eT\f\u0005\u001b1CF\u000b[PYK([\u0005G\u0003\u001bY\u0003\fQM2A\u0010\rY\u0005 DX\u000eR\u0007D\u000e", "b65147daf8464d", 1958247039091401541L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XSN\u0002\u001c^S\\_\u001caF@\n\\Uz\u0016[^V\u0006@", "SBH\u0006\\V", "\u001a~R\u0002DS\u001d^Y\\U\u001da\u0017@[V\u0004\t\u001b~\tS\u0015S\u001dTS\\^\u001deL@[\rUp\u0016\n^]WK\u0003", "298c2c266e314da5a4", 2882038817462737241L, new StringBuilder(), llllIIIII[lIIIIlIlIl[52]]), HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0011\u0001\u0016\u0004\u0016\b\b\u000f\u0017M\u0016\u000fC\u0001\n\b\u00183\u000fF_ZV'\u0003\u0015\u0000\u0011Y\u0013G\u000f\f]p\n\u000f]", "\u0004\u0006\u0012n\u0003\u0011\u0010\n\t\r", "KJ*R\u0007\u0015\u0002L\n\u0002\r\u0001Le\u0012\u0011\u000fX\u0004X", "c0f8f63392e44e05", 6732944485849211194L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"TX\u000e\u001bPORR\u000f_RPAQ_\u0019\u000bG\\N\u0011T\u0014F\u0019y0\\NaV\u0016\u0010", "PR\u0017qTDTE\nGCXXZ", "\u001f\u001e/ZCP\u0018U\u0016\\\\XC\u001bA[\u0016S^YIe\n@PX\rsRET\u0016\nG\u0012]XYs\\[S\f", "76c514fd0bdf4faabb4d7", 1070293204203914779L, (Object)this)))));
        HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u000b\u0016\u0003O[\u0011\u000f\u000f\r\u0010J{\u0011^R\r\u0010", "\u0003\u0001\u0010\"V\n\u0017\u000b\b\u00017\\\nQ\\\u0016", "LM(\u000eK\u0003K\u0006\u0011\u000f\u000fP\u0010\u001aZ\u000b\tX\u0005\n\u0001N&\u000e\nJ\u000b\b\u0001&\u000b^\t\u0005\u000bQ7\u0001\u000f\u0005\u0001\u0017_", "deda95e35d1f49ad96b4", 7800004753922125076L).sendMessage((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZQNRL\\Q^_\u001ec\u0016B[\fW", "FQTF\u0007\u007fV", "\u0018|RR\u0014Q\u001f\\Y^WM\u007fP\bU[F\u000b\u0019/Y\u0002EQMTQ^U\u001f5LB\n\\W\u000b", "0283b2cf20314e3486f62d", 605550914717040531L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007G\u0002K\n\u0007\bVH5\u0011\u0014\r\u000b\u0001s\u0011\u000f\nU\u0006C", "\u0007\u0016A\u0006\u000b\u0002", "N*[\u0002\u0013\u0007I\nP\b\u0001J5\u0010\u0017\u000f_\u0003]O}\tP\u0015\u0007J]\u0007\b_I5E\u0014X\n\u0001$\u0016\n\n\\\u0003J\n", "f81ced1f1bfb4a", 6618725548628573635L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQBQ\u001d\\Q^S\u001ecGB]]WvAY\\QUG", "Q@DU]T", "\u0018|^QEQ\u001f\\U^W\u001cc@AYZS\u000b\u0019yZTFQ\u001cXQ^V\u001f6@B\\ZWrEY\\UUC\u000f", "0140345e15ee49aea65223", 862395403187922560L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004C\u0000\u001b\t\u0004\u000bRK6A\u0017_[\u0002wC\f\tP\u0004F", "\u0004\u0015E\u0004[\u0001", "M)_\u0000C\u0004J\tT\u000b\u0002\u001a6BG\f[Q^Lx\u000bU\u0017\u0004\u001aY\u0004\u000bUJ1A\u0017]X\u0002'\u0014\b\tV\u0000@\u000e", "e25a564bc99a472", 953127508695302447L, new StringBuilder(), llllIIIII[lIIIIlIlIl[53]]), HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[WX\u001e\u0007@]]YP]\u0007N\u0001\b\u0016]\u0017SAEQ@C\u0016\u0013AQTKt\u000fV]\\\u0017]", "_]Ae\u0015]JvTU]", "\u0010\u0011yZ\u0007NY\u0017YYV\u0001\u00177\u0012J\\\n_\u0003", "8e50fd2fbfc04", 5616606795538886159L, object)), llllIIIII[lIIIIlIlIl[54]])));
        HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"XE\u0002L\u0006B\\\\\fC\u0019&BZ\u000f^\u0011", "PR\u0011!\u000bYDX\tRd\u0001YU\u0001E", "\u001f\u001e)\r\u0016P\u0018U\u0010\\\\\rC\u001e\u0007X\b\\VYSMt\rY\u0017\n[RuXZ\bVYUdR\f\u0006RD\f", "76ebd1776b984bf08b1d", 4147621139563110282L).sendMessage(llllIIIII[lIIIIlIlIl[55]]);
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"S_Y\u001c\u0004HUUXXU\u0004FP\u000b\u001e\\F[I\u0013S\u0016A\u001e-g[IdQJG", "\\\\}{\t\\y\\Xyy", "\u0018y\u001dh", "0342e5d88c1a484f8d61c2d", 1420584977928104870L, (int)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0002\u000e^\u0019\u0002\u0019\u0004\u0004_\t\u0004\u0002\u0017P\rO[F\n\u0018EV@DO\u0016G\b\r\u0017\u0012GZ\u0006]AO4GS\u0000M\u0004K", "\b\u0012fG\u0007\u0000\u0015\u0004", "IHi", "a937c527b1d641b9acafa9", 2229351305636499865L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r_\u001d\u0005\u001a\u0007\u0007^\n\u0007\u0005\u0014S\nLZE\t\u001bGRB@L\u0011F\u000b\u000e\u001b\u0011H[\u0005_BL7CW\u0003A\u0007G", "\u0005\u0007Fz\n\u0011\u0016\u0003\\\u0001\u0007", "JK~P\u000b\u000fM\u0003J\u0007\u0007\b\nS\u0005\u0014WXM\nCXID\u0003\u0016AM\u0017A\u000bT\u001d\u0011@_\u0005\rG\u001c7E\u0006TF\u0007\u0010\r", "b523d608c6fa4a108778a", 9163428442004686394L))) != false) {
            HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"]@S\u0018PGYY]F\u001cpGRY[@", "UW@u]\\A]XWaW\\]W@", "\u001a\u001bxY@U\u001dPAYY[F\u0016Q]YTS\\U\u0019rY\\A[^W{]\\YS_]aWXRWJ\t", "28462911ea1943", 6775952082853576846L).sendMessage((String)HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZQGPL\\Q^V\u001ec\u0016BX\fW", "FQ]D\u0007\u007fV", "\u0018|[P\u0014Q\u001f\\P^WM\u007fS\bURE\u000b\u0019-[\u0000GQM]Q^T\u001fcEB\b_W\u000b", "0311b1a019bd4a40", 8409578480905108391L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\b\u0003\u0010W\u001c\u000e\u0003\f\u0001L1F\u0010Z\\\u0005$F\u000b\u000e\u0005S\u0013", "\u0003\u0012\u0016S\\\u0006", "J.\fWD\u0003M\u000e\u0007\f\u0005\u001d1G@\u000b\bTYK-\\\u0000@\u0003\u001d\n\u0003\f\u0001Me\u0012\u0010\b]\u0005 C_\u000e\u0002\u0007\u0014]", "bff623a620be4a978bd3", 4441155981894036031L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SX\u0014V\u001dUXW\u0005\u0017jGKP]^ LPU\u0005R\u0013", "XI\u0012R]]", "\u0011u\bVEX\u0016U\u0003W^\u001cjMAP\f^\u0002\u0010-]\u0000AX\u001c\u000eXWV\u00165\u0016K\bW^{B^UU\\CY", "91b739af171040c889", 534155807008736007L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[PNR\u0019]P__\u001fbCC\u000fYVz\u0013X]\u0005V\u0013", "PAHVYU", "\u0019}RRAP\u001e]Y_V\u0018b\u0012EXV\u0001\n\u0018-Y\u0000EP\u0018TP_\u0001\u001e2LC\b\bVsFZ]\u0002T\u0014\u0003", "1f837faa660c4", 714063157706652443L, new StringBuilder(), llllIIIII[lIIIIlIlIl[56]]), HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"UY\t\u001eXNSS\b^SX@\u0000W\u0018\f\u0016]O\u0012Q\u0017C\u0018L\u0010_ZJE\u0012\rQ\n\u0011\u0018c@TW\u0010S\u0016", "QS\u0010|XEBS\u0000`SKE\fVX", "\u001e\u001f(ZX@W\u0019\bWX^\u00196MD\r\u000bQ\r", "6dd09eebee234160bea3", 7187216348041737960L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"UY_\u0016WNSS^^SW@SX\u0018ZE]O\u0011Y\u0014K\u0018CF_ZHE\u0011[Q\tB\u0018cH\\W\u0012S\u0014", "QSFqXEBW\\US", "\u001e\u001f~[Y[\u0019WJSSZ^SW@WX\u0019^\u0015S\u001fOWDA\u0019C\u0012_\r\u001dE\u0016_QYL\u0017c\u0016R\u0007FSD\r", "6f2866fab8da433c9e3", 5743399103820999962L))), llllIIIII[lIIIIlIlIl[57]])));
            HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VKV\u001e\u0007LRRXM\u0017'LY\u000ePE", "^\\Es\nWJV]\\j\u0000WV\u0000K", "\u0011\u0010}_\u0017^\u0016[DRR\fM\u001d\u0006V\\_XW\u0002\u001f%_W\u0016^U\\vV\\\\X\bVj\\^T\\G\u0002", "9510e2f1624747", 2495483801757064214L).sendMessage(llllIIIII[lIIIIlIlIl[58]]);
        }
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0002\u000e^\u001bP\u0019\u0004\u0004_\t\u0004P\u0017\\_O[J\n\u0018@TEFOy`\n\u0018`\u0000@@", "\r\rz|]\r(\r_((", "I(\u001ao", "a73519729b364b28b2", 9136520807547033978L, pluginManager.isPluginEnabled(llllIIIII[lIIIIlIlIl[59]]) ? 1 : 0) != false) {
            this.placeholderapi = lIIIIlIlIl[2];
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"W[T\u001aRLQQU\\QRBP]\u001aQF_MCUFG\u001aRI]\u001a4XTZQ\\ZXPQFu4},V[_", "FQ^]@@QF", "\u001c\u001dc", "4d9435458b6f4a42b", 5141071237377329541L, (Object)new PlaceholderAPIHook(this));
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000b\u0000\u0010\u0004\u001e\r\u0000\u000f\u0001O2D\u0013^^\u0006", "\r\u0004\b\u0002D\t", "IH/", "a1fe07543c204af988c60a", 7722175323291007639L, "");
        }
        try {
            Metrics metrics = new Metrics((Plugin)this, lIIIIlIlIl[60]);
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"VZ\f\u001bWMPP\r]PWC\u0001X\u001b\t\u0017^LDTAF\u001bC\u0015\\Y\u0016FG\bR\\\u0010\u001bxPAGQVK", "TQ\u0005vCFAZ\fv]WG\u0010", "\u001dy\u0002Z[\u001aTM\u0004PY^P\u0005@P\u000fK]FXLDTGEN@AQY\u0018\u0012EZ\u0003ZA\u001axPLGQ\u0002F\u0011'@KAZX']TGAZ\u001fc", "58a56d37f55e478183b9c3e1", 6629761064871802696L, metrics, new Metrics.SimplePie(llllIIIII[lIIIIlIlIl[61]], () -> {
                String string;
                if (HSkyWars.llIIllIllII(this.gameManager.isBungeemode() ? 1 : 0)) {
                    string = llllIIIII[lIIIIlIlIl[155]];
                    "".length();
                    if ((60 + 74 - 66 + 81 ^ 15 + 98 - 42 + 74) < (162 + 76 - 122 + 63 ^ 31 + 98 - -20 + 34)) {
                        return null;
                    }
                } else {
                    string = llllIIIII[lIIIIlIlIl[156]];
                }
                return string;
            }));
        }
        catch (Exception exception) {
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\WFY\u001fCB_\\\u0018Z^QRXXW\u001bzY\u0001_\u0003J", "AWBVXXQ", "\u001ezZYGW\u0019ZQXQ\u001eeAC_^R\r\u001f0", "630815f680da4e9", 2003238997642587643L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[W\u000eK\u0007@]]\u000fP]\u0007N\u0000\b\u0016\u000b\u0016SA\u0016\u0004\u0013\u0016\u0016.0SAeY\u0016\u0010", "_]\u0017)\t__]\u0011", "\u0010\u0011/\u000f\u0007NY\u0017\u0016LQ\n\u0017\t\t_\u0004\fV_N)\u000e\u0002_\u0003\u0011\u0003", "82cefeadb7b249ea", 1418760187019472921L, (Object)this), HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SXC\u0003\u001eUXWR\u0017|HZT@M\\^W", "^\\A/UJJXR\\", "\u0011\u0010y\bQOX\u0016YXWW\u0016bDK\\_^\u0002", "955b01074fca49ccb26", 7427947036444079833L, exception));
        }
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQ\u0010PM\\Q^\u0001\u001ec\u0017BP\rW", "\\U\bV\u0017X", "\u0018\u0019/", "0ff1c98601df4771918e", 3469379570761716834L, "");
        if (((0x6F ^ 0x5C) & ~(0x33 ^ 0)) > 0) {
            return;
        }
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0002\u000e\\\u001bW\u0019\u0004\u0004]\t\u0004W\u0017\u0003XOY\u0015\n\u0018OTJFO~b\n\u0018b\u0000JB", "\u0006\u0004EfS\u0013\u0017\u0004C", "IH}ZD\u0006N\u0003D\n\n_\u0015Ie\u0004C\u0010\u0004\u0013\u0003", "a5156f88451e43c1", 5079761293124876465L, (Object)this).getScheduler().runTaskLater((Plugin)this, () -> {
            RegisteredServiceProvider registeredServiceProvider;
            if (HSkyWars.llIIllIllII(pluginManager.isPluginEnabled(llllIIIII[lIIIIlIlIl[151]]) ? 1 : 0)) {
                this.globalParty = lIIIIlIlIl[2];
                this.partyAPI = PartyAPI.getInstance();
                System.out.println(llllIIIII[lIIIIlIlIl[152]]);
            }
            if (HSkyWars.llIIllIllII(pluginManager.isPluginEnabled(llllIIIII[lIIIIlIlIl[153]]) ? 1 : 0) && HSkyWars.llIIlllIlII(registeredServiceProvider = this.getServer().getServicesManager().getRegistration(Economy.class))) {
                this.economy = (Economy)registeredServiceProvider.getProvider();
                System.out.println(llllIIIII[lIIIIlIlIl[154]]);
            }
            this.isLoader = lIIIIlIlIl[2];
        }, 20L);
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"^UDWHXUZU\u001ag\u0012F\r\bS", "XQ\\Q\u0012\\", "\u001c\u001d{", "4926fd91aee3", 7269904061986046805L, "");
        HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r\\KX\u001a\u0007\u0007]\n\u0007X\u0014VWLY@\t\u001bD\u0004A\u0016Lqb\t\u001b1\u0003EB", "\u0007ZPR\bZWTRU\u0003\u0000VU_\u0003P\u000b[P", "JKg", "bf1e93376a1244be8abb", 7633365759506325199L);
    }

    public void reloadMessages() {
        this.messagesEn.reload();
        this.messagesEs.reload();
    }

    public Util getUtil() {
        return this.util;
    }

    public HConfiguration getPerks() {
        return this.perks;
    }

    public static void 6ecd12a90c8() {
        try {
            String string;
            Object object = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"RY\u0010S\u0017TYV\u0001\u0016{UY\u0011J", "^W\u0014|XU]", "\u0010t\fSOY\u0017T\u0007V_\u0016k\u0016KQ\b\u0005\u0003\u0011/X\u0002DY\u0016\nYVV\u0017w\nY\u0010\u0011\u0003", "81f29bc4f5124ce08", 2962695464975504946L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VZ\fH\u0000MPP\r]P\u0000CS\u000f\u001b\tE^LO\u0007J\u0015\u001b)2^L4T\u0016\u0012", "W\rXRWV\u0004\u0003P\u0003TY\u0001\u0005WPYW\u0005", "\u001dy\u000b\u0007\u0017T\u001aY\u0000[RNfB\u0013\\\u000fQ\u000e|\u0011*R\u0007C\u0000NYT\rRK2AJ_[R]", "5cafa68def3e4524880c9fa", 4118752630571899056L, "\u0cef\u391f\ua2ae\u6401\u0cab\u3910\ua2bd\u6414\u0cab\u392b\ua28a\u642c", -2075259771));
            Class[] classArray = new Class[0x60D & 0xFFFFC881];
            classArray[0x7010 & 0xFFFF84A0] = String.class;
            Object[] objectArray = new Object[0x17 & 0xFFFFA5A9];
            objectArray[0xFFFF9000 & 0x40E0] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"Q]\u000e\u0018UJWW\u000fZWUDQZ\u001c\u000bGYK\u0015W\u0010E\u001c|0YK2SJ\u0010", "P\nZ\u0002\u0002Q\u0003\u0004R\u0004S\f\u0006\u0007\u0002W[U\u0002", "\u001a~\tWBS\u001d^\u0002\\U\u001ba@F[\rS\t{Kz\bWDUL^S\u000bU\u00170F\u0010]\\U\r", "2ec644b86f8a", 832632513248029255L, "\u83be\u390a\ua2ac\u6410\u83a5\u3944\ua2f7\u644f\u83b7\u390e\ua2b1\u644e\u83b2\u3917\ua2aa\u6405\u83b5\u390a\ua2b4\u6405\u83b7\u3915\ua2ab\u644e\u83a2\u3911\ua2f7\u645f\u83a3\u390d\ua2bd\u6412\u8389\u3917\ua2bc\u645d\u83ef\u394f\ua2ea\u6453\u83e4", 1335198678);
            Object object2 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"]VCUL[VYR\u0019E\u0007QX\u0007TA\u001atX\\GFFB\u0001AXE", "YRB}\fDCV[TR", "\u001fly^\u0003AV\u0018YVY\u0005\u0018{\u0000]PWC\f\u001bxXUA\u0003\u001a[V\u000fPMzUXQTC\u000f", "7a54b42bacc74d46b", 3073695387016750804L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"_T\u0017\u0000LYT[\u0006\u001bv\u000eTA\u0011", "RP\u0015\"\r[FA\u0013@V\u0016Z@", "\u001dn-\u000b\u0003CT\u001a\rT[\u0005\u001aq\u000eT\u0012A\u000e\u001ct\u000bY\u0017TM\rT[\u0004\u001aB\u0004STWVAN\"Z\rF\u0017\u0013@VFZ\u0011\u000e", "5caab2806bd042b692aacc3", 3400713368481144244L, object, classArray), objectArray);
            Object object3 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"^UOU\u0016XUZ^\u001aF]R\u000f]WMMyQD\\_P", "]ZO[SQ", "\u001cxSUNU\u001bXXZS\u0017{\u0001RQZ\u0017\u000fo|^QBU\u0017UUZP\u001bx[^U\u0000@\u000f\u001dx^VBV\u0016XU\rS\u0018{V^\u0006W@\u000f", "47948c0701674e18b", 9150596521678302106L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004@TH\t\u0004\u000bQK&\n\u0004\u0016\u0015", "\u0002\u0000Bx\u0003\u0011\r\nR", "M)\\T\u0010\u0004J\tW\u000b\u0002I6\u0011\u0014\fX\u0002^>-_\u0000C\u0004IZ\u0004\u000bUJsZ\u0004\u0012\u0016^Ly_\u0004D\u0004\u001dZ\u0004\u000b\u0002J@\u0000\u0003Y\u0000\u0006\u0011JxS\u0012\r\nR^", "e265fea00937", 3725283020783694539L, object, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W\b\u001b\u0005@]]\tP]\u0005NV\n\u0016\r@SAFTCF\u0016,6SA`YJ\u0016", "Z\u0000\\\u0001R[\t\u000eT\u000eY\\\f\u0000R]]R\b", "\u0010t\u000fT\u0012Y\u0017T\u0004V_KkG\u0016Q\u000bT\u0003q\u0018y[TN\u0005JTYY_\u00176LCZV_\u000e", "87e5d3187a4749c9b609985", 2978146465674952409L, "\u3947\u390e\ua2bd\u640e\u396b\u3911\ua2b6\u640e\u394d\u391d\ua2ac\u6409\u3947\u3910", 1289828648), (Class[])new Class[0x1820 & 0x401]), object2, (Object[])new Object[0xFFFFA86C & 0x5412]);
            Object object4 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"^U\u0015Q\u001aXUZ\u0004\u001aFQR\u000fQW\u0017MyQ\u0016X\rT", "SQ\u0017bQ@AF\r`MDQ", "\u001c\u001d/ZUBU\u001b\u000fUZS\u001b XU\u0010\u0010\u000f", "45c04cb0ec67499eb2", 8621573162528492132L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XS\u0015X\u0016^S\\\u0004\u001cqTS\u0010K", "UW\u0017t]FZ]\u0007", "\u001a~\tXNS\u001d^\u0002\\U\u0017a\u0017J[\r\u0004\ti\u007fSROS\u0017\u000fS\\_\u001dt\u000fS@\u0010\t\u001buSSNS\u0017\u000fS\\\u0004\u001dJWTU\u0006QF\u001dt\u0006LZ\f\u0007\t", "28c98c374999473aa4df67", 418318986456549869L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SX\u0014YLUXW\u0005\u0017v\u0000S\\\u0001M", "^\\\u0016{\u000eXJJ", "\u0011\u0010.R\u0003OX\u0016\u000eXW\u0005\u0016z\u000eX\u0011J\u0002", "9fb8b9feca84436e9", 6104345608613903895L, object2), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W[\u0019\u0000@]]ZP]\u0000NS\u000f\u0016^ESAOVJD\u0016)eSAdYCE", "Z\u0000\u000f\u0003W[\t\u000e\u0007\u000eYY\f\u0005W]\u000eW\b", "\u0010t\\V\u0017Y\u0017TWV_NkB\u0013QXQ\u0003q\u0011{RVN\u0000\u0019TY]_\u001eeLJ_V_\f", "8367a681f91f47f", 5865949121952377321L, "\u61f8\u390e\ua2bd\u640e\u61d4\u3911\ua2b6\u640e\u61f2\u391d\ua2ac\u6409\u61f8\u3910", 585523607), (Class[])new Class[0x20F1 & 0x10A]));
            Class[] classArray2 = new Class[0x2209 & 0xFFFF8895];
            classArray2[0xFFFFDA22 & 0x15] = Integer.TYPE;
            Object[] objectArray2 = new Object[0xFFFFE001 & 0x149];
            objectArray2[0x1600 & 0xFFFFA911] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"^UGYJXUZV\u001a}\n@W\u0003QC", "BU]M\u0001{R", "\u001c}\u0018t\u000eUBU\u001eXU\nS\u001d-ZEWSQA\u0003", "4418d2344e03445a90f", 7303900825946465493L, 0x6E64 & 0x5EB2);
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"^UAX\u0017XUZP\u001aF\\RU\\WC\u0017yQLQW]", "]ZAVRQ", "\u001cx]XOU\u001bXVZS\u0016{[SQTM\u000fotSYOU\u0016[UZW\u001b|U^]Z@\u000f\u0010u^QBQ\u0018XUWS\u001f{VS\\W@\u000f", "407999839c9e45369", 3698465342631457790L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQ\u0010\u0005\u001a\\Q^\u0001\u001esXQ\u0010G", "WU\u0012)QDX_\u0002", "\u0018|\f\u0005BQ\u001f\\\u0007^W\u001bc\u0017FY\b\u0004\u000bk)\u000e\u0004\u0012Q\u001b\nQ^U\u001f'\nQ\u0016\u0010\u000b\u0019(\u000eQDQ\u001d\nQ^\u0004\u001f@UV\b\u0006SD\u001f)\u0003@X\f\u0002\u000b", "02fd4ced63f94ea9a", 7723166260415954477L, object4, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\rT\u001c\u0004\u001a\u0007\u0007U\n\u0007\u0004\u0014V\u000bLQ@\t\u001b\u0014S\u0011AL-j\t\u001be\u0003JJ", "\u0000Z\u0000\u0006S\u0001ST\bT\u0003]V\u0000S\u0007\u0001RR", "J.SS\u0013\u0003M\u000eX\f\u0005J1G\u0017\u000bWTY+J~\tS\u0014\u0004\u0016\u000e\u0003\\\u0005\u0017j\u0016\u0011Z\f\u0005\t", "b292e3c8062d456bb821f", 8584573057345843203L, "\u140f\u391b\ua2ac\u6423\u1413\u3910\ua2b6\u6405\u141f\u390a\ua28c\u6409\u1411\u391b\ua2b7\u6415\u1408", -819850116), (Class[])classArray2), object3, (Object[])objectArray2);
            Object object5 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"]V\u0014S\u001c[VY\u0005\u0019t^V\u0017A", "QX\u0010|SZR", "\u001f{\bSDV\u0018[\u0003YP\u001dd\u0010@^\f\u0003\f\u001e/X\u0002DV\u001d\u000eVYP\u0018!\u000eV\u0010\u0017\f", "77b22dcbf6a7425198b", 5563808555619003672L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[\fKXLQQ\r\\QXBWW\u001a\tA_MA\u0004D\u0016\u001aq2_MfU\u0010\u0012", "V\fXQ\u000fW\u0005\u0002P\u0002U\u0001\u0000\u0001\u000fQYS\u0004", "\u001cx\u000b\u0004OU\u001bX\u0000ZS\u0016gFK]\u000fU\u000f}\u001f)\\\u0004BXNXU_SM2@D[ZS^", "41ae926ba98646b7", 6996179955886460712L, "\u4298\u391f\ua2ae\u6401\u42dc\u3917\ua2b7\u644e\u42b0\u390b\ua2be\u6406\u4297\u390c\ua2bd\u6404\u42a0\u391b\ua2b9\u6404\u4297\u390c", -1858845966));
            Object object6 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"YREW\u001c_R]T\u001dp^REA", "U\\AxS^V", "\u001b\u007fYWDR\u001c_R]T\u001d`B@Z]Q\b\u001a\u007f\\R@R\u001d_R]V\u001cr_R@E\b", "31362631678741b18b17a", 5732291768923034880L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"Q]XLQJWWYZWQDT^\u001c]BYKN\u0003K\u0011\u001cxfYKfSAF", "P\n\fV\u0006Q\u0003\u0004\u0004\u0004S\b\u0006\u0002\u0006W\rP\u0002", "\u001a~_\u0003FS\u001d^T\\U\u001faEB[[V\t{\u0010.S\u0003DQ\u001a^S_U\u001cfFKX\\UY", "215b0193af2a46a2b2", 7811810280701117091L, "\u0370\u391f\ua2ae\u6401\u0334\u3917\ua2b7\u644e\u0353\u3910\ua2a8\u6415\u036e\u392d\ua2ac\u6412\u037f\u391f\ua2b5\u6432\u037f\u391f\ua2bc\u6405\u0368", -386989286));
            Class[] classArray3 = new Class[0x4C49 & 0xFFFF83B1];
            classArray3[0x40A & Short.MIN_VALUE] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"SX\u0017T\u0018UXW\u0006\u0017zZX\u0016E", "_V\u0013{WT\\", "\u0011u\u000bT@X\u0016U\u0000W^\u0019j\u0011DP\u000f\u0002\u0002\u0010z_WCX\u0019\rXWT\u0016s\rXE\u0016\u0002", "93a56e60ecaa49e", 3028163779158488296L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\r[JV\u001a\u0007\u0007Z\n\u0007V\u0014WYL^A\t\u001bF\u0005C\u0017L\u007fe\t\u001bg\u0003\u0013E", "\u0000Z\u000fP\u0001\u0001ST\u0007T\u0003\u000fV\u0001\u0001\u0007\u000eSR", "J.\\\u0005A\u0003M\u000eW\f\u0005\u00181FE\u000bXUY+\u0018([\u0005\u0014V\u0019\u000e\u0003^\u0005Ne\u0016C[\f\u0005_", "b06d721a60e84", 6108456686332785854L, "\u1c48\u391f\ua2ae\u6401\u1c0c\u3917\ua2b7\u644e\u1c6b\u3910\ua2a8\u6415\u1c56\u392d\ua2ac\u6412\u1c47\u391f\ua2b5", -1006035934));
            Object[] objectArray3 = new Object[0x2911 & 0x63];
            objectArray3[0x601 & 0x1022] = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\f\u0007NQO\n\u0007\b_H\u0014\u0004\u0000\n\u0004\u0005LH+\u0003\u0016X\rT", "\u000f\bN_\n\u0003", "N*RQ\u0017\u0007I\nY\b\u0001N)\u0004\u000b\u0003[\u0012]=.Z\u0003F\u0007NT\u0007\bRI\u007fZ\f\u0007\u0005\u0012]\u0019|\fT\u0010T\u0017\n\u0007\b\u0001\u001a)\u0004Z\u0003\u0005\u0012]", "f580afb06c5b4f53b60", 5015145870853569322L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000b\u0000\u0014VK\r\u0000\u000f\u0005O\"\t\u0000\u0015\u0016", "\u0006\u0004\u0016z\u0000\u0015\t\u000e\u0006", "I-\bV\u0013\u0000N\r\u0003\u000f\u0006J2\u0012\u0017\b\f\u0001Z:|]QA\u0000J\u000e\u0000\u000fPNz\u000e\u0000C\u0015ZH{]\u0000A\u0000\u0018\u000e\u0000\u000f\u0001NE\u0004\u0007[\u0003\u0002\u0015Nz\u0007\u0011\t\t\u0006Z", "a7b7ef097a964", 6120232894115631314L, object4, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W\fK\u0003@]]\rP]\u0003N]\f\u0016\tKSA\u0013\u0004\u0016\u0016\u0016*2SAeYC\u0012", "Z\u0000XQT[\t\u000eP\u000eYZ\f\u000bT]YY\b", "\u0010t\u000b\u0004\u0014Y\u0017T\u0000V_MkL\u0010Q\u000f_\u0003qM)\u000e\u0004N\u0003NTY\\_\u001e2L\u0016QV_^", "82aeb8d17ba74cf4aca6b", 2082242286436262037L, "\u60e7\u391b\ua2ac\u6429\u60ee\u390e\ua2ad\u6414\u60d3\u390a\ua2aa\u6405\u60e1\u3913", -1534173056), (Class[])new Class[0x388 & 0xFFFFE851]), object3, (Object[])new Object[0x1203 & 0xFFFFA800]);
            Object object7 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002\u0014P\u001f\u000f\u0002\r\u0005M\u0011T\u0005XT\u0000\u0016\u001a \f\nB\u0010C\u0016R\u0016\f\u0011", "\r\u0006\u0015x_\u0010\u0017\u0002\f\u0000\u0006", "K8.[P\u0015\u0002L\u000e\u0002\rVL{S\t\u0007W\u0017XM}\u000eP\u0015PM\u000f\u0002[\u0004\u0016-\u0001\u000eQ\u0000\u0017\n", "c5b114d9298b4e03adc6", 145165148140100706L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQO\u0007J\\Q^^\u001es\bQC\u0017", "WUM%\u000b^CDKES\u0010_B", "\u0018ku\f\u0005FQ\u001fUQ^\u0003\u001fs\bQJC\u000b\u0019|\fQ\u0010QKUQ^\u0006\u001fF\\V\\USDI%_\u000fC\u0015KESD_\u0013\u000b", "0a9fd004750a4f", 5226590649113790554L, object6, classArray3), objectArray3);
            Class[] classArray4 = new Class[0xC41 & 0x2011];
            classArray4[0x661 & 0x2090] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\f\u0007B\u0002L\n\u0007\bSH%\u000e\u0007J\u0011", "\u0000\tF-\u0003\u000b\u0003", "N*^\u0002\u0014\u0007I\nU\b\u0001M5M\u0010\u000fZ^]O-\t\u0000\u0015\u0007MX\u0007\b^IrX\u0007\u0012J]", "f94cb9a103f64f", 7640875812600206392L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TX\b\u001f\u0003ORR\t_R\u0003AV\f\u0019\r@\\N\u0011P\u0014B\u0019*6\\N4V\u0016\u0016", "U\u000f\\\u0005TT\u0006\u0001T\u0001VZ\u0003\u0000TR]R\u0007", "\u001f{\u000fP\u0014V\u0018[\u0004YPMdG\u0010^\u000bT\f~O}\fPA\u0003J[V\rPK6C\u0014ZYP\n", "7ce1b3fdffae421b", 1268336000238129559L, "\ued23\u391f\ua2ae\u6401\ued67\u3917\ua2b7\u644e\ued1b\u391b\ua2b9\u6404\ued2c\u390c", -1331892919));
            Object[] objectArray4 = new Object[0x51 & 0x2189];
            objectArray4[0xFFFFA006 & 0x920] = object7;
            Object object8 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"XSDWO^S\\U\u001c@\u0004T]\u0004QF\u001fq]WEMDG\u0002F]@", "\\WE\u007f\u000fAFS\\QW", "\u001ai~\\\u0000DS\u001d^S\\\u0006\u001d~\u0003XWRF\t\u0010zSWD\u0000\u001d^S_UJ}PSTQF\r", "2126a19ec1d24", 4698523678364913936L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"]VNSL[VY_\u0019t\u000eV\u0010\u0011", "PRLq\rYDCJBT\u0016X\u0011", "\u001fltX\u0003AV\u0018TVY\u0005\u0018 \u000eVK\u0010\f\u001exXUDVMTVY^\u0018F]QX\u0006TC\u001dqXWDMJBT\u0017XK\f", "7982bc447b95463", 164576276341855209L, object5, classArray4), objectArray4);
            while ((string = (String)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\WFP\u001dZWXW\u0018DVP_VUD\u001d{SBYYU", "_XF^XS", "\u001ezZPEW\u0019ZQXQ\u001cyQYSSG\rmz[WGW\u001c\\WXS\u0019vR\\SPB\r\u0018}\\U@U\u001fZW]Q\u001byT[VUB\r", "64013369083d4", 2049765730452396176L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"XS\u0017\u0004J^S\\\u0006\u001cq\bSK\u0017", "UW\u0015(\u0001FZ]\u0005", "\u001a~\u000b\u0004\u0012S\u001d^\u0000\\UKaL\u0016[\u000f_\tiy\u000fT\u0013SK\rS\\P\u001d%\rSFK\t\u001b)\u000fSAS\u0018\rS\\_\u001dEWT\t]QF\u001d(\u0004\u0010ZW\u0005\t", "27aed85fb2c94e5ca899", 7767750560231661168L, object5, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"P\\]\u0019\u0004KVV\\[V\u0004EP\u000b\u001dXFXJ@VED\u001d-cXJaRBC", "Q\u000b\t\u0003SP\u0002\u0005\u0001\u0005R]\u0007\u0006SV\bT\u0003", "\u001b\u007fZV\u0013R\u001c_Q]TJ`A\u0017Z^R\bz\u001e{]VE\u0004\u001f_RXT\u001fcGE\\]T\f", "3607e570ad6849f59cc1bce", 5946348357357348384L, "\u23ac\u391b\ua2b9\u6404\u2392\u3917\ua2b6\u6405", 323429342), (Class[])new Class[0xFFFF90D8 & 0x2000]), object8, (Object[])new Object[0x10B1 & 0x50E])) != null) {
                if (HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"]V\u0017WL[VY\u0006\u0019d\u0016EX\fP", "RF\u0014W\u000eD~P\u000fXE\u0007tP\u0011R", "\u001f{\u000bW\u0014V\u0018[\u0000YPMdE\u0010^\u000fV\f\u001e<", "7aa6b1fb051b4c10bcf", 5376943871844717406L, string, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"Q]\t\u001f\u0005JWW\bZW\u0005DW\n\u001c\fAYKDPAB\u001c,7YKdSE\u0017", "P\n]\u0005RQ\u0003\u0004U\u0004S\\\u0006\u0001RW\\S\u0002", "\u001a~\u000eP\u0012S\u001d^\u0005\\UKaF\u0016[\nU\t{\u001a}YPD\u0005K^S]U\u00187FA[\\U\n", "23d1d237e141460b924557", 1116751898236767128L, "\u1f07\u3917\ua2b4\u640c", -1207230612)) == false) continue;
                Object object9 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"^UD\u0007\u0017XUZU\u001awUU\u0011J", "R[@(XYQ", "\u001cxX\u0007OU\u001bXSZS\u0016g\u0016K]\\\u0005\u000f\u001du\fX\u0010U\u0016^UZ\u0003\u001b'^UJ\u0011\u000f", "4d2f9b9d4935499ea56", 5629875779225940820L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W\\KQ@]]]P]QNR^\u0016YDSAA\u0004D\u0016\u0016xbSAeY\u0017B", "Z\u0000\bQ\u0006[\t\u000e\u0000\u000eY\b\f\u0004\u0006]\tV\b", "\u0010t[\u0004FY\u0017TPV_\u001fkCBQ_P\u0003q\u001f)\\\u0004NQ\u001eTY\\_JbLD^V_^", "821e076e6399", 121647582414652719L, "\u48a2\u391f\ua2ae\u6401\u48e6\u3912\ua2b9\u640e\u48af\u3950\ua28b\u6419\u48bb\u390a\ua2bd\u640d", 1810254024));
                Class[] classArray5 = new Class[0xFFFF885B & 0x1401];
                classArray5[0x8B & 0x2320] = Integer.TYPE;
                Object[] objectArray5 = new Object[0xFFFF8219 & 0x4C21];
                objectArray5[0x88 & 0x1102] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"^UOW\u001cXUZ^\u001a}\\@SUQK", "BUUCW{R", "\u001c}\u0010zXUBU\u0016XU\\S\u0019{ZMSSQ\u0016\r", "449626d90b3245a", 6664753713575348092L, 0x47 & 0xFFFFC475);
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"]V\u0010QM[VY\u0001\u0019E\u0006Q[\u0006T\u0012\u0019zRLXWT", "^Y\u0010_\bR", "\u001f{\fQ\u0015V\u0018[\u0007YPLxU\tR\u0005C\fltZYFVL\nVYP\u0018{\u0004]]TC\f\u0019|]VAVI[VYP\u0018xUZRTC\f", "77f0c78466fa4b6d8c966b6", 7907133454853626073L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000b\u0000\u0013\u0003O\r\u0000\u000f\u0002O\"\r\u0000D\u0012", "\u0006\u0004\u0011&\u0004\u0002\r\u0000\u0017\u0004\u0005,\u0004C\t\u000e\u0001", "I-\u000f\u0003\u0017\u0000N\r\u0004\u000f\u0006N2C\u0013\b\u000bPZ:)\b\u0004\u0014\u0000N\t\u0000\u000fTN{\t\u0000\u0016DZH.\b\u0000E\u0000\u001c\t\u0000\u000fPNA\u0004\u0007\u000eR\u0002\u0015N/\u0000\u0015\tX\u0001Z", "a3eba7e8c4f2454490ab99", 8264917707485160485L, object9, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TXZL\u0004ORR[_R\u0004AU\u000b\u0019_C\\N\u0012\u0003\u0017\u0011\u0019-d\\NaVJD", "U\u000f\u000eVST\u0006\u0001\u0006\u0001V]\u0003\u0003SR\u000fQ\u0007", "\u001f{]\u0003\u0013V\u0018[VYPJdD\u0017^YW\f~L.\u000f\u0003A\u0004\u0018[VXP\u0017dC\u0017YYPY", "767be0e8706842658f8c", 8987021332756001635L, "\u9a42\u3906\ua2b1\u6414", 1889704487), (Class[])classArray5), object9, (Object[])objectArray5);
            }
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XS\u0010\u0003\u0019^S\\\u0001\u001c@RTTRQ\u0012\u0016\u007fW\u0015\n\u000e\u0006", "[\\\u0010\r\\W", "\u001a~\f\u0003AS\u001d^\u0007\\U\u0018}Z]W\u0005L\ti-\b\u0000\u0014S\u0018\nS\\U\u001dy\u0004X\u0004[F\tK.XSDSI^SVU\u001d}P\b]QF\t", "22fb78a6534b", 3348486182263368163L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[PD\u0003\u001c]P_U\u001fr^P\u0012A", "VTF/WEY^V", "\u0019}X\u0003DP\u001e]S_V\u001db\u0015@X\\\u0006\nj)\b\u0004\u0014P\u001d^P_U\u001eq^P\u0016\u0012\n\u0018.\bPDP\u001d^P_\u0006\u001e@TW\u000e\u0004RE\u001e/WFY\u000eV\n", "122b2ae2594f418", 2495828182245397527L, object5, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"S_\tJSHUU\bXUSF\u0004\\\u001e\f\u0012[I\u0014\u0005\u0011\u0017\u001ez7[IaQE\u0017", "R\b]P\u0004S\u0001\u0006U\u0006Q\n\u0004R\u0004U\\\u0000\u0000", "\u0018|\u000e\u0005DQ\u001f\\\u0005^W\u001dc\u0015@Y\n\u0006\u000byJ(\t\u0005FSK\\QXW\u00187D\u0011\b^W_", "06dd2ac77d534", 2525047999720434160L, "\u5afc\u3912\ua2b7\u6413\u5afa", -180987233), (Class[])new Class[0x3002 & 0x5B0]), object8, (Object[])new Object[0x662 & 0xFFFFF011]);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public HConfiguration getItems() {
        return this.items;
    }

    private static String lIllllIIIII(String string, String string2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(Arrays.copyOf(MessageDigest.getInstance("MD5").digest(string2.getBytes(StandardCharsets.UTF_8)), lIIIIlIlIl[9]), "DES");
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(lIIIIlIlIl[3], secretKeySpec);
            return new String(cipher.doFinal(Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8))), StandardCharsets.UTF_8);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    public EventsManager getEventsManager() {
        return this.eventsManager;
    }

    public String text(Player player, String string) {
        String string2;
        boolean bl;
        String string3;
        boolean bl2;
        String string4;
        boolean bl3;
        String string5;
        boolean bl4;
        String string6;
        boolean bl5;
        String string7;
        boolean bl6;
        boolean bl7;
        String string8;
        boolean bl8;
        Object object;
        HData hData;
        if (HSkyWars.llIIllIllII(this.placeholderapi ? 1 : 0)) {
            string = PlaceholderAPI.setPlaceholders((Player)player, (String)string);
        }
        if (HSkyWars.llIIlllIIII(hData = this.gameManager.getData(player))) {
            return string;
        }
        if (HSkyWars.llIIllIlllI(hData.getCache().isEmpty() ? 1 : 0)) {
            object = DataType.values();
            int n = ((DataType[])object).length;
            int n2 = lIIIIlIlIl[0];
            while (HSkyWars.llIIlllIIIl(n2, n)) {
                DataType dataType = object[n2];
                if (HSkyWars.llIIllIlllI(hData.getCache().containsKey(dataType.getIdentifier()) ? 1 : 0)) {
                    "".length();
                    if (null != null) {
                        return null;
                    }
                } else if (HSkyWars.llIIllIlllI(dataType.getType().equalsIgnoreCase(llllIIIII[lIIIIlIlIl[64]]) ? 1 : 0)) {
                    if (HSkyWars.llIIlllIIII(hData.getObject(dataType))) {
                        "".length();
                        if (((0x60 ^ 0x51) & ~(0x99 ^ 0xA8) ^ (9 ^ 0xD)) == "   ".length()) {
                            return null;
                        }
                    } else if (!HSkyWars.llIIllIlllI(dataType.getIdentifier().equalsIgnoreCase(llllIIIII[lIIIIlIlIl[65]]) ? 1 : 0) || !HSkyWars.llIIllIlllI(dataType.getIdentifier().equalsIgnoreCase(llllIIIII[lIIIIlIlIl[66]]) ? 1 : 0) || HSkyWars.llIIllIllII(dataType.getIdentifier().equalsIgnoreCase(llllIIIII[lIIIIlIlIl[67]]) ? 1 : 0)) {
                        string = string.replace(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[68]]).append(dataType.getIdentifier()).append(llllIIIII[lIIIIlIlIl[69]])), this.util.formatTime(hData.getInteger(dataType), hData.getString(DataType.LANG)));
                        "".length();
                        if (-" ".length() == " ".length()) {
                            return null;
                        }
                    } else if (HSkyWars.llIIllIllII(dataType.getIdentifier().equalsIgnoreCase(llllIIIII[lIIIIlIlIl[70]]) ? 1 : 0)) {
                        string = string.replace(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[71]]).append(dataType.getIdentifier()).append(llllIIIII[lIIIIlIlIl[72]])), this.util.intToK((int)hData.getDouble(DataType.EXPERIENCE)));
                        "".length();
                        if ("  ".length() > "  ".length()) {
                            return null;
                        }
                    } else if (HSkyWars.llIIllIllII(dataType.getType().equalsIgnoreCase(llllIIIII[lIIIIlIlIl[73]]) ? 1 : 0)) {
                        string = string.replace(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[74]]).append(dataType.getIdentifier()).append(llllIIIII[lIIIIlIlIl[75]])), this.decimalFormat.format(hData.getObject(dataType)));
                        "".length();
                        if ((0x34 ^ 0x6E ^ (0x1C ^ 0x42)) <= 0) {
                            return null;
                        }
                    } else {
                        string = string.replace(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[76]]).append(dataType.getIdentifier()).append(llllIIIII[lIIIIlIlIl[77]])), String.valueOf(hData.getObject(dataType)));
                    }
                }
                ++n2;
                "".length();
                if (((0x5E ^ 0xB) & ~(0x3B ^ 0x6E)) < "  ".length()) continue;
                return null;
            }
        }
        if (HSkyWars.llIIlllIlII(hData.getObject(DataType.ARENA))) {
            String string9;
            String string10;
            object = (Arena)hData.getObject(DataType.ARENA);
            String string11 = string.replace(llllIIIII[lIIIIlIlIl[78]], ((Arena)object).getGameID());
            String string12 = llllIIIII[lIIIIlIlIl[79]];
            if (HSkyWars.llIIllIllII(((Arena)object).isArenaType(ArenaType.TEAM) ? 1 : 0) && HSkyWars.llIIlllIlII(hData.getObject(DataType.TEAM))) {
                string10 = ((Team)hData.getObject(DataType.TEAM)).getName();
                "".length();
                if (" ".length() == 0) {
                    return null;
                }
            } else {
                string10 = llllIIIII[lIIIIlIlIl[80]];
            }
            String string13 = string11.replace(string12, string10);
            String string14 = llllIIIII[lIIIIlIlIl[81]];
            if (HSkyWars.llIIlllIlII(((Arena)object).getMostWanted())) {
                string9 = ((Arena)object).getMostWanted().getName();
                "".length();
                if (-" ".length() >= "   ".length()) {
                    return null;
                }
            } else {
                string9 = llllIIIII[lIIIIlIlIl[82]];
            }
            string = string13.replace(string14, string9).replace(llllIIIII[lIIIIlIlIl[83]], this.getMessages(hData.getString(DataType.LANG)).getString(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[84]]).append(((Arena)object).getArenaType().toString())))).replace(llllIIIII[lIIIIlIlIl[85]], ((Arena)object).getArenaType().name()).replace(llllIIIII[lIIIIlIlIl[86]], this.util.getSeconds(((Arena)object).getArenaTask().getGameTask(), lIIIIlIlIl[0])).replace(llllIIIII[lIIIIlIlIl[87]], this.util.getSeconds(((Arena)object).getArenaTask().getGeneralTask(), lIIIIlIlIl[0])).replace(llllIIIII[lIIIIlIlIl[88]], ((Arena)object).getName()).replace(llllIIIII[lIIIIlIlIl[89]], String.valueOf(((Arena)object).getMaxPlayers())).replace(llllIIIII[lIIIIlIlIl[90]], String.valueOf(((Arena)object).getPlayers().size()));
        }
        String string15 = string.replace(llllIIIII[lIIIIlIlIl[91]], String.valueOf(this.cagesManager.getPurchasedCages(hData).size())).replace(llllIIIII[lIIIIlIlIl[92]], String.valueOf(this.cagesManager.getCages().size())).replace(llllIIIII[lIIIIlIlIl[93]], this.cagesManager.getCage(hData.getString(DataType.CAGE)).getName());
        String string16 = llllIIIII[lIIIIlIlIl[94]];
        String string17 = hData.getString(DataType.LANG);
        double d = this.cagesManager.getPurchasedCages(hData).size();
        double d2 = this.cagesManager.getCages().size();
        if (HSkyWars.llIIlllIlIl(this.cagesManager.getPurchasedCages(hData).size(), this.cagesManager.getCages().size())) {
            bl8 = lIIIIlIlIl[2];
            "".length();
            if ("   ".length() == (0x62 ^ 0x3E ^ (0x64 ^ 0x3C))) {
                return null;
            }
        } else {
            bl8 = lIIIIlIlIl[0];
        }
        String string18 = string15.replace(string16, this.util.getProgressBar(string17, d, d2, bl8, lIIIIlIlIl[6])).replace(llllIIIII[lIIIIlIlIl[95]], String.valueOf(this.balloonManager.getPurchasedBalloons(hData).size())).replace(llllIIIII[lIIIIlIlIl[96]], String.valueOf(this.balloonManager.getBalloons().size()));
        String string19 = llllIIIII[lIIIIlIlIl[97]];
        if (HSkyWars.llIIlllIlII(hData.getString(DataType.CAGE)) && HSkyWars.llIIlllIlII(this.balloonManager.getBalloon(hData.getString(DataType.BALLOON)))) {
            string8 = this.balloonManager.getBalloon(hData.getString(DataType.BALLOON)).getName();
            "".length();
            if (((0x2B ^ 0x1C) & ~(0xA6 ^ 0x91)) != 0) {
                return null;
            }
        } else {
            string8 = llllIIIII[lIIIIlIlIl[98]];
        }
        String string20 = string18.replace(string19, string8);
        String string21 = llllIIIII[lIIIIlIlIl[99]];
        String string22 = hData.getString(DataType.LANG);
        double d3 = this.balloonManager.getPurchasedBalloons(hData).size();
        double d4 = this.balloonManager.getBalloons().size();
        if (HSkyWars.llIIlllIlIl(this.balloonManager.getPurchasedBalloons(hData).size(), this.balloonManager.getBalloons().size())) {
            bl7 = lIIIIlIlIl[2];
            "".length();
            if (" ".length() > (0x2B ^ 0x2F)) {
                return null;
            }
        } else {
            bl7 = lIIIIlIlIl[0];
        }
        String string23 = string20.replace(string21, this.util.getProgressBar(string22, d3, d4, bl7, lIIIIlIlIl[6])).replace(llllIIIII[lIIIIlIlIl[100]], String.valueOf(this.killEffectManager.getPurchasedKillEffects(hData).size())).replace(llllIIIII[lIIIIlIlIl[101]], String.valueOf(this.killEffectManager.getKillEffects().size()));
        String string24 = llllIIIII[lIIIIlIlIl[102]];
        String string25 = hData.getString(DataType.LANG);
        double d5 = this.killEffectManager.getPurchasedKillEffects(hData).size();
        double d6 = this.killEffectManager.getKillEffects().size();
        if (HSkyWars.llIIlllIlIl(this.killEffectManager.getPurchasedKillEffects(hData).size(), this.killEffectManager.getKillEffects().size())) {
            bl6 = lIIIIlIlIl[2];
            "".length();
            if ((0 + 64 - 19 + 129 ^ 152 + 86 - 160 + 93) <= 0) {
                return null;
            }
        } else {
            bl6 = lIIIIlIlIl[0];
        }
        String string26 = string23.replace(string24, this.util.getProgressBar(string25, d5, d6, bl6, lIIIIlIlIl[6]));
        String string27 = llllIIIII[lIIIIlIlIl[103]];
        if (HSkyWars.llIIlllIlII(hData.getString(DataType.KILLEFFECT)) && HSkyWars.llIIlllIlII(this.killEffectManager.getKillEffect(hData.getString(DataType.KILLEFFECT)))) {
            string7 = this.killEffectManager.getKillEffect(hData.getString(DataType.KILLEFFECT)).getName();
            "".length();
            if (-"  ".length() >= 0) {
                return null;
            }
        } else {
            string7 = llllIIIII[lIIIIlIlIl[104]];
        }
        String string28 = string26.replace(string27, string7).replace(llllIIIII[lIIIIlIlIl[105]], String.valueOf(this.soundManager.getPurchasedSounds(hData).size())).replace(llllIIIII[lIIIIlIlIl[106]], String.valueOf(this.soundManager.getSounds().size()));
        String string29 = llllIIIII[lIIIIlIlIl[107]];
        String string30 = hData.getString(DataType.LANG);
        double d7 = this.soundManager.getPurchasedSounds(hData).size();
        double d8 = this.soundManager.getSounds().size();
        if (HSkyWars.llIIlllIlIl(this.soundManager.getPurchasedSounds(hData).size(), this.soundManager.getSounds().size())) {
            bl5 = lIIIIlIlIl[2];
            "".length();
            if (((0x68 ^ 0x3A ^ (0xEC ^ 0xA6)) & (0xC3 ^ 0x9E ^ (0x39 ^ 0x7C) ^ -" ".length())) != 0) {
                return null;
            }
        } else {
            bl5 = lIIIIlIlIl[0];
        }
        String string31 = string28.replace(string29, this.util.getProgressBar(string30, d7, d8, bl5, lIIIIlIlIl[6]));
        String string32 = llllIIIII[lIIIIlIlIl[108]];
        if (HSkyWars.llIIlllIlII(hData.getString(DataType.SOUND)) && HSkyWars.llIIlllIlII(this.soundManager.getSound(hData.getString(DataType.SOUND)))) {
            string6 = this.soundManager.getSound(hData.getString(DataType.SOUND)).getName();
            "".length();
            if ((0xB1 ^ 0xB5) < "   ".length()) {
                return null;
            }
        } else {
            string6 = llllIIIII[lIIIIlIlIl[109]];
        }
        String string33 = string31.replace(string32, string6).replace(llllIIIII[lIIIIlIlIl[110]], String.valueOf(this.perkManager.getPurchasedPerks(hData).size())).replace(llllIIIII[lIIIIlIlIl[111]], String.valueOf(this.perkManager.getPerks().size()));
        String string34 = llllIIIII[lIIIIlIlIl[112]];
        String string35 = hData.getString(DataType.LANG);
        double d9 = this.perkManager.getPurchasedPerks(hData).size();
        double d10 = this.perkManager.getPerks().size();
        if (HSkyWars.llIIlllIlIl(this.perkManager.getPurchasedPerks(hData).size(), this.perkManager.getPerks().size())) {
            bl4 = lIIIIlIlIl[2];
            "".length();
            if (((3 ^ 0x5D) & ~(0xEF ^ 0xB1)) != 0) {
                return null;
            }
        } else {
            bl4 = lIIIIlIlIl[0];
        }
        String string36 = string33.replace(string34, this.util.getProgressBar(string35, d9, d10, bl4, lIIIIlIlIl[6]));
        String string37 = llllIIIII[lIIIIlIlIl[113]];
        if (HSkyWars.llIIlllIlII(hData.getString(DataType.PERK)) && HSkyWars.llIIlllIlII(this.perkManager.getPerk(hData.getString(DataType.PERK)))) {
            string5 = this.perkManager.getPerk(hData.getString(DataType.PERK)).getName();
            "".length();
            if (" ".length() < -" ".length()) {
                return null;
            }
        } else {
            string5 = llllIIIII[lIIIIlIlIl[114]];
        }
        String string38 = string36.replace(string37, string5).replace(llllIIIII[lIIIIlIlIl[115]], String.valueOf(this.tauntManager.getPurchasedTaunts(hData).size())).replace(llllIIIII[lIIIIlIlIl[116]], String.valueOf(this.tauntManager.getTaunts().size()));
        String string39 = llllIIIII[lIIIIlIlIl[117]];
        String string40 = hData.getString(DataType.LANG);
        double d11 = this.tauntManager.getPurchasedTaunts(hData).size();
        double d12 = this.tauntManager.getTaunts().size();
        if (HSkyWars.llIIlllIlIl(this.tauntManager.getPurchasedTaunts(hData).size(), this.tauntManager.getTaunts().size())) {
            bl3 = lIIIIlIlIl[2];
            "".length();
            if (((0x48 ^ 0x5B ^ (0x6A ^ 0x4A)) & (59 + 89 - 69 + 74 ^ 159 + 145 - 298 + 164 ^ -" ".length())) >= "   ".length()) {
                return null;
            }
        } else {
            bl3 = lIIIIlIlIl[0];
        }
        String string41 = string38.replace(string39, this.util.getProgressBar(string40, d11, d12, bl3, lIIIIlIlIl[6]));
        String string42 = llllIIIII[lIIIIlIlIl[118]];
        if (HSkyWars.llIIlllIlII(hData.getString(DataType.TAUNT)) && HSkyWars.llIIlllIlII(this.tauntManager.getTaunt(hData.getString(DataType.TAUNT)))) {
            string4 = this.tauntManager.getTaunt(hData.getString(DataType.TAUNT)).getName();
            "".length();
            if (-" ".length() != -" ".length()) {
                return null;
            }
        } else {
            string4 = llllIIIII[lIIIIlIlIl[119]];
        }
        String string43 = string41.replace(string42, string4).replace(llllIIIII[lIIIIlIlIl[120]], String.valueOf(this.trailManager.getPurchasedTrail(hData).size())).replace(llllIIIII[lIIIIlIlIl[121]], String.valueOf(this.trailManager.getTrails().size()));
        String string44 = llllIIIII[lIIIIlIlIl[122]];
        String string45 = hData.getString(DataType.LANG);
        double d13 = this.trailManager.getPurchasedTrail(hData).size();
        double d14 = this.trailManager.getTrails().size();
        if (HSkyWars.llIIlllIlIl(this.trailManager.getPurchasedTrail(hData).size(), this.trailManager.getTrails().size())) {
            bl2 = lIIIIlIlIl[2];
            "".length();
            if ("   ".length() <= -" ".length()) {
                return null;
            }
        } else {
            bl2 = lIIIIlIlIl[0];
        }
        String string46 = string43.replace(string44, this.util.getProgressBar(string45, d13, d14, bl2, lIIIIlIlIl[6]));
        String string47 = llllIIIII[lIIIIlIlIl[123]];
        if (HSkyWars.llIIlllIlII(hData.getString(DataType.TRAIL)) && HSkyWars.llIIlllIlII(this.trailManager.getTrail(hData.getString(DataType.TRAIL)))) {
            string3 = this.trailManager.getTrail(hData.getString(DataType.TRAIL)).getName();
            "".length();
            if ("  ".length() != "  ".length()) {
                return null;
            }
        } else {
            string3 = llllIIIII[lIIIIlIlIl[124]];
        }
        String string48 = string46.replace(string47, string3).replace(llllIIIII[lIIIIlIlIl[125]], String.valueOf(this.winEffectManager.getPurchasedWinEffects(hData).size())).replace(llllIIIII[lIIIIlIlIl[126]], String.valueOf(this.winEffectManager.getWinEffects().size()));
        String string49 = llllIIIII[lIIIIlIlIl[127]];
        String string50 = hData.getString(DataType.LANG);
        double d15 = this.winEffectManager.getPurchasedWinEffects(hData).size();
        double d16 = this.winEffectManager.getWinEffects().size();
        if (HSkyWars.llIIlllIlIl(this.winEffectManager.getPurchasedWinEffects(hData).size(), this.winEffectManager.getWinEffects().size())) {
            bl = lIIIIlIlIl[2];
            "".length();
            if ((0x87 ^ 0x83) <= 0) {
                return null;
            }
        } else {
            bl = lIIIIlIlIl[0];
        }
        String string51 = string48.replace(string49, this.util.getProgressBar(string50, d15, d16, bl, lIIIIlIlIl[6])).replace(llllIIIII[lIIIIlIlIl[128]], this.winEffectManager.getWinEffect(hData.getString(DataType.WINEFFECT)).getName()).replace(llllIIIII[lIIIIlIlIl[129]], String.valueOf(hData.getInteger(DataType.SOLO_DEATHS) + hData.getInteger(DataType.TEAM_DEATHS) + hData.getInteger(DataType.RANKED_DEATHS))).replace(llllIIIII[lIIIIlIlIl[130]], String.valueOf(hData.getInteger(DataType.SOLO_WINS) + hData.getInteger(DataType.TEAM_WINS) + hData.getInteger(DataType.RANKED_WINS))).replace(llllIIIII[lIIIIlIlIl[131]], String.valueOf(hData.getInteger(DataType.SOLO_KILLS) + hData.getInteger(DataType.TEAM_KILLS) + hData.getInteger(DataType.RANKED_KILLS))).replace(llllIIIII[lIIIIlIlIl[132]], String.valueOf((Object)((int)(hData.getDouble(DataType.EXPERIENCE) * 100.0 / hData.getXpToNextLevel())))).replace(llllIIIII[lIIIIlIlIl[133]], this.util.getProgressBar(hData.getString(DataType.LANG), hData.getDouble(DataType.EXPERIENCE), hData.getXpToNextLevel(), lIIIIlIlIl[0], lIIIIlIlIl[9])).replace(llllIIIII[lIIIIlIlIl[134]], this.util.intToK((int)hData.getXpToNextLevel())).replace(llllIIIII[lIIIIlIlIl[135]], this.util.getDecimalFormat().format(hData.getDouble(DataType.EXPERIENCE)));
        String string52 = llllIIIII[lIIIIlIlIl[136]];
        StringBuilder stringBuilder = new StringBuilder().append(llllIIIII[lIIIIlIlIl[137]]);
        if (HSkyWars.llIIlllIlII(this.rankManager.getRank(hData.getString(DataType.ELO_RANK)))) {
            string2 = this.rankManager.getRank(hData.getString(DataType.ELO_RANK)).getPrefix();
            "".length();
            if ("   ".length() <= -" ".length()) {
                return null;
            }
        } else {
            string2 = llllIIIII[lIIIIlIlIl[138]];
        }
        return this.text(string51.replace(string52, String.valueOf(stringBuilder.append(string2))).replace(llllIIIII[lIIIIlIlIl[139]], this.rankManager.getNextRank(player).getPrefix()).replace(llllIIIII[lIIIIlIlIl[140]], String.valueOf(this.rankManager.getNextRank(player).getEloNeed())).replace(llllIIIII[lIIIIlIlIl[141]], String.valueOf(player.getName())).replace(llllIIIII[lIIIIlIlIl[142]], this.util.getDate()));
    }

    private static boolean llIIllIlllI(int n) {
        return n == 0;
    }

    public KitsManager getKitsManager() {
        return this.kitsManager;
    }

    public SoundManager getSoundManager() {
        return this.soundManager;
    }

    public static Object c8239b8521954(MethodHandles.Lookup lookup, Object object, MethodType methodType, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) throws Exception {
        Serializable serializable;
        Object object8;
        String[] stringArray = new String[0x83 & 0x4303];
        stringArray[0x2B10 & 0x1000] = (String)object3;
        stringArray[0xC3 & 0x801] = (String)object4;
        stringArray[0x12 & 0x7906] = (String)object5;
        String[] stringArray2 = stringArray;
        char[] cArray = object6.toString().toCharArray();
        int n = 0xFFFFA8D1 & 0x530C;
        while (n < stringArray2.length) {
            object8 = stringArray2[n].toCharArray();
            serializable = new StringBuilder();
            int n2 = 0x4284 & 0x118;
            while (n2 < ((char[])object8).length) {
                switch (n2 % (9 & 0xC8D)) {
                    case 1: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x41 & 0x283)]));
                        break;
                    }
                    case 2: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x5107 & 0x47)]));
                        break;
                    }
                    case 3: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0xFFFFB40F & 0x846)]));
                        break;
                    }
                    case 4: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x6058 & 0xFFFF8088)]));
                        break;
                    }
                    case 5: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x185 & 0x3415)]));
                        break;
                    }
                    case 6: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x2201 & 0x469)]));
                        break;
                    }
                    case 7: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x1107 & 0x17)]));
                        break;
                    }
                    case 8: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x5106 & 0x88F)]));
                        break;
                    }
                    case 9: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x182F & 0x417)]));
                        break;
                    }
                    default: {
                        ((StringBuilder)serializable).append((char)(object8[n2] ^ cArray[n2 % (0x7007 & 0xFFFF8843)]));
                    }
                }
                ++n2;
            }
            stringArray2[n] = ((StringBuilder)serializable).toString();
            ++n;
        }
        n = (Integer)object2;
        object8 = Class.forName(stringArray2[0x114 & 0xFFFF92A8]);
        serializable = MethodType.fromMethodDescriptorString(stringArray2[0xFFFFE086 & 0x1C22], ((Class)object8).getClassLoader());
        if (n == (0x9D & 0xFFFFD5EC)) {
            return new MutableCallSite(lookup.findStatic((Class<?>)object8, stringArray2[0x14F5 & 0xFFFF8803], (MethodType)serializable).asType(methodType));
        }
        return new MutableCallSite(lookup.findVirtual((Class<?>)object8, stringArray2[0x801 & 0xFFFF8201], (MethodType)serializable).asType(methodType));
    }

    public SocketManager getSocketManager() {
        return this.socketManager;
    }

    public TrailManager getTrailManager() {
        return this.trailManager;
    }

    private static boolean llIIlllIlIl(int n, int n2) {
        return n >= n2;
    }

    public void onLoad() {
        Object object = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQORH\\Q^^\u001e`\u0007S\t\u0007W\\", "WUM}\u0007]U", "\u0018\u0019uY\u0007FQ\u001fUQ^\u0001\u001f1\u0012BP\fW\u000b", "0e93fb36448b4c7e9985", 230884052194903005L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[PG\u0000\u001a]P_V\u001frXPCG", "VTE1URZPVT", "\u0019\u0018}\u000bUGP\u001e]P_S\u001e`URZQVTZ", "1b1a40a9a8a4414a", 5773455630228111262L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"^UF\u0003MXUZW\u001a{\u0001^\u0004\u0000@", "SQD!\u000fUGG", "\u001c\u001d|\b\u0002BU\u001b\\UZ\u0004\u001b\"\u000fUC\u0012\u000f", "440bca36e2934927a", 1912281477586117575L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0007\u000bZJW\u001c\u0001\u0001[\f\u0001W\u0012\\XJ_J\u000f\u001d\u0014\u0005\u0011\u0017J~d\u000f\u001d5\u0005AD", "\u0003\u0001C7S\u0016\u0012\u0001E", "LM{\u000bD\u0003K\u0006B\u000f\u000f_\u0010\u0016e\u0001EO\u0001\u0016X", "db7d69c3177049be81", 5228629908646053085L, (Object)this))));
        this.minecraftVersion = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"_TBU\u001cYT[S\u001bfFGP\\R", "AZaDBPGvUFP", "\u001dy^UDT\u001a@@\\Y\u001dyVQTX\\\u000e\u001c-^\u0000BT\u001dXT[R\u001ab@G\bWR\u000e", "554429a16687", 2608394830027073464L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"YRG\u0003\u001e_R]V\u001d`DA[^T", "@FS\u0011DAZ]V", "\u001bz\u0018.ZRER\u001e_R^T\u001dcGC[]T\u000e", "3f1b025e557d4c66", 5107804639561287354L, object, (int)(HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\\WNY\u001fZWX_\u0018eED\\_Q", "ZWKLxXRS@yP", "\u001e\u007f\u0011q", "6e8815d4129f43b", 3429589128811015622L, object, lIIIIlIlIl[1]) + lIIIIlIlIl[2])), Locale.ROOT);
    }

    public SignManager getSignManager() {
        return this.signManager;
    }

    public TauntManager getTauntManager() {
        return this.tauntManager;
    }

    public boolean isGlobalParty() {
        return this.globalParty;
    }

    private static boolean llIIlllIIIl(int n, int n2) {
        return n < n2;
    }

    public GameManager getGameManager() {
        return this.gameManager;
    }

    public RoomManager getRoomManager() {
        return this.roomManager;
    }

    public static String b8946c1616a8436e8a0(String string, int n) {
        int n2 = 0x79BFBD7E & 0x7D97397E;
        int n3 = 0x2D58B3DB & 0xBDC9A2D8;
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = (char[])HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002C\u0007\u001e\u000f\u0002\rRM0D\u0011^^\u0004", "\u0017\fv\u000eQ\u0011\"\u0011G\u0002\u001a", "KJn%", "c05f071ec400", 4734469041559328013L, string);
        int n4 = 0x44116464 & 0xA0876771;
        int n5 = 0x184 & 0x1C08;
        while (n5 < cArray.length) {
            switch (n5 % (0x4044 & 0xFFFF8404)) {
                case 0: {
                    HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SX\u0012V\u001bUXW\u0003\u0017jAKY[^&EPURRD", "XI\u0014R[]", "\u0011zM{_XOXKUX[^\u001ffM\u0016YW^tB_[]P\u0016\u0002", "93d75066bd234", 5421869268233762864L, stringBuilder, (char)(cArray[n5] ^ n));
                    break;
                }
                case 1: {
                    HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"YR\u0013\u0002\u0018_R]\u0002\u001d`BAPXT'LZ_\u0006\u0006\u0010", "RC\u0015\u0006XW", "\u001bpL/\\RERJ_RXT\u0016eG\u0017P]T \u0016\u000b\u000fWS\u0017\b", "39ec69bb71a24392bf", 4914488978498141821L, stringBuilder, (char)(cArray[n5] ^ n2));
                    break;
                }
                case 2: {
                    HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQB\u0000\u0016\\Q^S\u001ecLB_VWvCY\\\u0006\u0004\u0010", "Q@D\u0004VT", "\u0018s\u001d-RQFQ\u001b\\QVW\u0019kDF_^W \u0014\u000b\rT]F\u000b", "024a86ba2cb44fe39", 4244563004158694483L, stringBuilder, (char)(cArray[n5] ^ n3));
                    break;
                }
                default: {
                    HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000b\u0000\u0013\u0003\u001c\r\u0000\u000f\u0002O2F\u0013Z\\\u0006'F\b\r\u0001\u0007\u0017", "\u0000\u0011\u0015\u0007\\\u0005", "I\"L.X\u0000\u0017\u0000J\r\u0000\\\u0006\u001ca\u0015\u0017Z\u000f\u0006'\u0017\f\u000e\u0005W\u0017Z", "a8eb23e91f6c47dda5057a", 830852763504734000L, stringBuilder, (char)(cArray[n5] ^ n4));
                }
            }
            ++n5;
        }
        return HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XS@RK^S\\Q\u001ca\u0011@Y\u000bUtE[^RVD", "F]eG\u0017[\\U", "\u001a\u001bzY\u0004DS\u001dZS\\\u0002\u001dc\u0011@_^U\t", "2263e06c8e2142d2b64dcd", 1641758613492192240L, stringBuilder);
    }

    public HConfiguration getMessagesEs() {
        return this.messagesEs;
    }

    private static boolean llIIllIllII(int n) {
        return n != 0;
    }

    private void updateConnection() {
        Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)this, () -> {
            try {
                PreparedStatement preparedStatement = this.databaseInterface.getConnection().prepareStatement(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[145]]).append(this.databaseInterface.table()).append(llllIIIII[lIIIIlIlIl[146]])));
                preparedStatement.executeQuery();
                "".length();
                "".length();
            }
            catch (SQLException sQLException) {
                Bukkit.getConsoleSender().sendMessage(String.valueOf(new StringBuilder().append(llllIIIII[lIIIIlIlIl[147]]).append(sQLException.getSQLState()).append(llllIIIII[lIIIIlIlIl[148]]).append(sQLException.getMessage())));
            }
            if (" ".length() < 0) {
                return;
            }
        }, 1200L, 1200L);
        "".length();
    }

    public HConfiguration getTrails() {
        return this.trails;
    }

    public HConfiguration getWineffects() {
        return this.wineffects;
    }

    public void onDisable() {
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VZ\t\u0017UMPP\b]PUC\u0000Z\u001b\f\u0016^L\u0015X\u0010J\u001b|7^LeTD\u0017", "YY-pXY|Y\bY|", "\u001d|Mc", "52d94eb65ddb456486df2", 2850577771549718436L, this.isLoader ? 1 : 0) != false) {
            return;
        }
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"S_\u000eOSHUU\u000fXUSFU\\\u001e\u000bC[IB\u0000G\u0012\u001eQ\u0016CD]]\u001d\u0010_V[UD\u0012Oc]SY\u0006D}Q^SWU\u0013", "S\\\f\u0012W", "\u0018\u00195", "02ca2053662e41fca9acf4df", 2069193282981993364L, this.socketManager);
        if (HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"R^\u000bLVITT\nYTVG\u0000Y\u001f\u000e\u0016ZHC\u0003F\u0011\u001f\u007f5ZHgP\u0014\u0015", "]]/+[]x]\nxx", "\u0019xO8", "10fb7e4f167c", 3580686844307083373L, (int)HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\b\u0003BYL\u000e\u0003\fSL1\u0016\u0010X\f\u0005", "\u0007\u0013AY\u000e\u0011+\u0005Z\r\u0010\u0007!P\u0011\u0007", "J.^Y\u0014\u0003M\u000eU\f\u0005M1E\u0010\u000bZVYK9", "b748b1ca267044968dc", 2185630732119674901L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"[WX\u001cS@]]YP]SNS\\\u0016]ESAES@A\u0016Q@KLVUJVW\\PQ_\u001cz{VV_\\_MDYMQW\\", "_]AaFJQVR", "\u0010t_SDY\u0017TTV_\u001dkB@Q[Q\u0003\u0011~XSDY\u001dYYV^\u00177AJ[X_\u0003", "8952262dbe6149a", 2490848928719605854L, this.settings, llllIIIII[lIIIIlIlIl[62]]), llllIIIII[lIIIIlIlIl[63]])) != false) {
            HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZG\u0002K\u0001@^^\fA\u001b!@\r\b\\\u0011", "RP\u0011*\rY\\[\u0000eY\u0002L\u0003\u0011F", "\u001d\u001c)\u000f\u0002CT\u001a\u0010A\\\u000f\u001a%\fY\t\u0003VA\u000b\n\f^", "55eecfbe142f4f63a", 5163404271993309318L).forEach(player -> player.kickPlayer(llllIIIII[lIIIIlIlIl[150]]));
            HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\W\u0014\u0000\u001aZWX\u0005\u0018e@D\bZQ", "ZS\f\u0006@^", "\u001e\u001f+", "68ba4ab891b54c2", 7024065012555962422L, "");
            if (null != null) {
                return;
            }
        } else {
            HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u000e\u0013\u0004JR\u0014\n\n\n\u0015Or\u0014\n[\b\u0017", "\u0006\u0004\u0017+^\r\b\u000f\u00061\rQ\u0018\u0004B\u0012", "IH/\u000eQ\u0017\u0000N\u0016\u0015\b\\N\"_\r\u000f\u0004\u0002\u0015P\u000bW_", "a6cd0a9c993c4d", 4759223059404580054L).forEach(player -> this.gameManager.connect((Player)player, this.settings.getString(llllIIIII[lIIIIlIlIl[149]])));
        }
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZV\\\u0018\u0003A\\\\]Q\\\u0003O\u0006\f\u0017Y\u0010R@CWFE\u0017\u0003C\\WRJKpKQ\rXtWXXT\\A", "LW]Y\u0003]", "\u0011\u0010g", "9316bc4e01064c75ae3c5e", 7418678075801724581L, this.arenaManager);
        HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u0002\u000e\u000e\u001a\u0003\u0019\u0004\u0004\u000f\t\u0004\u0003\u0017]\fO\u000bK\n\u0018\u0011U\u0014GO\u0003\u0011\u0004\u000fY\u0012\u0016\u0011\u000e\tU\u0012Of[\u000eU,Y\r\u0000\u0006]\u0013", "\u0014\u000f\u000f[\u0003\u0005", "IH5", "a8c4b8f81f024fe6a8cc", 5186287391229714808L, this.roomManager);
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"W[\b\u001a\u0004LQQ\t\\Q\u0004BS\u000b\u001a\rE_MEU@G\u001a\u0017\u0004Z_\u0016\u001ag\u0004ZY{UZUSQ\u0017", "GU\u0013Q", "\u001c\u001d3", "4ee4e62552fd4", 6813034054178777144L, this.rankManager);
        this.databaseInterface.close();
        HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u0001\rXHP\u001a\u0007\u0007Y\n\u0007P\u0014\u0007_L]\u0011\t\u001bD\u0007A\u0015Lyf\t\u001b6\u0003AF", "\u0005\u0007A5T\u0010\u0014\u0007G", "JKy\tC\u0005M\u0000@\t\tX\u0016Mb\u0007G\u0014\u0007\u0010\b", "ba5f1b337c74", 2629425826894838928L, (Object)this).getScheduler().cancelAllTasks();
    }

    public boolean isLoader() {
        return this.isLoader;
    }

    private static void llIIllIlIll() {
        lIIIIlIlIl = new int[158];
        HSkyWars.lIIIIlIlIl[0] = (0x39 ^ 0x36) & ~(0x20 ^ 0x2F);
        HSkyWars.lIIIIlIlIl[1] = 0x42 ^ 0x6C;
        HSkyWars.lIIIIlIlIl[2] = " ".length();
        HSkyWars.lIIIIlIlIl[3] = "  ".length();
        HSkyWars.lIIIIlIlIl[4] = "   ".length();
        HSkyWars.lIIIIlIlIl[5] = "  ".length() ^ (0x3A ^ 0x3C);
        HSkyWars.lIIIIlIlIl[6] = 0x24 ^ 0x21;
        HSkyWars.lIIIIlIlIl[7] = 0x86 ^ 0x80;
        HSkyWars.lIIIIlIlIl[8] = 0xD6 ^ 0x97 ^ (0x33 ^ 0x75);
        HSkyWars.lIIIIlIlIl[9] = 0xCD ^ 0xC5;
        HSkyWars.lIIIIlIlIl[10] = 0xCB ^ 0x9C ^ (0x99 ^ 0xC7);
        HSkyWars.lIIIIlIlIl[11] = 49 + 114 - 127 + 105 ^ 119 + 18 - 16 + 14;
        HSkyWars.lIIIIlIlIl[12] = 0x25 ^ 0x6C ^ (0xC6 ^ 0x84);
        HSkyWars.lIIIIlIlIl[13] = 0x3B ^ 0x37;
        HSkyWars.lIIIIlIlIl[14] = 0x3F ^ 0x6A ^ (0xF7 ^ 0xAF);
        HSkyWars.lIIIIlIlIl[15] = 0x5A ^ 0x6C ^ (0x24 ^ 0x1C);
        HSkyWars.lIIIIlIlIl[16] = 0x93 ^ 0x9C;
        HSkyWars.lIIIIlIlIl[17] = 0x87 ^ 0x96 ^ " ".length();
        HSkyWars.lIIIIlIlIl[18] = 34 + 103 - 54 + 74 ^ 109 + 77 - 176 + 130;
        HSkyWars.lIIIIlIlIl[19] = 0x13 ^ 0x24 ^ (0xB8 ^ 0x9D);
        HSkyWars.lIIIIlIlIl[20] = 0x7E ^ 0x5B ^ (0xD ^ 0x3B);
        HSkyWars.lIIIIlIlIl[21] = 0x14 ^ 0x6C ^ (0xDA ^ 0xB6);
        HSkyWars.lIIIIlIlIl[22] = 0xE6 ^ 0x84 ^ (0x1C ^ 0x6B);
        HSkyWars.lIIIIlIlIl[23] = 0x33 ^ 0x6A ^ (0xFF ^ 0xB0);
        HSkyWars.lIIIIlIlIl[24] = 0x2F ^ 0x38;
        HSkyWars.lIIIIlIlIl[25] = 81 + 16 - 68 + 149 ^ 12 + 112 - -45 + 1;
        HSkyWars.lIIIIlIlIl[26] = 98 + 34 - 126 + 211 ^ 191 + 154 - 210 + 57;
        HSkyWars.lIIIIlIlIl[27] = 0x16 ^ 0xC;
        HSkyWars.lIIIIlIlIl[28] = 0x52 ^ 0x41 ^ (0x7E ^ 0x76);
        HSkyWars.lIIIIlIlIl[29] = 0x65 ^ 0x79;
        HSkyWars.lIIIIlIlIl[30] = 0x89 ^ 0x94;
        HSkyWars.lIIIIlIlIl[31] = 0xD9 ^ 0xC7;
        HSkyWars.lIIIIlIlIl[32] = 0xDC ^ 0xC3;
        HSkyWars.lIIIIlIlIl[33] = 0xA6 ^ 0x86;
        HSkyWars.lIIIIlIlIl[34] = 0x13 ^ 8 ^ (0x29 ^ 0x13);
        HSkyWars.lIIIIlIlIl[35] = 0x83 ^ 0xA1;
        HSkyWars.lIIIIlIlIl[36] = 0x2A ^ 0x10 ^ (0xB9 ^ 0xA0);
        HSkyWars.lIIIIlIlIl[37] = 0x7E ^ 0x64 ^ (0x2A ^ 0x14);
        HSkyWars.lIIIIlIlIl[38] = 107 + 27 - 20 + 23 ^ 143 + 77 - 214 + 166;
        HSkyWars.lIIIIlIlIl[39] = 0x8D ^ 0xAB;
        HSkyWars.lIIIIlIlIl[40] = 0x93 ^ 0xB4;
        HSkyWars.lIIIIlIlIl[41] = 0x70 ^ 0x58;
        HSkyWars.lIIIIlIlIl[42] = 0x4B ^ 0x62;
        HSkyWars.lIIIIlIlIl[43] = 0xB4 ^ 0x9E;
        HSkyWars.lIIIIlIlIl[44] = 0 ^ 0x2B;
        HSkyWars.lIIIIlIlIl[45] = 0x52 ^ 2 ^ (0x1C ^ 0x60);
        HSkyWars.lIIIIlIlIl[46] = 181 + 74 - 214 + 143 ^ 59 + 17 - -22 + 51;
        HSkyWars.lIIIIlIlIl[47] = 0xBD ^ 0x92;
        HSkyWars.lIIIIlIlIl[48] = 18 + 116 - 24 + 41 ^ 139 + 66 - 88 + 50;
        HSkyWars.lIIIIlIlIl[49] = 0xF9 ^ 0xA0 ^ (5 ^ 0x6D);
        HSkyWars.lIIIIlIlIl[50] = 0xB0 ^ 0x82;
        HSkyWars.lIIIIlIlIl[51] = 0x7A ^ 0xD ^ (0x6C ^ 0x28);
        HSkyWars.lIIIIlIlIl[52] = 3 ^ 0x6D ^ (0x62 ^ 0x38);
        HSkyWars.lIIIIlIlIl[53] = 0xF9 ^ 0xB3 ^ 39 + 39 - 76 + 125;
        HSkyWars.lIIIIlIlIl[54] = 95 + 104 - 82 + 37 ^ 36 + 97 - 50 + 89;
        HSkyWars.lIIIIlIlIl[55] = 0x19 ^ 0x55 ^ (0x12 ^ 0x69);
        HSkyWars.lIIIIlIlIl[56] = 7 ^ 0x4B ^ (0x3F ^ 0x4B);
        HSkyWars.lIIIIlIlIl[57] = 39 + 73 - 104 + 154 ^ 12 + 1 - -105 + 37;
        HSkyWars.lIIIIlIlIl[58] = 0x4D ^ 0x77;
        HSkyWars.lIIIIlIlIl[59] = 4 ^ 0x3F;
        HSkyWars.lIIIIlIlIl[60] = -(0xFFFF8E57 & 0x75BD) & (0xFFFFB7FD & 0x5FBF);
        HSkyWars.lIIIIlIlIl[61] = 0x68 ^ 0x54;
        HSkyWars.lIIIIlIlIl[62] = 0x7D ^ 0x40;
        HSkyWars.lIIIIlIlIl[63] = 0x2B ^ 0x15;
        HSkyWars.lIIIIlIlIl[64] = 0x93 ^ 0xAC;
        HSkyWars.lIIIIlIlIl[65] = 0xF0 ^ 0xB0;
        HSkyWars.lIIIIlIlIl[66] = 0xB5 ^ 0x95 ^ (0x3E ^ 0x5F);
        HSkyWars.lIIIIlIlIl[67] = 0x20 ^ 0x62;
        HSkyWars.lIIIIlIlIl[68] = 0xA7 ^ 0x9E ^ (0x66 ^ 0x1C);
        HSkyWars.lIIIIlIlIl[69] = 0x74 ^ 0x30;
        HSkyWars.lIIIIlIlIl[70] = 0x70 ^ 7 ^ (0x59 ^ 0x6B);
        HSkyWars.lIIIIlIlIl[71] = 0x3B ^ 0x7D;
        HSkyWars.lIIIIlIlIl[72] = 8 + 120 - -70 + 31 ^ 72 + 147 - 96 + 39;
        HSkyWars.lIIIIlIlIl[73] = 0x32 ^ 0x53 ^ (0x3D ^ 0x14);
        HSkyWars.lIIIIlIlIl[74] = 0x14 ^ 0x5D;
        HSkyWars.lIIIIlIlIl[75] = 0x5A ^ 0x2A ^ (0x77 ^ 0x4D);
        HSkyWars.lIIIIlIlIl[76] = 0xD5 ^ 0x9E;
        HSkyWars.lIIIIlIlIl[77] = 0xEF ^ 0xA3;
        HSkyWars.lIIIIlIlIl[78] = 73 + 151 - 210 + 215 ^ 3 + 163 - 136 + 138;
        HSkyWars.lIIIIlIlIl[79] = 0xA1 ^ 0x86 ^ (0x67 ^ 0xE);
        HSkyWars.lIIIIlIlIl[80] = 0xC9 ^ 0x86;
        HSkyWars.lIIIIlIlIl[81] = 20 + 140 - -34 + 21 ^ 122 + 19 - 67 + 61;
        HSkyWars.lIIIIlIlIl[82] = 180 + 174 - 318 + 194 ^ 132 + 170 - 124 + 5;
        HSkyWars.lIIIIlIlIl[83] = 3 ^ 0x51;
        HSkyWars.lIIIIlIlIl[84] = 2 ^ 0x3C ^ (0x16 ^ 0x7B);
        HSkyWars.lIIIIlIlIl[85] = 5 ^ 0x51;
        HSkyWars.lIIIIlIlIl[86] = 0x92 ^ 0xBF ^ (0x5F ^ 0x27);
        HSkyWars.lIIIIlIlIl[87] = 0x2C ^ 0x7A;
        HSkyWars.lIIIIlIlIl[88] = 0x7D ^ 0x2A;
        HSkyWars.lIIIIlIlIl[89] = 221 + 125 - 174 + 58 ^ 170 + 154 - 238 + 104;
        HSkyWars.lIIIIlIlIl[90] = 41 + 194 - 121 + 97 ^ 32 + 104 - 3 + 5;
        HSkyWars.lIIIIlIlIl[91] = 0x58 ^ 2;
        HSkyWars.lIIIIlIlIl[92] = 0x23 ^ 0x78;
        HSkyWars.lIIIIlIlIl[93] = 0xCE ^ 0x92;
        HSkyWars.lIIIIlIlIl[94] = 0xEF ^ 0xB2;
        HSkyWars.lIIIIlIlIl[95] = 0xE7 ^ 0xB9;
        HSkyWars.lIIIIlIlIl[96] = 0x1B ^ 7 ^ (0x82 ^ 0xC1);
        HSkyWars.lIIIIlIlIl[97] = 89 + 38 - 28 + 63 ^ 7 + 60 - -9 + 118;
        HSkyWars.lIIIIlIlIl[98] = 0x60 ^ 1;
        HSkyWars.lIIIIlIlIl[99] = 0xD8 ^ 0xBA;
        HSkyWars.lIIIIlIlIl[100] = 6 ^ 0x31 ^ (0x7D ^ 0x29);
        HSkyWars.lIIIIlIlIl[101] = 0x53 ^ 0x37;
        HSkyWars.lIIIIlIlIl[102] = 0xC ^ 0x69;
        HSkyWars.lIIIIlIlIl[103] = 0x7D ^ 0x1B;
        HSkyWars.lIIIIlIlIl[104] = 8 ^ 0x60 ^ (0x4F ^ 0x40);
        HSkyWars.lIIIIlIlIl[105] = 0x19 ^ 0x71;
        HSkyWars.lIIIIlIlIl[106] = 0x54 ^ 0x6F ^ (0xCA ^ 0x98);
        HSkyWars.lIIIIlIlIl[107] = 0xF2 ^ 0x98;
        HSkyWars.lIIIIlIlIl[108] = 0xF2 ^ 0xBC ^ (0x80 ^ 0xA5);
        HSkyWars.lIIIIlIlIl[109] = 0x6C ^ 0;
        HSkyWars.lIIIIlIlIl[110] = 0xAA ^ 0xC7;
        HSkyWars.lIIIIlIlIl[111] = 0x71 ^ 0x2C ^ (0x7E ^ 0x4D);
        HSkyWars.lIIIIlIlIl[112] = 0xC2 ^ 0xAD;
        HSkyWars.lIIIIlIlIl[113] = 0x17 ^ 0x31 ^ (0x94 ^ 0xC2);
        HSkyWars.lIIIIlIlIl[114] = 108 + 204 - 297 + 197 ^ 88 + 80 - 83 + 80;
        HSkyWars.lIIIIlIlIl[115] = 0x66 ^ 0x4B ^ (0x14 ^ 0x4B);
        HSkyWars.lIIIIlIlIl[116] = 0x1A ^ 0x69;
        HSkyWars.lIIIIlIlIl[117] = 196 + 16 - 99 + 104 ^ 99 + 12 - 75 + 137;
        HSkyWars.lIIIIlIlIl[118] = 0xEC ^ 0x99;
        HSkyWars.lIIIIlIlIl[119] = 0xD1 ^ 0xA7;
        HSkyWars.lIIIIlIlIl[120] = 0x68 ^ 0x1F;
        HSkyWars.lIIIIlIlIl[121] = 212 + 201 - 302 + 123 ^ 125 + 28 - 7 + 0;
        HSkyWars.lIIIIlIlIl[122] = 0x17 ^ 0x6E;
        HSkyWars.lIIIIlIlIl[123] = 0x7A ^ 0x36 ^ (0x50 ^ 0x66);
        HSkyWars.lIIIIlIlIl[124] = 0x3E ^ 0x45;
        HSkyWars.lIIIIlIlIl[125] = 60 + 73 - 80 + 176 ^ 116 + 86 - 120 + 71;
        HSkyWars.lIIIIlIlIl[126] = 1 ^ 8 ^ (0xF4 ^ 0x80);
        HSkyWars.lIIIIlIlIl[127] = 0xDB ^ 0xA5;
        HSkyWars.lIIIIlIlIl[128] = (0x6B ^ 0x50) + (0xAD ^ 0x92) - (1 ^ 0x50) + (0xE1 ^ 0xB7);
        HSkyWars.lIIIIlIlIl[129] = (0x88 ^ 0x99) + (0xE7 ^ 0x9B) - (34 + 24 - 21 + 101) + (0x4F ^ 0x32);
        HSkyWars.lIIIIlIlIl[130] = 71 + 59 - 4 + 3;
        HSkyWars.lIIIIlIlIl[131] = (0x97 ^ 0x80) + (0xFF ^ 0x8A) - (0xC2 ^ 0xA6) + (0xC6 ^ 0x9C);
        HSkyWars.lIIIIlIlIl[132] = (0 ^ 0x57) + (0x8A ^ 0xC0) - (143 + 105 - 109 + 5) + (0x65 ^ 0x17);
        HSkyWars.lIIIIlIlIl[133] = 17 + 69 - 24 + 65 + (0xE6 ^ 0xA4) - (148 + 143 - 196 + 77) + (0xEA ^ 0x85);
        HSkyWars.lIIIIlIlIl[134] = (0x5A ^ 0x60) + (8 ^ 7) - -(0x99 ^ 0xBC) + (0xA7 ^ 0xB0);
        HSkyWars.lIIIIlIlIl[135] = "  ".length() + (0x7C ^ 0x60) - -(0xCF ^ 0x9D) + (0x40 ^ 0x56);
        HSkyWars.lIIIIlIlIl[136] = 10 + 97 - 58 + 80 + (0xBA ^ 0xA6) - (0xBC ^ 0x92) + (0x72 ^ 0x6A);
        HSkyWars.lIIIIlIlIl[137] = (2 ^ 0x10) + (0x89 ^ 0xAB) - -(0x70 ^ 0x39) + (0x90 ^ 0x9B);
        HSkyWars.lIIIIlIlIl[138] = 47 + 5 - 34 + 119;
        HSkyWars.lIIIIlIlIl[139] = (0x3B ^ 0x5C) + (62 + 23 - 31 + 77) - (165 + 9 - 96 + 138) + (0xF0 ^ 0x88);
        HSkyWars.lIIIIlIlIl[140] = 123 + 13 - 50 + 53;
        HSkyWars.lIIIIlIlIl[141] = (0x4A ^ 0x55) + (0x2C ^ 0x43) - (0x72 ^ 0x22) + (0x3C ^ 0x72);
        HSkyWars.lIIIIlIlIl[142] = 48 + 76 - 35 + 52;
        HSkyWars.lIIIIlIlIl[143] = (0x51 ^ 2) + (0x21 ^ 0x69) - (0x23 ^ 0x32) + (0x2C ^ 0x28);
        HSkyWars.lIIIIlIlIl[144] = 45 + 63 - 52 + 87;
        HSkyWars.lIIIIlIlIl[145] = (0x60 ^ 0x72) + (0x8E ^ 0xA4) - -(0xF0 ^ 0xA2) + "  ".length();
        HSkyWars.lIIIIlIlIl[146] = (0xF ^ 0x6C) + (0x2D ^ 0x7E) - (65 + 39 - -9 + 38) + (0x66 ^ 0x14);
        HSkyWars.lIIIIlIlIl[147] = (0x8E ^ 0xAA) + (64 + 75 - 45 + 44) - (0xFA ^ 0x82) + (0x1C ^ 0x40);
        HSkyWars.lIIIIlIlIl[148] = 58 + 74 - 80 + 95;
        HSkyWars.lIIIIlIlIl[149] = 45 + 62 - 62 + 96 + (0x96 ^ 0x88) - (0xE3 ^ 0xAE) + (0xF6 ^ 0xC0);
        HSkyWars.lIIIIlIlIl[150] = (0xB1 ^ 0xA9) + (0x27 ^ 2) - (0x16 ^ 0x13) + (0xEA ^ 0xB7);
        HSkyWars.lIIIIlIlIl[151] = (0xF8 ^ 0xB1) + (3 + 42 - 36 + 135) - (0xF1 ^ 0xAE) + (0xA0 ^ 0xBC);
        HSkyWars.lIIIIlIlIl[152] = 22 + 78 - -49 + 2;
        HSkyWars.lIIIIlIlIl[153] = (0xB0 ^ 0x9E) + (0xAA ^ 0x9B) - (0x75 ^ 0x6E) + (0xC7 ^ 0x93);
        HSkyWars.lIIIIlIlIl[154] = 33 + 34 - -68 + 18;
        HSkyWars.lIIIIlIlIl[155] = 100 + 103 - 168 + 119;
        HSkyWars.lIIIIlIlIl[156] = (0x82 ^ 0x93) + (0x28 ^ 0x39) - -(0xF ^ 0x77) + " ".length();
        HSkyWars.lIIIIlIlIl[157] = (0x18 ^ 0x15) + (0x7A ^ 8) - (0xF1 ^ 0xAF) + (0x79 ^ 2);
    }

    public CagesManager getCagesManager() {
        return this.cagesManager;
    }

    public HConfiguration getSigns() {
        return this.signs;
    }

    private static boolean llIIlllIlII(Object object) {
        return object != null;
    }

    public KillEffectManager getKillEffectManager() {
        return this.killEffectManager;
    }

    public HConfiguration getMessages(String string) {
        if (HSkyWars.llIIlllIIII(string)) {
            string = this.getSettings().getString(llllIIIII[lIIIIlIlIl[143]]);
        }
        if (HSkyWars.llIIllIllII(string.equalsIgnoreCase(llllIIIII[lIIIIlIlIl[144]]) ? 1 : 0)) {
            return this.messagesEs;
        }
        return this.messagesEn;
    }

    public Database getDatabaseInterface() {
        return this.databaseInterface;
    }

    public ItemManager getItemManager() {
        return this.itemManager;
    }

    public ScoreboardManager getScoreboardManager() {
        return this.scoreboardManager;
    }

    private static /* bridge */ /* synthetic */ boolean 94d32f6f19f14860b() {
        block3: {
            Object object;
            block4: {
                Class<HSkyWars> clazz = HSkyWars.class;
                Object object2 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"RY\u0012SHTYV\u0003\u0016{\nY\u0010\u0015", "_]\u0010b\u0014WL]\u0007LQ\tV'\tU\u0005\nV", "\u0010\u0011(X\u0007NY\u0017\u0017][\u0013J\n\u0012AK3JW\u0011W\u0006FQ\t\n|W\fYX\n\u0003", "8ad2fce165c74", 2297503654477807228L, clazz);
                Object object3 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\\WAT\u0019ZWXP\u0018DRPXRUC\u001a{SA]ZQ", "_XAZ\\S", "\u001ez]TAW\u0019ZVXQ\u0018yV]ST@\rmy_TCW\u0018[WXT\u0019xU\\PWB\r\u001cy\\R@R\u0018ZWZQ\u001cyT_QUB\r", "6375745739b544a7999d26d2", 8410546641580017524L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000b\u0000\u0010R\u001d\r\u0000\u000f\u0001O\"_\u0000F@", "\u0006\u0004\u0012~V\u0015\t\u000e\u0002", "I-\fRE\u0000N\r\u0007\u000f\u0006\u001c2AA\b\bRZ:zYWE\u0000\u001c\n\u0000\u000fPN'\n\u0000EFZH\u007fY\u0000A\u0000\u0018\n\u0000\u000fRNE\u0004\u0007_P\u0002\u0015N~\u0003G\tZ\u0002Z", "a7f3356de5f6", 4783291493519889165L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"^UEWLXUZT\u001a{\u0000^\u0003\u0001@", "SQGu\u000eUGG", "\u001c\u001d\u007f\\\u0003BU\u001b_UZ\u0005\u001b%\u000eU@\u0015\u000f", "4736bf46d808477db2a", 3963154480281119005L, object2), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0005\t\u000f\u0019P\u001e\u0003\u0003\u000e\u000e\u0003P\u0010]_H\nK\r\u001fFVCDHy1\r\u001fc\u0007C\u0011", "\u0004^[\u0003\u0007\u0005WPSP\u0007\tR\u000b\u0007\u0003ZYV", "N*\bVG\u0007I\n\u0003\b\u0001\u001e5LC\u000f\f_]/\u0018{[V\u0010PM\n\u0007Z\u0001\u001e1\u0012CQ\b\u0001\f", "f4b71811b72c4f5eb70c", 686796304862133958L, "\ub4c5\u391b\ua2ac\u6423\ub4cd\u391a\ua2bd\u6433\ub4cd\u390b\ua2aa\u6403\ub4c7", 646689954), (Class[])new Class[0x1184 & 0xFFFF8841]), object2, (Object[])new Object[0x2C01 & 0x5200]);
                Object object4 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007NW\u001d\n\u0007\b_H\u0014V\u0000[V\u0005L\u0019+\u0003G^\\R", "\u000f\bNYX\u0003", "N*RWE\u0007I\nY\b\u0001\u001c)UY\u0003[C]=\u007f\\R@\u0007\u001cT\u0007\bQIzZ\fVT\u0012]\u001fz\fW\u0010W\u0017\n\u0007Y\u0001\u0019)\u0004\\R\u0005\u0012]", "f686373523bf456", 9065636776370233068L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"[P@U\u001e]P_Q\u001fr\\P\u0011C", "VTByUEY^R", "\u0019}\\UFP\u001e]W_V\u001fb\u0016BXX\u0005\nj-^\u0000BP\u001fZP_V\u001e!ZP\u0012\u0011\n\u0018x^PGP\u001eZP_\u0005\u001eCTWX\u0007RE\u001eySDY\rR\n", "11640bab40ad4", 4660345401868359573L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"XSG\u0005\u001f^S\\V\u001c}SXURF", "UWE']SAA", "\u001a\u001b}\u000ePDS\u001d]S\\V\u001ds]SBC\t", "271d10a04cd44e64", 473512098285274476L, object3), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"TXX\u0016PORRY_RPA\u0006_\u0019]\u0010\\NAYDK\u0019yf\\NcV\u0010F", "U\u000f\f\f\u0007T\u0006\u0001\u0004\u0001V\t\u0003P\u0007R\r\u0002\u0007", "\u001f{_YGV\u0018[TYP\u001ed\u0017C^[\u0004\f~\u001ft\\YAP\u001a[VZPMfCD\nYP\u0003", "74581c6b376f456992", 4921632327755176306L, "\u2ce5\u391b\ua2ac\u642c\u2ced\u391d\ua2b9\u6414\u2ceb\u3911\ua2b6", -1174066046), (Class[])new Class[0xFFFFA021 & 0x808]), object3, (Object[])new Object[0x4D0 & 0xFFFFCB20]);
                Object object5 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"_TGW\u0019YT[V\u001bGRS^RVE\u001cxPE^^R", "\\[GY\\P", "\u001dy[WAT\u001aYP[R\u0018zP]PRF\u000en}\\P@T\u0018]T[P\u001a+S_TQA\u000e\u001fz_VCV\u001eYT\\R\u0018zW\\WVA\u000e", "5716721d2ff44", 3550860082777668361L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\WF\u0005MZWXW\u0018u\u000fWF\u0010", "QSD)\u0006B^YT", "\u001ezZ\u0005\u0015W\u0019ZQXQLeA\u0011_^R\rm/\u000e\u0002\u0012WL\\WXP\u0019r\\W\u0010F\r\u001f(\u000eWAW\u0018\\WXR\u0019ESP\bPUB\u0019)U\u0017^ZT\r", "670dc5c19f12426", 6262292271668716439L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\t\u0002FV\u0019\u000f\u0002\rWM,U\t\u0006T\u0017", "\u0004\u0006Dt[\u0002\u0010\u0010", "KJ|]V\u0015\u0002L\\\u0002\rPL [\u0002C\u0010X", "c9077cda6c11474090186", 9009720284134655248L, object4), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[]\u0018ULQQ\\\\QUBPZ\u001aXF_MFWCE\u001a|c_M`UBC", "V\f\t\u0002\u0002W\u0005\u0002\u0001\u0002U\f\u0000\u0006\u0002Q\bT\u0004", "\u001cxZWBU\u001bXQZS\u001bgAF]^R\u000f}\u0018z[WBU\u001fXUYS\u001fc@C\\ZS\r", "47064510f38d45bd80dfa773", 7036760510036410308L, "\uc2a1\u3911\ua28d\u6432\uc29c", 1548403413), (Class[])new Class[0x4610 & 0x100]), object4, (Object[])new Object[0xFFFF8011 & 0x1406]);
                if (object5 == null || HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"ZQ\u0010\u0002\u001d\\Q^\u0001\u001ecGB\f]W", "YC#\u000eCDI", "\u0018\u0019<", "0dfc3e72612f4c4fa52", 7031578777635681748L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000b\u0000C\u0004\u001b\r\u0000\u000fRO.W\u000bPV\u0015", "\u0015\u000ef\u0011G\b\u000f\u0006", "IHy\u000fT\u0017\u0000NY\u0000\u000fRNfA\u0013\\[\u0006Z", "a85e55b7e1c04baa95a6f", 7403495434916299132L, object5)) != false || HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000f\u0004\u0010TH\t\u0004\u000b\u0001K6\u0012\u0017Q\b\u0002", "\u0000\u000b\u0002F1\f\u0011\r", "M)\fT\u0010\u0004J\t\u0007\u000b\u0002I6L\u0014\f\b_^L>", "e4f5f8da0392483d9701d0", 7163220697366199215L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\b\u0003B\u0004\u0018\u000e\u0003\fSL1B\u0010]X\u0005", "\u0011\u0017V\u0016B\u0010\u000b\fS", "J+\u001d)\\\u0003\u0014\u0003\u001b\u000e\u0003X\u0005\u001be\u0016F]\f\u0005X", "bf4e64c7ad7745c881", 741214040784248590L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000b\u0000\u0013Y\u0019\r\u0000\u000f\u0002O.U\u000b\u0000T\u0015", "\u0015\u000e6LE\b\u000f\u0006", "IH)RV\u0017\u0000N\t\u0000\u000fPN6C\u0013\f\u000b\u0006Z", "abe87e8229504b2cadc24", 7663985436929701245L, object5), 0x147 & 0xA6), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n]M\u0002\u001d\u0000\u0000\\\r\u0000\u0002\u0013\u0000\rKX\u0016\u000e\u001c\u0015\u0002\u0010\u0010K+c\u000e\u001c2\u0004\u0013C", "\u0007]\tWU\u0006TS\u0001S\u0004[QVU\u0000\b\u0004U", "M)Z\u0002\u0015\u0004J\tQ\u000b\u0002L6\u0011\u0011\f^\u0002^,K/\b\u0002\u0013\u0002\u001f\t\u0004\u000b\u0002Nc\u0011\u0010\f\u000b\u0002X", "ee0cceba457f450d89fa", 4332761863283332916L, "\u4335\u3914\ua2b9\u6412", 838550299)) == false) break block3;
                Object object6 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\b\u0003GP\u0019\u000e\u0003\fVL![\u0003ED", "\u0004\rC\u007fV\u000f\u0007", "J.[PA\u0003M\u000eP\f\u0005\u00181BE\u000b_QYK)[\u0004G\u0003\u0018]\u0003\f\u0002Mz]\u0003\u0016EY", "be1176e9ae59431", 3836941371614033667L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0007\u000bY\u001b\u0002\u001c\u0001\u0001X\f\u0001\u0002\u0012\u0007\rJ\\\u0011\u000f\u001d@TEFJ+g\u000f\u001d4\u0005\u0014G", "\u0006\\\r\u0001U\u0007UR\u0005R\u0005[PQU\u0001\f\u0003T", "L(^T\u0015\u0005K\bU\n\u0003L7\u0016\u0011\rZ\u0005_-\u001ey]T\u0012\u0002\u001b\b\u0005\r\u0003Ig\u0010E\u000b\n\u0003\u000e", "dc45cb7f30fb40d8948", 6976804175056203340L, "\u3213\u391f\ua2ae\u6401\u3257\u390b\ua2ac\u6409\u3215\u3950\ua2a2\u6409\u3209\u3950\ua282\u6409\u3209\u3938\ua2b1\u640c\u321c", -785436039));
                Class[] classArray = new Class[0xFFFF8209 & 0x41];
                classArray[0xFFFF8004 & 0x11B3] = String.class;
                Object[] objectArray = new Object[0x90D & 0x4071];
                objectArray[0xFFFFF604 & 0x82A] = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"XS@\u0002\u001e^S\\Q\u001caD@\b^U", "AGT\u0010D@[\\Q", "\u001a{\u001f/ZSDS\u0019^S^UNcFD\b\\U\u0002", "286c0a98cff245fea0c310", 3388460440034572804L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000e\u0005G\u0007\u001a\b\u0005\nVJ+V\u000eUW\u0010", "\u0010\u000bb\u0012F\r\n\u0003", "LM}\fU\u0012\u0005K]\u0005\nSKc@\u0016X^\u0003_", "d31f40ea943848b0a42", 522772255891388319L, object5), 0xFFFFE01E & 0xC66);
                object = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"XS\u0010Y\u001d^S\\\u0001\u001c@VT\rVQ\u0012Oq]VKLJGP\u0012]@", "\\W\u0011q]AFS\bQW", "\u001ai*RRDS\u001d\nS\\T\u001d.QX\u0003\u0002F\t\u0011tRYDRI^S_UJ)PR\u0004QF\u0003", "21f83a8ea7d643a4bfa01a", 4367886947273262951L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007\u0017S\u0017\n\u0007\b\u0006H%U\u0007KJ", "\u0001\u0003\u0015qV\b\u0015\u0012\u0013\u0013\u0005M\tJ", "N=-XX\u0010\u0007I\r\u0007\b^I{U\u0007\u0012K]O~XSD\u0007\u0016\r\u0007\b\u0001IJ\u0004\u0000^]\u0005\u0012\u001dq\t\b\u0015\u0012\u0013\u0013\u0005L\t\u0014]", "ffa2982857064f99", 8087649055160732184L, object6, classArray), objectArray);
                Object object7 = HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007C\u0005M\n\u0007\bRH\u0014\u0006\u0000_\u0006\u0005A\u001d+\u0003A\fZ\u0000", "\u000f\bC\u000b\b\u0003", "N*_\u0005\u0015\u0007I\nT\b\u0001L)Q\t\u0003VG]=y\u000eT\u0012\u0007LY\u0007\bRI|W\fPP\u0012]M(\fT\u0010T\u001a\n\u0007]\u0001\u001a)\u0004\u000eV\u0005\u0012]", "f55dc35349034bbcb3d2e5e2", 1988363484617745388L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"ZQB\u0002\u001c\\Q^S\u001es^QEA", "WU@.WDX_P", "\u0018|^\u0002DQ\u001f\\U^W\u001dcB@YZQ\u000bk(\t\u0005\u0015Q\u001dXQ^U\u001f'XQ\u0017E\u000b\u0019/\tQDQ\u001dXQ^Q\u001f@UV\u000fSSD\u001f.QFXYP\u000b", "024c26dd00a04df5b3c0fd5", 5454351455181773269L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\f\u0007CYJ\n\u0007\bRH)\u0006\f\u0000\u0007\u0012", "\u0001\u0003A{\b\u0007\u0015\u0015", "NOyR\u0005\u0010\u0007IY\u0007\b\u0003I&\b\u0007F\u0016]", "f458deb667d3482d8", 4710705029873563065L, object), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"VZ\fKSMPP\r]PSCS\\\u001b\tE^LN\u0004K\u0016\u001bz2^LdT\u0017\u0012", "W\rXQ\u0004V\u0004\u0003P\u0003T\n\u0001\u0005\u0004PYW\u0005", "\u001dy\u000b\u0004DT\u001aY\u0000[R\u001dfB@\\\u000fQ\u000e|\u0010)S\u0004CSNYT]RJ2AK_[R^", "53ae269e84284c71b", 5483772040366984326L, "\u9872\u391b\ua2ac\u6423\u987a\u3913\ua2b5\u6405\u987b\u390a", -111962091), (Class[])new Class[0xFFFF8244 & 0x410]), object, (Object[])new Object[0x1008 & 0x430]);
                if (object7 == null || HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"^U\u0013R\u0019XUZ\u0002\u001agCF\fYS", "]G ^G@M", "\u001c\u001d?", "40e37eec2b0e40e0", 5213317978057882872L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XS\u0013S\u001f^S\\\u0002\u001c}SXQRF", "F]6FC[\\U", "\u001a\u001b)XPDS\u001d\tS\\V\u001dgE@\fZU\t", "29e21424324c4abe99e", 5521769696199916318L, object7)) != false || HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000b\u0000\u0012\u0000H\r\u0000\u000f\u0003O.\u0004\u000b\u0006\u0005\u0015", "\u0004\u0010\u0011\u0000\n\u0012", "I-\u000e\u0000\u0010\u0000N\r\u0005\u000f\u0006I.\u0001\f\u0004\u0007\u0017ZH9", "a0dafcca5631466", 100205077175318732L, object7, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[YJRLQQX\\QRB]]\u001a\\K_M\u0011\u0005\u0014\u0017\u001a{g_M5U\u0011G", "V\f\rP\u0005W\u0005\u0002\u0005\u0002U\u000b\u0000\u000b\u0005Q\fY\u0004", "\u001cx^\u0005EU\u001bXUZS\u001cgLA]Z_\u000f}O(\f\u0005BR\u001bXU\fSLg@\u0014QZS_", "4b4d38fc4af2409a8791d194", 742816591508571054L, "\u2de2\u3925\ua2e8\u645b\u2dc8\u3945\ua2eb\u6457\u2d94\u3974\ua2f8\u6440\u2da6\u3921\ua287\u643f\u2dd9\u395e\ua287\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua287\u6440\u2dd9\u395e\ua287\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua287\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u3921\ua287\u643f\u2da6\u3921\ua2f8\u6440\u2dd9\u395e\ua2f8\u646a\u2dd9\u3902\ua2f8\u6440\u2da6\u395e\ua284\u6448\u2da6\u3957\ua287\u6440\u2da6\u3921\ua2f8\u643f\u2da6\u3921\ua2f8\u6440\u2da6\u3921\ua287\u641c\u2dd9\u3902\ua287\u641c\u2dd9\u3902\ua2f8\u6440\u2dd9\u395e\ua287\u643f\u2da6\u395e\ua2f8\u643f\u2da6\u395e\ua287\u641c\u2dd9\u3902\ua2f8\u643f\u2da6\u3921\ua287\u643f\u2dd9\u395e\ua2a4\u643f\u2dd9\u395e\ua2f8\u643f\u2d85\u3921\ua287\u6440\u2dd9\u3974\ua2f8\u641c\u2dd9\u3902\ua2f8\u641c\u2dd9\u3902\ua2f8\u641c\u2dd9\u3959\ua287\u643f\u2dd6\u395e\ua287\u6440\u2da5\u3951\ua2f8\u643f\u2da6\u3902\ua2f8\u643f\u2da6\u3902\ua2f8\u641c\u2dd9\u395e\ua2f8\u644f\u2dd9\u3921\ua2f8\u643c\u2dd6\u395e\ua287\u6400\u2dd9\u3902\ua2f8\u641c\u2dd6\u395e\ua2f7\u6440\u2da6\u3921\ua2a4\u6440\u2dd9\u395e\ua2a4\u6440\u2d85\u3951\ua2f8\u643f\u2dd9\u3922\ua2f8\u646a\u2dd9\u3902\ua2f8\u641c\u2da6\u3902\ua2f8\u641c\u2dd9\u3902\ua2f8\u641c\u2dd9\u3902\ua2f8\u6440\u2da6\u3921\ua2f7\u6440\u2dd1\u3921\ua287\u641c\u2dd9\u3902\ua287\u641c\u2dd9\u3902\ua287\u643f\u2d85\u395e\ua2f8\u643f\u2da6\u3951\ua2f8\u6448\u2da6\u3902\ua2f8\u641c\u2dd9\u395e\ua2f8\u645c\u2da5\u3921\ua287\u6440\u2da5\u395e\ua2f8\u643f\u2d85\u395e\ua2a4\u6440\u2dd1\u3921\ua2f1\u6440\u2d85\u3974\ua2f8\u641c\u2da6\u3921\ua287\u643f\u2dd6\u3902\ua287\u641c\u2da6\u3902\ua2f8\u6440\u2da5\u3921\ua287\u643f\u2d85\u3922\ua287\u643f\u2da6\u3902\ua284\u643f\u2da6\u3902\ua287\u643f\u2da6\u3921\ua287\u643c\u2da6\u3921\ua287\u641c\u2da5\u3921\ua287\u644c\u2da6\u3902\ua287\u641c\u2da5\u3921\ua284\u643f\u2da6\u3921\ua2f7\u6440\u2dd1\u3921\ua2f1\u643f\u2d85\u3922\ua287\u643f\u2da6\u3951\ua2f8\u646a\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u395e\ua2f8\u6440\u2dd9\u3974\ua2d2\u6435\u2d8a\u391b\ua2aa\u645a\u2dd9\u3947\ua2e9\u6452\u2dca\u394c\ua2d2\u6432\u2d9c\u390d\ua2b7\u6415\u2d8b\u391d\ua2bd\u645a\u2dd9\u394a\ua2eb\u6454\u2dc8\u3974\ua290\u6401\u2d8a\u3916\ua2e2\u6440\u2dc8\u391d\ua2e0\u6457\u2dce\u394b\ua2ee\u6452\u2d9b\u391b\ua2be\u6454\u2dcd\u391b\ua2b9\u6451\u2d98\u391b\ua2ed\u6405\u2d9c\u3948\ua2ea\u6401\u2d9b\u394e\ua2e1\u6457\u2dcc\u3947\ua2bc\u6454\u2d9a\u391c\ua2ed\u6453\u2dcd\u391c\ua2be\u6450\u2d9a\u3947\ua2e0\u6457\u2dcd\u3949\ua2e1\u6452\u2dc0\u394c\ua2e0\u6403\u2d9f\u3948\ua2ba\u6450\u2dc1\u3949\ua2ef\u6405\u2dcc\u391a\ua2bc\u6452", -883806727)) != false) break block4;
                Object object8 = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZQ\u0010\u0003\u001e\\Q^\u0001\u001es\\QAC", "V_\u0014,Q]U", "\u0018|\f\u0003FQ\u001f\\\u0007^W\u001fcFBY\bU\u000b\u0019\u007f\bR\u0014Q\u001f\nQ^W\u001fr\nQ@A\u000b", "00fb023127fb4c3f8a304b6", 115306760074868719L, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"W[\f\u0016XLQQ\r\\QXB\\W\u001a\tJ_MGYBK\u001aq2_McU\u0014\u0012", "V\fX\f\u000fW\u0005\u0002P\u0002U\u0001\u0000\n\u000fQYX\u0004", "\u001cx\u000bYOU\u001bX\u0000ZS\u0016gMK]\u000f^\u000f}\u0019tZYBXNXUZSI2@BPZS\u0003", "44a8990f2dd342d0a5fd67b", 5296163729566751073L, "\ud829\u391f\ua2ae\u6401\ud86d\u3912\ua2b9\u640e\ud824\u3950\ua28b\u6419\ud830\u390a\ua2bd\u640d", -63776701));
                Object object9 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"RY\u0010Q\u001dTYV\u0001\u0016{_YC@", "_]\u0012tV[TY\u0014]\\uQU_\\", "\u0010t\fQEY\u0017T\u0007V_\u001ckDAQ\bW\u0003\u0011{ZVFY\u001c\nYVW\u0017\u0014\u0003^[U[L\u001fvQUTT]", "80f0307fa5ed", 6461020777041431423L, object8, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"UY\b\u0017RNSS\t^SR@\u0006]\u0018\r\u0010]O\u0013X\u0016J\u0018{6]O4WG\u0016", "T\u000e\\\r\u0005U\u0007\u0000T\u0000W\u000b\u0002P\u0005S]\u0002\u0006", "\u001ez\u000fXEW\u0019Z\u0004XQ\u001ce\u0017A_\u000b\u0004\r\u007fMu\u000eX@RJZW\rQ\u001a6B\u0016\nXQ\u0002", "6ce93cd572c34b", 6710071898076940077L, "\u273a\u390c\ua2aa", -1115609249));
                Object object10 = HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"YR\u0013RH_R]\u0002\u001dA\u0003U\\\u0003P\u0011\u001euZ\u0007_\u0006", "TV\u0011g\u001fCV", "\u001b\u001a)Y\u0007ER\u001c\tR]\u0001\u001cs\nR\u0016C\b", "30e3f0bc3afe4b268", 8245116167621829519L, object9);
                Class[] classArray2 = new Class[1 & 0xFFFFE121];
                classArray2[0xFFFFC804 & 0x2529] = String.class;
                Object[] objectArray2 = new Object[0x5121 & 0x201];
                objectArray2[0x6630 & 0x9C9] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[W_K\u0000@]]^P]\u0000NP\u000f\u0016ZFSA@\u0004E\u0016\u0016)aSA6Y\u0013A", "Z\u0000\u000bQW[\t\u000e\u0003\u000eYY\f\u0006W]\nT\b", "\u0010tX\u0004\u0017Y\u0017TSV_NkA\u0013Q\\R\u0003q\u001e)]\u0004N\u0000\u001dTY\u000f_NaLE\\V_^", "8a2ea57a649c4231a9dbcc", 7250389984607659488L, "\u21b2\u393a\ua2b1\u6412\u218c\u391d\ua2ac\u640c\u218c\u391f\ua2b3\u6413\u21b4\u395e\ua29d\u6412\u219b\u3911\ua2aa\u6440\u21ca\u394e\ua2e8\u6451", 1919295977);
                HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"SX\u0017\u0005\u001dUXW\u0006\u0017KV_\bVZ\u0015Jt\\\u0011\f\n\u0000", "PW\u0017\u000bX\\", "\u0011u\u000b\u0005EX\u0016U\u0000W^\u001cv\u0006Y\\\u0002\u0010\u0002b)\u000e\u0004\u0012X\u001c\rXWW\u0016,\u0003S\u0000\u0007M\u0002M(SQOQNUX\n^\u001fv[\u000e\u0001ZM\u0002", "90ad3dec5d74458597c4", 1665931963536046734L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XS\u0010\u0002\u001b^S\\\u0001\u001cqYS\u0012F", "UW\u0012'PQ^S\u0014WVxW\u0015]]\u0002", "\u001a~\f\u0002CS\u001d^\u0007\\U\u001aa\u0015G[\b\u0006\ti{\tV\u0015S\u001a\nS\\S\u001d&\nSD\u0012\t\u001b/\tSBS\u001b\nS\\\u0006\u001dFWT\u000f\u0004QF\u001d.\u0003AZ\u000e\u0002\t", "24fc5a7e23954d2eb67", 2287781640923077893L, object10, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0006\n]\u001dP\u001d\u0000\u0000\\\r\u0000P\u0013W_KXA\u000e\u001cER@@Kyc\u000e\u001cc\u0004JC", "\u0007]\t\u0007\u0007\u0006TS\u0001S\u0004\tQ\u0001\u0007\u0000\bSU", "M)ZRG\u0004J\tQ\u000b\u0002\u001e6FC\f^U^,\u001b\u007fXR\u0013P\u001f\t\u0004Z\u0002\u0017c\u0011@[\u000b\u0002\b", "e40312284e9e4d5fbde0", 4334443114657954213L, "\u2fa7\u390c\ua2b1\u640e\u2fa3\u3912\ua2b6", -2081214505), (Class[])classArray2), HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\b\u0003BQ\u001b\u000e\u0003\fSL\u0010P\u0004XP\u0001@\u001a$\u000b\u0007\\\u0006", "\u0005\u0007@", "J.^QC\u0003M\u000eU\f\u0005\u001a-V_\u0007W@YK.Z\u0003F\u0003\u001aX\u0003\f\u0005M.V\b\u0007W\u0016Y", "bb4054ba33b54", 189631403276894807L, object9, null), (Object[])objectArray2);
                Class[] classArray3 = new Class[0x3CC9 & 0x25];
                classArray3[0xFFFF8506 & 0x3A39] = String.class;
                Object[] objectArray3 = new Object[0x4C31 & 9];
                objectArray3[0x1DA1 & 0x242] = HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"[WU\u001fX@]]TP]XN\\W\u0016PJSA\u0013P\u0016B\u0016qkSA5YFK", "Z\u0000\u0001\u0005\u000f[\t\u000e\t\u000eY\u0001\f\n\u000f]\u0000X\b", "\u0010tRPOY\u0017TYV_\u0016kMKQV^\u0003qM}\u000ePNX\u0017TY\f_\u001bkL\u0016PV_\n", "8b8199d4f51f43599ec10", 3979391366422340906L, "\u9a7d\u393a\ua2b1\u6412\u9a43\u391d\ua2ac\u640c\u9a43\u391f\ua2b3\u6413\u9a7b\u395e\ua288\u640c\u9a43\u391f\ua2ab\u6405\u9a06\u391a\ua2b7\u6417\u9a48\u3912\ua2b7\u6401\u9a42\u395e\ua2ac\u6408\u9a4f\u390d\ua2f8\u6412\u9a43\u390d\ua2b7\u6415\u9a54\u391d\ua2bd\u6440\u9a47\u3919\ua2b9\u6409\u9a48\u395f\ua2f8\u644d\u9a06\u3916\ua2ac\u6414\u9a56\u390d\ua2e2\u644f\u9a09\u391a\ua2b1\u6412\u9a43\u391d\ua2ac\u640c\u9a43\u391f\ua2b3\u6413\u9a08\u390a\ua2b7\u644f\u9a54\u391b\ua2ab\u640f\u9a53\u390c\ua2bb\u6405\u9a55\u3951\ua2ec\u6453\u9a12\u394f", -2111202778);
                HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002D\u0004\u0017\u000f\u0002\rUM\u0011\\\u0005Z\\\u0000F\u0018.\u0006F\r]\u0001", "\n\rD\nR\u0006", "K/X\u0004O\u0002L\u000fS\r\u0004\u0016,TS\u0006QBX8~\u000fS\u0013\u0002\u0016^\u0002\rRLyP\tWU\u0017XL)\tT\u0015T\u001d\u000f\u0002X\u0004\u001a,\u0001\u000fS\u0000\u0017X", "c52e962617d64db", 3264666819326108724L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"_T\u0014P\u001aYT[\u0005\u001bvXT\u0015G", "RP\u0016uQVYT\u0010PQyP\u0012\\Z\u0006", "\u001dy\bPBT\u001aY\u0003[R\u001bf\u0012F\\\f\u0001\u000en([\u0005GT\u001b\u000eT[^\u001a!\u000eT\u0017\u0015\u000e\u001c}[TOT\u0016\u000eT[\u0001\u001aKPS]\u0003VA\u001a|\u0007@]\t\u0006\u000e", "59b14fdb7826", 5821973997448102252L, object10, HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0005\tX\u001cR\u001e\u0003\u0003Y\u000e\u0003R\u0010\u0001]H]\u0017\r\u001fASDAH{f\r\u001fd\u0007KF", "\u0004^\f\u0006\u0005\u0005WP\u0004P\u0007\u000bRW\u0005\u0003\r\u0005V", "N*_SE\u0007I\nT\b\u0001\u001c5\u0010A\u000f[\u0003]/\u001f~\\S\u0010R\u001a\n\u0007]\u0001\u0016f\u0012D\r\b\u0001\t", "f3523d69fa7b43f5921d34", 6904808077869608225L, "\u1fd2\u390c\ua2b1\u640e\u1fd6\u3912\ua2b6", -747364446), (Class[])classArray3), HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\u000b\u0000\u0015PH\r\u0000\u000f\u0004O\u0013\u0003\u0007T\u0003\u0002\u0017\u0016'\bR]S", "\u0006\u0004\u0017", "I-\tP\u0010\u0000N\r\u0002\u000f\u0006I.Z\f\u0004\u0000LZH{[VG\u0000I\u000f\u0000\u000fTNx\u0001\u000bR[\u0015Z", "a3c1f877417b4701b452740f", 6771994356864223152L, object9, null), (Object[])objectArray3);
                HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\u000f\u0004AX\u001c\t\u0004\u000bPK\u0017W\u0003[W\u0006C\u0019(\u0000BQY]", "\f\u000bAVY\u0000", "M)]XD\u0004J\tV\u000b\u0002\u001d*UX\u0000TC^>zSWO\u0004\u001d[\u0004\u000b\u0002JwU\u000fST\u0011^\u0010u\u000f\u0004\u0013\u0004\u0018\t\u0004Y\u0002J*\u0007SR\u0006\u0011^", "ee792768469a43e7930", 6946545450719811762L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"\\W\u0017X\u001eZWX\u0006\u0018u\\WAC", "QS\u0015tUB^Y\u0005", "\u001ez\u000bXFW\u0019Z\u0000XQ\u001feFB_\u000fU\rmtSYOW\u001f\rWX\u0006\u0019s\rWKA\r\u001fuSW\u0017WN\rWXU\u0019\u0013SPUWUB\u0019t\u0004D^]\u0005\r", "6aa902805b134369975ca", 6339932796471321545L, HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"SXO\u0005MUXW^\u0017v\u0001SS\u0000M", "^\\M'\u000fXJJ", "\u0011\u0010u\u000e\u0002OX\u0016UXW\u0004\u0016u\u000fXJE\u0002", "969dc6dcd13b4ffa94d1", 1541232358955304213L, object), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"ZV\\\u0019VA\\\\]Q\\VO\u0004Y\u0017Y\u0012R@\u0015V\u0010D\u0017\u007fbR@gXGB", "[\u0001\b\u0003\u0001Z\b\u000f\u0000\u000fX\u000f\rR\u0001\\\t\u0000\t", "\u0011u[VAX\u0016UPW^\u0018j\u0015EP_\u0006\u0002pK{\bVOV\u001eUX^^\u001abM\u0010\bW^\f", "90177ab5eda74c", 676568629794838708L, "\u3d8d\u3912\ua2b7\u6413\u3d8b", 963919342), (Class[])new Class[0x170A & 0x40]), object, (Object[])new Object[0xFFFF8003 & 0x10C0]);
                return (0x2003 & 0xFFFFD201) != 0;
            }
            try {
                HSkyWars.c8239b8521954("DirectLeaks", 139, (Object)"XS\u0010QL^S\\\u0001\u001c@\u0007T[\u0007Q\u0012\u0019\u007fW\u0011X\nT", "[\\\u0010_\tW", "\u001a~\fQ\u0014S\u001d^\u0007\\UM}U\bW\u0005C\ti)Z\u0004FSM\nS\\\u0005\u001d)\u0004X\u0000TF\t\u0019|X\u0003D\u0003I^SYUM}PZRQF\t", "2bf0b7ef553c4", 5452652712589131075L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\\W\u0017\u0004\u001bZWX\u0006\u0018uYWDF", "QS\u0015(PB^Y\u0005", "\u001ez\u000b\u0004CW\u0019Z\u0000XQ\u001aeCG_\u000fP\rm-\u000f\u0000\u0013W\u001a\rWX_\u0019u\rW\u0012D\r\u001f)\u000fWNW\u0017\rWXP\u0019JSP\tRUB\u0019(\u0004A^X\u0005\r", "68ae57a6562a45919", 348399005297473989L, HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\t\u0002EUO\u000f\u0002\rTM,\u0003\t]\u0002\u0017", "\u0004\u0006Gw\r\u0002\u0010\u0010", "KJ\u007f^\u0000\u0015\u0002L_\u0002\r\u0006L{\r\u0002@KX", "c434a8ffa1e14983a0e2bc8", 6409709999309804934L, object), HSkyWars.c8239b8521954("DirectLeaks", 140, (Object)"\u0001\rYO\u0002\u001a\u0007\u0007X\n\u0007\u0002\u0014\u0001\rL\\\u0017\t\u001bA\u0000D\u0012L+g\t\u001b2\u0003CG", "\u0000Z\rUU\u0001ST\u0005T\u0003[VWU\u0007\f\u0005R", "J.^\u0000\u0015\u0003M\u000eU\f\u0005L1\u0010\u0011\u000bZ\u0003Y+\u001f-\\\u0000\u0014\u0002\u001b\u000e\u0003\u000b\u0005\u001eg\u0016D\r\f\u0005Z", "be4acd6132ea47c3862cdc", 162262003173483610L, "\u5994\u3912\ua2b7\u6413\u5992", -462005769), (Class[])new Class[0x2C & 0x2300]), object, (Object[])new Object[0x1800 & 0xFFFF8300]);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return (0x143 & 0) != 0;
    }

    public WinEffectManager getWinEffectManager() {
        return this.winEffectManager;
    }

    public RankManager getRankManager() {
        return this.rankManager;
    }

    public static void e8a71856c7a94ffaa892() {
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0xFFFF9405 & 0x41CB);
            HSkyWars.c8239b8521954("DirectLeaks", 141, (Object)"\\WBP\u001fCB_X\u0018U^XUDDFSXB\u001bbVYSUAZSPbQFSTRfY^]sLSWABYD", "EU\\TUCZS", "\u001ez^PGW\u0019ZUXQ\u001edC_XUTZS\u000e{y[WGU\u0019C@_U\u001bUZXUCCCSZB\u001b`_[ScZ_B\n\u001fz\\WGU\u001eCB]Z\u0019WY_RCDDSXE\u001ebW^QPCZPRpABDDS\r", "6441165982fd48669", 3052070086135861239L, scheduledThreadPoolExecutor, HSkyWars::6ecd12a90c8, (long)(0xC890E20301228EA7L & 0x20094127L), (Object)((Object)TimeUnit.MINUTES));
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public PerkManager getPerkManager() {
        return this.perkManager;
    }

    public boolean isPlaceholderapi() {
        return this.placeholderapi;
    }
}

