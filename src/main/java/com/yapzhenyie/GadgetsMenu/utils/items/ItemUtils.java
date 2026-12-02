package com.yapzhenyie.GadgetsMenu.utils.items;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.EnumPotion;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.HeadUtil;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import com.yapzhenyie.GadgetsMenu.utils.constant.EnumCommonURL;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderUtil;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

public class ItemUtils {
   public static ItemStack item(Player player, ItemStack itemStack, String placeHolder, String replacement) {
      ItemStack item = itemStack.clone();
      ItemMeta itemMeta = item.getItemMeta();
      if (itemMeta != null && itemMeta.hasLore()) {
         ArrayList<String> itemLore = new ArrayList<>();

         for (String str : itemMeta.getLore()) {
            if (PlaceholderUtil.hasPlaceholder(str)) {
               str = PlaceholderUtil.setPlaceholders(player, ChatUtil.format(str.replace(placeHolder, replacement)));
            } else {
               str = ChatUtil.format(str);
            }

            itemLore.add(str);
         }

         itemMeta.setLore(itemLore);
      }

      InventoryUtils.addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      return item;
   }

   public static ItemStack item(Player player, ItemStack itemStack, List<String> placeHolders, List<String> replacements) {
      ItemStack item = itemStack.clone();
      ItemMeta itemMeta = item.getItemMeta();
      if (itemMeta != null && itemMeta.hasLore()) {
         ArrayList<String> itemLore = new ArrayList<>();
         if (placeHolders.size() != replacements.size()) {
            itemLore.addAll(ChatUtil.format(itemMeta.getLore()));
         } else {
            for (String str : itemMeta.getLore()) {
               if (PlaceholderUtil.hasPlaceholder(str)) {
                  for (int i = 0; i < placeHolders.size(); i++) {
                     str = ChatUtil.format(str.replace(placeHolders.get(i), replacements.get(i)));
                  }
               } else {
                  str = ChatUtil.format(str);
               }

               itemLore.add(str);
            }
         }

         itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
      }

      InventoryUtils.addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      return item;
   }

   public static ItemStack item(Player player, String displayName, EnumMaterial material) {
      return item(player, displayName, material, material.getData(), null);
   }

   public static ItemStack item(String displayName, EnumMaterial material, int data) {
      return item(null, displayName, material, data, null);
   }

   public static ItemStack item(Player player, String displayName, EnumMaterial material, int data) {
      return item(player, displayName, material, data, null);
   }

