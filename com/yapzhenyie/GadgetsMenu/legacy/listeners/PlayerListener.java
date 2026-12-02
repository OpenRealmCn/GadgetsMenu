package com.yapzhenyie.GadgetsMenu.legacy.listeners;

import com.yapzhenyie.GadgetsMenu.legacy.nms.NMSManager;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.spigotmc.event.entity.EntityDismountEvent;

public class PlayerListener implements Listener {
   private NMSManager nmsManager = new NMSManager();

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onDismountPlayer(EntityDismountEvent event) {
      if (event.getDismounted() instanceof Player) {
         if (WorldUtils.isWorldEnabled(event.getDismounted().getWorld())) {
            this.nmsManager.passengerDismount(event);
         }
      }
   }
}
