package com.yapzhenyie.GadgetsMenu.nms.v1_8_R3.pathfinders;

import net.minecraft.server.v1_8_R3.EntityCreature;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.PathfinderGoal;
import net.minecraft.server.v1_8_R3.RandomPositionGenerator;
import net.minecraft.server.v1_8_R3.Vec3D;

public class PathFinderGoalPanic extends PathfinderGoal {
   private EntityCreature b;
   protected double a;
   public double c;
   public double d;
   public double e;

   public PathFinderGoalPanic(EntityCreature entitycreature, double d0) {
      this.b = entitycreature;
      this.a = d0;
      this.a(1);
   }

   public boolean a() {
      Vec3D vec3d = RandomPositionGenerator.a(this.b, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.c = vec3d.a;
      this.d = vec3d.b;
      this.e = vec3d.c;
      return true;
   }

   public void c() {
      Vec3D vec3d = RandomPositionGenerator.a(this.b, 5, 4);
      if (vec3d != null) {
         this.b.getNavigation().a(vec3d.a, vec3d.b, vec3d.c, 1.5);
      }
   }

   public boolean b() {
      if (this.b.ticksLived - this.b.hurtTimestamp > 100) {
         this.b.b((EntityLiving)null);
         return false;
      } else {
         return !this.b.getNavigation().m();
      }
   }
}
