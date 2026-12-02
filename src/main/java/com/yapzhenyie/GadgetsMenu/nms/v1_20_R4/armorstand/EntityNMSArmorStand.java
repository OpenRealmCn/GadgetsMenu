package com.yapzhenyie.GadgetsMenu.nms.v1_20_R4.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_20_R4.NullBoundingBox;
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
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_20_R4.util.CraftChatMessage;
import org.bukkit.entity.Entity;

public class EntityNMSArmorStand extends EntityArmorStand implements NMSArmorStand {
   private boolean lockTick;
   private CraftHologram hologram;
   private CraftEntity bukkitEntity;

   public EntityNMSArmorStand(World world, CraftHologram hologram) {
      super(EntityTypes.d, world);
      super.k(true);
      super.t(true);
      super.a(false);
      super.f(true);
      super.b(true);
      super.u(true);
      super.collides = false;
      this.hologram = hologram;
      this.forceSetBoundingBox(new NullBoundingBox());
      ((net.minecraft.world.entity.Entity)this).aI = true;
   }

   public EntityNMSArmorStand(World world, boolean small) {
      super(EntityTypes.d, world);
      super.k(true);
      super.t(small);
      super.a(false);
      super.f(true);
      super.b(true);
      super.u(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
      ((net.minecraft.world.entity.Entity)this).aI = true;
   }

   public boolean b(DamageSource source) {
      return true;
   }

   public boolean bF() {
      return false;
   }

   public void b(IChatBaseComponent ichatbasecomponent) {
   }

   public void o(boolean visible) {
   }

   public EnumInteractionResult a(EntityHuman human, Vec3D vec3d, EnumHand enumhand) {
      return EnumInteractionResult.e;
   }

   public boolean f(ItemStack item) {
      return false;
   }

   public void setItemSlot(EnumItemSlot enumitemslot, ItemStack itemstack, boolean silent) {
   }

   public void forceSetBoundingBox(AxisAlignedBB boundingBox) {
      super.a(boundingBox);
   }

   public void inactiveTick() {
      if (((net.minecraft.world.entity.Entity)this).aI) {
         ((net.minecraft.world.entity.Entity)this).aI = false;
      }

      if (!this.lockTick) {
         super.inactiveTick();
      }
   }

   public int al() {
      StackTraceElement[] elements = Thread.currentThread().getStackTrace();
      return elements.length > 2
            && elements[2] != null
            && elements[2].getFileName().equals("EntityTrackerEntry.java")
            && 158 < elements[2].getLineNumber()
            && elements[2].getLineNumber() < 168
         ? -1
         : super.al();
   }

   public void l() {
      if (((net.minecraft.world.entity.Entity)this).aI) {
         ((net.minecraft.world.entity.Entity)this).aI = false;
      }

      if (!this.lockTick) {
         super.l();
      }
   }

   public void a(SoundEffect soundeffect, float f, float f1) {
   }

   @Override
   public void setCustomNameNMS(String name) {
      if (name != null && name.length() > 300) {
         name = name.substring(0, 300);
      }

      super.b(CraftChatMessage.fromString(name, false, true)[0]);
      super.o(name != null && !name.isEmpty());
   }

   @Override
   public String getCustomNameNMS() {
      return super.ah().toString();
   }

   @Override
   public void setLockTick(boolean lock) {
      this.lockTick = lock;
   }

   public void an() {
   }

   public CraftEntity getBukkitEntity() {
      if (this.bukkitEntity == null) {
         this.bukkitEntity = new CraftNMSArmorStand(super.dP().getCraftServer(), this);
      }

      return this.bukkitEntity;
   }

   @Override
   public void killEntityNMS() {
      super.b(RemovalReason.b);
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.dP().getWorld(), this.du(), this.dw(), this.dA(), this.dF(), this.dH());
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.a_(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.dP().x()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.du() - super.du()) + MathUtil.square(nmsPlayer.dA() - super.dA());
            if (distanceSquared < 8192.0 && nmsPlayer.c != null) {
               nmsPlayer.c.b(teleportPacket);
            }
         }
      }
   }

   public void setNewLocationNMS(Location location) {
      super.a_(location.getX(), location.getY(), location.getZ());
      super.r(location.getYaw());
      super.s(location.getPitch());
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.dP().x()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.du() - super.du()) + MathUtil.square(nmsPlayer.dA() - super.dA());
            if (distanceSquared < 8192.0 && nmsPlayer.c != null) {
               nmsPlayer.c.b(teleportPacket);
            }
         }
      }
   }

   public void setSlotNMS(EnumItemSlot itemslot, ItemStack itemstack) {
      super.setItemSlot(itemslot, itemstack, false);
   }

   @Override
   public boolean isDeadNMS() {
      return super.dK();
   }

   @Override
   public int getIdNMS() {
      return super.al();
   }

   @Override
   public CraftHologram getHologram() {
      return this.hologram;
   }

   @Override
   public Entity getBukkitEntityNMS() {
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
