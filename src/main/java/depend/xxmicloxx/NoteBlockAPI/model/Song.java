package depend.xxmicloxx.NoteBlockAPI.model;

import java.io.File;
import java.util.HashMap;

public class Song {
   private HashMap<Integer, Layer> layerHashMap = new HashMap<>();
   private short songHeight;
   private short length;
   private String title;
   private File path;
   private String author;
   private String description;
   private float speed;
   private float delay;

   public Song(Song other) {
      this(
         other.getSpeed(),
         other.getLayerHashMap(),
         other.getSongHeight(),
         other.getLength(),
         other.getTitle(),
         other.getAuthor(),
         other.getDescription(),
         other.getPath()
      );
   }

   public Song(float speed, HashMap<Integer, Layer> layerHashMap, short songHeight, short length, String title, String author, String description, File path) {
      this.speed = speed;
      this.delay = 20.0F / speed;
      this.layerHashMap = layerHashMap;
      this.songHeight = songHeight;
      this.length = length;
      this.title = title;
      this.author = author;
      this.description = description;
      this.path = path;
   }

   public HashMap<Integer, Layer> getLayerHashMap() {
      return this.layerHashMap;
   }

   public short getSongHeight() {
      return this.songHeight;
   }

   public short getLength() {
      return this.length;
   }

   public String getTitle() {
      return this.title;
   }

   public String getAuthor() {
      return this.author;
   }

   public File getPath() {
      return this.path;
   }

   public String getDescription() {
      return this.description;
   }

   public float getSpeed() {
      return this.speed;
   }

   public float getDelay() {
      return this.delay;
   }
}
