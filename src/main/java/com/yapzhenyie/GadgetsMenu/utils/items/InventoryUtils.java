package com.yapzhenyie.GadgetsMenu.utils.items;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumItem;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.EnumPotion;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.GlowUtil;
import com.yapzhenyie.GadgetsMenu.utils.HeadUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPatterns;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BannerMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;

public class InventoryUtils {
   public static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("[{]([^{}]+)[}]");

   public static void fillItems(Inventory inventory) {
      if (GadgetsMenu.getGadgetsMenuData().isFillEmptySlotWithItemEnabled()) {
         for (int i = 0; i < inventory.getSize(); i++) {
            if (inventory.getItem(i) == null || inventory.getItem(i).getType() == Material.AIR) {
               inventory.setItem(i, GadgetsMenu.getGadgetsMenuData().getFillEmptySlotItemStack());
            }
         }
      }
   }

   public static int findAvailableSlot(int slot, int inventorySize) {
      if (slot <= inventorySize) {
         return slot;
      }

      while (slot > inventorySize) {
         slot -= 9;
      }

      return slot;
   }

   public static int findSlotAboveItem(int itemSlot, int inventorySize) {
      if (itemSlot - 9 <= inventorySize && itemSlot - 9 >= 0) {
         return itemSlot - 9;
      } else {
         return itemSlot <= inventorySize && itemSlot + 9 <= inventorySize ? itemSlot + 9 : 0;
      }
   }

   public static int findSlotBelowItem(int itemSlot, int inventorySize) {
      if (itemSlot <= inventorySize && itemSlot + 9 <= inventorySize) {
         return itemSlot + 9;
      } else {
         return itemSlot - 9 <= inventorySize && itemSlot - 9 >= 0 ? itemSlot - 9 : 0;
      }
   }

