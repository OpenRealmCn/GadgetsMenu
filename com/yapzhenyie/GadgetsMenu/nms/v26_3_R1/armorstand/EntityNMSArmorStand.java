package com.yapzhenyie.GadgetsMenu.nms.v26_3_R1.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v26_3_R1.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.bukkit.Location;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.craftbukkit.util.CraftChatMessage;

public class EntityNMSArmorStand extends ArmorStand implements NMSArmorStand {
   private boolean lockTick;
   private CraftHologram hologram;
   private CraftEntity bukkitEntity;

   public EntityNMSArmorStand(Level world, CraftHologram hologram) {
      super(EntityTypes.ARMOR_STAND, world);
      super.setInvisible(true);
      super.setSmall(true);
      super.setShowArms(false);
      super.setNoGravity(true);
      super.setNoBasePlate(true);
      super.setMarker(true);
      super.collides = false;
      this.hologram = hologram;
      this.forceSetBoundingBox(new NullBoundingBox());
      this.onGround = true;
   }

   public EntityNMSArmorStand(Level world, boolean small) {
      super(EntityTypes.ARMOR_STAND, world);
      super.setInvisible(true);
      super.setSmall(small);
      super.setShowArms(false);
      super.setNoGravity(true);
      super.setNoBasePlate(true);
      super.setMarker(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
      this.onGround = true;
   }

   public boolean isInvulnerableTo(ServerLevel worldserver, DamageSource source) {
      return true;
   }

   public boolean canBeCollidedWith(@Nullable Entity entity) {
      return false;
   }

   public void setCustomName(Component ichatbasecomponent) {
   }

   public void setCustomNameVisible(boolean visible) {
   }

   public InteractionResult interact(Player human, InteractionHand enumhand, Vec3 vec3d) {
      return InteractionResult.PASS;
   }

   public void setItemSlot(EquipmentSlot enumitemslot, ItemStack itemstack, boolean silent) {
   }

   public void forceSetBoundingBox(AABB boundingBox) {
      super.setBoundingBox(boundingBox);
   }

   public void inactiveTick() {
      if (this.onGround) {
         this.onGround = false;
      }

      if (!this.lockTick) {
         super.inactiveTick();
      }
   }

   public int getId() {
      StackTraceElement[] elements = Thread.currentThread().getStackTrace();
      return elements.length > 2
            && elements[2] != null
            && elements[2].getFileName().equals("EntityTrackerEntry.java")
            && 158 < elements[2].getLineNumber()
            && elements[2].getLineNumber() < 168
         ? -1
         : super.getId();
   }

   public void tick() {
      if (this.onGround) {
         this.onGround = false;
      }

      if (!this.lockTick) {
         super.tick();
      }
   }

   public void playSound(SoundEvent soundeffect, float f, float f1) {
   }

   @Override
   public void setCustomNameNMS(String name) {
      if (name != null && name.length() > 300) {
         name = name.substring(0, 300);
      }

      super.setCustomName(CraftChatMessage.fromString(name, false, true)[0]);
      super.setCustomNameVisible(name != null && !name.isEmpty());
   }

   @Override
   public String getCustomNameNMS() {
      return super.getCustomName().toString();
   }

   @Override
   public void setLockTick(boolean lock) {
      this.lockTick = lock;
   }

   public void kill(ServerLevel worldserver) {
   }

   public CraftEntity getBukkitEntity() {
      if (this.bukkitEntity == null) {
         this.bukkitEntity = new CraftNMSArmorStand(super.level().getCraftServer(), this);
      }

      return this.bukkitEntity;
   }

   @Override
   public void killEntityNMS() {
      super.setRemoved(RemovalReason.DISCARDED);
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.level().getWorld(), this.getX(), this.getY(), this.getZ(), this.getYRot(), this.getXRot());
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.setPos(x, y, z);
      ClientboundTeleportEntityPacket teleportPacket = new ClientboundTeleportEntityPacket(
         this.getId(), PositionMoveRotation.of(this), Relative.ROTATION, this.onGround()
      );

      for (Object obj : super.level().players()) {
         if (obj instanceof ServerPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.getX() - super.getX()) + MathUtil.square(nmsPlayer.getZ() - super.getZ());
            if (distanceSquared < 8192.0 && nmsPlayer.connection != null) {
               nmsPlayer.connection.send(teleportPacket);
            }
         }
      }
   }

   public void setNewLocationNMS(Location location) {
      super.setPos(location.getX(), location.getY(), location.getZ());
      super.setYRot(location.getYaw());
      super.setXRot(location.getPitch());
      ClientboundTeleportEntityPacket teleportPacket = new ClientboundTeleportEntityPacket(
         this.getId(), PositionMoveRotation.of(this), Relative.ROTATION, this.onGround()
      );

      for (Object obj : super.level().players()) {
         if (obj instanceof ServerPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.getX() - super.getX()) + MathUtil.square(nmsPlayer.getZ() - super.getZ());
            if (distanceSquared < 8192.0 && nmsPlayer.connection != null) {
               nmsPlayer.connection.send(teleportPacket);
            }
         }
      }
   }

   public void setSlotNMS(EquipmentSlot itemslot, ItemStack itemstack) {
      super.setItemSlot(itemslot, itemstack, false);
   }

   @Override
   public boolean isDeadNMS() {
      return super.isRemoved();
   }

   @Override
   public int getIdNMS() {
      return super.getId();
   }

   @Override
   public CraftHologram getHologram() {
      return this.hologram;
   }

   @Override
   public org.bukkit.entity.Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
   }

   public void readAdditionalSaveData(ValueInput valueinput) {
   }

   protected void addAdditionalSaveData(ValueOutput valueoutput) {
   }

   protected void addAdditionalSaveData(ValueOutput valueoutput, boolean includeAll) {
   }

   public boolean saveAsPassenger(ValueOutput valueoutput, boolean includeAll) {
      return false;
   }

   public boolean save(ValueOutput valueoutput) {
      return false;
   }

   public void saveWithoutId(ValueOutput valueoutput, boolean includeAll) {
   }

   public void load(ValueInput valueinput) {
   }
}
