package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.utils.version.VersionEnchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class GlowUtil {
   public static ItemStack addGlow(ItemStack itemStack) {
      ItemMeta meta = itemStack.getItemMeta();
      meta.addEnchant(VersionEnchantment.UNBREAKING.getValue(), 1, false);
      meta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
      itemStack.setItemMeta(meta);
      return itemStack;
   }
}
