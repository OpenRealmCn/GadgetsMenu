package com.yapzhenyie.GadgetsMenu.updater;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.BooleanUtil;
import com.yapzhenyie.GadgetsMenu.utils.DownloadUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import org.bukkit.Bukkit;

public class AutoUpdateManager {
   private static String url = "https://www.dropbox.com/s/xsiydzxcx6y71nb/GadgetsMenu.jar?dl=1";
   private static String pluginPathName = new File(
         Bukkit.getPluginManager().getPlugin("GadgetsMenu").getClass().getProtectionDomain().getCodeSource().getLocation().getFile().split("/")[Bukkit.getPluginManager()
               .getPlugin("GadgetsMenu")
               .getClass()
               .getProtectionDomain()
               .getCodeSource()
               .getLocation()
               .getFile()
               .split("/").length
            - 1]
      )
      .toString()
      .replace("%20", " ");

   public static boolean isNeededUpdate() {
      String[] currentVersion = GadgetsMenu.getUpdaterChecker().getCurrentVersion().split("\\.");
      String[] newVersion = GadgetsMenu.getUpdaterChecker().getNewVersion().split("\\.");
      if (Integer.parseInt(newVersion[0]) > Integer.parseInt(currentVersion[0])) {
         return true;
      } else {
         return Integer.parseInt(newVersion[0]) == Integer.parseInt(currentVersion[0]) && Integer.parseInt(newVersion[1]) > Integer.parseInt(currentVersion[1])
            ? true
            : Integer.parseInt(newVersion[0]) == Integer.parseInt(currentVersion[0])
               && Integer.parseInt(newVersion[1]) == Integer.parseInt(currentVersion[1])
               && Integer.parseInt(newVersion[2]) - Integer.parseInt(currentVersion[2]) >= 3;
      }
   }

   public static File downloadPlugin() {
      try {
         File updateFile = GadgetsMenu.getInstance().getServer().getUpdateFolderFile();
         if (!updateFile.exists()) {
            updateFile.mkdirs();
         }

         File file = new File(updateFile.getAbsolutePath(), pluginPathName);
         URLConnection localURLConnection = new URL(url).openConnection();
         localURLConnection.connect();
         InputStream in = localURLConnection.getInputStream();
         FileOutputStream fout = new FileOutputStream(file);
         int i = 0;

         while (i != -1) {
            i = in.read();
            if (i != -1) {
               fout.write(i);
            }
         }

         if (in != null) {
            in.close();
         }

         if (fout != null) {
            fout.close();
         }

         return file;
      } catch (IOException localIOException) {
         localIOException.printStackTrace();
         return null;
      }
   }

   public static File downloadPlugin(String StringUrl) {
      try {
         File updateFile = GadgetsMenu.getInstance().getServer().getUpdateFolderFile();
         if (!updateFile.exists()) {
            updateFile.mkdirs();
         }

         File file = new File(updateFile.getAbsolutePath(), pluginPathName);
         URLConnection localURLConnection = new URL(StringUrl).openConnection();
         localURLConnection.connect();
         InputStream in = localURLConnection.getInputStream();
         FileOutputStream fout = new FileOutputStream(file);
         int i = 0;

         while (i != -1) {
            i = in.read();
            if (i != -1) {
               fout.write(i);
            }
         }

         if (in != null) {
            in.close();
         }

         if (fout != null) {
            fout.close();
         }

         return file;
      } catch (IOException localIOException) {
         localIOException.printStackTrace();
         return null;
      }
   }

   public static boolean isAutoUpdateForceOn() {
      List<String> lists = DownloadUtil.getFileContents("https://www.dropbox.com/s/z7tdhjxd5sgwzia/version.txt?dl=1");
      return BooleanUtil.getBooleanValue(lists.get(1).substring(21));
   }

   public static String getDownloadURL() {
      return url;
   }

   public static String getPluginPathName() {
      return pluginPathName;
   }
}
