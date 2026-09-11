package dev.ethantw.nullsmp.commands.player;

import dev.ethantw.nullsmp.NullSMP;
import dev.ethantw.nullsmp.constants.Messages;
import dev.ethantw.nullsmp.managers.EconomyManager;
import org.bukkit.command.CommandSender;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

@CommandInfo(name = "buyxp", permission = "useful.player.buyxp", description = "Buy levels with money", override = true)
public class BuyExpCommand implements NontageCommand {
    @Override
    public void execute(CommandSender commandSender, String s, String[] strings) {
        if (!(commandSender instanceof org.bukkit.entity.Player p)) return;
        if (strings.length != 1) {
            p.sendMessage(Messages.PREFIX + "§c用法: /buyxp <等級數量>");
            return;
        }
        int levels;
        try {
            levels = Integer.parseInt(strings[0]);
        } catch (NumberFormatException e) {
            p.sendMessage(Messages.PREFIX + "§f請輸入有效的數字");
            return;
        }
        if (levels <= 0) {
            p.sendMessage(Messages.PREFIX + "§f請輸入大於 0 的數字");
            return;
        }
        double cost = 1000 * levels;
        if (EconomyManager.econ.getBalance(p) < cost) {
            p.sendMessage(Messages.PREFIX + "§f你沒有足夠的金錢購買 " + levels + " 等級");
            return;
        }
        EconomyManager.econ.withdrawPlayer(p, cost);
        p.giveExpLevels(levels);
        p.sendMessage(Messages.PREFIX + "§f你已花費 §a$" + cost + " §f購買 §e" + levels + " §f等經驗");
    }
}
