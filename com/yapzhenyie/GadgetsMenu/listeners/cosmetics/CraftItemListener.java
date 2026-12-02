package com.yapzhenyie.GadgetsMenu.listeners.cosmetics;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.inventory.ItemStack;

public class CraftItemListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerPrepareItemCraft(PrepareItemCraftEvent event) {
      ItemStack[] items = event.getInventory().getMatrix();

      for (int i = 0; i <= items.length - 1; i++) {
         ItemStack item = items[i];
         if (item != null
            && item.getType() != Material.AIR
            && item.hasItemMeta()
            && (GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics") || GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector"))) {
            event.getInventory().setResult(null);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerCraftItem(CraftItemEvent event) {
      ItemStack[] items = event.getInventory().getMatrix();

      for (int i = 0; i <= items.length - 1; i++) {
         ItemStack item = items[i];
         if (item != null
            && item.getType() != Material.AIR
            && item.hasItemMeta()
            && (GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics") || GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector"))) {
            event.getInventory().setResult(null);
         }
      }
   }
}
