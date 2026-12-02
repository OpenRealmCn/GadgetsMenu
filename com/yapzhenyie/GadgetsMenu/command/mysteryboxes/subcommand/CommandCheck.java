package com.yapzhenyie.GadgetsMenu.command.mysteryboxes.subcommand;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.mysteryboxes.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.mysteryboxes.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandCheck extends SubCommand {
   public CommandCheck() {
      super(
         "/gmysteryboxes check [player]", "Check player's mystery boxes amount.", null, "gadgetsmenu.mysteryboxes.check", new String[]{"check", "lookup"}, true
      );
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length > 2) {
         CommandManager.printMessage(sender, this);
      } else if (args.length == 1) {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(sender);
         if (pManager == null) {
            MessageType.PLAYER_NOT_FOUND.send(sender);
         } else {
            sender.sendMessage(
               MessageType.PLAYER_CHECK_MYSTERY_BOXES
                  .setPlaceholders(sender)
                  .replace("{PLAYER}", sender.getName())
                  .replace("{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes()))
            );
         }
      } else {
         Player target = sender.getServer().getPlayer(args[1]);
         if (target == null) {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
               MessageType.COUNTING_MYSTERY_BOXES.send(sender);
               this.offlinePlayerCommand(sender, args);
            });
         } else {
            if (!target.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            PlayerManager pManager = GadgetsMenu.getPlayerManager(target);
            if (pManager == null) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            sender.sendMessage(
               MessageType.PLAYER_CHECK_MYSTERY_BOXES
                  .setPlaceholders(sender)
                  .replace("{PLAYER}", pManager.getPlayer().getName())
                  .replace("{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes()))
            );
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length != 2) {
         CommandManager.printMessage(sender, this);
      } else {
         Player target = sender.getServer().getPlayer(args[1]);
         if (target == null) {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> {
               MessageType.COUNTING_MYSTERY_BOXES.send(sender);
               this.offlinePlayerCommand(sender, args);
            });
         } else {
            if (!target.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            PlayerManager pManager = GadgetsMenu.getPlayerManager(target);
            if (pManager == null) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            sender.sendMessage(
               MessageType.PLAYER_CHECK_MYSTERY_BOXES
                  .setPlaceholders(sender)
                  .replace("{PLAYER}", pManager.getPlayer().getName())
                  .replace("{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes()))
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
         MessageType.PLAYER_CHECK_MYSTERY_BOXES
            .setPlaceholders(sender)
            .replace("{PLAYER}", oPlayerManager.getName())
            .replace("{MYSTERY_BOXES}", String.valueOf(oPlayerManager.getMysteryBoxes()))
      );
      return true;
   }
}
