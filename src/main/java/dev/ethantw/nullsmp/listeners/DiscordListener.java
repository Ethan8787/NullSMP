//package dev.ethantw.nullsmp.listeners;
//
//
//import dev.ethantw.nullsmp.NullSMP;
//import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
//import net.dv8tion.jda.api.hooks.ListenerAdapter;
//import org.bukkit.Bukkit;
//
//public class DiscordListener extends ListenerAdapter {
//    private final NullSMP plugin;
//
//    public DiscordListener(NullSMP plugin) {
//        this.plugin = plugin;
//    }
//
//    @Override
//    public void onMessageReceived(MessageReceivedEvent event) {
//        if (event.getAuthor().isBot()) return;
//
//        String content = event.getMessage().getContentDisplay();
//        String user = event.getAuthor().getName();
//
//        Bukkit.broadcastMessage("§9[Discord] §f" + user + ": " + content);
//    }
//}