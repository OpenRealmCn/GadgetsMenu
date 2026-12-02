package com.yapzhenyie.GadgetsMenu.menu.menus.mysteryvault;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.menu.menus.mysteryboxes.ConfirmOpenMysteryBoxMenu;
import com.yapzhenyie.GadgetsMenu.menu.menus.mysteryboxes.GiftInventoryMenu;
import com.yapzhenyie.GadgetsMenu.menu.menus.mysteryboxes.MysteryBoxesCraftingMenu;
import com.yapzhenyie.GadgetsMenu.menu.menus.mysteryboxes.OpenMultipleBoxesMenu;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.GInventory;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.InventoryUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.MysteryBoxType;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVault;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultManager;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventory;
import java.util.Arrays;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class MysteryVaultMenu implements Listener {
   public static void openMysteryVaultMenu(Player player, int page) {
      int size = GadgetsMenu.getPlayerManager(player).mysteryBoxes().size();
      int maxPages = GInventory.getMaxPagesAmount(36, size);
      if (page <= 0) {
         page = 1;
      }

      if (page > 1 && maxPages < page) {
         page = 1;
      }

      Inventory invMysteryVault = Bukkit.createInventory(null, 54, ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getMysteryVaultGUIName()));
      int i = 0;
      int from = 1;
      if (page > 1) {
         from = 36 * (page - 1) + 1;
      }

      int to = 36;
      if (size < 36) {
         to = size;
      }

      if (page > 1) {
         if (size >= 36 * page) {
            to = 36 * page;
         } else {
            to = size;
         }
      }

      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (pManager.isLoaded()) {
         if (size > 0) {
            for (int h = from; h <= to; h++) {
               try {
                  if (h > size) {
                     break;
                  }

                  MysteryBoxes boxes = pManager.mysteryBoxes().get(h - 1);
                  if (boxes.isExpirable() && boxes.isExpired()) {
                     pManager.mysteryBoxes().remove(boxes);
                     h--;
                     to--;
                  } else {
                     InventoryUtils.inventoryItem(
                        player,
                        invMysteryVault,
                        boxes.getMysteryBoxType().getDisplayName(),
                        boxes.getMysteryBoxType().getMaterial(),
                        boxes.getLore(),
                        GInventory.LAY_OUT_36_I.getLayOut()[i++]
                     );
                  }
               } catch (Exception e) {
                  player.sendMessage(MessageType.ERROR.setPlaceholders(player));
                  e.printStackTrace();
                  return;
               }
            }
         } else {
            InventoryUtils.inventoryItem(
               player,
               invMysteryVault,
               EnumItem.NO_MYSTERY_BOX_ERROR.getDisplayName(),
               EnumItem.NO_MYSTERY_BOX_ERROR.getMaterial(),
               EnumItem.NO_MYSTERY_BOX_ERROR.getLore(),
               EnumItem.NO_MYSTERY_BOX_ERROR.getSlot()
            );
         }
      } else {
         InventoryUtils.inventoryItem(
            player,
            invMysteryVault,
            EnumItem.LOADING_MYSTERY_BOXES.getDisplayName(),
            EnumItem.LOADING_MYSTERY_BOXES.getMaterial(),
            EnumItem.LOADING_MYSTERY_BOXES.getLore(),
            EnumItem.LOADING_MYSTERY_BOXES.getSlot()
         );
      }

      if (page > 1) {
         InventoryUtils.inventoryItem(
            player, invMysteryVault, EnumItem.PREVIOUS_PAGE.getItemStack(), "{PAGE}", String.valueOf(page - 1), EnumItem.PREVIOUS_PAGE.getSlot()
         );
      }

      if (page < maxPages && i == 36) {
         InventoryUtils.inventoryItem(
            player, invMysteryVault, EnumItem.NEXT_PAGE.getItemStack(), "{PAGE}", String.valueOf(page + 1), EnumItem.NEXT_PAGE.getSlot()
         );
      }

      if (EnumItem.GIFT_INVENTORY.show()) {
         InventoryUtils.inventoryItem(
            player,
            invMysteryVault,
            EnumItem.GIFT_INVENTORY.getItemStack(),
            Arrays.asList("{GIFT_SENT}", "{GIFT_RECEIVED}"),
            Arrays.asList(
               pManager.isLoaded() ? String.valueOf(pManager.getGiftSent()) : MessageType.LOADING.setPlaceholders(player),
               pManager.isLoaded() ? String.valueOf(pManager.getGiftReceived()) : MessageType.LOADING.setPlaceholders(player)
            ),
            EnumItem.GIFT_INVENTORY.getSlot()
         );
      }

      InventoryUtils.inventoryItem(
         player,
         invMysteryVault,
         EnumItem.MYSTERY_BOX_INFORMATION.getItemStack(),
         Arrays.asList("{MYSTERY_DUST}", "{MYSTERY_BOXES}", "{RECENT_LOOT_1}", "{RECENT_LOOT_2}", "{RECENT_LOOT_3}", "{RECENT_LOOT_4}", "{RECENT_LOOT_5}"),
         Arrays.asList(
            String.valueOf(pManager.getMysteryDust()),
            String.valueOf(pManager.getMysteryBoxes()),
            pManager.getRecentLootsFound() != null
                  && pManager.getRecentLootsFound().length >= 1
                  && pManager.getRecentLootsFound()[0] != null
                  && (pManager.getRecentLootsFound()[0] == null || !pManager.getRecentLootsFound()[0].toString().equals(""))
               ? ChatUtil.format(pManager.getRecentLootsFound()[0])
               : MessageType.NO_RECENT_LOOT_FOUND.setPlaceholders(player),
            pManager.getRecentLootsFound() != null
                  && pManager.getRecentLootsFound().length >= 2
                  && pManager.getRecentLootsFound()[1] != null
                  && (pManager.getRecentLootsFound()[1] == null || !pManager.getRecentLootsFound()[1].toString().equals(""))
               ? ChatUtil.format(pManager.getRecentLootsFound()[1])
               : MessageType.NO_RECENT_LOOT_FOUND.setPlaceholders(player),
            pManager.getRecentLootsFound() != null
                  && pManager.getRecentLootsFound().length >= 3
                  && pManager.getRecentLootsFound()[2] != null
                  && (pManager.getRecentLootsFound()[2] == null || !pManager.getRecentLootsFound()[2].toString().equals(""))
               ? ChatUtil.format(pManager.getRecentLootsFound()[2])
               : MessageType.NO_RECENT_LOOT_FOUND.setPlaceholders(player),
            pManager.getRecentLootsFound() != null
                  && pManager.getRecentLootsFound().length >= 4
                  && pManager.getRecentLootsFound()[3] != null
                  && (pManager.getRecentLootsFound()[3] == null || !pManager.getRecentLootsFound()[3].toString().equals(""))
               ? ChatUtil.format(pManager.getRecentLootsFound()[3])
               : MessageType.NO_RECENT_LOOT_FOUND.setPlaceholders(player),
            pManager.getRecentLootsFound() != null
                  && pManager.getRecentLootsFound().length >= 5
                  && pManager.getRecentLootsFound()[4] != null
                  && (pManager.getRecentLootsFound()[4] == null || !pManager.getRecentLootsFound()[4].toString().equals(""))
               ? ChatUtil.format(pManager.getRecentLootsFound()[4])
               : MessageType.NO_RECENT_LOOT_FOUND.setPlaceholders(player)
         ),
         EnumItem.MYSTERY_BOX_INFORMATION.getSlot()
      );
      if (EnumItem.CRAFT_MYSTERY_BOXES.show()) {
         InventoryUtils.inventoryItem(
            player,
            invMysteryVault,
            EnumItem.CRAFT_MYSTERY_BOXES.getItemStack(),
            Arrays.asList("{MYSTERY_DUST}", "{MYSTERY_BOXES}"),
            Arrays.asList(String.valueOf(pManager.getMysteryDust()), String.valueOf(pManager.getMysteryBoxes())),
            EnumItem.CRAFT_MYSTERY_BOXES.getSlot()
         );
      }

      if (EnumItem.MYSTERY_VAULT_ANIMATIONS.show()) {
         InventoryUtils.inventoryItem(
            player,
            invMysteryVault,
            EnumItem.MYSTERY_VAULT_ANIMATIONS.getDisplayName(),
            EnumItem.MYSTERY_VAULT_ANIMATIONS.getMaterial(),
            EnumItem.MYSTERY_VAULT_ANIMATIONS.getLore(),
            EnumItem.MYSTERY_VAULT_ANIMATIONS.getSlot()
         );
      }

      if (EnumItem.OPEN_MULTIPLE_BOXES_ITEM.show()) {
         InventoryUtils.inventoryItem(
            player,
            invMysteryVault,
            EnumItem.OPEN_MULTIPLE_BOXES_ITEM.getDisplayName(),
            EnumItem.OPEN_MULTIPLE_BOXES_ITEM.getMaterial(),
            EnumItem.OPEN_MULTIPLE_BOXES_ITEM.getLore(),
            EnumItem.OPEN_MULTIPLE_BOXES_ITEM.getSlot()
         );
      }

      InventoryUtils.fillItems(invMysteryVault);
      player.openInventory(invMysteryVault);
      pManager.setCurrentMysteryVaultPage(page);
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onInvClickMysteryVault(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();
      if (VersionInventory.getTitle(event).startsWith(ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getMysteryVaultGUIName()))) {
         if (event.getClickedInventory() == null || event.getClickedInventory().getSize() != 54 || event.getClickedInventory().getType() != InventoryType.CHEST
            )
          {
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

         if (!GadgetsMenu.getGadgetsMenuData().isMysteryBoxesEnabled() || !WorldUtils.isWorldEnabled(player, true)) {
            SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
            player.closeInventory();
            event.setCancelled(true);
            return;
         }

         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (ItemUtils.getCurrentItem(event, EnumItem.PREVIOUS_PAGE.getDisplayName(), EnumItem.PREVIOUS_PAGE.getSlot())) {
            openMysteryVaultMenu(player, pManager.getCurrentMysteryVaultPage() - 1);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.NEXT_PAGE.getDisplayName(), EnumItem.NEXT_PAGE.getSlot())) {
            openMysteryVaultMenu(player, pManager.getCurrentMysteryVaultPage() + 1);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.CRAFT_MYSTERY_BOXES.getDisplayName(), EnumItem.CRAFT_MYSTERY_BOXES.getSlot())) {
            MysteryBoxesCraftingMenu.openMysteryBoxesCraftingMenu(player);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.GIFT_INVENTORY.getDisplayName(), EnumItem.GIFT_INVENTORY.getSlot()) && pManager.isLoaded()) {
            GiftInventoryMenu.openGiftInventoryMenu(player, 1);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.LOADING_MYSTERY_BOXES.getDisplayName(), EnumItem.LOADING_MYSTERY_BOXES.getSlot())) {
            openMysteryVaultMenu(player, 1);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.MYSTERY_VAULT_ANIMATIONS.getDisplayName(), EnumItem.MYSTERY_VAULT_ANIMATIONS.getSlot())) {
            MysteryVaultAnimationsMenu.openMysteryVaultAnimationsMenu(player);
            event.setCancelled(true);
            return;
         }

         if (ItemUtils.getCurrentItem(event, EnumItem.OPEN_MULTIPLE_BOXES_ITEM.getDisplayName(), EnumItem.OPEN_MULTIPLE_BOXES_ITEM.getSlot())) {
            OpenMultipleBoxesMenu.openOpenMultipleBoxesMenu(player);
            event.setCancelled(true);
            return;
         }

         if (event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_1.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_2.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_3.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_4.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_5.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.GIFTED_MYSTERY_BOX_1.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.GIFTED_MYSTERY_BOX_2.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.GIFTED_MYSTERY_BOX_3.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.GIFTED_MYSTERY_BOX_4.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.GIFTED_MYSTERY_BOX_5.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.CRAFTED_MYSTERY_BOX_1.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.CRAFTED_MYSTERY_BOX_2.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.CRAFTED_MYSTERY_BOX_3.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.CRAFTED_MYSTERY_BOX_4.getDisplayName()))
            || event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.CRAFTED_MYSTERY_BOX_5.getDisplayName()))) {
            for (MysteryVault activatedVault : MysteryVaultManager.activatedVaults()) {
               if (activatedVault == pManager.getSelectedMysteryVault()) {
                  player.sendMessage(MessageType.OPEN_MYSTERY_VAULT_AT_A_TIME.setPlaceholders(player));
                  player.closeInventory();
                  event.setCancelled(true);
                  return;
               }
            }

            if (pManager.isOpeningMysteryBox()) {
               player.sendMessage(MessageType.CAN_ONLY_OPEN_ONE_MYSTERY_BOX.setPlaceholders(player));
               player.closeInventory();
               event.setCancelled(true);
               return;
            }

            if (pManager.getSelectedMysteryVault() == null) {
               player.sendMessage(MessageType.ERROR.setPlaceholders(player));
               player.closeInventory();
               event.setCancelled(true);
               return;
            }

            int i = 0;
            int currentPage = pManager.getCurrentMysteryVaultPage();

            for (int slot : GInventory.LAY_OUT_36_I.getLayOut()) {
               if (ItemUtils.getCurrentItem(event, slot)) {
                  MysteryBoxes box;
                  try {
                     box = pManager.mysteryBoxes().get(currentPage == 1 ? i : (currentPage - 1) * 36 + i);
                  } catch (IndexOutOfBoundsException e) {
                     break;
                  }

                  if (box.isExpirable() && box.isExpired()) {
                     openMysteryVaultMenu(player, pManager.getCurrentMysteryVaultPage());
                     player.sendMessage(MessageType.MYSTERY_BOX_WAS_EXPIRED.setPlaceholders(player));
                     event.setCancelled(true);
                     return;
                  }

                  if ((
                        event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_1.getDisplayName()))
                           || event.getCurrentItem()
                              .getItemMeta()
                              .getDisplayName()
                              .equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_2.getDisplayName()))
                           || event.getCurrentItem()
                              .getItemMeta()
                              .getDisplayName()
                              .equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_3.getDisplayName()))
                           || event.getCurrentItem()
                              .getItemMeta()
                              .getDisplayName()
                              .equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_4.getDisplayName()))
                           || event.getCurrentItem()
                              .getItemMeta()
                              .getDisplayName()
                              .equals(ChatUtil.format(MysteryBoxType.NORMAL_MYSTERY_BOX_5.getDisplayName()))
                     )
                     && box.isRequiredPermission()
                     && PermissionUtils.noPermission(
                        player, box.getMysteryBoxType().getPermission(), EnumPermission.OPEN_ALL_MYSTERY_BOXES.getPermission(), true
                     )) {
                     if (EnumItem.NO_PERMISSION.isPlaySoundEnabled()) {
                        EnumItem.NO_PERMISSION.getSound().playSound(player, 1.0F, 0.5F);
                     }

                     if (EnumItem.NO_PERMISSION.isCloseGUIMenuAfterSelect()) {
                        player.closeInventory();
                     }

                     event.setCancelled(true);
                     return;
                  }

                  pManager.setSelectedMysteryBox(box);
                  ConfirmOpenMysteryBoxMenu.openConfirmOpenMysteryBoxMenu(player);
                  event.setCancelled(true);
                  break;
               }

               i++;
            }

            event.setCancelled(true);
         }

         event.setCancelled(true);
      }
   }
}
