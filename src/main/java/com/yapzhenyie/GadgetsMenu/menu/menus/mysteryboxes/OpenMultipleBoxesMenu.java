package com.yapzhenyie.GadgetsMenu.menu.menus.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.InventoryUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventory;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class OpenMultipleBoxesMenu implements Listener {
   public static void openOpenMultipleBoxesMenu(Player player) {
      Inventory invOpenMultipleBoxes = Bukkit.createInventory(null, 54, GadgetsMenu.getGadgetsMenuData().getOpenMultipleBoxesGUIName());
      if (PermissionUtils.noPermission(player, EnumPermission.OPEN_20_BOXES.getPermission(), EnumPermission.OPEN_MULTIPLE_BOXES.getPermission(), false)) {
         InventoryUtils.inventoryItem(
            player,
            invOpenMultipleBoxes,
            EnumItem.OPEN_20_BOXES.getDisplayName(),
            EnumItem.OPEN_20_BOXES.getMaterial(),
            EnumItem.OPEN_20_BOXES.getLore(),
            EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
            EnumItem.OPEN_20_BOXES.getSlot()
         );
      } else {
         InventoryUtils.inventoryItem(
            player,
            invOpenMultipleBoxes,
            EnumItem.OPEN_20_BOXES.getDisplayName(),
            EnumItem.OPEN_20_BOXES.getMaterial(),
            EnumItem.OPEN_20_BOXES.getLore(),
            EnumItem.OPEN_20_BOXES.getSlot()
         );
      }

      if (PermissionUtils.noPermission(player, EnumPermission.OPEN_50_BOXES.getPermission(), EnumPermission.OPEN_MULTIPLE_BOXES.getPermission(), false)) {
         InventoryUtils.inventoryItem(
            player,
            invOpenMultipleBoxes,
            EnumItem.OPEN_50_BOXES.getDisplayName(),
            EnumItem.OPEN_50_BOXES.getMaterial(),
            EnumItem.OPEN_50_BOXES.getLore(),
            EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
            EnumItem.OPEN_50_BOXES.getSlot()
         );
      } else {
         InventoryUtils.inventoryItem(
            player,
            invOpenMultipleBoxes,
            EnumItem.OPEN_50_BOXES.getDisplayName(),
            EnumItem.OPEN_50_BOXES.getMaterial(),
            EnumItem.OPEN_50_BOXES.getLore(),
            EnumItem.OPEN_50_BOXES.getSlot()
         );
      }

      if (PermissionUtils.noPermission(player, EnumPermission.OPEN_250_BOXES.getPermission(), EnumPermission.OPEN_MULTIPLE_BOXES.getPermission(), false)) {
         InventoryUtils.inventoryItem(
            player,
            invOpenMultipleBoxes,
            EnumItem.OPEN_250_BOXES.getDisplayName(),
            EnumItem.OPEN_250_BOXES.getMaterial(),
            EnumItem.OPEN_250_BOXES.getLore(),
            EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
            EnumItem.OPEN_250_BOXES.getSlot()
         );
      } else {
         InventoryUtils.inventoryItem(
            player,
            invOpenMultipleBoxes,
            EnumItem.OPEN_250_BOXES.getDisplayName(),
            EnumItem.OPEN_250_BOXES.getMaterial(),
            EnumItem.OPEN_250_BOXES.getLore(),
            EnumItem.OPEN_250_BOXES.getSlot()
         );
      }

      if (EnumItem.GO_BACK.show()) {
         InventoryUtils.inventoryItem(player, invOpenMultipleBoxes, EnumItem.GO_BACK.getItemStack(), 49);
      }

      InventoryUtils.fillItems(invOpenMultipleBoxes);
      player.openInventory(invOpenMultipleBoxes);
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onInvClickOpenMultipleBoxesMenu(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();
      if (VersionInventory.getTitle(event).equals(GadgetsMenu.getGadgetsMenuData().getOpenMultipleBoxesGUIName())) {
         if (event.getClickedInventory() == null || event.getClickedInventory().getSize() != 54 || event.getClickedInventory().getType() != InventoryType.CHEST
            )
          {
            event.setCancelled(true);
         } else if (event.getCurrentItem() == null
            || event.getCurrentItem().getItemMeta() == null
            || event.getCurrentItem().getItemMeta().getDisplayName() == null) {
            event.setCancelled(true);
         } else if (event.getClick() == ClickType.SHIFT_LEFT
            || event.getClick() == ClickType.SHIFT_RIGHT
            || event.getClick() == ClickType.NUMBER_KEY
            || event.getClick() == ClickType.UNKNOWN) {
            event.setCancelled(true);
            player.updateInventory();
         } else if (!GadgetsMenu.getGadgetsMenuData().isMysteryBoxesEnabled() || !WorldUtils.isWorldEnabled(player, true)) {
            SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
            player.closeInventory();
            event.setCancelled(true);
         } else if (ItemUtils.getCurrentItem(event, EnumItem.GO_BACK.getItemStack(), 49)) {
            GadgetsMenu.getPlayerManager(player).openMysteryVaultMenu(1);
            event.setCancelled(true);
         } else if (ItemUtils.getCurrentItem(event, EnumItem.OPEN_20_BOXES.getItemStack(), EnumItem.OPEN_20_BOXES.getSlot())) {
            if (PermissionUtils.noPermission(player, EnumPermission.OPEN_20_BOXES.getPermission(), EnumPermission.OPEN_MULTIPLE_BOXES.getPermission(), true)) {
               if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                  EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
               }

               if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                  player.closeInventory();
               }

               event.setCancelled(true);
            } else if (GadgetsMenu.getPlayerManager(player).getMysteryBoxes() <= 0) {
               SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
               player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
               player.closeInventory();
               event.setCancelled(true);
            } else if (hasMysteryBoxesPermission(player) <= 0) {
               player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
               if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                  EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
               }

               if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                  player.closeInventory();
               }

               event.setCancelled(true);
            } else {
               ConfirmOpenMultipleBoxesMenu.openConfirmOpenMultipleBoxesMenu(player);
               GadgetsMenu.getPlayerManager(player).setOpenMultipleBoxesType(ConfirmOpenMultipleBoxesMenu.OpenMultipleBoxesType.OPEN_20_BOXES);
               event.setCancelled(true);
            }
         } else if (ItemUtils.getCurrentItem(event, EnumItem.OPEN_50_BOXES.getItemStack(), EnumItem.OPEN_50_BOXES.getSlot())) {
            if (PermissionUtils.noPermission(player, EnumPermission.OPEN_50_BOXES.getPermission(), EnumPermission.OPEN_MULTIPLE_BOXES.getPermission(), true)) {
               if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                  EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
               }

               if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                  player.closeInventory();
               }

               event.setCancelled(true);
            } else if (GadgetsMenu.getPlayerManager(player).getMysteryBoxes() < 20) {
               SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
               player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
               player.closeInventory();
               event.setCancelled(true);
            } else {
               int boxesHasPermission = hasMysteryBoxesPermission(player);
               if (boxesHasPermission > 0 && boxesHasPermission >= 20) {
                  ConfirmOpenMultipleBoxesMenu.openConfirmOpenMultipleBoxesMenu(player);
                  GadgetsMenu.getPlayerManager(player).setOpenMultipleBoxesType(ConfirmOpenMultipleBoxesMenu.OpenMultipleBoxesType.OPEN_50_BOXES);
                  event.setCancelled(true);
               } else if (boxesHasPermission < 20) {
                  SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
                  player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
                  player.closeInventory();
                  event.setCancelled(true);
               } else {
                  player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
                  if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                     EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
                  }

                  if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                     player.closeInventory();
                  }

                  event.setCancelled(true);
               }
            }
         } else if (ItemUtils.getCurrentItem(event, EnumItem.OPEN_250_BOXES.getItemStack(), EnumItem.OPEN_250_BOXES.getSlot())) {
            if (PermissionUtils.noPermission(player, EnumPermission.OPEN_250_BOXES.getPermission(), EnumPermission.OPEN_MULTIPLE_BOXES.getPermission(), true)) {
               if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                  EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
               }

               if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                  player.closeInventory();
               }

               event.setCancelled(true);
            } else if (GadgetsMenu.getPlayerManager(player).getMysteryBoxes() < 50) {
               SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
               player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
               player.closeInventory();
               event.setCancelled(true);
            } else {
               int boxesHasPermission = hasMysteryBoxesPermission(player);
               if (boxesHasPermission > 0 && boxesHasPermission >= 50) {
                  ConfirmOpenMultipleBoxesMenu.openConfirmOpenMultipleBoxesMenu(player);
                  GadgetsMenu.getPlayerManager(player).setOpenMultipleBoxesType(ConfirmOpenMultipleBoxesMenu.OpenMultipleBoxesType.OPEN_250_BOXES);
                  event.setCancelled(true);
               } else if (boxesHasPermission < 50) {
                  SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
                  player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
                  player.closeInventory();
                  event.setCancelled(true);
               } else {
                  player.sendMessage(MessageType.NOT_ENOUGH_MYSTERY_BOXES.setPlaceholders(player));
                  if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                     EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
                  }

                  if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                     player.closeInventory();
                  }

                  event.setCancelled(true);
               }
            }
         } else {
            event.setCancelled(true);
         }
      }
   }

   private static int hasMysteryBoxesPermission(Player player) {
      int size = 0;

      for (MysteryBoxes box : GadgetsMenu.getPlayerManager(player).mysteryBoxes()) {
         if (!box.isRequiredPermission()) {
            size++;
         } else if (box.isRequiredPermission()
            && !PermissionUtils.noPermission(player, box.getMysteryBoxType().getPermission(), EnumPermission.OPEN_ALL_MYSTERY_BOXES.getPermission(), false)) {
            size++;
         }
      }

      return size;
   }
}
