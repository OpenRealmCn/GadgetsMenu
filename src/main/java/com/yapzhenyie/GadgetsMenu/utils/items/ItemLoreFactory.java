package com.yapzhenyie.GadgetsMenu.utils.items;

import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class ItemLoreFactory {
   private final Player player;
   private final ItemStack itemStack;

   public ItemLoreFactory(Player player, ItemStack itemStack) {
      Validate.notNull(itemStack);
      this.player = player;
      this.itemStack = itemStack.clone();
   }

   public ItemLoreFactory appendLore(String lore) {
      return this.appendLore(Collections.singletonList(lore));
   }

   public ItemLoreFactory appendLore(List<String> lore) {
      if (lore == null) {
         return this;
      }

      ItemMeta itemMeta = this.itemStack.getItemMeta();
      if (itemMeta != null) {
         List<String> itemLore = itemMeta.getLore();
         if (itemLore == null) {
            itemLore = new ArrayList<>();
         }

         itemLore.addAll(PlaceholderUtil.setPlaceholders(this.player, ChatUtil.format(lore)));
         itemMeta.setLore(itemLore);
         this.itemStack.setItemMeta(itemMeta);
      }

      return this;
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }
}
