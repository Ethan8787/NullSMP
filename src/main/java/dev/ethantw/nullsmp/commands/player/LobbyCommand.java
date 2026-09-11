package dev.ethantw.nullsmp.commands.player;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;

import dev.ethantw.nullsmp.NullSMP;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

@CommandInfo(name = "lobby", aliases = {"l"}, permission = "useful.player.lobby", description = "Back to lobby", override = true)
public class LobbyCommand implements NontageCommand{
    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player p)) return;
        sendToLobby(p);
    }

    private void sendToLobby(Player player) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("Connect");
        out.writeUTF("lobby");
        player.sendPluginMessage(NullSMP.getInstance(), "BungeeCord", out.toByteArray());
    }
}