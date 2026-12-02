package com.yapzhenyie.GadgetsMenu.cosmetics;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.EnumEquipType;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;

public class CategoryManager {
   public static boolean removeHelmetCosmetic(Player player) {
      if (player.getInventory().getHelmet() != null
         && player.getInventory().getHelmet().getType() != Material.AIR
         && player.getInventory().getHelmet().getItemMeta() != null
         && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getHelmet(), "Cosmetics")) {
         player.getInventory().setHelmet(null);
         player.updateInventory();
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (pManager.getSelectedHat() != null) {
         pManager.setSelectedHat(null);
      } else if (pManager.getSelectedAnimatedHat() != null) {
         if (pManager.getCurrentAnimatedHat() != null) {
            pManager.removeAnimatedHat();
         }

         pManager.setSelectedAnimatedHat(null);
      } else if (!pManager.getSelectedSuitEquipment().isEmpty() && pManager.getSelectedSuitEquipment().containsKey(EnumArmorType.HELMET)) {
         if (pManager.getCurrentSuit() != null) {
            pManager.getCurrentSuit().onClear();
            pManager.removeSuit();
         }

         if (!pManager.getSelectedSuitEquipment().isEmpty()) {
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.HELMET);
         }
      } else if (pManager.getSelectedBanner() != null) {
         pManager.setSelectedBanner(null);
      } else if (pManager.getSelectedEmote() != null) {
         pManager.setSelectedEmote(null);
         if (pManager.getCurrentEmote() != null) {
            pManager.removeEmote();
         }
      }

