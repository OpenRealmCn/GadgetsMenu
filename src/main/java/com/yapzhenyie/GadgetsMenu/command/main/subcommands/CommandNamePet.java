package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.parser.CommandParser;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandNamePet extends SubCommand {
   public CommandNamePet() {
      super("/gmenu namepet <name>", "Name your pet.", null, "gadgetsmenu.commands.namepet", new String[]{"renamepet", "namepet"}, true);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (!Category.PETS.isEnabled()) {
         MessageType.PETS_ARE_DISABLED.send(sender);
      } else {
         PlayerManager targetPManager = GadgetsMenu.getPlayerManager(sender);
         String name = "";

         for (int x = 1; x < args.length; x++) {
            String temp = args[x] + " ";
            name = name + temp;
         }

         if (name == "") {
            CommandManager.printMessage(sender, this);
         } else if (!this.onAttributeHandling(sender, args, targetPManager)) {
            Pattern p = Pattern.compile("[$+,:;=?@#|'<>.^*()%!]");
            Matcher m = p.matcher(name);
            if (m.find()) {
               MessageType.DOES_NOT_SUPPORT_SPECIAL_CHARACTERS.send(sender);
            } else {
               if (name.endsWith(" ")) {
                  name = ChatUtil.format(name.substring(0, name.length() - 1));
               }

               int maxLength = GadgetsMenu.getGadgetsMenuData().getMaximumPetNameCharacters();
               if (name.length() > maxLength) {
                  sender.sendMessage(MessageType.CHARACTERS_TOO_LONG.setPlaceholders(sender).replace("{CHARACTERS}", String.valueOf(maxLength)));
               } else {
                  GadgetsMenu.getPlayerManager(sender).setPetName(name);
                  sender.sendMessage(ChatUtil.format(MessageType.RENAME_PET.setPlaceholders(sender).replace("{NAME}", name)));
               }
            }
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length < 3) {
         CommandManager.printMessage(sender, "/gmenu namepet [player] <name>", "Name player's pet.", null);
      } else {
         Player targetPlayer = sender.getServer().getPlayer(args[1]);
         if (targetPlayer == null) {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> this.offlinePlayerCommand(sender, args));
         } else {
            if (!targetPlayer.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }

            PlayerManager targetPManager = GadgetsMenu.getPlayerManager(targetPlayer);
            String name = "";

            for (int x = 2; x < args.length; x++) {
               String temp = args[x] + " ";
               name = name + temp;
            }

            if (name == "") {
               CommandManager.printMessage(sender, "/gmenu namepet [player] <name>", "Name player's pet.", null);
               return;
            }

            if (this.onAttributeHandling(sender, args, targetPManager)) {
               return;
            }

            Pattern p = Pattern.compile("[$+,:;=?@#|'<>.^*()%!]");
            Matcher m = p.matcher(name);
            if (m.find()) {
               MessageType.DOES_NOT_SUPPORT_SPECIAL_CHARACTERS.send(sender);
               return;
            }

            if (name.endsWith(" ")) {
               name = ChatUtil.format(name.substring(0, name.length() - 1));
            }

            int maxLength = GadgetsMenu.getGadgetsMenuData().getMaximumPetNameCharacters();
            if (name.length() > maxLength) {
               sender.sendMessage(MessageType.CHARACTERS_TOO_LONG.setPlaceholders(sender).replace("{CHARACTERS}", String.valueOf(maxLength)));
               return;
            }

            targetPManager.setPetName(name);
            sender.sendMessage(
               ChatUtil.format(MessageType.RENAME_PET_FOR_PLAYER.setPlaceholders(sender).replace("{NAME}", name).replace("{PLAYER}", targetPlayer.getName()))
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

      String name = "";

      for (int x = 2; x < args.length; x++) {
         String temp = args[x] + " ";
         name = name + temp;
      }

      if (name == "") {
         CommandManager.printMessage(sender, "/gmenu namepet [player] <name>", "Name player's pet.", null);
         return false;
      }

      if (this.onAttributeHandling(sender, args, oPlayerManager)) {
         return true;
      }

      Pattern p = Pattern.compile("[$+,:;=?@#|'<>.^*()%!]");
      Matcher m = p.matcher(name);
      if (m.find()) {
         MessageType.DOES_NOT_SUPPORT_SPECIAL_CHARACTERS.send(sender);
         return false;
      }

      if (name.endsWith(" ")) {
         name = ChatUtil.format(name.substring(0, name.length() - 1));
      }

      int maxLength = GadgetsMenu.getGadgetsMenuData().getMaximumPetNameCharacters();
      if (name.length() > maxLength) {
         sender.sendMessage(MessageType.CHARACTERS_TOO_LONG.setPlaceholders(sender).replace("{CHARACTERS}", String.valueOf(maxLength)));
         return false;
      } else {
         oPlayerManager.setPetName(name);
         sender.sendMessage(
            ChatUtil.format(MessageType.RENAME_PET_FOR_PLAYER.setPlaceholders(sender).replace("{NAME}", name).replace("{PLAYER}", oPlayerManager.getName()))
         );
         return true;
      }
   }

   private boolean onAttributeHandling(CommandSender sender, String[] args, OfflinePlayerManager oPlayerManager) {
      CommandParser cmdParser = new CommandParser(sender, args);
      Map<String, String> attributes = cmdParser.getAttributes();
      if (attributes.containsKey("reset")) {
         if (sender instanceof Player
            && PermissionUtils.noPermission(
               (Player)sender,
               EnumPermission.COMMAND_ATTRIBUTE.combinePermission(EnumPermission.RENAME_PET.getPermission()),
               EnumPermission.ALL_COMMANDS.getPermission(),
               true
            )) {
            return true;
         }

         oPlayerManager.resetPetName();
         if (sender != oPlayerManager.getPlayer()) {
            sender.sendMessage(ChatUtil.format(MessageType.RESET_PET_NAME_FOR_PLAYER.setPlaceholders(sender).replace("{PLAYER}", oPlayerManager.getName())));
         } else {
            MessageType.RESET_PET_NAME.send(sender);
         }

         return true;
      } else {
         return false;
      }
   }
}
