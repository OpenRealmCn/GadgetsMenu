package com.yapzhenyie.GadgetsMenu.nms.v1_20_R4.util;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.HashMap;

public class NMSParticle implements INMSParticle {
   private static NMSParticle instance;
   private final HashMap<ParticleEffect, String> PARTICLE_MAPPING_LIST = new HashMap<>();

   private NMSParticle() {
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB_AMBIENT, "u");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_ANGRY, "a");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_CRACK, "b");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_DUST, "b");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BARRIER, "c");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_BUBBLE, "d");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CLOUD, "e");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIT, "f");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DAMAGE_INDICATOR, "g");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRAGON_BREATH, "h");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIP_LAVA, "i");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_LAVA, "j");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_LAVA, "k");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIP_WATER, "l");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_WATER, "m");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REDSTONE, "n");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL, "p");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.MOB_APPEARANCE, "q");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIT_MAGIC, "r");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ENCHANTMENT_TABLE, "s");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.END_ROD, "t");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB, "u");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_HUGE, "v");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_LARGE, "w");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SONIC_BOOM, "B");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DUST, "C");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FIREWORKS_SPARK, "D");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_WAKE, "E");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLAME, "F");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CHERRY_LEAVES, "H");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_SOUL, "I");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE, "J");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE_POP, "K");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL_FIRE_FLAME, "L");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL, "M");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLASH, "N");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_HAPPY, "O");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.COMPOSTER, "P");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.HEART, "Q");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_INSTANT, "R");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ITEM_CRACK, "S");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SLIME, "U");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWBALL, "W");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_LARGE, "X");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LAVA, "Y");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOWN_AURA, "Z");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NOTE, "aa");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_NORMAL, "ab");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOW_SHOVEL, "ab");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.PORTAL, "ac");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_DROP, "ad");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_NORMAL, "ae");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNEEZE, "ag");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPIT, "ah");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SQUID_INK, "ai");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SWEEP_ATTACK, "aj");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOTEM, "ak");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SUSPENDED, "al");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_SPLASH, "am");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_WITCH, "an");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_POP, "ao");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CURRENT_DOWN, "ap");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_COLUMN_UP, "aq");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NAUTILUS, "ar");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DOLPHIN, "as");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_COSY_SMOKE, "at");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_SIGNAL_SMOKE, "au");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_HONEY, "av");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_HONEY, "aw");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_HONEY, "ax");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_NECTAR, "ay");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_SPORE_BLOSSOM, "az");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ASH, "aA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIMSON_SPORE, "aB");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WARPED_SPORE, "aC");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPORE_BLOSSOM_AIR, "aD");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_OBSIDIAN_TEAR, "aE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_OBSIDIAN_TEAR, "aF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_OBSIDIAN_TEAR, "aG");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REVERSE_PORTAL, "aH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WHITE_ASH, "aI");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMALL_FLAME, "aJ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWFLAKE, "aK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_LAVA, "aL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_LAVA, "aM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_WATER, "aN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_WATER, "aO");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW_SQUID_INK, "aP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW, "aQ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_ON, "aR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_OFF, "aS");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ELECTRIC_SPARK, "aT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCRAPE, "aU");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SHRIEK, "aV");
   }

   @Override
   public HashMap<ParticleEffect, String> getParticleMappingList() {
      return this.PARTICLE_MAPPING_LIST;
   }

   public static NMSParticle getInstance() {
      return instance == null ? (instance = new NMSParticle()) : instance;
   }
}
