package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URISyntaxException;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.Map.Entry;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.SimpleCommandMap;
import org.bukkit.event.Event;
import org.bukkit.plugin.InvalidDescriptionException;
import org.bukkit.plugin.InvalidPluginException;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.RegisteredListener;

public class PluginUtils {
   private static File jarFile = null;

   public static boolean reload(Plugin plugin) {
      Validate.notNull(plugin, "Plugin cannot be null.");
      unload(plugin);
      return load();
   }

   private static boolean load() {
      return jarFile == null ? false : load(jarFile.getName());
   }

   public static boolean load(String name) {
      Plugin target = null;
      File pluginDir = new File("plugins");
      if (!pluginDir.isDirectory()) {
         return false;
      }

      File pluginFile = new File(pluginDir, name);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R1)) {
         pluginFile = jarFile;
      }

      if (!pluginFile.isFile()) {
         return false;
      }

      try {
         target = Bukkit.getPluginManager().loadPlugin(pluginFile);
      } catch (InvalidDescriptionException | InvalidPluginException e) {
         e.printStackTrace();
         return false;
      }

      target.onLoad();
      Bukkit.getPluginManager().enablePlugin(target);
      return true;
   }

   public static void unload(Plugin plugin) {
      boolean isPaperServer = VersionManager.isPaperServer();
      String name = plugin.getName();
      PluginManager pluginManager = Bukkit.getPluginManager();
      List<Plugin> plugins = null;
      Map<String, Plugin> names = null;
      Map<Event, SortedSet<RegisteredListener>> listeners = null;
      SimpleCommandMap commandMap = null;
      Map<String, Command> commands = null;
      boolean reloadlisteners = true;
      if (pluginManager != null) {
         pluginManager.disablePlugin(plugin);

         try {
            Field pluginsField = Bukkit.getPluginManager().getClass().getDeclaredField("plugins");
            pluginsField.setAccessible(true);
            plugins = (List<Plugin>)pluginsField.get(pluginManager);
            Field lookupNamesField = Bukkit.getPluginManager().getClass().getDeclaredField("lookupNames");
            lookupNamesField.setAccessible(true);
            names = (Map<String, Plugin>)lookupNamesField.get(pluginManager);
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_19_R2) && isPaperServer) {
               Object instance = ReflectionUtils.invokeMethod(null, Class.forName("io.papermc.paper.plugin.manager.PaperPluginManagerImpl"), "getInstance");
               Object implField = ReflectionUtils.getValue(instance, instance.getClass(), true, "instanceManager");
               Object fieldPlugins = ReflectionUtils.getValue(
                  implField, Class.forName("io.papermc.paper.plugin.manager.PaperPluginInstanceManager"), true, "plugins"
               );
               Object fieldLookupNames = ReflectionUtils.getValue(
                  implField, Class.forName("io.papermc.paper.plugin.manager.PaperPluginInstanceManager"), true, "lookupNames"
               );
               ((List)fieldPlugins).remove(plugin);
               ((Map)fieldLookupNames).remove(name.toLowerCase(Locale.ROOT));
            }

            try {
               Field listenersField = Bukkit.getPluginManager().getClass().getDeclaredField("listeners");
               listenersField.setAccessible(true);
               listeners = (Map<Event, SortedSet<RegisteredListener>>)listenersField.get(pluginManager);
            } catch (Exception e) {
               reloadlisteners = false;
            }

            Field commandMapField = Bukkit.getPluginManager().getClass().getDeclaredField("commandMap");
            commandMapField.setAccessible(true);
            commandMap = (SimpleCommandMap)commandMapField.get(pluginManager);
            Field knownCommandsField = SimpleCommandMap.class.getDeclaredField("knownCommands");
            knownCommandsField.setAccessible(true);
            commands = (Map<String, Command>)knownCommandsField.get(commandMap);
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      pluginManager.disablePlugin(plugin);
      if (listeners != null && reloadlisteners) {
         for (SortedSet<RegisteredListener> set : listeners.values()) {
            set.removeIf(value -> value.getPlugin() == plugin);
         }
      }

      if (commandMap != null) {
         List<String> toRemove = new ArrayList<>();

         for (Entry<String, Command> entry : commands.entrySet()) {
            if (entry.getValue() instanceof PluginCommand) {
               PluginCommand c = (PluginCommand)entry.getValue();
               if (c.getPlugin() == plugin) {
                  c.unregister(commandMap);
                  toRemove.add(entry.getKey());
               }
            }
         }

         for (String key : toRemove) {
            commands.remove(key);
         }
      }

      if (plugins != null && plugins.contains(plugin)) {
         plugins.remove(plugin);
      }

      if (names != null) {
         if (names.containsKey(name)) {
            names.remove(name);
         }

         if (names.containsKey(name.toLowerCase(Locale.ROOT))) {
            names.remove(name.toLowerCase(Locale.ROOT));
         }
      }

      ClassLoader cl = plugin.getClass().getClassLoader();
      if (cl instanceof URLClassLoader) {
         try {
            Field pluginField = cl.getClass().getDeclaredField("plugin");
            pluginField.setAccessible(true);
            pluginField.set(cl, null);
            Field pluginInitField = cl.getClass().getDeclaredField("pluginInit");
            pluginInitField.setAccessible(true);
            pluginInitField.set(cl, null);
         } catch (NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException ex) {
            ex.printStackTrace();
         }

         try {
            ((URLClassLoader)cl).close();
         } catch (IOException ex) {
            ex.printStackTrace();
         }
      }

      System.gc();
   }

   static {
      try {
         jarFile = new File(GadgetsMenu.getInstance().getClass().getProtectionDomain().getCodeSource().getLocation().toURI());
      } catch (URISyntaxException e) {
         e.printStackTrace();
      }
   }
}
