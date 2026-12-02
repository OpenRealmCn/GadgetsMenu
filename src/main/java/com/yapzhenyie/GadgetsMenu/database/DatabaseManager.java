package com.yapzhenyie.GadgetsMenu.database;

import java.sql.Connection;

public interface DatabaseManager {
   void init();

   void reconnect();

   DatabaseConnection getDBConnection();

   Connection getConnection();

   Table getTable();

   Table getMysteryBoxesTable();

   DatabaseUtils getDatabaseUtils();
}
