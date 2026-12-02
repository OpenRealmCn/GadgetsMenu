package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import java.util.UUID;
import org.bukkit.event.HandlerList;
import org.bukkit.scheduler.BukkitRunnable;

public class MorphCreeper extends Morph {
   private boolean activated = false;

   public MorphCreeper(UUID uuid) {
      super(uuid, MorphType.CREEPER);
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
   void onClick() {
      this.activated = true;
      SoundEffect.ENTITY_CREEPER_PRIMED.playSound(this.getPlayer());
      GadgetsMenu.getGDisguise().disguiseCreeper(this.getPlayer());
      (new BukkitRunnable() {
         public void run() {
            MorphCreeper.this.clearAll();
         }
      }).runTaskLater(GadgetsMenu.getInstance(), 30L);
   }

   @Override
   void onUpdate() {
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
