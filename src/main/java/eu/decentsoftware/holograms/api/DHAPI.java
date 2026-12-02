package eu.decentsoftware.holograms.api;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.Location;
import java.util.List;
public class DHAPI {
  public static Hologram createHologram(String name, Location loc, List<String> lines) { return null; }
  public static Hologram createHologram(String name, Location loc) { return null; }
  public static Hologram getHologram(String name) { return null; }
  public static void deleteHologram(Hologram h) {}
  public static void setHologramLines(Hologram h, List<String> lines) {}
  public static void setLine(int i, String s, Hologram h) {}
  public static void addLine(String s, Hologram h) {}
  public static void moveHologram(Hologram h, Location loc) {}
}
