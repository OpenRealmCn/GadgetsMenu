package com.yapzhenyie.GadgetsMenu.nms.v1_21_R3;

import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection.EnumAxis;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;

public class NullBoundingBox extends AxisAlignedBB {
   public NullBoundingBox() {
      super(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
   }

   public double a(EnumAxis arg0) {
      return 0.0;
   }

   public double b(EnumAxis arg0) {
      return 0.0;
   }

   public AxisAlignedBB a(double arg0, double arg1, double arg2) {
      return this;
   }

   public AxisAlignedBB b(Vec3D arg0) {
      return this;
   }

   public AxisAlignedBB b(double arg0, double arg1, double arg2) {
      return this;
   }

   public AxisAlignedBB c(double arg0, double arg1, double arg2) {
      return this;
   }

   public AxisAlignedBB g(double arg0) {
      return this;
   }

   public AxisAlignedBB a(AxisAlignedBB arg0) {
      return this;
   }

   public AxisAlignedBB b(AxisAlignedBB arg0) {
      return this;
   }

   public AxisAlignedBB d(double arg0, double arg1, double arg2) {
      return this;
   }

   public AxisAlignedBB a(BlockPosition arg0) {
      return this;
   }

   public boolean c(AxisAlignedBB arg0) {
      return false;
   }

   public boolean a(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
      return false;
   }

   public boolean d(Vec3D var0) {
      return false;
   }

   public boolean e(double arg0, double arg1, double arg2) {
      return false;
   }

   public double a() {
      return 0.0;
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

   public AxisAlignedBB h(double arg0) {
      return this;
   }

   public Vec3D f() {
      return Vec3D.c;
   }
}
