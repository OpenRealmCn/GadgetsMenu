package com.yapzhenyie.GadgetsMenu.menu.menus;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.MainMenuType;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.GCommandHandler;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.PurchaseData;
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
import org.bukkit.inventory.Inventory;

public class ItemPurchaseMenu implements Listener {
   public static void openItemPurchaseMenu(Player player) {
      Inventory invItemPurchase = Bukkit.createInventory(null, 27, GadgetsMenu.getGadgetsMenuData().getItemPurchaseGUIName());
      InventoryUtils.inventoryItem(player, invItemPurchase, EnumItem.CONFIRM_PURCHASE_ITEM.getItemStack(), EnumItem.CONFIRM_PURCHASE_ITEM.getSlot());
      InventoryUtils.inventoryItem(player, invItemPurchase, EnumItem.CANCEL_PURCHASE_ITEM.getItemStack(), EnumItem.CANCEL_PURCHASE_ITEM.getSlot());
      InventoryUtils.fillItems(invItemPurchase);
      player.openInventory(invItemPurchase);
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void InvClickPurchaseMenu(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();
      if (VersionInventory.getTitle(event).equals(GadgetsMenu.getGadgetsMenuData().getItemPurchaseGUIName())) {
         if (!GadgetsMenu.getGadgetsMenuData().isCosmeticItemPurchasable() || !WorldUtils.isWorldEnabled(player, true)) {
            player.closeInventory();
            event.setCancelled(true);
            return;
         }

         if (event.getCurrentItem() == null || event.getCurrentItem().getItemMeta() == null || event.getCurrentItem().getItemMeta().getDisplayName() == null) {
            event.setCancelled(true);
            return;
         }

         if (event.getClick() == ClickType.SHIFT_LEFT
            || event.getClick() == ClickType.SHIFT_RIGHT
            || event.getClick() == ClickType.NUMBER_KEY
            || event.getClick() == ClickType.UNKNOWN) {
            event.setCancelled(true);
            player.updateInventory();
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.CONFIRM_PURCHASE_ITEM.getItemStack(), EnumItem.CONFIRM_PURCHASE_ITEM.getSlot())) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager.purchaseData() != null && pManager.purchaseData().getPrice() != -1 && pManager.purchaseData().getPermission() != null) {
               PurchaseData purchaseData = pManager.purchaseData();
               if (!PermissionUtils.noPermission(player, purchaseData.getPermission(), false)) {
                  MessageType.FAILED_TO_PURCHASE.send(player);
                  if (GadgetsMenu.getGadgetsMenuData().isReopenGUIMenuAfterPurchase()) {
                     MainMenuType menu = MainMenuType.valueOf(purchaseData.getCategory().getName());
                     if (menu.isEnabled()) {
                        purchaseData.getCategory().openMenu(player, pManager.getCurrentMenuPageByCategory(purchaseData.getCategory()));
                     }
                  } else {
                     player.closeInventory();
                  }

                  event.setCancelled(true);
                  return;
               }

               if (pManager.getMysteryDust() < purchaseData.getPrice()) {
                  MessageType.NOT_ENOUGH_MYSTERY_DUST_TO_PURCHASE.send(player);
                  if (EnumItem.NOT_ENOUGH_MYSTERY_DUST.isPlaySoundEnabled()) {
                     EnumItem.NOT_ENOUGH_MYSTERY_DUST.getSound().playSound(player, 1.0F, 0.5F);
                  }

                  player.closeInventory();
                  event.setCancelled(true);
                  return;
               }

               boolean isSuccessful = pManager.removeMysteryDust(purchaseData.getPrice());
               if (!isSuccessful) {
                  MessageType.FAILED_TO_DEDUCT_MYSTERY_DUST.send(player);
                  if (EnumItem.FAILED_TO_DEDUCT_MYSTERY_DUST.isPlaySoundEnabled()) {
                     EnumItem.FAILED_TO_DEDUCT_MYSTERY_DUST.getSound().playSound(player, 1.0F, 0.5F);
                  }

                  player.closeInventory();
                  return;
               }

               GCommandHandler.executeCommand(
                  GadgetsMenu.getGadgetsMenuData()
                     .getCosmeticItemPurchaseCommand()
                     .replace("{PLAYER}", pManager.getPlayer().getName())
                     .replace("{PERMISSION}", purchaseData.getPermission())
               );
               if (GadgetsMenu.getGadgetsMenuData().isAutoEquipAfterPurchaseEnabled()
                  || !PermissionUtils.noPermission(player, EnumPermission.AUTO_EQUIP_AFTER_PURCHASE.getPermission(), false)) {
                  purchaseData.equip(player);
               }

               if (EnumItem.ENOUGH_MYSTERY_DUST.isPlaySoundEnabled()) {
                  EnumItem.ENOUGH_MYSTERY_DUST.getSound().playSound(player, 1.0F, 2.0F);
               }

               player.sendMessage(ChatUtil.format(getMessage(player)));
               if (GadgetsMenu.getGadgetsMenuData().isReopenGUIMenuAfterPurchase()) {
                  MainMenuType menu = MainMenuType.valueOf(purchaseData.getCategory().getName());
                  if (menu.isEnabled()) {
                     purchaseData.getCategory().openMenu(player, pManager.getCurrentMenuPageByCategory(purchaseData.getCategory()));
                  }
               } else {
                  player.closeInventory();
               }

               pManager.resetPurchaseData();
               event.setCancelled(true);
               return;
            }

            MessageType.FAILED_TO_PURCHASE.send(player);
            if (EnumItem.FAILED_TO_PURCHASE.isPlaySoundEnabled()) {
               EnumItem.FAILED_TO_PURCHASE.getSound().playSound(player, 1.0F, 0.5F);
            }

            player.closeInventory();
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.CANCEL_PURCHASE_ITEM.getItemStack(), EnumItem.CANCEL_PURCHASE_ITEM.getSlot())) {
            GadgetsMenu.getPlayerManager(player).resetPurchaseData();
            SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
            MessageType.PURCHASE_CANCELLED.send(player);
            event.setCancelled(true);
            player.closeInventory();
            return;
         }

         event.setCancelled(true);
      }
   }

   private static String getMessage(Player player) {
      Category category = GadgetsMenu.getPlayerManager(player).purchaseData().getCategory();
      String itemDisplayName = GadgetsMenu.getPlayerManager(player).purchaseData().getDisplayName();
      if (category == Category.HATS) {
         return MessageType.PURCHASED_HAT.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.ANIMATED_HATS) {
         return MessageType.PURCHASED_ANIMATED_HAT.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.PARTICLES) {
         return MessageType.PURCHASED_PARTICLE.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.SUITS) {
         return MessageType.PURCHASED_SUIT.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.GADGETS) {
         return MessageType.PURCHASED_GADGET.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.PETS) {
         return MessageType.PURCHASED_PET.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.MORPHS) {
         return MessageType.PURCHASED_MORPH.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.BANNERS) {
         return MessageType.PURCHASED_BANNER.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else if (category == Category.EMOTES) {
         return MessageType.PURCHASED_EMOTE.setPlaceholders(player).replace("{ITEM}", itemDisplayName);
      } else {
         return category == Category.CLOAKS
            ? MessageType.PURCHASED_CLOAK.setPlaceholders(player).replace("{ITEM}", itemDisplayName)
            : MessageType.FAILED_TO_PURCHASE.setPlaceholders(player);
      }
   }
}
