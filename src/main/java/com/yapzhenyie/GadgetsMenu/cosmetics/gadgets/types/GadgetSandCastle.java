package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.BlockUtil;
import com.yapzhenyie.GadgetsMenu.utils.CuboID;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;

public class GadgetSandCastle extends Gadget {
   private boolean activated = false;
   private ArrayList<ArmorStand> armorstands = new ArrayList<>();
   private HashMap<Location, String> blocks = new HashMap<>();
   private Location centerLocation;
   private double lY = 0.0;
   private static double distance = 0.435;
   private static double locY = -2.0;

   public GadgetSandCastle(UUID uuid) {
      super(uuid, GadgetType.SAND_CASTLE);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.GADGET_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{GADGET}", this.getType().getDisplayNameStripColor()));
         return false;
      }

      if (!this.getPlayer().isOnGround()) {
         MessageType.NOT_ON_GROUND.send(this.getPlayer());
         return false;
      }

      Location loc1 = this.getPlayer().getLocation().clone().add(1.0, 0.0, 0.0);
      Location loc2 = this.getPlayer().getLocation().clone().add(3.0, 2.0, -3.0);
      Location sandFloorLoc1 = this.getPlayer().getLocation().clone().add(1.0, -1.0, 0.0);
      Location sandFloorLoc2 = this.getPlayer().getLocation().clone().add(3.0, -1.0, -3.0);
      Location underSandFloorLoc1 = this.getPlayer().getLocation().clone().add(1.0, -2.0, 0.0);
      Location underSandFloorLoc2 = this.getPlayer().getLocation().clone().add(3.0, -2.0, -3.0);
      CuboID cuboid = new CuboID(loc1, loc2);
      CuboID cuboid2 = new CuboID(sandFloorLoc1, sandFloorLoc2);
      CuboID cuboid3 = new CuboID(underSandFloorLoc1, underSandFloorLoc2);
      if (!cuboid.isEmpty()) {
         MessageType.NOT_ENOUGH_SPACE.send(this.getPlayer());
         return false;
      }

      for (Block block : cuboid2.getBlocks()) {
         if (block.hasMetadata(GadgetsMenu.getInstance().getPluginName())) {
            MessageType.GADGET_ACTIVATED_IN_SAME_AREA.send(this.getPlayer());
            return false;
         }

         if (block.isLiquid()
            || block.getType().toString().toLowerCase().contains("sapling")
            || block.getType() == EnumMaterial.TORCH.getType()
            || block.getType() == EnumMaterial.FIRE.getType()
            || block.getType() == EnumMaterial.LEVER.getType()
            || block.getType().toString().toLowerCase().contains("plate")
            || block.getType().toString().toLowerCase().contains("redstone_torch")
            || block.getType() == EnumMaterial.SNOW.getType()
            || block.getType() == EnumMaterial.CACTUS.getType()
            || block.getType().toString().toLowerCase().contains("sugar_cane_block")
            || block.getType() == EnumMaterial.SUGAR_CANE.getType()
            || block.getType().toString().toLowerCase().contains("cake_block")
            || block.getType() == EnumMaterial.CAKE.getType()
            || block.getType() == EnumMaterial.PUMPKIN_STEM.getType()
            || block.getType() == EnumMaterial.MELON_STEM.getType()
            || block.getType() == EnumMaterial.MUSHROOM_STEM.getType()
            || block.getType() == EnumMaterial.VINE.getType()
            || block.getType() == EnumMaterial.NETHER_WART.getType()
            || block.getType().toString().toLowerCase().contains("carpet")
            || block.getType().toString().toLowerCase().contains("double_plant")
            || block.getType() == EnumMaterial.LILY_PAD.getType()
            || block.getType() == EnumMaterial.LILAC.getType()
            || block.getType() == EnumMaterial.PEONY.getType()
            || block.getType() == EnumMaterial.ROSE_BUSH.getType()
            || block.getType() == EnumMaterial.TALL_GRASS.getType()
            || block.getType() == EnumMaterial.LARGE_FERN.getType()
            || block.getType() == EnumMaterial.SUNFLOWER.getType()
            || block.getType().toString().toLowerCase().contains("long_grass")
            || block.getType() == EnumMaterial.SHORT_GRASS.getType()
            || block.getType() == EnumMaterial.FERN.getType()
            || block.getType() == EnumMaterial.DEAD_BUSH.getType()
            || block.getType() == EnumMaterial.DANDELION.getType()
            || block.getType().toString().toLowerCase().contains("tulip")
            || block.getType().toString().toLowerCase().contains("red_rose")
            || block.getType() == EnumMaterial.RED_MUSHROOM.getType()
            || block.getType() == EnumMaterial.BROWN_MUSHROOM.getType()
            || block.getType() == EnumMaterial.FLOWER_POT.getType()
            || block.getType().toString().toLowerCase().contains("flower_pot_item")
            || block.getType().toString().toLowerCase().contains("potted_")
            || block.getType() == EnumMaterial.CARROT.getType()
            || block.getType() == EnumMaterial.CARROTS.getType()
            || block.getType() == EnumMaterial.POTATO.getType()
            || block.getType() == EnumMaterial.POTATOES.getType()
            || block.getType().toString().toLowerCase().contains("_button")
            || block.getType().toString().toLowerCase().contains("sign")
            || block.getType() == EnumMaterial.TRIPWIRE_HOOK.getType()
            || block.getType() == EnumMaterial.TRIPWIRE.getType()
            || block.getType() == EnumMaterial.REDSTONE_WIRE.getType()
            || block.getType() == EnumMaterial.WHEAT.getType()
            || block.getType().toString().toLowerCase().contains("skull")
            || block.getType().toString().toLowerCase().contains("head")
            || block.getType() == EnumMaterial.LADDER.getType()
            || block.getType() == EnumMaterial.FARMLAND.getType()
            || block.getType() == EnumMaterial.COBWEB.getType()
            || BlockUtil.isItemFrame(block)
            || BlockUtil.isCocoaBlock(block)) {
            MessageType.NOT_ON_FLAT_GROUND.send(this.getPlayer());
            return false;
         }
      }

