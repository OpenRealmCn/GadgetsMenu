package com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners;

import com.yapzhenyie.GadgetsMenu.utils.GDyeColor;
import org.bukkit.DyeColor;
import org.bukkit.block.banner.Pattern;

public class GPattern {
   private GDyeColor color;
   private String patternIdentifier;
   private GPatternType patternType;

   public GPattern(GDyeColor color, String patternIdentifier) {
      this.color = color;
      this.patternIdentifier = patternIdentifier;
      this.patternType = null;
   }

   public GPattern(GDyeColor color, GPatternType patternType) {
      this.color = color;
      this.patternIdentifier = null;
      this.patternType = patternType;
   }

   public DyeColor getColor() {
      return this.color.getColor();
   }

   public String getPatternIdentifier() {
      return this.patternIdentifier;
   }

   public GPatternType getPatternType() {
      return this.patternType;
   }

   public Pattern getPattern() {
      return this.patternIdentifier != null
         ? new Pattern(this.color.getColor(), GPatternType.getByIdentifier(this.patternIdentifier))
         : new Pattern(this.color.getColor(), this.patternType.getPatternType());
   }
}
