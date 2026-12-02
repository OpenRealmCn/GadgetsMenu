package com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GOcelotType;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GPandaGene;
import org.bukkit.DyeColor;
import org.bukkit.entity.Cat;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Ocelot;
import org.bukkit.entity.Panda;
import org.bukkit.entity.Rabbit;
import org.bukkit.entity.Sheep;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.ZombieVillager;
import org.bukkit.entity.Horse.Color;
import org.bukkit.entity.Horse.Style;
import org.bukkit.entity.Horse.Variant;
import org.bukkit.entity.Rabbit.Type;
import org.bukkit.entity.Skeleton.SkeletonType;
import org.bukkit.entity.Villager.Profession;

public class EntityPet {
   public static boolean canBreed(EntityType entityType) {
      String[] types = new String[]{
         "Chicken",
         "Cow",
         "Donkey",
         "Horse",
         "Llama",
         "Mule",
         "Mushroom_Cow",
         "Ocelot",
         "Cat",
         "Pig",
         "Polar_Bear",
         "Rabbit",
         "Sheep",
         "Villager",
         "Wolf",
         "Zombie_Horse",
         "Panda"
      };

      for (String ent : types) {
         try {
            if (entityType == EntityType.valueOf(ent.toUpperCase())) {
               return true;
            }
         } catch (IllegalArgumentException e) {
         }
      }

      return false;
   }

   public static boolean isAgeable(EntityType entityType) {
      String[] types = new String[]{
         "Chicken",
         "Cow",
         "Donkey",
         "Horse",
         "Husk",
         "Llama",
         "Mule",
         "Mushroom_Cow",
         "Ocelot",
         "Cat",
         "Pig",
         "Pig_Zombie",
         "ZOMBIFIED_PIGLIN",
         "Polar_Bear",
         "Rabbit",
         "Sheep",
         "Villager",
         "Wolf",
         "Zombie",
         "Zombie_Horse",
         "Zombie_Villager",
         "Skeleton_Horse",
         "Panda"
      };

      for (String ent : types) {
         try {
            if (entityType == EntityType.valueOf(ent.toUpperCase())) {
               return true;
            }
         } catch (IllegalArgumentException e) {
         }
      }

      return false;
   }

   public static boolean isTameable(EntityType entityType) {
      String[] types = new String[]{"Donkey", "Horse", "Llama", "Mule", "Ocelot", "Cat", "Parrot", "Wolf", "Zombie_Horse"};

      for (String ent : types) {
         try {
            if (entityType == EntityType.valueOf(ent.toUpperCase())) {
               return true;
            }
         } catch (IllegalArgumentException e) {
         }
      }

      return false;
   }

   public static void setAge(Entity entity, EntityType entityType, boolean baby) {
      if (isAgeable(entityType)) {
         GadgetsMenu.getNMSManager().pet(entity).setBaby(baby);
      }
   }

   public static boolean isSizeAble(EntityType entityType) {
      return entityType == EntityType.SLIME || entityType == EntityType.MAGMA_CUBE;
   }

   public static boolean isCreeper(EntityType entityType) {
      return entityType == EntityType.CREEPER;
   }

   public static boolean isHorse(EntityType entityType) {
      return entityType == EntityType.HORSE;
   }

   public static boolean isOcelot(GEntity type) {
      return type == GEntity.OCELOT || type == GEntity.CAT;
   }

   public static boolean isRabbit(EntityType entityType) {
      return entityType == EntityType.RABBIT;
   }

   public static boolean isSheep(EntityType entityType) {
      return entityType == EntityType.SHEEP;
   }

   public static boolean isSkeleton(EntityType entityType) {
      return entityType == EntityType.SKELETON;
   }

   public static boolean isVillager(EntityType entityType) {
      return entityType == EntityType.VILLAGER;
   }

   public static boolean isZombie(EntityType entityType) {
      if (entityType == EntityType.ZOMBIE) {
         return true;
      }

      try {
         return entityType == EntityType.ZOMBIE_VILLAGER;
      } catch (NoSuchFieldError e) {
         return false;
      }
   }

   public static boolean isLlama(EntityType entityType) {
      try {
         return entityType == EntityType.LLAMA;
      } catch (NoSuchFieldError e) {
         return false;
      }
   }

   public static boolean isPanda(EntityType entityType) {
      try {
         return entityType == EntityType.PANDA;
      } catch (NoSuchFieldError e) {
         return false;
      }
   }

   public static DyeColor getColor(Entity entity, DyeColor dyeColor) {
      return ((Sheep)entity).getColor();
   }

   public static void setCreeperPowered(Entity entity, boolean arg0) {
      ((Creeper)entity).setPowered(arg0);
   }

   public static void setHorseColor(Entity entity, Color color) {
      ((Horse)entity).setColor(color);
      if (color != Color.WHITE) {
         ((Horse)entity).setStyle(Style.WHITEFIELD);
      }
   }

   public static void setLlamaColor(Entity entity, org.bukkit.entity.Llama.Color color) {
      ((Llama)entity).setColor(color);
      ((Llama)entity).setCarryingChest(false);
   }

   public static void setSheepColor(Entity entity, DyeColor dyeColor) {
      ((Sheep)entity).setColor(dyeColor);
   }

   public static void setWolfColor(Entity entity, DyeColor dyeColor) {
      ((Wolf)entity).setCollarColor(dyeColor);
   }

   public static void setHorseVariant(Entity entity, Variant variant) {
      if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
         ((Horse)entity).setVariant(variant);
      }
   }

   public static void setOcelotType(Entity entity, GEntityType entityType, GOcelotType type) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1)) {
         if (entityType != GEntityType.WILD_OCELOT && entityType != GEntityType.BABY_WILD_OCELOT) {
            ((Cat)entity).setCatType(type.getType());
         }
      } else {
         ((Ocelot)entity).setCatType(type.getDepracatedType());
      }
   }

   public static void setRabbitType(Entity entity, Type type) {
      ((Rabbit)entity).setRabbitType(type);
   }

   public static void setSkeletonType(Entity entity, SkeletonType skeletonType) {
      if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
         ((Skeleton)entity).setSkeletonType(skeletonType);
      }
   }

   public static void setVillagerProfession(Entity entity, Profession profession) {
      ((Villager)entity).setProfession(profession);
   }

   public static void setZombieProfession(Entity entity, Profession profession) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
         ((ZombieVillager)entity).setVillagerProfession(profession);
      } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         ((Zombie)entity).setVillagerProfession(profession);
      } else {
         ((Zombie)entity).setVillager(true);
      }
   }

   public static void setPandaGene(Entity entity, GPandaGene pandaGene) {
      ((Panda)entity).setMainGene(pandaGene.getGene());
   }

   public static boolean getPetNotWorking(EntityType entityType) {
      String[] test = new String[]{"Ghast", "Enderman", "Magma_Cube", "Ender_Dragon", "Wither", "Guardian", "Bat", "Squid"};

      for (String ent : test) {
         if (entityType == EntityType.valueOf(ent.toUpperCase())) {
            return true;
         }
      }

      return false;
   }
}
