
package dev.ethantw.nullsmp.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import top.nontage.nontagelib.annotations.AutoListener;

@AutoListener
public class TNTListener implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void onExplosionPrime(ExplosionPrimeEvent e) {
        Bukkit.getLogger().info(
                "[NullSMP] DEBUG: ExplosionPrimeEvent -> " +
                        e.getEntity().getType()
        );
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onEntityExplode(EntityExplodeEvent e) {
        Bukkit.getLogger().info(
                "[NullSMP] DEBUG: EntityExplodeEvent -> " +
                        e.getEntity().getType() +
                        " | Cancelled: " + e.isCancelled()
        );

        if (!(e.getEntity() instanceof TNTPrimed)) return;

        Location loc = e.getLocation();
        World world = loc.getWorld();

        if (world == null) return;

        for (int i = 0; i < 2; i++) {
            TNTPrimed tnt = world.spawn(loc.clone(), TNTPrimed.class);
            tnt.setFuseTicks(80);
        }

        Bukkit.getLogger().info(
                "[NullSMP] DEBUG: Successfully spawned 2 TNTs!"
        );
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onBlockExplode(BlockExplodeEvent e) {
        Bukkit.getLogger().info(
                "[NullSMP] DEBUG: BlockExplodeEvent -> " +
                        e.getBlock().getType()
        );
    }
}
