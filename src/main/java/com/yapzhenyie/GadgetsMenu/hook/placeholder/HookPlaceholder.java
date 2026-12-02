package com.yapzhenyie.GadgetsMenu.hook.placeholder;

import java.util.List;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public interface HookPlaceholder {
   String setPlaceholders(OfflinePlayer var1, @NotNull String var2);

   List<String> setPlaceholders(OfflinePlayer var1, @NotNull List<String> var2);
}
