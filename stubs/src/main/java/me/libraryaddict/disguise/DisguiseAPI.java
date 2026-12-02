package me.libraryaddict.disguise;
import me.libraryaddict.disguise.disguisetypes.Disguise;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
public class DisguiseAPI {
  public static void disguiseToAll(Entity e, Disguise d) {}
  public static void undisguiseToAll(Entity e) {}
  public static Disguise getDisguise(Entity e) { return null; }
  public static void setDisguise(Entity e, Disguise d) {}
  public static boolean isDisguised(Entity e) { return false; }
  public static void setViewSelfDisguise(Player p, boolean b) {}
  public static void setViewDisguiseToggled(Player p, boolean b) {}
}
