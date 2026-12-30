package dev.ethantw.nullsmp.commands.fun;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TNTPrimed;
import top.nontage.nontagelib.annotations.CommandInfo;
import top.nontage.nontagelib.command.NontageCommand;

@CommandInfo(name = "supertnt", permission = "useful.fun.supertnt", description = "Spawns super TNTs", override = true)
public class SuperTNTCommand implements NontageCommand {

    @Override
    public void execute(CommandSender commandSender, String s, String[] strings) {
        if (!(commandSender instanceof org.bukkit.entity.Player player)) {
            return;
        }

        Location base = player.getLocation();
        World world = base.getWorld();
        if (world == null) {
            return;
        }

        int halfGrid = 4;
        int spacing = 12;
        float power = 50.0f;

        for (int dx = -halfGrid; dx <= halfGrid; dx++) {
            for (int dz = -halfGrid; dz <= halfGrid; dz++) {
                Location target = base.clone().add(dx * spacing, 0, dz * spacing);
                TNTPrimed tnt = (TNTPrimed) world.spawnEntity(target, EntityType.TNT);
                tnt.setFuseTicks(60);
                tnt.setYield(power);
                tnt.setIsIncendiary(false);
            }
        }
    }
}