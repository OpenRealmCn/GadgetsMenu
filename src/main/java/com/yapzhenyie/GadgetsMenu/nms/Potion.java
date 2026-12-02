package com.yapzhenyie.GadgetsMenu.nms;

import com.yapzhenyie.GadgetsMenu.utils.ReflectionUtils;
import com.yapzhenyie.GadgetsMenu.utils.ServerVersion;
import com.yapzhenyie.GadgetsMenu.utils.VersionManager;
import java.lang.reflect.InvocationTargetException;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;

public class Potion {
   public Potion.PotionType type;
   private boolean strong;
   private boolean extended;
   private boolean linger;
   private boolean splash;

   public Potion(Potion.PotionType potionType) {
      this(potionType, false, false, false, false);
   }

   public Potion(Potion.PotionType type, boolean strong) {
      this(type);
      if (type == null) {
         throw new IllegalArgumentException("Type cannot be null");
      }

      if (type != Potion.PotionType.WATER) {
         throw new IllegalArgumentException("Water bottles cannot be strong!");
      }

      this.strong = strong;
   }

   public Potion(Potion.PotionType type, boolean strong, boolean extended, boolean linger, boolean splash) {
      this.type = type;
      this.strong = strong;
      this.extended = extended;
      this.linger = linger;
      this.splash = splash;
   }

   public Potion splash() {
      this.setSplash(true);
      return this;
   }

   public Potion extend() {
      this.setHasExtendedDuration(true);
      return this;
   }

   public Potion linger() {
      this.setLinger(true);
      return this;
   }

   public Potion strong() {
      this.setStrong(true);
      return this;
   }

   public Potion.PotionType getType() {
      return this.type;
   }

   public void setType(Potion.PotionType type) {
      this.type = type;
   }

   public boolean isStrong() {
      return this.strong;
   }

   public void setStrong(boolean strong) {
      this.strong = strong;
   }

   public boolean isExtendedDuration() {
      return this.extended;
   }

   public void setHasExtendedDuration(boolean extended) {
      this.extended = extended;
   }

   public boolean isLinger() {
      return this.linger;
   }

   public void setLinger(boolean linger) {
      this.linger = linger;
   }

   public boolean isSplash() {
      return this.splash;
   }

   public void setSplash(boolean splash) {
      this.splash = splash;
   }

