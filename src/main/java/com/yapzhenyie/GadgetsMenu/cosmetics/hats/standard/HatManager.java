package com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.CategoryManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class HatManager {
   public static void equipHat(Player player, HatType type) {
      if (type.isEnabled() && Category.HATS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR) {
                  CategoryManager.removeHelmetCosmetic(player);
                  if (player.getInventory().getHelmet() != null
                     && player.getInventory().getHelmet().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_HELMET_TO_EQUIP_HAT.setPlaceholders(player), EnumArmorType.HELMET)) {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               player.getInventory().setHelmet(type.getItemStack());
               pManager.setSelectedHat(type);
            }
         }
      }
   }

   public static void unequipHat(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR || pManager.getSelectedHat() != null) {
               if (player.getInventory().getHelmet() != null
                  && player.getInventory().getHelmet().getType() != Material.AIR
                  && player.getInventory().getHelmet().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getHelmet(), "Category", "Hat")) {
                  player.getInventory().setHelmet(null);
                  player.updateInventory();
               }

               if (pManager.getSelectedHat() != null) {
                  pManager.setSelectedHat(null);
               }
            }
         }
      }
   }

   public static boolean checkRequirement(Player player, HatType type) {
      if (!type.isEnabled() || !Category.HATS.isEnabled()) {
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
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_HELMET_TO_EQUIP_HAT.setPlaceholders(player), EnumArmorType.HELMET)) {
            return false;
         }
      }

      return true;
   }
}
