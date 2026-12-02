package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.enchantments.Enchantment;

public enum VersionEnchantment {
   UNBREAKING("DURABILITY", "unbreaking");

   private final String legacyValue;
   private final String newValue;

   VersionEnchantment(String legacyValue, String newValue) {
      this.legacyValue = legacyValue;
      this.newValue = newValue;
   }

   public Enchantment getValue() {
      return VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)
         ? (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft(this.newValue))
         : Enchantment.getByName(this.legacyValue);
   }
}
