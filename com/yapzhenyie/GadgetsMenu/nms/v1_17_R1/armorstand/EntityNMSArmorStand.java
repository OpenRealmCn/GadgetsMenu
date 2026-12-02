package com.yapzhenyie.GadgetsMenu.nms.v1_17_R1.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_17_R1.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.EnumHand;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.World;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftChatMessage;
import org.bukkit.entity.Entity;

public class EntityNMSArmorStand extends EntityArmorStand implements NMSArmorStand {
   private boolean lockTick;
   private CraftHologram hologram;
   private CraftEntity bukkitEntity;

   public EntityNMSArmorStand(World world, CraftHologram hologram) {
      super(EntityTypes.c, world);
      super.setInvisible(true);
      super.setSmall(true);
      super.setArms(false);
      super.setNoGravity(true);
      super.setBasePlate(true);
      super.setMarker(true);
      super.collides = false;
      this.hologram = hologram;
      this.forceSetBoundingBox(new NullBoundingBox());
   }

   public EntityNMSArmorStand(World world, boolean small) {
      super(EntityTypes.c, world);
      super.setInvisible(true);
      super.setSmall(small);
      super.setArms(false);
      super.setNoGravity(true);
      super.setBasePlate(true);
      super.setMarker(false);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
   }

   public boolean isInvulnerable(DamageSource source) {
      return true;
   }

   public boolean isCollidable() {
      return false;
   }

   public void setCustomName(IChatBaseComponent ichatbasecomponent) {
   }

   public void setCustomNameVisible(boolean visible) {
   }

   public EnumInteractionResult a(EntityHuman human, Vec3D vec3d, EnumHand enumhand) {
      return EnumInteractionResult.d;
   }

   public boolean g(ItemStack item) {
      return false;
   }

   public void setSlot(EnumItemSlot enumitemslot, ItemStack itemstack) {
   }

   public void forceSetBoundingBox(AxisAlignedBB boundingBox) {
      super.a(boundingBox);
   }

   public void inactiveTick() {
      if (this.z) {
         this.z = false;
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
      if (this.z) {
         this.z = false;
      }

      if (!this.lockTick) {
         super.tick();
      }
   }

   public void playSound(SoundEffect soundeffect, float f, float f1) {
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

   public void killEntity() {
   }

   public CraftEntity getBukkitEntity() {
      if (this.bukkitEntity == null) {
         this.bukkitEntity = new CraftNMSArmorStand(super.getWorld().getCraftServer(), this);
      }

      return this.bukkitEntity;
   }

   @Override
   public void killEntityNMS() {
      super.setRemoved(RemovalReason.b);
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.getWorld().getWorld(), this.locX(), this.locY(), this.locZ(), this.getYRot(), this.getXRot());
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.setPosition(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.getWorld().getPlayers()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.locX() - super.locX()) + MathUtil.square(nmsPlayer.locZ() - super.locZ());
            if (distanceSquared < 8192.0 && nmsPlayer.b != null) {
               nmsPlayer.b.sendPacket(teleportPacket);
            }
         }
      }
   }

   public void setNewLocationNMS(Location location) {
      super.setPosition(location.getX(), location.getY(), location.getZ());
      this.setYawPitch(location.getYaw(), location.getPitch());
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.getWorld().getPlayers()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.locX() - super.locX()) + MathUtil.square(nmsPlayer.locZ() - super.locZ());
            if (distanceSquared < 8192.0 && nmsPlayer.b != null) {
               nmsPlayer.b.sendPacket(teleportPacket);
            }
         }
      }
   }

   public void setSlotNMS(EnumItemSlot itemslot, ItemStack itemstack) {
      super.setSlot(itemslot, itemstack);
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
   public Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
   }

   public void saveData(NBTTagCompound nbttagcompound) {
   }

   public void loadData(NBTTagCompound nbttagcompound) {
   }

   public boolean d(NBTTagCompound nbttagcompound) {
      return false;
   }

   public boolean e(NBTTagCompound nbttagcompound) {
      return false;
   }

   public NBTTagCompound save(NBTTagCompound nbttagcompound) {
      return nbttagcompound;
   }

   public void load(NBTTagCompound nbttagcompound) {
   }
}
