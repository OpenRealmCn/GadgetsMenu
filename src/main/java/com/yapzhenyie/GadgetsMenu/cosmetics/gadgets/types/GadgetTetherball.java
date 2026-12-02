package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.BlockUtil;
import com.yapzhenyie.GadgetsMenu.utils.CuboID;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LeashHitch;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.hanging.HangingBreakEvent.RemoveCause;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class GadgetTetherball extends Gadget {
   private boolean activated = false;
   private ArrayList<Block> blocks = new ArrayList<>();
   private Chicken chicken;
   private Location targetBlockLocation;
   private LeashHitch chickenLeash;

   public GadgetTetherball(UUID uuid) {
      super(uuid, GadgetType.TETHERBALL);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.GADGET_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{GADGET}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         Location location = BlockUtil.getTargetBlock(this.getPlayer(), 7).getLocation();
         if (location.getBlock().isEmpty()) {
            this.getPlayer().sendMessage(MessageType.TARGET_A_BLOCK.setPlaceholders(this.getPlayer()));
            return false;
         } else {
            Location loc1 = location.clone().add(0.0, 1.0, 0.0);
            Location loc2 = location.clone().add(0.0, 7.0, 0.0);
            CuboID checkCuboid = new CuboID(loc1, loc2);
            if (checkCuboid.isEmpty() && this.getPlayer().getLocation().add(0.0, 7.0, 0.0).getBlockY() < 256 && !checkCuboid.hasHangingEntities()) {
               this.targetBlockLocation = location.clone().add(0.0, 1.0, 0.0);
               return super.checkRequirements();
            } else {
               Location location2 = ((Block)this.getPlayer().getLastTwoTargetBlocks((Set)null, 7).get(0)).getLocation();
               Location loc2_1 = location2.clone();
               Location loc2_2 = location2.clone().add(0.0, 7.0, 0.0);
               CuboID checkCuboid2 = new CuboID(loc2_1, loc2_2);
               if (checkCuboid2.isEmpty() && this.getPlayer().getLocation().add(0.0, 7.0, 0.0).getBlockY() < 256 && !checkCuboid2.hasHangingEntities()) {
                  this.targetBlockLocation = location2;
                  return true;
               } else {
                  this.getPlayer().sendMessage(MessageType.NOT_ENOUGH_SPACE.setPlaceholders(this.getPlayer()));
                  return false;
               }
            }
         }
      }
   }

   @Override
   public void onClick() {
      for (int i = 0; i <= 7; i++) {
         Block fence = this.targetBlockLocation.clone().add(0.0, i, 0.0).getBlock();
         fence.setType(EnumMaterial.OAK_FENCE.getType());
         fence.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
         this.blocks.add(fence);
      }

      Chicken entityChicken = (Chicken)this.getPlayer()
         .getWorld()
         .spawnEntity(this.getPlayer().getLocation().add(MathUtil.randomDouble(0.0, 0.5), 3.0, MathUtil.randomDouble(0.0, 0.5)), EntityType.CHICKEN);
      LeashHitch hitch = (LeashHitch)this.getPlayer()
         .getWorld()
         .spawnEntity(this.blocks.get(this.blocks.size() - 1).getLocation(), this.getLeashHitchEntityType());
      hitch.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      entityChicken.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      entityChicken.setMetadata("Tetherball-Chicken", new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      entityChicken.setMaxHealth(28.0);
      entityChicken.setHealth(28.0);
      entityChicken.setLeashHolder(hitch);
      this.chickenLeash = hitch;
      this.chicken = entityChicken;
      this.activated = true;
      (new BukkitRunnable() {
            public void run() {
               if (GadgetTetherball.this.getPlayer().isOnline()
                  && GadgetsMenu.getPlayerManager(GadgetTetherball.this.getPlayer()).getCurrentGadget() != null
                  && GadgetsMenu.getPlayerManager(GadgetTetherball.this.getPlayer()).getCurrentGadget().getType() == GadgetTetherball.this.getType()) {
                  GadgetTetherball.this.clearAll();
               } else {
                  GadgetTetherball.this.onClear();
                  this.cancel();
               }
            }
         })
         .runTaskLater(GadgetsMenu.getInstance(), 300L);
   }

   @Override
   public void onUpdate() {
      if (this.activated && this.chicken != null && this.chicken.getHealth() < 20.0) {
         this.chicken.setHealth(28.0);
         MathUtil.applyVelocity(this.chicken, new Vector(0.0, 0.1, 0.0));
      }
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      for (Block block : this.blocks) {
         block.removeMetadata(GadgetsMenu.getInstance().getPluginName(), GadgetsMenu.getInstance());
         if (block.getType() == EnumMaterial.OAK_FENCE.getType()) {
            block.setType(Material.AIR);
         }
      }

      if (this.chickenLeash != null && this.chickenLeash.isValid()) {
         this.chickenLeash.remove();
      }

      if (this.chicken != null) {
         this.chicken.remove();
         this.chicken.setLeashHolder(null);
      }

      this.chicken = null;
      this.chickenLeash = null;
      this.activated = false;
   }

   private EntityType getLeashHitchEntityType() {
      try {
         return VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R1) ? EntityType.valueOf("LEASH_KNOT") : EntityType.valueOf("LEASH_HITCH");
      } catch (IllegalArgumentException e) {
         return EntityType.valueOf("LEASH_HITCH");
      }
   }

   @EventHandler(priority = EventPriority.LOWEST)
   public void onLeashBreak(HangingBreakByEntityEvent event) {
      if (event.getCause() == RemoveCause.ENTITY && event.getRemover() == this.getPlayer() && event.getEntity() instanceof LeashHitch) {
         LeashHitch leash = (LeashHitch)event.getEntity();
         if (leash.hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.setCancelled(true);
         }
      }
   }
}
