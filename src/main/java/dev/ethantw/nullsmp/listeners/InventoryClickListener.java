package dev.ethantw.nullsmp.listeners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import top.nontage.nontagelib.annotations.AutoListener;

@AutoListener
public class InventoryClickListener implements Listener {

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        String title = ChatColor.stripColor(event.getView().getTitle());
        if (title.equals("商城選單")) {
            event.setCancelled(true);
            ItemStack clickedItem = event.getCurrentItem();
            if (clickedItem == null || clickedItem.getType().isAir()) {
                return;
            }
            Player player = (Player) event.getWhoClicked();
            switch (event.getRawSlot()) {
                case 3 -> {
                    player.closeInventory();
                    player.performCommand("shop");
                }
                case 5 -> {
                    player.closeInventory();
                    player.performCommand("sell");
                }
            }
        }
    }
}