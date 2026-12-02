package com.yapzhenyie.GadgetsMenu.utils;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class EntityUtils {
   public static ArrayList<Entity> getNearbyEntities(Location location, double distance) {
      ArrayList<Entity> entities = new ArrayList<>();

      for (Entity ent : location.getWorld().getEntities()) {
         if (ent.getWorld() == location.getWorld() && ent.getLocation().distance(location) <= distance) {
            entities.add(ent);
         }
      }

      return entities;
   }

   public static List<LivingEntity> getNearbyLivingEntities(Location location, double range) {
      List<LivingEntity> livingEntities = new ArrayList<>();

      for (Entity livingEntity : location.getWorld().getEntities()) {
         if (livingEntity instanceof LivingEntity && !(livingEntity instanceof ArmorStand) && livingEntity.getLocation().distance(location) <= range) {
            livingEntities.add((LivingEntity)livingEntity);
         }
      }

      return livingEntities;
   }

   public static List<LivingEntity> getNearbyArmorStands(Location location, double range) {
      List<LivingEntity> livingEntities = new ArrayList<>();

      for (Entity livingEntity : location.getWorld().getEntities()) {
         if (livingEntity instanceof ArmorStand && livingEntity.getLocation().distance(location) <= range) {
            livingEntities.add((LivingEntity)livingEntity);
         }
      }

      return livingEntities;
   }
}
