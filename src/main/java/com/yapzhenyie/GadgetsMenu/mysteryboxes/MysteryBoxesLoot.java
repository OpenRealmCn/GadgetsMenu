package com.yapzhenyie.GadgetsMenu.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerType;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteType;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated.AnimatedHatManager;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated.AnimatedHatType;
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
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils.Rarity;
import org.bukkit.entity.Player;

public class MysteryBoxesLoot {
   private Rarity rarity;
   private Category category;
   private String name;
   private String displayName = null;
   private String permission = null;
   private int mysteryDust;

   public MysteryBoxesLoot(Rarity rarity, Category category, String name) {
      this.rarity = rarity;
      this.category = category;
      this.name = name;
      if (this.category.equals(Category.HATS)) {
         HatType type = HatType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.ANIMATED_HATS)) {
         AnimatedHatType type = AnimatedHatType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.PARTICLES)) {
         ParticleType type = ParticleType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.SUITS)) {
         SuitEquipmentType type = SuitEquipmentType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else {
            SuitType suit = SuitType.valueOf(type.getGroup());
            if (suit.isEnabled() && type.canBeFound()) {
               this.displayName = type.getDisplayName();
               this.permission = type.getPermission();
               this.mysteryDust = type.getMysteryDust();
            }
         }
      } else if (this.category.equals(Category.GADGETS)) {
         GadgetType type = GadgetType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.PETS)) {
         PetType type = PetType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.MORPHS)) {
         MorphType type = MorphType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.BANNERS)) {
         BannerType type = BannerType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.EMOTES)) {
         EmoteType type = EmoteType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      } else if (this.category.equals(Category.CLOAKS)) {
         CloakType type = CloakType.valueOf(name);
         if (type == null) {
            this.displayName = null;
         } else if (type.isEnabled() && type.canBeFound()) {
            this.displayName = type.getDisplayName();
            this.permission = type.getPermission();
            this.mysteryDust = type.getMysteryDust();
         }
      }
   }

   public Rarity getRarity() {
      return this.rarity;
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

   public String getDisplayNameStripColor() {
      return this.displayName == null ? "Error" : ChatUtil.stripColor(this.displayName);
   }

   public String getPermission() {
      if (this.permission == null) {
         LoggerManager.warn(
            "This item($s) has been disabled, so player won't get the permission."
               .replace("$s", this.getRarity() + " " + this.getCategory() + " " + this.getName())
         );
         return null;
      } else {
         return this.permission;
      }
   }

   public int getMysteryDust() {
      return this.mysteryDust;
   }

   public void equip(Player player) {
      if (this.category.equals(Category.HATS)) {
         HatType type = HatType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            HatManager.equipHat(player, type);
         }
      } else if (this.category.equals(Category.HATS)) {
         AnimatedHatType type = AnimatedHatType.valueOf(this.name);
         if (type != null && type.isEnabled() && type.canBeFound()) {
            AnimatedHatManager.equipAnimatedHat(player, type);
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

   @Override
   public String toString() {
      return this.rarity.getName() + " %% " + this.category.getName() + " %% " + this.name;
   }
}
