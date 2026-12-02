package com.yapzhenyie.GadgetsMenu.utils;

import java.util.List;

public class BooleanUtil {
   public static boolean isTrue(String value) {
      return match(value, "on", "true", "enable", "enabled");
   }

   public static boolean isFalse(String value) {
      return match(value, "off", "false", "disable", "disabled");
   }

   public static boolean getBooleanValue(String value) {
      if (match(value, "on", "true", "enable", "enabled")) {
         return true;
      } else {
         return match(value, "off", "false", "disable", "disabled") ? false : false;
      }
   }

   public static boolean match(String value, String... var) {
      for (String st : var) {
         if (st.equalsIgnoreCase(value)) {
            return true;
         }
      }

      return false;
   }

   public static boolean match(String value, List<String> var) {
      String[] sa = new String[var.size()];

      for (int n = 0; n < sa.length; n++) {
         sa[n] = var.get(n);
      }

      return match(value, sa);
   }
}
