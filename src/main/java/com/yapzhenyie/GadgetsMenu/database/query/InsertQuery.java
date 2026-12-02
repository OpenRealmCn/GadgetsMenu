package com.yapzhenyie.GadgetsMenu.database.query;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseStorage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InsertQuery extends Query {
   private boolean firstValue = true;
   private final List<Object> values = new ArrayList<>();

   public InsertQuery(Connection connection, String sql) {
      super(connection, sql);
   }

   public InsertQuery insert(String insert) {
      this.sql = this.sql + insert + ", ";
      return this;
   }

   public InsertQuery value(Object value) {
      this.values.add(value);
      this.sql = this.sql.substring(0, this.sql.length() - 1);
      if (this.firstValue) {
         this.sql = this.sql.substring(0, this.sql.length() - 1);
         this.sql = this.sql + ") VALUES (?)";
         this.firstValue = false;
      } else {
         this.sql = this.sql + ", ?)";
      }

      return this;
   }

   public void execute() {
      try {
         PreparedStatement prest;
         if (GadgetsMenu.getGadgetsMenuData().getDatabaseStorage() == DatabaseStorage.MYSQL) {
            prest = this.connection.prepareStatement(this.sql, 1004, 1007);
         } else {
            prest = this.connection.prepareStatement(this.sql);
         }

         int i = 1;

         for (Object object : this.values) {
            prest.setObject(i, object);
            i++;
         }

         prest.executeUpdate();
         prest.close();
      } catch (SQLException e) {
         e.printStackTrace();
      }
   }
}
