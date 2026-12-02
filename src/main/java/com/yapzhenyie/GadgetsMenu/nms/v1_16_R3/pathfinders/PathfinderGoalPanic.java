package com.yapzhenyie.GadgetsMenu.nms.v1_16_R3.pathfinders;

import java.util.EnumSet;
import net.minecraft.server.v1_16_R3.EntityCreature;
import net.minecraft.server.v1_16_R3.EntityLiving;
import net.minecraft.server.v1_16_R3.PathfinderGoal;
import net.minecraft.server.v1_16_R3.RandomPositionGenerator;
import net.minecraft.server.v1_16_R3.Vec3D;
import net.minecraft.server.v1_16_R3.WorldServer;
import net.minecraft.server.v1_16_R3.PathfinderGoal.Type;

public class PathfinderGoalPanic extends PathfinderGoal {
   private EntityCreature entitycreature;
   protected double speed;
   public double x;
   public double y;
   public double z;

   public PathfinderGoalPanic(EntityCreature entitycreature, double speed) {
      this.entitycreature = entitycreature;
      this.speed = speed;
      this.a(EnumSet.of(Type.MOVE));
   }

   public boolean a() {
      Vec3D vec3d = RandomPositionGenerator.a(this.entitycreature, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.x = vec3d.x;
      this.y = vec3d.y;
      this.z = vec3d.z;
      return true;
   }

   public void c() {
      Vec3D vec3d = RandomPositionGenerator.a(this.entitycreature, 5, 4);
      if (vec3d != null) {
         this.entitycreature.getNavigation().a(vec3d.x, vec3d.y, vec3d.z, this.speed);
      }
   }

   public boolean b() {
      if (this.entitycreature.ticksLived - this.entitycreature.hurtTimestamp > 100) {
         this.entitycreature.a((WorldServer)this.entitycreature.getWorld(), (EntityLiving)null);
         return false;
      } else {
         return !this.entitycreature.getNavigation().m();
      }
   }
}
