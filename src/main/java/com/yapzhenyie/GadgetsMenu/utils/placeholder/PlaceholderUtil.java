package com.yapzhenyie.GadgetsMenu.utils.placeholder;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.hook.placeholder.HookPlaceholder;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import java.util.List;
import java.util.regex.Pattern;
import org.bukkit.OfflinePlayer;

public class PlaceholderUtil {
   public static final Pattern PLACEHOLDER_PATTERN = Pattern.compile("[{]([^{}]+)[}]");

   public static boolean hasPlaceholder(String text) {
      return text != null && PLACEHOLDER_PATTERN.matcher(text).find();
   }

   public static String setPlaceholders(OfflinePlayer player, String text) {
      if (text == null) {
         return null;
      }

      if (player == null) {
         return text;
      }

      String finalResult = text;

      for (HookPlaceholder hook : GadgetsMenu.getPlaceholderHookList()) {
         finalResult = hook.setPlaceholders(player, text);
      }

      return ChatUtil.format(finalResult);
   }

   public static List<String> setPlaceholders(OfflinePlayer player, List<String> text) {
      if (text != null && !text.isEmpty() && player != null) {
         List<String> finalResult = text;

         for (HookPlaceholder hook : GadgetsMenu.getPlaceholderHookList()) {
            finalResult = hook.setPlaceholders(player, text);
         }

         return ChatUtil.format(finalResult);
      } else {
         return text;
      }
   }
}