   public static ItemStack item(Player player, String displayName, EnumMaterial material, int data, List<String> lore) {
      ItemStack item = new ItemStack(material.getType(), 1, (short)data);
      ItemMeta itemMeta = item.getItemMeta();
      itemMeta.setDisplayName(ChatUtil.format(displayName));
      if (lore != null) {
         itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, ChatUtil.format(lore)));
      }

      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1) && EnumPotion.isPotion(material)) {
         item.setDurability((short)0);
      }

      InventoryUtils.addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && material.isSpawnEgg()) {
            item = GadgetsMenu.getNMSManager().spawnEgg(item, EntityType.fromId(data).getName());
         }

         if (EnumPotion.isPotion(material)) {
            item = GadgetsMenu.getNMSManager().getPotionFromId(item, material, data);
         }
      }

      return item;
   }

   public static ItemStack item(String displayName, GMaterial material) {
      return item(null, displayName, material, null);
   }

   public static ItemStack item(Player player, String displayName, GMaterial material) {
      return item(player, displayName, material, null);
   }

   public static ItemStack item(Player player, String displayName, GMaterial material, List<String> lore) {
      if (material.isSkullHead()) {
         return itemSkull(player, displayName, lore, material.getTexture(), material.isOwnerHead());
      }

      if (material.isBanner()) {
         ItemStack item = new ItemStack(material.getBannerPatterns().getBaseColor().getColoredBanner().getType(), 1);
         BannerMeta itemMeta = (BannerMeta)item.getItemMeta();
         itemMeta.setDisplayName(ChatUtil.format(displayName));
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4) && material.getBannerPatterns().getBaseColor() != null) {
            try {
               ReflectionUtils.invokeMethod(itemMeta, "setBaseColor", material.getBannerPatterns().getBaseColor().getColor());
            } catch (Exception e) {
               e.printStackTrace();
            }
         }

         if (material.getBannerPatterns().getPatterns() != null) {
            itemMeta.setPatterns(material.getBannerPatterns().getPatterns());
         }

         if (lore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, ChatUtil.format(lore)));
         }

         InventoryUtils.addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         return item;
      } else {
         EnumMaterial enumMaterial = material.getEnumMaterial();
         ItemStack item = new ItemStack(enumMaterial.getType(), 1, enumMaterial.getData());
         ItemMeta itemMeta = item.getItemMeta();
         if (material.isColorableMaterial()) {
            ((LeatherArmorMeta)itemMeta).setColor(material.getColor());
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && material.isCustomModelMaterial()) {
            itemMeta.setCustomModelData(material.getCustomModelData());
         }

         itemMeta.setDisplayName(ChatUtil.format(displayName));
         if (lore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, ChatUtil.format(lore)));
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1) && EnumPotion.isPotion(enumMaterial)) {
            item.setDurability((short)0);
         }

         InventoryUtils.addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
            if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && material.getEnumMaterial().isSpawnEgg()) {
               item = GadgetsMenu.getNMSManager().spawnEgg(item, EntityType.fromId(enumMaterial.getData()).getName());
            }

            if (EnumPotion.isPotion(enumMaterial)) {
               item = GadgetsMenu.getNMSManager().getPotionFromId(item, material);
            }
         }

         return item;
      }
   }

   public static ItemStack itemSkull(String displayName, String url) {
      return itemSkull(null, displayName, null, url, false);
   }

   public static ItemStack itemSkull(Player player, String displayName, String url, boolean isOwnerHead) {
      return itemSkull(player, displayName, null, url, isOwnerHead);
   }

   public static ItemStack itemSkull(Player player, String displayName, List<String> lore, @NotNull String url, boolean isOwnerHead) {
      ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
      SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
      skullMeta.setDisplayName(ChatUtil.format(displayName));
      if (lore != null) {
         skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, lore));
      }

      if (isOwnerHead) {
         InventoryUtils.setSkullHeadOwner(skullMeta, player);
         InventoryUtils.addItemFlags(skullMeta);
         head.setItemMeta(skullMeta);
         return head;
      }

      if (!url.startsWith(EnumCommonURL.MC_TEXTURE_URL.getUrl())) {
         url = EnumCommonURL.MC_TEXTURE_URL.getUrl() + url;
      }

      if (url.isEmpty()) {
         return head;
      }

      HeadUtil.formatSkull(skullMeta, url);
      InventoryUtils.addItemFlags(skullMeta);
      head.setItemMeta(skullMeta);
      return head;
   }

   public static boolean getCurrentItem(InventoryClickEvent event, int slot) {
      return event.getSlot() == slot;
   }

   public static boolean getCurrentItem(InventoryClickEvent event, ItemStack itemStack) {
      return event.getCurrentItem().getType() == itemStack.getType()
         && event.getCurrentItem().getDurability() == itemStack.getDurability()
         && itemStack.hasItemMeta()
         && event.getCurrentItem().hasItemMeta()
         && itemStack.getItemMeta().hasDisplayName()
         && event.getCurrentItem().getItemMeta().hasDisplayName()
         && event.getCurrentItem().getItemMeta().getDisplayName().equals(ChatUtil.format(itemStack.getItemMeta().getDisplayName()));
   }

   public static boolean getCurrentItem(InventoryClickEvent event, String displayName, int slot) {
      return ChatUtil.correction(event.getCurrentItem().getItemMeta().getDisplayName()).equals(ChatUtil.format(displayName)) && event.getSlot() == slot;
   }

   public static boolean getCurrentItem(InventoryClickEvent event, ItemStack itemStack, int slot) {
      return getCurrentItem(event, itemStack) && event.getSlot() == slot;
   }

   public static boolean getCurrentItem(InventoryClickEvent event, String displayName, GMaterial material) {
      return getCurrentItem(event, displayName, material.getEnumMaterial(), material.getData());
   }

   public static boolean getCurrentItem(InventoryClickEvent event, String displayName, GMaterial material, int slot) {
      return getCurrentItem(event, displayName, material.getEnumMaterial(), material.getData(), slot);
   }

   public static boolean getCurrentItem(InventoryClickEvent event, String displayName, EnumMaterial material, int data) {
      return ChatUtil.correction(event.getCurrentItem().getItemMeta().getDisplayName()).equals(ChatUtil.format(displayName))
         && event.getCurrentItem().getType() == material.getType()
         && event.getCurrentItem().getDurability() == data;
   }

   public static boolean getCurrentItem(InventoryClickEvent event, String displayName, EnumMaterial material, int data, int slot) {
      return getCurrentItem(event, displayName, material, data) && event.getSlot() == slot;
   }
}
