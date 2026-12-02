package com.yapzhenyie.GadgetsMenu.cosmetics.suits.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.EnumColor;
import java.util.UUID;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;

public class SuitDisco extends Suit {
   public SuitDisco(UUID uuid) {
      super(uuid, SuitType.DISCO);
   }

   @Override
   public void onUpdate() {
      Color color = EnumColor.values()[GadgetsMenu.random().nextInt(EnumColor.values().length)].getColor();
      ItemStack itemHelmet = this.getPlayer().getInventory().getHelmet();
      if (itemHelmet.getType() == Material.LEATHER_HELMET) {
         LeatherArmorMeta itemMeta = (LeatherArmorMeta)itemHelmet.getItemMeta();
         itemMeta.setColor(color);
         itemHelmet.setItemMeta(itemMeta);
      }

      ItemStack itemChestplate = this.getPlayer().getInventory().getChestplate();
      if (itemChestplate.getType() == Material.LEATHER_CHESTPLATE) {
         LeatherArmorMeta itemMeta = (LeatherArmorMeta)itemChestplate.getItemMeta();
         itemMeta.setColor(color);
         itemChestplate.setItemMeta(itemMeta);
      }

      ItemStack itemLeggings = this.getPlayer().getInventory().getLeggings();
      if (itemLeggings.getType() == Material.LEATHER_LEGGINGS) {
         LeatherArmorMeta itemMeta = (LeatherArmorMeta)itemLeggings.getItemMeta();
         itemMeta.setColor(color);
         itemLeggings.setItemMeta(itemMeta);
      }

      ItemStack itemBoots = this.getPlayer().getInventory().getBoots();
      if (itemBoots.getType() == Material.LEATHER_BOOTS) {
         LeatherArmorMeta itemMeta = (LeatherArmorMeta)itemBoots.getItemMeta();
         itemMeta.setColor(color);
         itemBoots.setItemMeta(itemMeta);
      }
   }

   @Override
   public void onClear() {
      HandlerList.unregisterAll(this);
   }
}
