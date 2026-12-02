package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.event.HandlerList;

public class GadgetPyromaniac extends Gadget {
   private boolean activated = false;

   public GadgetPyromaniac(UUID uuid) {
      super(uuid, GadgetType.PYROMANIAC);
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
      this.getPlayer().setFireTicks(200);
      GadgetsMenu.getPlayerManager(this.getPlayer()).disableFireDamage();
      this.activated = true;
      Bukkit.getScheduler()
         .runTaskLater(
            GadgetsMenu.getInstance(),
            new Runnable() {
               @Override
               public void run() {
                  if (GadgetPyromaniac.this.getPlayer().isOnline()
                     && GadgetsMenu.getPlayerManager(GadgetPyromaniac.this.getPlayer()).getCurrentGadget() != null
                     && GadgetsMenu.getPlayerManager(GadgetPyromaniac.this.getPlayer()).getCurrentGadget().getType() == GadgetPyromaniac.this.getType()) {
                     GadgetPyromaniac.this.clearAll();
                  }
               }
            },
            200L
         );
   }

   @Override
   public void onUpdate() {
      if (this.activated) {
         if (this.getPlayer().getFireTicks() <= 0) {
            this.getPlayer().setFireTicks(200);
         }

         ParticleEffect.LAVA.display(this.getPlayer().getLocation(), 0.3F, 0.2F, 0.3F, 0.0F, 1);
      }
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      this.getPlayer().setFireTicks(0);
      GadgetsMenu.getPlayerManager(this.getPlayer()).enableFireDamage();
      this.activated = false;
   }
}
