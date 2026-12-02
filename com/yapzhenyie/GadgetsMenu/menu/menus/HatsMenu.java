package com.yapzhenyie.GadgetsMenu.menu.menus;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.api.GadgetsMenuAPI;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatType;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.GInventory;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.StringUtils;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.discount.DiscountManager;
import com.yapzhenyie.GadgetsMenu.utils.discount.ItemCostDiscount;
import com.yapzhenyie.GadgetsMenu.utils.items.InventoryUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventory;
import java.util.Arrays;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class HatsMenu implements Listener {
   public static void openHatsMenu(Player player, int page) {
      int size = HatType.enabled().size();
      int maxPages = GInventory.getMaxPagesAmount(21, size);
      if (page <= 0) {
         page = 1;
      }

      if (page > 1 && maxPages < page) {
         page = 1;
      }

      Inventory invHats = Bukkit.createInventory(
         null,
         54,
         ChatUtil.format(
            Category.HATS.getGUIName()
               + StringUtils.addPlaceholders(
                  EnumItem.PAGES.getDisplayName(),
                  Arrays.asList("{CURRENT_PAGE}", "{MAX_PAGES}"),
                  Arrays.asList(String.valueOf(page), String.valueOf(maxPages))
               )
         )
      );
      int i = 0;
      int from = 1;
      if (page > 1) {
         from = 21 * (page - 1) + 1;
      }

      int to = 21;
      if (size < 21) {
         to = size;
      }

      if (page > 1) {
         if (size >= 21 * page) {
            to = 21 * page;
         } else {
            to = size;
         }
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);

      for (int h = from; h <= to; h++) {
         try {
            if (h > size) {
               break;
            }

            HatType hats = HatType.enabled().get(h - 1);
            if (PermissionUtils.noPermission(player, hats.getPermission(), EnumPermission.HATS.getPermission(), false)) {
               DiscountManager discountManager = new DiscountManager(pManager, Category.HATS.isPurchasable() && hats.isPurchasable(), hats.getMysteryDust());
               if (EnumItem.NO_PERMISSION.showCustomItem()) {
                  InventoryUtils.inventoryItem(
                     player,
                     invHats,
                     hats.getDisplayName(),
                     EnumItem.NO_PERMISSION.getCustomItem(),
                     hats.getLore(),
                     EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
                     discountManager.getLore(),
                     GInventory.LAY_OUT_21.getLayOut()[i++]
                  );
               } else {
                  InventoryUtils.inventoryItem(
                     player,
                     invHats,
                     hats.getDisplayName(),
                     hats.getMaterial(),
                     hats.getLore(),
                     EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
                     discountManager.getLore(),
                     GInventory.LAY_OUT_21.getLayOut()[i++]
                  );
               }
            } else {
               InventoryUtils.inventoryAddGlow(
                  player,
                  invHats,
                  hats.getDisplayName(),
                  hats.getMaterial(),
                  hats.getLore(),
                  EnumItem.HAS_PERMISSION.isShowInLore() ? EnumItem.HAS_PERMISSION.getLore() : null,
                  GInventory.LAY_OUT_21.getLayOut()[i++],
                  pManager.getSelectedHat() == null ? null : pManager.getSelectedHat().getDisplayName()
               );
            }
         } catch (Exception Ex) {
            MessageType.ERROR.send(player);
            Ex.printStackTrace();
            return;
         }
      }

      if (EnumItem.RESET_HAT.show()) {
         InventoryUtils.inventoryItem(player, invHats, EnumItem.RESET_HAT.getItemStack(), EnumItem.RESET_HAT.getSlot());
      }

      if (page == 1) {
         if (EnumItem.GO_BACK.show()) {
            InventoryUtils.inventoryItem(player, invHats, EnumItem.GO_BACK.getItemStack(), EnumItem.GO_BACK.getSlot());
         }
      } else {
         InventoryUtils.inventoryItem(
            player, invHats, EnumItem.PREVIOUS_PAGE.getItemStack(), "{PAGE}", String.valueOf(page - 1), EnumItem.PREVIOUS_PAGE.getSlot()
         );
      }

      if (page < maxPages) {
         InventoryUtils.inventoryItem(player, invHats, EnumItem.NEXT_PAGE.getItemStack(), "{PAGE}", String.valueOf(page + 1), EnumItem.NEXT_PAGE.getSlot());
      }

      if (EnumItem.MAIN_MENU_ITEM.show()) {
         InventoryUtils.mainMenuButton(pManager, invHats, EnumItem.MAIN_MENU_ITEM.getSlot());
      }

      InventoryUtils.fillItems(invHats);
      player.openInventory(invHats);
      pManager.setCurrentHatsPage(page);
   }

   @EventHandler
   public void onInvClickHats(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();
      if (VersionInventory.getTitle(event).startsWith(Category.HATS.getGUIName())) {
         if (event.getClickedInventory() == null || event.getClickedInventory().getSize() != 54 || event.getClickedInventory().getType() != InventoryType.CHEST
            )
          {
            event.setCancelled(true);
            return;
         }

         if (!Category.HATS.isEnabled() || !WorldUtils.isWorldEnabled(player, true)) {
            player.updateInventory();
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
            player.updateInventory();
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.GO_BACK.getItemStack(), EnumItem.GO_BACK.getSlot())) {
            GadgetsMenuAPI.goBackToMainMenu(player);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.RESET_HAT.getItemStack(), EnumItem.RESET_HAT.getSlot())) {
            GadgetsMenu.getPlayerManager(player).unequipHat();
            MessageType.RESET_HAT.send(player);
            if (EnumItem.RESET_HAT.isPlaySoundEnabled()) {
               EnumItem.RESET_HAT.getSound().playSound(player, 1.0F, 2.0F);
            }

            player.closeInventory();
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.PREVIOUS_PAGE.getDisplayName(), EnumItem.PREVIOUS_PAGE.getSlot())) {
            openHatsMenu(player, GadgetsMenu.getPlayerManager(player).getCurrentHatsPage() - 1);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.NEXT_PAGE.getDisplayName(), EnumItem.NEXT_PAGE.getSlot())) {
            openHatsMenu(player, GadgetsMenu.getPlayerManager(player).getCurrentHatsPage() + 1);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.MAIN_MENU_ITEM.getDisplayName(), EnumItem.MAIN_MENU_ITEM.getSlot())) {
            GadgetsMenuAPI.goBackToMainMenu(player);
            event.setCancelled(true);
            return;
         }

         for (HatType hat : HatType.values()) {
            if (event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(hat.getDisplayName()))) {
               if (PermissionUtils.noPermission(player, hat.getPermission(), EnumPermission.HATS.getPermission(), false)) {
                  if (Category.HATS.isPurchasable()) {
                     if (!hat.isPurchasable()) {
                        MessageType.ITEM_UNPURCHASABLE.send(player);
                        if (EnumItem.ITEM_UNPURCHASABLE.isPlaySoundEnabled()) {
                           EnumItem.ITEM_UNPURCHASABLE.getSound().playSound(player, 1.0F, 0.5F);
                        }

                        player.closeInventory();
                        event.setCancelled(true);
                        return;
                     }

                     ItemCostDiscount discount = GadgetsMenu.getPlayerManager(player).getItemCostDiscount();
                     int discountedPrice = hat.getMysteryDust();
                     if (discount != null) {
                        discountedPrice = discount.getPriceAfterDiscount(hat.getMysteryDust());
                     }

                     if (GadgetsMenu.getPlayerManager(player).getMysteryDust() >= discountedPrice) {
                        GadgetsMenu.getPlayerManager(player)
                           .purchaseData()
                           .setData(Category.HATS, hat.getName(), hat.getDisplayName(), discount, hat.getMysteryDust(), hat.getPermission());
                        GadgetsMenu.getPlayerManager(player).openItemPurchaseMenu();
                     } else {
                        MessageType.NOT_ENOUGH_MYSTERY_DUST_TO_PURCHASE.send(player);
                        if (EnumItem.NOT_ENOUGH_MYSTERY_DUST.isPlaySoundEnabled()) {
                           EnumItem.NOT_ENOUGH_MYSTERY_DUST.getSound().playSound(player, 1.0F, 0.5F);
                        }

                        player.closeInventory();
                     }

                     event.setCancelled(true);
                     return;
                  }

                  if (PermissionUtils.noPermission(player, hat.getPermission(), EnumPermission.HATS.getPermission(), true)) {
                     if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                        EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
                     }

                     if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                        player.closeInventory();
                     }

                     event.setCancelled(true);
                     return;
                  }
               } else {
                  try {
                     if (GadgetsMenu.getPlayerManager(player).getSelectedHat() != null
                        && ChatUtil.format(hat.getDisplayName()).equals(GadgetsMenu.getPlayerManager(player).getSelectedHat().getDisplayName())) {
                        GadgetsMenu.getPlayerManager(player).unequipHat();
                        MessageType.RESET_HAT.send(player);
                        if (EnumItem.RESET_HAT.isPlaySoundEnabled()) {
                           EnumItem.RESET_HAT.getSound().playSound(player, 1.0F, 2.0F);
                        }

                        player.closeInventory();
                        event.setCancelled(true);
                        return;
                     }

                     if (!HatManager.checkRequirement(player, hat)) {
                        player.closeInventory();
                        event.setCancelled(true);
                        return;
                     }

                     GadgetsMenu.getPlayerManager(player).equipHat(hat);
                     player.sendMessage(MessageType.SELECT_HAT.setPlaceholders(player).replace("{HAT}", hat.getDisplayNameStripColor()));
                     if (EnumItem.HAS_PERMISSION.isPlaySoundEnabled()) {
                        EnumItem.HAS_PERMISSION.getSound().playSound(player, 1.0F, 2.0F);
                     }

                     if (EnumItem.HAS_PERMISSION.isCloseGUIMenuAfterSelect()) {
                        player.closeInventory();
                     } else {
                        openHatsMenu(player, GadgetsMenu.getPlayerManager(player).getCurrentHatsPage());
                     }

                     event.setCancelled(true);
                  } catch (Exception Ex) {
                     MessageType.ERROR.send(player);
                     Ex.printStackTrace();
                  }
               }
            }
         }

         event.setCancelled(true);
      }
   }
}
