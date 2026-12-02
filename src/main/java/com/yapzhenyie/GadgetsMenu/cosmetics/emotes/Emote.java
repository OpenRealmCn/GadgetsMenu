package com.yapzhenyie.GadgetsMenu.cosmetics.emotes;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;

public class Emote implements Listener {
   private UUID uuid;
   private EmoteType type;
   private Player player;
   private Listener listener;
   public boolean activated = false;
   private NMSArmorStand hologram;

   public Emote(UUID uuid, final EmoteType type) {
      this.type = type;
      if (type.isEnabled()) {
         if (uuid != null) {
            this.uuid = uuid;
            this.player = Bukkit.getPlayer(uuid);
            if (PermissionUtils.noPermission(this.getPlayer(), type.getPermission(), EnumPermission.EMOTES.getPermission(), true)) {
               GadgetsMenu.getPlayerManager(this.getPlayer()).unequipEmote();
               return;
            }

            if (GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentEmote() != null) {
               GadgetsMenu.getPlayerManager(this.getPlayer()).removeEmote();
            }

            try {
               BukkitRunnable runnable = new BukkitRunnable() {
                  public void run() {
                     if (Emote.this.getPlayerUUID() != null
                        && Bukkit.getPlayer(Emote.this.getPlayerUUID()) != null
                        && GadgetsMenu.getPlayerManager(Emote.this.getPlayer()).getCurrentEmote() != null
                        && GadgetsMenu.getPlayerManager(Emote.this.getPlayer()).getCurrentEmote().getType() == Emote.this.getType()) {
                        if (GadgetsMenu.getGadgetsMenuData().isCooldownInActionBar()
                           && GadgetsMenu.getPlayerManager(Emote.this.player).emoteCooldown().containsKey(Emote.this.getType())) {
                           if (GadgetsMenu.getPlayerManager(Emote.this.player).emoteCooldown().get(Emote.this.getType()) - System.currentTimeMillis() > 0L
                              && !GadgetsMenu.getPlayerManager(Emote.this.player).isBypassCooldown()) {
                              GadgetsMenu.getPlayerManager(Emote.this.getPlayer())
                                 .sendCooldownBar(
                                    type.getDisplayName(),
                                    GadgetsMenu.getPlayerManager(Emote.this.player).emoteCooldown().get(Emote.this.getType()),
                                    type.getCooldown()
                                 );
                           } else {
                              GadgetsMenu.getPlayerManager(Emote.this.getPlayer()).resetCooldownBar();
                              GadgetsMenu.getPlayerManager(Emote.this.getPlayer()).emoteCooldown().remove(Emote.this.getType());
                           }
                        }

                        if (Emote.this.activated && Emote.this.getType() == EmoteType.RAGE) {
                           ParticleEffect.VILLAGER_ANGRY.display(Emote.this.getPlayer().getLocation().add(0.0, 2.4, 0.0), 0.0F, 1);
                        }
                     } else {
                        this.cancel();
                     }
                  }
               };
               runnable.runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 0L, 1L);
            } catch (Exception e) {
               e.printStackTrace();
            }

            this.listener = new Emote.EmoteListener(this);
            GadgetsMenu.getInstance().registerListener(this.listener);
            GadgetsMenu.getPlayerManager(this.getPlayer()).setCurrentEmote(this);
         }
      }
   }

   public UUID getPlayerUUID() {
      return this.uuid;
   }

   public EmoteType getType() {
      return this.type;
   }

   protected Player getPlayer() {
      return this.player;
   }

   public void removeListener() {
      HandlerList.unregisterAll(this);
   }

   public void unregisterListeners() {
      try {
         HandlerList.unregisterAll(this);
         HandlerList.unregisterAll(this.listener);
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   public void clear() {
      if (this.uuid != null) {
         if (GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentEmote() != null) {
            GadgetsMenu.getPlayerManager(this.getPlayer()).setCurrentEmote(null);
         }

         this.unregisterListeners();
         this.removeHologram();
         this.uuid = null;
      }
   }

   public void removeHologram() {
      if (this.hologram != null && !this.hologram.isDeadNMS()) {
         this.hologram.killEntityNMS();
      }

      this.hologram = null;
   }

   private void clearAll() {
      this.activated = false;
      if (GadgetsMenu.getInstance().isEnabled()) {
         Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> {
            if (this.player != null) {
               this.player.getInventory().setHelmet(null);
            }

            this.removeHologram();
         });
      }
   }

   public class EmoteListener implements Listener {
      private Emote emote;

      public EmoteListener(Emote emote) {
         this.emote = emote;
      }

      @EventHandler
      protected void onPlayerActivateEmote(PlayerInteractEvent event) {
         final Player player = event.getPlayer();
         UUID uuid = player.getUniqueId();
         if (event.getAction() == Action.RIGHT_CLICK_AIR || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            if (player.getItemInHand().hasItemMeta() && player.getItemInHand().getItemMeta().hasDisplayName()) {
               if (uuid.equals(this.emote.uuid)) {
                  for (EmoteType emote : EmoteType.values()) {
                     if (player.getItemInHand().getItemMeta().getDisplayName().equals(emote.getDisplayName())) {
                        if (Category.EMOTES.isEnabled() && WorldUtils.isWorldEnabled(player, true)) {
                           if (GadgetsMenu.getPlayerManager(player).emoteCooldown().containsKey(Emote.this.getType())
                              && !GadgetsMenu.getPlayerManager(player).isBypassCooldown()) {
                              if (GadgetsMenu.getPlayerManager(player).emoteCooldown().get(Emote.this.getType()) - System.currentTimeMillis() > 0L) {
                                 player.sendMessage(
                                    MessageType.COOLDOWN
                                       .setPlaceholders(player)
                                       .replace(
                                          "{COOLDOWN}",
                                          String.valueOf(
                                             (GadgetsMenu.getPlayerManager(player).emoteCooldown().get(Emote.this.getType()) - System.currentTimeMillis())
                                                   / 1000L
                                                + 1L
                                          )
                                       )
                                 );
                                 player.updateInventory();
                                 event.setCancelled(true);
                                 return;
                              }

                              GadgetsMenu.getPlayerManager(player).emoteCooldown().remove(Emote.this.getType());
                           }

                           if (this.emote.activated) {
                              MessageType.EMOTE_IS_ACTIVATED.send(player);
                              player.updateInventory();
                              event.setCancelled(true);
                              return;
                           }

                           if (PermissionUtils.noPermission(
                              Emote.this.getPlayer(), Emote.this.type.getPermission(), EnumPermission.EMOTES.getPermission(), true
                           )) {
                              GadgetsMenu.getPlayerManager(player).unequipEmote();
                              player.updateInventory();
                              event.setCancelled(true);
                              return;
                           }

                           if (player.getInventory().getHelmet() != null && player.getInventory().getHelmet().getType() != Material.AIR) {
                              if (GadgetsMenu.getPlayerManager(player).getSelectedHat() != null) {
                                 GadgetsMenu.getPlayerManager(player).unequipHat();
                              } else if (GadgetsMenu.getPlayerManager(player).getSelectedAnimatedHat() != null) {
                                 GadgetsMenu.getPlayerManager(player).unequipAnimatedHat();
                              } else if (!GadgetsMenu.getPlayerManager(player).getSelectedSuitEquipment().isEmpty()
                                 && GadgetsMenu.getPlayerManager(player).getSelectedSuitEquipment().containsKey(EnumArmorType.HELMET)) {
                                 GadgetsMenu.getPlayerManager(player).unequipSuitEquipment(EnumArmorType.HELMET);
                              } else if (GadgetsMenu.getPlayerManager(player).getSelectedBanner() != null) {
                                 GadgetsMenu.getPlayerManager(player).unequipBanner();
                              } else {
                                 player.getWorld().dropItemNaturally(player.getLocation(), player.getInventory().getHelmet().clone());
                                 player.getInventory().setHelmet(null);
                                 player.updateInventory();
                              }
                           }

                           this.emote.activated = true;
                           if (emote.isHologramEnabled()) {
                              Bukkit.getScheduler()
                                 .runTask(
                                    GadgetsMenu.getInstance(),
                                    () -> {
                                       if (Emote.this.hologram != null) {
                                          Emote.this.removeHologram();
                                       }

                                       double y = VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)
                                          ? (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1) ? 2.2 : 2.13)
                                          : 1.25;
                                       Emote.this.hologram = GadgetsMenu.getNMSManager()
                                          .spawnNMSArmorStandFollower(
                                             Emote.this.getPlayer().getWorld(),
                                             Emote.this.getPlayer().getLocation().getX(),
                                             Emote.this.getPlayer().getLocation().getY() + y,
                                             Emote.this.getPlayer().getLocation().getZ(),
                                             Emote.this.getPlayer(),
                                             y,
                                             ChatUtil.format(emote.getHologram()),
                                             null,
                                             null
                                          );
                                    }
                                 );
                           }

                           if (this.emote.activated) {
                              (new BukkitRunnable() {
                                    int step = -1;

                                    public void run() {
                                       if (player.isOnline()
                                          && Emote.this.activated
                                          && GadgetsMenu.getPlayerManager(player).getCurrentEmote() != null
                                          && GadgetsMenu.getPlayerManager(player).getCurrentEmote().getType() == Emote.this.getType()) {
                                          this.step++;
                                          if (Bukkit.getPlayer(Emote.this.getPlayerUUID()) != null
                                             && GadgetsMenu.getPlayerManager(player).getCurrentEmote() != null
                                             && GadgetsMenu.getPlayerManager(player).getCurrentEmote().getType() == Emote.this.getType()) {
                                             try {
                                                if (this.step <= Emote.this.getType().getFrames().size() - 1) {
                                                   ItemStack frame = Emote.this.getType().getFrames().get(this.step);
                                                   Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> {
                                                      if (Emote.this.activated && player.isOnline()) {
                                                         player.getInventory().setHelmet(frame);
                                                      }
                                                   });
                                                } else {
                                                   Emote.this.clearAll();
                                                   this.cancel();
                                                }
                                             } catch (Exception ex) {
                                                Emote.this.clearAll();
                                                this.cancel();
                                             }
                                          } else {
                                             Emote.this.clearAll();
                                             this.cancel();
                                          }
                                       } else {
                                          this.step = Emote.this.getType().getFrames().size();
                                          Emote.this.removeHologram();
                                          Emote.this.activated = false;
                                          this.cancel();
                                       }
                                    }
                                 })
                                 .runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 1L, Emote.this.getType().getTicksPerFrame());
                           }

                           if (!GadgetsMenu.getPlayerManager(player).isBypassCooldown()) {
                              GadgetsMenu.getPlayerManager(player)
                                 .emoteCooldown()
                                 .put(Emote.this.getType(), System.currentTimeMillis() + Emote.this.getType().getCooldown() * 1000L);
                           }

                           player.updateInventory();
                           event.setCancelled(true);
                           return;
                        }

                        GadgetsMenu.getPlayerManager(Emote.this.getPlayer()).unequipEmote();
                        player.updateInventory();
                        event.setCancelled(true);
                        return;
                     }
                  }
               }
            }
         }
      }
   }
}
