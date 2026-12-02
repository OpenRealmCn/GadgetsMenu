package com.yapzhenyie.GadgetsMenu.command.main;

import com.yapzhenyie.GadgetsMenu.cosmetics.banners.BannerType;
import com.yapzhenyie.GadgetsMenu.cosmetics.cloaks.CloakType;
import com.yapzhenyie.GadgetsMenu.cosmetics.emotes.EmoteType;
import com.yapzhenyie.GadgetsMenu.cosmetics.gadgets.GadgetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.animated.AnimatedHatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.hats.standard.HatType;
import com.yapzhenyie.GadgetsMenu.cosmetics.morphs.MorphType;
import com.yapzhenyie.GadgetsMenu.cosmetics.particles.ParticleType;
import com.yapzhenyie.GadgetsMenu.cosmetics.pets.PetType;
import com.yapzhenyie.GadgetsMenu.cosmetics.suits.SuitType;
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
         List.add("about");
         List.add("admin");
         List.add("checkupdate");
         List.add("equip");
         List.add("help");
         List.add("main");
         List.add("menu");
         List.add("menuitem");
         List.add("namepet");
         List.add("permission");
         List.add("purge");
         List.add("reload");
         List.add("reset");
         List.add("settings");
         List.add("status");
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
      } else {
         if (args.length == 2) {
            if (!args[0].equalsIgnoreCase("help") && !args[0].equalsIgnoreCase("h")) {
               if (!args[0].equalsIgnoreCase("permission") && !args[0].equalsIgnoreCase("perm") && !args[0].equalsIgnoreCase("permissions")) {
                  if (args[0].equalsIgnoreCase("reset")) {
                     ArrayList<String> completes = new ArrayList<>();
                     ArrayList<String> List = new ArrayList<>();
                     List.add("all");
                     List.add("animated_hats");
                     List.add("banners");
                     List.add("cloaks");
                     List.add("emotes");
                     List.add("gadgets");
                     List.add("hats");
                     List.add("morphs");
                     List.add("particles");
                     List.add("pets");
                     List.add("suits");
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
                  }

                  if (!args[0].equalsIgnoreCase("menu") && !args[0].equalsIgnoreCase("gui")) {
                     if (args[0].equalsIgnoreCase("equip")) {
                        ArrayList<String> completes = new ArrayList<>();
                        ArrayList<String> List = new ArrayList<>();
                        List.add("animated_hat");
                        List.add("hat");
                        List.add("particle");
                        List.add("suit");
                        List.add("suithelmet");
                        List.add("suitchestplate");
                        List.add("suitleggings");
                        List.add("suitboots");
                        List.add("gadget");
                        List.add("pet");
                        List.add("morph");
                        List.add("banner");
                        List.add("emote");
                        List.add("cloak");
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
                     }

                     if (!args[0].equalsIgnoreCase("setting") && !args[0].equalsIgnoreCase("settings")) {
                        return null;
                     }

                     ArrayList<String> completes = new ArrayList<>();
                     ArrayList<String> List = new ArrayList<>();
                     List.add("bypasscooldown");
                     List.add("selfmorphview");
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
                  }

                  ArrayList<String> completes = new ArrayList<>();
                  ArrayList<String> List = new ArrayList<>();
                  List.add("main");
                  List.add("animated_hats");
                  List.add("banners");
                  List.add("cloaks");
                  List.add("emotes");
                  List.add("gadgets");
                  List.add("hats");
                  List.add("morphs");
                  List.add("particles");
                  List.add("pets");
                  List.add("suits");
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
               }

               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();
               List.add("animated_hats");
               List.add("banners");
               List.add("cloaks");
               List.add("commands");
               List.add("emotes");
               List.add("gadgets");
               List.add("hats");
               List.add("morphs");
               List.add("particles");
               List.add("pets");
               List.add("suits");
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
            }

            ArrayList<String> completes = new ArrayList<>();
            ArrayList<String> List = new ArrayList<>();
            List.add("1");
            List.add("2");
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
         } else if (args.length == 3 && args[0].equalsIgnoreCase("equip")) {
            if (args[1].equalsIgnoreCase("hat")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < HatType.enabled().size(); i++) {
                  List.add(HatType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("animated_hat")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < AnimatedHatType.enabled().size(); i++) {
                  List.add(AnimatedHatType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("particle")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < ParticleType.enabled().size(); i++) {
                  List.add(ParticleType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("suit")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < SuitType.enabled().size(); i++) {
                  List.add(SuitType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("suitHelmet")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < SuitType.enabled().size(); i++) {
                  List.add(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Helmet");
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("suitChestplate")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < SuitType.enabled().size(); i++) {
                  List.add(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Chestplate");
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("suitLeggings")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < SuitType.enabled().size(); i++) {
                  List.add(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Leggings");
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("suitBoots")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < SuitType.enabled().size(); i++) {
                  List.add(SuitType.enabled().get(i).toString().replace(" ", "_") + "_Boots");
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("gadget")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < GadgetType.enabled().size(); i++) {
                  List.add(GadgetType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("pet")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < PetType.enabled().size(); i++) {
                  List.add(PetType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("morph")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < MorphType.enabled().size(); i++) {
                  List.add(MorphType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("banner")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < BannerType.enabled().size(); i++) {
                  List.add(BannerType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("emote")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < EmoteType.enabled().size(); i++) {
                  List.add(EmoteType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

            if (args[1].equalsIgnoreCase("cloak")) {
               ArrayList<String> completes = new ArrayList<>();
               ArrayList<String> List = new ArrayList<>();

               for (int i = 0; i < CloakType.enabled().size(); i++) {
                  List.add(CloakType.enabled().get(i).toString().replace(" ", "_"));
               }

               if (!args[2].equals("")) {
                  for (String complete : List) {
                     if (complete.toLowerCase().startsWith(args[2].toLowerCase())) {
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

         return null;
      }
   }
}
