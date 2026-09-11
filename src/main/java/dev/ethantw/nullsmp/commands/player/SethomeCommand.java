package dev.ethantw.nullsmp.commands.player;


import dev.ethantw.nullsmp.NullSMP;
import dev.ethantw.nullsmp.utils.HomeUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

@CommandInfo(name = "sethome", permission = "useful.player.sethome", description = "Set home", override = true)
public class SethomeCommand implements NontageCommand {

    private final HomeUtil homeUtil = NullSMP.getInstance().getHomeUtil();

    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) return;
        homeUtil.handleSetHome(player, args);
    }
}