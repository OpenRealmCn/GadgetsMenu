package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.morphs.GDisguiseType;
import java.util.UUID;
import org.bukkit.event.HandlerList;

public class SuitVampire extends Suit {
   private boolean morphed = false;

   public SuitVampire(UUID uuid) {
      super(uuid, SuitType.VAMPIRE);
   }

   @Override
   public void onUpdate() {
      if (GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled() || GadgetsMenu.getGadgetsMenuData().isIDisguiseEnabled()) {
         if (this.getPlayer().isFlying() && !this.morphed) {
            if (GadgetsMenu.getPlayerManager(this.getPlayer()).getSelectedMorph() != null) {
               GadgetsMenu.getPlayerManager(this.getPlayer()).unequipMorph();
            }

            ParticleEffect.SMOKE_NORMAL.display(this.getPlayer().getLocation(), 0.5F, 0.5F, 0.5F, 12);
            GadgetsMenu.getGDisguise().disguise(this.getPlayer(), GDisguiseType.BAT);
            this.morphed = true;
         } else if (!this.getPlayer().isFlying() && this.morphed) {
            GadgetsMenu.getGDisguise().undisguise(this.getPlayer());
            this.morphed = false;
         }
      }
   }

   @Override
   public void onClear() {
      this.morphed = false;
      if ((GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled() || GadgetsMenu.getGadgetsMenuData().isIDisguiseEnabled())
         && GadgetsMenu.getGDisguise().isDisguised(this.getPlayer())
         && GadgetsMenu.getGDisguise().getDisguise(this.getPlayer()).equals(GDisguiseType.BAT)) {
         GadgetsMenu.getGDisguise().undisguise(this.getPlayer());
      }

      HandlerList.unregisterAll(this);
   }
}
