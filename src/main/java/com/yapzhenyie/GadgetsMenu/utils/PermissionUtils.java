package com.yapzhenyie.GadgetsMenu.utils;

import java.util.List;
import java.util.Optional;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PermissionUtils {
   public static boolean containsPermission(Player player, List<String> permissions) {
      if (player.hasPermission(EnumPermission.ALL.getPermission())) {
         return true;
      }

      for (String perm : permissions) {
         if (player.hasPermission(perm)) {
            return true;
         }
      }

      return false;
   }

   public static boolean noPermission(Player player, String permission, boolean sendMessage) {
      if (player.hasPermission(EnumPermission.ALL.getPermission())) {
         return false;
      }

      if (!player.hasPermission(permission)) {
         if (sendMessage) {
            player.sendMessage(MessageType.NO_PERMISSION.setPlaceholders(player).replace("{PERMISSION}", permission));
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean noPermission(Player player, String permission, String mainPermission, boolean sendMessage) {
      if (player.hasPermission(mainPermission) || player.hasPermission(EnumPermission.ALL.getPermission())) {
         return false;
      }

      if (!player.hasPermission(permission)) {
         if (sendMessage) {
            player.sendMessage(MessageType.NO_PERMISSION.setPlaceholders(player).replace("{PERMISSION}", permission));
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean hasAllSubPermissions(CommandSender sender, String parentPermission, List<String> subPermissions, boolean sendNoPermMsg) {
      if (sender == null) {
         return false;
      }

      if (!sender.hasPermission(EnumPermission.ALL.getPermission()) && !sender.hasPermission(parentPermission)) {
         if (sender instanceof Player) {
            boolean hasPerms = subPermissions.stream().allMatch(perm -> sender.hasPermission(perm));
            if (hasPerms) {
               return true;
            }

            if (sendNoPermMsg) {
               Optional<String> firstNoPerm = subPermissions.stream().filter(perm -> !sender.hasPermission(perm)).findFirst();
               sender.sendMessage(MessageType.NO_PERMISSION.setPlaceholders(sender).replace("{PERMISSION}", firstNoPerm.orElse("")));
            }
         } else {
            boolean hasPerms = subPermissions.stream().allMatch(perm -> sender.hasPermission(perm));
            if (hasPerms) {
               return true;
            }

            if (sendNoPermMsg) {
               Optional<String> firstNoPerm = subPermissions.stream().filter(perm -> !sender.hasPermission(perm)).findFirst();
               sender.sendMessage(MessageType.NO_PERMISSION.setPlaceholders(sender).replace("{PERMISSION}", firstNoPerm.orElse("")));
            }
         }

         return false;
      } else {
         return true;
      }
   }
}
