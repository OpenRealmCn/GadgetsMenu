package com.yapzhenyie.GadgetsMenu.utils;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.entity.Player;

public final class ReflectionUtils {
   private static final Method GET_HANDLE;
   private static final Field PLAYER_CONNECTION;
   private static final Method SEND_PACKET;

   private ReflectionUtils() {
   }

   public static Constructor<?> getConstructor(Class<?> clazz, Class<?>... parameterTypes) throws NoSuchMethodException {
      Class<?>[] primitiveTypes = ReflectionUtils.DataType.getPrimitive(parameterTypes);

      for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
         if (ReflectionUtils.DataType.compare(ReflectionUtils.DataType.getPrimitive(constructor.getParameterTypes()), primitiveTypes)) {
            return constructor;
         }
      }

      throw new NoSuchMethodException("There is no such constructor in this class with the specified parameter types");
   }

   public static Constructor<?> getConstructor(String className, ReflectionUtils.AdvancedPackageType packageType, Class<?>... parameterTypes) throws NoSuchMethodException, ClassNotFoundException {
      return getConstructor(packageType.getClass(className), parameterTypes);
   }

   public static Object instantiateObject(Class<?> clazz, Object... arguments) throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException {
      return getConstructor(clazz, ReflectionUtils.DataType.getPrimitive(arguments)).newInstance(arguments);
   }

   public static Object instantiateObject(String className, ReflectionUtils.AdvancedPackageType packageType, Object... arguments) throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, ClassNotFoundException {
      return instantiateObject(packageType.getClass(className), arguments);
   }

   public static Method getMethod(Class<?> clazz, String methodName, Class<?>... parameterTypes) throws NoSuchMethodException {
      Class<?>[] primitiveTypes = ReflectionUtils.DataType.getPrimitive(parameterTypes);

      for (Method method : clazz.getMethods()) {
         if (method.getName().equals(methodName)
            && ReflectionUtils.DataType.compare(ReflectionUtils.DataType.getPrimitive(method.getParameterTypes()), primitiveTypes)) {
            return method;
         }
      }

      for (Method method : clazz.getDeclaredMethods()) {
         if (method.getName().equals(methodName)
            && ReflectionUtils.DataType.compare(ReflectionUtils.DataType.getPrimitive(method.getParameterTypes()), primitiveTypes)) {
            method.setAccessible(true);
            return method;
         }
      }

      throw new NoSuchMethodException("There is no such method in this class with the specified name and parameter types");
   }

   public static Method getMethod(String className, ReflectionUtils.AdvancedPackageType packageType, String methodName, Class<?>... parameterTypes) throws NoSuchMethodException, ClassNotFoundException {
      return getMethod(packageType.getClass(className), methodName, parameterTypes);
   }

   public static Object invokeMethod(Object instance, String methodName, Object... arguments) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException {
      return getMethod(instance.getClass(), methodName, ReflectionUtils.DataType.getPrimitive(arguments)).invoke(instance, arguments);
   }

   public static Object invokeMethod(Object instance, Class<?> clazz, String methodName, Object... arguments) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException {
      return getMethod(clazz, methodName, ReflectionUtils.DataType.getPrimitive(arguments)).invoke(instance, arguments);
   }

   public static Object invokeMethod(Object instance, String className, ReflectionUtils.AdvancedPackageType packageType, String methodName, Object... arguments) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchMethodException, ClassNotFoundException {
      return invokeMethod(instance, packageType.getClass(className), methodName, arguments);
   }

   public static Field getField(Class<?> clazz, boolean declared, String fieldName) throws NoSuchFieldException, SecurityException {
      Field field = declared ? clazz.getDeclaredField(fieldName) : clazz.getField(fieldName);
      field.setAccessible(true);
      return field;
   }

   public static Field getField(String className, ReflectionUtils.AdvancedPackageType packageType, boolean declared, String fieldName) throws NoSuchFieldException, SecurityException, ClassNotFoundException {
      return getField(packageType.getClass(className), declared, fieldName);
   }

   public static void setPrivateField(Class<?> clazz, Object handle, String fieldName, Object value) throws Exception {
      Field field = clazz.getDeclaredField(fieldName);
      field.setAccessible(true);
      field.set(handle, value);
   }

   public static void putPrivateFieldMap(Class<?> clazz, Object handle, String fieldName, Object value) throws Exception {
      Field field = clazz.getDeclaredField(fieldName);
      field.setAccessible(true);
      Map map = (Map)field.get(null);
      map.put(handle, value);
   }

   public static Object getValue(Object instance, Class<?> clazz, boolean declared, String fieldName) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
      return getField(clazz, declared, fieldName).get(instance);
   }

   public static Object getValue(Object instance, String className, ReflectionUtils.AdvancedPackageType packageType, boolean declared, String fieldName) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException, ClassNotFoundException {
      return getValue(instance, packageType.getClass(className), declared, fieldName);
   }

   public static Object getValue(Object instance, boolean declared, String fieldName) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
      return getValue(instance, instance.getClass(), declared, fieldName);
   }

   public static void setValue(Object instance, Class<?> clazz, boolean declared, String fieldName, Object value) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
      getField(clazz, declared, fieldName).set(instance, value);
   }

   public static void setValue(
      Object instance, String className, ReflectionUtils.AdvancedPackageType packageType, boolean declared, String fieldName, Object value
   ) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException, ClassNotFoundException {
      setValue(instance, packageType.getClass(className), declared, fieldName, value);
   }

   public static void setValue(Object instance, boolean declared, String fieldName, Object value) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
      setValue(instance, instance.getClass(), declared, fieldName, value);
   }

   public static void sendPacket(Player player, Object packet) {
      try {
         SEND_PACKET.invoke(PLAYER_CONNECTION.get(GET_HANDLE.invoke(player)), packet);
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   public static void setData(Object block, byte data) {
      if (!VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_13_R1)) {
         try {
            block.getClass().getMethod("setData", byte.class).invoke(block, data);
         } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            e.printStackTrace();
         }
      }
   }

   static {
      try {
         GET_HANDLE = getMethod("CraftPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.CRAFTBUKKIT_ENTITY), "getHandle");
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v26_1_R1)) {
            PLAYER_CONNECTION = getField(
               "ServerPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.MINECRAFT_SERVER, "server.level"), false, "connection"
            );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R5)) {
            PLAYER_CONNECTION = getField(
               "EntityPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.MINECRAFT_SERVER, "server.level"), false, "g"
            );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R2)) {
            PLAYER_CONNECTION = getField(
               "EntityPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.MINECRAFT_SERVER, "server.level"), false, "f"
            );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R1)) {
            PLAYER_CONNECTION = getField(
               "EntityPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.MINECRAFT_SERVER, "server.level"), false, "c"
            );
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_17_R1)) {
            PLAYER_CONNECTION = getField(
               "EntityPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.MINECRAFT_SERVER, "server.level"), false, "b"
            );
         } else {
            PLAYER_CONNECTION = getField(
               "EntityPlayer", ReflectionUtils.AdvancedPackageType.fromPath(ReflectionUtils.PackageType.MINECRAFT_SERVER), false, "playerConnection"
            );
         }

         Class<?> packetClass = ReflectionUtils.PackageType.MINECRAFT_SERVER.getClass("Packet", "network.protocol");
         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v26_1_R1)) {
            SEND_PACKET = getMethod(PLAYER_CONNECTION.getType(), "send", packetClass);
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_21_R5)) {
            SEND_PACKET = getMethod(PLAYER_CONNECTION.getType(), VersionManager.isPaperServer() ? "send" : "sendPacket", packetClass);
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4)) {
            SEND_PACKET = getMethod(PLAYER_CONNECTION.getType(), "sendPacket", packetClass);
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R2)) {
            SEND_PACKET = getMethod(PLAYER_CONNECTION.getType(), "b", packetClass);
         } else if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_18_R1)) {
            SEND_PACKET = getMethod(PLAYER_CONNECTION.getType(), "a", packetClass);
         } else {
            SEND_PACKET = getMethod(PLAYER_CONNECTION.getType(), "sendPacket", packetClass);
         }
      } catch (NoSuchFieldException | ClassNotFoundException | NoSuchMethodException e) {
         throw new RuntimeException(e);
      }
   }

   public static class AdvancedPackageType {
      private final ReflectionUtils.PackageType packageType;
      private String parentPath;

      private AdvancedPackageType(ReflectionUtils.PackageType packageType) {
         this.packageType = packageType;
      }

      private AdvancedPackageType(ReflectionUtils.PackageType packageType, String parentPath) {
         this.packageType = packageType;
         this.parentPath = parentPath;
      }

      public Class<?> getClass(String className) throws ClassNotFoundException {
         return VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_17_R1) && this.parentPath != null
            ? Class.forName(this.packageType + "." + this.parentPath + "." + className)
            : Class.forName(this.packageType + "." + className);
      }

      public static ReflectionUtils.AdvancedPackageType fromPath(ReflectionUtils.PackageType packageType) {
         return new ReflectionUtils.AdvancedPackageType(packageType);
      }

      public static ReflectionUtils.AdvancedPackageType fromPath(ReflectionUtils.PackageType packageType, String parentPath) {
         return new ReflectionUtils.AdvancedPackageType(packageType, parentPath);
      }
   }

   public enum DataType {
      BYTE(byte.class, Byte.class),
      SHORT(short.class, Short.class),
      INTEGER(int.class, Integer.class),
      LONG(long.class, Long.class),
      CHARACTER(char.class, Character.class),
      FLOAT(float.class, Float.class),
      DOUBLE(double.class, Double.class),
      BOOLEAN(boolean.class, Boolean.class);

      private static final Map<Class<?>, ReflectionUtils.DataType> CLASS_MAP = new HashMap<>();
      private final Class<?> primitive;
      private final Class<?> reference;

      DataType(Class<?> primitive, Class<?> reference) {
         this.primitive = primitive;
         this.reference = reference;
      }

      public Class<?> getPrimitive() {
         return this.primitive;
      }

      public Class<?> getReference() {
         return this.reference;
      }

      public static ReflectionUtils.DataType fromClass(Class<?> clazz) {
         return CLASS_MAP.get(clazz);
      }

      public static Class<?> getPrimitive(Class<?> clazz) {
         ReflectionUtils.DataType type = fromClass(clazz);
         return type == null ? clazz : type.getPrimitive();
      }

      public static Class<?> getReference(Class<?> clazz) {
         ReflectionUtils.DataType type = fromClass(clazz);
         return type == null ? clazz : type.getReference();
      }

      public static Class<?>[] getPrimitive(Class<?>[] classes) {
         int length = classes == null ? 0 : classes.length;
         Class<?>[] types = new Class[length];

         for (int index = 0; index < length; index++) {
            types[index] = getPrimitive(classes[index]);
         }

         return types;
      }

      public static Class<?>[] getReference(Class<?>[] classes) {
         int length = classes == null ? 0 : classes.length;
         Class<?>[] types = new Class[length];

         for (int index = 0; index < length; index++) {
            types[index] = getReference(classes[index]);
         }

         return types;
      }

      public static Class<?>[] getPrimitive(Object[] objects) {
         int length = objects == null ? 0 : objects.length;
         Class<?>[] types = new Class[length];

         for (int index = 0; index < length; index++) {
            types[index] = getPrimitive(objects[index].getClass());
         }

         return types;
      }

      public static Class<?>[] getReference(Object[] objects) {
         int length = objects == null ? 0 : objects.length;
         Class<?>[] types = new Class[length];

         for (int index = 0; index < length; index++) {
            types[index] = getReference(objects[index].getClass());
         }

         return types;
      }

      public static boolean compare(Class<?>[] primary, Class<?>[] secondary) {
         if (primary != null && secondary != null && primary.length == secondary.length) {
            for (int index = 0; index < primary.length; index++) {
               Class<?> primaryClass = primary[index];
               Class<?> secondaryClass = secondary[index];
               if (!primaryClass.equals(secondaryClass) && !primaryClass.isAssignableFrom(secondaryClass)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }

      static {
         for (ReflectionUtils.DataType type : values()) {
            CLASS_MAP.put(type.primitive, type);
            CLASS_MAP.put(type.reference, type);
         }
      }
   }

   public enum PackageType {
      MINECRAFT_SERVER("net.minecraft.server." + ServerVersion.getCurrentServerVersion()),
      CRAFTBUKKIT(
         "org.bukkit.craftbukkit"
            + (
               (!VersionManager.isPaperServer() || !VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_20_R4))
                     && !VersionManager.isServerVersionGreaterEqual(ServerVersion.v26_1_R1)
                  ? "." + ServerVersion.getCurrentServerVersion()
                  : ""
            )
      ),
      CRAFTBUKKIT_BLOCK(CRAFTBUKKIT, "block"),
      CRAFTBUKKIT_CHUNKIO(CRAFTBUKKIT, "chunkio"),
      CRAFTBUKKIT_COMMAND(CRAFTBUKKIT, "command"),
      CRAFTBUKKIT_CONVERSATIONS(CRAFTBUKKIT, "conversations"),
      CRAFTBUKKIT_ENCHANTMENS(CRAFTBUKKIT, "enchantments"),
      CRAFTBUKKIT_ENTITY(CRAFTBUKKIT, "entity"),
      CRAFTBUKKIT_EVENT(CRAFTBUKKIT, "event"),
      CRAFTBUKKIT_GENERATOR(CRAFTBUKKIT, "generator"),
      CRAFTBUKKIT_HELP(CRAFTBUKKIT, "help"),
      CRAFTBUKKIT_INVENTORY(CRAFTBUKKIT, "inventory"),
      CRAFTBUKKIT_MAP(CRAFTBUKKIT, "map"),
      CRAFTBUKKIT_METADATA(CRAFTBUKKIT, "metadata"),
      CRAFTBUKKIT_POTION(CRAFTBUKKIT, "potion"),
      CRAFTBUKKIT_PROJECTILES(CRAFTBUKKIT, "projectiles"),
      CRAFTBUKKIT_SCHEDULER(CRAFTBUKKIT, "scheduler"),
      CRAFTBUKKIT_SCOREBOARD(CRAFTBUKKIT, "scoreboard"),
      CRAFTBUKKIT_UPDATER(CRAFTBUKKIT, "updater"),
      CRAFTBUKKIT_UTIL(CRAFTBUKKIT, "util");

      private static final Map<String, Class<?>> CACHED_CLASS = new HashMap<>();
      private static final List<String> REQUIRE_CACHED_CLASS = new ArrayList<>();
      private final String path;

      PackageType(String path) {
         if (path.startsWith("net.minecraft.server")) {
            if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_17_R1)) {
               this.path = "net.minecraft";
            } else {
               this.path = path;
            }
         } else {
            this.path = path;
         }
      }

      PackageType(ReflectionUtils.PackageType parent, String path) {
         this(parent + "." + path);
      }

      public String getPath() {
         return this.path;
      }

      public Class<?> getClass(String className, String... parentPath) throws ClassNotFoundException {
         if (REQUIRE_CACHED_CLASS.contains(className) && CACHED_CLASS.containsKey(className)) {
            return CACHED_CLASS.get(className);
         }

         if (VersionManager.isServerVersionGreaterEqual(ServerVersion.v1_17_R1) && parentPath != null) {
            String path = "";

            for (String p : parentPath) {
               path = path + p + ".";
            }

            Class<?> clazz = Class.forName(this + "." + path + className);
            if (REQUIRE_CACHED_CLASS.contains(className)) {
               CACHED_CLASS.put(className, clazz);
            }

            return clazz;
         } else {
            Class<?> clazz = Class.forName(this + "." + className);
            if (REQUIRE_CACHED_CLASS.contains(className)) {
               CACHED_CLASS.put(className, clazz);
            }

            return clazz;
         }
      }

      @Override
      public String toString() {
         return this.path;
      }

      static {
         REQUIRE_CACHED_CLASS.add("CraftItemStack");
      }
   }
}
