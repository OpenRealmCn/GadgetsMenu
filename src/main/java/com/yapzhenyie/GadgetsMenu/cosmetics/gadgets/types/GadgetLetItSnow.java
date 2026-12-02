package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.BlockUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.HashMap;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;

public class GadgetLetItSnow extends Gadget {
   private boolean activated = false;
   private HashMap<Location, String> blocks = new HashMap<>();

   public GadgetLetItSnow(UUID uuid) {
      super(uuid, GadgetType.LET_IT_SNOW);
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
      SoundEffect.ENTITY_ZOMBIE_VILLAGER_CURE.playSound(this.getPlayer());
      this.activated = true;
      (new BukkitRunnable() {
            int step = 0;
            int step2 = 25;

            public void run() {
               this.step++;
               this.step2++;
               if (GadgetLetItSnow.this.getPlayer().isOnline()
                  && GadgetsMenu.getPlayerManager(GadgetLetItSnow.this.getPlayer()).getCurrentGadget() != null
                  && GadgetsMenu.getPlayerManager(GadgetLetItSnow.this.getPlayer()).getCurrentGadget().getType() == GadgetLetItSnow.this.getType()) {
                  if (this.step <= 200) {
                     Location snow = GadgetLetItSnow.this.getPlayer().getLocation().clone().add(0.0, 3.0, 0.0);
                     ParticleEffect.SNOW_SHOVEL.display(snow, 2.5F, 2.5F, 2.5F, 10);
                     if (this.step2 == 30) {
                        SoundEffect.WEATHER_RAIN_ABOVE.playSound(GadgetLetItSnow.this.getPlayer());
                        this.step2 = 0;
                     }

                     for (Block block : BlockUtil.getBlocksInRadiusXZ(GadgetLetItSnow.this.getPlayer().getLocation(), 3, false)) {
                        if (block.isLiquid()
                           && (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) || block.getBlockData().getAsString().contains("level=0"))) {
                           EnumMaterial material = EnumMaterial.ICE;
                           if (block.getType() == Material.LAVA || block.getType().toString().toLowerCase().contains("_LAVA")) {
                              material = EnumMaterial.OBSIDIAN;
                           }

                           GadgetLetItSnow.this.setToRestore(GadgetLetItSnow.this.getPlayer(), block, material, 80);
                        }
                     }
                  } else {
                     GadgetLetItSnow.this.clearAll();
                     this.cancel();
                  }
               } else {
                  this.step = 200;
                  GadgetLetItSnow.this.onClear();
                  this.cancel();
               }
            }
         })
         .runTaskTimer(GadgetsMenu.getInstance(), 0L, 1L);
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
      this.forceRestore();
      this.activated = false;
   }

   private void forceRestore() {
      if (!this.blocks.isEmpty()) {
         for (Location loc : this.blocks.keySet()) {
            Block b = loc.getBlock();
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
               try {
                  BlockData blockData = Bukkit.getServer().createBlockData(this.blocks.get(loc));
                  b.setBlockData(blockData);
               } catch (Exception var7) {
               }
            } else {
               String s = this.blocks.get(loc);
               Material m = Material.valueOf(s.split(",")[0]);
               byte d = Byte.valueOf(s.split(",")[1]);
               b.setType(m);
               ReflectionUtils.setData(b, d);
            }

            b.removeMetadata(GadgetsMenu.getInstance().getPluginName(), GadgetsMenu.getInstance());
         }

         this.blocks.clear();
      }
   }

   private void restoreBlock(Player player, Location location) {
      if (this.blocks.containsKey(location)) {
         Block b = location.getBlock();
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
            try {
               BlockData blockData = Bukkit.getServer().createBlockData(this.blocks.get(location));
               b.setBlockData(blockData);
            } catch (Exception var7) {
            }
         } else {
            String s = this.blocks.get(location);
            Material m = Material.valueOf(s.split(",")[0]);
            byte d = Byte.valueOf(s.split(",")[1]);
            b.setType(m);
            ReflectionUtils.setData(b, d);
         }

         b.removeMetadata(GadgetsMenu.getInstance().getPluginName(), GadgetsMenu.getInstance());
         this.blocks.remove(location);
      }
   }

   private void setToRestore(final Player player, final Block block, EnumMaterial material, int tickDelay) {
      if (!this.blocks.containsKey(block.getLocation())) {
         if (block.isLiquid() && !this.blocks.containsKey(block.getLocation()) && !block.hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
               try {
                  this.blocks.put(block.getLocation(), block.getBlockData().getAsString());
               } catch (NoSuchMethodError var7) {
               }
            } else {
               try {
                  this.blocks.put(block.getLocation(), block.getType().toString() + "," + block.getData());
               } catch (NoSuchMethodError var6) {
               }
            }

            block.setType(material.getType());
            block.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
            ParticleEffect.BLOCK_CRACK
               .display(new ParticleEffect.BlockData(material, (byte)0), block.getLocation().clone().add(0.0, 0.8, 0.0), 0.15F, 0.15F, 0.15F, 1.0F, 3);
            ParticleEffect.SNOWBALL.display(block.getLocation(), 0.7F, 0.7F, 0.7F, 1.0F, 10);
            Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), new Runnable() {
               @Override
               public void run() {
                  GadgetLetItSnow.this.restoreBlock(player, block.getLocation());
               }
            }, tickDelay);
         }
      }
   }
}
