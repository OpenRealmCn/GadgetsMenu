package depend.xxmicloxx.NoteBlockAPI.songplayer;

import depend.xxmicloxx.NoteBlockAPI.model.Song;
import org.bukkit.entity.Player;

public abstract class RangeSongPlayer extends SongPlayer {
   private int distance = 16;

   public RangeSongPlayer(Song song) {
      super(song);
   }

   public void setDistance(int distance) {
      this.distance = distance;
   }

   public int getDistance() {
      return this.distance;
   }

   public abstract boolean isInRange(Player var1);
}
