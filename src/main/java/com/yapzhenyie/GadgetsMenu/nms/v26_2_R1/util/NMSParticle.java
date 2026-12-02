package com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.util;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import java.util.HashMap;

public class NMSParticle implements INMSParticle {
   private static NMSParticle instance;
   private final HashMap<ParticleEffect, String> PARTICLE_MAPPING_LIST = new HashMap<>();

   private NMSParticle() {
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB_AMBIENT, "ENTITY_EFFECT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_ANGRY, "ANGRY_VILLAGER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_CRACK, "BLOCK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BLOCK_DUST, "BLOCK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BARRIER, "BLOCK_MARKER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_BUBBLE, "BUBBLE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CLOUD, "CLOUD");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIT, "CRIT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DAMAGE_INDICATOR, "DAMAGE_INDICATOR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRAGON_BREATH, "DRAGON_BREATH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIP_LAVA, "DRIPPING_LAVA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_LAVA, "FALLING_LAVA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_LAVA, "LANDING_LAVA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIP_WATER, "DRIPPING_WATER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_WATER, "FALLING_WATER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REDSTONE, "DUST");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL, "EFFECT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.MOB_APPEARANCE, "ELDER_GUARDIAN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIT_MAGIC, "ENCHANTED_HIT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ENCHANTMENT_TABLE, "ENCHANT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.END_ROD, "END_ROD");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_MOB, "ENTITY_EFFECT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_HUGE, "EXPLOSION_EMITTER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_LARGE, "EXPLOSION");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SONIC_BOOM, "SONIC_BOOM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DUST, "FALLING_DUST");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FIREWORKS_SPARK, "FIREWORK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_WAKE, "FISHING");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLAME, "FLAME");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CHERRY_LEAVES, "CHERRY_LEAVES");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_SOUL, "SCULK_SOUL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE, "SCULK_CHARGE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCULK_CHARGE_POP, "SCULK_CHARGE_POP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL_FIRE_FLAME, "SOUL_FIRE_FLAME");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SOUL, "SOUL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FLASH, "FLASH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.VILLAGER_HAPPY, "HAPPY_VILLAGER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.COMPOSTER, "COMPOSTER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.HEART, "HEART");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_INSTANT, "INSTANT_EFFECT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ITEM_CRACK, "ITEM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SLIME, "ITEM_SLIME");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWBALL, "ITEM_SNOWBALL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_LARGE, "LARGE_SMOKE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LAVA, "LAVA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOWN_AURA, "MYCELIUM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NOTE, "NOTE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.EXPLOSION_NORMAL, "POOF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOW_SHOVEL, "POOF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.PORTAL, "PORTAL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_DROP, "RAIN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMOKE_NORMAL, "SMOKE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNEEZE, "SNEEZE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPIT, "SPIT");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SQUID_INK, "SQUID_INK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SWEEP_ATTACK, "SWEEP_ATTACK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.TOTEM, "TOTEM_OF_UNDYING");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SUSPENDED, "UNDERWATER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WATER_SPLASH, "SPLASH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPELL_WITCH, "WITCH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_POP, "BUBBLE_POP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CURRENT_DOWN, "CURRENT_DOWN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.BUBBLE_COLUMN_UP, "BUBBLE_COLUMN_UP");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.NAUTILUS, "NAUTILUS");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DOLPHIN, "DOLPHIN");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_COSY_SMOKE, "CAMPFIRE_COSY_SMOKE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CAMPFIRE_SIGNAL_SMOKE, "CAMPFIRE_SIGNAL_SMOKE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_HONEY, "DRIPPING_HONEY");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_HONEY, "FALLING_HONEY");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_HONEY, "LANDING_HONEY");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_NECTAR, "FALLING_NECTAR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_SPORE_BLOSSOM, "FALLING_SPORE_BLOSSOM");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ASH, "ASH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.CRIMSON_SPORE, "CRIMSON_SPORE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WARPED_SPORE, "WARPED_SPORE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SPORE_BLOSSOM_AIR, "SPORE_BLOSSOM_AIR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_OBSIDIAN_TEAR, "DRIPPING_OBSIDIAN_TEAR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_OBSIDIAN_TEAR, "FALLING_OBSIDIAN_TEAR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.LANDING_OBSIDIAN_TEAR, "LANDING_OBSIDIAN_TEAR");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.REVERSE_PORTAL, "REVERSE_PORTAL");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WHITE_ASH, "WHITE_ASH");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SMALL_FLAME, "SMALL_FLAME");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SNOWFLAKE, "SNOWFLAKE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_LAVA, "DRIPPING_DRIPSTONE_LAVA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_LAVA, "FALLING_DRIPSTONE_LAVA");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.DRIPPING_DRIPSTONE_WATER, "DRIPPING_DRIPSTONE_WATER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.FALLING_DRIPSTONE_WATER, "FALLING_DRIPSTONE_WATER");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW_SQUID_INK, "GLOW_SQUID_INK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.GLOW, "GLOW");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_ON, "WAX_ON");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.WAX_OFF, "WAX_OFF");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.ELECTRIC_SPARK, "ELECTRIC_SPARK");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SCRAPE, "SCRAPE");
      this.PARTICLE_MAPPING_LIST.put(ParticleEffect.SHRIEK, "SHRIEK");
   }

   @Override
   public HashMap<ParticleEffect, String> getParticleMappingList() {
      return this.PARTICLE_MAPPING_LIST;
   }

   public static NMSParticle getInstance() {
      return instance == null ? (instance = new NMSParticle()) : instance;
   }
}
