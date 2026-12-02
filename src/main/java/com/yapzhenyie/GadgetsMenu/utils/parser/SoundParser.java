package com.yapzhenyie.GadgetsMenu.utils.parser;

import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class SoundParser {
   private SoundEffect soundEffect;
   private Float volume = null;
   private Float pitch = null;

   public SoundParser(SoundEffect soundEffect) {
      this.soundEffect = soundEffect;
   }

   public SoundParser(String soundStr) {
      Validate.notNull(soundStr);
      if (!soundStr.contains(":")) {
         this.soundEffect = SoundEffect.valueOfSound(soundStr);
      } else {
         String[] soundStrList = soundStr.split(":", 3);
         this.soundEffect = SoundEffect.valueOfSound(soundStrList[0]);
         if (soundStrList.length > 1) {
            try {
               this.volume = Float.parseFloat(soundStrList[1]);
            } catch (NumberFormatException e) {
               e.printStackTrace();
               this.volume = 1.0F;
            }

            if (soundStrList.length > 2) {
               try {
                  this.pitch = Float.parseFloat(soundStrList[2]);
               } catch (NumberFormatException e) {
                  e.printStackTrace();
                  this.pitch = 1.0F;
               }
            }
         }
      }
   }

   public SoundEffect getSoundEffect() {
      return this.soundEffect;
   }

   public Float getVolume() {
      return this.volume;
   }

   public Float getPitch() {
      return this.pitch;
   }

   public void playSound(Entity entity) {
      Validate.notNull(entity);
      if (this.soundEffect.getName() != "") {
         entity.getWorld()
            .playSound(
               entity.getLocation(),
               this.getSoundEffect().getSound(),
               this.getVolume() == null ? 1.0F : this.getVolume(),
               this.getPitch() == null ? 1.0F : this.getPitch()
            );
      }
   }

   public void playSound(Entity entity, float defaultVolume, float defaultPitch) {
      Validate.notNull(entity);
      if (this.soundEffect.getName() != "") {
         if (entity instanceof Player) {
            ((Player)entity)
               .playSound(
                  entity.getLocation(),
                  this.getSoundEffect().getSound(),
                  this.getVolume() == null ? defaultVolume : this.getVolume(),
                  this.getPitch() == null ? defaultPitch : this.getPitch()
               );
         } else {
            entity.getWorld()
               .playSound(
                  entity.getLocation(),
                  this.getSoundEffect().getSound(),
                  this.getVolume() == null ? defaultVolume : this.getVolume(),
                  this.getPitch() == null ? defaultPitch : this.getPitch()
               );
         }
      }
   }

   @Override
   public String toString() {
      return "SoundParser{soundEffect=" + this.soundEffect + ", volume=" + this.volume + ", pitch=" + this.pitch + '}';
   }

   public static SoundParser parse(String soundStr) {
      return new SoundParser(soundStr);
   }
}
