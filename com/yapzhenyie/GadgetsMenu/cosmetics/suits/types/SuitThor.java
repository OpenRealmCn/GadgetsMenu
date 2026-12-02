package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.BlockUtil;
import com.yapzhenyie.GadgetsMenu.utils.CuboID;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.FallingBlock;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.metadata.FixedMetadataValue;

public class SuitThor extends Suit {
   private boolean activated = false;
   private boolean clicked = false;
   private Location target = this.getPlayer().getLocation();
   private FallingBlock fallingBlock = null;

   public SuitThor(UUID uuid) {
      super(uuid, SuitType.THOR);
   }

   @Override
   public void onUpdate() {
      if (this.clicked && !this.isBeingCooldown()) {
         Location location = BlockUtil.getTargetBlock(this.getPlayer(), 9).getLocation();
         if (location.getBlock().isEmpty()) {
            MessageType.TARGET_A_BLOCK.send(this.getPlayer());
            this.clicked = false;
            return;
         }

         Location loc1 = location.clone().add(0.0, 1.0, 0.0);
         Location loc2 = location.clone().add(0.0, 16.0, 0.0);
         CuboID checkCuboid = new CuboID(loc1, loc2);
         if (!checkCuboid.isEmpty() || this.getPlayer().getLocation().add(0.0, 16.0, 0.0).getBlockY() >= 256) {
            MessageType.NOT_ENOUGH_SPACE.send(this.getPlayer());
            this.clicked = false;
            return;
         }

         location.add(0.5, 0.2, 0.5);
         this.target = location;
         this.activated = true;
         Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), new Runnable() {
            @Override
            public void run() {
               SuitThor.this.spawnAnvil(SuitThor.this.getPlayer(), SuitThor.this.target);
            }
         }, 20L);
         this.clicked = false;
         this.addCooldownTimer();
      }

      if (this.fallingBlock != null) {
         ParticleEffect.FLAME.display(this.fallingBlock.getLocation(), 0.2F, 0.2F, 0.2F, 2.0F, 2);
         ParticleEffect.CLOUD.display(this.fallingBlock.getLocation(), 0.5F, 0.3F, 0.5F, 3);
      }
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      if (this.fallingBlock != null) {
         this.fallingBlock.getWorld().strikeLightningEffect(this.fallingBlock.getLocation());
         ParticleEffect.PORTAL.display(this.fallingBlock.getLocation(), 0.7F, 0.7F, 0.7F, 25);
         SoundEffect.BLOCK_ANVIL_LAND.playSound(this.fallingBlock.getLocation());
         this.fallingBlock.remove();
      }

      this.fallingBlock = null;
      this.clicked = false;
      this.activated = false;
   }

   private void spawnAnvil(Player player, Location location) {
      FallingBlock fb = location.getWorld().spawnFallingBlock(location.clone().add(0.0, 15.0, 0.0), EnumMaterial.ANVIL.getType(), (byte)0);
      fb.setDropItem(false);
      fb.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      this.fallingBlock = fb;
      Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), new Runnable() {
         @Override
         public void run() {
            SuitThor.this.clearAll();
         }
      }, 28L);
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

         if (this.activated) {
            e.getPlayer()
               .sendMessage(MessageType.SUIT_ABILITY_IS_ACTIVATED.setPlaceholders(e.getPlayer()).replace("{SUIT}", this.getType().getDisplayNameStripColor()));
            e.setCancelled(true);
            return;
         }

         this.clicked = true;
         e.setCancelled(true);
      }
   }

   @EventHandler(priority = EventPriority.LOW)
   public void onBlockChange(EntityChangeBlockEvent event) {
      if (event.getEntityType() == EntityType.FALLING_BLOCK) {
         FallingBlock fb = (FallingBlock)event.getEntity();
         if (fb.hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            event.setCancelled(true);
         }
      }
   }
}
