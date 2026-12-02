package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandMenuItem extends SubCommand {
   public CommandMenuItem() {
      super(
         "/gmenu menuitem [player]",
         "Give a player menu selector.",
         null,
         "gadgetsmenu.commands.menuitem",
         new String[]{"menuitem", "menuselector", "mi"},
         true
      );
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length > 2) {
         CommandManager.printMessage(sender, this);
      } else {
         Player itemReceiver = sender;
         if (args.length == 2) {
            itemReceiver = sender.getServer().getPlayer(args[1]);
            if (itemReceiver == null || !itemReceiver.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }
         }

         if (!WorldUtils.isWorldEnabled(itemReceiver.getWorld())) {
            sender.sendMessage(MessageType.NO_PERMISSION_FOR_MENU_ITEM_IN_THAT_WORLD.setPlaceholders(sender).replace("{PLAYER}", itemReceiver.getName()));
         } else if (!itemReceiver.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())) {
            sender.sendMessage(MessageType.NO_PERMISSION_FOR_MENU_ITEM.setPlaceholders(sender).replace("{PLAYER}", itemReceiver.getName()));
         } else {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(itemReceiver);
            if (pManager == null) {
               MessageType.ERROR.send(sender);
            } else {
               pManager.giveMenuSelector();
               sender.sendMessage(MessageType.GIVE_MENU_ITEM.setPlaceholders(sender).replace("{PLAYER}", itemReceiver.getName()));
               MessageType.PLAYER_RECEIVE_MENU_ITEM.send(itemReceiver);
            }
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length != 2) {
         CommandManager.printMessage(sender, this);
      } else {
         Player itemReceiver = sender.getServer().getPlayer(args[1]);
         if (itemReceiver == null || !itemReceiver.isOnline()) {
            MessageType.PLAYER_NOT_FOUND.send(sender);
         } else if (!WorldUtils.isWorldEnabled(itemReceiver.getWorld())) {
            sender.sendMessage(MessageType.NO_PERMISSION_FOR_MENU_ITEM_IN_THAT_WORLD.setPlaceholders(sender).replace("{PLAYER}", itemReceiver.getName()));
         } else if (!itemReceiver.hasPermission(EnumPermission.MENU_SELECTOR.getPermission())) {
            sender.sendMessage(MessageType.NO_PERMISSION_FOR_MENU_ITEM.setPlaceholders(sender).replace("{PLAYER}", itemReceiver.getName()));
         } else {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(itemReceiver);
            if (pManager == null) {
               MessageType.ERROR.send(sender);
            } else {
               pManager.giveMenuSelector();
               sender.sendMessage(MessageType.GIVE_MENU_ITEM.setPlaceholders(sender).replace("{PLAYER}", itemReceiver.getName()));
               MessageType.PLAYER_RECEIVE_MENU_ITEM.send(itemReceiver);
            }
         }
      }
   }
}
