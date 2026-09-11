package dev.ethantw.nullsmp.tasks;


import dev.ethantw.nullsmp.NullSMP;
import dev.ethantw.nullsmp.managers.CombatTagManager;
import dev.ethantw.nullsmp.managers.DataManager;
import dev.ethantw.nullsmp.models.PlayerData;
import dev.ethantw.nullsmp.utils.PlayerUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class PlayerUpdateTask extends BukkitRunnable {
    private final PlayerUtil playerUtil;
    private final DataManager dataManager;
    private final CombatTagManager combatTagManager;

    public PlayerUpdateTask(JavaPlugin plugin) {
        this.playerUtil = NullSMP.getInstance().getPlayerUtil();
        this.dataManager = NullSMP.getInstance().getDataManager();
        this.combatTagManager = NullSMP.getInstance().getCombatTagManager();
        this.runTaskTimer(plugin, 0L, 20L);
    }

    @Override
    public void run() {
        for (Player p : Bukkit.getOnlinePlayers()) {
            PlayerData data = dataManager.getPlayerData(p.getUniqueId());
            if (data != null) {
                data.playTimeSeconds++;
            }

            updateActionBar(p);
        }
    }

    private void updateActionBar(Player p) {
        List<String> statusParts = new ArrayList<>();

        if (combatTagManager.isInCombat(p)) {
            statusParts.add("§f正在§c戰鬥中 §7(" + combatTagManager.getRemaining(p) + "s)");
        }

        if (playerUtil.isVanished(p)) {
            statusParts.add("§f已§c隱身");
        }

        if (playerUtil.isNicked(p)) {
            statusParts.add("§f已§c匿名");
        }

        if (!statusParts.isEmpty()) {
            String msg = "§f你目前" + String.join("§f, ", statusParts);
            p.sendActionBar(msg);
        }
    }
}