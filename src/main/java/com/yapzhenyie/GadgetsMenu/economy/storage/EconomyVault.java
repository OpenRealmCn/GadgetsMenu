package com.yapzhenyie.GadgetsMenu.economy.storage;

import com.yapzhenyie.GadgetsMenu.economy.EconomyProvider;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;

public class EconomyVault extends EconomyProvider {
   private static Economy economy = null;

   public EconomyVault() {
      super(EconomyStorage.VAULT);
   }

   @Override
   public boolean hookDependency() {
      RegisteredServiceProvider<Economy> economyProvider = Bukkit.getServer().getServicesManager().getRegistration(Economy.class);
      if (economyProvider != null) {
         economy = (Economy)economyProvider.getProvider();
      }

      return economy != null;
   }

   @Override
   public int getBalance(OfflinePlayerManager pManager) {
      return (int)economy.getBalance(pManager.getPlayer());
   }

   @Override
   public boolean addBalance(OfflinePlayerManager pManager, int amount) {
      EconomyResponse response = economy.depositPlayer(pManager.getPlayer(), amount);
      return response.transactionSuccess();
   }

   @Override
   public boolean setBalance(OfflinePlayerManager pManager, int amount) {
      EconomyResponse response1 = economy.withdrawPlayer(pManager.getPlayer(), this.getBalance(pManager));
      EconomyResponse response2 = economy.depositPlayer(pManager.getPlayer(), amount);
      return response1.transactionSuccess() && response2.transactionSuccess();
   }

   @Override
   public boolean removeBalance(OfflinePlayerManager pManager, int amount) {
      EconomyResponse response = economy.withdrawPlayer(pManager.getPlayer(), amount);
      return response.transactionSuccess();
   }
}
