package com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.ParticleEffect;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Item;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class GadgetPoopBomb extends Gadget {
   private boolean activated = false;
   private ArrayList<Item> items = new ArrayList<>();

   public GadgetPoopBomb(UUID uuid) {
      super(uuid, GadgetType.POOP_BOMB);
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
      final Item item = this.getPlayer().getWorld().dropItem(this.getPlayer().getLocation(), new ItemStack(EnumMaterial.COCOA_BEANS.getType(), 2, (short)3));
      item.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      item.setPickupDelay(Integer.MAX_VALUE);
      this.items.add(item);
      this.activated = true;
      SoundEffect.ENTITY_VILLAGER_HURT.playSound(item);
      (new BukkitRunnable() {
            int step = 0;

            public void run() {
               Random r = new Random();
               this.step++;
               if (GadgetPoopBomb.this.getPlayer().isOnline()
                  && GadgetsMenu.getPlayerManager(GadgetPoopBomb.this.getPlayer()).getCurrentGadget() != null
                  && GadgetsMenu.getPlayerManager(GadgetPoopBomb.this.getPlayer()).getCurrentGadget().getType() == GadgetPoopBomb.this.getType()) {
                  if (this.step <= 60) {
                     if (r.nextInt(100) + 1 <= 70) {
                        for (int i = 0; i < 2; i++) {
                           Location location = GadgetPoopBomb.this.items.get(r.nextInt(GadgetPoopBomb.this.items.size())).getLocation();
                           Item item2 = item.getWorld().dropItem(location, ItemUtils.item(UUID.randomUUID().toString(), EnumMaterial.COCOA_BEANS, 3));
                           item2.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
                           item2.setVelocity(new Vector((r.nextDouble() - 0.5) / 2.0, 0.2, (r.nextDouble() - 0.5) / 2.0));
                           item2.setPickupDelay(Integer.MAX_VALUE);
                           ParticleEffect.ENCHANTMENT_TABLE.display(item2.getLocation(), 1.0F, 0.3F, 1.0F, 1.0F, 3);
                           SoundEffect.ENTITY_ITEM_PICKUP.playSound(item2);
                           GadgetPoopBomb.this.items.add(item2);
                        }
                     }
                  } else {
                     GadgetPoopBomb.this.clearAll();
                     this.cancel();
                  }
               } else {
                  this.step = 61;
                  GadgetPoopBomb.this.clearAll();
               }
            }
         })
         .runTaskTimer(GadgetsMenu.getInstance(), 10L, 3L);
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
      for (Item item : this.items) {
         ParticleEffect.SMOKE_LARGE.display(item.getLocation(), 0.2F, 4);
         SoundEffect.ENTITY_GENERIC_EXPLODE.playSound(item, 0.5F, 1.0F);
         item.remove();
      }

      this.items.clear();
      this.activated = false;
   }
}
