package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitEquipmentType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.scheduler.BukkitRunnable;

public abstract class Suit implements Listener {
   private UUID uuid;
   private SuitType type;
   private Player player;
   private PlayerManager pManager;

   public Suit(UUID uuid, final SuitType type) {
      this.type = type;
      if (uuid != null) {
         this.uuid = uuid;
         this.player = Bukkit.getPlayer(uuid);
         this.pManager = GadgetsMenu.getPlayerManager(this.player);
         if (this.getPlayer() == null
            || this.getPlayer().getInventory() == null
            || this.getPlayer().getInventory().getHelmet() == null
            || this.getPlayer().getInventory().getChestplate() == null
            || this.getPlayer().getInventory().getLeggings() == null
            || this.getPlayer().getInventory().getBoots() == null) {
            return;
         }

         if (this.getPlayerManager() == null
            || this.getPlayerManager().getSelectedSuitEquipment() == null
            || this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.HELMET) == null
            || this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE) == null
            || this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS) == null
            || this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.BOOTS) == null) {
            return;
         }

         if (SuitEquipmentType.valueOfDisplayName(this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.HELMET).getDisplayName()).getGroup()
               != type.getName()
            || SuitEquipmentType.valueOfDisplayName(this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE).getDisplayName())
                  .getGroup()
               != type.getName()
            || SuitEquipmentType.valueOfDisplayName(this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS).getDisplayName()).getGroup()
               != type.getName()
            || SuitEquipmentType.valueOfDisplayName(this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.BOOTS).getDisplayName()).getGroup()
               != type.getName()) {
            return;
         }

         if (this.getPlayerManager().getCurrentSuit() != null) {
            this.getPlayerManager().removeSuit();
         }

         try {
            BukkitRunnable runnable = new BukkitRunnable() {
               public void run() {
                  if (Suit.this.getPlayer().getInventory().getHelmet() != null
                     && Suit.this.getPlayer().getInventory().getChestplate() != null
                     && Suit.this.getPlayer().getInventory().getLeggings() != null
                     && Suit.this.getPlayer().getInventory().getBoots() != null) {
                     if (Suit.this.getPlayerUUID() == null
                        || Bukkit.getPlayer(Suit.this.getPlayerUUID()) == null
                        || Suit.this.getPlayerManager().getCurrentSuit() == null
                        || Suit.this.getPlayerManager().getCurrentSuit().getType() != Suit.this.getType()) {
                        this.cancel();
                     } else if (Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.HELMET) == null
                        || Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE) == null
                        || Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS) == null
                        || Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.BOOTS) == null) {
                        this.cancel();
                     } else if (!type.isAbilityEnabled()) {
                        this.cancel();
                     } else if (SuitEquipmentType.valueOfDisplayName(
                                 Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.HELMET).getDisplayName()
                              )
                              .getGroup()
                           == type.getName()
                        && SuitEquipmentType.valueOfDisplayName(
                                 Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE).getDisplayName()
                              )
                              .getGroup()
                           == type.getName()
                        && SuitEquipmentType.valueOfDisplayName(
                                 Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS).getDisplayName()
                              )
                              .getGroup()
                           == type.getName()
                        && SuitEquipmentType.valueOfDisplayName(
                                 Suit.this.getPlayerManager().getSelectedSuitEquipment().get(EnumArmorType.BOOTS).getDisplayName()
                              )
                              .getGroup()
                           == type.getName()) {
                        Suit.this.onUpdate();
                     } else {
                        this.cancel();
                     }
                  } else {
                     this.cancel();
                  }
               }
            };
            runnable.runTaskTimer(GadgetsMenu.getInstance(), 0L, type.getRepeatDelay());
            BukkitRunnable runnable2 = new BukkitRunnable() {
               public void run() {
                  if (Suit.this.getPlayerUUID() == null
                     || Bukkit.getPlayer(Suit.this.getPlayerUUID()) == null
                     || GadgetsMenu.getPlayerManager(Suit.this.getPlayer()).getCurrentSuit() == null) {
                     this.cancel();
                  } else if (Suit.this.getPlayer().getInventory().getHelmet() != null
                     && Suit.this.getPlayer().getInventory().getChestplate() != null
                     && Suit.this.getPlayer().getInventory().getLeggings() != null
                     && Suit.this.getPlayer().getInventory().getBoots() != null) {
                     if (GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.HELMET) != null
                        && GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE) != null
                        && GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS) != null
                        && GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.BOOTS) != null) {
                        if (SuitEquipmentType.valueOfDisplayName(
                                    GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.HELMET).getDisplayName()
                                 )
                                 .getGroup()
                              == type.getName()
                           && SuitEquipmentType.valueOfDisplayName(
                                    GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE).getDisplayName()
                                 )
                                 .getGroup()
                              == type.getName()
                           && SuitEquipmentType.valueOfDisplayName(
                                    GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS).getDisplayName()
                                 )
                                 .getGroup()
                              == type.getName()
                           && SuitEquipmentType.valueOfDisplayName(
                                    GadgetsMenu.getPlayerManager(Suit.this.player).getSelectedSuitEquipment().get(EnumArmorType.BOOTS).getDisplayName()
                                 )
                                 .getGroup()
                              == type.getName()) {
                           if (GadgetsMenu.getPlayerManager(Suit.this.player).getCurrentSuit().getType() == Suit.this.getType()) {
                              if (GadgetsMenu.getGadgetsMenuData().isCooldownInActionBar()
                                 && GadgetsMenu.getPlayerManager(Suit.this.player).suitCooldown().containsKey(Suit.this.getType())) {
                                 if (GadgetsMenu.getPlayerManager(Suit.this.player).suitCooldown().get(Suit.this.getType()) - System.currentTimeMillis() > 0L
                                    && !GadgetsMenu.getPlayerManager(Suit.this.player).isBypassCooldown()) {
                                    GadgetsMenu.getPlayerManager(Suit.this.player)
                                       .sendCooldownBar(
                                          type.getDisplayName(),
                                          GadgetsMenu.getPlayerManager(Suit.this.player).suitCooldown().get(Suit.this.getType()),
                                          type.getCooldown()
                                       );
                                    return;
                                 }

                                 GadgetsMenu.getPlayerManager(Suit.this.player).resetCooldownBar();
                                 GadgetsMenu.getPlayerManager(Suit.this.player).suitCooldown().remove(Suit.this.getType());
                              }
                           } else {
                              this.cancel();
                           }
                        }
                     }
                  }
               }
            };
            runnable2.runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 0L, 1L);
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      GadgetsMenu.getInstance().registerListener(this);
      GadgetsMenu.getPlayerManager(this.getPlayer()).setCurrentSuit(this);
   }

   protected UUID getPlayerUUID() {
      return this.uuid;
   }

   public SuitType getType() {
      return this.type;
   }

   protected Player getPlayer() {
      return this.player;
   }

   protected final PlayerManager getPlayerManager() {
      return this.pManager;
   }

   public boolean isBeingCooldown() {
      if (this.getPlayerManager().suitCooldown().containsKey(this.getType()) && !this.getPlayerManager().isBypassCooldown()) {
         if (this.getPlayerManager().suitCooldown().get(this.getType()) - System.currentTimeMillis() <= 0L) {
            this.getPlayerManager().suitCooldown().remove(this.getType());
            return false;
         } else {
            this.player
               .sendMessage(
                  MessageType.COOLDOWN
                     .setPlaceholders(this.player)
                     .replace(
                        "{COOLDOWN}", String.valueOf((this.getPlayerManager().suitCooldown().get(this.getType()) - System.currentTimeMillis()) / 1000L + 1L)
                     )
               );
            this.player.updateInventory();
            return true;
         }
      } else {
         return false;
      }
   }

   public void addCooldownTimer() {
      if (!this.getPlayerManager().isBypassCooldown() && this.getType().getCooldown() > 0) {
         this.getPlayerManager().suitCooldown().put(this.getType(), System.currentTimeMillis() + this.getType().getCooldown() * 1000L);
      }
   }

   abstract void onUpdate();

   public abstract void onClear();

   public void clear() {
      if (this.uuid != null) {
         if (GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentSuit() != null) {
            GadgetsMenu.getPlayerManager(this.getPlayer()).setCurrentSuit(null);
         }

         this.uuid = null;
      }
   }
}
