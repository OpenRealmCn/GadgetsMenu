package com.yapzhenyie.GadgetsMenu.configuration;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.database.DatabaseStorage;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.SoundEffect;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.scheduler.BukkitRunnable;

public class ConfigVersionManager {
   public static void updateConfig() {
      String var0 = FileManager.getConfigFile().getString("Config-Version");
      byte var1 = -1;
      switch (var0.hashCode()) {
         case 46670517:
            if (var0.equals("1.0.0")) {
               var1 = 0;
            }
            break;
         case 46670518:
            if (var0.equals("1.0.1")) {
               var1 = 1;
            }
            break;
         case 46670519:
            if (var0.equals("1.0.2")) {
               var1 = 2;
            }
            break;
         case 46670520:
            if (var0.equals("1.0.3")) {
               var1 = 3;
            }
            break;
         case 46670521:
            if (var0.equals("1.0.4")) {
               var1 = 4;
            }
            break;
         case 46670522:
            if (var0.equals("1.0.5")) {
               var1 = 5;
            }
            break;
         case 46670523:
            if (var0.equals("1.0.6")) {
               var1 = 6;
            }
            break;
         case 46670524:
            if (var0.equals("1.0.7")) {
               var1 = 7;
            }
            break;
         case 46670525:
            if (var0.equals("1.0.8")) {
               var1 = 8;
            }
            break;
         case 46670526:
            if (var0.equals("1.0.9")) {
               var1 = 9;
            }
            break;
         case 1446786106:
            if (var0.equals("1.0.10")) {
               var1 = 10;
            }
            break;
         case 1446786107:
            if (var0.equals("1.0.11")) {
               var1 = 11;
            }
            break;
         case 1446786108:
            if (var0.equals("1.0.12")) {
               var1 = 12;
            }
            break;
         case 1446786109:
            if (var0.equals("1.0.13")) {
               var1 = 13;
            }
            break;
         case 1446786110:
            if (var0.equals("1.0.14")) {
               var1 = 14;
            }
            break;
         case 1446786111:
            if (var0.equals("1.0.15")) {
               var1 = 15;
            }
            break;
         case 1446786112:
            if (var0.equals("1.0.16")) {
               var1 = 16;
            }
            break;
         case 1446786113:
            if (var0.equals("1.0.17")) {
               var1 = 17;
            }
            break;
         case 1446786114:
            if (var0.equals("1.0.18")) {
               var1 = 18;
            }
            break;
         case 1446786115:
            if (var0.equals("1.0.19")) {
               var1 = 19;
            }
      }

      label522: {
         label523: {
            label514: {
               label548: {
                  label525: {
                     label526: {
                        label510: {
                           label527: {
                              label508: {
                                 label507: {
                                    switch (var1) {
                                       case 0:
                                          addConfigMessage("Settings.Default-Self-Morph-View", true, "The default self morph view setting.");
                                          addConfigMessage("Settings.Enabled-Self-Morph-View", true, "Do you want to enable self morph view?");
                                          FileManager.getConfigFile().set("Config-Version", "1.0.1", "Do not edit this.");
                                       case 1:
                                          FileManager messages = FileManager.getMessagesFile();
                                          if (messages.get("GUI-Menus.Mystery-Box-Crafting-Menu.Items.1-Star.Price") != null
                                             && messages.getInt("GUI-Menus.Mystery-Box-Crafting-Menu.Items.1-Star.Price") == 0
                                             && messages.getString("GUI-Menus.Mystery-Box-Crafting-Menu.Items.1-Star.Price").equalsIgnoreCase("100")) {
                                             messages.set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.1-Star.Price", 100);
                                          }

                                          if (messages.get("GUI-Menus.Mystery-Box-Crafting-Menu.Items.2-Star.Price") != null
                                             && messages.getInt("GUI-Menus.Mystery-Box-Crafting-Menu.Items.2-Star.Price") == 0
                                             && messages.getString("GUI-Menus.Mystery-Box-Crafting-Menu.Items.2-Star.Price").equalsIgnoreCase("200")) {
                                             messages.set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.2-Star.Price", 200);
                                          }

                                          if (messages.get("GUI-Menus.Mystery-Box-Crafting-Menu.Items.3-Star.Price") != null
                                             && messages.getInt("GUI-Menus.Mystery-Box-Crafting-Menu.Items.3-Star.Price") == 0
                                             && messages.getString("GUI-Menus.Mystery-Box-Crafting-Menu.Items.3-Star.Price").equalsIgnoreCase("300")) {
                                             messages.set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.3-Star.Price", 300);
                                          }

                                          if (messages.get("GUI-Menus.Mystery-Box-Crafting-Menu.Items.4-Star.Price") != null
                                             && messages.getInt("GUI-Menus.Mystery-Box-Crafting-Menu.Items.4-Star.Price") == 0
                                             && messages.getString("GUI-Menus.Mystery-Box-Crafting-Menu.Items.4-Star.Price").equalsIgnoreCase("400")) {
                                             messages.set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.4-Star.Price", 400);
                                          }

                                          if (messages.get("GUI-Menus.Mystery-Box-Crafting-Menu.Items.5-Star.Price") != null
                                             && messages.getInt("GUI-Menus.Mystery-Box-Crafting-Menu.Items.5-Star.Price") == 0
                                             && messages.getString("GUI-Menus.Mystery-Box-Crafting-Menu.Items.5-Star.Price").equalsIgnoreCase("550")) {
                                             messages.set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.5-Star.Price", 550);
                                          }

                                          FileManager.getConfigFile().set("Config-Version", "1.0.2", "Do not edit this.");
                                       case 2:
                                          addConfigMessage("Settings.Auto-Equip-After-Purchase", true, "Auto equip cosmetic after player purchase.");
                                          addConfigMessage(
                                             "Settings.Auto-Equip-On-Loot-Found", true, "Auto equip cosmetic when player found loot from mystery box."
                                          );
                                          FileManager.getConfigFile().set("Config-Version", "1.0.3", "Do not edit this.");
                                       case 3:
                                          addConfigMessage(
                                             "Settings.Show-Particle-Effect-To-Everyone",
                                             true,
                                             "Set to true will shows particle effect to everyone,",
                                             "otherwise will only show to the player itself."
                                          );
                                          addConfigMessage(
                                             "Settings.Show-Cloak-Effect-To-Everyone",
                                             true,
                                             "Set to true will shows cloak effect to everyone,",
                                             "otherwise will only show to the player itself."
                                          );
                                          FileManager.getConfigFile().set("Config-Version", "1.0.4", "Do not edit this.");
                                       case 4:
                                          addConfigMessage(
                                             "Settings.Equip-Cosmetic-Item-To-Slot",
                                             "WARN",
                                             "Do action when player equip cosmetic.",
                                             "Replace: Replace the old item with equipped cosmetic.",
                                             "Warn: Send a warning message to the player and reject to equip cosmetic.",
                                             "Drop: Drop the old item on the ground and equip cosmetic."
                                          );
                                          FileManager.getConfigFile().set("Config-Version", "1.0.5", "Do not edit this.");
                                       case 5:
                                          addConfigMessage(
                                             "Cosmetic-Item-Purchase.Reopen-GUI-Menu-After-Purchase", true, "Reopen GUI menu after player purchase item."
                                          );
                                          FileManager.getConfigFile().set("Config-Version", "1.0.6", "Do not edit this.");
                                       case 6:
                                          addConfigMessage(
                                             "Settings.Sync-Cosmetics-On-Join",
                                             true,
                                             "Sync player's selected cosmetics when they join the server.",
                                             "Set to 'false' to reduce server lag."
                                          );
                                          FileManager.getConfigFile().set("Config-Version", "1.0.7", "Do not edit this.");
                                       case 7:
                                          if (FileManager.getMessagesFile().get("Play-A-Track") != null) {
                                             FileManager.getMessagesFile().set("Play-A-Track", null);
                                          }

                                          String m = FileManager.getConfigFile().getString("Menu-Item.Material");
                                          int id = 0;
                                          int data = 0;
                                          if (m.contains(":")) {
                                             id = Integer.valueOf(m.split("\\:")[0]);
                                             data = Integer.valueOf(m.split("\\:")[1]);
                                          } else {
                                             id = Integer.valueOf(m);
                                          }

                                          setConfigMessage(
                                             "Menu-Item.Material",
                                             EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : ""),
                                             "The material of the selector."
                                          );
                                          m = FileManager.getConfigFile().getString("Permission.No-Permission.Show-Custom-Item.Material");
                                          id = 0;
                                          data = 0;
                                          if (m.contains(":")) {
                                             id = Integer.valueOf(m.split("\\:")[0]);
                                             data = Integer.valueOf(m.split("\\:")[1]);
                                          } else {
                                             id = Integer.valueOf(m);
                                          }

                                          setConfigMessage(
                                             "Permission.No-Permission.Show-Custom-Item.Material",
                                             EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "")
                                          );
                                          m = FileManager.getConfigFile().getString("Fill-Empty-Slot-With-Item.Material");
                                          id = 0;
                                          data = 0;
                                          if (m.contains(":")) {
                                             id = Integer.valueOf(m.split("\\:")[0]);
                                             data = Integer.valueOf(m.split("\\:")[1]);
                                          } else {
                                             id = Integer.valueOf(m);
                                          }

                                          setConfigMessage(
                                             "Fill-Empty-Slot-With-Item.Material", EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "")
                                          );
                                          updateMainMenuFileMaterial("MainMenu.Hats.Material");
                                          updateMainMenuFileMaterial("MainMenu.Particles.Material");
                                          updateMainMenuFileMaterial("MainMenu.Suits.Material");
                                          updateMainMenuFileMaterial("MainMenu.Gadgets.Material");
                                          updateMainMenuFileMaterial("MainMenu.Pets.Material");
                                          updateMainMenuFileMaterial("MainMenu.Morphs.Material");
                                          updateMainMenuFileMaterial("MainMenu.Banners.Material");
                                          updateMainMenuFileMaterial("MainMenu.Emotes.Material");
                                          updateMainMenuFileMaterial("MainMenu.Cloaks.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Purchase-Menu.Items.Confirm.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Purchase-Menu.Items.Cancel.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Open-Mystery-Box-Menu.Items.Open.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Open-Mystery-Box-Menu.Items.Cancel.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Vault-Menu.Items.Error.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Vault-Menu.Items.Loading-Mystery-Boxes.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Vault-Menu.Items.Mystery-Box-Information.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Vault-Menu.Items.Craft-Mystery-Boxes.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Vault-Menu.Items.Animations.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Vault-Menu.Items.Open-Multiple-Boxes.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Box-Crafting-Menu.Items.1-Star.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Box-Crafting-Menu.Items.2-Star.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Box-Crafting-Menu.Items.3-Star.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Box-Crafting-Menu.Items.4-Star.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Mystery-Box-Crafting-Menu.Items.5-Star.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Gift-Inventory-Menu.Items.Mystery-Gift.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Gift-Inventory-Menu.Items.Error.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Send-Gift-Menu.Items.Mystery-Gift.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Send-Gift-Menu.Items.Mystery-Gift.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Send-Gift-Menu.Items.Confirm.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Send-Gift-Menu.Items.Cancel.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Settings-Menu.Items.Ignore-Cooldown.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Settings-Menu.Items.Self-Morph-View.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Settings-Menu.Items.Enabled.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Settings-Menu.Items.Disabled.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Open-Multiple-Boxes-Menu.Items.Open-20-Boxes.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Open-Multiple-Boxes-Menu.Items.Open-50-Boxes.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Open-Multiple-Boxes-Menu.Items.Open-250-Boxes.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Open-Multiple-Boxes-Menu.Items.Confirm.Material");
                                          updateMessagesFileMaterial("GUI-Menus.Confirm-Open-Multiple-Boxes-Menu.Items.Cancel.Material");
                                          updateMessagesFileMaterial("Items.Go-Back.Material");
                                          updateMessagesFileMaterial("Items.Previous-Page.Material");
                                          updateMessagesFileMaterial("Items.Next-Page.Material");
                                          updateMessagesFileMaterial("Items.Settings.Material");
                                          updateMessagesFileMaterial("Items.MainMenu-Item.Material");
                                          updateMessagesFileMaterial("Items.Self-Morph-View.Material");
                                          updateMessagesFileMaterial("Items.Rename-Pet.Material");
                                          updateMessagesFileMaterial("Items.Random-Mystery-Vault-Animation.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Cosmetics.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Hat.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Particle.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Suit.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Gadget.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Pet.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Morph.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Banner.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Emote.Material");
                                          updateMessagesFileMaterial("Reset-Buttons.Reset-Cloak.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Normal-Mystery-Box.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Gifted-Mystery-Box.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Crafted-Mystery-Box.One-Star.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Crafted-Mystery-Box.Two-Star.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Crafted-Mystery-Box.Three-Star.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Crafted-Mystery-Box.Four-Star.Material");
                                          updateMysteryBoxesFileMaterial("Mystery-Boxes.Types.Crafted-Mystery-Box.Five-Star.Material");
                                          updateAnimationsFileMaterial("Animations.None.Material");
                                          updateAnimationsFileMaterial("Animations.None.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Normal.Material");
                                          updateAnimationsFileMaterial("Animations.Normal.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.CountDown.Material");
                                          updateAnimationsFileMaterial("Animations.CountDown.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Star.Material");
                                          updateAnimationsFileMaterial("Animations.Star.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Star.Mystery-Box-Quality-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Crafting.Material");
                                          updateAnimationsFileMaterial("Animations.Crafting.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Crafting.Mystery-Box-Quality-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Summer.Material");
                                          updateAnimationsFileMaterial("Animations.Summer.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Summer.Mystery-Box-Quality-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Halloween.Material");
                                          updateAnimationsFileMaterial("Animations.Halloween.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Holiday.Material");
                                          updateAnimationsFileMaterial("Animations.Holiday.Mini-Block.Material");
                                          updateAnimationsFileMaterial("Animations.Holiday.Mystery-Box-Quality-Block.Material");
                                          updateGadgetFileMaterial("Gadgets.Fun And Games.Types.Tic Tac Toe.Items.Place-Symbol.Material");
                                          updateGadgetFileMaterial("Gadgets.Fun And Games.Types.Tic Tac Toe.Items.Not-Your-Turn.Material");
                                          updateGadgetFileMaterial("Gadgets.Fun And Games.Types.Tic Tac Toe.Items.Challenger.Material");
                                          updateGadgetFileMaterial("Gadgets.Fun And Games.Types.Tic Tac Toe.Items.Opponent.Material");
                                          updateGadgetFileMaterial("Gadgets.Fun And Games.Types.Tic Tac Toe.Items.Challenger-Symbol.Material");
                                          updateGadgetFileMaterial("Gadgets.Fun And Games.Types.Tic Tac Toe.Items.Opponent-Symbol.Material");
                                          updateGadgetFileMaterial("Gadgets.Musical.Types.Jukebox.Items.Stop-Track.Material");
                                          updateGadgetFileMaterial("Gadgets.Musical.Types.Radio.Items.Track.Material");
                                          updateGadgetFileMaterial("Gadgets.Musical.Types.Radio.Items.Stop-Track.Material");
                                          List<String> blackList1 = new ArrayList<>();

                                          for (String material : FileManager.getGadgetsFile().getStringList("Gadgets.Movement.Types.Paint Trail.BlackList")) {
                                             int idx = 0;
                                             int datax = 0;
                                             boolean isHead = false;
                                             String texture = "";
                                             if (material.contains(":")) {
                                                if (material.startsWith("head")) {
                                                   idx = 373;
                                                   datax = 3;
                                                   isHead = true;
                                                   texture = material.substring(5);
                                                } else {
                                                   idx = Integer.valueOf(material.split("\\:")[0]);
                                                   datax = Integer.valueOf(material.split("\\:")[1]);
                                                }
                                             } else {
                                                idx = Integer.valueOf(material);
                                             }

                                             blackList1.add(
                                                isHead ? "head:" + texture : EnumMaterial.valueOf(idx, datax).getName() + (datax > 15 ? ":" + datax : "") + ""
                                             );
                                          }

                                          FileManager.getGadgetsFile().set("Gadgets.Movement.Types.Paint Trail.BlackList", blackList1);
                                          List<String> blackList2 = new ArrayList<>();

                                          for (String material : FileManager.getGadgetsFile().getStringList("Gadgets.Projectile.Types.Paintball Gun.BlackList")) {
                                             int idx = 0;
                                             int datax = 0;
                                             boolean isHead = false;
                                             String texture = "";
                                             if (material.contains(":")) {
                                                if (material.startsWith("head")) {
                                                   idx = 373;
                                                   datax = 3;
                                                   isHead = true;
                                                   texture = material.substring(5);
                                                } else {
                                                   idx = Integer.valueOf(material.split("\\:")[0]);
                                                   datax = Integer.valueOf(material.split("\\:")[1]);
                                                }
                                             } else {
                                                idx = Integer.valueOf(material);
                                             }

                                             blackList2.add(
                                                isHead ? "head:" + texture : EnumMaterial.valueOf(idx, datax).getName() + (datax > 15 ? ":" + datax : "") + ""
                                             );
                                          }

                                          FileManager.getGadgetsFile().set("Gadgets.Projectile.Types.Paintball Gun.BlackList", blackList2);
                                          FileManager customParticlesFile = FileManager.getCustomParticlesFile();
                                          if (customParticlesFile.get("Custom-Particles") != null) {
                                             for (String s : customParticlesFile.getConfigurationSection("Custom-Particles").getKeys(false)) {
                                                String material = customParticlesFile.getString("Custom-Particles." + s + ".Material");
                                                int idx = 0;
                                                int datax = 0;
                                                boolean isHead = false;
                                                String texture = "";
                                                if (material.contains(":")) {
                                                   if (material.startsWith("head")) {
                                                      idx = 373;
                                                      datax = 3;
                                                      isHead = true;
                                                      texture = material.substring(5);
                                                   } else {
                                                      idx = Integer.valueOf(material.split("\\:")[0]);
                                                      datax = Integer.valueOf(material.split("\\:")[1]);
                                                   }
                                                } else {
                                                   idx = Integer.valueOf(material);
                                                }

                                                customParticlesFile.set(
                                                   "Custom-Particles." + s + ".Material",
                                                   isHead
                                                      ? "head:" + texture
                                                      : EnumMaterial.valueOf(idx, datax).getName() + (datax > 15 ? ":" + datax : "") + ""
                                                );
                                             }
                                          }

                                          FileManager.getConfigFile()
                                             .set(
                                                "Permission.No-Permission.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getConfigFile().getString("Permission.No-Permission.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getConfigFile()
                                             .set(
                                                "Permission.Has-Permission.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getConfigFile().getString("Permission.Has-Permission.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Items.Enough-Mystery-Dust.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Items.Enough-Mystery-Dust.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Items.Not-Enough-Mystery-Dust.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMessagesFile().getString("Items.Not-Enough-Mystery-Dust.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Items.Item-Unpurchasable.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Items.Item-Unpurchasable.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Items.Failed-To-Purchase.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Items.Failed-To-Purchase.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Cosmetics.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Cosmetics.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Hat.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Hat.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Particle.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Particle.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Suit.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Suit.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Gadget.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Gadget.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Pet.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Pet.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Morph.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Morph.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Banner.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Banner.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Emote.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Emote.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMessagesFile()
                                             .set(
                                                "Reset-Buttons.Reset-Cloak.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(FileManager.getMessagesFile().getString("Reset-Buttons.Reset-Cloak.Play-Sound.Sound"))
                                                   .getDefaultName()
                                             );
                                          FileManager.getMysteryBoxesFile()
                                             .set(
                                                "Mystery-Boxes.Found-Loot.Common.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Found-Loot.Common.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getMysteryBoxesFile()
                                             .set(
                                                "Mystery-Boxes.Found-Loot.Rare.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Found-Loot.Rare.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getMysteryBoxesFile()
                                             .set(
                                                "Mystery-Boxes.Found-Loot.Epic.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Found-Loot.Epic.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getMysteryBoxesFile()
                                             .set(
                                                "Mystery-Boxes.Found-Loot.Legendary.Play-Sound.Sound",
                                                SoundEffect.valueOfSound(
                                                      FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Found-Loot.Legendary.Play-Sound.Sound")
                                                   )
                                                   .getDefaultName()
                                             );
                                          FileManager.getConfigFile().set("Config-Version", "1.0.8", "Do not edit this.");
                                       case 8:
                                          if (FileManager.getMainMenuFile().get("MainMenu.Emotes.Material") != null
                                             && FileManager.getMainMenuFile().getString("MainMenu.Emotes.Material").equals("CUSTOM_MATERIAL_2")) {
                                             FileManager.getMainMenuFile()
                                                .set("MainMenu.Emotes.Material", "head:60c432cbc490a8af6e9dfeb28095c0a0ec79fff705fb184674d1e743bd05baa");
                                          }

                                          if (FileManager.getMessagesFile().get("Items.Random-Mystery-Vault-Animation") != null) {
                                             FileManager.getMessagesFile()
                                                .set(
                                                   "GUI-Menus.Mystery-Vault-Animations-Menu.Items.Random-Mystery-Vault-Animation.Name",
                                                   FileManager.getMessagesFile().get("Items.Random-Mystery-Vault-Animation.Name")
                                                );
                                             FileManager.getMessagesFile()
                                                .set(
                                                   "GUI-Menus.Mystery-Vault-Animations-Menu.Items.Random-Mystery-Vault-Animation.Material",
                                                   FileManager.getMessagesFile().get("Items.Random-Mystery-Vault-Animation.Material")
                                                );
                                             FileManager.getMessagesFile()
                                                .set("GUI-Menus.Mystery-Vault-Animations-Menu.Items.Random-Mystery-Vault-Animation.Slot", 40);
                                             FileManager.getMessagesFile()
                                                .set(
                                                   "GUI-Menus.Mystery-Vault-Animations-Menu.Items.Random-Mystery-Vault-Animation.Show",
                                                   FileManager.getMessagesFile().get("Items.Random-Mystery-Vault-Animation.Show")
                                                );
                                             FileManager.getMessagesFile()
                                                .set(
                                                   "GUI-Menus.Mystery-Vault-Animations-Menu.Items.Random-Mystery-Vault-Animation.Lore",
                                                   FileManager.getMessagesFile().get("Items.Random-Mystery-Vault-Animation.Lore")
                                                );
                                          }

                                          setConfigMessage(
                                             "Settings.Hide-Particle-Effect-For-Vanished-Player",
                                             true,
                                             "Set to true will hide particle effect for vanished player."
                                          );
                                          setConfigMessage(
                                             "Settings.Hide-Cloak-Effect-For-Vanished-Player", true, "Set to true will hide cloak effect for vanished player."
                                          );
                                          FileManager.getMessagesFile().set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.1-Star.Lore", null);
                                          FileManager.getMessagesFile().set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.2-Star.Lore", null);
                                          FileManager.getMessagesFile().set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.3-Star.Lore", null);
                                          FileManager.getMessagesFile().set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.4-Star.Lore", null);
                                          FileManager.getMessagesFile().set("GUI-Menus.Mystery-Box-Crafting-Menu.Items.5-Star.Lore", null);
                                          FileManager.getMessagesFile().set("Items.Random-Mystery-Vault-Animation", null);
                                          FileManager.getMessagesFile().set("Gadgets.Fun And Games.Types.Tic Tac Toe.Messages.Already-Had-A-Flower", null);
                                          FileManager.getConfigFile().set("Config-Version", "1.0.9", "Do not edit this.");
                                       case 9:
                                          break;
                                       case 10:
                                          break label507;
                                       case 11:
                                          break label508;
                                       case 12:
                                          break label527;
                                       case 13:
                                          break label510;
                                       case 14:
                                          break label526;
                                       case 15:
                                          break label525;
                                       case 16:
                                          break label548;
                                       case 17:
                                          break label514;
                                       case 18:
                                          break label523;
                                       case 19:
                                          break label522;
                                       default:
                                          return;
                                    }

                                    addConfigMessage("Settings.Gadget-Slot", 5, "The slot when player equip gadget, emote or morph.");
                                    FileManager.getConfigFile().set("Config-Version", "1.0.10", "Do not edit this.");
                                 }

                                 addConfigMessage(
                                    "Settings.Enabled-Mob-Disguise-Damage",
                                    false,
                                    "Do you want to enable mob disguise damage?",
                                    "Set to false will disable damage if disguised."
                                 );
                                 FileManager.getConfigFile().set("Config-Version", "1.0.11", "Do not edit this.");
                              }

                              if (FileManager.getCloaksFile().get("Cloaks.Superhero.Material") != null
                                 && FileManager.getCloaksFile().getString("Cloaks.Superhero.Material").equals("ROSE_RED")) {
                                 FileManager.getCloaksFile().set("Cloaks.Superhero.Material", EnumMaterial.RED_DYE.getName());
                              }

                              if (FileManager.getMessagesFile().get("None-Cosmetic-Has-Been-Selected") != null) {
                                 FileManager.getMessagesFile()
                                    .set("No-Cosmetic-Equipped", FileManager.getMessagesFile().get("None-Cosmetic-Has-Been-Selected"));
                              }

                              FileManager.getMessagesFile().set("None-Cosmetic-Has-Been-Selected", null);
                              FileManager.getConfigFile().set("Config-Version", "1.0.12", "Do not edit this.");
                           }

                           FileManager.getMessagesFile().set("None-Cosmetic-Equipped", null);
                           FileManager.getConfigFile().set("Config-Version", "1.0.13", "Do not edit this.");
                        }

                        if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Holograms.Available-Mystery-Boxes") != null) {
                           FileManager.getMysteryBoxesFile()
                              .set(
                                 "Mystery-Boxes.Holograms.Individual-Holograms.Available-Mystery-Boxes",
                                 FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Holograms.Available-Mystery-Boxes")
                              );
                        }

                        if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Holograms.Zero-Mystery-Box-Available") != null) {
                           FileManager.getMysteryBoxesFile()
                              .set(
                                 "Mystery-Boxes.Holograms.Individual-Holograms.Zero-Mystery-Box-Available",
                                 FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Holograms.Zero-Mystery-Box-Available")
                              );
                        }

                        FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Holograms.Available-Mystery-Boxes", null);
                        FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Holograms.Zero-Mystery-Box-Available", null);
                        FileManager.getConfigFile().set("Config-Version", "1.0.14", "Do not edit this.");
                     }

                     addConfigMessage("Player-Data.MySQL.useSSL", false);
                     addConfigMessage("Settings.Show-Name-For-Mob-Disguise", true, "Display player name above the mob disguise.");
                     if (FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Common") != null) {
                        FileManager.getMysteryBoxesFile()
                           .set("Mystery-Boxes.Chances.One-Star.Common", FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Common"));
                     }

                     if (FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Rare") != null) {
                        FileManager.getMysteryBoxesFile()
                           .set("Mystery-Boxes.Chances.One-Star.Rare", FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Rare"));
                     }

                     if (FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Epic") != null) {
                        FileManager.getMysteryBoxesFile()
                           .set("Mystery-Boxes.Chances.One-Star.Epic", FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Epic"));
                     }

                     if (FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Legendary") != null) {
                        FileManager.getMysteryBoxesFile()
                           .set("Mystery-Boxes.Chances.One-Star.Legendary", FileManager.getMessagesFile().get("Mystery-Boxes.Chance.Legendary"));
                     }

                     FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Chance", null);
                     FileManager.getConfigFile().set("Config-Version", "1.0.15", "Do not edit this.");
                  }

                  if (FileManager.getConfigFile().get("Item-Cost-Discount.Discount-Rates") != null) {
                     for (String s : FileManager.getConfigFile().getConfigurationSection("Item-Cost-Discount.Discount-Rates").getKeys(false)) {
                        List<String> enoughDustLore = new ArrayList<>();
                        List<String> notEnoughDustLore = new ArrayList<>();

                        for (String lore : FileManager.getConfigFile().getStringList("Item-Cost-Discount.Discount-Rates." + s + ".Lore.Enough-Mystery-Dust")) {
                           if (lore.contains("MYSTERY_DUST}")) {
                              enoughDustLore.add(lore.replace("MYSTERY_DUST}", "COST}"));
                           } else {
                              enoughDustLore.add(lore);
                           }
                        }

                        setConfigMessage("Item-Cost-Discount.Discount-Rates." + s + ".Lore.Enough-Mystery-Dust", enoughDustLore);

                        for (String lore : FileManager.getConfigFile()
                           .getStringList("Item-Cost-Discount.Discount-Rates." + s + ".Lore.Not-Enough-Mystery-Dust")) {
                           if (lore.contains("{SURPLUS_MYSTERY_DUST}")) {
                              notEnoughDustLore.add(lore.replace("{SURPLUS_MYSTERY_DUST}", "{COST_LEFT}"));
                           } else if (lore.contains("MYSTERY_DUST}")) {
                              notEnoughDustLore.add(lore.replace("MYSTERY_DUST}", "COST}"));
                           } else {
                              notEnoughDustLore.add(lore);
                           }
                        }

                        setConfigMessage("Item-Cost-Discount.Discount-Rates." + s + ".Lore.Not-Enough-Mystery-Dust", notEnoughDustLore);
                     }

                     if (FileManager.getConfigFile().get("Item-Cost-Discount.Discount-Rates.Default") != null) {
                        int priority = FileManager.getConfigFile().getInt("Item-Cost-Discount.Discount-Rates.Default.Priority");
                        String permission = FileManager.getConfigFile().getString("Item-Cost-Discount.Discount-Rates.Default.Permission");
                        int rate = FileManager.getConfigFile().getInt("Item-Cost-Discount.Discount-Rates.Default.Rate");
                        List<String> enoughDustLore = FileManager.getConfigFile()
                           .getStringList("Item-Cost-Discount.Discount-Rates.Default.Lore.Enough-Mystery-Dust");
                        List<String> notEnoughDustLore = FileManager.getConfigFile()
                           .getStringList("Item-Cost-Discount.Discount-Rates.Default.Lore.Not-Enough-Mystery-Dust");
                        setConfigMessage(
                           "Item-Cost-Discount.Discount-Rates.Default",
                           "",
                           "The name of the discount group.",
                           "This name is use for placeholder to get the cost after discount.",
                           "Placeholder Syntax: {<name>_COST}",
                           "Example: The placeholder for 'Default' is {DEFAULT_COST}.",
                           "{COST}: Get the original price.",
                           "{COST_LEFT}: How many cost left you need."
                        );
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.Default.Priority", priority, "Higher numbers override lower number groups.");
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.Default.Permission", permission, "The permission to grant cost discount.");
                        setConfigMessage(
                           "Item-Cost-Discount.Discount-Rates.Default.Rate",
                           rate,
                           "Discount rates.",
                           "Range: 0 - 100",
                           "If you purchase an item with 100 cost and 20% off,",
                           "your final price will be 80."
                        );
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.Default.Lore.Enough-Mystery-Dust", enoughDustLore);
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.Default.Lore.Not-Enough-Mystery-Dust", notEnoughDustLore);
                        if (FileManager.getConfigFile().get("Item-Cost-Discount.Discount-Rates.VIP") != null) {
                           priority = FileManager.getConfigFile().getInt("Item-Cost-Discount.Discount-Rates.VIP.Priority");
                           permission = FileManager.getConfigFile().getString("Item-Cost-Discount.Discount-Rates.VIP.Permission");
                           rate = FileManager.getConfigFile().getInt("Item-Cost-Discount.Discount-Rates.VIP.Rate");
                           enoughDustLore = FileManager.getConfigFile().getStringList("Item-Cost-Discount.Discount-Rates.VIP.Lore.Enough-Mystery-Dust");
                           notEnoughDustLore = FileManager.getConfigFile().getStringList("Item-Cost-Discount.Discount-Rates.VIP.Lore.Not-Enough-Mystery-Dust");
                           setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP", "");
                           setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Priority", priority, "Higher numbers override.");
                           setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Permission", permission, "The permission to granted discount.");
                           setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Rate", rate, "Discount rates.");
                           setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Lore.Enough-Mystery-Dust", enoughDustLore);
                           setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Lore.Not-Enough-Mystery-Dust", notEnoughDustLore);
                        }
                     } else if (FileManager.getConfigFile().get("Item-Cost-Discount.Discount-Rates.VIP") != null) {
                        int priority = FileManager.getConfigFile().getInt("Item-Cost-Discount.Discount-Rates.VIP.Priority");
                        String permission = FileManager.getConfigFile().getString("Item-Cost-Discount.Discount-Rates.VIP.Permission");
                        int rate = FileManager.getConfigFile().getInt("Item-Cost-Discount.Discount-Rates.VIP.Rate");
                        List<String> enoughDustLore = FileManager.getConfigFile()
                           .getStringList("Item-Cost-Discount.Discount-Rates.VIP.Lore.Enough-Mystery-Dust");
                        List<String> notEnoughDustLore = FileManager.getConfigFile()
                           .getStringList("Item-Cost-Discount.Discount-Rates.VIP.Lore.Not-Enough-Mystery-Dust");
                        setConfigMessage(
                           "Item-Cost-Discount.Discount-Rates.VIP",
                           "",
                           "The name of the discount group.",
                           "This name is use for placeholder to get the cost after discount.",
                           "Placeholder Syntax: {<name>_COST}",
                           "Example: The placeholder for 'Default' is {DEFAULT_COST}.",
                           "{COST}: Get the original price.",
                           "{COST_LEFT}: How many cost left you need."
                        );
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Priority", priority, "Higher numbers override lower number groups.");
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Permission", permission, "The permission to grant cost discount.");
                        setConfigMessage(
                           "Item-Cost-Discount.Discount-Rates.VIP.Rate",
                           rate,
                           "Discount rates.",
                           "Range: 0 - 100",
                           "If you purchase an item with 100 cost and 20% off,",
                           "your final price will be 80."
                        );
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Lore.Enough-Mystery-Dust", enoughDustLore);
                        setConfigMessage("Item-Cost-Discount.Discount-Rates.VIP.Lore.Not-Enough-Mystery-Dust", notEnoughDustLore);
                     }
                  }

                  if (FileManager.getMessagesFile().get("Items.Enough-Mystery-Dust.Lore") != null) {
                     List<String> newLore = new ArrayList<>();

                     for (String lore : FileManager.getMessagesFile().getStringList("Items.Enough-Mystery-Dust.Lore")) {
                        if (lore.contains("{MYSTERY_DUST}")) {
                           newLore.add(lore.replace("{MYSTERY_DUST}", "{COST}"));
                        } else {
                           newLore.add(lore);
                        }
                     }

                     FileManager.getMessagesFile().set("Items.Enough-Mystery-Dust.Lore", newLore);
                  }

                  if (FileManager.getMessagesFile().get("Items.Not-Enough-Mystery-Dust.Lore") != null) {
                     List<String> newLore = new ArrayList<>();

                     for (String lore : FileManager.getMessagesFile().getStringList("Items.Not-Enough-Mystery-Dust.Lore")) {
                        if (lore.contains("{MYSTERY_DUST}")) {
                           newLore.add(lore.replace("{MYSTERY_DUST}", "{COST}"));
                        } else if (lore.contains("{SURPLUS_MYSTERY_DUST}")) {
                           newLore.add(lore.replace("{SURPLUS_MYSTERY_DUST}", "{COST_LEFT}"));
                        } else {
                           newLore.add(lore);
                        }
                     }

                     FileManager.getMessagesFile().set("Items.Not-Enough-Mystery-Dust.Lore", newLore);
                  }

                  if (FileManager.getConfigFile().getString("Player-Data.Storage").equalsIgnoreCase("mysql")) {
                     FileManager.getConfigFile().set("Update-MySQL", true, "Do not edit this.");
                  }

                  boolean mysteryDust = false;
                  if (FileManager.getConfigFile().get("Cosmetic-Item-Purchase.Mystery-Dust-Storage") != null) {
                     if (!FileManager.getConfigFile().getString("Cosmetic-Item-Purchase.Mystery-Dust-Storage").equalsIgnoreCase("file")
                        && !FileManager.getConfigFile().getString("Cosmetic-Item-Purchase.Mystery-Dust-Storage").equalsIgnoreCase("mysql")) {
                        setConfigMessage(
                           "Cosmetic-Item-Purchase.Mystery-Dust-Storage",
                           FileManager.getConfigFile().getString("Cosmetic-Item-Purchase.Mystery-Dust-Storage"),
                           "Set the storage where do you want to save mystery dust.",
                           "Available storages: 'default', 'coinsapi', 'playerpoints', 'vault'.",
                           "'default' represent follow player data storage."
                        );
                     } else {
                        setConfigMessage(
                           "Cosmetic-Item-Purchase.Mystery-Dust-Storage",
                           "default",
                           "Set the storage where do you want to save mystery dust.",
                           "Available storages: 'default', 'coinsapi', 'playerpoints', 'vault'.",
                           "'default' represent follow player data storage."
                        );
                        mysteryDust = true;
                     }
                  }

                  if (FileManager.getConfigFile().get("Player-Data.Storage") != null
                     && FileManager.getConfigFile().getString("Player-Data.Storage").equalsIgnoreCase("file")) {
                     FileManager.getConfigFile().set("Player-Data.Storage", "sqlite");
                     final boolean migrate = mysteryDust;
                     BukkitRunnable task = new BukkitRunnable() {
                        public void run() {
                           if (GadgetsMenu.getDatabaseManager() != null && GadgetsMenu.getGadgetsMenuData().getDatabaseStorage() == DatabaseStorage.SQLITE) {
                              OldConfigurationManager.migrateUserData(migrate);
                              this.cancel();
                           }
                        }
                     };
                     task.runTaskTimerAsynchronously(GadgetsMenu.getInstance(), 20L, 20L);
                  }

                  FileManager.getConfigFile().set("Config-Version", "1.0.16", "Do not edit this.");
               }

               addConfigMessage("Menu-Item.Click-Type", "LEFT_AND_RIGHT", "The way to open menu selector.", "Click Type: LEFT, RIGHT, LEFT_AND_RIGHT");
               FileManager.getConfigFile().set("Config-Version", "1.0.17", "Do not edit this.");
            }

            if (FileManager.getMessagesFile().get("GUI-Menus.Mystery-Vault-Menu.Items.Gift-Inventory.Texture") != null) {
               FileManager.getMessagesFile()
                  .set(
                     "GUI-Menus.Mystery-Vault-Menu.Items.Gift-Inventory.Material",
                     "head:"
                        + FileManager.getMessagesFile()
                           .getString("GUI-Menus.Mystery-Vault-Menu.Items.Gift-Inventory.Texture")
                           .replace("http://textures.minecraft.net/texture/", "")
                  );
            }

            FileManager.getMessagesFile().set("GUI-Menus.Mystery-Vault-Menu.Items.Gift-Inventory.Texture", null);
            FileManager.getConfigFile().set("Config-Version", "1.0.18", "Do not edit this.");
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Name") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.One-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Two-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Three-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Four-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Five-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Name", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Material") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.One-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Two-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Three-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Four-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Five-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Material", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.One-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.One-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.One-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.One-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Two-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Two-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Two-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Two-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Three-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Three-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Three-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Three-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Four-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Four-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Four-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Four-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Five-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Five-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Five-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Quality.Five-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Expiry-Date") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Messages.Expiry-Date",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Expiry-Date")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Expiry-Date", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Never-Expired") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Normal-Mystery-Box.Messages.Never-Expired",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Never-Expired")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore.Never-Expired", null);
         }

         FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Normal-Mystery-Box.Lore", null);
         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Name") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.One-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Two-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Three-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Four-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Five-Star.Name",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Name")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Name", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Material") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.One-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Two-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Three-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Four-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Five-Star.Material",
                  FileManager.getMysteryBoxesFile().getString("Mystery-Boxes.Types.Gifted-Mystery-Box.Material")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Material", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.One-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.One-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.One-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.One-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Two-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Two-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Two-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Two-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Three-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Three-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Three-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Three-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Four-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Four-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Four-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Four-Star", null);
         }

         if (FileManager.getMysteryBoxesFile().get("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Five-Star") != null) {
            FileManager.getMysteryBoxesFile()
               .addDefault(
                  "Mystery-Boxes.Types.Gifted-Mystery-Box.Five-Star.Lore",
                  FileManager.getMysteryBoxesFile().getStringList("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Five-Star")
               );
            FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore.Five-Star", null);
         }

         FileManager.getMysteryBoxesFile().set("Mystery-Boxes.Types.Gifted-Mystery-Box.Lore", null);
         FileManager.getConfigFile().set("Config-Version", "1.0.19", "Do not edit this.");
      }

      if (FileManager.getMessagesFile().get("Items.Unlocked.Lore") != null) {
         List<String> newLore = new ArrayList<>();

         for (String msg : FileManager.getMessagesFile().getStringList("Items.Unlocked.Lore")) {
            newLore.add(msg.replace("{HASPERMISSION}", "{UNLOCKED_ITEMS}"));
         }

         FileManager.getMessagesFile().set("Items.Unlocked.Lore", newLore);
      }

      FileManager.getConfigFile().set("Config-Version", "1.0.20", "Do not edit this.");
   }

   private static void addConfigMessage(String path, Object arg1, String... comments) {
      FileManager.getConfigFile().addDefault(path, arg1, comments);
   }

   private static void setConfigMessage(String path, Object arg1, String... comments) {
      FileManager.getConfigFile().set(path, arg1, comments);
   }

   private static void updateMainMenuFileMaterial(String path) {
      String material = FileManager.getMainMenuFile().getString(path);
      if (material != null) {
         int id = 0;
         int data = 0;
         boolean isHead = false;
         String texture = "";
         if (material.contains(":")) {
            if (material.startsWith("head")) {
               id = 373;
               data = 3;
               isHead = true;
               texture = material.substring(5);
            } else {
               id = Integer.valueOf(material.split("\\:")[0]);
               data = Integer.valueOf(material.split("\\:")[1]);
            }
         } else {
            try {
               id = Integer.valueOf(material);
            } catch (NumberFormatException e) {
               return;
            }
         }

         FileManager.getMainMenuFile().set(path, isHead ? "head:" + texture : EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "") + "");
      }
   }

