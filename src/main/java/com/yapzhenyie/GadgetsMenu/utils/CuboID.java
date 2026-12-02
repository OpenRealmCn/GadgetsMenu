package com.yapzhenyie.GadgetsMenu.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.configuration.serialization.ConfigurationSerializable;
import org.bukkit.util.BoundingBox;

public class CuboID implements Iterable<Block>, Cloneable, ConfigurationSerializable {
   protected final String worldName;
   protected final int x1;
   protected final int y1;
   protected final int z1;
   protected final int x2;
   protected final int y2;
   protected final int z2;

   public CuboID(Location l1, Location l2) {
      if (!l1.getWorld().equals(l2.getWorld())) {
         throw new IllegalArgumentException("Locations must be on the same world");
      }

      this.worldName = l1.getWorld().getName();
      this.x1 = Math.min(l1.getBlockX(), l2.getBlockX());
      this.y1 = Math.min(l1.getBlockY(), l2.getBlockY());
      this.z1 = Math.min(l1.getBlockZ(), l2.getBlockZ());
      this.x2 = Math.max(l1.getBlockX(), l2.getBlockX());
      this.y2 = Math.max(l1.getBlockY(), l2.getBlockY());
      this.z2 = Math.max(l1.getBlockZ(), l2.getBlockZ());
   }

   public CuboID(Location location) {
      this(location, location);
   }

   public CuboID(CuboID other) {
      this(other.getWorld().getName(), other.x1, other.y1, other.z1, other.x2, other.y2, other.z2);
   }

   public CuboID(World world, int x1, int y1, int z1, int x2, int y2, int z2) {
      this.worldName = world.getName();
      this.x1 = Math.min(x1, x2);
      this.x2 = Math.max(x1, x2);
      this.y1 = Math.min(y1, y2);
      this.y2 = Math.max(y1, y2);
      this.z1 = Math.min(z1, z2);
      this.z2 = Math.max(z1, z2);
   }

   private CuboID(String worldName, int x1, int y1, int z1, int x2, int y2, int z2) {
      this.worldName = worldName;
      this.x1 = Math.min(x1, x2);
      this.x2 = Math.max(x1, x2);
      this.y1 = Math.min(y1, y2);
      this.y2 = Math.max(y1, y2);
      this.z1 = Math.min(z1, z2);
      this.z2 = Math.max(z1, z2);
   }

   public CuboID(Map<String, Object> map) {
      this.worldName = (String)map.get("worldName");
      this.x1 = (Integer)map.get("x1");
      this.x2 = (Integer)map.get("x2");
      this.y1 = (Integer)map.get("y1");
      this.y2 = (Integer)map.get("y2");
      this.z1 = (Integer)map.get("z1");
      this.z2 = (Integer)map.get("z2");
   }

   public Map<String, Object> serialize() {
      Map<String, Object> map = new HashMap<>();
      map.put("worldName", this.worldName);
      map.put("x1", this.x1);
      map.put("y1", this.y1);
      map.put("z1", this.z1);
      map.put("x2", this.x2);
      map.put("y2", this.y2);
      map.put("z2", this.z2);
      return map;
   }

   public Location getLowerNE() {
      return new Location(this.getWorld(), this.x1, this.y1, this.z1);
   }

   public Location getUpperSW() {
      return new Location(this.getWorld(), this.x2, this.y2, this.z2);
   }

   public List<Block> getBlocks() {
      Iterator<Block> blockI = this.iterator();
      List<Block> copy = new ArrayList<>();

      while (blockI.hasNext()) {
         copy.add(blockI.next());
      }

      return copy;
   }

   public List<Location> getLocations() {
      Iterator<Block> blockI = this.iterator();
      List<Location> copy = new ArrayList<>();

      while (blockI.hasNext()) {
         copy.add(blockI.next().getLocation());
      }

      return copy;
   }

   public Location getCenter() {
      int x1 = this.getUpperX() + 1;
      int y1 = this.getUpperY() + 1;
      int z1 = this.getUpperZ() + 1;
      return new Location(
         this.getWorld(),
         this.getLowerX() + (x1 - this.getLowerX()) / 2.0,
         this.getLowerY() + (y1 - this.getLowerY()) / 2.0,
         this.getLowerZ() + (z1 - this.getLowerZ()) / 2.0
      );
   }

