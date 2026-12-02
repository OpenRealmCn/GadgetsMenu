package com.yapzhenyie.GadgetsMenu.utils.cosmetics.morphs;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import de.robingrether.idisguise.iDisguise;
import de.robingrether.idisguise.disguise.CreeperDisguise;
import de.robingrether.idisguise.disguise.MobDisguise;
import de.robingrether.idisguise.disguise.PigDisguise;
import org.bukkit.entity.Player;

public class IDisguise implements GDisguise {
   @Override
   public boolean isDisguised(Player player) {
      return iDisguise.getInstance().getAPI().isDisguised(player);
   }

   @Override
   public GDisguiseType getDisguise(Player player) {
      return GDisguiseType.valueOfIDisguiseType(iDisguise.getInstance().getAPI().getDisguise(player).getType());
   }

   @Override
   public boolean disguise(Player player, GDisguiseType type) {
      if (player == null) {
         return false;
      }

      if (type == null) {
         return false;
      }

      MobDisguise disguise = new MobDisguise(type.getIDisguiseType());
      disguise.setCustomNameVisible(GadgetsMenu.getGadgetsMenuData().showNameForMobDisguise());
      if (GadgetsMenu.getGadgetsMenuData().showNameForMobDisguise()) {
         disguise.setCustomName(player.getDisplayName());
      }

      if (type == GDisguiseType.CREEPER) {
         disguise = new CreeperDisguise(true);
      } else if (type == GDisguiseType.PIG) {
         disguise = new PigDisguise(true, true);
      }

      return iDisguise.getInstance().getAPI().disguise(player, disguise);
   }

   @Override
   public boolean disguiseCreeper(Player player) {
      return false;
   }

   @Override
   public boolean disguiseSheep(Player player) {
      return player != null;
   }

   @Override
   public boolean undisguise(Player player) {
      return player == null ? false : iDisguise.getInstance().getAPI().undisguise(player);
   }
}
