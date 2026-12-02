package com.yapzhenyie.GadgetsMenu.listeners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.Pet;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.types.SuitPlumber;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.ArrayList;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.block.EntityBlockFormEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityInteractEvent;
import org.bukkit.event.entity.EntityPortalEvent;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.entity.CreatureSpawnEvent.SpawnReason;
import org.bukkit.event.entity.EntityDamageEvent.DamageCause;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.inventory.ItemStack;

public class EntityListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onEntityDamageByEntity(EntityDamageByEntityEvent event) {
      if (event.getDamager().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onEntityDamage(EntityDamageEvent event) {
      if (event.getEntity().hasMetadata("Tetherball-Chicken")) {
         event.setDamage(0.0);
      } else {
         if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onChunkUnload(ChunkUnloadEvent event) {
      for (Entity entity : event.getChunk().getEntities()) {
         if (!entity.isDead() && (entity.hasMetadata(GadgetsMenu.getInstance().getPluginName()) || Pet.entities.contains(entity))) {
            entity.remove();
            Object var6 = null;
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onDamage(EntityDamageEvent event) {
      if (event.getEntity() instanceof Player) {
         Player player = (Player)event.getEntity();
         if (!GadgetsMenu.getGadgetsMenuData().isMobDisguiseDamageEnabled()
            && GadgetsMenu.getPlayerManager(player).getSelectedMorph() != null
            && GadgetsMenu.getGDisguise().isDisguised(player)) {
            event.setCancelled(true);
         }

         if ((event.getCause() == DamageCause.FIRE || event.getCause() == DamageCause.FIRE_TICK) && GadgetsMenu.getPlayerManager(player).isFireDamageDisabled()
            )
          {
            event.setCancelled(true);
         }
      }

      if (event.getCause() == DamageCause.FIRE || event.getCause() == DamageCause.FIRE_TICK) {
         try {
            if (SuitPlumber.disableFireDamage.contains(event.getEntity())) {
               event.setCancelled(true);
            }
         } catch (NoClassDefFoundError e) {
            event.setCancelled(false);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onBlockExplode(BlockExplodeEvent event) {
      if (event.getBlock().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onEntityExplode(EntityExplodeEvent event) {
      if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.setCancelled(true);
      }

      for (Block block : new ArrayList<Block>(event.blockList())) {
         if (block.hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.blockList().remove(block);
         }
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onEntityTeleport(EntityPortalEvent event) {
      if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName()) || event.getEntity().hasMetadata("Tetherball-Chicken")) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onBlockForm(EntityBlockFormEvent event) {
      if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName()) && event.getNewState().getType().equals(Material.SNOW)) {
         event.setCancelled(false);
         event.getNewState().setType(Material.AIR);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onEntityInteract(EntityInteractEvent event) {
      if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName()) || event.getEntity().hasMetadata("Tetherball-Chicken")) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerInteract(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      if (event.getClickedBlock() != null) {
         if (event.getClickedBlock().getLocation().add(0.0, 1.0, 0.0).getBlock().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.setCancelled(true);
            return;
         }

         if (event.getClickedBlock().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.setCancelled(true);
         }
      }

      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_19_R1)
         && player.getItemInHand() != null
         && player.getItemInHand().getType() != null
         && player.getItemInHand().getType() != Material.AIR
         && (event.getAction().equals(Action.RIGHT_CLICK_BLOCK) || event.getAction().equals(Action.RIGHT_CLICK_AIR))) {
         Material itemOnHand = player.getItemInHand().getType();
         if (EnumArmorType.isArmor(itemOnHand) || EnumArmorType.isElytra(itemOnHand)) {
            if (EnumArmorType.isType(EnumArmorType.HELMET, itemOnHand)) {
               if (player.getInventory().getHelmet() != null
                  && player.getInventory().getHelmet().getType() != Material.AIR
                  && player.getInventory().getHelmet().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getHelmet(), "Cosmetics")) {
                  event.setCancelled(true);
                  player.updateInventory();
               }
            } else if (!EnumArmorType.isType(EnumArmorType.CHESTPLATE, itemOnHand) && !EnumArmorType.isElytra(itemOnHand)) {
               if (EnumArmorType.isType(EnumArmorType.LEGGINGS, itemOnHand)) {
                  if (player.getInventory().getLeggings() != null
                     && player.getInventory().getLeggings().getItemMeta() != null
                     && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getLeggings(), "Cosmetics")) {
                     event.setCancelled(true);
                     player.updateInventory();
                  }
               } else if (EnumArmorType.isType(EnumArmorType.BOOTS, itemOnHand)
                  && player.getInventory().getBoots() != null
                  && player.getInventory().getBoots().getItemMeta() != null
                  && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getBoots(), "Cosmetics")) {
                  event.setCancelled(true);
                  player.updateInventory();
               }
            } else if (player.getInventory().getChestplate() != null
               && player.getInventory().getChestplate().getItemMeta() != null
               && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getChestplate(), "Cosmetics")) {
               event.setCancelled(true);
               player.updateInventory();
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
      if (event.getRightClicked().hasMetadata(GadgetsMenu.getInstance().getPluginName()) || event.getRightClicked().hasMetadata("Tetherball-Chicken")) {
         event.setCancelled(true);
      }

      if ((
            event.getRightClicked().getType() == EntityType.ITEM_FRAME
               || VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_17_R1) && event.getRightClicked().getType() == EntityType.GLOW_ITEM_FRAME
         )
         && (
            GadgetsMenu.getNMSManager().hasNBTTag(event.getPlayer().getItemInHand(), "Cosmetics")
               || GadgetsMenu.getNMSManager().hasNBTTag(event.getPlayer().getItemInHand(), "Menu_Selector")
         )) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerInteractAtEntity(PlayerInteractAtEntityEvent event) {
      if (event.getRightClicked().hasMetadata(GadgetsMenu.getInstance().getPluginName()) || event.getRightClicked().hasMetadata("Tetherball-Chicken")) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onEntityCombust(EntityCombustEvent event) {
      if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.getEntity().setFireTicks(0);
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onCreatureSpawn(CreatureSpawnEvent event) {
      if (event.getSpawnReason() == SpawnReason.CUSTOM && (Category.PETS.isEnabled() || Category.GADGETS.isEnabled()) && event.isCancelled()) {
         event.setCancelled(false);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onBlockBreak(BlockPlaceEvent event) {
      if (event.getBlock().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.getBlock().getState().update();
         event.setCancelled(true);
      } else {
         ItemStack item = event.getItemInHand();
         if (item != null && (GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics") || GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector"))) {
            event.setCancelled(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onBlockBreak(BlockBreakEvent event) {
      if (event.getBlock().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.getBlock().getState().update();
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPotionThrow(PotionSplashEvent event) {
      if (event.getPotion().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onLaunchSnowball(ProjectileLaunchEvent event) {
      if (event.getEntity().hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
         event.setCancelled(true);
      }
   }
}
