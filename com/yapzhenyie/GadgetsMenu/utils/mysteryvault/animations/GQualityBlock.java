package com.yapzhenyie.GadgetsMenu.utils.mysteryvault.animations;

import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;

public class GQualityBlock {
   private GMaterial material;
   private int rotationalAngleX;
   private int rotationalAngleY;
   private int rotationalAngleZ;
   private ItemStack itemStack;
   private boolean hasRotate;

   public GQualityBlock(GMaterial material) {
      this.material = material;
      this.rotationalAngleX = 0;
      this.rotationalAngleY = 0;
      this.rotationalAngleZ = 0;
      this.hasRotate = false;
      this.itemStack = ItemUtils.item("quality block", this.material);
   }

   public GQualityBlock(GMaterial material, int rotationalAngleX, int rotationalAngleY, int rotationalAngleZ) {
      this.material = material;
      this.rotationalAngleX = rotationalAngleX;
      this.rotationalAngleY = rotationalAngleY;
      this.rotationalAngleZ = rotationalAngleZ;
      this.hasRotate = true;
      this.itemStack = ItemUtils.item("quality block", this.material);
   }

   public GMaterial getMaterial() {
      return this.material;
   }

   public boolean hasRotate() {
      return this.hasRotate;
   }

   public int getRotationalAngleX() {
      return this.rotationalAngleX;
   }

   public int getRotationalAngleY() {
      return this.rotationalAngleY;
   }

   public int getRotationalAngleZ() {
      return this.rotationalAngleZ;
   }

   public EulerAngle getEulerAngle() {
      return new EulerAngle(degreeToRadians(this.rotationalAngleX), degreeToRadians(this.rotationalAngleY), degreeToRadians(this.rotationalAngleZ));
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }

   @Override
   public String toString() {
      return this.itemStack.toString();
   }

   private static double degreeToRadians(int degree) {
      return degree / 180.0 * Math.PI;
   }
}
