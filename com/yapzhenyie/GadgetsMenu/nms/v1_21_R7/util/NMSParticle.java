package com.yapzhenyie.GadgetsMenu.nms.v1_21_R7.util;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.HashMap;

public class NMSParticle implements INMSParticle {
   private static NMSParticle instance;
   private final HashMap<ParticleEffect, String> PARTICLE_MAPPING_LIST = new HashMap<>();

   private NMSParticle() {
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB_AMBIENT, "v");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_ANGRY, "a");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_CRACK, "b");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_DUST, "b");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BARRIER, "c");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_BUBBLE, "d");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CLOUD, "e");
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
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SONIC_BOOM, "C");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DUST, "D");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FIREWORKS_SPARK, "E");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_WAKE, "F");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLAME, "G");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CHERRY_LEAVES, "I");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_SOUL, "L");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE, "M");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE_POP, "N");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL_FIRE_FLAME, "O");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL, "P");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLASH, "Q");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_HAPPY, "R");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.COMPOSTER, "S");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.HEART, "T");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_INSTANT, "U");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ITEM_CRACK, "V");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SLIME, "Y");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWBALL, "aa");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_LARGE, "ab");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LAVA, "ac");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOWN_AURA, "ad");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NOTE, "ae");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_NORMAL, "af");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOW_SHOVEL, "af");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.PORTAL, "ag");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_DROP, "ah");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_NORMAL, "ai");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNEEZE, "ak");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPIT, "al");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SQUID_INK, "am");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SWEEP_ATTACK, "an");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOTEM, "ao");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SUSPENDED, "ap");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_SPLASH, "aq");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_WITCH, "ar");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_POP, "as");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CURRENT_DOWN, "at");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_COLUMN_UP, "au");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NAUTILUS, "av");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DOLPHIN, "aw");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_COSY_SMOKE, "ax");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_SIGNAL_SMOKE, "ay");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_HONEY, "az");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_HONEY, "aA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_HONEY, "aB");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_NECTAR, "aC");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_SPORE_BLOSSOM, "aD");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ASH, "aE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIMSON_SPORE, "aF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WARPED_SPORE, "aG");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPORE_BLOSSOM_AIR, "aH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_OBSIDIAN_TEAR, "aI");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_OBSIDIAN_TEAR, "aJ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_OBSIDIAN_TEAR, "aK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REVERSE_PORTAL, "aL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WHITE_ASH, "aM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMALL_FLAME, "aN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWFLAKE, "aO");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_LAVA, "aP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_LAVA, "aQ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_WATER, "aR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_WATER, "aS");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW_SQUID_INK, "aT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW, "aU");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_ON, "aV");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_OFF, "aW");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ELECTRIC_SPARK, "aX");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCRAPE, "aY");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SHRIEK, "aZ");
   }

   @Override
   public HashMap<ParticleEffect, String> getParticleMappingList() {
      return this.PARTICLE_MAPPING_LIST;
   }

   public static NMSParticle getInstance() {
      return instance == null ? (instance = new NMSParticle()) : instance;
   }
}
