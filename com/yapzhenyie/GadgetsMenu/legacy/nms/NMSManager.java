package com.yapzhenyie.GadgetsMenu.legacy.nms;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.spigotmc.event.entity.EntityDismountEvent;

public class NMSManager {
   public void passengerDismount(EntityDismountEvent event) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         try {
            if (!ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY.getClass("CraftPlayer").isInstance(event.getDismounted())) {
               return;
            }

            event.getDismounted().setPassenger(null);
            Bukkit.getScheduler()
               .runTaskLater(
                  GadgetsMenu.getInstance(),
                  () -> {
                     try {
                        Method getHandle = ReflectionUtils.getMethod(
                           "CraftPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY), "getHandle"
                        );
                        Object packet = ReflectionUtils.getConstructor(
                              ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutMount", "network.protocol.game"),
                              ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("Entity", "world.entity")
                           )
                           .newInstance(getHandle.invoke(event.getDismounted()));

                        for (Player p : Bukkit.getOnlinePlayers()) {
                           ReflectionUtils.sendPacket(p, packet);
                        }
                     } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | SecurityException | InstantiationException e) {
                        e.printStackTrace();
                     }
                  },
                  2L
               );
         } catch (ClassNotFoundException e) {
            e.printStackTrace();
         }
      }
   }
}
