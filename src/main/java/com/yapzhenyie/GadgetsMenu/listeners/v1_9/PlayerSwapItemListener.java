package com.yapzhenyie.GadgetsMenu.listeners.v1_9;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class PlayerSwapItemListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerSwapoffHand(PlayerSwapHandItemsEvent event) {
      if (event.getMainHandItem() != null
         && event.getMainHandItem().hasItemMeta()
         && event.getMainHandItem().getItemMeta().hasDisplayName()
         && event.getMainHandItem().getItemMeta().getDisplayName().equals(GadgetsMenu.getGadgetsMenuData().getMenuSelector().getItemMeta().getDisplayName())) {
         event.setCancelled(true);
      }

      if (event.getOffHandItem() != null
         && event.getOffHandItem().hasItemMeta()
         && event.getOffHandItem().getItemMeta().hasDisplayName()
         && event.getOffHandItem().getItemMeta().getDisplayName().equals(GadgetsMenu.getGadgetsMenuData().getMenuSelector().getItemMeta().getDisplayName())) {
         event.setCancelled(true);
      }

      if (event.getMainHandItem() != null
         && event.getMainHandItem().hasItemMeta()
         && event.getMainHandItem().getItemMeta().hasDisplayName()
         && GadgetsMenu.getNMSManager().hasNBTTag(event.getMainHandItem(), "Cosmetics")) {
         event.setCancelled(true);
      }

      if (event.getOffHandItem() != null
         && event.getOffHandItem().hasItemMeta()
         && event.getOffHandItem().getItemMeta().hasDisplayName()
         && GadgetsMenu.getNMSManager().hasNBTTag(event.getOffHandItem(), "Cosmetics")) {
         event.setCancelled(true);
      }
   }
}
