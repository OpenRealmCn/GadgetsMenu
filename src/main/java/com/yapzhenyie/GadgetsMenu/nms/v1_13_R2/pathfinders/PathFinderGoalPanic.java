package com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.pathfinders;

import net.minecraft.server.v1_13_R2.EntityCreature;
import net.minecraft.server.v1_13_R2.EntityLiving;
import net.minecraft.server.v1_13_R2.PathfinderGoal;
import net.minecraft.server.v1_13_R2.RandomPositionGenerator;
import net.minecraft.server.v1_13_R2.Vec3D;

public class PathFinderGoalPanic extends PathfinderGoal {
   private EntityCreature a;
   protected double b;
   public double c;
   public double d;
   public double e;

   public PathFinderGoalPanic(EntityCreature entitycreature, double d0) {
      this.a = entitycreature;
      this.b = d0;
      this.a(1);
   }

   public boolean a() {
      Vec3D vec3d = RandomPositionGenerator.a(this.a, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.c = vec3d.x;
      this.d = vec3d.y;
      this.e = vec3d.z;
      return true;
   }

   public void c() {
      Vec3D vec3d = RandomPositionGenerator.a(this.a, 5, 4);
      if (vec3d != null) {
         this.a.getNavigation().a(vec3d.x, vec3d.y, vec3d.z, 1.5);
      }
   }

   public boolean b() {
      if (this.a.ticksLived - this.a.hurtTimestamp > 100) {
         this.a.b((EntityLiving)null);
         return false;
      } else {
         return !this.a.getNavigation().p();
      }
   }
}
