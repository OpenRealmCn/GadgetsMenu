package com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v26_2_R1.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import java.util.UUID;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.entity.CraftEntity;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.craftbukkit.util.CraftChatMessage;
import org.bukkit.entity.Player;

public class ArmorStandFollower extends ArmorStand implements NMSArmorStand {
   private UUID uuid;
   private double additionY = 2.0;
   private boolean lockTick;
   private CraftEntity bukkitEntity;

   public ArmorStandFollower(Level world) {
      super(EntityTypes.ARMOR_STAND, world);
   }

   public ArmorStandFollower(Level world, Player player) {
      super(EntityTypes.ARMOR_STAND, world);
      this.uuid = player.getUniqueId();
      super.setInvisible(true);
      super.setSmall(true);
      super.setShowArms(false);
      super.setNoGravity(true);
      super.setNoBasePlate(true);
      super.setMarker(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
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

   public InteractionResult interact(net.minecraft.world.entity.player.Player human, InteractionHand enumhand, Vec3 vec3d) {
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
      return super.getId();
   }

   public void tick() {
      if (this.onGround) {
         this.onGround = false;
      }

      if (Bukkit.getPlayer(this.uuid) != null && (Bukkit.getPlayer(this.uuid) == null || Bukkit.getPlayer(this.uuid).isOnline())) {
         ServerPlayer p = ((CraftPlayer)Bukkit.getPlayer(this.uuid)).getHandle();
         super.setPos(p.getX(), p.getY() + this.additionY, p.getZ());
         super.setYRot(p.getYRot());
         super.setXRot(p.getXRot());
      } else {
         this.killEntityNMS();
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

   public void setAdditionY(double y) {
      this.additionY = y;
   }

   public void setSlotNMS(EquipmentSlot itemslot, ItemStack itemstack) {
      super.setItemSlot(itemslot, itemstack, false);
   }

   @Override
   public boolean isDeadNMS() {
      return super.isRemoved();
   }

   @Override
   public void killEntityNMS() {
      super.setRemoved(RemovalReason.DISCARDED);
   }

   @Override
   public int getIdNMS() {
      return super.getId();
   }

   @Override
   public org.bukkit.entity.Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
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
   public CraftHologram getHologram() {
      return null;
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
