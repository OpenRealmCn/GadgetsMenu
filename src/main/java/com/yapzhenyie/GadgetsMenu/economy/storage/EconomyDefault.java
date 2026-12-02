package com.yapzhenyie.GadgetsMenu.economy.storage;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.economy.EconomyProvider;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;

public class EconomyDefault extends EconomyProvider {
   public EconomyDefault() {
      super(EconomyStorage.DEFAULT);
   }

   @Override
   public boolean hookDependency() {
      return true;
   }

   @Override
   public int getBalance(OfflinePlayerManager pManager) {
      return GadgetsMenu.getDatabaseManager().getDatabaseUtils().getMysteryDust(pManager.getUUID());
   }

   @Override
   public boolean addBalance(OfflinePlayerManager pManager, int amount) {
      return GadgetsMenu.getDatabaseManager().getDatabaseUtils().addMysteryDust(pManager.getUUID(), amount);
   }

   @Override
   public boolean setBalance(OfflinePlayerManager pManager, int amount) {
      return GadgetsMenu.getDatabaseManager().getDatabaseUtils().setMysteryDust(pManager.getUUID(), amount);
   }

   @Override
   public boolean removeBalance(OfflinePlayerManager pManager, int amount) {
      return GadgetsMenu.getDatabaseManager().getDatabaseUtils().removeMysteryDust(pManager.getUUID(), amount);
   }
}
