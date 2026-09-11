package dev.ethantw.nullsmp.listeners;


import dev.ethantw.nullsmp.NullSMP;
import dev.ethantw.nullsmp.managers.GameManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import top.nontage.nontagelib.annotations.AutoListener;

@AutoListener
public class MovementListener implements Listener {
    private final GameManager gameManager = NullSMP.getInstance().getGameManager();

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (gameManager.isFrozen(p.getName())) {
            e.setTo(e.getFrom());
        }
    }
}
