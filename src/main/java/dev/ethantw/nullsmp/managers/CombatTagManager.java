package dev.ethantw.nullsmp.managers;

import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CombatTagManager {

    private final Map<UUID, Long> combatMap = new ConcurrentHashMap<>();
    private final long COMBAT_TIME = 10_000; // 10s

    public void tag(Player player) {
        combatMap.put(player.getUniqueId(), System.currentTimeMillis());
    }

    public boolean isInCombat(Player player) {
        Long last = combatMap.get(player.getUniqueId());
        if (last == null) return false;

        return System.currentTimeMillis() - last < COMBAT_TIME;
    }

    public long getRemaining(Player player) {
        Long last = combatMap.get(player.getUniqueId());
        if (last == null) return 0;

        long left = COMBAT_TIME - (System.currentTimeMillis() - last);
        return Math.max(0, left / 1000);
    }

    public void clear(Player player) {
        combatMap.remove(player.getUniqueId());
    }
}