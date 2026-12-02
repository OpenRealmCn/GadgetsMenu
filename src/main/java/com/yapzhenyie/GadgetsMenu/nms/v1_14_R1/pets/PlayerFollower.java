package com.yapzhenyie.GadgetsMenu.nms.v1_14_R1.pets;

import java.lang.reflect.InvocationTargetException;
import net.minecraft.server.v1_14_R1.AttributeInstance;
import net.minecraft.server.v1_14_R1.EntityInsentient;
import net.minecraft.server.v1_14_R1.EntityPlayer;
import net.minecraft.server.v1_14_R1.GenericAttributes;
import net.minecraft.server.v1_14_R1.NavigationAbstract;
import net.minecraft.server.v1_14_R1.PathEntity;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_14_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_14_R1.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class PlayerFollower {
   public static void followPlayer(Player player, Entity entity, double speed) {
      net.minecraft.server.v1_14_R1.Entity petEntity = ((CraftEntity)entity).getHandle();
      ((EntityInsentient)petEntity).getNavigation().a(2.0);
      Object petf = ((CraftEntity)entity).getHandle();
      Location targetLocation = player.getLocation();
      if (!player.getWorld().equals(entity.getWorld())) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }

      PathEntity path = null;

      try {
         path = ((EntityInsentient)petf).getNavigation().a(targetLocation.getX() + 1.0, targetLocation.getY(), targetLocation.getZ() + 1.0, 0);
      } catch (NoSuchMethodError e) {
         NavigationAbstract navigation = ((EntityInsentient)petf).getNavigation();

         try {
            path = (PathEntity)navigation.getClass()
               .getMethod("a", double.class, double.class, double.class)
               .invoke(navigation, targetLocation.getX() + 1.0, targetLocation.getY(), targetLocation.getZ() + 1.0);
         } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e1) {
            e1.printStackTrace();
         }
      }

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

                  try {
                     ((EntityInsentient)petf).getNavigation().a(owner, 0);
                  } catch (NoSuchMethodError e) {
                     try {
                        ((EntityInsentient)petf)
                           .getNavigation()
                           .getClass()
                           .getMethod("a", net.minecraft.server.v1_14_R1.Entity.class)
                           .invoke(((EntityInsentient)petf).getNavigation(), owner);
                     } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException | SecurityException e1) {
                        e1.printStackTrace();
                     }
                  }

                  AttributeInstance attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
                  attributes.setValue(speed);
               } else {
                  AttributeInstance attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
                  attributes.setValue(0.0);
               }
            } else {
               AttributeInstance attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.MOVEMENT_SPEED);
               attributes.setValue(0.0);
            }
         }
      } catch (IllegalArgumentException exception) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }
   }
}
