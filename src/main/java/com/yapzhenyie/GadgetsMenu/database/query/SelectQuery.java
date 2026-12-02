package com.yapzhenyie.GadgetsMenu.database.query;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseStorage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SelectQuery extends Query {
   private boolean and = false;
   private PreparedStatement prest;
   private final List<Object> values = new ArrayList<>();

   public SelectQuery(Connection connection, String sql) {
      super(connection, sql);
   }

   public SelectQuery where(String key, Object value) {
      if (this.and) {
         this.sql = this.sql + " AND";
      } else {
         this.sql = this.sql + " WHERE";
      }

      this.sql = this.sql + " " + key + "=";
      this.values.add(value);
      this.sql = this.sql + "?";
      this.and = true;
      return this;
   }

   public ResultSet execute() {
      try {
         if (GadgetsMenu.getGadgetsMenuData().getDatabaseStorage() == DatabaseStorage.MYSQL) {
            this.prest = this.connection.prepareStatement(this.sql, 1004, 1007);
         } else {
            this.prest = this.connection.prepareStatement(this.sql);
         }

         int i = 1;

         for (Object object : this.values) {
            this.prest.setObject(i, object);
            i++;
         }

         return this.prest.executeQuery();
      } catch (SQLException e) {
         e.printStackTrace();
         return null;
      }
   }

   public void close() {
      if (this.prest != null) {
         try {
            this.prest.close();
         } catch (SQLException e) {
            e.printStackTrace();
         }
      }
   }
}
