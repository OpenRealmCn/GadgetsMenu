package com.yapzhenyie.GadgetsMenu.hook.placeholder.placeholderapi;

import com.yapzhenyie.GadgetsMenu.extension.ExtensionHook;
import com.yapzhenyie.GadgetsMenu.extension.PluginExtension;
import com.yapzhenyie.GadgetsMenu.hook.placeholder.HookPlaceholder;
import java.util.List;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class HookPlaceholderImpl extends ExtensionHook implements HookPlaceholder {
   public HookPlaceholderImpl() {
      super(PluginExtension.PLACEHOLDER_API);
   }

   @Override
   public boolean hookDependency() {
      return true;
   }

   @Override
   public String setPlaceholders(OfflinePlayer player, @NotNull String text) {
      return !this.isDependencyEnabled() ? text : PlaceholderAPI.setPlaceholders(player, text);
   }

   @Override
   public List<String> setPlaceholders(OfflinePlayer player, @NotNull List<String> text) {
      return !this.isDependencyEnabled() ? text : PlaceholderAPI.setPlaceholders(player, text);
   }
}
