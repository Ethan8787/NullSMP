package dev.ethantw.nullsmp.listeners;

import com.destroystokyo.paper.event.entity.CreeperIgniteEvent;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import top.nontage.nontagelib.annotations.AutoListener;

import java.util.Comparator;
import java.util.HashMap;
import java.util.UUID;

@AutoListener
public class CreeperExplosionListener implements Listener {
    private final HashMap<UUID, UUID> pendingCreepers = new HashMap<>();

    @EventHandler
    public void onCreeperIgnite(CreeperIgniteEvent event) {
        Creeper creeper = event.getEntity();
        event.setCancelled(true);
        creeper.setIgnited(false);
        Player nearestPlayer = creeper.getWorld().getPlayers().stream()
                .min(Comparator.comparingDouble(p -> p.getLocation().distanceSquared(creeper.getLocation())))
                .orElse(null);
        if (nearestPlayer != null) {
            pendingCreepers.put(nearestPlayer.getUniqueId(), creeper.getUniqueId());
            openCreeperGUI(nearestPlayer);
        }

    }

    private void openCreeperGUI(Player player) {
        Inventory gui = Bukkit.createInventory(null, 9, "Creeper Decision");
        ItemStack yes = new ItemStack(Material.GREEN_STAINED_GLASS_PANE);
        ItemMeta yesMeta = yes.getItemMeta();
        yesMeta.setDisplayName("§aYes, blow up");
        yes.setItemMeta(yesMeta);
        ItemStack no = new ItemStack(Material.RED_STAINED_GLASS_PANE);
        ItemMeta noMeta = no.getItemMeta();
        noMeta.setDisplayName("§cNo, not today");
        no.setItemMeta(noMeta);
        gui.setItem(3, yes);
        gui.setItem(5, no);
        player.openInventory(gui);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!event.getView().getTitle().equals("Creeper Decision")) return;
        event.setCancelled(true);
        if (event.getCurrentItem() == null) return;
        Player player = (Player) event.getWhoClicked();
        UUID creeperUUID = pendingCreepers.remove(player.getUniqueId());
        if (creeperUUID == null) return;
        Entity entity = Bukkit.getEntity(creeperUUID);
        if (entity instanceof Creeper creeper) {
            if (event.getSlot() == 3) {
                creeper.explode();
            } else if (event.getSlot() == 5) {
                creeper.remove();
            }
        }
        player.closeInventory();
    }
}