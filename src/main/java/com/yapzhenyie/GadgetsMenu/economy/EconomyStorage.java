package com.yapzhenyie.GadgetsMenu.economy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public class EconomyStorage {
   private static final List<EconomyStorage> ECONOMY_STORAGES = new ArrayList<>();
   public static final EconomyStorage COINSAPI = new EconomyStorage("CoinsAPI", "CoinsAPINB", false);
   public static final EconomyStorage DEFAULT = new EconomyStorage("Default", "GadgetsMenu", true, false, null);
   public static final EconomyStorage PLAYERPOINTS = new EconomyStorage("PlayerPoints", "PlayerPoints", false);
   public static final EconomyStorage VAULT = new EconomyStorage("Vault", "Vault", false);
   public static final EconomyStorage TOKEN_MANAGER = new EconomyStorage("TokenManager", "TokenManager", false);
   public static final EconomyStorage COINS_ENGINE = new EconomyStorage("CoinsEngine", "CoinsEngine", false);
   private final String storageIdentifier;
   private final String pluginName;
   private final boolean isDefaultStorage;
   private final boolean isCustomStorage;
   private String additionalParams;

   public EconomyStorage(String storageIdentifier, String pluginName) {
      this(storageIdentifier, pluginName, true);
   }

   public EconomyStorage(String storageIdentifier, String pluginName, String additionalParams) {
      this(storageIdentifier, pluginName, false, true, additionalParams);
   }

   private EconomyStorage(String storageIdentifier, String pluginName, boolean isCustomStorage) {
      this(storageIdentifier, pluginName, false, isCustomStorage, null);
   }

   private EconomyStorage(String storageIdentifier, String pluginName, boolean isDefaultStorage, boolean isCustomStorage, String additionalParams) {
      this.storageIdentifier = storageIdentifier.toLowerCase(Locale.ROOT);
      this.pluginName = pluginName;
      this.isDefaultStorage = isDefaultStorage;
      this.isCustomStorage = isCustomStorage;
      this.additionalParams = additionalParams;
      if (!ECONOMY_STORAGES.contains(this)) {
         ECONOMY_STORAGES.add(this);
      }
   }

   public String getStorageIdentifier() {
      return this.storageIdentifier;
   }

   public String getPluginName() {
      return this.pluginName;
   }

   public boolean isDefaultStorage() {
      return this.isDefaultStorage;
   }

   public boolean isCustomStorage() {
      return this.isCustomStorage;
   }

   public boolean isPluginEnabled() {
      return Bukkit.getPluginManager().isPluginEnabled(this.pluginName);
   }

   public String getAdditionalParams() {
      return this.additionalParams;
   }

   public void setAdditionalParams(String additionalParams) {
      this.additionalParams = additionalParams;
   }

   @Override
   public String toString() {
      return "EconomyStorage{storageIdentifier='"
         + this.storageIdentifier
         + '\''
         + ", pluginName='"
         + this.pluginName
         + '\''
         + ", isDefaultStorage="
         + this.isDefaultStorage
         + ", isCustomStorage="
         + this.isCustomStorage
         + ", additionalParams='"
         + this.additionalParams
         + '\''
         + '}';
   }

   public static EconomyStorage addEconomyStorage(@NotNull String storageIdentifier, @NotNull String pluginName) throws Exception {
      return addEconomyStorage(storageIdentifier, pluginName, null);
   }

   public static EconomyStorage addEconomyStorage(@NotNull String storageIdentifier, @NotNull String pluginName, String additionalParams) throws Exception {
      for (EconomyStorage extension : ECONOMY_STORAGES) {
         if (extension.getStorageIdentifier().equalsIgnoreCase(storageIdentifier)) {
            throw new Exception("The economy storage with identifier - '" + storageIdentifier + "' already exists.");
         }
      }

      return new EconomyStorage(storageIdentifier, pluginName, additionalParams);
   }

   public static EconomyStorage getEconomyStorageByIdentifier(String storageIdentifier) {
      return ECONOMY_STORAGES.stream().filter(extension -> extension.getStorageIdentifier().equalsIgnoreCase(storageIdentifier)).findFirst().orElse(null);
   }
}
