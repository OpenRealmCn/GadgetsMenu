package com.yapzhenyie.GadgetsMenu.listeners.mysteryvault;

import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVault;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class MysteryVaultBreakListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerBreakMysteryVault(BlockBreakEvent event) {
      if (MysteryVaultManager.vaults().size() != 0) {
         for (MysteryVault vault : MysteryVaultManager.vaults()) {
            if (event.getBlock().getLocation().equals(vault.getLocation())) {
               event.setCancelled(true);
               return;
            }
         }
      }
   }
}
