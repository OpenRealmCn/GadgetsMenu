package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import org.bukkit.entity.Player;

public class CloakManager {
   public static void equipCloak(Player player, CloakType type) {
      if (type.isEnabled() && Category.CLOAKS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               pManager.setSelectedCloak(type);
               type.equip(player);
            }
         }
      }
   }

   public static void unequipCloak(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (pManager.getSelectedCloak() != null) {
               pManager.setSelectedCloak(null);
            }

            if (pManager.getCurrentCloak() != null) {
               pManager.removeCloak();
            }
         }
      }
   }

   public static boolean checkRequirement(Player player, CloakType type) {
      return !type.isEnabled() || !Category.CLOAKS.isEnabled() ? false : player != null && GadgetsMenu.getPlayerManager(player) != null;
   }
}
