package com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.pets;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class PlayerFollower {
   public static void followPlayer(Player player, Entity entity, double speed) {
      Mob petEntity = (Mob)((CraftEntity)entity).getHandle();
      Location targetLocation = player.getLocation();
      petEntity.getNavigation().setMaxVisitedNodesMultiplier(2.0F);
      if (!player.getWorld().equals(entity.getWorld())) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }

      Path path = petEntity.getNavigation().createPath(targetLocation.getX() + 1.0, targetLocation.getY(), targetLocation.getZ() + 1.0, 0);

      try {
         int distance = (int)Bukkit.getPlayer(player.getName()).getLocation().distance(entity.getLocation());
         if (distance > 15 && entity.isValid() && player.isOnGround()) {
            entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
         }

         if (path != null) {
            if (distance > 2) {
               if (!player.isFlying() && !player.isGliding()) {
                  petEntity.getNavigation().moveTo(path, speed);
                  AttributeInstance attributes = petEntity.getAttribute(Attributes.MOVEMENT_SPEED);
                  attributes.setBaseValue(speed);
               } else {
                  AttributeInstance attributes = petEntity.getAttribute(Attributes.MOVEMENT_SPEED);
                  attributes.setBaseValue(0.0);
               }
            } else {
               AttributeInstance attributes = petEntity.getAttribute(Attributes.MOVEMENT_SPEED);
               attributes.setBaseValue(0.0);
            }
         }
      } catch (IllegalArgumentException ex) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }
   }
}
