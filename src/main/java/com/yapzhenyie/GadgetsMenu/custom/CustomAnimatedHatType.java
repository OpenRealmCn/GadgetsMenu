package com.yapzhenyie.GadgetsMenu.custom;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated.AnimatedHatType;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils.Rarity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public class CustomAnimatedHatType {
   private String name;
   private String displayName;
   private String permission;
   private int mysteryDust;
   private Rarity rarity;
   private List<String> lore;
   private GMaterial.GMaterialHead headTexture;
   private Long ticksPerFrame;
   private boolean isEnable;
   private boolean canBeFound;
   private boolean purchasable;
   private ArrayList<ItemStack> frames;

   public static void initCustomAnimatedHats() {
      FileManager customAnimatedHatsFile = FileManager.getCustomAnimatedHatsFile();
      if (customAnimatedHatsFile.get("Custom-Animated-Hats") != null) {
         for (String s : customAnimatedHatsFile.getConfigurationSection("Custom-Animated-Hats").getKeys(false)) {
            new CustomAnimatedHatType(
               s,
               "&a" + s.toLowerCase() + " Animated Hat",
               "gadgetsmenu.animatedhats." + s.toLowerCase().replace(" ", ""),
               12,
               Rarity.COMMON,
               null,
               new GMaterial.GMaterialHead("41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235"),
               2L,
               new ArrayList<>()
            );
         }
      } else {
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Name", "&aSmiles Animated Hat");
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Mystery Dust", 15);
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Rarity", Rarity.COMMON.getName());
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Texture", "41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235");
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Enabled", false);
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.CanBeFound", true);
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Purchasable", true);
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.TicksPerFrame", 5);
         customAnimatedHatsFile.addDefault(
            "Custom-Animated-Hats.Smiles.Frames",
            Arrays.asList(
               "11:41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235",
               "1:4168b716281635ceafc3268dfa7d5f46466c8032e11c1cfb7db711a9f647d",
               "11:41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235",
               "1:4168b716281635ceafc3268dfa7d5f46466c8032e11c1cfb7db711a9f647d",
               "3:41ac21d93ce17f2b7ee2e0e07a983eeb4a539e341ce5c77c36c722f77a2235"
            )
         );
         customAnimatedHatsFile.addDefault("Custom-Animated-Hats.Smiles.Lore", "");
      }
   }

   public CustomAnimatedHatType(
      String name,
      String displayName,
      String permission,
      int mysteryDust,
      Rarity rarity,
      List<String> lore,
      GMaterial.GMaterialHead headTexture,
      Long ticksPerFrame,
      ArrayList<ItemStack> frames
   ) {
      this.name = name;
      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Name") == null) {
         this.displayName = displayName;
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Name", this.displayName);
      } else {
         this.displayName = FileManager.getCustomAnimatedHatsFile().getString("Custom-Animated-Hats." + this.name + ".Name");
      }

      this.permission = permission;
      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Mystery Dust") == null) {
         this.mysteryDust = mysteryDust;
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Mystery Dust", this.mysteryDust);
      } else {
         this.mysteryDust = FileManager.getCustomAnimatedHatsFile().getInt("Custom-Animated-Hats." + this.name + ".Mystery Dust");
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Rarity") == null) {
         this.rarity = rarity;
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Rarity", this.rarity.getName());
      } else {
         this.rarity = Rarity.getName(FileManager.getCustomAnimatedHatsFile().getString("Custom-Animated-Hats." + this.name + ".Rarity"));
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Texture") == null) {
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Texture", "");
         this.headTexture = headTexture;
      } else {
         this.headTexture = new GMaterial.GMaterialHead(FileManager.getCustomAnimatedHatsFile().getString("Custom-Animated-Hats." + this.name + ".Texture"));
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Enabled") == null) {
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Enabled", true);
         this.isEnable = true;
      } else {
         this.isEnable = FileManager.getCustomAnimatedHatsFile().getBoolean("Custom-Animated-Hats." + this.name + ".Enabled");
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".CanBeFound") == null) {
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".CanBeFound", true);
         this.canBeFound = true;
      } else {
         this.canBeFound = FileManager.getCustomAnimatedHatsFile().getBoolean("Custom-Animated-Hats." + this.name + ".CanBeFound");
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Purchasable") == null) {
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Purchasable", true);
         this.purchasable = true;
      } else {
         this.purchasable = FileManager.getCustomAnimatedHatsFile().getBoolean("Custom-Animated-Hats." + this.name + ".Purchasable");
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".TicksPerFrame") == null) {
         this.ticksPerFrame = ticksPerFrame;
         FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".TicksPerFrame", this.ticksPerFrame);
      } else {
         this.ticksPerFrame = (long)FileManager.getCustomAnimatedHatsFile().getInt("Custom-Animated-Hats." + this.name + ".TicksPerFrame");
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Frames") == null) {
         this.frames = frames;
         if (frames == null) {
            FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Frames", "");
         } else {
            FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Frames", this.frames);
         }
      } else {
         ArrayList<ItemStack> itemStack = new ArrayList<>();

         for (String frame : FileManager.getCustomAnimatedHatsFile().getStringList("Custom-Animated-Hats." + this.name + ".Frames")) {
            if (!frame.contains(":")) {
               ItemStack item = ItemUtils.itemSkull(null, this.displayName, null, frame, false);
               item = GadgetsMenu.getNMSManager().setNBTTag(item, "Cosmetics", "true");
               item = GadgetsMenu.getNMSManager().setNBTTag(item, "Category", "Animated_Hat");
               itemStack.add(item);
            } else {
               for (int i = 1; i <= Integer.valueOf(frame.split("\\:")[0]); i++) {
                  ItemStack item = ItemUtils.itemSkull(null, this.displayName, null, frame.split("\\:")[1], false);
                  item = GadgetsMenu.getNMSManager().setNBTTag(item, "Cosmetics", "true");
                  item = GadgetsMenu.getNMSManager().setNBTTag(item, "Category", "Animated_Hat");
                  itemStack.add(item);
               }
            }
         }

         this.frames = itemStack;
      }

      if (FileManager.getCustomAnimatedHatsFile().get("Custom-Animated-Hats." + this.name + ".Lore") == null) {
         this.lore = lore;
         if (lore == null) {
            FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Lore", "");
         } else {
            FileManager.getCustomAnimatedHatsFile().set("Custom-Animated-Hats." + this.name + ".Lore", this.lore);
         }
      } else {
         this.lore = FileManager.getCustomAnimatedHatsFile().getStringList("Custom-Animated-Hats." + this.name + ".Lore");
      }

      new AnimatedHatType(
         this.name,
         this.displayName,
         this.headTexture,
         this.permission,
         this.mysteryDust,
         this.rarity,
         this.lore,
         this.ticksPerFrame,
         this.isEnable,
         this.canBeFound,
         this.purchasable,
         this.frames
      );
   }

   @Override
   public String toString() {
      return this.name;
   }
}
