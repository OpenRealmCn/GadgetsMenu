package com.yapzhenyie.GadgetsMenu.utils.version;

import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.bukkit.event.inventory.InventoryEvent;
import org.bukkit.inventory.Inventory;

public class VersionInventory {
   private static final String FOREIGN_INVENTORY_TITLE = " GadgetsMenu:foreign ";

   public static Inventory getTopInventory(InventoryEvent event) {
      try {
         Object view = event.getView();
         Method getTopInventory = view.getClass().getMethod("getTopInventory");
         getTopInventory.setAccessible(true);
         return (Inventory)getTopInventory.invoke(view);
      } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
         throw new RuntimeException(e);
      }
   }

   public static Inventory getBottomInventory(InventoryEvent event) {
      try {
         Object view = event.getView();
         Method method = ReflectionUtils.getMethod(view.getClass(), "getBottomInventory");
         method.setAccessible(true);
         return (Inventory)method.invoke(view);
      } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
         throw new RuntimeException(e);
      }
   }

   public static String getTitle(InventoryEvent event) {
      return getTitle(event, false);
   }

   public static String getTitle(InventoryEvent event, boolean gadgetsMenuOnly) {
      try {
         if (gadgetsMenuOnly) {
            Inventory topInventory = event.getInventory();
            if (topInventory != null && topInventory.getHolder() != null) {
               return " GadgetsMenu:foreign ";
            }
         }

         Object view = event.getView();
         Method method = ReflectionUtils.getMethod(view.getClass(), "getTitle");
         method.setAccessible(true);
         return (String)method.invoke(view);
      } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
         throw new RuntimeException(e);
      }
   }
}
