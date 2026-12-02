package depend.xxmicloxx.NoteBlockAPI.model;

import depend.xxmicloxx.NoteBlockAPI.utils.Interpolator;

public class Fade {
   private FadeType type;
   private byte fadeStart;
   private byte fadeTarget;
   private int fadeDuration;
   private int fadeDone = 0;

   public Fade(FadeType type, int fadeDuration) {
      this.type = type;
      this.fadeDuration = fadeDuration;
   }

   public FadeType getType() {
      return this.type;
   }

   public void setType(FadeType type) {
      this.type = type;
   }

   public byte getFadeStart() {
      return this.fadeStart;
   }

   public void setFadeStart(byte fadeStart) {
      this.fadeStart = fadeStart;
   }

   public byte getFadeTarget() {
      return this.fadeTarget;
   }

   public void setFadeTarget(byte fadeTarget) {
      this.fadeTarget = fadeTarget;
   }

   public int getFadeDuration() {
      return this.fadeDuration;
   }

   public void setFadeDuration(int fadeDuration) {
      this.fadeDuration = fadeDuration;
   }

   public int getFadeDone() {
      return this.fadeDone;
   }

   public void setFadeDone(int fadeDone) {
      this.fadeDone = fadeDone;
   }

   public byte calculateFade() {
      switch (this.type) {
         case LINEAR:
            if (this.fadeDone == this.fadeDuration) {
               return -1;
            }

            double targetVolume = Interpolator.interpLinear(new double[]{0.0, this.fadeStart, this.fadeDuration, this.fadeTarget}, this.fadeDone);
            this.fadeDone++;
            return (byte)targetVolume;
         default:
            this.fadeDone++;
            return -1;
      }
   }
}
