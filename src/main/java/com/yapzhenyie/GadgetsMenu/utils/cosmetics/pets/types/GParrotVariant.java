package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import org.bukkit.entity.Parrot.Variant;

public enum GParrotVariant {
   BLUE("Blue"),
   CYAN("Cyan"),
   GRAY("Gray"),
   GREEN("Green"),
   RED("Red");

   private String name;

   GParrotVariant(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public Variant toParrotVariant() {
      return Variant.valueOf(this.name.toUpperCase());
   }
}
