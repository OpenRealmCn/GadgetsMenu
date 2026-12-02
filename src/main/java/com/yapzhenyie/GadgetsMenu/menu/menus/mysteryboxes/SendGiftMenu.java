package com.yapzhenyie.GadgetsMenu.menu.menus.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.GInventory;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.InventoryUtils;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventory;
import com.yapzhenyie.GadgetsMenu.utils.version.VersionInventoryView;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.scheduler.BukkitRunnable;

public class SendGiftMenu implements Listener {
   public static void openSendGiftMenu(final Player player, int page) {
      int size = Bukkit.getOnlinePlayers().size();
      int maxPages = GInventory.getMaxPagesAmount(36, size);
      if (page <= 0) {
         page = 1;
      }

      if (page > 1 && maxPages < page) {
         page = 1;
      }

      Inventory invSendGift = Bukkit.createInventory(null, 54, GadgetsMenu.getGadgetsMenuData().getSendGiftGUIName());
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

      InventoryUtils.inventoryItem(
         player,
         invSendGift,
         EnumItem.MYSTERY_GIFT_SEND_GIFT.getDisplayName(),
         EnumItem.MYSTERY_GIFT_SEND_GIFT.getMaterial(),
         EnumItem.MYSTERY_GIFT_SEND_GIFT.getLore(),
         EnumItem.MYSTERY_GIFT_SEND_GIFT.getSlot()
      );
      int pslot = 0;

      for (Player players : Bukkit.getOnlinePlayers()) {
         if (players != player && players.isOnline()) {
            pslot++;
            if (pslot >= from && pslot <= to) {
               try {
                  int slot = GInventory.LAY_OUT_36_II.getLayOut()[i++];
                  InventoryUtils.inventoryItem(
                     player, invSendGift, MessageType.LOADING.setPlaceholders(player), new GMaterial(EnumMaterial.PLAYER_HEAD), null, slot
                  );
                  Bukkit.getScheduler()
                     .runTaskAsynchronously(
                        GadgetsMenu.getInstance(),
                        () -> InventoryUtils.inventorySkull(
                           player,
                           invSendGift,
                           EnumItem.PLAYER_SEND_GIFT.getDisplayName().replace("{PLAYER}", players.getName()),
                           EnumItem.PLAYER_SEND_GIFT.getLore(),
                           null,
                           players,
                           slot
                        )
                     );
               } catch (Exception e) {
                  player.sendMessage(MessageType.ERROR.setPlaceholders(player));
                  e.printStackTrace();
                  return;
               }
            }
         }
      }

      if (EnumItem.GO_BACK.show()) {
         InventoryUtils.inventoryItem(player, invSendGift, EnumItem.GO_BACK.getItemStack(), 49);
      }

      if (page > 1) {
         InventoryUtils.inventoryItem(player, invSendGift, EnumItem.PREVIOUS_PAGE.getItemStack(), "{PAGE}", String.valueOf(page - 1), 45);
      }

      if (page < maxPages) {
         InventoryUtils.inventoryItem(player, invSendGift, EnumItem.NEXT_PAGE.getItemStack(), "{PAGE}", String.valueOf(page + 1), 53);
      }

      if (!GadgetsMenu.getPlayerManager(player).isRefreshTaskActivated()) {
         (new BukkitRunnable() {
               public void run() {
                  if (player.getOpenInventory() != null
                     && VersionInventoryView.getType(player) == InventoryType.CHEST
                     && VersionInventoryView.getTitle(player).equals(GadgetsMenu.getGadgetsMenuData().getSendGiftGUIName())) {
                     SendGiftMenu.openSendGiftMenu(player, GadgetsMenu.getPlayerManager(player).getCurrentSendGiftPage());
                  } else {
                     GadgetsMenu.getPlayerManager(player).setRefreshTaskActivated(false);
                     this.cancel();
                  }
               }
            })
            .runTaskTimer(GadgetsMenu.getInstance(), 200L, 200L);
         GadgetsMenu.getPlayerManager(player).setRefreshTaskActivated(true);
      }

      InventoryUtils.fillItems(invSendGift);
      player.openInventory(invSendGift);
      GadgetsMenu.getPlayerManager(player).setCurrentSendGiftPage(page);
   }

   @EventHandler
   public void onInvClickSendGiftMenu(InventoryClickEvent event) {
      Player player = (Player)event.getWhoClicked();
      if (VersionInventory.getTitle(event, true).equals(GadgetsMenu.getGadgetsMenuData().getSendGiftGUIName())) {
         if (event.getClickedInventory() == null || event.getClickedInventory().getSize() != 54 || event.getClickedInventory().getType() != InventoryType.CHEST
            )
          {
            event.setCancelled(true);
         } else if (event.getCurrentItem() == null
            || event.getCurrentItem().getItemMeta() == null
            || event.getCurrentItem().getItemMeta().getDisplayName() == null) {
            event.setCancelled(true);
         } else if (event.getClick() != ClickType.SHIFT_LEFT
            && event.getClick() != ClickType.SHIFT_RIGHT
            && event.getClick() != ClickType.NUMBER_KEY
            && event.getClick() != ClickType.UNKNOWN) {
            if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesEnabled() && WorldUtils.isWorldEnabled(player, true)) {
               if (ItemUtils.getCurrentItem(event, EnumItem.GO_BACK.getItemStack(), 49)) {
                  GiftInventoryMenu.openGiftInventoryMenu(player, 1);
                  event.setCancelled(true);
               } else if (ItemUtils.getCurrentItem(event, EnumItem.PREVIOUS_PAGE.getDisplayName(), 45)) {
                  openSendGiftMenu(player, GadgetsMenu.getPlayerManager(player).getCurrentSendGiftPage() - 1);
                  event.setCancelled(true);
               } else if (ItemUtils.getCurrentItem(event, EnumItem.NEXT_PAGE.getDisplayName(), 53)) {
                  openSendGiftMenu(player, GadgetsMenu.getPlayerManager(player).getCurrentSendGiftPage() + 1);
                  event.setCancelled(true);
               } else {
                  for (int slot : GInventory.LAY_OUT_36_II.getLayOut()) {
                     if (ItemUtils.getCurrentItem(event, slot) && !ChatUtil.stripColor(event.getCurrentItem().getItemMeta().getDisplayName()).equals("")) {
                        Player selectedPlayer = Bukkit.getPlayer(ChatUtil.stripColor(event.getCurrentItem().getItemMeta().getDisplayName()));
                        if (selectedPlayer != null && selectedPlayer != player && selectedPlayer.isOnline()) {
                           GadgetsMenu.getPlayerManager(player).setSelectedSendGiftPlayer(selectedPlayer);
                           ConfirmSendGiftMenu.openConfirmSendGiftMenu(player);
                           event.setCancelled(true);
                           return;
                        }

                        player.sendMessage(MessageType.ERROR.setPlaceholders(player));
                        player.closeInventory();
                        event.setCancelled(true);
                        return;
                     }
                  }

                  event.setCancelled(true);
               }
            } else {
               SoundEffect.ENTITY_ENDERMAN_TELEPORT.playSound(player, 1.0F, 0.5F);
               player.closeInventory();
               event.setCancelled(true);
            }
         } else {
            event.setCancelled(true);
            player.updateInventory();
         }
      }
   }
}
