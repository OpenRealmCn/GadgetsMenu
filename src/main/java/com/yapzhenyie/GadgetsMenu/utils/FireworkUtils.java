package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.FireworkEffect.Type;
import org.bukkit.entity.Firework;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.metadata.FixedMetadataValue;
import org.jetbrains.annotations.NotNull;

public class FireworkUtils {
   public static void displayFirework(@NotNull Location loc, Type type, boolean flicker, boolean trail, List<Color> color, List<Color> colorFade) {
      Firework firework = (Firework)loc.getWorld().spawn(loc, Firework.class);
      FireworkMeta localFireworkMeta = firework.getFireworkMeta();
      localFireworkMeta.addEffect(FireworkEffect.builder().with(type).flicker(flicker).trail(trail).withColor(color).withFade(colorFade).build());
      firework.setFireworkMeta(localFireworkMeta);
      firework.setMetadata(GadgetsMenu.getInstance().getPluginName(), new FixedMetadataValue(GadgetsMenu.getInstance(), true));
      Bukkit.getScheduler().runTaskLater(GadgetsMenu.getInstance(), () -> firework.detonate(), 2L);
   }
}
