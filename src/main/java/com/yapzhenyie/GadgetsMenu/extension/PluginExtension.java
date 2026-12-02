package com.yapzhenyie.GadgetsMenu.extension;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public class PluginExtension {
   private static final List<PluginExtension> PLUGIN_EXTENSIONS = new ArrayList<>();
   public static final PluginExtension PLACEHOLDER_API = new PluginExtension("gm-placeholderapi", "PlaceholderAPI");
   private final String identifier;
   private final String pluginName;

   private PluginExtension(String identifier, String pluginName) {
      this.identifier = identifier;
      this.pluginName = pluginName;
      if (!PLUGIN_EXTENSIONS.contains(this)) {
         PLUGIN_EXTENSIONS.add(this);
      }
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public String getPluginName() {
      return this.pluginName;
   }

   public boolean isPluginEnabled() {
      return Bukkit.getPluginManager().isPluginEnabled(this.pluginName);
   }

   @Override
   public String toString() {
      return "PluginExtension{identifier='" + this.identifier + '\'' + ", pluginName='" + this.pluginName + '\'' + '}';
   }

   public static PluginExtension addPluginExtension(@NotNull String identifier, @NotNull String pluginName) throws Exception {
      for (PluginExtension extension : PLUGIN_EXTENSIONS) {
         if (extension.getIdentifier().equals(identifier)) {
            throw new Exception("A plugin extension with identifier - '" + identifier + "' already exists.");
         }
      }

      return new PluginExtension(identifier, pluginName);
   }

   public static PluginExtension getPluginExtensionByIdentifier(String identifier) {
      return PLUGIN_EXTENSIONS.stream().filter(extension -> extension.getIdentifier().equals(identifier)).findFirst().orElse(null);
   }
}
