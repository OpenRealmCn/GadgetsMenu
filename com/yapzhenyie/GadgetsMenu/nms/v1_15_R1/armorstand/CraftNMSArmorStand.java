package com.yapzhenyie.GadgetsMenu.nms.v1_15_R1.armorstand;

import java.util.Collection;
import org.bukkit.EntityEffect;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_15_R1.CraftServer;
import org.bukkit.craftbukkit.v1_15_R1.entity.CraftArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

public class CraftNMSArmorStand extends CraftArmorStand {
   public CraftNMSArmorStand(CraftServer server, EntityNMSArmorStand entity) {
      super(server, entity);
   }

   public CraftNMSArmorStand(CraftServer server, ArmorStandFollower entity) {
      super(server, entity);
   }

   public void remove() {
   }

   public void setArms(boolean arms) {
   }

   public void setBasePlate(boolean basePlate) {
   }

   public void setBodyPose(EulerAngle pose) {
   }

   public void setBoots(ItemStack item) {
   }

   public void setChestplate(ItemStack item) {
   }

   public void setHeadPose(EulerAngle pose) {
   }

   public void setHelmet(ItemStack item) {
   }

   public void setItemInHand(ItemStack item) {
   }

   public void setLeftArmPose(EulerAngle pose) {
   }

   public void setLeftLegPose(EulerAngle pose) {
   }

   public void setLeggings(ItemStack item) {
   }

   public void setRightArmPose(EulerAngle pose) {
   }

   public void setRightLegPose(EulerAngle pose) {
   }

   public void setSmall(boolean small) {
   }

   public void setVisible(boolean visible) {
   }

   public void setMarker(boolean marker) {
   }

   public boolean addPotionEffect(PotionEffect effect) {
      return false;
   }

   public boolean addPotionEffect(PotionEffect effect, boolean param) {
      return false;
   }

   public boolean addPotionEffects(Collection<PotionEffect> effects) {
      return false;
   }

   public void setRemoveWhenFarAway(boolean remove) {
   }

   public void setAI(boolean ai) {
   }

   public void setCanPickupItems(boolean pickup) {
   }

   public void setCollidable(boolean collidable) {
   }

   public void setGliding(boolean gliding) {
   }

   public boolean setLeashHolder(Entity holder) {
      return false;
   }

   public void setVelocity(Vector vel) {
   }

   public boolean teleport(Location loc) {
      return false;
   }

   public boolean teleport(Entity entity) {
      return false;
   }

   public boolean teleport(Location loc, TeleportCause cause) {
      return false;
   }

   public boolean teleport(Entity entity, TeleportCause cause) {
      return false;
   }

   public void setFireTicks(int ticks) {
   }

   public boolean setPassenger(Entity entity) {
      return false;
   }

   public boolean eject() {
      return false;
   }

   public boolean leaveVehicle() {
      return false;
   }

   public void playEffect(EntityEffect effect) {
   }

   public void setCustomName(String name) {
   }

   public void setCustomNameVisible(boolean flag) {
   }

   public void setGlowing(boolean flag) {
   }

   public void setGravity(boolean gravity) {
   }

   public void setInvulnerable(boolean flag) {
   }

   public void setMomentum(Vector value) {
   }

   public void setSilent(boolean flag) {
   }

   public void setTicksLived(int value) {
   }
}
