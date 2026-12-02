package com.yapzhenyie.GadgetsMenu.command.mysterydust.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.mysterydust.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.mysterydust.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandRemoveMysteryDust extends SubCommand {
   public CommandRemoveMysteryDust() {
      super(
         "/mysterydust remove <player> <amount>",
         "Remove mystery dust from a player.",
         "Remove mystery dust from a player.\n\n&7End with the command 'msg=false', won't send\n&7message to the player when their mystery dust\n&7has been removed.",
         "gadgetsmenu.mysterydust.remove",
         new String[]{"remove"},
         true
      );
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      this.onCommand(sender, args);
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      this.onCommand(sender, args);
   }

   private void onCommand(CommandSender sender, String[] args) {
      if (args.length != 3 && args.length != 4) {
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

            try {
               Integer.parseInt(args[2]);
            } catch (NumberFormatException e) {
               MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
               return;
            }

            int mysteryDust = Integer.parseInt(args[2]);
            if (mysteryDust <= 0) {
               MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
               return;
            }

            PlayerManager targetPlayer = GadgetsMenu.getPlayerManager(target);
            if (targetPlayer.getMysteryDust() - mysteryDust < 0) {
               sender.sendMessage(
                  MessageType.PLAYER_ONLY_HAVE_MYSTERY_DUST
                     .setPlaceholders(sender)
                     .replace("{PLAYER}", target.getName())
                     .replace("{MYSTERY_DUST}", String.valueOf(targetPlayer.getMysteryDust()))
               );
               return;
            }

            targetPlayer.removeMysteryDust(mysteryDust);
            sender.sendMessage(
               MessageType.PLAYER_REMOVED_MYSTERY_DUST
                  .setPlaceholders(sender)
                  .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                  .replace("{PLAYER}", target.getName())
            );
            if (args.length == 4 && args[4].equalsIgnoreCase("msg=false")) {
               return;
            }

            target.sendMessage(MessageType.REMOVED_MYSTERY_DUST_FROM_PLAYER.setPlaceholders(target).replace("{MYSTERY_DUST}", String.valueOf(mysteryDust)));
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

      try {
         Integer.parseInt(args[2]);
      } catch (NumberFormatException e) {
         MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
         return false;
      }

      int mysteryDust = Integer.parseInt(args[2]);
      if (mysteryDust <= 0) {
         MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
         return false;
      } else if (oPlayerManager.getMysteryDust() - mysteryDust < 0) {
         sender.sendMessage(
            MessageType.PLAYER_ONLY_HAVE_MYSTERY_DUST
               .setPlaceholders(sender)
               .replace("{PLAYER}", oPlayerManager.getName())
               .replace("{MYSTERY_DUST}", String.valueOf(oPlayerManager.getMysteryDust()))
         );
         return false;
      } else {
         oPlayerManager.removeMysteryDust(mysteryDust);
         sender.sendMessage(
            MessageType.PLAYER_REMOVED_MYSTERY_DUST
               .setPlaceholders(sender)
               .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
               .replace("{PLAYER}", oPlayerManager.getName())
         );
         return true;
      }
   }
}
