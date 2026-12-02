package com.yapzhenyie.GadgetsMenu.nms.v1_21_R3.pathfinders;

import java.util.EnumSet;
import net.minecraft.server.level.WorldServer;
import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.entity.ai.goal.PathfinderGoal;
import net.minecraft.world.entity.ai.goal.PathfinderGoal.Type;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3D;

public class PathfinderGoalPanic extends PathfinderGoal {
   private final EntityCreature creature;
   protected double speed;
   public double x;
   public double y;
   public double z;

   public PathfinderGoalPanic(EntityCreature creature, double speed) {
      this.creature = creature;
      this.speed = speed;
      this.a(EnumSet.of(Type.a));
   }

   public boolean b() {
      Vec3D vec3d = LandRandomPos.a(this.creature, 5, 4);
      if (vec3d == null) {
         return false;
      }

      this.x = vec3d.a();
      this.y = vec3d.b();
      this.z = vec3d.c();
      return true;
   }

   public void d() {
      Vec3D vec3d = LandRandomPos.a(this.creature, 5, 4);
      if (vec3d != null) {
         this.creature.P().a(vec3d.a(), vec3d.b(), vec3d.c(), this.speed);
      }
   }

   public boolean c() {
      if (this.creature.af - this.creature.eq() > 100) {
         this.creature.a((WorldServer)this.creature.dV(), (net.minecraft.world.item.ItemStack)null);
         return false;
      } else {
         return !this.creature.P().k();
      }
   }
}
