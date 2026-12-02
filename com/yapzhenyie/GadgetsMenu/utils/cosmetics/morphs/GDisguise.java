package com.yapzhenyie.GadgetsMenu.utils.cosmetics.morphs;

import org.bukkit.entity.Player;

public interface GDisguise {
   boolean isDisguised(Player var1);

   GDisguiseType getDisguise(Player var1);

   boolean disguise(Player var1, GDisguiseType var2);

   default void setViewDisguiseToggled(Player player, boolean toggle) {
   }

   boolean disguiseCreeper(Player var1);

   boolean disguiseSheep(Player var1);

   boolean undisguise(Player var1);
}
