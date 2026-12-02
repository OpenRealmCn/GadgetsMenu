package com.yapzhenyie.GadgetsMenu.utils.mysteryvault;

import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;

public class MysteryVaultUtils {
   public static Location getLocation(FileManager fileManager, String path) {
      return new Location(
         Bukkit.getServer().getWorld(fileManager.getString(path + ".world")),
         fileManager.getDouble(path + ".x"),
         fileManager.getDouble(path + ".y"),
         fileManager.getDouble(path + ".z")
      );
   }

   public static void saveLocation(Location location, ConfigurationSection section) {
      section.set("world", location.getWorld().getName());
      section.set("x", location.getX());
      section.set("y", location.getY());
      section.set("z", location.getZ());
   }

   public static Set<String> getKeys(FileManager fileConfiguration, String configurationSection) {
      return fileConfiguration.getConfigurationSection(configurationSection).getKeys(false);
   }
}
