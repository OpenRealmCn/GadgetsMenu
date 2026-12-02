package com.yapzhenyie.GadgetsMenu.nms.v1_17_R1.pathfinders;

import java.util.EnumSet;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.goal.PathfinderGoal;
import net.minecraft.world.entity.ai.goal.PathfinderGoal.Type;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3D;

public class PathfinderGoalPanic extends PathfinderGoal {
   private EntityCreature entitycreature;
   protected double speed;
   public double x;
   public double y;
   public double z;

   public PathfinderGoalPanic(EntityCreature entitycreature, double speed) {
      this.entitycreature = entitycreature;
      this.speed = speed;
      this.a(EnumSet.of(Type.a));
   }

   public boolean a() {
      Vec3D vec3d = LandRandomPos.a(this.entitycreature, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.x = vec3d.getX();
      this.y = vec3d.getY();
      this.z = vec3d.getZ();
      return true;
   }

   public void c() {
      Vec3D vec3d = LandRandomPos.a(this.entitycreature, 5, 4);
      if (vec3d != null) {
         this.entitycreature.getNavigation().a(vec3d.getX(), vec3d.getY(), vec3d.getZ(), this.speed);
      }
   }

   public boolean b() {
      if (this.entitycreature.R - this.entitycreature.dH() > 100) {
         this.entitycreature.a((WorldServer)this.entitycreature.getWorld(), (EntityLiving)null);
         return false;
      } else {
         return !this.entitycreature.getNavigation().m();
      }
   }
}