   private static void updateMessagesFileMaterial(String path) {
      String material = FileManager.getMessagesFile().getString(path);
      if (material != null) {
         int id = 0;
         int data = 0;
         boolean isHead = false;
         String texture = "";
         if (material.contains(":")) {
            if (material.startsWith("head")) {
               id = 373;
               data = 3;
               isHead = true;
               texture = material.substring(5);
            } else {
               id = Integer.valueOf(material.split("\\:")[0]);
               data = Integer.valueOf(material.split("\\:")[1]);
            }
         } else {
            try {
               id = Integer.valueOf(material);
            } catch (NumberFormatException e) {
               return;
            }
         }

         FileManager.getMessagesFile().set(path, isHead ? "head:" + texture : EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "") + "");
      }
   }

   private static void updateMysteryBoxesFileMaterial(String path) {
      String material = FileManager.getMysteryBoxesFile().getString(path);
      if (material != null) {
         int id = 0;
         int data = 0;
         boolean isHead = false;
         String texture = "";
         if (material.contains(":")) {
            if (material.startsWith("head")) {
               id = 373;
               data = 3;
               isHead = true;
               texture = material.substring(5);
            } else {
               id = Integer.valueOf(material.split("\\:")[0]);
               data = Integer.valueOf(material.split("\\:")[1]);
            }
         } else {
            try {
               id = Integer.valueOf(material);
            } catch (NumberFormatException e) {
               return;
            }
         }

         FileManager.getMysteryBoxesFile()
            .set(path, isHead ? "head:" + texture : EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "") + "");
      }
   }

   private static void updateAnimationsFileMaterial(String path) {
      String material = FileManager.getAnimationsFile().getString(path);
      if (material != null) {
         int id = 0;
         int data = 0;
         boolean isHead = false;
         String texture = "";
         if (material.contains(":")) {
            if (material.startsWith("head")) {
               id = 373;
               data = 3;
               isHead = true;
               texture = material.substring(5);
            } else {
               id = Integer.valueOf(material.split("\\:")[0]);
               data = Integer.valueOf(material.split("\\:")[1]);
            }
         } else {
            try {
               id = Integer.valueOf(material);
            } catch (NumberFormatException e) {
               return;
            }
         }

         FileManager.getAnimationsFile().set(path, isHead ? "head:" + texture : EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "") + "");
      }
   }

   private static void updateGadgetFileMaterial(String path) {
      String material = FileManager.getGadgetsFile().getString(path);
      if (material != null) {
         int id = 0;
         int data = 0;
         boolean isHead = false;
         String texture = "";
         if (material.contains(":")) {
            if (material.startsWith("head")) {
               id = 373;
               data = 3;
               isHead = true;
               texture = material.substring(5);
            } else {
               id = Integer.valueOf(material.split("\\:")[0]);
               data = Integer.valueOf(material.split("\\:")[1]);
            }
         } else {
            try {
               id = Integer.valueOf(material);
            } catch (NumberFormatException e) {
               return;
            }
         }

         FileManager.getGadgetsFile().set(path, isHead ? "head:" + texture : EnumMaterial.valueOf(id, data).getName() + (data > 15 ? ":" + data : "") + "");
      }
   }
}
