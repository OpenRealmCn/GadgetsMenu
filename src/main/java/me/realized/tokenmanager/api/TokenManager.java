package me.realized.tokenmanager.api;
import org.bukkit.entity.Player;
import java.util.OptionalLong;
public interface TokenManager {
  OptionalLong getTokens(Player p);
  boolean setTokens(Player p, long amount);
  boolean addTokens(Player p, long amount);
  boolean removeTokens(Player p, long amount);
}
