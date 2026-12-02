package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Scanner extends Cloak {
   private double radius = 0.6;
   private double particles = 25.0;
   private int step = 0;
   private float stepY = 0.0F;
   private double locY;

   public Scanner(UUID uuid) {
      super(uuid, CloakType.SCANNER);
   }

   @Override
   public void onUpdate() {
      this.active(this.getPlayer().getLocation());
   }

   private void active(Location location) {
      if (this.step > 16) {
         this.locY = 0.0;
         this.step = 0;
      }

      for (int i2 = 0; i2 < 9; i2++) {
         double inc = (Math.PI / 5) / this.particles;
         double angle = this.step * inc + this.stepY + 3.5 * i2 - 0.2;
         Vector v = new Vector();
         v.setX(Math.cos(angle) * this.radius);
         v.setZ(Math.sin(angle) * this.radius);
         if (this.showCloakEffectToEveryone) {
            this.getType()
               .getEffect()
               .display(location.clone().add(v).add(0.0, this.locY, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 1);
         } else {
            this.getType().getEffect().display(location.clone().add(v).add(0.0, this.locY, 0.0), this.getPlayer(), 0.0F, 1);
         }
      }

      if (this.stepY < 6.0F) {
         this.stepY = (float)(this.stepY + 0.045);
      } else {
         this.stepY = 0.0F;
      }

      if (this.step <= 8) {
         this.locY += 0.25;
      } else {
         this.locY -= 0.25;
      }

      this.step++;
   }
}
