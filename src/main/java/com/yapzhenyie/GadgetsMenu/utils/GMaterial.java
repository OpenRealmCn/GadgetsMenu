package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.utils.constant.EnumCommonURL;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPattern;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPatternType;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPatterns;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang.Validate;
import org.bukkit.Color;
import org.jetbrains.annotations.NotNull;

public class GMaterial {
   private EnumMaterial material = EnumMaterial.BARRIER;
   private int data;
   private boolean isHead = false;
   private boolean isShowOwnerHead = false;
   private String texture;
   private Color color;
   private boolean isBanner = false;
   private GPatterns patterns;
   private boolean isCustomModelMaterial = false;
   private int customModelData;

   public GMaterial(@NotNull EnumMaterial material) {
      Validate.notNull(material);
      this.material = material;
   }

   public GMaterial(@NotNull EnumMaterial material, int data) {
      Validate.notNull(material);
      this.material = material;
      this.data = data;
   }

   public GMaterial(@NotNull EnumMaterial material, @NotNull GColor color) {
      Validate.notNull(material);
      Validate.notNull(color);
      this.material = material;
      this.color = color.getColor();
   }

   public GMaterial(@NotNull EnumMaterial material, @NotNull Color color) {
      Validate.notNull(material);
      Validate.notNull(color);
      this.material = material;
      this.color = color;
   }

   public GMaterial(@NotNull GPatterns patterns) {
      Validate.notNull(patterns);
      this.material = patterns.getBaseColor().getColoredBanner();
      this.isBanner = true;
      this.patterns = patterns;
   }

   public GMaterial(@NotNull String material, int data) {
      Validate.notNull(material);
      this.material = EnumMaterial.getByName(material);
      this.data = data;
   }

