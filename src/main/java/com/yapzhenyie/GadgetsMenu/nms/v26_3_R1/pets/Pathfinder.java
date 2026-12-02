package com.yapzhenyie.GadgetsMenu.nms.v26_3_R1.pets;

import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.player.Player;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class Pathfinder {
   public static void removePathfinders(Entity entity) {
      net.minecraft.world.entity.Entity petEntity = ((CraftEntity)entity).getHandle();

      try {
         Mob creature = (Mob)petEntity;
         if (VersionManager.isPaperServer()) {
            Field goalSelectorField = Mob.class.getDeclaredField("goalSelector");
            goalSelectorField.setAccessible(true);
            GoalSelector goalSelector = (GoalSelector)goalSelectorField.get(creature);
            Field targetSelectorField = Mob.class.getDeclaredField("targetSelector");
            targetSelectorField.setAccessible(true);
            GoalSelector targetSelector = (GoalSelector)targetSelectorField.get(creature);
            Field cField = GoalSelector.class.getDeclaredField("lockedFlags");
            cField.setAccessible(true);
            Field dField = GoalSelector.class.getDeclaredField("availableGoals");
            dField.setAccessible(true);
            ((Map)cField.get(goalSelector)).clear();
            ((Map)cField.get(targetSelector)).clear();
            ((Set)dField.get(goalSelector)).clear();
            ((Set)dField.get(targetSelector)).clear();
            goalSelector.addGoal(0, new LookAtPlayerGoal(creature, Player.class, 6.0F));
            goalSelector.addGoal(1, new RandomLookAroundGoal(creature));
            goalSelector.addGoal(2, new FloatGoal(creature));
         } else {
            Field cField = GoalSelector.class.getDeclaredField("lockedFlags");
            cField.setAccessible(true);
            Field dField = GoalSelector.class.getDeclaredField("availableGoals");
            dField.setAccessible(true);
            ((Map)cField.get(creature.goalSelector)).clear();
            ((Map)cField.get(creature.targetSelector)).clear();
            ((Set)dField.get(creature.goalSelector)).clear();
            ((Set)dField.get(creature.targetSelector)).clear();
            creature.goalSelector.addGoal(0, new LookAtPlayerGoal(creature, Player.class, 6.0F));
            creature.goalSelector.addGoal(1, new RandomLookAroundGoal(creature));
            creature.goalSelector.addGoal(2, new FloatGoal(creature));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