      return true;
   }

   public static boolean removeChestplateCosmetic(Player player) {
      if (player.getInventory().getChestplate() != null
         && player.getInventory().getChestplate().getItemMeta() != null
         && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getChestplate(), "Cosmetics")) {
         player.getInventory().setChestplate(null);
         player.updateInventory();
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (!pManager.getSelectedSuitEquipment().isEmpty() && pManager.getSelectedSuitEquipment().containsKey(EnumArmorType.CHESTPLATE)) {
         if (pManager.getCurrentSuit() != null) {
            pManager.getCurrentSuit().onClear();
            pManager.removeSuit();
         }

         if (!pManager.getSelectedSuitEquipment().isEmpty()) {
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.CHESTPLATE);
         }
      }

      return true;
   }

   public static boolean removeLeggingsCosmetic(Player player) {
      if (player.getInventory().getLeggings() != null
         && player.getInventory().getLeggings().getItemMeta() != null
         && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getLeggings(), "Cosmetics")) {
         player.getInventory().setLeggings(null);
         player.updateInventory();
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (!pManager.getSelectedSuitEquipment().isEmpty() && pManager.getSelectedSuitEquipment().containsKey(EnumArmorType.LEGGINGS)) {
         if (pManager.getCurrentSuit() != null) {
            pManager.getCurrentSuit().onClear();
            pManager.removeSuit();
         }

         if (!pManager.getSelectedSuitEquipment().isEmpty()) {
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.LEGGINGS);
         }
      }

      return true;
   }

   public static boolean removeBootsCosmetic(Player player) {
      if (player.getInventory().getBoots() != null
         && player.getInventory().getBoots().getItemMeta() != null
         && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getBoots(), "Cosmetics")) {
         player.getInventory().setBoots(null);
         player.updateInventory();
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (!pManager.getSelectedSuitEquipment().isEmpty() && pManager.getSelectedSuitEquipment().containsKey(EnumArmorType.BOOTS)) {
         if (pManager.getCurrentSuit() != null) {
            pManager.getCurrentSuit().onClear();
            pManager.removeSuit();
         }

         if (!pManager.getSelectedSuitEquipment().isEmpty()) {
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.BOOTS);
         }
      }

      return true;
   }

   public static boolean removeArmorSlotCosmetic(Player player) {
      if (player != null && player.getInventory() != null) {
         if (player.getInventory().getHelmet() != null
            && player.getInventory().getHelmet().getType() != Material.AIR
            && player.getInventory().getHelmet().getItemMeta() != null
            && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getHelmet(), "Cosmetics")) {
            player.getInventory().setHelmet(null);
            player.updateInventory();
         }

         if (player.getInventory().getChestplate() != null
            && player.getInventory().getChestplate().getItemMeta() != null
            && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getChestplate(), "Cosmetics")) {
            player.getInventory().setChestplate(null);
            player.updateInventory();
         }

         if (player.getInventory().getLeggings() != null
            && player.getInventory().getLeggings().getItemMeta() != null
            && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getLeggings(), "Cosmetics")) {
            player.getInventory().setLeggings(null);
            player.updateInventory();
         }

         if (player.getInventory().getBoots() != null
            && player.getInventory().getBoots().getItemMeta() != null
            && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getBoots(), "Cosmetics")) {
            player.getInventory().setBoots(null);
            player.updateInventory();
         }
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (pManager.getSelectedHat() != null) {
         pManager.setSelectedHat(null);
      } else if (pManager.getSelectedAnimatedHat() != null) {
         if (pManager.getCurrentAnimatedHat() != null) {
            pManager.removeAnimatedHat();
         }

         pManager.setSelectedAnimatedHat(null);
      } else if (!pManager.getSelectedSuitEquipment().isEmpty()) {
         if (pManager.getCurrentSuit() != null) {
            pManager.getCurrentSuit().onClear();
            pManager.removeSuit();
         }

         if (!pManager.getSelectedSuitEquipment().isEmpty()) {
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.HELMET);
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.CHESTPLATE);
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.LEGGINGS);
            pManager.getSelectedSuitEquipment().remove(EnumArmorType.BOOTS);
         }
      } else if (pManager.getSelectedBanner() != null) {
         pManager.setSelectedBanner(null);
      } else if (pManager.getSelectedEmote() != null) {
         pManager.setSelectedEmote(null);
         if (pManager.getCurrentEmote() != null) {
            pManager.removeEmote();
         }
      }

      return true;
   }

   public static boolean removeHotbarCosmetic(Player player) {
      int slot = GadgetsMenu.getGadgetsMenuData().getGadgetSlot();
      if (player != null
         && player.getInventory().getItem(slot) != null
         && player.getInventory().getItem(slot).getItemMeta() != null
         && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getItem(slot), "Cosmetics")) {
         player.getInventory().setItem(slot, null);
         player.updateInventory();
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (pManager.getSelectedGadget() != null) {
         pManager.setSelectedGadget(null);
         if (pManager.getSelectedCategoryGadget() != null) {
            pManager.setSelectedCategoryGadget(null);
         }

         if (pManager.getCurrentGadget() != null) {
            pManager.getCurrentGadget().onClear();
            pManager.removeGadget();
         }

         return true;
      } else if (pManager.getSelectedMorph() != null) {
         pManager.setSelectedMorph(null);
         if (GadgetsMenu.getGDisguise().isDisguised(player)) {
            GadgetsMenu.getGDisguise().undisguise(player);
         }

         if (pManager.getCurrentMorph() != null) {
            pManager.getCurrentMorph().onClear();
            pManager.removeMorph();
         }

         return true;
      } else if (pManager.getSelectedEmote() != null) {
         pManager.setSelectedEmote(null);
         if (pManager.getCurrentEmote() != null) {
            pManager.removeEmote();
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean checkEquipRequirement(Player player, String warnMessage) {
      EnumEquipType val = GadgetsMenu.getGadgetsMenuData().getEquipCosmeticItemToSlotAction();
      if (val == EnumEquipType.REPLACE) {
         return false;
      }

      if (val == EnumEquipType.WARN) {
         player.sendMessage(warnMessage);
         return true;
      }

      if (val == EnumEquipType.DROP) {
         return false;
      }

      player.sendMessage(warnMessage);
      return true;
   }

   public static boolean checkEquipRequirement(Player player, String warnMessage, EnumArmorType armorType) {
      if (player == null) {
         return false;
      } else if (checkEquipRequirement(player, warnMessage)) {
         return true;
      } else {
         PlayerInventory inventory = player.getInventory();
         ItemStack item = getArmorItem(inventory, armorType);
         if (item != null && item.getType() != Material.AIR) {
            item = item.clone();
            setArmorItem(inventory, armorType, null);
            returnItemToPlayer(player, item);
            player.updateInventory();
            return false;
         } else {
            return false;
         }
      }
   }

   public static boolean checkEquipRequirement(Player player, String warnMessage, int slot) {
      if (player == null) {
         return false;
      } else if (checkEquipRequirement(player, warnMessage)) {
         return true;
      } else {
         PlayerInventory inventory = player.getInventory();
         ItemStack item = inventory.getItem(slot);
         if (item != null && item.getType() != Material.AIR) {
            item = item.clone();
            inventory.setItem(slot, null);
            returnItemToPlayer(player, item);
            player.updateInventory();
            return false;
         } else {
            return false;
         }
      }
   }

   private static void returnItemToPlayer(Player player, ItemStack item) {
      if (GadgetsMenu.getGadgetsMenuData().getEquipCosmeticItemToSlotAction() == EnumEquipType.DROP) {
         player.getWorld().dropItemNaturally(player.getLocation(), item);
      } else {
         PlayerInventory inventory = player.getInventory();
         int gadgetSlot = GadgetsMenu.getGadgetsMenuData().getGadgetSlot();
         int menuSelectorSlot = GadgetsMenu.getGadgetsMenuData().getMenuSelectorSlot();

         for (int i = 0; i <= 35; i++) {
            if (i != gadgetSlot && i != menuSelectorSlot) {
               ItemStack slotItem = inventory.getItem(i);
               if (slotItem == null || slotItem.getType() == Material.AIR) {
                  inventory.setItem(i, item);
                  return;
               }
            }
         }

         player.getWorld().dropItemNaturally(player.getLocation(), item);
      }
   }

   private static ItemStack getArmorItem(PlayerInventory inventory, EnumArmorType armorType) {
      switch (armorType) {
         case HELMET:
            return inventory.getHelmet();
         case CHESTPLATE:
            return inventory.getChestplate();
         case LEGGINGS:
            return inventory.getLeggings();
         case BOOTS:
            return inventory.getBoots();
         default:
            return null;
      }
   }

   private static void setArmorItem(PlayerInventory inventory, EnumArmorType armorType, ItemStack item) {
      switch (armorType) {
         case HELMET:
            inventory.setHelmet(item);
            break;
         case CHESTPLATE:
            inventory.setChestplate(item);
            break;
         case LEGGINGS:
            inventory.setLeggings(item);
            break;
         case BOOTS:
            inventory.setBoots(item);
      }
   }
}
