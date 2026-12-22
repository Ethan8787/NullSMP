//package dev.ethantw.nullsmp.patch;
//
//import dev.ethantw.nullsmp.NullSMP;
//import dev.ethantw.nullsmp.patch.accessor.HomeAccessor;
//import dev.ethantw.nullsmp.utils.TeleportUtil;
//import org.bukkit.Bukkit;
//import org.bukkit.command.CommandSender;
//import org.bukkit.entity.Player;
//import top.nontage.jniil.accessor.AccessorFactory;
//import top.nontage.jniil.annotations.Before;
//import top.nontage.jniil.annotations.InjectMethodInfo;
//import top.nontage.jniil.injector.functional.MethodInfo;
//import top.nontage.jniil.interfaces.FunctionalInjectable;
//
//public class GsitPatch implements FunctionalInjectable {
//    @InjectMethodInfo(
//            targetTypeInternalName = "dev.geco.gsit.cmd.GSitCommand",
//            targetMethodName = "onCommand"
//    )
//    @Before
//    public static void hook(MethodInfo info) {
//        CommandSender sender = info.getArgument(0);
//        if (!(sender instanceof Player player)) {
//            return;
//        }
//        System.out.println("I fucked up this command");
//        System.out.println(GsitPatch.class.getClassLoader());
//        HomeAccessor accessor = AccessorFactory.getAccessor(NullSMP.getInstance().getHomeUtil(), HomeAccessor.class);
//        TeleportUtil tp = accessor.getTeleportUtil();
//        tp.delayedTeleport(player, Bukkit.getPlayer("PerfectLanding"));
//    }
//}
