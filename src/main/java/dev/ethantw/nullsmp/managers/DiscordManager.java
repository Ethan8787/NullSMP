//package dev.ethantw.nullsmp.managers;
//
//
//import dev.ethantw.nullsmp.NullSMP;
//import dev.ethantw.nullsmp.listeners.DiscordListener;
//import net.dv8tion.jda.api.JDA;
//import net.dv8tion.jda.api.JDABuilder;
//import net.dv8tion.jda.api.entities.channel.concrete.VoiceChannel;
//import net.dv8tion.jda.api.requests.GatewayIntent;
//
//public class DiscordManager {
//    private final NullSMP plugin;
//    private JDA jda;
//
//    public DiscordManager(NullSMP plugin) {
//        this.plugin = plugin;
//    }
//
//    public void initialize(String token) {
//        try {
//            jda = JDABuilder.createDefault(token)
//                    .enableIntents(GatewayIntent.MESSAGE_CONTENT)
//                    .addEventListeners(new DiscordListener(plugin))
//                    .build();
//            jda.awaitReady();
//            plugin.getLogger().info("Discord bot: " + jda.getSelfUser().getName());
//            plugin.getLogger().info("Servers (" + jda.getGuilds().size() + "):");
//            jda.getGuilds().forEach(guild ->
//                    plugin.getLogger().info("  - " + guild.getName() + " (" + guild.getId() + ")")
//            );
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public void renameStatusChannel(String name) {
//        if (jda == null) return;
//
//        String channelId = plugin.getConfigManager().getStatusChannelId();
//        if (channelId == null || channelId.isEmpty()) {
//            plugin.getLogger().warning("discord.status-channel-id is not set in config!");
//            return;
//        }
//
//        VoiceChannel channel = jda.getVoiceChannelById(channelId);
//        if (channel == null) {
//            plugin.getLogger().warning("Could not find Discord channel with ID: " + channelId);
//            return;
//        }
//
//        channel.getManager().setName(name).queue(
//                success -> plugin.getLogger().info("Discord status channel renamed to: " + name),
//                error -> plugin.getLogger().severe("Failed to rename channel: " + error.getMessage())
//        );
//    }
//
//    public void shutdown() {
//        if (jda != null) {
//            jda.shutdownNow();
//        }
//    }
//
//    public JDA getJda() {
//        return jda;
//    }
//}