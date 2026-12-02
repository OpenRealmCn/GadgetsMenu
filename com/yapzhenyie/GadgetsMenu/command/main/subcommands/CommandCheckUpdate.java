package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.updater.UpdaterManager;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandCheckUpdate extends SubCommand {
   public CommandCheckUpdate() {
      super(
         "/gmenu checkupdate",
         "Check latest released version of the plugin.",
         null,
         "gadgetsmenu.commands.checkupdate",
         new String[]{"checkupdate", "cupdate", "cu"},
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
      if (args.length > 1) {
         CommandManager.printMessage(sender, this);
      } else {
         Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> UpdaterManager.checkUpdate(sender, false));
      }
   }
}
