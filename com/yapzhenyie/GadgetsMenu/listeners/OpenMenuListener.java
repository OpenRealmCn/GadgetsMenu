package com.yapzhenyie.GadgetsMenu.listeners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.menu.menus.MainMenu;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumClickType;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventoryView;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class OpenMenuListener implements Listener {
   @EventHandler
   public void onPlayerOpenMenu(PlayerInteractEvent event) {
      Player player = event.getPlayer();
      if (event.getAction() == Action.LEFT_CLICK_AIR
         || event.getAction() == Action.LEFT_CLICK_BLOCK
         || event.getAction() == Action.RIGHT_CLICK_AIR
         || event.getAction() == Action.RIGHT_CLICK_BLOCK) {
         if (player.getItemInHand() != null && player.getItemInHand().getItemMeta() != null && player.getItemInHand().getItemMeta().getDisplayName() != null) {
            if (player.getOpenInventory() != null
               && (VersionInventoryView.getTitle(player) == null || VersionInventoryView.getTitle(player).toLowerCase().contains("crafting"))) {
               if (GadgetsMenu.getNMSManager().hasNBTTag(player.getItemInHand(), "Menu_Selector")) {
                  if (GadgetsMenu.getGadgetsMenuData().getMenuSelectorClickType() == EnumClickType.LEFT
                     && event.getAction() != Action.LEFT_CLICK_AIR
                     && event.getAction() != Action.LEFT_CLICK_BLOCK) {
                     player.updateInventory();
                     event.setCancelled(true);
                     return;
                  }

                  if (GadgetsMenu.getGadgetsMenuData().getMenuSelectorClickType() == EnumClickType.RIGHT
                     && event.getAction() != Action.RIGHT_CLICK_AIR
                     && event.getAction() != Action.RIGHT_CLICK_BLOCK) {
                     player.updateInventory();
                     event.setCancelled(true);
                     return;
                  }

                  PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
                  if (!WorldUtils.isWorldEnabled(player, true)) {
                     pManager.removeMenuSelector();
                     event.setCancelled(true);
                     player.updateInventory();
                     return;
                  }

                  if (!player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())) {
                     pManager.removeMenuSelector();
                     event.setCancelled(true);
                     return;
                  }

                  if (!pManager.getCosmeticUsageStatus()) {
                     MessageType.COSMETIC_USAGE_IS_DISABLED.send(player);
                     event.setCancelled(true);
                     return;
                  }

                  MainMenu.openMainMenu(player);
                  event.setCancelled(true);
                  player.updateInventory();
               }
            }
         }
      }
   }

   @EventHandler
   public void onInvClickMenu(InventoryClickEvent event) {
      if (event.getInventory() != null) {
         if (event.getCurrentItem() != null && event.getCurrentItem().getItemMeta() != null && event.getCurrentItem().getItemMeta().getDisplayName() != null) {
            if (!GadgetsMenu.getGadgetsMenuData().isAbleToMoveMenuSelector()) {
               Player player = (Player)event.getWhoClicked();
               if (WorldUtils.isWorldEnabled(player.getWorld())) {
                  if (GadgetsMenu.getNMSManager().hasNBTTag(event.getCurrentItem(), "Menu_Selector")) {
                     if (!player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())) {
                        GadgetsMenu.getPlayerManager(player).removeMenuSelector();
                        event.setCancelled(true);
                        return;
                     }

                     MainMenu.openMainMenu(player);
                     event.setCancelled(true);
                  }
               }
            }
         }
      }
   }

   @EventHandler
   public void onPlayerCloseInventory(InventoryCloseEvent event) {
      if (GadgetsMenu.getGadgetsMenuData().isAbleToMoveMenuSelector()) {
         Player player = (Player)event.getPlayer();
         if (WorldUtils.isWorldEnabled(player.getWorld())) {
            if (event.getInventory().getType() != InventoryType.PLAYER && event.getInventory().getType() != InventoryType.CREATIVE) {
               for (ItemStack item : event.getInventory().getContents()) {
                  if (item != null
                     && item.hasItemMeta()
                     && item.getItemMeta().hasDisplayName()
                     && (GadgetsMenu.getNMSManager().hasNBTTag(item, "Cosmetics") || GadgetsMenu.getNMSManager().hasNBTTag(item, "Menu_Selector"))) {
                     event.getInventory().remove(item);
                  }
               }
            }
         }
      }
   }
}