   public GMaterial(String combinedMaterial) {
      Validate.notNull(combinedMaterial);
      if (combinedMaterial.contains(":")) {
         if (combinedMaterial.startsWith("head")) {
            this.material = EnumMaterial.PLAYER_HEAD;
            this.data = 3;
            this.isHead = true;
            this.texture = combinedMaterial.substring(5);
            if (this.texture.equals("OWNER_HEAD")) {
               this.isShowOwnerHead = true;
            }
         } else if (combinedMaterial.startsWith("banner")) {
            String bannerData = combinedMaterial.split(":", 2)[1];
            GDyeColor baseColor = GDyeColor.valueOf(bannerData.split(":")[0].toUpperCase());
            int start = bannerData.indexOf("{");
            int end = bannerData.indexOf("}");
            if (start != -1 && end != -1) {
               try {
                  List<GPattern> gPattern = new ArrayList<>();

                  for (String pattern : bannerData.substring(start + 1, end).split(", ")) {
                     gPattern.add(
                        new GPattern(GDyeColor.valueOf(pattern.split(":")[0].toUpperCase()), GPatternType.valueOf(pattern.split(":")[1].toUpperCase()))
                     );
                  }

                  this.material = baseColor.getColoredBanner();
                  this.isBanner = true;
                  this.patterns = new GPatterns(baseColor, gPattern);
               } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                  this.material = EnumMaterial.WHITE_BANNER;
                  e.printStackTrace();
               }
            } else {
               this.material = EnumMaterial.WHITE_BANNER;
            }
         } else if (combinedMaterial.startsWith("custommodeldata")) {
            String[] customModel = combinedMaterial.split(":", 3);
            if (customModel.length >= 3) {
               try {
                  this.material = EnumMaterial.getByName(customModel[1]);
               } catch (NullPointerException ex) {
                  this.material = EnumMaterial.BARRIER;
               }

               try {
                  this.customModelData = Integer.parseInt(customModel[2]);
                  this.isCustomModelMaterial = true;
               } catch (NumberFormatException e) {
                  e.printStackTrace();
               }
            }

            if (customModel.length == 4 && customModel[3] != null && !customModel[3].isEmpty()) {
               try {
                  if (customModel[3].length() >= 6 && customModel[3].length() <= 7) {
                     this.color = new GColor(customModel[3]).getColor();
                  } else {
                     this.data = Integer.parseInt(customModel[3]);
                  }
               } catch (NumberFormatException e) {
                  e.printStackTrace();
               }
            }
         } else {
            try {
               this.material = EnumMaterial.getByName(combinedMaterial.split(":")[0]);
            } catch (NullPointerException ex) {
               this.material = EnumMaterial.BARRIER;
            }

            String subData = combinedMaterial.split(":")[1];
            if (subData.length() >= 6 && subData.length() <= 7) {
               this.color = new GColor(subData).getColor();
            } else {
               this.data = Integer.parseInt(combinedMaterial.split(":")[1]);
            }
         }
      } else {
         try {
            this.material = EnumMaterial.getByName(combinedMaterial);
         } catch (NullPointerException ex) {
            this.material = EnumMaterial.BARRIER;
         }

         this.data = 0;
      }
   }

   @Deprecated
   public GMaterial(String combinedMaterial, List<String> customMaterials) {
      if (combinedMaterial.contains(":")) {
         try {
            this.material = EnumMaterial.getByName(combinedMaterial.split("\\:")[0]);
         } catch (NullPointerException ex) {
            this.material = EnumMaterial.BARRIER;
         }

         this.data = Integer.parseInt(combinedMaterial.split("\\:")[1]);
      } else {
         try {
            this.material = EnumMaterial.getByName(combinedMaterial);
         } catch (NullPointerException ex) {
            this.material = EnumMaterial.BARRIER;
         }

         this.data = 0;
      }

      if (!customMaterials.contains(String.valueOf(this.material)) && this.material == null) {
         this.material = EnumMaterial.BARRIER;
         this.data = 0;
      }
   }

   public EnumMaterial getEnumMaterial() {
      return this.material == null ? EnumMaterial.BARRIER : this.material;
   }

   public int getData() {
      return this.material.getData() != 0 ? this.material.getData() : this.data;
   }

   public boolean isColorableMaterial() {
      return this.color != null && EnumArmorType.isLeatherArmor(this.material);
   }

   public Color getColor() {
      return this.color;
   }

   public boolean isSkullHead() {
      return this.isHead;
   }

   public boolean isOwnerHead() {
      return this.isShowOwnerHead;
   }

   public String getTexture() {
      if (this.isHead) {
         return this.texture == null ? "" : this.texture;
      } else {
         return "";
      }
   }

   public String getFullTextureURL() {
      String minecraftURL = EnumCommonURL.MC_TEXTURE_URL.getUrl();
      return !this.getTexture().startsWith(minecraftURL) ? minecraftURL + this.getTexture() : this.getTexture();
   }

   public boolean isBanner() {
      return this.isBanner;
   }

   public GPatterns getBannerPatterns() {
      return this.patterns;
   }

   public boolean isCustomModelMaterial() {
      return this.isCustomModelMaterial;
   }

   public int getCustomModelData() {
      return this.customModelData;
   }

   public String getCombinedMaterial() {
      if (this.isHead) {
         return "head:" + this.texture;
      } else if (this.isBanner) {
         return "banner:" + this.patterns.getBaseColor().toString() + ":{" + this.patterns.getGPatterns().toString().replace("[", "").replace("]", "") + "}";
      } else {
         return this.isCustomModelMaterial
            ? "custommodeldata:" + this.material.getName() + ":" + this.customModelData
            : this.material.getName() + (this.data > 15 ? ":" + this.data : "") + (this.isColorableMaterial() ? ":" + GColor.getHexFromColor(this.color) : "");
      }
   }

   @Override
   public String toString() {
      return this.getCombinedMaterial();
   }

   public static class GMaterialHead extends GMaterial {
      public GMaterialHead(String texture) {
         super("head:" + texture);
      }
   }
}
