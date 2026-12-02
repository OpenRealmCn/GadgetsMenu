package com.yapzhenyie.GadgetsMenu.nms.v1_17_R1.pets;

import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.attributes.AttributeModifiable;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.level.pathfinder.PathEntity;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

public class PlayerFollower {
   public static void followPlayer(Player player, Entity entity, double speed) {
      net.minecraft.world.entity.Entity petEntity = ((CraftEntity)entity).getHandle();
      ((EntityInsentient)petEntity).getNavigation().a(2.0F);
      Object petf = ((CraftEntity)entity).getHandle();
      Location targetLocation = player.getLocation();
      if (!player.getWorld().equals(entity.getWorld())) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }

      PathEntity path = null;

      try {
         Method createPathMethod = ReflectionUtils.getMethod(
            ((EntityInsentient)petf).getNavigation().getClass(), "a", double.class, double.class, double.class, int.class
         );
         path = (PathEntity)createPathMethod.invoke(
            ((EntityInsentient)petf).getNavigation(), targetLocation.getX() + 1.0, targetLocation.getY(), targetLocation.getZ() + 1.0, 0
         );
      } catch (NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e1) {
         e1.printStackTrace();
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
                  AttributeModifiable attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.d);
                  attributes.setValue(speed);
               } else {
                  AttributeModifiable attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.d);
                  attributes.setValue(0.0);
               }
            } else {
               AttributeModifiable attributes = ((EntityInsentient)((CraftEntity)entity).getHandle()).getAttributeInstance(GenericAttributes.d);
               attributes.setValue(0.0);
            }
         }
      } catch (IllegalArgumentException exception) {
         entity.teleport(player.getLocation(), TeleportCause.PLUGIN);
      }
   }
}
