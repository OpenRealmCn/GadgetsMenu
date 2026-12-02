package com.yapzhenyie.GadgetsMenu.tasks;

import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultManager;
import org.bukkit.Location;

public class UpdateIndividualHologram implements Runnable {
   private int num = 0;

   @Override
   public void run() {
      int size = MysteryVaultManager.getAvailableMysteryBoxesHolograms().size();
      synchronized (MysteryVaultManager.vaults()) {
         MysteryVaultManager.vaults().stream().filter(vault -> {
            Location location = vault.getLocation();
            if (location.getWorld() == null) {
               return false;
            } else if (!vault.displayIndividualHologram()) {
               return false;
            } else {
               int chunkX = MathUtil.floor(location.getX()) >> 4;
               int chunkZ = MathUtil.floor(location.getZ()) >> 4;
               if (!location.getWorld().isChunkLoaded(chunkX, chunkZ)) {
                  vault.removeIndividualHologram();
                  return false;
               } else {
                  return true;
               }
            }
         }).forEach(vault -> vault.refreshIndividualHologram());
      }

      if (size - 1 <= this.num) {
         this.num = 0;
      } else {
         this.num++;
      }

      String newContent = MysteryVaultManager.getAvailableMysteryBoxesHolograms().get(this.num);
      MysteryVaultManager.setCurrentAvailableMysteryBoxesContent(newContent);
   }
}
