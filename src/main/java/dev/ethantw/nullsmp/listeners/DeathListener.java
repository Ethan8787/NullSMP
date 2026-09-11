package dev.ethantw.nullsmp.listeners;


import dev.ethantw.nullsmp.NullSMP;
import dev.ethantw.nullsmp.managers.DataManager;
import dev.ethantw.nullsmp.managers.GameManager;
import dev.ethantw.nullsmp.models.PlayerData;
import dev.ethantw.nullsmp.utils.LuckPermsUtil;
import dev.ethantw.nullsmp.utils.TranslationUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import top.nontage.nontagelib.annotations.AutoListener;

import java.util.UUID;

@AutoListener
public class DeathListener implements Listener {

    private final LuckPermsUtil luckPermsUtil = NullSMP.getInstance().getLuckPermsUtil();
    private final TranslationUtil translationUtil = NullSMP.getInstance().getTranslationUtil();
    private final GameManager gameManager = NullSMP.getInstance().getGameManager();
    private final DataManager dataManager = NullSMP.getInstance().getDataManager();

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent e) {
        Player victim = e.getEntity();
        Player killer = victim.getKiller();
        UUID vUUID = victim.getUniqueId();

        PlayerData victimData = dataManager.getPlayerData(vUUID);
        victimData.deaths++;
        gameManager.resetKillStreak(vUUID);

        if (killer != null && !killer.equals(victim)) {
            PlayerData killerData = dataManager.getPlayerData(killer.getUniqueId());
            killerData.kills++;
        }

        EntityDamageEvent damageEvent = victim.getLastDamageCause();
        Component message = translationUtil.buildDeathMessage(
                luckPermsUtil,
                gameManager,
                victim,
                damageEvent
        );

        Location loc = victim.getLocation().clone();
        gameManager.setDeathLocation(vUUID, loc);

        e.deathMessage(message);
    }
}