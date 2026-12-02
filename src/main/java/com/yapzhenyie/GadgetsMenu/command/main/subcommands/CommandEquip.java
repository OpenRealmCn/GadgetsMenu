package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.cosmetics.Category;
import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerType;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteType;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated.AnimatedHatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.cosmetics.particles.ParticleType;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitEquipmentType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.GPlaceholder;
import com.yapzhenyie.GadgetsMenu.utils.placeholder.PlaceholderFactory;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandEquip extends SubCommand {
   public CommandEquip() {
      super(
         "/gmenu equip <cosmetic> <type> [player]",
         "Equip the cosmetic specified for the player.",
         null,
         "gadgetsmenu.commands.equip",
         new String[]{"equip"},
         false
      );
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length != 3 && args.length != 4) {
         CommandManager.printMessage(sender, this);
      } else {
         Player targetPlayer = sender;
         if (args.length == 4) {
            targetPlayer = sender.getServer().getPlayer(args[3]);
            if (targetPlayer == null || !targetPlayer.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }
         }

         if (!GadgetsMenu.getPlayerManager(targetPlayer).getCosmeticUsageStatus()) {
            MessageType.COSMETIC_USAGE_IS_DISABLED.send(sender);
         } else {
            this.onCommand(sender, targetPlayer, args);
         }
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length != 4) {
         CommandManager.printMessage(sender, this);
      } else {
         Player targetPlayer = sender.getServer().getPlayer(args[3]);
         if (targetPlayer == null || !targetPlayer.isOnline()) {
            MessageType.PLAYER_NOT_FOUND.send(sender);
         } else if (!GadgetsMenu.getPlayerManager(targetPlayer).getCosmeticUsageStatus()) {
            MessageType.COSMETIC_USAGE_IS_DISABLED.send(sender);
         } else {
            this.onCommand(sender, targetPlayer, args);
         }
      }
   }

   private void onCommand(CommandSender sender, Player targetPlayer, String[] args) {
      String[] cosmetics = new String[]{
         "hat",
         "animated_hat",
         "particle",
         "suit",
         "suitHelmet",
         "suitChestplate",
         "suitLeggings",
         "suitBoots",
         "gadget",
         "pet",
         "morph",
         "banner",
         "emote",
         "cloak"
      };
      String cosmeticType = "none";

      for (String cosmetic : cosmetics) {
         if (args[1].equalsIgnoreCase(cosmetic)) {
            cosmeticType = cosmetic;
         }
      }

      if (cosmeticType.equals("none")) {
         CommandManager.printMessage(sender, this);
         sender.sendMessage(
            ChatUtil.format(
               "&bCosmetics&e: &c&lHat, Animated_Hat, Particle, Suit, SuitHelmet, SuitChestplate, SuitLeggings, SuitBoots, Gadget, Pet, Morph, Banner, Emote, Cloak"
            )
         );
      } else {
         String type = args[2];
         switch (cosmeticType) {
            case "hat":
               if (!Category.HATS.isEnabled()) {
                  MessageType.HATS_ARE_DISABLED.send(sender);
                  return;
               }

               HatType hat = HatType.valueOf(type.replace("_", " "));
               if (hat == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "hat"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < HatType.enabled().size(); i++) {
                     types.append(HatType.enabled().get(i).toString().replace(" ", "_") + (i != HatType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bHat Types&e: &c" + types.toString()));
                  return;
               }

               if (!hat.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "hat"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, hat.getPermission(), EnumPermission.HATS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipHat(hat);
               targetPlayer.sendMessage(MessageType.SELECT_HAT.setPlaceholders(targetPlayer).replace("{HAT}", hat.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_HAT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{HAT}", hat.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "animated_hat":
               if (!Category.ANIMATED_HATS.isEnabled()) {
                  MessageType.ANIMATED_HATS_ARE_DISABLED.send(sender);
                  return;
               }

               AnimatedHatType animatedHat = AnimatedHatType.valueOf(type.replace("_", " "));
               if (animatedHat == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "animated hat"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < HatType.enabled().size(); i++) {
                     types.append(HatType.enabled().get(i).toString().replace(" ", "_") + (i != HatType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bAnimated Hat Types&e: &c" + types.toString()));
                  return;
               }

               if (!animatedHat.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "animated hat"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, animatedHat.getPermission(), EnumPermission.ANIMATED_HATS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipAnimatedHat(animatedHat);
               targetPlayer.sendMessage(
                  MessageType.SELECT_ANIMATED_HAT.setPlaceholders(targetPlayer).replace("{ANIMATED_HAT}", animatedHat.getDisplayNameStripColor())
               );
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_ANIMATED_HAT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{ANIMATED_HAT}", animatedHat.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "particle":
               if (!Category.PARTICLES.isEnabled()) {
                  MessageType.PARTICLES_ARE_DISABLED.send(sender);
                  return;
               }

               ParticleType particle = ParticleType.valueOf(type.replace("_", " "));
               if (particle == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "particle"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < ParticleType.enabled().size(); i++) {
                     types.append(ParticleType.enabled().get(i).toString().replace(" ", "_") + (i != ParticleType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bParticle Types&e: &c" + types.toString()));
                  return;
               }

               if (!particle.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "particle"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, particle.getPermission(), EnumPermission.PARTICLES.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipParticle(particle);
               targetPlayer.sendMessage(MessageType.SELECT_PARTICLE.setPlaceholders(targetPlayer).replace("{PARTICLE}", particle.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_PARTICLE_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{PARTICLE}", particle.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "suit":
               if (!Category.SUITS.isEnabled()) {
                  MessageType.SUITS_ARE_DISABLED.send(sender);
                  return;
               }

               SuitType suit = SuitType.valueOf(type.replace("_", " "));
               if (suit == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < SuitType.enabled().size(); i++) {
                     types.append(SuitType.enabled().get(i).toString().replace(" ", "_") + (i != SuitType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bSuit Types&e: &c" + types.toString()));
                  return;
               }

               if (!suit.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  return;
               }

               if (!PermissionUtils.hasAllSubPermissions(targetPlayer, EnumPermission.SUITS.getPermission(), suit.getPermissions(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipSuit(suit);
               targetPlayer.sendMessage(MessageType.SELECT_SUIT.setPlaceholders(targetPlayer).replace("{SUIT}", suit.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_SUIT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{SUIT}", suit.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "suitHelmet":
               if (!Category.SUITS.isEnabled()) {
                  MessageType.SUITS_ARE_DISABLED.send(sender);
                  return;
               }

               SuitType suitHelmet = SuitType.valueOf(type.replace("_Helmet", "").replace("_", " "));
               if (suitHelmet == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < SuitType.enabled().size(); i++) {
                     types.append(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Helmet" + (i != SuitType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bSuit Helmet Types&e: &c" + types.toString()));
                  return;
               }

               if (!suitHelmet.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  return;
               }

               SuitEquipmentType helmet = SuitEquipmentType.valueOf(suitHelmet + " Helmet");
               if (PermissionUtils.noPermission(targetPlayer, helmet.getPermission(), EnumPermission.SUITS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipSuitEquipment(EnumArmorType.HELMET, helmet);
               targetPlayer.sendMessage(MessageType.SELECT_SUIT.setPlaceholders(targetPlayer).replace("{SUIT}", helmet.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_SUIT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{SUIT}", helmet.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "suitChestplate":
               if (!Category.SUITS.isEnabled()) {
                  MessageType.SUITS_ARE_DISABLED.send(sender);
                  return;
               }

               SuitType suitChestplate = SuitType.valueOf(type.replace("_Chestplate", "").replace("_", " "));
               if (suitChestplate == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < SuitType.enabled().size(); i++) {
                     types.append(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Chestplate" + (i != SuitType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bSuit Chestplate Types&e: &c" + types.toString()));
                  return;
               }

               if (!suitChestplate.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  return;
               }

               SuitEquipmentType chestplate = SuitEquipmentType.valueOf(suitChestplate + " Chestplate");
               if (PermissionUtils.noPermission(targetPlayer, chestplate.getPermission(), EnumPermission.SUITS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipSuitEquipment(EnumArmorType.CHESTPLATE, chestplate);
               targetPlayer.sendMessage(MessageType.SELECT_SUIT.setPlaceholders(targetPlayer).replace("{SUIT}", chestplate.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_SUIT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{SUIT}", chestplate.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "suitLeggings":
               if (!Category.SUITS.isEnabled()) {
                  MessageType.SUITS_ARE_DISABLED.send(sender);
                  return;
               }

               SuitType suitLeggings = SuitType.valueOf(type.replace("_Leggings", "").replace("_", " "));
               if (suitLeggings == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < SuitType.enabled().size(); i++) {
                     types.append(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Leggings" + (i != SuitType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bSuit Leggings Types&e: &c" + types.toString()));
                  return;
               }

               if (!suitLeggings.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  return;
               }

               SuitEquipmentType leggings = SuitEquipmentType.valueOf(suitLeggings + " Leggings");
               if (PermissionUtils.noPermission(targetPlayer, leggings.getPermission(), EnumPermission.SUITS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipSuitEquipment(EnumArmorType.LEGGINGS, leggings);
               targetPlayer.sendMessage(MessageType.SELECT_SUIT.setPlaceholders(targetPlayer).replace("{SUIT}", leggings.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_SUIT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{SUIT}", leggings.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "suitBoots":
               if (!Category.SUITS.isEnabled()) {
                  MessageType.SUITS_ARE_DISABLED.send(sender);
                  return;
               }

               SuitType suitBoots = SuitType.valueOf(type.replace("_Boots", "").replace("_", " "));
               if (suitBoots == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < SuitType.enabled().size(); i++) {
                     types.append(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Boots" + (i != SuitType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bSuit Boots Types&e: &c" + types.toString()));
                  return;
               }

               if (!suitBoots.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "suit"));
                  return;
               }

               SuitEquipmentType boots = SuitEquipmentType.valueOf(suitBoots + " Boots");
               if (PermissionUtils.noPermission(targetPlayer, boots.getPermission(), EnumPermission.SUITS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipSuitEquipment(EnumArmorType.BOOTS, boots);
               targetPlayer.sendMessage(MessageType.SELECT_SUIT.setPlaceholders(targetPlayer).replace("{SUIT}", boots.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_SUIT_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{SUIT}", boots.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "gadget":
               if (!Category.GADGETS.isEnabled()) {
                  MessageType.GADGETS_ARE_DISABLED.send(sender);
                  return;
               }

               GadgetType gadget = GadgetType.valueOf(type.replace("_", " "));
               if (gadget == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "gadget"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < GadgetType.enabled().size(); i++) {
                     types.append(GadgetType.enabled().get(i).toString().replace(" ", "_") + (i != GadgetType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bGadget Types&e: &c" + types.toString()));
                  return;
               }

               if (!gadget.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "gadget"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, gadget.getPermission(), EnumPermission.GADGETS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipGadget(gadget);
               targetPlayer.sendMessage(MessageType.SELECT_GADGET.setPlaceholders(targetPlayer).replace("{GADGET}", gadget.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_GADGET_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{GADGET}", gadget.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "pet":
               if (!Category.PETS.isEnabled()) {
                  MessageType.PETS_ARE_DISABLED.send(sender);
                  return;
               }

               PetType pet = PetType.valueOf(type.replace("_", " "));
               if (pet == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "pet"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < PetType.enabled().size(); i++) {
                     types.append(PetType.enabled().get(i).toString().replace(" ", "_") + (i != PetType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bPet Types&e: &c" + types.toString()));
                  return;
               }

               if (!pet.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "pet"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, pet.getPermission(), EnumPermission.PETS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipPet(pet);
               targetPlayer.sendMessage(MessageType.SELECT_PET.setPlaceholders(targetPlayer).replace("{PET}", pet.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_PET_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{PET}", pet.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "morph":
               if (!Category.MORPHS.isEnabled()) {
                  MessageType.MORPHS_ARE_DISABLED.send(sender);
                  return;
               }

               MorphType morph = MorphType.valueOf(type.replace("_", " "));
               if (morph == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "morph"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < MorphType.enabled().size(); i++) {
                     types.append(MorphType.enabled().get(i).toString().replace(" ", "_") + (i != MorphType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bMorph Types&e: &c" + types.toString()));
                  return;
               }

               if (!morph.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "morph"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, morph.getPermission(), EnumPermission.MORPHS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipMorph(morph);
               targetPlayer.sendMessage(MessageType.SELECT_MORPH.setPlaceholders(targetPlayer).replace("{MORPH}", morph.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_MORPH_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{MORPH}", morph.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "banner":
               if (!Category.BANNERS.isEnabled()) {
                  MessageType.BANNERS_ARE_DISABLED.send(sender);
                  return;
               }

               BannerType banner = BannerType.valueOf(type.replace("_", " "));
               if (banner == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "banner"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < BannerType.enabled().size(); i++) {
                     types.append(BannerType.enabled().get(i).toString().replace(" ", "_") + (i != BannerType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bBanner Types&e: &c" + types.toString()));
                  return;
               }

               if (!banner.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "banner"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, banner.getPermission(), EnumPermission.BANNERS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipBanner(banner);
               targetPlayer.sendMessage(MessageType.SELECT_BANNER.setPlaceholders(targetPlayer).replace("{BANNER}", banner.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_BANNER_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{BANNER}", banner.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "emote":
               if (!Category.EMOTES.isEnabled()) {
                  MessageType.EMOTES_ARE_DISABLED.send(sender);
                  return;
               }

               EmoteType emote = EmoteType.valueOf(type.replace("_", " "));
               if (emote == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "emote"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < EmoteType.enabled().size(); i++) {
                     types.append(EmoteType.enabled().get(i).toString().replace(" ", "_") + (i != EmoteType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bEmote Types&e: &c" + types.toString()));
                  return;
               }

               if (!emote.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "emote"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, emote.getPermission(), EnumPermission.EMOTES.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipEmote(emote);
               targetPlayer.sendMessage(MessageType.SELECT_EMOTE.setPlaceholders(targetPlayer).replace("{EMOTE}", emote.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_EMOTE_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{EMOTE}", emote.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
               break;
            case "cloak":
               if (!Category.CLOAKS.isEnabled()) {
                  MessageType.CLOAKS_ARE_DISABLED.send(sender);
                  return;
               }

               CloakType cloak = CloakType.valueOf(type.replace("_", " "));
               if (cloak == null) {
                  sender.sendMessage(MessageType.INVALID_TYPE.setPlaceholders(sender).replace("{TYPE}", "cloak"));
                  StringBuilder types = new StringBuilder();

                  for (int i = 0; i < CloakType.enabled().size(); i++) {
                     types.append(CloakType.enabled().get(i).toString().replace(" ", "_") + (i != CloakType.enabled().size() - 1 ? "&f, &c" : ""));
                  }

                  sender.sendMessage(ChatUtil.format("&bCloak Types&e: &c" + types.toString()));
                  return;
               }

               if (!cloak.isEnabled()) {
                  sender.sendMessage(MessageType.TYPE_IS_NOT_ENABLED.setPlaceholders(sender).replace("{TYPE}", "cloak"));
                  return;
               }

               if (PermissionUtils.noPermission(targetPlayer, cloak.getPermission(), EnumPermission.CLOAKS.getPermission(), false)) {
                  sender.sendMessage(
                     new PlaceholderFactory(targetPlayer, MessageType.TARGET_PLAYER_NO_PERMISSION.setPlaceholders(sender))
                        .replace(GPlaceholder.PLAYER)
                        .getResult()
                  );
                  return;
               }

               GadgetsMenu.getPlayerManager(targetPlayer).equipCloak(cloak);
               targetPlayer.sendMessage(MessageType.SELECT_CLOAK.setPlaceholders(targetPlayer).replace("{CLOAK}", cloak.getDisplayNameStripColor()));
               if (sender != targetPlayer) {
                  sender.sendMessage(
                     MessageType.EQUIP_CLOAK_FOR_PLAYER
                        .setPlaceholders(sender)
                        .replace("{CLOAK}", cloak.getDisplayNameStripColor())
                        .replace("{PLAYER}", targetPlayer.getName())
                  );
               }
         }
      }
   }
}
