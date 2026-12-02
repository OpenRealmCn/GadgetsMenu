package com.yapzhenyie.GadgetsMenu.command.mysteryboxes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class AutoTabCompleter implements TabCompleter {
   public List<String> onTabComplete(CommandSender sender, Command cmd, String commandLabel, String[] args) {
      if (args.length == 1) {
         ArrayList<String> completes = new ArrayList<>();
         ArrayList<String> List = new ArrayList<>();
         List.add("check");
         List.add("gift");
         List.add("give");
         List.add("giveall");
         List.add("mode");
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
      } else if (args.length == 2 && (args[0].equalsIgnoreCase("mode") || args[0].equalsIgnoreCase("edit") || args[0].equalsIgnoreCase("setup"))) {
         ArrayList<String> completes = new ArrayList<>();
         ArrayList<String> List = new ArrayList<>();
         List.add("add-vault");
         List.add("info");
         List.add("list");
         List.add("near");
         List.add("redefine");
         List.add("remove-vault");
         List.add("teleport");
         if (!args[1].equals("")) {
            for (String complete : List) {
               if (complete.toLowerCase().startsWith(args[1].toLowerCase())) {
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
      } else {
         return null;
      }
   }
}
