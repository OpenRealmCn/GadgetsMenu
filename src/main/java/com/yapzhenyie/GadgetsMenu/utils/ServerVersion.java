package com.yapzhenyie.GadgetsMenu.utils;

public enum ServerVersion {
   v1_8_R1("1.8", "1.8-R1", 8, "1.8", new String[]{"1.8"}),
   v1_8_R2("1.8", "1.8-R2", 8, "1.8.3", new String[]{"1.8.3"}),
   v1_8_R3("1.8", "1.8-R3", 8, "1.8.4", new String[]{"1.8.4", "1.8.5", "1.8.6", "1.8.7", "1.8.8"}),
   v1_9_R1("1.9", "1.9-R1", 9, "1.9", new String[]{"1.9", "1.9.2"}),
   v1_9_R2("1.9", "1.9-R2", 9, "1.9.4", new String[]{"1.9.4"}),
   v1_10_R1("1.10", "1.10-R1", 10, "1.10", new String[]{"1.10", "1.10.2"}),
   v1_11_R1("1.11", "1.11-R1", 11, "1.11", new String[]{"1.11", "1.11.1", "1.11.2"}),
   v1_12_R1("1.12", "1.12-R1", 12, "1.12", new String[]{"1.12", "1.12.1", "1.12.2"}),
   v1_13_R1("1.13", "1.13-R1", 13, "1.13", new String[]{"1.13"}),
   v1_13_R2("1.13", "1.13-R2", 13, "1.13.1", new String[]{"1.13.1", "1.13.2"}),
   v1_14_R1("1.14", "1.14-R1", 14, "1.14", new String[]{"1.14", "1.14.1", "1.14.2", "1.14.3", "1.14.4"}),
   v1_15_R1("1.15", "1.15-R1", 15, "1.15", new String[]{"1.15", "1.15.1", "1.15.2"}),
   v1_16_R1("1.16", "1.16-R1", 16, "1.16.1", new String[]{"1.16.1"}),
   v1_16_R2("1.16", "1.16-R2", 16, "1.16.2", new String[]{"1.16.2", "1.16.3"}),
   v1_16_R3("1.16", "1.16-R3", 16, "1.16.4", new String[]{"1.16.4", "1.16.5"}),
   v1_17_R1("1.17", "1.17-R1", 17, "1.17", new String[]{"1.17", "1.17.1"}),
   v1_18_R1("1.18", "1.18-R1", 18, "1.18", new String[]{"1.18", "1.18.1"}),
   v1_18_R2("1.18", "1.18-R2", 18, "1.18.2", new String[]{"1.18.2"}),
   v1_19_R1("1.19", "1.19-R1", 19, "1.19", new String[]{"1.19", "1.19.1", "1.19.2"}),
   v1_19_R2("1.19", "1.19-R2", 19, "1.19.3", new String[]{"1.19.3"}),
   v1_19_R3("1.19", "1.19-R3", 19, "1.19.4", new String[]{"1.19.4"}),
   v1_20_R1("1.20", "1.20-R1", 20, "1.20", new String[]{"1.20", "1.20.1"}),
   v1_20_R2("1.20", "1.20-R2", 20, "1.20.2", new String[]{"1.20.2"}),
   v1_20_R3("1.20", "1.20-R3", 20, "1.20.3", new String[]{"1.20.3", "1.20.4"}),
   v1_20_R4("1.20", "1.20-R4", 20, "1.20.5", new String[]{"1.20.5", "1.20.6"}),
   v1_21_R1("1.21", "1.21-R1", 21, "1.21", new String[]{"1.21", "1.21.1"}),
   v1_21_R2("1.21", "1.21-R2", 21, "1.21.2", new String[]{"1.21.2", "1.21.3"}),
   v1_21_R3("1.21", "1.21-R3", 21, "1.21.4", new String[]{"1.21.4"}),
   v1_21_R4("1.21", "1.21-R4", 21, "1.21.5", new String[]{"1.21.5"}),
   v1_21_R5("1.21", "1.21-R5", 21, "1.21.6", new String[]{"1.21.6", "1.21.7", "1.21.8"}),
   v1_21_R6("1.21", "1.21-R6", 21, "1.21.9", new String[]{"1.21.9", "1.21.10"}),
   v1_21_R7("1.21", "1.21-R7", 21, "1.21.11", new String[]{"1.21.11"}),
   v26_1_R1("26.1", "26.1-R1", 26, "26.1.0", new String[]{"26.1.0", "26.1.1", "26.1.2"}),
   v26_2_R1("26.2", "26.2-R1", 26, "26.2.0", new String[]{"26.2"}),
   v26_3_R1("26.3", "26.3-R1", 26, "26.3.0", new String[]{"26.3"});

   private final String versionName;
   private final String detailName;
   private final int versionNumber;
   private final String minimumVersion;
   private final String[] spigotReleases;
   private final String nmsVersionStr;
   private static ServerVersion currentServerVersion = null;

   ServerVersion(String versionName, String detailName, int versionNumber, String minimumVersion, String[] spigotReleases) {
      this.versionName = versionName;
      this.detailName = detailName;
      this.versionNumber = versionNumber;
      this.minimumVersion = minimumVersion;
      this.spigotReleases = spigotReleases;
      this.nmsVersionStr = "v" + this.detailName.replaceAll(".", "_").replaceAll("-", "_");
   }

   public String getVersionName() {
      return this.versionName;
   }

   public String getDetailName() {
      return this.detailName;
   }

   public int getVersionNumber() {
      return this.versionNumber;
   }

   public String getMinimumVersion() {
      return this.minimumVersion;
   }

   public String[] getSpigotReleases() {
      return this.spigotReleases;
   }

   public String getNmsVersionStr() {
      return this.nmsVersionStr;
   }

   public static ServerVersion getCurrentServerVersion() {
      return currentServerVersion;
   }

   public static void setCurrentServerVersion(ServerVersion arg0) {
      currentServerVersion = arg0;
   }

   public static ServerVersion valueOfSpigotRelease(String versionNumber) {
      for (ServerVersion version : values()) {
         for (String release : version.getSpigotReleases()) {
            if (release.equalsIgnoreCase(versionNumber)) {
               return version;
            }
         }
      }

      return values()[values().length - 1];
   }
}
