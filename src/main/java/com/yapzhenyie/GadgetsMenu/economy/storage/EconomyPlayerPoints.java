package com.yapzhenyie.GadgetsMenu.economy.storage;

import com.yapzhenyie.GadgetsMenu.economy.EconomyProvider;
import com.yapzhenyie.GadgetsMenu.economy.EconomyStorage;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import org.black_ixx.playerpoints.PlayerPoints;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

public class EconomyPlayerPoints extends EconomyProvider {
   public static PlayerPoints playerPoints;

   public EconomyPlayerPoints() {
      super(EconomyStorage.PLAYERPOINTS);
   }

   @Override
   public boolean hookDependency() {
      Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("PlayerPoints");
      playerPoints = PlayerPoints.class.cast(plugin);
      return playerPoints != null;
   }

   @Override
   public int getBalance(OfflinePlayerManager pManager) {
      return playerPoints.getAPI().look(pManager.getUUID());
   }

   @Override
   public boolean addBalance(OfflinePlayerManager pManager, int amount) {
      return playerPoints.getAPI().give(pManager.getUUID(), amount);
   }

   @Override
   public boolean setBalance(OfflinePlayerManager pManager, int amount) {
      return playerPoints.getAPI().set(pManager.getUUID(), amount);
   }

   @Override
   public boolean removeBalance(OfflinePlayerManager pManager, int amount) {
      return playerPoints.getAPI().take(pManager.getUUID(), amount);
   }
}
