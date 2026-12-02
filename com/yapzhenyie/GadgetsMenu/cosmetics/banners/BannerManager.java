package com.yapzhenyie.GadgetsMenu.cosmetics.banners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.CategoryManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class BannerManager {
   public static void equipBanner(Player player, BannerType type) {
      if (type.isEnabled() && Category.BANNERS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR) {
                  CategoryManager.removeHelmetCosmetic(player);
                  if (player.getInventory().getHelmet() != null
                     && player.getInventory().getHelmet().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_HELMET_TO_EQUIP_BANNER.setPlaceholders(player), EnumArmorType.HELMET)) {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               player.getInventory().setHelmet(type.getItemStack());
               player.updateInventory();
               pManager.setSelectedBanner(type);
            }
         }
      }
   }

   public static void unequipBanner(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR
               || pManager.getSelectedBanner() != null) {
               if (player.getInventory().getHelmet() != null
                  && player.getInventory().getHelmet().getType() != Material.AIR
                  && player.getInventory().getHelmet().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getHelmet(), "Category", "Banner")) {
                  player.getInventory().setHelmet(null);
                  player.updateInventory();
               }

               if (pManager.getSelectedBanner() != null) {
                  pManager.setSelectedBanner(null);
               }
            }
         }
      }
   }

   public static boolean checkRequirement(Player player, BannerType type) {
      if (!type.isEnabled() || !Category.BANNERS.isEnabled()) {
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
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_HELMET_TO_EQUIP_BANNER.setPlaceholders(player), EnumArmorType.HELMET)) {
            return false;
         }
      }

      return true;
   }
}
