package dev.ethantw.nullsmp.commands.player;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

import java.util.ArrayList;
import java.util.List;

@CommandInfo(name = "shopgui", permission = "useful.player.shopgui", description = "Open shop menu", override = true)
public class ShopCommand implements NontageCommand {

    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            return;
        }

        Inventory inv = Bukkit.createInventory(null, 9, ChatColor.DARK_GRAY + "商城選單");

        inv.setItem(0, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));
        inv.setItem(1, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));
        inv.setItem(2, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));
        inv.setItem(3, createGuiItem(Material.GOLD_INGOT, "&a&l購買物品", "&7點擊打開購買界面"));
        inv.setItem(4, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));
        inv.setItem(5, createGuiItem(Material.CHEST, "&c&l出售物品", "&7點擊打開出售界面"));
        inv.setItem(6, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));
        inv.setItem(7, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));
        inv.setItem(8, createGuiItem(Material.GRAY_STAINED_GLASS_PANE, " ", " "));

        player.openInventory(inv);
    }

    private ItemStack createGuiItem(Material material, String name, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
            List<String> loreList = new ArrayList<>();
            for (String line : lore) {
                loreList.add(ChatColor.translateAlternateColorCodes('&', line));
            }
            meta.setLore(loreList);
            item.setItemMeta(meta);
        }
        return item;
    }
}