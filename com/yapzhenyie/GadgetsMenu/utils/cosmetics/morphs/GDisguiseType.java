package com.yapzhenyie.GadgetsMenu.utils.cosmetics.morphs;

import me.libraryaddict.disguise.disguisetypes.DisguiseType;

public enum GDisguiseType {
   PIG,
   COW,
   ENDERMAN,
   CHICKEN,
   SPIDER,
   SHEEP,
   SKELETON,
   CREEPER,
   BLAZE,
   ZOMBIE,
   IRON_GOLEM,
   WITCH,
   SNOWMAN,
   GUARDIAN,
   SQUID,
   BAT;

   public DisguiseType getLibDisguiseType() {
      return DisguiseType.valueOf(this.toString());
   }

   public de.robingrether.idisguise.disguise.DisguiseType getIDisguiseType() {
      return de.robingrether.idisguise.disguise.DisguiseType.valueOf(this.toString());
   }

   public static GDisguiseType valueOfLibDisguiseType(DisguiseType type) throws NullPointerException {
      for (GDisguiseType gDisguiseType : values()) {
         if (gDisguiseType.getLibDisguiseType().equals(type)) {
            return gDisguiseType;
         }
      }

      return null;
   }

   public static GDisguiseType valueOfIDisguiseType(de.robingrether.idisguise.disguise.DisguiseType type) throws NullPointerException {
      for (GDisguiseType gDisguiseType : values()) {
         if (gDisguiseType.getIDisguiseType().equals(type)) {
            return gDisguiseType;
         }
      }

      return null;
   }
}
