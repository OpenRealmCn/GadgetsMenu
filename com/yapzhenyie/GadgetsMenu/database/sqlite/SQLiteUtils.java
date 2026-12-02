package com.yapzhenyie.GadgetsMenu.database.sqlite;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseUtils;
import com.yapzhenyie.GadgetsMenu.database.query.SelectQuery;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.animations.AnimationType;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

public class SQLiteUtils extends DatabaseUtils {
   private SQLiteManager sqliteManager;

   public SQLiteUtils(SQLiteManager sqliteManager) {
      super(sqliteManager);
      this.sqliteManager = sqliteManager;
   }

   @Override
   public void initPlayerStats(PlayerManager pManager) {
      if (pManager != null) {
         if (this.sqliteManager.getConnection() != null) {
            SelectQuery sQuery = null;
            ResultSet rs = null;

            try {
               String uuid = pManager.getUUID().toString();
               String playername = pManager.getName();
               sQuery = this.sqliteManager.getTable().select().where("UUID", uuid);
               rs = sQuery.execute();
               if (!rs.next()) {
                  this.sqliteManager
                     .getTable()
                     .insert()
                     .insert("UUID, Name, Mystery_Dust")
                     .value(uuid)
                     .value(playername)
                     .value(GadgetsMenu.getGadgetsMenuData().getDefaultMysteryDust())
                     .execute();
                  this.sqliteManager
                     .getTable()
                     .update()
                     .set("Pet_Name", ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getDefaultPetName()).replace("{PLAYER}", playername))
                     .where("UUID", uuid)
                     .execute();
               }

               SelectQuery selectQuery = this.sqliteManager.getTable().select().where("UUID", uuid);
               ResultSet res = selectQuery.execute();
               res.next();
               int uid = res.getInt("id");
               String s = res.getString("Name");
               int mysteryDust = res.getInt("Mystery_Dust");
               int giftPacks = res.getInt("Mystery_Gift_Packs");
               int giftSent = res.getInt("Mystery_Gift_Sent");
               int giftReceived = res.getInt("Mystery_Gift_Received");
               String petName = res.getString("Pet_Name");
               boolean selfMorphView = Boolean.parseBoolean(res.getString("Self_Morph_View"));
               boolean bypassCooldown = Boolean.parseBoolean(res.getString("Bypass_Cooldown"));
               AnimationType animation = AnimationType.valueOf(res.getString("Mystery_Vault_Animation"));
               String recentLootsFound = res.getString("Recent_Loots_Found");
               pManager.loadDatabaseData(
                  uid, mysteryDust, giftPacks, giftSent, giftReceived, petName, selfMorphView, bypassCooldown, animation, recentLootsFound
               );
               if (s == null) {
                  this.sqliteManager.getTable().update().set("Name", playername).where("UUID", uuid).execute();
               }

               if (s != null && !s.equals(playername)) {
                  this.sqliteManager.getTable().update().set("Name", playername).where("UUID", uuid).execute();
               }

               if (selectQuery != null) {
                  selectQuery.close();
               }

               if (res != null) {
                  res.close();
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

      this.sqliteManager.getTable().update().set("Recent_Loots_Found", recentLootsFound).where("id", UID).execute();
   }

   @Override
   public boolean isExist(OfflinePlayer player) {
      if (player == null) {
         return false;
      }

      if (this.sqliteManager.getConnection() == null) {
         return false;
      }

      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("UUID", player.getUniqueId().toString());
         res = sQuery.execute();
         return res.next();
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
         sQuery = this.sqliteManager.getTable().select().where("UUID", uuid.toString());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the record id of " + uuid, null);
            return -1;
         } else {
            return !res.next() ? -1 : res.getInt("id");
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
         sQuery = this.sqliteManager.getTable().select().where("UUID", uuid.toString());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the mystery dust of " + uuid, null);
            return 0;
         } else {
            return !res.next() ? 0 : res.getInt("Mystery_Dust");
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
      if (this.sqliteManager != null && this.sqliteManager.getTable() != null) {
         Bukkit.getScheduler()
            .runTaskAsynchronously(
               GadgetsMenu.getInstance(),
               () -> this.sqliteManager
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
      if (this.sqliteManager != null && this.sqliteManager.getTable() != null) {
         Bukkit.getScheduler()
            .runTaskAsynchronously(
               GadgetsMenu.getInstance(),
               () -> this.sqliteManager
                  .getTable()
                  .update()
                  .setExpression("Mystery_Dust", "MAX(Mystery_Dust - ?, 0)", mysteryDust)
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
      if (this.sqliteManager != null && this.sqliteManager.getTable() != null) {
         Bukkit.getScheduler()
            .runTaskAsynchronously(
               GadgetsMenu.getInstance(),
               () -> this.sqliteManager.getTable().update().set("Mystery_Dust", mysteryDust).where("UUID", uuid.toString()).execute()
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
            () -> this.sqliteManager.getTable().update().set("Pet_Name", name != null ? name : "Unknown").where("id", pManager.getUID()).execute()
         );
   }

   @Override
   public int getMysteryGiftPacks(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the mystery gift packs of " + pManager.getUUID(), null);
            return 0;
         } else {
            return !res.next() ? 0 : res.getInt("Mystery_Gift_Packs");
         }
      } catch (SQLException e) {
         this.logFailedRead("the mystery gift packs of " + pManager.getUUID(), e);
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
   public void addMysteryGiftPacks(OfflinePlayerManager pManager, int pack) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.sqliteManager
               .getTable()
               .update()
               .setExpression("Mystery_Gift_Packs", "Mystery_Gift_Packs + ?", pack)
               .where("id", pManager.getUID())
               .execute()
         );
   }

   @Override
   public void removeMysteryGiftPacks(OfflinePlayerManager pManager, int pack) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.sqliteManager
               .getTable()
               .update()
               .setExpression("Mystery_Gift_Packs", "MAX(Mystery_Gift_Packs - ?, 0)", pack)
               .where("id", pManager.getUID())
               .execute()
         );
   }

   @Override
   public int getMysteryGiftSent(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the sent mystery gifts of " + pManager.getUUID(), null);
            return 0;
         } else {
            return !res.next() ? 0 : res.getInt("Mystery_Gift_Sent");
         }
      } catch (SQLException e) {
         this.logFailedRead("the sent mystery gifts of " + pManager.getUUID(), e);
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
   public void addMysteryGiftSent(OfflinePlayerManager pManager, int amount) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.sqliteManager
               .getTable()
               .update()
               .setExpression("Mystery_Gift_Sent", "Mystery_Gift_Sent + ?", amount)
               .where("id", pManager.getUID())
               .execute()
         );
   }

   @Override
   public int getMysteryGiftReceived(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         if (res == null) {
            this.logFailedRead("the received mystery gifts of " + pManager.getUUID(), null);
            return 0;
         } else {
            return !res.next() ? 0 : res.getInt("Mystery_Gift_Received");
         }
      } catch (SQLException e) {
         this.logFailedRead("the received mystery gifts of " + pManager.getUUID(), e);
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
   public void addMysteryGiftReceived(OfflinePlayerManager pManager, int amount) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.sqliteManager
               .getTable()
               .update()
               .setExpression("Mystery_Gift_Received", "Mystery_Gift_Received + ?", amount)
               .where("id", pManager.getUID())
               .execute()
         );
   }

   @Override
   public void setSeeSelfMorph(OfflinePlayerManager pManager, boolean enabled) {
      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> this.sqliteManager.getTable().update().set("Self_Morph_View", enabled ? "true" : "false").where("id", pManager.getUID()).execute()
         );
   }

