package com.yapzhenyie.GadgetsMenu.command.main.subcommands;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.command.main.CommandManager;
import com.yapzhenyie.GadgetsMenu.command.main.SubCommand;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandStatus extends SubCommand {
   public CommandStatus() {
      super("/gmenu status <player>", "Check player's data.", null, "gadgetsmenu.commands.status", new String[]{"status", "check"}, true);
   }

   @Override
   protected void onCommandPlayer(Player sender, String[] args) {
      if (args.length != 1 && args.length != 2) {
         CommandManager.printMessage(sender, this);
      } else {
         Player targetPlayer = sender;
         if (args.length == 2) {
            targetPlayer = sender.getServer().getPlayer(args[1]);
            if (targetPlayer == null || !targetPlayer.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }
         }

         this.onCommand(sender, targetPlayer, args);
      }
   }

   @Override
   protected void onOtherCommandSender(CommandSender sender, String[] args) {
      if (args.length != 2) {
         CommandManager.printMessage(sender, this);
      } else {
         Player targetPlayer = null;
         if (args.length == 2) {
            targetPlayer = sender.getServer().getPlayer(args[1]);
            if (targetPlayer == null || !targetPlayer.isOnline()) {
               MessageType.PLAYER_NOT_FOUND.send(sender);
               return;
            }
         }

         this.onCommand(sender, targetPlayer, args);
      }
   }

   private void onCommand(CommandSender sender, Player targetPlayer, String[] args) {
      PlayerManager pManager = GadgetsMenu.getPlayerManager(targetPlayer);
      if (pManager != null) {
         sender.sendMessage(ChatUtil.format("&e---------------&fAbout: GadgetsMenu&e---------------"));
         sender.sendMessage(ChatUtil.format("&7Player Name: &b" + targetPlayer.getName()));
         sender.sendMessage(ChatUtil.format("&7UUID: &b" + pManager.getUUID().toString()));
         sender.sendMessage(ChatUtil.format("&7UID: &b" + (pManager.isLoaded() ? pManager.getUID() : MessageType.LOADING.setPlaceholders(sender))));
         sender.sendMessage(
            ChatUtil.format("&7Mystery Dust: &b" + (pManager.isLoaded() ? pManager.getMysteryDust() : MessageType.LOADING.setPlaceholders(sender)))
         );
         sender.sendMessage(
            ChatUtil.format("&7Mystery Boxes: &b" + (pManager.isLoaded() ? pManager.getMysteryBoxes() : MessageType.LOADING.setPlaceholders(sender)))
         );
         sender.sendMessage(ChatUtil.format("&7Gift Packs: &b" + (pManager.isLoaded() ? pManager.getGiftPacks() : MessageType.LOADING.setPlaceholders(sender))));
         sender.sendMessage(ChatUtil.format("&7Gifts sent: &b" + (pManager.isLoaded() ? pManager.getGiftSent() : MessageType.LOADING.setPlaceholders(sender))));
         sender.sendMessage(
            ChatUtil.format("&7Gifts received: &b" + (pManager.isLoaded() ? pManager.getGiftReceived() : MessageType.LOADING.setPlaceholders(sender)))
         );
         String equippedCosmetics = (pManager.getSelectedHat() != null ? pManager.getSelectedHat().getDisplayName() + ", " : "")
            + (pManager.getSelectedAnimatedHat() != null ? pManager.getSelectedAnimatedHat().getDisplayName() + ", " : "")
            + (pManager.getSelectedParticle() != null ? pManager.getSelectedParticle().getDisplayName() + "&b, " : "")
            + (
               pManager.getSelectedSuitEquipment().get(EnumArmorType.HELMET) != null
                  ? pManager.getSelectedSuitEquipment().get(EnumArmorType.HELMET).getDisplayName() + "&b, "
                  : ""
            )
            + (
               pManager.getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE) != null
                  ? pManager.getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE).getDisplayName() + "&b, "
                  : ""
            )
            + (
               pManager.getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS) != null
                  ? pManager.getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS).getDisplayName() + "&b, "
                  : ""
            )
            + (
               pManager.getSelectedSuitEquipment().get(EnumArmorType.BOOTS) != null
                  ? pManager.getSelectedSuitEquipment().get(EnumArmorType.BOOTS).getDisplayName() + "&b, "
                  : ""
            )
            + (pManager.getSelectedGadget() != null ? pManager.getSelectedGadget().getDisplayName() + "&b, " : "")
            + (pManager.getSelectedPet() != null ? pManager.getSelectedPet().getDisplayName() + "&b, " : "")
            + (pManager.getSelectedMorph() != null ? pManager.getSelectedMorph().getDisplayName() + "&b, " : "")
            + (pManager.getSelectedBanner() != null ? pManager.getSelectedBanner().getDisplayName() + "&b, " : "")
            + (pManager.getSelectedEmote() != null ? pManager.getSelectedEmote().getDisplayName() + "&b, " : "")
            + (pManager.getSelectedCloak() != null ? pManager.getSelectedCloak().getDisplayName() + "&b, " : "");
         if (equippedCosmetics.endsWith(", ")) {
            equippedCosmetics = equippedCosmetics.substring(0, equippedCosmetics.length() - 2);
         }

         if (equippedCosmetics.equals("")) {
            equippedCosmetics = MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(sender);
         }

         sender.sendMessage(
            ChatUtil.format("&7Equipped Cosmetics: &b" + (pManager.isLoaded() ? equippedCosmetics : MessageType.LOADING.setPlaceholders(sender)))
         );
         sender.sendMessage(
            ChatUtil.format(
               "&7Unlocked Cosmetics Items: &b"
                  + (pManager.isLoaded() ? pManager.getUnlockedTotalCosmeticItems() : MessageType.LOADING.setPlaceholders(sender))
            )
         );
      }
   }
}
