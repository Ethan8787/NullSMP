package dev.ethantw.nullsmp.managers;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public class ConfigManager {
    private final JavaPlugin plugin;

    public ConfigManager(JavaPlugin plugin) {
        this.plugin = plugin;

        File configFile = new File(plugin.getDataFolder(), "config.yml");

        if (!configFile.exists()) {
            plugin.getDataFolder().mkdirs();
            plugin.getConfig().set("discord.token", "");
            plugin.getConfig().set("discord.status-channel-id", "YOUR_CHANNEL_ID_HERE");
            plugin.saveConfig();
        }
    }

    public String getStatusChannelId() {
        return plugin.getConfig().getString("discord.status-channel-id", "");
    }
}