   public World getWorld() {
      World world = Bukkit.getWorld(this.worldName);
      if (world == null) {
         throw new IllegalStateException("World '" + this.worldName + "' is not loaded");
      } else {
         return world;
      }
   }

   public int getSizeX() {
      return this.x2 - this.x1 + 1;
   }

   public int getSizeY() {
      return this.y2 - this.y1 + 1;
   }

   public int getSizeZ() {
      return this.z2 - this.z1 + 1;
   }

   public int getLowerX() {
      return this.x1;
   }

   public int getLowerY() {
      return this.y1;
   }

   public int getLowerZ() {
      return this.z1;
   }

   public int getUpperX() {
      return this.x2;
   }

   public int getUpperY() {
      return this.y2;
   }

   public int getUpperZ() {
      return this.z2;
   }

   public Block[] corners() {
      Block[] res = new Block[8];
      World w = this.getWorld();
      res[0] = w.getBlockAt(this.x1, this.y1, this.z1);
      res[1] = w.getBlockAt(this.x1, this.y1, this.z2);
      res[2] = w.getBlockAt(this.x1, this.y2, this.z1);
      res[3] = w.getBlockAt(this.x1, this.y2, this.z2);
      res[4] = w.getBlockAt(this.x2, this.y1, this.z1);
      res[5] = w.getBlockAt(this.x2, this.y1, this.z2);
      res[6] = w.getBlockAt(this.x2, this.y2, this.z1);
      res[7] = w.getBlockAt(this.x2, this.y2, this.z2);
      return res;
   }

