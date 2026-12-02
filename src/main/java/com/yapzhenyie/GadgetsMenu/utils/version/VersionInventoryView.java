package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.jetbrains.annotations.NotNull;

public class VersionInventoryView {
   public static String getTitle(@NotNull Player player) {
      try {
         Object view = player.getOpenInventory();
         Method method = ReflectionUtils.getMethod(view.getClass(), "getTitle");
         method.setAccessible(true);
         return (String)method.invoke(view);
      } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
         throw new RuntimeException(e);
      }
   }

   public static InventoryType getType(@NotNull Player player) {
      try {
         Object view = player.getOpenInventory();
         Method method = ReflectionUtils.getMethod(view.getClass(), "getType");
         method.setAccessible(true);
         return (InventoryType)method.invoke(view);
      } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
         throw new RuntimeException(e);
      }
   }
}
