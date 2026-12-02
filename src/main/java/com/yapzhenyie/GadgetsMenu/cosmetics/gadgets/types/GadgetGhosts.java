package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import java.util.HashMap;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Bat;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class GadgetGhosts extends Gadget {
   private boolean activated = false;
   private HashMap<Bat, ArmorStand> ghosts = new HashMap<>();

   public GadgetGhosts(UUID uuid) {
      super(uuid, GadgetType.GHOSTS);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.GADGET_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{GADGET}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         return true;
      }
   }

   @Override
   public void onClick() {
      this.activated = true;

      for (int i = 0; i < 8; i++) {
         Bat bat = (Bat)this.getPlayer().getWorld().spawn(this.getPlayer().getLocation().add(0.0, 1.0, 0.0), Bat.class);
         ArmorStand ghost = (ArmorStand)bat.getWorld().spawn(bat.getLocation(), ArmorStand.class);
         ghost.setSmall(true);
         ghost.setGravity(false);
         ghost.setVisible(false);
         ghost.setHelmet(new ItemStack(EnumMaterial.WITHER_SKELETON_SKULL.getType(), 1, (short)1));
         ghost.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
         bat.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
         bat.setPassenger(ghost);
         bat.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 240, 1));
         this.ghosts.put(bat, ghost);
      }

      Bukkit.getScheduler()
         .scheduleSyncDelayedTask(
            GadgetsMenu.getInstance(),
            new Runnable() {
               @Override
               public void run() {
                  if (GadgetGhosts.this.getPlayer().isOnline()
                     && GadgetsMenu.getPlayerManager(GadgetGhosts.this.getPlayer()).getCurrentGadget() != null
                     && GadgetsMenu.getPlayerManager(GadgetGhosts.this.getPlayer()).getCurrentGadget().getType() == GadgetGhosts.this.getType()) {
                     GadgetGhosts.this.clearAll();
                  } else {
                     GadgetGhosts.this.onClear();
                  }
               }
            },
            220L
         );
   }

   @Override
   public void onUpdate() {
   }

   @Override
   public void onClear() {
      this.clearAll();
      HandlerList.unregisterAll(this);
   }

   private void clearAll() {
      for (Bat bat : this.ghosts.keySet()) {
         bat.remove();
      }

      for (ArmorStand armorStand : this.ghosts.values()) {
         armorStand.remove();
      }

      this.ghosts.clear();
      this.activated = false;
   }
}
