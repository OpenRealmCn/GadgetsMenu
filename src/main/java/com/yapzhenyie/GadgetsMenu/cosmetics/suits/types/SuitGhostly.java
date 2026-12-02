package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import java.util.UUID;
import org.bukkit.event.HandlerList;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class SuitGhostly extends Suit {
   private boolean activated = false;

   public SuitGhostly(UUID uuid) {
      super(uuid, SuitType.GHOSTLY);
   }

   @Override
   public void onUpdate() {
      if (this.getPlayer().hasPotionEffect(PotionEffectType.INVISIBILITY) && !this.activated) {
         this.getPlayer().removePotionEffect(PotionEffectType.INVISIBILITY);
      }

      if (!this.getPlayer().hasPotionEffect(PotionEffectType.INVISIBILITY)) {
         this.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1));
      }

      this.activated = true;
   }

   @Override
   public void onClear() {
      if (this.getPlayer().hasPotionEffect(PotionEffectType.INVISIBILITY)) {
         this.getPlayer().removePotionEffect(PotionEffectType.INVISIBILITY);
      }

      this.activated = false;
      HandlerList.unregisterAll(this);
   }
}
