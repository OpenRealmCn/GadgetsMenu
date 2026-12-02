package com.yapzhenyie.GadgetsMenu.command.mysteryboxes.subcommand;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.mysteryboxes.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.mysteryboxes.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.OfflinePlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.MysteryBoxType;
import java.util.HashMap;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandGive extends SubCommand {
   public CommandGive() {
      super(
         "/gmysteryboxes give <player> <amount> [quality] [ex=7h/7d/7m/false]",
         "Give mystery boxes to a player.",
         "Give mystery boxes to a player.\n\n&71) Use 'ex=7h/7d/7m' if you want to change the expiry date\n&7   of the mystery boxes. (Default is 7 days)\n&72) Use 'msg=false' if you do not want to send message\n&7   to the player when they receive mystery boxes.\n&73) Use 'reqperm=false' player doesn't need permission to open\n&7   mystery boxes.\n&74) Use 'c:(1:40,2:30,3:25,4:15,5:10)' if you want to customize\n&7   the chances between different quality of mystery boxes.",
         "gadgetsmenu.mysteryboxes.give",
         new String[]{"give"},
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
      if (args.length >= 3 && args.length <= 8) {
         Player target = sender.getServer().getPlayer(args[1]);
         if (target != null && target.isOnline()) {
            int amount;
            try {
               amount = Integer.parseInt(args[2]);
            } catch (NumberFormatException ex) {
               MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
               return;
            }

            if (amount <= 0) {
               MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
               return;
            }

            if (args.length >= 4) {
               int quality = 0;
               Long expiryDate = 604800000L;
               boolean msg = true;
               boolean requirePerm = true;
               HashMap<Integer, Float> chance = new HashMap<>();

               for (int x = 3; x <= args.length - 1; x++) {
                  String arg = args[x];
                  if (arg.startsWith("msg=")) {
                     if (arg.equalsIgnoreCase("msg=false")) {
                        msg = false;
                     }
                  } else if (arg.startsWith("ex=")) {
                     String period = arg.replace("ex=", "");
                     if (period.equalsIgnoreCase("false")) {
                        expiryDate = null;
                     } else if (period.contains("m")) {
                        period = period.replace("m", "");

                        try {
                           Integer.parseInt(period);
                        } catch (NumberFormatException ex) {
                           MessageType.REQUIRED_TIME_FORMAT.send(sender);
                           return;
                        }

                        expiryDate = Integer.valueOf(period) * 2592000 * 1000L;
                     } else if (period.contains("d")) {
                        period = period.replace("d", "");

                        try {
                           Integer.parseInt(period);
                        } catch (NumberFormatException ex) {
                           MessageType.REQUIRED_TIME_FORMAT.send(sender);
                           return;
                        }

                        expiryDate = Integer.valueOf(period) * 86400 * 1000L;
                     } else {
                        if (!period.contains("h")) {
                           MessageType.REQUIRED_TIME_FORMAT.send(sender);
                           return;
                        }

                        period = period.replace("h", "");

                        try {
                           Integer.parseInt(period);
                        } catch (NumberFormatException ex) {
                           MessageType.REQUIRED_TIME_FORMAT.send(sender);
                           return;
                        }

                        expiryDate = Integer.valueOf(period) * 3600 * 1000L;
                     }
                  } else if (arg.startsWith("reqperm=")) {
                     String isRequirePerm = arg.replace("reqperm=", "");
                     if (isRequirePerm.equalsIgnoreCase("true")) {
                        requirePerm = true;
                     } else if (isRequirePerm.equalsIgnoreCase("false")) {
                        requirePerm = false;
                     } else {
                        requirePerm = true;
                     }
                  } else if (arg.startsWith("c:(") && arg.endsWith(")")) {
                     try {
                        int starting = arg.indexOf("(");
                        int var1x = starting;

                        for (int i = 1; i <= 5; i++) {
                           int var2 = arg.indexOf(i == 5 ? ")" : ",", i == 1 ? var1x : var1x + 1);
                           String value = arg.substring(var1x + 1, var2);
                           var1x = var2;
                           int qua = Integer.valueOf(value.substring(0, 1));
                           chance.put(qua, Float.valueOf(value.replace(qua + ":", "")));
                        }
                     } catch (StringIndexOutOfBoundsException e) {
                        MessageType.REQUIRED_FULL_DATA.send(sender);
                        return;
                     }
                  } else {
                     try {
                        quality = Integer.parseInt(arg);
                     } catch (NumberFormatException ex) {
                        MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
                        return;
                     }

                     if (quality <= 0) {
                        MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
                        return;
                     }

                     if (quality > 5) {
                        MessageType.VALUE_BETWEEN_ONE_TO_FIVE.send(sender);
                        return;
                     }
                  }
               }

               if (quality == 0) {
                  if (!chance.isEmpty() && chance.size() == 5) {
                     float allchance = 0.0F;

                     for (int i = 1; i <= 5; i++) {
                        allchance += chance.get(i);
                     }

                     GadgetsMenu.getPlayerManager(target)
                        .giveMysteryBoxes(
                           expiryDate == null ? null : System.currentTimeMillis() + expiryDate,
                           requirePerm,
                           null,
                           amount,
                           allchance,
                           chance.get(1),
                           chance.get(2),
                           chance.get(3),
                           chance.get(4),
                           chance.get(5)
                        );
                  } else {
                     GadgetsMenu.getPlayerManager(target)
                        .giveMysteryBoxes(expiryDate == null ? null : System.currentTimeMillis() + expiryDate, requirePerm, null, amount);
                  }
               } else {
                  MysteryBoxType boxType = MysteryBoxType.valueOfByName("Normal Mystery Box #" + quality);
                  GadgetsMenu.getPlayerManager(target)
                     .giveMysteryBoxes(boxType, expiryDate == null ? null : System.currentTimeMillis() + expiryDate, requirePerm, null, amount);
               }

               sender.sendMessage(
                  MessageType.PLAYER_GAVE_MYSTERY_BOXES
                     .setPlaceholders(sender)
                     .replace("{MYSTERY_BOXES}", String.valueOf(amount))
                     .replace("{PLAYER}", target.getName())
               );
               if (msg && target != sender) {
                  target.sendMessage(
                     MessageType.PLAYER_RECEIVED_MYSTERY_BOXES
                        .setPlaceholders(target)
                        .replace("{MYSTERY_BOXES}", String.valueOf(amount))
                        .replace("{PLAYER}", sender.getName())
                  );
               }

               return;
            }

            if (args.length == 3) {
               GadgetsMenu.getPlayerManager(target).giveMysteryBoxes(System.currentTimeMillis() + 604800000L, true, null, amount);
               sender.sendMessage(
                  MessageType.PLAYER_GAVE_MYSTERY_BOXES
                     .setPlaceholders(sender)
                     .replace("{MYSTERY_BOXES}", String.valueOf(amount))
                     .replace("{PLAYER}", target.getName())
               );
               if (target != sender) {
                  target.sendMessage(
                     MessageType.PLAYER_RECEIVED_MYSTERY_BOXES
                        .setPlaceholders(target)
                        .replace("{MYSTERY_BOXES}", String.valueOf(amount))
                        .replace("{PLAYER}", sender.getName())
                  );
               }
            }
         } else {
            Bukkit.getScheduler().runTaskAsynchronously(GadgetsMenu.getInstance(), () -> this.offlinePlayerCommand(sender, args));
         }
      } else {
         CommandManager.printMessage(sender, this);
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

      int amount;
      try {
         amount = Integer.parseInt(args[2]);
      } catch (NumberFormatException ex) {
         MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
         return false;
      }

      if (amount <= 0) {
         MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
         return false;
      }

      if (args.length < 4) {
         if (args.length == 3) {
            oPlayerManager.giveMysteryBoxes(System.currentTimeMillis() + 604800000L, true, null, amount);
            sender.sendMessage(
               MessageType.PLAYER_GAVE_MYSTERY_BOXES
                  .setPlaceholders(sender)
                  .replace("{MYSTERY_BOXES}", String.valueOf(amount))
                  .replace("{PLAYER}", oPlayerManager.getName())
            );
         }

         return true;
      } else {
         int quality = 0;
         Long expiryDate = 604800000L;
         boolean requirePerm = true;
         HashMap<Integer, Float> chance = new HashMap<>();

         for (int x = 3; x <= args.length - 1; x++) {
            String arg = args[x];
            if (arg.startsWith("msg=")) {
               if (arg.equalsIgnoreCase("msg=false")) {
               }
            } else if (arg.startsWith("ex=")) {
               String period = arg.replace("ex=", "");
               if (period.equalsIgnoreCase("false")) {
                  expiryDate = null;
               } else if (period.contains("m")) {
                  period = period.replace("m", "");

                  try {
                     Integer.parseInt(period);
                  } catch (NumberFormatException ex) {
                     MessageType.REQUIRED_TIME_FORMAT.send(sender);
                     return false;
                  }

                  expiryDate = Integer.valueOf(period) * 2592000 * 1000L;
               } else if (period.contains("d")) {
                  period = period.replace("d", "");

                  try {
                     Integer.parseInt(period);
                  } catch (NumberFormatException ex) {
                     MessageType.REQUIRED_TIME_FORMAT.send(sender);
                     return false;
                  }

                  expiryDate = Integer.valueOf(period) * 86400 * 1000L;
               } else {
                  if (!period.contains("h")) {
                     MessageType.REQUIRED_TIME_FORMAT.send(sender);
                     return false;
                  }

                  period = period.replace("h", "");

                  try {
                     Integer.parseInt(period);
                  } catch (NumberFormatException ex) {
                     MessageType.REQUIRED_TIME_FORMAT.send(sender);
                     return false;
                  }

                  expiryDate = Integer.valueOf(period) * 3600 * 1000L;
               }
            } else if (arg.startsWith("reqperm=")) {
               String isRequirePerm = arg.replace("reqperm=", "");
               if (isRequirePerm.equalsIgnoreCase("true")) {
                  requirePerm = true;
               } else if (isRequirePerm.equalsIgnoreCase("false")) {
                  requirePerm = false;
               } else {
                  requirePerm = true;
               }
            } else if (arg.startsWith("c:(") && arg.endsWith(")")) {
               try {
                  int starting = arg.indexOf("(");
                  int var1x = starting;

                  for (int i = 1; i <= 5; i++) {
                     int var2 = arg.indexOf(i == 5 ? ")" : ",", i == 1 ? var1x : var1x + 1);
                     String value = arg.substring(var1x + 1, var2);
                     var1x = var2;
                     int qua = Integer.valueOf(value.substring(0, 1));
                     chance.put(qua, Float.valueOf(value.replace(qua + ":", "")));
                  }
               } catch (StringIndexOutOfBoundsException e) {
                  MessageType.REQUIRED_FULL_DATA.send(sender);
                  return false;
               }
            } else {
               try {
                  quality = Integer.parseInt(arg);
               } catch (NumberFormatException ex) {
                  MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
                  return false;
               }

               if (quality <= 0) {
                  MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
                  return false;
               }

               if (quality > 5) {
                  MessageType.VALUE_BETWEEN_ONE_TO_FIVE.send(sender);
                  return false;
               }
            }
         }

         if (quality == 0) {
            if (!chance.isEmpty() && chance.size() == 5) {
               float allchance = 0.0F;

               for (int i = 1; i <= 5; i++) {
                  allchance += chance.get(i);
               }

               oPlayerManager.giveMysteryBoxes(
                  expiryDate == null ? null : System.currentTimeMillis() + expiryDate,
                  requirePerm,
                  null,
                  amount,
                  allchance,
                  chance.get(1),
                  chance.get(2),
                  chance.get(3),
                  chance.get(4),
                  chance.get(5)
               );
            } else {
               oPlayerManager.giveMysteryBoxes(expiryDate == null ? null : System.currentTimeMillis() + expiryDate, requirePerm, null, amount);
            }
         } else {
            MysteryBoxType boxType = MysteryBoxType.valueOfByName("Normal Mystery Box #" + quality);
            oPlayerManager.giveMysteryBoxes(boxType, expiryDate == null ? null : System.currentTimeMillis() + expiryDate, requirePerm, null, amount);
         }

         sender.sendMessage(
            MessageType.PLAYER_GAVE_MYSTERY_BOXES
               .setPlaceholders(sender)
               .replace("{MYSTERY_BOXES}", String.valueOf(amount))
               .replace("{PLAYER}", oPlayerManager.getName())
         );
         return true;
      }
   }
}
