package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.block.banner.PatternType;

public enum VersionPatternType {
   BASE("BASE", "base"),
   SQUARE_BOTTOM_LEFT("SQUARE_BOTTOM_LEFT", "square_bottom_left"),
   SQUARE_BOTTOM_RIGHT("SQUARE_BOTTOM_RIGHT", "square_bottom_right"),
   SQUARE_TOP_LEFT("SQUARE_TOP_LEFT", "square_top_left"),
   SQUARE_TOP_RIGHT("SQUARE_TOP_RIGHT", "square_top_right"),
   STRIPE_BOTTOM("STRIPE_BOTTOM", "stripe_bottom"),
   STRIPE_TOP("STRIPE_TOP", "stripe_top"),
   STRIPE_LEFT("STRIPE_LEFT", "stripe_left"),
   STRIPE_RIGHT("STRIPE_RIGHT", "stripe_right"),
   STRIPE_CENTER("STRIPE_CENTER", "stripe_center"),
   STRIPE_MIDDLE("STRIPE_MIDDLE", "stripe_middle"),
   STRIPE_DOWNRIGHT("STRIPE_DOWNRIGHT", "stripe_downright"),
   STRIPE_DOWNLEFT("STRIPE_DOWNLEFT", "stripe_downleft"),
   SMALL_STRIPES("STRIPE_SMALL", "small_stripes"),
   CROSS("CROSS", "cross"),
   STRAIGHT_CROSS("STRAIGHT_CROSS", "straight_cross"),
   TRIANGLE_BOTTOM("TRIANGLE_BOTTOM", "triangle_bottom"),
   TRIANGLE_TOP("TRIANGLE_TOP", "triangle_top"),
   TRIANGLES_BOTTOM("TRIANGLES_BOTTOM", "triangles_bottom"),
   TRIANGLES_TOP("TRIANGLES_TOP", "triangles_top"),
   DIAGONAL_LEFT("DIAGONAL_LEFT", "diagonal_left"),
   DIAGONAL_UP_RIGHT("DIAGONAL_RIGHT_MIRROR", "diagonal_up_right"),
   DIAGONAL_UP_LEFT("DIAGONAL_LEFT_MIRROR", "diagonal_up_left"),
   DIAGONAL_RIGHT("DIAGONAL_RIGHT", "diagonal_right"),
   CIRCLE("CIRCLE_MIDDLE", "circle"),
   RHOMBUS("RHOMBUS_MIDDLE", "rhombus"),
   HALF_VERTICAL("HALF_VERTICAL", "half_vertical"),
   HALF_HORIZONTAL("HALF_HORIZONTAL", "half_horizontal"),
   HALF_VERTICAL_RIGHT("HALF_VERTICAL_MIRROR", "half_vertical_right"),
   HALF_HORIZONTAL_BOTTOM("HALF_HORIZONTAL_MIRROR", "half_horizontal_bottom"),
   BORDER("BORDER", "border"),
   CURLY_BORDER("CURLY_BORDER", "curly_border"),
   CREEPER("CREEPER", "creeper"),
   GRADIENT("GRADIENT", "gradient"),
   GRADIENT_UP("GRADIENT_UP", "gradient_up"),
   BRICKS("BRICKS", "bricks"),
   SKULL("SKULL", "skull"),
   FLOWER("FLOWER", "flower"),
   MOJANG("MOJANG", "mojang");

   private final String legacyValue;
   private final String newValue;

   VersionPatternType(String legacyValue, String newValue) {
      this.legacyValue = legacyValue;
      this.newValue = newValue;
   }

   public PatternType getValue() {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)) {
         return (PatternType)Registry.BANNER_PATTERN.get(NamespacedKey.minecraft(this.newValue));
      }

      try {
         return (PatternType)ReflectionUtils.invokeMethod(null, Class.forName("org.bukkit.block.banner.PatternType"), "valueOf", this.legacyValue);
      } catch (Exception e) {
         return null;
      }
   }
}
