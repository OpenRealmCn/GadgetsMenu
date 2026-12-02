package com.yapzhenyie.GadgetsMenu.economy.storage;

import com.yapzhenyie.GadgetsMenu.economy.EconomyProvider;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import su.nightexpress.excellenteconomy.api.ExcellentEconomyAPI;
import su.nightexpress.excellenteconomy.api.currency.ExcellentCurrency;

public class EconomyCoinsEngine extends EconomyProvider {
   public ExcellentCurrency currency;
   private ExcellentEconomyAPI economyAPI;

   public EconomyCoinsEngine() {
      super(EconomyStorage.COINS_ENGINE);
   }

   @Override
   public boolean hookDependency() {
      if (this.getEconomyStorage().getAdditionalParams() != null && this.getEconomyStorage().getAdditionalParams().length() != 0) {
         RegisteredServiceProvider<ExcellentEconomyAPI> provider = Bukkit.getServer().getServicesManager().getRegistration(ExcellentEconomyAPI.class);
         if (provider != null) {
            this.economyAPI = (ExcellentEconomyAPI)provider.getProvider();
            this.currency = this.economyAPI.getCurrency(this.getEconomyStorage().getAdditionalParams());
         }

         return provider != null && this.currency != null;
      } else {
         return false;
      }
   }

   @Override
   public int getBalance(OfflinePlayerManager pManager) {
      return pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null
         ? (int)this.economyAPI.getBalance(pManager.getPlayer().getPlayer(), this.currency)
         : 0;
   }

   @Override
   public boolean addBalance(OfflinePlayerManager pManager, int amount) {
      if (pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null) {
         this.economyAPI.deposit(pManager.getPlayer().getPlayer(), this.currency, amount);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean setBalance(OfflinePlayerManager pManager, int amount) {
      if (pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null) {
         this.economyAPI.setBalance(pManager.getPlayer().getPlayer(), this.currency, amount);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean removeBalance(OfflinePlayerManager pManager, int amount) {
      if (pManager.getPlayer() != null && pManager.getPlayer().getPlayer() != null) {
         this.economyAPI.withdraw(pManager.getPlayer().getPlayer(), this.currency, amount);
         return true;
      } else {
         return false;
      }
   }
}
