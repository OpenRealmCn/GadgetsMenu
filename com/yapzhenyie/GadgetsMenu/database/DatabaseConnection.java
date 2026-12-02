package com.yapzhenyie.GadgetsMenu.database;

import java.sql.Connection;

public interface DatabaseConnection {
   Connection openConnection() throws Exception;

   boolean checkConnection();

   Connection getConnection();

   boolean isClosed();

   boolean closeConnection();
}
