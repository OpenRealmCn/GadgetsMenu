package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import de.dytanic.cloudnet.driver.CloudNetDriver;
import org.bukkit.Bukkit;

public class GCommandHandler {
   public static boolean executeCommand(String command) {
      if (command.contains("permissions user")) {
         try {
            CloudNetDriver.getInstance().getNodeInfoProvider().sendCommandLine(command);
            return true;
         } catch (NoClassDefFoundError e) {
            LoggerManager.printLog(LoggerManager.LogLevel.WARNING, "Failed to find CloudNet permission system!");
            return false;
         }
      } else {
         Bukkit.dispatchCommand(Bukkit.getServer().getConsoleSender(), command);
         return true;
      }
   }
}
