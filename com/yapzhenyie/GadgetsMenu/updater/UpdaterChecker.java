package com.yapzhenyie.GadgetsMenu.updater;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class UpdaterChecker {
   private final String currentVersion;
   private String newVersion;
   private boolean isOutdated = false;
   private UpdaterChecker.UpdateResult result = UpdaterChecker.UpdateResult.NO_UPDATE;

   public UpdaterChecker() {
      this.currentVersion = this.convertVersionStr(GadgetsMenu.getInstance().getDescription().getVersion());

      try {
         HttpURLConnection connection = (HttpURLConnection)new URL("https://api.spigotmc.org/legacy/update.php?resource=10885").openConnection();
         connection.setDoOutput(true);
         connection.setRequestMethod("GET");
         String version = new BufferedReader(new InputStreamReader(connection.getInputStream())).readLine();
         this.newVersion = this.convertVersionStr(version);
         if (VersionManager.isVersionGreater(this.newVersion, this.currentVersion)) {
            this.isOutdated = true;
            this.result = UpdaterChecker.UpdateResult.UPDATE_AVAILABLE;
         } else {
            this.result = UpdaterChecker.UpdateResult.NO_UPDATE;
         }
      } catch (NumberFormatException e) {
         this.result = UpdaterChecker.UpdateResult.WRONG_VERSION_FORMAT;
      } catch (Exception e) {
         this.result = UpdaterChecker.UpdateResult.FAIL_SPIGOT;
      }
   }

   public synchronized UpdaterChecker.UpdateResult getResult() {
      return this.result;
   }

   public synchronized boolean isOutdated() {
      return this.isOutdated;
   }

   public synchronized String getCurrentVersion() {
      return this.currentVersion;
   }

   public synchronized String getNewVersion() {
      return this.newVersion;
   }

   private String convertVersionStr(String versionStr) {
      return versionStr.replaceAll(".*?(\\d+(\\.\\d+)+).*", "$1");
   }

   public enum UpdateResult {
      FAIL_SPIGOT("&cFailed to check for an update on spigot."),
      NO_UPDATE("&9No update was found, you are running the latest version."),
      UPDATE_AVAILABLE("&rYou have an old version of the plugin. You are using &e{CURRENT_VERSION}&r, available version &e{NEW_VERSION}&r."),
      WRONG_VERSION_FORMAT("&cFailed to check for an update due to wrong version formatting.");

      private final String message;

      UpdateResult(String message) {
         this.message = message;
      }

      public String getMessage() {
         return ChatUtil.format(this.message);
      }

      public String getConsoleMessage() {
         return ChatUtil.stripColor(this.message);
      }
   }
}
