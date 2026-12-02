package depend.xxmicloxx.NoteBlockAPI.utils;

import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;

public enum EnumSound {
   BLOCK_NOTE_BLOCK_BANJO("block.note_block.banjo", "", "", "BLOCK_NOTE_BLOCK_BANJO"),
   BLOCK_NOTE_BLOCK_BASEDRUM("block.note_block.basedrum", "BLOCK_NOTE_BASEDRUM", "NOTE_BASS_DRUM", "BLOCK_NOTE_BLOCK_BASEDRUM"),
   BLOCK_NOTE_BLOCK_BASS("block.note_block.bass", "BLOCK_NOTE_BASS", "NOTE_BASS", "BLOCK_NOTE_BLOCK_BASS"),
   BLOCK_NOTE_BLOCK_BELL("block.note_block.bell", "BLOCK_NOTE_BELL", "", "BLOCK_NOTE_BLOCK_BELL"),
   BLOCK_NOTE_BLOCK_BIT("block.note_block.bit", "", "", "BLOCK_NOTE_BLOCK_BIT"),
   BLOCK_NOTE_BLOCK_CHIME("block.note_block.chime", "BLOCK_NOTE_CHIME", "", "BLOCK_NOTE_BLOCK_CHIME"),
   BLOCK_NOTE_BLOCK_COW_BELL("block.note_block.cow_bell", "", "", "BLOCK_NOTE_BLOCK_COW_BELL"),
   BLOCK_NOTE_BLOCK_DIDGERIDOO("block.note_block.didgeridoo", "", "", "BLOCK_NOTE_BLOCK_DIDGERIDOO"),
   BLOCK_NOTE_BLOCK_FLUTE("block.note_block.flute", "BLOCK_NOTE_FLUTE", "", "BLOCK_NOTE_BLOCK_FLUTE"),
   BLOCK_NOTE_BLOCK_GUITAR("block.note_block.guitar", "BLOCK_NOTE_GUITAR", "", "BLOCK_NOTE_BLOCK_GUITAR"),
   BLOCK_NOTE_BLOCK_HARP("block.note_block.harp", "BLOCK_NOTE_HARP", "NOTE_PIANO", "BLOCK_NOTE_BLOCK_HARP"),
   BLOCK_NOTE_BLOCK_HAT("block.note_block.hat", "BLOCK_NOTE_HAT", "NOTE_STICKS", "BLOCK_NOTE_BLOCK_HAT"),
   BLOCK_NOTE_BLOCK_IRON_XYLOPHONE("block.note_block.iron_xylophone", "", "", "BLOCK_NOTE_BLOCK_IRON_XYLOPHONE"),
   BLOCK_NOTE_BLOCK_PLING("block.note_block.pling", "BLOCK_NOTE_PLING", "NOTE_PLING", "BLOCK_NOTE_BLOCK_PLING"),
   BLOCK_NOTE_BLOCK_SNARE("block.note_block.snare", "BLOCK_NOTE_SNARE", "NOTE_SNARE_DRUM", "BLOCK_NOTE_BLOCK_SNARE"),
   BLOCK_NOTE_BLOCK_XYLOPHONE("block.note_block.xylophone", "BLOCK_NOTE_XYLOPHONE", "", "BLOCK_NOTE_BLOCK_XYLOPHONE");

   private String key;
   private String newName;
   private String legacyName;
   private String latestName;
   private static final HashMap<EnumSound, Sound> SOUND_MAP = new HashMap<>();

   EnumSound(String key, String newName, String legacyName, String latestName) {
      this.key = key;
      this.newName = newName;
      this.legacyName = legacyName;
      this.latestName = latestName;
   }

   public Sound getSound() {
      return SOUND_MAP.get(this);
   }

   static {
      Class soundClazz = null;
      Method valueOfMethod = null;

      try {
         if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R2)) {
            soundClazz = Class.forName("org.bukkit.Sound");
            valueOfMethod = ReflectionUtils.getMethod(soundClazz, "valueOf", String.class);
         }

         for (EnumSound soundEffect : values()) {
            Sound sound = null;

            try {
               if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R2)) {
                  sound = (Sound)Registry.SOUNDS.getOrThrow(NamespacedKey.minecraft(soundEffect.key));
               } else if (VersionManager.isServerVersionBetween(ServerVersion.v1_8_R1, ServerVersion.v1_9_R1)) {
                  if (soundEffect.legacyName == "") {
                     sound = (Sound)valueOfMethod.invoke(soundClazz, "NOTE_PIANO");
                  } else {
                     sound = (Sound)valueOfMethod.invoke(soundClazz, soundEffect.legacyName);
                  }
               } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
                  try {
                     if (soundEffect.latestName == "") {
                        sound = (Sound)valueOfMethod.invoke(soundClazz, soundEffect.newName);
                     } else {
                        sound = (Sound)valueOfMethod.invoke(soundClazz, soundEffect.latestName);
                     }
                  } catch (Exception e) {
                     sound = (Sound)valueOfMethod.invoke(soundClazz, "BLOCK_NOTE_BLOCK_HARP");
                  }
               } else {
                  try {
                     sound = (Sound)valueOfMethod.invoke(soundClazz, soundEffect.newName.length() == 0 ? "BLOCK_NOTE_PLING" : soundEffect.newName);
                  } catch (IllegalArgumentException e) {
                     sound = (Sound)valueOfMethod.invoke(soundClazz, "BLOCK_NOTE_PLING");
                  }
               }
            } catch (Exception e) {
               sound = (Sound)valueOfMethod.invoke(soundClazz, "BLOCK_NOTE_BLOCK_HARP");
            }

            SOUND_MAP.put(soundEffect, sound);
         }
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }
}
