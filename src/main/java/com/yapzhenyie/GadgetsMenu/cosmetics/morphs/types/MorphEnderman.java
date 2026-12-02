package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.event.HandlerList;

public class MorphEnderman extends Morph {
   private int maxRadius = 8;

   public MorphEnderman(UUID uuid) {
      super(uuid, MorphType.ENDERMAN);
   }

   @Override
   public void onClick() {
      Location location = this.getPlayer().getLocation().clone();
      location.setX(this.getPlayer().getLocation().getX() + Math.random() * this.maxRadius * 2.0 - this.maxRadius);
      location.setZ(this.getPlayer().getLocation().getZ() + Math.random() * this.maxRadius * 2.0 - this.maxRadius);
      location.setY(this.getPlayer().getLocation().getWorld().getHighestBlockAt(location.getBlockX(), location.getBlockZ()).getY());
      this.getPlayer().teleport(location);
      SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(this.getPlayer().getLocation());
      ParticleEffect.FLAME.display(this.getPlayer().getLocation().add(0.0, 1.5, 0.0), 0.5F, 0.5F, 0.5F, 0.0F, 8);
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      HandlerList.unregisterAll(this);
   }
}
