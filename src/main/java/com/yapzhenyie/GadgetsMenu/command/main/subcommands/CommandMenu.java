package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.MainMenuType;
import com.yapzhenyie.GadgetsMenu.menu.menus.MainMenu;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandMenu extends SubCommand {
   public CommandMenu() {
      super("/gmenu menu <cosmetic> [page]", "Bring up specified menu.", null, null, new String[]{"menu", "gui"}, false);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length != 2 && args.length != 3) {
         CommandManager.printMessage(sender, this);
      } else if (!GadgetsMenu.getPlayerManager(sender).getCosmeticUsageStatus()) {
         MessageType.COSMETIC_USAGE_IS_DISABLED.send(sender);
      } else {
         String menu = "main";
         if (args.length >= 2) {
            for (MainMenuType type : MainMenuType.enabled()) {
               if (type.getName().replace(" ", "_").equalsIgnoreCase(args[1])) {
                  menu = type.getName().replace(" ", "_");
               }
            }

            if (menu.equalsIgnoreCase("main") && !args[1].equalsIgnoreCase("main")) {
               CommandManager.printMessage(sender, this);
               StringBuilder types = new StringBuilder();
               types.append("Main&f, &c&l");

               for (int i = 0; i < MainMenuType.enabled().size(); i++) {
                  types.append(MainMenuType.enabled().get(i).toString().replace(" ", "_") + (i != MainMenuType.enabled().size() - 1 ? "&f, &c&l" : ""));
               }

               sender.sendMessage(ChatUtil.format("&bAvailable Menus&e: &c&l" + types.toString()));
               return;
            }
         }

         int page = 1;
         if (args.length == 3) {
            try {
               page = Integer.parseInt(args[2]);
            } catch (NumberFormatException ex) {
               MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
               return;
            }
         }

         if (menu.equalsIgnoreCase("main")) {
            MainMenu.openMainMenu(sender);
         } else {
            if (!Category.valueOf(menu.toUpperCase()).isEnabled()) {
               CommandManager.printMessage(sender, this);
               StringBuilder types = new StringBuilder();

               for (int i = 0; i < MainMenuType.enabled().size(); i++) {
                  types.append(MainMenuType.enabled().get(i).toString().replace(" ", "_") + (i != MainMenuType.enabled().size() - 1 ? "&f, &c" : ""));
               }

               sender.sendMessage(ChatUtil.format("&bAvailable Menus&e: &c" + types.toString()));
               return;
            }

            Category.valueOf(menu.toUpperCase()).openMenu(sender, page);
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      this.notAllowed(sender);
   }
}
