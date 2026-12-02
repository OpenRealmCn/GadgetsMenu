package com.yapzhenyie.GadgetsMenu.cosmetics.morphs.types;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.MessageType;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.items.ItemUtils;
import java.util.ArrayList;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.entity.Item;
import org.bukkit.event.HandlerList;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.Vector;

public class MorphSpider extends Morph {
   private boolean activated = false;
   private ArrayList<Item> items = new ArrayList<>();

   public MorphSpider(UUID uuid) {
      super(uuid, MorphType.SPIDER);
   }

   @Override
   protected boolean checkRequirements() {
      if (this.activated) {
         this.getPlayer()
            .sendMessage(MessageType.MORPH_SKILL_IS_ACTIVATED.setPlaceholders(this.getPlayer()).replace("{MORPH}", this.getType().getDisplayNameStripColor()));
         return false;
      } else {
         return true;
      }
   }

   @Override
   void onClick() {
      this.activated = true;
      SoundEffect.ENTITY_SPIDER_AMBIENT.playSound(this.getPlayer());
      Bukkit.getScheduler()
         .runTaskLater(
            GadgetsMenu.getInstance(),
            new Runnable() {
               @Override
               public void run() {
                  for (int i = 1; i <= 13; i++) {
                     Item eggs = MorphSpider.this.getPlayer()
                        .getWorld()
                        .dropItem(MorphSpider.this.getPlayer().getLocation(), ItemUtils.item(UUID.randomUUID().toString(), EnumMaterial.COBWEB, 0));
                     eggs.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
                     eggs.setVelocity(new Vector((GadgetsMenu.random().nextDouble() - 0.5) / 1.7, 0.3, (GadgetsMenu.random().nextDouble() - 0.5) / 1.7));
                     MorphSpider.this.items.add(eggs);
                  }

                  SoundEffect.ENTITY_SPIDER_STEP.playSound(MorphSpider.this.getPlayer().getLocation());
                  Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), new Runnable() {
                     @Override
                     public void run() {
                        MorphSpider.this.clearAll();
                     }
                  }, 80L);
               }
            },
            20L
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
      for (Item item : this.items) {
         item.remove();
      }

      this.items.clear();
      this.activated = false;
   }
}
