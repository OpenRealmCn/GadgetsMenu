package com.yapzhenyie.GadgetsMenu.cosmetics.banners;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.configuration.FileManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.GDyeColor;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPattern;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPatternType;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.banners.GPatterns;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils.Rarity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public class BannerType {
   private static final List<BannerType> ENABLED = new ArrayList<>();
   private static final List<BannerType> VALUES = new ArrayList<>();
   public static final BannerType SNOW_BUNNY = new BannerType(
      "Snow Bunny",
      "&5Snow Bunny Banner",
      "gadgetsmenu.banners.snowbunny",
      15,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.WHITE,
            Arrays.asList(
               new GPattern(GDyeColor.BLACK, GPatternType.CIRCLE_MIDDLE),
               new GPattern(GDyeColor.WHITE, GPatternType.BORDER),
               new GPattern(GDyeColor.WHITE, GPatternType.FLOWER),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.WHITE, GPatternType.CROSS),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.CURLY_BORDER),
               new GPattern(GDyeColor.WHITE, GPatternType.TRIANGLES_BOTTOM)
            )
         )
      )
   );
   public static final BannerType REINDEER = new BannerType(
      "Reindeer",
      "&5Reindeer Banner",
      "gadgetsmenu.banners.reindeer",
      20,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.BROWN,
            Arrays.asList(
               new GPattern(GDyeColor.RED, GPatternType.TRIANGLES_BOTTOM),
               new GPattern(GDyeColor.BLACK, GPatternType.CREEPER),
               new GPattern(GDyeColor.WHITE, GPatternType.SKULL),
               new GPattern(GDyeColor.BROWN, GPatternType.RHOMBUS_MIDDLE),
               new GPattern(GDyeColor.BROWN, GPatternType.STRIPE_SMALL),
               new GPattern(GDyeColor.LIGHT_GRAY, GPatternType.STRIPE_MIDDLE),
               new GPattern(GDyeColor.LIGHT_GRAY, GPatternType.HALF_HORIZONTAL),
               new GPattern(GDyeColor.BLACK, GPatternType.CURLY_BORDER),
               new GPattern(GDyeColor.BLACK, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.BLACK, GPatternType.CIRCLE_MIDDLE),
               new GPattern(GDyeColor.BLACK, GPatternType.BORDER),
               new GPattern(GDyeColor.BLACK, GPatternType.CURLY_BORDER)
            )
         )
      )
   );
   public static final BannerType HOLIDAY_TREE = new BannerType(
      "Holiday Tree",
      "&5Holiday Tree Banner",
      "gadgetsmenu.banners.holidaytree",
      20,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.WHITE,
            Arrays.asList(
               new GPattern(GDyeColor.GREEN, GPatternType.BRICKS),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.TRIANGLE_BOTTOM),
               new GPattern(GDyeColor.BROWN, GPatternType.STRAIGHT_CROSS),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.STRIPE_MIDDLE),
               new GPattern(GDyeColor.WHITE, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.WHITE, GPatternType.RHOMBUS_MIDDLE),
               new GPattern(GDyeColor.GREEN, GPatternType.FLOWER),
               new GPattern(GDyeColor.GREEN, GPatternType.CIRCLE_MIDDLE),
               new GPattern(GDyeColor.WHITE, GPatternType.MOJANG),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.CURLY_BORDER)
            )
         )
      )
   );
   public static final BannerType SANTA = new BannerType(
      "Santa",
      "&5Santa Banner",
      "gadgetsmenu.banners.santa",
      25,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.WHITE,
            Arrays.asList(
               new GPattern(GDyeColor.RED, GPatternType.RHOMBUS_MIDDLE),
               new GPattern(GDyeColor.ORANGE, GPatternType.CREEPER),
               new GPattern(GDyeColor.WHITE, GPatternType.STRIPE_MIDDLE),
               new GPattern(GDyeColor.RED, GPatternType.HALF_HORIZONTAL),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.STRIPE_TOP),
               new GPattern(GDyeColor.LIGHT_BLUE, GPatternType.CURLY_BORDER)
            )
         )
      )
   );
   public static final BannerType HOLIDAY_WREATH = new BannerType(
      "Holiday Wreath",
      "&5Holiday Wreath Banner",
      "gadgetsmenu.banners.holidaywreath",
      28,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.LIME,
            Arrays.asList(
               new GPattern(GDyeColor.YELLOW, GPatternType.CREEPER),
               new GPattern(GDyeColor.RED, GPatternType.SKULL),
               new GPattern(GDyeColor.GREEN, GPatternType.FLOWER),
               new GPattern(GDyeColor.GREEN, GPatternType.CIRCLE_MIDDLE),
               new GPattern(GDyeColor.LIME, GPatternType.CIRCLE_MIDDLE)
            )
         )
      )
   );
   public static final BannerType HEART = new BannerType(
      "Heart",
      "&5Heart Banner",
      "gadgetsmenu.banners.heart",
      30,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.WHITE,
            Arrays.asList(
               new GPattern(GDyeColor.RED, GPatternType.RHOMBUS_MIDDLE),
               new GPattern(GDyeColor.RED, GPatternType.RHOMBUS_MIDDLE),
               new GPattern(GDyeColor.WHITE, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.RED, GPatternType.GRADIENT_UP),
               new GPattern(GDyeColor.RED, GPatternType.GRADIENT)
            )
         )
      )
   );
   public static final BannerType GUITAR = new BannerType(
      "Guitar",
      "&5Guitar Banner",
      "gadgetsmenu.banners.guitar",
      25,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.BLACK,
            Arrays.asList(
               new GPattern(GDyeColor.PURPLE, GPatternType.STRIPE_TOP),
               new GPattern(GDyeColor.PURPLE, GPatternType.CROSS),
               new GPattern(GDyeColor.BLACK, GPatternType.HALF_HORIZONTAL_MIRROR),
               new GPattern(GDyeColor.BLACK, GPatternType.STRAIGHT_CROSS),
               new GPattern(GDyeColor.PURPLE, GPatternType.BORDER),
               new GPattern(GDyeColor.PURPLE, GPatternType.CURLY_BORDER)
            )
         )
      )
   );
   public static final BannerType DINO = new BannerType(
      "Dino",
      "&5Dino Banner",
      "gadgetsmenu.banners.dino",
      40,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.BROWN,
            Arrays.asList(
               new GPattern(GDyeColor.LIME, GPatternType.CURLY_BORDER),
               new GPattern(GDyeColor.BROWN, GPatternType.SQUARE_BOTTOM_RIGHT),
               new GPattern(GDyeColor.BROWN, GPatternType.STRIPE_RIGHT),
               new GPattern(GDyeColor.BLUE, GPatternType.FLOWER),
               new GPattern(GDyeColor.LIME, GPatternType.STRIPE_MIDDLE),
               new GPattern(GDyeColor.BROWN, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.LIME, GPatternType.MOJANG)
            )
         )
      )
   );
   public static final BannerType REDPOOL = new BannerType(
      "Redpool",
      "&5Redpool Banner",
      "gadgetsmenu.banners.redpool",
      42,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.WHITE,
            Arrays.asList(
               new GPattern(GDyeColor.BLACK, GPatternType.HALF_HORIZONTAL),
               new GPattern(GDyeColor.BLACK, GPatternType.HALF_HORIZONTAL_MIRROR),
               new GPattern(GDyeColor.WHITE, GPatternType.STRIPE_MIDDLE),
               new GPattern(GDyeColor.RED, GPatternType.STRIPE_CENTER),
               new GPattern(GDyeColor.BLACK, GPatternType.CURLY_BORDER),
               new GPattern(GDyeColor.RED, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.RED, GPatternType.TRIANGLE_BOTTOM)
            )
         )
      )
   );
   public static final BannerType PENGU = new BannerType(
      "Pengu",
      "&5Pengu Banner",
      "gadgetsmenu.banners.pengu",
      50,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.BLACK,
            Arrays.asList(
               new GPattern(GDyeColor.WHITE, GPatternType.FLOWER),
               new GPattern(GDyeColor.BLACK, GPatternType.HALF_HORIZONTAL_MIRROR),
               new GPattern(GDyeColor.BLACK, GPatternType.CIRCLE_MIDDLE),
               new GPattern(GDyeColor.WHITE, GPatternType.TRIANGLE_BOTTOM),
               new GPattern(GDyeColor.ORANGE, GPatternType.RHOMBUS_MIDDLE)
            )
         )
      )
   );
   public static final BannerType PUG = new BannerType(
      "Pug",
      "&5Pug Banner",
      "gadgetsmenu.banners.pug",
      48,
      Rarity.EPIC,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.ORANGE,
            Arrays.asList(
               new GPattern(GDyeColor.WHITE, GPatternType.BRICKS),
               new GPattern(GDyeColor.BROWN, GPatternType.STRIPE_BOTTOM),
               new GPattern(GDyeColor.ORANGE, GPatternType.BORDER),
               new GPattern(GDyeColor.BROWN, GPatternType.TRIANGLE_BOTTOM),
               new GPattern(GDyeColor.PINK, GPatternType.RHOMBUS_MIDDLE),
               new GPattern(GDyeColor.BLACK, GPatternType.CREEPER),
               new GPattern(GDyeColor.BLACK, GPatternType.FLOWER),
               new GPattern(GDyeColor.BROWN, GPatternType.SKULL),
               new GPattern(GDyeColor.ORANGE, GPatternType.STRIPE_TOP),
               new GPattern(GDyeColor.ORANGE, GPatternType.TRIANGLE_TOP),
               new GPattern(GDyeColor.BROWN, GPatternType.CIRCLE_MIDDLE)
            )
         )
      )
   );
   public static final BannerType SKULLKING = new BannerType(
      "Skull King",
      "&6Skull King Banner",
      "gadgetsmenu.banners.skullking",
      65,
      Rarity.LEGENDARY,
      null,
      new GMaterial(
         new GPatterns(
            GDyeColor.BLACK,
            Arrays.asList(
               new GPattern(GDyeColor.WHITE, GPatternType.CURLY_BORDER),
               new GPattern(GDyeColor.WHITE, GPatternType.STRIPE_CENTER),
               new GPattern(GDyeColor.BLACK, GPatternType.STRIPE_BOTTOM),
               new GPattern(GDyeColor.WHITE, GPatternType.CREEPER),
               new GPattern(GDyeColor.YELLOW, GPatternType.STRIPE_TOP),
               new GPattern(GDyeColor.BLACK, GPatternType.TRIANGLES_TOP)
            )
         )
      )
   );
   private String name;
   private String displayName;
   private GMaterial material;
   private String permission;
   private int mysteryDust;
   private Rarity rarity;
   private List<String> lore;
   private boolean isEnable;
   private boolean canBeFound;
   private boolean purchasable;
   private ItemStack itemStack;

   private BannerType(String name, String displayName, String permission, int mysteryDust, Rarity rarity, List<String> lore, GMaterial material) {
      this.name = name;
      if (FileManager.getBannersFile().get("Banners." + this.name + ".Name") == null) {
         this.displayName = displayName;
         FileManager.getBannersFile().set("Banners." + this.name + ".Name", this.displayName);
      } else {
         this.displayName = FileManager.getBannersFile().getString("Banners." + this.name + ".Name");
      }

      this.material = material;
      this.permission = permission;
      if (FileManager.getBannersFile().get("Banners." + this.name + ".Mystery Dust") == null) {
         this.mysteryDust = mysteryDust;
         FileManager.getBannersFile().set("Banners." + this.name + ".Mystery Dust", this.mysteryDust);
      } else {
         this.mysteryDust = FileManager.getBannersFile().getInt("Banners." + this.name + ".Mystery Dust");
      }

      if (FileManager.getBannersFile().get("Banners." + this.name + ".Rarity") == null) {
         this.rarity = rarity;
         FileManager.getBannersFile().set("Banners." + this.name + ".Rarity", this.rarity.getName());
      } else {
         this.rarity = Rarity.getName(FileManager.getBannersFile().getString("Banners." + this.name + ".Rarity"));
      }

      if (FileManager.getBannersFile().get("Banners." + this.name + ".Enabled") == null) {
         this.isEnable = true;
         FileManager.getBannersFile().set("Banners." + this.name + ".Enabled", true);
      } else {
         this.isEnable = FileManager.getBannersFile().getBoolean("Banners." + this.name + ".Enabled");
      }

      if (FileManager.getBannersFile().get("Banners." + this.name + ".CanBeFound") == null) {
         this.canBeFound = true;
         FileManager.getBannersFile().set("Banners." + this.name + ".CanBeFound", true);
      } else {
         this.canBeFound = FileManager.getBannersFile().getBoolean("Banners." + this.name + ".CanBeFound");
      }

      if (FileManager.getBannersFile().get("Banners." + this.name + ".Purchasable") == null) {
         this.purchasable = true;
         FileManager.getBannersFile().set("Banners." + this.name + ".Purchasable", true);
      } else {
         this.purchasable = FileManager.getBannersFile().getBoolean("Banners." + this.name + ".Purchasable");
      }

      if (FileManager.getBannersFile().get("Banners." + this.name + ".Lore") == null) {
         this.lore = lore;
         if (lore == null) {
            FileManager.getBannersFile().set("Banners." + this.name + ".Lore", "");
         } else {
            FileManager.getBannersFile().set("Banners." + this.name + ".Lore", this.lore);
         }
      } else {
         this.lore = FileManager.getBannersFile().getStringList("Banners." + this.name + ".Lore");
      }

      this.itemStack = ItemUtils.item(this.displayName, this.material);
      this.itemStack = GadgetsMenu.getNMSManager().setNBTTag(this.itemStack, "Cosmetics", "true");
      this.itemStack = GadgetsMenu.getNMSManager().setNBTTag(this.itemStack, "Category", "Banner");
      if (!VALUES.contains(this)) {
         VALUES.add(this);
      }
   }

   public BannerType(
      String name,
      String displayName,
      String permission,
      int mysteryDust,
      Rarity rarity,
      List<String> lore,
      GMaterial material,
      boolean isEnable,
      boolean canBeFound,
      boolean purchasable,
      ItemStack itemStack
   ) {
      this.name = name;
      this.displayName = displayName;
      this.permission = permission;
      this.mysteryDust = mysteryDust;
      this.rarity = rarity;
      this.lore = lore;
      this.material = material;
      this.isEnable = isEnable;
      this.canBeFound = canBeFound;
      this.purchasable = purchasable;
      this.itemStack = itemStack;
      if (!VALUES.contains(this)) {
         VALUES.add(this);
      }

      if (isEnable && !ENABLED.contains(this)) {
         ENABLED.add(this);
      }
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return ChatUtil.format(this.displayName);
   }

   public String getDisplayNameStripColor() {
      return ChatUtil.stripColor(this.displayName);
   }

   public GMaterial getMaterial() {
      return this.material;
   }

   public String getPermission() {
      return this.permission;
   }

   public int getMysteryDust() {
      return this.mysteryDust;
   }

   public Rarity getRarity() {
      return this.rarity;
   }

   public List<String> getLore() {
      return this.lore;
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }

   public boolean isEnabled() {
      return this.isEnable;
   }

   public boolean canBeFound() {
      return this.canBeFound;
   }

   public boolean isPurchasable() {
      return this.purchasable;
   }

   public static List<BannerType> enabled() {
      return ENABLED;
   }

   public static List<BannerType> values() {
      return VALUES;
   }

   public static void checkEnabled() {
      for (BannerType type : values()) {
         if (type.isEnabled() && !ENABLED.contains(type)) {
            ENABLED.add(type);
         }
      }
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static BannerType valueOf(String name) throws NullPointerException {
      for (BannerType type : values()) {
         if (type.getName().equalsIgnoreCase(name)) {
            return type;
         }
      }

      return null;
   }
}
