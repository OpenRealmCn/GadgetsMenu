package com.yapzhenyie.GadgetsMenu.listeners.cosmetics;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryPickupItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.inventory.ItemStack;

public class PickupItemListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerPickUpItem(PlayerPickupItemEvent event) {
      ItemStack itemStack = event.getItem().getItemStack();
      if (itemStack != null) {
         if (itemStack.hasItemMeta()) {
            if (itemStack.getItemMeta().hasDisplayName()) {
               if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld())) {
                  if (GadgetsMenu.getNMSManager().hasNBTTag(itemStack, "Cosmetics")) {
                     event.setCancelled(true);
                     event.getItem().remove();
                  }

                  if (itemStack != null
                     && itemStack.hasItemMeta()
                     && itemStack.getItemMeta().hasDisplayName()
                     && GadgetsMenu.getNMSManager().hasNBTTag(itemStack, "Menu_Selector")) {
                     event.setCancelled(true);
                     event.getItem().remove();
                  }
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerPickUp(PlayerPickupItemEvent event) {
      if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld())) {
         if (event.getItem().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.setCancelled(true);
            event.getItem().remove();
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onHopperPickUpItem(InventoryPickupItemEvent event) {
      ItemStack itemStack = event.getItem().getItemStack();
      if (itemStack != null) {
         if (itemStack.hasItemMeta()) {
            if (itemStack.getItemMeta().hasDisplayName()) {
               if (WorldUtils.isWorldEnabled(event.getItem().getWorld())) {
                  if (GadgetsMenu.getNMSManager().hasNBTTag(itemStack, "Cosmetics")) {
                     event.setCancelled(true);
                     event.getItem().remove();
                  }

                  if (itemStack != null
                     && itemStack.hasItemMeta()
                     && itemStack.getItemMeta().hasDisplayName()
                     && GadgetsMenu.getNMSManager().hasNBTTag(itemStack, "Menu_Selector")) {
                     event.setCancelled(true);
                     event.getItem().remove();
                  }

                  if (itemStack != null && event.getItem().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
                     event.setCancelled(true);
                     event.getItem().remove();
                  }
               }
            }
         }
      }
   }
}
