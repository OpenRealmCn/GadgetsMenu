package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import org.bukkit.entity.Skeleton.SkeletonType;

public enum GSkeletonType {
   NORMAL("Normal"),
   WITHER("Wither"),
   STRAY("Stray");

   private String name;

   GSkeletonType(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public SkeletonType toSkeletonType() {
      return SkeletonType.valueOf(this.name.toUpperCase());
   }
}
