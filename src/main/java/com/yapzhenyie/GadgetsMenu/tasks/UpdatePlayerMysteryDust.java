package com.yapzhenyie.GadgetsMenu.tasks;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;

public class UpdatePlayerMysteryDust implements Runnable {
   @Override
   public void run() {
      for (PlayerManager pManager : GadgetsMenu.getGPlayer().getGPlayers()) {
         if (pManager.getPlayer() != null) {
            pManager.updateMysteryDust();
         }
      }
   }
}
