package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.entity.EntityType;

public enum VersionEntityType {
   MOOSHROOM("MUSHROOM_COW", "mooshroom", ServerVersion.v1_20_R4),
   ZOMBIFIED_PIGLIN("PIG_ZOMBIE", "zombified_piglin", ServerVersion.v1_16_R1);

   private final String legacyValue;
   private final String newValue;
   private final ServerVersion version;

   VersionEntityType(String legacyValue, String newValue, ServerVersion version) {
      this.legacyValue = legacyValue;
      this.newValue = newValue;
      this.version = version;
   }

   public EntityType getValue() {
      return VersionManager.isServerVersionGreaterEqual(this.version)
         ? (EntityType)Registry.ENTITY_TYPE.get(NamespacedKey.minecraft(this.newValue))
         : EntityType.valueOf(this.legacyValue);
   }
}