   @Override
   public boolean canSeeSelfMorph(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.next();
         return Boolean.parseBoolean(res.getString("Self_Morph_View"));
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
            () -> this.sqliteManager.getTable().update().set("Bypass_Cooldown", enabled ? "true" : "false").where("id", pManager.getUID()).execute()
         );
   }

   @Override
   public boolean isCooldownBypass(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.next();
         return Boolean.parseBoolean(res.getString("Bypass_Cooldown"));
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
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.next();
         return AnimationType.valueOf(res.getString("Mystery_Vault_Animation"));
      } catch (SQLException e) {
         return AnimationType.NORMAL;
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
   public void setMysteryVaultAnimation(OfflinePlayerManager pManager, AnimationType animation) {
      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         if (animation == null) {
            throw new NullPointerException("The animation can not be null.");
         }

         this.sqliteManager.getTable().update().set("Mystery_Vault_Animation", animation.getName()).where("id", pManager.getUID()).execute();
      });
   }

   @Override
   public String getRecentLootsFound(OfflinePlayerManager pManager) {
      SelectQuery sQuery = null;
      ResultSet res = null;

      try {
         sQuery = this.sqliteManager.getTable().select().where("id", pManager.getUID());
         res = sQuery.execute();
         res.next();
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
         sQuery = this.sqliteManager.getTable().select().where("id", uid);
         resultSet = sQuery.execute();
         resultSet.next();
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
   public void syncEquippedCosmetics(List<String> indexes, List<String> value, int uid) {
      if (indexes.size() == value.size()) {
         String query = "";

         for (int i = 0; i < indexes.size(); i++) {
            String finalName = value.get(i);
            if (finalName == null) {
               finalName = "none";
            }

            query = query + indexes.get(i) + " = '" + finalName + "', ";
         }

         if (query.endsWith(", ")) {
            query = query.substring(0, query.length() - 2);
         }

         try {
            PreparedStatement statement = this.sqliteManager
               .getConnection()
               .prepareStatement("UPDATE " + this.sqliteManager.tableName + " SET " + query + "  WHERE id = '" + uid + "'");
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
         sQuery = this.sqliteManager.getMysteryBoxesTable().select("Loots").where("UID", pManager.getUID());
         res = sQuery.execute();

         while (res.next()) {
            String loots = res.getString("Loots");

            try {
               MysteryBoxes box = new MysteryBoxes(loots);
               if (box.isExpirable() && box.isExpired()) {
                  this.removeMysteryBox(pManager.getUID(), box);
               } else {
                  pManager.mysteryBoxes().add(box);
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
         sQuery = this.sqliteManager.getMysteryBoxesTable().select("Loots").where("UID", pManager.getUID());
         res = sQuery.execute();

         while (res.next()) {
            String loots = res.getString("Loots");

            try {
               MysteryBoxes box = new MysteryBoxes(loots);
               if (box.isExpirable() && box.isExpired()) {
                  this.removeMysteryBox(pManager.getUID(), box);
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
            () -> this.sqliteManager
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
            () -> this.sqliteManager.getMysteryBoxesTable().delete().where("UID", uid).where("Loots", mysteryBox.toEncodedString()).execute()
         );
   }
}
