package com.yapzhenyie.GadgetsMenu.utils.mysteryboxes.utils;

import com.yapzhenyie.GadgetsMenu.utils.MessageType;

public class ExpiryDateCounter {
   private long distance;
   private int days;
   private int hours;
   private int minutes;
   private int seconds;
   private String secondMsg = MessageType.SECOND.getFormatMessage().toLowerCase();
   private String secondsMsg = MessageType.SECONDS.getFormatMessage().toLowerCase();
   private String minuteMsg = MessageType.MINUTE.getFormatMessage().toLowerCase();
   private String minutesMsg = MessageType.MINUTES.getFormatMessage().toLowerCase();
   private String hourMsg = MessageType.HOUR.getFormatMessage().toLowerCase();
   private String hoursMsg = MessageType.HOURS.getFormatMessage().toLowerCase();
   private String dayMsg = MessageType.DAY.getFormatMessage().toLowerCase();
   private String daysMsg = MessageType.DAYS.getFormatMessage().toLowerCase();

   public ExpiryDateCounter(long distance) {
      this.distance = distance;
      this.days = 0;
      this.hours = 0;
      this.minutes = 0;
      this.seconds = 0;
   }

   public String getFormat() {
      if (this.distance <= 0L) {
         return "0 " + this.secondMsg;
      }

      if (this.distance >= 86400L) {
         this.days = (int)(this.days + this.distance / 86400L);
         this.distance = this.distance - this.days * 86400;
      }

      if (this.distance >= 3600L) {
         this.hours = (int)(this.hours + this.distance / 3600L);
         this.distance = this.distance - this.hours * 3600;
      }

      if (this.distance >= 60L) {
         this.minutes = (int)(this.minutes + this.distance / 60L);
         this.distance = this.distance - this.minutes * 60;
      }

      if (this.distance < 60L) {
         this.seconds = (int)(this.seconds + this.distance);
         this.distance = this.distance - this.seconds;
         if (this.distance > 0L) {
            this.getFormat();
         }
      }

      String format = "0 " + this.secondMsg;
      if (this.days > 0) {
         if (this.days == 1) {
            format = this.days + " " + this.dayMsg;
         } else {
            format = this.days + " " + this.daysMsg;
         }

         if (this.hours > 0) {
            if (this.hours == 1) {
               format = format + ", " + this.hours + " " + this.hourMsg;
            } else {
               format = format + ", " + this.hours + " " + this.hoursMsg;
            }
         }
      } else if (this.days == 0 && this.hours > 0) {
         if (this.hours == 1) {
            format = this.hours + " " + this.hourMsg;
         } else {
            format = this.hours + " " + this.hoursMsg;
         }

         if (this.minutes > 0) {
            if (this.minutes == 1) {
               format = format + ", " + this.minutes + " " + this.minuteMsg;
            } else {
               format = format + ", " + this.minutes + " " + this.minutesMsg;
            }
         }
      } else if (this.days == 0 && this.hours == 0 && this.minutes > 0) {
         if (this.minutes == 1) {
            format = this.minutes + " " + this.minuteMsg;
         } else {
            format = this.minutes + " " + this.minutesMsg;
         }

         if (this.seconds > 0) {
            if (this.seconds == 1) {
               format = format + ", " + this.seconds + " " + this.secondMsg;
            } else {
               format = format + ", " + this.seconds + " " + this.secondsMsg;
            }
         }
      } else if (this.days != 0 || this.hours != 0 || this.minutes != 0 || this.seconds <= 0) {
         format = "0 " + this.secondMsg;
      } else if (this.seconds == 1) {
         format = this.seconds + " " + this.secondMsg;
      } else {
         format = this.seconds + " " + this.secondsMsg;
      }

      return format;
   }

   public int getSeconds() {
      if (this.distance < 0L) {
         return 0;
      }

      if (this.distance >= 60L) {
         this.seconds = (int)(this.seconds + this.distance);
         this.distance = this.distance - this.seconds;
         if (this.seconds > 0) {
            this.getSeconds();
         }
      }

      return this.seconds;
   }

   public int getMinutes() {
      if (this.distance < 0L) {
         return 0;
      }

      if (this.distance >= 60L) {
         this.minutes = (int)(this.minutes + this.distance / 60L);
         this.distance = this.distance - this.minutes * 60;
         if (this.distance >= 60L) {
            this.getMinutes();
         }
      }

      return this.minutes;
   }

   public int getHours() {
      if (this.distance < 0L) {
         return 0;
      }

      if (this.distance >= 3600L) {
         this.hours = (int)(this.hours + this.distance / 3600L);
         this.distance = this.distance - this.hours * 3600;
         if (this.distance >= 3600L) {
            this.getHours();
         }
      }

      return this.hours;
   }

   public int getDays() {
      if (this.distance < 0L) {
         return 0;
      }

      if (this.distance >= 86400L) {
         this.days = (int)(this.days + this.distance / 86400L);
         this.distance = this.distance - this.days * 86400;
         if (this.distance >= 86400L) {
            this.getDays();
         }
      }

      return this.days;
   }
}
