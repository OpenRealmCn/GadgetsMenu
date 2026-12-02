package com.yapzhenyie.GadgetsMenu.utils.cosmetics.gadgets;

import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import org.bukkit.Sound;

public enum JukeboxTrack {
   MUSIC_DISC_13("13", new GMaterial(EnumMaterial.MUSIC_DISC_13), SoundEffect.MUSIC_DISC_13, 1),
   MUSIC_DISC_CAT("Cat", new GMaterial(EnumMaterial.MUSIC_DISC_CAT), SoundEffect.MUSIC_DISC_CAT, 2),
   MUSIC_DISC_BLOCKS("Blocks", new GMaterial(EnumMaterial.MUSIC_DISC_BLOCKS), SoundEffect.MUSIC_DISC_BLOCKS, 3),
   MUSIC_DISC_CHIRP("Chirp", new GMaterial(EnumMaterial.MUSIC_DISC_CHIRP), SoundEffect.MUSIC_DISC_CHIRP, 4),
   MUSIC_DISC_FAR("Far", new GMaterial(EnumMaterial.MUSIC_DISC_FAR), SoundEffect.MUSIC_DISC_FAR, 5),
   MUSIC_DISC_MALL("Mall", new GMaterial(EnumMaterial.MUSIC_DISC_MALL), SoundEffect.MUSIC_DISC_MALL, 6),
   MUSIC_DISC_MELLOHI("Mellohi", new GMaterial(EnumMaterial.MUSIC_DISC_MELLOHI), SoundEffect.MUSIC_DISC_MELLOHI, 7),
   MUSIC_DISC_STAL("Stal", new GMaterial(EnumMaterial.MUSIC_DISC_STAL), SoundEffect.MUSIC_DISC_STAL, 11),
   MUSIC_DISC_STRAD("Strad", new GMaterial(EnumMaterial.MUSIC_DISC_STRAD), SoundEffect.MUSIC_DISC_STRAD, 12),
   MUSIC_DISC_WARD("Ward", new GMaterial(EnumMaterial.MUSIC_DISC_WARD), SoundEffect.MUSIC_DISC_WARD, 13),
   MUSIC_DISC_11("11", new GMaterial(EnumMaterial.MUSIC_DISC_11), SoundEffect.MUSIC_DISC_11, 14),
   MUSIC_DISC_WAIT("Wait", new GMaterial(EnumMaterial.MUSIC_DISC_WAIT), SoundEffect.MUSIC_DISC_WAIT, 15),
   MUSIC_DISC_PIGSTEP(
      "Pigstep",
      new GMaterial(EnumMaterial.MUSIC_DISC_PIGSTEP),
      SoundEffect.MUSIC_DISC_PIGSTEP,
      VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_19_R1) ? 21 : (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1) ? 21 : 22),
      ServerVersion.v1_16_R1.getVersionNumber()
   ),
   MUSIC_DISC_OTHERSIDE(
      "Otherside",
      new GMaterial(EnumMaterial.MUSIC_DISC_OTHERSIDE),
      SoundEffect.MUSIC_DISC_OTHERSIDE,
      VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_19_R1) ? 22 : 23,
      ServerVersion.v1_18_R1.getVersionNumber()
   ),
   MUSIC_DISC_5("5", new GMaterial(EnumMaterial.MUSIC_DISC_5), SoundEffect.MUSIC_DISC_5, 23, ServerVersion.v1_19_R1.getVersionNumber());

   private String displayName;
   private GMaterial material;
   private SoundEffect sound;
   private int slot;
   private int requiredVersion;

   JukeboxTrack(String displayName, GMaterial material, SoundEffect sound, int slot) {
      this(displayName, material, sound, slot, ServerVersion.v1_8_R1.getVersionNumber());
   }

   JukeboxTrack(String displayName, GMaterial material, SoundEffect sound, int slot, int requiredVersion) {
      this.displayName = displayName;
      this.material = material;
      this.sound = sound;
      this.slot = slot;
      this.requiredVersion = requiredVersion;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public GMaterial getMaterial() {
      return this.material;
   }

   public Sound getSoundTrack() {
      return this.sound.getSound();
   }

   public int getSlot() {
      return this.slot;
   }

   public int getRequiredVersion() {
      return this.requiredVersion;
   }

   public boolean isVersionSupported() {
      return ServerVersion.getCurrentServerVersion().getVersionNumber() >= this.getRequiredVersion();
   }

   public static JukeboxTrack getFromName(String displayName) throws NullPointerException {
      for (JukeboxTrack type : values()) {
         if (type.getDisplayName().equalsIgnoreCase(displayName)) {
            return type;
         }
      }

      return null;
   }
}
