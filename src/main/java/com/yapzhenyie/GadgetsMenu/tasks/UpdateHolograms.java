package com.yapzhenyie.GadgetsMenu.tasks;

import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVault;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultManager;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultUtils;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class UpdateHolograms implements Runnable {
   @Override
   public void run() {
      synchronized (MysteryVaultManager.vaults()) {
         for (MysteryVault vault : MysteryVaultManager.vaults()) {
            Location location = vault.getLocation();
            if (location.getWorld() == null) {
               vault.removeHolograms();
               Location newLoc = MysteryVaultUtils.getLocation(FileManager.getMysteryVaultFile(), "Mystery-Vaults." + vault.getName() + ".Location");
               vault.updateLocationWithoutSaving(newLoc);
            } else {
               int chunkX = MathUtil.floor(location.getX()) >> 4;
               int chunkZ = MathUtil.floor(location.getZ()) >> 4;
               if (!location.getWorld().isChunkLoaded(chunkX, chunkZ)) {
                  vault.removeHolograms();
               } else {
                  try {
                     vault.createHolograms();
                  } catch (Exception e) {
                     if (Bukkit.getPlayer("OnlyNoobDied") != null) {
                        Bukkit.getPlayer("OnlyNoobDied").sendMessage("exception.");
                     }
                  }
               }
            }
         }
      }
   }
}
