package com.yapzhenyie.GadgetsMenu.economy.storage;

import com.yapzhenyie.GadgetsMenu.economy.EconomyProvider;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import me.realized.tokenmanager.api.TokenManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class EconomyTokenManager extends EconomyProvider {
   public static TokenManager tokenManager;

   public EconomyTokenManager() {
      super(EconomyStorage.TOKEN_MANAGER);
   }

   @Override
   public boolean hookDependency() {
      Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("TokenManager");
      tokenManager = TokenManager.class.cast(plugin);
      return tokenManager != null;
   }

   @Override
   public int getBalance(OfflinePlayerManager pManager) {
      return pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null
         ? (int)tokenManager.getTokens(pManager.getPlayer().getPlayer()).orElse(0L)
         : 0;
   }

   @Override
   public boolean addBalance(OfflinePlayerManager pManager, int amount) {
      return pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null
         ? tokenManager.addTokens(pManager.getPlayer().getPlayer(), amount)
         : false;
   }

   @Override
   public boolean setBalance(OfflinePlayerManager pManager, int amount) {
      if (pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null) {
         tokenManager.setTokens(pManager.getPlayer().getPlayer(), amount);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean removeBalance(OfflinePlayerManager pManager, int amount) {
      return pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null
         ? tokenManager.removeTokens(pManager.getPlayer().getPlayer(), amount)
         : false;
   }
}
