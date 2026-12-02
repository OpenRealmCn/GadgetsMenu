package com.yapzhenyie.GadgetsMenu.utils;

public enum GInventory {
   LAY_OUT_21(new int[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34}),
   LAY_OUT_36_I(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35}),
   LAY_OUT_36_II(
      new int[]{9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44}
   );

   private int[] layOut;

   GInventory(int[] layOut) {
      this.layOut = layOut;
   }

   public int[] getLayOut() {
      return this.layOut;
   }

   public static int getMaxPagesAmount(int maxItems, int size) {
      int max = maxItems;
      int i = size;
      if (i == 0) {
         return 1;
      }

      if (i % max == 0) {
         return i / max;
      }

      double j = i / max;
      int h = (int)Math.floor(j * 100.0) / 100;
      return h + 1;
   }
}
