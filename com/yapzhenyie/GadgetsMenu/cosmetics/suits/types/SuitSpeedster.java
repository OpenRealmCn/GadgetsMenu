package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.UUID;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class SuitSpeedster extends Suit {
   private boolean activated = false;
   private int tick = 0;

   public SuitSpeedster(UUID uuid) {
      super(uuid, SuitType.SPEEDSTER);
   }

   @Override
   public void onUpdate() {
      if (!this.activated || this.tick > 100) {
         this.tick = 0;
         if (this.getPlayer().hasPotionEffect(PotionEffectType.SPEED)) {
            this.getPlayer().removePotionEffect(PotionEffectType.SPEED);
         }

         this.getPlayer().addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 300, 4));
      }

      ParticleEffect.CLOUD.display(this.getPlayer().getLocation().add(0.0, 0.2, 0.0), 0.2F, 0.2F, 0.2F, 0.0F, 8);
      this.activated = true;
      this.tick++;
   }

   @Override
   public void onClear() {
      if (this.getPlayer().hasPotionEffect(PotionEffectType.SPEED)) {
         this.getPlayer().removePotionEffect(PotionEffectType.SPEED);
      }

      this.activated = false;
      this.tick = 0;
   }
}
