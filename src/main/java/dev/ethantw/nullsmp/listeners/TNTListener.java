package dev.ethantw.nullsmp.listeners;

import org.bukkit.Location;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import top.nontage.nontagelib.annotations.AutoListener;

@AutoListener
public class TNTListener implements Listener {
    private static final float EXPLOSION_POWER = 1000.0f;
    private static final int TNT_COUNT = 100;

    @EventHandler
    public void onTNTExplode(EntityExplodeEvent e) {
        if (!(e.getEntity() instanceof TNTPrimed)) return;
        e.setYield(EXPLOSION_POWER);
    }
}

//    @EventHandler
//    public void onTNTExplode(EntityExplodeEvent e) {
//        if (!(e.getEntity() instanceof TNTPrimed)) return;
//
//        Location loc = e.getLocation();
//
//        for (int i = 0; i < TNT_COUNT; i++) {
//            TNTPrimed tnt = loc.getWorld().spawn(loc, TNTPrimed.class);
//            tnt.setYield(EXPLOSION_POWER);
//            tnt.setFuseTicks(40);
//        }
//    }