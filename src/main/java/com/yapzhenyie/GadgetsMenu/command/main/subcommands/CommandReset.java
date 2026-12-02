package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandReset extends SubCommand {
   public CommandReset() {
      super(
         "/gmenu reset <all|cosmetic> <all|player>",
         "Reset active cosmetic.",
         null,
         "gadgetsmenu.commands.reset",
         new String[]{"reset", "remove", "unequip"},
         true
      );
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length >= 2 && args.length <= 3) {
         Player target = sender;
         if (args.length == 3) {
            target = sender.getServer().getPlayer(args[2]);
            if (args[2].equalsIgnoreCase("all")) {
               target = null;
            } else if (target == null || !target.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }
         }

         if (target != null) {
            this.resetCosmetic(sender, target, args[1]);
         } else {
            this.resetCosmeticForAllPlayers(sender, args[1]);
         }
      } else {
         CommandManager.printMessage(sender, new CommandReset());
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length != 3) {
         CommandManager.printMessage(sender, this);
         sender.sendMessage(ChatUtil.format("&bCosmetics&e: &c&lAll, Hat, Animated_Hat, Particle, Suit, Gadget, Pet, Morph, Banner, Emote, Cloak"));
      } else {
         Player target = sender.getServer().getPlayer(args[2]);
         if (args[2].equalsIgnoreCase("all")) {
            target = null;
         } else if (target == null || !target.isOnline()) {
            MessageType.PLAYER_NOT_FOUND.send(sender);
            return;
         }

         if (target != null) {
            this.resetCosmetic(sender, target, args[1]);
         } else {
            this.resetCosmeticForAllPlayers(sender, args[1]);
         }
      }
   }

   private void resetCosmetic(CommandSender sender, Player player, String cosmetic) {
      PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
      if (cosmetic.equalsIgnoreCase("all")) {
         MessageType.RESET_COSMETICS.send(player);
         pManager.unequipActiveCosmetics();
      } else if (cosmetic.equalsIgnoreCase("hat") || cosmetic.equalsIgnoreCase("hats")) {
         MessageType.RESET_HAT.send(player);
         pManager.unequipHat();
      } else if (cosmetic.equalsIgnoreCase("animatedhat")
         || cosmetic.equalsIgnoreCase("animated_hat")
         || cosmetic.equalsIgnoreCase("animatedhats")
         || cosmetic.equalsIgnoreCase("animated_hats")) {
         MessageType.RESET_ANIMATED_HAT.send(player);
         pManager.unequipAnimatedHat();
      } else if (cosmetic.equalsIgnoreCase("particle") || cosmetic.equalsIgnoreCase("particles")) {
         MessageType.RESET_PARTICLE.send(player);
         pManager.unequipParticle();
      } else if (cosmetic.equalsIgnoreCase("suit") || cosmetic.equalsIgnoreCase("suits")) {
         MessageType.RESET_SUIT.send(player);
         pManager.unequipSuit();
      } else if (cosmetic.equalsIgnoreCase("gadget") || cosmetic.equalsIgnoreCase("gadgets")) {
         MessageType.RESET_GADGET.send(player);
         pManager.unequipGadget();
      } else if (cosmetic.equalsIgnoreCase("pet") || cosmetic.equalsIgnoreCase("pets")) {
         MessageType.RESET_PET.send(player);
         pManager.unequipPet();
      } else if (cosmetic.equalsIgnoreCase("morph") || cosmetic.equalsIgnoreCase("morphs")) {
         MessageType.RESET_MORPH.send(player);
         pManager.unequipMorph();
      } else if (cosmetic.equalsIgnoreCase("banner") || cosmetic.equalsIgnoreCase("banners")) {
         MessageType.RESET_BANNER.send(player);
         pManager.unequipBanner();
      } else if (!cosmetic.equalsIgnoreCase("emote") && !cosmetic.equalsIgnoreCase("emotes")) {
         if (!cosmetic.equalsIgnoreCase("cloak") && !cosmetic.equalsIgnoreCase("cloaks")) {
            CommandManager.printMessage(sender, this);
            sender.sendMessage(ChatUtil.format("&bCosmetics&e: &c&lAll, Hat, Animated_Hat, Particle, Suit, Gadget, Pet, Morph, Banner, Emote, Cloak"));
            return;
         }

         MessageType.RESET_CLOAK.send(player);
         pManager.unequipCloak();
      } else {
         MessageType.RESET_EMOTE.send(player);
         pManager.unequipEmote();
      }

      MessageType.RESET_COMPLETED.send(sender);
   }

   private void resetCosmeticForAllPlayers(CommandSender sender, String cosmetic) {
      for (Player players : Bukkit.getOnlinePlayers()) {
         if (players.isOnline()) {
            PlayerManager pManager = GadgetsMenu.getPlayerManager(players);
            if (cosmetic.equalsIgnoreCase("all")) {
               MessageType.RESET_COSMETICS.send(players);
               pManager.unequipActiveCosmetics();
            } else if (cosmetic.equalsIgnoreCase("hat") || cosmetic.equalsIgnoreCase("hats")) {
               MessageType.RESET_HAT.send(players);
               pManager.unequipHat();
            } else if (cosmetic.equalsIgnoreCase("animatedhat")
               || cosmetic.equalsIgnoreCase("animated_hat")
               || cosmetic.equalsIgnoreCase("animatedhats")
               || cosmetic.equalsIgnoreCase("animated_hats")) {
               MessageType.RESET_ANIMATED_HAT.send(players);
               pManager.unequipAnimatedHat();
            } else if (cosmetic.equalsIgnoreCase("particle") || cosmetic.equalsIgnoreCase("particles")) {
               MessageType.RESET_PARTICLE.send(players);
               pManager.unequipParticle();
            } else if (cosmetic.equalsIgnoreCase("suit") || cosmetic.equalsIgnoreCase("suits")) {
               MessageType.RESET_SUIT.send(players);
               pManager.unequipSuit();
            } else if (cosmetic.equalsIgnoreCase("gadget") || cosmetic.equalsIgnoreCase("gadgets")) {
               MessageType.RESET_GADGET.send(players);
               pManager.unequipGadget();
            } else if (cosmetic.equalsIgnoreCase("pet") || cosmetic.equalsIgnoreCase("pets")) {
               MessageType.RESET_PET.send(players);
               pManager.unequipPet();
            } else if (cosmetic.equalsIgnoreCase("morph") || cosmetic.equalsIgnoreCase("morphs")) {
               MessageType.RESET_MORPH.send(players);
               pManager.unequipMorph();
            } else if (cosmetic.equalsIgnoreCase("banner") || cosmetic.equalsIgnoreCase("banners")) {
               MessageType.RESET_BANNER.send(players);
               pManager.unequipBanner();
            } else if (cosmetic.equalsIgnoreCase("emote") || cosmetic.equalsIgnoreCase("emotes")) {
               MessageType.RESET_EMOTE.send(players);
               pManager.unequipEmote();
            } else if (cosmetic.equalsIgnoreCase("cloak") || cosmetic.equalsIgnoreCase("cloaks")) {
               MessageType.RESET_CLOAK.send(players);
               pManager.unequipCloak();
            }
         }
      }

      String[] cosmetics = new String[]{
         "all",
         "hat",
         "hats",
         "animatedhat",
         "animatedhats",
         "animated_hat",
         "animated_hats",
         "particle",
         "particles",
         "suit",
         "suits",
         "gadget",
         "gadgets",
         "pet",
         "pets",
         "morph",
         "morphs",
         "banner",
         "banners",
         "emote",
         "emotes",
         "cloak",
         "cloaks"
      };

      for (String cos : cosmetics) {
         if (cos.equalsIgnoreCase(cosmetic)) {
            MessageType.RESET_COMPLETED.send(sender);
            return;
         }
      }

      CommandManager.printMessage(sender, this);
      sender.sendMessage(ChatUtil.format("&bCosmetics&e: &c&lAll, Hat, Animated_Hat, Particle, Suit, Gadget, Pet, Morph, Banner, Emote, Cloak"));
   }
}