   public ItemStack toItemStack(ItemStack itemStack) {
      ItemStack item = new ItemStack(itemStack);
      item.getItemMeta().addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});

      try {
         Object craftItemStack = ReflectionUtils.invokeMethod(
            null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asNMSCopy", item
         );
         Object tag;
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R1)) {
               tag = ReflectionUtils.invokeMethod(craftItemStack, craftItemStack.getClass(), "s");
            } else if (VersionManager.isServerVersionEqual(ServerVersion.v1_18_R2)) {
               tag = ReflectionUtils.invokeMethod(craftItemStack, craftItemStack.getClass(), "t");
            } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R1)) {
               tag = ReflectionUtils.invokeMethod(craftItemStack, craftItemStack.getClass(), "v");
            } else {
               tag = ReflectionUtils.invokeMethod(craftItemStack, craftItemStack.getClass(), "u");
            }
         } else {
            tag = ReflectionUtils.invokeMethod(craftItemStack, craftItemStack.getClass(), "getTag");
         }

         if (tag == null) {
            tag = ReflectionUtils.getConstructor(ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("NBTTagCompound", "nbt")).newInstance();
         }

         String value = "";
         if (this.type.equals(Potion.PotionType.FIRE_RESISTANCE)) {
            if (this.extended) {
               value = "long_fire_resistance";
            } else {
               value = "fire_resistance";
            }
         } else if (this.type.equals(Potion.PotionType.INSTANT_DAMAGE)) {
            if (this.strong) {
               value = "strong_harming";
            } else {
               value = "harming";
            }
         } else if (this.type.equals(Potion.PotionType.INSTANT_HEAL)) {
            if (this.strong) {
               value = "strong_healing";
            } else {
               value = "healing";
            }
         } else if (this.type.equals(Potion.PotionType.INVISIBILITY)) {
            if (this.extended) {
               value = "long_invisibility";
            } else {
               value = "invisibility";
            }
         } else if (this.type.equals(Potion.PotionType.JUMP)) {
            if (this.extended) {
               value = "long_leaping";
            } else if (this.strong) {
               value = "strong_leaping";
            } else {
               value = "leaping";
            }
         } else if (this.type.equals(Potion.PotionType.LUCK)) {
            value = "luck";
         } else if (this.type.equals(Potion.PotionType.NIGHT_VISION)) {
            if (this.extended) {
               value = "long_night_vision";
            } else {
               value = "night_vision";
            }
         } else if (this.type.equals(Potion.PotionType.POISON)) {
            if (this.extended) {
               value = "long_poison";
            } else if (this.strong) {
               value = "strong_poison";
            } else {
               value = "poison";
            }
         } else if (this.type.equals(Potion.PotionType.REGEN)) {
            if (this.extended) {
               value = "long_regeneration";
            } else if (this.strong) {
               value = "strong_regeneration";
            } else {
               value = "regeneration";
            }
         } else if (this.type.equals(Potion.PotionType.SLOWNESS)) {
            if (this.extended) {
               value = "long_slowness";
            } else {
               value = "slowness";
            }
         } else if (this.type.equals(Potion.PotionType.SPEED)) {
            if (this.extended) {
               value = "long_swiftness";
            } else if (this.strong) {
               value = "strong_swiftness";
            } else {
               value = "swiftness";
            }
         } else if (this.type.equals(Potion.PotionType.STRENGTH)) {
            if (this.extended) {
               value = "long_strength";
            } else if (this.strong) {
               value = "strong_strength";
            } else {
               value = "strength";
            }
         } else if (this.type.equals(Potion.PotionType.WATER_BREATHING)) {
            if (this.extended) {
               value = "long_water_breathing";
            } else {
               value = "water_breathing";
            }
         } else if (this.type.equals(Potion.PotionType.WATER)) {
            value = "water";
         } else if (this.type.equals(Potion.PotionType.WEAKNESS)) {
            if (this.extended) {
               value = "long_weakness";
            } else {
               value = "weakness";
            }
         } else if (this.type.equals(Potion.PotionType.EMPTY)) {
            value = "empty";
         } else if (this.type.equals(Potion.PotionType.MUNDANE)) {
            value = "mundane";
         } else if (this.type.equals(Potion.PotionType.THICK)) {
            value = "thick";
         } else {
            if (!this.type.equals(Potion.PotionType.AWKWARD)) {
               return null;
            }

            value = "awkward";
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            ReflectionUtils.invokeMethod(tag, "a", "Potion", "minecraft:" + value);
            ReflectionUtils.invokeMethod(craftItemStack, "c", tag);
         } else {
            ReflectionUtils.invokeMethod(tag, "setString", "Potion", "minecraft:" + value);
            ReflectionUtils.invokeMethod(craftItemStack, "setTag", tag);
         }

         return (ItemStack)ReflectionUtils.invokeMethod(
            null, ReflectionUtils.PackageType.CRAFTBUKKIT_INVENTORY.getClass("CraftItemStack"), "asBukkitCopy", craftItemStack
         );
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException | InstantiationException e) {
         e.printStackTrace();
         return item;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof Potion) {
         Potion potionObj = (Potion)object;
         if (potionObj.type.equals(this.type) && potionObj.extended == this.extended && potionObj.linger == this.linger && potionObj.splash == this.splash) {
            return true;
         }
      }

      return false;
   }

   public enum PotionType {
      FIRE_RESISTANCE,
      INSTANT_DAMAGE,
      INSTANT_HEAL,
      INVISIBILITY,
      JUMP,
      LUCK,
      NIGHT_VISION,
      POISON,
      REGEN,
      SLOWNESS,
      SPEED,
      STRENGTH,
      WATER,
      WATER_BREATHING,
      WEAKNESS,
      EMPTY,
      MUNDANE,
      THICK,
      AWKWARD;
   }
}
