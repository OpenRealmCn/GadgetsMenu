package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandHelp extends SubCommand {
   public CommandHelp() {
      super("/gmenu help [page]", "Prints GadgetsMenu help message.", null, "gadgetsmenu.commands.help", new String[]{"help", "h"}, true);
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
      int page = 1;
      if (args.length == 2) {
         try {
            page = Integer.parseInt(args[1]);
         } catch (NumberFormatException ex) {
            MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
            return;
         }
      } else if (args.length > 2) {
         CommandManager.printMessage(sender, this);
         return;
      }

      CommandManager.printHelpMessage(sender, page);
   }
}
