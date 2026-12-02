package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionPotionEffectType;
import java.util.UUID;
import org.bukkit.potion.PotionEffect;

public class SuitFrog extends Suit {
   private boolean activated = false;
   private int tick = 0;

   public SuitFrog(UUID uuid) {
      super(uuid, SuitType.FROG);
   }

   @Override
   public void onUpdate() {
      if (!this.activated || this.tick > 100) {
         this.tick = 0;
         if (this.getPlayer().hasPotionEffect(VersionPotionEffectType.JUMP_BOOST.getValue())) {
            this.getPlayer().removePotionEffect(VersionPotionEffectType.JUMP_BOOST.getValue());
         }

         this.getPlayer().addPotionEffect(new PotionEffect(VersionPotionEffectType.JUMP_BOOST.getValue(), 300, 5));
      }

      if (!GadgetsMenu.getPlayerManager(this.getPlayer()).isFallDamageDisabled()) {
         GadgetsMenu.getPlayerManager(this.getPlayer()).disableFallDamage();
      }

      this.activated = true;
      this.tick++;
   }

   @Override
   public void onClear() {
      this.activated = false;
      this.tick = 0;
      if (this.getPlayer().hasPotionEffect(VersionPotionEffectType.JUMP_BOOST.getValue())) {
         this.getPlayer().removePotionEffect(VersionPotionEffectType.JUMP_BOOST.getValue());
      }

      GadgetsMenu.getPlayerManager(this.getPlayer()).enableFallDamage();
   }
}
