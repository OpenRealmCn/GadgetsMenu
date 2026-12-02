package com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_13_R2.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import net.minecraft.server.v1_13_R2.AxisAlignedBB;
import net.minecraft.server.v1_13_R2.ChatComponentText;
import net.minecraft.server.v1_13_R2.DamageSource;
import net.minecraft.server.v1_13_R2.EntityArmorStand;
import net.minecraft.server.v1_13_R2.EntityHuman;
import net.minecraft.server.v1_13_R2.EntityPlayer;
import net.minecraft.server.v1_13_R2.EnumHand;
import net.minecraft.server.v1_13_R2.EnumInteractionResult;
import net.minecraft.server.v1_13_R2.EnumItemSlot;
import net.minecraft.server.v1_13_R2.IChatBaseComponent;
import net.minecraft.server.v1_13_R2.ItemStack;
import net.minecraft.server.v1_13_R2.NBTTagCompound;
import net.minecraft.server.v1_13_R2.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_13_R2.SoundEffect;
import net.minecraft.server.v1_13_R2.Vec3D;
import net.minecraft.server.v1_13_R2.World;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_13_R2.entity.CraftEntity;
import org.bukkit.entity.Entity;

public class EntityNMSArmorStand extends EntityArmorStand implements NMSArmorStand {
   private boolean lockTick;
   private CraftHologram hologram;

   public EntityNMSArmorStand(World world, CraftHologram hologram) {
      super(world);
      super.setInvisible(true);
      super.setSmall(true);
      super.setArms(false);
      super.setNoGravity(true);
      super.setBasePlate(true);
      super.setMarker(true);
      super.collides = false;
      this.hologram = hologram;
      this.forceSetBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
   }

   public EntityNMSArmorStand(World world, boolean small) {
      super(world);
      super.setInvisible(true);
      super.setSmall(small);
      super.setArms(false);
      super.setNoGravity(true);
      super.setBasePlate(true);
      super.setMarker(false);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
   }

   public void b(NBTTagCompound nbttagcompound) {
   }

   public boolean c(NBTTagCompound nbttagcompound) {
      return false;
   }

   public boolean d(NBTTagCompound nbttagcompound) {
      return false;
   }

   public NBTTagCompound save(NBTTagCompound nbttagcompound) {
      return nbttagcompound;
   }

   public void f(NBTTagCompound nbttagcompound) {
   }

   public void a(NBTTagCompound nbttagcompound) {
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
      return EnumInteractionResult.PASS;
   }

   public boolean c(int i, ItemStack item) {
      return false;
   }

   public void setSlot(EnumItemSlot enumitemslot, ItemStack itemstack) {
   }

   public void a(AxisAlignedBB boundingBox) {
   }

   public void forceSetBoundingBox(AxisAlignedBB boundingBox) {
      super.a(boundingBox);
   }

   public void inactiveTick() {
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
      if (!this.lockTick) {
         super.tick();
      }
   }

   public void a(SoundEffect soundeffect, float f, float f1) {
   }

   @Override
   public void setCustomNameNMS(String name) {
      if (name != null && name.length() > 300) {
         name = name.substring(0, 300);
      }

      super.setCustomName(new ChatComponentText(name));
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

   public void die() {
   }

   public CraftEntity getBukkitEntity() {
      if (super.bukkitEntity == null) {
         super.bukkitEntity = new CraftNMSArmorStand(super.world.getServer(), this);
      }

      return super.bukkitEntity;
   }

   @Override
   public void killEntityNMS() {
      super.dead = true;
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.world.getWorld(), this.locX, this.locY, this.locZ, this.yaw, this.pitch);
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.setPosition(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.world.players) {
         if (obj instanceof EntityPlayer) {
            EntityPlayer nmsPlayer = (EntityPlayer)obj;
            double distanceSquared = MathUtil.square(nmsPlayer.locX - super.locX) + MathUtil.square(nmsPlayer.locZ - super.locZ);
            if (distanceSquared < 8192.0 && nmsPlayer.playerConnection != null) {
               nmsPlayer.playerConnection.sendPacket(teleportPacket);
            }
         }
      }
   }

   public void setNewLocationNMS(Location location) {
      super.setPosition(location.getX(), location.getY(), location.getZ());
      this.yaw = location.getYaw();
      this.pitch = location.getPitch();
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this);

      for (Object obj : super.world.players) {
         if (obj instanceof EntityPlayer) {
            EntityPlayer nmsPlayer = (EntityPlayer)obj;
            double distanceSquared = MathUtil.square(nmsPlayer.locX - super.locX) + MathUtil.square(nmsPlayer.locZ - super.locZ);
            if (distanceSquared < 8192.0 && nmsPlayer.playerConnection != null) {
               nmsPlayer.playerConnection.sendPacket(teleportPacket);
            }
         }
      }
   }

   public void setSlotNMS(EnumItemSlot itemslot, ItemStack itemstack) {
      super.setSlot(itemslot, itemstack);
   }

   @Override
   public boolean isDeadNMS() {
      return super.dead;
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
}
