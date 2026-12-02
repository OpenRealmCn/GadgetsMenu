package com.yapzhenyie.GadgetsMenu.cosmetics.morphs;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.CategoryManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class MorphManager {
   public static void equipMorph(Player player, MorphType type) {
      if (type.isEnabled() && Category.MORPHS.isEnabled()) {
         if (player != null) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled() || GadgetsMenu.getGadgetsMenuData().isIDisguiseEnabled()) {
                  CategoryManager.removeArmorSlotCosmetic(player);
                  int slot = GadgetsMenu.getGadgetsMenuData().getGadgetSlot();
                  if (player.getInventory().getItem(slot) != null) {
                     CategoryManager.removeHotbarCosmetic(player);
                     if (player.getInventory().getItem(slot) != null
                        && CategoryManager.checkEquipRequirement(
                           player,
                           MessageType.REMOVE_ITEM_FROM_SLOT_TO_EQUIP_MORPH
                              .setPlaceholders(player)
                              .replace("{SLOT}", String.valueOf(slot + 1))
                              .replace("{ITEM}", player.getInventory().getItem(slot).getType().name()),
                           slot
                        )) {
                        return;
                     }
                  }

                  pManager.setSelectedMorph(type);
                  GadgetsMenu.getGDisguise().disguise(player, type.getDisguiseType());
                  if (GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled() && type.isAbilityEnabled()) {
                     giveSlimeball(player);
                  }

                  type.equip(player);
               }
            }
         }
      }
   }

   public static void unequipMorph(Player player) {
      if (GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled() || GadgetsMenu.getGadgetsMenuData().isIDisguiseEnabled()) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (player != null && pManager != null) {
            removeSlimeball(player);
            if (GadgetsMenu.getGDisguise().isDisguised(player) || pManager.getSelectedMorph() != null) {
               if (GadgetsMenu.getGDisguise().isDisguised(player)) {
                  GadgetsMenu.getGDisguise().undisguise(player);
               }

               if (pManager.getSelectedMorph() != null) {
                  pManager.setSelectedMorph(null);
               }

               if (pManager.getCurrentMorph() != null) {
                  pManager.getCurrentMorph().onClear();
                  pManager.removeMorph();
               }
            }
         }
      }
   }

   public static void giveSlimeball(Player player) {
      giveSlimeballSilently(player);
   }

   public static void giveSlimeballSilently(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            int slot = GadgetsMenu.getGadgetsMenuData().getGadgetSlot();
            if (player.getInventory().getItem(slot) != null) {
               if (player.getInventory().getItem(slot).getItemMeta().hasDisplayName()
                  && player.getInventory().getItem(slot).getItemMeta().getDisplayName().equals(EnumItem.MORPH_SLIMEBALL.getDisplayName())) {
                  player.getInventory().setItem(slot, null);
               } else if (pManager.getSelectedGadget() != null) {
                  pManager.unequipGadget();
               } else {
                  if (pManager.getSelectedEmote() == null) {
                     player.sendMessage(
                        MessageType.REMOVE_ITEM_FROM_SLOT_TO_EQUIP_MORPH
                           .setPlaceholders(player)
                           .replace("{SLOT}", String.valueOf(slot))
                           .replace("{ITEM}", player.getInventory().getItem(slot).getType().name())
                     );
                     return;
                  }

                  pManager.unequipEmote();
               }
            }

            ItemStack item = EnumItem.MORPH_SLIMEBALL.getItemStack();
            item = GadgetsMenu.getNMSManager().setNBTTag(item, "Cosmetics", "true");
            item = GadgetsMenu.getNMSManager().setNBTTag(item, "Category", "Morph");
            player.getInventory().setItem(slot, item);
         }
      }
   }

   public static void removeSlimeball(Player player) {
      int slot = GadgetsMenu.getGadgetsMenuData().getGadgetSlot();
      if (player.getInventory().getItem(slot) != null
         && player.getInventory().getItem(slot).getItemMeta() != null
         && player.getInventory().getItem(slot).getItemMeta().hasDisplayName()
         && player.getInventory().getItem(slot).getItemMeta().getDisplayName().equals(EnumItem.MORPH_SLIMEBALL.getDisplayName())) {
         player.getInventory().setItem(slot, null);
      }
   }

   public static boolean checkRequirement(Player player, MorphType type) {
      if (!type.isEnabled() || !Category.MORPHS.isEnabled()) {
         return false;
      }

      if (player == null) {
         return false;
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager == null) {
         return false;
      }

      if (!GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled() && !GadgetsMenu.getGadgetsMenuData().isIDisguiseEnabled()) {
         return false;
      }

      CategoryManager.removeArmorSlotCosmetic(player);
      int slot = GadgetsMenu.getGadgetsMenuData().getGadgetSlot();
      if (player.getInventory().getItem(slot) != null) {
         CategoryManager.removeHotbarCosmetic(player);
         if (player.getInventory().getItem(slot) != null
            && CategoryManager.checkEquipRequirement(
               player,
               MessageType.REMOVE_ITEM_FROM_SLOT_TO_EQUIP_MORPH
                  .setPlaceholders(player)
                  .replace("{SLOT}", String.valueOf(slot + 1))
                  .replace("{ITEM}", player.getInventory().getItem(slot).getType().name()),
               slot
            )) {
            return false;
         }
      }

      return true;
   }
}
