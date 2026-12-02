package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Shaman extends Cloak {
   private double i = 0.0;

   public Shaman(UUID uuid) {
      super(uuid, CloakType.SHAMAN);
   }

   @Override
   public void onUpdate() {
      this.active(this.getPlayer().getLocation());
   }

   private void active(Location location) {
      double inc1 = 0.07853981633974483;
      double inc2 = 0.07853981633974483;
      double angle1 = this.i * inc1;
      double angle2 = this.i * inc2 + 3.0;
      Vector v1 = new Vector();
      Vector v2 = new Vector();
      v1.setX(Math.cos(angle1) * 0.6);
      v1.setZ(Math.sin(angle1) * 0.6);
      v2.setX(Math.cos(angle2) * 0.6);
      v2.setZ(Math.sin(angle2) * 0.6);
      if (this.showCloakEffectToEveryone) {
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v1).add(0.0, 2.0, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 1);
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v2).add(0.0, 2.0, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 1);
      } else {
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v1).add(0.0, 2.0, 0.0), this.getPlayer(), 0.0F, 1);
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v2).add(0.0, 2.0, 0.0), this.getPlayer(), 0.0F, 1);
      }

      double inc3 = 0.07853981633974483;
      double inc4 = 0.07853981633974483;
      double angle3 = this.i * inc3 + 3.0;
      double angle4 = this.i * inc4 + 6.0;
      Vector v3 = new Vector();
      Vector v4 = new Vector();
      v3.setX(Math.cos(angle3) * 0.4);
      v3.setZ(Math.sin(angle3) * 0.4);
      v4.setX(Math.cos(angle4) * 0.4);
      v4.setZ(Math.sin(angle4) * 0.4);
      if (this.showCloakEffectToEveryone) {
         if (this.hideCloakEffectForVanishedPlayer) {
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v3).add(0.0, 1.25, 0.0), true, this.getPlayer(), 0.0F, 1);
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v4).add(0.0, 1.25, 0.0), true, this.getPlayer(), 0.0F, 1);
         } else {
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v3).add(0.0, 1.25, 0.0), 0.0F, 1);
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v4).add(0.0, 1.25, 0.0), 0.0F, 1);
         }
      } else {
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v3).add(0.0, 1.25, 0.0), this.getPlayer(), 0.0F, 1);
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v4).add(0.0, 1.25, 0.0), this.getPlayer(), 0.0F, 1);
      }

      double inc5 = 0.07853981633974483;
      double inc6 = 0.07853981633974483;
      double angle5 = this.i * inc5;
      double angle6 = this.i * inc6 + 3.0;
      Vector v5 = new Vector();
      Vector v6 = new Vector();
      v5.setX(Math.cos(angle5) * 0.25);
      v5.setZ(Math.sin(angle5) * 0.25);
      v6.setX(Math.cos(angle6) * 0.25);
      v6.setZ(Math.sin(angle6) * 0.25);
      if (this.showCloakEffectToEveryone) {
         if (this.hideCloakEffectForVanishedPlayer) {
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v5).add(0.0, 0.65, 0.0), true, this.getPlayer(), 0.0F, 1);
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v6).add(0.0, 0.65, 0.0), true, this.getPlayer(), 0.0F, 1);
         } else {
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v5).add(0.0, 0.65, 0.0), 0.0F, 1);
            ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v6).add(0.0, 0.65, 0.0), 0.0F, 1);
         }
      } else {
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v5).add(0.0, 0.65, 0.0), this.getPlayer(), 0.0F, 1);
         ParticleEffect.FIREWORKS_SPARK.display(location.clone().add(v6).add(0.0, 0.65, 0.0), this.getPlayer(), 0.0F, 1);
      }

      this.i += 4.0;
   }
}
