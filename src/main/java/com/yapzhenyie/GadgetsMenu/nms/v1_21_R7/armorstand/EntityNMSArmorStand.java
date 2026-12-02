package com.yapzhenyie.GadgetsMenu.nms.v1_21_R7.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_21_R7.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import javax.annotation.Nullable;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.network.protocol.game.PacketPlayOutEntityTeleport;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.WorldServer;
import net.minecraft.sounds.SoundEffect;
import net.minecraft.world.EnumHand;
import net.minecraft.world.EnumInteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.decoration.EntityArmorStand;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.World;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AxisAlignedBB;
import net.minecraft.world.phys.Vec3D;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_21_R7.util.CraftChatMessage;

public class EntityNMSArmorStand extends EntityArmorStand implements NMSArmorStand {
   private boolean lockTick;
   private CraftHologram hologram;
   private CraftEntity bukkitEntity;

   public EntityNMSArmorStand(World world, CraftHologram hologram) {
      super(EntityTypes.h, world);
      super.l(true);
      super.u(true);
      super.a(false);
      super.g(true);
      super.b(true);
      super.v(true);
      super.collides = false;
      this.hologram = hologram;
      this.forceSetBoundingBox(new NullBoundingBox());
      ((net.minecraft.world.entity.Entity)this).bc = true;
   }

   public EntityNMSArmorStand(World world, boolean small) {
      super(EntityTypes.h, world);
      super.l(true);
      super.u(small);
      super.a(false);
      super.g(true);
      super.b(true);
      super.v(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
      ((net.minecraft.world.entity.Entity)this).bc = true;
   }

   public boolean a(WorldServer worldserver, DamageSource source) {
      return true;
   }

   public boolean j(@Nullable Entity entity) {
      return false;
   }

   public void b(IChatBaseComponent ichatbasecomponent) {
   }

   public void p(boolean visible) {
   }

   public EnumInteractionResult a(EntityHuman human, Vec3D vec3d, EnumHand enumhand) {
      return EnumInteractionResult.e;
   }

   public void setItemSlot(EnumItemSlot enumitemslot, ItemStack itemstack, boolean silent) {
   }

   public void forceSetBoundingBox(AxisAlignedBB boundingBox) {
      super.a(boundingBox);
   }

   public void inactiveTick() {
      if (((net.minecraft.world.entity.Entity)this).bc) {
         ((net.minecraft.world.entity.Entity)this).bc = false;
      }

      if (!this.lockTick) {
         super.inactiveTick();
      }
   }

   public int aA() {
      StackTraceElement[] elements = Thread.currentThread().getStackTrace();
      return elements.length > 2
            && elements[2] != null
            && elements[2].getFileName().equals("EntityTrackerEntry.java")
            && 158 < elements[2].getLineNumber()
            && elements[2].getLineNumber() < 168
         ? -1
         : super.aA();
   }

   public void g() {
      if (((net.minecraft.world.entity.Entity)this).bc) {
         ((net.minecraft.world.entity.Entity)this).bc = false;
      }

      if (!this.lockTick) {
         super.g();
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
      super.p(name != null && !name.isEmpty());
   }

   @Override
   public String getCustomNameNMS() {
      return super.as().toString();
   }

   @Override
   public void setLockTick(boolean lock) {
      this.lockTick = lock;
   }

   public void c(WorldServer worldserver) {
   }

   public CraftEntity getBukkitEntity() {
      if (this.bukkitEntity == null) {
         this.bukkitEntity = new CraftNMSArmorStand(super.ao().getCraftServer(), this);
      }

      return this.bukkitEntity;
   }

   @Override
   public void killEntityNMS() {
      super.c(RemovalReason.b);
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.ao().getWorld(), this.dP(), this.dR(), this.dV(), this.ec(), this.ee());
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.a_(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this.aA(), PositionMoveRotation.a(this), Relative.k, this.aV());

      for (Object obj : super.ao().E()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.dP() - super.dP()) + MathUtil.square(nmsPlayer.dV() - super.dV());
            if (distanceSquared < 8192.0 && nmsPlayer.g != null) {
               nmsPlayer.g.b(teleportPacket);
            }
         }
      }
   }

   public void setNewLocationNMS(Location location) {
      super.a_(location.getX(), location.getY(), location.getZ());
      super.v(location.getYaw());
      super.w(location.getPitch());
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this.aA(), PositionMoveRotation.a(this), Relative.k, this.aV());

      for (Object obj : super.ao().E()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.dP() - super.dP()) + MathUtil.square(nmsPlayer.dV() - super.dV());
            if (distanceSquared < 8192.0 && nmsPlayer.g != null) {
               nmsPlayer.g.b(teleportPacket);
            }
         }
      }
   }

   public void setSlotNMS(EnumItemSlot itemslot, ItemStack itemstack) {
      super.setItemSlot(itemslot, itemstack, false);
   }

   @Override
   public boolean isDeadNMS() {
      return super.eh();
   }

   @Override
   public int getIdNMS() {
      return super.aA();
   }

   @Override
   public CraftHologram getHologram() {
      return this.hologram;
   }

   @Override
   public org.bukkit.entity.Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
   }

   public void a(ValueInput valueinput) {
   }

   protected void a(ValueOutput valueoutput) {
   }

   protected void addAdditionalSaveData(ValueOutput valueoutput, boolean includeAll) {
   }

   public boolean saveAsPassenger(ValueOutput valueoutput, boolean includeAll) {
      return false;
   }

   public boolean c(ValueOutput valueoutput) {
      return false;
   }

   public void saveWithoutId(ValueOutput valueoutput, boolean includeAll) {
   }

   public void d(ValueInput valueinput) {
   }
}
