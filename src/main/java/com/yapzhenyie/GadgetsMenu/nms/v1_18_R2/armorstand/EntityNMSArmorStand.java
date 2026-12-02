package com.yapzhenyie.GadgetsMenu.nms.v1_18_R2.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_18_R2.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import java.lang.reflect.Field;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.EnumHand;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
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
import org.bukkit.craftbukkit.v1_18_R2.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_18_R2.util.CraftChatMessage;

public class EntityNMSArmorStand extends EntityArmorStand implements NMSArmorStand {
   private boolean lockTick;
   private CraftHologram hologram;
   private CraftEntity bukkitEntity;

   public EntityNMSArmorStand(World world, CraftHologram hologram) {
      super(EntityTypes.c, world);
      super.j(true);
      super.a(true);
      super.r(false);
      super.e(true);
      super.s(true);
      super.t(true);
      super.collides = false;
      this.hologram = hologram;
      this.forceSetBoundingBox(new NullBoundingBox());
   }

   public EntityNMSArmorStand(World world, boolean small) {
      super(EntityTypes.c, world);
      super.j(true);
      super.a(small);
      super.r(false);
      super.e(true);
      super.s(true);
      super.t(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
   }

   public boolean b(DamageSource source) {
      return true;
   }

   public boolean bi() {
      return false;
   }

   public void a(IChatBaseComponent ichatbasecomponent) {
   }

   public void n(boolean visible) {
   }

   public EnumInteractionResult a(EntityHuman human, Vec3D vec3d, EnumHand enumhand) {
      return EnumInteractionResult.d;
   }

   public boolean g(ItemStack item) {
      return false;
   }

   public void setItemSlot(EnumItemSlot enumitemslot, ItemStack itemstack, boolean silent) {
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

   public int ae() {
      StackTraceElement[] elements = Thread.currentThread().getStackTrace();
      return elements.length > 2
            && elements[2] != null
            && elements[2].getFileName().equals("EntityTrackerEntry.java")
            && 158 < elements[2].getLineNumber()
            && elements[2].getLineNumber() < 168
         ? -1
         : super.ae();
   }

   public void k() {
      if (this.z) {
         this.z = false;
      }

      if (!this.lockTick) {
         super.k();
      }
   }

   public void a(SoundEffect soundeffect, float f, float f1) {
   }

   @Override
   public void setCustomNameNMS(String name) {
      if (name != null && name.length() > 300) {
         name = name.substring(0, 300);
      }

      super.a(CraftChatMessage.fromString(name, false, true)[0]);
      super.n(name != null && !name.isEmpty());
   }

   @Override
   public String getCustomNameNMS() {
      return super.Z().toString();
   }

   @Override
   public void setLockTick(boolean lock) {
      this.lockTick = lock;
   }

   public void ag() {
   }

   public CraftEntity getBukkitEntity() {
      if (this.bukkitEntity == null) {
         this.bukkitEntity = new CraftNMSArmorStand(super.cA().getCraftServer(), this);
      }

      return this.bukkitEntity;
   }

   @Override
   public void killEntityNMS() {
      super.b(RemovalReason.b);
   }

   @Override
   public Location getLocationNMS() {
      try {
         Field _pitch = Entity.class.getDeclaredField("aB");
         _pitch.setAccessible(true);
         return new Location(this.cA().getWorld(), this.dc(), this.de(), this.di(), this.dn(), _pitch.getFloat(this));
      } catch (NoSuchFieldException | IllegalAccessException ex) {
         ex.printStackTrace();
         return null;
      }
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.e(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.cA().y()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.dc() - super.dc()) + MathUtil.square(nmsPlayer.di() - super.di());
            if (distanceSquared < 8192.0 && nmsPlayer.b != null) {
               nmsPlayer.b.a(teleportPacket);
            }
         }
      }
   }

   public void setNewLocationNMS(Location location) {
      super.e(location.getX(), location.getY(), location.getZ());
      this.a(location.getYaw(), location.getPitch());
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.cA().y()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.dc() - super.dc()) + MathUtil.square(nmsPlayer.di() - super.di());
            if (distanceSquared < 8192.0 && nmsPlayer.b != null) {
               nmsPlayer.b.a(teleportPacket);
            }
         }
      }
   }

   public void setSlotNMS(EnumItemSlot itemslot, ItemStack itemstack) {
      super.setItemSlot(itemslot, itemstack, false);
   }

   @Override
   public boolean isDeadNMS() {
      return super.dq() != null;
   }

   @Override
   public int getIdNMS() {
      return super.ae();
   }

   @Override
   public CraftHologram getHologram() {
      return this.hologram;
   }

   @Override
   public org.bukkit.entity.Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
   }

   public void a(NBTTagCompound nbttagcompound) {
   }

   public void b(NBTTagCompound nbttagcompound) {
   }

   public boolean d(NBTTagCompound nbttagcompound) {
      return false;
   }

   public boolean e(NBTTagCompound nbttagcompound) {
      return false;
   }

   public NBTTagCompound f(NBTTagCompound nbttagcompound) {
      return nbttagcompound;
   }

   public void g(NBTTagCompound nbttagcompound) {
   }
}
