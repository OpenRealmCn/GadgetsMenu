package com.yapzhenyie.GadgetsMenu.utils.mysteryvault;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.hook.hologram.IHologramHook;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxesMessages;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;

public class MysteryVault {
   private static final IHologramHook hologramHook = GadgetsMenu.getHologramHook();
   private String name;
   private Location location;
   private BlockFace blockFace;
   private ArrayList<NMSArmorStand> holograms = new ArrayList<>();
   private boolean displayIndividualHologram = false;
   private String individualHologramId;
   private NMSArmorStand lootHologram;
   private boolean activated = false;

   public MysteryVault(String name, BlockFace blockFace, Location location) {
      if (MysteryVaultManager.vaults().contains(this)) {
         throw new IllegalArgumentException("This mystery vault already exists!");
      }

      Validate.isTrue(name != null && !name.isEmpty(), "The name can not be null or empty!");
      Validate.notNull(blockFace, "BlockFace can not be null!");
      Validate.notNull(location, "Location can not be null!");
      this.name = name;
      this.blockFace = blockFace;
      this.location = location;
      if (hologramHook != null) {
         this.displayIndividualHologram = true;
      }
   }

   public void saveToDatabase() {
      for (MysteryVault vault : MysteryVaultManager.vaults()) {
         if (vault.getName().equalsIgnoreCase(this.name)) {
            throw new IllegalArgumentException("Mystery vault with that name already exists!");
         }

         if (vault.getLocation().equals(this.location)) {
            throw new IllegalArgumentException("You have already created mystery vault at this location!");
         }
      }

      try {
         FileManager.getMysteryVaultFile().set("Mystery-Vaults." + this.name + ".BlockFace", this.blockFace.toString());
         MysteryVaultUtils.saveLocation(this.location, FileManager.getMysteryVaultFile().createSection("Mystery-Vaults." + this.name + ".Location"));
         MysteryVaultManager.vaults().add(this);
         FileManager.getMysteryVaultFile().save();
      } catch (Exception e) {
         LoggerManager.printLog(MessageType.ERROR.getFormatMessage());
         e.printStackTrace();
      }
   }

   public void updateLocation(BlockFace blockFace, Location location) {
      Validate.notNull(blockFace, "BlockFace can not be null!");
      Validate.notNull(location, "Location can not be null!");

      try {
         this.blockFace = blockFace;
         this.location = location;
         FileManager.getMysteryVaultFile().set("Mystery-Vaults." + this.name + ".BlockFace", blockFace.toString());
         MysteryVaultUtils.saveLocation(location, FileManager.getMysteryVaultFile().createSection("Mystery-Vaults." + this.name + ".Location"));
         FileManager.getMysteryVaultFile().save();
      } catch (Exception e) {
         LoggerManager.printLog(MessageType.ERROR.getFormatMessage());
         e.printStackTrace();
      }
   }

   public void updateLocationWithoutSaving(Location location) {
      Validate.notNull(location, "Location can not be null!");

      try {
         this.location = location;
      } catch (Exception e) {
         LoggerManager.printLog(MessageType.ERROR.getFormatMessage());
         e.printStackTrace();
      }
   }

   public boolean delete() {
      if (FileManager.getMysteryVaultFile().get("Mystery-Vaults." + this.name) == null) {
         return false;
      }

      if (!MysteryVaultManager.vaults().contains(this)) {
         return false;
      }

      try {
         this.removeHolograms();
         this.removeLootHologram();
         this.removeIndividualHologram();
         MysteryVaultManager.vaults().remove(this);
         FileManager.getMysteryVaultFile().set("Mystery-Vaults." + this.name, null);
         return true;
      } catch (Exception e) {
         LoggerManager.printLog(MessageType.ERROR.getFormatMessage());
         e.printStackTrace();
         return false;
      }
   }

   public String getName() {
      return this.name;
   }

   public BlockFace getBlockFace() {
      return this.blockFace;
   }

   public Location getLocation() {
      return this.location;
   }

   public void createHolograms() {
      if (!this.holograms.isEmpty()) {
         if (this.holograms.get(0) != null && this.holograms.get(0).isDeadNMS()) {
            NMSArmorStand hologram1 = GadgetsMenu.getNMSManager()
               .spawnNMSArmorStand(
                  this.location.getWorld(),
                  this.location.getX() + 0.5,
                  this.location.getY() + MysteryVault.EnumHologramOffsetHeight.getAdditionY() + 0.24,
                  this.location.getZ() + 0.5,
                  MysteryBoxesMessages.hologramLineOne
               );
            this.holograms.set(0, hologram1);
         }

         if (this.holograms.get(1) != null && this.holograms.get(1).isDeadNMS()) {
            NMSArmorStand hologram2 = GadgetsMenu.getNMSManager()
               .spawnNMSArmorStand(
                  this.location.getWorld(),
                  this.location.getX() + 0.5,
                  this.location.getY() + MysteryVault.EnumHologramOffsetHeight.getAdditionY(),
                  this.location.getZ() + 0.5,
                  MysteryBoxesMessages.hologramLineTwo
               );
            this.holograms.set(1, hologram2);
         }
      } else {
         NMSArmorStand hologram1 = GadgetsMenu.getNMSManager()
            .spawnNMSArmorStand(
               this.location.getWorld(),
               this.location.getX() + 0.5,
               this.location.getY() + MysteryVault.EnumHologramOffsetHeight.getAdditionY() + 0.24,
               this.location.getZ() + 0.5,
               MysteryBoxesMessages.hologramLineOne
            );
         NMSArmorStand hologram2 = GadgetsMenu.getNMSManager()
            .spawnNMSArmorStand(
               this.location.getWorld(),
               this.location.getX() + 0.5,
               this.location.getY() + MysteryVault.EnumHologramOffsetHeight.getAdditionY(),
               this.location.getZ() + 0.5,
               MysteryBoxesMessages.hologramLineTwo
            );
         this.holograms.add(hologram1);
         this.holograms.add(hologram2);
      }
   }

