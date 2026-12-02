package com.yapzhenyie.GadgetsMenu.nms.v1_13_R2;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.nms.NMSManager;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.ArmorStandSlot;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.PetUtils;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSEntityBase;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.armorstand.ArmorStandFollower;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.armorstand.EntityNMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.pathfinders.PathFinderGoalPanic;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.pets.Pathfinder;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.pets.PetUtilsImpl;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.pets.PlayerFollower;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.List;
import net.minecraft.server.v1_13_R2.EntityCreature;
import net.minecraft.server.v1_13_R2.EntityInsentient;
import net.minecraft.server.v1_13_R2.EnumItemSlot;
import net.minecraft.server.v1_13_R2.MathHelper;
import net.minecraft.server.v1_13_R2.WorldServer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_13_R2.CraftWorld;
import org.bukkit.craftbukkit.v1_13_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_13_R2.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;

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
      EntityInsentient insentient = (EntityInsentient)((CraftEntity)entity).getHandle();
      insentient.goalSelector.a(3, new PathFinderGoalPanic((EntityCreature)insentient, 1.5));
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
      net.minecraft.server.v1_13_R2.Entity nmsEntity = ((CraftEntity)bukkitEntity).getHandle();
      return nmsEntity instanceof NMSEntityBase ? (NMSEntityBase)nmsEntity : null;
   }

   @Override
   public NMSEntityBase getNMSEntityBaseById(World world, int entityId) {
      WorldServer nmsWorld = ((CraftWorld)world).getHandle();
      net.minecraft.server.v1_13_R2.Entity nmsEntity = nmsWorld.getEntity(entityId);
      return nmsEntity instanceof NMSEntityBase ? (NMSEntityBase)nmsEntity : null;
   }

   public void registerEntity() {
      ArmorStandFollower.registerEntity();
   }

   private boolean addEntityToWorld(WorldServer nmsWorld, net.minecraft.server.v1_13_R2.Entity nmsEntity) {
      if (!Bukkit.isPrimaryThread()) {
         throw new IllegalArgumentException("Async entity add");
      }

      int chunkX = MathHelper.floor(nmsEntity.locX / 16.0);
      int chunkZ = MathHelper.floor(nmsEntity.locZ / 16.0);
      if (!nmsWorld.isChunkLoaded(chunkX, chunkZ, true)) {
         nmsEntity.dead = true;
         return false;
      }

      nmsWorld.getChunkAt(chunkX, chunkZ).a(nmsEntity);
      if (VersionManager.isPaperServer()) {
         try {
            ((List)ReflectionUtils.getField(net.minecraft.server.v1_13_R2.World.class, true, "entityList").get(nmsWorld)).add(nmsEntity);
         } catch (Exception e) {
            e.printStackTrace();
            return false;
         }
      } else {
         nmsWorld.entityList.add(nmsEntity);
      }

      try {
         ReflectionUtils.invokeMethod(nmsWorld, net.minecraft.server.v1_13_R2.World.class, "b", nmsEntity);
         return true;
      } catch (Exception e) {
         e.printStackTrace();
         return false;
      }
   }
}
