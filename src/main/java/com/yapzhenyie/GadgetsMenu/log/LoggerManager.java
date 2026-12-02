package com.yapzhenyie.GadgetsMenu.log;

import java.util.logging.Level;
import org.bukkit.Bukkit;

public class LoggerManager {
   public static void printLog(Object... messages) {
      logFormat(LoggerManager.LogLevel.INFO, null, messages);
   }

   public static void printLog(LoggerManager.LogLevel level, Object... messages) {
      logFormat(level, null, messages);
   }

   public static void printLogWithHeader(LoggerManager.LogLevel level, String headerAndFooter, Object... messages) {
      logFormat(level, headerAndFooter, messages);
   }

   public static void consoleMessage(Object... messages) {
      if (messages.length == 0) {
         Bukkit.getServer().getLogger().log(Level.INFO, prefix() + "", new Throwable().getStackTrace());
      }

      for (Object object : messages) {
         Bukkit.getServer().getConsoleSender().sendMessage(prefix() + object.toString());
      }
   }

   public static void info(String message, Object... args) {
      Bukkit.getServer().getLogger().log(Level.INFO, prefix() + String.format(message, args), new Throwable().getStackTrace());
   }

   public static void severe(String message, Object... args) {
      Bukkit.getServer().getLogger().log(Level.SEVERE, prefix() + String.format(message, args), new Throwable().getStackTrace());
   }

   public static void warn(Object... messages) {
      if (messages.length == 0) {
         Bukkit.getServer().getLogger().log(Level.WARNING, prefix() + "", new Throwable().getStackTrace());
      }

      for (Object object : messages) {
         Bukkit.getServer().getLogger().log(Level.WARNING, prefix() + object.toString(), new Throwable().getStackTrace());
      }
   }

   private static void logFormat(LoggerManager.LogLevel level, String headerAndFooter, Object... messages) {
      if (headerAndFooter != null) {
         Bukkit.getServer().getLogger().log(Level.parse(level.toString()), prefix() + headerAndFooter);
      }

      if (messages.length == 0) {
         Bukkit.getServer().getLogger().log(Level.parse(level.toString()), prefix(), new Throwable().getStackTrace());
      }

      for (Object msg : messages) {
         String newMsg = msg.toString();
         int msgLength = msg.toString().length();
         if (headerAndFooter != null && headerAndFooter.length() > msgLength) {
            int emptySpace = (headerAndFooter.length() - msgLength) / 2;
            String emptySpaceLength = "";

            for (int i = 1; i <= emptySpace; i++) {
               emptySpaceLength = emptySpaceLength + " ";
            }

            newMsg = emptySpaceLength + msg.toString();
         }

         Bukkit.getServer().getLogger().log(Level.parse(level.toString()), prefix() + newMsg, new Throwable().getStackTrace());
      }

      if (headerAndFooter != null) {
         Bukkit.getServer().getLogger().log(Level.parse(level.toString()), prefix() + headerAndFooter);
      }
   }

   private static String prefix() {
      return "[GadgetsMenu] ";
   }

   public enum LogLevel {
      INFO,
      WARNING,
      SEVERE;
   }
}
