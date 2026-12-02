package com.yapzhenyie.GadgetsMenu.command.mysterydust;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class AutoTabCompleter implements TabCompleter {
   public List<String> onTabComplete(CommandSender sender, Command cmd, String commandLabel, String[] args) {
      if (args.length != 1) {
         return null;
      }

      ArrayList<String> completes = new ArrayList<>();
      ArrayList<String> List = new ArrayList<>();
      List.add("add");
      List.add("check");
      List.add("pay");
      List.add("remove");
      List.add("set");
      if (!args[0].equals("")) {
         for (String complete : List) {
            if (complete.toLowerCase().startsWith(args[0].toLowerCase())) {
               completes.add(complete);
            }
         }
      } else {
         for (String complete : List) {
            completes.add(complete);
         }
      }

      Collections.sort(completes);
      return completes;
   }
}
