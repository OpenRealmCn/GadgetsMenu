package com.yapzhenyie.GadgetsMenu.utils;

public enum EnumPermission {
   ALL("gadgetsmenu.*"),
   ALL_MYSTERY_VAULT_ANIMATIONS("gadgetsmenu.animations.*"),
   ALL_COMMANDS("gadgetsmenu.commands.*"),
   ITEM_COST_DISCOUNT("gadgetsmenu.discount.*"),
   RANDOM_MYSTERY_VAULT_ANIMATIONS("gadgetsmenu.animations.random"),
   AUTO_EQUIP_AFTER_PURCHASE("gadgetsmenu.autoequip.purchase"),
   AUTO_EQUIP_ON_LOOT_FOUND("gadgetsmenu.autoequip.foundloot"),
   COMMAND_CHECK_UPDATE("gadgetsmenu.commands.checkupdate"),
   MENU_SELECTOR("gadgetsmenu.menuselector"),
   OPEN_ALL_MYSTERY_BOXES("gadgetsmenu.mysteryboxes.open.*"),
   RENAME_PET("gadgetsmenu.commands.namepet"),
   BYPASS_COOLDOWN("gadgetsmenu.cooldown.bypass"),
   BYPASS_DISCOBALL_DURATION("gadgetsmenu.bypassduration.discoball"),
   BYPASS_DJ_BOOTH_DURATION("gadgetsmenu.bypassduration.djbooth"),
   COMMAND_ATTRIBUTE(".attr", true),
   OPEN_MULTIPLE_BOXES("gadgetsmenu.multipleboxes.*"),
   OPEN_20_BOXES("gadgetsmenu.multipleboxes.20"),
   OPEN_50_BOXES("gadgetsmenu.multipleboxes.50"),
   OPEN_250_BOXES("gadgetsmenu.multipleboxes.250"),
   BYPASS_COSMETICS_IN_REGION("gadgetsmenu.bypassregion.*"),
   BYPASS_HAT_IN_REGION("gadgetsmenu.bypassregion.hat"),
   BYPASS_PARTICLE_IN_REGION("gadgetsmenu.bypassregion.particle"),
   BYPASS_SUIT_IN_REGION("gadgetsmenu.bypassregion.suit"),
   BYPASS_GADGET_IN_REGION("gadgetsmenu.bypassregion.gadget"),
   BYPASS_PET_IN_REGION("gadgetsmenu.bypassregion.pet"),
   BYPASS_MORPH_IN_REGION("gadgetsmenu.bypassregion.morph"),
   BYPASS_BANNER_IN_REGION("gadgetsmenu.bypassregion.banner"),
   BYPASS_EMOTE_IN_REGION("gadgetsmenu.bypassregion.emote"),
   BYPASS_CLOAK_IN_REGION("gadgetsmenu.bypassregion.cloak"),
   HATS("gadgetsmenu.hats.*"),
   ANIMATED_HATS("gadgetsmenu.animatedhats.*"),
   PARTICLES("gadgetsmenu.particles.*"),
   SUITS("gadgetsmenu.suits.*"),
   GADGETS("gadgetsmenu.gadgets.*"),
   PETS("gadgetsmenu.pets.*"),
   MORPHS("gadgetsmenu.morphs.*"),
   BANNERS("gadgetsmenu.banners.*"),
   EMOTES("gadgetsmenu.emotes.*"),
   CLOAKS("gadgetsmenu.cloaks.*");

   private final String permission;
   private final boolean isPartialPerm;

   EnumPermission(String permission, boolean isPartialPerm) {
      this.permission = permission;
      this.isPartialPerm = isPartialPerm;
   }

   EnumPermission(String permission) {
      this(permission, false);
   }

   public String getPermission() {
      return this.permission;
   }

   public boolean isPartialPerm() {
      return this.isPartialPerm;
   }

   public String combinePermission(String permissionPrefix) {
      return permissionPrefix + this.permission;
   }
}
