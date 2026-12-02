package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import java.util.UUID;
import org.bukkit.entity.Fireball;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.hanging.HangingBreakEvent.RemoveCause;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;

public class MorphBlaze extends Morph {
   private Fireball fireball;
   private boolean activated = false;

   public MorphBlaze(UUID uuid) {
      super(uuid, MorphType.BLAZE);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.MORPH_SKILL_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{MORPH}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void onClick() {
      this.activated = true;
      final Fireball fireball = (Fireball)this.getPlayer().launchProjectile(Fireball.class);
      fireball.setIsIncendiary(false);
      fireball.setYield(0.0F);
      fireball.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      this.fireball = fireball;
      (new BukkitRunnable() {
         int time = 0;

         public void run() {
            this.time++;
            if (fireball.isDead() || this.time >= 100) {
               MorphBlaze.this.clearAll();
               this.cancel();
            }
         }
      }).runTaskTimer(GadgetsMenu.getInstance(), 0L, 1L);
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      if (this.fireball != null && this.fireball.isValid()) {
         SoundEffect.ENTITY_DRAGON_FIREBALL_EXPLODE.playSound(this.fireball.getLocation());
         this.fireball.remove();
      }

      this.fireball = null;
      this.activated = false;
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onItemFrameBreak(HangingBreakEvent event) {
      if (this.fireball != null) {
         if (event.getCause() == RemoveCause.ENTITY && this.fireball.getWorld() == event.getEntity().getWorld()) {
            if (this.fireball.getLocation().distance(event.getEntity().getLocation()) > 15.0) {
               return;
            }

            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onVehicleDestroy(VehicleDestroyEvent event) {
      if (this.fireball != null) {
         if (this.fireball.getWorld() != event.getVehicle().getWorld() || !(this.fireball.getLocation().distance(event.getVehicle().getLocation()) > 10.0)) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onFireballHit(ProjectileHitEvent event) {
      if (this.fireball != null) {
         if (event.getEntity() instanceof Fireball) {
            if (this.fireball.getWorld() == event.getEntity().getWorld()) {
               if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
                  SoundEffect.ENTITY_DRAGON_FIREBALL_EXPLODE.playSound(this.fireball.getLocation());
               }
            }
         }
      }
   }
}
