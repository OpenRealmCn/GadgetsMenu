package com.yapzhenyie.GadgetsMenu.economy;

import com.google.common.collect.ImmutableSet;
import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.exception.EconomyStorageHookException;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;

public class EconomyStorageManager {
   private static final String economyStoragePrefix = "[Economy Storage] ";
   private static EconomyStorageManager instance;
   @NotNull
   private final GadgetsMenu plugin = GadgetsMenu.getInstance();
   @NotNull
   private final Map<String, EconomyProvider> ECONOMY_PROVIDER_LIST = new ConcurrentHashMap<>();
   private EconomyProvider activeEconomyProvider;

   private EconomyStorageManager() {
   }

   public final boolean register(@NotNull EconomyProvider economyProvider) throws EconomyStorageHookException {
      return this.register(economyProvider, false);
   }

   public final boolean register(@NotNull EconomyProvider economyProvider, boolean setAsActiveEconomyStorage) throws EconomyStorageHookException {
      if (economyProvider != null && economyProvider.isDependencyEnabled()) {
         if (this.ECONOMY_PROVIDER_LIST.containsKey(economyProvider.getEconomyStorage().getStorageIdentifier().toLowerCase(Locale.ROOT))) {
            LoggerManager.severe(
               "[Economy Storage] Duplicate economy storage registration detected. Economy storage %s is already registered.",
               economyProvider.getEconomyStorage().getStorageIdentifier()
            );
            return false;
         }

         boolean isSuccess = economyProvider.hookDependency();
         if (isSuccess) {
            this.ECONOMY_PROVIDER_LIST.put(economyProvider.getEconomyStorage().getStorageIdentifier().toLowerCase(Locale.ROOT), economyProvider);
            if (economyProvider instanceof Listener) {
               Bukkit.getPluginManager().registerEvents((Listener)economyProvider, this.plugin);
            }

            LoggerManager.info(
               "[Economy Storage] Successfully registered economy storage: %s (%s)",
               economyProvider.getEconomyStorage().getStorageIdentifier(),
               economyProvider.getEconomyStorage().getPluginName()
            );
            if (setAsActiveEconomyStorage) {
               this.setAsActiveEconomyStorage(economyProvider);
            }

            return isSuccess;
         } else {
            LoggerManager.severe(
               "[Economy Storage] Failed to register economy storage: %s (%s)",
               economyProvider.getEconomyStorage().getStorageIdentifier(),
               economyProvider.getEconomyStorage().getPluginName()
            );
            throw new EconomyStorageHookException(
               String.format(
                  "Failed to register economy storage: %s (%s)",
                  economyProvider.getEconomyStorage().getStorageIdentifier(),
                  economyProvider.getEconomyStorage().getPluginName()
               )
            );
         }
      } else {
         LoggerManager.severe(
            "[Economy Storage] Failed to register economy storage %s due to missing plugin: %s",
            economyProvider.getEconomyStorage().getStorageIdentifier(),
            economyProvider.getEconomyStorage().getPluginName()
         );
         throw new EconomyStorageHookException(
            String.format(
               "Failed to register economy storage %s due to missing plugin: %s",
               economyProvider.getEconomyStorage().getStorageIdentifier(),
               economyProvider.getEconomyStorage().getPluginName()
            )
         );
      }
   }

   public final boolean setAsActiveEconomyStorage(@NotNull EconomyProvider economyProvider) {
      if (this.getEconomyProviderByIdentifier(economyProvider.getEconomyStorage().getStorageIdentifier()) == null) {
         LoggerManager.severe(
            "[Economy Storage] Failed to set %s as the active economy storage due to economy storage is not registered.",
            economyProvider.getEconomyStorage().getStorageIdentifier()
         );
         return false;
      } else if (this.activeEconomyProvider == economyProvider) {
         LoggerManager.severe(
            "[Economy Storage] Economy storage %s is already set as the active economy storage.", economyProvider.getEconomyStorage().getStorageIdentifier()
         );
         return false;
      } else {
         this.activeEconomyProvider = economyProvider;
         GadgetsMenu.getGadgetsMenuData().setEconomyStorage(economyProvider.getEconomyStorage());
         LoggerManager.info(
            "[Economy Storage] Successfully set %s as the active economy storage.",
            economyProvider.getEconomyStorage().getStorageIdentifier(),
            economyProvider.getEconomyStorage().getPluginName()
         );
         return true;
      }
   }

   public final boolean unregister(@NotNull EconomyProvider economyProvider) {
      if (economyProvider != null && economyProvider.isDependencyEnabled()) {
         if (this.activeEconomyProvider == economyProvider) {
            if (economyProvider.getEconomyStorage().isDefaultStorage()) {
               LoggerManager.severe(
                  "[Economy Storage] The %s economy storage is not allowed to unregister.", economyProvider.getEconomyStorage().getStorageIdentifier()
               );
               return false;
            }

            EconomyProvider defaultProvider = this.getEconomyProviders()
               .stream()
               .filter(x -> x.getEconomyStorage().isDefaultStorage())
               .findFirst()
               .orElse(null);
            if (defaultProvider == null || !defaultProvider.setAsActiveEconomyStorage()) {
               LoggerManager.severe(
                  "[Economy Storage] The economy storage %s cannot be unregistered as it is currently active. Please switch to another economy storage before unregistering the current storage.",
                  economyProvider.getEconomyStorage().getStorageIdentifier()
               );
               return false;
            }
         }

         EconomyProvider providerRemoved = this.ECONOMY_PROVIDER_LIST
            .remove(economyProvider.getEconomyStorage().getStorageIdentifier().toLowerCase(Locale.ROOT));
         if (providerRemoved == null) {
            return false;
         }

         if (economyProvider instanceof Listener) {
            HandlerList.unregisterAll((Listener)economyProvider);
         }

         LoggerManager.info(
            "[Economy Storage] Successfully unregistered economy storage: %s (%s)",
            economyProvider.getEconomyStorage().getStorageIdentifier(),
            economyProvider.getEconomyStorage().getPluginName()
         );
         return true;
      } else {
         LoggerManager.severe(
            "[Economy Storage] Failed to unregister economy storage %s due to missing plugin: %s",
            economyProvider.getEconomyStorage().getStorageIdentifier(),
            economyProvider.getEconomyStorage().getPluginName()
         );
         return false;
      }
   }

   public EconomyProvider getActiveEconomyProvider() {
      return this.activeEconomyProvider;
   }

   public EconomyProvider getEconomyProviderByIdentifier(String storageIdentifier) {
      return this.ECONOMY_PROVIDER_LIST
         .entrySet()
         .stream()
         .filter(x -> x.getKey().equals(storageIdentifier.toLowerCase(Locale.ROOT)))
         .map(x -> x.getValue())
         .findFirst()
         .orElse(null);
   }

   @NotNull
   public @Unmodifiable Collection<String> getStorageIdentifiers() {
      return ImmutableSet.copyOf(this.ECONOMY_PROVIDER_LIST.keySet());
   }

   @NotNull
   public @Unmodifiable Collection<EconomyProvider> getEconomyProviders() {
      return ImmutableSet.copyOf(this.ECONOMY_PROVIDER_LIST.values());
   }

   public static EconomyStorageManager getInstance() {
      if (instance == null) {
         instance = new EconomyStorageManager();
      }

      return instance;
   }
}
