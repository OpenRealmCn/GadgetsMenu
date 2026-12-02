package com.yapzhenyie.GadgetsMenu.hook;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerType;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteType;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated.AnimatedHatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.cosmetics.particles.ParticleType;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumArmorType;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.StringUtils;
import com.yapzhenyie.GadgetsMenu.utils.mysteryvault.MysteryVaultManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class PlaceholderAPI extends PlaceholderExpansion {
   @NotNull
   public String getAuthor() {
      return "Yap Zhen Yie";
   }

   @NotNull
   public String getIdentifier() {
      return "gadgetsmenu";
   }

   @NotNull
   public String getVersion() {
      return "1.0.3";
   }

   public boolean persist() {
      return true;
   }

   public String onPlaceholderRequest(Player player, @NotNull String placeholder) {
      try {
         PlayerManager pManager = GadgetsMenu.getPlayerManager(player);
         if (pManager == null) {
            return MessageType.INVALID.setPlaceholders(player);
         }

         if (placeholder.equals("mystery_dust")) {
            return String.valueOf(pManager.getMysteryDust());
         }

         if (placeholder.equals("mystery_boxes")) {
            return String.valueOf(pManager.getMysteryBoxes());
         }

         if (placeholder.equals("pet_name")) {
            return String.valueOf(pManager.getPetName());
         }

         if (placeholder.equals("settings_bypasscooldown")) {
            return String.valueOf(pManager.isBypassCooldown() ? MessageType.ENABLED.setPlaceholders(player) : MessageType.DISABLED.setPlaceholders(player));
         }

         if (placeholder.equals("settings_selfmorphview")) {
            return String.valueOf(pManager.canSeeSelfMorph() ? MessageType.ENABLED.setPlaceholders(player) : MessageType.DISABLED.setPlaceholders(player));
         }

         if (placeholder.equals("unlocked_total")) {
            return String.valueOf(pManager.getUnlockedTotalCosmeticItems());
         }

         if (placeholder.equals("unlocked_hats")) {
            return String.valueOf(pManager.getUnlockedHats());
         }

         if (placeholder.equals("unlocked_animated_hats")) {
            return String.valueOf(pManager.getUnlockedAnimatedHats());
         }

         if (placeholder.equals("unlocked_particles")) {
            return String.valueOf(pManager.getUnlockedParticles());
         }

         if (placeholder.equals("unlocked_suits")) {
            return String.valueOf(pManager.getUnlockedSuits());
         }

         if (placeholder.equals("unlocked_gadgets")) {
            return String.valueOf(pManager.getUnlockedGadgets());
         }

         if (placeholder.equals("unlocked_pets")) {
            return String.valueOf(pManager.getUnlockedPets());
         }

         if (placeholder.equals("unlocked_morphs")) {
            return String.valueOf(pManager.getUnlockedMorphs());
         }

         if (placeholder.equals("unlocked_banners")) {
            return String.valueOf(pManager.getUnlockedBanners());
         }

         if (placeholder.equals("unlocked_emotes")) {
            return String.valueOf(pManager.getUnlockedEmotes());
         }

         if (placeholder.equals("unlocked_cloaks")) {
            return String.valueOf(pManager.getUnlockedCloaks());
         }

         if (placeholder.equals("locked_total")) {
            return String.valueOf(
               HatType.enabled().size()
                  + AnimatedHatType.enabled().size()
                  + ParticleType.enabled().size()
                  + SuitType.enabled().size() * 4
                  + GadgetType.enabled().size()
                  + PetType.enabled().size()
                  + MorphType.enabled().size()
                  + BannerType.enabled().size()
                  + EmoteType.enabled().size()
                  + CloakType.enabled().size()
                  - pManager.getUnlockedTotalCosmeticItems()
            );
         }

         if (placeholder.equals("locked_hats")) {
            return String.valueOf(HatType.enabled().size() - pManager.getUnlockedHats());
         }

         if (placeholder.equals("locked_animated_hats")) {
            return String.valueOf(AnimatedHatType.enabled().size() - pManager.getUnlockedAnimatedHats());
         }

         if (placeholder.equals("locked_particles")) {
            return String.valueOf(ParticleType.enabled().size() - pManager.getUnlockedParticles());
         }

         if (placeholder.equals("locked_suits")) {
            return String.valueOf(SuitType.enabled().size() * 4 - pManager.getUnlockedSuits());
         }

         if (placeholder.equals("locked_gadgets")) {
            return String.valueOf(GadgetType.enabled().size() - pManager.getUnlockedGadgets());
         }

         if (placeholder.equals("locked_pets")) {
            return String.valueOf(PetType.enabled().size() - pManager.getUnlockedPets());
         }

         if (placeholder.equals("locked_morphs")) {
            return String.valueOf(MorphType.enabled().size() - pManager.getUnlockedMorphs());
         }

         if (placeholder.equals("locked_banners")) {
            return String.valueOf(BannerType.enabled().size() - pManager.getUnlockedBanners());
         }

         if (placeholder.equals("locked_emotes")) {
            return String.valueOf(EmoteType.enabled().size() - pManager.getUnlockedEmotes());
         }

         if (placeholder.equals("locked_cloaks")) {
            return String.valueOf(CloakType.enabled().size() - pManager.getUnlockedCloaks());
         }

         if (placeholder.equals("total_size")) {
            return String.valueOf(
               HatType.enabled().size()
                  + AnimatedHatType.enabled().size()
                  + ParticleType.enabled().size()
                  + SuitType.enabled().size() * 4
                  + GadgetType.enabled().size()
                  + PetType.enabled().size()
                  + MorphType.enabled().size()
                  + BannerType.enabled().size()
                  + EmoteType.enabled().size()
                  + CloakType.enabled().size()
            );
         }

         if (placeholder.equals("hats_size")) {
            return String.valueOf(HatType.enabled().size());
         }

         if (placeholder.equals("animated_hats_size")) {
            return String.valueOf(AnimatedHatType.enabled().size());
         }

         if (placeholder.equals("particles_size")) {
            return String.valueOf(ParticleType.enabled().size());
         }

         if (placeholder.equals("suits_size")) {
            return String.valueOf(SuitType.enabled().size() * 4);
         }

         if (placeholder.equals("gadgets_size")) {
            return String.valueOf(GadgetType.enabled().size());
         }

         if (placeholder.equals("pets_size")) {
            return String.valueOf(PetType.enabled().size());
         }

         if (placeholder.equals("morphs_size")) {
            return String.valueOf(MorphType.enabled().size());
         }

         if (placeholder.equals("banners_size")) {
            return String.valueOf(BannerType.enabled().size());
         }

         if (placeholder.equals("emotes_size")) {
            return String.valueOf(EmoteType.enabled().size());
         }

         if (placeholder.equals("cloaks_size")) {
            return String.valueOf(CloakType.enabled().size());
         }

         if (placeholder.equals("unlocked_total_percentages")) {
            return String.valueOf(
               pManager.getUnlockedTotalCosmeticItems()
                  * 100
                  / (
                     HatType.enabled().size()
                        + AnimatedHatType.enabled().size()
                        + ParticleType.enabled().size()
                        + SuitType.enabled().size() * 4
                        + GadgetType.enabled().size()
                        + PetType.enabled().size()
                        + MorphType.enabled().size()
                        + BannerType.enabled().size()
                        + EmoteType.enabled().size()
                        + CloakType.enabled().size()
                  )
            );
         }

         if (placeholder.equals("unlocked_hats_percentages")) {
            return HatType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedHats() * 100 / HatType.enabled().size());
         }

         if (placeholder.equals("unlocked_animated_hats_percentages")) {
            return HatType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedAnimatedHats() * 100 / AnimatedHatType.enabled().size());
         }

         if (placeholder.equals("unlocked_particles_percentages")) {
            return ParticleType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedParticles() * 100 / ParticleType.enabled().size());
         }

         if (placeholder.equals("unlocked_suits_percentages")) {
            return SuitType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedSuits() * 100 / (SuitType.enabled().size() * 4));
         }

         if (placeholder.equals("unlocked_gadgets_percentages")) {
            return GadgetType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedGadgets() * 100 / GadgetType.enabled().size());
         }

         if (placeholder.equals("unlocked_pets_percentages")) {
            return PetType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedPets() * 100 / PetType.enabled().size());
         }

         if (placeholder.equals("unlocked_morphs_percentages")) {
            return MorphType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedMorphs() * 100 / MorphType.enabled().size());
         }

         if (placeholder.equals("unlocked_banners_percentages")) {
            return BannerType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedBanners() * 100 / BannerType.enabled().size());
         }

         if (placeholder.equals("unlocked_emotes_percentages")) {
            return EmoteType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedEmotes() * 100 / EmoteType.enabled().size());
         }

         if (placeholder.equals("unlocked_cloaks_percentages")) {
            return CloakType.enabled().size() == 0 ? "0" : String.valueOf(pManager.getUnlockedCloaks() * 100 / CloakType.enabled().size());
         }

         if (placeholder.equals("equipped_cosmetics")) {
            String equippedCosmetics = (pManager.getSelectedHat() != null ? pManager.getSelectedHat().getDisplayName() + "&b, " : "")
               + (pManager.getSelectedAnimatedHat() != null ? pManager.getSelectedAnimatedHat().getDisplayName() + "&b, " : "")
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
            if (equippedCosmetics.endsWith("&b, ")) {
               equippedCosmetics = equippedCosmetics.substring(0, equippedCosmetics.length() - 4);
            }

            if (equippedCosmetics.equals("")) {
               equippedCosmetics = MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player);
            }

            return String.valueOf(equippedCosmetics);
         } else {
            if (placeholder.equals("equipped_hat")) {
               return String.valueOf(
                  pManager.getSelectedHat() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedHat().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_animated_hat")) {
               return String.valueOf(
                  pManager.getSelectedAnimatedHat() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedAnimatedHat().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_particle")) {
               return String.valueOf(
                  pManager.getSelectedParticle() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedParticle().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_suit_helmet")) {
               return String.valueOf(
                  pManager.getSelectedSuitEquipment().get(EnumArmorType.HELMET) == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedSuitEquipment().get(EnumArmorType.HELMET).getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_suit_chestplate")) {
               return String.valueOf(
                  pManager.getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE) == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedSuitEquipment().get(EnumArmorType.CHESTPLATE).getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_suit_leggings")) {
               return String.valueOf(
                  pManager.getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS) == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedSuitEquipment().get(EnumArmorType.LEGGINGS).getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_suit_boots")) {
               return String.valueOf(
                  pManager.getSelectedSuitEquipment().get(EnumArmorType.BOOTS) == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedSuitEquipment().get(EnumArmorType.BOOTS).getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_gadget")) {
               return String.valueOf(
                  pManager.getSelectedGadget() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedGadget().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_pet")) {
               return String.valueOf(
                  pManager.getSelectedPet() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedPet().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_morph")) {
               return String.valueOf(
                  pManager.getSelectedMorph() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedMorph().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_banner")) {
               return String.valueOf(
                  pManager.getSelectedBanner() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedBanner().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_emote")) {
               return String.valueOf(
                  pManager.getSelectedEmote() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedEmote().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("equipped_cloak")) {
               return String.valueOf(
                  pManager.getSelectedCloak() == null
                     ? MessageType.NO_COSMETIC_EQUIPPED.setPlaceholders(player)
                     : pManager.getSelectedCloak().getDisplayNameStripColor()
               );
            }

            if (placeholder.equals("internal_mystery_vault_hologram")) {
               if (!pManager.isLoaded() || pManager.isOpeningMysteryBox()) {
                  return ChatUtil.format("&c");
               } else {
                  return pManager.getMysteryBoxes() == 0
                     ? MysteryVaultManager.getZeroMysteryBoxAvailableHologram()
                     : StringUtils.addPlaceholder(
                        MysteryVaultManager.getCurrentAvailableMysteryBoxesContent(), "{MYSTERY_BOXES}", String.valueOf(pManager.getMysteryBoxes())
                     );
               }
            } else {
               return null;
            }
         }
      } catch (NullPointerException e) {
         return "ERROR";
      }
   }
}
