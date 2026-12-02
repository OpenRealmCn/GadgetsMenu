package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import java.util.ArrayList;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class SuitPlumber extends Suit {
   public static ArrayList<Entity> disableFireDamage = new ArrayList<>();
   private boolean clicked = false;
   private ArrayList<Item> items = new ArrayList<>();
   private ArrayList<Entity> entitys = new ArrayList<>();

   public SuitPlumber(UUID uuid) {
      super(uuid, SuitType.PLUMBER);
   }

   @Override
   public void onUpdate() {
      if (this.clicked && !this.isBeingCooldown()) {
         (new BukkitRunnable() {
               public void run() {
                  Item item = SuitPlumber.this.getPlayer()
                     .getWorld()
                     .dropItem(SuitPlumber.this.getPlayer().getEyeLocation(), ItemUtils.item(UUID.randomUUID().toString(), EnumMaterial.BLAZE_POWDER, 0));
                  item.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
                  item.setPickupDelay(Integer.MAX_VALUE);
                  item.setVelocity(new Vector(item.getVelocity().getX(), 0.6, item.getVelocity().getZ()));
                  item.setVelocity(SuitPlumber.this.getPlayer().getLocation().getDirection().multiply(1.5));
                  SuitPlumber.this.items.add(item);
                  SoundEffect.ENTITY_BLAZE_SHOOT.playSound(SuitPlumber.this.getPlayer().getLocation());
               }
            })
            .runTask(GadgetsMenu.getInstance());
         this.clicked = false;
         this.addCooldownTimer();
      }

      for (Item item : this.items) {
         if (item != null && item.isOnGround()) {
            if (!item.isDead()) {
               for (final Entity entity : item.getNearbyEntities(0.6, 0.4, 0.6)) {
                  if (!disableFireDamage.contains(entity)) {
                     entity.setFireTicks(20);
                     if (!disableFireDamage.contains(entity)) {
                        disableFireDamage.add(entity);
                     }

                     this.entitys.add(entity);
                     Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), new Runnable() {
                        @Override
                        public void run() {
                           if (SuitPlumber.this.entitys.contains(entity) && SuitPlumber.this.entitys != null) {
                              if (SuitPlumber.disableFireDamage.contains(entity)) {
                                 SuitPlumber.disableFireDamage.remove(entity);
                              }

                              SuitPlumber.this.entitys.remove(entity);
                           }
                        }
                     }, 21L);
                  }
               }
            }

            item.remove();
         }
      }
   }

   @Override
   public void onClear() {
      this.clicked = false;

      for (Item item : this.items) {
         item.remove();
      }

      this.items.clear();

      for (Entity entity : this.entitys) {
         entity.setFireTicks(0);
         if (disableFireDamage.contains(entity)) {
            disableFireDamage.remove(entity);
         }
      }

      this.entitys.clear();
      HandlerList.unregisterAll(this);
   }

   @EventHandler
   public void onPlayerClick(PlayerInteractEvent e) {
      if ((e.getAction() == Action.LEFT_CLICK_AIR || e.getAction() == Action.LEFT_CLICK_BLOCK) && e.getPlayer() == this.getPlayer() && !this.clicked) {
         if (e.getPlayer().getItemInHand().getType() != Material.AIR) {
            return;
         }

         if (this.isBeingCooldown()) {
            e.setCancelled(true);
            return;
         }

         this.clicked = true;
         e.setCancelled(true);
      }
   }
}