      for (Block block : cuboid3.getBlocks()) {
         if (block.isLiquid()
            || block.isEmpty()
            || block.getType().toString().toLowerCase().contains("sapling")
            || block.getType() == EnumMaterial.TORCH.getType()
            || block.getType() == EnumMaterial.FIRE.getType()
            || block.getType() == EnumMaterial.LEVER.getType()
            || block.getType().toString().toLowerCase().contains("plate")
            || block.getType().toString().toLowerCase().contains("redstone_torch")
            || block.getType() == EnumMaterial.SNOW.getType()
            || block.getType() == EnumMaterial.CACTUS.getType()
            || block.getType().toString().toLowerCase().contains("sugar_cane_block")
            || block.getType() == EnumMaterial.SUGAR_CANE.getType()
            || block.getType().toString().toLowerCase().contains("cake_block")
            || block.getType() == EnumMaterial.CAKE.getType()
            || block.getType() == EnumMaterial.PUMPKIN_STEM.getType()
            || block.getType() == EnumMaterial.MELON_STEM.getType()
            || block.getType() == EnumMaterial.MUSHROOM_STEM.getType()
            || block.getType() == EnumMaterial.VINE.getType()
            || block.getType() == EnumMaterial.NETHER_WART.getType()
            || block.getType().toString().toLowerCase().contains("carpet")
            || block.getType().toString().toLowerCase().contains("double_plant")
            || block.getType() == EnumMaterial.LILY_PAD.getType()
            || block.getType() == EnumMaterial.LILAC.getType()
            || block.getType() == EnumMaterial.PEONY.getType()
            || block.getType() == EnumMaterial.ROSE_BUSH.getType()
            || block.getType() == EnumMaterial.TALL_GRASS.getType()
            || block.getType() == EnumMaterial.LARGE_FERN.getType()
            || block.getType() == EnumMaterial.SUNFLOWER.getType()
            || block.getType().toString().toLowerCase().contains("long_grass")
            || block.getType() == EnumMaterial.SHORT_GRASS.getType()
            || block.getType() == EnumMaterial.FERN.getType()
            || block.getType() == EnumMaterial.DEAD_BUSH.getType()
            || block.getType() == EnumMaterial.DANDELION.getType()
            || block.getType().toString().toLowerCase().contains("tulip")
            || block.getType().toString().toLowerCase().contains("red_rose")
            || block.getType() == EnumMaterial.RED_MUSHROOM.getType()
            || block.getType() == EnumMaterial.BROWN_MUSHROOM.getType()
            || block.getType() == EnumMaterial.FLOWER_POT.getType()
            || block.getType().toString().toLowerCase().contains("flower_pot_item")
            || block.getType().toString().toLowerCase().contains("potted_")
            || block.getType() == EnumMaterial.CARROT.getType()
            || block.getType() == EnumMaterial.CARROTS.getType()
            || block.getType() == EnumMaterial.POTATO.getType()
            || block.getType() == EnumMaterial.POTATOES.getType()
            || block.getType().toString().toLowerCase().contains("_button")
            || block.getType().toString().toLowerCase().contains("sign")
            || block.getType() == EnumMaterial.TRIPWIRE_HOOK.getType()
            || block.getType() == EnumMaterial.TRIPWIRE.getType()
            || block.getType() == EnumMaterial.REDSTONE_WIRE.getType()
            || block.getType() == EnumMaterial.WHEAT.getType()
            || block.getType().toString().toLowerCase().contains("skull")
            || block.getType().toString().toLowerCase().contains("head")
            || block.getType() == EnumMaterial.LADDER.getType()
            || block.getType() == EnumMaterial.FARMLAND.getType()
            || block.getType() == EnumMaterial.COBWEB.getType()
            || BlockUtil.isItemFrame(block)
            || BlockUtil.isCocoaBlock(block)) {
            MessageType.STAND_ON_TWO_BLOCKS_HIGH.send(this.getPlayer());
            return false;
         }
      }

