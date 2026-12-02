package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import java.util.UUID;
import org.bukkit.event.HandlerList;
import org.bukkit.scheduler.BukkitRunnable;

public class MorphSheep extends Morph {
   private boolean activated = false;

   public MorphSheep(UUID uuid) {
      super(uuid, MorphType.SHEEP);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.MORPH_SKILL_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{MORPH}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void onClick() {
      this.activated = true;
      GadgetsMenu.getGDisguise().disguiseSheep(this.getPlayer());
      BukkitRunnable runnable = new BukkitRunnable() {
         int step = 0;

         public void run() {
            this.step++;
            if (MorphSheep.this.getPlayer().isOnline()
               && GadgetsMenu.getPlayerManager(MorphSheep.this.getPlayer()).getCurrentMorph() != null
               && GadgetsMenu.getPlayerManager(MorphSheep.this.getPlayer()).getCurrentMorph().getType() == MorphSheep.this.getType()) {
               if (this.step > 32) {
                  MorphSheep.this.clearAll();
                  this.cancel();
               }
            } else {
               MorphSheep.this.onClear();
               this.step = 33;
               this.cancel();
            }
         }
      };
      runnable.runTaskTimer(GadgetsMenu.getInstance(), 1L, 5L);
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
