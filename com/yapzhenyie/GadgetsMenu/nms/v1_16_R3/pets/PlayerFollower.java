package com.yapzhenyie.GadgetsMenu.nms.v1_16_R3.pets;

import net.minecraft.server.v1_16_R3.AttributeModifiable;
import net.minecraft.server.v1_16_R3.EntityInsentient;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.GenericAttributes;
import net.minecraft.server.v1_16_R3.PathEntity;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class PlayerFollower {
   public static void followPlayer(Player player, Entity entity, double speed) {
      net.minecraft.server.v1_16_R3.Entity petEntity = ((CraftEntity)entity).getHandle();
      ((EntityInsentient)petEntity).getNavigation().a(2.0F);
      Object petf = ((CraftEntity)entity).getHandle();
      Location targetLocation = player.getLocation();
      if (!player.getWorld().equals(entity.getWorld())) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }

      PathEntity path = ((EntityInsentient)petf).getNavigation().a(targetLocation.getX() + 1.0, targetLocation.getY(), targetLocation.getZ() + 1.0, 0);

      try {
         int distance = (int)Bukkit.getPlayer(player.getName()).getLocation().distance(entity.getLocation());
         if (distance > 15 && entity.isValid() && player.isOnGround()) {
            entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
         }

         if (path != null) {
            if (distance > 2) {
               if (!player.isFlying() && !player.isGliding()) {
                  ((EntityInsentient)petf).getNavigation().a(path, speed);
                  EntityPlayer owner = ((CraftPlayer)player).getHandle();
                  ((EntityInsentient)petf).getNavigation().a(owner, 0);
                  AttributeModifiable attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
                  attributes.setValue(speed);
               } else {
                  AttributeModifiable attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
                  attributes.setValue(0.0);
               }
            } else {
               AttributeModifiable attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
               attributes.setValue(0.0);
            }
         }
      } catch (IllegalArgumentException exception) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }
   }
}
