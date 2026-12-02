package com.yapzhenyie.GadgetsMenu.listeners.cosmetics;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;

public class DropItemListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerDropItem(PlayerDropItemEvent event) {
      if (event.getItemDrop().getItemStack() != null) {
         if (event.getItemDrop().getItemStack().hasItemMeta()) {
            if (event.getItemDrop().getItemStack().getItemMeta().hasDisplayName()) {
               if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld())) {
                  Item item = event.getItemDrop();
                  if (GadgetsMenu.getNMSManager().hasNBTTag(item.getItemStack(), "Cosmetics")) {
                     item.remove();
                     event.setCancelled(true);
                     event.getPlayer().updateInventory();
                  }

                  if (item.getItemStack() != null
                     && item.getItemStack().hasItemMeta()
                     && item.getItemStack().getItemMeta().hasDisplayName()
                     && GadgetsMenu.getNMSManager().hasNBTTag(item.getItemStack(), "Menu_Selector")) {
                     item.remove();
                     event.setCancelled(!GadgetsMenu.getGadgetsMenuData().isAbleToMoveMenuSelector());
                     event.getPlayer().updateInventory();
                  }
               }
            }
         }
      }
   }
}
