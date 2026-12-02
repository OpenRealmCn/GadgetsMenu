package com.yapzhenyie.GadgetsMenu.utils;

import java.util.Arrays;
import org.bukkit.Material;

public enum EnumArmorType {
   HELMET("Helmet"),
   CHESTPLATE("Chestplate"),
   LEGGINGS("Leggings"),
   BOOTS("Boots");

   private String type;
   private static final EnumMaterial[] ARMOR_LIST = new EnumMaterial[]{
      EnumMaterial.LEATHER_HELMET,
      EnumMaterial.LEATHER_CHESTPLATE,
      EnumMaterial.LEATHER_LEGGINGS,
      EnumMaterial.LEATHER_BOOTS,
      EnumMaterial.IRON_HELMET,
      EnumMaterial.IRON_CHESTPLATE,
      EnumMaterial.IRON_LEGGINGS,
      EnumMaterial.IRON_BOOTS,
      EnumMaterial.GOLDEN_HELMET,
      EnumMaterial.GOLDEN_CHESTPLATE,
      EnumMaterial.GOLDEN_LEGGINGS,
      EnumMaterial.GOLDEN_BOOTS,
      EnumMaterial.DIAMOND_HELMET,
      EnumMaterial.DIAMOND_CHESTPLATE,
      EnumMaterial.DIAMOND_LEGGINGS,
      EnumMaterial.DIAMOND_BOOTS,
      EnumMaterial.CHAINMAIL_HELMET,
      EnumMaterial.CHAINMAIL_CHESTPLATE,
      EnumMaterial.CHAINMAIL_LEGGINGS,
      EnumMaterial.CHAINMAIL_BOOTS,
      EnumMaterial.CHAINMAIL_HELMET,
      EnumMaterial.CHAINMAIL_CHESTPLATE,
      EnumMaterial.CHAINMAIL_LEGGINGS,
      EnumMaterial.CHAINMAIL_BOOTS
   };
   private static final String[] ARMOR_STRING_LIST = new String[]{"helmet", "chestplate", "leggings", "boots"};

   EnumArmorType(String type) {
      this.type = type;
   }

   public String getType() {
      return this.type;
   }

   public static boolean isLeatherArmor(EnumMaterial type) {
      return type == EnumMaterial.LEATHER_HELMET
         || type == EnumMaterial.LEATHER_CHESTPLATE
         || type == EnumMaterial.LEATHER_LEGGINGS
         || type == EnumMaterial.LEATHER_BOOTS;
   }

   public static boolean isType(EnumArmorType armorType, Material material) {
      String materialStr = material.toString().toLowerCase();
      switch (armorType) {
         case HELMET:
            if (materialStr.endsWith(ARMOR_STRING_LIST[0])) {
               return true;
            }
            break;
         case CHESTPLATE:
            if (materialStr.endsWith(ARMOR_STRING_LIST[1])) {
               return true;
            }
            break;
         case LEGGINGS:
            if (materialStr.endsWith(ARMOR_STRING_LIST[2])) {
               return true;
            }
            break;
         case BOOTS:
            if (materialStr.endsWith(ARMOR_STRING_LIST[3])) {
               return true;
            }
      }

      return false;
   }

   public static boolean isArmor(Material material) {
      return material != null && Arrays.stream(ARMOR_STRING_LIST).anyMatch(entry -> material.toString().toLowerCase().endsWith(entry));
   }

   public static boolean isElytra(Material material) {
      return material != null && material.toString().toLowerCase().equals(EnumMaterial.ELYTRA.getType().toString().toLowerCase());
   }
}
