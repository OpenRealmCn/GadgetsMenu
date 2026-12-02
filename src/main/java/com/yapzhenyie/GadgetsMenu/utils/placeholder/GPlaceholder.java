package com.yapzhenyie.GadgetsMenu.utils.placeholder;

import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import java.util.function.Function;

public class GPlaceholder {
   public static final GPlaceholder PLAYER = new GPlaceholder("{PLAYER}", PlayerManager::getName);
   private final String placeholder;
   private final Function<PlayerManager, Object> replacement;

   private GPlaceholder(String placeholder, Function<PlayerManager, Object> replacement) {
      this.placeholder = placeholder;
      this.replacement = replacement;
   }

   public String getPlaceholder() {
      return this.placeholder;
   }

   public Object getReplacement(PlayerManager pManager) {
      return this.replacement.apply(pManager);
   }
}
