package com.yapzhenyie.GadgetsMenu.database;

import com.yapzhenyie.GadgetsMenu.database.query.CreateQuery;
import com.yapzhenyie.GadgetsMenu.database.query.DeleteQuery;
import com.yapzhenyie.GadgetsMenu.database.query.InsertQuery;
import com.yapzhenyie.GadgetsMenu.database.query.SelectQuery;
import com.yapzhenyie.GadgetsMenu.database.query.UpdateQuery;
import java.sql.Connection;

public class Table {
   private final Connection connection;
   private final String table;

   public Table(Connection connection, String table) {
      this.connection = connection;
      this.table = table;
   }

   public String getTableName() {
      return this.table;
   }

   public SelectQuery select() {
      return this.select("*");
   }

   public SelectQuery select(String selection) {
      return new SelectQuery(this.connection, "SELECT " + selection + " FROM " + this.table);
   }

   public CreateQuery create() {
      return new CreateQuery(this.connection, "CREATE TABLE IF NOT EXISTS " + this.table + " (");
   }

   public UpdateQuery update() {
      return new UpdateQuery(this.connection, "UPDATE " + this.table + " SET");
   }

   public InsertQuery insert() {
      return new InsertQuery(this.connection, "INSERT INTO " + this.table + " (");
   }

   public DeleteQuery delete() {
      return new DeleteQuery(this.connection, "DELETE FROM " + this.table);
   }
}
