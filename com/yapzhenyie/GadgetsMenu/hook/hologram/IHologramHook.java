package com.yapzhenyie.GadgetsMenu.hook.hologram;

import java.util.List;
import org.bukkit.Location;

public interface IHologramHook {
   String createHologram(Location var1, List<String> var2) throws IllegalArgumentException;

   void updateHologramContent(String var1, List<String> var2);

   boolean isHologramExists(String var1);

   void showForAllPlayers(String var1);

   void hideForAllPlayers(String var1);

   void destroy(String var1);
}
