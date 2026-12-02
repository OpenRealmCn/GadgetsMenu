package com.yapzhenyie.GadgetsMenu.database;

public enum DatabaseStorage {
   SQLITE("SQLite"),
   MYSQL("MySQL");

   private String name;

   DatabaseStorage(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }
}
