package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.PlayerUtils;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import java.util.ArrayList;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Bat;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class GadgetBatLauncher extends Gadget {
   private boolean activated = false;
   private ArrayList<Bat> bats = new ArrayList<>();
   private Location eyeLocation;

   public GadgetBatLauncher(UUID uuid) {
      super(uuid, GadgetType.BAT_LAUNCHER);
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
   public void onClick() {
      this.activated = true;
      this.eyeLocation = this.getPlayer().getEyeLocation();

      for (int i = 0; i < 16; i++) {
         Bat bat = (Bat)this.getPlayer().getWorld().spawnEntity(this.getPlayer().getEyeLocation(), EntityType.BAT);
         this.bats.add(bat);
         bat.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      }

      SoundEffect.ENTITY_FIREWORK_ROCKET_LAUNCH.playSound(this.getPlayer());
      BukkitRunnable runnable = new BukkitRunnable() {
         public void run() {
            try {
               if (!GadgetBatLauncher.this.getPlayer().isOnline()
                  || GadgetsMenu.getPlayerManager(GadgetBatLauncher.this.getPlayer()).getCurrentGadget() == null
                  || GadgetsMenu.getPlayerManager(GadgetBatLauncher.this.getPlayer()).getCurrentGadget().getType() != GadgetBatLauncher.this.getType()) {
                  GadgetBatLauncher.this.onClear();
                  this.cancel();
                  return;
               }

               if (GadgetBatLauncher.this.activated) {
                  GadgetBatLauncher.this.onHit(GadgetBatLauncher.this.getPlayer());
               } else {
                  this.cancel();
               }
            } catch (Exception e) {
               e.printStackTrace();
               GadgetBatLauncher.this.clearAll();
               this.cancel();
            }
         }
      };
      runnable.runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 0L, 1L);
      Bukkit.getScheduler().scheduleSyncDelayedTask(GadgetsMenu.getInstance(), new Runnable() {
         @Override
         public void run() {
            if (GadgetBatLauncher.this.activated) {
               GadgetBatLauncher.this.clearAll();
            }
         }
      }, 60L);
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
      if (GadgetsMenu.getInstance() != null) {
         Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> {
            for (Bat batx : this.bats) {
               if (batx.isValid()) {
                  ParticleEffect.SMOKE_LARGE.display(batx.getLocation(), 0.1F, 0.1F, 0.1F, 3);
                  batx.remove();
               }
            }

            this.bats.clear();
            this.eyeLocation = null;
            this.activated = false;
         });
      } else {
         for (Bat bat : this.bats) {
            if (bat.isValid()) {
               ParticleEffect.SMOKE_LARGE.display(bat.getLocation(), 0.1F, 0.1F, 0.1F, 3);
               bat.remove();
            }
         }

         this.bats.clear();
         this.eyeLocation = null;
         this.activated = false;
      }
   }

   private void onHit(Player player) {
      for (Bat bat : this.bats) {
         if (!bat.isValid()) {
            this.onClear();
            break;
         }

         Vector rand = new Vector((Math.random() - 0.5) / 3.0, (Math.random() - 0.5) / 3.0, (Math.random() - 0.5) / 3.0);
         bat.setVelocity(this.eyeLocation.getDirection().clone().multiply(0.5).add(rand));
         if (FileManager.getGadgetsFile().getBoolean("Gadgets.Mobs And NPCs.Types.Bat Launcher.Affect-Players")) {
            for (Player other : PlayerUtils.getNearbyPlayers(bat.getLocation(), 10.0)) {
               if (other.getWorld() == bat.getWorld() && other.isOnline() && !other.equals(player) && this.hitPlayer(bat.getLocation(), other)) {
                  Vector v = bat.getLocation().getDirection();
                  v.normalize();
                  v.multiply(0.4);
                  v.setY(v.getY() + 0.2);
                  if (v.getY() > 7.5) {
                     v.setY(7.5);
                  }

                  if (other.isOnGround()) {
                     v.setY(v.getY() + 0.2);
                  }

                  other.setFallDistance(0.0F);
                  MathUtil.applyVelocity(other, bat.getLocation().getDirection().add(new Vector(0.0F, 0.4F, 0.0F)));
                  SoundEffect.ENTITY_BAT_HURT.playSound(bat);
                  ParticleEffect.SMOKE_LARGE.display(bat.getLocation(), 0.1F, 0.1F, 0.1F, 3);
                  Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), bat::remove);
               }
            }
         }
      }
   }

   private boolean hitPlayer(Location loc, Player player) {
      if (loc.toVector().subtract(player.getLocation().toVector()).length() < 0.8) {
         return true;
      } else {
         return !(loc.toVector().subtract(player.getLocation().toVector()).length() < 1.8)
            ? false
            : loc.getY() > player.getLocation().getY()
               && loc.getY() < player.getEyeLocation().getY()
               && Math.abs(loc.getX() - player.getLocation().getX()) < 1.0
               && Math.abs(loc.getZ() - player.getLocation().getZ()) < 1.0;
      }
   }
}
