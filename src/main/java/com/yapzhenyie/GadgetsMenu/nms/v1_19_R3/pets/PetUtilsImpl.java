package com.yapzhenyie.GadgetsMenu.nms.v1_19_R3.pets;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.PetUtils;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftZombie;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Breedable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class PetUtilsImpl implements PetUtils {
   private final Entity entity;

   public PetUtilsImpl(Entity entity) {
      this.entity = entity;
   }

   @Override
   public void setBaby(boolean arg0) {
      try {
         if (this.entity.getType() == EntityType.ZOMBIE_VILLAGER || this.entity.getType() == EntityType.HUSK) {
            ((CraftZombie)this.entity).setBaby(arg0);
            return;
         }
      } catch (IllegalArgumentException var3) {
      }

      if (this.entity.getType() != EntityType.ZOMBIE && this.entity.getType() != EntityType.ZOMBIFIED_PIGLIN) {
         if (arg0) {
            ((Ageable)this.entity).setBaby();
         } else {
            ((Ageable)this.entity).setAdult();
         }

         ((Breedable)this.entity).setAgeLock(true);
      } else {
         ((CraftZombie)this.entity).setBaby(arg0);
      }
   }
}
