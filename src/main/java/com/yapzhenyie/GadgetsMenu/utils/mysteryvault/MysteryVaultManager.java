package com.yapzhenyie.GadgetsMenu.utils.mysteryvault;

import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;

public class MysteryVaultManager {
   private static final List<MysteryVault> vaults = new ArrayList<>();
   private static ArrayList<MysteryVault> activatedVaults = new ArrayList<>();
   private static final boolean isIndividualHologramEnable = FileManager.getMysteryBoxesFile()
      .getBoolean("Mystery-Boxes.Holograms.Individual-Holograms.Enabled");
   private static final List<String> availableMysteryBoxesHolograms = new ArrayList<>();
   private static String currentAvailableMysteryBoxesContent;
   private static String zeroMysteryBoxesHologram = null;

   public static void loadMysteryVaults() {
      if (FileManager.getMysteryVaultFile().get("Mystery-Vaults") != null) {
         for (String vault : MysteryVaultUtils.getKeys(FileManager.getMysteryVaultFile(), "Mystery-Vaults")) {
            BlockFace blockFace = BlockFace.valueOf(FileManager.getMysteryVaultFile().getString("Mystery-Vaults." + vault + ".BlockFace"));
            Location location = MysteryVaultUtils.getLocation(FileManager.getMysteryVaultFile(), "Mystery-Vaults." + vault + ".Location");
            MysteryVault mysteryVault = new MysteryVault(vault, blockFace, location);
            vaults.add(mysteryVault);
         }
      }
   }

   public static boolean isIndividualHologramEnabled() {
      return isIndividualHologramEnable;
   }

   public static List<String> getAvailableMysteryBoxesHolograms() {
      if (!availableMysteryBoxesHolograms.isEmpty()) {
         return availableMysteryBoxesHolograms;
      }

      for (String holograms : FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Holograms.Individual-Holograms.Available-Mystery-Boxes")) {
         availableMysteryBoxesHolograms.add(ChatUtil.format(holograms));
      }

      return availableMysteryBoxesHolograms;
   }

   public static String getCurrentAvailableMysteryBoxesContent() {
      return currentAvailableMysteryBoxesContent;
   }

   public static void setCurrentAvailableMysteryBoxesContent(String value) {
      currentAvailableMysteryBoxesContent = value;
   }

   public static String getZeroMysteryBoxAvailableHologram() {
      if (zeroMysteryBoxesHologram == null) {
         return zeroMysteryBoxesHologram = ChatUtil.format(
            FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Holograms.Individual-Holograms.Zero-Mystery-Box-Available")
         );
      } else {
         return zeroMysteryBoxesHologram.equals("") ? (zeroMysteryBoxesHologram = ChatUtil.format("&c")) : zeroMysteryBoxesHologram;
      }
   }

   public static void forceRemoveHolograms() {
      vaults.forEach(MysteryVault::removeHolograms);
   }

   public static void forceRemoveIndividualHologram() {
      vaults.forEach(MysteryVault::removeIndividualHologram);
   }

   public static void forceRemoveLootHologram() {
      vaults.forEach(MysteryVault::removeLootHologram);
   }

   public static MysteryVault getVaultByName(String name) {
      for (MysteryVault vault : vaults) {
         if (vault.getName().equalsIgnoreCase(name)) {
            return vault;
         }
      }

      return null;
   }

   public static MysteryVault getVaultByLocation(Location location) {
      for (MysteryVault vault : vaults) {
         if (vault.getLocation().equals(location)) {
            return vault;
         }
      }

      return null;
   }

   public static List<MysteryVault> vaults() {
      return vaults;
   }

   public static ArrayList<MysteryVault> activatedVaults() {
      return activatedVaults;
   }
}
