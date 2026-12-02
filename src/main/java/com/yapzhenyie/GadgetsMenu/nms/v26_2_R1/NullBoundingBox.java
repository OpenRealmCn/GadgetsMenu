package com.yapzhenyie.GadgetsMenu.nms.v26_2_R1;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class NullBoundingBox extends AABB {
   public NullBoundingBox() {
      super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   }

   public double min(Axis arg0) {
      return 0.0;
   }

   public double max(Axis arg0) {
      return 0.0;
   }

   public AABB contract(double arg0, double arg1, double arg2) {
      return this;
   }

   public AABB expandTowards(Vec3 arg0) {
      return this;
   }

   public AABB expandTowards(double arg0, double arg1, double arg2) {
      return this;
   }

   public AABB inflate(double arg0, double arg1, double arg2) {
      return this;
   }

   public AABB inflate(double arg0) {
      return this;
   }

   public AABB intersect(AABB arg0) {
      return this;
   }

   public AABB minmax(AABB arg0) {
      return this;
   }

   public AABB move(double arg0, double arg1, double arg2) {
      return this;
   }

   public AABB move(BlockPos arg0) {
      return this;
   }

   public boolean intersects(AABB arg0) {
      return false;
   }

   public boolean intersects(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
      return false;
   }

   public boolean contains(Vec3 var0) {
      return false;
   }

   public boolean contains(double arg0, double arg1, double arg2) {
      return false;
   }

   public double getSize() {
      return 0.0;
   }

   public double getXsize() {
      return 0.0;
   }

   public double getYsize() {
      return 0.0;
   }

   public double getZsize() {
      return 0.0;
   }

   public AABB deflate(double arg0) {
      return this;
   }

   public Vec3 getCenter() {
      return Vec3.ZERO;
   }
}
