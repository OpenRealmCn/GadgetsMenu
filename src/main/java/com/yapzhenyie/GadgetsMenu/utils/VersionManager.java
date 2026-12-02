package com.yapzhenyie.GadgetsMenu.utils;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;

public class VersionManager {
   private static String MINECRAFT_VERSION = null;
   private static final ConcurrentHashMap<String, Boolean> SERVER_VERSION_GREATER_EQUAL_LIST = new ConcurrentHashMap<>();

   public VersionManager() {
      if (getBukkitVersion() != null) {
         ServerVersion.setCurrentServerVersion(ServerVersion.valueOf(getBukkitVersion()));
      } else {
         ServerVersion.setCurrentServerVersion(ServerVersion.valueOfSpigotRelease(getMinecraftVersion()));
      }
   }

   public static boolean isPaperServer() {
      try {
         Class.forName("com.destroystokyo.paper.PaperConfig");
         return true;
      } catch (ClassNotFoundException var1) {
         return Bukkit.getName().equals("Paper");
      }
   }

   public static boolean isSupportDropped(ServerVersion nmsVersion) {
      switch (nmsVersion) {
         case v1_8_R1:
         case v1_8_R2:
         case v1_9_R1:
         case v1_9_R2:
         case v1_10_R1:
         case v1_11_R1:
         case v1_13_R1:
         case v1_16_R1:
         case v1_16_R2:
         case v1_18_R1:
         case v1_20_R1:
         case v1_20_R2:
         case v1_21_R1:
         case v1_21_R2:
         case v1_21_R4:
         case v1_21_R5:
            return true;
         default:
            return false;
      }
   }

   public static boolean isServerVersionEqual(ServerVersion version) {
      return ServerVersion.getCurrentServerVersion() == version;
   }

   public static boolean isServerVersionGreaterEqual(ServerVersion version) {
      return isServerVersionGreaterEqual(version.getMinimumVersion());
   }

   public static boolean isServerVersionGreaterEqual(String versionStr) {
      Boolean cachedResult = SERVER_VERSION_GREATER_EQUAL_LIST.get(versionStr);
      if (cachedResult != null) {
         return cachedResult;
      }

      boolean result = compare(getMinecraftVersion(), versionStr) >= 0;
      SERVER_VERSION_GREATER_EQUAL_LIST.putIfAbsent(versionStr, result);
      return result;
   }

   public static boolean isServerVersionBetween(ServerVersion versionFrom, ServerVersion versionToExclude) {
      return isServerVersionBetween(versionFrom.getMinimumVersion(), versionToExclude.getMinimumVersion());
   }

   public static boolean isServerVersionBetween(String versionFrom, String versionToExclude) {
      return isVersionBetween(getMinecraftVersion(), versionFrom, versionToExclude);
   }

   public static String getBukkitVersion() {
      Matcher matcher = Pattern.compile("v\\d+_\\d+_R\\d+").matcher(Bukkit.getServer().getClass().getPackage().getName());
      return matcher.find() ? matcher.group() : null;
   }

   public static String getMinecraftVersion() {
      if (MINECRAFT_VERSION != null) {
         return MINECRAFT_VERSION;
      }

      Matcher matcher = Pattern.compile("(\\(MC: )([\\d.]+)(\\))").matcher(Bukkit.getVersion());
      if (matcher.find()) {
         MINECRAFT_VERSION = matcher.group(2);
      }

      return MINECRAFT_VERSION;
   }

   public static boolean isVersionGreater(String reference, String thanWhat) {
      return compare(reference, thanWhat) > 0;
   }

   public static boolean isVersionGreaterEqual(String reference, String thanWhat) {
      return compare(reference, thanWhat) >= 0;
   }

   public static boolean isVersionLess(String reference, String thanWhat) {
      return compare(reference, thanWhat) < 0;
   }

   public static boolean isVersionLessEqual(String reference, String thanWhat) {
      return compare(reference, thanWhat) <= 0;
   }

   public static boolean isVersionBetween(String reference, String lowest, String highest) {
      return isVersionGreaterEqual(reference, lowest) && isVersionLess(reference, highest);
   }

   public static boolean isVersionBetweenEqual(String reference, String lowest, String highest) {
      return isVersionGreaterEqual(reference, lowest) && isVersionLessEqual(reference, highest);
   }

   public static boolean isSupported(String reference, String lowest, String highest, int splitLimit) {
      return compare(reference, lowest, splitLimit) >= 0 && compare(reference, highest, splitLimit) <= 0;
   }

   private static int compare(String reference, String comparison) throws NumberFormatException {
      String[] referenceSplit = reference.split("\\.");
      String[] comparisonSplit = comparison.split("\\.");
      int longest = Math.max(referenceSplit.length, comparisonSplit.length);
      int[] referenceNumbersArray = new int[longest];
      int[] comparisonNumbersArray = new int[longest];

      for (int i = 0; i < referenceSplit.length; i++) {
         referenceNumbersArray[i] = Integer.parseInt(referenceSplit[i]);
      }

      for (int i = 0; i < comparisonSplit.length; i++) {
         comparisonNumbersArray[i] = Integer.parseInt(comparisonSplit[i]);
      }

      for (int i = 0; i < longest; i++) {
         int diff = referenceNumbersArray[i] - comparisonNumbersArray[i];
         if (diff > 0) {
            return 1;
         }

         if (diff < 0) {
            return -1;
         }
      }

      return 0;
   }

   private static int compare(String reference, String comparison, int splitLimit) throws NumberFormatException {
      String[] referenceSplit = reference.split("\\.");
      String[] comparisonSplit = comparison.split("\\.");
      int longest = Math.max(referenceSplit.length, comparisonSplit.length);
      int[] referenceNumbersArray = new int[longest];
      int[] comparisonNumbersArray = new int[longest];

      for (int i = 0; i < splitLimit; i++) {
         referenceNumbersArray[i] = Integer.parseInt(referenceSplit[i]);
      }

      for (int i = 0; i < splitLimit; i++) {
         comparisonNumbersArray[i] = Integer.parseInt(comparisonSplit[i]);
      }

      for (int i = 0; i < longest; i++) {
         int diff = referenceNumbersArray[i] - comparisonNumbersArray[i];
         if (diff > 0) {
            return 1;
         }

         if (diff < 0) {
            return -1;
         }
      }

      return 0;
   }

   public static boolean isClassExists(String className) {
      try {
         Class.forName(className);
         return true;
      } catch (Throwable var2) {
         return false;
      }
   }
}
