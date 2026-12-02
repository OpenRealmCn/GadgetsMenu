package com.yapzhenyie.GadgetsMenu.command.mysteryboxes.subcommand;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.mysteryboxes.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.mysteryboxes.SubCommand;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.MysteryBoxType;
import java.util.HashMap;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandGiveAll extends SubCommand {
   public CommandGiveAll() {
      super(
         "/gmysteryboxes giveall <amount> [quality] [ex=7h/d/m/false]",
         "Give all online players mystery boxes.",
         "Give all online players mystery boxes.\n\n&71) Use 'ex=7h/7d/7m' if you want to change the expiry date\n&7   of the mystery boxes. (Default is 7 days)\n&72) Use 'msg=false' if you do not want to send message\n&7   to the player when they receive mystery boxes.\n&73) Use 'reqperm=false' player doesn't need permission to open\n&7   mystery boxes.\n&74) Use 'c:(1:40,2:30,3:25,4:15,5:10)' if you want to customize\n&7   the chances between different quality of mystery boxes.",
         "gadgetsmenu.mysteryboxes.giveall",
         new String[]{"giveall", "ga"},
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
      if (args.length >= 2 && args.length <= 6) {
         int amount = 1;

         try {
            amount = Integer.parseInt(args[1]);
         } catch (NumberFormatException ex) {
            MessageType.REQUIRED_NUMBER_FORMAT.send(sender);
            return;
         }

         if (amount <= 0) {
            MessageType.REQUIRED_POSITIVE_NUMBER.send(sender);
         } else {
            if (args.length >= 3) {
               int quality = 0;
               Long expiryDate = 604800000L;
               boolean msg = true;
               boolean requirePerm = true;
               HashMap<Integer, Float> chance = new HashMap<>();

               for (int x = 2; x <= args.length - 1; x++) {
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
                           int finalRequirePerm = arg.indexOf(i == 5 ? ")" : ",", i == 1 ? var1x : var1x + 1);
                           String value = arg.substring(var1x + 1, finalRequirePerm);
                           var1x = finalRequirePerm;
                           int qua = Integer.valueOf(value.substring(0, 1));
                           chance.put(qua, Float.valueOf(value.replace(qua + ":", "")));
                        }
                     } catch (StringIndexOutOfBoundsException e) {
                        MessageType.REQUIRED_FULL_DATA.send(sender);
                        return;
                     }
                  } else {
                     try {
                        quality = Integer.parseInt(args[2]);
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

               // Declared in the order the lambda captures them (quality, chance,
               // expiryDate, requirePerm, amount, msg) so the synthetic lambda
               // parameter list matches the upstream build.
               int finalQuality = quality;
               Long finalExpiryDate = expiryDate;
               boolean finalRequirePerm = requirePerm;
               int finalAmount = amount;
               boolean finalSendMsg = msg;
               Bukkit.getScheduler()
                  .runTaskAsynchronously(
                     GadgetsMenu.getInstance(),
                     () -> {
                        int size = 0;

                        for (Player onlinePlayers : Bukkit.getOnlinePlayers()) {
                           if (onlinePlayers.isOnline()) {
                              if (finalQuality != 0) {
                                 MysteryBoxType boxType = MysteryBoxType.valueOfByName("Normal Mystery Box #" + finalQuality);
                                 GadgetsMenu.getPlayerManager(onlinePlayers)
                                    .giveMysteryBoxes(
                                       boxType,
                                       finalExpiryDate == null ? null : System.currentTimeMillis() + finalExpiryDate,
                                       finalRequirePerm,
                                       null,
                                       finalAmount
                                    );
                              } else if (!chance.isEmpty() && chance.size() == 5) {
                                 float allchance = 0.0F;

                                 for (int ix = 1; ix <= 5; ix++) {
                                    allchance += chance.get(ix);
                                 }

                                 GadgetsMenu.getPlayerManager(onlinePlayers)
                                    .giveMysteryBoxes(
                                       finalExpiryDate == null ? null : System.currentTimeMillis() + finalExpiryDate,
                                       finalRequirePerm,
                                       null,
                                       finalAmount,
                                       allchance,
                                       chance.get(1),
                                       chance.get(2),
                                       chance.get(3),
                                       chance.get(4),
                                       chance.get(5)
                                    );
                              } else {
                                 GadgetsMenu.getPlayerManager(onlinePlayers)
                                    .giveMysteryBoxes(
                                       finalExpiryDate == null ? null : System.currentTimeMillis() + finalExpiryDate, finalRequirePerm, null, finalAmount
                                    );
                              }

                              size++;
                              if (finalSendMsg) {
                                 onlinePlayers.sendMessage(
                                    MessageType.PLAYER_RECEIVED_MYSTERY_BOXES
                                       .setPlaceholders(onlinePlayers)
                                       .replace("{MYSTERY_BOXES}", String.valueOf(finalAmount))
                                       .replace("{PLAYER}", sender.getName())
                                 );
                              }
                           }
                        }

                        sender.sendMessage(
                           MessageType.PLAYER_GAVE_MYSTERY_BOXES_TO_ALL_PLAYERS
                              .setPlaceholders(sender)
                              .replace("{MYSTERY_BOXES}", String.valueOf(finalAmount))
                              .replace("{ONLINE}", String.valueOf(size))
                        );
                     }
                  );
            }

            if (args.length == 2) {
               int finalAmount = amount;
               Bukkit.getScheduler()
                  .runTaskAsynchronously(
                     GadgetsMenu.getInstance(),
                     () -> {
                        for (Player onlinePlayers : Bukkit.getOnlinePlayers()) {
                           if (onlinePlayers.isOnline()) {
                              GadgetsMenu.getPlayerManager(onlinePlayers).giveMysteryBoxes(System.currentTimeMillis() + 604800000L, true, null, finalAmount);
                              onlinePlayers.sendMessage(
                                 MessageType.PLAYER_RECEIVED_MYSTERY_BOXES
                                    .setPlaceholders(onlinePlayers)
                                    .replace("{MYSTERY_BOXES}", String.valueOf(finalAmount))
                                    .replace("{PLAYER}", sender.getName())
                              );
                           }
                        }

                        sender.sendMessage(
                           MessageType.PLAYER_GAVE_MYSTERY_BOXES_TO_ALL_PLAYERS
                              .setPlaceholders(sender)
                              .replace("{MYSTERY_BOXES}", String.valueOf(finalAmount))
                              .replace("{ONLINE}", String.valueOf(Bukkit.getOnlinePlayers().stream().filter(x -> x.isOnline()).count()))
                        );
                     }
                  );
            }
         }
      } else {
         CommandManager.printMessage(sender, this);
      }
   }
}
