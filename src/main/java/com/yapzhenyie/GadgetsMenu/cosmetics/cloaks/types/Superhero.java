package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Superhero extends Cloak {
   boolean x = true;
   private boolean[][] shape = new boolean[][]{
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x}
   };

   public Superhero(UUID uuid) {
      super(uuid, CloakType.SUPERHERO);
   }

   @Override
   public void onUpdate() {
      this.active(this.getPlayer().getLocation(), 20);
      if (this.showCloakEffectToEveryone) {
         ParticleEffect.CLOUD.display(this.getPlayer().getLocation(), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.18F, 0.1F, 0.18F, 5);
      } else {
         ParticleEffect.CLOUD.display(this.getPlayer().getLocation(), this.getPlayer(), 0.18F, 0.1F, 0.18F, 5);
      }
   }

   private void active(Location location, int angleDistance) {
      double space = 0.2;
      double defX = location.getX() - space * this.shape[0].length / 2.0 + space / 2.0;
      double x = defX;
      double defY = location.getY() + 1.3;
      double y = defY;
      double angle = -((location.getYaw() + 180.0F) / 60.0F);
      angle += location.getYaw() < -180.0F ? 3.25 : 2.985;

      for (int i = 0; i < this.shape.length; i++) {
         for (int j = 0; j < this.shape[i].length; j++) {
            if (this.shape[i][j]) {
               Location target = location.clone();
               target.setX(x);
               target.setY(y);
               Vector v = target.toVector().subtract(location.toVector());
               Vector v2 = MathUtil.getBackVector(location);
               v = MathUtil.rotateAroundAxisY(v, angle);
               double iT = (double)i / angleDistance;
               v2.setY(0).multiply(-0.2 - iT);
               Location loc = location.clone();
               loc.add(v);
               loc.add(v2);
               if (this.isMoving()) {
                  loc.setY(defY);
               }

               for (int k = 0; k < 3; k++) {
                  if (this.showCloakEffectToEveryone) {
                     if (this.hideCloakEffectForVanishedPlayer) {
                        ParticleEffect.REDSTONE.displayColor(loc, true, this.getPlayer(), 255, 0, 0);
                     } else {
                        ParticleEffect.REDSTONE.displayColor(loc, 255, 0, 0);
                     }
                  } else {
                     ParticleEffect.REDSTONE.displayColor(loc, this.getPlayer(), 255, 0, 0);
                  }
               }

               loc.subtract(v2);
               loc.subtract(v);
            }

            x += space;
         }

         y -= space;
         x = defX;
      }
   }
}
