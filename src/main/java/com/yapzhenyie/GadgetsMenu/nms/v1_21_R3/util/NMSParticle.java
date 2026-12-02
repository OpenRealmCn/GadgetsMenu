package com.yapzhenyie.GadgetsMenu.nms.v1_21_R3.util;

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
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_SOUL, "J");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE, "K");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE_POP, "L");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL_FIRE_FLAME, "M");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL, "N");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLASH, "O");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_HAPPY, "P");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.COMPOSTER, "Q");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.HEART, "R");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_INSTANT, "S");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ITEM_CRACK, "T");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SLIME, "W");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWBALL, "Y");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_LARGE, "Z");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LAVA, "aa");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOWN_AURA, "ab");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NOTE, "ac");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_NORMAL, "ad");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOW_SHOVEL, "ad");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.PORTAL, "ae");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_DROP, "af");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_NORMAL, "ag");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNEEZE, "ai");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPIT, "aj");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SQUID_INK, "ak");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SWEEP_ATTACK, "al");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOTEM, "am");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SUSPENDED, "an");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_SPLASH, "ao");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_WITCH, "ap");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_POP, "aq");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CURRENT_DOWN, "ar");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_COLUMN_UP, "as");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NAUTILUS, "at");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DOLPHIN, "au");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_COSY_SMOKE, "av");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_SIGNAL_SMOKE, "aw");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_HONEY, "ax");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_HONEY, "ay");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_HONEY, "az");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_NECTAR, "aA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_SPORE_BLOSSOM, "aB");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ASH, "aC");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIMSON_SPORE, "aD");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WARPED_SPORE, "aE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPORE_BLOSSOM_AIR, "aF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_OBSIDIAN_TEAR, "aG");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_OBSIDIAN_TEAR, "aH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_OBSIDIAN_TEAR, "aI");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REVERSE_PORTAL, "aJ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WHITE_ASH, "aK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMALL_FLAME, "aL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWFLAKE, "aM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_LAVA, "aN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_LAVA, "aO");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_WATER, "aP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_WATER, "aQ");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW_SQUID_INK, "aR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW, "aS");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_ON, "aT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_OFF, "aU");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ELECTRIC_SPARK, "aV");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCRAPE, "aW");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SHRIEK, "aX");
   }

   @Override
   public HashMap<ParticleEffect, String> getParticleMappingList() {
      return this.PARTICLE_MAPPING_LIST;
   }

   public static NMSParticle getInstance() {
      return instance == null ? (instance = new NMSParticle()) : instance;
   }
}
