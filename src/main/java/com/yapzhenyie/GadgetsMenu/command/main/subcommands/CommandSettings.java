package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.utils.BooleanUtil;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandSettings extends SubCommand {
   private String[] settings = new String[]{"bypasscooldown", "selfmorphview"};

   public CommandSettings() {
      super("/gmenu settings <setting> <value>", "Modify personal settings.", null, "gadgetsmenu.commands.settings", new String[]{"settings", "setting"}, false);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length != 2 && args.length != 3) {
         CommandManager.printMessage(sender, this);
      } else {
         String setting = "bypasscooldown";
         if (args.length >= 2) {
            for (String set : this.settings) {
               if (set.equalsIgnoreCase(args[1])) {
                  setting = set;
               }
            }

            if (setting.equalsIgnoreCase("bypasscooldown") && !args[1].equalsIgnoreCase("bypasscooldown")) {
               CommandManager.printMessage(sender, this);
               StringBuilder types = new StringBuilder();

               for (int i = 0; i < this.settings.length; i++) {
                  types.append(this.settings[i].toString().replace(" ", "_") + (i != this.settings.length - 1 ? "&f, &c&l" : ""));
               }

               sender.sendMessage(ChatUtil.format("&bSettings&e: &c&l" + types.toString()));
               return;
            }
         }

         if (args.length == 2) {
            if (setting.equalsIgnoreCase("bypasscooldown")) {
               for (String s : EnumItem.SETTINGS_STATUS.getLore()) {
                  s = ChatUtil.format(s)
                     .replace("{SETTING}", MessageType.COOLDOWN_BYPASS.setPlaceholders(sender))
                     .replace(
                        "{STATUS}",
                        GadgetsMenu.getPlayerManager(sender).isBypassCooldown()
                           ? MessageType.ENABLED.setPlaceholders(sender)
                           : MessageType.DISABLED.setPlaceholders(sender)
                     );
                  sender.sendMessage(s);
               }
            } else if (setting.equalsIgnoreCase("selfmorphview")) {
               for (String s : EnumItem.SETTINGS_STATUS.getLore()) {
                  s = ChatUtil.format(s)
                     .replace("{SETTING}", MessageType.SELF_MORPH_VIEW.setPlaceholders(sender))
                     .replace(
                        "{STATUS}",
                        GadgetsMenu.getPlayerManager(sender).canSeeSelfMorph()
                           ? MessageType.ENABLED.setPlaceholders(sender)
                           : MessageType.DISABLED.setPlaceholders(sender)
                     );
                  sender.sendMessage(s);
               }
            }
         } else {
            boolean value = true;
            if (args.length == 3) {
               if (!BooleanUtil.isTrue(args[2]) && !BooleanUtil.isFalse(args[2])) {
                  MessageType.ONLY_BOOLEAN_VALUE_CAN_BE_ACCEPTED.send(sender);
                  return;
               }

               value = BooleanUtil.getBooleanValue(args[2]);
            }

            if (setting.equalsIgnoreCase("bypasscooldown")) {
               if (PermissionUtils.noPermission(sender, EnumPermission.BYPASS_COOLDOWN.getPermission(), true)) {
                  return;
               }

               GadgetsMenu.getPlayerManager(sender).setBypassCooldown(value);
            } else if (setting.equalsIgnoreCase("selfmorphview")) {
               GadgetsMenu.getPlayerManager(sender).setSeeSelfMorph(value);
            }
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      this.notAllowed(sender);
   }
}
