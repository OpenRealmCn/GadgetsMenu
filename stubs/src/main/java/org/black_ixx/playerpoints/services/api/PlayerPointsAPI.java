package org.black_ixx.playerpoints.services.api;
import java.util.UUID;
public interface PlayerPointsAPI {
  int look(UUID u);
  boolean give(UUID u, int amount);
  boolean take(UUID u, int amount);
  boolean set(UUID u, int amount);
}
