package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import java.util.List;
import java.util.UUID;
import org.bukkit.event.HandlerList;
import org.bukkit.scheduler.BukkitRunnable;

public class GadgetFortuneCookie extends Gadget {
   private boolean activated = false;
   private static List<String> playerMessages = FileManager.getGadgetsFile().getStringList("Gadgets.Fun And Games.Types.Fortune Cookie.Messages.Player");
   private static List<String> messages = FileManager.getGadgetsFile().getStringList("Gadgets.Fun And Games.Types.Fortune Cookie.Messages.Fortune Cookie");

   public GadgetFortuneCookie(UUID uuid) {
      super(uuid, GadgetType.FORTUNE_COOKIE);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.GADGET_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{GADGET}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void onClick() {
      this.activated = true;
      (new BukkitRunnable() {
            int step = 0;

            public void run() {
               if (GadgetFortuneCookie.this.getPlayer().isOnline()
                  && GadgetsMenu.getPlayerManager(GadgetFortuneCookie.this.getPlayer()).getCurrentGadget() != null
                  && GadgetsMenu.getPlayerManager(GadgetFortuneCookie.this.getPlayer()).getCurrentGadget().getType() == GadgetFortuneCookie.this.getType()
                  && GadgetFortuneCookie.this.activated) {
                  if (this.step < GadgetFortuneCookie.playerMessages.size()) {
                     GadgetFortuneCookie.this.getPlayer()
                        .sendMessage(
                           ChatUtil.format(
                              GadgetFortuneCookie.playerMessages.get(this.step).replace("{PLAYER}", GadgetFortuneCookie.this.getPlayer().getName())
                           )
                        );
                  } else {
                     GadgetFortuneCookie.this.getPlayer()
                        .sendMessage(ChatUtil.format(GadgetFortuneCookie.messages.get(GadgetsMenu.random().nextInt(GadgetFortuneCookie.messages.size()))));
                     GadgetFortuneCookie.this.clearAll();
                     this.cancel();
                  }

                  this.step++;
               } else {
                  GadgetFortuneCookie.this.onClear();
                  this.cancel();
               }
            }
         })
         .runTaskTimer(GadgetsMenu.getInstance(), 0L, 55L);
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      this.activated = false;
   }
}
