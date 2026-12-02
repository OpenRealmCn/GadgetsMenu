package com.yapzhenyie.GadgetsMenu.utils.mysteryvault.animations;

import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import org.bukkit.block.BlockFace;
import org.bukkit.inventory.ItemStack;

public class GMiniBlock {
   private GMaterial material;
   private ItemStack itemStack;
   public static double additionY = 2.6;

   public GMiniBlock(GMaterial material) {
      this.material = material;
      this.itemStack = ItemUtils.item("mini block", this.material);
   }

   public GMaterial getMaterial() {
      return this.material;
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }

   @Override
   public String toString() {
      return this.itemStack.toString();
   }

   public static float getYawByBlockFace(BlockFace blockFace) {
      if (blockFace == BlockFace.EAST) {
         return -90.0F;
      } else if (blockFace == BlockFace.SOUTH) {
         return 0.0F;
      } else if (blockFace == BlockFace.WEST) {
         return 90.0F;
      } else {
         return blockFace == BlockFace.NORTH ? 180.0F : 0.0F;
      }
   }
}
