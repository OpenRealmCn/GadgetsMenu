package com.yapzhenyie.GadgetsMenu.player;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.updater.UpdaterManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class GPlayer {
   private Map<UUID, PlayerManager> playerCache = new ConcurrentHashMap<>();

   public PlayerManager getPlayerManager(Player player) {
      synchronized (this) {
         PlayerManager var10000;
         try {
            PlayerManager p = this.playerCache.get(player.getUniqueId());
            if (p == null) {
               return this.create(player);
            }

            var10000 = p;
         } catch (NullPointerException e) {
            return null;
         }

         return var10000;
      }
   }

   public PlayerManager create(Player player) {
      synchronized (this) {
         PlayerManager customPlayer = new PlayerManager(player.getUniqueId());
         this.playerCache.put(player.getUniqueId(), customPlayer);
         return customPlayer;
      }
   }

   public boolean remove(Player player) {
      synchronized (this) {
         if (this.playerCache.containsKey(player.getUniqueId())) {
            PlayerManager pManager = this.getPlayerManager(player);
            if (pManager == null) {
               return false;
            }

            pManager.stopAnimation();
            if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesRewardEnabled()) {
               pManager.stopMysteryBoxReward();
            }

            pManager.savePlayerStats(true);
            this.playerCache.remove(player.getUniqueId());
            return true;
         } else {
            return false;
         }
      }
   }

   public Collection<PlayerManager> getGPlayers() {
      synchronized (this) {
         return this.playerCache.values();
      }
   }

   public void initPlayer(Player player) {
      if (player.isOnline()) {
         this.create(player);
         PlayerManager pManager = this.getPlayerManager(player);
         if (GadgetsMenu.getDatabaseManager().getConnection() != null) {
            GadgetsMenu.getDatabaseManager().getDatabaseUtils().initPlayerStats(pManager);
         }

         pManager.initCacheData();
         if (GadgetsMenu.getGadgetsMenuData().isGiveMenuSelectorOnJoin()
            && player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())
            && WorldUtils.isWorldEnabled(player.getWorld())) {
            pManager.giveMenuSelector();
         }

         if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesEnabled() && GadgetsMenu.getGadgetsMenuData().isMysteryBoxesRewardEnabled()) {
            pManager.startMysteryBoxReward();
         }

         if (GadgetsMenu.getGadgetsMenuData().syncCosmeticsOnJoin()) {
            pManager.loadSelectedCosmetics();
         }

         if (GadgetsMenu.getGadgetsMenuData().isCheckUpdateEnabled()
            && GadgetsMenu.getUpdaterChecker() != null
            && GadgetsMenu.getUpdaterChecker().isOutdated()
            && (player.isOp() || player.hasPermission(EnumPermission.COMMAND_CHECK_UPDATE.getPermission()))) {
            if (UpdaterManager.isDownloadedUpdate()) {
               MessageType.UPDATE_DOWNLOADED.send(player);
            } else {
               player.sendMessage(GadgetsMenu.getGadgetsMenuData().getPrefix() + UpdaterManager.getMessage());
            }
         }
      }
   }

   public void initPlayers() {
      for (Player player : Bukkit.getOnlinePlayers()) {
         if (!player.isOnline()) {
            return;
         }

         PlayerManager pManager = this.getPlayerManager(player);
         if (GadgetsMenu.getDatabaseManager().getConnection() != null) {
            GadgetsMenu.getDatabaseManager().getDatabaseUtils().initPlayerStats(pManager);
         }

         pManager.initCacheData();
         if (GadgetsMenu.getGadgetsMenuData().isGiveMenuSelectorOnJoin()
            && player.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())
            && WorldUtils.isWorldEnabled(player.getWorld())) {
            pManager.giveMenuSelector();
         }

         if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesEnabled() && GadgetsMenu.getGadgetsMenuData().isMysteryBoxesRewardEnabled()) {
            pManager.startMysteryBoxReward();
         }

         if (GadgetsMenu.getGadgetsMenuData().syncCosmeticsOnJoin()) {
            pManager.loadSelectedCosmetics();
         }

         if (GadgetsMenu.getGadgetsMenuData().isCheckUpdateEnabled()
            && GadgetsMenu.getUpdaterChecker() != null
            && GadgetsMenu.getUpdaterChecker().isOutdated()
            && (player.isOp() || player.hasPermission(EnumPermission.COMMAND_CHECK_UPDATE.getPermission()))) {
            player.sendMessage(GadgetsMenu.getGadgetsMenuData().getPrefix() + UpdaterManager.getMessage());
         }
      }
   }

   public void dispose() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.stopAnimation();
            pManager.savePlayerStats(false);
            pManager.syncSelectedCosmetics(false);
            pManager.unequipActiveCosmetics();
            pManager.removeMenuSelector();
            if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesRewardEnabled()) {
               pManager.stopMysteryBoxReward();
            }
         }
      }

      this.playerCache.clear();
      this.playerCache = null;
   }

   public void clearActiveCosmetics() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipActiveCosmetics();
         }
      }
   }

   public void unequipHat() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipHat();
         }
      }
   }

   public void unequipParticle() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipParticle();
         }
      }
   }

   public void unequipSuit() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipSuit();
         }
      }
   }

   public void unequipGadget() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipGadget();
         }
      }
   }

   public void unequipPet() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipPet();
         }
      }
   }

   public void unequipMorph() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipMorph();
         }
      }
   }

   public void unequipBanner() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipBanner();
         }
      }
   }

   public void unequipEmote() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipEmote();
         }
      }
   }

   public void unequipCloak() {
      for (PlayerManager pManager : this.playerCache.values()) {
         if (pManager.getPlayer() != null && pManager.getPlayer().isOnline()) {
            pManager.unequipCloak();
         }
      }
   }
}
