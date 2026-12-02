package com.yapzhenyie.GadgetsMenu.nms.v1_15_R1;

import net.minecraft.server.v1_15_R1.AxisAlignedBB;
import net.minecraft.server.v1_15_R1.BlockPosition;
import net.minecraft.server.v1_15_R1.Vec3D;
import net.minecraft.server.v1_15_R1.EnumDirection.EnumAxis;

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

   public double b(EnumAxis arg0) {
      return 0.0;
   }

   public boolean e(double arg0, double arg1, double arg2) {
      return false;
   }

   public double b() {
      return 0.0;
   }

   public double c() {
      return 0.0;
   }

   public double d() {
      return 0.0;
   }

   public boolean c(Vec3D var0) {
      return false;
   }

   public Vec3D f() {
      return Vec3D.a;
   }
}
