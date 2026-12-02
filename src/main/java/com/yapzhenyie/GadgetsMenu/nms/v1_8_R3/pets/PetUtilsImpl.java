package com.yapzhenyie.GadgetsMenu.nms.v1_8_R3.pets;

import com.yapzhenyie.GadgetsMenu.nms.interfaces.PetUtils;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftZombie;
import org.bukkit.entity.Ageable;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class PetUtilsImpl implements PetUtils {
   private Entity entity;

   public PetUtilsImpl(Entity entity) {
      this.entity = entity;
   }

   @Override
   public void setBaby(boolean arg0) {
      if (this.entity.getType() != EntityType.ZOMBIE && this.entity.getType() != EntityType.valueOf("PIG_ZOMBIE")) {
         if (arg0) {
            ((Ageable)this.entity).setBaby();
         } else {
            ((Ageable)this.entity).setAdult();
         }

         ((Ageable)this.entity).setAgeLock(true);
      } else {
         ((CraftZombie)this.entity).setBaby(arg0);
      }
   }
}
