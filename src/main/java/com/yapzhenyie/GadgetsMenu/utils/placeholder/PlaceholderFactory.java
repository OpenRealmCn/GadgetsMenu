package com.yapzhenyie.GadgetsMenu.utils.placeholder;

import com.yapzhenyie.GadgetsMenu.api.GadgetsMenuAPI;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;

public class PlaceholderFactory {
   private final PlayerManager pManager;
   private String text;

   public PlaceholderFactory(PlayerManager pManager, String text) {
      Validate.notNull(pManager);
      this.pManager = pManager;
      this.text = text;
   }

   public PlaceholderFactory(Player player, String text) {
      Validate.notNull(player);
      this.pManager = GadgetsMenuAPI.getPlayerManager(player);
      this.text = text;
   }

   public PlaceholderFactory replace(GPlaceholder placeholder) {
      if (this.text != null && placeholder != null) {
         if (PlaceholderUtil.hasPlaceholder(this.text)) {
            this.text = this.text.replace(placeholder.getPlaceholder(), String.valueOf(placeholder.getReplacement(this.pManager)));
         }

         return this;
      } else {
         return this;
      }
   }

   public String getResult() {
      return this.text;
   }
}
