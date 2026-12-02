package com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners;

import com.yapzhenyie.GadgetsMenu.utils.version.VersionPatternType;
import org.bukkit.DyeColor;
import org.bukkit.block.banner.Pattern;
import org.bukkit.block.banner.PatternType;

public enum GPatternType {
   BASE("b", VersionPatternType.BASE),
   BORDER("bo", VersionPatternType.BORDER),
   BRICKS("bri", VersionPatternType.BRICKS),
   CIRCLE_MIDDLE("mc", VersionPatternType.CIRCLE),
   CREEPER("cre", VersionPatternType.CREEPER),
   CROSS("cr", VersionPatternType.CROSS),
   CURLY_BORDER("cbo", VersionPatternType.CURLY_BORDER),
   DIAGONAL_LEFT("ld", VersionPatternType.DIAGONAL_LEFT),
   DIAGONAL_LEFT_MIRROR("lud", VersionPatternType.DIAGONAL_UP_LEFT),
   DIAGONAL_RIGHT("rud", VersionPatternType.DIAGONAL_RIGHT),
   DIAGONAL_RIGHT_MIRROR("rd", VersionPatternType.DIAGONAL_UP_RIGHT),
   FLOWER("flo", VersionPatternType.FLOWER),
   GRADIENT("gra", VersionPatternType.GRADIENT),
   GRADIENT_UP("gru", VersionPatternType.GRADIENT_UP),
   HALF_HORIZONTAL("hh", VersionPatternType.HALF_HORIZONTAL),
   HALF_HORIZONTAL_MIRROR("hhb", VersionPatternType.HALF_HORIZONTAL_BOTTOM),
   HALF_VERTICAL("vh", VersionPatternType.HALF_VERTICAL),
   HALF_VERTICAL_MIRROR("vhr", VersionPatternType.HALF_VERTICAL_RIGHT),
   MOJANG("moj", VersionPatternType.MOJANG),
   RHOMBUS_MIDDLE("mr", VersionPatternType.RHOMBUS),
   SKULL("sku", VersionPatternType.SKULL),
   SQUARE_BOTTOM_LEFT("bl", VersionPatternType.SQUARE_BOTTOM_LEFT),
   SQUARE_BOTTOM_RIGHT("br", VersionPatternType.SQUARE_BOTTOM_RIGHT),
   SQUARE_TOP_LEFT("tl", VersionPatternType.SQUARE_TOP_LEFT),
   SQUARE_TOP_RIGHT("tr", VersionPatternType.SQUARE_TOP_RIGHT),
   STRAIGHT_CROSS("sc", VersionPatternType.STRAIGHT_CROSS),
   STRIPE_BOTTOM("bs", VersionPatternType.STRIPE_BOTTOM),
   STRIPE_CENTER("cs", VersionPatternType.STRIPE_CENTER),
   STRIPE_DOWNLEFT("dls", VersionPatternType.STRIPE_DOWNLEFT),
   STRIPE_DOWNRIGHT("drs", VersionPatternType.STRIPE_DOWNRIGHT),
   STRIPE_LEFT("ls", VersionPatternType.STRIPE_LEFT),
   STRIPE_MIDDLE("ms", VersionPatternType.STRIPE_MIDDLE),
   STRIPE_RIGHT("rs", VersionPatternType.STRIPE_RIGHT),
   STRIPE_SMALL("ss", VersionPatternType.SMALL_STRIPES),
   STRIPE_TOP("ts", VersionPatternType.STRIPE_TOP),
   TRIANGLE_BOTTOM("bt", VersionPatternType.TRIANGLE_BOTTOM),
   TRIANGLE_TOP("tt", VersionPatternType.TRIANGLE_TOP),
   TRIANGLES_BOTTOM("bts", VersionPatternType.TRIANGLES_BOTTOM),
   TRIANGLES_TOP("tts", VersionPatternType.TRIANGLES_TOP);

   private String identifier;
   private VersionPatternType patternType;

   GPatternType(String identifier, VersionPatternType patternType) {
      this.identifier = identifier;
      this.patternType = patternType;
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public PatternType getPatternType() {
      return this.patternType.getValue();
   }

   public Pattern toColor(DyeColor color) {
      return new Pattern(color, this.getPatternType());
   }

   public static PatternType getByIdentifier(String identifier) throws NullPointerException {
      for (GPatternType type : values()) {
         if (type.getIdentifier().equalsIgnoreCase(identifier)) {
            return type.getPatternType();
         }
      }

      return null;
   }
}
