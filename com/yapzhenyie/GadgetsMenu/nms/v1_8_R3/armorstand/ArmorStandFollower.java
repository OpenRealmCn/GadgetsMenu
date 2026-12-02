package com.yapzhenyie.GadgetsMenu.nms.v1_8_R3.armorstand;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.utils.MathUtil;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.UUID;
import net.minecraft.server.v1_8_R3.AxisAlignedBB;
import net.minecraft.server.v1_8_R3.DamageSource;
import net.minecraft.server.v1_8_R3.EntityArmorStand;
import net.minecraft.server.v1_8_R3.EntityHuman;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.EntityTypes;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_8_R3.Vec3D;
import net.minecraft.server.v1_8_R3.World;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class ArmorStandFollower extends EntityArmorStand implements NMSArmorStand {
   private UUID uuid;
   private double additionY = 2.0;
   private boolean lockTick;

   public ArmorStandFollower(World world) {
      super(world);
   }

   public ArmorStandFollower(World world, Player player) {
      super(world);
      this.uuid = player.getUniqueId();
      super.setInvisible(true);
      super.setSmall(true);
      super.setArms(false);
      super.setGravity(true);
      super.setBasePlate(true);

      try {
         ReflectionUtils.setPrivateField(EntityArmorStand.class, this, "bi", Integer.MAX_VALUE);
      } catch (Exception var4) {
      }

      this.forceSetBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0));
   }

   public void b(NBTTagCompound nbttagcompound) {
   }

   public boolean c(NBTTagCompound nbttagcompound) {
      return false;
   }

   public boolean d(NBTTagCompound nbttagcompound) {
      return false;
   }

   public void e(NBTTagCompound nbttagcompound) {
   }

   public void f(NBTTagCompound nbttagcompound) {
   }

   public void a(NBTTagCompound nbttagcompound) {
   }

   public boolean isInvulnerable(DamageSource source) {
      return true;
   }

   public void setCustomName(String customName) {
   }

   public void setCustomNameVisible(boolean visible) {
   }

   public boolean a(EntityHuman human, Vec3D vec3d) {
      return true;
   }

   public boolean d(int i, ItemStack item) {
      return false;
   }

   public void setEquipment(int i, ItemStack itemstack) {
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
      return super.getId();
   }

   public void t_() {
      if (Bukkit.getPlayer(this.uuid) != null && (Bukkit.getPlayer(this.uuid) == null || Bukkit.getPlayer(this.uuid).isOnline())) {
         EntityPlayer p = ((CraftPlayer)Bukkit.getPlayer(this.uuid)).getHandle();
         this.setPosition(p.locX, p.locY + this.additionY, p.locZ);
         this.yaw = p.yaw;
         this.pitch = p.pitch;
      } else {
         this.killEntityNMS();
      }
   }

   public void makeSound(String sound, float f, float f1) {
   }

   @Override
   public void setCustomNameNMS(String name) {
      if (name != null && name.length() > 300) {
         name = name.substring(0, 300);
      }

      super.setCustomName(name);
      super.setCustomNameVisible(name != null && !name.isEmpty());
   }

   @Override
   public String getCustomNameNMS() {
      return super.getCustomName();
   }

   @Override
   public Location getLocationNMS() {
      return new Location(this.world.getWorld(), this.locX, this.locY, this.locZ, this.yaw, this.pitch);
   }

   @Override
   public void setLocationNMS(double x, double y, double z) {
      super.setPosition(x, y, z);
      PacketPlayOutEntityTeleport teleportPacket = new PacketPlayOutEntityTeleport(
         this.getIdNMS(),
         MathHelper.floor(this.locX * 32.0),
         MathHelper.floor(this.locY * 32.0),
         MathHelper.floor(this.locZ * 32.0),
         (byte)(this.yaw * 256.0F / 360.0F),
         (byte)(this.pitch * 256.0F / 360.0F),
         this.onGround
      );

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

   public void setAdditionY(double y) {
      this.additionY = y;
   }

   public void setSlotNMS(int itemslot, ItemStack itemstack) {
      super.setEquipment(itemslot, itemstack);
   }

   @Override
   public boolean isDeadNMS() {
      return super.dead;
   }

   @Override
   public void killEntityNMS() {
      super.dead = true;
   }

   @Override
   public int getIdNMS() {
      return super.getId();
   }

   @Override
   public Entity getBukkitEntityNMS() {
      return this.getBukkitEntity();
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

   public static void registerEntity() {
      try {
         Class<EntityTypes> entityTypeClass = EntityTypes.class;
         Field c = entityTypeClass.getDeclaredField("c");
         c.setAccessible(true);
         HashMap<String, Class<?>> c_map = (HashMap<String, Class<?>>)c.get(null);
         c_map.put("CustomArmorStandFollower", ArmorStandFollower.class);
         Field d = entityTypeClass.getDeclaredField("d");
         d.setAccessible(true);
         HashMap<Class<?>, String> d_map = (HashMap<Class<?>, String>)d.get(null);
         d_map.put(ArmorStandFollower.class, "CustomArmorStandFollower");
         Field e = entityTypeClass.getDeclaredField("e");
         e.setAccessible(true);
         HashMap<Integer, Class<?>> e_map = (HashMap<Integer, Class<?>>)e.get(null);
         e_map.put(30, ArmorStandFollower.class);
         Field f = entityTypeClass.getDeclaredField("f");
         f.setAccessible(true);
         HashMap<Class<?>, Integer> f_map = (HashMap<Class<?>, Integer>)f.get(null);
         f_map.put(ArmorStandFollower.class, 30);
         Field g = entityTypeClass.getDeclaredField("g");
         g.setAccessible(true);
         HashMap<String, Integer> g_map = (HashMap<String, Integer>)g.get(null);
         g_map.put("CustomArmorStandFollower", 30);
      } catch (Exception e) {
         LoggerManager.warn("Failed to register custom ArmorStand follower.");
         e.printStackTrace();
      }
   }

   @Override
   public CraftHologram getHologram() {
      return null;
   }
}
