package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Firerings extends Cloak {
   private int step;

   public Firerings(UUID uuid) {
      super(uuid, CloakType.FIRERINGS);
   }

   @Override
   public void onUpdate() {
      this.active(this.getPlayer().getLocation());
   }

   private void active(Location location) {
      for (int i = 0; i < 2; i++) {
         double inc = 0.07853981633974483;
         double toAdd = 0.0;
         if (i == 1) {
            toAdd = 3.5;
         }

         double angle = this.step * inc + toAdd;
         Vector v = new Vector();
         v.setX(Math.cos(angle));
         v.setZ(Math.sin(angle));
         if (i == 0) {
            MathUtil.rotateAroundAxisZ(v, 10.0);
         } else {
            MathUtil.rotateAroundAxisZ(v, 100.0);
         }

         Location loc = location.clone().add(0.0, 1.0, 0.0).add(v);
         if (this.showCloakEffectToEveryone) {
            ParticleEffect.FLAME.display(loc, this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 1);
         } else {
            ParticleEffect.FLAME.display(loc, this.getPlayer(), 0.0F, 1);
         }
      }

      this.step += 3;
   }
}
