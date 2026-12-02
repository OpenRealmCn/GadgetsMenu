package com.yapzhenyie.GadgetsMenu.listeners.cosmetics;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerArmorStandManipulateEvent;
import org.bukkit.inventory.ItemStack;

public class ArmorStandManipulateListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerInteractWithArmorStand(PlayerArmorStandManipulateEvent event) {
      if (event.getPlayerItem() != null) {
         if (event.getPlayerItem().hasItemMeta()) {
            if (event.getPlayerItem().getItemMeta().hasDisplayName()) {
               if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld())) {
                  ItemStack item = event.getPlayerItem();
                  if (GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics")) {
                     event.setCancelled(true);
                     event.getPlayer().updateInventory();
                  }

                  if (item != null && item.hasItemMeta() && item.getItemMeta().hasDisplayName() && GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector")
                     )
                   {
                     event.setCancelled(true);
                     event.getPlayer().updateInventory();
                  }
               }
            }
         }
      }
   }
}
