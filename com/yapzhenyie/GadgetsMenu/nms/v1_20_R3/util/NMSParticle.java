package com.yapzhenyie.GadgetsMenu.nms.v1_20_R3.util;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.HashMap;

public class NMSParticle implements INMSParticle {
   private static NMSParticle instance;
   private final HashMap<ParticleEffect, String> PARTICLE_MAPPING_LIST = new HashMap<>();

   private NMSParticle() {
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB_AMBIENT, "a");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_ANGRY, "b");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_CRACK, "c");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_DUST, "c");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BARRIER, "d");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_BUBBLE, "e");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CLOUD, "f");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIT, "g");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DAMAGE_INDICATOR, "h");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRAGON_BREATH, "i");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIP_LAVA, "j");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_LAVA, "k");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_LAVA, "l");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIP_WATER, "m");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_WATER, "n");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REDSTONE, "o");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL, "q");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.MOB_APPEARANCE, "r");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIT_MAGIC, "s");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ENCHANTMENT_TABLE, "t");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.END_ROD, "u");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB, "v");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_HUGE, "w");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_LARGE, "x");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SONIC_BOOM, "A");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DUST, "B");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FIREWORKS_SPARK, "C");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_WAKE, "D");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLAME, "E");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CHERRY_LEAVES, "F");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_SOUL, "G");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE, "H");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE_POP, "I");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL_FIRE_FLAME, "J");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL, "K");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLASH, "L");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_HAPPY, "M");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.COMPOSTER, "N");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.HEART, "O");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_INSTANT, "P");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ITEM_CRACK, "Q");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SLIME, "s");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWBALL, "T");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_LARGE, "U");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LAVA, "V");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOWN_AURA, "W");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NOTE, "X");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_NORMAL, "Y");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOW_SHOVEL, "Y");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.PORTAL, "Z");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_DROP, "aa");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_NORMAL, "ab");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNEEZE, "ad");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPIT, "ae");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SQUID_INK, "af");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SWEEP_ATTACK, "ag");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOTEM, "ah");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SUSPENDED, "ai");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_SPLASH, "aj");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_WITCH, "ak");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_POP, "al");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CURRENT_DOWN, "am");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_COLUMN_UP, "an");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NAUTILUS, "ao");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DOLPHIN, "ap");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_COSY_SMOKE, "aq");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_SIGNAL_SMOKE, "ar");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_HONEY, "as");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_HONEY, "at");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_HONEY, "au");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_NECTAR, "av");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_SPORE_BLOSSOM, "aw");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ASH, "ax");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIMSON_SPORE, "ay");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WARPED_SPORE, "az");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPORE_BLOSSOM_AIR, "aA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_OBSIDIAN_TEAR, "aB");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_OBSIDIAN_TEAR, "aC");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_OBSIDIAN_TEAR, "aD");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REVERSE_PORTAL, "aE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WHITE_ASH, "aF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMALL_FLAME, "aG");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWFLAKE, "aH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_LAVA, "aI");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_LAVA, "aJ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_WATER, "aK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_WATER, "aL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW_SQUID_INK, "aM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW, "aN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_ON, "aO");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_OFF, "aP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ELECTRIC_SPARK, "aQ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCRAPE, "aR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SHRIEK, "aS");
   }

   @Override
   public HashMap<ParticleEffect, String> getParticleMappingList() {
      return this.PARTICLE_MAPPING_LIST;
   }

   public static NMSParticle getInstance() {
      return instance == null ? (instance = new NMSParticle()) : instance;
   }
}
