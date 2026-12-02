package depend.xxmicloxx.NoteBlockAPI.event;

import depend.xxmicloxx.NoteBlockAPI.songplayer.SongPlayer;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class SongEndEvent extends Event {
   private static final HandlerList handlers = new HandlerList();
   private SongPlayer songPlayer;

   public SongEndEvent(SongPlayer songPlayer) {
      this.songPlayer = songPlayer;
   }

   public static HandlerList getHandlerList() {
      return handlers;
   }

   public SongPlayer getSongPlayer() {
      return this.songPlayer;
   }

   public HandlerList getHandlers() {
      return handlers;
   }
}
