package com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;

public class MysteryBoxCraftingDate {
   private String date;

   public MysteryBoxCraftingDate() {
      Date date = new Date();
      SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss zzz");
      formatter.setTimeZone(TimeZone.getTimeZone("EST5EDT"));
      this.date = formatter.format(date);
   }

   public String getDate() {
      return this.date;
   }
}
