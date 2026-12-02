package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Icewings extends Cloak {
   private boolean x = true;
   private boolean o = false;
   private boolean[][] shape = new boolean[][]{
      {this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.x, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.x, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.x, this.x, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.x, this.x, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.x, this.x, this.x, this.x, this.x, this.o, this.o, this.x, this.x, this.x, this.x, this.x, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.x, this.o, this.o, this.x, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.x, this.x, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.o, this.o, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.x, this.o, this.o, this.x, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.x, this.x, this.o, this.o, this.o, this.o, this.x, this.x, this.o, this.o, this.o, this.o, this.o, this.o},
      {this.o, this.o, this.o, this.o, this.o, this.x, this.o, this.o, this.o, this.o, this.o, this.o, this.x, this.o, this.o, this.o, this.o, this.o, this.o}
   };

   public Icewings(UUID uuid) {
      super(uuid, CloakType.ICEWINGS);
   }

   @Override
   public void onUpdate() {
      this.active(this.getPlayer().getLocation());
   }

   private void active(Location location) {
      double space = 0.2;
      double defX = location.getX() - space * this.shape[0].length / 2.0 + space;
      double x = defX;
      double y = location.clone().getY() + 2.8;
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
               double iT = i / 18.0;
               v2.setY(0).multiply(-0.2 - iT);
               location.add(v);
               location.add(v2);

               for (int k = 0; k < 3; k++) {
                  if (this.showCloakEffectToEveryone) {
                     ParticleEffect.REDSTONE.displayColor(location, this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 224, 224, 224);
                  } else {
                     ParticleEffect.REDSTONE.displayColor(location, this.getPlayer(), 224, 224, 224);
                  }
               }

               location.subtract(v2);
               location.subtract(v);
            }

            x += space;
         }

         y -= space;
         x = defX;
      }
   }
}
