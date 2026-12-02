package depend.xxmicloxx.NoteBlockAPI.songplayer;

import depend.xxmicloxx.NoteBlockAPI.NoteBlockAPI;
import depend.xxmicloxx.NoteBlockAPI.model.Layer;
import depend.xxmicloxx.NoteBlockAPI.model.Note;
import depend.xxmicloxx.NoteBlockAPI.model.NotePitch;
import depend.xxmicloxx.NoteBlockAPI.model.Song;
import depend.xxmicloxx.NoteBlockAPI.utils.InstrumentUtils;
import org.bukkit.entity.Player;

public class RadioSongPlayer extends SongPlayer {
   public RadioSongPlayer(Song song) {
      super(song);
   }

   @Override
   public void playTick(Player player, int tick) {
      byte playerVolume = NoteBlockAPI.getPlayerVolume(player);

      for (Layer layer : this.song.getLayerHashMap().values()) {
         Note note = layer.getNote(tick);
         if (note != null) {
            float volume = layer.getVolume() * this.volume * playerVolume * note.getVelocity() / 1.0E8F;
            float pitch = NotePitch.getPitch(note.getKey() - 33);
            player.playSound(player.getEyeLocation(), InstrumentUtils.getInstrument(note.getInstrument()), volume, pitch);
         }
      }
   }
}
