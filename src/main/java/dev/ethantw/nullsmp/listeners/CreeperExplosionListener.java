package dev.ethantw.nullsmp.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import top.nontage.nontagelib.annotations.AutoListener;

import java.util.*;

public class CreeperExplosionListener implements Listener {
    private final HashMap<UUID, UUID> pendingCreepers = new HashMap<>();
    private final Set<UUID> approved = new HashSet<>();

    @EventHandler
    public void onExplosionPrime(ExplosionPrimeEvent event) {
        if (!(event.getEntity() instanceof Creeper creeper)) return;

        if (approved.remove(creeper.getUniqueId())) return;

        event.setCancelled(true);

        if (pendingCreepers.containsValue(creeper.getUniqueId())) return;

        Player player = creeper.getTarget() instanceof Player p ? p : null;
        if (player == null) {
            player = creeper.getWorld().getPlayers().stream()
                    .min(Comparator.comparingDouble(p -> p.getLocation().distanceSquared(creeper.getLocation())))
                    .orElse(null);
        }
        if (player == null) return;

        creeper.setAI(false);
        creeper.setMaxFuseTicks(Integer.MAX_VALUE);

        UUID creeperId = creeper.getUniqueId();
        Bukkit.getScheduler().runTask(JavaPlugin.getProvidingPlugin(getClass()), () -> {
            if (Bukkit.getEntity(creeperId) instanceof Creeper c && pendingCreepers.containsValue(creeperId)) {
                c.setFuseTicks(1);
            }
        });

        pendingCreepers.put(player.getUniqueId(), creeperId);
        openCreeperGUI(player);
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

        if (Bukkit.getEntity(creeperUUID) instanceof Creeper creeper) {
            creeper.setAI(true);
            creeper.setMaxFuseTicks(30);
            if (event.getSlot() == 3) {
                approved.add(creeperUUID);
                creeper.explode();
            } else if (event.getSlot() == 5) {
                creeper.remove();
            }
        }
        player.closeInventory();
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        if (!event.getView().getTitle().equals("Creeper Decision")) return;
        UUID id = pendingCreepers.remove(event.getPlayer().getUniqueId());
        if (id != null && Bukkit.getEntity(id) instanceof Creeper c) {
            c.setAI(true);
            c.setMaxFuseTicks(30);
        }
    }

    @EventHandler
    public void debugExplosionPrime(ExplosionPrimeEvent e) {
        Bukkit.getLogger().info(
                "[NullSMP] ExplosionPrimeEvent: " +
                        e.getEntity().getType() +
                        " | Cancelled: " + e.isCancelled()
        );
    }

    @EventHandler
    public void debugEntityExplode(EntityExplodeEvent e) {
        Bukkit.getLogger().info(
                "[NullSMP] EntityExplodeEvent: " +
                        e.getEntity().getType()
        );
    }
}