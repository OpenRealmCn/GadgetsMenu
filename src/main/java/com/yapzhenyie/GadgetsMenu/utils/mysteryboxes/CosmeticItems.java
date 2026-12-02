package com.yapzhenyie.GadgetsMenu.utils.mysteryboxes;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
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
import com.yapzhenyie.GadgetsMenu.mysteryboxes.MysteryBoxesLoot;
import com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils.Rarity;
import java.util.ArrayList;

public class CosmeticItems {
   private static ArrayList<MysteryBoxesLoot> common = new ArrayList<>();
   private static ArrayList<MysteryBoxesLoot> rare = new ArrayList<>();
   private static ArrayList<MysteryBoxesLoot> epic = new ArrayList<>();
   private static ArrayList<MysteryBoxesLoot> legendary = new ArrayList<>();
   private Rarity rarity;

   public CosmeticItems(Rarity rarity) {
      this.rarity = rarity;
      if (this.rarity == null) {
         throw new IllegalArgumentException("The rarity cannot be null!");
      }
   }

   public static void loadItems() {
      if (Category.HATS.isEnabled() && Category.HATS.canBeFound()) {
         for (HatType type : HatType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.HATS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.HATS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.HATS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.HATS, type.getName()));
               }
            }
         }
      }

      if (Category.ANIMATED_HATS.isEnabled() && Category.ANIMATED_HATS.canBeFound()) {
         for (AnimatedHatType type : AnimatedHatType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.ANIMATED_HATS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.ANIMATED_HATS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.ANIMATED_HATS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.ANIMATED_HATS, type.getName()));
               }
            }
         }
      }

      if (Category.PARTICLES.isEnabled() && Category.PARTICLES.canBeFound()) {
         for (ParticleType type : ParticleType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.PARTICLES, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.PARTICLES, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.PARTICLES, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.PARTICLES, type.getName()));
               }
            }
         }
      }

      if (Category.SUITS.isEnabled() && Category.SUITS.canBeFound()) {
         for (SuitEquipmentType type : SuitEquipmentType.values()) {
            if (type.getType().isEnabled() && type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.SUITS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.SUITS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.SUITS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.SUITS, type.getName()));
               }
            }
         }
      }

      if (Category.GADGETS.isEnabled() && Category.GADGETS.canBeFound()) {
         for (GadgetType type : GadgetType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.GADGETS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.GADGETS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.GADGETS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.GADGETS, type.getName()));
               }
            }
         }
      }

      if (Category.PETS.isEnabled() && Category.PETS.canBeFound()) {
         for (PetType type : PetType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.PETS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.PETS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.PETS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.PETS, type.getName()));
               }
            }
         }
      }

      if (Category.MORPHS.isEnabled() && Category.MORPHS.canBeFound()) {
         for (MorphType type : MorphType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.MORPHS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.MORPHS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.MORPHS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.MORPHS, type.getName()));
               }
            }
         }
      }

      if (Category.BANNERS.isEnabled() && Category.BANNERS.canBeFound()) {
         for (BannerType type : BannerType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.BANNERS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.BANNERS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.BANNERS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.BANNERS, type.getName()));
               }
            }
         }
      }

      if (Category.EMOTES.isEnabled() && Category.EMOTES.canBeFound()) {
         for (EmoteType type : EmoteType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.EMOTES, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.EMOTES, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.EMOTES, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.EMOTES, type.getName()));
               }
            }
         }
      }

      if (Category.CLOAKS.isEnabled() && Category.CLOAKS.canBeFound()) {
         for (CloakType type : CloakType.enabled()) {
            if (type.canBeFound()) {
               if (type.getRarity() == Rarity.COMMON) {
                  common.add(new MysteryBoxesLoot(Rarity.COMMON, Category.CLOAKS, type.getName()));
               } else if (type.getRarity() == Rarity.RARE) {
                  rare.add(new MysteryBoxesLoot(Rarity.RARE, Category.CLOAKS, type.getName()));
               } else if (type.getRarity() == Rarity.EPIC) {
                  epic.add(new MysteryBoxesLoot(Rarity.EPIC, Category.CLOAKS, type.getName()));
               } else if (type.getRarity() == Rarity.LEGENDARY) {
                  legendary.add(new MysteryBoxesLoot(Rarity.LEGENDARY, Category.CLOAKS, type.getName()));
               }
            }
         }
      }
   }

   public MysteryBoxesLoot getRandomItem() {
      if (this.rarity == Rarity.COMMON) {
         int random = GadgetsMenu.random().nextInt(common.size());
         MysteryBoxesLoot loot = common.get(random);
         return loot == null ? new MysteryBoxesLoot(Rarity.COMMON, null, null) : loot;
      } else if (this.rarity == Rarity.RARE) {
         int random = GadgetsMenu.random().nextInt(rare.size());
         MysteryBoxesLoot loot = rare.get(random);
         return loot == null ? new MysteryBoxesLoot(Rarity.RARE, null, null) : loot;
      } else if (this.rarity == Rarity.EPIC) {
         int random = GadgetsMenu.random().nextInt(epic.size());
         MysteryBoxesLoot loot = epic.get(random);
         return loot == null ? new MysteryBoxesLoot(Rarity.EPIC, null, null) : loot;
      } else if (this.rarity == Rarity.LEGENDARY) {
         int random = GadgetsMenu.random().nextInt(legendary.size());
         MysteryBoxesLoot loot = legendary.get(random);
         return loot == null ? new MysteryBoxesLoot(Rarity.LEGENDARY, null, null) : loot;
      } else {
         return new MysteryBoxesLoot(this.rarity, null, null);
      }
   }
}
