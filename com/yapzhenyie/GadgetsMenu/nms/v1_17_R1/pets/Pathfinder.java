package com.yapzhenyie.GadgetsMenu.nms.v1_17_R1.pets;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.goal.PathfinderGoalFloat;
import net.minecraft.world.entity.ai.goal.PathfinderGoalLookAtPlayer;
import net.minecraft.world.entity.ai.goal.PathfinderGoalRandomLookaround;
import net.minecraft.world.entity.ai.goal.PathfinderGoalSelector;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class Pathfinder {
   public static void removePathfinders(Entity entity) {
      net.minecraft.world.entity.Entity PetEntity = ((CraftEntity)entity).getHandle();

      try {
         Field cField = PathfinderGoalSelector.class.getDeclaredField("c");
         cField.setAccessible(true);
         Field dField = PathfinderGoalSelector.class.getDeclaredField("d");
         dField.setAccessible(true);
         ((Map)cField.get(((EntityInsentient)PetEntity).bP)).clear();
         ((Map)cField.get(((EntityInsentient)PetEntity).bQ)).clear();
         ((Set)dField.get(((EntityInsentient)PetEntity).bP)).clear();
         ((Set)dField.get(((EntityInsentient)PetEntity).bQ)).clear();
         ((EntityInsentient)PetEntity).bP.a(0, new PathfinderGoalLookAtPlayer((EntityInsentient)PetEntity, EntityHuman.class, 6.0F));
         ((EntityInsentient)PetEntity).bP.a(1, new PathfinderGoalRandomLookaround((EntityInsentient)PetEntity));
         ((EntityInsentient)PetEntity).bP.a(2, new PathfinderGoalFloat((EntityInsentient)PetEntity));
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
