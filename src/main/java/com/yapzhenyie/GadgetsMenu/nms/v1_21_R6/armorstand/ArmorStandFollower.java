package com.yapzhenyie.GadgetsMenu.nms.v1_21_R6.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.v1_21_R6.NullBoundingBox;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import java.util.UUID;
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
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_21_R6.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_21_R6.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_21_R6.util.CraftChatMessage;
import org.bukkit.entity.Player;

public class ArmorStandFollower extends EntityArmorStand implements NMSArmorStand {
   private UUID uuid;
   private double additionY = 2.0;
   private boolean lockTick;
   private CraftEntity bukkitEntity;

   public ArmorStandFollower(World world) {
      super(EntityTypes.h, world);
   }

   public ArmorStandFollower(World world, Player player) {
      super(EntityTypes.h, world);
      this.uuid = player.getUniqueId();
      super.l(true);
      super.u(true);
      super.a(false);
      super.g(true);
      super.b(true);
      super.v(true);
      super.collides = false;
      this.forceSetBoundingBox(new NullBoundingBox());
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

   public int az() {
      return super.az();
   }

   public void g() {
      if (((net.minecraft.world.entity.Entity)this).bc) {
         ((net.minecraft.world.entity.Entity)this).bc = false;
      }

      if (Bukkit.getPlayer(this.uuid) != null && (Bukkit.getPlayer(this.uuid) == null || Bukkit.getPlayer(this.uuid).isOnline())) {
         EntityPlayer p = ((CraftPlayer)Bukkit.getPlayer(this.uuid)).getHandle();
         super.a_(p.dK(), p.dM() + this.additionY, p.dQ());
         super.v(p.dX());
         super.w(p.dZ());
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
      super.p(name != null && !name.isEmpty());
   }

   @Override
   public String getCustomNameNMS() {
      return super.ar().toString();
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.an().getWorld(), this.dK(), this.dM(), this.dQ(), this.dX(), this.dZ());
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.a_(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this.az(), PositionMoveRotation.a(this), Relative.k, this.aS());

      for (Object obj : super.an().C()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.dK() - super.dK()) + MathUtil.square(nmsPlayer.dQ() - super.dQ());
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
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(this.az(), PositionMoveRotation.a(this), Relative.k, this.aS());

      for (Object obj : super.an().C()) {
         if (obj instanceof EntityPlayer nmsPlayer) {
            double distanceSquared = MathUtil.square(nmsPlayer.dK() - super.dK()) + MathUtil.square(nmsPlayer.dQ() - super.dQ());
            if (distanceSquared < 8192.0 && nmsPlayer.g != null) {
               nmsPlayer.g.b(teleportPacket);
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
      return super.ec();
   }

   @Override
   public void killEntityNMS() {
      super.c(RemovalReason.b);
   }

   @Override
   public int getIdNMS() {
      return super.az();
   }

   @Override
   public org.bukkit.entity.Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
   }

   @Override
   public void setLockTick(boolean lock) {
      this.lockTick = lock;
   }

   public void c(WorldServer worldserver) {
   }

   public CraftEntity getBukkitEntity() {
      if (this.bukkitEntity == null) {
         this.bukkitEntity = new CraftNMSArmorStand(super.an().getCraftServer(), this);
      }

      return this.bukkitEntity;
   }

   @Override
   public CraftHologram getHologram() {
      return null;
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
