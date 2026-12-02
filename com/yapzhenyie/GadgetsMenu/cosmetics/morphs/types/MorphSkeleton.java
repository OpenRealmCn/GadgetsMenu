package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import java.util.UUID;
import org.bukkit.entity.Arrow;
import org.bukkit.event.HandlerList;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class MorphSkeleton extends Morph {
   public MorphSkeleton(UUID uuid) {
      super(uuid, MorphType.SKELETON);
   }

   @Override
   public void onClick() {
      final Arrow arrow = (Arrow)this.getPlayer()
         .launchProjectile(Arrow.class, this.getPlayer().getLocation().getDirection().multiply(1.25).add(new Vector(0.0, 0.1, 0.0)));
      arrow.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      (new BukkitRunnable() {
         int step = 0;

         public void run() {
            this.step++;
            if (arrow.isOnGround() || arrow == null || this.step >= 40) {
               arrow.remove();
               this.cancel();
            }
         }
      }).runTaskTimer(GadgetsMenu.getInstance(), 1L, 5L);
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      HandlerList.unregisterAll(this);
   }
}
