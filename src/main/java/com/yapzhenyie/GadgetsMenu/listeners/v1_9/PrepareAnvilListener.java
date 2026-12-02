package com.yapzhenyie.GadgetsMenu.listeners.v1_9;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;

public class PrepareAnvilListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerPrepareAnvil(PrepareAnvilEvent event) {
      ItemStack itemStack = event.getInventory().getContents()[0];
      if (itemStack != null
         && itemStack.hasItemMeta()
         && itemStack.getItemMeta().hasDisplayName()
         && (GadgetsMenu.getNMSManager().hasNBTTag(itemStack, "Cosmetics") || GadgetsMenu.getNMSManager().hasNBTTag(itemStack, "Menu_Selector"))) {
         event.setResult(null);
         event.getInventory().clear(0);
      }
   }
}
