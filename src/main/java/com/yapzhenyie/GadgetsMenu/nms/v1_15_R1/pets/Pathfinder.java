package com.yapzhenyie.GadgetsMenu.nms.v1_15_R1.pets;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.v1_15_R1.EntityHuman;
import net.minecraft.server.v1_15_R1.EntityInsentient;
import net.minecraft.server.v1_15_R1.PathfinderGoalFloat;
import net.minecraft.server.v1_15_R1.PathfinderGoalLookAtPlayer;
import net.minecraft.server.v1_15_R1.PathfinderGoalRandomLookaround;
import net.minecraft.server.v1_15_R1.PathfinderGoalSelector;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class Pathfinder {
   public static void removePathfinders(Entity entity) {
      net.minecraft.server.v1_15_R1.Entity PetEntity = ((CraftEntity)entity).getHandle();

      try {
         Field cField = PathfinderGoalSelector.class.getDeclaredField("c");
         cField.setAccessible(true);
         Field dField = PathfinderGoalSelector.class.getDeclaredField("d");
         dField.setAccessible(true);
         ((Map)cField.get(((EntityInsentient)PetEntity).goalSelector)).clear();
         ((Map)cField.get(((EntityInsentient)PetEntity).targetSelector)).clear();
         ((Set)dField.get(((EntityInsentient)PetEntity).goalSelector)).clear();
         ((Set)dField.get(((EntityInsentient)PetEntity).targetSelector)).clear();
         ((EntityInsentient)PetEntity).goalSelector.a(0, new PathfinderGoalLookAtPlayer((EntityInsentient)PetEntity, EntityHuman.class, 6.0F));
         ((EntityInsentient)PetEntity).goalSelector.a(1, new PathfinderGoalRandomLookaround((EntityInsentient)PetEntity));
         ((EntityInsentient)PetEntity).goalSelector.a(2, new PathfinderGoalFloat((EntityInsentient)PetEntity));
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
