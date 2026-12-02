package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import java.util.UUID;

public class CommonUtil {
   public static String generateUniqueId() {
      return String.format("%s-%s", GadgetsMenu.getInstance().getPluginName().toLowerCase(), UUID.randomUUID());
   }
}
