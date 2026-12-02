package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.List;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

public class MorphGuardian extends Morph {
   int i = 0;
   double i2 = 0.0;

   public MorphGuardian(UUID uuid) {
      super(uuid, MorphType.GUARDIAN);
   }

   @Override
   public void onClick() {
      Location loc = this.getPlayer().getLocation().clone().add(0.0, 0.6, 0.0);
      Location blockloc = loc.clone().add(loc.getDirection().multiply(100));
      this.shootLaser(loc, blockloc, 80, this.getPlayer());
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
   }

   private void shootLaser(Location start, Location end, int amount, Player player) {
      double dist = Math.abs(end.distance(start));
      List<LivingEntity> entities = start.getWorld().getLivingEntities();

      for (int i = -1; i < amount; i++) {
         double delta = i / 10.0 / dist;
         double x = (1.0 - delta) * start.getX() + delta * (end.getX() + 0.5);
         double y = (1.0 - delta) * start.getY() + delta * (end.getY() + 0.5);
         double z = (1.0 - delta) * start.getZ() + delta * (end.getZ() + 0.5);
         Location l = new Location(start.getWorld(), x, y, z);
         ParticleEffect.REDSTONE.displayColor(l, 255, 0, 0);
         if (i > 5) {
            Block block = start.getWorld().getBlockAt(l);
            if (block.getType().isSolid()) {
               if (!block.getType().toString().contains("GLASS")) {
                  break;
               }
               continue;
            }
         }

         for (LivingEntity entity : entities) {
            if (entity != player && l.distance(entity.getEyeLocation()) < 1.0) {
               entity.damage(0.01, player);
            }
         }
      }
   }
}
