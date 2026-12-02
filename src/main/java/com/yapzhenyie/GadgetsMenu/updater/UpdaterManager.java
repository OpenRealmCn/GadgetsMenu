package com.yapzhenyie.GadgetsMenu.updater;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

public class UpdaterManager {
   private static String message = UpdaterChecker.UpdateResult.NO_UPDATE.getMessage();
   private static boolean downloaded = false;

   public static UpdaterChecker checkUpdate(final CommandSender sender, boolean shouldRepeat) {
      if (sender instanceof Player) {
         MessageType.CHECKING_FOR_UPDATE.send(sender);
      } else if (sender instanceof ConsoleCommandSender) {
         LoggerManager.consoleMessage(ChatUtil.format(MessageType.CHECKING_FOR_UPDATE.getDefaultMessage().replace("{PREFIX}", "")));
      }

      UpdaterChecker updater = new UpdaterChecker();
      UpdaterChecker.UpdateResult result = updater.getResult();
      GadgetsMenu.updaterChecker = updater;
      switch (result) {
         case FAIL_SPIGOT:
         default:
            message = sender instanceof Player ? updater.getResult().getMessage() : updater.getResult().getConsoleMessage();
            break;
         case NO_UPDATE:
            message = sender instanceof Player ? updater.getResult().getMessage() : updater.getResult().getConsoleMessage();
            break;
         case UPDATE_AVAILABLE:
            message = updater.getResult()
               .getMessage()
               .replace("{CURRENT_VERSION}", GadgetsMenu.getInstance().getDescription().getVersion())
               .replace("{NEW_VERSION}", updater.getNewVersion());
            break;
         case WRONG_VERSION_FORMAT:
            message = sender instanceof Player ? updater.getResult().getMessage() : updater.getResult().getConsoleMessage();
      }

      if (shouldRepeat && sender instanceof ConsoleCommandSender && GadgetsMenu.getInstance() != null) {
         GadgetsMenu.getInstance().getServer().getScheduler().runTaskLaterAsynchronously(GadgetsMenu.getInstance(), new Runnable() {
            @Override
            public void run() {
               UpdaterManager.checkUpdate(sender, true);
            }
         }, 1728000L);
      }

      if (sender instanceof Player) {
         sender.sendMessage(GadgetsMenu.getGadgetsMenuData().getPrefix() + message);
      } else if (sender instanceof ConsoleCommandSender) {
         LoggerManager.consoleMessage(message);
      }

      return updater;
   }

   public static String getMessage() {
      return message;
   }

   public static boolean isDownloadedUpdate() {
      return downloaded;
   }
}
