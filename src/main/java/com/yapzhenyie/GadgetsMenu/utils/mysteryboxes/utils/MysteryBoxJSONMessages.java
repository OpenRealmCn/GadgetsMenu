package com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils;

import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.StringUtils;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderUtil;
import java.util.List;
import org.bukkit.entity.Player;

public enum MysteryBoxJSONMessages {
   FOUND_ONE_STAR_BOX(
      1,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.One-Star.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.One-Star.Lore")
   ),
   FOUND_TWO_STAR_BOX(
      2,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Two-Star.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Two-Star.Lore")
   ),
   FOUND_THREE_STAR_BOX(
      3,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Three-Star.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Three-Star.Lore")
   ),
   FOUND_FOUR_STAR_BOX(
      4,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Four-Star.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Four-Star.Lore")
   ),
   FOUND_FIVE_STAR_BOX(
      5,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Five-Star.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Mystery-Box.Five-Star.Lore")
   ),
   FOUND_COMMON_LOOT(
      Rarity.COMMON,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Loot.Common.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Loot.Common.Lore")
   ),
   FOUND_RARE_LOOT(
      Rarity.RARE,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Loot.Rare.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Loot.Rare.Lore")
   ),
   FOUND_EPIC_LOOT(
      Rarity.EPIC,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Loot.Epic.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Loot.Epic.Lore")
   ),
   FOUND_LEGENDARY_LOOT(
      Rarity.LEGENDARY,
      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.JSON-Messages.Found-Loot.Legendary.Name"),
      FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.JSON-Messages.Found-Loot.Legendary.Lore")
   );

   private Rarity rarity;
   private int quality;
   private String displayName;
   private List<String> lore;
   private List<String> message;

   MysteryBoxJSONMessages(Rarity rarity, String displayName, List<String> lore) {
      this.rarity = rarity;
      this.quality = 0;
      this.displayName = displayName;
      this.lore = lore;
      this.message = StringUtils.combineLore(this.displayName, this.lore);
   }

   MysteryBoxJSONMessages(int quality, String displayName, List<String> lore) {
      this.rarity = null;
      this.quality = quality;
      this.displayName = displayName;
      this.lore = lore;
      this.message = StringUtils.combineLore(this.displayName, this.lore);
   }

   public Rarity getRarity() {
      return this.rarity;
   }

   public int getQuality() {
      return this.quality;
   }

   public String getDisplayName() {
      return ChatUtil.format(this.displayName);
   }

   public List<String> getLore() {
      return this.lore;
   }

   public List<String> getMessage(Player player) {
      return PlaceholderUtil.setPlaceholders(player, ChatUtil.format(this.message));
   }

   public static MysteryBoxJSONMessages valueOf(Rarity rarity) throws NullPointerException {
      for (MysteryBoxJSONMessages type : values()) {
         if (type.getRarity() != null && type.getRarity() == rarity) {
            return type;
         }
      }

      return null;
   }

   public static MysteryBoxJSONMessages valueOfBoxFound(int quality) throws NullPointerException {
      for (MysteryBoxJSONMessages type : values()) {
         if (type.getQuality() != 0 && type.getQuality() == quality) {
            return type;
         }
      }

      return null;
   }
}
