package com.yapzhenyie.GadgetsMenu.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringUtils {
   public static String addPlaceholder(String text, String placeHolder, String replace) {
      if (text != null) {
         text = ChatUtil.format(text.replace(placeHolder, replace));
      }

      return text;
   }

   public static String addPlaceholders(String text, List<String> placeHolder, List<String> replace) {
      if (text != null) {
         if (placeHolder.size() != placeHolder.size()) {
            return text;
         }

         for (int i = 0; i < placeHolder.size(); i++) {
            text = ChatUtil.format(text.replace(placeHolder.get(i), replace.get(i)));
         }
      }

      return text;
   }

   public static List<String> addPlaceholder(List<String> text, String placeHolder, String replace) {
      ArrayList<String> newText = new ArrayList<>();
      if (text != null) {
         for (String s : text) {
            newText.add(ChatUtil.format(s.replace(placeHolder, replace)));
         }
      }

      return newText;
   }

   public static List<String> addPlaceholders(List<String> text, List<String> placeHolder, List<String> replace) {
      ArrayList<String> newText = new ArrayList<>();
      if (text != null) {
         for (String s : text) {
            if (placeHolder.size() != placeHolder.size()) {
               return text;
            }

            String lore = s;

            for (int i = 0; i < placeHolder.size(); i++) {
               lore = ChatUtil.format(lore.replace(placeHolder.get(i), replace.get(i)));
            }

            newText.add(lore);
         }
      }

      return newText;
   }

   public static List<String> combineLore(String lore, List<String> lore2) {
      ArrayList<String> itemLore = new ArrayList<>();
      if (lore != null) {
         itemLore.add(lore);
      }

      if (lore2 != null) {
         for (String s : lore2) {
            itemLore.add(ChatUtil.format(s));
         }
      }

      return itemLore;
   }

   public static List<String> combineStringList(List<String>... strList) {
      return Arrays.stream(strList).allMatch(x -> x == null)
         ? null
         : Arrays.stream(strList).filter(x -> x != null && x.size() > 0).flatMap(listContainer -> listContainer.stream()).collect(Collectors.toList());
   }
}
