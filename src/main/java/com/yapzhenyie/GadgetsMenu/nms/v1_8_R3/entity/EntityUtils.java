package com.yapzhenyie.GadgetsMenu.nms.v1_8_R3.entity;

import com.yapzhenyie.GadgetsMenu.nms.v1_8_R3.pathfinders.PathFinderGoalPanic;
import net.minecraft.server.v1_8_R3.EntityCreature;
import net.minecraft.server.v1_8_R3.EntityInsentient;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class EntityUtils {
   public static void makeEntityPanic(Entity entity) {
      EntityInsentient insentient = (EntityInsentient)((CraftEntity)entity).getHandle();
      insentient.goalSelector.a(3, new PathFinderGoalPanic((EntityCreature)insentient, 0.4));
   }
}
