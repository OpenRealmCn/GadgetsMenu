package com.yapzhenyie.GadgetsMenu.listeners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types.GadgetFlowerGiver;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types.GadgetScarecrow;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetType;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerToggleSneakEvent;
import org.bukkit.inventory.ItemStack;

public class PlayerListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerJoin(PlayerJoinEvent event) {
      Player player = event.getPlayer();
      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> GadgetsMenu.getGPlayer().initPlayer(player));
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerQuit(PlayerQuitEvent event) {
      Player player = event.getPlayer();
      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      pManager.removeMenuSelector();
      if (GadgetsMenu.getGadgetsMenuData().syncCosmeticsOnJoin()) {
         pManager.syncSelectedCosmetics(true);
      }

      pManager.unequipActiveCosmetics();
      GadgetScarecrow.unequipLitPumpkin(player);
      GadgetFlowerGiver.removeFlower(player);
      GadgetsMenu.getGPlayer().remove(player);
   }

   @EventHandler(priority = EventPriority.LOW)
   public void onPlayerMove(PlayerMoveEvent event) {
      if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesRewardEnabled()) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(event.getPlayer());
         if (event.getFrom().getX() == event.getTo().getX() && event.getFrom().getY() == event.getTo().getY() && event.getFrom().getZ() == event.getTo().getZ()
            )
          {
            pManager.setMoving(false);
         } else if (!pManager.isMoving()) {
            pManager.setMoving(true);
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerChangeWorld(PlayerChangedWorldEvent event) {
      Player player = event.getPlayer();
      if (WorldUtils.isWorldEnabled(event.getFrom())) {
         GadgetsMenu.getPlayerManager(player).cacheEquippedCosmetics();
         GadgetsMenu.getPlayerManager(player).unequipActiveCosmetics();
      }

      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> {
               PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
               if (WorldUtils.isWorldEnabled(player.getWorld())) {
                  pManager.loadEquippedCosmeticsFromCache();
                  if (GadgetsMenu.getGadgetsMenuData().isGiveMenuSelectorOnJoin()
                     && player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())
                     && WorldUtils.isWorldEnabled(player.getWorld())) {
                     pManager.giveMenuSelector();
                  } else {
                     Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> pManager.removeMenuSelector());
                  }
               } else {
                  Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> {
                     GadgetsMenu.getPlayerManager(player).unequipActiveCosmetics();
                     GadgetsMenu.getPlayerManager(player).removeMenuSelector();
                  });
               }
            }
         );
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerDeath(PlayerDeathEvent event) {
      if (event.getEntity() instanceof Player && !event.getEntity().hasMetadata("NPC") && WorldUtils.isWorldEnabled(event.getEntity().getWorld())) {
         Player player = event.getEntity();
         int slot = GadgetsMenu.getGadgetsMenuData().getMenuSelectorSlot();
         if (GadgetsMenu.getGadgetsMenuData().isGiveMenuSelectorOnJoin()
            && player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())
            && player.getInventory().getItem(slot) != null
            && player.getInventory().getItem(slot).hasItemMeta()
            && GadgetsMenu.getNMSManager().hasNBTTag(player.getInventory().getItem(slot), "Menu_Selector")) {
            event.getDrops().remove(player.getInventory().getItem(slot));
            player.getInventory().setItem(slot, null);
         }

         GadgetsMenu.getPlayerManager(player).cacheEquippedCosmetics();
         GadgetsMenu.getPlayerManager(player).unequipActiveCosmetics();
         List<ItemStack> drops = event.getDrops();
         List<ItemStack> dropsToRemove = new ArrayList<>();

         for (ItemStack drop : drops) {
            if (drop != null && drop.hasItemMeta() && drop.getItemMeta().hasDisplayName() && GadgetsMenu.getNMSManager().hasNBTTag(drop, "Cosmetics")) {
               dropsToRemove.add(drop);
            }
         }

         event.getDrops().removeAll(dropsToRemove);
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerRespawn(PlayerRespawnEvent event) {
      Player player = event.getPlayer();
      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         if (WorldUtils.isWorldEnabled(player.getWorld())) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
            if (pManager != null) {
               if (GadgetsMenu.getGadgetsMenuData().isGiveMenuSelectorOnJoin() && player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())) {
                  pManager.giveMenuSelector();
               }

               pManager.loadEquippedCosmeticsFromCache();
            }
         }
      });
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onToggleSneak(PlayerToggleSneakEvent event) {
      if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld())) {
         GadgetsMenu.getNMSManager().leaveVehicle(event.getPlayer());
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onGameModeChange(PlayerGameModeChangeEvent event) {
      if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld())) {
         if (event.getNewGameMode() == GameMode.SPECTATOR) {
            GadgetsMenu.getNMSManager().leaveVehicle(event.getPlayer());
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerTeleport(PlayerTeleportEvent event) {
      if (event.getFrom() != null && event.getTo() != null) {
         if (WorldUtils.isWorldEnabled(event.getFrom().getWorld()) && WorldUtils.isWorldEnabled(event.getTo().getWorld())) {
            if (event.getFrom().getWorld() == event.getTo().getWorld()) {
               if (!(event.getFrom().distance(event.getTo()) < 512.0)) {
                  PlayerManager pManager = GadgetsMenu.getPlayerManager(event.getPlayer());
                  if (pManager.getSelectedPet() != null) {
                     PetType cacheEquippedPet = pManager.getSelectedPet();
                     pManager.unequipPet();
                     Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), () -> {
                        if (!PermissionUtils.noPermission(event.getPlayer(), cacheEquippedPet.getPermission(), EnumPermission.PETS.getPermission(), false)) {
                           pManager.equipPet(cacheEquippedPet);
                        }
                     }, 10L);
                  }
               }
            }
         }
      }
   }

   @EventHandler(priority = EventPriority.HIGHEST)
   public void onCommand(PlayerCommandPreprocessEvent event) {
      if (WorldUtils.isWorldEnabled(event.getPlayer().getWorld()) && GadgetsMenu.getPlayerManager(event.getPlayer()).isCosmeticActivated()) {
         for (String cmd : GadgetsMenu.getGadgetsMenuData().getDisabledCommands()) {
            if (event.getMessage().replace("/", "").toLowerCase().startsWith(cmd) || event.getMessage().replace("/", "").toLowerCase().equalsIgnoreCase(cmd)) {
               MessageType.DISABLED_COMMAND_WHILE_COSMETICS_ACTIVATED.send(event.getPlayer());
               event.setCancelled(true);
               return;
            }
         }
      }
   }
}
