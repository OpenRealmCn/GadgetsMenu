package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.CuboID;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.util.ArrayList;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.EulerAngle;

public class GadgetBBQGrill extends Gadget {
   private boolean activated = false;
   private ArrayList<ArmorStand> armorstands = new ArrayList<>();
   private Location centerLocation;

   public GadgetBBQGrill(UUID uuid) {
      super(uuid, GadgetType.BBQ_GRILL);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.GADGET_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{GADGET}", this.getType().getDisplayNameStripColor()));
         return false;
      } else if (!this.getPlayer().isOnGround()) {
         MessageType.NOT_ON_GROUND.send(this.getPlayer());
         return false;
      } else {
         Location loc1 = this.getPlayer().getLocation().clone().add(-1.0, 0.0, 0.0);
         Location loc2 = this.getPlayer().getLocation().clone().add(2.0, 2.0, 1.0);
         CuboID cuboid = new CuboID(loc1, loc2);
         if (!cuboid.isEmpty()) {
            MessageType.NOT_ENOUGH_SPACE.send(this.getPlayer());
            return false;
         } else {
            return true;
         }
      }
   }

   @Override
   public void onClick() {
      this.centerLocation = this.getPlayer().getLocation().getBlock().getLocation().clone();
      this.centerLocation.setYaw(-90.0F);
      this.centerLocation.add(1.2, -0.1, 0.5);
      ArmorStand as = (ArmorStand)this.getPlayer().getWorld().spawnEntity(this.centerLocation, EntityType.ARMOR_STAND);
      as.setVisible(true);
      as.setGravity(false);
      as.setSmall(true);
      as.setArms(false);
      as.setBasePlate(false);
      as.setLeftLegPose(new EulerAngle(0.0, 0.0, 5.56760031));
      as.setRightLegPose(new EulerAngle(0.0, 0.0, 0.698131701));

      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
            as.setSilent(true);
         }
      } catch (NoSuchMethodError var5) {
      }

      as.setHelmet(new ItemStack(Material.OBSIDIAN));
      as.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      this.armorstands.add(as);
      ArmorStand as1 = (ArmorStand)this.getPlayer().getWorld().spawnEntity(this.centerLocation.clone().add(0.0, 0.0, 0.435), EntityType.ARMOR_STAND);
      as1.setVisible(false);
      as1.setGravity(false);
      as1.setSmall(true);
      as1.setArms(false);
      as1.setBasePlate(false);

      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
            as1.setSilent(true);
         }
      } catch (NoSuchMethodError var4) {
      }

      as1.setHelmet(new ItemStack(Material.OBSIDIAN));
      as1.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      this.armorstands.add(as1);
      ArmorStand as2 = (ArmorStand)this.getPlayer().getWorld().spawnEntity(this.centerLocation.clone().add(0.0, 0.0, -0.435), EntityType.ARMOR_STAND);
      as2.setVisible(false);
      as2.setGravity(false);
      as2.setSmall(true);
      as2.setArms(false);
      as2.setBasePlate(false);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         as2.setSilent(true);
      }

      as2.setHelmet(new ItemStack(Material.OBSIDIAN));
      as2.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      this.armorstands.add(as2);
      Bukkit.getScheduler()
         .runTaskLater(
            GadgetsMenu.getInstance(),
            () -> {
               if (this.getPlayer().isOnline()
                  && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget() != null
                  && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget().getType() == this.getType()
                  && this.activated) {
                  this.clearAll();
               }
            },
            600L
         );
      this.activated = true;
   }

   @Override
   public void onUpdate() {
      if (this.activated) {
         Bukkit.getScheduler()
            .runTask(
               GadgetsMenu.getInstance(),
               () -> {
                  if (this.getPlayer().isOnline()
                     && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget() != null
                     && GadgetsMenu.getPlayerManager(this.getPlayer()).getCurrentGadget().getType() == this.getType()
                     && this.activated) {
                     ParticleEffect.SMOKE_NORMAL.display(this.centerLocation.clone().add(0.0, 1.3, 0.0), 0.15F, 0.0F, 0.15F, 0.0F, 3);
                     ParticleEffect.FLAME.display(this.centerLocation.clone().add(0.0, 1.1, 0.0), 0.1F, 0.0F, 0.1F, 0.0F, 1);
                  }
               }
            );
      }
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      for (ArmorStand as : this.armorstands) {
         as.remove();
      }

      this.armorstands.clear();
      this.centerLocation = null;
      this.activated = false;
   }
}
