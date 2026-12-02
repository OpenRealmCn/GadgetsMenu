package com.yapzhenyie.GadgetsMenu.menu.menus;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.api.GadgetsMenuAPI;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetCategoryType;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetType;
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

public class PetTypesMenu implements Listener {
   public static void openPetsEntityMenu(Player player, String group, int page) {
      int size = PetType.getGroup(group).size();
      int maxPages = GInventory.getMaxPagesAmount(21, size);
      if (page <= 0) {
         page = 1;
      }

      if (page > 1 && maxPages < page) {
         page = 1;
      }

      Inventory invPetEntity = Bukkit.createInventory(
         null,
         54,
         ChatUtil.format(
            PetCategoryType.valueOf(group).getGUIName()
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

            PetType pet = PetType.getGroup(group).get(h - 1);
            if (PermissionUtils.noPermission(player, pet.getPermission(), EnumPermission.PETS.getPermission(), false)) {
               DiscountManager discountManager = new DiscountManager(pManager, Category.PETS.isPurchasable() && pet.isPurchasable(), pet.getMysteryDust());
               if (EnumItem.NO_PERMISSION.showCustomItem()) {
                  InventoryUtils.inventoryItem(
                     player,
                     invPetEntity,
                     pet.getDisplayName(),
                     EnumItem.NO_PERMISSION.getCustomItem(),
                     pet.getLore(),
                     EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
                     discountManager.getLore(),
                     GInventory.LAY_OUT_21.getLayOut()[i++]
                  );
               } else {
                  InventoryUtils.inventoryItem(
                     player,
                     invPetEntity,
                     pet.getDisplayName(),
                     pet.getMaterial(),
                     pet.getLore(),
                     EnumItem.NO_PERMISSION.isShowInLore() ? EnumItem.NO_PERMISSION.getLore() : null,
                     discountManager.getLore(),
                     GInventory.LAY_OUT_21.getLayOut()[i++]
                  );
               }
            } else {
               InventoryUtils.inventoryAddGlow(
                  player,
                  invPetEntity,
                  pet.getDisplayName(),
                  pet.getMaterial(),
                  pet.getLore(),
                  EnumItem.HAS_PERMISSION.isShowInLore() ? EnumItem.HAS_PERMISSION.getLore() : null,
                  GInventory.LAY_OUT_21.getLayOut()[i++],
                  pManager.getSelectedPet() == null ? null : pManager.getSelectedPet().getDisplayName()
               );
            }
         } catch (Exception Ex) {
            MessageType.ERROR.send(player);
            Ex.printStackTrace();
            return;
         }
      }

      if (EnumItem.RESET_PET.show()) {
         InventoryUtils.inventoryItem(player, invPetEntity, EnumItem.RESET_PET.getItemStack(), EnumItem.RESET_PET.getSlot());
      }

      if (page == 1) {
         InventoryUtils.inventoryItem(player, invPetEntity, EnumItem.GO_BACK.getItemStack(), EnumItem.GO_BACK.getSlot());
      } else {
         InventoryUtils.inventoryItem(
            player, invPetEntity, EnumItem.PREVIOUS_PAGE.getItemStack(), "{PAGE}", String.valueOf(page - 1), EnumItem.PREVIOUS_PAGE.getSlot()
         );
      }

      if (page < maxPages) {
         InventoryUtils.inventoryItem(player, invPetEntity, EnumItem.NEXT_PAGE.getItemStack(), "{PAGE}", String.valueOf(page + 1), EnumItem.NEXT_PAGE.getSlot());
      }

      if (EnumItem.MAIN_MENU_ITEM.show()) {
         InventoryUtils.mainMenuButton(pManager, invPetEntity, EnumItem.MAIN_MENU_ITEM.getSlot());
      }

      InventoryUtils.fillItems(invPetEntity);
      player.openInventory(invPetEntity);
      pManager.setCurrentPetsPage(page);
   }

