package com.yapzhenyie.GadgetsMenu.database;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.animations.AnimationType;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;
import org.bukkit.OfflinePlayer;

public abstract class DatabaseUtils {
   protected DatabaseManager databaseManager;

   public DatabaseUtils(DatabaseManager databaseManager) {
      this.databaseManager = databaseManager;
   }

   protected void logFailedRead(String value, SQLException e) {
      LoggerManager.severe(
         "Failed to read %s from the %s database. Falling back to the default value.", value, GadgetsMenu.getGadgetsMenuData().getDatabaseStorage().getName()
      );
      if (e != null) {
         e.printStackTrace();
      }
   }

   public abstract void initPlayerStats(PlayerManager var1);

   public abstract void savePlayerStats(int var1, String var2);

   public abstract boolean isExist(OfflinePlayer var1);

   public abstract int getUID(UUID var1);

   public abstract int getMysteryDust(UUID var1);

   public abstract boolean addMysteryDust(UUID var1, int var2);

   public abstract boolean removeMysteryDust(UUID var1, int var2);

   public abstract boolean setMysteryDust(UUID var1, int var2);

   public abstract void setPetName(OfflinePlayerManager var1, String var2);

   public abstract int getMysteryGiftPacks(OfflinePlayerManager var1);

   public abstract void addMysteryGiftPacks(OfflinePlayerManager var1, int var2);

   public abstract void removeMysteryGiftPacks(OfflinePlayerManager var1, int var2);

   public abstract int getMysteryGiftSent(OfflinePlayerManager var1);

   public abstract void addMysteryGiftSent(OfflinePlayerManager var1, int var2);

   public abstract int getMysteryGiftReceived(OfflinePlayerManager var1);

   public abstract void addMysteryGiftReceived(OfflinePlayerManager var1, int var2);

   public abstract void setSeeSelfMorph(OfflinePlayerManager var1, boolean var2);

   public abstract boolean canSeeSelfMorph(OfflinePlayerManager var1);

   public abstract void setCooldownBypass(OfflinePlayerManager var1, boolean var2);

   public abstract boolean isCooldownBypass(OfflinePlayerManager var1);

   public abstract AnimationType getMysteryVaultAnimation(OfflinePlayerManager var1);

   public abstract void setMysteryVaultAnimation(OfflinePlayerManager var1, AnimationType var2);

   public abstract String getRecentLootsFound(OfflinePlayerManager var1);

   public abstract List<String> getEquippedCosmetics(List<String> var1, int var2);

   public abstract void syncEquippedCosmetics(List<String> var1, List<String> var2, int var3);

   public abstract boolean loadMysteryBoxes(PlayerManager var1);

   public abstract int getMysteryBoxes(OfflinePlayerManager var1);

   public abstract void addMysteryBox(UUID var1, int var2, MysteryBoxes var3);

   public abstract void removeMysteryBox(int var1, MysteryBoxes var2);
}
