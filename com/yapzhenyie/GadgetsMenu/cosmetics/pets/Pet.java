package com.yapzhenyie.GadgetsMenu.cosmetics.pets;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.player.PlayerManager;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.EnumPermission;
import com.yapzhenyie.GadgetsMenu.utils.HeadUtil;
import com.yapzhenyie.GadgetsMenu.utils.PermissionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import com.yapzhenyie.GadgetsMenu.utils.WorldUtils;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.EntityPet;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.GEntity;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.GEntityType;
import com.yapzhenyie.GadgetsMenu.utils.cosmetics.pets.types.GOcelotType;
import java.util.ArrayList;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Creature;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Horse.Color;
import org.bukkit.entity.Horse.Variant;
import org.bukkit.entity.Rabbit.Type;
import org.bukkit.entity.Skeleton.SkeletonType;
import org.bukkit.entity.Villager.Profession;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;

public class Pet implements Listener {
   public static ArrayList<Entity> entities = new ArrayList<>();
   private Entity entity;
   private UUID uuid;
   private PetType type;

   public Pet(UUID uuid, final PetType type) {
      this.type = type;
      if (type.isEnabled()) {
         if (uuid != null) {
            this.uuid = uuid;
            if (PermissionUtils.noPermission(this.getPlayer(), type.getPermission(), EnumPermission.PETS.getPermission(), true)) {
               GadgetsMenu.getPlayerManager(this.getPlayer()).unequipPet();
               return;
            }

            final PlayerManager pManager = GadgetsMenu.getPlayerManager(this.getPlayer());
            if (pManager.getCurrentPet() != null) {
               pManager.removePet();
            }

            if (this.entity != null && this.entity.isValid()) {
               this.entity.remove();
               this.entity = null;
            }

            GEntityType gEntityType = type.getEntityType();
            Entity pet = this.getPlayer()
               .getWorld()
               .spawnEntity(this.getPlayer().getLocation().clone().add(0.5, 0.25, 0.5), gEntityType.getGEntity().getEntityType());
            pet.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
            pet.setMetadata("GadgetsMenu-Pet", new FixedMetadataValue(GadgetsMenu.getInstance(), true));
            pet.setMetadata(this.getPlayer().getName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
            pet.setCustomNameVisible(true);

            try {
               pet.setCustomName(ChatUtil.format(pManager.getPetName()).replace("{PLAYER}", pManager.getName()));
            } catch (NullPointerException e) {
               pet.setCustomName(ChatUtil.format(pManager.getPetName()));
            }

            pet.setPassenger(null);
            ((Creature)pet).setRemoveWhenFarAway(false);
            ((Creature)pet).setCanPickupItems(false);
            ((LivingEntity)pet).getEquipment().clear();
            this.entity = pet;
            entities.add(pet);
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
               try {
                  pet.setGlowing(false);
                  pet.setInvulnerable(true);
               } catch (NoSuchMethodError var7) {
               }
            }

            if (EntityPet.canBreed(gEntityType.getGEntity().getEntityType())) {
               ((Ageable)pet).setBreed(false);
            }

            if (EntityPet.isTameable(gEntityType.getGEntity().getEntityType())
               && (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) || type != PetType.WILD_OCELOT && type != PetType.BABY_WILD_OCELOT)) {
               ((Tameable)pet).setTamed(true);
            }

            EntityPet.setAge(pet, gEntityType.getGEntity().getEntityType(), gEntityType.isBaby());
            this.set(gEntityType.getGEntity(), pet, gEntityType.getGEntity().getEntityType(), gEntityType);
            GadgetsMenu.getNMSManager().removePathfinders(pet);
            BukkitRunnable runnable = new BukkitRunnable() {
               public void run() {
                  try {
                     if (Pet.this.getPlayer() == null || !Pet.this.getPlayer().isOnline()) {
                        if (Pet.this.entity != null && Pet.this.entity.isValid()) {
                           Pet.this.entity.remove();
                           Pet.this.entity = null;
                        }

                        this.cancel();
                        return;
                     }

                     if (Pet.this.entity != null && !WorldUtils.isWorldEnabled(Pet.this.entity.getWorld())) {
                        pManager.removePet();
                        this.cancel();
                        return;
                     }

                     if (GadgetsMenu.getPlayerManager(Pet.this.getPlayer()).getCurrentPet() != null
                        && GadgetsMenu.getPlayerManager(Pet.this.getPlayer()).getCurrentPet().getType() == type) {
                        if (Pet.this.entity != null && Pet.this.entity.isValid()) {
                           GadgetsMenu.getNMSManager().followPlayer(Pet.this.getPlayer(), Pet.this.entity, type.getEntityType().getMoveSpeed());
                        }
                     } else {
                        if (Pet.this.entity != null && Pet.this.entity.isValid()) {
                           Pet.this.entity.remove();
                           Pet.this.entity = null;
                        }

                        this.cancel();
                     }
                  } catch (NullPointerException e) {
                     e.printStackTrace();
                     Pet.this.clear();
                     this.cancel();
                  }
               }
            };
            runnable.runTaskTimer(GadgetsMenu.getInstance(), 5L, 6L);
            pManager.setCurrentPet(this);
         }
      }
   }

   protected UUID getPlayerUUID() {
      return this.uuid;
   }

   public PetType getType() {
      return this.type;
   }

   public Entity getEntity() {
      return this.entity;
   }

   protected Player getPlayer() {
      return this.getPlayerUUID() == null ? null : Bukkit.getPlayer(this.getPlayerUUID());
   }

   public void clear() {
      GadgetsMenu.getPlayerManager(this.getPlayer()).setCurrentPet(null);

      try {
         HandlerList.unregisterAll(this);
      } catch (Exception e) {
         e.printStackTrace();
      }

      if (this.entity != null && this.entity.isValid()) {
         this.entity.remove();
         this.entity = null;
      }

      this.uuid = null;
   }

   public static void clearAll() {
      for (Entity entity : entities) {
         if (entity != null && !entity.isValid()) {
            entity.remove();
         }
      }

      entities.clear();
   }

   private void set(GEntity type, Entity pet, EntityType entityType, GEntityType gEntityType) {
      if (EntityPet.isCreeper(entityType) && gEntityType.getIsPowered()) {
         EntityPet.setCreeperPowered(pet, gEntityType.getIsPowered());
      }

      if (EntityPet.isHorse(entityType)) {
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
            EntityPet.setHorseVariant(pet, gEntityType.getVariant() == null ? Variant.HORSE : gEntityType.getVariant());
         }

         EntityPet.setHorseColor(pet, gEntityType.getHorseColor() == null ? Color.BROWN : gEntityType.getHorseColor());
      }

      if (EntityPet.isOcelot(type)) {
         EntityPet.setOcelotType(pet, gEntityType, gEntityType.getOcelotType() == null ? GOcelotType.BLACK_CAT : gEntityType.getOcelotType());
      }

      if (EntityPet.isRabbit(entityType)) {
         EntityPet.setRabbitType(pet, gEntityType.getRabbitType() == null ? Type.BLACK : gEntityType.getRabbitType());
      }

      if (EntityPet.isSheep(entityType)) {
         EntityPet.setSheepColor(pet, gEntityType.getDyeColor() == null ? DyeColor.WHITE : gEntityType.getDyeColor());
      }

      if (EntityPet.isSkeleton(entityType) && !VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
         EntityPet.setSkeletonType(pet, gEntityType.getSkeletonType() == null ? SkeletonType.NORMAL : gEntityType.getSkeletonType());
      }

      if (EntityPet.isVillager(entityType)) {
         EntityPet.setVillagerProfession(
            pet,
            gEntityType.getProfession() == null
               ? (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) ? Profession.valueOf("NONE") : Profession.valueOf("NORMAL"))
               : gEntityType.getProfession()
         );
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1)) {
            ((Villager)pet).setVillagerType(org.bukkit.entity.Villager.Type.PLAINS);
            ((Villager)pet).setProfession(Profession.FARMER);
         }
      }

      if (EntityPet.isZombie(entityType) && gEntityType.getProfession() != null) {
         EntityPet.setZombieProfession(pet, gEntityType.getProfession());
      }

      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1) && EntityPet.isLlama(entityType)) {
         EntityPet.setLlamaColor(pet, gEntityType.getLlamaColor());
      }

      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1) && EntityPet.isPanda(entityType)) {
         EntityPet.setPandaGene(pet, gEntityType.getPandaGene());
      }

      if (gEntityType == GEntityType.RED_LITTLE_HELPER) {
         try {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
               pet.setSilent(true);
            }
         } catch (NoSuchMethodError var11) {
         }

         EntityEquipment equipment = ((LivingEntity)pet).getEquipment();
         ItemStack helmet = skull("d88adb221c6ea4f4e8adba76ef84c2811a60844b4313fc923d1359bce51714ca");
         equipment.setHelmet(helmet);
         ItemStack chestplate = colorLeatherArmor(new ItemStack(Material.LEATHER_CHESTPLATE), org.bukkit.Color.RED);
         equipment.setChestplate(chestplate);
         ItemStack leggings = colorLeatherArmor(new ItemStack(Material.LEATHER_LEGGINGS), org.bukkit.Color.RED);
         equipment.setLeggings(leggings);
         ItemStack boots = colorLeatherArmor(new ItemStack(Material.LEATHER_BOOTS), org.bukkit.Color.RED);
         equipment.setBoots(boots);
      }

      if (gEntityType == GEntityType.GREEN_LITTLE_HELPER) {
         try {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
               pet.setSilent(true);
            }
         } catch (NoSuchMethodError var10) {
         }

         EntityEquipment equipment = ((LivingEntity)pet).getEquipment();
         ItemStack helmet = skull("d88adb221c6ea4f4e8adba76ef84c2811a60844b4313fc923d1359bce51714ca");
         equipment.setHelmet(helmet);
         ItemStack chestplate = colorLeatherArmor(new ItemStack(Material.LEATHER_CHESTPLATE), org.bukkit.Color.LIME);
         equipment.setChestplate(chestplate);
         ItemStack leggings = colorLeatherArmor(new ItemStack(Material.LEATHER_LEGGINGS), org.bukkit.Color.LIME);
         equipment.setLeggings(leggings);
         ItemStack boots = colorLeatherArmor(new ItemStack(Material.LEATHER_BOOTS), org.bukkit.Color.LIME);
         equipment.setBoots(boots);
      }
   }

   private static ItemStack colorLeatherArmor(ItemStack itemStack, org.bukkit.Color color) {
      LeatherArmorMeta itemMeta = (LeatherArmorMeta)itemStack.getItemMeta();
      itemMeta.setColor(color);
      itemStack.setItemMeta(itemMeta);
      return itemStack;
   }

   private static ItemStack skull(String url) {
      url = "http://textures.minecraft.net/texture/" + url;
      ItemStack head = new ItemStack(EnumMaterial.PLAYER_HEAD.getType(), 1, EnumMaterial.PLAYER_HEAD.getData());
      SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
      if (url.isEmpty()) {
         return head;
      }

      HeadUtil.formatSkull(skullMeta, url);
      head.setItemMeta(skullMeta);
      return head;
   }
}
