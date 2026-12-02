package com.yapzhenyie.GadgetsMenu.economy;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.exception.EconomyStorageHookException;
import org.apache.commons.lang.Validate;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public abstract class EconomyProvider implements IEconomy {
   private final EconomyStorage economyStorage;

   public EconomyProvider(@NotNull EconomyStorage economyStorage) {
      Validate.notNull(economyStorage, "Storage cannot be null!");
      this.economyStorage = economyStorage;
   }

   public EconomyProvider(Plugin plugin, String storageIdentifier) {
      Validate.notNull(plugin, "Plugin can not be null!");
      Validate.isTrue(storageIdentifier != null && !storageIdentifier.isEmpty(), "Storage identifier can not be null or empty!");
      EconomyStorage economyStorage = EconomyStorage.getEconomyStorageByIdentifier(storageIdentifier);
      if (economyStorage == null) {
         try {
            this.economyStorage = EconomyStorage.addEconomyStorage(storageIdentifier, plugin.getName());
         } catch (Exception e) {
            throw new RuntimeException(e);
         }
      } else {
         this.economyStorage = economyStorage;
      }
   }

   public EconomyStorage getEconomyStorage() {
      return this.economyStorage;
   }

   public abstract boolean hookDependency();

   public final boolean isDependencyEnabled() {
      return this.getEconomyStorage().isPluginEnabled();
   }

   public final boolean isRegistered() {
      return this.getGadgetsMenu().getEconomyStorageManager().getEconomyProviderByIdentifier(this.getEconomyStorage().getStorageIdentifier()) != null;
   }

   public boolean canRegister() {
      return this.getEconomyStorage() != null && this.getEconomyStorage().isPluginEnabled();
   }

   public boolean register() throws EconomyStorageHookException {
      return this.register(false);
   }

   public boolean register(boolean setAsActiveEconomyStorage) throws EconomyStorageHookException {
      return this.getGadgetsMenu().getEconomyStorageManager().register(this, setAsActiveEconomyStorage);
   }

   public final boolean setAsActiveEconomyStorage() {
      return this.getGadgetsMenu().getEconomyStorageManager().setAsActiveEconomyStorage(this);
   }

   public final boolean unregister() {
      return this.getGadgetsMenu().getEconomyStorageManager().unregister(this);
   }

   @NotNull
   public final GadgetsMenu getGadgetsMenu() {
      return GadgetsMenu.getInstance();
   }
}