   public void removeHolograms() {
      for (NMSArmorStand armorStand : this.holograms) {
         if (!armorStand.isDeadNMS()) {
            armorStand.killEntityNMS();
         }
      }
   }

   public List<String> getHolograms() {
      List<String> holograms = new ArrayList<>();

      for (NMSArmorStand armorStand : this.holograms) {
         holograms.add(armorStand.getCustomNameNMS());
      }

      return holograms;
   }

   public void createIndividualHologram() {
      if (this.individualHologramId != null && hologramHook.isHologramExists(this.individualHologramId)) {
         hologramHook.destroy(this.individualHologramId);
      }

      if (this.displayIndividualHologram) {
         if (MysteryVaultManager.isIndividualHologramEnabled()) {
            String hologramId = hologramHook.createHologram(
               new Location(
                  this.location.getWorld(),
                  this.location.getX() + 0.5,
                  this.location.getY() + MysteryVault.EnumHologramOffsetHeight.getIndividualHologramOffsetHeight() + 1.05,
                  this.location.getZ() + 0.5
               ),
               Arrays.asList("%gadgetsmenu_internal_mystery_vault_hologram%")
            );
            this.individualHologramId = hologramId;
         }
      }
   }

   public void refreshIndividualHologram() {
      if (this.displayIndividualHologram) {
         if (MysteryVaultManager.isIndividualHologramEnabled()) {
            if (this.individualHologramId == null) {
               this.createIndividualHologram();
            }
         }
      }
   }

   public void removeIndividualHologram() {
      if (this.individualHologramId != null && hologramHook.isHologramExists(this.individualHologramId)) {
         hologramHook.destroy(this.individualHologramId);
         this.individualHologramId = null;
      }
   }

   public boolean displayIndividualHologram() {
      return this.displayIndividualHologram;
   }

   public void enableIndividualHologram(boolean enable) {
      if (this.displayIndividualHologram) {
         if (!enable) {
            this.displayIndividualHologram = false;
            this.removeIndividualHologram();
         }
      } else if (enable) {
         this.displayIndividualHologram = true;
         this.createIndividualHologram();
      }
   }

   public void createLootHologram(String name) {
      this.removeLootHologram();
      double addY = MysteryVault.EnumHologramOffsetHeight.getAdditionY() + 0.86;
      if (!this.displayIndividualHologram || !MysteryVaultManager.isIndividualHologramEnabled()) {
         addY = MysteryVault.EnumHologramOffsetHeight.getAdditionY() + 0.55;
      }

      NMSArmorStand lootHologram = GadgetsMenu.getNMSManager()
         .spawnNMSArmorStand(
            this.location.getWorld(), this.location.getX() + 0.5, this.location.getY() + addY, this.location.getZ() + 0.5, name == null ? "&cERROR" : name
         );
      this.lootHologram = lootHologram;
   }

   public void removeLootHologram() {
      if (this.lootHologram != null) {
         if (!this.lootHologram.isDeadNMS()) {
            this.lootHologram.killEntityNMS();
         }

         this.lootHologram = null;
      }
   }

   public void removeLootHologram(int delay) {
      Bukkit.getServer().getScheduler().runTaskLaterAsynchronously(GadgetsMenu.getInstance(), () -> {
         if (!this.activated) {
            if (this.lootHologram != null) {
               Bukkit.getServer().getScheduler().runTask(GadgetsMenu.getInstance(), () -> {
                  if (!this.lootHologram.isDeadNMS()) {
                     this.lootHologram.killEntityNMS();
                  }

                  this.lootHologram = null;
               });
            }
         }
      }, delay * 20);
   }

   public boolean isActivated() {
      return this.activated;
   }

   public void setActivate(boolean activate) {
      this.activated = activate;
   }

   private enum EnumHologramOffsetHeight {
      v1_8(0.26, 8),
      v1_9(1.14, 9),
      v1_10(1.14, 10);

      private double increment = 1.21;
      private int requiredVersion;
      private static double incrementY;
      private static Double individualHologramOffsetHeight;

      EnumHologramOffsetHeight(double increment, int requiredVersion) {
         this.increment = increment;
         this.requiredVersion = requiredVersion;
      }

      public double getIncrement() {
         return this.increment;
      }

      public int getRequiredVersion() {
         return this.requiredVersion;
      }

      public static double getAdditionY() {
         if (incrementY != 0.0) {
            return incrementY;
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Holograms.Hologram-Height") != null) {
            return incrementY = FileManager.getMysteryBoxesFile().getDouble("Mystery-Boxes.Holograms.Hologram-Height");
         }

         for (MysteryVault.EnumHologramOffsetHeight addition : values()) {
            if (addition.getRequiredVersion() == ServerVersion.getCurrentServerVersion().getVersionNumber()) {
               incrementY = addition.getIncrement();
               break;
            }
         }

         if (incrementY == 0.0) {
            incrementY = 1.21;
         }

         FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Holograms.Hologram-Height", incrementY);
         return incrementY;
      }

      public static double getIndividualHologramOffsetHeight() {
         if (individualHologramOffsetHeight == null) {
            individualHologramOffsetHeight = FileManager.getMysteryBoxesFile()
               .getOrPopulate("Mystery-Boxes.Holograms.Individual-Holograms", "Offset-Height", 1.21);
         }
         return individualHologramOffsetHeight;
      }
   }
}
