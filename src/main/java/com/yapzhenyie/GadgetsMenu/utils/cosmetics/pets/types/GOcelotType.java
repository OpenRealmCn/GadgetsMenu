package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import org.bukkit.entity.Ocelot.Type;

public enum GOcelotType {
   WILD_OCELOT("WILD_OCELOT", "WILD_OCELOT"),
   BLACK_CAT("BLACK_CAT", "BLACK"),
   RED_CAT("RED_CAT", "RED"),
   SIAMESE_CAT("SIAMESE_CAT", "SIAMESE");

   private String name;
   private String v1_14Name;

   GOcelotType(String name, String v1_14Name) {
      this.name = name;
      this.v1_14Name = v1_14Name;
   }

   public String getName() {
      return this.name;
   }

   public String getV1_14Name() {
      return this.v1_14Name;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public Type getDepracatedType() {
      return Type.valueOf(this.name);
   }

   public org.bukkit.entity.Cat.Type getType() {
      return org.bukkit.entity.Cat.Type.valueOf(this.v1_14Name);
   }
}
