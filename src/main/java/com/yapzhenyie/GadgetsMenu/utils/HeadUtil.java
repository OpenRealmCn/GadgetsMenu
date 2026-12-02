package com.yapzhenyie.GadgetsMenu.utils;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import java.net.URL;
import java.util.Base64;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import org.jetbrains.annotations.NotNull;

public class HeadUtil {
   public static void formatSkull(@NotNull SkullMeta skullMeta, String fullTextureURL) {
      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)) {
            UUID uniqueID = UUID.randomUUID();
            PlayerProfile playerProfile = Bukkit.createPlayerProfile(uniqueID, uniqueID.toString().replace("-", "").substring(0, 12));
            playerProfile.getTextures().setSkin(new URL(fullTextureURL));
            skullMeta.setOwnerProfile(playerProfile);
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R2)) {
            UUID uniqueID = UUID.randomUUID();
            PlayerProfile playerProfile = Bukkit.createPlayerProfile(uniqueID, uniqueID.toString());
            playerProfile.getTextures().setSkin(new URL(fullTextureURL));
            skullMeta.setOwnerProfile(playerProfile);
         } else {
            Class<?> gameProfileClass = Class.forName("com.mojang.authlib.GameProfile");
            Object profile = ReflectionUtils.getConstructor(gameProfileClass, UUID.class, String.class)
               .newInstance(UUID.randomUUID(), GadgetsMenu.getInstance().getPluginName());
            byte[] encodedData = Base64.getEncoder().encode(String.format("{textures:{SKIN:{url:\"%s\"}}}", fullTextureURL).getBytes());
            Class<?> propertyClass = Class.forName("com.mojang.authlib.properties.Property");
            Object property = ReflectionUtils.getConstructor(propertyClass, String.class, String.class).newInstance("textures", new String(encodedData));
            Object properties = ReflectionUtils.invokeMethod(profile, "getProperties");
            ReflectionUtils.invokeMethod(properties, "put", "textures", property);
            ReflectionUtils.setValue(skullMeta, true, "profile", profile);
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
