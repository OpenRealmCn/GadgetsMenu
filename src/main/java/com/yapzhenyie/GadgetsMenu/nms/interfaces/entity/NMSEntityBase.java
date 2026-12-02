package com.yapzhenyie.GadgetsMenu.nms.interfaces.entity;

import com.yapzhenyie.GadgetsMenu.holograms.CraftHologram;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface NMSEntityBase {
   void setLockTick(boolean var1);

   Location getLocationNMS();

   void setLocationNMS(double var1, double var3, double var5);

   boolean isDeadNMS();

   void killEntityNMS();

   int getIdNMS();

   Entity getBukkitEntityNMS();

   CraftHologram getHologram();
}
