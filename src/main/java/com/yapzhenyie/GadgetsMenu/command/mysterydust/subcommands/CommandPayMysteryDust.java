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

public class CommandPayMysteryDust extends SubCommand {
   public CommandPayMysteryDust() {
      super(
         "/mysterydust pay <player> <amount>",
         "Transfer mystery dust to a player.",
         "Transfer mystery dust to a player.\n\n&7End with the command 'msg=false', won't send\n&7message to the player when they receive\n&7mystery dust.",
         "gadgetsmenu.mysterydust.pay",
         new String[]{"pay", "transfer"},
         false
      );
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length != 3 && args.length != 4) {
         CommandManager.printMessage(sender, this);
      } else {
         int selfMysteryDust = GadgetsMenu.getPlayerManager(sender).getMysteryDust();
         if (selfMysteryDust <= 0) {
            sender.sendMessage(MessageType.PLAYER_NOT_ENOUGH_MYSTERY_DUST.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(selfMysteryDust)));
         } else {
            Player target = sender.getServer().getPlayer(args[1]);
            if (target == null) {
               Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> this.offlinePlayerCommand(sender, args));
            } else {
               if (!target.isOnline()) {
                  MessageType.PLAYER_NOT_FOUND.send(sender);
                  return;
               }

               if (target == sender) {
                  MessageType.PAY_MYSTERY_DUST_TO_SELF.send(sender);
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

               if (mysteryDust > selfMysteryDust) {
                  sender.sendMessage(
                     MessageType.PLAYER_NOT_ENOUGH_MYSTERY_DUST.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(selfMysteryDust))
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(sender).removeMysteryDust(mysteryDust);
               GadgetsMenu.getPlayerManager(target).addMysteryDust(mysteryDust);
               sender.sendMessage(
                  MessageType.PLAYER_SENT_MYSTERY_DUST
                     .setPlaceholders(sender)
                     .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                     .replace("{PLAYER}", target.getName())
               );
               sender.sendMessage(MessageType.REMOVED_MYSTERY_DUST_FROM_PLAYER.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(mysteryDust)));
               if (args.length == 4 && args[3].equalsIgnoreCase("msg=false")) {
                  return;
               }

               target.sendMessage(
                  MessageType.PLAYER_RECEIVED_MYSTERY_DUST
                     .setPlaceholders(target)
                     .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                     .replace("{PLAYER}", sender.getName())
               );
            }
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      this.notAllowed(sender);
   }

   private void offlinePlayerCommand(Player sender, String[] args) {
      OfflinePlayer oPlayer = Bukkit.getOfflinePlayer(args[1]);
      if (!GadgetsMenu.getDatabaseManager().getDatabaseUtils().isExist(oPlayer)) {
         MessageType.PLAYER_NOT_FOUND.send(sender);
      } else {
         PlayerManager senderManager = GadgetsMenu.getPlayerManager(sender);
         if (senderManager != null) {
            int selfMysteryDust = senderManager.getMysteryDust();
            if (selfMysteryDust <= 0) {
               sender.sendMessage(MessageType.PLAYER_NOT_ENOUGH_MYSTERY_DUST.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(selfMysteryDust)));
            } else {
               int mysteryDust;
               try {
                  mysteryDust = Integer.parseInt(args[2]);
               } catch (NumberFormatException e) {
                  MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
                  return;
               }

               if (mysteryDust <= 0) {
                  MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
               } else if (mysteryDust > selfMysteryDust) {
                  sender.sendMessage(
                     MessageType.PLAYER_NOT_ENOUGH_MYSTERY_DUST.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(selfMysteryDust))
                  );
               } else if (sender.getUniqueId().equals(oPlayer.getUniqueId())) {
                  MessageType.PAY_MYSTERY_DUST_TO_SELF.send(sender);
               } else {
                  int amount = mysteryDust;
                  Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> this.payMysteryDust(sender, oPlayer, amount, args));
               }
            }
         }
      }
   }

   private void payMysteryDust(Player sender, OfflinePlayer oPlayer, int mysteryDust, String[] args) {
      if (sender.isOnline()) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(sender);
         if (pManager != null) {
            int selfMysteryDust = pManager.getMysteryDust();
            if (selfMysteryDust < mysteryDust) {
               sender.sendMessage(MessageType.PLAYER_NOT_ENOUGH_MYSTERY_DUST.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(selfMysteryDust)));
            } else if (pManager.removeMysteryDust(mysteryDust)) {
               String targetName = oPlayer.getName() == null ? args[1] : oPlayer.getName();
               sender.sendMessage(
                  MessageType.PLAYER_SENT_MYSTERY_DUST
                     .setPlaceholders(sender)
                     .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                     .replace("{PLAYER}", targetName)
               );
               sender.sendMessage(MessageType.REMOVED_MYSTERY_DUST_FROM_PLAYER.setPlaceholders(sender).replace("{MYSTERY_DUST}", String.valueOf(mysteryDust)));
               Player target = Bukkit.getPlayer(oPlayer.getUniqueId());
               PlayerManager targetManager = target == null ? null : GadgetsMenu.getPlayerManager(target);
               if (targetManager != null) {
                  targetManager.addMysteryDust(mysteryDust);
                  if (args.length != 4 || !args[3].equalsIgnoreCase("msg=false")) {
                     target.sendMessage(
                        MessageType.PLAYER_RECEIVED_MYSTERY_DUST
                           .setPlaceholders(target)
                           .replace("{MYSTERY_DUST}", String.valueOf(mysteryDust))
                           .replace("{PLAYER}", sender.getName())
                     );
                  }
               } else {
                  Bukkit.getScheduler()
                     .runTaskAsynchronously(GadgetsMenu.getInstance(), () -> new OfflinePlayerManager(oPlayer.getUniqueId()).addMysteryDust(mysteryDust));
               }
            }
         }
      }
   }
}
