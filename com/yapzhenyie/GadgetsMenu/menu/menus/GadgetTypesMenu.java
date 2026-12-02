package com.yapzhenyie.GadgetsMenu.menu.menus;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.api.GadgetsMenuAPI;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetCategoryType;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.GInventory;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.discount.DiscountManager;
import com.yapzhenyie.GadgetsMenu.utils.discount.ItemCostDiscount;
import com.yapzhenyie.GadgetsMenu.utils.items.InventoryUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventory;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class GadgetTypesMenu implements Listener {
   public static void openGadgetTypesMenu(Player player, String group, int page) {
      int size = GadgetType.getGroup(group).size();
      int maxPages = GInventory.getMaxPagesAmount(21, size);
      if (page <= 0) {
         page = 1;
      }

      if (page > 1 && maxPages < page) {
         page = 1;
      }

      Inventory invGadgets = Bukkit.createInventory(null, 54, ChatUtil.format(GadgetCategoryType.valueOf(group).getGUIName()));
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

            GadgetType gadgets = GadgetType.getGroup(group).get(h - 1);
            if (PermissionUtils.noPermission(player, gadgets.getPermission(), EnumPermission.GADGETS.getPermission(), false)) {
               DiscountManager discountManager = new DiscountManager(
                  pManager, Category.GADGETS.isPurchasable() && gadgets.isPurchasable(), gadgets.getMysteryDust()
               );
               if (EnumItem.NO_PERMISSION.showCustomItem()) {
                  InventoryUtils.inventoryItem(
                     player,
                     invGadgets,
                     gadgets.getDisplayName(),
                     EnumItem.NO_PERMISSION.getCustomItem(),
                     gadgets.getLore(),
                     EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
                     discountManager.getLore(),
                     GInventory.LAY_OUT_21.getLayOut()[i++]
                  );
               } else {
                  InventoryUtils.inventoryItem(
                     player,
                     invGadgets,
                     gadgets.getDisplayName(),
                     gadgets.getMaterial(),
                     gadgets.getMaterial().getData(),
                     gadgets.getLore(),
                     EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
                     discountManager.getLore(),
                     GInventory.LAY_OUT_21.getLayOut()[i++]
                  );
               }
            } else {
               InventoryUtils.inventoryAddGlow(
                  player,
                  invGadgets,
                  gadgets.getDisplayName(),
                  gadgets.getMaterial(),
                  gadgets.getLore(),
                  EnumItem.HAS_PERMISSION.isShowInLore() ? EnumItem.HAS_PERMISSION.getLore() : null,
                  GInventory.LAY_OUT_21.getLayOut()[i++],
                  pManager.getSelectedGadget() == null ? null : pManager.getSelectedGadget().getDisplayName()
               );
            }
         } catch (Exception e) {
            MessageType.ERROR.send(player);
            e.printStackTrace();
            return;
         }
      }

      if (EnumItem.RESET_GADGET.show()) {
         InventoryUtils.inventoryItem(player, invGadgets, EnumItem.RESET_GADGET.getItemStack(), EnumItem.RESET_GADGET.getSlot());
      }

      if (EnumItem.GO_BACK.show()) {
         InventoryUtils.inventoryItem(player, invGadgets, EnumItem.GO_BACK.getItemStack(), EnumItem.GO_BACK.getSlot());
      }

      if (EnumItem.MAIN_MENU_ITEM.show()) {
         InventoryUtils.mainMenuButton(pManager, invGadgets, EnumItem.MAIN_MENU_ITEM.getSlot());
      }

      InventoryUtils.fillItems(invGadgets);
      player.openInventory(invGadgets);
   }

   @EventHandler
   public void onInvClickGadgets(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();

      for (GadgetCategoryType gadgetCategory : GadgetCategoryType.values()) {
         if (VersionInventory.getTitle(event).equals(ChatUtil.format(gadgetCategory.getGUIName()))) {
            if (event.getClickedInventory() != null
               && event.getClickedInventory().getSize() == 54
               && event.getClickedInventory().getType() == InventoryType.CHEST) {
               if (Category.GADGETS.isEnabled() && WorldUtils.isWorldEnabled(player, true)) {
                  if (event.getCurrentItem() != null
                     && event.getCurrentItem().getItemMeta() != null
                     && event.getCurrentItem().getItemMeta().getDisplayName() != null) {
                     if (event.getClick() != ClickType.SHIFT_LEFT
                        && event.getClick() != ClickType.SHIFT_RIGHT
                        && event.getClick() != ClickType.NUMBER_KEY
                        && event.getClick() != ClickType.UNKNOWN) {
                        PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
                        if (ItemUtils.getCurrentItem(event, EnumItem.GO_BACK.getItemStack(), EnumItem.GO_BACK.getSlot())) {
                           pManager.openCategoryGadgetsMenu();
                           event.setCancelled(true);
                           return;
                        }

                        if (ItemUtils.getCurrentItem(event, EnumItem.RESET_GADGET.getItemStack(), EnumItem.RESET_GADGET.getSlot())) {
                           pManager.unequipGadget();
                           MessageType.RESET_GADGET.send(player);
                           if (EnumItem.RESET_GADGET.isPlaySoundEnabled()) {
                              EnumItem.RESET_GADGET.getSound().playSound(player, 1.0F, 2.0F);
                           }

                           player.closeInventory();
                           event.setCancelled(true);
                           return;
                        }

                        if (ItemUtils.getCurrentItem(event, EnumItem.MAIN_MENU_ITEM.getDisplayName(), EnumItem.MAIN_MENU_ITEM.getSlot())) {
                           GadgetsMenuAPI.goBackToMainMenu(player);
                           event.setCancelled(true);
                           return;
                        }

                        for (GadgetType gadget : GadgetType.getGroup(gadgetCategory.getName())) {
                           if (event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(gadget.getDisplayName()))) {
                              if (PermissionUtils.noPermission(player, gadget.getPermission(), EnumPermission.GADGETS.getPermission(), false)) {
                                 if (Category.GADGETS.isPurchasable()) {
                                    if (!gadget.isPurchasable()) {
                                       MessageType.ITEM_UNPURCHASABLE.send(player);
                                       if (EnumItem.ITEM_UNPURCHASABLE.isPlaySoundEnabled()) {
                                          EnumItem.ITEM_UNPURCHASABLE.getSound().playSound(player, 1.0F, 0.5F);
                                       }

                                       player.closeInventory();
                                       event.setCancelled(true);
                                       return;
                                    }

                                    ItemCostDiscount discount = pManager.getItemCostDiscount();
                                    int discountedPrice = gadget.getMysteryDust();
                                    if (discount != null) {
                                       discountedPrice = discount.getPriceAfterDiscount(gadget.getMysteryDust());
                                    }

                                    if (pManager.getMysteryDust() >= discountedPrice) {
                                       pManager.purchaseData()
                                          .setData(
                                             Category.GADGETS,
                                             gadget.getName(),
                                             gadget.getDisplayName(),
                                             discount,
                                             gadget.getMysteryDust(),
                                             gadget.getPermission()
                                          );
                                       pManager.openItemPurchaseMenu();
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

                                 if (PermissionUtils.noPermission(player, gadget.getPermission(), EnumPermission.GADGETS.getPermission(), true)) {
                                    if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                                       EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
                                    }

                                    if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                                       player.closeInventory();
                                    }

                                    event.setCancelled(true);
                                    return;
                                 }
                              }

                              if (pManager.getSelectedGadget() != null
                                 && ChatUtil.format(gadget.getDisplayName()).equals(pManager.getSelectedGadget().getDisplayName())) {
                                 pManager.unequipGadget();
                                 MessageType.RESET_GADGET.send(player);
                                 if (EnumItem.RESET_GADGET.isPlaySoundEnabled()) {
                                    EnumItem.RESET_GADGET.getSound().playSound(player, 1.0F, 2.0F);
                                 }

                                 player.closeInventory();
                                 event.setCancelled(true);
                                 return;
                              }

                              if (!GadgetManager.checkRequirement(player, gadget)) {
                                 player.closeInventory();
                                 event.setCancelled(true);
                                 return;
                              }

                              player.sendMessage(MessageType.SELECT_GADGET.setPlaceholders(player).replace("{GADGET}", gadget.getDisplayNameStripColor()));
                              GadgetManager.equipGadget(player, gadget);
                              if (EnumItem.HAS_PERMISSION.isPlaySoundEnabled()) {
                                 EnumItem.HAS_PERMISSION.getSound().playSound(player, 1.0F, 2.0F);
                              }

                              if (EnumItem.HAS_PERMISSION.isCloseGUIMenuAfterSelect()) {
                                 player.closeInventory();
                              } else {
                                 openGadgetTypesMenu(player, gadgetCategory.getName(), 1);
                              }

                              event.setCancelled(true);
                              return;
                           }
                        }

                        event.setCancelled(true);
                        return;
                     }

                     event.setCancelled(true);
                     player.updateInventory();
                     return;
                  }

                  event.setCancelled(true);
                  return;
               }

               player.closeInventory();
               event.setCancelled(true);
               return;
            }

            event.setCancelled(true);
            return;
         }
      }
   }
}
