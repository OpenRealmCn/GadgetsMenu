package com.yapzhenyie.GadgetsMenu.command.mysterydust.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.mysterydust.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.mysterydust.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandCheckMysteryDust extends SubCommand {
   public CommandCheckMysteryDust() {
      super("/mysterydust check [player]", "Check current mystery dust of a player.", null, "gadgetsmenu.mysterydust.check", new String[]{"check"}, true);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length == 2) {
         Player target = sender.getServer().getPlayer(args[1]);
         if (target == null) {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> this.offlinePlayerCommand(sender, args));
         } else {
            if (!target.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            sender.sendMessage(
               MessageType.PLAYER_CHECK_MYSTERY_DUST
                  .setPlaceholders(sender)
                  .replace("{PLAYER}", target.getName())
                  .replace("{MYSTERY_DUST}", String.valueOf(GadgetsMenu.getPlayerManager(target).getMysteryDust()))
            );
         }
      } else {
         sender.sendMessage(
            MessageType.PLAYER_CHECK_MYSTERY_DUST
               .setPlaceholders(sender)
               .replace("{PLAYER}", sender.getName())
               .replace("{MYSTERY_DUST}", String.valueOf(GadgetsMenu.getPlayerManager(sender).getMysteryDust()))
         );
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length != 2) {
         CommandManager.printMessage(sender, this);
      } else {
         Player target = sender.getServer().getPlayer(args[1]);
         if (target == null) {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> this.offlinePlayerCommand(sender, args));
         } else {
            if (!target.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            sender.sendMessage(
               MessageType.PLAYER_CHECK_MYSTERY_DUST
                  .setPlaceholders(sender)
                  .replace("{PLAYER}", sender.getServer().getPlayer(args[1]).getName())
                  .replace("{MYSTERY_DUST}", String.valueOf(GadgetsMenu.getPlayerManager(sender.getServer().getPlayer(args[1])).getMysteryDust()))
            );
         }
      }
   }

   private boolean offlinePlayerCommand(CommandSender sender, String[] args) {
      OfflinePlayerManager oPlayerManager = null;
      if (sender.getServer().getPlayer(args[1]) == null) {
         OfflinePlayer oPlayer = Bukkit.getOfflinePlayer(args[1]);
         if (!GadgetsMenu.getDatabaseManager().getDatabaseUtils().isExist(oPlayer)) {
            MessageType.PLAYER_NOT_FOUND.send(sender);
            return false;
         }

         oPlayerManager = new OfflinePlayerManager(oPlayer.getUniqueId());
      }

      sender.sendMessage(
         MessageType.PLAYER_CHECK_MYSTERY_DUST
            .setPlaceholders(sender)
            .replace("{PLAYER}", oPlayerManager.getName())
            .replace("{MYSTERY_DUST}", String.valueOf(oPlayerManager.getMysteryDust()))
      );
      return true;
   }
}
