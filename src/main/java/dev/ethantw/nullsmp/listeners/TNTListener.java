
package dev.ethantw.nullsmp.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import top.nontage.nontagelib.annotations.AutoListener;

@AutoListener
public class TNTListener implements Listener {
    @EventHandler
    public void onTNTExplode(EntityExplodeEvent e) {
        if (!(e.getEntity() instanceof TNTPrimed)) return;
        Location loc = e.getLocation();
        for (int i = 0; i < 2; i++) {
            loc.getWorld().spawn(loc, TNTPrimed.class);
        }
    }
}
