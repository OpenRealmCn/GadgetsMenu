package com.yapzhenyie.GadgetsMenu.database.query;

import java.sql.Connection;

public class Query {
   protected final Connection connection;
   protected String sql;

   public Query(Connection connection, String sql) {
      this.connection = connection;
      this.sql = sql;
   }

   @Override
   public String toString() {
      return this.sql;
   }
}
