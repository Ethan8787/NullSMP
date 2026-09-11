package dev.ethantw.nullsmp.listeners;


import dev.ethantw.nullsmp.NullSMP;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import top.nontage.nontagelib.annotations.AutoListener;

@AutoListener
public class CombatTagListener implements Listener {
    @EventHandler
    public void onDamage(EntityDamageByEntityEvent e) {
        if (!(e.getEntity() instanceof Player victim)) return;
        Player attacker = null;
        if (e.getDamager() instanceof Player p) {
            attacker = p;
        } else if (e.getDamager() instanceof Projectile proj && proj.getShooter() instanceof Player p) {
            attacker = p;
        }
        if (attacker == null) return;
        if (attacker.equals(victim)) return;
        var manager = NullSMP.getInstance().getCombatTagManager();
        manager.tag(attacker);
        manager.tag(victim);
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        Player victim = e.getEntity();
        Player killer = victim.getKiller();
        var manager = NullSMP.getInstance().getCombatTagManager();
        manager.clear(victim);
        if (killer != null) {
            manager.clear(killer);
        }
    }
}