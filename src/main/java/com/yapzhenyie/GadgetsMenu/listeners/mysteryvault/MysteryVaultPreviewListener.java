package com.yapzhenyie.GadgetsMenu.listeners.mysteryvault;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.api.event.mysteryvault.MysteryVaultPreviewEvent;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVault;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultManager;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class MysteryVaultPreviewListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerPreviewMysteryVault(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      Block block = event.getClickedBlock();
      if (event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
         if (MysteryVaultManager.vaults().size() != 0) {
            for (MysteryVault vault : MysteryVaultManager.vaults()) {
               if (block.getLocation().equals(vault.getLocation())) {
                  MysteryVaultPreviewEvent mysteryVaultPreviewEvent = new MysteryVaultPreviewEvent(player, vault);
                  Bukkit.getServer().getPluginManager().callEvent(mysteryVaultPreviewEvent);
                  if (mysteryVaultPreviewEvent.isCancelled()) {
                     event.setCancelled(true);
                     return;
                  }

                  if (GadgetsMenu.getPlayerManager(player).isOpeningMysteryBox()) {
                     MessageType.CAN_ONLY_OPEN_ONE_MYSTERY_BOX.send(player);
                     player.closeInventory();
                     event.setCancelled(true);
                     return;
                  }

                  GadgetsMenu.getPlayerManager(player).openMysteryVaultMenu(1);
                  GadgetsMenu.getPlayerManager(player).setSelectedMysteryVault(vault);
                  event.setCancelled(true);
                  return;
               }
            }
         }
      }
   }
}
