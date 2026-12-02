package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandAdmin extends SubCommand {
   public CommandAdmin() {
      super("/gmenu admin", "Manage GadgetsMenu settings.", null, "gadgetsmenu.commands.admin", new String[]{"admin", "administrator"}, false);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length > 1) {
         CommandManager.printMessage(sender, this);
      } else {
         sender.sendMessage(ChatUtil.format("&cUpgrating!"));
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      this.notAllowed(sender);
   }
}
