package com.yapzhenyie.GadgetsMenu.nms.v1_12_R1.pets;

import com.google.common.collect.Sets;
import java.lang.reflect.Field;
import net.minecraft.server.v1_12_R1.EntityHuman;
import net.minecraft.server.v1_12_R1.EntityInsentient;
import net.minecraft.server.v1_12_R1.PathfinderGoalFloat;
import net.minecraft.server.v1_12_R1.PathfinderGoalLookAtPlayer;
import net.minecraft.server.v1_12_R1.PathfinderGoalRandomLookaround;
import net.minecraft.server.v1_12_R1.PathfinderGoalSelector;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class Pathfinder {
   public static void removePathfinders(Entity entity) {
      net.minecraft.server.v1_12_R1.Entity PetEntity = ((CraftEntity)entity).getHandle();

      try {
         Field bField = PathfinderGoalSelector.class.getDeclaredField("b");
         bField.setAccessible(true);
         Field cField = PathfinderGoalSelector.class.getDeclaredField("c");
         cField.setAccessible(true);
         bField.set(((EntityInsentient)PetEntity).goalSelector, Sets.newLinkedHashSet());
         bField.set(((EntityInsentient)PetEntity).targetSelector, Sets.newLinkedHashSet());
         cField.set(((EntityInsentient)PetEntity).goalSelector, Sets.newLinkedHashSet());
         cField.set(((EntityInsentient)PetEntity).targetSelector, Sets.newLinkedHashSet());
         ((EntityInsentient)PetEntity).goalSelector.a(0, new PathfinderGoalLookAtPlayer((EntityInsentient)PetEntity, EntityHuman.class, 6.0F));
         ((EntityInsentient)PetEntity).goalSelector.a(1, new PathfinderGoalRandomLookaround((EntityInsentient)PetEntity));
         ((EntityInsentient)PetEntity).goalSelector.a(2, new PathfinderGoalFloat((EntityInsentient)PetEntity));
      } catch (Exception Ex) {
         Ex.printStackTrace();
      }
   }
}
