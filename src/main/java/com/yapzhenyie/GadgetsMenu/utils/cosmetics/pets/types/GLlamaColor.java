package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import org.bukkit.entity.Llama.Color;

public enum GLlamaColor {
   BROWN("Brown"),
   CREAMY("Creamy"),
   GRAY("Gray"),
   WHITE("White");

   private String name;

   GLlamaColor(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public Color toLlamaColor() {
      return Color.valueOf(this.name.toUpperCase());
   }
}
