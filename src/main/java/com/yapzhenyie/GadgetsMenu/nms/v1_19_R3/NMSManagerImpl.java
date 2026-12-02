package com.yapzhenyie.GadgetsMenu.nms.v1_19_R3;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.nms.NMSManager;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.ArmorStandSlot;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.PetUtils;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSEntityBase;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.armorstand.ArmorStandFollower;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.armorstand.EntityNMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.pathfinders.PathfinderGoalPanic;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.pets.Pathfinder;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.pets.PetUtilsImpl;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.pets.PlayerFollower;
import com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.util.NMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.lang.reflect.Field;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.protocol.game.PacketPlayOutOpenBook;
import net.minecraft.server.level.WorldServer;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumHand;
import net.minecraft.world.entity.EntityCreature;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_19_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_19_R3.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

public class NMSManagerImpl implements NMSManager {
   @Override
   public ItemStack spawnEgg(ItemStack item, String name) {
      String id = "minecraft:" + name.toLowerCase();
      net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(item);
      NBTTagCompound tag = itemStack.u();
      if (tag == null) {
         tag = new NBTTagCompound();
      }

      NBTTagCompound nbtTagCompound = new NBTTagCompound();
      nbtTagCompound.a("id", id);
      tag.a("EntityTag", nbtTagCompound);
      itemStack.c(tag);
      return CraftItemStack.asBukkitCopy(itemStack);
   }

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
      EntityInsentient insentient = (EntityInsentient)((CraftEntity)entity).getHandle();
      insentient.bN.a(3, new PathfinderGoalPanic((EntityCreature)insentient, 1.5));
   }

   @Override
   public PetUtils pet(Entity entity) {
      return new PetUtilsImpl(entity);
   }

   @Override
   public NMSArmorStand spawnNMSArmorStand(World world, double x, double y, double z, String displayName) {
      WorldServer nmsWorld = ((CraftWorld)world).getHandle();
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
      WorldServer nmsWorld = ((CraftWorld)world).getHandle();
      ArmorStandFollower armorStandFollower = new ArmorStandFollower(nmsWorld, follower);
      armorStandFollower.setLocationNMS(x, y, z);
      armorStandFollower.setAdditionY(additionY);
      if (itemSlot != null && itemStack != null) {
         armorStandFollower.setSlotNMS((EnumItemSlot)itemSlot.to1_9AndAboveFormat(), CraftItemStack.asNMSCopy(itemStack));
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
      WorldServer nmsWorld = ((CraftWorld)world).getHandle();
      net.minecraft.world.entity.Entity nmsEntity = nmsWorld.a(entityId);
      return nmsEntity instanceof NMSEntityBase ? (NMSEntityBase)nmsEntity : null;
   }

   @Override
   public ItemStack createBook(String title, String page1, List<String> contents) {
      ItemStack item = new ItemStack(Material.WRITTEN_BOOK, 1);
      net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(item);
      NBTTagCompound tagCompound = new NBTTagCompound();
      tagCompound.a("title", title);
      tagCompound.a("author", "GadgetsMenu");
      NBTTagList tagList = new NBTTagList();
      tagList.add(NBTTagString.a(page1));

      for (String content : contents) {
         tagList.add(NBTTagString.a(content));
      }

      tagCompound.a("pages", tagList);
      itemStack.c(tagCompound);
      return CraftItemStack.asBukkitCopy(itemStack);
   }

   @Override
   public void openBook(ItemStack book, Player player) {
      int slot = player.getInventory().getHeldItemSlot();
      ItemStack itemHolding = player.getInventory().getItem(slot);
      player.getInventory().setItem(slot, book);
      PacketPlayOutOpenBook openBookPacket = new PacketPlayOutOpenBook(EnumHand.a);
      ((CraftPlayer)player).getHandle().b.a(openBookPacket);
      player.getInventory().setItem(slot, itemHolding);
   }

   @Override
   public String getNBTTag(ItemStack item, String name) {
      if (item != null && name != null) {
         net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(item);
         if (itemStack != null && itemStack.t()) {
            NBTTagCompound tag = itemStack.u();
            String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
            if (tag != null && tag.e(nbtTagPrefix)) {
               NBTTagCompound compound = tag.p(nbtTagPrefix);
               return compound.l(name);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public ItemStack setNBTTag(ItemStack item, String name, String value) {
      if (item == null) {
         LoggerManager.warn("Failed to set NBT data.");
         return null;
      }

      net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(item);
      NBTTagCompound tag = itemStack.u();
      if (tag == null) {
         tag = new NBTTagCompound();
         itemStack.c(tag);
      }

      String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
      if (!tag.e(nbtTagPrefix)) {
         tag.a(nbtTagPrefix, new NBTTagCompound());
      }

      NBTTagCompound compound = tag.p(nbtTagPrefix);
      compound.a(name, value);
      return CraftItemStack.asCraftMirror(itemStack);
   }

   @Override
   public boolean hasNBTTag(ItemStack item, String name) {
      if (item != null && name != null) {
         net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(item);
         if (itemStack != null && itemStack.t()) {
            NBTTagCompound tag = itemStack.u();
            String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
            if (tag != null && tag.e(nbtTagPrefix)) {
               NBTTagCompound compound = tag.p(nbtTagPrefix);
               String result = compound.l(name);
               return result != null && !result.isEmpty();
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean isNBTTagEqual(ItemStack item, String name, String value) {
      if (item != null && name != null) {
         net.minecraft.world.item.ItemStack itemStack = CraftItemStack.asNMSCopy(item);
         if (itemStack != null && itemStack.t()) {
            NBTTagCompound tag = itemStack.u();
            String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
            if (tag != null && tag.e(nbtTagPrefix)) {
               NBTTagCompound compound = tag.p(nbtTagPrefix);
               String result = compound.l(name);
               return result != null && !result.isEmpty() ? result.equals(value) : false;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public INMSParticle getNMSParticle() {
      return NMSParticle.getInstance();
   }

   private boolean addEntityToWorld(WorldServer nmsWorld, net.minecraft.world.entity.Entity nmsEntity) {
      Validate.isTrue(Bukkit.isPrimaryThread(), "Async entity add!");
      int chunkX = MathHelper.a(nmsEntity.dl() / 16.0);
      int chunkZ = MathHelper.a(nmsEntity.dr() / 16.0);
      if (!nmsWorld.b(chunkX, chunkZ)) {
         nmsEntity.getBukkitEntity().remove();
         nmsEntity.b(RemovalReason.b);
         return false;
      }

      try {
         if (VersionManager.isPaperServer()) {
            Field entityLookupField = ReflectionUtils.getField(nmsWorld.getClass(), true, "entityLookup");
            ReflectionUtils.invokeMethod(entityLookupField.get(nmsWorld), "addNewEntity", nmsEntity);
         } else {
            nmsWorld.L.a(nmsEntity);
         }

         return true;
      } catch (Exception e) {
         e.printStackTrace();
         return false;
      }
   }
}
