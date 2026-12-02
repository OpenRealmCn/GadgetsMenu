package com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.CategoryManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public class AnimatedHat {
   private static final long GUARD_INTERVAL_TICKS = 20L;
   private UUID uuid;
   private AnimatedHatType type;
   private Player player;
   private volatile BukkitTask task;
   private volatile boolean stopped;
   private ItemStack lastFrame;

   public AnimatedHat(UUID uuid, AnimatedHatType type) {
      this.type = type;
      if (type.isEnabled()) {
         if (uuid != null) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
               final PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
               if (pManager != null) {
                  this.uuid = uuid;
                  this.player = player;
                  if (PermissionUtils.noPermission(player, type.getPermission(), EnumPermission.ANIMATED_HATS.getPermission(), true)) {
                     pManager.unequipAnimatedHat();
                  } else {
                     if (pManager.getCurrentAnimatedHat() != null) {
                        pManager.unequipAnimatedHat();
                     }

                     long ticksPerFrame = type.getTicksPerFrame() == null ? 1L : Math.max(1L, type.getTicksPerFrame());
                     final int framesPerGuard = (int)Math.max(1L, 20L / ticksPerFrame);
                     pManager.setCurrentAnimatedHat(this);

                     try {
                        BukkitRunnable runnable = new BukkitRunnable() {
                           private int step = -1;
                           private int sinceGuard = framesPerGuard;

                           public void run() {
                              try {
                                 if (AnimatedHat.this.stopped || !GadgetsMenu.getInstance().isEnabled()) {
                                    this.cancel();
                                    return;
                                 }

                                 Player playerx = AnimatedHat.this.getPlayer();
                                 if (AnimatedHat.this.getPlayerUUID() == null
                                    || playerx == null
                                    || !playerx.isOnline()
                                    || pManager.getCurrentAnimatedHat() != AnimatedHat.this) {
                                    this.cancel();
                                    return;
                                 }

                                 List<ItemStack> frames = AnimatedHat.this.getType().getFrames();
                                 int frameCount = frames.size();
                                 if (frameCount == 0) {
                                    this.cancel();
                                    return;
                                 }

                                 int next = this.step + 1;
                                 if (next >= frameCount) {
                                    next = 0;
                                 }

                                 this.step = next;
                                 ItemStack frame = frames.get(next);
                                 boolean guard = ++this.sinceGuard >= framesPerGuard;
                                 if (guard) {
                                    this.sinceGuard = 0;
                                 }

                                 Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> AnimatedHat.this.applyFrame(pManager, frame, guard));
                              } catch (Exception ex) {
                                 AnimatedHat.this.stop();
                                 ex.printStackTrace();
                              }
                           }
                        };
                        this.task = runnable.runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 1L, ticksPerFrame);
                     } catch (Exception e) {
                        e.printStackTrace();
                        if (pManager.getCurrentAnimatedHat() == this) {
                           pManager.setCurrentAnimatedHat(null);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void applyFrame(PlayerManager pManager, ItemStack frame, boolean guard) {
      if (!this.stopped && this.uuid != null) {
         Player player = this.getPlayer();
         if (player != null && player.isOnline() && pManager.getCurrentAnimatedHat() == this) {
            if (!guard
               || Category.ANIMATED_HATS.isEnabled()
                  && WorldUtils.isWorldEnabled(player, true)
                  && !PermissionUtils.noPermission(player, this.getType().getPermission(), EnumPermission.ANIMATED_HATS.getPermission(), true)) {
               PlayerInventory inventory = player.getInventory();
               ItemStack helmet = inventory.getHelmet();
               if (helmet != null && helmet.getType() != Material.AIR && !this.isOwnFrame(helmet)) {
                  if (pManager.getSelectedHat() != null) {
                     pManager.unequipHat();
                  } else if (!pManager.getSelectedSuitEquipment().isEmpty() && pManager.getSelectedSuitEquipment().containsKey(EnumArmorType.HELMET)) {
                     pManager.unequipSuitEquipment(EnumArmorType.HELMET);
                  } else if (pManager.getSelectedBanner() != null) {
                     pManager.unequipBanner();
                  } else if (pManager.getSelectedEmote() != null) {
                     pManager.unequipEmote();
                  } else if (CategoryManager.checkEquipRequirement(
                     player, MessageType.REMOVE_HELMET_TO_EQUIP_ANIMATED_HAT.setPlaceholders(player), EnumArmorType.HELMET
                  )) {
                     this.stop();
                     pManager.unequipAnimatedHat();
                     player.updateInventory();
                     return;
                  }

                  if (this.stopped || pManager.getCurrentAnimatedHat() != this) {
                     return;
                  }
               }

               this.lastFrame = frame;
               inventory.setHelmet(frame);
            } else {
               this.stop();
               pManager.unequipAnimatedHat();
               player.updateInventory();
            }
         }
      }
   }

   private boolean isOwnFrame(ItemStack helmet) {
      ItemStack last = this.lastFrame;
      return last != null && last.isSimilar(helmet) ? true : GadgetsMenu.getNMSManager().isNBTTagEqual(helmet, "Category", "Animated_Hat");
   }

   private void stop() {
      this.stopped = true;
      BukkitTask task = this.task;
      this.task = null;
      if (task != null) {
         task.cancel();
      }
   }

   public UUID getPlayerUUID() {
      return this.uuid;
   }

   public AnimatedHatType getType() {
      return this.type;
   }

   protected Player getPlayer() {
      return this.player;
   }

   public void clear() {
      if (this.uuid != null) {
         this.stop();
         PlayerManager pManager = GadgetsMenu.getPlayerManager(this.getPlayer());
         if (pManager != null && pManager.getCurrentAnimatedHat() == this) {
            pManager.setCurrentAnimatedHat(null);
         }

         this.uuid = null;
      }
   }
}
