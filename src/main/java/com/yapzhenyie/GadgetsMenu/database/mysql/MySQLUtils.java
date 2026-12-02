package com.yapzhenyie.GadgetsMenu.database.mysql;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseUtils;
import com.yapzhenyie.GadgetsMenu.database.query.SelectQuery;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.animations.AnimationType;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

public class MySQLUtils extends DatabaseUtils {
   private MySQLManager mySQLManager;

   public MySQLUtils(MySQLManager mySQLManager) {
      super(mySQLManager);
      this.mySQLManager = mySQLManager;
   }

   @Override
   public void initPlayerStats(PlayerManager pManager) {
      if (pManager != null) {
         if (this.mySQLManager.getConnection() != null) {
            SelectQuery sQuery = null;
            ResultSet rs = null;

            try {
               String uuid = pManager.getUUID().toString();
               String playername = pManager.getName();
               sQuery = this.mySQLManager.getTable().select().where("UUID", uuid);
               rs = sQuery.execute();
               if (!rs.next()) {
                  this.mySQLManager
                     .getTable()
                     .insert()
                     .insert("UUID, Name, Mystery_Dust")
                     .value(uuid)
                     .value(playername)
                     .value(GadgetsMenu.getGadgetsMenuData().getDefaultMysteryDust())
                     .execute();
                  this.mySQLManager
                     .getTable()
                     .update()
                     .set("Pet_Name", ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getDefaultPetName()).replace("{PLAYER}", playername))
                     .where("UUID", uuid)
                     .execute();
               } else {
                  ResultSet res = null;
                  SelectQuery selectQuery = this.mySQLManager.getTable().select().where("UUID", uuid);
                  res = selectQuery.execute();
                  res.first();
                  int uid = res.getInt("id");
                  String s = res.getString("Name");
                  int mysteryDust = res.getInt("Mystery_Dust");
                  int giftPacks = res.getInt("Mystery_Gift_Packs");
                  int giftSent = res.getInt("Mystery_Gift_Sent");
                  int giftReceived = res.getInt("Mystery_Gift_Received");
                  String petName = res.getString("Pet_Name");
                  boolean selfMorphView = res.getBoolean("Self_Morph_View");
                  boolean bypassCooldown = res.getBoolean("Bypass_Cooldown");
                  AnimationType animation = AnimationType.valueOf(res.getString("Mystery_Vault_Animation"));
                  String recentLootsFound = res.getString("Recent_Loots_Found");
                  pManager.loadDatabaseData(
                     uid, mysteryDust, giftPacks, giftSent, giftReceived, petName, selfMorphView, bypassCooldown, animation, recentLootsFound
                  );
                  if (s == null) {
                     this.mySQLManager.getTable().update().set("Name", playername).where("UUID", uuid).execute();
                  }

                  if (s != null && !s.equals(playername)) {
                     this.mySQLManager.getTable().update().set("Name", playername).where("UUID", uuid).execute();
                  }

                  if (selectQuery != null) {
                     selectQuery.close();
                  }

                  if (res != null) {
                     res.close();
                  }
               }
            } catch (SQLException e) {
               e.printStackTrace();
            } finally {
               if (sQuery != null) {
                  sQuery.close();
               }

               if (rs != null) {
                  try {
                     rs.close();
                  } catch (SQLException var26) {
                  }
               }
            }
         }
      }
   }

   @Override
   public void savePlayerStats(int UID, String recentLootsFound) {
      if (recentLootsFound == null) {
         recentLootsFound = "";
      }

      this.mySQLManager.getTable().update().set("Recent_Loots_Found", recentLootsFound).where("id", UID).execute();
   }

   @Override
   public boolean isExist(OfflinePlayer player) {
      if (player == null) {
         return false;
      }

      if (this.mySQLManager.getConnection() == null) {
         return false;
      }

      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("UUID", player.getUniqueId().toString());
         res = sQuery.execute();
         return res.first();
      } catch (SQLException e) {
         e.printStackTrace();
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var13) {
            }
         }
      }

      return false;
   }

   @Override
   public int getUID(UUID uuid) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("UUID", uuid.toString());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the record id of " + uuid, null);
            return -1;
         } else {
            return !res.first() ? -1 : res.getInt("id");
         }
      } catch (SQLException e) {
         this.logFailedRead("the record id of " + uuid, e);
         return -1;
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var16) {
            }
         }
      }
   }

   @Override
   public int getMysteryDust(UUID uuid) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("UUID", uuid.toString());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the mystery dust of " + uuid, null);
            return 0;
         } else {
            return !res.first() ? 0 : res.getInt("Mystery_Dust");
         }
      } catch (SQLException e) {
         this.logFailedRead("the mystery dust of " + uuid, e);
         return 0;
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var16) {
            }
         }
      }
   }

   @Override
   public boolean addMysteryDust(UUID uuid, int mysteryDust) {
      if (this.mySQLManager != null && this.mySQLManager.getTable() != null) {
         Bukkit.getScheduler()
            .runTaskAsynchronously(
               GadgetsMenu.getInstance(),
               () -> this.mySQLManager
                  .getTable()
                  .update()
                  .setExpression("Mystery_Dust", "Mystery_Dust + ?", mysteryDust)
                  .where("UUID", uuid.toString())
                  .execute()
            );
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean removeMysteryDust(UUID uuid, int mysteryDust) {
      if (this.mySQLManager != null && this.mySQLManager.getTable() != null) {
         Bukkit.getScheduler()
            .runTaskAsynchronously(
               GadgetsMenu.getInstance(),
               () -> this.mySQLManager
                  .getTable()
                  .update()
                  .setExpression("Mystery_Dust", "GREATEST(Mystery_Dust - ?, 0)", mysteryDust)
                  .where("UUID", uuid.toString())
                  .execute()
            );
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean setMysteryDust(UUID uuid, int mysteryDust) {
      if (this.mySQLManager != null && this.mySQLManager.getTable() != null) {
         Bukkit.getScheduler()
            .runTaskAsynchronously(
               GadgetsMenu.getInstance(), () -> this.mySQLManager.getTable().update().set("Mystery_Dust", mysteryDust).where("UUID", uuid.toString()).execute()
            );
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void setPetName(OfflinePlayerManager pManager, String name) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> {
               DatabaseMetaData metaData = null;
               ResultSet rs = null;

               try {
                  metaData = this.mySQLManager.getConnection().getMetaData();
                  rs = metaData.getColumns(null, null, this.mySQLManager.tableName, "Pet_Name");
                  if (rs.next()) {
                     this.mySQLManager
                        .getTable()
                        .update()
                        .set("Pet_Name", name != null ? name.replace("'", "''") : "Unknown")
                        .where("id", pManager.getUID())
                        .execute();
                     return;
                  }

                  PreparedStatement statement = this.mySQLManager
                     .getConnection()
                     .prepareStatement("ALTER TABLE " + this.mySQLManager.tableName + " ADD Pet_Name VARCHAR(255) NOT NULL", 1004, 1007);
                  statement.executeUpdate();
                  statement.close();
                  this.mySQLManager
                     .getTable()
                     .update()
                     .set("Pet_Name", GadgetsMenu.getGadgetsMenuData().getDefaultPetName())
                     .where("id", pManager.getUID())
                     .execute();
               } catch (SQLException e) {
                  e.printStackTrace();
                  return;
               } finally {
                  if (rs != null) {
                     try {
                        rs.close();
                     } catch (SQLException var15) {
                     }
                  }
               }
            }
         );
   }

   @Override
   public int getMysteryGiftPacks(OfflinePlayerManager pManager) {
      ResultSet rs = null;
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         DatabaseMetaData metaData = this.mySQLManager.getConnection().getMetaData();
         rs = metaData.getColumns(null, null, this.mySQLManager.tableName, "Mystery_Gift_Packs");
         if (!rs.next()) {
            PreparedStatement statement = this.mySQLManager
               .getConnection()
               .prepareStatement("ALTER TABLE " + this.mySQLManager.tableName + " ADD Mystery_Gift_Packs INT(11) DEFAULT 0 NOT NULL", 1004, 1007);
            statement.executeUpdate();
            statement.close();
            return 0;
         } else {
            sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
            res = sQuery.execute();
            if (res == null) {
               this.logFailedRead("the mystery gift packs of " + pManager.getUUID(), null);
               return 0;
            } else {
               return !res.first() ? 0 : res.getInt("Mystery_Gift_Packs");
            }
         }
      } catch (SQLException e) {
         this.logFailedRead("the mystery gift packs of " + pManager.getUUID(), e);
         return 0;
      } finally {
         if (rs != null) {
            try {
               rs.close();
            } catch (SQLException var26) {
            }
         }

         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var25) {
            }
         }
      }
   }

   @Override
   public void addMysteryGiftPacks(OfflinePlayerManager pManager, int pack) {
      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         this.getMysteryGiftPacks(pManager);
         this.mySQLManager.getTable().update().setExpression("Mystery_Gift_Packs", "Mystery_Gift_Packs + ?", pack).where("id", pManager.getUID()).execute();
      });
   }

   @Override
   public void removeMysteryGiftPacks(OfflinePlayerManager pManager, int pack) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> {
               this.getMysteryGiftPacks(pManager);
               this.mySQLManager
                  .getTable()
                  .update()
                  .setExpression("Mystery_Gift_Packs", "GREATEST(Mystery_Gift_Packs - ?, 0)", pack)
                  .where("id", pManager.getUID())
                  .execute();
            }
         );
   }

   @Override
   public int getMysteryGiftSent(OfflinePlayerManager pManager) {
      ResultSet rs = null;
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         DatabaseMetaData metaData = this.mySQLManager.getConnection().getMetaData();
         rs = metaData.getColumns(null, null, this.mySQLManager.tableName, "Mystery_Gift_Sent");
         if (!rs.next()) {
            PreparedStatement statement = this.mySQLManager
               .getConnection()
               .prepareStatement("ALTER TABLE " + this.mySQLManager.tableName + " ADD Mystery_Gift_Sent INT(11) DEFAULT 0 NOT NULL", 1004, 1007);
            statement.executeUpdate();
            statement.close();
            return 0;
         } else {
            sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
            res = sQuery.execute();
            if (res == null) {
               this.logFailedRead("the sent mystery gifts of " + pManager.getUUID(), null);
               return 0;
            } else {
               return !res.first() ? 0 : res.getInt("Mystery_Gift_Sent");
            }
         }
      } catch (SQLException e) {
         this.logFailedRead("the sent mystery gifts of " + pManager.getUUID(), e);
         return 0;
      } finally {
         if (rs != null) {
            try {
               rs.close();
            } catch (SQLException var26) {
            }
         }

         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var25) {
            }
         }
      }
   }

   @Override
   public void addMysteryGiftSent(OfflinePlayerManager pManager, int amount) {
      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         this.getMysteryGiftSent(pManager);
         this.mySQLManager.getTable().update().setExpression("Mystery_Gift_Sent", "Mystery_Gift_Sent + ?", amount).where("id", pManager.getUID()).execute();
      });
   }

   @Override
   public int getMysteryGiftReceived(OfflinePlayerManager pManager) {
      ResultSet rs = null;
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         DatabaseMetaData metaData = this.mySQLManager.getConnection().getMetaData();
         rs = metaData.getColumns(null, null, this.mySQLManager.tableName, "Mystery_Gift_Received");
         if (!rs.next()) {
            PreparedStatement statement = this.mySQLManager
               .getConnection()
               .prepareStatement("ALTER TABLE " + this.mySQLManager.tableName + " ADD Mystery_Gift_Received INT(11) DEFAULT 0 NOT NULL", 1004, 1007);
            statement.executeUpdate();
            statement.close();
            return 0;
         } else {
            sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
            res = sQuery.execute();
            if (res == null) {
               this.logFailedRead("the received mystery gifts of " + pManager.getUUID(), null);
               return 0;
            } else {
               return !res.first() ? 0 : res.getInt("Mystery_Gift_Received");
            }
         }
      } catch (SQLException e) {
         this.logFailedRead("the received mystery gifts of " + pManager.getUUID(), e);
         return 0;
      } finally {
         if (rs != null) {
            try {
               rs.close();
            } catch (SQLException var26) {
            }
         }

         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var25) {
            }
         }
      }
   }

   @Override
   public void addMysteryGiftReceived(OfflinePlayerManager pManager, int amount) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> {
               this.getMysteryGiftReceived(pManager);
               this.mySQLManager
                  .getTable()
                  .update()
                  .setExpression("Mystery_Gift_Received", "Mystery_Gift_Received + ?", amount)
                  .where("id", pManager.getUID())
                  .execute();
            }
         );
   }

   @Override
   public void setSeeSelfMorph(OfflinePlayerManager pManager, boolean enabled) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.mySQLManager.getTable().update().set("Self_Morph_View", enabled ? "true" : "false").where("id", pManager.getUID()).execute()
         );
   }

   @Override
   public boolean canSeeSelfMorph(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.first();
         return res.getBoolean("Self_Morph_View");
      } catch (SQLException e) {
         return false;
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var14) {
            }
         }
      }
   }

   @Override
   public void setCooldownBypass(OfflinePlayerManager pManager, boolean enabled) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.mySQLManager.getTable().update().set("Bypass_Cooldown", enabled ? "true" : "false").where("id", pManager.getUID()).execute()
         );
   }

   @Override
   public boolean isCooldownBypass(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.first();
         return res.getBoolean("Bypass_Cooldown");
      } catch (SQLException e) {
         return false;
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var14) {
            }
         }
      }
   }

   @Override
   public AnimationType getMysteryVaultAnimation(OfflinePlayerManager pManager) {
      ResultSet rs = null;
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         DatabaseMetaData metaData = this.mySQLManager.getConnection().getMetaData();
         rs = metaData.getColumns(null, null, this.mySQLManager.tableName, "Mystery_Vault_Animation");
         if (!rs.next()) {
            PreparedStatement statement = this.mySQLManager
               .getConnection()
               .prepareStatement(
                  "ALTER TABLE " + this.mySQLManager.tableName + " ADD Mystery_Vault_Animation VARCHAR(255) DEFAULT 'Normal' NOT NULL", 1004, 1007
               );
            statement.executeUpdate();
            statement.close();
            this.setMysteryVaultAnimation(pManager, AnimationType.NORMAL);
            return AnimationType.NORMAL;
         } else {
            sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
            res = sQuery.execute();
            res.first();
            return AnimationType.valueOf(res.getString("Mystery_Vault_Animation"));
         }
      } catch (SQLException e) {
         return AnimationType.NORMAL;
      } finally {
         if (rs != null) {
            try {
               rs.close();
            } catch (SQLException var22) {
            }
         }

         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var21) {
            }
         }
      }
   }

   @Override
   public void setMysteryVaultAnimation(OfflinePlayerManager pManager, AnimationType animation) {
      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         if (animation == null) {
            throw new NullPointerException("The animation can not be null.");
         }

         this.mySQLManager.getTable().update().set("Mystery_Vault_Animation", animation.getName()).where("id", pManager.getUID()).execute();
      });
   }

   @Override
   public String getRecentLootsFound(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.first();
         return res.getString("Recent_Loots_Found");
      } catch (SQLException e) {
         return "";
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var14) {
            }
         }
      }
   }

   @Override
   public List<String> getEquippedCosmetics(List<String> cosmeticIndexes, int uid) {
      ResultSet resultSet = null;
      SelectQuery sQuery = null;

      try {
         sQuery = this.mySQLManager.getTable().select().where("id", uid);
         resultSet = sQuery.execute();
         resultSet.first();
         List<String> results = new ArrayList<>();

         for (int i = 0; i < cosmeticIndexes.size(); i++) {
            results.add(resultSet.getString(cosmeticIndexes.get(i)));
         }

         return results;
      } catch (SQLException e) {
         return null;
      } finally {
         if (resultSet != null) {
            try {
               resultSet.close();
            } catch (SQLException var15) {
            }
         }

         if (sQuery != null) {
            sQuery.close();
         }
      }
   }

   @Override
   public void syncEquippedCosmetics(List<String> cosmeticIndexes, List<String> name, int uid) {
      if (cosmeticIndexes.size() == name.size()) {
         String query = "";

         for (int i = 0; i < cosmeticIndexes.size(); i++) {
            String finalName = name.get(i);
            if (finalName == null) {
               finalName = "none";
            }

            query = query + cosmeticIndexes.get(i) + " = '" + finalName + "', ";
         }

         if (query.endsWith(", ")) {
            query = query.substring(0, query.length() - 2);
         }

         try {
            PreparedStatement statement = this.mySQLManager
               .getConnection()
               .prepareStatement("UPDATE " + this.mySQLManager.tableName + " SET " + query + "  WHERE `id` = " + uid, 1004, 1007);
            statement.executeUpdate();
            statement.close();
         } catch (SQLException e) {
            e.printStackTrace();
         }
      }
   }

   @Override
   public boolean loadMysteryBoxes(PlayerManager pManager) {
      Validate.notNull(pManager);
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getMysteryBoxesTable().select("Loots").where("UID", pManager.getUID());
         res = sQuery.execute();

         while (res.next()) {
            String loots = res.getString("Loots");

            try {
               MysteryBoxes boxes = new MysteryBoxes(loots);
               if (boxes.isExpirable()) {
                  if (!boxes.isExpired()) {
                     pManager.mysteryBoxes().add(boxes);
                  } else {
                     this.removeMysteryBox(pManager.getUID(), boxes);
                  }
               } else {
                  pManager.mysteryBoxes().add(boxes);
               }
            } catch (NullPointerException e) {
               e.printStackTrace();
            }
         }

         return true;
      } catch (SQLException e) {
         return false;
      } finally {
         if (sQuery != null) {
            sQuery.close();
         }

         if (res != null) {
            try {
               res.close();
            } catch (SQLException var15) {
            }
         }
      }
   }

   @Override
   public int getMysteryBoxes(OfflinePlayerManager pManager) {
      Validate.notNull(pManager);
      int count = 0;
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.mySQLManager.getMysteryBoxesTable().select("Loots").where("UID", pManager.getUID());
         res = sQuery.execute();

         while (res.next()) {
            String loots = res.getString("Loots");

            try {
               MysteryBoxes boxes = new MysteryBoxes(loots);
               if (boxes.isExpirable() && boxes.isExpired()) {
                  this.removeMysteryBox(pManager.getUID(), boxes);
               } else {
                  count++;
               }
            } catch (NullPointerException e) {
               e.printStackTrace();
            }
         }

         return count;
      } catch (SQLException e) {
         return 0;
      } finally {
         if (res != null) {
            try {
               res.close();
            } catch (SQLException var16) {
            }
         }

         if (sQuery != null) {
            sQuery.close();
         }
      }
   }

   @Override
   public void addMysteryBox(UUID uuid, int uid, MysteryBoxes mysteryBox) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.mySQLManager
               .getMysteryBoxesTable()
               .insert()
               .insert("UUID, UID, Loots")
               .value(uuid.toString())
               .value(uid)
               .value(mysteryBox.toEncodedString())
               .execute()
         );
   }

   @Override
   public void removeMysteryBox(int uid, MysteryBoxes mysteryBox) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.mySQLManager.getMysteryBoxesTable().delete().where("UID", uid).where("Loots", mysteryBox.toEncodedString()).execute()
         );
   }
}
