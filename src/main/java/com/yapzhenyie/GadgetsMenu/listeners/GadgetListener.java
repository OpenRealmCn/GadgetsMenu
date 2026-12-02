package com.yapzhenyie.GadgetsMenu.listeners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;

public class GadgetListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onBlockDamage(EntityDamageEvent event) {
      if (event.getEntity() instanceof Player) {
         if (event.getCause() == DamageCause.SUFFOCATION && GadgetsMenu.getPlayerManager((Player)event.getEntity()).isBlockDamageDisabled()) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onEntityDamage(EntityDamageEvent event) {
      if (event.getEntity() instanceof Player) {
         if (event.getCause() == DamageCause.FALL && GadgetsMenu.getPlayerManager((Player)event.getEntity()).isFallDamageDisabled()) {
            GadgetsMenu.getPlayerManager((Player)event.getEntity()).enableFallDamage();
            event.setCancelled(true);
         }
      }
   }
}
