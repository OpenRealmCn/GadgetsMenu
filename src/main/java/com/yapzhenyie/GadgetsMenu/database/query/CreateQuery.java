package com.yapzhenyie.GadgetsMenu.database.query;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseStorage;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateQuery extends Query {
   private boolean firstValue = true;

   public CreateQuery(Connection connection, String sql) {
      super(connection, sql);
   }

   public CreateQuery create(String value) {
      if (!this.firstValue) {
         this.sql = this.sql.substring(0, this.sql.length() - 1);
         this.sql = this.sql + ", ";
      } else {
         this.firstValue = false;
      }

      this.sql = this.sql + value + ")";
      return this;
   }

   public void execute() {
      try {
         Statement statement;
         if (GadgetsMenu.getGadgetsMenuData().getDatabaseStorage() == DatabaseStorage.MYSQL) {
            statement = this.connection.createStatement(1004, 1007);
         } else {
            statement = this.connection.createStatement();
         }

         statement.execute(this.sql);
         statement.close();
      } catch (SQLException e) {
         e.printStackTrace();
      }
   }
}
