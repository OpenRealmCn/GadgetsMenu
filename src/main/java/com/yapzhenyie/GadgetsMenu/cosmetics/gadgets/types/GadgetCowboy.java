package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PlayerUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class GadgetCowboy extends Gadget {
   public GadgetCowboy(UUID uuid) {
      super(uuid, GadgetType.COWBOY);
   }

   @Override
   public void onClick() {
      List<Player> playerList = new ArrayList<>();

      for (Player targetPlayer : PlayerUtils.getNearbyPlayers(this.getPlayer().getLocation(), 15.0)) {
         if (targetPlayer != this.getPlayer()
            && targetPlayer.getPassenger() == null
            && targetPlayer.getVehicle() != this.getPlayer()
            && this.getPlayer().getVehicle() != targetPlayer
            && !targetPlayer.hasMetadata("NPC")
            && targetPlayer.getGameMode() != GameMode.SPECTATOR
            && this.getPlayer().canSee(targetPlayer)
            && !PlayerUtils.isVanished(targetPlayer)) {
            playerList.add(targetPlayer);
         }
      }

      if (playerList.isEmpty()) {
         MessageType.NO_PLAYER_NEARBY.send(this.getPlayer());
      } else {
         Player target = playerList.get(GadgetsMenu.random().nextInt(playerList.size()));
         if (target != null && target.isOnline()) {
            GadgetsMenu.getNMSManager().setPassenger(target, this.getPlayer());
         } else {
            MessageType.NO_PLAYER_NEARBY.send(this.getPlayer());
         }
      }
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      HandlerList.unregisterAll(this);
   }
}
