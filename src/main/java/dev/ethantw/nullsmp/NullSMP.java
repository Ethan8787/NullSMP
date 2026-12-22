package dev.ethantw.nullsmp;

import com.github.retrooper.packetevents.PacketEvents;
import dev.ethantw.nullsmp.constants.Messages;
import dev.ethantw.nullsmp.managers.*;
//import dev.ethantw.nullsmp.patch.GsitPatch;
import dev.ethantw.nullsmp.tasks.PlayerUpdateTask;
import dev.ethantw.nullsmp.utils.*;
//import dev.iiahmed.disguise.DisguiseManager;
import io.github.retrooper.packetevents.factory.spigot.SpigotPacketEventsBuilder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
//import top.nontage.jniil.agent.JNIILBootstrap;
//import top.nontage.jniil.injector.functional.FunctionalInjector;
//import top.nontage.jniil.injector.functional.MethodInfo;
//import top.nontage.jvmcontext.JvmContext;
import top.nontage.nontagelib.command.NontageCommandLoader;
import top.nontage.nontagelib.listener.ListenerRegister;

public final class NullSMP extends JavaPlugin {

    private static NullSMP instance;

    private AceUtil aceUtil;
    private BotUtil botUtil;
    private CrashUtil crashUtil;
    private HomeUtil homeUtil;
    private IPTrackerUtil ipTrackerUtil;
    private LuckPermsUtil luckPermsUtil;
    private MessageUtil messageUtil;
    private PlayerUtil playerUtil;
    private SnowballUtil snowballUtil;
    private TeleportUtil teleportUtil;
    private TranslationUtil translationUtil;
    private NickUtil nickUtil;
    private PlayerBlockingUtil playerBlockingUtil;
    private PlayerUpdateTask playerUpdateTask;
    private PlaceHolderManager placeHolderManager;
    private GameManager gameManager;
    private DataManager dataManager;
    private CombatTagManager combatTagManager;
//    private DiscordManager discordManager;
    private ConfigManager configManager;
    private EconomyManager economyManager;

    @Override
    public void onLoad() {
        PacketEvents.setAPI(SpigotPacketEventsBuilder.build(this));
    }

    @Override
    public void onEnable() {
        instance = this;
        printStartupBanner();
        initServices();
        hookDependencies();
        registerCommands();
        registerListeners();
        sendDevMessage();
    }

//    private void initJNIIL() {
//        JNIILBootstrap.install(JNIILBootstrap.MODE.NATIVE);
//        System.out.println("Init JNIIL");
//        try {
//            new FunctionalInjector().inject(new GsitPatch());
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }

    @Override
    public void onDisable() {
        shutdownServices();
    }

    private void initServices() {
        configManager = new ConfigManager(this);
        luckPermsUtil = new LuckPermsUtil(this);
        playerBlockingUtil = new PlayerBlockingUtil(this, luckPermsUtil);
        messageUtil = new MessageUtil(this);
        snowballUtil = new SnowballUtil(this);
        ipTrackerUtil = new IPTrackerUtil(this);
        nickUtil = new NickUtil(this);
        gameManager = new GameManager();
        playerUtil = new PlayerUtil(gameManager);
        dataManager = new DataManager(this);
        combatTagManager = new CombatTagManager();
        playerUpdateTask = new PlayerUpdateTask(this);
        teleportUtil = new TeleportUtil(this);
        homeUtil = new HomeUtil(this);
        translationUtil = new TranslationUtil();
        aceUtil = new AceUtil();
        botUtil = new BotUtil();
        crashUtil = new CrashUtil();
//        discordManager = new DiscordManager(this);
//        String discordToken = getConfig().getString("discord.token");
//        if (discordToken != null && !discordToken.isEmpty()) {
//            discordManager.initialize(discordToken);
//        }
        this.getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
        placeHolderManager = new PlaceHolderManager(this);
        economyManager = new EconomyManager(this);
        getLogger().info("All services initialized");
    }

    private void hookDependencies() {
//        DisguiseManager.initialize(this, true);
//        getLogger().info("ModernDisguise hooked");

        PacketEvents.getAPI().init();
        getLogger().info("PacketEvents hooked");

        getLogger().info("PlaceholderAPI hooked");
    }

    private void shutdownServices() {
        try {
//            if (discordManager != null) {
//                discordManager.shutdown();
//            }
            if (playerBlockingUtil != null) {
                playerBlockingUtil.save();
            }
            if (nickUtil != null) {
                nickUtil.close();
            }
            if (dataManager != null) {
                dataManager.saveAll();
            }
            Bukkit.getScheduler().cancelTasks(this);
        } catch (Exception ex) {
            getLogger().severe("Shutdown error: " + ex.getMessage());
        }
    }

    private void registerCommands() {
        NontageCommandLoader.registerAll(this);
        getLogger().info("All commands registered (NontageCommandLoader)");
    }

    private void registerListeners() {
        ListenerRegister.registerAll(this);
        getLogger().info("All listeners registered");
    }

    private void sendDevMessage() {
        Player p = Bukkit.getPlayer("eth4n_n");
        if (p != null) p.sendMessage(Messages.PREFIX + "§3NullSMP §bv6.2.1");
    }

    private void printStartupBanner() {
        log("&9┏━━━━━━━━━━━━━━━━━━━━━━━┓  ");
        log("&9┃ &3NullSMP &bv" + getDescription().getVersion() + " &9┃  ");
        log("&9┃ &3Author&f: &bEthan         &9┃  ");
        log("&9┗━━━━━━━━━━━━━━━━━━━━━━━┛  ");
    }

    private void log(String msg) {
        Bukkit.getConsoleSender().sendMessage(ConsoleUtil.colorize(msg));
    }

    public static NullSMP getInstance() {
        return instance;
    }

    public AceUtil getAceUtil() {
        return aceUtil;
    }

    public BotUtil getBotUtil() {
        return botUtil;
    }

    public CrashUtil getCrashUtil() {
        return crashUtil;
    }

    public HomeUtil getHomeUtil() {
        return homeUtil;
    }

    public IPTrackerUtil getIPTrackerUtil() {
        return ipTrackerUtil;
    }

    public LuckPermsUtil getLuckPermsUtil() {
        return luckPermsUtil;
    }

    public MessageUtil getMessageUtil() {
        return messageUtil;
    }

    public PlayerUtil getPlayerUtil() {
        return playerUtil;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public SnowballUtil getSnowballUtil() {
        return snowballUtil;
    }

    public PlayerBlockingUtil getPlayerBlockingUtil() {
        return playerBlockingUtil;
    }

    public PlaceHolderManager getPlaceHolderManager() {
        return placeHolderManager;
    }

    public PlayerUpdateTask getPlayerUpdateTask() {
        return playerUpdateTask;
    }

    public TeleportUtil getTeleportUtil() {
        return teleportUtil;
    }

    public EconomyManager getEconomyManager() {
        return economyManager;
    }

    public TranslationUtil getTranslationUtil() {
        return translationUtil;
    }

    public GameManager getGameManager() {
        return gameManager;
    }

    public CombatTagManager getCombatTagManager() {
        return combatTagManager;
    }

    public DataManager getDataManager() {
        return dataManager;
    }

    public NickUtil getNickUtil() {
        return nickUtil;
    }

//    public DiscordManager getDiscordManager() {
//        return discordManager;
//    }

    public static NickUtil nick() {
        return instance.nickUtil;
    }
}