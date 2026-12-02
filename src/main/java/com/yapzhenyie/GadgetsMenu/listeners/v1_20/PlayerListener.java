package com.yapzhenyie.GadgetsMenu.listeners.v1_20;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDismountEvent;

public class PlayerListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onDismountPlayer(EntityDismountEvent event) {
      if (event.getDismounted() instanceof Player) {
         if (WorldUtils.isWorldEnabled(event.getDismounted().getWorld())) {
            GadgetsMenu.getNMSManager().passengerDismount(event);
         }
      }
   }
}
