package com.yapzhenyie.GadgetsMenu.listeners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.subcommands.CommandNamePet;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class RenamePetListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void ChatFormat(AsyncPlayerChatEvent event) {
      Player player = event.getPlayer();
      if (GadgetsMenu.getPlayerManager(player).isRenamingPet()) {
         if (event.getMessage().equalsIgnoreCase("cancel")) {
            MessageType.CANCEL_RENAME_PET.send(player);
            GadgetsMenu.getPlayerManager(player).setRenamingPet(false);
            event.setCancelled(true);
         } else {
            if (!event.getMessage().equals("") && !event.getMessage().equalsIgnoreCase("cancel")) {
               String name = "";
               name = event.getMessage();
               if (name == "") {
                  CommandManager.printMessage(player, new CommandNamePet());
                  event.setCancelled(true);
                  return;
               }

               Pattern p = Pattern.compile("[$+,:;=?@#|'<>.^*()%!]");
               Matcher m = p.matcher(name);
               if (m.find()) {
                  MessageType.DOES_NOT_SUPPORT_SPECIAL_CHARACTERS.send(player);
                  event.setCancelled(true);
                  return;
               }

               if (name.endsWith(" ")) {
                  name = ChatUtil.format(name.substring(0, name.length() - 1));
               }

               int maxLength = GadgetsMenu.getGadgetsMenuData().getMaximumPetNameCharacters();
               if (name.length() > maxLength) {
                  player.sendMessage(MessageType.CHARACTERS_TOO_LONG.setPlaceholders(player).replace("{CHARACTERS}", String.valueOf(maxLength)));
                  event.setCancelled(true);
                  return;
               }

               GadgetsMenu.getPlayerManager(player).setPetName(name);
               player.sendMessage(ChatUtil.format(MessageType.RENAME_PET.setPlaceholders(player).replace("{NAME}", name)));
               GadgetsMenu.getPlayerManager(player).setRenamingPet(false);
               event.setCancelled(true);
            }
         }
      }
   }
}
