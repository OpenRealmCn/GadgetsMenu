package com.yapzhenyie.GadgetsMenu.nms.v1_14_R1.pathfinders;

import java.util.EnumSet;
import net.minecraft.server.v1_14_R1.EntityCreature;
import net.minecraft.server.v1_14_R1.EntityLiving;
import net.minecraft.server.v1_14_R1.PathfinderGoal;
import net.minecraft.server.v1_14_R1.RandomPositionGenerator;
import net.minecraft.server.v1_14_R1.Vec3D;
import net.minecraft.server.v1_14_R1.PathfinderGoal.Type;

public class PathFinderGoalPanic extends PathfinderGoal {
   private EntityCreature b;
   protected double a;
   public double c;
   public double d;
   public double e;

   public PathFinderGoalPanic(EntityCreature entitycreature, double d0) {
      this.b = entitycreature;
      this.a = d0;
      this.a(EnumSet.of(Type.MOVE));
   }

   public boolean a() {
      Vec3D vec3d = RandomPositionGenerator.a(this.b, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.c = vec3d.x;
      this.d = vec3d.y;
      this.e = vec3d.z;
      return true;
   }

   public void c() {
      Vec3D vec3d = RandomPositionGenerator.a(this.b, 5, 4);
      if (vec3d != null) {
         this.b.getNavigation().a(vec3d.x, vec3d.y, vec3d.z, 1.5);
      }
   }

   public boolean b() {
      if (this.b.ticksLived - this.b.hurtTimestamp > 100) {
         this.b.b((EntityLiving)null);
         return false;
      } else {
         return !this.b.getNavigation().n();
      }
   }
}
