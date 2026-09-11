package dev.ethantw.nullsmp.commands.player;


import dev.ethantw.nullsmp.NullSMP;
import dev.ethantw.nullsmp.utils.TeleportUtil;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

import java.util.ArrayList;
import java.util.List;

@CommandInfo(name = "tpcancel", permission = "useful.player.tpcancel", description = "Cancel an active teleport session", override = true)
public class TpcancelCommand implements NontageCommand {

    private final TeleportUtil teleportUtil = NullSMP.getInstance().getTeleportUtil();

    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) return;
        teleportUtil.handleTpcancelCommand(player, args);
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, String label, String[] args, Location location) {
        return new ArrayList<>();
    }
}