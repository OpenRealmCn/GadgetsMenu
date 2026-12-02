package com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners;

import com.yapzhenyie.GadgetsMenu.utils.GDyeColor;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.block.banner.Pattern;

public class GPatterns {
   private GDyeColor baseColor;
   private List<Pattern> patterns = new ArrayList<>();
   private List<GPattern> gPatterns;

   public GPatterns(GDyeColor baseColor, List<GPattern> gPatterns) {
      this.baseColor = baseColor;
      this.gPatterns = gPatterns;

      for (GPattern p : gPatterns) {
         this.patterns.add(p.getPattern());
      }
   }

   public GDyeColor getBaseColor() {
      return this.baseColor;
   }

   public List<GPattern> getGPatterns() {
      return this.gPatterns;
   }

   public List<Pattern> getPatterns() {
      return this.patterns;
   }
}
