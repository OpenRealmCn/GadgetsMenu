package com.yapzhenyie.GadgetsMenu.utils.cosmetics.morphs;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.PlayerUtils;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import me.libraryaddict.disguise.DisguiseAPI;
import me.libraryaddict.disguise.disguisetypes.AnimalColor;
import me.libraryaddict.disguise.disguisetypes.DisguiseType;
import me.libraryaddict.disguise.disguisetypes.FlagWatcher;
import me.libraryaddict.disguise.disguisetypes.MobDisguise;
import me.libraryaddict.disguise.disguisetypes.watchers.BlazeWatcher;
import me.libraryaddict.disguise.disguisetypes.watchers.CreeperWatcher;
import me.libraryaddict.disguise.disguisetypes.watchers.PigWatcher;
import me.libraryaddict.disguise.disguisetypes.watchers.SheepWatcher;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class LibDisguise implements GDisguise {
   private static boolean showNameForDisguise = GadgetsMenu.getGadgetsMenuData().showNameForMobDisguise();

   @Override
   public boolean isDisguised(Player player) {
      return DisguiseAPI.isDisguised(player);
   }

   @Override
   public GDisguiseType getDisguise(Player player) {
      return GDisguiseType.valueOfLibDisguiseType(DisguiseAPI.getDisguise(player).getType());
   }

   @Override
   public boolean disguise(Player player, GDisguiseType type) {
      if (player == null) {
         return false;
      }

      if (type == null) {
         return false;
      }

      if (DisguiseAPI.isDisguised(player)) {
         DisguiseAPI.undisguiseToAll(player);
      }

      MobDisguise disguise = new MobDisguise(type.getLibDisguiseType());
      disguise.setModifyBoundingBox(false);

      try {
         disguise.setTallDisguisesVisible(true);
      } catch (NoSuchMethodError var5) {
      }

      FlagWatcher watcher = disguise.getWatcher();
      watcher.setCustomNameVisible(showNameForDisguise);
      if (showNameForDisguise) {
         watcher.setCustomName(player.getDisplayName());
      }

      if (GadgetsMenu.getPlayerManager(player).canSeeSelfMorph()) {
         disguise.setViewSelfDisguise(true);
         this.setViewDisguiseToggled(player, true);
      } else {
         disguise.setViewSelfDisguise(false);
         this.setViewDisguiseToggled(player, false);
      }

      if (type == GDisguiseType.BLAZE) {
         BlazeWatcher watcherx = (BlazeWatcher)disguise.getWatcher();
         watcherx.setBurning(true);
      } else if (type == GDisguiseType.CREEPER) {
         CreeperWatcher watcherx = (CreeperWatcher)disguise.getWatcher();
         watcherx.setPowered(true);
      } else if (type == GDisguiseType.PIG) {
         PigWatcher watcherx = (PigWatcher)disguise.getWatcher();
         watcherx.setSaddled(true);
      }

      DisguiseAPI.disguiseToAll(player, disguise);
      return true;
   }

   @Override
   public void setViewDisguiseToggled(Player player, boolean toggle) {
      DisguiseAPI.setViewDisguiseToggled(player, toggle);
   }

   @Override
   public boolean disguiseCreeper(final Player player) {
      if (player == null) {
         return false;
      }

      final MobDisguise disguise = new MobDisguise(DisguiseType.CREEPER);
      disguise.setModifyBoundingBox(false);
      // The anonymous BukkitRunnable below captures this and calls setIgnited/setPowered,
      // which only CreeperWatcher exposes. The decompiler widened it to FlagWatcher.
      final CreeperWatcher watcher = (CreeperWatcher) disguise.getWatcher();
      watcher.setCustomNameVisible(showNameForDisguise);
      if (showNameForDisguise) {
         watcher.setCustomName(player.getName());
      }

      if (GadgetsMenu.getPlayerManager(player).canSeeSelfMorph()) {
         disguise.setViewSelfDisguise(true);
         GadgetsMenu.getGDisguise().setViewDisguiseToggled(player, true);
      } else {
         disguise.setViewSelfDisguise(false);
         GadgetsMenu.getGDisguise().setViewDisguiseToggled(player, false);
      }

      DisguiseAPI.disguiseToAll(player, disguise);
      final CreeperWatcher watcherx = (CreeperWatcher)disguise.getWatcher();
      watcherx.setIgnited(true);
      (new BukkitRunnable() {
            public void run() {
               if (player.isOnline()
                  && GadgetsMenu.getPlayerManager(player).getCurrentMorph() != null
                  && GadgetsMenu.getPlayerManager(player).getCurrentMorph().getType() == MorphType.CREEPER) {
                  ParticleEffect.EXPLOSION_HUGE.display(player.getLocation());
                  ParticleEffect.SMOKE_LARGE.display(player.getLocation());
                  SoundEffect.ENTITY_GENERIC_EXPLODE.playSound(player.getLocation());

                  for (Player target : PlayerUtils.getNearbyPlayers(player.getLocation(), 3.0)) {
                     if (target instanceof Player && target != player && !target.hasMetadata("NPC")) {
                        MathUtil.applyVelocity(
                           target,
                           new Vector(target.getVelocity().getX(), 1.0, target.getVelocity().getZ()).add(MathUtil.getRandomCircleVector().multiply(0.7))
                        );
                     }
                  }

                  if (GadgetsMenu.getGDisguise().getDisguise(player) != null) {
                     if (GadgetsMenu.getGDisguise().getDisguise(player) == GDisguiseType.CREEPER) {
                        watcher.setIgnited(false);
                        watcher.setPowered(true);
                        disguise.setModifyBoundingBox(false);
                        FlagWatcher watcherxx = disguise.getWatcher();
                        watcherxx.setCustomNameVisible(LibDisguise.showNameForDisguise);
                        if (LibDisguise.showNameForDisguise) {
                           watcherxx.setCustomName(player.getName());
                        }

                        if (GadgetsMenu.getPlayerManager(player).canSeeSelfMorph()) {
                           disguise.setViewSelfDisguise(true);
                           GadgetsMenu.getGDisguise().setViewDisguiseToggled(player, true);
                        } else {
                           disguise.setViewSelfDisguise(false);
                           GadgetsMenu.getGDisguise().setViewDisguiseToggled(player, false);
                        }

                        DisguiseAPI.disguiseToAll(player, disguise);
                     }
                  }
               } else {
                  this.cancel();
               }
            }
         })
         .runTaskLater(GadgetsMenu.getInstance(), 30L);
      return true;
   }

   @Override
   public boolean disguiseSheep(final Player player) {
      if (player == null) {
         return false;
      }

      SoundEffect.ENTITY_SHEEP_AMBIENT.playSound(player);
      final String[] colors = new String[]{
         "BLACK", "BLUE", "BROWN", "CYAN", "GRAY", "GREEN", "LIGHT_BLUE", "LIME", "MAGENTA", "ORANGE", "PINK", "PURPLE", "RED", "SILVER", "WHITE", "YELLOW"
      };
      MobDisguise disguise = new MobDisguise(DisguiseType.SHEEP);
      disguise.setModifyBoundingBox(false);
      // The BukkitRunnable below captures this and calls setColor(AnimalColor),
      // which only SheepWatcher exposes. The decompiler widened it to FlagWatcher.
      final SheepWatcher watcher = (SheepWatcher) disguise.getWatcher();
      watcher.setCustomNameVisible(showNameForDisguise);
      if (showNameForDisguise) {
         watcher.setCustomName(player.getName());
      }

      if (GadgetsMenu.getPlayerManager(player).canSeeSelfMorph()) {
         disguise.setViewSelfDisguise(true);
         GadgetsMenu.getGDisguise().setViewDisguiseToggled(player, true);
      } else {
         disguise.setViewSelfDisguise(false);
         GadgetsMenu.getGDisguise().setViewDisguiseToggled(player, false);
      }

      DisguiseAPI.disguiseToAll(player, disguise);
      final SheepWatcher watcherx = (SheepWatcher)disguise.getWatcher();
      BukkitRunnable runnable = new BukkitRunnable() {
         int step = 0;

         public void run() {
            this.step++;
            if (player.isOnline()
               && GadgetsMenu.getPlayerManager(player).getCurrentMorph() != null
               && GadgetsMenu.getPlayerManager(player).getCurrentMorph().getType() == MorphType.SHEEP) {
               if (this.step <= 32) {
                  AnimalColor color = AnimalColor.WHITE;

                  try {
                     color = AnimalColor.valueOf(colors[GadgetsMenu.random().nextInt(colors.length)]);
                  } catch (IllegalArgumentException e) {
                     color = AnimalColor.LIGHT_GRAY;
                  }

                  watcher.setColor(color);
               } else {
                  watcher.setColor(AnimalColor.WHITE);
                  this.cancel();
               }
            } else {
               this.step = 33;
               this.cancel();
            }
         }
      };
      runnable.runTaskTimer(GadgetsMenu.getInstance(), 1L, 5L);
      return true;
   }

   @Override
   public boolean undisguise(Player player) {
      if (player == null) {
         return false;
      }

      DisguiseAPI.undisguiseToAll(player);
      return true;
   }
}
