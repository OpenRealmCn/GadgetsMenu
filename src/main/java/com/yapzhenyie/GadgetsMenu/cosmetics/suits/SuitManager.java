package com.yapzhenyie.GadgetsMenu.cosmetics.suits;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.CategoryManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Material;
import org.bukkit.entity.Player;

public class SuitManager {
   public static void equipSuit(Player player, SuitType type) {
      if (player != null && GadgetsMenu.getPlayerManager(player) != null) {
         equipHelmet(player, SuitEquipmentType.getGroup(type.getName()).get(0));
         equipChestplate(player, SuitEquipmentType.getGroup(type.getName()).get(1));
         equipLeggings(player, SuitEquipmentType.getGroup(type.getName()).get(2));
         equipBoots(player, SuitEquipmentType.getGroup(type.getName()).get(3));
      }
   }

   public static void equipHelmet(Player player, SuitEquipmentType type) {
      if (type.getType().isEnabled() && Category.SUITS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR) {
                  CategoryManager.removeHelmetCosmetic(player);
                  if (player.getInventory().getHelmet() != null
                     && player.getInventory().getHelmet().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.HELMET)) {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               pManager.getSelectedSuitEquipment().put(EnumArmorType.HELMET, type);
               player.getInventory().setHelmet(type.getItemStack());
               SuitType.valueOf(type.getGroup()).equip(player);
            }
         }
      }
   }

   public static void equipChestplate(Player player, SuitEquipmentType type) {
      if (type.getType().isEnabled() && Category.SUITS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getChestplate() != null && player.getInventory().getChestplate().getType() != Material.AIR) {
                  CategoryManager.removeChestplateCosmetic(player);
                  if (player.getInventory().getChestplate() != null
                     && player.getInventory().getChestplate().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.CHESTPLATE)
                     )
                   {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               pManager.getSelectedSuitEquipment().put(EnumArmorType.CHESTPLATE, type);
               player.getInventory().setChestplate(type.getItemStack());
               SuitType.valueOf(type.getGroup()).equip(player);
            }
         }
      }
   }

   public static void equipLeggings(Player player, SuitEquipmentType type) {
      if (type.getType().isEnabled() && Category.SUITS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getLeggings() != null && player.getInventory().getLeggings().getType() != Material.AIR) {
                  CategoryManager.removeLeggingsCosmetic(player);
                  if (player.getInventory().getLeggings() != null
                     && player.getInventory().getLeggings().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.LEGGINGS)) {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               pManager.getSelectedSuitEquipment().put(EnumArmorType.LEGGINGS, type);
               player.getInventory().setLeggings(type.getItemStack());
               SuitType.valueOf(type.getGroup()).equip(player);
            }
         }
      }
   }

   public static void equipBoots(Player player, SuitEquipmentType type) {
      if (type.getType().isEnabled() && Category.SUITS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (player.getInventory().getBoots() != null && player.getInventory().getBoots().getType() != Material.AIR) {
                  CategoryManager.removeBootsCosmetic(player);
                  if (player.getInventory().getBoots() != null
                     && player.getInventory().getBoots().getType() != Material.AIR
                     && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.BOOTS)) {
                     return;
                  }
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.unequipMorph();
               }

               pManager.getSelectedSuitEquipment().put(EnumArmorType.BOOTS, type);
               player.getInventory().setBoots(type.getItemStack());
               SuitType.valueOf(type.getGroup()).equip(player);
            }
         }
      }
   }

   public static void unequipSuit(Player player) {
      unequipHelmet(player);
      unequipChestplate(player);
      unequipLeggings(player);
      unequipBoots(player);
   }

   public static void unequipHelmet(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR
               || pManager.getSelectedSuitEquipment().get(EnumArmorType.HELMET) != null) {
               if (player.getInventory().getHelmet() != null
                  && player.getInventory().getHelmet().getType() != Material.AIR
                  && player.getInventory().getHelmet().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getHelmet(), "Category", "Suit")) {
                  player.getInventory().setHelmet(null);
                  player.updateInventory();
               }

               if (pManager.getCurrentSuit() != null) {
                  pManager.getCurrentSuit().onClear();
                  pManager.removeSuit();
               }

               if (!pManager.getSelectedSuitEquipment().isEmpty()) {
                  pManager.getSelectedSuitEquipment().remove(EnumArmorType.HELMET);
               }
            }
         }
      }
   }

   public static void unequipChestplate(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getChestplate() != null && player.getInventory().getChestplate().getType() != Material.AIR
               || pManager.getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE) != null) {
               if (player.getInventory().getChestplate() != null
                  && player.getInventory().getChestplate().getType() != Material.AIR
                  && player.getInventory().getChestplate().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getChestplate(), "Category", "Suit")) {
                  player.getInventory().setChestplate(null);
                  player.updateInventory();
               }

               if (pManager.getCurrentSuit() != null) {
                  pManager.getCurrentSuit().onClear();
                  pManager.removeSuit();
               }

               if (!pManager.getSelectedSuitEquipment().isEmpty()) {
                  pManager.getSelectedSuitEquipment().remove(EnumArmorType.CHESTPLATE);
               }
            }
         }
      }
   }

   public static void unequipLeggings(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getLeggings() != null && player.getInventory().getLeggings().getType() != Material.AIR
               || pManager.getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS) != null) {
               if (player.getInventory().getLeggings() != null
                  && player.getInventory().getLeggings().getType() != Material.AIR
                  && player.getInventory().getLeggings().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getLeggings(), "Category", "Suit")) {
                  player.getInventory().setLeggings(null);
                  player.updateInventory();
               }

               if (pManager.getCurrentSuit() != null) {
                  pManager.getCurrentSuit().onClear();
                  pManager.removeSuit();
               }

               if (!pManager.getSelectedSuitEquipment().isEmpty()) {
                  pManager.getSelectedSuitEquipment().remove(EnumArmorType.LEGGINGS);
               }
            }
         }
      }
   }

   public static void unequipBoots(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (player.getInventory().getBoots() != null && player.getInventory().getBoots().getType() != Material.AIR
               || pManager.getSelectedSuitEquipment().get(EnumArmorType.BOOTS) != null) {
               if (player.getInventory().getBoots() != null
                  && player.getInventory().getBoots().getType() != Material.AIR
                  && player.getInventory().getBoots().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().isNBTTagEqual(player.getInventory().getBoots(), "Category", "Suit")) {
                  player.getInventory().setBoots(null);
                  player.updateInventory();
               }

               if (pManager.getCurrentSuit() != null) {
                  pManager.getCurrentSuit().onClear();
                  pManager.removeSuit();
               }

               if (!pManager.getSelectedSuitEquipment().isEmpty()) {
                  pManager.getSelectedSuitEquipment().remove(EnumArmorType.BOOTS);
               }
            }
         }
      }
   }

   public static boolean checkRequirement(Player player, SuitEquipmentType type) {
      if (!type.getType().isEnabled() || !Category.SUITS.isEnabled()) {
         return false;
      }

      if (player == null) {
         return false;
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (type.getArmorType() == EnumArmorType.HELMET
         && player.getInventory().getHelmet() != null
         && player.getInventory().getHelmet().getType() != Material.AIR) {
         CategoryManager.removeHelmetCosmetic(player);
         if (player.getInventory().getHelmet() != null
            && player.getInventory().getHelmet().getType() != Material.AIR
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.HELMET)) {
            return false;
         }
      }

      if (type.getArmorType() == EnumArmorType.CHESTPLATE
         && player.getInventory().getChestplate() != null
         && player.getInventory().getChestplate().getType() != Material.AIR) {
         CategoryManager.removeChestplateCosmetic(player);
         if (player.getInventory().getChestplate() != null
            && player.getInventory().getChestplate().getType() != Material.AIR
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.CHESTPLATE)) {
            return false;
         }
      }

      if (type.getArmorType() == EnumArmorType.LEGGINGS
         && player.getInventory().getLeggings() != null
         && player.getInventory().getLeggings().getType() != Material.AIR) {
         CategoryManager.removeLeggingsCosmetic(player);
         if (player.getInventory().getLeggings() != null
            && player.getInventory().getLeggings().getType() != Material.AIR
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.LEGGINGS)) {
            return false;
         }
      }

      if (type.getArmorType() == EnumArmorType.BOOTS && player.getInventory().getBoots() != null && player.getInventory().getBoots().getType() != Material.AIR) {
         CategoryManager.removeBootsCosmetic(player);
         if (player.getInventory().getBoots() != null
            && player.getInventory().getBoots().getType() != Material.AIR
            && CategoryManager.checkEquipRequirement(player, MessageType.REMOVE_ARMOR_TO_EQUIP_SUIT.setPlaceholders(player), EnumArmorType.BOOTS)) {
            return false;
         }
      }

      if (pManager.getSelectedMorph() != null) {
         pManager.unequipMorph();
      }

      return true;
   }
}
