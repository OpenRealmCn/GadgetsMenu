package com.yapzhenyie.GadgetsMenu.hook.hologram;

import com.yapzhenyie.GadgetsMenu.utils.CommonUtil;
import eu.decentsoftware.holograms.api.DHAPI;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import java.util.List;
import org.bukkit.Location;

public class DecentHologramsHook implements IHologramHook {
   @Override
   public String createHologram(Location location, List<String> content) throws IllegalArgumentException {
      String uniqueId = CommonUtil.generateUniqueId();
      Hologram hologram = DHAPI.createHologram(uniqueId, location, content);
      hologram.setAlwaysFacePlayer(true);
      hologram.setUpdateInterval(15);
      return uniqueId;
   }

   @Override
   public void updateHologramContent(String uniqueId, List<String> newContent) {
      Hologram hologram = DHAPI.getHologram(uniqueId);
      if (hologram != null) {
         DHAPI.setHologramLines(hologram, newContent);
      }
   }

   @Override
   public boolean isHologramExists(String uniqueId) {
      Hologram hologram = DHAPI.getHologram(uniqueId);
      return hologram != null;
   }

   @Override
   public void showForAllPlayers(String uniqueId) {
      Hologram hologram = DHAPI.getHologram(uniqueId);
      if (hologram != null) {
         hologram.showAll();
      }
   }

   @Override
   public void hideForAllPlayers(String uniqueId) {
      Hologram hologram = DHAPI.getHologram(uniqueId);
      if (hologram != null) {
         hologram.hideAll();
      }
   }

   @Override
   public void destroy(String uniqueId) {
      Hologram hologram = DHAPI.getHologram(uniqueId);
      if (hologram != null) {
         hologram.destroy();
      }
   }
}
