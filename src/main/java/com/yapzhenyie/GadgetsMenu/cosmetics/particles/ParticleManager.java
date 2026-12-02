package com.yapzhenyie.GadgetsMenu.cosmetics.particles;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class ParticleManager {
   public static void equipParticle(final Player player, final ParticleType type) {
      if (type.isEnabled() && Category.PARTICLES.isEnabled()) {
         if (player != null) {
            final PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (pManager.getSelectedParticle() != null) {
                  pManager.unequipParticle();
               }

               BukkitRunnable runnable = new BukkitRunnable() {
                  int step;
                  boolean showToEveryone = GadgetsMenu.getGadgetsMenuData().showParticleEffectToEveryone();
                  boolean hideParticleEffectForVanishedPlayer = GadgetsMenu.getGadgetsMenuData().hideParticleEffectForVanishedPlayer();
                  boolean isVolatileParticle = ParticleManager.isVolatileParticleEffect(type.getParticleEffect());

                  public void run() {
                     if (player.isOnline() && pManager.getSelectedParticle() != null && pManager.getSelectedParticle() == type) {
                        if (this.step >= Integer.MAX_VALUE) {
                           this.step = 0;
                        }

                        double inc = 0.07853981633974483;
                        double angle = this.step * inc;
                        Vector v = new Vector();
                        v.setX(Math.cos(angle) * 0.43);
                        v.setZ(Math.sin(angle) * 0.43);
                        if (this.isVolatileParticle) {
                           if (this.showToEveryone) {
                              type.getParticleEffect()
                                 .display(player.getLocation().add(v).add(0.0, 2.0, 0.0), this.hideParticleEffectForVanishedPlayer, player, 0.0F, 1);
                           } else {
                              type.getParticleEffect().display(player.getLocation().add(v).add(0.0, 2.0, 0.0), player, 0.0F, 1);
                           }
                        } else if (this.showToEveryone) {
                           if (type.getParticleEffect() == ParticleEffect.SLIME) {
                              type.getParticleEffect()
                                 .display(player.getLocation().add(v).add(0.0, 2.0, 0.0), this.hideParticleEffectForVanishedPlayer, player, 5.0F, 5);
                           } else {
                              type.getParticleEffect()
                                 .display(player.getLocation().add(v).add(0.0, 2.0, 0.0), this.hideParticleEffectForVanishedPlayer, player, 5.0F, 1);
                           }
                        } else if (type.getParticleEffect() == ParticleEffect.SLIME) {
                           type.getParticleEffect().display(player.getLocation().add(v).add(0.0, 2.0, 0.0), player, 5.0F, 5);
                        } else {
                           type.getParticleEffect().display(player.getLocation().add(v).add(0.0, 2.0, 0.0), player, 5.0F, 1);
                        }

                        this.step += 4;
                     } else {
                        this.cancel();
                     }
                  }
               };
               runnable.runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 0L, 2L);
               pManager.setSelectedParticle(type);
            }
         }
      }
   }

   public static void unequipParticle(Player player) {
      if (player != null) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager != null) {
            if (pManager.getSelectedParticle() != null) {
               if (pManager.getParticleRunnableTask() != null) {
                  pManager.getParticleRunnableTask().cancel();
                  pManager.setParticleRunnableTask(null);
               }

               pManager.setSelectedParticle(null);
            }
         }
      }
   }

   public static boolean isVolatileParticleEffect(ParticleEffect effect) {
      return effect == ParticleEffect.BLOCK_DUST
         || effect == ParticleEffect.CAMPFIRE_COSY_SMOKE
         || effect == ParticleEffect.CAMPFIRE_SIGNAL_SMOKE
         || effect == ParticleEffect.CLOUD
         || effect == ParticleEffect.CRIT
         || effect == ParticleEffect.CRIMSON_SPORE
         || effect == ParticleEffect.CRIT_MAGIC
         || effect == ParticleEffect.DAMAGE_INDICATOR
         || effect == ParticleEffect.DRAGON_BREATH
         || effect == ParticleEffect.ELECTRIC_SPARK
         || effect == ParticleEffect.ENCHANTMENT_TABLE
         || effect == ParticleEffect.END_ROD
         || effect == ParticleEffect.FIREWORKS_SPARK
         || effect == ParticleEffect.FLAME
         || effect == ParticleEffect.FLASH
         || effect == ParticleEffect.GLOW
         || effect == ParticleEffect.GLOW_SQUID_INK
         || effect == ParticleEffect.ITEM_CRACK
         || effect == ParticleEffect.PORTAL
         || effect == ParticleEffect.SCRAPE
         || effect == ParticleEffect.SCULK_CHARGE
         || effect == ParticleEffect.SCULK_CHARGE_POP
         || effect == ParticleEffect.SCULK_SOUL
         || effect == ParticleEffect.SMALL_FLAME
         || effect == ParticleEffect.SMOKE_NORMAL
         || effect == ParticleEffect.SMOKE_LARGE
         || effect == ParticleEffect.SNEEZE
         || effect == ParticleEffect.SNOWFLAKE
         || effect == ParticleEffect.SNOW_SHOVEL
         || effect == ParticleEffect.SOUL
         || effect == ParticleEffect.SOUL_FIRE_FLAME
         || effect == ParticleEffect.SPIT
         || effect == ParticleEffect.SPORE_BLOSSOM_AIR
         || effect == ParticleEffect.SWEEP_ATTACK
         || effect == ParticleEffect.TOTEM
         || effect == ParticleEffect.WARPED_SPORE
         || effect == ParticleEffect.WATER_WAKE
         || effect == ParticleEffect.WAX_OFF
         || effect == ParticleEffect.WAX_ON
         || effect == ParticleEffect.WHITE_ASH;
   }

   public static boolean checkRequirement(Player player, ParticleType type) {
      return !type.isEnabled() || !Category.PARTICLES.isEnabled() ? false : player != null && GadgetsMenu.getPlayerManager(player) != null;
   }
}
