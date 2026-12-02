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

public class CommandAddMysteryDust extends SubCommand {
   public CommandAddMysteryDust() {
      super(
         "/mysterydust add <all|player> <amount>",
         "Add mystery dust to a player.",
         "Add mystery dust to a player.\n\n&7End with the command 'msg=false', won't send\n&7message to the player when they receive\n&7mystery dust.",
         "gadgetsmenu.mysterydust.add",
         new String[]{"add", "give"},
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
         if (args[1].equalsIgnoreCase("all")) {
            target = null;
         }

         if (target == null && !args[1].equalsIgnoreCase("all")) {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> this.offlinePlayerCommand(sender, args));
         } else {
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

            if (target == null) {
               int size = 0;

               for (Player players : Bukkit.getOnlinePlayers()) {
                  if (players.isOnline()) {
                     GadgetsMenu.getPlayerManager(players).addMysteryDust(mysteryDust);
                     if (args.length == 4) {
                        if (!args[3].equalsIgnoreCase("msg=false")) {
                           players.sendMessage(
                              MessageType.PLAYER_RECEIVED_MYSTERY_DUST
                                 .setPlaceholders(players)
                                 .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                                 .replace("{PLAYER}", sender.getName())
                           );
                        }
                     } else {
                        players.sendMessage(
                           MessageType.PLAYER_RECEIVED_MYSTERY_DUST
                              .setPlaceholders(players)
                              .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                              .replace("{PLAYER}", sender.getName())
                        );
                     }

                     size++;
                  }
               }

               sender.sendMessage(
                  MessageType.PLAYER_ADDED_MYSTERY_DUST_TO_ONLINE_PLAYERS
                     .setPlaceholders(sender)
                     .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                     .replace("{ONLINE}", String.valueOf(size))
               );
            } else {
               GadgetsMenu.getPlayerManager(target).addMysteryDust(mysteryDust);
               if (args.length == 4) {
                  if (!args[3].equalsIgnoreCase("msg=false")) {
                     target.sendMessage(
                        MessageType.PLAYER_RECEIVED_MYSTERY_DUST
                           .setPlaceholders(target)
                           .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                           .replace("{PLAYER}", sender.getName())
                     );
                  }
               } else {
                  target.sendMessage(
                     MessageType.PLAYER_RECEIVED_MYSTERY_DUST
                        .setPlaceholders(target)
                        .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                        .replace("{PLAYER}", sender.getName())
                  );
               }

               sender.sendMessage(
                  MessageType.PLAYER_ADDED_MYSTERY_DUST
                     .setPlaceholders(sender)
                     .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                     .replace("{PLAYER}", target.getName())
               );
            }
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
      } else {
         oPlayerManager.addMysteryDust(mysteryDust);
         sender.sendMessage(
            MessageType.PLAYER_ADDED_MYSTERY_DUST
               .setPlaceholders(sender)
               .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
               .replace("{PLAYER}", oPlayerManager.getName())
         );
         return true;
      }
   }
}
