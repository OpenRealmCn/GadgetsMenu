package com.yapzhenyie.GadgetsMenu.listeners.cosmetics;

import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types.GadgetFlowerGiver;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types.GadgetTicTacToe;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class CommandProcessListener implements Listener {
   @EventHandler(priority = EventPriority.HIGHEST)
   public void onPlayerExecuteFlowerGiverCommand(PlayerCommandPreprocessEvent event) {
      Player player = event.getPlayer();
      if (event.getMessage().startsWith("/flowergiver") || event.getMessage().startsWith("/tictactoe")) {
         if (!GadgetFlowerGiver.pendingPlayers.contains(player)
            && !GadgetFlowerGiver.acceptedFlowerPlayers.containsKey(player)
            && event.getMessage().startsWith("/flowergiver")) {
            player.sendMessage(ChatUtil.format(GadgetFlowerGiver.noPendingInviteMessage));
            event.setCancelled(true);
         } else if (!GadgetTicTacToe.pendingPlayers.contains(player)
            && !GadgetTicTacToe.acceptedPlayers.contains(player)
            && event.getMessage().startsWith("/tictactoe")) {
            player.sendMessage(ChatUtil.format(GadgetTicTacToe.noPendingChallengeMessage));
            event.setCancelled(true);
         }
      }
   }
}
