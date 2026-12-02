package com.yapzhenyie.GadgetsMenu.nms;

import com.yapzhenyie.GadgetsMenu.GadgetsMenu;
import com.yapzhenyie.GadgetsMenu.log.LoggerManager;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.ArmorStandSlot;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.IJSONMessage;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.PetUtils;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSArmorStand;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.entity.NMSEntityBase;
import com.yapzhenyie.GadgetsMenu.nms.interfaces.util.INMSParticle;
import com.yapzhenyie.GadgetsMenu.utils.ChatUtil;
import com.yapzhenyie.GadgetsMenu.utils.EnumMaterial;
import com.yapzhenyie.GadgetsMenu.utils.EnumPotion;
import com.yapzhenyie.GadgetsMenu.utils.GMaterial;
import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDismountEvent;
import org.bukkit.inventory.ItemStack;

public interface NMSManager {
   default ItemStack spawnEgg(ItemStack item, String name) {
      if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         return item;
      }

      String id = name;
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_11_R1)) {
         id = "minecraft:" + name.toLowerCase();
      }

      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            Object itemStack = ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
            );
            Object tag;
            if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
               tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "s");
            } else {
               tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "t");
            }

            if (tag == null) {
               tag = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance();
            }

            Object nbtTagCompound = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt"))
               .newInstance();
            ReflectionUtils.invokeMethod(nbtTagCompound, "a", "id", id);
            ReflectionUtils.invokeMethod(tag, "a", "EntityTag", nbtTagCompound);
            ReflectionUtils.invokeMethod(itemStack, "c", tag);
            return (ItemStack)ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asBukkitCopy", itemStack
            );
         } else {
            Object itemStack = ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
            );
            Object tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "getTag");
            if (tag == null) {
               tag = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance();
            }

            Object nbtTagCompound = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt"))
               .newInstance();
            ReflectionUtils.invokeMethod(nbtTagCompound, "setString", "id", id);
            ReflectionUtils.invokeMethod(tag, "set", "EntityTag", nbtTagCompound);
            ReflectionUtils.invokeMethod(itemStack, "setTag", tag);
            return (ItemStack)ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asBukkitCopy", itemStack
            );
         }
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | InstantiationException | ClassNotFoundException e) {
         e.printStackTrace();
         return item;
      }
   }

   void removePathfinders(Entity var1);

   void followPlayer(Player var1, Entity var2, double var3);

   void makeEntityPanic(Entity var1);

   default void setPassenger(Player player, Player passenger) {
      player.setPassenger(passenger);
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         try {
            Method getHandle = ReflectionUtils.getMethod(
               "CraftPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY), "getHandle"
            );
            Object packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutMount", "network.protocol.game"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("Entity", "world.entity")
               )
               .newInstance(getHandle.invoke(player));

            for (Player p : Bukkit.getOnlinePlayers()) {
               ReflectionUtils.sendPacket(p, packet);
            }
         } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | SecurityException e) {
            e.printStackTrace();
         }
      }
   }

   default void leaveVehicle(Player player) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         if (player.getPassenger() != null) {
            try {
               if (ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY.getClass("CraftPlayer").isInstance(player.getPassenger())) {
                  player.getPassenger().leaveVehicle();
                  Method getHandle = ReflectionUtils.getMethod(
                     "CraftPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY), "getHandle"
                  );
                  Object packet = ReflectionUtils.getConstructor(
                        ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutMount", "network.protocol.game"),
                        ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("Entity", "world.entity")
                     )
                     .newInstance(getHandle.invoke(player));

                  for (Player p : Bukkit.getOnlinePlayers()) {
                     ReflectionUtils.sendPacket(p, packet);
                  }
               }
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | SecurityException | InstantiationException | NoSuchMethodException e) {
               e.printStackTrace();
            }
         }
      }
   }

   default void passengerDismount(Object event) {
      if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_9_R1)) {
         try {
            if (!ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY.getClass("CraftPlayer").isInstance(((EntityDismountEvent)event).getDismounted())) {
               return;
            }

            ((EntityDismountEvent)event).getDismounted().setPassenger(null);
            Bukkit.getScheduler()
               .runTaskLater(
                  GadgetsMenu.getInstance(),
                  () -> {
                     try {
                        Method getHandle = ReflectionUtils.getMethod(
                           "CraftPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY), "getHandle"
                        );
                        Object packet = ReflectionUtils.getConstructor(
                              ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutMount", "network.protocol.game"),
                              ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("Entity", "world.entity")
                           )
                           .newInstance(getHandle.invoke(((EntityDismountEvent)event).getDismounted()));

                        for (Player p : Bukkit.getOnlinePlayers()) {
                           ReflectionUtils.sendPacket(p, packet);
                        }
                     } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | SecurityException | InstantiationException e) {
                        e.printStackTrace();
                     }
                  },
                  2L
               );
         } catch (ClassNotFoundException e) {
            e.printStackTrace();
         }
      }
   }

   default IJSONMessage newJSONMessage(String text) {
      return new JSONMessage(text);
   }

   default void sendActionbarMessage(Player player, String message) {
      Object packet = null;

      try {
         String JSONString = this.newJSONMessage(ChatUtil.format(message)).toJSONString();
         Object component = ReflectionUtils.invokeMethod(
            null,
            VersionManager.isServerVersionEqual(ServerVersion.v1_8_R1)
               ? ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatSerializer")
               : ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent$ChatSerializer", "network.chat"),
            "a",
            JSONString
         );
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_19_R1)) {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ClientboundSetActionBarTextPacket", "network.protocol.game"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent", "network.chat")
               )
               .newInstance(component);
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_16_R1)) {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutChat", "network.protocol.game"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent", "network.chat"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatMessageType", "network.chat"),
                  UUID.class
               )
               .newInstance(
                  component,
                  ReflectionUtils.invokeMethod(
                     null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatMessageType", "network.chat"), "valueOf", "GAME_INFO"
                  ),
                  UUID.randomUUID()
               );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_12_R1)) {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutChat"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatMessageType")
               )
               .newInstance(
                  component,
                  ReflectionUtils.invokeMethod(null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("ChatMessageType"), "valueOf", "GAME_INFO")
               );
         } else {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutChat"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("IChatBaseComponent"),
                  byte.class
               )
               .newInstance(component, (byte)2);
         }
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | InstantiationException e) {
         e.printStackTrace();
      }

      ReflectionUtils.sendPacket(player, packet);
   }

   default ItemStack getPotionFromId(ItemStack itemStack, GMaterial material) {
      if (VersionManager.isServerVersionBetween(ServerVersion.v1_8_R1, ServerVersion.v1_9_R1)) {
         return itemStack;
      }

      if (material.getEnumMaterial() != EnumMaterial.POTION
         && material.getEnumMaterial() != EnumMaterial.SPLASH_POTION
         && material.getEnumMaterial() != EnumMaterial.LINGERING_POTION) {
         return itemStack;
      }

      EnumPotion ePotion = EnumPotion.valueOfMaterialData(material.getData());
      return new Potion(
            Potion.PotionType.valueOf(ePotion.getPotionType().toString()),
            ePotion.isStrong(),
            ePotion.isExtend(),
            material.getEnumMaterial() == EnumMaterial.LINGERING_POTION,
            material.getEnumMaterial() == EnumMaterial.SPLASH_POTION
         )
         .toItemStack(itemStack);
   }

   default ItemStack getPotionFromId(ItemStack itemStack, EnumMaterial material, int data) {
      return this.getPotionFromId(itemStack, new GMaterial(material, data));
   }

   PetUtils pet(Entity var1);

   NMSArmorStand spawnNMSArmorStand(World var1, double var2, double var4, double var6, String var8);

   NMSArmorStand spawnNMSArmorStandFollower(
      World var1, double var2, double var4, double var6, Player var8, double var9, String var11, ArmorStandSlot var12, ItemStack var13
   );

   boolean isNMSEntityBase(Entity var1);

   NMSEntityBase getNMSEntityBase(Entity var1);

   NMSEntityBase getNMSEntityBaseById(World var1, int var2);

   default ItemStack createBook(String title, String page1, List<String> contents) {
      ItemStack item = new ItemStack(Material.WRITTEN_BOOK, 1);

      try {
         Object itemStackObj = ReflectionUtils.invokeMethod(
            null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
         );
         Object tagCompound = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance();
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            ReflectionUtils.invokeMethod(tagCompound, "a", "title", title);
            ReflectionUtils.invokeMethod(tagCompound, "a", "author", "GadgetsMenu");
         } else {
            ReflectionUtils.invokeMethod(tagCompound, "setString", "title", title);
            ReflectionUtils.invokeMethod(tagCompound, "setString", "author", "GadgetsMenu");
         }

         Object tagList = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagList", "nbt")).newInstance();
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_15_R1)) {
            ReflectionUtils.invokeMethod(
               tagList, "add", ReflectionUtils.invokeMethod(null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagString", "nbt"), "a", page1)
            );

            for (String content : contents) {
               ReflectionUtils.invokeMethod(
                  tagList,
                  "add",
                  ReflectionUtils.invokeMethod(null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagString", "nbt"), "a", content)
               );
            }
         } else {
            ReflectionUtils.invokeMethod(
               tagList,
               "add",
               ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagString"), String.class).newInstance(page1)
            );

            for (String content : contents) {
               ReflectionUtils.invokeMethod(
                  tagList,
                  "add",
                  ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagString"), String.class).newInstance(content)
               );
            }
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            ReflectionUtils.invokeMethod(tagCompound, "a", "pages", tagList);
            ReflectionUtils.invokeMethod(itemStackObj, "c", tagCompound);
         } else {
            ReflectionUtils.invokeMethod(tagCompound, "set", "pages", tagList);
            ReflectionUtils.invokeMethod(itemStackObj, "setTag", tagCompound);
         }

         return (ItemStack)ReflectionUtils.invokeMethod(
            null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asBukkitCopy", itemStackObj
         );
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | InstantiationException e) {
         e.printStackTrace();
         return item;
      }
   }

   default void openBook(ItemStack book, Player player) {
      int slot = player.getInventory().getHeldItemSlot();
      ItemStack itemHolding = player.getInventory().getItem(slot);
      player.getInventory().setItem(slot, book);
      Object packet = null;

      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_14_R1)) {
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutOpenBook", "network.protocol.game"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("EnumHand", "world")
               )
               .newInstance(
                  ReflectionUtils.invokeMethod(null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("EnumHand", "world"), "valueOf", "MAIN_HAND")
               );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
            ByteBuf buf = Unpooled.buffer(256);
            buf.setByte(0, 0);
            buf.writerIndex(1);
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutCustomPayload"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("MinecraftKey"),
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketDataSerializer")
               )
               .newInstance(
                  ReflectionUtils.invokeMethod(null, ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("MinecraftKey"), "a", "minecraft:book_open"),
                  ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketDataSerializer"), ByteBuf.class).newInstance(buf)
               );
         } else {
            ByteBuf buf = Unpooled.buffer(256);
            buf.setByte(0, 0);
            buf.writerIndex(1);
            packet = ReflectionUtils.getConstructor(
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketPlayOutCustomPayload"),
                  String.class,
                  ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketDataSerializer")
               )
               .newInstance(
                  "MC|BOpen",
                  ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("PacketDataSerializer"), ByteBuf.class).newInstance(buf)
               );
         }
      } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
         e.printStackTrace();
      }

      ReflectionUtils.sendPacket(player, packet);
      player.getInventory().setItem(slot, itemHolding);
   }

   default String getNBTTag(ItemStack item, String name) {
      if (item != null && name != null) {
         try {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
               Object itemStack = ReflectionUtils.invokeMethod(
                  null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
               );
               if (itemStack == null) {
                  return null;
               }

               if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
                  if (!(Boolean)ReflectionUtils.invokeMethod(itemStack, "r")) {
                     return null;
                  }
               } else if (!(Boolean)ReflectionUtils.invokeMethod(itemStack, "s")) {
                  return null;
               }

               Object tag;
               if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
                  tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "s");
               } else {
                  tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "t");
               }

               String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
               if (tag != null && (Boolean)ReflectionUtils.invokeMethod(tag, "e", nbtTagPrefix)) {
                  Object compoundObj = ReflectionUtils.invokeMethod(tag, "p", nbtTagPrefix);
                  return (String)ReflectionUtils.invokeMethod(compoundObj, "l", name);
               } else {
                  return null;
               }
            } else {
               Object itemStack = ReflectionUtils.invokeMethod(
                  null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
               );
               if (itemStack != null && (Boolean)ReflectionUtils.invokeMethod(itemStack, "hasTag")) {
                  Object tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "getTag");
                  String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
                  if (tag != null && (Boolean)ReflectionUtils.invokeMethod(tag, "hasKey", nbtTagPrefix)) {
                     Object compoundObj = ReflectionUtils.invokeMethod(tag, "getCompound", nbtTagPrefix);
                     return (String)ReflectionUtils.invokeMethod(compoundObj, "getString", name);
                  } else {
                     return null;
                  }
               } else {
                  return null;
               }
            }
         } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
         }
      } else {
         return null;
      }
   }

   default ItemStack setNBTTag(ItemStack item, String name, String value) {
      if (item == null) {
         LoggerManager.warn("Failed to set NBT data.");
         return item;
      }

      try {
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            Object itemStack = ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
            );
            Object tag;
            if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
               tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "s");
            } else {
               tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "t");
            }

            if (tag == null) {
               tag = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance();
               ReflectionUtils.invokeMethod(itemStack, "c", tag);
            }

            String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
            if (!(Boolean)ReflectionUtils.invokeMethod(tag, "e", nbtTagPrefix)) {
               ReflectionUtils.invokeMethod(
                  tag,
                  "a",
                  nbtTagPrefix,
                  ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance()
               );
            }

            Object compoundObj = ReflectionUtils.invokeMethod(tag, "p", nbtTagPrefix);
            ReflectionUtils.invokeMethod(compoundObj, "a", name, value);
            return (ItemStack)ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asCraftMirror", itemStack
            );
         } else {
            Object itemStack = ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
            );
            Object tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "getTag");
            if (tag == null) {
               tag = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance();
               ReflectionUtils.invokeMethod(itemStack, "setTag", tag);
            }

            String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
            if (!(Boolean)ReflectionUtils.invokeMethod(tag, "hasKey", nbtTagPrefix)) {
               ReflectionUtils.invokeMethod(
                  tag,
                  "set",
                  nbtTagPrefix,
                  ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance()
               );
            }

            Object compoundObj = ReflectionUtils.invokeMethod(tag, "getCompound", nbtTagPrefix);
            ReflectionUtils.invokeMethod(compoundObj, "setString", name, value);
            return (ItemStack)ReflectionUtils.invokeMethod(
               null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asCraftMirror", itemStack
            );
         }
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | SecurityException | InstantiationException e) {
         e.printStackTrace();
         return null;
      }
   }

   default boolean hasNBTTag(ItemStack item, String name) {
      if (item != null && name != null) {
         try {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
               Object itemStack = ReflectionUtils.invokeMethod(
                  null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
               );
               if (itemStack == null) {
                  return false;
               }

               if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
                  if (!(Boolean)ReflectionUtils.invokeMethod(itemStack, "r")) {
                     return false;
                  }
               } else if (!(Boolean)ReflectionUtils.invokeMethod(itemStack, "s")) {
                  return false;
               }

               Object tag;
               if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
                  tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "s");
               } else {
                  tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "t");
               }

               String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
               if (tag != null && (Boolean)ReflectionUtils.invokeMethod(tag, "e", nbtTagPrefix)) {
                  Object compoundObj = ReflectionUtils.invokeMethod(tag, "p", nbtTagPrefix);
                  String result = (String)ReflectionUtils.invokeMethod(compoundObj, "l", name);
                  return result != null && !result.isEmpty();
               } else {
                  return false;
               }
            } else {
               Object itemStack = ReflectionUtils.invokeMethod(
                  null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
               );
               if (itemStack != null && (Boolean)ReflectionUtils.invokeMethod(itemStack, "hasTag")) {
                  Object tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "getTag");
                  String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
                  if (tag != null && (Boolean)ReflectionUtils.invokeMethod(tag, "hasKey", nbtTagPrefix)) {
                     Object compoundObj = ReflectionUtils.invokeMethod(tag, "getCompound", nbtTagPrefix);
                     String result = (String)ReflectionUtils.invokeMethod(compoundObj, "getString", name);
                     return result != null && !result.isEmpty();
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            }
         } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
         }
      } else {
         return false;
      }
   }

   default boolean isNBTTagEqual(ItemStack item, String name, String value) {
      if (item != null && name != null) {
         try {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
               Object itemStack = ReflectionUtils.invokeMethod(
                  null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
               );
               if (itemStack == null) {
                  return false;
               }

               if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
                  if (!(Boolean)ReflectionUtils.invokeMethod(itemStack, "r")) {
                     return false;
                  }
               } else if (!(Boolean)ReflectionUtils.invokeMethod(itemStack, "s")) {
                  return false;
               }

               Object tag;
               if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
                  tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "s");
               } else {
                  tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "t");
               }

               String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
               if (tag != null && (Boolean)ReflectionUtils.invokeMethod(tag, "e", nbtTagPrefix)) {
                  Object compoundObj = ReflectionUtils.invokeMethod(tag, "p", nbtTagPrefix);
                  String result = (String)ReflectionUtils.invokeMethod(compoundObj, "l", name);
                  return result != null && !result.isEmpty() ? result.equals(value) : false;
               } else {
                  return false;
               }
            } else {
               Object itemStack = ReflectionUtils.invokeMethod(
                  null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
               );
               if (itemStack != null && (Boolean)ReflectionUtils.invokeMethod(itemStack, "hasTag")) {
                  Object tag = ReflectionUtils.invokeMethod(itemStack, itemStack.getClass(), "getTag");
                  String nbtTagPrefix = GadgetsMenu.getInstance().getPluginName();
                  if (tag != null && (Boolean)ReflectionUtils.invokeMethod(tag, "hasKey", nbtTagPrefix)) {
                     Object compoundObj = ReflectionUtils.invokeMethod(tag, "getCompound", nbtTagPrefix);
                     String result = (String)ReflectionUtils.invokeMethod(compoundObj, "getString", name);
                     return result != null && !result.isEmpty() ? result.equals(value) : false;
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            }
         } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
         }
      } else {
         return false;
      }
   }

   default INMSParticle getNMSParticle() {
      return null;
   }
}
