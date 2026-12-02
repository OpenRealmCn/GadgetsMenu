package com.yapzhenyie.GadgetsMenu.cosmetics.pets;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import org.bukkit.entity.Player;

public class PetManager {
   public static void equipPet(Player player, PetType type) {
      if (type.isEnabled() && Category.PETS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               unequipPet(player);
               pManager.setSelectedPet(type);
               pManager.setSelectedCategoryPet(PetCategoryType.valueOf(type.getGroup()));
               new Pet(player.getUniqueId(), type);
            }
         }
      }
   }

   public static void unequipPet(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (pManager.getSelectedPet() != null) {
               pManager.setSelectedPet(null);
            }

            if (pManager.getSelectedCategoryPet() != null) {
               pManager.setSelectedCategoryPet(null);
            }

            if (pManager.getCurrentPet() != null) {
               pManager.getCurrentPet().clear();
               pManager.removePet();
            }
         }
      }
   }

   public static boolean checkRequirement(Player player, PetType type) {
      return !type.isEnabled() || !Category.PETS.isEnabled() ? false : player != null && GadgetsMenu.getPlayerManager(player) != null;
   }
}
