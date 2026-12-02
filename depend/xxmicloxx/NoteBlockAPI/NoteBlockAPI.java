package depend.xxmicloxx.NoteBlockAPI;

import depend.xxmicloxx.NoteBlockAPI.songplayer.SongPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import org.bukkit.entity.Player;

public class NoteBlockAPI {
   private static HashMap<UUID, ArrayList<SongPlayer>> playingSongs = new HashMap<>();
   private static HashMap<UUID, Byte> playerVolume = new HashMap<>();

   public static boolean isReceivingSong(Player player) {
      return isReceivingSong(player.getUniqueId());
   }

   public static boolean isReceivingSong(UUID uuid) {
      ArrayList<SongPlayer> songs = playingSongs.get(uuid);
      return songs != null && !songs.isEmpty();
   }

   public static void stopPlaying(Player player) {
      stopPlaying(player.getUniqueId());
   }

   public static void stopPlaying(UUID uuid) {
      ArrayList<SongPlayer> songs = playingSongs.get(uuid);
      if (songs != null) {
         for (SongPlayer songPlayer : songs) {
            songPlayer.removePlayer(uuid);
         }
      }
   }

   public static void setPlayerVolume(Player player, byte volume) {
      setPlayerVolume(player.getUniqueId(), volume);
   }

   public static void setPlayerVolume(UUID uuid, byte volume) {
      playerVolume.put(uuid, volume);
   }

   public static byte getPlayerVolume(Player player) {
      return getPlayerVolume(player.getUniqueId());
   }

   public static byte getPlayerVolume(UUID uuid) {
      Byte volume = playerVolume.get(uuid);
      if (volume == null) {
         volume = (byte)100;
         playerVolume.put(uuid, volume);
      }

      return volume;
   }

   public static HashMap<UUID, ArrayList<SongPlayer>> playingSongs() {
      return playingSongs;
   }

   public static ArrayList<SongPlayer> getSongPlayers(Player player) {
      return getSongPlayers(player.getUniqueId());
   }

   public static ArrayList<SongPlayer> getSongPlayers(UUID player) {
      return playingSongs.get(player);
   }

   public static void setSongPlayers(Player player, ArrayList<SongPlayer> songs) {
      setSongPlayers(player.getUniqueId(), songs);
   }

   public static void setSongPlayers(UUID player, ArrayList<SongPlayer> songs) {
      playingSongs.put(player, songs);
   }
}