   public static boolean hasFreeSpace(Player player, ItemStack item) {
      if (player.getInventory().firstEmpty() != -1) {
         return true;
      }

      for (int i = 0; i <= 35; i++) {
         ItemStack content = player.getInventory().getItem(i);
         if (content != null && content.getType() != Material.AIR && content.isSimilar(item) && content.getAmount() != content.getMaxStackSize()) {
            int emptySpace = content.getMaxStackSize() - content.getAmount();
            if (item.getAmount() <= emptySpace) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean addItem(Player player, ItemStack item, MessageType reassignMessage, MessageType dropMessage) {
      HashMap<Integer, ItemStack> itemsLeft = player.getInventory().addItem(new ItemStack[]{item});
      if (itemsLeft.isEmpty()) {
         if (reassignMessage != null) {
            reassignMessage.send(player);
         }

         return true;
      } else {
         if (Bukkit.isPrimaryThread()) {
            for (ItemStack itemRemain : itemsLeft.values()) {
               player.getWorld().dropItem(player.getLocation(), itemRemain);
            }
         } else {
            Bukkit.getScheduler().runTask(GadgetsMenu.getInstance(), () -> {
               for (ItemStack itemRemainx : itemsLeft.values()) {
                  player.getWorld().dropItem(player.getLocation(), itemRemainx);
               }
            });
         }

         if (dropMessage != null) {
            dropMessage.send(player);
         }

         return false;
      }
   }

   public static ItemStack inventoryItem(Player player, Inventory inventory, ItemStack itemStack, int slot) {
      ItemMeta itemMeta = itemStack.getItemMeta();
      if (itemMeta != null && itemMeta.getLore() != null) {
         itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, ChatUtil.format(itemMeta.getLore())));
      }

      itemStack.setItemMeta(itemMeta);
      inventory.setItem(slot, itemStack);
      return itemStack;
   }

   public static void inventoryItem(Player player, Inventory inventory, ItemStack itemStack, String placeHolder, String replacement, int slot) {
      ItemStack item = itemStack.clone();
      ItemMeta itemMeta = item.getItemMeta();
      if (itemMeta != null && itemMeta.getLore() != null) {
         List<String> itemLore = new ArrayList<>();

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

      item.setItemMeta(itemMeta);
      inventory.setItem(slot, item);
   }

   public static void inventoryItem(Player player, Inventory inventory, ItemStack itemStack, List<String> placeHolders, List<String> replacements, int slot) {
      ItemStack item = itemStack.clone();
      ItemMeta itemMeta = item.getItemMeta();
      if (itemMeta != null && itemMeta.getLore() != null) {
         List<String> itemLore = new ArrayList<>();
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

      addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      inventory.setItem(slot, item);
   }

   public static void inventoryItem(Player player, Inventory inventory, ItemStack itemStack, String lore, String placeHolder, String replacement, int slot) {
      ItemStack item = itemStack.clone();
      ItemMeta itemMeta = item.getItemMeta();
      if (itemMeta != null && itemMeta.hasLore() && lore != null) {
         List<String> itemLore = itemMeta.getLore();
         itemLore.add(ChatUtil.format(lore.replace(placeHolder, replacement)));
         itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
      }

      addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      inventory.setItem(slot, item);
   }

   public static ItemStack inventoryItem(Player player, Inventory inventory, String displayName, GMaterial material, List<String> lore, int slot) {
      return inventoryItem(player, inventory, displayName, material, 1, lore, slot);
   }

   public static ItemStack inventoryItem(Player player, Inventory inventory, String displayName, GMaterial material, int amount, List<String> lore, int slot) {
      return inventoryItem(player, inventory, displayName, material, amount, lore, null, null, slot);
   }

   public static ItemStack inventoryItem(
      Player player, Inventory inventory, String displayName, GMaterial material, List<String> lore, List<String> additionalLore, int slot
   ) {
      return inventoryItem(player, inventory, displayName, material, 1, lore, additionalLore, null, slot);
   }

   public static ItemStack inventoryItem(
      Player player, Inventory inventory, String displayName, GMaterial material, int amount, List<String> lore, List<String> additionalLore, int slot
   ) {
      return inventoryItem(player, inventory, displayName, material, amount, lore, additionalLore, null, slot);
   }

   public static ItemStack inventoryItem(
      Player player,
      Inventory inventory,
      String displayName,
      GMaterial material,
      List<String> lore,
      List<String> additionalLore,
      List<String> additionalLore2,
      int slot
   ) {
      return inventoryItem(player, inventory, displayName, material, 1, lore, additionalLore, additionalLore2, slot);
   }

   public static ItemStack inventoryItem(
      Player player,
      Inventory inventory,
      String displayName,
      GMaterial material,
      int amount,
      List<String> lore,
      List<String> additionalLore,
      List<String> additionalLore2,
      int slot
   ) {
      if (material.isSkullHead()) {
         ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), amount, EnumMaterial.PLAYER_HEAD.getData());
         SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
         skullMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (additionalLore2 != null) {
            for (String s3 : additionalLore2) {
               itemLore.add(ChatUtil.format(s3));
            }
         }

         if (lore != null || additionalLore != null || additionalLore2 != null) {
            skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         return skullData(player, inventory, head, skullMeta, material, slot);
      } else if (material.isBanner()) {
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

         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (additionalLore2 != null) {
            for (String s3 : additionalLore2) {
               itemLore.add(ChatUtil.format(s3));
            }
         }

         if (lore != null || additionalLore != null || additionalLore2 != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         inventory.setItem(slot, item);
         return item;
      } else {
         EnumMaterial enumMaterial = material.getEnumMaterial();
         ItemStack item = new ItemStack(enumMaterial.getType(), amount, (short)material.getData());
         ItemMeta itemMeta = item.getItemMeta();
         if (material.isColorableMaterial()) {
            itemMeta = item.getItemMeta();
            ((LeatherArmorMeta)itemMeta).setColor(material.getColor());
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && material.isCustomModelMaterial()) {
            itemMeta.setCustomModelData(material.getCustomModelData());
         }

         itemMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (additionalLore2 != null) {
            for (String s3 : additionalLore2) {
               itemLore.add(ChatUtil.format(s3));
            }
         }

         if (lore != null || additionalLore != null || additionalLore2 != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         return itemData(inventory, enumMaterial, material.getData(), item, itemMeta, slot);
      }
   }

   public static ItemStack inventoryCategory(
      Player player,
      Inventory inventory,
      String displayName,
      GMaterial material,
      List<String> lore,
      List<String> permissionLore,
      int slot,
      int unlockedItems,
      int size
   ) {
      if (material.isSkullHead()) {
         ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
         SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
         skullMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (permissionLore != null) {
            for (String s2 : permissionLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || permissionLore != null) {
            skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         if (EnumItem.UNLOCKED.isShowInLore()) {
            for (String unlockedLore : EnumItem.UNLOCKED.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(unlockedLore).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        unlockedLore.replace("{UNLOCKED_ITEMS}", String.valueOf(unlockedItems))
                           .replace("{SIZE}", String.valueOf(size))
                           .replace("{PERCENTAGE}", String.valueOf(unlockedItems * 100 / size))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(unlockedLore));
               }
            }

            skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         return skullData(player, inventory, head, skullMeta, material, slot);
      } else if (material.isBanner()) {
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

         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (permissionLore != null) {
            for (String s2 : permissionLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || permissionLore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         if (EnumItem.UNLOCKED.isShowInLore()) {
            for (String unlockedLore : EnumItem.UNLOCKED.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(unlockedLore).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        unlockedLore.replace("{UNLOCKED_ITEMS}", String.valueOf(unlockedItems))
                           .replace("{SIZE}", String.valueOf(size))
                           .replace("{PERCENTAGE}", String.valueOf(unlockedItems * 100 / size))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(unlockedLore));
               }
            }

            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         inventory.setItem(slot, item);
         return item;
      } else {
         EnumMaterial enumMaterial = material.getEnumMaterial();
         ItemStack item = new ItemStack(enumMaterial.getType(), 1, (short)material.getData());
         ItemMeta itemMeta = item.getItemMeta();
         if (material.isColorableMaterial()) {
            itemMeta = item.getItemMeta();
            ((LeatherArmorMeta)itemMeta).setColor(material.getColor());
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && material.isCustomModelMaterial()) {
            itemMeta.setCustomModelData(material.getCustomModelData());
         }

         itemMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (permissionLore != null) {
            for (String s2 : permissionLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || permissionLore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         if (EnumItem.UNLOCKED.isShowInLore()) {
            for (String unlockedLore : EnumItem.UNLOCKED.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(unlockedLore).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        unlockedLore.replace("{UNLOCKED_ITEMS}", String.valueOf(unlockedItems))
                           .replace("{SIZE}", String.valueOf(size))
                           .replace("{PERCENTAGE}", String.valueOf(unlockedItems * 100 / size))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(unlockedLore));
               }
            }

            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         return itemData(inventory, enumMaterial, material.getData(), item, itemMeta, slot);
      }
   }

   public static ItemStack inventoryAddGlow(
      Player player,
      Inventory inventory,
      String displayName,
      GMaterial material,
      List<String> lore,
      List<String> additionalLore,
      int slot,
      String equippedCosmeticName
   ) {
      if (material.isSkullHead()) {
         ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
         SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
         skullMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || additionalLore != null) {
            skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         return skullData(player, inventory, head, skullMeta, material, itemLore, displayName, equippedCosmeticName, slot);
      } else if (material.isBanner()) {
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

         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || additionalLore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         addEquipStatus(player, item, itemMeta, itemLore, displayName, equippedCosmeticName);
         inventory.setItem(slot, item);
         return item;
      } else {
         EnumMaterial enumMaterial = material.getEnumMaterial();
         ItemStack item = new ItemStack(enumMaterial.getType(), 1, (short)material.getData());
         ItemMeta itemMeta = item.getItemMeta();
         if (material.isColorableMaterial()) {
            itemMeta = item.getItemMeta();
            ((LeatherArmorMeta)itemMeta).setColor(material.getColor());
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && material.isCustomModelMaterial()) {
            itemMeta.setCustomModelData(material.getCustomModelData());
         }

         itemMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || additionalLore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         return itemData(player, inventory, enumMaterial, material.getData(), item, itemMeta, itemLore, displayName, equippedCosmeticName, slot);
      }
   }

   public static ItemStack inventoryCategoryAddGlow(
      Player player,
      Inventory inventory,
      String displayName,
      GMaterial material,
      List<String> lore,
      List<String> additionalLore,
      int slot,
      String equippedCategoryName,
      int unlockedItems,
      int size
   ) {
      if (material.isSkullHead()) {
         ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
         SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
         skullMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || additionalLore != null) {
            skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         if (EnumItem.UNLOCKED.isShowInLore()) {
            for (String unlockedLore : EnumItem.UNLOCKED.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(unlockedLore).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        unlockedLore.replace("{UNLOCKED_ITEMS}", String.valueOf(unlockedItems))
                           .replace("{SIZE}", String.valueOf(size))
                           .replace("{PERCENTAGE}", String.valueOf(unlockedItems * 100 / size))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(unlockedLore));
               }
            }

            skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
            head.setItemMeta(skullMeta);
         }

         return skullData(player, inventory, head, skullMeta, material, slot);
      } else if (material.isBanner()) {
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

         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || additionalLore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         if (EnumItem.UNLOCKED.isShowInLore()) {
            for (String unlockedLore : EnumItem.UNLOCKED.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(unlockedLore).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        unlockedLore.replace("{UNLOCKED_ITEMS}", String.valueOf(unlockedItems))
                           .replace("{SIZE}", String.valueOf(size))
                           .replace("{PERCENTAGE}", String.valueOf(unlockedItems * 100 / size))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(unlockedLore));
               }
            }

            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
            item.setItemMeta(itemMeta);
         }

         addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         if (equippedCategoryName != null && equippedCategoryName.equals(ChatUtil.format(displayName))) {
            GlowUtil.addGlow(item);
         }

         inventory.setItem(slot, item);
         return item;
      } else {
         EnumMaterial enumMaterial = material.getEnumMaterial();
         ItemStack item = new ItemStack(enumMaterial.getType(), 1, (short)material.getData());
         ItemMeta itemMeta = item.getItemMeta();
         if (material.isColorableMaterial()) {
            itemMeta = item.getItemMeta();
            ((LeatherArmorMeta)itemMeta).setColor(material.getColor());
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && material.isCustomModelMaterial()) {
            itemMeta.setCustomModelData(material.getCustomModelData());
         }

         itemMeta.setDisplayName(ChatUtil.format(displayName));
         ArrayList<String> itemLore = new ArrayList<>();
         if (lore != null) {
            for (String s1 : lore) {
               itemLore.add(ChatUtil.format(s1));
            }
         }

         if (additionalLore != null) {
            for (String s2 : additionalLore) {
               itemLore.add(ChatUtil.format(s2));
            }
         }

         if (lore != null || additionalLore != null) {
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         }

         if (EnumItem.UNLOCKED.isShowInLore()) {
            for (String unlockedLore : EnumItem.UNLOCKED.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(unlockedLore).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        unlockedLore.replace("{UNLOCKED_ITEMS}", String.valueOf(unlockedItems))
                           .replace("{SIZE}", String.valueOf(size))
                           .replace("{PERCENTAGE}", String.valueOf(unlockedItems * 100 / size))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(unlockedLore));
               }
            }

            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
            item.setItemMeta(itemMeta);
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1) && EnumPotion.isPotion(enumMaterial)) {
            item.setDurability((short)0);
         }

         addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         if (equippedCategoryName != null && equippedCategoryName.equals(ChatUtil.format(displayName))) {
            GlowUtil.addGlow(item);
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
            if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && material.getEnumMaterial().isSpawnEgg()) {
               item = GadgetsMenu.getNMSManager().spawnEgg(item, EntityType.fromId(material.getData()).getName());
            }

            if (EnumPotion.isPotion(enumMaterial)) {
               item = GadgetsMenu.getNMSManager().getPotionFromId(item, material);
            }
         }

         inventory.setItem(slot, item);
         return item;
      }
   }

   public static ItemStack inventorySkull(
      Player player, Inventory inventory, String displayName, List<String> lore, List<String> additionalLore, Player owner, int slot
   ) {
      ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
      SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
      skullMeta.setDisplayName(ChatUtil.format(displayName));
      skullMeta.setOwner(owner.getName());
      ArrayList<String> itemLore = new ArrayList<>();
      if (lore != null) {
         for (String s1 : lore) {
            itemLore.add(ChatUtil.format(s1));
         }
      }

      if (additionalLore != null) {
         for (String s2 : additionalLore) {
            itemLore.add(ChatUtil.format(s2));
         }
      }

      if (lore != null || additionalLore != null) {
         skullMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
      }

      addItemFlags(skullMeta);
      head.setItemMeta(skullMeta);
      inventory.setItem(slot, head);
      return head;
   }

   public static ItemStack mainMenuButton(PlayerManager pManager, Inventory inventory, int slot) {
      Validate.notNull(pManager);
      Validate.notNull(inventory);
      EnumItem menuItem = EnumItem.MAIN_MENU_ITEM;
      if (menuItem.getMaterial().isSkullHead()) {
         ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
         SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
         skullMeta.setDisplayName(ChatUtil.format(menuItem.getDisplayName()));
         if (menuItem.getLore() != null) {
            ArrayList<String> itemLore = new ArrayList<>();

            for (String s1 : menuItem.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(s1).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        s1.replace("{MYSTERY_DUST}", String.valueOf(pManager.getMysteryDust()))
                           .replace("{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes()))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(s1));
               }
            }

            skullMeta.setLore(PlaceholderUtil.setPlaceholders(pManager.getPlayer(), itemLore));
         }

         return skullData(pManager.getPlayer(), inventory, head, skullMeta, menuItem.getMaterial(), slot);
      } else if (menuItem.getMaterial().isBanner()) {
         GPatterns patterns = menuItem.getMaterial().getBannerPatterns();
         ItemStack item = new ItemStack(patterns.getBaseColor().getColoredBanner().getType(), 1);
         BannerMeta itemMeta = (BannerMeta)item.getItemMeta();
         itemMeta.setDisplayName(ChatUtil.format(menuItem.getDisplayName()));
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4) && patterns.getBaseColor() != null) {
            try {
               ReflectionUtils.invokeMethod(itemMeta, "setBaseColor", patterns.getBaseColor().getColor());
            } catch (Exception e) {
               e.printStackTrace();
            }
         }

         if (patterns.getPatterns() != null) {
            itemMeta.setPatterns(patterns.getPatterns());
         }

         if (menuItem.getLore() != null) {
            ArrayList<String> itemLore = new ArrayList<>();

            for (String s1 : menuItem.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(s1).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        s1.replace("{MYSTERY_DUST}", String.valueOf(pManager.getMysteryDust()))
                           .replace("{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes()))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(s1));
               }
            }

            itemMeta.setLore(PlaceholderUtil.setPlaceholders(pManager.getPlayer(), itemLore));
         }

         addItemFlags(itemMeta);
         item.setItemMeta(itemMeta);
         inventory.setItem(slot, item);
         return item;
      } else {
         ItemStack item = new ItemStack(menuItem.getMaterial().getEnumMaterial().getType(), 1, (short)menuItem.getMaterial().getData());
         ItemMeta itemMeta = item.getItemMeta();
         if (menuItem.getMaterial().isColorableMaterial()) {
            itemMeta = item.getItemMeta();
            ((LeatherArmorMeta)itemMeta).setColor(menuItem.getMaterial().getColor());
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && menuItem.getMaterial().isCustomModelMaterial()) {
            itemMeta.setCustomModelData(menuItem.getMaterial().getCustomModelData());
         }

         itemMeta.setDisplayName(ChatUtil.format(menuItem.getDisplayName()));
         if (menuItem.getLore() != null) {
            ArrayList<String> itemLore = new ArrayList<>();

            for (String s1 : menuItem.getLore()) {
               if (PLACEHOLDER_PATTERN.matcher(s1).find()) {
                  itemLore.add(
                     ChatUtil.format(
                        s1.replace("{MYSTERY_DUST}", String.valueOf(pManager.getMysteryDust()))
                           .replace("{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes()))
                     )
                  );
               } else {
                  itemLore.add(ChatUtil.format(s1));
               }
            }

            itemMeta.setLore(PlaceholderUtil.setPlaceholders(pManager.getPlayer(), itemLore));
         }

         return itemData(inventory, menuItem.getMaterial().getEnumMaterial(), menuItem.getMaterial().getData(), item, itemMeta, slot);
      }
   }

   public static ItemStack itemData(Inventory inventory, EnumMaterial material, int data, ItemStack item, ItemMeta itemMeta, int slot) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1) && EnumPotion.isPotion(material)) {
         item.setDurability((short)0);
      }

      addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && material.isSpawnEgg()) {
            item = GadgetsMenu.getNMSManager().spawnEgg(item, EntityType.fromId(data).getName());
         }

         if (EnumPotion.isPotion(material)) {
            item = GadgetsMenu.getNMSManager().getPotionFromId(item, material, data);
         }
      }

      inventory.setItem(slot, item);
      return item;
   }

   public static ItemStack itemData(
      Player player,
      Inventory inventory,
      EnumMaterial material,
      int data,
      ItemStack item,
      ItemMeta itemMeta,
      ArrayList<String> itemLore,
      String displayName,
      String equippedCosmeticName,
      int slot
   ) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1) && EnumPotion.isPotion(material)) {
         item.setDurability((short)0);
      }

      addItemFlags(itemMeta);
      item.setItemMeta(itemMeta);
      addEquipStatus(player, item, itemMeta, itemLore, displayName, equippedCosmeticName);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1) && material.isSpawnEgg()) {
            item = GadgetsMenu.getNMSManager().spawnEgg(item, EntityType.fromId(data).getName());
         }

         if (EnumPotion.isPotion(material)) {
            item = GadgetsMenu.getNMSManager().getPotionFromId(item, material, data);
         }
      }

      inventory.setItem(slot, item);
      return item;
   }

   public static ItemStack skullData(Player player, Inventory inventory, ItemStack head, SkullMeta skullMeta, GMaterial headMaterial, int slot) {
      if (headMaterial.isOwnerHead()) {
         setSkullHeadOwner(skullMeta, player);
         addItemFlags(skullMeta);
         head.setItemMeta(skullMeta);
         inventory.setItem(slot, head);
         return head;
      } else {
         HeadUtil.formatSkull(skullMeta, headMaterial.getFullTextureURL());
         addItemFlags(skullMeta);
         head.setItemMeta(skullMeta);
         inventory.setItem(slot, head);
         return head;
      }
   }

   public static ItemStack skullData(
      Player player,
      Inventory inventory,
      ItemStack head,
      SkullMeta skullMeta,
      GMaterial headMaterial,
      ArrayList<String> itemLore,
      String displayName,
      String equippedCosmeticName,
      int slot
   ) {
      addEquipStatus(player, head, skullMeta, itemLore, displayName, equippedCosmeticName);
      return skullData(player, inventory, head, skullMeta, headMaterial, slot);
   }

   public static ItemStack addEquipStatus(
      Player player, ItemStack item, ItemMeta itemMeta, ArrayList<String> itemLore, String displayName, String equippedCosmeticName
   ) {
      if (equippedCosmeticName != null && equippedCosmeticName.equals(ChatUtil.format(displayName))) {
         if (EnumItem.ALREADY_SELECTED.isShowInLore()) {
            itemLore.addAll(ChatUtil.format(EnumItem.ALREADY_SELECTED.getLore()));
            itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
            item.setItemMeta(itemMeta);
         }

         if (!(itemMeta instanceof SkullMeta)) {
            GlowUtil.addGlow(item);
         }
      } else if (EnumItem.CLICK_TO_SELECT.isShowInLore()) {
         itemLore.addAll(ChatUtil.format(EnumItem.CLICK_TO_SELECT.getLore()));
         itemMeta.setLore(PlaceholderUtil.setPlaceholders(player, itemLore));
         item.setItemMeta(itemMeta);
      }

      return item;
   }

   public static void addItemFlags(ItemMeta itemMeta) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
         itemMeta.setUnbreakable(true);
      }

      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R1)) {
         itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ADDITIONAL_TOOLTIP, ItemFlag.HIDE_DYE});
      }

      itemMeta.addItemFlags(
         new ItemFlag[]{ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_DESTROYS, ItemFlag.HIDE_PLACED_ON}
      );
   }

   public static SkullMeta setSkullHeadOwner(@NotNull SkullMeta skullMeta, @NotNull Player player) {
      if (player == null) {
         return skullMeta;
      }

      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_12_R1)) {
         skullMeta.setOwningPlayer(player);
      } else {
         skullMeta.setOwner(player.getName());
      }

      return skullMeta;
   }
}
