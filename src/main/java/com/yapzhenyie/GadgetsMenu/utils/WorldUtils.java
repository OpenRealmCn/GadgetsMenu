package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import java.util.List;
import org.bukkit.World;
import org.bukkit.entity.Player;

public class WorldUtils {
   public static boolean isWorldEnabled(Player player, boolean sendMessage) {
      if (player == null) {
         return false;
      }

      if (player.getWorld() == null) {
         return false;
      }

      List<String> enabledWorlds = GadgetsMenu.getGadgetsMenuData().getEnabledWorlds();
      String world = player.getWorld().getName();
      if (enabledWorlds.contains("*")) {
         return true;
      }

      if (!enabledWorlds.contains(world)) {
         if (sendMessage) {
            MessageType.WORLD_DISABLED.send(player);
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean isWorldEnabled(World world) {
      if (world == null) {
         return false;
      }

      List<String> enabledWorlds = GadgetsMenu.getGadgetsMenuData().getEnabledWorlds();
      String w = world.getName();
      return enabledWorlds.contains("*") ? true : enabledWorlds.contains(w);
   }

   public static boolean isWorldEnabledForMysteryBoxReward(World world) {
      if (world == null) {
         return false;
      }

      List<String> enabledWorlds = GadgetsMenu.getGadgetsMenuData().getEnabledWorldsForMysteryBoxesReward();
      String w = world.getName();
      return enabledWorlds.contains("*") ? true : enabledWorlds.contains(w);
   }
}
