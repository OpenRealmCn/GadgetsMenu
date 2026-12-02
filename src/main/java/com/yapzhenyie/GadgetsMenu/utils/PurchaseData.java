package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerType;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteType;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.cosmetics.particles.ParticleManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.particles.ParticleType;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitEquipmentType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.discount.ItemCostDiscount;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class PurchaseData {
   private Category category;
   private String name;
   private String displayName;
   private ItemCostDiscount discount;
   private int price;
   private String permission;
   private ItemStack showCaseItem;

   public void setData(Category category, String name, String displayName, ItemCostDiscount discount, int price, String permission) {
      this.category = category;
      this.name = name;
      this.displayName = ChatUtil.format(displayName);
      this.discount = discount;
      this.price = price;
      this.permission = permission;
      this.showCaseItem = null;
   }

   public void setData(Category category, String name, String displayName, ItemCostDiscount discount, int price, String permission, ItemStack showCaseItem) {
      this.category = category;
      this.name = name;
      this.displayName = ChatUtil.format(displayName);
      this.discount = discount;
      this.price = price;
      this.permission = permission;
      this.showCaseItem = showCaseItem;
   }

   public void setCategory(Category category) {
      this.category = category;
   }

   public void setName(String name) {
      this.name = name;
   }

   public void setDisplayName(String displayName) {
      this.displayName = ChatUtil.format(displayName);
   }

   public void setItemCostDiscount(ItemCostDiscount discount) {
      this.discount = discount;
   }

   public void setPrice(int price) {
      this.price = price;
   }

   public void setPermission(String permission) {
      this.permission = permission;
   }

   public void setShowCaseItem(ItemStack showCaseItem) {
      this.showCaseItem = showCaseItem;
   }

   public Category getCategory() {
      return this.category;
   }

   public String getName() {
      return this.name;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public ItemCostDiscount getItemCostDiscount() {
      return this.discount;
   }

   public int getPrice() {
      return this.discount != null ? this.discount.getPriceAfterDiscount(this.price) : this.price;
   }

   public String getPermission() {
      return this.permission;
   }

   public ItemStack getShowCaseItem() {
      return this.showCaseItem;
   }

   public void equip(Player player) {
      if (this.category.equals(Category.HATS)) {
         HatType type = HatType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            HatManager.equipHat(player, type);
         }
      } else if (this.category.equals(Category.PARTICLES)) {
         ParticleType type = ParticleType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            ParticleManager.equipParticle(player, type);
         }
      } else if (this.category.equals(Category.SUITS)) {
         SuitEquipmentType type = SuitEquipmentType.valueOf(this.name);
         if (type != null) {
            SuitType suit = SuitType.valueOf(type.getGroup());
            if (suit.isEnabled() && type.canBeFound()) {
               if (type.getArmorType() == EnumArmorType.HELMET) {
                  SuitManager.equipHelmet(player, type);
               } else if (type.getArmorType() == EnumArmorType.CHESTPLATE) {
                  SuitManager.equipChestplate(player, type);
               } else if (type.getArmorType() == EnumArmorType.LEGGINGS) {
                  SuitManager.equipLeggings(player, type);
               } else if (type.getArmorType() == EnumArmorType.BOOTS) {
                  SuitManager.equipBoots(player, type);
               }
            }
         }
      } else if (this.category.equals(Category.GADGETS)) {
         GadgetType type = GadgetType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            GadgetManager.equipGadget(player, type);
         }
      } else if (this.category.equals(Category.PETS)) {
         PetType type = PetType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            PetManager.equipPet(player, type);
         }
      } else if (this.category.equals(Category.MORPHS)) {
         MorphType type = MorphType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            MorphManager.equipMorph(player, type);
         }
      } else if (this.category.equals(Category.BANNERS)) {
         BannerType type = BannerType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            BannerManager.equipBanner(player, type);
         }
      } else if (this.category.equals(Category.EMOTES)) {
         EmoteType type = EmoteType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            EmoteManager.equipEmote(player, type);
         }
      } else if (this.category.equals(Category.CLOAKS)) {
         CloakType type = CloakType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            CloakManager.equipCloak(player, type);
         }
      }
   }

   public void reset() {
      this.category = null;
      this.name = null;
      this.displayName = null;
      this.price = 0;
      this.permission = null;
      this.showCaseItem = null;
   }

   @Override
   public String toString() {
      return this.category.getName() + ": " + this.name + ", " + ChatUtil.format(this.displayName) + ", " + this.price + ", " + this.permission;
   }
}
