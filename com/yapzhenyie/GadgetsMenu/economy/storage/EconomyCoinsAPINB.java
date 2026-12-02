package com.yapzhenyie.GadgetsMenu.economy.storage;

import com.yapzhenyie.GadgetsMenu.economy.EconomyProvider;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import de.NeonnBukkit.CoinsAPI.API.CoinsAPI;

public class EconomyCoinsAPINB extends EconomyProvider {
   public EconomyCoinsAPINB() {
      super(EconomyStorage.COINSAPI);
   }

   @Override
   public boolean hookDependency() {
      return true;
   }

   @Override
   public int getBalance(OfflinePlayerManager pManager) {
      return CoinsAPI.getCoinsDB(pManager.getUUID().toString());
   }

   @Override
   public boolean addBalance(OfflinePlayerManager pManager, int amount) {
      CoinsAPI.addCoinsDB(pManager.getUUID().toString(), amount);
      return true;
   }

   @Override
   public boolean setBalance(OfflinePlayerManager pManager, int amount) {
      CoinsAPI.setCoinsDB(pManager.getUUID().toString(), amount);
      return true;
   }

   @Override
   public boolean removeBalance(OfflinePlayerManager pManager, int amount) {
      CoinsAPI.removeCoinsDB(pManager.getUUID().toString(), amount);
      return true;
   }
}