      return true;
   }

   @Override
   public void onClick() {
      this.centerLocation = this.getPlayer().getLocation().getBlock().getLocation().add(1.2, 0.0, -1.0).clone();
      this.centerLocation.setYaw(-90.0F);
      Location teleportLoc = this.getPlayer().getLocation().getBlock().getLocation().clone().add(0.5, 0.0, -1.0);
      teleportLoc.setYaw(-90.0F);
      teleportLoc.setPitch(this.getPlayer().getLocation().getPitch());
      this.getPlayer().teleport(teleportLoc);

      for (int i = 0; i <= 2; i++) {
         this.setBlock(this.getLocation(i, -1, 1), EnumMaterial.SAND, (byte)0);
         this.setBlock(this.getLocation(i, -1, 0), EnumMaterial.SAND, (byte)0);
         this.setBlock(this.getLocation(i, -1, -1), EnumMaterial.SAND, (byte)0);
         this.setBlock(this.getLocation(i, -1, -2), EnumMaterial.SAND, (byte)0);
      }

      for (int x = 1; x <= 5; x += 4) {
         for (int z = -3; z <= 3; z += 2) {
            ArmorStand as = (ArmorStand)this.getPlayer()
               .getWorld()
               .spawnEntity(this.centerLocation.clone().add(distance * x, locY, distance * z), EntityType.ARMOR_STAND);
            as.setVisible(false);
            as.setGravity(false);
            as.setSmall(true);
            as.setArms(false);
            as.setBasePlate(false);
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
               as.setSilent(true);
            }

            try {
               as.setMarker(false);
               as.setCollidable(false);
            } catch (NoSuchMethodError var10) {
            }

            as.setHelmet(new ItemStack(Material.SAND));
            as.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
            this.armorstands.add(as);
         }
      }

      for (int z = -3; z <= 3; z += 6) {
         ArmorStand as = (ArmorStand)this.getPlayer()
            .getWorld()
            .spawnEntity(this.centerLocation.clone().add(distance * 3.0, locY, distance * z), EntityType.ARMOR_STAND);
         as.setVisible(false);
         as.setGravity(false);
         as.setSmall(true);
         as.setArms(false);
         as.setBasePlate(false);
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
            as.setSilent(true);
         }

         try {
            as.setMarker(false);
            as.setCollidable(false);
         } catch (NoSuchMethodError var9) {
         }

         as.setHelmet(new ItemStack(Material.SAND));
         as.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
         this.armorstands.add(as);
      }

      for (int x = 1; x <= 5; x += 4) {
         for (int y = 1; y <= 2; y++) {
            for (int z = -3; z <= 3; z++) {
               ArmorStand as = (ArmorStand)this.getPlayer()
                  .getWorld()
                  .spawnEntity(this.centerLocation.clone().add(distance * x, locY + -y * distance, distance * z), EntityType.ARMOR_STAND);
               as.setVisible(false);
               as.setGravity(false);
               as.setSmall(true);
               as.setArms(false);
               as.setBasePlate(false);
               if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
                  as.setSilent(true);
               }

               try {
                  as.setMarker(false);
                  as.setCollidable(false);
               } catch (NoSuchMethodError var8) {
               }

               as.setHelmet(new ItemStack(Material.SAND));
               as.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
               this.armorstands.add(as);
            }
         }
      }

      for (int x = 2; x <= 4; x++) {
         for (int y = 1; y <= 2; y++) {
            for (int z = -3; z <= 3; z += 6) {
               ArmorStand as = (ArmorStand)this.getPlayer()
                  .getWorld()
                  .spawnEntity(this.centerLocation.clone().add(x * distance, locY + -y * distance, distance * z), EntityType.ARMOR_STAND);
               as.setVisible(false);
               as.setGravity(false);
               as.setSmall(true);
               as.setArms(false);
               as.setBasePlate(false);
               if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
                  as.setSilent(true);
               }

               try {
                  as.setMarker(false);
                  as.setCollidable(false);
               } catch (NoSuchMethodError var7) {
               }

               as.setHelmet(new ItemStack(Material.SAND));
               as.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
               this.armorstands.add(as);
            }
         }
      }

      Bukkit.getScheduler()
         .runTaskLater(
            GadgetsMenu.getInstance(),
            () -> {
               if (this.getPlayer().isOnline()
                  && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget() != null
                  && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget().getType() == this.getType()
                  && this.activated) {
                  this.clearAll();
               }
            },
            300L
         );
      this.activated = true;
   }

   @Override
   public void onUpdate() {
      if (this.activated) {
         (new BukkitRunnable() {
               public void run() {
                  if (GadgetSandCastle.this.getPlayer().isOnline()
                     && GadgetsMenu.getPlayerManager(GadgetSandCastle.this.getPlayer()).getCurrentGadget() != null
                     && GadgetsMenu.getPlayerManager(GadgetSandCastle.this.getPlayer()).getCurrentGadget().getType() == GadgetSandCastle.this.getType()
                     && GadgetSandCastle.this.activated) {
                     if (GadgetSandCastle.this.lY < 2.1) {
                        for (ArmorStand as : GadgetSandCastle.this.armorstands) {
                           Location loc = as.getLocation().clone();
                           if (GadgetSandCastle.this.lY == 0.0) {
                              loc.setY(loc.getY() + 0.6);
                           } else {
                              loc.setY(loc.getY() + 0.0375);
                           }

                           loc.setYaw(0.0F);
                           as.teleport(loc);
                        }

                        if (GadgetSandCastle.this.lY == 0.0) {
                           GadgetSandCastle.this.lY += 0.6;
                        } else {
                           GadgetSandCastle.this.lY += 0.0375;
                        }
                     }
                  } else {
                     this.cancel();
                  }
               }
            })
            .runTask(GadgetsMenu.getInstance());
      }
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      for (Location location : this.blocks.keySet()) {
         Block b = location.clone().getBlock();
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
      }

      this.blocks.clear();

      for (ArmorStand as : this.armorstands) {
         if (as.isValid()) {
            as.remove();
         }
      }

      this.armorstands.clear();
      this.centerLocation = null;
      this.lY = 0.0;
      this.activated = false;
   }

   private void setBlock(Block block, EnumMaterial material, byte data) {
      if (!this.blocks.containsKey(block.getLocation())) {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
            try {
               this.blocks.put(block.getLocation(), block.getBlockData().getAsString());
            } catch (NoSuchMethodError var6) {
            }
         } else {
            try {
               this.blocks.put(block.getLocation(), block.getType().toString() + "," + block.getData());
            } catch (NoSuchMethodError var5) {
            }
         }

         block.setType(material.getType());
         ReflectionUtils.setData(block, data);
         block.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      }
   }

   private Block getLocation(int x, int y, int z) {
      return this.centerLocation.getBlock().getRelative(x, y, z);
   }
}
