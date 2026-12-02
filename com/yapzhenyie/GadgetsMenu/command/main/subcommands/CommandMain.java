package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.menu.menus.MainMenu;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandMain extends SubCommand {
   public CommandMain() {
      super("/gmenu main", "Bring up Main Menu.", null, null, new String[]{"main"}, false);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length > 1) {
         CommandManager.printMessage(sender, this);
      } else if (!GadgetsMenu.getPlayerManager(sender).getCosmeticUsageStatus()) {
         MessageType.COSMETIC_USAGE_IS_DISABLED.send(sender);
      } else {
         MainMenu.openMainMenu(sender);
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      this.notAllowed(sender);
   }
}
