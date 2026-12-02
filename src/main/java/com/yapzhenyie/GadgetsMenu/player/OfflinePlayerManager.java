package com.yapzhenyie.GadgetsMenu.player;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxesManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.MysteryBoxType;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class OfflinePlayerManager {
   @NotNull
   protected static final GadgetsMenu plugin = GadgetsMenu.getInstance();
   private UUID uuid;
   private OfflinePlayer player;

   public OfflinePlayerManager(UUID uuid) {
      this.uuid = uuid;
      this.player = Bukkit.getOfflinePlayer(uuid);
   }

   public String getName() {
      return this.player.getName();
   }

   public UUID getUUID() {
      return this.uuid;
   }

   public OfflinePlayer getPlayer() {
      return this.player;
   }

   public boolean isOfflinePlayer() {
      return true;
   }

   public int getMysteryDust() {
      try {
         return plugin.getEconomyStorageManager().getActiveEconomyProvider().getBalance(this);
      } catch (Exception e) {
         return 0;
      }
   }

   public boolean addMysteryDust(int amount) {
      return plugin.getEconomyStorageManager().getActiveEconomyProvider().addBalance(this, amount);
   }

   public boolean setMysteryDust(int amount) {
      if (amount < 0) {
         throw new IllegalArgumentException("The data cannot be negative value.");
      } else {
         return plugin.getEconomyStorageManager().getActiveEconomyProvider().setBalance(this, amount);
      }
   }

   public boolean removeMysteryDust(int amount) {
      if (this.getMysteryDust() - amount < 0) {
         throw new IllegalArgumentException("The new data cannot be negative value.");
      } else {
         return plugin.getEconomyStorageManager().getActiveEconomyProvider().removeBalance(this, amount);
      }
   }

   public void setPetName(String name) {
      Pattern p = Pattern.compile("[$+,:;=?@#|'<>.^*()%!]");
      Matcher m = p.matcher(name);
      if (m.find()) {
         name = name.replaceAll("[$+,:;=?@#|'<>.^*()%!]", "");
      }

      name = ChatUtil.format(name);
      GadgetsMenu.getDatabaseManager().getDatabaseUtils().setPetName(this, name);
   }

   public void resetPetName() {
      String defaultPetName = GadgetsMenu.getGadgetsMenuData().getDefaultPetName().replace("{PLAYER}", this.getPlayer().getName());
      Pattern p = Pattern.compile("[$+,:;=?@#|'<>.^*()%!]");
      Matcher m = p.matcher(defaultPetName);
      if (m.find()) {
         defaultPetName = defaultPetName.replaceAll("[$+,:;=?@#|'<>.^*()%!]", "");
      }

      GadgetsMenu.getDatabaseManager().getDatabaseUtils().setPetName(this, ChatUtil.format(defaultPetName));
   }

   public void giveMysteryBoxes(MysteryBoxType mysteryBoxType, Long expiryDate, boolean requirePerm, String details, int amount) {
      if (amount <= 0) {
         throw new IllegalArgumentException("The amount must be possitive number!");
      }

      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         for (int i = 1; i <= amount; i++) {
            MysteryBoxesManager.giveMysteryBoxes(this, mysteryBoxType, requirePerm, details, expiryDate);
         }
      });
   }

   public void giveMysteryBoxes(Long expiryDate, boolean requirePerm, String details, int amount) {
      if (amount <= 0) {
         throw new IllegalArgumentException("The amount must be possitive number!");
      }

      Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
         for (int i = 1; i <= amount; i++) {
            int random = GadgetsMenu.random().nextInt(5) + 1;
            MysteryBoxesManager.giveMysteryBoxes(this, MysteryBoxType.valueOfByName("Normal Mystery Box #" + random), requirePerm, details, expiryDate);
         }
      });
   }

   public void giveMysteryBoxes(
      Long expiryDate,
      boolean requirePerm,
      String details,
      int amount,
      float totalChance,
      float oneStarChance,
      float twoStarChance,
      float threeStarChance,
      float fourStarChance,
      float fiveStarChance
   ) {
      if (amount <= 0) {
         throw new IllegalArgumentException("The amount must be possitive number!");
      }

      Bukkit.getScheduler()
         .runTaskAsynchronously(
            GadgetsMenu.getInstance(),
            () -> {
               for (int i = 1; i <= amount; i++) {
                  float allchance = oneStarChance + twoStarChance + threeStarChance + fourStarChance + fiveStarChance;
                  float random = MathUtil.randomFloat(0.0F, allchance);
                  int q = 1;
                  if (random <= oneStarChance) {
                     q = 1;
                  } else if (random > oneStarChance && random <= oneStarChance + twoStarChance) {
                     q = 2;
                  } else if (random > oneStarChance + twoStarChance && random <= oneStarChance + twoStarChance + threeStarChance) {
                     q = 3;
                  } else if (random > oneStarChance + twoStarChance + threeStarChance
                     && random <= oneStarChance + twoStarChance + threeStarChance + fourStarChance) {
                     q = 4;
                  } else if (random > oneStarChance + twoStarChance + threeStarChance + fourStarChance
                     && random <= oneStarChance + twoStarChance + threeStarChance + fourStarChance + fiveStarChance) {
                     q = 5;
                  } else {
                     q = GadgetsMenu.random().nextInt(5) + 1;
                  }

                  MysteryBoxType boxType = MysteryBoxType.valueOfByName("Normal Mystery Box #" + q);
                  MysteryBoxesManager.giveMysteryBoxes(this, boxType, requirePerm, details, expiryDate);
               }
            }
         );
   }

   public int getMysteryBoxes() {
      return this.getPlayer() == null ? 0 : GadgetsMenu.getDatabaseManager().getDatabaseUtils().getMysteryBoxes(this);
   }

   public void saveOfflinePlayerMysteryBoxes(MysteryBoxes box) {
      if (this.isOfflinePlayer()) {
         if (GadgetsMenu.getGadgetsMenuData().isMysteryBoxesEnabled()) {
            if (this.getPlayer() != null) {
               if (this.getPlayer().getUniqueId() != null) {
                  if (GadgetsMenu.getDatabaseManager().getDatabaseUtils().isExist(this.player)) {
                     GadgetsMenu.getDatabaseManager().getDatabaseUtils().addMysteryBox(this.getUUID(), this.getUID(), box);
                  }
               }
            }
         }
      }
   }

   public int getUID() {
      return GadgetsMenu.getDatabaseManager().getDatabaseUtils().getUID(this.uuid);
   }
}
