package com.yapzhenyie.GadgetsMenu.nms.v1_13_R2;

import net.minecraft.server.v1_13_R2.AxisAlignedBB;
import net.minecraft.server.v1_13_R2.BlockPosition;
import net.minecraft.server.v1_13_R2.MovingObjectPosition;
import net.minecraft.server.v1_13_R2.Vec3D;
import net.minecraft.server.v1_13_R2.EnumDirection.EnumAxis;

public class NullBoundingBox extends AxisAlignedBB {
   public NullBoundingBox() {
      super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   }

   public double a() {
      return 0.0;
   }

   public AxisAlignedBB a(AxisAlignedBB arg0) {
      return this;
   }

   public AxisAlignedBB a(double arg0, double arg1, double arg2) {
      return this;
   }

   public MovingObjectPosition b(Vec3D arg0, Vec3D arg1) {
      return null;
   }

   public AxisAlignedBB grow(double arg0, double arg1, double arg2) {
      return this;
   }

   public AxisAlignedBB shrink(double arg0) {
      return this;
   }

   public AxisAlignedBB a(BlockPosition arg0) {
      return this;
   }

   public boolean a(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
      return false;
   }

   public boolean b(Vec3D arg0) {
      return false;
   }

   public AxisAlignedBB g(double arg0) {
      return this;
   }

   public AxisAlignedBB a(Vec3D arg0) {
      return this;
   }

   public AxisAlignedBB b(AxisAlignedBB arg0) {
      return this;
   }

   public AxisAlignedBB b(double arg0, double arg1, double arg2) {
      return this;
   }

   public boolean c(AxisAlignedBB arg0) {
      return false;
   }

   public AxisAlignedBB d(double arg0, double arg1, double arg2) {
      return this;
   }

   public double a(EnumAxis arg0) {
      return 0.0;
   }

   public MovingObjectPosition a(Vec3D arg0, Vec3D arg1, BlockPosition arg2) {
      return null;
   }

   public double b(EnumAxis arg0) {
      return 0.0;
   }

   public boolean e(double arg0, double arg1, double arg2) {
      return false;
   }

   public AxisAlignedBB f(double arg0, double arg1, double arg2) {
      return this;
   }
}
