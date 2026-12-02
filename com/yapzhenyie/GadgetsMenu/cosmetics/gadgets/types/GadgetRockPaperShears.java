package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import java.util.UUID;
import org.bukkit.event.HandlerList;

public class GadgetRockPaperShears extends Gadget {
   public GadgetRockPaperShears(UUID uuid) {
      super(uuid, GadgetType.BAT_LAUNCHER);
   }

   @Override
   protected boolean checkRequirements() {
      return true;
   }

   @Override
   public void onClick() {
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
   }
}
