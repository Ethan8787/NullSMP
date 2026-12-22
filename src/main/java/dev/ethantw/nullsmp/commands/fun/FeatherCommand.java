package dev.ethantw.nullsmp.commands.fun;

import dev.ethantw.nullsmp.constants.Messages;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

import java.util.ArrayList;
import java.util.List;

@CommandInfo(name = "feather", permission = "useful.fun.feather", description = "Give custom flying item, right click to use", override = true)
public class FeatherCommand implements NontageCommand {
    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (!(sender instanceof Player p)) return;
        ItemStack feather = new ItemStack(Material.FEATHER);
        ItemMeta m = feather.getItemMeta();

        if (m != null) {
            m.setDisplayName(ChatColor.RESET + Messages.FEATHER_NAME);

            List<String> lore = new ArrayList<>();
            lore.add("§7Right click to use");
            m.setLore(lore);
            m.addEnchant(Enchantment.UNBREAKING, -32769, true);
            m.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS);

            feather.setItemMeta(m);
        }
        p.getInventory().addItem(feather);
    }
}
