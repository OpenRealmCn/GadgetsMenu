package com.yapzhenyie.GadgetsMenu.listeners.v1_17;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.Pet;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.world.EntitiesUnloadEvent;

public class EntityListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onEntityUnload(EntitiesUnloadEvent event) {
      for (Entity entity : event.getEntities()) {
         if (!entity.isDead() && (entity.hasMetadata(GadgetsMenu.getInstance().getPluginName()) || Pet.entities.contains(entity))) {
            entity.remove();
            Object var4 = null;
         }
      }
   }
}
