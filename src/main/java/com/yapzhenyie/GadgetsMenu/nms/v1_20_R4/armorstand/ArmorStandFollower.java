package com.yapzhenyie.GadgetsMenu.nms.v1_20_R4.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_20_R4.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import java.util.UUID;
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
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_20_R4.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_20_R4.util.CraftChatMessage;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class ArmorStandFollower extends EntityArmorStand implements NMSArmorStand {
   private UUID uuid;
   private double additionY = 2.0;
   private boolean lockTick;
   private CraftEntity bukkitEntity;

   public ArmorStandFollower(World world) {
      super(EntityTypes.d, world);
   }

   public ArmorStandFollower(World world, Player player) {
      super(EntityTypes.d, world);
      this.uuid = player.getUniqueId();
      super.k(true);
      super.t(true);
      super.a(false);
      super.f(true);
      super.b(true);
      super.u(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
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
      return super.al();
   }

   public void l() {
      if (((net.minecraft.world.entity.Entity)this).aI) {
         ((net.minecraft.world.entity.Entity)this).aI = false;
      }

      if (Bukkit.getPlayer(this.uuid) != null && (Bukkit.getPlayer(this.uuid) == null || Bukkit.getPlayer(this.uuid).isOnline())) {
         EntityPlayer p = ((CraftPlayer)Bukkit.getPlayer(this.uuid)).getHandle();
         super.a_(p.du(), p.dw() + this.additionY, p.dA());
         super.r(p.dF());
         super.s(p.dH());
      } else {
         this.killEntityNMS();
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

   public void setAdditionY(double y) {
      this.additionY = y;
   }

   public void setSlotNMS(EnumItemSlot itemslot, ItemStack itemstack) {
      super.setItemSlot(itemslot, itemstack, false);
   }

   @Override
   public boolean isDeadNMS() {
      return super.dK();
   }

   @Override
   public void killEntityNMS() {
      super.b(RemovalReason.b);
   }

   @Override
   public int getIdNMS() {
      return super.al();
   }

   @Override
   public Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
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
   public CraftHologram getHologram() {
      return null;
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
