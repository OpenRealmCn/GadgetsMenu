package com.yapzhenyie.GadgetsMenu.listeners.cosmetics;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventory;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class SelectItemListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerClickItem(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();
      ItemStack item = null;
      ItemStack item2 = null;
      if (event.getAction().name().contains("HOTBAR")) {
         try {
            item = VersionInventory.getBottomInventory(event).getItem(event.getHotbarButton());
         } catch (ArrayIndexOutOfBoundsException var6) {
         }

         if (item == null) {
            item = event.getCurrentItem();
         }

         item2 = event.getCurrentItem();
      } else {
         item = event.getCurrentItem();
         item2 = event.getCurrentItem();
      }

      if (item != null || item2 != null) {
         if (item == null || item.hasItemMeta() || item2 == null || item2.hasItemMeta()) {
            if (item == null
               || item.hasItemMeta() && item.getItemMeta().hasDisplayName()
               || item2 == null
               || item2.hasItemMeta() && item2.getItemMeta().hasDisplayName()) {
               if (WorldUtils.isWorldEnabled(player.getWorld())) {
                  if (event.getClickedInventory() != null) {
                     if (!VersionInventory.getTitle(event).startsWith(Category.HATS.getGUIName())
                        && !VersionInventory.getTitle(event).startsWith(Category.PARTICLES.getGUIName())
                        && !VersionInventory.getTitle(event).equals(Category.GADGETS.getGUIName())
                        && !VersionInventory.getTitle(event).equals(Category.PETS.getGUIName())
                        && !VersionInventory.getTitle(event).equals(Category.MORPHS.getGUIName())
                        && !VersionInventory.getTitle(event).startsWith(Category.BANNERS.getGUIName())
                        && !VersionInventory.getTitle(event).startsWith(Category.EMOTES.getGUIName())
                        && !VersionInventory.getTitle(event).equals(Category.CLOAKS.getGUIName())) {
                        if (item != null
                           && item.hasItemMeta()
                           && item.getItemMeta().hasDisplayName()
                           && GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics")) {
                           event.setCancelled(true);
                           player.updateInventory();
                        }

                        if (item2 != null
                           && item2.hasItemMeta()
                           && item2.getItemMeta().hasDisplayName()
                           && GadgetsMenu.getNMSManager().hasNBTTag(item2, "Cosmetics")) {
                           event.setCancelled(true);
                           player.updateInventory();
                        }

                        if (item != null
                           && item.hasItemMeta()
                           && item.getItemMeta().hasDisplayName()
                           && !GadgetsMenu.getGadgetsMenuData().isAbleToMoveMenuSelector()
                           && GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector")) {
                           event.setCancelled(true);
                           player.updateInventory();
                        }

                        if (item2 != null
                           && item2.hasItemMeta()
                           && item2.getItemMeta().hasDisplayName()
                           && !GadgetsMenu.getGadgetsMenuData().isAbleToMoveMenuSelector()
                           && GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector")) {
                           event.setCancelled(true);
                           player.updateInventory();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerMoveItemInCreativeMode(InventoryClickEvent event) {
      if (event.getClick() == ClickType.CREATIVE) {
         Player player = (Player)event.getWhoClicked();
         ItemStack item = event.getCursor();
         if (item != null && item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            if (WorldUtils.isWorldEnabled(player.getWorld())) {
               if (item.getItemMeta().hasDisplayName() && GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics")) {
                  event.setCancelled(true);
                  player.updateInventory();
               }
            }
         }
      }
   }
}
