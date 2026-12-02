package com.yapzhenyie.GadgetsMenu.extension;

import com.google.common.collect.ImmutableSet;
import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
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
import org.jetbrains.annotations.ApiStatus.Internal;

public class ExtensionManager {
   private static final String extensionPrefix = "[Extension] ";
   private static ExtensionManager instance;
   @NotNull
   private final GadgetsMenu plugin = GadgetsMenu.getInstance();
   @NotNull
   private final Map<String, ExtensionHook> EXTENSION_LIST = new ConcurrentHashMap<>();

   private ExtensionManager() {
   }

   public final boolean register(ExtensionHook extensionHook) {
      if (extensionHook != null && extensionHook.isDependencyEnabled()) {
         if (this.EXTENSION_LIST.containsKey(extensionHook.getPluginExtension().getIdentifier().toLowerCase(Locale.ROOT))) {
            LoggerManager.severe(
               "[Extension] Duplicate extension registration detected. Extension %s is already registered.", extensionHook.getPluginExtension().getIdentifier()
            );
            return false;
         }

         boolean isSuccess = extensionHook.hookDependency();
         if (isSuccess) {
            this.EXTENSION_LIST.put(extensionHook.getPluginExtension().getIdentifier().toLowerCase(Locale.ROOT), extensionHook);
            if (extensionHook instanceof Listener) {
               Bukkit.getPluginManager().registerEvents((Listener)extensionHook, this.plugin);
            }

            LoggerManager.info(
               "[Extension] Successfully registered extension: %s (%s)",
               extensionHook.getPluginExtension().getIdentifier(),
               extensionHook.getPluginExtension().getPluginName()
            );
         } else {
            LoggerManager.severe(
               "[Extension] Failed to register extension: %s (%s)",
               extensionHook.getPluginExtension().getIdentifier(),
               extensionHook.getPluginExtension().getPluginName()
            );
         }

         return isSuccess;
      } else {
         LoggerManager.severe(
            "[Extension] Failed to register extension %s due to missing plugin: %s",
            extensionHook.getPluginExtension().getIdentifier(),
            extensionHook.getPluginExtension().getPluginName()
         );
         return false;
      }
   }

   public final boolean unregister(ExtensionHook extensionHook) {
      if (extensionHook != null && extensionHook.isDependencyEnabled()) {
         ExtensionHook extensionRemoved = this.EXTENSION_LIST.remove(extensionHook.getPluginExtension().getIdentifier().toLowerCase(Locale.ROOT));
         if (extensionRemoved == null) {
            return false;
         }

         if (extensionHook instanceof Listener) {
            HandlerList.unregisterAll((Listener)extensionHook);
         }

         LoggerManager.info(
            "[Extension] Successfully unregistered extension: %s (%s)",
            extensionHook.getPluginExtension().getIdentifier(),
            extensionHook.getPluginExtension().getPluginName()
         );
         return true;
      } else {
         LoggerManager.severe(
            "[Extension] Failed to unregister extension %s due to missing plugin: %s",
            extensionHook.getPluginExtension().getIdentifier(),
            extensionHook.getPluginExtension().getPluginName()
         );
         return false;
      }
   }

   @Internal
   public ExtensionHook getExtensionByIdentifier(PluginExtension extension) {
      return this.EXTENSION_LIST
         .entrySet()
         .stream()
         .filter(x -> x.getKey().equals(extension.getIdentifier().toLowerCase(Locale.ROOT)))
         .map(x -> x.getValue())
         .findFirst()
         .orElse(null);
   }

   public ExtensionHook getExtensionByIdentifier(String identifier) {
      return this.EXTENSION_LIST
         .entrySet()
         .stream()
         .filter(x -> x.getKey().equals(identifier.toLowerCase(Locale.ROOT)))
         .map(x -> x.getValue())
         .findFirst()
         .orElse(null);
   }

   @NotNull
   public @Unmodifiable Collection<String> getIdentifiers() {
      return ImmutableSet.copyOf(this.EXTENSION_LIST.keySet());
   }

   @NotNull
   public @Unmodifiable Collection<ExtensionHook> getExtensions() {
      return ImmutableSet.copyOf(this.EXTENSION_LIST.values());
   }

   public static ExtensionManager getInstance() {
      if (instance == null) {
         instance = new ExtensionManager();
      }

      return instance;
   }
}
