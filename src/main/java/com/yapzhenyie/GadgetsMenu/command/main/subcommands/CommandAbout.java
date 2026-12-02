package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.updater.AutoUpdateManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandAbout extends SubCommand {
   public static boolean oldProtocolLib = false;

   public CommandAbout() {
      super("/gmenu about", "About the plugin.", null, "gadgetsmenu.commands.about", new String[]{"about", "info", "information", "version"}, true);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length > 1) {
         if (args[1].equalsIgnoreCase("-d")) {
            sender.sendMessage(ChatUtil.format("&7Database Storage: &b" + GadgetsMenu.getGadgetsMenuData().getDatabaseStorage().getName()));
            sender.sendMessage(
               ChatUtil.format(
                  "&7Mystery Dust Storage: &b"
                     + (
                        GadgetsMenu.getGadgetsMenuData().getEconomyStorage() == null
                           ? "&cError"
                           : GadgetsMenu.getGadgetsMenuData().getEconomyStorage().getStorageIdentifier()
                     )
               )
            );
            return;
         }

         if (args[1].equalsIgnoreCase("-update")) {
            Bukkit.getScheduler()
               .runTaskAsynchronously(
                  GadgetsMenu.getInstance(),
                  () -> {
                     if (GadgetsMenu.getUpdaterChecker().isOutdated()) {
                        sender.sendMessage(
                           ChatUtil.format(
                              GadgetsMenu.getGadgetsMenuData().getPrefix() + "&cThis version of GadgetsMenu is outdated! Downloading latest version..."
                           )
                        );
                        AutoUpdateManager.downloadPlugin();
                        sender.sendMessage(
                           ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getPrefix() + "&cplugin download completed! Shutting down the server.")
                        );
                        Bukkit.shutdown();
                     } else {
                        sender.sendMessage(
                           ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getPrefix() + "&9No update was found, you are running the latest version.")
                        );
                     }
                  }
               );
            return;
         }

         if (args[1].equalsIgnoreCase("-forceupdate")) {
            if (args.length == 2) {
               sender.sendMessage(ChatUtil.format("&cPlease do not leave the url empty."));
               return;
            }

            Bukkit.getScheduler()
               .runTaskAsynchronously(
                  GadgetsMenu.getInstance(),
                  () -> {
                     sender.sendMessage(
                        ChatUtil.format(
                           GadgetsMenu.getGadgetsMenuData().getPrefix() + "&cThis version of GadgetsMenu is outdated! Downloading latest version..."
                        )
                     );
                     AutoUpdateManager.downloadPlugin(args[2]);
                     sender.sendMessage(
                        ChatUtil.format(GadgetsMenu.getGadgetsMenuData().getPrefix() + "&cplugin download completed! Shutting down the server.")
                     );
                  }
               );
            return;
         }

         if (args[1].equalsIgnoreCase("-test")) {
         }
      }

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
         sender.sendMessage(ChatUtil.format("&e---------------&fAbout: GadgetsMenu&e---------------"));
         sender.sendMessage(ChatUtil.format("&7Plugin Name: &b" + GadgetsMenu.getInstance().getDescription().getName() + " &a[Free]"));
         sender.sendMessage(
            ChatUtil.format(
               "&7Plugin Version: &b"
                  + GadgetsMenu.getInstance().getDescription().getVersion()
                  + (
                     GadgetsMenu.getUpdaterChecker() == null
                        ? " &c(Out of date)"
                        : (GadgetsMenu.getUpdaterChecker().isOutdated() ? " &c(Out of date)" : " &a(Up to date)")
                  )
            )
         );
         sender.sendMessage(ChatUtil.format("&7Date Modified: &b27 Sep 2026"));
         sender.sendMessage(ChatUtil.format("&7Author: &bYap Zhen Yie"));
         sender.sendMessage(
            ChatUtil.format(
               "&7Morphs: "
                  + (
                     GadgetsMenu.getGadgetsMenuData().isLibsDisguiseEnabled()
                        ? "&bLib's Disguises"
                        : (
                           GadgetsMenu.getGadgetsMenuData().isIDisguiseEnabled()
                              ? "&bIDisguise &c(Unable to use morph ability)"
                              : "&cDisabled (http://bit.ly/GadgetsMenu-Morphs)"
                        )
                  )
            )
         );
         sender.sendMessage(ChatUtil.format("&7Website: &b" + GadgetsMenu.getInstance().getDescription().getWebsite()));
         sender.sendMessage(ChatUtil.format("&7Latest Version: &bhttp://bit.ly/GadgetsMenu"));
         sender.sendMessage(ChatUtil.format("&7Setup your config: &bhttp://bit.ly/GadgetsMenu-Configuration"));
      }
   }
}
