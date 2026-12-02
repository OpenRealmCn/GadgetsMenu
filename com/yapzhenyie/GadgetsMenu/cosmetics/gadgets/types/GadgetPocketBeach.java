package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.BlockUtil;
import com.yapzhenyie.GadgetsMenu.utils.CuboID;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.HeadUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.HashMap;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.EulerAngle;

public class GadgetPocketBeach extends Gadget {
   private boolean activated = false;
   private HashMap<Location, String> blocks = new HashMap<>();
   private Location centerLocation;
   private ArmorStand armorstand;
   private Entity arrow;

   public GadgetPocketBeach(UUID uuid) {
      super(uuid, GadgetType.POCKET_BEACH);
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

      Location loc1 = this.getPlayer().getLocation().clone().add(-1.0, 0.0, -1.0);
      Location loc2 = this.getPlayer().getLocation().clone().add(2.0, 4.0, 2.0);
      Location sandFloorLoc1 = this.getPlayer().getLocation().clone().add(-1.0, -1.0, -1.0);
      Location sandFloorLoc2 = this.getPlayer().getLocation().clone().add(2.0, -1.0, 2.0);
      Location underSandFloorLoc1 = this.getPlayer().getLocation().clone().add(-1.0, -2.0, -1.0);
      Location underSandFloorLoc2 = this.getPlayer().getLocation().clone().add(2.0, -2.0, 2.0);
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
            || block.getType() == EnumMaterial.SPAWNER.getType()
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
            || block.getType() == EnumMaterial.POTATO.getType()
            || block.getType().toString().toLowerCase().contains("_button")
            || block.getType().toString().toLowerCase().contains("sign")
            || block.getType() == EnumMaterial.SPAWNER.getType()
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
      this.centerLocation = this.getPlayer().getLocation().getBlock().getLocation().clone();
      this.arrow = this.getPlayer().getWorld().spawnEntity(this.centerLocation.clone().add(0.5, 0.0, 0.5), EntityType.ARROW);
      this.arrow.setPassenger(this.getPlayer());

      for (int i = -1; i <= 2; i++) {
         this.setBlock(this.getLocation(i, -1, -1), EnumMaterial.SAND, false, (byte)0);
         this.setBlock(this.getLocation(i, -1, 0), EnumMaterial.SAND, false, (byte)0);
         this.setBlock(this.getLocation(i, -1, 1), EnumMaterial.SAND, false, (byte)0);
         this.setBlock(this.getLocation(i, -1, 2), EnumMaterial.SAND, false, (byte)0);
      }

      this.setBlock(this.getLocation(0, 0, 1), EnumMaterial.OAK_FENCE, false, (byte)0);
      this.setBlock(this.getLocation(0, 1, 1), EnumMaterial.OAK_FENCE, false, (byte)0);
      this.setBlock(this.getLocation(0, 0, 0), EnumMaterial.RED_SANDSTONE_STAIRS, true, (byte)1);
      this.setBlock(this.getLocation(1, 0, 0), EnumMaterial.RED_SANDSTONE_SLAB, false, (byte)0);

      try {
         this.arrow.setGravity(false);
      } catch (NoSuchMethodError var4) {
      }

      this.setBlock(this.getLocation(0, 2, 1), EnumMaterial.RED_WOOL, false, (byte)14);
      this.setBlock(this.getLocation(0, 3, 1), EnumMaterial.RED_WOOL, false, (byte)14);
      this.setBlock(this.getLocation(1, 2, 1), EnumMaterial.RED_WOOL, false, (byte)14);
      this.setBlock(this.getLocation(-1, 2, 1), EnumMaterial.RED_WOOL, false, (byte)14);
      this.setBlock(this.getLocation(0, 2, 2), EnumMaterial.RED_WOOL, false, (byte)14);
      this.setBlock(this.getLocation(0, 2, 0), EnumMaterial.RED_WOOL, false, (byte)14);
      ArmorStand as = (ArmorStand)this.getPlayer().getWorld().spawnEntity(this.centerLocation.clone().add(2.5, -0.7, 1.5), EntityType.ARMOR_STAND);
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
      } catch (NoSuchMethodError var3) {
      }

      as.setHeadPose(new EulerAngle(0.0, 0.34906585, 0.0));
      as.setHelmet(this.getBeachball());
      as.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      this.armorstand = as;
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
            400L
         );
      this.activated = true;
   }

   @Override
   public void onUpdate() {
      if (this.activated) {
         Bukkit.getScheduler()
            .runTask(
               GadgetsMenu.getInstance(),
               () -> {
                  if (this.getPlayer().isOnline()
                     && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget() != null
                     && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget().getType() == this.getType()
                     && this.activated) {
                     ParticleEffect.DRIP_WATER.display(this.centerLocation.clone().add(1.0, 0.0, 1.0), 0.6F, 0.12F, 0.6F, 0.25F, 2);
                     if (this.arrow != null && this.arrow.isValid() && this.arrow.getPassenger() == null) {
                        this.arrow.setPassenger(this.getPlayer());
                     }
                  }
               }
            );
      }
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      this.activated = false;

      for (Location location : this.blocks.keySet()) {
         Block b = location.clone().getBlock();
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
            try {
               BlockData blockData = Bukkit.getServer().createBlockData(this.blocks.get(location));
               b.setBlockData(blockData);
            } catch (NoSuchMethodError var7) {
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
      this.centerLocation = null;
      if (this.armorstand != null) {
         this.armorstand.remove();
      }

      this.armorstand = null;
      if (this.arrow != null) {
         this.arrow.setPassenger(null);
         this.arrow.remove();
      }

      this.arrow = null;
   }

   private ItemStack getBeachball() {
      ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
      SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
      String textureURL = "http://textures.minecraft.net/texture/5a5ab05ea254c32e3c48f3fdcf9fd9d77d3cba04e6b5ec2e68b3cbdcfac3fd";
      HeadUtil.formatSkull(skullMeta, textureURL);
      head.setItemMeta(skullMeta);
      return head;
   }

   private void setBlock(Block block, EnumMaterial material, boolean changeFacing, byte facing) {
      if (!this.blocks.containsKey(block.getLocation())) {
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
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
            if (changeFacing) {
               BlockData blockData = block.getBlockData();
               ((Directional)blockData).setFacing(BlockUtil.getBlockFace(facing));
               block.setBlockData(blockData);
            }
         } else {
            ReflectionUtils.setData(block, changeFacing ? facing : material.getData());
         }

         block.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      }
   }

   private Block getLocation(int x, int y, int z) {
      return this.centerLocation.getBlock().getRelative(x, y, z);
   }
}
