package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import org.bukkit.entity.Horse.Variant;

public enum GHorseVariant {
   DONKEY("Donkey"),
   HORSE("Horse"),
   LLAMA("Llama"),
   MULE("Mule"),
   SKELETON_HORSE("Skeleton Horse"),
   UNDEAD_HORSE("Undead Horse");

   private String name;

   GHorseVariant(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public Variant toHorseVariant() {
      return Variant.valueOf(this.name.replace(" ", "_").toUpperCase());
   }
}
