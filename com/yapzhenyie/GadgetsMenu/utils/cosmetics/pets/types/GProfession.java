package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types;

import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.entity.Villager.Profession;

public enum GProfession {
   BLACKSMITH("Blacksmith", "ARMORER"),
   BUTCHER("Butcher", "BUTCHER"),
   FARMER("Farmer", "FARMER"),
   HUSK("Husk", ""),
   LIBRARIAN("Librarian", "LIBRARIAN"),
   NITWIT("Nitwit", "NITWIT"),
   NORMAL("Normal", "NONE"),
   PRIEST("Priest", "SHEPHERD");

   private String name;
   private String v1_14Name;

   GProfession(String name, String v1_14Name) {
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

   public Profession toProfession() {
      return Profession.valueOf(VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) ? this.v1_14Name.toUpperCase() : this.name.toUpperCase());
   }
}
