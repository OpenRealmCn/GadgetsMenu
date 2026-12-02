package com.yapzhenyie.GadgetsMenu.nms.v1_21_R3.pets;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.goal.PathfinderGoalFloat;
import net.minecraft.world.entity.ai.goal.PathfinderGoalLookAtPlayer;
import net.minecraft.world.entity.ai.goal.PathfinderGoalRandomLookaround;
import net.minecraft.world.entity.ai.goal.PathfinderGoalSelector;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class Pathfinder {
   public static void removePathfinders(Entity entity) {
      net.minecraft.world.entity.Entity petEntity = ((CraftEntity)entity).getHandle();

      try {
         EntityInsentient creature = (EntityInsentient)petEntity;
         Field cField = PathfinderGoalSelector.class.getDeclaredField("b");
         cField.setAccessible(true);
         Field dField = PathfinderGoalSelector.class.getDeclaredField("c");
         dField.setAccessible(true);
         ((Map)cField.get(creature.bS)).clear();
         ((Map)cField.get(creature.bT)).clear();
         ((Set)dField.get(creature.bS)).clear();
         ((Set)dField.get(creature.bT)).clear();
         creature.bS.a(0, new PathfinderGoalLookAtPlayer(creature, EntityHuman.class, 6.0F));
         creature.bS.a(1, new PathfinderGoalRandomLookaround(creature));
         creature.bS.a(2, new PathfinderGoalFloat(creature));
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
