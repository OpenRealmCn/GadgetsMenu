package com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.ArrayList;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.util.Vector;

public class Mystical extends Cloak {
   boolean x = true;
   int i = 0;
   private boolean[][] shape = new boolean[][]{
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x},
      {this.x, this.x, this.x, this.x, this.x}
   };

   public Mystical(UUID uuid) {
      super(uuid, CloakType.MYSTICAL);
   }

   @Override
   public void onUpdate() {
      this.active(this.getPlayer().getLocation());
      if (this.i == 0 || this.i == 10 || this.i == 20 || this.i == 29) {
         this.active2(this.getPlayer().getLocation(), 20);
      }
   }

   public void active(Location location) {
      ArrayList<Location> locs = getCircle(location.clone().add(0.0, 0.5, 0.0), 1.2, 30);
      ArrayList<Location> locs2 = getCircleReverse(location.clone().add(0.0, 0.5, 0.0), 1.2, 30);
      if (this.showCloakEffectToEveryone) {
         if (this.i <= 6) {
            ParticleEffect.SPELL_WITCH.display(locs.get(this.i), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH.display(locs2.get(this.i + 1), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 0.8, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i + 3).clone().add(0.0, 0.8, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         } else if (this.i >= 7 && this.i <= 12) {
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 0.8, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 0.8, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 1.3, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 1.3, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         } else if (this.i >= 13 && this.i <= 18) {
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 1.0, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 1.0, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 0.5, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 0.5, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         } else if (this.i >= 19 && this.i <= 24) {
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 0.5, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 0.5, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH.display(locs.get(this.i), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH.display(locs2.get(this.i), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         } else if (this.i >= 25 && this.i < 30) {
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 1.3, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 1.3, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs.get(this.i).clone().add(0.0, 0.5, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
            ParticleEffect.SPELL_WITCH
               .display(locs2.get(this.i).clone().add(0.0, 0.5, 0.0), this.hideCloakEffectForVanishedPlayer, this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         }
      } else if (this.i <= 6) {
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i + 1), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 0.8, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i + 3).clone().add(0.0, 0.8, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      } else if (this.i >= 7 && this.i <= 12) {
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 0.8, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 0.8, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 1.3, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 1.3, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      } else if (this.i >= 13 && this.i <= 18) {
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 1.0, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 1.0, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 0.5, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 0.5, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      } else if (this.i >= 19 && this.i <= 24) {
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 0.5, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 0.5, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      } else if (this.i >= 25 && this.i < 30) {
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 1.3, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 1.3, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs.get(this.i).clone().add(0.0, 0.5, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
         ParticleEffect.SPELL_WITCH.display(locs2.get(this.i).clone().add(0.0, 0.5, 0.0), this.getPlayer(), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      }

      this.i++;
      if (this.i >= 30) {
         this.i = 0;
      }
   }

   private void active2(Location location, int angleDistance) {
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
                        ParticleEffect.ENCHANTMENT_TABLE.display(loc, true, this.getPlayer());
                     } else {
                        ParticleEffect.ENCHANTMENT_TABLE.display(loc);
                     }
                  } else {
                     ParticleEffect.ENCHANTMENT_TABLE.display(loc, this.getPlayer());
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

   public static ArrayList<Location> getCircle(Location center, double radius, int amount) {
      World world = center.getWorld();
      double increment = (Math.PI * 2) / amount;
      ArrayList<Location> locations = new ArrayList<>();

      for (int i = 0; i < amount; i++) {
         double angle = i * increment;
         double x = center.getX() + radius * Math.cos(angle);
         double z = center.getZ() + radius * Math.sin(angle);
         locations.add(new Location(world, x, center.getY(), z));
      }

      return locations;
   }

   public static ArrayList<Location> getCircleReverse(Location center, double radius, int amount) {
      World world = center.getWorld();
      double increment = (Math.PI * 2) / amount;
      ArrayList<Location> locations = new ArrayList<>();

      for (int i = amount; i >= 0; i--) {
         double angle = i * increment;
         double x = center.getX() + radius * Math.cos(angle);
         double z = center.getZ() + radius * Math.sin(angle);
         locations.add(new Location(world, x, center.getY(), z));
      }

      return locations;
   }
}
