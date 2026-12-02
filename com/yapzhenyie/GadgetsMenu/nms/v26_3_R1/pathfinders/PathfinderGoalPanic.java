package com.yapzhenyie.GadgetsMenu.nms.v26_3_R1.pathfinders;

import java.util.EnumSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.Goal.Flag;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;

public class PathfinderGoalPanic extends Goal {
   private final PathfinderMob creature;
   protected double speed;
   public double x;
   public double y;
   public double z;

   public PathfinderGoalPanic(PathfinderMob creature, double speed) {
      this.creature = creature;
      this.speed = speed;
      this.setFlags(EnumSet.of(Flag.MOVE));
   }

   public boolean canUse() {
      Vec3 vec3d = LandRandomPos.getPos(this.creature, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.x = vec3d.x();
      this.y = vec3d.y();
      this.z = vec3d.z();
      return true;
   }

   public void start() {
      Vec3 vec3d = LandRandomPos.getPos(this.creature, 5, 4);
      if (vec3d != null) {
         this.creature.getNavigation().moveTo(vec3d.x(), vec3d.y(), vec3d.z(), this.speed);
      }
   }

   public boolean canContinueToUse() {
      if (this.creature.tickCount - this.creature.getLastHurtByMobTimestamp() > 100) {
         this.creature.killedEntity((ServerLevel)this.creature.level(), null, this.creature.damageSources().generic());
         return false;
      } else {
         return !this.creature.getNavigation().isDone();
      }
   }
}
