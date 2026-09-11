//package dev.ethantw.nullsmp.commands.nick;
//
//
//import dev.ethantw.nullsmp.NullSMP;
//import dev.ethantw.nullsmp.constants.Messages;
//import dev.iiahmed.disguise.DisguiseManager;
//import dev.iiahmed.disguise.DisguiseProvider;
//import org.bukkit.command.CommandSender;
//import org.bukkit.entity.Player;
//import top.nontage.nontagelib.annotations.CommandInfo;
//import top.nontage.nontagelib.command.NontageCommand;
//
////todo: Fix nick not working properly
//@CommandInfo(name = "unnick", permission = "useful.nick.use", description = "Remove nickname", override = true)
//public class UnnickCommand implements NontageCommand {
//
//    private final DisguiseProvider provider = DisguiseManager.getProvider();
//
//    @Override
//    public void execute(CommandSender sender, String label, String[] args) {
//        if (!(sender instanceof Player p)) {
//            sender.sendMessage(Messages.PREFIX + "§cOnly players can use this command.");
//            return;
//        }
//
//        String current = NullSMP.nick().getNickname(p);
//        if (current == null) {
//            p.sendMessage(Messages.PREFIX + "§cYou are not nicked.");
//            return;
//        }
//
//        provider.undisguise(p);
//        NullSMP.nick().removeNickname(p);
//
//        p.sendMessage(Messages.PREFIX + "§aUnnicked.");
//    }
//}