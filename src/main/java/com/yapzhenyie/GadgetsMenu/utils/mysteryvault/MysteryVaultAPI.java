package com.yapzhenyie.GadgetsMenu.utils.mysteryvault;

import org.bukkit.Location;
import org.bukkit.block.BlockFace;

public class MysteryVaultAPI {
   public static MysteryVault mysteryVault(String name, BlockFace blockFace, Location location) {
      return new MysteryVault(name, blockFace, location);
   }
}
