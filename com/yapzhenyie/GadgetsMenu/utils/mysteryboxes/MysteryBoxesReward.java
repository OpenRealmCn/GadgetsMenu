package com.yapzhenyie.GadgetsMenu.utils.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.PlayerUtils;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils.MysteryBoxJSONMessages;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class MysteryBoxesReward {
   private static long repeatTime = 0L;
   private static FileManager mysteryBoxes = FileManager.getMysteryBoxesFile();
   private static int oneStar = mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance.One-Star");
   private static int twoStar = mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance.Two-Star");
   private static int threeStar = mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance.Three-Star");
   private static int fourStar = mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance.Four-Star");
   private static int fiveStar = mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance.Five-Star");
   private static final String oneStarMessage = mysteryBoxes.getString("Mystery-Boxes.Mystery-Boxes-Reward.Message.One-Star");
   private static final String twoStarMessage = mysteryBoxes.getString("Mystery-Boxes.Mystery-Boxes-Reward.Message.Two-Star");
   private static final String threeStarMessage = mysteryBoxes.getString("Mystery-Boxes.Mystery-Boxes-Reward.Message.Three-Star");
   private static final String fourStarMessage = mysteryBoxes.getString("Mystery-Boxes.Mystery-Boxes-Reward.Message.Four-Star");
   private static final String fiveStarMessage = mysteryBoxes.getString("Mystery-Boxes.Mystery-Boxes-Reward.Message.Five-Star");

   public static void giveRewardIfHaveChance(Player player) {
      int random = GadgetsMenu.random().nextInt(100);
      if (random <= mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance-To-Get-Mystery-Box")
         || mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Chance-To-Get-Mystery-Box") > 100) {
         int randomQuality = GadgetsMenu.random().nextInt(oneStar + twoStar + threeStar + fourStar + fiveStar);
         if (randomQuality <= oneStar) {
            GadgetsMenu.getPlayerManager(player).giveMysteryBoxes(MysteryBoxType.NORMAL_MYSTERY_BOX_1, System.currentTimeMillis() + 604800000L, true, null, 1);
            MysteryBoxJSONMessages json = MysteryBoxJSONMessages.FOUND_ONE_STAR_BOX;
            GadgetsMenu.getNMSManager().newJSONMessage(ChatUtil.format(oneStarMessage)).showText(json.getMessage(player)).send(player);
            broadcast(player, 1, "One-Star");
         } else if (randomQuality > oneStar && randomQuality <= oneStar + twoStar) {
            GadgetsMenu.getPlayerManager(player).giveMysteryBoxes(MysteryBoxType.NORMAL_MYSTERY_BOX_2, System.currentTimeMillis() + 604800000L, true, null, 1);
            MysteryBoxJSONMessages json = MysteryBoxJSONMessages.FOUND_TWO_STAR_BOX;
            GadgetsMenu.getNMSManager().newJSONMessage(ChatUtil.format(twoStarMessage)).showText(json.getMessage(player)).send(player);
            broadcast(player, 2, "Two-Star");
         } else if (randomQuality > oneStar + twoStar && randomQuality <= oneStar + twoStar + threeStar) {
            GadgetsMenu.getPlayerManager(player).giveMysteryBoxes(MysteryBoxType.NORMAL_MYSTERY_BOX_3, System.currentTimeMillis() + 604800000L, true, null, 1);
            MysteryBoxJSONMessages json = MysteryBoxJSONMessages.FOUND_THREE_STAR_BOX;
            GadgetsMenu.getNMSManager().newJSONMessage(ChatUtil.format(threeStarMessage)).showText(json.getMessage(player)).send(player);
            broadcast(player, 3, "Three-Star");
         } else if (randomQuality > oneStar + twoStar + threeStar && randomQuality <= oneStar + twoStar + threeStar + fourStar) {
            GadgetsMenu.getPlayerManager(player).giveMysteryBoxes(MysteryBoxType.NORMAL_MYSTERY_BOX_4, System.currentTimeMillis() + 604800000L, true, null, 1);
            MysteryBoxJSONMessages json = MysteryBoxJSONMessages.FOUND_FOUR_STAR_BOX;
            GadgetsMenu.getNMSManager().newJSONMessage(ChatUtil.format(fourStarMessage)).showText(json.getMessage(player)).send(player);
            broadcast(player, 4, "Four-Star");
         } else if (randomQuality > oneStar + twoStar + threeStar + fourStar && randomQuality <= oneStar + twoStar + threeStar + fourStar + fiveStar) {
            GadgetsMenu.getPlayerManager(player).giveMysteryBoxes(MysteryBoxType.NORMAL_MYSTERY_BOX_5, System.currentTimeMillis() + 604800000L, true, null, 1);
            MysteryBoxJSONMessages json = MysteryBoxJSONMessages.FOUND_FIVE_STAR_BOX;
            GadgetsMenu.getNMSManager().newJSONMessage(ChatUtil.format(fiveStarMessage)).showText(json.getMessage(player)).send(player);
            broadcast(player, 5, "Five-Star");
         }
      }
   }

   public static long getRewardTimePeriod() {
      if (repeatTime == 0L) {
         repeatTime = mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Play-Time.Hours") * 60 * 60
            + mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Play-Time.Minutes") * 60
            + mysteryBoxes.getInt("Mystery-Boxes.Mystery-Boxes-Reward.Play-Time.Seconds");
      }

      return repeatTime;
   }

   private static void broadcast(Player player, int quality, String path) {
      if (mysteryBoxes.getBoolean("Mystery-Boxes.Broadcast.Found-Mystery-Box." + path + ".Enabled")
         && GadgetsMenu.getGadgetsMenuData().isMysteryBoxesRewardEnabled()
         && !PlayerUtils.isVanished(player)) {
         for (Player players : Bukkit.getOnlinePlayers()) {
            if (players.isOnline() && WorldUtils.isWorldEnabled(players.getWorld()) && players != player && players.canSee(player)) {
               MysteryBoxJSONMessages json = MysteryBoxJSONMessages.valueOfBoxFound(quality);
               GadgetsMenu.getNMSManager()
                  .newJSONMessage(
                     ChatUtil.format(
                        PlaceholderUtil.setPlaceholders(
                           player,
                           mysteryBoxes.getString("Mystery-Boxes.Broadcast.Found-Mystery-Box." + path + ".Message")
                              .replace("{PLAYER}", player.getDisplayName())
                        )
                     )
                  )
                  .showText(json.getMessage(player))
                  .send(players);
            }
         }
      }
   }
}
