package com.yapzhenyie.GadgetsMenu.database.query;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseStorage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UpdateQuery extends Query {
   private boolean comma = false;
   private boolean and = false;
   private final List<Object> values = new ArrayList<>();

   public UpdateQuery(Connection connection, String sql) {
      super(connection, sql);
   }

   public UpdateQuery set(String field, Object value) {
      if (this.comma) {
         this.sql = this.sql + ",";
      }

      this.values.add(value);
      this.sql = this.sql + " " + field + "=?";
      this.comma = true;
      return this;
   }

   public UpdateQuery setExpression(String field, String expression, Object... parameters) {
      if (this.comma) {
         this.sql = this.sql + ",";
      }

      this.sql = this.sql + " " + field + "=" + expression;

      for (Object parameter : parameters) {
         this.values.add(parameter);
      }

      this.comma = true;
      return this;
   }

   public UpdateQuery where(String key, Object value) {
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
