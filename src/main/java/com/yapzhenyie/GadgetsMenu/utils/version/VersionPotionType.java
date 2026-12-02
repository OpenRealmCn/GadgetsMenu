package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.potion.PotionType;

public enum VersionPotionType {
   WATER("WATER", "water"),
   MUNDANE("MUNDANE", "mundane"),
   THICK("THICK", "thick"),
   AWKWARD("AWKWARD", "awkward"),
   NIGHT_VISION("NIGHT_VISION", "night_vision"),
   LONG_NIGHT_VISION("NIGHT_VISION", "long_night_vision"),
   INVISIBILITY("INVISIBILITY", "invisibility"),
   LONG_INVISIBILITY("INVISIBILITY", "long_invisibility"),
   LEAPING("JUMP", "leaping"),
   LONG_LEAPING("JUMP", "long_leaping"),
   STRONG_LEAPING("JUMP", "strong_leaping"),
   FIRE_RESISTANCE("FIRE_RESISTANCE", "fire_resistance"),
   LONG_FIRE_RESISTANCE("FIRE_RESISTANCE", "long_fire_resistance"),
   SWIFTNESS("SPEED", "swiftness"),
   LONG_SWIFTNESS("SPEED", "long_swiftness"),
   STRONG_SWIFTNESS("SPEED", "strong_swiftness"),
   SLOWNESS("SLOWNESS", "slowness"),
   LONG_SLOWNESS("SLOWNESS", "long_slowness"),
   STRONG_SLOWNESS("SLOWNESS", "strong_slowness"),
   WATER_BREATHING("WATER_BREATHING", "water_breathing"),
   LONG_WATER_BREATHING("WATER_BREATHING", "long_water_breathing"),
   HEALING("INSTANT_HEAL", "healing"),
   STRONG_HEALING("INSTANT_HEAL", "strong_healing"),
   HARMING("INSTANT_DAMAGE", "harming"),
   STRONG_HARMING("INSTANT_DAMAGE", "strong_harming"),
   POISON("POISON", "poison"),
   LONG_POISON("POISON", "long_poison"),
   STRONG_POISON("POISON", "strong_poison"),
   REGENERATION("REGEN", "regeneration"),
   LONG_REGENERATION("REGEN", "long_regeneration"),
   STRONG_REGENERATION("REGEN", "strong_regeneration"),
   STRENGTH("STRENGTH", "strength"),
   LONG_STRENGTH("STRENGTH", "long_strength"),
   STRONG_STRENGTH("STRENGTH", "strong_strength"),
   WEAKNESS("WEAKNESS", "weakness"),
   LONG_WEAKNESS("WEAKNESS", "long_weakness"),
   LUCK("LUCK", "luck"),
   TURTLE_MASTER("TURTLE_MASTER", "turtle_master"),
   LONG_TURTLE_MASTER("TURTLE_MASTER", "long_turtle_master"),
   STRONG_TURTLE_MASTER("TURTLE_MASTER", "strong_turtle_master"),
   SLOW_FALLING("SLOW_FALLING", "slow_falling"),
   LONG_SLOW_FALLING("SLOW_FALLING", "long_slow_falling");

   private final String legacyValue;
   private final String newValue;

   VersionPotionType(String legacyValue, String newValue) {
      this.legacyValue = legacyValue;
      this.newValue = newValue;
   }

   public PotionType getValue() {
      return VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)
         ? (PotionType)Registry.POTION.get(NamespacedKey.minecraft(this.newValue))
         : PotionType.valueOf(this.legacyValue);
   }

   public static VersionPotionType valueOfLegacyValue(String value) {
      for (VersionPotionType type : values()) {
         if (type.legacyValue.equals(value)) {
            return type;
         }
      }

      return WATER;
   }
}
