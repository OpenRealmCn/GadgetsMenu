package com.yapzhenyie.GadgetsMenu.economy;

import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;

public interface IEconomy {
   int getBalance(OfflinePlayerManager var1);

   boolean addBalance(OfflinePlayerManager var1, int var2);

   boolean setBalance(OfflinePlayerManager var1, int var2);

   boolean removeBalance(OfflinePlayerManager var1, int var2);
}
