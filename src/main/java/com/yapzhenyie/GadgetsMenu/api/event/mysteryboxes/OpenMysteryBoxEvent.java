package com.yapzhenyie.GadgetsMenu.api.event.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxes;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class OpenMysteryBoxEvent extends Event implements Cancellable {
   private static final HandlerList handlers = new HandlerList();
   private Player player;
   private MysteryBoxes mysteryBox;
   private boolean cancelled = false;

   public OpenMysteryBoxEvent(Player player, MysteryBoxes mysteryBox) {
      this.player = player;
      this.mysteryBox = mysteryBox;
   }

   public Player getPlayer() {
      return this.player;
   }

   public MysteryBoxes getSelectedMysteryBox() {
      return this.mysteryBox;
   }

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void setCancelled(boolean cancel) {
      this.cancelled = cancel;
   }

   public HandlerList getHandlers() {
      return handlers;
   }

   public static HandlerList getHandlerList() {
      return handlers;
   }
}