   @EventHandler
   public void onInvClickPets(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();

      for (PetType.EnumPetType group : PetType.groups()) {
         String groupName = PetCategoryType.valueOf(group.getName()).getGUIName();
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (ChatUtil.stripColor(VersionInventory.getTitle(event))
            .equals(
               ChatUtil.stripColor(
                  groupName
                     + StringUtils.addPlaceholders(
                        EnumItem.PAGES.getDisplayName(),
                        Arrays.asList("{CURRENT_PAGE}", "{MAX_PAGES}"),
                        Arrays.asList(
                           String.valueOf(pManager.getCurrentPetsPage()),
                           String.valueOf(GInventory.getMaxPagesAmount(21, PetType.getGroup(group.getName()).size()))
                        )
                     )
               )
            )) {
            if (event.getClickedInventory() != null
               && event.getClickedInventory().getSize() == 54
               && event.getClickedInventory().getType() == InventoryType.CHEST) {
               if (Category.PETS.isEnabled() && WorldUtils.isWorldEnabled(player, true)) {
                  if (event.getCurrentItem() != null
                     && event.getCurrentItem().getItemMeta() != null
                     && event.getCurrentItem().getItemMeta().getDisplayName() != null) {
                     if (event.getClick() != ClickType.SHIFT_LEFT
                        && event.getClick() != ClickType.SHIFT_RIGHT
                        && event.getClick() != ClickType.NUMBER_KEY
                        && event.getClick() != ClickType.UNKNOWN) {
                        if (ItemUtils.getCurrentItem(event, EnumItem.GO_BACK.getItemStack(), EnumItem.GO_BACK.getSlot())) {
                           pManager.openCategoryPetsMenu();
                           event.setCancelled(true);
                           return;
                        }

                        if (ItemUtils.getCurrentItem(event, EnumItem.RESET_PET.getItemStack(), EnumItem.RESET_PET.getSlot())) {
                           pManager.unequipPet();
                           MessageType.RESET_PET.send(player);
                           if (EnumItem.RESET_PET.isPlaySoundEnabled()) {
                              EnumItem.RESET_PET.getSound().playSound(player, 1.0F, 2.0F);
                           }

                           player.closeInventory();
                           event.setCancelled(true);
                           return;
                        }

                        if (ItemUtils.getCurrentItem(event, EnumItem.PREVIOUS_PAGE.getDisplayName(), EnumItem.PREVIOUS_PAGE.getSlot())) {
                           openPetsEntityMenu(player, group.getName(), pManager.getCurrentPetsPage() - 1);
                           event.setCancelled(true);
                           return;
                        }

                        if (ItemUtils.getCurrentItem(event, EnumItem.NEXT_PAGE.getDisplayName(), EnumItem.NEXT_PAGE.getSlot())) {
                           openPetsEntityMenu(player, group.getName(), pManager.getCurrentPetsPage() + 1);
                           event.setCancelled(true);
                           return;
                        }

                        if (ItemUtils.getCurrentItem(event, EnumItem.MAIN_MENU_ITEM.getDisplayName(), EnumItem.MAIN_MENU_ITEM.getSlot())) {
                           GadgetsMenuAPI.goBackToMainMenu(player);
                           event.setCancelled(true);
                           return;
                        }

                        for (PetType petEntity : PetType.values()) {
                           if (event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(petEntity.getDisplayName()))) {
                              if (!PermissionUtils.noPermission(player, petEntity.getPermission(), EnumPermission.PETS.getPermission(), false)) {
                                 try {
                                    if (pManager.getSelectedPet() != null
                                       && ChatUtil.format(petEntity.getDisplayName()).equals(pManager.getSelectedPet().getDisplayName())) {
                                       pManager.unequipPet();
                                       MessageType.RESET_PET.send(player);
                                       if (EnumItem.RESET_PET.isPlaySoundEnabled()) {
                                          EnumItem.RESET_PET.getSound().playSound(player, 1.0F, 2.0F);
                                       }

                                       player.closeInventory();
                                       event.setCancelled(true);
                                       return;
                                    }

                                    if (!PetManager.checkRequirement(player, petEntity)) {
                                       player.closeInventory();
                                       event.setCancelled(true);
                                       return;
                                    }

                                    pManager.equipPet(petEntity);
                                    player.sendMessage(MessageType.SELECT_PET.setPlaceholders(player).replace("{PET}", petEntity.getDisplayNameStripColor()));
                                    if (EnumItem.HAS_PERMISSION.isPlaySoundEnabled()) {
                                       EnumItem.HAS_PERMISSION.getSound().playSound(player, 1.0F, 2.0F);
                                    }

                                    if (EnumItem.HAS_PERMISSION.isCloseGUIMenuAfterSelect()) {
                                       player.closeInventory();
                                    } else {
                                       openPetsEntityMenu(player, group.getName(), pManager.getCurrentPetsPage());
                                    }

                                    event.setCancelled(true);
                                    return;
                                 } catch (Exception Ex) {
                                    MessageType.ERROR.send(player);
                                    Ex.printStackTrace();
                                 }
                              } else {
                                 if (Category.PETS.isPurchasable()) {
                                    if (!petEntity.isPurchasable()) {
                                       MessageType.ITEM_UNPURCHASABLE.send(player);
                                       if (EnumItem.ITEM_UNPURCHASABLE.isPlaySoundEnabled()) {
                                          EnumItem.ITEM_UNPURCHASABLE.getSound().playSound(player, 1.0F, 0.5F);
                                       }

                                       player.closeInventory();
                                       event.setCancelled(true);
                                       return;
                                    }

                                    ItemCostDiscount discount = pManager.getItemCostDiscount();
                                    int discountedPrice = petEntity.getMysteryDust();
                                    if (discount != null) {
                                       discountedPrice = discount.getPriceAfterDiscount(petEntity.getMysteryDust());
                                    }

                                    if (pManager.getMysteryDust() >= discountedPrice) {
                                       pManager.purchaseData()
                                          .setData(
                                             Category.PETS,
                                             petEntity.getName(),
                                             petEntity.getDisplayName(),
                                             discount,
                                             petEntity.getMysteryDust(),
                                             petEntity.getPermission()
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

                                 if (PermissionUtils.noPermission(player, petEntity.getPermission(), EnumPermission.PETS.getPermission(), true)) {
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
                           }
                        }

                        event.setCancelled(true);
                        return;
                     }

                     player.updateInventory();
                     event.setCancelled(true);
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
