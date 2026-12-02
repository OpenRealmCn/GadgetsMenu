package com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.CategoryManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class AnimatedHatManager {
   public static void equipAnimatedHat(Player player, AnimatedHatType type) {
      if (type.isEnabled() && Category.ANIMATED_HATS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR) {
                  CategoryManager.removeHelmetCosmetic(player);
                  if (player.getInventory().getHelmet() != null
                     && player.getInventory().getHelmet().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(
                        player, MessageType.REMOVE_HELMET_TO_EQUIP_ANIMATED_HAT.setPlaceholders(player), EnumArmorType.HELMET
                     )) {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               new AnimatedHat(player.getUniqueId(), type);
               pManager.setSelectedAnimatedHat(type);
            }
         }
      }
   }

   public static void unequipAnimatedHat(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR
               || pManager.getSelectedAnimatedHat() != null) {
               if (player.getInventory().getHelmet() != null
                  && player.getInventory().getHelmet().getType() != Material.AIR
                  && player.getInventory().getHelmet().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getHelmet(), "Category", "Animated_Hat")) {
                  player.getInventory().setHelmet(null);
                  player.updateInventory();
               }

               if (pManager.getSelectedAnimatedHat() != null) {
                  pManager.setSelectedAnimatedHat(null);
               }

               if (pManager.getCurrentAnimatedHat() != null) {
                  pManager.removeAnimatedHat();
               }
            }
         }
      }
   }

   public static boolean checkRequirement(Player player, AnimatedHatType type) {
      if (!type.isEnabled() || !Category.ANIMATED_HATS.isEnabled()) {
         return false;
      }

      if (player == null) {
         return false;
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR) {
         CategoryManager.removeHelmetCosmetic(player);
         if (player.getInventory().getHelmet() != null
            && player.getInventory().getHelmet().getType() != Material.AIR
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_HELMET_TO_EQUIP_ANIMATED_HAT.setPlaceholders(player), EnumArmorType.HELMET)) {
            return false;
         }
      }

      return true;
   }
}
