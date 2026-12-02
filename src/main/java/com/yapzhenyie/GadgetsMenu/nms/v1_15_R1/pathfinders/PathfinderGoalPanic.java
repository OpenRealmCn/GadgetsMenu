package com.yapzhenyie.GadgetsMenu.nms.v1_15_R1.pathfinders;

import java.util.EnumSet;
import net.minecraft.server.v1_15_R1.EntityCreature;
import net.minecraft.server.v1_15_R1.EntityLiving;
import net.minecraft.server.v1_15_R1.PathfinderGoal;
import net.minecraft.server.v1_15_R1.RandomPositionGenerator;
import net.minecraft.server.v1_15_R1.Vec3D;
import net.minecraft.server.v1_15_R1.PathfinderGoal.Type;

public class PathfinderGoalPanic extends PathfinderGoal {
   private EntityCreature creature;
   protected double speed;
   public double c;
   public double d;
   public double e;

   public PathfinderGoalPanic(EntityCreature creature, double speed) {
      this.creature = creature;
      this.speed = speed;
      this.a(EnumSet.of(Type.MOVE));
   }

   public boolean a() {
      Vec3D vec3d = RandomPositionGenerator.a(this.creature, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.c = vec3d.x;
      this.d = vec3d.y;
      this.e = vec3d.z;
      return true;
   }

   public void c() {
      Vec3D vec3d = RandomPositionGenerator.a(this.creature, 5, 4);
      if (vec3d != null) {
         this.creature.getNavigation().a(vec3d.x, vec3d.y, vec3d.z, this.speed);
      }
   }

   public boolean b() {
      if (this.creature.ticksLived - this.creature.hurtTimestamp > 100) {
         this.creature.b((EntityLiving)null);
         return false;
      } else {
         return !this.creature.getNavigation().m();
      }
   }
}