   public CuboID expand(CuboID.CuboIDDirection dir, int amount) {
      switch (dir) {
         case North:
            return new CuboID(this.worldName, this.x1 - amount, this.y1, this.z1, this.x2, this.y2, this.z2);
         case East:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1 - amount, this.x2, this.y2, this.z2);
         case South:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2 + amount, this.y2, this.z2);
         case West:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y2, this.z2 + amount);
         case Up:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y2 + amount, this.z2);
         case Down:
            return new CuboID(this.worldName, this.x1, this.y1 - amount, this.z1, this.x2, this.y2, this.z2);
         default:
            throw new IllegalArgumentException("Invalid direction " + dir);
      }
   }

   public CuboID shift(CuboID.CuboIDDirection dir, int amount) {
      return this.expand(dir, amount).expand(dir.opposite(), -amount);
   }

   public CuboID outset(CuboID.CuboIDDirection dir, int amount) {
      CuboID c;
      switch (dir) {
         case Horizontal:
            c = this.expand(CuboID.CuboIDDirection.North, amount)
               .expand(CuboID.CuboIDDirection.South, amount)
               .expand(CuboID.CuboIDDirection.East, amount)
               .expand(CuboID.CuboIDDirection.West, amount);
            break;
         case Vertical:
            c = this.expand(CuboID.CuboIDDirection.Down, amount).expand(CuboID.CuboIDDirection.Up, amount);
            break;
         case Both:
            c = this.outset(CuboID.CuboIDDirection.Horizontal, amount).outset(CuboID.CuboIDDirection.Vertical, amount);
            break;
         default:
            throw new IllegalArgumentException("Invalid direction " + dir);
      }

      return c;
   }

   public CuboID inset(CuboID.CuboIDDirection dir, int amount) {
      return this.outset(dir, -amount);
   }

   public boolean contains(int x, int y, int z) {
      return x >= this.x1 && x <= this.x2 && y >= this.y1 && y <= this.y2 && z >= this.z1 && z <= this.z2;
   }

   public boolean contains(BoundingBox boundingBox) {
      Validate.notNull(boundingBox);

      for (Location loc : this.getLocations()) {
         if (loc.getX() >= (int)boundingBox.getMinX()
            && loc.getX() <= (int)boundingBox.getMaxX()
            && loc.getY() >= (int)boundingBox.getMinY()
            && loc.getY() <= (int)boundingBox.getMaxY()
            && loc.getZ() >= (int)boundingBox.getMinZ()
            && loc.getZ() <= (int)boundingBox.getMaxZ()) {
            return true;
         }
      }

      return false;
   }

   public boolean contains(Block b) {
      return this.contains(b.getLocation());
   }

   public boolean contains(Location l) {
      return !this.worldName.equals(l.getWorld().getName()) ? false : this.contains(l.getBlockX(), l.getBlockY(), l.getBlockZ());
   }

   public int getVolume() {
      return this.getSizeX() * this.getSizeY() * this.getSizeZ();
   }

   public byte getAverageLightLevel() {
      long total = 0L;
      int n = 0;

      for (Block b : this) {
         if (b.isEmpty()) {
            total += b.getLightLevel();
            n++;
         }
      }

      return n > 0 ? (byte)(total / n) : 0;
   }

   public CuboID contract() {
      return this.contract(CuboID.CuboIDDirection.Down)
         .contract(CuboID.CuboIDDirection.South)
         .contract(CuboID.CuboIDDirection.East)
         .contract(CuboID.CuboIDDirection.Up)
         .contract(CuboID.CuboIDDirection.North)
         .contract(CuboID.CuboIDDirection.West);
   }

   public CuboID contract(CuboID.CuboIDDirection dir) {
      CuboID face = this.getFace(dir.opposite());
      switch (dir) {
         case North:
            while (face.containsOnly(Material.AIR) && face.getLowerX() > this.getLowerX()) {
               face = face.shift(CuboID.CuboIDDirection.North, 1);
            }

            return new CuboID(this.worldName, this.x1, this.y1, this.z1, face.getUpperX(), this.y2, this.z2);
         case East:
            while (face.containsOnly(Material.AIR) && face.getLowerZ() > this.getLowerZ()) {
               face = face.shift(CuboID.CuboIDDirection.East, 1);
            }

            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y2, face.getUpperZ());
         case South:
            while (face.containsOnly(Material.AIR) && face.getUpperX() < this.getUpperX()) {
               face = face.shift(CuboID.CuboIDDirection.South, 1);
            }

            return new CuboID(this.worldName, face.getLowerX(), this.y1, this.z1, this.x2, this.y2, this.z2);
         case West:
            while (face.containsOnly(Material.AIR) && face.getUpperZ() < this.getUpperZ()) {
               face = face.shift(CuboID.CuboIDDirection.West, 1);
            }

            return new CuboID(this.worldName, this.x1, this.y1, face.getLowerZ(), this.x2, this.y2, this.z2);
         case Up:
            while (face.containsOnly(Material.AIR) && face.getUpperY() < this.getUpperY()) {
               face = face.shift(CuboID.CuboIDDirection.Up, 1);
            }

            return new CuboID(this.worldName, this.x1, face.getLowerY(), this.z1, this.x2, this.y2, this.z2);
         case Down:
            while (face.containsOnly(Material.AIR) && face.getLowerY() > this.getLowerY()) {
               face = face.shift(CuboID.CuboIDDirection.Down, 1);
            }

            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2, face.getUpperY(), this.z2);
         default:
            throw new IllegalArgumentException("Invalid direction " + dir);
      }
   }

   public CuboID getFace(CuboID.CuboIDDirection dir) {
      switch (dir) {
         case North:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x1, this.y2, this.z2);
         case East:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y2, this.z1);
         case South:
            return new CuboID(this.worldName, this.x2, this.y1, this.z1, this.x2, this.y2, this.z2);
         case West:
            return new CuboID(this.worldName, this.x1, this.y1, this.z2, this.x2, this.y2, this.z2);
         case Up:
            return new CuboID(this.worldName, this.x1, this.y2, this.z1, this.x2, this.y2, this.z2);
         case Down:
            return new CuboID(this.worldName, this.x1, this.y1, this.z1, this.x2, this.y1, this.z2);
         default:
            throw new IllegalArgumentException("Invalid direction " + dir);
      }
   }

   public boolean containsOnly(Material block) {
      for (Block b : this) {
         if (b.getType() != block) {
            return false;
         }
      }

      return true;
   }

   public CuboID getBoundingCuboID(CuboID other) {
      if (other == null) {
         return this;
      }

      int xMin = Math.min(this.getLowerX(), other.getLowerX());
      int yMin = Math.min(this.getLowerY(), other.getLowerY());
      int zMin = Math.min(this.getLowerZ(), other.getLowerZ());
      int xMax = Math.max(this.getUpperX(), other.getUpperX());
      int yMax = Math.max(this.getUpperY(), other.getUpperY());
      int zMax = Math.max(this.getUpperZ(), other.getUpperZ());
      return new CuboID(this.worldName, xMin, yMin, zMin, xMax, yMax, zMax);
   }

   public Block getRelativeBlock(int x, int y, int z) {
      return this.getWorld().getBlockAt(this.x1 + x, this.y1 + y, this.z1 + z);
   }

   public Block getRelativeBlock(World w, int x, int y, int z) {
      return w.getBlockAt(this.x1 + x, this.y1 + y, this.z1 + z);
   }

   public List<Chunk> getChunks() {
      List<Chunk> res = new ArrayList<>();
      World w = this.getWorld();
      int x1 = this.getLowerX() & -16;
      int x2 = this.getUpperX() & -16;
      int z1 = this.getLowerZ() & -16;
      int z2 = this.getUpperZ() & -16;

      for (int x = x1; x <= x2; x += 16) {
         for (int z = z1; z <= z2; z += 16) {
            res.add(w.getChunkAt(x >> 4, z >> 4));
         }
      }

      return res;
   }

   @Override
   public Iterator<Block> iterator() {
      return new CuboID.CuboIDIterator(this.getWorld(), this.x1, this.y1, this.z1, this.x2, this.y2, this.z2);
   }

   public CuboID clone() {
      return new CuboID(this);
   }

   @Override
   public String toString() {
      return new String("CuboID: " + this.worldName + "," + this.x1 + "," + this.y1 + "," + this.z1 + "=>" + this.x2 + "," + this.y2 + "," + this.z2);
   }

   public boolean isEmpty() {
      for (Block b : this.getBlocks()) {
         if (b.getType() != Material.AIR) {
            return false;
         }

         if (BlockUtil.hasHangingEntities(b.getLocation())) {
            return false;
         }
      }

      return true;
   }

   public boolean hasHangingEntities() {
      for (Block b : this.getBlocks()) {
         if (BlockUtil.hasHangingEntities(b.getLocation())) {
            return true;
         }
      }

      return false;
   }

   public enum CuboIDDirection {
      North,
      East,
      South,
      West,
      Up,
      Down,
      Horizontal,
      Vertical,
      Both,
      Unknown;

      public CuboID.CuboIDDirection opposite() {
         switch (this) {
            case North:
               return South;
            case East:
               return West;
            case South:
               return North;
            case West:
               return East;
            case Up:
               return Down;
            case Down:
               return Up;
            case Horizontal:
               return Vertical;
            case Vertical:
               return Horizontal;
            case Both:
               return Both;
            default:
               return Unknown;
         }
      }
   }

   public class CuboIDIterator implements Iterator<Block> {
      private World w;
      private int baseX;
      private int baseY;
      private int baseZ;
      private int x;
      private int y;
      private int z;
      private int sizeX;
      private int sizeY;
      private int sizeZ;

      public CuboIDIterator(World w, int x1, int y1, int z1, int x2, int y2, int z2) {
         this.w = w;
         this.baseX = x1;
         this.baseY = y1;
         this.baseZ = z1;
         this.sizeX = Math.abs(x2 - x1) + 1;
         this.sizeY = Math.abs(y2 - y1) + 1;
         this.sizeZ = Math.abs(z2 - z1) + 1;
         this.x = this.y = this.z = 0;
      }

      @Override
      public boolean hasNext() {
         return this.x < this.sizeX && this.y < this.sizeY && this.z < this.sizeZ;
      }

      public Block next() {
         Block b = this.w.getBlockAt(this.baseX + this.x, this.baseY + this.y, this.baseZ + this.z);
         if (++this.x >= this.sizeX) {
            this.x = 0;
            if (++this.y >= this.sizeY) {
               this.y = 0;
               this.z++;
            }
         }

         return b;
      }

      @Override
      public void remove() {
      }
   }
}
