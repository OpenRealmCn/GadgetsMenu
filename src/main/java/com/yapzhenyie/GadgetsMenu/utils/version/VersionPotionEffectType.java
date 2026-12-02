package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.potion.PotionEffectType;

public enum VersionPotionEffectType {
   JUMP_BOOST(8, "JUMP", "jump_boost");

   private final int id;
   private final String legacyValue;
   private final String newValue;

   VersionPotionEffectType(int id, String legacyValue, String newValue) {
      this.id = id;
      this.legacyValue = legacyValue;
      this.newValue = newValue;
   }

   public PotionEffectType getValue() {
      return VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)
         ? (PotionEffectType)Registry.EFFECT.get(NamespacedKey.minecraft(this.newValue))
         : PotionEffectType.getById(this.id);
   }
}
