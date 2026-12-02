package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.EntityUtils;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class GadgetRailgun extends Gadget {
   private static final int MAX_RANGE = 64;
   private static final int CHARGE_TICKS = 22;
   private static final double BEAM_STEP = 0.5;
   private static final double RAIL_OFFSET = 0.22;
   private static final double STRAND_RADIUS = 0.32;
   private static final double SHOCKWAVE_RADIUS = 2.2;
   private static final int TRAIL_STEPS = 18;
   private boolean activated = false;
   private BukkitRunnable chargeTask;
   private BukkitRunnable trailTask;

   public GadgetRailgun(UUID uuid) {
      super(uuid, GadgetType.RAIL_GUN);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.GADGET_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{GADGET}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         return true;
      }
   }

   @Override
   void onClick() {
      this.activated = true;
      this.charge();
   }

   @Override
   void onUpdate() {
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      this.activated = false;
      this.cancelTask(this.chargeTask);
      this.cancelTask(this.trailTask);
      this.chargeTask = null;
      this.trailTask = null;
   }

   private void cancelTask(BukkitRunnable task) {
      if (task != null) {
         try {
            task.cancel();
         } catch (IllegalStateException var3) {
         }
      }
   }

   private void charge() {
      this.chargeTask = new BukkitRunnable() {
         private int tick = 0;

         public void run() {
            Player player = GadgetRailgun.this.getPlayer();
            if (player == null || !player.isOnline()) {
               this.cancel();
               GadgetRailgun.this.activated = false;
            } else if (this.tick >= 22) {
               this.cancel();
               GadgetRailgun.this.fire();
            } else {
               GadgetRailgun.this.displayCharge(player, this.tick / 22.0, this.tick);
               this.tick++;
            }
         }
      };
      this.chargeTask.runTaskTimer(GadgetsMenu.getInstance(), 0L, 1L);
   }

   private void displayCharge(Player player, double progress, int tick) {
      Vector direction = player.getEyeLocation().getDirection().normalize();
      Vector right = this.getRight(direction);
      Vector up = right.clone().crossProduct(direction).normalize();
      Location muzzle = this.getMuzzle(player, direction, right);

      for (double along = 0.0; along <= 1.0; along += 0.2) {
         Location point = muzzle.clone().add(direction.clone().multiply(along));
         ParticleEffect.REDSTONE.displayColor(point.clone().add(right.clone().multiply(0.22)), 90, 190, 255);
         ParticleEffect.REDSTONE.displayColor(point.clone().subtract(right.clone().multiply(0.22)), 90, 190, 255);
      }

      if (GadgetsMenu.random().nextDouble() < 0.3 + progress * 0.55) {
         Location arc = muzzle.clone().add(direction.clone().multiply(GadgetsMenu.random().nextDouble()));
         this.spark(arc, 2);
      }

      double radius = 0.15 + 1.35 * (1.0 - progress);

      for (int i = 0; i < 3; i++) {
         double angle = (Math.PI * 2.0 / 3.0) * i + tick * 0.45;
         Vector offset = right.clone().multiply(Math.cos(angle) * radius).add(up.clone().multiply(Math.sin(angle) * radius));
         ParticleEffect.CRIT_MAGIC.display(muzzle.clone().add(offset), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      }

      this.beamCore(muzzle, 0.04F, 1 + (int)(progress * 3.0));
      if (tick == 0) {
         if (SoundEffect.BLOCK_BEACON_ACTIVATE.isVersionSupported()) {
            SoundEffect.BLOCK_BEACON_ACTIVATE.playSound(muzzle, 0.7F, 1.9F);
         } else {
            SoundEffect.ENTITY_FIREWORK_ROCKET_LAUNCH.playSound(muzzle, 0.7F, 1.9F);
         }
      }

      if (tick % 3 == 0) {
         SoundEffect.BLOCK_NOTE_BLOCK_BASS.playSound(muzzle, 0.6F, this.clampPitch(0.6F + (float)progress * 1.4F));
      }
   }

   private void fire() {
      Player player = this.getPlayer();
      if (player != null && player.isOnline()) {
         Vector direction = player.getEyeLocation().getDirection().normalize();
         Vector right = this.getRight(direction);
         Location muzzle = this.getMuzzle(player, direction, right);
         Location impact = this.trace(muzzle, direction);
         double length = muzzle.distance(impact);
         this.muzzleBlast(muzzle, direction, right);
         this.drawBeam(muzzle, direction, right, length);
         this.shockEntities(player, muzzle, direction, length);
         this.impactBurst(impact, direction, right);
         MathUtil.applyVelocity(player, direction.clone().multiply(-0.55).setY(0.18));
         this.fadeTrail(muzzle, direction, length);
      } else {
         this.activated = false;
      }
   }

   private Location trace(Location muzzle, Vector direction) {
      World world = muzzle.getWorld();
      int minHeight = this.getMinHeight(world);
      int maxHeight = world.getMaxHeight();
      Location point = muzzle.clone();
      Vector step = direction.clone().multiply(0.5);

      for (double travelled = 0.0; travelled < 64.0; travelled += 0.5) {
         point.add(step);
         if (point.getY() < minHeight || point.getY() > maxHeight || !world.isChunkLoaded(point.getBlockX() >> 4, point.getBlockZ() >> 4)) {
            break;
         }

         if (point.getBlock().getType().isSolid()) {
            return point.subtract(step);
         }
      }

      return point;
   }

   private int getMinHeight(World world) {
      try {
         return world.getMinHeight();
      } catch (NoSuchMethodError e) {
         return 0;
      }
   }

   private void muzzleBlast(Location muzzle, Vector direction, Vector right) {
      this.flash(muzzle);
      ParticleEffect.EXPLOSION_LARGE.display(muzzle, 0.0F, 0.0F, 0.0F, 0.0F, 1);
      ParticleEffect.SPELL_INSTANT.display(muzzle, 0.25F, 0.25F, 0.25F, 0.0F, 40);
      ParticleEffect.SMOKE_LARGE.display(muzzle, 0.2F, 0.2F, 0.2F, 0.02F, 12);
      this.spark(muzzle, 25);

      for (double radius = 0.4; radius <= 2.2; radius += 0.6) {
         this.drawRing(muzzle, direction, right, radius, 20, ParticleEffect.CLOUD);
      }

      SoundEffect.ENTITY_GENERIC_EXPLODE.playSound(muzzle, 1.0F, 0.55F);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         SoundEffect.ENTITY_LIGHTNING_BOLT_THUNDER.playSound(muzzle, 0.9F, 1.7F);
      }

      if (SoundEffect.ITEM_TRIDENT_THUNDER.isVersionSupported()) {
         SoundEffect.ITEM_TRIDENT_THUNDER.playSound(muzzle, 0.8F, 1.6F);
      } else {
         SoundEffect.ENTITY_FIREWORK_ROCKET_BLAST.playSound(muzzle, 0.8F, 1.2F);
      }

      if (SoundEffect.ENTITY_WARDEN_SONIC_BOOM.isVersionSupported()) {
         SoundEffect.ENTITY_WARDEN_SONIC_BOOM.playSound(muzzle, 0.7F, 1.4F);
      }
   }

   private void drawBeam(Location muzzle, Vector direction, Vector right, double length) {
      Vector up = right.clone().crossProduct(direction).normalize();
      int index = 0;

      for (double travelled = 0.0; travelled <= length; travelled += 0.5) {
         Location point = muzzle.clone().add(direction.clone().multiply(travelled));
         this.beamCore(point, 0.0F, 1);
         if (index % 2 == 0) {
            double angle = travelled * 1.1;

            for (int strand = 0; strand < 2; strand++) {
               double a = angle + strand * Math.PI;
               Vector offset = right.clone().multiply(Math.cos(a) * 0.32).add(up.clone().multiply(Math.sin(a) * 0.32));
               ParticleEffect.REDSTONE.displayColor(point.clone().add(offset), 110, 205, 255);
            }
         }

         index++;
      }
   }

   private void shockEntities(Player shooter, Location muzzle, Vector direction, double length) {
      List<Entity> pushed = new ArrayList<>();

      for (double travelled = 1.0; travelled <= length; travelled += 2.0) {
         Location point = muzzle.clone().add(direction.clone().multiply(travelled));

         for (Entity entity : EntityUtils.getNearbyEntities(point, 2.2)) {
            if (!entity.equals(shooter) && !entity.hasMetadata("NPC") && !pushed.contains(entity)) {
               pushed.add(entity);
               MathUtil.applyVelocity(entity, direction.clone().multiply(1.2).setY(0.45));
            }
         }
      }
   }

   private void impactBurst(Location impact, Vector direction, Vector right) {
      this.flash(impact);
      ParticleEffect.EXPLOSION_LARGE.display(impact, 0.3F, 0.3F, 0.3F, 0.0F, 3);
      ParticleEffect.SMOKE_LARGE.display(impact, 0.6F, 0.6F, 0.6F, 0.05F, 30);
      this.spark(impact, 30);

      for (double radius = 0.5; radius <= 2.5; radius += 0.5) {
         this.drawRing(impact, direction, right, radius, 24, ParticleEffect.CLOUD);
      }

      SoundEffect.ENTITY_GENERIC_EXPLODE.playSound(impact, 1.0F, 0.8F);
      SoundEffect.BLOCK_ANVIL_LAND.playSound(impact, 0.6F, 1.5F);
   }

   private void fadeTrail(final Location muzzle, final Vector direction, final double length) {
      this.trailTask = new BukkitRunnable() {
         private int step = 0;

         public void run() {
            if (this.step < 18 && GadgetRailgun.this.getPlayer() != null) {
               double spacing = 0.5 * (2.0 + this.step * 0.5);
               float drift = 0.02F * this.step;
               int green = Math.max(0, 205 - this.step * 4);
               int red = Math.max(0, 110 - this.step * 3);

               for (double travelled = 0.0; travelled <= length; travelled += spacing) {
                  Location point = muzzle.clone().add(direction.clone().multiply(travelled));
                  ParticleEffect.REDSTONE.displayColor(point, red, green, 255);
                  if (this.step % 3 == 0) {
                     ParticleEffect.CLOUD.display(point, drift, drift, drift, 0.0F, 1);
                  }
               }

               this.step++;
            } else {
               this.cancel();
               GadgetRailgun.this.activated = false;
            }
         }
      };
      this.trailTask.runTaskTimer(GadgetsMenu.getInstance(), 2L, 2L);
   }

   private void drawRing(Location center, Vector axis, Vector right, double radius, int points, ParticleEffect effect) {
      Vector up = right.clone().crossProduct(axis).normalize();

      for (int i = 0; i < points; i++) {
         double angle = (Math.PI * 2) / points * i;
         Vector offset = right.clone().multiply(Math.cos(angle) * radius).add(up.clone().multiply(Math.sin(angle) * radius));
         effect.display(center.clone().add(offset), 0.0F, 0.0F, 0.0F, 0.0F, 1);
      }
   }

   private void spark(Location location, int amount) {
      if (ParticleEffect.ELECTRIC_SPARK.isVersionSupported()) {
         ParticleEffect.ELECTRIC_SPARK.display(location, 0.15F, 0.15F, 0.15F, 0.0F, amount);
      } else {
         ParticleEffect.CRIT_MAGIC.display(location, 0.15F, 0.15F, 0.15F, 0.0F, amount);
      }
   }

   private void beamCore(Location location, float spread, int amount) {
      if (ParticleEffect.END_ROD.isVersionSupported()) {
         ParticleEffect.END_ROD.display(location, spread, spread, spread, 0.0F, amount);
      } else {
         ParticleEffect.FIREWORKS_SPARK.display(location, spread, spread, spread, 0.0F, amount);
      }
   }

   private void flash(Location location) {
      if (ParticleEffect.FLASH.isVersionSupported()) {
         ParticleEffect.FLASH.display(location);
      } else {
         ParticleEffect.FIREWORKS_SPARK.display(location, 0.05F, 0.05F, 0.05F, 0.0F, 8);
      }
   }

   private Location getMuzzle(Player player, Vector direction, Vector right) {
      return player.getEyeLocation().add(direction.clone().multiply(0.9)).add(right.clone().multiply(0.32)).subtract(0.0, 0.25, 0.0);
   }

   private Vector getRight(Vector direction) {
      Vector right = direction.clone().crossProduct(new Vector(0.0, 1.0, 0.0));
      if (right.lengthSquared() < 1.0E-6) {
         right = new Vector(1.0, 0.0, 0.0);
      }

      return right.normalize();
   }

   private float clampPitch(float pitch) {
      return Math.max(0.5F, Math.min(2.0F, pitch));
   }
}
