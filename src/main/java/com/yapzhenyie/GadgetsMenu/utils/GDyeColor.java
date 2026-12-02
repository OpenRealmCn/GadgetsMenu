package com.yapzhenyie.GadgetsMenu.utils;

import org.bukkit.DyeColor;

public enum GDyeColor {
   WHITE(0, 15, EnumMaterial.WHITE_BANNER),
   ORANGE(1, 14, EnumMaterial.ORANGE_BANNER),
   MAGENTA(2, 13, EnumMaterial.MAGENTA_BANNER),
   LIGHT_BLUE(3, 12, EnumMaterial.LIGHT_BLUE_BANNER),
   YELLOW(4, 11, EnumMaterial.YELLOW_BANNER),
   LIME(5, 10, EnumMaterial.LIME_BANNER),
   PINK(6, 9, EnumMaterial.PINK_BANNER),
   GRAY(7, 8, EnumMaterial.GRAY_BANNER),
   LIGHT_GRAY(8, 7, EnumMaterial.LIGHT_GRAY_BANNER),
   SILVER(8, 7, EnumMaterial.LIGHT_GRAY_BANNER),
   CYAN(9, 6, EnumMaterial.CYAN_BANNER),
   PURPLE(10, 5, EnumMaterial.PURPLE_BANNER),
   BLUE(11, 4, EnumMaterial.BLUE_BANNER),
   BROWN(12, 3, EnumMaterial.BROWN_BANNER),
   GREEN(13, 2, EnumMaterial.GREEN_BANNER),
   RED(14, 1, EnumMaterial.RED_BANNER),
   BLACK(15, 0, EnumMaterial.BLACK_BANNER);

   private final byte woolData;
   private final byte dyeData;
   private final EnumMaterial coloredBanner;

   GDyeColor(int woolData, int dyeData, EnumMaterial coloredBanner) {
      this.woolData = (byte)woolData;
      this.dyeData = (byte)dyeData;
      this.coloredBanner = coloredBanner;
   }

   public byte getWoolData() {
      return this.woolData;
   }

   public byte getDyeData() {
      return this.dyeData;
   }

   public EnumMaterial getColoredBanner() {
      return this.coloredBanner;
   }

   public DyeColor getColor() {
      if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && this == LIGHT_GRAY) {
         return DyeColor.valueOf("SILVER");
      } else {
         return VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && this == SILVER
            ? DyeColor.valueOf("LIGHT_GRAY")
            : DyeColor.valueOf(this.toString());
      }
   }

   public static GDyeColor getNextColor(GDyeColor recent) {
      return recent == BLACK ? WHITE : getByWoolData((byte)(recent.getWoolData() + 1));
   }

   public static GDyeColor getByWoolData(byte data) {
      for (GDyeColor color : values()) {
         if (color.woolData == data) {
            return color;
         }
      }

      return null;
   }

   public static GDyeColor getByDyeData(byte data) {
      for (GDyeColor color : values()) {
         if (color.dyeData == data) {
            return color;
         }
      }

      return null;
   }

   public String getName() {
      return this == SILVER ? LIGHT_GRAY.name() : this.name();
   }
}
