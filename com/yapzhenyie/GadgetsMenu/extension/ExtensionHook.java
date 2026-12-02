package com.yapzhenyie.GadgetsMenu.extension;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import org.jetbrains.annotations.NotNull;

public abstract class ExtensionHook {
   private final PluginExtension pluginExtension;

   public ExtensionHook(@NotNull PluginExtension pluginExtension) {
      this.pluginExtension = pluginExtension;
   }

   public ExtensionHook(@NotNull String identifier, @NotNull String pluginName) throws Exception {
      PluginExtension extension = PluginExtension.addPluginExtension(identifier, pluginName);
      this.pluginExtension = extension;
   }

   public abstract boolean hookDependency();

   public final boolean isDependencyEnabled() {
      return this.getPluginExtension().isPluginEnabled();
   }

   public PluginExtension getPluginExtension() {
      return this.pluginExtension;
   }

   public final boolean isRegistered() {
      return this.getGadgetsMenu().getExtensionManager().getExtensionByIdentifier(this.getPluginExtension().getIdentifier()) != null;
   }

   public boolean canRegister() {
      return this.getPluginExtension() != null && this.getPluginExtension().isPluginEnabled();
   }

   public boolean register() {
      return this.getGadgetsMenu().getExtensionManager().register(this);
   }

   public final boolean unregister() {
      return this.getGadgetsMenu().getExtensionManager().unregister(this);
   }

   @NotNull
   public final GadgetsMenu getGadgetsMenu() {
      return GadgetsMenu.getInstance();
   }
}
