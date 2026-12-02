package com.yapzhenyie.GadgetsMenu.nms.v26_2_R1;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.nms.NMSManager;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.ArmorStandSlot;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.IJSONMessage;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.PetUtils;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSEntityBase;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.armorstand.ArmorStandFollower;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.armorstand.EntityNMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.pathfinders.PathfinderGoalPanic;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.pets.Pathfinder;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.pets.PetUtilsImpl;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.pets.PlayerFollower;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.util.NMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.EnumPotion;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import net.minecraft.network.protocol.game.ClientboundOpenBookPacket;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDismountEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;

public class NMSManagerImpl implements NMSManager {
   @Override
   public void removePathfinders(Entity entity) {
      Pathfinder.removePathfinders(entity);
   }

   @Override
   public void followPlayer(Player player, Entity entity, double speed) {
      PlayerFollower.followPlayer(player, entity, speed);
   }

   @Override
   public void makeEntityPanic(Entity entity) {
      try {
         Mob insentient = (Mob)((CraftEntity)entity).getHandle();
         if (VersionManager.isPaperServer()) {
            Field goalSelectorField = Mob.class.getDeclaredField("goalSelector");
            goalSelectorField.setAccessible(true);
            GoalSelector goalSelector = (GoalSelector)goalSelectorField.get(insentient);
            goalSelector.addGoal(3, new PathfinderGoalPanic((PathfinderMob)insentient, 1.5));
         } else {
            insentient.goalSelector.addGoal(3, new PathfinderGoalPanic((PathfinderMob)insentient, 1.5));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   @Override
   public void setPassenger(Player player, Player passenger) {
      player.setPassenger(passenger);
      ClientboundSetPassengersPacket packet = new ClientboundSetPassengersPacket(((CraftPlayer)player).getHandle());

      for (Player p : Bukkit.getOnlinePlayers()) {
         ((CraftPlayer)p).getHandle().connection.send(packet);
      }
   }

   @Override
   public void leaveVehicle(Player player) {
      if (player.getPassenger() instanceof CraftPlayer) {
         player.getPassenger().leaveVehicle();
         ClientboundSetPassengersPacket packet = new ClientboundSetPassengersPacket(((CraftPlayer)player).getHandle());

         for (Player p : Bukkit.getOnlinePlayers()) {
            ((CraftPlayer)p).getHandle().connection.send(packet);
         }
      }
   }

   @Override
   public void passengerDismount(Object event) {
      if (((EntityDismountEvent)event).getDismounted() instanceof CraftPlayer dismounted) {
         dismounted.setPassenger(null);
         Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), () -> {
            ClientboundSetPassengersPacket packet = new ClientboundSetPassengersPacket(dismounted.getHandle());

            for (Player p : Bukkit.getOnlinePlayers()) {
               ((CraftPlayer)p).getHandle().connection.send(packet);
            }
         }, 2L);
      }
   }

   @Override
   public PetUtils pet(Entity entity) {
      return new PetUtilsImpl(entity);
   }

   @Override
   public void sendActionbarMessage(Player player, String message) {
      player.spigot().sendMessage(ChatMessageType.ACTION_BAR, new TextComponent(ChatUtil.format(message)));
   }

   @Override
   public IJSONMessage newJSONMessage(String text) {
      return new JSONMessage(text);
   }

   @Override
   public ItemStack getPotionFromId(ItemStack itemStack, GMaterial material) {
      if (material.getEnumMaterial() != EnumMaterial.POTION
         && material.getEnumMaterial() != EnumMaterial.SPLASH_POTION
         && material.getEnumMaterial() != EnumMaterial.LINGERING_POTION) {
         return itemStack;
      }

      PotionMeta pm = (PotionMeta)itemStack.getItemMeta();
      EnumPotion ePotion = EnumPotion.valueOfMaterialData(material.getData());
      if (ePotion.getPotionType().getEffectType() != null) {
         pm.addCustomEffect(new PotionEffect(ePotion.getPotionType().getEffectType(), 160, ePotion.isStrong() ? 2 : (ePotion.isExtend() ? 1 : 0)), true);
      }

      itemStack.setItemMeta(pm);
      return itemStack;
   }

   @Override
   public NMSArmorStand spawnNMSArmorStand(World world, double x, double y, double z, String displayName) {
      ServerLevel nmsWorld = ((CraftWorld)world).getHandle();
      CraftHologram craftHologram = new CraftHologram(new Location(world, x, y, z));
      EntityNMSArmorStand invisibleArmorStand = new EntityNMSArmorStand(nmsWorld, craftHologram);
      invisibleArmorStand.setLocationNMS(x, y, z);
      if (displayName != null && !displayName.isEmpty()) {
         invisibleArmorStand.setCustomNameNMS(ChatUtil.format(displayName));
      }

      craftHologram.setNMSNameable(invisibleArmorStand);
      invisibleArmorStand.getBukkitEntity().setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      if (!this.addEntityToWorld(nmsWorld, invisibleArmorStand)) {
         LoggerManager.printLog(LoggerManager.LogLevel.WARNING, "Could not spawn mystery vault hologram!");
      }

      return invisibleArmorStand;
   }

   @Override
   public NMSArmorStand spawnNMSArmorStandFollower(
      World world, double x, double y, double z, Player follower, double additionY, String displayName, ArmorStandSlot itemSlot, ItemStack itemStack
   ) {
      ServerLevel nmsWorld = ((CraftWorld)world).getHandle();
      ArmorStandFollower armorStandFollower = new ArmorStandFollower(nmsWorld, follower);
      armorStandFollower.setLocationNMS(x, y, z);
      armorStandFollower.setAdditionY(additionY);
      if (itemSlot != null && itemStack != null) {
         armorStandFollower.setSlotNMS((EquipmentSlot)itemSlot.to1_9AndAboveFormat(), CraftItemStack.asNMSCopy(itemStack));
      }

      if (displayName != null && !displayName.isEmpty()) {
         armorStandFollower.setCustomNameNMS(ChatUtil.format(displayName));
      }

      armorStandFollower.getBukkitEntity().setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      if (!this.addEntityToWorld(nmsWorld, armorStandFollower)) {
         LoggerManager.printLog(LoggerManager.LogLevel.WARNING, "Could not spawn GadgetsMenu hologram!");
      }

      return armorStandFollower;
   }

   @Override
   public boolean isNMSEntityBase(Entity bukkitEntity) {
      return ((CraftEntity)bukkitEntity).getHandle() instanceof NMSEntityBase;
   }

   @Override
   public NMSEntityBase getNMSEntityBase(Entity bukkitEntity) {
      net.minecraft.world.entity.Entity nmsEntity = ((CraftEntity)bukkitEntity).getHandle();
      return nmsEntity instanceof NMSEntityBase ? (NMSEntityBase)nmsEntity : null;
   }

   @Override
   public NMSEntityBase getNMSEntityBaseById(World world, int entityId) {
      ServerLevel nmsWorld = ((CraftWorld)world).getHandle();
      net.minecraft.world.entity.Entity nmsEntity = nmsWorld.getEntity(entityId);
      return nmsEntity instanceof NMSEntityBase ? (NMSEntityBase)nmsEntity : null;
   }

   @Override
   public ItemStack createBook(String title, String page1, List<String> contents) {
      ItemStack item = new ItemStack(Material.WRITTEN_BOOK, 1);
      BookMeta bookmeta = (BookMeta)item.getItemMeta();
      bookmeta.setAuthor("GadgetsMenu");
      bookmeta.setTitle(title);
      List<String> pages = new ArrayList<>();
      pages.add(page1);
      pages.addAll(contents);
      bookmeta.setPages(pages);
      item.setItemMeta(bookmeta);
      return item;
   }

   @Override
   public void openBook(ItemStack book, Player player) {
      int slot = player.getInventory().getHeldItemSlot();
      ItemStack itemHolding = player.getInventory().getItem(slot);
      player.getInventory().setItem(slot, book);
      ClientboundOpenBookPacket openBookPacket = new ClientboundOpenBookPacket(InteractionHand.MAIN_HAND);
      ((CraftPlayer)player).getHandle().connection.send(openBookPacket);
      player.getInventory().setItem(slot, itemHolding);
   }

   @Override
   public String getNBTTag(ItemStack item, String name) {
      if (item != null && name != null) {
         ItemMeta meta = item.getItemMeta();
         PersistentDataContainer pdc = meta.getPersistentDataContainer();
         String tagPrefix = GadgetsMenu.getInstance().getPluginName().toLowerCase();
         return (String)pdc.get(new NamespacedKey(tagPrefix, name.toLowerCase()), PersistentDataType.STRING);
      } else {
         return null;
      }
   }

   @Override
   public ItemStack setNBTTag(ItemStack item, String name, String value) {
      if (item == null) {
         LoggerManager.warn("Failed to set NBT data.");
         return null;
      } else {
         ItemMeta meta = item.getItemMeta();
         PersistentDataContainer pdc = meta.getPersistentDataContainer();
         String tagPrefix = GadgetsMenu.getInstance().getPluginName().toLowerCase();
         pdc.set(new NamespacedKey(tagPrefix, name.toLowerCase()), PersistentDataType.STRING, value);
         item.setItemMeta(meta);
         return item;
      }
   }

   @Override
   public boolean hasNBTTag(ItemStack item, String name) {
      if (item != null && name != null) {
         ItemMeta meta = item.getItemMeta();
         if (meta == null) {
            return false;
         }

         PersistentDataContainer pdc = meta.getPersistentDataContainer();
         String tagPrefix = GadgetsMenu.getInstance().getPluginName().toLowerCase();
         return pdc.has(new NamespacedKey(tagPrefix, name.toLowerCase()), PersistentDataType.STRING);
      } else {
         return false;
      }
   }

   @Override
   public boolean isNBTTagEqual(ItemStack item, String name, String value) {
      if (item != null && name != null) {
         ItemMeta meta = item.getItemMeta();
         if (meta == null) {
            return false;
         }

         PersistentDataContainer pdc = meta.getPersistentDataContainer();
         String tagPrefix = GadgetsMenu.getInstance().getPluginName().toLowerCase();
         String result = (String)pdc.get(new NamespacedKey(tagPrefix, name.toLowerCase()), PersistentDataType.STRING);
         return result != null && !result.isEmpty() ? result.equals(value) : false;
      } else {
         return false;
      }
   }

   @Override
   public INMSParticle getNMSParticle() {
      return NMSParticle.getInstance();
   }

   private boolean addEntityToWorld(ServerLevel nmsWorld, net.minecraft.world.entity.Entity nmsEntity) {
      Validate.isTrue(Bukkit.isPrimaryThread(), "Async entity add!");
      int chunkX = Mth.floor(nmsEntity.getX() / 16.0);
      int chunkZ = Mth.floor(nmsEntity.getZ() / 16.0);
      if (!nmsWorld.hasChunk(chunkX, chunkZ)) {
         nmsEntity.getBukkitEntity().remove();
         nmsEntity.setRemoved(RemovalReason.DISCARDED);
         return false;
      }

      try {
         if (VersionManager.isPaperServer()) {
            Object entityLookupMethod = ReflectionUtils.invokeMethod(nmsWorld, "moonrise$getEntityLookup");
            ReflectionUtils.invokeMethod(entityLookupMethod, "addNewEntity", nmsEntity);
         } else {
            nmsWorld.entityManager.addNewEntity(nmsEntity);
         }

         return true;
      } catch (Exception e) {
         e.printStackTrace();
         return false;
      }
   }
}
