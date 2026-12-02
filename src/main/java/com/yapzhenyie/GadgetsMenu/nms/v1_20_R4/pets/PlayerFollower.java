package com.yapzhenyie.GadgetsMenu.nms.v1_20_R4.pets;

import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.level.pathfinder.PathEntity;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class PlayerFollower {
   public static void followPlayer(Player player, Entity entity, double speed) {
      EntityInsentient petEntity = (EntityInsentient)((CraftEntity)entity).getHandle();
      Location targetLocation = player.getLocation();
      petEntity.K().a(2.0F);
      if (!player.getWorld().equals(entity.getWorld())) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }

      PathEntity path = petEntity.K().a(targetLocation.getX() + 1.0, targetLocation.getY(), targetLocation.getZ() + 1.0, 0);

      try {
         int distance = (int)Bukkit.getPlayer(player.getName()).getLocation().distance(entity.getLocation());
         if (distance > 15 && entity.isValid() && player.isOnGround()) {
            entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
         }

         if (path != null) {
            if (distance > 2) {
               if (!player.isFlying() && !player.isGliding()) {
                  petEntity.K().a(path, speed);
                  AttributeModifiable attributes = petEntity.f(GenericAttributes.r);
                  attributes.a(speed);
               } else {
                  AttributeModifiable attributes = petEntity.f(GenericAttributes.r);
                  attributes.a(0.0);
               }
            } else {
               AttributeModifiable attributes = petEntity.f(GenericAttributes.r);
               attributes.a(0.0);
            }
         }
      } catch (IllegalArgumentException ex) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }
   }
}
